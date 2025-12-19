package android.hardware.display;

import android.Manifest;
import android.app.ActivityThread;
import android.content.pm.ParceledListSlice;
import android.graphics.Point;
import android.hardware.OverlayProperties;
import android.hardware.display.IDisplayManagerCallback;
import android.hardware.display.IVirtualDisplayCallback;
import android.hardware.graphics.common.DisplayDecorationSupport;
import android.media.projection.IMediaProjection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.Surface;

/* loaded from: classes2.dex */
public interface IDisplayManager extends IInterface {
    void acquireColorLock(IBinder iBinder, String str, String str2) throws RemoteException;

    boolean areUserDisabledHdrTypesAllowed() throws RemoteException;

    void connectWifiDisplay(String str) throws RemoteException;

    void connectWifiDisplayWithConfig(Bundle bundle) throws RemoteException;

    int createVirtualDisplay(VirtualDisplayConfig virtualDisplayConfig, IVirtualDisplayCallback iVirtualDisplayCallback, IMediaProjection iMediaProjection, String str) throws RemoteException;

    void disableConnectedDisplay(int i) throws RemoteException;

    void disconnectWifiDisplay() throws RemoteException;

    void enableConnectedDisplay(int i) throws RemoteException;

    void forgetWifiDisplay(String str) throws RemoteException;

    ParceledListSlice getAmbientBrightnessStats() throws RemoteException;

    float getBrightness(int i) throws RemoteException;

    BrightnessConfiguration getBrightnessConfigurationForDisplay(String str, int i) throws RemoteException;

    BrightnessConfiguration getBrightnessConfigurationForUser(int i) throws RemoteException;

    ParceledListSlice getBrightnessEvents(String str) throws RemoteException;

    BrightnessInfo getBrightnessInfo(int i) throws RemoteException;

    BrightnessConfiguration getDefaultBrightnessConfiguration() throws RemoteException;

    DisplayDecorationSupport getDisplayDecorationSupport(int i) throws RemoteException;

    int[] getDisplayIds(boolean z) throws RemoteException;

    DisplayInfo getDisplayInfo(int i) throws RemoteException;

    HdrConversionMode getHdrConversionMode() throws RemoteException;

    HdrConversionMode getHdrConversionModeSetting() throws RemoteException;

    Curve getMinimumBrightnessCurve() throws RemoteException;

    OverlayProperties getOverlaySupport() throws RemoteException;

    int getPreferredWideGamutColorSpaceId() throws RemoteException;

    int getRefreshRateSwitchingType() throws RemoteException;

    Point getStableDisplaySize() throws RemoteException;

    int[] getSupportedHdrOutputTypes() throws RemoteException;

    Display.Mode getSystemPreferredDisplayMode(int i) throws RemoteException;

    int[] getUserDisabledHdrTypes() throws RemoteException;

    Display.Mode getUserPreferredDisplayMode(int i) throws RemoteException;

    WifiDisplayStatus getWifiDisplayStatus() throws RemoteException;

    boolean hasVirtualDisplay(String str) throws RemoteException;

    boolean isMinimalPostProcessingRequested(int i) throws RemoteException;

    boolean isSupportAppHdr() throws RemoteException;

    boolean isUidPresentOnDisplay(int i, int i2) throws RemoteException;

    void overrideHdrTypes(int i, int[] iArr) throws RemoteException;

    void pauseWifiDisplay() throws RemoteException;

    void playWifiDisplay() throws RemoteException;

    void registerAppHdrCallBack(IRemoteCallback iRemoteCallback) throws RemoteException;

    void registerCallback(IDisplayManagerCallback iDisplayManagerCallback) throws RemoteException;

    void registerCallbackWithEventMask(IDisplayManagerCallback iDisplayManagerCallback, long j) throws RemoteException;

    void registerHdrSdrRatioCallback(int i, IRemoteCallback iRemoteCallback) throws RemoteException;

    void releaseColorLock(IBinder iBinder, String str, String str2) throws RemoteException;

    void releaseVirtualDisplay(IVirtualDisplayCallback iVirtualDisplayCallback) throws RemoteException;

    void renameWifiDisplay(String str, String str2) throws RemoteException;

    void requestColorMode(int i, int i2) throws RemoteException;

    void requestDisplayModes(IBinder iBinder, int i, int[] iArr) throws RemoteException;

    boolean requestDisplayPower(int i, boolean z) throws RemoteException;

    void resizeVirtualDisplay(IVirtualDisplayCallback iVirtualDisplayCallback, int i, int i2, int i3) throws RemoteException;

    void resumeWifiDisplay() throws RemoteException;

    void setAppHdrStatus(int i) throws RemoteException;

    void setAreUserDisabledHdrTypesAllowed(boolean z) throws RemoteException;

    void setBrightness(int i, float f) throws RemoteException;

    void setBrightnessConfigurationForDisplay(BrightnessConfiguration brightnessConfiguration, String str, int i, String str2) throws RemoteException;

    void setBrightnessConfigurationForUser(BrightnessConfiguration brightnessConfiguration, int i, String str) throws RemoteException;

    void setCaptureDisplayState(int i) throws RemoteException;

    void setDisplayBrightnessLocked(int i, float f) throws RemoteException;

    void setDisplayIdToMirror(IBinder iBinder, int i) throws RemoteException;

    void setForceDisplayStateOn(int i, boolean z, String str) throws RemoteException;

    void setHdrConversionMode(HdrConversionMode hdrConversionMode) throws RemoteException;

    void setOverrideDisplayBrightness(int i, int i2) throws RemoteException;

    void setOverrideDisplayState(int i, int i2) throws RemoteException;

    void setOverrideDisplayStateWrap(int i, int i2, int i3) throws RemoteException;

    void setRefreshRateSwitchingType(int i) throws RemoteException;

    void setShouldAlwaysRespectAppRequestedMode(boolean z) throws RemoteException;

    void setTemporaryAutoBrightnessAdjustment(float f) throws RemoteException;

    void setTemporaryBrightness(int i, float f) throws RemoteException;

    void setUserDisabledHdrTypes(int[] iArr) throws RemoteException;

    void setUserPreferredDisplayMode(int i, Display.Mode mode) throws RemoteException;

    void setVirtualDisplayState(IVirtualDisplayCallback iVirtualDisplayCallback, boolean z) throws RemoteException;

    void setVirtualDisplaySurface(IVirtualDisplayCallback iVirtualDisplayCallback, Surface surface) throws RemoteException;

    void setWifiDisplayEncodeType(String str) throws RemoteException;

    void setWifiDisplayHDCPEnabled(boolean z) throws RemoteException;

    void setWifiDisplayTransportType(String str) throws RemoteException;

    boolean shouldAlwaysRespectAppRequestedMode() throws RemoteException;

    void startWifiDisplayScan() throws RemoteException;

    void stopWifiDisplayScan() throws RemoteException;

    void unregisterAppHdrCallBack(IRemoteCallback iRemoteCallback) throws RemoteException;

    void unregisterHdrSdrRatioCallback(int i, IRemoteCallback iRemoteCallback) throws RemoteException;

    public static class Default implements IDisplayManager {
        @Override // android.hardware.display.IDisplayManager
        public DisplayInfo getDisplayInfo(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public int[] getDisplayIds(boolean includeDisabled) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean isUidPresentOnDisplay(int uid, int displayId) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void registerCallback(IDisplayManagerCallback callback) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void registerCallbackWithEventMask(IDisplayManagerCallback callback, long eventsMask) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void startWifiDisplayScan() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void stopWifiDisplayScan() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void connectWifiDisplay(String address) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void disconnectWifiDisplay() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void renameWifiDisplay(String address, String alias) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void forgetWifiDisplay(String address) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void pauseWifiDisplay() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void resumeWifiDisplay() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void playWifiDisplay() throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setWifiDisplayHDCPEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setWifiDisplayEncodeType(String encodeType) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setWifiDisplayTransportType(String transportType) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public WifiDisplayStatus getWifiDisplayStatus() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setUserDisabledHdrTypes(int[] userDisabledTypes) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setAreUserDisabledHdrTypesAllowed(boolean areUserDisabledHdrTypesAllowed) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean areUserDisabledHdrTypesAllowed() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public int[] getUserDisabledHdrTypes() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void overrideHdrTypes(int displayId, int[] modes) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void requestColorMode(int displayId, int colorMode) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public int createVirtualDisplay(VirtualDisplayConfig virtualDisplayConfig, IVirtualDisplayCallback callback, IMediaProjection projectionToken, String packageName) throws RemoteException {
            return 0;
        }

        @Override // android.hardware.display.IDisplayManager
        public void resizeVirtualDisplay(IVirtualDisplayCallback token, int width, int height, int densityDpi) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setVirtualDisplaySurface(IVirtualDisplayCallback token, Surface surface) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void releaseVirtualDisplay(IVirtualDisplayCallback token) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setVirtualDisplayState(IVirtualDisplayCallback token, boolean isOn) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public Point getStableDisplaySize() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public ParceledListSlice getBrightnessEvents(String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public ParceledListSlice getAmbientBrightnessStats() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setBrightnessConfigurationForUser(BrightnessConfiguration c, int userId, String packageName) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setBrightnessConfigurationForDisplay(BrightnessConfiguration c, String uniqueDisplayId, int userId, String packageName) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public BrightnessConfiguration getBrightnessConfigurationForDisplay(String uniqueDisplayId, int userId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public BrightnessConfiguration getBrightnessConfigurationForUser(int userId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public BrightnessConfiguration getDefaultBrightnessConfiguration() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean isMinimalPostProcessingRequested(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setTemporaryBrightness(int displayId, float brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setBrightness(int displayId, float brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public float getBrightness(int displayId) throws RemoteException {
            return 0.0f;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setTemporaryAutoBrightnessAdjustment(float adjustment) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public Curve getMinimumBrightnessCurve() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public BrightnessInfo getBrightnessInfo(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public int getPreferredWideGamutColorSpaceId() throws RemoteException {
            return 0;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setUserPreferredDisplayMode(int displayId, Display.Mode mode) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public Display.Mode getUserPreferredDisplayMode(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public Display.Mode getSystemPreferredDisplayMode(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setHdrConversionMode(HdrConversionMode hdrConversionMode) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public HdrConversionMode getHdrConversionModeSetting() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public HdrConversionMode getHdrConversionMode() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public int[] getSupportedHdrOutputTypes() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setShouldAlwaysRespectAppRequestedMode(boolean enabled) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean shouldAlwaysRespectAppRequestedMode() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setRefreshRateSwitchingType(int newValue) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public int getRefreshRateSwitchingType() throws RemoteException {
            return 0;
        }

        @Override // android.hardware.display.IDisplayManager
        public DisplayDecorationSupport getDisplayDecorationSupport(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setDisplayIdToMirror(IBinder token, int displayId) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public OverlayProperties getOverlaySupport() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IDisplayManager
        public void enableConnectedDisplay(int displayId) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void disableConnectedDisplay(int displayId) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean requestDisplayPower(int displayId, boolean on) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void requestDisplayModes(IBinder token, int displayId, int[] modeIds) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setOverrideDisplayState(int displayId, int displayState) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setOverrideDisplayBrightness(int displayId, int brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setForceDisplayStateOn(int displayId, boolean on, String reason) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setOverrideDisplayStateWrap(int displayId, int displayState, int module) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void acquireColorLock(IBinder lock, String tag, String packageName) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void releaseColorLock(IBinder lock, String tag, String packageName) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean hasVirtualDisplay(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void setDisplayBrightnessLocked(int from, float brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void registerHdrSdrRatioCallback(int displayId, IRemoteCallback callBack) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void unregisterHdrSdrRatioCallback(int displayId, IRemoteCallback callBack) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setCaptureDisplayState(int state) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void setAppHdrStatus(int value) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public boolean isSupportAppHdr() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IDisplayManager
        public void registerAppHdrCallBack(IRemoteCallback callBack) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void unregisterAppHdrCallBack(IRemoteCallback callBack) throws RemoteException {
        }

        @Override // android.hardware.display.IDisplayManager
        public void connectWifiDisplayWithConfig(Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IDisplayManager {
        public static final String DESCRIPTOR = "android.hardware.display.IDisplayManager";
        static final int TRANSACTION_acquireColorLock = 68;
        static final int TRANSACTION_areUserDisabledHdrTypesAllowed = 21;
        static final int TRANSACTION_connectWifiDisplay = 8;
        static final int TRANSACTION_connectWifiDisplayWithConfig = 79;
        static final int TRANSACTION_createVirtualDisplay = 25;
        static final int TRANSACTION_disableConnectedDisplay = 61;
        static final int TRANSACTION_disconnectWifiDisplay = 9;
        static final int TRANSACTION_enableConnectedDisplay = 60;
        static final int TRANSACTION_forgetWifiDisplay = 11;
        static final int TRANSACTION_getAmbientBrightnessStats = 32;
        static final int TRANSACTION_getBrightness = 41;
        static final int TRANSACTION_getBrightnessConfigurationForDisplay = 35;
        static final int TRANSACTION_getBrightnessConfigurationForUser = 36;
        static final int TRANSACTION_getBrightnessEvents = 31;
        static final int TRANSACTION_getBrightnessInfo = 44;
        static final int TRANSACTION_getDefaultBrightnessConfiguration = 37;
        static final int TRANSACTION_getDisplayDecorationSupport = 57;
        static final int TRANSACTION_getDisplayIds = 2;
        static final int TRANSACTION_getDisplayInfo = 1;
        static final int TRANSACTION_getHdrConversionMode = 51;
        static final int TRANSACTION_getHdrConversionModeSetting = 50;
        static final int TRANSACTION_getMinimumBrightnessCurve = 43;
        static final int TRANSACTION_getOverlaySupport = 59;
        static final int TRANSACTION_getPreferredWideGamutColorSpaceId = 45;
        static final int TRANSACTION_getRefreshRateSwitchingType = 56;
        static final int TRANSACTION_getStableDisplaySize = 30;
        static final int TRANSACTION_getSupportedHdrOutputTypes = 52;
        static final int TRANSACTION_getSystemPreferredDisplayMode = 48;
        static final int TRANSACTION_getUserDisabledHdrTypes = 22;
        static final int TRANSACTION_getUserPreferredDisplayMode = 47;
        static final int TRANSACTION_getWifiDisplayStatus = 18;
        static final int TRANSACTION_hasVirtualDisplay = 70;
        static final int TRANSACTION_isMinimalPostProcessingRequested = 38;
        static final int TRANSACTION_isSupportAppHdr = 76;
        static final int TRANSACTION_isUidPresentOnDisplay = 3;
        static final int TRANSACTION_overrideHdrTypes = 23;
        static final int TRANSACTION_pauseWifiDisplay = 12;
        static final int TRANSACTION_playWifiDisplay = 14;
        static final int TRANSACTION_registerAppHdrCallBack = 77;
        static final int TRANSACTION_registerCallback = 4;
        static final int TRANSACTION_registerCallbackWithEventMask = 5;
        static final int TRANSACTION_registerHdrSdrRatioCallback = 72;
        static final int TRANSACTION_releaseColorLock = 69;
        static final int TRANSACTION_releaseVirtualDisplay = 28;
        static final int TRANSACTION_renameWifiDisplay = 10;
        static final int TRANSACTION_requestColorMode = 24;
        static final int TRANSACTION_requestDisplayModes = 63;
        static final int TRANSACTION_requestDisplayPower = 62;
        static final int TRANSACTION_resizeVirtualDisplay = 26;
        static final int TRANSACTION_resumeWifiDisplay = 13;
        static final int TRANSACTION_setAppHdrStatus = 75;
        static final int TRANSACTION_setAreUserDisabledHdrTypesAllowed = 20;
        static final int TRANSACTION_setBrightness = 40;
        static final int TRANSACTION_setBrightnessConfigurationForDisplay = 34;
        static final int TRANSACTION_setBrightnessConfigurationForUser = 33;
        static final int TRANSACTION_setCaptureDisplayState = 74;
        static final int TRANSACTION_setDisplayBrightnessLocked = 71;
        static final int TRANSACTION_setDisplayIdToMirror = 58;
        static final int TRANSACTION_setForceDisplayStateOn = 66;
        static final int TRANSACTION_setHdrConversionMode = 49;
        static final int TRANSACTION_setOverrideDisplayBrightness = 65;
        static final int TRANSACTION_setOverrideDisplayState = 64;
        static final int TRANSACTION_setOverrideDisplayStateWrap = 67;
        static final int TRANSACTION_setRefreshRateSwitchingType = 55;
        static final int TRANSACTION_setShouldAlwaysRespectAppRequestedMode = 53;
        static final int TRANSACTION_setTemporaryAutoBrightnessAdjustment = 42;
        static final int TRANSACTION_setTemporaryBrightness = 39;
        static final int TRANSACTION_setUserDisabledHdrTypes = 19;
        static final int TRANSACTION_setUserPreferredDisplayMode = 46;
        static final int TRANSACTION_setVirtualDisplayState = 29;
        static final int TRANSACTION_setVirtualDisplaySurface = 27;
        static final int TRANSACTION_setWifiDisplayEncodeType = 16;
        static final int TRANSACTION_setWifiDisplayHDCPEnabled = 15;
        static final int TRANSACTION_setWifiDisplayTransportType = 17;
        static final int TRANSACTION_shouldAlwaysRespectAppRequestedMode = 54;
        static final int TRANSACTION_startWifiDisplayScan = 6;
        static final int TRANSACTION_stopWifiDisplayScan = 7;
        static final int TRANSACTION_unregisterAppHdrCallBack = 78;
        static final int TRANSACTION_unregisterHdrSdrRatioCallback = 73;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IDisplayManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IDisplayManager)) {
                return (IDisplayManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getDisplayInfo";
                case 2:
                    return "getDisplayIds";
                case 3:
                    return "isUidPresentOnDisplay";
                case 4:
                    return "registerCallback";
                case 5:
                    return "registerCallbackWithEventMask";
                case 6:
                    return "startWifiDisplayScan";
                case 7:
                    return "stopWifiDisplayScan";
                case 8:
                    return "connectWifiDisplay";
                case 9:
                    return "disconnectWifiDisplay";
                case 10:
                    return "renameWifiDisplay";
                case 11:
                    return "forgetWifiDisplay";
                case 12:
                    return "pauseWifiDisplay";
                case 13:
                    return "resumeWifiDisplay";
                case 14:
                    return "playWifiDisplay";
                case 15:
                    return "setWifiDisplayHDCPEnabled";
                case 16:
                    return "setWifiDisplayEncodeType";
                case 17:
                    return "setWifiDisplayTransportType";
                case 18:
                    return "getWifiDisplayStatus";
                case 19:
                    return "setUserDisabledHdrTypes";
                case 20:
                    return "setAreUserDisabledHdrTypesAllowed";
                case 21:
                    return "areUserDisabledHdrTypesAllowed";
                case 22:
                    return "getUserDisabledHdrTypes";
                case 23:
                    return "overrideHdrTypes";
                case 24:
                    return "requestColorMode";
                case 25:
                    return "createVirtualDisplay";
                case 26:
                    return "resizeVirtualDisplay";
                case 27:
                    return "setVirtualDisplaySurface";
                case 28:
                    return "releaseVirtualDisplay";
                case 29:
                    return "setVirtualDisplayState";
                case 30:
                    return "getStableDisplaySize";
                case 31:
                    return "getBrightnessEvents";
                case 32:
                    return "getAmbientBrightnessStats";
                case 33:
                    return "setBrightnessConfigurationForUser";
                case 34:
                    return "setBrightnessConfigurationForDisplay";
                case 35:
                    return "getBrightnessConfigurationForDisplay";
                case 36:
                    return "getBrightnessConfigurationForUser";
                case 37:
                    return "getDefaultBrightnessConfiguration";
                case 38:
                    return "isMinimalPostProcessingRequested";
                case 39:
                    return "setTemporaryBrightness";
                case 40:
                    return "setBrightness";
                case 41:
                    return "getBrightness";
                case 42:
                    return "setTemporaryAutoBrightnessAdjustment";
                case 43:
                    return "getMinimumBrightnessCurve";
                case 44:
                    return "getBrightnessInfo";
                case 45:
                    return "getPreferredWideGamutColorSpaceId";
                case 46:
                    return "setUserPreferredDisplayMode";
                case 47:
                    return "getUserPreferredDisplayMode";
                case 48:
                    return "getSystemPreferredDisplayMode";
                case 49:
                    return "setHdrConversionMode";
                case 50:
                    return "getHdrConversionModeSetting";
                case 51:
                    return "getHdrConversionMode";
                case 52:
                    return "getSupportedHdrOutputTypes";
                case 53:
                    return "setShouldAlwaysRespectAppRequestedMode";
                case 54:
                    return "shouldAlwaysRespectAppRequestedMode";
                case 55:
                    return "setRefreshRateSwitchingType";
                case 56:
                    return "getRefreshRateSwitchingType";
                case 57:
                    return "getDisplayDecorationSupport";
                case 58:
                    return "setDisplayIdToMirror";
                case 59:
                    return "getOverlaySupport";
                case 60:
                    return "enableConnectedDisplay";
                case 61:
                    return "disableConnectedDisplay";
                case 62:
                    return "requestDisplayPower";
                case 63:
                    return "requestDisplayModes";
                case 64:
                    return "setOverrideDisplayState";
                case 65:
                    return "setOverrideDisplayBrightness";
                case 66:
                    return "setForceDisplayStateOn";
                case 67:
                    return "setOverrideDisplayStateWrap";
                case 68:
                    return "acquireColorLock";
                case 69:
                    return "releaseColorLock";
                case 70:
                    return "hasVirtualDisplay";
                case 71:
                    return "setDisplayBrightnessLocked";
                case 72:
                    return "registerHdrSdrRatioCallback";
                case 73:
                    return "unregisterHdrSdrRatioCallback";
                case 74:
                    return "setCaptureDisplayState";
                case 75:
                    return "setAppHdrStatus";
                case 76:
                    return "isSupportAppHdr";
                case 77:
                    return "registerAppHdrCallBack";
                case 78:
                    return "unregisterAppHdrCallBack";
                case 79:
                    return "connectWifiDisplayWithConfig";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    DisplayInfo _result = getDisplayInfo(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int[] _result2 = getDisplayIds(_arg02);
                    reply.writeNoException();
                    reply.writeIntArray(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = isUidPresentOnDisplay(_arg03, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    IDisplayManagerCallback _arg04 = IDisplayManagerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallback(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    IDisplayManagerCallback _arg05 = IDisplayManagerCallback.Stub.asInterface(data.readStrongBinder());
                    long _arg12 = data.readLong();
                    data.enforceNoDataAvail();
                    registerCallbackWithEventMask(_arg05, _arg12);
                    reply.writeNoException();
                    return true;
                case 6:
                    startWifiDisplayScan();
                    reply.writeNoException();
                    return true;
                case 7:
                    stopWifiDisplayScan();
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    connectWifiDisplay(_arg06);
                    reply.writeNoException();
                    return true;
                case 9:
                    disconnectWifiDisplay();
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg07 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    renameWifiDisplay(_arg07, _arg13);
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    forgetWifiDisplay(_arg08);
                    reply.writeNoException();
                    return true;
                case 12:
                    pauseWifiDisplay();
                    reply.writeNoException();
                    return true;
                case 13:
                    resumeWifiDisplay();
                    reply.writeNoException();
                    return true;
                case 14:
                    playWifiDisplay();
                    reply.writeNoException();
                    return true;
                case 15:
                    boolean _arg09 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setWifiDisplayHDCPEnabled(_arg09);
                    reply.writeNoException();
                    return true;
                case 16:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    setWifiDisplayEncodeType(_arg010);
                    reply.writeNoException();
                    return true;
                case 17:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    setWifiDisplayTransportType(_arg011);
                    reply.writeNoException();
                    return true;
                case 18:
                    WifiDisplayStatus _result4 = getWifiDisplayStatus();
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 19:
                    int[] _arg012 = data.createIntArray();
                    data.enforceNoDataAvail();
                    setUserDisabledHdrTypes(_arg012);
                    reply.writeNoException();
                    return true;
                case 20:
                    boolean _arg013 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setAreUserDisabledHdrTypesAllowed(_arg013);
                    reply.writeNoException();
                    return true;
                case 21:
                    boolean _result5 = areUserDisabledHdrTypesAllowed();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 22:
                    int[] _result6 = getUserDisabledHdrTypes();
                    reply.writeNoException();
                    reply.writeIntArray(_result6);
                    return true;
                case 23:
                    int _arg014 = data.readInt();
                    int[] _arg14 = data.createIntArray();
                    data.enforceNoDataAvail();
                    overrideHdrTypes(_arg014, _arg14);
                    reply.writeNoException();
                    return true;
                case 24:
                    int _arg015 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    requestColorMode(_arg015, _arg15);
                    reply.writeNoException();
                    return true;
                case 25:
                    VirtualDisplayConfig _arg016 = (VirtualDisplayConfig) data.readTypedObject(VirtualDisplayConfig.CREATOR);
                    IVirtualDisplayCallback _arg16 = IVirtualDisplayCallback.Stub.asInterface(data.readStrongBinder());
                    IMediaProjection _arg2 = IMediaProjection.Stub.asInterface(data.readStrongBinder());
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    int _result7 = createVirtualDisplay(_arg016, _arg16, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 26:
                    IVirtualDisplayCallback _arg017 = IVirtualDisplayCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg17 = data.readInt();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    resizeVirtualDisplay(_arg017, _arg17, _arg22, _arg32);
                    reply.writeNoException();
                    return true;
                case 27:
                    IVirtualDisplayCallback _arg018 = IVirtualDisplayCallback.Stub.asInterface(data.readStrongBinder());
                    Surface _arg18 = (Surface) data.readTypedObject(Surface.CREATOR);
                    data.enforceNoDataAvail();
                    setVirtualDisplaySurface(_arg018, _arg18);
                    reply.writeNoException();
                    return true;
                case 28:
                    IVirtualDisplayCallback _arg019 = IVirtualDisplayCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    releaseVirtualDisplay(_arg019);
                    reply.writeNoException();
                    return true;
                case 29:
                    IVirtualDisplayCallback _arg020 = IVirtualDisplayCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg19 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setVirtualDisplayState(_arg020, _arg19);
                    reply.writeNoException();
                    return true;
                case 30:
                    Point _result8 = getStableDisplaySize();
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 31:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result9 = getBrightnessEvents(_arg021);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 32:
                    ParceledListSlice _result10 = getAmbientBrightnessStats();
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 33:
                    BrightnessConfiguration _arg022 = (BrightnessConfiguration) data.readTypedObject(BrightnessConfiguration.CREATOR);
                    int _arg110 = data.readInt();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    setBrightnessConfigurationForUser(_arg022, _arg110, _arg23);
                    reply.writeNoException();
                    return true;
                case 34:
                    BrightnessConfiguration _arg023 = (BrightnessConfiguration) data.readTypedObject(BrightnessConfiguration.CREATOR);
                    String _arg111 = data.readString();
                    int _arg24 = data.readInt();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    setBrightnessConfigurationForDisplay(_arg023, _arg111, _arg24, _arg33);
                    reply.writeNoException();
                    return true;
                case 35:
                    String _arg024 = data.readString();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    BrightnessConfiguration _result11 = getBrightnessConfigurationForDisplay(_arg024, _arg112);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 36:
                    int _arg025 = data.readInt();
                    data.enforceNoDataAvail();
                    BrightnessConfiguration _result12 = getBrightnessConfigurationForUser(_arg025);
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 37:
                    BrightnessConfiguration _result13 = getDefaultBrightnessConfiguration();
                    reply.writeNoException();
                    reply.writeTypedObject(_result13, 1);
                    return true;
                case 38:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result14 = isMinimalPostProcessingRequested(_arg026);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 39:
                    int _arg027 = data.readInt();
                    float _arg113 = data.readFloat();
                    data.enforceNoDataAvail();
                    setTemporaryBrightness(_arg027, _arg113);
                    reply.writeNoException();
                    return true;
                case 40:
                    int _arg028 = data.readInt();
                    float _arg114 = data.readFloat();
                    data.enforceNoDataAvail();
                    setBrightness(_arg028, _arg114);
                    reply.writeNoException();
                    return true;
                case 41:
                    int _arg029 = data.readInt();
                    data.enforceNoDataAvail();
                    float _result15 = getBrightness(_arg029);
                    reply.writeNoException();
                    reply.writeFloat(_result15);
                    return true;
                case 42:
                    float _arg030 = data.readFloat();
                    data.enforceNoDataAvail();
                    setTemporaryAutoBrightnessAdjustment(_arg030);
                    reply.writeNoException();
                    return true;
                case 43:
                    Curve _result16 = getMinimumBrightnessCurve();
                    reply.writeNoException();
                    reply.writeTypedObject(_result16, 1);
                    return true;
                case 44:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    BrightnessInfo _result17 = getBrightnessInfo(_arg031);
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 45:
                    int _result18 = getPreferredWideGamutColorSpaceId();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 46:
                    int _arg032 = data.readInt();
                    Display.Mode _arg115 = (Display.Mode) data.readTypedObject(Display.Mode.CREATOR);
                    data.enforceNoDataAvail();
                    setUserPreferredDisplayMode(_arg032, _arg115);
                    reply.writeNoException();
                    return true;
                case 47:
                    int _arg033 = data.readInt();
                    data.enforceNoDataAvail();
                    Display.Mode _result19 = getUserPreferredDisplayMode(_arg033);
                    reply.writeNoException();
                    reply.writeTypedObject(_result19, 1);
                    return true;
                case 48:
                    int _arg034 = data.readInt();
                    data.enforceNoDataAvail();
                    Display.Mode _result20 = getSystemPreferredDisplayMode(_arg034);
                    reply.writeNoException();
                    reply.writeTypedObject(_result20, 1);
                    return true;
                case 49:
                    HdrConversionMode _arg035 = (HdrConversionMode) data.readTypedObject(HdrConversionMode.CREATOR);
                    data.enforceNoDataAvail();
                    setHdrConversionMode(_arg035);
                    reply.writeNoException();
                    return true;
                case 50:
                    HdrConversionMode _result21 = getHdrConversionModeSetting();
                    reply.writeNoException();
                    reply.writeTypedObject(_result21, 1);
                    return true;
                case 51:
                    HdrConversionMode _result22 = getHdrConversionMode();
                    reply.writeNoException();
                    reply.writeTypedObject(_result22, 1);
                    return true;
                case 52:
                    int[] _result23 = getSupportedHdrOutputTypes();
                    reply.writeNoException();
                    reply.writeIntArray(_result23);
                    return true;
                case 53:
                    boolean _arg036 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setShouldAlwaysRespectAppRequestedMode(_arg036);
                    reply.writeNoException();
                    return true;
                case 54:
                    boolean _result24 = shouldAlwaysRespectAppRequestedMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 55:
                    int _arg037 = data.readInt();
                    data.enforceNoDataAvail();
                    setRefreshRateSwitchingType(_arg037);
                    reply.writeNoException();
                    return true;
                case 56:
                    int _result25 = getRefreshRateSwitchingType();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 57:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    DisplayDecorationSupport _result26 = getDisplayDecorationSupport(_arg038);
                    reply.writeNoException();
                    reply.writeTypedObject(_result26, 1);
                    return true;
                case 58:
                    IBinder _arg039 = data.readStrongBinder();
                    int _arg116 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayIdToMirror(_arg039, _arg116);
                    reply.writeNoException();
                    return true;
                case 59:
                    OverlayProperties _result27 = getOverlaySupport();
                    reply.writeNoException();
                    reply.writeTypedObject(_result27, 1);
                    return true;
                case 60:
                    int _arg040 = data.readInt();
                    data.enforceNoDataAvail();
                    enableConnectedDisplay(_arg040);
                    reply.writeNoException();
                    return true;
                case 61:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    disableConnectedDisplay(_arg041);
                    reply.writeNoException();
                    return true;
                case 62:
                    int _arg042 = data.readInt();
                    boolean _arg117 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result28 = requestDisplayPower(_arg042, _arg117);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 63:
                    IBinder _arg043 = data.readStrongBinder();
                    int _arg118 = data.readInt();
                    int[] _arg25 = data.createIntArray();
                    data.enforceNoDataAvail();
                    requestDisplayModes(_arg043, _arg118, _arg25);
                    reply.writeNoException();
                    return true;
                case 64:
                    int _arg044 = data.readInt();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    setOverrideDisplayState(_arg044, _arg119);
                    reply.writeNoException();
                    return true;
                case 65:
                    int _arg045 = data.readInt();
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    setOverrideDisplayBrightness(_arg045, _arg120);
                    reply.writeNoException();
                    return true;
                case 66:
                    int _arg046 = data.readInt();
                    boolean _arg121 = data.readBoolean();
                    String _arg26 = data.readString();
                    data.enforceNoDataAvail();
                    setForceDisplayStateOn(_arg046, _arg121, _arg26);
                    reply.writeNoException();
                    return true;
                case 67:
                    int _arg047 = data.readInt();
                    int _arg122 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    setOverrideDisplayStateWrap(_arg047, _arg122, _arg27);
                    reply.writeNoException();
                    return true;
                case 68:
                    IBinder _arg048 = data.readStrongBinder();
                    String _arg123 = data.readString();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    acquireColorLock(_arg048, _arg123, _arg28);
                    reply.writeNoException();
                    return true;
                case 69:
                    IBinder _arg049 = data.readStrongBinder();
                    String _arg124 = data.readString();
                    String _arg29 = data.readString();
                    data.enforceNoDataAvail();
                    releaseColorLock(_arg049, _arg124, _arg29);
                    reply.writeNoException();
                    return true;
                case 70:
                    String _arg050 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result29 = hasVirtualDisplay(_arg050);
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 71:
                    int _arg051 = data.readInt();
                    float _arg125 = data.readFloat();
                    data.enforceNoDataAvail();
                    setDisplayBrightnessLocked(_arg051, _arg125);
                    reply.writeNoException();
                    return true;
                case 72:
                    int _arg052 = data.readInt();
                    IRemoteCallback _arg126 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerHdrSdrRatioCallback(_arg052, _arg126);
                    reply.writeNoException();
                    return true;
                case 73:
                    int _arg053 = data.readInt();
                    IRemoteCallback _arg127 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterHdrSdrRatioCallback(_arg053, _arg127);
                    reply.writeNoException();
                    return true;
                case 74:
                    int _arg054 = data.readInt();
                    data.enforceNoDataAvail();
                    setCaptureDisplayState(_arg054);
                    reply.writeNoException();
                    return true;
                case 75:
                    int _arg055 = data.readInt();
                    data.enforceNoDataAvail();
                    setAppHdrStatus(_arg055);
                    reply.writeNoException();
                    return true;
                case 76:
                    boolean _result30 = isSupportAppHdr();
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 77:
                    IRemoteCallback _arg056 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerAppHdrCallBack(_arg056);
                    reply.writeNoException();
                    return true;
                case 78:
                    IRemoteCallback _arg057 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAppHdrCallBack(_arg057);
                    reply.writeNoException();
                    return true;
                case 79:
                    Bundle _arg058 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    connectWifiDisplayWithConfig(_arg058);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IDisplayManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.hardware.display.IDisplayManager
            public DisplayInfo getDisplayInfo(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    DisplayInfo _result = (DisplayInfo) _reply.readTypedObject(DisplayInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int[] getDisplayIds(boolean includeDisabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(includeDisabled);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean isUidPresentOnDisplay(int uid, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(displayId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void registerCallback(IDisplayManagerCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void registerCallbackWithEventMask(IDisplayManagerCallback callback, long eventsMask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeLong(eventsMask);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void startWifiDisplayScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void stopWifiDisplayScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void connectWifiDisplay(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void disconnectWifiDisplay() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void renameWifiDisplay(String address, String alias) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeString(alias);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void forgetWifiDisplay(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void pauseWifiDisplay() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void resumeWifiDisplay() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void playWifiDisplay() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setWifiDisplayHDCPEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setWifiDisplayEncodeType(String encodeType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(encodeType);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setWifiDisplayTransportType(String transportType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(transportType);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public WifiDisplayStatus getWifiDisplayStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    WifiDisplayStatus _result = (WifiDisplayStatus) _reply.readTypedObject(WifiDisplayStatus.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setUserDisabledHdrTypes(int[] userDisabledTypes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(userDisabledTypes);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setAreUserDisabledHdrTypesAllowed(boolean areUserDisabledHdrTypesAllowed) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(areUserDisabledHdrTypesAllowed);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean areUserDisabledHdrTypesAllowed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int[] getUserDisabledHdrTypes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void overrideHdrTypes(int displayId, int[] modes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeIntArray(modes);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void requestColorMode(int displayId, int colorMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(colorMode);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int createVirtualDisplay(VirtualDisplayConfig virtualDisplayConfig, IVirtualDisplayCallback callback, IMediaProjection projectionToken, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(virtualDisplayConfig, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeStrongInterface(projectionToken);
                    _data.writeString(packageName);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void resizeVirtualDisplay(IVirtualDisplayCallback token, int width, int height, int densityDpi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    _data.writeInt(densityDpi);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setVirtualDisplaySurface(IVirtualDisplayCallback token, Surface surface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeTypedObject(surface, 0);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void releaseVirtualDisplay(IVirtualDisplayCallback token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setVirtualDisplayState(IVirtualDisplayCallback token, boolean isOn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(token);
                    _data.writeBoolean(isOn);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public Point getStableDisplaySize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    Point _result = (Point) _reply.readTypedObject(Point.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public ParceledListSlice getBrightnessEvents(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public ParceledListSlice getAmbientBrightnessStats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setBrightnessConfigurationForUser(BrightnessConfiguration c, int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(c, 0);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setBrightnessConfigurationForDisplay(BrightnessConfiguration c, String uniqueDisplayId, int userId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(c, 0);
                    _data.writeString(uniqueDisplayId);
                    _data.writeInt(userId);
                    _data.writeString(packageName);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public BrightnessConfiguration getBrightnessConfigurationForDisplay(String uniqueDisplayId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(uniqueDisplayId);
                    _data.writeInt(userId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    BrightnessConfiguration _result = (BrightnessConfiguration) _reply.readTypedObject(BrightnessConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public BrightnessConfiguration getBrightnessConfigurationForUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    BrightnessConfiguration _result = (BrightnessConfiguration) _reply.readTypedObject(BrightnessConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public BrightnessConfiguration getDefaultBrightnessConfiguration() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    BrightnessConfiguration _result = (BrightnessConfiguration) _reply.readTypedObject(BrightnessConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean isMinimalPostProcessingRequested(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setTemporaryBrightness(int displayId, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(brightness);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setBrightness(int displayId, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(brightness);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public float getBrightness(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setTemporaryAutoBrightnessAdjustment(float adjustment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(adjustment);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public Curve getMinimumBrightnessCurve() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    Curve _result = (Curve) _reply.readTypedObject(Curve.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public BrightnessInfo getBrightnessInfo(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    BrightnessInfo _result = (BrightnessInfo) _reply.readTypedObject(BrightnessInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int getPreferredWideGamutColorSpaceId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setUserPreferredDisplayMode(int displayId, Display.Mode mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(mode, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public Display.Mode getUserPreferredDisplayMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    Display.Mode _result = (Display.Mode) _reply.readTypedObject(Display.Mode.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public Display.Mode getSystemPreferredDisplayMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    Display.Mode _result = (Display.Mode) _reply.readTypedObject(Display.Mode.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setHdrConversionMode(HdrConversionMode hdrConversionMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(hdrConversionMode, 0);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public HdrConversionMode getHdrConversionModeSetting() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    HdrConversionMode _result = (HdrConversionMode) _reply.readTypedObject(HdrConversionMode.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public HdrConversionMode getHdrConversionMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    HdrConversionMode _result = (HdrConversionMode) _reply.readTypedObject(HdrConversionMode.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int[] getSupportedHdrOutputTypes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setShouldAlwaysRespectAppRequestedMode(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean shouldAlwaysRespectAppRequestedMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setRefreshRateSwitchingType(int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(newValue);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public int getRefreshRateSwitchingType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public DisplayDecorationSupport getDisplayDecorationSupport(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    DisplayDecorationSupport _result = (DisplayDecorationSupport) _reply.readTypedObject(DisplayDecorationSupport.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setDisplayIdToMirror(IBinder token, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public OverlayProperties getOverlaySupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    OverlayProperties _result = (OverlayProperties) _reply.readTypedObject(OverlayProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void enableConnectedDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void disableConnectedDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean requestDisplayPower(int displayId, boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(on);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void requestDisplayModes(IBinder token, int displayId, int[] modeIds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    _data.writeIntArray(modeIds);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setOverrideDisplayState(int displayId, int displayState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(displayState);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setOverrideDisplayBrightness(int displayId, int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(brightness);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setForceDisplayStateOn(int displayId, boolean on, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(on);
                    _data.writeString(reason);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setOverrideDisplayStateWrap(int displayId, int displayState, int module) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(displayState);
                    _data.writeInt(module);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void acquireColorLock(IBinder lock, String tag, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(lock);
                    _data.writeString(tag);
                    _data.writeString(packageName);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void releaseColorLock(IBinder lock, String tag, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(lock);
                    _data.writeString(tag);
                    _data.writeString(packageName);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean hasVirtualDisplay(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setDisplayBrightnessLocked(int from, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(from);
                    _data.writeFloat(brightness);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void registerHdrSdrRatioCallback(int displayId, IRemoteCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void unregisterHdrSdrRatioCallback(int displayId, IRemoteCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setCaptureDisplayState(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void setAppHdrStatus(int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(value);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public boolean isSupportAppHdr() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void registerAppHdrCallBack(IRemoteCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void unregisterAppHdrCallBack(IRemoteCallback callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IDisplayManager
            public void connectWifiDisplayWithConfig(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void startWifiDisplayScan_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_WIFI_DISPLAY, getCallingPid(), getCallingUid());
        }

        protected void stopWifiDisplayScan_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_WIFI_DISPLAY, getCallingPid(), getCallingUid());
        }

        protected void pauseWifiDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_WIFI_DISPLAY, getCallingPid(), getCallingUid());
        }

        protected void resumeWifiDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_WIFI_DISPLAY, getCallingPid(), getCallingUid());
        }

        protected void setUserDisabledHdrTypes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void setAreUserDisabledHdrTypesAllowed_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void requestColorMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_DISPLAY_COLOR_MODE, getCallingPid(), getCallingUid());
        }

        protected void getBrightnessEvents_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.BRIGHTNESS_SLIDER_USAGE, getCallingPid(), getCallingUid());
        }

        protected void getAmbientBrightnessStats_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.ACCESS_AMBIENT_LIGHT_STATS, getCallingPid(), getCallingUid());
        }

        protected void setBrightnessConfigurationForUser_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void setBrightnessConfigurationForDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void getBrightnessConfigurationForDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void getDefaultBrightnessConfiguration_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONFIGURE_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void setTemporaryBrightness_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONTROL_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void setBrightness_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONTROL_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void setTemporaryAutoBrightnessAdjustment_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONTROL_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void getBrightnessInfo_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CONTROL_DISPLAY_BRIGHTNESS, getCallingPid(), getCallingUid());
        }

        protected void setUserPreferredDisplayMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_USER_PREFERRED_DISPLAY_MODE, getCallingPid(), getCallingUid());
        }

        protected void setShouldAlwaysRespectAppRequestedMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.OVERRIDE_DISPLAY_MODE_REQUESTS, getCallingPid(), getCallingUid());
        }

        protected void shouldAlwaysRespectAppRequestedMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.OVERRIDE_DISPLAY_MODE_REQUESTS, getCallingPid(), getCallingUid());
        }

        protected void setRefreshRateSwitchingType_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_REFRESH_RATE_SWITCHING_TYPE, getCallingPid(), getCallingUid());
        }

        protected void enableConnectedDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
        }

        protected void disableConnectedDisplay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
        }

        protected void requestDisplayPower_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
        }

        protected void requestDisplayModes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.RESTRICT_DISPLAY_MODES, getCallingPid(), getCallingUid());
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 78;
        }
    }
}
