package com.vivo.softopt;

import android.content.res.Configuration;
import android.view.MotionEvent;
import com.vivo.softopt.ISoftFPSViewSelfManager;

/* loaded from: classes5.dex */
public interface ISoftFPSManager extends ISoftFPSBase {

    public interface IWindowFPSCallback {
        void alignRequestFreshFps();
    }

    void addSelfViewFpsCb(ISoftFPSViewSelfManager.IViewStateCb iViewStateCb);

    void init(String str);

    boolean isEnableGlobalRateMode();

    @Override // com.vivo.softopt.ISoftFPSBase
    boolean isFullRateMode();

    void onConfigurationChanged(Configuration configuration);

    void onDestory();

    void onProcessInput(MotionEvent motionEvent);

    void onWindowVisChange(int i);

    void removeSelfViewFpsCb(ISoftFPSViewSelfManager.IViewStateCb iViewStateCb);

    void setBaseRate(float f);

    void voteSystemRate();
}
