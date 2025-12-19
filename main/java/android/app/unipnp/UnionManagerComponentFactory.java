package android.app.unipnp;

import android.app.unipnp.absclass.AbsUniApi;
import android.os.StrictMode;
import android.util.Slog;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class UnionManagerComponentFactory {
    private static final String TAG = UnionManagerComponentFactory.class.getSimpleName();
    private static UnionManagerComponentFactory sInstance;
    private static AbsUniApi sUniApi;

    public static UnionManagerComponentFactory getInstance() {
        if (sInstance == null) {
            StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskReads();
            try {
                try {
                    try {
                        Class<?> clazz = Class.forName("com.unipnp.app.UnionManagerComponentFactoryImpl");
                        if (clazz == null) {
                            Slog.e(TAG, "cls is null ! use classloader create");
                            PathClassLoader classLoader = new PathClassLoader("/system_ext/framework/unipnp-framework.jar", ClassLoader.getSystemClassLoader());
                            clazz = classLoader.loadClass("com.unipnp.app.UnionManagerComponentFactoryImpl");
                        }
                        sInstance = (UnionManagerComponentFactory) clazz.newInstance();
                    } catch (ClassNotFoundException e) {
                        Slog.e(TAG, "failed: " + e.getMessage());
                        sInstance = new UnionManagerComponentFactory();
                    }
                } catch (IllegalAccessException | InstantiationException e2) {
                    Slog.e(TAG, "instantiating failed: " + e2.getMessage());
                    sInstance = new UnionManagerComponentFactory();
                }
            } finally {
                StrictMode.setThreadPolicy(oldPolicy);
            }
        }
        return sInstance;
    }

    public static AbsUniApi getUniApi() {
        AbsUniApi absUniApi;
        synchronized (AbsUniApi.class) {
            if (sUniApi == null) {
                StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskReads();
                try {
                    try {
                        Class<?> clazz = Class.forName("com.unipnp.app.UniApiImpl");
                        if (clazz == null) {
                            Slog.i(TAG, "get UniApiImpl sClassLoader");
                            PathClassLoader sClassLoader = new PathClassLoader("/system_ext/framework/unipnp-framework.jar", ClassLoader.getSystemClassLoader());
                            clazz = Class.forName("com.unipnp.app.UniApiImpl", false, sClassLoader);
                        }
                        Constructor<?> constructor = clazz.getConstructor(new Class[0]);
                        sUniApi = (AbsUniApi) constructor.newInstance(new Object[0]);
                    } finally {
                        StrictMode.setThreadPolicy(oldPolicy);
                    }
                } catch (Exception e) {
                    Slog.e(TAG, "get UniApiImpl error", e);
                    sUniApi = new AbsUniApi();
                    StrictMode.setThreadPolicy(oldPolicy);
                }
            }
            absUniApi = sUniApi;
        }
        return absUniApi;
    }

    public UnisocUnionManager makeUnionManager() {
        return new UnisocUnionManager();
    }
}
