package android.content.res;

import android.app.ResourcesManager;
import android.app.blob.XmlTags;
import android.content.pm.ActivityInfo;
import android.content.res.XmlBlock;
import android.content.res.loader.ResourcesLoader;
import android.os.FtBuild;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import com.android.internal.content.om.OverlayConfig;
import com.vivo.common.utils.VLog;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AssetManager implements AutoCloseable {
    public static final int ACCESS_BUFFER = 3;
    public static final int ACCESS_RANDOM = 1;
    public static final int ACCESS_STREAMING = 2;
    public static final int ACCESS_UNKNOWN = 0;
    public static final int COOKIE_UNKNOWN = -1;
    private static final boolean DEBUG_REFS = false;
    private static final String FRAMEWORK_APK_PATH = "/system/framework/framework-res.apk";
    private static final String MEDIATEK_APK_PATH = "/system_ext/app/mediatek-res/mediatek-res.apk";
    private static final String TAG = "AssetManager";
    private static final String VIVO_APK_PATH = "/system/framework/vivo-res.apk";
    private static ArraySet<ApkAssets> sSystemApkAssetsSet;
    private ApkAssets[] mApkAssets;
    private ResourcesLoader[] mLoaders;
    private ApkAssets[] mNoRroApkAssets;
    private int mNumRefs;
    private long mObject;
    private final long[] mOffsets;
    private boolean mOpen;
    private HashMap<Long, RuntimeException> mRefStacks;
    private final TypedValue mValue;
    private static final Object sSync = new Object();
    private static final ApkAssets[] sEmptyApkAssets = new ApkAssets[0];
    static AssetManager sSystem = null;
    private static ApkAssets[] sSystemApkAssets = new ApkAssets[0];
    private static ApkAssets[] sSystemRroApkAssets = new ApkAssets[0];
    private static HashMap<String, Integer> sSystemRroApkIndexMap = new HashMap<>();

    /* synthetic */ AssetManager(boolean z, AssetManagerIA assetManagerIA) {
        this(z);
    }

    public static native String getAssetAllocations();

    public static native int getGlobalAssetCount();

    public static native int getGlobalAssetManagerCount();

    private static native void nativeApplyStyle(long j, long j2, int i, int i2, long j3, int[] iArr, long j4, long j5);

    public static native void nativeAssetDestroy(long j);

    public static native long nativeAssetGetLength(long j);

    public static native long nativeAssetGetRemainingLength(long j);

    public static native int nativeAssetRead(long j, byte[] bArr, int i, int i2);

    public static native int nativeAssetReadChar(long j);

    public static native long nativeAssetSeek(long j, long j2, int i);

    private static native int[] nativeAttributeResolutionStack(long j, long j2, int i, int i2, int i3);

    private static native boolean nativeContainsAllocatedTable(long j);

    private static native long nativeCreate();

    private static native void nativeDestroy(long j);

    private static native SparseArray<String> nativeGetAssignedPackageIdentifiers(long j, boolean z, boolean z2);

    private static native String nativeGetLastResourceResolution(long j);

    private static native String[] nativeGetLocales(long j, boolean z);

    private static native Map nativeGetOverlayableMap(long j, String str);

    private static native String nativeGetOverlayablesToString(long j, String str);

    private static native int nativeGetParentThemeIdentifier(long j, int i);

    private static native int nativeGetResourceArray(long j, int i, int[] iArr);

    private static native int nativeGetResourceArraySize(long j, int i);

    private static native int nativeGetResourceBagValue(long j, int i, int i2, TypedValue typedValue);

    private static native String nativeGetResourceEntryName(long j, int i);

    private static native int nativeGetResourceIdentifier(long j, String str, String str2, String str3);

    private static native int[] nativeGetResourceIntArray(long j, int i);

    private static native String nativeGetResourceName(long j, int i);

    private static native String nativeGetResourcePackageName(long j, int i);

    private static native String[] nativeGetResourceStringArray(long j, int i);

    private static native int[] nativeGetResourceStringArrayInfo(long j, int i);

    private static native String nativeGetResourceTypeName(long j, int i);

    private static native int nativeGetResourceValue(long j, int i, short s, TypedValue typedValue, boolean z);

    private static native Configuration[] nativeGetSizeAndUiModeConfigurations(long j);

    private static native Configuration[] nativeGetSizeConfigurations(long j);

    private static native int[] nativeGetStyleAttributes(long j, int i);

    private static native long nativeGetThemeFreeFunction();

    private static native String[] nativeList(long j, String str) throws IOException;

    private static native long nativeOpenAsset(long j, String str, int i);

    private static native ParcelFileDescriptor nativeOpenAssetFd(long j, String str, long[] jArr) throws IOException;

    private static native long nativeOpenNonAsset(long j, int i, String str, int i2);

    private static native ParcelFileDescriptor nativeOpenNonAssetFd(long j, int i, String str, long[] jArr) throws IOException;

    private static native long nativeOpenXmlAsset(long j, int i, String str);

    private static native long nativeOpenXmlAssetFd(long j, int i, FileDescriptor fileDescriptor);

    private static native boolean nativeResolveAttrs(long j, long j2, int i, int i2, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4);

    private static native boolean nativeRetrieveAttributes(long j, long j2, int[] iArr, int[] iArr2, int[] iArr3);

    public static native void nativeSetApkAssets(long j, ApkAssets[] apkAssetsArr, boolean z, boolean z2);

    private static native void nativeSetConfiguration(long j, int i, int i2, String str, String[] strArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z);

    private static native void nativeSetResourceResolutionLoggingEnabled(long j, boolean z);

    private static native void nativeThemeApplyStyle(long j, long j2, int i, boolean z);

    private static native void nativeThemeCopy(long j, long j2, long j3, long j4);

    private static native long nativeThemeCreate(long j);

    private static native void nativeThemeDump(long j, long j2, int i, String str, String str2);

    private static native int nativeThemeGetAttributeValue(long j, long j2, int i, TypedValue typedValue, boolean z);

    static native int nativeThemeGetChangingConfigurations(long j);

    private static native void nativeThemeRebase(long j, long j2, int[] iArr, boolean[] zArr, int i);

    public static class Builder {
        private ArrayList<ApkAssets> mUserApkAssets = new ArrayList<>();
        private ArrayList<ResourcesLoader> mLoaders = new ArrayList<>();
        private boolean mNoInit = false;

        public Builder addApkAssets(ApkAssets apkAssets) {
            this.mUserApkAssets.add(apkAssets);
            return this;
        }

        public Builder addLoader(ResourcesLoader loader) {
            this.mLoaders.add(loader);
            return this;
        }

        public Builder setNoInit() {
            this.mNoInit = true;
            return this;
        }

        public AssetManager build() {
            ApkAssets[] systemApkAssets = AssetManager.getSystem().getNoRroApkAssets();
            ArrayList<ApkAssets> loaderApkAssets = new ArrayList<>();
            ArraySet<ApkAssets> uniqueLoaderApkAssets = new ArraySet<>();
            int i = this.mLoaders.size();
            while (true) {
                i--;
                if (i < 0) {
                    break;
                }
                List<ApkAssets> currentLoaderApkAssets = this.mLoaders.get(i).getApkAssets();
                for (int j = currentLoaderApkAssets.size() - 1; j >= 0; j--) {
                    ApkAssets apkAssets = currentLoaderApkAssets.get(j);
                    if (uniqueLoaderApkAssets.add(apkAssets)) {
                        loaderApkAssets.add(0, apkAssets);
                    }
                }
            }
            int i2 = systemApkAssets.length;
            int totalApkAssetCount = i2 + this.mUserApkAssets.size() + loaderApkAssets.size();
            ApkAssets[] apkAssets2 = new ApkAssets[totalApkAssetCount];
            System.arraycopy(systemApkAssets, 0, apkAssets2, 0, systemApkAssets.length);
            int n = this.mUserApkAssets.size();
            for (int i3 = 0; i3 < n; i3++) {
                apkAssets2[systemApkAssets.length + i3] = this.mUserApkAssets.get(i3);
            }
            int n2 = loaderApkAssets.size();
            for (int i4 = 0; i4 < n2; i4++) {
                apkAssets2[systemApkAssets.length + i4 + this.mUserApkAssets.size()] = loaderApkAssets.get(i4);
            }
            AssetManager assetManager = new AssetManager(false);
            assetManager.mApkAssets = apkAssets2;
            assetManager.mNoRroApkAssets = (ApkAssets[]) Arrays.copyOf(apkAssets2, apkAssets2.length);
            AssetManager.nativeSetApkAssets(assetManager.mObject, apkAssets2, false, this.mNoInit);
            assetManager.mLoaders = this.mLoaders.isEmpty() ? null : (ResourcesLoader[]) this.mLoaders.toArray(new ResourcesLoader[0]);
            return assetManager;
        }
    }

    public AssetManager() {
        ApkAssets[] assets;
        this.mValue = new TypedValue();
        this.mOffsets = new long[2];
        this.mOpen = true;
        this.mNumRefs = 1;
        synchronized (sSync) {
            createSystemAssetsInZygoteLocked(false, FRAMEWORK_APK_PATH);
            assets = sSystemApkAssets;
        }
        this.mObject = nativeCreate();
        setApkAssets(assets, false);
    }

    private AssetManager(boolean sentinel) {
        this.mValue = new TypedValue();
        this.mOffsets = new long[2];
        this.mOpen = true;
        this.mNumRefs = 1;
        this.mObject = nativeCreate();
    }

    public static void createSystemAssetsInZygoteLocked(boolean reinitialize, String frameworkPath) {
        if (sSystem != null && !reinitialize) {
            return;
        }
        try {
            ArrayList<ApkAssets> apkAssets = new ArrayList<>();
            apkAssets.add(ApkAssets.loadFromPath(frameworkPath, 1));
            apkAssets.add(ApkAssets.loadFromPath("/system/framework/vivo-res.apk", 0));
            String[] systemIdmapPaths = OverlayConfig.getZygoteInstance().createImmutableFrameworkIdmapsInZygote();
            for (String idmapPath : systemIdmapPaths) {
                apkAssets.add(ApkAssets.loadOverlayFromPath(idmapPath, 1));
            }
            if (FtBuild.isMTKPlatform()) {
                apkAssets.add(ApkAssets.loadFromPath(MEDIATEK_APK_PATH, 1));
            }
            sSystemApkAssetsSet = new ArraySet<>(apkAssets);
            sSystemApkAssets = (ApkAssets[]) apkAssets.toArray(new ApkAssets[0]);
            if (sSystem == null) {
                sSystem = new AssetManager(true);
            }
            sSystem.setApkAssets(sSystemApkAssets, false);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create system AssetManager", e);
        }
    }

    public static AssetManager getSystem() {
        AssetManager assetManager;
        synchronized (sSync) {
            createSystemAssetsInZygoteLocked(false, FRAMEWORK_APK_PATH);
            assetManager = sSystem;
        }
        return assetManager;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (this.mOpen) {
                this.mOpen = false;
                decRefsLocked(hashCode());
            }
        }
    }

    public void setApkAssets(ApkAssets[] apkAssets, boolean invalidateCaches) {
        Objects.requireNonNull(apkAssets, "apkAssets");
        ApkAssets[] newApkAssets = new ApkAssets[sSystemApkAssets.length + apkAssets.length];
        System.arraycopy(sSystemApkAssets, 0, newApkAssets, 0, sSystemApkAssets.length);
        int newLength = sSystemApkAssets.length;
        for (ApkAssets apkAsset : apkAssets) {
            if (!sSystemApkAssetsSet.contains(apkAsset)) {
                newApkAssets[newLength] = apkAsset;
                newLength++;
            }
        }
        if (newLength != newApkAssets.length) {
            newApkAssets = (ApkAssets[]) Arrays.copyOf(newApkAssets, newLength);
        }
        synchronized (this) {
            ensureOpenLocked();
            this.mApkAssets = newApkAssets;
            this.mNoRroApkAssets = newApkAssets == null ? sEmptyApkAssets : (ApkAssets[]) Arrays.copyOf(newApkAssets, newApkAssets.length);
            nativeSetApkAssets(this.mObject, this.mApkAssets, invalidateCaches, false);
            if (invalidateCaches) {
                invalidateCachesLocked(-1);
            }
        }
    }

    void setLoaders(List<ResourcesLoader> newLoaders) {
        Objects.requireNonNull(newLoaders, "newLoaders");
        ArrayList<ApkAssets> apkAssets = new ArrayList<>();
        for (int i = 0; i < this.mApkAssets.length; i++) {
            if (!this.mApkAssets[i].isForLoader()) {
                apkAssets.add(this.mApkAssets[i]);
            }
        }
        if (!newLoaders.isEmpty()) {
            int loaderStartIndex = apkAssets.size();
            ArraySet<ApkAssets> uniqueLoaderApkAssets = new ArraySet<>();
            for (int i2 = newLoaders.size() - 1; i2 >= 0; i2--) {
                List<ApkAssets> currentLoaderApkAssets = newLoaders.get(i2).getApkAssets();
                for (int j = currentLoaderApkAssets.size() - 1; j >= 0; j--) {
                    ApkAssets loaderApkAssets = currentLoaderApkAssets.get(j);
                    if (uniqueLoaderApkAssets.add(loaderApkAssets)) {
                        apkAssets.add(loaderStartIndex, loaderApkAssets);
                    }
                }
            }
        }
        this.mLoaders = (ResourcesLoader[]) newLoaders.toArray(new ResourcesLoader[0]);
        setApkAssets((ApkAssets[]) apkAssets.toArray(new ApkAssets[0]), true);
    }

    private void invalidateCachesLocked(int diff) {
    }

    public ApkAssets[] getApkAssets() {
        synchronized (this) {
            if (this.mOpen) {
                return this.mApkAssets;
            }
            return sEmptyApkAssets;
        }
    }

    public ApkAssets[] getNoRroApkAssets() {
        synchronized (this) {
            if (this.mOpen) {
                return this.mNoRroApkAssets;
            }
            return sEmptyApkAssets;
        }
    }

    public String[] getApkPaths() {
        synchronized (this) {
            if (this.mOpen) {
                String[] paths = new String[this.mApkAssets.length];
                int count = this.mApkAssets.length;
                for (int i = 0; i < count; i++) {
                    paths[i] = this.mApkAssets[i].getAssetPath();
                }
                return paths;
            }
            return new String[0];
        }
    }

    public int findCookieForPath(String path) {
        Objects.requireNonNull(path, "path");
        synchronized (this) {
            ensureValidLocked();
            int count = this.mApkAssets.length;
            for (int i = 0; i < count; i++) {
                if (path.equals(this.mApkAssets[i].getAssetPath())) {
                    return i + 1;
                }
            }
            return 0;
        }
    }

    @Deprecated
    public int addAssetPath(String path) {
        return addAssetPathInternal(List.of(new ResourcesManager.ApkKey(path, false, false)), false);
    }

    @Deprecated
    public int addAssetPathAsSharedLibrary(String path) {
        return addAssetPathInternal(List.of(new ResourcesManager.ApkKey(path, true, false)), false);
    }

    @Deprecated
    public int addOverlayPath(String path) {
        return addAssetPathInternal(List.of(new ResourcesManager.ApkKey(path, false, true)), false);
    }

    public void addPresetApkKeys(List<ResourcesManager.ApkKey> keys) {
        addAssetPathInternal(keys, true);
    }

    private int addAssetPathInternal(List<ResourcesManager.ApkKey> apkKeys, boolean presetAssets) {
        Objects.requireNonNull(apkKeys, "apkKeys");
        if (apkKeys.isEmpty()) {
            return 0;
        }
        synchronized (this) {
            ensureOpenLocked();
            int length = this.mApkAssets.length;
            int originalAssetsCount = this.mApkAssets.length;
            ArrayMap<String, Integer> assetPaths = new ArrayMap<>(originalAssetsCount);
            for (int i = 0; i < originalAssetsCount; i++) {
                assetPaths.put(this.mApkAssets[i].getAssetPath(), Integer.valueOf(i));
            }
            ArrayList<ResourcesManager.ApkKey> newKeys = new ArrayList<>(apkKeys.size());
            int lastFoundIndex = -1;
            int pathsSize = apkKeys.size();
            for (int i2 = 0; i2 < pathsSize; i2++) {
                ResourcesManager.ApkKey key = apkKeys.get(i2);
                Integer index = assetPaths.get(key.path);
                if (index == null) {
                    newKeys.add(key);
                } else {
                    lastFoundIndex = index.intValue();
                }
            }
            if (newKeys.isEmpty()) {
                return lastFoundIndex + 1;
            }
            ArrayList<ApkAssets> newAssets = loadAssets(newKeys);
            if (newAssets.isEmpty()) {
                return 0;
            }
            this.mApkAssets = makeNewAssetsArrayLocked(newAssets);
            this.mNoRroApkAssets = this.mApkAssets == null ? sEmptyApkAssets : (ApkAssets[]) Arrays.copyOf(this.mApkAssets, this.mApkAssets.length);
            nativeSetApkAssets(this.mObject, this.mApkAssets, true, presetAssets);
            invalidateCachesLocked(-1);
            return originalAssetsCount + 1;
        }
    }

    private ApkAssets[] makeNewAssetsArrayLocked(ArrayList<ApkAssets> newNonLoaderAssets) {
        int originalAssetsCount = this.mApkAssets.length;
        int firstLoaderIndex = originalAssetsCount;
        int i = 0;
        while (true) {
            if (i >= originalAssetsCount) {
                break;
            }
            if (!this.mApkAssets[i].isForLoader()) {
                i++;
            } else {
                firstLoaderIndex = i;
                break;
            }
        }
        int newAssetsSize = newNonLoaderAssets.size();
        ApkAssets[] newAssetsArray = new ApkAssets[originalAssetsCount + newAssetsSize];
        if (firstLoaderIndex > 0) {
            System.arraycopy(this.mApkAssets, 0, newAssetsArray, 0, firstLoaderIndex);
        }
        for (int i2 = 0; i2 < newAssetsSize; i2++) {
            newAssetsArray[firstLoaderIndex + i2] = newNonLoaderAssets.get(i2);
        }
        if (originalAssetsCount > firstLoaderIndex) {
            System.arraycopy(this.mApkAssets, firstLoaderIndex, newAssetsArray, firstLoaderIndex + newAssetsSize, originalAssetsCount - firstLoaderIndex);
        }
        return newAssetsArray;
    }

    private static ArrayList<ApkAssets> loadAssets(ArrayList<ResourcesManager.ApkKey> keys) {
        int pathsSize = keys.size();
        ArrayList<ApkAssets> loadedAssets = new ArrayList<>(pathsSize);
        ResourcesManager resourcesManager = ResourcesManager.getInstance();
        for (int i = 0; i < pathsSize; i++) {
            ResourcesManager.ApkKey key = keys.get(i);
            try {
                loadedAssets.add(resourcesManager.loadApkAssets(key));
            } catch (IOException e) {
                Log.w(TAG, "Failed to load asset, key = " + key, e);
            }
        }
        return loadedAssets;
    }

    @Deprecated
    public int addOverlayPathsToSystem(List<String> overlayPaths) throws IOException {
        ApkAssets assets;
        if (overlayPaths == null || overlayPaths.isEmpty() || this.mNoRroApkAssets == null) {
            return 0;
        }
        List<String> paths = new ArrayList<>();
        paths.addAll(overlayPaths);
        ApkAssets[] newApkAssets = new ApkAssets[paths.size()];
        HashMap<String, Integer> sSystemRroApkIndexMapNew = new HashMap<>();
        int newLength = 0;
        int effectOverlayAssetsCount = 0;
        Iterator<String> iterator = paths.iterator();
        while (iterator != null && iterator.hasNext()) {
            String path = iterator.next();
            if (!TextUtils.isEmpty(path) && !"null".equalsIgnoreCase(path)) {
                if (sSystemRroApkIndexMap.containsKey(path)) {
                    sSystemRroApkIndexMapNew.put(path, Integer.valueOf(newLength));
                    newApkAssets[newLength] = sSystemRroApkAssets[sSystemRroApkIndexMap.get(path).intValue()];
                    newLength++;
                } else {
                    try {
                        String idmapPath = ResourcesManager.RESOURCE_CACHE_DIR + path.substring(1).replace('/', '@') + "@idmap";
                        assets = ApkAssets.loadOverlayFromPath(idmapPath, 0);
                    } catch (IOException e) {
                        VLog.e(TAG, "addOverlayPathsToSystem load idmap error, path = " + path + ", e = " + e.toString());
                        assets = null;
                    }
                    if (assets != null) {
                        sSystemRroApkIndexMapNew.put(path, Integer.valueOf(newLength));
                        newApkAssets[newLength] = assets;
                        effectOverlayAssetsCount++;
                        newLength++;
                    }
                }
            }
        }
        if (effectOverlayAssetsCount == 0) {
            return 0;
        }
        sSystemRroApkAssets = (ApkAssets[]) Arrays.copyOf(newApkAssets, newLength);
        sSystemRroApkIndexMap = sSystemRroApkIndexMapNew;
        ApkAssets[] newApkAssets2 = new ApkAssets[this.mNoRroApkAssets.length + sSystemRroApkAssets.length];
        System.arraycopy(this.mNoRroApkAssets, 0, newApkAssets2, 0, this.mNoRroApkAssets.length);
        System.arraycopy(sSystemRroApkAssets, 0, newApkAssets2, this.mNoRroApkAssets.length, sSystemRroApkAssets.length);
        synchronized (this) {
            ensureOpenLocked();
            this.mApkAssets = newApkAssets2;
            nativeSetApkAssets(this.mObject, this.mApkAssets, true, false);
            invalidateCachesLocked(-1);
        }
        VLog.d(TAG, "addOverlayPathsToSystem effectOverlayAssetsCount = " + String.valueOf(effectOverlayAssetsCount) + ", sSystemRroApkAssets.length = " + (sSystemRroApkAssets == null ? "null" : String.valueOf(sSystemRroApkAssets.length)) + ", mNoRroApkAssets.length = " + (this.mNoRroApkAssets == null ? "null" : String.valueOf(this.mNoRroApkAssets.length)) + ", sSystemApkAssets.length = " + (sSystemApkAssets == null ? "null" : String.valueOf(sSystemApkAssets.length)) + ", mApkAssets.length = " + (this.mApkAssets == null ? "null" : String.valueOf(this.mApkAssets.length)) + ", sSystemRroApkIndexMap = " + (sSystemRroApkIndexMap == null ? "{ }" : sSystemRroApkIndexMap.toString()));
        return effectOverlayAssetsCount;
    }

    public List<ResourcesLoader> getLoaders() {
        return this.mLoaders == null ? Collections.emptyList() : Arrays.asList(this.mLoaders);
    }

    private void ensureValidLocked() {
        if (this.mObject == 0) {
            throw new RuntimeException("AssetManager has been destroyed");
        }
    }

    private void ensureOpenLocked() {
        if (!this.mOpen) {
            throw new RuntimeException("AssetManager has been closed");
        }
        if (this.mObject == 0) {
            throw new RuntimeException("AssetManager is open but the native object is gone");
        }
    }

    boolean getResourceValue(int resId, int densityDpi, TypedValue outValue, boolean resolveRefs) {
        Objects.requireNonNull(outValue, "outValue");
        synchronized (this) {
            ensureValidLocked();
            int cookie = nativeGetResourceValue(this.mObject, resId, (short) densityDpi, outValue, resolveRefs);
            if (cookie <= 0) {
                return false;
            }
            outValue.changingConfigurations = ActivityInfo.activityInfoConfigNativeToJava(outValue.changingConfigurations);
            if (outValue.type == 3) {
                CharSequence pooledStringForCookie = getPooledStringForCookie(cookie, outValue.data);
                outValue.string = pooledStringForCookie;
                if (pooledStringForCookie == null) {
                    return false;
                }
            }
            return true;
        }
    }

    CharSequence getResourceText(int resId) {
        synchronized (this) {
            TypedValue outValue = this.mValue;
            if (!getResourceValue(resId, 0, outValue, true)) {
                return null;
            }
            return outValue.coerceToString();
        }
    }

    CharSequence getResourceBagText(int resId, int bagEntryId) {
        synchronized (this) {
            ensureValidLocked();
            TypedValue outValue = this.mValue;
            int cookie = nativeGetResourceBagValue(this.mObject, resId, bagEntryId, outValue);
            if (cookie <= 0) {
                return null;
            }
            outValue.changingConfigurations = ActivityInfo.activityInfoConfigNativeToJava(outValue.changingConfigurations);
            if (outValue.type == 3) {
                return getPooledStringForCookie(cookie, outValue.data);
            }
            return outValue.coerceToString();
        }
    }

    int getResourceArraySize(int resId) {
        int iNativeGetResourceArraySize;
        synchronized (this) {
            ensureValidLocked();
            iNativeGetResourceArraySize = nativeGetResourceArraySize(this.mObject, resId);
        }
        return iNativeGetResourceArraySize;
    }

    int getResourceArray(int resId, int[] outData) {
        int iNativeGetResourceArray;
        Objects.requireNonNull(outData, "outData");
        synchronized (this) {
            ensureValidLocked();
            iNativeGetResourceArray = nativeGetResourceArray(this.mObject, resId, outData);
        }
        return iNativeGetResourceArray;
    }

    String[] getResourceStringArray(int resId) {
        String[] strArrNativeGetResourceStringArray;
        synchronized (this) {
            ensureValidLocked();
            strArrNativeGetResourceStringArray = nativeGetResourceStringArray(this.mObject, resId);
        }
        return strArrNativeGetResourceStringArray;
    }

    CharSequence[] getResourceTextArray(int resId) {
        CharSequence pooledStringForCookie;
        synchronized (this) {
            ensureValidLocked();
            int[] rawInfoArray = nativeGetResourceStringArrayInfo(this.mObject, resId);
            if (rawInfoArray == null) {
                return null;
            }
            int rawInfoArrayLen = rawInfoArray.length;
            int infoArrayLen = rawInfoArrayLen / 2;
            CharSequence[] retArray = new CharSequence[infoArrayLen];
            int i = 0;
            int j = 0;
            while (i < rawInfoArrayLen) {
                int cookie = rawInfoArray[i];
                int index = rawInfoArray[i + 1];
                if (index < 0 || cookie <= 0) {
                    pooledStringForCookie = null;
                } else {
                    pooledStringForCookie = getPooledStringForCookie(cookie, index);
                }
                retArray[j] = pooledStringForCookie;
                i += 2;
                j++;
            }
            return retArray;
        }
    }

    int[] getResourceIntArray(int resId) {
        int[] iArrNativeGetResourceIntArray;
        synchronized (this) {
            ensureValidLocked();
            iArrNativeGetResourceIntArray = nativeGetResourceIntArray(this.mObject, resId);
        }
        return iArrNativeGetResourceIntArray;
    }

    int[] getStyleAttributes(int resId) {
        int[] iArrNativeGetStyleAttributes;
        synchronized (this) {
            ensureValidLocked();
            iArrNativeGetStyleAttributes = nativeGetStyleAttributes(this.mObject, resId);
        }
        return iArrNativeGetStyleAttributes;
    }

    boolean getThemeValue(long theme, int resId, TypedValue outValue, boolean resolveRefs) {
        Objects.requireNonNull(outValue, "outValue");
        synchronized (this) {
            ensureValidLocked();
            int cookie = nativeThemeGetAttributeValue(this.mObject, theme, resId, outValue, resolveRefs);
            if (cookie <= 0) {
                return false;
            }
            outValue.changingConfigurations = ActivityInfo.activityInfoConfigNativeToJava(outValue.changingConfigurations);
            if (outValue.type == 3) {
                CharSequence pooledStringForCookie = getPooledStringForCookie(cookie, outValue.data);
                outValue.string = pooledStringForCookie;
                if (pooledStringForCookie == null) {
                    return false;
                }
            }
            return true;
        }
    }

    void dumpTheme(long theme, int priority, String tag, String prefix) {
        synchronized (this) {
            ensureValidLocked();
            nativeThemeDump(this.mObject, theme, priority, tag, prefix);
        }
    }

    String getResourceName(int resId) {
        String strNativeGetResourceName;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetResourceName = nativeGetResourceName(this.mObject, resId);
        }
        return strNativeGetResourceName;
    }

    String getResourcePackageName(int resId) {
        String strNativeGetResourcePackageName;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetResourcePackageName = nativeGetResourcePackageName(this.mObject, resId);
        }
        return strNativeGetResourcePackageName;
    }

    String getResourceTypeName(int resId) {
        String strNativeGetResourceTypeName;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetResourceTypeName = nativeGetResourceTypeName(this.mObject, resId);
        }
        return strNativeGetResourceTypeName;
    }

    String getResourceEntryName(int resId) {
        String strNativeGetResourceEntryName;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetResourceEntryName = nativeGetResourceEntryName(this.mObject, resId);
        }
        return strNativeGetResourceEntryName;
    }

    int getResourceIdentifier(String name, String defType, String defPackage) {
        int iNativeGetResourceIdentifier;
        synchronized (this) {
            ensureValidLocked();
            iNativeGetResourceIdentifier = nativeGetResourceIdentifier(this.mObject, name, defType, defPackage);
        }
        return iNativeGetResourceIdentifier;
    }

    int getParentThemeIdentifier(int resId) {
        int iNativeGetParentThemeIdentifier;
        synchronized (this) {
            ensureValidLocked();
            iNativeGetParentThemeIdentifier = nativeGetParentThemeIdentifier(this.mObject, resId);
        }
        return iNativeGetParentThemeIdentifier;
    }

    public void setResourceResolutionLoggingEnabled(boolean enabled) {
        synchronized (this) {
            ensureValidLocked();
            nativeSetResourceResolutionLoggingEnabled(this.mObject, enabled);
        }
    }

    public String getLastResourceResolution() {
        String strNativeGetLastResourceResolution;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetLastResourceResolution = nativeGetLastResourceResolution(this.mObject);
        }
        return strNativeGetLastResourceResolution;
    }

    public boolean containsAllocatedTable() {
        boolean zNativeContainsAllocatedTable;
        synchronized (this) {
            ensureValidLocked();
            zNativeContainsAllocatedTable = nativeContainsAllocatedTable(this.mObject);
        }
        return zNativeContainsAllocatedTable;
    }

    CharSequence getPooledStringForCookie(int cookie, int id) {
        return getApkAssets()[cookie - 1].getStringFromPool(id);
    }

    public InputStream open(String fileName) throws IOException {
        return open(fileName, 2);
    }

    public InputStream open(String fileName, int accessMode) throws IOException {
        AssetInputStream assetInputStream;
        Objects.requireNonNull(fileName, "fileName");
        synchronized (this) {
            ensureOpenLocked();
            long asset = nativeOpenAsset(this.mObject, fileName, accessMode);
            if (asset == 0) {
                throw new FileNotFoundException("Asset file: " + fileName);
            }
            assetInputStream = new AssetInputStream(asset);
            incRefsLocked(assetInputStream.hashCode());
        }
        return assetInputStream;
    }

    public AssetFileDescriptor openFd(String fileName) throws IOException {
        AssetFileDescriptor assetFileDescriptor;
        Objects.requireNonNull(fileName, "fileName");
        synchronized (this) {
            ensureOpenLocked();
            ParcelFileDescriptor pfd = nativeOpenAssetFd(this.mObject, fileName, this.mOffsets);
            if (pfd == null) {
                throw new FileNotFoundException("Asset file: " + fileName);
            }
            assetFileDescriptor = new AssetFileDescriptor(pfd, this.mOffsets[0], this.mOffsets[1]);
        }
        return assetFileDescriptor;
    }

    public String[] list(String path) throws IOException {
        String[] strArrNativeList;
        Objects.requireNonNull(path, "path");
        synchronized (this) {
            ensureValidLocked();
            strArrNativeList = nativeList(this.mObject, path);
        }
        return strArrNativeList;
    }

    public InputStream openNonAsset(String fileName) throws IOException {
        return openNonAsset(0, fileName, 2);
    }

    public InputStream openNonAsset(String fileName, int accessMode) throws IOException {
        return openNonAsset(0, fileName, accessMode);
    }

    public InputStream openNonAsset(int cookie, String fileName) throws IOException {
        return openNonAsset(cookie, fileName, 2);
    }

    public InputStream openNonAsset(int cookie, String fileName, int accessMode) throws IOException {
        AssetInputStream assetInputStream;
        Objects.requireNonNull(fileName, "fileName");
        synchronized (this) {
            ensureOpenLocked();
            long asset = nativeOpenNonAsset(this.mObject, cookie, fileName, accessMode);
            if (asset == 0) {
                throw new FileNotFoundException("Asset absolute file: " + fileName);
            }
            assetInputStream = new AssetInputStream(asset);
            incRefsLocked(assetInputStream.hashCode());
        }
        return assetInputStream;
    }

    public AssetFileDescriptor openNonAssetFd(String fileName) throws IOException {
        return openNonAssetFd(0, fileName);
    }

    public AssetFileDescriptor openNonAssetFd(int cookie, String fileName) throws IOException {
        AssetFileDescriptor assetFileDescriptor;
        Objects.requireNonNull(fileName, "fileName");
        synchronized (this) {
            ensureOpenLocked();
            ParcelFileDescriptor pfd = nativeOpenNonAssetFd(this.mObject, cookie, fileName, this.mOffsets);
            if (pfd == null) {
                throw new FileNotFoundException("Asset absolute file: " + fileName);
            }
            assetFileDescriptor = new AssetFileDescriptor(pfd, this.mOffsets[0], this.mOffsets[1]);
        }
        return assetFileDescriptor;
    }

    public XmlResourceParser openXmlResourceParser(String fileName) throws IOException {
        return openXmlResourceParser(0, fileName);
    }

    public XmlResourceParser openXmlResourceParser(int cookie, String fileName) throws IOException {
        XmlBlock block = openXmlBlockAsset(cookie, fileName);
        try {
            XmlResourceParser parser = block.newParser(0, new Validator());
            if (parser == null) {
                throw new AssertionError("block.newParser() returned a null parser");
            }
            if (block != null) {
                block.close();
            }
            return parser;
        } catch (Throwable th) {
            if (block != null) {
                try {
                    block.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    XmlBlock openXmlBlockAsset(String fileName) throws IOException {
        return openXmlBlockAsset(0, fileName);
    }

    XmlBlock openXmlBlockAsset(int cookie, String fileName) throws IOException {
        XmlBlock block;
        Objects.requireNonNull(fileName, "fileName");
        synchronized (this) {
            ensureOpenLocked();
            long xmlBlock = nativeOpenXmlAsset(this.mObject, cookie, fileName);
            if (xmlBlock == 0) {
                throw new FileNotFoundException("Asset XML file: " + fileName);
            }
            block = new XmlBlock(this, xmlBlock);
            incRefsLocked(block.hashCode());
        }
        return block;
    }

    void xmlBlockGone(int id) {
        synchronized (this) {
            decRefsLocked(id);
        }
    }

    void applyStyle(long themePtr, int defStyleAttr, int defStyleRes, XmlBlock.Parser parser, int[] inAttrs, long outValuesAddress, long outIndicesAddress) {
        Objects.requireNonNull(inAttrs, "inAttrs");
        synchronized (this) {
            ensureValidLocked();
            nativeApplyStyle(this.mObject, themePtr, defStyleAttr, defStyleRes, parser != null ? parser.mParseState : 0L, inAttrs, outValuesAddress, outIndicesAddress);
        }
    }

    int[] getAttributeResolutionStack(long themePtr, int defStyleAttr, int defStyleRes, int xmlStyle) {
        int[] iArrNativeAttributeResolutionStack;
        synchronized (this) {
            ensureValidLocked();
            iArrNativeAttributeResolutionStack = nativeAttributeResolutionStack(this.mObject, themePtr, xmlStyle, defStyleAttr, defStyleRes);
        }
        return iArrNativeAttributeResolutionStack;
    }

    boolean resolveAttrs(long themePtr, int defStyleAttr, int defStyleRes, int[] inValues, int[] inAttrs, int[] outValues, int[] outIndices) {
        boolean zNativeResolveAttrs;
        Objects.requireNonNull(inAttrs, "inAttrs");
        Objects.requireNonNull(outValues, "outValues");
        Objects.requireNonNull(outIndices, "outIndices");
        synchronized (this) {
            ensureValidLocked();
            zNativeResolveAttrs = nativeResolveAttrs(this.mObject, themePtr, defStyleAttr, defStyleRes, inValues, inAttrs, outValues, outIndices);
        }
        return zNativeResolveAttrs;
    }

    boolean retrieveAttributes(XmlBlock.Parser parser, int[] inAttrs, int[] outValues, int[] outIndices) {
        boolean zNativeRetrieveAttributes;
        Objects.requireNonNull(parser, "parser");
        Objects.requireNonNull(inAttrs, "inAttrs");
        Objects.requireNonNull(outValues, "outValues");
        Objects.requireNonNull(outIndices, "outIndices");
        synchronized (this) {
            ensureValidLocked();
            zNativeRetrieveAttributes = nativeRetrieveAttributes(this.mObject, parser.mParseState, inAttrs, outValues, outIndices);
        }
        return zNativeRetrieveAttributes;
    }

    long createTheme() {
        long themePtr;
        synchronized (this) {
            ensureValidLocked();
            themePtr = nativeThemeCreate(this.mObject);
            incRefsLocked(themePtr);
        }
        return themePtr;
    }

    void releaseTheme(long themePtr) {
        synchronized (this) {
            decRefsLocked(themePtr);
        }
    }

    static long getThemeFreeFunction() {
        return nativeGetThemeFreeFunction();
    }

    void applyStyleToTheme(long themePtr, int resId, boolean force) {
        synchronized (this) {
            ensureValidLocked();
            nativeThemeApplyStyle(this.mObject, themePtr, resId, force);
        }
    }

    AssetManager rebaseTheme(long themePtr, AssetManager newAssetManager, int[] styleIds, boolean[] force, int count) {
        if (this != newAssetManager) {
            synchronized (this) {
                ensureValidLocked();
                decRefsLocked(themePtr);
            }
            synchronized (newAssetManager) {
                newAssetManager.ensureValidLocked();
                newAssetManager.incRefsLocked(themePtr);
            }
        }
        try {
            synchronized (newAssetManager) {
                newAssetManager.ensureValidLocked();
                nativeThemeRebase(newAssetManager.mObject, themePtr, styleIds, force, count);
            }
            return newAssetManager;
        } finally {
            Reference.reachabilityFence(newAssetManager);
        }
    }

    void setThemeTo(long dstThemePtr, AssetManager srcAssetManager, long srcThemePtr) {
        synchronized (this) {
            ensureValidLocked();
            synchronized (srcAssetManager) {
                srcAssetManager.ensureValidLocked();
                nativeThemeCopy(this.mObject, dstThemePtr, srcAssetManager.mObject, srcThemePtr);
            }
        }
    }

    protected void finalize() throws Throwable {
        synchronized (this) {
            if (this.mObject != 0) {
                nativeDestroy(this.mObject);
                this.mObject = 0L;
            }
        }
    }

    public final class AssetInputStream extends InputStream {
        private long mAssetNativePtr;
        private long mLength;
        private long mMarkPos;

        /* synthetic */ AssetInputStream(AssetManager assetManager, long j, AssetInputStreamIA assetInputStreamIA) {
            this(j);
        }

        public final int getAssetInt() {
            throw new UnsupportedOperationException();
        }

        public final long getNativeAsset() {
            return this.mAssetNativePtr;
        }

        private AssetInputStream(long assetNativePtr) {
            this.mAssetNativePtr = assetNativePtr;
            this.mLength = AssetManager.nativeAssetGetLength(assetNativePtr);
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            ensureOpen();
            return AssetManager.nativeAssetReadChar(this.mAssetNativePtr);
        }

        @Override // java.io.InputStream
        public final int read(byte[] b) throws IOException {
            ensureOpen();
            Objects.requireNonNull(b, XmlTags.TAG_BLOB);
            return AssetManager.nativeAssetRead(this.mAssetNativePtr, b, 0, b.length);
        }

        @Override // java.io.InputStream
        public final int read(byte[] b, int off, int len) throws IOException {
            ensureOpen();
            Objects.requireNonNull(b, XmlTags.TAG_BLOB);
            return AssetManager.nativeAssetRead(this.mAssetNativePtr, b, off, len);
        }

        @Override // java.io.InputStream
        public final long skip(long n) throws IOException {
            ensureOpen();
            long pos = AssetManager.nativeAssetSeek(this.mAssetNativePtr, 0L, 0);
            if (pos + n > this.mLength) {
                n = this.mLength - pos;
            }
            if (n > 0) {
                AssetManager.nativeAssetSeek(this.mAssetNativePtr, n, 0);
            }
            return n;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            ensureOpen();
            long len = AssetManager.nativeAssetGetRemainingLength(this.mAssetNativePtr);
            if (len > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) len;
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public final void mark(int readlimit) {
            ensureOpen();
            this.mMarkPos = AssetManager.nativeAssetSeek(this.mAssetNativePtr, 0L, 0);
        }

        @Override // java.io.InputStream
        public final void reset() throws IOException {
            ensureOpen();
            AssetManager.nativeAssetSeek(this.mAssetNativePtr, this.mMarkPos, -1);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.mAssetNativePtr != 0) {
                AssetManager.nativeAssetDestroy(this.mAssetNativePtr);
                this.mAssetNativePtr = 0L;
                synchronized (AssetManager.this) {
                    AssetManager.this.decRefsLocked(hashCode());
                }
            }
        }

        protected void finalize() throws Throwable {
            close();
        }

        private void ensureOpen() {
            if (this.mAssetNativePtr == 0) {
                throw new IllegalStateException("AssetInputStream is closed");
            }
        }
    }

    public boolean isUpToDate() {
        synchronized (this) {
            if (!this.mOpen) {
                return false;
            }
            for (ApkAssets apkAssets : this.mApkAssets) {
                if (!apkAssets.isUpToDate()) {
                    return false;
                }
            }
            return true;
        }
    }

    public String[] getLocales() {
        String[] strArrNativeGetLocales;
        synchronized (this) {
            ensureValidLocked();
            strArrNativeGetLocales = nativeGetLocales(this.mObject, false);
        }
        return strArrNativeGetLocales;
    }

    public String[] getNonSystemLocales() {
        String[] strArrNativeGetLocales;
        synchronized (this) {
            ensureValidLocked();
            strArrNativeGetLocales = nativeGetLocales(this.mObject, true);
        }
        return strArrNativeGetLocales;
    }

    Configuration[] getSizeConfigurations() {
        Configuration[] configurationArrNativeGetSizeConfigurations;
        synchronized (this) {
            ensureValidLocked();
            configurationArrNativeGetSizeConfigurations = nativeGetSizeConfigurations(this.mObject);
        }
        return configurationArrNativeGetSizeConfigurations;
    }

    Configuration[] getSizeAndUiModeConfigurations() {
        Configuration[] configurationArrNativeGetSizeAndUiModeConfigurations;
        synchronized (this) {
            ensureValidLocked();
            configurationArrNativeGetSizeAndUiModeConfigurations = nativeGetSizeAndUiModeConfigurations(this.mObject);
        }
        return configurationArrNativeGetSizeAndUiModeConfigurations;
    }

    public void setConfiguration(int mcc, int mnc, String locale, int orientation, int touchscreen, int density, int keyboard, int keyboardHidden, int navigation, int screenWidth, int screenHeight, int smallestScreenWidthDp, int screenWidthDp, int screenHeightDp, int screenLayout, int uiMode, int colorMode, int grammaticalGender, int majorVersion) {
        if (locale != null) {
            setConfiguration(mcc, mnc, null, new String[]{locale}, orientation, touchscreen, density, keyboard, keyboardHidden, navigation, screenWidth, screenHeight, smallestScreenWidthDp, screenWidthDp, screenHeightDp, screenLayout, uiMode, colorMode, grammaticalGender, majorVersion);
        } else {
            setConfiguration(mcc, mnc, null, null, orientation, touchscreen, density, keyboard, keyboardHidden, navigation, screenWidth, screenHeight, smallestScreenWidthDp, screenWidthDp, screenHeightDp, screenLayout, uiMode, colorMode, grammaticalGender, majorVersion);
        }
    }

    public void setConfiguration(int mcc, int mnc, String defaultLocale, String[] locales, int orientation, int touchscreen, int density, int keyboard, int keyboardHidden, int navigation, int screenWidth, int screenHeight, int smallestScreenWidthDp, int screenWidthDp, int screenHeightDp, int screenLayout, int uiMode, int colorMode, int grammaticalGender, int majorVersion) {
        setConfigurationInternal(mcc, mnc, defaultLocale, locales, orientation, touchscreen, density, keyboard, keyboardHidden, navigation, screenWidth, screenHeight, smallestScreenWidthDp, screenWidthDp, screenHeightDp, screenLayout, uiMode, colorMode, grammaticalGender, majorVersion, false);
    }

    void setConfigurationInternal(int mcc, int mnc, String defaultLocale, String[] locales, int orientation, int touchscreen, int density, int keyboard, int keyboardHidden, int navigation, int screenWidth, int screenHeight, int smallestScreenWidthDp, int screenWidthDp, int screenHeightDp, int screenLayout, int uiMode, int colorMode, int grammaticalGender, int majorVersion, boolean forceRefresh) {
        synchronized (this) {
            ensureValidLocked();
            nativeSetConfiguration(this.mObject, mcc, mnc, defaultLocale, locales, orientation, touchscreen, density, keyboard, keyboardHidden, navigation, screenWidth, screenHeight, smallestScreenWidthDp, screenWidthDp, screenHeightDp, screenLayout, uiMode, colorMode, grammaticalGender, majorVersion, forceRefresh);
        }
    }

    public SparseArray<String> getAssignedPackageIdentifiers() {
        return getAssignedPackageIdentifiers(true, true);
    }

    public SparseArray<String> getAssignedPackageIdentifiers(boolean includeOverlays, boolean includeLoaders) {
        SparseArray<String> sparseArrayNativeGetAssignedPackageIdentifiers;
        synchronized (this) {
            ensureValidLocked();
            sparseArrayNativeGetAssignedPackageIdentifiers = nativeGetAssignedPackageIdentifiers(this.mObject, includeOverlays, includeLoaders);
        }
        return sparseArrayNativeGetAssignedPackageIdentifiers;
    }

    public Map<String, String> getOverlayableMap(String packageName) {
        Map<String, String> mapNativeGetOverlayableMap;
        synchronized (this) {
            ensureValidLocked();
            mapNativeGetOverlayableMap = nativeGetOverlayableMap(this.mObject, packageName);
        }
        return mapNativeGetOverlayableMap;
    }

    public String getOverlayablesToString(String packageName) {
        String strNativeGetOverlayablesToString;
        synchronized (this) {
            ensureValidLocked();
            strNativeGetOverlayablesToString = nativeGetOverlayablesToString(this.mObject, packageName);
        }
        return strNativeGetOverlayablesToString;
    }

    private void incRefsLocked(long id) {
        this.mNumRefs++;
    }

    public void decRefsLocked(long id) {
        this.mNumRefs--;
        if (this.mNumRefs == 0 && this.mObject != 0) {
            nativeDestroy(this.mObject);
            this.mObject = 0L;
            this.mApkAssets = sEmptyApkAssets;
            this.mNoRroApkAssets = sEmptyApkAssets;
        }
    }

    synchronized void dump(PrintWriter pw, String prefix) {
        pw.println(prefix + "class=" + getClass());
        pw.println(prefix + "apkAssets=");
        for (int i = 0; i < this.mApkAssets.length; i++) {
            pw.println(prefix + i);
            this.mApkAssets[i].dump(pw, prefix + "  ");
        }
    }
}
