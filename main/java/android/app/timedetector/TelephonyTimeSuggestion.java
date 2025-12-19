package android.app.timedetector;

import android.app.time.UnixEpochTime;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TelephonyTimeSuggestion implements Parcelable {
    public static final Parcelable.Creator<TelephonyTimeSuggestion> CREATOR = new Parcelable.Creator<TelephonyTimeSuggestion>() { // from class: android.app.timedetector.TelephonyTimeSuggestion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TelephonyTimeSuggestion createFromParcel(Parcel in) {
            return TelephonyTimeSuggestion.createFromParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TelephonyTimeSuggestion[] newArray(int size) {
            return new TelephonyTimeSuggestion[size];
        }
    };
    private ArrayList<String> mDebugInfo;
    private final int mSlotIndex;
    private final UnixEpochTime mUnixEpochTime;

    private TelephonyTimeSuggestion(Builder builder) {
        this.mSlotIndex = builder.mSlotIndex;
        this.mUnixEpochTime = builder.mUnixEpochTime;
        this.mDebugInfo = builder.mDebugInfo != null ? new ArrayList<>(builder.mDebugInfo) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TelephonyTimeSuggestion createFromParcel(Parcel in) {
        int slotIndex = in.readInt();
        UnixEpochTime unixEpochTime = (UnixEpochTime) in.readParcelable(null, UnixEpochTime.class);
        TelephonyTimeSuggestion suggestion = new Builder(slotIndex).setUnixEpochTime(unixEpochTime).build();
        ArrayList<String> debugInfo = in.readArrayList(null, String.class);
        if (debugInfo != null) {
            suggestion.addDebugInfo(debugInfo);
        }
        return suggestion;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.timedetector.TelephonyTimeSuggestion parseCommandLineArg(android.os.ShellCommand r9) throws java.lang.IllegalArgumentException {
        /*
            r0 = 0
            r1 = 0
            r2 = 0
        L3:
            java.lang.String r3 = r9.getNextArg()
            r4 = r3
            if (r3 == 0) goto L7f
            int r3 = r4.hashCode()
            switch(r3) {
                case 16142561: goto L30;
                case 48316014: goto L26;
                case 410278458: goto L1c;
                case 2069298417: goto L12;
                default: goto L11;
            }
        L11:
            goto L3a
        L12:
            java.lang.String r3 = "--slot_index"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 0
            goto L3b
        L1c:
            java.lang.String r3 = "--unix_epoch_time"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 3
            goto L3b
        L26:
            java.lang.String r3 = "--elapsed_realtime"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 2
            goto L3b
        L30:
            java.lang.String r3 = "--reference_time"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 1
            goto L3b
        L3a:
            r3 = -1
        L3b:
            switch(r3) {
                case 0: goto L71;
                case 1: goto L64;
                case 2: goto L64;
                case 3: goto L57;
                default: goto L3e;
            }
        L3e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Unknown option: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.String r5 = r5.toString()
            r3.<init>(r5)
            throw r3
        L57:
            java.lang.String r3 = r9.getNextArgRequired()
            long r5 = java.lang.Long.parseLong(r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            goto L7e
        L64:
            java.lang.String r3 = r9.getNextArgRequired()
            long r5 = java.lang.Long.parseLong(r3)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            goto L7e
        L71:
            java.lang.String r3 = r9.getNextArgRequired()
            int r3 = java.lang.Integer.parseInt(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
        L7e:
            goto L3
        L7f:
            if (r0 == 0) goto Lba
            if (r1 == 0) goto Lb2
            if (r2 == 0) goto Laa
            android.app.time.UnixEpochTime r3 = new android.app.time.UnixEpochTime
            long r5 = r1.longValue()
            long r7 = r2.longValue()
            r3.<init>(r5, r7)
            android.app.timedetector.TelephonyTimeSuggestion$Builder r5 = new android.app.timedetector.TelephonyTimeSuggestion$Builder
            int r6 = r0.intValue()
            r5.<init>(r6)
            android.app.timedetector.TelephonyTimeSuggestion$Builder r5 = r5.setUnixEpochTime(r3)
            java.lang.String r6 = "Command line injection"
            android.app.timedetector.TelephonyTimeSuggestion$Builder r5 = r5.addDebugInfo(r6)
            android.app.timedetector.TelephonyTimeSuggestion r6 = r5.build()
            return r6
        Laa:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No unixEpochTimeMillis specified."
            r3.<init>(r5)
            throw r3
        Lb2:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No elapsedRealtimeMillis specified."
            r3.<init>(r5)
            throw r3
        Lba:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No slotIndex specified."
            r3.<init>(r5)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.timedetector.TelephonyTimeSuggestion.parseCommandLineArg(android.os.ShellCommand):android.app.timedetector.TelephonyTimeSuggestion");
    }

    public static void printCommandLineOpts(PrintWriter pw) {
        pw.println("Telephony suggestion options:");
        pw.println("  --slot_index <number>");
        pw.println("  --elapsed_realtime <elapsed realtime millis>");
        pw.println("  --unix_epoch_time <Unix epoch time millis>");
        pw.println();
        pw.println("See " + TelephonyTimeSuggestion.class.getName() + " for more information");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mSlotIndex);
        dest.writeParcelable(this.mUnixEpochTime, 0);
        dest.writeList(this.mDebugInfo);
    }

    public int getSlotIndex() {
        return this.mSlotIndex;
    }

    public UnixEpochTime getUnixEpochTime() {
        return this.mUnixEpochTime;
    }

    public List<String> getDebugInfo() {
        return this.mDebugInfo == null ? Collections.emptyList() : Collections.unmodifiableList(this.mDebugInfo);
    }

    public void addDebugInfo(String debugInfo) {
        if (this.mDebugInfo == null) {
            this.mDebugInfo = new ArrayList<>();
        }
        this.mDebugInfo.add(debugInfo);
    }

    public void addDebugInfo(List<String> debugInfo) {
        if (this.mDebugInfo == null) {
            this.mDebugInfo = new ArrayList<>(debugInfo.size());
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
        TelephonyTimeSuggestion that = (TelephonyTimeSuggestion) o;
        if (this.mSlotIndex == that.mSlotIndex && Objects.equals(this.mUnixEpochTime, that.mUnixEpochTime)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSlotIndex), this.mUnixEpochTime);
    }

    public String toString() {
        return "TelephonyTimeSuggestion{mSlotIndex='" + this.mSlotIndex + DateFormat.QUOTE + ", mUnixEpochTime=" + this.mUnixEpochTime + ", mDebugInfo=" + this.mDebugInfo + '}';
    }

    public static final class Builder {
        private List<String> mDebugInfo;
        private final int mSlotIndex;
        private UnixEpochTime mUnixEpochTime;

        public Builder(int slotIndex) {
            this.mSlotIndex = slotIndex;
        }

        public Builder setUnixEpochTime(UnixEpochTime unixEpochTime) {
            this.mUnixEpochTime = unixEpochTime;
            return this;
        }

        public Builder addDebugInfo(String debugInfo) {
            if (this.mDebugInfo == null) {
                this.mDebugInfo = new ArrayList();
            }
            this.mDebugInfo.add(debugInfo);
            return this;
        }

        public TelephonyTimeSuggestion build() {
            return new TelephonyTimeSuggestion(this);
        }
    }
}
