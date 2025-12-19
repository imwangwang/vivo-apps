package vivo.app.springkit.rebound.duration;

import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import vivo.app.springkit.rebound.SpringConfig;
import vivo.app.springkit.utils.VivoUtils;

/* loaded from: classes5.dex */
public class SpringEstimateUtils {
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0f;
    private static final String TAG = "SpringEstimateUtils";
    private static final float THRESHOLD_MULTIPLIER = 0.75f;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5d;
    private WeakReference<Context> mContextWeakReference;
    private Solution mSolution;
    private float mMinVisibleChange = 1.0f;
    protected float mValueThreshold = Float.MIN_VALUE;
    protected float mVelocityThreshold = Float.MIN_VALUE;
    protected float mEndPosition = 0.0f;
    protected float mStartPosition = 0.0f;
    protected long mStartTime = 0;
    protected float mStartVelocity = 0.0f;
    public float mDamping = 15.0f;
    public float mStiffness = 800.0f;
    public float mMass = 1.0f;
    private float DELTA_TIME_SEC = 16.0f;

    public SpringEstimateUtils(Context context) {
        this.mContextWeakReference = null;
        this.mContextWeakReference = new WeakReference<>(context);
        setValueThreshold(getValueThreshold());
    }

    public void setParams(int start, int end, SpringConfig config) {
        setParams(start, end, 0, config, this.mValueThreshold, this.mVelocityThreshold);
    }

    public void setParams(int start, int end, int velocity, SpringConfig config) {
        setParams(start, end, velocity, config, this.mValueThreshold, this.mVelocityThreshold);
    }

    public void setParams(float start, float end, int velocity, SpringConfig config, float valueThreshold, float velocityThreshold) {
        setMaxDeltaTimeSec();
        this.mMass = 1.0f;
        this.mStiffness = Math.min(Math.max(1.0f, (float) config.tension), 999.0f);
        this.mDamping = Math.min(Math.max(1.0f, (float) config.friction), 99.0f);
        this.mSolution = null;
        this.mStartPosition = start;
        this.mEndPosition = end;
        this.mStartVelocity = velocity;
        this.mStartTime = 0L;
        setValueThreshold(valueThreshold, velocityThreshold);
        this.mSolution = solve(this.mStartPosition - this.mEndPosition, this.mStartVelocity);
        this.mStartTime = SystemClock.elapsedRealtime();
    }

    private abstract class Solution {
        protected float mDDX = 0.0f;
        protected float mDX = 0.0f;
        protected float mDuration = 0.0f;
        protected float mXt = 0.0f;
        private float[] mXDist = new float[17];

        public abstract void doEstimateDuration();

        public abstract float estimateDuration();

        public abstract float getDDX(float f);

        public abstract float getDX(float f);

        public abstract float getFirstExtremumX();

        public abstract float getX(float f);

        protected Solution() {
        }

        private float getStartTForX(float x, float startT, float endT) {
            float delta = (endT - startT) / SpringEstimateUtils.this.DELTA_TIME_SEC;
            boolean bIncremental = getDX((endT + startT) / 2.0f) > 0.0f;
            for (int i = 1; i < 17; i++) {
                float xRange = this.mXDist[i] - this.mXDist[i - 1];
                if (bIncremental && this.mXDist[i] >= x) {
                    if (xRange == 0.0f) {
                        return ((i - 1) * delta) + startT;
                    }
                    return (((i - 1) + ((x - this.mXDist[i - 1]) / xRange)) * delta) + startT;
                }
                if (!bIncremental && this.mXDist[i] <= x) {
                    if (xRange == 0.0f) {
                        return ((i - 1) * delta) + startT;
                    }
                    return ((i - ((this.mXDist[i] - x) / xRange)) * delta) + startT;
                }
            }
            return endT;
        }

        public float doIterate(float startT, float endT) {
            float xT;
            boolean found;
            float deltaT = (endT - startT) / SpringEstimateUtils.this.DELTA_TIME_SEC;
            float xT2 = SpringEstimateUtils.this.mValueThreshold;
            for (int i = 0; i < 17; i++) {
                this.mXDist[i] = getX((i * deltaT) + startT);
            }
            int i2 = 1;
            while (true) {
                if (i2 >= 17) {
                    xT = xT2;
                    found = false;
                    break;
                }
                if ((this.mXDist[i2 - 1] - SpringEstimateUtils.this.mValueThreshold) * (this.mXDist[i2] - SpringEstimateUtils.this.mValueThreshold) < 0.0f) {
                    float xT3 = SpringEstimateUtils.this.mValueThreshold;
                    xT = xT3;
                    found = true;
                    break;
                }
                if ((this.mXDist[i2 - 1] + SpringEstimateUtils.this.mValueThreshold) * (this.mXDist[i2] + SpringEstimateUtils.this.mValueThreshold) < 0.0f) {
                    float xT4 = -SpringEstimateUtils.this.mValueThreshold;
                    xT = xT4;
                    found = true;
                    break;
                }
                i2++;
            }
            if (!found) {
                return startT;
            }
            float startT2 = getStartTForX(xT, startT, endT);
            float endT2 = endT;
            while (Math.abs(getX(startT2)) < SpringEstimateUtils.this.mValueThreshold && endT2 - startT2 >= 0.0625f) {
                endT2 = startT2;
                float deltaT2 = (endT2 - startT) / SpringEstimateUtils.this.DELTA_TIME_SEC;
                for (int i3 = 0; i3 < 17; i3++) {
                    this.mXDist[i3] = getX((i3 * deltaT2) + startT);
                }
                startT2 = getStartTForX(xT, startT, endT2);
            }
            float i4 = 0.0f;
            float xi = getX(startT2);
            float dxi = getDX(startT2);
            while (true) {
                if (Math.abs(xi) <= SpringEstimateUtils.this.mValueThreshold) {
                    break;
                }
                float i5 = 1.0f + i4;
                if (i4 >= 999.0f) {
                    i4 = i5;
                    break;
                }
                startT2 -= xi / dxi;
                xi = getX(startT2);
                dxi = getDX(startT2);
                i4 = i5;
            }
            return getIterate(i4, startT2);
        }

        private float getIterate(float i, float startT) {
            if (i <= 999.0f) {
                return startT;
            }
            return -1.0f;
        }
    }

    private class Solution1 extends Solution {
        float f60mR;
        float mC1;
        float mC2;

        public Solution1(float c1, float c2, float r) {
            super();
            this.mC1 = c1;
            this.mC2 = c2;
            this.f60mR = r;
            doEstimateDuration();
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getX(float t) {
            this.mXt = (float) ((this.mC1 + (this.mC2 * t)) * Math.pow(2.718281828459045d, this.f60mR * t));
            return this.mXt;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDX(float t) {
            float pow = (float) Math.pow(2.718281828459045d, this.f60mR * t);
            this.mDX = (this.f60mR * (this.mC1 + (this.mC2 * t)) * pow) + (this.mC2 * pow);
            return this.mDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDDX(float t) {
            float pow = (float) Math.pow(2.718281828459045d, this.f60mR * t);
            this.mDDX = (this.f60mR * this.f60mR * (this.mC1 + (this.mC2 * t)) * pow) + (this.mC2 * 2.0f * this.f60mR * pow);
            return this.mDDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public final void doEstimateDuration() {
            float ti;
            float tInflexion = (-(((this.mC2 * 2.0f) / this.f60mR) + this.mC1)) / this.mC2;
            if (tInflexion < 0.0f || Float.isInfinite(tInflexion) || Float.isNaN(tInflexion)) {
                ti = 0.0f;
            } else {
                ti = tInflexion;
                float xi = getX(ti);
                int i = 0;
                while (SpringEstimateUtils.this.almostLessThan(Math.abs(xi), SpringEstimateUtils.this.mValueThreshold, 0.0f)) {
                    i++;
                    if (i > 999.0f) {
                        break;
                    }
                    ti = (ti + 0.0f) / 2.0f;
                    xi = getX(ti);
                }
                if (i > 999.0f) {
                    this.mDuration = ti;
                    return;
                }
            }
            float xi2 = getX(ti);
            float dxi = getDX(ti);
            int i2 = 0;
            while (SpringEstimateUtils.this.almostGreaterThan(Math.abs(xi2), SpringEstimateUtils.this.mValueThreshold, 0.0f)) {
                i2++;
                if (i2 > 999.0f) {
                    break;
                }
                ti -= xi2 / dxi;
                if (ti < 0.0f || Float.isNaN(ti) || Float.isInfinite(ti)) {
                    this.mDuration = 0.0f;
                    return;
                } else {
                    xi2 = getX(ti);
                    dxi = getDX(ti);
                }
            }
            if (i2 > 999.0f) {
                this.mDuration = -1.0f;
            } else {
                this.mDuration = ti;
            }
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float estimateDuration() {
            return this.mDuration;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getFirstExtremumX() {
            float tExtremum = (-((this.mC2 / this.f60mR) + this.mC1)) / this.mC2;
            if (tExtremum < 0.0f || Float.isInfinite(tExtremum)) {
                tExtremum = 0.0f;
            }
            return getX(tExtremum);
        }
    }

    private class Solution2 extends Solution {
        float mC1;
        float mC2;
        float mR1;
        float mR2;

        public Solution2(float c1, float c2, float r1, float r2) {
            super();
            this.mC1 = c1;
            this.mC2 = c2;
            this.mR1 = r1;
            this.mR2 = r2;
            doEstimateDuration();
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getX(float t) {
            this.mXt = (this.mC1 * ((float) Math.pow(2.718281828459045d, this.mR1 * t))) + (this.mC2 * ((float) Math.pow(2.718281828459045d, this.mR2 * t)));
            return this.mXt;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDX(float t) {
            this.mDX = (this.mC1 * this.mR1 * ((float) Math.pow(2.718281828459045d, this.mR1 * t))) + (this.mC2 * this.mR2 * ((float) Math.pow(2.718281828459045d, this.mR2 * t)));
            return this.mDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDDX(float t) {
            this.mDDX = (this.mC1 * this.mR1 * this.mR1 * ((float) Math.pow(2.718281828459045d, this.mR1 * t))) + (this.mC2 * this.mR2 * this.mR2 * ((float) Math.pow(2.718281828459045d, this.mR2 * t)));
            return this.mDDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public final void doEstimateDuration() {
            float ti;
            float tInflexion = (((float) Math.log(Math.abs((this.mC1 * this.mR1) * this.mR1))) - ((float) Math.log(Math.abs(((-this.mC2) * this.mR2) * this.mR2)))) / (this.mR2 - this.mR1);
            if (tInflexion < 0.0f || Float.isInfinite(tInflexion) || Float.isNaN(tInflexion)) {
                ti = 0.0f;
            } else {
                ti = tInflexion;
                float xi = getX(ti);
                int i = 0;
                while (SpringEstimateUtils.this.almostLessThan(Math.abs(xi), SpringEstimateUtils.this.mValueThreshold, 0.0f)) {
                    i++;
                    if (i > 999.0f) {
                        break;
                    }
                    ti = (ti + 0.0f) / 2.0f;
                    xi = getX(ti);
                }
                if (i > 999.0f) {
                    this.mDuration = ti;
                    return;
                }
            }
            float xi2 = getX(ti);
            float dxi = getDX(ti);
            int i2 = 0;
            while (SpringEstimateUtils.this.almostGreaterThan(Math.abs(xi2), SpringEstimateUtils.this.mValueThreshold, 0.0f)) {
                i2++;
                if (i2 > 999.0f) {
                    break;
                }
                ti -= xi2 / dxi;
                if (ti < 0.0f || Float.isNaN(ti) || Float.isInfinite(ti)) {
                    this.mDuration = 0.0f;
                    return;
                } else {
                    xi2 = getX(ti);
                    dxi = getDX(ti);
                }
            }
            if (i2 > 999.0f) {
                this.mDuration = -1.0f;
            } else {
                this.mDuration = ti;
            }
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float estimateDuration() {
            return this.mDuration;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getFirstExtremumX() {
            float tExtremum = (((float) Math.log(Math.abs(this.mC1 * this.mR1))) - ((float) Math.log(Math.abs((-this.mC2) * this.mR2)))) / (this.mR2 - this.mR1);
            if (tExtremum < 0.0f || Float.isInfinite(tExtremum)) {
                tExtremum = 0.0f;
            }
            return getX(tExtremum);
        }
    }

    private class Solution3 extends Solution {
        float Acos;
        float Asin;
        float m0_5D;
        float mS_D;

        public Solution3(float s, float Asin, float w, float r) {
            super();
            this.Acos = s;
            this.Asin = Asin;
            this.mS_D = w;
            this.m0_5D = r;
            doEstimateDuration();
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getX(float t) {
            this.mXt = ((float) Math.pow(2.718281828459045d, this.m0_5D * t)) * ((this.Acos * ((float) Math.cos(this.mS_D * t))) + (this.Asin * ((float) Math.sin(this.mS_D * t))));
            return this.mXt;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDX(float t) {
            float power = (float) Math.pow(2.718281828459045d, this.m0_5D * t);
            float cos0 = (float) Math.cos(this.mS_D * t);
            float sin0 = (float) Math.sin(this.mS_D * t);
            this.mDX = ((((this.Asin * this.mS_D) * cos0) - ((this.Acos * this.mS_D) * sin0)) * power) + (this.m0_5D * power * ((this.Asin * sin0) + (this.Acos * cos0)));
            return this.mDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getDDX(float t) {
            float power = (float) Math.pow(2.718281828459045d, this.m0_5D * t);
            float cos0 = (float) Math.cos(this.mS_D * t);
            float sin0 = (float) Math.sin(this.mS_D * t);
            this.mDDX = (this.m0_5D * power * (((this.Asin * this.mS_D) * cos0) - ((this.Acos * this.mS_D) * sin0))) + ((((((-this.Asin) * this.mS_D) * this.mS_D) * sin0) - (((this.Acos * this.mS_D) * this.mS_D) * cos0)) * power) + (this.m0_5D * this.m0_5D * power * ((this.Asin * sin0) + (this.Acos * cos0))) + (this.m0_5D * power * (((this.Asin * this.mS_D) * cos0) - ((this.Acos * this.mS_D) * sin0)));
            return this.mDDX;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public final void doEstimateDuration() {
            float result = -1.0f;
            float dampingRatio = (float) Math.sqrt((SpringEstimateUtils.this.mDamping * SpringEstimateUtils.this.mDamping) / ((SpringEstimateUtils.this.mMass * 4.0f) * SpringEstimateUtils.this.mStiffness));
            float naturalFreq = (float) Math.sqrt(SpringEstimateUtils.this.mStiffness / SpringEstimateUtils.this.mMass);
            float dampedFreq = ((float) Math.sqrt(1.0f - (dampingRatio * dampingRatio))) * naturalFreq;
            float halfDampedPeriod = 3.1415927f / dampedFreq;
            float phiX = (float) Math.atan(this.Asin / this.Acos);
            if (!Float.isNaN(phiX)) {
                float tx0 = ((((float) Math.acos(0.0d)) + phiX) % 3.1415927f) / this.mS_D;
                float dx0 = getDX(tx0);
                float t0 = 0.0f;
                float ti = (((((float) Math.acos(0.0d)) + ((float) Math.atan(dampedFreq / (dampingRatio * naturalFreq)))) + phiX) % 3.1415927f) / dampedFreq;
                int i = 0;
                while (true) {
                    if (Math.abs(dx0) <= SpringEstimateUtils.this.mVelocityThreshold) {
                        break;
                    }
                    int i2 = i + 1;
                    if (i >= 999.0f) {
                        i = i2;
                        break;
                    }
                    tx0 += halfDampedPeriod;
                    dx0 = getDX(tx0);
                    t0 += halfDampedPeriod;
                    ti += halfDampedPeriod;
                    i = i2;
                }
                if (i >= 999.0f) {
                    this.mDuration = -1.0f;
                    return;
                }
                if ((t0 <= ti && ti < tx0) || t0 == tx0) {
                    result = doIterate(ti, ti + halfDampedPeriod);
                } else if (t0 < tx0 && tx0 < ti) {
                    result = doIterate(Math.max(0.0f, ti - halfDampedPeriod), ti);
                }
                this.mDuration = result;
                return;
            }
            this.mDuration = 0.0f;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float estimateDuration() {
            return this.mDuration;
        }

        @Override // vivo.app.springkit.rebound.duration.SpringEstimateUtils.Solution
        public float getFirstExtremumX() {
            float dampingRatio = (float) Math.sqrt((SpringEstimateUtils.this.mDamping * SpringEstimateUtils.this.mDamping) / ((SpringEstimateUtils.this.mMass * 4.0f) * SpringEstimateUtils.this.mStiffness));
            float naturalFreq = (float) Math.sqrt(SpringEstimateUtils.this.mStiffness / SpringEstimateUtils.this.mMass);
            float dampedFreq = (float) (naturalFreq * Math.sqrt(1.0f - (dampingRatio * dampingRatio)));
            float phiX = (float) Math.atan(this.Asin / this.Acos);
            return getX((float) ((((Math.acos(0.0d) + ((float) Math.atan(dampedFreq / (dampingRatio * naturalFreq)))) + phiX) % 3.141592653589793d) / dampedFreq));
        }
    }

    private boolean almostEqual(float a, float b, float epsilon) {
        return a > b - epsilon && a < b + epsilon;
    }

    private boolean almostZero(float a, float epsilon) {
        return almostEqual(a, 0.0f, epsilon);
    }

    public boolean almostLessThan(float a, float b, float epsilon) {
        return a < b - epsilon;
    }

    public boolean almostGreaterThan(float a, float b, float epsilon) {
        return a > b - epsilon;
    }

    public Solution solve(float s, float velocity) {
        float c = this.mDamping;
        float m = this.mMass;
        float k = this.mStiffness;
        float dampingRatio2 = (c * c) - ((m * 4.0f) * k);
        int compare = Float.compare(c * c, m * 4.0f * k);
        if (compare == 0) {
            float r = (-c) / (2.0f * m);
            return new Solution1(s, velocity - (r * s), r);
        }
        if (compare > 0) {
            float r1 = (float) (((-c) - Math.sqrt(dampingRatio2)) / (m * 2.0f));
            float r2 = (float) (((-c) + Math.sqrt(dampingRatio2)) / (2.0f * m));
            float c2 = (velocity - (r1 * s)) / (r2 - r1);
            return new Solution2(s - c2, c2, r1, r2);
        }
        float w = (float) (Math.sqrt(((4.0f * m) * k) - (c * c)) / (m * 2.0f));
        float r3 = (-c) / (2.0f * m);
        float Asin = (velocity - (r3 * s)) / w;
        return new Solution3(s, Asin, w, r3);
    }

    public float getX(float dt) {
        if (dt < 0.0f) {
            dt = (float) ((SystemClock.elapsedRealtime() - this.mStartTime) / 1000.0d);
        }
        if (this.mSolution == null) {
            return 0.0f;
        }
        return this.mEndPosition + this.mSolution.getX(dt);
    }

    public float getDX(float dt) {
        if (dt < 0.0f) {
            dt = (float) ((SystemClock.elapsedRealtime() - this.mStartTime) / 1000.0d);
        }
        if (this.mSolution == null) {
            return 0.0f;
        }
        return this.mSolution.getDX(dt);
    }

    public float getDDX(float dt) {
        if (dt < 0.0f) {
            dt = (float) ((SystemClock.elapsedRealtime() - this.mStartTime) / 1000.0d);
        }
        if (this.mSolution == null) {
            return 0.0f;
        }
        return this.mSolution.getDDX(dt);
    }

    public float getStartTime() {
        return this.mStartTime;
    }

    public boolean isAtEquilibrium(float dt) {
        if (dt < 0.0f) {
            dt = SystemClock.elapsedRealtime() - (getStartTime() / 1000.0f);
        }
        return almostEqual(getX(dt), this.mEndPosition, this.mValueThreshold) && almostZero(getDX(dt), this.mValueThreshold);
    }

    public boolean isAtEquilibrium(float value, float velocity) {
        return ((double) Math.abs(velocity)) < ((double) this.mVelocityThreshold) && ((double) Math.abs(value - this.mEndPosition)) < ((double) this.mValueThreshold);
    }

    public float getValueThreshold() {
        return this.mMinVisibleChange * 0.75f;
    }

    public SpringEstimateUtils setValueThreshold(float v) {
        this.mValueThreshold = Math.abs(v);
        this.mVelocityThreshold = (float) (this.mValueThreshold * VELOCITY_THRESHOLD_MULTIPLIER);
        return this;
    }

    public SpringEstimateUtils setValueThreshold(float v, float vel) {
        this.mValueThreshold = Math.abs(v);
        this.mVelocityThreshold = vel;
        return this;
    }

    public float redoEstimateDuration() {
        this.mSolution.doEstimateDuration();
        return getEstimatedDuration();
    }

    public float getEstimatedDuration() {
        float estimateDuration = this.mSolution.estimateDuration();
        if (Float.compare(estimateDuration, -1.0f) == 0) {
            return 500.0f;
        }
        return 1000.0f * estimateDuration;
    }

    public float getFirstExtremumX() {
        if (this.mSolution != null) {
            return this.mSolution.getFirstExtremumX();
        }
        return 0.0f;
    }

    private void setMaxDeltaTimeSec() {
        Context context;
        if (this.mContextWeakReference == null || (context = this.mContextWeakReference.get()) == null) {
            return;
        }
        int rate = VivoUtils.getRefreshRate(context);
        switch (rate) {
            case 30:
                this.DELTA_TIME_SEC = 33.0f;
                break;
            case 60:
                this.DELTA_TIME_SEC = 16.0f;
                break;
            case 72:
                this.DELTA_TIME_SEC = 14.0f;
                break;
            case 90:
                this.DELTA_TIME_SEC = 11.0f;
                break;
            case 120:
                this.DELTA_TIME_SEC = 8.0f;
                break;
            case 144:
                this.DELTA_TIME_SEC = 7.0f;
                break;
        }
    }

    public float getEndPosition() {
        return this.mEndPosition;
    }

    public float getStartPosition() {
        return this.mStartPosition;
    }
}
