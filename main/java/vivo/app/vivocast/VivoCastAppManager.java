package vivo.app.vivocast;

import android.app.ActivityThread;
import android.app.Application;
import android.app.ResourcesManager;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.hardware.display.IDisplayManager;
import android.media.MediaMetrics;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.DisplayInfo;
import com.vivo.common.utils.VLog;
import java.util.List;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.util.CastLog;

/* loaded from: classes5.dex */
public class VivoCastAppManager {
    private static final String TAG = "AppManager";
    private static Application mApplication;
    private static ResourcesManager mResourcesManager;
    private static long sFrameIntervalNanos;
    private static long mFlags = 0;
    private static long mLastFlags = 0;
    private static long mVFrameDelayedNanos = -1;
    private static int mDisplayId = 0;
    private static int mLastDisplayId = -1;
    private static int sDpi = 0;
    private static float sDpiRadio = 1.0f;
    private static boolean sNavHideForbidden = false;
    private static boolean sDispatchSensorEvent = false;
    private static ActivityThread mMainThread = null;
    private static SparseArray<List<String>> mCastConfigs = new SparseArray<>();
    private static VivoCastAppManager sInstance = null;
    private static final boolean DEBUG_FRAME = SystemProperties.getBoolean("persist.vivocast.frame.log", false);

    public static VivoCastAppManager getInstance() {
        if (sInstance == null) {
            synchronized (VivoCastAppManager.class) {
                if (sInstance == null) {
                    sInstance = new VivoCastAppManager();
                }
            }
        }
        return sInstance;
    }

    private VivoCastAppManager() {
        mResourcesManager = ResourcesManager.getInstance();
    }

    public void setMainThread(ActivityThread thread) {
        mMainThread = thread;
        CastLog.updateCastConfig();
        CastLog.updateFontDebugLog();
    }

    public int adjustCastDisplayId(IDisplayManager dm, int displayId) {
        if (displayId == 0 && VivoCastManager.isVivoDisplay(mDisplayId) && shouldRevisedContext() && mDisplayId != VivoCastUtils.getCarMainDisplayId()) {
            try {
                if (dm.getDisplayInfo(mDisplayId) != null) {
                    return mDisplayId;
                }
            } catch (RemoteException ex) {
                CastLog.w("VivoDisplay", "Exception thrown during getDisplayInfo", ex);
            }
        }
        return displayId;
    }

    private static void updateCompContext() {
        for (int i = 0; i < mMainThread.mActivities.size(); i++) {
            ActivityThread.ActivityClientRecord client = mMainThread.mActivities.valueAt(i);
            if (client != null && client.activity != null && mDisplayId != client.activity.getDisplayId()) {
                client.activity.updateDisplay(mDisplayId);
            }
        }
    }

    private static void updateApplicationContext(Application app, Configuration overrideconfig) {
        if (app != null && app.getDisplayId() != mDisplayId) {
            CastLog.d(TAG, "updateApplicationContext pkg: " + ActivityThread.currentPackageName());
            app.updateDisplay(mDisplayId);
            DisplayManager dm = (DisplayManager) app.getSystemService(DisplayManager.class);
            Display display = dm.getDisplay(mDisplayId);
            if (display != null) {
                Configuration tempConf = new Configuration(app.getResources().getConfiguration());
                if (overrideconfig != null) {
                    tempConf.updateFrom(overrideconfig);
                }
                adjustConfigIfNeed(tempConf);
                DisplayMetrics metrics = new DisplayMetrics();
                display.getMetrics(metrics);
                CastLog.d(TAG, "updateAppMetrics: " + metrics + " ,densityDpi = " + tempConf.densityDpi + ",metricsWidth:" + metrics.widthPixels + "metricsHeight:" + metrics.heightPixels);
                AdaptiveUiManager.getInstance().updateCarModeInfo(isCarDisplay(), metrics, sDpiRadio);
                app.getResources().updateConfiguration(tempConf, metrics);
            }
        }
    }

    private static void recordHistoryDisplayInfo() {
        mLastDisplayId = mDisplayId;
        mLastFlags = mFlags;
    }

    public static void debugAllConfig(boolean debug) {
        if (debug && !SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES)) {
            return;
        }
        ActivityThread.DEBUG_CONFIGURATION = debug;
        if (mApplication != null) {
            DisplayMetrics appMetrics = mApplication.getResources().getDisplayMetrics();
            Configuration appConfig = mApplication.getResources().getConfiguration();
            CastLog.d(TAG, "appMetrics: " + appMetrics + " ,appConfig: " + appConfig);
        }
        for (int i = 0; i < mMainThread.mActivities.size(); i++) {
            ActivityThread.ActivityClientRecord r = mMainThread.mActivities.valueAt(i);
            if (r != null && r.activity != null && r.activity.getResources() != null) {
                DisplayMetrics activityMetrics = r.activity.getResources().getDisplayMetrics();
                Configuration activityConf = r.activity.getResources().getConfiguration();
                CastLog.d(TAG, "activityMetrics: " + activityMetrics + " ,activityConf: " + activityConf + " ,r = " + r.activity);
            }
        }
    }

    public static void updateCastDisplayInfo(int displayId, long flags, Configuration overrideConfig, int dpi, boolean navHideForbidden, boolean dispatchSensorEvent, float carDpiRadio) {
        if ((displayId != 0 && !VivoCastManager.isVivoDisplay(displayId)) || mDisplayId == displayId) {
            return;
        }
        CastLog.d(TAG, "updateCastDisplayInfo d: " + displayId + " ,f: " + Long.toHexString(flags) + " ,p: " + ActivityThread.currentPackageName());
        recordHistoryDisplayInfo();
        mDisplayId = displayId;
        mFlags = flags;
        sDpi = dpi;
        sDpiRadio = carDpiRadio;
        sNavHideForbidden = navHideForbidden;
        sDispatchSensorEvent = dispatchSensorEvent;
        if (shouldRevisedContext()) {
            updateApplicationContext(mApplication, overrideConfig);
        }
    }

    public static void adjustConfigIfNeed(Configuration config) {
        if (sDpi > 0 && supportAssignAppDpi()) {
            VivoCastUtils.adjustConfig(config, sDpi);
        }
    }

    public static void adjustDisplayInfoIfNeed(int displayId, DisplayInfo info) {
        if (sDpi > 0 && info != null && sDpi != info.logicalDensityDpi && supportAssignAppDpi() && displayId == mDisplayId) {
            int lastDensityDpi = info.logicalDensityDpi;
            if (lastDensityDpi != sDpi) {
                info.logicalDensityDpi = sDpi;
                float f = sDpi;
                info.physicalYDpi = f;
                info.physicalXDpi = f;
            }
            if (CastLog.DEBUG) {
                CastLog.D(TAG, "DisplayManagerGlobal getDisplayInfoLocked logicalDensityDpi:" + info.logicalDensityDpi + " displayId=" + mDisplayId + " lastDensityDpi=" + lastDensityDpi);
            }
        }
    }

    public static boolean navHideForbidden() {
        return sNavHideForbidden && isCarDisplay();
    }

    public static boolean interceptSensorEvent() {
        if (!VivoCastManager.isVivoDisplay(mDisplayId)) {
            return false;
        }
        if ((mFlags & 35184372088832L) == 0) {
            return true;
        }
        return !sDispatchSensorEvent;
    }

    public static void handleBindApplication(Application app) {
        mApplication = app;
        if (shouldRevisedContext()) {
            updateApplicationContext(app, null);
        }
    }

    public static void enableLog(boolean debug) {
        CastLog.d(TAG, "enableLog " + debug + " ,proc = " + ActivityThread.currentProcessName());
        CastLog.DEBUG = debug;
        debugAllConfig(debug);
        CastLog.updateProcFontLog();
    }

    public static int currentDisplayId() {
        return mDisplayId;
    }

    public static long getVFrameDelayedNanos() {
        return mVFrameDelayedNanos;
    }

    public static boolean shouldRevisedContext() {
        return VivoCastManager.isVivoDisplay(mDisplayId) ? (16 & mFlags) != 0 : VivoCastManager.isVivoDisplay(mLastDisplayId) && (16 & mLastFlags) != 0;
    }

    public static boolean isCarDisplay() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 32) != 0;
    }

    public static boolean inCarModeDisplay() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 33554432) != 0;
    }

    public static boolean supportAssignAppDpi() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 16384) != 0;
    }

    public static boolean specificStatusBarHeight() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 524288) != 0;
    }

    public static boolean independentNightMode() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 8388608) != 0;
    }

    public static boolean skipWebViewRes() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 268435456) != 0;
    }

    public static void setFrameRate(int framerate) {
        if (!VivoCastManager.isVivoDisplay(mDisplayId)) {
            return;
        }
        if (framerate > 0) {
            sFrameIntervalNanos = (long) ((1000000000 / framerate) * 0.9d);
            CastLog.d(TAG, "setFrameRate rate= " + framerate + ", sFrameIntervalNanos= " + sFrameIntervalNanos + ", procName: " + ActivityThread.currentProcessName());
        } else {
            sFrameIntervalNanos = 0L;
        }
    }

    public static boolean skipFrame(long frameTimeNanos, long lastFrameTimeNanos) {
        boolean z = false;
        if (!VivoCastManager.isVivoDisplay(mDisplayId)) {
            return false;
        }
        long timeSinceVsync = frameTimeNanos - lastFrameTimeNanos;
        if (timeSinceVsync > 0 && timeSinceVsync < sFrameIntervalNanos) {
            z = true;
        }
        boolean shouldSkipFrame = z;
        if (DEBUG_FRAME) {
            CastLog.d(TAG, "processName:" + ActivityThread.currentProcessName() + " timeSinceVsync =" + timeSinceVsync + " sFrameIntervalNanos =" + sFrameIntervalNanos + " shouldSkipFrame=" + shouldSkipFrame);
        }
        return shouldSkipFrame;
    }

    private static boolean isEasyShareDisplay() {
        return VivoCastManager.isVivoDisplay(mDisplayId) && (mFlags & 4096) != 0;
    }

    public void notifyDragResult(int action, boolean result, String packageName) {
        if (VivoCastManager.getService() != null) {
            try {
                VivoCastManager.getService().notifyDragResult(action, result, packageName);
            } catch (RemoteException e) {
                VLog.e(TAG, "notifyDragResult error", e);
            }
        }
    }

    public static boolean isAWCDragMode() {
        if (VivoCastManager.getService() != null) {
            try {
                return VivoCastManager.getService().isAWCDragMode();
            } catch (RemoteException e) {
                CastLog.E(TAG, "getAWCDragMode error", e);
                return false;
            }
        }
        return false;
    }
}
