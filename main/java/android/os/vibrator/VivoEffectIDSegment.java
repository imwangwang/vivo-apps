package android.os.vibrator;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.VibrationEffect;
import android.os.VibratorInfo;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class VivoEffectIDSegment extends VibrationEffectSegment {
    public static final Parcelable.Creator<VivoEffectIDSegment> CREATOR = new Parcelable.Creator<VivoEffectIDSegment>() { // from class: android.os.vibrator.VivoEffectIDSegment.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoEffectIDSegment createFromParcel(Parcel in) {
            in.readInt();
            return new VivoEffectIDSegment(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoEffectIDSegment[] newArray(int size) {
            return new VivoEffectIDSegment[size];
        }
    };
    private static final int LONG_VIBRATION_ID_THRESHOLD = 300;
    public static final int TYPE_HPATIC_ALARM = 8;
    public static final int TYPE_HPATIC_GAME = 16;
    public static final int TYPE_HPATIC_NOTIFICATION = 4;
    public static final int TYPE_HPATIC_RINGTONE = 2;
    public static final int TYPE_HPATIC_TOUCH = 1;
    private final int mEffectId;
    private final int mEffectStrength;
    private final boolean mFallback;
    private final boolean mFixEffectStrengthFlag;
    private final boolean mMonitorSound;

    VivoEffectIDSegment(Parcel in) {
        this.mEffectId = in.readInt();
        this.mFallback = in.readByte() != 0;
        this.mEffectStrength = in.readInt();
        this.mMonitorSound = in.readByte() != 0;
        this.mFixEffectStrengthFlag = in.readByte() != 0;
    }

    public VivoEffectIDSegment(int effectId, int effectStrength, boolean monitorSound) {
        this.mEffectId = effectId;
        this.mFallback = false;
        this.mEffectStrength = effectStrength;
        this.mMonitorSound = monitorSound;
        this.mFixEffectStrengthFlag = false;
    }

    public VivoEffectIDSegment(int effectId, int effectStrength, boolean monitorSound, boolean fixEffectStrengthFlag) {
        this.mEffectId = effectId;
        this.mFallback = false;
        this.mEffectStrength = effectStrength;
        this.mMonitorSound = monitorSound;
        this.mFixEffectStrengthFlag = fixEffectStrengthFlag;
    }

    public int getEffectId() {
        return this.mEffectId;
    }

    public int getEffectStrength() {
        return this.mEffectStrength;
    }

    public boolean getMonitorSoundFlag() {
        return this.mMonitorSound;
    }

    public boolean shouldFallback() {
        return this.mFallback;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public long getDuration() {
        return -1L;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public boolean areVibrationFeaturesSupported(VibratorInfo vibratorInfo) {
        return true;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public boolean isHapticFeedbackCandidate() {
        if (this.mEffectId >= 0 && this.mEffectId <= 5) {
            return true;
        }
        if (this.mEffectId > 20 && this.mEffectId < 300) {
            return true;
        }
        return false;
    }

    public int getHapticSceneType() {
        if (this.mEffectId <= 300) {
            int status = 0 | 1;
            return status;
        }
        if (this.mEffectId <= 400) {
            int status2 = 0 | 2;
            return status2;
        }
        if (this.mEffectId <= 500) {
            int status3 = 0 | 4;
            return status3;
        }
        if (this.mEffectId <= 600) {
            int status4 = 0 | 8;
            return status4;
        }
        int status5 = 0 | 16;
        return status5;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoEffectIDSegment resolve(int defaultAmplitude) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoEffectIDSegment scale(float scaleFactor) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoEffectIDSegment scaleLinearly(float scaleFactor) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoEffectIDSegment applyEffectStrength(int effectStrength) {
        int id = castEffectIdByStrength(effectStrength);
        if (id > 0) {
            return new VivoEffectIDSegment(id, 2, this.mMonitorSound);
        }
        if (!this.mFixEffectStrengthFlag && effectStrength != this.mEffectStrength && isValidEffectStrength(effectStrength)) {
            return new VivoEffectIDSegment(this.mEffectId, effectStrength, this.mMonitorSound);
        }
        return this;
    }

    private int castEffectIdByStrength(int effectStrength) {
        if (this.mEffectId != 133) {
            return -1;
        }
        switch (effectStrength) {
        }
        return 133;
    }

    private static boolean isValidEffectStrength(int strength) {
        switch (strength) {
            case 0:
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public void validate() {
        if (!isValidEffectStrength(this.mEffectStrength)) {
            throw new IllegalArgumentException("Unknown VivoEffectID effect strength (value=" + this.mEffectStrength + NavigationBarInflaterView.KEY_CODE_END);
        }
    }

    public boolean equals(Object o) {
        if (!(o instanceof VivoEffectIDSegment)) {
            return false;
        }
        VivoEffectIDSegment other = (VivoEffectIDSegment) o;
        return this.mEffectId == other.mEffectId && this.mEffectStrength == other.mEffectStrength && this.mMonitorSound == other.mMonitorSound && this.mFixEffectStrengthFlag == other.mFixEffectStrengthFlag;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mEffectId), Boolean.valueOf(this.mFallback), Integer.valueOf(this.mEffectStrength));
    }

    public String toString() {
        return "VivoEffectID {effect=" + this.mEffectId + ", strength=" + VibrationEffect.effectStrengthToString(this.mEffectStrength) + ", fallback=" + this.mFallback + ", fixEffectStrengthFlag=" + this.mFixEffectStrengthFlag + "}";
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public String toDebugString() {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(10);
        parcel.writeInt(this.mEffectId);
        parcel.writeByte(this.mFallback ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mEffectStrength);
        parcel.writeByte(this.mMonitorSound ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFixEffectStrengthFlag ? (byte) 1 : (byte) 0);
    }
}
