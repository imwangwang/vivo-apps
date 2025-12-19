package vivo.app.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.Objects;

/* loaded from: classes5.dex */
public class RawFileContent extends BaseConfig {
    public static final Parcelable.Creator<RawFileContent> CREATOR = new Parcelable.Creator<RawFileContent>() { // from class: vivo.app.configuration.RawFileContent.1
        @Override // android.os.Parcelable.Creator
        public RawFileContent createFromParcel(Parcel in) {
            return new RawFileContent(in);
        }

        @Override // android.os.Parcelable.Creator
        public RawFileContent[] newArray(int size) {
            return new RawFileContent[size];
        }
    };
    public static final String ROOT_TAG = "RawFileContent";
    private String filecontent;

    public RawFileContent(String name, String path, boolean uninitialized) {
        super(name, path, uninitialized);
    }

    public RawFileContent(String name, String filecontent, String path, boolean uninitialized) {
        super(name, path, uninitialized);
        this.filecontent = filecontent;
    }

    protected RawFileContent(Parcel in) {
        super(in);
        this.filecontent = in.readString();
    }

    public String getFileContent() {
        return this.filecontent;
    }

    @Override // vivo.app.configuration.BaseConfig
    public String toString() {
        return "RawFileContent{name='" + this.name + DateFormat.QUOTE + ", filecontent=" + this.filecontent + ", uninitialized=" + this.uninitialized + ", path=" + this.mConfigFilePath + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RawFileContent)) {
            return false;
        }
        RawFileContent aRawFileContent = (RawFileContent) o;
        return Objects.equals(getName(), aRawFileContent.getName()) && isUninitialized() == aRawFileContent.isUninitialized() && Objects.equals(getConfigFilePath(), aRawFileContent.getConfigFilePath());
    }

    @Override // vivo.app.configuration.BaseConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.filecontent);
    }
}
