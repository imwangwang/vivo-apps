package com.vivo.content;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.media.MediaMetrics;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.FtDeviceInfo;
import android.util.TypedValue;
import android.util.Xml;
import com.android.internal.os.IVivoZygoteInit;
import com.android.internal.util.XmlUtils;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import com.vivo.internal.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import vivo.app.VivoFrameworkFactory;
import vivo.app.themeicon.AbsThemeIconManager;
import vivo.util.VgcUtil;

/* loaded from: classes5.dex */
public class VivoTheme {
    public static final String EXTRA_ASSET_PATH = "/system/framework/vivo-res.apk";
    private static final int GET_BOTHTHEMEICON_MODE = 3;
    private static final int GET_NOTHEMEICON_MODE = 0;
    private static final int GET_THEMEACTIVITYICON_MODE = 2;
    private static final int GET_THEMEPACKAGEICON_MODE = 1;
    private static final String NAME_ACTIVITY_DIALER = "com.android.dialer.TwelveKeyDialer";
    private static final String NAME_PACKAGE_CONTACTS = "com.android.contacts";
    private static final boolean OS4_0;
    private static final int PREF_REDRAW_THIRD_APP_DEFAULT = 1;
    public static final String TAG = "VivoTheme";
    private static final String TAG_THEMEICONS = "ThemeIcons";
    private static final String THEME_DIR_PATH = "theme_dir_path";
    private static boolean isUseThemeIconByUser = false;
    private static HashMap<String, HashMap<String, String>> mImageMatcher = null;
    private static HashMap<String, String> mPackageMatcher = null;
    public static final List<String> mSystemAppInThemeList;
    private static AbsThemeIconManager mThemeIconManager = null;
    private static IVivoZygoteInit sVivoZygoteInit = null;
    private static final String themeBasePath = "/data/bbkcore/theme/";
    private static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    private static boolean DEBUG_THEME = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.theme", MediaMetrics.Value.NO));
    private static final boolean IS_FOLDABLE_DEVICE = "foldable".equalsIgnoreCase(FtDeviceInfo.getDeviceType());
    private static String defaultThemePath = "/oem/etc/theme/";
    private static String defaultIcontonePath = "icons/";
    private static ArrayList<ThemeIconItem> mThemeIconItem = new ArrayList<>();
    private static HashMap<String, ThemeIconItem> mItemsMap = new HashMap<>();
    private static int icon_id = 0;
    private static String packageName = null;
    private static String[] launcherIcon = {"app_folder_icon", "calendar_bg", "folder_icon", "folder_icon_cover", "icon_bg", "icon_border", "icon_cover", "icon_mask", "launcher_bottom_bar_bg"};
    private static final String NAME_PACKAGE_DIALER = "com.android.dialer";
    private static List<String> mDynamicIconList = Arrays.asList("com.android.BBKClock", "com.android.deskclock", NAME_PACKAGE_DIALER, "com.vivo.weather", "com.android.filemanager", "com.android.mms", "com.bbk.calendar", "com.android.notes", "com.vivo.notes", "com.vivo.gallery", "com.vivo.vivoconsole");
    private static final boolean OVERSEA = SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    public static final List<String> mGooglePackageNameList = Arrays.asList("com.google.android.apps.nbu.files", "com.google.android.googlequicksearchbox", "com.google.android.apps.googleassistant", "com.google.android.apps.messaging", "com.android.chrome", "com.android.vending", "com.google.android.calendar", "com.google.android.apps.walletnfcrel", "com.google.android.apps.podcasts", "com.google.android.apps.magazines", "com.google.android.apps.subscriptions.red", "com.google.android.youtube", "com.google.android.gm", "com.google.android.apps.maps", "com.google.android.apps.youtube.music", "com.google.android.music", "com.google.android.videos", "com.google.android.apps.photos", "com.google.android.apps.tachyon", "com.google.android.contacts", "com.google.ar.lens", "com.google.android.apps.docs", "com.google.android.dialer", "com.google.android.keep", "com.google.android.apps.docs.editors.docs", "com.google.android.apps.docs.editors.sheets", "com.google.android.apps.docs.editors.slides");

    static {
        IVivoZygoteInit iVivoZygoteInitCreateVivoZygoteInit;
        boolean z = false;
        AbsThemeIconManager themeIconManager = null;
        if (VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null) {
            iVivoZygoteInitCreateVivoZygoteInit = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoZygoteInit();
        } else {
            iVivoZygoteInitCreateVivoZygoteInit = null;
        }
        sVivoZygoteInit = iVivoZygoteInitCreateVivoZygoteInit;
        VLog.d(TAG, "sVivoZygoteInit != null:" + String.valueOf(sVivoZygoteInit != null) + ", sVivoZygoteInit.isPreloadComplete():" + String.valueOf(sVivoZygoteInit.isPreloadComplete()));
        if (sVivoZygoteInit != null && sVivoZygoteInit.isPreloadComplete()) {
            if (VivoFrameworkFactory.getFrameworkFactoryImpl() != null) {
                themeIconManager = VivoFrameworkFactory.getFrameworkFactoryImpl().getThemeIconManager();
            }
            mThemeIconManager = themeIconManager;
        }
        if ("Funtouch".equalsIgnoreCase(FtBuild.getOsName()) && FtBuild.getRomVersion() >= 14.0f) {
            z = true;
        }
        OS4_0 = z;
        isUseThemeIconByUser = true;
        mSystemAppInThemeList = Arrays.asList("com.android.BBKClock", "com.bbk.calendar", "com.vivo.weather", "com.android.bbk.lockscreen3", "com.android.bbkcalculator", "com.android.bbkmusic", "com.android.bbksoundrecorder", "com.android.camera", "com.android.contacts", NAME_PACKAGE_DIALER, "com.android.filemanager", "com.android.mms", "com.android.notes", "com.android.settings", "com.android.VideoPlayer", "com.bbk.appstore", "com.bbk.cloud", "com.bbk.iqoo.feedback", "com.bbk.launcher2", "com.bbk.launcher2.DeformerActivity", "com.vivo.upslide", "com.vivo.interaction.minscreen.activity.InteractionActivity", "com.bbk.theme", "com.iqoo.secure", "com.mobile.iroaming", "com.vivo.agent", "com.vivo.browser", "com.vivo.childrenmode", "com.vivo.compass", "com.vivo.easyshare", "com.vivo.email", "com.vivo.FMRadio", "com.vivo.gallery", "com.vivo.game", "com.vivo.health", "com.vivo.sharezone", "com.vivo.simplelauncher", "com.vivo.Tips", "com.vivo.wallet", "com.vivo.minigamecenter", "com.chaozh.iReader", "com.kaixinkan.ugc.video", "com.vivo.moodcube", "com.android.camera.packet.CameraPacketActivity", "com.vivo.symmetry", "com.vivo.vhome", "com.vivo.translator", "com.vivo.vivoconsole", "com.vivo.qreader", "com.vivo.vtouch", "com.vivo.remotecontrol", "com.vivo.smartremote", "com.android.stk.StkLauncherActivityOther1", "com.android.stk.StkLauncherActivityOther2", "com.vivo.ai.copilot", "com.vivo.walkietalkie", "com.vivo.newsreader", "com.vivo.space");
        mPackageMatcher = new HashMap<>();
        mImageMatcher = new HashMap<>();
    }

    public static Drawable getLauncherIcon(Resources res, TypedValue value, int id) throws Resources.NotFoundException, IOException {
        String packageName2 = res.getResourcePackageName(id);
        String resourceName = res.getResourceEntryName(id);
        File file = null;
        if (packageName2.equals("com.bbk.launcher2") || packageName2.equals("android") || packageName2.equals(MediaMetrics.VivoAnchorName.VIVO) || packageName2.equals("com.bbk.scene.tech") || packageName2.equals("com.bbk.scene.launcher.theme")) {
            boolean isLauncherIcon = false;
            int i = 0;
            while (true) {
                if (i >= launcherIcon.length) {
                    break;
                }
                if (!resourceName.contains(launcherIcon[i])) {
                    i++;
                } else {
                    isLauncherIcon = true;
                    break;
                }
            }
            if (isLauncherIcon) {
                String path = getThemePath();
                if (resourceName.contains("vigour")) {
                    resourceName = resourceName.replace("vigour_", "");
                }
                if (resourceName.contains("folder_icon") && isMonster() && new File(path + "launcher/monster_folder_icon.png").exists()) {
                    resourceName = "monster_folder_icon";
                }
                file = new File(path + "launcher/" + resourceName + ".png");
            } else if (resourceName.equals("sym_def_app_icon")) {
                file = new File(getThemePath() + defaultIcontonePath + "ic_launcher_default_icon.png");
            }
            if (file != null && file.exists()) {
                try {
                    InputStream ins = new FileInputStream(file);
                    Drawable drawable = Drawable.createFromResourceStream(res, value, ins, null, null);
                    ins.close();
                    return drawable;
                } catch (IOException e) {
                    return null;
                }
            }
        }
        return null;
    }

    public static void loadThemeIcons(Resources res) throws Resources.NotFoundException {
        int index = 0;
        if (mThemeIconItem.size() > 0) {
            return;
        }
        try {
            XmlResourceParser parser = res.getXml(51576844);
            AttributeSet attrs = Xml.asAttributeSet(parser);
            XmlUtils.beginDocument(parser, TAG_THEMEICONS);
            int depth = parser.getDepth();
            while (true) {
                int type = parser.next();
                if ((type != 3 || parser.getDepth() > depth) && type != 1) {
                    TypedArray a = res.newTheme().obtainStyledAttributes(attrs, R.styleable.ThemeIcon, 0, 0);
                    String packageName2 = a.getString(1);
                    String iconEntry = a.getString(0);
                    String iconPath = a.getString(2);
                    ThemeIconItem item = new ThemeIconItem();
                    item.setPackageName(packageName2);
                    item.setIconEntry(iconEntry);
                    item.setIconPath(iconPath);
                    mThemeIconItem.add(item);
                    if (!mItemsMap.containsKey(packageName2)) {
                        mItemsMap.put(packageName2, item);
                    }
                    index++;
                    a.recycle();
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public static Drawable getAppIconDrawable(Resources res, TypedValue value, String packageName2, String activityName) {
        return getAppIconDrawable(res, value, packageName2, activityName, 3);
    }

    public static Drawable getAppIconDrawable(Resources res, TypedValue value, String packageName2, String activityName, int mode) throws IOException {
        String path;
        Drawable mDrawable;
        if (OVERSEA && mGooglePackageNameList.contains(packageName2)) {
            return null;
        }
        boolean getPackageNameIcon = mode == 1 || mode == 3;
        boolean getActivityNameIcon = mode == 2 || mode == 3;
        try {
            path = getThemePath();
        } catch (IOException e) {
        }
        if (!OVERSEA && isOriginByThemePath(path) && isNotUseThemeIconForThirdApp(packageName2)) {
            return null;
        }
        String icontonePath = getThemeIconPath(path);
        String pathReuse = getReuseThemePath(path);
        File file = getActivityNameIcon ? getPackageOrActivityIconFile(null, activityName, path, pathReuse, icontonePath) : null;
        if (getPackageNameIcon && isFileNullOrNotExists(file)) {
            file = getPackageOrActivityIconFile(file, (OS4_0 && "com.android.contacts".equalsIgnoreCase(packageName2) && NAME_ACTIVITY_DIALER.equalsIgnoreCase(activityName)) ? NAME_PACKAGE_DIALER : packageName2, path, pathReuse, icontonePath);
            if (isFileNullOrNotExists(file)) {
                loadPackageMatchInfo(res);
                String newPkg = getNewPackage(packageName2);
                file = getPackageOrActivityIconFile(file, newPkg, path, pathReuse, icontonePath);
            }
        }
        InputStream ins = null;
        if (file != null && file.exists()) {
            ins = new FileInputStream(file);
        }
        if (ins != null) {
            if (res != null) {
                mDrawable = Drawable.createFromResourceStream(res, value, ins, null, null);
            } else {
                mDrawable = Drawable.createFromStream(ins, null);
            }
            ins.close();
            if (mDrawable != null) {
                return mDrawable;
            }
        }
        return null;
    }

    private static File isFileExists(File file, String fileName, String path, String icontonePath) {
        if (isStringNullOrEmpty(fileName) || isStringNullOrEmpty(path)) {
            return null;
        }
        File file2 = new File(path + icontonePath + fileName + ".png");
        if (!isFileNullOrNotExists(file2)) {
            return file2;
        }
        File file3 = new File(path + defaultIcontonePath + fileName + ".png");
        return file3;
    }

    public static void setIconId(int id) {
        icon_id = id;
    }

    public static int getIconId() {
        return icon_id;
    }

    public static void setIconPackageName(String packagename) {
        packageName = packagename;
    }

    public static String getIconPackageName() {
        return packageName;
    }

    public static class ThemeIconItem {
        private String mIconEntry;
        private String mIconPath;
        private String mPackageName;

        public void setPackageName(String packageName) {
            this.mPackageName = packageName;
        }

        public void setIconEntry(String iconEntry) {
            this.mIconEntry = iconEntry;
        }

        public void setIconPath(String iconPath) {
            this.mIconPath = iconPath;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public String getIconEntry() {
            return this.mIconEntry;
        }

        public String getIconPath() {
            return this.mIconPath;
        }
    }

    public static int getThemeResoucesDensity() {
        return 480;
    }

    public static InputStream getThemeInputStream(Resources res, String packageName2, TypedValue value) {
        if (mItemsMap == null) {
            return null;
        }
        String path = getThemePath();
        try {
            if (mItemsMap.containsKey(packageName2)) {
                for (int index = 0; index < mThemeIconItem.size(); index++) {
                    if (packageName2.equals(mThemeIconItem.get(index).getPackageName())) {
                        String[] entryName = value.string.toString().split("/");
                        if (entryName.length > 0) {
                            String fileName = entryName[entryName.length - 1];
                            if (fileName.equals(mThemeIconItem.get(index).getIconEntry())) {
                                String iconPath = mThemeIconItem.get(index).getIconPath();
                                if (iconPath.contains("vigour")) {
                                    iconPath = iconPath.replace("vigour_", "");
                                }
                                String pathName = path + iconPath;
                                File iconFile = new File(pathName);
                                if (iconFile.exists()) {
                                    InputStream is = new FileInputStream(iconFile);
                                    return is;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
        return null;
    }

    public static boolean isSystemIcon(Resources res, int id) {
        if (res == null || id == 0) {
            return false;
        }
        try {
            String packageName2 = res.getResourcePackageName(id);
            return isSystemIcon(packageName2);
        } catch (Resources.NotFoundException e) {
            VLog.d(TAG, "isSystemIcon():Unable to find resource ID #0x" + Integer.toHexString(id));
            return false;
        }
    }

    public static boolean isSystemIcon(String packageName2) {
        if (packageName2 == null) {
            return false;
        }
        if (OVERSEA && mGooglePackageNameList.contains(packageName2)) {
            return false;
        }
        String path = getThemePath();
        if (!OVERSEA && isOriginByThemePath(path) && isNotUseThemeIconForThirdApp(packageName2)) {
            return false;
        }
        if (ImageUtil.themePackageIconNeedRedraw()) {
            if (DEBUG) {
                VLog.d(TAG, "packageName:" + packageName2 + " themePackageIconNeedRedraw isSystemIcon false");
            }
            return false;
        }
        if (DEBUG) {
            VLog.d(TAG, "VivoTheme.isSystemIcon() packageName:" + packageName2);
        }
        String icontonePath = getThemeIconPath(path);
        if (mDynamicIconList.contains(packageName2)) {
            return false;
        }
        if (isPackageOrNewPkgIconExists(null, packageName2, path, icontonePath, true)) {
            return true;
        }
        String pathReuse = getReuseThemePath(path);
        if (!isStringNotNullAndNotEmpty(pathReuse) || !isPackageOrNewPkgIconExists(null, packageName2, pathReuse, icontonePath, false)) {
            return false;
        }
        return true;
    }

    public static void loadPackageMatchInfo(Resources res) {
        if (res == null) {
            return;
        }
        try {
            XmlResourceParser xmlParser = res.getXml(51576852);
            try {
                String pkg = null;
                HashMap<String, String> map = new HashMap<>();
                synchronized (mPackageMatcher) {
                    synchronized (mImageMatcher) {
                        if (mPackageMatcher.isEmpty() && mImageMatcher.isEmpty()) {
                            VLog.d(TAG, "load old package name start");
                            for (int event = xmlParser.getEventType(); event != 1; event = xmlParser.next()) {
                                switch (event) {
                                    case 2:
                                        if ("package".equals(xmlParser.getName())) {
                                            String newPackage = xmlParser.getAttributeValue(0);
                                            String oldPackage = xmlParser.nextText();
                                            VLog.i(TAG, "new : " + newPackage + "   old : " + oldPackage);
                                            mPackageMatcher.put(newPackage, oldPackage);
                                            break;
                                        } else if ("images".equals(xmlParser.getName())) {
                                            if (pkg != null && !map.isEmpty()) {
                                                mImageMatcher.put(pkg, map);
                                            }
                                            pkg = xmlParser.getAttributeValue(0);
                                            map = mImageMatcher.get(pkg);
                                            if (map == null) {
                                                map = new HashMap<>();
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else if ("image".equals(xmlParser.getName())) {
                                            String nImage = xmlParser.getAttributeValue(0);
                                            String oImage = xmlParser.nextText();
                                            VLog.i(TAG, "nImage : " + nImage + "   oimage: " + oImage);
                                            map.put(nImage, oImage);
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                            if (pkg != null && !map.isEmpty()) {
                                mImageMatcher.put(pkg, map);
                            }
                            VLog.d(TAG, "load old package name end");
                        }
                    }
                }
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        } catch (Resources.NotFoundException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    public static String getNewPackage(String newPkg) {
        synchronized (mPackageMatcher) {
            if (!mPackageMatcher.isEmpty()) {
                return mPackageMatcher.get(newPkg);
            }
            return null;
        }
    }

    public static String getNewImage(String pkg, String newImage) {
        HashMap<String, String> map;
        synchronized (mImageMatcher) {
            if (mImageMatcher.isEmpty() || (map = mImageMatcher.get(pkg)) == null) {
                return null;
            }
            return map.get(newImage);
        }
    }

    public static String getThemePath() {
        return getThemePath(0, -2);
    }

    public static String getThemePath(int mode) {
        return getThemePath(mode, -2);
    }

    public static String getThemePath(int mode, int userId) {
        String themePathTemp;
        AbsThemeIconManager themeIconManager;
        if (DEBUG_THEME) {
            VLog.d(TAG, "sVivoZygoteInit != null:" + String.valueOf(sVivoZygoteInit != null) + ", sVivoZygoteInit.isPreloadComplete():" + String.valueOf(sVivoZygoteInit.isPreloadComplete()));
        }
        if (mThemeIconManager == null && sVivoZygoteInit != null && sVivoZygoteInit.isPreloadComplete()) {
            if (VivoFrameworkFactory.getFrameworkFactoryImpl() != null) {
                themeIconManager = VivoFrameworkFactory.getFrameworkFactoryImpl().getThemeIconManager();
            } else {
                themeIconManager = null;
            }
            mThemeIconManager = themeIconManager;
        }
        if (mThemeIconManager != null && (themePathTemp = mThemeIconManager.getThemePath(mode, userId)) != null) {
            if (DEBUG_THEME) {
                VLog.d(TAG, "mThemeIconManager.getThemePath():" + themePathTemp);
            }
            return themePathTemp;
        }
        String path = themeBasePath;
        int userid = getUserid();
        if (userid != 0) {
            path = themeBasePath + userid + "/";
        }
        File theme = new File(path + "launcher/icon_mask.png");
        if (!theme.exists()) {
            path = getDefaultThemePath();
            String color = SystemProperties.get("persist.sys.theme.color", "null");
            String colorPath = null;
            if (!"null".equals(color)) {
                colorPath = path + "custom/" + color + "/";
            }
            if (colorPath != null && new File(colorPath + "launcher/icon_mask.png").exists()) {
                path = colorPath;
            }
        }
        if (DEBUG_THEME) {
            VLog.d(TAG, "getThemePath:" + path);
        }
        return path;
    }

    public static int getUserid() {
        int userid = getUseridByUserHandle();
        if ((userid == 0 && ActivityThread.isSystem() && ActivityThread.currentOpPackageName() != null && ActivityThread.currentOpPackageName().equals("android")) || "com.android.systemui".equals(ActivityThread.currentOpPackageName())) {
            return getUseridByActivityManager();
        }
        return userid;
    }

    public static int getUseridByActivityManager() {
        try {
            int userid = ActivityManager.getCurrentUser();
            return userid;
        } catch (Exception e) {
            VLog.d("VivoThemeMultiUser", "ActivityManager.getCurrentUser() do not have permission to: query user,");
            return 0;
        }
    }

    public static int getUseridByUserHandle() {
        try {
            int userid = UserHandle.myUserId();
            return userid;
        } catch (Exception e) {
            VLog.d("VivoThemeMultiUser", "UserHandle.getCallingUserId() Exception", e);
            return 0;
        }
    }

    public static String getThemeIconPath(String themePath) {
        String iconPath = null;
        if (isMonster()) {
            iconPath = defaultIcontonePath + "monster/";
        }
        File iconFile = new File(themePath + iconPath);
        if (!iconFile.exists()) {
            String colortone = SystemProperties.get("persist.sys.theme.colortone", "null");
            if (!"null".equals(colortone)) {
                iconPath = defaultIcontonePath + colortone + "/";
            }
            File iconFile2 = new File(themePath + iconPath);
            if (!iconFile2.exists()) {
                String iconPath2 = defaultIcontonePath;
                return iconPath2;
            }
            return iconPath;
        }
        return iconPath;
    }

    public static boolean isMonster() {
        int powerSaveType = Settings.System.getInt(ActivityThread.currentApplication().getContentResolver(), "power_save_type", 0);
        return powerSaveType == 5;
    }

    public static String getDefaultThemePath() {
        String vgcThemePath = defaultThemePath;
        try {
            vgcThemePath = VgcUtil.getFile(THEME_DIR_PATH, defaultThemePath);
        } catch (Exception e) {
            VLog.w(TAG, "get theme_dir_path error");
        }
        String path = vgcThemePath;
        if (DEBUG_THEME) {
            VLog.d(TAG, "getDefaultThemePath vgcThemePath = " + vgcThemePath);
        }
        if (new File(path + "/launcher/icon_mask.png").exists()) {
            return path + "/";
        }
        return defaultThemePath;
    }

    private static boolean isNotUseThemeIconForThirdApp(String packageName2) {
        if (isStringNotNullAndNotEmpty(packageName2) && mSystemAppInThemeList.contains(packageName2)) {
            return false;
        }
        int prefRedrawThirdApp = Settings.System.getIntForUser(ActivityThread.currentApplication().getContentResolver(), "pref_redraw_third_app", 1, getUserid());
        isUseThemeIconByUser = 1 == prefRedrawThirdApp;
        if (DEBUG_THEME) {
            VLog.d(TAG, "isUseThemeIconForThirdApp packageName = " + packageName2 + ", prefRedrawThirdApp = " + prefRedrawThirdApp + ", isUseThemeIconByUser = " + isUseThemeIconByUser);
        }
        return !isUseThemeIconByUser;
    }

    public static boolean isOriginByThemePath(String themePath) {
        if (isStringNullOrEmpty(themePath)) {
            return false;
        }
        return themePath.contains("style");
    }

    public static boolean isStringNullOrEmpty(String str) {
        return TextUtils.isEmpty(str) || "null".equalsIgnoreCase(str);
    }

    public static boolean isStringNotNullAndNotEmpty(String str) {
        return (TextUtils.isEmpty(str) || "null".equalsIgnoreCase(str)) ? false : true;
    }

    private static File getPackageOrActivityIconFile(File file, String iconName, String path, String pathReuse, String icontonePath) {
        File file2 = isFileExists(file, iconName, path, icontonePath);
        if (isFileNullOrNotExists(file2)) {
            return isFileExists(file2, iconName, pathReuse, icontonePath);
        }
        return file2;
    }

    public static boolean isFileNullOrNotExists(File file) {
        return file == null || !file.exists();
    }

    public static boolean isFileNotNullAndExists(File file) {
        return file != null && file.exists();
    }

    private static boolean isPackageOrNewPkgIconExists(File file, String packageName2, String path, String icontonePath, boolean isLoad) {
        File file2 = isFileExists(file, packageName2, path, icontonePath);
        if (isFileNotNullAndExists(file2)) {
            return true;
        }
        if (isLoad) {
            loadPackageMatchInfo(Resources.getSystem());
        }
        String newPkg = getNewPackage(packageName2);
        return isStringNotNullAndNotEmpty(newPkg) && isFileNotNullAndExists(isFileExists(file2, newPkg, path, icontonePath));
    }

    public static String getReuseThemePath(String themePath) {
        if (!IS_FOLDABLE_DEVICE || isStringNullOrEmpty(themePath) || !themePath.contains("style")) {
            return null;
        }
        int indx = themePath.lastIndexOf("style");
        String styleStr = null;
        if (indx != -1 && indx + 6 < themePath.length() - 1) {
            try {
                styleStr = themePath.substring(indx + 6, themePath.length() - 1);
            } catch (Exception e) {
                VLog.e(TAG, "getReuseThemePath themePath = " + themePath + ", e = " + e);
            }
        }
        if (isStringNotNullAndNotEmpty(styleStr) && "7".equals(styleStr)) {
            String themePathReuse = themePath.replace(styleStr, ModemStatusTracker.MODEM_RESET_ENABLE);
            return themePathReuse;
        }
        if (!isStringNotNullAndNotEmpty(styleStr) || !"8".equals(styleStr)) {
            return null;
        }
        String themePathReuse2 = themePath.replace(styleStr, "3");
        return themePathReuse2;
    }
}
