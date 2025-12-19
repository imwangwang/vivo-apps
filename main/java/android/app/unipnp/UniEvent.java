package android.app.unipnp;

import android.app.unipnp.parcel.UniEventData;
import android.os.Bundle;

/* loaded from: classes.dex */
public class UniEvent {
    public static final String CALLBACK_FLING_EVENT = "callback_fling_event";
    public static final String UNIENENT_NOTIFICATION_POST = "unievent_notificaion_post";
    public static final String UNIENENT_NOTIFICATION_REMOVE = "unievent_notificaion_remove";
    public static final String UNIEVENT_ACTIVITY_FINISH = "unievent_activity_finish";
    public static final String UNIEVENT_ACTIVITY_FOCUSED = "unievent_focus_activity";
    public static final String UNIEVENT_ACTIVITY_LAUNCHDONE = "unievent_activity_launchdone";
    public static final String UNIEVENT_ACTIVITY_PAUSED = "unievent_activity_paused";
    public static final String UNIEVENT_ACTIVITY_PRESTART = "unievent_activity_prestart";
    public static final String UNIEVENT_ACTIVITY_RESTART = "unievent_activity_restart";
    public static final String UNIEVENT_ACTIVITY_RESUMED = "unievent_activity_resumed";
    public static final String UNIEVENT_ACTIVITY_START = "unievent_activity_start";
    public static final String UNIEVENT_ACTIVITY_START_FROM_RENCENT = "unievent_activity_start_from_rencent";
    public static final String UNIEVENT_ACTIVITY_STOP = "unievent_activity_stop";
    public static final String UNIEVENT_APP_ANIM = "unievent_app_anim";
    public static final String UNIEVENT_APP_FREEZE_STATUS = "unievent_app_freeze_status";
    public static final String UNIEVENT_APP_STATUS = "unievent_app_status";
    public static final String UNIEVENT_APP_STATUS_START = "unievent_app_status_start";
    public static final String UNIEVENT_AUDIO = "unievent_audio";
    public static final String UNIEVENT_AUDIO_CODEC = "unievent_audio_mediacodec";
    public static final String UNIEVENT_AUDIO_PAUSE_THREAD_INFO = "unievent_audio_pause_thread_info";
    public static final String UNIEVENT_AUDIO_START_THREAD_INFO = "unievent_audio_start_thread_info";
    public static final String UNIEVENT_AUDIO_STOP_THREAD_INFO = "unievent_audio_stop_thread_info";
    public static final String UNIEVENT_AUTHENTICATED_FALSE = "unievent_authenticated_false";
    public static final String UNIEVENT_CALL_STATE_IDLE = "unievent_call_state_idle";
    public static final String UNIEVENT_CALL_STATE_OFFHOOK = "unievent_call_state_offhook";
    public static final String UNIEVENT_CALL_STATE_RINGING = "unievent_call_state_ringing";
    public static final String UNIEVENT_CONFIGURATION_CHANGED = "unievent_configuration_changed";
    public static final String UNIEVENT_CORE_TEXT = "unievent_core_text";
    public static final String UNIEVENT_CPU_UTILISATION = "unievent_cpu_utilisation";
    public static final String UNIEVENT_DEVICE_USB_PLUGGED = "unievent_device_usb_plugged";
    public static final String UNIEVENT_DISPLAY_CHANGED = "unievent_display_changed";
    public static final String UNIEVENT_FACEUNLOCK = "unievent_faceunlock";
    public static final String UNIEVENT_FENCE_DURATION = "unievent_fence_duration";
    public static final String UNIEVENT_FINGERPRINT_ACQUIRED_GOOD = "unievent_fingerprint_acquired_good";
    public static final String UNIEVENT_FINISH_USER_UNLOCKED = "unievent_finish_user_unlocked";
    public static final String UNIEVENT_FLING_EVENT = "unievent_fling_event";
    public static final String UNIEVENT_FPS_APP_TRANSITION_FINISHED = "unievent_fps_app_transition_finished";
    public static final String UNIEVENT_FRAME_COMPOSITE_TIME = "unievent_frame_composite_time";
    public static final String UNIEVENT_FRAME_DO_FRAME_TIME = "unievent_frame_do_frame_time";
    public static final String UNIEVENT_FRAME_DRAW_INFO = "unievent_frame_draw_info";
    public static final String UNIEVENT_FRAME_INFO = "unievent_frame_info";
    public static final String UNIEVENT_INSTRUMENTATION_CHANGED = "unievent_instrumentation_changed";
    public static final String UNIEVENT_JOB_STATE_CHANGED = "unievent_job_state_changed";
    public static final String UNIEVENT_KEYGUARD_GOINGAWAY = "unievent_keyguard_goingaway";
    public static final String UNIEVENT_KEYGUARD_GOINGAWAY_REMOVED = "unievent_keyguard_goingaway_removed";
    public static final String UNIEVENT_LMKD_KILLER = "unievent_lmkd_killer";
    public static final String UNIEVENT_LOCALE_CHANGED = "unievent_locale_changed";
    public static final String UNIEVENT_LOCATION_CHANGED = "unievent_location_changed";
    public static final String UNIEVENT_LOCATION_START = "unievent_location_start";
    public static final String UNIEVENT_LOCATION_STOP = "unievent_location_stop";
    public static final String UNIEVENT_MEDIA_SCREENRECORD_END = "unievent_media_screenrecord_end";
    public static final String UNIEVENT_MEDIA_SCREENRECORD_START = "unievent_media_screenrecord_start";
    public static final String UNIEVENT_MEM_PRESSURE = "unievent_memory_pressure";
    public static final String UNIEVENT_MOTION_EVENT = "unievent_motion_event";
    public static final String UNIEVENT_ORIENTATION_CHANGED = "unievent_orientation_changed";
    public static final String UNIEVENT_PACKAGE_REMOVED = "unievent_package_removed";
    public static final String UNIEVENT_PEAK_REFRESH_RATE = "unievent_peak_refresh_rate";
    public static final String UNIEVENT_PIP_MODE_ENTER = "unievent_pip_mode_enter";
    public static final String UNIEVENT_PIP_MODE_EXIT = "unievent_pip_mode_exit";
    public static final String UNIEVENT_PSI_IO_PRESSURE = "unievent_psi_io_pressure";
    public static final String UNIEVENT_RESTART_APP = "unievent_restart_app";
    public static final String UNIEVENT_SAVE_TRACE = "unievent_save_trace";
    public static final String UNIEVENT_SAVE_TRACE_THREE_FINGERS = "threefingersdownslide";
    public static final String UNIEVENT_SCREEN_OFF = "unievent_screen_off";
    public static final String UNIEVENT_SCREEN_OFF_HIGH_CURRENT = "unievent_screen_off_high_current";
    public static final String UNIEVENT_SCREEN_ON = "unievent_screen_on";
    public static final String UNIEVENT_SCROLLABLE_VIEW = "unievent_scrollable_view";
    public static final String UNIEVENT_SENSOR = "unievent_sensor";
    public static final String UNIEVENT_SHUTDOWN = "unievent_shutdown";
    public static final String UNIEVENT_SPLITSCREEN_MODE_ENTER = "unievent_splitscreen_mode_enter";
    public static final String UNIEVENT_SPLITSCREEN_MODE_EXIT = "unievent_splitscreen_mode_exit";
    public static final String UNIEVENT_SPRD_CHANGE_DISPLAY_CONFIG = "unievent_sprd_change_display_config";
    public static final String UNIEVENT_START_TRACE = "unievent_start_trace";
    public static final String UNIEVENT_STATUS_BAR_EXPANDED = "unievent_status_bar_expanded";
    public static final String UNIEVENT_STATUS_BAR_NONE_EXPANDED = "unievent_status_bar_none_expanded";
    public static final String UNIEVENT_STOP_TRACE = "unievent_stop_trace";
    public static final String UNIEVENT_SYSTEMUI_DOWN_END = "unievent_systemui_down_end";
    public static final String UNIEVENT_SYSTEMUI_DOWN_START = "unievent_systemui_down_start";
    public static final String UNIEVENT_SYSTEMUI_INIT = "unievent_systemui_init";
    public static final String UNIEVENT_SYSTEM_IDLE_STATE = "unievent_system_idle_state";
    public static final String UNIEVENT_THERMAL_CHANGE = "unievent_thermal_change";
    public static final String UNIEVENT_UID_REMOVED = "unievent_uid_removed";
    public static final String UNIEVENT_UID_STATE_CHANGED = "unievent_uid_state_changed";
    public static final String UNIEVENT_USERSPACE_WAKELOCK = "unievent_userspace_wakelock";
    public static final String UNIEVENT_USER_CHANGED = "unievent_user_changed";
    public static final String UNIEVENT_VIDEO = "unievent_video";
    public static final String UNIEVENT_VIDEO_MEDIACODEC_FPS = "unievent_video_mediacodec_fps";
    public static final String UNIEVENT_VSYNC_TIMESTAMPS = "unievent_vsync_timestamps";

    public static void reportEvent(String eventName) {
        reportEvent(eventName, "", null);
    }

    public static void reportEvent(String eventName, String data) {
        reportEvent(eventName, data, null);
    }

    public static void reportEvent(String eventName, String data, Bundle bundle) {
        UnisocUnionManager.getInstance().reportEvent(UniEventData.obtain(eventName, data, bundle));
    }
}
