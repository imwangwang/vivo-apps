package android.app.appsecurity;

import android.content.Context;
import android.os.SystemProperties;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class UAppSecurityManager {
    private static final boolean APPSECURITY_FEATURE_SUPPORTED;

    static {
        APPSECURITY_FEATURE_SUPPORTED = SystemProperties.getInt("ro.uappsecurity.feature", 1) == 1;
    }

    public static boolean isUAppSecurityFeatureSupproted() {
        return APPSECURITY_FEATURE_SUPPORTED;
    }

    public UAppSecurityManager(Context context, IUAppSecurityManager service) {
    }

    public void setRecordOps(String ops) {
    }

    public void setNotRecordAppAsUser(String packageName, int userId) {
    }

    public void removeNotRecordAppAsUser(String packageName, int userId) {
    }

    public List<String> getNotRecordAppsAsUser(int userId) {
        return new ArrayList();
    }

    public boolean isNotRecordAppAsUser(String packageName, int userId) {
        return false;
    }

    public boolean isNotRecordApp(int uid, String packageName) {
        return false;
    }

    public void clearAllNotRecordApps() {
    }

    public void clearAllNotRecordAppsAsUser(int userId) {
    }
}
