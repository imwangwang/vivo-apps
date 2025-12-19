package android.os;

/* loaded from: classes3.dex */
public abstract class UnisocPowerManagerInternal extends PowerManagerInternal {

    public interface PowerControllerInternalCallback {
        void onConstraintAppAcquireWakeLock(long j, long j2);

        void onWakeLockAcquired(String str, String str2, int i, int i2, WorkSource workSource);

        void onWakeLockChanging(String str, String str2, int i, int i2, WorkSource workSource, String str3, String str4, int i3, int i4, WorkSource workSource2);

        void onWakeLockReleased(String str, String str2, int i, int i2, WorkSource workSource);
    }

    public static abstract class WakeLockCallback {
        public abstract void onWakeLock(String str, String str2, int i, long j);
    }

    public interface WakefulnessCallback {
        void onWakefulnessChangeFinished(boolean z);

        void onWakefulnessChangeStarted(int i, int i2);
    }

    public abstract void checkWakeLock(WakeLockCallback wakeLockCallback, long j);

    public abstract void registerPowerControllerInternalCallback(PowerControllerInternalCallback powerControllerInternalCallback);

    public abstract void registerWakefulnessCallback(WakefulnessCallback wakefulnessCallback);

    public abstract void setUltraPowerSaveState(boolean z);

    public abstract void sleepDisplayGroup(int i, long j, int i2, int i3, int i4);

    public abstract void updateUidProcWakeLockDisabledState(int i, boolean z);

    public abstract void updateWakeLockDisabledThreshold(long j);

    public abstract void userActivityWithUpdateLocked(long j, int i, int i2, int i3);

    public abstract void wakeDisplayGroup(int i, long j, int i2, String str, int i3, String str2, int i4);
}
