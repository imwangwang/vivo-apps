package vivo.common;

import vivo.util.VSlog;

/* loaded from: classes5.dex */
public abstract class AbsLcmConfigManager {
    public static final String DISABLE_ESD = "persist.vivo.lcmesd.disable";
    public static final String ENABLE_ESD = "persist.vivo.lcmesd.enable";
    public static final String ESD_DEBUG = "debug.lcmesd.log";
    public static final String FEATURE_AUTO_EYE_CCT = "vivo.hardware.autoeyecct";
    public static final String FEATURE_DC_DIMING = "vivo.hardware.dcdiming";
    public static final String FEATURE_IRIS_SMOOTHBRIGHTNESS = "vivo.hardware.display.smoothbrightness";
    public static final String PANEL_GRAY_LIMIT = "persist.vivo.phone.panel_gray_limit";
    public static final String PANEL_TYPE = "persist.vivo.phone.panel_type";
    private static final String TAG = "AbsLcmConfigManager";
    public static final String VIVO_PROXIMITY = "persist.vivo.proximity";
    private static AbsLcmConfigManager sAbsLcmConfigManager = null;
    private static final Object mLock = new Object();

    public abstract String getFeatureAttribute(String str, String str2, String str3);

    public abstract String getFeatureVersion();

    public abstract String getProp(String str, String str2);

    public abstract String getPropVersion();

    public abstract boolean hasFeature(String str);

    public abstract boolean isFeatureSupport();

    public abstract boolean isPropSupport();

    public abstract boolean setProp(String str, String str2);

    public static AbsLcmConfigManager getInstance() {
        AbsLcmConfigManager absLcmConfigManager;
        VSlog.d(TAG, "AbsLcmConfigManager getInstance");
        if (sAbsLcmConfigManager != null) {
            return sAbsLcmConfigManager;
        }
        synchronized (mLock) {
            if (sAbsLcmConfigManager == null) {
                try {
                    sAbsLcmConfigManager = (AbsLcmConfigManager) Class.forName("vivo.common.LcmConfigManager").newInstance();
                } catch (Exception e) {
                    VSlog.e(TAG, "AbsLcmConfigManager get error!!!");
                    sAbsLcmConfigManager = null;
                }
                absLcmConfigManager = sAbsLcmConfigManager;
            } else {
                absLcmConfigManager = sAbsLcmConfigManager;
            }
        }
        return absLcmConfigManager;
    }
}
