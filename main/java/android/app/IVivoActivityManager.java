package android.app;

import android.os.Bundle;
import android.os.IRemoteCallback;
import java.util.List;

/* loaded from: classes.dex */
public interface IVivoActivityManager {
    void dummy();

    int forceFreezePackage(String str);

    int forceFreezePackage(String str, int i);

    int forceFreezePackage(String str, long j, long j2, int i);

    int forceFreezePackageAsUser(String str, int i, int i2);

    int forceUnfreezePackage(String str);

    int forceUnfreezePackageAsUser(String str, int i);

    boolean isFrozenEnable();

    boolean isFrozenPackage(String str);

    boolean isFrozenPackage(String str, int i);

    boolean isFrozenPackageByLong(String str, int i);

    void notifyIMFrozenAlarmSupport(boolean z);

    void notifyIMFrozenSupport(boolean z);

    void notifyQuickFrozenPause(boolean z);

    void notifyUnFreezePerSupport(String str, boolean z);

    void registerCallbackForFrozen(IRemoteCallback iRemoteCallback, int i);

    boolean reportEventToFrozen(int i, Bundle bundle);

    boolean setBeCalledWhiteList(List<String> list);

    boolean setCallerWhiteList(List<String> list);

    void setFrozenEnable(boolean z);

    boolean setFrozenPkgBlacklist(List<String> list, int i, int i2, int i3);

    boolean setFrozenPkgWhitelist(List<String> list, int i, int i2, int i3);

    boolean setInterfaceWhiteList(List<String> list);

    boolean setPackageList(String str, Bundle bundle);

    boolean setQuickFrozenEnable(boolean z, long j);

    void setRmsDumpState(int i, int i2, String str);

    void updateUiSpecialList(String str);

    boolean vPushLongLinkStateChanged(Bundle bundle, int i);
}
