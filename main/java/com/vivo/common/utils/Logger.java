package com.vivo.common.utils;

import android.os.Build;
import android.util.Log;

/* loaded from: classes5.dex */
public final class Logger {
    private static final String BUILD_TYPE_ENG = "eng";
    private static final String BUILD_TYPE_USER = "user";
    private static final String BUILD_TYPE_USERDEBUG = "userdebug";
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    private static final int LOGGER_TARGET_FILE = 1;
    private static final int LOGGER_TARGET_LOGCAT = 2;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static boolean mIsInit = false;
    private static boolean mIsLogOpen = true;

    private static native int nInitLog(String str, int i, int i2);

    private static native int nWriteLog(int i, String str, String str2);

    private Logger() {
    }

    public static synchronized int init(String module, boolean androidLog, int level) {
        int logTarget;
        String buildType = Build.TYPE;
        if (mIsInit) {
            throw new RuntimeException("Logger only Init once");
        }
        logTarget = 1;
        if (!"user".equals(buildType) && androidLog) {
            logTarget = 2;
        }
        if (BUILD_TYPE_USERDEBUG.equals(buildType) || BUILD_TYPE_ENG.equals(buildType)) {
            level = Math.max(3, level);
            if (BUILD_TYPE_ENG.equals(buildType)) {
                level = Math.max(2, level);
            }
        }
        mIsInit = true;
        return nInitLog(module, logTarget, level);
    }

    public static synchronized void setLoggable(boolean enable) {
        mIsLogOpen = enable;
    }

    public static synchronized boolean isLoggable() {
        return mIsLogOpen;
    }

    public static int printLog(int prio, String tag, String msg) {
        if (!mIsInit) {
            throw new RuntimeException("You must run Logger.init before any Log operation");
        }
        if (!mIsLogOpen) {
            return 0;
        }
        return nWriteLog(prio, tag, msg);
    }

    public static void v(String tag, String msg) {
        printLog(2, tag, msg);
    }

    public static void v(String tag, String msg, Throwable tr) {
        printLog(2, tag, msg + "\n" + Log.getStackTraceString(tr));
    }

    public static void d(String tag, String msg) {
        printLog(3, tag, msg);
    }

    public static void d(String tag, String msg, Throwable tr) {
        printLog(3, tag, msg + "\n" + Log.getStackTraceString(tr));
    }

    public static void i(String tag, String msg) {
        printLog(4, tag, msg);
    }

    public static void i(String tag, String msg, Throwable tr) {
        printLog(4, tag, msg + "\n" + Log.getStackTraceString(tr));
    }

    public static void w(String tag, String msg) {
        printLog(5, tag, msg);
    }

    public static void w(String tag, String msg, Throwable tr) {
        printLog(5, tag, msg + "\n" + Log.getStackTraceString(tr));
    }

    public static void e(String tag, String msg) {
        printLog(6, tag, msg);
    }

    public static void e(String tag, String msg, Throwable tr) {
        printLog(6, tag, msg + "\n" + Log.getStackTraceString(tr));
    }
}
