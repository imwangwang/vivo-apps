package com.android.internal.policy;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.android.internal.view.menu.ContextMenuBuilder;

/* loaded from: classes5.dex */
public interface IVivoDecorView {

    public interface IVivoDecorViewExport {
        IVivoDecorView getVivoInjectInstance();
    }

    Drawable changeBackgroundInFreeformIfNeeded(Drawable drawable);

    void dispatchTouchEvent(MotionEvent motionEvent);

    String getActivityName();

    float getAvailableWidth(Context context, float f);

    int getCaptionHeight();

    ContextMenuBuilder getContextMenu(Context context);

    int getMainPageNavigationColor();

    int getWindowMode();

    boolean isForceBlackBackgroundColorInSplit(String str);

    boolean isInVivoFreeform();

    boolean isShowingWallpaper();

    boolean isTranslucent();

    boolean isVivoFreeformFeatureSupport();

    void measureFreeFormFakeStatusBarBackgroundIfNeeded(View view, String str);

    void onAttachedToWindow(PhoneWindow phoneWindow);

    void onDetachedFromWindow();

    void setWindow(PhoneWindow phoneWindow);

    boolean shouldBeImmersive();

    boolean shouldColorViewsAnimate();

    boolean shouldForceLayoutForVivoFreeform();

    boolean shouldUseCaptionHeight();

    boolean shouldUseMainPageColor(Window window);

    void updateDecorCaptionStatus(Configuration configuration);

    void updateDecorCaptionStatusForVivoFreeform(Configuration configuration);

    void updateFreeformAppWindow(ViewGroup viewGroup, View view);

    int updateMainPageNavigationColor(Window window, int i);
}
