package vivo.app.adaptiveui.strategy.scene;

import java.util.List;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;

/* loaded from: classes5.dex */
public class GeneralModeScene extends BaseScene {
    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isAdaptiveEnabled() {
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean appHasStrategy() {
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean shouldLoadPlugin() {
        return this.mAppHasStrategy;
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
                this.mActivityHasStrategy = activityConfig.hasGeneralModeConfig;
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
        this.mDeviceStateMatched = true;
        return true;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateAppState(AppConfig appConfig) {
        if (appConfig != null) {
            this.mAppHasStrategy = appConfig.hasGeneralModeConfig;
        }
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldBuildViewName() {
        return this.mActivityHasStrategy;
    }
}
