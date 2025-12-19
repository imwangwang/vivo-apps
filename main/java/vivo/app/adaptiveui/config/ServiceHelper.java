package vivo.app.adaptiveui.config;

import android.os.IBinder;
import android.os.ServiceManager;
import com.vivo.content.VivoContext;
import java.util.List;
import java.util.Map;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AdaptiveChangeListener;
import vivo.app.adaptiveui.manager.AdaptiveDeviceInfo;
import vivo.app.adaptiveui.manager.AppConfig;
import vivo.app.adaptiveui.manager.IAdaptiveUiService;

/* loaded from: classes5.dex */
public class ServiceHelper {
    private static IAdaptiveUiService mAdaptiveUiService;

    static {
        mAdaptiveUiService = null;
        IBinder binder = ServiceManager.getService(VivoContext.ADAPTIVE_UI_SERVICE);
        if (binder == null) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugConfig("can't get AdaptiveUiService");
                return;
            }
            return;
        }
        mAdaptiveUiService = IAdaptiveUiService.Stub.asInterface(binder);
    }

    public static boolean isAppEnabledAdaptive(String pkgName) {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.isAppEnabledAdaptive(pkgName);
            } catch (Exception e) {
                DebugConfig.printConfig("isAppEnabledAdaptive error, " + e);
                return false;
            }
        }
        return false;
    }

    public static AppConfig getAppConfig(String pkgName) {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getAppConfig(pkgName);
            } catch (Exception e) {
                DebugConfig.printConfig("getEnableState error, " + e);
                return null;
            }
        }
        return null;
    }

    public static void registerAdaptiveChangedListener(AdaptiveChangeListener listener) {
        if (mAdaptiveUiService != null) {
            try {
                mAdaptiveUiService.registerAdaptiveChangedListener(listener);
            } catch (Exception e) {
                DebugConfig.printConfig("registerAdaptiveChangedListener error, " + e);
            }
        }
    }

    public static Map<String, Boolean> getDisplayedAdaptiveMap() {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getDisplayedAdaptiveMap();
            } catch (Exception e) {
                DebugConfig.printConfig("getDisplayedAdaptiveMap error, " + e);
                return null;
            }
        }
        return null;
    }

    public static boolean updateDisplayedAdaptiveMap(String name, boolean isEnabled) {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.updateDisplayedAdaptiveMap(name, isEnabled);
            } catch (Exception e) {
                DebugConfig.printConfig("updateDisplayedAdaptiveMap error, " + e);
                return false;
            }
        }
        return false;
    }

    public static String getWebViewEvaluateString() {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getWebViewEvaluateString();
            } catch (Exception e) {
                DebugConfig.printConfig("getWebViewEvaluateString error, " + e);
                return null;
            }
        }
        return null;
    }

    public static Map<String, ActivityConfig> getAppActivityConfig(String pkgName) {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getAppActivityConfig(pkgName);
            } catch (Exception e) {
                DebugConfig.printConfig("getAppActivityConfig error, " + e);
                return null;
            }
        }
        return null;
    }

    public static void processCrashEvent(String pkgName, String exceptionMessage, String stackTrace) {
        if (mAdaptiveUiService != null) {
            try {
                mAdaptiveUiService.processCrashEvent(pkgName, exceptionMessage, stackTrace);
            } catch (Exception e) {
                DebugConfig.printConfig("processCrashEvent error, " + e);
            }
        }
    }

    public static String getPluginPath() {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getPluginPath();
            } catch (Exception e) {
                DebugConfig.printConfig("getPluginPath error, " + e);
                return null;
            }
        }
        return null;
    }

    public static AdaptiveDeviceInfo getDeviceInfo(String pkgName) {
        if (mAdaptiveUiService != null) {
            try {
                return mAdaptiveUiService.getDeviceInfo(pkgName);
            } catch (Exception e) {
                DebugConfig.printConfig("getDeviceInfo error, " + e);
                return null;
            }
        }
        return null;
    }

    public static void reportPluginException(String message) {
        if (mAdaptiveUiService != null) {
            try {
                mAdaptiveUiService.addExceptionList(message);
            } catch (Exception e) {
                DebugConfig.printConfig("addAppExceptionInfo error, " + e);
            }
        }
    }

    public static void updateExecuteState(List<String> configs, String pkgName, String activityName) {
        if (mAdaptiveUiService != null) {
            try {
                mAdaptiveUiService.updateExecuteState(configs, pkgName, activityName);
            } catch (Exception e) {
                DebugConfig.printConfig("updateExecuteState error, " + e);
            }
        }
    }
}
