package android.adaptiveauth;

/* loaded from: classes.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    @Override // android.adaptiveauth.FeatureFlags
    public boolean enableAdaptiveAuth() {
        return true;
    }

    @Override // android.adaptiveauth.FeatureFlags
    public boolean reportBiometricAuthAttempts() {
        return false;
    }
}
