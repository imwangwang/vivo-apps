package android.os.unisocpower;

/* loaded from: classes3.dex */
public abstract class UnisocPowerManagerServiceExInternal {
    public abstract void blockScreenOnLocked();

    public abstract boolean getIsScreenOn();

    public abstract int getWakeUpReason();

    public abstract void isIsScreenOn(boolean z);

    public abstract boolean isScreenOnBlockedLocked();

    public abstract void requestUnblockScreenOnLocked();

    public abstract void setPowerBootAccordingEvent(int i);

    public abstract void setWakeUpReason(int i);

    public abstract void unblockScreenOnLocked(String str);

    public abstract boolean unblockScreenOnPendingLocked();
}
