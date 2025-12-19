package vivo.util;

import android.util.Slog;

/* loaded from: classes5.dex */
public class VSlog {
    private static final String TAG_PREFIX = "_V_";

    private VSlog() {
    }

    private static String vTag(String tag) {
        StringBuilder newTag = new StringBuilder(TAG_PREFIX);
        return newTag.append(tag).toString();
    }

    public static int v(String tag, String msg) {
        return Slog.v(vTag(tag), msg);
    }

    public static int v(String tag, String msg, Throwable tr) {
        return Slog.v(vTag(tag), msg, tr);
    }

    public static int d(String tag, String msg) {
        return Slog.d(vTag(tag), msg);
    }

    public static int d(String tag, String msg, Throwable tr) {
        return Slog.d(vTag(tag), msg, tr);
    }

    public static int i(String tag, String msg) {
        return Slog.i(vTag(tag), msg);
    }

    public static int i(String tag, String msg, Throwable tr) {
        return Slog.i(vTag(tag), msg, tr);
    }

    public static int w(String tag, String msg) {
        return Slog.w(vTag(tag), msg);
    }

    public static int w(String tag, String msg, Throwable tr) {
        return Slog.w(vTag(tag), msg, tr);
    }

    public static int w(String tag, Throwable tr) {
        return Slog.w(vTag(tag), tr);
    }

    public static int e(String tag, String msg) {
        return Slog.e(vTag(tag), msg);
    }

    public static int e(String tag, String msg, Throwable tr) {
        return Slog.e(vTag(tag), msg, tr);
    }

    public static int wtf(String tag, String msg) {
        return Slog.wtf(vTag(tag), msg);
    }

    public static void wtfQuiet(String tag, String msg) {
        Slog.wtfQuiet(vTag(tag), msg);
    }

    public static int wtfStack(String tag, String msg) {
        return Slog.wtfStack(vTag(tag), msg);
    }

    public static int wtf(String tag, Throwable tr) {
        return Slog.wtf(vTag(tag), tr);
    }

    public static int wtf(String tag, String msg, Throwable tr) {
        return Slog.wtf(vTag(tag), msg, tr);
    }

    public static int println(int priority, String tag, String msg) {
        return Slog.println(priority, vTag(tag), msg);
    }
}
