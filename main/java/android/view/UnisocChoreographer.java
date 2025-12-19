package android.view;

/* loaded from: classes4.dex */
public class UnisocChoreographer {
    public void startDumpSystrace() {
    }

    public void stopDumpSystrace() {
    }

    public long getNextFrameTimeNanos(long lastFrameTimeNanos, long frameIntervalNanos) {
        return lastFrameTimeNanos + frameIntervalNanos;
    }

    public boolean isActivityColdStartInsertFirstFrame() {
        return false;
    }

    public boolean isPreAnimationLoad() {
        return false;
    }

    public boolean isFlingInsertFrame() {
        return false;
    }

    public boolean isFlingRunning() {
        return false;
    }

    public void registerFlingCallBack(String packageName) {
    }

    public void unRegisterFlingCallBack(String packageName) {
    }

    public int getMaxInsetsFrameCount(long frameIntervalNanos) {
        return 1;
    }

    public void updateFlingInsertFrameAgain() {
    }

    public boolean isFlingInsertFrameAgain() {
        return false;
    }
}
