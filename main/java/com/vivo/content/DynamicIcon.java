package com.vivo.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.MediaMetrics;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.util.FtDeviceInfo;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public abstract class DynamicIcon {
    protected static final int DEFAULT_SQUARE = 1;
    protected static final int INVALID_MORPH_ICON_STYLE = -1;
    protected static final boolean IS_OS_4_0;
    private static final String TAG = "FrameworkDynamicIcon";
    protected final String DYNAMIC_MANIFEST_NAME = "manifest.xml";
    protected final String TAG_ICON = "ICON";
    protected ComponentName mComponentName;
    protected Context mContext;
    protected static String DYNAMIC_ICON_DIR = null;
    protected static final ComponentName CALENDAR_COMP = new ComponentName("com.bbk.calendar", "com.bbk.calendar.MainActivity");
    protected static final ComponentName WEATHER_COMP = new ComponentName("com.vivo.weather", "com.vivo.weather.WeatherMain");
    protected static final ComponentName CLOCK_COMP = new ComponentName("com.android.BBKClock", "com.android.BBKClock.Timer");
    private static final ConcurrentHashMap<Integer, Typeface> sTypefacesCache = new ConcurrentHashMap<>();
    protected static final boolean OVERSEA = SystemProperties.get("ro.vivo.product.overseas", "").equals(MediaMetrics.Value.YES);
    protected static final String BBK_PRODUCT_MODEL = SystemProperties.get("ro.product.model.bbk", "unknown");
    private static final String DEVICETYPE = FtDeviceInfo.getDeviceType();
    protected static final boolean IS_TABLET_DEVICE = "tablet".equalsIgnoreCase(DEVICETYPE);
    private static final boolean IS_PHONE_DEVICE = "phone".equalsIgnoreCase(DEVICETYPE);
    private static final boolean IS_FOLDABLE_DEVICE = "foldable".equalsIgnoreCase(DEVICETYPE);
    protected static int mUserId = 0;
    protected static int mIconSize = 240;
    private static List<String> mDensitySwitcheProjectList = Arrays.asList("PD2141", "PD2145", "PD2170", "PD2172", "PD2185", "PD2186", "PD2171", "PD2217", "PD2218", "PD2227", "PD2243");
    public static float DYNAMIC_ICON_INFO_SCALE = 1.0f;

    protected abstract Bitmap createDynamicIcon(Context context);

    protected abstract Bitmap createExploreDynamicIcon(Context context, int i, int i2, int i3, int i4, int i5);

    protected abstract void parserConfig(File file, boolean z, int i, boolean z2);

    static {
        boolean z = false;
        if ("Funtouch".equalsIgnoreCase(FtBuild.getOsName()) && FtBuild.getRomVersion() >= 14.0f) {
            z = true;
        }
        IS_OS_4_0 = z;
    }

    public Bitmap getIcon(Context context) {
        return getIcon(context, false, 1, 2, -15000805, -1, -10027264);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public Bitmap getIcon(Context context, boolean isOs2NewTheme, int morphState, int iconStyle, int backColor, int foreColor, int mainColor) {
        Bitmap icon;
        ?? r9 = context;
        if (r9 != 0 && this.mContext != r9) {
            this.mContext = r9;
        }
        ?? CreateDynamicIcon = 0;
        if (this.mComponentName == null) {
            icon = null;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append(DYNAMIC_ICON_DIR);
            builder.append(this.mComponentName.getPackageName());
            builder.append("/");
            String dir = getDensityResPath(context.getResources());
            File config = new File(builder.toString() + dir + "manifest.xml");
            if (!config.exists()) {
                icon = null;
                ?? CreateExploreDynamicIcon = "getIcon e = ";
                File config2 = new File(builder.toString() + "manifest.xml");
                if (config2.exists()) {
                    try {
                        parserConfig(config2, isOs2NewTheme, morphState, false);
                        if (isOs2NewTheme) {
                            CreateExploreDynamicIcon = createExploreDynamicIcon(context, morphState, iconStyle, backColor, foreColor, mainColor);
                        } else {
                            Bitmap icon2 = createDynamicIcon(context);
                            CreateExploreDynamicIcon = icon2;
                        }
                        return CreateExploreDynamicIcon;
                    } catch (Exception e) {
                        VLog.e(TAG, new StringBuilder().append(CreateExploreDynamicIcon).append(e).toString());
                    }
                }
            } else {
                try {
                    parserConfig(config, isOs2NewTheme, morphState, false);
                    try {
                        if (isOs2NewTheme) {
                            r9 = TAG;
                            icon = null;
                            CreateDynamicIcon = createExploreDynamicIcon(context, morphState, iconStyle, backColor, foreColor, mainColor);
                        } else {
                            r9 = TAG;
                            icon = null;
                            CreateDynamicIcon = createDynamicIcon(context);
                        }
                        return CreateDynamicIcon;
                    } catch (Exception e2) {
                        e = e2;
                        VLog.e(r9, new StringBuilder().append(CreateDynamicIcon).append(e).toString());
                        return icon;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r9 = TAG;
                    icon = null;
                    CreateDynamicIcon = "getIcon e = ";
                }
            }
        }
        return icon;
    }

    protected String getDensityResPath(Resources res) {
        int density = res.getDisplayMetrics().densityDpi;
        switch (density) {
            case 240:
                return "res/drawable-sw360dp-hdpi/";
            case 320:
                return "res/drawable-sw360dp-xhdpi/";
            case 480:
                return "res/drawable-sw360dp-xxhdpi/";
            case 640:
                return "res/drawable-sw360dp-xxxhdpi/";
            default:
                return null;
        }
    }

    public static DynamicIcon createDynamicIcon(ComponentName componetName, Context context, String themePath, int UserId, int iconSize) {
        if (componetName == null) {
            return null;
        }
        if ((IS_PHONE_DEVICE || IS_FOLDABLE_DEVICE) && !OVERSEA) {
            DYNAMIC_ICON_INFO_SCALE = getIconInfoDensityScale(context);
            if (DYNAMIC_ICON_INFO_SCALE != 1.0f) {
                VLog.d(TAG, "createDynamicIcon scale = " + String.valueOf(DYNAMIC_ICON_INFO_SCALE));
            }
        }
        DYNAMIC_ICON_DIR = themePath + VivoTheme.getThemeIconPath(themePath) + "dynamic_icon/";
        mUserId = UserId;
        mIconSize = iconSize;
        if (componetName.equals(CALENDAR_COMP)) {
            DynamicIcon icon = new DynamicCalendarIcon(componetName);
            return icon;
        }
        if (componetName.equals(WEATHER_COMP)) {
            DynamicIcon icon2 = DynamicWeatherIcon.getInstance(componetName, context);
            return icon2;
        }
        if (!componetName.equals(CLOCK_COMP)) {
            return null;
        }
        DynamicIcon icon3 = new DynamicClockIcon(componetName, context);
        return icon3;
    }

    public synchronized Typeface getTypefaceCatch(int fontWeight) {
        if (sTypefacesCache != null && sTypefacesCache.containsKey(Integer.valueOf(fontWeight))) {
            return sTypefacesCache.get(Integer.valueOf(fontWeight));
        }
        Typeface type = getTypeface(fontWeight);
        if (type != null) {
            sTypefacesCache.put(Integer.valueOf(fontWeight), type);
        }
        return type;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d7 A[Catch: all -> 0x0056, Exception -> 0x0059, TryCatch #1 {Exception -> 0x0059, blocks: (B:60:0x000d, B:83:0x005e, B:84:0x0076, B:90:0x00a2, B:92:0x00c8, B:94:0x00d1, B:95:0x00d7, B:97:0x00db), top: B:109:0x000d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00db A[Catch: all -> 0x0056, Exception -> 0x0059, TRY_LEAVE, TryCatch #1 {Exception -> 0x0059, blocks: (B:60:0x000d, B:83:0x005e, B:84:0x0076, B:90:0x00a2, B:92:0x00c8, B:94:0x00d1, B:95:0x00d7, B:97:0x00db), top: B:109:0x000d, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Typeface getTypeface(int r8) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.DynamicIcon.getTypeface(int):android.graphics.Typeface");
    }

    protected float getDensityScale() {
        if (this.mContext == null || !mDensitySwitcheProjectList.contains(BBK_PRODUCT_MODEL)) {
            return 1.0f;
        }
        float densityScale = this.mContext.getResources().getDisplayMetrics().density;
        return densityScale;
    }

    protected static boolean is2kDensitySwitch() {
        return mDensitySwitcheProjectList.contains(BBK_PRODUCT_MODEL);
    }

    private static float getIconInfoDensityScale(Context context) {
        if (context != null) {
            try {
                Resources res = context.getResources();
                if (res != null && res.getDisplayMetrics() != null) {
                    int widthPixels = res.getDisplayMetrics().widthPixels;
                    int heightPixels = res.getDisplayMetrics().heightPixels;
                    int displayPixels = widthPixels < heightPixels ? widthPixels : heightPixels;
                    if (displayPixels >= 1400 && displayPixels <= 1480) {
                        return 1.3333334f;
                    }
                    if (displayPixels >= 1200 && displayPixels <= 1300) {
                        return 1.1428572f;
                    }
                    if (displayPixels >= 1150 && displayPixels < 1200) {
                        return 1.0833334f;
                    }
                    return 1.0f;
                }
                return 1.0f;
            } catch (Exception e) {
                VLog.e(TAG, "getIconInfoDensityScale e = " + e);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    protected float getDisplaySizeDensityScale() {
        Resources res;
        float densityScale = 1.0f;
        if (this.mContext != null && (res = this.mContext.getResources()) != null) {
            try {
                float density = res.getDisplayMetrics().density;
                int widthPixels = res.getDisplayMetrics().widthPixels;
                int heightPixels = res.getDisplayMetrics().heightPixels;
                int displayPixels = widthPixels < heightPixels ? widthPixels : heightPixels;
                if (displayPixels > 1440 || (IS_FOLDABLE_DEVICE && displayPixels < 1000)) {
                    displayPixels = 1080;
                }
                densityScale = density / (displayPixels / 360.0f);
                if (densityScale != 1.0d) {
                    VLog.d(TAG, "getDisplaySizeDensityScale density = " + String.valueOf(density) + ", displayPixels = " + String.valueOf(displayPixels) + ", densityScale = " + String.valueOf(densityScale));
                }
            } catch (Exception exception) {
                VLog.e(TAG, "getDisplaySizeDensityScale exception = " + exception.toString());
            }
        }
        return densityScale;
    }

    protected void setBitmapDensityFromContext(Bitmap bitmap) {
        if (bitmap != null && this.mContext != null && this.mContext.getResources() != null && this.mContext.getResources().getConfiguration() != null && bitmap.getDensity() != this.mContext.getResources().getConfiguration().densityDpi) {
            VLog.d(TAG, "setBitmapDensityFromContext bitmapDensity = " + String.valueOf(bitmap.getDensity()) + ", contextDensity = " + String.valueOf(this.mContext.getResources().getConfiguration().densityDpi));
            bitmap.setDensity(this.mContext.getResources().getConfiguration().densityDpi);
        }
    }
}
