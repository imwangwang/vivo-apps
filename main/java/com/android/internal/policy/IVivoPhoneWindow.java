package com.android.internal.policy;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.WindowManager;

/* loaded from: classes5.dex */
public interface IVivoPhoneWindow {
    void applySystemUIColorSetting();

    void dummy();

    String getActivityName();

    boolean getIsImmersiveV2FixedColor();

    boolean getIsStartingWindow();

    String getLogTag();

    Object getNavigationBarWindowCallback();

    void getRotation();

    void initSystemUIColor(int i, TypedArray typedArray);

    boolean isActivityIgnoreInNightMode(Context context);

    boolean isDebugSystemUI();

    void setAlienScreenCoverColor(int i, int i2);

    void setHomeIndicatorState(int i);

    void setNavigationBarColor(int i);

    void setNavigationBarColorCallback(int i);

    void setNavigationBarColorInner(int i);

    void setStatusBarColor();

    void updateActivityName(String str);

    void updateLogTag(WindowManager.LayoutParams layoutParams);
}
