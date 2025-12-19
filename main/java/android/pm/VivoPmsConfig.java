package android.pm;

import android.media.MediaMetrics;
import android.os.Process;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.TimingsTraceLog;
import com.android.modules.utils.TypedXmlPullParser;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import vivo.util.VSlog;

/* loaded from: classes3.dex */
public final class VivoPmsConfig {
    private static final String ALL_CONFIG = "/system/etc/pms_config/all_config.xml";
    private static final String ATTR_BASE_APP = "baseApp";
    private static final String ATTR_FULL_APP = "fullApp";
    private static final String ATTR_NAME = "name";
    private static final String CN_CONFIG = "/system/etc/pms_config/cn_config.xml";
    private static final String CONFIG_DIR = "/system/etc/pms_config";
    private static final String OVERSEAS_CONFIG = "/system/etc/pms_config/overseas_config.xml";
    public static final String PJA_PKG = "com.payjoy.access";
    private static final String TAG = "PmsConfig";
    private static final String TAG_CONFIG = "config";
    private static final String TAG_PACKAGE = "package";
    private static final String TAG_PACKAGES = "packages";
    static VivoPmsConfig sInstance;
    private static boolean DEBUG_FOR_ALL = SystemProperties.getBoolean("persist.sys.pkg.debug", false);
    public static boolean isPmsInitializing = false;
    private static boolean mIsOverseas = MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
    private final ArrayList<String> mIgnoreSharedUserIds = new ArrayList<>();
    private final ArrayMap<String, String> mSplitBaseAppsMap = new ArrayMap<>();
    private final ArrayList<String> mHideAppsIconList = new ArrayList<>();
    private final ArrayList<String> mInstallBlackList = new ArrayList<>();
    private final ArrayList<String> mInstallBlackAuthority = new ArrayList<>();

    public static VivoPmsConfig getInstance() {
        VivoPmsConfig vivoPmsConfig;
        synchronized (VivoPmsConfig.class) {
            if (sInstance == null) {
                sInstance = new VivoPmsConfig();
            }
            vivoPmsConfig = sInstance;
        }
        return vivoPmsConfig;
    }

    private VivoPmsConfig() {
        TimingsTraceLog log = new TimingsTraceLog(TAG, 262144L);
        log.traceBegin("readPmsConfig");
        try {
            readPmsConfigFile(new File(ALL_CONFIG));
            if (mIsOverseas) {
                readPmsConfigFile(new File(OVERSEAS_CONFIG));
            } else {
                readPmsConfigFile(new File(CN_CONFIG));
            }
        } finally {
            log.traceEnd();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readPmsConfigFile(java.io.File r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.pm.VivoPmsConfig.readPmsConfigFile(java.io.File):void");
    }

    private boolean isInvalidFile(File file, TypedXmlPullParser parser) throws XmlPullParserException, IOException {
        int type;
        do {
            type = parser.next();
            if (type == 2) {
                break;
            }
        } while (type != 1);
        if (type != 2) {
            VSlog.w(TAG, "file " + file + " does not have start tag");
            return true;
        }
        if (!TAG_CONFIG.equals(parser.getName())) {
            VSlog.w(TAG, "file " + file + " does not start with 'packages'");
            return true;
        }
        return false;
    }

    private static boolean isSystemProcess() {
        return Process.myUid() == 1000;
    }

    public ArrayList<String> getIgnoreSharedUserIds() {
        return this.mIgnoreSharedUserIds;
    }

    public ArrayList<String> getHideAppsIconList() {
        return this.mHideAppsIconList;
    }

    public ArrayMap<String, String> getSplitBaseAppsMap() {
        return this.mSplitBaseAppsMap;
    }

    public ArrayList<String> getInstallBlackAuthority() {
        return this.mInstallBlackAuthority;
    }

    public ArrayList<String> getInstallBlackList() {
        return this.mInstallBlackList;
    }
}
