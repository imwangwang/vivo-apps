package android.app;

import android.app.ActivityThread;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.ComponentCallbacksController;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.FtDeviceInfo;
import android.util.Log;
import android.view.autofill.AutofillManager;
import android.view.autofill.Helper;
import java.util.ArrayList;
import java.util.Collections;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.nightmode.NightModeController;
import vivo.app.vivocast.VivoCastAppManager;
import vivo.util.VSlog;

/* loaded from: classes.dex */
public class Application extends ContextWrapper implements ComponentCallbacks2 {
    private static final String DB_KIWI_DARK_MODE_STATUS = "kiwi_dark_mode_status";
    private static final String DB_RIMET_DARK_MODE_STATUS = "rimet_dark_mode_status";
    private static final String DB_WECHAT_DARK_MODE_STATUS = "wechat_dark_mode_status";
    private static final String PKG_NAME_KIWI = "com.duowan.kiwi";
    private static final String PKG_NAME_REMET = "com.alibaba.android.rimet";
    private static final String PKG_NAME_WECHAT = "com.tencent.mm";
    public static final int STATUS_DARK_MODE_DARK = 1;
    public static final int STATUS_DARK_MODE_FOLLOW_SYSTEM = 2;
    public static final int STATUS_DARK_MODE_LIGHT = 0;
    private static final String TAG = "Application";
    private static Application mApplicationInstance;
    private ArrayList<ActivityLifecycleCallbacks> mActivityLifecycleCallbacks;
    private ArrayList<OnProvideAssistDataListener> mAssistCallbacks;
    private final ComponentCallbacksController mCallbacksController;
    private boolean mIsMultiLandsSensorSkipIntercept;
    private int mLastNightMode;
    public LoadedApk mLoadedApk;
    private static final ArrayMap<String, String> MULTILAND_DARKMODE_RECTIFY_APPS = new ArrayMap<>();
    private static int mDarkModeStatus = 2;
    private static final String DEVICE_TYPE = FtDeviceInfo.getDeviceType();

    public interface OnProvideAssistDataListener {
        void onProvideAssistData(Activity activity, Bundle bundle);
    }

    public interface ActivityLifecycleCallbacks {
        void onActivityCreated(Activity activity, Bundle bundle);

        void onActivityDestroyed(Activity activity);

        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);

        void onActivitySaveInstanceState(Activity activity, Bundle bundle);

        void onActivityStarted(Activity activity);

        void onActivityStopped(Activity activity);

        default void onActivityPreCreated(Activity activity, Bundle savedInstanceState) {
        }

        default void onActivityPostCreated(Activity activity, Bundle savedInstanceState) {
        }

        default void onActivityPreStarted(Activity activity) {
        }

        default void onActivityPostStarted(Activity activity) {
        }

        default void onActivityPreResumed(Activity activity) {
        }

        default void onActivityPostResumed(Activity activity) {
        }

        default void onActivityPrePaused(Activity activity) {
        }

        default void onActivityPostPaused(Activity activity) {
        }

        default void onActivityPreStopped(Activity activity) {
        }

        default void onActivityPostStopped(Activity activity) {
        }

        default void onActivityPreSaveInstanceState(Activity activity, Bundle outState) {
        }

        default void onActivityPostSaveInstanceState(Activity activity, Bundle outState) {
        }

        default void onActivityPreDestroyed(Activity activity) {
        }

        default void onActivityPostDestroyed(Activity activity) {
        }

        default void onActivityConfigurationChanged(Activity activity) {
        }
    }

    public Application() {
        super(null);
        this.mActivityLifecycleCallbacks = new ArrayList<>();
        this.mAssistCallbacks = null;
        this.mCallbacksController = new ComponentCallbacksController();
        this.mLastNightMode = 0;
        this.mIsMultiLandsSensorSkipIntercept = false;
        if (mApplicationInstance == null) {
            mApplicationInstance = this;
        }
    }

    private String getLoadedApkInfo() {
        if (this.mLoadedApk == null) {
            return "null";
        }
        return this.mLoadedApk + "/pkg=" + this.mLoadedApk.mPackageName;
    }

    public static Application getApplicationInstance() {
        return mApplicationInstance;
    }

    public void onCreate() {
    }

    public void onTerminate() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AdaptiveUiManager.getInstance().updateConfiguration(newConfig, null);
        this.mLastNightMode = newConfig.uiMode & 48;
        this.mCallbacksController.dispatchConfigurationChanged(newConfig);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCallbacksController.dispatchLowMemory();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        this.mCallbacksController.dispatchTrimMemory(level);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void registerComponentCallbacks(ComponentCallbacks callback) {
        this.mCallbacksController.registerCallbacks(callback);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterComponentCallbacks(ComponentCallbacks callback) {
        this.mCallbacksController.unregisterCallbacks(callback);
    }

    public void registerActivityLifecycleCallbacks(ActivityLifecycleCallbacks callback) {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacks.add(callback);
        }
    }

    public void unregisterActivityLifecycleCallbacks(ActivityLifecycleCallbacks callback) {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacks.remove(callback);
        }
    }

    public void registerOnProvideAssistDataListener(OnProvideAssistDataListener callback) {
        synchronized (this) {
            if (this.mAssistCallbacks == null) {
                this.mAssistCallbacks = new ArrayList<>();
            }
            this.mAssistCallbacks.add(callback);
        }
    }

    public void unregisterOnProvideAssistDataListener(OnProvideAssistDataListener callback) {
        synchronized (this) {
            if (this.mAssistCallbacks != null) {
                this.mAssistCallbacks.remove(callback);
            }
        }
    }

    public static String getProcessName() {
        return ActivityThread.currentProcessName();
    }

    final void attach(Context context) {
        attachBaseContext(context);
        this.mLoadedApk = ContextImpl.getImpl(context).mPackageInfo;
        initMultiLandDarkModeStatus(context);
    }

    void dispatchActivityPreCreated(Activity activity, Bundle savedInstanceState) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreCreated(activity, savedInstanceState);
            }
        }
    }

    void dispatchActivityCreated(Activity activity, Bundle savedInstanceState) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityCreated(activity, savedInstanceState);
            }
        }
    }

    void dispatchActivityPostCreated(Activity activity, Bundle savedInstanceState) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostCreated(activity, savedInstanceState);
            }
        }
    }

    void dispatchActivityPreStarted(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreStarted(activity);
            }
        }
    }

    void dispatchActivityStarted(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityStarted(activity);
            }
        }
    }

    void dispatchActivityPostStarted(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostStarted(activity);
            }
        }
    }

    void dispatchActivityPreResumed(Activity activity) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (ConfigurationController.mNightModeChanged && NightModeController.getInstance().isSupportVivoNightMode() && !VivoCastAppManager.independentNightMode()) {
            int userId = getContentResolver().getUserId();
            if (userId == 999 || userId == 666) {
                userId = 0;
            }
            int curNightModeSetting = Settings.System.getIntForUser(getContentResolver(), NightModeController.SETTINGS_KEY_NIGHT_MODE, -1, userId);
            if (NightModeController.getInstance().mapNightModeSetting(this.mLastNightMode) != curNightModeSetting) {
                NightModeController.getInstance().notifyNightModeChange(curNightModeSetting);
            }
            ConfigurationController.mNightModeChanged = false;
        }
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreResumed(activity);
            }
        }
    }

    void dispatchActivityResumed(Activity activity) {
        NightModeController.setResumedActivityName((activity == null || activity.getComponentName() == null) ? null : activity.getComponentName().getClassName());
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityResumed(activity);
            }
        }
    }

    void dispatchActivityPostResumed(Activity activity) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostResumed(activity);
            }
        }
    }

    void dispatchActivityPrePaused(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPrePaused(activity);
            }
        }
    }

    void dispatchActivityPaused(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPaused(activity);
            }
        }
    }

    void dispatchActivityPostPaused(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostPaused(activity);
            }
        }
    }

    void dispatchActivityPreStopped(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreStopped(activity);
            }
        }
    }

    void dispatchActivityStopped(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityStopped(activity);
            }
        }
    }

    void dispatchActivityPostStopped(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostStopped(activity);
            }
        }
    }

    void dispatchActivityPreSaveInstanceState(Activity activity, Bundle outState) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreSaveInstanceState(activity, outState);
            }
        }
    }

    void dispatchActivitySaveInstanceState(Activity activity, Bundle outState) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivitySaveInstanceState(activity, outState);
            }
        }
    }

    void dispatchActivityPostSaveInstanceState(Activity activity, Bundle outState) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostSaveInstanceState(activity, outState);
            }
        }
    }

    void dispatchActivityPreDestroyed(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPreDestroyed(activity);
            }
        }
    }

    void dispatchActivityDestroyed(Activity activity) {
        Object[] callbacks = collectActivityLifecycleCallbacks();
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityDestroyed(activity);
            }
        }
    }

    void dispatchActivityPostDestroyed(Activity activity) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityPostDestroyed(activity);
            }
        }
    }

    void dispatchActivityConfigurationChanged(Activity activity) {
        Object[] callbacks = putEmbeddingCallbackAtFirst(collectActivityLifecycleCallbacks());
        if (callbacks != null) {
            for (Object obj : callbacks) {
                ((ActivityLifecycleCallbacks) obj).onActivityConfigurationChanged(activity);
            }
        }
    }

    private Object[] collectActivityLifecycleCallbacks() {
        Object[] callbacks = null;
        synchronized (this.mActivityLifecycleCallbacks) {
            if (this.mActivityLifecycleCallbacks.size() > 0) {
                callbacks = this.mActivityLifecycleCallbacks.toArray();
            }
        }
        return callbacks;
    }

    void dispatchOnProvideAssistData(Activity activity, Bundle data) {
        synchronized (this) {
            if (this.mAssistCallbacks == null) {
                return;
            }
            Object[] callbacks = this.mAssistCallbacks.toArray();
            if (callbacks != null) {
                for (Object obj : callbacks) {
                    ((OnProvideAssistDataListener) obj).onProvideAssistData(activity, data);
                }
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AutofillManager.AutofillClient getAutofillClient() {
        Activity activity;
        AutofillManager.AutofillClient client = super.getAutofillClient();
        if (client != null) {
            return client;
        }
        if (Helper.sVerbose) {
            Log.v(TAG, "getAutofillClient(): null on super, trying to find activity thread");
        }
        ActivityThread activityThread = ActivityThread.currentActivityThread();
        if (activityThread == null) {
            return null;
        }
        int activityCount = activityThread.mActivities.size();
        for (int i = 0; i < activityCount; i++) {
            ActivityThread.ActivityClientRecord record = activityThread.mActivities.valueAt(i);
            if (record != null && (activity = record.activity) != null) {
                if (record.isTopResumedActivity) {
                    if (Helper.sVerbose) {
                        Log.v(TAG, "getAutofillClient(): found top resumed activity for " + this + ": " + activity);
                    }
                    return activity.getAutofillClient();
                }
                if (activity.getWindow().getDecorView().hasFocus()) {
                    if (Helper.sVerbose) {
                        Log.v(TAG, "getAutofillClient(): found focused activity for " + this + ": " + activity);
                    }
                    return activity.getAutofillClient();
                }
            }
        }
        if (Helper.sVerbose) {
            Log.v(TAG, "getAutofillClient(): none of the " + activityCount + " activities on " + this + " are top resumed nor have focus");
        }
        return null;
    }

    static {
        MULTILAND_DARKMODE_RECTIFY_APPS.put(PKG_NAME_WECHAT, DB_WECHAT_DARK_MODE_STATUS);
        MULTILAND_DARKMODE_RECTIFY_APPS.put(PKG_NAME_KIWI, DB_KIWI_DARK_MODE_STATUS);
        MULTILAND_DARKMODE_RECTIFY_APPS.put(PKG_NAME_REMET, DB_RIMET_DARK_MODE_STATUS);
    }

    public static boolean isNeedRectifyApps(String process) {
        try {
            if (!"foldable".equals(DEVICE_TYPE) && !"tablet".equals(DEVICE_TYPE)) {
                return false;
            }
            if (process.contains(PKG_NAME_WECHAT)) {
                return true;
            }
            return MULTILAND_DARKMODE_RECTIFY_APPS.containsKey(process);
        } catch (Exception e) {
            VSlog.w(TAG, "need rectify apps error, " + e);
            return false;
        }
    }

    public static String getMutliLandDarkModeStatusDbName(String process) {
        if (isNeedRectifyApps(process)) {
            if (process.contains(PKG_NAME_WECHAT)) {
                return MULTILAND_DARKMODE_RECTIFY_APPS.get(PKG_NAME_WECHAT);
            }
            return MULTILAND_DARKMODE_RECTIFY_APPS.get(process);
        }
        return null;
    }

    private void initMultiLandDarkModeStatus(Context context) {
        if (context != null) {
            try {
                String process = getProcessName();
                if (process != null && isNeedRectifyApps(process)) {
                    int uid = UserHandle.myUserId();
                    ContentResolver cr = context.getContentResolver();
                    if (cr != null) {
                        if (process.contains(PKG_NAME_WECHAT)) {
                            mDarkModeStatus = Settings.System.getIntForUser(cr, MULTILAND_DARKMODE_RECTIFY_APPS.get(PKG_NAME_WECHAT), 2, uid);
                        } else {
                            mDarkModeStatus = Settings.System.getIntForUser(cr, MULTILAND_DARKMODE_RECTIFY_APPS.get(process), 2, uid);
                        }
                        VSlog.d(TAG, "init multi dark mode, state = " + mDarkModeStatus + ", uid = " + uid + ", process = " + process);
                    }
                }
            } catch (Exception e) {
                VSlog.w(TAG, "init multi dark mode error, " + e);
            }
        }
    }

    private boolean isDarkModeStateValid(int state) {
        return state >= 0 && state <= 2;
    }

    private void setDarkModeStatusDb(String pkg, int state) {
        int uid = UserHandle.myUserId();
        NightModeController.getInstance().saveDarkModeStatusForMultiLand(MULTILAND_DARKMODE_RECTIFY_APPS.get(pkg), state, uid);
        VSlog.d(TAG, "set " + pkg + " dark mode db to " + state + ", uid = " + uid);
    }

    public boolean setWechatDarkModeStatus(int state) {
        try {
            String process = getProcessName();
            if (process != null && isNeedRectifyApps(process) && isDarkModeStateValid(state) && state != mDarkModeStatus) {
                mDarkModeStatus = state;
                setDarkModeStatusDb(PKG_NAME_WECHAT, state);
                VSlog.d(TAG, "set multi mm status to " + state);
                return true;
            }
            return false;
        } catch (Exception e) {
            VSlog.w(TAG, "set multi mm status error," + e);
            return false;
        }
    }

    public boolean setDarkModeStatus(int state) {
        try {
            String process = getProcessName();
            if (process != null && isNeedRectifyApps(process) && isDarkModeStateValid(state) && state != mDarkModeStatus) {
                mDarkModeStatus = state;
                setDarkModeStatusDb(process, state);
                VSlog.d(TAG, "set " + process + " dark mode status to " + state);
                return true;
            }
            return false;
        } catch (Exception e) {
            VSlog.w(TAG, "set dark mode status error," + e);
            return false;
        }
    }

    public static int getDarkModeStatus() {
        return mDarkModeStatus;
    }

    public void skipMultiLandsSensorIntercept() {
        VSlog.d(TAG, "skipMultiLandsSensorIntercept !");
        this.mIsMultiLandsSensorSkipIntercept = true;
    }

    public void resetMultiLandsSensorIntercept() {
        VSlog.d(TAG, "resetMultiLandsSensorIntercept !");
        this.mIsMultiLandsSensorSkipIntercept = false;
    }

    public boolean isMultiLandsSensorSkipIntercept() {
        return this.mIsMultiLandsSensorSkipIntercept;
    }

    public void registerActivityLifecycleCallbacksForEmbedding(ActivityLifecycleCallbacks callback) {
        synchronized (this.mActivityLifecycleCallbacks) {
            ActivityThread.currentActivityThread().mEmbeddingCallback = callback;
        }
    }

    private Object[] putEmbeddingCallbackAtFirst(Object[] callbacks) {
        synchronized (this.mActivityLifecycleCallbacks) {
            if (ActivityThread.currentActivityThread().mEmbeddingCallback != null) {
                ArrayList<Object> list = new ArrayList<>();
                list.add(ActivityThread.currentActivityThread().mEmbeddingCallback);
                if (callbacks != null) {
                    Collections.addAll(list, callbacks);
                }
                return list.toArray();
            }
            return callbacks;
        }
    }
}
