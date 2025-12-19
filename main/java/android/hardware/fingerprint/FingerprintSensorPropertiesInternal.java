package android.hardware.fingerprint;

import android.graphics.Bitmap;
import android.hardware.biometrics.ComponentInfoInternal;
import android.hardware.biometrics.SensorLocationInternal;
import android.hardware.biometrics.SensorPropertiesInternal;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.logging.nano.MetricsProto;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class FingerprintSensorPropertiesInternal extends SensorPropertiesInternal {
    public static final Parcelable.Creator<FingerprintSensorPropertiesInternal> CREATOR = new Parcelable.Creator<FingerprintSensorPropertiesInternal>() { // from class: android.hardware.fingerprint.FingerprintSensorPropertiesInternal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FingerprintSensorPropertiesInternal createFromParcel(Parcel in) {
            return new FingerprintSensorPropertiesInternal(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FingerprintSensorPropertiesInternal[] newArray(int size) {
            return new FingerprintSensorPropertiesInternal[size];
        }
    };
    public final int antifake;
    public final Bitmap antifakeBitmap;
    public final boolean halControlsIllumination;
    public final int illuminator;
    public final Bitmap illuminatorBitmap;
    private ICreator mCreator;
    private final List<SensorLocationInternal> mSensorLocations;
    public final String manufacturerName;
    public final String moduleName;
    public final int sensorType;

    public interface ICreator {
        FingerprintSensorPropertiesInternal create(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal);
    }

    public FingerprintSensorPropertiesInternal(int sensorId, int strength, int maxEnrollmentsPerUser, List<ComponentInfoInternal> componentInfo, int sensorType, boolean halControlsIllumination, boolean resetLockoutRequiresHardwareAuthToken, List<SensorLocationInternal> sensorLocations, String moduleName, String manufacturerName, int illuminator, Bitmap illuminatorBitmap, int antifake, Bitmap antifakeBitmap) {
        super(sensorId, strength, maxEnrollmentsPerUser, componentInfo, resetLockoutRequiresHardwareAuthToken, false);
        this.sensorType = sensorType;
        this.halControlsIllumination = halControlsIllumination;
        this.mSensorLocations = List.copyOf(sensorLocations);
        this.moduleName = moduleName;
        this.manufacturerName = manufacturerName;
        this.illuminator = illuminator;
        this.illuminatorBitmap = illuminatorBitmap;
        this.antifake = antifake;
        this.antifakeBitmap = antifakeBitmap;
    }

    public FingerprintSensorPropertiesInternal createFromThis() {
        if (this.mCreator != null) {
            return this.mCreator.create(this);
        }
        return null;
    }

    public void setCreator(ICreator creator) {
        this.mCreator = creator;
    }

    public FingerprintSensorPropertiesInternal(int sensorId, int strength, int maxEnrollmentsPerUser, List<ComponentInfoInternal> componentInfo, int sensorType, boolean halControlsIllumination, boolean resetLockoutRequiresHardwareAuthToken, List<SensorLocationInternal> sensorLocations) {
        super(sensorId, strength, maxEnrollmentsPerUser, componentInfo, resetLockoutRequiresHardwareAuthToken, false);
        this.sensorType = sensorType;
        this.halControlsIllumination = halControlsIllumination;
        this.mSensorLocations = List.copyOf(sensorLocations);
        this.moduleName = "";
        this.manufacturerName = "";
        this.illuminator = -1;
        this.illuminatorBitmap = null;
        this.antifake = -1;
        this.antifakeBitmap = null;
    }

    public FingerprintSensorPropertiesInternal(int sensorId, int strength, int maxEnrollmentsPerUser, List<ComponentInfoInternal> componentInfo, int sensorType, boolean resetLockoutRequiresHardwareAuthToken) {
        this(sensorId, strength, maxEnrollmentsPerUser, componentInfo, sensorType, false, resetLockoutRequiresHardwareAuthToken, List.of(new SensorLocationInternal("", 540, MetricsProto.MetricsEvent.FIELD_TEXT_CLASSIFIER_SECOND_ENTITY_TYPE, 190, 190)));
    }

    protected FingerprintSensorPropertiesInternal(Parcel in) {
        super(in);
        this.sensorType = in.readInt();
        this.halControlsIllumination = in.readBoolean();
        this.mSensorLocations = in.createTypedArrayList(SensorLocationInternal.CREATOR);
        this.moduleName = in.readString();
        this.manufacturerName = in.readString();
        this.illuminator = in.readInt();
        this.illuminatorBitmap = in.readBoolean() ? Bitmap.CREATOR.createFromParcel(in) : null;
        this.antifake = in.readInt();
        this.antifakeBitmap = in.readBoolean() ? Bitmap.CREATOR.createFromParcel(in) : null;
    }

    @Override // android.hardware.biometrics.SensorPropertiesInternal, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.hardware.biometrics.SensorPropertiesInternal, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.sensorType);
        dest.writeBoolean(this.halControlsIllumination);
        dest.writeTypedList(this.mSensorLocations);
        dest.writeString(this.moduleName);
        dest.writeString(this.manufacturerName);
        boolean hasBitmap = this.illuminatorBitmap != null;
        dest.writeInt(this.illuminator);
        dest.writeBoolean(hasBitmap);
        if (hasBitmap) {
            this.illuminatorBitmap.writeToParcel(dest, 0);
        }
        boolean hasBitmap2 = this.antifakeBitmap != null;
        dest.writeInt(this.antifake);
        dest.writeBoolean(hasBitmap2);
        if (hasBitmap2) {
            this.antifakeBitmap.writeToParcel(dest, 0);
        }
    }

    public boolean isAnyUdfpsType() {
        switch (this.sensorType) {
            case 2:
            case 3:
            case 6:
                return true;
            case 4:
            case 5:
            default:
                return false;
        }
    }

    public boolean isUltrasonicUdfps() {
        return this.sensorType == 2;
    }

    public boolean isAnySidefpsType() {
        switch (this.sensorType) {
            case 4:
                return true;
            default:
                return false;
        }
    }

    public SensorLocationInternal getLocation() {
        SensorLocationInternal location = getLocation("");
        return location != null ? location : SensorLocationInternal.DEFAULT;
    }

    public SensorLocationInternal getLocation(String displayId) {
        for (SensorLocationInternal location : this.mSensorLocations) {
            if (location.displayId.equals(displayId)) {
                return location;
            }
        }
        return null;
    }

    public List<SensorLocationInternal> getAllLocations() {
        return this.mSensorLocations;
    }

    @Override // android.hardware.biometrics.SensorPropertiesInternal
    public String toString() {
        return "ID: " + this.sensorId + ", Strength: " + this.sensorStrength + ", Type: " + this.sensorType + ", Location Count: " + this.mSensorLocations.size() + ", locations: " + Arrays.toString(this.mSensorLocations.toArray()) + ", Illuminator: " + this.illuminator + ", AntiFake: " + this.antifake;
    }
}
