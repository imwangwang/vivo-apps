package vivo.app.adaptiveui.strategy.scene;

import java.util.List;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;
import vivo.app.vivocast.VivoCastAppManager;

/* loaded from: classes5.dex */
public class AdaptiveUiScene extends BaseScene {
    private boolean mAppAdaptiveEnabled = false;
    private boolean mAppWebViewEnabled = false;
    private boolean mAppCrashed = false;
    private boolean mIsFoldOrPadDevice = false;

    public boolean isWebViewEnabled() {
        return this.mAppWebViewEnabled;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isAdaptiveEnabled() {
        return this.mAppAdaptiveEnabled;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean appHasStrategy() {
        return this.mAppHasStrategy || this.mAppAdaptiveEnabled;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean shouldLoadPlugin() {
        return this.mAppAdaptiveEnabled && this.mAppHasStrategy;
    }

    public boolean isAppCrashed() {
        return this.mAppCrashed;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean activityHasStrategy() {
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateActivityStrategyState(List<ActivityConfig> activityConfigList) {
        if (activityConfigList != null && !activityConfigList.isEmpty()) {
            for (ActivityConfig activityConfig : activityConfigList) {
                this.mActivityHasStrategy = activityConfig.hasAdaptiveConfig;
                if (this.mActivityHasStrategy) {
                    return true;
                }
            }
        } else {
            this.mActivityHasStrategy = false;
        }
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateDeviceState(DeviceConfig deviceConfig) {
        if (deviceConfig != null) {
            boolean z = false;
            boolean workWindowState = deviceConfig.mWindowMode == 4;
            boolean workScreenType = deviceConfig.mScreenType == 1;
            boolean workOrientation = false;
            boolean workDeviceType = false;
            if (deviceConfig.mDeviceType == 3) {
                workDeviceType = true;
                workOrientation = deviceConfig.mOrientation == 1 || deviceConfig.mOrientation == 2;
            } else if (deviceConfig.mDeviceType == 2) {
                workDeviceType = true;
                workOrientation = deviceConfig.mOrientation == 1;
            }
            this.mIsFoldOrPadDevice = workDeviceType;
            boolean isWorkInCarMode = VivoCastAppManager.isCarDisplay();
            DebugConfig.debugConfig("AdaptiveuiScene-updateCurSceneDeviceStatus:workDeviceType:" + workDeviceType + ",workWindowState: " + workWindowState + ",workScreenType:" + workScreenType + ",workOrientation:" + workOrientation + ",isWorkInCarMode:" + isWorkInCarMode);
            if (workDeviceType && workWindowState && workScreenType && workOrientation && !isWorkInCarMode) {
                z = true;
            }
            this.mDeviceStateMatched = z;
        }
        return this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateAppState(AppConfig appConfig) {
        if (appConfig != null) {
            this.mAppAdaptiveEnabled = appConfig.isAppAdaptiveEnabled;
            this.mAppWebViewEnabled = appConfig.isAppWebViewEnabled;
            this.mAppHasStrategy = appConfig.hasViewAdaptiveStrategy;
            this.mAppCrashed = appConfig.isAppCrashed;
        }
        return this.mAppAdaptiveEnabled && this.mAppHasStrategy && !this.mAppCrashed;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldRestoreInCurState() {
        return this.mAppAdaptiveEnabled && this.mAppHasStrategy && !this.mAppCrashed && !this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldBuildViewName() {
        return this.mAppAdaptiveEnabled && this.mAppHasStrategy && this.mDeviceStateMatched && !this.mAppCrashed && this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean isAdaptiveMetricsWork() {
        return this.mAppAdaptiveEnabled && this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isDeviceWorkInCurScene() {
        return this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean canGetCanvasStrategy() {
        return this.mIsFoldOrPadDevice && this.mAppAdaptiveEnabled && this.mAppHasStrategy && !this.mAppCrashed;
    }
}
