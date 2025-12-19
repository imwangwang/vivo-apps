package vivo.app.epm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.Objects;

/* loaded from: classes5.dex */
public class Switch implements Parcelable {
    public static final Parcelable.Creator<Switch> CREATOR = new Parcelable.Creator<Switch>() { // from class: vivo.app.epm.Switch.1
        @Override // android.os.Parcelable.Creator
        public Switch createFromParcel(Parcel in) {
            return new Switch(in);
        }

        @Override // android.os.Parcelable.Creator
        public Switch[] newArray(int size) {
            return new Switch[size];
        }
    };
    public static final String DEFAULT_EPM_POLICY_SWITCH = "/data/bbkcore/default_epm_policy_switch_1.xml";
    public static final String ROOT_TAG = "switchs";
    public static final String SWITCH_ATTR_NAME = "name";
    public static final String SWITCH_ATTR_VALUE = "value";
    public static final String SWITCH_ATTR_VALUE_OFF = "off";
    public static final String SWITCH_ATTR_VALUE_ON = "on";
    public static final String SWITCH_ITEM = "switch";
    private String mConfigFilePath;
    private String name;
    private boolean on;
    private boolean uninitialized;

    public Switch(String name, String path, boolean uninitialized) {
        this(name, false, path, uninitialized);
    }

    public Switch(String name, boolean on, String path, boolean uninitialized) {
        this.name = name;
        this.on = on;
        this.mConfigFilePath = path;
        this.uninitialized = uninitialized;
    }

    protected Switch(Parcel in) {
        this.name = in.readString();
        this.on = in.readByte() != 0;
        this.uninitialized = in.readByte() != 0;
        this.mConfigFilePath = in.readString();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isOn() {
        return this.on;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public String getConfigFilePath() {
        return this.mConfigFilePath;
    }

    public void setConfigFilePath(String path) {
        this.mConfigFilePath = path;
    }

    public boolean isInvalidSwitch() {
        return false;
    }

    public void setUninitialized(boolean uninitialized) {
        this.uninitialized = uninitialized;
    }

    public boolean isUninitialized() {
        return this.uninitialized;
    }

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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeByte(this.on ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.uninitialized ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mConfigFilePath);
    }
}
