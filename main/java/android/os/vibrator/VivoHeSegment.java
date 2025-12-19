package android.os.vibrator;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.VibratorInfo;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class VivoHeSegment extends VibrationEffectSegment {
    public static final Parcelable.Creator<VivoHeSegment> CREATOR = new Parcelable.Creator<VivoHeSegment>() { // from class: android.os.vibrator.VivoHeSegment.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoHeSegment createFromParcel(Parcel in) {
            in.readInt();
            return new VivoHeSegment(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoHeSegment[] newArray(int size) {
            return new VivoHeSegment[size];
        }
    };
    private final int[] heData;
    private final int mAmplitude;
    private final int mFreq;

    VivoHeSegment(Parcel in) {
        this(in.readInt(), in.readInt(), in.createIntArray());
    }

    public VivoHeSegment(int amp, int freq, int[] data) {
        this.mAmplitude = amp;
        this.mFreq = freq;
        this.heData = data;
    }

    public int getHeAmp() {
        return this.mAmplitude;
    }

    public int getHeFreq() {
        return this.mFreq;
    }

    public int[] getHeData() {
        return this.heData;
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
        return false;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoHeSegment resolve(int defaultAmplitude) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoHeSegment scale(float scaleFactor) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoHeSegment scaleLinearly(float scaleFactor) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public VivoHeSegment applyEffectStrength(int effectStrength) {
        return this;
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public void validate() {
    }

    public boolean equals(Object o) {
        if (!(o instanceof VivoHeSegment)) {
            return false;
        }
        VivoHeSegment other = (VivoHeSegment) o;
        return other.mAmplitude == this.mAmplitude && other.mFreq == this.mFreq && Arrays.equals(other.heData, this.heData);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mAmplitude), Integer.valueOf(this.mFreq), this.heData);
    }

    public String toString() {
        return "VivoHeSegment{mAmplitude=" + this.mAmplitude + ", mFreq=" + this.mFreq + ", data=" + Arrays.toString(this.heData) + "}";
    }

    @Override // android.os.vibrator.VibrationEffectSegment
    public String toDebugString() {
        return toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(11);
        out.writeInt(this.mAmplitude);
        out.writeInt(this.mFreq);
        out.writeIntArray(this.heData);
    }
}
