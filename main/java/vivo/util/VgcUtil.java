package vivo.util;

import android.content.ContentValues;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.Slog;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes5.dex */
public class VgcUtil {
    private static final String NAME_TAG = "name";
    private static final String PATH_TAG = "path";
    private static final String ROOT_TAG = "config";
    private static final String TAG = "VgcUtil";
    private static boolean isCotaPathUpdated;
    private static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    private static final String CARRIER = SystemProperties.get("persist.product.carrier.name", "");
    private static final String REGION = SystemProperties.get("ro.product.country.region", "");
    private static final String VGC_DIR = SystemProperties.get("ro.vgc.config.rootdir", "/vgc/");
    private static final String COTA_DIR = SystemProperties.get("ro.vgc.cota.dir", VGC_DIR + "cota/");
    private static final String PROJECT_MODEl = SystemProperties.get("ro.vivo.product.model", "");
    private static final String PROJECT = SystemProperties.get("ro.vivo.oem.model", PROJECT_MODEl);
    private static final String CARRIER_DIR = CARRIER + "/";
    private static final String REGION_DIR = REGION + "/";
    private static final String PROJECT_DIR = PROJECT + "/";
    private static ArrayList defConfigDirArray = new ArrayList();
    private static ArrayList defFileConfigDirArray = new ArrayList();
    private static final Map<String, String> mFilePathMap = new HashMap();
    private static final Object sFilePathMapLock = new Object();

    static {
        defConfigDirArray.add("/system/vgc-common/cust/vivo/");
        defConfigDirArray.add("/system/vgc-common/cust/google/");
        defConfigDirArray.add("/system/vgc-common/cust/google/region/" + REGION_DIR);
        defConfigDirArray.add("/system/vgc-common/cust/region/" + REGION_DIR);
        defConfigDirArray.add("/system/vgc-common/cust/carrier/" + CARRIER_DIR);
        defConfigDirArray.add("/system/vgc-project/cust/vivo/");
        defConfigDirArray.add("/system/vgc-project/cust/project/" + PROJECT_DIR);
        defConfigDirArray.add("/system/vgc-project/cust/region/" + REGION_DIR);
        defConfigDirArray.add("/system/vgc-project/cust/carrier/" + CARRIER_DIR);
        defConfigDirArray.add(VGC_DIR + "cust/vivo/");
        defConfigDirArray.add(VGC_DIR + "cust/project/" + PROJECT_DIR);
        defConfigDirArray.add(VGC_DIR + "cust/region/" + REGION_DIR);
        defConfigDirArray.add(VGC_DIR + "cust/project_region/" + PROJECT_DIR + REGION_DIR);
        defConfigDirArray.add(VGC_DIR + "cust/carrier/" + CARRIER_DIR);
        defConfigDirArray.add(VGC_DIR + "cust/project_carrier/" + PROJECT_DIR + CARRIER_DIR);
        defConfigDirArray.add(COTA_DIR + "cust/vivo/");
        defConfigDirArray.add(COTA_DIR + "cust/project/" + PROJECT_DIR);
        defConfigDirArray.add(COTA_DIR + "cust/region/" + REGION_DIR);
        defConfigDirArray.add(COTA_DIR + "cust/project_region/" + PROJECT_DIR + REGION_DIR);
        defConfigDirArray.add(COTA_DIR + "cust/carrier/" + CARRIER_DIR);
        defConfigDirArray.add(COTA_DIR + "cust/project_carrier/" + PROJECT_DIR + CARRIER_DIR);
        defFileConfigDirArray.add("/system/vgc-common/cust/vgc_path_config.xml");
        defFileConfigDirArray.add("/system/vgc-project/cust/vgc_path_config.xml");
        defFileConfigDirArray.add(VGC_DIR + "cust/vgc_path_config.xml");
        defFileConfigDirArray.add(COTA_DIR + "cust/vgc_path_config.xml");
        ParseFilePathAll();
        isCotaPathUpdated = false;
    }

    private static void updateCotaPathIfNeeded() {
        boolean haveCota = SystemProperties.get("persist.vivo.cota.status", "0").equals(ModemStatusTracker.MODEM_RESET_ENABLE);
        if (DEBUG) {
            Slog.d(TAG, "updateCotaPathIfNeeded isCotaPathUpdated=" + isCotaPathUpdated + ", haveCota=" + haveCota);
        }
        if (!isCotaPathUpdated && haveCota && SystemProperties.get("sys.cota_vgc.mount", "0").equals(ModemStatusTracker.MODEM_RESET_ENABLE)) {
            if (DEBUG) {
                Slog.d(TAG, "updateCotaPathIfNeeded: cota mounted, parse cota path config");
            }
            if (parseConfigPathFromFile(COTA_DIR + "cust/vgc_path_config.xml")) {
                isCotaPathUpdated = true;
            }
        }
    }

    private static void ParseFilePathAll() throws XmlPullParserException {
        for (int i = defFileConfigDirArray.size() - 1; i >= 0; i--) {
            String fixedDir = (String) defFileConfigDirArray.get(i);
            File file = new File(fixedDir);
            if (DEBUG) {
                Slog.d(TAG, "ParseFilePathAll checking :" + file.getPath());
            }
            if (file.exists()) {
                parseConfigPathFromFile(file.getPath());
                if (file.getPath().contains(COTA_DIR)) {
                    isCotaPathUpdated = true;
                }
            }
        }
    }

    public static String getFile(String name, String defaultStr) {
        updateCotaPathIfNeeded();
        if (mFilePathMap != null && name != null && mFilePathMap.containsKey(name)) {
            String fileName = mFilePathMap.get(name);
            if (!TextUtils.isEmpty(fileName)) {
                for (int i = defConfigDirArray.size() - 1; i >= 0; i--) {
                    String fixedDir = defConfigDirArray.get(i) + fileName;
                    File file = new File(fixedDir);
                    if (DEBUG) {
                        Slog.d(TAG, "getFile checking :" + file.getPath());
                    }
                    if (file.exists()) {
                        Slog.d(TAG, "getFile :" + file.getPath());
                        return file.getPath();
                    }
                }
            }
        } else {
            Slog.d(TAG, "getFile name :" + name + " not exit in vgc_path_config.xml");
        }
        return defaultStr;
    }

    public static List<String> getFileList(String name, List<String> defaultList) {
        updateCotaPathIfNeeded();
        ArrayList<String> list = new ArrayList<>();
        if (mFilePathMap != null && name != null && mFilePathMap.containsKey(name)) {
            String fileName = mFilePathMap.get(name);
            for (int i = defConfigDirArray.size() - 1; i >= 0; i--) {
                String fixedDir = defConfigDirArray.get(i) + fileName;
                File file = new File(fixedDir);
                if (DEBUG) {
                    Slog.d(TAG, "getFileList checking :" + file.getPath());
                }
                if (file.exists()) {
                    list.add(fixedDir);
                }
            }
            if (list.isEmpty()) {
                return defaultList;
            }
        } else {
            Slog.d(TAG, "getFileList name :" + name + " not exit in vgc_path_config.xml");
        }
        return list;
    }

    public static boolean parseConfigPathFromFile(String path) throws XmlPullParserException {
        File configFile = new File(path);
        if (!configFile.exists() || 0 == configFile.length()) {
            return false;
        }
        if (DEBUG) {
            Slog.d(TAG, "parsePathFromFile:   " + path);
        }
        try {
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            XmlPullParser parser = factory.newPullParser();
            FileReader reader = null;
            try {
                try {
                    FileReader reader2 = new FileReader(path);
                    parser.setInput(reader2);
                    boolean firstFoundRootTag = false;
                    while (true) {
                        if (parser.getEventType() != 1) {
                            if (parser.getEventType() == 2) {
                                if (!firstFoundRootTag) {
                                    firstFoundRootTag = true;
                                    if (!ROOT_TAG.equalsIgnoreCase(parser.getName())) {
                                        Slog.e(TAG, "Config config file " + path + "'s root tag is invalid: " + parser.getName());
                                        break;
                                    }
                                }
                                if (PATH_TAG.equalsIgnoreCase(parser.getName())) {
                                    ContentValues cv = getTagAttributesAndValues(parser);
                                    if (isSpecialTag(parser, new String[]{"name"}, cv)) {
                                        String name = parser.getAttributeValue(null, "name");
                                        String value = parser.nextText();
                                        if (name != null && value != null) {
                                            synchronized (sFilePathMapLock) {
                                                mFilePathMap.put(name, value);
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            parser.next();
                        }
                    }
                    try {
                        reader2.close();
                    } catch (IOException e) {
                    }
                    if (DEBUG) {
                        Slog.d(TAG, "parseConfigPathFromFile end ");
                    }
                    return true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (0 != 0) {
                        try {
                            reader.close();
                        } catch (IOException e3) {
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        reader.close();
                    } catch (IOException e4) {
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            return false;
        }
    }

    private static ContentValues getTagAttributesAndValues(XmlPullParser parser) {
        ContentValues cv = new ContentValues();
        try {
            if (parser.getEventType() == 2) {
                int count = parser.getAttributeCount();
                for (int i = 0; i < count; i++) {
                    cv.put(parser.getAttributeName(i), parser.getAttributeValue(i));
                }
            }
        } catch (XmlPullParserException e) {
            e.printStackTrace();
        }
        return cv;
    }

    private static boolean isSpecialTag(XmlPullParser parser, String[] tags, ContentValues cv) {
        for (String tag : tags) {
            if (!cv.containsKey(tag)) {
                Slog.d(TAG, "isSpecialTag tag: " + tag + " error ! ");
                return false;
            }
        }
        return true;
    }
}
