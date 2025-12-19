package android.app;

import android.util.Slog;

/* loaded from: classes.dex */
public class AlarmManagerWrapper {
    public static final int EARLY_START_TIME_MS = 120000;
    public static final int POWER_OFF_ALARM = 5;
    public static final int POWER_ON_WAKEUP = 4;
    static final String TAG = "AlarmManagerWrapper";

    public static void cancelAlarm(AlarmManager am, PendingIntent operation) {
        am.cancel(operation);
    }

    public static void setPowerOffWakeup(AlarmManager am, long triggerAtMillis, PendingIntent operation) throws Throwable {
        Slog.d(TAG, "setPowerOffWakeup : triggerAtMillis = " + triggerAtMillis + " ,operation = " + operation);
        am.setExact(0, triggerAtMillis, operation);
    }

    public static void setPowerOnWakeup(AlarmManager am, long triggerAtMillis, PendingIntent operation) throws Throwable {
        Slog.d(TAG, "setPowerOnWakeup : triggerAtMillis = " + triggerAtMillis + " ,operation = " + operation);
        am.setExact(4, triggerAtMillis, operation);
    }

    public static void setPowerOffAlarm(AlarmManager am, long triggerAtMillis, PendingIntent operation) throws Throwable {
        Slog.d(TAG, "setPowerOffAlarm : triggerAtMillis = " + triggerAtMillis + " ,operation = " + operation);
        am.setExact(5, triggerAtMillis, operation);
    }
}
