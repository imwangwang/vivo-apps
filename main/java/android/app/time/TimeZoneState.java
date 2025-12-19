package android.app.time;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.PrintWriter;
import java.util.Objects;

@SystemApi
/* loaded from: classes.dex */
public final class TimeZoneState implements Parcelable {
    public static final Parcelable.Creator<TimeZoneState> CREATOR = new Parcelable.Creator<TimeZoneState>() { // from class: android.app.time.TimeZoneState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeZoneState createFromParcel(Parcel in) {
            return TimeZoneState.createFromParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeZoneState[] newArray(int size) {
            return new TimeZoneState[size];
        }
    };
    private final String mId;
    private final boolean mUserShouldConfirmId;

    public TimeZoneState(String id, boolean userShouldConfirmId) {
        this.mId = (String) Objects.requireNonNull(id);
        this.mUserShouldConfirmId = userShouldConfirmId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TimeZoneState createFromParcel(Parcel in) {
        String zoneId = in.readString8();
        boolean userShouldConfirmId = in.readBoolean();
        return new TimeZoneState(zoneId, userShouldConfirmId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString8(this.mId);
        dest.writeBoolean(this.mUserShouldConfirmId);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.time.TimeZoneState parseCommandLineArgs(android.os.ShellCommand r6) {
        /*
            r0 = 0
            r1 = 0
        L2:
            java.lang.String r2 = r6.getNextArg()
            r3 = r2
            if (r2 == 0) goto L55
            int r2 = r3.hashCode()
            switch(r2) {
                case -1988134094: goto L1b;
                case 1274807534: goto L11;
                default: goto L10;
            }
        L10:
            goto L25
        L11:
            java.lang.String r2 = "--zone_id"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 0
            goto L26
        L1b:
            java.lang.String r2 = "--user_should_confirm_id"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L26
        L25:
            r2 = -1
        L26:
            switch(r2) {
                case 0: goto L4f;
                case 1: goto L42;
                default: goto L29;
            }
        L29:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown option: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r4 = r4.toString()
            r2.<init>(r4)
            throw r2
        L42:
            java.lang.String r2 = r6.getNextArgRequired()
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            goto L54
        L4f:
            java.lang.String r0 = r6.getNextArgRequired()
        L54:
            goto L2
        L55:
            if (r0 == 0) goto L6b
            if (r1 == 0) goto L63
            android.app.time.TimeZoneState r2 = new android.app.time.TimeZoneState
            boolean r4 = r1.booleanValue()
            r2.<init>(r0, r4)
            return r2
        L63:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No userShouldConfirmId specified."
            r2.<init>(r4)
            throw r2
        L6b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No zoneId specified."
            r2.<init>(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.TimeZoneState.parseCommandLineArgs(android.os.ShellCommand):android.app.time.TimeZoneState");
    }

    public static void printCommandLineOpts(PrintWriter pw) {
        pw.println("TimeZoneState options:");
        pw.println("  --zone_id {<Olson ID>}");
        pw.println("  --user_should_confirm_id {true|false}");
        pw.println();
        pw.println("See " + TimeZoneState.class.getName() + " for more information");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.mId;
    }

    public boolean getUserShouldConfirmId() {
        return this.mUserShouldConfirmId;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TimeZoneState that = (TimeZoneState) o;
        if (Objects.equals(this.mId, that.mId) && this.mUserShouldConfirmId == that.mUserShouldConfirmId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mId, Boolean.valueOf(this.mUserShouldConfirmId));
    }

    public String toString() {
        return "TimeZoneState{mZoneId=" + this.mId + ", mUserShouldConfirmId=" + this.mUserShouldConfirmId + '}';
    }
}
