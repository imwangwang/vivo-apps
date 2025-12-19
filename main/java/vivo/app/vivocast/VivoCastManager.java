package vivo.app.vivocast;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.ServiceManager;
import android.util.FtDeviceInfo;
import android.view.InputEvent;
import android.view.inputmethod.CursorAnchorInfo;
import com.vivo.content.VivoContext;
import java.util.ArrayList;
import java.util.List;
import vivo.app.vivocast.IVivoCastManager;
import vivo.util.CastLog;

/* loaded from: classes5.dex */
public class VivoCastManager {
    public static final String ACCESS_VIVO_CAST_DISPLAY = "com.vivo.permission.ACCESS_VIVO_CAST_DISPLAY";
    public static final String ACTION_ACCESSORY_UPDATED = "vivo.hardware.usb.action.USB_ACCESSORY_UPDATED";
    public static final int ACTIVITY_DISPLAY_CHANGED = 4;
    public static final int ACTIVITY_STATE_DIED = 3;
    public static final int ACTIVITY_STATE_FINISHED = 2;
    public static final int ACTIVITY_STATE_PAUSED = 1;
    public static final int ACTIVITY_STATE_RESUMED = 0;
    public static final int CALLBACK_TYPE_ACTIVITY_RELAUNCH = 0;
    public static final int CALLBACK_TYPE_ACTIVITY_STOPPED = 8;
    public static final int CALLBACK_TYPE_DISPLAY_CHANGE_TRANSITION_FINISHED = 6;
    public static final int CALLBACK_TYPE_SECURE = 7;
    public static final int CALLBACK_TYPE_STATUS_BAR_APPEARANCE = 9;
    public static final String CAR_IME_ID = "com.sohu.inputmethod.sogou.vivocar/com.sohu.inputmethod.sogou.tv.SogouIME";
    public static final int DISPLAY_FIRST_ID = 90000;
    public static final int DISPLAY_MAX_SIZE = 10;
    public static final int FLIP_STATE_CHANGE_BEGIN = 0;
    public static final int FLIP_STATE_CHANGE_END = 1;
    public static final int INJECT_RESULT_ANIMATING = 0;
    public static final int INJECT_RESULT_FAILED = -1;
    public static final int INJECT_RESULT_OK = 1;
    public static final String KEY_ACCESSIBILITY_DISPLAY_ID = "accessibility_display_id";
    public static final boolean SUPPORT_VIVO_DISPLAY = true;
    public static final int SURFACE_FLINGER_TRANSACTION_MEETING_ID = 90001;
    private static final String TAG = "CastManager";
    public static final long VIVO_ADJUST_MIRRORING_SURFACE_DISPLAY = 68719476736L;
    public static final int VIVO_ALLOW_MOVE_DISPLAY = 2;
    public static final int VIVO_ASSIGN_APP_DPI_DISPLAY = 16384;
    public static final long VIVO_BAL_EXEMPT_DISPLAY = 137438953472L;
    public static final int VIVO_CAST_EXCLUDE_FROM_RECENT_TASK_DISPLAY = 1024;
    public static final int VIVO_COMMON_DISPLAY = 1;
    public static final int VIVO_CONFIG_CAR_ACCESSORY = 2;
    public static final int VIVO_CONFIG_CAR_ADB_SHELL = 6;
    public static final int VIVO_CONFIG_CAR_ALLOW_TOAST = 5;
    public static final int VIVO_CONFIG_CAR_AOA = 1;
    public static final int VIVO_CONFIG_CAR_DPI = 10;
    public static final int VIVO_CONFIG_CAR_DPI_RADIO = 17;
    public static final int VIVO_CONFIG_CAR_FOCUS_BLACKLIST = 7;
    public static final int VIVO_CONFIG_CAR_FORBID_TOAST = 4;
    public static final int VIVO_CONFIG_CAR_GAODE_INFO = 16;
    public static final int VIVO_CONFIG_CAR_HIDE_NAV_FORBIDDEN = 11;
    public static final int VIVO_CONFIG_CAR_IME = 8;
    public static final int VIVO_CONFIG_CAR_KILL_PACKAGE = 3;
    public static final int VIVO_CONFIG_CAR_OOM = 0;
    public static final int VIVO_CONFIG_CAR_RELAUNCH_CONFIG = 12;
    public static final int VIVO_CONFIG_CAR_SPLASH = 14;
    public static final int VIVO_CONFIG_CAR_STARTING_ANIM_BLACKLIST = 15;
    public static final int VIVO_CONFIG_CAR_WARM_STARTING_ANIM_BLACKLIST = 18;
    public static final int VIVO_CONFIG_DISPATCH_SENSOR_EVENT = 19;
    public static final int VIVO_CONFIG_MEETING_APPS = 9;
    public static final int VIVO_CONFIG_MEETING_RECORDING_FREEFORM = 1;
    public static final int VIVO_CONFIG_MEETING_RECORDING_INCALL = 4;
    public static final int VIVO_CONFIG_MEETING_RECORDING_NOTIFICATION = 2;
    public static final int VIVO_CONFIG_MEETING_RECORDING_STATUSBAR = 8;
    public static final int VIVO_CUSTOM_ACTION_DISPLAY_CHANGE = 5;
    public static final int VIVO_CUSTOM_ACTION_DRAW = 4;
    public static final int VIVO_CUSTOM_ACTION_INSETS = 0;
    public static final int VIVO_CUSTOM_ACTION_KEYGUARD = 1;
    public static final int VIVO_CUSTOM_ACTION_SURFACE = 3;
    public static final int VIVO_CUSTOM_ACTION_WAKELOCK = 2;
    public static final long VIVO_DISPATCH_SENSOR_EVENT_DISPLAY = 35184372088832L;
    public static final int VIVO_DISPLAY_CAR = 0;
    public static final int VIVO_DISPLAY_CAR_MINI = 2;
    public static final int VIVO_DISPLAY_CAR_MODE = 3;
    public static final int VIVO_DISPLAY_MIRRORCAST = 1;
    public static final int VIVO_DISPLAY_NONE = -1;
    public static final int VIVO_DISPLAY_SLEEP = 1;
    public static final int VIVO_DISPLAY_WAKE = 0;
    public static final int VIVO_FIREWALL_EXEMPT_DISPLAY = 256;
    public static final long VIVO_FLOATING_WINDOW_FOLLOWING_DISPLAY = 17179869184L;
    public static final int VIVO_FORBIT_MOVE_DISPLAY = 4;
    public static final int VIVO_FOREGROUND_REPARENT_DISPLAY = 65536;
    public static final long VIVO_IME_ASSIGNED_DISPLAY = 8589934592L;
    public static final int VIVO_INDEPENDENT_NIGHT_MODE_DISPLAY = 8388608;
    public static final int VIVO_KEEP_QUIET_DISPLAY = 8;
    public static final int VIVO_KEYGUARD_UNLOCKED_DISPLAY = 2097152;
    public static final int VIVO_MULTI_RESOLUTION_DISPLAY = 16;
    public static final int VIVO_NOT_ALWAYS_VISIBLE_DISPLAY = 262144;
    public static final int VIVO_NOT_SHOW_IME = 4194304;
    public static final long VIVO_NOT_SKIP_RELAUNCH_DISPLAY = 34359738368L;
    public static final int VIVO_NOT_VIRTUAL_ZONE = 2;
    public static final int VIVO_NO_DEFERRED_DISPLAY_UPDATE_DISPLAY = 134217728;
    public static final int VIVO_NO_ROTATION_PROJECTION_DISPLAY = 1073741824;
    public static final int VIVO_PIP_FORBIDDEN_DISPLAY = 67108864;
    public static final int VIVO_RECENT_TASK_HIDE_DISPLAY = 512;
    public static final int VIVO_SKIP_WEBVIEW_RES_DISPLAY = 268435456;
    public static final int VIVO_SPECIAL_CAR_DISPLAY = 32;
    public static final int VIVO_SPECIAL_CAR_MINI_DISPLAY = 1048576;
    public static final int VIVO_SPECIAL_CAR_MODE_DISPLAY = 33554432;
    public static final int VIVO_SPECIAL_EASYSHARE_DISPLAY = 4096;
    public static final int VIVO_SPECIAL_MIRROR_DISPLAY = 64;
    public static final int VIVO_SPECIAL_PAD_DISPLAY = 2048;
    public static final int VIVO_SPECIAL_UIPRELOAD_DISPLAY = 128;
    public static final int VIVO_SPECIFIC_STATUS_BAR_HEIGHT_DISPLAY = 524288;
    public static final int VIVO_STARTUP_PHASE_DRAWED = 100;
    public static final int VIVO_STARTUP_PHASE_VISIBLE = 200;
    public static final String VIVO_SYNC_SOFTBOARD = "soft_keyboard";
    public static final int VIVO_TARGET_DEFAULT_DISPLAY = 32768;
    public static final int VIVO_TRANSITION_INDEPENDENT_DISPLAY = 8192;
    public static final int VIVO_UNSIGNED_APP_INVISIBLE_DISPLAY = 16777216;
    public static final int VIVO_VIRTUAL_APP_ZONE = 0;
    public static final int VIVO_VIRTUAL_BAR_ZONE = 1;
    public static final int VIVO_VIRTUAL_NULL = -1;
    public static final int VIVO_WFD_CAST_DISPLAY = 536870912;
    public static String WFD_CAST_NAME;
    public static String WFD_CAST_PACKAGE;
    private Context mContext;
    private static volatile IVivoCastManager sService = null;
    private static boolean sIsFlip = "flip".equals(FtDeviceInfo.getDeviceType());
    static DisplayStateProvider mDisplayStateProvider = null;
    private static ArrayList<Integer> mSpecialMeetingIds = null;

    public interface DisplayStateProvider {
        long getFlags(int i);

        boolean isAnyDisplayRunning();

        boolean isDisplayRunning(int i);
    }

    public VivoCastManager(Context context) {
        this.mContext = context;
        sService = getService();
        CastLog.D(TAG, "VivoCastManager svc: " + sService);
    }

    public static IVivoCastManager getService() {
        if (sService != null) {
            return sService;
        }
        IBinder b = ServiceManager.getService(VivoContext.VIVO_CAST_SERVICE);
        if (b == null) {
            CastLog.E(TAG, "getService failed!");
            return null;
        }
        sService = IVivoCastManager.Stub.asInterface(b);
        return sService;
    }

    public int getSDKVersion() {
        try {
            return sService.getSDKVersion();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public IBinder getWmShellInterface() {
        try {
            return sService.getWmShellInterface();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean supportFeature(String name) {
        try {
            return sService.supportFeature(name);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setFeature(String name, boolean enable) {
        try {
            sService.setFeature(name, enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void boostStartingAnim(boolean enable) {
        try {
            sService.boostStartingAnim(enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean deleteSplash(String packageName) {
        try {
            return sService.deleteSplash(packageName);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setCastConfigs(int type, List<String> config) {
        try {
            sService.setCastConfigs(type, config);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setCustomConfig(Bundle config) {
        try {
            sService.setCustomConfig(config);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int registerVirtualDisplayInfo(String pkg, String name, int flags) {
        return registerDisplayInfo(pkg, name, flags);
    }

    public int registerDisplayInfo(String pkg, String name, long flags) {
        try {
            return sService.registerDisplayInfo(pkg, name, flags);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setFrameRate(int displayId, int rate) {
        try {
            sService.setFrameRate(displayId, rate);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setFilterLayers(int displayId, List<String> layers) {
        try {
            sService.setFilterLayers(displayId, layers);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPrivacyProtectionL(int displayId, List<String> layers) {
        try {
            sService.setPrivacyProtectionL(displayId, layers);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setSupportApps(int displayId, List<String> apps) {
        try {
            sService.setSupportApps(displayId, apps);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void acquireSpecTokenForDisplay(int displayId, boolean acquire) {
        try {
            sService.acquireSpecTokenForDisplay(displayId, acquire);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean moveAppToDisplay(int targetId, int sourceId, boolean onTop, String pkg) {
        try {
            return sService.moveAppToDisplay(targetId, sourceId, onTop, pkg);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ComponentName getForegroundApp(int displayId) {
        try {
            return sService.getForegroundApp(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Bitmap captureDisplay(int displayId) {
        try {
            return sService.captureDisplay(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setRequestOrientation(int displayId, int requestedOrientation) {
        try {
            sService.setRequestOrientation(displayId, requestedOrientation);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setFreezingScreen(boolean enabled, int exitAnim, int enterAnim) {
        try {
            sService.setFreezingScreen(enabled, exitAnim, enterAnim);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void forbidUseHardware(int displayId, int type) {
        try {
            sService.forbidUseHardware(displayId, type);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void commitInputText(String text, int newCursorPosition) {
        try {
            sService.commitInputText(text, newCursorPosition);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setComposingText(String text, int newCursorPosition) {
        try {
            sService.setComposingText(text, newCursorPosition);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void deleteSurroundingText(int beforeLength, int afterLength) {
        try {
            sService.deleteSurroundingText(beforeLength, afterLength);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
        try {
            sService.updateCursorAnchorInfo(cursorAnchorInfo);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setFakePowerMode(boolean enable, String name) {
        try {
            sService.setFakePowerMode(enable, name);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPowerSavedTimeout(boolean enable, long delayed_time) {
        try {
            sService.setPowerSavedTimeout(enable, delayed_time);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isFakePowerMode() {
        try {
            return sService.isFakePowerMode();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void dispatchDragEvent(int what, int x, int y, ClipDescription desc, ClipData data, String window) {
        try {
            sService.dispatchDragEvent(what, x, y, desc, data, window);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getRemoteWindowAtPoint(int x, int y) {
        try {
            return sService.getRemoteWindowAtPoint(x, y);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void notifyDragResult(int action, boolean result, String packageName) {
        try {
            sService.notifyDragResult(action, result, packageName);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean dispatchInputEvent(int displayId, InputEvent event) {
        try {
            return sService.dispatchInputEvent(displayId, event);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int injectInputEvent(InputEvent event, String targetPackage, int windowId) {
        try {
            return sService.injectInputEvent(event, targetPackage, windowId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setAITaskStatus(boolean running, IGptCallback callback) {
        try {
            return sService.setAITaskStatus(running, callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean addAIRunningPackages(List<String> packageNames) {
        try {
            return sService.addAIRunningPackages(packageNames);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean addAIRunningTaskId(String packageName, int taskId) {
        try {
            return sService.addAIRunningTaskId(packageName, taskId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void computeWindowsForAccessibility(int displayId) {
        try {
            sService.computeWindowsForAccessibility(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isSecureWindow(int displayId) {
        try {
            return sService.isSecureWindow(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isPasswordWindow(int displayId) {
        try {
            return sService.isPasswordWindow(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getCurrentFocusedWindow() {
        try {
            return sService.getCurrentFocusedWindow();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public long getFlags(int displayId) {
        try {
            return sService.getFlags(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getCastDisplayId(int type) {
        try {
            return sService.getCastDisplayId(type);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getMeetingDisplayId(String params) {
        try {
            return sService.getMeetingDisplayId(params);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean updateFocusedWindowForCast(int direction) {
        try {
            return sService.updateFocusedWindowForCast(direction);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isInputMethodShownForDisplay(int displayId) {
        try {
            return sService.isInputMethodShownForDisplay(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean hideSoftInputFromCast(int flags, ResultReceiver resultReceiver) {
        try {
            return sService.hideSoftInputFromCast(flags, resultReceiver);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateAccessory4CarNetworking() {
        try {
            sService.updateAccessory4CarNetworking();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void monitorEnabled4CarNetworking(boolean enable) {
        try {
            sService.monitorEnabled4CarNetworking(enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeAllTask(int displayId, boolean destroyContentOnRemoval) {
        try {
            sService.removeAllTask(displayId, destroyContentOnRemoval);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean moveTaskToBack(int taskId) {
        try {
            return sService.moveTaskToBack(taskId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean finishTopActivity(int displayId, boolean finishTask) {
        try {
            return sService.finishTopActivity(displayId, finishTask);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isFeatureSupport(String feature) {
        try {
            return sService.isFeatureSupport(feature);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setDisplayForcedSize(int width, int height, boolean customized) {
        try {
            sService.setDisplayForcedSize(width, height, customized);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerVivoActivityObserver(IVivoActivityObserver observer) {
        try {
            sService.registerVivoActivityObserver(observer);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterVivoActivityObserver(IVivoActivityObserver observer) {
        try {
            sService.unregisterVivoActivityObserver(observer);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) {
        try {
            sService.registerVivoFocusedWindowObserver(observer);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) {
        try {
            sService.unregisterVivoFocusedWindowObserver(observer);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerVivoSystemEventCallback(IVivoSystemEventCallback callback) {
        try {
            sService.registerVivoSystemEventCallback(callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterVivoSystemEventCallback(IVivoSystemEventCallback callback) {
        try {
            sService.unregisterVivoSystemEventCallback(callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerVivoDragEventListener(IVivoDragEventListener listener) {
        try {
            sService.registerVivoDragEventListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterVivoDragEventListener(IVivoDragEventListener listener) {
        try {
            sService.unregisterVivoDragEventListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setVivoCastActivityController(IVivoCastActivityController controller) {
        try {
            sService.setVivoCastActivityController(controller);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setVivoCarCallback(IVivoCarCallback callback) {
        try {
            sService.setVivoCarCallback(callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setDisplayNightMode(int displayId, int on) {
        try {
            sService.setDisplayNightMode(displayId, on);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static void setDisplayStateProvider(DisplayStateProvider provider) {
        mDisplayStateProvider = provider;
    }

    public static boolean isDisplayRunning(int displayId) {
        if (isVivoDisplay(displayId) && mDisplayStateProvider != null) {
            return mDisplayStateProvider.isDisplayRunning(displayId);
        }
        return false;
    }

    public static boolean isAnyDisplayRunning() {
        if (mDisplayStateProvider != null) {
            return mDisplayStateProvider.isAnyDisplayRunning();
        }
        return false;
    }

    public static boolean isSpecDisplay(int displayId, int flags) {
        long paramFlags = flags;
        return isSpecDisplay(displayId, paramFlags);
    }

    public static boolean isSpecDisplay(int displayId, long flags) {
        if (!isVivoDisplay(displayId) || mDisplayStateProvider == null) {
            return false;
        }
        long tFlags = mDisplayStateProvider.getFlags(displayId);
        return (tFlags & flags) == flags;
    }

    public static boolean isCarMainDisplay(int displayId) {
        return isSpecDisplay(displayId, 32);
    }

    public static boolean isCarMiniDisplay(int displayId) {
        return isSpecDisplay(displayId, 1048576);
    }

    public static boolean isTransitionIndependent(int displayId) {
        if (!isDisplayRunning(displayId)) {
            return false;
        }
        return isSpecDisplay(displayId, 8192);
    }

    public static boolean supportAssignAppDpi(int displayId) {
        return isSpecDisplay(displayId, 16384);
    }

    public static boolean foregroundReparent(int displayId) {
        return isSpecDisplay(displayId, 65536);
    }

    public static boolean keyguardUnlocked(int displayId) {
        return isSpecDisplay(displayId, 2097152);
    }

    public static boolean isInvisibleForApp(int displayId) {
        return isSpecDisplay(displayId, 16777216);
    }

    public static boolean independentNightMode(int displayId) {
        return isSpecDisplay(displayId, 8388608);
    }

    public static boolean pipForbidden(int displayId) {
        return isSpecDisplay(displayId, 67108864);
    }

    public static boolean noDeferredDisplayUpdate(int displayId) {
        return isSpecDisplay(displayId, 134217728);
    }

    public static boolean isMiracastDisplay(int displayId) {
        return isSpecDisplay(displayId, 64);
    }

    public static boolean isUIPreloadDisplay(int displayId) {
        return isSpecDisplay(displayId, 128);
    }

    public static boolean isCarModeDisplay(int displayId) {
        return isSpecDisplay(displayId, 33554432);
    }

    public static boolean isImeAssigned(int displayId) {
        return isSpecDisplay(displayId, 8589934592L);
    }

    public static boolean isFloatingWindowFollowing(int displayId) {
        return isSpecDisplay(displayId, 17179869184L);
    }

    public static boolean isBalExempt(int displayId) {
        return isSpecDisplay(displayId, 137438953472L);
    }

    public static boolean notSkipRelaunch(int displayId) {
        return isSpecDisplay(displayId, 34359738368L);
    }

    public static boolean adjustMirroringSurface(int displayId) {
        return isSpecDisplay(displayId, 68719476736L);
    }

    public static boolean isVivoDisplay(int displayId) {
        return displayId >= 90000 && displayId < 90010;
    }

    public static boolean isCompatibleDefaultDisplay(int displayId) {
        return displayId == 0 || isFlipExteriorDisplay(displayId);
    }

    public static boolean isFlipExteriorDisplay(int displayId) {
        return sIsFlip && displayId == 1;
    }

    public static void recordMeetingDisplayId(Integer displayId) {
        if (mSpecialMeetingIds == null) {
            mSpecialMeetingIds = new ArrayList<>();
            mSpecialMeetingIds.add(displayId);
        } else if (!mSpecialMeetingIds.contains(displayId)) {
            mSpecialMeetingIds.add(displayId);
        }
    }

    public static void resetMeetingDisplayId(Integer displayId) {
        if (mSpecialMeetingIds != null && mSpecialMeetingIds.contains(displayId)) {
            mSpecialMeetingIds.remove(displayId);
            if (mSpecialMeetingIds.size() <= 0) {
                mSpecialMeetingIds = null;
            }
        }
    }

    public static boolean isSpecialMeetingDisplayId(Integer displayId) {
        return mSpecialMeetingIds != null && mSpecialMeetingIds.contains(displayId);
    }

    public static boolean isMeetingDisplayRunning() {
        return mSpecialMeetingIds != null && mSpecialMeetingIds.size() > 0;
    }

    public static ArrayList<Integer> getSpecialMeetingIds() {
        return mSpecialMeetingIds;
    }
}
