package android.hardware.devicestate;

/* loaded from: classes2.dex */
public abstract class DeviceStateManagerInternal {
    public abstract int getAngle();

    public abstract int[] getSupportedStateIdentifiers();

    public abstract void notifyLidSwitchChanged(long j, boolean z);

    public abstract void notifyShutdown(boolean z);

    public abstract void updateDeskSensorListener(boolean z);
}
