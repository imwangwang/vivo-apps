package android.os.storage;

import android.Manifest;
import android.app.ActivityThread;
import android.app.PendingIntent;
import android.content.pm.IPackageMoveObserver;
import android.content.res.ObbInfo;
import android.os.Binder;
import android.os.CompressStatus;
import android.os.IBinder;
import android.os.ICompressProgress;
import android.os.IInterface;
import android.os.IPackageBackupRestoreObserverCallback;
import android.os.IVoldTaskListener;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import android.os.storage.IObbActionListener;
import android.os.storage.IStorageDuCallBack;
import android.os.storage.IStorageEventListener;
import android.os.storage.IStorageShutdownObserver;
import android.provider.Telephony;
import com.android.internal.os.AppFuseMount;

/* loaded from: classes3.dex */
public interface IStorageManager extends IInterface {
    void abortChanges(String str, boolean z) throws RemoteException;

    void abortDefragment() throws RemoteException;

    void abortIdleMaintenance() throws RemoteException;

    void allocateBytes(String str, long j, int i, String str2) throws RemoteException;

    void backupPackage(String str, int i, String str2, long j, String str3, IPackageBackupRestoreObserverCallback iPackageBackupRestoreObserverCallback) throws RemoteException;

    void benchmark(String str, IVoldTaskListener iVoldTaskListener) throws RemoteException;

    int checkFileExists(String str) throws RemoteException;

    void commitChanges() throws RemoteException;

    void createUserStorageKeys(int i, boolean z) throws RemoteException;

    void destroyUserStorage(String str, int i, int i2) throws RemoteException;

    void destroyUserStorageKeys(int i) throws RemoteException;

    void disableAppDataIsolation(String str, int i, int i2) throws RemoteException;

    void fixupAppDir(String str) throws RemoteException;

    void fixupDir(String str, int i, int i2) throws RemoteException;

    void forgetAllVolumes() throws RemoteException;

    void forgetVolume(String str) throws RemoteException;

    void format(String str) throws RemoteException;

    void fstrim(int i, IVoldTaskListener iVoldTaskListener) throws RemoteException;

    long getAllocatableBytes(String str, int i, String str2) throws RemoteException;

    long getAppBytesByStSize(int i, String str) throws RemoteException;

    String getAppStatus(int i, String str) throws RemoteException;

    long getAppToSaveBytes(int i, String str) throws RemoteException;

    long getCacheQuotaBytes(String str, int i) throws RemoteException;

    long getCacheSizeBytes(String str, int i) throws RemoteException;

    String getCloudMediaProvider() throws RemoteException;

    CompressStatus getCompressStatus() throws RemoteException;

    long getDataBytesByStSize(int i, String str) throws RemoteException;

    DiskInfo[] getDisks() throws RemoteException;

    void getDuInfo(String str, IStorageDuCallBack iStorageDuCallBack) throws RemoteException;

    int getExternalStorageMountMode(int i, String str) throws RemoteException;

    long getInternalStorageBlockDeviceSize() throws RemoteException;

    int getInternalStorageRemainingLifetime() throws RemoteException;

    PendingIntent getManageSpaceActivityIntent(String str, int i) throws RemoteException;

    String getMountedObbPath(String str) throws RemoteException;

    int getNativeBackupVersion() throws RemoteException;

    int getNativeVlftpVersion() throws RemoteException;

    String getPrimaryStorageUuid() throws RemoteException;

    StorageVolume[] getVolumeList(int i, String str, int i2) throws RemoteException;

    VolumeRecord[] getVolumeRecords(int i) throws RemoteException;

    VolumeInfo[] getVolumes(int i) throws RemoteException;

    boolean isAppIoBlocked(String str, int i, int i2, int i3) throws RemoteException;

    boolean isCeStorageUnlocked(int i) throws RemoteException;

    boolean isObbMounted(String str) throws RemoteException;

    boolean isTestApp(String str) throws RemoteException;

    long lastMaintenance() throws RemoteException;

    void lockCeStorage(int i) throws RemoteException;

    void mkdirs(String str, String str2) throws RemoteException;

    void mount(String str) throws RemoteException;

    void mountObb(String str, String str2, IObbActionListener iObbActionListener, int i, ObbInfo obbInfo) throws RemoteException;

    AppFuseMount mountProxyFileDescriptorBridge() throws RemoteException;

    boolean needsCheckpoint() throws RemoteException;

    void notifyAppIoBlocked(String str, int i, int i2, int i3) throws RemoteException;

    void notifyAppIoResumed(String str, int i, int i2, int i3) throws RemoteException;

    ParcelFileDescriptor openProxyFileDescriptor(int i, int i2, int i3) throws RemoteException;

    void partitionMixed(String str, int i) throws RemoteException;

    void partitionPrivate(String str) throws RemoteException;

    void partitionPublic(String str) throws RemoteException;

    void preDestroyUser(int i, String str) throws RemoteException;

    void prepareUserStorage(String str, int i, int i2) throws RemoteException;

    long queryCompressArg(int i, String str) throws RemoteException;

    void queryPackage(String str, int i, String str2, String str3, IPackageBackupRestoreObserverCallback iPackageBackupRestoreObserverCallback) throws RemoteException;

    void registerListener(IStorageEventListener iStorageEventListener) throws RemoteException;

    void rmFile(String str) throws RemoteException;

    void runCompressApp(int i, String str, long j, ICompressProgress iCompressProgress) throws RemoteException;

    void runDecompressApp(int i, String str) throws RemoteException;

    void runDefragment() throws RemoteException;

    void runIdleMaintenance() throws RemoteException;

    void runMaintenance() throws RemoteException;

    void setCeStorageProtection(int i, byte[] bArr) throws RemoteException;

    void setCloudMediaProvider(String str) throws RemoteException;

    void setDebugFlags(int i, int i2) throws RemoteException;

    void setPrimaryStorageUuid(String str, IPackageMoveObserver iPackageMoveObserver) throws RemoteException;

    void setVolumeNickname(String str, String str2) throws RemoteException;

    void setVolumeUserFlags(String str, int i, int i2) throws RemoteException;

    void shutdown(IStorageShutdownObserver iStorageShutdownObserver) throws RemoteException;

    void startCheckpoint(int i) throws RemoteException;

    boolean supportsCheckpoint() throws RemoteException;

    void unlockCeStorage(int i, byte[] bArr) throws RemoteException;

    void unmount(String str) throws RemoteException;

    void unmountObb(String str, boolean z, IObbActionListener iObbActionListener, int i) throws RemoteException;

    void unregisterListener(IStorageEventListener iStorageEventListener) throws RemoteException;

    int vlftpListFile(String str, int i, int i2, int i3, String str2, String[] strArr, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) throws RemoteException;

    long vlftpReadFile(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, int i) throws RemoteException;

    int vlftpRestoreFile(String str, int i, boolean z, String str2, String str3, IPackageBackupRestoreObserverCallback iPackageBackupRestoreObserverCallback) throws RemoteException;

    public static class Default implements IStorageManager {
        @Override // android.os.storage.IStorageManager
        public void registerListener(IStorageEventListener listener) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void unregisterListener(IStorageEventListener listener) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void shutdown(IStorageShutdownObserver observer) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void mountObb(String rawPath, String canonicalPath, IObbActionListener token, int nonce, ObbInfo obbInfo) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void unmountObb(String rawPath, boolean force, IObbActionListener token, int nonce) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public boolean isObbMounted(String rawPath) throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public String getMountedObbPath(String rawPath) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public StorageVolume[] getVolumeList(int userId, String callingPackage, int flags) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public void mkdirs(String callingPkg, String path) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public long lastMaintenance() throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public void runMaintenance() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public DiskInfo[] getDisks() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public VolumeInfo[] getVolumes(int flags) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public VolumeRecord[] getVolumeRecords(int flags) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public void mount(String volId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void unmount(String volId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void format(String volId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void partitionPublic(String diskId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void partitionPrivate(String diskId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void partitionMixed(String diskId, int ratio) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void setVolumeNickname(String fsUuid, String nickname) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void setVolumeUserFlags(String fsUuid, int flags, int mask) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void forgetVolume(String fsUuid) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void forgetAllVolumes() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public String getPrimaryStorageUuid() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public void setPrimaryStorageUuid(String volumeUuid, IPackageMoveObserver callback) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void benchmark(String volId, IVoldTaskListener listener) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void setDebugFlags(int flags, int mask) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void createUserStorageKeys(int userId, boolean ephemeral) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void destroyUserStorageKeys(int userId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void unlockCeStorage(int userId, byte[] secret) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void lockCeStorage(int userId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public boolean isCeStorageUnlocked(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public void prepareUserStorage(String volumeUuid, int userId, int flags) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void destroyUserStorage(String volumeUuid, int userId, int flags) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void setCeStorageProtection(int userId, byte[] secret) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void fstrim(int flags, IVoldTaskListener listener) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public AppFuseMount mountProxyFileDescriptorBridge() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public ParcelFileDescriptor openProxyFileDescriptor(int mountPointId, int fileId, int mode) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public long getCacheQuotaBytes(String volumeUuid, int uid) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public long getCacheSizeBytes(String volumeUuid, int uid) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public long getAllocatableBytes(String volumeUuid, int flags, String callingPackage) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public void allocateBytes(String volumeUuid, long bytes, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void runIdleMaintenance() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void abortIdleMaintenance() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void commitChanges() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public boolean supportsCheckpoint() throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public void startCheckpoint(int numTries) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public boolean needsCheckpoint() throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public void abortChanges(String message, boolean retry) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void fixupAppDir(String path) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void disableAppDataIsolation(String pkgName, int pid, int userId) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public PendingIntent getManageSpaceActivityIntent(String packageName, int requestCode) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public void notifyAppIoBlocked(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void notifyAppIoResumed(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public int getExternalStorageMountMode(int uid, String packageName) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public boolean isAppIoBlocked(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public void setCloudMediaProvider(String authority) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public String getCloudMediaProvider() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public long getInternalStorageBlockDeviceSize() throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public int getInternalStorageRemainingLifetime() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public void fixupDir(String path, int uid, int gid) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public boolean isTestApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.os.storage.IStorageManager
        public void runDefragment() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void abortDefragment() throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void getDuInfo(String path, IStorageDuCallBack cb) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void rmFile(String path) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public int checkFileExists(String filePath) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public void preDestroyUser(int userId, String volumeUuid) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void queryPackage(String packageName, int userId, String sourcePath, String targetFilePath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void backupPackage(String packageName, int userId, String sourcePath, long version, String targetDirPath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public int getNativeBackupVersion() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public long vlftpReadFile(ParcelFileDescriptor readPipe, ParcelFileDescriptor writePipe, int bufferSize) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public int vlftpListFile(String packageName, int userId, int autoList, int filterType, String toListPath, String[] skipListDirs, ParcelFileDescriptor readPipe, ParcelFileDescriptor writePipe) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public int vlftpRestoreFile(String packageName, int userId, boolean needDelete, String srcPath, String dstPath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public int getNativeVlftpVersion() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IStorageManager
        public String getAppStatus(int userId, String packageName) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public CompressStatus getCompressStatus() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IStorageManager
        public long getAppToSaveBytes(int userId, String packageName) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public void runCompressApp(int userId, String packageName, long compressArg, ICompressProgress callBack) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public void runDecompressApp(int userId, String packageName) throws RemoteException {
        }

        @Override // android.os.storage.IStorageManager
        public long queryCompressArg(int userId, String packageName) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public long getAppBytesByStSize(int userId, String packageName) throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IStorageManager
        public long getDataBytesByStSize(int userId, String packageName) throws RemoteException {
            return 0L;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IStorageManager {
        public static final String DESCRIPTOR = "android.os.storage.IStorageManager";
        static final int TRANSACTION_abortChanges = 88;
        static final int TRANSACTION_abortDefragment = 104;
        static final int TRANSACTION_abortIdleMaintenance = 81;
        static final int TRANSACTION_allocateBytes = 79;
        static final int TRANSACTION_backupPackage = 110;
        static final int TRANSACTION_benchmark = 60;
        static final int TRANSACTION_checkFileExists = 107;
        static final int TRANSACTION_commitChanges = 84;
        static final int TRANSACTION_createUserStorageKeys = 62;
        static final int TRANSACTION_destroyUserStorage = 68;
        static final int TRANSACTION_destroyUserStorageKeys = 63;
        static final int TRANSACTION_disableAppDataIsolation = 91;
        static final int TRANSACTION_fixupAppDir = 90;
        static final int TRANSACTION_fixupDir = 101;
        static final int TRANSACTION_forgetAllVolumes = 57;
        static final int TRANSACTION_forgetVolume = 56;
        static final int TRANSACTION_format = 50;
        static final int TRANSACTION_fstrim = 73;
        static final int TRANSACTION_getAllocatableBytes = 78;
        static final int TRANSACTION_getAppBytesByStSize = 122;
        static final int TRANSACTION_getAppStatus = 116;
        static final int TRANSACTION_getAppToSaveBytes = 118;
        static final int TRANSACTION_getCacheQuotaBytes = 76;
        static final int TRANSACTION_getCacheSizeBytes = 77;
        static final int TRANSACTION_getCloudMediaProvider = 98;
        static final int TRANSACTION_getCompressStatus = 117;
        static final int TRANSACTION_getDataBytesByStSize = 123;
        static final int TRANSACTION_getDisks = 45;
        static final int TRANSACTION_getDuInfo = 105;
        static final int TRANSACTION_getExternalStorageMountMode = 95;
        static final int TRANSACTION_getInternalStorageBlockDeviceSize = 99;
        static final int TRANSACTION_getInternalStorageRemainingLifetime = 100;
        static final int TRANSACTION_getManageSpaceActivityIntent = 92;
        static final int TRANSACTION_getMountedObbPath = 25;
        static final int TRANSACTION_getNativeBackupVersion = 111;
        static final int TRANSACTION_getNativeVlftpVersion = 115;
        static final int TRANSACTION_getPrimaryStorageUuid = 58;
        static final int TRANSACTION_getVolumeList = 30;
        static final int TRANSACTION_getVolumeRecords = 47;
        static final int TRANSACTION_getVolumes = 46;
        static final int TRANSACTION_isAppIoBlocked = 96;
        static final int TRANSACTION_isCeStorageUnlocked = 66;
        static final int TRANSACTION_isObbMounted = 24;
        static final int TRANSACTION_isTestApp = 102;
        static final int TRANSACTION_lastMaintenance = 42;
        static final int TRANSACTION_lockCeStorage = 65;
        static final int TRANSACTION_mkdirs = 35;
        static final int TRANSACTION_mount = 48;
        static final int TRANSACTION_mountObb = 22;
        static final int TRANSACTION_mountProxyFileDescriptorBridge = 74;
        static final int TRANSACTION_needsCheckpoint = 87;
        static final int TRANSACTION_notifyAppIoBlocked = 93;
        static final int TRANSACTION_notifyAppIoResumed = 94;
        static final int TRANSACTION_openProxyFileDescriptor = 75;
        static final int TRANSACTION_partitionMixed = 53;
        static final int TRANSACTION_partitionPrivate = 52;
        static final int TRANSACTION_partitionPublic = 51;
        static final int TRANSACTION_preDestroyUser = 108;
        static final int TRANSACTION_prepareUserStorage = 67;
        static final int TRANSACTION_queryCompressArg = 121;
        static final int TRANSACTION_queryPackage = 109;
        static final int TRANSACTION_registerListener = 1;
        static final int TRANSACTION_rmFile = 106;
        static final int TRANSACTION_runCompressApp = 119;
        static final int TRANSACTION_runDecompressApp = 120;
        static final int TRANSACTION_runDefragment = 103;
        static final int TRANSACTION_runIdleMaintenance = 80;
        static final int TRANSACTION_runMaintenance = 43;
        static final int TRANSACTION_setCeStorageProtection = 71;
        static final int TRANSACTION_setCloudMediaProvider = 97;
        static final int TRANSACTION_setDebugFlags = 61;
        static final int TRANSACTION_setPrimaryStorageUuid = 59;
        static final int TRANSACTION_setVolumeNickname = 54;
        static final int TRANSACTION_setVolumeUserFlags = 55;
        static final int TRANSACTION_shutdown = 20;
        static final int TRANSACTION_startCheckpoint = 86;
        static final int TRANSACTION_supportsCheckpoint = 85;
        static final int TRANSACTION_unlockCeStorage = 64;
        static final int TRANSACTION_unmount = 49;
        static final int TRANSACTION_unmountObb = 23;
        static final int TRANSACTION_unregisterListener = 2;
        static final int TRANSACTION_vlftpListFile = 113;
        static final int TRANSACTION_vlftpReadFile = 112;
        static final int TRANSACTION_vlftpRestoreFile = 114;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IStorageManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IStorageManager)) {
                return (IStorageManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "registerListener";
                case 2:
                    return "unregisterListener";
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 21:
                case 26:
                case 27:
                case 28:
                case 29:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 44:
                case 69:
                case 70:
                case 72:
                case 82:
                case 83:
                case 89:
                default:
                    return null;
                case 20:
                    return "shutdown";
                case 22:
                    return "mountObb";
                case 23:
                    return "unmountObb";
                case 24:
                    return "isObbMounted";
                case 25:
                    return "getMountedObbPath";
                case 30:
                    return "getVolumeList";
                case 35:
                    return "mkdirs";
                case 42:
                    return "lastMaintenance";
                case 43:
                    return "runMaintenance";
                case 45:
                    return "getDisks";
                case 46:
                    return "getVolumes";
                case 47:
                    return "getVolumeRecords";
                case 48:
                    return "mount";
                case 49:
                    return "unmount";
                case 50:
                    return Telephony.CellBroadcasts.MESSAGE_FORMAT;
                case 51:
                    return "partitionPublic";
                case 52:
                    return "partitionPrivate";
                case 53:
                    return "partitionMixed";
                case 54:
                    return "setVolumeNickname";
                case 55:
                    return "setVolumeUserFlags";
                case 56:
                    return "forgetVolume";
                case 57:
                    return "forgetAllVolumes";
                case 58:
                    return "getPrimaryStorageUuid";
                case 59:
                    return "setPrimaryStorageUuid";
                case 60:
                    return "benchmark";
                case 61:
                    return "setDebugFlags";
                case 62:
                    return "createUserStorageKeys";
                case 63:
                    return "destroyUserStorageKeys";
                case 64:
                    return "unlockCeStorage";
                case 65:
                    return "lockCeStorage";
                case 66:
                    return "isCeStorageUnlocked";
                case 67:
                    return "prepareUserStorage";
                case 68:
                    return "destroyUserStorage";
                case 71:
                    return "setCeStorageProtection";
                case 73:
                    return "fstrim";
                case 74:
                    return "mountProxyFileDescriptorBridge";
                case 75:
                    return "openProxyFileDescriptor";
                case 76:
                    return "getCacheQuotaBytes";
                case 77:
                    return "getCacheSizeBytes";
                case 78:
                    return "getAllocatableBytes";
                case 79:
                    return "allocateBytes";
                case 80:
                    return "runIdleMaintenance";
                case 81:
                    return "abortIdleMaintenance";
                case 84:
                    return "commitChanges";
                case 85:
                    return "supportsCheckpoint";
                case 86:
                    return "startCheckpoint";
                case 87:
                    return "needsCheckpoint";
                case 88:
                    return "abortChanges";
                case 90:
                    return "fixupAppDir";
                case 91:
                    return "disableAppDataIsolation";
                case 92:
                    return "getManageSpaceActivityIntent";
                case 93:
                    return "notifyAppIoBlocked";
                case 94:
                    return "notifyAppIoResumed";
                case 95:
                    return "getExternalStorageMountMode";
                case 96:
                    return "isAppIoBlocked";
                case 97:
                    return "setCloudMediaProvider";
                case 98:
                    return "getCloudMediaProvider";
                case 99:
                    return "getInternalStorageBlockDeviceSize";
                case 100:
                    return "getInternalStorageRemainingLifetime";
                case 101:
                    return "fixupDir";
                case 102:
                    return "isTestApp";
                case 103:
                    return "runDefragment";
                case 104:
                    return "abortDefragment";
                case 105:
                    return "getDuInfo";
                case 106:
                    return "rmFile";
                case 107:
                    return "checkFileExists";
                case 108:
                    return "preDestroyUser";
                case 109:
                    return "queryPackage";
                case 110:
                    return "backupPackage";
                case 111:
                    return "getNativeBackupVersion";
                case 112:
                    return "vlftpReadFile";
                case 113:
                    return "vlftpListFile";
                case 114:
                    return "vlftpRestoreFile";
                case 115:
                    return "getNativeVlftpVersion";
                case 116:
                    return "getAppStatus";
                case 117:
                    return "getCompressStatus";
                case 118:
                    return "getAppToSaveBytes";
                case 119:
                    return "runCompressApp";
                case 120:
                    return "runDecompressApp";
                case 121:
                    return "queryCompressArg";
                case 122:
                    return "getAppBytesByStSize";
                case 123:
                    return "getDataBytesByStSize";
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IStorageEventListener _arg0 = IStorageEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    IStorageEventListener _arg02 = IStorageEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterListener(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 21:
                case 26:
                case 27:
                case 28:
                case 29:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 44:
                case 69:
                case 70:
                case 72:
                case 82:
                case 83:
                case 89:
                default:
                    return super.onTransact(code, data, reply, flags);
                case 20:
                    IStorageShutdownObserver _arg03 = IStorageShutdownObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    shutdown(_arg03);
                    reply.writeNoException();
                    return true;
                case 22:
                    String _arg04 = data.readString();
                    String _arg1 = data.readString();
                    IObbActionListener _arg2 = IObbActionListener.Stub.asInterface(data.readStrongBinder());
                    int _arg3 = data.readInt();
                    ObbInfo _arg4 = (ObbInfo) data.readTypedObject(ObbInfo.CREATOR);
                    data.enforceNoDataAvail();
                    mountObb(_arg04, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 23:
                    String _arg05 = data.readString();
                    boolean _arg12 = data.readBoolean();
                    IObbActionListener _arg22 = IObbActionListener.Stub.asInterface(data.readStrongBinder());
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    unmountObb(_arg05, _arg12, _arg22, _arg32);
                    reply.writeNoException();
                    return true;
                case 24:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = isObbMounted(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 25:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    String _result2 = getMountedObbPath(_arg07);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 30:
                    int _arg08 = data.readInt();
                    String _arg13 = data.readString();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    StorageVolume[] _result3 = getVolumeList(_arg08, _arg13, _arg23);
                    reply.writeNoException();
                    reply.writeTypedArray(_result3, 1);
                    return true;
                case 35:
                    String _arg09 = data.readString();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    mkdirs(_arg09, _arg14);
                    reply.writeNoException();
                    return true;
                case 42:
                    long _result4 = lastMaintenance();
                    reply.writeNoException();
                    reply.writeLong(_result4);
                    return true;
                case 43:
                    runMaintenance();
                    reply.writeNoException();
                    return true;
                case 45:
                    DiskInfo[] _result5 = getDisks();
                    reply.writeNoException();
                    reply.writeTypedArray(_result5, 1);
                    return true;
                case 46:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    VolumeInfo[] _result6 = getVolumes(_arg010);
                    reply.writeNoException();
                    reply.writeTypedArray(_result6, 1);
                    return true;
                case 47:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    VolumeRecord[] _result7 = getVolumeRecords(_arg011);
                    reply.writeNoException();
                    reply.writeTypedArray(_result7, 1);
                    return true;
                case 48:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    mount(_arg012);
                    reply.writeNoException();
                    return true;
                case 49:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    unmount(_arg013);
                    reply.writeNoException();
                    return true;
                case 50:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    format(_arg014);
                    reply.writeNoException();
                    return true;
                case 51:
                    String _arg015 = data.readString();
                    data.enforceNoDataAvail();
                    partitionPublic(_arg015);
                    reply.writeNoException();
                    return true;
                case 52:
                    String _arg016 = data.readString();
                    data.enforceNoDataAvail();
                    partitionPrivate(_arg016);
                    reply.writeNoException();
                    return true;
                case 53:
                    String _arg017 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    partitionMixed(_arg017, _arg15);
                    reply.writeNoException();
                    return true;
                case 54:
                    String _arg018 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    setVolumeNickname(_arg018, _arg16);
                    reply.writeNoException();
                    return true;
                case 55:
                    String _arg019 = data.readString();
                    int _arg17 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    setVolumeUserFlags(_arg019, _arg17, _arg24);
                    reply.writeNoException();
                    return true;
                case 56:
                    String _arg020 = data.readString();
                    data.enforceNoDataAvail();
                    forgetVolume(_arg020);
                    reply.writeNoException();
                    return true;
                case 57:
                    forgetAllVolumes();
                    reply.writeNoException();
                    return true;
                case 58:
                    String _result8 = getPrimaryStorageUuid();
                    reply.writeNoException();
                    reply.writeString(_result8);
                    return true;
                case 59:
                    String _arg021 = data.readString();
                    IPackageMoveObserver _arg18 = IPackageMoveObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setPrimaryStorageUuid(_arg021, _arg18);
                    reply.writeNoException();
                    return true;
                case 60:
                    String _arg022 = data.readString();
                    IVoldTaskListener _arg19 = IVoldTaskListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    benchmark(_arg022, _arg19);
                    reply.writeNoException();
                    return true;
                case 61:
                    int _arg023 = data.readInt();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    setDebugFlags(_arg023, _arg110);
                    reply.writeNoException();
                    return true;
                case 62:
                    int _arg024 = data.readInt();
                    boolean _arg111 = data.readBoolean();
                    data.enforceNoDataAvail();
                    createUserStorageKeys(_arg024, _arg111);
                    reply.writeNoException();
                    return true;
                case 63:
                    int _arg025 = data.readInt();
                    data.enforceNoDataAvail();
                    destroyUserStorageKeys(_arg025);
                    reply.writeNoException();
                    return true;
                case 64:
                    int _arg026 = data.readInt();
                    byte[] _arg112 = data.createByteArray();
                    data.enforceNoDataAvail();
                    unlockCeStorage(_arg026, _arg112);
                    reply.writeNoException();
                    return true;
                case 65:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    lockCeStorage(_arg027);
                    reply.writeNoException();
                    return true;
                case 66:
                    int _arg028 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = isCeStorageUnlocked(_arg028);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 67:
                    String _arg029 = data.readString();
                    int _arg113 = data.readInt();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    prepareUserStorage(_arg029, _arg113, _arg25);
                    reply.writeNoException();
                    return true;
                case 68:
                    String _arg030 = data.readString();
                    int _arg114 = data.readInt();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    destroyUserStorage(_arg030, _arg114, _arg26);
                    reply.writeNoException();
                    return true;
                case 71:
                    int _arg031 = data.readInt();
                    byte[] _arg115 = data.createByteArray();
                    data.enforceNoDataAvail();
                    setCeStorageProtection(_arg031, _arg115);
                    reply.writeNoException();
                    return true;
                case 73:
                    int _arg032 = data.readInt();
                    IVoldTaskListener _arg116 = IVoldTaskListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    fstrim(_arg032, _arg116);
                    reply.writeNoException();
                    return true;
                case 74:
                    AppFuseMount _result10 = mountProxyFileDescriptorBridge();
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 75:
                    int _arg033 = data.readInt();
                    int _arg117 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result11 = openProxyFileDescriptor(_arg033, _arg117, _arg27);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 76:
                    String _arg034 = data.readString();
                    int _arg118 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result12 = getCacheQuotaBytes(_arg034, _arg118);
                    reply.writeNoException();
                    reply.writeLong(_result12);
                    return true;
                case 77:
                    String _arg035 = data.readString();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result13 = getCacheSizeBytes(_arg035, _arg119);
                    reply.writeNoException();
                    reply.writeLong(_result13);
                    return true;
                case 78:
                    String _arg036 = data.readString();
                    int _arg120 = data.readInt();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    long _result14 = getAllocatableBytes(_arg036, _arg120, _arg28);
                    reply.writeNoException();
                    reply.writeLong(_result14);
                    return true;
                case 79:
                    String _arg037 = data.readString();
                    long _arg121 = data.readLong();
                    int _arg29 = data.readInt();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    allocateBytes(_arg037, _arg121, _arg29, _arg33);
                    reply.writeNoException();
                    return true;
                case 80:
                    runIdleMaintenance();
                    reply.writeNoException();
                    return true;
                case 81:
                    abortIdleMaintenance();
                    reply.writeNoException();
                    return true;
                case 84:
                    commitChanges();
                    reply.writeNoException();
                    return true;
                case 85:
                    boolean _result15 = supportsCheckpoint();
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 86:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    startCheckpoint(_arg038);
                    reply.writeNoException();
                    return true;
                case 87:
                    boolean _result16 = needsCheckpoint();
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 88:
                    String _arg039 = data.readString();
                    boolean _arg122 = data.readBoolean();
                    data.enforceNoDataAvail();
                    abortChanges(_arg039, _arg122);
                    reply.writeNoException();
                    return true;
                case 90:
                    String _arg040 = data.readString();
                    data.enforceNoDataAvail();
                    fixupAppDir(_arg040);
                    reply.writeNoException();
                    return true;
                case 91:
                    String _arg041 = data.readString();
                    int _arg123 = data.readInt();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    disableAppDataIsolation(_arg041, _arg123, _arg210);
                    reply.writeNoException();
                    return true;
                case 92:
                    String _arg042 = data.readString();
                    int _arg124 = data.readInt();
                    data.enforceNoDataAvail();
                    PendingIntent _result17 = getManageSpaceActivityIntent(_arg042, _arg124);
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 93:
                    String _arg043 = data.readString();
                    int _arg125 = data.readInt();
                    int _arg211 = data.readInt();
                    int _arg34 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyAppIoBlocked(_arg043, _arg125, _arg211, _arg34);
                    reply.writeNoException();
                    return true;
                case 94:
                    String _arg044 = data.readString();
                    int _arg126 = data.readInt();
                    int _arg212 = data.readInt();
                    int _arg35 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyAppIoResumed(_arg044, _arg126, _arg212, _arg35);
                    reply.writeNoException();
                    return true;
                case 95:
                    int _arg045 = data.readInt();
                    String _arg127 = data.readString();
                    data.enforceNoDataAvail();
                    int _result18 = getExternalStorageMountMode(_arg045, _arg127);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 96:
                    String _arg046 = data.readString();
                    int _arg128 = data.readInt();
                    int _arg213 = data.readInt();
                    int _arg36 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result19 = isAppIoBlocked(_arg046, _arg128, _arg213, _arg36);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 97:
                    String _arg047 = data.readString();
                    data.enforceNoDataAvail();
                    setCloudMediaProvider(_arg047);
                    reply.writeNoException();
                    return true;
                case 98:
                    String _result20 = getCloudMediaProvider();
                    reply.writeNoException();
                    reply.writeString(_result20);
                    return true;
                case 99:
                    long _result21 = getInternalStorageBlockDeviceSize();
                    reply.writeNoException();
                    reply.writeLong(_result21);
                    return true;
                case 100:
                    int _result22 = getInternalStorageRemainingLifetime();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 101:
                    String _arg048 = data.readString();
                    int _arg129 = data.readInt();
                    int _arg214 = data.readInt();
                    data.enforceNoDataAvail();
                    fixupDir(_arg048, _arg129, _arg214);
                    reply.writeNoException();
                    return true;
                case 102:
                    String _arg049 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result23 = isTestApp(_arg049);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 103:
                    runDefragment();
                    reply.writeNoException();
                    return true;
                case 104:
                    abortDefragment();
                    reply.writeNoException();
                    return true;
                case 105:
                    String _arg050 = data.readString();
                    IStorageDuCallBack _arg130 = IStorageDuCallBack.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    getDuInfo(_arg050, _arg130);
                    reply.writeNoException();
                    return true;
                case 106:
                    String _arg051 = data.readString();
                    data.enforceNoDataAvail();
                    rmFile(_arg051);
                    reply.writeNoException();
                    return true;
                case 107:
                    String _arg052 = data.readString();
                    data.enforceNoDataAvail();
                    int _result24 = checkFileExists(_arg052);
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 108:
                    int _arg053 = data.readInt();
                    String _arg131 = data.readString();
                    data.enforceNoDataAvail();
                    preDestroyUser(_arg053, _arg131);
                    reply.writeNoException();
                    return true;
                case 109:
                    String _arg054 = data.readString();
                    int _arg132 = data.readInt();
                    String _arg215 = data.readString();
                    String _arg37 = data.readString();
                    IPackageBackupRestoreObserverCallback _arg42 = IPackageBackupRestoreObserverCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    queryPackage(_arg054, _arg132, _arg215, _arg37, _arg42);
                    reply.writeNoException();
                    return true;
                case 110:
                    String _arg055 = data.readString();
                    int _arg133 = data.readInt();
                    String _arg216 = data.readString();
                    long _arg38 = data.readLong();
                    String _arg43 = data.readString();
                    IPackageBackupRestoreObserverCallback _arg5 = IPackageBackupRestoreObserverCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    backupPackage(_arg055, _arg133, _arg216, _arg38, _arg43, _arg5);
                    reply.writeNoException();
                    return true;
                case 111:
                    int _result25 = getNativeBackupVersion();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 112:
                    ParcelFileDescriptor _arg056 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    ParcelFileDescriptor _arg134 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    int _arg217 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result26 = vlftpReadFile(_arg056, _arg134, _arg217);
                    reply.writeNoException();
                    reply.writeLong(_result26);
                    return true;
                case 113:
                    String _arg057 = data.readString();
                    int _arg135 = data.readInt();
                    int _arg218 = data.readInt();
                    int _arg39 = data.readInt();
                    String _arg44 = data.readString();
                    String[] _arg52 = data.createStringArray();
                    ParcelFileDescriptor _arg6 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    ParcelFileDescriptor _arg7 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    data.enforceNoDataAvail();
                    int _result27 = vlftpListFile(_arg057, _arg135, _arg218, _arg39, _arg44, _arg52, _arg6, _arg7);
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    return true;
                case 114:
                    String _arg058 = data.readString();
                    int _arg136 = data.readInt();
                    boolean _arg219 = data.readBoolean();
                    String _arg310 = data.readString();
                    String _arg45 = data.readString();
                    IPackageBackupRestoreObserverCallback _arg53 = IPackageBackupRestoreObserverCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result28 = vlftpRestoreFile(_arg058, _arg136, _arg219, _arg310, _arg45, _arg53);
                    reply.writeNoException();
                    reply.writeInt(_result28);
                    return true;
                case 115:
                    int _result29 = getNativeVlftpVersion();
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 116:
                    int _arg059 = data.readInt();
                    String _arg137 = data.readString();
                    data.enforceNoDataAvail();
                    String _result30 = getAppStatus(_arg059, _arg137);
                    reply.writeNoException();
                    reply.writeString(_result30);
                    return true;
                case 117:
                    CompressStatus _result31 = getCompressStatus();
                    reply.writeNoException();
                    reply.writeTypedObject(_result31, 1);
                    return true;
                case 118:
                    int _arg060 = data.readInt();
                    String _arg138 = data.readString();
                    data.enforceNoDataAvail();
                    long _result32 = getAppToSaveBytes(_arg060, _arg138);
                    reply.writeNoException();
                    reply.writeLong(_result32);
                    return true;
                case 119:
                    int _arg061 = data.readInt();
                    String _arg139 = data.readString();
                    long _arg220 = data.readLong();
                    ICompressProgress _arg311 = ICompressProgress.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    runCompressApp(_arg061, _arg139, _arg220, _arg311);
                    reply.writeNoException();
                    return true;
                case 120:
                    int _arg062 = data.readInt();
                    String _arg140 = data.readString();
                    data.enforceNoDataAvail();
                    runDecompressApp(_arg062, _arg140);
                    reply.writeNoException();
                    return true;
                case 121:
                    int _arg063 = data.readInt();
                    String _arg141 = data.readString();
                    data.enforceNoDataAvail();
                    long _result33 = queryCompressArg(_arg063, _arg141);
                    reply.writeNoException();
                    reply.writeLong(_result33);
                    return true;
                case 122:
                    int _arg064 = data.readInt();
                    String _arg142 = data.readString();
                    data.enforceNoDataAvail();
                    long _result34 = getAppBytesByStSize(_arg064, _arg142);
                    reply.writeNoException();
                    reply.writeLong(_result34);
                    return true;
                case 123:
                    int _arg065 = data.readInt();
                    String _arg143 = data.readString();
                    data.enforceNoDataAvail();
                    long _result35 = getDataBytesByStSize(_arg065, _arg143);
                    reply.writeNoException();
                    reply.writeLong(_result35);
                    return true;
            }
        }

        private static class Proxy implements IStorageManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.os.storage.IStorageManager
            public void registerListener(IStorageEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void unregisterListener(IStorageEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void shutdown(IStorageShutdownObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void mountObb(String rawPath, String canonicalPath, IObbActionListener token, int nonce, ObbInfo obbInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(rawPath);
                    _data.writeString(canonicalPath);
                    _data.writeStrongInterface(token);
                    _data.writeInt(nonce);
                    _data.writeTypedObject(obbInfo, 0);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void unmountObb(String rawPath, boolean force, IObbActionListener token, int nonce) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(rawPath);
                    _data.writeBoolean(force);
                    _data.writeStrongInterface(token);
                    _data.writeInt(nonce);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean isObbMounted(String rawPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(rawPath);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public String getMountedObbPath(String rawPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(rawPath);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public StorageVolume[] getVolumeList(int userId, String callingPackage, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(callingPackage);
                    _data.writeInt(flags);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    StorageVolume[] _result = (StorageVolume[]) _reply.createTypedArray(StorageVolume.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void mkdirs(String callingPkg, String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(path);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long lastMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void runMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public DiskInfo[] getDisks() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    DiskInfo[] _result = (DiskInfo[]) _reply.createTypedArray(DiskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public VolumeInfo[] getVolumes(int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    VolumeInfo[] _result = (VolumeInfo[]) _reply.createTypedArray(VolumeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public VolumeRecord[] getVolumeRecords(int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    VolumeRecord[] _result = (VolumeRecord[]) _reply.createTypedArray(VolumeRecord.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void mount(String volId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void unmount(String volId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volId);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void format(String volId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volId);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void partitionPublic(String diskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(diskId);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void partitionPrivate(String diskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(diskId);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void partitionMixed(String diskId, int ratio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(diskId);
                    _data.writeInt(ratio);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setVolumeNickname(String fsUuid, String nickname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(fsUuid);
                    _data.writeString(nickname);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setVolumeUserFlags(String fsUuid, int flags, int mask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(fsUuid);
                    _data.writeInt(flags);
                    _data.writeInt(mask);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void forgetVolume(String fsUuid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(fsUuid);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void forgetAllVolumes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public String getPrimaryStorageUuid() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setPrimaryStorageUuid(String volumeUuid, IPackageMoveObserver callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void benchmark(String volId, IVoldTaskListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setDebugFlags(int flags, int mask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    _data.writeInt(mask);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void createUserStorageKeys(int userId, boolean ephemeral) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(ephemeral);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void destroyUserStorageKeys(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void unlockCeStorage(int userId, byte[] secret) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeByteArray(secret);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void lockCeStorage(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean isCeStorageUnlocked(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void prepareUserStorage(String volumeUuid, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void destroyUserStorage(String volumeUuid, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setCeStorageProtection(int userId, byte[] secret) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeByteArray(secret);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void fstrim(int flags, IVoldTaskListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public AppFuseMount mountProxyFileDescriptorBridge() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    AppFuseMount _result = (AppFuseMount) _reply.readTypedObject(AppFuseMount.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public ParcelFileDescriptor openProxyFileDescriptor(int mountPointId, int fileId, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mountPointId);
                    _data.writeInt(fileId);
                    _data.writeInt(mode);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getCacheQuotaBytes(String volumeUuid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(uid);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getCacheSizeBytes(String volumeUuid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(uid);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getAllocatableBytes(String volumeUuid, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void allocateBytes(String volumeUuid, long bytes, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeLong(bytes);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void runIdleMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void abortIdleMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void commitChanges() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean supportsCheckpoint() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void startCheckpoint(int numTries) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(numTries);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean needsCheckpoint() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void abortChanges(String message, boolean retry) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(message);
                    _data.writeBoolean(retry);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void fixupAppDir(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void disableAppDataIsolation(String pkgName, int pid, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(pid);
                    _data.writeInt(userId);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public PendingIntent getManageSpaceActivityIntent(String packageName, int requestCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(requestCode);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    PendingIntent _result = (PendingIntent) _reply.readTypedObject(PendingIntent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void notifyAppIoBlocked(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(uid);
                    _data.writeInt(tid);
                    _data.writeInt(reason);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void notifyAppIoResumed(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(uid);
                    _data.writeInt(tid);
                    _data.writeInt(reason);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int getExternalStorageMountMode(int uid, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean isAppIoBlocked(String volumeUuid, int uid, int tid, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(volumeUuid);
                    _data.writeInt(uid);
                    _data.writeInt(tid);
                    _data.writeInt(reason);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void setCloudMediaProvider(String authority) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(authority);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public String getCloudMediaProvider() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getInternalStorageBlockDeviceSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int getInternalStorageRemainingLifetime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void fixupDir(String path, int uid, int gid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeInt(uid);
                    _data.writeInt(gid);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public boolean isTestApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void runDefragment() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void abortDefragment() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void getDuInfo(String path, IStorageDuCallBack cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void rmFile(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int checkFileExists(String filePath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(filePath);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void preDestroyUser(int userId, String volumeUuid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(volumeUuid);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void queryPackage(String packageName, int userId, String sourcePath, String targetFilePath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(sourcePath);
                    _data.writeString(targetFilePath);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void backupPackage(String packageName, int userId, String sourcePath, long version, String targetDirPath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(sourcePath);
                    _data.writeLong(version);
                    _data.writeString(targetDirPath);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int getNativeBackupVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long vlftpReadFile(ParcelFileDescriptor readPipe, ParcelFileDescriptor writePipe, int bufferSize) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(readPipe, 0);
                    _data.writeTypedObject(writePipe, 0);
                    _data.writeInt(bufferSize);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int vlftpListFile(String packageName, int userId, int autoList, int filterType, String toListPath, String[] skipListDirs, ParcelFileDescriptor readPipe, ParcelFileDescriptor writePipe) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(autoList);
                    _data.writeInt(filterType);
                    _data.writeString(toListPath);
                    _data.writeStringArray(skipListDirs);
                    _data.writeTypedObject(readPipe, 0);
                    _data.writeTypedObject(writePipe, 0);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int vlftpRestoreFile(String packageName, int userId, boolean needDelete, String srcPath, String dstPath, IPackageBackupRestoreObserverCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeBoolean(needDelete);
                    _data.writeString(srcPath);
                    _data.writeString(dstPath);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public int getNativeVlftpVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public String getAppStatus(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public CompressStatus getCompressStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    CompressStatus _result = (CompressStatus) _reply.readTypedObject(CompressStatus.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getAppToSaveBytes(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void runCompressApp(int userId, String packageName, long compressArg, ICompressProgress callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    _data.writeLong(compressArg);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public void runDecompressApp(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long queryCompressArg(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getAppBytesByStSize(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IStorageManager
            public long getDataBytesByStSize(int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void shutdown_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.SHUTDOWN, getCallingPid(), getCallingUid());
        }

        protected void runMaintenance_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void mount_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void unmount_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void format_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void partitionPublic_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void partitionPrivate_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void partitionMixed_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void setVolumeNickname_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void setVolumeUserFlags_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void forgetVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void forgetAllVolumes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void setPrimaryStorageUuid_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void benchmark_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void setDebugFlags_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_UNMOUNT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void createUserStorageKeys_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void destroyUserStorageKeys_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void unlockCeStorage_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void lockCeStorage_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void prepareUserStorage_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void destroyUserStorage_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void setCeStorageProtection_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STORAGE_INTERNAL, getCallingPid(), getCallingUid());
        }

        protected void fstrim_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void needsCheckpoint_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MOUNT_FORMAT_FILESYSTEMS, getCallingPid(), getCallingUid());
        }

        protected void getExternalStorageMountMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_MEDIA_STORAGE, getCallingPid(), getCallingUid());
        }

        protected void getInternalStorageRemainingLifetime_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.READ_PRIVILEGED_PHONE_STATE, getCallingPid(), getCallingUid());
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 122;
        }
    }
}
