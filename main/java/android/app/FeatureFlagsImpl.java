package android.app;

import android.provider.DeviceConfig;

/* loaded from: classes.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    private static boolean backstage_power_is_cached = false;
    private static boolean globalintl_is_cached = false;
    private static boolean multitasking_is_cached = false;
    private static boolean preload_safety_is_cached = false;
    private static boolean system_performance_is_cached = false;
    private static boolean systemui_is_cached = false;
    private static boolean wear_sysui_is_cached = false;
    private static boolean sortSectionByTime = true;

    private void load_overrides_backstage_power() {
        try {
            DeviceConfig.getProperties("backstage_power", new String[0]);
            backstage_power_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace backstage_power from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_globalintl() {
        try {
            DeviceConfig.getProperties("globalintl", new String[0]);
            globalintl_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace globalintl from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_multitasking() {
        try {
            DeviceConfig.getProperties("multitasking", new String[0]);
            multitasking_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace multitasking from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_preload_safety() {
        try {
            DeviceConfig.getProperties("preload_safety", new String[0]);
            preload_safety_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace preload_safety from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_system_performance() {
        try {
            DeviceConfig.getProperties("system_performance", new String[0]);
            system_performance_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace system_performance from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_systemui() {
        try {
            DeviceConfig.Properties properties = DeviceConfig.getProperties("systemui", new String[0]);
            sortSectionByTime = properties.getBoolean(Flags.FLAG_SORT_SECTION_BY_TIME, true);
            systemui_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace systemui from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_wear_sysui() {
        try {
            DeviceConfig.getProperties("wear_sysui", new String[0]);
            wear_sysui_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace wear_sysui from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    @Override // android.app.FeatureFlags
    public boolean apiRichOngoing() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean apiTvextender() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean appRestrictionsApi() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean appStartInfo() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean appStartInfoTimestamps() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean bicClient() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean categoryVoicemail() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean checkAutogroupBeforePost() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean cleanUpSpansAndNewLines() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean clearDnsCacheOnNetworkRulesUpdate() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean compactHeadsUpNotification() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean compactHeadsUpNotificationReply() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean enableFgsTimeoutCrashBehavior() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean enableNightModeBinderCache() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean enablePipUiStateCallbackOnEntering() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean evenlyDividedCallStyleActionLayout() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean gateFgsTimeoutAnrBehavior() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean getBindingUidImportance() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean introduceNewServiceOntimeoutCallback() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean keyguardPrivateNotifications() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean lifetimeExtensionRefactor() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean modesApi() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean modesUi() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean notificationChannelVibrationEffectApi() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean notificationExpansionOptional() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean notificationsUseAppIcon() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean notificationsUseAppIconInRow() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean notificationsUseMonochromeAppIcon() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean pinnerServiceClientApi() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean redactSensitiveContentNotificationsOnLockscreen() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean removeRemoteViews() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean restrictAudioAttributesAlarm() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean restrictAudioAttributesCall() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean restrictAudioAttributesMedia() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean secureAllowlistToken() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean skipBgMemTrimOnFgApp() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean sortSectionByTime() {
        if (!systemui_is_cached) {
            load_overrides_systemui();
        }
        return sortSectionByTime;
    }

    @Override // android.app.FeatureFlags
    public boolean systemTermsOfAddressEnabled() {
        return true;
    }

    @Override // android.app.FeatureFlags
    public boolean uidImportanceListenerForUids() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean updateRankingTime() {
        return false;
    }

    @Override // android.app.FeatureFlags
    public boolean visitPersonUri() {
        return false;
    }
}
