package android.widget;

import android.os.FtBuild;
import android.os.SystemProperties;
import android.util.FtDeviceInfo;

/* loaded from: classes4.dex */
public interface IVigourTierConfig {
    public static final boolean CLIPBOARD_PRIVACY_ENABLE;
    public static final boolean CLIPBOARD_VOS_2_1;
    public static final boolean OS2_FLOATINGTOOLBAR;
    public static final boolean OS_2_0 = true;
    public static final boolean OVER_FOS_11 = true;
    public static final boolean PAD_OS_3_0;
    public static final boolean RESOURCES_DEBUG;
    public static final boolean SECURITY_PROTECT_2_5;
    public static final boolean SHARE_GOV_CUSTOM;
    public static final boolean SUPER_CLIPBOARD;
    public static final boolean S_FOS;
    public static final boolean S_FOS_4_1;
    public static final boolean S_FOS_5_1;
    public static final boolean S_FOS_EDITOR = true;
    public static final boolean VIGOUR_TIER1_GLOBAL_THEME;
    public static final boolean VIGOUR_OVER_SEAS_OS = SystemProperties.getBoolean("persist.vigour.common_widget_enable", "vos".equals(SystemProperties.get("ro.vivo.os.name", "unknown").toLowerCase()));
    public static final boolean OVER_SEAS_OS_TIER = SystemProperties.getBoolean("persist.vigour.global_theme_enable", "vos".equals(SystemProperties.get("ro.vivo.os.name", "unknown").toLowerCase()));
    public static final boolean VIGOUR_OVER_SEAS_VOS2 = "vos".equals(FtBuild.getOsName());
    public static final boolean VIGOUR_OVER_OS11 = "Funtouch".equals(FtBuild.getOsName());
    public static final boolean DEBUG_CONTEXT_MENU_UI = SystemProperties.getBoolean("persist.vigour.context_menu_ui", false);
    public static final boolean VOS = "vos".equals(FtBuild.getOsName());

    static {
        VIGOUR_TIER1_GLOBAL_THEME = SystemProperties.getBoolean("persist.vigour.global_theme_disable", FtBuild.getTierLevel() == 1);
        RESOURCES_DEBUG = SystemProperties.getBoolean("persist.vigour.resources_debug", false);
        CLIPBOARD_VOS_2_1 = "vos".equals(FtBuild.getOsName());
        SECURITY_PROTECT_2_5 = "vos".equals(FtBuild.getOsName());
        CLIPBOARD_PRIVACY_ENABLE = "Funtouch".equals(FtBuild.getOsName());
        SHARE_GOV_CUSTOM = "Funtouch".equals(FtBuild.getOsName());
        OS2_FLOATINGTOOLBAR = !"tablet".equals(FtDeviceInfo.getDeviceType()) && "Funtouch".equals(FtBuild.getOsName());
        SUPER_CLIPBOARD = "Funtouch".equals(FtBuild.getOsName());
        PAD_OS_3_0 = "tablet".equals(FtDeviceInfo.getDeviceType()) & "Funtouch".equals(FtBuild.getOsName());
        S_FOS = "Funtouch".equals(FtBuild.getOsName());
        S_FOS_4_1 = "Funtouch".equals(FtBuild.getOsName()) & (FtBuild.getRomVersion() > 14.0f);
        S_FOS_5_1 = "Funtouch".equals(FtBuild.getOsName()) & (FtBuild.getRomVersion() > 15.0f);
    }
}
