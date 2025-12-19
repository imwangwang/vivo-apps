package android.graphics;

import android.app.ActivityThread;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.media.MediaMetrics;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.system.OsConstants;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import libcore.io.IoBridge;
import vivo.app.nightmode.NightModeController;
import vivo.app.nightmode.NightModeUtils;

/* loaded from: classes.dex */
public class BitmapFactory {
    private static final int DECODE_BUFFER_SIZE = 16384;
    private static final String LDS_KEY_PNG = "ludashi-png";
    private static final String TAG = "BitmapFactory";
    private static final int VIVO_INIT_SUCESS = 0;
    private static final int VIVO_RSC_BOOST_PRIORITY = -1000;
    private static final int VIVO_UNINIT = -1;
    private static final int VIVO_USE_CACHE_OPT = 1;
    public static boolean DEBUG = false;
    public static String path = null;
    private static LruCache<String, Bitmap> mLocalCache = null;
    private static boolean bEnablePfmcLog = false;
    private static long mRamSize = 0;
    private static int useVivoCacheOpt = -1;

    private static native Bitmap nativeDecodeAsset(long j, Rect rect, Options options, long j2, long j3);

    private static native Bitmap nativeDecodeByteArray(byte[] bArr, int i, int i2, Options options, long j, long j2);

    private static native Bitmap nativeDecodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, Options options, long j, long j2);

    private static native Bitmap nativeDecodeStream(InputStream inputStream, byte[] bArr, Rect rect, Options options, long j, long j2);

    private static native boolean nativeIsSeekable(FileDescriptor fileDescriptor);

    public static class Options {
        public Bitmap inBitmap;
        public int inDensity;
        public boolean inDither;

        @Deprecated
        public boolean inInputShareable;
        public boolean inJustDecodeBounds;
        public boolean inMutable;

        @Deprecated
        public boolean inPreferQualityOverSpeed;

        @Deprecated
        public boolean inPurgeable;
        public int inSampleSize;
        public int inScreenDensity;
        public int inTargetDensity;
        public byte[] inTempStorage;

        @Deprecated
        public boolean mCancel;
        public ColorSpace outColorSpace;
        public Bitmap.Config outConfig;
        public int outHeight;
        public String outMimeType;
        public int outWidth;
        public Bitmap.Config inPreferredConfig = Bitmap.Config.ARGB_8888;
        public ColorSpace inPreferredColorSpace = null;
        public boolean inScaled = true;
        public boolean inPremultiplied = true;
        public int inHdrPicDecodeMode = 0;

        @Deprecated
        public void requestCancelDecode() {
            this.mCancel = true;
        }

        static void validate(Options opts) {
            if (opts == null) {
                return;
            }
            if (opts.inBitmap != null) {
                if (opts.inBitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    throw new IllegalArgumentException("Bitmaps with Config.HARDWARE are always immutable");
                }
                if (opts.inBitmap.isRecycled()) {
                    throw new IllegalArgumentException("Cannot reuse a recycled Bitmap");
                }
            }
            if (opts.inMutable && opts.inPreferredConfig == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Bitmaps with Config.HARDWARE cannot be decoded into - they are immutable");
            }
            if (opts.inPreferredColorSpace != null) {
                if (!(opts.inPreferredColorSpace instanceof ColorSpace.Rgb)) {
                    throw new IllegalArgumentException("The destination color space must use the RGB color model");
                }
                if (!opts.inPreferredColorSpace.equals(ColorSpace.get(ColorSpace.Named.BT2020_HLG)) && !opts.inPreferredColorSpace.equals(ColorSpace.get(ColorSpace.Named.BT2020_PQ)) && ((ColorSpace.Rgb) opts.inPreferredColorSpace).getTransferParameters() == null) {
                    throw new IllegalArgumentException("The destination color space must use an ICC parametric transfer function");
                }
            }
        }

        static long nativeInBitmap(Options opts) {
            if (opts == null || opts.inBitmap == null) {
                return 0L;
            }
            opts.inBitmap.setGainmap(null);
            return opts.inBitmap.getNativeInstance();
        }

        static long nativeColorSpace(Options opts) {
            if (opts == null || opts.inPreferredColorSpace == null) {
                return 0L;
            }
            return opts.inPreferredColorSpace.getNativeInstance();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0018 -> B:53:0x003c). Please report as a decompilation issue!!! */
    public static Bitmap decodeFile(String pathName, Options opts) {
        Options.validate(opts);
        Bitmap bm = null;
        FileDescriptor fd = null;
        try {
            try {
                try {
                    fd = IoBridge.open(pathName, OsConstants.O_RDONLY);
                    bm = decodeFileDescriptor(fd, null, opts);
                    if (fd != null) {
                        IoBridge.closeAndSignalBlockedThreads(fd);
                    }
                } catch (Throwable th) {
                    if (fd != null) {
                        try {
                            IoBridge.closeAndSignalBlockedThreads(fd);
                        } catch (IOException e) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                Log.e(TAG, "Unable to decode file: " + e2);
                if (fd != null) {
                    IoBridge.closeAndSignalBlockedThreads(fd);
                }
            }
        } catch (IOException e3) {
        }
        return bm;
    }

    public static Bitmap decodeFile(String pathName) {
        return decodeFile(pathName, null);
    }

    public static Bitmap decodeResourceStream(Resources res, TypedValue value, InputStream is, Rect pad, Options opts) {
        Options.validate(opts);
        if (opts == null) {
            opts = new Options();
        }
        if (opts.inDensity == 0 && value != null) {
            int density = value.density;
            if (density == 0) {
                opts.inDensity = 160;
            } else if (density != 65535) {
                opts.inDensity = density;
            }
        }
        if (opts.inTargetDensity == 0 && res != null) {
            opts.inTargetDensity = res.getDisplayMetrics().densityDpi;
        }
        return decodeStream(is, pad, opts);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x001b -> B:70:0x0030). Please report as a decompilation issue!!! */
    public static Bitmap decodeResource(Resources res, int id, Options opts) throws IOException {
        Options.validate(opts);
        Bitmap bm = null;
        InputStream is = null;
        try {
            try {
                TypedValue value = new TypedValue();
                is = res.openRawResource(id, value);
                bm = decodeResourceStream(res, value, is, null, opts);
                if (is != null) {
                    is.close();
                }
            } catch (Exception e) {
                if (is != null) {
                    is.close();
                }
            } catch (Throwable th) {
                if (is != null) {
                    try {
                        is.close();
                    } catch (IOException e2) {
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
        }
        if (bm == null && opts != null && opts.inBitmap != null) {
            throw new IllegalArgumentException("Problem decoding into existing bitmap");
        }
        return bm;
    }

    public static Bitmap decodeResource(Resources res, int id) {
        return decodeResource(res, id, null);
    }

    public static Bitmap decodeByteArray(byte[] data, int offset, int length, Options opts) {
        if ((offset | length) < 0 || data.length < offset + length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Options.validate(opts);
        Trace.traceBegin(2L, "decodeBitmap");
        try {
            Bitmap bm = nativeDecodeByteArray(data, offset, length, opts, Options.nativeInBitmap(opts), Options.nativeColorSpace(opts));
            if (bm == null && opts != null && opts.inBitmap != null) {
                throw new IllegalArgumentException("Problem decoding into existing bitmap");
            }
            setDensityFromOptions(bm, opts);
            return bm;
        } finally {
            Trace.traceEnd(2L);
        }
    }

    public static Bitmap decodeByteArray(byte[] data, int offset, int length) {
        return decodeByteArray(data, offset, length, null);
    }

    private static void setDensityFromOptions(Bitmap outputBitmap, Options opts) {
        if (outputBitmap == null || opts == null) {
            return;
        }
        int density = opts.inDensity;
        if (density != 0) {
            outputBitmap.setDensity(density);
            int targetDensity = opts.inTargetDensity;
            if (targetDensity == 0 || density == targetDensity || density == opts.inScreenDensity) {
                return;
            }
            byte[] np = outputBitmap.getNinePatchChunk();
            boolean isNinePatch = np != null && NinePatch.isNinePatchChunk(np);
            if (opts.inScaled || isNinePatch) {
                outputBitmap.setDensity(targetDensity);
                return;
            }
            return;
        }
        if (opts.inBitmap != null) {
            outputBitmap.setDensity(Bitmap.getDefaultDensity());
        }
    }

    public static Bitmap decodeStream(InputStream is, Rect outPadding, Options opts) {
        if (is == null) {
            return null;
        }
        Options.validate(opts);
        Trace.traceBegin(2L, "decodeBitmap");
        try {
            Bitmap bm = getCacheBitmap(opts, LDS_KEY_PNG);
            if (bm == null) {
                if (is instanceof AssetManager.AssetInputStream) {
                    long asset = ((AssetManager.AssetInputStream) is).getNativeAsset();
                    bm = nativeDecodeAsset(asset, outPadding, opts, Options.nativeInBitmap(opts), Options.nativeColorSpace(opts));
                } else {
                    bm = decodeStreamInternal(is, outPadding, opts);
                }
            }
            tryCacheBitmap(opts, bm);
            if (bm == null && opts != null && opts.inBitmap != null) {
                throw new IllegalArgumentException("Problem decoding into existing bitmap");
            }
            setDensityFromOptions(bm, opts);
            if (bm != null && (is instanceof AssetManager.AssetInputStream)) {
                bm.addNightModeFlag(2048);
                if (NightModeController.getInstance().isSupportVivoNightMode() && NightModeController.getInstance().isNightMode()) {
                    NightModeUtils.readBitmap(bm);
                }
            }
            return bm;
        } finally {
            Trace.traceEnd(2L);
        }
    }

    private static Bitmap decodeStreamInternal(InputStream is, Rect outPadding, Options opts) {
        byte[] tempStorage = opts != null ? opts.inTempStorage : null;
        if (tempStorage == null) {
            tempStorage = new byte[16384];
        }
        return nativeDecodeStream(is, tempStorage, outPadding, opts, Options.nativeInBitmap(opts), Options.nativeColorSpace(opts));
    }

    public static Bitmap decodeStream(InputStream is) {
        return decodeStream(is, null, null);
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor fd, Rect outPadding, Options opts) {
        Bitmap bm;
        Options.validate(opts);
        Trace.traceBegin(2L, "decodeFileDescriptor");
        try {
            if (nativeIsSeekable(fd)) {
                bm = nativeDecodeFileDescriptor(fd, outPadding, opts, Options.nativeInBitmap(opts), Options.nativeColorSpace(opts));
            } else {
                FileInputStream fis = new FileInputStream(fd);
                try {
                    Bitmap bm2 = decodeStreamInternal(fis, outPadding, opts);
                    bm = bm2;
                } finally {
                    try {
                        fis.close();
                    } catch (Throwable th) {
                    }
                }
            }
            if (bm == null && opts != null && opts.inBitmap != null) {
                throw new IllegalArgumentException("Problem decoding into existing bitmap");
            }
            setDensityFromOptions(bm, opts);
            return bm;
        } finally {
            Trace.traceEnd(2L);
        }
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor fd) {
        return decodeFileDescriptor(fd, null, null);
    }

    public static boolean getProxyControl() {
        String ProxyControlProp = SystemProperties.get("persist.vivo.audio.feature.vivobitmap_optimize.enable", "off");
        if (ProxyControlProp == null) {
            return false;
        }
        if (ProxyControlProp.equalsIgnoreCase("on") || ProxyControlProp.equalsIgnoreCase("true")) {
            return true;
        }
        return false;
    }

    public static Bitmap getCacheBitmap(Options opts, String key) throws SecurityException, IllegalArgumentException {
        int cacheSize;
        String ProxyControlProp;
        Bitmap dstBitmap = null;
        if (opts == null || opts.inDensity != 320) {
            return null;
        }
        if (useVivoCacheOpt == -1) {
            String processName = ActivityThread.currentProcessName();
            useVivoCacheOpt = 0;
            if ("com.ludashi.benchmark".equals(processName)) {
                useVivoCacheOpt = 1;
            }
        }
        if (useVivoCacheOpt != 1 || !getProxyControl()) {
            return null;
        }
        if (!bEnablePfmcLog && (ProxyControlProp = SystemProperties.get("vivo.media.log.performance", MediaMetrics.Value.NO)) != null && ProxyControlProp.equalsIgnoreCase(MediaMetrics.Value.YES)) {
            bEnablePfmcLog = true;
        }
        if (mRamSize == 0) {
            mRamSize = getTotalMemory();
        }
        if (mRamSize < 4) {
            if (true == bEnablePfmcLog) {
                Log.d(TAG, "RAMSize: " + String.valueOf(mRamSize) + "Gb");
            }
            return null;
        }
        if (true == bEnablePfmcLog) {
            Log.d(TAG, "RAMSize: " + String.valueOf(mRamSize) + "Gb");
            Trace.traceBegin(2L, "OptBitmap");
        }
        if (mLocalCache == null) {
            Process.setThreadPriority(-1000);
            int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
            if (opts.inTargetDensity > 480) {
                cacheSize = (maxMemory / 8) / 8;
            } else {
                int cacheSize2 = maxMemory / 8;
                cacheSize = (cacheSize2 / 8) / 4;
            }
            mLocalCache = new LruCache<String, Bitmap>(cacheSize) { // from class: android.graphics.BitmapFactory.1
                AnonymousClass1(int cacheSize3) {
                    super(cacheSize3);
                }

                @Override // android.util.LruCache
                public int sizeOf(String key2, Bitmap bitmap) {
                    return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
                }
            };
            if (true == bEnablePfmcLog) {
                Log.d(TAG, "alloc cacheSize: " + String.valueOf(cacheSize3) + ", inTargetDensity: " + opts.inTargetDensity);
            }
        } else {
            dstBitmap = mLocalCache.get(key);
            if (true == bEnablePfmcLog && dstBitmap != null) {
                Log.d(TAG, "getCacheBitmap: " + dstBitmap.getVivoString() + ", W: " + String.valueOf(dstBitmap.getWidth()) + ", H: " + String.valueOf(dstBitmap.getHeight()) + ", cache size: " + mLocalCache.size() + ", " + mLocalCache);
            }
            if (mLocalCache.hitCount() % 10 == 0) {
                dstBitmap = null;
                Process.setThreadPriority(-1000);
            }
        }
        if (true == bEnablePfmcLog) {
            Trace.traceEnd(2L);
        }
        return dstBitmap;
    }

    /* renamed from: android.graphics.BitmapFactory$1 */
    class AnonymousClass1 extends LruCache<String, Bitmap> {
        AnonymousClass1(int cacheSize3) {
            super(cacheSize3);
        }

        @Override // android.util.LruCache
        public int sizeOf(String key2, Bitmap bitmap) {
            return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
        }
    }

    public static void tryCacheBitmap(Options opts, Bitmap dstBitmap) {
        if (opts != null && opts.inDensity == 320 && dstBitmap != null && useVivoCacheOpt == 1 && getProxyControl() && mLocalCache != null && dstBitmap.getVivoString() != null && dstBitmap.getVivoString().equals(LDS_KEY_PNG) && mLocalCache.size() == 0) {
            mLocalCache.put(LDS_KEY_PNG, dstBitmap);
            if (true == bEnablePfmcLog) {
                Log.d(TAG, "tryCacheBitmap: " + dstBitmap.getVivoString() + ", cache size: " + mLocalCache.size() + ", " + mLocalCache);
            }
        }
    }

    public static long getTotalMemory() throws IOException {
        long initial_memory = 0;
        try {
            FileReader localFileReader = new FileReader("/proc/meminfo");
            BufferedReader localBufferedReader = new BufferedReader(localFileReader, 8192);
            String str2 = localBufferedReader.readLine();
            String[] arrayOfString = str2.split("\\s+");
            for (String num : arrayOfString) {
                Log.i(str2, num + "\t");
            }
            int i = Integer.valueOf(arrayOfString[1]).intValue();
            initial_memory = (i / 1024) / 1024;
            localBufferedReader.close();
            return initial_memory;
        } catch (IOException e) {
            e.printStackTrace();
            return initial_memory;
        }
    }
}
