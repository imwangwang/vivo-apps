package vivo.app.pem;

import android.os.Bundle;

/* loaded from: classes5.dex */
public abstract class AbsVivoEventManager {
    public static final String E_ACTIVE_SERVICE = "POWER_ID_ACTIVITY_SERVICE";
    public static final String E_ACTIVITY = "POWER_ID_ACTIVITY";
    public static final String E_ACTIVITY_LIFECYCLE = "POWER_ID_ACTIVITY_LIFECYCLE";
    public static final String E_ACTIVITY_PAUSED = "POWER_ID_ACTIVITY_PAUSED";
    public static final String E_ACTIVITY_RESUMED = "POWER_ID_ACTIVITY_RESUMED";
    public static final String E_ACT_HIDE = "POWER_ID_ACT_HIDE";
    public static final String E_ACT_SHOW = "POWER_ID_ACT_SHOW";
    public static final String E_ACT_TYPE = "POWER_ID_ACT_TYPE";
    public static final String E_ADD_WIN = "POWER_ID_ADD_WIN";
    public static final String E_AMBIENT_LIGHT = "POWER_ID_AMBIENT_LIGHT";
    public static final String E_APP_ALARM = "POWER_ID_APP_ALARM_WAKE";
    public static final String E_APP_COMPILE_STAT = "POWER_ID_APP_COMPILE_STAT";
    public static final String E_APP_COMPILE_STAT_READY = "POWER_ID_APP_COMPILE_STAT_READY";
    public static final String E_AUDIO_CALLSTATE = "POWER_ID_AUDIO_CALLSTATE";
    public static final String E_AUDIO_DEVICE = "POWER_ID_AUDIO_DEVICE";
    public static final String E_AUDIO_STATE = "POWER_ID_AUDIO_STATE";
    public static final String E_BATTERY_LEVEL = "POWER_ID_BATTERY_LEVEL";
    public static final String E_BATTERY_PLUG = "POWER_ID_CHARGE_STATE";
    public static final String E_BRIGHTNESS = "POWER_ID_BRIGHTNESS";
    public static final String E_BT_FILE = "POWER_ID_BT_FILE";
    public static final String E_CAMERA_FPS = "POWER_ID_CAMERA_FPS";
    public static final String E_CAMERA_SIZE = "POWER_ID_CAMERA_SIZE";
    public static final String E_CAMERA_STATE = "POWER_ID_CAMERA_STATE";
    public static final String E_CHARGE_STATUS = "POWER_ID_CHARGE_STATUS";
    public static final String E_CHG = "POWER_ID_CHG";
    public static final String E_DOCKED = "POWER_ID_DOCKED";
    public static final String E_DOWNLOAD_STATE = "POWER_ID_DOWNLOAD_STATE";
    public static final String E_DRAW_CNT = "POWER_ID_DRAW_CNT";
    public static final String E_FLASHLIGHT_CAMERA = "POWER_ID_FLASHLIGHT_CAMERA";
    public static final String E_FPS = "POWER_ID_FPS";
    public static final String E_FREEFORM = "POWER_ID_FREEFORM";
    public static final String E_FROZEN_DATA = "POWER_ID_FROZEN_DATA";
    public static final String E_GPS_REMOVE = "POWER_ID_GPS_REMOVE";
    public static final String E_GPS_REQUEST = "POWER_ID_GPS_REQUEST";
    public static final String E_GPS_STATE = "POWER_ID_GPS";
    public static final String E_HBM_STATE = "POWER_ID_HBM_STATE";
    public static final String E_INPUT = "POWER_ID_INPUT";
    public static final String E_MULTI_WIN = "POWER_ID_MULTI_WIN";
    public static final String E_NETD_TIME = "POWER_ID_NETD_TIME";
    public static final String E_PIE_READY = "POWER_ID_PIE_READY";
    public static final String E_PIP = "POWER_ID_PIP";
    public static final String E_PROCESS_ADD = "POWER_ID_PROCESS_ADD";
    public static final String E_PROCESS_REMOVE = "POWER_ID_PROCESS_REMOVE";
    public static final String E_PROC_START = "POWER_ID_PROC_START";
    public static final String E_RECENT_TASK_NOTE = "POWER_ID_RECENT_TASK_NOTE";
    public static final String E_RECORD_STATE = "POWER_ID_RECORD_STATE";
    public static final String E_REMOVE_WIN = "POWER_ID_REMOVE_WIN";
    public static final String E_RESET = "POWER_ID_RESET";
    public static final String E_SCREEN_AOD = "POWER_ID_AOD";
    public static final String E_SCREEN_NITS = "POWER_ID_NITS";
    public static final String E_SCREEN_STATE = "POWER_ID_SCREEN_STATE";
    public static final String E_SENSOR_ENABLE = "POWER_ID_SENSOR_ENABLE";
    public static final String E_SENSOR_REGISTER = "POWER_ID_SENSOR_REGISTER";
    public static final String E_SENSOR_START = "POWER_ID_SENSOR_START";
    public static final String E_SENSOR_STOP = "POWER_ID_SENSOR_STOP";
    public static final String E_SHUTDOWN = "POWER_ID_SHUTDOWN";
    public static final String E_SUSPEND = "POWER_ID_SUSPEND";
    public static final String E_TOUCH_EVENT = "POWER_ID_TOUCH";
    public static final String E_TOUCH_SCREEN = "POWER_ID_TOUCH_SCREEN";
    public static final String E_VIDEO_FRAME = "POWER_ID_VIDEO_FRAME";
    public static final String E_VIDEO_STATE = "POWER_ID_VIDEO_STATE";
    public static final String E_VIDEO_SURFACE_CHANGED = "POWER_ID_VIDEO_SURFACE_CHANGED";
    public static final String E_VPN = "POWER_ID_VPN";
    public static final String E_WALLPAPER = "POWER_ID_WALLPAPER";
    public static final String E_WIFI_SCAN_END = "POWER_ID_WIFI_SCAN_END";
    public static final String E_WIFI_SCAN_START = "POWER_ID_WIFI_SCAN_START";
    public static final String E_WIN_HIDE = "POWER_ID_WIN_HIDE";
    public static final String E_WIN_SHOW = "POWER_ID_WIN_SHOW";

    public abstract void getAllStats();

    public abstract String getStats(String str);

    public abstract void noteEvent(String str, String str2);

    public abstract void registerEventsListener(String str, String[] strArr, IVivoEventCallback iVivoEventCallback);

    public abstract void unregisterEventsListener(IVivoEventCallback iVivoEventCallback);

    public abstract void updateConfig(String str, Bundle bundle);
}
