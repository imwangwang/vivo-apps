package android.widget;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.gnss.GnssSignalType;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import com.vivo.perf.bigdata.IVivoPerfBigdata;
import vivo.app.springkit.utils.VivoUtils;
import vivo.util.FlingEstimateUtils;
import vivo.util.Spring;
import vivo.util.SpringConfig;

/* loaded from: classes4.dex */
public class FlingOverScroller {
    private static final int DEFAULT_DURATION = 250;
    private static final int FLING_MODE = 1;
    protected static final float PYSICAL_SCROLL_LOW_FRICTION = 2.0f;
    protected static final float PYSICAL_SCROLL_UP_FRICTION = 10.0f;
    protected static final float PYSICAL_SCROLL_VELOCITY_LOW_THRESHOLD = 600.0f;
    protected static final float PYSICAL_SCROLL_VELOCITY_UP_THRESHOLD = 1200.0f;
    private static final int SCROLL_MODE = 0;
    private static final String TAG = "FlingOverScroller";
    private static IVivoScrollView mVivoScrollView;
    private Context mContext;
    private final boolean mFlywheel;
    private int mFlywheelCountX;
    private int mFlywheelCountY;
    private Interpolator mInterpolator;
    private boolean mIsIgnoreView;
    private long mLastFlingTime;
    private int mMode;
    protected String mPkgName;
    private final SplineOverScroller mScrollerX;
    private final SplineOverScroller mScrollerY;
    private IVivoOverScrollerListener mVivoOverScrollerListener;
    protected long tempLastTimestamp;
    protected int tempLogCounter;
    protected long tempTimestamp;
    protected static boolean FLING_LINEAR_FRICTION_ENABLE = SystemProperties.getBoolean("persist.debug.linear_friction_enable", true);
    protected static boolean FLING_DELTA_TIME_ENABLE = SystemProperties.getBoolean("persist.debug.delta_time_enable", true);
    private static boolean sEnableThresholdVelocity = false;
    private static boolean sEnableFlywheel = true;
    private static int mDeltaTime = 16;

    public FlingOverScroller(Context context) {
        this(context, null);
    }

    public FlingOverScroller(Context context, Interpolator interpolator) {
        this(context, interpolator, sEnableFlywheel);
    }

    public FlingOverScroller(Context context, Interpolator interpolator, boolean flywheel) {
        this.mLastFlingTime = 0L;
        this.mFlywheelCountX = 1;
        this.mFlywheelCountY = 1;
        this.mIsIgnoreView = false;
        this.tempLogCounter = 0;
        this.tempTimestamp = 0L;
        this.tempLastTimestamp = 0L;
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mContext = context;
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        VivoSystemFrameworkFactory vsfFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vsfFactory != null) {
            mVivoScrollView = vsfFactory.createVivoScrollView(context);
        }
        this.mPkgName = context.getPackageName();
        if (this.mPkgName.equals("android") || this.mPkgName.contains("com.bbk.launcher2") || this.mPkgName.contains("com.android.systemui")) {
            this.mIsIgnoreView = true;
        }
        SplineOverScroller.initFromContext(context);
    }

    @Deprecated
    public FlingOverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY) {
        this(context, interpolator, sEnableFlywheel);
    }

    public void registerScrollerListener(Object vivoOverScrollerListener) {
        this.mVivoOverScrollerListener = (IVivoOverScrollerListener) vivoOverScrollerListener;
    }

    @Deprecated
    public FlingOverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY, boolean flywheel) {
        this(context, interpolator, flywheel);
    }

    void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public final void setFriction(float friction) {
        this.mScrollerX.setFriction(friction);
        this.mScrollerY.setFriction(friction);
    }

    public final boolean isFinished() {
        return this.mScrollerX.mFinished && this.mScrollerY.mFinished;
    }

    public final void forceFinished(boolean finished) {
        SplineOverScroller splineOverScroller = this.mScrollerX;
        this.mScrollerY.mFinished = finished;
        splineOverScroller.mFinished = finished;
        if (mVivoScrollView != null && finished && this.mMode == 1) {
            mVivoScrollView.setFlingFlagEnd();
        }
    }

    public final int getCurrX() {
        return this.mScrollerX.mCurrentPosition;
    }

    public final void setCurrX(int x) {
        this.mScrollerX.mCurrentPosition = x;
    }

    public final int getCurrY() {
        if (OverScroller.DEBUG_PHYSICAL) {
            VLog.d(TAG, "getCurrY=" + this.mScrollerY.mCurrentPosition);
        }
        return this.mScrollerY.mCurrentPosition;
    }

    public final void setCurrY(int y) {
        this.mScrollerY.mCurrentPosition = y;
    }

    public float getCurrVelocity() {
        return (float) Math.hypot(this.mScrollerX.mCurrVelocity, this.mScrollerY.mCurrVelocity);
    }

    public final int getStartX() {
        return this.mScrollerX.mStart;
    }

    public final int getStartY() {
        return this.mScrollerY.mStart;
    }

    public final int getFinalX() {
        return this.mScrollerX.mFinal;
    }

    public final int getFinalY() {
        return this.mScrollerY.mFinal;
    }

    @Deprecated
    public final int getDuration() {
        return Math.max(this.mScrollerX.mDuration, this.mScrollerY.mDuration);
    }

    @Deprecated
    public void extendDuration(int extend) {
        this.mScrollerX.extendDuration(extend);
        this.mScrollerY.extendDuration(extend);
    }

    @Deprecated
    public void setFinalX(int newX) {
        this.mScrollerX.setFinalPosition(newX);
    }

    @Deprecated
    public void setFinalY(int newY) {
        this.mScrollerY.setFinalPosition(newY);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean computeScrollOffset() {
        if (isFinished()) {
            if (mVivoScrollView != null && this.mMode == 1) {
                mVivoScrollView.setFlingFlagEnd();
                return false;
            }
            return false;
        }
        if (OverScroller.DEBUG_PHYSICAL) {
            VLog.d(TAG, "fling computeScrollOffset mMode=" + this.mMode);
        }
        switch (this.mMode) {
            case 0:
                long time = AnimationUtils.currentAnimationTimeMillis();
                long elapsedTime = time - this.mScrollerX.mStartTime;
                int duration = this.mScrollerX.mDuration;
                if (elapsedTime < duration) {
                    float q = this.mInterpolator.getInterpolation(elapsedTime / duration);
                    this.mScrollerX.updateScroll(q);
                    this.mScrollerY.updateScroll(q);
                } else {
                    abortAnimation();
                }
                return true;
            case 1:
                if (this.mVivoOverScrollerListener != null) {
                    this.mVivoOverScrollerListener.onFling(getCurrVelocity());
                }
                if (!this.mScrollerX.mFinished && !this.mScrollerX.update() && !this.mScrollerX.continueWhenFinished()) {
                    this.mScrollerX.finish();
                }
                if (!this.mScrollerY.mFinished && !this.mScrollerY.update() && !this.mScrollerY.continueWhenFinished()) {
                    this.mScrollerY.finish();
                }
                if (mVivoScrollView != null && isFinished()) {
                    mVivoScrollView.setFlingFlagEnd();
                }
                return true;
            default:
                return true;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        startScroll(startX, startY, dx, dy, 250);
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        if (!this.mIsIgnoreView) {
            long timestamp = SystemClock.elapsedRealtime();
            if (timestamp - this.tempTimestamp > 5000) {
                this.tempLogCounter++;
                this.tempTimestamp = 0L;
                if (this.tempLogCounter > 19) {
                    if (timestamp - this.tempLastTimestamp < 5000) {
                        this.tempTimestamp = timestamp;
                        VLog.d(TAG, this.mPkgName + " more...");
                    }
                    this.tempLogCounter = 0;
                }
                this.tempLastTimestamp = timestamp;
                StringBuilder strBuilder = new StringBuilder();
                strBuilder.append(this.mPkgName + " (startScroll: ");
                if (dx == 0 && dy == 0) {
                    strBuilder.append("null");
                } else {
                    if (dx != 0) {
                        strBuilder.append("fromX ").append(startX).append(" +X ").append(dx).append(". ");
                    }
                    if (dy != 0) {
                        strBuilder.append("fromY ").append(startY).append(" +Y ").append(dy);
                    }
                }
                strBuilder.append(NavigationBarInflaterView.KEY_CODE_END);
                VLog.d(TAG, strBuilder.toString());
            }
        }
        this.mMode = 0;
        this.mScrollerX.startScroll(startX, dx, duration);
        this.mScrollerY.startScroll(startY, dy, duration);
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        this.mMode = 1;
        if (!this.mIsIgnoreView) {
            StringBuilder strBuilder = new StringBuilder();
            strBuilder.append(this.mPkgName + " (springBack: ");
            strBuilder.append("startX:").append(startX).append(", minX: ").append(minX).append(", maxX: ").append(maxX).append(". ");
            strBuilder.append("startY:").append(startY).append(", minY: ").append(minY).append(", maxY: ").append(maxY);
            strBuilder.append(NavigationBarInflaterView.KEY_CODE_END);
            VLog.d(TAG, strBuilder.toString());
        }
        boolean spingbackX = this.mScrollerX.springback(startX, minX, maxX);
        boolean spingbackY = this.mScrollerY.springback(startY, minY, maxY);
        return spingbackX || spingbackY;
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, 0, 0);
        if (this.mVivoOverScrollerListener != null) {
            this.mVivoOverScrollerListener.onFlingStart();
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        float friction;
        int velocityX2 = velocityX;
        int velocityY2 = velocityY;
        if (!this.mIsIgnoreView) {
            StringBuilder strBuilder = new StringBuilder();
            strBuilder.append(this.mPkgName + " (fling: ");
            if (velocityY2 == 0 && velocityX2 == 0) {
                strBuilder.append("null");
            } else {
                if (velocityX2 != 0) {
                    strBuilder.append("startX:").append(startX).append(", velX: ").append(velocityX2).append(". ");
                }
                if (velocityY2 != 0) {
                    strBuilder.append("startY:").append(startY).append(", velY: ").append(velocityY2);
                }
            }
            strBuilder.append(NavigationBarInflaterView.KEY_CODE_END);
            VLog.d(TAG, strBuilder.toString());
        }
        long current = System.currentTimeMillis();
        if (this.mFlywheel) {
            float oldVelocityX = this.mScrollerX.mCurrVelocity;
            float oldVelocityY = this.mScrollerY.mCurrVelocity;
            if (Math.abs(current - this.mLastFlingTime) <= 700) {
                velocityX2 = flywheelCalculation(this.mFlywheelCountX, oldVelocityX, velocityX2, GnssSignalType.CODE_TYPE_X);
                velocityY2 = flywheelCalculation(this.mFlywheelCountY, oldVelocityY, velocityY2, GnssSignalType.CODE_TYPE_Y);
            } else {
                this.mFlywheelCountX = 1;
                this.mFlywheelCountY = 1;
                if (OverScroller.DEBUG_PHYSICAL) {
                    VLog.d(TAG, "> sMaxWheelFlingInterval mFlywheelCountX/Y = 1!");
                }
            }
        }
        this.mLastFlingTime = current;
        int velocityX3 = thresholdVelocity(velocityX2);
        int velocityY3 = thresholdVelocity(velocityY2);
        if (OverScroller.DEBUG_PHYSICAL) {
            VLog.d(TAG, "mFlywheelCountX=" + this.mFlywheelCountX + " ,velocityX=" + velocityX3);
            VLog.d(TAG, "mFlywheelCountY=" + this.mFlywheelCountY + " ,velocityY=" + velocityY3);
        }
        if (mVivoScrollView != null) {
            mVivoScrollView.setFlingFlagStart();
        }
        this.mMode = 1;
        mDeltaTime = getDeltaCurrTime();
        this.mScrollerX.fling(startX, velocityX3, minX, maxX, overX);
        this.mScrollerY.fling(startY, velocityY3, minY, maxY, overY);
        float velocityK = 0.013333334f;
        if (0.013333334f < 0.0f) {
            velocityK = -0.013333334f;
        }
        float flingV = this.mScrollerY.mCurrVelocity;
        if (flingV < 0.0f) {
            flingV = -flingV;
        }
        if (flingV > PYSICAL_SCROLL_VELOCITY_UP_THRESHOLD) {
            friction = 2.0f;
        } else if (flingV < 600.0f) {
            friction = 10.0f;
        } else {
            friction = ((PYSICAL_SCROLL_VELOCITY_UP_THRESHOLD - flingV) * velocityK) + 2.0f;
        }
        this.mScrollerY.setFriction(friction);
    }

    private int flywheelCalculation(int flywheelCount, float oldVelocity, int velocity, String mode) {
        int flywheelCount2;
        if (OverScroller.DEBUG_PHYSICAL) {
            VLog.d(TAG, mode + "-> " + Math.abs(oldVelocity) + " >2300:" + (Math.abs(oldVelocity) > 2300.0f) + "-> " + Math.abs(velocity) + " >12000:" + (Math.abs(velocity) > 12000));
        }
        if (Math.signum(velocity) != Math.signum(oldVelocity)) {
            flywheelCount2 = 1;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(TAG, "Signum mFlywheelCount" + mode + " = 1!");
            }
        } else if (Math.abs(oldVelocity) > 2300.0f && Math.abs(velocity) > 12000) {
            flywheelCount2 = flywheelCount + 1;
            velocity = (int) (velocity + oldVelocity);
            switch (flywheelCount2) {
                case 8:
                    velocity = (int) (velocity * 1.5f);
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    velocity = (int) (velocity * 2.0f);
                    break;
            }
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(TAG, "Satisfied mFlywheelCount" + mode + " = " + flywheelCount2 + "!");
            }
        } else {
            flywheelCount2 = 1;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(TAG, "Unsatisfied mFlywheelCount" + mode + " = 1!");
            }
        }
        if (mode.equals(GnssSignalType.CODE_TYPE_X)) {
            this.mFlywheelCountX = flywheelCount2;
        } else if (mode.equals(GnssSignalType.CODE_TYPE_Y)) {
            this.mFlywheelCountY = flywheelCount2;
        }
        return velocity;
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        if (!this.mIsIgnoreView) {
            VLog.d(TAG, this.mPkgName + " horizontalEdgeReached : startX:" + startX + " , finalX:" + finalX + " , overX:" + overX);
        }
        this.mScrollerX.notifyEdgeReached(startX, finalX, overX);
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        if (!this.mIsIgnoreView) {
            VLog.d(TAG, this.mPkgName + " verticalEdgeReached : startY:" + startY + " , finalY:" + finalY + " , overY:" + overY);
        }
        this.mScrollerY.notifyEdgeReached(startY, finalY, overY);
    }

    public boolean isOverScrolled() {
        return ((this.mScrollerX.mFinished || this.mScrollerX.mState == 0) && (this.mScrollerY.mFinished || this.mScrollerY.mState == 0)) ? false : true;
    }

    public void abortAnimation() {
        if (OverScroller.DEBUG_PHYSICAL && !this.mIsIgnoreView) {
            VLog.d(TAG, this.mPkgName + " abortAnimation");
        }
        if (mVivoScrollView != null && this.mMode == 1) {
            mVivoScrollView.setFlingFlagEnd();
        }
        this.mScrollerX.finish();
        this.mScrollerY.finish();
    }

    public int timePassed() {
        long time = AnimationUtils.currentAnimationTimeMillis();
        long startTime = Math.min(this.mScrollerX.mStartTime, this.mScrollerY.mStartTime);
        return (int) (time - startTime);
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        int dx = this.mScrollerX.mFinal - this.mScrollerX.mStart;
        int dy = this.mScrollerY.mFinal - this.mScrollerY.mStart;
        return !isFinished() && Math.signum(xvel) == Math.signum((float) dx) && Math.signum(yvel) == Math.signum((float) dy);
    }

    private int thresholdVelocity(int velocity) {
        if (sEnableThresholdVelocity && Math.abs(velocity) > 180000) {
            return ((int) Math.signum(velocity)) * 180000;
        }
        return velocity;
    }

    private int getDeltaCurrTime() {
        Context context = this.mContext;
        if (context == null) {
            return 16;
        }
        int rate = VivoUtils.getRefreshRate(context);
        if (OverScroller.DEBUG_PHYSICAL) {
            VLog.d(TAG, "getDeltaCurrTime rate = " + rate);
        }
        switch (rate) {
            case 30:
                break;
            case 60:
                break;
            case 72:
                break;
            case 90:
                break;
            case 120:
                break;
            case 144:
                break;
        }
        return 16;
    }

    static class SplineOverScroller {
        private static final int BALLISTIC = 2;
        private static final int CUBIC = 1;
        private static final float END_TENSION = 1.0f;
        private static final float GRAVITY = 2000.0f;
        private static final float INFLEXION = 0.35f;
        private static final int NB_SAMPLES = 100;
        private static final float P1 = 0.175f;
        private static final float P2 = 0.35000002f;
        private static final int SPLINE = 0;
        private static final float START_TENSION = 0.5f;
        private Context mContext;
        private float mCurrVelocity;
        private int mCurrentPosition;
        private float mDeceleration;
        private double mDeltaCurrTimeNanos;
        private int mDuration;
        private int mFinal;
        private boolean mFinished;
        private long mLastCurrTimeNanos;
        private int mOver;
        private float mPhysicalCoeff;
        private int mSplineDistance;
        private int mSplineDuration;
        private int mStart;
        private long mStartTime;
        private long mStartTimeNanos;
        private int mVelocity;
        private IVivoPerfBigdata mVivoPerfBigdata;
        private static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        private static final float[] SPLINE_POSITION = new float[101];
        private static final float[] SPLINE_TIME = new float[101];
        private static SpringConfig mFlingConfig = new SpringConfig(0.0d, 2.0d);
        private static double SPEED_SCALE = 1.0d;
        private static double startVelForLinearFri = 2000.0d;
        private static double K = -6.0E-4d;
        private long mDeltaCurrTime = 0;
        private long mLastDeltaCurrTime = 0;
        private long mLastCurrTime = 0;
        private float mFlingFriction = ViewConfiguration.getScrollFriction();
        private int mState = 0;
        private boolean mIsScrolling = false;
        private int mFlingMaxRange = Integer.MAX_VALUE;
        private int mFlingMinRange = 0;
        private SpringConfig mTempFlingConfig = new SpringConfig(0.0d, 2.0d);
        private FrameworkAdapterFactory mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        private AbsBoostFwkAdapter mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        private Spring mSpring = new Spring();
        private FlingEstimateUtils mFlingEstimateUtils = new FlingEstimateUtils();

        static {
            float f;
            float x;
            float f2;
            float coef;
            float y;
            float coef2;
            float x_min = 0.0f;
            float y_min = 0.0f;
            for (int i = 0; i < 100; i++) {
                float alpha = i / 100.0f;
                float x_max = 1.0f;
                while (true) {
                    f = 2.0f;
                    x = ((x_max - x_min) / 2.0f) + x_min;
                    f2 = 3.0f;
                    coef = x * 3.0f * (1.0f - x);
                    float tx = ((((1.0f - x) * P1) + (x * P2)) * coef) + (x * x * x);
                    if (Math.abs(tx - alpha) < 1.0E-5d) {
                        break;
                    } else if (tx > alpha) {
                        x_max = x;
                    } else {
                        x_min = x;
                    }
                }
                SPLINE_POSITION[i] = ((((1.0f - x) * 0.5f) + x) * coef) + (x * x * x);
                float y_max = 1.0f;
                while (true) {
                    y = ((y_max - y_min) / f) + y_min;
                    coef2 = y * f2 * (1.0f - y);
                    float dy = ((((1.0f - y) * 0.5f) + y) * coef2) + (y * y * y);
                    if (Math.abs(dy - alpha) < 1.0E-5d) {
                        break;
                    }
                    if (dy > alpha) {
                        y_max = y;
                        f = 2.0f;
                        f2 = 3.0f;
                    } else {
                        y_min = y;
                        f = 2.0f;
                        f2 = 3.0f;
                    }
                }
                SPLINE_TIME[i] = (coef2 * (((1.0f - y) * P1) + (P2 * y))) + (y * y * y);
            }
            float[] fArr = SPLINE_POSITION;
            SPLINE_TIME[100] = 1.0f;
            fArr[100] = 1.0f;
        }

        static void initFromContext(Context context) {
            Resources res = context.getResources();
            VLog.d(FlingOverScroller.TAG, "friction=2.0 , startVelForLinearFri=" + startVelForLinearFri + " , K=" + K + " , linear_friction_enable=" + FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE);
            SPEED_SCALE = res.getInteger(50987045) / 100.0f;
            FlingOverScroller.sEnableThresholdVelocity = true;
            mFlingConfig = new SpringConfig(0.0d, 2.0f);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "mFlingConfig = " + mFlingConfig.friction + " , isEnableThresholdVelocity=" + FlingOverScroller.sEnableThresholdVelocity);
            }
        }

        void setFriction(float friction) {
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "setFriction = " + friction);
            }
            this.mFlingFriction = friction;
        }

        SplineOverScroller(Context context) {
            this.mContext = context;
            this.mSpring.setRestDisplacementThreshold(5.0d);
            this.mSpring.setRestSpeedThreshold(25.0d);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "RestDisplacementThreshold = " + this.mSpring.getRestDisplacementThreshold() + ", getRestSpeedThreshold = " + this.mSpring.getRestSpeedThreshold());
            }
            this.mFinished = true;
            float ppi = context.getResources().getDisplayMetrics().density * 160.0f;
            this.mPhysicalCoeff = 386.0878f * ppi * 0.84f;
            VivoSystemFrameworkFactory factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
            if (factory != null) {
                this.mVivoPerfBigdata = factory.createVivoPerfBigdata();
            }
            if (this.mboostfwkAdapter != null) {
                this.mboostfwkAdapter.initScrollScenario(1, 2, this.mContext, this);
            }
        }

        void updateScroll(float q) {
            this.mCurrentPosition = this.mStart + Math.round((this.mFinal - this.mStart) * q);
        }

        private static float getDeceleration(int velocity) {
            if (velocity > 0) {
                return -2000.0f;
            }
            return GRAVITY;
        }

        private void adjustDuration(int start, int oldFinal, int newFinal) {
            int oldDistance = oldFinal - start;
            int newDistance = newFinal - start;
            float x = Math.abs(newDistance / oldDistance);
            int index = (int) (x * 100.0f);
            if (index < 100) {
                float x_inf = index / 100.0f;
                float x_sup = (index + 1) / 100.0f;
                float t_inf = SPLINE_TIME[index];
                float t_sup = SPLINE_TIME[index + 1];
                float timeCoef = (((x - x_inf) / (x_sup - x_inf)) * (t_sup - t_inf)) + t_inf;
                this.mDuration = (int) (this.mDuration * timeCoef);
            }
        }

        void startScroll(int start, int distance, int duration) {
            this.mFinished = false;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mFinal = start + distance;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            this.mDuration = duration;
            this.mDeceleration = 0.0f;
            this.mVelocity = 0;
            if (FlingOverScroller.mVivoScrollView != null) {
                FlingOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
        }

        void finish() {
            if (this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = false;
                this.mVivoPerfBigdata.setListViewState(0, 0L);
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(1);
            }
            this.mCurrentPosition = this.mFinal;
            this.mFinished = true;
            this.mSpring.setAtRest();
        }

        void setFinalPosition(int position) {
            this.mFinal = position;
            this.mFinished = false;
        }

        void extendDuration(int extend) {
            long time = AnimationUtils.currentAnimationTimeMillis();
            int elapsedTime = (int) (time - this.mStartTime);
            this.mDuration = elapsedTime + extend;
            this.mFinished = false;
        }

        boolean springback(int start, int min, int max) {
            this.mFinished = true;
            this.mFinal = start;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mVelocity = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            this.mDuration = 0;
            if (start < min) {
                startSpringback(start, min, 0);
            } else if (start > max) {
                startSpringback(start, max, 0);
            }
            if (FlingOverScroller.mVivoScrollView != null) {
                FlingOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
            return true ^ this.mFinished;
        }

        private void startSpringback(int start, int end, int velocity) {
            this.mFinished = false;
            this.mState = 1;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mFinal = end;
            int delta = start - end;
            this.mDeceleration = getDeceleration(delta);
            this.mVelocity = -delta;
            this.mOver = Math.abs(delta);
            this.mDuration = (int) (Math.sqrt((delta * (-2.0d)) / this.mDeceleration) * 1000.0d);
        }

        void fling(int start, int velocity, int min, int max, int over) {
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(1);
            }
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "fling start=" + start + " , min=" + min + " , max=" + max + " , over=" + over + " , velocity=" + velocity);
            }
            int velocity2 = (int) (velocity * SPEED_SCALE);
            this.mOver = over;
            this.mFinished = false;
            this.mVelocity = velocity2;
            this.mCurrVelocity = velocity2;
            this.mSplineDuration = 0;
            this.mDuration = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            this.mStart = start;
            this.mCurrentPosition = start;
            if (FlingOverScroller.mVivoScrollView != null) {
                FlingOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
            if (start > max || start < min) {
                startAfterEdge(start, min, max, velocity2);
                return;
            }
            if (this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = false;
                this.mVivoPerfBigdata.setListViewState(0, 0L);
            }
            this.mState = 0;
            if (FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE) {
                this.mFlingEstimateUtils.setParams(start, velocity2, 25.0f, (float) mFlingConfig.friction);
            }
            double totalDistance = 0.0d;
            if (velocity2 != 0) {
                if (FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE) {
                    int linearFrictionEstimatedDuration = (int) this.mFlingEstimateUtils.getLinearFrictionEstimatedDuration();
                    this.mSplineDuration = linearFrictionEstimatedDuration;
                    this.mDuration = linearFrictionEstimatedDuration;
                } else {
                    int splineFlingDuration = getSplineFlingDuration(velocity2);
                    this.mSplineDuration = splineFlingDuration;
                    this.mDuration = splineFlingDuration;
                }
                totalDistance = Math.abs(this.mFlingEstimateUtils.getEstimatedValue());
            }
            this.mSplineDistance = (int) (Math.signum(velocity2) * totalDistance);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "mDuration=" + this.mDuration + " , mSplineDistance=" + this.mSplineDistance + " , final=" + this.mFinal);
            }
            this.mFinal = this.mSplineDistance + start;
            if (this.mFinal < min) {
                this.mFinal = min;
            }
            if (this.mFinal > max) {
                this.mFinal = max;
            }
            this.mSpring.setCurrentValue(start);
            this.mSpring.setVelocity(velocity2);
            this.mSpring.setSpringConfig(mFlingConfig);
            this.mSpring.setEndValue(start >= max ? min : max);
            this.mFlingMaxRange = max;
            this.mFlingMinRange = min;
        }

        private double getSplineDeceleration(int velocity) {
            return Math.log((Math.abs(velocity) * INFLEXION) / (this.mFlingFriction * this.mPhysicalCoeff));
        }

        private double getSplineFlingDistance(int velocity) {
            float estimateDuration = getSplineFlingDuration(velocity) / 1000.0f;
            int velocity2 = Math.abs(velocity);
            return Math.signum(velocity2) * ((float) ((velocity2 / (-mFlingConfig.friction)) * (Math.exp((-mFlingConfig.friction) * estimateDuration) - 1.0d)));
        }

        private int getSplineFlingDuration(int velocity) {
            double d = 25.0f / Math.abs(velocity);
            float estimateDuration = (float) (Math.log(d) / mFlingConfig.friction);
            return (int) (1000.0f * Math.abs(estimateDuration));
        }

        private void fitOnBounceCurve(int start, int end, int velocity) {
            float durationToApex = (-velocity) / this.mDeceleration;
            float velocitySquared = velocity * velocity;
            float distanceToApex = (velocitySquared / 2.0f) / Math.abs(this.mDeceleration);
            float distanceToEdge = Math.abs(end - start);
            float totalDuration = (float) Math.sqrt(((distanceToApex + distanceToEdge) * 2.0d) / Math.abs(this.mDeceleration));
            this.mStartTime -= (int) ((totalDuration - durationToApex) * 1000.0f);
            this.mStart = end;
            this.mCurrentPosition = end;
            this.mVelocity = (int) ((-this.mDeceleration) * totalDuration);
        }

        private void startBounceAfterEdge(int start, int end, int velocity) {
            this.mDeceleration = getDeceleration(velocity == 0 ? start - end : velocity);
            fitOnBounceCurve(start, end, velocity);
            onEdgeReached();
        }

        private void startAfterEdge(int start, int min, int max, int velocity) {
            if (start > min && start < max) {
                this.mFinished = true;
                return;
            }
            boolean positive = start > max;
            int edge = positive ? max : min;
            int overDistance = start - edge;
            boolean keepIncreasing = overDistance * velocity >= 0;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "startAfterEdgestart=" + start + " , edge=" + edge + " , positive=" + positive + " , overDistance=" + overDistance + " , keepIncreasing=" + keepIncreasing);
            }
            if (keepIncreasing) {
                startBounceAfterEdge(start, edge, velocity);
                return;
            }
            double totalDistance = getSplineFlingDistance(velocity);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "totalDistance=" + totalDistance);
            }
            if (totalDistance > Math.abs(overDistance)) {
                fling(start, velocity, positive ? min : start, positive ? start : max, this.mOver);
            } else {
                startSpringback(start, edge, velocity);
            }
        }

        void notifyEdgeReached(int start, int end, int over) {
            if (this.mState == 0) {
                this.mOver = over;
                this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                this.mLastCurrTime = 0L;
                this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
                this.mLastCurrTimeNanos = 0L;
                startAfterEdge(start, end, end, (int) this.mCurrVelocity);
            }
        }

        private void onEdgeReached() {
            float velocitySquared = this.mVelocity * this.mVelocity;
            float distance = velocitySquared / (Math.abs(this.mDeceleration) * 2.0f);
            float sign = Math.signum(this.mVelocity);
            if (distance > this.mOver) {
                this.mDeceleration = ((-sign) * velocitySquared) / (this.mOver * 2.0f);
                distance = this.mOver;
            }
            this.mOver = (int) distance;
            this.mState = 2;
            this.mFinal = this.mStart + ((int) (this.mVelocity > 0 ? distance : -distance));
            this.mDuration = -((int) ((this.mVelocity * 1000.0f) / this.mDeceleration));
        }

        boolean continueWhenFinished() {
            switch (this.mState) {
                case 0:
                    if (this.mCurrentPosition >= this.mFlingMinRange && (this.mCurrentPosition <= this.mFlingMaxRange || this.mVelocity == 0)) {
                        return false;
                    }
                    if (this.mCurrentPosition < this.mFlingMinRange) {
                        int i = this.mFlingMinRange;
                        this.mStart = i;
                        this.mCurrentPosition = i;
                        this.mFinal = i;
                    } else if (this.mCurrentPosition > this.mFlingMaxRange) {
                        int i2 = this.mFlingMaxRange;
                        this.mStart = i2;
                        this.mCurrentPosition = i2;
                        this.mFinal = i2;
                    }
                    this.mVelocity = (int) this.mCurrVelocity;
                    this.mDeceleration = getDeceleration(this.mVelocity);
                    this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                    this.mLastCurrTime = 0L;
                    this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
                    this.mLastCurrTimeNanos = 0L;
                    onEdgeReached();
                    break;
                case 1:
                    return false;
                case 2:
                    this.mStartTime += this.mDuration;
                    startSpringback(this.mFinal, this.mStart, 0);
                    break;
            }
            update();
            return true;
        }

        boolean update() {
            long time = AnimationUtils.currentAnimationTimeMillis();
            long currentTime = time - this.mStartTime;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "update, mStartTime = " + this.mStartTime + ", time = " + time);
            }
            if (FlingOverScroller.mVivoScrollView != null) {
                currentTime = FlingOverScroller.mVivoScrollView.update(this.mStartTime, time);
            }
            long d = currentTime - this.mLastCurrTime;
            this.mDeltaCurrTime = d < 0 ? this.mDeltaCurrTime : d;
            this.mLastCurrTime = currentTime;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "update, delta = " + d + " , currentTime = " + currentTime + ", mDeltaCurrTime = " + this.mDeltaCurrTime);
            }
            long timeNanos = VivoUtils.currentAnimationTimeNanos();
            long currentTimeNanos = timeNanos - this.mStartTimeNanos;
            long dNanos = currentTimeNanos - this.mLastCurrTimeNanos;
            this.mDeltaCurrTimeNanos = dNanos < 0 ? this.mDeltaCurrTimeNanos : dNanos;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(FlingOverScroller.TAG, "update, dNanos = " + dNanos + ", mDeltaCurrTimeNanos = " + (this.mDeltaCurrTimeNanos / 1.0E9d));
            }
            this.mLastCurrTimeNanos = currentTimeNanos;
            if (this.mState != 0) {
                if (currentTime <= 0) {
                    return this.mDuration > 0;
                }
                if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull() && this.mboostfwkAdapter.isScrollSFPEnable() && currentTime < 0) {
                    return this.mDuration > 0;
                }
                if (currentTime > this.mDuration) {
                    return false;
                }
            }
            if (!this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = true;
                this.mVivoPerfBigdata.setListViewState(1, this.mDuration * 3);
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(0);
            }
            double distance = 0.0d;
            switch (this.mState) {
                case 0:
                    this.mSpring.advance(this.mDeltaCurrTimeNanos / 1.0E9d);
                    this.mCurrVelocity = (float) this.mSpring.getVelocity();
                    if (FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE && Math.abs(this.mCurrVelocity) <= startVelForLinearFri) {
                        this.mTempFlingConfig.friction = linearGrowthFriction(Math.abs(this.mCurrVelocity));
                        this.mSpring.setSpringConfig(this.mTempFlingConfig);
                    }
                    int oldPosition = this.mCurrentPosition;
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if (FlingOverScroller.mVivoScrollView != null) {
                        double delta = this.mCurrentPosition - oldPosition;
                        double distance2 = this.mDeltaCurrTimeNanos;
                        float realVelocity = distance2 > 0.0d ? (float) (delta / (this.mDeltaCurrTimeNanos / 1.0E9d)) : 0.0f;
                        FlingOverScroller.mVivoScrollView.onScrollFlingUpdate(this.mCurrVelocity, delta, realVelocity);
                    }
                    if (OverScroller.DEBUG_PHYSICAL) {
                        VLog.d(FlingOverScroller.TAG, "update, mDeltaPosition = " + (this.mCurrentPosition - oldPosition));
                    }
                    if (this.mCurrentPosition < this.mFlingMinRange || (this.mCurrentPosition > this.mFlingMaxRange && this.mVelocity != 0)) {
                        this.mSpring.setAtRest();
                        return !this.mSpring.isAtRest();
                    }
                    if (this.mSpring.isAtRest()) {
                        this.mFinal = this.mCurrentPosition;
                    }
                    return !this.mSpring.isAtRest();
                case 1:
                    float t = currentTime / this.mDuration;
                    float t2 = t * t;
                    float sign = Math.signum(this.mVelocity);
                    distance = this.mOver * sign * ((3.0f * t2) - ((2.0f * t) * t2));
                    this.mCurrVelocity = this.mOver * sign * 6.0f * ((-t) + t2);
                    break;
                case 2:
                    float t3 = currentTime / 1000.0f;
                    this.mCurrVelocity = this.mVelocity + (this.mDeceleration * t3);
                    distance = (this.mVelocity * t3) + (((this.mDeceleration * t3) * t3) / 2.0f);
                    break;
            }
            this.mCurrentPosition = this.mStart + ((int) Math.round(distance));
            return true;
        }

        private float linearGrowthFriction(double vel) {
            double start = startVelForLinearFri;
            double newFriction = ((vel - start) * K) + mFlingConfig.friction;
            return (float) newFriction;
        }
    }
}
