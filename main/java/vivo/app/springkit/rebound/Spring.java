package vivo.app.springkit.rebound;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import vivo.app.springkit.utils.VivoUtils;

/* loaded from: classes5.dex */
public class Spring {
    private static int ID = 0;
    private static double MAX_DELTA_TIME_SEC = 0.064d;
    private static final double MAX_SEC = 0.017d;
    private static final double MIN_SEC = 0.016d;
    private static final double SOLVER_TIMESTEP_SEC = 0.001d;
    private static final String TAG = "ReboundSpring";
    private double mEndValue;
    private final String mId;
    private boolean mIsEffectSpringSystem;
    private boolean mOvershootClampingEnabled;
    private SpringConfig mSpringConfig;
    private BaseSpringSystem mSpringSystem;
    private double mStartValue;
    private WeakReference<Context> mContextWeakReference = null;
    private final PhysicsState mCurrentState = new PhysicsState();
    private final PhysicsState mPreviousState = new PhysicsState();
    private final PhysicsState mTempState = new PhysicsState();
    private boolean mWasAtRest = true;
    private double mRestSpeedThreshold = 0.005d;
    private double mDisplacementFromRestThreshold = 0.005d;
    private CopyOnWriteArraySet<SpringListener> mListeners = new CopyOnWriteArraySet<>();
    private double mTimeAccumulator = 0.0d;
    private boolean mIsPreciseEnd = true;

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
        setMaxDeltaTimeSec();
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

    public void advance(double realDeltaTime) {
        boolean isAtRest;
        boolean isAtRest2;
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
        double dAcceleration = this.mCurrentState.velocity;
        double cVelocity = this.mTempState.position;
        double cAcceleration = this.mTempState.velocity;
        while (true) {
            isAtRest = isAtRest3;
            double adjustedDeltaTime2 = adjustedDeltaTime;
            if (this.mTimeAccumulator < SOLVER_TIMESTEP_SEC) {
                break;
            }
            this.mTimeAccumulator -= SOLVER_TIMESTEP_SEC;
            if (this.mTimeAccumulator < SOLVER_TIMESTEP_SEC) {
                this.mPreviousState.position = position;
                this.mPreviousState.velocity = dAcceleration;
            }
            double aVelocity = dAcceleration;
            double aAcceleration = ((this.mEndValue - cVelocity) * tension) - (friction * dAcceleration);
            double tempPosition = position + (aVelocity * SOLVER_TIMESTEP_SEC * 0.5d);
            double tempPosition2 = aAcceleration * SOLVER_TIMESTEP_SEC;
            double tempVelocity = (tempPosition2 * 0.5d) + dAcceleration;
            double bAcceleration = ((this.mEndValue - tempPosition) * tension) - (friction * tempVelocity);
            double tempPosition3 = position + (tempVelocity * SOLVER_TIMESTEP_SEC * 0.5d);
            double tempPosition4 = bAcceleration * SOLVER_TIMESTEP_SEC;
            double tempVelocity2 = dAcceleration + (tempPosition4 * 0.5d);
            double cAcceleration2 = ((this.mEndValue - tempPosition3) * tension) - (friction * tempVelocity2);
            double tempPosition5 = position + (tempVelocity2 * SOLVER_TIMESTEP_SEC);
            double tempVelocity3 = dAcceleration + (cAcceleration2 * SOLVER_TIMESTEP_SEC);
            double velocity = dAcceleration;
            double velocity2 = this.mEndValue;
            double dAcceleration2 = ((velocity2 - tempPosition5) * tension) - (friction * tempVelocity3);
            double dxdt = (aVelocity + ((tempVelocity + tempVelocity2) * 2.0d) + tempVelocity3) * 0.16666666666666666d;
            double dvdt = (aAcceleration + ((bAcceleration + cAcceleration2) * 2.0d) + dAcceleration2) * 0.16666666666666666d;
            position += dxdt * SOLVER_TIMESTEP_SEC;
            isAtRest3 = isAtRest;
            adjustedDeltaTime = adjustedDeltaTime2;
            dAcceleration = velocity + (SOLVER_TIMESTEP_SEC * dvdt);
            cAcceleration = tempVelocity3;
            cVelocity = tempPosition5;
        }
        this.mTempState.position = cVelocity;
        this.mTempState.velocity = cAcceleration;
        this.mCurrentState.position = position;
        this.mCurrentState.velocity = dAcceleration;
        if (this.mTimeAccumulator > 0.0d) {
            interpolate(this.mTimeAccumulator / SOLVER_TIMESTEP_SEC);
        }
        if (isAtRest() || (this.mOvershootClampingEnabled && isOvershooting())) {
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

    public Spring setInterpolatorRest() {
        this.mEndValue = this.mCurrentState.position;
        this.mTempState.position = this.mCurrentState.position;
        this.mCurrentState.velocity = 0.0d;
        this.mTimeAccumulator = 0.0d;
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

    public boolean currentValueIsApproximately(double value) {
        return Math.abs(getCurrentValue() - value) <= getRestDisplacementThreshold();
    }

    public void setContext(Context context) {
        this.mContextWeakReference = new WeakReference<>(context);
    }

    public void setPreciseEnd(boolean flag) {
        this.mIsPreciseEnd = flag;
    }

    private void setMaxDeltaTimeSec() {
        Context context;
        if (this.mContextWeakReference == null || (context = this.mContextWeakReference.get()) == null) {
            return;
        }
        int rate = VivoUtils.getRefreshRate(context);
        switch (rate) {
            case 30:
                MAX_DELTA_TIME_SEC = 0.125d;
                break;
            case 60:
                MAX_DELTA_TIME_SEC = 0.064d;
                break;
            case 72:
                MAX_DELTA_TIME_SEC = 0.052d;
                break;
            case 90:
                MAX_DELTA_TIME_SEC = 0.041d;
                break;
            case 120:
                MAX_DELTA_TIME_SEC = 0.032d;
                break;
            case 144:
                MAX_DELTA_TIME_SEC = 0.026d;
                break;
        }
    }
}
