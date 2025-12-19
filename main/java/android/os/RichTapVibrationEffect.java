package android.os;

import android.app.ActivityThread;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcelable;
import android.os.vibrator.SystemVibratorExtension;
import android.util.Log;
import com.vivo.common.utils.VLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public class RichTapVibrationEffect {
    private static final int AAC_CLIENT = 16711680;
    private static final Parcelable.Creator<VibrationEffect> CREATOR;
    private static String DEFAULT_EXT_PREBAKED_STRENGTH = null;
    private static final int EFFECT_ID_START = 4096;
    private static final int HONOR_CLIENT = 327680;
    private static final int LENOVO_CLIENT = 393216;
    private static final int MAJOR_RICHTAP_VERSION = 6144;
    private static final int MINOR_RICHTAP_VERSION = 16;
    private static final int MI_CLIENT = 196608;
    private static final int ONEPLUS_CLIENT = 131072;
    private static final int OPPO_CLIENT = 65536;
    private static final int PARCEL_TOKEN_ENVELOPE = 10012;
    private static final int PARCEL_TOKEN_EXT_PREBAKED = 10011;
    private static final int PARCEL_TOKEN_PATTERN_HE = 10013;
    private static final int PARCEL_TOKEN_PATTERN_HE_LOOP_PARAMETER = 10014;
    private static final String TAG = "RichTapVibrationEffect";
    private static final int VIBRATION_EFFECT_SUPPORT_NO = 2;
    private static final int VIBRATION_EFFECT_SUPPORT_UNKNOWN = 0;
    private static final int VIBRATION_EFFECT_SUPPORT_YES = 1;
    private static final int VIVO_CLIENT = 262144;
    private static final int ZTE_CLIENT = 458752;
    private static Map<String, Integer> commonEffects = new HashMap();
    private static Map<String, Integer> effectStrength = new HashMap();

    static {
        effectStrength.put("LIGHT", 0);
        effectStrength.put("MEDIUM", 1);
        effectStrength.put("STRONG", 2);
        DEFAULT_EXT_PREBAKED_STRENGTH = "STRONG";
        CREATOR = new Parcelable.Creator<VibrationEffect>() { // from class: android.os.RichTapVibrationEffect.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VibrationEffect createFromParcel(Parcel in) {
                int token = in.readInt();
                VLog.d(RichTapVibrationEffect.TAG, "read token: " + token + "!");
                switch (token) {
                    case 10011:
                        return new ExtPrebaked(in);
                    case 10012:
                        return new Envelope(in);
                    case 10013:
                        return new PatternHe(in);
                    case 10014:
                        return new PatternHeParameter(in);
                    default:
                        throw new IllegalStateException("Unexpected vibration event type token in parcel.");
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VibrationEffect[] newArray(int size) {
                return new VibrationEffect[size];
            }
        };
    }

    private RichTapVibrationEffect() {
    }

    public static VibrationEffect createExtPreBaked(int effectId, int strength) {
        effectStrength.get(DEFAULT_EXT_PREBAKED_STRENGTH).intValue();
        VibrationEffect effect = new ExtPrebaked(effectId + 4096, strength);
        effect.validate();
        return effect;
    }

    public static VibrationEffect createEnvelope(int[] relativeTimeArr, int[] scaleArr, int[] freqArr, boolean steepMode, int amplitude) {
        VibrationEffect effect = new Envelope(relativeTimeArr, scaleArr, freqArr, steepMode, amplitude);
        effect.validate();
        return effect;
    }

    public static VibrationEffect createPatternHeParameter(int interval, int amplitude, int freq) {
        VibrationEffect effect = new PatternHeParameter(interval, amplitude, freq);
        VLog.d(TAG, "interval:" + interval + " amplitude:" + amplitude + " freq:" + freq);
        effect.validate();
        return effect;
    }

    public static VibrationEffect createPatternHeWithParam(int[] patternInfo, int looper, int interval, int amplitude, int freq) {
        VLog.d(TAG, "looper: " + looper + " interval:" + interval + " amplitude:" + amplitude + " freq:" + freq + " pattern0: " + patternInfo[0] + " pattern1:" + patternInfo[1]);
        VibrationEffect effect = new PatternHe(patternInfo, looper, interval, amplitude, freq);
        effect.validate();
        return effect;
    }

    public static int checkIfRichTapSupport() {
        String pkg = ActivityThread.currentPackageName();
        boolean status = SystemVibratorExtension.checkVHapticSupport(pkg);
        VLog.e(TAG, "checkIfRichTapSupport, Uid: " + Process.myUid() + " Package: " + pkg + " Status: " + status);
        if (status) {
            return 268304;
        }
        return 2;
    }

    public static final class ExtPrebaked extends VibrationEffect implements Parcelable {
        public static final Parcelable.Creator<ExtPrebaked> CREATOR = new Parcelable.Creator<ExtPrebaked>() { // from class: android.os.RichTapVibrationEffect.ExtPrebaked.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExtPrebaked createFromParcel(Parcel in) {
                in.readInt();
                return new ExtPrebaked(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExtPrebaked[] newArray(int size) {
                return new ExtPrebaked[size];
            }
        };
        private int mEffectId;
        private int mStrength;

        public ExtPrebaked(Parcel in) {
            this(in.readInt(), in.readInt());
        }

        public ExtPrebaked(int effectId, int strength) {
            this.mEffectId = effectId;
            this.mStrength = strength;
        }

        public int getId() {
            return this.mEffectId;
        }

        public int getScale() {
            return this.mStrength;
        }

        @Override // android.os.VibrationEffect
        public long[] computeCreateWaveformOffOnTimingsOrNull() {
            return new long[0];
        }

        @Override // android.os.VibrationEffect
        public void validate() {
            if (this.mEffectId < 0) {
                throw new IllegalArgumentException("Unknown ExtPrebaked effect type (value=" + this.mEffectId + NavigationBarInflaterView.KEY_CODE_END);
            }
            if (this.mStrength < 1 || this.mStrength > 100) {
                throw new IllegalArgumentException("mStrength must be between 1 and 100 inclusive (mStrength=" + this.mStrength + NavigationBarInflaterView.KEY_CODE_END);
            }
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect cropToLengthOrNull(int length) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public long getDuration() {
            return -1L;
        }

        @Override // android.os.VibrationEffect
        public boolean areVibrationFeaturesSupported(VibratorInfo vibratorInfo) {
            return true;
        }

        @Override // android.os.VibrationEffect
        public ExtPrebaked resolve(int defaultAmplitude) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public ExtPrebaked scale(float scaleFactor) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect applyRepeatingIndefinitely(boolean wantRepeating, int loopDelayMs) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public String toDebugString() {
            return toString();
        }

        @Override // android.os.VibrationEffect
        public boolean isHapticFeedbackCandidate() {
            return false;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ExtPrebaked)) {
                return false;
            }
            ExtPrebaked other = (ExtPrebaked) o;
            return this.mEffectId == other.mEffectId && this.mStrength == other.mStrength;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mEffectId), Integer.valueOf(this.mStrength));
        }

        public String toString() {
            return "ExtPrebaked {mEffectId=" + this.mEffectId + "mStrength = " + this.mStrength + "}";
        }

        @Override // android.os.VibrationEffect, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeInt(10011);
            out.writeInt(this.mEffectId);
            out.writeInt(this.mStrength);
        }
    }

    public static final class Envelope extends VibrationEffect implements Parcelable {
        public static final Parcelable.Creator<Envelope> CREATOR = new Parcelable.Creator<Envelope>() { // from class: android.os.RichTapVibrationEffect.Envelope.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Envelope createFromParcel(Parcel in) {
                in.readInt();
                return new Envelope(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Envelope[] newArray(int size) {
                return new Envelope[size];
            }
        };
        private int amplitude;
        private int[] freqArr;
        private int[] relativeTimeArr;
        private int[] scaleArr;
        private boolean steepMode;

        public Envelope(Parcel in) {
            this(in.createIntArray(), in.createIntArray(), in.createIntArray(), in.readInt() == 1, in.readInt());
        }

        public Envelope(int[] relativeTimeArr, int[] scaleArr, int[] freqArr, boolean steepMode, int amplitude) {
            this.relativeTimeArr = Arrays.copyOf(relativeTimeArr, 4);
            this.scaleArr = Arrays.copyOf(scaleArr, 4);
            this.freqArr = Arrays.copyOf(freqArr, 4);
            this.steepMode = steepMode;
            this.amplitude = amplitude;
        }

        public int[] getRelativeTimeArr() {
            return this.relativeTimeArr;
        }

        public int[] getScaleArr() {
            return this.scaleArr;
        }

        public int[] getFreqArr() {
            return this.freqArr;
        }

        public boolean isSteepMode() {
            return this.steepMode;
        }

        public int getAmplitude() {
            return this.amplitude;
        }

        @Override // android.os.VibrationEffect
        public long[] computeCreateWaveformOffOnTimingsOrNull() {
            return new long[0];
        }

        @Override // android.os.VibrationEffect
        public void validate() {
            for (int i = 0; i < 4; i++) {
                if (this.relativeTimeArr[i] < 0) {
                    throw new IllegalArgumentException("relative time can not be negative");
                }
                if (this.scaleArr[i] < 0) {
                    throw new IllegalArgumentException("scale can not be negative");
                }
                if (this.freqArr[i] < 0) {
                    throw new IllegalArgumentException("freq must be positive");
                }
            }
            int i2 = this.amplitude;
            if (i2 < -1 || this.amplitude == 0 || this.amplitude > 255) {
                throw new IllegalArgumentException("amplitude must either be DEFAULT_AMPLITUDE, or between 1 and 255 inclusive (amplitude=" + this.amplitude + NavigationBarInflaterView.KEY_CODE_END);
            }
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect cropToLengthOrNull(int length) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public long getDuration() {
            return -1L;
        }

        @Override // android.os.VibrationEffect
        public boolean areVibrationFeaturesSupported(VibratorInfo vibratorInfo) {
            return true;
        }

        @Override // android.os.VibrationEffect
        public Envelope resolve(int defaultAmplitude) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public Envelope scale(float scaleFactor) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect applyRepeatingIndefinitely(boolean wantRepeating, int loopDelayMs) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public String toDebugString() {
            return toString();
        }

        @Override // android.os.VibrationEffect
        public boolean isHapticFeedbackCandidate() {
            return false;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Envelope)) {
                return false;
            }
            Envelope other = (Envelope) o;
            int[] timeArr = other.getRelativeTimeArr();
            int[] scArr = other.getScaleArr();
            int[] frArr = other.getFreqArr();
            return this.amplitude == other.getAmplitude() && Arrays.equals(timeArr, this.relativeTimeArr) && Arrays.equals(scArr, this.scaleArr) && Arrays.equals(frArr, this.freqArr) && other.isSteepMode() == this.steepMode;
        }

        public int hashCode() {
            return this.relativeTimeArr[2] + this.scaleArr[2] + this.freqArr[2];
        }

        public String toString() {
            return "Envelope { steepMode=" + this.steepMode + ", amplitude=" + this.amplitude + ", relativeTimeArr=" + Arrays.toString(this.relativeTimeArr) + ", scaleArr=" + Arrays.toString(this.scaleArr) + ", freqArr=" + Arrays.toString(this.freqArr) + "}";
        }

        @Override // android.os.VibrationEffect, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(10012);
            parcel.writeIntArray(this.relativeTimeArr);
            parcel.writeIntArray(this.scaleArr);
            parcel.writeIntArray(this.freqArr);
            parcel.writeInt(this.steepMode ? 1 : 0);
            parcel.writeInt(this.amplitude);
        }
    }

    public static final class PatternHeParameter extends VibrationEffect implements Parcelable {
        public static final Parcelable.Creator<PatternHeParameter> CREATOR = new Parcelable.Creator<PatternHeParameter>() { // from class: android.os.RichTapVibrationEffect.PatternHeParameter.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PatternHeParameter createFromParcel(Parcel in) {
                in.readInt();
                return new PatternHeParameter(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PatternHeParameter[] newArray(int size) {
                return new PatternHeParameter[size];
            }
        };
        private final String TAG = "PatternHeParameter";
        private int mAmplitude;
        private int mFreq;
        private int mInterval;

        public PatternHeParameter(Parcel in) {
            this.mInterval = in.readInt();
            this.mAmplitude = in.readInt();
            this.mFreq = in.readInt();
            VLog.d("PatternHeParameter", "parcel mInterval:" + this.mInterval + " mAmplitude:" + this.mAmplitude + " mFreq:" + this.mFreq);
        }

        public PatternHeParameter(int interval, int amplitude, int freq) {
            this.mInterval = interval;
            this.mAmplitude = amplitude;
            this.mFreq = freq;
            VLog.d("PatternHeParameter", "mInterval:" + this.mInterval + " mAmplitude:" + this.mAmplitude + " mFreq:" + this.mFreq);
        }

        public int getInterval() {
            return this.mInterval;
        }

        public int getAmplitude() {
            return this.mAmplitude;
        }

        public int getFreq() {
            return this.mFreq;
        }

        @Override // android.os.VibrationEffect
        public long[] computeCreateWaveformOffOnTimingsOrNull() {
            return new long[0];
        }

        @Override // android.os.VibrationEffect
        public void validate() {
            if (this.mAmplitude < -1 || this.mAmplitude > 255 || this.mInterval < -1 || this.mFreq < -1) {
                throw new IllegalArgumentException("mAmplitude=" + this.mAmplitude + " mInterval=" + this.mInterval + " mFreq=" + this.mFreq);
            }
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect cropToLengthOrNull(int length) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public long getDuration() {
            return -1L;
        }

        @Override // android.os.VibrationEffect
        public boolean areVibrationFeaturesSupported(VibratorInfo vibratorInfo) {
            return true;
        }

        @Override // android.os.VibrationEffect
        public PatternHeParameter resolve(int defaultAmplitude) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public PatternHeParameter scale(float scaleFactor) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect applyRepeatingIndefinitely(boolean wantRepeating, int loopDelayMs) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public String toDebugString() {
            return toString();
        }

        @Override // android.os.VibrationEffect
        public boolean isHapticFeedbackCandidate() {
            return false;
        }

        public boolean equals(Object o) {
            if (!(o instanceof PatternHeParameter)) {
                return false;
            }
            PatternHeParameter other = (PatternHeParameter) o;
            int interval = other.getInterval();
            int amplitude = other.getAmplitude();
            int freq = other.getFreq();
            return interval == this.mInterval && amplitude == this.mAmplitude && freq == this.mFreq;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mInterval), Integer.valueOf(this.mAmplitude), Integer.valueOf(this.mFreq));
        }

        public String toString() {
            return "PatternHeParameter { mInterval=" + this.mInterval + ", mAmplitude=" + this.mAmplitude + ", mFreq=" + this.mFreq + "}";
        }

        @Override // android.os.VibrationEffect, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeInt(10014);
            out.writeInt(this.mInterval);
            out.writeInt(this.mAmplitude);
            out.writeInt(this.mFreq);
            Log.d("PatternHeParameter", "writeToParcel mInterval:" + this.mInterval + " mAmplitude:" + this.mAmplitude + " mFreq:" + this.mFreq);
        }
    }

    public static final class PatternHe extends VibrationEffect implements Parcelable {
        public static final Parcelable.Creator<PatternHe> CREATOR = new Parcelable.Creator<PatternHe>() { // from class: android.os.RichTapVibrationEffect.PatternHe.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PatternHe createFromParcel(Parcel in) {
                in.readInt();
                return new PatternHe(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PatternHe[] newArray(int size) {
                return new PatternHe[size];
            }
        };
        private int mAmplitude;
        private int mFreq;
        private int mInterval;
        private int mLooper;
        private int mPatternCount;
        private int[] mPatternInfo;

        public PatternHe(Parcel in) {
            this.mPatternCount = -1;
            this.mPatternInfo = in.createIntArray();
            this.mLooper = in.readInt();
            this.mInterval = in.readInt();
            this.mAmplitude = in.readInt();
            this.mFreq = in.readInt();
            this.mPatternCount = in.readInt();
        }

        public PatternHe(int[] patternInfo, int looper, int interval, int amplitude, int freq) {
            this.mPatternCount = -1;
            this.mPatternInfo = patternInfo;
            this.mLooper = looper;
            this.mInterval = interval;
            this.mFreq = freq;
            this.mAmplitude = amplitude;
            this.mPatternCount = RichTapVibrationEffect.getPatternArrayCount(patternInfo);
        }

        public int[] getPatternInfo() {
            return this.mPatternInfo;
        }

        public int getLooper() {
            return this.mLooper;
        }

        public int getInterval() {
            return this.mInterval;
        }

        public int getAmplitude() {
            return this.mAmplitude;
        }

        public int getFreq() {
            return this.mFreq;
        }

        public int getPatternCount() {
            return this.mPatternCount;
        }

        @Override // android.os.VibrationEffect
        public long[] computeCreateWaveformOffOnTimingsOrNull() {
            return new long[0];
        }

        @Override // android.os.VibrationEffect
        public void validate() {
            if (this.mPatternCount < 0) {
                throw new IllegalArgumentException("pattern must greater 0");
            }
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect cropToLengthOrNull(int length) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public long getDuration() {
            return -1L;
        }

        @Override // android.os.VibrationEffect
        public boolean areVibrationFeaturesSupported(VibratorInfo vibratorInfo) {
            return true;
        }

        @Override // android.os.VibrationEffect
        public PatternHe resolve(int defaultAmplitude) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public PatternHe scale(float scaleFactor) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public VibrationEffect applyRepeatingIndefinitely(boolean wantRepeating, int loopDelayMs) {
            return this;
        }

        @Override // android.os.VibrationEffect
        public String toDebugString() {
            return toString();
        }

        @Override // android.os.VibrationEffect
        public boolean isHapticFeedbackCandidate() {
            return false;
        }

        public boolean equals(Object o) {
            if (!(o instanceof PatternHe)) {
                return false;
            }
            PatternHe other = (PatternHe) o;
            return other.mLooper == this.mLooper && other.mInterval == this.mInterval && other.mAmplitude == this.mAmplitude && other.mFreq == this.mFreq;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mLooper), Integer.valueOf(this.mInterval), Integer.valueOf(this.mAmplitude), Integer.valueOf(this.mFreq));
        }

        public String toString() {
            return "PatternHe { mLooper=" + this.mLooper + ", mInterval=" + this.mInterval + ", mAmplitude=" + this.mAmplitude + ", mFreq=" + this.mFreq + ", mPatternCount=" + this.mPatternCount + ", mPatternInfo=" + Arrays.toString(this.mPatternInfo) + "}";
        }

        @Override // android.os.VibrationEffect, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeInt(10013);
            out.writeIntArray(this.mPatternInfo);
            out.writeInt(this.mLooper);
            out.writeInt(this.mInterval);
            out.writeInt(this.mAmplitude);
            out.writeInt(this.mFreq);
            out.writeInt(this.mPatternCount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getPatternArrayCount(int[] pattern) {
        if (pattern.length < 5) {
            return -1;
        }
        if (pattern[1] != 2) {
            if (pattern[0] != 1) {
                return -1;
            }
            return 1;
        }
        int count_l = pattern[4] & 65535;
        int count_h = (pattern[4] >> 16) & 65535;
        int ret = count_l < count_h ? count_l : count_h;
        return ret;
    }

    public static final boolean isExtendedEffect(int token) {
        switch (token) {
            case 10011:
            case 10012:
            case 10013:
            case 10014:
                return true;
            default:
                return false;
        }
    }

    public static final VibrationEffect createExtendedEffect(Parcel in) {
        int offset = in.dataPosition() - 4;
        in.setDataPosition(offset);
        return CREATOR.createFromParcel(in);
    }
}
