package android.app;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.ApplicationErrorReport;
import android.app.IActivityController;
import android.app.IActivityManager;
import android.app.IApplicationStartInfoCompleteListener;
import android.app.IApplicationThread;
import android.app.IDynamicDebugController;
import android.app.IForegroundServiceObserver;
import android.app.IGameModeController;
import android.app.IInstrumentationWatcher;
import android.app.IProcessObserver;
import android.app.IServiceConnection;
import android.app.IStopUserCallback;
import android.app.ITaskStackListener;
import android.app.IUiAutomationConnection;
import android.app.IUidFrozenStateChangedCallback;
import android.app.IUidObserver;
import android.app.IUserSwitchObserver;
import android.app.IVivoActivityController;
import android.app.IVivoKeyguardOccludeCallback;
import android.app.IVivoProcessObserver;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.IIntentSender;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.LocusId;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageDataObserver;
import android.content.pm.ParceledListSlice;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IProgressListener;
import android.os.IRemoteCallback;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.WorkSource;
import android.text.TextUtils;
import com.android.internal.os.IResultReceiver;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import vivo.accessibilityenhance.IActivityObserverCompat;

/* loaded from: classes.dex */
public interface IActivityManager extends IInterface {
    void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener iApplicationStartInfoCompleteListener, int i) throws RemoteException;

    void addInstrumentationResults(IApplicationThread iApplicationThread, Bundle bundle) throws RemoteException;

    void addOverridePermissionState(int i, int i2, String str, int i3) throws RemoteException;

    void addPackageDependency(String str) throws RemoteException;

    void addStartInfoTimestamp(int i, long j, int i2) throws RemoteException;

    void addUidToObserver(IBinder iBinder, String str, int i) throws RemoteException;

    void adjustVirtualDeviceForPosition(String str, int i) throws RemoteException;

    boolean analyzeActivity(ComponentName componentName, Bundle bundle) throws RemoteException;

    void appNotResponding(String str) throws RemoteException;

    void appNotRespondingViaProvider(IBinder iBinder) throws RemoteException;

    void attachApplication(IApplicationThread iApplicationThread, long j) throws RemoteException;

    void backgroundAllowlistUid(int i) throws RemoteException;

    void backupAgentCreated(String str, IBinder iBinder, int i) throws RemoteException;

    boolean bindBackupAgent(String str, int i, int i2, int i3) throws RemoteException;

    int bindService(IApplicationThread iApplicationThread, IBinder iBinder, Intent intent, String str, IServiceConnection iServiceConnection, long j, String str2, int i) throws RemoteException;

    int bindServiceInstance(IApplicationThread iApplicationThread, IBinder iBinder, Intent intent, String str, IServiceConnection iServiceConnection, long j, String str2, String str3, int i) throws RemoteException;

    void boostForImportantThread(int i, boolean z, int i2, boolean z2, boolean z3, int i3, int i4) throws RemoteException;

    void bootAnimationComplete() throws RemoteException;

    @Deprecated
    int broadcastIntent(IApplicationThread iApplicationThread, Intent intent, String str, IIntentReceiver iIntentReceiver, int i, String str2, Bundle bundle, String[] strArr, int i2, Bundle bundle2, boolean z, boolean z2, int i3) throws RemoteException;

    int broadcastIntentWithFeature(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IIntentReceiver iIntentReceiver, int i, String str3, Bundle bundle, String[] strArr, String[] strArr2, String[] strArr3, int i2, Bundle bundle2, boolean z, boolean z2, int i3) throws RemoteException;

    void cancelIntentSender(IIntentSender iIntentSender) throws RemoteException;

    void cancelTaskWindowTransition(int i) throws RemoteException;

    void captureActivityForColdStart(String str, String str2) throws RemoteException;

    void captureActivityForColdStartMayReplace(String str, String str2, Bundle bundle) throws RemoteException;

    void captureActivityTabForColdStart(String str, String str2, int i) throws RemoteException;

    void changeMLAppEnableWithBundleForVirtual(Bundle bundle) throws RemoteException;

    void changeMultiLandsAppEnable(String str, boolean z) throws RemoteException;

    void changeMultiLandsAppEnableForVirtual(String str, boolean z, int i) throws RemoteException;

    int checkContentUriPermissionFull(Uri uri, int i, int i2, int i3, int i4) throws RemoteException;

    int checkPermission(String str, int i, int i2) throws RemoteException;

    int checkPermissionForDevice(String str, int i, int i2, int i3) throws RemoteException;

    int checkUriPermission(Uri uri, int i, int i2, int i3, int i4, IBinder iBinder) throws RemoteException;

    int[] checkUriPermissions(List<Uri> list, int i, int i2, int i3, int i4, IBinder iBinder) throws RemoteException;

    void clearAllOverridePermissionStates(int i) throws RemoteException;

    boolean clearApplicationUserData(String str, boolean z, IPackageDataObserver iPackageDataObserver, int i) throws RemoteException;

    void clearOverridePermissionStates(int i, int i2) throws RemoteException;

    void closeSystemDialogs(String str) throws RemoteException;

    void crashApplicationWithType(int i, int i2, String str, int i3, String str2, boolean z, int i4) throws RemoteException;

    void crashApplicationWithTypeWithExtras(int i, int i2, String str, int i3, String str2, boolean z, int i4, Bundle bundle) throws RemoteException;

    boolean disableVivoOccludeKeyguardPackage(IBinder iBinder, String str, IVivoKeyguardOccludeCallback iVivoKeyguardOccludeCallback) throws RemoteException;

    boolean dumpHeap(String str, int i, boolean z, boolean z2, boolean z3, String str2, String str3, ParcelFileDescriptor parcelFileDescriptor, RemoteCallback remoteCallback) throws RemoteException;

    void dumpHeapFinished(String str) throws RemoteException;

    boolean enableAppFreezer(boolean z) throws RemoteException;

    boolean enableFgsNotificationRateLimit(boolean z) throws RemoteException;

    boolean enableVivoOccludeKeyguardPackage(IBinder iBinder, String str, IVivoKeyguardOccludeCallback iVivoKeyguardOccludeCallback) throws RemoteException;

    void enterSafeMode() throws RemoteException;

    boolean finishActivity(IBinder iBinder, int i, Intent intent, int i2) throws RemoteException;

    void finishAttachApplication(long j, long j2) throws RemoteException;

    void finishHeavyWeightApp() throws RemoteException;

    void finishInstrumentation(IApplicationThread iApplicationThread, int i, Bundle bundle) throws RemoteException;

    void finishReceiver(IBinder iBinder, int i, String str, Bundle bundle, boolean z, int i2) throws RemoteException;

    void forceDelayBroadcastDelivery(String str, long j) throws RemoteException;

    void forceStopPackage(String str, int i) throws RemoteException;

    void forceStopPackageEvenWhenStopping(String str, int i) throws RemoteException;

    void forceStopPackageWithMode(String str, int i, int i2) throws RemoteException;

    void forceStopPackageWithoutCancelNotification(String str, int i) throws RemoteException;

    void frozenBinderTransactionDetected(int i, int i2, int i3, int i4) throws RemoteException;

    List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException;

    int getBackgroundRestrictionExemptionReason(int i) throws RemoteException;

    int getBindingUidProcessState(int i, String str) throws RemoteException;

    List<String> getBugreportWhitelistedPackages() throws RemoteException;

    Configuration getConfiguration() throws RemoteException;

    ContentProviderHolder getContentProvider(IApplicationThread iApplicationThread, String str, String str2, int i, boolean z) throws RemoteException;

    ContentProviderHolder getContentProviderExternal(String str, int i, IBinder iBinder, String str2) throws RemoteException;

    UserInfo getCurrentUser() throws RemoteException;

    int getCurrentUserId() throws RemoteException;

    List<String> getDelegatedShellPermissions() throws RemoteException;

    int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException;

    List<String> getDoubleInstanceConfig(int i) throws RemoteException;

    IDynamicDebugController getDynamicDebugController() throws RemoteException;

    ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException;

    int getForegroundServiceType(ComponentName componentName, IBinder iBinder) throws RemoteException;

    ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String str, int i, int i2, int i3) throws RemoteException;

    ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String str, int i, int i2) throws RemoteException;

    ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender iIntentSender) throws RemoteException;

    Intent getIntentForIntentSender(IIntentSender iIntentSender) throws RemoteException;

    @Deprecated
    IIntentSender getIntentSender(int i, String str, IBinder iBinder, String str2, int i2, Intent[] intentArr, String[] strArr, int i3, Bundle bundle, int i4) throws RemoteException;

    IIntentSender getIntentSenderWithFeature(int i, String str, String str2, IBinder iBinder, String str3, int i2, Intent[] intentArr, String[] strArr, int i3, Bundle bundle, int i4) throws RemoteException;

    long getLastSimulateClickTime() throws RemoteException;

    String getLaunchedFromPackage(IBinder iBinder) throws RemoteException;

    int getLaunchedFromUid(IBinder iBinder) throws RemoteException;

    ParcelFileDescriptor getLifeMonitor() throws RemoteException;

    int getLockTaskModeState() throws RemoteException;

    void getMemoryInfo(ActivityManager.MemoryInfo memoryInfo) throws RemoteException;

    int getMemoryTrimLevel() throws RemoteException;

    void getMimeTypeFilterAsync(Uri uri, int i, RemoteCallback remoteCallback) throws RemoteException;

    Map getMultiLandsApps() throws RemoteException;

    Map getMultiLandsAppsForVirtual(int i) throws RemoteException;

    void getMyMemoryState(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) throws RemoteException;

    int getPackageProcessState(String str, String str2) throws RemoteException;

    int getPidByPkgName(String str) throws RemoteException;

    String getPkgNameByPid(int i) throws RemoteException;

    String[] getPkgNamesByPid(int i) throws RemoteException;

    int[] getPreloadDrawableIds(String str) throws RemoteException;

    String getProcNameByPid(int i) throws RemoteException;

    int getProcessLimit() throws RemoteException;

    Debug.MemoryInfo[] getProcessMemoryInfo(int[] iArr) throws RemoteException;

    long[] getProcessPss(int[] iArr) throws RemoteException;

    List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException;

    ParceledListSlice getRecentTasks(int i, int i2, int i3) throws RemoteException;

    List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException;

    List<ApplicationInfo> getRunningExternalApplications() throws RemoteException;

    PendingIntent getRunningServiceControlPanel(ComponentName componentName) throws RemoteException;

    int[] getRunningUserIds() throws RemoteException;

    List<ActivityManager.RunningServiceInfo> getServices(int i, int i2) throws RemoteException;

    String getSwitchingFromUserMessage() throws RemoteException;

    String getSwitchingToUserMessage() throws RemoteException;

    String getTagForIntentSender(IIntentSender iIntentSender, String str) throws RemoteException;

    Rect getTaskBounds(int i) throws RemoteException;

    int getTaskForActivity(IBinder iBinder, boolean z) throws RemoteException;

    List<ActivityManager.RunningTaskInfo> getTasks(int i) throws RemoteException;

    int getUidByPid(int i) throws RemoteException;

    int[] getUidFrozenState(int[] iArr) throws RemoteException;

    long getUidLastIdleElapsedTime(int i, String str) throws RemoteException;

    int getUidProcessCapabilities(int i, String str) throws RemoteException;

    int getUidProcessState(int i, String str) throws RemoteException;

    void grantUriPermission(IApplicationThread iApplicationThread, String str, Uri uri, int i, int i2) throws RemoteException;

    void handleApplicationCrash(IBinder iBinder, ApplicationErrorReport.ParcelableCrashInfo parcelableCrashInfo) throws RemoteException;

    void handleApplicationStrictModeViolation(IBinder iBinder, int i, StrictMode.ViolationInfo violationInfo) throws RemoteException;

    boolean handleApplicationWtf(IBinder iBinder, String str, boolean z, ApplicationErrorReport.ParcelableCrashInfo parcelableCrashInfo, int i) throws RemoteException;

    int handleIncomingUser(int i, int i2, int i3, boolean z, boolean z2, String str, String str2) throws RemoteException;

    void hang(IBinder iBinder, boolean z) throws RemoteException;

    boolean hasServiceTimeLimitExceeded(ComponentName componentName, IBinder iBinder) throws RemoteException;

    void holdLock(IBinder iBinder, int i) throws RemoteException;

    boolean ifPackageHasPic(String str) throws RemoteException;

    int initOverrideConfigsFromVirtualModule(int i, Map<String, Bundle> map, String str) throws RemoteException;

    boolean isAppFreezerEnabled() throws RemoteException;

    boolean isAppFreezerSupported() throws RemoteException;

    boolean isAppInColdStarting(String str) throws RemoteException;

    boolean isBackgroundRestricted(String str) throws RemoteException;

    boolean isFrozenEnable() throws RemoteException;

    boolean isFrozenPackage(String str) throws RemoteException;

    boolean isFrozenPackageByLong(String str, int i) throws RemoteException;

    boolean isFrozenPackageWithUid(String str, int i) throws RemoteException;

    boolean isInLockTaskMode() throws RemoteException;

    boolean isIntentSenderAnActivity(IIntentSender iIntentSender) throws RemoteException;

    boolean isIntentSenderTargetedToPackage(IIntentSender iIntentSender) throws RemoteException;

    boolean isKeepFrozen(IApplicationThread iApplicationThread, String str, int i, int i2, String str2) throws RemoteException;

    void isKeepFrozenInput(String str) throws RemoteException;

    boolean isProcessFrozen(int i) throws RemoteException;

    boolean isTopActivityImmersive() throws RemoteException;

    boolean isTopOfTask(IBinder iBinder) throws RemoteException;

    boolean isUidActive(int i, String str) throws RemoteException;

    boolean isUidAlive(int i) throws RemoteException;

    boolean isUserAMonkey() throws RemoteException;

    boolean isUserRunning(int i, int i2) throws RemoteException;

    boolean isVivoFreeformEnabledApp(String str) throws RemoteException;

    boolean isVrModePackageEnabled(ComponentName componentName) throws RemoteException;

    void killAllBackgroundProcesses() throws RemoteException;

    void killApplication(String str, int i, int i2, String str2, int i3) throws RemoteException;

    void killApplicationProcess(String str, int i) throws RemoteException;

    void killBackgroundProcesses(String str, int i) throws RemoteException;

    void killPackage(String str, boolean z, boolean z2, String str2, int i) throws RemoteException;

    void killPackageDependents(String str, int i) throws RemoteException;

    boolean killPids(int[] iArr, String str, boolean z) throws RemoteException;

    boolean killProcessesBelowForeground(String str) throws RemoteException;

    void killProcessesWhenImperceptible(int[] iArr, String str) throws RemoteException;

    void killUid(int i, int i2, String str) throws RemoteException;

    void killUidForPermissionChange(int i, int i2, String str) throws RemoteException;

    boolean launchBugReportHandlerApp() throws RemoteException;

    void logFgsApiBegin(int i, int i2, int i3) throws RemoteException;

    void logFgsApiEnd(int i, int i2, int i3) throws RemoteException;

    void logFgsApiStateChanged(int i, int i2, int i3, int i4) throws RemoteException;

    void makePackageIdle(String str, int i) throws RemoteException;

    boolean moveActivityTaskToBack(IBinder iBinder, boolean z) throws RemoteException;

    void moveTaskToFront(IApplicationThread iApplicationThread, String str, int i, int i2, Bundle bundle) throws RemoteException;

    void moveTaskToRootTask(int i, int i2, boolean z) throws RemoteException;

    void noteAlarmFinish(IIntentSender iIntentSender, WorkSource workSource, int i, String str) throws RemoteException;

    void noteAlarmStart(IIntentSender iIntentSender, WorkSource workSource, int i, String str) throws RemoteException;

    void noteAppRestrictionEnabled(String str, int i, int i2, boolean z, int i3, String str2, int i4, long j) throws RemoteException;

    void noteWakeupAlarm(IIntentSender iIntentSender, WorkSource workSource, int i, String str, String str2) throws RemoteException;

    void notifyCameraScene(String str, String str2, int i, int i2) throws RemoteException;

    void notifyCleartextNetwork(int i, byte[] bArr) throws RemoteException;

    void notifyGameHangUpStatus(int i, int i2, int i3, boolean z) throws RemoteException;

    void notifyIMFrozenAlarmSupport(boolean z) throws RemoteException;

    void notifyIMFrozenSupport(boolean z) throws RemoteException;

    void notifyLockedProfile(int i) throws RemoteException;

    void notifyMuteCheckSupport(boolean z) throws RemoteException;

    void notifyQuickFrozenPause(boolean z) throws RemoteException;

    void notifyRelaunchForMultiLands() throws RemoteException;

    void notifyRestoreCompleteForMultiLands() throws RemoteException;

    void notifyScrollStatus(int i, int i2) throws RemoteException;

    void notifyUnFreezePerSupport(String str, boolean z) throws RemoteException;

    void notifyWechatScanCrash(String str) throws RemoteException;

    ParcelFileDescriptor openContentUri(String str) throws RemoteException;

    IBinder peekService(Intent intent, String str, String str2) throws RemoteException;

    void performIdleMaintenance() throws RemoteException;

    boolean profileControl(String str, int i, boolean z, ProfilerInfo profilerInfo, int i2) throws RemoteException;

    void publishContentProviders(IApplicationThread iApplicationThread, List<ContentProviderHolder> list) throws RemoteException;

    void publishService(IBinder iBinder, Intent intent, IBinder iBinder2) throws RemoteException;

    ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender iIntentSender, int i) throws RemoteException;

    boolean refContentProvider(IBinder iBinder, int i, int i2) throws RemoteException;

    void registerActivityObserverCompat(IActivityObserverCompat iActivityObserverCompat) throws RemoteException;

    void registerCallbackForFrozen(IRemoteCallback iRemoteCallback, int i) throws RemoteException;

    boolean registerForegroundServiceObserver(IForegroundServiceObserver iForegroundServiceObserver) throws RemoteException;

    boolean registerIntentSenderCancelListenerEx(IIntentSender iIntentSender, IResultReceiver iResultReceiver) throws RemoteException;

    void registerProcessObserver(IProcessObserver iProcessObserver) throws RemoteException;

    Intent registerReceiver(IApplicationThread iApplicationThread, String str, IIntentReceiver iIntentReceiver, IntentFilter intentFilter, String str2, int i, int i2) throws RemoteException;

    Intent registerReceiverWithFeature(IApplicationThread iApplicationThread, String str, String str2, String str3, IIntentReceiver iIntentReceiver, IntentFilter intentFilter, String str4, int i, int i2) throws RemoteException;

    void registerStrictModeCallback(IBinder iBinder) throws RemoteException;

    void registerTaskStackListener(ITaskStackListener iTaskStackListener) throws RemoteException;

    void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback iUidFrozenStateChangedCallback) throws RemoteException;

    void registerUidObserver(IUidObserver iUidObserver, int i, int i2, String str) throws RemoteException;

    IBinder registerUidObserverForUids(IUidObserver iUidObserver, int i, int i2, String str, int[] iArr) throws RemoteException;

    void registerUserSwitchObserver(IUserSwitchObserver iUserSwitchObserver, String str) throws RemoteException;

    void registerVivoProcessObserver(IVivoProcessObserver iVivoProcessObserver, int i) throws RemoteException;

    void registerVivoProcessObserverWithPkg(IVivoProcessObserver iVivoProcessObserver, int i, String[] strArr) throws RemoteException;

    void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener iApplicationStartInfoCompleteListener, int i) throws RemoteException;

    void removeCaptureDataForColdStart(String str) throws RemoteException;

    void removeContentProvider(IBinder iBinder, boolean z) throws RemoteException;

    @Deprecated
    void removeContentProviderExternal(String str, IBinder iBinder) throws RemoteException;

    void removeContentProviderExternalAsUser(String str, IBinder iBinder, int i) throws RemoteException;

    void removeOverridePermissionState(int i, int i2, String str) throws RemoteException;

    void removePreloadDrawableId(int i, String str) throws RemoteException;

    boolean removeRecentForTask(int i) throws RemoteException;

    void removeRecentTasksDontKillApp(String str, int i) throws RemoteException;

    boolean removeTask(int i) throws RemoteException;

    boolean removeTaskIfKillNeeded(int i, boolean z) throws RemoteException;

    void removeUidFromObserver(IBinder iBinder, String str, int i) throws RemoteException;

    void reportBinderStatsData(List<ActivityManager.BinderTransactRecord> list) throws RemoteException;

    boolean reportEventToFrozen(int i, Bundle bundle) throws RemoteException;

    void reportProcessKillSelfIfNeeded(int i, int i2, int i3, int i4) throws RemoteException;

    void reportStartInfoViewTimestamps(long j, long j2) throws RemoteException;

    void requestBugReport(int i) throws RemoteException;

    void requestBugReportWithDescription(String str, String str2, int i) throws RemoteException;

    void requestBugReportWithExtraAttachment(Uri uri) throws RemoteException;

    void requestFrozen(String str, boolean z) throws RemoteException;

    void requestFrozenFlag(String str, boolean z, int i) throws RemoteException;

    void requestFrozenFlagAsUser(String str, boolean z, int i, int i2) throws RemoteException;

    void requestFullBugReport() throws RemoteException;

    void requestInteractiveBugReport() throws RemoteException;

    void requestInteractiveBugReportWithDescription(String str, String str2) throws RemoteException;

    void requestRemoteBugReport(long j) throws RemoteException;

    void requestSystemServerHeapDump() throws RemoteException;

    void requestTelephonyBugReport(String str, String str2) throws RemoteException;

    void requestWifiBugReport(String str, String str2) throws RemoteException;

    void resetAppErrors() throws RemoteException;

    void resizeTask(int i, Rect rect, int i2) throws RemoteException;

    void restart() throws RemoteException;

    int restartUserInBackground(int i, int i2) throws RemoteException;

    void resumeAppSwitches() throws RemoteException;

    void revokeUriPermission(IApplicationThread iApplicationThread, String str, Uri uri, int i, int i2) throws RemoteException;

    void savePreloadDrawableIdIfNeeded(int i, String str) throws RemoteException;

    void scheduleApplicationInfoChanged(List<String> list, int i) throws RemoteException;

    void sendIdleJobTrigger() throws RemoteException;

    int sendIntentSender(IApplicationThread iApplicationThread, IIntentSender iIntentSender, IBinder iBinder, int i, Intent intent, String str, IIntentReceiver iIntentReceiver, String str2, Bundle bundle) throws RemoteException;

    void serviceDoneExecuting(IBinder iBinder, int i, int i2, int i3, Intent intent) throws RemoteException;

    void setAalEnabled(boolean z) throws RemoteException;

    void setAalMode(int i) throws RemoteException;

    void setActivityController(IActivityController iActivityController, boolean z) throws RemoteException;

    void setActivityLocusContext(ComponentName componentName, LocusId locusId, IBinder iBinder) throws RemoteException;

    void setAgentApp(String str, String str2) throws RemoteException;

    void setAlwaysFinish(boolean z) throws RemoteException;

    void setAospFrozenEnable(boolean z) throws RemoteException;

    boolean setBeCalledWhiteList(List<String> list) throws RemoteException;

    boolean setCallerWhiteList(List<String> list) throws RemoteException;

    void setColdStartCurrentTab(String str, String str2, int i) throws RemoteException;

    void setDebugApp(String str, boolean z, boolean z2) throws RemoteException;

    void setDeterministicUidIdle(boolean z) throws RemoteException;

    void setDoubleInstanceConfig(boolean z, Map map) throws RemoteException;

    void setDumpHeapDebugLimit(String str, int i, long j, String str2) throws RemoteException;

    void setFocusedRootTask(int i) throws RemoteException;

    void setFrozenEnable(boolean z) throws RemoteException;

    void setFrozenFeature(String str, String str2) throws RemoteException;

    boolean setFrozenPkgBlacklist(List<String> list, int i, int i2, int i3) throws RemoteException;

    boolean setFrozenPkgWhitelist(List<String> list, int i, int i2, int i3) throws RemoteException;

    void setGameModeController(IGameModeController iGameModeController) throws RemoteException;

    void setHasTopUi(boolean z) throws RemoteException;

    boolean setInterfaceWhiteList(List<String> list) throws RemoteException;

    void setKeepUnfreezeApp(String str, String str2, int i, boolean z) throws RemoteException;

    boolean setPackageList(String str, Bundle bundle) throws RemoteException;

    void setPackageScreenCompatMode(String str, int i) throws RemoteException;

    void setPersistentVrThread(int i) throws RemoteException;

    void setProcessImportant(IBinder iBinder, int i, boolean z, String str) throws RemoteException;

    void setProcessLimit(int i) throws RemoteException;

    boolean setProcessMemoryTrimLevel(String str, int i, int i2) throws RemoteException;

    void setProcessProtectArea(String str, int i, int i2, int i3) throws RemoteException;

    void setProcessProtectStatusByPid(int i, int i2) throws RemoteException;

    void setProcessProtectStatusByProcName(String str, int i) throws RemoteException;

    void setProcessStateSummary(byte[] bArr) throws RemoteException;

    boolean setQuickFrozenEnable(boolean z, long j) throws RemoteException;

    void setRenderThread(int i) throws RemoteException;

    void setRequestedOrientation(IBinder iBinder, int i) throws RemoteException;

    void setRmsDumpState(int i, int i2, String str) throws RemoteException;

    void setSafeModeVisiblity(boolean z) throws RemoteException;

    void setScanValue(int i, int i2) throws RemoteException;

    void setServiceForeground(ComponentName componentName, IBinder iBinder, int i, Notification notification, int i2, int i3) throws RemoteException;

    void setStopUserOnSwitch(int i) throws RemoteException;

    void setTaskResizeable(int i, int i2) throws RemoteException;

    void setThemeOverlayReady(int i) throws RemoteException;

    void setUserIsMonkey(boolean z) throws RemoteException;

    void setVivoActivityController(IVivoActivityController iVivoActivityController, boolean z) throws RemoteException;

    void setVmrEnable(boolean z) throws RemoteException;

    boolean shouldServiceTimeOut(ComponentName componentName, IBinder iBinder) throws RemoteException;

    void showBootMessage(CharSequence charSequence, boolean z) throws RemoteException;

    void showWaitingForDebugger(IApplicationThread iApplicationThread, boolean z) throws RemoteException;

    boolean shutdown(int i) throws RemoteException;

    void signalPersistentProcesses(int i) throws RemoteException;

    @Deprecated
    int startActivity(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle) throws RemoteException;

    @Deprecated
    int startActivityAsUser(IApplicationThread iApplicationThread, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle, int i3) throws RemoteException;

    int startActivityAsUserWithFeature(IApplicationThread iApplicationThread, String str, String str2, Intent intent, String str3, IBinder iBinder, String str4, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle, int i3) throws RemoteException;

    int startActivityFromRecents(int i, Bundle bundle) throws RemoteException;

    int startActivityWithFeature(IApplicationThread iApplicationThread, String str, String str2, Intent intent, String str3, IBinder iBinder, String str4, int i, int i2, ProfilerInfo profilerInfo, Bundle bundle) throws RemoteException;

    boolean startBinderTracking() throws RemoteException;

    void startConfirmDeviceCredentialIntent(Intent intent, Bundle bundle) throws RemoteException;

    void startDelegateShellPermissionIdentity(int i, String[] strArr) throws RemoteException;

    boolean startInstrumentation(ComponentName componentName, String str, int i, Bundle bundle, IInstrumentationWatcher iInstrumentationWatcher, IUiAutomationConnection iUiAutomationConnection, int i2, String str2) throws RemoteException;

    boolean startProfile(int i) throws RemoteException;

    boolean startProfileWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    ComponentName startService(IApplicationThread iApplicationThread, Intent intent, String str, boolean z, String str2, String str3, int i) throws RemoteException;

    void startSystemLockTaskMode(int i) throws RemoteException;

    boolean startUserInBackground(int i) throws RemoteException;

    boolean startUserInBackgroundVisibleOnDisplay(int i, int i2, IProgressListener iProgressListener) throws RemoteException;

    boolean startUserInBackgroundWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    boolean startUserInForegroundWithListener(int i, IProgressListener iProgressListener) throws RemoteException;

    void stopAppForUser(String str, int i) throws RemoteException;

    void stopAppSwitches() throws RemoteException;

    boolean stopBinderTrackingAndDump(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    void stopDelegateShellPermissionIdentity() throws RemoteException;

    boolean stopProfile(int i) throws RemoteException;

    int stopService(IApplicationThread iApplicationThread, Intent intent, String str, int i) throws RemoteException;

    boolean stopServiceToken(ComponentName componentName, IBinder iBinder, int i) throws RemoteException;

    int stopUser(int i, boolean z, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserExceptCertainProfiles(int i, boolean z, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserWithCallback(int i, IStopUserCallback iStopUserCallback) throws RemoteException;

    int stopUserWithDelayedLocking(int i, IStopUserCallback iStopUserCallback) throws RemoteException;

    void suppressResizeConfigChanges(boolean z) throws RemoteException;

    boolean switchUser(int i) throws RemoteException;

    boolean switchUserWithNoDialog(int i) throws RemoteException;

    void unbindBackupAgent(ApplicationInfo applicationInfo) throws RemoteException;

    void unbindFinished(IBinder iBinder, Intent intent, boolean z) throws RemoteException;

    boolean unbindService(IServiceConnection iServiceConnection) throws RemoteException;

    void unbroadcastIntent(IApplicationThread iApplicationThread, Intent intent, int i) throws RemoteException;

    void unhandledBack() throws RemoteException;

    @Deprecated
    boolean unlockUser(int i, byte[] bArr, byte[] bArr2, IProgressListener iProgressListener) throws RemoteException;

    boolean unlockUser2(int i, IProgressListener iProgressListener) throws RemoteException;

    void unregisterActivityObserverCompat(IActivityObserverCompat iActivityObserverCompat) throws RemoteException;

    void unregisterIntentSenderCancelListener(IIntentSender iIntentSender, IResultReceiver iResultReceiver) throws RemoteException;

    void unregisterProcessObserver(IProcessObserver iProcessObserver) throws RemoteException;

    void unregisterReceiver(IIntentReceiver iIntentReceiver) throws RemoteException;

    void unregisterTaskStackListener(ITaskStackListener iTaskStackListener) throws RemoteException;

    void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback iUidFrozenStateChangedCallback) throws RemoteException;

    void unregisterUidObserver(IUidObserver iUidObserver) throws RemoteException;

    void unregisterUserSwitchObserver(IUserSwitchObserver iUserSwitchObserver) throws RemoteException;

    void unregisterVivoProcessObserver(IVivoProcessObserver iVivoProcessObserver) throws RemoteException;

    void unstableProviderDied(IBinder iBinder) throws RemoteException;

    void updateAnimationStatus(String str, int i, int i2, String str2, boolean z) throws RemoteException;

    boolean updateConfiguration(Configuration configuration) throws RemoteException;

    void updateLockTaskPackages(int i, String[] strArr) throws RemoteException;

    boolean updateMccMncConfiguration(String str, String str2) throws RemoteException;

    void updatePersistentConfiguration(Configuration configuration) throws RemoteException;

    void updatePersistentConfigurationWithAttribution(Configuration configuration, String str, String str2) throws RemoteException;

    void updateServiceGroup(IServiceConnection iServiceConnection, int i, int i2) throws RemoteException;

    void updateUiSpecialList(String str) throws RemoteException;

    boolean vPushLongLinkStateChanged(Bundle bundle, int i) throws RemoteException;

    void waitForBroadcastBarrier() throws RemoteException;

    void waitForBroadcastIdle() throws RemoteException;

    void waitForNetworkStateUpdate(long j) throws RemoteException;

    public static class Default implements IActivityManager {
        @Override // android.app.IActivityManager
        public ParcelFileDescriptor openContentUri(String uriString) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void registerUidObserver(IUidObserver observer, int which, int cutpoint, String callingPackage) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUidObserver(IUidObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public IBinder registerUidObserverForUids(IUidObserver observer, int which, int cutpoint, String callingPackage, int[] uids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void addUidToObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeUidFromObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isUidActive(int uid, String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int getUidProcessState(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkPermission(String permission, int pid, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void logFgsApiBegin(int apiType, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void logFgsApiEnd(int apiType, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void logFgsApiStateChanged(int apiType, int state, int appUid, int appPid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void handleApplicationCrash(IBinder app, ApplicationErrorReport.ParcelableCrashInfo crashInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int startActivity(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int startActivityWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unhandledBack() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean finishActivity(IBinder token, int code, Intent data, int finishTask) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public Intent registerReceiver(IApplicationThread caller, String callerPackage, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public Intent registerReceiverWithFeature(IApplicationThread caller, String callerPackage, String callingFeatureId, String receiverId, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void unregisterReceiver(IIntentReceiver receiver) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int broadcastIntent(IApplicationThread caller, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int broadcastIntentWithFeature(IApplicationThread caller, String callingFeatureId, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, String[] excludePermissions, String[] excludePackages, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unbroadcastIntent(IApplicationThread caller, Intent intent, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishReceiver(IBinder who, int resultCode, String resultData, Bundle map, boolean abortBroadcast, int flags) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void attachApplication(IApplicationThread app, long startSeq) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishAttachApplication(long startSeq, long timestampApplicationOnCreateNs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningTaskInfo> getTasks(int maxNum) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void moveTaskToFront(IApplicationThread caller, String callingPackage, int task, int flags, Bundle options) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getTaskForActivity(IBinder token, boolean onlyRoot) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public ContentProviderHolder getContentProvider(IApplicationThread caller, String callingPackage, String name, int userId, boolean stable) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void publishContentProviders(IApplicationThread caller, List<ContentProviderHolder> providers) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean refContentProvider(IBinder connection, int stableDelta, int unstableDelta) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public PendingIntent getRunningServiceControlPanel(ComponentName service) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public ComponentName startService(IApplicationThread caller, Intent service, String resolvedType, boolean requireForeground, String callingPackage, String callingFeatureId, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int stopService(IApplicationThread caller, Intent service, String resolvedType, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int bindService(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String callingPackage, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int bindServiceInstance(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String instanceName, String callingPackage, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void updateServiceGroup(IServiceConnection connection, int group, int importance) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean unbindService(IServiceConnection connection) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void publishService(IBinder token, Intent intent, IBinder service) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setDebugApp(String packageName, boolean waitForDebugger, boolean persistent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAgentApp(String packageName, String agent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAlwaysFinish(boolean enabled) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startInstrumentation(ComponentName className, String profileFile, int flags, Bundle arguments, IInstrumentationWatcher watcher, IUiAutomationConnection connection, int userId, String abiOverride) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void addInstrumentationResults(IApplicationThread target, Bundle results) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void finishInstrumentation(IApplicationThread target, int resultCode, Bundle results) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Configuration getConfiguration() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean updateConfiguration(Configuration values) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean updateMccMncConfiguration(String mcc, String mnc) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopServiceToken(ComponentName className, IBinder token, int startId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setProcessLimit(int max) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getProcessLimit() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkUriPermission(Uri uri, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int checkContentUriPermissionFull(Uri uri, int pid, int uid, int mode, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int[] checkUriPermissions(List<Uri> uris, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void grantUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void revokeUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setActivityController(IActivityController watcher, boolean imAMonkey) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void showWaitingForDebugger(IApplicationThread who, boolean waiting) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void signalPersistentProcesses(int signal) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice getRecentTasks(int maxNum, int flags, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void serviceDoneExecuting(IBinder token, int type, int startId, int res, Intent intent) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public IIntentSender getIntentSender(int type, String packageName, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public IIntentSender getIntentSenderWithFeature(int type, String packageName, String featureId, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void cancelIntentSender(IIntentSender sender) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender sender) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean registerIntentSenderCancelListenerEx(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void unregisterIntentSenderCancelListener(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void enterSafeMode() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteWakeupAlarm(IIntentSender sender, WorkSource workSource, int sourceUid, String sourcePkg, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeContentProvider(IBinder connection, boolean stable) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setRequestedOrientation(IBinder token, int requestedOrientation) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unbindFinished(IBinder token, Intent service, boolean doRebind) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessImportant(IBinder token, int pid, boolean isForeground, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setServiceForeground(ComponentName className, IBinder token, int id, Notification notification, int flags, int foregroundServiceType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getForegroundServiceType(ComponentName className, IBinder token) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean moveActivityTaskToBack(IBinder token, boolean nonRoot) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void getMemoryInfo(ActivityManager.MemoryInfo outInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void stopAppForUser(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean registerForegroundServiceObserver(IForegroundServiceObserver callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void forceStopPackage(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void forceStopPackageEvenWhenStopping(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean killPids(int[] pids, String reason, boolean secure) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningServiceInfo> getServices(int maxNum, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public IBinder peekService(Intent service, String resolvedType, String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean profileControl(String process, int userId, boolean start, ProfilerInfo profilerInfo, int profileType) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean shutdown(int timeout) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void stopAppSwitches() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resumeAppSwitches() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean bindBackupAgent(String packageName, int backupRestoreMode, int targetUserId, int backupDestination) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void backupAgentCreated(String packageName, IBinder agent, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unbindBackupAgent(ApplicationInfo appInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int handleIncomingUser(int callingPid, int callingUid, int userId, boolean allowAll, boolean requireFull, String name, String callerPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void addPackageDependency(String packageName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void killApplication(String pkg, int appId, int userId, String reason, int exitInfoReason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void closeSystemDialogs(String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killApplicationProcess(String processName, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean handleApplicationWtf(IBinder app, String tag, boolean system, ApplicationErrorReport.ParcelableCrashInfo crashInfo, int immediateCallerPid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killBackgroundProcesses(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isUserAMonkey() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<ApplicationInfo> getRunningExternalApplications() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void finishHeavyWeightApp() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void handleApplicationStrictModeViolation(IBinder app, int penaltyMask, StrictMode.ViolationInfo crashInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerStrictModeCallback(IBinder binder) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isTopActivityImmersive() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void crashApplicationWithType(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void crashApplicationWithTypeWithExtras(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId, Bundle extras) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void getMimeTypeFilterAsync(Uri uri, int userId, RemoteCallback resultCallback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean dumpHeap(String process, int userId, boolean managed, boolean mallocInfo, boolean runGc, String dumpBitmaps, String path, ParcelFileDescriptor fd, RemoteCallback finishCallback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isUserRunning(int userid, int flags) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setPackageScreenCompatMode(String packageName, int mode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean switchUser(int userid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public String getSwitchingFromUserMessage() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String getSwitchingToUserMessage() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void setStopUserOnSwitch(int value) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean removeTask(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void registerProcessObserver(IProcessObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterProcessObserver(IProcessObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isIntentSenderTargetedToPackage(IIntentSender sender) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void updatePersistentConfiguration(Configuration values) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updatePersistentConfigurationWithAttribution(Configuration values, String callingPackageName, String callingAttributionTag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public long[] getProcessPss(int[] pids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void showBootMessage(CharSequence msg, boolean always) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void killAllBackgroundProcesses() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ContentProviderHolder getContentProviderExternal(String name, int userId, IBinder token, String tag) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void removeContentProviderExternal(String name, IBinder token) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeContentProviderExternalAsUser(String name, IBinder token, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void getMyMemoryState(ActivityManager.RunningAppProcessInfo outInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean killProcessesBelowForeground(String reason) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public UserInfo getCurrentUser() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int getCurrentUserId() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int getLaunchedFromUid(IBinder activityToken) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void unstableProviderDied(IBinder connection) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isIntentSenderAnActivity(IIntentSender sender) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int startActivityAsUser(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int startActivityAsUserWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUser(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserWithCallback(int userid, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserExceptCertainProfiles(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int stopUserWithDelayedLocking(int userid, IStopUserCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void registerUserSwitchObserver(IUserSwitchObserver observer, String name) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUserSwitchObserver(IUserSwitchObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int[] getRunningUserIds() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void requestSystemServerHeapDump() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReport(int bugreportType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReportWithDescription(String shareTitle, String shareDescription, int bugreportType) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestTelephonyBugReport(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestWifiBugReport(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestInteractiveBugReportWithDescription(String shareTitle, String shareDescription) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestInteractiveBugReport() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestBugReportWithExtraAttachment(Uri extraAttachment) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestFullBugReport() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestRemoteBugReport(long nonce) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean launchBugReportHandlerApp() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public List<String> getBugreportWhitelistedPackages() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public Intent getIntentForIntentSender(IIntentSender sender) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String getLaunchedFromPackage(IBinder activityToken) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killUid(int appId, int userId, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setUserIsMonkey(boolean monkey) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void hang(IBinder who, boolean allowRestart) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void moveTaskToRootTask(int taskId, int rootTaskId, boolean toTop) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setFocusedRootTask(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void restart() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void performIdleMaintenance() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void appNotRespondingViaProvider(IBinder connection) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Rect getTaskBounds(int taskId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean setProcessMemoryTrimLevel(String process, int userId, int level) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public String getTagForIntentSender(IIntentSender sender, String prefix) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackground(int userid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isInLockTaskMode() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int startActivityFromRecents(int taskId, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void startSystemLockTaskMode(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isTopOfTask(IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void bootAnimationComplete() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setThemeOverlayReady(int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerTaskStackListener(ITaskStackListener listener) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterTaskStackListener(ITaskStackListener listener) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyCleartextNetwork(int uid, byte[] firstPacket) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setTaskResizeable(int taskId, int resizeableMode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resizeTask(int taskId, Rect bounds, int resizeMode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getLockTaskModeState() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void setDumpHeapDebugLimit(String processName, int uid, long maxMemSize, String reportPackage) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void dumpHeapFinished(String path) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAlarmStart(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAlarmFinish(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getPackageProcessState(String packageName, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean startBinderTracking() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopBinderTrackingAndDump(ParcelFileDescriptor fd) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void suppressResizeConfigChanges(boolean suppress) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean unlockUser(int userid, byte[] token, byte[] secret, IProgressListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean unlockUser2(int userId, IProgressListener listener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killPackageDependents(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void makePackageIdle(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setDeterministicUidIdle(boolean deterministic) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getMemoryTrimLevel() throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean isVrModePackageEnabled(ComponentName packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void notifyLockedProfile(int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void startConfirmDeviceCredentialIntent(Intent intent, Bundle options) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void sendIdleJobTrigger() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int sendIntentSender(IApplicationThread caller, IIntentSender target, IBinder whitelistToken, int code, Intent intent, String resolvedType, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean isBackgroundRestricted(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setRenderThread(int tid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setHasTopUi(boolean hasTopUi) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void cancelTaskWindowTransition(int taskId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void scheduleApplicationInfoChanged(List<String> packageNames, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setPersistentVrThread(int tid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void waitForNetworkStateUpdate(long procStateSeq) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void backgroundAllowlistUid(int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<String> getDoubleInstanceConfig(int type) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void setDoubleInstanceConfig(boolean enabled, Map map) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackgroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void startDelegateShellPermissionIdentity(int uid, String[] permissions) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void stopDelegateShellPermissionIdentity() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public List<String> getDelegatedShellPermissions() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public ParcelFileDescriptor getLifeMonitor() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInForegroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void appNotResponding(String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String packageName, int maxNum, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void addStartInfoTimestamp(int key, long timestampNs, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void reportStartInfoViewTimestamps(long renderThreadDrawStartTimeNs, long framePresentedTimeNs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String packageName, int pid, int maxNum, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void killProcessesWhenImperceptible(int[] pids, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setActivityLocusContext(ComponentName activity, LocusId locusId, IBinder appToken) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessStateSummary(byte[] state) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerActivityObserverCompat(IActivityObserverCompat observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterActivityObserverCompat(IActivityObserverCompat observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean analyzeActivity(ComponentName component, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isAppFreezerSupported() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isAppFreezerEnabled() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void killUidForPermissionChange(int appId, int userId, String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void resetAppErrors() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean enableAppFreezer(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean enableFgsNotificationRateLimit(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void holdLock(IBinder token, int durationMs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean startProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean stopProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender sender, int matchFlags) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public int getUidProcessCapabilities(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void waitForBroadcastIdle() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void waitForBroadcastBarrier() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeRecentTasksDontKillApp(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void forceDelayBroadcastDelivery(String targetPackage, long delayedDurationMs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isProcessFrozen(int pid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void forceStopPackageWithoutCancelNotification(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getBackgroundRestrictionExemptionReason(int uid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean startUserInBackgroundVisibleOnDisplay(int userid, int displayId, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean startProfileWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int restartUserInBackground(int userId, int userStartMode) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean shouldServiceTimeOut(ComponentName className, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean hasServiceTimeLimitExceeded(ComponentName className, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int[] getUidFrozenState(int[] uids) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean switchUserWithNoDialog(int userid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public int checkPermissionForDevice(String permission, int pid, int uid, int deviceId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void frozenBinderTransactionDetected(int debugPid, int code, int flags, int err) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getBindingUidProcessState(int uid, String callingPackage) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public long getUidLastIdleElapsedTime(int uid, String callingPackage) throws RemoteException {
            return 0L;
        }

        @Override // android.app.IActivityManager
        public void addOverridePermissionState(int originatingUid, int uid, String permission, int result) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeOverridePermissionState(int originatingUid, int uid, String permission) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void clearOverridePermissionStates(int originatingUid, int uid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void clearAllOverridePermissionStates(int originatingUid) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void noteAppRestrictionEnabled(String packageName, int uid, int restrictionType, boolean enabled, int reason, String subReason, int source, long threshold) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAalMode(int mode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAalEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerVivoProcessObserver(IVivoProcessObserver observer, int Type) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void registerVivoProcessObserverWithPkg(IVivoProcessObserver observer, int Type, String[] pkgs) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void unregisterVivoProcessObserver(IVivoProcessObserver observer) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean removeTaskIfKillNeeded(int taskId, boolean killProcess) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setVivoActivityController(IVivoActivityController watcher, boolean imAMonkey) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isVivoFreeformEnabledApp(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public String getProcNameByPid(int pid) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String getPkgNameByPid(int pid) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public String[] getPkgNamesByPid(int pid) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void reportBinderStatsData(List<ActivityManager.BinderTransactRecord> data) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void killPackage(String packageName, boolean removeActivity, boolean cancelNotification, String reason, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void captureActivityForColdStart(String packageName, String className) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void removeCaptureDataForColdStart(String packageName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void captureActivityTabForColdStart(String packageName, String className, int tabId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setColdStartCurrentTab(String packageName, String className, int currentTabIndex) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean ifPackageHasPic(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void requestFrozen(String packageName, boolean isFrozen) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestFrozenFlag(String packageName, boolean isFrozen, int flag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void requestFrozenFlagAsUser(String packageName, boolean isFrozen, int flag, int userId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setFrozenEnable(boolean frozenEnable) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isFrozenEnable() throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setVmrEnable(boolean enable) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isKeepFrozen(IApplicationThread caller, String packageName, int userId, int type, String reason) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void isKeepFrozenInput(String reason) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean isFrozenPackage(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isFrozenPackageWithUid(String packageName, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean isFrozenPackageByLong(String packageName, int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setFrozenFeature(String feature, String value) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean setCallerWhiteList(List<String> pkgNames) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean setBeCalledWhiteList(List<String> pkgNames) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean setInterfaceWhiteList(List<String> pkgNames) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean setFrozenPkgBlacklist(List<String> pkgNames, int len, int add, int fromWhich) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean setQuickFrozenEnable(boolean frozenEnable, long downloadThd) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void notifyQuickFrozenPause(boolean pause) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyUnFreezePerSupport(String type, boolean pause) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setKeepUnfreezeApp(String callingPkgName, String unFreezePkgName, int unFreezeUid, boolean start) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean setFrozenPkgWhitelist(List<String> pkgNames, int len, int add, int fromWhich) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean setPackageList(String type, Bundle data) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean vPushLongLinkStateChanged(Bundle data, int type) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void registerCallbackForFrozen(IRemoteCallback callback, int type) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyIMFrozenSupport(boolean support) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyIMFrozenAlarmSupport(boolean support) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updateUiSpecialList(String pkgName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyMuteCheckSupport(boolean support) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setAospFrozenEnable(boolean support) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setRmsDumpState(int state, int uid, String packageName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean reportEventToFrozen(int eventType, Bundle message) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void notifyRelaunchForMultiLands() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Map getMultiLandsApps() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void changeMultiLandsAppEnable(String packageName, boolean enable) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyScrollStatus(int status, int timeout) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void updateAnimationStatus(String procName, int uid, int pid, String reason, boolean start) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyCameraScene(String sceneName, String pkgName, int sceneType, int timeout) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyGameHangUpStatus(int state, int uid, int pid, boolean start) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void notifyWechatScanCrash(String crashInfo) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setScanValue(int sceneId, int mode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public Map getMultiLandsAppsForVirtual(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void changeMultiLandsAppEnableForVirtual(String packageName, boolean enable, int displayId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void changeMLAppEnableWithBundleForVirtual(Bundle bundle) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void adjustVirtualDeviceForPosition(String layoutDirection, int displayId) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int initOverrideConfigsFromVirtualModule(int displayId, Map<String, Bundle> overrideConfig, String localAppListString) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public void notifyRestoreCompleteForMultiLands() throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public boolean enableVivoOccludeKeyguardPackage(IBinder token, String packageName, IVivoKeyguardOccludeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean disableVivoOccludeKeyguardPackage(IBinder token, String packageName, IVivoKeyguardOccludeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void setSafeModeVisiblity(boolean visible) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void reportProcessKillSelfIfNeeded(int killerUid, int killerPid, int killedPid, int exitCode) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void boostForImportantThread(int tid, boolean setSvp, int svpFunc, boolean setFifo, boolean setAffinity, int coreBegin, int coreEnd) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void captureActivityForColdStartMayReplace(String packageName, String className, Bundle bundle) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setGameModeController(IGameModeController watcher) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void forceStopPackageWithMode(String packageName, int userId, int flag) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int getPidByPkgName(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public int getUidByPid(int pid) throws RemoteException {
            return 0;
        }

        @Override // android.app.IActivityManager
        public boolean isUidAlive(int uid) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public boolean removeRecentForTask(int taskId) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public long getLastSimulateClickTime() throws RemoteException {
            return 0L;
        }

        @Override // android.app.IActivityManager
        public IDynamicDebugController getDynamicDebugController() throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public void setProcessProtectArea(String appName, int minAdj, int maxAdj, int protectLevel) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessProtectStatusByPid(int pid, int status) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void setProcessProtectStatusByProcName(String appName, int status) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public void savePreloadDrawableIdIfNeeded(int drawableId, String packageName) throws RemoteException {
        }

        @Override // android.app.IActivityManager
        public int[] getPreloadDrawableIds(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.app.IActivityManager
        public boolean isAppInColdStarting(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.IActivityManager
        public void removePreloadDrawableId(int drawableId, String packageName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IActivityManager {
        public static final String DESCRIPTOR = "android.app.IActivityManager";
        static final int TRANSACTION_addApplicationStartInfoCompleteListener = 226;
        static final int TRANSACTION_addInstrumentationResults = 45;
        static final int TRANSACTION_addOverridePermissionState = 269;
        static final int TRANSACTION_addPackageDependency = 97;
        static final int TRANSACTION_addStartInfoTimestamp = 228;
        static final int TRANSACTION_addUidToObserver = 5;
        static final int TRANSACTION_adjustVirtualDeviceForPosition = 335;
        static final int TRANSACTION_analyzeActivity = 236;
        static final int TRANSACTION_appNotResponding = 224;
        static final int TRANSACTION_appNotRespondingViaProvider = 171;
        static final int TRANSACTION_attachApplication = 25;
        static final int TRANSACTION_backgroundAllowlistUid = 215;
        static final int TRANSACTION_backupAgentCreated = 94;
        static final int TRANSACTION_bindBackupAgent = 93;
        static final int TRANSACTION_bindService = 36;
        static final int TRANSACTION_bindServiceInstance = 37;
        static final int TRANSACTION_boostForImportantThread = 342;
        static final int TRANSACTION_bootAnimationComplete = 180;
        static final int TRANSACTION_broadcastIntent = 21;
        static final int TRANSACTION_broadcastIntentWithFeature = 22;
        static final int TRANSACTION_cancelIntentSender = 65;
        static final int TRANSACTION_cancelTaskWindowTransition = 211;
        static final int TRANSACTION_captureActivityForColdStart = 287;
        static final int TRANSACTION_captureActivityForColdStartMayReplace = 343;
        static final int TRANSACTION_captureActivityTabForColdStart = 289;
        static final int TRANSACTION_changeMLAppEnableWithBundleForVirtual = 334;
        static final int TRANSACTION_changeMultiLandsAppEnable = 325;
        static final int TRANSACTION_changeMultiLandsAppEnableForVirtual = 333;
        static final int TRANSACTION_checkContentUriPermissionFull = 54;
        static final int TRANSACTION_checkPermission = 9;
        static final int TRANSACTION_checkPermissionForDevice = 265;
        static final int TRANSACTION_checkUriPermission = 53;
        static final int TRANSACTION_checkUriPermissions = 55;
        static final int TRANSACTION_clearAllOverridePermissionStates = 272;
        static final int TRANSACTION_clearApplicationUserData = 80;
        static final int TRANSACTION_clearOverridePermissionStates = 271;
        static final int TRANSACTION_closeSystemDialogs = 99;
        static final int TRANSACTION_crashApplicationWithType = 110;
        static final int TRANSACTION_crashApplicationWithTypeWithExtras = 111;
        static final int TRANSACTION_disableVivoOccludeKeyguardPackage = 339;
        static final int TRANSACTION_dumpHeap = 113;
        static final int TRANSACTION_dumpHeapFinished = 189;
        static final int TRANSACTION_enableAppFreezer = 241;
        static final int TRANSACTION_enableFgsNotificationRateLimit = 242;
        static final int TRANSACTION_enableVivoOccludeKeyguardPackage = 338;
        static final int TRANSACTION_enterSafeMode = 69;
        static final int TRANSACTION_finishActivity = 17;
        static final int TRANSACTION_finishAttachApplication = 26;
        static final int TRANSACTION_finishHeavyWeightApp = 106;
        static final int TRANSACTION_finishInstrumentation = 46;
        static final int TRANSACTION_finishReceiver = 24;
        static final int TRANSACTION_forceDelayBroadcastDelivery = 251;
        static final int TRANSACTION_forceStopPackage = 83;
        static final int TRANSACTION_forceStopPackageEvenWhenStopping = 84;
        static final int TRANSACTION_forceStopPackageWithMode = 345;
        static final int TRANSACTION_forceStopPackageWithoutCancelNotification = 253;
        static final int TRANSACTION_frozenBinderTransactionDetected = 266;
        static final int TRANSACTION_getAllRootTaskInfos = 165;
        static final int TRANSACTION_getBackgroundRestrictionExemptionReason = 254;
        static final int TRANSACTION_getBindingUidProcessState = 267;
        static final int TRANSACTION_getBugreportWhitelistedPackages = 159;
        static final int TRANSACTION_getConfiguration = 47;
        static final int TRANSACTION_getContentProvider = 30;
        static final int TRANSACTION_getContentProviderExternal = 129;
        static final int TRANSACTION_getCurrentUser = 134;
        static final int TRANSACTION_getCurrentUserId = 135;
        static final int TRANSACTION_getDelegatedShellPermissions = 221;
        static final int TRANSACTION_getDisplayIdsForStartingVisibleBackgroundUsers = 258;
        static final int TRANSACTION_getDoubleInstanceConfig = 216;
        static final int TRANSACTION_getDynamicDebugController = 351;
        static final int TRANSACTION_getFocusedRootTaskInfo = 168;
        static final int TRANSACTION_getForegroundServiceType = 76;
        static final int TRANSACTION_getHistoricalProcessExitReasons = 230;
        static final int TRANSACTION_getHistoricalProcessStartReasons = 225;
        static final int TRANSACTION_getInfoForIntentSender = 66;
        static final int TRANSACTION_getIntentForIntentSender = 160;
        static final int TRANSACTION_getIntentSender = 63;
        static final int TRANSACTION_getIntentSenderWithFeature = 64;
        static final int TRANSACTION_getLastSimulateClickTime = 350;
        static final int TRANSACTION_getLaunchedFromPackage = 161;
        static final int TRANSACTION_getLaunchedFromUid = 136;
        static final int TRANSACTION_getLifeMonitor = 222;
        static final int TRANSACTION_getLockTaskModeState = 187;
        static final int TRANSACTION_getMemoryInfo = 78;
        static final int TRANSACTION_getMemoryTrimLevel = 202;
        static final int TRANSACTION_getMimeTypeFilterAsync = 112;
        static final int TRANSACTION_getMultiLandsApps = 324;
        static final int TRANSACTION_getMultiLandsAppsForVirtual = 332;
        static final int TRANSACTION_getMyMemoryState = 132;
        static final int TRANSACTION_getPackageProcessState = 193;
        static final int TRANSACTION_getPidByPkgName = 346;
        static final int TRANSACTION_getPkgNameByPid = 283;
        static final int TRANSACTION_getPkgNamesByPid = 284;
        static final int TRANSACTION_getPreloadDrawableIds = 356;
        static final int TRANSACTION_getProcNameByPid = 282;
        static final int TRANSACTION_getProcessLimit = 52;
        static final int TRANSACTION_getProcessMemoryInfo = 100;
        static final int TRANSACTION_getProcessPss = 126;
        static final int TRANSACTION_getProcessesInErrorState = 79;
        static final int TRANSACTION_getRecentTasks = 61;
        static final int TRANSACTION_getRunningAppProcesses = 87;
        static final int TRANSACTION_getRunningExternalApplications = 105;
        static final int TRANSACTION_getRunningServiceControlPanel = 33;
        static final int TRANSACTION_getRunningUserIds = 147;
        static final int TRANSACTION_getServices = 86;
        static final int TRANSACTION_getSwitchingFromUserMessage = 117;
        static final int TRANSACTION_getSwitchingToUserMessage = 118;
        static final int TRANSACTION_getTagForIntentSender = 174;
        static final int TRANSACTION_getTaskBounds = 172;
        static final int TRANSACTION_getTaskForActivity = 29;
        static final int TRANSACTION_getTasks = 27;
        static final int TRANSACTION_getUidByPid = 347;
        static final int TRANSACTION_getUidFrozenState = 263;
        static final int TRANSACTION_getUidLastIdleElapsedTime = 268;
        static final int TRANSACTION_getUidProcessCapabilities = 247;
        static final int TRANSACTION_getUidProcessState = 8;
        static final int TRANSACTION_grantUriPermission = 56;
        static final int TRANSACTION_handleApplicationCrash = 13;
        static final int TRANSACTION_handleApplicationStrictModeViolation = 107;
        static final int TRANSACTION_handleApplicationWtf = 102;
        static final int TRANSACTION_handleIncomingUser = 96;
        static final int TRANSACTION_hang = 164;
        static final int TRANSACTION_hasServiceTimeLimitExceeded = 260;
        static final int TRANSACTION_holdLock = 243;
        static final int TRANSACTION_ifPackageHasPic = 291;
        static final int TRANSACTION_initOverrideConfigsFromVirtualModule = 336;
        static final int TRANSACTION_isAppFreezerEnabled = 238;
        static final int TRANSACTION_isAppFreezerSupported = 237;
        static final int TRANSACTION_isAppInColdStarting = 357;
        static final int TRANSACTION_isBackgroundRestricted = 208;
        static final int TRANSACTION_isFrozenEnable = 296;
        static final int TRANSACTION_isFrozenPackage = 300;
        static final int TRANSACTION_isFrozenPackageByLong = 302;
        static final int TRANSACTION_isFrozenPackageWithUid = 301;
        static final int TRANSACTION_isInLockTaskMode = 176;
        static final int TRANSACTION_isIntentSenderAnActivity = 138;
        static final int TRANSACTION_isIntentSenderTargetedToPackage = 123;
        static final int TRANSACTION_isKeepFrozen = 298;
        static final int TRANSACTION_isKeepFrozenInput = 299;
        static final int TRANSACTION_isProcessFrozen = 252;
        static final int TRANSACTION_isTopActivityImmersive = 109;
        static final int TRANSACTION_isTopOfTask = 179;
        static final int TRANSACTION_isUidActive = 7;
        static final int TRANSACTION_isUidAlive = 348;
        static final int TRANSACTION_isUserAMonkey = 104;
        static final int TRANSACTION_isUserRunning = 114;
        static final int TRANSACTION_isVivoFreeformEnabledApp = 281;
        static final int TRANSACTION_isVrModePackageEnabled = 203;
        static final int TRANSACTION_killAllBackgroundProcesses = 128;
        static final int TRANSACTION_killApplication = 98;
        static final int TRANSACTION_killApplicationProcess = 101;
        static final int TRANSACTION_killBackgroundProcesses = 103;
        static final int TRANSACTION_killPackage = 286;
        static final int TRANSACTION_killPackageDependents = 199;
        static final int TRANSACTION_killPids = 85;
        static final int TRANSACTION_killProcessesBelowForeground = 133;
        static final int TRANSACTION_killProcessesWhenImperceptible = 231;
        static final int TRANSACTION_killUid = 162;
        static final int TRANSACTION_killUidForPermissionChange = 239;
        static final int TRANSACTION_launchBugReportHandlerApp = 158;
        static final int TRANSACTION_logFgsApiBegin = 10;
        static final int TRANSACTION_logFgsApiEnd = 11;
        static final int TRANSACTION_logFgsApiStateChanged = 12;
        static final int TRANSACTION_makePackageIdle = 200;
        static final int TRANSACTION_moveActivityTaskToBack = 77;
        static final int TRANSACTION_moveTaskToFront = 28;
        static final int TRANSACTION_moveTaskToRootTask = 166;
        static final int TRANSACTION_noteAlarmFinish = 192;
        static final int TRANSACTION_noteAlarmStart = 191;
        static final int TRANSACTION_noteAppRestrictionEnabled = 273;
        static final int TRANSACTION_noteWakeupAlarm = 70;
        static final int TRANSACTION_notifyCameraScene = 328;
        static final int TRANSACTION_notifyCleartextNetwork = 184;
        static final int TRANSACTION_notifyGameHangUpStatus = 329;
        static final int TRANSACTION_notifyIMFrozenAlarmSupport = 317;
        static final int TRANSACTION_notifyIMFrozenSupport = 316;
        static final int TRANSACTION_notifyLockedProfile = 204;
        static final int TRANSACTION_notifyMuteCheckSupport = 319;
        static final int TRANSACTION_notifyQuickFrozenPause = 309;
        static final int TRANSACTION_notifyRelaunchForMultiLands = 323;
        static final int TRANSACTION_notifyRestoreCompleteForMultiLands = 337;
        static final int TRANSACTION_notifyScrollStatus = 326;
        static final int TRANSACTION_notifyUnFreezePerSupport = 310;
        static final int TRANSACTION_notifyWechatScanCrash = 330;
        static final int TRANSACTION_openContentUri = 1;
        static final int TRANSACTION_peekService = 88;
        static final int TRANSACTION_performIdleMaintenance = 170;
        static final int TRANSACTION_profileControl = 89;
        static final int TRANSACTION_publishContentProviders = 31;
        static final int TRANSACTION_publishService = 40;
        static final int TRANSACTION_queryIntentComponentsForIntentSender = 246;
        static final int TRANSACTION_refContentProvider = 32;
        static final int TRANSACTION_registerActivityObserverCompat = 234;
        static final int TRANSACTION_registerCallbackForFrozen = 315;
        static final int TRANSACTION_registerForegroundServiceObserver = 82;
        static final int TRANSACTION_registerIntentSenderCancelListenerEx = 67;
        static final int TRANSACTION_registerProcessObserver = 121;
        static final int TRANSACTION_registerReceiver = 18;
        static final int TRANSACTION_registerReceiverWithFeature = 19;
        static final int TRANSACTION_registerStrictModeCallback = 108;
        static final int TRANSACTION_registerTaskStackListener = 182;
        static final int TRANSACTION_registerUidFrozenStateChangedCallback = 261;
        static final int TRANSACTION_registerUidObserver = 2;
        static final int TRANSACTION_registerUidObserverForUids = 4;
        static final int TRANSACTION_registerUserSwitchObserver = 145;
        static final int TRANSACTION_registerVivoProcessObserver = 276;
        static final int TRANSACTION_registerVivoProcessObserverWithPkg = 277;
        static final int TRANSACTION_removeApplicationStartInfoCompleteListener = 227;
        static final int TRANSACTION_removeCaptureDataForColdStart = 288;
        static final int TRANSACTION_removeContentProvider = 71;
        static final int TRANSACTION_removeContentProviderExternal = 130;
        static final int TRANSACTION_removeContentProviderExternalAsUser = 131;
        static final int TRANSACTION_removeOverridePermissionState = 270;
        static final int TRANSACTION_removePreloadDrawableId = 358;
        static final int TRANSACTION_removeRecentForTask = 349;
        static final int TRANSACTION_removeRecentTasksDontKillApp = 250;
        static final int TRANSACTION_removeTask = 120;
        static final int TRANSACTION_removeTaskIfKillNeeded = 279;
        static final int TRANSACTION_removeUidFromObserver = 6;
        static final int TRANSACTION_reportBinderStatsData = 285;
        static final int TRANSACTION_reportEventToFrozen = 322;
        static final int TRANSACTION_reportProcessKillSelfIfNeeded = 341;
        static final int TRANSACTION_reportStartInfoViewTimestamps = 229;
        static final int TRANSACTION_requestBugReport = 149;
        static final int TRANSACTION_requestBugReportWithDescription = 150;
        static final int TRANSACTION_requestBugReportWithExtraAttachment = 155;
        static final int TRANSACTION_requestFrozen = 292;
        static final int TRANSACTION_requestFrozenFlag = 293;
        static final int TRANSACTION_requestFrozenFlagAsUser = 294;
        static final int TRANSACTION_requestFullBugReport = 156;
        static final int TRANSACTION_requestInteractiveBugReport = 154;
        static final int TRANSACTION_requestInteractiveBugReportWithDescription = 153;
        static final int TRANSACTION_requestRemoteBugReport = 157;
        static final int TRANSACTION_requestSystemServerHeapDump = 148;
        static final int TRANSACTION_requestTelephonyBugReport = 151;
        static final int TRANSACTION_requestWifiBugReport = 152;
        static final int TRANSACTION_resetAppErrors = 240;
        static final int TRANSACTION_resizeTask = 186;
        static final int TRANSACTION_restart = 169;
        static final int TRANSACTION_restartUserInBackground = 257;
        static final int TRANSACTION_resumeAppSwitches = 92;
        static final int TRANSACTION_revokeUriPermission = 57;
        static final int TRANSACTION_savePreloadDrawableIdIfNeeded = 355;
        static final int TRANSACTION_scheduleApplicationInfoChanged = 212;
        static final int TRANSACTION_sendIdleJobTrigger = 206;
        static final int TRANSACTION_sendIntentSender = 207;
        static final int TRANSACTION_serviceDoneExecuting = 62;
        static final int TRANSACTION_setAalEnabled = 275;
        static final int TRANSACTION_setAalMode = 274;
        static final int TRANSACTION_setActivityController = 58;
        static final int TRANSACTION_setActivityLocusContext = 232;
        static final int TRANSACTION_setAgentApp = 42;
        static final int TRANSACTION_setAlwaysFinish = 43;
        static final int TRANSACTION_setAospFrozenEnable = 320;
        static final int TRANSACTION_setBeCalledWhiteList = 305;
        static final int TRANSACTION_setCallerWhiteList = 304;
        static final int TRANSACTION_setColdStartCurrentTab = 290;
        static final int TRANSACTION_setDebugApp = 41;
        static final int TRANSACTION_setDeterministicUidIdle = 201;
        static final int TRANSACTION_setDoubleInstanceConfig = 217;
        static final int TRANSACTION_setDumpHeapDebugLimit = 188;
        static final int TRANSACTION_setFocusedRootTask = 167;
        static final int TRANSACTION_setFrozenEnable = 295;
        static final int TRANSACTION_setFrozenFeature = 303;
        static final int TRANSACTION_setFrozenPkgBlacklist = 307;
        static final int TRANSACTION_setFrozenPkgWhitelist = 312;
        static final int TRANSACTION_setGameModeController = 344;
        static final int TRANSACTION_setHasTopUi = 210;
        static final int TRANSACTION_setInterfaceWhiteList = 306;
        static final int TRANSACTION_setKeepUnfreezeApp = 311;
        static final int TRANSACTION_setPackageList = 313;
        static final int TRANSACTION_setPackageScreenCompatMode = 115;
        static final int TRANSACTION_setPersistentVrThread = 213;
        static final int TRANSACTION_setProcessImportant = 74;
        static final int TRANSACTION_setProcessLimit = 51;
        static final int TRANSACTION_setProcessMemoryTrimLevel = 173;
        static final int TRANSACTION_setProcessProtectArea = 352;
        static final int TRANSACTION_setProcessProtectStatusByPid = 353;
        static final int TRANSACTION_setProcessProtectStatusByProcName = 354;
        static final int TRANSACTION_setProcessStateSummary = 233;
        static final int TRANSACTION_setQuickFrozenEnable = 308;
        static final int TRANSACTION_setRenderThread = 209;
        static final int TRANSACTION_setRequestedOrientation = 72;
        static final int TRANSACTION_setRmsDumpState = 321;
        static final int TRANSACTION_setSafeModeVisiblity = 340;
        static final int TRANSACTION_setScanValue = 331;
        static final int TRANSACTION_setServiceForeground = 75;
        static final int TRANSACTION_setStopUserOnSwitch = 119;
        static final int TRANSACTION_setTaskResizeable = 185;
        static final int TRANSACTION_setThemeOverlayReady = 181;
        static final int TRANSACTION_setUserIsMonkey = 163;
        static final int TRANSACTION_setVivoActivityController = 280;
        static final int TRANSACTION_setVmrEnable = 297;
        static final int TRANSACTION_shouldServiceTimeOut = 259;
        static final int TRANSACTION_showBootMessage = 127;
        static final int TRANSACTION_showWaitingForDebugger = 59;
        static final int TRANSACTION_shutdown = 90;
        static final int TRANSACTION_signalPersistentProcesses = 60;
        static final int TRANSACTION_startActivity = 14;
        static final int TRANSACTION_startActivityAsUser = 139;
        static final int TRANSACTION_startActivityAsUserWithFeature = 140;
        static final int TRANSACTION_startActivityFromRecents = 177;
        static final int TRANSACTION_startActivityWithFeature = 15;
        static final int TRANSACTION_startBinderTracking = 194;
        static final int TRANSACTION_startConfirmDeviceCredentialIntent = 205;
        static final int TRANSACTION_startDelegateShellPermissionIdentity = 219;
        static final int TRANSACTION_startInstrumentation = 44;
        static final int TRANSACTION_startProfile = 244;
        static final int TRANSACTION_startProfileWithListener = 256;
        static final int TRANSACTION_startService = 34;
        static final int TRANSACTION_startSystemLockTaskMode = 178;
        static final int TRANSACTION_startUserInBackground = 175;
        static final int TRANSACTION_startUserInBackgroundVisibleOnDisplay = 255;
        static final int TRANSACTION_startUserInBackgroundWithListener = 218;
        static final int TRANSACTION_startUserInForegroundWithListener = 223;
        static final int TRANSACTION_stopAppForUser = 81;
        static final int TRANSACTION_stopAppSwitches = 91;
        static final int TRANSACTION_stopBinderTrackingAndDump = 195;
        static final int TRANSACTION_stopDelegateShellPermissionIdentity = 220;
        static final int TRANSACTION_stopProfile = 245;
        static final int TRANSACTION_stopService = 35;
        static final int TRANSACTION_stopServiceToken = 50;
        static final int TRANSACTION_stopUser = 141;
        static final int TRANSACTION_stopUserExceptCertainProfiles = 143;
        static final int TRANSACTION_stopUserWithCallback = 142;
        static final int TRANSACTION_stopUserWithDelayedLocking = 144;
        static final int TRANSACTION_suppressResizeConfigChanges = 196;
        static final int TRANSACTION_switchUser = 116;
        static final int TRANSACTION_switchUserWithNoDialog = 264;
        static final int TRANSACTION_unbindBackupAgent = 95;
        static final int TRANSACTION_unbindFinished = 73;
        static final int TRANSACTION_unbindService = 39;
        static final int TRANSACTION_unbroadcastIntent = 23;
        static final int TRANSACTION_unhandledBack = 16;
        static final int TRANSACTION_unlockUser = 197;
        static final int TRANSACTION_unlockUser2 = 198;
        static final int TRANSACTION_unregisterActivityObserverCompat = 235;
        static final int TRANSACTION_unregisterIntentSenderCancelListener = 68;
        static final int TRANSACTION_unregisterProcessObserver = 122;
        static final int TRANSACTION_unregisterReceiver = 20;
        static final int TRANSACTION_unregisterTaskStackListener = 183;
        static final int TRANSACTION_unregisterUidFrozenStateChangedCallback = 262;
        static final int TRANSACTION_unregisterUidObserver = 3;
        static final int TRANSACTION_unregisterUserSwitchObserver = 146;
        static final int TRANSACTION_unregisterVivoProcessObserver = 278;
        static final int TRANSACTION_unstableProviderDied = 137;
        static final int TRANSACTION_updateAnimationStatus = 327;
        static final int TRANSACTION_updateConfiguration = 48;
        static final int TRANSACTION_updateLockTaskPackages = 190;
        static final int TRANSACTION_updateMccMncConfiguration = 49;
        static final int TRANSACTION_updatePersistentConfiguration = 124;
        static final int TRANSACTION_updatePersistentConfigurationWithAttribution = 125;
        static final int TRANSACTION_updateServiceGroup = 38;
        static final int TRANSACTION_updateUiSpecialList = 318;
        static final int TRANSACTION_vPushLongLinkStateChanged = 314;
        static final int TRANSACTION_waitForBroadcastBarrier = 249;
        static final int TRANSACTION_waitForBroadcastIdle = 248;
        static final int TRANSACTION_waitForNetworkStateUpdate = 214;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IActivityManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IActivityManager)) {
                return (IActivityManager) iin;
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
                    return "openContentUri";
                case 2:
                    return "registerUidObserver";
                case 3:
                    return "unregisterUidObserver";
                case 4:
                    return "registerUidObserverForUids";
                case 5:
                    return "addUidToObserver";
                case 6:
                    return "removeUidFromObserver";
                case 7:
                    return "isUidActive";
                case 8:
                    return "getUidProcessState";
                case 9:
                    return "checkPermission";
                case 10:
                    return "logFgsApiBegin";
                case 11:
                    return "logFgsApiEnd";
                case 12:
                    return "logFgsApiStateChanged";
                case 13:
                    return "handleApplicationCrash";
                case 14:
                    return "startActivity";
                case 15:
                    return "startActivityWithFeature";
                case 16:
                    return "unhandledBack";
                case 17:
                    return "finishActivity";
                case 18:
                    return "registerReceiver";
                case 19:
                    return "registerReceiverWithFeature";
                case 20:
                    return "unregisterReceiver";
                case 21:
                    return "broadcastIntent";
                case 22:
                    return "broadcastIntentWithFeature";
                case 23:
                    return "unbroadcastIntent";
                case 24:
                    return "finishReceiver";
                case 25:
                    return "attachApplication";
                case 26:
                    return "finishAttachApplication";
                case 27:
                    return "getTasks";
                case 28:
                    return "moveTaskToFront";
                case 29:
                    return "getTaskForActivity";
                case 30:
                    return "getContentProvider";
                case 31:
                    return "publishContentProviders";
                case 32:
                    return "refContentProvider";
                case 33:
                    return "getRunningServiceControlPanel";
                case 34:
                    return "startService";
                case 35:
                    return "stopService";
                case 36:
                    return "bindService";
                case 37:
                    return "bindServiceInstance";
                case 38:
                    return "updateServiceGroup";
                case 39:
                    return "unbindService";
                case 40:
                    return "publishService";
                case 41:
                    return "setDebugApp";
                case 42:
                    return "setAgentApp";
                case 43:
                    return "setAlwaysFinish";
                case 44:
                    return "startInstrumentation";
                case 45:
                    return "addInstrumentationResults";
                case 46:
                    return "finishInstrumentation";
                case 47:
                    return "getConfiguration";
                case 48:
                    return "updateConfiguration";
                case 49:
                    return "updateMccMncConfiguration";
                case 50:
                    return "stopServiceToken";
                case 51:
                    return "setProcessLimit";
                case 52:
                    return "getProcessLimit";
                case 53:
                    return "checkUriPermission";
                case 54:
                    return "checkContentUriPermissionFull";
                case 55:
                    return "checkUriPermissions";
                case 56:
                    return "grantUriPermission";
                case 57:
                    return "revokeUriPermission";
                case 58:
                    return "setActivityController";
                case 59:
                    return "showWaitingForDebugger";
                case 60:
                    return "signalPersistentProcesses";
                case 61:
                    return "getRecentTasks";
                case 62:
                    return "serviceDoneExecuting";
                case 63:
                    return "getIntentSender";
                case 64:
                    return "getIntentSenderWithFeature";
                case 65:
                    return "cancelIntentSender";
                case 66:
                    return "getInfoForIntentSender";
                case 67:
                    return "registerIntentSenderCancelListenerEx";
                case 68:
                    return "unregisterIntentSenderCancelListener";
                case 69:
                    return "enterSafeMode";
                case 70:
                    return "noteWakeupAlarm";
                case 71:
                    return "removeContentProvider";
                case 72:
                    return "setRequestedOrientation";
                case 73:
                    return "unbindFinished";
                case 74:
                    return "setProcessImportant";
                case 75:
                    return "setServiceForeground";
                case 76:
                    return "getForegroundServiceType";
                case 77:
                    return "moveActivityTaskToBack";
                case 78:
                    return "getMemoryInfo";
                case 79:
                    return "getProcessesInErrorState";
                case 80:
                    return "clearApplicationUserData";
                case 81:
                    return "stopAppForUser";
                case 82:
                    return "registerForegroundServiceObserver";
                case 83:
                    return "forceStopPackage";
                case 84:
                    return "forceStopPackageEvenWhenStopping";
                case 85:
                    return "killPids";
                case 86:
                    return "getServices";
                case 87:
                    return "getRunningAppProcesses";
                case 88:
                    return "peekService";
                case 89:
                    return "profileControl";
                case 90:
                    return "shutdown";
                case 91:
                    return "stopAppSwitches";
                case 92:
                    return "resumeAppSwitches";
                case 93:
                    return "bindBackupAgent";
                case 94:
                    return "backupAgentCreated";
                case 95:
                    return "unbindBackupAgent";
                case 96:
                    return "handleIncomingUser";
                case 97:
                    return "addPackageDependency";
                case 98:
                    return "killApplication";
                case 99:
                    return "closeSystemDialogs";
                case 100:
                    return "getProcessMemoryInfo";
                case 101:
                    return "killApplicationProcess";
                case 102:
                    return "handleApplicationWtf";
                case 103:
                    return "killBackgroundProcesses";
                case 104:
                    return "isUserAMonkey";
                case 105:
                    return "getRunningExternalApplications";
                case 106:
                    return "finishHeavyWeightApp";
                case 107:
                    return "handleApplicationStrictModeViolation";
                case 108:
                    return "registerStrictModeCallback";
                case 109:
                    return "isTopActivityImmersive";
                case 110:
                    return "crashApplicationWithType";
                case 111:
                    return "crashApplicationWithTypeWithExtras";
                case 112:
                    return "getMimeTypeFilterAsync";
                case 113:
                    return "dumpHeap";
                case 114:
                    return "isUserRunning";
                case 115:
                    return "setPackageScreenCompatMode";
                case 116:
                    return "switchUser";
                case 117:
                    return "getSwitchingFromUserMessage";
                case 118:
                    return "getSwitchingToUserMessage";
                case 119:
                    return "setStopUserOnSwitch";
                case 120:
                    return "removeTask";
                case 121:
                    return "registerProcessObserver";
                case 122:
                    return "unregisterProcessObserver";
                case 123:
                    return "isIntentSenderTargetedToPackage";
                case 124:
                    return "updatePersistentConfiguration";
                case 125:
                    return "updatePersistentConfigurationWithAttribution";
                case 126:
                    return "getProcessPss";
                case 127:
                    return "showBootMessage";
                case 128:
                    return "killAllBackgroundProcesses";
                case 129:
                    return "getContentProviderExternal";
                case 130:
                    return "removeContentProviderExternal";
                case 131:
                    return "removeContentProviderExternalAsUser";
                case 132:
                    return "getMyMemoryState";
                case 133:
                    return "killProcessesBelowForeground";
                case 134:
                    return "getCurrentUser";
                case 135:
                    return "getCurrentUserId";
                case 136:
                    return "getLaunchedFromUid";
                case 137:
                    return "unstableProviderDied";
                case 138:
                    return "isIntentSenderAnActivity";
                case 139:
                    return "startActivityAsUser";
                case 140:
                    return "startActivityAsUserWithFeature";
                case 141:
                    return "stopUser";
                case 142:
                    return "stopUserWithCallback";
                case 143:
                    return "stopUserExceptCertainProfiles";
                case 144:
                    return "stopUserWithDelayedLocking";
                case 145:
                    return "registerUserSwitchObserver";
                case 146:
                    return "unregisterUserSwitchObserver";
                case 147:
                    return "getRunningUserIds";
                case 148:
                    return "requestSystemServerHeapDump";
                case 149:
                    return "requestBugReport";
                case 150:
                    return "requestBugReportWithDescription";
                case 151:
                    return "requestTelephonyBugReport";
                case 152:
                    return "requestWifiBugReport";
                case 153:
                    return "requestInteractiveBugReportWithDescription";
                case 154:
                    return "requestInteractiveBugReport";
                case 155:
                    return "requestBugReportWithExtraAttachment";
                case 156:
                    return "requestFullBugReport";
                case 157:
                    return "requestRemoteBugReport";
                case 158:
                    return "launchBugReportHandlerApp";
                case 159:
                    return "getBugreportWhitelistedPackages";
                case 160:
                    return "getIntentForIntentSender";
                case 161:
                    return "getLaunchedFromPackage";
                case 162:
                    return "killUid";
                case 163:
                    return "setUserIsMonkey";
                case 164:
                    return "hang";
                case 165:
                    return "getAllRootTaskInfos";
                case 166:
                    return "moveTaskToRootTask";
                case 167:
                    return "setFocusedRootTask";
                case 168:
                    return "getFocusedRootTaskInfo";
                case 169:
                    return "restart";
                case 170:
                    return "performIdleMaintenance";
                case 171:
                    return "appNotRespondingViaProvider";
                case 172:
                    return "getTaskBounds";
                case 173:
                    return "setProcessMemoryTrimLevel";
                case 174:
                    return "getTagForIntentSender";
                case 175:
                    return "startUserInBackground";
                case 176:
                    return "isInLockTaskMode";
                case 177:
                    return "startActivityFromRecents";
                case 178:
                    return "startSystemLockTaskMode";
                case 179:
                    return "isTopOfTask";
                case 180:
                    return "bootAnimationComplete";
                case 181:
                    return "setThemeOverlayReady";
                case 182:
                    return "registerTaskStackListener";
                case 183:
                    return "unregisterTaskStackListener";
                case 184:
                    return "notifyCleartextNetwork";
                case 185:
                    return "setTaskResizeable";
                case 186:
                    return "resizeTask";
                case 187:
                    return "getLockTaskModeState";
                case 188:
                    return "setDumpHeapDebugLimit";
                case 189:
                    return "dumpHeapFinished";
                case 190:
                    return "updateLockTaskPackages";
                case 191:
                    return "noteAlarmStart";
                case 192:
                    return "noteAlarmFinish";
                case 193:
                    return "getPackageProcessState";
                case 194:
                    return "startBinderTracking";
                case 195:
                    return "stopBinderTrackingAndDump";
                case 196:
                    return "suppressResizeConfigChanges";
                case 197:
                    return "unlockUser";
                case 198:
                    return "unlockUser2";
                case 199:
                    return "killPackageDependents";
                case 200:
                    return "makePackageIdle";
                case 201:
                    return "setDeterministicUidIdle";
                case 202:
                    return "getMemoryTrimLevel";
                case 203:
                    return "isVrModePackageEnabled";
                case 204:
                    return "notifyLockedProfile";
                case 205:
                    return "startConfirmDeviceCredentialIntent";
                case 206:
                    return "sendIdleJobTrigger";
                case 207:
                    return "sendIntentSender";
                case 208:
                    return "isBackgroundRestricted";
                case 209:
                    return "setRenderThread";
                case 210:
                    return "setHasTopUi";
                case 211:
                    return "cancelTaskWindowTransition";
                case 212:
                    return "scheduleApplicationInfoChanged";
                case 213:
                    return "setPersistentVrThread";
                case 214:
                    return "waitForNetworkStateUpdate";
                case 215:
                    return "backgroundAllowlistUid";
                case 216:
                    return "getDoubleInstanceConfig";
                case 217:
                    return "setDoubleInstanceConfig";
                case 218:
                    return "startUserInBackgroundWithListener";
                case 219:
                    return "startDelegateShellPermissionIdentity";
                case 220:
                    return "stopDelegateShellPermissionIdentity";
                case 221:
                    return "getDelegatedShellPermissions";
                case 222:
                    return "getLifeMonitor";
                case 223:
                    return "startUserInForegroundWithListener";
                case 224:
                    return "appNotResponding";
                case 225:
                    return "getHistoricalProcessStartReasons";
                case 226:
                    return "addApplicationStartInfoCompleteListener";
                case 227:
                    return "removeApplicationStartInfoCompleteListener";
                case 228:
                    return "addStartInfoTimestamp";
                case 229:
                    return "reportStartInfoViewTimestamps";
                case 230:
                    return "getHistoricalProcessExitReasons";
                case 231:
                    return "killProcessesWhenImperceptible";
                case 232:
                    return "setActivityLocusContext";
                case 233:
                    return "setProcessStateSummary";
                case 234:
                    return "registerActivityObserverCompat";
                case 235:
                    return "unregisterActivityObserverCompat";
                case 236:
                    return "analyzeActivity";
                case 237:
                    return "isAppFreezerSupported";
                case 238:
                    return "isAppFreezerEnabled";
                case 239:
                    return "killUidForPermissionChange";
                case 240:
                    return "resetAppErrors";
                case 241:
                    return "enableAppFreezer";
                case 242:
                    return "enableFgsNotificationRateLimit";
                case 243:
                    return "holdLock";
                case 244:
                    return "startProfile";
                case 245:
                    return "stopProfile";
                case 246:
                    return "queryIntentComponentsForIntentSender";
                case 247:
                    return "getUidProcessCapabilities";
                case 248:
                    return "waitForBroadcastIdle";
                case 249:
                    return "waitForBroadcastBarrier";
                case 250:
                    return "removeRecentTasksDontKillApp";
                case 251:
                    return "forceDelayBroadcastDelivery";
                case 252:
                    return "isProcessFrozen";
                case 253:
                    return "forceStopPackageWithoutCancelNotification";
                case 254:
                    return "getBackgroundRestrictionExemptionReason";
                case 255:
                    return "startUserInBackgroundVisibleOnDisplay";
                case 256:
                    return "startProfileWithListener";
                case 257:
                    return "restartUserInBackground";
                case 258:
                    return "getDisplayIdsForStartingVisibleBackgroundUsers";
                case 259:
                    return "shouldServiceTimeOut";
                case 260:
                    return "hasServiceTimeLimitExceeded";
                case 261:
                    return "registerUidFrozenStateChangedCallback";
                case 262:
                    return "unregisterUidFrozenStateChangedCallback";
                case 263:
                    return "getUidFrozenState";
                case 264:
                    return "switchUserWithNoDialog";
                case 265:
                    return "checkPermissionForDevice";
                case 266:
                    return "frozenBinderTransactionDetected";
                case 267:
                    return "getBindingUidProcessState";
                case 268:
                    return "getUidLastIdleElapsedTime";
                case 269:
                    return "addOverridePermissionState";
                case 270:
                    return "removeOverridePermissionState";
                case 271:
                    return "clearOverridePermissionStates";
                case 272:
                    return "clearAllOverridePermissionStates";
                case 273:
                    return "noteAppRestrictionEnabled";
                case 274:
                    return "setAalMode";
                case 275:
                    return "setAalEnabled";
                case 276:
                    return "registerVivoProcessObserver";
                case 277:
                    return "registerVivoProcessObserverWithPkg";
                case 278:
                    return "unregisterVivoProcessObserver";
                case 279:
                    return "removeTaskIfKillNeeded";
                case 280:
                    return "setVivoActivityController";
                case 281:
                    return "isVivoFreeformEnabledApp";
                case 282:
                    return "getProcNameByPid";
                case 283:
                    return "getPkgNameByPid";
                case 284:
                    return "getPkgNamesByPid";
                case 285:
                    return "reportBinderStatsData";
                case 286:
                    return "killPackage";
                case 287:
                    return "captureActivityForColdStart";
                case 288:
                    return "removeCaptureDataForColdStart";
                case 289:
                    return "captureActivityTabForColdStart";
                case 290:
                    return "setColdStartCurrentTab";
                case 291:
                    return "ifPackageHasPic";
                case 292:
                    return "requestFrozen";
                case 293:
                    return "requestFrozenFlag";
                case 294:
                    return "requestFrozenFlagAsUser";
                case 295:
                    return "setFrozenEnable";
                case 296:
                    return "isFrozenEnable";
                case 297:
                    return "setVmrEnable";
                case 298:
                    return "isKeepFrozen";
                case 299:
                    return "isKeepFrozenInput";
                case 300:
                    return "isFrozenPackage";
                case 301:
                    return "isFrozenPackageWithUid";
                case 302:
                    return "isFrozenPackageByLong";
                case 303:
                    return "setFrozenFeature";
                case 304:
                    return "setCallerWhiteList";
                case 305:
                    return "setBeCalledWhiteList";
                case 306:
                    return "setInterfaceWhiteList";
                case 307:
                    return "setFrozenPkgBlacklist";
                case 308:
                    return "setQuickFrozenEnable";
                case 309:
                    return "notifyQuickFrozenPause";
                case 310:
                    return "notifyUnFreezePerSupport";
                case 311:
                    return "setKeepUnfreezeApp";
                case 312:
                    return "setFrozenPkgWhitelist";
                case 313:
                    return "setPackageList";
                case 314:
                    return "vPushLongLinkStateChanged";
                case 315:
                    return "registerCallbackForFrozen";
                case 316:
                    return "notifyIMFrozenSupport";
                case 317:
                    return "notifyIMFrozenAlarmSupport";
                case 318:
                    return "updateUiSpecialList";
                case 319:
                    return "notifyMuteCheckSupport";
                case 320:
                    return "setAospFrozenEnable";
                case 321:
                    return "setRmsDumpState";
                case 322:
                    return "reportEventToFrozen";
                case 323:
                    return "notifyRelaunchForMultiLands";
                case 324:
                    return "getMultiLandsApps";
                case 325:
                    return "changeMultiLandsAppEnable";
                case 326:
                    return "notifyScrollStatus";
                case 327:
                    return "updateAnimationStatus";
                case 328:
                    return "notifyCameraScene";
                case 329:
                    return "notifyGameHangUpStatus";
                case 330:
                    return "notifyWechatScanCrash";
                case 331:
                    return "setScanValue";
                case 332:
                    return "getMultiLandsAppsForVirtual";
                case 333:
                    return "changeMultiLandsAppEnableForVirtual";
                case 334:
                    return "changeMLAppEnableWithBundleForVirtual";
                case 335:
                    return "adjustVirtualDeviceForPosition";
                case 336:
                    return "initOverrideConfigsFromVirtualModule";
                case 337:
                    return "notifyRestoreCompleteForMultiLands";
                case 338:
                    return "enableVivoOccludeKeyguardPackage";
                case 339:
                    return "disableVivoOccludeKeyguardPackage";
                case 340:
                    return "setSafeModeVisiblity";
                case 341:
                    return "reportProcessKillSelfIfNeeded";
                case 342:
                    return "boostForImportantThread";
                case 343:
                    return "captureActivityForColdStartMayReplace";
                case 344:
                    return "setGameModeController";
                case 345:
                    return "forceStopPackageWithMode";
                case 346:
                    return "getPidByPkgName";
                case 347:
                    return "getUidByPid";
                case 348:
                    return "isUidAlive";
                case 349:
                    return "removeRecentForTask";
                case 350:
                    return "getLastSimulateClickTime";
                case 351:
                    return "getDynamicDebugController";
                case 352:
                    return "setProcessProtectArea";
                case 353:
                    return "setProcessProtectStatusByPid";
                case 354:
                    return "setProcessProtectStatusByProcName";
                case 355:
                    return "savePreloadDrawableIdIfNeeded";
                case 356:
                    return "getPreloadDrawableIds";
                case 357:
                    return "isAppInColdStarting";
                case 358:
                    return "removePreloadDrawableId";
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
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result = openContentUri(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    return onTransact$registerUidObserver$(data, reply);
                case 3:
                    IUidObserver _arg02 = IUidObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUidObserver(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    return onTransact$registerUidObserverForUids$(data, reply);
                case 5:
                    IBinder _arg03 = data.readStrongBinder();
                    String _arg1 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    addUidToObserver(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 6:
                    IBinder _arg04 = data.readStrongBinder();
                    String _arg12 = data.readString();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    removeUidFromObserver(_arg04, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = isUidActive(_arg05, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 8:
                    int _arg06 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    int _result3 = getUidProcessState(_arg06, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 9:
                    String _arg07 = data.readString();
                    int _arg15 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = checkPermission(_arg07, _arg15, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 10:
                    int _arg08 = data.readInt();
                    int _arg16 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    logFgsApiBegin(_arg08, _arg16, _arg24);
                    return true;
                case 11:
                    int _arg09 = data.readInt();
                    int _arg17 = data.readInt();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    logFgsApiEnd(_arg09, _arg17, _arg25);
                    return true;
                case 12:
                    return onTransact$logFgsApiStateChanged$(data, reply);
                case 13:
                    IBinder _arg010 = data.readStrongBinder();
                    ApplicationErrorReport.ParcelableCrashInfo _arg18 = (ApplicationErrorReport.ParcelableCrashInfo) data.readTypedObject(ApplicationErrorReport.ParcelableCrashInfo.CREATOR);
                    data.enforceNoDataAvail();
                    handleApplicationCrash(_arg010, _arg18);
                    reply.writeNoException();
                    return true;
                case 14:
                    return onTransact$startActivity$(data, reply);
                case 15:
                    return onTransact$startActivityWithFeature$(data, reply);
                case 16:
                    unhandledBack();
                    reply.writeNoException();
                    return true;
                case 17:
                    return onTransact$finishActivity$(data, reply);
                case 18:
                    return onTransact$registerReceiver$(data, reply);
                case 19:
                    return onTransact$registerReceiverWithFeature$(data, reply);
                case 20:
                    IIntentReceiver _arg011 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterReceiver(_arg011);
                    reply.writeNoException();
                    return true;
                case 21:
                    return onTransact$broadcastIntent$(data, reply);
                case 22:
                    return onTransact$broadcastIntentWithFeature$(data, reply);
                case 23:
                    IApplicationThread _arg012 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Intent _arg19 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    unbroadcastIntent(_arg012, _arg19, _arg26);
                    reply.writeNoException();
                    return true;
                case 24:
                    return onTransact$finishReceiver$(data, reply);
                case 25:
                    IApplicationThread _arg013 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    long _arg110 = data.readLong();
                    data.enforceNoDataAvail();
                    attachApplication(_arg013, _arg110);
                    reply.writeNoException();
                    return true;
                case 26:
                    long _arg014 = data.readLong();
                    long _arg111 = data.readLong();
                    data.enforceNoDataAvail();
                    finishAttachApplication(_arg014, _arg111);
                    reply.writeNoException();
                    return true;
                case 27:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningTaskInfo> _result5 = getTasks(_arg015);
                    reply.writeNoException();
                    reply.writeTypedList(_result5, 1);
                    return true;
                case 28:
                    return onTransact$moveTaskToFront$(data, reply);
                case 29:
                    IBinder _arg016 = data.readStrongBinder();
                    boolean _arg112 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result6 = getTaskForActivity(_arg016, _arg112);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 30:
                    return onTransact$getContentProvider$(data, reply);
                case 31:
                    IBinder _arg017 = data.readStrongBinder();
                    IApplicationThread _arg018 = IApplicationThread.Stub.asInterface(_arg017);
                    List<ContentProviderHolder> _arg113 = data.createTypedArrayList(ContentProviderHolder.CREATOR);
                    data.enforceNoDataAvail();
                    publishContentProviders(_arg018, _arg113);
                    reply.writeNoException();
                    return true;
                case 32:
                    IBinder _arg019 = data.readStrongBinder();
                    int _arg114 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = refContentProvider(_arg019, _arg114, _arg27);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 33:
                    ComponentName _arg020 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    PendingIntent _result8 = getRunningServiceControlPanel(_arg020);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 34:
                    return onTransact$startService$(data, reply);
                case 35:
                    return onTransact$stopService$(data, reply);
                case 36:
                    return onTransact$bindService$(data, reply);
                case 37:
                    return onTransact$bindServiceInstance$(data, reply);
                case 38:
                    IServiceConnection _arg021 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
                    int _arg115 = data.readInt();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    updateServiceGroup(_arg021, _arg115, _arg28);
                    reply.writeNoException();
                    return true;
                case 39:
                    IBinder _arg022 = data.readStrongBinder();
                    IServiceConnection _arg023 = IServiceConnection.Stub.asInterface(_arg022);
                    data.enforceNoDataAvail();
                    boolean _result9 = unbindService(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 40:
                    IBinder _arg024 = data.readStrongBinder();
                    Intent _arg116 = (Intent) data.readTypedObject(Intent.CREATOR);
                    IBinder _arg29 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    publishService(_arg024, _arg116, _arg29);
                    reply.writeNoException();
                    return true;
                case 41:
                    String _arg025 = data.readString();
                    boolean _arg117 = data.readBoolean();
                    boolean _arg210 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDebugApp(_arg025, _arg117, _arg210);
                    reply.writeNoException();
                    return true;
                case 42:
                    String _arg026 = data.readString();
                    String _arg118 = data.readString();
                    data.enforceNoDataAvail();
                    setAgentApp(_arg026, _arg118);
                    reply.writeNoException();
                    return true;
                case 43:
                    boolean _arg027 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setAlwaysFinish(_arg027);
                    reply.writeNoException();
                    return true;
                case 44:
                    return onTransact$startInstrumentation$(data, reply);
                case 45:
                    IApplicationThread _arg028 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    Bundle _arg119 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    addInstrumentationResults(_arg028, _arg119);
                    reply.writeNoException();
                    return true;
                case 46:
                    IApplicationThread _arg029 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    int _arg120 = data.readInt();
                    Bundle _arg211 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    finishInstrumentation(_arg029, _arg120, _arg211);
                    reply.writeNoException();
                    return true;
                case 47:
                    Configuration _result10 = getConfiguration();
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 48:
                    Configuration _arg030 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result11 = updateConfiguration(_arg030);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 49:
                    String _arg031 = data.readString();
                    String _arg121 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result12 = updateMccMncConfiguration(_arg031, _arg121);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 50:
                    ComponentName _arg032 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg122 = data.readStrongBinder();
                    int _arg212 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result13 = stopServiceToken(_arg032, _arg122, _arg212);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 51:
                    int _arg033 = data.readInt();
                    data.enforceNoDataAvail();
                    setProcessLimit(_arg033);
                    reply.writeNoException();
                    return true;
                case 52:
                    int _result14 = getProcessLimit();
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 53:
                    return onTransact$checkUriPermission$(data, reply);
                case 54:
                    return onTransact$checkContentUriPermissionFull$(data, reply);
                case 55:
                    return onTransact$checkUriPermissions$(data, reply);
                case 56:
                    return onTransact$grantUriPermission$(data, reply);
                case 57:
                    return onTransact$revokeUriPermission$(data, reply);
                case 58:
                    IActivityController _arg034 = IActivityController.Stub.asInterface(data.readStrongBinder());
                    boolean _arg123 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setActivityController(_arg034, _arg123);
                    reply.writeNoException();
                    return true;
                case 59:
                    IApplicationThread _arg035 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    showWaitingForDebugger(_arg035, _arg124);
                    reply.writeNoException();
                    return true;
                case 60:
                    int _arg036 = data.readInt();
                    data.enforceNoDataAvail();
                    signalPersistentProcesses(_arg036);
                    reply.writeNoException();
                    return true;
                case 61:
                    int _arg037 = data.readInt();
                    int _arg125 = data.readInt();
                    int _arg213 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result15 = getRecentTasks(_arg037, _arg125, _arg213);
                    reply.writeNoException();
                    reply.writeTypedObject(_result15, 1);
                    return true;
                case 62:
                    return onTransact$serviceDoneExecuting$(data, reply);
                case 63:
                    return onTransact$getIntentSender$(data, reply);
                case 64:
                    return onTransact$getIntentSenderWithFeature$(data, reply);
                case 65:
                    IIntentSender _arg038 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    cancelIntentSender(_arg038);
                    reply.writeNoException();
                    return true;
                case 66:
                    IIntentSender _arg039 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    ActivityManager.PendingIntentInfo _result16 = getInfoForIntentSender(_arg039);
                    reply.writeNoException();
                    reply.writeTypedObject(_result16, 1);
                    return true;
                case 67:
                    IIntentSender _arg040 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    IResultReceiver _arg126 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result17 = registerIntentSenderCancelListenerEx(_arg040, _arg126);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 68:
                    IIntentSender _arg041 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    IResultReceiver _arg127 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterIntentSenderCancelListener(_arg041, _arg127);
                    reply.writeNoException();
                    return true;
                case 69:
                    enterSafeMode();
                    reply.writeNoException();
                    return true;
                case 70:
                    return onTransact$noteWakeupAlarm$(data, reply);
                case 71:
                    IBinder _arg042 = data.readStrongBinder();
                    boolean _arg128 = data.readBoolean();
                    data.enforceNoDataAvail();
                    removeContentProvider(_arg042, _arg128);
                    return true;
                case 72:
                    IBinder _arg043 = data.readStrongBinder();
                    int _arg129 = data.readInt();
                    data.enforceNoDataAvail();
                    setRequestedOrientation(_arg043, _arg129);
                    reply.writeNoException();
                    return true;
                case 73:
                    IBinder _arg044 = data.readStrongBinder();
                    Intent _arg130 = (Intent) data.readTypedObject(Intent.CREATOR);
                    boolean _arg214 = data.readBoolean();
                    data.enforceNoDataAvail();
                    unbindFinished(_arg044, _arg130, _arg214);
                    reply.writeNoException();
                    return true;
                case 74:
                    return onTransact$setProcessImportant$(data, reply);
                case 75:
                    return onTransact$setServiceForeground$(data, reply);
                case 76:
                    ComponentName _arg045 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg131 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result18 = getForegroundServiceType(_arg045, _arg131);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 77:
                    IBinder _arg046 = data.readStrongBinder();
                    boolean _arg132 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result19 = moveActivityTaskToBack(_arg046, _arg132);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 78:
                    ActivityManager.MemoryInfo _arg047 = new ActivityManager.MemoryInfo();
                    data.enforceNoDataAvail();
                    getMemoryInfo(_arg047);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg047, 1);
                    return true;
                case 79:
                    List<ActivityManager.ProcessErrorStateInfo> _result20 = getProcessesInErrorState();
                    reply.writeNoException();
                    reply.writeTypedList(_result20, 1);
                    return true;
                case 80:
                    return onTransact$clearApplicationUserData$(data, reply);
                case 81:
                    String _arg048 = data.readString();
                    int _arg133 = data.readInt();
                    data.enforceNoDataAvail();
                    stopAppForUser(_arg048, _arg133);
                    reply.writeNoException();
                    return true;
                case 82:
                    IForegroundServiceObserver _arg049 = IForegroundServiceObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result21 = registerForegroundServiceObserver(_arg049);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 83:
                    String _arg050 = data.readString();
                    int _arg134 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackage(_arg050, _arg134);
                    reply.writeNoException();
                    return true;
                case 84:
                    String _arg051 = data.readString();
                    int _arg135 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackageEvenWhenStopping(_arg051, _arg135);
                    reply.writeNoException();
                    return true;
                case 85:
                    int[] _arg052 = data.createIntArray();
                    String _arg136 = data.readString();
                    boolean _arg215 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result22 = killPids(_arg052, _arg136, _arg215);
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 86:
                    int _arg053 = data.readInt();
                    int _arg137 = data.readInt();
                    data.enforceNoDataAvail();
                    List<ActivityManager.RunningServiceInfo> _result23 = getServices(_arg053, _arg137);
                    reply.writeNoException();
                    reply.writeTypedList(_result23, 1);
                    return true;
                case 87:
                    List<ActivityManager.RunningAppProcessInfo> _result24 = getRunningAppProcesses();
                    reply.writeNoException();
                    reply.writeTypedList(_result24, 1);
                    return true;
                case 88:
                    Intent _arg054 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg138 = data.readString();
                    String _arg216 = data.readString();
                    data.enforceNoDataAvail();
                    IBinder _result25 = peekService(_arg054, _arg138, _arg216);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result25);
                    return true;
                case 89:
                    return onTransact$profileControl$(data, reply);
                case 90:
                    int _arg055 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = shutdown(_arg055);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 91:
                    stopAppSwitches();
                    reply.writeNoException();
                    return true;
                case 92:
                    resumeAppSwitches();
                    reply.writeNoException();
                    return true;
                case 93:
                    return onTransact$bindBackupAgent$(data, reply);
                case 94:
                    String _arg056 = data.readString();
                    IBinder _arg139 = data.readStrongBinder();
                    int _arg217 = data.readInt();
                    data.enforceNoDataAvail();
                    backupAgentCreated(_arg056, _arg139, _arg217);
                    reply.writeNoException();
                    return true;
                case 95:
                    ApplicationInfo _arg057 = (ApplicationInfo) data.readTypedObject(ApplicationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    unbindBackupAgent(_arg057);
                    reply.writeNoException();
                    return true;
                case 96:
                    return onTransact$handleIncomingUser$(data, reply);
                case 97:
                    String _arg058 = data.readString();
                    data.enforceNoDataAvail();
                    addPackageDependency(_arg058);
                    reply.writeNoException();
                    return true;
                case 98:
                    return onTransact$killApplication$(data, reply);
                case 99:
                    String _arg059 = data.readString();
                    data.enforceNoDataAvail();
                    closeSystemDialogs(_arg059);
                    reply.writeNoException();
                    return true;
                case 100:
                    int[] _arg060 = data.createIntArray();
                    data.enforceNoDataAvail();
                    Debug.MemoryInfo[] _result27 = getProcessMemoryInfo(_arg060);
                    reply.writeNoException();
                    reply.writeTypedArray(_result27, 1);
                    return true;
                case 101:
                    String _arg061 = data.readString();
                    int _arg140 = data.readInt();
                    data.enforceNoDataAvail();
                    killApplicationProcess(_arg061, _arg140);
                    reply.writeNoException();
                    return true;
                case 102:
                    return onTransact$handleApplicationWtf$(data, reply);
                case 103:
                    String _arg062 = data.readString();
                    int _arg141 = data.readInt();
                    data.enforceNoDataAvail();
                    killBackgroundProcesses(_arg062, _arg141);
                    reply.writeNoException();
                    return true;
                case 104:
                    boolean _result28 = isUserAMonkey();
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 105:
                    List<ApplicationInfo> _result29 = getRunningExternalApplications();
                    reply.writeNoException();
                    reply.writeTypedList(_result29, 1);
                    return true;
                case 106:
                    finishHeavyWeightApp();
                    reply.writeNoException();
                    return true;
                case 107:
                    IBinder _arg063 = data.readStrongBinder();
                    int _arg142 = data.readInt();
                    StrictMode.ViolationInfo _arg218 = (StrictMode.ViolationInfo) data.readTypedObject(StrictMode.ViolationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    handleApplicationStrictModeViolation(_arg063, _arg142, _arg218);
                    reply.writeNoException();
                    return true;
                case 108:
                    IBinder _arg064 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    registerStrictModeCallback(_arg064);
                    reply.writeNoException();
                    return true;
                case 109:
                    boolean _result30 = isTopActivityImmersive();
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 110:
                    return onTransact$crashApplicationWithType$(data, reply);
                case 111:
                    return onTransact$crashApplicationWithTypeWithExtras$(data, reply);
                case 112:
                    Uri _arg065 = (Uri) data.readTypedObject(Uri.CREATOR);
                    int _arg143 = data.readInt();
                    RemoteCallback _arg219 = (RemoteCallback) data.readTypedObject(RemoteCallback.CREATOR);
                    data.enforceNoDataAvail();
                    getMimeTypeFilterAsync(_arg065, _arg143, _arg219);
                    return true;
                case 113:
                    return onTransact$dumpHeap$(data, reply);
                case 114:
                    int _arg066 = data.readInt();
                    int _arg144 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result31 = isUserRunning(_arg066, _arg144);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 115:
                    String _arg067 = data.readString();
                    int _arg145 = data.readInt();
                    data.enforceNoDataAvail();
                    setPackageScreenCompatMode(_arg067, _arg145);
                    reply.writeNoException();
                    return true;
                case 116:
                    int _arg068 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result32 = switchUser(_arg068);
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 117:
                    String _result33 = getSwitchingFromUserMessage();
                    reply.writeNoException();
                    reply.writeString(_result33);
                    return true;
                case 118:
                    String _result34 = getSwitchingToUserMessage();
                    reply.writeNoException();
                    reply.writeString(_result34);
                    return true;
                case 119:
                    int _arg069 = data.readInt();
                    data.enforceNoDataAvail();
                    setStopUserOnSwitch(_arg069);
                    reply.writeNoException();
                    return true;
                case 120:
                    int _arg070 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result35 = removeTask(_arg070);
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 121:
                    IProcessObserver _arg071 = IProcessObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerProcessObserver(_arg071);
                    reply.writeNoException();
                    return true;
                case 122:
                    IProcessObserver _arg072 = IProcessObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterProcessObserver(_arg072);
                    reply.writeNoException();
                    return true;
                case 123:
                    IIntentSender _arg073 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result36 = isIntentSenderTargetedToPackage(_arg073);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 124:
                    Configuration _arg074 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    data.enforceNoDataAvail();
                    updatePersistentConfiguration(_arg074);
                    reply.writeNoException();
                    return true;
                case 125:
                    Configuration _arg075 = (Configuration) data.readTypedObject(Configuration.CREATOR);
                    String _arg146 = data.readString();
                    String _arg220 = data.readString();
                    data.enforceNoDataAvail();
                    updatePersistentConfigurationWithAttribution(_arg075, _arg146, _arg220);
                    reply.writeNoException();
                    return true;
                case 126:
                    int[] _arg076 = data.createIntArray();
                    data.enforceNoDataAvail();
                    long[] _result37 = getProcessPss(_arg076);
                    reply.writeNoException();
                    reply.writeLongArray(_result37);
                    return true;
                case 127:
                    CharSequence _arg077 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    boolean _arg147 = data.readBoolean();
                    data.enforceNoDataAvail();
                    showBootMessage(_arg077, _arg147);
                    reply.writeNoException();
                    return true;
                case 128:
                    killAllBackgroundProcesses();
                    reply.writeNoException();
                    return true;
                case 129:
                    return onTransact$getContentProviderExternal$(data, reply);
                case 130:
                    String _arg078 = data.readString();
                    IBinder _arg148 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    removeContentProviderExternal(_arg078, _arg148);
                    reply.writeNoException();
                    return true;
                case 131:
                    String _arg079 = data.readString();
                    IBinder _arg149 = data.readStrongBinder();
                    int _arg221 = data.readInt();
                    data.enforceNoDataAvail();
                    removeContentProviderExternalAsUser(_arg079, _arg149, _arg221);
                    reply.writeNoException();
                    return true;
                case 132:
                    ActivityManager.RunningAppProcessInfo _arg080 = new ActivityManager.RunningAppProcessInfo();
                    data.enforceNoDataAvail();
                    getMyMemoryState(_arg080);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg080, 1);
                    return true;
                case 133:
                    String _arg081 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result38 = killProcessesBelowForeground(_arg081);
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 134:
                    UserInfo _result39 = getCurrentUser();
                    reply.writeNoException();
                    reply.writeTypedObject(_result39, 1);
                    return true;
                case 135:
                    int _result40 = getCurrentUserId();
                    reply.writeNoException();
                    reply.writeInt(_result40);
                    return true;
                case 136:
                    IBinder _arg082 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result41 = getLaunchedFromUid(_arg082);
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 137:
                    IBinder _arg083 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    unstableProviderDied(_arg083);
                    reply.writeNoException();
                    return true;
                case 138:
                    IIntentSender _arg084 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result42 = isIntentSenderAnActivity(_arg084);
                    reply.writeNoException();
                    reply.writeBoolean(_result42);
                    return true;
                case 139:
                    return onTransact$startActivityAsUser$(data, reply);
                case 140:
                    return onTransact$startActivityAsUserWithFeature$(data, reply);
                case 141:
                    int _arg085 = data.readInt();
                    boolean _arg150 = data.readBoolean();
                    IStopUserCallback _arg222 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result43 = stopUser(_arg085, _arg150, _arg222);
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case 142:
                    int _arg086 = data.readInt();
                    IStopUserCallback _arg151 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result44 = stopUserWithCallback(_arg086, _arg151);
                    reply.writeNoException();
                    reply.writeInt(_result44);
                    return true;
                case 143:
                    int _arg087 = data.readInt();
                    boolean _arg152 = data.readBoolean();
                    IStopUserCallback _arg223 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result45 = stopUserExceptCertainProfiles(_arg087, _arg152, _arg223);
                    reply.writeNoException();
                    reply.writeInt(_result45);
                    return true;
                case 144:
                    int _arg088 = data.readInt();
                    IStopUserCallback _arg153 = IStopUserCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result46 = stopUserWithDelayedLocking(_arg088, _arg153);
                    reply.writeNoException();
                    reply.writeInt(_result46);
                    return true;
                case 145:
                    IUserSwitchObserver _arg089 = IUserSwitchObserver.Stub.asInterface(data.readStrongBinder());
                    String _arg154 = data.readString();
                    data.enforceNoDataAvail();
                    registerUserSwitchObserver(_arg089, _arg154);
                    reply.writeNoException();
                    return true;
                case 146:
                    IUserSwitchObserver _arg090 = IUserSwitchObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUserSwitchObserver(_arg090);
                    reply.writeNoException();
                    return true;
                case 147:
                    int[] _result47 = getRunningUserIds();
                    reply.writeNoException();
                    reply.writeIntArray(_result47);
                    return true;
                case 148:
                    requestSystemServerHeapDump();
                    reply.writeNoException();
                    return true;
                case 149:
                    int _arg091 = data.readInt();
                    data.enforceNoDataAvail();
                    requestBugReport(_arg091);
                    reply.writeNoException();
                    return true;
                case 150:
                    String _arg092 = data.readString();
                    String _arg155 = data.readString();
                    int _arg224 = data.readInt();
                    data.enforceNoDataAvail();
                    requestBugReportWithDescription(_arg092, _arg155, _arg224);
                    reply.writeNoException();
                    return true;
                case 151:
                    String _arg093 = data.readString();
                    String _arg156 = data.readString();
                    data.enforceNoDataAvail();
                    requestTelephonyBugReport(_arg093, _arg156);
                    reply.writeNoException();
                    return true;
                case 152:
                    String _arg094 = data.readString();
                    String _arg157 = data.readString();
                    data.enforceNoDataAvail();
                    requestWifiBugReport(_arg094, _arg157);
                    reply.writeNoException();
                    return true;
                case 153:
                    String _arg095 = data.readString();
                    String _arg158 = data.readString();
                    data.enforceNoDataAvail();
                    requestInteractiveBugReportWithDescription(_arg095, _arg158);
                    reply.writeNoException();
                    return true;
                case 154:
                    requestInteractiveBugReport();
                    reply.writeNoException();
                    return true;
                case 155:
                    Uri _arg096 = (Uri) data.readTypedObject(Uri.CREATOR);
                    data.enforceNoDataAvail();
                    requestBugReportWithExtraAttachment(_arg096);
                    reply.writeNoException();
                    return true;
                case 156:
                    requestFullBugReport();
                    reply.writeNoException();
                    return true;
                case 157:
                    long _arg097 = data.readLong();
                    data.enforceNoDataAvail();
                    requestRemoteBugReport(_arg097);
                    reply.writeNoException();
                    return true;
                case 158:
                    boolean _result48 = launchBugReportHandlerApp();
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 159:
                    List<String> _result49 = getBugreportWhitelistedPackages();
                    reply.writeNoException();
                    reply.writeStringList(_result49);
                    return true;
                case 160:
                    IBinder _arg098 = data.readStrongBinder();
                    IIntentSender _arg099 = IIntentSender.Stub.asInterface(_arg098);
                    data.enforceNoDataAvail();
                    Intent _result50 = getIntentForIntentSender(_arg099);
                    reply.writeNoException();
                    reply.writeTypedObject(_result50, 1);
                    return true;
                case 161:
                    IBinder _arg0100 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    String _result51 = getLaunchedFromPackage(_arg0100);
                    reply.writeNoException();
                    reply.writeString(_result51);
                    return true;
                case 162:
                    int _arg0101 = data.readInt();
                    int _arg159 = data.readInt();
                    String _arg225 = data.readString();
                    data.enforceNoDataAvail();
                    killUid(_arg0101, _arg159, _arg225);
                    reply.writeNoException();
                    return true;
                case 163:
                    boolean _arg0102 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setUserIsMonkey(_arg0102);
                    reply.writeNoException();
                    return true;
                case 164:
                    IBinder _arg0103 = data.readStrongBinder();
                    boolean _arg160 = data.readBoolean();
                    data.enforceNoDataAvail();
                    hang(_arg0103, _arg160);
                    reply.writeNoException();
                    return true;
                case 165:
                    List<ActivityTaskManager.RootTaskInfo> _result52 = getAllRootTaskInfos();
                    reply.writeNoException();
                    reply.writeTypedList(_result52, 1);
                    return true;
                case 166:
                    return onTransact$moveTaskToRootTask$(data, reply);
                case 167:
                    int _arg0104 = data.readInt();
                    data.enforceNoDataAvail();
                    setFocusedRootTask(_arg0104);
                    reply.writeNoException();
                    return true;
                case 168:
                    ActivityTaskManager.RootTaskInfo _result53 = getFocusedRootTaskInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result53, 1);
                    return true;
                case 169:
                    restart();
                    reply.writeNoException();
                    return true;
                case 170:
                    performIdleMaintenance();
                    reply.writeNoException();
                    return true;
                case 171:
                    IBinder _arg0105 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    appNotRespondingViaProvider(_arg0105);
                    reply.writeNoException();
                    return true;
                case 172:
                    int _arg0106 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result54 = getTaskBounds(_arg0106);
                    reply.writeNoException();
                    reply.writeTypedObject(_result54, 1);
                    return true;
                case 173:
                    return onTransact$setProcessMemoryTrimLevel$(data, reply);
                case 174:
                    IIntentSender _arg0107 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    String _arg161 = data.readString();
                    data.enforceNoDataAvail();
                    String _result55 = getTagForIntentSender(_arg0107, _arg161);
                    reply.writeNoException();
                    reply.writeString(_result55);
                    return true;
                case 175:
                    int _arg0108 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result56 = startUserInBackground(_arg0108);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 176:
                    boolean _result57 = isInLockTaskMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 177:
                    int _arg0109 = data.readInt();
                    Bundle _arg162 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result58 = startActivityFromRecents(_arg0109, _arg162);
                    reply.writeNoException();
                    reply.writeInt(_result58);
                    return true;
                case 178:
                    int _arg0110 = data.readInt();
                    data.enforceNoDataAvail();
                    startSystemLockTaskMode(_arg0110);
                    reply.writeNoException();
                    return true;
                case 179:
                    IBinder _arg0111 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result59 = isTopOfTask(_arg0111);
                    reply.writeNoException();
                    reply.writeBoolean(_result59);
                    return true;
                case 180:
                    bootAnimationComplete();
                    reply.writeNoException();
                    return true;
                case 181:
                    int _arg0112 = data.readInt();
                    data.enforceNoDataAvail();
                    setThemeOverlayReady(_arg0112);
                    reply.writeNoException();
                    return true;
                case 182:
                    ITaskStackListener _arg0113 = ITaskStackListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTaskStackListener(_arg0113);
                    reply.writeNoException();
                    return true;
                case 183:
                    ITaskStackListener _arg0114 = ITaskStackListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterTaskStackListener(_arg0114);
                    reply.writeNoException();
                    return true;
                case 184:
                    int _arg0115 = data.readInt();
                    byte[] _arg163 = data.createByteArray();
                    data.enforceNoDataAvail();
                    notifyCleartextNetwork(_arg0115, _arg163);
                    reply.writeNoException();
                    return true;
                case 185:
                    int _arg0116 = data.readInt();
                    int _arg164 = data.readInt();
                    data.enforceNoDataAvail();
                    setTaskResizeable(_arg0116, _arg164);
                    reply.writeNoException();
                    return true;
                case 186:
                    return onTransact$resizeTask$(data, reply);
                case 187:
                    int _result60 = getLockTaskModeState();
                    reply.writeNoException();
                    reply.writeInt(_result60);
                    return true;
                case 188:
                    return onTransact$setDumpHeapDebugLimit$(data, reply);
                case 189:
                    String _arg0117 = data.readString();
                    data.enforceNoDataAvail();
                    dumpHeapFinished(_arg0117);
                    reply.writeNoException();
                    return true;
                case 190:
                    int _arg0118 = data.readInt();
                    String[] _arg165 = data.createStringArray();
                    data.enforceNoDataAvail();
                    updateLockTaskPackages(_arg0118, _arg165);
                    reply.writeNoException();
                    return true;
                case 191:
                    return onTransact$noteAlarmStart$(data, reply);
                case 192:
                    return onTransact$noteAlarmFinish$(data, reply);
                case 193:
                    String _arg0119 = data.readString();
                    String _arg166 = data.readString();
                    data.enforceNoDataAvail();
                    int _result61 = getPackageProcessState(_arg0119, _arg166);
                    reply.writeNoException();
                    reply.writeInt(_result61);
                    return true;
                case 194:
                    boolean _result62 = startBinderTracking();
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                case 195:
                    ParcelFileDescriptor _arg0120 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result63 = stopBinderTrackingAndDump(_arg0120);
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 196:
                    boolean _arg0121 = data.readBoolean();
                    data.enforceNoDataAvail();
                    suppressResizeConfigChanges(_arg0121);
                    reply.writeNoException();
                    return true;
                case 197:
                    return onTransact$unlockUser$(data, reply);
                case 198:
                    int _arg0122 = data.readInt();
                    IProgressListener _arg167 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result64 = unlockUser2(_arg0122, _arg167);
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 199:
                    String _arg0123 = data.readString();
                    int _arg168 = data.readInt();
                    data.enforceNoDataAvail();
                    killPackageDependents(_arg0123, _arg168);
                    reply.writeNoException();
                    return true;
                case 200:
                    String _arg0124 = data.readString();
                    int _arg169 = data.readInt();
                    data.enforceNoDataAvail();
                    makePackageIdle(_arg0124, _arg169);
                    reply.writeNoException();
                    return true;
                case 201:
                    boolean _arg0125 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDeterministicUidIdle(_arg0125);
                    reply.writeNoException();
                    return true;
                case 202:
                    int _result65 = getMemoryTrimLevel();
                    reply.writeNoException();
                    reply.writeInt(_result65);
                    return true;
                case 203:
                    ComponentName _arg0126 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result66 = isVrModePackageEnabled(_arg0126);
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 204:
                    int _arg0127 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyLockedProfile(_arg0127);
                    reply.writeNoException();
                    return true;
                case 205:
                    Intent _arg0128 = (Intent) data.readTypedObject(Intent.CREATOR);
                    Bundle _arg170 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    startConfirmDeviceCredentialIntent(_arg0128, _arg170);
                    reply.writeNoException();
                    return true;
                case 206:
                    sendIdleJobTrigger();
                    reply.writeNoException();
                    return true;
                case 207:
                    return onTransact$sendIntentSender$(data, reply);
                case 208:
                    String _arg0129 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result67 = isBackgroundRestricted(_arg0129);
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 209:
                    int _arg0130 = data.readInt();
                    data.enforceNoDataAvail();
                    setRenderThread(_arg0130);
                    reply.writeNoException();
                    return true;
                case 210:
                    boolean _arg0131 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setHasTopUi(_arg0131);
                    reply.writeNoException();
                    return true;
                case 211:
                    int _arg0132 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelTaskWindowTransition(_arg0132);
                    reply.writeNoException();
                    return true;
                case 212:
                    List<String> _arg0133 = data.createStringArrayList();
                    int _arg171 = data.readInt();
                    data.enforceNoDataAvail();
                    scheduleApplicationInfoChanged(_arg0133, _arg171);
                    reply.writeNoException();
                    return true;
                case 213:
                    int _arg0134 = data.readInt();
                    data.enforceNoDataAvail();
                    setPersistentVrThread(_arg0134);
                    reply.writeNoException();
                    return true;
                case 214:
                    long _arg0135 = data.readLong();
                    data.enforceNoDataAvail();
                    waitForNetworkStateUpdate(_arg0135);
                    reply.writeNoException();
                    return true;
                case 215:
                    int _arg0136 = data.readInt();
                    data.enforceNoDataAvail();
                    backgroundAllowlistUid(_arg0136);
                    reply.writeNoException();
                    return true;
                case 216:
                    int _arg0137 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result68 = getDoubleInstanceConfig(_arg0137);
                    reply.writeNoException();
                    reply.writeStringList(_result68);
                    return true;
                case 217:
                    boolean _arg0138 = data.readBoolean();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg172 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    setDoubleInstanceConfig(_arg0138, _arg172);
                    reply.writeNoException();
                    return true;
                case 218:
                    int _arg0139 = data.readInt();
                    IProgressListener _arg173 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result69 = startUserInBackgroundWithListener(_arg0139, _arg173);
                    reply.writeNoException();
                    reply.writeBoolean(_result69);
                    return true;
                case 219:
                    int _arg0140 = data.readInt();
                    String[] _arg174 = data.createStringArray();
                    data.enforceNoDataAvail();
                    startDelegateShellPermissionIdentity(_arg0140, _arg174);
                    reply.writeNoException();
                    return true;
                case 220:
                    stopDelegateShellPermissionIdentity();
                    reply.writeNoException();
                    return true;
                case 221:
                    List<String> _result70 = getDelegatedShellPermissions();
                    reply.writeNoException();
                    reply.writeStringList(_result70);
                    return true;
                case 222:
                    ParcelFileDescriptor _result71 = getLifeMonitor();
                    reply.writeNoException();
                    reply.writeTypedObject(_result71, 1);
                    return true;
                case 223:
                    int _arg0141 = data.readInt();
                    IProgressListener _arg175 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result72 = startUserInForegroundWithListener(_arg0141, _arg175);
                    reply.writeNoException();
                    reply.writeBoolean(_result72);
                    return true;
                case 224:
                    String _arg0142 = data.readString();
                    data.enforceNoDataAvail();
                    appNotResponding(_arg0142);
                    reply.writeNoException();
                    return true;
                case 225:
                    return onTransact$getHistoricalProcessStartReasons$(data, reply);
                case 226:
                    IApplicationStartInfoCompleteListener _arg0143 = IApplicationStartInfoCompleteListener.Stub.asInterface(data.readStrongBinder());
                    int _arg176 = data.readInt();
                    data.enforceNoDataAvail();
                    addApplicationStartInfoCompleteListener(_arg0143, _arg176);
                    reply.writeNoException();
                    return true;
                case 227:
                    IApplicationStartInfoCompleteListener _arg0144 = IApplicationStartInfoCompleteListener.Stub.asInterface(data.readStrongBinder());
                    int _arg177 = data.readInt();
                    data.enforceNoDataAvail();
                    removeApplicationStartInfoCompleteListener(_arg0144, _arg177);
                    reply.writeNoException();
                    return true;
                case 228:
                    return onTransact$addStartInfoTimestamp$(data, reply);
                case 229:
                    long _arg0145 = data.readLong();
                    long _arg178 = data.readLong();
                    data.enforceNoDataAvail();
                    reportStartInfoViewTimestamps(_arg0145, _arg178);
                    return true;
                case 230:
                    return onTransact$getHistoricalProcessExitReasons$(data, reply);
                case 231:
                    int[] _arg0146 = data.createIntArray();
                    String _arg179 = data.readString();
                    data.enforceNoDataAvail();
                    killProcessesWhenImperceptible(_arg0146, _arg179);
                    reply.writeNoException();
                    return true;
                case 232:
                    return onTransact$setActivityLocusContext$(data, reply);
                case 233:
                    byte[] _arg0147 = data.createByteArray();
                    data.enforceNoDataAvail();
                    setProcessStateSummary(_arg0147);
                    reply.writeNoException();
                    return true;
                case 234:
                    IActivityObserverCompat _arg0148 = IActivityObserverCompat.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerActivityObserverCompat(_arg0148);
                    reply.writeNoException();
                    return true;
                case 235:
                    IActivityObserverCompat _arg0149 = IActivityObserverCompat.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterActivityObserverCompat(_arg0149);
                    reply.writeNoException();
                    return true;
                case 236:
                    ComponentName _arg0150 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    Bundle _arg180 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result73 = analyzeActivity(_arg0150, _arg180);
                    reply.writeNoException();
                    reply.writeBoolean(_result73);
                    return true;
                case 237:
                    boolean _result74 = isAppFreezerSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result74);
                    return true;
                case 238:
                    boolean _result75 = isAppFreezerEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result75);
                    return true;
                case 239:
                    return onTransact$killUidForPermissionChange$(data, reply);
                case 240:
                    resetAppErrors();
                    reply.writeNoException();
                    return true;
                case 241:
                    boolean _arg0151 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result76 = enableAppFreezer(_arg0151);
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 242:
                    boolean _arg0152 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result77 = enableFgsNotificationRateLimit(_arg0152);
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 243:
                    IBinder _arg0153 = data.readStrongBinder();
                    int _arg181 = data.readInt();
                    data.enforceNoDataAvail();
                    holdLock(_arg0153, _arg181);
                    reply.writeNoException();
                    return true;
                case 244:
                    int _arg0154 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result78 = startProfile(_arg0154);
                    reply.writeNoException();
                    reply.writeBoolean(_result78);
                    return true;
                case 245:
                    int _arg0155 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result79 = stopProfile(_arg0155);
                    reply.writeNoException();
                    reply.writeBoolean(_result79);
                    return true;
                case 246:
                    IIntentSender _arg0156 = IIntentSender.Stub.asInterface(data.readStrongBinder());
                    int _arg182 = data.readInt();
                    data.enforceNoDataAvail();
                    ParceledListSlice _result80 = queryIntentComponentsForIntentSender(_arg0156, _arg182);
                    reply.writeNoException();
                    reply.writeTypedObject(_result80, 1);
                    return true;
                case 247:
                    int _arg0157 = data.readInt();
                    String _arg183 = data.readString();
                    data.enforceNoDataAvail();
                    int _result81 = getUidProcessCapabilities(_arg0157, _arg183);
                    reply.writeNoException();
                    reply.writeInt(_result81);
                    return true;
                case 248:
                    waitForBroadcastIdle();
                    reply.writeNoException();
                    return true;
                case 249:
                    waitForBroadcastBarrier();
                    reply.writeNoException();
                    return true;
                case 250:
                    String _arg0158 = data.readString();
                    int _arg184 = data.readInt();
                    data.enforceNoDataAvail();
                    removeRecentTasksDontKillApp(_arg0158, _arg184);
                    reply.writeNoException();
                    return true;
                case 251:
                    String _arg0159 = data.readString();
                    long _arg185 = data.readLong();
                    data.enforceNoDataAvail();
                    forceDelayBroadcastDelivery(_arg0159, _arg185);
                    reply.writeNoException();
                    return true;
                case 252:
                    int _arg0160 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result82 = isProcessFrozen(_arg0160);
                    reply.writeNoException();
                    reply.writeBoolean(_result82);
                    return true;
                case 253:
                    String _arg0161 = data.readString();
                    int _arg186 = data.readInt();
                    data.enforceNoDataAvail();
                    forceStopPackageWithoutCancelNotification(_arg0161, _arg186);
                    reply.writeNoException();
                    return true;
                case 254:
                    int _arg0162 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result83 = getBackgroundRestrictionExemptionReason(_arg0162);
                    reply.writeNoException();
                    reply.writeInt(_result83);
                    return true;
                case 255:
                    return onTransact$startUserInBackgroundVisibleOnDisplay$(data, reply);
                case 256:
                    int _arg0163 = data.readInt();
                    IProgressListener _arg187 = IProgressListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result84 = startProfileWithListener(_arg0163, _arg187);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 257:
                    int _arg0164 = data.readInt();
                    int _arg188 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result85 = restartUserInBackground(_arg0164, _arg188);
                    reply.writeNoException();
                    reply.writeInt(_result85);
                    return true;
                case 258:
                    int[] _result86 = getDisplayIdsForStartingVisibleBackgroundUsers();
                    reply.writeNoException();
                    reply.writeIntArray(_result86);
                    return true;
                case 259:
                    ComponentName _arg0165 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg189 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result87 = shouldServiceTimeOut(_arg0165, _arg189);
                    reply.writeNoException();
                    reply.writeBoolean(_result87);
                    return true;
                case 260:
                    ComponentName _arg0166 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    IBinder _arg190 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result88 = hasServiceTimeLimitExceeded(_arg0166, _arg190);
                    reply.writeNoException();
                    reply.writeBoolean(_result88);
                    return true;
                case 261:
                    IUidFrozenStateChangedCallback _arg0167 = IUidFrozenStateChangedCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerUidFrozenStateChangedCallback(_arg0167);
                    reply.writeNoException();
                    return true;
                case 262:
                    IUidFrozenStateChangedCallback _arg0168 = IUidFrozenStateChangedCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterUidFrozenStateChangedCallback(_arg0168);
                    reply.writeNoException();
                    return true;
                case 263:
                    int[] _arg0169 = data.createIntArray();
                    data.enforceNoDataAvail();
                    int[] _result89 = getUidFrozenState(_arg0169);
                    reply.writeNoException();
                    reply.writeIntArray(_result89);
                    return true;
                case 264:
                    int _arg0170 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result90 = switchUserWithNoDialog(_arg0170);
                    reply.writeNoException();
                    reply.writeBoolean(_result90);
                    return true;
                case 265:
                    return onTransact$checkPermissionForDevice$(data, reply);
                case 266:
                    return onTransact$frozenBinderTransactionDetected$(data, reply);
                case 267:
                    int _arg0171 = data.readInt();
                    String _arg191 = data.readString();
                    data.enforceNoDataAvail();
                    int _result91 = getBindingUidProcessState(_arg0171, _arg191);
                    reply.writeNoException();
                    reply.writeInt(_result91);
                    return true;
                case 268:
                    int _arg0172 = data.readInt();
                    String _arg192 = data.readString();
                    data.enforceNoDataAvail();
                    long _result92 = getUidLastIdleElapsedTime(_arg0172, _arg192);
                    reply.writeNoException();
                    reply.writeLong(_result92);
                    return true;
                case 269:
                    return onTransact$addOverridePermissionState$(data, reply);
                case 270:
                    return onTransact$removeOverridePermissionState$(data, reply);
                case 271:
                    int _arg0173 = data.readInt();
                    int _arg193 = data.readInt();
                    data.enforceNoDataAvail();
                    clearOverridePermissionStates(_arg0173, _arg193);
                    reply.writeNoException();
                    return true;
                case 272:
                    int _arg0174 = data.readInt();
                    data.enforceNoDataAvail();
                    clearAllOverridePermissionStates(_arg0174);
                    reply.writeNoException();
                    return true;
                case 273:
                    return onTransact$noteAppRestrictionEnabled$(data, reply);
                case 274:
                    int _arg0175 = data.readInt();
                    data.enforceNoDataAvail();
                    setAalMode(_arg0175);
                    reply.writeNoException();
                    return true;
                case 275:
                    boolean _arg0176 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setAalEnabled(_arg0176);
                    reply.writeNoException();
                    return true;
                case 276:
                    IVivoProcessObserver _arg0177 = IVivoProcessObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg194 = data.readInt();
                    data.enforceNoDataAvail();
                    registerVivoProcessObserver(_arg0177, _arg194);
                    reply.writeNoException();
                    return true;
                case 277:
                    return onTransact$registerVivoProcessObserverWithPkg$(data, reply);
                case 278:
                    IVivoProcessObserver _arg0178 = IVivoProcessObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoProcessObserver(_arg0178);
                    reply.writeNoException();
                    return true;
                case 279:
                    int _arg0179 = data.readInt();
                    boolean _arg195 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result93 = removeTaskIfKillNeeded(_arg0179, _arg195);
                    reply.writeNoException();
                    reply.writeBoolean(_result93);
                    return true;
                case 280:
                    IVivoActivityController _arg0180 = IVivoActivityController.Stub.asInterface(data.readStrongBinder());
                    boolean _arg196 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setVivoActivityController(_arg0180, _arg196);
                    reply.writeNoException();
                    return true;
                case 281:
                    String _arg0181 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result94 = isVivoFreeformEnabledApp(_arg0181);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 282:
                    int _arg0182 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result95 = getProcNameByPid(_arg0182);
                    reply.writeNoException();
                    reply.writeString(_result95);
                    return true;
                case 283:
                    int _arg0183 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result96 = getPkgNameByPid(_arg0183);
                    reply.writeNoException();
                    reply.writeString(_result96);
                    return true;
                case 284:
                    int _arg0184 = data.readInt();
                    data.enforceNoDataAvail();
                    String[] _result97 = getPkgNamesByPid(_arg0184);
                    reply.writeNoException();
                    reply.writeStringArray(_result97);
                    return true;
                case 285:
                    List<ActivityManager.BinderTransactRecord> _arg0185 = data.createTypedArrayList(ActivityManager.BinderTransactRecord.CREATOR);
                    data.enforceNoDataAvail();
                    reportBinderStatsData(_arg0185);
                    return true;
                case 286:
                    return onTransact$killPackage$(data, reply);
                case 287:
                    String _arg0186 = data.readString();
                    String _arg197 = data.readString();
                    data.enforceNoDataAvail();
                    captureActivityForColdStart(_arg0186, _arg197);
                    return true;
                case 288:
                    String _arg0187 = data.readString();
                    data.enforceNoDataAvail();
                    removeCaptureDataForColdStart(_arg0187);
                    return true;
                case 289:
                    return onTransact$captureActivityTabForColdStart$(data, reply);
                case 290:
                    return onTransact$setColdStartCurrentTab$(data, reply);
                case 291:
                    String _arg0188 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result98 = ifPackageHasPic(_arg0188);
                    reply.writeNoException();
                    reply.writeBoolean(_result98);
                    return true;
                case 292:
                    String _arg0189 = data.readString();
                    boolean _arg198 = data.readBoolean();
                    data.enforceNoDataAvail();
                    requestFrozen(_arg0189, _arg198);
                    reply.writeNoException();
                    return true;
                case 293:
                    return onTransact$requestFrozenFlag$(data, reply);
                case 294:
                    return onTransact$requestFrozenFlagAsUser$(data, reply);
                case 295:
                    boolean _arg0190 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setFrozenEnable(_arg0190);
                    reply.writeNoException();
                    return true;
                case 296:
                    boolean _result99 = isFrozenEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result99);
                    return true;
                case 297:
                    boolean _arg0191 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setVmrEnable(_arg0191);
                    reply.writeNoException();
                    return true;
                case 298:
                    return onTransact$isKeepFrozen$(data, reply);
                case 299:
                    String _arg0192 = data.readString();
                    data.enforceNoDataAvail();
                    isKeepFrozenInput(_arg0192);
                    return true;
                case 300:
                    String _arg0193 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result100 = isFrozenPackage(_arg0193);
                    reply.writeNoException();
                    reply.writeBoolean(_result100);
                    return true;
                case 301:
                    String _arg0194 = data.readString();
                    int _arg199 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result101 = isFrozenPackageWithUid(_arg0194, _arg199);
                    reply.writeNoException();
                    reply.writeBoolean(_result101);
                    return true;
                case 302:
                    String _arg0195 = data.readString();
                    int _arg1100 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result102 = isFrozenPackageByLong(_arg0195, _arg1100);
                    reply.writeNoException();
                    reply.writeBoolean(_result102);
                    return true;
                case 303:
                    String _arg0196 = data.readString();
                    String _arg1101 = data.readString();
                    data.enforceNoDataAvail();
                    setFrozenFeature(_arg0196, _arg1101);
                    reply.writeNoException();
                    return true;
                case 304:
                    List<String> _arg0197 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result103 = setCallerWhiteList(_arg0197);
                    reply.writeNoException();
                    reply.writeBoolean(_result103);
                    return true;
                case 305:
                    List<String> _arg0198 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result104 = setBeCalledWhiteList(_arg0198);
                    reply.writeNoException();
                    reply.writeBoolean(_result104);
                    return true;
                case 306:
                    List<String> _arg0199 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result105 = setInterfaceWhiteList(_arg0199);
                    reply.writeNoException();
                    reply.writeBoolean(_result105);
                    return true;
                case 307:
                    return onTransact$setFrozenPkgBlacklist$(data, reply);
                case 308:
                    boolean _arg0200 = data.readBoolean();
                    long _arg1102 = data.readLong();
                    data.enforceNoDataAvail();
                    boolean _result106 = setQuickFrozenEnable(_arg0200, _arg1102);
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 309:
                    boolean _arg0201 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyQuickFrozenPause(_arg0201);
                    reply.writeNoException();
                    return true;
                case 310:
                    String _arg0202 = data.readString();
                    boolean _arg1103 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyUnFreezePerSupport(_arg0202, _arg1103);
                    reply.writeNoException();
                    return true;
                case 311:
                    return onTransact$setKeepUnfreezeApp$(data, reply);
                case 312:
                    return onTransact$setFrozenPkgWhitelist$(data, reply);
                case 313:
                    String _arg0203 = data.readString();
                    Bundle _arg1104 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result107 = setPackageList(_arg0203, _arg1104);
                    reply.writeNoException();
                    reply.writeBoolean(_result107);
                    return true;
                case 314:
                    Bundle _arg0204 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg1105 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result108 = vPushLongLinkStateChanged(_arg0204, _arg1105);
                    reply.writeNoException();
                    reply.writeBoolean(_result108);
                    return true;
                case 315:
                    IRemoteCallback _arg0205 = IRemoteCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg1106 = data.readInt();
                    data.enforceNoDataAvail();
                    registerCallbackForFrozen(_arg0205, _arg1106);
                    return true;
                case 316:
                    boolean _arg0206 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyIMFrozenSupport(_arg0206);
                    reply.writeNoException();
                    return true;
                case 317:
                    boolean _arg0207 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyIMFrozenAlarmSupport(_arg0207);
                    reply.writeNoException();
                    return true;
                case 318:
                    String _arg0208 = data.readString();
                    data.enforceNoDataAvail();
                    updateUiSpecialList(_arg0208);
                    reply.writeNoException();
                    return true;
                case 319:
                    boolean _arg0209 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyMuteCheckSupport(_arg0209);
                    reply.writeNoException();
                    return true;
                case 320:
                    boolean _arg0210 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setAospFrozenEnable(_arg0210);
                    reply.writeNoException();
                    return true;
                case 321:
                    return onTransact$setRmsDumpState$(data, reply);
                case 322:
                    int _arg0211 = data.readInt();
                    Bundle _arg1107 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result109 = reportEventToFrozen(_arg0211, _arg1107);
                    reply.writeNoException();
                    reply.writeBoolean(_result109);
                    return true;
                case 323:
                    notifyRelaunchForMultiLands();
                    reply.writeNoException();
                    return true;
                case 324:
                    Map _result110 = getMultiLandsApps();
                    reply.writeNoException();
                    reply.writeMap(_result110);
                    return true;
                case 325:
                    String _arg0212 = data.readString();
                    boolean _arg1108 = data.readBoolean();
                    data.enforceNoDataAvail();
                    changeMultiLandsAppEnable(_arg0212, _arg1108);
                    reply.writeNoException();
                    return true;
                case 326:
                    int _arg0213 = data.readInt();
                    int _arg1109 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyScrollStatus(_arg0213, _arg1109);
                    return true;
                case 327:
                    return onTransact$updateAnimationStatus$(data, reply);
                case 328:
                    return onTransact$notifyCameraScene$(data, reply);
                case 329:
                    return onTransact$notifyGameHangUpStatus$(data, reply);
                case 330:
                    String _arg0214 = data.readString();
                    data.enforceNoDataAvail();
                    notifyWechatScanCrash(_arg0214);
                    reply.writeNoException();
                    return true;
                case 331:
                    int _arg0215 = data.readInt();
                    int _arg1110 = data.readInt();
                    data.enforceNoDataAvail();
                    setScanValue(_arg0215, _arg1110);
                    reply.writeNoException();
                    return true;
                case 332:
                    int _arg0216 = data.readInt();
                    data.enforceNoDataAvail();
                    Map _result111 = getMultiLandsAppsForVirtual(_arg0216);
                    reply.writeNoException();
                    reply.writeMap(_result111);
                    return true;
                case 333:
                    return onTransact$changeMultiLandsAppEnableForVirtual$(data, reply);
                case 334:
                    Bundle _arg0217 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    changeMLAppEnableWithBundleForVirtual(_arg0217);
                    reply.writeNoException();
                    return true;
                case 335:
                    String _arg0218 = data.readString();
                    int _arg1111 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustVirtualDeviceForPosition(_arg0218, _arg1111);
                    reply.writeNoException();
                    return true;
                case 336:
                    return onTransact$initOverrideConfigsFromVirtualModule$(data, reply);
                case 337:
                    notifyRestoreCompleteForMultiLands();
                    reply.writeNoException();
                    return true;
                case 338:
                    return onTransact$enableVivoOccludeKeyguardPackage$(data, reply);
                case 339:
                    return onTransact$disableVivoOccludeKeyguardPackage$(data, reply);
                case 340:
                    boolean _arg0219 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSafeModeVisiblity(_arg0219);
                    reply.writeNoException();
                    return true;
                case 341:
                    return onTransact$reportProcessKillSelfIfNeeded$(data, reply);
                case 342:
                    return onTransact$boostForImportantThread$(data, reply);
                case 343:
                    return onTransact$captureActivityForColdStartMayReplace$(data, reply);
                case 344:
                    IGameModeController _arg0220 = IGameModeController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setGameModeController(_arg0220);
                    reply.writeNoException();
                    return true;
                case 345:
                    return onTransact$forceStopPackageWithMode$(data, reply);
                case 346:
                    String _arg0221 = data.readString();
                    data.enforceNoDataAvail();
                    int _result112 = getPidByPkgName(_arg0221);
                    reply.writeNoException();
                    reply.writeInt(_result112);
                    return true;
                case 347:
                    int _arg0222 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result113 = getUidByPid(_arg0222);
                    reply.writeNoException();
                    reply.writeInt(_result113);
                    return true;
                case 348:
                    int _arg0223 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result114 = isUidAlive(_arg0223);
                    reply.writeNoException();
                    reply.writeBoolean(_result114);
                    return true;
                case 349:
                    int _arg0224 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result115 = removeRecentForTask(_arg0224);
                    reply.writeNoException();
                    reply.writeBoolean(_result115);
                    return true;
                case 350:
                    long _result116 = getLastSimulateClickTime();
                    reply.writeNoException();
                    reply.writeLong(_result116);
                    return true;
                case 351:
                    IDynamicDebugController _result117 = getDynamicDebugController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result117);
                    return true;
                case 352:
                    return onTransact$setProcessProtectArea$(data, reply);
                case 353:
                    int _arg0225 = data.readInt();
                    int _arg1112 = data.readInt();
                    data.enforceNoDataAvail();
                    setProcessProtectStatusByPid(_arg0225, _arg1112);
                    reply.writeNoException();
                    return true;
                case 354:
                    String _arg0226 = data.readString();
                    int _arg1113 = data.readInt();
                    data.enforceNoDataAvail();
                    setProcessProtectStatusByProcName(_arg0226, _arg1113);
                    reply.writeNoException();
                    return true;
                case 355:
                    int _arg0227 = data.readInt();
                    String _arg1114 = data.readString();
                    data.enforceNoDataAvail();
                    savePreloadDrawableIdIfNeeded(_arg0227, _arg1114);
                    reply.writeNoException();
                    return true;
                case 356:
                    String _arg0228 = data.readString();
                    data.enforceNoDataAvail();
                    int[] _result118 = getPreloadDrawableIds(_arg0228);
                    reply.writeNoException();
                    reply.writeIntArray(_result118);
                    return true;
                case 357:
                    String _arg0229 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result119 = isAppInColdStarting(_arg0229);
                    reply.writeNoException();
                    reply.writeBoolean(_result119);
                    return true;
                case 358:
                    int _arg0230 = data.readInt();
                    String _arg1115 = data.readString();
                    data.enforceNoDataAvail();
                    removePreloadDrawableId(_arg0230, _arg1115);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        static class Proxy implements IActivityManager {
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

            @Override // android.app.IActivityManager
            public ParcelFileDescriptor openContentUri(String uriString) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(uriString);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUidObserver(IUidObserver observer, int which, int cutpoint, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(which);
                    _data.writeInt(cutpoint);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUidObserver(IUidObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IBinder registerUidObserverForUids(IUidObserver observer, int which, int cutpoint, String callingPackage, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(which);
                    _data.writeInt(cutpoint);
                    _data.writeString(callingPackage);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addUidToObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observerToken);
                    _data.writeString(callingPackage);
                    _data.writeInt(uid);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeUidFromObserver(IBinder observerToken, String callingPackage, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observerToken);
                    _data.writeString(callingPackage);
                    _data.writeInt(uid);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUidActive(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getUidProcessState(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkPermission(String permission, int pid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiBegin(int apiType, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiEnd(int apiType, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void logFgsApiStateChanged(int apiType, int state, int appUid, int appPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(apiType);
                    _data.writeInt(state);
                    _data.writeInt(appUid);
                    _data.writeInt(appPid);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void handleApplicationCrash(IBinder app, ApplicationErrorReport.ParcelableCrashInfo crashInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeTypedObject(crashInfo, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivity(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeTypedObject(intent, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongBinder(resultTo);
                    _data.writeString(resultWho);
                    _data.writeInt(requestCode);
                    _data.writeInt(flags);
                    _data.writeTypedObject(profilerInfo, 0);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(callingPackage);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeString(callingFeatureId);
                } catch (Throwable th3) {
                    th = th3;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeTypedObject(intent, 0);
                    try {
                        _data.writeString(resolvedType);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStrongBinder(resultTo);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resultWho);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(requestCode);
                    try {
                        _data.writeInt(flags);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(profilerInfo, 0);
                        try {
                            _data.writeTypedObject(options, 0);
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        this.mRemote.transact(15, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public void unhandledBack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean finishActivity(IBinder token, int code, Intent data, int finishTask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(code);
                    _data.writeTypedObject(data, 0);
                    _data.writeInt(finishTask);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent registerReceiver(IApplicationThread caller, String callerPackage, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callerPackage);
                    _data.writeStrongInterface(receiver);
                    _data.writeTypedObject(filter, 0);
                    _data.writeString(requiredPermission);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent registerReceiverWithFeature(IApplicationThread caller, String callerPackage, String callingFeatureId, String receiverId, IIntentReceiver receiver, IntentFilter filter, String requiredPermission, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callerPackage);
                    _data.writeString(callingFeatureId);
                    _data.writeString(receiverId);
                    _data.writeStrongInterface(receiver);
                    _data.writeTypedObject(filter, 0);
                    _data.writeString(requiredPermission);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterReceiver(IIntentReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int broadcastIntent(IApplicationThread caller, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(intent, 0);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(resolvedType);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeStrongInterface(resultTo);
                    try {
                        _data.writeInt(resultCode);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resultData);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(map, 0);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStringArray(requiredPermissions);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(appOp);
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(options, 0);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeBoolean(serialized);
                    } catch (Throwable th9) {
                        th = th9;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeBoolean(sticky);
                    try {
                        _data.writeInt(userId);
                        this.mRemote.transact(21, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public int broadcastIntentWithFeature(IApplicationThread caller, String callingFeatureId, Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode, String resultData, Bundle map, String[] requiredPermissions, String[] excludePermissions, String[] excludePackages, int appOp, Bundle options, boolean serialized, boolean sticky, int userId) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingFeatureId);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeTypedObject(intent, 0);
                    try {
                        _data.writeString(resolvedType);
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStrongInterface(resultTo);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(resultCode);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resultData);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(map, 0);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStringArray(requiredPermissions);
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStringArray(excludePermissions);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeStringArray(excludePackages);
                    try {
                        _data.writeInt(appOp);
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(options, 0);
                        _data.writeBoolean(serialized);
                        _data.writeBoolean(sticky);
                        _data.writeInt(userId);
                        this.mRemote.transact(22, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public void unbroadcastIntent(IApplicationThread caller, Intent intent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishReceiver(IBinder who, int resultCode, String resultData, Bundle map, boolean abortBroadcast, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(who);
                    _data.writeInt(resultCode);
                    _data.writeString(resultData);
                    _data.writeTypedObject(map, 0);
                    _data.writeBoolean(abortBroadcast);
                    _data.writeInt(flags);
                    this.mRemote.transact(24, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void attachApplication(IApplicationThread app, long startSeq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(app);
                    _data.writeLong(startSeq);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishAttachApplication(long startSeq, long timestampApplicationOnCreateNs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(startSeq);
                    _data.writeLong(timestampApplicationOnCreateNs);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningTaskInfo> getTasks(int maxNum) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningTaskInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void moveTaskToFront(IApplicationThread caller, String callingPackage, int task, int flags, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeInt(task);
                    _data.writeInt(flags);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getTaskForActivity(IBinder token, boolean onlyRoot) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(onlyRoot);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ContentProviderHolder getContentProvider(IApplicationThread caller, String callingPackage, String name, int userId, boolean stable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    _data.writeString(name);
                    _data.writeInt(userId);
                    _data.writeBoolean(stable);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    ContentProviderHolder _result = (ContentProviderHolder) _reply.readTypedObject(ContentProviderHolder.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void publishContentProviders(IApplicationThread caller, List<ContentProviderHolder> providers) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedList(providers, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean refContentProvider(IBinder connection, int stableDelta, int unstableDelta) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    _data.writeInt(stableDelta);
                    _data.writeInt(unstableDelta);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public PendingIntent getRunningServiceControlPanel(ComponentName service) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(service, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    PendingIntent _result = (PendingIntent) _reply.readTypedObject(PendingIntent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ComponentName startService(IApplicationThread caller, Intent service, String resolvedType, boolean requireForeground, String callingPackage, String callingFeatureId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeBoolean(requireForeground);
                    _data.writeString(callingPackage);
                    _data.writeString(callingFeatureId);
                    _data.writeInt(userId);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopService(IApplicationThread caller, Intent service, String resolvedType, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeInt(userId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int bindService(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String callingPackage, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(connection);
                    _data.writeLong(flags);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int bindServiceInstance(IApplicationThread caller, IBinder token, Intent service, String resolvedType, IServiceConnection connection, long flags, String instanceName, String callingPackage, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(connection);
                    _data.writeLong(flags);
                    _data.writeString(instanceName);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateServiceGroup(IServiceConnection connection, int group, int importance) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(connection);
                    _data.writeInt(group);
                    _data.writeInt(importance);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unbindService(IServiceConnection connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(connection);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void publishService(IBinder token, Intent intent, IBinder service) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(intent, 0);
                    _data.writeStrongBinder(service);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDebugApp(String packageName, boolean waitForDebugger, boolean persistent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(waitForDebugger);
                    _data.writeBoolean(persistent);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAgentApp(String packageName, String agent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(agent);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAlwaysFinish(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startInstrumentation(ComponentName className, String profileFile, int flags, Bundle arguments, IInstrumentationWatcher watcher, IUiAutomationConnection connection, int userId, String abiOverride) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeString(profileFile);
                    _data.writeInt(flags);
                    _data.writeTypedObject(arguments, 0);
                    _data.writeStrongInterface(watcher);
                    _data.writeStrongInterface(connection);
                    _data.writeInt(userId);
                    _data.writeString(abiOverride);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addInstrumentationResults(IApplicationThread target, Bundle results) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(target);
                    _data.writeTypedObject(results, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishInstrumentation(IApplicationThread target, int resultCode, Bundle results) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(target);
                    _data.writeInt(resultCode);
                    _data.writeTypedObject(results, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Configuration getConfiguration() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    Configuration _result = (Configuration) _reply.readTypedObject(Configuration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean updateConfiguration(Configuration values) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean updateMccMncConfiguration(String mcc, String mnc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(mcc);
                    _data.writeString(mnc);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopServiceToken(ComponentName className, IBinder token, int startId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    _data.writeInt(startId);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessLimit(int max) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(max);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getProcessLimit() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkUriPermission(Uri uri, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(callerToken);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkContentUriPermissionFull(Uri uri, int pid, int uid, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] checkUriPermissions(List<Uri> uris, int pid, int uid, int mode, int userId, IBinder callerToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(uris, 0);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(callerToken);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void grantUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(targetPkg);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void revokeUriPermission(IApplicationThread caller, String targetPkg, Uri uri, int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(targetPkg);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setActivityController(IActivityController watcher, boolean imAMonkey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    _data.writeBoolean(imAMonkey);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void showWaitingForDebugger(IApplicationThread who, boolean waiting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(who);
                    _data.writeBoolean(waiting);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void signalPersistentProcesses(int signal) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(signal);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice getRecentTasks(int maxNum, int flags, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void serviceDoneExecuting(IBinder token, int type, int startId, int res, Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(type);
                    _data.writeInt(startId);
                    _data.writeInt(res);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(62, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IIntentSender getIntentSender(int type, String packageName, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(packageName);
                    _data.writeStrongBinder(token);
                    _data.writeString(resultWho);
                    _data.writeInt(requestCode);
                    _data.writeTypedArray(intents, 0);
                    _data.writeStringArray(resolvedTypes);
                    _data.writeInt(flags);
                    _data.writeTypedObject(options, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    IIntentSender _result = IIntentSender.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IIntentSender getIntentSenderWithFeature(int type, String packageName, String featureId, IBinder token, String resultWho, int requestCode, Intent[] intents, String[] resolvedTypes, int flags, Bundle options, int userId) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    try {
                        _data.writeString(packageName);
                    } catch (Throwable th) {
                        th = th;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(featureId);
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStrongBinder(token);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    _data.writeString(resultWho);
                    try {
                        _data.writeInt(requestCode);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedArray(intents, 0);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeStringArray(resolvedTypes);
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(flags);
                    try {
                        _data.writeTypedObject(options, 0);
                        try {
                            _data.writeInt(userId);
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        this.mRemote.transact(64, _data, _reply, 0);
                        _reply.readException();
                        IIntentSender _result = IIntentSender.Stub.asInterface(_reply.readStrongBinder());
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public void cancelIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ActivityManager.PendingIntentInfo getInfoForIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    ActivityManager.PendingIntentInfo _result = (ActivityManager.PendingIntentInfo) _reply.readTypedObject(ActivityManager.PendingIntentInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean registerIntentSenderCancelListenerEx(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterIntentSenderCancelListener(IIntentSender sender, IResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void enterSafeMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteWakeupAlarm(IIntentSender sender, WorkSource workSource, int sourceUid, String sourcePkg, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(sourcePkg);
                    _data.writeString(tag);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProvider(IBinder connection, boolean stable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    _data.writeBoolean(stable);
                    this.mRemote.transact(71, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setRequestedOrientation(IBinder token, int requestedOrientation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(requestedOrientation);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unbindFinished(IBinder token, Intent service, boolean doRebind) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(service, 0);
                    _data.writeBoolean(doRebind);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessImportant(IBinder token, int pid, boolean isForeground, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(pid);
                    _data.writeBoolean(isForeground);
                    _data.writeString(reason);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setServiceForeground(ComponentName className, IBinder token, int id, Notification notification, int flags, int foregroundServiceType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    _data.writeInt(id);
                    _data.writeTypedObject(notification, 0);
                    _data.writeInt(flags);
                    _data.writeInt(foregroundServiceType);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getForegroundServiceType(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean moveActivityTaskToBack(IBinder token, boolean nonRoot) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeBoolean(nonRoot);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMemoryInfo(ActivityManager.MemoryInfo outInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outInfo.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.ProcessErrorStateInfo> getProcessesInErrorState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.ProcessErrorStateInfo> _result = _reply.createTypedArrayList(ActivityManager.ProcessErrorStateInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean clearApplicationUserData(String packageName, boolean keepState, IPackageDataObserver observer, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(keepState);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(userId);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopAppForUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean registerForegroundServiceObserver(IForegroundServiceObserver callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackage(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackageEvenWhenStopping(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean killPids(int[] pids, String reason, boolean secure) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    _data.writeBoolean(secure);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningServiceInfo> getServices(int maxNum, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeInt(flags);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningServiceInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningServiceInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityManager.RunningAppProcessInfo> _result = _reply.createTypedArrayList(ActivityManager.RunningAppProcessInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IBinder peekService(Intent service, String resolvedType, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(service, 0);
                    _data.writeString(resolvedType);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean profileControl(String process, int userId, boolean start, ProfilerInfo profilerInfo, int profileType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeBoolean(start);
                    _data.writeTypedObject(profilerInfo, 0);
                    _data.writeInt(profileType);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean shutdown(int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(timeout);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopAppSwitches() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resumeAppSwitches() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean bindBackupAgent(String packageName, int backupRestoreMode, int targetUserId, int backupDestination) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(backupRestoreMode);
                    _data.writeInt(targetUserId);
                    _data.writeInt(backupDestination);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void backupAgentCreated(String packageName, IBinder agent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStrongBinder(agent);
                    _data.writeInt(userId);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unbindBackupAgent(ApplicationInfo appInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(appInfo, 0);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int handleIncomingUser(int callingPid, int callingUid, int userId, boolean allowAll, boolean requireFull, String name, String callerPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeInt(callingUid);
                    _data.writeInt(userId);
                    _data.writeBoolean(allowAll);
                    _data.writeBoolean(requireFull);
                    _data.writeString(name);
                    _data.writeString(callerPackage);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addPackageDependency(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killApplication(String pkg, int appId, int userId, String reason, int exitInfoReason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    _data.writeInt(exitInfoReason);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void closeSystemDialogs(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    Debug.MemoryInfo[] _result = (Debug.MemoryInfo[]) _reply.createTypedArray(Debug.MemoryInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killApplicationProcess(String processName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(processName);
                    _data.writeInt(uid);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean handleApplicationWtf(IBinder app, String tag, boolean system, ApplicationErrorReport.ParcelableCrashInfo crashInfo, int immediateCallerPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeString(tag);
                    _data.writeBoolean(system);
                    _data.writeTypedObject(crashInfo, 0);
                    _data.writeInt(immediateCallerPid);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killBackgroundProcesses(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUserAMonkey() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ApplicationInfo> getRunningExternalApplications() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    List<ApplicationInfo> _result = _reply.createTypedArrayList(ApplicationInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void finishHeavyWeightApp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void handleApplicationStrictModeViolation(IBinder app, int penaltyMask, StrictMode.ViolationInfo crashInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(app);
                    _data.writeInt(penaltyMask);
                    _data.writeTypedObject(crashInfo, 0);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerStrictModeCallback(IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isTopActivityImmersive() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void crashApplicationWithType(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(initialPid);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(message);
                    _data.writeBoolean(force);
                    _data.writeInt(exceptionTypeId);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void crashApplicationWithTypeWithExtras(int uid, int initialPid, String packageName, int userId, String message, boolean force, int exceptionTypeId, Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(initialPid);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(message);
                    _data.writeBoolean(force);
                    _data.writeInt(exceptionTypeId);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMimeTypeFilterAsync(Uri uri, int userId, RemoteCallback resultCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(resultCallback, 0);
                    this.mRemote.transact(112, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean dumpHeap(String process, int userId, boolean managed, boolean mallocInfo, boolean runGc, String dumpBitmaps, String path, ParcelFileDescriptor fd, RemoteCallback finishCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeBoolean(managed);
                    _data.writeBoolean(mallocInfo);
                    _data.writeBoolean(runGc);
                    _data.writeString(dumpBitmaps);
                    _data.writeString(path);
                    _data.writeTypedObject(fd, 0);
                    _data.writeTypedObject(finishCallback, 0);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUserRunning(int userid, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeInt(flags);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setPackageScreenCompatMode(String packageName, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(mode);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean switchUser(int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getSwitchingFromUserMessage() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getSwitchingToUserMessage() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setStopUserOnSwitch(int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(value);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean removeTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerProcessObserver(IProcessObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterProcessObserver(IProcessObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isIntentSenderTargetedToPackage(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updatePersistentConfiguration(Configuration values) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updatePersistentConfigurationWithAttribution(Configuration values, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(values, 0);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public long[] getProcessPss(int[] pids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    long[] _result = _reply.createLongArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void showBootMessage(CharSequence msg, boolean always) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (msg != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(msg, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeBoolean(always);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killAllBackgroundProcesses() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ContentProviderHolder getContentProviderExternal(String name, int userId, IBinder token, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(userId);
                    _data.writeStrongBinder(token);
                    _data.writeString(tag);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    ContentProviderHolder _result = (ContentProviderHolder) _reply.readTypedObject(ContentProviderHolder.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProviderExternal(String name, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeContentProviderExternalAsUser(String name, IBinder token, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStrongBinder(token);
                    _data.writeInt(userId);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void getMyMemoryState(ActivityManager.RunningAppProcessInfo outInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outInfo.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean killProcessesBelowForeground(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public UserInfo getCurrentUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getCurrentUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getLaunchedFromUid(IBinder activityToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unstableProviderDied(IBinder connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isIntentSenderAnActivity(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityAsUser(IApplicationThread caller, String callingPackage, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(callingPackage);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeTypedObject(intent, 0);
                } catch (Throwable th3) {
                    th = th3;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeString(resolvedType);
                    try {
                        _data.writeStrongBinder(resultTo);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resultWho);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(requestCode);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(flags);
                    try {
                        _data.writeTypedObject(profilerInfo, 0);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(options, 0);
                        try {
                            _data.writeInt(userId);
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        this.mRemote.transact(139, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public int startActivityAsUserWithFeature(IApplicationThread caller, String callingPackage, String callingFeatureId, Intent intent, String resolvedType, IBinder resultTo, String resultWho, int requestCode, int flags, ProfilerInfo profilerInfo, Bundle options, int userId) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(callingPackage);
                    try {
                        _data.writeString(callingFeatureId);
                    } catch (Throwable th) {
                        th = th;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(intent, 0);
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(resolvedType);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    _data.writeStrongBinder(resultTo);
                    try {
                        _data.writeString(resultWho);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(requestCode);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(flags);
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeTypedObject(profilerInfo, 0);
                    try {
                        _data.writeTypedObject(options, 0);
                        try {
                            _data.writeInt(userId);
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        this.mRemote.transact(140, _data, _reply, 0);
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.IActivityManager
            public int stopUser(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeBoolean(stopProfileRegardlessOfParent);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserWithCallback(int userid, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserExceptCertainProfiles(int userid, boolean stopProfileRegardlessOfParent, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeBoolean(stopProfileRegardlessOfParent);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int stopUserWithDelayedLocking(int userid, IStopUserCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUserSwitchObserver(IUserSwitchObserver observer, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeString(name);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUserSwitchObserver(IUserSwitchObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getRunningUserIds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestSystemServerHeapDump() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReport(int bugreportType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(bugreportType);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReportWithDescription(String shareTitle, String shareDescription, int bugreportType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    _data.writeInt(bugreportType);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestTelephonyBugReport(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestWifiBugReport(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestInteractiveBugReportWithDescription(String shareTitle, String shareDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(shareTitle);
                    _data.writeString(shareDescription);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestInteractiveBugReport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestBugReportWithExtraAttachment(Uri extraAttachment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(extraAttachment, 0);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestFullBugReport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestRemoteBugReport(long nonce) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(nonce);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean launchBugReportHandlerApp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<String> getBugreportWhitelistedPackages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Intent getIntentForIntentSender(IIntentSender sender) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    Intent _result = (Intent) _reply.readTypedObject(Intent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getLaunchedFromPackage(IBinder activityToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killUid(int appId, int userId, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setUserIsMonkey(boolean monkey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(monkey);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void hang(IBinder who, boolean allowRestart) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(who);
                    _data.writeBoolean(allowRestart);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfos() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    List<ActivityTaskManager.RootTaskInfo> _result = _reply.createTypedArrayList(ActivityTaskManager.RootTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void moveTaskToRootTask(int taskId, int rootTaskId, boolean toTop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(rootTaskId);
                    _data.writeBoolean(toTop);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setFocusedRootTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ActivityTaskManager.RootTaskInfo getFocusedRootTaskInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    ActivityTaskManager.RootTaskInfo _result = (ActivityTaskManager.RootTaskInfo) _reply.readTypedObject(ActivityTaskManager.RootTaskInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void restart() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void performIdleMaintenance() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void appNotRespondingViaProvider(IBinder connection) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(connection);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Rect getTaskBounds(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setProcessMemoryTrimLevel(String process, int userId, int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(process);
                    _data.writeInt(userId);
                    _data.writeInt(level);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getTagForIntentSender(IIntentSender sender, String prefix) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeString(prefix);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackground(int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    this.mRemote.transact(175, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isInLockTaskMode() throws RemoteException {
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

            @Override // android.app.IActivityManager
            public int startActivityFromRecents(int taskId, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startSystemLockTaskMode(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isTopOfTask(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void bootAnimationComplete() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setThemeOverlayReady(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(181, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerTaskStackListener(ITaskStackListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterTaskStackListener(ITaskStackListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyCleartextNetwork(int uid, byte[] firstPacket) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeByteArray(firstPacket);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setTaskResizeable(int taskId, int resizeableMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(resizeableMode);
                    this.mRemote.transact(185, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resizeTask(int taskId, Rect bounds, int resizeMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bounds, 0);
                    _data.writeInt(resizeMode);
                    this.mRemote.transact(186, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getLockTaskModeState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDumpHeapDebugLimit(String processName, int uid, long maxMemSize, String reportPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(processName);
                    _data.writeInt(uid);
                    _data.writeLong(maxMemSize);
                    _data.writeString(reportPackage);
                    this.mRemote.transact(188, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void dumpHeapFinished(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateLockTaskPackages(int userId, String[] packages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeStringArray(packages);
                    this.mRemote.transact(190, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAlarmStart(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(tag);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAlarmFinish(IIntentSender sender, WorkSource workSource, int sourceUid, String tag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeInt(sourceUid);
                    _data.writeString(tag);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getPackageProcessState(String packageName, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startBinderTracking() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopBinderTrackingAndDump(ParcelFileDescriptor fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(fd, 0);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void suppressResizeConfigChanges(boolean suppress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(suppress);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unlockUser(int userid, byte[] token, byte[] secret, IProgressListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeByteArray(token);
                    _data.writeByteArray(secret);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean unlockUser2(int userId, IProgressListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(198, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killPackageDependents(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(199, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void makePackageIdle(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(200, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDeterministicUidIdle(boolean deterministic) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(deterministic);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getMemoryTrimLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isVrModePackageEnabled(ComponentName packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(packageName, 0);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyLockedProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startConfirmDeviceCredentialIntent(Intent intent, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(205, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void sendIdleJobTrigger() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(206, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int sendIntentSender(IApplicationThread caller, IIntentSender target, IBinder whitelistToken, int code, Intent intent, String resolvedType, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeStrongInterface(target);
                    _data.writeStrongBinder(whitelistToken);
                    _data.writeInt(code);
                    _data.writeTypedObject(intent, 0);
                    _data.writeString(resolvedType);
                    _data.writeStrongInterface(finishedReceiver);
                    _data.writeString(requiredPermission);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(207, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isBackgroundRestricted(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setRenderThread(int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(tid);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setHasTopUi(boolean hasTopUi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(hasTopUi);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void cancelTaskWindowTransition(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void scheduleApplicationInfoChanged(List<String> packageNames, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(packageNames);
                    _data.writeInt(userId);
                    this.mRemote.transact(212, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setPersistentVrThread(int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(tid);
                    this.mRemote.transact(213, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForNetworkStateUpdate(long procStateSeq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(procStateSeq);
                    this.mRemote.transact(214, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void backgroundAllowlistUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(215, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<String> getDoubleInstanceConfig(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(216, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setDoubleInstanceConfig(boolean enabled, Map map) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeMap(map);
                    this.mRemote.transact(217, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackgroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(218, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void startDelegateShellPermissionIdentity(int uid, String[] permissions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeStringArray(permissions);
                    this.mRemote.transact(219, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void stopDelegateShellPermissionIdentity() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(220, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public List<String> getDelegatedShellPermissions() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(221, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParcelFileDescriptor getLifeMonitor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(222, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInForegroundWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(223, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void appNotResponding(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice<ApplicationStartInfo> getHistoricalProcessStartReasons(String packageName, int maxNum, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(maxNum);
                    _data.writeInt(userId);
                    this.mRemote.transact(225, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<ApplicationStartInfo> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(userId);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeApplicationStartInfoCompleteListener(IApplicationStartInfoCompleteListener listener, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(userId);
                    this.mRemote.transact(227, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addStartInfoTimestamp(int key, long timestampNs, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeLong(timestampNs);
                    _data.writeInt(userId);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void reportStartInfoViewTimestamps(long renderThreadDrawStartTimeNs, long framePresentedTimeNs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(renderThreadDrawStartTimeNs);
                    _data.writeLong(framePresentedTimeNs);
                    this.mRemote.transact(229, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice<ApplicationExitInfo> getHistoricalProcessExitReasons(String packageName, int pid, int maxNum, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(pid);
                    _data.writeInt(maxNum);
                    _data.writeInt(userId);
                    this.mRemote.transact(230, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice<ApplicationExitInfo> _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killProcessesWhenImperceptible(int[] pids, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    this.mRemote.transact(231, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setActivityLocusContext(ComponentName activity, LocusId locusId, IBinder appToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(activity, 0);
                    _data.writeTypedObject(locusId, 0);
                    _data.writeStrongBinder(appToken);
                    this.mRemote.transact(232, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessStateSummary(byte[] state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByteArray(state);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerActivityObserverCompat(IActivityObserverCompat observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(234, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterActivityObserverCompat(IActivityObserverCompat observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(235, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean analyzeActivity(ComponentName component, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(component, 0);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(236, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isAppFreezerSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(237, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isAppFreezerEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(238, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killUidForPermissionChange(int appId, int userId, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(appId);
                    _data.writeInt(userId);
                    _data.writeString(reason);
                    this.mRemote.transact(239, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void resetAppErrors() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(240, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean enableAppFreezer(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(241, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean enableFgsNotificationRateLimit(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void holdLock(IBinder token, int durationMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(durationMs);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean stopProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(245, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public ParceledListSlice queryIntentComponentsForIntentSender(IIntentSender sender, int matchFlags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(sender);
                    _data.writeInt(matchFlags);
                    this.mRemote.transact(246, _data, _reply, 0);
                    _reply.readException();
                    ParceledListSlice _result = (ParceledListSlice) _reply.readTypedObject(ParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getUidProcessCapabilities(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(247, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForBroadcastIdle() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(248, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void waitForBroadcastBarrier() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(249, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeRecentTasksDontKillApp(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(250, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceDelayBroadcastDelivery(String targetPackage, long delayedDurationMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(targetPackage);
                    _data.writeLong(delayedDurationMs);
                    this.mRemote.transact(251, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isProcessFrozen(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(252, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackageWithoutCancelNotification(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(253, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getBackgroundRestrictionExemptionReason(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(254, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startUserInBackgroundVisibleOnDisplay(int userid, int displayId, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeInt(displayId);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(255, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean startProfileWithListener(int userid, IProgressListener unlockProgressListener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    _data.writeStrongInterface(unlockProgressListener);
                    this.mRemote.transact(256, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int restartUserInBackground(int userId, int userStartMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeInt(userStartMode);
                    this.mRemote.transact(257, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getDisplayIdsForStartingVisibleBackgroundUsers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(258, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean shouldServiceTimeOut(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(259, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean hasServiceTimeLimitExceeded(ComponentName className, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(className, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(260, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(261, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterUidFrozenStateChangedCallback(IUidFrozenStateChangedCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(262, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getUidFrozenState(int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(263, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean switchUserWithNoDialog(int userid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userid);
                    this.mRemote.transact(264, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int checkPermissionForDevice(String permission, int pid, int uid, int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(265, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void frozenBinderTransactionDetected(int debugPid, int code, int flags, int err) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(debugPid);
                    _data.writeInt(code);
                    _data.writeInt(flags);
                    _data.writeInt(err);
                    this.mRemote.transact(266, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getBindingUidProcessState(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(267, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public long getUidLastIdleElapsedTime(int uid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(268, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void addOverridePermissionState(int originatingUid, int uid, String permission, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    _data.writeString(permission);
                    _data.writeInt(result);
                    this.mRemote.transact(269, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeOverridePermissionState(int originatingUid, int uid, String permission) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    _data.writeString(permission);
                    this.mRemote.transact(270, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void clearOverridePermissionStates(int originatingUid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    _data.writeInt(uid);
                    this.mRemote.transact(271, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void clearAllOverridePermissionStates(int originatingUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(originatingUid);
                    this.mRemote.transact(272, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void noteAppRestrictionEnabled(String packageName, int uid, int restrictionType, boolean enabled, int reason, String subReason, int source, long threshold) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(restrictionType);
                    _data.writeBoolean(enabled);
                    _data.writeInt(reason);
                    _data.writeString(subReason);
                    _data.writeInt(source);
                    _data.writeLong(threshold);
                    this.mRemote.transact(273, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAalMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(274, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAalEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(275, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerVivoProcessObserver(IVivoProcessObserver observer, int Type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(Type);
                    this.mRemote.transact(276, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerVivoProcessObserverWithPkg(IVivoProcessObserver observer, int Type, String[] pkgs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(Type);
                    _data.writeStringArray(pkgs);
                    this.mRemote.transact(277, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void unregisterVivoProcessObserver(IVivoProcessObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(278, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean removeTaskIfKillNeeded(int taskId, boolean killProcess) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(killProcess);
                    this.mRemote.transact(279, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setVivoActivityController(IVivoActivityController watcher, boolean imAMonkey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    _data.writeBoolean(imAMonkey);
                    this.mRemote.transact(280, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isVivoFreeformEnabledApp(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(281, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getProcNameByPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(282, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String getPkgNameByPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(283, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public String[] getPkgNamesByPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(284, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void reportBinderStatsData(List<ActivityManager.BinderTransactRecord> data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(data, 0);
                    this.mRemote.transact(285, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void killPackage(String packageName, boolean removeActivity, boolean cancelNotification, String reason, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(removeActivity);
                    _data.writeBoolean(cancelNotification);
                    _data.writeString(reason);
                    _data.writeInt(userId);
                    this.mRemote.transact(286, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void captureActivityForColdStart(String packageName, String className) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(className);
                    this.mRemote.transact(287, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removeCaptureDataForColdStart(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(288, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void captureActivityTabForColdStart(String packageName, String className, int tabId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(className);
                    _data.writeInt(tabId);
                    this.mRemote.transact(289, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setColdStartCurrentTab(String packageName, String className, int currentTabIndex) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(className);
                    _data.writeInt(currentTabIndex);
                    this.mRemote.transact(290, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean ifPackageHasPic(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(291, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestFrozen(String packageName, boolean isFrozen) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(isFrozen);
                    this.mRemote.transact(292, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestFrozenFlag(String packageName, boolean isFrozen, int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(isFrozen);
                    _data.writeInt(flag);
                    this.mRemote.transact(293, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void requestFrozenFlagAsUser(String packageName, boolean isFrozen, int flag, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(isFrozen);
                    _data.writeInt(flag);
                    _data.writeInt(userId);
                    this.mRemote.transact(294, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setFrozenEnable(boolean frozenEnable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(frozenEnable);
                    this.mRemote.transact(295, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isFrozenEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(296, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setVmrEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(297, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isKeepFrozen(IApplicationThread caller, String packageName, int userId, int type, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(caller);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(type);
                    _data.writeString(reason);
                    this.mRemote.transact(298, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void isKeepFrozenInput(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(299, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isFrozenPackage(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(300, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isFrozenPackageWithUid(String packageName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    this.mRemote.transact(301, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isFrozenPackageByLong(String packageName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    this.mRemote.transact(302, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setFrozenFeature(String feature, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(feature);
                    _data.writeString(value);
                    this.mRemote.transact(303, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setCallerWhiteList(List<String> pkgNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    this.mRemote.transact(304, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setBeCalledWhiteList(List<String> pkgNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    this.mRemote.transact(305, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setInterfaceWhiteList(List<String> pkgNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    this.mRemote.transact(306, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setFrozenPkgBlacklist(List<String> pkgNames, int len, int add, int fromWhich) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    _data.writeInt(len);
                    _data.writeInt(add);
                    _data.writeInt(fromWhich);
                    this.mRemote.transact(307, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setQuickFrozenEnable(boolean frozenEnable, long downloadThd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(frozenEnable);
                    _data.writeLong(downloadThd);
                    this.mRemote.transact(308, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyQuickFrozenPause(boolean pause) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(pause);
                    this.mRemote.transact(309, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyUnFreezePerSupport(String type, boolean pause) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(type);
                    _data.writeBoolean(pause);
                    this.mRemote.transact(310, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setKeepUnfreezeApp(String callingPkgName, String unFreezePkgName, int unFreezeUid, boolean start) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkgName);
                    _data.writeString(unFreezePkgName);
                    _data.writeInt(unFreezeUid);
                    _data.writeBoolean(start);
                    this.mRemote.transact(311, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setFrozenPkgWhitelist(List<String> pkgNames, int len, int add, int fromWhich) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStringList(pkgNames);
                    _data.writeInt(len);
                    _data.writeInt(add);
                    _data.writeInt(fromWhich);
                    this.mRemote.transact(312, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean setPackageList(String type, Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(type);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(313, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean vPushLongLinkStateChanged(Bundle data, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
                    _data.writeInt(type);
                    this.mRemote.transact(314, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void registerCallbackForFrozen(IRemoteCallback callback, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(type);
                    this.mRemote.transact(315, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyIMFrozenSupport(boolean support) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(support);
                    this.mRemote.transact(316, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyIMFrozenAlarmSupport(boolean support) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(support);
                    this.mRemote.transact(317, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateUiSpecialList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(318, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyMuteCheckSupport(boolean support) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(support);
                    this.mRemote.transact(319, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setAospFrozenEnable(boolean support) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(support);
                    this.mRemote.transact(320, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setRmsDumpState(int state, int uid, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    this.mRemote.transact(321, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean reportEventToFrozen(int eventType, Bundle message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeTypedObject(message, 0);
                    this.mRemote.transact(322, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyRelaunchForMultiLands() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(323, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Map getMultiLandsApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(324, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void changeMultiLandsAppEnable(String packageName, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(325, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyScrollStatus(int status, int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(status);
                    _data.writeInt(timeout);
                    this.mRemote.transact(326, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void updateAnimationStatus(String procName, int uid, int pid, String reason, boolean start) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(procName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeString(reason);
                    _data.writeBoolean(start);
                    this.mRemote.transact(327, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyCameraScene(String sceneName, String pkgName, int sceneType, int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(sceneName);
                    _data.writeString(pkgName);
                    _data.writeInt(sceneType);
                    _data.writeInt(timeout);
                    this.mRemote.transact(328, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyGameHangUpStatus(int state, int uid, int pid, boolean start) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeBoolean(start);
                    this.mRemote.transact(329, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void notifyWechatScanCrash(String crashInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(crashInfo);
                    this.mRemote.transact(330, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setScanValue(int sceneId, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sceneId);
                    _data.writeInt(mode);
                    this.mRemote.transact(331, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public Map getMultiLandsAppsForVirtual(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(332, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void changeMultiLandsAppEnableForVirtual(String packageName, boolean enable, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(enable);
                    _data.writeInt(displayId);
                    this.mRemote.transact(333, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void changeMLAppEnableWithBundleForVirtual(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(334, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void adjustVirtualDeviceForPosition(String layoutDirection, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(layoutDirection);
                    _data.writeInt(displayId);
                    this.mRemote.transact(335, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int initOverrideConfigsFromVirtualModule(int displayId, Map<String, Bundle> overrideConfig, String localAppListString) throws RemoteException {
                final Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    if (overrideConfig == null) {
                        _data.writeInt(-1);
                    } else {
                        _data.writeInt(overrideConfig.size());
                        overrideConfig.forEach(new BiConsumer() { // from class: android.app.IActivityManager$Stub$Proxy$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IActivityManager.Stub.Proxy.lambda$initOverrideConfigsFromVirtualModule$0(_data, (String) obj, (Bundle) obj2);
                            }
                        });
                    }
                    _data.writeString(localAppListString);
                    this.mRemote.transact(336, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            static /* synthetic */ void lambda$initOverrideConfigsFromVirtualModule$0(Parcel _data, String k, Bundle v) {
                _data.writeString(k);
                _data.writeTypedObject(v, 0);
            }

            @Override // android.app.IActivityManager
            public void notifyRestoreCompleteForMultiLands() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(337, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean enableVivoOccludeKeyguardPackage(IBinder token, String packageName, IVivoKeyguardOccludeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(packageName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(338, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean disableVivoOccludeKeyguardPackage(IBinder token, String packageName, IVivoKeyguardOccludeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(packageName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(339, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setSafeModeVisiblity(boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(340, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void reportProcessKillSelfIfNeeded(int killerUid, int killerPid, int killedPid, int exitCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(killerUid);
                    _data.writeInt(killerPid);
                    _data.writeInt(killedPid);
                    _data.writeInt(exitCode);
                    this.mRemote.transact(341, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void boostForImportantThread(int tid, boolean setSvp, int svpFunc, boolean setFifo, boolean setAffinity, int coreBegin, int coreEnd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(tid);
                    _data.writeBoolean(setSvp);
                    _data.writeInt(svpFunc);
                    _data.writeBoolean(setFifo);
                    _data.writeBoolean(setAffinity);
                    _data.writeInt(coreBegin);
                    _data.writeInt(coreEnd);
                    this.mRemote.transact(342, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void captureActivityForColdStartMayReplace(String packageName, String className, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(className);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(343, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setGameModeController(IGameModeController watcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(watcher);
                    this.mRemote.transact(344, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void forceStopPackageWithMode(String packageName, int userId, int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(flag);
                    this.mRemote.transact(345, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getPidByPkgName(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(346, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int getUidByPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(347, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isUidAlive(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(348, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean removeRecentForTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(349, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public long getLastSimulateClickTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(350, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public IDynamicDebugController getDynamicDebugController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(351, _data, _reply, 0);
                    _reply.readException();
                    IDynamicDebugController _result = IDynamicDebugController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessProtectArea(String appName, int minAdj, int maxAdj, int protectLevel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeInt(minAdj);
                    _data.writeInt(maxAdj);
                    _data.writeInt(protectLevel);
                    this.mRemote.transact(352, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessProtectStatusByPid(int pid, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(status);
                    this.mRemote.transact(353, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void setProcessProtectStatusByProcName(String appName, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeInt(status);
                    this.mRemote.transact(354, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void savePreloadDrawableIdIfNeeded(int drawableId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(drawableId);
                    _data.writeString(packageName);
                    this.mRemote.transact(355, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public int[] getPreloadDrawableIds(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(356, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public boolean isAppInColdStarting(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(357, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IActivityManager
            public void removePreloadDrawableId(int drawableId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(drawableId);
                    _data.writeString(packageName);
                    this.mRemote.transact(358, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        private boolean onTransact$registerUidObserver$(Parcel data, Parcel reply) throws RemoteException {
            IUidObserver _arg0 = IUidObserver.Stub.asInterface(data.readStrongBinder());
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            registerUidObserver(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$registerUidObserverForUids$(Parcel data, Parcel reply) throws RemoteException {
            IUidObserver _arg0 = IUidObserver.Stub.asInterface(data.readStrongBinder());
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            int[] _arg4 = data.createIntArray();
            data.enforceNoDataAvail();
            IBinder _result = registerUidObserverForUids(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeStrongBinder(_result);
            return true;
        }

        private boolean onTransact$logFgsApiStateChanged$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            logFgsApiStateChanged(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$startActivity$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg3 = data.readString();
            IBinder _arg4 = data.readStrongBinder();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            int _arg7 = data.readInt();
            ProfilerInfo _arg8 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
            Bundle _arg9 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            int _result = startActivity(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$startActivityWithFeature$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            Intent _arg3 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg4 = data.readString();
            IBinder _arg5 = data.readStrongBinder();
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            int _arg8 = data.readInt();
            ProfilerInfo _arg9 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
            Bundle _arg10 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            int _result = startActivityWithFeature(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$finishActivity$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            int _arg1 = data.readInt();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = finishActivity(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$registerReceiver$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            IIntentReceiver _arg2 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
            IntentFilter _arg3 = (IntentFilter) data.readTypedObject(IntentFilter.CREATOR);
            String _arg4 = data.readString();
            int _arg5 = data.readInt();
            int _arg6 = data.readInt();
            data.enforceNoDataAvail();
            Intent _result = registerReceiver(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$registerReceiverWithFeature$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            String _arg3 = data.readString();
            IIntentReceiver _arg4 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
            IntentFilter _arg5 = (IntentFilter) data.readTypedObject(IntentFilter.CREATOR);
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            int _arg8 = data.readInt();
            data.enforceNoDataAvail();
            Intent _result = registerReceiverWithFeature(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$broadcastIntent$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            Intent _arg1 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg2 = data.readString();
            IIntentReceiver _arg3 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
            int _arg4 = data.readInt();
            String _arg5 = data.readString();
            Bundle _arg6 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            String[] _arg7 = data.createStringArray();
            int _arg8 = data.readInt();
            Bundle _arg9 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            boolean _arg10 = data.readBoolean();
            boolean _arg11 = data.readBoolean();
            int _arg12 = data.readInt();
            data.enforceNoDataAvail();
            int _result = broadcastIntent(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10, _arg11, _arg12);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$broadcastIntentWithFeature$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg3 = data.readString();
            IIntentReceiver _arg4 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
            int _arg5 = data.readInt();
            String _arg6 = data.readString();
            Bundle _arg7 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            String[] _arg8 = data.createStringArray();
            String[] _arg9 = data.createStringArray();
            String[] _arg10 = data.createStringArray();
            int _arg11 = data.readInt();
            Bundle _arg12 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            boolean _arg13 = data.readBoolean();
            boolean _arg14 = data.readBoolean();
            int _arg15 = data.readInt();
            data.enforceNoDataAvail();
            int _result = broadcastIntentWithFeature(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10, _arg11, _arg12, _arg13, _arg14, _arg15);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$finishReceiver$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            boolean _arg4 = data.readBoolean();
            int _arg5 = data.readInt();
            data.enforceNoDataAvail();
            finishReceiver(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
            return true;
        }

        private boolean onTransact$moveTaskToFront$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            Bundle _arg4 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            moveTaskToFront(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getContentProvider$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            boolean _arg4 = data.readBoolean();
            data.enforceNoDataAvail();
            ContentProviderHolder _result = getContentProvider(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$startService$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            Intent _arg1 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg2 = data.readString();
            boolean _arg3 = data.readBoolean();
            String _arg4 = data.readString();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            data.enforceNoDataAvail();
            ComponentName _result = startService(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$stopService$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            Intent _arg1 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            int _result = stopService(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$bindService$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            IBinder _arg1 = data.readStrongBinder();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg3 = data.readString();
            IServiceConnection _arg4 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
            long _arg5 = data.readLong();
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            data.enforceNoDataAvail();
            int _result = bindService(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$bindServiceInstance$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            IBinder _arg1 = data.readStrongBinder();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg3 = data.readString();
            IServiceConnection _arg4 = IServiceConnection.Stub.asInterface(data.readStrongBinder());
            long _arg5 = data.readLong();
            String _arg6 = data.readString();
            String _arg7 = data.readString();
            int _arg8 = data.readInt();
            data.enforceNoDataAvail();
            int _result = bindServiceInstance(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$startInstrumentation$(Parcel data, Parcel reply) throws RemoteException {
            ComponentName _arg0 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            IInstrumentationWatcher _arg4 = IInstrumentationWatcher.Stub.asInterface(data.readStrongBinder());
            IUiAutomationConnection _arg5 = IUiAutomationConnection.Stub.asInterface(data.readStrongBinder());
            int _arg6 = data.readInt();
            String _arg7 = data.readString();
            data.enforceNoDataAvail();
            boolean _result = startInstrumentation(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$checkUriPermission$(Parcel data, Parcel reply) throws RemoteException {
            Uri _arg0 = (Uri) data.readTypedObject(Uri.CREATOR);
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            int _arg4 = data.readInt();
            IBinder _arg5 = data.readStrongBinder();
            data.enforceNoDataAvail();
            int _result = checkUriPermission(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$checkContentUriPermissionFull$(Parcel data, Parcel reply) throws RemoteException {
            Uri _arg0 = (Uri) data.readTypedObject(Uri.CREATOR);
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            int _result = checkContentUriPermissionFull(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$checkUriPermissions$(Parcel data, Parcel reply) throws RemoteException {
            List<Uri> _arg0 = data.createTypedArrayList(Uri.CREATOR);
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            int _arg4 = data.readInt();
            IBinder _arg5 = data.readStrongBinder();
            data.enforceNoDataAvail();
            int[] _result = checkUriPermissions(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
            reply.writeNoException();
            reply.writeIntArray(_result);
            return true;
        }

        private boolean onTransact$grantUriPermission$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            Uri _arg2 = (Uri) data.readTypedObject(Uri.CREATOR);
            int _arg3 = data.readInt();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            grantUriPermission(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$revokeUriPermission$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            Uri _arg2 = (Uri) data.readTypedObject(Uri.CREATOR);
            int _arg3 = data.readInt();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            revokeUriPermission(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$serviceDoneExecuting$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            Intent _arg4 = (Intent) data.readTypedObject(Intent.CREATOR);
            data.enforceNoDataAvail();
            serviceDoneExecuting(_arg0, _arg1, _arg2, _arg3, _arg4);
            return true;
        }

        private boolean onTransact$getIntentSender$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            String _arg1 = data.readString();
            IBinder _arg2 = data.readStrongBinder();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            Intent[] _arg5 = (Intent[]) data.createTypedArray(Intent.CREATOR);
            String[] _arg6 = data.createStringArray();
            int _arg7 = data.readInt();
            Bundle _arg8 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            int _arg9 = data.readInt();
            data.enforceNoDataAvail();
            IIntentSender _result = getIntentSender(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9);
            reply.writeNoException();
            reply.writeStrongInterface(_result);
            return true;
        }

        private boolean onTransact$getIntentSenderWithFeature$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            IBinder _arg3 = data.readStrongBinder();
            String _arg4 = data.readString();
            int _arg5 = data.readInt();
            Intent[] _arg6 = (Intent[]) data.createTypedArray(Intent.CREATOR);
            String[] _arg7 = data.createStringArray();
            int _arg8 = data.readInt();
            Bundle _arg9 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            int _arg10 = data.readInt();
            data.enforceNoDataAvail();
            IIntentSender _result = getIntentSenderWithFeature(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10);
            reply.writeNoException();
            reply.writeStrongInterface(_result);
            return true;
        }

        private boolean onTransact$noteWakeupAlarm$(Parcel data, Parcel reply) throws RemoteException {
            IIntentSender _arg0 = IIntentSender.Stub.asInterface(data.readStrongBinder());
            WorkSource _arg1 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            noteWakeupAlarm(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setProcessImportant$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            int _arg1 = data.readInt();
            boolean _arg2 = data.readBoolean();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            setProcessImportant(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setServiceForeground$(Parcel data, Parcel reply) throws RemoteException {
            ComponentName _arg0 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
            IBinder _arg1 = data.readStrongBinder();
            int _arg2 = data.readInt();
            Notification _arg3 = (Notification) data.readTypedObject(Notification.CREATOR);
            int _arg4 = data.readInt();
            int _arg5 = data.readInt();
            data.enforceNoDataAvail();
            setServiceForeground(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$clearApplicationUserData$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            boolean _arg1 = data.readBoolean();
            IPackageDataObserver _arg2 = IPackageDataObserver.Stub.asInterface(data.readStrongBinder());
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = clearApplicationUserData(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$profileControl$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            boolean _arg2 = data.readBoolean();
            ProfilerInfo _arg3 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = profileControl(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$bindBackupAgent$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = bindBackupAgent(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$handleIncomingUser$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            boolean _arg4 = data.readBoolean();
            String _arg5 = data.readString();
            String _arg6 = data.readString();
            data.enforceNoDataAvail();
            int _result = handleIncomingUser(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$killApplication$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            killApplication(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$handleApplicationWtf$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            String _arg1 = data.readString();
            boolean _arg2 = data.readBoolean();
            ApplicationErrorReport.ParcelableCrashInfo _arg3 = (ApplicationErrorReport.ParcelableCrashInfo) data.readTypedObject(ApplicationErrorReport.ParcelableCrashInfo.CREATOR);
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = handleApplicationWtf(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$crashApplicationWithType$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            String _arg4 = data.readString();
            boolean _arg5 = data.readBoolean();
            int _arg6 = data.readInt();
            data.enforceNoDataAvail();
            crashApplicationWithType(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$crashApplicationWithTypeWithExtras$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            String _arg4 = data.readString();
            boolean _arg5 = data.readBoolean();
            int _arg6 = data.readInt();
            Bundle _arg7 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            crashApplicationWithTypeWithExtras(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$dumpHeap$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            boolean _arg2 = data.readBoolean();
            boolean _arg3 = data.readBoolean();
            boolean _arg4 = data.readBoolean();
            String _arg5 = data.readString();
            String _arg6 = data.readString();
            ParcelFileDescriptor _arg7 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
            RemoteCallback _arg8 = (RemoteCallback) data.readTypedObject(RemoteCallback.CREATOR);
            data.enforceNoDataAvail();
            boolean _result = dumpHeap(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$getContentProviderExternal$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            IBinder _arg2 = data.readStrongBinder();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            ContentProviderHolder _result = getContentProviderExternal(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$startActivityAsUser$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            Intent _arg2 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg3 = data.readString();
            IBinder _arg4 = data.readStrongBinder();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            int _arg7 = data.readInt();
            ProfilerInfo _arg8 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
            Bundle _arg9 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            int _arg10 = data.readInt();
            data.enforceNoDataAvail();
            int _result = startActivityAsUser(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$startActivityAsUserWithFeature$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            Intent _arg3 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg4 = data.readString();
            IBinder _arg5 = data.readStrongBinder();
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            int _arg8 = data.readInt();
            ProfilerInfo _arg9 = (ProfilerInfo) data.readTypedObject(ProfilerInfo.CREATOR);
            Bundle _arg10 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            int _arg11 = data.readInt();
            data.enforceNoDataAvail();
            int _result = startActivityAsUserWithFeature(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10, _arg11);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$moveTaskToRootTask$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            boolean _arg2 = data.readBoolean();
            data.enforceNoDataAvail();
            moveTaskToRootTask(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setProcessMemoryTrimLevel$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = setProcessMemoryTrimLevel(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$resizeTask$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            Rect _arg1 = (Rect) data.readTypedObject(Rect.CREATOR);
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            resizeTask(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setDumpHeapDebugLimit$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            long _arg2 = data.readLong();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            setDumpHeapDebugLimit(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$noteAlarmStart$(Parcel data, Parcel reply) throws RemoteException {
            IIntentSender _arg0 = IIntentSender.Stub.asInterface(data.readStrongBinder());
            WorkSource _arg1 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            noteAlarmStart(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$noteAlarmFinish$(Parcel data, Parcel reply) throws RemoteException {
            IIntentSender _arg0 = IIntentSender.Stub.asInterface(data.readStrongBinder());
            WorkSource _arg1 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            noteAlarmFinish(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$unlockUser$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            byte[] _arg1 = data.createByteArray();
            byte[] _arg2 = data.createByteArray();
            IProgressListener _arg3 = IProgressListener.Stub.asInterface(data.readStrongBinder());
            data.enforceNoDataAvail();
            boolean _result = unlockUser(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$sendIntentSender$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            IIntentSender _arg1 = IIntentSender.Stub.asInterface(data.readStrongBinder());
            IBinder _arg2 = data.readStrongBinder();
            int _arg3 = data.readInt();
            Intent _arg4 = (Intent) data.readTypedObject(Intent.CREATOR);
            String _arg5 = data.readString();
            IIntentReceiver _arg6 = IIntentReceiver.Stub.asInterface(data.readStrongBinder());
            String _arg7 = data.readString();
            Bundle _arg8 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            int _result = sendIntentSender(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$getHistoricalProcessStartReasons$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            ParceledListSlice<ApplicationStartInfo> _result = getHistoricalProcessStartReasons(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$addStartInfoTimestamp$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            long _arg1 = data.readLong();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            addStartInfoTimestamp(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getHistoricalProcessExitReasons$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            ParceledListSlice<ApplicationExitInfo> _result = getHistoricalProcessExitReasons(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeTypedObject(_result, 1);
            return true;
        }

        private boolean onTransact$setActivityLocusContext$(Parcel data, Parcel reply) throws RemoteException {
            ComponentName _arg0 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
            LocusId _arg1 = (LocusId) data.readTypedObject(LocusId.CREATOR);
            IBinder _arg2 = data.readStrongBinder();
            data.enforceNoDataAvail();
            setActivityLocusContext(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$killUidForPermissionChange$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            killUidForPermissionChange(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$startUserInBackgroundVisibleOnDisplay$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            IProgressListener _arg2 = IProgressListener.Stub.asInterface(data.readStrongBinder());
            data.enforceNoDataAvail();
            boolean _result = startUserInBackgroundVisibleOnDisplay(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$checkPermissionForDevice$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            int _result = checkPermissionForDevice(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$frozenBinderTransactionDetected$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            frozenBinderTransactionDetected(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$addOverridePermissionState$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            addOverridePermissionState(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$removeOverridePermissionState$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            removeOverridePermissionState(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$noteAppRestrictionEnabled$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            int _arg4 = data.readInt();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            long _arg7 = data.readLong();
            data.enforceNoDataAvail();
            noteAppRestrictionEnabled(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$registerVivoProcessObserverWithPkg$(Parcel data, Parcel reply) throws RemoteException {
            IVivoProcessObserver _arg0 = IVivoProcessObserver.Stub.asInterface(data.readStrongBinder());
            int _arg1 = data.readInt();
            String[] _arg2 = data.createStringArray();
            data.enforceNoDataAvail();
            registerVivoProcessObserverWithPkg(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$killPackage$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            boolean _arg1 = data.readBoolean();
            boolean _arg2 = data.readBoolean();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            killPackage(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$captureActivityTabForColdStart$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            captureActivityTabForColdStart(_arg0, _arg1, _arg2);
            return true;
        }

        private boolean onTransact$setColdStartCurrentTab$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            setColdStartCurrentTab(_arg0, _arg1, _arg2);
            return true;
        }

        private boolean onTransact$requestFrozenFlag$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            boolean _arg1 = data.readBoolean();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            requestFrozenFlag(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$requestFrozenFlagAsUser$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            boolean _arg1 = data.readBoolean();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            requestFrozenFlagAsUser(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$isKeepFrozen$(Parcel data, Parcel reply) throws RemoteException {
            IApplicationThread _arg0 = IApplicationThread.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            boolean _result = isKeepFrozen(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$setFrozenPkgBlacklist$(Parcel data, Parcel reply) throws RemoteException {
            List<String> _arg0 = data.createStringArrayList();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = setFrozenPkgBlacklist(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$setKeepUnfreezeApp$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            data.enforceNoDataAvail();
            setKeepUnfreezeApp(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$setFrozenPkgWhitelist$(Parcel data, Parcel reply) throws RemoteException {
            List<String> _arg0 = data.createStringArrayList();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            boolean _result = setFrozenPkgWhitelist(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$setRmsDumpState$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            setRmsDumpState(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$updateAnimationStatus$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            boolean _arg4 = data.readBoolean();
            data.enforceNoDataAvail();
            updateAnimationStatus(_arg0, _arg1, _arg2, _arg3, _arg4);
            return true;
        }

        private boolean onTransact$notifyCameraScene$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            notifyCameraScene(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$notifyGameHangUpStatus$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            data.enforceNoDataAvail();
            notifyGameHangUpStatus(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$changeMultiLandsAppEnableForVirtual$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            boolean _arg1 = data.readBoolean();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            changeMultiLandsAppEnableForVirtual(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$initOverrideConfigsFromVirtualModule$(final Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int N = data.readInt();
            final Map<String, Bundle> _arg1 = N < 0 ? null : new HashMap<>();
            IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.app.IActivityManager$Stub$$ExternalSyntheticLambda0
                @Override // java.util.function.IntConsumer
                public final void accept(int i) {
                    IActivityManager.Stub.lambda$onTransact$initOverrideConfigsFromVirtualModule$$0(data, _arg1, i);
                }
            });
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            int _result = initOverrideConfigsFromVirtualModule(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        static /* synthetic */ void lambda$onTransact$initOverrideConfigsFromVirtualModule$$0(Parcel data, Map _arg1, int i) {
            String k = data.readString();
            Bundle v = (Bundle) data.readTypedObject(Bundle.CREATOR);
            _arg1.put(k, v);
        }

        private boolean onTransact$enableVivoOccludeKeyguardPackage$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            String _arg1 = data.readString();
            IVivoKeyguardOccludeCallback _arg2 = IVivoKeyguardOccludeCallback.Stub.asInterface(data.readStrongBinder());
            data.enforceNoDataAvail();
            boolean _result = enableVivoOccludeKeyguardPackage(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$disableVivoOccludeKeyguardPackage$(Parcel data, Parcel reply) throws RemoteException {
            IBinder _arg0 = data.readStrongBinder();
            String _arg1 = data.readString();
            IVivoKeyguardOccludeCallback _arg2 = IVivoKeyguardOccludeCallback.Stub.asInterface(data.readStrongBinder());
            data.enforceNoDataAvail();
            boolean _result = disableVivoOccludeKeyguardPackage(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$reportProcessKillSelfIfNeeded$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            reportProcessKillSelfIfNeeded(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$boostForImportantThread$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            boolean _arg1 = data.readBoolean();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            boolean _arg4 = data.readBoolean();
            int _arg5 = data.readInt();
            int _arg6 = data.readInt();
            data.enforceNoDataAvail();
            boostForImportantThread(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$captureActivityForColdStartMayReplace$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
            data.enforceNoDataAvail();
            captureActivityForColdStartMayReplace(_arg0, _arg1, _arg2);
            return true;
        }

        private boolean onTransact$forceStopPackageWithMode$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            forceStopPackageWithMode(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setProcessProtectArea$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            int _arg3 = data.readInt();
            data.enforceNoDataAvail();
            setProcessProtectArea(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 357;
        }
    }
}
