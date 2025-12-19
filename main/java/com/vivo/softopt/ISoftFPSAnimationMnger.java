package com.vivo.softopt;

import android.animation.AnimationHandler;
import com.vivo.softopt.ISoftFPSManager;

/* loaded from: classes5.dex */
public interface ISoftFPSAnimationMnger extends ISoftFPSBase {

    public interface SoftFPSAnimationCallback {
        String getDes();

        ISoftFPSViewSelfManager getViewManager();

        float getVoteRate();
    }

    void addAnimationCallback(AnimationHandler.AnimationFrameCallback animationFrameCallback, SoftFPSAnimationCallback softFPSAnimationCallback);

    void addWindowAlignFpsCallback(ISoftFPSManager.IWindowFPSCallback iWindowFPSCallback);

    boolean checkSkipDoFramePreCallback();

    void removeAnimationCallback(AnimationHandler.AnimationFrameCallback animationFrameCallback);

    void removeWindowAlignFpsCallback(ISoftFPSManager.IWindowFPSCallback iWindowFPSCallback);
}
