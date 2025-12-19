package com.vivo.common.utils;

import android.util.Log;

/* loaded from: classes5.dex */
public class VLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int LOG_ID_CRASH = 4;
    public static final int LOG_ID_EVENTS = 2;
    public static final int LOG_ID_MAIN = 0;
    public static final int LOG_ID_RADIO = 1;
    public static final int LOG_ID_SYSTEM = 3;
    private static final String TAG_PREFIX = "_V_";
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    private VLog() {
    }

    private static String vTag(String tag) {
        StringBuilder newTag = new StringBuilder(TAG_PREFIX);
        return newTag.append(tag).toString();
    }

    public static int v(String tag, String msg) {
        return Log.v(vTag(tag), msg);
    }

    public static int v(String tag, String msg, Throwable tr) {
        return Log.v(vTag(tag), msg, tr);
    }

    public static int d(String tag, String msg) {
        return Log.d(vTag(tag), msg);
    }

    public static int d(String tag, String msg, Throwable tr) {
        return Log.d(vTag(tag), msg, tr);
    }

    public static int i(String tag, String msg) {
        return Log.i(vTag(tag), msg);
    }

    public static int i(String tag, String msg, Throwable tr) {
        return Log.i(vTag(tag), msg, tr);
    }

    public static int w(String tag, String msg) {
        return Log.w(vTag(tag), msg);
    }

    public static int w(String tag, String msg, Throwable tr) {
        return Log.w(vTag(tag), msg, tr);
    }

    public static int w(String tag, Throwable tr) {
        return Log.w(vTag(tag), tr);
    }

    public static int e(String tag, String msg) {
        return Log.e(vTag(tag), msg);
    }

    public static int e(String tag, String msg, Throwable tr) {
        return Log.e(vTag(tag), msg, tr);
    }

    public static int wtf(String tag, String msg) {
        return Log.wtf(vTag(tag), msg);
    }

    public static int wtf(String tag, String msg, Throwable tr) {
        return Log.wtf(vTag(tag), msg, tr);
    }

    public static int wtf(String tag, Throwable tr) {
        return Log.wtf(vTag(tag), tr);
    }

    public static boolean isLoggable(String tag, int level) {
        return Log.isLoggable(tag, level);
    }

    public static String getStackTraceString(Throwable tr) {
        return Log.getStackTraceString(tr);
    }

    public static int println(int priority, String tag, String msg) {
        return Log.println(priority, vTag(tag), msg);
    }
}
