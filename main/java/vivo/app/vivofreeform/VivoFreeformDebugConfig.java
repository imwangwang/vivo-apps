package vivo.app.vivofreeform;

import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class VivoFreeformDebugConfig {
    private static final boolean DEBUG = true;
    public static final String EXIT_TAG = "_Exit";
    public static final String MAXIMIZE_TAG = "_Maximize";
    public static final String MINIMIZE_TAG = "_Minimize";
    public static final String MINI_TAG = "_Mini";
    public static final String POSTFIX_KEY = "_Key";
    public static final String RESTORE_TAG = "_Restore";
    public static final String START_TAG = "_Start";
    public static final String TAG_EXIT = "VivoFreeform_Exit";
    public static final String TAG_KEY_EXIT = "VivoFreeform_Exit_Key";
    public static final String TAG_KEY_MAXIMIZE = "VivoFreeform_Maximize_Key";
    public static final String TAG_KEY_MINI = "VivoFreeform_Mini_Key";
    public static final String TAG_KEY_MINIMIZE = "VivoFreeform_Minimize_Key";
    public static final String TAG_KEY_RESTORE = "VivoFreeform_Restore_Key";
    public static final String TAG_KEY_START = "VivoFreeform_Start_Key";
    public static final String TAG_MAXIMIZE = "VivoFreeform_Maximize";
    public static final String TAG_MINI = "VivoFreeform_Mini";
    public static final String TAG_MINIMIZE = "VivoFreeform_Minimize";
    public static final String TAG_RESTORE = "VivoFreeform_Restore";
    public static final String TAG_START = "VivoFreeform_Start";
    public static final String TAG_VIVO_FREEFORM = "VivoFreeform";

    public static class LogVivoFreeform {
        public static void d(String tag, String msg) {
            VSlog.d(tag, msg);
        }
    }
}
