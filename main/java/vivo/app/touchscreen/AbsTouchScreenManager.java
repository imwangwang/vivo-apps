package vivo.app.touchscreen;

/* loaded from: classes5.dex */
public abstract class AbsTouchScreenManager {
    public abstract void TouchscreenLcdBacklightStateSet(String str, int i, int i2);

    public abstract void TouchscreenLcdBacklightStateSet(boolean z);

    public abstract int TouchscreenSetFingerGestureSwitch(int i);

    public abstract int touchScreenCallingSwitch(int i);

    public abstract int touchScreenClockZoneSet(int[] iArr);

    public abstract int touchScreenEdgeRejectZoneSet(int i, int i2, int[] iArr, boolean z);

    public abstract int touchScreenEdgeRejectionLyingGet();

    public abstract int touchScreenEdgeRejectionSceneGet();

    public abstract void touchScreenEnterHighRate(int i);

    public abstract void touchScreenEnterLeatherCoverMode(String str, int i);

    public abstract String touchScreenGetHigtRateList();

    public abstract int touchScreenGlovesModeSwitch(int i);

    public abstract void touchScreenPhoneStateSet(String str);

    public abstract void touchScreenSetFingerprint(boolean z, int i);

    public abstract int touchScreenSupportHighRateMode();

    public abstract String touchServiceInformationGet(String str);

    public abstract void touchscreenAccStateSet(int i);

    public abstract void touchscreenForceNormalModeEnable(int i, boolean z);
}
