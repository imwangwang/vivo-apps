package vivo.util;

import android.app.ActivityThread;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.media.MediaMetrics;
import android.os.Build;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.BrowserContract;
import android.system.ErrnoException;
import android.system.Os;
import android.widget.TextView;
import com.android.internal.content.NativeLibraryHelper;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.util.ArrayList;
import java.util.IllegalFormatConversionException;
import java.util.List;

/* loaded from: classes5.dex */
public final class CastLog {
    public static boolean DEBUG = false;
    public static final boolean DEBUG_ALL;
    private static final List<String> DEBUG_TEXT_LIST;
    public static boolean IS_DRAW_LOG_DEBUG = false;
    public static boolean IS_FONT_BOOT_LOG_OPEN = false;
    public static boolean IS_FONT_COLD_LOG_OPEN = false;
    public static boolean IS_FONT_PROC_DEBUG = false;
    public static boolean IS_ORIGINAL_DEBUG = false;
    public static boolean IS_WIFI_LOG_DISABLED = false;
    public static final List<String> OPSZ_APP_BLACKLIST;
    public static final String ORIGIN_FONT = "/system/fonts/Roboto-Regular.ttf";
    public static final List<String> SPECIAL_APP_LIST;
    public static final String TAG_AI = "AI_Agent";
    private static final String TAG_PREFIX = "VD_";
    public static final String VIVO_FONT = "/system/fonts/DroidSansFallbackBBK.ttf";
    private static boolean mLastMyanmarLocale;
    public static final String[] restartPkgs;
    public static final String[] stopPkgs;
    public static final String[] whiteList;
    private static final boolean IS_ENG = Build.TYPE.equals("eng");
    private static boolean IS_LOG_CTRL_OPEN = SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);

    static {
        DEBUG_ALL = SystemProperties.getBoolean("debug.vivocast.log", false) || SystemProperties.getBoolean("persist.vivocast.log", false);
        DEBUG = DEBUG_ALL;
        SPECIAL_APP_LIST = new ArrayList<String>() { // from class: vivo.util.CastLog.1
            {
                add("com.android.settings");
                add("com.android.systemui");
                add("com.bbk.launcher2");
                add("com.android.launcher3");
            }
        };
        OPSZ_APP_BLACKLIST = new ArrayList<String>() { // from class: vivo.util.CastLog.2
            {
                add("com.tencent.zebra");
            }
        };
        DEBUG_TEXT_LIST = new ArrayList<String>() { // from class: vivo.util.CastLog.3
            {
                add("test_string");
            }
        };
        IS_DRAW_LOG_DEBUG = false;
        IS_FONT_PROC_DEBUG = false;
        IS_FONT_COLD_LOG_OPEN = false;
        IS_FONT_BOOT_LOG_OPEN = SystemProperties.get("persist.vivo.font_bootlog", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        IS_ORIGINAL_DEBUG = SystemProperties.get("debug.original.codes", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        IS_WIFI_LOG_DISABLED = SystemProperties.getBoolean("persist.vivo.wifi.debugpanel.show", false);
        whiteList = new String[]{"org.ironrabbit.bhoboard", "com.vlife.vivo.wallpaper", "com.idddx.lwp.vivo", "com.vivo.bsptest", "com.vivo.monkeytest", "com.vivo.apitest", "com.test.daemon", "inputmethod", "softkeyboard", "keyboard", "com.baidu.input", "com.tencent.qqpinyin", "com.redteamobile.virtual.softsim", "com.bbk.theme", "com.vivo.ai.ime", "cn.kuwo.player", "com.kugou.android", "com.tencent.qqmusic", "com.netease.cloudmusic", "com.android.demo"};
        stopPkgs = new String[]{"com.android.email", "com.vivo.email", "com.bbk.account", BrowserContract.AUTHORITY, "com.vivo.browser", "com.android.BBKPhoneInstructions", "com.android.filemanager", "com.vivo.ewarranty", "com.android.settings", "com.bbk.iqoo.appanalysis", "com.chaozh.iReader", "com.bbk.appstore", "com.bbk.iqoo.logsystem", "com.vivo.msgpush", "com.vivo.space", "com.vivo.game", "com.bbk.VoiceAssistant", "com.bbk.cloud", "com.vivo.Tips", "com.android.htmlviewer", "com.vivo.wallet"};
        restartPkgs = new String[]{"com.bbk.scene.indoor", "com.vivo.simplelauncher", "com.bbk.scene.tech", "com.bbk.scene.interstellar", "com.viber.voip"};
        mLastMyanmarLocale = false;
    }

    public static void updateCastConfig() {
        IS_LOG_CTRL_OPEN = SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    }

    public static void v(String tag, String msg) {
        if (IS_ENG || IS_LOG_CTRL_OPEN || DEBUG) {
            VLog.v(TAG_PREFIX + tag, msg);
        }
    }

    public static void d(String tag, String msg) {
        if (IS_ENG || IS_LOG_CTRL_OPEN || DEBUG) {
            VLog.d(TAG_PREFIX + tag, msg);
        }
    }

    public static void i(String tag, String msg) {
        VLog.i(TAG_PREFIX + tag, msg);
    }

    public static void w(String tag, String msg) {
        VLog.w(TAG_PREFIX + tag, msg);
    }

    public static void w(String tag, String msg, Throwable t) {
        VLog.w(TAG_PREFIX + tag, msg, t);
    }

    public static void e(String tag, String msg) {
        VLog.e(TAG_PREFIX + tag, msg);
    }

    public static void e(String tag, String msg, Throwable t) {
        VLog.e(TAG_PREFIX + tag, msg, t);
    }

    public static void V(String tag, String msg) {
        if (IS_ENG || IS_LOG_CTRL_OPEN || DEBUG) {
            VSlog.v(TAG_PREFIX + tag, msg);
        }
    }

    public static void D(String tag, String msg) {
        if (IS_ENG || IS_LOG_CTRL_OPEN || DEBUG) {
            VSlog.d(TAG_PREFIX + tag, msg);
        }
    }

    public static void I(String tag, String msg) {
        VSlog.i(TAG_PREFIX + tag, msg);
    }

    public static void W(String tag, String msg) {
        VSlog.w(TAG_PREFIX + tag, msg);
    }

    public static void W(String tag, String msg, Throwable t) {
        VSlog.w(TAG_PREFIX + tag, msg, t);
    }

    public static void E(String tag, String msg) {
        VSlog.e(TAG_PREFIX + tag, msg);
    }

    public static void E(String tag, String msg, Throwable t) {
        VSlog.e(TAG_PREFIX + tag, msg, t);
    }

    public static void format(String tag, String messageString, Object... args) {
        String message = null;
        try {
            message = String.format(messageString, args);
        } catch (IllegalFormatConversionException ex) {
            VSlog.w(tag, "Invalid format string.", ex);
        }
        if (IS_ENG || IS_LOG_CTRL_OPEN || DEBUG) {
            VSlog.d(TAG_PREFIX + tag, message);
        }
    }

    public static boolean logTimeInterval(TextView tx) {
        if (IS_DRAW_LOG_DEBUG) {
            return true;
        }
        if (tx.sLastPrintTime == -1) {
            tx.sLastPrintTime = SystemClock.elapsedRealtime();
            return true;
        }
        if (SystemClock.elapsedRealtime() - tx.sLastPrintTime > 500) {
            tx.sLastPrintTime = SystemClock.elapsedRealtime();
            return true;
        }
        return false;
    }

    public static void updateProcFontLog() {
        IS_DRAW_LOG_DEBUG = SystemProperties.get("debug.proc.font_drawlog", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        IS_FONT_PROC_DEBUG = SystemProperties.get("debug.proc.font_log", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        d("VTF", ActivityThread.currentProcessName() + " updateFontLog: " + IS_FONT_PROC_DEBUG);
    }

    public static void updateFontDebugLog() {
        IS_FONT_COLD_LOG_OPEN = IS_LOG_CTRL_OPEN && SystemProperties.get("persist.vivo.font_coldlog", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
        if (IS_FONT_COLD_LOG_OPEN) {
            IS_DRAW_LOG_DEBUG = SystemProperties.get("debug.proc.font_drawlog", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
            IS_FONT_PROC_DEBUG = SystemProperties.get("debug.proc.font_log", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
            d("VTF", "updateFontDebugLog: " + IS_FONT_PROC_DEBUG + " , " + IS_DRAW_LOG_DEBUG);
        }
    }

    public static boolean isOpszDisabled() {
        return OPSZ_APP_BLACKLIST.contains(ActivityThread.currentProcessName());
    }

    public static boolean isSpecProc() {
        return IS_FONT_PROC_DEBUG || isBootDebug() || (!IS_WIFI_LOG_DISABLED && ActivityThread.isSystem()) || "com.android.demo".equals(ActivityThread.currentProcessName());
    }

    public static boolean isBootDebug() {
        if (IS_FONT_BOOT_LOG_OPEN) {
            return ActivityThread.isSystem() || SPECIAL_APP_LIST.contains(ActivityThread.currentProcessName());
        }
        return false;
    }

    public static boolean isSpecLogAll() {
        return isSpecProc() && IS_DRAW_LOG_DEBUG;
    }

    public static boolean isSpecText(CharSequence text) {
        if (text == null) {
            return false;
        }
        if (text != null) {
            return true;
        }
        for (String str : DEBUG_TEXT_LIST) {
            if (text != null && text.toString().contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean needKillOrRestartProcess(String pkgName) {
        if (restartPkgs == null || pkgName == null) {
            return false;
        }
        for (String pkg : restartPkgs) {
            if (pkgName.compareTo(pkg) == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean needForceStop(Context context, String pkgName) {
        if (pkgName == null) {
            return false;
        }
        if (isSystemApp(context.getPackageManager(), pkgName)) {
            if (stopPkgs == null) {
                return false;
            }
            for (String pkg : stopPkgs) {
                if (pkgName.compareTo(pkg) == 0) {
                    return true;
                }
            }
            return false;
        }
        if (whiteList == null) {
            return true;
        }
        for (String pkg2 : whiteList) {
            if (pkgName.contains(pkg2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSystemApp(PackageManager pm, String packageName) {
        int appFlags = 0;
        try {
            appFlags = pm.getApplicationInfo(packageName, 0).flags;
        } catch (Exception e) {
        }
        if ((appFlags & 1) == 0) {
            return false;
        }
        return true;
    }

    public static void symlinkForFontXML() throws ErrnoException {
        String targetFile;
        try {
            String fontLink = Os.readlink("/data/vfonts/VivoFont.ttf");
            if (ORIGIN_FONT.equals(fontLink) || VIVO_FONT.equals(fontLink)) {
                targetFile = "/system/etc/fonts_default.xml";
            } else {
                targetFile = "/system/etc/fonts_online.xml";
            }
            File xmlLink = new File("/data/vfonts/fonts.xml");
            xmlLink.delete();
            Os.symlink(targetFile, "/data/vfonts/fonts.xml");
        } catch (Exception e) {
            w("VTF", "Failed link: ", e);
        }
    }

    public static void setLastMyanmarLocale(boolean myanmar) {
        D("VTF", "setLastMyanmarLocale: " + myanmar);
        mLastMyanmarLocale = myanmar;
    }

    public static boolean symlinkMyanmarLocale(String country, String language, boolean initLocale) throws ErrnoException {
        D("VTF", "symlinkMyanmarLocale : " + country + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + language + " ,initLocale = " + initLocale + " ,lastMyanmarLocale = " + mLastMyanmarLocale);
        if (!language.isEmpty() && !country.isEmpty() && "ZG".equals(country) && ("my".equals(language) || "en".equals(language))) {
            mLastMyanmarLocale = true;
            try {
                String fontLink = Os.readlink("/data/vfonts/VivoFont.ttf");
                D("VTF", "currentLinkG: " + fontLink);
                if (fontLink != null && !"/system/fonts/Padauk.ttf".equals(fontLink)) {
                    File fontFile = new File("/data/vfonts/VivoFont.ttf");
                    fontFile.delete();
                    Os.symlink("/system/fonts/Padauk.ttf", "/data/vfonts/VivoFont.ttf");
                    D("VTF", "symLink finished: " + Os.readlink("/data/vfonts/VivoFont.ttf"));
                    return true;
                }
            } catch (Exception e) {
                W("VTF", "failed link: " + e.getMessage());
                e.printStackTrace();
            }
        } else if (mLastMyanmarLocale) {
            mLastMyanmarLocale = false;
            try {
                String fontLink2 = Os.readlink("/data/vfonts/VivoFont.ttf");
                D("VTF", "currentLinkN: " + fontLink2);
                if (fontLink2 != null && "/system/fonts/Padauk.ttf".equals(fontLink2)) {
                    File fontFile2 = new File("/data/vfonts/VivoFont.ttf");
                    fontFile2.delete();
                    Os.symlink(Typeface.INITIAL_DEFAULT_FONT, "/data/vfonts/VivoFont.ttf");
                    D("VTF", "symLink finished: " + Os.readlink("/data/vfonts/VivoFont.ttf"));
                    return true;
                }
            } catch (Exception e2) {
                W("VTF", "failed link: " + e2.getMessage());
                e2.printStackTrace();
            }
        }
        return false;
    }
}
