package com.vivo.base.media.common.util;

/* loaded from: classes5.dex */
public final class Util {
    public static boolean areEqual(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static long msToUs(long j) {
        return j == CommonConstants.TIME_UNSET ? j : j * 1000;
    }

    public static long sum(long... jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    public static long usToMs(long j) {
        return j == CommonConstants.TIME_UNSET ? j : j / 1000;
    }
}
