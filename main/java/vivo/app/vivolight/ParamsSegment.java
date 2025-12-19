package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class ParamsSegment extends SegmentBase {
    public static final Parcelable.Creator<ParamsSegment> CREATOR = new Parcelable.Creator<ParamsSegment>() { // from class: vivo.app.vivolight.ParamsSegment.1
        @Override // android.os.Parcelable.Creator
        public ParamsSegment createFromParcel(Parcel in) {
            in.readInt();
            return new ParamsSegment(in);
        }

        @Override // android.os.Parcelable.Creator
        public ParamsSegment[] newArray(int size) {
            return new ParamsSegment[size];
        }
    };
    private int mFallback;
    private int mSameArgb;
    private int[] mSelfCustomLightType;
    private long reverse;

    ParamsSegment(Parcel in) {
        super(in);
        this.mSelfCustomLightType = new int[4];
        this.mFallback = -1;
        this.reverse = 255L;
        int[] points = in.createIntArray();
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.mSelfCustomLightType[i] = points[i];
            }
        }
        int i2 = in.readInt();
        this.mSameArgb = i2;
        this.mFallback = in.readInt();
    }

    public ParamsSegment(int[] points, int argb, boolean cycleFlag, int time) {
        this(points, argb, -1, cycleFlag, time);
    }

    public ParamsSegment(int[] points, int argb, long segmentType, boolean cycleFlag, int time) {
        this(points, argb, -1, cycleFlag, time);
        this.reverse = segmentType;
    }

    public ParamsSegment(int[] points, int argb, int fallback, boolean cycleFlag, int time) {
        super(2, cycleFlag, time);
        this.mSelfCustomLightType = new int[4];
        this.mFallback = -1;
        this.reverse = 255L;
        int len = 0;
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.mSelfCustomLightType[i] = points[i];
                len += points[i];
            }
        }
        if (cycleFlag) {
            this.mDuration = (this.mCycle * len) + 0;
        }
        this.mSameArgb = argb;
        this.mFallback = fallback;
    }

    public ParamsSegment(int[] points, int argb, boolean cycleFlag, int time, int strength) {
        super(2, cycleFlag, time, strength);
        this.mSelfCustomLightType = new int[4];
        this.mFallback = -1;
        this.reverse = 255L;
        int len = 0;
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.mSelfCustomLightType[i] = points[i];
                len += points[i];
            }
        }
        if (cycleFlag) {
            this.mDuration = (this.mCycle * len) + 0;
        }
        this.mSameArgb = argb;
    }

    public ParamsSegment(ParamsSegment ps, int strength, int color) {
        super(2, ps.getCycle(), ps.getDuration(), strength);
        this.mSelfCustomLightType = new int[4];
        this.mFallback = -1;
        this.reverse = 255L;
        int[] points = ps.getEffectParams();
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.mSelfCustomLightType[i] = points[i];
            }
        }
        if (color > 0) {
            this.mSameArgb = color;
        } else {
            this.mSameArgb = ps.getColorArgb();
        }
        this.mFallback = ps.getFallback();
    }

    public ParamsSegment(ParamsSegment ps, int strength, int color, boolean cycleFlag, int time) {
        super(2, cycleFlag, time, strength);
        this.mSelfCustomLightType = new int[4];
        this.mFallback = -1;
        this.reverse = 255L;
        int[] points = ps.getEffectParams();
        int len = 0;
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.mSelfCustomLightType[i] = points[i];
                len += points[i];
            }
        }
        if (cycleFlag) {
            this.mDuration = (this.mCycle * len) + 0;
        }
        if (color > 0) {
            this.mSameArgb = color;
        } else {
            this.mSameArgb = ps.getColorArgb();
        }
        this.mFallback = ps.getFallback();
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void createIdentity() {
    }

    public int getSegmentType() {
        return (int) this.reverse;
    }

    public int[] getEffectParams() {
        return this.mSelfCustomLightType;
    }

    public int getColorArgb() {
        return this.mSameArgb;
    }

    public int getFallback() {
        return this.mFallback;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public boolean needRestart() {
        return false;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public String toString() {
        return "ParamsSegment{" + super.toString() + ", mSelfCustomLightType=" + Arrays.toString(this.mSelfCustomLightType) + ", mSameArgb=" + this.mSameArgb + ", fallback=" + this.mFallback + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void validate() {
        if (this.mDuration < 0 || this.mFallback < -1 || this.mSameArgb <= 0) {
            throw new IllegalArgumentException("Record ParamsSegment error, mDuration=" + this.mDuration + " fallback=" + this.mFallback);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(2);
        out.writeInt(this.mCycle);
        out.writeInt(this.mDuration);
        out.writeInt(this.mIdentity);
        out.writeIntArray(this.mSelfCustomLightType);
        out.writeInt(this.mSameArgb);
        out.writeInt(this.mFallback);
    }
}
