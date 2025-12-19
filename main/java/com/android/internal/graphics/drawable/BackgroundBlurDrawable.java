package com.android.internal.graphics.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Trace;
import android.util.ArraySet;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import com.android.internal.R;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class BackgroundBlurDrawable extends Drawable {
    private final Aggregator mAggregator;
    private float mAlpha;
    private int mBlurRadius;
    private float mCornerRadiusBL;
    private float mCornerRadiusBR;
    private float mCornerRadiusTL;
    private float mCornerRadiusTR;
    private int mEnableBlurG2Style;
    private boolean mEnableDrawFallbackColor;
    private boolean mEnableDrawTransparent;
    private boolean mEnableSkipDraw;
    private int mFinalFusion;
    private float mFinalOpacity;
    private boolean mForceUpdateInFirstFrame;
    private int mGradientColor;
    private float mGradientEndX;
    private float mGradientEndY;
    private float mGradientStartX;
    private float mGradientStartY;
    private int mMaskColor_1;
    private int mMaskColor_2;
    private int mMaskFusion_1;
    private int mMaskFusion_2;
    private float mMaskOpacity_1;
    private float mMaskOpacity_2;
    private final Paint mPaint;
    private int mPerfLevel;
    public final RenderNode.PositionUpdateListener mPositionUpdateListener;
    private final Rect mRect;
    private final Path mRectPath;
    private final RenderNode mRenderNode;
    private float mSaturation;
    private int mStyle;
    private final float[] mTmpRadii;
    private final Rect mTransparentTmpRect;
    private boolean mVisible;
    private static final String TAG = BackgroundBlurDrawable.class.getSimpleName();
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* renamed from: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1, reason: invalid class name */
    class AnonymousClass1 implements RenderNode.PositionUpdateListener {
        AnonymousClass1() {
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void positionChanged(final long frameNumber, final int left, final int top, final int right, final int bottom) {
            BackgroundBlurDrawable.this.mAggregator.onRenderNodePositionChanged(frameNumber, new Runnable() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$positionChanged$0(frameNumber, left, top, right, bottom);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$positionChanged$0(long frameNumber, int left, int top, int right, int bottom) {
            BackgroundBlurDrawable.this.markTraceBegin("WindowBlur positionChanged, frameNumber:" + frameNumber + ", pos: (" + left + ", " + top + ", " + right + ", " + bottom + NavigationBarInflaterView.KEY_CODE_END);
            if (BackgroundBlurDrawable.DEBUG) {
                Log.d(BackgroundBlurDrawable.TAG, "positionChanged: " + frameNumber + " (" + left + "," + top + "," + right + "," + bottom + NavigationBarInflaterView.KEY_CODE_END);
            }
            BackgroundBlurDrawable.this.mRect.set(left, top, right, bottom);
            BackgroundBlurDrawable.this.markTraceEnd();
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void positionLost(final long frameNumber) {
            BackgroundBlurDrawable.this.mAggregator.onRenderNodePositionChanged(frameNumber, new Runnable() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$positionLost$1(frameNumber);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$positionLost$1(long frameNumber) {
            BackgroundBlurDrawable.this.markTraceBegin("WindowBlur positionLost, frameNumber:" + frameNumber);
            if (BackgroundBlurDrawable.DEBUG) {
                Log.d(BackgroundBlurDrawable.TAG, "positionLost: " + frameNumber);
            }
            BackgroundBlurDrawable.this.mRect.setEmpty();
            BackgroundBlurDrawable.this.markTraceEnd();
        }
    }

    private BackgroundBlurDrawable(Aggregator aggregator) {
        this.mPaint = new Paint();
        this.mRectPath = new Path();
        this.mTmpRadii = new float[8];
        this.mTransparentTmpRect = new Rect();
        this.mEnableDrawTransparent = true;
        this.mEnableDrawFallbackColor = false;
        this.mForceUpdateInFirstFrame = false;
        this.mEnableSkipDraw = false;
        this.mVisible = true;
        this.mEnableBlurG2Style = 0;
        this.mAlpha = 1.0f;
        this.mStyle = -2;
        this.mGradientStartX = 0.0f;
        this.mGradientStartY = 0.0f;
        this.mGradientEndX = 0.0f;
        this.mGradientEndY = 0.0f;
        this.mGradientColor = 0;
        this.mSaturation = 0.0f;
        this.mMaskColor_1 = 0;
        this.mMaskOpacity_1 = 0.0f;
        this.mMaskFusion_1 = 0;
        this.mMaskColor_2 = 0;
        this.mMaskOpacity_2 = 0.0f;
        this.mMaskFusion_2 = 0;
        this.mFinalOpacity = 1.0f;
        this.mFinalFusion = 0;
        this.mPerfLevel = 1;
        this.mRect = new Rect();
        this.mPositionUpdateListener = new AnonymousClass1();
        this.mAggregator = aggregator;
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.mPaint.setColor(0);
        this.mPaint.setAntiAlias(true);
        this.mRenderNode = new RenderNode("BackgroundBlurDrawable");
        this.mRenderNode.addPositionUpdateListener(this.mPositionUpdateListener);
    }

    private void drawInternal(Canvas canvas) {
        if (this.mRectPath.isEmpty() || !isVisible() || getAlpha() == 0) {
            return;
        }
        if (this.mStyle != -2 && !canvas.isHardwareAccelerated()) {
            if (DEBUG) {
                Log.d(TAG, "Software rendering blur, skipping");
                return;
            }
            return;
        }
        boolean shouldBeDrawn = this.mAlpha != 0.0f && this.mBlurRadius >= 0 && this.mVisible;
        if (this.mEnableDrawTransparent && shouldBeDrawn) {
            markTraceAndLogBegin("WindowBlur draw mRectPath (" + this.mTransparentTmpRect.left + ", " + this.mTransparentTmpRect.top + ", " + this.mTransparentTmpRect.right + ", " + this.mTransparentTmpRect.bottom + NavigationBarInflaterView.KEY_CODE_END);
            if (this.mEnableBlurG2Style != 1) {
                canvas.drawPath(this.mRectPath, this.mPaint);
            } else {
                canvas.drawG2RoundRect(new RectF(this.mTransparentTmpRect), this.mTmpRadii, this.mPaint);
            }
            markTraceEnd();
        }
        canvas.drawRenderNode(this.mRenderNode);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.mEnableSkipDraw) {
            drawInternal(canvas);
        }
    }

    public void onDraw(Canvas canvas) {
        if (this.mEnableSkipDraw) {
            drawInternal(canvas);
        }
    }

    public void setColor(int color) {
        this.mPaint.setColor(color);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean visible, boolean restart) {
        boolean changed = super.setVisible(visible, restart);
        if (changed) {
            this.mVisible = visible;
            this.mAggregator.onBlurDrawableUpdated(this);
        }
        return changed;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.mAlpha != alpha / 255.0f) {
            this.mAlpha = alpha / 255.0f;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setBlurRadius(int blurRadius) {
        if (this.mBlurRadius != blurRadius) {
            this.mBlurRadius = blurRadius;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setCornerRadius(float cornerRadius) {
        setCornerRadius(cornerRadius, cornerRadius, cornerRadius, cornerRadius);
    }

    public void enableWindowBlurG2Style(int enable) {
        if (this.mEnableBlurG2Style != enable) {
            this.mEnableBlurG2Style = enable;
            updatePath();
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setCornerRadius(float cornerRadiusTL, float cornerRadiusTR, float cornerRadiusBL, float cornerRadiusBR) {
        if (this.mCornerRadiusTL != cornerRadiusTL || this.mCornerRadiusTR != cornerRadiusTR || this.mCornerRadiusBL != cornerRadiusBL || this.mCornerRadiusBR != cornerRadiusBR) {
            this.mCornerRadiusTL = cornerRadiusTL;
            this.mCornerRadiusTR = cornerRadiusTR;
            this.mCornerRadiusBL = cornerRadiusBL;
            this.mCornerRadiusBR = cornerRadiusBR;
            updatePath();
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setStyle(int style) {
        if (this.mStyle != style) {
            this.mStyle = style;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
            if (style == 201 || style == 204) {
                this.mAggregator.mViewRoot.resolveWindowBlurMarkerColor(-1);
            } else if (style == 251 || style == 254) {
                this.mAggregator.mViewRoot.resolveWindowBlurMarkerColor(Color.parseColor("#FF222222"));
            }
            if (this.mForceUpdateInFirstFrame) {
                this.mAggregator.enableForceRegisterRtFrameCallback(true);
            }
        }
    }

    public void setGradient(float startX, float startY, float endX, float endY, int r, int g, int b) {
        int gradientColor;
        if (r == -1 && g == -1 && b == -1) {
            gradientColor = 0;
        } else {
            gradientColor = ((r & 255) << 16) | (-16777216) | ((g & 255) << 8) | (b & 255);
        }
        if (this.mGradientStartX != startX || this.mGradientStartY != startY || this.mGradientEndX != endX || this.mGradientEndY != endY || this.mGradientColor != gradientColor) {
            this.mGradientStartX = startX;
            this.mGradientStartY = startY;
            this.mGradientEndX = endX;
            this.mGradientEndY = endY;
            this.mGradientColor = gradientColor;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setCustomMaterial(float saturation, int maskColor1, float maskOpacity1, int maskFusion1, int maskColor2, float maskOpacity2, int maskFusion2, float finalOpacity, int finalFusion) {
        if (this.mSaturation != saturation || this.mMaskColor_1 != maskColor1 || this.mMaskOpacity_1 != maskOpacity1 || this.mMaskFusion_1 != maskFusion1 || this.mMaskColor_2 != maskColor2 || this.mMaskOpacity_2 != maskOpacity2 || this.mMaskFusion_2 != maskFusion2 || this.mFinalOpacity != finalOpacity || this.mFinalFusion != finalFusion) {
            this.mSaturation = saturation;
            this.mMaskColor_1 = maskColor1;
            this.mMaskOpacity_1 = maskOpacity1;
            this.mMaskFusion_1 = maskFusion1;
            this.mMaskColor_2 = maskColor2;
            this.mMaskOpacity_2 = maskOpacity2;
            this.mMaskFusion_2 = maskFusion2;
            this.mFinalOpacity = finalOpacity;
            this.mFinalFusion = finalFusion;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    private void calculateMainMaskColor(int maskColor1, float maskOpacity1, int maskColor2, float maskOpacity2) {
        if (maskOpacity1 != 0.0f && maskOpacity1 > maskOpacity2) {
            this.mAggregator.mViewRoot.resolveWindowBlurMarkerColor(maskColor1);
        } else if (maskOpacity2 != 0.0f && maskOpacity2 > maskOpacity1) {
            this.mAggregator.mViewRoot.resolveWindowBlurMarkerColor(maskColor2);
        }
    }

    public void setWindowBlurPerfLevel(int perfLevel) {
        if (perfLevel != -1 && this.mPerfLevel != perfLevel) {
            this.mPerfLevel = perfLevel;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void enableDrawTransparent(boolean enable) {
        this.mEnableDrawTransparent = enable;
    }

    public void enableDrawFallbackColor(boolean enable) {
        if (this.mEnableDrawFallbackColor != enable) {
            this.mEnableDrawFallbackColor = enable;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void enableForceUpdateInFirstFrame(boolean enable) {
        if (DEBUG) {
            Log.d(TAG, "WindowBlur enableForceUpdateInFirstFrame: " + enable);
        }
        this.mForceUpdateInFirstFrame = enable;
        if (this.mAggregator != null) {
            this.mAggregator.enableForceRegisterRtFrameCallback(this.mForceUpdateInFirstFrame);
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void enableSkipDraw(boolean enable) {
        this.mEnableSkipDraw = enable;
        if (DEBUG) {
            Log.d(TAG, "background: " + this + ", enableSkipDraw: " + enable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
        markTraceBegin("WindowBlur setBounds: (" + left + "," + top + "," + right + "," + bottom + NavigationBarInflaterView.KEY_CODE_END);
        super.setBounds(left, top, right, bottom);
        this.mRenderNode.setPosition(left, top, right, bottom);
        updatePath();
        markTraceEnd();
    }

    private void updatePath() {
        float[] fArr = this.mTmpRadii;
        float[] fArr2 = this.mTmpRadii;
        float f = this.mEnableBlurG2Style == 1 ? this.mCornerRadiusTL * 1.0f : this.mCornerRadiusTL;
        fArr2[1] = f;
        fArr[0] = f;
        float[] fArr3 = this.mTmpRadii;
        float[] fArr4 = this.mTmpRadii;
        float f2 = this.mEnableBlurG2Style == 1 ? this.mCornerRadiusTR * 1.0f : this.mCornerRadiusTR;
        fArr4[3] = f2;
        fArr3[2] = f2;
        float[] fArr5 = this.mTmpRadii;
        float[] fArr6 = this.mTmpRadii;
        float f3 = this.mEnableBlurG2Style == 1 ? this.mCornerRadiusBL * 1.0f : this.mCornerRadiusBL;
        fArr6[5] = f3;
        fArr5[4] = f3;
        float[] fArr7 = this.mTmpRadii;
        float[] fArr8 = this.mTmpRadii;
        float f4 = this.mEnableBlurG2Style == 1 ? this.mCornerRadiusBR * 1.0f : this.mCornerRadiusBR;
        fArr8[7] = f4;
        fArr7[6] = f4;
        this.mRectPath.reset();
        this.mTransparentTmpRect.setEmpty();
        if (getAlpha() == 0 || !isVisible()) {
            return;
        }
        Rect bounds = getBounds();
        this.mRectPath.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.mTmpRadii, Path.Direction.CW);
        this.mTransparentTmpRect.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new IllegalArgumentException("not implemented");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public String toString() {
        return "BackgroundBlurDrawable(" + Integer.toHexString(hashCode()) + ") {blurRadius=" + this.mBlurRadius + ", corners={" + this.mCornerRadiusTL + "," + this.mCornerRadiusTR + "," + this.mCornerRadiusBL + "," + this.mCornerRadiusBR + "}, G2Style=" + this.mEnableBlurG2Style + ", alpha=" + this.mAlpha + ", visible=" + this.mVisible + ", style=" + this.mStyle + ", rect=" + this.mRect + "}";
    }

    private void markTraceAndLogBegin(String msg) {
        if (DEBUG) {
            Log.d(TAG, msg);
            Trace.traceBegin(8L, msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markTraceBegin(String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markTraceEnd() {
        if (DEBUG) {
            Trace.traceEnd(8L);
        }
    }

    public void clearAggregatorFrameRtUpdates() {
        if (this.mAggregator != null) {
            this.mAggregator.clearFrameRtUpdates();
        }
    }

    public static final class Aggregator {
        private boolean mHasUiUpdates;
        private boolean mIsCopyBlurRegionWhenRtFrameCallback;
        private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
        private final ViewRootImpl mViewRoot;
        private final Object mRtLock = new Object();
        private final ArraySet<BackgroundBlurDrawable> mDrawables = new ArraySet<>();
        private final LongSparseArray<ArrayList<Runnable>> mFrameRtUpdates = new LongSparseArray<>();
        private long mLastFrameNumber = 0;
        private BlurRegion[] mLastFrameBlurRegions = null;
        private BlurRegion[] mTmpBlurRegionsForFrame = new BlurRegion[0];
        private int mAggregatorFallbackColor = 0;
        private boolean mForceRegisterRtFrameCallback = false;
        private boolean mIsInit = true;

        public Aggregator(ViewRootImpl viewRoot) {
            this.mViewRoot = viewRoot;
        }

        public BackgroundBlurDrawable createBackgroundBlurDrawable(Context context) {
            BackgroundBlurDrawable drawable = new BackgroundBlurDrawable(this);
            drawable.setBlurRadius(context.getResources().getDimensionPixelSize(R.dimen.default_background_blur_radius));
            return drawable;
        }

        void onBlurDrawableUpdated(BackgroundBlurDrawable drawable) {
            boolean shouldZeroRadiusBeDrawn = drawable.mStyle == -2 ? drawable.mBlurRadius > 0 : drawable.mBlurRadius >= 0;
            boolean shouldBeDrawn = drawable.mAlpha != 0.0f && shouldZeroRadiusBeDrawn && drawable.mVisible;
            boolean isDrawn = this.mDrawables.contains(drawable);
            if (shouldBeDrawn) {
                this.mHasUiUpdates = true;
                if (!isDrawn) {
                    this.mDrawables.add(drawable);
                    if (BackgroundBlurDrawable.DEBUG) {
                        Log.d(BackgroundBlurDrawable.TAG, "Add " + drawable);
                    }
                } else if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "Update " + drawable);
                }
            } else if (!shouldBeDrawn && isDrawn) {
                this.mHasUiUpdates = true;
                this.mDrawables.remove(drawable);
                if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "Remove " + drawable);
                }
            }
            if (this.mOnPreDrawListener == null && this.mViewRoot.getView() != null && hasRegions()) {
                registerPreDrawListener();
            }
            if (this.mForceRegisterRtFrameCallback) {
                final boolean hasUiUpdates = hasUpdates();
                if (hasUiUpdates || hasRegions()) {
                    this.mViewRoot.registerRtFrameCallback(new HardwareRenderer.FrameDrawingCallback() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$Aggregator$$ExternalSyntheticLambda2
                        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
                        public final void onFrameDraw(long j) {
                            this.f$0.lambda$onBlurDrawableUpdated$0(hasUiUpdates, j);
                        }
                    });
                    this.mForceRegisterRtFrameCallback = false;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBlurDrawableUpdated$0(boolean hasUiUpdates, long frame) {
            synchronized (this.mRtLock) {
                BlurRegion[] blurRegionsForNextFrame = getBlurRegionsCopyForRT();
                this.mLastFrameNumber = frame;
                this.mLastFrameBlurRegions = blurRegionsForNextFrame;
                handleDispatchBlurTransactionLocked(frame, blurRegionsForNextFrame, hasUiUpdates);
            }
        }

        public void enableForceRegisterRtFrameCallback(boolean enable) {
            this.mForceRegisterRtFrameCallback = enable;
        }

        private void registerPreDrawListener() {
            this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$Aggregator$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return this.f$0.lambda$registerPreDrawListener$2();
                }
            };
            this.mViewRoot.getView().getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$registerPreDrawListener$2() {
            final boolean hasUiUpdates = hasUpdates();
            if (BackgroundBlurDrawable.DEBUG) {
                Log.d(BackgroundBlurDrawable.TAG, "onPreDraw, hasUiUpdates: " + hasUiUpdates + ", regionSize: " + this.mDrawables.size());
            }
            if (hasUiUpdates || hasRegions()) {
                if (this.mIsInit) {
                    this.mIsCopyBlurRegionWhenRtFrameCallback = this.mViewRoot.isCopyBlurRegionWhenRtFrameCallback();
                    this.mIsInit = false;
                }
                final BlurRegion[] blurRegionsForNextFrame = this.mIsCopyBlurRegionWhenRtFrameCallback ? this.mTmpBlurRegionsForFrame : getBlurRegionsCopyForRT();
                this.mViewRoot.registerRtFrameCallback(new HardwareRenderer.FrameDrawingCallback() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$Aggregator$$ExternalSyntheticLambda1
                    @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
                    public final void onFrameDraw(long j) {
                        this.f$0.lambda$registerPreDrawListener$1(blurRegionsForNextFrame, hasUiUpdates, j);
                    }
                });
            }
            if (!hasRegions() && this.mViewRoot.getView() != null) {
                this.mViewRoot.getView().getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
                this.mOnPreDrawListener = null;
                return true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerPreDrawListener$1(BlurRegion[] blurRegionsForNextFrame, boolean hasUiUpdates, long frame) {
            synchronized (this.mRtLock) {
                this.mLastFrameNumber = frame;
                boolean z = true;
                boolean hasUiUpdatesWhenRtFrameCallback = this.mIsCopyBlurRegionWhenRtFrameCallback && hasUpdates();
                if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "onRtFrameCallback, hasUiUpdatesWhenRtFrameCallback: " + hasUiUpdatesWhenRtFrameCallback + ", regionSize: " + this.mDrawables.size());
                }
                this.mLastFrameBlurRegions = this.mIsCopyBlurRegionWhenRtFrameCallback ? getBlurRegionsCopyForRT() : blurRegionsForNextFrame;
                BlurRegion[] blurRegionArr = this.mLastFrameBlurRegions;
                if (!hasUiUpdates && !hasUiUpdatesWhenRtFrameCallback) {
                    z = false;
                }
                handleDispatchBlurTransactionLocked(frame, blurRegionArr, z);
            }
        }

        void onRenderNodePositionChanged(long frameNumber, Runnable update) {
            synchronized (this.mRtLock) {
                ArrayList<Runnable> frameRtUpdates = this.mFrameRtUpdates.get(frameNumber);
                if (frameRtUpdates == null) {
                    frameRtUpdates = new ArrayList<>();
                    this.mFrameRtUpdates.put(frameNumber, frameRtUpdates);
                }
                frameRtUpdates.add(update);
                if (this.mLastFrameNumber == frameNumber) {
                    handleDispatchBlurTransactionLocked(frameNumber, this.mLastFrameBlurRegions, true);
                }
            }
        }

        public boolean hasUpdates() {
            return this.mHasUiUpdates;
        }

        public boolean hasRegions() {
            return this.mDrawables.size() > 0;
        }

        public BlurRegion[] getBlurRegionsCopyForRT() {
            if (this.mHasUiUpdates) {
                this.mTmpBlurRegionsForFrame = new BlurRegion[this.mDrawables.size()];
                for (int i = 0; i < this.mDrawables.size(); i++) {
                    this.mTmpBlurRegionsForFrame[i] = new BlurRegion(this.mDrawables.valueAt(i));
                }
                this.mHasUiUpdates = false;
            }
            return this.mTmpBlurRegionsForFrame;
        }

        public float[][] getBlurRegionsForFrameLocked(long frameNumber, BlurRegion[] blurRegionsForFrame, boolean forceUpdate) {
            if (!forceUpdate && (this.mFrameRtUpdates.size() == 0 || this.mFrameRtUpdates.keyAt(0) > frameNumber)) {
                return null;
            }
            while (this.mFrameRtUpdates.size() != 0 && this.mFrameRtUpdates.keyAt(0) <= frameNumber) {
                ArrayList<Runnable> frameUpdates = this.mFrameRtUpdates.valueAt(0);
                this.mFrameRtUpdates.removeAt(0);
                for (int i = 0; i < frameUpdates.size(); i++) {
                    frameUpdates.get(i).run();
                }
            }
            if (BackgroundBlurDrawable.DEBUG) {
                Log.d(BackgroundBlurDrawable.TAG, "Dispatching " + blurRegionsForFrame.length + " blur regions:");
            }
            float[][] blurRegionsArray = new float[blurRegionsForFrame.length][];
            for (int i2 = 0; i2 < blurRegionsArray.length; i2++) {
                if (!blurRegionsForFrame[i2].enableFallbackColor) {
                    blurRegionsForFrame[i2].fallbackColor = 0;
                } else {
                    blurRegionsForFrame[i2].fallbackColor = this.mAggregatorFallbackColor;
                }
                if (BackgroundBlurDrawable.DEBUG) {
                    Trace.beginSection("WindowBlur update fallbackColor: " + blurRegionsForFrame[i2].fallbackColor);
                    Trace.endSection();
                }
                blurRegionsArray[i2] = blurRegionsForFrame[i2].toFloatArray();
                if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, blurRegionsForFrame[i2].toString());
                }
            }
            return blurRegionsArray;
        }

        private void handleDispatchBlurTransactionLocked(long frameNumber, BlurRegion[] blurRegions, boolean forceUpdate) {
            float[][] blurRegionsArray = getBlurRegionsForFrameLocked(frameNumber, blurRegions, forceUpdate);
            if (blurRegionsArray != null) {
                this.mViewRoot.dispatchBlurRegions(blurRegionsArray, frameNumber);
            }
        }

        public void clearFrameRtUpdates() {
            if (this.mFrameRtUpdates != null && this.mFrameRtUpdates.size() > 0) {
                this.mFrameRtUpdates.clear();
                if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "clear mFrameRtUpdates!");
                }
            }
        }

        public void setAggregatorFallbackColor(int color) {
            if (this.mAggregatorFallbackColor != color) {
                this.mAggregatorFallbackColor = color;
                if (!hasUpdates() && hasRegions()) {
                    this.mHasUiUpdates = true;
                }
            }
        }
    }

    public static final class BlurRegion {
        public final float alpha;
        public final int blurRadius;
        public final float cornerRadiusBL;
        public final float cornerRadiusBR;
        public final float cornerRadiusTL;
        public final float cornerRadiusTR;
        public final int enableBlurG2Style;
        public final boolean enableFallbackColor;
        public int fallbackColor = 0;
        public final int finalFusion;
        public final float finalOpacity;
        public final int gradientColor;
        public final float gradientEndX;
        public final float gradientEndY;
        public final float gradientStartX;
        public final float gradientStartY;
        public final int maskColor1;
        public final int maskColor2;
        public final int maskFusion1;
        public final int maskFusion2;
        public final float maskOpacity1;
        public final float maskOpacity2;
        public final Rect originalRect;
        public final int perfLevel;
        private float realCornerRadiusBL;
        private float realCornerRadiusBR;
        private float realCornerRadiusTL;
        private float realCornerRadiusTR;
        public final Rect rect;
        public final float saturation;
        public final int style;

        BlurRegion(BackgroundBlurDrawable drawable) {
            this.alpha = drawable.mAlpha;
            this.blurRadius = drawable.mBlurRadius;
            this.cornerRadiusTL = drawable.mCornerRadiusTL;
            this.cornerRadiusTR = drawable.mCornerRadiusTR;
            this.cornerRadiusBL = drawable.mCornerRadiusBL;
            this.cornerRadiusBR = drawable.mCornerRadiusBR;
            this.rect = drawable.mRect;
            this.style = drawable.mStyle;
            this.gradientStartX = drawable.mGradientStartX;
            this.gradientStartY = drawable.mGradientStartY;
            this.gradientEndX = drawable.mGradientEndX;
            this.gradientEndY = drawable.mGradientEndY;
            this.gradientColor = drawable.mGradientColor;
            this.saturation = drawable.mSaturation;
            this.maskColor1 = drawable.mMaskColor_1;
            this.maskOpacity1 = drawable.mMaskOpacity_1;
            this.maskFusion1 = drawable.mMaskFusion_1;
            this.maskColor2 = drawable.mMaskColor_2;
            this.maskOpacity2 = drawable.mMaskOpacity_2;
            this.maskFusion2 = drawable.mMaskFusion_2;
            this.finalOpacity = drawable.mFinalOpacity;
            this.finalFusion = drawable.mFinalFusion;
            this.enableBlurG2Style = drawable.mEnableBlurG2Style;
            this.perfLevel = drawable.mPerfLevel;
            this.enableFallbackColor = drawable.mEnableDrawFallbackColor;
            this.originalRect = drawable.mTransparentTmpRect;
        }

        float[] toFloatArray() {
            calculateRectScale();
            float[] floatArray = {this.blurRadius, this.alpha, this.rect.left, this.rect.top, this.rect.right, this.rect.bottom, this.realCornerRadiusTL, this.realCornerRadiusTR, this.realCornerRadiusBL, this.realCornerRadiusBR, this.style, this.gradientStartX, this.gradientStartY, this.gradientEndX, this.gradientEndY, this.gradientColor, this.saturation, this.maskColor1, this.maskOpacity1, this.maskFusion1, this.maskColor2, this.maskOpacity2, this.maskFusion2, this.finalOpacity, this.finalFusion, this.enableBlurG2Style, this.perfLevel, this.fallbackColor};
            return floatArray;
        }

        private void calculateRectScale() {
            float rectScaleX;
            if (this.originalRect.width() == 0 || this.rect.width() == 0) {
                rectScaleX = 1.0f;
            } else {
                rectScaleX = Math.max(0.0f, this.rect.width() / this.originalRect.width());
            }
            this.realCornerRadiusTL = (this.enableBlurG2Style == 1 ? this.cornerRadiusTL * 1.0f : this.cornerRadiusTL) * rectScaleX;
            this.realCornerRadiusTR = (this.enableBlurG2Style == 1 ? this.cornerRadiusTR * 1.0f : this.cornerRadiusTR) * rectScaleX;
            this.realCornerRadiusBL = (this.enableBlurG2Style == 1 ? this.cornerRadiusBL * 1.0f : this.cornerRadiusBL) * rectScaleX;
            this.realCornerRadiusBR = (this.enableBlurG2Style == 1 ? this.cornerRadiusBR * 1.0f : this.cornerRadiusBR) * rectScaleX;
        }

        public String toString() {
            return "BlurRegion{blurRadius=" + this.blurRadius + ", corners={" + this.cornerRadiusTL + "," + this.cornerRadiusTR + "," + this.cornerRadiusBL + "," + this.cornerRadiusBR + "}, realCorners={" + this.realCornerRadiusTL + "," + this.realCornerRadiusTR + "," + this.realCornerRadiusBL + "," + this.realCornerRadiusBR + "}, alpha=" + this.alpha + ", enableBlurG2Style=" + this.enableBlurG2Style + ", rect=" + this.rect + ", style=" + this.style + ", gradientStartX=" + this.gradientStartX + ", gradientStartY=" + this.gradientStartY + ", gradientEndX=" + this.gradientEndX + ", gradientEndY=" + this.gradientEndY + ", gradientColor=" + this.gradientColor + ", saturation=" + this.saturation + ", maskColor1=" + this.maskColor1 + ", maskOpacity1=" + this.maskOpacity1 + ", maskFusion1=" + this.maskFusion1 + ", maskColor2=" + this.maskColor2 + ", maskOpacity2=" + this.maskOpacity2 + ", maskFusion2=" + this.maskFusion2 + ", finalOpacity=" + this.finalOpacity + ", finalFusion=" + this.finalFusion + ", perfLevel=" + this.perfLevel + ", fallbackColor=" + this.fallbackColor + "}";
        }
    }
}
