package android.content.res;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.util.TypedValue;
import android.widget.IVigourTierConfig;
import java.io.InputStream;

/* loaded from: classes.dex */
public interface IVivoResourcesImpl {
    public static final boolean DEBUG_GLOBAL_THEME;

    void addSkipFiles(int i);

    void adjustValue(int i, int i2, TypedValue typedValue);

    void closeVivoThemeFileForPreloaded();

    Drawable createFromResourceStream(Resources resources, TypedValue typedValue, int i);

    Drawable createFromResourceStream(Resources resources, TypedValue typedValue, AssetManager.AssetInputStream assetInputStream, String str, int i);

    void dummy();

    int[] getIntArray(int i);

    int getNightMode();

    String getPackageName();

    Resources getResources();

    String[] getStringArray(int i);

    CharSequence getText(int i);

    CharSequence[] getTextArray(int i);

    Integer getThemeInt(int i);

    TypedArray getTypedArray(TypedArray typedArray);

    void getValue(int i, TypedValue typedValue);

    void init(Resources resources, String str, int i);

    boolean isSkipFiles(int i);

    boolean isSupportGlobalTheme();

    boolean isSupportThemeColor();

    void loadThemeValues();

    InputStream openRawResource(int i, TypedValue typedValue);

    void reInit();

    void reset();

    void resetThemeResources();

    void setNightMode(int i);

    void updateConfigurationAfter(ResourcesImpl resourcesImpl, int i);

    int updateConfigurationBefore(ResourcesImpl resourcesImpl, Configuration configuration);

    void updateThemeCustomParas(long j);

    static {
        DEBUG_GLOBAL_THEME = IVigourTierConfig.RESOURCES_DEBUG && MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    }
}
