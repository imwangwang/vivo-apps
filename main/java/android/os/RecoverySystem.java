package android.os;

import android.Manifest;
import android.annotation.SystemApi;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.media.audio.Enums;
import android.os.IRecoverySystemProgressListener;
import android.os.IUpdateEngine;
import android.os.IVold;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.euicc.EuiccManager;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import com.android.internal.telephony.ITelephony;
import com.android.internal.telephony.VivoTelephonyApiParams;
import com.android.internal.telephony.euicc.IEuiccController;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import sun.security.pkcs.PKCS7;
import sun.security.pkcs.SignerInfo;

/* loaded from: classes3.dex */
public class RecoverySystem {
    private static final String ACTION_EUICC_FACTORY_RESET = "com.android.internal.action.EUICC_FACTORY_RESET";
    private static final String ACTION_EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS = "com.android.internal.action.EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS";
    private static final long DEFAULT_EUICC_FACTORY_RESET_TIMEOUT_MILLIS = 30000;
    private static final long DEFAULT_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS = 45000;
    private static final String LAST_INSTALL_PATH = "last_install";
    private static final String LAST_PREFIX = "last_";
    private static final int LOG_FILE_MAX_LENGTH = 65536;
    private static final long MAX_EUICC_FACTORY_RESET_TIMEOUT_MILLIS = 60000;
    private static final long MAX_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS = 90000;
    private static final long MIN_EUICC_FACTORY_RESET_TIMEOUT_MILLIS = 5000;
    private static final long MIN_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS = 15000;
    private static final String PACKAGE_NAME_EUICC_DATA_MANAGEMENT_CALLBACK = "android";
    private static final long PUBLISH_PROGRESS_INTERVAL_MS = 500;

    @SystemApi
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_INVALID_PACKAGE_NAME = 2000;

    @SystemApi
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_LSKF_NOT_CAPTURED = 3000;
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_NONE = 0;

    @SystemApi
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_PROVIDER_PREPARATION_FAILURE = 5000;

    @SystemApi
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_SLOT_MISMATCH = 4000;

    @SystemApi
    public static final int RESUME_ON_REBOOT_REBOOT_ERROR_UNSPECIFIED = 1000;
    private static final String TAG = "RecoverySystem";
    private final IRecoverySystem mService;
    private static final File DEFAULT_KEYSTORE = new File("/system/etc/security/otacerts.zip");
    private static final File RECOVERY_DIR = new File("/cache/recovery");
    private static final File LOG_FILE = new File(RECOVERY_DIR, "log");
    public static final File BLOCK_MAP_FILE = new File(RECOVERY_DIR, "block.map");
    public static final File UNCRYPT_PACKAGE_FILE = new File(RECOVERY_DIR, "uncrypt_file");
    public static final File UNCRYPT_STATUS_FILE = new File(RECOVERY_DIR, "uncrypt_status");
    private static final Object sRequestLock = new Object();

    public interface ProgressListener {
        void onProgress(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResumeOnRebootRebootErrorCode {
    }

    private static HashSet<X509Certificate> getTrustedCerts(File keystore) throws GeneralSecurityException, IOException {
        HashSet<X509Certificate> trusted = new HashSet<>();
        if (keystore == null) {
            keystore = DEFAULT_KEYSTORE;
        }
        ZipFile zip = new ZipFile(keystore);
        try {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                InputStream is = zip.getInputStream(entry);
                try {
                    trusted.add((X509Certificate) cf.generateCertificate(is));
                    is.close();
                } finally {
                }
            }
            return trusted;
        } finally {
            zip.close();
        }
    }

    public static void verifyPackage(File packageFile, ProgressListener listener, File deviceCertsZipFile) throws GeneralSecurityException, IOException {
        byte[] eocd;
        long fileLen = packageFile.length();
        RandomAccessFile raf = new RandomAccessFile(packageFile, "r");
        try {
            long startTimeMillis = System.currentTimeMillis();
            if (listener != null) {
                listener.onProgress(0);
            }
            raf.seek(fileLen - 6);
            byte[] footer = new byte[6];
            raf.readFully(footer);
            if (footer[2] != -1 || footer[3] != -1) {
                throw new SignatureException("no signature in file (no footer)");
            }
            int commentSize = (footer[4] & 255) | ((footer[5] & 255) << 8);
            int signatureStart = (footer[0] & 255) | ((footer[1] & 255) << 8);
            byte[] eocd2 = new byte[commentSize + 22];
            raf.seek(fileLen - (commentSize + 22));
            raf.readFully(eocd2);
            byte b = 80;
            if (eocd2[0] != 80 || eocd2[1] != 75 || eocd2[2] != 5 || eocd2[3] != 6) {
                throw new SignatureException("no signature in file (bad footer)");
            }
            int i = 4;
            while (i < eocd2.length - 3) {
                if (eocd2[i] == b && eocd2[i + 1] == 75 && eocd2[i + 2] == 5) {
                    if (eocd2[i + 3] == 6) {
                        throw new SignatureException("EOCD marker found after start of EOCD");
                    }
                }
                i++;
                b = 80;
            }
            PKCS7 block = new PKCS7(new ByteArrayInputStream(eocd2, (commentSize + 22) - signatureStart, signatureStart));
            X509Certificate[] certificates = block.getCertificates();
            if (certificates == null || certificates.length == 0) {
                throw new SignatureException("signature contains no certificates");
            }
            X509Certificate cert = certificates[0];
            PublicKey signatureKey = cert.getPublicKey();
            SignerInfo[] signerInfos = block.getSignerInfos();
            if (signerInfos == null || signerInfos.length == 0) {
                throw new SignatureException("signature contains no signedData");
            }
            SignerInfo signerInfo = signerInfos[0];
            boolean verified = false;
            HashSet<X509Certificate> trusted = getTrustedCerts(deviceCertsZipFile == null ? DEFAULT_KEYSTORE : deviceCertsZipFile);
            Iterator<X509Certificate> it = trusted.iterator();
            while (true) {
                if (!it.hasNext()) {
                    eocd = eocd2;
                    break;
                }
                X509Certificate c = it.next();
                eocd = eocd2;
                if (c.getPublicKey().equals(signatureKey)) {
                    verified = true;
                    break;
                }
                eocd2 = eocd;
            }
            if (!verified) {
                throw new SignatureException("signature doesn't match any trusted key");
            }
            raf.seek(0L);
            SignerInfo verifyResult = block.verify(signerInfo, new InputStream() { // from class: android.os.RecoverySystem.1
                long lastPublishTime;
                long toRead;
                final /* synthetic */ int val$commentSize;
                final /* synthetic */ long val$fileLen;
                final /* synthetic */ ProgressListener val$listenerForInner;
                final /* synthetic */ RandomAccessFile val$raf;
                final /* synthetic */ long val$startTimeMillis;
                long soFar = 0;
                int lastPercent = 0;

                AnonymousClass1(long fileLen2, int commentSize2, long startTimeMillis2, RandomAccessFile raf2, ProgressListener listener2) {
                    j = fileLen2;
                    i = commentSize2;
                    j = startTimeMillis2;
                    randomAccessFile = raf2;
                    progressListener = listener2;
                    this.toRead = (j - i) - 2;
                    this.lastPublishTime = j;
                }

                @Override // java.io.InputStream
                public int read() throws IOException {
                    throw new UnsupportedOperationException();
                }

                @Override // java.io.InputStream
                public int read(byte[] b2, int off, int len) throws IOException {
                    if (this.soFar >= this.toRead || Thread.currentThread().isInterrupted()) {
                        return -1;
                    }
                    int size = len;
                    if (this.soFar + size > this.toRead) {
                        size = (int) (this.toRead - this.soFar);
                    }
                    int read = randomAccessFile.read(b2, off, size);
                    this.soFar += read;
                    if (progressListener != null) {
                        long now = System.currentTimeMillis();
                        int p = (int) ((this.soFar * 100) / this.toRead);
                        if (p > this.lastPercent && now - this.lastPublishTime > RecoverySystem.PUBLISH_PROGRESS_INTERVAL_MS) {
                            this.lastPercent = p;
                            this.lastPublishTime = now;
                            progressListener.onProgress(this.lastPercent);
                        }
                    }
                    return read;
                }
            });
            boolean interrupted = Thread.interrupted();
            if (listener2 != null) {
                listener2.onProgress(100);
            }
            if (interrupted) {
                throw new SignatureException("verification was interrupted");
            }
            if (verifyResult == null) {
                throw new SignatureException("signature digest verification failed");
            }
        } finally {
            raf2.close();
        }
    }

    /* renamed from: android.os.RecoverySystem$1 */
    class AnonymousClass1 extends InputStream {
        long lastPublishTime;
        long toRead;
        final /* synthetic */ int val$commentSize;
        final /* synthetic */ long val$fileLen;
        final /* synthetic */ ProgressListener val$listenerForInner;
        final /* synthetic */ RandomAccessFile val$raf;
        final /* synthetic */ long val$startTimeMillis;
        long soFar = 0;
        int lastPercent = 0;

        AnonymousClass1(long fileLen2, int commentSize2, long startTimeMillis2, RandomAccessFile raf2, ProgressListener listener2) {
            j = fileLen2;
            i = commentSize2;
            j = startTimeMillis2;
            randomAccessFile = raf2;
            progressListener = listener2;
            this.toRead = (j - i) - 2;
            this.lastPublishTime = j;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public int read(byte[] b2, int off, int len) throws IOException {
            if (this.soFar >= this.toRead || Thread.currentThread().isInterrupted()) {
                return -1;
            }
            int size = len;
            if (this.soFar + size > this.toRead) {
                size = (int) (this.toRead - this.soFar);
            }
            int read = randomAccessFile.read(b2, off, size);
            this.soFar += read;
            if (progressListener != null) {
                long now = System.currentTimeMillis();
                int p = (int) ((this.soFar * 100) / this.toRead);
                if (p > this.lastPercent && now - this.lastPublishTime > RecoverySystem.PUBLISH_PROGRESS_INTERVAL_MS) {
                    this.lastPercent = p;
                    this.lastPublishTime = now;
                    progressListener.onProgress(this.lastPercent);
                }
            }
            return read;
        }
    }

    @Deprecated
    private static boolean verifyPackageCompatibility(InputStream inputStream) throws IOException {
        return true;
    }

    @SystemApi
    @Deprecated
    public static boolean verifyPackageCompatibility(File compatibilityFile) throws IOException {
        return true;
    }

    @SystemApi
    public static void processPackage(Context context, File packageFile, ProgressListener listener, Handler handler) throws IOException {
        Handler progressHandler;
        String filename = packageFile.getCanonicalPath();
        if (!filename.startsWith("/data/")) {
            return;
        }
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        IRecoverySystemProgressListener progressListener = null;
        if (listener != null) {
            if (handler != null) {
                progressHandler = handler;
            } else {
                progressHandler = new Handler(context.getMainLooper());
            }
            progressListener = new AnonymousClass2(progressHandler, listener);
        }
        if (!rs.uncrypt(filename, progressListener)) {
            throw new IOException("process package failed");
        }
    }

    /* renamed from: android.os.RecoverySystem$2 */
    class AnonymousClass2 extends IRecoverySystemProgressListener.Stub {
        int lastProgress = 0;
        long lastPublishTime = System.currentTimeMillis();
        final /* synthetic */ ProgressListener val$listener;
        final /* synthetic */ Handler val$progressHandler;

        AnonymousClass2(Handler handler, ProgressListener progressListener) {
            this.val$progressHandler = handler;
            this.val$listener = progressListener;
        }

        /* renamed from: android.os.RecoverySystem$2$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ long val$now;
            final /* synthetic */ int val$progress;

            AnonymousClass1(int i, long j) {
                i = i;
                j = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i > AnonymousClass2.this.lastProgress && j - AnonymousClass2.this.lastPublishTime > RecoverySystem.PUBLISH_PROGRESS_INTERVAL_MS) {
                    AnonymousClass2.this.lastProgress = i;
                    AnonymousClass2.this.lastPublishTime = j;
                    AnonymousClass2.this.val$listener.onProgress(i);
                }
            }
        }

        @Override // android.os.IRecoverySystemProgressListener
        public void onProgress(int progress) {
            long now = System.currentTimeMillis();
            this.val$progressHandler.post(new Runnable() { // from class: android.os.RecoverySystem.2.1
                final /* synthetic */ long val$now;
                final /* synthetic */ int val$progress;

                AnonymousClass1(int progress2, long now2) {
                    i = progress2;
                    j = now2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (i > AnonymousClass2.this.lastProgress && j - AnonymousClass2.this.lastPublishTime > RecoverySystem.PUBLISH_PROGRESS_INTERVAL_MS) {
                        AnonymousClass2.this.lastProgress = i;
                        AnonymousClass2.this.lastPublishTime = j;
                        AnonymousClass2.this.val$listener.onProgress(i);
                    }
                }
            });
        }
    }

    @SystemApi
    public static void processPackage(Context context, File packageFile, ProgressListener listener) throws IOException {
        processPackage(context, packageFile, listener, null);
    }

    public static void installPackage(Context context, File packageFile) throws Throwable {
        installPackage(context, packageFile, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x01f7 A[Catch: Exception -> 0x01ff, all -> 0x0269, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ff, blocks: (B:158:0x01d2, B:165:0x01f7, B:164:0x01ec), top: B:185:0x01d2, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0225 A[Catch: all -> 0x0269, TryCatch #5 {all -> 0x0269, blocks: (B:108:0x003e, B:112:0x0075, B:115:0x007e, B:116:0x008c, B:117:0x008d, B:120:0x00ab, B:122:0x00b7, B:125:0x00d9, B:124:0x00bf, B:128:0x00e3, B:129:0x00e7, B:130:0x00e8, B:132:0x013a, B:133:0x014e, B:135:0x0154, B:137:0x0168, B:139:0x0178, B:141:0x0180, B:154:0x01b9, B:156:0x01c9, B:158:0x01d2, B:161:0x01df, B:165:0x01f7, B:164:0x01ec, B:168:0x0200, B:169:0x0209, B:171:0x0225, B:173:0x0239, B:174:0x024d, B:175:0x0257, B:144:0x0189, B:146:0x0195, B:147:0x01aa, B:152:0x01b0, B:176:0x0258, B:177:0x0263, B:180:0x0267, B:119:0x0095), top: B:195:0x003e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.SystemApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void installPackage(android.content.Context r18, java.io.File r19, boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.RecoverySystem.installPackage(android.content.Context, java.io.File, boolean):void");
    }

    @SystemApi
    public static void prepareForUnattendedUpdate(Context context, String updateToken, IntentSender intentSender) throws IOException {
        if (updateToken == null) {
            throw new NullPointerException("updateToken == null");
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
            throw new IOException("Failed to request LSKF because the device doesn't have a lock screen. ");
        }
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        if (!rs.requestLskf(context.getPackageName(), intentSender)) {
            throw new IOException("preparation for update failed");
        }
    }

    @SystemApi
    public static void clearPrepareForUnattendedUpdate(Context context) throws IOException {
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        if (!rs.clearLskf(context.getPackageName())) {
            throw new IOException("could not reset unattended update state");
        }
    }

    @SystemApi
    public static void rebootAndApply(Context context, String updateToken, String reason) throws IOException {
        if (updateToken == null) {
            throw new NullPointerException("updateToken == null");
        }
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        if (rs.rebootWithLskfAssumeSlotSwitch(context.getPackageName(), reason) != 0) {
            throw new IOException("system not prepared to apply update");
        }
    }

    @SystemApi
    public static boolean isPreparedForUnattendedUpdate(Context context) throws IOException {
        RecoverySystem rs = (RecoverySystem) context.getSystemService(RecoverySystem.class);
        return rs.isLskfCaptured(context.getPackageName());
    }

    @SystemApi
    public static int rebootAndApply(Context context, String reason, boolean slotSwitch) throws IOException {
        RecoverySystem rs = (RecoverySystem) context.getSystemService(RecoverySystem.class);
        return rs.rebootWithLskf(context.getPackageName(), reason, slotSwitch);
    }

    @SystemApi
    public static void scheduleUpdateOnBoot(Context context, File packageFile) throws IOException {
        String filename = packageFile.getCanonicalPath();
        boolean securityUpdate = filename.endsWith("_s.zip");
        if (filename.startsWith("/data/")) {
            filename = "@/cache/recovery/block.map";
        }
        String filenameArg = "--update_package=" + filename + "\n";
        String localeArg = "--locale=" + Locale.getDefault().toLanguageTag() + "\n";
        String command = filenameArg + localeArg;
        if (securityUpdate) {
            command = command + "--security\n";
        }
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        if (!rs.setupBcb(command)) {
            throw new IOException("schedule update on boot failed");
        }
    }

    @SystemApi
    public static void cancelScheduledUpdate(Context context) throws IOException {
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        if (!rs.clearBcb()) {
            throw new IOException("cancel scheduled update failed");
        }
    }

    public static void rebootWipeUserData(Context context) throws InterruptedException, IOException, RemoteException {
        rebootWipeUserData(context, false, context.getPackageName(), false, false);
    }

    public static void rebootWipeUserData(Context context, String reason) throws InterruptedException, IOException, RemoteException {
        rebootWipeUserData(context, false, reason, false, false);
    }

    public static void rebootWipeUserData(Context context, boolean shutdown) throws InterruptedException, IOException, RemoteException {
        rebootWipeUserData(context, shutdown, context.getPackageName(), false, false);
    }

    public static void rebootWipeUserData(Context context, boolean shutdown, String reason, boolean force) throws InterruptedException, IOException, RemoteException {
        rebootWipeUserData(context, shutdown, reason, force, false);
    }

    public static void rebootWipeUserData(Context context, boolean shutdown, String reason, boolean force, boolean wipeEuicc) throws InterruptedException, IOException, RemoteException {
        rebootWipeUserData(context, shutdown, reason, force, wipeEuicc, false);
    }

    public static void rebootWipeUserData(Context context, boolean shutdown, String reason, boolean force, boolean wipeEuicc, boolean keepMemtagMode) throws InterruptedException, IOException, RemoteException {
        UserManager um = (UserManager) context.getSystemService("user");
        if (!force && um.hasUserRestriction(UserManager.DISALLOW_FACTORY_RESET)) {
            throw new SecurityException("Wiping data is not allowed for this user.");
        }
        ConditionVariable condition = new ConditionVariable();
        Intent intent = new Intent(Intent.ACTION_MASTER_CLEAR_NOTIFICATION);
        intent.addFlags(285212672);
        context.sendOrderedBroadcastAsUser(intent, UserHandle.SYSTEM, Manifest.permission.MASTER_CLEAR, new BroadcastReceiver() { // from class: android.os.RecoverySystem.3
            AnonymousClass3() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent2) {
                conditionVariable.open();
            }
        }, null, 0, null, null);
        condition.block();
        EuiccManager euiccManager = (EuiccManager) context.getSystemService(EuiccManager.class);
        if (wipeEuicc) {
            if (!ModemStatusTracker.MODEM_RESET_ENABLE.equals(SystemProperties.get("ro.vivo.experience.esim_lpa", "0"))) {
                wipeEuiccData(context, "android");
            } else {
                syncResetEuicc();
            }
        } else {
            removeEuiccInvisibleSubs(context, euiccManager);
        }
        String shutdownArg = null;
        if (shutdown) {
            shutdownArg = "--shutdown_after";
        }
        String reasonArg = null;
        if (!TextUtils.isEmpty(reason)) {
            String timeStamp = DateFormat.format("yyyy-MM-ddTHH:mm:ssZ", System.currentTimeMillis()).toString();
            reasonArg = "--reason=" + sanitizeArg(reason + "," + timeStamp);
        }
        String memtagArg = null;
        if (keepMemtagMode) {
            memtagArg = "--keep_memtag_mode";
        }
        if (SystemProperties.get("sys.vivo.spl_update").equals(ModemStatusTracker.MODEM_RESET_ENABLE) && reason.contains("MasterClearConfirm")) {
            try {
                IUpdateEngine UpdateEngine = IUpdateEngine.Stub.asInterface(ServiceManager.getService("android.os.UpdateEngineService"));
                if (UpdateEngine != null) {
                    try {
                        UpdateEngine.resetStatus();
                        Log.w(TAG, "reset_status when factory_reset success!");
                    } catch (Exception e) {
                        Log.w(TAG, "Failed to reset_status when factory_reset");
                    }
                } else {
                    Log.w(TAG, "Failed to get UpdateEngineService");
                }
            } catch (Exception e2) {
                Log.w(TAG, "Failed to reset status before factory_reset");
            }
        }
        String localeArg = "--locale=" + Locale.getDefault().toLanguageTag();
        bootCommand(context, shutdownArg, "--wipe_data", reasonArg, localeArg, memtagArg);
    }

    /* renamed from: android.os.RecoverySystem$3 */
    class AnonymousClass3 extends BroadcastReceiver {
        AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent2) {
            conditionVariable.open();
        }
    }

    public static boolean wipeEuiccData(Context context, String packageName) throws InterruptedException {
        EuiccManager euiccManager = (EuiccManager) context.getSystemService(Context.EUICC_SERVICE);
        if (euiccManager == null) {
            return false;
        }
        CountDownLatch euiccFactoryResetLatch = new CountDownLatch(1);
        AtomicBoolean wipingSucceeded = new AtomicBoolean(false);
        BroadcastReceiver euiccWipeFinishReceiver = new BroadcastReceiver() { // from class: android.os.RecoverySystem.4
            final /* synthetic */ CountDownLatch val$euiccFactoryResetLatch;
            final /* synthetic */ AtomicBoolean val$wipingSucceeded;

            AnonymousClass4(AtomicBoolean wipingSucceeded2, CountDownLatch euiccFactoryResetLatch2) {
                atomicBoolean = wipingSucceeded2;
                countDownLatch = euiccFactoryResetLatch2;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (RecoverySystem.ACTION_EUICC_FACTORY_RESET.equals(intent.getAction())) {
                    if (getResultCode() != 0) {
                        int detailedCode = intent.getIntExtra(EuiccManager.EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE, 0);
                        Log.e(RecoverySystem.TAG, "Error wiping euicc data, Detailed code = " + detailedCode);
                    } else {
                        Log.d(RecoverySystem.TAG, "Successfully wiped euicc data.");
                        atomicBoolean.set(true);
                    }
                    countDownLatch.countDown();
                }
            }
        };
        Intent intent = new Intent(ACTION_EUICC_FACTORY_RESET);
        intent.setPackage(packageName);
        PendingIntent callbackIntent = PendingIntent.getBroadcastAsUser(context, 0, intent, Enums.AUDIO_FORMAT_DTS_HD, UserHandle.SYSTEM);
        IntentFilter filterConsent = new IntentFilter();
        filterConsent.addAction(ACTION_EUICC_FACTORY_RESET);
        HandlerThread euiccHandlerThread = new HandlerThread("euiccWipeFinishReceiverThread");
        euiccHandlerThread.start();
        Handler euiccHandler = new Handler(euiccHandlerThread.getLooper());
        context.getApplicationContext().registerReceiver(euiccWipeFinishReceiver, filterConsent, null, euiccHandler);
        if (euiccManager.isEnabled()) {
            euiccManager.eraseSubscriptions(callbackIntent);
        } else {
            IEuiccController euiccController = IEuiccController.Stub.asInterface(ServiceManager.getService("econtroller"));
            if (euiccController != null) {
                try {
                    euiccController.eraseSubscriptions(1, callbackIntent);
                } catch (Exception e) {
                    Log.e(TAG, "eraseSubscriptions e = " + e.getMessage());
                }
            }
        }
        try {
            try {
            } catch (InterruptedException e2) {
                e = e2;
            } catch (Throwable th) {
                e = th;
                context.getApplicationContext().unregisterReceiver(euiccWipeFinishReceiver);
                throw e;
            }
            try {
                long waitingTimeMillis = Settings.Global.getLong(context.getContentResolver(), Settings.Global.EUICC_FACTORY_RESET_TIMEOUT_MILLIS, 30000L);
                if (waitingTimeMillis < 5000) {
                    waitingTimeMillis = 5000;
                } else if (waitingTimeMillis > 60000) {
                    waitingTimeMillis = 60000;
                }
                if (euiccFactoryResetLatch2.await(waitingTimeMillis, TimeUnit.MILLISECONDS)) {
                    context.getApplicationContext().unregisterReceiver(euiccWipeFinishReceiver);
                    return wipingSucceeded2.get();
                }
                Log.e(TAG, "Timeout wiping eUICC data.");
                context.getApplicationContext().unregisterReceiver(euiccWipeFinishReceiver);
                return false;
            } catch (InterruptedException e3) {
                e = e3;
                Thread.currentThread().interrupt();
                Log.e(TAG, "Wiping eUICC data interrupted", e);
                context.getApplicationContext().unregisterReceiver(euiccWipeFinishReceiver);
                return false;
            }
        } catch (Throwable th2) {
            e = th2;
            context.getApplicationContext().unregisterReceiver(euiccWipeFinishReceiver);
            throw e;
        }
    }

    /* renamed from: android.os.RecoverySystem$4 */
    class AnonymousClass4 extends BroadcastReceiver {
        final /* synthetic */ CountDownLatch val$euiccFactoryResetLatch;
        final /* synthetic */ AtomicBoolean val$wipingSucceeded;

        AnonymousClass4(AtomicBoolean wipingSucceeded2, CountDownLatch euiccFactoryResetLatch2) {
            atomicBoolean = wipingSucceeded2;
            countDownLatch = euiccFactoryResetLatch2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            if (RecoverySystem.ACTION_EUICC_FACTORY_RESET.equals(intent.getAction())) {
                if (getResultCode() != 0) {
                    int detailedCode = intent.getIntExtra(EuiccManager.EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE, 0);
                    Log.e(RecoverySystem.TAG, "Error wiping euicc data, Detailed code = " + detailedCode);
                } else {
                    Log.d(RecoverySystem.TAG, "Successfully wiped euicc data.");
                    atomicBoolean.set(true);
                }
                countDownLatch.countDown();
            }
        }
    }

    private static boolean syncResetEuicc() {
        boolean success = false;
        try {
            ITelephony iTelephony = ITelephony.Stub.asInterface(ServiceManager.getService("phone"));
            VivoTelephonyApiParams param = new VivoTelephonyApiParams("API_TAG_syncResetEuicc");
            param.put("slotId", (Integer) 1);
            VivoTelephonyApiParams ret = iTelephony.vivoTelephonyApi(param);
            if (ret != null && ret.getAsInteger("resultCode").intValue() == 0) {
                success = true;
            }
            Log.d(TAG, "syncResetEuicc: result = " + success);
        } catch (Exception e) {
            Log.e(TAG, "syncResetEuicc: exception = " + e.getMessage());
        }
        return success;
    }

    private static void removeEuiccInvisibleSubs(Context context, EuiccManager euiccManager) throws RemoteException {
        ContentResolver cr = context.getContentResolver();
        if (Settings.Global.getInt(cr, Settings.Global.EUICC_PROVISIONED, 0) == 0) {
            Log.i(TAG, "Skip removing eUICC invisible profiles as it is not provisioned.");
            return;
        }
        if (euiccManager == null || !euiccManager.isEnabled()) {
            Log.i(TAG, "Skip removing eUICC invisible profiles as eUICC manager is not available.");
            return;
        }
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
        List<SubscriptionInfo> availableSubs = subscriptionManager.getAvailableSubscriptionInfoList();
        if (availableSubs == null || availableSubs.isEmpty()) {
            Log.i(TAG, "Skip removing eUICC invisible profiles as no available profiles found.");
            return;
        }
        List<SubscriptionInfo> invisibleSubs = new ArrayList<>();
        for (SubscriptionInfo sub : availableSubs) {
            if (sub.isEmbedded() && sub.getGroupUuid() != null && sub.isOpportunistic()) {
                invisibleSubs.add(sub);
            }
        }
        removeEuiccInvisibleSubs(context, invisibleSubs, euiccManager);
    }

    private static boolean removeEuiccInvisibleSubs(Context context, List<SubscriptionInfo> subscriptionInfos, EuiccManager euiccManager) {
        if (subscriptionInfos == null || subscriptionInfos.isEmpty()) {
            Log.i(TAG, "There are no eUICC invisible profiles needed to be removed.");
            return true;
        }
        CountDownLatch removeSubsLatch = new CountDownLatch(subscriptionInfos.size());
        AtomicInteger removedSubsCount = new AtomicInteger(0);
        BroadcastReceiver removeEuiccSubsReceiver = new BroadcastReceiver() { // from class: android.os.RecoverySystem.5
            final /* synthetic */ CountDownLatch val$removeSubsLatch;
            final /* synthetic */ AtomicInteger val$removedSubsCount;

            AnonymousClass5(AtomicInteger removedSubsCount2, CountDownLatch removeSubsLatch2) {
                atomicInteger = removedSubsCount2;
                countDownLatch = removeSubsLatch2;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (RecoverySystem.ACTION_EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS.equals(intent.getAction())) {
                    if (getResultCode() != 0) {
                        int detailedCode = intent.getIntExtra(EuiccManager.EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE, 0);
                        Log.e(RecoverySystem.TAG, "Error removing euicc opportunistic profile, Detailed code = " + detailedCode);
                    } else {
                        Log.e(RecoverySystem.TAG, "Successfully remove euicc opportunistic profile.");
                        atomicInteger.incrementAndGet();
                    }
                    countDownLatch.countDown();
                }
            }
        };
        Intent intent = new Intent(ACTION_EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS);
        intent.setPackage("android");
        PendingIntent callbackIntent = PendingIntent.getBroadcastAsUser(context, 0, intent, Enums.AUDIO_FORMAT_DTS_HD, UserHandle.SYSTEM);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS);
        HandlerThread euiccHandlerThread = new HandlerThread("euiccRemovingSubsReceiverThread");
        euiccHandlerThread.start();
        Handler euiccHandler = new Handler(euiccHandlerThread.getLooper());
        context.getApplicationContext().registerReceiver(removeEuiccSubsReceiver, intentFilter, null, euiccHandler);
        for (SubscriptionInfo subscriptionInfo : subscriptionInfos) {
            Log.i(TAG, "Remove invisible subscription " + subscriptionInfo.getSubscriptionId() + " from card " + subscriptionInfo.getCardId());
            euiccManager.createForCardId(subscriptionInfo.getCardId()).deleteSubscription(subscriptionInfo.getSubscriptionId(), callbackIntent);
        }
        try {
            long waitingTimeMillis = Settings.Global.getLong(context.getContentResolver(), Settings.Global.EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS, DEFAULT_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS);
            if (waitingTimeMillis < MIN_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS) {
                waitingTimeMillis = MIN_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS;
            } else if (waitingTimeMillis > MAX_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS) {
                waitingTimeMillis = MAX_EUICC_REMOVING_INVISIBLE_PROFILES_TIMEOUT_MILLIS;
            }
            if (!removeSubsLatch2.await(waitingTimeMillis, TimeUnit.MILLISECONDS)) {
                Log.e(TAG, "Timeout removing invisible euicc profiles.");
                return false;
            }
            context.getApplicationContext().unregisterReceiver(removeEuiccSubsReceiver);
            euiccHandlerThread.quit();
            return removedSubsCount2.get() == subscriptionInfos.size();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Log.e(TAG, "Removing invisible euicc profiles interrupted", e);
            return false;
        } finally {
            context.getApplicationContext().unregisterReceiver(removeEuiccSubsReceiver);
            euiccHandlerThread.quit();
        }
    }

    /* renamed from: android.os.RecoverySystem$5 */
    class AnonymousClass5 extends BroadcastReceiver {
        final /* synthetic */ CountDownLatch val$removeSubsLatch;
        final /* synthetic */ AtomicInteger val$removedSubsCount;

        AnonymousClass5(AtomicInteger removedSubsCount2, CountDownLatch removeSubsLatch2) {
            atomicInteger = removedSubsCount2;
            countDownLatch = removeSubsLatch2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            if (RecoverySystem.ACTION_EUICC_REMOVE_INVISIBLE_SUBSCRIPTIONS.equals(intent.getAction())) {
                if (getResultCode() != 0) {
                    int detailedCode = intent.getIntExtra(EuiccManager.EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE, 0);
                    Log.e(RecoverySystem.TAG, "Error removing euicc opportunistic profile, Detailed code = " + detailedCode);
                } else {
                    Log.e(RecoverySystem.TAG, "Successfully remove euicc opportunistic profile.");
                    atomicInteger.incrementAndGet();
                }
                countDownLatch.countDown();
            }
        }
    }

    public static void rebootPromptAndWipeUserData(Context context, String reason) throws IOException {
        boolean checkpointing = false;
        IVold vold = null;
        try {
            vold = IVold.Stub.asInterface(ServiceManager.checkService("vold"));
            if (vold != null) {
                checkpointing = vold.needsCheckpoint();
            } else {
                Log.w(TAG, "Failed to get vold");
            }
        } catch (Exception e) {
            Log.w(TAG, "Failed to check for checkpointing");
        }
        if (checkpointing) {
            try {
                vold.abortChanges("rescueparty", false);
                Log.i(TAG, "Rescue Party requested wipe. Aborting update");
                return;
            } catch (Exception e2) {
                Log.i(TAG, "Rescue Party requested wipe. Rebooting instead.");
                PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
                pm.reboot("rescueparty");
                return;
            }
        }
        String reasonArg = null;
        if (!TextUtils.isEmpty(reason)) {
            reasonArg = "--reason=" + sanitizeArg(reason);
        }
        if (SystemProperties.get("sys.vivo.spl_update").equals(ModemStatusTracker.MODEM_RESET_ENABLE) && reason.contains("MasterClearConfirm")) {
            try {
                IUpdateEngine UpdateEngine = IUpdateEngine.Stub.asInterface(ServiceManager.getService("android.os.UpdateEngineService"));
                if (UpdateEngine != null) {
                    try {
                        UpdateEngine.resetStatus();
                        Log.w(TAG, "reset_status when factory_reset success!");
                    } catch (Exception e3) {
                        Log.w(TAG, "Failed to reset_status when factory_reset");
                    }
                } else {
                    Log.w(TAG, "Failed to get UpdateEngineService");
                }
            } catch (Exception e4) {
                Log.w(TAG, "Failed to reset status before factory_reset");
            }
        }
        String localeArg = "--locale=" + Locale.getDefault().toString();
        bootCommand(context, null, "--prompt_and_wipe_data", reasonArg, localeArg);
    }

    public static void rebootWipeCache(Context context) throws IOException {
        rebootWipeCache(context, context.getPackageName());
    }

    public static void rebootWipeCache(Context context, String reason) throws IOException {
        String reasonArg = null;
        if (!TextUtils.isEmpty(reason)) {
            reasonArg = "--reason=" + sanitizeArg(reason);
        }
        String localeArg = "--locale=" + Locale.getDefault().toLanguageTag();
        bootCommand(context, "--wipe_cache", reasonArg, localeArg);
    }

    @SystemApi
    public static void rebootWipeAb(Context context, File packageFile, String reason) throws IOException {
        String reasonArg = null;
        if (!TextUtils.isEmpty(reason)) {
            reasonArg = "--reason=" + sanitizeArg(reason);
        }
        String filename = packageFile.getCanonicalPath();
        String filenameArg = "--wipe_package=" + filename;
        String localeArg = "--locale=" + Locale.getDefault().toLanguageTag();
        bootCommand(context, "--wipe_ab", filenameArg, reasonArg, localeArg);
    }

    public void wipePartitionToExt4() throws IOException {
        rebootRecoveryWithCommand("--wipe_data\n--reformat_data=ext4");
    }

    private static void bootCommand(Context context, String... args) throws IOException {
        LOG_FILE.delete();
        StringBuilder command = new StringBuilder();
        for (String arg : args) {
            if (!TextUtils.isEmpty(arg)) {
                command.append(arg);
                command.append("\n");
            }
        }
        RecoverySystem rs = (RecoverySystem) context.getSystemService("recovery");
        rs.rebootRecoveryWithCommand(command.toString());
        throw new IOException("Reboot failed (no permissions?)");
    }

    public static String handleAftermath(Context context) throws IOException {
        String log = null;
        try {
            log = FileUtils.readTextFile(LOG_FILE, -65536, "...\n");
        } catch (FileNotFoundException e) {
            Log.i(TAG, "No recovery log file");
        } catch (IOException e2) {
            Log.e(TAG, "Error reading recovery log", e2);
        }
        boolean reservePackage = BLOCK_MAP_FILE.exists();
        if (!reservePackage && UNCRYPT_PACKAGE_FILE.exists()) {
            String filename = null;
            try {
                filename = FileUtils.readTextFile(UNCRYPT_PACKAGE_FILE, 0, null);
            } catch (IOException e3) {
                Log.e(TAG, "Error reading uncrypt file", e3);
            }
            if (filename != null && filename.startsWith("/data")) {
                if (UNCRYPT_PACKAGE_FILE.delete()) {
                    Log.i(TAG, "Deleted: " + filename);
                } else {
                    Log.e(TAG, "Can't delete: " + filename);
                }
            }
        }
        String[] names = RECOVERY_DIR.list();
        for (int i = 0; names != null && i < names.length; i++) {
            if (!names[i].startsWith(LAST_PREFIX) && !names[i].equals(LAST_INSTALL_PATH) && ((!reservePackage || !names[i].equals(BLOCK_MAP_FILE.getName())) && (!reservePackage || !names[i].equals(UNCRYPT_PACKAGE_FILE.getName())))) {
                recursiveDelete(new File(RECOVERY_DIR, names[i]));
            }
        }
        return log;
    }

    private static void recursiveDelete(File name) {
        if (name.isDirectory()) {
            String[] files = name.list();
            for (int i = 0; files != null && i < files.length; i++) {
                File f = new File(name, files[i]);
                recursiveDelete(f);
            }
        }
        if (!name.delete()) {
            Log.e(TAG, "Can't delete: " + name);
        } else {
            Log.i(TAG, "Deleted: " + name);
        }
    }

    private boolean uncrypt(String packageFile, IRecoverySystemProgressListener listener) {
        try {
            return this.mService.uncrypt(packageFile, listener);
        } catch (RemoteException e) {
            return false;
        }
    }

    private boolean setupBcb(String command) {
        try {
            return this.mService.setupBcb(command);
        } catch (RemoteException e) {
            return false;
        }
    }

    private boolean allocateSpaceForUpdate(File packageFile) throws RemoteException {
        return this.mService.allocateSpaceForUpdate(packageFile.getAbsolutePath());
    }

    private boolean clearBcb() {
        try {
            return this.mService.clearBcb();
        } catch (RemoteException e) {
            return false;
        }
    }

    private void rebootRecoveryWithCommand(String command) {
        try {
            this.mService.rebootRecoveryWithCommand(command);
        } catch (RemoteException e) {
        }
    }

    private boolean requestLskf(String packageName, IntentSender sender) throws IOException {
        Log.i(TAG, TextUtils.formatSimple("Package<%s> requesting LSKF", packageName));
        try {
            boolean validRequest = this.mService.requestLskf(packageName, sender);
            Log.i(TAG, TextUtils.formatSimple("LSKF Request isValid = %b", Boolean.valueOf(validRequest)));
            return validRequest;
        } catch (RemoteException | SecurityException e) {
            throw new IOException("could not request LSKF capture", e);
        }
    }

    private boolean clearLskf(String packageName) throws IOException {
        try {
            return this.mService.clearLskf(packageName);
        } catch (RemoteException | SecurityException e) {
            throw new IOException("could not clear LSKF", e);
        }
    }

    private boolean isLskfCaptured(String packageName) throws IOException {
        try {
            return this.mService.isLskfCaptured(packageName);
        } catch (RemoteException | SecurityException e) {
            throw new IOException("could not get LSKF capture state", e);
        }
    }

    private int rebootWithLskf(String packageName, String reason, boolean slotSwitch) throws IOException {
        try {
            return this.mService.rebootWithLskf(packageName, reason, slotSwitch);
        } catch (RemoteException | SecurityException e) {
            throw new IOException("could not reboot for update", e);
        }
    }

    private int rebootWithLskfAssumeSlotSwitch(String packageName, String reason) throws IOException {
        try {
            return this.mService.rebootWithLskfAssumeSlotSwitch(packageName, reason);
        } catch (RemoteException | RuntimeException e) {
            throw new IOException("could not reboot for update", e);
        }
    }

    private static String sanitizeArg(String arg) {
        return arg.replace((char) 0, '?').replace('\n', '?');
    }

    public RecoverySystem() {
        this.mService = null;
    }

    public RecoverySystem(IRecoverySystem service) {
        this.mService = service;
    }
}
