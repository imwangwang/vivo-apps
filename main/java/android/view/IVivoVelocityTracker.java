package android.view;

/* loaded from: classes4.dex */
public interface IVivoVelocityTracker {
    void addMovement(MotionEvent motionEvent);

    void clear();

    void computeCurrentVelocity(int i, float f);

    float getXVelocity(int i);

    float getYVelocity(int i);

    boolean hasValidVelocity();
}
