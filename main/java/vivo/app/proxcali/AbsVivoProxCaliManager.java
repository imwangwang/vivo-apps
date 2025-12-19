package vivo.app.proxcali;

import java.util.List;
import java.util.Map;
import vivo.app.proxcali.IVivoProxCali;

/* loaded from: classes5.dex */
public abstract class AbsVivoProxCaliManager {
    public abstract void changeProximityParam(boolean z, int i);

    public abstract double get255ToNit(int i);

    public abstract int getAccFilterDuration();

    public abstract float getFilterCoef(String str);

    public abstract boolean getIsGravityNeedRotation();

    public abstract boolean getIsNeedFilter(String str);

    public abstract double getMaxNit();

    public abstract float getNitToAlgo(double d);

    public abstract int getNitToRealLcm(double d);

    public abstract float lcm2Algo(int i);

    public abstract int nit2Lcm(double d);

    public abstract void onDirectCall(long j);

    public abstract void setAccBlackMap(Map<String, String> map);

    public abstract void setAccFilterDuration(int i);

    public abstract void setAccWhiteList(List<String> list);

    public abstract void setCrystalAnimStatus(boolean z);

    public abstract void setDeviceStateCallback(IVivoProxCali.IDeviceStateCallback iDeviceStateCallback);

    public abstract void setNormalFilterValue(float f);

    public abstract void setPhoneVideoCallState(String str, int i, int i2, int i3);

    public abstract void setVersion(int i);

    public abstract void startCalibration(int i);
}
