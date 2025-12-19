package com.vivo.common;

import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ToolUtils {
    public static String makeTag(String clz) {
        return "BD_" + clz;
    }

    public static boolean isEmpty(String txt) {
        return txt == null || txt.trim().length() <= 0;
    }

    public static boolean isEmpty(JSONObject obj) {
        return obj == null || obj.length() <= 0;
    }

    public static boolean isEmpty(List<?> lt) {
        return lt == null || lt.size() <= 0;
    }

    public static boolean isEmpty(Set<?> st) {
        return st == null || st.size() <= 0;
    }

    public static boolean isEmpty(Map<?, ?> mp) {
        return mp == null || mp.size() <= 0;
    }

    public static Object getStaticObjectField(Class<?> clazz, String field) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = clazz.getDeclaredField(field);
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    public static int getAppVersionCode(Context context) {
        try {
            int versionCode = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            return versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getAppVersionName(Context context) {
        try {
            String versionName = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }
}
