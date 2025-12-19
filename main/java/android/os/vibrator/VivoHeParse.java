package android.os.vibrator;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class VivoHeParse {
    private static final int ANDROID_VERSIONCODE_O = 26;
    private static final int CONTINUOUS_EVENT = 4096;
    private static final String EVENT_KEY_DURATION = "Duration";
    private static final String EVENT_KEY_EVENT = "Event";
    private static final String EVENT_KEY_HE_CURVE = "Curve";
    private static final String EVENT_KEY_HE_CURVE_POINT_TIME = "Time";
    private static final String EVENT_KEY_HE_FREQUENCY = "Frequency";
    private static final String EVENT_KEY_HE_INTENSITY = "Intensity";
    private static final String EVENT_KEY_HE_PARAMETERS = "Parameters";
    private static final String EVENT_KEY_HE_TYPE = "Type";
    private static final String EVENT_KEY_RELATIVE_TIME = "RelativeTime";
    private static final String EVENT_TYPE_HE_CONTINUOUS_NAME = "continuous";
    private static final String EVENT_TYPE_HE_TRANSIENT_NAME = "transient";
    private static final int FORMAT_VERSION = 2;
    private static final int HE2_0_PATTERN_WRAP_NUM = 10;
    private static final int HE_CURVE_POINT_0_FREQUENCY = 9;
    private static final int HE_CURVE_POINT_0_INTENSITY = 8;
    private static final int HE_CURVE_POINT_0_TIME = 7;
    private static final int HE_DEFAULT_DURATION = 0;
    private static final int HE_DEFAULT_RELATIVE_TIME = 400;
    private static final int HE_DURATION = 4;
    private static final int HE_FREQUENCY = 3;
    private static final int HE_INTENSITY = 2;
    private static final String HE_META_DATA_KEY = "Metadata";
    private static final int HE_POINT_COUNT = 6;
    private static final int HE_RELATIVE_TIME = 1;
    private static final int HE_TYPE = 0;
    private static final int HE_VALUE_LENGTH = 55;
    private static final String HE_VERSION_KEY = "Version";
    private static final int HE_VIB_INDEX = 5;
    private static final int MAX_EVENT_COUNT = 16;
    private static final int MAX_FREQ = 100;
    private static final int MAX_INTENSITY = 100;
    private static final int MAX_PATERN_EVENT_LAST_TIME = 5000;
    private static final int MAX_PATERN_LAST_TIME = 50000;
    private static final int MAX_POINT_COUNT = 16;
    private static final String PATTERN_KEY_EVENT_VIB_ID = "Index";
    private static final String PATTERN_KEY_PATTERN = "Pattern";
    private static final String PATTERN_KEY_PATTERN_ABS_TIME = "AbsoluteTime";
    private static final String PATTERN_KEY_PATTERN_LIST = "PatternList";
    private static final String TAG = "VivoHeParse";
    private static final int TRANSIENT_EVENT = 4097;
    private static final int VIBRATION_EFFECT_SUPPORT_NO = 2;
    private static int mRichtapMajorVersion = 0;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x011f, code lost:
    
        vivo.util.VSlog.e(android.os.vibrator.VivoHeParse.TAG, "Invalid event type");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.vibrator.VivoHeParse.Pattern getSerializationDataHe_1_0(int r23, java.lang.String r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.vibrator.VivoHeParse.getSerializationDataHe_1_0(int, java.lang.String):android.os.vibrator.VivoHeParse$Pattern");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f7, code lost:
    
        vivo.util.VSlog.e(android.os.vibrator.VivoHeParse.TAG, "Invalid event type");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.vibrator.VivoHeParse.Pattern getSerializationDataHe_2_0(int r20, org.json.JSONArray r21, int r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.vibrator.VivoHeParse.getSerializationDataHe_2_0(int, org.json.JSONArray, int, int):android.os.vibrator.VivoHeParse$Pattern");
    }

    static abstract class Event {
        int heVersion;
        int mDuration;
        int mFreq;
        int mIntensity;
        int mLen;
        int mRelativeTime;
        int mType;
        int mVibId = 2;

        abstract int getDataLen();

        abstract int[] getEventData();

        Event() {
        }

        public String toString() {
            return "{heVersion=" + this.heVersion + " mType=" + this.mType + " mLen=" + this.mLen + " mVibId=" + this.mVibId + " mRelativeTime=" + this.mRelativeTime + " mIntensity=" + this.mIntensity + " mFreq=" + this.mFreq + " mDuration=" + this.mDuration + '}';
        }
    }

    private static class TransientEvent extends Event {
        public TransientEvent(int heVer) {
            this.heVersion = heVer;
            if (this.heVersion == 2) {
                this.mLen = 7;
            } else if (this.heVersion == 1) {
                this.mLen = 17;
            }
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        int getDataLen() {
            return this.mLen;
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        int[] getEventData() {
            int[] data = new int[this.mLen];
            if (this.heVersion == 1) {
                Arrays.fill(data, 0);
                data[0] = this.mType;
                data[1] = this.mRelativeTime;
                data[2] = this.mIntensity;
                data[3] = this.mFreq;
                data[4] = this.mDuration;
            } else if (this.heVersion == 2) {
                Arrays.fill(data, 0);
                data[0] = this.mType;
                data[1] = this.mLen - 2;
                data[2] = this.mVibId;
                data[3] = this.mRelativeTime;
                data[4] = this.mIntensity;
                data[5] = this.mFreq;
                data[6] = this.mDuration;
            }
            return data;
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        public String toString() {
            return "Transient: " + super.toString();
        }
    }

    private static class Point {
        int mFreq;
        int mIntensity;
        int mTime;

        private Point() {
        }
    }

    private static class ContinuousEvent extends Event {
        Point[] mPoint;
        int mPointNum;

        ContinuousEvent(int heVer) {
            this.heVersion = heVer;
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        int getDataLen() {
            int pointOffset;
            if (this.heVersion == 1) {
                pointOffset = 5;
            } else {
                int pointOffset2 = this.heVersion;
                if (pointOffset2 == 2) {
                    pointOffset = 8;
                } else {
                    return 0;
                }
            }
            return (this.mPointNum * 3) + pointOffset;
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        int[] getEventData() {
            int pointOffset;
            int[] data;
            if (this.heVersion == 1) {
                pointOffset = 5;
                data = new int[(this.mPointNum * 3) + 5];
                Arrays.fill(data, 0);
                data[0] = this.mType;
                data[1] = this.mRelativeTime;
                data[2] = this.mIntensity;
                data[3] = this.mFreq;
                data[4] = this.mDuration;
            } else {
                int pointOffset2 = this.heVersion;
                if (pointOffset2 == 2) {
                    pointOffset = 8;
                    data = new int[(this.mPointNum * 3) + 8];
                    Arrays.fill(data, 0);
                    data[0] = this.mType;
                    data[1] = ((this.mPointNum * 3) + 8) - 2;
                    data[2] = this.mVibId;
                    data[3] = this.mRelativeTime;
                    data[4] = this.mIntensity;
                    data[5] = this.mFreq;
                    data[6] = this.mDuration;
                    data[7] = this.mPointNum;
                } else {
                    return null;
                }
            }
            int i = 0;
            while (i < this.mPointNum) {
                int pointOffset3 = pointOffset + 1;
                data[pointOffset] = this.mPoint[i].mTime;
                int pointOffset4 = pointOffset3 + 1;
                data[pointOffset3] = this.mPoint[i].mIntensity;
                data[pointOffset4] = this.mPoint[i].mFreq;
                i++;
                pointOffset = pointOffset4 + 1;
            }
            return data;
        }

        @Override // android.os.vibrator.VivoHeParse.Event
        public String toString() {
            return "Continuous: " + super.toString() + " { mPointNum=" + this.mPointNum + " mPoint=" + Arrays.toString(this.mPoint) + "}";
        }
    }

    public static class Pattern {
        int heVersion;
        Event[] mEvent;
        int mPatternIdx = 0;
        int mAbsolutime = 0;
        int mEventLen = 0;

        Pattern(int heVer) {
            this.heVersion = 1;
            this.heVersion = heVer;
        }

        public int getPatternDataLen() {
            int totalLen = 0;
            for (Event evt : this.mEvent) {
                if (evt == null) {
                    break;
                }
                totalLen += evt.getDataLen();
            }
            if (this.heVersion == 1) {
                return totalLen + 1;
            }
            if (this.heVersion == 2) {
                return totalLen + 3;
            }
            return totalLen;
        }

        public int[] getPatternData() {
            int len = getPatternDataLen();
            int offset = 0;
            int[] data = new int[len];
            if (this.heVersion == 1) {
                int offset2 = 0 + 1;
                data[0] = this.heVersion;
                offset = offset2;
            } else {
                int offset3 = this.heVersion;
                if (offset3 == 2) {
                    int offset4 = 0 + 1;
                    data[0] = this.mPatternIdx;
                    int offset5 = offset4 + 1;
                    data[offset4] = this.mAbsolutime;
                    data[offset5] = this.mEventLen;
                    offset = offset5 + 1;
                }
            }
            for (int i = 0; i < this.mEventLen; i++) {
                int[] tData = this.mEvent[i].getEventData();
                int tLen = this.mEvent[i].getDataLen();
                System.arraycopy(tData, 0, data, offset, tLen);
                offset += tLen;
            }
            return data;
        }
    }

    public static class SendData {
        public static final int WARAP_COUNT = 10;
        public int pid;
        public int seq;
        public int formatVersion = 2;
        public int heVersion = 2;
        public int patternLen = 0;
        public int patternWrapIdx = 0;
        public Pattern[] pattern = new Pattern[10];

        int getSendDataLen() {
            int len = 0;
            for (Pattern ptn : this.pattern) {
                if (ptn == null) {
                    break;
                }
                len += ptn.getPatternDataLen();
            }
            return len + 5;
        }

        public void clearData() {
            this.patternWrapIdx = 0;
            for (Pattern pattern : this.pattern) {
            }
        }

        public int[] sendDataSerialization() {
            int len = getSendDataLen();
            int[] data = new int[len];
            int offset = 0 + 1;
            data[0] = this.formatVersion;
            int offset2 = offset + 1;
            data[offset] = this.heVersion;
            int offset3 = offset2 + 1;
            data[offset2] = this.pid;
            int offset4 = offset3 + 1;
            data[offset3] = this.seq;
            int offset5 = offset4 + 1;
            data[offset4] = this.patternLen;
            for (int i = 0; i < this.pattern.length && this.pattern[i] != null; i++) {
                int[] tData = this.pattern[i].getPatternData();
                int tLen = this.pattern[i].getPatternDataLen();
                System.arraycopy(tData, 0, data, offset5, tLen);
                offset5 += tLen;
            }
            return data;
        }
    }
}
