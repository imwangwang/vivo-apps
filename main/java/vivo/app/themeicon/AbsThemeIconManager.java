package vivo.app.themeicon;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsThemeIconManager {
    public abstract int getIconBackColor();

    public abstract int getIconColorMode();

    public abstract int getIconColorPreMode();

    public abstract int getIconForeColor();

    public abstract boolean getIconIsBackColorBright();

    public abstract boolean getIconIsMonoStyle();

    public abstract int getIconMainColor();

    public abstract int getMaskType(String str);

    public abstract int getSystemColorMode();

    public abstract int getSystemColorPreMode();

    public abstract int[] getSystemColorWheelIntArray();

    public abstract SystemColorShadesParam getSystemColorWheelShadesParam();

    public abstract int getSystemFillet();

    public abstract int getSystemFilletLevel();

    public abstract int getSystemFontSize();

    public abstract String getSystemMYColorInfo();

    public abstract int getSystemPrimaryColor();

    public abstract int getSystemSecondaryColor();

    public abstract int[] getSystemShadesByPrimaryColor(int i);

    public abstract int[][] getSystemShadesByPrimaryColors(int[] iArr);

    public abstract int getSystemShadow();

    public abstract int getThemeConfigIconRadius();

    public abstract int getThemeConfigIconSize();

    public abstract int getThemeConfigIconStyle();

    public abstract List<String> getThemeCustomFilletList();

    public abstract Bundle getThemeCustomParasBundle(String str);

    public abstract List<String> getThemeCustomPrimaryColorList();

    public abstract List<String> getThemeCustomSecondaryColorList();

    public abstract String getThemePath();

    public abstract String getThemePath(int i);

    public abstract String getThemePath(int i, int i2);

    public abstract boolean isEnableSystemColorMode();

    public abstract boolean isInThemeCustomFillet(String str);

    public abstract boolean isInThemeCustomFontSize(String str);

    public abstract boolean isInThemeCustomPrimaryColor(String str);

    public abstract boolean isInThemeCustomSecondaryColor(String str);

    public abstract boolean isInThemeCustomShadow(String str);

    public abstract boolean isMaskToastString(String str);

    public abstract boolean pickColorForIcon(Bitmap bitmap);

    public abstract boolean pickColorForSystem(Bitmap bitmap);

    public abstract boolean registerIconColorChangeListener(IconColorListener iconColorListener);

    public abstract boolean registerSystemColorChangeListener(SystemColorListener systemColorListener);

    public abstract boolean registerSystemColorExtChangeListener(SystemColorExtListener systemColorExtListener);

    public abstract boolean registerSystemColorWheelChangeListener(SystemColorWheelListener systemColorWheelListener);

    public abstract boolean registerSystemFilletChangeListener(SystemFilletListener systemFilletListener);

    public abstract boolean registerSystemFontSizeChangeListener(SystemFontSizeListener systemFontSizeListener);

    public abstract boolean registerSystemShadowChangeListener(SystemShadowListener systemShadowListener);

    public abstract boolean setColorForIcon(int i, int i2, int i3, boolean z, boolean z2);

    public abstract boolean setColorForSystem(int i, int i2);

    public abstract boolean setColorInfoForSystemMY(int i, int i2, int i3, int i4, int i5, String str, String str2, int i6);

    public abstract boolean setColorModeForIcon(int i);

    public abstract boolean setColorModeForSystem(int i);

    public abstract boolean setColorPreModeForIcon(int i);

    public abstract boolean setColorPreModeForSystem(int i);

    public abstract boolean setColorWheelForSystemMY(int[] iArr, int i, int i2, int i3, int i4, int i5, String str, String str2, int i6);

    public abstract boolean setFilletForSystem(int i, int i2);

    public abstract boolean setFontSizeForSystem(int i);

    public abstract boolean setShadowForSystem(int i);

    public abstract boolean unregisterIconColorChangeListener(IconColorListener iconColorListener);

    public abstract boolean unregisterSystemColorChangeListener(SystemColorListener systemColorListener);

    public abstract boolean unregisterSystemColorExtChangeListener(SystemColorExtListener systemColorExtListener);

    public abstract boolean unregisterSystemColorWheelChangeListener(SystemColorWheelListener systemColorWheelListener);

    public abstract boolean unregisterSystemFilletChangeListener(SystemFilletListener systemFilletListener);

    public abstract boolean unregisterSystemFontSizeChangeListener(SystemFontSizeListener systemFontSizeListener);

    public abstract boolean unregisterSystemShadowChangeListener(SystemShadowListener systemShadowListener);
}
