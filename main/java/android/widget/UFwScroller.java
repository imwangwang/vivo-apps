package android.widget;

import android.content.Context;
import android.view.ViewConfiguration;

/* loaded from: classes4.dex */
public class UFwScroller {
    private static float DEFAULT_SLOPE_VALUE = 1.0f;
    private float mFlingFriction = ViewConfiguration.getScrollFriction();

    public UFwScroller(Context context) {
    }

    public float getFlingFrictionSlope() {
        return this.mFlingFriction;
    }

    public float getFlingAnimationSlope() {
        return DEFAULT_SLOPE_VALUE;
    }
}
