package com.android.internal.widget;

import android.content.Context;
import android.graphics.Canvas;

/* loaded from: classes5.dex */
public interface IVivoFloatingToolbar {
    public static final int RES_INDEX_TBOFP_RADIUS = 12;
    public static final int RES_INDEX_TOOLBAR_CONTAINER_MARGIN = 13;
    public static final int RES_INDEX_TOOLBAR_LEFT_BG = 7;
    public static final int RES_INDEX_TOOLBAR_MIDDLE_BG = 8;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_BTN_ANIM_TOOVERFLOW = 4;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_BTN_LAYOUT = 10;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_BTN_TOARROW = 1;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_BTN_TOARROW_ANIM = 2;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_BTN_TOOVERFLOW = 3;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_ITEM_HEIGHT = 11;
    public static final int RES_INDEX_TOOLBAR_OVERFLOW_ITEM_LAYOUT = 9;
    public static final int RES_INDEX_TOOLBAR_RIGHT_BG = 6;
    public static final int RES_INDEX_TOOLBAR_WHOLE_BG = 5;

    void dispatchDrawContentContainerViewGroup(Canvas canvas, int i, int i2);

    void dummy();

    int getResIdByIndex(int i);

    int getStatusBarHeight();

    boolean holdVigourClipboard();

    void initFloatingToolbarRes(Context context);

    boolean isVivoClipboradEnable();
}
