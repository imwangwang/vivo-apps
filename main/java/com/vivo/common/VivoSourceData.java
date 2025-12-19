package com.vivo.common;

import android.app.slice.Slice;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public class VivoSourceData {
    private static final String TAG = ToolUtils.makeTag("SourceData");

    public static boolean isSystemApp(Context context, String pkgName) {
        PackageManager pm = context.getPackageManager();
        for (PackageInfo pkgInfo : pm.getInstalledPackages(0)) {
            if ((pkgInfo.applicationInfo.flags & 1) != 0 && pkgInfo.packageName != null && pkgInfo.packageName.equals(pkgName)) {
                return true;
            }
        }
        return false;
    }

    public static String getSource(Context context, String pkgName) {
        if (ToolUtils.isEmpty(pkgName)) {
            return null;
        }
        String[] projection = {"packageName", Slice.SUBTYPE_SOURCE};
        String[] selectionArgs = {pkgName};
        Uri uri = Uri.parse("content://com.vivo.abe.configlist.provider/sourceinfo");
        Cursor cursor = null;
        try {
            try {
                ContentResolver cr = context.getContentResolver();
                cursor = cr.query(uri, projection, "packageName=?", selectionArgs, null);
            } catch (Exception e) {
                Log.w(TAG, e);
                if (cursor != null) {
                }
            }
            if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
                return cursor.getString(1);
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public static Map<String, String> getSource(Context context, Set<String> pkgNames) {
        if (ToolUtils.isEmpty(pkgNames)) {
            return null;
        }
        Map<String, String> result = new HashMap<>();
        String[] projection = {"packageName", Slice.SUBTYPE_SOURCE};
        Uri uri = Uri.parse("content://com.vivo.abe.configlist.provider/sourceinfo");
        ContentResolver cr = context.getContentResolver();
        Cursor cursor = null;
        for (String pkgName : pkgNames) {
            String[] selectionArgs = {pkgName};
            try {
                try {
                    cursor = cr.query(uri, projection, "packageName=?", selectionArgs, null);
                    if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
                        result.put(pkgName, cursor.getString(1));
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                    if (cursor != null) {
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return result;
    }
}
