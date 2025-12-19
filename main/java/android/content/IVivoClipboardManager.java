package android.content;

import android.view.View;
import android.view.inputmethod.ExtractedText;

/* loaded from: classes.dex */
public interface IVivoClipboardManager {
    boolean canShowClipboardInput(IClipboard iClipboard);

    void hideClipboardInput(IClipboard iClipboard, boolean z);

    boolean isClipboardInputShowing(IClipboard iClipboard);

    boolean isClipboardInputTargetView(IClipboard iClipboard, View view);

    void reportExtractedText(IClipboard iClipboard, ExtractedText extractedText, View view);

    void showClipboardInput(Context context, IClipboard iClipboard, View view);

    void showRemoteStatementDialog(IClipboard iClipboard, View view);

    void viewClicked(Context context, IClipboard iClipboard, View view);
}
