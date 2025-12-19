package vivo.app.capacitykey;

/* loaded from: classes5.dex */
public abstract class AbsCapacityKeyManager {
    public abstract void CapacityLcdBacklightStateSet(boolean z);

    public abstract void notifyCapacityState(String str);

    public abstract int setSensitivity(int i, int i2);

    public abstract void transCapacityInfo(String str);
}
