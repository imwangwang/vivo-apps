package android.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.TtmlUtils;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.BbkMoveBoolButton;
import android.widget.LinearLayout;
import com.android.internal.R;
import com.vivo.common.utils.VLog;

/* loaded from: classes3.dex */
public class VivoCheckBoxPreference extends CheckBoxPreference {
    private static final int TYPE_LOADING_DURING_SWITCH = 1;
    private static final int TYPE_LOADING_POST_SWITCH = 0;
    private boolean isFollowSystemColor;
    private Object lastAccessibilityFocusedHostTag;
    private LinearLayout mCheckBoxParent;
    private View mCheckBoxView;
    private boolean mIsLoading;
    private boolean mIsWaitingForLoadingEnd;
    private boolean mIsWaitingForLoadingStart;
    private int mLoadingType;
    private boolean mSendClickAccessibilityEventForVivo;
    private boolean mTextAreaClickable;
    private View mTitlePanel;
    private View mTitleParent;
    private LinearLayout mVigourPrefeLayout;
    private ColorStateList os11_bg_begin;
    private ColorStateList os11_bg_end;
    private ColorStateList os11_ring_begin;
    private ColorStateList os11_ring_end;
    private ColorStateList os11_thumb_begin;
    private ColorStateList os11_thumb_end;
    private Drawable thumbDrawable;

    public View getmCheckBoxView() {
        return this.mCheckBoxView;
    }

    public void enableFollowSystemColor(boolean enable) {
        if (this.mCheckBoxView != null && (this.mCheckBoxView instanceof BbkMoveBoolButton)) {
            ((BbkMoveBoolButton) this.mCheckBoxView).enableFollowSystemColor(enable);
        } else {
            this.isFollowSystemColor = enable;
        }
    }

    public void setSwitchColors(ColorStateList bg_beginColor, ColorStateList bg_endColor, ColorStateList ring_beginColor, ColorStateList ring_endColor, ColorStateList thumb_beginColor, ColorStateList thumb_endColor) {
        if (this.mCheckBoxView != null && (this.mCheckBoxView instanceof BbkMoveBoolButton)) {
            ((BbkMoveBoolButton) this.mCheckBoxView).setSwitchColors(bg_beginColor, bg_endColor, ring_beginColor, ring_endColor, thumb_beginColor, thumb_endColor);
            return;
        }
        this.os11_bg_begin = bg_beginColor;
        this.os11_bg_end = bg_endColor;
        this.os11_ring_begin = ring_beginColor;
        this.os11_ring_end = ring_endColor;
        this.os11_thumb_begin = thumb_beginColor;
        this.os11_thumb_end = thumb_endColor;
    }

    public VivoCheckBoxPreference(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTextAreaClickable = false;
        this.mIsWaitingForLoadingStart = false;
        this.mIsWaitingForLoadingEnd = false;
        this.mIsLoading = false;
        this.mCheckBoxParent = null;
        this.isFollowSystemColor = true;
        this.mVigourPrefeLayout = null;
        this.mLoadingType = 0;
        initLayout(context, attrs);
    }

    public VivoCheckBoxPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTextAreaClickable = false;
        this.mIsWaitingForLoadingStart = false;
        this.mIsWaitingForLoadingEnd = false;
        this.mIsLoading = false;
        this.mCheckBoxParent = null;
        this.isFollowSystemColor = true;
        this.mVigourPrefeLayout = null;
        this.mLoadingType = 0;
        initLayout(context, attrs);
    }

    public VivoCheckBoxPreference(Context context) {
        this(context, null);
    }

    private void initLayout(Context context, AttributeSet attrs) {
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.Preference);
        int layout = a.getResourceId(3, 50528439);
        if (layout == 50528439) {
            layout = 50528444;
        }
        int widgetLayout = a.getResourceId(9, 50528447);
        a.recycle();
        setLayoutResource(layout);
        setWidgetLayoutResource(widgetLayout);
    }

    public void startLoading() {
        if (this.mCheckBoxView == null) {
            this.mIsWaitingForLoadingStart = true;
            this.mIsLoading = true;
            return;
        }
        this.mIsWaitingForLoadingStart = false;
        if (this.mCheckBoxView instanceof BbkMoveBoolButton) {
            ((BbkMoveBoolButton) this.mCheckBoxView).startLoading();
            this.mIsLoading = true;
        }
    }

    public void endLoading() {
        if (this.mCheckBoxView == null) {
            this.mIsWaitingForLoadingEnd = true;
            this.mIsLoading = false;
            return;
        }
        this.mIsWaitingForLoadingEnd = false;
        if (this.mCheckBoxView instanceof BbkMoveBoolButton) {
            ((BbkMoveBoolButton) this.mCheckBoxView).endLoading();
            this.mIsLoading = false;
        }
    }

    public boolean isLoading() {
        if (this.mCheckBoxView == null) {
            return this.mIsWaitingForLoadingStart || this.mIsLoading;
        }
        if (this.mCheckBoxView instanceof BbkMoveBoolButton) {
            return this.mIsLoading || ((BbkMoveBoolButton) this.mCheckBoxView).isLoading();
        }
        return false;
    }

    @Override // android.preference.Preference
    protected void onPrepareForRemoval() {
        super.onPrepareForRemoval();
    }

    @Override // android.preference.CheckBoxPreference, android.preference.Preference
    protected void onBindView(View view) throws Resources.NotFoundException {
        super.onBindView(view);
        this.mVigourPrefeLayout = (LinearLayout) view.findViewById(51184092);
        this.mCheckBoxView = view.findViewById(16908289);
        this.mCheckBoxParent = (LinearLayout) view.findViewById(51183873);
        if (this.mVigourPrefeLayout != null) {
            this.mVigourPrefeLayout.setTag(51184092);
            this.mVigourPrefeLayout.setImportantForAccessibility(1);
            this.mVigourPrefeLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: android.preference.VivoCheckBoxPreference.1
                @Override // android.view.View.AccessibilityDelegate
                public boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    boolean sent = true;
                    if (event.getAction() == 0 && event.getEventType() == 32768 && VivoCheckBoxPreference.isRequestFocusByLayout()) {
                        View newAccessibilityFocusedHost = host.findViewWithTag(VivoCheckBoxPreference.this.lastAccessibilityFocusedHostTag);
                        if (newAccessibilityFocusedHost != null) {
                            newAccessibilityFocusedHost.performAccessibilityAction(64, null);
                            sent = false;
                        }
                    } else {
                        sent = super.dispatchPopulateAccessibilityEvent(host, event);
                    }
                    if (event.getAction() == 0 && (event.getEventType() == 32768 || event.getEventType() == 0)) {
                        View accessibilityFocusedHost = VivoCheckBoxPreference.findAccessibilityFocusHost(host);
                        VivoCheckBoxPreference.this.lastAccessibilityFocusedHostTag = accessibilityFocusedHost != null ? accessibilityFocusedHost.getTag() : null;
                    }
                    return sent;
                }
            });
        }
        if (this.mCheckBoxView != null && (this.mCheckBoxView instanceof BbkMoveBoolButton)) {
            ((BbkMoveBoolButton) this.mCheckBoxView).setLoadingStatu(this.mIsLoading);
            ((BbkMoveBoolButton) this.mCheckBoxView).setLoadingType(this.mLoadingType);
            this.mCheckBoxView.setTag(16908289);
            ((BbkMoveBoolButton) this.mCheckBoxView).setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: android.preference.VivoCheckBoxPreference.2
                @Override // android.view.View.AccessibilityDelegate
                public boolean performAccessibilityAction(View host, int action, Bundle args) {
                    switch (action) {
                        case 16:
                            ((BbkMoveBoolButton) VivoCheckBoxPreference.this.mCheckBoxView).performClick();
                            return true;
                        default:
                            return super.performAccessibilityAction(host, action, args);
                    }
                }
            });
        }
        if (this.mCheckBoxView instanceof BbkMoveBoolButton) {
            ((BbkMoveBoolButton) this.mCheckBoxView).setOnBBKCheckedChangeListener(new BbkMoveBoolButton.OnCheckedChangeListener() { // from class: android.preference.VivoCheckBoxPreference.3
                @Override // android.widget.BbkMoveBoolButton.OnCheckedChangeListener
                public void onCheckedChanged(BbkMoveBoolButton buttonView, boolean isChecked) {
                    if (isChecked == VivoCheckBoxPreference.this.isChecked()) {
                        return;
                    }
                    boolean newValue = !VivoCheckBoxPreference.this.isChecked();
                    VivoCheckBoxPreference.this.mSendClickAccessibilityEventForVivo = true;
                    if (VivoCheckBoxPreference.this.callChangeListener(Boolean.valueOf(newValue))) {
                        VivoCheckBoxPreference.this.setChecked(newValue);
                    } else if (buttonView != null) {
                        buttonView.setChecked(newValue ? false : true);
                    }
                    if (VivoCheckBoxPreference.this.getPreferenceManager().getOnPreferenceTreeClickListener() != null && !VivoCheckBoxPreference.this.mTextAreaClickable) {
                        VivoCheckBoxPreference.this.getPreferenceManager().getOnPreferenceTreeClickListener().onPreferenceTreeClick(VivoCheckBoxPreference.this.getPreferenceManager().getPreferenceScreen(), VivoCheckBoxPreference.this);
                    }
                    VivoCheckBoxPreference.this.onClick();
                    VivoCheckBoxPreference.this.preClick();
                }
            });
            if (this.mTextAreaClickable) {
                this.mCheckBoxView.setFocusable(false);
                this.mCheckBoxView.setClickable(false);
            }
        }
        if (this.mIsWaitingForLoadingStart) {
            this.mIsWaitingForLoadingStart = false;
            startLoading();
        }
        if (this.mIsWaitingForLoadingEnd) {
            this.mIsWaitingForLoadingEnd = false;
            endLoading();
        }
        if (this.mCheckBoxView != null && (this.mCheckBoxView instanceof BbkMoveBoolButton)) {
            ((BbkMoveBoolButton) this.mCheckBoxView).enableFollowSystemColor(this.isFollowSystemColor);
            ((BbkMoveBoolButton) this.mCheckBoxView).setSwitchColors(this.os11_bg_begin, this.os11_bg_end, this.os11_ring_begin, this.os11_ring_end, this.os11_thumb_begin, this.os11_thumb_end);
        }
    }

    public static View findAccessibilityFocusHost(View view) {
        try {
            ViewRootImpl viewRoot = view.getViewRootImpl();
            View focusView = viewRoot.getAccessibilityFocusedHost();
            return focusView;
        } catch (Exception e) {
            VLog.e("vivoPreference", "findAccessibilityFocusHost Exception", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isRequestFocusByLayout() {
        StackTraceElement[] s = new Exception().getStackTrace();
        for (StackTraceElement e : s) {
            if (TtmlUtils.TAG_LAYOUT.equals(e.getMethodName())) {
                VLog.e("vivoPreference", "onRequestSendAccessibilityEvent " + e.getClassName() + " | " + e.getMethodName());
                return true;
            }
        }
        return false;
    }

    void sendAccessibilityEvent(View view) {
        AccessibilityManager accessibilityManager = AccessibilityManager.getInstance(getContext());
        if (this.mSendClickAccessibilityEventForVivo && accessibilityManager.isEnabled()) {
            AccessibilityEvent event = AccessibilityEvent.obtain();
            event.setEventType(1);
            view.onInitializeAccessibilityEvent(event);
            view.dispatchPopulateAccessibilityEvent(event);
            accessibilityManager.sendAccessibilityEvent(event);
        }
        this.mSendClickAccessibilityEventForVivo = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void preClick() {
        if (super.getOnPreferenceClickListener() != null) {
            super.getOnPreferenceClickListener().onPreferenceClick(this);
        }
    }

    @Override // android.preference.TwoStatePreference, android.preference.Preference
    protected void onClick() {
        if (this.mCheckBoxView instanceof BbkMoveBoolButton) {
            return;
        }
        this.mSendClickAccessibilityEventForVivo = true;
        super.onClick();
    }

    public void setTextAreaClickable(boolean clickable) {
        this.mTextAreaClickable = clickable;
    }

    public void setLoadingType(int type) {
        this.mLoadingType = type;
    }

    private void setContentDescriptionIfNeed(boolean checked) throws Resources.NotFoundException {
        String description;
        AccessibilityManager.getInstance(getContext());
        if (this.mCheckBoxView != null && (this.mCheckBoxView instanceof BbkMoveBoolButton)) {
            Resources res = this.mCheckBoxView.getResources();
            if (checked) {
                description = res.getString(R.string.capital_on);
            } else {
                description = res.getString(R.string.capital_off);
            }
            if (this.mCheckBoxParent != null && description != null) {
                this.mCheckBoxParent.setContentDescription(description);
            }
        }
    }
}
