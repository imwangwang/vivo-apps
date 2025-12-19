package vivo.app.vivofreeform;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AbsVivoFreeformManager {
    public abstract void enableVivoFreeformRuntime(boolean z, int i, float f);

    public abstract Rect getCurFocusWindowVisibleFrame();

    public abstract List<Bundle> getVisibleFreeFormDefaultInfo(Bundle bundle);

    public abstract void getVivoFreeFormPendingInfo(Bundle bundle);

    public abstract List<String> getVivoFreeformConfigList(int i);

    public abstract Bundle getVivoFreeformMiniWindowGuideInfo(IBinder iBinder);

    public abstract Bundle getVivoFreeformStatus(VivoFreeformEventInfo vivoFreeformEventInfo);

    public abstract boolean isAdjustedForLeftNavBar();

    public abstract boolean isFreeformWindowVisible();

    public abstract boolean isInVivoFreeformMode(IBinder iBinder);

    public abstract boolean isNavigationbarVisible();

    public abstract boolean isOverlayLandscapeAppWithoutChanel(String str);

    public abstract boolean isPinnedTaskExists();

    public abstract boolean isUnMinimizedVivoFreeformFromLauncher(int i);

    public abstract boolean isVivoFreeFormSupportsApp(String str);

    public abstract boolean isVivoFreeFormSupportsTask(int i);

    public abstract boolean isVivoFreeformMiniWindowMode(IBinder iBinder);

    public abstract boolean isVivoFreeformSupportBlackList();

    public abstract void onVivoFreeformEvent(VivoFreeformEventInfo vivoFreeformEventInfo);

    public abstract void registerVivoFreeformCallback(IVivoFreeformCallback iVivoFreeformCallback);

    public abstract void setFreeformDragResizeGuideState(boolean z);

    public abstract void setPendingMiniWindowMode(boolean z);

    public abstract void setUnMinimizedVivoFreeformFromLauncher(int i, boolean z);

    public abstract void setVivoFreeformMiniWindowGuideInfo(IBinder iBinder, Bundle bundle);

    public abstract void setVivoFreeformMiniWindowMode(IBinder iBinder, String str, String str2, int i, boolean z);

    public abstract void unRegisterVivoFreeformCallback(IVivoFreeformCallback iVivoFreeformCallback);

    public abstract void updateFreeFormScaleFromPending(int i);

    public abstract void updateGameCubeDataFreeform(List<String> list);

    public abstract void updateVivoFreeformConfig(Map map);
}
