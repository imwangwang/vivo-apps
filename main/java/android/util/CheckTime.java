package android.util;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public class CheckTime {
    private static final long ACTION_TIMEOUT = 200;
    private static final String TAG = "CheckTime";

    public static long getTime() {
        return SystemClock.elapsedRealtime();
    }

    public static boolean checkTime(long start, String action) {
        return checkTime(start, action, 200L);
    }

    public static boolean checkTime(long start, String action, long timeout) {
        return checkTime(start, action, timeout, true);
    }

    public static boolean checkTime(long start, String action, long timeout, boolean app) {
        long now = getTime();
        long cost = now - start;
        boolean failed = cost > timeout;
        if (failed) {
            if (app) {
                Log.w(TAG, "App running slow: Executing " + action + " took " + cost + "ms");
            } else {
                Slog.w(TAG, "System running slow: Executing " + action + " took " + cost + "ms");
            }
        }
        return failed;
    }

    public static class System {
        public System() {
            throw new RuntimeException("You should never call new CheckTime.System().");
        }

        public static boolean checkTime(long start, String action) {
            return CheckTime.checkTime(start, action, 200L, false);
        }

        public static boolean checkTime(long start, String action, long timeout) {
            return CheckTime.checkTime(start, action, timeout, false);
        }
    }
}
