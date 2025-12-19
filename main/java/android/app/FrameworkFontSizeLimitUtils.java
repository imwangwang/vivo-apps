package android.app;

import android.content.Context;

/* loaded from: classes.dex */
public class FrameworkFontSizeLimitUtils {
    private static final float FONT_SCALE_THRESHLOD = 0.001f;
    private static final String TAG = "FrameworkFontSizeLimitUtils";
    public static float mNotificationTitleSize = 14.0f;
    public static float mNotificationTextSize = 12.0f;
    private static float[] mScaledDensitys = null;
    private static float[] sSysFontLevel = null;
    private static float DefaultFontSize = 3.0f;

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

    public static void setScaledDensitys(Context context) {
        float[] sysFontLevel = getSysLevel();
        mScaledDensitys = new float[sysFontLevel.length];
        float mCurrentFloat = context.getResources().getDisplayMetrics().scaledDensity / sysFontLevel[getCurFontLevel(context) - 1];
        for (int i = 0; i < mScaledDensitys.length; i++) {
            mScaledDensitys[i] = sysFontLevel[i] * mCurrentFloat;
        }
    }

    public static float[] getSysLevel() {
        if (sSysFontLevel != null) {
            return sSysFontLevel;
        }
        sSysFontLevel = new float[]{0.8f, 0.9f, 1.0f, 1.12f, 1.25f, 1.54f, 1.88f};
        return sSysFontLevel;
    }

    public static float getCurrentFontSize(Context context, float textSize) {
        if (mScaledDensitys == null) {
            setScaledDensitys(context);
        }
        float[] sysFontLevel = getSysLevel();
        float mCurrentFloat = context.getResources().getDisplayMetrics().scaledDensity / sysFontLevel[getCurFontLevel(context) - 1];
        if (mCurrentFloat != DefaultFontSize) {
            DefaultFontSize = mCurrentFloat;
            setScaledDensitys(context);
        }
        int currentFontLevel = getCurFontLevel(context) <= 6 ? getCurFontLevel(context) : 6;
        return mScaledDensitys[currentFontLevel - 1] * textSize;
    }
}
