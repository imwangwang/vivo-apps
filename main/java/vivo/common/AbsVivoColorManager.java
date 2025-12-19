package vivo.common;

import android.content.Context;
import java.util.ArrayList;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public abstract class AbsVivoColorManager {
    public static final int COLOR_MODE_ENHANCED = 2;
    public static final int COLOR_MODE_FINGER_CALIBRATION_OFF = 32768;
    public static final int COLOR_MODE_FINGER_CALIBRATION_ON = 16384;
    public static final int COLOR_MODE_FLINGER_OFF = 8192;
    public static final int COLOR_MODE_FLINGER_ON = 4096;
    public static final int COLOR_MODE_MANAGED = 1;
    public static final int COLOR_MODE_STANDARD = 0;
    public static final int COLOR_MODE_ZEISS = 3;
    public static final int FROM_FINGERPRINT = 1;
    public static final int FROM_SETTING = 0;
    private static final String TAG = "AbsVivoColorManager";
    public static final int accelerate_cubic = 17563650;
    public static final int accelerate_decelerate = 17563654;
    public static final int accelerate_quad = 17563648;
    public static final int accelerate_quint = 17563652;
    public static final int anticipate = 17563655;
    public static final int anticipate_overshoot = 17563657;
    public static final int bounce = 17563658;
    public static final int cycle = 17563660;
    public static final int decelerate_cubic = 17563651;
    public static final int decelerate_quad = 17563649;
    public static final int decelerate_quint = 17563653;
    public static final int fast_out_extra_slow_in = 17563674;
    public static final int fast_out_linear_in = 17563663;
    public static final int fast_out_slow_in = 17563661;
    public static final int linear = 17563659;
    public static final int linear_out_slow_in = 17563662;
    private static AbsVivoColorManager mAbsVivoColorManager = null;
    private static final Object mLock = new Object();
    public static final int overshoot = 17563656;

    public abstract void cancelWindowBrightnessAnimation(String str);

    public abstract void endWindowBrightnessAnimation(String str);

    public abstract ArrayList<String> getColorManagerWhiteList();

    public abstract int getColorMode();

    public abstract int getColorTemperature();

    public abstract float[] getColorTemperatureCoordinate();

    public abstract int getColorTemperatureType();

    public abstract int getEyeProtection();

    public abstract int[] getPersonalBrightnessTestPic(int i);

    public abstract int getVicoTempMode();

    public abstract float getWindowBrightness(String str);

    public abstract boolean isVdsColorManagementSupport();

    public abstract boolean isVicoSleepTempEffect();

    public abstract boolean isVicoSleepTempEnabled();

    public abstract boolean isWideColorGamutSupport();

    public abstract boolean setColorMode(int i, int i2);

    public abstract boolean setColorTemperature(int i);

    public abstract boolean setColorTemperatureCoordinate(float f, float f2);

    public abstract boolean setColorTemperatureType(int i);

    public abstract boolean setDisplayColor(int i, int i2);

    public abstract boolean setEyeProtection(int i);

    public abstract boolean setEyeProtectionEnabled(boolean z);

    public abstract boolean setEyeProtectionPreview(int i, boolean z);

    public abstract boolean setPanelStateFromSDA(int i);

    public abstract boolean setVicoSleepTempEnabled(boolean z);

    public abstract boolean setVicoTempMode(int i);

    public abstract void setWindowBrightness(String str, float f, int i, int i2, IWindowBrightnessCallback iWindowBrightnessCallback);

    public static AbsVivoColorManager getInstance(Context context) {
        VSlog.d(TAG, "AbsVivoColorManager getInstance");
        if (mAbsVivoColorManager != null) {
            return mAbsVivoColorManager;
        }
        synchronized (mLock) {
            try {
                mAbsVivoColorManager = (AbsVivoColorManager) Class.forName("vivo.common.VivoColorManager").newInstance();
            } catch (Exception e) {
                VSlog.e(TAG, "AbsVivoColorManager get error!!!");
                mAbsVivoColorManager = null;
            }
        }
        return mAbsVivoColorManager;
    }
}
