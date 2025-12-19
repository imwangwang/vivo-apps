package android.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Editor;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public interface IVivoEditor {
    public static final int MENU_ITEM_ORDER_CLIPBOARD = 11;
    public static final int VCD_LC_ASSITE = 6;
    public static final int VCD_LC_CLIPBOARD = 1;

    void checkMinOffset();

    void dummy();

    int getCustomErrorX();

    int getMagnifierCornerRadius(Context context);

    Drawable getMagnifierPopupOverlay(Context context);

    boolean getSupportOverlapHandleView(Context context);

    int[] getSystemColorIntArray();

    View.DragShadowBuilder getTextThumbnailBuilder(int i, int i2);

    int getminOffsetForEndCursor(TextView textView, boolean z, int i);

    boolean isInApLockMode();

    boolean isNeedToggleActionMode(ActionMode actionMode, MotionEvent motionEvent);

    boolean isShowAssistMenuItem(String str);

    boolean isSupportedActivity(String str, CharSequence charSequence, boolean z);

    boolean isTranslator(String str);

    boolean isVivoClipboradEnable();

    boolean isVivoRomStyle();

    boolean isVivoTranslateEnable(List<ResolveInfo> list);

    boolean isXSpace(int i, Context context);

    void markDragDropText(int i, int i2);

    boolean needPositionEnd(int i, float f);

    void onPrepareActionModeExt(ActionMode actionMode, Menu menu);

    void populateMenuWithItemsExt(Menu menu);

    List<ResolveInfo> queryProcessTextActivitiesAsUser(Intent intent, Context context);

    void reportDragEvent();

    void restoreDragDropText();

    void saveCursorColorFilter(Drawable drawable);

    void saveHandleColorFilter(Drawable drawable);

    void setCursorSystemColor(Drawable drawable);

    void setHandleViewSystemColor(Drawable drawable);

    boolean shouldHideClipboard();

    void startInsertionActionMode(Editor.TextActionModeCallback textActionModeCallback);

    void updateSelectAllItemExt(Menu menu);

    void vcd_lc_1(Context context, String str, String str2, String str3, String str4);

    void vcd_lc_1(Context context, String str, String str2, HashMap<String, String> map);
}
