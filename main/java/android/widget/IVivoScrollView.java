package android.widget;

/* loaded from: classes4.dex */
public interface IVivoScrollView {
    void onScrollFlingUpdate(float f, double d, float f2);

    void setFlingFlagEnd();

    void setFlingFlagStart();

    void setScrollerStartTime(long j);

    long update(long j, long j2);
}
