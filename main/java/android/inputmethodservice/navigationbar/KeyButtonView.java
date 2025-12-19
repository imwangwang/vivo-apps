package android.inputmethodservice.navigationbar;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.navigationbar.KeyButtonRipple;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.FtBuild;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import com.android.internal.R;
import com.vivo.common.utils.VLog;

/* loaded from: classes2.dex */
public class KeyButtonView extends ImageView implements ButtonInterface {
    public static final float QUICKSTEP_TOUCH_SLOP_RATIO = 3.0f;
    private static final String TAG = KeyButtonView.class.getSimpleName();
    private static final Object mLock = new Object();
    private static Handler sHandler;
    private boolean hasLongPress;
    private AudioManager mAudioManager;
    private int mCode;
    private KeyButtonView mCurrentView;
    private float mDarkIntensity;
    private long mDownTime;
    private boolean mGestureAborted;
    private Handler mHandler;
    private boolean mHasMove;
    private boolean mHasOvalBg;
    private boolean mIsSupportQuickSwitchIme;
    private NavigationBarView mNavigationBarView;
    private View.OnClickListener mOnClickListener;
    private View.OnLongClickListener mOnLongClickListener;
    private Runnable mOnLongClickRunnable;
    private final Paint mOvalBgPaint;
    private final boolean mPlaySounds;
    private final KeyButtonRipple mRipple;
    private int mTouchDownX;
    private int mTouchDownY;
    private boolean mTracking;

    public boolean supportQuickSwitchIme() {
        return this.mIsSupportQuickSwitchIme;
    }

    public KeyButtonView(Context context, AttributeSet attrs) {
        boolean z;
        super(context, attrs);
        this.mOvalBgPaint = new Paint(3);
        this.mHasOvalBg = false;
        this.mHasMove = false;
        this.hasLongPress = false;
        this.mIsSupportQuickSwitchIme = false;
        this.mOnLongClickRunnable = new Runnable() { // from class: android.inputmethodservice.navigationbar.KeyButtonView.1
            @Override // java.lang.Runnable
            public void run() {
                KeyButtonView.this.hasLongPress = true;
                if (KeyButtonView.this.mOnLongClickListener != null) {
                    KeyButtonView.this.mOnLongClickListener.onLongClick(KeyButtonView.this.mCurrentView);
                }
            }
        };
        try {
            ApplicationInfo info = context.getPackageManager().getApplicationInfo("com.android.settings", 128);
            if (info != null && info.metaData != null) {
                if (!info.metaData.getBoolean("com.vivo.settings.support.quick_switch_method", false) || FtBuild.isOverSeas() || !FtFeature.isFeatureSupport(FtFeature.FEATURE_QUCIK_SWITCH_IME)) {
                    z = false;
                } else {
                    z = true;
                }
                this.mIsSupportQuickSwitchIme = z;
            }
        } catch (Exception e) {
            VLog.d(TAG, "get settings meta-data error");
        }
        switch (getId()) {
            case R.id.input_method_nav_back /* 16909144 */:
                this.mCode = 4;
                break;
            default:
                this.mCode = 0;
                break;
        }
        this.mPlaySounds = true;
        setClickable(true);
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
        this.mRipple = new KeyButtonRipple(context, this, R.dimen.input_method_nav_key_button_ripple_max_width);
        setBackground(this.mRipple);
        setWillNotDraw(false);
        forceHasOverlappingRendering(false);
        this.mHandler = getInputMethodHandlerInstance();
        this.mCurrentView = this;
    }

    public void setNavigationBarView(NavigationBarView view) {
        this.mNavigationBarView = view;
    }

    @Override // android.view.View
    public boolean isClickable() {
        return this.mCode != 0 || super.isClickable();
    }

    public void setCode(int code) {
        this.mCode = code;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mOnClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.mOnLongClickListener = onLongClickListener;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (this.mCode != 0) {
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, (CharSequence) null));
            if (isLongClickable()) {
                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, (CharSequence) null));
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility != 0) {
            jumpDrawablesToCurrentState();
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityActionInternal(int action, Bundle arguments) {
        if (action == 16 && this.mCode != 0) {
            sendEvent(0, 0, SystemClock.uptimeMillis());
            sendEvent(1, this.mTracking ? 512 : 0);
            this.mTracking = false;
            sendAccessibilityEvent(1);
            playSoundEffect(0);
            return true;
        }
        if (action == 32 && this.mCode != 0) {
            sendEvent(0, 128);
            sendEvent(1, this.mTracking ? 512 : 0);
            this.mTracking = false;
            sendAccessibilityEvent(2);
            return true;
        }
        return super.performAccessibilityActionInternal(action, arguments);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        boolean doIt;
        int action = ev.getAction();
        if (action == 0) {
            this.mGestureAborted = false;
        }
        if (this.mGestureAborted) {
            if (!supportQuickSwitchIme()) {
                setPressed(false);
            }
            return false;
        }
        switch (action) {
            case 0:
                this.mDownTime = SystemClock.uptimeMillis();
                if (supportQuickSwitchIme()) {
                    this.mCurrentView.setAlpha(0.2f);
                    this.mHasMove = false;
                } else {
                    setPressed(true);
                }
                this.mTouchDownX = (int) ev.getRawX();
                this.mTouchDownY = (int) ev.getRawY();
                if (this.mCode != 0) {
                    if (!supportQuickSwitchIme()) {
                        sendEvent(0, 0, this.mDownTime);
                    }
                } else if (supportQuickSwitchIme()) {
                    this.mHandler.removeCallbacks(this.mOnLongClickRunnable);
                    this.mHandler.postDelayed(this.mOnLongClickRunnable, 200L);
                } else {
                    performHapticFeedback(1);
                }
                this.hasLongPress = false;
                playSoundEffect(0);
                return true;
            case 1:
                if (supportQuickSwitchIme()) {
                    this.mCurrentView.setAlpha(1.0f);
                    if (this.mNavigationBarView != null) {
                        this.mNavigationBarView.resetSystemUiFlag();
                        this.mNavigationBarView.sendEventData(ev);
                    }
                    this.mHandler.removeCallbacks(this.mOnLongClickRunnable);
                    doIt = true;
                } else {
                    doIt = isPressed();
                    setPressed(false);
                }
                boolean doHapticFeedback = SystemClock.uptimeMillis() - this.mDownTime > 150;
                if (doHapticFeedback && !supportQuickSwitchIme()) {
                    performHapticFeedback(8);
                }
                VLog.d(TAG, "mCode is " + this.mCode + ", doIt is " + doIt);
                if (this.mCode != 0) {
                    if (doIt) {
                        if (supportQuickSwitchIme() && !this.mHasMove) {
                            hideInputMethodBySelf();
                        } else {
                            sendEvent(1, this.mTracking ? 512 : 0);
                        }
                        this.mTracking = false;
                        sendAccessibilityEvent(1);
                    } else {
                        sendEvent(1, 32);
                    }
                } else if (doIt && this.mOnClickListener != null && ((!this.hasLongPress && !this.mHasMove) || !supportQuickSwitchIme())) {
                    this.mOnClickListener.onClick(this);
                    sendAccessibilityEvent(1);
                }
                return true;
            case 2:
                int x = (int) ev.getRawX();
                int y = (int) ev.getRawY();
                if (supportQuickSwitchIme()) {
                    this.mHasMove = true;
                    if (x != this.mTouchDownX || y != this.mTouchDownY) {
                        this.mHandler.removeCallbacks(this.mOnLongClickRunnable);
                    }
                    if (this.mNavigationBarView != null) {
                        this.mNavigationBarView.sendEventData(ev);
                    }
                }
                float slop = getQuickStepTouchSlopPx(getContext());
                if ((Math.abs(x - this.mTouchDownX) > slop || Math.abs(y - this.mTouchDownY) > slop) && !supportQuickSwitchIme()) {
                    setPressed(false);
                }
                return true;
            case 3:
                if (supportQuickSwitchIme()) {
                    if (this.mNavigationBarView != null) {
                        this.mNavigationBarView.resetSystemUiFlag();
                    }
                    this.mCurrentView.setAlpha(1.0f);
                    this.mHandler.removeCallbacks(this.mOnLongClickRunnable);
                } else {
                    setPressed(false);
                }
                if (this.mCode != 0) {
                    sendEvent(1, 32);
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.widget.ImageView, android.inputmethodservice.navigationbar.ButtonInterface
    /* renamed from: setImageDrawable */
    public void lambda$setImageURIAsync$0(Drawable drawable) {
        super.lambda$setImageURIAsync$0(drawable);
        if (drawable == null) {
            return;
        }
        boolean inNightMode = (this.mContext.getResources().getConfiguration().uiMode & 48) == 32;
        if (!inNightMode && supportQuickSwitchIme()) {
            this.mDarkIntensity = 1.0f;
        }
        KeyButtonDrawable keyButtonDrawable = (KeyButtonDrawable) drawable;
        keyButtonDrawable.setDarkIntensity(this.mDarkIntensity);
        this.mHasOvalBg = keyButtonDrawable.hasOvalBg();
        if (this.mHasOvalBg) {
            this.mOvalBgPaint.setColor(keyButtonDrawable.getDrawableBackgroundColor());
        }
        this.mRipple.setType(keyButtonDrawable.hasOvalBg() ? KeyButtonRipple.Type.OVAL : KeyButtonRipple.Type.ROUNDED_RECT);
    }

    @Override // android.view.View
    public void playSoundEffect(int soundConstant) {
        if (this.mPlaySounds) {
            this.mAudioManager.playSoundEffect(soundConstant);
        }
    }

    private void sendEvent(int action, int flags) {
        sendEvent(action, flags, SystemClock.uptimeMillis());
    }

    private void hideInputMethodBySelf() {
        if (this.mContext instanceof InputMethodService) {
            InputMethodService ims = (InputMethodService) this.mContext;
            ims.requestHideSelf(0);
        }
        String deviceType = FtDeviceInfo.getDeviceType();
        int screenType = 0;
        if ("foldable".equals(deviceType)) {
            if ("local:secondary".equals(this.mContext.getDisplay().getUniqueId())) {
                screenType = 2;
            } else {
                screenType = 1;
            }
        }
        ((InputMethodManager) this.mContext.getSystemService(InputMethodManager.class)).reportImeNavigationClickInfo(2, 1, screenType);
    }

    private void sendEvent(int action, int flags, long when) {
        boolean handled;
        InputConnection ic;
        if (this.mContext instanceof InputMethodService) {
            int repeatCount = (flags & 128) != 0 ? 1 : 0;
            KeyEvent ev = new KeyEvent(this.mDownTime, when, action, this.mCode, repeatCount, 0, -1, 0, flags | 2 | 64, 257);
            int displayId = -1;
            if (getDisplay() != null) {
                displayId = getDisplay().getDisplayId();
            }
            if (displayId != -1) {
                ev.setDisplayId(displayId);
            }
            InputMethodService ims = (InputMethodService) this.mContext;
            switch (action) {
                case 0:
                    boolean handled2 = ims.onKeyDown(ev.getKeyCode(), ev);
                    this.mTracking = handled2 && ev.getRepeatCount() == 0 && (ev.getFlags() & 1073741824) != 0;
                    handled = handled2;
                    break;
                case 1:
                    handled = ims.onKeyUp(ev.getKeyCode(), ev);
                    break;
                default:
                    handled = false;
                    break;
            }
            if (!handled && (ic = ims.getCurrentInputConnection()) != null) {
                ic.sendKeyEvent(ev);
            }
        }
    }

    @Override // android.inputmethodservice.navigationbar.ButtonInterface
    public void setDarkIntensity(float darkIntensity) {
        this.mDarkIntensity = darkIntensity;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ((KeyButtonDrawable) drawable).setDarkIntensity(darkIntensity);
            lambda$onDrawScrollBars$5();
        }
        this.mRipple.setDarkIntensity(darkIntensity);
    }

    @Override // android.inputmethodservice.navigationbar.ButtonInterface
    public void setDelayTouchFeedback(boolean shouldDelay) {
        this.mRipple.setDelayTouchFeedback(shouldDelay);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mHasOvalBg) {
            int d = Math.min(getWidth(), getHeight());
            canvas.drawOval(0.0f, 0.0f, d, d, this.mOvalBgPaint);
        }
        super.draw(canvas);
    }

    private static float getQuickStepTouchSlopPx(Context context) {
        return ViewConfiguration.get(context).getScaledTouchSlop() * 3.0f;
    }

    Handler getInputMethodHandlerInstance() {
        if (sHandler == null) {
            synchronized (mLock) {
                if (sHandler == null) {
                    HandlerThread thread = new HandlerThread("KeyButtonView");
                    thread.start();
                    sHandler = new Handler(thread.getLooper()) { // from class: android.inputmethodservice.navigationbar.KeyButtonView.2
                    };
                }
            }
        }
        return sHandler;
    }
}
