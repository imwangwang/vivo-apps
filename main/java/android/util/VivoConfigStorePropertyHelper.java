package android.util;

import android.media.MediaMetrics;
import android.os.FileUtils;
import android.os.Process;
import android.os.SystemProperties;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import com.android.internal.os.Zygote;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class VivoConfigStorePropertyHelper {
    private static final String TAG = "VivoConfigStore";
    private static final String VIVO_CONFIG_STORE_READY_PROP = "vendor.vivoconfigstore.ready";
    private static final String VIVO_CONFIG_STORE_SUPPORT = "vivo-support";
    private static final int WAIT_VIVO_CONFIG_STORE_INTERVAL = 50;
    private static final int WAIT_VIVO_CONFIG_STORE_READY_COUNT = 10;
    private static HashSet<Integer> zygotePids = new HashSet<>();
    private static HashSet<Integer> nonZygotePids = new HashSet<>();
    private static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));

    public static boolean isZygote() throws IOException {
        String cmdline;
        int currentPid = Process.myPid();
        if (zygotePids.contains(Integer.valueOf(currentPid))) {
            return true;
        }
        if (nonZygotePids.contains(Integer.valueOf(currentPid))) {
            return false;
        }
        try {
            cmdline = FileUtils.readTextFile(new File("/proc/self/cmdline"), 0, null);
        } catch (IOException e) {
            e.printStackTrace();
            cmdline = null;
            Log.e(TAG, "read /proc/" + Process.myPid() + "/cmdline error");
        }
        if (!TextUtils.isEmpty(cmdline) && (cmdline.startsWith(Zygote.PRIMARY_SOCKET_NAME) || cmdline.startsWith("app_process"))) {
            zygotePids.add(Integer.valueOf(currentPid));
            return true;
        }
        if (!TextUtils.isEmpty(cmdline) && cmdline.contains("tango_")) {
            zygotePids.add(Integer.valueOf(currentPid));
            return true;
        }
        if (!TextUtils.isEmpty(cmdline) && cmdline.contains("chrome_zygote")) {
            zygotePids.add(Integer.valueOf(currentPid));
            return true;
        }
        nonZygotePids.add(Integer.valueOf(currentPid));
        return false;
    }

    public static boolean isSystemServer() throws IOException {
        String cmdline;
        try {
            cmdline = FileUtils.readTextFile(new File("/proc/self/cmdline"), 0, null);
        } catch (IOException e) {
            e.printStackTrace();
            cmdline = null;
            Log.e(TAG, "read /proc/" + Process.myPid() + "/cmdline error");
        }
        if (TextUtils.isEmpty(cmdline) || !cmdline.startsWith("system_server")) {
            return false;
        }
        return true;
    }

    public static boolean isVivoConfigStoreReady() {
        return SystemProperties.getBoolean(VIVO_CONFIG_STORE_READY_PROP, false);
    }

    public static boolean hasVivoFeature(String key) throws InterruptedException {
        debugLog("hasVivoFeature key=" + key + " from property");
        if (key == null || key.length() == 0) {
            return false;
        }
        for (int count = 0; !isVivoConfigStoreReady() && count <= 10; count++) {
            try {
                debugLog("vivoconfigstore is not ready , wait 50ms again...");
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        String ret = SystemProperties.get("ro.vendor." + key + ":" + VIVO_CONFIG_STORE_SUPPORT);
        if (TextUtils.isEmpty(ret)) {
            Log.e(TAG, "the feature " + key + " is used in zygote, but you did't add attribute is_support_zygote=1 in vivo_config.ini ,please play attention to check your vivo_config.ini for the feature!!!");
        }
        return ModemStatusTracker.MODEM_RESET_ENABLE.equals(ret);
    }

    public static String getVivoFeatureAttribute(String feature, String key, String defaultValue) throws InterruptedException {
        debugLog("getVivoFeatureAttribute feature=" + feature + "key=" + key + " from property");
        if (feature == null || feature.length() == 0 || key == null || key.length() == 0) {
            return defaultValue;
        }
        for (int count = 0; !isVivoConfigStoreReady() && count <= 10; count++) {
            try {
                debugLog("vivoconfigstore is not ready , wait 50ms again...");
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        String combinedKey = "ro.vendor." + feature + ":" + key;
        String ret = SystemProperties.get(combinedKey);
        if (TextUtils.isEmpty(ret)) {
            Log.e(TAG, "the feature " + feature + " is used in zygote, but you did't add attribute is_support_zygote=1 in vivo_config.ini ,please play attention to check your vivo_config.ini for the feature!!!");
            return defaultValue;
        }
        return ret;
    }

    private static void debugLog(String content) {
        if (DEBUG) {
            Log.d(TAG, content);
        }
    }
}
