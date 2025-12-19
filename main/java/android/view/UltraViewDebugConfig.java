package android.view;

import android.os.SystemProperties;
import android.os.ufw.UltraFrameworkComponentFactory;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class UltraViewDebugConfig {
    private static final String PERSIST_CHOREOGRAPHER = "persist.choreographer.";
    protected static final String PERSIST_DEBUG = "persist.debug.";
    private static UltraViewDebugConfig sInstance;
    private static String INPUT_METHOD_SERVICE = "persist.debug.ims";
    private static String INPUT_METHOD_MANAGER = "persist.debug.imm";
    public static boolean DEBUG_IMS = SystemProperties.getBoolean(INPUT_METHOD_SERVICE, false);
    public static boolean DEBUG_IMM = SystemProperties.getBoolean(INPUT_METHOD_MANAGER, false);
    private static final String PROPERTY_DEBUG_CHOREOGRAPHER_JANK = "persist.choreographer.janklog";
    public static boolean DEBUG_CHOREOGRAPHER_JANK = SystemProperties.getBoolean(PROPERTY_DEBUG_CHOREOGRAPHER_JANK, false);
    private static final String PROPERTY_DEBUG_CHOREOGRAPHER_FRAMES = "persist.choreographer.frames";
    public static boolean DEBUG_CHOREOGRAPHER_FRAMES = SystemProperties.getBoolean(PROPERTY_DEBUG_CHOREOGRAPHER_FRAMES, false);
    private static final String PROPERTY_DEBUG_VIEWROOT_AOS_ALL = "persist.debug.viewroot_aos_all";
    public static boolean DEBUG_VIEWROOT_AOS_ALL = SystemProperties.getBoolean(PROPERTY_DEBUG_VIEWROOT_AOS_ALL, false);
    public static boolean DEBUG_DISABLE_HWACC = false;
    public static boolean DEBUG_VIEWROOT_LAYOUT = false;
    public static boolean DEBUG_VIEWROOT_DRAW = false;
    public static boolean DEBUG_LIFECYCLE = false;
    public static boolean DEBUG_INPUT = false;
    public static boolean DEBUG_FOCUS = false;
    public static boolean DEBUG_LAYOUT = false;
    public static boolean DEBUG_DRAW = false;
    public static boolean DEBUG_VISIBILITY = false;
    public static boolean DEBUG_REQUESTLAYOUT = false;
    public static boolean DEBUG_SCHEDULETRAVERSALS = false;
    public static boolean DEBUG_SURFACE = false;
    public static boolean DEBUG_SYSTRACE_MEASURE = false;
    public static boolean DEBUG_SYSTRACE_LAYOUT = false;
    public static boolean DEBUG_SYSTRACE_DRAW = false;

    public static UltraViewDebugConfig getInstance() {
        if (sInstance == null) {
            sInstance = UltraFrameworkComponentFactory.getInstance().makeUltraViewDebugConfig();
        }
        return sInstance;
    }

    public void debugViewRootConstruct() {
    }

    public void debugKeyDispatch(View v, KeyEvent event) {
    }

    public void debugEventHandled(View v, InputEvent event, String handler) {
    }

    public void debugTouchDispatched(View v, MotionEvent event) {
    }

    public void debugOnDrawDone(View v, long start) {
    }

    public long debugOnMeasureStart(View v, int widthMeasureSpec, int heightMeasureSpec, int oldWidthMeasureSpec, int oldHeightMeasureSpec) {
        return -1L;
    }

    public void debugOnMeasureEnd(View v, long logTime) {
    }

    public void debugOnLayoutEnd(View v, long logTime) {
    }

    public void debugViewRemoved(View child, ViewGroup parent, Thread rootThread) {
    }

    public void debugViewGroupChildMeasure(View child, View parent, ViewGroup.MarginLayoutParams lp, int widthUsed, int heightUsed) {
    }

    public void debugViewGroupChildMeasure(View child, View parent, ViewGroup.LayoutParams lp, int widthUsed, int heightUsed) {
    }

    public void debugInputStageDeliverd(Object stage, long time) {
    }

    public void debugInputEventStart(InputEvent event) {
    }

    public void debugInputEventFinished(String logTag, boolean handled, InputEvent event, ViewRootImpl root) {
    }

    public void debugInputDispatchState(InputEvent event, String state) {
    }
}
