package android.util;

import android.content.Context;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.provider.Settings;
import com.vivo.smartmultiwindow.VivoSplitScreenConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import vivo.util.VSlog;

/* loaded from: classes4.dex */
public class VivoMwUtils {
    public static final String ACTIVITY_EMBEDDING_ALLOW_READ_PROPERTY_LIST = "ACTIVITY_EMBEDDING_ALLOW_READ_PROPERTY_LIST";
    public static final String ACTIVITY_EMBEDDING_BLACKLIST = "ACTIVITY_EMBEDDING_BLACKLIST";
    public static final String ACTIVITY_EMBEDDING_WHITELIST = "ACTIVITY_EMBEDDING_WHITELIST";
    public static final String AE_FREE_DRAG_WHITELIST = "AE_FREE_DRAG_WHITELIST";
    public static final int ARG_RTL_CHANGED = 1;
    public static final int COLOR_BLACK = 0;
    public static final int COLOR_WHITE = 16777215;
    public static final int DEFAULT_DISPLAY_ID = -10000;
    public static final int DIVIDER_LINE_WIDTH = 4;
    public static final boolean ENABLED;
    public static final String FIRST_GUIDE_REMOVE_ASSOCIATION_KEY = "first_guide_remove_association_key";
    public static final String FIRST_GUIDE_RESTORE_ASSOCIATION_KEY = "first_guide_restore_association_key";
    private static final String FLOAT_TASK_STATE_KEY = "float_task_state";
    public static final boolean FOLDRATIO_ENABLE;
    public static final int FOLD_STATE_EXPAND = 1;
    public static final int FOLD_STATE_FOLDED = 2;
    public static final int FOLD_STATE_UNKNOWN = 0;
    public static final HashSet<String> FOLD_UPDATE_HOVER_SENSOR_LIST;
    public static String HOVERMODE_FEATURE = null;
    public static final boolean HOVERMODE_FEATURE_ENABLED;
    public static final boolean IS_FLIP_DEVICE;
    public static final boolean IS_HOVERMODE_TARGET_DEVICE;
    private static final boolean IS_MMI_RUNNING;
    public static boolean IS_OVERSEAS = false;
    public static final boolean IS_SUPPORT_HOVERMODE_FEATURE;
    public static final boolean IS_SUPPORT_SPLIT_HOVER_FEATURE;
    public static final boolean IS_SUPPORT_VIRTUAL_MULTI_LANDSCAPE;
    public static boolean IS_VIVO_SPLIT_COMPAT_MODE_ENABLE = false;
    public static boolean IS_VIVO_USE_FIX_ORIENTATION_FOR_SPLIT = false;
    public static final List<String> LIST_IGNORE_MULTIWINDOW_MODE_PACKAGENAME;
    public static final HashSet<String> LIST_REMOVE_STATUSBAR_HOVER_PKG;
    public static final List<String> LIST_USE_FIX_ORIENTATION_ACTIVITYNAME;
    public static final List<String> LIST_USE_FIX_ORIENTATION_PACKAGENAME;
    public static boolean LOG_SWITCH = false;
    public static final int MSG_ALARM_UPDATE_CONFIG = 4;
    public static final int MSG_CREATE_MULTILANDS_GUIDE_ALERT = 22;
    public static final int MSG_DISMISS_GUIDE_DIALOG_FOR_CHANGE_ROTATION = 21;
    public static final int MSG_FORCE_STOP_PACKAGE = 6;
    public static final int MSG_GET_WALLPAPER = 1;
    public static final int MSG_LOCAL_CHANGE = 13;
    public static final int MSG_MOVE_GET_NAVI_HEIGHT = 19;
    public static final int MSG_REPORT_USAGE_STATISTICS = 9;
    public static final int MSG_REQUEST_ORIENTAION_DELAY = 20;
    public static final int MSG_SCREEN_OFF = 8;
    public static final int MSG_SET_MULTIWIN_CAMERA_PROP = 3;
    public static final int MSG_START_RELATE_ACT = 11;
    public static final int MSG_UPDATE_APP_CONFIG = 7;
    public static final int MSG_UPDATE_BOUND_FOR_DENSITY_CHANGE = 12;
    public static final int MSG_UPDATE_MAGIC_WINDOW_CONFIG = 2;
    public static final int MSG_UPDATE_STACK_VISIBILITY = 10;
    public static final int MSG_USER_SWITCH = 5;
    public static final String MULTILANDSCAPE_PATCH_VERSION = "1.0.1";
    public static final int MW_ORIENTATION_UNCHANGED = -3;
    public static final HashSet<String> NOT_KEEP_SPLIT_WHEN_HOVER_FOLD_LIST;
    public static final int PAGE_TYPE_DEFAULT = 0;
    public static final int PAGE_TYPE_NORMAL = 1;
    public static final int PAGE_TYPE_TRANS = 2;
    public static final int POS_DEFAULT = 0;
    public static final int POS_FULL = 5;
    public static final int POS_MASTER = 1;
    public static final int POS_MIDDLE = 3;
    public static final int POS_NOT_IN_ML_WINDOW = -1;
    public static final int POS_SINGLE = 4;
    public static final int POS_SLAVE = 2;
    public static String SPLITHOVER_FEATURE = null;
    private static final String TAG = "VivoMwUtils";
    public static final int TASK_BG_COLOR = -1710619;
    public static final int TASK_BG_COLOR_NIGHT = -12895429;
    public static final int TASK_BG_COLOR_NIGHT_PRESSED = -10592674;
    public static final int TASK_BG_COLOR_PRESSED = -3355444;
    public static final int TYPE_IS_BACK_TO_MIDDLE = 4;
    public static final int TYPE_SUPPORT_ANIMATION = 1;
    public static final int TYPE_SUPPORT_BACKGROUND = 2;
    public static final int TYPE_SUPPORT_OPEN_CAPABILITY = 3;
    public static final int TYPE_SUPPORT_ROUND_ANGLE = 0;
    public static final HashSet<String> USE_SYSTEM_NAV_COLOR;
    public static final int VIEW_THRESHOLD = 70;
    private static int VIRTUAL_DISPLAY_ID = 0;
    public static final String VIRTUAL_DPI_DEBUG_VALUE = "";
    public static final int VIRTUAL_DPI_VALUE_DEFAULT = 280;
    public static final String VIVO_CAR_VIRTUAL_DISPLAY = "vivo_car_screen";
    public static final String VIVO_PAD_VIRTUAL_DISPLAY = "vivomirrorscreen";
    public static String VIVO_SPLIT_COMPAT_MODE_FEATRUE = null;
    public static final int VIVO_VIRTUAL_DISPLAY_ID = 90000;
    public static final boolean IS_FOLD_SCREEN_DEVICE = "foldable".equals(SystemProperties.get("ro.vivo.device.type", ""));
    public static final boolean IS_TABLET = "tablet".equals(SystemProperties.get("ro.vivo.device.type", ""));
    public static String MULTILANDSCAPE_FEATURE = "vivo.software.multilandscape";
    public static final boolean IS_SUPPORT_MULTI_LANDSCAPE = FtFeature.isFeatureSupport(MULTILANDSCAPE_FEATURE);
    public static String MINIMIZED_SPLITSCREEN_FEATURE = "vivo.software.multiwindow.splitminimize";
    public static final boolean IS_SUPPORT_MINIMIZED_SPLITSCREEN = FtFeature.isFeatureSupport(MINIMIZED_SPLITSCREEN_FEATURE);
    public static final int FOLDABLE_INTERNAL_SCREEN_WIDTH = Integer.parseInt(FtFeature.getFeatureAttribute(FtFeature.FEATURE_ROUND_PHONE, "screenwidthforopen", "-1"));
    public static final int FOLDABLE_INTERNAL_SCREEN_HEIGHT = Integer.parseInt(FtFeature.getFeatureAttribute(FtFeature.FEATURE_ROUND_PHONE, "screenhightforopen", "-1"));
    public static String BEND_SPLITSCREEN_FEATURE = "vivo.software.multiwindow.splitbend";
    public static final boolean IS_SUPPORT_BEND_SPLITSCREEN = FtFeature.isFeatureSupport(BEND_SPLITSCREEN_FEATURE);
    public static String ML_FREE_DRAG_FEATURE = "vivo.software.ml.freedrag";
    public static final boolean IS_SUPPORT_FREE_DRAG = FtFeature.isFeatureSupport(ML_FREE_DRAG_FEATURE);
    public static String ML_UN_ASSO__FEATURE = "vivo.software.ml.unasso";
    public static final boolean IS_SUPPORT_ML_UN_ASSO = FtFeature.isFeatureSupport(ML_UN_ASSO__FEATURE);
    public static String ML_PAD_VIRTUAL_FEATURE = "vivo.software.ml.pad.virtual";
    public static final boolean IS_SUPPORT_ML_PAD_VIRTUAL = FtFeature.isFeatureSupport(ML_PAD_VIRTUAL_FEATURE);
    public static String VIRTUALMULTILANDSCAPE_FEATURE = "vivo.software.virtualmultilands";

    static {
        IS_SUPPORT_VIRTUAL_MULTI_LANDSCAPE = FtFeature.isFeatureSupport(VIRTUALMULTILANDSCAPE_FEATURE) && IS_SUPPORT_MULTI_LANDSCAPE;
        VIRTUAL_DISPLAY_ID = -10000;
        ENABLED = (IS_TABLET || IS_FOLD_SCREEN_DEVICE) && IS_SUPPORT_MULTI_LANDSCAPE;
        LOG_SWITCH = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
        HOVERMODE_FEATURE = "vivo.software.hovermode";
        SPLITHOVER_FEATURE = "vivo.software.splithover";
        IS_FLIP_DEVICE = "flip".equals(SystemProperties.get("ro.vivo.device.type", ""));
        IS_HOVERMODE_TARGET_DEVICE = IS_FOLD_SCREEN_DEVICE || IS_FLIP_DEVICE;
        IS_SUPPORT_HOVERMODE_FEATURE = FtFeature.isFeatureSupport(HOVERMODE_FEATURE) || FtFeature.isFeatureSupport(SPLITHOVER_FEATURE);
        HOVERMODE_FEATURE_ENABLED = (IS_HOVERMODE_TARGET_DEVICE && IS_SUPPORT_HOVERMODE_FEATURE) || SystemProperties.getBoolean("persist.vivo.hovermode.debug", false);
        IS_SUPPORT_SPLIT_HOVER_FEATURE = IS_SUPPORT_HOVERMODE_FEATURE;
        IS_OVERSEAS = SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        FOLDRATIO_ENABLE = "foldable".equals(FtDeviceInfo.getDeviceType());
        IS_MMI_RUNNING = SystemProperties.get("runtime.mmitest.isrunning", "false").equals("true");
        IS_VIVO_USE_FIX_ORIENTATION_FOR_SPLIT = SystemProperties.getBoolean("persist.vivo.use_fix_orientation_split", true);
        VIVO_SPLIT_COMPAT_MODE_FEATRUE = "vivo.software.multiwindow.splitcompat";
        IS_VIVO_SPLIT_COMPAT_MODE_ENABLE = FtFeature.isFeatureSupport(VIVO_SPLIT_COMPAT_MODE_FEATRUE);
        LIST_IGNORE_MULTIWINDOW_MODE_PACKAGENAME = new ArrayList(Arrays.asList("tv.danmaku.bili", "com.youku.phone", "com.popcap.pvz2cthdbbg"));
        LIST_USE_FIX_ORIENTATION_ACTIVITYNAME = new ArrayList(Arrays.asList("com.bilibili.bangumi.ui.page.detail.BangumiDetailActivityV3", "com.bilibili.video.videodetail.VideoDetailsActivity", "com.youku.ui.activity.DetailActivity"));
        LIST_USE_FIX_ORIENTATION_PACKAGENAME = new ArrayList(Arrays.asList("com.tencent.tmgp.sgame", "com.miHoYo.Yuanshen", "com.netease.onmyoji", "com.netease.onmyoji.vivo", "com.tencent.jkchess", "com.tencent.tmgp.pubgmhd", "com.tencent.tmgp.cod", "com.netease.dwrg5.vivo", "com.hypergryph.arknights", "com.zengame.waddz.p365you", "com.tencent.fiftyone.yc", "com.netease.aceracer.vivo", "comcom.tencent.tmgp.NBA", "com.joym.legendhero.vivo", "com.netease.g104.vivo", "com.wepie.snake.vivo", "com.netease.sky.vivo", "com.bairimeng.dmmdzz.vivo", "com.tencent.tmgp.cf", "com.tencent.KiHan", "com.tencent.tmgp.speedmobile", "com.tencent.lolm"));
        NOT_KEEP_SPLIT_WHEN_HOVER_FOLD_LIST = new HashSet<>(Arrays.asList("com.qiyi.video", "cn.wps.moffice_eng"));
        LIST_REMOVE_STATUSBAR_HOVER_PKG = new HashSet<>(Arrays.asList(VivoSplitScreenConstants.APPS_PACKAGE, "com.tencent.qqlive", "com.ss.android.ugc.aweme", "com.baidu.haokan", "com.meelive.ingkee", "com.netflix.mediaclient", "com.zhiliaoapp.musically", "com.ssports.mobile.video", "cn.vcinema.cinema", "com.android.VideoPlayer", "com.hundun.yanxishe", "com.sina.weibo", "tv.pps.mobile", "com.vivo.defaultPlayer", "com.baidu.netdisk", "com.qiyi.video", "com.smile.gifmaker", "tv.danmaku.bili", "com.youku.phone", "com.ss.android.ugc.aweme.lite", "com.ss.android.article.news", "com.kuaishou.nebula", "com.google.android.youtube", "com.hunantv.imgo.activity", "com.ss.android.article.video", "com.duowan.kiwi", "com.cmcc.cmvideo", "com.ss.android.ugc.live", "com.qiyi.video.lite", "air.tv.douyu.android", "com.videogo", "com.tencent.qqsports", "com.cctv.yangshipin.app.androidp", "com.phoenix.read", "com.sup.android.superb", "com.kaixinkan.ugc.video", "com.le123.ysdq", "com.miHoYo.hkrpg", "com.fta.rctitv", "com.ytv.pronew", "buzo.particle.ly.mbit.video.status.maker", "videoplayer.musicplayer.mp4player.mediaplayer"));
        FOLD_UPDATE_HOVER_SENSOR_LIST = new HashSet<>(Arrays.asList("com.youku.phone"));
        USE_SYSTEM_NAV_COLOR = new HashSet<>(Arrays.asList("com.baidu.searchbox.tomas"));
    }

    public static boolean isInSuitableScene(boolean isSystemServer) {
        return !IS_MMI_RUNNING;
    }

    public static boolean supportMultiLandVirtual(int displayId) {
        return IS_SUPPORT_VIRTUAL_MULTI_LANDSCAPE && displayId == VIRTUAL_DISPLAY_ID;
    }

    public static void setProcessVirtualDisplayId(int displayId) {
        VIRTUAL_DISPLAY_ID = displayId;
        VSlog.i(TAG, "setVirtualDisplayId: displayId=" + displayId);
    }

    public static int getProcessVirtualDisplayId() {
        return VIRTUAL_DISPLAY_ID;
    }

    public static boolean isVirtualDisplay(int displayId) {
        return displayId >= 90000;
    }

    public static boolean isProcessVirtualDisplayIdSet() {
        return VIRTUAL_DISPLAY_ID >= 90000;
    }

    public static boolean isEnabled(int displayId) {
        return ENABLED || supportMultiLandVirtual(displayId);
    }

    public static boolean isPadStyleMultilands(int displayId) {
        return (IS_TABLET && IS_SUPPORT_MULTI_LANDSCAPE) || supportMultiLandVirtual(displayId);
    }

    public static int getFloatTaskState(Context context) {
        if (context == null) {
            return 0;
        }
        int state = Settings.Secure.getIntForUser(context.getContentResolver(), FLOAT_TASK_STATE_KEY, -1, -2);
        VSlog.i(TAG, "getSettingsSecureIntForUser: key=float_task_state, state=" + state + ", default=-1");
        return state;
    }

    public static void putFloatTaskStateToSettings(boolean z, Context context) {
        if (context != null) {
            Settings.Secure.putIntForUser(context.getContentResolver(), FLOAT_TASK_STATE_KEY, z ? 1 : 0, -2);
        }
    }

    public static boolean isCameraPositionRight() {
        String PRODUCT_MODEL = SystemProperties.get("ro.vivo.product.model", MediaMetrics.VivoAnchorName.VIVO);
        return PRODUCT_MODEL.contains("PD2337") || PRODUCT_MODEL.contains("PD2303");
    }

    public static boolean isSurpportMultiLandsVirtualDisplay(String displayName) {
        return displayName != null && (VIVO_CAR_VIRTUAL_DISPLAY.equals(displayName) || displayName.startsWith(VIVO_PAD_VIRTUAL_DISPLAY));
    }

    public static void updateDebugConfig() {
        LOG_SWITCH = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
        VivoFreeformUtil.logSwitch(LOG_SWITCH);
    }
}
