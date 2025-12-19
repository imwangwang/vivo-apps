package android.content.res;

import android.animation.Animator;
import android.animation.StateListAnimator;
import android.app.ActivityThread;
import android.app.LocaleConfig;
import android.app.ResourcesManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.AssetManager;
import android.content.res.FontResourcesParser;
import android.content.res.Resources;
import android.content.res.XmlBlock;
import android.graphics.ImageDecoder;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.icu.text.PluralRules;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.os.ParcelFileDescriptor;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.CallLog;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.FtDeviceInfo;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Slog;
import android.util.TypedValue;
import android.util.Xml;
import android.view.DisplayAdjustments;
import com.android.internal.util.GrowingArrayUtils;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import com.vivo.content.VivoTheme;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.function.Supplier;
import libcore.util.NativeAllocationRegistry;
import org.xmlpull.v1.XmlPullParserException;
import vivo.app.VivoFrameworkFactory;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.gfxdisp.AbsVivoGfxDisplayManager;
import vivo.app.nightmode.NightModeUtils;
import vivo.app.vivocast.VivoCastUtils;

/* loaded from: classes.dex */
public class ResourcesImpl {
    private static final boolean DEBUG_CONFIG = false;
    private static final boolean DEBUG_LOAD = false;
    private static final int ID_OTHER = 16777220;
    static final String TAG = "Resources";
    private static final boolean TRACE_FOR_MISS_PRELOAD = false;
    private static final boolean TRACE_FOR_PRELOAD = false;
    private static final int VIRTUAL_DPI_VALUE_DEFAULT = 280;
    private static final HashSet<String> XHDPI_DENSITY_ADAPT_APP_SET;
    private static final int XML_BLOCK_CACHE_SIZE = 4;
    private static final HashSet<String> XXHDPI_DENSITY_ADAPT_APP_SET;
    private static final HashSet<String> XXXHDPI_DENSITY_ADAPT_APP_SET;
    private static boolean sPreloaded;
    private static final NativeAllocationRegistry sThemeRegistry;
    protected static final LongSparseArray<Drawable.ConstantState> sUniPreloadedDrawables;
    final AssetManager mAssets;
    private int mDensityDpi;
    private final DisplayAdjustments mDisplayAdjustments;
    private PluralRules mPluralRule;
    protected boolean mPreloading;
    private String mProcessName;
    private AbsVivoGfxDisplayManager mVivoGfxDisplayManager;
    private IVivoResourcesImpl mVivoResourcesImpl;
    private float physicalXDpi;
    private float physicalYDpi;
    private static final Object sSync = new Object();
    public static boolean sAppInColdStarting = false;
    private static final LongSparseArray<Drawable.ConstantState> sPreloadedColorDrawables = new LongSparseArray<>();
    private static final LongSparseArray<ConstantState<ComplexColor>> sPreloadedComplexColors = new LongSparseArray<>();
    public static final LongSparseArray<Drawable.ConstantState>[] sPreloadedDrawables = new LongSparseArray[2];
    private final Object mAccessLock = new Object();
    private final Configuration mTmpConfig = new Configuration();
    private final DrawableCache mDrawableCache = new DrawableCache();
    private final DrawableCache mColorDrawableCache = new DrawableCache();
    private final ConfigurationBoundResourceCache<ComplexColor> mComplexColorCache = new ConfigurationBoundResourceCache<>();
    private final ConfigurationBoundResourceCache<Animator> mAnimatorCache = new ConfigurationBoundResourceCache<>();
    private final ConfigurationBoundResourceCache<StateListAnimator> mStateListAnimatorCache = new ConfigurationBoundResourceCache<>();
    private final ThreadLocal<LookupStack> mLookupStack = ThreadLocal.withInitial(new Supplier() { // from class: android.content.res.ResourcesImpl$$ExternalSyntheticLambda2
        @Override // java.util.function.Supplier
        public final Object get() {
            return ResourcesImpl.lambda$new$0();
        }
    });
    private int mLastCachedXmlBlockIndex = -1;
    private final int[] mCachedXmlBlockCookies = new int[4];
    private final String[] mCachedXmlBlockFiles = new String[4];
    private final XmlBlock[] mCachedXmlBlocks = new XmlBlock[4];
    private final DisplayMetrics mMetrics = new DisplayMetrics();
    private final Configuration mConfiguration = new Configuration();
    public Configuration mConfigurationForFreeform = new Configuration();
    private final float WIDTH = 360.0f;
    private int mGlobalThemeMode = -1;
    private ArrayList<String> scaledLimitationWhiteListForTablet = new ArrayList<String>() { // from class: android.content.res.ResourcesImpl.1
        AnonymousClass1() {
            add("com.youqi.miaomiao");
            add("com.qq.reader");
            add("pg.meicao.yd");
            add("com.sinovatech.unicom.ui");
            add("com.qingqi.dianbo");
            add("com.safe.peoplesafety");
            add("com.navinfo.gwead");
            add("com.wordscon.axe");
            add("com.geely.consumer");
            add("com.cloudy.component");
            add("com.ttule.picture");
            add("com.navinfo.gw");
        }
    };
    private ArrayList<String> scaledLimitationWhiteListForFoldable = new ArrayList<String>() { // from class: android.content.res.ResourcesImpl.2
        AnonymousClass2() {
            add("com.kongming.android.h.parent");
            add("com.cloudy.component");
            add("com.wordscon.axe");
            add("com.geely.consumer");
            add("com.ttule.picture");
            add("com.navinfo.gw");
        }
    };
    private final int mAppliedSharedLibsHash = ResourcesManager.getInstance().updateResourceImplWithRegisteredLibs(this);

    static {
        sPreloadedDrawables[0] = new LongSparseArray<>();
        sPreloadedDrawables[1] = new LongSparseArray<>();
        sUniPreloadedDrawables = new LongSparseArray<>();
        XHDPI_DENSITY_ADAPT_APP_SET = new HashSet<>();
        XHDPI_DENSITY_ADAPT_APP_SET.add("com.phonepe.app");
        XHDPI_DENSITY_ADAPT_APP_SET.add("net.one97.paytm");
        XHDPI_DENSITY_ADAPT_APP_SET.add("com.google.android.apps.nbu.paisa.user");
        XHDPI_DENSITY_ADAPT_APP_SET.add("com.myntra.android");
        XHDPI_DENSITY_ADAPT_APP_SET.add("com.funcamerastudio.videomaker");
        XHDPI_DENSITY_ADAPT_APP_SET.add("in.org.npci.upiapp");
        XXHDPI_DENSITY_ADAPT_APP_SET = new HashSet<>();
        XXHDPI_DENSITY_ADAPT_APP_SET.add("com.phonepe.app");
        XXXHDPI_DENSITY_ADAPT_APP_SET = new HashSet<>();
        sThemeRegistry = NativeAllocationRegistry.createMalloced(ResourcesImpl.class.getClassLoader(), AssetManager.getThemeFreeFunction());
    }

    static /* synthetic */ LookupStack lambda$new$0() {
        return new LookupStack();
    }

    static void resetDrawableStateCache() {
        synchronized (sSync) {
            sPreloadedDrawables[0].clear();
            sPreloadedDrawables[1].clear();
            sPreloadedColorDrawables.clear();
            sPreloadedComplexColors.clear();
            sPreloaded = false;
        }
    }

    public ResourcesImpl(AssetManager assets, DisplayMetrics metrics, Configuration config, DisplayAdjustments displayAdjustments) throws Throwable {
        this.mDensityDpi = -1;
        this.mProcessName = null;
        this.physicalXDpi = 0.0f;
        this.physicalYDpi = 0.0f;
        this.mAssets = assets;
        this.mMetrics.setToDefaults();
        this.mDisplayAdjustments = displayAdjustments;
        this.mConfiguration.setToDefaults();
        this.mProcessName = ActivityThread.currentPackageName();
        if (this.mProcessName != null && this.mProcessName.equals("com.android.systemui")) {
            VLog.d(TAG, "ResourcesImpl: <init>,rmpl:" + toString(), new Throwable());
        }
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoResourcesImpl = vivoSystemFrameworkFactory.createVivoResourcesImpl(this);
        }
        ActivityThread thread = ActivityThread.currentActivityThread();
        Configuration overrideConfig = thread != null ? thread.getOverrideConfig() : null;
        if (thread != null && ActivityThread.isMwVirtualDisplayEnabled() && overrideConfig != null && overrideConfig.windowConfiguration.inVivoMagicWindowingMode()) {
            String dpiDebug = SystemProperties.get("sys.vivo.virtual_dpi_debug", "0");
            if (!TextUtils.isEmpty(dpiDebug) && !"0".equals(dpiDebug) && ActivityThread.isMWCarVirtualDisplaySpecialDpiApp(this.mProcessName)) {
                this.mDensityDpi = Integer.parseInt(dpiDebug);
            }
            Slog.d(TAG, "ResourcesImpl mProcessName: " + this.mProcessName + " mDensityDpi:" + this.mDensityDpi);
        }
        VivoFrameworkFactory vivoFrameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
        if (vivoFrameworkFactory != null) {
            this.mVivoGfxDisplayManager = vivoFrameworkFactory.getVivoGfxDisplayManager();
        }
        updateConfigurationImpl(config, metrics, displayAdjustments.getCompatibilityInfo(), true);
        if (metrics != null) {
            this.physicalXDpi = metrics.xdpi;
            this.physicalYDpi = metrics.ydpi;
        }
    }

    public DisplayAdjustments getDisplayAdjustments() {
        return this.mDisplayAdjustments;
    }

    public AssetManager getAssets() {
        return this.mAssets;
    }

    public DisplayMetrics getMetrics() {
        return this.mMetrics;
    }

    DisplayMetrics getDisplayMetrics() {
        ActivityThread thread = ActivityThread.currentActivityThread();
        if (ActivityThread.isAdjustConfigForMw(this.mConfiguration)) {
            DisplayMetrics metrics = new DisplayMetrics();
            metrics.setTo(this.mMetrics);
            int iWidth = this.mConfiguration.windowConfiguration.getAppBounds().width();
            metrics.noncompatWidthPixels = iWidth;
            metrics.widthPixels = iWidth;
            int iHeight = this.mConfiguration.windowConfiguration.getAppBounds().height();
            metrics.noncompatHeightPixels = iHeight;
            metrics.heightPixels = iHeight;
            return metrics;
        }
        if (thread != null && thread.isEnableMagic) {
            Configuration overrideConfig = thread.getOverrideConfig();
            boolean foldableDeviceFolded = "foldable".equals(FtDeviceInfo.getDeviceType()) && (this.mConfiguration.screenLayout & 48) == 32 && !ActivityThread.isMwVirtualDisplayEnabled();
            if (!foldableDeviceFolded && overrideConfig != null && overrideConfig.windowConfiguration.inVivoMagicWindowingMode()) {
                float density = overrideConfig.densityDpi / 160.0f;
                this.mMetrics.widthPixels = (int) ((overrideConfig.screenWidthDp * density) + 0.5f);
                this.mMetrics.heightPixels = (int) ((overrideConfig.screenHeightDp * density) + 0.5f);
            }
        }
        if (AdaptiveUiManager.getInstance().isAppAdaptiveEnabled()) {
            return AdaptiveUiManager.getInstance().adjustDisplayMetrics(this.mMetrics);
        }
        updateMetricsIfNeeded(this.mMetrics);
        return this.mMetrics;
    }

    public Configuration getConfiguration() {
        ActivityThread thread = ActivityThread.currentActivityThread();
        boolean isVirtualDevice = thread != null && ActivityThread.isMwVirtualDisplayEnabled();
        if (this.mProcessName != null && isVirtualDevice && this.mDensityDpi != -1) {
            this.mConfiguration.densityDpi = this.mDensityDpi;
            this.mConfiguration.smallestScreenWidthDp = Math.round(this.mMetrics.widthPixels / ((this.mDensityDpi * 1.0f) / 160.0f));
            this.mConfiguration.screenWidthDp = Math.round(this.mMetrics.widthPixels / ((this.mDensityDpi * 1.0f) / 160.0f));
            this.mConfiguration.screenHeightDp = Math.round(this.mMetrics.heightPixels / ((this.mDensityDpi * 1.0f) / 160.0f));
        }
        return this.mConfiguration;
    }

    Configuration[] getSizeConfigurations() {
        return this.mAssets.getSizeConfigurations();
    }

    Configuration[] getSizeAndUiModeConfigurations() {
        return this.mAssets.getSizeAndUiModeConfigurations();
    }

    CompatibilityInfo getCompatibilityInfo() {
        return this.mDisplayAdjustments.getCompatibilityInfo();
    }

    private PluralRules getPluralRule() {
        PluralRules pluralRules;
        synchronized (sSync) {
            if (this.mPluralRule == null) {
                this.mPluralRule = PluralRules.forLocale(isVLanguage() ? Locale.US : this.mConfiguration.getLocales().get(0));
            }
            pluralRules = this.mPluralRule;
        }
        return pluralRules;
    }

    private boolean isVLanguage() {
        try {
            if (this.mConfiguration != null && this.mConfiguration.getLocales() != null && this.mConfiguration.getLocales().get(0) != null && "vv".equalsIgnoreCase(this.mConfiguration.getLocales().get(0).getLanguage())) {
                if ("LG".equalsIgnoreCase(this.mConfiguration.getLocales().get(0).getCountry())) {
                    return true;
                }
            }
        } catch (Exception e) {
            VLog.e(TAG, "isVLanguage e = " + e);
        }
        return false;
    }

    void getValue(int id, TypedValue outValue, boolean resolveRefs) throws Resources.NotFoundException {
        boolean found = this.mAssets.getResourceValue(id, 0, outValue, resolveRefs);
        if (found) {
            if (isSupportGlobalTheme()) {
                this.mVivoResourcesImpl.getValue(id, outValue);
            }
            if (this.mVivoResourcesImpl != null) {
                this.mVivoResourcesImpl.adjustValue(id, 0, outValue);
                return;
            }
            return;
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(id));
    }

    void getValueForDensity(int id, int density, TypedValue outValue, boolean resolveRefs) throws Resources.NotFoundException {
        boolean found = this.mAssets.getResourceValue(id, density, outValue, resolveRefs);
        if (found) {
            if (this.mVivoResourcesImpl != null) {
                this.mVivoResourcesImpl.adjustValue(id, density, outValue);
                return;
            }
            return;
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(id));
    }

    void getValue(String name, TypedValue outValue, boolean resolveRefs) throws Resources.NotFoundException {
        int id = getIdentifier(name, "string", null);
        if (id != 0) {
            getValue(id, outValue, resolveRefs);
            return;
        }
        throw new Resources.NotFoundException("String resource name " + name);
    }

    private static boolean isIntLike(String s) {
        if (s.isEmpty() || s.length() > 10) {
            return false;
        }
        int size = s.length();
        for (int i = 0; i < size; i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    int getIdentifier(String name, String defType, String defPackage) {
        if (name == null) {
            throw new NullPointerException("name is null");
        }
        if (isIntLike(name)) {
            try {
                return Integer.parseInt(name);
            } catch (Exception e) {
            }
        }
        int result = VivoCastUtils.getCarIdentifier(name, defType, defPackage);
        if (result > 0) {
            return result;
        }
        return this.mAssets.getResourceIdentifier(name, defType, defPackage);
    }

    String getResourceName(int resid) throws Resources.NotFoundException {
        String str = this.mAssets.getResourceName(resid);
        if (str != null) {
            return str;
        }
        throw new Resources.NotFoundException("Unable to find resource ID #0x" + Integer.toHexString(resid));
    }

    String getResourcePackageName(int resid) throws Resources.NotFoundException {
        String str = this.mAssets.getResourcePackageName(resid);
        if (str != null) {
            return str;
        }
        throw new Resources.NotFoundException("Unable to find resource ID #0x" + Integer.toHexString(resid));
    }

    String getResourceTypeName(int resid) throws Resources.NotFoundException {
        String str = this.mAssets.getResourceTypeName(resid);
        if (str != null) {
            return str;
        }
        throw new Resources.NotFoundException("Unable to find resource ID #0x" + Integer.toHexString(resid));
    }

    String getResourceEntryName(int resid) throws Resources.NotFoundException {
        String str = this.mAssets.getResourceEntryName(resid);
        if (str != null) {
            return str;
        }
        throw new Resources.NotFoundException("Unable to find resource ID #0x" + Integer.toHexString(resid));
    }

    String getLastResourceResolution() throws Resources.NotFoundException {
        String str = this.mAssets.getLastResourceResolution();
        if (str != null) {
            return str;
        }
        throw new Resources.NotFoundException("Associated AssetManager hasn't resolved a resource");
    }

    CharSequence getQuantityText(int id, int quantity) throws Resources.NotFoundException {
        PluralRules rule = getPluralRule();
        CharSequence res = this.mAssets.getResourceBagText(id, attrForQuantityCode(rule.select(quantity)));
        if (res != null) {
            return res;
        }
        CharSequence res2 = this.mAssets.getResourceBagText(id, ID_OTHER);
        if (res2 != null) {
            return res2;
        }
        throw new Resources.NotFoundException("Plural resource ID #0x" + Integer.toHexString(id) + " quantity=" + quantity + " item=" + rule.select(quantity));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:54:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int attrForQuantityCode(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 101272: goto L34;
                case 110182: goto L29;
                case 115276: goto L1e;
                case 3343967: goto L13;
                case 3735208: goto L8;
                default: goto L7;
            }
        L7:
            goto L3e
        L8:
            java.lang.String r0 = "zero"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 0
            goto L3f
        L13:
            java.lang.String r0 = "many"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 4
            goto L3f
        L1e:
            java.lang.String r0 = "two"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 2
            goto L3f
        L29:
            java.lang.String r0 = "one"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 1
            goto L3f
        L34:
            java.lang.String r0 = "few"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 3
            goto L3f
        L3e:
            r0 = -1
        L3f:
            switch(r0) {
                case 0: goto L56;
                case 1: goto L52;
                case 2: goto L4e;
                case 3: goto L4a;
                case 4: goto L46;
                default: goto L42;
            }
        L42:
            r0 = 16777220(0x1000004, float:2.3509898E-38)
            return r0
        L46:
            r0 = 16777225(0x1000009, float:2.3509912E-38)
            return r0
        L4a:
            r0 = 16777224(0x1000008, float:2.350991E-38)
            return r0
        L4e:
            r0 = 16777223(0x1000007, float:2.3509907E-38)
            return r0
        L52:
            r0 = 16777222(0x1000006, float:2.3509904E-38)
            return r0
        L56:
            r0 = 16777221(0x1000005, float:2.35099E-38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.ResourcesImpl.attrForQuantityCode(java.lang.String):int");
    }

    AssetFileDescriptor openRawResourceFd(int id, TypedValue tempValue) throws Resources.NotFoundException {
        getValue(id, tempValue, true);
        try {
            return this.mAssets.openNonAssetFd(tempValue.assetCookie, tempValue.string.toString());
        } catch (Exception e) {
            throw new Resources.NotFoundException("File " + tempValue.string.toString() + " from resource ID #0x" + Integer.toHexString(id), e);
        }
    }

    InputStream openRawResource(int id, TypedValue value) throws Resources.NotFoundException {
        getValue(id, value, true);
        if (isSupportGlobalTheme()) {
            try {
                InputStream is = this.mVivoResourcesImpl.openRawResource(id, value);
                if (is != null) {
                    return is;
                }
            } catch (Exception e) {
            }
        }
        try {
            return this.mAssets.openNonAsset(value.assetCookie, value.string.toString(), 2);
        } catch (Exception e2) {
            Resources.NotFoundException rnf = new Resources.NotFoundException("File " + (value.string == null ? "(null)" : value.string.toString()) + " from resource ID #0x" + Integer.toHexString(id));
            rnf.initCause(e2);
            throw rnf;
        }
    }

    ConfigurationBoundResourceCache<Animator> getAnimatorCache() {
        return this.mAnimatorCache;
    }

    ConfigurationBoundResourceCache<StateListAnimator> getStateListAnimatorCache() {
        return this.mStateListAnimatorCache;
    }

    private void setDensityToMetrics(Configuration config, DisplayMetrics metrics) {
        VLog.d(TAG, "setDensityToMetrics mProcessName = " + this.mProcessName + ", config = " + config + ", metrics = " + metrics);
        if (metrics != null) {
            if (metrics.widthPixels < metrics.heightPixels) {
                float targetDensity = metrics.widthPixels / 360.0f;
                if (targetDensity != 2.0f && targetDensity != 3.0f && targetDensity != 4.0f) {
                    return;
                }
                if (targetDensity == 3.0f && !XXHDPI_DENSITY_ADAPT_APP_SET.contains(this.mProcessName)) {
                    return;
                }
                if (targetDensity == 4.0f && !XXXHDPI_DENSITY_ADAPT_APP_SET.contains(this.mProcessName)) {
                    return;
                }
                float targetScaleDensity = (metrics.scaledDensity / metrics.density) * targetDensity;
                int targetDensityDpi = (int) (160.0f * targetDensity);
                metrics.density = targetDensity;
                metrics.scaledDensity = targetScaleDensity;
                metrics.densityDpi = targetDensityDpi;
                VLog.d(TAG, "setDensityToMetrics targetDensity = " + targetDensity + ", targetScaleDensity = " + targetScaleDensity + ", targetDensityDpi = " + targetDensityDpi);
            } else {
                return;
            }
        }
        if (config != null) {
            if (metrics != null) {
                config.densityDpi = metrics.densityDpi;
            } else if (300 == config.densityDpi && config.screenWidthDp < config.screenHeightDp) {
                config.densityDpi = 320;
            } else if (440 == config.densityDpi && config.screenWidthDp < config.screenHeightDp) {
                config.densityDpi = 480;
            } else if (600 == config.densityDpi && config.screenWidthDp < config.screenHeightDp) {
                config.densityDpi = 640;
            }
            VLog.d(TAG, "setDensityToMetrics config.densityDpi = " + config.densityDpi);
        }
    }

    public void updateConfiguration(Configuration config, DisplayMetrics metrics, CompatibilityInfo compat) {
        updateConfigurationImpl(config, metrics, compat, false);
    }

    private void updateConfigurationImpl(Configuration config, DisplayMetrics metrics, CompatibilityInfo compat, boolean forceAssetsRefresh) throws Throwable {
        int themeConfigChanges;
        int width;
        int height;
        int themeConfigChanges2;
        int densityDpi;
        Locale bestLocale;
        Trace.traceBegin(8192L, "ResourcesImpl#updateConfiguration");
        if (XHDPI_DENSITY_ADAPT_APP_SET.contains(this.mProcessName)) {
            setDensityToMetrics(config, metrics);
        }
        if (isSupportGlobalTheme()) {
            int themeConfigChanges3 = this.mVivoResourcesImpl.updateConfigurationBefore(this, config);
            themeConfigChanges = themeConfigChanges3;
        } else {
            themeConfigChanges = 0;
        }
        try {
            synchronized (this.mAccessLock) {
                try {
                    if (compat != null) {
                        try {
                            this.mDisplayAdjustments.setCompatibilityInfo(compat);
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    if (metrics != null) {
                        this.mMetrics.setTo(metrics);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    this.mDisplayAdjustments.getCompatibilityInfo().applyToDisplayMetrics(this.mMetrics);
                    int configChanges = calcConfigChanges(config);
                    LocaleList locales = this.mConfiguration.getLocales();
                    if (locales.isEmpty()) {
                        locales = LocaleList.getDefault();
                        this.mConfiguration.setLocales(locales);
                    }
                    String[] selectedLocales = null;
                    String defaultLocale = null;
                    LocaleConfig lc = ResourcesManager.getInstance().getLocaleConfig();
                    if ((configChanges & 4) != 0 && locales.size() > 1) {
                        if (!Flags.defaultLocale() || lc.getDefaultLocale() == null) {
                            String[] availableLocales = this.mAssets.getNonSystemLocales();
                            if (LocaleList.isPseudoLocalesOnly(availableLocales)) {
                                availableLocales = this.mAssets.getLocales();
                                if (LocaleList.isPseudoLocalesOnly(availableLocales)) {
                                    availableLocales = null;
                                }
                            }
                            if (availableLocales != null && (bestLocale = locales.getFirstMatchWithEnglishSupported(availableLocales)) != null) {
                                selectedLocales = new String[]{adjustLanguageTag(bestLocale.toLanguageTag())};
                                if (!bestLocale.equals(locales.get(0))) {
                                    this.mConfiguration.setLocales(new LocaleList(bestLocale, locales));
                                }
                            }
                        } else {
                            Locale[] intersection = locales.getIntersection(lc.getSupportedLocales());
                            this.mConfiguration.setLocales(new LocaleList(intersection));
                            selectedLocales = new String[intersection.length];
                            for (int i = 0; i < intersection.length; i++) {
                                selectedLocales[i] = adjustLanguageTag(intersection[i].toLanguageTag());
                            }
                            defaultLocale = adjustLanguageTag(lc.getDefaultLocale().toLanguageTag());
                        }
                    }
                    if (selectedLocales == null) {
                        if (!Flags.defaultLocale() || lc.getDefaultLocale() == null) {
                            selectedLocales = new String[]{adjustLanguageTag(locales.get(0).toLanguageTag())};
                        } else {
                            selectedLocales = new String[locales.size()];
                            for (int i2 = 0; i2 < locales.size(); i2++) {
                                selectedLocales[i2] = adjustLanguageTag(locales.get(i2).toLanguageTag());
                            }
                        }
                    }
                    if (this.mConfiguration.densityDpi != 0) {
                        this.mMetrics.densityDpi = this.mConfiguration.densityDpi;
                        this.mMetrics.density = this.mConfiguration.densityDpi * 0.00625f;
                    }
                    this.mMetrics.scaledDensity = this.mMetrics.density * (this.mConfiguration.fontScale != 0.0f ? this.mConfiguration.fontScale : 1.0f);
                    this.mMetrics.fontScaleConverter = FontScaleConverterFactory.forScale(this.mConfiguration.fontScale);
                    if (this.mMetrics.widthPixels >= this.mMetrics.heightPixels) {
                        width = this.mMetrics.widthPixels;
                        height = this.mMetrics.heightPixels;
                    } else {
                        width = this.mMetrics.heightPixels;
                        height = this.mMetrics.widthPixels;
                    }
                    int keyboardHidden = (this.mConfiguration.keyboardHidden == 1 && this.mConfiguration.hardKeyboardHidden == 2) ? 3 : this.mConfiguration.keyboardHidden;
                    AssetManager assetManager = this.mAssets;
                    int i3 = this.mConfiguration.mcc;
                    int i4 = this.mConfiguration.mnc;
                    int i5 = this.mConfiguration.orientation;
                    int i6 = this.mConfiguration.touchscreen;
                    if (this.mVivoGfxDisplayManager == null) {
                        themeConfigChanges2 = themeConfigChanges;
                        densityDpi = this.mConfiguration.densityDpi;
                    } else {
                        themeConfigChanges2 = themeConfigChanges;
                        try {
                            densityDpi = this.mVivoGfxDisplayManager.getDensityDpi(this.mConfiguration.densityDpi);
                        } catch (Throwable th4) {
                            th = th4;
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    assetManager.setConfigurationInternal(i3, i4, defaultLocale, selectedLocales, i5, i6, densityDpi, this.mConfiguration.keyboard, keyboardHidden, this.mConfiguration.navigation, width, height, this.mConfiguration.smallestScreenWidthDp, this.mConfiguration.screenWidthDp, this.mConfiguration.screenHeightDp, this.mConfiguration.screenLayout, this.mConfiguration.uiMode, this.mConfiguration.colorMode, this.mConfiguration.getGrammaticalGender(), Build.VERSION.RESOURCES_SDK_INT, forceAssetsRefresh);
                    this.mDrawableCache.onConfigurationChange(configChanges);
                    this.mColorDrawableCache.onConfigurationChange(configChanges);
                    this.mComplexColorCache.onConfigurationChange(configChanges);
                    this.mAnimatorCache.onConfigurationChange(configChanges);
                    this.mStateListAnimatorCache.onConfigurationChange(configChanges);
                    boolean isUpdateThemeCustomParas = (configChanges & 33554432) == 33554432;
                    if (this.mVivoResourcesImpl != null) {
                        try {
                            if (IVivoResourcesImpl.DEBUG_GLOBAL_THEME && config != null) {
                                VLog.d(TAG, "updateConfiguration processName = " + this.mProcessName + ", isUpdateThemeCustomParas = " + String.valueOf(isUpdateThemeCustomParas) + ", configChanges = " + Integer.toHexString(configChanges) + ", themeParameter = " + Long.toHexString(config.getThemeParameter()));
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    if (isUpdateThemeCustomParas && config != null && this.mVivoResourcesImpl != null && this.mVivoResourcesImpl.isSupportThemeColor()) {
                        this.mVivoResourcesImpl.updateThemeCustomParas(config.getThemeParameter());
                    }
                    flushLayoutCache();
                    try {
                        synchronized (sSync) {
                            try {
                                if (this.mPluralRule != null) {
                                    try {
                                        this.mPluralRule = PluralRules.forLocale(this.mConfiguration.getLocales().get(0));
                                    } catch (Throwable th6) {
                                        th = th6;
                                        while (true) {
                                            try {
                                                throw th;
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        }
                                    }
                                }
                                if (isSupportGlobalTheme()) {
                                    this.mVivoResourcesImpl.updateConfigurationAfter(this, themeConfigChanges2);
                                }
                                Trace.traceEnd(8192L);
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        Trace.traceEnd(8192L);
                        throw th;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    public int calcConfigChanges(Configuration config) {
        if (config == null) {
            return -1;
        }
        this.mTmpConfig.setTo(config);
        int density = config.densityDpi;
        if (density == 0) {
            density = this.mMetrics.noncompatDensityDpi;
        }
        this.mDisplayAdjustments.getCompatibilityInfo().applyToConfiguration(density, this.mTmpConfig);
        if (this.mTmpConfig.getLocales().isEmpty()) {
            this.mTmpConfig.setLocales(LocaleList.getDefault());
        }
        return this.mConfiguration.updateFrom(this.mTmpConfig);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String adjustLanguageTag(java.lang.String r6) {
        /*
            r0 = 45
            int r0 = r6.indexOf(r0)
            r1 = 0
            r2 = -1
            if (r0 != r2) goto Le
            r3 = r6
            java.lang.String r4 = ""
            goto L16
        Le:
            java.lang.String r3 = r6.substring(r1, r0)
            java.lang.String r4 = r6.substring(r0)
        L16:
            int r5 = r3.hashCode()
            switch(r5) {
                case 3325: goto L33;
                case 3355: goto L29;
                case 3856: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L3e
        L1e:
            java.lang.String r1 = "yi"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1d
            r1 = 1
            goto L3f
        L29:
            java.lang.String r5 = "id"
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L1d
            goto L3f
        L33:
            java.lang.String r1 = "he"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1d
            r1 = 2
            goto L3f
        L3e:
            r1 = r2
        L3f:
            switch(r1) {
                case 0: goto L4c;
                case 1: goto L48;
                case 2: goto L44;
                default: goto L42;
            }
        L42:
            r1 = r3
            goto L50
        L44:
            java.lang.String r1 = "iw"
            goto L50
        L48:
            java.lang.String r1 = "ji"
            goto L50
        L4c:
            java.lang.String r1 = "in"
        L50:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.ResourcesImpl.adjustLanguageTag(java.lang.String):java.lang.String");
    }

    public void flushLayoutCache() {
        synchronized (this.mCachedXmlBlocks) {
            Arrays.fill(this.mCachedXmlBlockCookies, 0);
            Arrays.fill(this.mCachedXmlBlockFiles, (Object) null);
            XmlBlock[] cachedXmlBlocks = this.mCachedXmlBlocks;
            for (int i = 0; i < 4; i++) {
                XmlBlock oldBlock = cachedXmlBlocks[i];
                if (oldBlock != null) {
                    oldBlock.close();
                }
            }
            Arrays.fill(cachedXmlBlocks, (Object) null);
        }
    }

    public void clearAllCaches() {
        synchronized (this.mAccessLock) {
            this.mDrawableCache.clear();
            this.mColorDrawableCache.clear();
            this.mComplexColorCache.clear();
            this.mAnimatorCache.clear();
            this.mStateListAnimatorCache.clear();
            flushLayoutCache();
        }
    }

    Drawable loadDrawable(Resources wrapper, TypedValue value, int id, int density, Resources.Theme theme) throws Resources.NotFoundException {
        ResourcesImpl resourcesImpl;
        String name;
        boolean isColorDrawable;
        DrawableCache caches;
        long key;
        Drawable.ConstantState cs;
        long key2;
        DrawableCache caches2;
        Resources.Theme theme2;
        Drawable dr;
        boolean needsNewDrawableAfterCache;
        Drawable.ConstantState state;
        Drawable cachedDrawable;
        boolean canApplyTheme = true;
        boolean useCache = density == 0 || value.density == this.mMetrics.densityDpi;
        if (density > 0 && value.density > 0 && value.density != 65535) {
            if (value.density != density) {
                value.density = (value.density * this.mMetrics.densityDpi) / density;
            } else {
                value.density = this.mMetrics.densityDpi;
            }
        }
        try {
            if (value.type >= 28 && value.type <= 31) {
                DrawableCache caches3 = this.mColorDrawableCache;
                isColorDrawable = true;
                caches = caches3;
                key = value.data;
            } else {
                DrawableCache caches4 = this.mDrawableCache;
                isColorDrawable = false;
                caches = caches4;
                key = (value.assetCookie << 32) | value.data;
            }
            int cacheGeneration = caches.getGeneration();
            if (!this.mPreloading && useCache && (cachedDrawable = caches.getInstance(key, wrapper, theme)) != null) {
                cachedDrawable.setChangingConfigurations(value.changingConfigurations);
                return cachedDrawable;
            }
            if (!isColorDrawable) {
                cs = sPreloadedDrawables[this.mConfiguration.getLayoutDirection()].get(key);
            } else {
                cs = sPreloadedColorDrawables.get(key);
            }
            try {
                if (cs != null) {
                    try {
                        Drawable dr2 = cs.newDrawable(wrapper);
                        if (this.mVivoGfxDisplayManager != null) {
                            key2 = key;
                            caches2 = caches;
                            theme2 = theme;
                            dr = this.mVivoGfxDisplayManager.loadDrawable(dr2, wrapper, value, id, density, cs, key2, this.mConfiguration, this);
                        } else {
                            key2 = key;
                            caches2 = caches;
                            theme2 = theme;
                            dr = dr2;
                        }
                    } catch (Exception e) {
                        e = e;
                        resourcesImpl = this;
                        Exception e2 = e;
                        try {
                            name = resourcesImpl.getResourceName(id);
                        } catch (Resources.NotFoundException e3) {
                            name = "(missing name)";
                        }
                        Resources.NotFoundException nfe = new Resources.NotFoundException("Drawable " + name + " with resource ID #0x" + Integer.toHexString(id), e2);
                        nfe.setStackTrace(new StackTraceElement[0]);
                        throw nfe;
                    }
                } else {
                    key2 = key;
                    caches2 = caches;
                    theme2 = theme;
                    if (isColorDrawable) {
                        dr = new ColorDrawable(value.data);
                    } else {
                        dr = loadDrawableForCookie(wrapper, value, id, density);
                    }
                }
                if (!(dr instanceof DrawableContainer)) {
                    needsNewDrawableAfterCache = false;
                } else {
                    needsNewDrawableAfterCache = true;
                }
                NightModeUtils.setResDrawable(dr);
                if (dr == null || !dr.canApplyTheme()) {
                    canApplyTheme = false;
                }
                if (canApplyTheme && theme2 != null) {
                    dr = dr.mutate();
                    dr.applyTheme(theme2);
                    dr.clearMutated();
                }
                if (dr != null) {
                    dr.setChangingConfigurations(value.changingConfigurations);
                    if (useCache) {
                        resourcesImpl = this;
                        try {
                            cacheDrawable(value, isColorDrawable, caches2, theme, canApplyTheme, key2, dr, cacheGeneration);
                            if (needsNewDrawableAfterCache && (state = dr.getConstantState()) != null) {
                                return state.newDrawable(wrapper);
                            }
                            return dr;
                        } catch (Exception e4) {
                            e = e4;
                            Exception e22 = e;
                            name = resourcesImpl.getResourceName(id);
                            Resources.NotFoundException nfe2 = new Resources.NotFoundException("Drawable " + name + " with resource ID #0x" + Integer.toHexString(id), e22);
                            nfe2.setStackTrace(new StackTraceElement[0]);
                            throw nfe2;
                        }
                    }
                    return dr;
                }
                return dr;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            resourcesImpl = this;
        }
    }

    private void cacheDrawable(TypedValue value, boolean isColorDrawable, DrawableCache caches, Resources.Theme theme, boolean usesTheme, long key, Drawable dr, int cacheGeneration) {
        Drawable.ConstantState cs = dr.getConstantState();
        if (cs == null) {
            return;
        }
        if (this.mPreloading) {
            int changingConfigs = cs.getChangingConfigurations();
            if (isColorDrawable) {
                if (verifyPreloadConfig(changingConfigs, 0, value.resourceId, "drawable")) {
                    sPreloadedColorDrawables.put(key, cs);
                    return;
                }
                return;
            } else {
                if (verifyPreloadConfig(changingConfigs, 8192, value.resourceId, "drawable")) {
                    if ((changingConfigs & 8192) != 0) {
                        sPreloadedDrawables[this.mConfiguration.getLayoutDirection()].put(key, cs);
                        return;
                    } else {
                        sPreloadedDrawables[0].put(key, cs);
                        sPreloadedDrawables[1].put(key, cs);
                        return;
                    }
                }
                return;
            }
        }
        synchronized (this.mAccessLock) {
            caches.put(key, theme, cs, cacheGeneration, usesTheme);
        }
    }

    private boolean verifyPreloadConfig(int changingConfigurations, int allowVarying, int resourceId, String name) {
        String resName;
        if (((-1073745921) & changingConfigurations & (~allowVarying)) != 0) {
            try {
                resName = getResourceName(resourceId);
            } catch (Resources.NotFoundException e) {
                resName = "?";
            }
            Log.w(TAG, "Preloaded " + name + " resource #0x" + Integer.toHexString(resourceId) + " (" + resName + ") that varies with configuration!!");
            return false;
        }
        return true;
    }

    private Drawable decodeImageDrawable(AssetManager.AssetInputStream ais, Resources wrapper, TypedValue value) {
        ImageDecoder.Source src = new ImageDecoder.AssetInputStreamSource(ais, wrapper, value);
        try {
            return ImageDecoder.decodeDrawable(src, new ImageDecoder.OnHeaderDecodedListener() { // from class: android.content.res.ResourcesImpl$$ExternalSyntheticLambda1
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    imageDecoder.setAllocator(1);
                }
            });
        } catch (IOException e) {
            return null;
        }
    }

    private Drawable decodeImageDrawable(FileInputStream fis, Resources wrapper) {
        ImageDecoder.Source src = ImageDecoder.createSource(wrapper, fis);
        try {
            return ImageDecoder.decodeDrawable(src, new ImageDecoder.OnHeaderDecodedListener() { // from class: android.content.res.ResourcesImpl$$ExternalSyntheticLambda0
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    imageDecoder.setAllocator(1);
                }
            });
        } catch (IOException e) {
            return null;
        }
    }

    public Drawable loadDrawableForCookie(Resources wrapper, TypedValue value, int id, int density) throws Exception {
        Drawable dr;
        Drawable dr2;
        if (value.string == null) {
            throw new Resources.NotFoundException("Resource \"" + getResourceName(id) + "\" (" + Integer.toHexString(id) + ") is not a Drawable (color or path): " + value);
        }
        String file = value.string.toString();
        Drawable dr3 = null;
        Trace.traceBegin(8192L, file);
        LookupStack stack = this.mLookupStack.get();
        try {
            if (stack.contains(id)) {
                throw new Exception("Recursive reference in drawable");
            }
            stack.push(id);
            try {
                if (file.endsWith(".xml")) {
                    String typeName = getResourceTypeName(id);
                    if (typeName != null && typeName.equals("color")) {
                        dr2 = loadColorOrXmlDrawable(wrapper, value, id, density, file);
                    } else {
                        if (isSupportGlobalTheme()) {
                            dr3 = createFromResourceStream(wrapper, value, id);
                        }
                        if (dr3 != null) {
                            dr2 = dr3;
                        } else {
                            dr2 = loadXmlDrawable(wrapper, value, id, density, file);
                        }
                    }
                    dr = dr2;
                } else if (file.startsWith("frro:/")) {
                    Uri uri = Uri.parse(file);
                    long offset = Long.parseLong(uri.getQueryParameter(CallLog.Calls.OFFSET_PARAM_KEY));
                    long size = Long.parseLong(uri.getQueryParameter("size"));
                    if (offset < 0 || size <= 0) {
                        throw new Resources.NotFoundException("invalid frro parameters");
                    }
                    File f = new File('/' + uri.getHost() + uri.getPath());
                    if (!f.getCanonicalPath().startsWith(ResourcesManager.RESOURCE_CACHE_DIR) || !f.getCanonicalPath().endsWith(".frro") || !f.canRead()) {
                        throw new Resources.NotFoundException("invalid frro path");
                    }
                    ParcelFileDescriptor pfd = ParcelFileDescriptor.open(f, 268435456);
                    AssetFileDescriptor afd = new AssetFileDescriptor(pfd, offset, size);
                    FileInputStream is = afd.createInputStream();
                    Drawable dr4 = decodeImageDrawable(is, wrapper);
                    dr = dr4;
                } else if (isSupportGlobalTheme()) {
                    dr = VivoTheme.getLauncherIcon(wrapper, value, id);
                    if (dr == null) {
                        InputStream is2 = this.mAssets.openNonAsset(value.assetCookie, file, 2);
                        AssetManager.AssetInputStream ais = (AssetManager.AssetInputStream) is2;
                        Drawable dr5 = createFromResourceStream(wrapper, value, ais, file, id);
                        dr = dr5;
                    }
                } else {
                    InputStream is3 = this.mAssets.openNonAsset(value.assetCookie, file, 2);
                    AssetManager.AssetInputStream ais2 = (AssetManager.AssetInputStream) is3;
                    dr = decodeImageDrawable(ais2, wrapper, value);
                }
                Trace.traceEnd(8192L);
                return dr;
            } finally {
                stack.pop();
            }
        } catch (Exception | StackOverflowError e) {
            Trace.traceEnd(8192L);
            Resources.NotFoundException rnf = new Resources.NotFoundException("File " + file + " from drawable resource ID #0x" + Integer.toHexString(id));
            rnf.initCause(e);
            throw rnf;
        }
    }

    private Drawable loadColorOrXmlDrawable(Resources wrapper, TypedValue value, int id, int density, String file) {
        try {
            ColorStateList csl = loadColorStateList(wrapper, value, id, null);
            return new ColorStateListDrawable(csl);
        } catch (Resources.NotFoundException originalException) {
            try {
                return loadXmlDrawable(wrapper, value, id, density, file);
            } catch (Exception e) {
                throw originalException;
            }
        }
    }

    private Drawable loadXmlDrawable(Resources wrapper, TypedValue value, int id, int density, String file) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser rp = loadXmlResourceParser(file, id, value.assetCookie, "drawable");
        try {
            Drawable drawableCreateFromXmlForDensity = Drawable.createFromXmlForDensity(wrapper, rp, density, null);
            if (rp != null) {
                rp.close();
            }
            return drawableCreateFromXmlForDensity;
        } catch (Throwable th) {
            if (rp != null) {
                try {
                    rp.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public Typeface loadFont(Resources wrapper, TypedValue value, int id) {
        if (value.string == null) {
            throw new Resources.NotFoundException("Resource \"" + getResourceName(id) + "\" (" + Integer.toHexString(id) + ") is not a Font: " + value);
        }
        String file = value.string.toString();
        if (!file.startsWith("res/")) {
            return null;
        }
        Typeface cached = Typeface.findFromCache(this.mAssets, file);
        if (cached != null) {
            return cached;
        }
        Trace.traceBegin(8192L, file);
        try {
            try {
                if (!file.endsWith("xml")) {
                    return new Typeface.Builder(this.mAssets, file, false, value.assetCookie).build();
                }
                XmlResourceParser rp = loadXmlResourceParser(file, id, value.assetCookie, Context.FONT_SERVICE);
                FontResourcesParser.FamilyResourceEntry familyEntry = FontResourcesParser.parse(rp, wrapper);
                if (familyEntry == null) {
                    return null;
                }
                return Typeface.createFromResources(familyEntry, this.mAssets, file);
            } catch (IOException e) {
                Log.e(TAG, "Failed to read xml resource " + file, e);
                return null;
            } catch (XmlPullParserException e2) {
                Log.e(TAG, "Failed to parse xml resource " + file, e2);
                return null;
            }
        } finally {
            Trace.traceEnd(8192L);
        }
    }

    private ComplexColor loadComplexColorFromName(Resources wrapper, Resources.Theme theme, TypedValue value, int id) {
        long key = (value.assetCookie << 32) | value.data;
        ConfigurationBoundResourceCache<ComplexColor> cache = this.mComplexColorCache;
        ComplexColor complexColor = cache.getInstance(key, wrapper, theme);
        if (complexColor != null) {
            return complexColor;
        }
        int cacheGeneration = cache.getGeneration();
        ConstantState<ComplexColor> factory = sPreloadedComplexColors.get(key);
        if (factory != null) {
            complexColor = factory.newInstance2(wrapper, theme);
        }
        ComplexColor complexColor2 = complexColor == null ? loadComplexColorForCookie(wrapper, value, id, theme) : complexColor;
        if (complexColor2 == null) {
            return complexColor2;
        }
        complexColor2.setBaseChangingConfigurations(value.changingConfigurations);
        if (this.mPreloading) {
            if (!verifyPreloadConfig(complexColor2.getChangingConfigurations(), 0, value.resourceId, "color")) {
                return complexColor2;
            }
            sPreloadedComplexColors.put(key, complexColor2.getConstantState());
            return complexColor2;
        }
        ComplexColor complexColor3 = complexColor2;
        cache.put(key, theme, complexColor2.getConstantState(), cacheGeneration);
        return complexColor3;
    }

    ComplexColor loadComplexColor(Resources wrapper, TypedValue value, int id, Resources.Theme theme) {
        long key = (value.assetCookie << 32) | value.data;
        if (value.type >= 28 && value.type <= 31) {
            return getColorStateListFromInt(value, key);
        }
        String file = value.string.toString();
        if (file.endsWith(".xml")) {
            try {
                ComplexColor complexColor = loadComplexColorFromName(wrapper, theme, value, id);
                return complexColor;
            } catch (Exception e) {
                Resources.NotFoundException rnf = new Resources.NotFoundException("File " + file + " from complex color resource ID #0x" + Integer.toHexString(id));
                rnf.initCause(e);
                throw rnf;
            }
        }
        throw new Resources.NotFoundException("File " + file + " from drawable resource ID #0x" + Integer.toHexString(id) + ": .xml extension required");
    }

    ColorStateList loadColorStateList(Resources wrapper, TypedValue value, int id, Resources.Theme theme) throws Resources.NotFoundException {
        if (isSupportGlobalTheme()) {
            this.mVivoResourcesImpl.getValue(id, value);
        }
        long key = (value.assetCookie << 32) | value.data;
        if (value.type >= 28 && value.type <= 31) {
            return getColorStateListFromInt(value, key);
        }
        ComplexColor complexColor = loadComplexColorFromName(wrapper, theme, value, id);
        if (complexColor != null && (complexColor instanceof ColorStateList)) {
            return (ColorStateList) complexColor;
        }
        throw new Resources.NotFoundException("Can't find ColorStateList from drawable resource ID #0x" + Integer.toHexString(id));
    }

    private ColorStateList getColorStateListFromInt(TypedValue value, long key) {
        ConstantState<ComplexColor> factory = sPreloadedComplexColors.get(key);
        if (factory != null) {
            return (ColorStateList) factory.newInstance2();
        }
        ColorStateList csl = ColorStateList.valueOf(value.data);
        if (this.mPreloading && verifyPreloadConfig(value.changingConfigurations, 0, value.resourceId, "color")) {
            sPreloadedComplexColors.put(key, csl.getConstantState());
        }
        return csl;
    }

    private ComplexColor loadComplexColorForCookie(Resources wrapper, TypedValue value, int id, Resources.Theme theme) throws XmlPullParserException {
        int type;
        if (value.string == null) {
            throw new UnsupportedOperationException("Can't convert to ComplexColor: type=0x" + value.type);
        }
        String file = value.string.toString();
        ComplexColor complexColor = null;
        Trace.traceBegin(8192L, file);
        if (file.endsWith(".xml")) {
            try {
                XmlResourceParser parser = loadXmlResourceParser(file, id, value.assetCookie, "ComplexColor");
                AttributeSet attrs = Xml.asAttributeSet(parser);
                do {
                    type = parser.next();
                    if (type == 2) {
                        break;
                    }
                } while (type != 1);
                if (type != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = parser.getName();
                if (name.equals("gradient")) {
                    complexColor = GradientColor.createFromXmlInner(wrapper, parser, attrs, theme);
                } else if (name.equals("selector")) {
                    complexColor = ColorStateList.createFromXmlInner(wrapper, parser, attrs, theme);
                }
                parser.close();
                Trace.traceEnd(8192L);
                return complexColor;
            } catch (Exception e) {
                Trace.traceEnd(8192L);
                Resources.NotFoundException rnf = new Resources.NotFoundException("File " + file + " from ComplexColor resource ID #0x" + Integer.toHexString(id));
                rnf.initCause(e);
                throw rnf;
            }
        }
        Trace.traceEnd(8192L);
        throw new Resources.NotFoundException("File " + file + " from drawable resource ID #0x" + Integer.toHexString(id) + ": .xml extension required");
    }

    XmlResourceParser loadXmlResourceParser(String file, int id, int assetCookie, String type) throws Resources.NotFoundException {
        if (id != 0) {
            try {
                synchronized (this.mCachedXmlBlocks) {
                    int[] cachedXmlBlockCookies = this.mCachedXmlBlockCookies;
                    String[] cachedXmlBlockFiles = this.mCachedXmlBlockFiles;
                    XmlBlock[] cachedXmlBlocks = this.mCachedXmlBlocks;
                    int num = cachedXmlBlockFiles.length;
                    for (int i = 0; i < num; i++) {
                        if (cachedXmlBlockCookies[i] == assetCookie && cachedXmlBlockFiles[i] != null && cachedXmlBlockFiles[i].equals(file)) {
                            return cachedXmlBlocks[i].newParser(id);
                        }
                    }
                    XmlBlock block = this.mAssets.openXmlBlockAsset(assetCookie, file);
                    if (block != null) {
                        int pos = (this.mLastCachedXmlBlockIndex + 1) % num;
                        this.mLastCachedXmlBlockIndex = pos;
                        XmlBlock oldBlock = cachedXmlBlocks[pos];
                        if (oldBlock != null) {
                            oldBlock.close();
                        }
                        cachedXmlBlockCookies[pos] = assetCookie;
                        cachedXmlBlockFiles[pos] = file;
                        cachedXmlBlocks[pos] = block;
                        return block.newParser(id);
                    }
                }
            } catch (Exception e) {
                Resources.NotFoundException rnf = new Resources.NotFoundException("File " + file + " from xml type " + type + " resource ID #0x" + Integer.toHexString(id));
                rnf.initCause(e);
                throw rnf;
            }
        }
        throw new Resources.NotFoundException("File " + file + " from xml type " + type + " resource ID #0x" + Integer.toHexString(id));
    }

    public final void startPreloading() {
        synchronized (sSync) {
            if (sPreloaded) {
                throw new IllegalStateException("Resources already preloaded");
            }
            sPreloaded = true;
            this.mPreloading = true;
            this.mConfiguration.densityDpi = DisplayMetrics.DENSITY_DEVICE;
            updateConfiguration(null, null, null);
        }
    }

    void finishPreloading() {
        if (this.mPreloading) {
            this.mPreloading = false;
            flushLayoutCache();
        }
    }

    public void cacheDrawableIfNeeded(Drawable dr, int id, long key, TypedValue value, long startTime) {
    }

    static int getAttributeSetSourceResId(AttributeSet set) {
        if (set == null || !(set instanceof XmlBlock.Parser)) {
            return 0;
        }
        return ((XmlBlock.Parser) set).getSourceResId();
    }

    LongSparseArray<Drawable.ConstantState> getPreloadedDrawables() {
        return sPreloadedDrawables[0];
    }

    ThemeImpl newThemeImpl() {
        return new ThemeImpl();
    }

    void dump(PrintWriter pw, String prefix) {
        pw.println(prefix + "class=" + getClass());
        pw.println(prefix + "assets");
        this.mAssets.dump(pw, prefix + "  ");
    }

    public class ThemeImpl {
        private AssetManager mAssets;
        private final long mTheme;
        private final Resources.ThemeKey mKey = new Resources.ThemeKey();
        private int mThemeResId = 0;

        ThemeImpl() {
            this.mAssets = ResourcesImpl.this.mAssets;
            this.mTheme = this.mAssets.createTheme();
            ResourcesImpl.sThemeRegistry.registerNativeAllocation(this, this.mTheme);
        }

        protected void finalize() throws Throwable {
            super.finalize();
            this.mAssets.releaseTheme(this.mTheme);
        }

        Resources.ThemeKey getKey() {
            return this.mKey;
        }

        long getNativeTheme() {
            return this.mTheme;
        }

        int getAppliedStyleResId() {
            return this.mThemeResId;
        }

        int getParentThemeIdentifier(int resId) {
            if (resId > 0) {
                return this.mAssets.getParentThemeIdentifier(resId);
            }
            return 0;
        }

        void applyStyle(int resId, boolean force) {
            this.mAssets.applyStyleToTheme(this.mTheme, resId, force);
            this.mThemeResId = resId;
            this.mKey.append(resId, force);
        }

        void setTo(ThemeImpl other) {
            this.mAssets.setThemeTo(this.mTheme, other.mAssets, other.mTheme);
            this.mThemeResId = other.mThemeResId;
            this.mKey.setTo(other.getKey());
        }

        TypedArray obtainStyledAttributes(Resources.Theme wrapper, AttributeSet set, int[] attrs, int defStyleAttr, int defStyleRes) {
            int len = attrs.length;
            TypedArray array = TypedArray.obtain(wrapper.getResources(), len);
            XmlBlock.Parser parser = (XmlBlock.Parser) set;
            this.mAssets.applyStyle(this.mTheme, defStyleAttr, defStyleRes, parser, attrs, array.mDataAddress, array.mIndicesAddress);
            getTypedArray(array);
            array.mTheme = wrapper;
            array.mXml = parser;
            return array;
        }

        TypedArray resolveAttributes(Resources.Theme wrapper, int[] values, int[] attrs) {
            int len = attrs.length;
            if (values == null || len != values.length) {
                throw new IllegalArgumentException("Base attribute values must the same length as attrs");
            }
            TypedArray array = TypedArray.obtain(wrapper.getResources(), len);
            this.mAssets.resolveAttrs(this.mTheme, 0, 0, values, attrs, array.mData, array.mIndices);
            getTypedArray(array);
            array.mTheme = wrapper;
            array.mXml = null;
            return array;
        }

        boolean resolveAttribute(int resid, TypedValue outValue, boolean resolveRefs) {
            return this.mAssets.getThemeValue(this.mTheme, resid, outValue, resolveRefs);
        }

        int[] getAllAttributes() {
            return this.mAssets.getStyleAttributes(getAppliedStyleResId());
        }

        int getChangingConfigurations() {
            int nativeChangingConfig = AssetManager.nativeThemeGetChangingConfigurations(this.mTheme);
            return ActivityInfo.activityInfoConfigNativeToJava(nativeChangingConfig);
        }

        public void dump(int priority, String tag, String prefix) {
            this.mAssets.dumpTheme(this.mTheme, priority, tag, prefix);
        }

        String[] getTheme() {
            int n = this.mKey.mCount;
            String[] themes = new String[n * 2];
            int i = 0;
            int j = n - 1;
            while (i < themes.length) {
                int resId = this.mKey.mResId[j];
                boolean forced = this.mKey.mForce[j];
                try {
                    themes[i] = ResourcesImpl.this.getResourceName(resId);
                } catch (Resources.NotFoundException e) {
                    themes[i] = Integer.toHexString(i);
                }
                themes[i + 1] = forced ? "forced" : "not forced";
                i += 2;
                j--;
            }
            return themes;
        }

        void rebase() {
            rebase(this.mAssets);
        }

        void rebase(AssetManager newAssets) {
            this.mAssets = this.mAssets.rebaseTheme(this.mTheme, newAssets, this.mKey.mResId, this.mKey.mForce, this.mKey.mCount);
        }

        public int[] getAttributeResolutionStack(int defStyleAttr, int defStyleRes, int explicitStyleRes) {
            return this.mAssets.getAttributeResolutionStack(this.mTheme, defStyleAttr, defStyleRes, explicitStyleRes);
        }

        TypedArray getTypedArray(TypedArray array) {
            return ResourcesImpl.this.getTypedArray(array);
        }
    }

    static class LookupStack {
        private int[] mIds;
        private int mSize;

        /* synthetic */ LookupStack(LookupStackIA lookupStackIA) {
            this();
        }

        private LookupStack() {
            this.mIds = new int[4];
            this.mSize = 0;
        }

        public void push(int id) {
            this.mIds = GrowingArrayUtils.append(this.mIds, this.mSize, id);
            this.mSize++;
        }

        public boolean contains(int id) {
            for (int i = 0; i < this.mSize; i++) {
                if (this.mIds[i] == id) {
                    return true;
                }
            }
            return false;
        }

        public void pop() {
            this.mSize--;
        }
    }

    public int getAppliedSharedLibsHash() {
        return this.mAppliedSharedLibsHash;
    }

    public Drawable callResourceImpDecodeImageDrawable(AssetManager.AssetInputStream ais, Resources wrapper, TypedValue value) {
        return decodeImageDrawable(ais, wrapper, value);
    }

    public boolean isSupportGlobalTheme() {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.isSupportGlobalTheme();
        }
        return false;
    }

    public boolean isSkipFiles(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.isSkipFiles(id);
        }
        return false;
    }

    public void addSkipFiles(int id) {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.addSkipFiles(id);
        }
    }

    public Resources getResources() {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getResources();
        }
        return null;
    }

    public void resetThemeResources() {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.resetThemeResources();
        }
    }

    public String getPackageName() {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getPackageName();
        }
        return null;
    }

    public void init(Resources res, String pkgName, int systemApp) {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.init(res, pkgName, systemApp);
        }
    }

    protected void reset() {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.reset();
        }
    }

    protected void reInit() {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.reInit();
        }
    }

    public void closeVivoThemeFileForPreloaded() {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.closeVivoThemeFileForPreloaded();
        }
    }

    protected Drawable createFromResourceStream(Resources res, TypedValue value, int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.createFromResourceStream(res, value, id);
        }
        return null;
    }

    protected Drawable createFromResourceStream(Resources res, TypedValue value, AssetManager.AssetInputStream ais, String file, int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.createFromResourceStream(res, value, ais, file, id);
        }
        return null;
    }

    protected void loadThemeValues() {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.loadThemeValues();
        }
    }

    protected Integer getThemeInt(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getThemeInt(id);
        }
        return null;
    }

    public TypedArray getTypedArray(TypedArray array) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getTypedArray(array);
        }
        return null;
    }

    public int[] getIntArray(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getIntArray(id);
        }
        return null;
    }

    public String[] getStringArray(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getStringArray(id);
        }
        return null;
    }

    public CharSequence getText(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getText(id);
        }
        return null;
    }

    public CharSequence[] getTextArray(int id) {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getTextArray(id);
        }
        return null;
    }

    public int getNightMode() {
        if (this.mVivoResourcesImpl != null) {
            return this.mVivoResourcesImpl.getNightMode();
        }
        return 1;
    }

    public void setNightMode(int mode) {
        if (this.mVivoResourcesImpl != null) {
            this.mVivoResourcesImpl.setNightMode(mode);
        }
    }

    public int getGlobalThemeMode() {
        return this.mGlobalThemeMode;
    }

    public void setGlobalThemeMode(int mode) {
        this.mGlobalThemeMode = mode;
    }

    public void updateThemeDrawableCaches() {
        if (this.mDrawableCache != null) {
            try {
                this.mDrawableCache.onConfigurationChange(67108864);
            } catch (Exception e) {
            }
        }
    }

    /* renamed from: android.content.res.ResourcesImpl$1 */
    class AnonymousClass1 extends ArrayList<String> {
        AnonymousClass1() {
            add("com.youqi.miaomiao");
            add("com.qq.reader");
            add("pg.meicao.yd");
            add("com.sinovatech.unicom.ui");
            add("com.qingqi.dianbo");
            add("com.safe.peoplesafety");
            add("com.navinfo.gwead");
            add("com.wordscon.axe");
            add("com.geely.consumer");
            add("com.cloudy.component");
            add("com.ttule.picture");
            add("com.navinfo.gw");
        }
    }

    /* renamed from: android.content.res.ResourcesImpl$2 */
    class AnonymousClass2 extends ArrayList<String> {
        AnonymousClass2() {
            add("com.kongming.android.h.parent");
            add("com.cloudy.component");
            add("com.wordscon.axe");
            add("com.geely.consumer");
            add("com.ttule.picture");
            add("com.navinfo.gw");
        }
    }

    private void updateMetricsIfNeeded(DisplayMetrics metrics) {
        if (("tablet".equals(FtDeviceInfo.getDeviceType()) && this.scaledLimitationWhiteListForTablet.contains(this.mProcessName)) || ("foldable".equals(FtDeviceInfo.getDeviceType()) && this.scaledLimitationWhiteListForFoldable.contains(this.mProcessName))) {
            float defaultDensity = DisplayMetrics.DENSITY_DEVICE / 160.0f;
            float defaultScaledDensity = this.mConfiguration.fontScale * defaultDensity;
            float scaled = metrics.density / defaultDensity;
            float scaledOfScaled = metrics.scaledDensity / defaultScaledDensity;
            if (scaled > 1.25f || scaledOfScaled > 1.25f) {
                VLog.d(TAG, this.mProcessName + " set too large scaled, limit it to 1.25,densityDpi=" + metrics.densityDpi + ", scaled=" + scaled + ", scaledOfScaled=" + scaledOfScaled + ", old metrics=" + metrics);
                metrics.density = defaultDensity;
                metrics.scaledDensity = defaultScaledDensity;
                metrics.densityDpi = Math.round(DisplayMetrics.DENSITY_DEVICE);
                if (this.physicalXDpi > 10.0f && this.physicalYDpi > 10.0f) {
                    metrics.xdpi = this.physicalXDpi;
                    metrics.ydpi = this.physicalYDpi;
                }
                VLog.d(TAG, "    new metrics=" + metrics + ",densityDpi=" + metrics.densityDpi);
            }
        }
    }
}
