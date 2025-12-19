package vivo.util;

import android.app.AppGlobals;
import android.app.ApplicationPackageManager;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.pm.UserInfo;
import android.media.MediaMetrics;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.ContactsContract;
import android.telephony.ModemStatusTracker;
import android.util.FtFeature;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class CloneUserUtils {
    public static final int CLONEDPROFILE_USER_ID = 999;
    public static final int FLAG_CLONE_PROFILE = 536870912;
    private static final String TAG = "CloneUserUtils";
    public static final int XSPACE_USER_ID = 666;
    private static boolean mFeatureEnabled = ModemStatusTracker.MODEM_RESET_ENABLE.equals(FtFeature.getFeatureAttribute("vivo.software.doubleinstance", "is_doubleinstance_enable", "0"));
    private static boolean mFeatureDebug = ModemStatusTracker.MODEM_RESET_ENABLE.equals(FtFeature.getFeatureAttribute("vivo.software.doubleinstance", "is_debug_enable", "0"));
    private static final boolean IS_OVERSEAS = SystemProperties.get("ro.vivo.product.overseas", "unknown").toLowerCase().trim().equals(MediaMetrics.Value.YES);
    private static final List<String> CLONE_NOT_PACKAGE_LIST = new ArrayList();
    private static final List<String> CLONE_NOT_ACTION_LIST = new ArrayList();
    public static final ArrayList<String> REQUIRED_APPS_PACKAGE_LIST = new ArrayList<>();
    public static final ArrayList<String> CLONE_NOT_AUTHORITY_LIST = new ArrayList<>();

    static {
        CLONE_NOT_PACKAGE_LIST.add("com.android.systemui");
        CLONE_NOT_PACKAGE_LIST.add("com.google.android.packageinstaller");
        CLONE_NOT_PACKAGE_LIST.add("com.android.packageinstaller");
        CLONE_NOT_PACKAGE_LIST.add("com.android.nfc");
        CLONE_NOT_PACKAGE_LIST.add("com.android.server.telecom");
        CLONE_NOT_PACKAGE_LIST.add("com.android.phone");
        CLONE_NOT_PACKAGE_LIST.add("com.android.vending");
        CLONE_NOT_ACTION_LIST.add("com.vivo.vms.aidlservice");
        CLONE_NOT_ACTION_LIST.add("com.vivo.vms.upstageservice");
        CLONE_NOT_ACTION_LIST.add("com.vivo.pushservice.action.METHOD");
        REQUIRED_APPS_PACKAGE_LIST.add(ApplicationPackageManager.PERMISSION_CONTROLLER_RESOURCE_PACKAGE);
        REQUIRED_APPS_PACKAGE_LIST.add("com.google.android.webview");
        REQUIRED_APPS_PACKAGE_LIST.add("android");
        REQUIRED_APPS_PACKAGE_LIST.add("com.android.settings");
        REQUIRED_APPS_PACKAGE_LIST.add("com.android.intentresolver");
        if (IS_OVERSEAS) {
            REQUIRED_APPS_PACKAGE_LIST.add("com.google.android.permissioncontroller");
            REQUIRED_APPS_PACKAGE_LIST.add("com.google.android.gms");
            REQUIRED_APPS_PACKAGE_LIST.add("com.google.android.ext.services");
            REQUIRED_APPS_PACKAGE_LIST.add("com.google.android.gsf");
        } else {
            REQUIRED_APPS_PACKAGE_LIST.add("com.vivo.sdkplugin");
        }
        CLONE_NOT_AUTHORITY_LIST.add(ContactsContract.AUTHORITY);
        CLONE_NOT_AUTHORITY_LIST.add("media");
        CLONE_NOT_AUTHORITY_LIST.add("contacts");
        CLONE_NOT_AUTHORITY_LIST.add("settings");
        CLONE_NOT_AUTHORITY_LIST.add("com.vivo.globaldragdrop.fileprovider");
    }

    public static boolean isFeatureDebug() {
        return mFeatureDebug;
    }

    public static boolean isFeatureEnable() {
        return mFeatureEnabled;
    }

    public static boolean isCloneUserId(int userId) {
        return userId == 999;
    }

    public static boolean isCloneUser(UserInfo userinfo) {
        if (userinfo != null) {
            return isCloneUserFlag(userinfo.flags);
        }
        return false;
    }

    public static boolean isCloneAppUidCalling(int userId, int callingUid) {
        return isCloneUserId(userId) && isCloneUserId(UserHandle.getUserId(callingUid));
    }

    public static boolean isCloneUserFlag(int flags) {
        return (flags & 536870912) == 536870912;
    }

    public static boolean isAllowCrossUser(int callingUserId, int toUserId) {
        return (callingUserId == 0 && toUserId == 999) || (callingUserId == 999 && (toUserId == 0 || toUserId == 666));
    }

    public static boolean isRedirectParentUserForPackage(int userId, String packageName) {
        if (isCloneUserId(userId) && CLONE_NOT_PACKAGE_LIST.contains(packageName)) {
            return true;
        }
        return false;
    }

    public static boolean isAllowCrossUserService(int userId, ServiceInfo service) {
        if (userId != 999) {
            return false;
        }
        if (service == null) {
            return true;
        }
        try {
            AppGlobals.getPackageManager().checkPackageStartable(service.packageName, userId);
            return false;
        } catch (RemoteException e) {
            return false;
        } catch (SecurityException e2) {
            return true;
        }
    }

    public static boolean isAllowCrossUserAuthority(int userId, String authority) {
        if (isCloneUserId(userId) && CLONE_NOT_AUTHORITY_LIST.contains(authority)) {
            return true;
        }
        return false;
    }

    public static void setCallingUidForService(int callingUid, Intent service) {
        if (service != null && CLONE_NOT_ACTION_LIST.contains(service.getAction())) {
            try {
                service.putExtra("doubleApp_uid", callingUid);
                VSlog.i(TAG, "setUserIdForDoubleInstance: " + service.getAction() + ", callingUid: " + callingUid);
            } catch (Exception e) {
                VSlog.e(TAG, "putExtra exception: ", e);
            }
        }
    }
}
