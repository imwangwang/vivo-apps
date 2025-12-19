package android.cta;

import android.content.Context;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class CtaPermInterface {
    public boolean isCtaFeatureSupported() {
        return false;
    }

    public boolean isCtaLogEnabled() {
        return false;
    }

    public boolean checkCtaPermission(String permission) {
        return true;
    }

    public boolean checkCtaPermission(String permission, int uid, String pkgName) {
        return true;
    }

    public void linkCtaPermissions(boolean isPlatformApp, Set<String> requestedPermissions, List<IntentFilter> filters) {
    }

    public boolean isPermissionCtaAdd(String perm) {
        return false;
    }

    public void createCtaPermissionService(Context context) {
    }

    public void systemReady() {
    }

    public List<String> getAllowRecordDiscretePackages() {
        return new ArrayList();
    }

    public boolean shouldRecordHistory(String packageName) {
        return true;
    }
}
