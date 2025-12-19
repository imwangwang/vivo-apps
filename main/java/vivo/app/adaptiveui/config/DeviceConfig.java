package vivo.app.adaptiveui.config;

import android.app.WindowConfiguration;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.util.DisplayMetrics;
import vivo.app.adaptiveui.manager.AdaptiveDeviceInfo;

/* loaded from: classes5.dex */
public class DeviceConfig {
    private static final float BASIC_DENSITY_DPI = 160.0f;
    public static final int DEVICE_FLIP = 4;
    public static final int DEVICE_FOLD = 3;
    public static final int DEVICE_PAD = 2;
    public static final int DEVICE_PHONE = 1;
    public static final int DEVICE_UNDEFINED = 0;
    public static final int ORIENTATION_LANDSCAPE = 1;
    public static final int ORIENTATION_PORTRAIT = 2;
    public static final int ORIENTATION_UNDEFINED = 0;
    private static final float PAD_DEVICE_LAND_RATIO_HEIGHT = 1.0f;
    private static final float PAD_DEVICE_LAND_RATIO_WIDTH = 2.2f;
    private static final float PAD_DEVICE_PORT_RATIO_HEIGHT = 1.0f;
    private static final float PAD_DEVICE_PORT_RATIO_WIDTH = 1.4f;
    public static final int SCREEN_EXTERNAL = 2;
    public static final int SCREEN_INNER = 1;
    public static final int SCREEN_UNDEFINED = 0;
    public static final int WINDOW_FREE = 3;
    public static final int WINDOW_FULL = 4;
    public static final int WINDOW_MULTI = 2;
    public static final int WINDOW_SPLIT = 1;
    public static final int WINDOW_UNDEFINED = 0;
    private final String mPkgName;
    public boolean mIsInCarMode = false;
    public boolean mIsInNightMode = false;
    public int displayWidthPixel = -1;
    public int displayHeightPixel = -1;
    public int compressWidthPixel = -1;
    public int compressHeightPixel = -1;
    public float displayDensity = 3.0f;
    public float configuredDisplayDensity = -1.0f;
    public int configuredMetricsWidth = -1;
    public int configuredConfigWidth = -1;
    public int currentConfiguredMetricsWidth = -1;
    public int currentConfiguredConfigWidth = -1;
    public float deviceWidthRatio = 1.0f;
    public float deviceHeightRatio = 1.0f;
    public int carDisplayWidthPixel = -1;
    public int carDisplayHeightPixel = -1;
    public float mCarDpiRadio = -1.0f;
    public int mOrientation = 0;
    public int mScreenType = 0;
    public int mWindowMode = 0;
    public int mDeviceType = 0;

    public @interface DeviceType {
    }

    public @interface Orientation {
    }

    public @interface ScreenType {
    }

    public @interface WindowMode {
    }

    public DeviceConfig(String mPkgName) {
        this.mPkgName = mPkgName;
    }

    public void initDeviceInfo(Configuration config) {
        initDeviceType();
        updateWindowMode(config, null);
        updateWindowRotation(config);
        AdaptiveDeviceInfo deviceInfo = ServiceHelper.getDeviceInfo(this.mPkgName);
        if (deviceInfo != null) {
            updateWindowSize(deviceInfo);
            updateScreenType(config);
            updateConfigValue(deviceInfo);
        }
        updateDisplayInfo(config);
        this.mIsInNightMode = config.isNightModeActive();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void initDeviceType() {
        /*
            r6 = this;
            java.lang.String r0 = android.util.FtDeviceInfo.getDeviceType()
            int r1 = r0.hashCode()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            switch(r1) {
                case -881377690: goto L2f;
                case 3145837: goto L25;
                case 106642798: goto L1a;
                case 293976283: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3a
        L10:
            java.lang.String r1 = "foldable"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            r0 = r5
            goto L3b
        L1a:
            java.lang.String r1 = "phone"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            r0 = r2
            goto L3b
        L25:
            java.lang.String r1 = "flip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            r0 = r4
            goto L3b
        L2f:
            java.lang.String r1 = "tablet"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            r0 = r3
            goto L3b
        L3a:
            r0 = -1
        L3b:
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L48;
                case 2: goto L45;
                case 3: goto L41;
                default: goto L3e;
            }
        L3e:
            r6.mDeviceType = r2
            goto L4e
        L41:
            r0 = 4
            r6.mDeviceType = r0
            goto L4e
        L45:
            r6.mDeviceType = r3
            goto L4e
        L48:
            r6.mDeviceType = r4
            goto L4e
        L4b:
            r6.mDeviceType = r5
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.adaptiveui.config.DeviceConfig.initDeviceType():void");
    }

    public void updateCarModeInfo(boolean isInCarMode, DisplayMetrics carDisplayMetrics, float carDpiRadio) {
        this.mIsInCarMode = isInCarMode;
        this.mCarDpiRadio = carDpiRadio;
        this.carDisplayWidthPixel = carDisplayMetrics.widthPixels;
        this.carDisplayHeightPixel = carDisplayMetrics.heightPixels;
    }

    public void updateWindowSize(AdaptiveDeviceInfo deviceInfo) {
        if (isFoldableDevice() && deviceInfo != null) {
            this.deviceWidthRatio = deviceInfo.getDeviceWidthRatio();
            this.deviceHeightRatio = deviceInfo.getDeviceHeightRatio();
        } else if (isPadDevice()) {
            this.deviceWidthRatio = this.mOrientation == 2 ? PAD_DEVICE_PORT_RATIO_WIDTH : 2.2f;
            this.deviceHeightRatio = 1.0f;
        }
        this.compressWidthPixel = (int) (this.displayWidthPixel * getFoldableCompressionRatio());
        this.compressHeightPixel = (int) (this.displayHeightPixel * getFoldableCompressionHeightRatio());
    }

    public void updateScreenType(Configuration config) {
        if (isFoldableDevice()) {
            boolean isExpand = isFoldExpand(config);
            this.mScreenType = isExpand ? 1 : 2;
        } else if (isPadDevice()) {
            this.mScreenType = 1;
        } else {
            this.mScreenType = 2;
        }
    }

    public static boolean isFoldExpand(Configuration config) {
        return config != null && (config.screenLayout & 48) == 16;
    }

    public void updateConfigValue(AdaptiveDeviceInfo deviceInfo) {
        this.configuredConfigWidth = deviceInfo.getConfiguredConfigWidth();
        this.configuredMetricsWidth = deviceInfo.getConfiguredMetricsWidth();
        this.currentConfiguredMetricsWidth = this.configuredMetricsWidth;
        this.currentConfiguredConfigWidth = this.configuredConfigWidth;
        this.configuredDisplayDensity = deviceInfo.getConfiguredDisplayDensity();
    }

    public void updateDisplayInfo(Configuration config) {
        Rect bounds;
        if (config != null && (bounds = config.windowConfiguration.getBounds()) != null && !bounds.isEmpty()) {
            this.displayWidthPixel = bounds.width();
            this.displayHeightPixel = bounds.height();
            this.compressWidthPixel = (int) (this.displayWidthPixel * getFoldableCompressionRatio());
            this.compressHeightPixel = (int) (this.displayHeightPixel * getFoldableCompressionHeightRatio());
            this.displayDensity = config.densityDpi / BASIC_DENSITY_DPI;
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugConfig("updateDisplayInfo, [pkg=" + this.mPkgName + ", displayWidthPixel=" + this.displayWidthPixel + ", displayHeightPixel=" + this.displayHeightPixel + ", displayDensity=" + this.displayDensity + ", compressWidthPixel=" + this.compressWidthPixel + ", compressHeightPixel=" + this.compressHeightPixel + ", deviceWidthRatio=" + getFoldableCompressionRatio() + ", deviceHeightRatio=" + getFoldableCompressionHeightRatio() + NavigationBarInflaterView.SIZE_MOD_END);
            }
        }
    }

    public boolean isPadDevice() {
        return this.mDeviceType == 2;
    }

    public boolean isFoldableDevice() {
        return this.mDeviceType == 3;
    }

    public void updateWindowMode(Configuration config, Context activityContext) {
        if (config != null) {
            WindowConfiguration windowConfiguration = config.windowConfiguration;
            int windowMode = windowConfiguration.getWindowingMode();
            switch (windowMode) {
                case 0:
                case 1:
                    this.mWindowMode = 4;
                    break;
                case 106:
                    this.mWindowMode = 3;
                    break;
                default:
                    if (windowConfiguration.inSplitScreenMode()) {
                        this.mWindowMode = 1;
                    }
                    if (windowConfiguration.inVivoMagicWindowingMode()) {
                        this.mWindowMode = 2;
                        break;
                    }
                    break;
            }
        }
    }

    public void updateWindowRotation(Configuration config) {
        int rotation = config.windowConfiguration.getDisplayRotation();
        boolean isLandState = rotation == 1 || rotation == 3;
        this.mOrientation = isLandState ? 1 : 2;
        this.currentConfiguredMetricsWidth = isLandState ? (this.displayWidthPixel * this.configuredMetricsWidth) / this.displayHeightPixel : this.configuredMetricsWidth;
        this.currentConfiguredConfigWidth = isLandState ? (this.displayWidthPixel * this.configuredConfigWidth) / this.displayHeightPixel : this.configuredConfigWidth;
        if (isPadDevice()) {
            updateWindowSize(null);
        }
    }

    public float getFoldableCompressionRatio() {
        return 1.0f / this.deviceWidthRatio;
    }

    public float getFoldableCompressionHeightRatio() {
        return 1.0f / this.deviceHeightRatio;
    }

    public boolean updateScreenConfig(Configuration config) {
        if (config != null && this.displayDensity > 0.0f) {
            float density = this.configuredDisplayDensity != -1.0f ? this.configuredDisplayDensity : this.displayDensity;
            int screenWidthDp = this.currentConfiguredConfigWidth != -1 ? this.currentConfiguredConfigWidth : (int) ((this.displayWidthPixel / this.deviceWidthRatio) / density);
            int screenHeightDp = (int) ((this.displayHeightPixel / this.deviceHeightRatio) / density);
            int densityDpi = (int) (BASIC_DENSITY_DPI * density);
            if (config.screenWidthDp != screenWidthDp || config.screenHeightDp != screenHeightDp || config.densityDpi != densityDpi) {
                config.smallestScreenWidthDp = screenWidthDp;
                config.screenWidthDp = screenWidthDp;
                config.screenHeightDp = screenHeightDp;
                config.densityDpi = densityDpi;
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean restoreScreenConfig(Configuration config) {
        int screenWidthDp = (int) (this.displayWidthPixel / this.displayDensity);
        int screenHeightDp = (int) (this.displayHeightPixel / this.displayDensity);
        int densityDpi = (int) (this.displayDensity * BASIC_DENSITY_DPI);
        if (screenWidthDp != config.screenWidthDp || screenHeightDp != config.screenHeightDp || densityDpi != config.densityDpi) {
            config.screenWidthDp = screenWidthDp;
            config.screenHeightDp = screenHeightDp;
            config.densityDpi = densityDpi;
            return true;
        }
        return false;
    }

    public int adjustDisplayMetricsWidth() {
        return this.currentConfiguredMetricsWidth != -1 ? this.currentConfiguredMetricsWidth : this.compressWidthPixel;
    }

    public int restoreDisplayMetricsWidth() {
        return this.displayWidthPixel;
    }

    public DisplayMetrics adjustDisplayMetrics(DisplayMetrics displayMetrics) {
        int widthPixels = this.currentConfiguredMetricsWidth != -1 ? this.currentConfiguredMetricsWidth : (int) (this.displayWidthPixel / this.deviceWidthRatio);
        int heightPixels = (int) (this.displayHeightPixel / this.deviceHeightRatio);
        float density = this.configuredDisplayDensity != -1.0f ? this.configuredDisplayDensity : this.displayDensity;
        displayMetrics.noncompatWidthPixels = widthPixels;
        displayMetrics.widthPixels = widthPixels;
        displayMetrics.noncompatHeightPixels = heightPixels;
        displayMetrics.heightPixels = heightPixels;
        displayMetrics.scaledDensity = density;
        displayMetrics.density = density;
        displayMetrics.densityDpi = (int) (BASIC_DENSITY_DPI * density);
        return displayMetrics;
    }

    public DisplayMetrics restoreDisplayMetrics(DisplayMetrics displayMetrics) {
        displayMetrics.widthPixels = this.displayWidthPixel;
        displayMetrics.heightPixels = this.displayHeightPixel;
        displayMetrics.density = this.displayDensity;
        displayMetrics.densityDpi = (int) (this.displayDensity * BASIC_DENSITY_DPI);
        return displayMetrics;
    }

    public void debugDeviceInfo(String pkgName, boolean init) {
        String type = init ? "init" : "callback";
        StringBuilder builder = new StringBuilder();
        builder.append("Device ").append(type).append("====================begin").append("\n");
        builder.append("[app=").append(pkgName).append(NavigationBarInflaterView.SIZE_MOD_END).append("\n");
        builder.append("[device=").append(this.mDeviceType).append(", ");
        builder.append("window=").append(this.mWindowMode).append(", ");
        builder.append("screen=").append(this.mScreenType).append(", ");
        builder.append("orientation=").append(this.mOrientation).append(", ");
        builder.append("[displayWidthPixel=").append(this.displayWidthPixel).append(", ");
        builder.append("displayHeightPixel=").append(this.displayHeightPixel).append(", ");
        builder.append("compressWidthPixel=").append(this.compressWidthPixel).append(", ");
        builder.append("compressHeightPixel=").append(this.compressHeightPixel).append(", ");
        builder.append("displayDensity=").append(this.displayDensity).append(", ");
        builder.append("deviceWidthRatio=").append(this.deviceWidthRatio).append(", ");
        builder.append("deviceHeightRatio=").append(this.deviceHeightRatio).append(NavigationBarInflaterView.SIZE_MOD_END).append("\n");
        builder.append("[configuredMetricsWidth=").append(this.configuredMetricsWidth).append(", ");
        builder.append("configuredConfigWidth=").append(this.configuredConfigWidth).append(", ");
        builder.append("configuredDisplayDensity=").append(this.configuredDisplayDensity).append(NavigationBarInflaterView.SIZE_MOD_END).append("\n");
        builder.append("Device ").append(type).append("====================end");
        DebugConfig.debugConfig(builder.toString());
    }
}
