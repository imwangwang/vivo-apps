package android.util.apk;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.parsing.result.ParseInput;
import android.content.pm.parsing.result.ParseResult;
import android.content.pm.parsing.result.ParseTypeImpl;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.util.jar.StrictJarFile;
import com.android.internal.util.ArrayUtils;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;

/* loaded from: classes4.dex */
public class UniApkSignatureVerifierUtils {
    private static final int MIN_FILES_NUM_USING_MULTI_VERIFY = 100;
    private static final String TAG = "UniApkSignatureVerifierUtils";
    public static boolean sDebug = false;
    private static final int CORES_COUNT = Runtime.getRuntime().availableProcessors();
    private static final int THREAD_NUM = SystemProperties.getInt("persist.sys.pkgverify.threadnum", CORES_COUNT);
    private static final boolean WEIGHT_ENABLE = SystemProperties.getBoolean("persist.sys.pkgverify.weight_enable", true);
    static final Object sVerifyLock = new Object();

    /* JADX WARN: Type inference failed for: r21v0, types: [android.util.apk.UniApkSignatureVerifierUtils$1] */
    static ParseResult verifyContents(ParseInput input, final String apkPath, final Signature[] lastSigs, final List<ZipEntry> toVerify, final StrictJarFile jarFile) {
        long startTime = System.currentTimeMillis();
        int length = toVerify.size();
        int i = 1;
        int threadNum = length > 100 ? THREAD_NUM : 1;
        if (threadNum < 1) {
            threadNum = 1;
        }
        final int threadNum2 = threadNum;
        String str = "verifyContents ";
        String str2 = TAG;
        Log.d(TAG, "verifyContents " + apkPath + " start with length = " + length + ", threadNum = " + threadNum2);
        final CountDownLatch connectedSignal = new CountDownLatch(threadNum2);
        ParseTypeImpl asyncVerifyContentsResult = ParseTypeImpl.forDefaultParsing();
        asyncVerifyContentsResult.reset();
        int step = length / threadNum2;
        final long verifyAllSize = calculateVerifySize(toVerify, 0, length - 1);
        int i2 = 0;
        while (i2 < threadNum2) {
            final int startItem = i2 * step;
            final int endItem = i2 != threadNum2 + (-1) ? ((i2 * step) + step) - i : length - 1;
            final ParseTypeImpl asyncVerifyContentsResult2 = asyncVerifyContentsResult;
            new Thread("asyncVerifyContents: " + i2) { // from class: android.util.apk.UniApkSignatureVerifierUtils.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws SecurityException, IllegalArgumentException {
                    if (!UniApkSignatureVerifierUtils.WEIGHT_ENABLE) {
                        Process.setThreadPriority(Process.myTid(), -10);
                    } else {
                        long threadVerifySize = UniApkSignatureVerifierUtils.calculateVerifySize(toVerify, startItem, endItem);
                        if (threadVerifySize < verifyAllSize / threadNum2) {
                            Process.setThreadPriority(Process.myTid(), -2);
                        } else {
                            Process.setThreadPriority(Process.myTid(), -10);
                        }
                    }
                    Log.d(UniApkSignatureVerifierUtils.TAG, Thread.currentThread().getName() + " start with priority = " + Process.getThreadPriority(Process.myTid()));
                    Trace.traceBegin(262144L, "asyncVerifyContents");
                    ParseTypeImpl asyncVerifyContentsInput = ParseTypeImpl.forDefaultParsing();
                    ParseResult result = UniApkSignatureVerifierUtils.asyncVerifyContents(asyncVerifyContentsInput.reset(), apkPath, lastSigs, toVerify, jarFile, startItem, endItem);
                    Trace.traceEnd(262144L);
                    if (result.isError()) {
                        Log.e(UniApkSignatureVerifierUtils.TAG, Thread.currentThread().getName() + " asyncVerifyContents fail:" + result.getErrorMessage());
                        synchronized (UniApkSignatureVerifierUtils.sVerifyLock) {
                            asyncVerifyContentsResult2.error((ParseResult<?>) result);
                        }
                    }
                    Log.d(UniApkSignatureVerifierUtils.TAG, Thread.currentThread().getName() + " end!");
                    connectedSignal.countDown();
                }
            }.start();
            i2++;
            str2 = str2;
            asyncVerifyContentsResult = asyncVerifyContentsResult2;
            str = str;
            threadNum2 = threadNum2;
            i = i;
            length = length;
        }
        String str3 = str2;
        ParseTypeImpl asyncVerifyContentsResult3 = asyncVerifyContentsResult;
        String str4 = str;
        waitForLatch(connectedSignal);
        Log.d(str3, "Fully verify all contents took " + (System.currentTimeMillis() - startTime) + "ms");
        if (asyncVerifyContentsResult3.isError()) {
            Log.e(str3, "verifyContents fail:" + asyncVerifyContentsResult3.getErrorMessage());
            return input.error(asyncVerifyContentsResult3);
        }
        Log.d(str3, str4 + apkPath + " success!!!");
        return input.success(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long calculateVerifySize(List<ZipEntry> toVerify, int startItem, int endItem) {
        if (!WEIGHT_ENABLE || toVerify == null || toVerify.isEmpty()) {
            return 0L;
        }
        Trace.traceBegin(262144L, "calculateVerifySize");
        long verifySize = 0;
        for (int i = startItem; i < endItem + 1; i++) {
            ZipEntry zipEntry = toVerify.get(i);
            verifySize += zipEntry.getSize();
        }
        Trace.traceEnd(262144L);
        return verifySize;
    }

    private static void waitForLatch(CountDownLatch latch) {
        try {
            if (latch.await(500000L, TimeUnit.MILLISECONDS)) {
                Log.d(TAG, "waitForLatch done!");
            } else if (sDebug) {
                Log.e(TAG, "Thread " + Thread.currentThread().getName() + " still waiting for asyncVerifyContents ready...");
            }
        } catch (InterruptedException e) {
            Log.e(TAG, "Interrupt while waiting for asyncVerifyContents to be ready.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.content.pm.parsing.result.ParseResult] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static ParseResult asyncVerifyContents(ParseInput input, String apkPath, Signature[] lastSigs, List<ZipEntry> entries, StrictJarFile jarFile, int startEntryItem, int endEntryItem) {
        ParseTypeImpl loadCertificatesInput;
        String strError = TAG;
        for (int i = startEntryItem; i <= endEntryItem; i++) {
            try {
                loadCertificatesInput = ParseTypeImpl.forDefaultParsing();
            } catch (CertificateEncodingException e) {
                e = e;
            }
            try {
                ZipEntry entry = entries.get(i);
                if (sDebug) {
                    Log.d(TAG, "asyncVerifyContents considering loadCertificates for " + entry.getName());
                }
                try {
                    ParseResult<Certificate[][]> ret = ApkSignatureVerifier.loadCertificates(loadCertificatesInput.reset(), jarFile, entry);
                    if (ret.isError()) {
                        Log.e(TAG, "asyncVerifyContents loadCertificates for " + entry.getName() + " is error:" + ret.getErrorMessage());
                        return input.error((ParseResult<?>) ret);
                    }
                    Certificate[][] localCerts = ret.getResult();
                    if (ArrayUtils.isEmpty(localCerts)) {
                        return input.error(-103, "Package " + apkPath + " has no certificates at entry " + entry.getName());
                    }
                    Signature[] entrySignatures = ApkSignatureVerifier.convertToSignatures(localCerts);
                    try {
                        if (!Signature.areExactArraysMatch(lastSigs, entrySignatures)) {
                            strError = input.error(PackageManager.INSTALL_PARSE_FAILED_INCONSISTENT_CERTIFICATES, "Package " + apkPath + " has mismatched certificates at entry " + entry.getName());
                            return strError;
                        }
                        if (sDebug) {
                            Log.d(TAG, "asyncVerifyContents loadCertificates for " + entry.getName() + " end");
                        }
                    } catch (CertificateEncodingException e2) {
                        e = e2;
                        Log.e(strError, "Exception in asynccollectCertificates:", e);
                        return input.error(PackageManager.INSTALL_PARSE_FAILED_CERTIFICATE_ENCODING, "Failed to collect certificates from " + apkPath, e);
                    }
                } catch (CertificateEncodingException e3) {
                    e = e3;
                }
            } catch (CertificateEncodingException e4) {
                e = e4;
                Log.e(strError, "Exception in asynccollectCertificates:", e);
                return input.error(PackageManager.INSTALL_PARSE_FAILED_CERTIFICATE_ENCODING, "Failed to collect certificates from " + apkPath, e);
            }
        }
        return input.success(null);
    }
}
