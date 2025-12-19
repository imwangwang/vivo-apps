package android.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class VivoListViewItemRecord implements Parcelable {
    public static final Parcelable.Creator<VivoListViewItemRecord> CREATOR = new Parcelable.Creator<VivoListViewItemRecord>() { // from class: android.widget.VivoListViewItemRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoListViewItemRecord createFromParcel(Parcel in) {
            return new VivoListViewItemRecord(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoListViewItemRecord[] newArray(int size) {
            return new VivoListViewItemRecord[size];
        }
    };
    private int height;
    private int top;

    private VivoListViewItemRecord() {
        this.top = 0;
        this.height = 0;
    }

    public VivoListViewItemRecord(int top, int height) {
        this.top = 0;
        this.height = 0;
        this.top = top;
        this.height = height;
    }

    protected VivoListViewItemRecord(Parcel in) {
        this.top = 0;
        this.height = 0;
        this.top = in.readInt();
        this.height = in.readInt();
    }

    public int getTop() {
        return this.top;
    }

    public void setTop(int top) {
        this.top = top;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.top);
        dest.writeInt(this.height);
    }
}
