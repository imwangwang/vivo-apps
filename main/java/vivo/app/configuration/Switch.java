package vivo.app.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.Objects;

/* loaded from: classes5.dex */
public class Switch extends BaseConfig {
    public static final Parcelable.Creator<Switch> CREATOR = new Parcelable.Creator<Switch>() { // from class: vivo.app.configuration.Switch.1
        @Override // android.os.Parcelable.Creator
        public Switch createFromParcel(Parcel in) {
            return new Switch(in);
        }

        @Override // android.os.Parcelable.Creator
        public Switch[] newArray(int size) {
            return new Switch[size];
        }
    };
    public static final String ROOT_TAG = "switches";
    public static final String SWITCH_ATTR_NAME = "name";
    public static final String SWITCH_ATTR_VALUE = "value";
    public static final String SWITCH_ATTR_VALUE_OFF = "off";
    public static final String SWITCH_ATTR_VALUE_ON = "on";
    public static final String SWITCH_ITEM = "switch";
    private boolean on;

    public Switch(String name, String path, boolean uninitialized) {
        super(name, path, uninitialized);
    }

    public Switch(String name, boolean on, String path, boolean uninitialized) {
        super(name, path, uninitialized);
        this.on = on;
    }

    protected Switch(Parcel in) {
        super(in);
        this.on = in.readByte() != 0;
    }

    @Override // vivo.app.configuration.BaseConfig
    public String getName() {
        return this.name;
    }

    @Override // vivo.app.configuration.BaseConfig
    public void setName(String name) {
        this.name = name;
    }

    public boolean isOn() {
        return this.on;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    @Override // vivo.app.configuration.BaseConfig
    public String getConfigFilePath() {
        return this.mConfigFilePath;
    }

    @Override // vivo.app.configuration.BaseConfig
    public void setConfigFilePath(String path) {
        this.mConfigFilePath = path;
    }

    @Override // vivo.app.configuration.BaseConfig
    public boolean isInvalid() {
        return false;
    }

    @Override // vivo.app.configuration.BaseConfig
    public void setUninitialized(boolean uninitialized) {
        this.uninitialized = uninitialized;
    }

    @Override // vivo.app.configuration.BaseConfig
    public boolean isUninitialized() {
        return this.uninitialized;
    }

    @Override // vivo.app.configuration.BaseConfig
    public String toString() {
        return "Switch{name='" + this.name + DateFormat.QUOTE + ", on=" + this.on + ", uninitialized=" + this.uninitialized + ", path=" + this.mConfigFilePath + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Switch)) {
            return false;
        }
        Switch aSwitch = (Switch) o;
        return isOn() == aSwitch.isOn() && Objects.equals(getName(), aSwitch.getName()) && isUninitialized() == aSwitch.isUninitialized() && Objects.equals(getConfigFilePath(), aSwitch.getConfigFilePath());
    }

    @Override // vivo.app.configuration.BaseConfig, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.configuration.BaseConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.on ? (byte) 1 : (byte) 0);
    }
}
