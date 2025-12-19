package android.cta;

import android.util.Log;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class CtaPermFactory {
    private static final String CLASS_NAME = "com.unisoc.cta.CtaPermFactoryImpl";
    private static final String CLASS_PATH = "/system_ext/framework/cta_security_jar.jar";
    private static final String TAG = CtaPermFactory.class.getSimpleName();
    protected static CtaPermInterface sCtaPermInterface = null;
    private static CtaPermFactory sInstance;

    public static CtaPermFactory getInstance() {
        CtaPermFactory ctaPermFactory;
        if (sInstance != null) {
            return sInstance;
        }
        try {
            try {
                PathClassLoader classLoader = new PathClassLoader(CLASS_PATH, CtaPermFactory.class.getClassLoader());
                Class<?> clazz = Class.forName(CLASS_NAME, false, classLoader);
                Constructor constructorFunc = clazz.getConstructor(new Class[0]);
                sInstance = (CtaPermFactory) constructorFunc.newInstance(new Object[0]);
            } catch (Exception e) {
                Log.w(TAG, "CtaPermFactory not found");
                if (sInstance == null) {
                    ctaPermFactory = new CtaPermFactory();
                }
            }
        } catch (Throwable th) {
            if (sInstance == null) {
                ctaPermFactory = new CtaPermFactory();
            }
        }
        if (sInstance == null) {
            ctaPermFactory = new CtaPermFactory();
            sInstance = ctaPermFactory;
        }
        return sInstance;
    }

    public CtaPermInterface getCtaPermInterface() {
        if (sCtaPermInterface == null) {
            sCtaPermInterface = new CtaPermInterface();
        }
        return sCtaPermInterface;
    }
}
