package vivo.app.vgc;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/* loaded from: classes5.dex */
public class VgcParcelable implements Parcelable {
    public static final Parcelable.Creator<VgcParcelable> CREATOR = new Parcelable.Creator<VgcParcelable>() { // from class: vivo.app.vgc.VgcParcelable.1
        @Override // android.os.Parcelable.Creator
        public VgcParcelable createFromParcel(Parcel in) {
            return new VgcParcelable(in);
        }

        @Override // android.os.Parcelable.Creator
        public VgcParcelable[] newArray(int size) {
            return new VgcParcelable[size];
        }
    };
    private Object mValue;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) throws IOException {
        out.writeValue(this.mValue);
    }

    public VgcParcelable(Parcel in) {
        this.mValue = in.readValue(null);
    }

    public <T> VgcParcelable(T value) {
        this.mValue = value;
    }

    public Object getValue() {
        return this.mValue;
    }
}
