package android.util.apk;

import android.content.pm.Signature;
import android.content.pm.SigningDetails;
import android.content.pm.parsing.result.ParseInput;
import android.content.pm.parsing.result.ParseResult;
import android.os.Build;
import android.os.Trace;
import android.os.incremental.V4Signature;
import android.util.ArrayMap;
import android.util.IVivoApkSignatureVerifier;
import android.util.Pair;
import android.util.Slog;
import android.util.apk.ApkSignatureSchemeV2Verifier;
import android.util.apk.ApkSignatureSchemeV3Verifier;
import android.util.apk.ApkSignatureSchemeV4Verifier;
import android.util.jar.StrictJarFile;
import com.android.internal.util.ArrayUtils;
import com.vivo.VivoSystemFrameworkFactory;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import libcore.io.IoUtils;

/* loaded from: classes4.dex */
public class ApkSignatureVerifier {
    private static final String LOG_TAG = "ApkSignatureVerifier";
    private static final int NUMBER_OF_CORES;
    private static final String TAG = "ApkSignatureVerifier";
    private static IVivoApkSignatureVerifier mVivoApkSignatureVerifier;
    private static final AtomicReference<byte[]> sBuffer = new AtomicReference<>();
    private static final ArrayMap<SigningDetails, SigningDetails> sOverrideSigningDetails;

    static {
        IVivoApkSignatureVerifier iVivoApkSignatureVerifierCreateVivoApkSignatureVerifier;
        if (VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null) {
            iVivoApkSignatureVerifierCreateVivoApkSignatureVerifier = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoApkSignatureVerifier();
        } else {
            iVivoApkSignatureVerifierCreateVivoApkSignatureVerifier = null;
        }
        mVivoApkSignatureVerifier = iVivoApkSignatureVerifierCreateVivoApkSignatureVerifier;
        sOverrideSigningDetails = new ArrayMap<>();
        NUMBER_OF_CORES = Math.min(Runtime.getRuntime().availableProcessors(), 4);
    }

    public static ParseResult<SigningDetails> verify(ParseInput input, String apkPath, int minSignatureSchemeVersion) {
        return verifySignatures(input, apkPath, minSignatureSchemeVersion, true);
    }

    public static ParseResult<SigningDetails> unsafeGetCertsWithoutVerification(ParseInput input, String apkPath, int minSignatureSchemeVersion) {
        return verifySignatures(input, apkPath, minSignatureSchemeVersion, false);
    }

    private static ParseResult<SigningDetails> verifySignatures(ParseInput input, String apkPath, int minSignatureSchemeVersion, boolean verifyFull) {
        SigningDetails overrideSigningDetails;
        ParseResult<SigningDetailsWithDigests> result = verifySignaturesInternal(input, apkPath, minSignatureSchemeVersion, verifyFull);
        if (result.isError()) {
            return input.error(result);
        }
        SigningDetails signingDetails = result.getResult().signingDetails;
        if (Build.isDebuggable()) {
            synchronized (sOverrideSigningDetails) {
                overrideSigningDetails = sOverrideSigningDetails.get(signingDetails);
            }
            if (overrideSigningDetails != null) {
                Slog.i("ApkSignatureVerifier", "Applying override signing details for APK " + apkPath);
                signingDetails = overrideSigningDetails;
            }
        }
        return input.success(signingDetails);
    }

    public static void addOverrideSigningDetails(SigningDetails oldSigningDetails, SigningDetails newSigningDetails) {
        synchronized (sOverrideSigningDetails) {
            sOverrideSigningDetails.put(oldSigningDetails, newSigningDetails);
        }
    }

    public static void removeOverrideSigningDetails(SigningDetails oldSigningDetails) {
        synchronized (sOverrideSigningDetails) {
            sOverrideSigningDetails.remove(oldSigningDetails);
        }
    }

    public static void clearOverrideSigningDetails() {
        synchronized (sOverrideSigningDetails) {
            sOverrideSigningDetails.clear();
        }
    }

    public static ParseResult<SigningDetailsWithDigests> verifySignaturesInternal(ParseInput input, String apkPath, int minSignatureSchemeVersion, boolean verifyFull) {
        if (minSignatureSchemeVersion > 4) {
            return input.error(-103, "No signature found in package of version " + minSignatureSchemeVersion + " or newer for package " + apkPath);
        }
        try {
            return verifyV4Signature(input, apkPath, minSignatureSchemeVersion, verifyFull);
        } catch (SignatureNotFoundException e) {
            if (minSignatureSchemeVersion >= 4) {
                return input.error(-103, "No APK Signature Scheme v4 signature in package " + apkPath, e);
            }
            if (minSignatureSchemeVersion > 3) {
                return input.error(-103, "No signature found in package of version " + minSignatureSchemeVersion + " or newer for package " + apkPath);
            }
            return verifyV3AndBelowSignatures(input, apkPath, minSignatureSchemeVersion, verifyFull);
        }
    }

    private static ParseResult<SigningDetailsWithDigests> verifyV3AndBelowSignatures(ParseInput input, String apkPath, int minSignatureSchemeVersion, boolean verifyFull) {
        try {
            return verifyV3Signature(input, apkPath, verifyFull);
        } catch (SignatureNotFoundException e) {
            if (minSignatureSchemeVersion >= 3) {
                return input.error(-103, "No APK Signature Scheme v3 signature in package " + apkPath, e);
            }
            if (minSignatureSchemeVersion > 2) {
                return input.error(-103, "No signature found in package of version " + minSignatureSchemeVersion + " or newer for package " + apkPath);
            }
            try {
                return verifyV2Signature(input, apkPath, verifyFull);
            } catch (SignatureNotFoundException e2) {
                if (minSignatureSchemeVersion >= 2) {
                    return input.error(-103, "No APK Signature Scheme v2 signature in package " + apkPath, e2);
                }
                if (minSignatureSchemeVersion > 1) {
                    return input.error(-103, "No signature found in package of version " + minSignatureSchemeVersion + " or newer for package " + apkPath);
                }
                return verifyV1Signature(input, apkPath, verifyFull);
            }
        }
    }

    private static ParseResult<SigningDetailsWithDigests> verifyV4Signature(ParseInput input, String apkPath, int minSignatureSchemeVersion, boolean verifyFull) throws SignatureNotFoundException {
        Trace.traceBegin(262144L, verifyFull ? "verifyV4" : "certsOnlyV4");
        try {
            try {
                try {
                    Pair<V4Signature.HashingInfo, V4Signature.SigningInfos> v4Pair = ApkSignatureSchemeV4Verifier.extractSignature(apkPath);
                    V4Signature.HashingInfo hashingInfo = v4Pair.first;
                    V4Signature.SigningInfos signingInfos = v4Pair.second;
                    Signature[] pastSignerSigs = null;
                    Map<Integer, byte[]> nonstreamingDigests = null;
                    Certificate[][] nonstreamingCerts = null;
                    int v3BlockId = -1;
                    if (verifyFull || signingInfos.signingInfoBlocks.length > 0) {
                        try {
                            ApkSignatureSchemeV3Verifier.VerifiedSigner v3Signer = ApkSignatureSchemeV3Verifier.unsafeGetCertsWithoutVerification(apkPath);
                            nonstreamingDigests = v3Signer.contentDigests;
                            nonstreamingCerts = new Certificate[][]{v3Signer.certs};
                            if (v3Signer.por != null) {
                                pastSignerSigs = new Signature[v3Signer.por.certs.size()];
                                for (int i = 0; i < pastSignerSigs.length; i++) {
                                    pastSignerSigs[i] = new Signature(v3Signer.por.certs.get(i).getEncoded());
                                    pastSignerSigs[i].setFlags(v3Signer.por.flagsList.get(i).intValue());
                                }
                            }
                            v3BlockId = v3Signer.blockId;
                        } catch (SignatureNotFoundException e) {
                            try {
                                ApkSignatureSchemeV2Verifier.VerifiedSigner v2Signer = ApkSignatureSchemeV2Verifier.verify(apkPath, false);
                                nonstreamingDigests = v2Signer.contentDigests;
                                nonstreamingCerts = v2Signer.certs;
                            } catch (SignatureNotFoundException ee) {
                                throw new SecurityException("V4 verification failed to collect V2/V3 certificates from : " + apkPath, ee);
                            }
                        }
                    }
                    ApkSignatureSchemeV4Verifier.VerifiedSigner vSigner = ApkSignatureSchemeV4Verifier.verify(apkPath, hashingInfo, signingInfos, v3BlockId);
                    Certificate[][] signerCerts = {vSigner.certs};
                    Signature[] signerSigs = convertToSignatures(signerCerts);
                    if (verifyFull) {
                        Signature[] nonstreamingSigs = convertToSignatures(nonstreamingCerts);
                        if (nonstreamingSigs.length != signerSigs.length) {
                            throw new SecurityException("Invalid number of certificates: " + nonstreamingSigs.length);
                        }
                        int i2 = 0;
                        int size = signerSigs.length;
                        while (i2 < size) {
                            Certificate[][] signerCerts2 = signerCerts;
                            if (!nonstreamingSigs[i2].equals(signerSigs[i2])) {
                                throw new SecurityException("V4 signature certificate does not match V2/V3");
                            }
                            i2++;
                            signerCerts = signerCerts2;
                        }
                        boolean found = false;
                        Iterator<byte[]> it = nonstreamingDigests.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            byte[] nonstreamingDigest = it.next();
                            boolean found2 = found;
                            if (ArrayUtils.equals(vSigner.apkDigest, nonstreamingDigest, vSigner.apkDigest.length)) {
                                found = true;
                                break;
                            }
                            found = found2;
                        }
                        if (!found) {
                            throw new SecurityException("APK digest in V4 signature does not match V2/V3");
                        }
                    }
                    ParseResult<SigningDetailsWithDigests> parseResultSuccess = input.success(new SigningDetailsWithDigests(new SigningDetails(signerSigs, 4, pastSignerSigs), vSigner.contentDigests));
                    Trace.traceEnd(262144L);
                    return parseResultSuccess;
                } catch (Exception e2) {
                    ParseResult<SigningDetailsWithDigests> parseResultError = input.error(-103, "Failed to collect certificates from " + apkPath + " using APK Signature Scheme v4", e2);
                    Trace.traceEnd(262144L);
                    return parseResultError;
                }
            } catch (SignatureNotFoundException e3) {
                throw e3;
            }
        } catch (Throwable ee2) {
            Trace.traceEnd(262144L);
            throw ee2;
        }
    }

    private static ParseResult<SigningDetailsWithDigests> verifyV3Signature(ParseInput input, String apkPath, boolean verifyFull) throws SignatureNotFoundException {
        Trace.traceBegin(262144L, verifyFull ? "verifyV3" : "certsOnlyV3");
        try {
            try {
                ApkSignatureSchemeV3Verifier.VerifiedSigner vSigner = verifyFull ? ApkSignatureSchemeV3Verifier.verify(apkPath) : ApkSignatureSchemeV3Verifier.unsafeGetCertsWithoutVerification(apkPath);
                Certificate[][] signerCerts = {vSigner.certs};
                Signature[] signerSigs = convertToSignatures(signerCerts);
                Signature[] pastSignerSigs = null;
                if (vSigner.por != null) {
                    pastSignerSigs = new Signature[vSigner.por.certs.size()];
                    for (int i = 0; i < pastSignerSigs.length; i++) {
                        pastSignerSigs[i] = new Signature(vSigner.por.certs.get(i).getEncoded());
                        pastSignerSigs[i].setFlags(vSigner.por.flagsList.get(i).intValue());
                    }
                }
                ParseResult<SigningDetailsWithDigests> parseResultSuccess = input.success(new SigningDetailsWithDigests(new SigningDetails(signerSigs, 3, pastSignerSigs), vSigner.contentDigests));
                Trace.traceEnd(262144L);
                return parseResultSuccess;
            } catch (SignatureNotFoundException e) {
                throw e;
            } catch (Exception e2) {
                ParseResult<SigningDetailsWithDigests> parseResultError = input.error(-103, "Failed to collect certificates from " + apkPath + " using APK Signature Scheme v3", e2);
                Trace.traceEnd(262144L);
                return parseResultError;
            }
        } catch (Throwable th) {
            Trace.traceEnd(262144L);
            throw th;
        }
    }

    private static ParseResult<SigningDetailsWithDigests> verifyV2Signature(ParseInput input, String apkPath, boolean verifyFull) throws SignatureNotFoundException {
        Trace.traceBegin(262144L, verifyFull ? "verifyV2" : "certsOnlyV2");
        try {
            try {
                ApkSignatureSchemeV2Verifier.VerifiedSigner vSigner = ApkSignatureSchemeV2Verifier.verify(apkPath, verifyFull);
                Certificate[][] signerCerts = vSigner.certs;
                Signature[] signerSigs = convertToSignatures(signerCerts);
                ParseResult<SigningDetailsWithDigests> parseResultSuccess = input.success(new SigningDetailsWithDigests(new SigningDetails(signerSigs, 2), vSigner.contentDigests));
                Trace.traceEnd(262144L);
                return parseResultSuccess;
            } catch (SignatureNotFoundException e) {
                throw e;
            } catch (Exception e2) {
                ParseResult<SigningDetailsWithDigests> parseResultError = input.error(-103, "Failed to collect certificates from " + apkPath + " using APK Signature Scheme v2", e2);
                Trace.traceEnd(262144L);
                return parseResultError;
            }
        } catch (Throwable th) {
            Trace.traceEnd(262144L);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02bf A[LOOP:5: B:127:0x02bd->B:128:0x02bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f6 A[LOOP:6: B:137:0x02f4->B:138:0x02f6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0312 A[LOOP:7: B:145:0x0310->B:146:0x0312, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.pm.parsing.result.ParseResult<android.util.apk.ApkSignatureVerifier.SigningDetailsWithDigests> verifyV1Signature(final android.content.pm.parsing.result.ParseInput r28, final java.lang.String r29, boolean r30) throws java.security.GeneralSecurityException {
        /*
            Method dump skipped, instructions count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.apk.ApkSignatureVerifier.verifyV1Signature(android.content.pm.parsing.result.ParseInput, java.lang.String, boolean):android.content.pm.parsing.result.ParseResult");
    }

    /* renamed from: android.util.apk.ApkSignatureVerifier$1VerificationData, reason: invalid class name */
    class C1VerificationData {
        public Exception exception;
        public int exceptionFlag;
        public int index;
        public Object objWaitAll;
        public boolean shutDown;
        public boolean wait;

        C1VerificationData() {
        }
    }

    static ParseResult<Certificate[][]> loadCertificates(ParseInput input, StrictJarFile jarFile, ZipEntry entry) {
        InputStream is = null;
        try {
            is = jarFile.getInputStream(entry);
            readFullyIgnoringContents(is);
            return input.success(jarFile.getCertificateChains(entry));
        } catch (IOException | RuntimeException e) {
            return input.error(-102, "Failed reading " + entry.getName() + " in " + jarFile, e);
        } finally {
            IoUtils.closeQuietly(is);
        }
    }

    private static void readFullyIgnoringContents(InputStream in) throws IOException {
        byte[] buffer = sBuffer.getAndSet(null);
        if (buffer == null) {
            buffer = new byte[4096];
        }
        int count = 0;
        while (true) {
            int n = in.read(buffer, 0, buffer.length);
            if (n != -1) {
                count += n;
            } else {
                sBuffer.set(buffer);
                return;
            }
        }
    }

    static Signature[] convertToSignatures(Certificate[][] certs) throws CertificateEncodingException {
        Signature[] res = new Signature[certs.length];
        for (int i = 0; i < certs.length; i++) {
            res[i] = new Signature(certs[i]);
        }
        return res;
    }

    private static void closeQuietly(StrictJarFile jarFile) {
        if (jarFile != null) {
            try {
                jarFile.close();
            } catch (Exception e) {
            }
        }
    }

    public static int getMinimumSignatureSchemeVersionForTargetSdk(int targetSdk) {
        if (targetSdk >= 30) {
            return 2;
        }
        return 1;
    }

    public static class Result {
        public final Certificate[][] certs;
        public final int signatureSchemeVersion;
        public final Signature[] sigs;

        public Result(Certificate[][] certs, Signature[] sigs, int signingVersion) {
            this.certs = certs;
            this.sigs = sigs;
            this.signatureSchemeVersion = signingVersion;
        }
    }

    public static byte[] getVerityRootHash(String apkPath) throws IOException, SecurityException {
        try {
            return ApkSignatureSchemeV3Verifier.getVerityRootHash(apkPath);
        } catch (SignatureNotFoundException e) {
            try {
                return ApkSignatureSchemeV2Verifier.getVerityRootHash(apkPath);
            } catch (SignatureNotFoundException e2) {
                return null;
            }
        }
    }

    public static byte[] generateApkVerity(String apkPath, ByteBufferFactory bufferFactory) throws SignatureNotFoundException, NoSuchAlgorithmException, DigestException, IOException, SecurityException {
        try {
            return ApkSignatureSchemeV3Verifier.generateApkVerity(apkPath, bufferFactory);
        } catch (SignatureNotFoundException e) {
            return ApkSignatureSchemeV2Verifier.generateApkVerity(apkPath, bufferFactory);
        }
    }

    public static class SigningDetailsWithDigests {
        public final Map<Integer, byte[]> contentDigests;
        public final SigningDetails signingDetails;

        SigningDetailsWithDigests(SigningDetails signingDetails, Map<Integer, byte[]> contentDigests) {
            this.signingDetails = signingDetails;
            this.contentDigests = contentDigests;
        }
    }
}
