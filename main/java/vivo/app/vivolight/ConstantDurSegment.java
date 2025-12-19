package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public final class ConstantDurSegment extends SegmentBase {
    public static final Parcelable.Creator<ConstantDurSegment> CREATOR = new Parcelable.Creator<ConstantDurSegment>() { // from class: vivo.app.vivolight.ConstantDurSegment.1
        @Override // android.os.Parcelable.Creator
        public ConstantDurSegment createFromParcel(Parcel in) {
            in.readInt();
            return new ConstantDurSegment(in);
        }

        @Override // android.os.Parcelable.Creator
        public ConstantDurSegment[] newArray(int size) {
            return new ConstantDurSegment[size];
        }
    };
    private int mSameArgb;

    ConstantDurSegment(Parcel in) {
        super(in);
        this.mSameArgb = in.readInt();
    }

    public ConstantDurSegment(int argb, int duration) {
        super(3, false, duration);
        this.mSameArgb = argb;
    }

    public ConstantDurSegment(int argb, int duration, int strength) {
        super(3, false, duration, strength);
        this.mSameArgb = argb;
    }

    public ConstantDurSegment(ConstantDurSegment ps, int strength, int color) {
        super(3, ps.getCycle(), ps.getDuration(), strength);
        if (color > 0) {
            this.mSameArgb = color;
        } else {
            this.mSameArgb = ps.getColorArgb();
        }
    }

    public ConstantDurSegment(ConstantDurSegment ps, int strength, int color, int duration) {
        super(3, ps.getCycle(), duration, strength);
        if (color > 0) {
            this.mSameArgb = color;
        } else {
            this.mSameArgb = ps.getColorArgb();
        }
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void createIdentity() {
    }

    public int getColorArgb() {
        return this.mSameArgb;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public String toString() {
        return "ConstantDurSegment{" + super.toString() + " argb=" + this.mSameArgb + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void validate() {
        super.validate();
        if (this.mDuration < 0 || this.mSameArgb <= 0) {
            throw new IllegalArgumentException("Record ConstantDurSegment error, mDuration=" + this.mDuration + " mSameArgb=" + this.mSameArgb);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(3);
        out.writeInt(this.mCycle);
        out.writeInt(this.mDuration);
        out.writeInt(this.mIdentity);
        out.writeInt(this.mSameArgb);
    }
}
