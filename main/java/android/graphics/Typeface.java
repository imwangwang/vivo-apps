package android.graphics;

import android.app.ActivityThread;
import android.content.res.AssetManager;
import android.content.res.FontResourcesParser;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.graphics.fonts.FontVariationAxis;
import android.graphics.fonts.SystemFonts;
import android.icu.util.ULocale;
import android.media.MediaMetrics;
import android.os.FtBuild;
import android.os.ParcelFileDescriptor;
import android.os.SharedMemory;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.FontRequest;
import android.provider.FontsContract;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.text.FontConfig;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.widget.TextView;
import com.android.internal.content.NativeLibraryHelper;
import com.android.internal.util.Preconditions;
import dalvik.annotation.optimization.CriticalNative;
import dalvik.annotation.optimization.FastNative;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import libcore.util.NativeAllocationRegistry;
import vivo.util.CastLog;

/* loaded from: classes.dex */
public class Typeface {
    public static final int BOLD = 1;
    public static final int BOLD_ITALIC = 3;
    public static final Typeface DEFAULT;
    public static final Typeface DEFAULT_BOLD;
    public static final String DEFAULT_FAMILY = "sans-serif";
    private static final String DEFAULT_FONT = "/system/fonts/vivoSansENVF.ttf";
    private static final String DEFAULT_SC_FAMILY_LANG = "zh-Hans-CN";
    private static final String DEFAULT_SC_FONT = "/system/fonts/vivoSansSCVF.ttf";
    private static final String DEFAULT_TC_FONT = "/system/fonts/vivoSansTCVF.ttf";
    private static final String DEFAULT_TW_FAMILY_LANG = "zh-Hant-TW,zh-Bopo-TW";
    private static final int[] EMPTY_AXES;
    public static final boolean ENABLE_LAZY_TYPEFACE_INITIALIZATION = true;
    public static final String INITIAL_DEFAULT_FONT;
    public static final int ITALIC = 2;
    public static final Typeface MONOSPACE;
    public static final int NORMAL = 0;
    public static final boolean OPSZ_ENABLE;
    private static final int OPTICAL_MAX_SIZE = 22;
    private static final int OPTICAL_MIN_SIZE = 10;
    public static final HashMap<Integer, String> OPTICAL_SIZE_MAP;
    private static final String ORIGIN_FAMILY = "sans-serif-origin";
    private static final String ORIGIN_FONT = "/system/fonts/Roboto-Regular.ttf";
    private static final String ORIGIN_SC_FONT = "/system/fonts/NotoSansCJK-Regular.ttc";
    public static final int RESOLVE_BY_FONT_TABLE = -1;
    public static final Typeface SANS_SERIF;
    public static final Typeface SERIF;
    private static final int STYLE_ITALIC = 1;
    public static final int STYLE_MASK = 3;
    private static final int STYLE_NORMAL = 0;
    private static final Object SYSTEM_FONT_MAP_LOCK;
    private static final String VIVO_BBK_FONT = "/system/fonts/DroidSansFallbackBBK.ttf";
    private static final String VIVO_FONT = "/data/vfonts/VivoFont.ttf";
    public static boolean isDefaultFont;
    private static android.graphics.fonts.FontFamily mCurrentFontFamily;
    private static android.graphics.fonts.FontFamily mCurrentSCFontFamily;
    private static android.graphics.fonts.FontFamily mCurrentTWFontFamily;
    private static final Map<String, android.graphics.fonts.FontFamily> mFontFamilyMap;
    private static String mLastFontPath;
    private static float mLastWeightScale;
    private static android.graphics.fonts.FontFamily mOriginFontfamily;
    private static android.graphics.fonts.FontFamily mOriginSCFontfamily;
    private static android.graphics.fonts.FontFamily mOriginTWFontfamily;
    static Typeface sDefaultTypeface;
    static Typeface[] sDefaults;
    private static final Object sDynamicCacheLock;
    private static final LruCache<String, Typeface> sDynamicTypefaceCache;
    public static final boolean sLowRamDevice;
    public static final boolean sMonster;
    private static final boolean sOverseas;
    private static boolean sProcInit;
    private static final NativeAllocationRegistry sRegistry;
    private static final Object sRemoteCacheLock;
    private static final LruCache<String, Typeface> sRemoteTypefaceCache;
    public static final Map<String, Typeface> sSansSerifTypefaceMap;
    private static final ArrayList<String> sSansSerifTypefaceName;
    private static final Object sStyledCacheLock;
    private static final LongSparseArray<SparseArray<Typeface>> sStyledTypefaceCache;

    @Deprecated
    static final Map<String, FontFamily[]> sSystemFallbackMap;
    static final Map<String, Typeface> sSystemFontMap;
    static ByteBuffer sSystemFontMapBuffer;
    static SharedMemory sSystemFontMapSharedMemory;
    private static final Object sWeightCacheLock;
    private static final LongSparseArray<SparseArray<Typeface>> sWeightTypefaceCache;
    private final Runnable mCleaner;
    private String mName;
    private final int mStyle;
    private int[] mSupportedAxes;
    private final String mSystemFontFamilyName;
    private final int mWeight;
    public final long native_instance;
    private static String TAG = "Typeface";
    public static final int DEFAULT_WEIGHT = SystemProperties.getInt("persist.vivo.defaultsize", 550);

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    /* synthetic */ Typeface(long j, String str, TypefaceIA typefaceIA) {
        this(j, str);
    }

    @CriticalNative
    private static native void nativeAddFontCollections(long j);

    public static native long nativeCreateFromArray(long[] jArr, long j, int i, int i2);

    private static native long nativeCreateFromTypeface(long j, int i);

    private static native long nativeCreateFromTypefaceWithExactStyle(long j, int i, boolean z);

    private static native long nativeCreateFromTypefaceWithVariation(long j, List<FontVariationAxis> list);

    private static native long nativeCreateWeightAlias(long j, int i);

    private static native void nativeForceSetStaticFinalField(String str, Typeface typeface);

    @CriticalNative
    private static native long nativeGetFamily(long j, int i);

    @CriticalNative
    private static native int nativeGetFamilySize(long j);

    @CriticalNative
    private static native long nativeGetReleaseFunc();

    @CriticalNative
    private static native int nativeGetStyle(long j);

    private static native int[] nativeGetSupportedAxes(long j);

    @CriticalNative
    private static native int nativeGetWeight(long j);

    private static native long[] nativeReadTypefaces(ByteBuffer byteBuffer, int i);

    @CriticalNative
    private static native void nativeRefreshFontCollection(long j);

    private static native void nativeRegisterGenericFamily(String str, long j);

    @FastNative
    private static native void nativeRegisterLocaleList(String str);

    @CriticalNative
    private static native void nativeSetDefault(long j);

    private static native void nativeWarmUpCache(String str);

    private static native int nativeWriteTypefaces(ByteBuffer byteBuffer, int i, long[] jArr);

    static {
        OPSZ_ENABLE = !CastLog.IS_ORIGINAL_DEBUG && Float.valueOf(SystemProperties.get("ro.vivo.os.version")).floatValue() >= 14.0f && MediaMetrics.Value.NO.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
        sMonster = Float.valueOf(FtBuild.getOsVersion()).floatValue() >= 11.0f && MediaMetrics.Value.NO.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
        sLowRamDevice = SystemProperties.getBoolean("persist.vivo.opsz.lowram", false) && MediaMetrics.Value.NO.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
        sOverseas = FtBuild.isOverSeas();
        INITIAL_DEFAULT_FONT = sOverseas ? "/system/fonts/Roboto-Regular.ttf" : "/system/fonts/DroidSansFallbackBBK.ttf";
        mLastWeightScale = 1.0f;
        mFontFamilyMap = new ArrayMap();
        sSansSerifTypefaceMap = new ArrayMap();
        OPTICAL_SIZE_MAP = new HashMap<Integer, String>() { // from class: android.graphics.Typeface.1
            AnonymousClass1() {
                put(10, "OpticalSizeXXS");
                put(13, "OpticalSizeM");
                put(16, "OpticalSizeXXL");
                put(22, "OpticalSize8XL");
            }
        };
        sSansSerifTypefaceName = new ArrayList<String>() { // from class: android.graphics.Typeface.2
            AnonymousClass2() {
                add("sans-serif-thin");
                add("sans-serif-extralight");
                add("sans-serif-light");
                add(Typeface.DEFAULT_FAMILY);
                add("sans-serif-medium");
                add("sans-serif-semibold");
                add("sans-serif-bold");
                add("sans-serif-extrabold");
                add("sans-serif-black");
            }
        };
        sProcInit = false;
        sRemoteTypefaceCache = new LruCache<>(16);
        sRemoteCacheLock = new Object();
        sRegistry = NativeAllocationRegistry.createMalloced(Typeface.class.getClassLoader(), nativeGetReleaseFunc());
        DEFAULT = null;
        DEFAULT_BOLD = null;
        SANS_SERIF = null;
        SERIF = null;
        MONOSPACE = null;
        sStyledTypefaceCache = new LongSparseArray<>(3);
        sStyledCacheLock = new Object();
        sWeightTypefaceCache = new LongSparseArray<>(3);
        sWeightCacheLock = new Object();
        sDynamicTypefaceCache = new LruCache<>(16);
        sDynamicCacheLock = new Object();
        sSystemFontMap = new ArrayMap();
        sSystemFontMapBuffer = null;
        sSystemFontMapSharedMemory = null;
        SYSTEM_FONT_MAP_LOCK = new Object();
        sSystemFallbackMap = Collections.emptyMap();
        EMPTY_AXES = new int[0];
        preloadFontFile("/system/fonts/Roboto-Regular.ttf");
        preloadFontFile("/system/fonts/RobotoStatic-Regular.ttf");
        String locale = SystemProperties.get("persist.sys.locale", "en-US");
        String script = ULocale.addLikelySubtags(ULocale.forLanguageTag(locale)).getScript();
        FontConfig config = SystemFonts.getSystemPreinstalledFontConfigFromLegacyXml();
        for (int i = 0; i < config.getFontFamilies().size(); i++) {
            FontConfig.FontFamily family = config.getFontFamilies().get(i);
            if (!family.getLocaleList().isEmpty()) {
                nativeRegisterLocaleList(family.getLocaleList().toLanguageTags());
            }
            boolean loadFamily = false;
            for (int j = 0; j < family.getLocaleList().size(); j++) {
                String fontScript = ULocale.addLikelySubtags(ULocale.forLocale(family.getLocaleList().get(j))).getScript();
                loadFamily = fontScript.equals(script);
                if (loadFamily) {
                    break;
                }
            }
            if (loadFamily) {
                for (int j2 = 0; j2 < family.getFontList().size(); j2++) {
                    preloadFontFile(family.getFontList().get(j2).getFile().getAbsolutePath());
                }
            }
        }
    }

    /* renamed from: android.graphics.Typeface$1 */
    class AnonymousClass1 extends HashMap<Integer, String> {
        AnonymousClass1() {
            put(10, "OpticalSizeXXS");
            put(13, "OpticalSizeM");
            put(16, "OpticalSizeXXL");
            put(22, "OpticalSize8XL");
        }
    }

    /* renamed from: android.graphics.Typeface$2 */
    class AnonymousClass2 extends ArrayList<String> {
        AnonymousClass2() {
            add("sans-serif-thin");
            add("sans-serif-extralight");
            add("sans-serif-light");
            add(Typeface.DEFAULT_FAMILY);
            add("sans-serif-medium");
            add("sans-serif-semibold");
            add("sans-serif-bold");
            add("sans-serif-extrabold");
            add("sans-serif-black");
        }
    }

    private static void initSansSerifTypefaceMap(String typefaceName, Typeface tf) {
        if (sSansSerifTypefaceName.contains(typefaceName)) {
            sSansSerifTypefaceMap.put(typefaceName, tf);
        }
        sSansSerifTypefaceMap.put("bold", defaultFromStyle(1));
        sSansSerifTypefaceMap.put(FontListParser.STYLE_ITALIC, defaultFromStyle(2));
        sSansSerifTypefaceMap.put("bold_italic", defaultFromStyle(3));
    }

    public static String getOpszNameFromMap(int textSize) {
        if (textSize <= 11) {
            return OPTICAL_SIZE_MAP.get(10);
        }
        if (textSize >= 21) {
            return OPTICAL_SIZE_MAP.get(22);
        }
        switch (textSize) {
            case 12:
            case 13:
            case 14:
                return OPTICAL_SIZE_MAP.get(13);
            case 15:
            case 16:
            case 17:
                return OPTICAL_SIZE_MAP.get(16);
            case 18:
            case 19:
            case 20:
                return OPTICAL_SIZE_MAP.get(22);
            default:
                return OPTICAL_SIZE_MAP.get(16);
        }
    }

    public static Typeface getVivoTypeface(int wght) {
        if (OPSZ_ENABLE && isDefaultFont) {
            int vivoSansWght = ((wght / 10) - 1) * 100;
            switch (vivoSansWght) {
                case 100:
                    return create("sans-serif-thin", 0);
                case 200:
                    return create("sans-serif-extralight", 0);
                case 300:
                    return create("sans-serif-light", 0);
                case 400:
                    return create(DEFAULT_FAMILY, 0);
                case 500:
                    return create("sans-serif-medium", 0);
                case 600:
                    return create("sans-serif-semibold", 0);
                case 700:
                    return create("sans-serif-bold", 0);
                case 800:
                    return create("sans-serif-extrabold", 0);
            }
        }
        return DEFAULT;
    }

    public void setName(String name) {
        this.mName = name;
    }

    public void debugString(CharSequence text) {
        debugString(text, null);
    }

    public void debugString(TextView view) {
        debugString(view.getIterableTextForAccessibility(), view);
    }

    public void debugString(CharSequence text, TextView view) {
        if (!CastLog.isSpecProc() || !CastLog.isSpecText(text)) {
            return;
        }
        List<android.graphics.fonts.FontFamily> families = getFallback();
        Font font = families.size() > 0 ? families.get(0).getFont(0) : null;
        if (font != null) {
            CastLog.d("VTF", tmpString() + ", " + font.tmpString() + " ctmTF: " + (view != null ? view.isCustomTypeface() : false) + " name:" + this.mName + ", <" + ((Object) text) + ">" + (view != null ? " " + view.tmpString() : ""));
            Iterator<android.graphics.fonts.FontFamily> it = families.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                android.graphics.fonts.FontFamily family = it.next();
                if (family.getLangTags() != null && family.getLangTags().contains("zh-Hans")) {
                    Font scFont = family.getFont(0);
                    if (scFont != null) {
                        CastLog.d("VTF", "SC: " + scFont.tmpString());
                    }
                }
            }
        }
        releaseNativeFamily(families);
    }

    public List<android.graphics.fonts.FontFamily> getFallback() {
        ArrayList<android.graphics.fonts.FontFamily> families = new ArrayList<>();
        int familySize = nativeGetFamilySize(this.native_instance);
        for (int i = 0; i < familySize; i++) {
            families.add(new android.graphics.fonts.FontFamily(nativeGetFamily(this.native_instance, i)));
        }
        return families;
    }

    private void releaseNativeFamily(List<android.graphics.fonts.FontFamily> families) {
        if (CastLog.isSpecProc()) {
            CastLog.d("VTF", tmpString() + "releaseNativeFamily!");
        }
        for (android.graphics.fonts.FontFamily family : families) {
            family.releaseNativeFamily();
        }
    }

    public boolean checkIfVivoSansSCVF() {
        List<android.graphics.fonts.FontFamily> families = getFallback();
        Font font = families.size() > 0 ? families.get(0).getFont(0) : null;
        if (font != null && font.getFile() != null) {
            if (font.getFile().getPath().contains(DEFAULT_SC_FONT)) {
                releaseNativeFamily(families);
                return true;
            }
            String language = Locale.getDefault().getLanguage();
            String country = Locale.getDefault().getCountry();
            if (font.getFile().getPath().contains(DEFAULT_FONT) && "CN".equals(country) && "zh".equals(language)) {
                releaseNativeFamily(families);
                return true;
            }
        }
        releaseNativeFamily(families);
        return false;
    }

    public String tmpString() {
        return "Typeface {" + Integer.toHexString(System.identityHashCode(this)) + " weight=" + this.mWeight + ", style=" + this.mStyle + " }";
    }

    private static void initFontFamily() {
        if (CastLog.IS_ORIGINAL_DEBUG) {
            return;
        }
        for (Map.Entry<String, Typeface> entry : sSystemFontMap.entrySet()) {
            initSansSerifTypefaceMap(entry.getKey(), entry.getValue());
            if (OPTICAL_SIZE_MAP.containsValue(entry.getKey())) {
                mFontFamilyMap.put(entry.getKey(), entry.getValue().getFallback().get(0));
                if (!sLowRamDevice) {
                    for (android.graphics.fonts.FontFamily fontFamily : entry.getValue().getFallback()) {
                        if (fontFamily.getLangTags() != null && fontFamily.getLangTags().equals(DEFAULT_SC_FAMILY_LANG)) {
                            mFontFamilyMap.put(entry.getKey() + "_CN", fontFamily);
                        }
                    }
                }
            } else if (DEFAULT_FAMILY.equals(entry.getKey())) {
                mCurrentFontFamily = entry.getValue().getFallback().get(0);
                mFontFamilyMap.put(DEFAULT_FAMILY, mCurrentFontFamily);
                for (android.graphics.fonts.FontFamily fontFamily2 : entry.getValue().getFallback()) {
                    if (fontFamily2.getLangTags() != null && fontFamily2.getLangTags().equals(DEFAULT_SC_FAMILY_LANG)) {
                        mCurrentSCFontFamily = fontFamily2;
                    } else if (fontFamily2.getLangTags() != null && fontFamily2.getLangTags().equals(DEFAULT_TW_FAMILY_LANG)) {
                        mCurrentTWFontFamily = fontFamily2;
                    } else if (fontFamily2.getLangTags() == null && isCJKFont(fontFamily2, 2)) {
                        mOriginSCFontfamily = fontFamily2;
                    } else if (fontFamily2.getLangTags() == null && isCJKFont(fontFamily2, 3)) {
                        mOriginTWFontfamily = fontFamily2;
                    }
                }
            } else if (ORIGIN_FAMILY.equals(entry.getKey())) {
                mOriginFontfamily = entry.getValue().getFallback().get(0);
            }
        }
    }

    private static boolean isCJKFont(android.graphics.fonts.FontFamily fontFamily, int ttcIndex) {
        if (fontFamily == null || fontFamily.getFont(0).getFile() == null || !fontFamily.getFont(0).getFile().getPath().toString().contains(ORIGIN_SC_FONT) || fontFamily.getFont(0).getTtcIndex() != ttcIndex) {
            return false;
        }
        return true;
    }

    private static void initTypeface() throws ErrnoException {
        if (CastLog.IS_ORIGINAL_DEBUG) {
            isDefaultFont = false;
            return;
        }
        String path = INITIAL_DEFAULT_FONT;
        try {
            path = Os.readlink(VIVO_FONT);
        } catch (ErrnoException e) {
            Log.d(TAG, "/data/vfonts/VivoFont.ttf font link has not been created!");
        }
        mLastFontPath = null;
        isDefaultFont = path.equals("/system/fonts/DroidSansFallbackBBK.ttf");
        int currentFontWeight = SystemProperties.getInt("persist.system.vivo.fontsize", 550);
        mLastWeightScale = (currentFontWeight * 1.0f) / 550.0f;
        sProcInit = ((double) mLastWeightScale) != 1.0d;
        if (CastLog.isSpecProc()) {
            CastLog.d("VTF", "Init with fontWeight: " + mLastWeightScale + " ,procInit = " + sProcInit + " ,default: " + isDefaultFont);
        }
    }

    private static ArrayList<Font> getFonts(android.graphics.fonts.FontFamily fontFamily) {
        ArrayList<Font> fonts = new ArrayList<>();
        for (int i = 0; i < fontFamily.getSize(); i++) {
            fonts.add(fontFamily.getFont(i));
        }
        return fonts;
    }

    private static void refreshTypefaceCaches() {
        synchronized (sWeightCacheLock) {
            for (int i = 0; i < sWeightTypefaceCache.size(); i++) {
                SparseArray<Typeface> array = sWeightTypefaceCache.valueAt(i);
                for (int j = 0; j < array.size(); j++) {
                    array.valueAt(j).debugString("wght");
                    refreshFontCollection(array.valueAt(j));
                }
            }
        }
        synchronized (sStyledCacheLock) {
            for (int i2 = 0; i2 < sStyledTypefaceCache.size(); i2++) {
                SparseArray<Typeface> array2 = sStyledTypefaceCache.valueAt(i2);
                for (int j2 = 0; j2 < array2.size(); j2++) {
                    array2.valueAt(j2).debugString("style");
                    refreshFontCollection(array2.valueAt(j2));
                }
            }
        }
    }

    public static void reloadVivoFont() {
        String str;
        StringBuilder sb;
        if (CastLog.IS_ORIGINAL_DEBUG) {
            return;
        }
        Trace.traceBegin(8L, "reloadVivoFont");
        String path = INITIAL_DEFAULT_FONT;
        try {
            try {
            } catch (ErrnoException ex) {
                ex.printStackTrace();
                Log.d(TAG, "/data/vfonts/VivoFont.ttf font link has not been created!");
                try {
                    updateFont(path);
                } catch (Exception e) {
                    e = e;
                    str = TAG;
                    sb = new StringBuilder();
                    Log.w(str, sb.append("reloadVivoFont: ").append(e).toString());
                    updateFont(INITIAL_DEFAULT_FONT);
                    sProcInit = false;
                    Trace.traceEnd(8L);
                }
            }
            try {
                updateFont(Os.readlink(VIVO_FONT));
            } catch (Exception e2) {
                e = e2;
                str = TAG;
                sb = new StringBuilder();
                Log.w(str, sb.append("reloadVivoFont: ").append(e).toString());
                updateFont(INITIAL_DEFAULT_FONT);
                sProcInit = false;
                Trace.traceEnd(8L);
            }
            sProcInit = false;
            Trace.traceEnd(8L);
        } catch (Throwable th) {
            try {
                updateFont(path);
            } catch (Exception e3) {
                Log.w(TAG, "reloadVivoFont: " + e3);
                updateFont(INITIAL_DEFAULT_FONT);
            }
            sProcInit = false;
            throw th;
        }
    }

    private static void updateFontWeight() {
        int currentFontWeight = SystemProperties.getInt("persist.system.vivo.fontsize", 550);
        float weightScale = (currentFontWeight * 1.0f) / 550.0f;
        if (OPSZ_ENABLE && isDefaultFont) {
            if (sProcInit || mLastWeightScale != weightScale) {
                for (Map.Entry<String, android.graphics.fonts.FontFamily> entry : mFontFamilyMap.entrySet()) {
                    android.graphics.fonts.FontFamily fontFamily = entry.getValue();
                    ArrayList<Font> fonts = getFonts(fontFamily);
                    ArrayList<Font> newFonts = new ArrayList<>();
                    Iterator<Font> it = fonts.iterator();
                    while (it.hasNext()) {
                        Font font = it.next();
                        newFonts.add(font.update(weightScale));
                    }
                    fontFamily.updateFonts(newFonts);
                    if (CastLog.isSpecLogAll()) {
                        CastLog.d("VTF", "updateWghtFamily: " + newFonts.get(0).tmpString());
                    }
                }
                ArrayList<Font> twFonts = getFonts(mCurrentTWFontFamily);
                ArrayList<Font> twNFonts = new ArrayList<>();
                Iterator<Font> it2 = twFonts.iterator();
                while (it2.hasNext()) {
                    Font font2 = it2.next();
                    twNFonts.add(font2.update(weightScale));
                }
                mCurrentTWFontFamily.updateFonts(twNFonts);
                if (sLowRamDevice) {
                    ArrayList<Font> scFonts = getFonts(mCurrentSCFontFamily);
                    ArrayList<Font> scNFonts = new ArrayList<>();
                    Iterator<Font> it3 = scFonts.iterator();
                    while (it3.hasNext()) {
                        Font font3 = it3.next();
                        scNFonts.add(font3.update(weightScale));
                    }
                    mCurrentSCFontFamily.updateFonts(scNFonts);
                }
                mLastWeightScale = weightScale;
            }
        }
    }

    private static ArrayList<Font> createFonts(String path, String familyName) {
        File file = new File(path);
        if (!file.exists()) {
            CastLog.d(TAG, path + " not exit,createFonts fail!");
            return null;
        }
        ArrayList<Font> fonts = new ArrayList<>();
        try {
            if (DEFAULT_FAMILY.equals(familyName)) {
                Font baseFont = new Font.Builder(file).setWeight(400).build();
                if (DEFAULT_FONT.equals(path) || DEFAULT_SC_FONT.equals(path) || DEFAULT_TC_FONT.equals(path)) {
                    for (int i = 1; i < 9; i++) {
                        String variationSettings = "'wght' " + (i * 100) + ",'opsz' 16";
                        Font font = new Font.Builder(baseFont).setWeight(i * 100).setFontVariationSettings(variationSettings).build();
                        fonts.add(font);
                    }
                } else {
                    fonts.add(baseFont);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fonts;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void updateFont(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.Typeface.updateFont(java.lang.String):void");
    }

    public static Typeface createFromRemote(String path, int weight) {
        synchronized (sRemoteCacheLock) {
            Typeface typeface = sRemoteTypefaceCache.get(path);
            if (typeface == null) {
                try {
                    typeface = createFromFile(path);
                    if (typeface == null) {
                        CastLog.w("VTF", path + " cannot create font!");
                        return DEFAULT;
                    }
                    sRemoteTypefaceCache.put(path, typeface);
                } catch (Exception e) {
                    CastLog.w("VTF", path + " not been found!");
                    return DEFAULT;
                }
            }
            return createWeightStyle(typeface, weight, false);
        }
    }

    public static void refreshFontCollection(Typeface t) {
        nativeRefreshFontCollection(t.native_instance);
    }

    public static SharedMemory getSystemFontMapSharedMemory() {
        Objects.requireNonNull(sSystemFontMapSharedMemory);
        return sSystemFontMapSharedMemory;
    }

    private static void setDefault(Typeface t) {
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            sDefaultTypeface = t;
            nativeSetDefault(t.native_instance);
        }
    }

    private static Typeface getDefault() {
        Typeface typeface;
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            typeface = sDefaultTypeface;
        }
        return typeface;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public int getStyle() {
        return this.mStyle;
    }

    public final boolean isBold() {
        return (this.mStyle & 1) != 0;
    }

    public final boolean isItalic() {
        return (this.mStyle & 2) != 0;
    }

    public final String getSystemFontFamilyName() {
        return this.mSystemFontFamilyName;
    }

    private static boolean hasFontFamily(String familyName) {
        boolean zContainsKey;
        Objects.requireNonNull(familyName, "familyName cannot be null");
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            zContainsKey = sSystemFontMap.containsKey(familyName);
        }
        return zContainsKey;
    }

    public static Typeface createFromResources(FontResourcesParser.FamilyResourceEntry entry, AssetManager mgr, String path) {
        Typeface typeface;
        if (entry instanceof FontResourcesParser.ProviderResourceEntry) {
            FontResourcesParser.ProviderResourceEntry providerEntry = (FontResourcesParser.ProviderResourceEntry) entry;
            String systemFontFamilyName = providerEntry.getSystemFontFamilyName();
            if (systemFontFamilyName != null && hasFontFamily(systemFontFamilyName)) {
                return create(systemFontFamilyName, 0);
            }
            List<List<String>> givenCerts = providerEntry.getCerts();
            List<List<byte[]>> certs = new ArrayList<>();
            if (givenCerts != null) {
                for (int i = 0; i < givenCerts.size(); i++) {
                    List<String> certSet = givenCerts.get(i);
                    List<byte[]> byteArraySet = new ArrayList<>();
                    for (int j = 0; j < certSet.size(); j++) {
                        byteArraySet.add(Base64.decode(certSet.get(j), 0));
                    }
                    certs.add(byteArraySet);
                }
            }
            FontRequest request = new FontRequest(providerEntry.getAuthority(), providerEntry.getPackage(), providerEntry.getQuery(), certs);
            Typeface typeface2 = FontsContract.getFontSync(request);
            return typeface2 == null ? DEFAULT : typeface2;
        }
        Typeface typeface3 = findFromCache(mgr, path);
        if (typeface3 != null) {
            return typeface3;
        }
        FontResourcesParser.FontFamilyFilesResourceEntry filesEntry = (FontResourcesParser.FontFamilyFilesResourceEntry) entry;
        FontFamily.Builder familyBuilder = null;
        try {
            for (FontResourcesParser.FontFileResourceEntry fontFile : filesEntry.getEntries()) {
                Font.Builder fontBuilder = new Font.Builder(mgr, fontFile.getFileName(), false, -1).setTtcIndex(fontFile.getTtcIndex()).setFontVariationSettings(fontFile.getVariationSettings());
                if (fontFile.getWeight() != -1) {
                    fontBuilder.setWeight(fontFile.getWeight());
                }
                if (fontFile.getItalic() != -1) {
                    int i2 = 1;
                    if (fontFile.getItalic() != 1) {
                        i2 = 0;
                    }
                    fontBuilder.setSlant(i2);
                }
                if (familyBuilder == null) {
                    familyBuilder = new FontFamily.Builder(fontBuilder.build());
                } else {
                    familyBuilder.addFont(fontBuilder.build());
                }
            }
        } catch (IOException e) {
            typeface = DEFAULT;
        } catch (IllegalArgumentException e2) {
            return null;
        }
        if (familyBuilder == null) {
            return DEFAULT;
        }
        android.graphics.fonts.FontFamily family = familyBuilder.build();
        FontStyle normal = new FontStyle(400, 0);
        Font bestFont = family.getFont(0);
        int bestScore = normal.getMatchScore(bestFont.getStyle());
        for (int i3 = 1; i3 < family.getSize(); i3++) {
            Font candidate = family.getFont(i3);
            int score = normal.getMatchScore(candidate.getStyle());
            if (score < bestScore) {
                bestFont = candidate;
                bestScore = score;
            }
        }
        typeface = new CustomFallbackBuilder(family).setStyle(bestFont.getStyle()).build();
        synchronized (sDynamicCacheLock) {
            String key = Builder.createAssetUid(mgr, path, 0, null, -1, -1, DEFAULT_FAMILY);
            sDynamicTypefaceCache.put(key, typeface);
        }
        return typeface;
    }

    public static Typeface findFromCache(AssetManager mgr, String path) {
        synchronized (sDynamicCacheLock) {
            String key = Builder.createAssetUid(mgr, path, 0, null, -1, -1, DEFAULT_FAMILY);
            Typeface typeface = sDynamicTypefaceCache.get(key);
            if (typeface != null) {
                return typeface;
            }
            return null;
        }
    }

    public static final class Builder {
        public static final int BOLD_WEIGHT = 700;
        public static final int NORMAL_WEIGHT = 400;
        private final AssetManager mAssetManager;
        private String mFallbackFamilyName;
        private final Font.Builder mFontBuilder;
        private int mItalic;
        private final String mPath;
        private int mWeight;

        public Builder(File path) {
            this.mWeight = -1;
            this.mItalic = -1;
            this.mFontBuilder = new Font.Builder(path);
            this.mAssetManager = null;
            this.mPath = null;
        }

        public Builder(FileDescriptor fd) {
            Font.Builder builder;
            this.mWeight = -1;
            this.mItalic = -1;
            try {
                builder = new Font.Builder(ParcelFileDescriptor.dup(fd));
            } catch (IOException e) {
                builder = null;
            }
            this.mFontBuilder = builder;
            this.mAssetManager = null;
            this.mPath = null;
        }

        public Builder(String path) {
            this.mWeight = -1;
            this.mItalic = -1;
            this.mFontBuilder = new Font.Builder(new File(path));
            this.mAssetManager = null;
            this.mPath = null;
        }

        public Builder(AssetManager assetManager, String path) {
            this(assetManager, path, true, 0);
        }

        public Builder(AssetManager assetManager, String path, boolean isAsset, int cookie) {
            this.mWeight = -1;
            this.mItalic = -1;
            this.mFontBuilder = new Font.Builder(assetManager, path, isAsset, cookie);
            this.mAssetManager = assetManager;
            this.mPath = path;
        }

        public Builder setWeight(int weight) {
            this.mWeight = weight;
            this.mFontBuilder.setWeight(weight);
            return this;
        }

        public Builder setItalic(boolean z) {
            this.mItalic = z ? 1 : 0;
            this.mFontBuilder.setSlant(this.mItalic);
            return this;
        }

        public Builder setTtcIndex(int ttcIndex) {
            this.mFontBuilder.setTtcIndex(ttcIndex);
            return this;
        }

        public Builder setFontVariationSettings(String variationSettings) {
            this.mFontBuilder.setFontVariationSettings(variationSettings);
            return this;
        }

        public Builder setFontVariationSettings(FontVariationAxis[] axes) {
            this.mFontBuilder.setFontVariationSettings(axes);
            return this;
        }

        public Builder setFallback(String familyName) {
            this.mFallbackFamilyName = familyName;
            return this;
        }

        public static String createAssetUid(AssetManager mgr, String path, int ttcIndex, FontVariationAxis[] axes, int weight, int italic, String fallback) {
            SparseArray<String> pkgs = mgr.getAssignedPackageIdentifiers();
            StringBuilder builder = new StringBuilder();
            int size = pkgs.size();
            for (int i = 0; i < size; i++) {
                builder.append(pkgs.valueAt(i));
                builder.append(NativeLibraryHelper.CLEAR_ABI_OVERRIDE);
            }
            builder.append(path);
            builder.append(NativeLibraryHelper.CLEAR_ABI_OVERRIDE);
            builder.append(Integer.toString(ttcIndex));
            builder.append(NativeLibraryHelper.CLEAR_ABI_OVERRIDE);
            builder.append(Integer.toString(weight));
            builder.append(NativeLibraryHelper.CLEAR_ABI_OVERRIDE);
            builder.append(Integer.toString(italic));
            builder.append("--");
            builder.append(fallback);
            builder.append("--");
            if (axes != null) {
                for (FontVariationAxis axis : axes) {
                    builder.append(axis.getTag());
                    builder.append(NativeLibraryHelper.CLEAR_ABI_OVERRIDE);
                    builder.append(Float.toString(axis.getStyleValue()));
                }
            }
            return builder.toString();
        }

        private Typeface resolveFallbackTypeface() {
            if (this.mFallbackFamilyName == null) {
                return null;
            }
            Typeface base = Typeface.getSystemDefaultTypeface(this.mFallbackFamilyName);
            if (this.mWeight == -1 && this.mItalic == -1) {
                return base;
            }
            int weight = this.mWeight == -1 ? base.mWeight : this.mWeight;
            boolean z = false;
            if (this.mItalic != -1 ? this.mItalic == 1 : (base.mStyle & 2) != 0) {
                z = true;
            }
            boolean italic = z;
            return Typeface.createWeightStyle(base, weight, italic);
        }

        public Typeface build() {
            String key;
            if (this.mFontBuilder == null) {
                return resolveFallbackTypeface();
            }
            try {
                Font font = this.mFontBuilder.build();
                if (this.mAssetManager == null) {
                    key = null;
                } else {
                    key = createAssetUid(this.mAssetManager, this.mPath, font.getTtcIndex(), font.getAxes(), this.mWeight, this.mItalic, this.mFallbackFamilyName == null ? Typeface.DEFAULT_FAMILY : this.mFallbackFamilyName);
                }
                if (key != null) {
                    synchronized (Typeface.sDynamicCacheLock) {
                        Typeface typeface = (Typeface) Typeface.sDynamicTypefaceCache.get(key);
                        if (typeface != null) {
                            return typeface;
                        }
                    }
                }
                android.graphics.fonts.FontFamily family = new FontFamily.Builder(font).build();
                int weight = this.mWeight == -1 ? font.getStyle().getWeight() : this.mWeight;
                int slant = this.mItalic == -1 ? font.getStyle().getSlant() : this.mItalic;
                CustomFallbackBuilder builder = new CustomFallbackBuilder(family).setStyle(new FontStyle(weight, slant));
                if (this.mFallbackFamilyName != null) {
                    builder.setSystemFallback(this.mFallbackFamilyName);
                }
                Typeface typeface2 = builder.build();
                if (key != null) {
                    synchronized (Typeface.sDynamicCacheLock) {
                        Typeface.sDynamicTypefaceCache.put(key, typeface2);
                    }
                }
                return typeface2;
            } catch (IOException | IllegalArgumentException e) {
                return resolveFallbackTypeface();
            }
        }
    }

    public static final class CustomFallbackBuilder {
        private static final int MAX_CUSTOM_FALLBACK = 64;
        private FontStyle mStyle;
        private final ArrayList<android.graphics.fonts.FontFamily> mFamilies = new ArrayList<>();
        private String mFallbackName = null;

        public static int getMaxCustomFallbackCount() {
            return 64;
        }

        public CustomFallbackBuilder(android.graphics.fonts.FontFamily family) {
            Preconditions.checkNotNull(family);
            this.mFamilies.add(family);
        }

        public CustomFallbackBuilder setSystemFallback(String familyName) {
            Preconditions.checkNotNull(familyName);
            this.mFallbackName = familyName;
            return this;
        }

        public CustomFallbackBuilder setStyle(FontStyle style) {
            this.mStyle = style;
            return this;
        }

        public CustomFallbackBuilder addCustomFallback(android.graphics.fonts.FontFamily family) {
            Preconditions.checkNotNull(family);
            Preconditions.checkArgument(this.mFamilies.size() < getMaxCustomFallbackCount(), "Custom fallback limit exceeded(%d)", Integer.valueOf(getMaxCustomFallbackCount()));
            this.mFamilies.add(family);
            return this;
        }

        public Typeface build() {
            int userFallbackSize = this.mFamilies.size();
            Typeface fallbackTypeface = Typeface.getSystemDefaultTypeface(this.mFallbackName);
            long[] ptrArray = new long[userFallbackSize];
            for (int i = 0; i < userFallbackSize; i++) {
                ptrArray[i] = this.mFamilies.get(i).getNativePtr();
            }
            int weight = this.mStyle == null ? 400 : this.mStyle.getWeight();
            int italic = (this.mStyle == null || this.mStyle.getSlant() == 0) ? 0 : 1;
            return new Typeface(Typeface.nativeCreateFromArray(ptrArray, fallbackTypeface.native_instance, weight, italic), null);
        }
    }

    public static Typeface create(String familyName, int style) {
        return create(getSystemDefaultTypeface(familyName), style);
    }

    public static Typeface create(Typeface family, int style) {
        if ((style & (-4)) != 0) {
            style = 0;
        }
        if (family == null) {
            family = getDefault();
        }
        if (family.mStyle == style) {
            return family;
        }
        long ni = family.native_instance;
        synchronized (sStyledCacheLock) {
            SparseArray<Typeface> styles = sStyledTypefaceCache.get(ni);
            if (styles == null) {
                styles = new SparseArray<>(4);
                sStyledTypefaceCache.put(ni, styles);
            } else {
                Typeface typeface = styles.get(style);
                if (typeface != null) {
                    return typeface;
                }
            }
            Typeface typeface2 = new Typeface(nativeCreateFromTypeface(ni, style), family.getSystemFontFamilyName());
            styles.put(style, typeface2);
            return typeface2;
        }
    }

    public static Typeface create(Typeface family, int weight, boolean italic) {
        Preconditions.checkArgumentInRange(weight, 0, 1000, "weight");
        if (family == null) {
            family = getDefault();
        }
        return createWeightStyle(family, weight, italic);
    }

    public static Typeface createWeightStyle(Typeface typeface, int i, boolean z) {
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (sWeightCacheLock) {
            SparseArray<Typeface> sparseArray = sWeightTypefaceCache.get(typeface.native_instance);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>(4);
                sWeightTypefaceCache.put(typeface.native_instance, sparseArray);
            } else {
                Typeface typeface2 = sparseArray.get(i2);
                if (typeface2 != null) {
                    return typeface2;
                }
            }
            Typeface typeface3 = new Typeface(nativeCreateFromTypefaceWithExactStyle(typeface.native_instance, i, z), typeface.getSystemFontFamilyName());
            sparseArray.put(i2, typeface3);
            return typeface3;
        }
    }

    public static Typeface createFromTypefaceWithVariation(Typeface family, List<FontVariationAxis> axes) {
        Typeface base = family == null ? DEFAULT : family;
        Typeface typeface = new Typeface(nativeCreateFromTypefaceWithVariation(base.native_instance, axes), base.getSystemFontFamilyName());
        return typeface;
    }

    public static Typeface defaultFromStyle(int style) {
        Typeface typeface;
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            typeface = sDefaults[style];
        }
        return typeface;
    }

    public static Typeface createFromAsset(AssetManager mgr, String path) throws IOException {
        Preconditions.checkNotNull(path);
        Preconditions.checkNotNull(mgr);
        Typeface typeface = new Builder(mgr, path).build();
        if (typeface != null) {
            return typeface;
        }
        try {
            InputStream inputStream = mgr.open(path);
            if (inputStream != null) {
                inputStream.close();
            }
            return DEFAULT;
        } catch (IOException e) {
            throw new RuntimeException("Font asset not found " + path);
        }
    }

    private static String createProviderUid(String authority, String query) {
        return "provider:" + authority + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + query;
    }

    public static Typeface createFromFile(File file) {
        Typeface typeface = new Builder(file).build();
        if (typeface != null) {
            return typeface;
        }
        if (!file.exists()) {
            throw new RuntimeException("Font asset not found " + file.getAbsolutePath());
        }
        return DEFAULT;
    }

    public static Typeface createFromFile(String path) {
        Preconditions.checkNotNull(path);
        return createFromFile(new File(path));
    }

    @Deprecated
    private static Typeface createFromFamilies(FontFamily[] families) {
        long[] ptrArray = new long[families.length];
        for (int i = 0; i < families.length; i++) {
            ptrArray[i] = families[i].mNativePtr;
        }
        return new Typeface(nativeCreateFromArray(ptrArray, 0L, -1, -1), null);
    }

    private static Typeface createFromFamilies(String familyName, android.graphics.fonts.FontFamily[] families) {
        long[] ptrArray = new long[families.length];
        for (int i = 0; i < families.length; i++) {
            ptrArray[i] = families[i].getNativePtr();
        }
        return new Typeface(nativeCreateFromArray(ptrArray, 0L, -1, -1), familyName);
    }

    @Deprecated
    private static Typeface createFromFamiliesWithDefault(FontFamily[] families, int weight, int italic) {
        return createFromFamiliesWithDefault(families, DEFAULT_FAMILY, weight, italic);
    }

    @Deprecated
    private static Typeface createFromFamiliesWithDefault(FontFamily[] families, String fallbackName, int weight, int italic) {
        Typeface fallbackTypeface = getSystemDefaultTypeface(fallbackName);
        long[] ptrArray = new long[families.length];
        for (int i = 0; i < families.length; i++) {
            ptrArray[i] = families[i].mNativePtr;
        }
        return new Typeface(nativeCreateFromArray(ptrArray, fallbackTypeface.native_instance, weight, italic), null);
    }

    private Typeface(long ni) {
        this(ni, null);
    }

    private Typeface(long ni, String systemFontFamilyName) {
        if (ni == 0) {
            throw new RuntimeException("native typeface cannot be made");
        }
        this.native_instance = ni;
        this.mCleaner = sRegistry.registerNativeAllocation(this, this.native_instance);
        this.mStyle = nativeGetStyle(ni);
        this.mWeight = nativeGetWeight(ni);
        this.mSystemFontFamilyName = systemFontFamilyName;
    }

    public void releaseNativeObjectForTest() {
        this.mCleaner.run();
    }

    public static Typeface getSystemDefaultTypeface(String familyName) {
        Typeface tf = sSystemFontMap.get(familyName);
        return tf == null ? DEFAULT : tf;
    }

    public static void initSystemDefaultTypefaces(Map<String, android.graphics.fonts.FontFamily[]> fallbacks, List<FontConfig.Alias> aliases, Map<String, Typeface> outSystemFontMap) {
        Typeface base;
        for (Map.Entry<String, android.graphics.fonts.FontFamily[]> entry : fallbacks.entrySet()) {
            outSystemFontMap.put(entry.getKey(), createFromFamilies(entry.getKey(), entry.getValue()));
        }
        for (int i = 0; i < aliases.size(); i++) {
            FontConfig.Alias alias = aliases.get(i);
            if (!outSystemFontMap.containsKey(alias.getName()) && (base = outSystemFontMap.get(alias.getOriginal())) != null) {
                int weight = alias.getWeight();
                Typeface newFace = weight == 400 ? base : new Typeface(nativeCreateWeightAlias(base.native_instance, weight), alias.getName());
                outSystemFontMap.put(alias.getName(), newFace);
            }
        }
    }

    private static void registerGenericFamilyNative(String familyName, Typeface typeface) {
        if (typeface != null) {
            nativeRegisterGenericFamily(familyName, typeface.native_instance);
        }
    }

    public static SharedMemory serializeFontMap(Map<String, Typeface> fontMap) throws IOException, ErrnoException {
        long[] nativePtrs = new long[fontMap.size()];
        ByteArrayOutputStream namesBytes = new ByteArrayOutputStream();
        int i = 0;
        for (Map.Entry<String, Typeface> entry : fontMap.entrySet()) {
            nativePtrs[i] = entry.getValue().native_instance;
            writeString(namesBytes, entry.getKey());
            i++;
        }
        int typefacesBytesCount = nativeWriteTypefaces(null, 4, nativePtrs);
        SharedMemory sharedMemory = SharedMemory.create("fontMap", typefacesBytesCount + 4 + namesBytes.size());
        ByteBuffer writableBuffer = sharedMemory.mapReadWrite().order(ByteOrder.BIG_ENDIAN);
        try {
            writableBuffer.putInt(typefacesBytesCount);
            int writtenBytesCount = nativeWriteTypefaces(writableBuffer, writableBuffer.position(), nativePtrs);
            if (writtenBytesCount != typefacesBytesCount) {
                throw new IOException(String.format("Unexpected bytes written: %d, expected: %d", Integer.valueOf(writtenBytesCount), Integer.valueOf(typefacesBytesCount)));
            }
            writableBuffer.position(writableBuffer.position() + writtenBytesCount);
            writableBuffer.put(namesBytes.toByteArray());
            SharedMemory.unmap(writableBuffer);
            sharedMemory.setProtect(OsConstants.PROT_READ);
            return sharedMemory;
        } catch (Throwable th) {
            SharedMemory.unmap(writableBuffer);
            throw th;
        }
    }

    public static long[] deserializeFontMap(ByteBuffer buffer, Map<String, Typeface> out) throws IOException {
        int typefacesBytesCount = buffer.getInt();
        long[] nativePtrs = nativeReadTypefaces(buffer, buffer.position());
        if (nativePtrs == null) {
            throw new IOException("Could not read typefaces");
        }
        out.clear();
        buffer.position(buffer.position() + typefacesBytesCount);
        for (long nativePtr : nativePtrs) {
            String name = readString(buffer);
            out.put(name, new Typeface(nativePtr, name));
        }
        return nativePtrs;
    }

    private static String readString(ByteBuffer buffer) {
        int length = buffer.getInt();
        byte[] bytes = new byte[length];
        buffer.get(bytes);
        return new String(bytes);
    }

    private static void writeString(ByteArrayOutputStream bos, String value) throws IOException {
        byte[] bytes = value.getBytes();
        writeInt(bos, bytes.length);
        bos.write(bytes);
    }

    private static void writeInt(ByteArrayOutputStream bos, int value) {
        bos.write((value >> 24) & 255);
        bos.write((value >> 16) & 255);
        bos.write((value >> 8) & 255);
        bos.write(value & 255);
    }

    public static Map<String, Typeface> getSystemFontMap() {
        Map<String, Typeface> map;
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            map = sSystemFontMap;
        }
        return map;
    }

    public static void setSystemFontMap(SharedMemory sharedMemory) throws IOException, ErrnoException {
        if (sSystemFontMapBuffer != null) {
            if (sharedMemory == null || sharedMemory == sSystemFontMapSharedMemory) {
                return;
            } else {
                throw new UnsupportedOperationException("Once set, buffer-based system font map cannot be updated");
            }
        }
        sSystemFontMapSharedMemory = sharedMemory;
        Trace.traceBegin(2L, "setSystemFontMap");
        try {
            if (sharedMemory == null) {
                loadPreinstalledSystemFontMap();
                return;
            }
            sSystemFontMapBuffer = sharedMemory.mapReadOnly().order(ByteOrder.BIG_ENDIAN);
            Map<String, Typeface> systemFontMap = new ArrayMap<>();
            long[] nativePtrs = deserializeFontMap(sSystemFontMapBuffer, systemFontMap);
            for (long ptr : nativePtrs) {
                nativeAddFontCollections(ptr);
            }
            setSystemFontMap(systemFontMap);
        } finally {
            Trace.traceEnd(2L);
        }
    }

    public static void setSystemFontMap(Map<String, Typeface> systemFontMap) throws ErrnoException {
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            sSystemFontMap.clear();
            sSystemFontMap.putAll(systemFontMap);
            if (sSystemFontMap.containsKey(DEFAULT_FAMILY)) {
                setDefault(sSystemFontMap.get(DEFAULT_FAMILY));
            }
            nativeForceSetStaticFinalField("DEFAULT", create(sDefaultTypeface, 0));
            nativeForceSetStaticFinalField("DEFAULT_BOLD", create(sDefaultTypeface, 1));
            nativeForceSetStaticFinalField("SANS_SERIF", create(DEFAULT_FAMILY, 0));
            nativeForceSetStaticFinalField("SERIF", create("serif", 0));
            nativeForceSetStaticFinalField("MONOSPACE", create("monospace", 0));
            sDefaults = new Typeface[]{DEFAULT, DEFAULT_BOLD, create((String) null, 2), create((String) null, 3)};
            String[] genericFamilies = {"serif", DEFAULT_FAMILY, "cursive", "fantasy", "monospace", "system-ui"};
            for (String genericFamily : genericFamilies) {
                registerGenericFamilyNative(genericFamily, systemFontMap.get(genericFamily));
            }
        }
        initTypeface();
        initFontFamily();
        if (ActivityThread.isSystem()) {
            reloadVivoFont();
        } else if (CastLog.isSpecProc()) {
            for (Map.Entry<String, Typeface> entry : sSystemFontMap.entrySet()) {
                entry.getValue().setName(entry.getKey());
            }
        }
    }

    public static Pair<List<Typeface>, List<Typeface>> changeDefaultFontForTest(List<Typeface> defaults, List<Typeface> genericFamilies) {
        Pair<List<Typeface>, List<Typeface>> pair;
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            List<Typeface> oldDefaults = Arrays.asList(sDefaults);
            sDefaults = (Typeface[]) defaults.toArray(new Typeface[4]);
            setDefault(defaults.get(0));
            ArrayList<Typeface> oldGenerics = new ArrayList<>();
            oldGenerics.add(sSystemFontMap.get(DEFAULT_FAMILY));
            sSystemFontMap.put(DEFAULT_FAMILY, genericFamilies.get(0));
            oldGenerics.add(sSystemFontMap.get("serif"));
            sSystemFontMap.put("serif", genericFamilies.get(1));
            oldGenerics.add(sSystemFontMap.get("monospace"));
            sSystemFontMap.put("monospace", genericFamilies.get(2));
            pair = new Pair<>(oldDefaults, oldGenerics);
        }
        return pair;
    }

    private static void preloadFontFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            Log.i(TAG, "Preloading " + file.getAbsolutePath());
            nativeWarmUpCache(filePath);
        }
    }

    public static void destroySystemFontMap() {
        synchronized (SYSTEM_FONT_MAP_LOCK) {
            for (Typeface typeface : sSystemFontMap.values()) {
                typeface.releaseNativeObjectForTest();
            }
            sSystemFontMap.clear();
            if (sSystemFontMapBuffer != null) {
                SharedMemory.unmap(sSystemFontMapBuffer);
            }
            sSystemFontMapBuffer = null;
            sSystemFontMapSharedMemory = null;
            synchronized (sStyledCacheLock) {
                destroyTypefaceCacheLocked(sStyledTypefaceCache);
            }
            synchronized (sWeightCacheLock) {
                destroyTypefaceCacheLocked(sWeightTypefaceCache);
            }
        }
    }

    private static void destroyTypefaceCacheLocked(LongSparseArray<SparseArray<Typeface>> cache) {
        for (int i = 0; i < cache.size(); i++) {
            SparseArray<Typeface> array = cache.valueAt(i);
            for (int j = 0; j < array.size(); j++) {
                array.valueAt(j).releaseNativeObjectForTest();
            }
        }
        cache.clear();
    }

    public static void loadPreinstalledSystemFontMap() {
        FontConfig fontConfig = SystemFonts.getSystemPreinstalledFontConfig();
        Map<String, android.graphics.fonts.FontFamily[]> fallback = SystemFonts.buildSystemFallback(fontConfig);
        Map<String, Typeface> typefaceMap = SystemFonts.buildSystemTypefaces(fontConfig, fallback);
        setSystemFontMap(typefaceMap);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Typeface typeface = (Typeface) o;
        if (this.mStyle == typeface.mStyle && this.native_instance == typeface.native_instance) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int result = (17 * 31) + ((int) (this.native_instance ^ (this.native_instance >>> 32)));
        return (result * 31) + this.mStyle;
    }

    public boolean isSupportedAxes(int axis) {
        synchronized (this) {
            if (this.mSupportedAxes == null) {
                this.mSupportedAxes = nativeGetSupportedAxes(this.native_instance);
                if (this.mSupportedAxes == null) {
                    this.mSupportedAxes = EMPTY_AXES;
                }
            }
        }
        return Arrays.binarySearch(this.mSupportedAxes, axis) >= 0;
    }
}
