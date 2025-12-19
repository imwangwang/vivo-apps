package android.app;

import android.app.SystemServiceRegistry;
import android.content.Context;
import android.media.MediaMetrics;
import android.os.IBinder;
import android.os.ServiceManager;
import android.os.SystemProperties;
import com.vivo.common.utils.VLog;
import com.vivo.content.VivoContext;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import vivo.app.VivoFrameworkFactory;
import vivo.util.VSlog;

/* loaded from: classes.dex */
public abstract class VivoSystemServiceRegistry {
    private static final String TAG = "VivoSystemServiceRegistry";
    private static final Object mLock = new Object();

    public static void registerVivoSystemService() {
        VLog.d(TAG, "registerVivoSystemService");
        try {
            SystemServiceRegistry.registerService(VivoContext.MOTION_RECONGNITION_SERVICE, Class.forName("com.vivo.services.motion.MotionRecognitionManager"), new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.1
                AnonymousClass1() {
                }

                @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                public Object createService(ContextImpl ctx) {
                    try {
                        Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("com.vivo.services.motion.MotionRecognitionManager");
                        VLog.e(VivoSystemServiceRegistry.TAG, "registerService MOTION_RECONGNITION_SERVICE success!");
                        return cons[1].newInstance(ctx.mMainThread.getHandler().getLooper());
                    } catch (Throwable e) {
                        VLog.e(VivoSystemServiceRegistry.TAG, "Failure register MotionRecognitionManager = " + e);
                        return null;
                    }
                }
            });
            SystemServiceRegistry.registerService(VivoContext.VIVO_SCENE_RECOGNIZE_SERVICE, Class.forName("com.vivo.framework.scenerecognize.SceneRecognizeManager"), new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.2
                AnonymousClass2() {
                }

                @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                public Object createService(ContextImpl ctx) {
                    try {
                        Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("com.vivo.framework.scenerecognize.SceneRecognizeManager");
                        VLog.e(VivoSystemServiceRegistry.TAG, "registerService scene recognize");
                        return cons[0].newInstance(ctx.getOuterContext(), ctx.mMainThread.getHandler().getLooper());
                    } catch (Throwable e) {
                        VLog.e(VivoSystemServiceRegistry.TAG, "Failure register SceneRecognizeManager = " + e);
                        return null;
                    }
                }
            });
            try {
                Class<Object> analysisClazz = Class.forName("com.vivo.fingerprint.analysis.AnalysisManager");
                SystemServiceRegistry.registerService(VivoContext.ANALYSIS_SERVICE, analysisClazz, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.3
                    final /* synthetic */ Class val$analysisClazz;

                    AnonymousClass3(Class analysisClazz2) {
                        cls = analysisClazz2;
                    }

                    @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                    public Object createService(ContextImpl ctx) {
                        return VivoSystemServiceRegistry.invokeStaticMethod(cls, "get", new Object[0]);
                    }
                });
                Class<Object> fingerprintuiClazz = Class.forName("com.vivo.fingerprint.ui.FingerprintUiManager");
                SystemServiceRegistry.registerService(VivoContext.FINGERPRINTUI_SERVICE, fingerprintuiClazz, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.4
                    final /* synthetic */ Class val$fingerprintuiClazz;

                    AnonymousClass4(Class fingerprintuiClazz2) {
                        cls = fingerprintuiClazz2;
                    }

                    @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                    public Object createService(ContextImpl ctx) throws ServiceManager.ServiceNotFoundException {
                        IBinder b = ServiceManager.getService(VivoContext.FINGERPRINTUI_SERVICE);
                        Class<?>[] paramsType = {Context.class, IBinder.class};
                        if (b == null) {
                            return null;
                        }
                        return VivoSystemServiceRegistry.createNewInstance(cls, paramsType, ctx.getOuterContext(), b);
                    }
                });
            } catch (ClassNotFoundException e) {
                VLog.e(TAG, "Failure to register service for fingerprint", e);
            }
            Class<Object> castManagerClazz = Class.forName("vivo.app.vivocast.VivoCastManager");
            SystemServiceRegistry.registerService(VivoContext.VIVO_CAST_SERVICE, castManagerClazz, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.5
                AnonymousClass5() {
                }

                @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                public Object createService(ContextImpl ctx) {
                    try {
                        Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("vivo.app.vivocast.VivoCastManager");
                        return cons[0].newInstance(ctx.getOuterContext());
                    } catch (Throwable e2) {
                        VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoCastManager", e2);
                        return null;
                    }
                }
            });
            PathClassLoader sLoader = new PathClassLoader("system/framework/services.jar", SystemServiceRegistry.class.getClassLoader());
            Class<Object> getClass = Class.forName("com.android.server.media.VivoMediaResourceManager", false, sLoader);
            if (getClass != null) {
                SystemServiceRegistry.registerService("vivo_media_resource_service", getClass, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.6
                    final /* synthetic */ Class val$getClass;

                    AnonymousClass6(Class getClass2) {
                        cls = getClass2;
                    }

                    @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                    public Object createService(ContextImpl ctx) throws SecurityException {
                        try {
                            Constructor<?>[] cons = cls.getConstructors();
                            return cons[0].newInstance(ctx);
                        } catch (Exception e2) {
                            VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoMediaResourceManager", e2);
                            return null;
                        }
                    }
                });
            }
            if (MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.YES))) {
                PathClassLoader wifiExManagerLoader = new PathClassLoader("system/framework/vivo-service-wifi-ex.jar", SystemServiceRegistry.class.getClassLoader());
                Class<Object> vivoWifiExManagerClass = Class.forName("com.vivo.wifi.VivoWifiExManager", false, wifiExManagerLoader);
                if (vivoWifiExManagerClass != null) {
                    SystemServiceRegistry.registerService("vivo_wifiex_service", vivoWifiExManagerClass, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.7
                        final /* synthetic */ Class val$vivoWifiExManagerClass;

                        AnonymousClass7(Class vivoWifiExManagerClass2) {
                            cls = vivoWifiExManagerClass2;
                        }

                        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                        public Object createService(ContextImpl ctx) throws SecurityException {
                            try {
                                Constructor<?>[] cons = cls.getConstructors();
                                return cons[0].newInstance(ctx);
                            } catch (Exception e2) {
                                VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoWifiExManager", e2);
                                return null;
                            }
                        }
                    });
                }
            }
            Class<Object> displayStateManagerClazz = Class.forName("android.hardware.display.VivoDisplayStateManager");
            if (displayStateManagerClazz != null) {
                SystemServiceRegistry.registerService(VivoContext.VIVO_DISPLAY_STATE_SERVICE, displayStateManagerClazz, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.8
                    AnonymousClass8() {
                    }

                    @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                    public Object createService(ContextImpl ctx) {
                        try {
                            Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("android.hardware.display.VivoDisplayStateManager");
                            return cons[0].newInstance(ctx.getOuterContext(), ctx.mMainThread.getHandler());
                        } catch (Throwable e2) {
                            VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoDisplayStateManager", e2);
                            return null;
                        }
                    }
                });
            }
            Class<Object> vlightManagerClazz = Class.forName("com.vivo.framework.vivolight.VivoLightManager");
            if (vlightManagerClazz != null) {
                SystemServiceRegistry.registerService(VivoContext.VLIGHT_MANAGER_SERVICE, vlightManagerClazz, new SystemServiceRegistry.CachedServiceFetcher<Object>() { // from class: android.app.VivoSystemServiceRegistry.9
                    AnonymousClass9() {
                    }

                    @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                    public Object createService(ContextImpl ctx) {
                        return VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoLightManager();
                    }
                });
            }
            SystemServiceRegistry.registerService(VivoContext.CROSS_DEVICE_SERVICE, CrossDeviceManager.class, new SystemServiceRegistry.CachedServiceFetcher<CrossDeviceManager>() { // from class: android.app.VivoSystemServiceRegistry.10
                AnonymousClass10() {
                }

                @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
                public CrossDeviceManager createService(ContextImpl ctx) {
                    return new CrossDeviceManager();
                }
            });
        } catch (Throwable e2) {
            VSlog.e(TAG, "Failure register VivoSystemService", e2);
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$1 */
    class AnonymousClass1 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        AnonymousClass1() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            try {
                Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("com.vivo.services.motion.MotionRecognitionManager");
                VLog.e(VivoSystemServiceRegistry.TAG, "registerService MOTION_RECONGNITION_SERVICE success!");
                return cons[1].newInstance(ctx.mMainThread.getHandler().getLooper());
            } catch (Throwable e) {
                VLog.e(VivoSystemServiceRegistry.TAG, "Failure register MotionRecognitionManager = " + e);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$2 */
    class AnonymousClass2 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        AnonymousClass2() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            try {
                Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("com.vivo.framework.scenerecognize.SceneRecognizeManager");
                VLog.e(VivoSystemServiceRegistry.TAG, "registerService scene recognize");
                return cons[0].newInstance(ctx.getOuterContext(), ctx.mMainThread.getHandler().getLooper());
            } catch (Throwable e) {
                VLog.e(VivoSystemServiceRegistry.TAG, "Failure register SceneRecognizeManager = " + e);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$3 */
    class AnonymousClass3 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        final /* synthetic */ Class val$analysisClazz;

        AnonymousClass3(Class analysisClazz2) {
            cls = analysisClazz2;
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            return VivoSystemServiceRegistry.invokeStaticMethod(cls, "get", new Object[0]);
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$4 */
    class AnonymousClass4 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        final /* synthetic */ Class val$fingerprintuiClazz;

        AnonymousClass4(Class fingerprintuiClazz2) {
            cls = fingerprintuiClazz2;
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) throws ServiceManager.ServiceNotFoundException {
            IBinder b = ServiceManager.getService(VivoContext.FINGERPRINTUI_SERVICE);
            Class<?>[] paramsType = {Context.class, IBinder.class};
            if (b == null) {
                return null;
            }
            return VivoSystemServiceRegistry.createNewInstance(cls, paramsType, ctx.getOuterContext(), b);
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$5 */
    class AnonymousClass5 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        AnonymousClass5() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            try {
                Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("vivo.app.vivocast.VivoCastManager");
                return cons[0].newInstance(ctx.getOuterContext());
            } catch (Throwable e2) {
                VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoCastManager", e2);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$6 */
    class AnonymousClass6 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        final /* synthetic */ Class val$getClass;

        AnonymousClass6(Class getClass2) {
            cls = getClass2;
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) throws SecurityException {
            try {
                Constructor<?>[] cons = cls.getConstructors();
                return cons[0].newInstance(ctx);
            } catch (Exception e2) {
                VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoMediaResourceManager", e2);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$7 */
    class AnonymousClass7 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        final /* synthetic */ Class val$vivoWifiExManagerClass;

        AnonymousClass7(Class vivoWifiExManagerClass2) {
            cls = vivoWifiExManagerClass2;
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) throws SecurityException {
            try {
                Constructor<?>[] cons = cls.getConstructors();
                return cons[0].newInstance(ctx);
            } catch (Exception e2) {
                VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoWifiExManager", e2);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$8 */
    class AnonymousClass8 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        AnonymousClass8() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            try {
                Constructor<?>[] cons = VivoSystemServiceRegistry.getServiceConstructor("android.hardware.display.VivoDisplayStateManager");
                return cons[0].newInstance(ctx.getOuterContext(), ctx.mMainThread.getHandler());
            } catch (Throwable e2) {
                VSlog.e(VivoSystemServiceRegistry.TAG, "Failure register VivoDisplayStateManager", e2);
                return null;
            }
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$9 */
    class AnonymousClass9 extends SystemServiceRegistry.CachedServiceFetcher<Object> {
        AnonymousClass9() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public Object createService(ContextImpl ctx) {
            return VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoLightManager();
        }
    }

    /* renamed from: android.app.VivoSystemServiceRegistry$10 */
    class AnonymousClass10 extends SystemServiceRegistry.CachedServiceFetcher<CrossDeviceManager> {
        AnonymousClass10() {
        }

        @Override // android.app.SystemServiceRegistry.CachedServiceFetcher
        public CrossDeviceManager createService(ContextImpl ctx) {
            return new CrossDeviceManager();
        }
    }

    public static Constructor<?>[] getServiceConstructor(String className) throws ClassNotFoundException, SecurityException {
        Class<?> mangerClass = Class.forName(className);
        Constructor<?>[] cons = mangerClass.getConstructors();
        return cons;
    }

    public static Object createNewInstance(Class<?> clazz, Object... params) {
        try {
            int numParam = params.length;
            Class<?>[] paramType = new Class[numParam];
            for (int i = 0; i < numParam; i++) {
                paramType[i] = params[i].getClass();
            }
            return createNewInstance(clazz, paramType, params);
        } catch (Exception e) {
            VLog.e(TAG, "Failed to createNewInstance for " + clazz.getName(), e);
            return null;
        }
    }

    public static Object createNewInstance(Class<?> clazz, Class<?>[] paramType, Object... params) throws NoSuchMethodException, SecurityException {
        try {
            Constructor constructor = clazz.getDeclaredConstructor(paramType);
            constructor.setAccessible(true);
            return constructor.newInstance(params);
        } catch (Exception e) {
            VLog.e(TAG, "Failed to createNewInstance for " + clazz.getName(), e);
            return null;
        }
    }

    public static Object invokeStaticMethod(Class<?> clazz, String methodName, Object... params) throws NoSuchMethodException, SecurityException {
        try {
            int numParam = params.length;
            Class<?>[] paramType = new Class[numParam];
            for (int i = 0; i < numParam; i++) {
                if (params[i].getClass() == Integer.class) {
                    paramType[i] = Integer.TYPE;
                } else if (params[i].getClass() == Float.class) {
                    paramType[i] = Float.TYPE;
                } else if (params[i].getClass() == Double.class) {
                    paramType[i] = Double.TYPE;
                } else if (params[i].getClass() == Long.class) {
                    paramType[i] = Long.TYPE;
                } else if (params[i].getClass() == Boolean.class) {
                    paramType[i] = Boolean.TYPE;
                } else {
                    paramType[i] = params[i].getClass();
                }
            }
            Method method = clazz.getDeclaredMethod(methodName, paramType);
            method.setAccessible(true);
            return method.invoke(null, params);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            VLog.e(TAG, "Failed to invokeStaticMethod, class: " + clazz.getName() + ", method: " + methodName, e);
            return null;
        }
    }
}
