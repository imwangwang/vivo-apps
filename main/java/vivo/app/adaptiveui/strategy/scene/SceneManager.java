package vivo.app.adaptiveui.strategy.scene;

import android.content.res.Configuration;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.config.StrategyConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.utils.AdaptiveConstant;

/* loaded from: classes5.dex */
public class SceneManager {
    private static final ArrayMap<String, BaseScene> sSceneMap = new ArrayMap<>();
    private static final SparseArray<List<String>> sWorkTimeMap = new SparseArray<>();
    private static final ArrayList<Boolean> sWorkStateList = new ArrayList<>();
    private static final ArraySet<String> sRestoreMap = new ArraySet<>();
    private static final ArraySet<String> sAdaptiveMetricsMap = new ArraySet<>();
    private static final ArraySet<String> sCanvasStrategyMap = new ArraySet<>();
    private static boolean sAppShouldRestore = false;
    private static boolean sShouldBuildViewName = false;
    private static boolean sIsAdaptiveMetricsWork = false;
    private static boolean sCanGetCanvasStategy = false;

    static {
        sSceneMap.put(AdaptiveConstant.ADAPTIVEUI_SCENE_STR, new AdaptiveUiScene());
        sSceneMap.put(AdaptiveConstant.NIGHTMODE_SCENE_STR, new NightModeScene());
        sSceneMap.put(AdaptiveConstant.CARMODE_SCENE_STR, new CarModeScene());
        sSceneMap.put(AdaptiveConstant.GENERAL_SCENE_STR, new GeneralModeScene());
        sSceneMap.put(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR, new SplitScreenScene());
        for (int i = 0; i <= 6; i++) {
            sWorkStateList.add(i, false);
        }
        sWorkTimeMap.put(0, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.1
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(1, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.2
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(2, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.3
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(3, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.4
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.NIGHTMODE_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(4, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.5
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(5, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.6
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.NIGHTMODE_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sWorkTimeMap.put(6, new ArrayList<String>() { // from class: vivo.app.adaptiveui.strategy.scene.SceneManager.7
            {
                add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
                add(AdaptiveConstant.CARMODE_SCENE_STR);
                add(AdaptiveConstant.GENERAL_SCENE_STR);
                add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
            }
        });
        sRestoreMap.add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
        sRestoreMap.add(AdaptiveConstant.SPLITE_SCREEN_SCENE_STR);
        sAdaptiveMetricsMap.add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
        sCanvasStrategyMap.add(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
    }

    public static void updateState(DeviceConfig deviceConfig, List<ActivityConfig> activityConfigList, AppConfig stateConfig) {
        updateWorkStateMap(deviceConfig, activityConfigList, stateConfig);
        updateBuildViewNameState();
        updateRestoreState();
        updateMetricsWorkStatus();
        updateCanvasStrategyStatus();
    }

    private static void updateWorkStateMap(DeviceConfig deviceConfig, List<ActivityConfig> activityConfigList, AppConfig appConfig) {
        Map<String, Boolean> stateMap = new ArrayMap<>();
        for (Map.Entry<String, BaseScene> entry : sSceneMap.entrySet()) {
            String name = entry.getKey();
            BaseScene scene = entry.getValue();
            boolean isDeviceStateWork = scene.updateDeviceState(deviceConfig);
            boolean isActivityHasStrategy = scene.updateActivityStrategyState(activityConfigList);
            boolean isAppStateWork = scene.updateAppState(appConfig);
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.printConfig("SceneName:" + name + ",isDeviceStateWork:" + isDeviceStateWork + ",isActivityHasStrategy:" + isActivityHasStrategy + ",isAppStateWork:" + isAppStateWork);
            }
            stateMap.put(name, Boolean.valueOf(isDeviceStateWork && isActivityHasStrategy && isAppStateWork));
        }
        for (int i = 0; i < sWorkTimeMap.size(); i++) {
            List<String> names = sWorkTimeMap.get(i);
            if (names != null && !names.isEmpty()) {
                Iterator<String> it = names.iterator();
                while (it.hasNext()) {
                    sWorkStateList.set(i, Boolean.valueOf(Boolean.TRUE.equals(stateMap.get(it.next()))));
                    if (sWorkStateList.get(i).booleanValue()) {
                        break;
                    }
                }
            }
        }
    }

    private static void updateBuildViewNameState() {
        for (Map.Entry<String, BaseScene> entry : sSceneMap.entrySet()) {
            BaseScene scene = entry.getValue();
            if (scene != null) {
                sShouldBuildViewName = scene.shouldBuildViewName();
            }
            if (sShouldBuildViewName) {
                return;
            }
        }
    }

    private static void updateRestoreState() {
        for (int i = 0; i < sRestoreMap.size(); i++) {
            BaseScene scene = sSceneMap.get(sRestoreMap.valueAt(i));
            if (scene != null) {
                sAppShouldRestore = scene.shouldRestoreInCurState();
            }
            if (sAppShouldRestore) {
                return;
            }
        }
    }

    public static boolean shouldWorkInCurTime(int time) {
        return sWorkStateList.get(time).booleanValue();
    }

    public static boolean shouldRestoreInCurState() {
        return sAppShouldRestore;
    }

    public static boolean validateCurViewShouldRestore(ViewFlag flag) {
        BaseScene scene = sSceneMap.get(flag.getCurScene());
        if (scene != null) {
            return scene.shouldRestoreInCurState();
        }
        return false;
    }

    public static boolean shouldBuildViewName() {
        return sShouldBuildViewName;
    }

    private static CarModeScene getCarModeScene() {
        return (CarModeScene) sSceneMap.get(AdaptiveConstant.CARMODE_SCENE_STR);
    }

    public static boolean isAppHasStrategy() {
        boolean isAppHasStrategy = false;
        for (Map.Entry<String, BaseScene> curEntry : sSceneMap.entrySet()) {
            isAppHasStrategy = curEntry.getValue().isAdaptiveEnabled();
            if (isAppHasStrategy) {
                return true;
            }
        }
        return isAppHasStrategy;
    }

    public static boolean isAppHasViewStrategy() {
        boolean curAppHasStrategy = false;
        for (Map.Entry<String, BaseScene> curEntry : sSceneMap.entrySet()) {
            curAppHasStrategy = curAppHasStrategy || curEntry.getValue().appHasStrategy();
        }
        return curAppHasStrategy;
    }

    public static boolean shouldLoadPlugin() {
        boolean needLoadPlugin = false;
        for (Map.Entry<String, BaseScene> curEntry : sSceneMap.entrySet()) {
            needLoadPlugin = needLoadPlugin || curEntry.getValue().shouldLoadPlugin();
        }
        return needLoadPlugin;
    }

    public static boolean shouldWorkInCurrentScene(String sceneName) {
        BaseScene scene;
        if (sSceneMap.containsKey(sceneName) && (scene = sSceneMap.get(sceneName)) != null) {
            return scene.shouldWorkInCurrentScene();
        }
        return false;
    }

    private static void updateCanvasStrategyStatus() {
        for (int i = 0; i < sCanvasStrategyMap.size(); i++) {
            BaseScene scene = sSceneMap.get(sCanvasStrategyMap.valueAt(i));
            if (scene != null) {
                sCanGetCanvasStategy = scene.canGetCanvasStrategy();
            }
            if (sCanGetCanvasStategy) {
                return;
            }
        }
    }

    public static boolean canGetCanvasStrategy() {
        return sCanGetCanvasStategy;
    }

    public static int getCurDisplayWidthPixel(DeviceConfig deviceConfig) {
        if (getCarModeScene().isDeviceWorkInCurScene()) {
            return deviceConfig.carDisplayWidthPixel;
        }
        return deviceConfig.displayWidthPixel;
    }

    public static int getCurDisplayHeightPixel(DeviceConfig deviceConfig) {
        if (getCarModeScene().isDeviceWorkInCurScene()) {
            return deviceConfig.carDisplayHeightPixel;
        }
        return deviceConfig.displayHeightPixel;
    }

    public static boolean updateMetricsWorkStatus() {
        for (int i = 0; i < sAdaptiveMetricsMap.size(); i++) {
            BaseScene scene = sSceneMap.get(sAdaptiveMetricsMap.valueAt(i));
            if (scene != null) {
                sIsAdaptiveMetricsWork = scene.isAdaptiveMetricsWork();
            }
            if (sIsAdaptiveMetricsWork) {
                break;
            }
        }
        return sIsAdaptiveMetricsWork;
    }

    public static boolean isAdaptiveMetricsWork() {
        return sIsAdaptiveMetricsWork;
    }

    public static boolean updateScreenConfig(Configuration config, StrategyConfig strategyConfig, DeviceConfig deviceConfig) {
        if (strategyConfig.needModifyConfig(strategyConfig.getCurAdjustMetricActivity())) {
            if (sIsAdaptiveMetricsWork) {
                return deviceConfig.updateScreenConfig(config);
            }
            return false;
        }
        if (strategyConfig.needModifyConfig(strategyConfig.getPauseActivity())) {
            return deviceConfig.restoreScreenConfig(config);
        }
        return false;
    }

    public static int adjustDisplayMetricsWidth(int widthPixels, StrategyConfig strategyConfig, DeviceConfig deviceConfig) {
        if (strategyConfig.needModifyMetricsWidth(strategyConfig.getCurAdjustMetricActivity())) {
            if (sIsAdaptiveMetricsWork) {
                return deviceConfig.adjustDisplayMetricsWidth();
            }
        } else if (strategyConfig.needModifyMetricsWidth(strategyConfig.getPauseActivity())) {
            return deviceConfig.restoreDisplayMetricsWidth();
        }
        return widthPixels;
    }

    public static DisplayMetrics adjustDisplayMetrics(DisplayMetrics displayMetrics, StrategyConfig strategyConfig, DeviceConfig deviceConfig) {
        if (strategyConfig.needModifyMetrics(strategyConfig.getCurAdjustMetricActivity())) {
            if (sIsAdaptiveMetricsWork) {
                return deviceConfig.adjustDisplayMetrics(displayMetrics);
            }
        } else if (strategyConfig.needModifyMetrics(strategyConfig.getPauseActivity())) {
            return deviceConfig.restoreDisplayMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    public static boolean isCarModeEnabled() {
        return getCarModeScene().isAdaptiveEnabled();
    }

    public static boolean isWebViewEnabled() {
        return getAdaptiveUiScene().isWebViewEnabled();
    }

    public static boolean isWebViewShouldRestore() {
        return !getAdaptiveUiScene().isDeviceWorkInCurScene();
    }

    public static boolean shouldShutdown() {
        return getAdaptiveUiScene().isAppCrashed();
    }

    private static AdaptiveUiScene getAdaptiveUiScene() {
        return (AdaptiveUiScene) sSceneMap.get(AdaptiveConstant.ADAPTIVEUI_SCENE_STR);
    }
}
