package android.view;

import android.graphics.Rect;
import android.view.WindowManager;

/* loaded from: classes4.dex */
public interface IVivoWindowLayout {
    void adjustFrameForImeInFreeform(Rect rect, Rect rect2, int i, WindowManager.LayoutParams layoutParams, InsetsState insetsState);

    void applyGravityForScale(int i, int i2, int i3, Rect rect, int i4, int i5, Rect rect2, float f);

    void dummy();
}
