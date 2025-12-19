package android.view;

import android.app.ActivityThread;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.view.SurfaceControl;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes4.dex */
public class LayerRecorderControl {

    public interface LayerRecorderObserver {
        void onRotationChanged(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long getNativeListenerFinalizer();

    private static native IBinder nativeCreateLayerRecorder(String str, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateLayerRecorderListener(LayerRecorderObserver layerRecorderObserver);

    private static native void nativeDestroyLayerRecorder(IBinder iBinder);

    private static native int nativeGetLayerRecorderId(IBinder iBinder);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeReadListenerFromParcel(Parcel parcel);

    private static native void nativeSetLayerRecorderState(IBinder iBinder, LayerRecorderState layerRecorderState);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeWriteListenerToParcel(long j, Parcel parcel);

    public static IBinder createLayerRecorder(String name, float frameRate) {
        return nativeCreateLayerRecorder(name, frameRate);
    }

    public static void destroyLayerRecorder(IBinder token) {
        if (token == null) {
            throw new IllegalArgumentException("layer recorder token must not be null");
        }
        nativeDestroyLayerRecorder(token);
    }

    public static int getLayerRecorderId(IBinder token) {
        if (token == null) {
            throw new IllegalArgumentException("layer recorder token must not be null");
        }
        return nativeGetLayerRecorderId(token);
    }

    public static void setLayerRecorderState(IBinder token, LayerRecorderState state) {
        if (token == null) {
            throw new IllegalArgumentException("layer recorder token must not be null");
        }
        nativeSetLayerRecorderState(token, state);
    }

    public static void setRecorderLayerMask(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int recorderId) {
        transaction.setRecorderLayerMask(surfaceControl, recorderId).apply();
    }

    public static final class LayerRecorderListener implements Parcelable {
        private final long mNativeObject;
        private static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(LayerRecorderListener.class.getClassLoader(), LayerRecorderControl.getNativeListenerFinalizer());
        public static final Parcelable.Creator<LayerRecorderListener> CREATOR = new Parcelable.Creator<LayerRecorderListener>() { // from class: android.view.LayerRecorderControl.LayerRecorderListener.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerRecorderListener createFromParcel(Parcel in) {
                return new LayerRecorderListener(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerRecorderListener[] newArray(int size) {
                return new LayerRecorderListener[0];
            }
        };

        public LayerRecorderListener(LayerRecorderObserver observer) {
            this.mNativeObject = LayerRecorderControl.nativeCreateLayerRecorderListener(observer);
            sRegistry.registerNativeAllocation(this, this.mNativeObject);
        }

        private LayerRecorderListener(Parcel in) {
            if (in.readBoolean()) {
                this.mNativeObject = LayerRecorderControl.nativeReadListenerFromParcel(in);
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
                LayerRecorderControl.nativeWriteListenerToParcel(this.mNativeObject, dest);
            }
        }
    }

    public static final class LayerRecorderState implements Parcelable {
        public static final Parcelable.Creator<LayerRecorderState> CREATOR = new Parcelable.Creator<LayerRecorderState>() { // from class: android.view.LayerRecorderControl.LayerRecorderState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerRecorderState createFromParcel(Parcel in) {
                return new LayerRecorderState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerRecorderState[] newArray(int size) {
                return new LayerRecorderState[size];
            }
        };
        private static final int LR_ALL_FLAGS_CHANGED = -1;
        public static final int LR_BLUR_CONTAINS_MASK_FLAG = 1;
        private static final int LR_BLUR_EFFECT_CHANGED = 16;
        private static final int LR_BLUR_FLAGS_CHANGED = 32;
        private static final int LR_FRAME_RATE_CHANGED = 4;
        private static final int LR_IGNORE_LAYERS_CHANGED = 64;
        private static final int LR_LISTENER_CHANGED = 2;
        private static final int LR_SOURCE_CROP_CHANGED = 8;
        private static final int LR_SURFACE_CHANGED = 1;
        private float[] mBlurParams;
        private final int mChanges;
        private final int mFlags;
        private final String[] mIgnoreLayerNames;
        private final long mNativeListener;
        private final long mNativeSurface;
        private final int mOwnerPid;
        private final String mOwnerPkgName;
        private final float mRequestedRefreshRate;
        private final Rect mSourceCrop;

        private LayerRecorderState(Builder builder) {
            this.mBlurParams = new float[23];
            if (builder.mSurface != null) {
                synchronized (builder.mSurface.mLock) {
                    this.mNativeSurface = builder.mSurface.mNativeObject;
                }
            } else {
                this.mNativeSurface = 0L;
            }
            if (builder.mListener != null) {
                this.mNativeListener = builder.mListener.mNativeObject;
            } else {
                this.mNativeListener = 0L;
            }
            this.mRequestedRefreshRate = builder.mRequestedRefreshRate;
            if (builder.mBlurExtensions != null) {
                this.mBlurParams = builder.mBlurExtensions.toArray();
            }
            this.mSourceCrop = builder.mSourceCrop;
            this.mFlags = builder.mFlags;
            this.mChanges = builder.mChanges;
            this.mOwnerPid = builder.mOwnerPid;
            this.mOwnerPkgName = builder.mOwnerPkgName;
            this.mIgnoreLayerNames = builder.mIgnoreLayerNames;
        }

        private LayerRecorderState(Parcel in) {
            this.mBlurParams = new float[23];
            this.mNativeSurface = in.readLong();
            this.mNativeListener = in.readLong();
            this.mRequestedRefreshRate = in.readFloat();
            in.readFloatArray(this.mBlurParams);
            this.mSourceCrop = (Rect) in.readTypedObject(Rect.CREATOR);
            this.mFlags = in.readInt();
            this.mChanges = in.readInt();
            this.mOwnerPid = in.readInt();
            this.mOwnerPkgName = in.readString();
            this.mIgnoreLayerNames = in.readStringArray();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.mNativeSurface);
            dest.writeLong(this.mNativeListener);
            dest.writeFloat(this.mRequestedRefreshRate);
            dest.writeFloatArray(this.mBlurParams);
            dest.writeTypedObject(this.mSourceCrop, 0);
            dest.writeInt(this.mFlags);
            dest.writeInt(this.mChanges);
            dest.writeInt(this.mOwnerPid);
            dest.writeString(this.mOwnerPkgName);
            dest.writeStringArray(this.mIgnoreLayerNames);
        }

        public static class Builder {
            private int mChanges = 0;
            private Rect mSourceCrop = new Rect(0, 0, -1, -1);
            private BlurExtensions mBlurExtensions = new BlurExtensions.Builder().build();
            private float mRequestedRefreshRate = 0.0f;
            private Surface mSurface = null;
            private LayerRecorderListener mListener = null;
            private int mFlags = 0;
            private int mOwnerPid = 0;
            private String mOwnerPkgName = "unknown";
            private String[] mIgnoreLayerNames = new String[0];

            public Builder setSurface(Surface surface) {
                if (surface == null) {
                    throw new IllegalArgumentException("output surface must not be null");
                }
                this.mSurface = surface;
                this.mOwnerPid = Process.myPid();
                this.mOwnerPkgName = ActivityThread.currentProcessName();
                this.mChanges |= 1;
                return this;
            }

            public Builder setListener(LayerRecorderListener listener) {
                this.mListener = listener;
                this.mChanges |= 2;
                return this;
            }

            public Builder setFrameRate(float frameRate) {
                this.mRequestedRefreshRate = frameRate;
                this.mChanges |= 4;
                return this;
            }

            public Builder setBlurExtensions(BlurExtensions extensions) {
                this.mBlurExtensions = extensions;
                this.mChanges |= 16;
                return this;
            }

            public Builder setSourceCrop(Rect sourceCrop) {
                this.mSourceCrop = sourceCrop;
                this.mChanges |= 8;
                return this;
            }

            public Builder setFlags(int flags) {
                this.mFlags = flags;
                this.mChanges |= 32;
                return this;
            }

            public Builder setIgnoreLayerNames(String[] ignoreLayerNames) {
                this.mIgnoreLayerNames = ignoreLayerNames;
                this.mChanges |= 64;
                return this;
            }

            public LayerRecorderState build() {
                return new LayerRecorderState(this);
            }
        }
    }

    public static final class BlurExtensions {
        private final float blurRadius;
        private final int[] darkenMask;
        private final float darkenPercent;
        private final int[] fusionType;
        private final int gradientColor;
        private final float[] gradientRect;
        private final int maskColor1;
        private final int maskColor2;
        private final float[] opacity;
        private final float saturation;
        private final int style;
        private final float[] threshold;
        private final float windowScale;

        @Retention(RetentionPolicy.SOURCE)
        public @interface BlurStyle {
            public static final int OptKawase = 0;
            public static final int SysExtend = -1;
        }

        float[] toArray() {
            return new float[]{this.blurRadius, this.style, this.gradientRect[0], this.gradientRect[1], this.gradientRect[2], this.gradientRect[3], this.gradientColor, this.saturation, this.maskColor1, this.maskColor2, this.opacity[0], this.opacity[1], this.opacity[2], this.fusionType[0], this.fusionType[1], this.fusionType[2], this.windowScale, this.threshold[0], this.threshold[1], this.threshold[2], this.darkenMask[0], this.darkenMask[1], this.darkenPercent};
        }

        private BlurExtensions(Builder builder) {
            this.blurRadius = builder.blurRadius;
            this.style = builder.style;
            this.gradientRect = builder.gradientRect;
            this.gradientColor = builder.gradientColor;
            this.saturation = builder.saturation;
            this.maskColor1 = builder.maskColor1;
            this.maskColor2 = builder.maskColor2;
            this.opacity = builder.opacity;
            this.fusionType = builder.fusionType;
            this.windowScale = builder.windowScale;
            this.threshold = builder.threshold;
            this.darkenMask = builder.darkenMask;
            this.darkenPercent = builder.darkenPercent;
        }

        public static class Builder {
            private float blurRadius = 0.0f;
            private int style = -1;
            private float[] gradientRect = {0.0f, 0.0f, 0.0f, 0.0f};
            private int gradientColor = 0;
            private float saturation = 1.0f;
            private int maskColor1 = 0;
            private int maskColor2 = 0;
            private final float[] opacity = {0.0f, 0.0f, 1.0f};
            private final int[] fusionType = {0, 0, 0};
            private float windowScale = 1.0f;
            private final float[] threshold = {0.0f, 0.0f, 0.0f};
            private final int[] darkenMask = {0, 0};
            private float darkenPercent = 0.0f;

            public Builder setBlurRadius(float blurRadius) {
                this.blurRadius = blurRadius;
                return this;
            }

            public Builder setStyle(int style) {
                this.style = style;
                return this;
            }

            public Builder setGradientRect(float startX, float startY, float endX, float endY) {
                this.gradientRect[0] = startX;
                this.gradientRect[1] = startY;
                this.gradientRect[2] = endX;
                this.gradientRect[3] = endY;
                return this;
            }

            public Builder setGradientColor(int color) {
                this.gradientColor = color;
                return this;
            }

            public Builder setGradientColorRGB(int r, int g, int b) {
                this.gradientColor = ((r & 255) << 16) | (-16777216) | ((g & 255) << 8) | (b & 255);
                return this;
            }

            public Builder setSaturation(float saturation) {
                this.saturation = saturation;
                return this;
            }

            public Builder setMaskColor1(int color) {
                this.maskColor1 = color;
                return this;
            }

            public Builder setMaskColorRGB1(int r, int g, int b) {
                this.maskColor1 = ((r & 255) << 16) | (-16777216) | ((g & 255) << 8) | (b & 255);
                return this;
            }

            public Builder setMaskColor2(int color) {
                this.maskColor2 = color;
                return this;
            }

            public Builder setMaskColorRGB2(int r, int g, int b) {
                this.maskColor2 = ((r & 255) << 16) | (-16777216) | ((g & 255) << 8) | (b & 255);
                return this;
            }

            public Builder setOpacity(float opacity0, float opacity1, float opacity2) {
                this.opacity[0] = opacity0;
                this.opacity[1] = opacity1;
                this.opacity[2] = opacity2;
                return this;
            }

            public Builder setFusionType(int fusionType0, int fusionType1, int fusionType2) {
                this.fusionType[0] = fusionType0;
                this.fusionType[1] = fusionType1;
                this.fusionType[2] = fusionType2;
                return this;
            }

            public Builder setWindowScale(float scale) {
                this.windowScale = scale;
                return this;
            }

            public Builder setThreshold(int thresholdOfGray, int thresholdOfAreaGray, float thresholdOfMax) {
                this.threshold[0] = thresholdOfGray;
                this.threshold[1] = thresholdOfAreaGray;
                this.threshold[2] = thresholdOfMax;
                return this;
            }

            public Builder setDarkenMask(int lightMask, int darkMask) {
                this.darkenMask[0] = lightMask;
                this.darkenMask[1] = darkMask;
                return this;
            }

            public Builder setDarkenPercent(float darkenPercent) {
                this.darkenPercent = darkenPercent;
                return this;
            }

            public BlurExtensions build() {
                return new BlurExtensions(this);
            }
        }
    }
}
