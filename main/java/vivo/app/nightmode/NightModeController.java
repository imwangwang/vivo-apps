package vivo.app.nightmode;

import android.app.Activity;
import android.app.ActivityManagerNative;
import android.app.Application;
import android.app.IActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.IVivoNightModeConfiguration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Binder;
import android.os.FtBuild;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.telecom.Logging.Session;
import android.text.TextUtils;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import com.vivo.content.VivoContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import vivo.app.nightmode.IVivoNightModeManager;
import vivo.app.vivocast.VivoCastUtils;
import vivo.common.AbsLcmConfigManager;

/* loaded from: classes5.dex */
public class NightModeController {
    private static ArrayList<String> BITMAP_BLACK_APP_LIST = null;
    private static final ArrayList<String> BITMAP_WHITE_APP_LIST;
    public static final boolean DEBUG;
    static final boolean DEBUG_TRACE;
    private static final boolean IS_TABLET_DEVICE;
    private static final ArrayList<String> MULTI_USER_PROCESS0_PACKAGE;
    public static final int NIGHT_MODE_AUTO = 1;
    public static final int NIGHT_MODE_INVALID = 9999;
    public static final int NIGHT_MODE_INVERT_WEB;
    public static final int NIGHT_MODE_NEVER = 0;
    public static final int NIGHT_MODE_OFF = -2;
    public static final int NIGHT_MODE_ON_LEVEL_DEFAULT = 0;
    public static final int NIGHT_MODE_ON_LEVEL_MAX = 99;
    public static final int NIGHT_MODE_ON_LEVEL_MED = 49;
    public static final int NIGHT_MODE_ON_LEVEL_MIN = 0;
    public static final int NIGHT_MODE_UNDEFINE = -1;
    private static final int PANEL_GREY_LIMIT;
    private static final String SETTINGS_IS_GAME_MODE = "is_game_mode";
    public static final String SETTINGS_KEY_NIGHT_MODE = "vivo_nightmode_used";
    public static final String SETTINGS_KEY_NIGHT_MODE_LEVEL = "vivo_nightmode_level";
    private static final String STR_GRANT_PERMISSION_ACTIVITY = "com.android.packageinstaller.permission.ui.GrantPermissionsActivity";
    private static final String STR_OS_FUNTOUCH = "Funtouch";
    private static final String STR_POP_CAMERA_SETTINGS = "com.vivo.setting.PopupCameraSetting";
    private static final float SUPPORT_TEXT_DIM_MIN_VERSION = 12.0f;
    public static final String TAG = "NightModeController";
    private static ColorMatrixColorFilter curTextColorInvertColorFilter;
    private static ColorMatrix curTextColorInvertMatrix;
    private static boolean isSupportTextDim;
    private static HashSet<String> mBuildInVivoApps;
    private static String mOsName;
    private static String mOsVersion;
    private static String mPackageName;
    private static String mResumedActivityName;
    static float sDensity;
    private static NightModeController sInstance;
    static float sWindowHeight;
    static float sWindowWidth;
    private static final boolean zeroGrayed;
    private final int NIGHT_MODE_INVERT_BITMAP;
    private final int NIGHT_MODE_INVERT_COLOR;
    private final int NIGHT_MODE_INVERT_PATCH;
    private final int NIGHT_MODE_INVERT_PATH;
    private final int NIGHT_MODE_INVERT_SHADER_COLOR;
    private final int NIGHT_MODE_INVERT_TEXT;
    public final int NIGHT_MODE_INVERT_VECTOR;
    private ColorMatrix dimColorMatrix;
    private boolean isCommonOS;
    private boolean isGreyValueRectified;
    private boolean isNightModeFeatureSupport;
    private WeakReference<Activity> mCurrentActivity;
    private NightModeAppConfigListener mNightModeAppConfigChangeListener;
    private static ColorMatrix curInvertLighterMatrix = null;
    private static ColorMatrix curInvertDarkerMatrix = null;
    private static ColorMatrixColorFilter curInvertLighterColorFilter = null;
    private static ColorMatrixColorFilter curInvertDarkerColorFilter = null;
    public static final ArrayList<String> BLACK_PACKAGE_LIST = new ArrayList<>();
    private static final boolean DEBUG_ALL = SystemProperties.getBoolean("debug.invert.all", true);
    private int mNightModeLevel = 0;
    private int mPreNightModeLevel = 0;
    private int mNightMode = -1;
    private boolean mInited = false;
    private IVivoNightModeConfiguration mNightModeConfiguration = null;
    private IVivoNightModeManager mNightModeService = null;

    static {
        NIGHT_MODE_INVERT_WEB = DEBUG_ALL ? SystemProperties.getInt("debug.invert.webview", -1) : 0;
        DEBUG = SystemProperties.getBoolean("persist.sys.debug.nightmode", false);
        DEBUG_TRACE = SystemProperties.getBoolean("persist.nightmode.debugtrace", false);
        zeroGrayed = SystemProperties.getBoolean("persist.vivo.phone.zero_gray", false);
        IS_TABLET_DEVICE = "tablet".equals(FtDeviceInfo.getDeviceType());
        MULTI_USER_PROCESS0_PACKAGE = new ArrayList<>();
        MULTI_USER_PROCESS0_PACKAGE.add("com.android.systemui");
        MULTI_USER_PROCESS0_PACKAGE.add("system");
        MULTI_USER_PROCESS0_PACKAGE.add("com.android.phone");
        mBuildInVivoApps = new HashSet<>();
        mBuildInVivoApps.add("com.vivo.childrenmode");
        mBuildInVivoApps.add("com.vivo.easyshare");
        mBuildInVivoApps.add("com.vivo.space");
        mBuildInVivoApps.add("com.android.bbk.lockscreen3");
        mBuildInVivoApps.add("com.mobile.iroaming");
        BLACK_PACKAGE_LIST.add("com.autonavi.minimap");
        BLACK_PACKAGE_LIST.add("com.tencent.map");
        BLACK_PACKAGE_LIST.add("com.chaozh.iReader");
        BLACK_PACKAGE_LIST.add("com.google.android.music");
        BLACK_PACKAGE_LIST.add("com.google.android.music:ui");
        BLACK_PACKAGE_LIST.add("com.google.android.music:main");
        BLACK_PACKAGE_LIST.add("com.google.android.videos");
        BLACK_PACKAGE_LIST.add("com.google.android.apps.photos");
        BLACK_PACKAGE_LIST.add("com.google.android.apps.nbu.files");
        BLACK_PACKAGE_LIST.add("com.google.android.marvin.talkback");
        BLACK_PACKAGE_LIST.add("com.google.android.apps.youtube.music");
        BLACK_PACKAGE_LIST.add("com.google.android.apps.tachyon");
        BLACK_PACKAGE_LIST.add("com.google.android.cellbroadcastreceiver");
        BLACK_PACKAGE_LIST.add(VivoCastUtils.CAR_NETWORKING_PACKAGE);
        BLACK_PACKAGE_LIST.add("jp.naver.line.android");
        BLACK_PACKAGE_LIST.add("com.duowan.mobile");
        BLACK_PACKAGE_LIST.add("com.xunlei.downloadprovider");
        BLACK_PACKAGE_LIST.add("com.tencent.radio");
        BLACK_PACKAGE_LIST.add("com.tencent.weread");
        BLACK_PACKAGE_LIST.add("com.alibaba.android.rimet");
        BLACK_PACKAGE_LIST.add("com.qihoo.cleandroid_cn");
        BLACK_PACKAGE_LIST.add("com.hexin.plat.android");
        BLACK_PACKAGE_LIST.add("com.soft.blued");
        BLACK_PACKAGE_LIST.add("com.youdao.dict");
        BLACK_PACKAGE_LIST.add("com.moji.mjweather");
        BLACK_PACKAGE_LIST.add("com.facebook.katana");
        BLACK_PACKAGE_LIST.add("org.videolan.vlc");
        BLACK_PACKAGE_LIST.add(VivoCastUtils.CAR_NETWORKING_PACKAGE);
        BLACK_PACKAGE_LIST.add("com.vivo.smartoffice");
        BLACK_PACKAGE_LIST.add("com.vivo.qreader");
        BLACK_PACKAGE_LIST.add("com.google.android.accessibility.switchaccess");
        BITMAP_WHITE_APP_LIST = new ArrayList<>();
        BITMAP_BLACK_APP_LIST = new ArrayList<>();
        BITMAP_WHITE_APP_LIST.add("com.taobao.taobao");
        BITMAP_BLACK_APP_LIST.add("com.vivo.space");
        BITMAP_BLACK_APP_LIST.add("com.android.filemanager");
        mOsName = null;
        mOsVersion = null;
        isSupportTextDim = false;
        curTextColorInvertMatrix = null;
        curTextColorInvertColorFilter = null;
        PANEL_GREY_LIMIT = SystemProperties.getInt(AbsLcmConfigManager.PANEL_GRAY_LIMIT, 0);
    }

    public static NightModeController getInstance() {
        if (sInstance == null || !sInstance.mInited) {
            synchronized (NightModeController.class) {
                if (sInstance == null) {
                    sInstance = new NightModeController();
                }
                if (!sInstance.mInited) {
                    sInstance.initController();
                }
            }
        }
        return sInstance;
    }

    private NightModeController() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!DEBUG_ALL) {
            i = 0;
        } else {
            i = SystemProperties.getInt("debug.invert.bitmap", -1);
        }
        this.NIGHT_MODE_INVERT_BITMAP = i;
        if (!DEBUG_ALL) {
            i2 = 0;
        } else {
            i2 = SystemProperties.getInt("debug.invert.patch", -1);
        }
        this.NIGHT_MODE_INVERT_PATCH = i2;
        if (!DEBUG_ALL) {
            i3 = 0;
        } else {
            i3 = SystemProperties.getInt("debug.invert.path", -1);
        }
        this.NIGHT_MODE_INVERT_PATH = i3;
        if (!DEBUG_ALL) {
            i4 = 0;
        } else {
            i4 = SystemProperties.getInt("debug.invert.color", -1);
        }
        this.NIGHT_MODE_INVERT_COLOR = i4;
        if (!DEBUG_ALL) {
            i5 = 0;
        } else {
            i5 = SystemProperties.getInt("debug.invert.vector", -1);
        }
        this.NIGHT_MODE_INVERT_VECTOR = i5;
        if (!DEBUG_ALL) {
            i6 = 0;
        } else {
            i6 = SystemProperties.getInt("debug.invert.shadercolor", -1);
        }
        this.NIGHT_MODE_INVERT_SHADER_COLOR = i6;
        if (!DEBUG_ALL) {
            i7 = 0;
        } else {
            i7 = SystemProperties.getInt("debug.invert.text", -1);
        }
        this.NIGHT_MODE_INVERT_TEXT = i7;
        this.dimColorMatrix = new ColorMatrix();
        this.mNightModeAppConfigChangeListener = new NightModeAppConfigListener() { // from class: vivo.app.nightmode.NightModeController.1
            AnonymousClass1() {
            }

            @Override // vivo.app.nightmode.INightModeAppConfigChangeCallback
            public void onNightModeAppStateChanged(String appName, boolean isNightModeOn) {
                if (appName != null && appName.equals(NightModeController.getPackageName())) {
                    NightModeController.this.updateNightModeAppState(isNightModeOn);
                }
                if (NightModeController.DEBUG) {
                    VLog.d("NightModeController", "night mode state changed, " + appName + ", isNightModeOn = " + isNightModeOn + ", package = " + NightModeController.getPackageName());
                }
            }
        };
        this.isGreyValueRectified = false;
    }

    private void initController() {
        try {
            if (getApplication() != null && getPackageName() != null) {
                getNightModeService();
                VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
                if (vivoSystemFrameworkFactory != null) {
                    this.mNightModeConfiguration = vivoSystemFrameworkFactory.createVivoNightModeConfiguration();
                }
                Configuration config = Resources.getSystem().getConfiguration();
                sDensity = config.densityDpi / 160.0f;
                sWindowWidth = config.screenWidthDp * sDensity;
                sWindowHeight = config.screenHeightDp * sDensity;
                this.isNightModeFeatureSupport = FtFeature.isFeatureSupport(FtFeature.FEATURE_NIGHT_MODE);
                this.isCommonOS = !"vos".equals(SystemProperties.get("ro.vivo.os.name", "unknown").toLowerCase());
                initSupportInfo();
                registerAppConfigChangeListener();
                if (isBlackList()) {
                    this.mNightMode = 0;
                    this.mInited = true;
                } else {
                    if (this.mNightMode >= 10) {
                        this.mInited = true;
                        return;
                    }
                    if (getApplication() != null) {
                        initNightMode();
                        initBitmapBlackList();
                    }
                    if (DEBUG) {
                        VLog.d("NightModeController", "init controller mode = " + this.mNightMode + ", mNightModeLevel = " + this.mNightModeLevel + ", package = " + mPackageName);
                    }
                }
            }
        } catch (Exception e) {
            VLog.e("NightModeController", "initNightMode " + mPackageName + " error : " + e.getMessage());
        }
    }

    public void updateDensityConfig(Configuration newConfig) {
        float newDensity = newConfig.densityDpi / 160.0f;
        if (Math.abs(newDensity - sDensity) >= 0.001d) {
            sDensity = newDensity;
            sWindowWidth = newConfig.screenWidthDp * sDensity;
            sWindowHeight = newConfig.screenHeightDp * sDensity;
        }
    }

    private boolean isInMultiUserProcess0List(String packageName) {
        if (MULTI_USER_PROCESS0_PACKAGE == null || packageName == null) {
            return false;
        }
        return MULTI_USER_PROCESS0_PACKAGE.contains(packageName);
    }

    public void notifyNightModeChange(int modeSetting) {
        int systemUserId;
        try {
            if (!isSupportVivoNightMode()) {
                return;
            }
            if (getApplication() != null && this.mNightMode != 0) {
                ContentResolver cr = getApplication().getContentResolver();
                int userId = cr.getUserId();
                if (userId == 999 || userId == 666) {
                    userId = 0;
                }
                int i = 1;
                if (modeSetting == 9999) {
                    this.mNightMode = Settings.System.getIntForUser(cr, SETTINGS_KEY_NIGHT_MODE, -2, userId) == 1 ? 1 : -2;
                } else {
                    this.mNightMode = modeSetting;
                }
                int intForUser = Settings.System.getIntForUser(cr, SETTINGS_KEY_NIGHT_MODE_LEVEL, 0, userId);
                this.mNightModeLevel = intForUser;
                this.mPreNightModeLevel = intForUser;
                if (isInMultiUserProcess0List(getPackageName()) && userId == 0 && (systemUserId = getCurrentSystemUser()) != 0) {
                    if (Settings.System.getIntForUser(cr, SETTINGS_KEY_NIGHT_MODE, -2, systemUserId) != 1) {
                        i = -2;
                    }
                    this.mNightMode = i;
                    int intForUser2 = Settings.System.getIntForUser(cr, SETTINGS_KEY_NIGHT_MODE_LEVEL, 0, systemUserId);
                    this.mNightModeLevel = intForUser2;
                    this.mPreNightModeLevel = intForUser2;
                }
                updateScaledColorValues();
                VLog.d("NightModeController", "notifyNightModeChange application:" + getPackageName() + " and nightmode = " + this.mNightMode + ", mNightModeLevel = " + this.mNightModeLevel);
                return;
            }
            if (DEBUG) {
                VLog.w("NightModeController", "application:" + getApplication() + " and nightmode = " + this.mNightMode + ", mNightModeLevel = " + this.mNightModeLevel);
            }
        } catch (Exception e) {
            VLog.w("NightModeController", "notify failed because of ", e);
        }
    }

    public synchronized IVivoNightModeManager getNightModeService() {
        if (this.mNightModeService == null) {
            IBinder b = ServiceManager.getService(VivoContext.NIGHTMODE_SERVICE);
            if (b == null) {
                VLog.e("NightModeController", "can't get NightModeService");
                return null;
            }
            this.mNightModeService = IVivoNightModeManager.Stub.asInterface(b);
        }
        return this.mNightModeService;
    }

    public boolean isNightMode() {
        return this.mInited && this.isNightModeFeatureSupport && this.mNightMode > 0;
    }

    public boolean isSupportVivoNightMode() {
        return this.isNightModeFeatureSupport && this.isCommonOS;
    }

    private Application getApplication() {
        return Application.getApplicationInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isBlackList() {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.nightmode.NightModeController.isBlackList():boolean");
    }

    static String getPackageName() {
        if (mPackageName == null && Application.getApplicationInstance() != null) {
            mPackageName = Application.getApplicationInstance().getApplicationInfo().processName;
        }
        return mPackageName;
    }

    private static String getResumedActivityName() {
        return mResumedActivityName;
    }

    public static void setResumedActivityName(String resumedActivityName) {
        if (!TextUtils.isEmpty(resumedActivityName)) {
            mResumedActivityName = resumedActivityName;
        }
    }

    private boolean isGoogleApps(String pkg) {
        if (!"com.google.android.youtube".equals(pkg)) {
            if (getApplication() != null && getApplication().getPackageManager().checkSignatures(pkg, "com.google.android.gsf") == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    private boolean isInstantApp() {
        if (this.mNightModeService != null) {
            return false;
        }
        try {
            boolean isInstant = getApplication().getApplicationInfo().isInstantApp();
            return isInstant;
        } catch (Exception e) {
            VLog.e("NightModeController", "get Instant Application failed! " + e.getMessage());
            return false;
        }
    }

    public boolean needForWebView() {
        try {
            if (this.mNightModeService != null) {
                return this.mNightModeService.needForWebView(getPackageName());
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean isSystemApps() {
        if (getApplication() != null) {
            if (getApplication().getApplicationInfo().isSystemApp() || getApplication().getApplicationInfo().isUpdatedSystemApp()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean isBitmapWhiteApp(String pkg) {
        return BITMAP_WHITE_APP_LIST.contains(pkg);
    }

    private boolean isBitmapBlackApp(String pkg) {
        return BITMAP_BLACK_APP_LIST.contains(pkg);
    }

    public class PaintContainer {
        public int alpha;
        public int color;
        public ColorFilter colorFilter;
        public Paint exPaint = null;
        public Shader shader;

        public PaintContainer() {
        }
    }

    public PaintContainer wrapPaint(Paint paint) {
        if (paint == null) {
            paint = new Paint();
        }
        PaintContainer container = new PaintContainer();
        container.color = paint.getColor();
        container.alpha = paint.getAlpha();
        container.shader = paint.getShader();
        container.colorFilter = paint.getColorFilter();
        container.exPaint = paint;
        return container;
    }

    public void finishDraw(PaintContainer container) {
        Paint paint;
        if (container != null && (paint = container.exPaint) != null) {
            paint.setShader(container.shader);
            paint.setAlpha(container.alpha);
            paint.setColor(container.color);
            paint.setColorFilter(container.colorFilter);
        }
    }

    public PaintContainer preDrawBitmap(int mode, Paint paint, Bitmap bitmap) {
        return preDrawBitmap(mode, paint, bitmap, false);
    }

    public PaintContainer preDrawBitmap(int mode, Paint paint, Bitmap bitmap, boolean isDrawBackground) {
        return preDrawBitmap(mode, paint, bitmap, NightModeUtils.getRect(bitmap), isDrawBackground, false);
    }

    public PaintContainer preDrawBitmap(int mode, Paint paint, Bitmap bitmap, boolean isDrawBackground, boolean isClickable) {
        return preDrawBitmap(mode, paint, bitmap, NightModeUtils.getRect(bitmap), isDrawBackground, isClickable);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:961|(1:963)(1:964)|965|(1:967)(1:968)|969|(1:971)(1:972)|973|(1:975)(1:976)|977|(1:979)(1:980)|981|(1:983)(1:984)|985|(1:987)(1:988)|989|(1:991)(1:992)|993|1617|994|(6:996|1619|997|998|1623|999)(1:1011)|1625|(7:(3:1613|1013|(8:1015|(2:1017|(3:1019|(1:1021)|1022)(6:1023|1615|1024|1025|1612|(3:1027|1028|(1:1039)(2:1040|(1:1046)(2:1047|(2:1052|1053)(1:1051))))(3:1058|1059|(1:(1:(1:(1:(2:(1:1161)(4:1156|1157|1158|(1:1160))|(2:1179|(2:1195|(1:1214)(1:1213))(1:1194))(1:1178))(2:1144|1145))(1:1119))(1:1100))(1:1092))(3:1070|(1:1072)|1073))))(2:1219|1220)|1568|1603|1569|1570|(1:1572)|1573))|(1:1342)(1:(9:1606|1243|(2:1245|(3:1247|(1:1249)|1250)(3:1251|1252|(2:1254|(1:1256)(3:1258|(1:1260)|1261))(3:1262|1263|(2:1271|(2:1278|(3:1285|1286|(1:1288)(1:1289))(3:1281|(1:1283)|1284))(1:1277))(1:1270))))(2:1290|(2:1292|(1:1297)(1:1296))(2:1298|(1:(1:(2:1315|(1:1320)(1:1319))(1:1314))(1:1310))(2:1321|(1:(1:1328)(1:1327))(2:1329|(1:1336)(1:1335)))))|1568|1603|1569|1570|(0)|1573)(1:1238))|1603|1569|1570|(0)|1573)|1229|1611|(3:1609|1545|(3:1547|1548|(1:1552)(1:1551))(2:1554|(2:1556|(1:1565)(1:1564))(1:1567)))(2:1350|(2:1380|(1:(2:1390|(2:1405|(1:1412)(1:1411))(1:1404))(2:1414|(2:1422|(1:1436)(1:1435))(1:1421)))(2:1437|(1:(1:(1:(1:(1:1499)(1:1498))(1:1489))(2:1463|(2:1468|(2:1470|(1:1472)(1:1473))(2:1474|(1:1479)(1:1478)))(1:1467)))(1:(2:1518|(1:1539)(3:1535|(1:1537)|1538))(2:1512|(1:1517)(1:1516))))(2:1442|(1:(1:1449)(1:1448))(2:1450|(1:1457)(1:1456)))))(1:(2:1355|(2:1360|(2:1369|(1:1378)(3:1374|(1:1376)|1377))(3:1365|(1:1367)|1368))(1:1359))(1:1379)))|1568) */
    /* JADX WARN: Code restructure failed: missing block: B:1541:0x0dad, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1543:0x0db1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1572:0x0e12  */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:1599:0x0e82  */
    /* JADX WARN: Removed duplicated region for block: B:1626:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v142 */
    /* JADX WARN: Type inference failed for: r6v143 */
    /* JADX WARN: Type inference failed for: r6v146 */
    /* JADX WARN: Type inference failed for: r6v147 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vivo.app.nightmode.NightModeController.PaintContainer preDrawBitmap(int r41, android.graphics.Paint r42, android.graphics.Bitmap r43, android.graphics.RectF r44, boolean r45, boolean r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.nightmode.NightModeController.preDrawBitmap(int, android.graphics.Paint, android.graphics.Bitmap, android.graphics.RectF, boolean, boolean):vivo.app.nightmode.NightModeController$PaintContainer");
    }

    private void saveBitmap(Bitmap mBitmap) throws IOException {
        FileOutputStream fos = null;
        try {
            try {
                File filePic = new File("/mnt/sdcard/nightmodedump/" + Integer.toHexString(mBitmap.getNightModeFlag()) + Session.SESSION_SEPARATION_CHAR_CHILD + System.currentTimeMillis() + ".png");
                if (DEBUG) {
                    VLog.d("NightModeController", "bitmap:" + mBitmap + "  ,filename:" + filePic.getName());
                }
                if (!filePic.exists()) {
                    filePic.getParentFile().mkdirs();
                    filePic.createNewFile();
                }
                fos = new FileOutputStream(filePic);
                mBitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                try {
                    fos.close();
                } catch (Exception e) {
                }
            } catch (Throwable th) {
                if (fos != null) {
                    try {
                        fos.close();
                    } catch (Exception e2) {
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            if (fos != null) {
                try {
                    fos.close();
                } catch (Exception e4) {
                }
            }
        }
    }

    public PaintContainer preDrawPatch(int mode, Paint paint, NinePatch patch, RectF dst, boolean isTextBackground) throws IOException {
        ColorFilter cf;
        PaintContainer container = wrapPaint(paint);
        if (this.NIGHT_MODE_INVERT_PATCH == 0) {
            return container;
        }
        if (this.NIGHT_MODE_INVERT_PATCH == 1) {
            container.exPaint.setColorFilter(getInvertDarkerColorFilter());
            return container;
        }
        if (patch == null || patch.getBitmap() == null || patch.getBitmap().isRecycled()) {
            return container;
        }
        if (mode == 21) {
            container.exPaint.setColorFilter(getInvertDarkerColorFilter());
            return container;
        }
        if (mode == 22) {
            container.exPaint.setColorFilter(getForceBlackMatrixFilter());
            return container;
        }
        Bitmap bitmap = patch.getBitmap();
        int flag = bitmap.getNightModeFlag();
        if ((flag & 16) == 0) {
            ColorFilter special = getNightColorFilter(this.mNightMode, mode);
            if (special != null) {
                container.exPaint.setColorFilter(special);
                return container;
            }
            if (!interestMode(mode)) {
                return container;
            }
            long start = 0;
            if (DEBUG_TRACE) {
                Trace.traceBegin(8L, "NightModeController#preDrawPatch");
                start = SystemClock.uptimeMillis();
            }
            if (SystemProperties.getBoolean("debug.dump.patch", false)) {
                saveBitmap(bitmap);
            }
            if ((flag & 1) == 0) {
                NightModeUtils.readBitmap(bitmap);
            }
            int flag2 = bitmap.getNightModeFlag();
            boolean fromtheme = (flag2 & 256) != 0;
            boolean isStaturation = (flag2 & 4) != 0;
            if (DEBUG) {
                VLog.d("NightModeController", "drawpatch rect=" + dst + "  bitmap rect=" + NightModeUtils.getRect(bitmap) + " saturation = " + isStaturation + "  white=" + ((flag2 & 64) != 0) + " light=" + ((flag2 & 2) != 0) + "  alpha=" + ((flag2 & 8) != 0) + "  fromtheme = " + fromtheme + " sWindowH=" + sWindowHeight);
            }
            if (isStaturation) {
                if ((flag2 & 2) != 0 || (flag2 & 64) != 0) {
                    if (("com.taobao.taobao".equals(getPackageName()) || "com.shuqi.controller".equals(getPackageName())) && (flag2 & 2) == 0 && (flag2 & 64) != 0 && (flag2 & 8) == 0 && !fromtheme && !NightModeUtils.checkRect(dst, 400)) {
                        cf = NightModeUtils.KEEP_PATCH_COLOR_FILTER;
                    } else {
                        cf = getInvertLighterColorFilter();
                    }
                } else if ((flag2 & 8) == 0 || NightModeUtils.getColorOfNinePatch(patch) != 0) {
                    if ("com.xunlei.downloadprovider".equals(getPackageName()) && isStaturation && (flag2 & 64) == 0 && (flag2 & 2) == 0 && (flag2 & 8) == 0 && NightModeUtils.checkRect(dst, 205, 30)) {
                        cf = getInvertLighterColorFilter();
                    } else {
                        cf = NightModeUtils.TO_DARKER_COLOR_FILTER;
                    }
                } else {
                    cf = NightModeUtils.KEEP_PATCH_COLOR_FILTER;
                }
            } else if (NightModeUtils.checkLineRect(dst) || NightModeUtils.checkIconRect(dst)) {
                if ((flag2 & 64) != 0) {
                    if (NightModeUtils.checkSliptLineRect(dst) || !NightModeUtils.checkLineRect(dst) || !NightModeUtils.checkIconRect(dst)) {
                        if ("com.xunlei.downloadprovider".equals(getPackageName()) && (flag2 & 8) != 0 && !fromtheme && NightModeUtils.checkRectangle(dst)) {
                            return container;
                        }
                        if (("com.google.android.apps.wellbeing".equals(getPackageName()) || "com.p1.mobile.putong".equals(getPackageName()) || "com.mt.mtxx.mtxx".equals(getPackageName())) && (flag2 & 64) != 0 && (flag2 & 2) != 0 && (flag2 & 8) != 0 && NightModeUtils.checkRectangle(dst)) {
                            if (NightModeUtils.checkRect(dst, 28)) {
                                return container;
                            }
                            cf = NightModeUtils.TO_DARKER_COLOR_FILTER;
                        } else {
                            if ("com.ss.android.article.video".equals(getPackageName()) && !isStaturation && (flag2 & 64) != 0 && (flag2 & 2) != 0 && (flag2 & 8) != 0 && NightModeUtils.checkRect(NightModeUtils.getRect(bitmap), 16, 11)) {
                                return container;
                            }
                            if ("com.dianping.v1".equals(getPackageName()) && !isStaturation && (flag2 & 64) != 0 && (flag2 & 2) != 0 && (flag2 & 8) != 0 && NightModeUtils.checkRect(NightModeUtils.getRect(bitmap), 24, 24)) {
                                return container;
                            }
                            if ("com.taobao.taobao".equals(getPackageName()) && !isStaturation && (flag2 & 64) != 0 && (flag2 & 2) != 0 && (flag2 & 8) != 0 && NightModeUtils.checkRect(NightModeUtils.getRect(bitmap), 30, 30)) {
                                return container;
                            }
                            cf = getInvertLighterColorFilter();
                        }
                    } else {
                        cf = NightModeUtils.TO_DARKER_COLOR_FILTER;
                    }
                } else if (isSystemApps() && (flag2 & 64) == 0 && (flag2 & 2) == 0 && (flag2 & 8) == 0 && !fromtheme && NightModeUtils.getRect(bitmap).width() <= sDensity && NightModeUtils.getRect(bitmap).height() <= sDensity) {
                    cf = NightModeUtils.TO_DARKER_COLOR_FILTER;
                } else {
                    cf = getInvertDarkerColorFilter();
                }
            } else if ((flag2 & 2) != 0 || (flag2 & 64) != 0 || ((flag2 & 8) != 0 && NightModeUtils.getColorOfNinePatch(patch) == 0)) {
                cf = getInvertLighterColorFilter();
            } else {
                cf = NightModeUtils.TO_DARKER_COLOR_FILTER;
            }
            container.exPaint.setColorFilter(cf);
            if (DEBUG_TRACE) {
                VLog.d("NightModeController", "preDrawPatch cost = " + (SystemClock.uptimeMillis() - start));
                Trace.traceEnd(8L);
            }
            return container;
        }
        return container;
    }

    public int preDrawColor(int mode, int color) {
        ColorMatrix cm;
        if (this.NIGHT_MODE_INVERT_SHADER_COLOR == 0) {
            return color;
        }
        if (this.NIGHT_MODE_INVERT_SHADER_COLOR == 1) {
            return NightModeUtils.getFilterColor(color, getInvertDarkerMatrix());
        }
        if (mode == 21) {
            return NightModeUtils.getFilterColor(color, getInvertDarkerMatrix());
        }
        if (mode == 22) {
            return NightModeUtils.getFilterColor(color, NightModeUtils.FORCE_TO_BLACK_MATRIX);
        }
        ColorMatrix cm2 = getNightMatrix(this.mNightMode, mode);
        if (cm2 != null) {
            return NightModeUtils.getFilterColor(color, cm2);
        }
        if (!interestMode(mode) || color == 0) {
            return color;
        }
        if (!NightModeUtils.isLightColor(color)) {
            return NightModeUtils.getFilterColor(color, NightModeUtils.DIM_MATRIX);
        }
        if (NightModeUtils.haveSaturation(false, color)) {
            cm = NightModeUtils.DIM_MATRIX;
        } else {
            cm = getInvertLighterMatrix();
        }
        return NightModeUtils.getFilterColor(color, cm);
    }

    public int[] preDrawColors(boolean isText, int[] colors) {
        if ((isSupportVivoNightMode() && !isNightMode()) || colors == null || this.NIGHT_MODE_INVERT_COLOR == 0) {
            return colors;
        }
        int[] result = new int[colors.length];
        for (int i = 0; i < colors.length; i++) {
            if (isText) {
                result[i] = invertTextColor(colors[i]);
            } else {
                result[i] = preDrawColor(-1, colors[i]);
            }
        }
        return result;
    }

    public PaintContainer preDrawColors(int mode, Paint paint, int[] colors) {
        PaintContainer container = wrapPaint(paint);
        if (this.NIGHT_MODE_INVERT_COLOR == 0) {
            return container;
        }
        if (this.NIGHT_MODE_INVERT_COLOR == 1) {
            container.exPaint.setColorFilter(getInvertDarkerColorFilter());
            return container;
        }
        if (mode == 21) {
            container.exPaint.setColorFilter(getInvertDarkerColorFilter());
            return container;
        }
        if (mode == 22) {
            container.exPaint.setColorFilter(getForceBlackMatrixFilter());
            return container;
        }
        ColorFilter special = getNightColorFilter(this.mNightMode, mode);
        if (special != null) {
            container.exPaint.setColorFilter(special);
            return container;
        }
        if (!interestMode(mode) || paint.getColorFilter() != null) {
            return container;
        }
        container.exPaint.setColorFilter(NightModeUtils.TO_DARKER_COLOR_FILTER);
        return container;
    }

    public PaintContainer preDrawColor(int mode, boolean textviewBackground, Paint paint, boolean isClickable) {
        return preDrawColor(mode, textviewBackground, paint, NightModeUtils.getRect(0.0f, 0.0f, sWindowWidth, sWindowHeight), isClickable);
    }

    public PaintContainer preDrawColor(int mode, boolean textviewBackground, Paint paint, RectF dst, boolean isClickable) {
        return preDrawColor(mode, textviewBackground, paint, dst, false, isClickable);
    }

    /* JADX WARN: Removed duplicated region for block: B:353:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x03c5 A[Catch: all -> 0x0544, TryCatch #1 {all -> 0x0544, blocks: (B:490:0x041b, B:496:0x042d, B:498:0x043f, B:515:0x049b, B:499:0x0444, B:501:0x044e, B:503:0x0460, B:505:0x0469, B:506:0x046e, B:508:0x047a, B:510:0x0488, B:513:0x0494, B:514:0x0499, B:487:0x0409, B:488:0x040d, B:453:0x036d, B:459:0x0381, B:461:0x038b, B:463:0x0395, B:465:0x03a3, B:467:0x03b1, B:469:0x03c1, B:470:0x03c5, B:472:0x03d1, B:478:0x03eb, B:479:0x03ef, B:523:0x04d8, B:525:0x04de), top: B:549:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x03ef A[Catch: all -> 0x0544, TryCatch #1 {all -> 0x0544, blocks: (B:490:0x041b, B:496:0x042d, B:498:0x043f, B:515:0x049b, B:499:0x0444, B:501:0x044e, B:503:0x0460, B:505:0x0469, B:506:0x046e, B:508:0x047a, B:510:0x0488, B:513:0x0494, B:514:0x0499, B:487:0x0409, B:488:0x040d, B:453:0x036d, B:459:0x0381, B:461:0x038b, B:463:0x0395, B:465:0x03a3, B:467:0x03b1, B:469:0x03c1, B:470:0x03c5, B:472:0x03d1, B:478:0x03eb, B:479:0x03ef, B:523:0x04d8, B:525:0x04de), top: B:549:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0556  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vivo.app.nightmode.NightModeController.PaintContainer preDrawColor(int r28, boolean r29, android.graphics.Paint r30, android.graphics.RectF r31, boolean r32, boolean r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.nightmode.NightModeController.preDrawColor(int, boolean, android.graphics.Paint, android.graphics.RectF, boolean, boolean):vivo.app.nightmode.NightModeController$PaintContainer");
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vivo.app.nightmode.NightModeController.PaintContainer preDrawPath(int r26, android.graphics.Paint r27, android.graphics.Path r28, android.graphics.RectF r29, boolean r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.nightmode.NightModeController.preDrawPath(int, android.graphics.Paint, android.graphics.Path, android.graphics.RectF, boolean):vivo.app.nightmode.NightModeController$PaintContainer");
    }

    public PaintContainer preDrawText(int mode, String text, Paint paint) {
        PaintContainer container = wrapPaint(paint);
        ColorFilter special = getNightColorFilter(this.mNightMode, mode);
        if (DEBUG) {
            VLog.d("NightModeController", "NightMode=" + this.mNightMode + " NightModeLevel=" + this.mNightModeLevel + "  drawtext:" + text + " mode=" + mode + " color=" + Integer.toHexString(container.color) + "  package=" + getPackageName(), new RuntimeException().fillInStackTrace());
        }
        if (this.NIGHT_MODE_INVERT_TEXT == 0) {
            return container;
        }
        if (this.NIGHT_MODE_INVERT_TEXT == 1) {
            container.exPaint.setColor(NightModeUtils.getFilterColor(container.color, NightModeUtils.INVERT_MATRIX));
            return container;
        }
        if (mode == 21) {
            container.exPaint.setColor(NightModeUtils.getFilterColor(container.color, NightModeUtils.INVERT_MATRIX));
            return container;
        }
        if (special != null) {
            container.exPaint.setColorFilter(special);
            return container;
        }
        if (NightModeUtils.isLightColor(container.color) || !interestMode(mode) || NightModeUtils.haveSaturation(true, container.color)) {
            return container;
        }
        if (container.shader != null) {
            container.exPaint.setShader(container.shader.copyShader(true));
            return container;
        }
        container.exPaint.setColor(invertTextColor(container.color));
        container.exPaint.clearShadowLayer();
        return container;
    }

    public ColorFilter preDrawVector(int mode, ColorFilter colorFilter, boolean haveSaturation) {
        ColorMatrix cm;
        ColorMatrix cm2;
        ColorFilter filter = getNightColorFilter(this.mNightMode, mode);
        if (filter != null) {
            return filter;
        }
        if (this.NIGHT_MODE_INVERT_VECTOR == 0) {
            return colorFilter;
        }
        if (this.NIGHT_MODE_INVERT_VECTOR == 1) {
            return getInvertDarkerColorFilter();
        }
        if (mode == 21) {
            return getInvertDarkerColorFilter();
        }
        if (mode == 22) {
            return getForceBlackMatrixFilter();
        }
        if (!interestMode(mode)) {
            return colorFilter;
        }
        if (DEBUG) {
            VLog.d("NightModeController", "NightMode=" + this.mNightMode + " NightModeLevel=" + this.mNightModeLevel + "  drawvector mode=" + mode + "  filter=" + colorFilter + " satu=" + haveSaturation);
        }
        if (colorFilter instanceof PorterDuffColorFilter) {
            PorterDuffColorFilter colFil = (PorterDuffColorFilter) colorFilter;
            if (DEBUG) {
                VLog.d("NightModeController", "drawvector getMode = " + colFil.getMode() + "  color=" + Integer.toHexString(colFil.getColor()));
            }
            if (colFil.getMode() == PorterDuff.Mode.SRC_IN) {
                if (NightModeUtils.haveSaturation(false, colFil.getColor()) || NightModeUtils.isLightColor(colFil.getColor())) {
                    cm2 = NightModeUtils.DARKER_MATRIX;
                } else {
                    cm2 = getInvertDarkerMatrix();
                }
                int newColor = NightModeUtils.getFilterColor(colFil.getColor(), cm2);
                return new PorterDuffColorFilter(newColor, colFil.getMode());
            }
        } else if (colorFilter instanceof BlendModeColorFilter) {
            BlendModeColorFilter colFil2 = (BlendModeColorFilter) colorFilter;
            if (colFil2.getMode() == BlendMode.SRC_IN) {
                if (NightModeUtils.haveSaturation(false, colFil2.getColor()) || NightModeUtils.isLightColor(colFil2.getColor())) {
                    cm = NightModeUtils.DARKER_MATRIX;
                } else {
                    cm = getInvertDarkerMatrix();
                }
                int newColor2 = NightModeUtils.getFilterColor(colFil2.getColor(), cm);
                return new BlendModeColorFilter(newColor2, colFil2.getMode());
            }
        }
        return colorFilter;
    }

    private boolean interestMode(int mode) {
        return (mode == 0 || mode == -2 || mode >= 10) ? false : true;
    }

    public boolean isDisabledPackage(String pkg) {
        try {
            if (getNightModeService() != null) {
                return this.mNightModeService.isDisableNightMode(pkg);
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public void enableNightModeForPackage(String pkg, boolean enable) {
        try {
            if (getNightModeService() != null) {
                this.mNightModeService.enableNightMode(pkg, enable, true);
            }
        } catch (Exception e) {
        }
    }

    private ColorMatrix getNightMatrix(int nightMode, int mode) {
        if (nightMode >= 10) {
            mode = nightMode;
        }
        switch (mode) {
            case 10:
                return NightModeUtils.INVERT_MATRIX;
            case 11:
                return NightModeUtils.DIM_MATRIX;
            case 12:
                return getInvertLighterMatrix();
            case 20:
                return getTitleInvertMatrix();
            default:
                return null;
        }
    }

    private ColorFilter getNightColorFilter(int nightMode, int mode) {
        if (nightMode >= 10) {
            mode = nightMode;
        }
        switch (mode) {
            case 10:
                return NightModeUtils.INVERT_COLOR_FILTER;
            case 11:
                return NightModeUtils.DIM_COLOR_FILTER;
            case 12:
                return getInvertLighterColorFilter();
            case 20:
                return getTitleInvertColorFilter();
            default:
                return null;
        }
    }

    private int getNightModeLevel() {
        if (this.mNightModeLevel < 0 || this.mNightModeLevel > 99) {
            return 0;
        }
        return this.mNightModeLevel;
    }

    private float getCurLevelColorMatrixOffset(float lightest, float darkest) {
        int level = getNightModeLevel();
        float offset_span = lightest - darkest;
        float offset = lightest - ((level * offset_span) / 99.0f);
        return offset;
    }

    private ColorMatrix getCurLevelColorMatrix(ColorMatrix colorMatrix, float offset) {
        ColorMatrix cm = new ColorMatrix(colorMatrix);
        float[] array = cm.getArray();
        array[14] = offset;
        array[9] = offset;
        array[4] = offset;
        cm.set(array);
        return cm;
    }

    private void updateScaledColorValues() {
        updateLimitedGreyValue();
        float curLevelColorMatrixOffset = getCurLevelColorMatrixOffset(NightModeUtils.INVERT_MATRIX_OFFSET_LIGHTEST, 127.5f);
        float curLevelTextColorMatrixOffset = getCurLevelColorMatrixOffset(204.0f, 235.0f);
        curInvertLighterMatrix = getCurLevelColorMatrix(NightModeUtils.INVERT_LIGHTER_MATRIX_LIGHTEST, curLevelColorMatrixOffset);
        curInvertDarkerMatrix = getCurLevelColorMatrix(NightModeUtils.INVERT_DARKER_MATRIX_LIGHTEST, curLevelColorMatrixOffset);
        curInvertLighterColorFilter = NightModeUtils.INVERT_LIGHTER_COLOR_FILTER;
        curInvertLighterColorFilter.setColorMatrix(curInvertLighterMatrix);
        curInvertDarkerColorFilter = NightModeUtils.INVERT_DARKER_COLOR_FILTER;
        curInvertDarkerColorFilter.setColorMatrix(curInvertDarkerMatrix);
        curTextColorInvertMatrix = getCurLevelColorMatrix(NightModeUtils.TEXT_INVERT_MATRIX, curLevelTextColorMatrixOffset);
        curTextColorInvertColorFilter = NightModeUtils.TEXT_INVERT_COLOR_FILTER;
        curTextColorInvertColorFilter.setColorMatrix(curTextColorInvertMatrix);
    }

    public ColorMatrix getInvertLighterMatrix() {
        return curInvertLighterMatrix;
    }

    public ColorMatrix getInvertDarkerMatrix() {
        return curInvertDarkerMatrix;
    }

    public ColorMatrixColorFilter getForceBlackMatrixFilter() {
        return NightModeUtils.FORCE_BLACK_COLOR_FILTER;
    }

    public ColorMatrixColorFilter getInvertLighterColorFilter() {
        return curInvertLighterColorFilter;
    }

    public ColorMatrixColorFilter getInvertDarkerColorFilter() {
        return curInvertDarkerColorFilter;
    }

    public boolean isInvertLighterColorFilter(ColorFilter filter) {
        return filter == curInvertLighterColorFilter;
    }

    public boolean isInvertDarkerColorFilter(ColorFilter filter) {
        return filter == curInvertDarkerColorFilter;
    }

    public void setNightModeLevel(Context cts, int level) {
        if (level < 0 || level > 99 || level == this.mNightModeLevel) {
            return;
        }
        if (zeroGrayed) {
            level = 99;
        }
        this.mPreNightModeLevel = this.mNightModeLevel;
        this.mNightModeLevel = level;
        ContentResolver cr = cts.getContentResolver();
        int userId = cr.getUserId();
        if (userId == 999) {
            userId = 0;
        }
        Settings.System.putIntForUser(cr, SETTINGS_KEY_NIGHT_MODE_LEVEL, this.mNightModeLevel, userId);
        if (isSupportVivoNightMode() && isNightMode()) {
            this.mPreNightModeLevel = this.mNightModeLevel;
            setNightModeLevel();
            updateScaledColorValues();
        }
    }

    public void updateNightModeConfiguration() {
        if (this.mNightModeConfiguration != null) {
            updateNightModeConfiguration(this.mNightModeConfiguration);
        }
    }

    public float getInvertMatrixOffsetDarkest() {
        return 127.5f;
    }

    public float getInvertMatrixOffsetLightest() {
        return NightModeUtils.INVERT_MATRIX_OFFSET_LIGHTEST;
    }

    public int getNightModeLevelDuration() {
        return 99;
    }

    private void setNightModeLevel() {
        if (this.mNightModeConfiguration != null) {
            this.mNightModeConfiguration.setNightModeLevel(this.mNightModeLevel);
        }
    }

    private boolean updateNightModeConfiguration(IVivoNightModeConfiguration newConfiguration) {
        IActivityManager am = ActivityManagerNative.getDefault();
        if (am != null) {
            long token = Binder.clearCallingIdentity();
            try {
                Configuration config = am.getConfiguration();
                config.nightModeConfig = newConfiguration;
                am.updateConfiguration(config);
                Binder.restoreCallingIdentity(token);
                return true;
            } catch (RemoteException e) {
                Binder.restoreCallingIdentity(token);
                return false;
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(token);
                throw th;
            }
        }
        return true;
    }

    private boolean isResumedActivity(String pkgName, String... activityName) {
        try {
            if (!TextUtils.isEmpty(getResumedActivityName()) && !TextUtils.isEmpty(pkgName) && pkgName.equals(getPackageName())) {
                boolean res = false;
                for (String s : activityName) {
                    if (!TextUtils.isEmpty(s)) {
                        res |= s.equals(getResumedActivityName());
                    }
                }
                return res;
            }
        } catch (Exception e) {
        }
        return false;
    }

    private int getCurrentSystemUser() {
        try {
            if (getNightModeService() != null) {
                return this.mNightModeService.getCurrentSystemUser();
            }
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isActivityIgnoreInNightMode(ComponentName activity) {
        try {
            if (!NightModeUtils.isActivityIgnoreInNightMode(activity)) {
                if (getNightModeService() == null) {
                    return false;
                }
                if (!this.mNightModeService.isInlineWhiteActivityList(activity)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            VLog.w("NightModeController", "isActivityIgnoreInNightMode", e);
            return false;
        }
    }

    public boolean isForceAppEnabled(String pkg) {
        try {
            if (getNightModeService() != null) {
                return this.mNightModeService.isForceAppEnabled(pkg);
            }
            return false;
        } catch (Exception e) {
            VLog.w("NightModeController", "isForceAppEnabled", e);
            return false;
        }
    }

    public ColorMatrixColorFilter getTransparentColorFilter() {
        return NightModeUtils.TRANSPARENT_COLOR_FILTER;
    }

    /* renamed from: vivo.app.nightmode.NightModeController$1 */
    class AnonymousClass1 extends NightModeAppConfigListener {
        AnonymousClass1() {
        }

        @Override // vivo.app.nightmode.INightModeAppConfigChangeCallback
        public void onNightModeAppStateChanged(String appName, boolean isNightModeOn) {
            if (appName != null && appName.equals(NightModeController.getPackageName())) {
                NightModeController.this.updateNightModeAppState(isNightModeOn);
            }
            if (NightModeController.DEBUG) {
                VLog.d("NightModeController", "night mode state changed, " + appName + ", isNightModeOn = " + isNightModeOn + ", package = " + NightModeController.getPackageName());
            }
        }
    }

    private void registerAppConfigChangeListener() {
        try {
            if (isSupportTextDim() && getNightModeService() != null) {
                this.mNightModeService.registerNightModeAppConfigChangedListener(this.mNightModeAppConfigChangeListener);
            }
        } catch (Exception e) {
            VLog.w("NightModeController", "register config change listener error", e);
        }
    }

    private void initSupportInfo() {
        try {
            mOsName = FtBuild.getOsName();
            mOsVersion = FtBuild.getOsVersion();
            if (mOsName != null && mOsVersion != null) {
                isSupportTextDim = STR_OS_FUNTOUCH.equals(mOsName) && Float.valueOf(mOsVersion).floatValue() >= SUPPORT_TEXT_DIM_MIN_VERSION;
            }
        } catch (Exception e) {
            VLog.d("NightModeController", "init support info failed " + e);
        }
    }

    public static boolean isSupportTextDim() {
        return isSupportTextDim;
    }

    public static int invertTextColor(int color) {
        if (NightModeUtils.haveSaturation(true, color)) {
            return NightModeUtils.getFilterColor(color, NightModeUtils.DARKER_MATRIX);
        }
        if (NightModeUtils.SPECIAL_TEXT_LIST.contains(getPackageName())) {
            if (Color.red(color) < 48) {
                return NightModeUtils.getFilterColor(color, NightModeUtils.INVERT_MATRIX);
            }
            if (Color.red(color) > 120 && Color.red(color) < 144) {
                return NightModeUtils.getFilterColor(color, NightModeUtils.DIM_MATRIX);
            }
            return NightModeUtils.getFilterColor(color, NightModeUtils.TEXT_TO_DARKER_MATRIX);
        }
        if (NightModeUtils.isLightColor(color)) {
            return NightModeUtils.getFilterColor(color, NightModeUtils.LIGHTER_MATRIX);
        }
        return NightModeUtils.getFilterColor(color, isSupportTextDim() ? curTextColorInvertMatrix : NightModeUtils.INVERT_MATRIX);
    }

    public Map<String, Boolean> getNightModeThirdAppMap() {
        try {
            if (isSupportTextDim() && getNightModeService() != null) {
                return this.mNightModeService.getNightModeThirdAppMap();
            }
            return null;
        } catch (Exception e) {
            VLog.w("NightModeController", "get night mode third app list error", e);
            return null;
        }
    }

    public boolean enableThirdAppNightMode(String pkgName) {
        try {
            if (isSupportTextDim() && getNightModeService() != null) {
                return this.mNightModeService.enableThirdAppNightMode(pkgName);
            }
            return false;
        } catch (Exception e) {
            VLog.w("NightModeController", "enable third app night mode", e);
            return false;
        }
    }

    public boolean disableThirdAppNightMode(String pkgName) {
        try {
            if (isSupportTextDim() && getNightModeService() != null) {
                return this.mNightModeService.disableThirdAppNightMode(pkgName);
            }
            return false;
        } catch (Exception e) {
            VLog.w("NightModeController", "disable third app night mode", e);
            return false;
        }
    }

    private void initNightMode() {
        ContentResolver contentResolver = getApplication().getContentResolver();
        if (contentResolver != null) {
            int userId = contentResolver.getUserId();
            if (userId == 999 || userId == 666) {
                userId = 0;
            }
            this.mNightMode = Settings.System.getIntForUser(contentResolver, SETTINGS_KEY_NIGHT_MODE, -2, userId) == 1 ? 1 : -2;
            int intForUser = zeroGrayed ? 99 : Settings.System.getIntForUser(contentResolver, SETTINGS_KEY_NIGHT_MODE_LEVEL, 0, userId);
            this.mNightModeLevel = intForUser;
            this.mPreNightModeLevel = intForUser;
            updateScaledColorValues();
            this.mInited = true;
        }
    }

    private void initBitmapBlackList() {
        try {
            ApplicationInfo info = getApplication().getPackageManager().getApplicationInfo(getPackageName(), 128);
            if (info != null && info.metaData != null) {
                boolean isblack = info.metaData.getBoolean("android.vivo_nightmode_bitmap_support", true);
                if (!isblack) {
                    BITMAP_BLACK_APP_LIST.add(info.packageName);
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            VLog.e("NightModeController", "initBitmapBlackList failed! " + e.getMessage());
        }
    }

    public void updateNightModeAppState(boolean isEnabled) {
        try {
            if (isEnabled) {
                initNightMode();
            } else {
                this.mNightMode = 0;
                this.mInited = true;
            }
            VLog.d("NightModeController", "update night mode state, pkg = " + getPackageName() + ", state = " + isEnabled);
        } catch (Exception e) {
            VLog.w("NightModeController", "update process night mode error " + e);
        }
    }

    public ColorMatrix getTitleInvertMatrix() {
        return curTextColorInvertMatrix;
    }

    public ColorMatrixColorFilter getTitleInvertColorFilter() {
        return curTextColorInvertColorFilter;
    }

    private boolean updateLimitedGreyValue() {
        if (PANEL_GREY_LIMIT == 0 || this.isGreyValueRectified) {
            return false;
        }
        try {
            if (getNightModeService() != null) {
                boolean isRectifyGreyValueFinished = this.mNightModeService.isRectifyGreyValueFinished();
                if (!isRectifyGreyValueFinished) {
                    return false;
                }
                float limitedGreyValue = this.mNightModeService.getLimitedGreyValue();
                NightModeUtils.INVERT_MATRIX_OFFSET_LIGHTEST = limitedGreyValue;
                float[] matrixArray = NightModeUtils.INVERT_LIGHTER_MATRIX_LIGHTEST.getArray();
                float f = NightModeUtils.INVERT_MATRIX_OFFSET_LIGHTEST;
                matrixArray[14] = f;
                matrixArray[9] = f;
                matrixArray[4] = f;
                NightModeUtils.INVERT_LIGHTER_MATRIX_LIGHTEST.set(matrixArray);
                NightModeUtils.INVERT_DARKER_MATRIX_LIGHTEST.set(matrixArray);
                NightModeUtils.INVERT_DARKER_COLOR_FILTER.setColorMatrix(NightModeUtils.INVERT_DARKER_MATRIX_LIGHTEST);
                NightModeUtils.INVERT_LIGHTER_COLOR_FILTER.setColorMatrix(NightModeUtils.INVERT_LIGHTER_MATRIX_LIGHTEST);
                this.isGreyValueRectified = true;
                return true;
            }
        } catch (Exception e) {
            VLog.w("NightModeController", "update limited grey value error", e);
        }
        return false;
    }

    public String getNightCssString() throws RemoteException {
        Map<String, Boolean> list;
        String pkgName = getPackageName();
        long token = Binder.clearCallingIdentity();
        String res = null;
        try {
            try {
                list = getNightModeThirdAppMap();
            } catch (Exception e) {
                VLog.e("NightModeController", "getNightCssString fail, msg = " + e.getMessage());
            }
            if (!list.containsKey(pkgName)) {
                return null;
            }
            res = this.mNightModeService.getNightCssString();
            return res;
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    public void saveDarkModeStatusForMultiLand(String dbName, int state, int uid) {
        try {
            if (getNightModeService() != null) {
                this.mNightModeService.saveDarkModeStatusForMultiLand(dbName, state, uid);
            }
        } catch (Exception e) {
            VLog.w("NightModeController", "saveDarkModeStatusForMultiLand error, " + e);
        }
    }

    public int mapNightModeSetting(int mode) {
        if (mode == 32) {
            return 1;
        }
        if (mode == 16) {
            return -2;
        }
        return -1;
    }
}
