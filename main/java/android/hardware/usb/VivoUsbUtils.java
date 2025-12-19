package android.hardware.usb;

import android.content.ContentResolver;
import android.media.MediaMetrics;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.util.FtDeviceInfo;

/* loaded from: classes2.dex */
public class VivoUsbUtils {
    public static final int CAR_MTP;
    public static final String CTCC_TEST_MODE;
    public static final boolean IS_CTCC_TEST;
    public static final boolean IS_DEVICE_RW;
    public static final boolean IS_FLIP;
    public static final boolean IS_MTK;
    public static final boolean IS_REVERSE_CHARGING_PRODUCT;
    public static final boolean IS_TABLET;
    public static final boolean IS_UNISOC;
    public static final boolean IS_USERDEBUG;
    public static final boolean IS_VALIDATION_VERSION;
    public static final boolean IS_VUSBD_DISABLE_PRODUCT;
    public static final String MTK_DEBUG_PORT = "mtp,adb,acm";
    public static final boolean NEED_NEW_VSERIAL_RULE;
    public static final String PLATFORM;
    public static final String QCOM_DEBUG_PORT = "diag,serial_cdev,serial_tty,rmnet_ipa,mass_storage,adb";
    public static final String QCOM_DEBUG_PORT_9053 = "diag,diag_mdm,serial_cdev,serial_cdev_mdm,nmea,rmnet,mass_storage,adb";
    public static final String SAMSUNG_DEBUG_PORT = "dm,acm,adb";
    public static final String SAMSUNG_DEBUG_PORT_9815 = "lsi-dm,acm,adb";
    public static final boolean SUPPORT_CAR_MTP;
    public static final String UNISOC_DEBUG_PORT = "sprdgser,adb";
    public static final int UPDATE_DELAY_VIVO = 6000;
    public static final boolean IS_VOS = "vos".equals(FtBuild.getOsName());
    public static final boolean IS_OVERSEAS = MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
    public static final boolean IS_EM_AUTHORIZED = MediaMetrics.Value.YES.equals(SystemProperties.get("sys.engineermode.authorized", MediaMetrics.Value.NO));
    public static final boolean IS_CTS_TEST = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.vivo.cts.adb.enable", MediaMetrics.Value.NO));
    public static final boolean IS_NET_ENTRY = MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.net.entry", MediaMetrics.Value.NO));
    public static final String OP_ENTRY = SystemProperties.get("ro.vivo.op.entry", MediaMetrics.Value.NO);

    static {
        boolean z = false;
        IS_DEVICE_RW = (OP_ENTRY.contains("RW") || OP_ENTRY.equals("CMCC") || OP_ENTRY.equals("CTCC") || OP_ENTRY.equals("UNICOM")) && !OP_ENTRY.contains("CTCC_RW");
        IS_TABLET = "tablet".equals(FtDeviceInfo.getDeviceType());
        IS_FLIP = "flip".equals(FtDeviceInfo.getDeviceType());
        PLATFORM = SystemProperties.get("ro.board.platform", "def");
        CTCC_TEST_MODE = SystemProperties.get("persist.sys.usb.ctcc.test", "0");
        IS_CTCC_TEST = ModemStatusTracker.MODEM_RESET_ENABLE.equals(CTCC_TEST_MODE) || "2".equals(CTCC_TEST_MODE);
        IS_USERDEBUG = "userdebug".equals(SystemProperties.get("ro.system.build.type", ""));
        IS_VUSBD_DISABLE_PRODUCT = ModemStatusTracker.MODEM_RESET_ENABLE.equals(SystemProperties.get("ro.vivo.disable.vusbd", "")) && MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
        IS_MTK = "MTK".equals(SystemProperties.get("ro.vivo.product.solution", "unknown"));
        IS_UNISOC = "UNISOC".equals(SystemProperties.get("ro.vivo.product.solution", "unknown"));
        CAR_MTP = SystemProperties.getInt("sys.usb.car.mtp", 0);
        SUPPORT_CAR_MTP = (CAR_MTP & 1) == 1;
        NEED_NEW_VSERIAL_RULE = ((CAR_MTP >> 1) & 1) == 1;
        IS_REVERSE_CHARGING_PRODUCT = SystemProperties.getInt("persist.vivo.ui_reverse_chg", 0) == 1 && !IS_VOS;
        if (SystemProperties.getInt("ro.force.debuggable", 0) == 1 && SystemProperties.getInt("ro.debuggable", 0) == 1 && SystemProperties.getInt("ro.adb.secure", -1) == 0 && "user".equals(SystemProperties.get("ro.system.build.type", ""))) {
            z = true;
        }
        IS_VALIDATION_VERSION = z;
    }

    public static boolean isDebugPortFunctions(String functions) {
        return QCOM_DEBUG_PORT.equals(functions) || QCOM_DEBUG_PORT_9053.equals(functions) || MTK_DEBUG_PORT.equals(functions) || SAMSUNG_DEBUG_PORT.equals(functions) || SAMSUNG_DEBUG_PORT_9815.equals(functions) || UNISOC_DEBUG_PORT.equals(functions);
    }

    public static boolean isDebugPortFunctions() {
        return isDebugPortFunctions(getUsbStateProperty());
    }

    public static boolean isFastbootAdb() {
        String fastbootAdb = SystemProperties.get("ro.boot.fbadb", "");
        return ModemStatusTracker.MODEM_RESET_ENABLE.equals(fastbootAdb);
    }

    public static boolean shouldStartMtpServer() {
        String stateProperty = getUsbStateProperty();
        if ("charging".equals(stateProperty) || "charging,adb".equals(stateProperty)) {
            return true;
        }
        return false;
    }

    public static boolean isProductLine() {
        return IS_EM_AUTHORIZED || IS_CTS_TEST;
    }

    public static boolean isNetworkAccess() {
        return IS_NET_ENTRY || IS_DEVICE_RW;
    }

    public static boolean needAutoAuthorization() {
        return ((isProductLine() || isDebugPortFunctions() || isFastbootAdb()) && IS_VUSBD_DISABLE_PRODUCT) || IS_CTS_TEST;
    }

    public static boolean isMtkDebugPort() {
        return MTK_DEBUG_PORT.equals(getUsbStateProperty());
    }

    public static String getUsbStateProperty() {
        return SystemProperties.get("sys.usb.state", "");
    }

    public static boolean isAdbEnabled(ContentResolver contentResolver) {
        return Settings.Global.getInt(contentResolver, "adb_enabled", 0) == 1;
    }

    public static void closeAdbSwitch(ContentResolver contentResolver) {
        Settings.Global.putInt(contentResolver, "adb_enabled", 0);
    }

    public static void openAdbSwitch(ContentResolver contentResolver) {
        Settings.Global.putInt(contentResolver, "adb_enabled", 1);
    }

    public static boolean isCtccFunctions(String function) {
        if (IS_CTCC_TEST) {
            if (function.equals(QCOM_DEBUG_PORT) || function.equals("diag,serial_cdev,rmnet,adb") || function.equals("diag,serial_smd,rmnet_ipa,adb") || function.equals("diag,serial_smd,rmnet_qti_bam,adb") || function.equals("rndis,serial_cdev,diag,adb") || function.equals("rndis,serial_smd,diag,adb") || function.equals("rndis,diag,diag_mdm,qdss,qdss_mdm,serial_cdev,dpl,adb")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
