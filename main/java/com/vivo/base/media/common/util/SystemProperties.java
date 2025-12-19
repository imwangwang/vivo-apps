package com.vivo.base.media.common.util;

import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public final class SystemProperties {
    public static Method vcdo;

    public static String get(String str, String str2) {
        try {
            if (vcdo == null) {
                vcdo = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            }
            return (String) vcdo.invoke(null, str, str2);
        } catch (Exception e) {
            return str2;
        }
    }

    public static boolean getBoolean(String str, boolean z) {
        try {
            return Boolean.parseBoolean(get(str, Boolean.toString(z)));
        } catch (Exception e) {
            return z;
        }
    }

    public static int getInt(String str, int i) {
        try {
            return Integer.parseInt(get(str, Integer.toString(i)));
        } catch (Exception e) {
            return i;
        }
    }

    public static long getLong(String str, long j) {
        try {
            return Long.parseLong(get(str, Long.toString(j)));
        } catch (Exception e) {
            return j;
        }
    }
}
