package android.view.blur;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.TtmlUtils;
import android.telephony.ModemStatusTracker;
import android.util.ArraySet;
import android.util.FtFeature;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import com.android.internal.org.bouncycastle.cms.CMSAttributeTableGenerator;
import com.vivo.common.utils.VLog;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes4.dex */
public interface IVivoBlurRender {
    public static final float G2_CORNER_RADIUS_FACTOR = 1.0f;
    public static final String KEY_G2_CORNER_RADIUS_FACTOR = "persist.sys.blur.g2_corner_radius_factor";
    public static final int ROTATION_FIXED = 1;
    public static final int ROTATION_FORCE_FROM_APP = 2;
    public static final int ROTATION_NORMAL = 0;
    public static final String TAG = "VivoBlurRender";
    public static final int VERSION = 6;
    public static final HashMap<String, Boolean> sUseFloatingLRProcess = new HashMap<>();
    public static final HashMap<String, HashSet<String>> sSpecificMaskSurfaceMap = new HashMap<>();
    public static final HashMap<String, String> sIMEWindowsMap = new HashMap<>();
    public static final ArraySet<String> sIMELayeringTargetBlackList = new ArraySet<>();

    public static class MaterialContentType {
        public static final int MATERIAL_TYPE_CONTENT = 1;
        public static final int MATERIAL_TYPE_NONE = -1;
        public static final int MATERIAL_TYPE_WINDOW = 0;
        public static final int MATERIAL_TYPE_WINDOW_AND_CONTENT = 3;
        public static final int MATERIAL_TYPE_WINDOW_NO_DELAY = 4;
        public static final int MATERIAL_TYPE_WINDOW_OR_CONTENT = 2;
    }

    public interface WallpaperSurfaceChangeListener {
        void onWallpaperSurfaceChanged(boolean z, SurfaceControl surfaceControl, Rect rect);
    }

    void clearBackdropBlurEffect(View view);

    void destroy();

    void dump(String str, PrintWriter printWriter);

    void enableBlurG2Style(View view, boolean z);

    void enableClipWhenBlend(View view, boolean z);

    void forceIgnoreWallpaperType(boolean z);

    void forceUpdateBackdropBlurEffectBackground(View view, boolean z);

    void informAttachedToWindow();

    void informDetachedFromWindow();

    void informLayoutRootView(int i, int i2, int i3, int i4);

    void informSizeChanged(int i, int i2, int i3, int i4);

    boolean isBlurReadyToShow();

    void notifyIMELayeringTargetChanged(SurfaceControl surfaceControl, boolean z);

    void notifyScreenRotationAnimState(int i);

    void onSurfaceViewSurfaceControlChange(SurfaceView surfaceView, SurfaceControl surfaceControl);

    boolean requestRecordNewFrame();

    void resetFrameDrawnWithBackgroundState();

    void setBackdropBlurEffect(View view, BlurGeometry blurGeometry);

    void setBlurAlpha(View view, float f);

    void setBlurBackgroundScale(View view, float f);

    void setBlurCornerRadius(View view, float f);

    void setBlurCustomized(View view, float f, float f2, int i, float f3, int i2, int i3, float f4, int i4, float f5, int i5);

    void setBlurDarkenPercent(View view, float f);

    void setBlurGradient(View view, float f, float f2, float f3, float f4, int i);

    void setBlurGroupId(View view, int i);

    void setBlurInvalidated(View view);

    void setBlurMaskColor(View view, int i, int i2, float f, int i3, int i4);

    void setBlurMaskFusion(View view, float f, int i, float f2, int i2, int i3, float f3, int i4, float f4, int i5);

    void setBlurRadius(View view, float f);

    void setBlurRegion(View view, RectF rectF, float f);

    void setBlurScale(View view, float f);

    void setBlurredBackground(View view, boolean z);

    void setFallbackMaskOpacity(View view, float f);

    void setForceRecording(boolean z);

    void setGlobalRecordingFrameRate(int i);

    void setGrayClear(View view, int i);

    void setMaxBlurFps(View view, int i);

    void setPreserveTexture(boolean z);

    void setSuppressLayerRecorder(boolean z);

    void setTargetingSurfaceView(SurfaceView surfaceView);

    void setVibrancyScaleFix(View view, float f);

    void suppressBlurUpdate(View view, boolean z);

    void usePreservedTexture(View view, boolean z);

    static boolean useFloatingLayerRecorder(String processName) {
        Boolean res = sUseFloatingLRProcess.get(processName);
        return isSupportViewBlur() && res != null && res.booleanValue();
    }

    static boolean isSupportViewBlur() throws NumberFormatException {
        if (!FtFeature.isFeatureSupport("vivo.software.spacesystem")) {
            return false;
        }
        try {
            int version = Integer.parseInt(FtFeature.getFeatureAttribute("vivo.software.spacesystem", "version", ModemStatusTracker.MODEM_RESET_ENABLE));
            return version >= 2;
        } catch (NumberFormatException e) {
            VLog.e(TAG, "isSupportViewBlur error: " + e.getMessage());
            return false;
        }
    }

    public static class BlurGeometry {
        public static final int ALLOWED_SF_BACKGROUND_BLUR_STYLE = -1;
        public static final int MAX_WINDOW_BLUR_RADIUS = 500;
        public static final int WINDOW_BLUR_ARRAY_LENGTH = 28;
        public static final int WINDOW_BLUR_PERF_LEVEL_0 = 0;
        public static final int WINDOW_BLUR_PERF_LEVEL_1 = 1;
        public static final int WINDOW_BLUR_PERF_LEVEL_2 = 2;
        public static final int WINDOW_BLUR_PERF_LEVEL_DEFAULT = -1;
        public RectF mBlurRegion;
        public long mGroupId;
        public long mNativeNoiseBitmapHandle;
        public long mNativeRuntimeShaderInstance;
        public long mNativeVibrancyBackgroundBitmapHandle;
        public int mVibrancyEffectType;
        public static String STYLE = "style";
        public static String CONTENT_TYPE = CMSAttributeTableGenerator.CONTENT_TYPE;
        public static String BLUR_RADIUS = "blurRadius";
        public static String SATURATION = "saturation";
        public static String MASK_COLOR1 = "maskColor1";
        public static String MASK_OPACITY1 = "maskOpacity1";
        public static String MASK_FUSION1 = "maskFusion1";
        public static String MASK_COLOR2 = "maskColor2";
        public static String MASK_OPACITY2 = "maskOpacity2";
        public static String MASK_FUSION2 = "maskFusion2";
        public static String FINAL_OPACITY = "finalOpacity";
        public static String FINAL_FUSION = "finalFusion";
        public static String CORNER_RADIUS_TL = "cornerRadiusTL";
        public static String CORNER_RADIUS_TR = "cornerRadiusTR";
        public static String CORNER_RADIUS_BL = "cornerRadiusBL";
        public static String CORNER_RADIUS_BR = "cornerRadiusBR";
        public static String REGION = TtmlUtils.TAG_REGION;
        public static String RADIUS = "radius";
        public static String X0 = "x0";
        public static String Y0 = "y0";
        public static String X1 = "x1";
        public static String Y1 = "y1";
        public static String COLORS = "colors";
        public static String THRESHOLD_OF_GRAY = "thresholdOfGray";
        public static String THRESHOLD_OF_AREA_GRAY = "thresholdOfAreaGray";
        public static String THRESHOLD_OF_MAX = "thresholdOfMax";
        public static String LIGHT_MASK = "lightMask";
        public static String DARK_MASK = "darkMask";
        public static String RUNTIME_SHADER = "RuntimeShader";
        public static String VIBRANCY_STYLE = "vibrancyStyle";
        public static String VIBRANCY_TYPE = "vibrancyType";
        public static String VIBRANCY_SHADER_BUILDER = "shaderBuilder";
        public static String CLEAR_GRAY_TYPE = "clearGrayType";
        public boolean mForceUpdateBackground = true;
        public boolean mNeedLayerRecorder = false;
        public float mCornerRadius = 0.0f;
        public boolean mEnableG2Style = false;
        public boolean mEnableClipWhenBlend = false;
        public float mBackgroundWindowScale = 1.0f;
        public boolean mOptimizedKawaseBlurEnabled = true;
        public boolean mSuppressed = false;
        public int mRequestedBlurFps = 240;
        public boolean mBlendWithBackground = false;
        public float mFallbackMaskOpacity = 1.0f;
        public boolean mBlurredBackground = false;
        public boolean mNeedNoDelayBlur = false;
        public int mClearGrayType = 0;
        public Boolean mAllowPreservedTexture = null;
        public float mDarkenPercent = 0.0f;
        public int mStyle = -2;
        public float mScale = 1.0f;
        public int mThresholdOfGray = 0;
        public int mThresholdOfAreaGray = 0;
        public float mThresholdOfMax = 0.0f;
        public int mLightMask = 0;
        public int mDarkMask = 0;
        public PointF mGradientStartPoint = new PointF();
        public PointF mGradientEndPoint = new PointF();
        public int mGradientColor = -1;
        public float mBlurRadius = 0.0f;
        public float mSaturation = 0.0f;
        public int mMaskColor_1 = 0;
        public float mMaskOpacity_1 = 0.0f;
        public int mMaskFusion_1 = 0;
        public int mMaskColor_2 = 0;
        public float mMaskOpacity_2 = 0.0f;
        public int mMaskFusion_2 = 0;
        public float mFinalOpacity = 1.0f;
        public int mFinalFusion = 0;
        public int mAlpha = 255;
        public boolean mWindowBlurClipToOutline = false;
        public float mCornerRadiusTL = 0.0f;
        public float mCornerRadiusTR = 0.0f;
        public float mCornerRadiusBL = 0.0f;
        public float mCornerRadiusBR = 0.0f;
        public float mVibrancyScaleFix = 1.0f;
        public int mWindowBlurPerfLevel = -1;
        public BlurRuntimeField mRuntimeField = new BlurRuntimeField();

        static class BlurRuntimeField {
            public boolean mVisibleOnScreen;
            public ThreadLocal<Boolean> mInvalidatedByBlurGeometryChange = new ThreadLocal<>();
            public boolean mInvalidated = false;
            public boolean mLowerContentUpdated = false;
            public long mComputedGroupId = 0;
            public boolean mUsingPreservedBackground = false;
            public boolean mStopDraw = false;

            BlurRuntimeField() {
            }

            public void reset() {
                this.mVisibleOnScreen = false;
                this.mInvalidatedByBlurGeometryChange.set(false);
                this.mInvalidated = false;
                this.mLowerContentUpdated = false;
                this.mComputedGroupId = 0L;
                this.mUsingPreservedBackground = false;
                this.mStopDraw = false;
            }
        }

        public static void color2Array(int[] colors, int color) {
            if (colors.length != 4) {
                return;
            }
            if (color != -1) {
                colors[0] = ((-16777216) & color) / 16777216;
                colors[1] = (16711680 & color) / 65536;
                colors[2] = (65280 & color) / 256;
                colors[3] = (color & 255) / 1;
                return;
            }
            colors[0] = 0;
            colors[1] = -1;
            colors[2] = -1;
            colors[3] = -1;
        }

        public String toString() {
            return "BlurGeometry{mGroupId=" + this.mGroupId + ", mForceUpdateBackground=" + this.mForceUpdateBackground + ", mNeedLayerRecorder=" + this.mNeedLayerRecorder + ", mBlurRegion=" + this.mBlurRegion + ", mCornerRadius=" + this.mCornerRadius + ", mBackgroundWindowScale=" + this.mBackgroundWindowScale + ", mOptimizedKawaseBlurEnabled=" + this.mOptimizedKawaseBlurEnabled + ", mSuppressed=" + this.mSuppressed + ", mRequestedBlurFps=" + this.mRequestedBlurFps + ", mBlendWithBackground=" + this.mBlendWithBackground + ", mNativeRuntimeShaderInstance=" + this.mNativeRuntimeShaderInstance + ", mVibrancyEffectType=" + this.mVibrancyEffectType + ", mNativeNoiseBitmapHandle=" + this.mNativeNoiseBitmapHandle + ", mBlurredBackground=" + this.mBlurredBackground + ", mNeedNoDelayBlur=" + this.mNeedNoDelayBlur + ", mClearGrayType=" + Integer.toHexString(this.mClearGrayType) + ", mDarkenPercent=" + this.mDarkenPercent + ", mStyle=" + this.mStyle + ", mScale=" + this.mScale + ", mThresholdOfGray=" + this.mThresholdOfGray + ", mThresholdOfAreaGray=" + this.mThresholdOfAreaGray + ", mThresholdOfMax=" + this.mThresholdOfMax + ", mLightMask=" + Integer.toHexString(this.mLightMask) + ", mDarkMask=" + Integer.toHexString(this.mDarkMask) + ", mGradientStartPoint=" + this.mGradientStartPoint + ", mGradientEndPoint=" + this.mGradientEndPoint + ", mGradientColor=" + Integer.toHexString(this.mGradientColor) + ", mBlurRadius=" + this.mBlurRadius + ", mSaturation=" + this.mSaturation + ", mMaskColor_1=" + Integer.toHexString(this.mMaskColor_1) + ", mMaskOpacity_1=" + this.mMaskOpacity_1 + ", mMaskFusion_1=" + this.mMaskFusion_1 + ", mMaskColor_2=" + Integer.toHexString(this.mMaskColor_2) + ", mMaskOpacity_2=" + this.mMaskOpacity_2 + ", mMaskFusion_2=" + this.mMaskFusion_2 + ", mFinalOpacity=" + this.mFinalOpacity + ", mFinalFusion=" + this.mFinalFusion + ", mFallbackMaskOpacity" + this.mFallbackMaskOpacity + ", mAlpha=" + this.mAlpha + ", mWindowBlurClipToOutline=" + this.mWindowBlurClipToOutline + ", mCornerRadiusTL=" + this.mCornerRadiusTL + ", mCornerRadiusTR=" + this.mCornerRadiusTR + ", mCornerRadiusBL=" + this.mCornerRadiusBL + ", mCornerRadiusBR=" + this.mCornerRadiusBR + ", mEnableG2Style=" + this.mEnableG2Style + ", mEnableClipWhenBlend=" + this.mEnableClipWhenBlend + '}';
        }
    }
}
