package android.os;

/* loaded from: classes3.dex */
public abstract class BatteryManagerInternal {

    public interface ChargingPolicyChangeListener {
        void onChargingPolicyChanged(int i);
    }

    public abstract boolean IsCallstate();

    public abstract int getBatteryChargeCounter();

    public abstract int getBatteryFullCharge();

    public abstract int getBatteryHealth();

    public abstract int getBatteryLevel();

    public abstract boolean getBatteryLevelLow();

    public abstract int getChargingPolicy();

    public abstract int getInvalidCharger();

    public abstract int getLastModeKeepTime();

    public abstract int getLastModeStatus();

    public abstract int getPlugType();

    public abstract boolean isPowered(int i);

    public abstract void registerChargingPolicyChangeListener(ChargingPolicyChangeListener chargingPolicyChangeListener);

    public abstract boolean registerLastModeStatusListener(ILastModeStatusListener iLastModeStatusListener);

    public abstract void resetBattery(boolean z);

    public abstract void setBatteryLevel(int i, boolean z);

    public abstract void setChargerAcOnline(boolean z, boolean z2);

    public abstract void setSilentReboot(boolean z);

    public abstract void suspendBatteryInput();

    public abstract void unplugBattery(boolean z);

    public abstract boolean unregisterLastModeStatusListener(ILastModeStatusListener iLastModeStatusListener);
}
