package android.app.timedetector;

import android.app.time.UnixEpochTime;
import android.os.Parcel;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TimeSuggestionHelper {
    private ArrayList<String> mDebugInfo;
    private final Class<?> mHelpedClass;
    private final UnixEpochTime mUnixEpochTime;

    public TimeSuggestionHelper(Class<?> helpedClass, UnixEpochTime unixEpochTime) {
        this.mHelpedClass = (Class) Objects.requireNonNull(helpedClass);
        this.mUnixEpochTime = (UnixEpochTime) Objects.requireNonNull(unixEpochTime);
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

    public void addDebugInfo(String... debugInfos) {
        addDebugInfo(Arrays.asList(debugInfos));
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
        TimeSuggestionHelper that = (TimeSuggestionHelper) o;
        return handleEquals(that);
    }

    public boolean handleEquals(TimeSuggestionHelper o) {
        return Objects.equals(this.mHelpedClass, o.mHelpedClass) && Objects.equals(this.mUnixEpochTime, o.mUnixEpochTime);
    }

    public int hashCode() {
        return Objects.hash(this.mUnixEpochTime);
    }

    public String handleToString() {
        return this.mHelpedClass.getSimpleName() + "{mUnixEpochTime=" + this.mUnixEpochTime + ", mDebugInfo=" + this.mDebugInfo + '}';
    }

    public static TimeSuggestionHelper handleCreateFromParcel(Class<?> helpedClass, Parcel in) {
        UnixEpochTime unixEpochTime = (UnixEpochTime) in.readParcelable(null, UnixEpochTime.class);
        TimeSuggestionHelper suggestionHelper = new TimeSuggestionHelper(helpedClass, unixEpochTime);
        suggestionHelper.mDebugInfo = in.readArrayList(null, String.class);
        return suggestionHelper;
    }

    public void handleWriteToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mUnixEpochTime, 0);
        dest.writeList(this.mDebugInfo);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.timedetector.TimeSuggestionHelper handleParseCommandLineArg(java.lang.Class<?> r8, android.os.ShellCommand r9) throws java.lang.IllegalArgumentException {
        /*
            r0 = 0
            r1 = 0
        L2:
            java.lang.String r2 = r9.getNextArg()
            r3 = r2
            if (r2 == 0) goto L67
            int r2 = r3.hashCode()
            switch(r2) {
                case 16142561: goto L25;
                case 48316014: goto L1b;
                case 410278458: goto L11;
                default: goto L10;
            }
        L10:
            goto L2f
        L11:
            java.lang.String r2 = "--unix_epoch_time"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 2
            goto L30
        L1b:
            java.lang.String r2 = "--elapsed_realtime"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L30
        L25:
            java.lang.String r2 = "--reference_time"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L10
            r2 = 0
            goto L30
        L2f:
            r2 = -1
        L30:
            switch(r2) {
                case 0: goto L59;
                case 1: goto L59;
                case 2: goto L4c;
                default: goto L33;
            }
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown option: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r4 = r4.toString()
            r2.<init>(r4)
            throw r2
        L4c:
            java.lang.String r2 = r9.getNextArgRequired()
            long r4 = java.lang.Long.parseLong(r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            goto L66
        L59:
            java.lang.String r2 = r9.getNextArgRequired()
            long r4 = java.lang.Long.parseLong(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
        L66:
            goto L2
        L67:
            if (r0 == 0) goto L8b
            if (r1 == 0) goto L83
            android.app.time.UnixEpochTime r2 = new android.app.time.UnixEpochTime
            long r4 = r0.longValue()
            long r6 = r1.longValue()
            r2.<init>(r4, r6)
            android.app.timedetector.TimeSuggestionHelper r4 = new android.app.timedetector.TimeSuggestionHelper
            r4.<init>(r8, r2)
            java.lang.String r5 = "Command line injection"
            r4.addDebugInfo(r5)
            return r4
        L83:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No unixEpochTimeMillis specified."
            r2.<init>(r4)
            throw r2
        L8b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No referenceTimeMillis specified."
            r2.<init>(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.timedetector.TimeSuggestionHelper.handleParseCommandLineArg(java.lang.Class, android.os.ShellCommand):android.app.timedetector.TimeSuggestionHelper");
    }

    public static void handlePrintCommandLineOpts(PrintWriter pw, String typeName, Class<?> clazz) {
        pw.printf("%s suggestion options:\n", typeName);
        pw.println("  --elapsed_realtime <elapsed realtime millis> - the elapsed realtime millis when unix epoch time was read");
        pw.println("  --unix_epoch_time <Unix epoch time millis>");
        pw.println();
        pw.println("See " + clazz.getName() + " for more information");
    }
}
