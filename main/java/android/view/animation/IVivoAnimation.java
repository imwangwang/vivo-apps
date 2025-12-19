package android.view.animation;

import android.view.View;

/* loaded from: classes4.dex */
public interface IVivoAnimation {
    void dummy();

    void getTransformationNodraw(long j, Transformation transformation);

    void getTransformationSpecify(Transformation transformation, boolean z);

    void initialize(int i, int i2);

    boolean isInitedPreDraw();

    void onAnimationStatusEnd(Object obj);

    void onAnimationStatusStart(Object obj);

    void resetInitedPreDraw();

    void setAnimationView(View view);

    void setInitedPreDraw();
}
