package android.view;

import android.Manifest;
import android.app.ActivityThread;
import android.app.IApplicationThread;
import android.app.IAssistDataReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.HardwareBuffer;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.IAppTransitionAnimationSpecsFuture;
import android.view.ICrossWindowBlurEnabledListener;
import android.view.IDecorViewGestureListener;
import android.view.IDisplayChangeWindowController;
import android.view.IDisplayFoldListener;
import android.view.IDisplayWindowInsetsController;
import android.view.IDisplayWindowListener;
import android.view.IInputFilter;
import android.view.IOnKeyguardExitResult;
import android.view.IPinnedTaskListener;
import android.view.IRecentsAnimationRunner;
import android.view.IRotationWatcher;
import android.view.IScrollCaptureResponseListener;
import android.view.ISystemGestureExclusionListener;
import android.view.IVivoFloatWindowListener;
import android.view.IVivoFreeformSettingsStateCallback;
import android.view.IVivoHoverInputFilter;
import android.view.IWallpaperVisibilityListener;
import android.view.IWindow;
import android.view.IWindowSession;
import android.view.IWindowSessionCallback;
import android.view.displayhash.DisplayHash;
import android.view.displayhash.VerifiedDisplayHash;
import android.window.AddToSurfaceSyncGroupResult;
import android.window.IGlobalDragListener;
import android.window.IScreenRecordingCallback;
import android.window.ISurfaceSyncGroupCompletedListener;
import android.window.ITaskFpsCallback;
import android.window.ITrustedPresentationListener;
import android.window.InputTransferToken;
import android.window.ScreenCapture;
import android.window.TrustedPresentationThresholds;
import android.window.WindowAnimBoostManager;
import android.window.WindowContextInfo;
import com.android.internal.os.IResultReceiver;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardLockedStateListener;
import com.android.internal.policy.IShortcutService;
import java.util.List;
import vivo.app.vivoscreenshot.IVivoScreenshotManager;

/* loaded from: classes4.dex */
public interface IWindowManager extends IInterface {
    public static final int FIXED_TO_USER_ROTATION_DEFAULT = 0;
    public static final int FIXED_TO_USER_ROTATION_DISABLED = 1;
    public static final int FIXED_TO_USER_ROTATION_ENABLED = 2;
    public static final int FIXED_TO_USER_ROTATION_IF_NO_AUTO_ROTATION = 3;
    public static final int RECENT_ANIMATION_CLOSE = 2;
    public static final int RECENT_ANIMATION_DEFAULT = -1;
    public static final int RECENT_ANIMATION_OPEN = 1;
    public static final int RECENT_ANIMATION_OPEN_NEAR_FULL = 3;
    public static final int RECENT_ANIMATION_OPERATION_NOT_DETERMIN = 0;

    void addKeyguardLockedStateListener(IKeyguardLockedStateListener iKeyguardLockedStateListener) throws RemoteException;

    SurfaceControl addShellRoot(int i, IWindow iWindow, int i2) throws RemoteException;

    boolean addToSurfaceSyncGroup(IBinder iBinder, boolean z, ISurfaceSyncGroupCompletedListener iSurfaceSyncGroupCompletedListener, AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws RemoteException;

    void addWindowToken(IBinder iBinder, int i, int i2, Bundle bundle) throws RemoteException;

    void applyNavColorForWindow(IWindow iWindow, int i, int i2) throws RemoteException;

    WindowContextInfo attachWindowContextToDisplayArea(IApplicationThread iApplicationThread, IBinder iBinder, int i, int i2, Bundle bundle) throws RemoteException;

    WindowContextInfo attachWindowContextToDisplayContent(IApplicationThread iApplicationThread, IBinder iBinder, int i) throws RemoteException;

    WindowContextInfo attachWindowContextToWindowToken(IApplicationThread iApplicationThread, IBinder iBinder, IBinder iBinder2) throws RemoteException;

    boolean canAppDirectEnterSplitHover(String str, int i, int i2) throws RemoteException;

    boolean canAppStartInVivoSplitHover(String str, int i) throws RemoteException;

    boolean canNavigationBarMove() throws RemoteException;

    void captureDisplay(int i, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener screenCaptureListener) throws RemoteException;

    void captureDisplayExcludeLayers(int i, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener screenCaptureListener, String[] strArr) throws RemoteException;

    void checkStartRecentActivity(int i) throws RemoteException;

    void clearForcedDisplayDensityForUser(int i, int i2) throws RemoteException;

    void clearForcedDisplaySize(int i) throws RemoteException;

    boolean clearWindowContentFrameStats(IBinder iBinder) throws RemoteException;

    void closeSystemDialogs(String str) throws RemoteException;

    void createInputConsumer(IBinder iBinder, String str, int i, InputChannel inputChannel) throws RemoteException;

    void createSnapshotWindow(int i) throws RemoteException;

    boolean destroyInputConsumer(IBinder iBinder, int i) throws RemoteException;

    void detachWindowContext(IBinder iBinder) throws RemoteException;

    @Deprecated
    void disableKeyguard(IBinder iBinder, String str, int i) throws RemoteException;

    void dismissKeyguard(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) throws RemoteException;

    @Deprecated
    void endProlongedAnimations() throws RemoteException;

    void enterVivoSplitHoverIfNeed() throws RemoteException;

    void exitKeyguardSecurely(IOnKeyguardExitResult iOnKeyguardExitResult) throws RemoteException;

    void exitVivoSplitHover(boolean z) throws RemoteException;

    String fetchSystemSetting(String str) throws RemoteException;

    void forceHideNavBar(IBinder iBinder, boolean z) throws RemoteException;

    void freezeDisplayRotation(int i, int i2, String str) throws RemoteException;

    void freezeRotation(int i, String str) throws RemoteException;

    float getAnimationScale(int i) throws RemoteException;

    float[] getAnimationScales() throws RemoteException;

    int getBaseDisplayDensity(int i) throws RemoteException;

    void getBaseDisplaySize(int i, Point point) throws RemoteException;

    float getCurrentAnimatorScale() throws RemoteException;

    String getCurrentFocusName() throws RemoteException;

    Region getCurrentImeTouchRegion() throws RemoteException;

    IBinder getCustomEmbeddingFocusedTFToken(int i) throws RemoteException;

    int getDefaultDisplayRotation() throws RemoteException;

    int getDisplayIdByUniqueId(String str) throws RemoteException;

    int getDisplayImePolicy(int i) throws RemoteException;

    int getDisplayUserRotation(int i) throws RemoteException;

    int getDockedStackSide() throws RemoteException;

    Bitmap[] getEmbeddingBitmaps(IBinder iBinder, IBinder iBinder2) throws RemoteException;

    IVivoScreenshotManager getForegroundAppScreeshotManager() throws RemoteException;

    Rect getFreeformBoundsForNotificationPull(boolean z) throws RemoteException;

    Rect getFreeformBoundsWhenUnMinimized(int i, boolean z) throws RemoteException;

    Rect getFreeformDefaultBounds(boolean z, boolean z2, int i, int i2) throws RemoteException;

    Rect getFreeformDefaultBoundsForGame(boolean z, boolean z2, int i) throws RemoteException;

    List<Bundle> getFreeformDefaultBoundsWhenOrientationChange() throws RemoteException;

    Rect getFreeformDefaultBoundsWhenSlipInside(boolean z) throws RemoteException;

    Rect getFreeformLandscapeModeChangeBounds(boolean z, boolean z2, Rect rect) throws RemoteException;

    int getImeDisplayId() throws RemoteException;

    int getInitialDisplayDensity(int i) throws RemoteException;

    void getInitialDisplaySize(int i, Point point) throws RemoteException;

    int getLetterboxBackgroundColorInArgb() throws RemoteException;

    Rect getMiniFreeformDefaultBounds(boolean z, boolean z2, Rect rect, int i) throws RemoteException;

    Bundle getMultiLandsPackageInfoForEmbedding(String str) throws RemoteException;

    int[] getMultiLandsSystemConfig() throws RemoteException;

    String getNavigationBarPolicy(IWindow iWindow) throws RemoteException;

    Rect getPersistencePackageBounds(String str, int i, boolean z) throws RemoteException;

    List<DisplayInfo> getPossibleDisplayInfo(int i) throws RemoteException;

    int getPreferredOptionsPanelGravity(int i) throws RemoteException;

    int getRemoveContentMode(int i) throws RemoteException;

    String getResolutionConfig() throws RemoteException;

    List getResolutions() throws RemoteException;

    void getStableInsets(int i, Rect rect) throws RemoteException;

    String[] getSupportedDisplayHashAlgorithms() throws RemoteException;

    List<String> getSurfaceViewPkg() throws RemoteException;

    Bundle getTaskInfoForDivider(IBinder iBinder) throws RemoteException;

    int[] getTipCount(List<String> list) throws RemoteException;

    String[] getVivoCurrentFloatWindowNames() throws RemoteException;

    String[] getVivoCurrentFloatWindowPackageNames(int i, int i2) throws RemoteException;

    List<Bundle> getVivoFreeformTasks() throws RemoteException;

    void getVivoInitialDisplaySize(int i, Point point) throws RemoteException;

    WindowContentFrameStats getWindowContentFrameStats(IBinder iBinder) throws RemoteException;

    boolean getWindowInsets(int i, IBinder iBinder, InsetsState insetsState) throws RemoteException;

    int getWindowingMode(int i) throws RemoteException;

    Rect getWpsSplitScreanHotArea() throws RemoteException;

    boolean hasBottomGestureBarSource() throws RemoteException;

    boolean hasMultiLandsConfig(String str) throws RemoteException;

    boolean hasNavigationBar(int i) throws RemoteException;

    Rect hasOtherMiniFreeformInDefaultBounds() throws RemoteException;

    boolean hasRecentAnimation() throws RemoteException;

    boolean hasTaskBarAndVisible() throws RemoteException;

    void hideNightClock(int i, boolean z) throws RemoteException;

    void hideTransientBars(int i) throws RemoteException;

    void holdLock(IBinder iBinder, int i) throws RemoteException;

    void informActivityCreated(IBinder iBinder, WindowAnimBoostManager.WindowAnimBoostInfo windowAnimBoostInfo) throws RemoteException;

    Bundle invokeSync(String str, String str2, String str3, Bundle bundle) throws RemoteException;

    boolean isActivityVivoHoverEnabled(String str, String str2) throws RemoteException;

    boolean isAspectRestricted(IWindow iWindow) throws RemoteException;

    boolean isDisplayRotationFrozen(int i) throws RemoteException;

    boolean isGlobalKey(int i) throws RemoteException;

    boolean isInTouchMode(int i) throws RemoteException;

    boolean isInVivoMultiLandsConfig(String str, String str2) throws RemoteException;

    boolean isInVivoSplitHoverMode() throws RemoteException;

    boolean isKeyguardLocked() throws RemoteException;

    boolean isKeyguardSecure(int i) throws RemoteException;

    boolean isKeyguardShowingAndNotOccluded() throws RemoteException;

    boolean isLandOrientationFreeform(int i) throws RemoteException;

    boolean isLayerTracing() throws RemoteException;

    boolean isLayoutBottom(IWindow iWindow) throws RemoteException;

    boolean isLetterboxBackgroundMultiColored() throws RemoteException;

    boolean isNavigationBarShowing() throws RemoteException;

    boolean isPackageEnableMultiLands(int i, String str) throws RemoteException;

    boolean isPkgEnableMultiLandsForEmbedding(int i, String str) throws RemoteException;

    boolean isRotationFrozen() throws RemoteException;

    boolean isSafeModeEnabled() throws RemoteException;

    boolean isTaskSnapshotSupported() throws RemoteException;

    boolean isTransitionTraceEnabled() throws RemoteException;

    boolean isVideoFullScreenForMultiLands(int i) throws RemoteException;

    boolean isViewServerRunning() throws RemoteException;

    boolean isWindowToken(IBinder iBinder) throws RemoteException;

    boolean isWindowTraceEnabled() throws RemoteException;

    void lockNow(Bundle bundle) throws RemoteException;

    void markSurfaceSyncGroupReady(IBinder iBinder) throws RemoteException;

    boolean mirrorDisplay(int i, SurfaceControl surfaceControl) throws RemoteException;

    SurfaceControl mirrorWallpaperSurface(int i) throws RemoteException;

    InputChannel monitorInput(String str) throws RemoteException;

    InputChannel monitorInputByDisplay(String str, int i) throws RemoteException;

    void notifyHoverAnimFinished(boolean z) throws RemoteException;

    List<ComponentName> notifyScreenshotListeners(int i) throws RemoteException;

    IWindowSession openSession(IWindowSessionCallback iWindowSessionCallback) throws RemoteException;

    void overridePendingAppTransitionMultiThumbFuture(IAppTransitionAnimationSpecsFuture iAppTransitionAnimationSpecsFuture, IRemoteCallback iRemoteCallback, boolean z, int i) throws RemoteException;

    void overridePendingAppTransitionRemote(RemoteAnimationAdapter remoteAnimationAdapter, int i) throws RemoteException;

    void overridePendingAppTransitionThumbFromLauncher(HardwareBuffer hardwareBuffer, int i, int i2, boolean z, boolean z2, IRemoteCallback iRemoteCallback) throws RemoteException;

    void performTaskFeedbackAnimForMultiWindow(int i, float f, int i2, float f2, boolean z) throws RemoteException;

    void recordTipCount(String str, int i) throws RemoteException;

    @Deprecated
    void reenableKeyguard(IBinder iBinder, int i) throws RemoteException;

    void refreshScreenCaptureDisabled() throws RemoteException;

    boolean registerCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener iCrossWindowBlurEnabledListener) throws RemoteException;

    void registerDecorViewGestureListener(IDecorViewGestureListener iDecorViewGestureListener, int i) throws RemoteException;

    void registerDisplayFoldListener(IDisplayFoldListener iDisplayFoldListener) throws RemoteException;

    int[] registerDisplayWindowListener(IDisplayWindowListener iDisplayWindowListener) throws RemoteException;

    void registerPinnedTaskListener(int i, IPinnedTaskListener iPinnedTaskListener) throws RemoteException;

    int registerProposedRotationListener(IBinder iBinder, IRotationWatcher iRotationWatcher) throws RemoteException;

    boolean registerScreenRecordingCallback(IScreenRecordingCallback iScreenRecordingCallback) throws RemoteException;

    void registerShortcutKey(long j, IShortcutService iShortcutService) throws RemoteException;

    void registerSystemGestureExclusionListener(ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException;

    void registerTaskFpsCallback(int i, ITaskFpsCallback iTaskFpsCallback) throws RemoteException;

    void registerTrustedPresentationListener(IBinder iBinder, ITrustedPresentationListener iTrustedPresentationListener, TrustedPresentationThresholds trustedPresentationThresholds, int i) throws RemoteException;

    void registerVivoFloatWindowListener(IVivoFloatWindowListener iVivoFloatWindowListener, int i, int i2) throws RemoteException;

    void registerVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback iVivoFreeformSettingsStateCallback) throws RemoteException;

    void registerVivoMlDividerTaskStateListener(int i, IBinder iBinder) throws RemoteException;

    boolean registerWallpaperVisibilityListener(IWallpaperVisibilityListener iWallpaperVisibilityListener, int i) throws RemoteException;

    void removeKeyguardLockedStateListener(IKeyguardLockedStateListener iKeyguardLockedStateListener) throws RemoteException;

    void removeRotationWatcher(IRotationWatcher iRotationWatcher) throws RemoteException;

    void removeWindowToken(IBinder iBinder, int i) throws RemoteException;

    void replaceAttachPage(String str, String str2, Bundle bundle) throws RemoteException;

    boolean replaceContentOnDisplay(int i, SurfaceControl surfaceControl) throws RemoteException;

    void requestAppKeyboardShortcuts(IResultReceiver iResultReceiver, int i) throws RemoteException;

    boolean requestAssistScreenshot(IAssistDataReceiver iAssistDataReceiver) throws RemoteException;

    void requestImeKeyboardShortcuts(IResultReceiver iResultReceiver, int i) throws RemoteException;

    void requestScrollCapture(int i, IBinder iBinder, int i2, IScrollCaptureResponseListener iScrollCaptureResponseListener) throws RemoteException;

    void saveMultiLandsDialogFirstKey() throws RemoteException;

    void saveWindowTraceToFile() throws RemoteException;

    Bitmap screenshotWallpaper() throws RemoteException;

    void setActiveTransactionTracing(boolean z) throws RemoteException;

    void setAnimationScale(int i, float f) throws RemoteException;

    void setAnimationScales(float[] fArr) throws RemoteException;

    void setDialogInKeyguard(boolean z) throws RemoteException;

    void setDisplayChangeWindowController(IDisplayChangeWindowController iDisplayChangeWindowController) throws RemoteException;

    void setDisplayHashThrottlingEnabled(boolean z) throws RemoteException;

    void setDisplayImePolicy(int i, int i2) throws RemoteException;

    void setDisplayWindowInsetsController(int i, IDisplayWindowInsetsController iDisplayWindowInsetsController) throws RemoteException;

    void setEventDispatching(boolean z) throws RemoteException;

    void setFingerprintIconRect(int i, int i2, int i3, int i4) throws RemoteException;

    void setFixedToUserRotation(int i, int i2) throws RemoteException;

    void setForcedDisplayDensityForUser(int i, int i2, int i3) throws RemoteException;

    void setForcedDisplayScalingMode(int i, int i2) throws RemoteException;

    void setForcedDisplaySize(int i, int i2, int i3) throws RemoteException;

    void setGlobalDragListener(IGlobalDragListener iGlobalDragListener) throws RemoteException;

    void setIgnoreOrientationRequest(int i, boolean z) throws RemoteException;

    void setInTouchMode(boolean z, int i) throws RemoteException;

    void setInTouchModeOnAllDisplays(boolean z) throws RemoteException;

    void setInputFilter(IInputFilter iInputFilter) throws RemoteException;

    void setInputFilterByPackage(IInputFilter iInputFilter, String str) throws RemoteException;

    void setLauncherOverrideOrientation(IBinder iBinder, int i) throws RemoteException;

    void setLayerTracing(boolean z) throws RemoteException;

    void setLayerTracingFlags(int i) throws RemoteException;

    void setNavBarVirtualKeyHapticFeedbackEnabled(boolean z) throws RemoteException;

    void setPendingFreeformBounds(Rect rect) throws RemoteException;

    void setPendingLandscapeFreeformMode(boolean z) throws RemoteException;

    void setRecentsAppBehindSystemBars(boolean z) throws RemoteException;

    void setRecentsVisibility(boolean z) throws RemoteException;

    void setRemoveContentMode(int i, int i2) throws RemoteException;

    void setShellRootAccessibilityWindow(int i, int i2, IWindow iWindow) throws RemoteException;

    void setShouldShowSystemDecors(int i, boolean z) throws RemoteException;

    void setShouldShowWithInsecureKeyguard(int i, boolean z) throws RemoteException;

    void setSnapshotVisibility(int i, boolean z) throws RemoteException;

    void setStrictModeVisualIndicatorPreference(String str) throws RemoteException;

    void setSwitchingUser(boolean z) throws RemoteException;

    void setTaskLockInputConsumerEnabled(boolean z) throws RemoteException;

    void setTaskSnapshotEnabled(boolean z) throws RemoteException;

    void setUnlockFlags(int i, int i2) throws RemoteException;

    void setUnlockWay(boolean z, int i) throws RemoteException;

    void setVivoFreeformBoundsMap(List<Bundle> list) throws RemoteException;

    void setVivoHoverInputFilter(IVivoHoverInputFilter iVivoHoverInputFilter) throws RemoteException;

    void setWallpaperEnterAnimatorEnable(boolean z) throws RemoteException;

    void setWindowingMode(int i, int i2) throws RemoteException;

    boolean shouldShowSystemDecors(int i) throws RemoteException;

    boolean shouldShowWithInsecureKeyguard(int i) throws RemoteException;

    void showGlobalActions() throws RemoteException;

    void showStrictModeViolation(boolean z) throws RemoteException;

    Bitmap snapshotTaskForRecents(int i) throws RemoteException;

    boolean startDockDragging(IBinder iBinder, Bundle bundle, IBinder iBinder2) throws RemoteException;

    boolean startDoubleWpsSplitScrean(Intent intent) throws RemoteException;

    void startFreezingScreen(int i, int i2) throws RemoteException;

    void startTransitionTrace() throws RemoteException;

    boolean startViewServer(int i) throws RemoteException;

    void startWindowTrace() throws RemoteException;

    void stopFreezingScreen() throws RemoteException;

    void stopTransitionTrace() throws RemoteException;

    boolean stopViewServer() throws RemoteException;

    void stopWindowTrace() throws RemoteException;

    void syncInputTransactions(boolean z) throws RemoteException;

    void thawDisplayRotation(int i, String str) throws RemoteException;

    void thawRotation(String str) throws RemoteException;

    boolean threeFingerScreenshotSwitch() throws RemoteException;

    void trackForRequestDeviceFoldingFeature(String str, String str2) throws RemoteException;

    boolean transferTouchGesture(InputTransferToken inputTransferToken, InputTransferToken inputTransferToken2) throws RemoteException;

    void unRegisterVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback iVivoFreeformSettingsStateCallback) throws RemoteException;

    void unRegisterVivoMlDividerTaskStateListener(int i) throws RemoteException;

    void unregisterCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener iCrossWindowBlurEnabledListener) throws RemoteException;

    void unregisterDecorViewGestureListener(IDecorViewGestureListener iDecorViewGestureListener, int i) throws RemoteException;

    void unregisterDisplayFoldListener(IDisplayFoldListener iDisplayFoldListener) throws RemoteException;

    void unregisterDisplayWindowListener(IDisplayWindowListener iDisplayWindowListener) throws RemoteException;

    void unregisterScreenRecordingCallback(IScreenRecordingCallback iScreenRecordingCallback) throws RemoteException;

    void unregisterSystemGestureExclusionListener(ISystemGestureExclusionListener iSystemGestureExclusionListener, int i) throws RemoteException;

    void unregisterTaskFpsCallback(ITaskFpsCallback iTaskFpsCallback) throws RemoteException;

    void unregisterTrustedPresentationListener(ITrustedPresentationListener iTrustedPresentationListener, int i) throws RemoteException;

    void unregisterVivoFloatWindowListener(IVivoFloatWindowListener iVivoFloatWindowListener) throws RemoteException;

    void unregisterWallpaperVisibilityListener(IWallpaperVisibilityListener iWallpaperVisibilityListener, int i) throws RemoteException;

    void updateDisplayWindowRequestedVisibleTypes(int i, int i2) throws RemoteException;

    void updateInterceptKeyAndAnimationState(boolean z, boolean z2, int i, int i2, IRecentsAnimationRunner iRecentsAnimationRunner) throws RemoteException;

    void updateMinimizeFreeFormIconPos(Point point) throws RemoteException;

    void updateSplitHoverConfig(Bundle bundle) throws RemoteException;

    void updateStaticPrivacyIndicatorBounds(int i, Rect[] rectArr) throws RemoteException;

    void updateVivoMultiLandsOnlineConfig(Bundle bundle) throws RemoteException;

    void updateWallpaperClientVisibility(IBinder iBinder, boolean z) throws RemoteException;

    void updateWallpaperClientVisibilityForDisplay(IBinder iBinder, boolean z, int i) throws RemoteException;

    int useSnapshotState(int i) throws RemoteException;

    VerifiedDisplayHash verifyDisplayHash(DisplayHash displayHash) throws RemoteException;

    int watchRotation(IRotationWatcher iRotationWatcher, int i) throws RemoteException;

    public static class Default implements IWindowManager {
        @Override // android.view.IWindowManager
        public boolean startViewServer(int port) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean stopViewServer() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isViewServerRunning() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public IWindowSession openSession(IWindowSessionCallback callback) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void getInitialDisplaySize(int displayId, Point size) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void getBaseDisplaySize(int displayId, Point size) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setForcedDisplaySize(int displayId, int width, int height) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void clearForcedDisplaySize(int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int getInitialDisplayDensity(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public int getBaseDisplayDensity(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public int getDisplayIdByUniqueId(String uniqueId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void clearForcedDisplayDensityForUser(int displayId, int userId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setForcedDisplayScalingMode(int displayId, int mode) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public String getResolutionConfig() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void getVivoInitialDisplaySize(int displayId, Point size) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setEventDispatching(boolean enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isWindowToken(IBinder binder) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void addWindowToken(IBinder token, int type, int displayId, Bundle options) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void removeWindowToken(IBinder token, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setDisplayChangeWindowController(IDisplayChangeWindowController controller) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public SurfaceControl addShellRoot(int displayId, IWindow client, int shellRootLayer) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setShellRootAccessibilityWindow(int displayId, int shellRootLayer, IWindow target) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void overridePendingAppTransitionMultiThumbFuture(IAppTransitionAnimationSpecsFuture specsFuture, IRemoteCallback startedCallback, boolean scaleUp, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void overridePendingAppTransitionRemote(RemoteAnimationAdapter remoteAnimationAdapter, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void endProlongedAnimations() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void startFreezingScreen(int exitAnim, int enterAnim) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void stopFreezingScreen() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void disableKeyguard(IBinder token, String tag, int userId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void reenableKeyguard(IBinder token, int userId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void exitKeyguardSecurely(IOnKeyguardExitResult callback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isKeyguardLocked() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isKeyguardSecure(int userId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void dismissKeyguard(IKeyguardDismissCallback callback, CharSequence message) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void addKeyguardLockedStateListener(IKeyguardLockedStateListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void removeKeyguardLockedStateListener(IKeyguardLockedStateListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setSwitchingUser(boolean switching) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void closeSystemDialogs(String reason) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public float getAnimationScale(int which) throws RemoteException {
            return 0.0f;
        }

        @Override // android.view.IWindowManager
        public float[] getAnimationScales() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setAnimationScale(int which, float scale) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setAnimationScales(float[] scales) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public float getCurrentAnimatorScale() throws RemoteException {
            return 0.0f;
        }

        @Override // android.view.IWindowManager
        public void setInTouchMode(boolean inTouch, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setInTouchModeOnAllDisplays(boolean inTouch) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isInTouchMode(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void showStrictModeViolation(boolean on) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setStrictModeVisualIndicatorPreference(String enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void refreshScreenCaptureDisabled() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int getDefaultDisplayRotation() throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public int getDisplayUserRotation(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public int watchRotation(IRotationWatcher watcher, int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void removeRotationWatcher(IRotationWatcher watcher) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int registerProposedRotationListener(IBinder contextToken, IRotationWatcher listener) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public int getPreferredOptionsPanelGravity(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void freezeRotation(int rotation, String caller) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void thawRotation(String caller) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isRotationFrozen() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void freezeDisplayRotation(int displayId, int rotation, String caller) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void thawDisplayRotation(int displayId, String caller) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isDisplayRotationFrozen(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setFixedToUserRotation(int displayId, int fixedToUserRotation) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Bitmap screenshotWallpaper() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public SurfaceControl mirrorWallpaperSurface(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean registerWallpaperVisibilityListener(IWallpaperVisibilityListener listener, int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void unregisterWallpaperVisibilityListener(IWallpaperVisibilityListener listener, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void registerSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean requestAssistScreenshot(IAssistDataReceiver receiver) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void hideTransientBars(int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setRecentsVisibility(boolean visible) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void updateStaticPrivacyIndicatorBounds(int displayId, Rect[] staticBounds) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean hasNavigationBar(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void lockNow(Bundle options) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isSafeModeEnabled() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean clearWindowContentFrameStats(IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public WindowContentFrameStats getWindowContentFrameStats(IBinder token) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public int getDockedStackSide() throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void registerPinnedTaskListener(int displayId, IPinnedTaskListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void requestAppKeyboardShortcuts(IResultReceiver receiver, int deviceId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void requestImeKeyboardShortcuts(IResultReceiver receiver, int deviceId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void getStableInsets(int displayId, Rect outInsets) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void registerShortcutKey(long shortcutCode, IShortcutService keySubscriber) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void createInputConsumer(IBinder token, String name, int displayId, InputChannel inputChannel) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean destroyInputConsumer(IBinder token, int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setTaskLockInputConsumerEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Region getCurrentImeTouchRegion() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void registerDisplayFoldListener(IDisplayFoldListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterDisplayFoldListener(IDisplayFoldListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int[] registerDisplayWindowListener(IDisplayWindowListener listener) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void unregisterDisplayWindowListener(IDisplayWindowListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void startWindowTrace() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void stopWindowTrace() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void saveWindowTraceToFile() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isWindowTraceEnabled() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void startTransitionTrace() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void stopTransitionTrace() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isTransitionTraceEnabled() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public int getWindowingMode(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void setWindowingMode(int displayId, int mode) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int getRemoveContentMode(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void setRemoveContentMode(int displayId, int mode) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean shouldShowWithInsecureKeyguard(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setShouldShowWithInsecureKeyguard(int displayId, boolean shouldShow) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean shouldShowSystemDecors(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setShouldShowSystemDecors(int displayId, boolean shouldShow) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int getDisplayImePolicy(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void setDisplayImePolicy(int displayId, int imePolicy) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void syncInputTransactions(boolean waitForAnimations) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isLayerTracing() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setLayerTracing(boolean enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean mirrorDisplay(int displayId, SurfaceControl outSurfaceControl) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void setDisplayWindowInsetsController(int displayId, IDisplayWindowInsetsController displayWindowInsetsController) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void updateDisplayWindowRequestedVisibleTypes(int displayId, int requestedVisibleTypes) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean getWindowInsets(int displayId, IBinder token, InsetsState outInsetsState) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public List<DisplayInfo> getPossibleDisplayInfo(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void showGlobalActions() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setLayerTracingFlags(int flags) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setActiveTransactionTracing(boolean active) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void requestScrollCapture(int displayId, IBinder behindClient, int taskId, IScrollCaptureResponseListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void holdLock(IBinder token, int durationMs) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public String[] getSupportedDisplayHashAlgorithms() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public VerifiedDisplayHash verifyDisplayHash(DisplayHash displayHash) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setDisplayHashThrottlingEnabled(boolean enable) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public WindowContextInfo attachWindowContextToDisplayArea(IApplicationThread appThread, IBinder clientToken, int type, int displayId, Bundle options) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public WindowContextInfo attachWindowContextToWindowToken(IApplicationThread appThread, IBinder clientToken, IBinder token) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public WindowContextInfo attachWindowContextToDisplayContent(IApplicationThread appThread, IBinder clientToken, int displayId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void detachWindowContext(IBinder clientToken) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean registerCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener listener) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void unregisterCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isTaskSnapshotSupported() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public int getImeDisplayId() throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void setTaskSnapshotEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void registerTaskFpsCallback(int taskId, ITaskFpsCallback callback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterTaskFpsCallback(ITaskFpsCallback listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Bitmap snapshotTaskForRecents(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int getLetterboxBackgroundColorInArgb() throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public boolean isLetterboxBackgroundMultiColored() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void captureDisplay(int displayId, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void captureDisplayExcludeLayers(int displayId, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener listener, String[] excludeLayerNames) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isGlobalKey(int keyCode) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean addToSurfaceSyncGroup(IBinder syncGroupToken, boolean parentSyncGroupMerge, ISurfaceSyncGroupCompletedListener completedListener, AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void markSurfaceSyncGroupReady(IBinder syncGroupToken) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public List<ComponentName> notifyScreenshotListeners(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public int useSnapshotState(int module) throws RemoteException {
            return 0;
        }

        @Override // android.view.IWindowManager
        public void createSnapshotWindow(int module) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setSnapshotVisibility(int module, boolean show) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setUnlockWay(boolean googleUnlock, int module) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setUnlockFlags(int module, int flags) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void hideNightClock(int module, boolean hide) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setDialogInKeyguard(boolean inKeyguard) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setFingerprintIconRect(int left, int top, int right, int bottom) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setInputFilter(IInputFilter filter) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setInputFilterByPackage(IInputFilter filter, String packageName) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public InputChannel monitorInput(String inputChannelName) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public InputChannel monitorInputByDisplay(String inputChannelName, int displayId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean replaceContentOnDisplay(int displayId, SurfaceControl sc) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void registerDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void registerTrustedPresentationListener(IBinder window, ITrustedPresentationListener listener, TrustedPresentationThresholds thresholds, int id) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterTrustedPresentationListener(ITrustedPresentationListener listener, int id) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean registerScreenRecordingCallback(IScreenRecordingCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void unregisterScreenRecordingCallback(IScreenRecordingCallback callback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setGlobalDragListener(IGlobalDragListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean transferTouchGesture(InputTransferToken transferFromToken, InputTransferToken transferToToken) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void overridePendingAppTransitionThumbFromLauncher(HardwareBuffer srcThumb, int startX, int startY, boolean scaleUp, boolean animateExit, IRemoteCallback animateCallback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void forceHideNavBar(IBinder token, boolean hide) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void registerVivoFloatWindowListener(IVivoFloatWindowListener listener, int minWidth, int minHeight) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unregisterVivoFloatWindowListener(IVivoFloatWindowListener listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public String[] getVivoCurrentFloatWindowPackageNames(int minWidth, int minHeight) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public String[] getVivoCurrentFloatWindowNames() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setLauncherOverrideOrientation(IBinder token, int orientation) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean hasRecentAnimation() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void registerVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback settingsStateCallback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unRegisterVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback settingsStateCallback) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public List<Bundle> getVivoFreeformTasks() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setPendingLandscapeFreeformMode(boolean landscapeFreeformMode) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Rect hasOtherMiniFreeformInDefaultBounds() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void updateMinimizeFreeFormIconPos(Point position) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void checkStartRecentActivity(int miniFreeformTaskId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setVivoFreeformBoundsMap(List<Bundle> bundleList) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformDefaultBounds(boolean isLandscapeFreeformMode, boolean isMiniFreeform, int skipTaskId, int specialModeType) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformDefaultBoundsForGame(boolean isLandscapeFreeformMode, boolean isMiniFreeform, int skipTaskId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getMiniFreeformDefaultBounds(boolean isLandscape, boolean isLandscapeFreeformMode, Rect screenSize, int specialModeType) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformDefaultBoundsWhenSlipInside(boolean isLandscapeFreeformMode) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformBoundsForNotificationPull(boolean isLandscapeFreeformMode) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public List<Bundle> getFreeformDefaultBoundsWhenOrientationChange() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformBoundsWhenUnMinimized(int taskId, boolean isForceToRegular) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getPersistencePackageBounds(String pkgName, int userId, boolean isLandscapeMode) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Rect getFreeformLandscapeModeChangeBounds(boolean isPortraitToLandscape, boolean isMiniFreeform, Rect originBounds) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setPendingFreeformBounds(Rect bounds) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isLandOrientationFreeform(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void updateInterceptKeyAndAnimationState(boolean homeEnabled, boolean backEnabled, int recentAnimationState, int focusTaskId, IRecentsAnimationRunner runner) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public IVivoScreenshotManager getForegroundAppScreeshotManager() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void updateWallpaperClientVisibility(IBinder token, boolean visible) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void setWallpaperEnterAnimatorEnable(boolean enable) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void updateWallpaperClientVisibilityForDisplay(IBinder token, boolean visible, int displayId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public String getNavigationBarPolicy(IWindow window) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void applyNavColorForWindow(IWindow window, int color, int chinbarType) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isAspectRestricted(IWindow window) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean hasBottomGestureBarSource() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isLayoutBottom(IWindow window) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean hasTaskBarAndVisible() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public String fetchSystemSetting(String keyword) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Bundle invokeSync(String packageName, String method, String params, Bundle objects) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean startDoubleWpsSplitScrean(Intent intent) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public Rect getWpsSplitScreanHotArea() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean startDockDragging(IBinder windowToken, Bundle bundle, IBinder binder) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void performTaskFeedbackAnimForMultiWindow(int taskid, float scale, int duration, float corner, boolean needborder) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isPackageEnableMultiLands(int displayId, String pkg) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isVideoFullScreenForMultiLands(int displayId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean hasMultiLandsConfig(String pkg) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public Bundle getMultiLandsPackageInfoForEmbedding(String pkg) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean isPkgEnableMultiLandsForEmbedding(int displayId, String pkg) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void replaceAttachPage(String pkgName, String attachPage, Bundle bundle) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public IBinder getCustomEmbeddingFocusedTFToken(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public int[] getMultiLandsSystemConfig() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean isInVivoMultiLandsConfig(String key, String packageName) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void updateVivoMultiLandsOnlineConfig(Bundle data) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void saveMultiLandsDialogFirstKey() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public Bitmap[] getEmbeddingBitmaps(IBinder leftAr, IBinder rightAr) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public Bundle getTaskInfoForDivider(IBinder leftAr) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void recordTipCount(String key, int count) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public int[] getTipCount(List<String> keyList) throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void registerVivoMlDividerTaskStateListener(int taskId, IBinder token) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void unRegisterVivoMlDividerTaskStateListener(int taskId) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public String getCurrentFocusName() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public void setVivoHoverInputFilter(IVivoHoverInputFilter listener) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void updateSplitHoverConfig(Bundle data) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void exitVivoSplitHover(boolean activeExit) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void enterVivoSplitHoverIfNeed() throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public void notifyHoverAnimFinished(boolean isEnter) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean isActivityVivoHoverEnabled(String packageName, String shortComponentName) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void trackForRequestDeviceFoldingFeature(String packageName, String shortComponentName) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public boolean canAppStartInVivoSplitHover(String packageName, int userId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean canAppDirectEnterSplitHover(String packageName, int taskId, int userId) throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isInVivoSplitHoverMode() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public void informActivityCreated(IBinder token, WindowAnimBoostManager.WindowAnimBoostInfo animBoostInfo) throws RemoteException {
        }

        @Override // android.view.IWindowManager
        public List<String> getSurfaceViewPkg() throws RemoteException {
            return null;
        }

        @Override // android.view.IWindowManager
        public boolean isKeyguardShowingAndNotOccluded() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean isNavigationBarShowing() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean canNavigationBarMove() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public boolean threeFingerScreenshotSwitch() throws RemoteException {
            return false;
        }

        @Override // android.view.IWindowManager
        public List getResolutions() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IWindowManager {
        public static final String DESCRIPTOR = "android.view.IWindowManager";
        static final int TRANSACTION_addKeyguardLockedStateListener = 35;
        static final int TRANSACTION_addShellRoot = 22;
        static final int TRANSACTION_addToSurfaceSyncGroup = 145;
        static final int TRANSACTION_addWindowToken = 19;
        static final int TRANSACTION_applyNavColorForWindow = 202;
        static final int TRANSACTION_attachWindowContextToDisplayArea = 127;
        static final int TRANSACTION_attachWindowContextToDisplayContent = 129;
        static final int TRANSACTION_attachWindowContextToWindowToken = 128;
        static final int TRANSACTION_canAppDirectEnterSplitHover = 239;
        static final int TRANSACTION_canAppStartInVivoSplitHover = 238;
        static final int TRANSACTION_canNavigationBarMove = 245;
        static final int TRANSACTION_captureDisplay = 142;
        static final int TRANSACTION_captureDisplayExcludeLayers = 143;
        static final int TRANSACTION_checkStartRecentActivity = 183;
        static final int TRANSACTION_clearForcedDisplayDensityForUser = 13;
        static final int TRANSACTION_clearForcedDisplaySize = 8;
        static final int TRANSACTION_clearWindowContentFrameStats = 78;
        static final int TRANSACTION_closeSystemDialogs = 38;
        static final int TRANSACTION_createInputConsumer = 86;
        static final int TRANSACTION_createSnapshotWindow = 149;
        static final int TRANSACTION_destroyInputConsumer = 87;
        static final int TRANSACTION_detachWindowContext = 130;
        static final int TRANSACTION_disableKeyguard = 29;
        static final int TRANSACTION_dismissKeyguard = 34;
        static final int TRANSACTION_endProlongedAnimations = 26;
        static final int TRANSACTION_enterVivoSplitHoverIfNeed = 234;
        static final int TRANSACTION_exitKeyguardSecurely = 31;
        static final int TRANSACTION_exitVivoSplitHover = 233;
        static final int TRANSACTION_fetchSystemSetting = 207;
        static final int TRANSACTION_forceHideNavBar = 170;
        static final int TRANSACTION_freezeDisplayRotation = 59;
        static final int TRANSACTION_freezeRotation = 56;
        static final int TRANSACTION_getAnimationScale = 39;
        static final int TRANSACTION_getAnimationScales = 40;
        static final int TRANSACTION_getBaseDisplayDensity = 10;
        static final int TRANSACTION_getBaseDisplaySize = 6;
        static final int TRANSACTION_getCurrentAnimatorScale = 43;
        static final int TRANSACTION_getCurrentFocusName = 230;
        static final int TRANSACTION_getCurrentImeTouchRegion = 89;
        static final int TRANSACTION_getCustomEmbeddingFocusedTFToken = 219;
        static final int TRANSACTION_getDefaultDisplayRotation = 50;
        static final int TRANSACTION_getDisplayIdByUniqueId = 11;
        static final int TRANSACTION_getDisplayImePolicy = 109;
        static final int TRANSACTION_getDisplayUserRotation = 51;
        static final int TRANSACTION_getDockedStackSide = 80;
        static final int TRANSACTION_getEmbeddingBitmaps = 224;
        static final int TRANSACTION_getForegroundAppScreeshotManager = 197;
        static final int TRANSACTION_getFreeformBoundsForNotificationPull = 189;
        static final int TRANSACTION_getFreeformBoundsWhenUnMinimized = 191;
        static final int TRANSACTION_getFreeformDefaultBounds = 185;
        static final int TRANSACTION_getFreeformDefaultBoundsForGame = 186;
        static final int TRANSACTION_getFreeformDefaultBoundsWhenOrientationChange = 190;
        static final int TRANSACTION_getFreeformDefaultBoundsWhenSlipInside = 188;
        static final int TRANSACTION_getFreeformLandscapeModeChangeBounds = 193;
        static final int TRANSACTION_getImeDisplayId = 134;
        static final int TRANSACTION_getInitialDisplayDensity = 9;
        static final int TRANSACTION_getInitialDisplaySize = 5;
        static final int TRANSACTION_getLetterboxBackgroundColorInArgb = 140;
        static final int TRANSACTION_getMiniFreeformDefaultBounds = 187;
        static final int TRANSACTION_getMultiLandsPackageInfoForEmbedding = 216;
        static final int TRANSACTION_getMultiLandsSystemConfig = 220;
        static final int TRANSACTION_getNavigationBarPolicy = 201;
        static final int TRANSACTION_getPersistencePackageBounds = 192;
        static final int TRANSACTION_getPossibleDisplayInfo = 118;
        static final int TRANSACTION_getPreferredOptionsPanelGravity = 55;
        static final int TRANSACTION_getRemoveContentMode = 103;
        static final int TRANSACTION_getResolutionConfig = 15;
        static final int TRANSACTION_getResolutions = 247;
        static final int TRANSACTION_getStableInsets = 84;
        static final int TRANSACTION_getSupportedDisplayHashAlgorithms = 124;
        static final int TRANSACTION_getSurfaceViewPkg = 242;
        static final int TRANSACTION_getTaskInfoForDivider = 225;
        static final int TRANSACTION_getTipCount = 227;
        static final int TRANSACTION_getVivoCurrentFloatWindowNames = 174;
        static final int TRANSACTION_getVivoCurrentFloatWindowPackageNames = 173;
        static final int TRANSACTION_getVivoFreeformTasks = 179;
        static final int TRANSACTION_getVivoInitialDisplaySize = 16;
        static final int TRANSACTION_getWindowContentFrameStats = 79;
        static final int TRANSACTION_getWindowInsets = 117;
        static final int TRANSACTION_getWindowingMode = 101;
        static final int TRANSACTION_getWpsSplitScreanHotArea = 210;
        static final int TRANSACTION_hasBottomGestureBarSource = 204;
        static final int TRANSACTION_hasMultiLandsConfig = 215;
        static final int TRANSACTION_hasNavigationBar = 75;
        static final int TRANSACTION_hasOtherMiniFreeformInDefaultBounds = 181;
        static final int TRANSACTION_hasRecentAnimation = 176;
        static final int TRANSACTION_hasTaskBarAndVisible = 206;
        static final int TRANSACTION_hideNightClock = 153;
        static final int TRANSACTION_hideTransientBars = 71;
        static final int TRANSACTION_holdLock = 123;
        static final int TRANSACTION_informActivityCreated = 241;
        static final int TRANSACTION_invokeSync = 208;
        static final int TRANSACTION_isActivityVivoHoverEnabled = 236;
        static final int TRANSACTION_isAspectRestricted = 203;
        static final int TRANSACTION_isDisplayRotationFrozen = 61;
        static final int TRANSACTION_isGlobalKey = 144;
        static final int TRANSACTION_isInTouchMode = 46;
        static final int TRANSACTION_isInVivoMultiLandsConfig = 221;
        static final int TRANSACTION_isInVivoSplitHoverMode = 240;
        static final int TRANSACTION_isKeyguardLocked = 32;
        static final int TRANSACTION_isKeyguardSecure = 33;
        static final int TRANSACTION_isKeyguardShowingAndNotOccluded = 243;
        static final int TRANSACTION_isLandOrientationFreeform = 195;
        static final int TRANSACTION_isLayerTracing = 112;
        static final int TRANSACTION_isLayoutBottom = 205;
        static final int TRANSACTION_isLetterboxBackgroundMultiColored = 141;
        static final int TRANSACTION_isNavigationBarShowing = 244;
        static final int TRANSACTION_isPackageEnableMultiLands = 213;
        static final int TRANSACTION_isPkgEnableMultiLandsForEmbedding = 217;
        static final int TRANSACTION_isRotationFrozen = 58;
        static final int TRANSACTION_isSafeModeEnabled = 77;
        static final int TRANSACTION_isTaskSnapshotSupported = 133;
        static final int TRANSACTION_isTransitionTraceEnabled = 100;
        static final int TRANSACTION_isVideoFullScreenForMultiLands = 214;
        static final int TRANSACTION_isViewServerRunning = 3;
        static final int TRANSACTION_isWindowToken = 18;
        static final int TRANSACTION_isWindowTraceEnabled = 97;
        static final int TRANSACTION_lockNow = 76;
        static final int TRANSACTION_markSurfaceSyncGroupReady = 146;
        static final int TRANSACTION_mirrorDisplay = 114;
        static final int TRANSACTION_mirrorWallpaperSurface = 65;
        static final int TRANSACTION_monitorInput = 158;
        static final int TRANSACTION_monitorInputByDisplay = 159;
        static final int TRANSACTION_notifyHoverAnimFinished = 235;
        static final int TRANSACTION_notifyScreenshotListeners = 147;
        static final int TRANSACTION_openSession = 4;
        static final int TRANSACTION_overridePendingAppTransitionMultiThumbFuture = 24;
        static final int TRANSACTION_overridePendingAppTransitionRemote = 25;
        static final int TRANSACTION_overridePendingAppTransitionThumbFromLauncher = 169;
        static final int TRANSACTION_performTaskFeedbackAnimForMultiWindow = 212;
        static final int TRANSACTION_recordTipCount = 226;
        static final int TRANSACTION_reenableKeyguard = 30;
        static final int TRANSACTION_refreshScreenCaptureDisabled = 49;
        static final int TRANSACTION_registerCrossWindowBlurEnabledListener = 131;
        static final int TRANSACTION_registerDecorViewGestureListener = 161;
        static final int TRANSACTION_registerDisplayFoldListener = 90;
        static final int TRANSACTION_registerDisplayWindowListener = 92;
        static final int TRANSACTION_registerPinnedTaskListener = 81;
        static final int TRANSACTION_registerProposedRotationListener = 54;
        static final int TRANSACTION_registerScreenRecordingCallback = 165;
        static final int TRANSACTION_registerShortcutKey = 85;
        static final int TRANSACTION_registerSystemGestureExclusionListener = 68;
        static final int TRANSACTION_registerTaskFpsCallback = 136;
        static final int TRANSACTION_registerTrustedPresentationListener = 163;
        static final int TRANSACTION_registerVivoFloatWindowListener = 171;
        static final int TRANSACTION_registerVivoFreeformSettingsStateCallback = 177;
        static final int TRANSACTION_registerVivoMlDividerTaskStateListener = 228;
        static final int TRANSACTION_registerWallpaperVisibilityListener = 66;
        static final int TRANSACTION_removeKeyguardLockedStateListener = 36;
        static final int TRANSACTION_removeRotationWatcher = 53;
        static final int TRANSACTION_removeWindowToken = 20;
        static final int TRANSACTION_replaceAttachPage = 218;
        static final int TRANSACTION_replaceContentOnDisplay = 160;
        static final int TRANSACTION_requestAppKeyboardShortcuts = 82;
        static final int TRANSACTION_requestAssistScreenshot = 70;
        static final int TRANSACTION_requestImeKeyboardShortcuts = 83;
        static final int TRANSACTION_requestScrollCapture = 122;
        static final int TRANSACTION_saveMultiLandsDialogFirstKey = 223;
        static final int TRANSACTION_saveWindowTraceToFile = 96;
        static final int TRANSACTION_screenshotWallpaper = 64;
        static final int TRANSACTION_setActiveTransactionTracing = 121;
        static final int TRANSACTION_setAnimationScale = 41;
        static final int TRANSACTION_setAnimationScales = 42;
        static final int TRANSACTION_setDialogInKeyguard = 154;
        static final int TRANSACTION_setDisplayChangeWindowController = 21;
        static final int TRANSACTION_setDisplayHashThrottlingEnabled = 126;
        static final int TRANSACTION_setDisplayImePolicy = 110;
        static final int TRANSACTION_setDisplayWindowInsetsController = 115;
        static final int TRANSACTION_setEventDispatching = 17;
        static final int TRANSACTION_setFingerprintIconRect = 155;
        static final int TRANSACTION_setFixedToUserRotation = 62;
        static final int TRANSACTION_setForcedDisplayDensityForUser = 12;
        static final int TRANSACTION_setForcedDisplayScalingMode = 14;
        static final int TRANSACTION_setForcedDisplaySize = 7;
        static final int TRANSACTION_setGlobalDragListener = 167;
        static final int TRANSACTION_setIgnoreOrientationRequest = 63;
        static final int TRANSACTION_setInTouchMode = 44;
        static final int TRANSACTION_setInTouchModeOnAllDisplays = 45;
        static final int TRANSACTION_setInputFilter = 156;
        static final int TRANSACTION_setInputFilterByPackage = 157;
        static final int TRANSACTION_setLauncherOverrideOrientation = 175;
        static final int TRANSACTION_setLayerTracing = 113;
        static final int TRANSACTION_setLayerTracingFlags = 120;
        static final int TRANSACTION_setNavBarVirtualKeyHapticFeedbackEnabled = 74;
        static final int TRANSACTION_setPendingFreeformBounds = 194;
        static final int TRANSACTION_setPendingLandscapeFreeformMode = 180;
        static final int TRANSACTION_setRecentsAppBehindSystemBars = 139;
        static final int TRANSACTION_setRecentsVisibility = 72;
        static final int TRANSACTION_setRemoveContentMode = 104;
        static final int TRANSACTION_setShellRootAccessibilityWindow = 23;
        static final int TRANSACTION_setShouldShowSystemDecors = 108;
        static final int TRANSACTION_setShouldShowWithInsecureKeyguard = 106;
        static final int TRANSACTION_setSnapshotVisibility = 150;
        static final int TRANSACTION_setStrictModeVisualIndicatorPreference = 48;
        static final int TRANSACTION_setSwitchingUser = 37;
        static final int TRANSACTION_setTaskLockInputConsumerEnabled = 88;
        static final int TRANSACTION_setTaskSnapshotEnabled = 135;
        static final int TRANSACTION_setUnlockFlags = 152;
        static final int TRANSACTION_setUnlockWay = 151;
        static final int TRANSACTION_setVivoFreeformBoundsMap = 184;
        static final int TRANSACTION_setVivoHoverInputFilter = 231;
        static final int TRANSACTION_setWallpaperEnterAnimatorEnable = 199;
        static final int TRANSACTION_setWindowingMode = 102;
        static final int TRANSACTION_shouldShowSystemDecors = 107;
        static final int TRANSACTION_shouldShowWithInsecureKeyguard = 105;
        static final int TRANSACTION_showGlobalActions = 119;
        static final int TRANSACTION_showStrictModeViolation = 47;
        static final int TRANSACTION_snapshotTaskForRecents = 138;
        static final int TRANSACTION_startDockDragging = 211;
        static final int TRANSACTION_startDoubleWpsSplitScrean = 209;
        static final int TRANSACTION_startFreezingScreen = 27;
        static final int TRANSACTION_startTransitionTrace = 98;
        static final int TRANSACTION_startViewServer = 1;
        static final int TRANSACTION_startWindowTrace = 94;
        static final int TRANSACTION_stopFreezingScreen = 28;
        static final int TRANSACTION_stopTransitionTrace = 99;
        static final int TRANSACTION_stopViewServer = 2;
        static final int TRANSACTION_stopWindowTrace = 95;
        static final int TRANSACTION_syncInputTransactions = 111;
        static final int TRANSACTION_thawDisplayRotation = 60;
        static final int TRANSACTION_thawRotation = 57;
        static final int TRANSACTION_threeFingerScreenshotSwitch = 246;
        static final int TRANSACTION_trackForRequestDeviceFoldingFeature = 237;
        static final int TRANSACTION_transferTouchGesture = 168;
        static final int TRANSACTION_unRegisterVivoFreeformSettingsStateCallback = 178;
        static final int TRANSACTION_unRegisterVivoMlDividerTaskStateListener = 229;
        static final int TRANSACTION_unregisterCrossWindowBlurEnabledListener = 132;
        static final int TRANSACTION_unregisterDecorViewGestureListener = 162;
        static final int TRANSACTION_unregisterDisplayFoldListener = 91;
        static final int TRANSACTION_unregisterDisplayWindowListener = 93;
        static final int TRANSACTION_unregisterScreenRecordingCallback = 166;
        static final int TRANSACTION_unregisterSystemGestureExclusionListener = 69;
        static final int TRANSACTION_unregisterTaskFpsCallback = 137;
        static final int TRANSACTION_unregisterTrustedPresentationListener = 164;
        static final int TRANSACTION_unregisterVivoFloatWindowListener = 172;
        static final int TRANSACTION_unregisterWallpaperVisibilityListener = 67;
        static final int TRANSACTION_updateDisplayWindowRequestedVisibleTypes = 116;
        static final int TRANSACTION_updateInterceptKeyAndAnimationState = 196;
        static final int TRANSACTION_updateMinimizeFreeFormIconPos = 182;
        static final int TRANSACTION_updateSplitHoverConfig = 232;
        static final int TRANSACTION_updateStaticPrivacyIndicatorBounds = 73;
        static final int TRANSACTION_updateVivoMultiLandsOnlineConfig = 222;
        static final int TRANSACTION_updateWallpaperClientVisibility = 198;
        static final int TRANSACTION_updateWallpaperClientVisibilityForDisplay = 200;
        static final int TRANSACTION_useSnapshotState = 148;
        static final int TRANSACTION_verifyDisplayHash = 125;
        static final int TRANSACTION_watchRotation = 52;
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

        public static IWindowManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IWindowManager)) {
                return (IWindowManager) iin;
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
                    return "startViewServer";
                case 2:
                    return "stopViewServer";
                case 3:
                    return "isViewServerRunning";
                case 4:
                    return "openSession";
                case 5:
                    return "getInitialDisplaySize";
                case 6:
                    return "getBaseDisplaySize";
                case 7:
                    return "setForcedDisplaySize";
                case 8:
                    return "clearForcedDisplaySize";
                case 9:
                    return "getInitialDisplayDensity";
                case 10:
                    return "getBaseDisplayDensity";
                case 11:
                    return "getDisplayIdByUniqueId";
                case 12:
                    return "setForcedDisplayDensityForUser";
                case 13:
                    return "clearForcedDisplayDensityForUser";
                case 14:
                    return "setForcedDisplayScalingMode";
                case 15:
                    return "getResolutionConfig";
                case 16:
                    return "getVivoInitialDisplaySize";
                case 17:
                    return "setEventDispatching";
                case 18:
                    return "isWindowToken";
                case 19:
                    return "addWindowToken";
                case 20:
                    return "removeWindowToken";
                case 21:
                    return "setDisplayChangeWindowController";
                case 22:
                    return "addShellRoot";
                case 23:
                    return "setShellRootAccessibilityWindow";
                case 24:
                    return "overridePendingAppTransitionMultiThumbFuture";
                case 25:
                    return "overridePendingAppTransitionRemote";
                case 26:
                    return "endProlongedAnimations";
                case 27:
                    return "startFreezingScreen";
                case 28:
                    return "stopFreezingScreen";
                case 29:
                    return "disableKeyguard";
                case 30:
                    return "reenableKeyguard";
                case 31:
                    return "exitKeyguardSecurely";
                case 32:
                    return "isKeyguardLocked";
                case 33:
                    return "isKeyguardSecure";
                case 34:
                    return "dismissKeyguard";
                case 35:
                    return "addKeyguardLockedStateListener";
                case 36:
                    return "removeKeyguardLockedStateListener";
                case 37:
                    return "setSwitchingUser";
                case 38:
                    return "closeSystemDialogs";
                case 39:
                    return "getAnimationScale";
                case 40:
                    return "getAnimationScales";
                case 41:
                    return "setAnimationScale";
                case 42:
                    return "setAnimationScales";
                case 43:
                    return "getCurrentAnimatorScale";
                case 44:
                    return "setInTouchMode";
                case 45:
                    return "setInTouchModeOnAllDisplays";
                case 46:
                    return "isInTouchMode";
                case 47:
                    return "showStrictModeViolation";
                case 48:
                    return "setStrictModeVisualIndicatorPreference";
                case 49:
                    return "refreshScreenCaptureDisabled";
                case 50:
                    return "getDefaultDisplayRotation";
                case 51:
                    return "getDisplayUserRotation";
                case 52:
                    return "watchRotation";
                case 53:
                    return "removeRotationWatcher";
                case 54:
                    return "registerProposedRotationListener";
                case 55:
                    return "getPreferredOptionsPanelGravity";
                case 56:
                    return "freezeRotation";
                case 57:
                    return "thawRotation";
                case 58:
                    return "isRotationFrozen";
                case 59:
                    return "freezeDisplayRotation";
                case 60:
                    return "thawDisplayRotation";
                case 61:
                    return "isDisplayRotationFrozen";
                case 62:
                    return "setFixedToUserRotation";
                case 63:
                    return "setIgnoreOrientationRequest";
                case 64:
                    return "screenshotWallpaper";
                case 65:
                    return "mirrorWallpaperSurface";
                case 66:
                    return "registerWallpaperVisibilityListener";
                case 67:
                    return "unregisterWallpaperVisibilityListener";
                case 68:
                    return "registerSystemGestureExclusionListener";
                case 69:
                    return "unregisterSystemGestureExclusionListener";
                case 70:
                    return "requestAssistScreenshot";
                case 71:
                    return "hideTransientBars";
                case 72:
                    return "setRecentsVisibility";
                case 73:
                    return "updateStaticPrivacyIndicatorBounds";
                case 74:
                    return "setNavBarVirtualKeyHapticFeedbackEnabled";
                case 75:
                    return "hasNavigationBar";
                case 76:
                    return "lockNow";
                case 77:
                    return "isSafeModeEnabled";
                case 78:
                    return "clearWindowContentFrameStats";
                case 79:
                    return "getWindowContentFrameStats";
                case 80:
                    return "getDockedStackSide";
                case 81:
                    return "registerPinnedTaskListener";
                case 82:
                    return "requestAppKeyboardShortcuts";
                case 83:
                    return "requestImeKeyboardShortcuts";
                case 84:
                    return "getStableInsets";
                case 85:
                    return "registerShortcutKey";
                case 86:
                    return "createInputConsumer";
                case 87:
                    return "destroyInputConsumer";
                case 88:
                    return "setTaskLockInputConsumerEnabled";
                case 89:
                    return "getCurrentImeTouchRegion";
                case 90:
                    return "registerDisplayFoldListener";
                case 91:
                    return "unregisterDisplayFoldListener";
                case 92:
                    return "registerDisplayWindowListener";
                case 93:
                    return "unregisterDisplayWindowListener";
                case 94:
                    return "startWindowTrace";
                case 95:
                    return "stopWindowTrace";
                case 96:
                    return "saveWindowTraceToFile";
                case 97:
                    return "isWindowTraceEnabled";
                case 98:
                    return "startTransitionTrace";
                case 99:
                    return "stopTransitionTrace";
                case 100:
                    return "isTransitionTraceEnabled";
                case 101:
                    return "getWindowingMode";
                case 102:
                    return "setWindowingMode";
                case 103:
                    return "getRemoveContentMode";
                case 104:
                    return "setRemoveContentMode";
                case 105:
                    return "shouldShowWithInsecureKeyguard";
                case 106:
                    return "setShouldShowWithInsecureKeyguard";
                case 107:
                    return "shouldShowSystemDecors";
                case 108:
                    return "setShouldShowSystemDecors";
                case 109:
                    return "getDisplayImePolicy";
                case 110:
                    return "setDisplayImePolicy";
                case 111:
                    return "syncInputTransactions";
                case 112:
                    return "isLayerTracing";
                case 113:
                    return "setLayerTracing";
                case 114:
                    return "mirrorDisplay";
                case 115:
                    return "setDisplayWindowInsetsController";
                case 116:
                    return "updateDisplayWindowRequestedVisibleTypes";
                case 117:
                    return "getWindowInsets";
                case 118:
                    return "getPossibleDisplayInfo";
                case 119:
                    return "showGlobalActions";
                case 120:
                    return "setLayerTracingFlags";
                case 121:
                    return "setActiveTransactionTracing";
                case 122:
                    return "requestScrollCapture";
                case 123:
                    return "holdLock";
                case 124:
                    return "getSupportedDisplayHashAlgorithms";
                case 125:
                    return "verifyDisplayHash";
                case 126:
                    return "setDisplayHashThrottlingEnabled";
                case 127:
                    return "attachWindowContextToDisplayArea";
                case 128:
                    return "attachWindowContextToWindowToken";
                case 129:
                    return "attachWindowContextToDisplayContent";
                case 130:
                    return "detachWindowContext";
                case 131:
                    return "registerCrossWindowBlurEnabledListener";
                case 132:
                    return "unregisterCrossWindowBlurEnabledListener";
                case 133:
                    return "isTaskSnapshotSupported";
                case 134:
                    return "getImeDisplayId";
                case 135:
                    return "setTaskSnapshotEnabled";
                case 136:
                    return "registerTaskFpsCallback";
                case 137:
                    return "unregisterTaskFpsCallback";
                case 138:
                    return "snapshotTaskForRecents";
                case 139:
                    return "setRecentsAppBehindSystemBars";
                case 140:
                    return "getLetterboxBackgroundColorInArgb";
                case 141:
                    return "isLetterboxBackgroundMultiColored";
                case 142:
                    return "captureDisplay";
                case 143:
                    return "captureDisplayExcludeLayers";
                case 144:
                    return "isGlobalKey";
                case 145:
                    return "addToSurfaceSyncGroup";
                case 146:
                    return "markSurfaceSyncGroupReady";
                case 147:
                    return "notifyScreenshotListeners";
                case 148:
                    return "useSnapshotState";
                case 149:
                    return "createSnapshotWindow";
                case 150:
                    return "setSnapshotVisibility";
                case 151:
                    return "setUnlockWay";
                case 152:
                    return "setUnlockFlags";
                case 153:
                    return "hideNightClock";
                case 154:
                    return "setDialogInKeyguard";
                case 155:
                    return "setFingerprintIconRect";
                case 156:
                    return "setInputFilter";
                case 157:
                    return "setInputFilterByPackage";
                case 158:
                    return "monitorInput";
                case 159:
                    return "monitorInputByDisplay";
                case 160:
                    return "replaceContentOnDisplay";
                case 161:
                    return "registerDecorViewGestureListener";
                case 162:
                    return "unregisterDecorViewGestureListener";
                case 163:
                    return "registerTrustedPresentationListener";
                case 164:
                    return "unregisterTrustedPresentationListener";
                case 165:
                    return "registerScreenRecordingCallback";
                case 166:
                    return "unregisterScreenRecordingCallback";
                case 167:
                    return "setGlobalDragListener";
                case 168:
                    return "transferTouchGesture";
                case 169:
                    return "overridePendingAppTransitionThumbFromLauncher";
                case 170:
                    return "forceHideNavBar";
                case 171:
                    return "registerVivoFloatWindowListener";
                case 172:
                    return "unregisterVivoFloatWindowListener";
                case 173:
                    return "getVivoCurrentFloatWindowPackageNames";
                case 174:
                    return "getVivoCurrentFloatWindowNames";
                case 175:
                    return "setLauncherOverrideOrientation";
                case 176:
                    return "hasRecentAnimation";
                case 177:
                    return "registerVivoFreeformSettingsStateCallback";
                case 178:
                    return "unRegisterVivoFreeformSettingsStateCallback";
                case 179:
                    return "getVivoFreeformTasks";
                case 180:
                    return "setPendingLandscapeFreeformMode";
                case 181:
                    return "hasOtherMiniFreeformInDefaultBounds";
                case 182:
                    return "updateMinimizeFreeFormIconPos";
                case 183:
                    return "checkStartRecentActivity";
                case 184:
                    return "setVivoFreeformBoundsMap";
                case 185:
                    return "getFreeformDefaultBounds";
                case 186:
                    return "getFreeformDefaultBoundsForGame";
                case 187:
                    return "getMiniFreeformDefaultBounds";
                case 188:
                    return "getFreeformDefaultBoundsWhenSlipInside";
                case 189:
                    return "getFreeformBoundsForNotificationPull";
                case 190:
                    return "getFreeformDefaultBoundsWhenOrientationChange";
                case 191:
                    return "getFreeformBoundsWhenUnMinimized";
                case 192:
                    return "getPersistencePackageBounds";
                case 193:
                    return "getFreeformLandscapeModeChangeBounds";
                case 194:
                    return "setPendingFreeformBounds";
                case 195:
                    return "isLandOrientationFreeform";
                case 196:
                    return "updateInterceptKeyAndAnimationState";
                case 197:
                    return "getForegroundAppScreeshotManager";
                case 198:
                    return "updateWallpaperClientVisibility";
                case 199:
                    return "setWallpaperEnterAnimatorEnable";
                case 200:
                    return "updateWallpaperClientVisibilityForDisplay";
                case 201:
                    return "getNavigationBarPolicy";
                case 202:
                    return "applyNavColorForWindow";
                case 203:
                    return "isAspectRestricted";
                case 204:
                    return "hasBottomGestureBarSource";
                case 205:
                    return "isLayoutBottom";
                case 206:
                    return "hasTaskBarAndVisible";
                case 207:
                    return "fetchSystemSetting";
                case 208:
                    return "invokeSync";
                case 209:
                    return "startDoubleWpsSplitScrean";
                case 210:
                    return "getWpsSplitScreanHotArea";
                case 211:
                    return "startDockDragging";
                case 212:
                    return "performTaskFeedbackAnimForMultiWindow";
                case 213:
                    return "isPackageEnableMultiLands";
                case 214:
                    return "isVideoFullScreenForMultiLands";
                case 215:
                    return "hasMultiLandsConfig";
                case 216:
                    return "getMultiLandsPackageInfoForEmbedding";
                case 217:
                    return "isPkgEnableMultiLandsForEmbedding";
                case 218:
                    return "replaceAttachPage";
                case 219:
                    return "getCustomEmbeddingFocusedTFToken";
                case 220:
                    return "getMultiLandsSystemConfig";
                case 221:
                    return "isInVivoMultiLandsConfig";
                case 222:
                    return "updateVivoMultiLandsOnlineConfig";
                case 223:
                    return "saveMultiLandsDialogFirstKey";
                case 224:
                    return "getEmbeddingBitmaps";
                case 225:
                    return "getTaskInfoForDivider";
                case 226:
                    return "recordTipCount";
                case 227:
                    return "getTipCount";
                case 228:
                    return "registerVivoMlDividerTaskStateListener";
                case 229:
                    return "unRegisterVivoMlDividerTaskStateListener";
                case 230:
                    return "getCurrentFocusName";
                case 231:
                    return "setVivoHoverInputFilter";
                case 232:
                    return "updateSplitHoverConfig";
                case 233:
                    return "exitVivoSplitHover";
                case 234:
                    return "enterVivoSplitHoverIfNeed";
                case 235:
                    return "notifyHoverAnimFinished";
                case 236:
                    return "isActivityVivoHoverEnabled";
                case 237:
                    return "trackForRequestDeviceFoldingFeature";
                case 238:
                    return "canAppStartInVivoSplitHover";
                case 239:
                    return "canAppDirectEnterSplitHover";
                case 240:
                    return "isInVivoSplitHoverMode";
                case 241:
                    return "informActivityCreated";
                case 242:
                    return "getSurfaceViewPkg";
                case 243:
                    return "isKeyguardShowingAndNotOccluded";
                case 244:
                    return "isNavigationBarShowing";
                case 245:
                    return "canNavigationBarMove";
                case 246:
                    return "threeFingerScreenshotSwitch";
                case 247:
                    return "getResolutions";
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
                    boolean _result = startViewServer(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = stopViewServer();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    boolean _result3 = isViewServerRunning();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    IWindowSessionCallback _arg02 = IWindowSessionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    IWindowSession _result4 = openSession(_arg02);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result4);
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    Point _arg1 = new Point();
                    data.enforceNoDataAvail();
                    getInitialDisplaySize(_arg03, _arg1);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg1, 1);
                    return true;
                case 6:
                    int _arg04 = data.readInt();
                    Point _arg12 = new Point();
                    data.enforceNoDataAvail();
                    getBaseDisplaySize(_arg04, _arg12);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg12, 1);
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    int _arg13 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    setForcedDisplaySize(_arg05, _arg13, _arg2);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    clearForcedDisplaySize(_arg06);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = getInitialDisplayDensity(_arg07);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 10:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = getBaseDisplayDensity(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 11:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    int _result7 = getDisplayIdByUniqueId(_arg09);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 12:
                    int _arg010 = data.readInt();
                    int _arg14 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    setForcedDisplayDensityForUser(_arg010, _arg14, _arg22);
                    reply.writeNoException();
                    return true;
                case 13:
                    int _arg011 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    clearForcedDisplayDensityForUser(_arg011, _arg15);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _arg012 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    setForcedDisplayScalingMode(_arg012, _arg16);
                    reply.writeNoException();
                    return true;
                case 15:
                    String _result8 = getResolutionConfig();
                    reply.writeNoException();
                    reply.writeString(_result8);
                    return true;
                case 16:
                    int _arg013 = data.readInt();
                    Point _arg17 = new Point();
                    data.enforceNoDataAvail();
                    getVivoInitialDisplaySize(_arg013, _arg17);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg17, 1);
                    return true;
                case 17:
                    boolean _arg014 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setEventDispatching(_arg014);
                    reply.writeNoException();
                    return true;
                case 18:
                    IBinder _arg015 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result9 = isWindowToken(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 19:
                    IBinder _arg016 = data.readStrongBinder();
                    int _arg18 = data.readInt();
                    int _arg23 = data.readInt();
                    Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    addWindowToken(_arg016, _arg18, _arg23, _arg3);
                    reply.writeNoException();
                    return true;
                case 20:
                    IBinder _arg017 = data.readStrongBinder();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    removeWindowToken(_arg017, _arg19);
                    reply.writeNoException();
                    return true;
                case 21:
                    IDisplayChangeWindowController _arg018 = IDisplayChangeWindowController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setDisplayChangeWindowController(_arg018);
                    reply.writeNoException();
                    return true;
                case 22:
                    int _arg019 = data.readInt();
                    IWindow _arg110 = IWindow.Stub.asInterface(data.readStrongBinder());
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    SurfaceControl _result10 = addShellRoot(_arg019, _arg110, _arg24);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 23:
                    int _arg020 = data.readInt();
                    int _arg111 = data.readInt();
                    IWindow _arg25 = IWindow.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setShellRootAccessibilityWindow(_arg020, _arg111, _arg25);
                    reply.writeNoException();
                    return true;
                case 24:
                    IAppTransitionAnimationSpecsFuture _arg021 = IAppTransitionAnimationSpecsFuture.Stub.asInterface(data.readStrongBinder());
                    IRemoteCallback _arg112 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg26 = data.readBoolean();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    overridePendingAppTransitionMultiThumbFuture(_arg021, _arg112, _arg26, _arg32);
                    reply.writeNoException();
                    return true;
                case 25:
                    RemoteAnimationAdapter _arg022 = (RemoteAnimationAdapter) data.readTypedObject(RemoteAnimationAdapter.CREATOR);
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    overridePendingAppTransitionRemote(_arg022, _arg113);
                    reply.writeNoException();
                    return true;
                case 26:
                    endProlongedAnimations();
                    reply.writeNoException();
                    return true;
                case 27:
                    int _arg023 = data.readInt();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    startFreezingScreen(_arg023, _arg114);
                    reply.writeNoException();
                    return true;
                case 28:
                    stopFreezingScreen();
                    reply.writeNoException();
                    return true;
                case 29:
                    IBinder _arg024 = data.readStrongBinder();
                    String _arg115 = data.readString();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    disableKeyguard(_arg024, _arg115, _arg27);
                    reply.writeNoException();
                    return true;
                case 30:
                    IBinder _arg025 = data.readStrongBinder();
                    int _arg116 = data.readInt();
                    data.enforceNoDataAvail();
                    reenableKeyguard(_arg025, _arg116);
                    reply.writeNoException();
                    return true;
                case 31:
                    IOnKeyguardExitResult _arg026 = IOnKeyguardExitResult.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    exitKeyguardSecurely(_arg026);
                    reply.writeNoException();
                    return true;
                case 32:
                    boolean _result11 = isKeyguardLocked();
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 33:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = isKeyguardSecure(_arg027);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 34:
                    IKeyguardDismissCallback _arg028 = IKeyguardDismissCallback.Stub.asInterface(data.readStrongBinder());
                    CharSequence _arg117 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    data.enforceNoDataAvail();
                    dismissKeyguard(_arg028, _arg117);
                    reply.writeNoException();
                    return true;
                case 35:
                    IKeyguardLockedStateListener _arg029 = IKeyguardLockedStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addKeyguardLockedStateListener(_arg029);
                    reply.writeNoException();
                    return true;
                case 36:
                    IKeyguardLockedStateListener _arg030 = IKeyguardLockedStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeKeyguardLockedStateListener(_arg030);
                    reply.writeNoException();
                    return true;
                case 37:
                    boolean _arg031 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSwitchingUser(_arg031);
                    reply.writeNoException();
                    return true;
                case 38:
                    String _arg032 = data.readString();
                    data.enforceNoDataAvail();
                    closeSystemDialogs(_arg032);
                    reply.writeNoException();
                    return true;
                case 39:
                    int _arg033 = data.readInt();
                    data.enforceNoDataAvail();
                    float _result13 = getAnimationScale(_arg033);
                    reply.writeNoException();
                    reply.writeFloat(_result13);
                    return true;
                case 40:
                    float[] _result14 = getAnimationScales();
                    reply.writeNoException();
                    reply.writeFloatArray(_result14);
                    return true;
                case 41:
                    int _arg034 = data.readInt();
                    float _arg118 = data.readFloat();
                    data.enforceNoDataAvail();
                    setAnimationScale(_arg034, _arg118);
                    reply.writeNoException();
                    return true;
                case 42:
                    float[] _arg035 = data.createFloatArray();
                    data.enforceNoDataAvail();
                    setAnimationScales(_arg035);
                    reply.writeNoException();
                    return true;
                case 43:
                    float _result15 = getCurrentAnimatorScale();
                    reply.writeNoException();
                    reply.writeFloat(_result15);
                    return true;
                case 44:
                    boolean _arg036 = data.readBoolean();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    setInTouchMode(_arg036, _arg119);
                    reply.writeNoException();
                    return true;
                case 45:
                    boolean _arg037 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setInTouchModeOnAllDisplays(_arg037);
                    reply.writeNoException();
                    return true;
                case 46:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result16 = isInTouchMode(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 47:
                    boolean _arg039 = data.readBoolean();
                    data.enforceNoDataAvail();
                    showStrictModeViolation(_arg039);
                    reply.writeNoException();
                    return true;
                case 48:
                    String _arg040 = data.readString();
                    data.enforceNoDataAvail();
                    setStrictModeVisualIndicatorPreference(_arg040);
                    reply.writeNoException();
                    return true;
                case 49:
                    refreshScreenCaptureDisabled();
                    reply.writeNoException();
                    return true;
                case 50:
                    int _result17 = getDefaultDisplayRotation();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 51:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result18 = getDisplayUserRotation(_arg041);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 52:
                    IRotationWatcher _arg042 = IRotationWatcher.Stub.asInterface(data.readStrongBinder());
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result19 = watchRotation(_arg042, _arg120);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 53:
                    IBinder _arg043 = data.readStrongBinder();
                    IRotationWatcher _arg044 = IRotationWatcher.Stub.asInterface(_arg043);
                    data.enforceNoDataAvail();
                    removeRotationWatcher(_arg044);
                    reply.writeNoException();
                    return true;
                case 54:
                    IBinder _arg045 = data.readStrongBinder();
                    IRotationWatcher _arg121 = IRotationWatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result20 = registerProposedRotationListener(_arg045, _arg121);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 55:
                    int _arg046 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result21 = getPreferredOptionsPanelGravity(_arg046);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 56:
                    int _arg047 = data.readInt();
                    String _arg122 = data.readString();
                    data.enforceNoDataAvail();
                    freezeRotation(_arg047, _arg122);
                    reply.writeNoException();
                    return true;
                case 57:
                    String _arg048 = data.readString();
                    data.enforceNoDataAvail();
                    thawRotation(_arg048);
                    reply.writeNoException();
                    return true;
                case 58:
                    boolean _result22 = isRotationFrozen();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 59:
                    int _arg049 = data.readInt();
                    int _arg123 = data.readInt();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    freezeDisplayRotation(_arg049, _arg123, _arg28);
                    reply.writeNoException();
                    return true;
                case 60:
                    int _arg050 = data.readInt();
                    String _arg124 = data.readString();
                    data.enforceNoDataAvail();
                    thawDisplayRotation(_arg050, _arg124);
                    reply.writeNoException();
                    return true;
                case 61:
                    int _arg051 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result23 = isDisplayRotationFrozen(_arg051);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 62:
                    int _arg052 = data.readInt();
                    int _arg125 = data.readInt();
                    data.enforceNoDataAvail();
                    setFixedToUserRotation(_arg052, _arg125);
                    reply.writeNoException();
                    return true;
                case 63:
                    int _arg053 = data.readInt();
                    boolean _arg126 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setIgnoreOrientationRequest(_arg053, _arg126);
                    reply.writeNoException();
                    return true;
                case 64:
                    Bitmap _result24 = screenshotWallpaper();
                    reply.writeNoException();
                    reply.writeTypedObject(_result24, 1);
                    return true;
                case 65:
                    int _arg054 = data.readInt();
                    data.enforceNoDataAvail();
                    SurfaceControl _result25 = mirrorWallpaperSurface(_arg054);
                    reply.writeNoException();
                    reply.writeTypedObject(_result25, 1);
                    return true;
                case 66:
                    IWallpaperVisibilityListener _arg055 = IWallpaperVisibilityListener.Stub.asInterface(data.readStrongBinder());
                    int _arg127 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = registerWallpaperVisibilityListener(_arg055, _arg127);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 67:
                    IWallpaperVisibilityListener _arg056 = IWallpaperVisibilityListener.Stub.asInterface(data.readStrongBinder());
                    int _arg128 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterWallpaperVisibilityListener(_arg056, _arg128);
                    reply.writeNoException();
                    return true;
                case 68:
                    ISystemGestureExclusionListener _arg057 = ISystemGestureExclusionListener.Stub.asInterface(data.readStrongBinder());
                    int _arg129 = data.readInt();
                    data.enforceNoDataAvail();
                    registerSystemGestureExclusionListener(_arg057, _arg129);
                    reply.writeNoException();
                    return true;
                case 69:
                    ISystemGestureExclusionListener _arg058 = ISystemGestureExclusionListener.Stub.asInterface(data.readStrongBinder());
                    int _arg130 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterSystemGestureExclusionListener(_arg058, _arg130);
                    reply.writeNoException();
                    return true;
                case 70:
                    IAssistDataReceiver _arg059 = IAssistDataReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result27 = requestAssistScreenshot(_arg059);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 71:
                    int _arg060 = data.readInt();
                    data.enforceNoDataAvail();
                    hideTransientBars(_arg060);
                    return true;
                case 72:
                    boolean _arg061 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRecentsVisibility(_arg061);
                    return true;
                case 73:
                    int _arg062 = data.readInt();
                    Rect[] _arg131 = (Rect[]) data.createTypedArray(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    updateStaticPrivacyIndicatorBounds(_arg062, _arg131);
                    return true;
                case 74:
                    boolean _arg063 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNavBarVirtualKeyHapticFeedbackEnabled(_arg063);
                    reply.writeNoException();
                    return true;
                case 75:
                    int _arg064 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result28 = hasNavigationBar(_arg064);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 76:
                    Bundle _arg065 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    lockNow(_arg065);
                    reply.writeNoException();
                    return true;
                case 77:
                    boolean _result29 = isSafeModeEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 78:
                    IBinder _arg066 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result30 = clearWindowContentFrameStats(_arg066);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 79:
                    IBinder _arg067 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    WindowContentFrameStats _result31 = getWindowContentFrameStats(_arg067);
                    reply.writeNoException();
                    reply.writeTypedObject(_result31, 1);
                    return true;
                case 80:
                    int _result32 = getDockedStackSide();
                    reply.writeNoException();
                    reply.writeInt(_result32);
                    return true;
                case 81:
                    int _arg068 = data.readInt();
                    IPinnedTaskListener _arg132 = IPinnedTaskListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerPinnedTaskListener(_arg068, _arg132);
                    reply.writeNoException();
                    return true;
                case 82:
                    IResultReceiver _arg069 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    int _arg133 = data.readInt();
                    data.enforceNoDataAvail();
                    requestAppKeyboardShortcuts(_arg069, _arg133);
                    reply.writeNoException();
                    return true;
                case 83:
                    IResultReceiver _arg070 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    int _arg134 = data.readInt();
                    data.enforceNoDataAvail();
                    requestImeKeyboardShortcuts(_arg070, _arg134);
                    reply.writeNoException();
                    return true;
                case 84:
                    int _arg071 = data.readInt();
                    Rect _arg135 = new Rect();
                    data.enforceNoDataAvail();
                    getStableInsets(_arg071, _arg135);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg135, 1);
                    return true;
                case 85:
                    long _arg072 = data.readLong();
                    IShortcutService _arg136 = IShortcutService.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerShortcutKey(_arg072, _arg136);
                    reply.writeNoException();
                    return true;
                case 86:
                    IBinder _arg073 = data.readStrongBinder();
                    String _arg137 = data.readString();
                    int _arg29 = data.readInt();
                    InputChannel _arg33 = new InputChannel();
                    data.enforceNoDataAvail();
                    createInputConsumer(_arg073, _arg137, _arg29, _arg33);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg33, 1);
                    return true;
                case 87:
                    IBinder _arg074 = data.readStrongBinder();
                    int _arg138 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result33 = destroyInputConsumer(_arg074, _arg138);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 88:
                    boolean _arg075 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setTaskLockInputConsumerEnabled(_arg075);
                    reply.writeNoException();
                    return true;
                case 89:
                    Region _result34 = getCurrentImeTouchRegion();
                    reply.writeNoException();
                    reply.writeTypedObject(_result34, 1);
                    return true;
                case 90:
                    IDisplayFoldListener _arg076 = IDisplayFoldListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDisplayFoldListener(_arg076);
                    reply.writeNoException();
                    return true;
                case 91:
                    IDisplayFoldListener _arg077 = IDisplayFoldListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterDisplayFoldListener(_arg077);
                    reply.writeNoException();
                    return true;
                case 92:
                    IDisplayWindowListener _arg078 = IDisplayWindowListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int[] _result35 = registerDisplayWindowListener(_arg078);
                    reply.writeNoException();
                    reply.writeIntArray(_result35);
                    return true;
                case 93:
                    IDisplayWindowListener _arg079 = IDisplayWindowListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterDisplayWindowListener(_arg079);
                    reply.writeNoException();
                    return true;
                case 94:
                    startWindowTrace();
                    reply.writeNoException();
                    return true;
                case 95:
                    stopWindowTrace();
                    reply.writeNoException();
                    return true;
                case 96:
                    saveWindowTraceToFile();
                    reply.writeNoException();
                    return true;
                case 97:
                    boolean _result36 = isWindowTraceEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 98:
                    startTransitionTrace();
                    reply.writeNoException();
                    return true;
                case 99:
                    stopTransitionTrace();
                    reply.writeNoException();
                    return true;
                case 100:
                    boolean _result37 = isTransitionTraceEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 101:
                    int _arg080 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result38 = getWindowingMode(_arg080);
                    reply.writeNoException();
                    reply.writeInt(_result38);
                    return true;
                case 102:
                    int _arg081 = data.readInt();
                    int _arg139 = data.readInt();
                    data.enforceNoDataAvail();
                    setWindowingMode(_arg081, _arg139);
                    reply.writeNoException();
                    return true;
                case 103:
                    int _arg082 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result39 = getRemoveContentMode(_arg082);
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case 104:
                    int _arg083 = data.readInt();
                    int _arg140 = data.readInt();
                    data.enforceNoDataAvail();
                    setRemoveContentMode(_arg083, _arg140);
                    reply.writeNoException();
                    return true;
                case 105:
                    int _arg084 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result40 = shouldShowWithInsecureKeyguard(_arg084);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 106:
                    int _arg085 = data.readInt();
                    boolean _arg141 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setShouldShowWithInsecureKeyguard(_arg085, _arg141);
                    reply.writeNoException();
                    return true;
                case 107:
                    int _arg086 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result41 = shouldShowSystemDecors(_arg086);
                    reply.writeNoException();
                    reply.writeBoolean(_result41);
                    return true;
                case 108:
                    int _arg087 = data.readInt();
                    boolean _arg142 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setShouldShowSystemDecors(_arg087, _arg142);
                    reply.writeNoException();
                    return true;
                case 109:
                    int _arg088 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result42 = getDisplayImePolicy(_arg088);
                    reply.writeNoException();
                    reply.writeInt(_result42);
                    return true;
                case 110:
                    int _arg089 = data.readInt();
                    int _arg143 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayImePolicy(_arg089, _arg143);
                    reply.writeNoException();
                    return true;
                case 111:
                    boolean _arg090 = data.readBoolean();
                    data.enforceNoDataAvail();
                    syncInputTransactions(_arg090);
                    reply.writeNoException();
                    return true;
                case 112:
                    boolean _result43 = isLayerTracing();
                    reply.writeNoException();
                    reply.writeBoolean(_result43);
                    return true;
                case 113:
                    boolean _arg091 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setLayerTracing(_arg091);
                    reply.writeNoException();
                    return true;
                case 114:
                    int _arg092 = data.readInt();
                    SurfaceControl _arg144 = new SurfaceControl();
                    data.enforceNoDataAvail();
                    boolean _result44 = mirrorDisplay(_arg092, _arg144);
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    reply.writeTypedObject(_arg144, 1);
                    return true;
                case 115:
                    int _arg093 = data.readInt();
                    IDisplayWindowInsetsController _arg145 = IDisplayWindowInsetsController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setDisplayWindowInsetsController(_arg093, _arg145);
                    reply.writeNoException();
                    return true;
                case 116:
                    int _arg094 = data.readInt();
                    int _arg146 = data.readInt();
                    data.enforceNoDataAvail();
                    updateDisplayWindowRequestedVisibleTypes(_arg094, _arg146);
                    reply.writeNoException();
                    return true;
                case 117:
                    int _arg095 = data.readInt();
                    IBinder _arg147 = data.readStrongBinder();
                    InsetsState _arg210 = new InsetsState();
                    data.enforceNoDataAvail();
                    boolean _result45 = getWindowInsets(_arg095, _arg147, _arg210);
                    reply.writeNoException();
                    reply.writeBoolean(_result45);
                    reply.writeTypedObject(_arg210, 1);
                    return true;
                case 118:
                    int _arg096 = data.readInt();
                    data.enforceNoDataAvail();
                    List<DisplayInfo> _result46 = getPossibleDisplayInfo(_arg096);
                    reply.writeNoException();
                    reply.writeTypedList(_result46, 1);
                    return true;
                case 119:
                    showGlobalActions();
                    reply.writeNoException();
                    return true;
                case 120:
                    int _arg097 = data.readInt();
                    data.enforceNoDataAvail();
                    setLayerTracingFlags(_arg097);
                    reply.writeNoException();
                    return true;
                case 121:
                    boolean _arg098 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setActiveTransactionTracing(_arg098);
                    reply.writeNoException();
                    return true;
                case 122:
                    int _arg099 = data.readInt();
                    IBinder _arg148 = data.readStrongBinder();
                    int _arg211 = data.readInt();
                    IScrollCaptureResponseListener _arg34 = IScrollCaptureResponseListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    requestScrollCapture(_arg099, _arg148, _arg211, _arg34);
                    reply.writeNoException();
                    return true;
                case 123:
                    IBinder _arg0100 = data.readStrongBinder();
                    int _arg149 = data.readInt();
                    data.enforceNoDataAvail();
                    holdLock(_arg0100, _arg149);
                    reply.writeNoException();
                    return true;
                case 124:
                    String[] _result47 = getSupportedDisplayHashAlgorithms();
                    reply.writeNoException();
                    reply.writeStringArray(_result47);
                    return true;
                case 125:
                    DisplayHash _arg0101 = (DisplayHash) data.readTypedObject(DisplayHash.CREATOR);
                    data.enforceNoDataAvail();
                    VerifiedDisplayHash _result48 = verifyDisplayHash(_arg0101);
                    reply.writeNoException();
                    reply.writeTypedObject(_result48, 1);
                    return true;
                case 126:
                    boolean _arg0102 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDisplayHashThrottlingEnabled(_arg0102);
                    reply.writeNoException();
                    return true;
                case 127:
                    IApplicationThread _arg0103 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    IBinder _arg150 = data.readStrongBinder();
                    int _arg212 = data.readInt();
                    int _arg35 = data.readInt();
                    Bundle _arg4 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    WindowContextInfo _result49 = attachWindowContextToDisplayArea(_arg0103, _arg150, _arg212, _arg35, _arg4);
                    reply.writeNoException();
                    reply.writeTypedObject(_result49, 1);
                    return true;
                case 128:
                    IApplicationThread _arg0104 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    IBinder _arg151 = data.readStrongBinder();
                    IBinder _arg213 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    WindowContextInfo _result50 = attachWindowContextToWindowToken(_arg0104, _arg151, _arg213);
                    reply.writeNoException();
                    reply.writeTypedObject(_result50, 1);
                    return true;
                case 129:
                    IBinder _arg0105 = data.readStrongBinder();
                    IApplicationThread _arg0106 = IApplicationThread.Stub.asInterface(_arg0105);
                    IBinder _arg152 = data.readStrongBinder();
                    int _arg214 = data.readInt();
                    data.enforceNoDataAvail();
                    WindowContextInfo _result51 = attachWindowContextToDisplayContent(_arg0106, _arg152, _arg214);
                    reply.writeNoException();
                    reply.writeTypedObject(_result51, 1);
                    return true;
                case 130:
                    IBinder _arg0107 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    detachWindowContext(_arg0107);
                    reply.writeNoException();
                    return true;
                case 131:
                    ICrossWindowBlurEnabledListener _arg0108 = ICrossWindowBlurEnabledListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result52 = registerCrossWindowBlurEnabledListener(_arg0108);
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 132:
                    ICrossWindowBlurEnabledListener _arg0109 = ICrossWindowBlurEnabledListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCrossWindowBlurEnabledListener(_arg0109);
                    reply.writeNoException();
                    return true;
                case 133:
                    boolean _result53 = isTaskSnapshotSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 134:
                    int _result54 = getImeDisplayId();
                    reply.writeNoException();
                    reply.writeInt(_result54);
                    return true;
                case 135:
                    boolean _arg0110 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setTaskSnapshotEnabled(_arg0110);
                    reply.writeNoException();
                    return true;
                case 136:
                    int _arg0111 = data.readInt();
                    ITaskFpsCallback _arg153 = ITaskFpsCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTaskFpsCallback(_arg0111, _arg153);
                    reply.writeNoException();
                    return true;
                case 137:
                    ITaskFpsCallback _arg0112 = ITaskFpsCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterTaskFpsCallback(_arg0112);
                    reply.writeNoException();
                    return true;
                case 138:
                    int _arg0113 = data.readInt();
                    data.enforceNoDataAvail();
                    Bitmap _result55 = snapshotTaskForRecents(_arg0113);
                    reply.writeNoException();
                    reply.writeTypedObject(_result55, 1);
                    return true;
                case 139:
                    boolean _arg0114 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRecentsAppBehindSystemBars(_arg0114);
                    reply.writeNoException();
                    return true;
                case 140:
                    int _result56 = getLetterboxBackgroundColorInArgb();
                    reply.writeNoException();
                    reply.writeInt(_result56);
                    return true;
                case 141:
                    boolean _result57 = isLetterboxBackgroundMultiColored();
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 142:
                    int _arg0115 = data.readInt();
                    ScreenCapture.CaptureArgs _arg154 = (ScreenCapture.CaptureArgs) data.readTypedObject(ScreenCapture.CaptureArgs.CREATOR);
                    ScreenCapture.ScreenCaptureListener _arg215 = (ScreenCapture.ScreenCaptureListener) data.readTypedObject(ScreenCapture.ScreenCaptureListener.CREATOR);
                    data.enforceNoDataAvail();
                    captureDisplay(_arg0115, _arg154, _arg215);
                    return true;
                case 143:
                    int _arg0116 = data.readInt();
                    ScreenCapture.CaptureArgs _arg155 = (ScreenCapture.CaptureArgs) data.readTypedObject(ScreenCapture.CaptureArgs.CREATOR);
                    ScreenCapture.ScreenCaptureListener _arg216 = (ScreenCapture.ScreenCaptureListener) data.readTypedObject(ScreenCapture.ScreenCaptureListener.CREATOR);
                    String[] _arg36 = data.createStringArray();
                    data.enforceNoDataAvail();
                    captureDisplayExcludeLayers(_arg0116, _arg155, _arg216, _arg36);
                    return true;
                case 144:
                    int _arg0117 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result58 = isGlobalKey(_arg0117);
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 145:
                    IBinder _arg0118 = data.readStrongBinder();
                    boolean _arg156 = data.readBoolean();
                    ISurfaceSyncGroupCompletedListener _arg217 = ISurfaceSyncGroupCompletedListener.Stub.asInterface(data.readStrongBinder());
                    AddToSurfaceSyncGroupResult _arg37 = new AddToSurfaceSyncGroupResult();
                    data.enforceNoDataAvail();
                    boolean _result59 = addToSurfaceSyncGroup(_arg0118, _arg156, _arg217, _arg37);
                    reply.writeNoException();
                    reply.writeBoolean(_result59);
                    reply.writeTypedObject(_arg37, 1);
                    return true;
                case 146:
                    IBinder _arg0119 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    markSurfaceSyncGroupReady(_arg0119);
                    return true;
                case 147:
                    int _arg0120 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ComponentName> _result60 = notifyScreenshotListeners(_arg0120);
                    reply.writeNoException();
                    reply.writeTypedList(_result60, 1);
                    return true;
                case 148:
                    int _arg0121 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result61 = useSnapshotState(_arg0121);
                    reply.writeNoException();
                    reply.writeInt(_result61);
                    return true;
                case 149:
                    int _arg0122 = data.readInt();
                    data.enforceNoDataAvail();
                    createSnapshotWindow(_arg0122);
                    reply.writeNoException();
                    return true;
                case 150:
                    int _arg0123 = data.readInt();
                    boolean _arg157 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSnapshotVisibility(_arg0123, _arg157);
                    reply.writeNoException();
                    return true;
                case 151:
                    boolean _arg0124 = data.readBoolean();
                    int _arg158 = data.readInt();
                    data.enforceNoDataAvail();
                    setUnlockWay(_arg0124, _arg158);
                    reply.writeNoException();
                    return true;
                case 152:
                    int _arg0125 = data.readInt();
                    int _arg159 = data.readInt();
                    data.enforceNoDataAvail();
                    setUnlockFlags(_arg0125, _arg159);
                    reply.writeNoException();
                    return true;
                case 153:
                    int _arg0126 = data.readInt();
                    boolean _arg160 = data.readBoolean();
                    data.enforceNoDataAvail();
                    hideNightClock(_arg0126, _arg160);
                    reply.writeNoException();
                    return true;
                case 154:
                    boolean _arg0127 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDialogInKeyguard(_arg0127);
                    reply.writeNoException();
                    return true;
                case 155:
                    int _arg0128 = data.readInt();
                    int _arg161 = data.readInt();
                    int _arg218 = data.readInt();
                    int _arg38 = data.readInt();
                    data.enforceNoDataAvail();
                    setFingerprintIconRect(_arg0128, _arg161, _arg218, _arg38);
                    reply.writeNoException();
                    return true;
                case 156:
                    IInputFilter _arg0129 = IInputFilter.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setInputFilter(_arg0129);
                    reply.writeNoException();
                    return true;
                case 157:
                    IInputFilter _arg0130 = IInputFilter.Stub.asInterface(data.readStrongBinder());
                    String _arg162 = data.readString();
                    data.enforceNoDataAvail();
                    setInputFilterByPackage(_arg0130, _arg162);
                    reply.writeNoException();
                    return true;
                case 158:
                    String _arg0131 = data.readString();
                    data.enforceNoDataAvail();
                    InputChannel _result62 = monitorInput(_arg0131);
                    reply.writeNoException();
                    reply.writeTypedObject(_result62, 1);
                    return true;
                case 159:
                    String _arg0132 = data.readString();
                    int _arg163 = data.readInt();
                    data.enforceNoDataAvail();
                    InputChannel _result63 = monitorInputByDisplay(_arg0132, _arg163);
                    reply.writeNoException();
                    reply.writeTypedObject(_result63, 1);
                    return true;
                case 160:
                    int _arg0133 = data.readInt();
                    SurfaceControl _arg164 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result64 = replaceContentOnDisplay(_arg0133, _arg164);
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 161:
                    IDecorViewGestureListener _arg0134 = IDecorViewGestureListener.Stub.asInterface(data.readStrongBinder());
                    int _arg165 = data.readInt();
                    data.enforceNoDataAvail();
                    registerDecorViewGestureListener(_arg0134, _arg165);
                    reply.writeNoException();
                    return true;
                case 162:
                    IBinder _arg0135 = data.readStrongBinder();
                    IDecorViewGestureListener _arg0136 = IDecorViewGestureListener.Stub.asInterface(_arg0135);
                    int _arg166 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterDecorViewGestureListener(_arg0136, _arg166);
                    reply.writeNoException();
                    return true;
                case 163:
                    IBinder _arg0137 = data.readStrongBinder();
                    ITrustedPresentationListener _arg167 = ITrustedPresentationListener.Stub.asInterface(data.readStrongBinder());
                    TrustedPresentationThresholds _arg219 = (TrustedPresentationThresholds) data.readTypedObject(TrustedPresentationThresholds.CREATOR);
                    int _arg39 = data.readInt();
                    data.enforceNoDataAvail();
                    registerTrustedPresentationListener(_arg0137, _arg167, _arg219, _arg39);
                    reply.writeNoException();
                    return true;
                case 164:
                    ITrustedPresentationListener _arg0138 = ITrustedPresentationListener.Stub.asInterface(data.readStrongBinder());
                    int _arg168 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterTrustedPresentationListener(_arg0138, _arg168);
                    reply.writeNoException();
                    return true;
                case 165:
                    IScreenRecordingCallback _arg0139 = IScreenRecordingCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result65 = registerScreenRecordingCallback(_arg0139);
                    reply.writeNoException();
                    reply.writeBoolean(_result65);
                    return true;
                case 166:
                    IScreenRecordingCallback _arg0140 = IScreenRecordingCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterScreenRecordingCallback(_arg0140);
                    reply.writeNoException();
                    return true;
                case 167:
                    IGlobalDragListener _arg0141 = IGlobalDragListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setGlobalDragListener(_arg0141);
                    reply.writeNoException();
                    return true;
                case 168:
                    InputTransferToken _arg0142 = (InputTransferToken) data.readTypedObject(InputTransferToken.CREATOR);
                    InputTransferToken _arg169 = (InputTransferToken) data.readTypedObject(InputTransferToken.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result66 = transferTouchGesture(_arg0142, _arg169);
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 169:
                    HardwareBuffer _arg0143 = (HardwareBuffer) data.readTypedObject(HardwareBuffer.CREATOR);
                    int _arg170 = data.readInt();
                    int _arg220 = data.readInt();
                    boolean _arg310 = data.readBoolean();
                    boolean _arg42 = data.readBoolean();
                    IRemoteCallback _arg5 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    overridePendingAppTransitionThumbFromLauncher(_arg0143, _arg170, _arg220, _arg310, _arg42, _arg5);
                    reply.writeNoException();
                    return true;
                case 170:
                    IBinder _arg0144 = data.readStrongBinder();
                    boolean _arg171 = data.readBoolean();
                    data.enforceNoDataAvail();
                    forceHideNavBar(_arg0144, _arg171);
                    reply.writeNoException();
                    return true;
                case 171:
                    IVivoFloatWindowListener _arg0145 = IVivoFloatWindowListener.Stub.asInterface(data.readStrongBinder());
                    int _arg172 = data.readInt();
                    int _arg221 = data.readInt();
                    data.enforceNoDataAvail();
                    registerVivoFloatWindowListener(_arg0145, _arg172, _arg221);
                    reply.writeNoException();
                    return true;
                case 172:
                    IVivoFloatWindowListener _arg0146 = IVivoFloatWindowListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoFloatWindowListener(_arg0146);
                    reply.writeNoException();
                    return true;
                case 173:
                    int _arg0147 = data.readInt();
                    int _arg173 = data.readInt();
                    data.enforceNoDataAvail();
                    String[] _result67 = getVivoCurrentFloatWindowPackageNames(_arg0147, _arg173);
                    reply.writeNoException();
                    reply.writeStringArray(_result67);
                    return true;
                case 174:
                    String[] _result68 = getVivoCurrentFloatWindowNames();
                    reply.writeNoException();
                    reply.writeStringArray(_result68);
                    return true;
                case 175:
                    IBinder _arg0148 = data.readStrongBinder();
                    int _arg174 = data.readInt();
                    data.enforceNoDataAvail();
                    setLauncherOverrideOrientation(_arg0148, _arg174);
                    return true;
                case 176:
                    boolean _result69 = hasRecentAnimation();
                    reply.writeNoException();
                    reply.writeBoolean(_result69);
                    return true;
                case 177:
                    IVivoFreeformSettingsStateCallback _arg0149 = IVivoFreeformSettingsStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoFreeformSettingsStateCallback(_arg0149);
                    reply.writeNoException();
                    return true;
                case 178:
                    IVivoFreeformSettingsStateCallback _arg0150 = IVivoFreeformSettingsStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unRegisterVivoFreeformSettingsStateCallback(_arg0150);
                    reply.writeNoException();
                    return true;
                case 179:
                    List<Bundle> _result70 = getVivoFreeformTasks();
                    reply.writeNoException();
                    reply.writeTypedList(_result70, 1);
                    return true;
                case 180:
                    boolean _arg0151 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPendingLandscapeFreeformMode(_arg0151);
                    reply.writeNoException();
                    return true;
                case 181:
                    Rect _result71 = hasOtherMiniFreeformInDefaultBounds();
                    reply.writeNoException();
                    reply.writeTypedObject(_result71, 1);
                    return true;
                case 182:
                    Point _arg0152 = (Point) data.readTypedObject(Point.CREATOR);
                    data.enforceNoDataAvail();
                    updateMinimizeFreeFormIconPos(_arg0152);
                    reply.writeNoException();
                    return true;
                case 183:
                    int _arg0153 = data.readInt();
                    data.enforceNoDataAvail();
                    checkStartRecentActivity(_arg0153);
                    reply.writeNoException();
                    return true;
                case 184:
                    List<Bundle> _arg0154 = data.createTypedArrayList(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setVivoFreeformBoundsMap(_arg0154);
                    reply.writeNoException();
                    return true;
                case 185:
                    boolean _arg0155 = data.readBoolean();
                    boolean _arg175 = data.readBoolean();
                    int _arg222 = data.readInt();
                    int _arg311 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result72 = getFreeformDefaultBounds(_arg0155, _arg175, _arg222, _arg311);
                    reply.writeNoException();
                    reply.writeTypedObject(_result72, 1);
                    return true;
                case 186:
                    boolean _arg0156 = data.readBoolean();
                    boolean _arg176 = data.readBoolean();
                    int _arg223 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result73 = getFreeformDefaultBoundsForGame(_arg0156, _arg176, _arg223);
                    reply.writeNoException();
                    reply.writeTypedObject(_result73, 1);
                    return true;
                case 187:
                    boolean _arg0157 = data.readBoolean();
                    boolean _arg177 = data.readBoolean();
                    Rect _arg224 = (Rect) data.readTypedObject(Rect.CREATOR);
                    int _arg312 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result74 = getMiniFreeformDefaultBounds(_arg0157, _arg177, _arg224, _arg312);
                    reply.writeNoException();
                    reply.writeTypedObject(_result74, 1);
                    return true;
                case 188:
                    boolean _arg0158 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Rect _result75 = getFreeformDefaultBoundsWhenSlipInside(_arg0158);
                    reply.writeNoException();
                    reply.writeTypedObject(_result75, 1);
                    return true;
                case 189:
                    boolean _arg0159 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Rect _result76 = getFreeformBoundsForNotificationPull(_arg0159);
                    reply.writeNoException();
                    reply.writeTypedObject(_result76, 1);
                    return true;
                case 190:
                    List<Bundle> _result77 = getFreeformDefaultBoundsWhenOrientationChange();
                    reply.writeNoException();
                    reply.writeTypedList(_result77, 1);
                    return true;
                case 191:
                    int _arg0160 = data.readInt();
                    boolean _arg178 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Rect _result78 = getFreeformBoundsWhenUnMinimized(_arg0160, _arg178);
                    reply.writeNoException();
                    reply.writeTypedObject(_result78, 1);
                    return true;
                case 192:
                    String _arg0161 = data.readString();
                    int _arg179 = data.readInt();
                    boolean _arg225 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Rect _result79 = getPersistencePackageBounds(_arg0161, _arg179, _arg225);
                    reply.writeNoException();
                    reply.writeTypedObject(_result79, 1);
                    return true;
                case 193:
                    boolean _arg0162 = data.readBoolean();
                    boolean _arg180 = data.readBoolean();
                    Rect _arg226 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    Rect _result80 = getFreeformLandscapeModeChangeBounds(_arg0162, _arg180, _arg226);
                    reply.writeNoException();
                    reply.writeTypedObject(_result80, 1);
                    return true;
                case 194:
                    Rect _arg0163 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    setPendingFreeformBounds(_arg0163);
                    reply.writeNoException();
                    return true;
                case 195:
                    int _arg0164 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result81 = isLandOrientationFreeform(_arg0164);
                    reply.writeNoException();
                    reply.writeBoolean(_result81);
                    return true;
                case 196:
                    boolean _arg0165 = data.readBoolean();
                    boolean _arg181 = data.readBoolean();
                    int _arg227 = data.readInt();
                    int _arg313 = data.readInt();
                    IRecentsAnimationRunner _arg43 = IRecentsAnimationRunner.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    updateInterceptKeyAndAnimationState(_arg0165, _arg181, _arg227, _arg313, _arg43);
                    reply.writeNoException();
                    return true;
                case 197:
                    IVivoScreenshotManager _result82 = getForegroundAppScreeshotManager();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result82);
                    return true;
                case 198:
                    IBinder _arg0166 = data.readStrongBinder();
                    boolean _arg182 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateWallpaperClientVisibility(_arg0166, _arg182);
                    return true;
                case 199:
                    boolean _arg0167 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setWallpaperEnterAnimatorEnable(_arg0167);
                    return true;
                case 200:
                    IBinder _arg0168 = data.readStrongBinder();
                    boolean _arg183 = data.readBoolean();
                    int _arg228 = data.readInt();
                    data.enforceNoDataAvail();
                    updateWallpaperClientVisibilityForDisplay(_arg0168, _arg183, _arg228);
                    return true;
                case 201:
                    IWindow _arg0169 = IWindow.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    String _result83 = getNavigationBarPolicy(_arg0169);
                    reply.writeNoException();
                    reply.writeString(_result83);
                    return true;
                case 202:
                    IWindow _arg0170 = IWindow.Stub.asInterface(data.readStrongBinder());
                    int _arg184 = data.readInt();
                    int _arg229 = data.readInt();
                    data.enforceNoDataAvail();
                    applyNavColorForWindow(_arg0170, _arg184, _arg229);
                    reply.writeNoException();
                    return true;
                case 203:
                    IWindow _arg0171 = IWindow.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result84 = isAspectRestricted(_arg0171);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 204:
                    boolean _result85 = hasBottomGestureBarSource();
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 205:
                    IWindow _arg0172 = IWindow.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result86 = isLayoutBottom(_arg0172);
                    reply.writeNoException();
                    reply.writeBoolean(_result86);
                    return true;
                case 206:
                    boolean _result87 = hasTaskBarAndVisible();
                    reply.writeNoException();
                    reply.writeBoolean(_result87);
                    return true;
                case 207:
                    String _arg0173 = data.readString();
                    data.enforceNoDataAvail();
                    String _result88 = fetchSystemSetting(_arg0173);
                    reply.writeNoException();
                    reply.writeString(_result88);
                    return true;
                case 208:
                    String _arg0174 = data.readString();
                    String _arg185 = data.readString();
                    String _arg230 = data.readString();
                    Bundle _arg314 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result89 = invokeSync(_arg0174, _arg185, _arg230, _arg314);
                    reply.writeNoException();
                    reply.writeTypedObject(_result89, 1);
                    return true;
                case 209:
                    Intent _arg0175 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result90 = startDoubleWpsSplitScrean(_arg0175);
                    reply.writeNoException();
                    reply.writeBoolean(_result90);
                    return true;
                case 210:
                    Rect _result91 = getWpsSplitScreanHotArea();
                    reply.writeNoException();
                    reply.writeTypedObject(_result91, 1);
                    return true;
                case 211:
                    IBinder _arg0176 = data.readStrongBinder();
                    Bundle _arg186 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IBinder _arg231 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result92 = startDockDragging(_arg0176, _arg186, _arg231);
                    reply.writeNoException();
                    reply.writeBoolean(_result92);
                    return true;
                case 212:
                    int _arg0177 = data.readInt();
                    float _arg187 = data.readFloat();
                    int _arg232 = data.readInt();
                    float _arg315 = data.readFloat();
                    boolean _arg44 = data.readBoolean();
                    data.enforceNoDataAvail();
                    performTaskFeedbackAnimForMultiWindow(_arg0177, _arg187, _arg232, _arg315, _arg44);
                    reply.writeNoException();
                    return true;
                case 213:
                    int _arg0178 = data.readInt();
                    String _arg188 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result93 = isPackageEnableMultiLands(_arg0178, _arg188);
                    reply.writeNoException();
                    reply.writeBoolean(_result93);
                    return true;
                case 214:
                    int _arg0179 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result94 = isVideoFullScreenForMultiLands(_arg0179);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 215:
                    String _arg0180 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result95 = hasMultiLandsConfig(_arg0180);
                    reply.writeNoException();
                    reply.writeBoolean(_result95);
                    return true;
                case 216:
                    String _arg0181 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result96 = getMultiLandsPackageInfoForEmbedding(_arg0181);
                    reply.writeNoException();
                    reply.writeTypedObject(_result96, 1);
                    return true;
                case 217:
                    int _arg0182 = data.readInt();
                    String _arg189 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result97 = isPkgEnableMultiLandsForEmbedding(_arg0182, _arg189);
                    reply.writeNoException();
                    reply.writeBoolean(_result97);
                    return true;
                case 218:
                    String _arg0183 = data.readString();
                    String _arg190 = data.readString();
                    Bundle _arg233 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    replaceAttachPage(_arg0183, _arg190, _arg233);
                    reply.writeNoException();
                    return true;
                case 219:
                    int _arg0184 = data.readInt();
                    data.enforceNoDataAvail();
                    IBinder _result98 = getCustomEmbeddingFocusedTFToken(_arg0184);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result98);
                    return true;
                case 220:
                    int[] _result99 = getMultiLandsSystemConfig();
                    reply.writeNoException();
                    reply.writeIntArray(_result99);
                    return true;
                case 221:
                    String _arg0185 = data.readString();
                    String _arg191 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result100 = isInVivoMultiLandsConfig(_arg0185, _arg191);
                    reply.writeNoException();
                    reply.writeBoolean(_result100);
                    return true;
                case 222:
                    Bundle _arg0186 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    updateVivoMultiLandsOnlineConfig(_arg0186);
                    reply.writeNoException();
                    return true;
                case 223:
                    saveMultiLandsDialogFirstKey();
                    reply.writeNoException();
                    return true;
                case 224:
                    IBinder _arg0187 = data.readStrongBinder();
                    IBinder _arg192 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    Bitmap[] _result101 = getEmbeddingBitmaps(_arg0187, _arg192);
                    reply.writeNoException();
                    reply.writeTypedArray(_result101, 1);
                    return true;
                case 225:
                    IBinder _arg0188 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    Bundle _result102 = getTaskInfoForDivider(_arg0188);
                    reply.writeNoException();
                    reply.writeTypedObject(_result102, 1);
                    return true;
                case 226:
                    String _arg0189 = data.readString();
                    int _arg193 = data.readInt();
                    data.enforceNoDataAvail();
                    recordTipCount(_arg0189, _arg193);
                    reply.writeNoException();
                    return true;
                case 227:
                    List<String> _arg0190 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    int[] _result103 = getTipCount(_arg0190);
                    reply.writeNoException();
                    reply.writeIntArray(_result103);
                    return true;
                case 228:
                    int _arg0191 = data.readInt();
                    IBinder _arg194 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    registerVivoMlDividerTaskStateListener(_arg0191, _arg194);
                    reply.writeNoException();
                    return true;
                case 229:
                    int _arg0192 = data.readInt();
                    data.enforceNoDataAvail();
                    unRegisterVivoMlDividerTaskStateListener(_arg0192);
                    reply.writeNoException();
                    return true;
                case 230:
                    String _result104 = getCurrentFocusName();
                    reply.writeNoException();
                    reply.writeString(_result104);
                    return true;
                case 231:
                    IVivoHoverInputFilter _arg0193 = IVivoHoverInputFilter.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setVivoHoverInputFilter(_arg0193);
                    reply.writeNoException();
                    return true;
                case 232:
                    Bundle _arg0194 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    updateSplitHoverConfig(_arg0194);
                    reply.writeNoException();
                    return true;
                case 233:
                    boolean _arg0195 = data.readBoolean();
                    data.enforceNoDataAvail();
                    exitVivoSplitHover(_arg0195);
                    reply.writeNoException();
                    return true;
                case 234:
                    enterVivoSplitHoverIfNeed();
                    reply.writeNoException();
                    return true;
                case 235:
                    boolean _arg0196 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyHoverAnimFinished(_arg0196);
                    reply.writeNoException();
                    return true;
                case 236:
                    String _arg0197 = data.readString();
                    String _arg195 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result105 = isActivityVivoHoverEnabled(_arg0197, _arg195);
                    reply.writeNoException();
                    reply.writeBoolean(_result105);
                    return true;
                case 237:
                    String _arg0198 = data.readString();
                    String _arg196 = data.readString();
                    data.enforceNoDataAvail();
                    trackForRequestDeviceFoldingFeature(_arg0198, _arg196);
                    reply.writeNoException();
                    return true;
                case 238:
                    String _arg0199 = data.readString();
                    int _arg197 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result106 = canAppStartInVivoSplitHover(_arg0199, _arg197);
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 239:
                    String _arg0200 = data.readString();
                    int _arg198 = data.readInt();
                    int _arg234 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result107 = canAppDirectEnterSplitHover(_arg0200, _arg198, _arg234);
                    reply.writeNoException();
                    reply.writeBoolean(_result107);
                    return true;
                case 240:
                    boolean _result108 = isInVivoSplitHoverMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result108);
                    return true;
                case 241:
                    IBinder _arg0201 = data.readStrongBinder();
                    WindowAnimBoostManager.WindowAnimBoostInfo _arg199 = (WindowAnimBoostManager.WindowAnimBoostInfo) data.readTypedObject(WindowAnimBoostManager.WindowAnimBoostInfo.CREATOR);
                    data.enforceNoDataAvail();
                    informActivityCreated(_arg0201, _arg199);
                    reply.writeNoException();
                    return true;
                case 242:
                    List<String> _result109 = getSurfaceViewPkg();
                    reply.writeNoException();
                    reply.writeStringList(_result109);
                    return true;
                case 243:
                    boolean _result110 = isKeyguardShowingAndNotOccluded();
                    reply.writeNoException();
                    reply.writeBoolean(_result110);
                    return true;
                case 244:
                    boolean _result111 = isNavigationBarShowing();
                    reply.writeNoException();
                    reply.writeBoolean(_result111);
                    return true;
                case 245:
                    boolean _result112 = canNavigationBarMove();
                    reply.writeNoException();
                    reply.writeBoolean(_result112);
                    return true;
                case 246:
                    boolean _result113 = threeFingerScreenshotSwitch();
                    reply.writeNoException();
                    reply.writeBoolean(_result113);
                    return true;
                case 247:
                    List _result114 = getResolutions();
                    reply.writeNoException();
                    reply.writeList(_result114);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IWindowManager {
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

            @Override // android.view.IWindowManager
            public boolean startViewServer(int port) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(port);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean stopViewServer() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isViewServerRunning() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public IWindowSession openSession(IWindowSessionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    IWindowSession _result = IWindowSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void getInitialDisplaySize(int displayId, Point size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        size.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void getBaseDisplaySize(int displayId, Point size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        size.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setForcedDisplaySize(int displayId, int width, int height) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void clearForcedDisplaySize(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getInitialDisplayDensity(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getBaseDisplayDensity(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getDisplayIdByUniqueId(String uniqueId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(uniqueId);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(density);
                    _data.writeInt(userId);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void clearForcedDisplayDensityForUser(int displayId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(userId);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setForcedDisplayScalingMode(int displayId, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(mode);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String getResolutionConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void getVivoInitialDisplaySize(int displayId, Point size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        size.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setEventDispatching(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isWindowToken(IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void addWindowToken(IBinder token, int type, int displayId, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(type);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void removeWindowToken(IBinder token, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setDisplayChangeWindowController(IDisplayChangeWindowController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public SurfaceControl addShellRoot(int displayId, IWindow client, int shellRootLayer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(client);
                    _data.writeInt(shellRootLayer);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    SurfaceControl _result = (SurfaceControl) _reply.readTypedObject(SurfaceControl.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setShellRootAccessibilityWindow(int displayId, int shellRootLayer, IWindow target) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(shellRootLayer);
                    _data.writeStrongInterface(target);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void overridePendingAppTransitionMultiThumbFuture(IAppTransitionAnimationSpecsFuture specsFuture, IRemoteCallback startedCallback, boolean scaleUp, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(specsFuture);
                    _data.writeStrongInterface(startedCallback);
                    _data.writeBoolean(scaleUp);
                    _data.writeInt(displayId);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void overridePendingAppTransitionRemote(RemoteAnimationAdapter remoteAnimationAdapter, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(remoteAnimationAdapter, 0);
                    _data.writeInt(displayId);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void endProlongedAnimations() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void startFreezingScreen(int exitAnim, int enterAnim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(exitAnim);
                    _data.writeInt(enterAnim);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void stopFreezingScreen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void disableKeyguard(IBinder token, String tag, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(tag);
                    _data.writeInt(userId);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void reenableKeyguard(IBinder token, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(userId);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void exitKeyguardSecurely(IOnKeyguardExitResult callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isKeyguardLocked() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isKeyguardSecure(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void dismissKeyguard(IKeyguardDismissCallback callback, CharSequence message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    if (message != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(message, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void addKeyguardLockedStateListener(IKeyguardLockedStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void removeKeyguardLockedStateListener(IKeyguardLockedStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setSwitchingUser(boolean switching) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(switching);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void closeSystemDialogs(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public float getAnimationScale(int which) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public float[] getAnimationScales() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    float[] _result = _reply.createFloatArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setAnimationScale(int which, float scale) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    _data.writeFloat(scale);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setAnimationScales(float[] scales) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloatArray(scales);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public float getCurrentAnimatorScale() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setInTouchMode(boolean inTouch, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(inTouch);
                    _data.writeInt(displayId);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setInTouchModeOnAllDisplays(boolean inTouch) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(inTouch);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isInTouchMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void showStrictModeViolation(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setStrictModeVisualIndicatorPreference(String enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(enabled);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void refreshScreenCaptureDisabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getDefaultDisplayRotation() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getDisplayUserRotation(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int watchRotation(IRotationWatcher watcher, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    _data.writeInt(displayId);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void removeRotationWatcher(IRotationWatcher watcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int registerProposedRotationListener(IBinder contextToken, IRotationWatcher listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(contextToken);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getPreferredOptionsPanelGravity(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void freezeRotation(int rotation, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(rotation);
                    _data.writeString(caller);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void thawRotation(String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(caller);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isRotationFrozen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void freezeDisplayRotation(int displayId, int rotation, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(rotation);
                    _data.writeString(caller);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void thawDisplayRotation(int displayId, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(caller);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isDisplayRotationFrozen(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setFixedToUserRotation(int displayId, int fixedToUserRotation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(fixedToUserRotation);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(ignoreOrientationRequest);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bitmap screenshotWallpaper() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public SurfaceControl mirrorWallpaperSurface(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    SurfaceControl _result = (SurfaceControl) _reply.readTypedObject(SurfaceControl.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean registerWallpaperVisibilityListener(IWallpaperVisibilityListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterWallpaperVisibilityListener(IWallpaperVisibilityListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterSystemGestureExclusionListener(ISystemGestureExclusionListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean requestAssistScreenshot(IAssistDataReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void hideTransientBars(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(71, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setRecentsVisibility(boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(72, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateStaticPrivacyIndicatorBounds(int displayId, Rect[] staticBounds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedArray(staticBounds, 0);
                    this.mRemote.transact(73, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean hasNavigationBar(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void lockNow(Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isSafeModeEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean clearWindowContentFrameStats(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public WindowContentFrameStats getWindowContentFrameStats(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    WindowContentFrameStats _result = (WindowContentFrameStats) _reply.readTypedObject(WindowContentFrameStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getDockedStackSide() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerPinnedTaskListener(int displayId, IPinnedTaskListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void requestAppKeyboardShortcuts(IResultReceiver receiver, int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void requestImeKeyboardShortcuts(IResultReceiver receiver, int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void getStableInsets(int displayId, Rect outInsets) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outInsets.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerShortcutKey(long shortcutCode, IShortcutService keySubscriber) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(shortcutCode);
                    _data.writeStrongInterface(keySubscriber);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void createInputConsumer(IBinder token, String name, int displayId, InputChannel inputChannel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(name);
                    _data.writeInt(displayId);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        inputChannel.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean destroyInputConsumer(IBinder token, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setTaskLockInputConsumerEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Region getCurrentImeTouchRegion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    Region _result = (Region) _reply.readTypedObject(Region.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerDisplayFoldListener(IDisplayFoldListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterDisplayFoldListener(IDisplayFoldListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int[] registerDisplayWindowListener(IDisplayWindowListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterDisplayWindowListener(IDisplayWindowListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void startWindowTrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void stopWindowTrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void saveWindowTraceToFile() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isWindowTraceEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void startTransitionTrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void stopTransitionTrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isTransitionTraceEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getWindowingMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setWindowingMode(int displayId, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(mode);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getRemoveContentMode(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setRemoveContentMode(int displayId, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(mode);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean shouldShowWithInsecureKeyguard(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setShouldShowWithInsecureKeyguard(int displayId, boolean shouldShow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(shouldShow);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean shouldShowSystemDecors(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setShouldShowSystemDecors(int displayId, boolean shouldShow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(shouldShow);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getDisplayImePolicy(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setDisplayImePolicy(int displayId, int imePolicy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(imePolicy);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void syncInputTransactions(boolean waitForAnimations) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(waitForAnimations);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isLayerTracing() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setLayerTracing(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean mirrorDisplay(int displayId, SurfaceControl outSurfaceControl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        outSurfaceControl.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setDisplayWindowInsetsController(int displayId, IDisplayWindowInsetsController displayWindowInsetsController) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(displayWindowInsetsController);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateDisplayWindowRequestedVisibleTypes(int displayId, int requestedVisibleTypes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(requestedVisibleTypes);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean getWindowInsets(int displayId, IBinder token, InsetsState outInsetsState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        outInsetsState.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List<DisplayInfo> getPossibleDisplayInfo(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    List<DisplayInfo> _result = _reply.createTypedArrayList(DisplayInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void showGlobalActions() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setLayerTracingFlags(int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setActiveTransactionTracing(boolean active) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(active);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void requestScrollCapture(int displayId, IBinder behindClient, int taskId, IScrollCaptureResponseListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStrongBinder(behindClient);
                    _data.writeInt(taskId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void holdLock(IBinder token, int durationMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(durationMs);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String[] getSupportedDisplayHashAlgorithms() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public VerifiedDisplayHash verifyDisplayHash(DisplayHash displayHash) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(displayHash, 0);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    VerifiedDisplayHash _result = (VerifiedDisplayHash) _reply.readTypedObject(VerifiedDisplayHash.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setDisplayHashThrottlingEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public WindowContextInfo attachWindowContextToDisplayArea(IApplicationThread appThread, IBinder clientToken, int type, int displayId, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(appThread);
                    _data.writeStrongBinder(clientToken);
                    _data.writeInt(type);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    WindowContextInfo _result = (WindowContextInfo) _reply.readTypedObject(WindowContextInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public WindowContextInfo attachWindowContextToWindowToken(IApplicationThread appThread, IBinder clientToken, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(appThread);
                    _data.writeStrongBinder(clientToken);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                    WindowContextInfo _result = (WindowContextInfo) _reply.readTypedObject(WindowContextInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public WindowContextInfo attachWindowContextToDisplayContent(IApplicationThread appThread, IBinder clientToken, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(appThread);
                    _data.writeStrongBinder(clientToken);
                    _data.writeInt(displayId);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    WindowContextInfo _result = (WindowContextInfo) _reply.readTypedObject(WindowContextInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void detachWindowContext(IBinder clientToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(clientToken);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean registerCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterCrossWindowBlurEnabledListener(ICrossWindowBlurEnabledListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isTaskSnapshotSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getImeDisplayId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setTaskSnapshotEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerTaskFpsCallback(int taskId, ITaskFpsCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterTaskFpsCallback(ITaskFpsCallback listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bitmap snapshotTaskForRecents(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(behindSystemBars);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int getLetterboxBackgroundColorInArgb() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isLetterboxBackgroundMultiColored() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void captureDisplay(int displayId, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(captureArgs, 0);
                    _data.writeTypedObject(listener, 0);
                    this.mRemote.transact(142, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void captureDisplayExcludeLayers(int displayId, ScreenCapture.CaptureArgs captureArgs, ScreenCapture.ScreenCaptureListener listener, String[] excludeLayerNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(captureArgs, 0);
                    _data.writeTypedObject(listener, 0);
                    _data.writeStringArray(excludeLayerNames);
                    this.mRemote.transact(143, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isGlobalKey(int keyCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(keyCode);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean addToSurfaceSyncGroup(IBinder syncGroupToken, boolean parentSyncGroupMerge, ISurfaceSyncGroupCompletedListener completedListener, AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(syncGroupToken);
                    _data.writeBoolean(parentSyncGroupMerge);
                    _data.writeStrongInterface(completedListener);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        addToSurfaceSyncGroupResult.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void markSurfaceSyncGroupReady(IBinder syncGroupToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(syncGroupToken);
                    this.mRemote.transact(146, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List<ComponentName> notifyScreenshotListeners(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    List<ComponentName> _result = _reply.createTypedArrayList(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int useSnapshotState(int module) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(module);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void createSnapshotWindow(int module) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(module);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setSnapshotVisibility(int module, boolean show) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(module);
                    _data.writeBoolean(show);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setUnlockWay(boolean googleUnlock, int module) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(googleUnlock);
                    _data.writeInt(module);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setUnlockFlags(int module, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(module);
                    _data.writeInt(flags);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void hideNightClock(int module, boolean hide) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(module);
                    _data.writeBoolean(hide);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setDialogInKeyguard(boolean inKeyguard) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(inKeyguard);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setFingerprintIconRect(int left, int top, int right, int bottom) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(left);
                    _data.writeInt(top);
                    _data.writeInt(right);
                    _data.writeInt(bottom);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setInputFilter(IInputFilter filter) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(filter);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setInputFilterByPackage(IInputFilter filter, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(filter);
                    _data.writeString(packageName);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public InputChannel monitorInput(String inputChannelName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputChannelName);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    InputChannel _result = (InputChannel) _reply.readTypedObject(InputChannel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public InputChannel monitorInputByDisplay(String inputChannelName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputChannelName);
                    _data.writeInt(displayId);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    InputChannel _result = (InputChannel) _reply.readTypedObject(InputChannel.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean replaceContentOnDisplay(int displayId, SurfaceControl sc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(sc, 0);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterDecorViewGestureListener(IDecorViewGestureListener listener, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(displayId);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerTrustedPresentationListener(IBinder window, ITrustedPresentationListener listener, TrustedPresentationThresholds thresholds, int id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(window);
                    _data.writeStrongInterface(listener);
                    _data.writeTypedObject(thresholds, 0);
                    _data.writeInt(id);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterTrustedPresentationListener(ITrustedPresentationListener listener, int id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(id);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean registerScreenRecordingCallback(IScreenRecordingCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterScreenRecordingCallback(IScreenRecordingCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setGlobalDragListener(IGlobalDragListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean transferTouchGesture(InputTransferToken transferFromToken, InputTransferToken transferToToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(transferFromToken, 0);
                    _data.writeTypedObject(transferToToken, 0);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void overridePendingAppTransitionThumbFromLauncher(HardwareBuffer srcThumb, int startX, int startY, boolean scaleUp, boolean animateExit, IRemoteCallback animateCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(srcThumb, 0);
                    _data.writeInt(startX);
                    _data.writeInt(startY);
                    _data.writeBoolean(scaleUp);
                    _data.writeBoolean(animateExit);
                    _data.writeStrongInterface(animateCallback);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void forceHideNavBar(IBinder token, boolean hide) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(hide);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerVivoFloatWindowListener(IVivoFloatWindowListener listener, int minWidth, int minHeight) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(minWidth);
                    _data.writeInt(minHeight);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unregisterVivoFloatWindowListener(IVivoFloatWindowListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String[] getVivoCurrentFloatWindowPackageNames(int minWidth, int minHeight) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(minWidth);
                    _data.writeInt(minHeight);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String[] getVivoCurrentFloatWindowNames() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setLauncherOverrideOrientation(IBinder token, int orientation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(orientation);
                    this.mRemote.transact(175, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean hasRecentAnimation() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback settingsStateCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(settingsStateCallback);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unRegisterVivoFreeformSettingsStateCallback(IVivoFreeformSettingsStateCallback settingsStateCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(settingsStateCallback);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List<Bundle> getVivoFreeformTasks() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                    List<Bundle> _result = _reply.createTypedArrayList(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setPendingLandscapeFreeformMode(boolean landscapeFreeformMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(landscapeFreeformMode);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect hasOtherMiniFreeformInDefaultBounds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(181, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateMinimizeFreeFormIconPos(Point position) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(position, 0);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void checkStartRecentActivity(int miniFreeformTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(miniFreeformTaskId);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setVivoFreeformBoundsMap(List<Bundle> bundleList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(bundleList, 0);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformDefaultBounds(boolean isLandscapeFreeformMode, boolean isMiniFreeform, int skipTaskId, int specialModeType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isLandscapeFreeformMode);
                    _data.writeBoolean(isMiniFreeform);
                    _data.writeInt(skipTaskId);
                    _data.writeInt(specialModeType);
                    this.mRemote.transact(185, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformDefaultBoundsForGame(boolean isLandscapeFreeformMode, boolean isMiniFreeform, int skipTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isLandscapeFreeformMode);
                    _data.writeBoolean(isMiniFreeform);
                    _data.writeInt(skipTaskId);
                    this.mRemote.transact(186, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getMiniFreeformDefaultBounds(boolean isLandscape, boolean isLandscapeFreeformMode, Rect screenSize, int specialModeType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isLandscape);
                    _data.writeBoolean(isLandscapeFreeformMode);
                    _data.writeTypedObject(screenSize, 0);
                    _data.writeInt(specialModeType);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformDefaultBoundsWhenSlipInside(boolean isLandscapeFreeformMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isLandscapeFreeformMode);
                    this.mRemote.transact(188, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformBoundsForNotificationPull(boolean isLandscapeFreeformMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isLandscapeFreeformMode);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List<Bundle> getFreeformDefaultBoundsWhenOrientationChange() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(190, _data, _reply, 0);
                    _reply.readException();
                    List<Bundle> _result = _reply.createTypedArrayList(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformBoundsWhenUnMinimized(int taskId, boolean isForceToRegular) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(isForceToRegular);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getPersistencePackageBounds(String pkgName, int userId, boolean isLandscapeMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(userId);
                    _data.writeBoolean(isLandscapeMode);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getFreeformLandscapeModeChangeBounds(boolean isPortraitToLandscape, boolean isMiniFreeform, Rect originBounds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isPortraitToLandscape);
                    _data.writeBoolean(isMiniFreeform);
                    _data.writeTypedObject(originBounds, 0);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setPendingFreeformBounds(Rect bounds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bounds, 0);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isLandOrientationFreeform(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateInterceptKeyAndAnimationState(boolean homeEnabled, boolean backEnabled, int recentAnimationState, int focusTaskId, IRecentsAnimationRunner runner) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(homeEnabled);
                    _data.writeBoolean(backEnabled);
                    _data.writeInt(recentAnimationState);
                    _data.writeInt(focusTaskId);
                    _data.writeStrongInterface(runner);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public IVivoScreenshotManager getForegroundAppScreeshotManager() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                    IVivoScreenshotManager _result = IVivoScreenshotManager.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateWallpaperClientVisibility(IBinder token, boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(198, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setWallpaperEnterAnimatorEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(199, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateWallpaperClientVisibilityForDisplay(IBinder token, boolean visible, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(visible);
                    _data.writeInt(displayId);
                    this.mRemote.transact(200, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String getNavigationBarPolicy(IWindow window) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void applyNavColorForWindow(IWindow window, int color, int chinbarType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    _data.writeInt(color);
                    _data.writeInt(chinbarType);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isAspectRestricted(IWindow window) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean hasBottomGestureBarSource() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isLayoutBottom(IWindow window) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    this.mRemote.transact(205, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean hasTaskBarAndVisible() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(206, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String fetchSystemSetting(String keyword) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyword);
                    this.mRemote.transact(207, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bundle invokeSync(String packageName, String method, String params, Bundle objects) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(method);
                    _data.writeString(params);
                    _data.writeTypedObject(objects, 0);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean startDoubleWpsSplitScrean(Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Rect getWpsSplitScreanHotArea() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean startDockDragging(IBinder windowToken, Bundle bundle, IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(windowToken);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void performTaskFeedbackAnimForMultiWindow(int taskid, float scale, int duration, float corner, boolean needborder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskid);
                    _data.writeFloat(scale);
                    _data.writeInt(duration);
                    _data.writeFloat(corner);
                    _data.writeBoolean(needborder);
                    this.mRemote.transact(212, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isPackageEnableMultiLands(int displayId, String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(pkg);
                    this.mRemote.transact(213, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isVideoFullScreenForMultiLands(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(214, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean hasMultiLandsConfig(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(215, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bundle getMultiLandsPackageInfoForEmbedding(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(216, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isPkgEnableMultiLandsForEmbedding(int displayId, String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(pkg);
                    this.mRemote.transact(217, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void replaceAttachPage(String pkgName, String attachPage, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(attachPage);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(218, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public IBinder getCustomEmbeddingFocusedTFToken(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(219, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int[] getMultiLandsSystemConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(220, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isInVivoMultiLandsConfig(String key, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(packageName);
                    this.mRemote.transact(221, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateVivoMultiLandsOnlineConfig(Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(222, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void saveMultiLandsDialogFirstKey() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(223, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bitmap[] getEmbeddingBitmaps(IBinder leftAr, IBinder rightAr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(leftAr);
                    _data.writeStrongBinder(rightAr);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                    Bitmap[] _result = (Bitmap[]) _reply.createTypedArray(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public Bundle getTaskInfoForDivider(IBinder leftAr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(leftAr);
                    this.mRemote.transact(225, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void recordTipCount(String key, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeInt(count);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public int[] getTipCount(List<String> keyList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(keyList);
                    this.mRemote.transact(227, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void registerVivoMlDividerTaskStateListener(int taskId, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void unRegisterVivoMlDividerTaskStateListener(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(229, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public String getCurrentFocusName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(230, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void setVivoHoverInputFilter(IVivoHoverInputFilter listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(231, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void updateSplitHoverConfig(Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(232, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void exitVivoSplitHover(boolean activeExit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(activeExit);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void enterVivoSplitHoverIfNeed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(234, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void notifyHoverAnimFinished(boolean isEnter) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(isEnter);
                    this.mRemote.transact(235, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isActivityVivoHoverEnabled(String packageName, String shortComponentName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(shortComponentName);
                    this.mRemote.transact(236, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void trackForRequestDeviceFoldingFeature(String packageName, String shortComponentName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(shortComponentName);
                    this.mRemote.transact(237, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean canAppStartInVivoSplitHover(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(238, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean canAppDirectEnterSplitHover(String packageName, int taskId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(taskId);
                    _data.writeInt(userId);
                    this.mRemote.transact(239, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isInVivoSplitHoverMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(240, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public void informActivityCreated(IBinder token, WindowAnimBoostManager.WindowAnimBoostInfo animBoostInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(animBoostInfo, 0);
                    this.mRemote.transact(241, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List<String> getSurfaceViewPkg() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isKeyguardShowingAndNotOccluded() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean isNavigationBarShowing() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean canNavigationBarMove() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(245, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public boolean threeFingerScreenshotSwitch() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(246, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.IWindowManager
            public List getResolutions() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(247, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void setForcedDisplaySize_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void clearForcedDisplaySize_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void setForcedDisplayDensityForUser_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void clearForcedDisplayDensityForUser_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void setForcedDisplayScalingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void addShellRoot_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
        }

        protected void setShellRootAccessibilityWindow_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
        }

        protected void exitKeyguardSecurely_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.DISABLE_KEYGUARD, getCallingPid(), getCallingUid());
        }

        protected void setNavBarVirtualKeyHapticFeedbackEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.STATUS_BAR, getCallingPid(), getCallingUid());
        }

        protected void getCurrentImeTouchRegion_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.RESTRICTED_VR_ACCESS, getCallingPid(), getCallingUid());
        }

        protected void setDisplayWindowInsetsController_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
        }

        protected void updateDisplayWindowRequestedVisibleTypes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
        }

        protected void registerScreenRecordingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.DETECT_SCREEN_RECORDING, getCallingPid(), getCallingUid());
        }

        protected void unregisterScreenRecordingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.DETECT_SCREEN_RECORDING, getCallingPid(), getCallingUid());
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 246;
        }
    }
}
