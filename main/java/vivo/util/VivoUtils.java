package vivo.util;

import android.content.Context;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.util.Locale;

/* loaded from: classes5.dex */
public class VivoUtils {
    private static final String TAG = "VivoUtils";
    private boolean isDebug = false;

    public static boolean isRtl() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static int getRefreshRate(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService("window");
        Display display = wm.getDefaultDisplay();
        float rate = display.getRefreshRate();
        if (rate >= 20.0f && rate < 59.0f) {
            return 30;
        }
        if (rate >= 59.0f && rate < 65.0f) {
            return 60;
        }
        if (rate >= 65.0f && rate < 90.0f) {
            return 72;
        }
        if (rate >= 90.0f && rate < 120.0f) {
            return 90;
        }
        if (rate >= 120.0f && rate < 140.0f) {
            return 120;
        }
        if (rate >= 140.0f && rate < 150.0f) {
            return 144;
        }
        return (int) rate;
    }
}
