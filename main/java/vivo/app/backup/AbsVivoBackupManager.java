package vivo.app.backup;

import android.os.ParcelFileDescriptor;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsVivoBackupManager {
    public abstract void addBackupCompleteSize(long j, int i);

    public abstract boolean backupPackage(String str, ParcelFileDescriptor parcelFileDescriptor, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract boolean backupPackage(String str, ParcelFileDescriptor parcelFileDescriptor, IPackageBackupRestoreObserver iPackageBackupRestoreObserver, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    public abstract boolean backupPackageByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract boolean backupPackageByZipExpandExternal(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract boolean checkSupportFeature(int i);

    public abstract boolean enableDualPackage(String str);

    public abstract List<String> getAndroidDataExcludeDirByPackage(String str);

    public abstract List<String> getAndroidDataRestoreIgnoreDirByPackage(String str);

    public abstract List<String> getDataDataExcludeDirByPackage(String str);

    public abstract List<String> getDataDataRestoreIgnoreDirByPackage(String str);

    public abstract boolean getDirFullBackupEnable();

    public abstract boolean getDirFullBackupEnableByPackage(String str);

    public abstract int getDualUserId();

    public abstract int getFdByPkg(String str);

    public abstract int getFdByToken(int i);

    public abstract int getFileFilterFlag();

    public abstract String[] getRestoreCmdList(int i);

    public abstract int getSingleUserType(String str);

    public abstract boolean isAndroidDataFileFilterEnable();

    public abstract boolean isDataDataFileFilterEnable();

    public abstract boolean isDualPackageEnabled(String str);

    public abstract boolean isDualUserByPkg(String str);

    public abstract boolean isPackageDataCleared(String str);

    public abstract boolean isParallelBackupEnabled();

    public abstract boolean isRestoreSkipWaitSp();

    public abstract boolean isRunningFromVivoBackup(int i);

    public abstract void onError(int i, int i2);

    public abstract void postRestoreCompleteSize(long j, int i);

    public abstract void putFdByToken(int i, int i2);

    public abstract void removeToken(int i);

    public abstract boolean restoreBackupFile(ParcelFileDescriptor parcelFileDescriptor, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract boolean restoreBackupFile(String str, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract boolean restoreNoClearByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver, List<String> list, List<String> list2, int i);

    public abstract boolean restorePackageByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver);

    public abstract void setDualUserByPkg(String str, boolean z);

    public abstract boolean setFileFilterFlag(int i);

    public abstract boolean startConfirmationUi(int i, String str, int i2);
}
