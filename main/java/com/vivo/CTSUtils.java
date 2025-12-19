package com.vivo;

import android.text.TextUtils;

/* loaded from: classes5.dex */
public class CTSUtils {
    private static final String CTS_FILTER_TAG = "_C_";

    public static String wrapLogTag(String tag) {
        return TextUtils.isEmpty(tag) ? CTS_FILTER_TAG : CTS_FILTER_TAG + tag;
    }
}
