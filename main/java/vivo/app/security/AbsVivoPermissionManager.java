package vivo.app.security;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import com.vivo.services.security.client.IVivoPermissionCallback;
import com.vivo.services.security.client.VivoPermissionInfo;
import com.vivo.services.security.client.VivoPermissionType;
import com.vivo.services.security.client.permissionRecord.PermissionRecordInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AbsVivoPermissionManager {
    public static final String ACTION_KEY_PACKAGE = "package";
    public static final String ACTION_PACKAGE_PERMISSION_ADDED = "com.vivo.services.security.client.PACKAGE_PERMISSION_ADDED";
    public static final String ACTION_PACKAGE_PERMISSION_REMOVED = "com.vivo.services.security.client.PACKAGE_PERMISSION_REMOVED";
    public static final String ACTION_PACKAGE_PERMISSION_REPLACED = "com.vivo.services.security.client.PACKAGE_PERMISSION_REPLACED";
    public static final String CLASS_PERMISSION_MANAGER = "com.vivo.services.security.client.VivoPermissionManager";
    public static final String CLASS_PERMISSION_SERVICE = "com.vivo.services.security.server.VivoPermissionService";
    public static final int DATABASE_STATE_CREAT = 2;
    public static final int DATABASE_STATE_NORMAL = 1;
    public static final int DATABASE_STATE_UNKNOWN = 0;
    public static final int DATABASE_STATE_UPGRADE = 3;
    public static final boolean ENG;
    public static final String INTENT_KEY_ACTIVITY = "ResolvedActivityName";
    public static final String INTENT_KEY_FLAG = "ResolvedIntentFlag";
    public static final String INTENT_KEY_PACKAGE = "ResolvedPackageName";
    public static final boolean IS_LOG_CTRL_OPEN;
    public static final String KEY_VIVO_LOG_CTRL = "persist.sys.log.ctrl";
    public static final String PROP_BUILD_TYPE = SystemProperties.get("ro.build.type", "user");
    public static final String PROP_MONITOR_BUILD_IN_APPS = "persist.sys.monitor.apps";
    public static final String PROP_MONITOR_SYSTEM_APP = "persist.sys.monitor.system_app";
    public static final String PROP_MONITOR_SYSTEM_UID = "persist.sys.monitor.system_uid";
    public static final String PROP_OS_VERSION;
    public static final String VIVO_PERMISSION_SERVICE = "vivo_permission_service";
    public static final String VIVO_SENSOR_PRIVACY_SERVICE = "vivo_sensor_privacy_service";

    public abstract String checkAppFilter(int i, String str, String str2);

    public abstract boolean checkCallerMacPermission(String str);

    public abstract int checkCallingVivoBlankPermission(String str);

    public abstract boolean checkCallingVivoLANPermission(String str);

    public abstract boolean checkCallingVivoPermission(String str);

    public abstract boolean checkNewBlankPermission(String str, String str2, int i);

    public abstract int checkOnePermission(String str, String str2, int i);

    @Deprecated
    public abstract boolean checkPermission(Context context, String str);

    @Deprecated
    public abstract boolean checkPermissionExt(String str);

    public abstract boolean checkVivoPermission(String str, int i, int i2);

    public abstract int checkVivoPermissionWithCB(String str, int i, int i2, IVivoPermissionCallback iVivoPermissionCallback);

    public abstract boolean configInSA();

    public abstract int countByUid(int i, String str, long j);

    public abstract void debugPackages(String[] strArr);

    public abstract void debugPerformance(String str);

    public abstract void debugStack(String str);

    public abstract void deleteRecord(int i, String str, int i2);

    public abstract void doForClearRole(int i, String str);

    public abstract void enableNewBlankPermission(String str, String str2, boolean z, int i);

    public abstract VivoPermissionInfo getAppPermission(String str);

    public abstract VivoPermissionInfo getAppPermissionForUserId(String str, int i);

    public abstract ApplicationInfo getCallingAppInfo(Context context);

    public abstract String getCallingAppName(Context context);

    public abstract int getCallingAppPermisson(Context context, VivoPermissionType vivoPermissionType);

    public abstract PackageInfo getCallingPackageInfo(Context context, int i);

    public abstract IVivoPermissionService getDefaultVPS();

    public abstract List<VivoPermissionInfo> getMonitorAppList();

    public abstract List<VivoPermissionInfo> getMonitorAppListForUserId(int i);

    public abstract float getOSVersion();

    public abstract Map getPermissionConfig(int i);

    public abstract List<String> getPermissionWhiteList(int i);

    public abstract String getProjectName();

    public abstract List<VivoPermissionInfo> getSpecifiedPermAppList(int i);

    public abstract List<VivoPermissionInfo> getTrustedAppList();

    public abstract List<VivoPermissionInfo> getTrustedAppListForUserId(int i);

    public abstract AbsVivoPermissionManager getVPM();

    public abstract int getVPMDataBaseState();

    public abstract int getVPMVersion();

    public abstract boolean isBuildInThirdPartApp(String str);

    public abstract boolean isCMCCTest();

    public abstract boolean isCheckingPermission(int i);

    public abstract boolean isLauncherIconApp(String str);

    public abstract boolean isMainSpaceSensorPrivacyEnabled(String str);

    public abstract boolean isNetEntry();

    public abstract boolean isOverSeas();

    public abstract boolean isSOSOngoing();

    public abstract boolean isSecurityLevelOne();

    public abstract boolean isSensorPrivacyEnabled(int i, String str);

    public abstract boolean isStealthModeSensorPrivacyEnabled(int i, String str);

    public abstract boolean isSupportNewBlankPermission();

    public abstract boolean isSystemApp(ApplicationInfo applicationInfo);

    public abstract boolean isSystemAppCalling(Context context);

    public abstract boolean isVivoApp(Context context, String str);

    public abstract boolean isVivoImeiPkg(String str);

    public abstract boolean isXspaceSensorPrivacyEnabled(String str);

    public abstract boolean needMonitorBuildInApps();

    public abstract boolean needMonitorSystemApp();

    public abstract boolean needMonitorSystemUid();

    public abstract boolean needVPM();

    public abstract void notePermissionRecord(int i, String str, int i2, int i3);

    public abstract void noteScreenShot(int i, String str, int i2);

    public abstract void noteStartActivityProcess(String str);

    public abstract void notifySOSState(int i, boolean z);

    public abstract void printfDebug(String str);

    public abstract void printfError(String str);

    public abstract void printfInfo(String str);

    public abstract List<PermissionRecordInfo> queryByOps(int[] iArr, long j, int i, int i2);

    public abstract List<PermissionRecordInfo> queryByUid(int i, String str, long j, int i2, int i3);

    public abstract List<PermissionRecordInfo> queryLimit(long j, int i, int i2);

    public abstract void readAppFilterRole();

    public abstract ActivityInfo resolveActivityForVivoPermission(Context context, Intent intent, ActivityInfo activityInfo);

    public abstract void saveAppFilterRole(int i, String str, String str2, String str3);

    public abstract void setAppPermission(String str, int i, int i2);

    public abstract void setAppPermissionExt(VivoPermissionInfo vivoPermissionInfo);

    public abstract void setAppPermissionExtForUserId(VivoPermissionInfo vivoPermissionInfo, int i);

    public abstract void setAppPermissionForUserId(String str, int i, int i2, int i3);

    public abstract void setBlackListApp(String str, boolean z);

    public abstract void setMainSpacePrivacy(String str, boolean z);

    public abstract boolean setOnePermission(String str, String str2, int i, boolean z);

    public abstract boolean setOnePermissionExt(String str, String str2, int i, int i2);

    public abstract void setPermissionConfig(int i, int i2, int i3);

    public abstract void setSensroPrivacyByCar(int i, boolean z);

    public abstract void setWhiteListApp(String str, boolean z);

    public abstract void setXspacePrivacy(String str, boolean z);

    public abstract void shutdownVivoAppFilter();

    public abstract void startWatching();

    public abstract void stopWatching();

    static {
        ENG = "eng".equals(PROP_BUILD_TYPE) || "branddebug".equals(PROP_BUILD_TYPE);
        PROP_OS_VERSION = SystemProperties.get("ro.vivo.os.version", "null");
        IS_LOG_CTRL_OPEN = SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    }
}
