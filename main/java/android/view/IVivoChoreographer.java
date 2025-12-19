package android.view;

import android.os.Handler;
import android.os.Message;
import android.view.DisplayEventReceiver;

/* loaded from: classes4.dex */
public interface IVivoChoreographer {
    void doCallbacksEnd(int i);

    void doFrame(boolean z);

    boolean doFrameAtFront(Handler handler, Message message);

    void doFrameEnd(long j, DisplayEventReceiver.VsyncEventData vsyncEventData);

    boolean isPromotionEnabled();

    boolean isVivoFramerateEnable();

    void markAnimationsEnd();

    void onDoPreRenderFrameStart(long j, DisplayEventReceiver.VsyncEventData vsyncEventData);

    void onVSync(long j, DisplayEventReceiver.VsyncEventData vsyncEventData);

    int setVivoFrameRate(int i, Surface surface, String str, int i2);

    void updateAppVSyncRate(long j);
}
