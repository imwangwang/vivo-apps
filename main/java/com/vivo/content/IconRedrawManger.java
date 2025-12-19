package com.vivo.content;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaMetrics;
import android.net.Uri;
import android.os.FtBuild;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.telecom.Logging.Session;
import android.telephony.ModemStatusTracker;
import android.telephony.ims.RcsContactPresenceTuple;
import android.text.TextUtils;
import android.util.FtDeviceInfo;
import android.widget.IVigourTierConfig;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXException;
import vivo.app.VivoFrameworkFactory;
import vivo.app.themeicon.AbsThemeIconManager;
import vivo.app.themeicon.IconColorListener;
import vivo.common.AbsVivoColorManager;

/* loaded from: classes5.dex */
public class IconRedrawManger {
    private static final float AICONZOOMFACTOR = 0.85f;
    private static final float AICONZOOMFACTOR_CLARO = 0.75f;
    private static final int ALPHA_REF = 200;
    private static final int BITMAP_MAX_SIZE = 104857600;
    private static final String CURRENT_DESKTOP_TYPE = "current_desktop_type";
    private static final String DATA_DOWNLOAD_PATH = "/data/bbkcore/download/simpleResApk/";
    private static final String DB_EXPLORE_THEME_ICONS_RADIUS_STYLE = "explore_theme_icons_radius_style";
    private static final String DB_MONOCHROME_MODE = "themed_icon_enabled";
    private static final String DB_Theme_Icons_Radius_Explore = "theme_icons_radius_explore";
    private static final int DEFAULT_DESKTOP_TYPE = 0;
    private static final int DEFAULT_EXPLORE_STYLE = 1;
    private static final int DEFAULT_STYLE = 1;
    private static final int EXPLORE_DESKTOP_TYPE = 1;
    private static final String FLIP_DIALER_ACTIVITYNAME = "com.android.dialer.flip.ui.missedcall.SpeedDialCardActivity";
    private static final int Fos_Circle = 0;
    private static final int Fos_Default = -1;
    private static final int Fos_Rectangle_Stage1 = 1;
    private static final int Fos_Rectangle_Stage2 = 2;
    private static final int ICON_COLOR_MODE_OFF = 0;
    private static final boolean IS_OS_4_0;
    private static final int MASK_MODE_0 = 0;
    private static final int MASK_MODE_1 = 1;
    private static final String MonoApkName = "MonochromeIcons.apk";
    private static final String MonoApkPackageName = "com.vivo.monochromeicons";
    private static final String MonoApkPath = "/system/app/MonochromeIcons/";
    private static final String PACKAGENAME_PODCASTS = "com.google.android.apps.podcasts";
    private static final int SALPHATHRESHOLD = 100;
    private static final int STYLE_MELLOW = 2;
    private static final int STYLE_OPEN = 0;
    private static final int STYLE_RECTANGLE = 1;
    private static final String SYSTEM_SIMPLEICONTHEMERES_PATH = "/system/app/SimpleIconThemeRes/";
    private static final String SimpleApkName = "SimpleIconThemeRes.apk";
    private static final String SimpleApkPackageName = "com.vivo.simpleiconthemeres";
    private static final String TAG = "IconRedrawManger";
    private static final String THEME_ICONS_STYLE = "theme_icons_style";
    private static final String THEME_ICONS_STYLE_EXPLORE = "theme_icons_style_explore";
    private static final HashSet<String> mDynamicIconSet;
    private static IconRedrawManger mInstance;
    private static final HashSet<String> mOperatorPackageNameSet;
    private Context mContext;
    private DefaultIconRedraw mDefaultIconRedraw;
    private int mDefaultVariableIconRadius;
    private float mDensity;
    private Drawable mIconBgDrawable;
    private int mIconBgHeight;
    private int mIconBgWidth;
    private float mIconBorderWidth;
    private int mIconContentHeight;
    private int mIconContentWidth;
    private int mIconHeight;
    private int mIconLeftOffset;
    private int mIconMaskHeight;
    private int mIconMaskWidth;
    private Bitmap mIconMonsterBorderBitmap;
    private int mIconSize;
    private int mIconTextureHeight;
    private int mIconTextureWidth;
    private int mIconTopOffset;
    private int mIconWidth;
    private int mIconWithBgHeight;
    private int mIconWithBgWidth;
    private boolean mIconsNeedRedraw;
    private boolean mIsP3ColorSupport;
    private int mOldThemeId;
    private int mRoundIconRadius;
    private String mSourcePackageName;
    private boolean mStandardShape;
    private AbsThemeIconManager mThemeIconManager;
    private boolean mThemeSupportIconRaduisChange;
    private int mVariableIconMaxRadius2;
    private int mVariableIconRadius;
    private String mVariableiconradiusthemenum;
    private boolean mVivoStyleTheme;
    private int sMonsteruiVersion;
    private static final Object SLOCK = new Object();
    private static final boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    private static final boolean OVERSEA = SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    private static final boolean mIsZeissProject = ModemStatusTracker.MODEM_RESET_ENABLE.equals(SystemProperties.get("ro.sys.vivo.zeiss", "-1"));
    private static int IQOO_ALIEN_RADIUS_STATUS = -10;
    private static final ComponentName CONTACT_DIALER = new ComponentName(ContactsContract.AUTHORITY, "com.android.dialer.TwelveKeyDialer");
    private static final String DEVICETYPE = FtDeviceInfo.getDeviceType();
    private static final boolean IS_TABLET_DEVICE = "tablet".equalsIgnoreCase(DEVICETYPE);
    private static final boolean IS_FLIP_DEVICE = "flip".equalsIgnoreCase(DEVICETYPE);
    private static final boolean IS_PHONE_DEVICE = "phone".equalsIgnoreCase(DEVICETYPE);
    private static final HashSet<String> mActivityIconSet = new HashSet<>();
    private boolean mIsOriginOsTheme = false;
    private boolean mOpenTheme = false;
    private final int mDefaultIconRadius = 10;
    private int mVariableIconMinRadius = -1;
    private int mVariableIconMaxRadius = -1;
    private int mSecondVariableIconRadius = 30;
    private int mThirdVariableIconRadius = 30;
    private int mFourthVariableIconRadius = 30;
    private float mMonsterBorderWidth = 5.0f;
    private IconTemplate[] mIconTemplates = new IconTemplate[3];
    private int mAlienIconRadiusThreshold = 11;
    private int mStyleMode = -1;
    private int mDesktopType = -1;
    private List<String> mNoInterceptActivityIconList = Arrays.asList("com.vivo.appstore.desktopfolder.DesktopFolderNewGameActivity", "com.vivo.appstore.desktopfolder.DesktopFolderNewAppActivity", "com.vivo.apprecommend.desktopfolder.DesktopFolderNewAppActivity", "com.vivo.apprecommend.desktopfolder.DesktopFolderNewGameActivity");
    private int mUserId = 0;
    private String mThemePtah = null;
    private boolean isUseThemeIconByUser = true;
    private final int PREF_REDRAW_THIRD_APP_DEFAULT = 1;
    private String mOnlineIconPath = "/data/bbkcore/download/";
    private int mMode = 0;
    private int mBackColor = -15000805;
    private int mForeColor = -1;
    private int mMainColor = -10027264;
    private int mLayer = 0;
    private Resources resTheme = null;
    private boolean mIsUseDownloadApk = false;
    private boolean isReadFromOnlinePath = false;
    private Handler mHandler = null;
    private HandlerThread mHandlerThread = new HandlerThread(TAG);
    private String monochromePreName = "vos3_0_";
    private boolean mIsMonochromeIcon = false;
    private boolean mIsSupportMonoByEx = false;

    private native long nativecolorSheme(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2, int i3);

    static {
        if (OVERSEA) {
            mActivityIconSet.add("com.vivo.website.feedback.HotQuestionEntry");
        } else {
            mActivityIconSet.add("com.android.camera.packet.CameraPacketActivity");
            mActivityIconSet.add("com.bbk.launcher2.DeformerActivity");
            mActivityIconSet.add("com.vivo.interaction.minscreen.activity.InteractionActivity");
            mActivityIconSet.add("com.android.dialer.TwelveKeyDialer");
            mActivityIconSet.add("com.vivo.keyguard.supercard");
            mActivityIconSet.add("com.vivo.keyguard.flashlight.on");
            mActivityIconSet.add("com.vivo.keyguard.flashlight.off");
            mActivityIconSet.add("com.vivo.keyguard.billedit");
            mActivityIconSet.add("com.vivo.healthcode.activity.RequestPermissionLikeDialog");
            mActivityIconSet.add("com.android.stk.StkLauncherActivityOther1");
            mActivityIconSet.add("com.android.stk.StkLauncherActivityOther2");
            mActivityIconSet.add("com.vivo.familycare.local.view.minors.MinorsMainActivity");
            if (IS_FLIP_DEVICE) {
                mActivityIconSet.add("com.vivo.settings.contorl.activity.CarKeyFlipActivity");
                mActivityIconSet.add("com.vivo.musicwidgetmix.activity.FlipActivity");
                mActivityIconSet.add("com.vivo.health.physical.business.sleep.flip.FlipSleepCardActivity");
                mActivityIconSet.add("com.vivo.health.flip.activity.SportSelectActivity");
                mActivityIconSet.add("com.bbk.calendar.flip.FlipActivity");
                mActivityIconSet.add("com.android.notes.flip.FlipActivity");
                mActivityIconSet.add("com.android.BBKClock.flip.TimerCardActivity");
                mActivityIconSet.add("com.android.BBKClock.flip.AlarmCardActivity");
                mActivityIconSet.add("com.vivo.fliplauncher.LibAppActivity");
                mActivityIconSet.add("com.vivo.card.ui.FlipCardActivity");
                mActivityIconSet.add("com.vivo.health.flip.activity.DailyActCardActivity");
                mActivityIconSet.add("com.vivo.ai.maker.game.activity.MainActivity");
                mActivityIconSet.add("com.vivo.browser.flip.FlipActivity");
                mActivityIconSet.add("com.android.camera.MirrorCameraActivity");
                mActivityIconSet.add(FLIP_DIALER_ACTIVITYNAME);
            }
        }
        mDynamicIconSet = new HashSet<>();
        mDynamicIconSet.add("com.android.dialer");
        mDynamicIconSet.add("com.android.mms");
        mDynamicIconSet.add("com.vivo.notes");
        if (!OVERSEA) {
            mDynamicIconSet.add("com.vivo.gallery");
            mDynamicIconSet.add("com.android.BBKClock");
            mDynamicIconSet.add("com.android.deskclock");
            mDynamicIconSet.add("com.android.dialer.TwelveKeyDialer");
            mDynamicIconSet.add("com.vivo.weather");
            mDynamicIconSet.add("com.android.filemanager");
            mDynamicIconSet.add("com.bbk.calendar");
            mDynamicIconSet.add("com.android.notes");
            mDynamicIconSet.add("com.vivo.vivoconsole");
        }
        if (IS_FLIP_DEVICE) {
            mDynamicIconSet.add(FLIP_DIALER_ACTIVITYNAME);
        }
        mOperatorPackageNameSet = new HashSet<>();
        if (OVERSEA) {
            mOperatorPackageNameSet.add("com.dla.android");
            mOperatorPackageNameSet.add("com.gameloft.android.gdc");
        }
        IS_OS_4_0 = "Funtouch".equalsIgnoreCase(FtBuild.getOsName()) && FtBuild.getRomVersion() >= 14.0f;
    }

    public static IconRedrawManger getInstance(Context context) {
        Context context2;
        if (mInstance == null) {
            synchronized (SLOCK) {
                if (mInstance == null && context != null && (context2 = context.getApplicationContext()) != null) {
                    mInstance = new IconRedrawManger(context2);
                }
            }
        }
        return mInstance;
    }

    private IconRedrawManger(Context context) throws ParserConfigurationException, SAXException, IOException {
        this.mSourcePackageName = null;
        this.mIsP3ColorSupport = false;
        this.mContext = context;
        this.mSourcePackageName = this.mContext != null ? this.mContext.getPackageName() : null;
        VivoFrameworkFactory vivoFrameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
        if (vivoFrameworkFactory != null) {
            this.mThemeIconManager = vivoFrameworkFactory.getThemeIconManager();
        }
        init();
        if (OVERSEA) {
            initMonochromePreName();
            registerMonochromeStateChanged();
        } else {
            loadColorShemeSo();
            registerIconColorObserver();
        }
        registerUserSwitched(context);
        this.mIsP3ColorSupport = getP3ColorSupport(context);
        if (DEBUG) {
            VLog.d(TAG, "mIsP3ColorSupport = " + this.mIsP3ColorSupport);
        }
    }

    private void loadColorShemeSo() {
        System.loadLibrary("themeicon_vivolog");
        System.loadLibrary("themeicon");
    }

    public boolean reInitExternalCall(Context context) {
        synchronized (SLOCK) {
            clearInit();
            init();
        }
        return !initFailed();
    }

    public void init() throws ParserConfigurationException, SAXException, IOException {
        String icon_mask;
        String icon_bg;
        Bitmap bgBitmap;
        this.mThemePtah = VivoTheme.getThemePath();
        initOnlineIconPath();
        this.mUserId = getUserid();
        this.mDesktopType = getSettingsProviderIntValue(this.mContext, CURRENT_DESKTOP_TYPE, 1, this.mUserId);
        if (1 == this.mDesktopType) {
            icon_mask = this.mThemePtah + "launcher/icon_mask_two.png";
            icon_bg = this.mThemePtah + "launcher/icon_bg_default.png";
        } else {
            icon_mask = this.mThemePtah + "launcher/icon_mask.png";
            icon_bg = this.mThemePtah + "launcher/icon_bg_one.png";
        }
        this.mIconTemplates[0] = new IconTemplate();
        this.mIconTemplates[1] = new IconTemplate();
        this.mIconTemplates[2] = new IconTemplate();
        Resources resources = this.mContext.getResources();
        Configuration config = resources.getConfiguration();
        if (config != null) {
            this.mOldThemeId = config.getThemeId();
        }
        float density = resources.getDisplayMetrics().density;
        this.mDensity = density;
        this.mDefaultVariableIconRadius = resources.getInteger(50987031);
        readThemeAppIconInfo(resources);
        this.mOpenTheme = isOpenThemeStyle();
        if (!OVERSEA && IS_TABLET_DEVICE) {
            this.mIconSize = (int) resources.getDimension(51118401);
            this.mAlienIconRadiusThreshold = 13;
        } else if (OVERSEA || (!this.mIsOriginOsTheme && this.mStandardShape)) {
            this.mIconSize = (int) resources.getDimension(51118400);
            this.mAlienIconRadiusThreshold = 11;
        } else {
            this.mIconSize = (int) resources.getDimension(51118402);
            this.mAlienIconRadiusThreshold = 13;
        }
        this.mStyleMode = getSettingsProviderIntValue(this.mContext, 1 == this.mDesktopType ? THEME_ICONS_STYLE_EXPLORE : THEME_ICONS_STYLE, 1, this.mUserId);
        VLog.d(TAG, "init, type = " + this.mDesktopType + ", style = " + this.mStyleMode + ", themePtah = " + this.mThemePtah + ", packageName = " + this.mSourcePackageName);
        if (isSupportIconRaduisChange()) {
            this.mIconBorderWidth = resources.getDimension(51119245);
            this.mVariableIconRadius = getVariableIconRadius(this.mContext);
            if (!isAlienMode()) {
                this.mIconTemplates[0].radius = this.mVariableIconRadius;
                createIconPath(this.mIconTemplates[0], this.mIconTemplates[0].mPathTemplate, this.mVariableIconRadius, 2);
                if (isMonsterTheme()) {
                    createIconPath(this.mIconTemplates[0], this.mIconTemplates[0].mPathTemplateMMode, this.mVariableIconRadius, -2);
                }
                this.mIconTemplates[0].mMaskBitmap = createIconMask(this.mIconTemplates[0]);
                bgBitmap = createIconBg(this.mIconTemplates[0]);
                this.mIconTemplates[0].mBorderBitmap = createIconBorder(this.mIconTemplates[0]);
            } else {
                initOtherIconTemplate();
                bgBitmap = this.mIconTemplates[0].mBgBitmap;
            }
            VLog.d(TAG, "SupportIconRaduisChange createIconMask and createIconBg mVariableIconRadius:" + this.mVariableIconRadius + " mIconBorderWidth" + this.mIconBorderWidth);
        } else {
            if (!new File(icon_mask).exists()) {
                this.mIconTemplates[0].mMaskBitmap = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_mask.png");
            } else {
                this.mIconTemplates[0].mMaskBitmap = BitmapFactory.decodeFile(icon_mask);
            }
            if (!new File(icon_bg).exists()) {
                bgBitmap = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_bg_one.png");
            } else {
                bgBitmap = BitmapFactory.decodeFile(icon_bg);
            }
            if (this.mStandardShape) {
                this.mIconTemplates[0].mBorderBitmap = createIconBorder(this.mIconTemplates[0]);
            }
        }
        if (bgBitmap == null || this.mIconTemplates[0].mMaskBitmap == null) {
            VLog.w(TAG, "icon_bg or icon_mask is null. exist?");
            return;
        }
        int maskWidth = this.mIconTemplates[0].mMaskBitmap.getWidth();
        float maskDensity = this.mDensity;
        VLog.d(TAG, "maskDensity = " + maskDensity + " maskWidth = " + maskWidth + " iconSize =" + this.mIconSize);
        if (this.mIconSize != maskWidth) {
            switch (maskWidth) {
                case 136:
                    maskDensity = 2.0f;
                    break;
                case 198:
                case 204:
                    maskDensity = 3.0f;
                    break;
                case 250:
                    maskDensity = 4.0f;
                    break;
            }
        }
        float scale = (this.mIconSize * 1.0f) / maskWidth;
        if (this.mIconWithBgWidth != -1 && this.mIconWithBgHeight != -1) {
            this.mIconWithBgWidth = (int) (this.mIconWithBgWidth * maskDensity * scale);
            this.mIconWithBgHeight = (int) (this.mIconWithBgHeight * maskDensity * scale);
            this.mIconTopOffset = (int) (this.mIconTopOffset * maskDensity * scale);
            this.mIconLeftOffset = (int) (this.mIconLeftOffset * maskDensity * scale);
        } else {
            int dimension = (int) resources.getDimension(51118099);
            this.mIconWithBgHeight = dimension;
            this.mIconWithBgWidth = dimension;
        }
        this.mIconTemplates[0].mMaskBitmap = Bitmap.createScaledBitmap(this.mIconTemplates[0].mMaskBitmap, this.mIconSize, this.mIconSize, true);
        Bitmap bgBitmap2 = getBackgroundBitmap(bgBitmap, this.mIconTemplates[0].mMaskBitmap);
        this.mIconMaskWidth = this.mIconTemplates[0].mMaskBitmap.getWidth();
        this.mIconMaskHeight = this.mIconTemplates[0].mMaskBitmap.getHeight();
        int padding = 0;
        int[] iconPixels = new int[this.mIconMaskWidth * this.mIconMaskHeight];
        this.mIconTemplates[0].mMaskBitmap.getPixels(iconPixels, 0, this.mIconMaskWidth, 0, 0, this.mIconMaskWidth, this.mIconMaskHeight);
        int offset = (this.mIconMaskHeight / 2) * this.mIconMaskWidth;
        for (int i = offset; i < this.mIconMaskWidth + offset && iconPixels[i] == 0; i++) {
            padding++;
        }
        int i2 = this.mIconMaskWidth;
        this.mIconContentWidth = i2 - (padding * 2);
        this.mIconContentHeight = this.mIconMaskHeight - (padding * 2);
        this.mIconBgDrawable = createBitmapDrawable(this.mContext.getResources(), bgBitmap2);
        this.mIconTemplates[0].mBgBitmap = drawableToBitmap(this.mIconBgDrawable, false);
        int width = this.mIconTemplates[0].mBgBitmap.getWidth();
        this.mIconWidth = width;
        this.mIconBgWidth = width;
        int height = this.mIconTemplates[0].mBgBitmap.getHeight();
        this.mIconHeight = height;
        this.mIconBgHeight = height;
        int i3 = this.mIconWidth;
        this.mIconTextureHeight = i3;
        this.mIconTextureWidth = i3;
        VLog.d(TAG, "iconSize : " + this.mIconSize + "  mIconWidth : " + this.mIconWidth + "  mIconHeight:" + this.mIconHeight);
        IconInfo iconInfo = new IconInfo();
        this.mIconTemplates[0].mMaskRadius = computeBitmapRadius(this.mIconTemplates[0].mMaskBitmap, this.mIconTemplates[0].mMaskRect, true, iconInfo);
        this.mIconTemplates[0].mIconBgRadius = computeBitmapRadius(this.mIconTemplates[0].mBgBitmap, this.mIconTemplates[0].mIconBgRect, true, iconInfo);
        if (this.mStandardShape) {
            this.mVivoStyleTheme = true;
        } else if (this.mIconTemplates[0].mMaskBitmap == null || this.mIconTemplates[0].mMaskRadius < 0 || this.mIconTemplates[0].mMaskRadius >= this.mIconTemplates[0].mMaskRect.height() / 3 || this.mIconTemplates[0].mMaskRadius >= this.mIconTemplates[0].mMaskRect.width() / 3 || this.mIconTemplates[0].mIconBgRadius < 0 || this.mIconTemplates[0].mIconBgRadius >= this.mIconTemplates[0].mIconBgRect.width() / 3 || this.mIconTemplates[0].mIconBgRadius >= this.mIconTemplates[0].mIconBgRect.height() / 3 || this.mIconTemplates[0].mMaskRect.left != this.mIconTemplates[0].mIconBgRect.left || this.mIconTemplates[0].mMaskRect.right != this.mIconTemplates[0].mIconBgRect.right || this.mIconTemplates[0].mMaskRect.top != this.mIconTemplates[0].mIconBgRect.top || this.mIconTemplates[0].mMaskRect.bottom != this.mIconTemplates[0].mIconBgRect.bottom) {
            this.mVivoStyleTheme = false;
        } else {
            this.mVivoStyleTheme = true;
        }
        if (!OVERSEA && isSimpleIconStyleMode(this.mStyleMode) && isSupportSimpleIcon()) {
            initSimpleStyleIcon(this.mThemePtah);
        } else if (OVERSEA && this.mStandardShape) {
            initMonochromeIcon();
        }
        VLog.d(TAG, "the mVivoStyleTheme " + this.mVivoStyleTheme + "   maskWidth " + this.mIconTemplates[0].mMaskBitmap.getWidth() + " the mask rect = " + this.mIconTemplates[0].mMaskRect + " sMaskRadius = " + this.mIconTemplates[0].mMaskRadius + " the bg rect = " + this.mIconTemplates[0].mIconBgRect + " sIconBgRadius = " + this.mIconTemplates[0].mIconBgRadius + " mVariableIconRadius=" + this.mVariableIconRadius + " mIsZeissProject = " + mIsZeissProject + ", DEVICETYPE = " + DEVICETYPE);
    }

    public Bitmap getDefaultVivoThemeIcon(Context context, String packageName, String activityName, boolean addBorder) {
        if (this.mDefaultIconRedraw == null) {
            this.mDefaultIconRedraw = new DefaultIconRedraw(context);
        }
        return this.mDefaultIconRedraw.getDefaultVivoThemeIcon(context, packageName, activityName, addBorder);
    }

    public Bitmap createIconBitmap(Context context, Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder) {
        return createIconBitmap(context, srcIconDrawable, packageName, activityName, addBorder, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap createIconBitmap(android.content.Context r24, android.graphics.drawable.Drawable r25, java.lang.String r26, java.lang.String r27, boolean r28, int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.IconRedrawManger.createIconBitmap(android.content.Context, android.graphics.drawable.Drawable, java.lang.String, java.lang.String, boolean, int):android.graphics.Bitmap");
    }

    public Bitmap createNightIconBitmap(Bitmap inBitmap) {
        Bitmap out = Bitmap.createBitmap(this.mIconSize, this.mIconSize, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(out);
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setColorFilter(new LightingColorFilter(-4210753, 0));
        canvas.drawBitmap(inBitmap, 0.0f, 0.0f, bitmapPaint);
        return out;
    }

    public boolean initFailed() {
        if (this.mIconTemplates != null && this.mIconTemplates.length >= 1 && this.mIconTemplates[0] != null && this.mIconTemplates[0].mBgBitmap != null && this.mIconTemplates[0].mMaskBitmap != null) {
            return false;
        }
        VLog.d(TAG, "initFailed!!!");
        return true;
    }

    public void clearInit() {
        this.mIconLeftOffset = 0;
        this.mIconTopOffset = 0;
        this.mStandardShape = false;
        this.mIsOriginOsTheme = false;
        this.mThemeSupportIconRaduisChange = false;
        this.mIconsNeedRedraw = false;
        this.mVariableiconradiusthemenum = null;
        this.mRoundIconRadius = 0;
        this.mVariableIconMinRadius = -1;
        this.mVariableIconMaxRadius = -1;
        this.mSecondVariableIconRadius = 30;
        this.mThirdVariableIconRadius = 30;
        this.mFourthVariableIconRadius = 30;
        this.mMonsterBorderWidth = 5.0f;
        this.mIconHeight = -1;
        this.mIconWidth = -1;
        this.mOnlineIconPath = "/data/bbkcore/download/";
        this.mIconBgDrawable = null;
        this.isReadFromOnlinePath = false;
    }

    public Bitmap drawableToBitmap(Drawable drawable, boolean themePackageIcon) {
        Bitmap bitmap = getP3BitmapFromDrawableOrNot(drawable);
        if (bitmap != null) {
            boolean bitmapTooLarge = bitmap.getByteCount() > BITMAP_MAX_SIZE;
            return (themePackageIcon || bitmapTooLarge) ? Bitmap.createScaledBitmap(bitmap, this.mIconSize, this.mIconSize, true) : bitmap;
        }
        if (drawable != null && (drawable instanceof BitmapDrawable)) {
            Bitmap bitmap2 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap2 != null && bitmap2.getColorSpace() != null && bitmap2.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                bitmap2.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
            if (bitmap2 != null && bitmap2.getByteCount() > BITMAP_MAX_SIZE) {
                z = true;
            }
            boolean bitmapTooLarge2 = z;
            return (themePackageIcon || bitmapTooLarge2) ? Bitmap.createScaledBitmap(bitmap2, this.mIconSize, this.mIconSize, true) : bitmap2;
        }
        int w = drawable.getIntrinsicWidth();
        int h = drawable.getIntrinsicHeight();
        if (w <= 0 || h <= 0 || themePackageIcon) {
            if (DEBUG && IVigourTierConfig.RESOURCES_DEBUG) {
                VLog.w(TAG, "drawableToBitmap error : get drawable width and height error! or themePackageIcon");
            }
            w = this.mIconSize;
            h = this.mIconSize;
        }
        if (this.mIconWidth > 0 && this.mIconHeight > 0 && w * h > this.mIconWidth * this.mIconHeight * 1.5d) {
            w = this.mIconWidth;
            h = this.mIconHeight;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap3 = createBitmap(w, h, config, ColorSpace.get(ColorSpace.Named.SRGB));
        Canvas canvas = new Canvas(bitmap3);
        canvas.setNightMode(0);
        drawable.setBounds(0, 0, w, h);
        drawable.draw(canvas);
        if (this.mIsP3ColorSupport && bitmap3 != null) {
            bitmap3.setColorSpace(ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        }
        return bitmap3;
    }

    private Bitmap redrawIcon(Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder, int maskMode) {
        Bitmap dynamicIcon;
        if ((mDynamicIconSet.contains(packageName) || mDynamicIconSet.contains(activityName)) && (dynamicIcon = createDynamicIcon(srcIconDrawable, packageName, activityName, addBorder, maskMode)) != null) {
            return dynamicIcon;
        }
        if (isOpenTheme()) {
            return createOpenIconBitmap(srcIconDrawable, this.mContext);
        }
        if (isVivoStyleTheme()) {
            return createVivoStyleThemeIcon(srcIconDrawable, packageName, activityName, addBorder, maskMode);
        }
        return createThirdThemeIcon(srcIconDrawable, addBorder);
    }

    private boolean isOpenTheme() {
        return this.mOpenTheme && OVERSEA;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd A[Catch: all -> 0x0160, TryCatch #0 {, blocks: (B:54:0x0012, B:56:0x002c, B:65:0x0061, B:67:0x0092, B:69:0x0096, B:71:0x00b0, B:78:0x00c9, B:80:0x00dc, B:84:0x00f5, B:86:0x00f9, B:89:0x0105, B:90:0x015c, B:88:0x00fd, B:81:0x00e3, B:57:0x0038, B:59:0x003c, B:61:0x0055, B:63:0x005b), top: B:96:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap createOpenIconBitmap(android.graphics.drawable.Drawable r31, android.content.Context r32) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.IconRedrawManger.createOpenIconBitmap(android.graphics.drawable.Drawable, android.content.Context):android.graphics.Bitmap");
    }

    private Bitmap createVivoStyleThemeIcon(Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder, int maskMode) throws Throwable {
        int i;
        Bitmap out;
        synchronized (SLOCK) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                IconInfo iconInfo = new IconInfo();
                Bitmap iconBitmap = Bitmap.createScaledBitmap(drawableToBitmap(srcIconDrawable, false), this.mIconSize, this.mIconSize, true);
                Rect iconRect = new Rect();
                int iconRadius = computeBitmapRadius(iconBitmap, iconRect, false, iconInfo);
                if (!isAlienMode()) {
                    i = 0;
                } else {
                    int i2 = getIconTemplatesIndex(packageName);
                    i = i2;
                }
                if ((isThemePackageIcon(packageName) || (((OVERSEA && !VivoTheme.mGooglePackageNameList.contains(packageName)) || !OVERSEA) && isThemePackageIcon(activityName))) && !this.mNoInterceptActivityIconList.contains(activityName)) {
                    out = maskMode == 0 ? iconBitmap : createThemePackageIconsBitmap(iconBitmap, this.mIconTemplates[i]);
                } else {
                    out = createThirdAppBitmap(srcIconDrawable, packageName, addBorder, iconRadius, iconBitmap, iconRect, this.mIconTemplates[i], maskMode);
                }
                if (isMonsterModeIcon()) {
                    out = getMonsterModeIcon(out, this.mIconTemplates[i], iconInfo.color);
                } else if (addBorder && this.mStandardShape) {
                    out = addIconBorder(out, this.mIconTemplates[i]);
                }
                return out;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    private Bitmap createDynamicIcon(Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder, int maskMode) throws Throwable {
        DynamicIcon dyIcon;
        DynamicIcon dyIcon2;
        Bitmap dynamicIconBitmap;
        Bitmap dynamicIconBitmap2 = null;
        if ("com.bbk.calendar".equals(packageName)) {
            String pathReuse = VivoTheme.getReuseThemePath(this.mThemePtah);
            int styleReuse = this.mStyleMode;
            if (VivoTheme.isStringNotNullAndNotEmpty(pathReuse)) {
                if (7 == styleReuse) {
                    styleReuse = 1;
                } else if (8 == styleReuse) {
                    styleReuse = 3;
                }
            } else {
                pathReuse = this.mThemePtah;
            }
            DynamicIcon dyIcon3 = DynamicIcon.createDynamicIcon(DynamicIcon.CALENDAR_COMP, this.mContext, pathReuse, this.mUserId, this.mIconSize);
            if (dyIcon3 != null) {
                dynamicIconBitmap2 = dyIcon3.getIcon(this.mContext, !OVERSEA && isSupportSimpleIcon(), 1, styleReuse, this.mBackColor, this.mForeColor, this.mMainColor);
            }
        } else if ("com.vivo.weather".equals(packageName)) {
            if (!OVERSEA && (dyIcon2 = DynamicIcon.createDynamicIcon(DynamicIcon.WEATHER_COMP, this.mContext, this.mThemePtah, this.mUserId, this.mIconSize)) != null) {
                dynamicIconBitmap2 = dyIcon2.getIcon(this.mContext);
            }
        } else if (!"com.android.BBKClock".equals(packageName) && !"com.android.deskclock".equals(packageName)) {
            dynamicIconBitmap2 = getActionIcon(packageName, activityName, this.mContext);
        } else if (!OVERSEA && (dyIcon = DynamicIcon.createDynamicIcon(DynamicIcon.CLOCK_COMP, this.mContext, this.mThemePtah, this.mUserId, this.mIconSize)) != null) {
            dynamicIconBitmap2 = dyIcon.getIcon(this.mContext, !OVERSEA && isSupportSimpleIcon(), 1, this.mStyleMode, this.mBackColor, this.mForeColor, this.mMainColor);
        }
        if (dynamicIconBitmap2 == null) {
            if (isThemePackageIcon(packageName) || isThemePackageIcon(activityName)) {
                dynamicIconBitmap2 = drawableToBitmap(srcIconDrawable, true);
            } else {
                return null;
            }
        }
        Bitmap dynamicIconBitmap3 = Bitmap.createScaledBitmap(dynamicIconBitmap2, this.mIconSize, this.mIconSize, true);
        if (dynamicIconBitmap3 != null && !dynamicIconBitmap3.isMutable()) {
            dynamicIconBitmap = dynamicIconBitmap3.copy(dynamicIconBitmap3.getConfig(), true);
        } else {
            dynamicIconBitmap = dynamicIconBitmap3;
        }
        if (this.mIconsNeedRedraw && !isAlienMode()) {
            dynamicIconBitmap = createVivoStyleThemeIcon(createBitmapDrawable(this.mContext.getResources(), dynamicIconBitmap), packageName, activityName, addBorder, maskMode);
        } else if (addBorder && this.mStandardShape && !isAlienThemeAndRaduisChange() && !isOpenTheme()) {
            dynamicIconBitmap = addIconBorder(dynamicIconBitmap, this.mIconTemplates[0]);
        }
        return setBitmapP3ColorSpaceOrNot(dynamicIconBitmap);
    }

    private Bitmap createThirdThemeIcon(Drawable srcIconDrawable, boolean addBorder) {
        float factScale;
        Bitmap bitmap;
        synchronized (SLOCK) {
            Bitmap iconBitmap = drawableToBitmap(srcIconDrawable, false);
            Rect iconRect = new Rect();
            int iconRadius = computeBitmapRadius(iconBitmap, iconRect, false, new IconInfo());
            Rect oldBounds = new Rect();
            Bitmap maskedBitmap = Bitmap.createBitmap(this.mIconBgWidth, this.mIconBgHeight, Bitmap.Config.ARGB_8888);
            Canvas maskCanvas = new Canvas();
            maskCanvas.setNightMode(0);
            maskCanvas.setBitmap(maskedBitmap);
            float maskWidthScale = (this.mIconBgWidth * 1.0f) / this.mIconTemplates[0].mMaskBitmap.getWidth();
            float maskHeightScale = (this.mIconBgWidth * 1.0f) / this.mIconTemplates[0].mMaskBitmap.getHeight();
            Rect maskRect = new Rect();
            maskRect.set((int) (this.mIconTemplates[0].mMaskRect.left * maskWidthScale), (int) (this.mIconTemplates[0].mMaskRect.top * maskHeightScale), (int) (this.mIconTemplates[0].mMaskRect.right * maskWidthScale), (int) (this.mIconTemplates[0].mMaskRect.bottom * maskHeightScale));
            if (!isFlipExternalScreen(this.mContext) && this.mIconTemplates[0].mMaskRect.width() * maskWidthScale > this.mIconWithBgWidth && this.mIconTemplates[0].mMaskRect.height() * maskHeightScale > this.mIconWithBgHeight) {
                int left = ((this.mIconBgWidth - this.mIconWithBgWidth) / 2) + this.mIconLeftOffset;
                int top = ((this.mIconBgHeight - this.mIconWithBgHeight) / 2) + this.mIconTopOffset;
                maskRect.set(left, top, this.mIconWithBgWidth + left, this.mIconWithBgHeight + top);
            }
            float scale = iconRadius != -1 ? 0.0f > 0.0f ? 0.0f : 1.1f : 0.0f > 0.0f ? 0.0f : AICONZOOMFACTOR;
            if (scale == 1.05d) {
                factScale = Math.max((maskRect.height() * scale) / iconRect.height(), (maskRect.width() * scale) / iconRect.width());
            } else {
                factScale = Math.min((maskRect.height() * scale) / iconRect.height(), (maskRect.width() * scale) / iconRect.width());
            }
            float marginLeft = ((maskRect.width() / 2) + maskRect.left) - (((iconRect.width() / 2) + iconRect.left) * factScale);
            float marginTop = ((maskRect.height() / 2) + maskRect.top) - (((iconRect.height() / 2) + iconRect.top) * factScale);
            int iconWidth = iconBitmap.getWidth();
            int iconHeight = iconBitmap.getHeight();
            if (DEBUG) {
                VLog.d(TAG, "createNonDefalutBitmap factScale = " + factScale + " createNonDefalutBitmap iconWidth = " + iconWidth + " iconHeight = " + iconHeight);
            }
            float targetWidth = iconWidth * factScale;
            float targetHeight = iconHeight * factScale;
            oldBounds.set(srcIconDrawable.getBounds());
            float factScale2 = marginLeft + targetWidth;
            srcIconDrawable.setBounds((int) marginLeft, (int) marginTop, (int) Math.ceil(factScale2), (int) Math.ceil(marginTop + targetHeight));
            srcIconDrawable.draw(maskCanvas);
            srcIconDrawable.setBounds(oldBounds);
            Matrix matrix = new Matrix();
            Paint paint = new Paint(1);
            matrix.postScale(maskWidthScale, maskHeightScale);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            if (this.mIconTemplates[0] != null && maskedBitmap != null) {
                setBitmapDensity(this.mIconTemplates[0].mMaskBitmap, maskedBitmap.getDensity());
            }
            maskCanvas.drawBitmap(this.mIconTemplates[0].mMaskBitmap, matrix, paint);
            bitmap = Bitmap.createBitmap(this.mIconTextureWidth, this.mIconTextureHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas();
            canvas.setNightMode(0);
            canvas.setBitmap(bitmap);
            int left2 = (this.mIconTextureWidth - this.mIconBgWidth) / 2;
            int top2 = (this.mIconTextureHeight - this.mIconBgHeight) / 2;
            oldBounds.set(this.mIconBgDrawable.getBounds());
            this.mIconBgDrawable.setBounds(left2, top2, this.mIconBgWidth + left2, this.mIconBgHeight + top2);
            this.mIconBgDrawable.draw(canvas);
            this.mIconBgDrawable.setBounds(oldBounds);
            canvas.drawBitmap(maskedBitmap, left2, top2, (Paint) null);
            Drawable iconBorder = this.mContext.getResources().getDrawable(50465065);
            iconBorder.setBounds(left2, top2, this.mIconBgWidth + left2, this.mIconBgHeight + top2);
            iconBorder.draw(canvas);
            canvas.setBitmap(null);
            maskCanvas.setBitmap(null);
            maskedBitmap.recycle();
        }
        return bitmap;
    }

    private Bitmap createThemePackageIconsBitmap(Bitmap iconBitmap, IconTemplate mIconTemplate) {
        Bitmap iconBitmap2 = Bitmap.createScaledBitmap(iconBitmap, mIconTemplate.mMaskBitmap.getWidth(), mIconTemplate.mMaskBitmap.getHeight(), true);
        Bitmap clipBitmap = createBitmap(iconBitmap2.getWidth(), iconBitmap2.getHeight(), iconBitmap2.getConfig(), iconBitmap2.getColorSpace());
        if (iconBitmap2.getDensity() != clipBitmap.getDensity()) {
            setBitmapDensity(iconBitmap2, clipBitmap.getDensity());
        }
        Canvas canvas = new Canvas(clipBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (isSupportIconRaduisChange() && mIconTemplate != null && mIconTemplate.radius != this.mDefaultVariableIconRadius) {
            paint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        }
        canvas.setBitmap(clipBitmap);
        canvas.setNightMode(0);
        if (mIconTemplate != null && clipBitmap != null) {
            setBitmapDensity(mIconTemplate.mMaskBitmap, clipBitmap.getDensity());
        }
        canvas.drawBitmap(mIconTemplate.mMaskBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(iconBitmap2, 0.0f, 0.0f, paint);
        return clipBitmap;
    }

    private Bitmap getMonsterModeIcon(Bitmap iconBitmap, IconTemplate iconTemplate, int intColor) throws NumberFormatException {
        int intColor2;
        if (this.sMonsteruiVersion == 1) {
            return getMonsterModeIconVersionOne(iconBitmap, this.mIconTemplates[0]);
        }
        if (Color.red(intColor) > 247 && Color.green(intColor) > 247 && Color.blue(intColor) > 247) {
            intColor2 = Color.parseColor("#f7f7f7");
            VLog.d(TAG, "intColor:" + intColor2);
        } else {
            intColor2 = intColor;
        }
        int w = this.mIconSize;
        int h = this.mIconSize;
        int translate = ((int) (this.mIconSize * 0.35d)) / 2;
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        Bitmap iconBitmap2 = scaleBitmap(iconBitmap, 0.65f);
        this.mIconMonsterBorderBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        canvas.setBitmap(this.mIconMonsterBorderBitmap);
        canvas.save();
        if (iconTemplate.radius != this.mRoundIconRadius) {
            VLog.d(TAG, "getMonsterModeIcon iconTemplate.radius != mRoundIconRadius canvas.translate(w / 2, h / 2)");
            canvas.translate(w / 2, h / 2);
        }
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        bitmapPaint.setARGB(51, Color.red(intColor2), Color.green(intColor2), Color.blue(intColor2));
        bitmapPaint.setStyle(Paint.Style.FILL);
        canvas.drawPath(iconTemplate.mPathTemplateMMode, bitmapPaint);
        bitmapPaint.reset();
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setStrokeWidth(this.mMonsterBorderWidth);
        bitmapPaint.setColor(intColor2);
        canvas.drawPath(iconTemplate.mPathTemplateMMode, bitmapPaint);
        bitmapPaint.reset();
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        bitmapPaint.setAntiAlias(true);
        if (iconTemplate.radius != this.mRoundIconRadius) {
            bitmapPaint.setShader(new LinearGradient(35 - (w / 2), 35 - (h / 2), 163 - (w / 2), 163 - (h / 2), -1711276033, 16777215, Shader.TileMode.CLAMP));
        } else {
            bitmapPaint.setShader(new LinearGradient(28.0f, 28.0f, 170.0f, 170.0f, -1711276033, 16777215, Shader.TileMode.CLAMP));
        }
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setStrokeWidth(this.mMonsterBorderWidth);
        canvas.drawPath(iconTemplate.mPathTemplateMMode, bitmapPaint);
        canvas.restore();
        Bitmap out = Bitmap.createBitmap(this.mIconSize, this.mIconSize, Bitmap.Config.ARGB_8888);
        canvas.setBitmap(out);
        canvas.drawBitmap(this.mIconMonsterBorderBitmap, 0.0f, 0.0f, bitmapPaint);
        canvas.translate(translate, translate);
        canvas.drawBitmap(iconBitmap2, 0.0f, 0.0f, bitmapPaint);
        return out;
    }

    private Bitmap getMonsterModeIconVersionOne(Bitmap iconBitmap, IconTemplate iconTemplate) {
        int w = this.mIconSize;
        int h = this.mIconSize;
        int translate = (((int) (w * 0.09d)) / 2) + 1;
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        Bitmap iconBitmap2 = scaleBitmap(iconBitmap, 0.91f);
        if (this.mVariableIconRadius == this.mDefaultVariableIconRadius) {
            this.mIconMonsterBorderBitmap = BitmapFactory.decodeFile(this.mThemePtah + "launcher/monster_icon_border.png");
        } else {
            this.mIconMonsterBorderBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
            canvas.setBitmap(this.mIconMonsterBorderBitmap);
            if (this.mVariableIconRadius == this.mVariableIconMaxRadius) {
                Path path = new Path();
                path.addCircle(w / 2, h / 2, this.mRoundIconRadius, Path.Direction.CW);
                bitmapPaint.setShader(new LinearGradient(28.0f, 28.0f, 170.0f, 170.0f, -921103, -4868683, Shader.TileMode.CLAMP));
                bitmapPaint.setStyle(Paint.Style.STROKE);
                bitmapPaint.setStrokeWidth(2.0f);
                bitmapPaint.setAntiAlias(true);
                canvas.drawPath(path, bitmapPaint);
            } else {
                canvas.translate(w / 2, h / 2);
                bitmapPaint.setShader(new LinearGradient(35 - (w / 2), 35 - (h / 2), 163 - (w / 2), 163 - (h / 2), -921103, -4868683, Shader.TileMode.CLAMP));
                bitmapPaint.setStyle(Paint.Style.STROKE);
                bitmapPaint.setStrokeWidth(2.0f);
                bitmapPaint.setAntiAlias(true);
                canvas.drawPath(iconTemplate.mPathTemplate, bitmapPaint);
            }
        }
        if (this.mIconMonsterBorderBitmap != null) {
            this.mIconMonsterBorderBitmap = Bitmap.createScaledBitmap(this.mIconMonsterBorderBitmap, this.mIconSize, this.mIconSize, true);
            Bitmap out = Bitmap.createBitmap(this.mIconSize, this.mIconSize, Bitmap.Config.ARGB_8888);
            canvas.setBitmap(out);
            canvas.drawBitmap(this.mIconMonsterBorderBitmap, 0.0f, 0.0f, bitmapPaint);
            canvas.translate(translate, translate);
            canvas.drawBitmap(iconBitmap2, 0.0f, 0.0f, bitmapPaint);
            return out;
        }
        return iconBitmap2;
    }

    private Bitmap addIconBorder(Bitmap out, IconTemplate mIconTemplate) {
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        canvas.setBitmap(out);
        bitmapPaint.setColor(-1184275);
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setStrokeWidth(1.5f);
        bitmapPaint.setAntiAlias(true);
        if (mIconTemplate != null && mIconTemplate.mBorderBitmap != null) {
            if (out != null) {
                setBitmapDensity(mIconTemplate.mBorderBitmap, out.getDensity());
            }
            canvas.drawBitmap(mIconTemplate.mBorderBitmap, 0.0f, 0.0f, bitmapPaint);
        }
        return out;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0013, code lost:
    
        if (isThirdAppAlienIcon(r14) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap createThirdAppBitmap(android.graphics.drawable.Drawable r13, java.lang.String r14, boolean r15, int r16, android.graphics.Bitmap r17, android.graphics.Rect r18, com.vivo.content.IconRedrawManger.IconTemplate r19, int r20) {
        /*
            r12 = this;
            r9 = r14
            r0 = -1
            r10 = r16
            if (r10 == r0) goto L2a
            if (r9 == 0) goto L16
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto L16
            r11 = r12
            boolean r0 = r12.isThirdAppAlienIcon(r14)
            if (r0 == 0) goto L17
            goto L2b
        L16:
            r11 = r12
        L17:
            r0 = r12
            r1 = r13
            r2 = r17
            r3 = r15
            r4 = r16
            r5 = r18
            r6 = r19
            r7 = r14
            r8 = r20
            android.graphics.Bitmap r0 = r0.createNormalIconBitmap(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        L2a:
            r11 = r12
        L2b:
            r0 = r12
            r1 = r13
            r2 = r15
            r3 = r18
            r4 = r19
            r5 = r14
            r6 = r20
            android.graphics.Bitmap r0 = r0.createAlienIconBitmap(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.IconRedrawManger.createThirdAppBitmap(android.graphics.drawable.Drawable, java.lang.String, boolean, int, android.graphics.Bitmap, android.graphics.Rect, com.vivo.content.IconRedrawManger$IconTemplate, int):android.graphics.Bitmap");
    }

    private boolean isThirdAppAlienIcon(String packageName) {
        return isOperatorPackageName(packageName);
    }

    private boolean isOperatorPackageName(String packageName) {
        if (OVERSEA && !TextUtils.isEmpty(packageName) && mOperatorPackageNameSet != null && !mOperatorPackageNameSet.isEmpty()) {
            return mOperatorPackageNameSet.contains(packageName);
        }
        return false;
    }

    private Bitmap createNormalIconBitmap(Drawable srcIconDrawable, Bitmap iconBitmap, boolean addBorder, int iconRadius, Rect iconRect, IconTemplate iconTemplate, String packageName, int maskMode) {
        Drawable srcIconDrawable2;
        Bitmap iconBitmap2;
        Drawable srcIconDrawable3;
        ColorSpace colorSpace;
        if (!OVERSEA || packageName == null || !packageName.equals("com.android.chrome")) {
            srcIconDrawable2 = srcIconDrawable;
            iconBitmap2 = iconBitmap;
        } else {
            if (getSettingsSystemIntValue(this.mContext != null ? this.mContext.getContentResolver() : null, DB_Theme_Icons_Radius_Explore, -1) == 0) {
                srcIconDrawable2 = srcIconDrawable;
                iconBitmap2 = iconBitmap;
            } else {
                srcIconDrawable2 = srcIconDrawable;
                iconBitmap2 = createChromeBitmap(iconBitmap, srcIconDrawable2);
                if (iconBitmap2 != null) {
                    srcIconDrawable2 = new BitmapDrawable(this.mContext.getResources(), iconBitmap2);
                }
            }
        }
        IconInfo iconInfo = new IconInfo();
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        int canvasStatus1 = canvas.save();
        Paint mPaint = new Paint(1);
        int[] iconCenter = new int[2];
        int[] maskCenter = new int[2];
        Drawable srcIconDrawable4 = srcIconDrawable2;
        float scaleX = iconTemplate.mIconBgRect.width() / iconRect.width();
        float scaleY = iconTemplate.mIconBgRect.height() / iconRect.height();
        if (DEBUG) {
            VLog.d(TAG, "createNormalIconBitmap scaleX = " + scaleX + " scaleY = " + scaleY);
        }
        if (!PACKAGENAME_PODCASTS.equalsIgnoreCase(packageName) && (iconRadius * scaleX > iconTemplate.mIconBgRadius || iconRadius * scaleY > iconTemplate.mIconBgRadius)) {
            if (!this.mIsP3ColorSupport) {
                iconBitmap2 = restoreBitmap(iconBitmap2);
            }
            srcIconDrawable3 = createBitmapDrawable(this.mContext.getResources(), iconBitmap2);
        } else {
            srcIconDrawable3 = srcIconDrawable4;
        }
        Bitmap ionBitmapShrink = getP3BitmapFromDrawableOrNot(srcIconDrawable3);
        boolean isBitmapDrawable = ionBitmapShrink != null;
        int width = (int) (iconBitmap2.getWidth() * scaleX);
        int height = (int) (iconBitmap2.getHeight() * scaleY);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        if (this.mIsP3ColorSupport) {
            colorSpace = isBitmapDrawable ? ionBitmapShrink.getColorSpace() : ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            colorSpace = null;
        }
        Bitmap ionBitmapShrink2 = createBitmap(width, height, config, colorSpace);
        canvas.setBitmap(ionBitmapShrink2);
        srcIconDrawable3.setBounds(0, 0, (int) (iconBitmap2.getWidth() * scaleX), (int) (iconBitmap2.getHeight() * scaleY));
        srcIconDrawable3.draw(canvas);
        if (this.mIsP3ColorSupport && !isBitmapDrawable && ionBitmapShrink2 != null) {
            ionBitmapShrink2.setColorSpace(ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        }
        computeOutlineRect(ionBitmapShrink2, iconRect, iconInfo);
        iconCenter[0] = iconRect.left + (iconRect.width() / 2);
        iconCenter[1] = iconRect.top + (iconRect.height() / 2);
        maskCenter[0] = iconTemplate.mMaskRect.left + (iconTemplate.mMaskRect.width() / 2);
        maskCenter[1] = iconTemplate.mMaskRect.top + (iconTemplate.mMaskRect.height() / 2);
        int offsetX = maskCenter[0] - iconCenter[0];
        int offsetY = maskCenter[1] - iconCenter[1];
        Bitmap iconBitmapClip = createBitmap(iconTemplate.mMaskBitmap.getWidth(), iconTemplate.mMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888, ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        canvas.restoreToCount(canvasStatus1);
        canvas.setBitmap(iconBitmapClip);
        canvas.drawBitmap(ionBitmapShrink2, offsetX, offsetY, mPaint);
        if (maskMode != 0) {
            mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            if (iconTemplate != null && iconBitmapClip != null) {
                setBitmapDensity(iconTemplate.mMaskBitmap, iconBitmapClip.getDensity());
            }
            canvas.drawBitmap(iconTemplate.mMaskBitmap, 0.0f, 0.0f, mPaint);
        }
        return iconBitmapClip;
    }

    private Bitmap createAlienIconBitmap(Drawable srcIconDrawable, boolean addBorder, Rect iconRect, IconTemplate iconTemplate, String packageName, int maskMode) {
        ColorSpace colorSpace;
        IconInfo iconInfo = new IconInfo();
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        int canvasStatus1 = canvas.save();
        Paint mPaint = new Paint(1);
        int[] iconCenter = new int[2];
        int[] iconBgCenter = new int[2];
        int[] maskCenter = new int[2];
        float scale = ((iconTemplate.mMaskRect.width() * 1.0f) / iconTemplate.mMaskBitmap.getWidth()) * (isOperatorPackageName(packageName) ? 0.75f : AICONZOOMFACTOR);
        if (DEBUG) {
            VLog.d(TAG, "createAlienIconBitmap scale = " + scale);
        }
        Bitmap ionBitmapShrink = getP3BitmapFromDrawableOrNot(srcIconDrawable);
        boolean isBitmapDrawable = ionBitmapShrink != null;
        int width = (int) (iconTemplate.mBgBitmap.getWidth() * scale);
        int height = (int) (iconTemplate.mBgBitmap.getHeight() * scale);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        if (this.mIsP3ColorSupport) {
            colorSpace = isBitmapDrawable ? ionBitmapShrink.getColorSpace() : ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            colorSpace = null;
        }
        Bitmap ionBitmapShrink2 = createBitmap(width, height, config, colorSpace);
        canvas.setBitmap(ionBitmapShrink2);
        srcIconDrawable.setBounds(0, 0, (int) (iconTemplate.mMaskBitmap.getWidth() * scale), (int) (iconTemplate.mMaskBitmap.getHeight() * scale));
        srcIconDrawable.draw(canvas);
        if (this.mIsP3ColorSupport && !isBitmapDrawable && ionBitmapShrink2 != null) {
            ionBitmapShrink2.setColorSpace(ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        }
        Bitmap iconBitmapClip = createBitmap(iconTemplate.mMaskBitmap.getWidth(), iconTemplate.mMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888, ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        canvas.restoreToCount(canvasStatus1);
        canvas.setBitmap(iconBitmapClip);
        canvas.drawBitmap(ionBitmapShrink2, 0.0f, 0.0f, mPaint);
        if (maskMode != 0) {
            mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            if (iconTemplate != null && iconBitmapClip != null) {
                setBitmapDensity(iconTemplate.mMaskBitmap, iconBitmapClip.getDensity());
            }
            computeOutlineRect(ionBitmapShrink2, iconRect, iconInfo);
            iconCenter[0] = iconRect.left + (iconRect.width() / 2);
            iconCenter[1] = iconRect.top + (iconRect.height() / 2);
            maskCenter[0] = iconTemplate.mMaskRect.left + (iconTemplate.mMaskRect.width() / 2);
            maskCenter[1] = iconTemplate.mMaskRect.top + (iconTemplate.mMaskRect.height() / 2);
            int offsetX = iconCenter[0] - maskCenter[0];
            int offsetY = iconCenter[1] - maskCenter[1];
            canvas.drawBitmap(iconTemplate.mMaskBitmap, offsetX, offsetY, mPaint);
        }
        computeOutlineRect(iconBitmapClip, iconRect, iconInfo);
        iconCenter[0] = iconRect.left + (iconRect.width() / 2);
        iconCenter[1] = iconRect.top + (iconRect.height() / 2);
        iconBgCenter[0] = iconTemplate.mIconBgRect.left + (iconTemplate.mIconBgRect.width() / 2);
        iconBgCenter[1] = iconTemplate.mIconBgRect.top + (iconTemplate.mIconBgRect.height() / 2);
        int offsetX2 = iconBgCenter[0] - iconCenter[0];
        int offsetY2 = iconBgCenter[1] - iconCenter[1];
        Bitmap ionBitmapWithBg = createBitmap(iconTemplate.mBgBitmap.getWidth(), iconTemplate.mBgBitmap.getHeight(), Bitmap.Config.ARGB_8888, ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        canvas.restoreToCount(canvasStatus1);
        canvas.setBitmap(ionBitmapWithBg);
        mPaint.reset();
        mPaint.setAntiAlias(true);
        mPaint.setFilterBitmap(true);
        if (iconTemplate != null && ionBitmapWithBg != null) {
            setBitmapDensity(iconTemplate.mBgBitmap, ionBitmapWithBg.getDensity());
        }
        canvas.drawBitmap(iconTemplate.mBgBitmap, 0.0f, 0.0f, mPaint);
        canvas.drawBitmap(iconBitmapClip, offsetX2, offsetY2, mPaint);
        return ionBitmapWithBg;
    }

    public Bitmap createDoubleAppBitmap(Context context, Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder) {
        return createDoubleAppBitmap(context, srcIconDrawable, packageName, activityName, addBorder, 1);
    }

    public Bitmap createDoubleAppBitmap(Context context, Drawable srcIconDrawable, String packageName, String activityName, boolean addBorder, int maskMode) throws Resources.NotFoundException {
        float finalScaleHeight;
        Bitmap sourceBitmap = createIconBitmap(context, srcIconDrawable, packageName, activityName, addBorder, maskMode);
        Bitmap cloneFlagBitmap = BitmapFactory.decodeFile(this.mThemePtah + "launcher/clone_flag_normal.png");
        if (cloneFlagBitmap == null) {
            int bitmapDensity = 0;
            if (sourceBitmap != null) {
                bitmapDensity = sourceBitmap.getDensity();
            }
            if (bitmapDensity != 0) {
                context.getResources().getDisplayMetrics().densityDpi = bitmapDensity;
            }
            cloneFlagBitmap = BitmapFactory.decodeResource(context.getResources(), 50464724);
        }
        if (cloneFlagBitmap != null && this.mStandardShape) {
            cloneFlagBitmap = Bitmap.createScaledBitmap(cloneFlagBitmap, this.mIconSize, this.mIconSize, true);
        } else {
            if (sourceBitmap == null && srcIconDrawable != null) {
                return drawableToBitmap(srcIconDrawable, true);
            }
            if (cloneFlagBitmap == null || sourceBitmap == null) {
                return sourceBitmap;
            }
        }
        float finalScaleWidth = 1.0f;
        float finalScaleHeight2 = 1.0f;
        if (!this.mIsOriginOsTheme && !OVERSEA) {
            int srcOffset = getDoubleFlagOffset(sourceBitmap);
            int cloneFlagOffset = getDoubleFlagOffset(cloneFlagBitmap);
            if (cloneFlagOffset != 0) {
                float f = srcOffset / cloneFlagOffset;
                finalScaleWidth = f;
                finalScaleHeight2 = f;
            }
            if (finalScaleHeight2 <= 0.0f || finalScaleWidth <= 0.0f) {
                finalScaleWidth = 1.0f;
                finalScaleHeight = 1.0f;
            } else {
                finalScaleHeight = finalScaleHeight2;
            }
        } else {
            finalScaleHeight = 1.0f;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(finalScaleWidth, finalScaleHeight);
        Bitmap cloneFlagBitmap2 = Bitmap.createBitmap(cloneFlagBitmap, 0, 0, cloneFlagBitmap.getWidth(), cloneFlagBitmap.getHeight(), matrix, true);
        int index = 0;
        if (isAlienMode()) {
            index = getIconTemplatesIndex(packageName);
        }
        float left = 0.0f;
        float top = 0.0f;
        if (isAlienMode() && this.mIconTemplates[index] != null && this.mIconTemplates[index].mMaskBitmap != null) {
            if (this.mIconTemplates[index].radius != this.mVariableIconMaxRadius) {
                if (this.mIconTemplates[index].radius != this.mDefaultVariableIconRadius) {
                    left = 1.5f;
                    top = 0.0f;
                }
            } else {
                left = -1.5f;
                top = 3.0f;
            }
        }
        Bitmap doubleAppBitmap = createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.ARGB_8888, sourceBitmap.getColorSpace());
        Canvas canvas = new Canvas(doubleAppBitmap);
        canvas.setNightMode(0);
        Paint paint = new Paint();
        canvas.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
        canvas.drawBitmap(cloneFlagBitmap2, left, top, paint);
        if (!isAlienMode() && !isMonsterTheme() && !this.mIsOriginOsTheme && isSupportIconRaduisChange() && this.mIconTemplates[index] != null && this.mIconTemplates[index].mMaskBitmap != null) {
            Bitmap finalIcon = createBitmap(this.mIconTemplates[index].mMaskBitmap.getWidth(), this.mIconTemplates[index].mMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888, sourceBitmap.getColorSpace());
            canvas.setBitmap(finalIcon);
            if (finalIcon != null) {
                setBitmapDensity(this.mIconTemplates[index].mMaskBitmap, finalIcon.getDensity());
            }
            canvas.drawBitmap(this.mIconTemplates[index].mMaskBitmap, 0.0f, 0.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(doubleAppBitmap, 0.0f, 0.0f, paint);
            return finalIcon;
        }
        return doubleAppBitmap;
    }

    private int getVariableIconRadius(Context context) {
        int raduisNum;
        String variableIconsRaduis = 1 == this.mDesktopType ? "variable_icons_radius_explore" : "variable_icons_raduis";
        if (this.mVariableiconradiusthemenum != null && !"null".equals(this.mVariableiconradiusthemenum)) {
            variableIconsRaduis = variableIconsRaduis + this.mVariableiconradiusthemenum;
        }
        if (this.mVariableIconMinRadius == -1 || this.mVariableIconMaxRadius == -1) {
            getMinAndMaxRadius(context);
        }
        if (this.mRoundIconRadius == 0) {
            this.mRoundIconRadius = this.mVariableIconMaxRadius;
        }
        int i = this.mDefaultVariableIconRadius;
        if (IS_OS_4_0) {
            int raduisNum2 = getSettingsSystemIntValue(context != null ? context.getContentResolver() : null, DB_EXPLORE_THEME_ICONS_RADIUS_STYLE, 1);
            raduisNum = raduisNum2 == 2 ? this.mSecondVariableIconRadius : this.mDefaultVariableIconRadius;
        } else {
            int raduisNum3 = getSettingsSystemIntValue(context != null ? context.getContentResolver() : null, DB_Theme_Icons_Radius_Explore, -1);
            switch (raduisNum3) {
                case -1:
                    raduisNum = getSettingsSystemIntValue(context != null ? context.getContentResolver() : null, variableIconsRaduis, this.mDefaultVariableIconRadius);
                    break;
                case 0:
                    raduisNum = this.mDefaultVariableIconRadius;
                    break;
                case 1:
                    raduisNum = this.mThirdVariableIconRadius;
                    break;
                case 2:
                    raduisNum = this.mSecondVariableIconRadius;
                    break;
                default:
                    raduisNum = this.mDefaultVariableIconRadius;
                    break;
            }
        }
        if (raduisNum == IQOO_ALIEN_RADIUS_STATUS) {
            return raduisNum;
        }
        if (raduisNum < this.mVariableIconMinRadius) {
            return this.mVariableIconMinRadius;
        }
        if (raduisNum > this.mVariableIconMaxRadius) {
            return this.mVariableIconMaxRadius;
        }
        return raduisNum;
    }

    private int getSettingsSystemIntValue(ContentResolver contentResolver, String dbKey, int defaultValue) {
        if (contentResolver == null || TextUtils.isEmpty(dbKey)) {
            return defaultValue;
        }
        try {
            int intValue = Settings.System.getInt(contentResolver, dbKey, defaultValue);
            return intValue;
        } catch (Exception e) {
            VLog.e(TAG, "getSettingsSystemIntValue dbKey = " + dbKey + ", e = " + e);
            return defaultValue;
        }
    }

    private void getMinAndMaxRadius(Context context) {
        String icon_mask = this.mThemePtah + "launcher/icon_mask.png";
        Bitmap temap = Bitmap.createScaledBitmap(BitmapFactory.decodeFile(icon_mask), this.mIconSize, this.mIconSize, true);
        Rect rect = new Rect();
        this.mVariableIconMinRadius = computeBitmapRadius(temap, rect, true, new IconInfo());
        this.mVariableIconMaxRadius = (rect.width() / 2) + 1;
        this.mVariableIconMaxRadius2 = (this.mVariableIconMaxRadius * 60) / 45;
        VLog.d(TAG, "mVariableIconMinRadius = " + this.mVariableIconMinRadius + " mVariableIconMaxRadius = " + this.mVariableIconMaxRadius + " mVariableIconMaxRadius2 = " + this.mVariableIconMaxRadius2);
        temap.recycle();
    }

    public boolean isNeedRedraw(String packageName, String activityName) {
        if (this.isReadFromOnlinePath || this.mIconsNeedRedraw || mDynamicIconSet.contains(packageName) || mDynamicIconSet.contains(activityName) || this.mNoInterceptActivityIconList.contains(activityName)) {
            return true;
        }
        if (isThemePackageIcon(packageName)) {
            return false;
        }
        return ((!OVERSEA || VivoTheme.mGooglePackageNameList.contains(packageName)) && OVERSEA) || !isThemePackageIcon(activityName);
    }

    public boolean isThemePackageIcon(String packageName) {
        if (packageName == null) {
            return false;
        }
        if (!OVERSEA && isSimpleIconStyleMode(this.mStyleMode) && isSupportSimpleIcon()) {
            return false;
        }
        if (OVERSEA && VivoTheme.mGooglePackageNameList.contains(packageName)) {
            return false;
        }
        if (!OVERSEA && !this.isUseThemeIconByUser && VivoTheme.isOriginByThemePath(this.mThemePtah) && !VivoTheme.mSystemAppInThemeList.contains(packageName)) {
            return false;
        }
        File iconFile = getPackageIconFile(null, packageName, this.mThemePtah);
        return VivoTheme.isFileNotNullAndExists(iconFile) || VivoTheme.isFileNotNullAndExists(getPackageIconFile(iconFile, packageName, VivoTheme.getReuseThemePath(this.mThemePtah)));
    }

    private File getPackageIconFile(File file, String packageName, String path) {
        if (VivoTheme.isStringNullOrEmpty(packageName) || VivoTheme.isStringNullOrEmpty(path)) {
            return null;
        }
        File file2 = new File(path + "icons/" + packageName + ".png");
        if (VivoTheme.isFileNotNullAndExists(file2) || !"com.vivo.email".equals(packageName)) {
            return file2;
        }
        File file3 = new File(path + "icons/com.android.email.png");
        return file3;
    }

    public boolean isSupportIconRaduisChange() {
        return this.mThemeSupportIconRaduisChange;
    }

    private int computeBitmapRadius(Bitmap iconBitmap, Rect iconRect, boolean maskOrBg, IconInfo iconInfo) {
        int radius;
        float fHeight;
        int iWidth;
        int[] iconPixels = new int[iconBitmap.getWidth() * iconBitmap.getHeight()];
        iconBitmap.getPixels(iconPixels, 0, iconBitmap.getWidth(), 0, 0, iconBitmap.getWidth(), iconBitmap.getHeight());
        int radiusX = -1;
        int radiusY = -1;
        double[] diagonals = new double[2];
        boolean isSymmetrical = false;
        computeOutlineRect(iconBitmap, iconRect, iconInfo);
        computeDiagonals(diagonals, iconRect, iconPixels, iconBitmap);
        if (Math.abs(diagonals[0] - diagonals[1]) < 10.0d) {
            isSymmetrical = true;
        }
        if (isSymmetrical) {
            radiusX = Math.abs(iconInfo.mTLPointx - iconInfo.mLTPointx);
            radiusY = Math.abs(iconInfo.mTLPointy - iconInfo.mLTPointy);
            radius = Math.max(radiusX, radiusY);
        } else {
            radius = comfirmRadius(iconBitmap, iconPixels, iconInfo);
            if (radius == -1) {
                return -1;
            }
        }
        if (iconRect.width() > iconRect.height()) {
            fHeight = iconRect.width() * 1.0f;
            iWidth = iconRect.height();
        } else {
            fHeight = iconRect.height() * 1.0f;
            iWidth = iconRect.width();
        }
        float ratio = fHeight / iWidth;
        if (ratio < 1.1f || (radius == 0 && ratio < 1.5f)) {
            if (Math.abs(radiusX - radiusY) < this.mAlienIconRadiusThreshold) {
                if ((radius < iconRect.width() / 2.7d && radius < iconRect.height() / 2.7d) || iconRoundAndBgRound(iconRect.width(), iconRect.height(), radius) || maskOrBg) {
                    return radius;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    private boolean iconRoundAndBgRound(int iconWidth, int iconHeight, int radius) {
        if (iconWidth == 0 || iconHeight == 0 || !this.mStandardShape || radius <= iconWidth * 0.5d * 0.79d || radius <= iconHeight * 0.5d * 0.79d || radius > iconWidth * 0.5d || this.mVariableIconRadius <= this.mVariableIconMaxRadius * 0.82d) {
            return false;
        }
        return true;
    }

    private int comfirmRadius(Bitmap bitmap, int[] pixels, IconInfo iconInfo) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean keepGoing = true;
        for (int y = 0; y < height && keepGoing; y++) {
            for (int x = width - 1; x >= 0 && keepGoing; x--) {
                int alpha = Color.alpha(pixels[(width * y) + x]);
                if (alpha > 100) {
                    iconInfo.mTRPointx = x;
                    iconInfo.mTRPointy = y;
                    keepGoing = false;
                }
            }
        }
        boolean keepGoing2 = true;
        for (int x2 = 0; x2 < width && keepGoing2; x2++) {
            for (int y2 = height - 1; y2 >= 0 && keepGoing2; y2--) {
                int alpha2 = Color.alpha(pixels[(width * y2) + x2]);
                if (alpha2 > 100) {
                    iconInfo.mLBPointx = x2;
                    iconInfo.mLBPointy = y2;
                    keepGoing2 = false;
                }
            }
        }
        boolean keepGoing3 = true;
        for (int x3 = width - 1; x3 >= 0 && keepGoing3; x3--) {
            for (int y3 = height - 1; y3 >= 0 && keepGoing3; y3--) {
                int alpha3 = Color.alpha(pixels[(width * y3) + x3]);
                if (alpha3 > 100) {
                    iconInfo.mRBPointx = x3;
                    iconInfo.mRBPointy = y3;
                    keepGoing3 = false;
                }
            }
        }
        boolean keepGoing4 = true;
        for (int y4 = height - 1; y4 >= 0 && keepGoing4; y4--) {
            for (int x4 = width - 1; x4 >= 0 && keepGoing4; x4--) {
                int alpha4 = Color.alpha(pixels[(width * y4) + x4]);
                if (alpha4 > 100) {
                    iconInfo.mBRPointx = x4;
                    iconInfo.mBRPointy = y4;
                    keepGoing4 = false;
                }
            }
        }
        int y5 = iconInfo.mTLPointx;
        int ltRadius = Math.max(Math.abs(y5 - iconInfo.mLTPointx), Math.abs(iconInfo.mTLPointy - iconInfo.mLTPointy));
        int rtRadius = Math.max(Math.abs(iconInfo.mTRPointx - iconInfo.mRTPointx), Math.abs(iconInfo.mTRPointy - iconInfo.mRTPointy));
        int lbRadius = Math.max(Math.abs(iconInfo.mLBPointx - iconInfo.mBLPointx), Math.abs(iconInfo.mLBPointy - iconInfo.mBLPointy));
        int rbRadius = Math.max(Math.abs(iconInfo.mRBPointx - iconInfo.mBRPointy), Math.abs(iconInfo.mRBPointy - iconInfo.mBRPointy));
        if (OVERSEA && Math.abs(rtRadius - ltRadius) > 40 && Math.abs(lbRadius - rbRadius) > 40) {
            VLog.d(TAG, "comfirmRadius ltRadius = " + String.valueOf(ltRadius) + ", rtRadius = " + String.valueOf(rtRadius) + ", lbRadius = " + String.valueOf(lbRadius) + ", rbRadius = " + String.valueOf(rbRadius));
            return -1;
        }
        int temRadius = Math.max(ltRadius, Math.max(rtRadius, Math.max(lbRadius, rbRadius)));
        return temRadius;
    }

    private void computeDiagonals(double[] diagonals, Rect outline, int[] pixels, Bitmap bitmap) {
        int left = outline.left;
        int right = outline.right;
        int top = outline.top;
        int bottom = outline.bottom;
        int[] LTPoint = new int[2];
        int[] RTPoint = new int[2];
        int[] BRPoint = new int[2];
        int[] BLPoint = new int[2];
        int width = bitmap.getWidth();
        bitmap.getHeight();
        int i = left;
        int j = top;
        while (true) {
            if (i >= right || j >= bottom) {
                break;
            }
            int alpha = (pixels[(j * width) + i] >> 24) & 255;
            if (alpha > 100) {
                LTPoint[0] = i;
                LTPoint[1] = j;
                break;
            } else {
                i++;
                j++;
            }
        }
        int i2 = right - 1;
        int j2 = bottom - 1;
        while (true) {
            if (i2 < left || j2 < top) {
                break;
            }
            int alpha2 = (pixels[(j2 * width) + i2] >> 24) & 255;
            if (alpha2 > 100) {
                BRPoint[0] = i2;
                BRPoint[1] = j2;
                break;
            } else {
                i2--;
                j2--;
            }
        }
        int i3 = right - 1;
        int j3 = top;
        while (true) {
            if (i3 < left || j3 >= bottom) {
                break;
            }
            int alpha3 = (pixels[(j3 * width) + i3] >> 24) & 255;
            if (alpha3 > 100) {
                RTPoint[0] = i3;
                RTPoint[1] = j3;
                break;
            } else {
                i3--;
                j3++;
            }
        }
        int i4 = left;
        int j4 = bottom - 1;
        while (true) {
            if (i4 >= right || j4 < top) {
                break;
            }
            int alpha4 = (pixels[(j4 * width) + i4] >> 24) & 255;
            if (alpha4 > 100) {
                BLPoint[0] = i4;
                BLPoint[1] = j4;
                break;
            } else {
                i4++;
                j4--;
            }
        }
        double diagonalP = Math.sqrt(((BRPoint[0] - LTPoint[0]) * (BRPoint[0] - LTPoint[0])) + ((BRPoint[1] - LTPoint[1]) * (BRPoint[1] - LTPoint[1])));
        double diagonalN = Math.sqrt(((BLPoint[0] - RTPoint[0]) * (BLPoint[0] - RTPoint[0])) + ((BLPoint[1] - RTPoint[1]) * (BLPoint[1] - RTPoint[1])));
        diagonals[0] = diagonalP;
        diagonals[1] = diagonalN;
    }

    private void computeOutlineRect(Bitmap bitmap, Rect rect, IconInfo iconInfo) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int left = 0;
        int right = width;
        int top = 0;
        int bottom = height;
        boolean keepGoing = true;
        for (int y = 0; y < height && keepGoing; y++) {
            for (int x = 0; x < width && keepGoing; x++) {
                int alpha = Color.alpha(pixels[(width * y) + x]);
                if (alpha > 100) {
                    top = y;
                    iconInfo.mTLPointx = x;
                    iconInfo.mTLPointy = y;
                    keepGoing = false;
                }
            }
        }
        boolean keepGoing2 = true;
        for (int x2 = 0; x2 < width && keepGoing2; x2++) {
            for (int y2 = 0; y2 < height && keepGoing2; y2++) {
                int alpha2 = Color.alpha(pixels[(width * y2) + x2]);
                if (alpha2 > 100) {
                    left = x2;
                    iconInfo.mLTPointx = x2;
                    iconInfo.mLTPointy = y2;
                    keepGoing2 = false;
                }
            }
        }
        boolean keepGoing3 = true;
        for (int x3 = width - 1; x3 >= 0 && keepGoing3; x3--) {
            for (int y3 = 0; y3 < height && keepGoing3; y3++) {
                int alpha3 = Color.alpha(pixels[(width * y3) + x3]);
                if (alpha3 > 100) {
                    right = x3;
                    iconInfo.mRTPointx = x3;
                    iconInfo.mRTPointy = y3;
                    keepGoing3 = false;
                }
            }
        }
        boolean keepGoing4 = true;
        for (int y4 = height - 1; y4 >= 0 && keepGoing4; y4--) {
            for (int x4 = 0; x4 <= width - 1 && keepGoing4; x4++) {
                int alpha4 = Color.alpha(pixels[(width * y4) + x4]);
                if (alpha4 > 100) {
                    bottom = y4;
                    iconInfo.mBLPointx = x4;
                    iconInfo.mBLPointy = y4;
                    keepGoing4 = false;
                }
            }
        }
        boolean keepGoing5 = true;
        for (int x5 = 0; x5 < width && keepGoing5; x5++) {
            int alpha5 = Color.alpha(pixels[((width * height) / 2) + x5]);
            if (alpha5 > 100) {
                if (x5 + 3 >= width || (height / 2) + 3 >= height) {
                    iconInfo.color = pixels[((width * height) / 2) + x5];
                } else {
                    iconInfo.color = pixels[(((height / 2) + 3) * width) + x5 + 3];
                }
                keepGoing5 = false;
            }
        }
        rect.set(left, top, right, bottom);
    }

    private Bitmap restoreBitmap(Bitmap bitmap) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (int i = 0; i < height; i++) {
            int j = 0;
            while (true) {
                if (j < width / 2) {
                    int alpha = Color.alpha(pixels[(width * i) + j]);
                    if (alpha <= 200) {
                        j++;
                    } else {
                        int index = j;
                        if (j + 3 < width) {
                            index = j + 3;
                        }
                        int color = pixels[(width * i) + index];
                        for (int k = 0; k < index; k++) {
                            pixels[(width * i) + k] = color;
                        }
                    }
                }
            }
        }
        for (int i2 = 0; i2 < height; i2++) {
            int j2 = width - 1;
            while (true) {
                if (j2 >= width / 2) {
                    int alpha2 = Color.alpha(pixels[(width * i2) + j2]);
                    if (alpha2 <= 200) {
                        j2--;
                    } else {
                        int index2 = j2;
                        if (j2 - 3 > 0) {
                            index2 = j2 - 3;
                        }
                        int color2 = pixels[(width * i2) + index2];
                        for (int k2 = width - 1; k2 > index2; k2--) {
                            pixels[(width * i2) + k2] = color2;
                        }
                    }
                }
            }
        }
        return Bitmap.createBitmap(pixels, width, height, Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0138 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x014d A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0162 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0177 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x018e A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01a9 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01b9 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01c9 A[Catch: Exception -> 0x0107, TRY_ENTER, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01e8 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01f6 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x020b A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0220 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0240 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x024d A[Catch: Exception -> 0x036d, TRY_ENTER, TryCatch #0 {Exception -> 0x036d, blocks: (B:174:0x0110, B:187:0x0132, B:190:0x0147, B:193:0x015c, B:196:0x0171, B:199:0x0186, B:203:0x0198, B:207:0x01a3, B:210:0x01b3, B:213:0x01c3, B:218:0x01e2, B:221:0x01f0, B:224:0x0205, B:227:0x021a, B:231:0x0239, B:237:0x024f, B:241:0x0268, B:245:0x027f, B:249:0x0296, B:253:0x02aa, B:256:0x02ba, B:236:0x024d, B:181:0x0123), top: B:280:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0257 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x026e A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0285 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x029c A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02b0 A[Catch: Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0107, blocks: (B:166:0x00d7, B:168:0x00fa, B:177:0x0116, B:189:0x0138, B:192:0x014d, B:195:0x0162, B:198:0x0177, B:202:0x018e, B:206:0x019f, B:209:0x01a9, B:212:0x01b9, B:215:0x01c9, B:217:0x01db, B:220:0x01e8, B:223:0x01f6, B:226:0x020b, B:229:0x0220, B:234:0x0240, B:239:0x0257, B:243:0x026e, B:247:0x0285, B:251:0x029c, B:255:0x02b0, B:183:0x0127, B:185:0x012b), top: B:284:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readThemeAppIconInfo(android.content.res.Resources r32) throws javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.IconRedrawManger.readThemeAppIconInfo(android.content.res.Resources):void");
    }

    private boolean needReInit(Context context) {
        boolean reInit = false;
        Configuration config = null;
        if (context != null && context.getResources() != null) {
            config = context.getResources().getConfiguration();
        }
        if (config == null) {
            reInit = true;
        }
        int newThemeId = config != null ? config.getThemeId() : this.mOldThemeId;
        if (newThemeId != this.mOldThemeId) {
            reInit = true;
        }
        float density = this.mDensity;
        if (this.mContext != null && this.mContext.getResources() != null && this.mContext.getResources().getDisplayMetrics() != null) {
            density = this.mContext.getResources().getDisplayMetrics().density;
        } else {
            VLog.d(TAG, "needReInit context maybe null");
        }
        if (density != this.mDensity) {
            reInit = true;
            if (DEBUG) {
                VLog.d(TAG, "needReInit density:" + density + " mDensity:" + this.mDensity);
            }
        }
        int desktopType = getSettingsProviderIntValue(this.mContext, CURRENT_DESKTOP_TYPE, 1, this.mUserId);
        if (desktopType != this.mDesktopType) {
            return true;
        }
        int styleModeTemp = getSettingsProviderIntValue(this.mContext, 1 == this.mDesktopType ? THEME_ICONS_STYLE_EXPLORE : THEME_ICONS_STYLE, 1, this.mUserId);
        if (styleModeTemp != this.mStyleMode) {
            if (DEBUG) {
                VLog.d(TAG, "needReInit styleMode = " + String.valueOf(styleModeTemp) + ", mStyleMode = " + String.valueOf(this.mStyleMode));
            }
            return true;
        }
        if (isSupportIconRaduisChange()) {
            int raduisNum = getVariableIconRadius(context);
            if (raduisNum != this.mVariableIconRadius) {
                reInit = true;
            }
            if (DEBUG) {
                VLog.d(TAG, "needReInit raduisNum:" + raduisNum + " mVariableIconRadius:" + this.mVariableIconRadius);
            }
        }
        return reInit;
    }

    private int getSettingsProviderIntValue(Context context, String dbKey, int defaultValue, int userId) {
        if (context == null) {
            return defaultValue;
        }
        try {
            if (context.getContentResolver() == null) {
                return defaultValue;
            }
            int intValue = Settings.System.getIntForUser(context.getContentResolver(), dbKey, defaultValue, userId);
            return intValue;
        } catch (Exception e) {
            VLog.e(TAG, "getSettingsProviderIntValue " + dbKey + ", defaultValue = " + String.valueOf(defaultValue) + ", userId = " + String.valueOf(userId) + ", e = " + e.toString());
            return defaultValue;
        }
    }

    private void createIconPath(IconTemplate iconTemplate, Path pathTemplate, int variableIconRadius, int offset) {
        int width;
        int height;
        Bitmap modelBitmap;
        int variableIconRadius2;
        int radius;
        int contentHeight;
        float progress;
        int currRadius;
        boolean willBeCircle;
        int width2 = this.mIconWidth;
        int height2 = this.mIconHeight;
        Bitmap modelBitmap2 = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_bg_one.png");
        if (modelBitmap2 != null) {
            Bitmap modelBitmap3 = Bitmap.createScaledBitmap(modelBitmap2, this.mIconSize, this.mIconSize, true);
            int width3 = modelBitmap3.getWidth();
            int height3 = modelBitmap3.getHeight();
            width = width3;
            height = height3;
            modelBitmap = modelBitmap3;
        } else {
            width = width2;
            height = height2;
            modelBitmap = modelBitmap2;
        }
        if (variableIconRadius > 0) {
            variableIconRadius2 = variableIconRadius;
        } else {
            int variableIconRadius3 = this.mDefaultVariableIconRadius;
            if (variableIconRadius3 <= 0) {
                variableIconRadius3 = 10;
            }
            VLog.d(TAG, "createIconPath Error variableIconRadius:" + variableIconRadius3);
            variableIconRadius2 = variableIconRadius3;
        }
        int radius2 = (this.mVariableIconMaxRadius2 * variableIconRadius2) / this.mVariableIconMaxRadius;
        int maxRadius = this.mVariableIconMaxRadius2;
        if ((variableIconRadius2 == this.mRoundIconRadius || variableIconRadius2 == this.mVariableIconMaxRadius) && isAlienThemeAndRaduisChange()) {
            VLog.d(TAG, "addCircle variableIconRadius:" + variableIconRadius2);
            iconTemplate.radius = this.mRoundIconRadius;
            pathTemplate.reset();
            pathTemplate.addCircle(width / 2, height / 2, this.mRoundIconRadius + (offset / 2), Path.Direction.CW);
            return;
        }
        RectF modelBitmapRect = new RectF();
        if (modelBitmap == null || modelBitmap.isRecycled() || width <= 0 || height <= 0) {
            VLog.e(TAG, "createRoundBitmap parameter has problem!");
        }
        if (radius2 <= maxRadius) {
            radius = radius2;
        } else {
            radius = maxRadius;
        }
        calculateModelBitmapOutlineRect(modelBitmap, width, height, modelBitmapRect);
        if (modelBitmapRect.left < 0.0f) {
            VLog.e(TAG, "fill content padding fail!");
        }
        int contentWidth = width - ((int) (modelBitmapRect.left + modelBitmapRect.right));
        int contentHeight2 = height - ((int) (modelBitmapRect.top + modelBitmapRect.bottom));
        int contentSize = Math.min(contentWidth, contentHeight2) + offset;
        int contentSize2 = contentSize >> 1;
        if (DEBUG) {
            contentHeight = contentHeight2;
            VLog.d(TAG, "contentSize:" + contentSize);
        } else {
            contentHeight = contentHeight2;
        }
        if (contentSize2 <= 0) {
            VLog.e(TAG, "icon'content size is too small!");
        }
        if (radius > contentSize2) {
            currRadius = contentSize2;
            willBeCircle = true;
            progress = (radius - contentSize2) / (maxRadius - contentSize2);
        } else {
            progress = 0.0f;
            currRadius = radius;
            willBeCircle = false;
        }
        int halfContentSize = contentSize2 - 1;
        createVariableRadiusPath(currRadius - 1, halfContentSize, willBeCircle, progress, pathTemplate);
    }

    private Bitmap createIconBg(IconTemplate iconTemplate) {
        Bitmap defaultBg;
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(Color.rgb(255, 255, 255));
        bitmapPaint.setStyle(Paint.Style.FILL);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        int w = this.mIconSize;
        int h = this.mIconSize;
        Bitmap bm = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setBitmap(bm);
        if (iconTemplate.radius == this.mDefaultVariableIconRadius && new File(this.mThemePtah + "launcher/icon_bg_default.png").exists() && (defaultBg = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_bg_default.png")) != null) {
            return Bitmap.createScaledBitmap(defaultBg, this.mIconSize, this.mIconSize, true);
        }
        canvas.save();
        if (iconTemplate.radius != this.mRoundIconRadius || !isAlienThemeAndRaduisChange()) {
            canvas.translate(w / 2, w / 2);
        }
        canvas.drawPath(iconTemplate.mPathTemplate, bitmapPaint);
        canvas.restore();
        return bm;
    }

    private Bitmap createIconMask(IconTemplate iconTemplate) {
        Bitmap defaultMask;
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(-16777216);
        bitmapPaint.setStyle(Paint.Style.FILL);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        int w = this.mIconSize;
        int h = this.mIconSize;
        Bitmap bm = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setBitmap(bm);
        if (iconTemplate.radius == this.mDefaultVariableIconRadius && new File(this.mThemePtah + "launcher/icon_mask_two.png").exists()) {
            Bitmap defaultMask2 = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_mask_two.png");
            if (defaultMask2 != null) {
                return Bitmap.createScaledBitmap(defaultMask2, this.mIconSize, this.mIconSize, true);
            }
        } else if ((OVERSEA || IS_OS_4_0) && iconTemplate.radius == this.mSecondVariableIconRadius && new File(this.mThemePtah + "launcher/icon_mask_three.png").exists()) {
            Bitmap defaultMask3 = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_mask_three.png");
            if (defaultMask3 != null) {
                return Bitmap.createScaledBitmap(defaultMask3, this.mIconSize, this.mIconSize, true);
            }
        } else if (OVERSEA && iconTemplate.radius == this.mThirdVariableIconRadius && new File(this.mThemePtah + "launcher/icon_mask_four.png").exists()) {
            Bitmap defaultMask4 = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_mask_four.png");
            if (defaultMask4 != null) {
                return Bitmap.createScaledBitmap(defaultMask4, this.mIconSize, this.mIconSize, true);
            }
        } else if (OVERSEA && iconTemplate.radius == this.mFourthVariableIconRadius && new File(this.mThemePtah + "launcher/icon_mask_five.png").exists() && (defaultMask = BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_mask_five.png")) != null) {
            return Bitmap.createScaledBitmap(defaultMask, this.mIconSize, this.mIconSize, true);
        }
        canvas.save();
        if (iconTemplate.radius != this.mRoundIconRadius || !isAlienThemeAndRaduisChange()) {
            canvas.translate(w / 2, w / 2);
        }
        canvas.drawPath(iconTemplate.mPathTemplate, bitmapPaint);
        canvas.restore();
        return bm;
    }

    private Bitmap createIconBorder(IconTemplate iconTemplate) {
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(-1184275);
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setStrokeWidth(1.5f);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        int w = this.mIconSize;
        int h = this.mIconSize;
        Bitmap bm = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setBitmap(bm);
        if (!isSupportIconRaduisChange() || (iconTemplate.radius == this.mDefaultVariableIconRadius && new File(this.mThemePtah + "launcher/icon_border.png").exists())) {
            Bitmap defaultBorder = tintBitmap(BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_border.png"), -4539718);
            if (defaultBorder != null) {
                return Bitmap.createScaledBitmap(defaultBorder, this.mIconSize, this.mIconSize, true);
            }
            return defaultBorder;
        }
        if ((OVERSEA || IS_OS_4_0) && (!isSupportIconRaduisChange() || (iconTemplate.radius == this.mSecondVariableIconRadius && new File(this.mThemePtah + "launcher/icon_border_two.png").exists()))) {
            Bitmap defaultBorder2 = tintBitmap(BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_border_two.png"), -4539718);
            if (defaultBorder2 != null) {
                return Bitmap.createScaledBitmap(defaultBorder2, this.mIconSize, this.mIconSize, true);
            }
            return defaultBorder2;
        }
        if (OVERSEA && (!isSupportIconRaduisChange() || (iconTemplate.radius == this.mThirdVariableIconRadius && new File(this.mThemePtah + "launcher/icon_border_three.png").exists()))) {
            Bitmap defaultBorder3 = tintBitmap(BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_border_three.png"), -4539718);
            if (defaultBorder3 != null) {
                return Bitmap.createScaledBitmap(defaultBorder3, this.mIconSize, this.mIconSize, true);
            }
            return defaultBorder3;
        }
        if (OVERSEA && (!isSupportIconRaduisChange() || (iconTemplate.radius == this.mFourthVariableIconRadius && new File(this.mThemePtah + "launcher/icon_border_four.png").exists()))) {
            Bitmap defaultBorder4 = tintBitmap(BitmapFactory.decodeFile(this.mThemePtah + "launcher/icon_border_four.png"), -4539718);
            if (defaultBorder4 != null) {
                return Bitmap.createScaledBitmap(defaultBorder4, this.mIconSize, this.mIconSize, true);
            }
            return defaultBorder4;
        }
        canvas.save();
        if (iconTemplate.radius != this.mRoundIconRadius || !isAlienThemeAndRaduisChange()) {
            canvas.translate(w / 2, w / 2);
        }
        canvas.drawPath(iconTemplate.mPathTemplate, bitmapPaint);
        canvas.restore();
        return bm;
    }

    private void createVariableRadiusPath(int radius, int halfContentSize, boolean willBeCircle, float progress, Path pathTemplate) {
        Path pathTemplate2;
        int i = radius;
        int i2 = halfContentSize;
        if (pathTemplate != null) {
            pathTemplate2 = pathTemplate;
        } else {
            pathTemplate2 = new Path();
        }
        pathTemplate2.reset();
        double d = 3.0d;
        if (!willBeCircle) {
            pathTemplate2.moveTo(0.0f, i2);
            int start = i2 - i;
            pathTemplate2.lineTo(start, i2);
            int count = (i + 1) * 2;
            float[] rightTopPoints = new float[count];
            float[] leftTopPoints = new float[count];
            float[] leftBottomPoints = new float[count];
            int index = 0;
            int i3 = start;
            while (i3 <= i2) {
                float value = ((float) Math.pow(Math.pow(i, 3.0d) - Math.pow(i3 - start, 3.0d), 0.33333334f)) + start;
                int nextIndex = index + 1;
                rightTopPoints[index] = value;
                rightTopPoints[nextIndex] = -i3;
                leftTopPoints[index] = -i3;
                leftTopPoints[nextIndex] = -value;
                leftBottomPoints[index] = -value;
                leftBottomPoints[nextIndex] = i3;
                index += 2;
                pathTemplate2.lineTo(i3, value);
                i3++;
                i = radius;
                i2 = halfContentSize;
            }
            int index2 = 0;
            pathTemplate2.lineTo(halfContentSize, -start);
            for (int i4 = start; i4 <= halfContentSize; i4++) {
                float x = rightTopPoints[index2];
                float y = rightTopPoints[index2 + 1];
                index2 += 2;
                pathTemplate2.lineTo(x, y);
            }
            int index3 = 0;
            pathTemplate2.lineTo(-start, -halfContentSize);
            for (int i5 = start; i5 <= halfContentSize; i5++) {
                float x2 = leftTopPoints[index3];
                float y2 = leftTopPoints[index3 + 1];
                index3 += 2;
                pathTemplate2.lineTo(x2, y2);
            }
            int index4 = 0;
            pathTemplate2.lineTo(-halfContentSize, start);
            for (int i6 = start; i6 <= halfContentSize; i6++) {
                float x3 = leftBottomPoints[index4];
                float y3 = leftBottomPoints[index4 + 1];
                index4 += 2;
                pathTemplate2.lineTo(x3, y3);
            }
            pathTemplate2.close();
            return;
        }
        pathTemplate2.moveTo(0.0f, i2);
        int count2 = (radius + 1) * 2;
        float[] rightTopPoints2 = new float[count2];
        float[] leftTopPoints2 = new float[count2];
        float[] leftBottomPoints2 = new float[count2];
        int index5 = 0;
        int i7 = 0;
        while (i7 <= i2) {
            Path pathTemplate3 = pathTemplate2;
            float value1 = (float) Math.pow(Math.pow(radius, d) - Math.pow(i7, d), 0.33333334f);
            int count3 = count2;
            float value2 = (float) Math.pow(Math.pow(radius, 2.0d) - Math.pow(i7, 2.0d), 0.5f);
            float value3 = ((value2 - value1) * progress) + value1;
            int nextIndex2 = index5 + 1;
            rightTopPoints2[index5] = value3;
            rightTopPoints2[nextIndex2] = -i7;
            leftTopPoints2[index5] = -i7;
            leftTopPoints2[nextIndex2] = -value3;
            leftBottomPoints2[index5] = -value3;
            leftBottomPoints2[nextIndex2] = i7;
            index5 += 2;
            pathTemplate3.lineTo(i7, value3);
            i7++;
            i2 = halfContentSize;
            pathTemplate2 = pathTemplate3;
            count2 = count3;
            d = 3.0d;
        }
        Path pathTemplate4 = pathTemplate2;
        int index6 = 0;
        for (int i8 = 0; i8 <= halfContentSize; i8++) {
            float x4 = rightTopPoints2[index6];
            float y4 = rightTopPoints2[index6 + 1];
            index6 += 2;
            pathTemplate4.lineTo(x4, y4);
        }
        int index7 = 0;
        for (int i9 = 0; i9 <= halfContentSize; i9++) {
            float x5 = leftTopPoints2[index7];
            float y5 = leftTopPoints2[index7 + 1];
            index7 += 2;
            pathTemplate4.lineTo(x5, y5);
        }
        int index8 = 0;
        for (int i10 = 0; i10 <= halfContentSize; i10++) {
            float x6 = leftBottomPoints2[index8];
            float y6 = leftBottomPoints2[index8 + 1];
            index8 += 2;
            pathTemplate4.lineTo(x6, y6);
        }
        pathTemplate4.close();
    }

    private void calculateModelBitmapOutlineRect(Bitmap modelBitmap, int width, int height, RectF modelBitmapRect) {
        int halfWidth;
        int halfHeight;
        modelBitmapRect.set(-1.0f, -1.0f, -1.0f, -1.0f);
        if (modelBitmap == null || modelBitmap.isRecycled() || width <= 0 || height <= 0 || (halfWidth = width >> 1) == 0 || (halfHeight = height >> 1) == 0) {
            return;
        }
        int padding = 0;
        int length = width * height;
        int[] pixels = new int[length];
        modelBitmap.getPixels(pixels, 0, width, 0, 0, width, height);
        int offset = halfHeight * width;
        for (int i = offset; i < length && pixels[i] == 0; i++) {
            padding++;
        }
        if (padding >= halfWidth) {
            modelBitmapRect.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon horizontal content size is too small");
            return;
        }
        modelBitmapRect.left = padding;
        int padding2 = 0;
        for (int i2 = (width - 1) + offset; i2 >= offset && pixels[i2] == 0; i2--) {
            padding2++;
        }
        if (padding2 >= halfWidth) {
            modelBitmapRect.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon horizontal content size is too small");
            return;
        }
        modelBitmapRect.right = padding2;
        int padding3 = 0;
        for (int row = 0; row < height; row++) {
            int index = (row * width) + halfWidth;
            if (pixels[index] != 0) {
                break;
            }
            padding3++;
        }
        if (padding3 >= halfHeight) {
            modelBitmapRect.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon vertical content size is too small");
            return;
        }
        modelBitmapRect.top = padding3;
        int padding4 = 0;
        for (int row2 = height - 1; row2 >= 0; row2--) {
            int index2 = (row2 * width) + halfWidth;
            if (pixels[index2] != 0) {
                break;
            }
            padding4++;
        }
        if (padding4 >= halfHeight) {
            modelBitmapRect.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon vertical content size is too small");
        } else {
            modelBitmapRect.bottom = padding4;
        }
    }

    private int getFactIconSize(Bitmap bitmap, int direction) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] pix = new int[width * height];
        bitmap.getPixels(pix, 0, width, 0, 0, width, height);
        int size = 0;
        if (direction == 1001) {
            for (int x = 0; x < width; x++) {
                int y = 0;
                while (true) {
                    if (y >= height) {
                        break;
                    }
                    if (!isActivePix(pix[(y * width) + x])) {
                        y++;
                    } else {
                        size = x;
                        break;
                    }
                }
            }
            return size;
        }
        if (direction == 1002) {
            for (int x2 = width - 1; x2 >= 0; x2--) {
                int y2 = 0;
                while (true) {
                    if (y2 >= height) {
                        break;
                    }
                    if (!isActivePix(pix[(y2 * width) + x2])) {
                        y2++;
                    } else {
                        size = x2;
                        break;
                    }
                }
            }
            return size;
        }
        if (direction == 1003) {
            int size2 = 0;
            for (int size3 = 0; size3 < height; size3++) {
                int x3 = 0;
                while (true) {
                    if (size3 < width) {
                        try {
                            if (!isActivePix(pix[(size3 * width) + x3])) {
                                x3++;
                            } else {
                                size2 = size3;
                                break;
                            }
                        } catch (Exception e) {
                        }
                    }
                }
            }
            return size2;
        }
        if (direction == 1004) {
            int size4 = 0;
            for (int size5 = height - 1; size5 >= 0; size5--) {
                int x4 = 0;
                while (true) {
                    if (x4 < width) {
                        try {
                            if (!isActivePix(pix[(size5 * width) + x4])) {
                                x4++;
                            } else {
                                size4 = size5;
                                break;
                            }
                        } catch (Exception e2) {
                        }
                    }
                }
            }
            return size4;
        }
        return 0;
    }

    private int getDoubleFlagOffset(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] pix = new int[width * height];
        bitmap.getPixels(pix, 0, width, 0, 0, width, height);
        int[] offset = new int[2];
        boolean keepGoing = true;
        for (int y = height - 1; y >= 0 && keepGoing; y--) {
            for (int x = width - 1; x >= 0 && keepGoing; x--) {
                if (isActivePix(pix[(y * width) + x])) {
                    offset[0] = x;
                    offset[1] = y;
                    keepGoing = false;
                }
            }
        }
        int y2 = offset[0];
        return Math.max(y2, offset[1]);
    }

    private boolean isActivePix(int color) {
        if (color >= 0) {
            return false;
        }
        return true;
    }

    public boolean isOpenThemeStyle() throws ParserConfigurationException, SAXException, IOException {
        String xmlPath = this.mThemePtah + "description.xml";
        File xmlFile = new File(xmlPath);
        if (!xmlFile.exists()) {
            return false;
        }
        try {
            InputStream mInputStream = new FileInputStream(xmlFile);
            SAXParserFactory mFactory = SAXParserFactory.newInstance();
            SAXParser parser = mFactory.newSAXParser();
            XmlFileReadHandler mXmlFileReadHandler = new XmlFileReadHandler();
            parser.parse(mInputStream, mXmlFileReadHandler);
            HashMap<String, String> themeInfo = mXmlFileReadHandler.getThemeInfo();
            boolean openTheme = Boolean.parseBoolean(themeInfo.get(RcsContactPresenceTuple.TUPLE_BASIC_STATUS_OPEN));
            return openTheme;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isAlienThemeAndRaduisChange() {
        return isSupportIconRaduisChange() && !this.mIconsNeedRedraw;
    }

    private boolean isVivoStyleTheme() {
        return this.mVivoStyleTheme;
    }

    public boolean isMonsterTheme() {
        return this.sMonsteruiVersion >= 2;
    }

    private void initOtherIconTemplate() {
        IconInfo iconInfo = new IconInfo();
        createIconPath(this.mIconTemplates[0], this.mIconTemplates[0].mPathTemplate, this.mVariableIconMinRadius, 0);
        createIconPath(this.mIconTemplates[0], this.mIconTemplates[0].mPathTemplateMMode, this.mVariableIconMinRadius, -4);
        this.mIconTemplates[0].radius = this.mVariableIconMinRadius;
        this.mIconTemplates[0].mMaskBitmap = createIconMask(this.mIconTemplates[0]);
        this.mIconTemplates[0].mBgBitmap = createIconBg(this.mIconTemplates[0]);
        this.mIconTemplates[0].mBorderBitmap = createIconBorder(this.mIconTemplates[0]);
        this.mIconTemplates[0].mMaskRadius = computeBitmapRadius(this.mIconTemplates[0].mMaskBitmap, this.mIconTemplates[0].mMaskRect, true, iconInfo);
        this.mIconTemplates[0].mIconBgRadius = this.mIconTemplates[0].mMaskRadius;
        this.mIconTemplates[0].mIconBgRect = this.mIconTemplates[0].mMaskRect;
        createIconPath(this.mIconTemplates[1], this.mIconTemplates[1].mPathTemplate, this.mSecondVariableIconRadius, 2);
        createIconPath(this.mIconTemplates[1], this.mIconTemplates[1].mPathTemplateMMode, this.mSecondVariableIconRadius, -2);
        this.mIconTemplates[1].radius = this.mSecondVariableIconRadius;
        this.mIconTemplates[1].mMaskBitmap = Bitmap.createScaledBitmap(createIconMask(this.mIconTemplates[1]), this.mIconSize, this.mIconSize, true);
        this.mIconTemplates[1].mBgBitmap = Bitmap.createScaledBitmap(createIconBg(this.mIconTemplates[1]), this.mIconSize, this.mIconSize, true);
        this.mIconTemplates[1].mBorderBitmap = createIconBorder(this.mIconTemplates[1]);
        this.mIconTemplates[1].mMaskRadius = computeBitmapRadius(this.mIconTemplates[1].mMaskBitmap, this.mIconTemplates[1].mMaskRect, true, iconInfo);
        this.mIconTemplates[1].mIconBgRadius = this.mIconTemplates[1].mMaskRadius;
        this.mIconTemplates[1].mIconBgRect = this.mIconTemplates[1].mMaskRect;
        createIconPath(this.mIconTemplates[2], this.mIconTemplates[2].mPathTemplate, this.mRoundIconRadius, 0);
        createIconPath(this.mIconTemplates[2], this.mIconTemplates[2].mPathTemplateMMode, this.mRoundIconRadius, -4);
        this.mIconTemplates[2].radius = this.mRoundIconRadius;
        this.mIconTemplates[2].mMaskBitmap = Bitmap.createScaledBitmap(createIconMask(this.mIconTemplates[2]), this.mIconSize, this.mIconSize, true);
        this.mIconTemplates[2].mBgBitmap = Bitmap.createScaledBitmap(createIconBg(this.mIconTemplates[2]), this.mIconSize, this.mIconSize, true);
        this.mIconTemplates[2].mBorderBitmap = createIconBorder(this.mIconTemplates[2]);
        this.mIconTemplates[2].mMaskRadius = computeBitmapRadius(this.mIconTemplates[2].mMaskBitmap, this.mIconTemplates[2].mMaskRect, true, iconInfo);
        this.mIconTemplates[2].mIconBgRadius = this.mIconTemplates[2].mMaskRadius;
        this.mIconTemplates[2].mIconBgRect = this.mIconTemplates[2].mMaskRect;
    }

    private Bitmap scaleBitmap(Bitmap origin, float ratio) {
        if (origin == null) {
            return null;
        }
        int width = origin.getWidth();
        int height = origin.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(ratio, ratio);
        Bitmap newBM = Bitmap.createBitmap(origin, 0, 0, width, height, matrix, true);
        if (newBM.equals(origin)) {
            return newBM;
        }
        origin.recycle();
        return newBM;
    }

    private static Bitmap tintBitmap(Bitmap inBitmap, int tintColor) {
        if (inBitmap == null) {
            VLog.w(TAG, "icon_border is null. exist?");
            return null;
        }
        Bitmap outBitmap = Bitmap.createBitmap(inBitmap.getWidth(), inBitmap.getHeight(), inBitmap.getConfig());
        Canvas canvas = new Canvas(outBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(tintColor, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(inBitmap, 0.0f, 0.0f, paint);
        return outBitmap;
    }

    public boolean isAlienMode() {
        boolean alienMode;
        if (!isSupportIconRaduisChange()) {
            return false;
        }
        if (this.mVariableIconRadius == IQOO_ALIEN_RADIUS_STATUS) {
            alienMode = true;
        } else {
            alienMode = false;
        }
        VLog.d(TAG, "sMonsteruiVersion:" + this.sMonsteruiVersion + " alienMode:" + alienMode);
        return alienMode;
    }

    private boolean isMonsterModeIcon() {
        if (!isMonsterTheme()) {
            if (DEBUG) {
                VLog.d(TAG, "!isMonsterTheme() monsterMode = false");
            }
            return false;
        }
        int powerSaveType = Settings.System.getInt(ActivityThread.currentApplication().getContentResolver(), "power_save_type", 0);
        if (powerSaveType == 5) {
            if (DEBUG) {
                VLog.d(TAG, "powerSaveType == 5 monsterMode = true");
            }
            return true;
        }
        if (DEBUG) {
            VLog.d(TAG, "powerSaveType != 5 monsterMode = false");
        }
        return false;
    }

    private int getIconTemplatesIndex(String packageName) {
        int index = 1;
        if (this.mVariableIconRadius == IQOO_ALIEN_RADIUS_STATUS && this.mThemeIconManager != null) {
            index = this.mThemeIconManager.getMaskType(packageName);
        }
        VLog.d(TAG, "packageName:" + packageName + " index:" + index);
        if (index != 0 && index != 1 && index != 2) {
            return 1;
        }
        return index;
    }

    class IconInfo {
        int color;
        int mBLPointx;
        int mBLPointy;
        int mBRPointx;
        int mBRPointy;
        int mLBPointx;
        int mLBPointy;
        int mLTPointx;
        int mLTPointy;
        int mRBPointx;
        int mRBPointy;
        int mRTPointx;
        int mRTPointy;
        int mTLPointx;
        int mTLPointy;
        int mTRPointx;
        int mTRPointy;

        IconInfo() {
        }
    }

    class IconTemplate {
        Bitmap mBgBitmap;
        Bitmap mBorderBitmap;
        int mIconBgRadius;
        Bitmap mMaskBitmap;
        int mMaskRadius;
        int radius;
        Rect mMaskRect = new Rect();
        Rect mIconBgRect = new Rect();
        Path mPathTemplate = new Path();
        Path mPathTemplateMMode = new Path();

        IconTemplate() {
        }
    }

    public Bitmap getActionIcon(String packageName, String activityName, Context context) {
        boolean isContactDialerTogether = false;
        if (packageName != null && activityName != null) {
            isContactDialerTogether = CONTACT_DIALER.equals(new ComponentName(packageName, activityName));
        }
        if (IS_FLIP_DEVICE && FLIP_DIALER_ACTIVITYNAME.equalsIgnoreCase(activityName)) {
            isContactDialerTogether = true;
        }
        Bitmap out = null;
        int status = isContactDialerTogether ? Settings.System.getIntForUser(context.getContentResolver(), "com.android.dialer.icon.status", 0, this.mUserId) : Settings.System.getIntForUser(context.getContentResolver(), packageName + ".icon.status", 0, this.mUserId);
        String iconpath = isContactDialerTogether ? this.mThemePtah + VivoTheme.getThemeIconPath(this.mThemePtah) + "dynamic_icon/" + activityName + "/" + status + ".png" : this.mThemePtah + VivoTheme.getThemeIconPath(this.mThemePtah) + "dynamic_icon/" + packageName + "/" + status + ".png";
        File iconFile = new File(iconpath);
        if (VivoTheme.isFileNotNullAndExists(iconFile)) {
            out = BitmapFactory.decodeFile(iconpath);
        } else {
            String pathReuse = VivoTheme.getReuseThemePath(this.mThemePtah);
            if (VivoTheme.isStringNotNullAndNotEmpty(pathReuse)) {
                iconpath = isContactDialerTogether ? pathReuse + VivoTheme.getThemeIconPath(pathReuse) + "dynamic_icon/" + activityName + "/" + status + ".png" : pathReuse + VivoTheme.getThemeIconPath(pathReuse) + "dynamic_icon/" + packageName + "/" + status + ".png";
                File iconFile2 = new File(iconpath);
                if (VivoTheme.isFileNotNullAndExists(iconFile2)) {
                    out = BitmapFactory.decodeFile(iconpath);
                }
            }
        }
        VLog.d(TAG, "iconpath:" + iconpath);
        return out;
    }

    public List getDynamicIconList() {
        return new ArrayList(mDynamicIconSet);
    }

    public Bitmap getCurrentRadiusBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            int w = bitmap.getWidth();
            Bitmap bm = Bitmap.createBitmap(w, w, Bitmap.Config.ARGB_8888);
            Canvas c = new Canvas(bm);
            Paint bitmapPaint = new Paint(1);
            bitmapPaint.setColor(-16777216);
            bitmapPaint.setStyle(Paint.Style.FILL);
            bitmapPaint.setAntiAlias(true);
            bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
            if (this.mIconTemplates[0].mMaskBitmap != null) {
                c.drawBitmap(this.mIconTemplates[0].mMaskBitmap, (Rect) null, new Rect(0, 0, w, w), bitmapPaint);
            }
            bitmapPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            c.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, w, w), bitmapPaint);
            return bm;
        }
        return bitmap;
    }

    private int getUserid() {
        try {
            int userid = ActivityManager.getCurrentUser();
            VLog.d(TAG, "getUserid userid = " + userid);
            return userid;
        } catch (Exception e) {
            VLog.e(TAG, "getUserid error = " + e);
            return 0;
        }
    }

    private String getDensityResPath(Resources res) {
        int density = res.getDisplayMetrics().densityDpi;
        if (density > 640) {
            density = 640;
        }
        switch (density) {
            case 240:
                return "hdpi/";
            case 300:
                return "300dpi/";
            case 320:
                return "xhdpi/";
            case 440:
                return "440dpi/";
            case 480:
                return "xxhdpi/";
            case 600:
                return "600dpi/";
            case 640:
                return "xxxhdpi/";
            default:
                return null;
        }
    }

    private void initOnlineIconPath() {
        try {
            if (!OVERSEA && this.mSourcePackageName != null && "com.bbk.launcher2".equals(this.mSourcePackageName) && "off".equals(SystemProperties.get("persist.sys.onlineIcon.frameworkSwitch", "off"))) {
                SystemProperties.set("persist.sys.onlineIcon.frameworkSwitch", "on");
            }
        } catch (Exception e) {
            VLog.e(TAG, "Set online icon framework switch error = " + e.toString());
        }
        if (this.mThemePtah != null && this.mThemePtah.contains("/data/bbkcore/theme/")) {
            this.mOnlineIconPath = this.mThemePtah.replace("/data/bbkcore/theme/", this.mOnlineIconPath);
            return;
        }
        if (this.mThemePtah != null && this.mThemePtah.contains("/oem/etc/theme/")) {
            this.mOnlineIconPath = this.mThemePtah.replace("/oem/etc/theme/", this.mOnlineIconPath);
        } else if (this.mThemePtah != null && this.mThemePtah.contains("/system/etc/theme/")) {
            this.mOnlineIconPath = this.mThemePtah.replace("/system/etc/theme/", this.mOnlineIconPath);
        }
    }

    private Drawable getDrawableFromOnlinePath(Context context, String onLineIconPath, File onLineIconFile, Drawable drawable) {
        if (DEBUG) {
            VLog.d(TAG, "getDrawableFromOnlinePath use new icon path : " + onLineIconPath);
        }
        if (onLineIconFile != null && onLineIconFile.exists()) {
            try {
                Bitmap bitmap = BitmapFactory.decodeFile(onLineIconPath);
                if (bitmap != null) {
                    return new BitmapDrawable(context.getResources(), bitmap);
                }
                return drawable;
            } catch (Exception e) {
                VLog.e(TAG, "getDrawableFromOnlinePath e = " + e);
                return null;
            }
        }
        return drawable;
    }

    private Drawable updateFromOnlineIconPath(Context context, String packageName, String activityName) {
        Drawable drawable = null;
        int prefRedrawThirdApp = Settings.System.getIntForUser(context.getContentResolver(), "pref_redraw_third_app", 1, this.mUserId);
        this.isUseThemeIconByUser = 1 == prefRedrawThirdApp;
        if (DEBUG && !this.isUseThemeIconByUser) {
            VLog.d(TAG, "isUseThemeIconForThirdApp packageName = " + packageName + ", prefRedrawThirdApp = " + prefRedrawThirdApp + ", isUseThemeIconByUser = " + this.isUseThemeIconByUser);
        }
        if (OVERSEA) {
            StringBuilder onLineIconPath = new StringBuilder("/data/bbkcore/appstore/icons/").append(activityName).append(".png");
            File onLineIconFile = new File(onLineIconPath.toString());
            drawable = getDrawableFromOnlinePath(context, onLineIconPath.toString(), onLineIconFile, null);
            if (drawable != null) {
                this.isReadFromOnlinePath = true;
                return drawable;
            }
            this.isReadFromOnlinePath = false;
        }
        if (this.isUseThemeIconByUser || VivoTheme.mSystemAppInThemeList.contains(packageName)) {
            if (!this.mIsOriginOsTheme) {
                if (this.mThemePtah != null && this.mThemePtah.contains("data/bbkcore/theme") && !isThemePackageIcon(packageName)) {
                    if (((OVERSEA && !VivoTheme.mGooglePackageNameList.contains(packageName)) || !OVERSEA) && isThemePackageIcon(activityName)) {
                        return drawable;
                    }
                } else {
                    return drawable;
                }
            }
            StringBuilder onLineIconPath2 = new StringBuilder(this.mOnlineIconPath).append("icons/").append(packageName).append(".png");
            File onLineIconFile2 = new File(onLineIconPath2.toString());
            return getDrawableFromOnlinePath(context, onLineIconPath2.toString(), onLineIconFile2, drawable);
        }
        return drawable;
    }

    private BitmapDrawable createBitmapDrawable(Resources resources, Bitmap bitmap) {
        BitmapDrawable drawable = new BitmapDrawable(resources, bitmap);
        int bitmapDensity = 0;
        if (bitmap != null) {
            bitmapDensity = bitmap.getDensity();
        }
        if (bitmapDensity != 0) {
            drawable.setTargetDensity(bitmapDensity);
        }
        return drawable;
    }

    private void initSimpleStyleIcon(String themePath) {
        if (this.mThemeIconManager != null) {
            this.mMode = this.mThemeIconManager.getIconColorMode();
            this.mBackColor = this.mThemeIconManager.getIconBackColor();
            this.mForeColor = this.mThemeIconManager.getIconForeColor();
            this.mMainColor = this.mThemeIconManager.getIconMainColor();
        }
        int index = updateSimpleApkResources();
        if (DEBUG) {
            VLog.d(TAG, "initSimpleStyleIcon mode = " + this.mMode + ", hBackColor = " + Integer.toHexString(this.mBackColor) + ", backColor = " + this.mBackColor + ", hForeColor = " + Integer.toHexString(this.mForeColor) + ", foreColor = " + this.mForeColor + ", hMainColor = " + Integer.toHexString(this.mMainColor) + ", mainColor = " + this.mMainColor + ", i = " + String.valueOf(index) + ", isUseDownloadApk = " + String.valueOf(this.mIsUseDownloadApk));
        }
    }

    public int updateSimpleApkResources() {
        String str = "/data/bbkcore/download/simpleResApk/SimpleIconThemeRes.apk";
        try {
            File onlinePath = new File("/data/bbkcore/download/simpleResApk/SimpleIconThemeRes.apk");
            boolean isDownloadApkExist = onlinePath.exists();
            int index = -1;
            if (isDownloadApkExist || ((!isDownloadApkExist && this.mIsUseDownloadApk) || this.resTheme == null)) {
                AssetManager am = new AssetManager();
                if (!isDownloadApkExist) {
                    str = "/system/app/SimpleIconThemeRes/SimpleIconThemeRes.apk";
                }
                index = am.addAssetPath(str);
                this.resTheme = new Resources(am, null, null);
            }
            this.mIsUseDownloadApk = isDownloadApkExist;
            return index;
        } catch (Exception e) {
            VLog.e(TAG, "updateSimpleApkResources sourcePackageName = " + this.mSourcePackageName + ", e = " + e);
            return -2;
        }
    }

    private boolean isSimpleIconColorModeOn(int mode) {
        return mode == 1 || mode == 2;
    }

    /* renamed from: com.vivo.content.IconRedrawManger$1 */
    class AnonymousClass1 extends IconColorListener {
        AnonymousClass1() {
        }

        @Override // vivo.app.themeicon.IIconColorChangeCallback
        public void onIconColorChanged(int mode, int backColor, int foreColor, int mainColor, boolean isBackColorBright, boolean isMonoStyle) {
            IconRedrawManger.this.mMode = mode;
            IconRedrawManger.this.mBackColor = backColor;
            IconRedrawManger.this.mForeColor = foreColor;
            IconRedrawManger.this.mMainColor = mainColor;
            int index = IconRedrawManger.this.updateSimpleApkResources();
            if (IconRedrawManger.DEBUG) {
                VLog.d(IconRedrawManger.TAG, "onIconColorChanged mode = " + IconRedrawManger.this.mMode + ", hBackColor = " + Integer.toHexString(IconRedrawManger.this.mBackColor) + ", backColor = " + IconRedrawManger.this.mBackColor + ", hForeColor = " + Integer.toHexString(IconRedrawManger.this.mForeColor) + ", foreColor = " + IconRedrawManger.this.mForeColor + ", hMainColor = " + Integer.toHexString(IconRedrawManger.this.mMainColor) + ", mainColor = " + IconRedrawManger.this.mMainColor + ", i = " + String.valueOf(index) + ", isUseDownloadApk = " + String.valueOf(IconRedrawManger.this.mIsUseDownloadApk));
            }
        }
    }

    private void registerIconColorObserver() {
        try {
            if (this.mThemeIconManager != null) {
                this.mThemeIconManager.registerIconColorChangeListener(new IconColorListener() { // from class: com.vivo.content.IconRedrawManger.1
                    AnonymousClass1() {
                    }

                    @Override // vivo.app.themeicon.IIconColorChangeCallback
                    public void onIconColorChanged(int mode, int backColor, int foreColor, int mainColor, boolean isBackColorBright, boolean isMonoStyle) {
                        IconRedrawManger.this.mMode = mode;
                        IconRedrawManger.this.mBackColor = backColor;
                        IconRedrawManger.this.mForeColor = foreColor;
                        IconRedrawManger.this.mMainColor = mainColor;
                        int index = IconRedrawManger.this.updateSimpleApkResources();
                        if (IconRedrawManger.DEBUG) {
                            VLog.d(IconRedrawManger.TAG, "onIconColorChanged mode = " + IconRedrawManger.this.mMode + ", hBackColor = " + Integer.toHexString(IconRedrawManger.this.mBackColor) + ", backColor = " + IconRedrawManger.this.mBackColor + ", hForeColor = " + Integer.toHexString(IconRedrawManger.this.mForeColor) + ", foreColor = " + IconRedrawManger.this.mForeColor + ", hMainColor = " + Integer.toHexString(IconRedrawManger.this.mMainColor) + ", mainColor = " + IconRedrawManger.this.mMainColor + ", i = " + String.valueOf(index) + ", isUseDownloadApk = " + String.valueOf(IconRedrawManger.this.mIsUseDownloadApk));
                        }
                    }
                });
            }
        } catch (Exception e) {
            VLog.e(TAG, "registerIconColorObserver e = " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d7 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap colorSheme(android.graphics.Bitmap r17, android.graphics.Bitmap r18, int r19, int r20, int r21) {
        /*
            r16 = this;
            r8 = r16
            r9 = r17
            r0 = r18
            java.lang.String r10 = "IconRedrawManger"
            r11 = 0
            if (r9 == 0) goto Ld8
            if (r0 != 0) goto L15
            r1 = r19
            r2 = r20
            r3 = r21
            goto Lde
        L15:
            int r1 = r8.mIconSize
            int r2 = r8.mIconSize
            r12 = 1
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createScaledBitmap(r0, r1, r2, r12)
            if (r13 != 0) goto L21
            return r11
        L21:
            r14 = 0
            int r0 = r13.getWidth()
            int r1 = r13.getHeight()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r15 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            r1 = r16
            r2 = r17
            r3 = r13
            r4 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            long r0 = r1.nativecolorSheme(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lb7
            r2 = 1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L47
            goto L48
        L47:
            r12 = 0
        L48:
            r14 = r12
            boolean r0 = com.vivo.content.IconRedrawManger.DEBUG     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lb0
            boolean r0 = android.widget.IVigourTierConfig.RESOURCES_DEBUG     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lb0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb7
            r0.<init>()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = "colorSheme isSuccess = "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.StringBuilder r0 = r0.append(r14)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = ", needOriImg = "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.StringBuilder r0 = r0.append(r9)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = ", needMaskImg = "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.StringBuilder r0 = r0.append(r13)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = ", setResult = "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.StringBuilder r0 = r0.append(r15)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = ", colorValue1 = "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lb7
            r1 = r19
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Exception -> Lae
            java.lang.String r2 = ", colorValue2 = "
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Exception -> Lae
            r2 = r20
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Exception -> Lac
            java.lang.String r3 = ", colorValue3 = "
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Exception -> Lac
            r3 = r21
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Laa
            com.vivo.common.utils.VLog.d(r10, r0)     // Catch: java.lang.Exception -> Laa
            goto Lb6
        Laa:
            r0 = move-exception
            goto Lbe
        Lac:
            r0 = move-exception
            goto Lbc
        Lae:
            r0 = move-exception
            goto Lba
        Lb0:
            r1 = r19
            r2 = r20
            r3 = r21
        Lb6:
            goto Ld4
        Lb7:
            r0 = move-exception
            r1 = r19
        Lba:
            r2 = r20
        Lbc:
            r3 = r21
        Lbe:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "colorSheme exception = "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.vivo.common.utils.VLog.e(r10, r4)
        Ld4:
            if (r14 == 0) goto Ld7
            return r15
        Ld7:
            return r11
        Ld8:
            r1 = r19
            r2 = r20
            r3 = r21
        Lde:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.IconRedrawManger.colorSheme(android.graphics.Bitmap, android.graphics.Bitmap, int, int, int):android.graphics.Bitmap");
    }

    private Drawable getDrawableFromResApk(String packageName, String activityName, String layerName) throws Resources.NotFoundException {
        String resName;
        int status;
        if (packageName == null || layerName == null) {
            return null;
        }
        Drawable drawable = null;
        String packageNameT = packageName.replace(MediaMetrics.SEPARATOR, Session.SESSION_SEPARATION_CHAR_CHILD).toLowerCase();
        if (!mDynamicIconSet.contains(packageName) || "com.bbk.calendar".equals(packageName) || "com.vivo.weather".equals(packageName) || "com.android.BBKClock".equals(packageName) || "com.android.deskclock".equals(packageName)) {
            resName = packageNameT + "_b_s" + this.mStyleMode + Session.SESSION_SEPARATION_CHAR_CHILD + "1x1" + Session.SESSION_SEPARATION_CHAR_CHILD + layerName;
        } else {
            if (CONTACT_DIALER.getClassName().equals(activityName) || (IS_OS_4_0 && IS_FLIP_DEVICE && FLIP_DIALER_ACTIVITYNAME.equals(activityName))) {
                status = Settings.System.getInt(this.mContext.getContentResolver(), "com.android.dialer.icon.status", 0);
            } else {
                status = Settings.System.getInt(this.mContext.getContentResolver(), packageName + ".icon.status", 0);
            }
            resName = packageNameT + "_b_s" + this.mStyleMode + Session.SESSION_SEPARATION_CHAR_CHILD + "1x1" + Session.SESSION_SEPARATION_CHAR_CHILD + status + Session.SESSION_SEPARATION_CHAR_CHILD + layerName;
        }
        int resId = 0;
        if (this.resTheme != null && (resId = this.resTheme.getIdentifier(resName, "drawable", SimpleApkPackageName)) > 0) {
            try {
                drawable = this.resTheme.getDrawable(resId);
            } catch (Resources.NotFoundException e) {
                VLog.e(TAG, "getDrawableFromResApk e = " + e);
            }
        }
        if (DEBUG && IVigourTierConfig.RESOURCES_DEBUG) {
            VLog.d(TAG, "getDrawableFromResApk resName = " + resName + ", resId = " + resId + ", drawable = " + drawable);
        }
        return drawable;
    }

    private String getLayerName(int index) {
        switch (index) {
            case 0:
                return "sc";
            case 1:
                return "mc";
            case 2:
                return "bg";
            default:
                return null;
        }
    }

    private Bitmap createSimpleIconInTheme(Context context, String packageName, String activityName) throws Resources.NotFoundException {
        DynamicIcon dyIcon;
        Drawable[] drawables;
        Bitmap dynamicIconBitmap = null;
        synchronized (SLOCK) {
            if ("com.bbk.calendar".equals(packageName)) {
                DynamicIcon dyIcon2 = DynamicIcon.createDynamicIcon(DynamicIcon.CALENDAR_COMP, this.mContext, this.mThemePtah, this.mUserId, this.mIconSize);
                if (dyIcon2 != null) {
                    dynamicIconBitmap = dyIcon2.getIcon(this.mContext, true, 1, this.mStyleMode, this.mBackColor, this.mForeColor, this.mMainColor);
                }
            } else if ("com.android.BBKClock".equals(packageName) && (dyIcon = DynamicIcon.createDynamicIcon(DynamicIcon.CLOCK_COMP, this.mContext, this.mThemePtah, this.mUserId, this.mIconSize)) != null) {
                dynamicIconBitmap = dyIcon.getIcon(this.mContext, true, 1, this.mStyleMode, this.mBackColor, this.mForeColor, this.mMainColor);
            }
            if (dynamicIconBitmap != null) {
                return setBitmapP3ColorSpaceOrNot(dynamicIconBitmap);
            }
            String packageNameToResApk = packageName;
            if (mActivityIconSet.contains(activityName)) {
                packageNameToResApk = activityName;
            }
            Drawable drawablesSc = getDrawableFromResApk(packageNameToResApk, activityName, getLayerName(0));
            Drawable drawablesMc = getDrawableFromResApk(packageNameToResApk, activityName, getLayerName(1));
            Drawable drawablesBg = getDrawableFromResApk(packageNameToResApk, activityName, getLayerName(2));
            if (this.mStyleMode == 5) {
                if ((drawablesMc == null && drawablesSc == null) || drawablesBg == null) {
                    return null;
                }
                if (drawablesSc == null) {
                    this.mLayer = 2;
                    drawables = new Drawable[this.mLayer];
                    drawables[1] = drawablesMc;
                    drawables[1].setTint(this.mForeColor);
                } else if (drawablesMc == null) {
                    this.mLayer = 2;
                    drawables = new Drawable[this.mLayer];
                    drawables[1] = drawablesSc;
                    drawables[1].setTint(this.mMainColor);
                } else {
                    this.mLayer = 3;
                    Drawable[] drawables2 = new Drawable[this.mLayer];
                    drawables2[1] = drawablesMc;
                    drawables2[2] = drawablesSc;
                    drawables2[1].setTint(this.mForeColor);
                    drawables2[2].setTint(this.mMainColor);
                    drawables = drawables2;
                }
                drawables[0] = drawablesBg;
                drawables[0].setTint(this.mBackColor);
            } else {
                if (this.mStyleMode != 6) {
                    return null;
                }
                if (drawablesBg != null) {
                    if (drawablesMc != null) {
                        if (drawablesSc != null) {
                            this.mLayer = 3;
                            Drawable[] drawables3 = new Drawable[this.mLayer];
                            drawables3[0] = drawablesBg;
                            drawables3[1] = drawablesMc;
                            drawables3[2] = drawablesSc;
                            drawables3[0].setTint(this.mBackColor);
                            drawables3[1].setTint(this.mForeColor);
                            drawables3[2].setTint(this.mMainColor);
                            drawables = drawables3;
                        } else {
                            this.mLayer = 2;
                            drawables = new Drawable[this.mLayer];
                            drawables[0] = drawablesBg;
                            drawables[1] = drawablesMc;
                            drawables[0].setTint(this.mBackColor);
                            drawables[1].setTint(this.mForeColor);
                        }
                    } else if (drawablesSc != null) {
                        this.mLayer = 2;
                        drawables = new Drawable[this.mLayer];
                        drawables[0] = drawablesBg;
                        drawables[1] = drawablesSc;
                        drawables[0].setTint(this.mBackColor);
                        drawables[1].setTint(this.mMainColor);
                    } else {
                        this.mLayer = 1;
                        drawables = new Drawable[this.mLayer];
                        drawables[0] = drawablesBg;
                        drawables[0].setTint(this.mBackColor);
                    }
                } else if (drawablesMc != null) {
                    if (drawablesSc != null) {
                        this.mLayer = 2;
                        drawables = new Drawable[this.mLayer];
                        drawables[0] = drawablesMc;
                        drawables[1] = drawablesSc;
                        drawables[0].setTint(this.mForeColor);
                        drawables[1].setTint(this.mMainColor);
                    } else {
                        this.mLayer = 1;
                        drawables = new Drawable[this.mLayer];
                        drawables[0] = drawablesMc;
                        drawables[0].setTint(this.mForeColor);
                    }
                } else {
                    if (drawablesSc == null) {
                        return null;
                    }
                    this.mLayer = 1;
                    drawables = new Drawable[this.mLayer];
                    drawables[0] = drawablesSc;
                    drawables[0].setTint(this.mMainColor);
                }
            }
            LayerDrawable result = new LayerDrawable(drawables);
            Bitmap bitmap = drawableToBitmap(result, true);
            if (DEBUG && IVigourTierConfig.RESOURCES_DEBUG) {
                VLog.d(TAG, "createSimpleIconInTheme mode = " + this.mMode + ", backColor = " + Integer.toHexString(this.mBackColor) + ", foreColor = " + Integer.toHexString(this.mForeColor) + ", mainColor = " + Integer.toHexString(this.mMainColor) + ", bitmap = " + bitmap + ", result = " + result + ", mLayer = " + this.mLayer);
            }
            return bitmap;
        }
    }

    private boolean isSupportSimpleIcon() {
        return this.mIsOriginOsTheme && this.mStandardShape;
    }

    private boolean isSimpleIconStyleMode(int styleMode) {
        return styleMode == 5 || styleMode == 6;
    }

    private boolean isIconColorModeEnable(int mode) {
        return mode > 0;
    }

    public Drawable getSimpleResFromName(String resName, int color) {
        return getSimpleResFromName(resName, color, SimpleApkPackageName);
    }

    private Drawable getSimpleResFromName(String resName, int color, String defPackage) throws Resources.NotFoundException {
        int resId;
        if (resName == null || resName.isEmpty()) {
            return null;
        }
        Drawable drawable = null;
        if (this.resTheme != null && (resId = this.resTheme.getIdentifier(resName, "drawable", defPackage)) > 0) {
            try {
                drawable = this.resTheme.getDrawable(resId);
            } catch (Resources.NotFoundException e) {
                VLog.e(TAG, "getSimpleResFromName e = " + e);
            }
        }
        if (drawable == null) {
            return null;
        }
        drawable.setTint(color);
        return drawable;
    }

    public Drawable getSimpleResFromNameList(String[] resNames, int[] colors) {
        int resId;
        if (resNames == null || resNames.length <= 0 || colors == null || colors.length <= 0 || resNames.length != colors.length) {
            return null;
        }
        Drawable[] drawables = new Drawable[resNames.length];
        boolean isAllNull = true;
        for (int i = 0; i < resNames.length; i++) {
            drawables[i] = null;
            if (resNames[i] != null && !resNames[i].isEmpty()) {
                if (this.resTheme != null && (resId = this.resTheme.getIdentifier(resNames[i], "drawable", SimpleApkPackageName)) > 0) {
                    try {
                        drawables[i] = this.resTheme.getDrawable(resId);
                    } catch (Resources.NotFoundException e) {
                        VLog.e(TAG, "getSimpleResFromNameList e = " + e);
                    }
                }
                if (drawables[i] != null) {
                    drawables[i].setTint(colors[i]);
                    if (isAllNull) {
                        isAllNull = false;
                    }
                }
            }
        }
        if (isAllNull) {
            return null;
        }
        return new LayerDrawable(drawables);
    }

    private void initMonochromePreName() {
        String firstOsVersionStr = FtBuild.getFirstOsVersion();
        float firstOsVersion = 3.0f;
        if (!TextUtils.isEmpty(firstOsVersionStr) && !"null".equalsIgnoreCase(firstOsVersionStr) && !"unknown".equalsIgnoreCase(firstOsVersionStr)) {
            try {
                firstOsVersion = Float.valueOf(firstOsVersionStr).floatValue();
            } catch (NumberFormatException e) {
                VLog.e(TAG, "initMonochromePreName e = " + e.toString());
            }
        }
        if (firstOsVersion < 3.0f) {
            this.monochromePreName = FtBuild.getTierLevel() == 1 ? "vos2_0_t1_" : "vos2_0_t2_";
        }
    }

    private void registerMonochromeStateChanged() {
        if (this.mContext != null && this.mContext.getContentResolver() != null && this.mHandlerThread != null) {
            try {
                this.mHandlerThread.start();
                this.mHandler = new IconRedrawHandler(this.mHandlerThread.getLooper());
                this.mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor(DB_MONOCHROME_MODE), false, new ContentObserver(this.mHandler) { // from class: com.vivo.content.IconRedrawManger.2
                    AnonymousClass2(Handler handler) {
                        super(handler);
                    }

                    @Override // android.database.ContentObserver
                    public void onChange(boolean selfChange, Uri uri) {
                        boolean isMonochrome = IconRedrawManger.this.isMonochromeIconState();
                        if (IconRedrawManger.this.mIsMonochromeIcon != isMonochrome) {
                            IconRedrawManger.this.mIsMonochromeIcon = isMonochrome;
                        }
                    }
                });
            } catch (Exception e) {
                VLog.e(TAG, "registerMonochromeStateChanged e = " + e.toString());
            }
        }
    }

    /* renamed from: com.vivo.content.IconRedrawManger$2 */
    class AnonymousClass2 extends ContentObserver {
        AnonymousClass2(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            boolean isMonochrome = IconRedrawManger.this.isMonochromeIconState();
            if (IconRedrawManger.this.mIsMonochromeIcon != isMonochrome) {
                IconRedrawManger.this.mIsMonochromeIcon = isMonochrome;
            }
        }
    }

    private final class IconRedrawHandler extends Handler {
        public IconRedrawHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    }

    private void initMonochromeIcon() {
        try {
            this.mIsMonochromeIcon = isMonochromeIconState();
            AssetManager am = new AssetManager();
            int i = am.addAssetPath(MonoApkPath + MonoApkName);
            this.resTheme = new Resources(am, null, null);
            VLog.d(TAG, "initMonochromeIcon mIsMonochromeIcon = " + this.mIsMonochromeIcon + ", i = " + i + ", resTheme = " + this.resTheme);
        } catch (Exception e) {
            VLog.e(TAG, "initMonochromeIcon e = " + e.toString());
        }
    }

    public boolean isMonochromeIconState() {
        int monochromeState = -1;
        if (this.mContext != null && this.mContext.getContentResolver() != null) {
            try {
                monochromeState = Settings.System.getIntForUser(this.mContext.getContentResolver(), DB_MONOCHROME_MODE, -1, this.mUserId);
            } catch (Exception e) {
                VLog.e(TAG, "isMonochromeIconState e = " + e.toString());
            }
        }
        VLog.d(TAG, "isMonochromeIconState monochromeState = " + String.valueOf(monochromeState));
        return monochromeState == 1;
    }

    private boolean isZeissCamera(String packageName) {
        return mIsZeissProject && "com.android.camera".equals(packageName);
    }

    private String getZeissCameraPackageName(String packageName) {
        return packageName + ".zeiss";
    }

    private Drawable getMonochromeLayer(Context context, Drawable srcIconDrawable, String packageName, String activityName) throws Resources.NotFoundException {
        AdaptiveIconDrawable aid;
        String packageNameT = null;
        if (!TextUtils.isEmpty(activityName) && !"null".equalsIgnoreCase(activityName) && mActivityIconSet.contains(activityName)) {
            packageNameT = activityName.replace(MediaMetrics.SEPARATOR, Session.SESSION_SEPARATION_CHAR_CHILD).toLowerCase();
        } else if (!TextUtils.isEmpty(packageName) && !"null".equalsIgnoreCase(packageName)) {
            if (isZeissCamera(packageName)) {
                packageNameT = getZeissCameraPackageName(packageName).replace(MediaMetrics.SEPARATOR, Session.SESSION_SEPARATION_CHAR_CHILD).toLowerCase();
            } else {
                packageNameT = packageName.replace(MediaMetrics.SEPARATOR, Session.SESSION_SEPARATION_CHAR_CHILD).toLowerCase();
                if (this.mIsOriginOsTheme && mDynamicIconSet.contains(packageName) && context.getContentResolver() != null) {
                    int status = -1;
                    try {
                        status = Settings.System.getIntForUser(context.getContentResolver(), packageName + ".icon.status", -1, this.mUserId);
                    } catch (Exception e) {
                        VLog.e(TAG, "getMonochromeLayer get dynamic icon state " + packageName + ".icon.status error = " + e.toString());
                    }
                    if (status != -1) {
                        packageNameT = packageNameT + Session.SESSION_SEPARATION_CHAR_CHILD + String.valueOf(status);
                    }
                }
            }
        }
        Drawable monochrome = null;
        int colorMonoFore = context.getResources().getColor(17170483);
        if (!TextUtils.isEmpty(packageNameT) && !"null".equalsIgnoreCase(packageNameT)) {
            monochrome = getSimpleResFromName(this.monochromePreName + packageNameT, colorMonoFore, MonoApkPackageName);
        }
        if (monochrome == null && (srcIconDrawable instanceof AdaptiveIconDrawable) && (aid = (AdaptiveIconDrawable) srcIconDrawable) != null && aid.getMonochrome() != null && (monochrome = aid.getMonochrome()) != null) {
            monochrome.setTint(colorMonoFore);
        }
        if (monochrome != null) {
            VLog.d(TAG, "getMonochromeLayer monochrome not null, packageNameT = " + packageNameT);
        }
        return monochrome;
    }

    private Bitmap getMonochromeBitmap(Context context, Drawable monochrome) {
        Bitmap bitmap = createBitmap(this.mIconSize, this.mIconSize, Bitmap.Config.ARGB_8888, ColorSpace.get(ColorSpace.Named.SRGB));
        Canvas canvas = new Canvas(bitmap);
        canvas.setNightMode(0);
        canvas.drawColor(context.getResources().getColor(17170490));
        monochrome.setBounds(0, 0, this.mIconSize, this.mIconSize);
        float scale = OVERSEA ? 0.7424893f : 1.0f;
        if (scale != 1.0f) {
            canvas.scale(1.0f / scale, 1.0f / scale, this.mIconSize / 2, this.mIconSize / 2);
        }
        monochrome.draw(canvas);
        if (scale != 1.0f) {
            canvas.scale(scale, scale, this.mIconSize / 2, this.mIconSize / 2);
        }
        Paint mPaint = new Paint(1);
        mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(this.mIconTemplates[0].mMaskBitmap, 0.0f, 0.0f, mPaint);
        return setBitmapP3ColorSpaceOrNot(bitmap);
    }

    public void setSupportMonochrome(boolean isSupport) {
        VLog.d(TAG, "setSupportMonochrome isSupport = " + String.valueOf(isSupport));
        this.mIsSupportMonoByEx = isSupport;
    }

    public boolean getSupportMonochrome() {
        return this.mIsSupportMonoByEx;
    }

    private void setBitmapDensity(Bitmap bitmap, int density) {
        if (bitmap != null && bitmap.getDensity() != density) {
            VLog.d(TAG, "setBitmapDensity bitmapDensity = " + String.valueOf(bitmap.getDensity()) + ", density = " + String.valueOf(density));
            bitmap.setDensity(density);
        }
    }

    private boolean isFlipExternalScreen(Context context) {
        float density = 3.0f;
        if (context != null && context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
            density = context.getResources().getDisplayMetrics().density;
        }
        return IS_FLIP_DEVICE && density < 2.0f;
    }

    private float getIconInfoDensityScale(Context context, float scale) {
        if (context != null && scale > 0.0f) {
            try {
                Resources res = context.getResources();
                if (res != null && res.getDisplayMetrics() != null) {
                    int widthPixels = res.getDisplayMetrics().widthPixels;
                    int heightPixels = res.getDisplayMetrics().heightPixels;
                    int displayPixels = widthPixels < heightPixels ? widthPixels : heightPixels;
                    if (displayPixels >= 1200 && displayPixels <= 1300) {
                        return (4.0f * scale) / 3.5f;
                    }
                }
            } catch (Exception e) {
                VLog.e(TAG, "getIconInfoDensityScale e = " + e);
            }
        }
        return scale;
    }

    /* renamed from: com.vivo.content.IconRedrawManger$3 */
    class AnonymousClass3 extends BroadcastReceiver {
        AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                int newUserId = intent.getIntExtra(Intent.EXTRA_USER_HANDLE, 0);
                VLog.i(IconRedrawManger.TAG, "user changed userId = " + String.valueOf(IconRedrawManger.this.mUserId) + ", newUserId = " + String.valueOf(newUserId));
                if (IconRedrawManger.this.mUserId != newUserId) {
                    synchronized (IconRedrawManger.SLOCK) {
                        IconRedrawManger.this.clearInit();
                        IconRedrawManger.this.init();
                    }
                }
            }
        }
    }

    private void registerUserSwitched(Context context) {
        if (context != null) {
            context.registerReceiver(new BroadcastReceiver() { // from class: com.vivo.content.IconRedrawManger.3
                AnonymousClass3() {
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (intent != null) {
                        int newUserId = intent.getIntExtra(Intent.EXTRA_USER_HANDLE, 0);
                        VLog.i(IconRedrawManger.TAG, "user changed userId = " + String.valueOf(IconRedrawManger.this.mUserId) + ", newUserId = " + String.valueOf(newUserId));
                        if (IconRedrawManger.this.mUserId != newUserId) {
                            synchronized (IconRedrawManger.SLOCK) {
                                IconRedrawManger.this.clearInit();
                                IconRedrawManger.this.init();
                            }
                        }
                    }
                }
            }, new IntentFilter(Intent.ACTION_USER_SWITCHED));
        }
    }

    private Bitmap getBackgroundBitmap(Bitmap bgBitmap, Bitmap maskBitmap) {
        if (OVERSEA && this.mStandardShape && this.mIsOriginOsTheme && bgBitmap != null && maskBitmap != null) {
            try {
                Bitmap bitmap = Bitmap.createBitmap(this.mIconSize, this.mIconSize, bgBitmap.getConfig());
                Canvas canvas = new Canvas(bitmap);
                Paint paint = new Paint(1);
                canvas.drawBitmap(Bitmap.createScaledBitmap(bgBitmap, this.mIconSize, this.mIconSize, true), 0.0f, 0.0f, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                canvas.drawBitmap(maskBitmap, 0.0f, 0.0f, paint);
                return bitmap;
            } catch (Exception e) {
                VLog.e(TAG, "getBackgroundBitmap sourcePackageName = " + this.mSourcePackageName + ", e = " + e);
            }
        }
        return Bitmap.createScaledBitmap(bgBitmap, this.mIconSize, this.mIconSize, true);
    }

    private boolean getP3ColorSupport(Context context) {
        if (context != null) {
            try {
                return AbsVivoColorManager.getInstance(context).isWideColorGamutSupport();
            } catch (Exception e) {
                VLog.e(TAG, "getP3ColorSupport sourcePackageName = " + this.mSourcePackageName + ", e = " + e);
                return false;
            }
        }
        return false;
    }

    private Bitmap createBitmap(int width, int height, Bitmap.Config config, ColorSpace colorSpace) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        try {
            if (this.mIsP3ColorSupport && colorSpace != null) {
                return Bitmap.createBitmap(width, height, config, true, colorSpace);
            }
            return Bitmap.createBitmap(width, height, config);
        } catch (Exception e) {
            return Bitmap.createBitmap(this.mIconSize, this.mIconSize, config);
        }
    }

    private Bitmap getP3BitmapFromDrawableOrNot(Drawable drawable) {
        try {
            if (this.mIsP3ColorSupport && drawable != null && (drawable instanceof BitmapDrawable)) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private Bitmap setBitmapP3ColorSpaceOrNot(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                bitmap.setColorSpace(this.mIsP3ColorSupport ? ColorSpace.get(ColorSpace.Named.DISPLAY_P3) : ColorSpace.get(ColorSpace.Named.SRGB));
            } catch (IllegalArgumentException e) {
                VLog.d(TAG, "setColorSpace error, use bitmap's original colorSpace. because:" + e.getMessage());
            }
        }
        return bitmap;
    }

    private Bitmap createChromeBitmap(Bitmap iconBitmap, Drawable srcIconDrawable) {
        if (iconBitmap == null) {
            return iconBitmap;
        }
        Canvas chromeCanvas = new Canvas();
        chromeCanvas.setNightMode(0);
        Paint chromePaint = new Paint(1);
        int canvasStatus = chromeCanvas.save();
        Bitmap bitmap = setBitmapP3ColorSpaceOrNot(Bitmap.createBitmap(iconBitmap.getWidth(), iconBitmap.getHeight(), Bitmap.Config.ARGB_8888));
        chromeCanvas.setBitmap(bitmap);
        int left = (iconBitmap.getWidth() - ((int) (iconBitmap.getWidth() * 0.75f))) / 2;
        int top = (iconBitmap.getHeight() - ((int) (iconBitmap.getHeight() * 0.75f))) / 2;
        int right = ((int) (iconBitmap.getWidth() * 0.75f)) + left;
        int bottom = ((int) (iconBitmap.getHeight() * 0.75f)) + top;
        srcIconDrawable.setBounds(left, top, right, bottom);
        srcIconDrawable.draw(chromeCanvas);
        Bitmap vivoResMask = drawableToBitmap(this.mContext.getResources().getDrawable(50465902), false);
        int w = (int) (vivoResMask.getWidth() * 0.75f);
        int h = (int) (vivoResMask.getHeight() * 0.75f);
        Bitmap vivoResMask_0_8 = Bitmap.createScaledBitmap(vivoResMask, w, h, true);
        chromePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        chromeCanvas.drawBitmap(vivoResMask_0_8, (iconBitmap.getWidth() - w) / 2, (iconBitmap.getHeight() - h) / 2, chromePaint);
        chromeCanvas.restoreToCount(canvasStatus);
        Bitmap bitmap_chrome = setBitmapP3ColorSpaceOrNot(Bitmap.createBitmap(iconBitmap.getWidth(), iconBitmap.getHeight(), Bitmap.Config.ARGB_8888));
        chromeCanvas.setBitmap(bitmap_chrome);
        chromeCanvas.drawColor(-1);
        chromePaint.setXfermode(null);
        chromeCanvas.drawBitmap(bitmap, 0.0f, 0.0f, chromePaint);
        bitmap.recycle();
        vivoResMask.recycle();
        return bitmap_chrome;
    }
}
