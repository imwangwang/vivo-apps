package android.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.provider.Settings;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.ArrowKeyMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.SpanUtils;
import android.util.AttributeSet;
import android.util.FtDeviceInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.android.internal.R;
import vivo.util.VivoThemeUtil;

/* loaded from: classes4.dex */
public class EditText extends TextView {
    private static final int ID_BOLD = 16908379;
    private static final int ID_ITALIC = 16908380;
    private static final int ID_UNDERLINE = 16908381;
    public static final long LINE_HEIGHT_FOR_LOCALE = 303326708;
    private static String mPackageName;
    private PointerIcon mDefaultIcon;
    private ValueAnimator mEnterAnimator;
    private ValueAnimator mExitAnimator;
    private Drawable[] mFrames;
    private boolean mStyleShortcutsEnabled;
    private boolean skipOnce;
    private static boolean hasInitCondition = false;
    private static boolean isVigourTheme = false;
    private static boolean isSystemApp = false;
    private static boolean isPad = false;

    public EditText(Context context) {
        this(context, null);
    }

    public EditText(Context context, AttributeSet attrs) {
        this(context, attrs, 16842862);
    }

    public EditText(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public EditText(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        int n;
        int i;
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mStyleShortcutsEnabled = false;
        this.skipOnce = false;
        Resources.Theme theme = context.getTheme();
        TypedArray tvArray = theme.obtainStyledAttributes(attrs, R.styleable.EditText, defStyleAttr, defStyleRes);
        try {
            n = tvArray.getIndexCount();
        } finally {
        }
        for (i = 0; i < n; i++) {
            int attr = tvArray.getIndex(i);
            switch (attr) {
                case 0:
                    this.mStyleShortcutsEnabled = tvArray.getBoolean(attr, false);
                    continue;
                default:
                    continue;
            }
        }
        tvArray.recycle();
        tvArray = theme.obtainStyledAttributes(attrs, R.styleable.TextView, defStyleAttr, defStyleRes);
        try {
            boolean hasUseLocalePreferredLineHeightForMinimumInt = tvArray.hasValue(102);
            boolean useLocalePreferredLineHeightForMinimumInt = hasUseLocalePreferredLineHeightForMinimumInt ? tvArray.getBoolean(102, false) : false;
            setLocalePreferredLineHeightForMinimumUsed(hasUseLocalePreferredLineHeightForMinimumInt ? useLocalePreferredLineHeightForMinimumInt : CompatChanges.isChangeEnabled(LINE_HEIGHT_FOR_LOCALE));
            if (!hasInitCondition) {
                hasInitCondition = true;
                isPad = "tablet".equals(FtDeviceInfo.getDeviceType());
                isVigourTheme = VivoThemeUtil.isVigourTheme(context);
                isSystemApp = isSystemApp(context);
            }
        } finally {
        }
    }

    @Override // android.widget.TextView
    public boolean getFreezesText() {
        return true;
    }

    @Override // android.widget.TextView
    protected boolean getDefaultEditable() {
        return true;
    }

    @Override // android.widget.TextView
    protected MovementMethod getDefaultMovementMethod() {
        return ArrowKeyMovementMethod.getInstance();
    }

    @Override // android.widget.TextView
    public Editable getText() {
        CharSequence text = super.getText();
        if (text == null) {
            return null;
        }
        if (text instanceof Editable) {
            return (Editable) text;
        }
        super.setText(text, TextView.BufferType.EDITABLE);
        return (Editable) super.getText();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, TextView.BufferType.EDITABLE);
    }

    public void setSelection(int start, int stop) {
        Selection.setSelection(getText(), start, stop);
    }

    public void setSelection(int index) {
        Selection.setSelection(getText(), index);
    }

    public void selectAll() {
        Selection.selectAll(getText());
    }

    public void extendSelection(int index) {
        Selection.extendSelection(getText(), index);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt ellipsis) {
        if (ellipsis == TextUtils.TruncateAt.MARQUEE) {
            throw new IllegalArgumentException("EditText cannot use the ellipsize mode TextUtils.TruncateAt.MARQUEE");
        }
        super.setEllipsize(ellipsis);
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return EditText.class.getName();
    }

    @Override // android.widget.TextView
    protected boolean supportsAutoSizeText() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyShortcut(int keyCode, KeyEvent event) {
        if (event.hasModifiers(4096)) {
            switch (keyCode) {
                case 30:
                    if (this.mStyleShortcutsEnabled && hasSelection()) {
                        return onTextContextMenuItem(16908379);
                    }
                    break;
                case 37:
                    if (this.mStyleShortcutsEnabled && hasSelection()) {
                        return onTextContextMenuItem(16908380);
                    }
                    break;
                case 49:
                    if (this.mStyleShortcutsEnabled && hasSelection()) {
                        return onTextContextMenuItem(16908381);
                    }
                    break;
            }
        }
        return super.onKeyShortcut(keyCode, event);
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int id) {
        if (id == 16908379 || id == 16908380 || id == 16908381) {
            return performStylingAction(id);
        }
        return super.onTextContextMenuItem(id);
    }

    private boolean performStylingAction(int actionId) {
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        int min = Math.min(selectionStart, selectionEnd);
        int max = Math.max(selectionStart, selectionEnd);
        Spannable spannable = getText();
        if (actionId == 16908379) {
            return SpanUtils.toggleBold(spannable, min, max);
        }
        if (actionId == 16908380) {
            return SpanUtils.toggleItalic(spannable, min, max);
        }
        if (actionId != 16908381) {
            return false;
        }
        return SpanUtils.toggleUnderline(spannable, min, max);
    }

    public void setStyleShortcutsEnabled(boolean enabled) {
        this.mStyleShortcutsEnabled = enabled;
    }

    public boolean isStyleShortcutEnabled() {
        return this.mStyleShortcutsEnabled;
    }

    @Override // android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent event, int pointerIndex) {
        if (conditionMatch()) {
            if (this.mDefaultIcon == null) {
                this.mDefaultIcon = getPointerIconFromVector(getContext().getDrawable(50465325));
            }
            return this.mDefaultIcon;
        }
        return super.onResolvePointerIcon(event, pointerIndex);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent event) {
        if (enableCursorEffect()) {
            int action = event.getAction();
            if ((event.getSource() & 2) != 0) {
                switch (action) {
                    case 9:
                        int cursorId = getCursorEffectId();
                        if (conditionMatch() && (cursorId == 1 || cursorId == 2)) {
                            if (this.skipOnce) {
                                this.skipOnce = false;
                                break;
                            } else {
                                resolveEnterPointerIcon();
                                break;
                            }
                        }
                        break;
                    case 10:
                        int cursorId2 = getCursorEffectId();
                        if (conditionMatch() && (cursorId2 == 1 || cursorId2 == 2)) {
                            if ((event.getFlags() & 4) != 0) {
                                resolveExitPointerIcon();
                                break;
                            } else {
                                this.skipOnce = true;
                                break;
                            }
                        }
                        break;
                }
            }
        }
        return super.onHoverEvent(event);
    }

    private void resolveEnterPointerIcon() {
        if (!(getRootView() instanceof ViewGroup)) {
            return;
        }
        if (this.mEnterAnimator == null) {
            this.mEnterAnimator = new ValueAnimator();
            this.mEnterAnimator.setDuration(250L);
            this.mEnterAnimator.setInterpolator(new PathInterpolator(0.25f, 0.47f, 0.3f, 1.0f));
            this.mEnterAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.EditText.1
                AnonymousClass1() {
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    int number = ((Integer) animation.getAnimatedValue("pointerFrame")).intValue();
                    if (EditText.this.getRootView() != null) {
                        EditText.this.getRootView().setPointerIcon(EditText.this.getPointerIconFromVector(EditText.this.mFrames[number]));
                    }
                }
            });
            this.mEnterAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.widget.EditText.2
                AnonymousClass2() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    if (EditText.this.getRootView() instanceof ViewGroup) {
                        ((ViewGroup) EditText.this.getRootView()).interceptPointerIcon(true);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    View root = EditText.this.getRootView();
                    if (root instanceof ViewGroup) {
                        ((ViewGroup) root).interceptPointerIcon(false);
                    }
                    if (root != null) {
                        root.setPointerIcon(PointerIcon.getSystemIcon(EditText.this.getContext(), 1000));
                    }
                }
            });
        }
        setCurrentFrames();
        int start = 0;
        if (this.mExitAnimator != null && this.mExitAnimator.isRunning()) {
            start = ((Integer) this.mExitAnimator.getAnimatedValue("pointerFrame")).intValue();
            this.mExitAnimator.cancel();
        }
        this.mEnterAnimator.setValues(PropertyValuesHolder.ofInt("pointerFrame", start, this.mFrames.length - 1));
        this.mEnterAnimator.start();
    }

    /* renamed from: android.widget.EditText$1 */
    class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            int number = ((Integer) animation.getAnimatedValue("pointerFrame")).intValue();
            if (EditText.this.getRootView() != null) {
                EditText.this.getRootView().setPointerIcon(EditText.this.getPointerIconFromVector(EditText.this.mFrames[number]));
            }
        }
    }

    /* renamed from: android.widget.EditText$2 */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (EditText.this.getRootView() instanceof ViewGroup) {
                ((ViewGroup) EditText.this.getRootView()).interceptPointerIcon(true);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            View root = EditText.this.getRootView();
            if (root instanceof ViewGroup) {
                ((ViewGroup) root).interceptPointerIcon(false);
            }
            if (root != null) {
                root.setPointerIcon(PointerIcon.getSystemIcon(EditText.this.getContext(), 1000));
            }
        }
    }

    private void resolveExitPointerIcon() {
        if (!(getRootView() instanceof ViewGroup)) {
            return;
        }
        if (this.mExitAnimator == null) {
            this.mExitAnimator = new ValueAnimator();
            this.mExitAnimator.setDuration(200L);
            this.mExitAnimator.setInterpolator(new PathInterpolator(0.25f, 0.47f, 0.3f, 1.0f));
            this.mExitAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.EditText.3
                AnonymousClass3() {
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    int number = ((Integer) animation.getAnimatedValue("pointerFrame")).intValue();
                    if (EditText.this.getRootView() != null) {
                        EditText.this.getRootView().setPointerIcon(EditText.this.getPointerIconFromVector(EditText.this.mFrames[number]));
                    }
                }
            });
            this.mExitAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.widget.EditText.4
                AnonymousClass4() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    if (EditText.this.getRootView() instanceof ViewGroup) {
                        ((ViewGroup) EditText.this.getRootView()).interceptPointerIcon(true);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    View root = EditText.this.getRootView();
                    if (root instanceof ViewGroup) {
                        ((ViewGroup) root).interceptPointerIcon(false);
                    }
                    if (root != null) {
                        root.setPointerIcon(PointerIcon.getSystemIcon(EditText.this.getContext(), 1000));
                    }
                }
            });
        }
        setCurrentFrames();
        int start = this.mFrames.length - 1;
        if (this.mEnterAnimator != null && this.mEnterAnimator.isRunning()) {
            start = ((Integer) this.mEnterAnimator.getAnimatedValue("pointerFrame")).intValue();
            this.mEnterAnimator.cancel();
        }
        this.mExitAnimator.setValues(PropertyValuesHolder.ofInt("pointerFrame", start, 0));
        this.mExitAnimator.start();
    }

    /* renamed from: android.widget.EditText$3 */
    class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass3() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            int number = ((Integer) animation.getAnimatedValue("pointerFrame")).intValue();
            if (EditText.this.getRootView() != null) {
                EditText.this.getRootView().setPointerIcon(EditText.this.getPointerIconFromVector(EditText.this.mFrames[number]));
            }
        }
    }

    /* renamed from: android.widget.EditText$4 */
    class AnonymousClass4 extends AnimatorListenerAdapter {
        AnonymousClass4() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (EditText.this.getRootView() instanceof ViewGroup) {
                ((ViewGroup) EditText.this.getRootView()).interceptPointerIcon(true);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            View root = EditText.this.getRootView();
            if (root instanceof ViewGroup) {
                ((ViewGroup) root).interceptPointerIcon(false);
            }
            if (root != null) {
                root.setPointerIcon(PointerIcon.getSystemIcon(EditText.this.getContext(), 1000));
            }
        }
    }

    private void setCurrentFrames() {
        AnimationDrawable animationDrawable = (AnimationDrawable) getContext().getDrawable(getPointerResourcesId());
        int numberFrames = animationDrawable.getNumberOfFrames();
        Drawable[] frames = new Drawable[numberFrames];
        for (int i = 0; i < numberFrames; i++) {
            frames[i] = animationDrawable.getFrame(i);
        }
        this.mFrames = frames;
        this.mDefaultIcon = getPointerIconFromVector(this.mFrames[numberFrames - 1]);
    }

    private int getPointerResourcesId() {
        boolean useDark = isNightMode() && "com.vivo.browser".equals(mPackageName);
        switch (getCursorEffectId()) {
            case 1:
                if (useDark) {
                }
                break;
            case 2:
                if (useDark) {
                }
                break;
        }
        return 50464770;
    }

    public PointerIcon getPointerIconFromVector(Drawable drawable) {
        if (!(drawable instanceof VectorDrawable)) {
            return null;
        }
        VectorDrawable vectorDrawable = (VectorDrawable) drawable;
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            vectorDrawable.draw(canvas);
        } catch (Exception e) {
        }
        if (bitmap != null) {
            return PointerIcon.create(bitmap, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        }
        return null;
    }

    private int getCursorEffectId() {
        int cursorId;
        try {
            cursorId = Settings.Secure.getInt(getContext().getContentResolver(), "cursor_effect");
        } catch (Settings.SettingNotFoundException e) {
            cursorId = 1;
        }
        if (cursorId == 3 || cursorId == 4) {
            this.mDefaultIcon = getPointerIconFromVector(getContext().getDrawable(50465325));
        }
        return cursorId;
    }

    private boolean enableCursorEffect() {
        try {
            return Settings.Secure.getInt(getContext().getContentResolver(), "cursor_adsorption_effect") == 1;
        } catch (Settings.SettingNotFoundException e) {
            return true;
        }
    }

    private boolean conditionMatch() {
        return isPad && (isVigourTheme || isSystemApp);
    }

    private boolean isNightMode() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    private boolean isSystemApp(Context context) {
        try {
            mPackageName = context.getPackageName();
            PackageInfo info = context.getPackageManager().getPackageInfo(mPackageName, 0);
            boolean isSystemPackageName = mPackageName.contains("com.android.") || mPackageName.contains("com.bbk.") || mPackageName.contains("com.vivo.") || mPackageName.contains("com.iqoo.") || mPackageName.contains("com.mediatek.") || mPackageName.contains("com.qualcomm.") || mPackageName.equals("android") || mPackageName.contains("com.quicinc.") || mPackageName.contains("com.baidu.input_bbk.");
            if ((info.applicationInfo.flags & 1) == 0) {
                if ((info.applicationInfo.flags & 128) == 0) {
                    return false;
                }
            }
            return isSystemPackageName;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
