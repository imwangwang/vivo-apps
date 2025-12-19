package com.android.internal.policy;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.LruCache;
import android.util.SparseArray;
import com.android.internal.R;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public final class AttributeCache {
    private static final int CACHE_SIZE;
    private static final int TYPEDARRAY_FLAG = 874518759;
    private static AttributeCache sInstance;
    private final Context mContext;
    private PackageMonitor mPackageMonitor;
    private final LruCache<String, Package> mPackages = new LruCache<>(CACHE_SIZE);
    private final LruCache<String, ArrayMap<int[], TypedArray>> mPackagesForStartingWindow = new LruCache<>(100);
    private final Configuration mConfiguration = new Configuration();

    static {
        CACHE_SIZE = ActivityManager.isLowRamDeviceStatic() ? 4 : SystemProperties.getInt("sys.vivo.cache.size", 15);
        sInstance = null;
    }

    public static final class Package {
        public final Context context;
        private final SparseArray<ArrayMap<int[], Entry>> mMap = new SparseArray<>();

        public Package(Context c) {
            this.context = c;
        }
    }

    public static final class Entry {
        public final TypedArray array;
        public final Context context;

        public Entry(Context c, TypedArray ta) {
            this.context = c;
            this.array = ta;
        }

        void recycle() {
            if (this.array != null) {
                this.array.recycle();
            }
        }
    }

    public static void init(Context context) {
        if (sInstance == null) {
            sInstance = new AttributeCache(context);
        }
    }

    void monitorPackageRemove(Handler handler) {
        if (this.mPackageMonitor == null) {
            this.mPackageMonitor = new PackageMonitor(this.mContext, handler);
        }
    }

    static class PackageMonitor extends BroadcastReceiver {
        PackageMonitor(Context context, Handler handler) {
            IntentFilter filter = new IntentFilter(Intent.ACTION_PACKAGE_REMOVED);
            filter.addDataScheme("package");
            context.registerReceiverAsUser(this, UserHandle.ALL, filter, null, handler);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri packageUri = intent.getData();
            if (packageUri != null) {
                String packageName = packageUri.getEncodedSchemeSpecificPart();
                AttributeCache.instance().removePackage(packageName);
            }
        }
    }

    public static AttributeCache instance() {
        return sInstance;
    }

    public AttributeCache(Context context) {
        this.mContext = context;
    }

    public void removePackage(String packageName) {
        synchronized (this) {
            Package pkg = this.mPackages.remove(packageName);
            if (pkg != null) {
                for (int i = 0; i < pkg.mMap.size(); i++) {
                    ArrayMap<int[], Entry> map = (ArrayMap) pkg.mMap.valueAt(i);
                    for (int j = 0; j < map.size(); j++) {
                        map.valueAt(j).recycle();
                    }
                }
                Resources res = pkg.context.getResources();
                res.flushLayoutCache();
            }
            for (Map.Entry<String, ArrayMap<int[], TypedArray>> entry : this.mPackagesForStartingWindow.snapshot().entrySet()) {
                if (entry.getKey() != null && entry.getKey().contains(packageName)) {
                    this.mPackagesForStartingWindow.remove(entry.getKey());
                }
            }
        }
    }

    public void updateConfiguration(Configuration config) {
        synchronized (this) {
            int changes = this.mConfiguration.updateFrom(config);
            if (((-1073741985) & changes) != 0) {
                this.mPackages.evictAll();
                if (((-536872321) & changes) != 0) {
                    this.mPackagesForStartingWindow.evictAll();
                }
            }
        }
    }

    public Entry get(String packageName, int resId, int[] styleable) {
        return get(packageName, resId, styleable, -2);
    }

    public Entry get(String packageName, int resId, int[] styleable, int userId) {
        Entry ent;
        synchronized (this) {
            Package pkg = this.mPackages.get(packageName);
            ArrayMap<int[], Entry> map = null;
            if (pkg != null) {
                map = (ArrayMap) pkg.mMap.get(resId);
                if (map != null && (ent = map.get(styleable)) != null) {
                    return ent;
                }
            } else {
                try {
                    Context context = this.mContext.createPackageContextAsUser(packageName, 0, new UserHandle(userId));
                    if (context == null) {
                        return null;
                    }
                    pkg = new Package(context);
                    this.mPackages.put(packageName, pkg);
                } catch (PackageManager.NameNotFoundException e) {
                    return null;
                }
            }
            if (map == null) {
                map = new ArrayMap<>();
                pkg.mMap.put(resId, map);
            }
            try {
                Entry ent2 = new Entry(pkg.context, pkg.context.obtainStyledAttributes(resId, styleable));
                map.put(styleable, ent2);
                return ent2;
            } catch (Resources.NotFoundException e2) {
                return null;
            }
        }
    }

    public Entry getExt(String packageName, int resId, int[] styleable, int userId, boolean isFirstStart) {
        synchronized (this) {
            if (!SystemProperties.getBoolean("persist.vivo.startapp.boost.support", true)) {
                Entry ent = get(packageName, resId, styleable, userId);
                return ent;
            }
            if (!packageName.equals("system") && !packageName.equals("android")) {
                String key = String.format(Locale.US, "%s_%s", packageName, Integer.valueOf(resId));
                ArrayMap<int[], TypedArray> cacheMap = this.mPackagesForStartingWindow.get(key);
                if (cacheMap != null) {
                    TypedArray typedArray = cacheMap.get(styleable);
                    Entry ent2 = new Entry(null, typedArray);
                    return ent2;
                }
                Entry ent3 = get(packageName, resId, styleable, userId);
                if (isFirstStart && ent3 != null && ent3.array != null) {
                    ArrayMap<int[], TypedArray> cacheMap2 = new ArrayMap<>();
                    TypedArray array = TypedArray.obtains(ent3.array, TYPEDARRAY_FLAG);
                    cacheMap2.put(styleable, array);
                    this.mPackagesForStartingWindow.put(key, cacheMap2);
                }
                return ent3;
            }
            return get(packageName, resId, styleable, userId);
        }
    }

    public void preloadAppRes(List<ResolveInfo> list) {
        ActivityInfo info;
        TypedArray typedArray;
        if (list == null || !SystemProperties.getBoolean("persist.vivo.startapp.boost.support", true)) {
            return;
        }
        for (ResolveInfo ri : list) {
            if (ri != null && (info = ri.activityInfo) != null && info.applicationInfo != null && !"system".equals(info.packageName) && !"android".equals(info.packageName)) {
                VSlog.d("AttributeCache", " preloadAppRes =" + info.packageName);
                int resId = info.getThemeResource();
                String key = String.format(Locale.US, "%s_%s", info.packageName, Integer.valueOf(resId));
                synchronized (this) {
                    if (this.mPackagesForStartingWindow.get(key) == null) {
                        try {
                            Context context = this.mContext.createPackageContextAsUser(info.packageName, 0, new UserHandle(UserHandle.getUserId(info.applicationInfo.uid)));
                            if (context != null && (typedArray = context.obtainStyledAttributes(resId, R.styleable.Window)) != null) {
                                ArrayMap<int[], TypedArray> cacheMap = new ArrayMap<>();
                                TypedArray array = TypedArray.obtains(typedArray, TYPEDARRAY_FLAG);
                                cacheMap.put(R.styleable.Window, array);
                                this.mPackagesForStartingWindow.put(key, cacheMap);
                            }
                        } catch (Exception e) {
                        }
                    }
                }
            }
        }
    }
}
