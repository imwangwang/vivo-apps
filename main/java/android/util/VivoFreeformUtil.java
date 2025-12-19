package android.util;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.media.MediaMetrics;
import android.net.Uri;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.SurfaceControl;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import vivo.app.VivoFrameworkFactory;
import vivo.app.vivofreeform.AbsVivoFreeformManager;

/* loaded from: classes4.dex */
public class VivoFreeformUtil {
    public static final List<String> ALWAYS_ADD_STATUS_BAR_WIN;
    public static final int FREEFORM_DISMISS_RESIZE_GUIDE = 11;
    public static final String FREEFORM_MINI_LAUNCHER_CLASS_NAME = "com.vivo.smartmultiwindow.floatlauncher.FreeFormFloatLauncherMain";
    public static final String FREEFORM_MINI_LAUNCHER_EDIT_APP_LIST_CLASS_NAME = "com.vivo.smartmultiwindow.activities.aboutSetting.AboutFreeformEditAppList";
    public static final int FREEFORM_SHOW_CORNER_RESIZE_GUIDE = 9;
    public static final int FREEFORM_SHOW_SIDE_RESIZE_GUIDE = 10;
    public static final boolean IS_FOLD_OR_PAD;
    public static final boolean IS_OVERSEAS;
    public static final boolean IS_SUPPORT_G2CORNER;
    public static final List<String> LIST_NEED_IGNORE_FREEFORM_MULTIWINDOW_MODE;
    public static final List<String> LIST_NOT_SUPPORT_ROTATE_VIDEO_FREEFORM;
    public static final List<String> LIST_VIVOFREEFORM_GET_WINDOW_MODE_FROM_SERVER;
    public static final List<String> LIST_VIVOFREEFORM_NEED_SUPPORT_MULTIWINDOW_MODE;
    private static final List<String> LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_ACTIVITIES;
    private static final List<String> LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_APPLICATION_WINDOW;
    private static final List<String> LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_CHILD_WINDOW;
    private static final List<String> LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_PACKAGES;
    public static final String MINIMIZE_VISIBLE_VIVOFREEFORM = "minimize_visible_vivofreeform";
    private static final List<String> OVERSEAS_IMMERSIVE_ACTIVITY;
    private static final List<String> OVERSEAS_IMMERSIVE_IGNORE_ACTIVITY;
    private static final List<String> OVERSEAS_IMMERSIVE_PACKAGES;
    public static final String PENDING_FREEFORM_REASON = "pending_freeform_reason";
    public static final String PENDING_LAND_MODE = "pending_land_mode";
    public static final String PENDING_MINI_STATE = "pending_mini_state";
    public static final String PENDING_SCALE = "pending_scale";
    public static final String PENDING_TASK_ID = "pending_task_id";
    public static final String PENDING_TYPE = "pending_type";
    public static final String REASON_DOCK_TO_FREEFORM = "dock_to_freeform";
    public static final String REASON_SPLIT_TO_FREEFORM = "split_to_freeform";
    public static final float ROM_VERSION;
    public static final String SCREEN_ORIENTATION = "screen_orientation";
    public static final List<String> SPECIAL_ACTIVITY_FOR_MAX_TRANSITION_FREEFORM;
    public static final String SPECIAL_FREEFORM_MODE = "special_freeform_mode";
    private static final String TAG = "VivoFreeformUtil";
    public static final int TYPE_ALWAYS_DARK_ACTIVITY = 29;
    public static final int TYPE_ALWAYS_LIGHT_ACTIVITY = 28;
    public static final int TYPE_ALWAYS_NEED_APPLY_INSETS_ACTIVITY = 30;
    public static final int TYPE_DARK_SHADE_ACTIVITY = 25;
    public static final int TYPE_FORCE_FULLSCREEN_ACTIVITY = 21;
    public static final int TYPE_FORCE_FULL_SCREEN_ACTIVITIES_LIST_FREEFORM = 14;
    public static final int TYPE_FORCE_RELAUNCH_ACTIVITY = 20;
    public static final int TYPE_FORCE_RELAUNCH_APP = 18;
    public static final int TYPE_FREEFORM_COMPATIBILITY_TOAST_APP = 31;
    public static final int TYPE_FREEFORM_COMPATIBILITY_TOAST_GAME = 33;
    public static final int TYPE_FREEFORM_CORNER_RESIZE_GUIDE = 0;
    public static final int TYPE_FREEFORM_DISMISS_RESIZE_GUIDE = 3;
    public static final int TYPE_FREEFORM_EMERGENT_ACTIVITY = 12;
    public static final int TYPE_FREEFORM_ENABLED_APP = 11;
    public static final int TYPE_FREEFORM_FULLSCREEN_APP = 10;
    public static final int TYPE_FREEFORM_GAME_APP = 27;
    public static final int TYPE_FREEFORM_GAME_CHANEL = 34;
    public static final int TYPE_FREEFORM_HIGH_LOAD_GAME_APP = 32;
    public static final int TYPE_FREEFORM_INDICATOR_MOVE_GUIDE = 2;
    public static final int TYPE_FREEFORM_SIDE_RESIZE_GUIDE = 1;
    public static final int TYPE_FREEFORM_UNENABLED_APP = 16;
    public static final int TYPE_FREEFORM_UP_SLIDE_CLOSE_GUIDE = 4;
    public static final int TYPE_IGNORE_RELAUNCH_ACTIVITY = 19;
    public static final int TYPE_IME_LIST_FREEFORM = 15;
    public static final int TYPE_MOVING_MINI_FREEFORM_TO_DEFAULT_POSITION = 41;
    public static final int TYPE_NEED_RELAUNCH_APP = 17;
    public static final int TYPE_NOT_APPLY_CAPTION_INSETS_ACTIVITY = 23;
    public static final int TYPE_NOT_APPLY_CAPTION_INSETS_PACKAGE = 22;
    public static final int TYPE_NOT_OVERLAY_APP_CONTENT_ACTIVITY = 24;
    public static final int TYPE_NOT_SUPPORT_VIDEO_LANDSCAPE_FREEFORM_MODE_APP = 26;
    public static final int TYPE_OVERLAY_LANDSCAPE_APP = 35;
    public static final int TYPE_SWITCH_FREEFORM_TO_MINI_FREEFORM_WITH_HOME = 22;
    public static final int TYPE_SWITCH_FREEFORM_TO_MINI_FREEFORM_WITH_MINIMIZED_SPLIT = 40;
    public static final int TYPE_SWITCH_FREEFORM_TO_MINI_FREEFORM_WITH_RECENT_TASK = 23;
    public static final int TYPE_SWITCH_FREEFORM_TO_MINI_FREEFORM_WITH_SCALE_GESTURE = 21;
    public static final int TYPE_SWITCH_MINI_FREEFORM_TO_FREEFORM_WITH_SCALE_GESTURE = 2;
    public static final int TYPE_SWITCH_MINI_FREEFORM_TO_FREEFORM_WITH_SINGLE_TAP_GESTURE = 20;
    public static final int TYPE_SWITCH_MINI_FREEFORM_TO_FREEFORM_WITH_START_ACTIVITY = 3;
    public static final int TYPE_SWITH_MINI_FREEFORM_TO_FREEFORM_WITH_RESET = 1;
    public static final String VIVOFREEFORM_DISPLAY_BOUNDS = "vivofreeform_display_bounds";
    public static final String VIVO_SETTINGS_FREEFORM_CORNER_RESIZE_GUIDE_DISBALED = "freeform_corner_resize_guide_disabled";
    public static final String VIVO_SETTINGS_FREEFORM_GESTURE_MODE = "freeform_gesture_mode";
    public static final Uri VIVO_SETTINGS_FREEFORM_GESTURE_MODE_URI;
    public static final String VIVO_SETTINGS_FREEFORM_MOVE_INDICATOR_GUIDE_DISBALED = "freeform_indicator_move_guide_disabled";
    public static final String VIVO_SETTINGS_FREEFORM_SIDE_RESIZE_GUIDE_DISBALED = "freeform_side_resize_guide_disabled";
    public static final String VIVO_SETTINGS_FREEFORM_SIMPLE_MODE = "freeform_simple_mode";
    public static final Uri VIVO_SETTINGS_FREEFORM_SIMPLE_MODE_URI;
    public static final String VIVO_SETTINGS_FREEFORM_UP_SLIDE_CLOSE_GUIDE_DISBALED = "freeform_up_slide_close_guide_disabled";
    public static final List<String> forcePreserveWindowActivities;
    public static final List<String> forceUpdateInsetsSourceFrameActivities;
    private static HashSet<String> sAlwaysDarkActivitys;
    private static HashSet<String> sAlwaysLightActivitys;
    private static HashSet<String> sAlwaysNeedApplyInsetsActivitys;
    private static HashSet<String> sDarkShadeActivities;
    private static HashSet<String> sFreeformGameList;
    private static HashSet<String> sFreeformNotSupportLandscapeVideoList;
    private static HashSet<String> sNotApplyCaptionInsetsActivities;
    private static HashSet<String> sNotApplyCaptionInsetsPackageList;
    private static HashSet<String> sNotOverlayAppContentActivities;
    public static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    public static final boolean IS_FOLD_SCREEN_DEVICE = "foldable".equals(SystemProperties.get("ro.vivo.device.type", ""));
    public static final boolean IS_TABLET = "tablet".equals(SystemProperties.get("ro.vivo.device.type", ""));
    public static final boolean IS_FLIP_DEVICE = "flip".equals(SystemProperties.get("ro.vivo.device.type", ""));

    static {
        boolean z = false;
        IS_FOLD_OR_PAD = IS_TABLET || IS_FOLD_SCREEN_DEVICE;
        IS_OVERSEAS = FtBuild.isOverSeas();
        ROM_VERSION = FtBuild.getRomVersion();
        if (!IS_OVERSEAS && FtFeature.isFeatureSupport("vivo.software.g2support")) {
            z = true;
        }
        IS_SUPPORT_G2CORNER = z;
        VIVO_SETTINGS_FREEFORM_SIMPLE_MODE_URI = Settings.System.getUriFor(VIVO_SETTINGS_FREEFORM_SIMPLE_MODE);
        VIVO_SETTINGS_FREEFORM_GESTURE_MODE_URI = Settings.System.getUriFor(VIVO_SETTINGS_FREEFORM_GESTURE_MODE);
        LIST_NEED_IGNORE_FREEFORM_MULTIWINDOW_MODE = new ArrayList(Arrays.asList("com.tencent.qqlive", "com.qiyi.video", "tv.danmaku.bili", "com.youku.phone", "com.kuaishou.nebula", "com.smile.gifmaker", "com.baidu.homework", "com.zuoyebang.knowledge", "com.huawei.health", "com.benqu.wuta", "air.tv.douyu.android", "com.duowan.kiwi", "com.cctv.yangshipin.app.androidp", "tv.danmaku.bilibilihd", "com.qiyi.video.pad", "com.sohu.sohuvideo", "com.tencent.tim", "com.hunantv.imgo.activity", "com.taptap", "com.le123.ysdq", "com.amazon.avod.thirdpartyclient", "com.iqiyi.i18n"));
        LIST_VIVOFREEFORM_NEED_SUPPORT_MULTIWINDOW_MODE = new ArrayList(Arrays.asList("com.tencent.mobileqq", "com.tencent.mm", "com.sina.weibo", "com.chaozh.iReader", "com.qiyi.video.lite", "com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite", "com.yozo.vivo.office", "com.kuangxiangciweimao.novel", "com.instagram.android", "com.netease.godlikelite"));
        LIST_NOT_SUPPORT_ROTATE_VIDEO_FREEFORM = new ArrayList(Arrays.asList("com.tencent.qqlive", "com.qiyi.video", "com.ss.android.article.video", "tv.danmaku.bili", "com.youku.phone", "com.baidu.haokan", "com.all.video", "com.bokecc.dance", "com.yuncheapp.android.pearl", "com.tencent.submarine", "com.ss.android.article.news", "com.qihoo.video", "com.duowan.kiwi", "com.qiyi.video.pad", "com.sohu.sohuvideo", "com.cctv.yangshipin.app.androidp", "com.tencent.qqlivei18n", "com.youku.international.phone", "tv.pluto.android", "com.tencent.wemeet.app"));
        forceUpdateInsetsSourceFrameActivities = new ArrayList(Arrays.asList("com.tencent.mm.ui.LauncherUI", "com.tencent.mm.ui.chatting.ChattingUI"));
        forcePreserveWindowActivities = new ArrayList(Arrays.asList("com.instagram.mainactivity.InstagramMainActivity", "com.facebook.messenger.neue.MainActivity", "com.snap.mushroom.MainActivity"));
        SPECIAL_ACTIVITY_FOR_MAX_TRANSITION_FREEFORM = new ArrayList(Arrays.asList("com.google.android.youtube/com.google.android.apps.youtube.app.watchwhile.WatchWhileActivity", "com.google.android.youtube/com.google.android.apps.youtube.app.watchwhile.MainActivity", "com.vivo.gallery/com.android.gallery3d.vivo.GalleryTabActivity"));
        ALWAYS_ADD_STATUS_BAR_WIN = new ArrayList(Arrays.asList("com.qiyi.video/org.iqiyi.video.activity.PlayerActivity", "air.tv.douyu.android/com.douyu.module.player.p.rambobase.RamboPlayerActivity"));
        OVERSEAS_IMMERSIVE_PACKAGES = new ArrayList(Arrays.asList("com.lemon.lvoverseas", "com.whatsapp", "org.telegram.messenger"));
        OVERSEAS_IMMERSIVE_IGNORE_ACTIVITY = new ArrayList(Arrays.asList("com.whatsapp.camera.CameraActivity", "com.whatsapp.status.playback.StatusPlaybackActivity", "com.whatsapp.crop.CropImage", "com.whatsapp.mediacomposer.MediaComposerActivity", "com.whatsapp.contact.picker.ContactPicker", "org.telegram.messenger.org.telegram.ui.LaunchActivity"));
        OVERSEAS_IMMERSIVE_ACTIVITY = new ArrayList(Arrays.asList("com.facebook.katana/com.facebook.katana.LoginActivity", "com.facebook.katana.activity.FbMainTabActivity", "com.whatsapp.voipcalling.VoipActivityV2", "com.whatsapp.w4b/com.whatsapp.Conversation", "com.twitter.camera.controller.root.CameraActivity", "com.google.android.apps.youtube.app.watchwhile.MainActivity", "com.snap.mushroom.MainActivity"));
        sNotApplyCaptionInsetsPackageList = new HashSet<>();
        sNotApplyCaptionInsetsActivities = new HashSet<>();
        sNotOverlayAppContentActivities = new HashSet<>();
        sFreeformNotSupportLandscapeVideoList = new HashSet<>();
        sDarkShadeActivities = new HashSet<>();
        sAlwaysLightActivitys = new HashSet<>();
        sAlwaysDarkActivitys = new HashSet<>();
        sAlwaysNeedApplyInsetsActivitys = new HashSet<>();
        sFreeformGameList = new HashSet<>();
        LIST_VIVOFREEFORM_GET_WINDOW_MODE_FROM_SERVER = new ArrayList(Arrays.asList("com.smile.gifmaker", "com.kuaishou.nebula", "com.achievo.vipshop.productdetail.activity.ProductDetailActivity", "com.youku.ui.activity.DetailActivity", "com.bilibili.lib.ui.GeneralActivity", "ctrip.android.view"));
        LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_PACKAGES = new ArrayList(Arrays.asList("com.tencent.tmgp.sgame", "com.tencent.tmgp.speedmobile", "com.tencent.tmgp.pubgmhd"));
        LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_ACTIVITIES = new ArrayList(Arrays.asList("com.pwrd.steam.esports/com.pwrd.steam.esports.ui.activity.login.phone.VerificationCodeLoginActivity", "com.pwrd.steam.esports/com.pwrd.steam.esports.ui.activity.web.PWx5WebActivity", "com.tencent.tim/com.tencent.mobileqq.activity.QPublicFragmentActivity", "com.mosheng/com.mosheng.login.activity.LoginQuickActivity", "com.tencent.map/com.tencent.map.WelcomeActivity", "com.kaola/com.ali.user.mobile.login.ui.kaola.KaolaLoginActivity", "com.taobao.taobao/com.taobao.android.order.bundle.TBOrderListActivity", "com.taobao.taobao/com.taobao.android.tbabilitykit.pop.StdPopActivityGroup", "com.kugou.android/com.kugou.android.app.splash.SplashActivity", "com.tencent.mm/com.tencent.mm.plugin.lite.ui.WxaLiteAppLiteUI", "com.xingin.xhs/com.xingin.comment.input.ui.NoteCommentActivity"));
        LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_CHILD_WINDOW = new ArrayList();
        LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_APPLICATION_WINDOW = new ArrayList(Arrays.asList("com.sina.weibo/com.sina.weibo.feed.DetailWeiboActivity", "com.jdd.motorfans/com.jdd.motorfans.MTMainActivity", "com.tencent.gamehelper.pg/com.tencent.gamehelper.ui.main.MainActivity", "com.zenmen.palmchat/com.zenmen.palmchat.MainTabsActivity"));
    }

    public static void logSwitch(boolean enable) {
        DEBUG = enable;
    }

    public static boolean overseasForceImmersive(String pkg, String activityName) {
        if (!IS_OVERSEAS) {
            return false;
        }
        if (TextUtils.isEmpty(pkg) || !OVERSEAS_IMMERSIVE_PACKAGES.contains(pkg) || OVERSEAS_IMMERSIVE_IGNORE_ACTIVITY.contains(activityName)) {
            return !TextUtils.isEmpty(activityName) && OVERSEAS_IMMERSIVE_ACTIVITY.contains(activityName);
        }
        return true;
    }

    public static HashSet<String> getNotApplyCaptionInsetsPackageList() {
        if (sNotApplyCaptionInsetsPackageList.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> notApplyCaptionInsetsPackageList = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(22) : null;
            if (notApplyCaptionInsetsPackageList != null) {
                sNotApplyCaptionInsetsPackageList.addAll(notApplyCaptionInsetsPackageList);
            }
        }
        return sNotApplyCaptionInsetsPackageList;
    }

    public static HashSet<String> getNotApplyCaptionInsetsActivities() {
        if (sNotApplyCaptionInsetsActivities.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> notApplyCaptionInsetsActivities = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(23) : null;
            if (notApplyCaptionInsetsActivities != null) {
                sNotApplyCaptionInsetsActivities.addAll(notApplyCaptionInsetsActivities);
            }
        }
        return sNotApplyCaptionInsetsActivities;
    }

    public static HashSet<String> getNotOverlayAppContentActivities() {
        if (sNotOverlayAppContentActivities.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> notOverlayAppContentActivities = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(24) : null;
            if (notOverlayAppContentActivities != null) {
                sNotOverlayAppContentActivities.addAll(notOverlayAppContentActivities);
            }
        }
        return sNotOverlayAppContentActivities;
    }

    public static HashSet<String> getFreeformNotSupportLandscapeVideoList() {
        if (sFreeformNotSupportLandscapeVideoList.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> freeformNotSupportLandscapeVideoList = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(26) : null;
            if (freeformNotSupportLandscapeVideoList != null) {
                sFreeformNotSupportLandscapeVideoList.addAll(freeformNotSupportLandscapeVideoList);
            }
        }
        return sFreeformNotSupportLandscapeVideoList;
    }

    public static HashSet<String> getDarkShadeActivities() {
        if (sDarkShadeActivities.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> darkShadeActivities = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(25) : null;
            if (darkShadeActivities != null) {
                sDarkShadeActivities.addAll(darkShadeActivities);
            }
        }
        return sDarkShadeActivities;
    }

    public static HashSet<String> getAlwaysLightActivitys() {
        if (sAlwaysLightActivitys.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> alwaysLightActivitys = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(28) : null;
            if (alwaysLightActivitys != null) {
                sAlwaysLightActivitys.addAll(alwaysLightActivitys);
            }
        }
        return sAlwaysLightActivitys;
    }

    public static HashSet<String> getAlwaysDarkActivitys() {
        if (sAlwaysDarkActivitys.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> alwaysDarkActivitys = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(29) : null;
            if (alwaysDarkActivitys != null) {
                sAlwaysDarkActivitys.addAll(alwaysDarkActivitys);
            }
        }
        return sAlwaysDarkActivitys;
    }

    public static HashSet<String> getAlwaysNeedApplyInsetsActivitys() {
        if (sAlwaysNeedApplyInsetsActivitys.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> alwaysNeedApplyInsetsActivitys = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(30) : null;
            if (alwaysNeedApplyInsetsActivitys != null) {
                sAlwaysNeedApplyInsetsActivitys.addAll(alwaysNeedApplyInsetsActivitys);
            }
        }
        return sAlwaysNeedApplyInsetsActivitys;
    }

    public static HashSet<String> getFreeformGameList() {
        if (sFreeformGameList.isEmpty()) {
            AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
            List<String> freeformLandscapeGameList = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(27) : null;
            if (freeformLandscapeGameList != null) {
                sFreeformGameList.addAll(freeformLandscapeGameList);
            }
        }
        return sFreeformGameList;
    }

    public static boolean isVivoFreeFormSupportsApp(String packageName) {
        AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
        if (vivoFreeformManager == null) {
            return false;
        }
        boolean isSupportVivoFreeform = vivoFreeformManager.isVivoFreeFormSupportsApp(packageName);
        return isSupportVivoFreeform;
    }

    public static HashSet<String> getSpecialList(int type) {
        HashSet<String> hashSet = new HashSet<>();
        AbsVivoFreeformManager vivoFreeformManager = VivoFrameworkFactory.getFrameworkFactoryImpl() != null ? VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager() : null;
        List<String> list = vivoFreeformManager != null ? vivoFreeformManager.getVivoFreeformConfigList(type) : null;
        if (list != null) {
            hashSet.addAll(list);
        }
        return hashSet;
    }

    public static int getIndicatorBgRes(boolean isPadDevice, boolean isFos14) {
        if (isPadDevice) {
            return 50464888;
        }
        return isFos14 ? 50464878 : 50464893;
    }

    public static int getLightIndicatorBgRes(boolean isPadDevice, boolean isFos14) {
        if (isPadDevice) {
            return 50464881;
        }
        return isFos14 ? 50464880 : 50464882;
    }

    public static int getPressedIndicatorBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464891 : 50464892;
    }

    public static int getLightPressedIndicatorBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464889 : 50464890;
    }

    public static int getNotFocusIndicatorBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464885 : 50464886;
    }

    public static int getLightNotFocusIndicatorBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464883 : 50464884;
    }

    public static int getMaxmizeBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464897 : 50464899;
    }

    public static int getLightMaxmizeBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464895 : 50464896;
    }

    public static int getMimimizeBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464904 : 50464906;
    }

    public static int getLightMinimizeBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464902 : 50464903;
    }

    public static int getCloseBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464856 : 50464858;
    }

    public static int getLightCloseBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464853 : 50464854;
    }

    public static int getPortraitSplitBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464911 : 50464910;
    }

    public static int getLightPortraitSplitBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464909 : 50464908;
    }

    public static int getHorizontalSplitBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464874 : 50464873;
    }

    public static int getLightHorizontalSplitBgRes(boolean isPadDevice) {
        return isPadDevice ? 50464872 : 50464871;
    }

    public static boolean isMaximizeTransition(int type) {
        return type >= 1503 && type <= 1505;
    }

    public static boolean isFreeFormToSplitTransition(int type) {
        return type == 1103;
    }

    public static boolean isSwitchMiniFreeformToFreeformType(int operationType) {
        if (operationType >= 1 && operationType <= 20) {
            return true;
        }
        return false;
    }

    public static boolean isSwitchFreeformToMiniFreeformType(int operationType) {
        if (operationType >= 21 && operationType <= 40) {
            return true;
        }
        return false;
    }

    public static boolean IS_FOS14() {
        return IS_OVERSEAS && ROM_VERSION >= 5.0f;
    }

    public static boolean isOS5_0() {
        return ROM_VERSION >= 15.0f;
    }

    public static boolean isFos15() {
        return IS_OVERSEAS && ROM_VERSION >= 6.0f;
    }

    public static boolean IS_FOLD_SECONDARY(String uniqueDisplayId) {
        return IS_FOLD_SCREEN_DEVICE && "local:secondary".equals(uniqueDisplayId);
    }

    public static boolean isFreeformMiniLauncherActivity(String className) {
        return FREEFORM_MINI_LAUNCHER_CLASS_NAME.equals(className) || FREEFORM_MINI_LAUNCHER_EDIT_APP_LIST_CLASS_NAME.equals(className);
    }

    public static boolean isComponentShortStringEquals(ComponentName componentName, String activityName) {
        if (componentName != null && activityName != null) {
            return activityName.equals(componentName.flattenToShortString());
        }
        return false;
    }

    public static int getCurrentUserIdForFreeform() {
        try {
            return ActivityManager.getCurrentUser();
        } catch (Exception e) {
            int userid = UserHandle.myUserId();
            VLog.d(TAG, "Do not have permission to: query user-" + userid + " for freeform.");
            return userid;
        }
    }

    public static boolean isImeShowing(Context context) {
        ContentResolver contentResolver;
        if (context == null) {
            contentResolver = null;
        } else {
            try {
                contentResolver = context.getContentResolver();
            } catch (Exception e) {
                VLog.e(TAG, "isImeShowing " + e);
            }
        }
        if (contentResolver != null) {
            int contextUserId = contentResolver.getUserId();
            int userId = getCurrentUserIdForFreeform();
            if (contextUserId == 999 || contextUserId == 666) {
                userId = 0;
            }
            boolean imeShow = Settings.System.getIntForUser(contentResolver, "input_method_state", 0, userId) == 1;
            if (imeShow) {
                return true;
            }
            return Settings.System.getIntForUser(contentResolver, "secure_input_method_state", 0, userId) == 1;
        }
        return false;
    }

    public static boolean isSimpleMode(Context ctx) {
        if (IS_OVERSEAS || ctx == null || ctx.getContentResolver() == null || IS_TABLET) {
            return false;
        }
        try {
            int userId = ctx.getContentResolver().getUserId();
            if (userId == 666) {
                return isSimpleMode(ctx, 0);
            }
            return Settings.System.getInt(ctx.getContentResolver(), VIVO_SETTINGS_FREEFORM_SIMPLE_MODE, 0) == 1;
        } catch (Exception e) {
            VLog.e(TAG, "isSimpleMode " + e);
            return false;
        }
    }

    public static boolean isSimpleMode(Context ctx, int userId) {
        if (IS_OVERSEAS || ctx == null || ctx.getContentResolver() == null || IS_TABLET) {
            return false;
        }
        try {
            return Settings.System.getIntForUser(ctx.getContentResolver(), VIVO_SETTINGS_FREEFORM_SIMPLE_MODE, 0, userId) == 1;
        } catch (Exception e) {
            VLog.e(TAG, "isSimpleMode " + e);
            return false;
        }
    }

    public static boolean isSupportGestureMode() {
        if (IS_OVERSEAS || IS_TABLET) {
            return false;
        }
        return true;
    }

    public static boolean isGestureMode(Context ctx) {
        if (!isSupportGestureMode() || ctx == null || ctx.getContentResolver() == null) {
            return false;
        }
        try {
            int userId = ctx.getContentResolver().getUserId();
            if (userId == 666) {
                return isGestureMode(ctx, 0);
            }
            return Settings.System.getInt(ctx.getContentResolver(), VIVO_SETTINGS_FREEFORM_GESTURE_MODE, 0) == 1;
        } catch (Exception e) {
            VLog.e(TAG, "isGestureMode " + e);
            return false;
        }
    }

    public static boolean isGestureMode(Context ctx, int userId) {
        if (!isSupportGestureMode() || ctx == null || ctx.getContentResolver() == null) {
            return false;
        }
        try {
            return Settings.System.getIntForUser(ctx.getContentResolver(), VIVO_SETTINGS_FREEFORM_GESTURE_MODE, 0, userId) == 1;
        } catch (Exception e) {
            VLog.e(TAG, "isGestureMode " + e);
            return false;
        }
    }

    public static boolean notAddNavInsetsForSpecial(String packageName, String activityName, boolean isChildWindow, boolean isApplicationType) {
        if (TextUtils.isEmpty(packageName) || !LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_PACKAGES.contains(packageName)) {
            return isChildWindow ? !TextUtils.isEmpty(activityName) && LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_CHILD_WINDOW.contains(activityName) : isApplicationType ? !TextUtils.isEmpty(activityName) && LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_APPLICATION_WINDOW.contains(activityName) : !TextUtils.isEmpty(activityName) && LIST_VIVOFREEFORM_NOT_ADD_NAV_INSETS_ACTIVITIES.contains(activityName);
        }
        return true;
    }

    public static void setG2CornerRadius(SurfaceControl.Transaction t, SurfaceControl sc, float radius) {
        if (IS_SUPPORT_G2CORNER) {
            t.setCornerRadius(sc, radius, true);
        } else {
            t.setCornerRadius(sc, radius);
        }
    }
}
