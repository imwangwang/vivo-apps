package android.util.apk;

import android.media.MediaMetrics;
import android.os.Build;
import android.os.SystemProperties;
import android.security.keystore.KeyProperties;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.apk.ApkSigningBlockUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

/* loaded from: classes4.dex */
public class ApkSignatureSchemeV3Verifier {
    static final int APK_SIGNATURE_SCHEME_V31_BLOCK_ID = 462663009;
    static final int APK_SIGNATURE_SCHEME_V3_BLOCK_ID = -262969152;
    private static final int APK_SIGNATURE_SCHEME_V_BLOCK_ID = 1819241321;
    private static final int LEGACY_SIGNER_SDK_VERSION = 32;
    private static final int PROOF_OF_ROTATION_ATTR_ID = 1000370060;
    private static final int ROTATION_MIN_SDK_VERSION_ATTR_ID = 1436519170;
    private static final int ROTATION_ON_DEV_RELEASE_ATTR_ID = -1029262406;
    public static final int SF_ATTRIBUTE_ANDROID_APK_SIGNED_ID = 3;
    private final RandomAccessFile mApk;
    private int mBlockId;
    private OptionalInt mOptionalRotationMinSdkVersion = OptionalInt.empty();
    private int mSignerMinSdkVersion;
    private final boolean mVerifyIntegrity;
    private static final boolean USE_LEGACY_SIGNER = SystemProperties.get("ro.build.use_legacy_signer", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    private static final List<String> SIGNER_LIST = new ArrayList(Arrays.asList("167ed5f1830e8b0216826f0463ed4b1d", "cb8e7096dfc8e33dd1cbf23a2fa0f298", "dfae06fbdcfb336619b8c0bd12b13a24", "cd833e563227de9b4f5ade8136734a01"));
    private static final char[] HEX_DIGITS = "0123456789abcdef".toCharArray();

    private static String bytesToHexString(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        int len = data.length;
        for (int i = 0; i < len; i++) {
            int hi = (data[i] & 255) >>> 4;
            int lo = data[i] & 15;
            sb.append(HEX_DIGITS[hi]).append(HEX_DIGITS[lo]);
        }
        return sb.toString();
    }

    public static boolean hasSignature(String apkFile) throws IOException {
        try {
            RandomAccessFile apk = new RandomAccessFile(apkFile, "r");
            try {
                findSignature(apk);
                apk.close();
                return true;
            } finally {
            }
        } catch (SignatureNotFoundException e) {
            return false;
        }
    }

    public static VerifiedSigner verify(String apkFile) throws SignatureNotFoundException, SecurityException, IOException {
        return verify(apkFile, true);
    }

    public static VerifiedSigner unsafeGetCertsWithoutVerification(String apkFile) throws SignatureNotFoundException, SecurityException, IOException {
        return verify(apkFile, false);
    }

    private static VerifiedSigner verify(String apkFile, boolean verifyIntegrity) throws SignatureNotFoundException, IOException, SecurityException {
        RandomAccessFile apk = new RandomAccessFile(apkFile, "r");
        try {
            VerifiedSigner verifiedSignerVerify = verify(apk, verifyIntegrity);
            apk.close();
            return verifiedSignerVerify;
        } catch (Throwable th) {
            try {
                apk.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static VerifiedSigner verify(RandomAccessFile apk, boolean verifyIntegrity) throws SignatureNotFoundException, InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, SecurityException, CertificateException, PlatformNotSupportedException, InvalidAlgorithmParameterException {
        ApkSignatureSchemeV3Verifier verifier = new ApkSignatureSchemeV3Verifier(apk, verifyIntegrity);
        VerifiedSigner result = null;
        try {
            SignatureInfo signatureInfo = findSignature(apk, APK_SIGNATURE_SCHEME_V31_BLOCK_ID);
            result = verifier.verify(signatureInfo, APK_SIGNATURE_SCHEME_V31_BLOCK_ID, Build.VERSION.SDK_INT);
        } catch (PlatformNotSupportedException e) {
        } catch (SignatureNotFoundException e2) {
        }
        if (result == null) {
            try {
                SignatureInfo signatureInfo2 = findSignature(apk, APK_SIGNATURE_SCHEME_V_BLOCK_ID);
                result = verifier.verify(signatureInfo2, APK_SIGNATURE_SCHEME_V_BLOCK_ID, Build.VERSION.SDK_INT);
            } catch (PlatformNotSupportedException e3) {
            } catch (SignatureNotFoundException e4) {
            }
        }
        if (result == null) {
            try {
                SignatureInfo signatureInfo3 = findSignature(apk, APK_SIGNATURE_SCHEME_V3_BLOCK_ID);
                result = verifier.verify(signatureInfo3, APK_SIGNATURE_SCHEME_V3_BLOCK_ID, Build.VERSION.SDK_INT);
            } catch (PlatformNotSupportedException e5) {
                throw new SecurityException(e5);
            }
        }
        if (!USE_LEGACY_SIGNER) {
            return result;
        }
        try {
            String cert = bytesToHexString(MessageDigest.getInstance(KeyProperties.DIGEST_MD5).digest(result.certs[0].getEncoded()));
            if (!SIGNER_LIST.contains(cert)) {
                return result;
            }
            try {
                SignatureInfo signatureInfo4 = findSignature(apk, APK_SIGNATURE_SCHEME_V3_BLOCK_ID);
                return verifier.verify(signatureInfo4, APK_SIGNATURE_SCHEME_V3_BLOCK_ID, 32);
            } catch (PlatformNotSupportedException e6) {
                throw new SecurityException(e6);
            }
        } catch (Exception e7) {
            return result;
        }
    }

    public static SignatureInfo findSignature(RandomAccessFile apk) throws SignatureNotFoundException, IOException {
        return findSignature(apk, APK_SIGNATURE_SCHEME_V3_BLOCK_ID);
    }

    private static SignatureInfo findSignature(RandomAccessFile apk, int blockId) throws SignatureNotFoundException, IOException {
        return ApkSigningBlockUtils.findSignature(apk, blockId);
    }

    private ApkSignatureSchemeV3Verifier(RandomAccessFile apk, boolean verifyIntegrity) {
        this.mApk = apk;
        this.mVerifyIntegrity = verifyIntegrity;
    }

    private VerifiedSigner verify(SignatureInfo signatureInfo, int blockId, int signerSDKVersion) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, SecurityException, CertificateException, PlatformNotSupportedException, InvalidAlgorithmParameterException {
        ByteBuffer signer;
        this.mBlockId = blockId;
        Map<Integer, byte[]> contentDigests = new ArrayMap<>();
        try {
            CertificateFactory certFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer signers = ApkSigningBlockUtils.getLengthPrefixedSlice(signatureInfo.signatureBlock);
                int signerCount = 0;
                Pair<X509Certificate[], ApkSigningBlockUtils.VerifiedProofOfRotation> result = null;
                while (signers.hasRemaining()) {
                    try {
                        signer = ApkSigningBlockUtils.getLengthPrefixedSlice(signers);
                    } catch (PlatformNotSupportedException e) {
                    } catch (IOException | SecurityException | BufferUnderflowException e2) {
                        e = e2;
                    }
                    try {
                        result = verifySigner(signer, contentDigests, certFactory, signerSDKVersion);
                        signerCount++;
                    } catch (PlatformNotSupportedException e3) {
                    } catch (IOException | SecurityException | BufferUnderflowException e4) {
                        e = e4;
                        throw new SecurityException("Failed to parse/verify signer #" + signerCount + " block", e);
                    }
                }
                if (signerCount < 1 || result == null) {
                    if (blockId == APK_SIGNATURE_SCHEME_V3_BLOCK_ID) {
                        throw new SecurityException("No signers found");
                    }
                    throw new PlatformNotSupportedException("None of the signers support the current platform version");
                }
                if (signerCount != 1) {
                    throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
                }
                if (contentDigests.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                if (this.mVerifyIntegrity) {
                    ApkSigningBlockUtils.verifyIntegrity(contentDigests, this.mApk, signatureInfo);
                }
                byte[] verityRootHash = null;
                if (contentDigests.containsKey(3)) {
                    byte[] verityDigest = contentDigests.get(3);
                    verityRootHash = ApkSigningBlockUtils.parseVerityDigestAndVerifySourceLength(verityDigest, this.mApk.getChannel().size(), signatureInfo);
                }
                return new VerifiedSigner(result.first, result.second, verityRootHash, contentDigests, blockId);
            } catch (IOException e5) {
                throw new SecurityException("Failed to read list of signers", e5);
            }
        } catch (CertificateException e6) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e6);
        }
    }

    private Pair<X509Certificate[], ApkSigningBlockUtils.VerifiedProofOfRotation> verifySigner(ByteBuffer signerBlock, Map<Integer, byte[]> contentDigests, CertificateFactory certFactory, int signerSDKVersion) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, SecurityException, PlatformNotSupportedException, InvalidAlgorithmParameterException {
        String jcaSignatureAlgorithm;
        ByteBuffer signedData = ApkSigningBlockUtils.getLengthPrefixedSlice(signerBlock);
        int minSdkVersion = signerBlock.getInt();
        int maxSdkVersion = signerBlock.getInt();
        if (signerSDKVersion < minSdkVersion || signerSDKVersion > maxSdkVersion) {
            if (this.mBlockId == APK_SIGNATURE_SCHEME_V31_BLOCK_ID && (!this.mOptionalRotationMinSdkVersion.isPresent() || this.mOptionalRotationMinSdkVersion.getAsInt() > minSdkVersion)) {
                this.mOptionalRotationMinSdkVersion = OptionalInt.of(minSdkVersion);
            }
            throw new PlatformNotSupportedException("Signer not supported by this platform version. This platform: " + signerSDKVersion + ", signer minSdkVersion: " + minSdkVersion + ", maxSdkVersion: " + maxSdkVersion);
        }
        ByteBuffer signatures = ApkSigningBlockUtils.getLengthPrefixedSlice(signerBlock);
        byte[] publicKeyBytes = ApkSigningBlockUtils.readLengthPrefixedByteArray(signerBlock);
        List<Integer> signaturesSigAlgorithms = new ArrayList<>();
        byte[] bestSigAlgorithmSignatureBytes = null;
        int bestSigAlgorithm = -1;
        int signatureCount = 0;
        while (signatures.hasRemaining()) {
            signatureCount++;
            try {
                ByteBuffer signature = ApkSigningBlockUtils.getLengthPrefixedSlice(signatures);
                if (signature.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int sigAlgorithm = signature.getInt();
                signaturesSigAlgorithms.add(Integer.valueOf(sigAlgorithm));
                if (ApkSigningBlockUtils.isSupportedSignatureAlgorithm(sigAlgorithm)) {
                    if (bestSigAlgorithm == -1 || ApkSigningBlockUtils.compareSignatureAlgorithm(sigAlgorithm, bestSigAlgorithm) > 0) {
                        bestSigAlgorithm = sigAlgorithm;
                        bestSigAlgorithmSignatureBytes = ApkSigningBlockUtils.readLengthPrefixedByteArray(signature);
                    }
                }
            } catch (IOException | BufferUnderflowException e) {
                throw new SecurityException("Failed to parse signature record #" + signatureCount, e);
            }
        }
        if (bestSigAlgorithm == -1) {
            if (signatureCount == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String keyAlgorithm = ApkSigningBlockUtils.getSignatureAlgorithmJcaKeyAlgorithm(bestSigAlgorithm);
        Pair<String, ? extends AlgorithmParameterSpec> signatureAlgorithmParams = ApkSigningBlockUtils.getSignatureAlgorithmJcaSignatureAlgorithm(bestSigAlgorithm);
        String jcaSignatureAlgorithm2 = signatureAlgorithmParams.first;
        AlgorithmParameterSpec jcaSignatureAlgorithmParams = (AlgorithmParameterSpec) signatureAlgorithmParams.second;
        try {
            try {
                PublicKey publicKey = KeyFactory.getInstance(keyAlgorithm).generatePublic(new X509EncodedKeySpec(publicKeyBytes));
                Signature sig = Signature.getInstance(jcaSignatureAlgorithm2);
                sig.initVerify(publicKey);
                if (jcaSignatureAlgorithmParams != null) {
                    try {
                        sig.setParameter(jcaSignatureAlgorithmParams);
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e2) {
                        e = e2;
                        jcaSignatureAlgorithm = jcaSignatureAlgorithm2;
                        throw new SecurityException("Failed to verify " + jcaSignatureAlgorithm + " signature", e);
                    }
                }
                sig.update(signedData);
                boolean sigVerified = sig.verify(bestSigAlgorithmSignatureBytes);
                if (!sigVerified) {
                    throw new SecurityException(jcaSignatureAlgorithm2 + " signature did not verify");
                }
                signedData.clear();
                ByteBuffer digests = ApkSigningBlockUtils.getLengthPrefixedSlice(signedData);
                List<Integer> digestsSigAlgorithms = new ArrayList<>();
                int digestCount = 0;
                byte[] contentDigest = null;
                while (digests.hasRemaining()) {
                    boolean sigVerified2 = sigVerified;
                    int digestCount2 = digestCount + 1;
                    try {
                        ByteBuffer digest = ApkSigningBlockUtils.getLengthPrefixedSlice(digests);
                        byte[] bestSigAlgorithmSignatureBytes2 = bestSigAlgorithmSignatureBytes;
                        try {
                            String keyAlgorithm2 = keyAlgorithm;
                            if (digest.remaining() < 8) {
                                throw new IOException("Record too short");
                            }
                            try {
                                int sigAlgorithm2 = digest.getInt();
                                Pair<String, ? extends AlgorithmParameterSpec> signatureAlgorithmParams2 = signatureAlgorithmParams;
                                List<Integer> digestsSigAlgorithms2 = digestsSigAlgorithms;
                                try {
                                    digestsSigAlgorithms2.add(Integer.valueOf(sigAlgorithm2));
                                    if (sigAlgorithm2 == bestSigAlgorithm) {
                                        contentDigest = ApkSigningBlockUtils.readLengthPrefixedByteArray(digest);
                                    }
                                    digestCount = digestCount2;
                                    digestsSigAlgorithms = digestsSigAlgorithms2;
                                    sigVerified = sigVerified2;
                                    bestSigAlgorithmSignatureBytes = bestSigAlgorithmSignatureBytes2;
                                    keyAlgorithm = keyAlgorithm2;
                                    signatureAlgorithmParams = signatureAlgorithmParams2;
                                } catch (IOException | BufferUnderflowException e3) {
                                    e = e3;
                                }
                            } catch (IOException | BufferUnderflowException e4) {
                                e = e4;
                            }
                            e = e3;
                        } catch (IOException | BufferUnderflowException e5) {
                            e = e5;
                        }
                    } catch (IOException | BufferUnderflowException e6) {
                        e = e6;
                    }
                    throw new IOException("Failed to parse digest record #" + digestCount2, e);
                }
                if (!signaturesSigAlgorithms.equals(digestsSigAlgorithms)) {
                    throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                }
                int certificateCount = ApkSigningBlockUtils.getSignatureAlgorithmContentDigestAlgorithm(bestSigAlgorithm);
                byte[] previousSignerDigest = contentDigests.put(Integer.valueOf(certificateCount), contentDigest);
                if (previousSignerDigest != null && !MessageDigest.isEqual(previousSignerDigest, contentDigest)) {
                    throw new SecurityException(ApkSigningBlockUtils.getContentDigestAlgorithmJcaDigestAlgorithm(certificateCount) + " contents digest does not match the digest specified by a preceding signer");
                }
                List<X509Certificate> certs = new ArrayList<>();
                int certificateCount2 = 0;
                for (ByteBuffer certificates = ApkSigningBlockUtils.getLengthPrefixedSlice(signedData); certificates.hasRemaining(); certificates = certificates) {
                    int digestAlgorithm = certificateCount;
                    int digestAlgorithm2 = certificateCount2 + 1;
                    int bestSigAlgorithm2 = bestSigAlgorithm;
                    byte[] encodedCert = ApkSigningBlockUtils.readLengthPrefixedByteArray(certificates);
                    try {
                        X509Certificate certificate = (X509Certificate) certFactory.generateCertificate(new ByteArrayInputStream(encodedCert));
                        certs.add(new VerbatimX509Certificate(certificate, encodedCert));
                        certificateCount2 = digestAlgorithm2;
                        certificateCount = digestAlgorithm;
                        bestSigAlgorithm = bestSigAlgorithm2;
                    } catch (CertificateException e7) {
                        throw new SecurityException("Failed to decode certificate #" + digestAlgorithm2, e7);
                    }
                }
                if (certs.isEmpty()) {
                    throw new SecurityException("No certificates listed");
                }
                X509Certificate mainCertificate = certs.get(0);
                byte[] certificatePublicKeyBytes = mainCertificate.getPublicKey().getEncoded();
                if (!Arrays.equals(publicKeyBytes, certificatePublicKeyBytes)) {
                    throw new SecurityException("Public key mismatch between certificate and signature record");
                }
                int signedMinSDK = signedData.getInt();
                if (signedMinSDK != minSdkVersion) {
                    throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
                }
                this.mSignerMinSdkVersion = signedMinSDK;
                int signedMaxSDK = signedData.getInt();
                if (signedMaxSDK != maxSdkVersion) {
                    throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
                }
                ByteBuffer additionalAttrs = ApkSigningBlockUtils.getLengthPrefixedSlice(signedData);
                return verifyAdditionalAttributes(additionalAttrs, certs, certFactory, signerSDKVersion);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e8) {
                e = e8;
                jcaSignatureAlgorithm = jcaSignatureAlgorithm2;
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e9) {
            e = e9;
            jcaSignatureAlgorithm = jcaSignatureAlgorithm2;
        }
    }

    private Pair<X509Certificate[], ApkSigningBlockUtils.VerifiedProofOfRotation> verifyAdditionalAttributes(ByteBuffer attrs, List<X509Certificate> certs, CertificateFactory certFactory, int signerSDKVersion) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, SecurityException, PlatformNotSupportedException, InvalidAlgorithmParameterException {
        X509Certificate[] certChain = (X509Certificate[]) certs.toArray(new X509Certificate[certs.size()]);
        ApkSigningBlockUtils.VerifiedProofOfRotation por = null;
        while (attrs.hasRemaining()) {
            ByteBuffer attr = ApkSigningBlockUtils.getLengthPrefixedSlice(attrs);
            if (attr.remaining() < 4) {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + attr.remaining());
            }
            int id = attr.getInt();
            switch (id) {
                case ROTATION_ON_DEV_RELEASE_ATTR_ID /* -1029262406 */:
                    if (this.mBlockId != APK_SIGNATURE_SCHEME_V31_BLOCK_ID || signerSDKVersion != this.mSignerMinSdkVersion || !"REL".equals(Build.VERSION.CODENAME)) {
                        break;
                    } else {
                        this.mOptionalRotationMinSdkVersion = OptionalInt.of(this.mSignerMinSdkVersion);
                        throw new PlatformNotSupportedException("The device is running a release version of " + this.mSignerMinSdkVersion + ", but the signer is targeting a dev release");
                    }
                case PROOF_OF_ROTATION_ATTR_ID /* 1000370060 */:
                    if (por != null) {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                    por = ApkSigningBlockUtils.verifyProofOfRotationStruct(attr, certFactory);
                    try {
                        if (por.certs.size() > 0 && !Arrays.equals(por.certs.get(por.certs.size() - 1).getEncoded(), certChain[0].getEncoded())) {
                            throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                        }
                    } catch (CertificateEncodingException e) {
                        throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                    }
                    break;
                case ROTATION_MIN_SDK_VERSION_ATTR_ID /* 1436519170 */:
                    if (signerSDKVersion < 33) {
                        continue;
                    } else {
                        if (attr.remaining() < 4) {
                            throw new IOException("Remaining buffer too short to contain rotation minSdkVersion value. Remaining: " + attr.remaining());
                        }
                        int attrRotationMinSdkVersion = attr.getInt();
                        if (!this.mOptionalRotationMinSdkVersion.isPresent()) {
                            throw new SecurityException("Expected a v3.1 signing block targeting SDK version " + attrRotationMinSdkVersion + ", but a v3.1 block was not found");
                        }
                        int rotationMinSdkVersion = this.mOptionalRotationMinSdkVersion.getAsInt();
                        if (rotationMinSdkVersion != attrRotationMinSdkVersion) {
                            throw new SecurityException("Expected a v3.1 signing block targeting SDK version " + attrRotationMinSdkVersion + ", but the v3.1 block was targeting " + rotationMinSdkVersion);
                        }
                        break;
                    }
            }
        }
        return Pair.create(certChain, por);
    }

    static byte[] getVerityRootHash(String apkPath) throws SignatureNotFoundException, IOException, SecurityException {
        RandomAccessFile apk = new RandomAccessFile(apkPath, "r");
        try {
            findSignature(apk);
            VerifiedSigner vSigner = verify(apk, false);
            byte[] bArr = vSigner.verityRootHash;
            apk.close();
            return bArr;
        } catch (Throwable th) {
            try {
                apk.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static byte[] generateApkVerity(String apkPath, ByteBufferFactory bufferFactory) throws SignatureNotFoundException, NoSuchAlgorithmException, DigestException, IOException, SecurityException {
        RandomAccessFile apk = new RandomAccessFile(apkPath, "r");
        try {
            SignatureInfo signatureInfo = findSignature(apk);
            byte[] bArrGenerateApkVerity = VerityBuilder.generateApkVerity(apkPath, bufferFactory, signatureInfo);
            apk.close();
            return bArrGenerateApkVerity;
        } catch (Throwable th) {
            try {
                apk.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static class VerifiedSigner {
        public final int blockId;
        public final X509Certificate[] certs;
        public final Map<Integer, byte[]> contentDigests;
        public final ApkSigningBlockUtils.VerifiedProofOfRotation por;
        public final byte[] verityRootHash;

        public VerifiedSigner(X509Certificate[] certs, ApkSigningBlockUtils.VerifiedProofOfRotation por, byte[] verityRootHash, Map<Integer, byte[]> contentDigests, int blockId) {
            this.certs = certs;
            this.por = por;
            this.verityRootHash = verityRootHash;
            this.contentDigests = contentDigests;
            this.blockId = blockId;
        }
    }

    private static class PlatformNotSupportedException extends Exception {
        PlatformNotSupportedException(String s) {
            super(s);
        }
    }
}
