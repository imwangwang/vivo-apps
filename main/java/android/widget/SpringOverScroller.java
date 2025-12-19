package android.widget;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.gnss.GnssSignalType;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.util.FloatMath;
import android.util.FtFeature;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import vivo.app.springkit.utils.VivoUtils;
import vivo.util.Spring;
import vivo.util.SpringConfig;
import vivo.util.SpringListener;

/* loaded from: classes4.dex */
public class SpringOverScroller {
    private static final int DEFAULT_DURATION = 250;
    private static final int FLING_MODE = 1;
    private static final int SCROLL_MODE = 0;
    private static final String TAG = "SpringOverScroller";
    private static IVivoScrollView mVivoScrollView;
    private Context mContext;
    private final boolean mFlywheel;
    private int mFlywheelCountX;
    private int mFlywheelCountY;
    private Interpolator mInterpolator;
    private long mLastFlingTime;
    private int mMode;
    private final SplineOverScroller mScrollerX;
    private final SplineOverScroller mScrollerY;
    protected static boolean SPRING_TRADITION_CUBIC = SystemProperties.getBoolean("persist.debug.spring_tradition_cubic", false);
    private static boolean sEnableThresholdVelocity = false;
    private static boolean sEnableFlywheel = true;
    private static int mDeltaTime = 16;

    public SpringOverScroller(Context context) {
        this(context, null);
    }

    public SpringOverScroller(Context context, Interpolator interpolator) {
        this(context, interpolator, sEnableFlywheel);
    }

    public SpringOverScroller(Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this(context, null, true, fling_friction, speed, cubic_friction, cubic_tension, bounce_friction, bounce_tension);
    }

    public SpringOverScroller(Context context, Interpolator interpolator, boolean flywheel, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this.mLastFlingTime = 0L;
        this.mFlywheelCountX = 1;
        this.mFlywheelCountY = 1;
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mContext = context;
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        SplineOverScroller.initFromContext(context, fling_friction, speed, cubic_friction, cubic_tension, bounce_friction, bounce_tension);
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            mVivoScrollView = vivoSystemFrameworkFactory.createVivoScrollView(context);
        }
    }

    public SpringOverScroller(Context context, Interpolator interpolator, boolean flywheel) {
        this.mLastFlingTime = 0L;
        this.mFlywheelCountX = 1;
        this.mFlywheelCountY = 1;
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mContext = context;
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        SplineOverScroller.initFromContext(context);
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            mVivoScrollView = vivoSystemFrameworkFactory.createVivoScrollView(context);
        }
    }

    public SpringOverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY) {
        this(context, interpolator, sEnableFlywheel);
    }

    public SpringOverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY, boolean flywheel) {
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
            VLog.d(TAG, "getCurrY : " + this.mScrollerY.mCurrentPosition);
        }
        return this.mScrollerY.mCurrentPosition;
    }

    public final void setCurrY(int y) {
        this.mScrollerY.mCurrentPosition = y;
    }

    public float getCurrVelocity() {
        float squaredNorm = this.mScrollerX.mCurrVelocity * this.mScrollerX.mCurrVelocity;
        return FloatMath.sqrt(squaredNorm + (this.mScrollerY.mCurrVelocity * this.mScrollerY.mCurrVelocity));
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
        switch (this.mMode) {
            case 0:
                long time = AnimationUtils.currentAnimationTimeMillis();
                long elapsedTime = time - this.mScrollerX.mStartTime;
                int duration = this.mScrollerX.mDuration;
                if (elapsedTime < duration) {
                    float q = this.mInterpolator.getInterpolation(elapsedTime / duration);
                    if (!this.mScrollerX.mFinished) {
                        this.mScrollerX.updateScroll(q);
                    }
                    if (!this.mScrollerY.mFinished) {
                        this.mScrollerY.updateScroll(q);
                    }
                } else {
                    abortAnimation();
                }
                return true;
            case 1:
                if (!this.mScrollerX.mFinished && !this.mScrollerX.update()) {
                    this.mScrollerX.finish();
                }
                if (!this.mScrollerY.mFinished && !this.mScrollerY.update()) {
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
        this.mMode = 0;
        this.mScrollerX.startScroll(startX, dx, duration);
        this.mScrollerY.startScroll(startY, dy, duration);
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        this.mMode = 1;
        mDeltaTime = getDeltaCurrTime();
        boolean spingbackX = this.mScrollerX.springback(startX, minX, maxX);
        boolean spingbackY = this.mScrollerY.springback(startY, minY, maxY);
        return spingbackX || spingbackY;
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fling(int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            r15 = this;
            r0 = r15
            long r1 = java.lang.System.currentTimeMillis()
            boolean r3 = r0.mFlywheel
            r4 = 1
            java.lang.String r5 = "SpringOverScroller"
            if (r3 == 0) goto L52
            android.widget.SpringOverScroller$SplineOverScroller r3 = r0.mScrollerX
            float r3 = android.widget.SpringOverScroller.SplineOverScroller.m6782$$Nest$fgetmCurrVelocity(r3)
            android.widget.SpringOverScroller$SplineOverScroller r6 = r0.mScrollerY
            float r6 = android.widget.SpringOverScroller.SplineOverScroller.m6782$$Nest$fgetmCurrVelocity(r6)
            long r7 = r0.mLastFlingTime
            long r7 = r1 - r7
            long r7 = java.lang.Math.abs(r7)
            r9 = 700(0x2bc, double:3.46E-321)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L3d
            r0.mFlywheelCountX = r4
            r0.mFlywheelCountY = r4
            boolean r7 = android.widget.OverScroller.DEBUG_PHYSICAL
            if (r7 == 0) goto L38
            java.lang.String r7 = "> sMaxWheelFlingInterval mFlywheelCountX/Y = 1!"
            com.vivo.common.utils.VLog.d(r5, r7)
            r9 = r18
            r10 = r19
            goto L56
        L38:
            r9 = r18
            r10 = r19
            goto L56
        L3d:
            int r7 = r0.mFlywheelCountX
            java.lang.String r8 = "X"
            r9 = r18
            int r7 = r15.flywheelCalculation(r7, r3, r9, r8)
            int r8 = r0.mFlywheelCountY
            java.lang.String r9 = "Y"
            r10 = r19
            int r8 = r15.flywheelCalculation(r8, r6, r10, r9)
            goto L58
        L52:
            r9 = r18
            r10 = r19
        L56:
            r7 = r9
            r8 = r10
        L58:
            r0.mLastFlingTime = r1
            int r3 = r15.thresholdVelocity(r7)
            int r6 = r15.thresholdVelocity(r8)
            boolean r7 = android.widget.OverScroller.DEBUG_PHYSICAL
            if (r7 == 0) goto Laa
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "mFlywheelCountX="
            java.lang.StringBuilder r7 = r7.append(r8)
            int r8 = r0.mFlywheelCountX
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " ,velocityX="
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r3)
            java.lang.String r7 = r7.toString()
            com.vivo.common.utils.VLog.d(r5, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "mFlywheelCountY="
            java.lang.StringBuilder r7 = r7.append(r8)
            int r8 = r0.mFlywheelCountY
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " ,velocityY="
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r6)
            java.lang.String r7 = r7.toString()
            com.vivo.common.utils.VLog.d(r5, r7)
        Laa:
            android.widget.IVivoScrollView r5 = android.widget.SpringOverScroller.mVivoScrollView
            if (r5 == 0) goto Lb3
            android.widget.IVivoScrollView r5 = android.widget.SpringOverScroller.mVivoScrollView
            r5.setFlingFlagStart()
        Lb3:
            r0.mMode = r4
            int r4 = r15.getDeltaCurrTime()
            android.widget.SpringOverScroller.mDeltaTime = r4
            android.widget.SpringOverScroller$SplineOverScroller r9 = r0.mScrollerX
            r10 = r16
            r11 = r3
            r12 = r20
            r13 = r21
            r14 = r24
            r9.fling(r10, r11, r12, r13, r14)
            android.widget.SpringOverScroller$SplineOverScroller r9 = r0.mScrollerY
            r10 = r17
            r11 = r6
            r12 = r22
            r13 = r23
            r14 = r25
            r9.fling(r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.widget.SpringOverScroller.fling(int, int, int, int, int, int, int, int, int, int):void");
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
        mDeltaTime = getDeltaCurrTime();
        this.mScrollerX.notifyEdgeReached(startX, finalX, overX);
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        mDeltaTime = getDeltaCurrTime();
        this.mScrollerY.notifyEdgeReached(startY, finalY, overY);
    }

    public boolean isOverScrolled() {
        return ((this.mScrollerX.mFinished || this.mScrollerX.mState == 0) && (this.mScrollerY.mFinished || this.mScrollerY.mState == 0)) ? false : true;
    }

    public void abortAnimation() {
        this.mScrollerX.finish();
        this.mScrollerY.finish();
        if (mVivoScrollView != null && this.mMode == 1) {
            mVivoScrollView.setFlingFlagEnd();
        }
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
        private static final int BOUNCE = 3;
        private static final int BOUNCE_DURANTION = 400;
        private static final int CUBIC = 1;
        private static final float END_TENSION = 1.0f;
        private static final float INFLEXION = 0.35f;
        private static final int NB_SAMPLES = 100;
        private static final float P1 = 0.175f;
        private static final float P2 = 0.35000002f;
        private static final float RELAY_RATIO1 = 0.9f;
        private static final float RELAY_RATIO1S = 0.7f;
        private static final int SCROLL = 4;
        private static final int SPLINE = 0;
        private static final float START_TENSION = 0.5f;
        private Context mContext;
        private float mCurrVelocity;
        private int mCurrentPosition;
        private double mDeltaCurrTimeNanos;
        private int mDuration;
        private int mFinal;
        private boolean mFinished;
        private long mLastCurrTimeNanos;
        private int mOver;
        private float mPhysicalCoeff;
        private int mRelayPos1;
        private int mRelayPos1S;
        private int mRelayPos2;
        private int mStart;
        private float mStartBoundVelocity;
        private long mStartTime;
        private long mStartTimeNanos;
        private int mVelocity;
        private static SpringConfig mBounceEndConfig = new SpringConfig(260.0d, 45.0d);
        private static SpringConfig mBounceConfig = new SpringConfig(120.0d, 26.0d);
        private static SpringConfig mCubicConfig = new SpringConfig(176.0d, 26.0d);
        private static SpringConfig mFlingConfig = new SpringConfig(0.0d, 2.0d);
        private static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        private static final float[] SPLINE_POSITION = new float[101];
        private static final float[] SPLINE_TIME = new float[101];
        private static double SPEED_SCALE = 1.0d;
        private static double startVelForLinearFri = 2000.0d;
        private static double K = -6.0E-4d;
        private static final SpringConfig mCubicRelayConfig1 = new SpringConfig(600.0d, 56.0d);
        private static final SpringConfig mCubicRelayConfig2 = new SpringConfig(196.0d, 28.0d);
        private static float mRomVersion = FtBuild.getRomVersion();
        private static String mRomName = FtBuild.getOsName();
        private boolean mIsVariableRefreshRateEnabled = false;
        private boolean mIsSmoothFlingEnabled = false;
        private long mDeltaCurrTime = 0;
        private long mLastDeltaCurrTime = 0;
        private long mLastCurrTime = 0;
        private float mFlingFriction = ViewConfiguration.getScrollFriction();
        private int mState = 0;
        private SpringConfig mTempFlingConfig = new SpringConfig(0.0d, 2.0d);
        private FrameworkAdapterFactory mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        private AbsBoostFwkAdapter mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        private Spring mSpring = new Spring();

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

        private static boolean isSupportThresholdVelocity() {
            boolean featureSupport = FtFeature.isFeatureSupport("vivo.software.springeffect");
            boolean fosSupport = mRomVersion >= 11.0f && "Funtouch".equals(mRomName);
            boolean vosSupport = mRomVersion >= 1.0f && "vos".equals(mRomName);
            return featureSupport || fosSupport || vosSupport;
        }

        static void initFromContext(Context context) {
            Resources res = context.getResources();
            VLog.d(SpringOverScroller.TAG, "friction=2.0 , startVelForLinearFri=" + startVelForLinearFri + " , K=" + K + " , linear_friction_enable=" + FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE);
            SPEED_SCALE = res.getInteger(50987045) / 100.0f;
            SpringOverScroller.sEnableThresholdVelocity = isSupportThresholdVelocity();
            mFlingConfig = new SpringConfig(0.0d, 2.0f);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "mFlingConfig = " + mFlingConfig.friction + " , isEnableThresholdVelocity=" + SpringOverScroller.sEnableThresholdVelocity);
            }
        }

        static void initFromContext(Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
            VLog.d(SpringOverScroller.TAG, "startVelForLinearFri=" + startVelForLinearFri + " , K=" + K + " , linear_friction_enable=" + FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE);
            SPEED_SCALE = speed;
            mFlingConfig = new SpringConfig(0.0d, fling_friction);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "mFlingConfig = " + mFlingConfig.friction + " , isEnableThresholdVelocity=" + SpringOverScroller.sEnableThresholdVelocity);
            }
            mCubicConfig = new SpringConfig(cubic_tension, cubic_friction);
            mBounceConfig = new SpringConfig(bounce_tension, bounce_friction);
            SpringOverScroller.sEnableThresholdVelocity = isSupportThresholdVelocity();
        }

        void setFriction(float friction) {
            this.mFlingFriction = friction;
        }

        SplineOverScroller(Context context) {
            this.mContext = context;
            float ppi = context.getResources().getDisplayMetrics().density * 160.0f;
            this.mPhysicalCoeff = 386.0878f * ppi * 0.84f;
            this.mSpring.setRestDisplacementThreshold(5.0d);
            this.mSpring.setRestSpeedThreshold(25.0d);
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "RestDisplacementThreshold = " + this.mSpring.getRestDisplacementThreshold() + ", getRestSpeedThreshold = " + this.mSpring.getRestSpeedThreshold());
            }
            if (this.mboostfwkAdapter != null) {
                this.mboostfwkAdapter.initScrollScenario(1, 2, this.mContext, this);
            }
            this.mFinished = true;
        }

        void updateScroll(float q) {
            this.mCurrentPosition = this.mStart + Math.round((this.mFinal - this.mStart) * q);
        }

        void startScroll(int start, int distance, int duration) {
            this.mFinished = false;
            this.mStart = start;
            this.mFinal = start + distance;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            this.mDuration = duration;
            this.mVelocity = 0;
            this.mState = 4;
            if (SpringOverScroller.mVivoScrollView != null) {
                SpringOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
        }

        void finish() {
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
            this.mVelocity = 0;
            this.mDuration = 0;
            if (start < min) {
                startSpringback(start, min, 0);
            } else if (start > max) {
                startSpringback(start, max, 0);
            }
            return true ^ this.mFinished;
        }

        private void startSpringback(final int start, final int end, int velocity) {
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "startSpringback, start = " + start + ", end = " + end + ", velocity = " + velocity);
            }
            if (!SpringOverScroller.SPRING_TRADITION_CUBIC) {
                int delta = end - start;
                this.mRelayPos1 = ((int) (delta * 0.9f)) + start;
                this.mRelayPos1S = ((int) (delta * 0.7f)) + start;
                this.mRelayPos2 = end;
            }
            this.mFinished = false;
            this.mState = 1;
            this.mStart = start;
            this.mFinal = end;
            this.mOver = end - start;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            if (SpringOverScroller.mVivoScrollView != null) {
                SpringOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
            if (!SpringOverScroller.SPRING_TRADITION_CUBIC) {
                this.mSpring.setSpringConfig(mCubicRelayConfig1);
            } else {
                this.mSpring.setSpringConfig(mCubicConfig);
            }
            this.mSpring.setCurrentValue(start);
            this.mSpring.setVelocity((int) (velocity * SPEED_SCALE));
            this.mSpring.setRestDisplacementThreshold(0.5d);
            this.mSpring.setRestSpeedThreshold(10.0d);
            if (!SpringOverScroller.SPRING_TRADITION_CUBIC) {
                this.mSpring.setEndValue(this.mRelayPos1);
            } else {
                this.mSpring.setEndValue(end);
            }
            this.mSpring.removeAllListeners();
            if (!SpringOverScroller.SPRING_TRADITION_CUBIC) {
                this.mSpring.addListener(new SpringListener() { // from class: android.widget.SpringOverScroller.SplineOverScroller.1
                    @Override // vivo.util.SpringListener
                    public void onSpringUpdate(Spring spring) {
                        int pos = (int) Math.round(spring.getCurrentValue());
                        if ((start > end && pos < SplineOverScroller.this.mRelayPos1S) || (start < end && pos > SplineOverScroller.this.mRelayPos1S)) {
                            SplineOverScroller.this.mSpring.setSpringConfig(SplineOverScroller.mCubicRelayConfig2);
                            SplineOverScroller.this.mSpring.setEndValue(SplineOverScroller.this.mRelayPos2);
                            SplineOverScroller.this.mSpring.removeAllListeners();
                            if (OverScroller.DEBUG_PHYSICAL) {
                                VLog.d(SpringOverScroller.TAG, "startPos2");
                            }
                        }
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringAtRest(Spring spring) {
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringActivate(Spring spring) {
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringEndStateChange(Spring spring) {
                    }
                });
            }
        }

        void fling(int start, int velocity, int min, int max, int over) {
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(1);
            }
            int velocity2 = (int) (velocity * SPEED_SCALE);
            this.mOver = over;
            this.mFinished = false;
            this.mVelocity = velocity2;
            this.mCurrVelocity = velocity2;
            this.mDuration = 0;
            this.mStart = start;
            this.mCurrentPosition = start;
            if (start > max || start < min) {
                startSpringback(start, start > max ? max : min, velocity2);
                return;
            }
            this.mState = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mLastCurrTime = 0L;
            this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
            this.mLastCurrTimeNanos = 0L;
            this.mSpring.setCurrentValue(start);
            this.mSpring.setVelocity(velocity2);
            this.mSpring.setSpringConfig(mFlingConfig);
            this.mSpring.removeAllListeners();
            if (SpringOverScroller.mVivoScrollView != null) {
                SpringOverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTimeNanos);
            }
            this.mSpring.setRestDisplacementThreshold(5.0d);
            this.mSpring.setRestSpeedThreshold(25.0d);
            this.mSpring.setEndValue(start >= max ? min : max);
        }

        void notifyEdgeReached(int start, int end, int over) {
            if (this.mState == 0) {
                float v = (float) this.mSpring.getVelocity();
                if (OverScroller.DEBUG_PHYSICAL) {
                    VLog.d(SpringOverScroller.TAG, "notifyEdgeReached start=" + start + " , end=" + end + " , v=" + v);
                }
                this.mStartBoundVelocity = v;
                this.mSpring.setSpringConfig(mBounceConfig);
                this.mState = 3;
                this.mStart = start;
                this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                this.mStartTimeNanos = VivoUtils.currentAnimationTimeNanos();
                this.mSpring.setCurrentValue(start);
                this.mSpring.setVelocity(v);
                this.mSpring.setEndValue(end);
                this.mSpring.removeAllListeners();
                this.mSpring.addListener(new SpringListener() { // from class: android.widget.SpringOverScroller.SplineOverScroller.2
                    @Override // vivo.util.SpringListener
                    public void onSpringUpdate(Spring spring) {
                        SplineOverScroller.this.mCurrVelocity = (float) spring.getVelocity();
                        if (Math.signum(SplineOverScroller.this.mCurrVelocity) != Math.signum(SplineOverScroller.this.mStartBoundVelocity)) {
                            SplineOverScroller.this.mSpring.setSpringConfig(SplineOverScroller.mBounceEndConfig);
                            VLog.d(SpringOverScroller.TAG, "When velocity begin reverse.");
                            SplineOverScroller.this.mStartBoundVelocity = SplineOverScroller.this.mCurrVelocity;
                            SplineOverScroller.this.mSpring.removeAllListeners();
                        }
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringAtRest(Spring spring) {
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringActivate(Spring spring) {
                    }

                    @Override // vivo.util.SpringListener
                    public void onSpringEndStateChange(Spring spring) {
                    }
                });
                this.mSpring.setRestDisplacementThreshold(0.5d);
                this.mSpring.setRestSpeedThreshold(10.0d);
                this.mFinal = end;
                return;
            }
            if (this.mState == 4) {
                this.mCurrentPosition = 0;
                this.mFinal = 0;
                this.mFinished = true;
            }
        }

        boolean update() {
            String str;
            long current = AnimationUtils.currentAnimationTimeMillis();
            long currentTime = current - this.mStartTime;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "update, mStartTime = " + this.mStartTime + ", time = " + current + ", currentTime = " + currentTime);
            }
            if (SpringOverScroller.mVivoScrollView != null) {
                currentTime = SpringOverScroller.mVivoScrollView.update(this.mStartTime, current);
            }
            long d = currentTime - this.mLastCurrTime;
            this.mDeltaCurrTime = d < 0 ? this.mDeltaCurrTime : d;
            this.mLastCurrTime = currentTime;
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(SpringOverScroller.TAG, "update, delta = " + d + " , currentTime = " + currentTime + ", mDeltaCurrTime = " + this.mDeltaCurrTime + ", mState = " + this.mState);
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull() && this.mboostfwkAdapter.isScrollSFPEnable() && currentTime < 0) {
                return this.mDuration > 0;
            }
            long timeNanos = VivoUtils.currentAnimationTimeNanos();
            long currentTimeNanos = timeNanos - this.mStartTimeNanos;
            long dNanos = currentTimeNanos - this.mLastCurrTimeNanos;
            this.mDeltaCurrTimeNanos = dNanos < 0 ? this.mDeltaCurrTimeNanos : dNanos;
            if (OverScroller.DEBUG_PHYSICAL) {
                String str2 = "update, dNanos = " + dNanos + ", mDeltaCurrTimeNanos = " + (this.mDeltaCurrTimeNanos / 1.0E9d);
                str = SpringOverScroller.TAG;
                VLog.d(str, str2);
            } else {
                str = SpringOverScroller.TAG;
            }
            this.mLastCurrTimeNanos = currentTimeNanos;
            this.mSpring.advance(this.mDeltaCurrTimeNanos / 1.0E9d);
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(0);
            }
            switch (this.mState) {
                case 0:
                    this.mCurrVelocity = (float) this.mSpring.getVelocity();
                    if (FlingOverScroller.FLING_LINEAR_FRICTION_ENABLE && Math.abs(this.mCurrVelocity) <= startVelForLinearFri) {
                        this.mTempFlingConfig.friction = linearGrowthFriction(Math.abs(this.mCurrVelocity));
                        this.mSpring.setSpringConfig(this.mTempFlingConfig);
                    }
                    int oldPosition = this.mCurrentPosition;
                    int iRound = (int) Math.round(this.mSpring.getCurrentValue());
                    this.mCurrentPosition = iRound;
                    this.mFinal = iRound;
                    if (SpringOverScroller.mVivoScrollView != null) {
                        double delta = this.mCurrentPosition - oldPosition;
                        float realVelocity = this.mDeltaCurrTimeNanos > 0.0d ? (float) (delta / (this.mDeltaCurrTimeNanos / 1.0E9d)) : 0.0f;
                        SpringOverScroller.mVivoScrollView.onScrollFlingUpdate(this.mCurrVelocity, delta, realVelocity);
                    }
                    if (OverScroller.DEBUG_PHYSICAL) {
                        VLog.d(str, "update, mDeltaPosition = " + (this.mCurrentPosition - oldPosition));
                    }
                    return !this.mSpring.isAtRest();
                case 1:
                    this.mCurrVelocity = (float) this.mSpring.getVelocity();
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if ((this.mStart < 0 && this.mCurrentPosition >= this.mFinal) || ((this.mStart > 0 && this.mCurrentPosition <= this.mFinal) || this.mSpring.isAtRest())) {
                        this.mCurrentPosition = 0;
                        if (!this.mSpring.isAtRest()) {
                            this.mSpring.setAtRest();
                            return false;
                        }
                        return false;
                    }
                    return true;
                case 2:
                default:
                    return true;
                case 3:
                    this.mCurrVelocity = (float) this.mSpring.getVelocity();
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if ((this.mStart > 0 && this.mCurrentPosition <= this.mFinal) || ((this.mStart < 0 && this.mCurrentPosition >= this.mFinal) || this.mSpring.isAtRest())) {
                        this.mCurrentPosition = 0;
                        if (!this.mSpring.isAtRest()) {
                            this.mSpring.setAtRest();
                            return false;
                        }
                        return false;
                    }
                    return true;
            }
        }

        private float linearGrowthFriction(double vel) {
            double start = startVelForLinearFri;
            double newFriction = ((vel - start) * K) + mFlingConfig.friction;
            return (float) newFriction;
        }
    }
}
