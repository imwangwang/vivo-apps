package com.android.input.flags;

import android.content.Context;
import android.provider.DeviceConfig;

/* loaded from: classes4.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    private static boolean accessibility_is_cached = false;
    private static boolean input_is_cached = false;
    private static boolean hidePointerIndicatorsForSecureWindows = true;

    private void load_overrides_accessibility() {
        try {
            DeviceConfig.getProperties(Context.ACCESSIBILITY_SERVICE, new String[0]);
            accessibility_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace accessibility from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    private void load_overrides_input() {
        try {
            DeviceConfig.Properties properties = DeviceConfig.getProperties("input", new String[0]);
            hidePointerIndicatorsForSecureWindows = properties.getBoolean(Flags.FLAG_HIDE_POINTER_INDICATORS_FOR_SECURE_WINDOWS, true);
            input_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace input from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean a11yCrashOnInconsistentEventStream() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean deviceAssociations() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean disableRejectTouchOnStylusHover() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableGesturesLibraryTimerProvider() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableInboundEventVerification() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableInputEventTracing() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableInputFilterRustImpl() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableKeyboardClassifier() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableMultiDeviceInput() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableMultiDeviceSameWindowStream() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableNewMousePointerBallistics() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableOutboundEventVerification() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enablePredictionPruningViaJerkThresholding() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableTouchpadFlingStop() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableTouchpadTypingPalmRejection() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean enableV2TouchpadTypingPalmRejection() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean hidePointerIndicatorsForSecureWindows() {
        if (!input_is_cached) {
            load_overrides_input();
        }
        return hidePointerIndicatorsForSecureWindows;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean inputDeviceViewBehaviorApi() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean overrideKeyBehaviorPermissionApis() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean rateLimitUserActivityPokeInDispatcher() {
        return false;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean removePointerEventTrackingInWm() {
        return true;
    }

    @Override // com.android.input.flags.FeatureFlags
    public boolean reportPalmsToGesturesLibrary() {
        return true;
    }
}
