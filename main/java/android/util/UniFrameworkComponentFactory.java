package android.util;

import android.app.UnisocApplicationErrorReport;
import android.app.UnisocDynamicDebugManager;
import android.content.Context;
import android.content.pm.UniPackageManagerUtils;
import android.event.UniEventManager;
import android.fwkboost.DefaultUnisocFwkBoostFactory;
import android.location.UnisocLocationUtilsManager;
import android.net.LinkTurboManager;
import android.net.LinkTurboMonitor;
import android.net.SprdSntpClient;
import android.net.wifi.nl80211.UniWifiNl80211Manager;
import android.os.unisocpower.PowerManagerEx;
import android.telephony.ModemStatusTracker;
import android.view.TransactionCallerTracer;
import android.view.View;
import com.android.internal.telephony.UniFrameworkTelephonyManager;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class UniFrameworkComponentFactory {
    public static final float DEFAULT_LIMIT_TEMPERATURE = 85.0f;
    private static final int DEFAULT_THREEFINGER_SCREENSHOT_VALUE = 0;
    public static final int DIALOG_BTN_TEXT = 2;
    public static final int DIALOG_MESSAGE = 0;
    public static final int DIALOG_TITLE = 1;
    private static final String TAG = UniFrameworkComponentFactory.class.getSimpleName();
    private static UniFrameworkComponentFactory sInstance;

    public static UniFrameworkComponentFactory getInstance() throws ClassNotFoundException {
        if (sInstance == null) {
            try {
                Class<?> cls = Class.forName("android.util.UniFrameworkComponentFactoryImpl");
                if (cls == null) {
                    Slog.e(TAG, "get class loader");
                    PathClassLoader classLoader = new PathClassLoader("/system_ext/framework/unisoc-framework.jar", ClassLoader.getSystemClassLoader());
                    cls = classLoader.loadClass("android.util.UniFrameworkComponentFactoryImpl");
                }
                sInstance = (UniFrameworkComponentFactory) cls.newInstance();
            } catch (Exception e) {
                sInstance = new UniFrameworkComponentFactory();
                Slog.w(TAG, "return default reason: getInstance: " + e.toString());
            }
        }
        return sInstance;
    }

    public SprdSntpClient makeSprdSntpClient() {
        return new SprdSntpClient();
    }

    public UnisocSampleManager makeUnisocSampleManager() {
        return new UnisocSampleManager();
    }

    public UnisocDynamicDebugManager makeUnisocDynamicDebugManager(Context context) {
        return new UnisocDynamicDebugManager(context);
    }

    public UniEventManager makeUniEventManager() {
        return new UniEventManager();
    }

    public LinkTurboManager makeLinkTurboManager(Context context) {
        return new LinkTurboManager();
    }

    public LinkTurboMonitor makeLinkTurboMonitor(Context context) {
        return new LinkTurboMonitor();
    }

    public UniWifiNl80211Manager makeUniWifiNl80211Manager(Context context) {
        return new UniWifiNl80211Manager();
    }

    public UniFrameworkTelephonyManager makeUniFrameworkTelephonyManager() {
        return new UniFrameworkTelephonyManager();
    }

    public ModemStatusTracker makeModemStatusTracker(Context context) {
        return new ModemStatusTracker();
    }

    public UnisocApplicationErrorReport makeUnisocApplicationErrorReport() {
        return new UnisocApplicationErrorReport();
    }

    public UniPackageManagerUtils makeUniPackageManagerUtils() {
        return UniPackageManagerUtils.getInstance();
    }

    public UnisocLocationUtilsManager makeUnisocLocationUtilsManager(Context context) {
        return new UnisocLocationUtilsManager(context);
    }

    public WmTraceFileInterceptor makeWmTraceFileInterceptor(File file) {
        return new WmTraceFileInterceptor(file);
    }

    public PowerManagerEx getPowerManagerEx() {
        return new PowerManagerEx();
    }

    public DefaultUnisocFwkBoostFactory makeUnisocFWKBoostManager() {
        return DefaultUnisocFwkBoostFactory.getInstance();
    }

    public TransactionCallerTracer makeTransactionCallerTracer() {
        return new TransactionCallerTracer.Empty();
    }

    public boolean getDisplayJamMonitorSupported(Context context) {
        return false;
    }

    public String[] getDisplayJamMonitorGMSAppList(Context context) {
        return new String[0];
    }

    public boolean getDisplayJamMonitorDumpTraceSupported(Context context) {
        return false;
    }

    public boolean getDisplayJamMonitorRecoverySupported(Context context) {
        return false;
    }

    public String[] getAnrWmTraceFilePackage(Context context) {
        return new String[0];
    }

    public String[] getNotNeedRemoveSleepTokenActivity(Context context) {
        return new String[0];
    }

    public String[] getNeedDumpOpActivity(Context context) {
        return new String[0];
    }

    public String getProcessProtectPermissonString() {
        return null;
    }

    public String[] getDynamicDebugAmsKey(Context context) {
        return new String[0];
    }

    public String[] getDynamicDebugWmsKey(Context context) {
        return new String[0];
    }

    public boolean getTrimActivityEffectiveWithUsers(Context context) {
        return false;
    }

    public int getActivityRecordMultiInstanceThreshold(Context context) {
        return 0;
    }

    public int getTrimActivityRatio(Context context) {
        return 0;
    }

    public View getTouchModePackageView(Context context) {
        return new View(context);
    }

    public int getMinShowDurationForMoveHide(Context context) {
        return 500;
    }

    public String[] getISRCompatConfigList(Context context) {
        return new String[0];
    }

    public String[] getISRActivityBackList(Context context) {
        return new String[0];
    }

    public String[] getRemoveLetterBoxList(Context context) {
        return new String[0];
    }

    public void getAppResCtlPolicyConfigs(Context context, List<String> procsToFreezeForAppStartup, List<String> needDoSpecialFreezeForApps, List<String> disallowFreezeApps, SparseArray<Integer> sMemPolicyThresholds, List<String> pinnedAppList, List<String> appPreloadList, SparseArray<List<String>> boostBgProcs, SparseArray<List<String>> boostTopAppProcs, List<String> vipSchedThreads, List<String> disallowVipSchedProcs, SparseArray<ArrayList<String>> ioFeatureConfigApps) {
    }

    public String[] getTrimExemptList(Context context) {
        return new String[0];
    }

    public String[] getResLeakDetectorConfig(Context context, boolean isSystem) {
        return null;
    }

    public String[] getskipHighTempKillAppList(Context context) {
        return new String[0];
    }

    public float getKillAppTemperature(Context context) {
        return 85.0f;
    }

    public void getDialogInfo(Context context, HashMap<Integer, String> dialogInfo) {
    }

    public int getThreeFingerGestureSlideFunctionSwitch(Context context) {
        return 0;
    }

    public int getThreeFingerGestureTouchFunctionSwitch(Context context) {
        return 0;
    }

    public int getAnimationDelayTime(Context context) {
        return 0;
    }
}
