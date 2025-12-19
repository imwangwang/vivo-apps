package android.content.pm;

import android.util.ArrayMap;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class UniPackageManagerUtils {
    public static final String ALLOWEDTAG = "allowed-scan-path";
    public static final String DISALLOWEDTAG = "disallowed-scan-path";
    public static final String UNAVAILABLE_FEATURE_TAG = "unavailable-feature";
    static UniPackageManagerUtils sInstance = null;

    public static UniPackageManagerUtils getInstance() {
        if (sInstance == null) {
            sInstance = new UniPackageManagerUtils();
        }
        return sInstance;
    }

    public boolean isPreloadOrVitalApp(String path) {
        return false;
    }

    public boolean isPreloadOrVitalApp(ApplicationInfo info) {
        return false;
    }

    public boolean isDataApp(String path) {
        return false;
    }

    public void readRestrictedPaths(XmlPullParser parser, File permFile, ArrayMap restrictedPaths) throws XmlPullParserException, IOException {
    }

    public void readRestrictedFeatures(XmlPullParser parser, File permFile, ArrayMap restrictedFeatures) throws XmlPullParserException, IOException {
    }

    public void logRevokeRuntimePermission(String packageName, String permissionName, String reason) {
    }
}
