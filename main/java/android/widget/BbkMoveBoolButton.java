package android.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import com.vivo.internal.R;
import java.lang.reflect.Method;
import vivo.app.VivoFrameworkFactory;
import vivo.app.themeicon.AbsThemeIconManager;

/* loaded from: classes4.dex */
public class BbkMoveBoolButton extends ImageView implements Checkable {
    private static final int LOADING_PROGRESS = 3;
    private static final int TOUCH_MODE_DOWN = 1;
    private static final int TOUCH_MODE_DRAGGING = 2;
    private static final int TOUCH_MODE_IDLE = 0;
    private static final int TYPE_LOADING_DURING_SWITCH = 1;
    private static final int TYPE_LOADING_POST_SWITCH = 0;
    private static boolean isSupportAmplitudeMotor;
    private static boolean mFollowWholeTheme;
    private String TAG;
    private int anim_Duration;
    private int bg_beginColor;
    private ColorStateList bg_beginColor_List;
    private int bg_endColor;
    private ColorStateList bg_endColor_List;
    private float bg_off_height_os2;
    private float bg_off_line_width;
    private int bg_on_height;
    private float bg_radio;
    private int bg_width;
    private int cur_ring_color;
    private float cur_ring_r;
    private int cur_thumb_color;
    private float density;
    private float drag_ratio;
    private float end_midpointX;
    private PathInterpolator interpolator;
    private boolean isDarkStyle;
    private boolean isFollowSystemColor;
    private boolean isRtl;
    private boolean isRunAnimation;
    private boolean mChecked;
    private boolean mCheckedCallBack;
    private Context mContext;
    private boolean mIsLoading;
    private boolean mIsStartLoading;
    private boolean mIsStopLoading;
    private boolean mLastStat;
    private Drawable mLoadingToOffDrawable;
    private Drawable mLoadingToOnDrawable;
    private int mLoadingType;
    private Drawable mOffToLoadingDrawable;
    private OnCheckedChangeListener mOnBBKCheckedChangeListener;
    private Drawable mOnToLoadingDrawable;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private int mPrimaryColor;
    private int mSecondaryColor;
    private int mStartLoadingAlpha;
    private int mStopLoadingAlpha;
    private CharSequence mTextOff;
    private CharSequence mTextOn;
    private AbsThemeIconManager mThemeIconManager;
    private int mTouchMode;
    private int mTouchSlop;
    private float mTouchX;
    private Vibrator mVibrator;
    private Handler mhandler;
    private boolean needCallback;
    private OvershootInterpolator overshootInterpolator;
    Paint paint;
    private float ratio;
    private Animator.AnimatorListener ratio_off_on_listener;
    private Animator.AnimatorListener ratio_on_off_listener;
    private int ring_beginColor;
    private ColorStateList ring_beginColor_List;
    private int ring_endColor;
    private ColorStateList ring_endColor_List;
    private float ring_line_width;
    private float ring_off_r;
    private float ring_on_r;
    private float startdragmode_x;
    private int thumb_beginColor;
    private ColorStateList thumb_beginColor_List;
    private int thumb_endColor;
    private ColorStateList thumb_endColor_List;
    private ValueAnimator thumb_ratio_off_on_anim;
    private ValueAnimator thumb_ratio_on_off_anim;
    private ValueAnimator.AnimatorUpdateListener updatelistener;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(BbkMoveBoolButton bbkMoveBoolButton, boolean z);
    }

    static {
        isSupportAmplitudeMotor = SystemProperties.getInt("persist.vivo.support.lra", 0) == 1;
        mFollowWholeTheme = true;
    }

    public BbkMoveBoolButton(Context context) {
        this(context, null);
    }

    public BbkMoveBoolButton(Context context, AttributeSet attrs) {
        this(context, attrs, 50397310);
    }

    public BbkMoveBoolButton(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public void setCheckedCallBack(boolean isCheckedCallBack) {
        this.mCheckedCallBack = isCheckedCallBack;
    }

    public BbkMoveBoolButton(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.TAG = "VivoMoveBoolButton";
        this.mIsLoading = false;
        this.mStartLoadingAlpha = 0;
        this.mStopLoadingAlpha = 0;
        this.mIsStartLoading = false;
        this.mIsStopLoading = false;
        this.mChecked = true;
        this.mLoadingType = 0;
        this.mLoadingToOffDrawable = null;
        this.mLoadingToOnDrawable = null;
        this.mOnToLoadingDrawable = null;
        this.mOffToLoadingDrawable = null;
        this.mCheckedCallBack = false;
        this.interpolator = new PathInterpolator(0.2f, 0.4f, 0.2f, 1.0f);
        this.overshootInterpolator = new OvershootInterpolator(1.8f);
        this.anim_Duration = 250;
        this.paint = new Paint(3);
        this.mThemeIconManager = null;
        this.isFollowSystemColor = true;
        this.ratio_off_on_listener = new Animator.AnimatorListener() { // from class: android.widget.BbkMoveBoolButton.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = false;
                BbkMoveBoolButton.this.thumb_ratio_off_on_anim.setInterpolator(BbkMoveBoolButton.this.interpolator);
                if (BbkMoveBoolButton.this.needCallback) {
                    BbkMoveBoolButton.this.endOfAnimation();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        };
        this.ratio_on_off_listener = new Animator.AnimatorListener() { // from class: android.widget.BbkMoveBoolButton.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = false;
                BbkMoveBoolButton.this.thumb_ratio_on_off_anim.setInterpolator(BbkMoveBoolButton.this.interpolator);
                if (BbkMoveBoolButton.this.needCallback) {
                    BbkMoveBoolButton.this.endOfAnimation();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                BbkMoveBoolButton.this.isRunAnimation = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        };
        this.updatelistener = new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.BbkMoveBoolButton.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                BbkMoveBoolButton.this.ratio = ((Float) animation.getAnimatedValue()).floatValue();
                BbkMoveBoolButton.this.computerParametersForOS2_0();
            }
        };
        this.mhandler = new Handler() { // from class: android.widget.BbkMoveBoolButton.4
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 3:
                        if (!BbkMoveBoolButton.this.mIsLoading) {
                            BbkMoveBoolButton.this.mhandler.removeMessages(3);
                            break;
                        } else if (BbkMoveBoolButton.this.mIsStopLoading) {
                            BbkMoveBoolButton.this.mIsLoading = false;
                            BbkMoveBoolButton.this.mIsStartLoading = false;
                            BbkMoveBoolButton.this.mIsStopLoading = false;
                            break;
                        } else if (BbkMoveBoolButton.this.mIsStartLoading) {
                            BbkMoveBoolButton.this.mIsStartLoading = false;
                            BbkMoveBoolButton.this.mIsStopLoading = false;
                            break;
                        }
                        break;
                }
            }
        };
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.MoveBoolButton, defStyleAttr, 51314991);
        this.mPaddingTop = a.getDimensionPixelSize(17, 10);
        this.mPaddingBottom = a.getDimensionPixelSize(16, 10);
        this.isDarkStyle = isDarkStyle(context);
        a.recycle();
        setNightMode(0);
        this.mContext = context;
        init(context);
        this.mVibrator = (Vibrator) getContext().getSystemService(Vibrator.class);
        this.mLastStat = isChecked();
        this.mTextOn = context.getResources().getText(com.android.internal.R.string.capital_on);
        this.mTextOff = context.getResources().getText(com.android.internal.R.string.capital_off);
    }

    private void init(Context context) {
        ViewConfiguration config = ViewConfiguration.get(context);
        this.mTouchSlop = (int) (config.getScaledTouchSlop() * 1.5f);
        this.density = getContext().getResources().getDisplayMetrics().density;
        initThemeIconManager();
        int i = (int) (this.density * 4.0f);
        this.mPaddingRight = i;
        this.mPaddingLeft = i;
        int i2 = (int) (this.density * 6.0f);
        this.mPaddingBottom = i2;
        this.mPaddingTop = i2;
        setPadding(this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom);
        this.bg_off_line_width = this.density * 2.5f;
        this.ring_line_width = this.density * 3.0f;
        this.bg_off_height_os2 = this.density * 17.5f;
        this.ring_off_r = this.density * 8.5f;
        this.ring_on_r = this.density * 10.0f;
        initOS11Style();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = (int) (this.density * 40.0f);
        int height = (int) (this.density * 24.0f);
        setMeasuredDimension(this.mPaddingLeft + width + this.mPaddingRight, this.mPaddingTop + height + this.mPaddingBottom);
        this.ratio = this.mChecked ? 1.0f : 0.0f;
        computerParametersForOS2_0();
        this.isRtl = getLayoutDirection() == 1;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setNightMode(0);
        if (this.mIsStopLoading || !this.mIsLoading || this.mLoadingType == 0) {
            if (this.isRtl) {
                canvas.translate(getWidth(), 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            drawThumbAndTrackForOS2_0(canvas);
        }
    }

    private void drawThumbAndTrackForOS2_0(Canvas canvas) {
        float f = 0.0f;
        if (this.ratio >= 0.0f) {
            f = this.ratio > 1.0f ? 1.0f : this.ratio;
        }
        this.bg_radio = f;
        float cy = getHeight() / 2;
        float bg_off_half_height = this.bg_off_height_os2 / 2.0f;
        float r = this.bg_on_height / 2;
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.bg_radio < 0.5f ? getDisableColor(this.bg_endColor, this.bg_radio * 2.0f) : this.bg_endColor);
        canvas.drawRoundRect(this.mPaddingLeft, cy - r, ((this.bg_radio < 0.5f ? 0.5f : this.bg_radio) * this.bg_width) + this.mPaddingLeft, cy + r, r, r, this.paint);
        this.paint.setColor(getDisableColor(this.bg_beginColor, 1.0f - this.bg_radio));
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.bg_off_line_width);
        canvas.drawRoundRect(this.mPaddingLeft + ((((double) this.bg_radio) <= 0.5d ? this.bg_radio : 0.5f) * this.bg_width), cy - bg_off_half_height, this.mPaddingLeft + this.bg_width, cy + bg_off_half_height, bg_off_half_height, bg_off_half_height, this.paint);
        float x = this.mPaddingLeft + this.ring_off_r + (this.ratio * ((this.bg_width - this.ring_off_r) - this.ring_on_r));
        this.paint.setColor(this.cur_thumb_color);
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawCircle(x, cy, this.cur_ring_r, this.paint);
        this.paint.setStrokeWidth(this.ring_line_width);
        this.paint.setColor(this.cur_ring_color);
        this.paint.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(x, cy, this.cur_ring_r, this.paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void computerParametersForOS2_0() {
        this.cur_ring_color = computerColor(this.ratio, this.ring_beginColor, this.ring_endColor);
        float f = this.ring_off_r;
        float f2 = this.ring_on_r - this.ring_off_r;
        float f3 = 0.0f;
        if (this.ratio >= 0.0f) {
            f3 = 1.0f;
            if (this.ratio <= 1.0f) {
                f3 = this.ratio;
            }
        }
        this.cur_ring_r = f + (f2 * f3);
        this.cur_thumb_color = computerColor(this.ratio, this.thumb_beginColor, this.thumb_endColor);
        lambda$onDrawScrollBars$5();
    }

    public void enableFollowSystemColor(boolean enable) {
        this.isFollowSystemColor = enable;
    }

    private void initThemeIconManager() {
        VivoFrameworkFactory vivoFrameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
        if (vivoFrameworkFactory != null) {
            this.mThemeIconManager = vivoFrameworkFactory.getThemeIconManager();
        }
    }

    private void setColorFromSystem() {
        if (!this.isFollowSystemColor || this.mThemeIconManager == null || this.mThemeIconManager.getSystemColorMode() == -1 || this.mThemeIconManager.getSystemColorMode() == 0) {
            return;
        }
        this.mPrimaryColor = this.mThemeIconManager.getSystemPrimaryColor();
        this.mSecondaryColor = getDisableColor(this.mPrimaryColor, 0.2f);
        updateSwitchColor();
    }

    private boolean isGrayOrLightOrAlphaColor(int color) {
        int alpha = Color.alpha(color);
        int red = Color.red(color);
        int blue = Color.blue(color);
        int green = Color.green(color);
        return alpha < 64 || (Math.abs(red - blue) < 2 && Math.abs(green - blue) < 2 && red > 160) || (red >= 238 && blue >= 238 && green >= 238);
    }

    private void updateSwitchColor() {
        if (this.mPrimaryColor == -1 || this.mSecondaryColor == -1 || isGrayOrLightOrAlphaColor(this.mPrimaryColor)) {
            return;
        }
        this.ring_endColor = isEnabled() ? this.mPrimaryColor : getDisableColor(this.mPrimaryColor, 0.5f);
        this.bg_endColor = isEnabled() ? this.mSecondaryColor : getDisableColor(this.mSecondaryColor, 0.5f);
        computerParametersForOS2_0();
    }

    private int computerColor(float fraction, int startValue, int endValue) {
        float fraction2 = fraction < 0.0f ? 0.0f : fraction;
        if (fraction2 > 1.0f) {
            fraction2 = 1.0f;
        }
        float startA = (startValue >> 24) & 255;
        float startR = (startValue >> 16) & 255;
        float startG = (startValue >> 8) & 255;
        float startB = startValue & 255;
        float endA = (endValue >> 24) & 255;
        float endR = (endValue >> 16) & 255;
        float endG = (endValue >> 8) & 255;
        float endB = endValue & 255;
        float a = ((endA - startA) * fraction2) + startA;
        float r = ((endR - startR) * fraction2) + startR;
        float g = ((endG - startG) * fraction2) + startG;
        float b = ((endB - startB) * fraction2) + startB;
        return (Math.round(a) << 24) | (Math.round(r) << 16) | (Math.round(g) << 8) | Math.round(b);
    }

    private int getDisableColor(int color, float disableRate) {
        return (16777215 & color) | (((int) (Color.alpha(color) * disableRate)) << 24);
    }

    private void refreshState() {
        setupColors();
        computerParametersForOS2_0();
    }

    public void setSwitchColors(ColorStateList bg_beginColor, ColorStateList bg_endColor, ColorStateList ring_beginColor, ColorStateList ring_endColor, ColorStateList thumb_beginColor, ColorStateList thumb_endColor) {
        if (bg_beginColor != null) {
            this.bg_beginColor_List = bg_beginColor;
        }
        if (bg_endColor != null) {
            this.bg_endColor_List = bg_endColor;
        }
        if (thumb_beginColor != null) {
            this.thumb_beginColor_List = thumb_beginColor;
        }
        if (thumb_endColor != null) {
            this.thumb_endColor_List = thumb_endColor;
        }
        if (ring_beginColor != null) {
            this.ring_beginColor_List = ring_beginColor;
        }
        if (ring_endColor != null) {
            this.ring_endColor_List = ring_endColor;
        }
        refreshState();
    }

    private void setupColors() {
        this.bg_beginColor = this.bg_beginColor_List.getColorForState(getDrawableState(), 0);
        this.bg_endColor = this.bg_endColor_List.getColorForState(getDrawableState(), 0);
        this.thumb_beginColor = this.thumb_beginColor_List.getColorForState(getDrawableState(), 0);
        this.thumb_endColor = this.thumb_endColor_List.getColorForState(getDrawableState(), 0);
        this.ring_beginColor = this.ring_beginColor_List.getColorForState(getDrawableState(), 0);
        this.ring_endColor = this.ring_endColor_List.getColorForState(getDrawableState(), 0);
        setColorFromSystem();
    }

    private void initOS11Style() {
        this.bg_width = getResources().getDimensionPixelSize(51118313);
        this.end_midpointX = getResources().getDimensionPixelSize(51118316);
        this.bg_on_height = getResources().getDimensionPixelSize(51118314);
        if (this.isDarkStyle) {
            this.bg_beginColor_List = getResources().getColorStateList(50856290);
            this.bg_endColor_List = getResources().getColorStateList(50856292);
            this.thumb_beginColor_List = getResources().getColorStateList(50856298);
            this.thumb_endColor_List = getResources().getColorStateList(50856303);
            this.ring_beginColor_List = getResources().getColorStateList(50856294);
            this.ring_endColor_List = getResources().getColorStateList(50856296);
        } else {
            this.bg_beginColor_List = getResources().getColorStateList(50856289);
            this.bg_endColor_List = getResources().getColorStateList(50856291);
            this.thumb_beginColor_List = getResources().getColorStateList(50856297);
            this.thumb_endColor_List = getResources().getColorStateList(50856302);
            this.ring_beginColor_List = getResources().getColorStateList(50856293);
            this.ring_endColor_List = getResources().getColorStateList(50856295);
        }
        setupColors();
        this.thumb_ratio_on_off_anim = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.thumb_ratio_on_off_anim.setInterpolator(this.interpolator);
        this.thumb_ratio_on_off_anim.setDuration(this.anim_Duration);
        this.thumb_ratio_on_off_anim.addUpdateListener(this.updatelistener);
        this.thumb_ratio_on_off_anim.addListener(this.ratio_on_off_listener);
        this.thumb_ratio_off_on_anim = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.thumb_ratio_off_on_anim.setInterpolator(this.interpolator);
        this.thumb_ratio_off_on_anim.setDuration(this.anim_Duration);
        this.thumb_ratio_off_on_anim.addUpdateListener(this.updatelistener);
        this.thumb_ratio_off_on_anim.addListener(this.ratio_off_on_listener);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018c A[FALL_THROUGH, RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.widget.BbkMoveBoolButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void vibrate() throws NoSuchMethodException, SecurityException {
        if (this.mVibrator == null) {
            return;
        }
        boolean hapticEnabled = Settings.System.getInt(this.mContext.getContentResolver(), Settings.System.HAPTIC_FEEDBACK_ENABLED, 1) != 0;
        if (!hapticEnabled) {
            return;
        }
        Class clazz = this.mVibrator.getClass();
        try {
            Method method = clazz.getDeclaredMethod("vibratorPro", Integer.TYPE, Long.TYPE, Integer.TYPE);
            if (method != null) {
                ((Long) method.invoke(this.mVibrator, 113, -1, -1)).longValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled()) {
            if (this.mChecked) {
                this.thumb_ratio_on_off_anim.start();
                this.mChecked = false;
                this.mLastStat = false;
            } else {
                this.thumb_ratio_off_on_anim.start();
                this.mChecked = true;
                this.mLastStat = true;
            }
            this.needCallback = true;
            return true;
        }
        return super.performClick();
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0 && this.isFollowSystemColor) {
            setColorFromSystem();
        }
    }

    public boolean startLoading() {
        if (this.mIsLoading) {
            return true;
        }
        if (this.mLoadingType == 1) {
            setLoadingState(true);
        }
        this.mIsLoading = true;
        this.mIsStartLoading = true;
        this.mIsStopLoading = false;
        this.mStartLoadingAlpha = this.mStopLoadingAlpha;
        this.mhandler.sendEmptyMessage(3);
        return true;
    }

    public boolean endLoading() {
        if (!this.mIsLoading) {
            return false;
        }
        this.mIsLoading = false;
        lambda$setImageURIAsync$0(null);
        lambda$onDrawScrollBars$5();
        this.mIsStopLoading = true;
        this.mIsStartLoading = false;
        this.mStartLoadingAlpha = this.mStartLoadingAlpha;
        this.mhandler.sendEmptyMessageDelayed(3, 16L);
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        shutdownLoading();
        super.onDetachedFromWindow();
    }

    public void shutdownLoading() {
        this.mhandler.removeMessages(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endOfAnimation() {
        if (this.mOnBBKCheckedChangeListener != null) {
            this.mOnBBKCheckedChangeListener.onCheckedChanged(this, this.mChecked);
        }
        this.mTouchMode = 0;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.mChecked);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        if (this.isRunAnimation || this.mChecked == checked) {
            return;
        }
        if (checked) {
            this.ratio = 1.0f;
        } else {
            this.ratio = 0.0f;
        }
        computerParametersForOS2_0();
        this.mChecked = checked;
        this.mLastStat = checked;
    }

    public void setLoadingStatu(boolean loading) {
        this.mIsLoading = loading;
        this.mIsStartLoading = loading;
    }

    public void setOnBBKCheckedChangeListener(OnCheckedChangeListener listener) {
        this.mOnBBKCheckedChangeListener = listener;
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        if (isChecked()) {
            return this.mTextOn;
        }
        return this.mTextOff;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfoInternal(info);
        info.setCheckable(true);
        info.setChecked(this.mChecked);
        info.setClassName(Switch.class.getName());
        CharSequence switchText = isChecked() ? this.mTextOn : this.mTextOff;
        if (!TextUtils.isEmpty(switchText)) {
            CharSequence oldText = info.getText();
            if (TextUtils.isEmpty(oldText)) {
                info.setText(switchText);
            } else {
                StringBuilder newText = new StringBuilder();
                newText.append(oldText).append(' ').append(switchText);
                info.setText(newText);
            }
        }
        info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        if (isChecked()) {
            AccessibilityNodeInfo.AccessibilityAction newAction = new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), this.mTextOff);
            info.addAction(newAction);
        } else {
            AccessibilityNodeInfo.AccessibilityAction newAction2 = new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), this.mTextOn);
            info.addAction(newAction2);
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int action, Bundle arguments) throws Resources.NotFoundException {
        switch (action) {
            case 16:
                performClick();
                if (this.mChecked) {
                    String openStr = this.mContext.getResources().getString(51249887);
                    announceForAccessibility(openStr);
                    return true;
                }
                String closedStr = this.mContext.getResources().getString(51249884);
                announceForAccessibility(closedStr);
                return true;
            default:
                return super.performAccessibilityAction(action, arguments);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    private boolean isDarkStyle(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray a = context.obtainStyledAttributes(new int[]{16844176});
        boolean isLightTheme = a.getBoolean(0, false);
        a.recycle();
        return !isLightTheme;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        this.isDarkStyle = isDarkStyle(this.mContext);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        refreshState();
    }

    private void setLoadingState(boolean isLoading) {
        if (isLoading) {
            setLoadingAnimatedDrawable(this.mChecked ? this.mOffToLoadingDrawable : this.mOnToLoadingDrawable);
        } else {
            setLoadingAnimatedDrawable(this.mChecked ? this.mLoadingToOnDrawable : this.mLoadingToOffDrawable);
        }
    }

    private AnimatedVectorDrawable setLoadingAnimatedDrawable(Drawable drawable) {
        lambda$setImageURIAsync$0(drawable);
        Drawable tempDrawable = getDrawable();
        if (tempDrawable instanceof AnimatedVectorDrawable) {
            AnimatedVectorDrawable tempAnimatedDrawable = (AnimatedVectorDrawable) tempDrawable;
            tempAnimatedDrawable.setRepeat(true);
            tempAnimatedDrawable.start();
            return tempAnimatedDrawable;
        }
        if (!(drawable instanceof AnimationDrawable)) {
            return null;
        }
        AnimationDrawable temp = (AnimationDrawable) drawable;
        temp.start();
        return null;
    }

    public boolean setLoadingType(int type) throws Resources.NotFoundException {
        this.mLoadingType = type;
        Drawable drawable = this.mContext.getResources().getDrawable(50465482, null);
        this.mLoadingToOffDrawable = drawable;
        this.mLoadingToOnDrawable = drawable;
        this.mOnToLoadingDrawable = drawable;
        this.mOffToLoadingDrawable = drawable;
        return true;
    }

    public static void setFollowWholeTheme(boolean isFollowWholeTheme) {
        mFollowWholeTheme = isFollowWholeTheme;
    }
}
