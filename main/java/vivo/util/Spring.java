package vivo.util;

import android.os.SystemProperties;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import com.vivo.vspa.promotion.IPromotionManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes5.dex */
public class Spring {
    private static final double MAX_DELTA_TIME_SEC = 0.064d;
    private static final double MAX_SEC = 0.017d;
    private static final double MIN_SEC = 0.016d;
    private static final IPromotionManager PROMOTION;
    private static final double SOLVER_TIMESTEP_SEC = 0.001d;
    private static final String TAG = "SpringDebug";
    private double mEndValue;
    private final String mId;
    private boolean mIsEffectSpringSystem;
    private boolean mOvershootClampingEnabled;
    private SpringConfig mSpringConfig;
    private BaseSpringSystem mSpringSystem;
    private double mStartValue;
    private static final boolean FLING_STOP_IN_SINGLE_ZERO = SystemProperties.getBoolean("persist.debug.fling_stop_in_single_zero", false);
    private static final boolean SPRING_DEBUG_LOG = SystemProperties.getBoolean("persist.debug.spring_debug_log", false);
    private static int ID = 0;
    private boolean mAdvanceTime = false;
    private boolean mIsPreciseEnd = true;
    private final PhysicsState mCurrentState = new PhysicsState();
    private final PhysicsState mPreviousState = new PhysicsState();
    private final PhysicsState mTempState = new PhysicsState();
    private boolean mWasAtRest = true;
    private double mRestSpeedThreshold = 0.005d;
    private double mDisplacementFromRestThreshold = 0.005d;
    private CopyOnWriteArraySet<SpringListener> mListeners = new CopyOnWriteArraySet<>();
    private double mTimeAccumulator = 0.0d;
    private double mLastPosition = 0.0d;
    private double mDeltaZeroCount = 0.0d;
    private int mLastDelta = -100;

    static {
        PROMOTION = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null ? VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createPromotionManager() : null;
    }

    private static class PhysicsState {
        double position;
        double velocity;

        /* synthetic */ PhysicsState(PhysicsStateIA physicsStateIA) {
            this();
        }

        private PhysicsState() {
        }
    }

    public Spring() {
        this.mIsEffectSpringSystem = true;
        StringBuilder sbAppend = new StringBuilder().append("spring:");
        int i = ID;
        ID = i + 1;
        this.mId = sbAppend.append(i).toString();
        this.mIsEffectSpringSystem = false;
        setSpringConfig(SpringConfig.defaultConfig);
    }

    Spring(BaseSpringSystem springSystem) {
        this.mIsEffectSpringSystem = true;
        if (springSystem == null) {
            throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
        }
        this.mSpringSystem = springSystem;
        StringBuilder sbAppend = new StringBuilder().append("spring:");
        int i = ID;
        ID = i + 1;
        this.mId = sbAppend.append(i).toString();
        this.mIsEffectSpringSystem = true;
        setSpringConfig(SpringConfig.defaultConfig);
    }

    public void destroy() {
        this.mListeners.clear();
        if (this.mIsEffectSpringSystem) {
            this.mSpringSystem.deregisterSpring(this);
        }
    }

    public void destroyActive() {
        if (this.mIsEffectSpringSystem) {
            this.mSpringSystem.deregisterActive(this);
        }
    }

    public String getId() {
        return this.mId;
    }

    public Spring setSpringConfig(SpringConfig springConfig) {
        if (springConfig == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.mSpringConfig = springConfig;
        return this;
    }

    public SpringConfig getSpringConfig() {
        return this.mSpringConfig;
    }

    public Spring setCurrentValue(double currentValue) {
        return setCurrentValue(currentValue, true);
    }

    public Spring setCurrentValue(double currentValue, boolean setAtRest) {
        this.mStartValue = currentValue;
        this.mCurrentState.position = currentValue;
        if (this.mIsEffectSpringSystem) {
            this.mSpringSystem.activateSpring(getId());
        }
        if (setAtRest) {
            setAtRest();
        }
        return this;
    }

    public double getStartValue() {
        return this.mStartValue;
    }

    public double getCurrentValue() {
        return this.mCurrentState.position;
    }

    public double getCurrentDisplacementDistance() {
        return getDisplacementDistanceForState(this.mCurrentState);
    }

    private double getDisplacementDistanceForState(PhysicsState state) {
        return Math.abs(this.mEndValue - state.position);
    }

    public Spring setEndValue(double endValue) {
        if (this.mEndValue == endValue && isAtRest()) {
            return this;
        }
        this.mStartValue = getCurrentValue();
        this.mEndValue = endValue;
        if (this.mIsEffectSpringSystem) {
            this.mSpringSystem.activateSpring(getId());
        }
        Iterator<SpringListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            SpringListener listener = it.next();
            listener.onSpringEndStateChange(this);
        }
        return this;
    }

    public double getEndValue() {
        return this.mEndValue;
    }

    public Spring setVelocity(double velocity) {
        if (velocity == this.mCurrentState.velocity) {
            return this;
        }
        this.mCurrentState.velocity = velocity;
        if (this.mIsEffectSpringSystem) {
            this.mSpringSystem.activateSpring(getId());
        }
        return this;
    }

    public double getVelocity() {
        return this.mCurrentState.velocity;
    }

    public Spring setRestSpeedThreshold(double restSpeedThreshold) {
        this.mRestSpeedThreshold = restSpeedThreshold;
        return this;
    }

    public double getRestSpeedThreshold() {
        return this.mRestSpeedThreshold;
    }

    public Spring setRestDisplacementThreshold(double displacementFromRestThreshold) {
        this.mDisplacementFromRestThreshold = displacementFromRestThreshold;
        return this;
    }

    public double getRestDisplacementThreshold() {
        return this.mDisplacementFromRestThreshold;
    }

    public Spring setOvershootClampingEnabled(boolean overshootClampingEnabled) {
        this.mOvershootClampingEnabled = overshootClampingEnabled;
        return this;
    }

    public boolean isOvershootClampingEnabled() {
        return this.mOvershootClampingEnabled;
    }

    public boolean isOvershooting() {
        return this.mSpringConfig.tension > 0.0d && ((this.mStartValue < this.mEndValue && getCurrentValue() > this.mEndValue) || (this.mStartValue > this.mEndValue && getCurrentValue() < this.mEndValue));
    }

    public void setAdvanceTime(boolean advanceTime) {
        this.mAdvanceTime = advanceTime;
    }

    public void advance(double realDeltaTime) {
        double tempVelocity;
        boolean isAtRest;
        String str;
        boolean isAtRest2;
        String str2 = TAG;
        if (realDeltaTime < SOLVER_TIMESTEP_SEC) {
            if (SPRING_DEBUG_LOG) {
                VLog.d(TAG, "advance, realDeltaTime = " + realDeltaTime);
                return;
            }
            return;
        }
        boolean isAtRest3 = isAtRest();
        if (isAtRest3 && this.mWasAtRest) {
            return;
        }
        double adjustedDeltaTime = realDeltaTime;
        if (realDeltaTime > MAX_DELTA_TIME_SEC) {
            adjustedDeltaTime = MAX_DELTA_TIME_SEC;
        }
        this.mTimeAccumulator += adjustedDeltaTime;
        double tension = this.mSpringConfig.tension;
        double friction = this.mSpringConfig.friction;
        double position = this.mCurrentState.position;
        double velocity = this.mCurrentState.velocity;
        double tempPosition = this.mTempState.position;
        double tempPosition2 = this.mTempState.velocity;
        if (PROMOTION == null) {
            tempVelocity = tempPosition2;
        } else {
            tempVelocity = tempPosition2;
            double tempVelocity2 = adjustedDeltaTime * 1000000.0d;
            PROMOTION.onSpringAdvanced((long) tempVelocity2);
        }
        double cVelocity = tempPosition;
        double adjustedDeltaTime2 = position;
        double dAcceleration = velocity;
        double cAcceleration = tempVelocity;
        while (true) {
            isAtRest = isAtRest3;
            str = str2;
            if (this.mTimeAccumulator < SOLVER_TIMESTEP_SEC) {
                break;
            }
            this.mTimeAccumulator -= SOLVER_TIMESTEP_SEC;
            if (this.mTimeAccumulator < SOLVER_TIMESTEP_SEC) {
                this.mPreviousState.position = adjustedDeltaTime2;
                this.mPreviousState.velocity = dAcceleration;
            }
            double aVelocity = dAcceleration;
            double tempVelocity3 = this.mEndValue;
            double aAcceleration = ((tempVelocity3 - cVelocity) * tension) - (friction * dAcceleration);
            double tempPosition3 = adjustedDeltaTime2 + (aVelocity * SOLVER_TIMESTEP_SEC * 0.5d);
            double tempPosition4 = aAcceleration * SOLVER_TIMESTEP_SEC;
            double tempVelocity4 = (tempPosition4 * 0.5d) + dAcceleration;
            double bAcceleration = ((this.mEndValue - tempPosition3) * tension) - (friction * tempVelocity4);
            double tempPosition5 = adjustedDeltaTime2 + (tempVelocity4 * SOLVER_TIMESTEP_SEC * 0.5d);
            double tempPosition6 = bAcceleration * SOLVER_TIMESTEP_SEC;
            double tempVelocity5 = dAcceleration + (tempPosition6 * 0.5d);
            double cAcceleration2 = ((this.mEndValue - tempPosition5) * tension) - (friction * tempVelocity5);
            double tempPosition7 = adjustedDeltaTime2 + (tempVelocity5 * SOLVER_TIMESTEP_SEC);
            double tempVelocity6 = dAcceleration + (cAcceleration2 * SOLVER_TIMESTEP_SEC);
            double velocity2 = dAcceleration;
            double velocity3 = this.mEndValue;
            double dAcceleration2 = ((velocity3 - tempPosition7) * tension) - (friction * tempVelocity6);
            double dxdt = (aVelocity + ((tempVelocity4 + tempVelocity5) * 2.0d) + tempVelocity6) * 0.16666666666666666d;
            double dvdt = (aAcceleration + ((bAcceleration + cAcceleration2) * 2.0d) + dAcceleration2) * 0.16666666666666666d;
            adjustedDeltaTime2 += dxdt * SOLVER_TIMESTEP_SEC;
            str2 = str;
            isAtRest3 = isAtRest;
            cAcceleration = tempVelocity6;
            cVelocity = tempPosition7;
            dAcceleration = velocity2 + (dvdt * SOLVER_TIMESTEP_SEC);
        }
        double bVelocity = cAcceleration;
        this.mTempState.position = cVelocity;
        this.mTempState.velocity = bVelocity;
        this.mCurrentState.position = adjustedDeltaTime2;
        this.mCurrentState.velocity = dAcceleration;
        double tempPosition8 = this.mTimeAccumulator;
        if (tempPosition8 > 0.0d) {
            interpolate(this.mTimeAccumulator / SOLVER_TIMESTEP_SEC);
        }
        this.mTimeAccumulator = 0.0d;
        boolean over = false;
        if (tension == 0.0d) {
            int delta = (int) Math.abs(Math.round(this.mCurrentState.position) - Math.round(this.mLastPosition));
            if (delta == 0) {
                this.mDeltaZeroCount += 1.0d;
            } else {
                this.mDeltaZeroCount = 0.0d;
            }
            this.mLastPosition = this.mCurrentState.position;
            if (FLING_STOP_IN_SINGLE_ZERO && this.mDeltaZeroCount >= 1.0d && Math.abs(this.mLastDelta) <= 2 && Math.abs(this.mLastDelta) >= 1 && Math.abs(this.mCurrentState.velocity) < 500.0d) {
                over = true;
                if (SPRING_DEBUG_LOG) {
                    VLog.d(str, "Stop in single zero.");
                }
            }
            this.mLastDelta = delta;
        }
        if (isAtRest() || ((this.mOvershootClampingEnabled && isOvershooting()) || over)) {
            this.mDeltaZeroCount = 0.0d;
            this.mLastPosition = 0.0d;
            this.mLastDelta = -100;
            if (!this.mIsPreciseEnd || tension <= 0.0d) {
                this.mEndValue = this.mCurrentState.position;
                this.mStartValue = this.mEndValue;
            } else {
                this.mStartValue = this.mEndValue;
                this.mCurrentState.position = this.mEndValue;
            }
            setVelocity(0.0d);
            isAtRest2 = true;
        } else {
            isAtRest2 = isAtRest;
        }
        boolean notifyActivate = false;
        if (this.mWasAtRest) {
            this.mWasAtRest = false;
            notifyActivate = true;
        }
        boolean notifyAtRest = false;
        if (isAtRest2) {
            this.mWasAtRest = true;
            notifyAtRest = true;
        }
        Iterator<SpringListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            SpringListener listener = it.next();
            if (notifyActivate) {
                listener.onSpringActivate(this);
            }
            listener.onSpringUpdate(this);
            if (notifyAtRest) {
                listener.onSpringAtRest(this);
            }
        }
    }

    public boolean systemShouldAdvance() {
        return (isAtRest() && wasAtRest()) ? false : true;
    }

    public boolean wasAtRest() {
        return this.mWasAtRest;
    }

    public boolean isAtRest() {
        return Math.abs(this.mCurrentState.velocity) <= this.mRestSpeedThreshold && (getDisplacementDistanceForState(this.mCurrentState) <= this.mDisplacementFromRestThreshold || this.mSpringConfig.tension == 0.0d);
    }

    public Spring setAtRest() {
        this.mEndValue = this.mCurrentState.position;
        this.mTempState.position = this.mCurrentState.position;
        this.mCurrentState.velocity = 0.0d;
        return this;
    }

    private void interpolate(double alpha) {
        this.mCurrentState.position = (this.mCurrentState.position * alpha) + (this.mPreviousState.position * (1.0d - alpha));
        this.mCurrentState.velocity = (this.mCurrentState.velocity * alpha) + (this.mPreviousState.velocity * (1.0d - alpha));
    }

    public Spring addListener(SpringListener newListener) {
        if (newListener == null) {
            throw new IllegalArgumentException("newListener is required");
        }
        this.mListeners.add(newListener);
        return this;
    }

    public Spring removeListener(SpringListener listenerToRemove) {
        if (listenerToRemove == null) {
            throw new IllegalArgumentException("listenerToRemove is required");
        }
        this.mListeners.remove(listenerToRemove);
        return this;
    }

    public Spring removeAllListeners() {
        this.mListeners.clear();
        return this;
    }

    public int getListenerCount() {
        return this.mListeners.size();
    }

    public boolean currentValueIsApproximately(double value) {
        return Math.abs(getCurrentValue() - value) <= getRestDisplacementThreshold();
    }

    public void setPreciseEnd(boolean flag) {
        this.mIsPreciseEnd = flag;
    }
}
