package android.app.backup;

/* loaded from: classes.dex */
public interface IVivoFullBackup {
    String getTreeToken();

    String getVivoBackupExternalDir();

    boolean isRunningFromVivoBackupByPkg(String str);

    void setVivoBackupExternalDir(String str);
}
