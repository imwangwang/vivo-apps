package vivo.app.configuration;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class BaseConfig implements Parcelable {
    public static final Parcelable.Creator<BaseConfig> CREATOR = new Parcelable.Creator<BaseConfig>() { // from class: vivo.app.configuration.BaseConfig.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public BaseConfig createFromParcel(Parcel in) {
            return new BaseConfig(in);
        }

        @Override // android.os.Parcelable.Creator
        public BaseConfig[] newArray(int size) {
            return new BaseConfig[size];
        }
    };
    public static final String STANDARD_LIST_ITEM_ATTR_VALUE = "value";
    public static final String STANDARD_LIST_ITEM_TAG = "item";
    public static final String STANDARD_LIST_TAG_ATTR_NAME = "name";
    protected String mConfigFilePath;
    protected String name;
    protected boolean uninitialized;

    public BaseConfig(BaseConfig other) {
        this(other.name, other.mConfigFilePath, other.uninitialized);
    }

    public BaseConfig(boolean uninitialized) {
        this.name = null;
        this.mConfigFilePath = null;
        this.uninitialized = false;
        this.uninitialized = uninitialized;
    }

    public BaseConfig(String name, String path, boolean uninitialized) {
        this.name = null;
        this.mConfigFilePath = null;
        this.uninitialized = false;
        this.name = name;
        this.mConfigFilePath = path;
        this.uninitialized = uninitialized;
    }

    protected BaseConfig(Parcel in) {
        this.name = null;
        this.mConfigFilePath = null;
        this.uninitialized = false;
        this.name = in.readString();
        this.uninitialized = in.readByte() != 0;
        this.mConfigFilePath = in.readString();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConfigFilePath() {
        return this.mConfigFilePath;
    }

    public void setConfigFilePath(String path) {
        this.mConfigFilePath = path;
    }

    public void setUninitialized(boolean uninitialized) {
        this.uninitialized = uninitialized;
    }

    public boolean isUninitialized() {
        return this.uninitialized;
    }

    public boolean isInvalid() {
        return false;
    }

    /* renamed from: vivo.app.configuration.BaseConfig$1 */
    class AnonymousClass1 implements Parcelable.Creator<BaseConfig> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public BaseConfig createFromParcel(Parcel in) {
            return new BaseConfig(in);
        }

        @Override // android.os.Parcelable.Creator
        public BaseConfig[] newArray(int size) {
            return new BaseConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeByte(this.uninitialized ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mConfigFilePath);
    }

    public String toString() {
        return "BaseConfig{name='" + this.name + ", uninitialized=" + this.uninitialized + ", path=" + this.mConfigFilePath + '}';
    }
}
