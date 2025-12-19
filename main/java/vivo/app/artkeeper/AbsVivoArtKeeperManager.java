package vivo.app.artkeeper;

import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsVivoArtKeeperManager {
    public abstract boolean cancelDexoptJob();

    public abstract int createDexMetadata(String str);

    public abstract int getDexoptEstimatedTimeInMinutes();

    public abstract List<String> getDexoptPackages();

    public abstract boolean isArtppSupported();

    public abstract boolean isSupportedSdkVersion(int i);

    public abstract boolean notifyDexoptForegroundStatus(boolean z);

    public abstract boolean prepareUsableProfileMethodTask(String str, String str2, boolean z, int i, boolean z2);

    public abstract int removeDexMetadata(String str);

    public abstract boolean startDexoptJob(IVivoDexoptStatusCallback iVivoDexoptStatusCallback);
}
