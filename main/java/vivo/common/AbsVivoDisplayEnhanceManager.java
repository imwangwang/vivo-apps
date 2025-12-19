package vivo.common;

import android.os.Bundle;
import java.util.List;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public abstract class AbsVivoDisplayEnhanceManager {
    private static final String TAG = "AbsVivoDisplayEnhanceManager";
    public static final int VIVO_DISPLAY_ENHANCE_AISR_HW = 3;
    public static final int VIVO_DISPLAY_ENHANCE_AISR_SW = 4;
    public static final int VIVO_DISPLAY_ENHANCE_EMEC = 0;
    public static final int VIVO_DISPLAY_ENHANCE_NR_HW = 5;
    public static final int VIVO_DISPLAY_ENHANCE_NR_SW = 6;
    public static final int VIVO_DISPLAY_ENHANCE_SDR2HDR_HW = 1;
    public static final int VIVO_DISPLAY_ENHANCE_SDR2HDR_MTK = 7;
    public static final int VIVO_DISPLAY_ENHANCE_SDR2HDR_SW = 2;
    private static AbsVivoDisplayEnhanceManager sAbsVivoDisplayEnhanceManager = null;
    private static final Object mLock = new Object();

    public abstract int getCurrentIcState();

    public abstract int getDisplayEnhanceConfigure(int i, int[] iArr, int i2);

    public abstract int getDisplayEnhanceMemcFps();

    public abstract int getDisplayEnhanceState(int i);

    public abstract int getDisplayEnhanceStepAllow();

    public abstract int getMTKMFRCConfigure(int i, int[] iArr, int i2);

    public abstract int getPackageSettingState(int i, String str);

    public abstract List<String> getSupportAppList(int i);

    public abstract void registerIcStateCallback(IVivoDisplayEnhanceCallback iVivoDisplayEnhanceCallback);

    public abstract void sendCommandToIC(Bundle bundle);

    public abstract int setDisplayEnhanceConfigure(int i, int[] iArr, int i2);

    public abstract int setDisplayEnhanceConfigureVGpu(int i, int[] iArr, int i2);

    public abstract void setDisplayEnhanceState(int i, int i2);

    public abstract int setMTKMFRCConfigure(int i, int[] iArr, int i2);

    public abstract void setPackageSettingState(int i, String str, int i2);

    public abstract void unregisterIcStateCallback(IVivoDisplayEnhanceCallback iVivoDisplayEnhanceCallback);

    public static AbsVivoDisplayEnhanceManager getInstance() {
        AbsVivoDisplayEnhanceManager absVivoDisplayEnhanceManager;
        VSlog.d(TAG, "sAbsVivoDisplayEnhanceManager getInstance");
        if (sAbsVivoDisplayEnhanceManager != null) {
            return sAbsVivoDisplayEnhanceManager;
        }
        synchronized (mLock) {
            if (sAbsVivoDisplayEnhanceManager == null) {
                try {
                    sAbsVivoDisplayEnhanceManager = (AbsVivoDisplayEnhanceManager) Class.forName("vivo.common.VivoDisplayEnhanceManager").newInstance();
                } catch (Exception e) {
                    VSlog.e(TAG, "AbsVivoDisplayEnhanceManager get error!!!");
                    sAbsVivoDisplayEnhanceManager = null;
                }
                absVivoDisplayEnhanceManager = sAbsVivoDisplayEnhanceManager;
            } else {
                absVivoDisplayEnhanceManager = sAbsVivoDisplayEnhanceManager;
            }
        }
        return absVivoDisplayEnhanceManager;
    }
}
