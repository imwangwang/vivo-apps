package android.util;

import android.os.SystemProperties;
import com.vivo.common.provider.Weather;
import com.vivo.common.utils.VLog;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes4.dex */
public class FtFeature {
    public static final String FEATURE_ABANDOM_MUSIC_VOL_FOR_CALL = "vivo.software.audio.abandommusicforcall";
    public static final String FEATURE_ADAPTIVE_UI = "vivo.software.adaptiveui";
    public static final String FEATURE_ADB_INSTALL_VERIFY = "vivo.software.adbinstallverify";
    public static final String FEATURE_ADB_UN_INSTALL_VERIFY = "vivo.software.adb.un.install.verify";
    public static final String FEATURE_ANR_MANAER_ATT_MODE = "mode";
    public static final String FEATURE_ANR_MANAGER = "vivo.opt.am.anrmanager";
    public static final String FEATURE_APP_AUTOSTART_CONTROL = "vivo.software.appautostartcontrol";
    public static final String FEATURE_APP_LOCK = "vivo.software.applock";
    public static final String FEATURE_ASPECTRATIO = "vivo.software.aspectratio";
    public static final String FEATURE_ASYNC_ANIM_BOOST = "vivo.software.asyncanimboost";
    public static final String FEATURE_ATYPICAL_HANG_OPT = "vivo.opt.atypicalhang";
    public static final String FEATURE_AUDIOMIXER_CUSTOMIZATION = "vivo.software.audiomixercustomization";
    public static final String FEATURE_AUDIO_BVM = "vivo.software.audiobigvolumemode";
    public static final String FEATURE_AUDIO_DEFEND = "vivo.software.audio.defend";
    public static final String FEATURE_AUDIO_RECORD_CONTROL = "vivo.software.audiorecordcontrol";
    public static final String FEATURE_AUDIO_SMARTRING = "vivo.software.audiosmartring";
    public static final String FEATURE_AUDIO_VAPI = "vivo.software.audio.vapi";
    public static final String FEATURE_AUDIO_VOLUME2 = "vivo.software.audioslidevolume2";
    public static final String FEATURE_AUDIO_ZENMODE = "vivo.software.audiozenmode";
    public static final String FEATURE_AUTO_EYE_CCT = "vivo.hardware.autoeyecct";
    public static final String FEATURE_BAD_BEHAVIOR_NOTIFICATION = "vivo.opt.notification.illigal";
    public static final String FEATURE_BAR_ANIM = "vivo.software.baranim";
    public static final String FEATURE_BG_START_SERVICE = "vivo.software.bgstartservice";
    public static final String FEATURE_BLOCK_ALERT_WINDOW_NOTIFICATION = "vivo.opt.notification.alertwindow";
    public static final String FEATURE_BLOCK_NOTIFICATION = "vivo.opt.notification.blocklist";
    public static final String FEATURE_BRIGHTNESS_POLICY = "vivo.software.brightness.policy";
    public static final String FEATURE_BRIGHTNESS_UNIFIED_MAPPING = "vivo.software.brightness.unified_mapping";
    public static final String FEATURE_CAR_NETWORKING = "vivo.software.carnetworking";
    public static final String FEATURE_COLD_OPT_LIMIT = "vivo.opt.wms.coldoptlimit";
    public static final String FEATURE_COLORTONE = "vivo.software.colortone";
    public static final String FEATURE_COLOR_MANAGER = "vivo.hardware.colormanager";
    public static final int FEATURE_COLOR_MANAGER_MASK = 1;
    public static final String FEATURE_COLOR_MODE = "vivo.hardware.color.mode";
    public static final String FEATURE_COLOR_TEMPERATURE = "vivo.hardware.colortemperature";
    public static final int FEATURE_COLOR_TEMPERATURE_MASK = 128;
    public static final String FEATURE_COMPAT_FIX_ANDROID_BUG = "vivo.software.fixandroidbug";
    public static final String FEATURE_COMPAT_THIRD_PARTY_APP = "vivo.software.compat3app";
    public static final String FEATURE_COVER_SCREEN_CONTROL = "vivo.software.coverscreencontrol";
    public static final String FEATURE_CURVED_SCREEN = "vivo.hardware.curvedscreen";
    public static final int FEATURE_CURVED_SCREEN_MASK = 2;
    public static final String FEATURE_CUSTOM_ACTIVITYMANAGERSERVICE = "vivo.software.customactivitymanagerservice";
    public static final String FEATURE_DATA_TRAFFIC_MERGED = "vivo.software.datatrafficmerged";
    public static final String FEATURE_DATA_TRAFFIC_RATDIVISION = "vivo.software.datatrafficratdivision";
    public static final String FEATURE_DATA_TRAFFIC_SUBDIVISION = "vivo.software.datatrafficsubdivision";
    public static final String FEATURE_DC_DIMING = "vivo.hardware.dcdiming";
    public static final String FEATURE_DC_NIGHTMODE_EXCLUSION = "vivo.hardware.dcnight";
    public static final String FEATURE_DEVELOPMENT_MODE = "vivo.software.developmentmode";
    public static final String FEATURE_DUAL_MIC = "vivo.software.dualmic";
    public static final String FEATURE_DYNAMIC_UTILIZATION = "vivo.software.dynamicutilization";
    public static final String FEATURE_EARPHONE_ANTISHAKE = "vivo.software.earphoneantishake";
    public static final String FEATURE_EAR_PHONE = "vivo.hardware.earphone";
    public static final String FEATURE_EAR_PHONE_ATTR_DOWN_WIDTH = "ear_down_width";
    public static final String FEATURE_EAR_PHONE_ATTR_HEIGHT = "ear_height";
    public static final String FEATURE_EAR_PHONE_ATTR_POSITION_X = "ear_position_x";
    public static final String FEATURE_EAR_PHONE_ATTR_POSITION_Y = "ear_position_y";
    public static final String FEATURE_EAR_PHONE_ATTR_UP_WIDTH = "ear_up_width";
    public static final int FEATURE_EAR_PHONE_MASK = 32;
    public static final String FEATURE_EPM = "vivo.software.epm";
    public static final String FEATURE_ESDCHECK = "vivo.hardware.esdcheck";
    public static final String FEATURE_EXCEPTION_POLICY_MANAGER = "vivo.opt.exceptionpolicymanager";
    public static final int FEATURE_EXCEPTION_POLICY_MANAGER_MASK = 256;
    public static final String FEATURE_EXTRA_LIGHT = "vivo.hardware.extralight";
    public static final String FEATURE_EXTRA_LIGHT_ATTR_LIGHT_TYPE = "support_light_type";
    public static final String FEATURE_EXTRA_LIGHT_ATTR_SHARE_TORCH = "light_share_torch";
    public static final String FEATURE_EYECARE_TRANSFORM = "vivo.software.eyecaretransform";
    public static final String FEATURE_EYECARE_UDFINGERPRINT = "vivo.software.eyecareudfingerprint";
    public static final String FEATURE_FILE_OBSERVER = "vivo.software.fileobserver";
    public static final String FEATURE_FINGERPRINT = "vivo.hardware.fingerprint";
    public static final String FEATURE_FINGERPRINT_ATTR_FAST_WAKEUP = "support_fast_wakeup";
    public static final String FEATURE_FINGERPRINT_ATTR_INDISPLAY = "support_indisplay";
    public static final String FEATURE_FINGERPRINT_ATTR_UNLOCK = "support_unlock";
    public static final String FEATURE_FLOAT_IMMERSIVE = "vivo.software.float.immersive";
    public static final String FEATURE_FOCUS_MODE = "vivo.opt.notification.focusmode";
    public static final String FEATURE_FORCE_BACK_OPT = "vivo.opt.input.forceback";
    public static final String FEATURE_FORCE_STOP_FREEZING = "vivo.software.forcestopfreezing";
    public static final String FEATURE_GAME_HOOKMODE = "vivo.software.game.hookmode";
    public static final String FEATURE_GAME_MODE = "vivo.software.gamemode";
    public static final String FEATURE_GET_INSTALL_APP_LIST_CONTROL = "vivo.software.getinstallapplistcontrol";
    public static final String FEATURE_GLOBAL_THEME = "vivo.software.globaltheme";
    public static final String FEATURE_G_INSTALL_PROMPT = "vivo.software.ginstallprompt";
    public static final String FEATURE_HAL_SCREEN_CONTROL = "vivo.software.hallscreencontrol";
    public static final String FEATURE_HAWK_EYE = "vivo.software.hawkeye";
    public static final String FEATURE_HEALTH_ALARM = "vivo.software.health.alarm";
    public static final String FEATURE_IMMERSIVE = "vivo.software.immersive";
    public static final String FEATURE_IMMERSIVE_V2 = "vivo.software.immersive.v2";
    public static final String FEATURE_INDEPENDENT_ROTATION = "vivo.software.independentrotation";
    public static final String FEATURE_INPUTMETHOD_QUICK = "vivo.software.inputmethod.quickremove";
    public static final String FEATURE_INSTALL_PREPARSE = "vivo.software.installpreparse";
    public static final String FEATURE_INTENT_FILTER = "vivo.software.intentfilter";
    public static final String FEATURE_KEYGUARD = "vivo.software.keyguard";
    public static final String FEATURE_KTV = "vivo.software.ktv";
    public static final String FEATURE_LCM_TESTS = "vivo.hardware.lcmtests";
    public static final String FEATURE_LIGHT_MATRIX = "vivo.software.lightmatrix";
    public static final String FEATURE_LRA = "vivo.hardware.lra";
    public static final String FEATURE_LRA_ATTR_RICHTAP_ALGO = "richtap_algo_type";
    public static final String FEATURE_LRA_ATTR_T_UPDATE_POLICY = "androidT_update_policy";
    public static final String FEATURE_LTM = "vivo.hardware.LTM";
    public static final String FEATURE_MEDIABUTTION_CUSTOMIZATION = "vivo.software.mediabuttioncustomization";
    public static final String FEATURE_MEDIA_SCAN = "vivo.software.mediascan";
    public static final String FEATURE_MEMC = "vivo.software.memc";
    public static final String FEATURE_MEMC_ATTR_TYPE = "support_memc_type";
    public static final String FEATURE_MONSTER_FONT = "vivo.software.monster.font";
    public static final String FEATURE_MOTOR_MODE = "vivo.software.motormode";
    public static final String FEATURE_MULTITHREAD_SCAN = "vivo.software.multithreadscan";
    public static final String FEATURE_MULTI_WINDOW = "vivo.software.multiwindow";
    public static final String FEATURE_NETWORK_ANALYSER = "vivo.software.network_analyser";
    public static final String FEATURE_NETWORK_SCHEDULE = "vivo.software.network_schedule";
    public static final String FEATURE_NEW_NOTIFICATION_WHITE_LIST = "vivo.software.new.notification.whitelist";
    public static final String FEATURE_NIGHTPEARL = "vivo.software.nightpearl";
    public static final String FEATURE_NIGHT_MODE = "vivo.software.nightmode";
    public static final String FEATURE_OFFLOAD = "vivo.software.audiooffload";
    public static final String FEATURE_PEM_ALARM = "vivo.software.pem.alarm";
    public static final String FEATURE_PEM_DDC = "vivo.software.pem.ddc";
    public static final String FEATURE_PEM_FROZEN = "vivo.software.pem.frozen";
    public static final String FEATURE_PEM_SYSTEM_STATUS = "vivo.software.pem.systemstatus";
    public static final String FEATURE_PERMISSION_MANAGER = "vivo.software.permissionmanager";
    public static final String FEATURE_PKMS_ADB_SILENT_INSTALL = "vivo.software.pkms_adb_silent_install";
    public static final String FEATURE_PKMS_COLLECT_UN_INSTALL_LOG = "vivo.software.pkms_un_install_log";
    public static final String FEATURE_PKMS_INSTALL_BLACK_LIST = "vivo.software.pkmsinstalllblacklist";
    public static final String FEATURE_POGOKEYBOARD = "vivo.hardware.pogo";
    public static final String FEATURE_POM = "vivo.software.pom";
    public static final String FEATURE_POPUP_FRONT_CAMERA = "vivo.hardware.popupcamera";
    public static final String FEATURE_POPUP_FRONT_CAMERA_ATTR_LIGHT = "popup_camera_light";
    public static final int FEATURE_POPUP_FRONT_CAMERA_MASK = 64;
    public static final String FEATURE_QUCIK_SWITCH_IME = "vivo.software.quickswitchime";
    public static final String FEATURE_QUICK_OPEN_APP = "vivo.software.quickopenapp";
    public static final String FEATURE_REALTIME_BLUR = "vivo.software.rtblur";
    public static final String FEATURE_REFRESHRATE_CONFIG = "vivo.software.refreshrate.config";
    public static final String FEATURE_REFRESHRATE_POLICY = "vivo.software.refreshrate.policy";
    public static final String FEATURE_ROUND_PHONE = "vivo.hardware.roundphone";
    public static final String FEATURE_ROUND_PHONE_ATTR_CLIPTYPE = "cliptype";
    public static final String FEATURE_ROUND_PHONE_ATTR_DOWN_RADIUS = "round_phone_down_radius";
    public static final String FEATURE_ROUND_PHONE_ATTR_UP_RADIUS = "round_phone_up_radius";
    public static final int FEATURE_ROUND_PHONE_MASK = 8;
    public static final String FEATURE_SECONDLY_INQUIRY = "vivo.opt.notification.secondly_inquiry";
    public static final String FEATURE_SECURE_AI_VIRUS = "vivo.software.aivirus";
    public static final String FEATURE_SECURE_AI_VIRUS2 = "vivo.software.aivirus2";
    public static final String FEATURE_SECURE_DYNAMIC_LOAD_DETECT = "vivo.software.dynamicloaddetect";
    public static final String FEATURE_SECURE_INPUT = "vivo.software.secureinput";
    public static final String FEATURE_SHUTDOWN_CARD = "vivo.software.shutdown.card";
    public static final String FEATURE_SMOOTH_BRIGHTNESS = "vivo.hardware.display.smoothbrightness";
    public static final String FEATURE_STARTING_WINDOW_BACK_KEY_OPT = "vivo.software.startingwindowbackkeyopt";
    public static final String FEATURE_SUPERX_NOTI = "vivo.opt.notification.superx";
    public static final String FEATURE_SURFACE_CUTOUT = "vivo.software.surfacecutout";
    public static final String FEATURE_SURFACE_INSET = "vivo.software.surfaceinset";
    public static final String FEATURE_SYSTEM_REVERSE = "vivo.software.systemreverse";
    public static final String FEATURE_THIRD_PARTY_INCOMING_FLOAT = "vivo.software.tpincomingfloat";
    public static final String FEATURE_THREE_FINGER_OPT = "vivo.opt.input.threefinger";
    public static final String FEATURE_TIMEZONE_CORRECTION = "vivo.software.timezonecorrection";
    public static final String FEATURE_TINKER_CONTROL = "vivo.software.tinkercontrol";
    public static final String FEATURE_TRAFFICS_SUBDIVISION = "vivo.software.datatrafficsubdivision";
    public static final String FEATURE_TRANSITION_ROUNDCORNER = "vivo.software.transitionroundcorner";
    public static final String FEATURE_UNINSTALL_DEVICE_ADMIN_APPS = "vivo.software.uninstalldeviceadminapps";
    public static final String FEATURE_UNINSTALL_SYSTEM_APP = "vivo.software.uninstallsystemapp";
    public static final String FEATURE_VIRTUAL_KEY = "vivo.software.virtualkey";
    public static final int FEATURE_VIRTUAL_KEY_MASK = 4;
    public static final String FEATURE_VIVO_BACKUP_MANAGER = "vivo.software.vivobackupmanager";
    public static final String FEATURE_VIVO_COMPATIBLE_SMOOTH = "vivo.hardware.display.vivo_compatible_smooth";
    public static final String FEATURE_VIVO_FIREWALL = "vivo.software.vivofirewall";
    public static final String FEATURE_VIVO_FREEFORM = "vivo.software.freeform";
    public static final String FEATURE_VIVO_ICE = "vivo.software.ice";
    public static final String FEATURE_VIVO_MULTITASK = "vivo.software.multitask";
    public static final String FEATURE_VIVO_ROMSTYLE = "vivo.software.romstyle";
    public static final String FEATURE_VIVO_SMOOTH_BRIGHTNESS = "vivo.hardware.display.vivo_smoothbrightness";
    public static final String FEATURE_VOLTE = "vivo.hardware.volte";
    public static final int FEATURE_VOLTE_ENABLE_MASK = 16;
    public static final String FEATURE_VRS = "vivo.software.vrs";
    public static final String FEATURE_WAKELOCK_CONTROL = "vivo.software.wakelockcontrol";
    private static final String OTG_MODE_STATE_FILE_PATH_8939 = "/sys/bus/platform/drivers/msm_otg/78d9000.usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_8953 = "/sys/bus/platform/drivers/msm-dwc3/7000000.ssusb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_8976 = "/sys/devices/platform/soc/78db000.usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_8996 = "/sys/bus/platform/drivers/msm-dwc3/6a00000.ssusb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_COMMON = "/sys/devices/virtual/vusb/usb0/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6750 = "/sys/devices/soc/11270000.usb3/musb-hdrc/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6752 = "/sys/bus/platform/drivers/mt_usb/mt_usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6763 = "/sys/devices/platform/otg_iddig/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6765 = "/sys/devices/platform/mt_usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6771 = "/sys/devices/platform/extcon_usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_MTK_6885 = "/sys/devices/platform/extcon_usb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_QCOM = "/sys/devices/virtual/dwc3_vusb/usb0/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_SAMSUNG = "/sys/devices/platform/usb_notifier/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_SDM6125 = "/sys/devices/platform/soc/4e00000.ssusb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_SDM660 = "/sys/bus/platform/drivers/msm-dwc3/a800000.ssusb/otg_mode";
    private static final String OTG_MODE_STATE_FILE_PATH_SDM670 = "/sys/devices/platform/soc/a600000.ssusb/otg_mode";
    private static final String PATH_OTG_8939 = "/sys/bus/platform/drivers/msm_otg/78d9000.usb/host_mode";
    private static final String PATH_OTG_8953 = "/sys/bus/platform/drivers/msm-dwc3/7000000.ssusb/host_mode";
    private static final String PATH_OTG_8976 = "/sys/devices/platform/soc/78db000.usb/host_mode";
    private static final String PATH_OTG_8996 = "/sys/bus/platform/drivers/msm-dwc3/6a00000.ssusb/host_mode";
    private static final String PATH_OTG_CHARGER_MTK_6768 = "/sys/devices/platform/mt_usb/otg_charger";
    private static final String PATH_OTG_COMMON = "/sys/devices/virtual/vusb/usb0/host_mode";
    private static final String PATH_OTG_MTK_6750 = "/sys/devices/soc/11270000.usb3/musb-hdrc/host_mode";
    private static final String PATH_OTG_MTK_6752 = "/sys/bus/platform/drivers/mt_usb/mt_usb/host_mode";
    private static final String PATH_OTG_MTK_6763 = "/sys/devices/platform/otg_iddig/host_mode";
    private static final String PATH_OTG_MTK_6765 = "/sys/devices/platform/mt_usb/host_mode";
    private static final String PATH_OTG_MTK_6771 = "/sys/devices/platform/extcon_usb/host_mode";
    private static final String PATH_OTG_MTK_6885 = "/sys/devices/platform/extcon_usb/host_mode";
    private static final String PATH_OTG_QCOM = "/sys/devices/virtual/dwc3_vusb/usb0/host_mode";
    private static final String PATH_OTG_SAMSUNG = "/sys/devices/platform/usb_notifier/host_mode";
    private static final String PATH_OTG_SDM6125 = "/sys/devices/platform/soc/4e00000.ssusb/host_mode";
    private static final String PATH_OTG_SDM660 = "/sys/bus/platform/drivers/msm-dwc3/a800000.ssusb/host_mode";
    private static final String PATH_OTG_SDM670 = "/sys/devices/platform/soc/a600000.ssusb/host_mode";
    private static final String TAG = "FtFeature";
    private static String PATH_OTG_MODE = null;
    private static String PATH_OTG_MODE_2 = null;
    private static String PATH_OTG_CHARGER_VALUE = null;
    private static String OTG_MODE_STATE_FILE_PATH = null;
    private static String OTG_MODE_STATE_FILE_PATH_2 = null;
    private static final String VIGOUR_FEATURE_PRO = "ro.vigour.feature";
    private static final String sVigourFeatureBit = SystemProperties.get(VIGOUR_FEATURE_PRO, "0x00000000");
    private static final String CPU_MODE = SystemProperties.get("ro.board.platform", "unknown");
    private static final String PRODUCT_SOLUTION = SystemProperties.get("ro.vivo.product.solution", "unknown");

    private static void getOtgSwitchPath() {
        if (PATH_OTG_MODE == null) {
            if (PRODUCT_SOLUTION.contains("QCOM")) {
                PATH_OTG_MODE = PATH_OTG_QCOM;
                if (CPU_MODE.contains("8937")) {
                    PATH_OTG_MODE = PATH_OTG_8976;
                    return;
                }
                if (CPU_MODE.contains("pineapple") || CPU_MODE.contains("crow") || CPU_MODE.contains("parrot") || CPU_MODE.contains("bengal") || CPU_MODE.contains(Weather.Condition.SUN) || CPU_MODE.contains("volcano")) {
                    PATH_OTG_MODE = PATH_OTG_COMMON;
                    return;
                }
                return;
            }
            if (PRODUCT_SOLUTION.contains("SAMSUNG")) {
                PATH_OTG_MODE = PATH_OTG_SAMSUNG;
                return;
            }
            if (CPU_MODE.contains("8953")) {
                PATH_OTG_MODE = PATH_OTG_8953;
                return;
            }
            if (CPU_MODE.contains("8976") || CPU_MODE.contains("8937") || CPU_MODE.contains("8917")) {
                PATH_OTG_MODE = PATH_OTG_8976;
                return;
            }
            if (CPU_MODE.contains("8939")) {
                PATH_OTG_MODE = PATH_OTG_8939;
                return;
            }
            if (CPU_MODE.contains("8996")) {
                PATH_OTG_MODE = PATH_OTG_8996;
                return;
            }
            if (CPU_MODE.contains("sdm660")) {
                PATH_OTG_MODE = PATH_OTG_SDM660;
                return;
            }
            if (CPU_MODE.contains("sdm670") || CPU_MODE.contains("sdm710") || CPU_MODE.contains("sdm845") || CPU_MODE.contains("msmnile") || CPU_MODE.contains("sm6150")) {
                PATH_OTG_MODE = PATH_OTG_SDM670;
                return;
            }
            if (CPU_MODE.contains("6752")) {
                PATH_OTG_MODE = PATH_OTG_MTK_6752;
                return;
            }
            if (CPU_MODE.contains("6750")) {
                PATH_OTG_MODE = PATH_OTG_MTK_6750;
                return;
            }
            if (CPU_MODE.contains("6763") || CPU_MODE.contains("6779")) {
                PATH_OTG_MODE = PATH_OTG_MTK_6763;
                return;
            }
            if (CPU_MODE.contains("6771")) {
                PATH_OTG_MODE = "/sys/devices/platform/extcon_usb/host_mode";
                return;
            }
            if (CPU_MODE.contains("6765") || CPU_MODE.contains("6768") || CPU_MODE.contains("6833") || CPU_MODE.contains("6781")) {
                PATH_OTG_MODE = PATH_OTG_MTK_6765;
                PATH_OTG_MODE_2 = "/sys/devices/platform/extcon_usb/host_mode";
                PATH_OTG_CHARGER_VALUE = PATH_OTG_CHARGER_MTK_6768;
                return;
            }
            if (CPU_MODE.contains("6885") || CPU_MODE.contains("6889") || CPU_MODE.contains("6853") || CPU_MODE.contains("6873") || CPU_MODE.contains("6893") || CPU_MODE.contains("6785") || CPU_MODE.contains("6877") || CPU_MODE.contains("6983") || CPU_MODE.contains("6895") || CPU_MODE.contains("6855") || CPU_MODE.contains("6789") || CPU_MODE.contains("6985") || CPU_MODE.contains("6886")) {
                PATH_OTG_MODE = "/sys/devices/platform/extcon_usb/host_mode";
                return;
            }
            if (CPU_MODE.contains("trinket")) {
                PATH_OTG_MODE = PATH_OTG_SDM6125;
                return;
            }
            if (CPU_MODE.contains("erd9630") || CPU_MODE.contains("erdv980") || CPU_MODE.contains("erdv880")) {
                PATH_OTG_MODE = PATH_OTG_SAMSUNG;
                return;
            }
            PATH_OTG_MODE = PATH_OTG_COMMON;
            PATH_OTG_MODE_2 = "/sys/devices/platform/extcon_usb/host_mode";
            PATH_OTG_CHARGER_VALUE = PATH_OTG_CHARGER_MTK_6768;
        }
    }

    private static void getOtgModePath() {
        if (OTG_MODE_STATE_FILE_PATH == null) {
            if (PRODUCT_SOLUTION.contains("QCOM")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_QCOM;
                if (CPU_MODE.contains("8937")) {
                    OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_8976;
                    return;
                }
                if (CPU_MODE.contains("pineapple") || CPU_MODE.contains("crow") || CPU_MODE.contains("parrot") || CPU_MODE.contains("bengal") || CPU_MODE.contains(Weather.Condition.SUN) || CPU_MODE.contains("volcano")) {
                    OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_COMMON;
                    return;
                }
                return;
            }
            if (PRODUCT_SOLUTION.contains("SAMSUNG")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_SAMSUNG;
                return;
            }
            if (CPU_MODE.contains("8953")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_8953;
                return;
            }
            if (CPU_MODE.contains("8976") || CPU_MODE.contains("8937") || CPU_MODE.contains("8917")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_8976;
                return;
            }
            if (CPU_MODE.contains("8939")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_8939;
                return;
            }
            if (CPU_MODE.contains("8996")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_8996;
                return;
            }
            if (CPU_MODE.contains("sdm660")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_SDM660;
                return;
            }
            if (CPU_MODE.contains("sdm670") || CPU_MODE.contains("sdm710") || CPU_MODE.contains("sdm845") || CPU_MODE.contains("msmnile") || CPU_MODE.contains("sm6150")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_SDM670;
                return;
            }
            if (CPU_MODE.contains("6752")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_MTK_6752;
                return;
            }
            if (CPU_MODE.contains("6750")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_MTK_6750;
                return;
            }
            if (CPU_MODE.contains("6763") || CPU_MODE.contains("6779")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_MTK_6763;
                return;
            }
            if (CPU_MODE.contains("6771")) {
                OTG_MODE_STATE_FILE_PATH = "/sys/devices/platform/extcon_usb/otg_mode";
                return;
            }
            if (CPU_MODE.contains("6765") || CPU_MODE.contains("6768") || CPU_MODE.contains("6833") || CPU_MODE.contains("6781")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_MTK_6765;
                OTG_MODE_STATE_FILE_PATH_2 = "/sys/devices/platform/extcon_usb/otg_mode";
                return;
            }
            if (CPU_MODE.contains("6885") || CPU_MODE.contains("6889") || CPU_MODE.contains("6853") || CPU_MODE.contains("6873") || CPU_MODE.contains("6893") || CPU_MODE.contains("6785") || CPU_MODE.contains("6877") || CPU_MODE.contains("6983") || CPU_MODE.contains("6895") || CPU_MODE.contains("6855") || CPU_MODE.contains("6789") || CPU_MODE.contains("6985") || CPU_MODE.contains("6886")) {
                OTG_MODE_STATE_FILE_PATH = "/sys/devices/platform/extcon_usb/otg_mode";
                return;
            }
            if (CPU_MODE.contains("trinket")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_SDM6125;
                return;
            }
            if (CPU_MODE.contains("erd9630") || CPU_MODE.contains("erdv980") || CPU_MODE.contains("erdv880")) {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_SAMSUNG;
            } else {
                OTG_MODE_STATE_FILE_PATH = OTG_MODE_STATE_FILE_PATH_COMMON;
                OTG_MODE_STATE_FILE_PATH_2 = "/sys/devices/platform/extcon_usb/otg_mode";
            }
        }
    }

    public static boolean isOtgEnable() throws IOException {
        getOtgSwitchPath();
        File file = new File(PATH_OTG_MODE);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + PATH_OTG_MODE + " is not exist");
            if (PATH_OTG_MODE_2 == null || PATH_OTG_MODE_2.isEmpty()) {
                VLog.e(TAG, "path:" + PATH_OTG_MODE + " is null or empty");
                return false;
            }
            file = new File(PATH_OTG_MODE_2);
            if (!file.exists()) {
                VLog.e(TAG, "path:" + PATH_OTG_MODE_2 + " is not exist");
                return false;
            }
        }
        String line = null;
        BufferedReader br = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                br = new BufferedReader(new FileReader(file));
                line = br.readLine();
                br.close();
                br.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                if (br != null) {
                    br.close();
                }
            }
            return line != null && "enabled".equals(line);
        } catch (Throwable th) {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean isHostEnable() throws IOException {
        getOtgModePath();
        File file = new File(OTG_MODE_STATE_FILE_PATH);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH + " is not exist");
            if (OTG_MODE_STATE_FILE_PATH_2 == null || OTG_MODE_STATE_FILE_PATH_2.isEmpty()) {
                VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH_2 + " is null or empty");
                return false;
            }
            file = new File(OTG_MODE_STATE_FILE_PATH_2);
            if (!file.exists()) {
                VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH_2 + " is not exist");
                return false;
            }
        }
        String line = null;
        BufferedReader br = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                br = new BufferedReader(new FileReader(file));
                line = br.readLine();
                br.close();
                br.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                if (br != null) {
                    br.close();
                }
            }
            if (line != null) {
                return "host".equals(line) || "ccopened".equals(line);
            }
            return false;
        } catch (Throwable th) {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a6 -> B:39:0x00b6). Please report as a decompilation issue!!! */
    public static void setOtgEnable(boolean enable) throws IOException {
        getOtgSwitchPath();
        File file = new File(PATH_OTG_MODE);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + PATH_OTG_MODE + " is not exist");
            if (PATH_OTG_MODE_2 == null || PATH_OTG_MODE_2.isEmpty()) {
                VLog.e(TAG, "path:" + PATH_OTG_MODE_2 + " is null or empty");
                return;
            }
            file = new File(PATH_OTG_MODE_2);
            if (!file.exists()) {
                VLog.e(TAG, "path:" + PATH_OTG_MODE_2 + " is not exist");
                return;
            }
        }
        BufferedWriter bw = null;
        try {
            try {
                try {
                    bw = new BufferedWriter(new FileWriter(file));
                    bw.write(enable ? "enabled" : "disabled");
                    bw.flush();
                    bw.close();
                    bw.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (bw != null) {
                        bw.close();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String getOtgModeSwitchFilePath() {
        getOtgSwitchPath();
        return PATH_OTG_MODE;
    }

    public static String getOtgModeStateFilePath() {
        getOtgModePath();
        File file = new File(OTG_MODE_STATE_FILE_PATH);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH + " is not exist");
            if (OTG_MODE_STATE_FILE_PATH_2 == null || OTG_MODE_STATE_FILE_PATH_2.isEmpty()) {
                VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH_2 + " is null or empty");
                return OTG_MODE_STATE_FILE_PATH;
            }
            File file2 = new File(OTG_MODE_STATE_FILE_PATH_2);
            if (!file2.exists()) {
                VLog.e(TAG, "path:" + OTG_MODE_STATE_FILE_PATH_2 + " is not exist");
                return OTG_MODE_STATE_FILE_PATH;
            }
            return OTG_MODE_STATE_FILE_PATH_2;
        }
        return OTG_MODE_STATE_FILE_PATH;
    }

    public static boolean isOtgChargerEnable() throws IOException {
        getOtgSwitchPath();
        File file = new File(PATH_OTG_CHARGER_VALUE);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + PATH_OTG_CHARGER_VALUE + " is not exist");
            return false;
        }
        String line = null;
        BufferedReader br = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                br = new BufferedReader(new FileReader(file));
                line = br.readLine();
                br.close();
                br.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                if (br != null) {
                    br.close();
                }
            }
            return line != null && "enabled".equals(line);
        } catch (Throwable th) {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:32:0x0064). Please report as a decompilation issue!!! */
    public static void setOtgChargerEnable(boolean enable) throws IOException {
        getOtgSwitchPath();
        File file = new File(PATH_OTG_CHARGER_VALUE);
        if (!file.exists()) {
            VLog.e(TAG, "path:" + PATH_OTG_CHARGER_VALUE + " is not exist");
            return;
        }
        BufferedWriter bw = null;
        try {
            try {
                try {
                    bw = new BufferedWriter(new FileWriter(file));
                    bw.write(enable ? "enabled" : "disabled");
                    bw.flush();
                    bw.close();
                    bw.close();
                } catch (Throwable th) {
                    if (bw != null) {
                        try {
                            bw.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (bw == null) {
                } else {
                    bw.close();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    public static String getOtgChargerSwitchFilePath() {
        getOtgSwitchPath();
        return PATH_OTG_CHARGER_VALUE;
    }

    public static String getOtgChargerStateFilePath() {
        getOtgModePath();
        return OTG_MODE_STATE_FILE_PATH;
    }

    private static boolean isVigourFeatureValid() {
        return sVigourFeatureBit.length() > 2 && sVigourFeatureBit.charAt(0) == '0' && sVigourFeatureBit.charAt(1) == 'x';
    }

    public static boolean isFeatureSupport(int mask) {
        String feature = specialFeatureMaskToFeatureName(mask);
        if (feature != null) {
            return isFeatureSupport(feature);
        }
        return false;
    }

    public static boolean isColorManagerSupport() {
        return isFeatureSupport(1);
    }

    public static boolean isFeatureSupport(String feature) {
        if (FEATURE_VIRTUAL_KEY.equals(feature)) {
            return true;
        }
        try {
            return VivoConfigStoreHelper.hasVivoFeature(feature);
        } catch (Exception e) {
            VLog.e(TAG, "isFeatureSupport(" + feature + ") get internal error " + e.getMessage());
            return false;
        } catch (UnsatisfiedLinkError e2) {
            VLog.e(TAG, "isFeatureSupport(" + feature + ") get internal error " + e2.getMessage());
            return false;
        }
    }

    public static String getFeatureAttribute(String feature, String attr, String defaultValue) {
        try {
            String attribute = VivoConfigStoreHelper.getVivoFeatureAttribute(feature, attr, defaultValue);
            if (attribute == null) {
                VLog.w(TAG, "should not happened: feature=" + feature + ", attribute=" + attr + ". get null");
            }
            return attribute;
        } catch (Exception e) {
            VLog.e(TAG, "getFeatureAttribute(" + feature + "," + attr + ") get internal error " + e.getMessage());
            return defaultValue;
        } catch (UnsatisfiedLinkError e2) {
            VLog.e(TAG, "getFeatureAttribute(" + feature + "," + attr + ") get internal error " + e2.getMessage());
            return defaultValue;
        }
    }

    public static String getFeatureContent() {
        try {
            return VivoConfigStoreHelper.getFeatureContent();
        } catch (Exception e) {
            VLog.e(TAG, "getFeatureContent get internal error " + e.getMessage());
            return "";
        } catch (UnsatisfiedLinkError e2) {
            VLog.e(TAG, "getFeatureContent get internal error " + e2.getMessage());
            return "";
        }
    }

    private static String specialFeatureMaskToFeatureName(int mask) {
        switch (mask) {
            case 1:
                return FEATURE_COLOR_MANAGER;
            case 2:
                return FEATURE_CURVED_SCREEN;
            case 4:
                return FEATURE_VIRTUAL_KEY;
            case 8:
                return FEATURE_ROUND_PHONE;
            case 16:
                return FEATURE_VOLTE;
            case 32:
                return FEATURE_EAR_PHONE;
            case 64:
                return FEATURE_POPUP_FRONT_CAMERA;
            default:
                return null;
        }
    }
}
