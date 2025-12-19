package vivo.app.autorecover;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/* loaded from: classes5.dex */
public class VivoParcelableException implements Parcelable {
    public static final Parcelable.Creator<VivoParcelableException> CREATOR = new Parcelable.Creator<VivoParcelableException>() { // from class: vivo.app.autorecover.VivoParcelableException.1
        @Override // android.os.Parcelable.Creator
        public VivoParcelableException createFromParcel(Parcel source) {
            return new VivoParcelableException(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoParcelableException[] newArray(int size) {
            return new VivoParcelableException[size];
        }
    };
    private final Throwable mThrowable;

    public VivoParcelableException(Throwable t) {
        this.mThrowable = t;
    }

    public VivoParcelableException(Parcel in) {
        this.mThrowable = (Throwable) in.readSerializable();
    }

    public Throwable getThrowable() {
        return this.mThrowable;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) throws IOException {
        dest.writeSerializable(this.mThrowable);
    }
}
