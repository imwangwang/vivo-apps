package com.vivo.services.security.client;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.FtBuild;
import android.os.Handler;
import com.vivo.services.security.client.permissionRecord.PermissionRecordInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import vivo.app.VivoFrameworkFactory;
import vivo.app.security.AbsVivoPermissionManager;
import vivo.app.security.IVivoPermissionService;

/* loaded from: classes5.dex */
public class VivoPermissionManager {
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
    public static final String INTENT_KEY_ACTIVITY = "ResolvedActivityName";
    public static final String INTENT_KEY_FLAG = "ResolvedIntentFlag";
    public static final String INTENT_KEY_PACKAGE = "ResolvedPackageName";
    public static final String KEY_VIVO_LOG_CTRL = "persist.sys.log.ctrl";
    public static final String PROP_MONITOR_BUILD_IN_APPS = "persist.sys.monitor.apps";
    public static final String PROP_MONITOR_SYSTEM_APP = "persist.sys.monitor.system_app";
    public static final String PROP_MONITOR_SYSTEM_UID = "persist.sys.monitor.system_uid";
    private static final String VALUE_CUSTOM_READ_CLIPBOARD = "com.vivo.permission.clipboard.CLIPBOARD_READ";
    private static final String VALUE_CUSTOM_WRITE_CLIPBOARD = "com.vivo.permission.clipboard.CLIPBOARD_WRITE";
    public static final String VIVO_PERMISSION_SERVICE = "vivo_permission_service";
    public static final String VIVO_SENSOR_PRIVACY_SERVICE = "vivo_sensor_privacy_service";
    private static AbsVivoPermissionManager mInstance;
    private static VivoPermissionManager mVPM;
    private Object mLock = new Object();
    public static final String PROP_BUILD_TYPE = AbsVivoPermissionManager.PROP_BUILD_TYPE;
    public static final boolean ENG = AbsVivoPermissionManager.ENG;
    public static final String PROP_OS_VERSION = AbsVivoPermissionManager.PROP_OS_VERSION;
    public static final boolean IS_LOG_CTRL_OPEN = AbsVivoPermissionManager.IS_LOG_CTRL_OPEN;

    public static void printfDebug(String msg) {
        if (getInstance() != null) {
            getInstance().printfDebug(msg);
        }
    }

    public static void printfInfo(String msg) {
        if (getInstance() != null) {
            getInstance().printfInfo(msg);
        }
    }

    public static void printfError(String msg) {
        if (getInstance() != null) {
            getInstance().printfError(msg);
        }
    }

    public static void debugPerformance(String msg) {
        if (getInstance() != null) {
            getInstance().debugPerformance(msg);
        }
    }

    public static void debugPackages(String[] packages) {
        if (getInstance() != null) {
            getInstance().debugPackages(packages);
        }
    }

    public static void debugStack(String divider) {
        if (getInstance() != null) {
            getInstance().debugStack(divider);
        }
    }

    public static IVivoPermissionService getDefaultVPS() {
        if (getInstance() != null) {
            return getInstance().getDefaultVPS();
        }
        return null;
    }

    public static VivoPermissionManager getVPM(Context context) {
        if (mVPM != null) {
            return mVPM;
        }
        mVPM = new VivoPermissionManager();
        return mVPM;
    }

    public static float getOSVersion() {
        if (getInstance() != null) {
            return getInstance().getOSVersion();
        }
        return Float.valueOf(1.0f).floatValue();
    }

    public static String getProjectName() {
        if (getInstance() != null) {
            return getInstance().getProjectName();
        }
        return "";
    }

    public static boolean isSecurityLevelOne() {
        if (getInstance() != null) {
            return getInstance().isSecurityLevelOne();
        }
        return false;
    }

    public static boolean isNetEntry() {
        if (getInstance() != null) {
            return getInstance().isNetEntry();
        }
        return false;
    }

    public static boolean isCMCCTest() {
        if (getInstance() != null) {
            return getInstance().isCMCCTest();
        }
        return false;
    }

    public static boolean isOverSeas() {
        if (getInstance() != null) {
            return getInstance().isOverSeas();
        }
        return false;
    }

    public static boolean needMonitorBuildInApps() {
        if (getInstance() != null) {
            return getInstance().needMonitorBuildInApps();
        }
        return false;
    }

    public static boolean needMonitorSystemApp() {
        if (getInstance() != null) {
            return getInstance().needMonitorSystemApp();
        }
        return false;
    }

    public static boolean needMonitorSystemUid() {
        if (getInstance() != null) {
            return getInstance().needMonitorSystemUid();
        }
        return false;
    }

    public static boolean configInSA() {
        if (getInstance() != null) {
            return getInstance().configInSA();
        }
        return false;
    }

    public static boolean needVPM() {
        if (getInstance() != null) {
            return getInstance().needVPM();
        }
        return true;
    }

    @Deprecated
    public static boolean checkPermission(Context context, String permission) {
        if (getInstance() != null) {
            return getInstance().checkPermission(context, permission);
        }
        return true;
    }

    @Deprecated
    public static boolean checkPermissionExt(String permission) {
        if (getInstance() != null) {
            return getInstance().checkPermissionExt(permission);
        }
        return true;
    }

    public static boolean checkCallingVivoPermission(String permission) {
        if (((permission.equals("com.vivo.permission.clipboard.CLIPBOARD_WRITE") || permission.equals("com.vivo.permission.clipboard.CLIPBOARD_READ")) && FtBuild.getRomVersion() <= 12.0f) || getInstance() == null) {
            return true;
        }
        return getInstance().checkCallingVivoPermission(permission);
    }

    public static int checkCallingVivoBlankPermission(String permission) {
        if (FtBuild.getRomVersion() > 12.0f && getInstance() != null) {
            return getInstance().checkCallingVivoBlankPermission(permission);
        }
        return 0;
    }

    public static boolean checkCallingVivoLANPermission(String permission) {
        boolean zCheckCallingVivoLANPermission;
        if (FtBuild.getRomVersion() <= 12.0f || getInstance() == null) {
            return true;
        }
        synchronized (mInstance) {
            zCheckCallingVivoLANPermission = getInstance().checkCallingVivoLANPermission(permission);
        }
        return zCheckCallingVivoLANPermission;
    }

    public static String checkAppFilter(int userId, String sourceApp, String toApp) {
        if (getInstance() != null) {
            return getInstance().checkAppFilter(userId, sourceApp, toApp);
        }
        return "allow";
    }

    public static void saveAppFilterRole(int userId, String sourceApp, String toApp, String role) {
        if (getInstance() != null) {
            getInstance().saveAppFilterRole(userId, sourceApp, toApp, role);
        }
    }

    public static void shutdownVivoAppFilter() {
        if (getInstance() != null) {
            getInstance().shutdownVivoAppFilter();
        }
    }

    public static void readAppFilterRole() {
        if (getInstance() != null) {
            getInstance().readAppFilterRole();
        }
    }

    public static void doForClearRole(int userId, String sourceApp) {
        if (getInstance() != null) {
            getInstance().doForClearRole(userId, sourceApp);
        }
    }

    public static boolean checkVivoPermission(String permission, int pid, int uid) {
        if (getInstance() != null) {
            return getInstance().checkVivoPermission(permission, pid, uid);
        }
        return true;
    }

    public static int checkVivoPermissionWithCB(String permission, int pid, int uid, IVivoPermissionCallback cb) {
        if (getInstance() != null) {
            return getInstance().checkVivoPermissionWithCB(permission, pid, uid, cb);
        }
        return 1;
    }

    public static boolean isCheckingPermission(int pid) {
        if (getInstance() != null) {
            return getInstance().isCheckingPermission(pid);
        }
        return false;
    }

    public static PackageInfo getCallingPackageInfo(Context context, int callingUid) {
        if (getInstance() != null) {
            return getInstance().getCallingPackageInfo(context, callingUid);
        }
        return null;
    }

    public static ApplicationInfo getCallingAppInfo(Context context) {
        if (getInstance() != null) {
            return getInstance().getCallingAppInfo(context);
        }
        return null;
    }

    public static String getCallingAppName(Context context) {
        if (getInstance() != null) {
            return getInstance().getCallingAppName(context);
        }
        return null;
    }

    public static boolean isSystemAppCalling(Context context) {
        if (getInstance() != null) {
            return getInstance().isSystemAppCalling(context);
        }
        return true;
    }

    public static boolean isSystemApp(ApplicationInfo ai) {
        if (getInstance() != null) {
            return getInstance().isSystemApp(ai);
        }
        return true;
    }

    public static boolean isVivoApp(Context context, String packageName) {
        if (context == null) {
            throw new IllegalArgumentException("Invalid Argument context");
        }
        if (packageName != null && getInstance() != null) {
            return getInstance().isVivoApp(context, packageName);
        }
        return false;
    }

    public static int getCallingAppPermisson(Context context, VivoPermissionType vpType) {
        if (getInstance() != null) {
            return getInstance().getCallingAppPermisson(context, vpType);
        }
        return 1;
    }

    public static ActivityInfo resolveActivityForVivoPermission(Context context, Intent intent, ActivityInfo aInfo) {
        if (getInstance() != null) {
            return getInstance().resolveActivityForVivoPermission(context, intent, aInfo);
        }
        return aInfo;
    }

    public VivoPermissionManager() {
    }

    public VivoPermissionManager(Context context, Handler uiHandler) {
    }

    public List<VivoPermissionInfo> getSpecifiedPermAppList(int vpTypeId) {
        if (getInstance() != null) {
            return getInstance().getSpecifiedPermAppList(vpTypeId);
        }
        return null;
    }

    public List<VivoPermissionInfo> getTrustedAppList() {
        if (getInstance() != null) {
            return getInstance().getTrustedAppList();
        }
        return null;
    }

    public List<VivoPermissionInfo> getMonitorAppList() {
        if (getInstance() != null) {
            return getInstance().getMonitorAppList();
        }
        return null;
    }

    public VivoPermissionInfo getAppPermission(String packageName) {
        synchronized (this.mLock) {
            if (getInstance() == null) {
                return null;
            }
            return getInstance().getAppPermission(packageName);
        }
    }

    public void setAppPermissionExt(VivoPermissionInfo vpi) {
        if (getInstance() != null) {
            getInstance().setAppPermissionExt(vpi);
        }
    }

    public void setAppPermission(String packageName, int vpTypeId, int result) {
        synchronized (this.mLock) {
            if (getInstance() != null) {
                getInstance().setAppPermission(packageName, vpTypeId, result);
            }
        }
    }

    public void setWhiteListApp(String packageName, boolean enable) {
        if (getInstance() != null) {
            getInstance().setWhiteListApp(packageName, enable);
        }
    }

    public void setBlackListApp(String packageName, boolean enable) {
        if (getInstance() != null) {
            getInstance().setBlackListApp(packageName, enable);
        }
    }

    public static void noteStartActivityProcess(String packageName) {
        if (getInstance() != null) {
            getInstance().noteStartActivityProcess(packageName);
        }
    }

    public boolean isBuildInThirdPartApp(String packageName) {
        if (getInstance() == null) {
            return false;
        }
        return getInstance().isBuildInThirdPartApp(packageName);
    }

    public boolean isVivoImeiPkg(String packageName) {
        if (getInstance() == null) {
            return false;
        }
        return getInstance().isVivoImeiPkg(packageName);
    }

    public int getVPMVersion() {
        if (getInstance() == null) {
            return 1;
        }
        return getInstance().getVPMVersion();
    }

    public int getVPMDataBaseState() {
        if (getInstance() == null) {
            return 0;
        }
        return getInstance().getVPMDataBaseState();
    }

    public static AbsVivoPermissionManager getInstance() {
        if (mInstance != null) {
            return mInstance;
        }
        if (VivoFrameworkFactory.getFrameworkFactoryImpl() != null) {
            mInstance = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoPermissionManager();
            return mInstance;
        }
        return null;
    }

    public List<PermissionRecordInfo> queryByUid(int uid, String pkgName, long startTime, int limit, int offset) {
        if (getInstance() != null) {
            return getInstance().queryByUid(uid, pkgName, startTime, limit, offset);
        }
        return new ArrayList(0);
    }

    public List<PermissionRecordInfo> queryLimit(long startTime, int limit, int offset) {
        if (getInstance() != null) {
            return getInstance().queryLimit(startTime, limit, offset);
        }
        return new ArrayList(0);
    }

    public List<PermissionRecordInfo> queryByOps(int[] ops, long startTime, int limit, int offset) {
        if (getInstance() != null) {
            return getInstance().queryByOps(ops, startTime, limit, offset);
        }
        return new ArrayList(0);
    }

    public void startWatching() {
        if (getInstance() != null) {
            getInstance().startWatching();
        }
    }

    public void stopWatching() {
        if (getInstance() != null) {
            getInstance().stopWatching();
        }
    }

    public int countBydUid(int uid, String pkgName, long startTime) {
        if (getInstance() != null) {
            return getInstance().countByUid(uid, pkgName, startTime);
        }
        return 0;
    }

    public void noteScreenShot(int uid, String packageName, int result) {
        if (getInstance() != null) {
            getInstance().noteScreenShot(uid, packageName, result);
        }
    }

    public void notePermissionRecord(int uid, String packageName, int result, int code) {
        if (getInstance() != null) {
            getInstance().notePermissionRecord(uid, packageName, result, code);
        }
    }

    public void setPermissionConfig(int op, int result, int userId) {
        if (getInstance() != null) {
            getInstance().setPermissionConfig(op, result, userId);
        }
    }

    public boolean isLauncherIconApp(String packageName) {
        if (getInstance() != null) {
            return getInstance().isLauncherIconApp(packageName);
        }
        return false;
    }

    public List<String> getPermissionWhiteList(int vpTypeId) {
        if (getInstance() != null) {
            return getInstance().getPermissionWhiteList(vpTypeId);
        }
        return null;
    }

    public Map getPermissionConfig(int userId) {
        if (getInstance() != null) {
            return getInstance().getPermissionConfig(userId);
        }
        return null;
    }

    public void deleteRecord(int op, String packageName, int userId) {
        if (getInstance() != null) {
            getInstance().deleteRecord(op, packageName, userId);
        }
    }

    public static void setXspacePrivacy(String func, boolean enable) {
        if (getInstance() != null) {
            getInstance().setXspacePrivacy(func, enable);
        }
    }

    public static void setMainSpacePrivacy(String func, boolean enable) {
        if (getInstance() != null) {
            getInstance().setMainSpacePrivacy(func, enable);
        }
    }

    public static boolean isSensorPrivacyEnabled(int uid, String packageName) {
        if (getInstance() != null) {
            return getInstance().isSensorPrivacyEnabled(uid, packageName);
        }
        return true;
    }

    public static boolean isXspaceSensorPrivacyEnabled(String func) {
        if (getInstance() != null) {
            return getInstance().isXspaceSensorPrivacyEnabled(func);
        }
        return true;
    }

    public static boolean isMainSpaceSensorPrivacyEnabled(String func) {
        if (getInstance() != null) {
            return getInstance().isMainSpaceSensorPrivacyEnabled(func);
        }
        return true;
    }

    public static boolean isStealthModeSensorPrivacyEnabled(int sensor, String packageName) {
        if (getInstance() != null) {
            return getInstance().isStealthModeSensorPrivacyEnabled(sensor, packageName);
        }
        return false;
    }

    public static void notifySOSState(int userId, boolean state) {
        if (getInstance() != null) {
            getInstance().notifySOSState(userId, state);
        }
    }

    public static void setSensroPrivacyByCar(int sensor, boolean enabled) {
        if (getInstance() != null) {
            getInstance().setSensroPrivacyByCar(sensor, enabled);
        }
    }

    public static boolean isSOSOngoing() {
        if (getInstance() != null) {
            return getInstance().isSOSOngoing();
        }
        return false;
    }

    public VivoPermissionInfo getAppPermissionForUserId(String packageName, int userId) {
        synchronized (this.mLock) {
            if (getInstance() == null) {
                return null;
            }
            return getInstance().getAppPermissionForUserId(packageName, userId);
        }
    }

    public void setAppPermissionForUserId(String packageName, int vpTypeId, int result, int userId) {
        synchronized (this.mLock) {
            if (getInstance() != null) {
                getInstance().setAppPermissionForUserId(packageName, vpTypeId, result, userId);
            }
        }
    }

    public List<VivoPermissionInfo> getTrustedAppListForUserId(int userId) {
        if (getInstance() != null) {
            return getInstance().getTrustedAppListForUserId(userId);
        }
        return null;
    }

    public List<VivoPermissionInfo> getMonitorAppListForUserId(int userId) {
        if (getInstance() != null) {
            return getInstance().getMonitorAppListForUserId(userId);
        }
        return null;
    }

    public void setAppPermissionExtForUserId(VivoPermissionInfo vpi, int userId) {
        if (getInstance() != null) {
            getInstance().setAppPermissionExtForUserId(vpi, userId);
        }
    }

    public void enableNewBlankPermission(String packageName, String permission, boolean result, int userId) {
        if (getInstance() != null) {
            getInstance().enableNewBlankPermission(packageName, permission, result, userId);
        }
    }

    public boolean checkNewBlankPermission(String permission, String packageName, int userId) {
        if (getInstance() != null) {
            return getInstance().checkNewBlankPermission(permission, packageName, userId);
        }
        return true;
    }

    public static boolean isSupportNewBlankPermission() {
        if (getInstance() != null) {
            return getInstance().isSupportNewBlankPermission();
        }
        return false;
    }
}
