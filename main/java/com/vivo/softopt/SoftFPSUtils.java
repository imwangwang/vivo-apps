package com.vivo.softopt;

import android.content.Context;
import android.database.ContentObserver;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaMetrics;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewRootImpl;
import com.vivo.VivoSystemFrameworkFactory;

/* loaded from: classes5.dex */
public class SoftFPSUtils {
    private static final String TAG = "SFVRRUtils";
    public static final String TAG_ANIMATION = "SFVRR_ANIMATION";
    public static final String TAG_BARRIER = "SFVRR_BARRIER";
    private static final String TAG_TRACE = "SFVRR_TRACE";
    public static final String TAG_VIEW = "SFVRR_VIEW";
    public static final String TAG_VOTE_RATE = "SFVRR_VOTE_RATE";
    private static final String TAG_VROOT_SCHEDULE_TRACE = "SFVRR_SCHEDULE";
    public static final String TAG_VSYNC = "SFVRR_VSYNC";
    private static final String TAT_BASE = "SFVRR";
    private static Context mContext;
    private static String DEBUG_FUNCTION_ENABLE = "vrr.debug.function.enable";
    private static String DEBUG_FUNCTION_LOG = "vrr.debug.log";
    private static String DEBUG_FUNCTION_LOG_TRACEKEY = "vrr.debug.log.tracekey";
    private static String mDebugPrefix = "";
    private static String mDebugSuffix = "";
    private static boolean mEnableWindowFPSPriority = false;
    private static boolean mEnableWindowPartRegionFPS = false;
    private static boolean mEnableWindowPartFPSPriority = false;
    private static ClassLoader mSoftFPSLoader = null;
    private static boolean mIsDebugVsync = false;
    private static boolean mIsDebugBarrier = false;
    private static boolean mIsDebugView = false;
    private static boolean mIsDebugViewLowLog = false;
    private static int mDebugBacktraceDeep = 30;
    private static boolean mDebugAospVoteRate = false;
    private static boolean mDebugAnimation = false;
    private static boolean mDebugAnimationLow = false;
    private static boolean mDebugAnimationTrace = false;
    private static boolean mDebugLog = false;
    private static boolean mDebugCoreLowLog = false;
    private static boolean mDebugCoreLog = false;
    private static boolean mDebugCoreHighLog = false;
    private static boolean mDebugViewRootScheduleTrace = false;
    private static String mDebugViewRootScheduleKeyWord = "default";

    public static boolean setAppVRRFunction(boolean enableWindowFPSPriority, boolean enableWindowPartRegionFPS, boolean enableWindowPartFPSPriority, ClassLoader loader, Context context) {
        mEnableWindowFPSPriority = enableWindowFPSPriority;
        mEnableWindowPartRegionFPS = enableWindowPartRegionFPS;
        mEnableWindowPartFPSPriority = enableWindowPartFPSPriority;
        mSoftFPSLoader = loader;
        mContext = context;
        if (mContext == null) {
            Log.w(TAG, "setAppVRR context null");
            return false;
        }
        int defaultE = 0;
        if (mEnableWindowPartFPSPriority || mEnableWindowPartRegionFPS || mEnableWindowFPSPriority) {
            defaultE = 1;
        }
        int adbEnable = (int) getSettingsParam(mContext, wrapAppDebugUrl(DEBUG_FUNCTION_ENABLE), defaultE);
        if (adbEnable == 0) {
            mEnableWindowPartFPSPriority = false;
            mEnableWindowPartRegionFPS = false;
            mEnableWindowFPSPriority = false;
            Log.w(TAG, "setAppVRRFunction " + adbEnable);
            return false;
        }
        Log.w(TAG, "setAppVRRFunction, " + mEnableWindowFPSPriority + " " + mEnableWindowPartRegionFPS + " " + mEnableWindowPartRegionFPS);
        mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor(wrapAppDebugUrl(DEBUG_FUNCTION_LOG)), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.vivo.softopt.SoftFPSUtils.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                Log.w(SoftFPSUtils.TAG, "logParam change");
                SoftFPSUtils.updateDebugLog();
            }
        });
        updateDebugLog();
        return true;
    }

    public static void setAppVRRDebug(boolean debugVsync, boolean debugBarrier, boolean debugView, boolean debugViewLowLog, boolean debugAnimation, boolean debugAnimationLow, boolean debugAnimationTrace, int backtraceDeep, boolean debugViewRootScheduleTrace, String traceKey) {
        mDebugLog |= mEnableWindowFPSPriority;
        mDebugLog |= mEnableWindowPartRegionFPS;
        mDebugLog |= mEnableWindowPartFPSPriority;
        mIsDebugVsync = debugVsync;
        mIsDebugBarrier = debugBarrier;
        mDebugBacktraceDeep = backtraceDeep;
        mIsDebugView = debugView;
        mIsDebugViewLowLog = debugViewLowLog;
        mDebugAnimation = debugAnimation;
        mDebugAnimationLow = debugAnimationLow;
        mDebugAnimationTrace = debugAnimationTrace;
        mDebugViewRootScheduleTrace = debugViewRootScheduleTrace;
        mDebugViewRootScheduleKeyWord = traceKey;
        Log.w(TAG, "setAppVRRDebug, debugVsync: " + mIsDebugVsync + ", debugBarrier: " + mIsDebugBarrier + ", debugView: " + mIsDebugView + " " + mIsDebugViewLowLog + ", debugAnimation: " + mDebugAnimation + " " + mDebugAnimationLow + " " + mDebugAnimationTrace + ", traceDeep: " + mDebugBacktraceDeep + ", debugScheduleTrace: " + mDebugViewRootScheduleTrace + ", keyWord: " + traceKey + ", log: " + mDebugLog);
    }

    public static void setAppVRRCoreDebug(boolean debugCoreLowLog, boolean debugCoreLog, boolean debugCoreHighLog) {
        mDebugCoreLowLog = debugCoreLowLog;
        mDebugCoreLog = debugCoreLog;
        mDebugCoreHighLog = debugCoreHighLog;
        Log.w(TAG, "setAppVRRCoreDebug, " + mDebugCoreLowLog + ", " + mDebugCoreLog + ", " + mDebugCoreHighLog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a4 A[PHI: r18
      0x01a4: PHI (r18v1 'debugVysnc' boolean) = 
      (r18v2 'debugVysnc' boolean)
      (r18v4 'debugVysnc' boolean)
      (r18v6 'debugVysnc' boolean)
      (r18v8 'debugVysnc' boolean)
      (r18v9 'debugVysnc' boolean)
     binds: [B:116:0x019c, B:103:0x0179, B:94:0x0164, B:85:0x0147, B:76:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void updateDebugLog() {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.softopt.SoftFPSUtils.updateDebugLog():void");
    }

    public static void setDebugPrefix(String prefix, String suffix) {
        mDebugPrefix = prefix;
        mDebugSuffix = suffix;
    }

    private static String wrapAppDebugUrl(String originUrl) {
        if (!TextUtils.isEmpty(mDebugPrefix) && !TextUtils.isEmpty(mDebugSuffix)) {
            return mDebugPrefix + MediaMetrics.SEPARATOR + originUrl + MediaMetrics.SEPARATOR + mDebugSuffix;
        }
        if (!TextUtils.isEmpty(mDebugPrefix)) {
            return mDebugPrefix + MediaMetrics.SEPARATOR + originUrl;
        }
        if (!TextUtils.isEmpty(mDebugSuffix)) {
            return originUrl + MediaMetrics.SEPARATOR + mDebugSuffix;
        }
        String packageName = mContext.getPackageName();
        return packageName + MediaMetrics.SEPARATOR + originUrl;
    }

    private static float getSettingsParam(Context context, String name, float defaultValue) {
        try {
            float result = Settings.System.getFloat(context.getContentResolver(), name, defaultValue);
            return result;
        } catch (Exception e) {
            Log.e(TAG, "getIntSystemSettings[" + name + "] catch Exception, return default[" + defaultValue + NavigationBarInflaterView.SIZE_MOD_END);
            return defaultValue;
        }
    }

    private static String getSettingsParam(Context context, String name, String defaultValue) {
        try {
            String result = Settings.System.getString(context.getContentResolver(), name);
            if (result == null) {
                result = defaultValue;
            }
            Log.w(TAG, "getSettingsParam, name: " + name + ", result: " + result);
            return result;
        } catch (Exception e) {
            Log.e(TAG, "getIntSystemSettings[" + name + "] catch Exception, return default[" + defaultValue + NavigationBarInflaterView.SIZE_MOD_END);
            return defaultValue;
        }
    }

    public static boolean debugCoreLog() {
        return mDebugCoreLog;
    }

    public static boolean debugCoreLowLog() {
        return mDebugCoreLowLog;
    }

    public static boolean debugCoreHighLog() {
        return mDebugCoreHighLog;
    }

    public static boolean debugAnimation() {
        return mDebugAnimation && mDebugLog;
    }

    public static boolean debugAnimationLow() {
        return mDebugAnimationLow && mDebugLog;
    }

    public static boolean debugAnimationTrace() {
        return mDebugAnimationTrace && mDebugLog;
    }

    public static boolean debugAospVoteRate() {
        return mDebugAospVoteRate && mDebugLog;
    }

    public static ClassLoader getAppVRRLoader() {
        return mSoftFPSLoader;
    }

    public static boolean debugView() {
        return mIsDebugView && mDebugLog;
    }

    public static boolean debugViewLowLog() {
        return mIsDebugViewLowLog && mDebugLog;
    }

    private static int getDebugBacktraceDeep() {
        return mDebugBacktraceDeep;
    }

    public static void getDebugBacktrace(String tag) {
        Thread mainThread;
        StackTraceElement[] stackTraceElements;
        if (mDebugBacktraceDeep > 3 && mDebugLog && (mainThread = Looper.getMainLooper().getThread()) != null && (stackTraceElements = mainThread.getStackTrace()) != null && stackTraceElements.length > 0) {
            int maxLine = stackTraceElements.length >= getDebugBacktraceDeep() ? getDebugBacktraceDeep() : stackTraceElements.length;
            Log.w(tag, "+++++++++++++++++++++++++++++++++++++++" + getDebugBacktraceDeep());
            for (int i = 3; i < maxLine; i++) {
                Log.i(tag, stackTraceElements[i].toString());
            }
        }
    }

    public static boolean isEnableAppVRRWindowPriority() {
        return mEnableWindowFPSPriority;
    }

    public static boolean isEnableAppVRRUIRegionPart() {
        return mEnableWindowPartRegionFPS;
    }

    public static boolean isEnableAppVRR() {
        return mEnableWindowFPSPriority || mEnableWindowPartRegionFPS || mEnableWindowPartFPSPriority;
    }

    public static boolean debugVsync() {
        return mIsDebugVsync && mDebugLog;
    }

    public static boolean debugBarrier() {
        return mIsDebugBarrier && mDebugLog;
    }

    private static boolean debugScheduleTrace() {
        return mDebugViewRootScheduleTrace && mDebugLog;
    }

    public static void logScheduleTrace(String title) {
        if (debugScheduleTrace() && title != null && title.contains(mDebugViewRootScheduleKeyWord)) {
            getDebugBacktrace(TAG_VROOT_SCHEDULE_TRACE);
        }
    }

    public static ISoftFPSManager createSoftManager(ViewRootImpl viewRoot, Runnable task) {
        if (viewRoot == null || task == null || !isEnableAppVRR() || getAppVRRLoader() == null) {
            return null;
        }
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory == null) {
            Log.w(TAG, "createSoftManager factory null");
        } else {
            if (Looper.getMainLooper().isCurrentThread()) {
                try {
                    try {
                        Trace.traceBegin(8L, "createSoftManager");
                        ISoftFPSManager softFPSManager = vivoSystemFrameworkFactory.createVivoSoftFPSManager(getAppVRRLoader());
                        if (softFPSManager == null) {
                            Log.w(TAG, "createVivoSoftFPSManager return null");
                            return null;
                        }
                        softFPSManager.setRequestVsyncTask(task);
                        if (viewRoot.getTitle() != null) {
                            softFPSManager.init(viewRoot.getTitle().toString());
                        }
                        return softFPSManager;
                    } catch (Error err) {
                        Log.w(TAG, "createSoftManager err: " + err);
                        return null;
                    } catch (Exception ex) {
                        Log.w(TAG, "createSoftManager ex: " + ex);
                        return null;
                    }
                } finally {
                    Trace.traceEnd(8L);
                }
            }
            Log.w(TAG, "createSoftManager SubWorkThread for " + Looper.myLooper().getThread().getName());
        }
        return null;
    }

    public static ISoftFPSGlobal createSoftGlobalManager(Runnable task) {
        VivoSystemFrameworkFactory factory;
        if (isEnableAppVRR() && getAppVRRLoader() != null && (factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl()) != null && Looper.getMainLooper().isCurrentThread()) {
            try {
                try {
                    Trace.traceBegin(8L, "createSoftGlobalManager");
                    ISoftFPSGlobal global = factory.createVivoSoftFPSGlobal(getAppVRRLoader());
                    if (global != null) {
                        global.setRequestVsyncTask(task);
                    }
                    return global;
                } catch (Error err) {
                    Log.w(TAG, "createSoftGlobalManager err: " + err);
                    return null;
                } catch (Exception ex) {
                    Log.w(TAG, "createVivoSoftFPSGlobal ex: " + ex);
                    return null;
                }
            } finally {
                Trace.traceEnd(8L);
            }
        }
        return null;
    }

    public static ISoftFPSViewSelfManager createViewSoftManager() {
        VivoSystemFrameworkFactory factory;
        if (isEnableAppVRR() && getAppVRRLoader() != null && (factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl()) != null && Looper.getMainLooper().isCurrentThread()) {
            try {
                try {
                    Trace.traceBegin(8L, "createViewSoftManager");
                    ISoftFPSViewSelfManager manager = factory.createViewSoftManager(getAppVRRLoader());
                    return manager;
                } catch (Error err) {
                    Log.w(TAG, "createViewSoftManager err: " + err);
                    return null;
                } catch (Exception ex) {
                    Log.w(TAG, "createViewSoftManager ex: " + ex);
                    return null;
                }
            } finally {
                Trace.traceEnd(8L);
            }
        }
        return null;
    }

    public static ISoftFPSAnimationMnger createVivoSoftAniManager() {
        VivoSystemFrameworkFactory factory;
        if (isEnableAppVRRUIRegionPart() && getAppVRRLoader() != null && (factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl()) != null && Looper.getMainLooper().isCurrentThread()) {
            try {
                try {
                    Trace.traceBegin(8L, "createVivoSoftAniManager");
                    ISoftFPSAnimationMnger manager = factory.createVivoSoftAniManager(getAppVRRLoader());
                    return manager;
                } catch (Error err) {
                    Log.w(TAG, "createVivoSoftAniManager err: " + err);
                    return null;
                } catch (Exception ex) {
                    Log.w(TAG, "createVivoSoftAniManager ex: " + ex);
                    return null;
                }
            } finally {
                Trace.traceEnd(8L);
            }
        }
        return null;
    }
}
