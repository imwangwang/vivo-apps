package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class FlowingSegment extends SegmentBase {
    public static final Parcelable.Creator<FlowingSegment> CREATOR = new Parcelable.Creator<FlowingSegment>() { // from class: vivo.app.vivolight.FlowingSegment.1
        @Override // android.os.Parcelable.Creator
        public FlowingSegment createFromParcel(Parcel in) {
            in.readInt();
            return new FlowingSegment(in);
        }

        @Override // android.os.Parcelable.Creator
        public FlowingSegment[] newArray(int size) {
            return new FlowingSegment[size];
        }
    };
    private List<LightSingle> leds;
    private int mFallback;
    private final int mPeriod;
    private long reverse;

    FlowingSegment(Parcel in) {
        super(in);
        this.mFallback = -1;
        this.leds = new ArrayList();
        this.reverse = 255L;
        this.mPeriod = in.readInt();
        this.mFallback = in.readInt();
        int size = in.readInt();
        for (int i = 0; i < size; i++) {
            this.leds.add(LightSingle.CREATOR.createFromParcel(in));
        }
    }

    public FlowingSegment(int period, boolean cycleFlag, int time) {
        this(period, -1, cycleFlag, time);
    }

    public FlowingSegment(int period, long segmentType, boolean cycleFlag, int time) {
        this(period, -1, cycleFlag, time);
        this.reverse = segmentType;
    }

    public FlowingSegment(int period, int fallback, boolean cycleFlag, int time) {
        super(5, cycleFlag, time);
        this.mFallback = -1;
        this.leds = new ArrayList();
        this.reverse = 255L;
        this.mFallback = fallback;
        this.mPeriod = period;
        if (cycleFlag) {
            this.mDuration = (this.mCycle * this.mPeriod) + 0;
        }
    }

    public FlowingSegment(int period, boolean cycleFlag, int time, int strength) {
        super(5, cycleFlag, time, strength);
        this.mFallback = -1;
        this.leds = new ArrayList();
        this.reverse = 255L;
        this.mPeriod = period;
        if (cycleFlag) {
            this.mDuration = (this.mCycle * this.mPeriod) + 0;
        }
    }

    public FlowingSegment(FlowingSegment ps, int strength, SparseArray<Integer> color) {
        super(5, ps.getCycle(), ps.getDuration(), strength);
        this.mFallback = -1;
        this.leds = new ArrayList();
        this.reverse = 255L;
        this.mPeriod = ps.getPeriod();
        this.mFallback = ps.getFallback();
        List<LightSingle> list = ps.getLeds();
        for (int i = 0; i < list.size(); i++) {
            LightSingle led = list.get(i);
            int s = color.size();
            int c = 0;
            if (s > 0) {
                Integer rgb = color.get(led.getIdx());
                c = rgb == null ? 0 : rgb.intValue();
            }
            if (c > 0) {
                this.leds.add(new LightSingle(led, c));
            } else {
                this.leds.add(new LightSingle(led));
            }
        }
    }

    public FlowingSegment(FlowingSegment ps, int strength, SparseArray<Integer> color, boolean cycleFlag, int time) {
        super(5, cycleFlag, time, strength);
        this.mFallback = -1;
        this.leds = new ArrayList();
        this.reverse = 255L;
        this.mPeriod = ps.getPeriod();
        this.mFallback = ps.getFallback();
        List<LightSingle> list = ps.getLeds();
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                break;
            }
            LightSingle led = list.get(i);
            int s = color.size();
            int c = 0;
            if (s > 0) {
                Integer rgb = color.get(led.getIdx());
                c = rgb != null ? rgb.intValue() : 0;
            }
            if (c > 0) {
                this.leds.add(new LightSingle(led, c));
            } else {
                this.leds.add(new LightSingle(led));
            }
            i++;
        }
        if (cycleFlag) {
            this.mDuration = (this.mCycle * this.mPeriod) + 0;
        }
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void createIdentity() {
    }

    public int getPeriod() {
        return this.mPeriod;
    }

    public int getFallback() {
        return this.mFallback;
    }

    public int getSegmentType() {
        return (int) this.reverse;
    }

    public List<LightSingle> getLeds() {
        return this.leds;
    }

    public FlowingSegment addLed(LightSingle led) {
        this.leds.add(led);
        return this;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public boolean needRestart() {
        return false;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public String toString() {
        return "MarqueeSegment{" + super.toString() + ", fallback=" + this.mFallback + ", mPeriod=" + this.mPeriod + ", leds=" + this.leds + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void validate() {
        super.validate();
        if (this.mPeriod <= 0 || this.mFallback < -1 || this.leds.size() <= 0) {
            throw new IllegalArgumentException("Record MarqueeSegment error, mPeriod=" + this.mPeriod + " fallback=" + this.mFallback + " size=" + this.leds.size());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(5);
        out.writeInt(this.mCycle);
        out.writeInt(this.mDuration);
        out.writeInt(this.mIdentity);
        out.writeInt(this.mPeriod);
        out.writeInt(this.mFallback);
        out.writeInt(this.leds.size() > 0 ? this.leds.size() : 0);
        if (this.leds.size() > 0) {
            for (int i = 0; i < this.leds.size(); i++) {
                this.leds.get(i).writeToParcel(out, flags);
            }
        }
    }
}
