package vivo.app.springkit.rebound.duration;

/* loaded from: classes5.dex */
public class FlingEstimateUtils {
    private float mEstimateDuration;
    private float mEstimateValue;
    private float mSignum;
    private static int sRestThresholdVelocity = 25;
    private static int sRestDisplacementThreshold = 5;
    private float mVelocityThreshold = Float.MIN_VALUE;
    private float mStartVelocity = Float.MIN_VALUE;
    private float mStartValue = 0.0f;
    private float mFriction = 2.2f;

    public void setParams(float startVelocity) {
        setParams(0.0f, startVelocity, sRestThresholdVelocity, this.mFriction);
    }

    public void setParams(float startVelocity, float friction) {
        setParams(0.0f, startVelocity, sRestThresholdVelocity, friction);
    }

    public void setParams(float start, float startVelocity, float velocityThreshold, float friction) {
        this.mVelocityThreshold = velocityThreshold;
        this.mStartVelocity = Math.abs(startVelocity);
        this.mFriction = friction;
        this.mSignum = Math.signum(startVelocity);
        this.mStartValue = start;
    }

    public float getEstimatedDuration() {
        if (this.mStartVelocity == 0.0f || this.mFriction == 0.0f) {
            return 0.0f;
        }
        this.mEstimateDuration = (float) (Math.log(this.mVelocityThreshold / this.mStartVelocity) / this.mFriction);
        this.mEstimateDuration = Math.abs(this.mEstimateDuration);
        return this.mEstimateDuration * 1000.0f;
    }

    public float getEstimatedValue() {
        if (this.mStartVelocity == 0.0f || this.mFriction == 0.0f) {
            return 0.0f;
        }
        this.mEstimateValue = getX(this.mEstimateDuration);
        return this.mEstimateValue;
    }

    public float getX(float t) {
        return this.mSignum * ((float) ((this.mStartVelocity / (-this.mFriction)) * (Math.exp((-this.mFriction) * t) - 1.0d)));
    }
}
