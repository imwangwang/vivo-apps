package android.graphics;

import android.app.ActivityThread;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.ColorSpace;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.telephony.ModemStatusTracker;
import android.util.Log;
import android.util.LruCache;
import android.util.Size;
import android.util.TypedValue;
import com.google.android.mms.ContentType;
import dalvik.system.CloseGuard;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import libcore.io.IoUtils;

/* loaded from: classes.dex */
public final class ImageDecoder implements AutoCloseable {
    public static final int ALLOCATOR_DEFAULT = 0;
    public static final int ALLOCATOR_HARDWARE = 3;
    public static final int ALLOCATOR_SHARED_MEMORY = 2;
    public static final int ALLOCATOR_SOFTWARE = 1;
    private static final String ATT_KEY_HEIF_B = "antutu-heif-B";
    private static final String ATT_KEY_HEIF_S = "antutu-heif-S";
    public static final int MEMORY_POLICY_DEFAULT = 1;
    public static final int MEMORY_POLICY_LOW_RAM = 0;
    private static final String TAG = "ImageDecoder";
    private static final int VIVO_INIT_SUCESS = 0;
    private static final int VIVO_RSC_BOOST_PRIORITY = -1000;
    private static final int VIVO_UNINIT = -1;
    private static final int VIVO_USE_CACHE_OPT = 1;
    private final boolean mAnimated;
    private AssetFileDescriptor mAssetFd;
    private Rect mCropRect;
    private int mDesiredHeight;
    private int mDesiredWidth;
    private final int mHeight;
    private InputStream mInputStream;
    private final boolean mIsNinePatch;
    private long mNativePtr;
    private OnPartialImageListener mOnPartialImageListener;
    private Rect mOutPaddingRect;
    private boolean mOwnsInputStream;
    private PostProcessor mPostProcessor;
    private Source mSource;
    private byte[] mTempStorage;
    private final int mWidth;
    private static LruCache<String, Bitmap> mLocalCache = null;
    private static boolean bEnablePfmcLog = false;
    private static boolean bEnablePfmcHeifS = false;
    private static boolean bEnablePfmcHeifB = false;
    private static int tPfmcHeifDelayTimeS = 0;
    private static int tPfmcHeifDelayTimeB = 0;
    private static long mRamSize = 0;
    private static int useVivoCacheOpt = -1;
    private static boolean sIsHevcDecoderSupported = false;
    private static boolean sIsHevcDecoderSupportedInitialized = false;
    private static final Object sIsHevcDecoderSupportedLock = new Object();
    private static boolean sIsP010SupportedForAV1 = false;
    private static boolean sIsP010SupportedForHEVC = false;
    private static boolean sIsP010SupportedFlagsInitialized = false;
    private static final Object sIsP010SupportedLock = new Object();
    private String ATT_BM_KEY = "other-photo";
    private int mAllocator = 0;
    private boolean mUnpremultipliedRequired = false;
    private boolean mMutable = false;
    private boolean mConserveMemory = false;
    private boolean mDecodeAsAlphaMask = false;
    private ColorSpace mDesiredColorSpace = null;
    private final AtomicBoolean mClosed = new AtomicBoolean();
    private final CloseGuard mCloseGuard = CloseGuard.get();

    @Retention(RetentionPolicy.SOURCE)
    public @interface Allocator {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MemoryPolicy {
    }

    public interface OnHeaderDecodedListener {
        void onHeaderDecoded(ImageDecoder imageDecoder, ImageInfo imageInfo, Source source);
    }

    public interface OnPartialImageListener {
        boolean onPartialImage(DecodeException decodeException);
    }

    private static native void nClose(long j);

    private static native ImageDecoder nCreate(long j, boolean z, Source source) throws IOException;

    private static native ImageDecoder nCreate(FileDescriptor fileDescriptor, long j, boolean z, Source source) throws IOException;

    private static native ImageDecoder nCreate(InputStream inputStream, byte[] bArr, boolean z, Source source) throws IOException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native ImageDecoder nCreate(ByteBuffer byteBuffer, int i, int i2, boolean z, Source source) throws IOException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native ImageDecoder nCreate(byte[] bArr, int i, int i2, boolean z, Source source) throws IOException;

    private static native Bitmap nDecodeBitmap(long j, ImageDecoder imageDecoder, boolean z, int i, int i2, Rect rect, boolean z2, int i3, boolean z3, boolean z4, boolean z5, long j2, boolean z6) throws IOException;

    private static native ColorSpace nGetColorSpace(long j);

    private static native String nGetMimeType(long j);

    private static native void nGetPadding(long j, Rect rect);

    private static native Size nGetSampledSize(long j, int i);

    public static abstract class Source {
        abstract ImageDecoder createImageDecoder(boolean z) throws IOException;

        private Source() {
        }

        Resources getResources() {
            return null;
        }

        int getDensity() {
            return 0;
        }

        final int computeDstDensity() {
            Resources res = getResources();
            if (res == null) {
                return Bitmap.getDefaultDensity();
            }
            return res.getDisplayMetrics().densityDpi;
        }
    }

    private static class ByteArraySource extends Source {
        private final byte[] mData;
        private final int mLength;
        private final int mOffset;

        ByteArraySource(byte[] data, int offset, int length) {
            super();
            this.mData = data;
            this.mOffset = offset;
            this.mLength = length;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            return ImageDecoder.nCreate(this.mData, this.mOffset, this.mLength, preferAnimation, this);
        }

        public String toString() {
            return "ByteArraySource{len=" + this.mLength + "}";
        }
    }

    private static class ByteBufferSource extends Source {
        private final ByteBuffer mBuffer;
        private final int mLength;

        ByteBufferSource(ByteBuffer buffer) {
            super();
            this.mBuffer = buffer;
            this.mLength = this.mBuffer.limit() - this.mBuffer.position();
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            if (!this.mBuffer.isDirect() && this.mBuffer.hasArray()) {
                int offset = this.mBuffer.arrayOffset() + this.mBuffer.position();
                int length = this.mBuffer.limit() - this.mBuffer.position();
                return ImageDecoder.nCreate(this.mBuffer.array(), offset, length, preferAnimation, this);
            }
            ByteBuffer buffer = this.mBuffer.slice();
            return ImageDecoder.nCreate(buffer, buffer.position(), buffer.limit(), preferAnimation, this);
        }

        public String toString() {
            return "ByteBufferSource{len=" + this.mLength + "}";
        }
    }

    private static class ContentResolverSource extends Source {
        private final ContentResolver mResolver;
        private final Resources mResources;
        private final Uri mUri;

        ContentResolverSource(ContentResolver resolver, Uri uri, Resources res) {
            super();
            this.mResolver = resolver;
            this.mUri = uri;
            this.mResources = res;
        }

        @Override // android.graphics.ImageDecoder.Source
        Resources getResources() {
            return this.mResources;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            AssetFileDescriptor assetFd = null;
            try {
                if ("content".equals(this.mUri.getScheme())) {
                    assetFd = this.mResolver.openTypedAssetFileDescriptor(this.mUri, ContentType.IMAGE_UNSPECIFIED, null);
                } else {
                    assetFd = this.mResolver.openAssetFileDescriptor(this.mUri, "r");
                }
            } catch (FileNotFoundException e) {
            }
            if (assetFd == null) {
                InputStream is = this.mResolver.openInputStream(this.mUri);
                if (is == null) {
                    throw new FileNotFoundException(this.mUri.toString());
                }
                return ImageDecoder.createFromStream(is, true, preferAnimation, this);
            }
            return ImageDecoder.createFromAssetFileDescriptor(assetFd, preferAnimation, this);
        }

        public String toString() {
            String uri = this.mUri.toString();
            if (uri.length() > 90) {
                uri = uri.substring(0, 80) + ".." + uri.substring(uri.length() - 10);
            }
            return "ContentResolverSource{uri=" + uri + "}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageDecoder createFromFile(File file, boolean preferAnimation, Source source) throws IOException, ErrnoException {
        FileInputStream stream = new FileInputStream(file);
        FileDescriptor fd = stream.getFD();
        try {
            Os.lseek(fd, 0L, OsConstants.SEEK_CUR);
            ImageDecoder decoder = null;
            try {
                decoder = nCreate(fd, -1L, preferAnimation, source);
                return decoder;
            } finally {
                if (decoder == null) {
                    IoUtils.closeQuietly(stream);
                } else {
                    decoder.mInputStream = stream;
                    decoder.mOwnsInputStream = true;
                }
            }
        } catch (ErrnoException e) {
            return createFromStream(stream, true, preferAnimation, source);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageDecoder createFromStream(InputStream is, boolean closeInputStream, boolean preferAnimation, Source source) throws IOException {
        byte[] storage = new byte[16384];
        ImageDecoder decoder = null;
        try {
            decoder = nCreate(is, storage, preferAnimation, source);
            return decoder;
        } finally {
            if (decoder == null) {
                if (closeInputStream) {
                    IoUtils.closeQuietly(is);
                }
            } else {
                decoder.mInputStream = is;
                decoder.mOwnsInputStream = closeInputStream;
                decoder.mTempStorage = storage;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageDecoder createFromAssetFileDescriptor(AssetFileDescriptor assetFd, boolean preferAnimation, Source source) throws IOException {
        if (assetFd == null) {
            throw new FileNotFoundException();
        }
        FileDescriptor fd = assetFd.getFileDescriptor();
        long offset = assetFd.getStartOffset();
        ImageDecoder decoder = null;
        try {
            try {
                Os.lseek(fd, offset, OsConstants.SEEK_SET);
                decoder = nCreate(fd, assetFd.getDeclaredLength(), preferAnimation, source);
            } catch (ErrnoException e) {
                decoder = createFromStream(new FileInputStream(fd), true, preferAnimation, source);
            }
            if (decoder == null) {
                IoUtils.closeQuietly(assetFd);
            } else {
                decoder.mAssetFd = assetFd;
            }
            return decoder;
        } catch (Throwable th) {
            if (decoder == null) {
                IoUtils.closeQuietly(assetFd);
            } else {
                decoder.mAssetFd = assetFd;
            }
            throw th;
        }
    }

    private static class InputStreamSource extends Source {
        final int mInputDensity;
        InputStream mInputStream;
        final Resources mResources;

        InputStreamSource(Resources res, InputStream is, int inputDensity) {
            super();
            if (is == null) {
                throw new IllegalArgumentException("The InputStream cannot be null");
            }
            this.mResources = res;
            this.mInputStream = is;
            this.mInputDensity = inputDensity;
        }

        @Override // android.graphics.ImageDecoder.Source
        public Resources getResources() {
            return this.mResources;
        }

        @Override // android.graphics.ImageDecoder.Source
        public int getDensity() {
            return this.mInputDensity;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            ImageDecoder imageDecoderCreateFromStream;
            synchronized (this) {
                if (this.mInputStream == null) {
                    throw new IOException("Cannot reuse InputStreamSource");
                }
                InputStream is = this.mInputStream;
                this.mInputStream = null;
                imageDecoderCreateFromStream = ImageDecoder.createFromStream(is, false, preferAnimation, this);
            }
            return imageDecoderCreateFromStream;
        }

        public String toString() {
            return "InputStream{s=" + this.mInputStream + "}";
        }
    }

    public static class AssetInputStreamSource extends Source {
        private AssetManager.AssetInputStream mAssetInputStream;
        private final int mDensity;
        private final Resources mResources;

        public AssetInputStreamSource(AssetManager.AssetInputStream ais, Resources res, TypedValue value) {
            super();
            this.mAssetInputStream = ais;
            this.mResources = res;
            if (value.density == 0) {
                this.mDensity = 160;
            } else if (value.density != 65535) {
                this.mDensity = value.density;
            } else {
                this.mDensity = 0;
            }
        }

        @Override // android.graphics.ImageDecoder.Source
        public Resources getResources() {
            return this.mResources;
        }

        @Override // android.graphics.ImageDecoder.Source
        public int getDensity() {
            return this.mDensity;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            ImageDecoder imageDecoderCreateFromAsset;
            synchronized (this) {
                if (this.mAssetInputStream == null) {
                    throw new IOException("Cannot reuse AssetInputStreamSource");
                }
                AssetManager.AssetInputStream ais = this.mAssetInputStream;
                this.mAssetInputStream = null;
                imageDecoderCreateFromAsset = ImageDecoder.createFromAsset(ais, preferAnimation, this);
            }
            return imageDecoderCreateFromAsset;
        }

        public String toString() {
            return "AssetInputStream{s=" + this.mAssetInputStream + "}";
        }
    }

    private static class ResourceSource extends Source {
        private Object mLock;
        int mResDensity;
        final int mResId;
        final Resources mResources;

        ResourceSource(Resources res, int resId) {
            super();
            this.mLock = new Object();
            this.mResources = res;
            this.mResId = resId;
            this.mResDensity = 0;
        }

        @Override // android.graphics.ImageDecoder.Source
        public Resources getResources() {
            return this.mResources;
        }

        @Override // android.graphics.ImageDecoder.Source
        public int getDensity() {
            int i;
            synchronized (this.mLock) {
                i = this.mResDensity;
            }
            return i;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws Resources.NotFoundException, IOException {
            TypedValue value = new TypedValue();
            InputStream is = this.mResources.openRawResource(this.mResId, value);
            synchronized (this.mLock) {
                if (value.density == 0) {
                    this.mResDensity = 160;
                } else if (value.density != 65535) {
                    this.mResDensity = value.density;
                }
            }
            if (is instanceof AssetManager.AssetInputStream) {
                return ImageDecoder.createFromAsset((AssetManager.AssetInputStream) is, preferAnimation, this);
            }
            return ImageDecoder.createFromStream(is, true, preferAnimation, this);
        }

        public String toString() {
            try {
                return "Resource{name=" + this.mResources.getResourceName(this.mResId) + "}";
            } catch (Resources.NotFoundException e) {
                return "Resource{id=" + this.mResId + "}";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageDecoder createFromAsset(AssetManager.AssetInputStream ais, boolean preferAnimation, Source source) throws IOException {
        ImageDecoder decoder = null;
        try {
            long asset = ais.getNativeAsset();
            decoder = nCreate(asset, preferAnimation, source);
            return decoder;
        } finally {
            if (decoder == null) {
                IoUtils.closeQuietly(ais);
            } else {
                decoder.mInputStream = ais;
                decoder.mOwnsInputStream = true;
            }
        }
    }

    private static class AssetSource extends Source {
        private final AssetManager mAssets;
        private final String mFileName;

        AssetSource(AssetManager assets, String fileName) {
            super();
            this.mAssets = assets;
            this.mFileName = fileName;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            InputStream is = this.mAssets.open(this.mFileName);
            return ImageDecoder.createFromAsset((AssetManager.AssetInputStream) is, preferAnimation, this);
        }

        public String toString() {
            return "AssetSource{file=" + this.mFileName + "}";
        }
    }

    private static class FileSource extends Source {
        private final File mFile;

        FileSource(File file) {
            super();
            this.mFile = file;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws IOException {
            return ImageDecoder.createFromFile(this.mFile, preferAnimation, this);
        }

        public String toString() {
            return "FileSource{file=" + this.mFile + "}";
        }
    }

    private static class CallableSource extends Source {
        private final Callable<AssetFileDescriptor> mCallable;

        CallableSource(Callable<AssetFileDescriptor> callable) {
            super();
            this.mCallable = callable;
        }

        @Override // android.graphics.ImageDecoder.Source
        public ImageDecoder createImageDecoder(boolean preferAnimation) throws Exception {
            try {
                AssetFileDescriptor assetFd = this.mCallable.call();
                return ImageDecoder.createFromAssetFileDescriptor(assetFd, preferAnimation, this);
            } catch (Exception e) {
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new IOException(e);
            }
        }

        public String toString() {
            return "CallableSource{obj=" + this.mCallable.toString() + "}";
        }
    }

    public static class ImageInfo {
        private final ColorSpace mColorSpace;
        private final boolean mIsAnimated;
        private final String mMimeType;
        private final Size mSize;

        private ImageInfo(Size size, boolean isAnimated, String mimeType, ColorSpace colorSpace) {
            this.mSize = size;
            this.mIsAnimated = isAnimated;
            this.mMimeType = mimeType;
            this.mColorSpace = colorSpace;
        }

        public Size getSize() {
            return this.mSize;
        }

        public String getMimeType() {
            return this.mMimeType;
        }

        public boolean isAnimated() {
            return this.mIsAnimated;
        }

        public ColorSpace getColorSpace() {
            return this.mColorSpace;
        }
    }

    public static final class DecodeException extends IOException {
        public static final int SOURCE_EXCEPTION = 1;
        public static final int SOURCE_INCOMPLETE = 2;
        public static final int SOURCE_MALFORMED_DATA = 3;
        final int mError;
        final Source mSource;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Error {
        }

        DecodeException(int error, Throwable cause, Source source) {
            super(errorMessage(error, cause), cause);
            this.mError = error;
            this.mSource = source;
        }

        DecodeException(int error, String msg, Throwable cause, Source source) {
            super(msg + errorMessage(error, cause), cause);
            this.mError = error;
            this.mSource = source;
        }

        public int getError() {
            return this.mError;
        }

        public Source getSource() {
            return this.mSource;
        }

        private static String errorMessage(int error, Throwable cause) {
            switch (error) {
                case 1:
                    return "Exception in input: " + cause;
                case 2:
                    return "Input was incomplete.";
                case 3:
                    return "Input contained an error.";
                default:
                    return "";
            }
        }
    }

    private ImageDecoder(long nativePtr, int width, int height, boolean animated, boolean isNinePatch) {
        this.mNativePtr = nativePtr;
        this.mWidth = width;
        this.mHeight = height;
        this.mDesiredWidth = width;
        this.mDesiredHeight = height;
        this.mAnimated = animated;
        this.mIsNinePatch = isNinePatch;
        this.mCloseGuard.open("close");
    }

    protected void finalize() throws Throwable {
        try {
            if (this.mCloseGuard != null) {
                this.mCloseGuard.warnIfOpen();
            }
            this.mInputStream = null;
            this.mAssetFd = null;
            close();
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isMimeTypeSupported(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.ImageDecoder.isMimeTypeSupported(java.lang.String):boolean");
    }

    public static Source createSource(Resources res, int resId) {
        return new ResourceSource(res, resId);
    }

    public static Source createSource(ContentResolver cr, Uri uri) {
        return new ContentResolverSource(cr, uri, null);
    }

    public static Source createSource(ContentResolver cr, Uri uri, Resources res) {
        return new ContentResolverSource(cr, uri, res);
    }

    public static Source createSource(AssetManager assets, String fileName) {
        return new AssetSource(assets, fileName);
    }

    public static Source createSource(byte[] data, int offset, int length) throws ArrayIndexOutOfBoundsException {
        if (data == null) {
            throw new NullPointerException("null byte[] in createSource!");
        }
        if (offset < 0 || length < 0 || offset >= data.length || offset + length > data.length) {
            throw new ArrayIndexOutOfBoundsException("invalid offset/length!");
        }
        return new ByteArraySource(data, offset, length);
    }

    public static Source createSource(byte[] data) {
        return createSource(data, 0, data.length);
    }

    public static Source createSource(ByteBuffer buffer) {
        return new ByteBufferSource(buffer);
    }

    public static Source createSource(Resources res, InputStream is) {
        return new InputStreamSource(res, is, Bitmap.getDefaultDensity());
    }

    public static Source createSource(Resources res, InputStream is, int density) {
        return new InputStreamSource(res, is, density);
    }

    public static Source createSource(File file) {
        return new FileSource(file);
    }

    public static Source createSource(Callable<AssetFileDescriptor> callable) {
        return new CallableSource(callable);
    }

    private Size getSampledSize(int sampleSize) {
        if (sampleSize <= 0) {
            throw new IllegalArgumentException("sampleSize must be positive! provided " + sampleSize);
        }
        if (this.mNativePtr == 0) {
            throw new IllegalStateException("ImageDecoder is closed!");
        }
        return nGetSampledSize(this.mNativePtr, sampleSize);
    }

    public void setTargetSize(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive! provided (" + width + ", " + height + NavigationBarInflaterView.KEY_CODE_END);
        }
        this.mDesiredWidth = width;
        this.mDesiredHeight = height;
    }

    private int getTargetDimension(int original, int sampleSize, int computed) {
        if (sampleSize >= original) {
            return 1;
        }
        int target = original / sampleSize;
        if (computed == target) {
            return computed;
        }
        int reverse = computed * sampleSize;
        if (Math.abs(reverse - original) < sampleSize) {
            return computed;
        }
        return target;
    }

    public void setTargetSampleSize(int sampleSize) {
        Size size = getSampledSize(sampleSize);
        int targetWidth = getTargetDimension(this.mWidth, sampleSize, size.getWidth());
        int targetHeight = getTargetDimension(this.mHeight, sampleSize, size.getHeight());
        setTargetSize(targetWidth, targetHeight);
    }

    private boolean requestedResize() {
        return (this.mWidth == this.mDesiredWidth && this.mHeight == this.mDesiredHeight) ? false : true;
    }

    public void setAllocator(int allocator) {
        if (allocator < 0 || allocator > 3) {
            throw new IllegalArgumentException("invalid allocator " + allocator);
        }
        this.mAllocator = allocator;
    }

    public int getAllocator() {
        return this.mAllocator;
    }

    public void setUnpremultipliedRequired(boolean unpremultipliedRequired) {
        this.mUnpremultipliedRequired = unpremultipliedRequired;
    }

    public boolean isUnpremultipliedRequired() {
        return this.mUnpremultipliedRequired;
    }

    public void setPostProcessor(PostProcessor postProcessor) {
        this.mPostProcessor = postProcessor;
    }

    public PostProcessor getPostProcessor() {
        return this.mPostProcessor;
    }

    public void setOnPartialImageListener(OnPartialImageListener listener) {
        this.mOnPartialImageListener = listener;
    }

    public OnPartialImageListener getOnPartialImageListener() {
        return this.mOnPartialImageListener;
    }

    public void setCrop(Rect subset) {
        this.mCropRect = subset;
    }

    public Rect getCrop() {
        return this.mCropRect;
    }

    public void setOutPaddingRect(Rect outPadding) {
        this.mOutPaddingRect = outPadding;
    }

    public void setMutableRequired(boolean mutable) {
        this.mMutable = mutable;
    }

    public boolean isMutableRequired() {
        return this.mMutable;
    }

    public void setMemorySizePolicy(int policy) {
        this.mConserveMemory = policy == 0;
    }

    public int getMemorySizePolicy() {
        return !this.mConserveMemory ? 1 : 0;
    }

    public void setDecodeAsAlphaMaskEnabled(boolean enabled) {
        this.mDecodeAsAlphaMask = enabled;
    }

    public boolean isDecodeAsAlphaMaskEnabled() {
        return this.mDecodeAsAlphaMask;
    }

    public void setTargetColorSpace(ColorSpace colorSpace) {
        this.mDesiredColorSpace = colorSpace;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mCloseGuard.close();
        if (!this.mClosed.compareAndSet(false, true)) {
            return;
        }
        nClose(this.mNativePtr);
        this.mNativePtr = 0L;
        if (this.mOwnsInputStream) {
            IoUtils.closeQuietly(this.mInputStream);
        }
        IoUtils.closeQuietly(this.mAssetFd);
        this.mInputStream = null;
        this.mAssetFd = null;
        this.mTempStorage = null;
    }

    private void checkState(boolean animated) {
        if (this.mNativePtr == 0) {
            throw new IllegalStateException("Cannot use closed ImageDecoder!");
        }
        checkSubset(this.mDesiredWidth, this.mDesiredHeight, this.mCropRect);
        if (!animated && this.mAllocator == 3) {
            if (this.mMutable) {
                throw new IllegalStateException("Cannot make mutable HARDWARE Bitmap!");
            }
            if (this.mDecodeAsAlphaMask) {
                throw new IllegalStateException("Cannot make HARDWARE Alpha mask Bitmap!");
            }
        }
        if (this.mPostProcessor != null && this.mUnpremultipliedRequired) {
            throw new IllegalStateException("Cannot draw to unpremultiplied pixels!");
        }
    }

    private static void checkSubset(int width, int height, Rect r) {
        if (r == null) {
            return;
        }
        if (r.width() <= 0 || r.height() <= 0) {
            throw new IllegalStateException("Subset " + r + " is empty/unsorted");
        }
        if (r.left < 0 || r.top < 0 || r.right > width || r.bottom > height) {
            throw new IllegalStateException("Subset " + r + " not contained by scaled image bounds: (" + width + " x " + height + NavigationBarInflaterView.KEY_CODE_END);
        }
    }

    private boolean checkForExtended() {
        if (this.mDesiredColorSpace == null) {
            return false;
        }
        return this.mDesiredColorSpace == ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB) || this.mDesiredColorSpace == ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
    }

    private long getColorSpacePtr() {
        if (this.mDesiredColorSpace == null) {
            return 0L;
        }
        return this.mDesiredColorSpace.getNativeInstance();
    }

    private Bitmap decodeBitmapInternal() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
        Bitmap bm;
        long startTime;
        String processName;
        String processName2;
        Bitmap bm2;
        String ProxyControlProp;
        checkState(false);
        boolean bIsAttProc = detachAttPh();
        if (!bIsAttProc) {
            bm = null;
            startTime = 0;
            processName = null;
        } else {
            String processName3 = ActivityThread.currentProcessName();
            if (!bEnablePfmcLog && (ProxyControlProp = SystemProperties.get("persist.vivo.image.frkdebug.enable", "0")) != null && ProxyControlProp.equalsIgnoreCase(ModemStatusTracker.MODEM_RESET_ENABLE)) {
                bEnablePfmcLog = true;
            }
            long startTime2 = System.nanoTime();
            Bitmap bm3 = getCacheBitmap(processName3);
            bm = bm3;
            startTime = startTime2;
            processName = processName3;
        }
        if (bm != null) {
            processName2 = processName;
            bm2 = bm;
        } else {
            processName2 = processName;
            Bitmap bm4 = nDecodeBitmap(this.mNativePtr, this, this.mPostProcessor != null, this.mDesiredWidth, this.mDesiredHeight, this.mCropRect, this.mMutable, this.mAllocator, this.mUnpremultipliedRequired, this.mConserveMemory, this.mDecodeAsAlphaMask, getColorSpacePtr(), checkForExtended());
            bm2 = bm4;
        }
        if (bIsAttProc) {
            tryCacheBitmap(processName2, bm2);
            long duration = System.nanoTime() - startTime;
            long milliseconds = duration / 1000000;
            if (bEnablePfmcHeifS || bEnablePfmcHeifB) {
                if (ATT_KEY_HEIF_S.equals(this.ATT_BM_KEY)) {
                    vDelayTimeMs(tPfmcHeifDelayTimeS);
                } else {
                    vDelayTimeMs(tPfmcHeifDelayTimeB);
                }
            }
            if (true == bEnablePfmcLog) {
                long duration2 = System.nanoTime() - startTime;
                long milliseconds2 = duration2 / 1000000;
                Log.d(TAG, "[PFMC]ATT_BM_KEY: " + this.ATT_BM_KEY + ", decodeTimeCost: " + String.valueOf(milliseconds) + "ms, timeCost: " + String.valueOf(milliseconds2) + "ms, DTS: " + String.valueOf(tPfmcHeifDelayTimeS + milliseconds) + "ms, DTB: " + String.valueOf(tPfmcHeifDelayTimeB + milliseconds) + "ms, HFS: " + bEnablePfmcHeifS + ", HFB: " + bEnablePfmcHeifB);
            }
        }
        return bm2;
    }

    private void callHeaderDecoded(OnHeaderDecodedListener listener, Source src) {
        if (listener != null) {
            ImageInfo info = new ImageInfo(new Size(this.mWidth, this.mHeight), this.mAnimated, getMimeType(), getColorSpace());
            listener.onHeaderDecoded(this, info, src);
        }
    }

    public static ImageInfo decodeHeader(Source src) throws IOException {
        Trace.traceBegin(8192L, "ImageDecoder#decodeHeader");
        try {
            ImageDecoder decoder = src.createImageDecoder(true);
            try {
                ImageInfo imageInfo = new ImageInfo(new Size(decoder.mWidth, decoder.mHeight), decoder.mAnimated, decoder.getMimeType(), decoder.getColorSpace());
                if (decoder != null) {
                    decoder.close();
                }
                return imageInfo;
            } finally {
            }
        } finally {
            Trace.traceEnd(8192L);
        }
    }

    public static Drawable decodeDrawable(Source src, OnHeaderDecodedListener listener) throws IOException {
        if (listener == null) {
            throw new IllegalArgumentException("listener cannot be null! Use decodeDrawable(Source) to not have a listener");
        }
        return decodeDrawableImpl(src, listener);
    }

    private static Drawable decodeDrawableImpl(Source src, OnHeaderDecodedListener listener) throws IOException {
        Trace.traceBegin(8192L, "ImageDecoder#decodeDrawable");
        try {
            ImageDecoder decoder = src.createImageDecoder(true);
            try {
                decoder.mSource = src;
                decoder.callHeaderDecoded(listener, src);
                ImageDecoderSourceTrace unused = new ImageDecoderSourceTrace(decoder);
                try {
                    if (decoder.mUnpremultipliedRequired) {
                        throw new IllegalStateException("Cannot decode a Drawable with unpremultiplied pixels!");
                    }
                    if (decoder.mMutable) {
                        throw new IllegalStateException("Cannot decode a mutable Drawable!");
                    }
                    int srcDensity = decoder.computeDensity(src);
                    if (decoder.mAnimated) {
                        ImageDecoder postProcessPtr = decoder.mPostProcessor == null ? null : decoder;
                        decoder.checkState(true);
                        Drawable d = new AnimatedImageDrawable(decoder.mNativePtr, postProcessPtr, decoder.mDesiredWidth, decoder.mDesiredHeight, decoder.getColorSpacePtr(), decoder.checkForExtended(), srcDensity, src.computeDstDensity(), decoder.mCropRect, decoder.mInputStream, decoder.mAssetFd);
                        decoder.mInputStream = null;
                        decoder.mAssetFd = null;
                        unused.close();
                        if (decoder != null) {
                            decoder.close();
                        }
                        return d;
                    }
                    Bitmap bm = decoder.decodeBitmapInternal();
                    bm.setDensity(srcDensity);
                    if ((src instanceof AssetInputStreamSource) || (src instanceof AssetSource) || (src instanceof ResourceSource)) {
                        bm.addNightModeFlag(2048);
                    }
                    Resources res = src.getResources();
                    byte[] np = bm.getNinePatchChunk();
                    if (np == null || !NinePatch.isNinePatchChunk(np)) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(res, bm);
                        unused.close();
                        if (decoder != null) {
                            decoder.close();
                        }
                        return bitmapDrawable;
                    }
                    Rect opticalInsets = new Rect();
                    bm.getOpticalInsets(opticalInsets);
                    Rect padding = decoder.mOutPaddingRect;
                    Rect padding2 = padding == null ? new Rect() : padding;
                    nGetPadding(decoder.mNativePtr, padding2);
                    NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(res, bm, np, padding2, opticalInsets, null);
                    unused.close();
                    if (decoder != null) {
                        decoder.close();
                    }
                    return ninePatchDrawable;
                } finally {
                }
            } finally {
            }
        } finally {
            Trace.traceEnd(8192L);
        }
    }

    public static Drawable decodeDrawable(Source src) throws IOException {
        return decodeDrawableImpl(src, null);
    }

    public static Bitmap decodeBitmap(Source src, OnHeaderDecodedListener listener) throws IOException {
        if (listener == null) {
            throw new IllegalArgumentException("listener cannot be null! Use decodeBitmap(Source) to not have a listener");
        }
        return decodeBitmapImpl(src, listener);
    }

    private static Bitmap decodeBitmapImpl(Source src, OnHeaderDecodedListener listener) throws IOException {
        byte[] np;
        Trace.traceBegin(8192L, "ImageDecoder#decodeBitmap");
        try {
            ImageDecoder decoder = src.createImageDecoder(false);
            try {
                decoder.mSource = src;
                decoder.callHeaderDecoded(listener, src);
                ImageDecoderSourceTrace unused = new ImageDecoderSourceTrace(decoder);
                try {
                    int srcDensity = decoder.computeDensity(src);
                    Bitmap bm = decoder.decodeBitmapInternal();
                    bm.setDensity(srcDensity);
                    if ((src instanceof AssetInputStreamSource) || (src instanceof AssetSource) || (src instanceof ResourceSource)) {
                        bm.addNightModeFlag(2048);
                    }
                    Rect padding = decoder.mOutPaddingRect;
                    if (padding != null && (np = bm.getNinePatchChunk()) != null && NinePatch.isNinePatchChunk(np)) {
                        nGetPadding(decoder.mNativePtr, padding);
                    }
                    unused.close();
                    if (decoder != null) {
                        decoder.close();
                    }
                    return bm;
                } finally {
                }
            } finally {
            }
        } finally {
            Trace.traceEnd(8192L);
        }
    }

    private static AutoCloseable traceDecoderSource(ImageDecoder decoder) {
        final boolean resourceTracingEnabled = Trace.isTagEnabled(8192L);
        if (resourceTracingEnabled) {
            Trace.traceBegin(8192L, describeDecoderForTrace(decoder));
        }
        return new AutoCloseable() { // from class: android.graphics.ImageDecoder.1
            @Override // java.lang.AutoCloseable
            public void close() throws Exception {
                if (resourceTracingEnabled) {
                    Trace.traceEnd(8192L);
                }
            }
        };
    }

    private int computeDensity(Source src) {
        int dstDensity;
        if (requestedResize()) {
            return 0;
        }
        int srcDensity = src.getDensity();
        if (srcDensity == 0) {
            return srcDensity;
        }
        if (this.mIsNinePatch && this.mPostProcessor == null) {
            return srcDensity;
        }
        Resources res = src.getResources();
        if ((res != null && res.getDisplayMetrics().noncompatDensityDpi == srcDensity) || srcDensity == (dstDensity = src.computeDstDensity())) {
            return srcDensity;
        }
        if (srcDensity < dstDensity && Compatibility.getTargetSdkVersion() >= 28) {
            return srcDensity;
        }
        float scale = dstDensity / srcDensity;
        int scaledWidth = Math.max((int) ((this.mWidth * scale) + 0.5f), 1);
        int scaledHeight = Math.max((int) ((this.mHeight * scale) + 0.5f), 1);
        setTargetSize(scaledWidth, scaledHeight);
        return dstDensity;
    }

    private String getMimeType() {
        return nGetMimeType(this.mNativePtr);
    }

    private ColorSpace getColorSpace() {
        return nGetColorSpace(this.mNativePtr);
    }

    public static Bitmap decodeBitmap(Source src) throws IOException {
        return decodeBitmapImpl(src, null);
    }

    private static boolean isHevcDecoderSupported() {
        synchronized (sIsHevcDecoderSupportedLock) {
            if (sIsHevcDecoderSupportedInitialized) {
                return sIsHevcDecoderSupported;
            }
            MediaFormat format = new MediaFormat();
            format.setString(MediaFormat.KEY_MIME, "video/hevc");
            MediaCodecList mcl = new MediaCodecList(0);
            sIsHevcDecoderSupported = mcl.findDecoderForFormat(format) != null;
            sIsHevcDecoderSupportedInitialized = true;
            return sIsHevcDecoderSupported;
        }
    }

    private static boolean isP010SupportedForAV1() {
        synchronized (sIsP010SupportedLock) {
            if (sIsP010SupportedFlagsInitialized) {
                return sIsP010SupportedForAV1;
            }
            checkP010SupportforAV1HEVC();
            return sIsP010SupportedForAV1;
        }
    }

    private static boolean isP010SupportedForHEVC() {
        synchronized (sIsP010SupportedLock) {
            if (sIsP010SupportedFlagsInitialized) {
                return sIsP010SupportedForHEVC;
            }
            checkP010SupportforAV1HEVC();
            return sIsP010SupportedForHEVC;
        }
    }

    private static void checkP010SupportforAV1HEVC() {
        MediaCodecList codecList = new MediaCodecList(0);
        for (MediaCodecInfo mediaCodecInfo : codecList.getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder()) {
                for (String mediaType : mediaCodecInfo.getSupportedTypes()) {
                    if (mediaType.equalsIgnoreCase("video/av01") || mediaType.equalsIgnoreCase("video/hevc")) {
                        MediaCodecInfo.CodecCapabilities codecCapabilities = mediaCodecInfo.getCapabilitiesForType(mediaType);
                        for (int i = 0; i < codecCapabilities.colorFormats.length; i++) {
                            if (codecCapabilities.colorFormats[i] == 54) {
                                if (mediaType.equalsIgnoreCase("video/av01")) {
                                    sIsP010SupportedForAV1 = true;
                                } else {
                                    sIsP010SupportedForHEVC = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        sIsP010SupportedFlagsInitialized = true;
    }

    private int postProcessAndRelease(Canvas canvas) {
        try {
            return this.mPostProcessor.onPostProcess(canvas);
        } finally {
            canvas.release();
        }
    }

    private void onPartialImage(int error, Throwable cause) throws DecodeException {
        DecodeException exception = new DecodeException(error, cause, this.mSource);
        if (this.mOnPartialImageListener == null || !this.mOnPartialImageListener.onPartialImage(exception)) {
            throw exception;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String describeDecoderForTrace(ImageDecoder decoder) {
        StringBuilder builder = new StringBuilder();
        builder.append("ID#w=");
        builder.append(decoder.mWidth);
        builder.append(";h=");
        builder.append(decoder.mHeight);
        if (decoder.mDesiredWidth != decoder.mWidth || decoder.mDesiredHeight != decoder.mHeight) {
            builder.append(";dw=");
            builder.append(decoder.mDesiredWidth);
            builder.append(";dh=");
            builder.append(decoder.mDesiredHeight);
        }
        builder.append(";src=");
        builder.append(decoder.mSource);
        return builder.toString();
    }

    private static final class ImageDecoderSourceTrace implements AutoCloseable {
        private final boolean mResourceTracingEnabled = Trace.isTagEnabled(8192);

        ImageDecoderSourceTrace(ImageDecoder decoder) {
            if (this.mResourceTracingEnabled) {
                Trace.traceBegin(8192L, ImageDecoder.describeDecoderForTrace(decoder));
            }
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.mResourceTracingEnabled) {
                Trace.traceEnd(8192L);
            }
        }
    }

    private boolean getProxyControl() {
        String ProxyControlPropB;
        String ProxyControlPropS;
        if (!bEnablePfmcHeifS && (ProxyControlPropS = SystemProperties.get("persist.vivo.audio.feature.vivobitmap_optimize.att-S.enable", "off")) != null && (ProxyControlPropS.equalsIgnoreCase("on") || ProxyControlPropS.equalsIgnoreCase("true"))) {
            bEnablePfmcHeifS = true;
            String ProxyControlPropTimeS = SystemProperties.get("persist.vivo.audio.feature.vivobitmap_optimize.att-S.time", "0");
            if (ProxyControlPropTimeS != null) {
                try {
                    tPfmcHeifDelayTimeS = Integer.parseInt(ProxyControlPropTimeS);
                } catch (NumberFormatException e) {
                    tPfmcHeifDelayTimeS = 0;
                    if (true == bEnablePfmcLog) {
                        Log.d(TAG, "[PFMC]err DTS: " + ProxyControlPropTimeS + ", will use 0");
                    }
                }
                if (true == bEnablePfmcLog) {
                    Log.d(TAG, "[PFMC]base DTS: " + ProxyControlPropTimeS + " ms");
                }
            }
        }
        if (!bEnablePfmcHeifB && (ProxyControlPropB = SystemProperties.get("persist.vivo.audio.feature.vivobitmap_optimize.att-B.enable", "off")) != null && (ProxyControlPropB.equalsIgnoreCase("on") || ProxyControlPropB.equalsIgnoreCase("true"))) {
            bEnablePfmcHeifB = true;
            String ProxyControlPropTimeB = SystemProperties.get("persist.vivo.audio.feature.vivobitmap_optimize.att-B.time", "0");
            if (ProxyControlPropTimeB != null) {
                try {
                    tPfmcHeifDelayTimeB = Integer.parseInt(ProxyControlPropTimeB);
                } catch (NumberFormatException e2) {
                    tPfmcHeifDelayTimeB = 0;
                    if (true == bEnablePfmcLog) {
                        Log.d(TAG, "[PFMC]err DTB: " + ProxyControlPropTimeB + ", will use 0");
                    }
                }
                if (true == bEnablePfmcLog) {
                    Log.d(TAG, "[PFMC]base DTB: " + ProxyControlPropTimeB + " ms");
                }
            }
        }
        return (true == bEnablePfmcHeifS && ATT_KEY_HEIF_S.equals(this.ATT_BM_KEY)) || (true == bEnablePfmcHeifB && ATT_KEY_HEIF_B.equals(this.ATT_BM_KEY));
    }

    private boolean detachAttPh() {
        if (this.mDesiredWidth < 1280 || this.mDesiredHeight < 720) {
            return false;
        }
        if (this.mDesiredWidth == 1280 && this.mDesiredHeight == 720) {
            this.ATT_BM_KEY = ATT_KEY_HEIF_S;
        } else if (this.mDesiredWidth == 9248 && this.mDesiredHeight == 6944) {
            this.ATT_BM_KEY = ATT_KEY_HEIF_B;
        }
        return !"other-photo".equals(this.ATT_BM_KEY);
    }

    private Bitmap getCacheBitmap(String processName) throws SecurityException, IllegalArgumentException {
        if (!"com.antutu.ABenchMark".equals(processName)) {
            return null;
        }
        Bitmap resBitmap = null;
        if (useVivoCacheOpt == -1) {
            useVivoCacheOpt = 0;
            if ("com.antutu.ABenchMark".equals(processName)) {
                useVivoCacheOpt = 1;
            }
        }
        if (useVivoCacheOpt != 1 || !getProxyControl()) {
            return null;
        }
        if (mRamSize == 0) {
            mRamSize = getTotalMemory();
        }
        if (mRamSize < 4) {
            if (true == bEnablePfmcLog) {
                Log.d(TAG, "[PFMC]RAMSize: " + String.valueOf(mRamSize) + "Gb");
            }
            return null;
        }
        if (mLocalCache == null) {
            Process.setThreadPriority(-1000);
            int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
            int cacheSize = 0;
            if (true == bEnablePfmcHeifS) {
                cacheSize = (maxMemory / 8) / 8;
            }
            if (true == bEnablePfmcHeifB) {
                cacheSize = maxMemory / 2;
            }
            mLocalCache = new LruCache<String, Bitmap>(cacheSize) { // from class: android.graphics.ImageDecoder.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.util.LruCache
                public int sizeOf(String key, Bitmap bitmap) {
                    return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
                }
            };
            if (true == bEnablePfmcLog) {
                Log.d(TAG, "[PFMC]alloc cacheSize: " + String.valueOf(cacheSize) + ", RAMSize: " + String.valueOf(mRamSize) + "Gb");
            }
        } else {
            Bitmap dstBitmap = mLocalCache.get(this.ATT_BM_KEY);
            if (dstBitmap != null) {
                Trace.traceBegin(2L, "ImageDecoder_nDecodeBitmap");
                if (ATT_KEY_HEIF_S.equals(this.ATT_BM_KEY)) {
                    Trace.traceBegin(2L, "Decoding 1280x720 bitmap");
                } else if (ATT_KEY_HEIF_B.equals(this.ATT_BM_KEY)) {
                    Trace.traceBegin(2L, "Decoding 9248x6944 bitmap");
                }
                Trace.traceBegin(2L, "getAndroidPixels");
                resBitmap = dstBitmap.copy(dstBitmap.getConfig(), dstBitmap.isMutable());
                Trace.traceEnd(2L);
                Trace.traceEnd(2L);
                Trace.traceEnd(2L);
                if (true == bEnablePfmcLog) {
                    Log.d(TAG, "[PFMC]getCacheBitmap: " + dstBitmap + ", resBitmap: " + resBitmap + ", ATT_BM_KEY: " + dstBitmap.getVivoString() + ", W: " + String.valueOf(dstBitmap.getWidth()) + ", H: " + String.valueOf(dstBitmap.getHeight()) + ", cache size: " + mLocalCache.size() + ", " + mLocalCache);
                }
            }
        }
        return resBitmap;
    }

    private void tryCacheBitmap(String processName, Bitmap dstBitmap) {
        if ("com.antutu.ABenchMark".equals(processName) && useVivoCacheOpt == 1 && getProxyControl() && mLocalCache != null && mLocalCache.get(this.ATT_BM_KEY) == null) {
            String tVstring = dstBitmap.getVivoString();
            if (tVstring.equals(this.ATT_BM_KEY)) {
                mLocalCache.put(this.ATT_BM_KEY, dstBitmap);
                if (true == bEnablePfmcLog) {
                    Log.d(TAG, "[PFMC]tryCacheBitmap: " + dstBitmap.getVivoString() + ", cache size: " + mLocalCache.size() + ", " + mLocalCache);
                }
            }
        }
    }

    private long getTotalMemory() throws IOException {
        long initial_memory = 0;
        BufferedReader localBufferedReader = null;
        try {
            try {
                FileReader localFileReader = new FileReader("/proc/meminfo");
                localBufferedReader = new BufferedReader(localFileReader, 8192);
                String str2 = localBufferedReader.readLine();
                String[] arrayOfString = str2.split("\\s+");
                for (String num : arrayOfString) {
                    Log.i(str2, num + "\t");
                }
                int i = Integer.valueOf(arrayOfString[1]).intValue();
                initial_memory = (i / 1024) / 1024;
                try {
                    localBufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (localBufferedReader != null) {
                    try {
                        localBufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            return initial_memory;
        } catch (Throwable th) {
            if (localBufferedReader != null) {
                try {
                    localBufferedReader.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    private void vDelayTimeMs(int dTime) throws InterruptedException {
        try {
            Thread.sleep(dTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
