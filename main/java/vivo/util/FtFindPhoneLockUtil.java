package vivo.util;

import android.content.Context;
import android.provider.Settings;

/* loaded from: classes5.dex */
public class FtFindPhoneLockUtil {
    private static final String TAG = "FtFindPhoneLockUtil";

    public static boolean isFindPhoneLocked(Context context) {
        try {
            int value = Settings.System.getInt(context.getContentResolver(), "FindPhoneLocked", 0);
            if (value != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void setFindPhoneUnlocked(Context context) {
        Settings.System.putInt(context.getContentResolver(), "FindPhoneLocked", 0);
    }
}
