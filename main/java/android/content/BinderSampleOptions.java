package android.content;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class BinderSampleOptions implements Parcelable {
    public static final Parcelable.Creator<BinderSampleOptions> CREATOR = new Parcelable.Creator<BinderSampleOptions>() { // from class: android.content.BinderSampleOptions.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BinderSampleOptions createFromParcel(Parcel in) {
            boolean enabled = in.readBoolean();
            int number = in.readInt();
            long delay = in.readLong();
            return new BinderSampleOptions(enabled, number, delay);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BinderSampleOptions[] newArray(int size) {
            return new BinderSampleOptions[size];
        }
    };
    public long sampleDelay;
    public int sampleNumber;
    public boolean statsEnabled;

    public BinderSampleOptions(boolean enabled, int number, long delay) {
        this.statsEnabled = enabled;
        this.sampleNumber = number;
        this.sampleDelay = delay;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.statsEnabled);
        dest.writeInt(this.sampleNumber);
        dest.writeLong(this.sampleDelay);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
