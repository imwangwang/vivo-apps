package android.app.backup;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.util.ArraySet;
import java.util.List;
import vivo.app.backup.IVivoBackupManager;

/* loaded from: classes.dex */
public interface IVivoBackupAgent {
    void addAndroidDataExcludeDir(ArraySet<String> arraySet, String str);

    void addDataDataExcludeDir(ArraySet<String> arraySet, String str, String str2);

    void doBackupByZip(int i, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, boolean z, Context context, IVivoBackupManager iVivoBackupManager);

    void doBackupByZipExternal(int i, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, boolean z, Context context, IVivoBackupManager iVivoBackupManager, String str);

    void doRestoreAndroidPathByZip(int i, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, Context context, IVivoBackupManager iVivoBackupManager, List<String> list, List<String> list2, int i2);

    void doRestoreByZip(int i, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, Context context, IVivoBackupManager iVivoBackupManager);

    void doRestoreFile(BackupAgent backupAgent, ParcelFileDescriptor parcelFileDescriptor, long j, int i, String str, String str2, long j2, long j3, int i2, int i3, int i4, int i5, IBackupManager iBackupManager);

    void execCmdList(int i, Context context);

    String getTreeToken();

    boolean isAndroidDataFileFilterEnable();

    boolean isBackupFullExternal(String str);

    boolean isDataDataFileFilterEnable();

    boolean isDirRestoreIgnored(int i, String str, String str2, String str3, String str4, String str5, String str6);

    boolean isRestoreSkipWaitSp();

    boolean isRunningFromVivo();

    boolean isRunningFromVivoBackupByPkg(String str);

    boolean isRunningFromVivoBackupByToken(int i);

    void removeAndroidDataExcludeDir(ArraySet<String> arraySet, String str);

    void removeDataDataExcludeDir(ArraySet<String> arraySet, String str, String str2);

    void setUp(int i);
}
