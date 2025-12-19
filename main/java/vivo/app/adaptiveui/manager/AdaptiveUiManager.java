package vivo.app.adaptiveui.manager;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Process;
import android.util.DisplayMetrics;
import android.util.FtFeature;
import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.config.ServiceHelper;
import vivo.app.adaptiveui.config.StrategyConfig;
import vivo.app.adaptiveui.strategy.PluginInvoker;
import vivo.app.adaptiveui.strategy.StrategyManager;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.strategy.canvas.BaseCanvasStrategy;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy;
import vivo.app.adaptiveui.strategy.handler.HandlerManager;
import vivo.app.adaptiveui.strategy.handler.IdentifierBuilder;
import vivo.app.adaptiveui.strategy.scene.SceneManager;
import vivo.app.adaptiveui.utils.AdaptiveConstant;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class AdaptiveUiManager implements IAdaptiveUiLifecycleListener {
    private static volatile AdaptiveUiManager sInstance = null;
    private static boolean mIsAdaptiveUiSupport = false;
    private Context mApplicationContext = null;
    private DeviceConfig mDeviceConfig = null;
    private StrategyConfig mStrategyConfig = null;
    private String mPkgName = null;
    private AppConfig mAppConfig = null;
    private final AdaptiveChangeListener mAdaptiveChangeListener = new AdaptiveChangeListener() { // from class: vivo.app.adaptiveui.manager.AdaptiveUiManager.1
        AnonymousClass1() {
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveCallback
        public void onAdaptiveModeChanged(int mode) {
            switch (mode) {
                case 1:
                    if (DebugConfig.ENABLE_DEBUG) {
                        AdaptiveUiManager.this.mStrategyConfig.getAppActivityInfoFromServer(AdaptiveUiManager.this.mPkgName);
                        AdaptiveUiManager.this.mStrategyConfig.updateStrategyForDebug();
                        break;
                    }
                    break;
            }
        }
    };

    private AdaptiveUiManager() {
    }

    public static AdaptiveUiManager getInstance() {
        if (sInstance == null) {
            synchronized (AdaptiveUiManager.class) {
                if (sInstance == null) {
                    sInstance = new AdaptiveUiManager();
                }
            }
        }
        return sInstance;
    }

    public boolean isAppAdaptiveEnabled() {
        return mIsAdaptiveUiSupport && SceneManager.isAppHasStrategy();
    }

    public boolean shouldWorkInCurTime(int time) {
        return mIsAdaptiveUiSupport && SceneManager.shouldWorkInCurTime(time);
    }

    public boolean shouldRestore(View view) {
        return mIsAdaptiveUiSupport && SceneManager.shouldRestoreInCurState() && ViewHelper.getViewFlag(view).isChangeProperty();
    }

    public void buildViewName(View view) {
        if ((mIsAdaptiveUiSupport && SceneManager.shouldBuildViewName()) || DebugConfig.ENABLE_DEBUG) {
            IdentifierBuilder.buildViewName(view);
        }
    }

    public int[] processBeforeMeasure(View view, int widthMeasureSpec, int heightMeasureSpec) {
        return StrategyManager.processBeforeMeasure(view, widthMeasureSpec, heightMeasureSpec);
    }

    public void processAfterMeasure(View view) {
        StrategyManager.processAfterMeasure(view);
    }

    public void processBeforeSetDimension(View view, int[] measuredDimension) {
        StrategyManager.processBeforeSetDimension(view, measuredDimension);
    }

    public int[] processBeforeLayout(View view, int l, int t, int r, int b) {
        int[] layoutValue = {l, t, r, b};
        return StrategyManager.processBeforeLayout(view, layoutValue);
    }

    public void processBeforeUpdateDisplayList(View view) {
        StrategyManager.processBeforeUpdateDisplayList(view);
    }

    public void processRestore(View view) {
        StrategyManager.restoreToNormal(view);
    }

    public void processAppCrashed(String pkgName, String exceptionName, String stackTrace) {
        ServiceHelper.processCrashEvent(pkgName, exceptionName, stackTrace);
    }

    public CanvasDrawParams processHookCanvas(View view, Canvas canvas, CanvasDrawParams param) {
        if (SceneManager.shouldWorkInCurTime(6)) {
            return StrategyManager.processHookCanvas(view, canvas, param);
        }
        return null;
    }

    public boolean updateScreenConfig(Configuration config) {
        if (SceneManager.isAdaptiveMetricsWork() && config != null) {
            return updateScreenConfigInner(config);
        }
        return false;
    }

    public ICanvasStrategy getCanvasStrategy(Canvas canvas) {
        if (SceneManager.canGetCanvasStrategy()) {
            return new BaseCanvasStrategy(canvas);
        }
        return null;
    }

    public DisplayMetrics adjustDisplayMetrics(DisplayMetrics displayMetrics) {
        if (this.mStrategyConfig != null && this.mDeviceConfig != null && SceneManager.isAdaptiveMetricsWork() && displayMetrics != null) {
            return SceneManager.adjustDisplayMetrics(displayMetrics, this.mStrategyConfig, this.mDeviceConfig);
        }
        return displayMetrics;
    }

    public int adjustDisplayMetricsWidth(int widthPixels) {
        if (this.mStrategyConfig != null && this.mDeviceConfig != null && SceneManager.isAdaptiveMetricsWork()) {
            return SceneManager.adjustDisplayMetricsWidth(widthPixels, this.mStrategyConfig, this.mDeviceConfig);
        }
        return widthPixels;
    }

    public void updateConfiguration(Configuration configuration, Context context) {
        if (configuration != null && isAppAdaptiveEnabled()) {
            updateConfiguration(configuration, this.mApplicationContext, context);
        }
    }

    public Map<String, Boolean> getDisplayedAdaptiveMap() {
        return ServiceHelper.getDisplayedAdaptiveMap();
    }

    public boolean updateDisplayedAdaptiveMap(String name, boolean isEnabled) {
        return ServiceHelper.updateDisplayedAdaptiveMap(name, isEnabled);
    }

    public boolean isAppAdaptived(String name) {
        return ServiceHelper.isAppEnabledAdaptive(name);
    }

    public void updateCarModeInfo(boolean isInCarDisplay, DisplayMetrics displayMetrics, float carDpiRadio) {
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.printConfig("updateCarModeInfo：isInCarDisplay:" + isInCarDisplay + ",carDpiRadio:" + carDpiRadio);
        }
        if (this.mDeviceConfig != null && SceneManager.isCarModeEnabled()) {
            if (isInCarDisplay && this.mDeviceConfig.mCarDpiRadio != carDpiRadio) {
                String carDpiRadioStr = String.valueOf(1.0f / carDpiRadio);
                PluginInvoker.updatePluginParam(this.mApplicationContext, AdaptiveConstant.PLUGIN_PARM_CAR_RADIO, carDpiRadioStr);
            }
            this.mDeviceConfig.updateCarModeInfo(isInCarDisplay, displayMetrics, carDpiRadio);
            SceneManager.updateState(this.mDeviceConfig, this.mStrategyConfig.getCurActivityConfig(), null);
        }
    }

    public String getViewId(View view) {
        ViewFlag flag;
        if ((!DebugConfig.ENABLE_DEBUG && !SceneManager.isAppHasViewStrategy()) || (flag = ViewHelper.getViewFlag(view)) == null) {
            return null;
        }
        if (flag.getId() == null) {
            IdentifierBuilder.buildViewId(view);
        }
        return flag.getId();
    }

    public boolean isWebViewAdaptiveEnabled() {
        return mIsAdaptiveUiSupport && SceneManager.isWebViewEnabled();
    }

    public boolean isWebViewNeedRestoreToNormal() {
        return SceneManager.isWebViewShouldRestore();
    }

    public String getWebViewEvaluateString() {
        return ServiceHelper.getWebViewEvaluateString();
    }

    public void printWebView(String log) {
        DebugConfig.printWebView(log);
    }

    public void debugWebView(String log) {
        DebugConfig.debugWebView(log);
    }

    public void debugWebViewTrace(String log) {
        DebugConfig.debugWebViewTrace(log);
    }

    public String getCustomAppInfo(String key) {
        AppConfig curAppStateConfig;
        if (this.mStrategyConfig != null && (curAppStateConfig = this.mStrategyConfig.getCurAppConfig()) != null) {
            String pkgValue = curAppStateConfig.mCustomAppInfoMap.get(key);
            return pkgValue;
        }
        return null;
    }

    public String getCustomActivityInfo(String activityName, String key) {
        ActivityConfig activityConfig;
        if (this.mStrategyConfig != null && (activityConfig = this.mStrategyConfig.getActivityConfig(activityName)) != null) {
            String activityValue = activityConfig.mCustomActivityInfoMap.get(key);
            return activityValue;
        }
        return null;
    }

    public String getCustomViewInfoByView(View view, String key) {
        if (view != null) {
            ActivityConfig activityConfig = getActivityConfig(ViewHelper.getActivityName(view));
            Map<String, String> viewMap = activityConfig.mCustomViewInfoMapByView.get(view);
            if (viewMap != null) {
                String value = viewMap.get(key);
                return value;
            }
            return null;
        }
        return null;
    }

    public HashMap<View, String> getCustomViewInfoByKey(String key) {
        HashMap<View, String> viewMap;
        if (this.mStrategyConfig != null) {
            HashMap<View, String> viewInfoMap = new HashMap<>();
            List<String> resumeActivityList = this.mStrategyConfig.getResumeActivityList();
            for (String activityName : resumeActivityList) {
                ActivityConfig activityConfig = getActivityConfig(activityName);
                if (activityConfig != null && (viewMap = activityConfig.mCustomViewInfoMapByKey.get(key)) != null) {
                    viewInfoMap.putAll(viewMap);
                }
            }
            return viewInfoMap;
        }
        return null;
    }

    public String getViewActivityName(View view) {
        if (view != null) {
            return ViewHelper.getActivityName(view);
        }
        return null;
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onBindApplication(Context context) {
        mIsAdaptiveUiSupport = FtFeature.isFeatureSupport(FtFeature.FEATURE_ADAPTIVE_UI);
        if (!mIsAdaptiveUiSupport || context == null) {
            return;
        }
        try {
            this.mApplicationContext = context;
            init();
        } catch (Exception e) {
            DebugConfig.printConfig("init context error,  " + e);
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onActivityCreate(String activity) {
        if (this.mStrategyConfig != null && SceneManager.isAppHasViewStrategy()) {
            this.mStrategyConfig.setCurAdjustMetricActivity(activity);
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onActivityResume(Activity activity) {
        if (this.mStrategyConfig != null && DebugConfig.ENABLE_DEBUG && isAppAdaptiveEnabled()) {
            this.mStrategyConfig.setCurrentActivity(activity);
        }
        if (this.mStrategyConfig != null && SceneManager.isAppHasViewStrategy()) {
            HandlerManager.clearTargetMap();
            this.mStrategyConfig.addResumeActivityInList(activity.getComponentName().getClassName());
            SceneManager.updateState(this.mDeviceConfig, this.mStrategyConfig.getCurActivityConfig(), null);
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onActivityPaused(Activity activity) {
        if (this.mStrategyConfig != null && SceneManager.isAppHasViewStrategy()) {
            this.mStrategyConfig.updatePauseActivity(activity.getComponentName().getClassName());
            this.mStrategyConfig.removeActivityInList(activity.getComponentName().getClassName());
            this.mStrategyConfig.updateExecuteState(activity.getPackageName(), activity.getComponentName().getClassName());
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onActivityDestroy(Activity activity) {
        ActivityConfig activityConfig;
        if (this.mStrategyConfig != null && SceneManager.isAppHasViewStrategy() && (activityConfig = getActivityConfig(activity.getComponentName().getClassName())) != null) {
            activityConfig.clearCustomViewInfoMap();
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onActivityConfigurationChanged(Configuration newConfig, Context context) {
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.printConfig("onActivityConfigurationChanged:" + newConfig);
        }
        if (isAppAdaptiveEnabled() && newConfig != null) {
            updateConfiguration(newConfig, this.mApplicationContext, context);
        }
    }

    @Override // vivo.app.adaptiveui.manager.IAdaptiveUiLifecycleListener
    public void onAppConfigurationChanged(Configuration newConfig) {
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.printConfig("onAppConfigurationChanged:" + newConfig);
        }
        if (isAppAdaptiveEnabled() && newConfig != null) {
            updateConfiguration(newConfig, this.mApplicationContext, null);
        }
    }

    private int getCarModeVersion() {
        return 1;
    }

    private void init() {
        Configuration config;
        try {
            Resources res = this.mApplicationContext.getResources();
            if (res == null || (config = res.getConfiguration()) == null) {
                return;
            }
            this.mPkgName = getPkgName();
            AppConfig appConfig = ServiceHelper.getAppConfig(this.mPkgName);
            if (appConfig != null) {
                this.mAppConfig = appConfig;
                DebugConfig.printConfig("initAppState:curProcessName:" + Process.myProcessName() + this.mAppConfig);
                SceneManager.updateState(null, null, this.mAppConfig);
            }
            if (!SceneManager.isAppHasStrategy() && !SceneManager.isWebViewEnabled()) {
                return;
            }
            this.mStrategyConfig = new StrategyConfig();
            this.mStrategyConfig.setCurAppConfig(this.mAppConfig);
            this.mDeviceConfig = new DeviceConfig(this.mPkgName);
            HandlerManager.setDeviceConfig(this.mDeviceConfig);
            if (DebugConfig.ENABLE_DEBUG && this.mPkgName.equals(Process.myProcessName())) {
                ServiceHelper.registerAdaptiveChangedListener(this.mAdaptiveChangeListener);
            }
            this.mDeviceConfig.initDeviceInfo(config);
            SceneManager.updateState(this.mDeviceConfig, null, null);
            if (SceneManager.isAppHasViewStrategy()) {
                this.mStrategyConfig.getAppActivityInfoFromServer(this.mPkgName);
                updateAdaptiveConfig(this.mApplicationContext);
                if (SceneManager.shouldLoadPlugin() && getPkgName().equals(Process.myProcessName())) {
                    PluginInvoker.init(this.mApplicationContext);
                }
            }
            if (DebugConfig.ENABLE_LOG && this.mPkgName.equals(Process.myProcessName())) {
                this.mDeviceConfig.debugDeviceInfo(this.mPkgName, true);
                this.mStrategyConfig.debugConfigInfo(this.mPkgName, true);
            }
        } catch (Exception e) {
            DebugConfig.printConfig("init error, pkg = " + this.mPkgName + ", " + e);
        }
    }

    /* renamed from: vivo.app.adaptiveui.manager.AdaptiveUiManager$1 */
    class AnonymousClass1 extends AdaptiveChangeListener {
        AnonymousClass1() {
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveCallback
        public void onAdaptiveModeChanged(int mode) {
            switch (mode) {
                case 1:
                    if (DebugConfig.ENABLE_DEBUG) {
                        AdaptiveUiManager.this.mStrategyConfig.getAppActivityInfoFromServer(AdaptiveUiManager.this.mPkgName);
                        AdaptiveUiManager.this.mStrategyConfig.updateStrategyForDebug();
                        break;
                    }
                    break;
            }
        }
    }

    private void updateConfiguration(Configuration config, Context applicationContext, Context activityContext) {
        if (this.mDeviceConfig != null && this.mStrategyConfig != null) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugConfig("updateConfiguration:" + config);
            }
            this.mDeviceConfig.updateDisplayInfo(config);
            this.mDeviceConfig.updateWindowMode(config, activityContext);
            this.mDeviceConfig.updateWindowRotation(config);
            this.mDeviceConfig.updateScreenType(config);
            this.mDeviceConfig.mIsInNightMode = config.isNightModeActive();
            SceneManager.updateState(this.mDeviceConfig, this.mStrategyConfig.getCurActivityConfig(), null);
            updateAdaptiveConfig(applicationContext);
            updateAdaptiveConfig(activityContext);
        }
    }

    private void updateAdaptiveConfig(Context context) {
        Resources res;
        if (context != null && (res = context.getResources()) != null) {
            Configuration config = res.getConfiguration();
            if (updateScreenConfigInner(config)) {
                res.updateConfiguration(config, res.getDisplayMetrics(), null);
            }
        }
    }

    private boolean updateScreenConfigInner(Configuration config) {
        if (this.mDeviceConfig != null && this.mStrategyConfig != null) {
            return SceneManager.updateScreenConfig(config, this.mStrategyConfig, this.mDeviceConfig);
        }
        return false;
    }

    public int getDisplayWidthPixel() {
        if (this.mDeviceConfig != null) {
            return SceneManager.getCurDisplayWidthPixel(this.mDeviceConfig);
        }
        return 0;
    }

    public int getDisplayHeightPixel() {
        if (this.mDeviceConfig != null) {
            return SceneManager.getCurDisplayHeightPixel(this.mDeviceConfig);
        }
        return 0;
    }

    public String getPkgName() {
        if (this.mPkgName != null) {
            return this.mPkgName;
        }
        if (this.mApplicationContext != null) {
            return this.mApplicationContext.getPackageName();
        }
        return null;
    }

    public int getCompressWidthPixel() {
        if (this.mDeviceConfig != null) {
            return this.mDeviceConfig.compressWidthPixel;
        }
        return 0;
    }

    public int getCompressHeightPixel() {
        if (this.mDeviceConfig != null) {
            return this.mDeviceConfig.compressHeightPixel;
        }
        return 0;
    }

    public float getFoldableDeviceWidthRatio() {
        if (this.mDeviceConfig != null) {
            return this.mDeviceConfig.deviceWidthRatio;
        }
        return 0.0f;
    }

    public float getFoldableCompressionRatio() {
        if (this.mDeviceConfig != null) {
            return this.mDeviceConfig.getFoldableCompressionRatio();
        }
        return 0.0f;
    }

    public List<AdaptiveViewStrategy> getActivityConfig(String activityName, String viewName) {
        if (this.mStrategyConfig != null) {
            return this.mStrategyConfig.getViewConfig(activityName, viewName);
        }
        return null;
    }

    public ActivityConfig getActivityConfig(String activityName) {
        if (this.mStrategyConfig != null) {
            return this.mStrategyConfig.getActivityConfig(activityName);
        }
        return null;
    }

    public void markCurrentView(View view, String id) {
        if (this.mStrategyConfig != null) {
            this.mStrategyConfig.markCurrentView(view, id);
        }
    }

    private boolean isSupportCarMode() {
        return true;
    }
}
