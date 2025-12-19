package android.os.ufw;

import android.app.ActivityThread;
import android.app.AppWatchdog;
import android.app.appsecurity.IUAppSecurityManager;
import android.app.appsecurity.UAppSecurityManager;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.ResourcesImpl;
import android.graphics.UnisocSaveBitmapToFile;
import android.mtp.UnisocMtpDatabase;
import android.os.DefaultBinderTracker;
import android.util.DisplayMetrics;
import android.util.Slog;
import android.util.UnisocSampleManager;
import android.util.WmTraceFileInterceptor;
import android.view.Display;
import android.view.DisplayAdjustments;
import android.view.IWindowSession;
import android.view.TransactionCallerTracer;
import android.view.TransactionOpHelper;
import android.view.TransactionTrackHelper;
import android.view.UltraViewDebugConfig;
import android.view.UniViewRootImplUtils;
import android.view.UnisocChoreographer;
import android.view.UnisocSetBitmapFactoryDebug;
import android.view.ViewRootImpl;
import android.view.WindowlessWindowLayout;
import android.widget.UFwScroller;
import dalvik.system.PathClassLoader;
import java.io.File;

/* loaded from: classes3.dex */
public class UltraFrameworkComponentFactory {
    private static final String TAG = UltraFrameworkComponentFactory.class.getSimpleName();
    private static UltraFrameworkComponentFactory sInstance;

    public static UltraFrameworkComponentFactory getInstance() throws ClassNotFoundException {
        if (sInstance == null) {
            try {
                Class<?> clazz = Class.forName("android.os.ufw.UltraFrameworkComponentFactoryImpl");
                if (clazz == null) {
                    PathClassLoader classLoader = new PathClassLoader("/system_ext/framework/ultra-framework.jar", ClassLoader.getSystemClassLoader());
                    clazz = classLoader.loadClass("android.os.ufw.UltraFrameworkComponentFactoryImpl");
                }
                sInstance = (UltraFrameworkComponentFactory) clazz.newInstance();
            } catch (Exception e) {
                Slog.e(TAG, "Failed to create UltraFrameworkComponentFactoryImpl", e);
                sInstance = new UltraFrameworkComponentFactory();
            }
        }
        return sInstance;
    }

    public ResourcesImpl makeResourcesImpl(AssetManager assets, DisplayMetrics metrics, Configuration config, DisplayAdjustments displayAdjustments) {
        return new ResourcesImpl(assets, metrics, config, displayAdjustments);
    }

    public UnisocChoreographer makeUnisocChoreographer() {
        return new UnisocChoreographer();
    }

    public UFwScroller makeUFwScroller(Context context) {
        return new UFwScroller(context);
    }

    public UnisocMtpDatabase makeUnisocMtpDatabase() {
        return UnisocMtpDatabase.getInstance();
    }

    public UnisocSampleManager makeUnisocSampleManager() {
        return new UnisocSampleManager();
    }

    public UniViewRootImplUtils makeUniViewRootImplUtils() {
        return new UniViewRootImplUtils();
    }

    public UltraViewDebugConfig makeUltraViewDebugConfig() {
        return new UltraViewDebugConfig();
    }

    public UnisocSetBitmapFactoryDebug makeUnisocSetBitmapFactoryDebug() {
        return new UnisocSetBitmapFactoryDebug();
    }

    public UnisocSaveBitmapToFile makeUnisocSaveBitmapToFile() {
        return new UnisocSaveBitmapToFile();
    }

    public ViewRootImpl makeViewRootImpl(Context context, Display display) {
        return new ViewRootImpl(context, display);
    }

    public ViewRootImpl makeViewRootImpl(Context context, Display display, IWindowSession session, WindowlessWindowLayout windowLayout) {
        return new ViewRootImpl(context, display, session, windowLayout);
    }

    public WmTraceFileInterceptor makeWmTraceFileInterceptor(File file) {
        return new WmTraceFileInterceptor(file);
    }

    public DefaultBinderTracker makeUnisocBinderTracker() {
        return DefaultBinderTracker.getInstance();
    }

    public TransactionCallerTracer makeTransactionCallerTracer() {
        return new TransactionCallerTracer.Empty();
    }

    public AppWatchdog makeAppWatchdog(ActivityThread context) {
        return new AppWatchdog(context);
    }

    public TransactionTrackHelper makeTransactionTrackHelper() {
        return new TransactionTrackHelper();
    }

    public TransactionOpHelper makeTransactionOpHelper() {
        return new TransactionOpHelper();
    }

    public ResLeakDetector makeResLeakDetector(Context context, boolean isSystem) {
        return null;
    }

    public UAppSecurityManager makeUAppSecurityManager(Context context, IUAppSecurityManager uAppSecurityManager) {
        return new UAppSecurityManager(context, uAppSecurityManager);
    }
}
