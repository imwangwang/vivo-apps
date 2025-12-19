package android.os.unisocpower;

import android.annotation.ContainUnisocSystemApi;
import android.content.Context;
import android.util.UniFrameworkComponentFactory;
import java.util.ArrayList;
import java.util.List;

@ContainUnisocSystemApi
/* loaded from: classes3.dex */
public class PowerManagerEx {
    public static final String ACTION_POWEREX_SAVE_MODE_CHANGED = "android.os.action.POWEREX_SAVE_MODE_CHANGED";
    public static final String EXTRA_POWEREX_SAVE_MODE = "mode";
    public static final String EXTRA_POWEREX_SAVE_PREMODE = "pre-mode";

    @ContainUnisocSystemApi
    public static final int MODE_INVALID = -1;
    public static final int MODE_LOWPOWER = 3;
    public static final int MODE_MAX = 5;
    public static final int MODE_NONE = 5;
    public static final int MODE_PERFORMANCE = 0;
    public static final int MODE_POWERSAVING = 2;
    public static final int MODE_SMART = 1;
    public static final int MODE_ULTRASAVING = 4;
    private static final String TAG = "PowerManagerEx";
    public static final int USER_ACTIVITY_EVENT_WAKEUP = 1000;
    private static PowerManagerEx sInstance;
    Context mContext;

    @ContainUnisocSystemApi
    public static PowerManagerEx getInstance() {
        PowerManagerEx powerManagerEx;
        synchronized (PowerManagerEx.class) {
            if (sInstance == null) {
                sInstance = UniFrameworkComponentFactory.getInstance().getPowerManagerEx();
            }
            powerManagerEx = sInstance;
        }
        return powerManagerEx;
    }

    public boolean isPowerControllerEnabled() {
        return false;
    }

    public void shutdownForAlarm() {
    }

    public void rebootAnimation() {
    }

    public void scheduleButtonLightTimeout(long now) {
    }

    public void setEventUserActivityNeeded(boolean bEventNeeded) {
    }

    public boolean forcePowerSaveMode(boolean mode) {
        return false;
    }

    public boolean setUltraPowerSaveMode(boolean mode) {
        return false;
    }

    public boolean isUltraPowerSaveMode() {
        return false;
    }

    public int getPowerSaveMode() {
        return 1;
    }

    @ContainUnisocSystemApi
    public int getPrePowerSaveMode() {
        return 1;
    }

    @ContainUnisocSystemApi
    public boolean setPowerSaveMode(int mode) {
        return false;
    }

    public int getAutoLowPower_Mode() {
        return 1;
    }

    public boolean setAutoLowPower_Mode(int mode) {
        return false;
    }

    public boolean getAutoLowPower_Enable() {
        return false;
    }

    public boolean setAutoLowPower_Enable(boolean enable) {
        return false;
    }

    public int getAutoLowPower_BattValue() {
        return 15;
    }

    public boolean setAutoLowPower_BattValue(int battValue) {
        return false;
    }

    public boolean getAutoLowPower_ExitWithPower() {
        return false;
    }

    public boolean setAutoLowPower_ExitWithPower(boolean bExit) {
        return false;
    }

    public boolean getSmartSavingModeWhenCharging() {
        return false;
    }

    public boolean setSmartSavingModeWhenCharging(boolean bExit) {
        return false;
    }

    public boolean getSchedule_Enable() {
        return false;
    }

    public boolean setSchedule_Enable(boolean enable) {
        return false;
    }

    public int getSchedule_Mode() {
        return 1;
    }

    public boolean setSchedule_Mode(int mode) {
        return false;
    }

    public int getSchedulePowerMode_StartTime() {
        return 0;
    }

    public boolean setSchedulePowerMode_StartTime(int hour, int minute) {
        return false;
    }

    public int getSchedulePowerMode_EndTime() {
        return 0;
    }

    public boolean setSchedulePowerMode_EndTime(int hour, int minute) {
        return false;
    }

    public AppPowerSaveConfig getAppPowerSaveConfig(String appName) {
        return new AppPowerSaveConfig();
    }

    public int getAppPowerSaveConfigWithType(String appName, int type) {
        return 2;
    }

    public boolean setAppPowerSaveConfig(String appName, AppPowerSaveConfig config) {
        return false;
    }

    public boolean setAppPowerSaveConfigWithType(String appName, int type, int value) {
        return false;
    }

    public boolean setAppPowerSaveConfigListWithType(List<String> appList, int type, int value) {
        return false;
    }

    public int getAppNumWithSpecificConfig(int type, int value) {
        return 0;
    }

    @ContainUnisocSystemApi
    public boolean addAllowedAppInUltraSavingMode(String componentNameStr) {
        return false;
    }

    @ContainUnisocSystemApi
    public boolean delAllowedAppInUltraSavingMode(String componentNameStr) {
        return false;
    }

    @ContainUnisocSystemApi
    public List<String> getAllowedAppListInUltraSavingMode() {
        return new ArrayList();
    }

    public void wakeUpAndBlockScreenOn(long time, int reason, String details, String opPackageName) {
    }

    public void goToSleepWhenScreenOnBlocked(long time, int reason, int flags) {
    }

    public void unblockScreenOn() {
    }
}
