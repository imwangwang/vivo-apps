package com.android.internal.accessibility;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.FtBuild;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import org.json.JSONException;
import org.json.JSONObject;
import vivo.util.VSlog;

/* loaded from: classes3.dex */
public class VivoDialogUtils {
    private static final boolean IS_VOS = "vos".equals(FtBuild.getOsName());
    private static final String TAG = "VivoDialogUtils";

    public static void setDialogButtonsColor(AlertDialog ad, Context context) {
        if (IS_VOS) {
            TypedArray ta = null;
            try {
                try {
                    int[] attrs = {16843829};
                    ta = obtainDayNightAttributes(context, attrs);
                    if (ta != null) {
                        int color = getColor(ta, 0, 1);
                        if (checkMaterialYouOverlayEnable(context)) {
                            color = context.getColor(17170495);
                        }
                        Button buttonPositive = ad.getButton(-1);
                        if (buttonPositive != null) {
                            buttonPositive.setTextColor(color);
                        }
                        Button buttonNegative = ad.getButton(-2);
                        if (buttonNegative != null) {
                            buttonNegative.setTextColor(color);
                        }
                        Button buttonNeutral = ad.getButton(-3);
                        if (buttonNeutral != null) {
                            buttonNeutral.setTextColor(color);
                        }
                    }
                    if (ta == null) {
                        return;
                    }
                } catch (Exception e) {
                    VSlog.d(TAG, "error in setDialogButtonsColor" + e);
                    if (ta == null) {
                        return;
                    }
                }
                ta.recycle();
            } catch (Throwable th) {
                if (ta != null) {
                    ta.recycle();
                }
                throw th;
            }
        }
    }

    private static TypedArray obtainDayNightAttributes(Context ctx, int[] attrs) {
        if (ctx.getTheme() == null) {
            return null;
        }
        Resources.Theme theme = new ContextThemeWrapper(ctx, 16974563).getTheme();
        return theme.obtainStyledAttributes(attrs);
    }

    private static int getColor(TypedArray ta, int index, int defValue) {
        return ta == null ? defValue : ta.getColor(index, defValue);
    }

    private static boolean checkMaterialYouOverlayEnable(Context context) {
        try {
            String overlayPackageJson = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.THEME_CUSTOMIZATION_OVERLAY_PACKAGES);
            JSONObject jsonObject = overlayPackageJson == null ? new JSONObject() : new JSONObject(overlayPackageJson);
            if (ModemStatusTracker.MODEM_RESET_ENABLE.equals(jsonObject.optString("material_you_overlay_enable"))) {
                return true;
            }
            return false;
        } catch (JSONException e) {
            VSlog.e(TAG, "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e);
            return false;
        }
    }
}
