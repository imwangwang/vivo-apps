package android.os.unisocpower;

import android.os.Build;
import android.os.SystemProperties;
import android.security.keystore.KeyProperties;

/* loaded from: classes3.dex */
public class Util {
    static final String TAG = "PowerController";
    private static String[] STATE_NAMES = {KeyProperties.DIGEST_NONE, "MOVE_TO_FOREGROUND", "MOVE_TO_BACKGROUND", "END_OF_DAY", "CONTINUE_PREVIOUS_DAY", "CONFIGURATION_CHANGE", "SYSTEM_INTERACTION", "USER_INTERACTION", "SHORTCUT_INVOCATION", "CHOOSER_ACTION", "NOTIFICATION_SEEN", "STANDBY_BUCKET_CHANGED", "NOTIFICATION_INTERRUPTION", "SLICE_PINNED_PRIV", "SLICE_PINNED", "SCREEN_INTERACTIVE", "SCREEN_NON_INTERACTIVE", "KEYGUARD_SHOWN", "KEYGUARD_HIDDEN", "FOREGROUND_SERVICE_START", "FOREGROUND_SERVICE_STOP", "CONTINUING_FOREGROUND_SERVICE", "ROLLOVER_FOREGROUND_SERVICE", "ACTIVITY_STOPPED", "ACTIVITY_DESTROYED", "FLUSH_TO_DISK", "DEVICE_SHUTDOWN ", "DEVICE_STARTUP", "USER_UNLOCKED", "USER_STOPPED", "LOCUS_ID_SET", "APP_COMPONENT_USED"};
    private static String[] PROC_STATE_NAMES = {"PROCESS_STATE_PERSISTENT", "PROCESS_STATE_PERSISTENT_UI", "PROCESS_STATE_TOP", "PROCESS_STATE_BOUND_TOP", "PROCESS_STATE_FOREGROUND_SERVICE", "PROCESS_STATE_BOUND_FOREGROUND_SERVICE", "PROCESS_STATE_IMPORTANT_FOREGROUND", "PROCESS_STATE_IMPORTANT_BACKGROUND", "PROCESS_STATE_TRANSIENT_BACKGROUND", "PROCESS_STATE_BACKUP", "PROCESS_STATE_SERVICE", "PROCESS_STATE_RECEIVER", "PROCESS_STATE_TOP_SLEEPING", "PROCESS_STATE_HEAVY_WEIGHT", "PROCESS_STATE_HOME", "PROCESS_STATE_LAST_ACTIVITY", "PROCESS_STATE_CACHED_ACTIVITY", "PROCESS_STATE_CACHED_ACTIVITY_CLIENT", "PROCESS_STATE_CACHED_RECENT", "PROCESS_STATE_CACHED_EMPTY", "PROCESS_STATE_NONEXISTENT", "PROCESS_STATE_VENDOR_START", "PROCESS_STATE_VENDOR_FINISH"};
    private static final String[] mWhiteAppList = {"android.app.cts", "com.android.cts", "android.icu.dev.test.util", "android.largeapk.app", "android.abioverride.app", "com.google.android.ar.svc", "com.android.tradefed.utils.wifi", "com.drawelements.deqp", "android.theme.app", "android.libcore.runner", "android.taskswitching.appa", "android.cpptools.app", "android.externalservice.service", "android.os.app", "android.assist.service", "android.assist.testapp", "android.leanbackjank.app", "android.voiceinteraction.service", "android.voiceinteraction.testapp", "android.backup.app", "android.trustedvoice.app", "com.android.gputest", "android.test.app", "android.voicesettings.service", "android.app.usage.app", "android.admin.app", "android.app.stubs", "android.server.app", "android.displaysize.app", "com.replica.replicaisland", "android.taskswitching.appb", "android.cpptools.app", "android.harmfulappwarning.testapp", "android.harmfulappwarning.sampleapp", "android.alarmclock.service", "com.google.android.documentsui.tests", "android.dynamicmime.preferred", "com.google.android.assist.voiceinteraction", "android.dynamicmime.testapp", "com.android.app1", "com.android.app2", "com.android.app3"};
    private static final String[] mGmsCoreAppList = {"com.google.android.gms", "com.android.vending"};
    private static final boolean DEBUG_LOG_ENABLED = getDebugLogEnabled();

    public static String AppState2Str(int state) {
        if (state >= 0 && state < STATE_NAMES.length) {
            return STATE_NAMES[state];
        }
        return "Unknown state: " + state;
    }

    public static String ProcState2Str(int state) {
        if (state >= 0 && state < PROC_STATE_NAMES.length) {
            return PROC_STATE_NAMES[state];
        }
        return "Unknown state: " + state;
    }

    public static boolean isWhitelist(String pkgName) {
        if (pkgName == null) {
            return false;
        }
        for (String s : mWhiteAppList) {
            if (pkgName.contains(s)) {
                return true;
            }
        }
        if ((pkgName.startsWith("android.") && pkgName.contains(".cts.")) || ((pkgName.startsWith("android.") && pkgName.endsWith(".cts")) || ((pkgName.startsWith("com.android.") && pkgName.contains(".cts.")) || (pkgName.startsWith("com.android.") && pkgName.endsWith(".cts"))))) {
            return true;
        }
        return (pkgName.startsWith("com.google.") && pkgName.contains(".gts.")) || (pkgName.startsWith("com.google.") && pkgName.endsWith(".gts")) || ((pkgName.startsWith("com.android.") && pkgName.contains(".gts.")) || ((pkgName.startsWith("com.android.") && pkgName.endsWith(".gts")) || pkgName.startsWith("com.android.compatibility.") || pkgName.startsWith("android.server.am.") || pkgName.startsWith("android.server.wm.")));
    }

    public static boolean isGmsCoreApp(String pkgName) {
        if (pkgName == null) {
            return false;
        }
        for (String s : mGmsCoreAppList) {
            if (pkgName.contains(s)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDebug() {
        return Build.TYPE.equals("eng") || Build.TYPE.equals("userdebug");
    }

    private static boolean getDebugLogEnabled() {
        String mValue = SystemProperties.get("persist.sys.power.fw.debug");
        StringBuilder mStringBuilder = new StringBuilder(mValue);
        String mStringBuilderNew = mStringBuilder.toString();
        if (mStringBuilderNew.contains("controller")) {
            return true;
        }
        return false;
    }

    public static boolean getDebugLog() {
        return DEBUG_LOG_ENABLED;
    }
}
