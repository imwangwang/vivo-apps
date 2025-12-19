package vivo.app.springkit.waterslide;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.VivoFreeformUtil;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import vivo.app.springkit.google.DynamicAnimation;
import vivo.app.springkit.google.FlingAnimation;
import vivo.app.springkit.google.FloatValueHolder;
import vivo.app.springkit.scorller.ReboundOverScroller;
import vivo.app.springkit.scorller.ScrollerListener;
import vivo.app.springkit.waterslide.listener.OnWaterSlideAnimEndAdapter;
import vivo.app.springkit.waterslide.listener.OnWaterSlideAnimUpdateListener;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class WaterSlideAnimCallbackHelper {
    private static final int FLINGX_END_ALL = 103;
    private static final int FLINGX_END_DEFAULT = 100;
    private static final int FLINGX_END_TOUCH_INDICATOR_LESS_ALL = 102;
    private static final int FLINGX_END_UNTOUCH_INDICATOR = 101;
    public static final int REMOVE_ANIM_EXTRA_WIDTH = 20;
    private static final String TAG = "WSA_CallbackHelper";
    private float initX;
    private float initY;
    private int limitLeft;
    private int limitRight;
    private ValueAnimator mAnimatorX;
    private ValueAnimator mAnimatorY;
    private float mBlockAnimMinVelocity;
    private boolean mBlockHangup;
    private ContentObserver mContentObserver;
    private final Context mContext;
    private final float mDensity;
    private float mEdgeBottom;
    private float mEdgeLeft;
    private float mEdgeRight;
    private int mEdgeSize;
    private float mEdgeTop;
    private FlingAnimation mFlingX;
    private int mFlingXEndType;
    private FlingAnimation mFlingY;
    private float mFriction;
    private float mFrictionFactor;
    private int mLastX;
    private float mMaxVelocity;
    private float mMinEscapeVelocity;
    private float mMinVelocity;
    private float mNavigationBarHeight;
    private float mOffsetX;
    private float mOffsetY;
    private ReboundOverScroller mReboundX;
    private ReboundOverScroller mReboundY;
    private ValueAnimator mRemoveAnimatorX;
    private int mScreenH;
    private int mScreenW;
    private ScrollerListener mScrollerListenerX;
    private ScrollerListener mScrollerListenerY;
    private float mTouchX;
    private float mTouchY;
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
    private final ArrayList<OnWaterSlideAnimEndAdapter> mEndListeners = new ArrayList<>();
    private final ArrayList<OnWaterSlideAnimUpdateListener> mUpdateListeners = new ArrayList<>();
    private volatile boolean canEndCallback = true;
    private int mActivePointerId = -1;
    private boolean isImeWindowOpened = false;
    private boolean onActionMove = false;
    private boolean mIsLandscapeFreeformMode = false;
    private float mFreeformEdgeWidth = 0.0f;
    private float mFreeformRemoveWidthDrag = 0.0f;
    private float mFreeformRemoveWidthFling = 0.0f;
    private boolean mNeedCheckRotation = true;
    private boolean mIsExecuteMoveOutAnim = false;
    private boolean mNeedRemoveFreeform = false;

    public WaterSlideAnimCallbackHelper(Context context, int windowW, int windowH) throws NumberFormatException {
        this.mContext = context;
        this.mWindowW = windowW;
        this.mWindowH = windowH;
        this.mDensity = this.mContext.getResources().getDisplayMetrics().density;
        this.mEdgeSize = (int) ((this.mDensity * 10.0f) + 0.5f);
        float vel = Float.parseFloat(SystemProperties.get("persist.debug.test_switcher_ui_anim_velocity", "200"));
        this.mBlockAnimMinVelocity = this.mDensity * vel;
        VSlog.d(TAG, "mBlockAnimMinVelocity: " + this.mBlockAnimMinVelocity);
        getNavigationBarHeight();
        initScreenSize();
        initParams();
        initAnimation();
    }

    public WaterSlideAnimCallbackHelper(Context context, WindowManager manager, int windowW, int windowH) throws NumberFormatException {
        this.mContext = context;
        this.mWindowManager = manager;
        this.mWindowW = windowW;
        this.mWindowH = windowH;
        this.mDensity = this.mContext.getResources().getDisplayMetrics().density;
        this.mEdgeSize = (int) ((this.mDensity * 10.0f) + 0.5f);
        float vel = Float.parseFloat(SystemProperties.get("persist.debug.test_switcher_ui_anim_velocity", "200"));
        this.mBlockAnimMinVelocity = this.mDensity * vel;
        VSlog.d(TAG, "mBlockAnimMinVelocity: " + this.mBlockAnimMinVelocity);
        getNavigationBarHeight();
        initScreenSize();
        initParams();
        initAnimation();
    }

    public void setRealScreenSize(int width, int height) {
        this.mScreenW = width;
        this.mScreenH = height;
    }

    public WaterSlideAnimCallbackHelper setWindowSize(int windowW, int windowH) {
        return setWindowSize(windowW, windowH, false);
    }

    public WaterSlideAnimCallbackHelper setWindowSize(int windowW, int windowH, boolean pIsLandscapeFreeformMode) {
        if (windowW != this.mWindowW || windowH != this.mWindowH) {
            this.mWindowW = windowW;
            this.mWindowH = windowH;
            initParams();
        }
        this.mIsLandscapeFreeformMode = pIsLandscapeFreeformMode;
        return this;
    }

    public WaterSlideAnimCallbackHelper setFreeformRemoveWidthDrag(float pFreeformRemoveWidthDrag) {
        this.mFreeformRemoveWidthDrag = pFreeformRemoveWidthDrag;
        return this;
    }

    public WaterSlideAnimCallbackHelper setFreeformRemoveWidthFling(float pFreeformRemoveWidthFling) {
        this.mFreeformRemoveWidthFling = pFreeformRemoveWidthFling;
        return this;
    }

    public WaterSlideAnimCallbackHelper setFreeformEdgeWidth(float pFreeformEdgeWidth) {
        this.mFreeformEdgeWidth = pFreeformEdgeWidth;
        return this;
    }

    public WaterSlideAnimCallbackHelper setIsLandscapeFreeformMode(boolean pIsLandscapeFreeform) {
        this.mIsLandscapeFreeformMode = pIsLandscapeFreeform;
        return this;
    }

    public WaterSlideAnimCallbackHelper setNeedCheckRotation(boolean pNeedCheckRotation) {
        this.mNeedCheckRotation = pNeedCheckRotation;
        return this;
    }

    public WaterSlideAnimCallbackHelper setScreenSize(float edgeLeft, float edgeTop, float edgeRight, float edgeBottom) {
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

    public WaterSlideAnimCallbackHelper updateScreenSizeLeft(float edgeLeft) {
        this.mEdgeLeft = edgeLeft;
        return this;
    }

    public WaterSlideAnimCallbackHelper updateScreenSizeTop(float edgeTop) {
        this.mEdgeTop = edgeTop;
        return this;
    }

    public WaterSlideAnimCallbackHelper updateScreenSizeRight(float edgeRight) {
        this.mEdgeRight = edgeRight;
        return this;
    }

    public WaterSlideAnimCallbackHelper updateScreenSizeBottom(float edgeBottom) {
        this.mEdgeBottom = edgeBottom;
        return this;
    }

    public WaterSlideAnimCallbackHelper setEdgeSize(int edgeSizePd) {
        this.mEdgeSize = (int) ((edgeSizePd * this.mDensity) + 0.5f);
        return this;
    }

    public WaterSlideAnimCallbackHelper setEdgeSizePx(int edgeSize) {
        this.mEdgeSize = edgeSize;
        return this;
    }

    public int getEdgeSize() {
        return this.mEdgeSize;
    }

    public WaterSlideAnimCallbackHelper registerEdgeDragResistance() {
        this.mIsEnabledEdgeResistance = true;
        return this;
    }

    public WaterSlideAnimCallbackHelper unregisterEdgeDragResistance() {
        this.mIsEnabledEdgeResistance = false;
        return this;
    }

    public boolean getEdgeDragResistanceStatus() {
        return this.mIsEnabledEdgeResistance;
    }

    public WaterSlideAnimCallbackHelper registerNavigationContentObserver() {
        this.mContentObserver = new ContentObserver(new Handler()) { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                super.onChange(selfChange);
                WaterSlideAnimCallbackHelper.this.getNavigationBarHeight();
                WaterSlideAnimCallbackHelper.this.mEdgeBottom = WaterSlideAnimCallbackHelper.this.mScreenH - WaterSlideAnimCallbackHelper.this.mNavigationBarHeight;
            }
        };
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("navigation_gesture_on"), true, this.mContentObserver);
        return this;
    }

    public WaterSlideAnimCallbackHelper unRegisterNavigationContentObserver() {
        if (this.mContentObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
            this.mContentObserver = null;
        }
        return this;
    }

    public WaterSlideAnimCallbackHelper addEndListener(OnWaterSlideAnimEndAdapter adapter) {
        if (!this.mEndListeners.contains(adapter)) {
            this.mEndListeners.add(adapter);
        }
        return this;
    }

    public WaterSlideAnimCallbackHelper removeEndListener(OnWaterSlideAnimEndAdapter adapter) {
        WaterSlideUtils.removeEntry(this.mEndListeners, adapter);
        return this;
    }

    public WaterSlideAnimCallbackHelper addUpdateListener(OnWaterSlideAnimUpdateListener listener) {
        if (!this.mUpdateListeners.contains(listener)) {
            this.mUpdateListeners.add(listener);
        }
        return this;
    }

    public WaterSlideAnimCallbackHelper removeUpdateListener(OnWaterSlideAnimUpdateListener listener) {
        WaterSlideUtils.removeEntry(this.mUpdateListeners, listener);
        return this;
    }

    public boolean isImeWindowOpened() {
        return this.isImeWindowOpened;
    }

    public WaterSlideAnimCallbackHelper setImeWindowOpened(boolean imeWindowOpened) {
        this.isImeWindowOpened = imeWindowOpened;
        return this;
    }

    public WaterSlideAnimCallbackHelper setIsExecuteMoveOutAnim(boolean pIsExecuteMoveOutAnim) {
        VSlog.d(TAG, "setIsExecuteMoveOutAnim: " + pIsExecuteMoveOutAnim);
        this.mIsExecuteMoveOutAnim = pIsExecuteMoveOutAnim;
        return this;
    }

    public void touchListenerInitiator(MotionEvent event) {
        int action = event.getActionMasked();
        if (action == 0) {
            cancel();
            this.mActivePointerId = event.getPointerId(0);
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
        this.mOffsetX = offsetX;
        this.mOffsetY = offsetY;
        this.x = (int) ((this.mTouchX - this.mOffsetX) + 0.5f);
        this.y = (int) ((this.mTouchY - this.mOffsetY) + 0.5f);
        this.mLastX = this.x;
        this.limitRight = (int) (((this.mEdgeRight + this.mFreeformRemoveWidthDrag) - this.mWindowW) + 0.5f);
        this.limitLeft = (int) ((this.mEdgeLeft - this.mFreeformRemoveWidthDrag) + 0.5f);
    }

    public void touchListenerActionMove() throws NumberFormatException {
        this.onActionMove = true;
        this.x = (int) ((this.mTouchX - this.mOffsetX) + 0.5f);
        this.y = (int) ((this.mTouchY - this.mOffsetY) + 0.5f);
        if (this.mIsEnabledEdgeResistance) {
            touchEdgeOverScroll();
        }
        animUpdateListenerInternal(this.x, this.y, 2);
        if (this.mIsExecuteMoveOutAnim) {
            this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
            this.mXVelocity = WaterSlideUtils.clampMag(this.mVelocityTracker.getXVelocity(), this.mMinVelocity, this.mMaxVelocity);
            boolean isPortrait = isPortrait();
            if (VivoFreeformUtil.DEBUG) {
                VSlog.i(TAG, "mXVelocity: " + this.mXVelocity + ", mNeedCheckRotation: " + this.mNeedCheckRotation + ", isPortrait: " + isPortrait());
            }
            if (this.mNeedCheckRotation) {
                if (!isPortrait) {
                    animBlockListenerInternal(Math.abs(this.mXVelocity) > this.mBlockAnimMinVelocity);
                    return;
                } else {
                    animBlockListenerInternal(false);
                    return;
                }
            }
            animBlockListenerInternal(Math.abs(this.mXVelocity) > this.mBlockAnimMinVelocity);
        }
    }

    public void touchListenerActionUp(boolean remove) {
        this.onActionMove = false;
        this.mNeedRemoveFreeform = remove;
        if (this.mVelocityTracker == null) {
            return;
        }
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        this.mXVelocity = WaterSlideUtils.clampMag(this.mVelocityTracker.getXVelocity(), this.mMinVelocity, this.mMaxVelocity);
        this.mYVelocity = WaterSlideUtils.clampMag(this.mVelocityTracker.getYVelocity(), this.mMinVelocity, this.mMaxVelocity);
        this.canEndCallback = true;
        if ((this.mXVelocity * this.mXVelocity) + (this.mYVelocity * this.mYVelocity) > this.mMinEscapeVelocity * this.mMinEscapeVelocity && !remove) {
            if (this.mIsExecuteMoveOutAnim) {
                flingForMoveOutAnim();
            } else {
                fling();
            }
        } else if (this.mIsExecuteMoveOutAnim) {
            if (isInScreenRegion()) {
                animEndListenerInternal(false, false, remove);
            } else if (!isRollbackRegion()) {
                if (this.x >= ((int) (((this.mEdgeRight + this.mFreeformRemoveWidthDrag) - this.mWindowW) + 0.5f))) {
                    cancel();
                    this.mRemoveAnimatorX.setFloatValues(this.x, this.mScreenW + 20);
                    this.mRemoveAnimatorX.start();
                } else if (this.x <= ((int) ((this.mEdgeLeft - this.mFreeformRemoveWidthDrag) + 0.5f))) {
                    cancel();
                    this.mRemoveAnimatorX.setFloatValues(this.x, (-this.mWindowW) - 20);
                    this.mRemoveAnimatorX.start();
                }
            }
        } else if (!rollBackInScreen()) {
            animEndListenerInternal(false, false, remove);
        }
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.recycle();
            this.mVelocityTracker.clear();
            this.mVelocityTracker = null;
        }
        this.isTouchEdgeX = false;
        this.isTouchEdgeY = false;
        this.mActivePointerId = -1;
    }

    public WaterSlideAnimCallbackHelper cancel() {
        boolean animFinished = isAnimFinished();
        this.canEndCallback = false;
        if (this.mFlingX != null && this.mFlingX.isRunning()) {
            this.mFlingX.cancel();
        }
        if (this.mFlingY != null && this.mFlingY.isRunning()) {
            this.mFlingY.cancel();
        }
        if (this.mAnimatorX != null && this.mAnimatorX.isRunning()) {
            this.mAnimatorX.cancel();
        }
        if (this.mAnimatorY != null && this.mAnimatorY.isRunning()) {
            this.mAnimatorY.cancel();
        }
        if (this.mReboundX != null && !this.mReboundX.isFinished()) {
            this.mReboundX.cancel();
        }
        if (this.mReboundY != null && !this.mReboundY.isFinished()) {
            this.mReboundY.cancel();
        }
        if (this.mRemoveAnimatorX != null && this.mRemoveAnimatorX.isRunning()) {
            this.mRemoveAnimatorX.cancel();
        }
        if (!animFinished) {
            animEndListenerInternal(true, false, false);
        }
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.recycle();
            this.mVelocityTracker.clear();
            this.mVelocityTracker = null;
        }
        this.isTouchEdgeX = false;
        this.isTouchEdgeY = false;
        this.canEndCallback = true;
        this.onActionMove = false;
        return this;
    }

    public boolean isWaterSlideRunning() {
        return this.onActionMove || !isAnimFinished();
    }

    private void flingForMoveOutAnim() {
        this.mFlingXEndType = 100;
        this.mValueHolderX.setValue(this.x);
        this.mFlingX = new FlingAnimation(this.mValueHolderX);
        this.mFlingX.setFriction(this.mFriction).setStartVelocity(this.mXVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda0
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$flingForMoveOutAnim$0(dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda1
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$flingForMoveOutAnim$1(dynamicAnimation, z, f, f2);
            }
        });
        this.mValueHolderY.setValue(this.y);
        this.mFlingY = new FlingAnimation(this.mValueHolderY);
        this.mFlingY.setFriction(this.mFriction).setStartVelocity(this.mYVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda2
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$flingForMoveOutAnim$2(dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda3
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$flingForMoveOutAnim$3(dynamicAnimation, z, f, f2);
            }
        });
        this.mFlingX.start();
        this.mFlingY.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingForMoveOutAnim$0(DynamicAnimation animation, float value, float velocity) {
        this.x = (int) (value >= 0.0f ? value + 0.5f : value - 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.mFlingXEndType == 100 && (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f)) || this.x < ((int) (this.mEdgeLeft + 0.5f)))) {
            int flingLength = (int) (Math.abs(WaterSlideUtils.calculateFlingEndValue(0.0f, velocity, 16L, this.mFriction)) + 0.5f);
            if (this.mBlockHangup || flingLength < ((int) (this.mFreeformRemoveWidthFling + 0.5f))) {
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.setFriction(this.mFriction * this.mFrictionFactor);
                }
                if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f))) {
                    this.mReboundX.springBackToEndX(this.x, (int) (((this.mEdgeRight - this.mWindowW) - this.mEdgeSize) + 0.5f), (int) velocity);
                } else if (this.x < ((int) (this.mEdgeLeft + 0.5f))) {
                    this.mReboundX.springBackToEndX(this.x, (int) (this.mEdgeLeft + this.mEdgeSize + 0.5f), (int) velocity);
                }
                this.mReboundX.start(this.mScrollerListenerX);
                this.mFlingXEndType = 101;
            } else if (flingLength >= ((int) (this.mFreeformRemoveWidthFling + 0.5f)) && flingLength < ((int) ((this.mWindowW - this.mFreeformEdgeWidth) + 20.0f + 0.5f))) {
                this.mFlingXEndType = 102;
            } else {
                this.mFlingXEndType = 103;
            }
        }
        if (this.mFlingXEndType == 102) {
            if (this.x < (-((int) (this.mFreeformRemoveWidthFling + this.mFreeformEdgeWidth + 0.5f)))) {
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.cancel();
                }
                if (this.mReboundY != null && !this.mReboundY.isFinished()) {
                    this.mReboundY.forceFinished(true);
                }
                this.mRemoveAnimatorX.setFloatValues(this.x, (-this.mWindowW) - 20);
                this.mRemoveAnimatorX.start();
                return;
            }
            if (this.x > ((int) ((this.mEdgeRight + this.mFreeformRemoveWidthFling) - this.mWindowW))) {
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.cancel();
                }
                if (this.mReboundY != null && !this.mReboundY.isFinished()) {
                    this.mReboundY.forceFinished(true);
                }
                this.mRemoveAnimatorX.setFloatValues(this.x, this.mScreenW + 20);
                this.mRemoveAnimatorX.start();
                return;
            }
            return;
        }
        if (this.mFlingXEndType == 103) {
            if (this.x < ((int) (((-this.mWindowW) - 20) + 0.5f)) || this.x > ((int) (this.mScreenW + 20 + 0.5f))) {
                animation.cancel();
                if (this.mFlingY != null && this.mFlingY.isRunning()) {
                    this.mFlingY.cancel();
                }
                if (this.mReboundY != null && !this.mReboundY.isFinished()) {
                    this.mReboundY.forceFinished(true);
                }
                animEndListenerInternal(true, true, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingForMoveOutAnim$1(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingForMoveOutAnim$2(DynamicAnimation animation, float value, float velocity) {
        this.y = (int) (value + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.y <= ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
                animation.cancel();
                if (this.mFlingX != null && this.mFlingX.isRunning()) {
                    this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
                }
                this.mReboundY.springBackToEndY(this.y, (int) (this.mEdgeTop + this.mEdgeSize + 0.5f), (int) velocity);
                this.mReboundY.start(this.mScrollerListenerY);
                return;
            }
            return;
        }
        animation.cancel();
        if (this.mFlingX != null && this.mFlingX.isRunning()) {
            this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
        }
        this.mReboundY.springBackToEndY(this.y, (int) (((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f), (int) velocity);
        this.mReboundY.start(this.mScrollerListenerY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingForMoveOutAnim$3(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, false, false);
        }
    }

    private void fling() {
        this.mValueHolderX.setValue(this.x);
        this.mFlingX = new FlingAnimation(this.mValueHolderX);
        this.mFlingX.setFriction(this.mFriction).setStartVelocity(this.mXVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda7
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$fling$4(dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda8
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$fling$5(dynamicAnimation, z, f, f2);
            }
        });
        this.mValueHolderY.setValue(this.y);
        this.mFlingY = new FlingAnimation(this.mValueHolderY);
        this.mFlingY.setFriction(this.mFriction).setStartVelocity(this.mYVelocity).addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda9
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                this.f$0.lambda$fling$6(dynamicAnimation, f, f2);
            }
        }).addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda10
            @Override // vivo.app.springkit.google.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.f$0.lambda$fling$7(dynamicAnimation, z, f, f2);
            }
        });
        this.mFlingX.start();
        this.mFlingY.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$4(DynamicAnimation animation, float value, float velocity) {
        this.x = (int) (value + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f))) {
            animation.cancel();
            if (this.mFlingY != null && this.mFlingY.isRunning()) {
                this.mFlingY.setFriction(this.mFriction * this.mFrictionFactor);
            }
            this.mReboundX.springBackToEndX(this.x, (int) (((this.mEdgeRight - this.mWindowW) - this.mEdgeSize) + 0.5f), (int) velocity);
            this.mReboundX.start(this.mScrollerListenerX);
            return;
        }
        if (value < ((int) (this.mEdgeLeft + 0.5f))) {
            animation.cancel();
            if (this.mFlingY != null && this.mFlingY.isRunning()) {
                this.mFlingY.setFriction(this.mFriction * this.mFrictionFactor);
            }
            this.mReboundX.springBackToEndX(this.x, (int) (this.mEdgeLeft + this.mEdgeSize + 0.5f), (int) velocity);
            this.mReboundX.start(this.mScrollerListenerX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$5(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$6(DynamicAnimation animation, float value, float velocity) {
        this.y = (int) (value + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
        if (this.y <= ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
                animation.cancel();
                if (this.mFlingX != null && this.mFlingX.isRunning()) {
                    this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
                }
                this.mReboundY.springBackToEndY(this.y, (int) (this.mEdgeTop + this.mEdgeSize + 0.5f), (int) velocity);
                this.mReboundY.start(this.mScrollerListenerY);
                return;
            }
            return;
        }
        animation.cancel();
        if (this.mFlingX != null && this.mFlingX.isRunning()) {
            this.mFlingX.setFriction(this.mFriction * this.mFrictionFactor);
        }
        this.mReboundY.springBackToEndY(this.y, (int) (((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f), (int) velocity);
        this.mReboundY.start(this.mScrollerListenerY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fling$7(DynamicAnimation animation, boolean canceled, float value, float velocity) {
        if (!canceled && isAnimFinished() && this.canEndCallback) {
            animEndListenerInternal(false, false, false);
        }
    }

    private boolean rollBackInScreen() {
        if (isInScreenRegion()) {
            return false;
        }
        if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f))) {
            this.mAnimatorX.setFloatValues(this.x, ((this.mEdgeRight - this.mWindowW) - this.mEdgeSize) + 0.5f);
            if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
                this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
                this.mAnimatorX.start();
                this.mAnimatorY.start();
            } else {
                this.mAnimatorX.start();
            }
        } else if (this.x < ((int) (this.mEdgeLeft + 0.5f))) {
            this.mAnimatorX.setFloatValues(this.x, this.mEdgeLeft + this.mEdgeSize + 0.5f);
            if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
                this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
                this.mAnimatorX.start();
                this.mAnimatorY.start();
            } else {
                this.mAnimatorX.start();
            }
        }
        if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
            this.mAnimatorY.start();
        } else if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
            this.mAnimatorY.setFloatValues(this.y, this.mEdgeTop + this.mEdgeSize + 0.5f);
            this.mAnimatorY.start();
        }
        return true;
    }

    private boolean isInScreenRegion() {
        return this.x >= ((int) (this.mEdgeLeft + 0.5f)) && this.x <= ((int) ((this.mEdgeRight - ((float) this.mWindowW)) + 0.5f)) && this.y >= ((int) (this.mEdgeTop + 0.5f)) && this.y <= ((int) ((this.mEdgeBottom - ((float) this.mWindowH)) + 0.5f));
    }

    private boolean isRollbackRegion() {
        if (this.x > ((int) ((this.mEdgeRight - this.mWindowW) + 0.5f))) {
            if (this.mBlockHangup || this.x < ((int) (((this.mEdgeRight + this.mFreeformRemoveWidthDrag) - this.mWindowW) + 0.5f))) {
                this.mAnimatorX.setFloatValues(this.x, ((this.mEdgeRight - this.mWindowW) - this.mEdgeSize) + 0.5f);
                if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
                    this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
                    this.mAnimatorX.start();
                    this.mAnimatorY.start();
                } else if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
                    this.mAnimatorY.setFloatValues(this.y, this.mEdgeTop + this.mEdgeSize + 0.5f);
                    this.mAnimatorX.start();
                    this.mAnimatorY.start();
                } else {
                    this.mAnimatorX.start();
                }
                return true;
            }
        } else if (this.x < ((int) (this.mEdgeLeft + 0.5f)) && (this.mBlockHangup || this.x > ((int) ((this.mEdgeLeft - this.mFreeformRemoveWidthDrag) + 0.5f)))) {
            this.mAnimatorX.setFloatValues(this.x, this.mEdgeLeft + this.mEdgeSize + 0.5f);
            if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
                this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
                this.mAnimatorX.start();
                this.mAnimatorY.start();
            } else if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
                this.mAnimatorY.setFloatValues(this.y, this.mEdgeTop + this.mEdgeSize + 0.5f);
                this.mAnimatorX.start();
                this.mAnimatorY.start();
            } else {
                this.mAnimatorX.start();
            }
            return true;
        }
        if (this.y > ((int) ((this.mEdgeBottom - this.mWindowH) + 0.5f))) {
            this.mAnimatorY.setFloatValues(this.y, ((this.mEdgeBottom - this.mWindowH) - this.mEdgeSize) + 0.5f);
            this.mAnimatorY.start();
        } else if (this.y < ((int) (this.mEdgeTop + 0.5f))) {
            this.mAnimatorY.setFloatValues(this.y, this.mEdgeTop + this.mEdgeSize + 0.5f);
            this.mAnimatorY.start();
        }
        return this.mBlockHangup;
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
        this.mMinEscapeVelocity = 1000.0f;
        this.mMaxVelocity = WaterSlideUtils.calculateMaxVelocity(this.mWindowW, this.mWindowW);
        this.mMinVelocity = WaterSlideUtils.calculateMinVelocity(this.mWindowW, this.mWindowW);
    }

    private void initAnimation() {
        this.mValueHolderX = new FloatValueHolder();
        this.mValueHolderY = new FloatValueHolder();
        this.mReboundX = new ReboundOverScroller(this.mContext);
        this.mReboundX.setFriction(this.mFriction);
        this.mScrollerListenerX = new ScrollerListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.2
            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void update() {
                WaterSlideAnimCallbackHelper.this.x = WaterSlideAnimCallbackHelper.this.mReboundX.getCurrX();
                WaterSlideAnimCallbackHelper.this.animUpdateListenerInternal(WaterSlideAnimCallbackHelper.this.x, WaterSlideAnimCallbackHelper.this.y, 1);
            }

            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void stop() {
                if (WaterSlideAnimCallbackHelper.this.mFlingY != null && WaterSlideAnimCallbackHelper.this.mFlingY.isRunning()) {
                    WaterSlideAnimCallbackHelper.this.mFlingY.cancel();
                }
                if (WaterSlideAnimCallbackHelper.this.isAnimFinished() && WaterSlideAnimCallbackHelper.this.canEndCallback) {
                    WaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, false, false);
                }
            }
        };
        this.mReboundY = new ReboundOverScroller(this.mContext);
        this.mReboundY.setFriction(this.mFriction);
        this.mScrollerListenerY = new ScrollerListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.3
            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void update() {
                WaterSlideAnimCallbackHelper.this.y = WaterSlideAnimCallbackHelper.this.mReboundY.getCurrY();
                WaterSlideAnimCallbackHelper.this.animUpdateListenerInternal(WaterSlideAnimCallbackHelper.this.x, WaterSlideAnimCallbackHelper.this.y, 1);
            }

            @Override // vivo.app.springkit.scorller.ScrollerListener
            public void stop() {
                if (WaterSlideAnimCallbackHelper.this.mFlingX != null && WaterSlideAnimCallbackHelper.this.mFlingX.isRunning()) {
                    WaterSlideAnimCallbackHelper.this.mFlingX.cancel();
                }
                if (WaterSlideAnimCallbackHelper.this.isAnimFinished() && WaterSlideAnimCallbackHelper.this.canEndCallback) {
                    WaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, false, false);
                }
            }
        };
        this.mAnimatorX = new ValueAnimator();
        this.mAnimatorX.setDuration(350L);
        this.mAnimatorX.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        this.mAnimatorX.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$initAnimation$8(valueAnimator);
            }
        });
        this.mAnimatorX.addListener(new Animator.AnimatorListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (WaterSlideAnimCallbackHelper.this.isAnimFinished() && WaterSlideAnimCallbackHelper.this.canEndCallback) {
                    WaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, false, WaterSlideAnimCallbackHelper.this.mNeedRemoveFreeform);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        this.mAnimatorY = new ValueAnimator();
        this.mAnimatorY.setDuration(350L);
        this.mAnimatorY.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        this.mAnimatorY.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$initAnimation$9(valueAnimator);
            }
        });
        this.mAnimatorY.addListener(new Animator.AnimatorListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (WaterSlideAnimCallbackHelper.this.isAnimFinished() && WaterSlideAnimCallbackHelper.this.canEndCallback) {
                    WaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, false, WaterSlideAnimCallbackHelper.this.mNeedRemoveFreeform);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        this.mRemoveAnimatorX = new ValueAnimator();
        this.mRemoveAnimatorX.setDuration(200L);
        this.mRemoveAnimatorX.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
        this.mRemoveAnimatorX.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$initAnimation$10(valueAnimator);
            }
        });
        this.mRemoveAnimatorX.addListener(new Animator.AnimatorListener() { // from class: vivo.app.springkit.waterslide.WaterSlideAnimCallbackHelper.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (WaterSlideAnimCallbackHelper.this.canEndCallback) {
                    WaterSlideAnimCallbackHelper.this.animEndListenerInternal(false, true, WaterSlideAnimCallbackHelper.this.mNeedRemoveFreeform);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$8(ValueAnimator animation) {
        this.x = (int) (((Float) animation.getAnimatedValue()).floatValue() + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$9(ValueAnimator animation) {
        this.y = (int) (((Float) animation.getAnimatedValue()).floatValue() + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$10(ValueAnimator animation) {
        this.x = (int) (((Float) animation.getAnimatedValue()).floatValue() + 0.5f);
        animUpdateListenerInternal(this.x, this.y, 1);
    }

    private void touchEdgeOverScroll() throws NumberFormatException {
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

    private void overScroll(float curPos, float initPos, int direction) throws NumberFormatException {
        float maxDis;
        if (curPos == initPos) {
            return;
        }
        float dis = curPos - initPos;
        if (direction == 0) {
            maxDis = Math.abs(initPos - this.mEdgeLeft);
        } else if (direction == 1) {
            maxDis = Math.abs(initPos - this.mEdgeRight);
        } else if (direction == 2) {
            maxDis = Math.abs(initPos - this.mEdgeTop);
        } else {
            float maxDis2 = this.mEdgeBottom;
            maxDis = Math.abs(initPos - maxDis2);
        }
        if (maxDis == 0.0f) {
            return;
        }
        float minDamping = Float.parseFloat(SystemProperties.get("persist.debug.test_drag_min_damping", "1.5f"));
        VSlog.d(TAG, "minDamping: " + minDamping);
        float damping = (((float) Math.pow(Math.abs(dis) / maxDis, 2.0d)) * 0.0f) + minDamping;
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
        return (this.mFlingX == null || !this.mFlingX.isRunning()) && (this.mFlingY == null || !this.mFlingY.isRunning()) && ((this.mReboundX == null || this.mReboundX.isFinished()) && ((this.mReboundY == null || this.mReboundY.isFinished()) && ((this.mAnimatorX == null || !this.mAnimatorX.isRunning()) && (this.mAnimatorY == null || !this.mAnimatorY.isRunning()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animEndListenerInternal(boolean canceled, boolean needMoveOutAnim, boolean needRemoveFreeform) {
        for (int i = 0; i < this.mEndListeners.size(); i++) {
            if (this.mEndListeners.get(i) != null) {
                this.mEndListeners.get(i).onEnd(canceled, needMoveOutAnim, needRemoveFreeform);
            }
        }
        WaterSlideUtils.removeNullEntries(this.mEndListeners);
        this.canEndCallback = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animUpdateListenerInternal(int x, int y, int type) {
        if (this.mIsExecuteMoveOutAnim && ((x >= this.limitRight && this.mLastX < this.limitRight) || (x <= this.limitLeft && this.mLastX > this.limitLeft))) {
            animTriggerVibratorInternal();
        }
        this.mLastX = x;
        for (int i = 0; i < this.mUpdateListeners.size(); i++) {
            if (this.mUpdateListeners.get(i) != null) {
                if (this.isImeWindowOpened) {
                    if (y > ((int) (this.mEdgeBottom - this.mWindowH))) {
                        if (((int) (this.mEdgeBottom - this.mWindowH)) < this.mEdgeTop) {
                            this.mUpdateListeners.get(i).onUpdate(x, (int) this.mEdgeTop, type);
                        } else {
                            this.mUpdateListeners.get(i).onUpdate(x, (int) (this.mEdgeBottom - this.mWindowH), type);
                        }
                    } else if (y < ((int) this.mEdgeTop)) {
                        this.mUpdateListeners.get(i).onUpdate(x, (int) this.mEdgeTop, type);
                    } else {
                        this.mUpdateListeners.get(i).onUpdate(x, y, type);
                    }
                } else {
                    this.mUpdateListeners.get(i).onUpdate(x, y, type);
                }
            }
        }
        WaterSlideUtils.removeNullEntries(this.mUpdateListeners);
    }

    private void animBlockListenerInternal(boolean blockSplitHintArea) {
        for (int i = 0; i < this.mUpdateListeners.size(); i++) {
            if (this.mUpdateListeners.get(i) != null) {
                this.mUpdateListeners.get(i).setBlockSplitHintArea(blockSplitHintArea);
            }
        }
    }

    private void animTriggerVibratorInternal() {
        if (this.mBlockHangup) {
            return;
        }
        for (int i = 0; i < this.mUpdateListeners.size(); i++) {
            if (this.mUpdateListeners.get(i) != null) {
                this.mUpdateListeners.get(i).triggerVibrator();
            }
        }
    }

    public void isBlockHangUp(boolean blockHangup) {
        this.mBlockHangup = blockHangup;
    }
}
