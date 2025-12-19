package android.multidisplay;

/* loaded from: classes3.dex */
public abstract class MultiDisplayManagerInternal {

    public static abstract class MultiToken {
        public abstract void release();
    }

    public abstract MultiToken acquireMultiToken();

    public abstract boolean checkIsCameraTurnLock();

    public abstract boolean isDisplayOn(int i);

    public abstract void notifyKeyguardActive(boolean z);

    public abstract void notifyScreenEnable();

    public abstract void notifyShutdown();

    public abstract void onWakefulnessChanged(int i);
}
