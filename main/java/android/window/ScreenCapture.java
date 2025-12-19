package android.window;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.ScreenCapture;
import com.android.window.flags.Flags;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.ObjIntConsumer;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes4.dex */
public class ScreenCapture {
    private static final int SCREENSHOT_WAIT_TIME_S = Build.HW_TIMEOUT_MULTIPLIER * 4;
    private static final String TAG = "ScreenCapture";

    public static native long getNativeListenerFinalizer();

    private static native int nativeCaptureDisplay(DisplayCaptureArgs displayCaptureArgs, long j);

    private static native int nativeCaptureLayers(LayerCaptureArgs layerCaptureArgs, long j, boolean z);

    public static native long nativeCreateScreenCaptureListener(ObjIntConsumer<ScreenshotHardwareBuffer> objIntConsumer);

    public static native long nativeReadListenerFromParcel(Parcel parcel);

    public static native void nativeWriteListenerToParcel(long j, Parcel parcel);

    public static int captureDisplay(DisplayCaptureArgs captureArgs, ScreenCaptureListener captureListener) {
        return nativeCaptureDisplay(captureArgs, captureListener.mNativeObject);
    }

    public static ScreenshotHardwareBuffer captureDisplay(DisplayCaptureArgs captureArgs) {
        SynchronousScreenCaptureListener syncScreenCapture = createSyncCaptureListener();
        int status = captureDisplay(captureArgs, syncScreenCapture);
        if (status != 0) {
            return null;
        }
        try {
            return syncScreenCapture.getBuffer();
        } catch (Exception e) {
            return null;
        }
    }

    public static ScreenshotHardwareBuffer captureLayers(SurfaceControl layer, Rect sourceCrop, float frameScale) {
        return captureLayers(layer, sourceCrop, frameScale, 1);
    }

    public static ScreenshotHardwareBuffer captureLayers(SurfaceControl layer, Rect sourceCrop, float frameScale, int format) {
        LayerCaptureArgs captureArgs = new LayerCaptureArgs.Builder(layer).setSourceCrop(sourceCrop).setFrameScale(frameScale).setPixelFormat(format).build();
        return captureLayers(captureArgs);
    }

    public static ScreenshotHardwareBuffer captureLayers(LayerCaptureArgs captureArgs) {
        SynchronousScreenCaptureListener syncScreenCapture = createSyncCaptureListener();
        int status = nativeCaptureLayers(captureArgs, syncScreenCapture.mNativeObject, Flags.syncScreenCapture());
        if (status != 0) {
            return null;
        }
        try {
            return syncScreenCapture.getBuffer();
        } catch (Exception e) {
            return null;
        }
    }

    public static ScreenshotHardwareBuffer captureLayersExcluding(SurfaceControl layer, Rect sourceCrop, float frameScale, int format, SurfaceControl[] exclude) {
        LayerCaptureArgs captureArgs = new LayerCaptureArgs.Builder(layer).setSourceCrop(sourceCrop).setFrameScale(frameScale).setPixelFormat(format).setExcludeLayers(exclude).build();
        return captureLayers(captureArgs);
    }

    public static int captureLayers(LayerCaptureArgs captureArgs, ScreenCaptureListener captureListener) {
        return nativeCaptureLayers(captureArgs, captureListener.mNativeObject, false);
    }

    public static class ScreenshotHardwareBuffer {
        private final ColorSpace mColorSpace;
        private final boolean mContainsHdrLayers;
        private final boolean mContainsSdr2HdrLayers;
        private final boolean mContainsSecureLayers;
        private final HardwareBuffer mHardwareBuffer;

        public ScreenshotHardwareBuffer(HardwareBuffer hardwareBuffer, ColorSpace colorSpace, boolean containsSecureLayers, boolean containsHdrLayers, boolean capturedSdr2HdrLayers) {
            this.mHardwareBuffer = hardwareBuffer;
            this.mColorSpace = colorSpace;
            this.mContainsSecureLayers = containsSecureLayers;
            this.mContainsHdrLayers = containsHdrLayers;
            this.mContainsSdr2HdrLayers = capturedSdr2HdrLayers;
        }

        private static ScreenshotHardwareBuffer createFromNative(HardwareBuffer hardwareBuffer, int dataspace, boolean containsSecureLayers, boolean containsHdrLayers, boolean capturedSdr2HdrLayers) {
            ColorSpace colorSpace = ColorSpace.getFromDataSpace(dataspace);
            return new ScreenshotHardwareBuffer(hardwareBuffer, colorSpace != null ? colorSpace : ColorSpace.get(ColorSpace.Named.SRGB), containsSecureLayers, containsHdrLayers, capturedSdr2HdrLayers);
        }

        public ColorSpace getColorSpace() {
            return this.mColorSpace;
        }

        public HardwareBuffer getHardwareBuffer() {
            return this.mHardwareBuffer;
        }

        public boolean containsSecureLayers() {
            return this.mContainsSecureLayers;
        }

        public boolean containsHdrLayers() {
            return this.mContainsHdrLayers;
        }

        public boolean containsSdr2HdrLayers() {
            return this.mContainsSdr2HdrLayers;
        }

        public Bitmap asBitmap() {
            if (this.mHardwareBuffer == null) {
                Log.w(ScreenCapture.TAG, "Failed to take screenshot. Null screenshot object");
                return null;
            }
            return Bitmap.wrapHardwareBuffer(this.mHardwareBuffer, this.mColorSpace);
        }
    }

    public static class CaptureArgs implements Parcelable {
        public static final Parcelable.Creator<CaptureArgs> CREATOR = new Parcelable.Creator<CaptureArgs>() { // from class: android.window.ScreenCapture.CaptureArgs.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public CaptureArgs createFromParcel(Parcel in) {
                return new CaptureArgs(in);
            }

            @Override // android.os.Parcelable.Creator
            public CaptureArgs[] newArray(int size) {
                return new CaptureArgs[size];
            }
        };
        public final boolean mAllowBlackout;
        public final boolean mAllowProtected;
        public final boolean mCaptureSecureLayers;
        public final String[] mExcludeLayerNames;
        final SurfaceControl[] mExcludeLayers;
        public final float mFrameScaleX;
        public final float mFrameScaleY;
        public final boolean mGrayscale;
        public final boolean mHintForSeamlessTransition;
        public final boolean mKeepExcludeLayers;
        public final int mMaxLayerZ;
        public final int mMinLayerZ;
        public final int mPixelFormat;
        public final Rect mSourceCrop;
        public final long mUid;
        public final boolean mXdrEnabled;

        /* synthetic */ CaptureArgs(Parcel parcel, CaptureArgsIA captureArgsIA) {
            this(parcel);
        }

        /* synthetic */ CaptureArgs(Builder builder, CaptureArgsIA captureArgsIA) {
            this((Builder<? extends Builder<?>>) builder);
        }

        private CaptureArgs(Builder<? extends Builder<?>> builder) {
            this.mSourceCrop = new Rect();
            this.mPixelFormat = ((Builder) builder).mPixelFormat;
            this.mSourceCrop.set(((Builder) builder).mSourceCrop);
            this.mFrameScaleX = ((Builder) builder).mFrameScaleX;
            this.mFrameScaleY = ((Builder) builder).mFrameScaleY;
            this.mCaptureSecureLayers = ((Builder) builder).mCaptureSecureLayers;
            this.mAllowProtected = ((Builder) builder).mAllowProtected;
            this.mUid = ((Builder) builder).mUid;
            this.mGrayscale = ((Builder) builder).mGrayscale;
            this.mExcludeLayers = ((Builder) builder).mExcludeLayers;
            this.mHintForSeamlessTransition = ((Builder) builder).mHintForSeamlessTransition;
            this.mXdrEnabled = ((Builder) builder).mXdrEnabled;
            this.mAllowBlackout = !((Builder) builder).mNotCaptureBlackout;
            this.mKeepExcludeLayers = ((Builder) builder).mKeepExcludeLayers;
            this.mExcludeLayerNames = ((Builder) builder).mExcludeLayerNames;
            this.mMinLayerZ = ((Builder) builder).mMinLayerZ;
            this.mMaxLayerZ = ((Builder) builder).mMaxLayerZ;
        }

        private CaptureArgs(Parcel in) {
            this.mSourceCrop = new Rect();
            this.mPixelFormat = in.readInt();
            this.mSourceCrop.readFromParcel(in);
            this.mFrameScaleX = in.readFloat();
            this.mFrameScaleY = in.readFloat();
            this.mCaptureSecureLayers = in.readBoolean();
            this.mAllowProtected = in.readBoolean();
            this.mUid = in.readLong();
            this.mGrayscale = in.readBoolean();
            int excludeLayersLength = in.readInt();
            if (excludeLayersLength > 0) {
                this.mExcludeLayers = new SurfaceControl[excludeLayersLength];
                for (int index = 0; index < excludeLayersLength; index++) {
                    this.mExcludeLayers[index] = SurfaceControl.CREATOR.createFromParcel(in);
                }
            } else {
                this.mExcludeLayers = null;
            }
            this.mHintForSeamlessTransition = in.readBoolean();
            this.mXdrEnabled = in.readBoolean();
            this.mAllowBlackout = in.readBoolean();
            this.mKeepExcludeLayers = in.readBoolean();
            this.mExcludeLayerNames = in.readStringArray();
            this.mMinLayerZ = in.readInt();
            this.mMaxLayerZ = in.readInt();
        }

        public void release() {
            if (this.mExcludeLayers == null || this.mExcludeLayers.length == 0) {
                return;
            }
            for (SurfaceControl surfaceControl : this.mExcludeLayers) {
                if (surfaceControl != null) {
                    surfaceControl.release();
                }
            }
        }

        private long[] getNativeExcludeLayers() {
            if (this.mExcludeLayers == null || this.mExcludeLayers.length == 0) {
                return new long[0];
            }
            long[] nativeExcludeLayers = new long[this.mExcludeLayers.length];
            for (int index = 0; index < this.mExcludeLayers.length; index++) {
                nativeExcludeLayers[index] = this.mExcludeLayers[index].mNativeObject;
            }
            return nativeExcludeLayers;
        }

        public static class Builder<T extends Builder<T>> {
            private boolean mAllowProtected;
            private boolean mCaptureSecureLayers;
            private String[] mExcludeLayerNames;
            private SurfaceControl[] mExcludeLayers;
            private boolean mGrayscale;
            private boolean mHintForSeamlessTransition;
            private boolean mKeepExcludeLayers;
            private int mMaxLayerZ;
            private int mMinLayerZ;
            private boolean mNotCaptureBlackout;
            private boolean mXdrEnabled;
            private int mPixelFormat = 1;
            private final Rect mSourceCrop = new Rect();
            private float mFrameScaleX = 1.0f;
            private float mFrameScaleY = 1.0f;
            private long mUid = -1;

            public CaptureArgs build() {
                return new CaptureArgs(this);
            }

            public T setPixelFormat(int i) {
                this.mPixelFormat = i;
                return (T) getThis();
            }

            public T setSourceCrop(Rect rect) {
                if (rect == null) {
                    this.mSourceCrop.setEmpty();
                } else {
                    this.mSourceCrop.set(rect);
                }
                return (T) getThis();
            }

            public T setFrameScale(float f) {
                this.mFrameScaleX = f;
                this.mFrameScaleY = f;
                return (T) getThis();
            }

            public T setFrameScale(float f, float f2) {
                this.mFrameScaleX = f;
                this.mFrameScaleY = f2;
                return (T) getThis();
            }

            public T setCaptureSecureLayers(boolean z) {
                this.mCaptureSecureLayers = z;
                return (T) getThis();
            }

            public T setAllowProtected(boolean z) {
                this.mAllowProtected = z;
                return (T) getThis();
            }

            public T setUid(long j) {
                this.mUid = j;
                return (T) getThis();
            }

            public T setGrayscale(boolean z) {
                this.mGrayscale = z;
                return (T) getThis();
            }

            public T setXdrEnabled(boolean z) {
                this.mXdrEnabled = z;
                return (T) getThis();
            }

            public T setNotCaptureBlackout(boolean z) {
                this.mNotCaptureBlackout = z;
                return (T) getThis();
            }

            public T setMinLayerZ(int i) {
                this.mMinLayerZ = i;
                return (T) getThis();
            }

            public T setMaxLayerZ(int i) {
                this.mMaxLayerZ = i;
                return (T) getThis();
            }

            public T setExcludeLayers(String[] strArr, boolean z) {
                this.mKeepExcludeLayers = z;
                this.mExcludeLayerNames = strArr;
                return (T) getThis();
            }

            public T setExcludeLayers(SurfaceControl[] surfaceControlArr) {
                this.mExcludeLayers = surfaceControlArr;
                return (T) getThis();
            }

            public T setHintForSeamlessTransition(boolean z) {
                this.mHintForSeamlessTransition = z;
                return (T) getThis();
            }

            T getThis() {
                return this;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mPixelFormat);
            this.mSourceCrop.writeToParcel(dest, flags);
            dest.writeFloat(this.mFrameScaleX);
            dest.writeFloat(this.mFrameScaleY);
            dest.writeBoolean(this.mCaptureSecureLayers);
            dest.writeBoolean(this.mAllowProtected);
            dest.writeLong(this.mUid);
            dest.writeBoolean(this.mGrayscale);
            if (this.mExcludeLayers != null) {
                dest.writeInt(this.mExcludeLayers.length);
                for (SurfaceControl excludeLayer : this.mExcludeLayers) {
                    excludeLayer.writeToParcel(dest, flags);
                }
            } else {
                dest.writeInt(0);
            }
            dest.writeBoolean(this.mHintForSeamlessTransition);
            dest.writeBoolean(this.mXdrEnabled);
            dest.writeBoolean(this.mAllowBlackout);
            dest.writeBoolean(this.mKeepExcludeLayers);
            dest.writeStringArray(this.mExcludeLayerNames);
            dest.writeInt(this.mMinLayerZ);
            dest.writeInt(this.mMaxLayerZ);
        }

        /* renamed from: android.window.ScreenCapture$CaptureArgs$1 */
        class AnonymousClass1 implements Parcelable.Creator<CaptureArgs> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public CaptureArgs createFromParcel(Parcel in) {
                return new CaptureArgs(in);
            }

            @Override // android.os.Parcelable.Creator
            public CaptureArgs[] newArray(int size) {
                return new CaptureArgs[size];
            }
        }
    }

    public static class DisplayCaptureArgs extends CaptureArgs {
        private final IBinder mDisplayToken;
        private final int mHeight;
        private final int mWidth;

        /* synthetic */ DisplayCaptureArgs(Builder builder, DisplayCaptureArgsIA displayCaptureArgsIA) {
            this(builder);
        }

        private DisplayCaptureArgs(Builder builder) {
            super(builder);
            this.mDisplayToken = builder.mDisplayToken;
            this.mWidth = builder.mWidth;
            this.mHeight = builder.mHeight;
        }

        public static class Builder extends CaptureArgs.Builder<Builder> {
            private IBinder mDisplayToken;
            private int mHeight;
            private int mWidth;

            @Override // android.window.ScreenCapture.CaptureArgs.Builder
            public DisplayCaptureArgs build() {
                if (this.mDisplayToken == null) {
                    throw new IllegalStateException("Can't take screenshot with null display token");
                }
                return new DisplayCaptureArgs(this);
            }

            public Builder(IBinder displayToken) {
                setDisplayToken(displayToken);
            }

            public Builder setDisplayToken(IBinder displayToken) {
                this.mDisplayToken = displayToken;
                return this;
            }

            public Builder setSize(int width, int height) {
                this.mWidth = width;
                this.mHeight = height;
                return this;
            }

            @Override // android.window.ScreenCapture.CaptureArgs.Builder
            public Builder getThis() {
                return this;
            }
        }
    }

    public static class LayerCaptureArgs extends CaptureArgs {
        private final boolean mChildrenOnly;
        private final boolean mIsFilterMinScreen;
        private final long mNativeLayer;

        /* synthetic */ LayerCaptureArgs(Builder builder, LayerCaptureArgsIA layerCaptureArgsIA) {
            this(builder);
        }

        private LayerCaptureArgs(Builder builder) {
            super(builder);
            this.mChildrenOnly = builder.mChildrenOnly;
            this.mNativeLayer = builder.mLayer.mNativeObject;
            this.mIsFilterMinScreen = builder.mIsFilterMinScreen;
        }

        public static class Builder extends CaptureArgs.Builder<Builder> {
            private boolean mChildrenOnly = true;
            private boolean mIsFilterMinScreen = true;
            private SurfaceControl mLayer;

            @Override // android.window.ScreenCapture.CaptureArgs.Builder
            public LayerCaptureArgs build() {
                if (this.mLayer == null) {
                    throw new IllegalStateException("Can't take screenshot with null layer");
                }
                return new LayerCaptureArgs(this);
            }

            public Builder(SurfaceControl layer, CaptureArgs args) {
                setLayer(layer);
                setPixelFormat(args.mPixelFormat);
                setSourceCrop(args.mSourceCrop);
                setFrameScale(args.mFrameScaleX, args.mFrameScaleY);
                setCaptureSecureLayers(args.mCaptureSecureLayers);
                setAllowProtected(args.mAllowProtected);
                setUid(args.mUid);
                setGrayscale(args.mGrayscale);
                setExcludeLayers(args.mExcludeLayers);
                setHintForSeamlessTransition(args.mHintForSeamlessTransition);
                setXdrEnabled(args.mXdrEnabled);
                setNotCaptureBlackout(true ^ args.mAllowBlackout);
                setExcludeLayers(args.mExcludeLayerNames, args.mKeepExcludeLayers);
                setMinLayerZ(args.mMinLayerZ);
                setMaxLayerZ(args.mMaxLayerZ);
            }

            public Builder(SurfaceControl layer) {
                setLayer(layer);
            }

            public Builder setLayer(SurfaceControl layer) {
                this.mLayer = layer;
                return this;
            }

            public Builder setChildrenOnly(boolean childrenOnly) {
                this.mChildrenOnly = childrenOnly;
                return this;
            }

            public Builder setIsFilterMinScreen(boolean filterMinScreen) {
                this.mIsFilterMinScreen = filterMinScreen;
                return this;
            }

            @Override // android.window.ScreenCapture.CaptureArgs.Builder
            public Builder getThis() {
                return this;
            }
        }
    }

    public static class ScreenCaptureListener implements Parcelable {
        final long mNativeObject;
        private static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(ScreenCaptureListener.class.getClassLoader(), ScreenCapture.getNativeListenerFinalizer());
        public static final Parcelable.Creator<ScreenCaptureListener> CREATOR = new Parcelable.Creator<ScreenCaptureListener>() { // from class: android.window.ScreenCapture.ScreenCaptureListener.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public ScreenCaptureListener createFromParcel(Parcel in) {
                return new ScreenCaptureListener(in);
            }

            @Override // android.os.Parcelable.Creator
            public ScreenCaptureListener[] newArray(int size) {
                return new ScreenCaptureListener[0];
            }
        };

        /* synthetic */ ScreenCaptureListener(Parcel parcel, ScreenCaptureListenerIA screenCaptureListenerIA) {
            this(parcel);
        }

        public ScreenCaptureListener(ObjIntConsumer<ScreenshotHardwareBuffer> consumer) {
            this.mNativeObject = ScreenCapture.nativeCreateScreenCaptureListener(consumer);
            sRegistry.registerNativeAllocation(this, this.mNativeObject);
        }

        private ScreenCaptureListener(Parcel in) {
            if (in.readBoolean()) {
                this.mNativeObject = ScreenCapture.nativeReadListenerFromParcel(in);
                sRegistry.registerNativeAllocation(this, this.mNativeObject);
            } else {
                this.mNativeObject = 0L;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            if (this.mNativeObject == 0) {
                dest.writeBoolean(false);
            } else {
                dest.writeBoolean(true);
                ScreenCapture.nativeWriteListenerToParcel(this.mNativeObject, dest);
            }
        }

        /* renamed from: android.window.ScreenCapture$ScreenCaptureListener$1 */
        class AnonymousClass1 implements Parcelable.Creator<ScreenCaptureListener> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public ScreenCaptureListener createFromParcel(Parcel in) {
                return new ScreenCaptureListener(in);
            }

            @Override // android.os.Parcelable.Creator
            public ScreenCaptureListener[] newArray(int size) {
                return new ScreenCaptureListener[0];
            }
        }
    }

    public static SynchronousScreenCaptureListener createSyncCaptureListener() {
        final ScreenshotHardwareBuffer[] bufferRef = new ScreenshotHardwareBuffer[1];
        final CountDownLatch latch = new CountDownLatch(1);
        ObjIntConsumer<ScreenshotHardwareBuffer> consumer = new ObjIntConsumer() { // from class: android.window.ScreenCapture$$ExternalSyntheticLambda0
            @Override // java.util.function.ObjIntConsumer
            public final void accept(Object obj, int i) {
                ScreenCapture.lambda$createSyncCaptureListener$0(bufferRef, latch, (ScreenCapture.ScreenshotHardwareBuffer) obj, i);
            }
        };
        return new SynchronousScreenCaptureListener(consumer) { // from class: android.window.ScreenCapture.1
            private ObjIntConsumer<ScreenshotHardwareBuffer> mConsumer;
            final /* synthetic */ ScreenshotHardwareBuffer[] val$bufferRef;
            final /* synthetic */ ObjIntConsumer val$consumer;
            final /* synthetic */ CountDownLatch val$latch;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ObjIntConsumer consumer2, ObjIntConsumer consumer22, final CountDownLatch latch2, final ScreenshotHardwareBuffer[] bufferRef2) {
                super(consumer22);
                objIntConsumer = consumer22;
                countDownLatch = latch2;
                screenshotHardwareBufferArr = bufferRef2;
                this.mConsumer = objIntConsumer;
            }

            @Override // android.window.ScreenCapture.SynchronousScreenCaptureListener
            public ScreenshotHardwareBuffer getBuffer() {
                try {
                    if (!countDownLatch.await(ScreenCapture.SCREENSHOT_WAIT_TIME_S, TimeUnit.SECONDS)) {
                        Log.e(ScreenCapture.TAG, "Timed out waiting for screenshot results");
                        return null;
                    }
                    return screenshotHardwareBufferArr[0];
                } catch (Exception e) {
                    Log.e(ScreenCapture.TAG, "Failed to wait for screen capture result", e);
                    return null;
                }
            }
        };
    }

    static /* synthetic */ void lambda$createSyncCaptureListener$0(ScreenshotHardwareBuffer[] bufferRef, CountDownLatch latch, ScreenshotHardwareBuffer buffer, int status) {
        if (status != 0) {
            bufferRef[0] = null;
            Log.e(TAG, "Failed to generate screen capture. Error code: " + status);
        } else {
            bufferRef[0] = buffer;
        }
        latch.countDown();
    }

    /* renamed from: android.window.ScreenCapture$1 */
    class AnonymousClass1 extends SynchronousScreenCaptureListener {
        private ObjIntConsumer<ScreenshotHardwareBuffer> mConsumer;
        final /* synthetic */ ScreenshotHardwareBuffer[] val$bufferRef;
        final /* synthetic */ ObjIntConsumer val$consumer;
        final /* synthetic */ CountDownLatch val$latch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ObjIntConsumer consumer22, ObjIntConsumer consumer222, final CountDownLatch latch2, final ScreenshotHardwareBuffer[] bufferRef2) {
            super(consumer222);
            objIntConsumer = consumer222;
            countDownLatch = latch2;
            screenshotHardwareBufferArr = bufferRef2;
            this.mConsumer = objIntConsumer;
        }

        @Override // android.window.ScreenCapture.SynchronousScreenCaptureListener
        public ScreenshotHardwareBuffer getBuffer() {
            try {
                if (!countDownLatch.await(ScreenCapture.SCREENSHOT_WAIT_TIME_S, TimeUnit.SECONDS)) {
                    Log.e(ScreenCapture.TAG, "Timed out waiting for screenshot results");
                    return null;
                }
                return screenshotHardwareBufferArr[0];
            } catch (Exception e) {
                Log.e(ScreenCapture.TAG, "Failed to wait for screen capture result", e);
                return null;
            }
        }
    }

    public static abstract class SynchronousScreenCaptureListener extends ScreenCaptureListener {
        public abstract ScreenshotHardwareBuffer getBuffer();

        SynchronousScreenCaptureListener(ObjIntConsumer<ScreenshotHardwareBuffer> consumer) {
            super(consumer);
        }
    }
}
