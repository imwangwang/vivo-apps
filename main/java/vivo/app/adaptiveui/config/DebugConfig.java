package vivo.app.adaptiveui.config;

import android.os.SystemProperties;
import com.vivo.common.utils.VLog;

/* loaded from: classes5.dex */
public class DebugConfig {
    public static boolean ENABLE_DEBUG = SystemProperties.getBoolean("debug.adaptiveui.enableDebug", false);
    public static boolean ENABLE_LOG = SystemProperties.getBoolean("debug.adaptiveui.enableLog", false);
    private static final String TAG_CONFIG = "AdaptiveUI_Config";
    private static final String TAG_IMAGE = "AdaptiveUI_Image";
    private static final String TAG_TRAVERSALS = "AdaptiveUI_Traversals";
    private static final String TAG_UTILS = "AdaptiveUI_Utils";
    private static final String TAG_WEBVIEW = "AdaptiveUI_WebView";

    public static void printConfig(String log) {
        VLog.d(TAG_CONFIG, log);
    }

    public static void debugConfig(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_CONFIG, log);
        }
    }

    public static void debugConfigTrace(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_CONFIG, log, new Throwable());
        }
    }

    public static void printUtils(String log) {
        VLog.d(TAG_UTILS, log);
    }

    public static void debugUtils(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_UTILS, log);
        }
    }

    public static void debugUtilsTrace(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_UTILS, log, new Throwable());
        }
    }

    public static void printImages(String log) {
        VLog.d(TAG_IMAGE, log);
    }

    public static void debugImages(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_IMAGE, log);
        }
    }

    public static void debugImagesTrace(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_IMAGE, log, new Throwable());
        }
    }

    public static void printWebView(String log) {
        VLog.d(TAG_WEBVIEW, log);
    }

    public static void debugWebView(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_WEBVIEW, log);
        }
    }

    public static void debugWebViewTrace(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_WEBVIEW, log, new Throwable());
        }
    }

    public static void printTraversals(String log) {
        VLog.d(TAG_TRAVERSALS, log);
    }

    public static void debugTraversals(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_TRAVERSALS, log);
        }
    }

    public static void debugTraversalsTrace(String log) {
        if (ENABLE_LOG) {
            VLog.d(TAG_TRAVERSALS, log, new Throwable());
        }
    }
}
