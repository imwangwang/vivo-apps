package android.widget;

import android.content.ClipData;
import android.content.Context;
import android.graphics.BaseCanvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.DragEvent;
import java.util.HashMap;

/* loaded from: classes4.dex */
public interface IVivoTextView {
    public static final int ID_START_SELECTING_TEXT = 16908328;
    public static final int ID_SWITCH_INPUT_METHOD = 16908324;
    public static final int ID_TEXT_CLIPBOARD = 51183693;
    public static final int ID_TEXT_LIVE = 51183872;
    public static final int ID_TEXT_SEARCH = 51183964;
    public static final int VCD_LC_ASSITE = 6;
    public static final int VCD_LC_CLIPBOARD = 1;

    public interface DrawingTextBackground {
        void InvertByNightMode(BaseCanvas baseCanvas, boolean z);
    }

    public interface IVivoTextViewExport {
        IVivoTextView getVivoInjectInstance();
    }

    boolean canSearch();

    boolean canShowClipboardDialog();

    boolean clipboardDialogShowing();

    void dummy();

    int getOffsetAtCoordinateForEndCursor(TextView textView, int i, float f);

    void hideClipboard(boolean z);

    boolean isCanHandleDragClipData(DragEvent dragEvent, TextView textView);

    boolean isCanShowCursorWhenInputTypeNull();

    boolean isClipboardShowing();

    boolean isCustomAutoFillEnable();

    boolean isEditToolbarEnabled();

    boolean isEndCursorSupport();

    boolean isEndCursorSupportFlag();

    boolean isOnTouchFinished();

    boolean isShowToobar();

    boolean isSupportLayoutEngineNonSystemAppList();

    boolean isSupportTextStretchLimitAppList();

    boolean isTextViewDiscardNextActionUp();

    boolean isUpdateTextColorByRamLess();

    boolean isUsedAospFont();

    boolean isUsedVivoSansFont(Typeface typeface);

    boolean isVivoClipboradEnable();

    boolean isVivoRomStyle();

    void noteTextViewChanged(Context context, CharSequence charSequence);

    boolean onTextContextMenuItem(int i);

    void pastelc(Context context, ClipData clipData);

    void reportExtractedTextforClipboardInput();

    void scrollByForInputMethod(int i, int i2);

    void setCanShowCursorWhenInputTypeNull();

    void setClipboardShowing(boolean z);

    void setCustomAutoFillEnable(boolean z);

    void setEditToolbarEnable(boolean z);

    void setEditor(Editor editor);

    void setEndCursorSupportFlag(boolean z);

    void setOnTouchFinished(boolean z);

    void setPaintSystemColor(Paint paint);

    void setShowToobar(boolean z);

    void setTextViewDiscardNextActionUp(boolean z);

    void showClipboard();

    void showToast(int i);

    void stopTextLive();

    void vcd_lc_1(Context context, String str, String str2, String str3, String str4);

    void vcd_lc_1(Context context, String str, String str2, HashMap<String, String> map);

    void viewClicked();
}
