package vivo.common;

import vivo.util.VSlog;

/* loaded from: classes5.dex */
public abstract class AbsLcmBrightnessInterface {
    private static final String TAG = "AbsLcmBrightnessInterface";
    private static AbsLcmBrightnessInterface sAbsLcmBrightnessInterface = null;
    private static final Object mLock = new Object();

    public abstract int getBrightnessPolicyPercent(int i, int i2);

    public abstract int mapSmoothBrightnessToRealBrightness(int i);

    public abstract int mapToIrisBrightness(int i);

    public abstract int mapToLcmBrightness(int i);

    public abstract boolean setBrightnessPolicyLimitPercent(float f);

    public abstract boolean setBrightnessPolicyLimitPercentV2(float f, String str);

    public abstract boolean setIrisBrightness(int i, int i2);

    public abstract boolean setIrisBrightnessV2(int i, int i2);

    public abstract boolean setIrisStateForUD(boolean z, int i);

    public abstract void setSmoothBrightnessEnable(boolean z, int i);

    public static AbsLcmBrightnessInterface getInstance() {
        AbsLcmBrightnessInterface absLcmBrightnessInterface;
        VSlog.d(TAG, "AbsLcmBrightnessInterface getInstance");
        if (sAbsLcmBrightnessInterface != null) {
            return sAbsLcmBrightnessInterface;
        }
        synchronized (mLock) {
            if (sAbsLcmBrightnessInterface == null) {
                try {
                    sAbsLcmBrightnessInterface = (AbsLcmBrightnessInterface) Class.forName("vivo.common.LcmBrightnessInterface").newInstance();
                } catch (Exception e) {
                    VSlog.e(TAG, "AbsLcmBrightnessInterface get error!!!");
                    sAbsLcmBrightnessInterface = null;
                }
                absLcmBrightnessInterface = sAbsLcmBrightnessInterface;
            } else {
                absLcmBrightnessInterface = sAbsLcmBrightnessInterface;
            }
        }
        return absLcmBrightnessInterface;
    }
}
