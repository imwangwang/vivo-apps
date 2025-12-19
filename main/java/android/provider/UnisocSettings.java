package android.provider;

/* loaded from: classes3.dex */
public final class UnisocSettings {

    public static final class Global {
        public static final String ACTION_BRIGHTNESS_CHANGE_STATE = "unisoc.action.brightness.state";
        public static final String ACTION_CHANGE_DISPLAY_CONFIG = "unisoc.action.change_display_config";
        public static final String ACTION_CHANGE_SPLIT_SCREEN = "unisoc.action.change_split_screen";
        public static final String ACTION_EXIT_SPLIT_SCREEN = "unisoc.action.exit_split_screen";
        public static final String ACTION_SUPER_RESOLUTION_STATE = "sprd.action.super_resolution_state";
        public static final String AUTO_TIME_GPS = "auto_time_gps";
        public static final String BACKLIGHT_SAVING_POWER = "backlight_saving_power";
        public static final String EASY_ANSWER = "easy_answer";
        public static final String EASY_ANSWER_SWITCH = "easy_answer_switch";
        public static final String EASY_BELL = "easy_bell";
        public static final String EASY_BELL_SWITCH = "easy_bell_switch";
        public static final String EASY_DIAL = "easy_dial";
        public static final String EASY_DIAL_SWITCH = "easy_dial_switch";
        public static final String FINGERPRINT_NOTIFY_SYSTEMUI_WAKEUP = "fingerprint_notify_systemui_wakeup";
        public static final String HANDSFREE_SWITCH = "handsfree_switch";
        public static final String HANDSFREE_SWITCH_SWITCH = "handsfree_switch_switch";
        public static final String INTERNAL_STORAGE_SETTINGS = "com.unisoc.action.STORAGE_CLEAR";
        public static final String LETTERBOX_MODE_STATE = "letterbox_mode_state";
        public static final String LOCK_MUSIC_SWITCH = "lock_music_switch";
        public static final String LOCK_MUSIC_SWITCH_SWITCH = "lock_music_switch_switch";
        public static final String LOCK_TASK_MODE_ON = "lock_task_mode_on";
        public static final String MULTIDISPLAY_INFO = "multidisplay_info";
        public static final String MUSIC_SWITCH = "music_switch";
        public static final String MUSIC_SWITCH_SWITCH = "music_switch_switch";
        public static final String MUTE_ALARMS = "mute_alarms";
        public static final String MUTE_ALARMS_SWITCH = "mute_alarms_switch";
        public static final String MUTE_INCOMING_CALLS = "mute_incoming_calls";
        public static final String MUTE_INCOMING_CALLS_SWITCH = "mute_incoming_calls_switch";
        public static final String NAVBAR_BY_GESTURE = "navbar_by_gesture";
        public static final String ONE_HANDED_MODE_STATE = "one_handed_mode_state";
        public static final String PLAY_CONTROL = "play_control";
        public static final String PLAY_CONTROL_SWITCH = "play_control_switch";
        public static final String POCKET_MODE_ENABLED = "pocket_mode_enabled";
        public static final String POWER_SAVING = "power_saving";
        public static final String POWER_SAVING_SWITCH = "power_saving_switch";
        public static final String QUICK_BROWSE = "quick_browse";
        public static final String QUICK_BROWSE_SWITCH = "quick_browse_switch";
        public static final String SIM_CAPACITY_STATE = "sim_capacity_state";
        public static final String SIM_IMPORTING_STATE = "sim_importing_state";
        public static final String SIM_PRE_SUBID = "sim_pre_subid";
        public static final String SMART_BELL = "smart_bell";
        public static final String SMART_BELL_SWITCH = "smart_bell_switch";
        public static final String SMART_CALL_RECORDER = "smart_call_recorder";
        public static final String SMART_CALL_RECORDER_SWITCH = "smart_call_recorder_switch";
        public static final String SMART_MOTION_ENABLED = "smart_motion_enabled";
        public static final String SR_RESOLUTION_SIZE = "SRFunction_resolution_size";
        public static final String SUPER_RESOLUTION_SF_MODE_ID = "unisoc.super_resolution_sfmode_id";
        public static final String SWITCH_FOR_USB_ACTIVE = "switch_for_usb_active";
        public static final String TOUCH_DISABLE = "touch_disable";
        public static final String TOUCH_DISABLE_SWITCH = "touch_disable_switch";
        public static final String TV_NOTIFICATION_CHANNEL_ID = "unisocdevicestoragemonitor.tv";
        public static final String UNISOC_DISPLAY_REFRESHRATE = "unisoc.display_refreshrate";
        public static final String UNISOC_DISPLAY_RESOLUTION = "unisoc.display_resolution";
        public static final String UNISOC_POINTER_TOUCH_SCREENSHOT = "unisoc_three_pointer_touch_screenshot";
        public static final String UNISOC_REFRESHRATE_PEAK_TYPE = "unisoc_refreshrate_peak_type";
        public static final String UNISOC_RUNTIME_USER_ACTION = "com.unisoc.runtime.USER_ACTION";
        public static final String UNISOC_SCHEDULE_SAVE_ENDTIME = "unisoc_schedule_save_endtime";
        public static final String UNISOC_SCHEDULE_SAVE_STARTTIME = "unisoc_schedule_save_starttime";
        public static final String UNISOC_SCHEDULE_SAVE_SUBMODE = "unisoc_schedule_save_submode";
        public static final String USB_ACTIVATED = "usb_actived";
        public static final String WAIT_SPLITSCREEN_COMPLETE = "wait_for_splitscreen_complete";
        public static final String WIFI_DEVICE_ACCESS = "wifi_device_access";
    }

    public static final class Secure {
        public static final String ASSISTANT_OPENBEFORE_ON = "assistant_openbefore_on";
        public static final String AUTO_TRACE = "auto_trace";
        public static final String CAMERA_DOUBLE_TAP_VOLUMEUP_GESTURE_DISABLED = "camera_double_tap_volumeup_gesture_disabled";
        public static final String COLORINVERSION_OPENBEFORE_ON = "colorinversion_openbefore_on";
        public static final String FACE_UNLOCK_REQUIRE_LIVENESSMODE = "face_unlock_require_livenessmode";
        public static final String NAVBAR_MODE_SETTING = "navbar_mode_setting";
        public static final String UNI_POINTER_SLIDE_SCREENSHOT = "uni_three_pointer_slide_screenshot";
        public static final String UNI_POINTER_TOUCH_SCREENSHOT = "uni_three_pointer_touch_screenshot";
    }

    public static final class System {
        public static final String GS_IMAGE_KEY = "settings_game_enhance_strength";
        public static final String GS_IMAGE_TOGGLE = "settings_game_enhance_switch";
        public static final String GS_LINK_KEY = "settings_game_smart_link";
        public static final String GS_MODEM_KEY = "settings_game_modem_vip";
        public static final String GS_PERFORMANCE_KEY = "settings_game_performance_mode";
        public static final String GS_SDR2HDR_KEY = "settings_game_sdr2hdr_strength";
        public static final String GS_SDR2HDR_TOGGLE = "settings_game_sdr2hdr_switch";
        public static final String GS_WIFI_KEY = "settings_game_wifi_dispatch";
        public static final String NAVIGATION_BAR_CONFIG = "navigationbar_config";
        public static final String NAVIGATION_BAR_SHOW = "show_navigationbar";
        public static final String UNISOC_EXTRA_SHOW_TAPS = "unisoc_extra_showTaps";
    }
}
