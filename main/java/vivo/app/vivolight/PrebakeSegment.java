package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* loaded from: classes5.dex */
public final class PrebakeSegment extends SegmentBase {
    public static final Parcelable.Creator<PrebakeSegment> CREATOR = new Parcelable.Creator<PrebakeSegment>() { // from class: vivo.app.vivolight.PrebakeSegment.1
        @Override // android.os.Parcelable.Creator
        public PrebakeSegment createFromParcel(Parcel in) {
            in.readInt();
            return new PrebakeSegment(in);
        }

        @Override // android.os.Parcelable.Creator
        public PrebakeSegment[] newArray(int size) {
            return new PrebakeSegment[size];
        }
    };
    private SparseArray<Integer> mColorList;
    private final int mEffectId;

    PrebakeSegment(Parcel in) {
        super(in);
        this.mColorList = new SparseArray<>();
        this.mEffectId = in.readInt();
    }

    public PrebakeSegment(int effectId, boolean cycleFlag, int time) {
        super(1, cycleFlag, time);
        this.mColorList = new SparseArray<>();
        this.mEffectId = effectId;
        this.mColorList.put(0, 0);
    }

    public PrebakeSegment(int effectId, boolean cycleFlag, int time, SparseArray<Integer> list) {
        super(1, cycleFlag, time);
        this.mColorList = new SparseArray<>();
        this.mEffectId = effectId;
        if (list == null || list.size() == 0) {
            this.mColorList.put(0, 0);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.mColorList.put(list.keyAt(i), list.valueAt(i));
        }
    }

    public PrebakeSegment(int effectId, boolean cycleFlag, int time, int strength, SparseArray<Integer> list) {
        super(1, cycleFlag, time, strength);
        this.mColorList = new SparseArray<>();
        this.mEffectId = effectId;
        if (list == null || list.size() == 0) {
            this.mColorList.put(0, 0);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.mColorList.put(list.keyAt(i), list.valueAt(i));
        }
    }

    public PrebakeSegment(PrebakeSegment ps, int strength, SparseArray<Integer> list) {
        super(1, ps.getCycle(), ps.getDuration(), strength);
        this.mColorList = new SparseArray<>();
        this.mEffectId = ps.getEffectId();
        if (list != null && list.size() > 0) {
            this.mColorList.clear();
            for (int i = 0; i < list.size(); i++) {
                this.mColorList.put(list.keyAt(i), list.valueAt(i));
            }
        }
    }

    public PrebakeSegment(PrebakeSegment ps, int strength, SparseArray<Integer> list, boolean cycleFlag, int time) {
        super(1, cycleFlag, time, strength);
        this.mColorList = new SparseArray<>();
        this.mEffectId = ps.getEffectId();
        if (list != null && list.size() > 0) {
            this.mColorList.clear();
            for (int i = 0; i < list.size(); i++) {
                this.mColorList.put(list.keyAt(i), list.valueAt(i));
            }
        }
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void createIdentity() {
    }

    public int getEffectId() {
        return this.mEffectId;
    }

    public SparseArray<Integer> getColors() {
        return this.mColorList;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public boolean needRestart() {
        return false;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public String toString() {
        return "PrebakeDurSegment{" + super.toString() + ", mEffectId=" + this.mEffectId + " colorlist=" + this.mColorList.toString() + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.vivolight.SegmentBase
    public void validate() {
        super.validate();
        if (this.mEffectId < 0) {
            throw new IllegalArgumentException("Record PrebakeSegment error, mEffectId=" + this.mEffectId + " colorlist=" + this.mColorList.toString());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(1);
        out.writeInt(this.mCycle);
        out.writeInt(this.mDuration);
        out.writeInt(this.mIdentity);
        out.writeInt(this.mEffectId);
    }
}
