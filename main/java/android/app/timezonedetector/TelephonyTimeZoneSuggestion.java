package android.app.timezonedetector;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TelephonyTimeZoneSuggestion implements Parcelable {
    public static final Parcelable.Creator<TelephonyTimeZoneSuggestion> CREATOR = new Parcelable.Creator<TelephonyTimeZoneSuggestion>() { // from class: android.app.timezonedetector.TelephonyTimeZoneSuggestion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TelephonyTimeZoneSuggestion createFromParcel(Parcel in) {
            return TelephonyTimeZoneSuggestion.createFromParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TelephonyTimeZoneSuggestion[] newArray(int size) {
            return new TelephonyTimeZoneSuggestion[size];
        }
    };
    public static final int MATCH_TYPE_EMULATOR_ZONE_ID = 4;
    public static final int MATCH_TYPE_NA = 0;
    public static final int MATCH_TYPE_NETWORK_COUNTRY_AND_OFFSET = 3;
    public static final int MATCH_TYPE_NETWORK_COUNTRY_ONLY = 2;
    public static final int MATCH_TYPE_TEST_NETWORK_OFFSET_ONLY = 5;
    public static final int NETWORK_TYPE_HOME = 1;
    public static final int NETWORK_TYPE_NULL = 0;
    public static final int NETWORK_TYPE_ROAMING = 5;
    public static final int QUALITY_MULTIPLE_ZONES_WITH_DIFFERENT_OFFSETS = 3;
    public static final int QUALITY_MULTIPLE_ZONES_WITH_SAME_OFFSET = 2;
    public static final int QUALITY_NA = 0;
    public static final int QUALITY_SINGLE_ZONE = 1;
    private List<String> mDebugInfo;
    private final int mMatchType;
    private final int mQuality;
    private final int mRegState;
    private final boolean mSimInsert;
    private final int mSlotIndex;
    private final String mZoneId;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MatchType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Quality {
    }

    public static TelephonyTimeZoneSuggestion createEmptySuggestion(int slotIndex, String debugInfo) {
        return new Builder(slotIndex).addDebugInfo(debugInfo).build();
    }

    private TelephonyTimeZoneSuggestion(Builder builder) {
        this.mSlotIndex = builder.mSlotIndex;
        this.mZoneId = builder.mZoneId;
        this.mMatchType = builder.mMatchType;
        this.mQuality = builder.mQuality;
        this.mDebugInfo = builder.mDebugInfo != null ? new ArrayList(builder.mDebugInfo) : null;
        this.mSimInsert = builder.mSimInsert;
        this.mRegState = builder.mRegState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TelephonyTimeZoneSuggestion createFromParcel(Parcel in) {
        int slotIndex = in.readInt();
        TelephonyTimeZoneSuggestion suggestion = new Builder(slotIndex).setZoneId(in.readString()).setMatchType(in.readInt()).setQuality(in.readInt()).setSimInsert(in.readBoolean()).setRegState(in.readInt()).build();
        List<String> debugInfo = in.readArrayList(TelephonyTimeZoneSuggestion.class.getClassLoader(), String.class);
        if (debugInfo != null) {
            suggestion.addDebugInfo(debugInfo);
        }
        return suggestion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mSlotIndex);
        dest.writeString(this.mZoneId);
        dest.writeInt(this.mMatchType);
        dest.writeInt(this.mQuality);
        dest.writeBoolean(this.mSimInsert);
        dest.writeInt(this.mRegState);
        dest.writeList(this.mDebugInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSlotIndex() {
        return this.mSlotIndex;
    }

    public String getZoneId() {
        return this.mZoneId;
    }

    public int getMatchType() {
        return this.mMatchType;
    }

    public int getQuality() {
        return this.mQuality;
    }

    public boolean isSimInsert() {
        return this.mSimInsert;
    }

    public int getRegState() {
        return this.mRegState;
    }

    public List<String> getDebugInfo() {
        return this.mDebugInfo == null ? Collections.emptyList() : Collections.unmodifiableList(this.mDebugInfo);
    }

    public void addDebugInfo(String debugInfo) {
        if (this.mDebugInfo == null) {
            this.mDebugInfo = new ArrayList();
        }
        this.mDebugInfo.add(debugInfo);
    }

    public void addDebugInfo(List<String> debugInfo) {
        if (this.mDebugInfo == null) {
            this.mDebugInfo = new ArrayList(debugInfo.size());
        }
        this.mDebugInfo.addAll(debugInfo);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TelephonyTimeZoneSuggestion that = (TelephonyTimeZoneSuggestion) o;
        if (this.mSlotIndex == that.mSlotIndex && this.mMatchType == that.mMatchType && this.mQuality == that.mQuality && Objects.equals(this.mZoneId, that.mZoneId) && this.mSimInsert == that.mSimInsert && this.mRegState == that.mRegState) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSlotIndex), this.mZoneId, Integer.valueOf(this.mMatchType), Integer.valueOf(this.mQuality), Boolean.valueOf(this.mSimInsert), Integer.valueOf(this.mRegState));
    }

    public String toString() {
        return "TelephonyTimeZoneSuggestion{mSlotIndex=" + this.mSlotIndex + ", mZoneId='" + this.mZoneId + DateFormat.QUOTE + ", mMatchType=" + this.mMatchType + ", mQuality=" + this.mQuality + ", mDebugInfo=" + this.mDebugInfo + ", mSimInsert=" + this.mSimInsert + ", mRegState=" + this.mRegState + '}';
    }

    public static final class Builder {
        private List<String> mDebugInfo;
        private int mMatchType;
        private int mQuality;
        private int mRegState;
        private boolean mSimInsert;
        private final int mSlotIndex;
        private String mZoneId;

        public Builder(int slotIndex) {
            this.mSlotIndex = slotIndex;
        }

        public Builder setZoneId(String zoneId) {
            this.mZoneId = zoneId;
            return this;
        }

        public Builder setMatchType(int matchType) {
            this.mMatchType = matchType;
            return this;
        }

        public Builder setQuality(int quality) {
            this.mQuality = quality;
            return this;
        }

        public Builder setSimInsert(boolean simInsert) {
            this.mSimInsert = simInsert;
            return this;
        }

        public Builder setRegState(int regState) {
            this.mRegState = regState;
            return this;
        }

        public Builder addDebugInfo(String debugInfo) {
            if (this.mDebugInfo == null) {
                this.mDebugInfo = new ArrayList();
            }
            this.mDebugInfo.add(debugInfo);
            return this;
        }

        void validate() {
            int quality = this.mQuality;
            int matchType = this.mMatchType;
            if (this.mZoneId == null) {
                if (quality != 0 || matchType != 0) {
                    throw new RuntimeException("Invalid quality or match type for null zone ID. quality=" + quality + ", matchType=" + matchType);
                }
            } else {
                boolean qualityValid = quality == 1 || quality == 2 || quality == 3;
                boolean matchTypeValid = matchType == 2 || matchType == 3 || matchType == 4 || matchType == 5;
                if (!qualityValid || !matchTypeValid) {
                    throw new RuntimeException("Invalid quality or match type with zone ID. quality=" + quality + ", matchType=" + matchType);
                }
            }
        }

        public TelephonyTimeZoneSuggestion build() {
            validate();
            return new TelephonyTimeZoneSuggestion(this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.timezonedetector.TelephonyTimeZoneSuggestion parseCommandLineArg(android.os.ShellCommand r8) throws java.lang.IllegalArgumentException {
        /*
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
        L4:
            java.lang.String r4 = r8.getNextArg()
            r5 = r4
            if (r4 == 0) goto L86
            int r4 = r5.hashCode()
            switch(r4) {
                case -174375148: goto L31;
                case 1274807534: goto L27;
                case 2037196639: goto L1d;
                case 2069298417: goto L13;
                default: goto L12;
            }
        L12:
            goto L3b
        L13:
            java.lang.String r4 = "--slot_index"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L12
            r4 = 0
            goto L3c
        L1d:
            java.lang.String r4 = "--quality"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L12
            r4 = 2
            goto L3c
        L27:
            java.lang.String r4 = "--zone_id"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L12
            r4 = 1
            goto L3c
        L31:
            java.lang.String r4 = "--match_type"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L12
            r4 = 3
            goto L3c
        L3b:
            r4 = -1
        L3c:
            switch(r4) {
                case 0: goto L77;
                case 1: goto L72;
                case 2: goto L65;
                case 3: goto L58;
                default: goto L3f;
            }
        L3f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Unknown option: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.String r6 = r6.toString()
            r4.<init>(r6)
            throw r4
        L58:
            java.lang.String r4 = r8.getNextArgRequired()
            int r4 = parseMatchTypeCommandLineArg(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L84
        L65:
            java.lang.String r4 = r8.getNextArgRequired()
            int r4 = parseQualityCommandLineArg(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            goto L84
        L72:
            java.lang.String r1 = r8.getNextArgRequired()
            goto L84
        L77:
            java.lang.String r4 = r8.getNextArgRequired()
            int r4 = java.lang.Integer.parseInt(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
        L84:
            goto L4
        L86:
            if (r0 == 0) goto Lbe
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r4 = new android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder
            int r6 = r0.intValue()
            r4.<init>(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 != 0) goto La2
            java.lang.String r6 = "_"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto La2
            r4.setZoneId(r1)
        La2:
            if (r2 == 0) goto Lab
            int r6 = r2.intValue()
            r4.setQuality(r6)
        Lab:
            if (r3 == 0) goto Lb4
            int r6 = r3.intValue()
            r4.setMatchType(r6)
        Lb4:
            java.lang.String r6 = "Command line injection"
            r4.addDebugInfo(r6)
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r6 = r4.build()
            return r6
        Lbe:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "No slotIndex specified."
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.timezonedetector.TelephonyTimeZoneSuggestion.parseCommandLineArg(android.os.ShellCommand):android.app.timezonedetector.TelephonyTimeZoneSuggestion");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int parseQualityCommandLineArg(java.lang.String r3) {
        /*
            int r0 = r3.hashCode()
            r1 = 2
            r2 = 1
            switch(r0) {
                case -902265784: goto L20;
                case -650306251: goto L15;
                case 1611832522: goto La;
                default: goto L9;
            }
        L9:
            goto L2b
        La:
            java.lang.String r0 = "multiple_different"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r1
            goto L2c
        L15:
            java.lang.String r0 = "multiple_same"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r2
            goto L2c
        L20:
            java.lang.String r0 = "single"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 0
            goto L2c
        L2b:
            r0 = -1
        L2c:
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L4a;
                case 2: goto L48;
                default: goto L2f;
            }
        L2f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unrecognized quality: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L48:
            r0 = 3
            return r0
        L4a:
            return r1
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.timezonedetector.TelephonyTimeZoneSuggestion.parseQualityCommandLineArg(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int parseMatchTypeCommandLineArg(java.lang.String r3) {
        /*
            int r0 = r3.hashCode()
            r1 = 2
            r2 = 3
            switch(r0) {
                case -1592694013: goto L29;
                case 556438401: goto L1e;
                case 957831062: goto L14;
                case 1336193813: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "emulator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 0
            goto L34
        L14:
            java.lang.String r0 = "country"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r1
            goto L34
        L1e:
            java.lang.String r0 = "test_network"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r2
            goto L34
        L29:
            java.lang.String r0 = "country_with_offset"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 1
            goto L34
        L33:
            r0 = -1
        L34:
            switch(r0) {
                case 0: goto L54;
                case 1: goto L53;
                case 2: goto L52;
                case 3: goto L50;
                default: goto L37;
            }
        L37:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unrecognized match_type: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L50:
            r0 = 5
            return r0
        L52:
            return r1
        L53:
            return r2
        L54:
            r0 = 4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.timezonedetector.TelephonyTimeZoneSuggestion.parseMatchTypeCommandLineArg(java.lang.String):int");
    }

    public static void printCommandLineOpts(PrintWriter pw) {
        pw.println("Telephony suggestion options:");
        pw.println("  --slot_index <number>");
        pw.println("  To withdraw a previous suggestion:");
        pw.println("    [--zone_id \"_\"]");
        pw.println("  To make a new suggestion:");
        pw.println("    --zone_id <Olson ID>");
        pw.println("    --quality <single|multiple_same|multiple_different>");
        pw.println("    --match_type <emulator|country_with_offset|country|test_network>");
        pw.println();
        pw.println("See " + TelephonyTimeZoneSuggestion.class.getName() + " for more information");
    }
}
