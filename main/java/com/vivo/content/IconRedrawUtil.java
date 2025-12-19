package com.vivo.content;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.FtDeviceInfo;
import com.vivo.common.utils.VLog;
import java.util.HashSet;

/* loaded from: classes5.dex */
public class IconRedrawUtil {
    private static final int DefaultThemePathMode = 0;
    private static final int PriorityThemePathMode = 1;
    private static final String TAG = "IconRedrawUtil";
    private static final boolean OVERSEA = SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    private static final String DEVICETYPE = FtDeviceInfo.getDeviceType();
    private static final boolean IS_FLIP_DEVICE = "flip".equalsIgnoreCase(DEVICETYPE);
    private static final HashSet<String> mDynamicIconSet = new HashSet<>();
    private int mBackColor = -15000805;
    private int mForeColor = -1;
    private int mMainColor = -10027264;
    private boolean mIsP3ColorSupport = false;

    static {
        mDynamicIconSet.add("com.android.dialer");
        mDynamicIconSet.add("com.android.mms");
        mDynamicIconSet.add("com.vivo.gallery");
        mDynamicIconSet.add("com.vivo.notes");
        if (!OVERSEA) {
            mDynamicIconSet.add("com.android.BBKClock");
            mDynamicIconSet.add("com.android.deskclock");
            mDynamicIconSet.add("com.android.dialer.TwelveKeyDialer");
            mDynamicIconSet.add("com.android.filemanager");
            mDynamicIconSet.add("com.bbk.calendar");
            mDynamicIconSet.add("com.android.notes");
            mDynamicIconSet.add("com.vivo.vivoconsole");
        }
        if (IS_FLIP_DEVICE) {
            mDynamicIconSet.add("com.android.dialer.flip.ui.missedcall.SpeedDialCardActivity");
        }
    }

    public boolean isDynamicIcon(String packageName, String activityName) {
        return mDynamicIconSet.contains(packageName) || mDynamicIconSet.contains(activityName);
    }

    public String calculateThemePath(int calculateMode, int StyleMode) {
        switch (calculateMode) {
            case 0:
                break;
            case 1:
                VLog.d(TAG, "PriorityThemePathMode mode hasn't been developed");
                break;
            default:
                VLog.d(TAG, "unKnow mode: " + calculateMode + ", return null");
                break;
        }
        return null;
    }

    public Drawable getAppUnbagedDrawable(Context context, String packageName) {
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo appInfo = packageManager.getApplicationInfo(packageName, 128);
            return appInfo.loadUnbadgedIcon(packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap createDynamicIconInternal(Context context, String packageName, String activityName, String themePath, int styleMode, int userId, int iconSize) {
        String pathReuse;
        int styleReuse;
        Bitmap dynamicIconBitmap = null;
        if (!"com.bbk.calendar".equals(packageName)) {
            if ("com.vivo.weather".equals(packageName)) {
                DynamicIcon dyIcon = DynamicIcon.createDynamicIcon(DynamicIcon.WEATHER_COMP, context, themePath, userId, iconSize);
                if (dyIcon == null) {
                    return null;
                }
                Bitmap dynamicIconBitmap2 = dyIcon.getIcon(context);
                return dynamicIconBitmap2;
            }
            if ("com.android.BBKClock".equals(packageName) || "com.android.deskclock".equals(packageName)) {
                DynamicIcon dyIcon2 = DynamicIcon.createDynamicIcon(DynamicIcon.CLOCK_COMP, context, themePath, userId, iconSize);
                if (dyIcon2 == null) {
                    return null;
                }
                Bitmap dynamicIconBitmap3 = dyIcon2.getIcon(context, true, 1, styleMode, this.mBackColor, this.mForeColor, this.mMainColor);
                return dynamicIconBitmap3;
            }
            VLog.d(TAG, "now version don't support " + packageName + ", return null");
            return null;
        }
        String pathReuse2 = VivoTheme.getReuseThemePath(themePath);
        if (VivoTheme.isStringNotNullAndNotEmpty(pathReuse2)) {
            if (7 != styleMode) {
                if (8 != styleMode) {
                    pathReuse = pathReuse2;
                    styleReuse = styleMode;
                } else {
                    pathReuse = pathReuse2;
                    styleReuse = 3;
                }
            } else {
                pathReuse = pathReuse2;
                styleReuse = 1;
            }
        } else {
            pathReuse = themePath;
            styleReuse = styleMode;
        }
        DynamicIcon dyIcon3 = DynamicIcon.createDynamicIcon(DynamicIcon.CALENDAR_COMP, context, pathReuse, userId, iconSize);
        if (dyIcon3 != null) {
            dynamicIconBitmap = dyIcon3.getIcon(context, true, 1, styleReuse, this.mBackColor, this.mForeColor, this.mMainColor);
        }
        return dynamicIconBitmap;
    }

    public Bitmap drawableToBitmap(Drawable drawable, boolean resizeToThemePackageIcon, int iconSize) {
        Bitmap bitmap = getP3BitmapFromDrawableOrNot(drawable);
        if (bitmap != null) {
            return resizeToThemePackageIcon ? Bitmap.createScaledBitmap(bitmap, iconSize, iconSize, true) : bitmap;
        }
        if (drawable != null && (drawable instanceof BitmapDrawable)) {
            Bitmap bitmap2 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap2 != null && bitmap2.getColorSpace() != null && bitmap2.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                bitmap2.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
            return resizeToThemePackageIcon ? Bitmap.createScaledBitmap(bitmap2, iconSize, iconSize, true) : bitmap2;
        }
        int w = drawable.getIntrinsicWidth();
        int h = drawable.getIntrinsicHeight();
        if (w <= 0 || h <= 0 || resizeToThemePackageIcon) {
            w = iconSize;
            h = iconSize;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap3 = createBitmap(w, h, config, ColorSpace.get(ColorSpace.Named.SRGB), iconSize);
        Canvas canvas = new Canvas(bitmap3);
        canvas.setNightMode(0);
        drawable.setBounds(0, 0, w, h);
        drawable.draw(canvas);
        if (this.mIsP3ColorSupport && bitmap3 != null) {
            bitmap3.setColorSpace(ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        }
        return bitmap3;
    }

    public Bitmap createBitmap(int width, int height, Bitmap.Config config, ColorSpace colorSpace, int iconSize) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        try {
            if (this.mIsP3ColorSupport && colorSpace != null) {
                return Bitmap.createBitmap(width, height, config, true, colorSpace);
            }
            return Bitmap.createBitmap(width, height, config);
        } catch (Exception e) {
            return Bitmap.createBitmap(iconSize, iconSize, config);
        }
    }

    public Bitmap addIconMask(Bitmap inputBitmap, Bitmap maskBitmap, int iconSize) {
        Bitmap clipBitmap = createBitmap(maskBitmap.getWidth(), maskBitmap.getHeight(), maskBitmap.getConfig(), maskBitmap.getColorSpace(), iconSize);
        Canvas canvas = new Canvas(clipBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.setBitmap(clipBitmap);
        canvas.setNightMode(0);
        canvas.drawBitmap(maskBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(inputBitmap, 0.0f, 0.0f, paint);
        return clipBitmap;
    }

    public Bitmap addIconBorder(Bitmap out, Bitmap border) {
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        canvas.setBitmap(out);
        bitmapPaint.setColor(-1184275);
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setStrokeWidth(1.5f);
        bitmapPaint.setAntiAlias(true);
        canvas.drawBitmap(border, 0.0f, 0.0f, bitmapPaint);
        return out;
    }

    private Bitmap getP3BitmapFromDrawableOrNot(Drawable drawable) {
        try {
            if (this.mIsP3ColorSupport && drawable != null && (drawable instanceof BitmapDrawable)) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public Bitmap setBitmapP3ColorSpaceOrNot(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                bitmap.setColorSpace(this.mIsP3ColorSupport ? ColorSpace.get(ColorSpace.Named.DISPLAY_P3) : ColorSpace.get(ColorSpace.Named.SRGB));
            } catch (IllegalArgumentException e) {
                VLog.d(TAG, "setColorSpace error, use bitmap's original colorSpace. because:" + e.getMessage());
            }
        }
        return bitmap;
    }

    public int getSettingsProviderIntValue(Context context, String dbKey, int defaultValue, int userId) {
        if (context == null) {
            return defaultValue;
        }
        try {
            if (context.getContentResolver() == null) {
                return defaultValue;
            }
            int intValue = Settings.System.getIntForUser(context.getContentResolver(), dbKey, defaultValue, userId);
            return intValue;
        } catch (Exception e) {
            VLog.e(TAG, "getSettingsProviderIntValue " + dbKey + ", defaultValue = " + String.valueOf(defaultValue) + ", userId = " + String.valueOf(userId) + ", e = " + e.toString());
            return defaultValue;
        }
    }
}
