package android.os.unisocpower;

import android.content.Intent;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class PowerControllerInternal {
    public static final int APP_ACTION_DOWNLOADING = 2;
    public static final int APP_ACTION_LOCATION = 3;
    public static final int APP_ACTION_NONE = 0;
    public static final int APP_ACTION_PLAYING_MUSIC = 1;
    public static final int APP_CATEGORY_TYPE_MESSAGE = 1;
    public static final int APP_CATEGORY_TYPE_UNKNOWN = 0;

    public interface AppIdleListener {
        void onAppIdleStateChanged(String str, int i, boolean z);
    }

    public interface PowerModeListener {
        void onPowerModeChanged(int i);
    }

    public abstract boolean addAllowedAppInUltraSavingMode(String str);

    public abstract boolean addAppIdleListener(AppIdleListener appIdleListener);

    public abstract boolean delAllowedAppInUltraSavingMode(String str);

    public abstract boolean forcePowerSaveMode(boolean z);

    public abstract List<String> getAllowedAppListInUltraSavingMode();

    public abstract int getAppBehaviorType(String str, int i);

    public abstract int getAppCategoryType(String str, int i);

    public abstract int getAppNumWithSpecificConfig(int i, int i2);

    public abstract AppPowerSaveConfig getAppPowerSaveConfig(String str);

    public abstract int getAppPowerSaveConfigWithType(String str, int i);

    public abstract int getAutoLowPower_BattValue();

    public abstract boolean getAutoLowPower_Enable();

    public abstract boolean getAutoLowPower_ExitWithPower();

    public abstract int getAutoLowPower_Mode();

    public abstract int getPowerSaveMode();

    public abstract int getPrePowerSaveMode();

    public abstract int getSchedulePowerMode_EndTime();

    public abstract int getSchedulePowerMode_StartTime();

    public abstract boolean getSchedule_Enable();

    public abstract int getSchedule_Mode();

    public abstract boolean getSmartSavingModeWhenCharging();

    public abstract boolean inGpsConstraintAppList(String str, int i);

    public abstract boolean isIgnoreProcessStateForAppIdle();

    public abstract boolean isNetworkRestrictDisabledForMessageApp();

    public abstract boolean isUltraPowerSaveMode();

    public abstract boolean judgeAppLaunchAllowed(Intent intent, String str, int i, int i2, String str2, String str3);

    public abstract boolean judgeHighTemperatureAllowAppStart(String str);

    public abstract void notifyLocationRequestListeners(String str, int i, int i2);

    public abstract void registerPowerModeObserver(PowerModeListener powerModeListener);

    public abstract boolean setAppPowerSaveConfig(String str, AppPowerSaveConfig appPowerSaveConfig);

    public abstract boolean setAppPowerSaveConfigListWithType(List<String> list, int i, int i2);

    public abstract boolean setAppPowerSaveConfigWithType(String str, int i, int i2);

    public abstract boolean setAutoLowPower_BattValue(int i);

    public abstract boolean setAutoLowPower_Enable(boolean z);

    public abstract boolean setAutoLowPower_ExitWithPower(boolean z);

    public abstract boolean setAutoLowPower_Mode(int i);

    public abstract boolean setPowerSaveMode(int i);

    public abstract boolean setSchedulePowerMode_EndTime(int i, int i2);

    public abstract boolean setSchedulePowerMode_StartTime(int i, int i2);

    public abstract boolean setSchedule_Enable(boolean z);

    public abstract boolean setSchedule_Mode(int i);

    public abstract boolean setSmartSavingModeWhenCharging(boolean z);

    public abstract boolean setUltraPowerSaveMode(boolean z);
}
