package android.os;

import android.util.Slog;

/* loaded from: classes3.dex */
public class AgingUtils {
    public static final int AGING_STORAGE_LEVEL_CRITICAL = 3;
    public static final int AGING_STORAGE_LEVEL_LOW = 2;
    public static final int AGING_STORAGE_LEVEL_MEDIUM = 1;
    public static final int AGING_STORAGE_LEVEL_NORMAL = 0;
    private static final int APP_INSTALL_POLICY;
    private static final int APP_STARTUP_POLICY;
    public static final int FLAG_APP_INSTALL_DEXOPT_POLICY = 2;
    public static final int FLAG_APP_INSTALL_POWER_HINT_POLICY = 1;
    public static final int FLAG_APP_STARTUP_ANIM_POLICY = 1;
    public static final int FLAG_APP_STARTUP_FREEZER_POLICY = 2;
    public static final int FLAG_APP_STARTUP_MEM_POLICY = 4;
    public static final int FLAG_APP_STARTUP_PINNER_POLICY = 32;
    public static final int FLAG_APP_STARTUP_PRELOAD_POLICY = 8;
    public static final int FLAG_APP_STARTUP_SCHED_POLICY = 16;
    public static final int FLAG_APP_STRATUP_FULL_POLICY = 16777215;
    public static final int FLAG_FULL_POLICY = 16777215;
    public static final int FLAG_NO_POLICY = 0;
    public static final boolean IS_ANTI_AGING_ENABLED;
    public static final boolean IS_BOOT_POLICY_ENABLED;
    public static final boolean IS_FSTRIM_ENABLED;
    public static final String PROPERTY_AGING_STATE = "persist.sys.anti_aging.aging_state";
    public static final String PROPERTY_AGING_STATE_MOCK = "persist.sys.anti_aging.aging_state_mock";
    public static final String PROPERTY_ANTI_AGING_EABLED = "persist.sys.anti_aging.enabled";
    public static final String PROPERTY_APP_INSTALL = "persist.sys.anti_aging.app_install_policy";
    public static final String PROPERTY_APP_STARTUP = "persist.sys.anti_aging.app_startup_policy";
    public static final String PROPERTY_BOOT_POLICY = "persist.sys.anti_aging.boot_policy";
    public static final String PROPERTY_FSTRIM_ENABLE = "persist.sys.anti_aging.fstrim_enable";
    public static final String PROPERTY_ZYGOTE_PRELOAD_THREADS = "persist.sys.anti_aging.zygote_preload_threads";
    private static final String TAG = "AgingUtils";

    static {
        boolean z = false;
        IS_ANTI_AGING_ENABLED = !SystemProperties.getBoolean("ro.config.low_ram", false) && SystemProperties.getBoolean(PROPERTY_ANTI_AGING_EABLED, true);
        APP_STARTUP_POLICY = SystemProperties.getInt(PROPERTY_APP_STARTUP, 16777215);
        APP_INSTALL_POLICY = SystemProperties.getInt(PROPERTY_APP_INSTALL, 16777215);
        IS_BOOT_POLICY_ENABLED = IS_ANTI_AGING_ENABLED && SystemProperties.getBoolean(PROPERTY_BOOT_POLICY, false);
        if (IS_ANTI_AGING_ENABLED && SystemProperties.getBoolean(PROPERTY_FSTRIM_ENABLE, true)) {
            z = true;
        }
        IS_FSTRIM_ENABLED = z;
    }

    public static int getAppStartupPolicy() {
        if (!IS_ANTI_AGING_ENABLED) {
            return 0;
        }
        return APP_STARTUP_POLICY;
    }

    public static int getAppInstallPolicy() {
        return APP_INSTALL_POLICY;
    }

    public static int getAgingState() {
        return SystemProperties.getInt(PROPERTY_AGING_STATE, 0);
    }

    public static void setAgingState(int level) {
        if (level < 0 || level > 3) {
            Slog.w(TAG, "the level: " + level + " is invalid!!");
        } else if (SystemProperties.getBoolean(PROPERTY_AGING_STATE_MOCK, false)) {
            Slog.d(TAG, "PROPERTY_AGING_STATE_MOCK is enable, reject adjust");
        } else {
            SystemProperties.set(PROPERTY_AGING_STATE, String.valueOf(level));
        }
    }
}
