package com.vivo.base.media.common.util;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaMetrics;
import android.os.Build;
import android.util.Log;

/* loaded from: classes5.dex */
public class Logger {
    public static final boolean IS_ENG;
    public static final String KEY_MEDIA_KIT_TRACE_ENABLE = "debug.media.kit.trance.enable";
    public static final String KEY_MEDIA_KIT_VERBOSE_LOG_ENABLE = "debug.media.kit.logv.enable";
    public static final String KEY_VIVO_LOG_CTRL = "persist.sys.log.ctrl";
    public static final boolean TRACE_ENABLED;
    public static boolean vcdo;
    public static final boolean vcif;

    static {
        boolean zEquals = Build.TYPE.equals("eng");
        IS_ENG = zEquals;
        TRACE_ENABLED = SystemProperties.getBoolean(KEY_MEDIA_KIT_TRACE_ENABLE, false);
        vcdo = zEquals || MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
        vcif = zEquals || SystemProperties.getBoolean(KEY_MEDIA_KIT_VERBOSE_LOG_ENABLE, false);
    }

    public static final String __FILE_LINE__() {
        if (!vcdo) {
            return "";
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length <= 4) {
            return "";
        }
        String className = stackTrace[4].getClassName();
        return className.substring(className.lastIndexOf(MediaMetrics.SEPARATOR) + 1) + MediaMetrics.SEPARATOR + stackTrace[4].getMethodName() + NavigationBarInflaterView.KEY_CODE_START + stackTrace[4].getLineNumber() + ") :";
    }

    public static void d(String str, String str2) {
        if (vcdo) {
            Log.d(vcdo(str), str2);
        }
    }

    public static void e(String str, String str2) {
        Log.e(vcdo(str), str2);
    }

    public static void enableDebug(boolean z) {
        vcdo = z;
    }

    public static String getCallStackTrace(String str) {
        return getCallStackTrace(str, 0);
    }

    public static boolean getIsDebug() {
        return vcdo;
    }

    public static boolean getIsVerbose() {
        return vcif;
    }

    public static void i(String str, String str2) {
        Log.i(vcdo(str), str2);
    }

    public static void v(String str, String str2) {
        if (vcif) {
            Log.v(vcdo(str), str2);
        }
    }

    public static String vcdo(String str) {
        return "_V_" + str;
    }

    public static void w(String str, String str2) {
        Log.w(vcdo(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e(vcdo(str), str2, th);
    }

    public static String getCallStackTrace(String str, int i) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        int length = i > 0 ? i + 4 : stackTrace.length;
        for (int i2 = 4; i2 < length; i2++) {
            String className = stackTrace[i2].getClassName();
            String strSubstring = className.substring(className.lastIndexOf(MediaMetrics.SEPARATOR) + 1);
            stackTrace[i2].getMethodName();
            sb.append(strSubstring + NavigationBarInflaterView.KEY_CODE_START + stackTrace[i2].getLineNumber() + ") <<< ");
        }
        return sb.toString();
    }

    public static void i(String str, String str2, Throwable th) {
        Log.i(vcdo(str), str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        Log.w(vcdo(str), str2, th);
    }
}
