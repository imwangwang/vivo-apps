package com.vivo.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.provider.Settings;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class FontSizeLimitUtils {
    private static final float FONT_SCALE_THRESHLOD = 0.001f;
    private static final String TAG = "FontSizeUtils";
    private static float[] sSysFontLevel = null;

    public static boolean resetFontsizeIfneeded(Context context, TextView textView, int fontLimit) {
        if (textView != null) {
            List<TextView> listTextView = new ArrayList<>();
            listTextView.add(textView);
            return resetFontsizeIfneeded(context, listTextView, fontLimit);
        }
        return false;
    }

    public static boolean resetFontsizeIfneeded(Context context, List<TextView> listTextView, int fontLimit) {
        try {
            int curFontLevel = getCurFontLevel(context);
            float[] sysFontLevel = getSysLevel();
            if (fontLimit > 0 && curFontLevel > fontLimit && curFontLevel > 0 && curFontLevel <= sysFontLevel.length && listTextView != null) {
                for (TextView textView : listTextView) {
                    float limitSize = (textView.getTextSize() / context.getResources().getConfiguration().fontScale) * sysFontLevel[fontLimit - 1];
                    VLog.d(TAG, "need limt font size, current sys level=" + curFontLevel + ", limit level=" + fontLimit + ", current size=" + textView.getTextSize() + ", limit size=" + limitSize);
                    textView.setTextSize(0, limitSize);
                }
                return true;
            }
        } catch (Exception e) {
            VLog.e(TAG, "resetFontsizeIfneeded error=" + e.getMessage());
        }
        return false;
    }

    public static int getCurFontLevel(Context context) {
        float fontScale = context.getResources().getConfiguration().fontScale;
        float[] sysFontLevel = getSysLevel();
        for (int i = 0; i < sysFontLevel.length; i++) {
            if (fontScale < sysFontLevel[i] + 0.001f) {
                int fontLevel = i + 1;
                return fontLevel;
            }
        }
        return 3;
    }

    public static float[] getSysLevel() {
        if (sSysFontLevel != null) {
            return sSysFontLevel;
        }
        try {
            String fontSizeLevelStr = getSystemProperties("persist.vivo.font_size_level");
            VLog.d(TAG, "getSysLevel: " + fontSizeLevelStr);
            if (fontSizeLevelStr != null) {
                String[] fontSizeLevel = fontSizeLevelStr.split(NavigationBarInflaterView.GRAVITY_SEPARATOR);
                sSysFontLevel = new float[fontSizeLevel.length];
                for (int i = 0; i < fontSizeLevel.length; i++) {
                    sSysFontLevel[i] = Float.parseFloat(fontSizeLevel[i]);
                }
                return sSysFontLevel;
            }
        } catch (Exception e) {
            VLog.e(TAG, "getSysLevel error=" + e.getMessage());
        }
        sSysFontLevel = new float[]{0.8f, 0.9f, 1.0f, 1.12f, 1.25f, 1.54f, 1.88f};
        return sSysFontLevel;
    }

    public static String getSystemProperties(String key) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> ownerClass = Class.forName("android.os.SystemProperties");
            Class<?>[] classes = {String.class};
            Method m = ownerClass.getDeclaredMethod("get", classes);
            m.setAccessible(true);
            return (String) m.invoke(null, key);
        } catch (Exception e) {
            VLog.e(TAG, "getSystemProperties exception, e = " + e.getMessage());
            return null;
        }
    }

    public static int getDisplayLevel(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "vivo_settings_density_index");
        } catch (Settings.SettingNotFoundException e) {
            VLog.e(TAG, "getDisplayLevel exception, e = " + e.getMessage());
            return -1;
        }
    }

    public static boolean isDisplayMaxLevel(Context context) {
        int level = getDisplayLevel(context);
        return level >= 4;
    }

    public static boolean isMaxDisplay(Context context, int limit) {
        boolean isMaxDisplay = isDisplayMaxLevel(context);
        boolean isMaxFont = getCurFontLevel(context) >= limit;
        return isMaxDisplay && isMaxFont;
    }

    private static float getDefaultDisplayDensity() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> ownerClass = Class.forName("com.android.settingslib.display.DisplayDensityUtils");
            Class<?>[] cls = {Integer.class};
            Method method = ownerClass.getDeclaredMethod("getDefaultDisplayDensity", cls);
            method.setAccessible(true);
            return ((Float) method.invoke(null, 0)).floatValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float getDisplayDensityFactor() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        float defDensity = getDefaultDisplayDensity();
        if (defDensity != 0.0f) {
            float factor = Resources.getSystem().getConfiguration().densityDpi / defDensity;
            return Math.round(factor);
        }
        return 1.0f;
    }
}
