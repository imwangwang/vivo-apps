package vivo.util;

import android.app.ApplicationPackageManager;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class XSpaceUserUtils {
    public static ArrayList<String> INSTALL_XSPACE;
    public static ArrayList<String> SYSYTM_2_XSPACE = new ArrayList<>();

    static {
        SYSYTM_2_XSPACE.add("android");
        INSTALL_XSPACE = new ArrayList<>();
        INSTALL_XSPACE.add("android");
        INSTALL_XSPACE.add(ApplicationPackageManager.PERMISSION_CONTROLLER_RESOURCE_PACKAGE);
        INSTALL_XSPACE.add("com.google.android.webview");
    }

    public static boolean isXSpaceUser(int userId) {
        return userId == 666;
    }

    public static boolean isSystemUser(int userId) {
        return userId == 0;
    }

    public static boolean isCloneUser(int userId) {
        return userId == 999;
    }

    public static boolean isXSpacePermissive(int callingUser, int targetUser) {
        return (isSystemUser(callingUser) && isXSpaceUser(targetUser)) || (isXSpaceUser(callingUser) && isSystemUser(targetUser)) || ((isCloneUser(callingUser) && isXSpaceUser(targetUser)) || (isXSpaceUser(callingUser) && isCloneUser(targetUser)));
    }

    public static boolean isXSpacePermissive(int userId, String packageName) {
        if (isXSpaceUser(userId)) {
            return packageName.equals("com.android.systemui") || packageName.equals("com.google.android.packageinstaller") || packageName.equals("com.android.packageinstaller") || packageName.equals("com.android.nfc") || packageName.equals("com.android.phone") || packageName.equals("com.android.server.telecom");
        }
        return false;
    }
}
