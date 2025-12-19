package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public abstract class SegmentBase implements Parcelable {
    public static final Parcelable.Creator<SegmentBase> CREATOR = new Parcelable.Creator<SegmentBase>() { // from class: vivo.app.vivolight.SegmentBase.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public SegmentBase createFromParcel(Parcel in) {
            switch (in.readInt()) {
                case 1:
                    return new PrebakeSegment(in);
                case 2:
                    return new ParamsSegment(in);
                case 3:
                    return new ConstantDurSegment(in);
                case 4:
                    return new MarqueeSegment(in);
                case 5:
                    return new FlowingSegment(in);
                default:
                    throw new IllegalStateException("Unexpected vibration event type token in parcel.");
            }
        }

        @Override // android.os.Parcelable.Creator
        public SegmentBase[] newArray(int size) {
            return new SegmentBase[size];
        }
    };
    public static final int GUARANTEED_INTERNAL_SHORT = 0;
    public static final int INITIAL_VALUE = -1;
    public static final int MODE_VLIGHT_ALWAYS_ON = 3;
    public static final int MODE_VLIGHT_FLOWING = 5;
    public static final int MODE_VLIGHT_MARQUEE = 4;
    public static final int MODE_VLIGHT_PARAMS = 2;
    public static final int MODE_VLIGHT_PREBAKED = 1;
    public static final int STRENGHT_FACTOR_MAX = 100;
    public final int mCycle;
    public int mDuration;
    public transient long mEndTime;
    public int mIdentity;
    public final int mMode;
    public transient int mScaleFactor;
    public transient long mStartTime;

    public abstract void createIdentity();

    SegmentBase(Parcel in) {
        this.mDuration = -1;
        this.mIdentity = -1;
        this.mScaleFactor = 100;
        this.mStartTime = -1L;
        this.mEndTime = -1L;
        this.mMode = in.readInt();
        this.mCycle = in.readInt();
        this.mDuration = in.readInt();
        this.mIdentity = in.readInt();
    }

    public SegmentBase(int mode, int cycle, int duration, int factor) {
        this.mDuration = -1;
        this.mIdentity = -1;
        this.mScaleFactor = 100;
        this.mStartTime = -1L;
        this.mEndTime = -1L;
        this.mMode = mode;
        this.mCycle = cycle;
        this.mDuration = duration;
        this.mScaleFactor = factor;
    }

    public SegmentBase(int mode, boolean cycleFlag, int duration, int factor) {
        this(mode, cycleFlag, duration);
        this.mScaleFactor = factor;
    }

    public SegmentBase(int mode, boolean cycleFlag, int duration) {
        this.mDuration = -1;
        this.mIdentity = -1;
        this.mScaleFactor = 100;
        this.mStartTime = -1L;
        this.mEndTime = -1L;
        this.mMode = mode;
        if (cycleFlag) {
            this.mCycle = duration;
            this.mDuration = -1;
        } else {
            this.mCycle = -1;
            this.mDuration = duration;
        }
    }

    public int getMode() {
        return this.mMode;
    }

    public int getCycle() {
        return this.mCycle;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int duration) {
        this.mDuration = duration;
    }

    public int getIdentity() {
        return this.mIdentity;
    }

    public int getSceleFactor() {
        return this.mScaleFactor;
    }

    public void seetScaleFactor(int level) {
        this.mScaleFactor = level;
    }

    public long getSegStartTime() {
        return this.mStartTime;
    }

    public long getSegEndTime() {
        return this.mEndTime;
    }

    public void setSegStartAndEndTime(long relative) {
        this.mStartTime = relative;
        this.mEndTime = this.mDuration == 0 ? 0L : this.mStartTime + this.mDuration;
    }

    public boolean needRestart() {
        return true;
    }

    public void validate() {
        if (this.mDuration < 0 || this.mCycle < -1 || this.mScaleFactor < 0 || this.mScaleFactor > 100) {
            throw new IllegalArgumentException("Record ConstantDurSegment error, mDuration=" + this.mDuration + " mCycle=" + this.mCycle + " mScaleFactor=" + this.mScaleFactor);
        }
    }

    public String toString() {
        return "mMode=" + this.mMode + ", mCycle=" + this.mCycle + ", mDuration=" + this.mDuration + ", mIdentity=" + this.mIdentity + ", mScaleFactor=" + this.mScaleFactor + ", mStartTime=" + this.mStartTime + ", mEndTime=" + this.mEndTime;
    }

    /* renamed from: vivo.app.vivolight.SegmentBase$1 */
    class AnonymousClass1 implements Parcelable.Creator<SegmentBase> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public SegmentBase createFromParcel(Parcel in) {
            switch (in.readInt()) {
                case 1:
                    return new PrebakeSegment(in);
                case 2:
                    return new ParamsSegment(in);
                case 3:
                    return new ConstantDurSegment(in);
                case 4:
                    return new MarqueeSegment(in);
                case 5:
                    return new FlowingSegment(in);
                default:
                    throw new IllegalStateException("Unexpected vibration event type token in parcel.");
            }
        }

        @Override // android.os.Parcelable.Creator
        public SegmentBase[] newArray(int size) {
            return new SegmentBase[size];
        }
    }
}
