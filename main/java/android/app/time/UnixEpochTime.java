package android.app.time;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.PrintWriter;
import java.util.Objects;

@SystemApi
/* loaded from: classes.dex */
public final class UnixEpochTime implements Parcelable {
    public static final Parcelable.Creator<UnixEpochTime> CREATOR = new Parcelable.Creator<UnixEpochTime>() { // from class: android.app.time.UnixEpochTime.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnixEpochTime createFromParcel(Parcel source) {
            long elapsedRealtimeMillis = source.readLong();
            long unixEpochTimeMillis = source.readLong();
            return new UnixEpochTime(elapsedRealtimeMillis, unixEpochTimeMillis);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnixEpochTime[] newArray(int size) {
            return new UnixEpochTime[size];
        }
    };
    private final long mElapsedRealtimeMillis;
    private final long mUnixEpochTimeMillis;

    public UnixEpochTime(long elapsedRealtimeMillis, long unixEpochTimeMillis) {
        this.mElapsedRealtimeMillis = elapsedRealtimeMillis;
        this.mUnixEpochTimeMillis = unixEpochTimeMillis;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.time.UnixEpochTime parseCommandLineArgs(android.os.ShellCommand r8) {
        /*
            r0 = 0
            r1 = 0
        L2:
            java.lang.String r2 = r8.getNextArg()
            r3 = r2
            if (r2 == 0) goto L5d
            int r2 = r3.hashCode()
            switch(r2) {
                case 48316014: goto L1b;
                case 410278458: goto L11;
                default: goto L10;
            }
        L10:
            goto L25
        L11:
            java.lang.String r2 = "--unix_epoch_time"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L26
        L1b:
            java.lang.String r2 = "--elapsed_realtime"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 0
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
            java.lang.String r2 = r8.getNextArgRequired()
            long r4 = java.lang.Long.parseLong(r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            goto L5c
        L4f:
            java.lang.String r2 = r8.getNextArgRequired()
            long r4 = java.lang.Long.parseLong(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
        L5c:
            goto L2
        L5d:
            if (r0 == 0) goto L77
            if (r1 == 0) goto L6f
            android.app.time.UnixEpochTime r2 = new android.app.time.UnixEpochTime
            long r4 = r0.longValue()
            long r6 = r1.longValue()
            r2.<init>(r4, r6)
            return r2
        L6f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No unixEpochTimeMillis specified."
            r2.<init>(r4)
            throw r2
        L77:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No elapsedRealtimeMillis specified."
            r2.<init>(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.UnixEpochTime.parseCommandLineArgs(android.os.ShellCommand):android.app.time.UnixEpochTime");
    }

    public static void printCommandLineOpts(PrintWriter pw) {
        pw.println("UnixEpochTime options:\n");
        pw.println("  --elapsed_realtime <elapsed realtime millis>");
        pw.println("  --unix_epoch_time <Unix epoch time millis>");
        pw.println();
        pw.println("See " + UnixEpochTime.class.getName() + " for more information");
    }

    public long getElapsedRealtimeMillis() {
        return this.mElapsedRealtimeMillis;
    }

    public long getUnixEpochTimeMillis() {
        return this.mUnixEpochTimeMillis;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UnixEpochTime that = (UnixEpochTime) o;
        if (this.mElapsedRealtimeMillis == that.mElapsedRealtimeMillis && this.mUnixEpochTimeMillis == that.mUnixEpochTimeMillis) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mElapsedRealtimeMillis), Long.valueOf(this.mUnixEpochTimeMillis));
    }

    public String toString() {
        return "UnixEpochTime{mElapsedRealtimeMillis=" + this.mElapsedRealtimeMillis + ", mUnixEpochTimeMillis=" + this.mUnixEpochTimeMillis + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mElapsedRealtimeMillis);
        dest.writeLong(this.mUnixEpochTimeMillis);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnixEpochTime at(long elapsedRealtimeTimeMillis) {
        long adjustedUnixEpochTimeMillis = (elapsedRealtimeTimeMillis - this.mElapsedRealtimeMillis) + this.mUnixEpochTimeMillis;
        return new UnixEpochTime(elapsedRealtimeTimeMillis, adjustedUnixEpochTimeMillis);
    }

    public static long elapsedRealtimeDifference(UnixEpochTime one, UnixEpochTime two) {
        return one.mElapsedRealtimeMillis - two.mElapsedRealtimeMillis;
    }
}
