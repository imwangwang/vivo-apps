package vivo.util;

import android.telephony.Rlog;

/* loaded from: classes5.dex */
public final class VRlog {
    private static final String TAG_PREFIX = "_V_";

    private VRlog() {
    }

    private static String vTag(String tag) {
        StringBuilder newTag = new StringBuilder(TAG_PREFIX);
        return newTag.append(tag).toString();
    }

    public static int v(String tag, String msg) {
        return Rlog.v(vTag(tag), msg);
    }

    public static int v(String tag, String msg, Throwable tr) {
        return Rlog.v(vTag(tag), msg, tr);
    }

    public static int d(String tag, String msg) {
        return Rlog.d(vTag(tag), msg);
    }

    public static int d(String tag, String msg, Throwable tr) {
        return Rlog.d(vTag(tag), msg, tr);
    }

    public static int i(String tag, String msg) {
        return Rlog.i(vTag(tag), msg);
    }

    public static int i(String tag, String msg, Throwable tr) {
        return Rlog.i(vTag(tag), msg, tr);
    }

    public static int w(String tag, String msg) {
        return Rlog.w(vTag(tag), msg);
    }

    public static int w(String tag, String msg, Throwable tr) {
        return Rlog.w(vTag(tag), msg, tr);
    }

    public static int w(String tag, Throwable tr) {
        return Rlog.w(vTag(tag), tr);
    }

    public static int e(String tag, String msg) {
        return Rlog.e(vTag(tag), msg);
    }

    public static int e(String tag, String msg, Throwable tr) {
        return Rlog.e(vTag(tag), msg, tr);
    }

    public static int println(int priority, String tag, String msg) {
        return Rlog.println(priority, vTag(tag), msg);
    }

    public static boolean isLoggable(String tag, int level) {
        return Rlog.isLoggable(tag, level);
    }

    public static String pii(String tag, Object pii) {
        return Rlog.pii(tag, pii);
    }

    public static String pii(boolean enablePiiLogging, Object pii) {
        return Rlog.pii(enablePiiLogging, pii);
    }
}
