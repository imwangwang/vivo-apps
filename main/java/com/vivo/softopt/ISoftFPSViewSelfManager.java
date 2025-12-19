package com.vivo.softopt;

import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes5.dex */
public interface ISoftFPSViewSelfManager {

    public interface IViewStateCb {
        boolean alignBegin(long j, long j2);

        boolean alignEnd(long j, long j2);

        String getDes();

        float getVoteRate();

        void onBeginScheduleTraversal();

        void onConfigurationChanged(Configuration configuration);
    }

    void assign(ISoftFPSManager iSoftFPSManager, ViewGroup viewGroup);

    boolean canSkipFrame();

    boolean consumeOnDescendantInvalidated(View view, View view2);

    boolean consumeRequestLayout();

    float getRunningRate();

    String getViewDes();

    boolean isEnable();

    void onProcessInput(MotionEvent motionEvent);

    void requestInstantRunTraversal();

    void setSoftFrameParam(boolean z, float f, int i, boolean z2, boolean z3, int i2, String str);
}
