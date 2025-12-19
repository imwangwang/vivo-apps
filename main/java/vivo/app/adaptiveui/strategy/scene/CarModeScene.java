package vivo.app.adaptiveui.strategy.scene;

import java.util.List;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;

/* loaded from: classes5.dex */
public class CarModeScene extends BaseScene {
    private boolean mAppHasCarModeConfig = false;
    protected float mCarDpiRadio = -1.0f;

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isAdaptiveEnabled() {
        return this.mAppHasCarModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean appHasStrategy() {
        return this.mAppHasCarModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean shouldLoadPlugin() {
        return this.mAppHasCarModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean isDeviceWorkInCurScene() {
        return this.mDeviceStateMatched && this.mCarDpiRadio > 0.0f;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    public boolean activityHasStrategy() {
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateActivityStrategyState(List<ActivityConfig> activityConfigList) {
        if (activityConfigList != null && !activityConfigList.isEmpty()) {
            for (ActivityConfig activityConfig : activityConfigList) {
                this.mActivityHasStrategy = activityConfig.hasCarModeConfig;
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
            this.mDeviceStateMatched = deviceConfig.mIsInCarMode;
            this.mCarDpiRadio = deviceConfig.mCarDpiRadio;
        }
        return this.mDeviceStateMatched && this.mCarDpiRadio > 0.0f;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateAppState(AppConfig appConfig) {
        if (appConfig != null) {
            this.mAppHasCarModeConfig = appConfig.hasCarModeConfig;
        }
        return this.mAppHasCarModeConfig;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldBuildViewName() {
        return this.mActivityHasStrategy;
    }
}
