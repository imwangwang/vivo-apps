package vivo.app.hovermode;

import android.content.res.Configuration;

/* loaded from: classes5.dex */
public abstract class AbsVivoAppHoverModeManager {
    public abstract boolean exit();

    public abstract int getOrientationModifyType();

    public abstract boolean isNeedReportChangeForHover(String str);

    public abstract boolean isVisible();

    public abstract void onHoverModeStateChanged(String str, boolean z);

    public abstract void registerListener(HoverModeListener hoverModeListener);

    public abstract void unregisterListener(HoverModeListener hoverModeListener);

    public abstract void updateOrientationInfo(String str, Configuration configuration);
}
