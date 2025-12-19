package vivo.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.util.TypedValue;
import com.vivo.internal.R;

/* loaded from: classes5.dex */
public class VivoThemeUtil {
    private static int[] sTempCache = new int[1];
    private static final String KEY_THEME = "ro.vivo.rom.style";
    private static final String THEME_STYLE = SystemProperties.get(KEY_THEME, "vigour");

    public enum ThemeType {
        SYSTEM_DEFAULT,
        DIALOG_ALERT,
        CONTEXT_MENU_DIALOG,
        INPUT_METHOD,
        BOOT_NOTIFY_DIALOG,
        FULL_SCREEN,
        DIALOG_SLIDE
    }

    public static String getSystemThemeString() {
        return THEME_STYLE;
    }

    public static boolean isBrightStyle() {
        return "vigour".equals(THEME_STYLE);
    }

    public static boolean isDarkStyle() {
        return "black".equals(THEME_STYLE);
    }

    public static boolean isVigourTheme(Context context) {
        TypedArray typeArray = context.obtainStyledAttributes(R.styleable.VigourFeature);
        boolean hasStyleFlag = typeArray.getBoolean(1, false);
        typeArray.recycle();
        return hasStyleFlag;
    }

    public static boolean isVigourThemeRaw(int themeRes) {
        if (themeRes == 51314930 || themeRes == 51314688 || themeRes == 51314689) {
            return true;
        }
        return false;
    }

    public static int getSystemThemeStyle(ThemeType type) {
        if (isBrightStyle()) {
            switch (type) {
            }
            return 0;
        }
        if (isDarkStyle()) {
            switch (type) {
            }
            return 0;
        }
        return 0;
    }

    public static int getAttributeResId(Context context, int attrId) {
        TypedValue out = new TypedValue();
        context.getTheme().resolveAttribute(attrId, out, true);
        return out.resourceId;
    }

    public static Drawable getDrawable(Context context, int attrId) {
        sTempCache[0] = attrId;
        TypedArray typeArray = context.obtainStyledAttributes(sTempCache);
        Drawable drawable = typeArray.getDrawable(0);
        typeArray.recycle();
        return drawable;
    }

    public static int getColor(Context context, int attrId) {
        sTempCache[0] = attrId;
        TypedArray typeArray = context.obtainStyledAttributes(sTempCache);
        int color = typeArray.getColor(0, 0);
        typeArray.recycle();
        return color;
    }

    public static ColorStateList getColorStateList(Context context, int attrId) {
        sTempCache[0] = attrId;
        TypedArray typeArray = context.obtainStyledAttributes(sTempCache);
        ColorStateList color = typeArray.getColorStateList(0);
        typeArray.recycle();
        return color;
    }
}
