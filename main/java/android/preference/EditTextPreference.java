package android.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.IVigourTierConfig;
import android.widget.LinearLayout;
import com.android.internal.R;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.FontSizeLimitUtils;
import vivo.util.VivoThemeUtil;

@Deprecated
/* loaded from: classes3.dex */
public class EditTextPreference extends DialogPreference {
    private boolean isTierOS;
    private boolean isVigourTheme;
    private EditText mEditText;
    private String mText;
    private boolean mTextSet;
    private IVivoEditTextPreference mVivoEditTextPreference;
    private Context mcontext;

    public EditTextPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.isTierOS = IVigourTierConfig.VIGOUR_OVER_SEAS_OS;
        this.mcontext = context;
        this.isVigourTheme = VivoThemeUtil.isVigourTheme(context);
        if (!this.isTierOS) {
            VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
            if (vivoSystemFrameworkFactory != null) {
                this.mVivoEditTextPreference = vivoSystemFrameworkFactory.createVivoEditTextPreference(context);
            }
            if (this.mVivoEditTextPreference != null) {
                this.mEditText = this.mVivoEditTextPreference.createEditText(context, attrs, defStyleAttr);
            } else {
                this.mEditText = new EditText(context, attrs);
            }
        } else {
            this.mEditText = new EditText(context, attrs);
        }
        this.mEditText.setId(16908291);
        this.mEditText.setEnabled(true);
    }

    public EditTextPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public EditTextPreference(Context context, AttributeSet attrs) {
        this(context, attrs, 16842898);
    }

    public EditTextPreference(Context context) {
        this(context, null);
    }

    public void setText(String text) {
        boolean changed = !TextUtils.equals(this.mText, text);
        if (changed || !this.mTextSet) {
            this.mText = text;
            this.mTextSet = true;
            persistString(text);
            if (changed) {
                notifyDependencyChange(shouldDisableDependents());
                notifyChanged();
            }
        }
    }

    public String getText() {
        return this.mText;
    }

    @Override // android.preference.DialogPreference
    protected void onBindDialogView(View view) {
        super.onBindDialogView(view);
        EditText editText = this.mEditText;
        editText.lambda$setTextAsync$0(getText());
        ViewParent oldParent = editText.getParent();
        if (oldParent != view) {
            if (oldParent != null && !removeVigourOldParent(oldParent)) {
                ((ViewGroup) oldParent).removeView(editText);
            }
            onAddEditTextToDialogView(view, editText);
        }
    }

    @Override // android.preference.DialogPreference
    protected void showDialog(Bundle state) {
        super.showDialog(state);
        this.mEditText.requestFocus();
        this.mEditText.getWindowInsetsController().show(WindowInsets.Type.ime());
    }

    protected void onAddEditTextToDialogView(View dialogView, EditText editText) {
        ViewGroup container = (ViewGroup) dialogView.findViewById(R.id.edittext_container);
        if (FontSizeLimitUtils.getCurFontLevel(this.mcontext) >= 5 && FontSizeLimitUtils.getDisplayLevel(this.mcontext) >= 3 && container != null && this.isVigourTheme) {
            ViewGroup.LayoutParams lp = container.getLayoutParams();
            if (lp instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) lp).setMargins(0, dp2px(9), 0, dp2px(46));
                container.setLayoutParams(lp);
            }
        }
        if (container != null) {
            ViewParent parent = editText.getParent();
            if (parent != null && isVigourEditTextLayout()) {
                container.addView((ViewGroup) parent, -1, -2);
            } else {
                container.addView(editText, -1, -2);
            }
        }
    }

    private int dp2px(int dp) {
        try {
            this.mcontext.getResources();
            float density = Resources.getSystem().getDisplayMetrics().density;
            return (int) ((dp * density) + 0.5f);
        } catch (Exception e) {
            return 0;
        }
    }

    @Override // android.preference.DialogPreference
    protected void onDialogClosed(boolean positiveResult) {
        super.onDialogClosed(positiveResult);
        if (positiveResult) {
            String value = this.mEditText.getText().toString();
            if (callChangeListener(value)) {
                setText(value);
            }
        }
    }

    @Override // android.preference.Preference
    protected Object onGetDefaultValue(TypedArray a, int index) {
        return a.getString(index);
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean restoreValue, Object defaultValue) {
        setText(restoreValue ? getPersistedString(this.mText) : (String) defaultValue);
    }

    @Override // android.preference.Preference
    public boolean shouldDisableDependents() {
        return TextUtils.isEmpty(this.mText) || super.shouldDisableDependents();
    }

    public EditText getEditText() {
        return this.mEditText;
    }

    private boolean removeVigourOldParent(ViewParent oldParent) {
        if (!isVigourEditTextLayout() || ((ViewGroup) oldParent).getId() == 16908988 || !(oldParent instanceof LinearLayout)) {
            return false;
        }
        LinearLayout editContentLayout = (LinearLayout) oldParent;
        if (editContentLayout.getId() == 51183623) {
            ViewParent editContainer = editContentLayout.getParent();
            if (editContainer != null) {
                ((ViewGroup) editContainer).removeView(editContentLayout);
                return true;
            }
            return true;
        }
        return false;
    }

    private boolean isVigourEditTextLayout() {
        return !this.isTierOS && this.isVigourTheme;
    }

    @Override // android.preference.DialogPreference, android.preference.Preference
    protected Parcelable onSaveInstanceState() {
        Parcelable superState = super.onSaveInstanceState();
        if (isPersistent()) {
            return superState;
        }
        SavedState myState = new SavedState(superState);
        myState.text = getText();
        return myState;
    }

    @Override // android.preference.DialogPreference, android.preference.Preference
    protected void onRestoreInstanceState(Parcelable state) {
        if (state == null || !state.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(state);
            return;
        }
        SavedState myState = (SavedState) state;
        super.onRestoreInstanceState(myState.getSuperState());
        setText(myState.text);
    }

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.preference.EditTextPreference.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        String text;

        public SavedState(Parcel source) {
            super(source);
            this.text = source.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeString(this.text);
        }

        public SavedState(Parcelable superState) {
            super(superState);
        }
    }
}
