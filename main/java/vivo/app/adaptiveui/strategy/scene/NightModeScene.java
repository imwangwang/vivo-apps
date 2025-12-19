package vivo.app.adaptiveui.strategy.scene;

import java.util.List;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;

/* loaded from: classes5.dex */
public class NightModeScene extends BaseScene {
    protected boolean mAppHasNightModeConfig = false;

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isAdaptiveEnabled() {
        return this.mAppHasNightModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean appHasStrategy() {
        return this.mAppHasNightModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean shouldLoadPlugin() {
        return false;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isDeviceWorkInCurScene() {
        return this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean activityHasStrategy() {
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateActivityStrategyState(List<ActivityConfig> activityConfigList) {
        if (activityConfigList != null && !activityConfigList.isEmpty()) {
            for (ActivityConfig activityConfig : activityConfigList) {
                this.mActivityHasStrategy = activityConfig.hasNightModeConfig;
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
            this.mDeviceStateMatched = deviceConfig.mIsInNightMode;
        }
        return this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateAppState(AppConfig appConfig) {
        if (appConfig != null) {
            this.mAppHasNightModeConfig = appConfig.hasNightModeConfig;
        }
        return this.mAppHasNightModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldBuildViewName() {
        return this.mActivityHasStrategy;
    }
}
