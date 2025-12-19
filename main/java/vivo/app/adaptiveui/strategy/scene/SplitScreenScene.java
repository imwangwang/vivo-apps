package vivo.app.adaptiveui.strategy.scene;

import android.os.Process;
import java.util.List;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;
import vivo.app.vivocast.VivoCastAppManager;

/* loaded from: classes5.dex */
public class SplitScreenScene extends BaseScene {
    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean appHasStrategy() {
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean activityHasStrategy() {
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateActivityStrategyState(List<ActivityConfig> activityConfigList) {
        if (activityConfigList != null && !activityConfigList.isEmpty()) {
            for (ActivityConfig activityConfig : activityConfigList) {
                this.mActivityHasStrategy = activityConfig.hasSplitScreenModeConfig;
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
            boolean workWindowState = deviceConfig.mWindowMode == 1;
            boolean isWorkInCarMode = VivoCastAppManager.isCarDisplay();
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugConfig("SplitScreenUpdateDeviceState:,deviceConfig:" + deviceConfig.mWindowMode + ",workWindowState: " + workWindowState + ",isWorkInCarMode:" + isWorkInCarMode + ",myProcessName:" + Process.myProcessName());
            }
            if (workWindowState && !isWorkInCarMode) {
                z = true;
            }
            this.mDeviceStateMatched = z;
        }
        return this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldRestoreInCurState() {
        return this.mAppHasStrategy && this.mActivityHasStrategy && !this.mDeviceStateMatched;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean updateAppState(AppConfig appConfig) {
        if (appConfig != null) {
            this.mAppHasStrategy = appConfig.hasSplitScreenModeConfig;
        }
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldBuildViewName() {
        return this.mActivityHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean isAdaptiveEnabled() {
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean shouldLoadPlugin() {
        return this.mAppHasStrategy;
    }

    @Override // vivo.app.adaptiveui.strategy.scene.BaseScene
    boolean isDeviceWorkInCurScene() {
        return this.mDeviceStateMatched;
    }
}
