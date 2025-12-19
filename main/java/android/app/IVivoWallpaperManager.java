package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public interface IVivoWallpaperManager {
    void dummy();

    Bitmap getCropedBitmapForFold(Bitmap bitmap, Context context);

    Bitmap getCurrWallpaper(IWallpaperManager iWallpaperManager, WallpaperManager wallpaperManager, Context context, boolean z, int i, float f, boolean z2);

    ComponentName getDefaultAuxiliaryWallpaperComponent();

    String getDefaultColorWallpaperComponent();

    InputStream getVgcWallpaper();

    String getVgcWallpaperPath();

    long getWallpaperFileLastModifyTime(IWallpaperManager iWallpaperManager, Context context, int i, int i2);

    String getWpProp(String str);

    InputStream openDefaultWpForCustom();

    int setBitmapForMultiService(WallpaperManager wallpaperManager, Context context, Bitmap bitmap, Rect rect, boolean z, int i) throws IOException;

    void setOtherDisplaysImageWallpaper(WallpaperManager wallpaperManager, int i);

    int setResourceForMultiService(WallpaperManager wallpaperManager, int i, int i2) throws IOException;

    void setStreamForLandscape(InputStream inputStream, int i, int i2, Context context) throws IOException;

    int setStreamForMultiService(WallpaperManager wallpaperManager, InputStream inputStream, Rect rect, boolean z, int i) throws IOException;

    void setWallpaperFileLastModifyTime(IWallpaperManager iWallpaperManager, Context context, int i, int i2, long j);

    void showOceanWallpaperDialog(View.OnClickListener onClickListener, Context context, CharSequence charSequence);
}
