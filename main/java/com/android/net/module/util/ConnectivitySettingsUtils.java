package com.android.net.module.util;

import android.content.ContentResolver;
import android.content.Context;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;

/* loaded from: classes5.dex */
public class ConnectivitySettingsUtils {
    public static final String PRIVATE_DNS_DEFAULT_MODE = "private_dns_default_mode";
    public static final String PRIVATE_DNS_MODE = "private_dns_mode";
    public static final int PRIVATE_DNS_MODE_OFF = 1;
    public static final String PRIVATE_DNS_MODE_OFF_STRING = "off";
    public static final int PRIVATE_DNS_MODE_OPPORTUNISTIC = 2;
    public static final String PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING = "opportunistic";
    public static final int PRIVATE_DNS_MODE_PROVIDER_HOSTNAME = 3;
    public static final String PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING = "hostname";
    public static final String PRIVATE_DNS_SPECIFIER = "private_dns_specifier";

    public static String getPrivateDnsModeAsString(int mode) {
        switch (mode) {
            case 1:
                return "off";
            case 2:
                return PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING;
            case 3:
                return PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING;
            default:
                throw new IllegalArgumentException("Invalid private dns mode: " + mode);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int getPrivateDnsModeAsInt(java.lang.String r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 2
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r3.hashCode()
            r2 = 1
            switch(r0) {
                case -539229175: goto L26;
                case -299803597: goto L1c;
                case 109935: goto L11;
                default: goto L10;
            }
        L10:
            goto L31
        L11:
            java.lang.String r0 = "off"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = 0
            goto L32
        L1c:
            java.lang.String r0 = "hostname"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = r2
            goto L32
        L26:
            java.lang.String r0 = "opportunistic"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = r1
            goto L32
        L31:
            r0 = -1
        L32:
            switch(r0) {
                case 0: goto L39;
                case 1: goto L37;
                case 2: goto L36;
                default: goto L35;
            }
        L35:
            return r1
        L36:
            return r1
        L37:
            r0 = 3
            return r0
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.net.module.util.ConnectivitySettingsUtils.getPrivateDnsModeAsInt(java.lang.String):int");
    }

    public static int getPrivateDnsMode(Context context) {
        ContentResolver cr = context.getContentResolver();
        String mode = Settings.Global.getString(cr, "private_dns_mode");
        if (TextUtils.isEmpty(mode)) {
            mode = Settings.Global.getString(cr, "private_dns_default_mode");
        }
        if (TextUtils.isEmpty(mode)) {
            if (MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO))) {
                return 2;
            }
            return 1;
        }
        return getPrivateDnsModeAsInt(mode);
    }

    public static void setPrivateDnsMode(Context context, int mode) {
        if (mode != 1 && mode != 2 && mode != 3) {
            throw new IllegalArgumentException("Invalid private dns mode: " + mode);
        }
        Settings.Global.putString(context.getContentResolver(), "private_dns_mode", getPrivateDnsModeAsString(mode));
    }

    public static String getPrivateDnsHostname(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
    }

    public static void setPrivateDnsHostname(Context context, String specifier) {
        Settings.Global.putString(context.getContentResolver(), "private_dns_specifier", specifier);
    }
}
