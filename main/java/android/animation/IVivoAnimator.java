package android.animation;

import android.view.View;

/* loaded from: classes.dex */
public interface IVivoAnimator {
    void onAnimationStatusEnd(Object obj);

    void onAnimationStatusStart(Object obj);

    void setAnimatorView(View view);

    void updateViewSize();
}
