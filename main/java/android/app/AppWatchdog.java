package android.app;

import android.os.SystemProperties;

/* loaded from: classes.dex */
public class AppWatchdog extends Thread {
    private static final String PROP_APPWATCHDOG_ENABLED = "debug.appwatchdog.enabled";
    public static final boolean IS_ENABLED = SystemProperties.getBoolean(PROP_APPWATCHDOG_ENABLED, false);

    public AppWatchdog(ActivityThread context) {
        super("appwatchdog");
    }

    void startWorking(boolean on) {
    }
}
