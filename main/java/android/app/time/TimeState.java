package android.app.time;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.PrintWriter;
import java.util.Objects;

@SystemApi
/* loaded from: classes.dex */
public final class TimeState implements Parcelable {
    public static final Parcelable.Creator<TimeState> CREATOR = new Parcelable.Creator<TimeState>() { // from class: android.app.time.TimeState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeState createFromParcel(Parcel in) {
            return TimeState.createFromParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeState[] newArray(int size) {
            return new TimeState[size];
        }
    };
    private final UnixEpochTime mUnixEpochTime;
    private final boolean mUserShouldConfirmTime;

    public TimeState(UnixEpochTime unixEpochTime, boolean userShouldConfirmTime) {
        this.mUnixEpochTime = (UnixEpochTime) Objects.requireNonNull(unixEpochTime);
        this.mUserShouldConfirmTime = userShouldConfirmTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TimeState createFromParcel(Parcel in) {
        UnixEpochTime unixEpochTime = (UnixEpochTime) in.readParcelable(null, UnixEpochTime.class);
        boolean userShouldConfirmId = in.readBoolean();
        return new TimeState(unixEpochTime, userShouldConfirmId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mUnixEpochTime, 0);
        dest.writeBoolean(this.mUserShouldConfirmTime);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.time.TimeState parseCommandLineArgs(android.os.ShellCommand r9) {
        /*
            r0 = 0
            r1 = 0
            r2 = 0
        L3:
            java.lang.String r3 = r9.getNextArg()
            r4 = r3
            if (r3 == 0) goto L75
            int r3 = r4.hashCode()
            switch(r3) {
                case 48316014: goto L26;
                case 410278458: goto L1c;
                case 663918372: goto L12;
                default: goto L11;
            }
        L11:
            goto L30
        L12:
            java.lang.String r3 = "--user_should_confirm_time"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 2
            goto L31
        L1c:
            java.lang.String r3 = "--unix_epoch_time"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 1
            goto L31
        L26:
            java.lang.String r3 = "--elapsed_realtime"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L11
            r3 = 0
            goto L31
        L30:
            r3 = -1
        L31:
            switch(r3) {
                case 0: goto L67;
                case 1: goto L5a;
                case 2: goto L4d;
                default: goto L34;
            }
        L34:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Unknown option: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.String r5 = r5.toString()
            r3.<init>(r5)
            throw r3
        L4d:
            java.lang.String r3 = r9.getNextArgRequired()
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            goto L74
        L5a:
            java.lang.String r3 = r9.getNextArgRequired()
            long r5 = java.lang.Long.parseLong(r3)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            goto L74
        L67:
            java.lang.String r3 = r9.getNextArgRequired()
            long r5 = java.lang.Long.parseLong(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
        L74:
            goto L3
        L75:
            if (r0 == 0) goto La2
            if (r1 == 0) goto L9a
            if (r2 == 0) goto L92
            android.app.time.UnixEpochTime r3 = new android.app.time.UnixEpochTime
            long r5 = r0.longValue()
            long r7 = r1.longValue()
            r3.<init>(r5, r7)
            android.app.time.TimeState r5 = new android.app.time.TimeState
            boolean r6 = r2.booleanValue()
            r5.<init>(r3, r6)
            return r5
        L92:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No userShouldConfirmTime specified."
            r3.<init>(r5)
            throw r3
        L9a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No unixEpochTimeMillis specified."
            r3.<init>(r5)
            throw r3
        La2:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No elapsedRealtimeMillis specified."
            r3.<init>(r5)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.TimeState.parseCommandLineArgs(android.os.ShellCommand):android.app.time.TimeState");
    }

    public static void printCommandLineOpts(PrintWriter pw) {
        pw.println("TimeState options:");
        pw.println("  --elapsed_realtime <elapsed realtime millis>");
        pw.println("  --unix_epoch_time <Unix epoch time millis>");
        pw.println("  --user_should_confirm_time {true|false}");
        pw.println();
        pw.println("See " + TimeState.class.getName() + " for more information");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnixEpochTime getUnixEpochTime() {
        return this.mUnixEpochTime;
    }

    public boolean getUserShouldConfirmTime() {
        return this.mUserShouldConfirmTime;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TimeState that = (TimeState) o;
        if (Objects.equals(this.mUnixEpochTime, that.mUnixEpochTime) && this.mUserShouldConfirmTime == that.mUserShouldConfirmTime) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mUnixEpochTime, Boolean.valueOf(this.mUserShouldConfirmTime));
    }

    public String toString() {
        return "TimeState{mUnixEpochTime=" + this.mUnixEpochTime + ", mUserShouldConfirmTime=" + this.mUserShouldConfirmTime + '}';
    }
}
