package android.preference;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public interface IVivoDialogPreference {
    AlertDialog.Builder createVigourAlertDialog(CharSequence charSequence, Drawable drawable, CharSequence charSequence2, CharSequence charSequence3);

    void onDialogShow(Dialog dialog);

    void setButtonStyle(AlertDialog alertDialog);

    void setDialogStyle(Dialog dialog);
}
