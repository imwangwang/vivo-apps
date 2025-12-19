package android.hardware.input;

import android.view.MotionEvent;

/* loaded from: classes2.dex */
public interface IVivoInputManager {
    String getOpPackageName();

    boolean injectMotionEventToBelow(MotionEvent motionEvent, int i, String str);
}
