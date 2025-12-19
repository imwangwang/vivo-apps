package vivo.app.springkit.scorller;

import android.content.Context;
import android.hardware.gnss.GnssSignalType;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.lang.ref.SoftReference;
import vivo.app.springkit.rebound.BaseSpringSystem;
import vivo.app.springkit.rebound.Spring;
import vivo.app.springkit.rebound.SpringConfig;
import vivo.app.springkit.rebound.SpringSystem;
import vivo.app.springkit.rebound.SpringSystemListener;
import vivo.app.springkit.rebound.duration.FlingEstimateUtils;
import vivo.app.springkit.rebound.duration.SpringEstimateUtils;
import vivo.app.springkit.utils.VivoUtils;

/* loaded from: classes5.dex */
public class ReboundOverScroller {
    private static final int DEFAULT_DURATION = 250;
    private static final int FLING_MODE = 1;
    private static final String KEY_THRESHOLD_FLING_VELOCITY = "persist.debug.threshold_fling_velocity";
    private static final String KEY_THRESHOLD_FLING_VELOCITY_FLYWHEEL = "persist.debug.threshold_fling_velocity_flywheel";
    private static final int MAX_VELOCITY_FLYWHEEL = 30000;
    private static final int MAX_VELOCITY_SINGLE = 24000;
    private static final int SCROLL_MODE = 0;
    private static final String TAG = "ReboundOverScroller";
    private static final String TAG2 = "test_log >>";
    private final boolean mFlywheel;
    private int mFlywheelCountX;
    private int mFlywheelCountY;
    private Interpolator mInterpolator;
    private long mLastFlingTime;
    private SoftReference<ScrollerListener> mListener;
    private int mMode;
    private final SplineOverScroller mScrollerX;
    private final SplineOverScroller mScrollerY;
    private SpringSystem mSpringSystem;
    private SpringSystemListener mSystemListener;
    private static int sThresholdFlingVelocitySingle = 24000;
    private static int sThresholdFlingVelocityFlywheel = 30000;
    private static boolean sEnableThresholdVelocity = true;
    private static boolean sEnableFlywheel = true;
    private static boolean sIsFlywheel = false;
    private static int sRestThresholdVelocity = 25;
    private static int sRestDisplacementThresholdMore = 5;
    private static int sRestDisplacementThresholdLess = 1;

    public ReboundOverScroller(Context context) {
        this(context, null);
    }

    public ReboundOverScroller(Context context, Interpolator interpolator) {
        this(context, interpolator, sEnableFlywheel);
    }

    public ReboundOverScroller(Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this(context, null, sEnableFlywheel, fling_friction, speed, cubic_friction, cubic_tension, bounce_friction, bounce_tension);
    }

    public ReboundOverScroller(Context context, Interpolator interpolator, boolean flywheel) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        this.mLastFlingTime = 0L;
        this.mFlywheelCountX = 1;
        this.mFlywheelCountY = 1;
        if (interpolator == null) {
            this.mInterpolator = new ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        init();
    }

    public ReboundOverScroller(Context context, Interpolator interpolator, boolean flywheel, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        this.mLastFlingTime = 0L;
        this.mFlywheelCountX = 1;
        this.mFlywheelCountY = 1;
        if (interpolator == null) {
            this.mInterpolator = new ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        init();
        initFromContext(speed, fling_friction, cubic_tension, cubic_friction, bounce_tension, bounce_friction);
    }

    void init() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String velocity_str;
        if (!sEnableFlywheel) {
            velocity_str = VivoUtils.getPropertyString(KEY_THRESHOLD_FLING_VELOCITY, String.valueOf(30000));
        } else {
            velocity_str = VivoUtils.getPropertyString(KEY_THRESHOLD_FLING_VELOCITY, String.valueOf(24000));
        }
        sThresholdFlingVelocitySingle = Integer.valueOf(velocity_str).intValue();
        String velocity_flywheel_str = VivoUtils.getPropertyString(KEY_THRESHOLD_FLING_VELOCITY_FLYWHEEL, String.valueOf(30000));
        sThresholdFlingVelocityFlywheel = Integer.valueOf(velocity_flywheel_str).intValue();
        sEnableThresholdVelocity = true;
    }

    void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public final void setSplineFlingDistanceFriction(float friction) {
        this.mScrollerX.setSplineFlingDistanceFriction(friction);
        this.mScrollerY.setSplineFlingDistanceFriction(friction);
    }

    public final void setFriction(float friction) {
        this.mScrollerX.setFriction(friction);
        this.mScrollerY.setFriction(friction);
    }

    public final void setScrollingPositioningConfig(float tension, float friction) {
        this.mScrollerX.setScrollingPositioningConfig(tension, friction);
        this.mScrollerY.setScrollingPositioningConfig(tension, friction);
    }

    public final boolean isFinished() {
        return this.mScrollerX.mFinished && this.mScrollerY.mFinished;
    }

    public final void forceFinished(boolean finished) {
        SplineOverScroller splineOverScroller = this.mScrollerX;
        this.mScrollerY.mFinished = finished;
        splineOverScroller.mFinished = finished;
        cancel();
    }

    public void setCurrX(int pos) {
        this.mScrollerX.mCurrentPosition = pos;
        this.mScrollerX.mFinal = pos;
    }

    public final int getCurrX() {
        return this.mScrollerX.mCurrentPosition;
    }

    public void setCurrY(int pos) {
        this.mScrollerY.mCurrentPosition = pos;
        this.mScrollerY.mFinal = pos;
    }

    public final int getCurrY() {
        return this.mScrollerY.mCurrentPosition;
    }

    public float getCurrVelocity() {
        float squaredNorm = this.mScrollerX.mCurrVelocity * this.mScrollerX.mCurrVelocity;
        return (float) Math.sqrt(squaredNorm + (this.mScrollerY.mCurrVelocity * this.mScrollerY.mCurrVelocity));
    }

    public float getCurrVelocityY() {
        return this.mScrollerY.mVelocity;
    }

    public float getCurrVelocityX() {
        return this.mScrollerX.mVelocity;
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

    @Deprecated
    public void setFinalX(int newX) {
        this.mScrollerX.setFinalPosition(newX);
    }

    public final int getFinalY() {
        return this.mScrollerY.mFinal;
    }

    @Deprecated
    public void setFinalY(int newY) {
        this.mScrollerY.setFinalPosition(newY);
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

    public boolean computeScrollOffset() {
        if (isFinished()) {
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
                        return true;
                    }
                    return true;
                }
                abortAnimation();
                return true;
            case 1:
                if (!this.mScrollerX.mFinished && !this.mScrollerX.update()) {
                    this.mScrollerX.finish();
                }
                if (!this.mScrollerY.mFinished && !this.mScrollerY.update()) {
                    this.mScrollerY.finish();
                    return true;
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
        boolean spingbackX = this.mScrollerX.springback(startX, minX, maxX);
        boolean spingbackY = this.mScrollerY.springback(startY, minY, maxY);
        return spingbackX || spingbackY;
    }

    public boolean springBackX(int startX, int minX, int maxX) {
        this.mMode = 1;
        boolean spingbackX = this.mScrollerX.springback(startX, minX, maxX);
        return spingbackX;
    }

    public boolean springBackY(int startY, int minY, int maxY) {
        this.mMode = 1;
        boolean spingbackY = this.mScrollerY.springback(startY, minY, maxY);
        return spingbackY;
    }

    public boolean springBackToEndX(int startX, int endX) {
        this.mMode = 1;
        boolean spingbackX = this.mScrollerX.springback(startX, endX);
        return spingbackX;
    }

    public boolean springBackToEndY(int startY, int endY) {
        this.mMode = 1;
        boolean spingbackY = this.mScrollerY.springback(startY, endY);
        return spingbackY;
    }

    public boolean springBackToEndX(int startX, int endX, int velocityX) {
        this.mMode = 1;
        boolean spingbackX = this.mScrollerX.springbackVelocity(startX, endX, velocityX);
        return spingbackX;
    }

    public boolean springBackToEndY(int startY, int endY, int velocityY) {
        this.mMode = 1;
        boolean spingbackY = this.mScrollerY.springbackVelocity(startY, endY, velocityY);
        return spingbackY;
    }

    public void startScrollingPositioningX(int startX, int velocityX, int itemWidth, int minX, int maxX, int overX) {
        int splineFlingDistance = startX + getSplineFlingDistanceX(velocityX);
        int distance = computeDistance(splineFlingDistance % itemWidth, itemWidth);
        int finalPosition = splineFlingDistance + distance;
        scrollingPositioningX(startX, finalPosition, velocityX, minX, maxX, overX);
    }

    public void startScrollingPositioningY(int startY, int velocityY, int itemHeight, int minY, int maxY, int overY) {
        int splineFlingDistance = startY + getSplineFlingDistanceY(velocityY);
        int distance = computeDistance(splineFlingDistance % itemHeight, itemHeight);
        int finalPosition = splineFlingDistance + distance;
        scrollingPositioningY(startY, finalPosition, velocityY, minY, maxY, overY);
    }

    public int computeDistance(int remainder, int itemHeight) {
        int halfItemHeight = itemHeight / 2;
        if (Math.abs(remainder) > halfItemHeight) {
            return itemHeight - remainder;
        }
        return -remainder;
    }

    public int getSplineFlingDistanceY(int velocity) {
        this.mScrollerY.getSplineDistance(velocity);
        return this.mScrollerY.mSplineDistance;
    }

    public int getSplineFlingDistanceX(int velocity) {
        this.mScrollerX.getSplineDistance(velocity);
        return this.mScrollerX.mSplineDistance;
    }

    public boolean scrollingPositioning(int startX, int endX, int velocityX, int minX, int maxX, int overX, int startY, int endY, int velocityY, int minY, int maxY, int overY) {
        this.mMode = 1;
        boolean scrollingPositioningX = this.mScrollerX.scrollingPositioning(startX, endX, velocityX, minX, maxX, overX);
        boolean scrollingPositioningY = this.mScrollerY.scrollingPositioning(startY, endY, velocityY, minY, maxY, overY);
        return scrollingPositioningX || scrollingPositioningY;
    }

    public boolean scrollingPositioningX(int startX, int endX, int velocityX, int minX, int maxX, int overX) {
        this.mMode = 1;
        boolean scrollingPositioningX = this.mScrollerX.scrollingPositioning(startX, endX, velocityX, minX, maxX, overX);
        return scrollingPositioningX;
    }

    public boolean scrollingPositioningY(int startY, int endY, int velocityY, int minY, int maxY, int overY) {
        this.mMode = 1;
        boolean scrollingPositioningY = this.mScrollerY.scrollingPositioning(startY, endY, velocityY, minY, maxY, overY);
        return scrollingPositioningY;
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, 0, 0);
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        int velocityX2;
        int velocityY2;
        if (Math.abs(velocityX) < 1200 && Math.abs(velocityY) < 1200) {
            setCurrX(startX);
            setCurrY(startY);
            velocityX2 = 0;
            velocityY2 = 0;
        } else {
            velocityX2 = velocityX;
            velocityY2 = velocityY;
        }
        long current = System.currentTimeMillis();
        if (this.mFlywheel) {
            float oldVelocityX = this.mScrollerX.mCurrVelocity;
            float oldVelocityY = this.mScrollerY.mCurrVelocity;
            if (Math.abs(current - this.mLastFlingTime) <= ConstantsOverScroller.S_MAX_FLYWHEEL_INTERVAL) {
                velocityX2 = flywheelCalculation(this.mFlywheelCountX, oldVelocityX, velocityX2, GnssSignalType.CODE_TYPE_X);
                velocityY2 = flywheelCalculation(this.mFlywheelCountY, oldVelocityY, velocityY2, GnssSignalType.CODE_TYPE_Y);
            } else {
                this.mFlywheelCountX = 1;
                this.mFlywheelCountY = 1;
            }
        }
        this.mLastFlingTime = current;
        int velocityX3 = thresholdVelocity(velocityX2);
        int velocityY3 = thresholdVelocity(velocityY2);
        this.mMode = 1;
        this.mScrollerX.fling(startX, velocityX3, minX, maxX, overX);
        this.mScrollerY.fling(startY, velocityY3, minY, maxY, overY);
    }

    public void fling(int startY, int velocityY, int minY, int maxY, int overY) {
        fling(0, startY, 0, velocityY, 0, 0, minY, maxY, 0, overY);
    }

    public void flingX(int startX, int velocityX, int minX, int maxX, int overX) {
        fling(startX, 0, velocityX, 0, minX, maxX, 0, 0, overX, 0);
    }

    private int flywheelCalculation(int flywheelCount, float oldVelocity, int velocity, String mode) {
        int flywheelCount2;
        if (Math.signum(velocity) == Math.signum(oldVelocity) && Math.abs(oldVelocity) > ConstantsOverScroller.S_MIN_FLYWHEEL_OLDVELOCITY && Math.abs(velocity) > ConstantsOverScroller.S_MIN_FLYWHEEL_NEWVELOCITY) {
            flywheelCount2 = flywheelCount + 1;
            velocity = (int) (velocity + oldVelocity);
            switch (flywheelCount2) {
                case 8:
                    velocity = (int) (ConstantsOverScroller.S_ACCELERATE_FIRST_RATE * velocity);
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    velocity = (int) (ConstantsOverScroller.S_ACCELERATE_SECOND_RATE * velocity);
                    break;
            }
        } else {
            flywheelCount2 = 1;
        }
        if (mode.equals(GnssSignalType.CODE_TYPE_X)) {
            this.mFlywheelCountX = flywheelCount2;
        } else if (mode.equals(GnssSignalType.CODE_TYPE_Y)) {
            this.mFlywheelCountY = flywheelCount2;
        }
        return velocity;
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        this.mScrollerX.notifyEdgeReached(startX, finalX, overX);
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        this.mScrollerY.notifyEdgeReached(startY, finalY, overY);
    }

    public boolean isOverScrolled() {
        return ((this.mScrollerX.mFinished || this.mScrollerX.mState == 0) && (this.mScrollerY.mFinished || this.mScrollerY.mState == 0)) ? false : true;
    }

    public void abortAnimation() {
        this.mScrollerX.finish();
        this.mScrollerY.finish();
        cancel();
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
        if (sEnableThresholdVelocity && Math.abs(velocity) > ConstantsOverScroller.S_MAX_FLING_VELOCITY) {
            return ((int) Math.signum(velocity)) * ConstantsOverScroller.S_MAX_FLING_VELOCITY;
        }
        return velocity;
    }

    public void initFromContext(double speed_scale, double fling_friction, double cubic_tension, double cubic_friction, double bounce_tension, double bounce_friction) {
        SplineOverScroller.SPEED_SCALE = speed_scale;
        SplineOverScroller.mFlingConfig = new SpringConfig(0.0d, fling_friction);
        SplineOverScroller.mCubicConfig = new SpringConfig(cubic_tension, cubic_friction);
        SplineOverScroller.mBounceConfig = new SpringConfig(bounce_tension, bounce_friction);
    }

    public void initCubicConfig(double cubic_tension, double cubic_friction) {
        SplineOverScroller.mCubicConfig = new SpringConfig(cubic_tension, cubic_friction);
    }

    public void initBounceConfig(double bounce_tension, double bounce_friction) {
        SplineOverScroller.mBounceConfig = new SpringConfig(bounce_tension, bounce_friction);
    }

    public void setThresholdFlingVelocity(int velocity) {
        sThresholdFlingVelocitySingle = velocity;
    }

    public void setThresholdFlingVelocityFlywheel(int velocity) {
        sThresholdFlingVelocityFlywheel = velocity;
    }

    public void setRestThresholdVelocity(int velocity) {
        sRestThresholdVelocity = velocity;
    }

    public void setRestDisplacementThreshold(int displace) {
        this.mScrollerX.setRestDisplacementThreshold(displace);
        this.mScrollerY.setRestDisplacementThreshold(displace);
    }

    public void setEnableThresholdFlingVelocity(boolean enable) {
        sEnableThresholdVelocity = enable;
    }

    public static void setEnableFlywheel(boolean enable) {
        if (enable) {
            sThresholdFlingVelocitySingle = 24000;
        } else {
            sThresholdFlingVelocitySingle = 30000;
        }
        sEnableFlywheel = enable;
    }

    public boolean isFlingYState() {
        return this.mScrollerY.mState == 0;
    }

    public boolean isFlingXState() {
        return this.mScrollerX.mState == 0;
    }

    static class SplineOverScroller {
        private static final int BOUNCE = 3;
        private static final int CUBIC = 1;
        private static final float INFLEXION = 0.35f;
        private static final int SCROLL = 4;
        private static final int SPLINE = 0;
        private float mCurrVelocity;
        private int mCurrentPosition;
        private int mDuration;
        private SpringEstimateUtils mEstimateUtils;
        private int mFinal;
        private boolean mFinished;
        private FlingEstimateUtils mFlingEstimateUtils;
        private SoftReference<FlingListener> mFlingListener;
        private int mOver;
        private float mPhysicalCoeff;
        private int mSplineDistance;
        private int mSplineDuration;
        private int mStart;
        private long mStartTime;
        private float mVelocity;
        private static SpringConfig mBounceConfig = new SpringConfig(176.0d, 28.0d);
        private static SpringConfig mCubicConfig = new SpringConfig(176.0d, 26.0d);
        private static SpringConfig mFlingConfig = new SpringConfig(0.0d, 2.2d);
        private static SpringConfig mScrollingConfig = new SpringConfig(90.0d, 38.0d);
        private static double SPEED_SCALE = 1.0d;
        private static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        private float mFlingFriction = ViewConfiguration.getScrollFriction();
        private int mState = 0;
        private int mFlingMaxRange = Integer.MAX_VALUE;
        private int mFlingMinRange = 0;
        private Interpolator mInp = new DecelerateInterpolator();
        private int mRestDisplacementThreshold = -1;
        private Spring mSpring = new Spring();

        SplineOverScroller(Context context) {
            this.mSpring.setRestDisplacementThreshold(1.0d);
            this.mSpring.setContext(context);
            this.mEstimateUtils = new SpringEstimateUtils(context);
            this.mFlingEstimateUtils = new FlingEstimateUtils();
            this.mFinished = true;
            float ppi = context.getResources().getDisplayMetrics().density * 160.0f;
            this.mPhysicalCoeff = 386.0878f * ppi * 0.84f;
        }

        void setSplineFlingDistanceFriction(float friction) {
            this.mFlingFriction = friction;
        }

        void setFriction(float friction) {
            mFlingConfig.friction = friction;
        }

        void setScrollingPositioningConfig(float tension, float friction) {
            mScrollingConfig.tension = tension;
            mScrollingConfig.friction = friction;
        }

        void setRestDisplacementThreshold(int displace) {
            this.mRestDisplacementThreshold = displace;
        }

        void updateScroll(float q) {
            this.mCurrentPosition = this.mStart + Math.round((this.mFinal - this.mStart) * q);
        }

        void startScroll(int start, int distance, int duration) {
            this.mFinished = false;
            this.mStart = start;
            this.mFinal = start + distance;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = duration;
            this.mVelocity = 0.0f;
            this.mState = 4;
        }

        void finish() {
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

        boolean springback(int start, int end) {
            this.mFinished = true;
            this.mFinal = start;
            this.mStart = start;
            this.mVelocity = 0.0f;
            startSpringback(start, end, 0);
            return true ^ this.mFinished;
        }

        boolean springbackVelocity(int start, int end, int velocity) {
            this.mFinal = start;
            this.mStart = start;
            this.mVelocity = velocity;
            this.mDuration = 0;
            startSpringback(start, end, velocity);
            return !this.mFinished;
        }

        boolean springback(int start, int min, int max) {
            this.mFinished = true;
            this.mFinal = start;
            this.mStart = start;
            this.mVelocity = 0.0f;
            this.mDuration = 0;
            if (start < min) {
                startSpringback(start, min, 0);
            } else if (start > max) {
                startSpringback(start, max, 0);
            }
            return true ^ this.mFinished;
        }

        boolean springback(int start, int min, int max, int velocity) {
            this.mFinished = true;
            this.mFinal = start;
            this.mStart = start;
            this.mVelocity = 0.0f;
            this.mDuration = 0;
            if (start < min) {
                startSpringback(start, min, velocity);
            } else if (start > max) {
                startSpringback(start, max, velocity);
            }
            return true ^ this.mFinished;
        }

        private void startSpringback(int start, int end, int velocity) {
            this.mFinished = false;
            float f = velocity;
            this.mVelocity = f;
            this.mCurrVelocity = f;
            this.mState = 1;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mFinal = end;
            this.mOver = 100;
            this.mStartTime = SystemClock.uptimeMillis();
            this.mSpring.setSpringConfig(mCubicConfig);
            this.mSpring.setCurrentValue(start);
            int velocity2 = (int) (velocity * SPEED_SCALE);
            this.mSpring.setVelocity(velocity2);
            this.mSpring.setPreciseEnd(false);
            this.mSpring.setRestSpeedThreshold(ReboundOverScroller.sRestThresholdVelocity);
            this.mSpring.setRestDisplacementThreshold(this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdMore);
            this.mSpring.setEndValue(end);
            this.mEstimateUtils.setParams(start, end, velocity2, mCubicConfig, this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdMore, ReboundOverScroller.sRestThresholdVelocity);
            this.mDuration = (int) this.mEstimateUtils.getEstimatedDuration();
        }

        boolean scrollingPositioning(int start, int end, int velocity, int min, int max, int over) {
            int end2;
            this.mOver = over;
            this.mFinished = false;
            float f = velocity;
            this.mVelocity = f;
            this.mCurrVelocity = f;
            this.mDuration = 0;
            this.mStart = start;
            this.mCurrentPosition = start;
            if (start > end) {
                end2 = end - (this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdLess);
            } else {
                end2 = end + (this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdLess);
            }
            this.mFinal = end2;
            if (start > max || start < min) {
                startSpringback(start, start > max ? max : min, velocity);
                return !this.mFinished;
            }
            this.mFlingMaxRange = max;
            this.mFlingMinRange = min;
            this.mState = 0;
            this.mStartTime = SystemClock.uptimeMillis();
            this.mSpring.setSpringConfig(mScrollingConfig);
            this.mSpring.setCurrentValue(start);
            int velocity2 = (int) (velocity * SPEED_SCALE);
            this.mSpring.setPreciseEnd(false);
            this.mSpring.setRestSpeedThreshold(ReboundOverScroller.sRestThresholdVelocity);
            this.mSpring.setRestDisplacementThreshold(this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdLess);
            this.mSpring.setVelocity(velocity2);
            this.mSpring.setEndValue(end2);
            this.mEstimateUtils.setParams(start, end2, velocity2, mScrollingConfig, this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdLess, ReboundOverScroller.sRestThresholdVelocity);
            this.mDuration = (int) this.mEstimateUtils.getEstimatedDuration();
            return !this.mFinished;
        }

        void fling(int start, int velocity, int min, int max, int over) {
            int velocity2 = (int) (velocity * SPEED_SCALE);
            this.mOver = over;
            this.mFinished = false;
            float f = velocity2;
            this.mVelocity = f;
            this.mCurrVelocity = f;
            this.mDuration = 0;
            this.mStart = start;
            this.mCurrentPosition = start;
            if (start > max || start < min) {
                startSpringback(start, start > max ? max : min, velocity2);
                return;
            }
            this.mFlingMaxRange = max;
            this.mFlingMinRange = min;
            this.mState = 0;
            this.mFlingEstimateUtils.setParams(start, velocity2, ReboundOverScroller.sRestThresholdVelocity, (float) mFlingConfig.friction);
            double totalDistance = 0.0d;
            if (velocity2 != 0) {
                int estimatedDuration = (int) this.mFlingEstimateUtils.getEstimatedDuration();
                this.mSplineDuration = estimatedDuration;
                this.mDuration = estimatedDuration;
                totalDistance = this.mFlingEstimateUtils.getEstimatedValue();
            }
            this.mSplineDistance = (int) (Math.signum(velocity2) * totalDistance);
            this.mFinal = this.mSplineDistance + start;
            if (this.mFinal < min) {
                this.mFinal = min;
            }
            if (this.mFinal > max) {
                this.mFinal = max;
            }
            this.mStartTime = SystemClock.uptimeMillis();
            this.mSpring.setCurrentValue(start);
            this.mSpring.setVelocity(velocity2);
            this.mSpring.setSpringConfig(mFlingConfig);
            this.mSpring.setPreciseEnd(true);
            this.mSpring.setRestSpeedThreshold(ReboundOverScroller.sRestThresholdVelocity);
            this.mSpring.setRestDisplacementThreshold(this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdMore);
            this.mSpring.setEndValue(start >= max ? min : max);
        }

        void notifyEdgeReached(int start, int end, int over) {
            if (this.mState == 0) {
                this.mOver = over;
                float v = (float) this.mSpring.getVelocity();
                this.mSpring.setSpringConfig(mBounceConfig);
                this.mState = 3;
                this.mStart = start;
                this.mStartTime = SystemClock.uptimeMillis();
                this.mSpring.setCurrentValue(start);
                this.mSpring.setVelocity(v);
                this.mSpring.setPreciseEnd(true);
                this.mSpring.setRestSpeedThreshold(ReboundOverScroller.sRestThresholdVelocity);
                this.mSpring.setRestDisplacementThreshold(this.mRestDisplacementThreshold > 0 ? this.mRestDisplacementThreshold : ReboundOverScroller.sRestDisplacementThresholdMore);
                this.mSpring.setEndValue(end);
                this.mFinal = end;
                return;
            }
            if (this.mState == 4) {
                this.mCurrentPosition = 0;
                this.mFinal = 0;
                this.mFinished = true;
            }
        }

        boolean continueToSpringBack() {
            switch (this.mState) {
                case 0:
                    if (this.mCurrentPosition < this.mFlingMinRange || (this.mCurrentPosition > this.mFlingMaxRange && this.mVelocity != 0.0f)) {
                        if (this.mFlingListener != null && this.mFlingListener.get() != null) {
                            this.mFlingListener.get().continueToSpringBack();
                        }
                        int maxFlingPosition = this.mFlingMaxRange + this.mOver;
                        if (this.mCurrentPosition < this.mFlingMinRange) {
                            if (this.mCurrentPosition > maxFlingPosition) {
                                notifyEdgeReached(maxFlingPosition, this.mFlingMinRange, this.mOver);
                            } else {
                                notifyEdgeReached(this.mCurrentPosition, this.mFlingMinRange, this.mOver);
                            }
                        }
                        if (this.mCurrentPosition > this.mFlingMaxRange) {
                            if (this.mCurrentPosition > maxFlingPosition) {
                                notifyEdgeReached(maxFlingPosition, this.mFlingMaxRange, this.mOver);
                                break;
                            } else {
                                notifyEdgeReached(this.mCurrentPosition, this.mFlingMaxRange, this.mOver);
                                break;
                            }
                        }
                    }
                    break;
            }
            return false;
        }

        protected boolean overScrollBy() {
            if (this.mCurrentPosition <= this.mOver + this.mFlingMaxRange && this.mCurrentPosition >= this.mFlingMinRange - this.mOver) {
                return false;
            }
            return true;
        }

        boolean update() {
            long current = SystemClock.uptimeMillis();
            if (this.mState == 4) {
                long elapsedTime = current - this.mStartTime;
                if (elapsedTime < this.mDuration) {
                    float fraction = elapsedTime / this.mDuration;
                    float interpolated = this.mInp.getInterpolation(fraction);
                    if (!this.mFinished) {
                        updateScroll(interpolated);
                    }
                    return true;
                }
                finish();
                return false;
            }
            this.mSpring.advance((current - this.mStartTime) / 1000.0d);
            float velocity = (float) this.mSpring.getVelocity();
            this.mCurrVelocity = velocity;
            this.mVelocity = velocity;
            this.mStartTime = current;
            switch (this.mState) {
                case 0:
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if (continueToSpringBack()) {
                        this.mCurrentPosition = this.mFinal;
                    } else if (this.mSpring.isAtRest()) {
                        this.mFinal = this.mCurrentPosition;
                    }
                    return !this.mSpring.isAtRest();
                case 1:
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if (!this.mSpring.isAtRest()) {
                        return true;
                    }
                    this.mCurrentPosition = 0;
                    if (!this.mSpring.isAtRest()) {
                        this.mSpring.setAtRest();
                    }
                    return false;
                case 2:
                default:
                    return true;
                case 3:
                    this.mCurrentPosition = (int) Math.round(this.mSpring.getCurrentValue());
                    if (overScrollBy()) {
                        if (!this.mSpring.isAtRest()) {
                            this.mSpring.setAtRest();
                        }
                        if (this.mCurrentPosition < this.mFlingMinRange) {
                            this.mCurrentPosition = this.mFlingMinRange - this.mOver;
                            springback(this.mCurrentPosition, this.mFlingMinRange, this.mFlingMaxRange);
                        } else if (this.mCurrentPosition > this.mFlingMaxRange) {
                            this.mCurrentPosition = this.mFlingMaxRange + this.mOver;
                            springback(this.mCurrentPosition, this.mFlingMinRange, this.mFlingMaxRange);
                        }
                    }
                    if (!this.mSpring.isAtRest()) {
                        return true;
                    }
                    this.mCurrentPosition = 0;
                    if (!this.mSpring.isAtRest()) {
                        this.mSpring.setAtRest();
                    }
                    return false;
            }
        }

        protected void getSplineDistance(int velocity) {
            double totalDistance = 0.0d;
            if (velocity != 0) {
                this.mSplineDuration = getSplineFlingDuration(velocity);
                totalDistance = getSplineFlingDistance(velocity);
            }
            this.mSplineDistance = (int) (Math.signum(velocity) * totalDistance);
        }

        private double getSplineDeceleration(int velocity) {
            return Math.log((Math.abs(velocity) * INFLEXION) / (this.mFlingFriction * this.mPhysicalCoeff));
        }

        private double getSplineFlingDistance(int velocity) {
            double l = getSplineDeceleration(velocity);
            double decelMinusOne = DECELERATION_RATE - 1.0d;
            return this.mFlingFriction * this.mPhysicalCoeff * Math.exp((DECELERATION_RATE / decelMinusOne) * l);
        }

        private int getSplineFlingDuration(int velocity) {
            double l = getSplineDeceleration(velocity);
            double decelMinusOne = DECELERATION_RATE - 1.0d;
            return (int) (Math.exp(l / decelMinusOne) * 1000.0d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFlingListener(FlingListener listener) {
            if (listener != null) {
                this.mFlingListener = new SoftReference<>(listener);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFlingListener() {
            if (this.mFlingListener != null) {
                this.mFlingListener.clear();
                this.mFlingListener = null;
            }
        }
    }

    public void create() {
        destroy();
        this.mSpringSystem = SpringSystem.create();
    }

    public void destroy() {
        if (this.mSpringSystem != null) {
            this.mSpringSystem.removeAllListeners();
            this.mSpringSystem = null;
        }
    }

    public void addListener(ScrollerListener listener) {
        if (listener != null) {
            this.mListener = new SoftReference<>(listener);
        }
    }

    public void start(ScrollerListener listener) {
        addListener(listener);
        start();
    }

    public void start() {
        if (this.mSpringSystem == null) {
            this.mSpringSystem = SpringSystem.create();
        }
        this.mSystemListener = new SpringSystemListener() { // from class: vivo.app.springkit.scorller.ReboundOverScroller.1
            @Override // vivo.app.springkit.rebound.SpringSystemListener
            public void onBeforeIntegrate(BaseSpringSystem springSystem) {
            }

            @Override // vivo.app.springkit.rebound.SpringSystemListener
            public void onAfterIntegrate(BaseSpringSystem springSystem) {
                if (ReboundOverScroller.this.computeScrollOffset()) {
                    if (ReboundOverScroller.this.mListener != null && ReboundOverScroller.this.mListener.get() != null) {
                        ((ScrollerListener) ReboundOverScroller.this.mListener.get()).update();
                        return;
                    }
                    return;
                }
                if (ReboundOverScroller.this.mListener != null && ReboundOverScroller.this.mListener.get() != null) {
                    ((ScrollerListener) ReboundOverScroller.this.mListener.get()).stop();
                }
                ReboundOverScroller.this.cancel();
            }
        };
        this.mSpringSystem.activateSpring(this.mSystemListener);
    }

    public void cancel() {
        if (this.mListener != null) {
            this.mListener.clear();
            this.mListener = null;
        }
        if (this.mSpringSystem != null) {
            this.mSpringSystem.removeAllListeners();
            if (this.mSystemListener != null) {
                this.mSystemListener = null;
            }
        }
    }

    public void addFlingListener(FlingListener listener) {
        this.mScrollerX.addFlingListener(listener);
        this.mScrollerY.addFlingListener(listener);
    }

    public void removeFlingListener() {
        this.mScrollerX.removeFlingListener();
        this.mScrollerY.removeFlingListener();
    }

    static class ViscousFluidInterpolator implements Interpolator {
        private static final float VISCOUS_FLUID_NORMALIZE = 1.0f / viscousFluid(1.0f);
        private static final float VISCOUS_FLUID_OFFSET = 1.0f - (VISCOUS_FLUID_NORMALIZE * viscousFluid(1.0f));
        private static final float VISCOUS_FLUID_SCALE = 8.0f;

        ViscousFluidInterpolator() {
        }

        private static float viscousFluid(float x) {
            float x2 = x * VISCOUS_FLUID_SCALE;
            if (x2 < 1.0f) {
                return x2 - (1.0f - ((float) Math.exp(-x2)));
            }
            return 0.36787945f + ((1.0f - 0.36787945f) * (1.0f - ((float) Math.exp(1.0f - x2))));
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float input) {
            float interpolated = VISCOUS_FLUID_NORMALIZE * viscousFluid(input);
            if (interpolated > 0.0f) {
                return VISCOUS_FLUID_OFFSET + interpolated;
            }
            return interpolated;
        }
    }
}
