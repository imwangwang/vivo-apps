package vivo.app.springkit.utils;

import android.media.MediaMetrics;
import android.os.Build;
import android.util.Log;

/* loaded from: classes5.dex */
public class LogKit {
    public static final boolean IS_ENG;
    public static final String KEY_VIVO_LOG_CTRL = "persist.sys.log.ctrl";
    private static final String TAG = "SpringKit-";
    private static boolean sIsLogCtrlOpen;
    private static boolean sLogEnable;
    public static final String KEY_SPRING_KIT_DEBUG = "persist.debug.springkit";
    public static final boolean SPRING_KIT_DEBUG = VivoUtils.getPropertyString(KEY_SPRING_KIT_DEBUG, "false").equals("true");

    static {
        boolean z = true;
        IS_ENG = Build.TYPE.equals("eng") || Build.TYPE.equals("branddebug");
        sIsLogCtrlOpen = false;
        sLogEnable = false;
        try {
            sIsLogCtrlOpen = VivoUtils.getPropertyString("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
            if (!IS_ENG && (!sIsLogCtrlOpen || !SPRING_KIT_DEBUG)) {
                z = false;
            }
            sLogEnable = z;
        } catch (Exception e) {
            e("", e.getMessage());
        }
    }

    public static void d(String tag, String msg) {
        if (sLogEnable) {
            Log.v(TAG + tag, msg);
        }
    }

    public static void v(String tag, String msg) {
        if (sLogEnable) {
            Log.v(TAG + tag, msg);
        }
    }

    public static void i(String tag, String msg) {
        if (sLogEnable) {
            Log.i(TAG + tag, msg);
        }
    }

    public static void w(String tag, String msg) {
        if (sLogEnable) {
            Log.w(TAG + tag, msg);
        }
    }

    public static void e(String tag, String msg) {
        if (sLogEnable) {
            Log.e(TAG + tag, msg);
        }
    }
}
