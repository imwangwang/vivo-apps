package vivo.app.vivolight;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public final class LightSingle implements Parcelable {
    public static final Parcelable.Creator<LightSingle> CREATOR = new Parcelable.Creator<LightSingle>() { // from class: vivo.app.vivolight.LightSingle.1
        @Override // android.os.Parcelable.Creator
        public LightSingle createFromParcel(Parcel in) {
            return new LightSingle(in);
        }

        @Override // android.os.Parcelable.Creator
        public LightSingle[] newArray(int size) {
            return new LightSingle[size];
        }
    };
    private int color;
    private int idx;
    private int relativeTime;
    private int[] stages;

    LightSingle(Parcel in) {
        this.stages = new int[4];
        this.idx = in.readInt();
        this.color = in.readInt();
        int[] points = in.createIntArray();
        if (points.length == 4) {
            for (int i = 0; i < points.length; i++) {
                this.stages[i] = points[i];
            }
        }
        int i2 = in.readInt();
        this.relativeTime = i2;
    }

    public LightSingle(int idx, int color, int period) {
        this.stages = new int[4];
        this.idx = idx;
        this.color = color;
        this.stages[0] = 0;
        this.stages[1] = period;
        this.stages[2] = 0;
        this.stages[3] = 0;
        this.relativeTime = 0;
    }

    public LightSingle(int idx, int color, int[] points, int relativeTime) {
        this.stages = new int[4];
        if (points == null || points.length != 4) {
            return;
        }
        this.idx = idx;
        this.color = color;
        this.stages[0] = points[0];
        this.stages[1] = points[1];
        this.stages[2] = points[2];
        this.stages[3] = points[3];
        this.relativeTime = relativeTime;
    }

    public LightSingle(LightSingle original) {
        this.stages = new int[4];
        this.idx = original.idx;
        this.color = original.color;
        int[] points = original.getStages();
        this.stages[0] = points[0];
        this.stages[1] = points[1];
        this.stages[2] = points[2];
        this.stages[3] = points[3];
        this.relativeTime = original.relativeTime;
    }

    public LightSingle(LightSingle original, int color) {
        this.stages = new int[4];
        this.idx = original.idx;
        this.color = color;
        int[] points = original.getStages();
        this.stages[0] = points[0];
        this.stages[1] = points[1];
        this.stages[2] = points[2];
        this.stages[3] = points[3];
        this.relativeTime = original.relativeTime;
    }

    public int getIdx() {
        return this.idx;
    }

    public int getColor() {
        return this.color;
    }

    public int[] getStages() {
        return this.stages;
    }

    public int getRelativeTime() {
        return this.relativeTime;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "led { idx=" + this.idx + ", color=" + this.color + ", stages=" + this.stages + ", relativeTime=" + this.relativeTime + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.idx);
        out.writeInt(this.color);
        out.writeIntArray(this.stages);
        out.writeInt(this.relativeTime);
    }
}
