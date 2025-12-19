package com.android.internal.policy;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import com.android.internal.R;

/* loaded from: classes5.dex */
public final class SystemBarUtils {
    public static int getStatusBarHeight(Context context) {
        return getStatusBarHeight(context.getResources(), context.getDisplay().getCutout());
    }

    public static int getStatusBarHeight(Resources res, DisplayCutout cutout) throws Resources.NotFoundException {
        int defaultSize = res.getDimensionPixelSize(R.dimen.status_bar_height_default);
        int safeInsetTop = cutout == null ? 0 : cutout.getSafeInsetTop();
        int waterfallInsetTop = cutout != null ? cutout.getWaterfallInsets().top : 0;
        return Math.max(safeInsetTop, defaultSize + waterfallInsetTop);
    }

    public static int getStatusBarHeightForRotation(Context context, int targetRot) throws Resources.NotFoundException {
        Insets insets;
        Insets insets2;
        Display display = context.getDisplay();
        int rotation = display.getRotation();
        DisplayCutout cutout = display.getCutout();
        DisplayInfo info = new DisplayInfo();
        display.getDisplayInfo(info);
        if (cutout == null) {
            insets = Insets.NONE;
            insets2 = Insets.NONE;
        } else {
            DisplayCutout rotated = cutout.getRotated(info.logicalWidth, info.logicalHeight, rotation, targetRot);
            Insets insets3 = Insets.of(rotated.getSafeInsets());
            Insets waterfallInsets = rotated.getWaterfallInsets();
            insets = insets3;
            insets2 = waterfallInsets;
        }
        int defaultSize = context.getResources().getDimensionPixelSize(R.dimen.status_bar_height_default);
        return Math.max(insets.top, insets2.top + defaultSize);
    }

    public static int getQuickQsOffsetHeight(Context context) throws Resources.NotFoundException {
        int defaultSize = context.getResources().getDimensionPixelSize(R.dimen.quick_qs_offset_height);
        int statusBarHeight = getStatusBarHeight(context);
        return Math.max(defaultSize, statusBarHeight);
    }
}
