package android.app;

import android.Manifest;
import android.annotation.SystemApi;
import android.app.ILocalWallpaperColorConsumer;
import android.app.IWallpaperManagerCallback;
import android.app.WallpaperManager;
import android.app.compat.CompatChanges;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadSystemException;
import android.os.Debug;
import android.os.Environment;
import android.os.FileUtils;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import android.util.Log;
import android.util.MathUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.WindowManagerGlobal;
import com.android.internal.R;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import libcore.io.IoUtils;
import vivo.app.vivolight.VivoLightRecord;

/* loaded from: classes.dex */
public class WallpaperManager {
    public static final String ACTION_CHANGE_LIVE_WALLPAPER = "android.service.wallpaper.CHANGE_LIVE_WALLPAPER";
    public static final String ACTION_CROP_AND_SET_WALLPAPER = "android.service.wallpaper.CROP_AND_SET_WALLPAPER";
    public static final String ACTION_LIVE_WALLPAPER_CHOOSER = "android.service.wallpaper.LIVE_WALLPAPER_CHOOSER";
    public static final String COMMAND_DISPLAY_SWITCH = "android.wallpaper.displayswitch";
    public static final String COMMAND_DROP = "android.home.drop";
    public static final String COMMAND_FREEZE = "android.wallpaper.freeze";
    public static final String COMMAND_GOING_TO_SLEEP = "android.wallpaper.goingtosleep";
    public static final String COMMAND_KEYGUARD_GOING_AWAY = "android.wallpaper.keyguardgoingaway";
    public static final String COMMAND_REAPPLY = "android.wallpaper.reapply";
    public static final String COMMAND_SECONDARY_TAP = "android.wallpaper.secondaryTap";
    public static final String COMMAND_TAP = "android.wallpaper.tap";
    public static final String COMMAND_UNFREEZE = "android.wallpaper.unfreeze";
    public static final String COMMAND_WAKING_UP = "android.wallpaper.wakingup";
    private static final boolean DEBUG = false;
    public static final String EXTRA_FROM_FOREGROUND_APP = "android.service.wallpaper.extra.FROM_FOREGROUND_APP";
    public static final String EXTRA_LIVE_WALLPAPER_COMPONENT = "android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT";
    public static final String EXTRA_NEW_WALLPAPER_ID = "android.service.wallpaper.extra.ID";
    public static final int FLAG_LOCK = 2;
    public static final int FLAG_LOCK_SHOW = 2;
    public static final int FLAG_SECONDLOCK_SHOW = 8;
    public static final int FLAG_SECONDSYSTEM_SHOW = 4;
    public static final int FLAG_SYSTEM = 1;
    public static final int FLAG_SYSTEM_SHOW = 1;
    public static final int FLAG_WALLPAPER_KIND_REPLACEALL = 3;
    public static final int FLAG_WALLPAPER_KIND_REPLACELOCK = 2;
    public static final int FLAG_WALLPAPER_KIND_REPLACESYSTEM = 1;
    public static final int FOLDER_FLAG_LOCK_AUXILIARY = -2147483646;
    public static final int FOLDER_FLAG_LOCK_MAIN = 1073741826;
    public static final int FOLDER_FLAG_MASK_AUXILIARY = Integer.MIN_VALUE;
    public static final int FOLDER_FLAG_MASK_MAIN = 1073741824;
    public static final int FOLDER_FLAG_SHIFT = 30;
    public static final int FOLDER_FLAG_SYSTEM_AUXILIARY = -2147483647;
    public static final int FOLDER_FLAG_SYSTEM_MAIN = 1073741825;
    public static final int LANDSCAPE = 1;
    private static final long MIN_UPDATE_DIM_TIME = 2000;
    public static final int ORIENTATION_UNKNOWN = -1;
    public static final int PORTRAIT = 0;
    private static final String PROP_LOCK_WALLPAPER = "ro.config.lock_wallpaper";
    private static final String PROP_WALLPAPER = "ro.config.wallpaper";
    private static final String PROP_WALLPAPER_COMPONENT = "ro.config.wallpaper_component";
    static final long RETURN_DEFAULT_ON_SECURITY_EXCEPTION = 239784307;
    public static final int SQUARE_LANDSCAPE = 3;
    public static final int SQUARE_PORTRAIT = 2;
    static final long THROW_ON_SECURITY_EXCEPTION = 237508058;
    private static final String VALUE_CMF_COLOR;
    private static final String WALLPAPER_CMF_PATH = "/wallpaper/image/";
    public static final String WALLPAPER_PREVIEW_META_DATA = "android.wallpaper.preview";
    private static final Bitmap[] sCachedBlurWallpaper;
    private static Globals sGlobals;
    private static Boolean sIsMultiCropEnabled;
    private static final Object sSync;
    private static IVivoWallpaperManager sVivoWallpaperManager;
    private final ColorManagementProxy mCmProxy;
    private final Context mContext;
    private float mLastDimAmount;
    private long mLastDimUpdateTime;
    private float mWallpaperXStep;
    private float mWallpaperYStep;
    private final boolean mWcgEnabled;
    private static String TAG = "WallpaperManager";
    private static float sWallpaperXOffset = 0.0f;
    private static float sWallpaperYOffset = 0.0f;
    private static final RectF LOCAL_COLOR_BOUNDS = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    public interface LocalWallpaperColorConsumer {
        void onColorsChanged(RectF rectF, WallpaperColors wallpaperColors);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScreenOrientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SetWallpaperFlags {
    }

    static {
        IVivoWallpaperManager iVivoWallpaperManagerCreateVivoWallpaperManager;
        if (VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null) {
            iVivoWallpaperManagerCreateVivoWallpaperManager = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoWallpaperManager();
        } else {
            iVivoWallpaperManagerCreateVivoWallpaperManager = null;
        }
        sVivoWallpaperManager = iVivoWallpaperManagerCreateVivoWallpaperManager;
        VALUE_CMF_COLOR = SystemProperties.get("ro.boot.hardware.color");
        sSync = new Object[0];
        sIsMultiCropEnabled = null;
        sCachedBlurWallpaper = new Bitmap[2];
    }

    public static int getOrientation(Point screenSize) {
        float ratio = screenSize.x / screenSize.y;
        if (ratio >= 1.3333334f) {
            return 1;
        }
        if (ratio > 1.0f) {
            return 3;
        }
        return ratio > 0.75f ? 2 : 0;
    }

    public static int getRotatedOrientation(int orientation) {
        switch (orientation) {
            case 0:
                return 1;
            case 1:
                return 0;
            case 2:
                return 3;
            case 3:
                return 2;
            default:
                return -1;
        }
    }

    static class FastBitmapDrawable extends Drawable {
        private final Bitmap mBitmap;
        private int mDrawLeft;
        private int mDrawTop;
        private final int mHeight;
        private final Paint mPaint;
        private final int mWidth;

        /* synthetic */ FastBitmapDrawable(Bitmap bitmap, FastBitmapDrawableIA fastBitmapDrawableIA) {
            this(bitmap);
        }

        private FastBitmapDrawable(Bitmap bitmap) {
            this.mBitmap = bitmap;
            this.mWidth = bitmap.getWidth();
            this.mHeight = bitmap.getHeight();
            setBounds(0, 0, this.mWidth, this.mHeight);
            this.mPaint = new Paint();
            this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawBitmap(this.mBitmap, this.mDrawLeft, this.mDrawTop, this.mPaint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int left, int top, int right, int bottom) {
            this.mDrawLeft = (((right - left) - this.mWidth) / 2) + left;
            this.mDrawTop = (((bottom - top) - this.mHeight) / 2) + top;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            throw new UnsupportedOperationException("Not supported with this drawable");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Not supported with this drawable");
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean dither) {
            throw new UnsupportedOperationException("Not supported with this drawable");
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean filter) {
            throw new UnsupportedOperationException("Not supported with this drawable");
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.mWidth;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.mHeight;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return this.mWidth;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return this.mHeight;
        }
    }

    private static class CachedWallpaper {
        final Bitmap mCachedWallpaper;
        final int mCachedWallpaperUserId;
        final int mWhich;

        CachedWallpaper(Bitmap cachedWallpaper, int cachedWallpaperUserId, int which) {
            this.mCachedWallpaper = cachedWallpaper;
            this.mCachedWallpaperUserId = cachedWallpaperUserId;
            this.mWhich = which;
        }

        boolean isValid(int userId, int which) {
            return userId == this.mCachedWallpaperUserId && which == this.mWhich && !this.mCachedWallpaper.isRecycled();
        }
    }

    static class Globals extends IWallpaperManagerCallback.Stub {
        private CachedWallpaper mCachedWallpaper;
        private boolean mColorCallbackRegistered;
        private Bitmap mDefaultWallpaper;
        private Handler mMainLooperHandler;
        private final IWallpaperManager mService;
        private final ArrayList<Pair<OnColorsChangedListener, Handler>> mColorListeners = new ArrayList<>();
        private ArrayMap<LocalWallpaperColorConsumer, ArraySet<RectF>> mLocalColorCallbackAreas = new ArrayMap<>();
        private ILocalWallpaperColorConsumer mLocalColorCallback = new ILocalWallpaperColorConsumer.Stub() { // from class: android.app.WallpaperManager.Globals.1
            AnonymousClass1() {
            }

            @Override // android.app.ILocalWallpaperColorConsumer
            public void onColorsChanged(RectF area, WallpaperColors colors) {
                for (LocalWallpaperColorConsumer callback : Globals.this.mLocalColorCallbackAreas.keySet()) {
                    ArraySet<RectF> areas = (ArraySet) Globals.this.mLocalColorCallbackAreas.get(callback);
                    if (areas != null && areas.contains(area)) {
                        callback.onColorsChanged(area, colors);
                    }
                }
            }
        };

        /* renamed from: android.app.WallpaperManager$Globals$1 */
        class AnonymousClass1 extends ILocalWallpaperColorConsumer.Stub {
            AnonymousClass1() {
            }

            @Override // android.app.ILocalWallpaperColorConsumer
            public void onColorsChanged(RectF area, WallpaperColors colors) {
                for (LocalWallpaperColorConsumer callback : Globals.this.mLocalColorCallbackAreas.keySet()) {
                    ArraySet<RectF> areas = (ArraySet) Globals.this.mLocalColorCallbackAreas.get(callback);
                    if (areas != null && areas.contains(area)) {
                        callback.onColorsChanged(area, colors);
                    }
                }
            }
        }

        Globals(IWallpaperManager service, Looper looper) {
            this.mService = service;
            this.mMainLooperHandler = new Handler(looper);
            forgetLoadedWallpaper();
        }

        /* renamed from: android.app.WallpaperManager$Globals$2 */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Globals.this.forgetLoadedWallpaper();
            }
        }

        @Override // android.app.IWallpaperManagerCallback
        public void onWallpaperChanged() {
            new Thread(new Runnable() { // from class: android.app.WallpaperManager.Globals.2
                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Globals.this.forgetLoadedWallpaper();
                }
            }).start();
        }

        public void addOnColorsChangedListener(OnColorsChangedListener callback, Handler handler, int userId, int displayId) {
            synchronized (this) {
                if (!this.mColorCallbackRegistered) {
                    try {
                        this.mService.registerWallpaperColorsCallback(this, userId, displayId);
                        this.mColorCallbackRegistered = true;
                    } catch (RemoteException e) {
                        Log.w(WallpaperManager.TAG, "Can't register for color updates", e);
                    }
                    this.mColorListeners.add(new Pair<>(callback, handler));
                } else {
                    this.mColorListeners.add(new Pair<>(callback, handler));
                }
            }
        }

        public void addOnColorsChangedListener(LocalWallpaperColorConsumer callback, List<RectF> regions, int which, int userId, int displayId) {
            synchronized (this) {
                for (RectF area : regions) {
                    ArraySet<RectF> areas = this.mLocalColorCallbackAreas.get(callback);
                    if (areas == null) {
                        areas = new ArraySet<>();
                        this.mLocalColorCallbackAreas.put(callback, areas);
                    }
                    areas.add(area);
                }
                try {
                    this.mService.addOnLocalColorsChangedListener(this.mLocalColorCallback, regions, which, userId, displayId);
                } catch (RemoteException e) {
                    Log.e(WallpaperManager.TAG, "Can't register for local color updates", e);
                }
            }
        }

        public void removeOnColorsChangedListener(LocalWallpaperColorConsumer callback, int which, int userId, int displayId) {
            synchronized (this) {
                ArraySet<RectF> removeAreas = this.mLocalColorCallbackAreas.remove(callback);
                if (removeAreas != null && removeAreas.size() != 0) {
                    for (LocalWallpaperColorConsumer cb : this.mLocalColorCallbackAreas.keySet()) {
                        ArraySet<RectF> areas = this.mLocalColorCallbackAreas.get(cb);
                        if (areas != null && cb != callback) {
                            removeAreas.removeAll((ArraySet<? extends RectF>) areas);
                        }
                    }
                    try {
                        if (removeAreas.size() > 0) {
                            this.mService.removeOnLocalColorsChangedListener(this.mLocalColorCallback, new ArrayList(removeAreas), which, userId, displayId);
                        }
                    } catch (RemoteException e) {
                        Log.e(WallpaperManager.TAG, "Can't unregister for local color updates", e);
                    }
                }
            }
        }

        public void removeOnColorsChangedListener(final OnColorsChangedListener callback, int userId, int displayId) {
            synchronized (this) {
                this.mColorListeners.removeIf(new Predicate() { // from class: android.app.WallpaperManager$Globals$$ExternalSyntheticLambda2
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return WallpaperManager.Globals.lambda$removeOnColorsChangedListener$0(callback, (Pair) obj);
                    }
                });
                if (this.mColorListeners.size() == 0 && this.mColorCallbackRegistered) {
                    this.mColorCallbackRegistered = false;
                    try {
                        this.mService.unregisterWallpaperColorsCallback(this, userId, displayId);
                    } catch (RemoteException e) {
                        Log.w(WallpaperManager.TAG, "Can't unregister color updates", e);
                    }
                }
            }
        }

        static /* synthetic */ boolean lambda$removeOnColorsChangedListener$0(OnColorsChangedListener callback, Pair pair) {
            return pair.first == callback;
        }

        @Override // android.app.IWallpaperManagerCallback
        public void onWallpaperColorsChanged(final WallpaperColors colors, final int which, final int userId) {
            Handler handler;
            synchronized (this) {
                Iterator<Pair<OnColorsChangedListener, Handler>> it = this.mColorListeners.iterator();
                while (it.hasNext()) {
                    final Pair<OnColorsChangedListener, Handler> listener = it.next();
                    Handler handler2 = listener.second;
                    if (listener.second != null) {
                        handler = handler2;
                    } else {
                        Handler handler3 = this.mMainLooperHandler;
                        handler = handler3;
                    }
                    handler.post(new Runnable() { // from class: android.app.WallpaperManager$Globals$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$onWallpaperColorsChanged$1(listener, colors, which, userId);
                        }
                    });
                }
            }
        }

        public /* synthetic */ void lambda$onWallpaperColorsChanged$1(Pair listener, WallpaperColors colors, int which, int userId) {
            boolean stillExists;
            synchronized (WallpaperManager.sGlobals) {
                stillExists = this.mColorListeners.contains(listener);
            }
            if (stillExists) {
                ((OnColorsChangedListener) listener.first).onColorsChanged(colors, which, userId);
            }
        }

        WallpaperColors getWallpaperColors(int which, int userId, int displayId) {
            WallpaperManager.checkExactlyOneWallpaperFlagSet(which);
            try {
                return this.mService.getWallpaperColors(which, userId, displayId);
            } catch (RemoteException e) {
                return null;
            }
        }

        public Bitmap peekWallpaperBitmap(Context context, boolean returnDefault, int which, ColorManagementProxy cmProxy) {
            return peekWallpaperBitmap(context, returnDefault, which, context.getUserId(), false, cmProxy);
        }

        public Bitmap peekWallpaperBitmap(Context context, boolean returnDefault, int which, int userId, boolean hardware, ColorManagementProxy cmProxy) throws Throwable {
            if (this.mService != null) {
                try {
                    try {
                        Trace.beginSection("WPMS.isWallpaperSupported");
                        if (!this.mService.isWallpaperSupported(context.getOpPackageName())) {
                            return null;
                        }
                    } finally {
                    }
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            synchronized (this) {
                if (this.mCachedWallpaper != null && this.mCachedWallpaper.isValid(userId, which) && context.checkSelfPermission(Manifest.permission.READ_WALLPAPER_INTERNAL) == 0) {
                    return this.mCachedWallpaper.mCachedWallpaper;
                }
                this.mCachedWallpaper = null;
                Bitmap currentWallpaper = null;
                try {
                    try {
                        Trace.beginSection("WPMS.getCurrentWallpaperLocked");
                        currentWallpaper = getCurrentWallpaperLocked(context, which, userId, hardware, cmProxy);
                    } catch (OutOfMemoryError e2) {
                        Log.w(WallpaperManager.TAG, "Out of memory loading the current wallpaper: " + e2);
                    } catch (SecurityException e3) {
                        if (CompatChanges.isChangeEnabled(WallpaperManager.RETURN_DEFAULT_ON_SECURITY_EXCEPTION) && !CompatChanges.isChangeEnabled(WallpaperManager.THROW_ON_SECURITY_EXCEPTION)) {
                            Log.w(WallpaperManager.TAG, "No permission to access wallpaper, returning default wallpaper to avoid crashing legacy app.");
                            return getDefaultWallpaper(context, 1);
                        }
                        if (context.getApplicationInfo().targetSdkVersion >= 27) {
                            throw e3;
                        }
                        Log.w(WallpaperManager.TAG, "No permission to access wallpaper, suppressing exception to avoid crashing legacy app.");
                    }
                    if (currentWallpaper != null) {
                        this.mCachedWallpaper = new CachedWallpaper(currentWallpaper, userId, which);
                        return currentWallpaper;
                    }
                    if (returnDefault || (which == 2 && isStaticWallpaper(2))) {
                        return getDefaultWallpaper(context, which);
                    }
                    return null;
                } finally {
                }
            }
        }

        public Rect peekWallpaperDimensions(Context context, boolean returnDefault, int which, int userId) throws Throwable {
            if (this.mService != null) {
                try {
                    if (!this.mService.isWallpaperSupported(context.getOpPackageName())) {
                        return new Rect();
                    }
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            Rect dimensions = null;
            synchronized (this) {
                try {
                    Bundle params = new Bundle();
                    try {
                        ParcelFileDescriptor pfd = this.mService.getWallpaperWithFeature(context.getOpPackageName(), context.getAttributionTag(), this, which, params, userId, true);
                        if (pfd != null) {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFileDescriptor(pfd.getFileDescriptor(), null, options);
                                dimensions = new Rect(0, 0, options.outWidth, options.outHeight);
                            } finally {
                            }
                        }
                        if (pfd != null) {
                            pfd.close();
                        }
                    } catch (RemoteException ex) {
                        Log.w(WallpaperManager.TAG, "peek wallpaper dimensions failed", ex);
                    } catch (IOException e2) {
                    }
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
            if (dimensions == null || dimensions.width() == 0 || dimensions.height() == 0) {
                if (!returnDefault) {
                    if (which == 2) {
                        if (!isStaticWallpaper(2)) {
                            return dimensions;
                        }
                    }
                }
                InputStream is = WallpaperManager.openDefaultWallpaper(context, which);
                if (is != null) {
                    try {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeStream(is, null, options2);
                        return new Rect(0, 0, options2.outWidth, options2.outHeight);
                    } finally {
                        IoUtils.closeQuietly(is);
                    }
                }
                return dimensions;
            }
            return dimensions;
        }

        void forgetLoadedWallpaper() {
            synchronized (this) {
                this.mCachedWallpaper = null;
                this.mDefaultWallpaper = null;
            }
        }

        private Bitmap getCurrentWallpaperLocked(Context context, int which, int userId, final boolean hardware, final ColorManagementProxy cmProxy) throws Throwable {
            ParcelFileDescriptor pfd;
            ImageDecoder.Source src;
            if (this.mService == null) {
                Log.w(WallpaperManager.TAG, "WallpaperService not running");
                return null;
            }
            try {
                Bundle params = new Bundle();
                try {
                    Trace.beginSection("WPMS.getWallpaperWithFeature_" + which);
                    pfd = this.mService.getWallpaperWithFeature(context.getOpPackageName(), context.getAttributionTag(), this, which, params, userId, true);
                    Trace.endSection();
                } catch (RemoteException e) {
                    e = e;
                    throw e.rethrowFromSystemServer();
                }
                try {
                    if (pfd == null) {
                        return null;
                    }
                    try {
                        InputStream is = new ParcelFileDescriptor.AutoCloseInputStream(pfd);
                        try {
                            try {
                                src = ImageDecoder.createSource(context.getResources(), is);
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(src, new ImageDecoder.OnHeaderDecodedListener() { // from class: android.app.WallpaperManager$Globals$$ExternalSyntheticLambda0
                                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                                        WallpaperManager.Globals.lambda$getCurrentWallpaperLocked$2(hardware, cmProxy, imageDecoder, imageInfo, source);
                                    }
                                });
                                is.close();
                                return bitmapDecodeBitmap;
                            } catch (Throwable th2) {
                                th = th2;
                                Throwable th3 = th;
                                try {
                                    is.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (IOException | ArrayIndexOutOfBoundsException | OutOfMemoryError e2) {
                            e = e2;
                            Log.w(WallpaperManager.TAG, "Can't decode file", e);
                            return null;
                        }
                    } catch (IOException | ArrayIndexOutOfBoundsException | OutOfMemoryError e3) {
                        e = e3;
                    }
                } catch (RemoteException e4) {
                    e = e4;
                    throw e.rethrowFromSystemServer();
                }
            } catch (RemoteException e5) {
                e = e5;
            }
        }

        static /* synthetic */ void lambda$getCurrentWallpaperLocked$2(boolean hardware, ColorManagementProxy cmProxy, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
            decoder.setMutableRequired(!hardware);
            if (cmProxy != null) {
                cmProxy.doColorManagement(decoder, info);
            }
        }

        private Bitmap getDefaultWallpaper(Context context, int which) throws IOException {
            Trace.beginSection("WPMS.getDefaultWallpaper_" + which);
            Bitmap defaultWallpaper = this.mDefaultWallpaper;
            if (defaultWallpaper == null || defaultWallpaper.isRecycled()) {
                defaultWallpaper = null;
                Trace.beginSection("WPMS.openDefaultWallpaper");
                try {
                    InputStream is = WallpaperManager.openDefaultWallpaper(context, which);
                    try {
                        Trace.endSection();
                        if (is != null) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            Trace.beginSection("WPMS.decodeStream");
                            defaultWallpaper = BitmapFactory.decodeStream(is, null, options);
                            Trace.endSection();
                        }
                        if (is != null) {
                            is.close();
                        }
                    } catch (Throwable th) {
                        if (is != null) {
                            try {
                                is.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException | OutOfMemoryError e) {
                    Log.w(WallpaperManager.TAG, "Can't decode stream", e);
                }
            }
            synchronized (this) {
                this.mDefaultWallpaper = defaultWallpaper;
            }
            Trace.endSection();
            return defaultWallpaper;
        }

        private boolean isStaticWallpaper(int which) {
            if (this.mService == null) {
                Log.w(WallpaperManager.TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            try {
                return this.mService.isStaticWallpaper(which);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }

        public boolean isFoldable() {
            if (this.mService != null) {
                try {
                    return this.mService.isFoldable();
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            return false;
        }
    }

    static void initGlobals(IWallpaperManager service, Looper looper) {
        synchronized (sSync) {
            if (sGlobals == null) {
                sGlobals = new Globals(service, looper);
            }
        }
    }

    WallpaperManager(IWallpaperManager service, Context context, Handler handler) {
        this.mWallpaperXStep = -1.0f;
        this.mWallpaperYStep = -1.0f;
        this.mLastDimAmount = -1.0f;
        this.mLastDimUpdateTime = 0L;
        this.mContext = context;
        if (service != null) {
            initGlobals(service, context.getMainLooper());
        }
        boolean supportWideColor = "2.0".equals(FtFeature.getFeatureAttribute("vivo.hardware.color.management", "version", "1.0"));
        this.mWcgEnabled = supportWideColor && context.getResources().getConfiguration().isScreenWideColorGamut() && context.getResources().getBoolean(R.bool.config_enableWcgMode);
        this.mCmProxy = new ColorManagementProxy(context);
    }

    WallpaperManager() {
        this.mWallpaperXStep = -1.0f;
        this.mWallpaperYStep = -1.0f;
        this.mLastDimAmount = -1.0f;
        this.mLastDimUpdateTime = 0L;
        this.mContext = null;
        this.mCmProxy = null;
        this.mWcgEnabled = false;
    }

    public static WallpaperManager getInstance(Context context) {
        return (WallpaperManager) context.getSystemService(Context.WALLPAPER_SERVICE);
    }

    public IWallpaperManager getIWallpaperManager() {
        return sGlobals.mService;
    }

    public boolean isLockscreenLiveWallpaperEnabled() {
        return true;
    }

    public static boolean isMultiCropEnabled() {
        if (sIsMultiCropEnabled == null) {
            sIsMultiCropEnabled = Boolean.valueOf(multiCrop());
        }
        return sIsMultiCropEnabled.booleanValue();
    }

    public boolean shouldEnableWideColorGamut() {
        return this.mWcgEnabled;
    }

    public Drawable getDrawable() {
        return getDrawable(1);
    }

    public Drawable getDrawable(int which) {
        ColorManagementProxy cmProxy = getColorManagementProxy();
        boolean returnDefault = which != 2;
        Bitmap bm = sGlobals.peekWallpaperBitmap(this.mContext, returnDefault, which, cmProxy);
        if (bm != null) {
            Drawable dr = new BitmapDrawable(this.mContext.getResources(), bm);
            dr.setDither(false);
            return dr;
        }
        return null;
    }

    public Drawable getBuiltInDrawable() {
        return getBuiltInDrawable(0, 0, false, 0.0f, 0.0f, 1);
    }

    public Drawable getBuiltInDrawable(int which) {
        return getBuiltInDrawable(0, 0, false, 0.0f, 0.0f, which);
    }

    public Drawable getBuiltInDrawable(int outWidth, int outHeight, boolean scaleToFit, float horizontalAlignment, float verticalAlignment) {
        return getBuiltInDrawable(outWidth, outHeight, scaleToFit, horizontalAlignment, verticalAlignment, 1);
    }

    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.graphics.BitmapFactory$Options, android.graphics.Rect] */
    public Drawable getBuiltInDrawable(int outWidth, int outHeight, boolean scaleToFit, float horizontalAlignment, float verticalAlignment, int which) throws IOException {
        InputStream is;
        boolean z;
        int outWidth2;
        RectF cropRectF;
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        checkExactlyOneWallpaperFlagSet(which);
        Resources resources = this.mContext.getResources();
        float horizontalAlignment2 = Math.max(0.0f, Math.min(1.0f, horizontalAlignment));
        float verticalAlignment2 = Math.max(0.0f, Math.min(1.0f, verticalAlignment));
        InputStream wpStream = openDefaultWallpaper(this.mContext, which);
        if (wpStream == null) {
            return null;
        }
        InputStream is2 = new BufferedInputStream(wpStream);
        if (outWidth <= 0 || outHeight <= 0) {
            ?? r1 = 0;
            return new BitmapDrawable(resources, BitmapFactory.decodeStream(is2, r1, r1));
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(is2, null, options);
        if (options.outWidth != 0 && options.outHeight != 0) {
            int inWidth = options.outWidth;
            int inHeight = options.outHeight;
            InputStream is3 = new BufferedInputStream(openDefaultWallpaper(this.mContext, which));
            int outWidth3 = Math.min(inWidth, outWidth);
            int outHeight2 = Math.min(inHeight, outHeight);
            if (scaleToFit) {
                is = is3;
                z = true;
                outWidth2 = outWidth3;
                cropRectF = getMaxCropRect(inWidth, inHeight, outWidth3, outHeight2, horizontalAlignment2, verticalAlignment2);
            } else {
                is = is3;
                z = true;
                outWidth2 = outWidth3;
                float left = (inWidth - outWidth2) * horizontalAlignment2;
                float right = outWidth2 + left;
                float top = (inHeight - outHeight2) * verticalAlignment2;
                float bottom = outHeight2 + top;
                cropRectF = new RectF(left, top, right, bottom);
            }
            Rect roundedTrueCrop = new Rect();
            cropRectF.roundOut(roundedTrueCrop);
            if (roundedTrueCrop.width() <= 0 || roundedTrueCrop.height() <= 0) {
                Log.w(TAG, "crop has bad values for full size image");
                return null;
            }
            int scaleDownSampleSize = Math.min(roundedTrueCrop.width() / outWidth2, roundedTrueCrop.height() / outHeight2);
            BitmapRegionDecoder decoder = null;
            try {
                decoder = BitmapRegionDecoder.newInstance(is, z);
            } catch (IOException e) {
                Log.w(TAG, "cannot open region decoder for default wallpaper");
            }
            Bitmap crop = null;
            if (decoder != null) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                if (scaleDownSampleSize > 1) {
                    options2.inSampleSize = scaleDownSampleSize;
                }
                crop = decoder.decodeRegion(roundedTrueCrop, options2);
                decoder.recycle();
            }
            if (crop == null) {
                InputStream is4 = new BufferedInputStream(openDefaultWallpaper(this.mContext, which));
                BitmapFactory.Options options3 = new BitmapFactory.Options();
                if (scaleDownSampleSize > 1) {
                    options3.inSampleSize = scaleDownSampleSize;
                }
                Bitmap fullSize = BitmapFactory.decodeStream(is4, null, options3);
                if (fullSize != null) {
                    crop = Bitmap.createBitmap(fullSize, roundedTrueCrop.left, roundedTrueCrop.top, roundedTrueCrop.width(), roundedTrueCrop.height());
                }
            }
            if (crop == null) {
                Log.w(TAG, "cannot decode default wallpaper");
                return null;
            }
            if (outWidth2 > 0 && outHeight2 > 0) {
                if (crop.getWidth() != outWidth2 || crop.getHeight() != outHeight2) {
                    Matrix m = new Matrix();
                    RectF cropRect = new RectF(0.0f, 0.0f, crop.getWidth(), crop.getHeight());
                    float horizontalAlignment3 = outHeight2;
                    RectF returnRect = new RectF(0.0f, 0.0f, outWidth2, horizontalAlignment3);
                    m.setRectToRect(cropRect, returnRect, Matrix.ScaleToFit.FILL);
                    Bitmap tmp = Bitmap.createBitmap((int) returnRect.width(), (int) returnRect.height(), Bitmap.Config.ARGB_8888);
                    if (tmp != null) {
                        Canvas c = new Canvas(tmp);
                        Paint p = new Paint();
                        p.setFilterBitmap(true);
                        c.drawBitmap(crop, m, p);
                        crop = tmp;
                    }
                }
            }
            return new BitmapDrawable(resources, crop);
        }
        Log.e(TAG, "default wallpaper dimensions are 0");
        return null;
    }

    private static RectF getMaxCropRect(int inWidth, int inHeight, int outWidth, int outHeight, float horizontalAlignment, float verticalAlignment) {
        RectF cropRect = new RectF();
        if (inWidth / inHeight > outWidth / outHeight) {
            cropRect.top = 0.0f;
            cropRect.bottom = inHeight;
            float cropWidth = outWidth * (inHeight / outHeight);
            cropRect.left = (inWidth - cropWidth) * horizontalAlignment;
            cropRect.right = cropRect.left + cropWidth;
        } else {
            cropRect.left = 0.0f;
            cropRect.right = inWidth;
            float cropHeight = outHeight * (inWidth / outWidth);
            cropRect.top = (inHeight - cropHeight) * verticalAlignment;
            cropRect.bottom = cropRect.top + cropHeight;
        }
        return cropRect;
    }

    public Drawable peekDrawable() {
        return peekDrawable(1);
    }

    public Drawable peekDrawable(int which) {
        return getDrawable(which);
    }

    public Drawable getFastDrawable() {
        return getFastDrawable(1);
    }

    public Drawable getFastDrawable(int which) {
        ColorManagementProxy cmProxy = getColorManagementProxy();
        boolean returnDefault = which != 2;
        Bitmap bm = sGlobals.peekWallpaperBitmap(this.mContext, returnDefault, which, cmProxy);
        if (bm == null) {
            return null;
        }
        return new FastBitmapDrawable(bm);
    }

    public Drawable peekFastDrawable() {
        return peekFastDrawable(1);
    }

    public Drawable peekFastDrawable(int which) {
        return getFastDrawable(which);
    }

    public boolean wallpaperSupportsWcg(int which) {
        ColorManagementProxy cmProxy;
        Bitmap bitmap;
        return (!shouldEnableWideColorGamut() || (bitmap = sGlobals.peekWallpaperBitmap(this.mContext, false, which, (cmProxy = getColorManagementProxy()))) == null || bitmap.getColorSpace() == null || bitmap.getColorSpace() == ColorSpace.get(ColorSpace.Named.SRGB) || !cmProxy.isSupportedColorSpace(bitmap.getColorSpace())) ? false : true;
    }

    public Bitmap getBitmap() {
        return getBitmap(false);
    }

    public Bitmap getBitmap(boolean hardware) {
        return getBitmapAsUser(this.mContext.getUserId(), hardware);
    }

    public Bitmap getBitmap(boolean hardware, int which) {
        return getBitmapAsUser(this.mContext.getUserId(), hardware, which);
    }

    public Bitmap getBitmapAsUser(int userId, boolean hardware) {
        ColorManagementProxy cmProxy = getColorManagementProxy();
        return sGlobals.peekWallpaperBitmap(this.mContext, true, 1, userId, hardware, cmProxy);
    }

    public Bitmap getBitmapAsUser(int userId, boolean hardware, int which) {
        boolean returnDefault = which != 2;
        return getBitmapAsUser(userId, hardware, which, returnDefault);
    }

    public Bitmap getBitmapAsUser(int userId, boolean hardware, int which, boolean returnDefault) {
        ColorManagementProxy cmProxy = getColorManagementProxy();
        return sGlobals.peekWallpaperBitmap(this.mContext, returnDefault, which, userId, hardware, cmProxy);
    }

    public Rect peekBitmapDimensions() {
        return peekBitmapDimensions(1);
    }

    public Rect peekBitmapDimensions(int which) {
        boolean returnDefault = which != 2;
        return peekBitmapDimensions(which, returnDefault);
    }

    public Rect peekBitmapDimensions(int which, boolean returnDefault) {
        checkExactlyOneWallpaperFlagSet(which);
        return sGlobals.peekWallpaperDimensions(this.mContext, returnDefault, which, this.mContext.getUserId());
    }

    public List<Rect> getBitmapCrops(List<Point> displaySizes, int which, boolean originalBitmap) {
        checkExactlyOneWallpaperFlagSet(which);
        try {
            List<Rect> result = sGlobals.mService.getBitmapCrops(displaySizes, which, originalBitmap, this.mContext.getUserId());
            if (result != null) {
                return result;
            }
            Rect bitmapDimensions = peekBitmapDimensions(which, true);
            if (bitmapDimensions == null) {
                return List.of();
            }
            Point bitmapSize = new Point(bitmapDimensions.width(), bitmapDimensions.height());
            return getBitmapCrops(bitmapSize, displaySizes, (Map<Point, Rect>) null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public List<Rect> getBitmapCrops(Point bitmapSize, List<Point> displaySizes, Map<Point, Rect> cropHints) {
        if (cropHints == null) {
            try {
                cropHints = Map.of();
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Set<Map.Entry<Point, Rect>> entries = cropHints.entrySet();
        int[] screenOrientations = entries.stream().mapToInt(new ToIntFunction() { // from class: android.app.WallpaperManager$$ExternalSyntheticLambda3
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return WallpaperManager.getOrientation((Point) ((Map.Entry) obj).getKey());
            }
        }).toArray();
        List<Rect> crops = entries.stream().map(new WallpaperManager$$ExternalSyntheticLambda4()).toList();
        return sGlobals.mService.getFutureBitmapCrops(bitmapSize, displaySizes, screenOrientations, crops);
    }

    public WallpaperColors getWallpaperColors(Bitmap bitmap, Map<Point, Rect> cropHints) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        if (cropHints == null) {
            try {
                cropHints = Map.of();
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Set<Map.Entry<Point, Rect>> entries = cropHints.entrySet();
        int[] screenOrientations = entries.stream().mapToInt(new ToIntFunction() { // from class: android.app.WallpaperManager$$ExternalSyntheticLambda5
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return WallpaperManager.getOrientation((Point) ((Map.Entry) obj).getKey());
            }
        }).toArray();
        List<Rect> crops = entries.stream().map(new WallpaperManager$$ExternalSyntheticLambda4()).toList();
        Point bitmapSize = new Point(bitmap.getWidth(), bitmap.getHeight());
        Rect crop = sGlobals.mService.getBitmapCrop(bitmapSize, screenOrientations, crops);
        float dimAmount = getWallpaperDimAmount();
        Bitmap croppedBitmap = Bitmap.createBitmap(bitmap, crop.left, crop.top, crop.width(), crop.height());
        WallpaperColors result = WallpaperColors.fromBitmap(croppedBitmap, dimAmount);
        return result;
    }

    public ParcelFileDescriptor getWallpaperFile(int which) {
        return getWallpaperFile(which, this.mContext.getUserId());
    }

    public void addOnColorsChangedListener(OnColorsChangedListener listener, Handler handler) {
        addOnColorsChangedListener(listener, handler, this.mContext.getUserId());
    }

    public void addOnColorsChangedListener(OnColorsChangedListener listener, Handler handler, int userId) {
        sGlobals.addOnColorsChangedListener(listener, handler, userId, this.mContext.getDisplayId());
    }

    public void removeOnColorsChangedListener(OnColorsChangedListener callback) {
        removeOnColorsChangedListener(callback, this.mContext.getUserId());
    }

    public void removeOnColorsChangedListener(OnColorsChangedListener callback, int userId) {
        sGlobals.removeOnColorsChangedListener(callback, userId, this.mContext.getDisplayId());
    }

    public WallpaperColors getWallpaperColors(int which) {
        return getWallpaperColors(which, this.mContext.getUserId());
    }

    public WallpaperColors getWallpaperColors(int which, int userId) {
        StrictMode.assertUiContext(this.mContext, "getWallpaperColors");
        return sGlobals.getWallpaperColors(which, userId, this.mContext.getDisplayId());
    }

    public void addOnColorsChangedListener(LocalWallpaperColorConsumer callback, List<RectF> regions, int which) throws IllegalArgumentException {
        for (RectF region : regions) {
            if (!LOCAL_COLOR_BOUNDS.contains(region)) {
                throw new IllegalArgumentException("Regions must be within bounds " + LOCAL_COLOR_BOUNDS);
            }
        }
        sGlobals.addOnColorsChangedListener(callback, regions, which, this.mContext.getUserId(), this.mContext.getDisplayId());
    }

    public void removeOnColorsChangedListener(LocalWallpaperColorConsumer callback) {
        sGlobals.removeOnColorsChangedListener(callback, 1, this.mContext.getUserId(), this.mContext.getDisplayId());
    }

    public ParcelFileDescriptor getWallpaperFile(int which, int userId) {
        return getWallpaperFile(which, userId, true);
    }

    public ParcelFileDescriptor getWallpaperFile(int which, boolean getCropped) {
        return getWallpaperFile(which, this.mContext.getUserId(), getCropped);
    }

    private ParcelFileDescriptor getWallpaperFile(int which, int userId, boolean getCropped) {
        checkExactlyOneWallpaperFlagSet(which);
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            Bundle outParams = new Bundle();
            return sGlobals.mService.getWallpaperWithFeature(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), null, which, outParams, userId, getCropped);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (SecurityException e2) {
            if (CompatChanges.isChangeEnabled(RETURN_DEFAULT_ON_SECURITY_EXCEPTION) && !CompatChanges.isChangeEnabled(THROW_ON_SECURITY_EXCEPTION)) {
                Log.w(TAG, "No permission to access wallpaper, returning default wallpaper file to avoid crashing legacy app.");
                return getDefaultSystemWallpaperFile();
            }
            if (this.mContext.getApplicationInfo().targetSdkVersion < 27) {
                Log.w(TAG, "No permission to access wallpaper, suppressing exception to avoid crashing legacy app.");
                return null;
            }
            throw e2;
        }
    }

    public void forgetLoadedWallpaper() {
        sGlobals.forgetLoadedWallpaper();
    }

    public WallpaperInfo getWallpaperInfo() {
        return getWallpaperInfoForUser(this.mContext.getUserId());
    }

    public WallpaperInfo getWallpaperInfoForUser(int userId) {
        return getWallpaperInfo(1, userId);
    }

    public WallpaperInfo getWallpaperInfo(int which) {
        return getWallpaperInfo(which, this.mContext.getUserId());
    }

    public WallpaperInfo getWallpaperInfo(int which, int userId) {
        checkExactlyOneWallpaperFlagSet(which);
        try {
            if (sGlobals.mService == null) {
                Log.w(TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            return sGlobals.mService.getWallpaperInfoWithFlags(which, userId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ParcelFileDescriptor getWallpaperInfoFile() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getWallpaperInfoFile(this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getWallpaperId(int which) {
        return getWallpaperIdForUser(which, this.mContext.getUserId());
    }

    public int getWallpaperIdForUser(int which, int userId) {
        try {
            if (sGlobals.mService == null) {
                Log.w(TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            return sGlobals.mService.getWallpaperIdForUser(which, userId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Intent getCropAndSetWallpaperIntent(Uri imageUri) {
        if (imageUri == null) {
            throw new IllegalArgumentException("Image URI must not be null");
        }
        if (!"content".equals(imageUri.getScheme())) {
            throw new IllegalArgumentException("Image URI must be of the content scheme type");
        }
        PackageManager packageManager = this.mContext.getPackageManager();
        Intent cropAndSetWallpaperIntent = new Intent(ACTION_CROP_AND_SET_WALLPAPER, imageUri);
        cropAndSetWallpaperIntent.addFlags(1);
        Intent homeIntent = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME);
        ResolveInfo resolvedHome = packageManager.resolveActivity(homeIntent, 65536);
        if (resolvedHome != null) {
            cropAndSetWallpaperIntent.setPackage(resolvedHome.activityInfo.packageName);
            List<ResolveInfo> cropAppList = packageManager.queryIntentActivities(cropAndSetWallpaperIntent, 0);
            if (cropAppList.size() > 0) {
                return cropAndSetWallpaperIntent;
            }
        }
        String cropperPackage = this.mContext.getString(R.string.config_wallpaperCropperPackage);
        cropAndSetWallpaperIntent.setPackage(cropperPackage);
        List<ResolveInfo> cropAppList2 = packageManager.queryIntentActivities(cropAndSetWallpaperIntent, 0);
        if (cropAppList2.size() > 0) {
            return cropAndSetWallpaperIntent;
        }
        throw new IllegalArgumentException("Cannot use passed URI to set wallpaper; check that the type returned by ContentProvider matches image/*");
    }

    public void setResource(int resid) throws Resources.NotFoundException, IOException {
        setResource(resid, 3);
    }

    public int setResource(int resid, int which) throws Resources.NotFoundException, IOException {
        int which2 = which;
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        if (!"android.app.cts.wallpapers".equals(this.mContext.getOpPackageName()) && useMultiService() && sVivoWallpaperManager != null) {
            int kind = getWallpaperKind();
            if (which2 > 0 && which2 < 1073741824) {
                if (kind > 0 && kind == 3) {
                    which2 = 3;
                }
                if (isSpecialWallpaper(false) || isSpecialWallpaper(true)) {
                    which2 = 3;
                }
                int value = sVivoWallpaperManager.setResourceForMultiService(this, resid, which2);
                if (value != 0) {
                    resetWallpaperKind();
                }
                return value;
            }
        }
        Bundle result = new Bundle();
        WallpaperSetCompletion completion = new WallpaperSetCompletion();
        try {
            Resources resources = this.mContext.getResources();
            InputStream inputStream = resources.openRawResource(resid);
            result.putInt("size", inputStream.available());
            ParcelFileDescriptor fd = sGlobals.mService.setWallpaper("res:" + resources.getResourceName(resid), this.mContext.getOpPackageName(), null, null, false, result, which, completion, this.mContext.getUserId());
            if (fd != null) {
                FileOutputStream fos = null;
                try {
                    fos = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                    copyStreamToWallpaperFile(inputStream, fos);
                    fos.close();
                    completion.waitForCompletion();
                    IoUtils.closeQuietly(fos);
                } catch (Throwable th) {
                    IoUtils.closeQuietly(fos);
                    throw th;
                }
            }
            return result.getInt(EXTRA_NEW_WALLPAPER_ID, 0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setBitmap(Bitmap bitmap) throws IOException {
        setBitmap(bitmap, null, true);
    }

    public int setBitmap(Bitmap fullImage, Rect visibleCropHint, boolean allowBackup) throws IOException {
        return setBitmap(fullImage, visibleCropHint, allowBackup, 3);
    }

    public int setBitmap(Bitmap fullImage, Rect visibleCropHint, boolean allowBackup, int which) throws IOException {
        if (!"android.app.cts.wallpapers".equals(this.mContext.getOpPackageName()) && useMultiService() && sVivoWallpaperManager != null) {
            int kind = getWallpaperKind();
            if (which > 0 && which < 1073741824) {
                if (kind > 0 && kind == 3) {
                    which = 3;
                }
                if (isSpecialWallpaper(false) || isSpecialWallpaper(true)) {
                    which = 3;
                }
                int value = sVivoWallpaperManager.setBitmapForMultiService(this, this.mContext, fullImage, visibleCropHint, allowBackup, which);
                if (value != 0) {
                    resetWallpaperKind();
                }
                return value;
            }
        }
        return setBitmap(fullImage, visibleCropHint, allowBackup, which, this.mContext.getUserId());
    }

    public int setBitmap(Bitmap fullImage, Rect visibleCropHint, boolean allowBackup, int which, int userId) throws Throwable {
        if (multiCrop()) {
            SparseArray<Rect> cropMap = new SparseArray<>();
            if (visibleCropHint != null) {
                cropMap.put(-1, visibleCropHint);
            }
            return setBitmapWithCrops(fullImage, cropMap, allowBackup, which, userId);
        }
        validateRect(visibleCropHint);
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        Bundle result = new Bundle();
        WallpaperSetCompletion completion = new WallpaperSetCompletion();
        List<Rect> crops = visibleCropHint == null ? null : List.of(visibleCropHint);
        try {
            ParcelFileDescriptor fd = sGlobals.mService.setWallpaper(null, this.mContext.getOpPackageName(), null, crops, allowBackup, result, which, completion, userId);
            if (fd != null) {
                FileOutputStream fos = null;
                try {
                    try {
                        fos = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        fullImage.compress(Bitmap.CompressFormat.PNG, 90, fos);
                        fos.close();
                        completion.waitForCompletion();
                        IoUtils.closeQuietly(fos);
                    } catch (Throwable th2) {
                        th = th2;
                        IoUtils.closeQuietly(fos);
                        throw th;
                    }
                } catch (RemoteException e) {
                    e = e;
                    throw e.rethrowFromSystemServer();
                }
            }
            return result.getInt(EXTRA_NEW_WALLPAPER_ID, 0);
        } catch (RemoteException e2) {
            e = e2;
        }
    }

    public int setBitmapWithCrops(Bitmap fullImage, Map<Point, Rect> cropHints, boolean allowBackup, int which) throws IOException {
        final SparseArray<Rect> crops = new SparseArray<>();
        cropHints.forEach(new BiConsumer() { // from class: android.app.WallpaperManager$$ExternalSyntheticLambda0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                crops.put(WallpaperManager.getOrientation((Point) obj), (Rect) obj2);
            }
        });
        return setBitmapWithCrops(fullImage, crops, allowBackup, which, this.mContext.getUserId());
    }

    private int setBitmapWithCrops(Bitmap fullImage, SparseArray<Rect> cropHints, boolean allowBackup, int which, int userId) throws Throwable {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        int size = cropHints.size();
        int[] screenOrientations = new int[size];
        List<Rect> crops = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            screenOrientations[i] = cropHints.keyAt(i);
            Rect cropHint = cropHints.valueAt(i);
            validateRect(cropHint);
            crops.add(cropHint);
        }
        Bundle result = new Bundle();
        WallpaperSetCompletion completion = new WallpaperSetCompletion();
        try {
            try {
                ParcelFileDescriptor fd = sGlobals.mService.setWallpaper(null, this.mContext.getOpPackageName(), screenOrientations, crops, allowBackup, result, which, completion, userId);
                if (fd != null) {
                    FileOutputStream fos = null;
                    try {
                        try {
                            fos = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            fullImage.compress(Bitmap.CompressFormat.PNG, 90, fos);
                            fos.close();
                            completion.waitForCompletion();
                            IoUtils.closeQuietly(fos);
                        } catch (Throwable th2) {
                            th = th2;
                            IoUtils.closeQuietly(fos);
                            throw th;
                        }
                    } catch (RemoteException e) {
                        e = e;
                        throw e.rethrowFromSystemServer();
                    }
                }
                return result.getInt(EXTRA_NEW_WALLPAPER_ID, 0);
            } catch (RemoteException e2) {
                e = e2;
            }
        } catch (RemoteException e3) {
            e = e3;
        }
    }

    private final void validateRect(Rect rect) {
        if (rect != null && rect.isEmpty()) {
            throw new IllegalArgumentException("visibleCrop rectangle must be valid and non-empty");
        }
    }

    public void setStream(InputStream bitmapData) throws IOException {
        setStream(bitmapData, null, true);
    }

    private void copyStreamToWallpaperFile(InputStream data, FileOutputStream fos) throws IOException {
        FileUtils.copy(data, fos);
    }

    public int setStream(InputStream bitmapData, Rect visibleCropHint, boolean allowBackup) throws IOException {
        return setStream(bitmapData, visibleCropHint, allowBackup, 3);
    }

    public int setStream(InputStream bitmapData, Rect visibleCropHint, boolean allowBackup, int which) throws IOException {
        int which2 = which;
        VLog.w(TAG, "setStream start: which =" + which2 + " time =" + SystemClock.uptimeMillis());
        if (!multiCrop()) {
            validateRect(visibleCropHint);
            if (sGlobals.mService == null) {
                Log.w(TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            if (!"android.app.cts.wallpapers".equals(this.mContext.getOpPackageName()) && useMultiService() && sVivoWallpaperManager != null && which2 > 0 && which2 < 1073741824) {
                int kind = getWallpaperKind();
                if (kind > 0 && kind == 3) {
                    which2 = 3;
                }
                int value = sVivoWallpaperManager.setStreamForMultiService(this, bitmapData, visibleCropHint, allowBackup, (isSpecialWallpaper(false) || isSpecialWallpaper(true)) ? 3 : which2);
                if (value != 0) {
                    resetWallpaperKind();
                }
                return value;
            }
            Bundle result = new Bundle();
            WallpaperSetCompletion completion = new WallpaperSetCompletion();
            List<Rect> crops = visibleCropHint == null ? null : List.of(visibleCropHint);
            try {
                ParcelFileDescriptor fd = sGlobals.mService.setWallpaper(null, this.mContext.getOpPackageName(), null, crops, allowBackup, result, which, completion, this.mContext.getUserId());
                VLog.w(TAG, "setStream  copyFile start: which =" + which2 + " time =" + SystemClock.uptimeMillis());
                if (fd != null) {
                    FileOutputStream fos = null;
                    try {
                        fos = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                        copyStreamToWallpaperFile(bitmapData, fos);
                        fos.close();
                        VLog.w(TAG, "setStream  copyFile end: which =" + which2 + " time =" + SystemClock.uptimeMillis());
                        completion.waitForCompletion();
                        IoUtils.closeQuietly(fos);
                    } catch (Throwable th) {
                        IoUtils.closeQuietly(fos);
                        throw th;
                    }
                }
                VLog.w(TAG, "setStream end: which =" + which2 + " time =" + SystemClock.uptimeMillis());
                return result.getInt(EXTRA_NEW_WALLPAPER_ID, 0);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        SparseArray<Rect> cropMap = new SparseArray<>();
        if (visibleCropHint != null) {
            cropMap.put(-1, visibleCropHint);
        }
        return setStreamWithCrops(bitmapData, cropMap, allowBackup, which2);
    }

    public int setStreamWithCrops(InputStream bitmapData, Map<Point, Rect> cropHints, boolean allowBackup, int which) throws IOException {
        final SparseArray<Rect> crops = new SparseArray<>();
        cropHints.forEach(new BiConsumer() { // from class: android.app.WallpaperManager$$ExternalSyntheticLambda2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                crops.put(WallpaperManager.getOrientation((Point) obj), (Rect) obj2);
            }
        });
        return setStreamWithCrops(bitmapData, crops, allowBackup, which);
    }

    public int setStreamWithCrops(InputStream bitmapData, SparseArray<Rect> cropHints, boolean allowBackup, int which) throws Throwable {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        int size = cropHints.size();
        int[] screenOrientations = new int[size];
        List<Rect> crops = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            screenOrientations[i] = cropHints.keyAt(i);
            Rect cropHint = cropHints.valueAt(i);
            validateRect(cropHint);
            crops.add(cropHint);
        }
        Bundle result = new Bundle();
        WallpaperSetCompletion completion = new WallpaperSetCompletion();
        try {
            try {
                ParcelFileDescriptor fd = sGlobals.mService.setWallpaper(null, this.mContext.getOpPackageName(), screenOrientations, crops, allowBackup, result, which, completion, this.mContext.getUserId());
                if (fd != null) {
                    FileOutputStream fos = null;
                    try {
                        try {
                            fos = new ParcelFileDescriptor.AutoCloseOutputStream(fd);
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            copyStreamToWallpaperFile(bitmapData, fos);
                            fos.close();
                            completion.waitForCompletion();
                            IoUtils.closeQuietly(fos);
                        } catch (Throwable th2) {
                            th = th2;
                            IoUtils.closeQuietly(fos);
                            throw th;
                        }
                    } catch (RemoteException e) {
                        e = e;
                        throw e.rethrowFromSystemServer();
                    }
                }
                return result.getInt(EXTRA_NEW_WALLPAPER_ID, 0);
            } catch (RemoteException e2) {
                e = e2;
            }
        } catch (RemoteException e3) {
            e = e3;
        }
    }

    public boolean hasResourceWallpaper(int resid) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            Resources resources = this.mContext.getResources();
            String name = "res:" + resources.getResourceName(resid);
            return sGlobals.mService.hasNamedWallpaper(name);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getDesiredMinimumWidth() {
        StrictMode.assertUiContext(this.mContext, "getDesiredMinimumWidth");
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getWidthHint(this.mContext.getDisplayId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getDesiredMinimumHeight() {
        StrictMode.assertUiContext(this.mContext, "getDesiredMinimumHeight");
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getHeightHint(this.mContext.getDisplayId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void suggestDesiredDimensions(int minimumWidth, int minimumHeight) {
        int maximumTextureSize;
        StrictMode.assertUiContext(this.mContext, "suggestDesiredDimensions");
        try {
            try {
                maximumTextureSize = SystemProperties.getInt("sys.max_texture_size", 0);
            } catch (Exception e) {
                maximumTextureSize = 0;
            }
            if (maximumTextureSize > 0 && (minimumWidth > maximumTextureSize || minimumHeight > maximumTextureSize)) {
                float aspect = minimumHeight / minimumWidth;
                if (minimumWidth > minimumHeight) {
                    minimumWidth = maximumTextureSize;
                    minimumHeight = (int) ((minimumWidth * aspect) + 0.5d);
                } else {
                    minimumHeight = maximumTextureSize;
                    minimumWidth = (int) ((minimumHeight / aspect) + 0.5d);
                }
            }
            if (sGlobals.mService == null) {
                Log.w(TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            sGlobals.mService.setDimensionHints(minimumWidth, minimumHeight, this.mContext.getOpPackageName(), this.mContext.getDisplayId());
        } catch (RemoteException e2) {
            throw e2.rethrowFromSystemServer();
        }
    }

    public void setDisplayPadding(Rect padding) {
        StrictMode.assertUiContext(this.mContext, "setDisplayPadding");
        try {
            if (sGlobals.mService == null) {
                Log.w(TAG, "WallpaperService not running");
                throw new RuntimeException(new DeadSystemException());
            }
            sGlobals.mService.setDisplayPadding(padding, this.mContext.getOpPackageName(), this.mContext.getDisplayId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void setDisplayOffset(IBinder windowToken, int x, int y) {
        try {
            WindowManagerGlobal.getWindowSession().setWallpaperDisplayOffset(windowToken, x, y);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearWallpaper() {
        clearWallpaper(3, this.mContext.getUserId());
    }

    @SystemApi
    public void clearWallpaper(int which, int userId) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.clearWallpaper(this.mContext.getOpPackageName(), which, userId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public boolean setWallpaperComponent(ComponentName name) {
        return setWallpaperComponent(name, this.mContext.getUserId());
    }

    @SystemApi
    public void setWallpaperDimAmount(float dimAmount) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            Log.d(TAG, "setWallpaperDimAmount dimAmount =" + dimAmount + " mLastDimAmount =" + this.mLastDimAmount);
            if (this.mLastDimUpdateTime != 0 && this.mLastDimUpdateTime + MIN_UPDATE_DIM_TIME > SystemClock.uptimeMillis() && this.mLastDimAmount == dimAmount) {
                Log.d(TAG, "setWallpaperDimAmount same dimAmount!");
                this.mLastDimUpdateTime = SystemClock.uptimeMillis();
            } else {
                this.mLastDimUpdateTime = SystemClock.uptimeMillis();
                this.mLastDimAmount = dimAmount;
                sGlobals.mService.setWallpaperDimAmount(MathUtils.saturate(dimAmount));
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public float getWallpaperDimAmount() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getWallpaperDimAmount();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean lockScreenWallpaperExists() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.lockScreenWallpaperExists();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setWallpaperComponent(ComponentName name, int userId) {
        return setWallpaperComponentWithFlags(name, 3, userId);
    }

    @SystemApi
    public boolean setWallpaperComponentWithFlags(ComponentName name, int which) {
        return setWallpaperComponentWithFlags(name, which, this.mContext.getUserId());
    }

    public boolean setWallpaperComponentWithFlags(ComponentName name, int which, int userId) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperManagerService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.setWallpaperComponentChecked(name, this.mContext.getOpPackageName(), which, userId);
            return true;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setWallpaperOffsets(IBinder windowToken, float xOffset, float yOffset) {
        try {
            VLog.w(TAG, "setWallpaperOffsets xOffset =" + xOffset + " yOffset =" + yOffset);
            WindowManagerGlobal.getWindowSession().setWallpaperPosition(windowToken, xOffset, yOffset, this.mWallpaperXStep, this.mWallpaperYStep);
            sWallpaperXOffset = xOffset;
            sWallpaperYOffset = yOffset;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setWallpaperOffsetSteps(float xStep, float yStep) {
        VLog.w(TAG, "setWallpaperOffsetSteps xStep =" + xStep + " yStep =" + yStep);
        this.mWallpaperXStep = xStep;
        this.mWallpaperYStep = yStep;
    }

    public void sendWallpaperCommand(IBinder windowToken, String action, int x, int y, int z, Bundle extras) {
        try {
            VLog.w(TAG, "sendWallpaperCommand action =" + (action == null ? "--null--" : action));
            WindowManagerGlobal.getWindowSession().sendWallpaperCommand(windowToken, action, x, y, z, extras, false);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setWallpaperZoomOut(IBinder windowToken, float zoom) {
        if (zoom < 0.0f || zoom > 1.0f) {
            throw new IllegalArgumentException("zoom must be between 0 and 1: " + zoom);
        }
        if (windowToken == null) {
            throw new IllegalArgumentException("windowToken must not be null");
        }
        if (Float.isNaN(zoom)) {
            VLog.w(TAG, "setWallpaperZoomOut zoom =" + zoom + " " + Debug.getCallers(5));
        }
        try {
            VLog.w(TAG, "setWallpaperZoomOut zoom =" + zoom);
            WindowManagerGlobal.getWindowSession().setWallpaperZoomOut(windowToken, zoom);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isWallpaperSupported() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.isWallpaperSupported(this.mContext.getOpPackageName());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isSetWallpaperAllowed() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.isSetWallpaperAllowed(this.mContext.getOpPackageName());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearWallpaperOffsets(IBinder windowToken) {
        try {
            WindowManagerGlobal.getWindowSession().setWallpaperPosition(windowToken, -1.0f, -1.0f, -1.0f, -1.0f);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clear() throws IOException {
        clear(3);
    }

    public void clear(int which) throws IOException {
        clearWallpaper(which, this.mContext.getUserId());
    }

    public static InputStream openDefaultWallpaper(Context context, int which) {
        String whichProp;
        InputStream vgcWallpaper;
        if (sVivoWallpaperManager != null && (vgcWallpaper = sVivoWallpaperManager.getVgcWallpaper()) != null) {
            return vgcWallpaper;
        }
        if (sVivoWallpaperManager == null) {
            whichProp = PROP_WALLPAPER;
        } else {
            whichProp = sVivoWallpaperManager.getWpProp(PROP_WALLPAPER);
        }
        String path = SystemProperties.get(whichProp);
        InputStream wallpaperInputStream = getWallpaperInputStream(path);
        if (wallpaperInputStream != null) {
            return wallpaperInputStream;
        }
        String cmfPath = getCmfWallpaperPath();
        InputStream cmfWallpaperInputStream = getWallpaperInputStream(cmfPath);
        if (cmfWallpaperInputStream == null) {
            try {
                return context.getResources().openRawResource(R.drawable.default_wallpaper);
            } catch (Resources.NotFoundException e) {
                return null;
            }
        }
        return cmfWallpaperInputStream;
    }

    private static ParcelFileDescriptor getDefaultSystemWallpaperFile() {
        Iterator<String> it = getDefaultSystemWallpaperPaths().iterator();
        while (it.hasNext()) {
            String path = it.next();
            File file = new File(path);
            if (file.exists()) {
                try {
                    return ParcelFileDescriptor.open(file, 268435456);
                } catch (FileNotFoundException e) {
                }
            }
        }
        return null;
    }

    private static InputStream getWallpaperInputStream(String path) {
        InputStream customizedDefaultWp;
        if (!TextUtils.isEmpty(path)) {
            File file = new File(path);
            if (file.exists()) {
                try {
                    return new FileInputStream(file);
                } catch (IOException e) {
                }
            }
        }
        if (sVivoWallpaperManager != null && (customizedDefaultWp = sVivoWallpaperManager.openDefaultWpForCustom()) != null) {
            return customizedDefaultWp;
        }
        return null;
    }

    private static List<String> getDefaultSystemWallpaperPaths() {
        return List.of(SystemProperties.get(PROP_WALLPAPER), getCmfWallpaperPath());
    }

    private static String getCmfWallpaperPath() {
        return Environment.getProductDirectory() + WALLPAPER_CMF_PATH + "default_wallpaper_" + VALUE_CMF_COLOR;
    }

    public static ComponentName getDefaultWallpaperComponent(Context context) {
        ComponentName colorCn;
        if (sVivoWallpaperManager != null) {
            String srcPath = sVivoWallpaperManager.getVgcWallpaperPath();
            if (!TextUtils.isEmpty(srcPath)) {
                return null;
            }
        }
        ComponentName cn = null;
        String flat = SystemProperties.get(PROP_WALLPAPER_COMPONENT);
        if (!TextUtils.isEmpty(flat)) {
            cn = ComponentName.unflattenFromString(flat);
        }
        if (cn == null) {
            String flat2 = context.getString(R.string.default_wallpaper_component);
            if (!TextUtils.isEmpty(flat2)) {
                cn = ComponentName.unflattenFromString(flat2);
            }
        }
        String colorFlat = sVivoWallpaperManager == null ? "" : sVivoWallpaperManager.getDefaultColorWallpaperComponent();
        if (!TextUtils.isEmpty(colorFlat)) {
            String colorFlat2 = SystemProperties.get(colorFlat);
            if (!TextUtils.isEmpty(colorFlat2) && (colorCn = ComponentName.unflattenFromString(colorFlat2)) != null) {
                cn = colorCn;
            }
        }
        if (!isComponentExist(context, cn)) {
            return null;
        }
        return cn;
    }

    public static ComponentName getCmfDefaultWallpaperComponent(Context context) throws Resources.NotFoundException {
        String[] cmfWallpaper;
        ComponentName cn = null;
        String[] cmfWallpaperMap = context.getResources().getStringArray(R.array.default_wallpaper_component_per_device_color);
        if (cmfWallpaperMap != null && cmfWallpaperMap.length > 0) {
            int length = cmfWallpaperMap.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String entry = cmfWallpaperMap[i];
                if (TextUtils.isEmpty(entry) || (cmfWallpaper = entry.split(",")) == null || cmfWallpaper.length != 2 || !VALUE_CMF_COLOR.equals(cmfWallpaper[0]) || TextUtils.isEmpty(cmfWallpaper[1])) {
                    i++;
                } else {
                    cn = ComponentName.unflattenFromString(cmfWallpaper[1]);
                    break;
                }
            }
        }
        if (!isComponentExist(context, cn)) {
            cn = null;
        }
        return cn == null ? getDefaultWallpaperComponent(context) : cn;
    }

    private static boolean isComponentExist(Context context, ComponentName cn) {
        if (cn == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getPackageInfo(cn.getPackageName(), VivoLightRecord.LIGHT_FLAG_TOGGLE_CHARGE_FULL);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public boolean isWallpaperBackupEligible(int which) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.isWallpaperBackupEligible(which, this.mContext.getUserId());
        } catch (RemoteException e) {
            Log.e(TAG, "Exception querying wallpaper backup eligibility: " + e.getMessage());
            return false;
        }
    }

    public ColorManagementProxy getColorManagementProxy() {
        return this.mCmProxy;
    }

    public static void checkExactlyOneWallpaperFlagSet(int which) {
        if (which == 1 || which == 2 || which == 1073741825 || which == -2147483647 || which == 1073741826 || which == -2147483646) {
        } else {
            throw new IllegalArgumentException("Must specify exactly one kind of wallpaper");
        }
    }

    public static class ColorManagementProxy {
        private final Set<ColorSpace> mSupportedColorSpaces = new HashSet();

        public ColorManagementProxy(Context context) {
            Display display = context.getDisplayNoVerify();
            if (display != null) {
                this.mSupportedColorSpaces.addAll(Arrays.asList(display.getSupportedWideColorGamut()));
            }
        }

        public Set<ColorSpace> getSupportedColorSpaces() {
            return this.mSupportedColorSpaces;
        }

        boolean isSupportedColorSpace(ColorSpace colorSpace) {
            return colorSpace != null && (colorSpace == ColorSpace.get(ColorSpace.Named.SRGB) || getSupportedColorSpaces().contains(colorSpace));
        }

        void doColorManagement(ImageDecoder decoder, ImageDecoder.ImageInfo info) {
            if (!isSupportedColorSpace(info.getColorSpace())) {
                decoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                Log.w(WallpaperManager.TAG, "Not supported color space: " + info.getColorSpace());
            }
        }
    }

    private class WallpaperSetCompletion extends IWallpaperManagerCallback.Stub {
        final CountDownLatch mLatch = new CountDownLatch(1);

        public WallpaperSetCompletion() {
        }

        public void waitForCompletion() throws InterruptedException {
            try {
                boolean completed = this.mLatch.await(30L, TimeUnit.SECONDS);
                if (completed) {
                    Log.d(WallpaperManager.TAG, "Wallpaper set completion.");
                } else {
                    Log.d(WallpaperManager.TAG, "Timeout waiting for wallpaper set completion!");
                }
            } catch (InterruptedException e) {
            }
        }

        @Override // android.app.IWallpaperManagerCallback
        public void onWallpaperChanged() throws RemoteException {
            this.mLatch.countDown();
        }

        @Override // android.app.IWallpaperManagerCallback
        public void onWallpaperColorsChanged(WallpaperColors colors, int which, int userId) throws RemoteException {
            WallpaperManager.sGlobals.onWallpaperColorsChanged(colors, which, userId);
        }
    }

    public interface OnColorsChangedListener {
        void onColorsChanged(WallpaperColors wallpaperColors, int i);

        default void onColorsChanged(WallpaperColors colors, int which, int userId) {
            onColorsChanged(colors, which);
        }
    }

    public long getWallpaperFileLastModifyTime(int which, int userId) {
        if (sVivoWallpaperManager != null) {
            return sVivoWallpaperManager.getWallpaperFileLastModifyTime(sGlobals.mService, this.mContext, which, userId);
        }
        return -1L;
    }

    public void setWallpaperFileLastModifyTime(int which, int userId, long modifyTime) {
        if (sVivoWallpaperManager != null) {
            sVivoWallpaperManager.setWallpaperFileLastModifyTime(sGlobals.mService, this.mContext, which, userId, modifyTime);
        }
    }

    public void setForceBindWallpaperComponent(boolean forced) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.setForceBindWallpaperComponent(forced);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isSpecialWallpaper() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.isSpecialWallpaper();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void restoreSpecialWallpaper() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.restoreSpecialWallpaper(null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void onWallpaperType(boolean isOcean) {
        onWallpaperType(isOcean, null);
    }

    public void onWallpaperType(boolean isOcean, ComponentName componentName) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.onWallpaperType(isOcean, componentName);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void showOceanWallpaperDialog(View.OnClickListener listener) {
        if (sVivoWallpaperManager != null) {
            CharSequence wallpaperName = "Ocean";
            WallpaperInfo wallpaperInfo = getWallpaperInfo();
            if (wallpaperInfo != null) {
                wallpaperName = wallpaperInfo.loadLabel(this.mContext.getPackageManager());
            }
            sVivoWallpaperManager.showOceanWallpaperDialog(listener, this.mContext, wallpaperName);
        }
    }

    public void setName(String name) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        if (name != null) {
            try {
                Log.w(TAG, "setName " + name);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        sGlobals.mService.setName(name);
    }

    public String getWallpaperName(int which) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getWallpaperName(this.mContext.getUserId(), which);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static Bitmap getCropedBitmapForFold(Bitmap bitmap, Context context) {
        if (sVivoWallpaperManager != null) {
            return sVivoWallpaperManager.getCropedBitmapForFold(bitmap, context);
        }
        return null;
    }

    public boolean isFoldable() {
        return sGlobals.isFoldable();
    }

    public ParcelFileDescriptor getWallpaperFileForFold(int which, int displayId) {
        if (which != 1 && which != 2) {
            throw new IllegalArgumentException("Must request exactly one kind of wallpaper");
        }
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            Bundle outParams = new Bundle();
            outParams.putInt(Context.DISPLAY_SERVICE, displayId);
            return sGlobals.mService.getWallpaperWithFeature(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), null, which, outParams, this.mContext.getUserId(), true);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (SecurityException e2) {
            if (this.mContext.getApplicationInfo().targetSdkVersion < 27) {
                Log.w(TAG, "No permission to access wallpaper, suppressing exception to avoid crashing legacy app.");
                return null;
            }
            throw e2;
        }
    }

    public boolean isSpecialWallpaper(boolean isAuxiliary) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            if (isAuxiliary) {
                return sGlobals.mService.isSpecialWallpaperForAuxiliaryDisplay();
            }
            return sGlobals.mService.isSpecialWallpaper();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static boolean useMultiService() {
        return "foldable".equals(FtDeviceInfo.getDeviceType());
    }

    public static ComponentName getDefaultAuxiliaryWallpaperComponent(Context context) {
        if (sVivoWallpaperManager != null) {
            ComponentName cn = sVivoWallpaperManager.getDefaultAuxiliaryWallpaperComponent();
            if (cn != null) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    packageManager.getPackageInfo(cn.getPackageName(), VivoLightRecord.LIGHT_FLAG_TOGGLE_CHARGE_FULL);
                    return cn;
                } catch (PackageManager.NameNotFoundException e) {
                    return null;
                }
            }
            return cn;
        }
        return null;
    }

    public int getWallpaperKind() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            return sGlobals.mService.getWallpaperKind();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void resetWallpaperKind() {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.resetWallpaperKind();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Bitmap getBlurWallpaper() {
        return getBlurWallpaper(false, false);
    }

    public Bitmap getBlurWallpaper(boolean forceClear, boolean outDisplay) {
        if (sVivoWallpaperManager == null || getIWallpaperManager() == null || this.mContext == null) {
            return null;
        }
        int changeValue = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "vivo_type_change_wallpaper", 0, this.mContext.getUserId());
        Log.w(TAG, "getBlurWallpaper = isFoldable " + isFoldable() + " changeValue =" + changeValue + " outDisplay =" + outDisplay);
        if (changeValue == 1 || forceClear) {
            sCachedBlurWallpaper[0] = null;
            sCachedBlurWallpaper[1] = null;
        }
        if (!isFoldable() && !outDisplay) {
            if (sCachedBlurWallpaper[1] == null || changeValue == 1) {
                sCachedBlurWallpaper[1] = sVivoWallpaperManager.getCurrWallpaper(getIWallpaperManager(), this, this.mContext, true, 10, 1.0f, false);
                if (changeValue == 1) {
                    putIntToSettings("vivo_type_change_wallpaper", 0);
                }
            }
            return sCachedBlurWallpaper[1];
        }
        if (sCachedBlurWallpaper[0] == null) {
            sCachedBlurWallpaper[0] = sVivoWallpaperManager.getCurrWallpaper(getIWallpaperManager(), this, this.mContext, true, 10, 1.0f, true);
            if (changeValue == 1) {
                putIntToSettings("vivo_type_change_wallpaper", 0);
            }
        }
        return sCachedBlurWallpaper[0];
    }

    public void clearBlurWallpaper() {
        if (this.mContext != null && this.mContext.getMainThreadHandler() != null) {
            this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: android.app.WallpaperManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$clearBlurWallpaper$4();
                }
            }, 1000L);
        }
    }

    public /* synthetic */ void lambda$clearBlurWallpaper$4() {
        putIntToSettings("vivo_type_change_wallpaper", 1);
    }

    public void putIntToSettings(String key, int value) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            sGlobals.mService.putIntToSettings(key, value);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Rect peekBitmapDimensions(int which, int userId) {
        boolean returnDefault = which != 2;
        return peekBitmapDimensions(which, returnDefault, userId);
    }

    public Rect peekBitmapDimensions(int which, boolean returnDefault, int userId) {
        checkExactlyOneWallpaperFlagSet(which);
        return sGlobals.peekWallpaperDimensions(this.mContext, returnDefault, which, userId);
    }

    private static boolean multiCrop() {
        return !useMultiService() && com.android.window.flags.Flags.multiCrop();
    }

    public void getWallPaperOffset(float[] outOffset) {
        if (outOffset != null && outOffset.length == 2) {
            outOffset[0] = sWallpaperXOffset;
            outOffset[1] = sWallpaperYOffset;
        }
    }

    public void setStreamForLandscape(InputStream data, int which) throws IOException {
        if (sVivoWallpaperManager != null) {
            sVivoWallpaperManager.setStreamForLandscape(data, this.mContext.getUserId(), which, this.mContext);
        }
    }

    public ParcelFileDescriptor getWallpaperFileForLandscape(int which) {
        return getWallpaperFileForLandscape(which, this.mContext.getUserId());
    }

    public ParcelFileDescriptor getWallpaperFileForLandscape(int which, int userId) {
        if (sGlobals.mService == null) {
            Log.w(TAG, "WallpaperService not running");
            throw new RuntimeException(new DeadSystemException());
        }
        try {
            Bundle outParams = new Bundle();
            outParams.putBoolean("isLandscape", true);
            return sGlobals.mService.getWallpaperWithFeature(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), null, which, outParams, userId, true);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (SecurityException e2) {
            if (this.mContext.getApplicationInfo().targetSdkVersion < 27) {
                Log.w(TAG, "No permission to access wallpaper, suppressing exception to avoid crashing legacy app.");
                return null;
            }
            throw e2;
        }
    }
}
