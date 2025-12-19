package vivo.app.adaptiveui.strategy.scene;

import java.util.List;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AppConfig;

/* loaded from: classes5.dex */
public abstract class BaseScene {
    protected boolean mDeviceStateMatched = false;
    protected boolean mActivityHasStrategy = false;
    protected boolean mAppHasStrategy = false;
    protected boolean mShouldRestore = false;

    abstract boolean activityHasStrategy();

    abstract boolean appHasStrategy();

    abstract boolean isAdaptiveEnabled();

    abstract boolean isDeviceWorkInCurScene();

    abstract boolean shouldBuildViewName();

    abstract boolean shouldLoadPlugin();

    abstract boolean updateActivityStrategyState(List<ActivityConfig> list);

    abstract boolean updateAppState(AppConfig appConfig);

    abstract boolean updateDeviceState(DeviceConfig deviceConfig);

    boolean shouldRestoreInCurState() {
        return false;
    }

    boolean isAdaptiveMetricsWork() {
        return false;
    }

    boolean shouldWorkInCurrentScene() {
        return isAdaptiveEnabled() && activityHasStrategy() && isDeviceWorkInCurScene();
    }

    boolean canGetCanvasStrategy() {
        return false;
    }
}
