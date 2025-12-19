package vivo.app.gfxdisp;

import android.app.ActivityThread;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;

/* loaded from: classes5.dex */
public abstract class AbsVivoGfxDisplayManager {
    public abstract void changeOutRect(ActivityThread activityThread, Rect rect);

    public abstract void clearPreloadedDrawables(Configuration configuration);

    public abstract int getDensityDpi(int i);

    public abstract float getScaleAppInfo();

    public abstract boolean interceptUpdate(int i, float f);

    public abstract Drawable loadDrawable(Drawable drawable, Resources resources, TypedValue typedValue, int i, int i2, Drawable.ConstantState constantState, long j, Configuration configuration, ResourcesImpl resourcesImpl);

    public abstract void setLoadDensityDpi(int i);

    public abstract void setScaleAppInfo(float f);

    public abstract void test(String str);

    public abstract Rect updateFrame(Rect rect);

    public abstract Insets updateInsets(Insets insets);
}
