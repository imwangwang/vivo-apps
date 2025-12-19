package vivo.app.springkit.waterslide;

import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.VivoFreeformUtil;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.WindowManager;
import java.util.ArrayList;
import vivo.app.springkit.google.DynamicAnimation;
import vivo.app.springkit.google.FlingAnimation;
import vivo.app.springkit.google.FloatValueHolder;
import vivo.app.springkit.scorller.ReboundOverScroller;
import vivo.app.springkit.scorller.ScrollerListener;
import vivo.app.springkit.waterslide.listener.MiniOnWaterSlideAnimEndListener;
import vivo.app.springkit.waterslide.listener.OnWaterSlideAnimUpdateListener;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class MiniFreeFormWaterSlideAnimCallbackHelper {
    private static final boolean DEBUG = false;
    private static final int FLINGX_END_ALL = 102;
    private static final int FLINGX_END_DEFAULT = -1;
    private static final int FLINGX_END_LESS_ONE_THIRD = 100;
    private static final int FLINGX_END_MORE_THAN_ONE_THIRD_LESS_ALL = 101;
    private static final String TAG = "MiniFreeFormWaterSlideAnimCallbackHelper";
    private float initX;
    private float initY;
    private ContentObserver mContentObserver;
    private final Context mContext;
    private final float mDensity;
    private float mEdgeBottom;
    private int mEdgeHeightSize;
    private float mEdgeLeft;
    private float mEdgeRight;
    private float mEdgeTop;
    private int mEdgeWidthSize;
    private FlingAnimation mFlingX;
    private int mFlingXEndType;
    private FlingAnimation mFlingY;
    private float mFriction;
    private float mFrictionFactor;
    private float mMaxVelocity;
    private float mMinEscapeVelocity;
    private float mMinVelocity;
    private float mNavigationBarHeight;
    private float mOffsetX;
    private float mOffsetY;
    int mOneFourthHeight;
    int mOneThirdHeight;
    int mOneThirdWidth;
    private int mReboundEndX;
    private ReboundOverScroller mReboundX;
    private ReboundOverScroller mReboundY;
    private int mScreenH;
    private int mScreenW;
    private ScrollerListener mScrollerListenerX;
    private ScrollerListener mScrollerListenerY;
    private float mTouchX;
    private float mTouchY;
    int mTwoThirdHeight;
    int mTwoThirdsWidth;
    private FloatValueHolder mValueHolderX;
    private FloatValueHolder mValueHolderY;
    private VelocityTracker mVelocityTracker;
    private int mWindowH;
    private WindowManager mWindowManager;
    private int mWindowW;
    private float mXVelocity;
    private float mYVelocity;
    private int x;
    private int y;
    private boolean isTouchEdgeX = false;
    private boolean isTouchEdgeY = false;
    private boolean mIsEnabledEdgeResistance = true;
    private final ArrayList<MiniOnWaterSlideAnimEndListener> mEndListeners = new ArrayList<>();
    private final ArrayList<OnWaterSlideAnimUpdateListener> mUpdateListeners = new ArrayList<>();
    private volatile boolean canEndCallback = true;
    private boolean mIsLandscapeFreeformMode = false;

    public MiniFreeFormWaterSlideAnimCallbackHelper(Context context) {
        this.mContext = context;
        this.mDensity = this.mContext.getResources().getDisplayMetrics().density;
        this.mEdgeWidthSize = (int) ((this.mDensity * 10.0f) + 0.5f);
        this.mEdgeHeightSize = this.mEdgeWidthSize;
        getNavigationBarHeight();
        initAnimation();
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper setWindowSize(int windowW, int windowH, boolean isLandscapeFreeformMode) {
        this.mWindowW = windowW;
        this.mWindowH = windowH;
        this.mIsLandscapeFreeformMode = isLandscapeFreeformMode;
        initParams();
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper setScreenSize(float edgeLeft, float edgeTop, float edgeRight, float edgeBottom) {
        if (edgeLeft == edgeRight || edgeTop == edgeBottom) {
            throw new IllegalArgumentException("左右边界不可相同，上下边界不可相同");
        }
        if (edgeLeft > edgeRight) {
            edgeLeft = edgeRight;
            edgeRight = edgeLeft;
        }
        if (edgeTop > edgeBottom) {
            edgeTop = edgeBottom;
            edgeBottom = edgeTop;
        }
        this.mEdgeLeft = edgeLeft;
        this.mEdgeTop = edgeTop;
        this.mEdgeRight = edgeRight;
        this.mEdgeBottom = edgeBottom;
        unRegisterNavigationContentObserver();
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper updateScreenSizeLeft(float edgeLeft) {
        this.mEdgeLeft = edgeLeft;
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper updateScreenSizeTop(float edgeTop) {
        this.mEdgeTop = edgeTop;
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper updateScreenSizeRight(float edgeRight) {
        this.mEdgeRight = edgeRight;
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper setEdgeSize(int edgeWidthSize, int edgeHeightSize) {
        this.mEdgeWidthSize = edgeWidthSize;
        this.mEdgeHeightSize = edgeHeightSize;
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper registerEdgeDragResistance() {
        this.mIsEnabledEdgeResistance = true;
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper unregisterEdgeDragResistance() {
        this.mIsEnabledEdgeResistance = false;
        return this;
    }

    public boolean getEdgeDragResistanceStatus() {
        return this.mIsEnabledEdgeResistance;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper registerNavigationContentObserver() {
        this.mContentObserver = new ContentObserver(new Handler()) { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                super.onChange(selfChange);
                MiniFreeFormWaterSlideAnimCallbackHelper.this.getNavigationBarHeight();
                MiniFreeFormWaterSlideAnimCallbackHelper.this.mEdgeBottom = MiniFreeFormWaterSlideAnimCallbackHelper.this.mScreenH - MiniFreeFormWaterSlideAnimCallbackHelper.this.mNavigationBarHeight;
            }
        };
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("navigation_gesture_on"), true, this.mContentObserver);
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper unRegisterNavigationContentObserver() {
        if (this.mContentObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
            this.mContentObserver = null;
        }
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper addEndListener(MiniOnWaterSlideAnimEndListener listener) {
        if (!this.mEndListeners.contains(listener)) {
            this.mEndListeners.add(listener);
        }
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper removeEndListener(MiniOnWaterSlideAnimEndListener listener) {
        WaterSlideUtils.removeEntry(this.mEndListeners, listener);
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper addUpdateListener(OnWaterSlideAnimUpdateListener listener) {
        if (!this.mUpdateListeners.contains(listener)) {
            this.mUpdateListeners.add(listener);
        }
        return this;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper removeUpdateListener(OnWaterSlideAnimUpdateListener listener) {
        WaterSlideUtils.removeEntry(this.mUpdateListeners, listener);
        return this;
    }

    public void touchListenerInitiator(MotionEvent event) {
        int action = event.getActionMasked();
        if (action == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        if (event.getPointerCount() <= 1) {
            MotionEvent newEvent = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), event.getRawX(), event.getRawY(), event.getMetaState());
            this.mVelocityTracker.addMovement(newEvent);
        }
        this.mTouchX = event.getRawX();
        this.mTouchY = event.getRawY();
    }

    public void touchListenerActionDown(float offsetX, float offsetY) {
        initScreenSize();
        this.mOffsetX = offsetX;
        this.mOffsetY = offsetY;
        this.x = (int) ((this.mTouchX - this.mOffsetX) + 0.5f);
        this.y = (int) ((this.mTouchY - this.mOffsetY) + 0.5f);
    }

    public void touchListenerActionMove() {
        this.x = (int) ((this.mTouchX - this.mOffsetX) + 0.5f);
        this.y = (int) ((this.mTouchY - this.mOffsetY) + 0.5f);
        if (this.mIsEnabledEdgeResistance) {
            touchEdgeOverScroll();
        }
        animUpdateListenerInternal(this.x, this.y, 2);
    }

    public void touchListenerActionUp(boolean remove) {
        if (this.mVelocityTracker == null) {
            return;
        }
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        this.mXVelocity = WaterSlideUtils.clampMag(this.mVelocityTracker.getXVelocity(), this.mMinVelocity, this.mMaxVelocity);
        this.mYVelocity = WaterSlideUtils.clampMag(this.mVelocityTracker.getYVelocity(), this.mMinVelocity, this.mMaxVelocity);
        this.canEndCallback = true;
        if ((this.mXVelocity * this.mXVelocity) + (this.mYVelocity * this.mYVelocity) <= this.mMinEscapeVelocity * this.mMinEscapeVelocity || ((Math.abs(this.mXVelocity) <= 1000.0f && Math.abs(this.mYVelocity) <= 1000.0f) || remove)) {
            animUpdateListenerInternal(this.x, this.y, 1);
            animEndListenerInternal(false, true);
        } else {
            fling();
        }
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.recycle();
            this.mVelocityTracker.clear();
            this.mVelocityTracker = null;
        }
        this.isTouchEdgeX = false;
        this.isTouchEdgeY = false;
    }

    public MiniFreeFormWaterSlideAnimCallbackHelper cancel() {
        this.canEndCallback = false;
        if (this.mFlingX != null && this.mFlingX.isRunning()) {
            this.mFlingX.cancel();
        }
        if (this.mFlingY != null && this.mFlingY.isRunning()) {
            this.mFlingY.cancel();
        }
        if (this.mReboundX != null && !this.mReboundX.isFinished()) {
            this.mReboundX.cancel();
        }
        if (this.mReboundY != null && !this.mReboundY.isFinished()) {
            this.mReboundY.cancel();
        }
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.recycle();
            this.mVelocityTracker.clear();
            this.mVelocityTracker = null;
        }
        this.isTouchEdgeX = false;
        this.isTouchEdgeY = false;
        this.canEndCallback = true;
        return this;
    }

    private void fling() {
        this.mFlingXEndType = -1;
        this.mValueHolderX.setValue(this.x);
        this.mFlingX = new FlingAnimation(this.mValueHolderX);
        this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor).setStartVelocity(this.mXVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper$$ExternalSyntheticLambda0
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$fling$0(dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper$$ExternalSyntheticLambda1
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$fling$1(dynamicAnimation, z, f, f2);
            }
        });
        final boolean isInTopArea = this.mTouchY <= ((float) (this.mScreenH / 2));
        VSlog.i(TAG, "fastDelete isInTopArea:" + isInTopArea);
        this.mValueHolderY.setValue(this.y);
        this.mFlingY = new FlingAnimation(this.mValueHolderY);
        this.mFlingY.setFriction(this.mFriction * this.mFrictionFactor).setStartVelocity(this.mYVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper$$ExternalSyntheticLambda2
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$fling$2(isInTopArea, dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper$$ExternalSyntheticLambda3
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$fling$3(dynamicAnimation, z, f, f2);
            }
        });
        this.mFlingX.start();
        this.mFlingY.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$0(DynamicAnimation animation, float value, float velocity) {
        this.x = (int) value;
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.mFlingXEndType == -1 && (this.x > ((int) ((this.mEdgeRight - this.mWindowW) - 0.5f)) || this.x < ((int) (this.mEdgeLeft + 0.5f)))) {
            float flingLength = Math.abs(WaterSlideUtils.calculateFlingEndValue(0.0f, velocity, 16L, this.mFriction * this.mFrictionFactor));
            if (flingLength < this.mOneThirdWidth) {
                VSlog.d(TAG, "fling x can't reach 1/3,start reboundX :flingLength:" + flingLength);
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.setFriction(this.mFriction * this.mFrictionFactor);
                }
                if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) - 0.5f))) {
                    this.mReboundEndX = (int) (((this.mEdgeRight - this.mWindowW) - this.mEdgeWidthSize) - 0.5f);
                } else if (this.x < ((int) (this.mEdgeLeft + 0.5f))) {
                    this.mReboundEndX = (int) (this.mEdgeLeft + this.mEdgeWidthSize + 0.5f);
                }
                this.mReboundX.springBackToEndX(this.x, this.mReboundEndX, (int) velocity);
                this.mReboundX.start(this.mScrollerListenerX);
                this.mFlingXEndType = 100;
            } else if (flingLength > this.mOneThirdWidth - 0.5f && flingLength < this.mWindowW) {
                VSlog.d(TAG, "fling x can reach 1/3 but can't move out screen ,start move out anim flingLength:" + flingLength);
                this.mFlingXEndType = 101;
            } else {
                VSlog.d(TAG, "fling x can move out of screen flingLength:" + flingLength);
                this.mFlingXEndType = 102;
            }
        }
        if (this.mFlingXEndType == 101 && (this.x > ((int) (this.mEdgeRight - this.mTwoThirdsWidth)) || this.x < (-this.mOneThirdWidth))) {
            VSlog.d(TAG, "fling x reach 1/3, start move out anim");
            animation.cancel();
            if (this.mFlingY != null && this.mFlingY.isRunning()) {
                this.mFlingY.cancel();
            }
            if (this.mReboundY != null && !this.mReboundY.isFinished()) {
                this.mReboundY.forceFinished(true);
            }
            animEndListenerInternal(true, true);
            return;
        }
        if (this.mFlingXEndType == 102) {
            if (this.x > this.mEdgeRight + 20.0f || this.x < (-this.mWindowW) - 20.0f) {
                VSlog.d(TAG, "flingX has fling out screen x: " + this.x);
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.cancel();
                }
                if (this.mReboundY != null && !this.mReboundY.isFinished()) {
                    this.mReboundY.forceFinished(true);
                }
                animEndListenerInternal(true, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$1(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$2(boolean isInTopArea, DynamicAnimation animation, float value, float velocity) {
        this.y = (int) (value + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.y <= ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
                float flingLength = Math.abs(WaterSlideUtils.calculateFlingEndValue(0.0f, velocity, 16L, this.mFriction * this.mFrictionFactor));
                VSlog.i(TAG, "fastDelete y:" + this.y + " flingLength:" + flingLength + "mOneFourthHeight:" + this.mOneFourthHeight + "velocity:" + velocity);
                if (isInTopArea && VivoFreeformUtil.isGestureMode(this.mContext, VivoFreeformUtil.getCurrentUserIdForFreeform()) && flingLength >= this.mOneFourthHeight) {
                    VSlog.i(TAG, "fastDelete fling Y reach top fling above 1/4");
                    animation.cancel();
                    if (this.mFlingX != null && this.mFlingX.isRunning()) {
                        this.mFlingX.cancel();
                    }
                    if (this.mReboundX != null && !this.mReboundX.isFinished()) {
                        this.mReboundX.forceFinished(true);
                    }
                    animEndListenerInternal(true, true);
                    return;
                }
                VSlog.i(TAG, "fastDelete fling Y reach top");
                animation.cancel();
                if (this.mFlingX != null && this.mFlingX.isRunning()) {
                    this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
                }
                this.mReboundY.springBackToEndY(this.y, (int) (this.mEdgeTop + this.mEdgeHeightSize + 0.5f), (int) velocity);
                this.mReboundY.start(this.mScrollerListenerY);
                return;
            }
            return;
        }
        VSlog.d(TAG, " fling Y reach bottom");
        animation.cancel();
        if (this.mFlingX != null && this.mFlingX.isRunning()) {
            this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
        }
        this.mReboundY.springBackToEndY(this.y, (int) (((this.mEdgeBottom - this.mWindowH) - this.mEdgeHeightSize) + 0.5f), (int) velocity);
        this.mReboundY.start(this.mScrollerListenerY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$3(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, true);
        }
    }

    private void initScreenSize() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (this.mWindowManager == null) {
            this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWindowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mScreenW = displayMetrics.widthPixels;
        this.mScreenH = displayMetrics.heightPixels;
        if (isPortrait()) {
            if (this.mScreenW > this.mScreenH) {
                int mid = this.mScreenW;
                this.mScreenW = this.mScreenH;
                this.mScreenH = mid;
            }
        } else if (this.mScreenW < this.mScreenH) {
            int mid2 = this.mScreenW;
            this.mScreenW = this.mScreenH;
            this.mScreenH = mid2;
        }
        this.mEdgeLeft = 0.0f;
        this.mEdgeTop = 0.0f;
        this.mEdgeRight = this.mScreenW;
        this.mEdgeBottom = this.mScreenH - this.mNavigationBarHeight;
    }

    private boolean isPortrait() {
        Display display;
        int rotation = 0;
        if (this.mWindowManager != null && (display = this.mWindowManager.getDefaultDisplay()) != null) {
            rotation = display.getRotation();
        }
        return rotation == 0 || rotation == 2;
    }

    private void initParams() {
        this.mFriction = WaterSlideUtils.calculateFriction(this.mWindowW, this.mWindowH);
        if (this.mFriction <= 0.0f) {
            this.mFriction = 0.1f;
        }
        this.mFrictionFactor = WaterSlideUtils.calculateFrictionFactor(this.mWindowW, this.mWindowW);
        if (this.mFrictionFactor <= 0.0f) {
            this.mFrictionFactor = 1.0f;
        }
        this.mMinEscapeVelocity = WaterSlideUtils.calculateMinEscapeVelocity(this.mWindowW, this.mWindowW);
        this.mMaxVelocity = WaterSlideUtils.calculateMaxVelocity(this.mWindowW, this.mWindowW);
        this.mMinVelocity = WaterSlideUtils.calculateMinVelocity(this.mWindowW, this.mWindowW);
        this.mOneThirdWidth = (int) ((this.mWindowW / 3.0f) + 0.5f);
        this.mTwoThirdsWidth = (int) (((this.mWindowW * 2.0f) / 3.0f) + 0.5f);
        this.mOneThirdHeight = (int) ((this.mWindowH / 3.0f) + 0.5f);
        this.mTwoThirdHeight = (int) (((this.mWindowH * 2.0f) / 3.0f) + 0.5f);
        this.mOneFourthHeight = (int) ((this.mWindowH / 4.0f) + 0.5f);
    }

    private void initAnimation() {
        this.mValueHolderX = new FloatValueHolder();
        this.mValueHolderY = new FloatValueHolder();
        this.mReboundX = new ReboundOverScroller(this.mContext);
        this.mReboundX.setFriction(this.mFriction);
        this.mScrollerListenerX = new ScrollerListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper.2
            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void update() {
                MiniFreeFormWaterSlideAnimCallbackHelper.this.x = MiniFreeFormWaterSlideAnimCallbackHelper.this.mReboundX.getCurrX();
                MiniFreeFormWaterSlideAnimCallbackHelper.this.animUpdateListenerInternal(MiniFreeFormWaterSlideAnimCallbackHelper.this.x, MiniFreeFormWaterSlideAnimCallbackHelper.this.y, 1);
            }

            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void stop() {
                if (MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingY != null && MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingY.isRunning()) {
                    MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingY.cancel();
                }
                if (MiniFreeFormWaterSlideAnimCallbackHelper.this.isAnimFinished() && MiniFreeFormWaterSlideAnimCallbackHelper.this.canEndCallback) {
                    MiniFreeFormWaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, true);
                }
            }
        };
        this.mReboundY = new ReboundOverScroller(this.mContext);
        this.mReboundY.setFriction(this.mFriction);
        this.mScrollerListenerY = new ScrollerListener() { // from class: vivo.app.springkit.waterslide.MiniFreeFormWaterSlideAnimCallbackHelper.3
            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void update() {
                MiniFreeFormWaterSlideAnimCallbackHelper.this.y = MiniFreeFormWaterSlideAnimCallbackHelper.this.mReboundY.getCurrY();
                MiniFreeFormWaterSlideAnimCallbackHelper.this.animUpdateListenerInternal(MiniFreeFormWaterSlideAnimCallbackHelper.this.x, MiniFreeFormWaterSlideAnimCallbackHelper.this.y, 1);
            }

            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void stop() {
                if (MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingX != null && MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingX.isRunning()) {
                    MiniFreeFormWaterSlideAnimCallbackHelper.this.mFlingX.cancel();
                }
                if (MiniFreeFormWaterSlideAnimCallbackHelper.this.isAnimFinished() && MiniFreeFormWaterSlideAnimCallbackHelper.this.canEndCallback) {
                    MiniFreeFormWaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, true);
                }
            }
        };
    }

    private void touchEdgeOverScroll() {
        if (this.x < ((int) (this.mEdgeLeft + 0.5f))) {
            if (!this.isTouchEdgeX) {
                this.isTouchEdgeX = true;
                this.initX = this.mTouchX;
            }
            overScroll(this.mTouchX, this.initX, 0);
        } else if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f))) {
            if (!this.isTouchEdgeX) {
                this.isTouchEdgeX = true;
                this.initX = this.mTouchX;
            }
            overScroll(this.mTouchX, this.initX, 1);
        } else {
            this.isTouchEdgeX = false;
        }
        if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
            if (!this.isTouchEdgeY) {
                this.isTouchEdgeY = true;
                this.initY = this.mTouchY;
            }
            overScroll(this.mTouchY, this.initY, 2);
            return;
        }
        if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            if (!this.isTouchEdgeY) {
                this.isTouchEdgeY = true;
                this.initY = this.mTouchY;
            }
            overScroll(this.mTouchY, this.initY, 3);
            return;
        }
        this.isTouchEdgeY = false;
    }

    private void overScroll(float curPos, float initPos, int direction) {
        if (curPos == initPos) {
            return;
        }
        float dis = curPos - initPos;
        float damping = 0.0f;
        if (direction == 0 || direction == 1) {
            damping = this.mIsLandscapeFreeformMode ? 1.3333334f : 1.5f;
        } else if (direction == 2 || direction == 3) {
            damping = this.mIsLandscapeFreeformMode ? 1.5f : 1.3333334f;
        }
        if (damping == 0.0f) {
            VSlog.e(TAG, "damping is error");
            return;
        }
        float dis2 = dis / damping;
        if (direction == 0) {
            this.x = (int) (((initPos + dis2) - this.mOffsetX) + 0.5f);
            return;
        }
        if (direction == 1) {
            this.x = (int) (((initPos + dis2) - this.mOffsetX) + 0.5f);
        } else if (direction == 2) {
            this.y = (int) (((initPos + dis2) - this.mOffsetY) + 0.5f);
        } else {
            this.y = (int) (((initPos + dis2) - this.mOffsetY) + 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getNavigationBarHeight() {
        Resources rs;
        int navigationBarId;
        this.mNavigationBarHeight = 0.0f;
        if (isNotVirtualGesture() && (navigationBarId = (rs = this.mContext.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
            this.mNavigationBarHeight = rs.getDimensionPixelSize(navigationBarId);
        }
    }

    private boolean isNotVirtualGesture() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "navigation_gesture_on", 0) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAnimFinished() {
        return (this.mFlingX == null || !this.mFlingX.isRunning()) && (this.mFlingY == null || !this.mFlingY.isRunning()) && ((this.mReboundX == null || this.mReboundX.isFinished()) && (this.mReboundY == null || this.mReboundY.isFinished()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animEndListenerInternal(boolean canceled, boolean needMoveOutAnim) {
        for (int i = 0; i < this.mEndListeners.size(); i++) {
            if (this.mEndListeners.get(i) != null) {
                this.mEndListeners.get(i).onEnd(canceled, needMoveOutAnim);
            }
        }
        WaterSlideUtils.removeNullEntries(this.mEndListeners);
        this.canEndCallback = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animUpdateListenerInternal(int x, int y, int type) {
        for (int i = 0; i < this.mUpdateListeners.size(); i++) {
            if (this.mUpdateListeners.get(i) != null) {
                this.mUpdateListeners.get(i).onUpdate(x, y, type);
            }
        }
        WaterSlideUtils.removeNullEntries(this.mUpdateListeners);
    }
}
