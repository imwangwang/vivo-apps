package android.app;

import android.annotation.UnisocSystemApi;
import android.content.Context;
import android.os.Build;
import android.util.UniFrameworkComponentFactory;

@UnisocSystemApi
/* loaded from: classes.dex */
public class UnisocDynamicDebugManager {
    public static final String DEBUG_KEY_ALARM_DEBUG = "key_debug_alarm_debug";
    public static final String DEBUG_KEY_AMS_ACTIVITY = "key_debug_ams_activity";
    public static final String DEBUG_KEY_AMS_ALLOWLIST = "key_debug_ams_allowlist";
    public static final String DEBUG_KEY_AMS_ANR = "key_debug_ams_anr";
    public static final String DEBUG_KEY_AMS_BACKUP = "key_debug_ams_backup";
    public static final String DEBUG_KEY_AMS_BROADCAST = "key_debug_ams_broadcast";
    public static final String DEBUG_KEY_AMS_COMPACTION = "key_debug_ams_compaction";
    public static final String DEBUG_KEY_AMS_CONTENT_PROVIDER = "key_debug_ams_provider";
    public static final String DEBUG_KEY_AMS_DUMP = "key_debug_ams_dump";
    public static final String DEBUG_KEY_AMS_MEMORY_TRIM = "key_debug_ams_memory_trim";
    public static final String DEBUG_KEY_AMS_MESSAGES = "key_debug_ams_messages";
    public static final String DEBUG_KEY_AMS_NETWORK = "key_debug_ams_network";
    public static final String DEBUG_KEY_AMS_PERMISSION = "key_debug_ams_permission";
    public static final String DEBUG_KEY_AMS_POWER = "key_debug_ams_power";
    public static final String DEBUG_KEY_AMS_PROCESS = "key_debug_ams_process";
    public static final String DEBUG_KEY_AMS_RECENT = "key_debug_ams_recent";
    public static final String DEBUG_KEY_AMS_SERVICE = "key_debug_ams_service";
    public static final String DEBUG_KEY_AMS_TRANSITION = "key_debug_ams_transition";
    public static final String DEBUG_KEY_AMS_UID = "key_debug_ams_uid";
    public static final String DEBUG_KEY_AMS_USAGE = "key_debug_ams_usage";
    public static final String DEBUG_KEY_INPUT_DEBUG = "key_debug_input_debug";
    public static final String DEBUG_KEY_INPUT_METHOD_DEBUG = "key_debug_inputmethod_debug";
    public static final String DEBUG_KEY_PMS_DEBUG = "key_debug_pms_debug";
    public static final String DEBUG_KEY_RESTART_WORK = "key_debug_restart_work_config";
    public static final String DEBUG_KEY_SURFACE_DUMP = "key_debug_surface_dump";
    public static final String DEBUG_KEY_SYSTEMUI_DEBUG = "key_debug_systemui_debug";
    public static final String DEBUG_KEY_VIEW_DRAW = "key_debug_view_draw";
    public static final String DEBUG_KEY_VIEW_FOCUS = "key_debug_view_focus";
    public static final String DEBUG_KEY_VIEW_HWACC = "key_debug_view_hwacc";
    public static final String DEBUG_KEY_VIEW_INPUT = "key_debug_view_input";
    public static final String DEBUG_KEY_VIEW_LAYOUT = "key_debug_view_layout";
    public static final String DEBUG_KEY_VIEW_LIFECYCLE = "key_debug_view_lifecycle";
    public static final String DEBUG_KEY_VIEW_MEASURE = "key_debug_view_measure";
    public static final String DEBUG_KEY_VIEW_SCHEDULE_TRAVERSALS = "key_debug_view_schedule_traversals";
    public static final String DEBUG_KEY_VIEW_SURFACE = "key_debug_view_surface";
    public static final String DEBUG_KEY_VIEW_SURFACEVIEW = "key_debug_view_surfaceview";
    public static final String DEBUG_KEY_WINDOW_DUMP = "key_debug_wms_dump";
    public static final String DEBUG_KEY_WMS_ANIMATION = "key_debug_wms_animation";
    public static final String DEBUG_KEY_WMS_CONFIGURATIONS = "key_debug_wms_configurations";
    public static final String DEBUG_KEY_WMS_DISPLAY = "key_debug_wms_display";
    public static final String DEBUG_KEY_WMS_DRAW = "key_debug_wms_draw";
    public static final String DEBUG_KEY_WMS_INPUT = "key_debug_wms_input";
    public static final String DEBUG_KEY_WMS_LAYERS = "key_debug_wms_layers";
    public static final String DEBUG_KEY_WMS_LAYOUT = "key_debug_wms_layout";
    public static final String DEBUG_KEY_WMS_POWER = "key_debug_wms_power";
    public static final String DEBUG_KEY_WMS_PROTO = "key_debug_wms_proto";
    public static final String DEBUG_KEY_WMS_SCREEN_SHOT = "key_debug_wms_screen_shot";
    public static final String DEBUG_KEY_WMS_SHOW = "key_debug_wms_show";
    public static final String DEBUG_KEY_WMS_STARTING_WINDOW = "key_debug_wms_starting_window";
    public static final String DEBUG_KEY_WMS_TASK = "key_debug_wms_task";
    public static final String DEBUG_KEY_WMS_VISIBILITY = "key_debug_wms_visibility";
    public static final String DEBUG_KEY_WMS_WALLPAPER = "key_debug_wms_wallpaper";
    public static final String DUMPSYS_ACTIVITY_PROPERTY = "activity";
    public static final int DUMPSYS_EVENT_ACTIVITY = 1;
    public static final int DUMPSYS_EVENT_SURFACE_FLINGER = 3;
    public static final String DUMPSYS_SURFACE_FLINGER_PROPERTY = "sf";
    public static final String DUMPSYS_WINDOW_PROPERTY = "window";
    private static final boolean IS_USER_BUILD = Build.IS_USER;
    private static final String TAG = "UnisocDynamicDebugManager";
    private static UnisocDynamicDebugManager sInstance;

    public static UnisocDynamicDebugManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeUnisocDynamicDebugManager(context);
        }
        return sInstance;
    }

    public UnisocDynamicDebugManager(Context context) {
    }

    public void addDumpsysEventListener(DumpsysEventListener listener) {
    }

    public void removeDumpsysEventListener(DumpsysEventListener listener) {
    }

    public boolean setDynamicDebugState(int debugType, boolean debugState) {
        return false;
    }

    public boolean getDynamicDebugState(int debugType) {
        return false;
    }
}
