package android.graphics;

import android.animation.Animator;
import android.graphics.animation.RenderNodeAnimator;
import android.view.NativeVectorDrawableAnimator;
import android.view.View;
import com.android.internal.util.ArrayUtils;
import dalvik.annotation.optimization.CriticalNative;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes.dex */
public final class RenderNode {
    public static final int USAGE_BACKGROUND = 1;
    public static final int USAGE_UNKNOWN = 0;
    private final AnimationHost mAnimationHost;
    private CompositePositionUpdateListener mCompositePositionUpdateListener;
    private RecordingCanvas mCurrentRecordingCanvas;
    public final long mNativeRenderNode;
    private View mView;

    public interface AnimationHost {
        boolean isAttached();

        void registerAnimatingRenderNode(RenderNode renderNode, Animator animator);

        void registerVectorDrawableAnimator(NativeVectorDrawableAnimator nativeVectorDrawableAnimator);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UsageHint {
    }

    private static native void nAddAnimator(long j, long j2);

    @CriticalNative
    public static native boolean nBlurDrawnWithBackgroundTexture(long j);

    private static native void nChangeTrackingState(long j, boolean z);

    @CriticalNative
    private static native boolean nCleanupAnimBoostAlphaDirty(long j);

    @CriticalNative
    private static native boolean nClearStretch(long j);

    private static native long nCreate(String str);

    @CriticalNative
    private static native boolean nDamageAnimBoostBlurProperties(long j);

    @CriticalNative
    private static native void nDiscardDisplayList(long j);

    private static native void nEndAllAnimators(long j);

    private static native void nForceEndAnimators(long j);

    private static native int nGetAllocatedSize(long j);

    @CriticalNative
    private static native boolean nGetAllowForceDark(long j);

    @CriticalNative
    private static native float nGetAlpha(long j);

    @CriticalNative
    private static native int nGetAmbientShadowColor(long j);

    @CriticalNative
    private static native boolean nGetAnimationMatrix(long j, long j2);

    @CriticalNative
    private static native int nGetBottom(long j);

    @CriticalNative
    private static native float nGetCameraDistance(long j);

    @CriticalNative
    private static native boolean nGetClipToBounds(long j);

    @CriticalNative
    private static native boolean nGetClipToOutline(long j);

    @CriticalNative
    private static native float nGetElevation(long j);

    @CriticalNative
    private static native int nGetHeight(long j);

    @CriticalNative
    private static native void nGetInverseTransformMatrix(long j, long j2);

    @CriticalNative
    private static native int nGetLayerType(long j);

    @CriticalNative
    private static native int nGetLeft(long j);

    public static native long nGetNativeFinalizer();

    @CriticalNative
    private static native float nGetPivotX(long j);

    @CriticalNative
    private static native float nGetPivotY(long j);

    @CriticalNative
    private static native int nGetRight(long j);

    @CriticalNative
    private static native float nGetRotation(long j);

    @CriticalNative
    private static native float nGetRotationX(long j);

    @CriticalNative
    private static native float nGetRotationY(long j);

    @CriticalNative
    private static native float nGetScaleX(long j);

    @CriticalNative
    private static native float nGetScaleY(long j);

    @CriticalNative
    private static native int nGetSpotShadowColor(long j);

    @CriticalNative
    private static native int nGetTop(long j);

    @CriticalNative
    private static native void nGetTransformMatrix(long j, long j2);

    private static native boolean nGetTransformationBounds(long j, float[] fArr, int i);

    @CriticalNative
    private static native float nGetTranslationX(long j);

    @CriticalNative
    private static native float nGetTranslationY(long j);

    @CriticalNative
    private static native float nGetTranslationZ(long j);

    @CriticalNative
    private static native long nGetUniqueId(long j);

    private static native int nGetUsageSize(long j);

    @CriticalNative
    private static native int nGetWidth(long j);

    @CriticalNative
    private static native boolean nHasIdentityMatrix(long j);

    @CriticalNative
    private static native boolean nHasOverlappingRendering(long j);

    @CriticalNative
    private static native boolean nHasShadow(long j);

    @CriticalNative
    private static native boolean nIsPivotExplicitlySet(long j);

    @CriticalNative
    private static native boolean nIsValid(long j);

    @CriticalNative
    private static native boolean nOffsetLeftAndRight(long j, int i);

    @CriticalNative
    private static native boolean nOffsetTopAndBottom(long j, int i);

    private static native void nOutput(long j);

    @CriticalNative
    private static native boolean nRemoveBackdropBlurEffect(long j);

    private static native void nRequestPositionUpdates(long j, WeakReference<PositionUpdateListener> weakReference);

    @CriticalNative
    private static native boolean nResetPivot(long j);

    @CriticalNative
    private static native boolean nSetAllowForceDark(long j, boolean z);

    @CriticalNative
    private static native boolean nSetAlpha(long j, float f);

    @CriticalNative
    private static native boolean nSetAmbientShadowColor(long j, int i);

    @CriticalNative
    private static native boolean nSetAnimBoostAlpha(long j, float f);

    @CriticalNative
    private static native boolean nSetAnimBoostScaleX(long j, float f);

    @CriticalNative
    private static native boolean nSetAnimBoostScaleY(long j, float f);

    @CriticalNative
    private static native boolean nSetAnimBoostTranslateX(long j, float f);

    @CriticalNative
    private static native boolean nSetAnimBoostTranslateY(long j, float f);

    @CriticalNative
    private static native boolean nSetAnimationMatrix(long j, long j2);

    @CriticalNative
    private static native boolean nSetBackdropBlurEffect(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2, long j3, int i, boolean z3, int i2, boolean z4, float f9, float f10, float f11, float f12, int i3, boolean z5, float f13, int i4, int i5, float f14, int i6, int i7, float f15, int i8, float f16, int i9, int i10, float f17, int i11, float f18, int i12, float f19, int i13, boolean z6, boolean z7, boolean z8, long j4, float f20, float f21, boolean z9, long j5, int i14, boolean z10, boolean z11);

    @CriticalNative
    private static native boolean nSetBackdropRenderEffect(long j, long j2);

    @CriticalNative
    public static native boolean nSetBlurBackgroundTexture(long j, long j2, long j3);

    @CriticalNative
    public static native boolean nSetBlurGlobalProperties(long j, int i, int i2, int i3, int i4, boolean z, boolean z2);

    @CriticalNative
    private static native boolean nSetBottom(long j, int i);

    @CriticalNative
    private static native boolean nSetCameraDistance(long j, float f);

    @CriticalNative
    private static native boolean nSetClipBounds(long j, int i, int i2, int i3, int i4);

    @CriticalNative
    private static native boolean nSetClipBoundsEmpty(long j);

    @CriticalNative
    private static native boolean nSetClipToBounds(long j, boolean z);

    @CriticalNative
    private static native boolean nSetClipToOutline(long j, boolean z);

    @CriticalNative
    private static native boolean nSetElevation(long j, float f);

    @CriticalNative
    private static native void nSetForceSyncFunctor(long j);

    @CriticalNative
    private static native boolean nSetHasOverlappingRendering(long j, boolean z);

    @CriticalNative
    private static native void nSetIsTextureView(long j);

    @CriticalNative
    private static native boolean nSetLayerPaint(long j, long j2);

    @CriticalNative
    private static native boolean nSetLayerType(long j, int i);

    @CriticalNative
    private static native boolean nSetLeft(long j, int i);

    @CriticalNative
    private static native boolean nSetLeftTopRightBottom(long j, int i, int i2, int i3, int i4);

    @CriticalNative
    private static native boolean nSetOutlineEmpty(long j);

    @CriticalNative
    private static native boolean nSetOutlineG2RoundRect(long j, int i, int i2, int i3, int i4, float f, float f2);

    @CriticalNative
    private static native boolean nSetOutlineNone(long j);

    @CriticalNative
    private static native boolean nSetOutlinePath(long j, long j2, float f);

    @CriticalNative
    private static native boolean nSetOutlineRoundRect(long j, int i, int i2, int i3, int i4, float f, float f2);

    @CriticalNative
    private static native boolean nSetPivotX(long j, float f);

    @CriticalNative
    private static native boolean nSetPivotY(long j, float f);

    @CriticalNative
    private static native boolean nSetProjectBackwards(long j, boolean z);

    @CriticalNative
    private static native boolean nSetProjectionReceiver(long j, boolean z);

    @CriticalNative
    private static native boolean nSetRenderEffect(long j, long j2);

    @CriticalNative
    private static native boolean nSetRevealClip(long j, boolean z, float f, float f2, float f3);

    @CriticalNative
    private static native boolean nSetRight(long j, int i);

    @CriticalNative
    private static native boolean nSetRotation(long j, float f);

    @CriticalNative
    private static native boolean nSetRotationX(long j, float f);

    @CriticalNative
    private static native boolean nSetRotationY(long j, float f);

    @CriticalNative
    private static native boolean nSetScaleX(long j, float f);

    @CriticalNative
    private static native boolean nSetScaleY(long j, float f);

    @CriticalNative
    private static native boolean nSetSpotShadowColor(long j, int i);

    @CriticalNative
    private static native boolean nSetStaticMatrix(long j, long j2);

    @CriticalNative
    private static native boolean nSetTop(long j, int i);

    @CriticalNative
    private static native boolean nSetTranslationX(long j, float f);

    @CriticalNative
    private static native boolean nSetTranslationY(long j, float f);

    @CriticalNative
    private static native boolean nSetTranslationZ(long j, float f);

    @CriticalNative
    private static native void nSetUsageHint(long j, int i);

    @CriticalNative
    public static native boolean nSetWindowBlurEffect(long j, boolean z);

    @CriticalNative
    private static native boolean nStretch(long j, float f, float f2, float f3, float f4);

    private static class NoImagePreloadHolder {
        public static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(RenderNode.class.getClassLoader(), RenderNode.nGetNativeFinalizer());

        private NoImagePreloadHolder() {
        }
    }

    public RenderNode(String name) {
        this(name, null);
    }

    private RenderNode(String name, AnimationHost animationHost) {
        this.mNativeRenderNode = nCreate(name);
        NoImagePreloadHolder.sRegistry.registerNativeAllocation(this, this.mNativeRenderNode);
        this.mAnimationHost = animationHost;
    }

    private RenderNode(long nativePtr) {
        this.mNativeRenderNode = nativePtr;
        NoImagePreloadHolder.sRegistry.registerNativeAllocation(this, this.mNativeRenderNode);
        this.mAnimationHost = null;
    }

    public static RenderNode create(String name, AnimationHost animationHost) {
        return new RenderNode(name, animationHost);
    }

    public static RenderNode adopt(long nativePtr) {
        return new RenderNode(nativePtr);
    }

    public void changeTrackingState(boolean state) {
        nChangeTrackingState(this.mNativeRenderNode, state);
    }

    public boolean getTransformationBounds(float[] outInfo, int length) {
        return nGetTransformationBounds(this.mNativeRenderNode, outInfo, length);
    }

    public interface PositionUpdateListener {
        void positionChanged(long j, int i, int i2, int i3, int i4);

        void positionLost(long j);

        default void positionChanged(long frameNumber, int left, int top, int right, int bottom, int clipLeft, int clipTop, int clipRight, int clipBottom) {
            positionChanged(frameNumber, left, top, right, bottom);
        }

        static boolean callPositionChanged(WeakReference<PositionUpdateListener> weakListener, long frameNumber, int left, int top, int right, int bottom) {
            PositionUpdateListener listener = weakListener.get();
            if (listener != null) {
                listener.positionChanged(frameNumber, left, top, right, bottom);
                return true;
            }
            return false;
        }

        static boolean callPositionChanged2(WeakReference<PositionUpdateListener> weakListener, long frameNumber, int left, int top, int right, int bottom, int clipLeft, int clipTop, int clipRight, int clipBottom) {
            PositionUpdateListener listener = weakListener.get();
            if (listener != null) {
                listener.positionChanged(frameNumber, left, top, right, bottom, clipLeft, clipTop, clipRight, clipBottom);
                return true;
            }
            return false;
        }

        default void applyStretch(long frameNumber, float width, float height, float vecX, float vecY, float maxStretchX, float maxStretchY, float childRelativeLeft, float childRelativeTop, float childRelativeRight, float childRelativeBottom) {
        }

        static boolean callApplyStretch(WeakReference<PositionUpdateListener> weakListener, long frameNumber, float width, float height, float vecX, float vecY, float maxStretchX, float maxStretchY, float childRelativeLeft, float childRelativeTop, float childRelativeRight, float childRelativeBottom) {
            PositionUpdateListener listener = weakListener.get();
            if (listener != null) {
                listener.applyStretch(frameNumber, width, height, vecX, vecY, maxStretchX, maxStretchY, childRelativeLeft, childRelativeTop, childRelativeRight, childRelativeBottom);
                return true;
            }
            return false;
        }

        static boolean callPositionLost(WeakReference<PositionUpdateListener> weakListener, long frameNumber) {
            PositionUpdateListener listener = weakListener.get();
            if (listener != null) {
                listener.positionLost(frameNumber);
                return true;
            }
            return false;
        }
    }

    private static final class CompositePositionUpdateListener implements PositionUpdateListener {
        private static final PositionUpdateListener[] sEmpty = new PositionUpdateListener[0];
        private final PositionUpdateListener[] mListeners;

        CompositePositionUpdateListener(PositionUpdateListener... listeners) {
            this.mListeners = listeners != null ? listeners : sEmpty;
        }

        public CompositePositionUpdateListener with(PositionUpdateListener listener) {
            return new CompositePositionUpdateListener((PositionUpdateListener[]) ArrayUtils.appendElement(PositionUpdateListener.class, this.mListeners, listener));
        }

        public CompositePositionUpdateListener without(PositionUpdateListener listener) {
            return new CompositePositionUpdateListener((PositionUpdateListener[]) ArrayUtils.removeElement(PositionUpdateListener.class, this.mListeners, listener));
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void positionChanged(long frameNumber, int left, int top, int right, int bottom) {
            for (PositionUpdateListener pul : this.mListeners) {
                pul.positionChanged(frameNumber, left, top, right, bottom);
            }
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void positionChanged(long frameNumber, int left, int top, int right, int bottom, int clipLeft, int clipTop, int clipRight, int clipBottom) {
            for (PositionUpdateListener pul : this.mListeners) {
                pul.positionChanged(frameNumber, left, top, right, bottom, clipLeft, clipTop, clipRight, clipBottom);
            }
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void positionLost(long frameNumber) {
            for (PositionUpdateListener pul : this.mListeners) {
                pul.positionLost(frameNumber);
            }
        }

        @Override // android.graphics.RenderNode.PositionUpdateListener
        public void applyStretch(long frameNumber, float width, float height, float vecX, float vecY, float maxStretchX, float maxStretchY, float childRelativeLeft, float childRelativeTop, float childRelativeRight, float childRelativeBottom) {
            for (PositionUpdateListener pul : this.mListeners) {
                pul.applyStretch(frameNumber, width, height, vecX, vecY, maxStretchX, maxStretchY, childRelativeLeft, childRelativeTop, childRelativeRight, childRelativeBottom);
            }
        }
    }

    public void addPositionUpdateListener(PositionUpdateListener listener) {
        CompositePositionUpdateListener comp;
        CompositePositionUpdateListener comp2 = this.mCompositePositionUpdateListener;
        if (comp2 == null) {
            comp = new CompositePositionUpdateListener(listener);
        } else {
            comp = comp2.with(listener);
        }
        this.mCompositePositionUpdateListener = comp;
        nRequestPositionUpdates(this.mNativeRenderNode, new WeakReference(comp));
    }

    public void removePositionUpdateListener(PositionUpdateListener listener) {
        CompositePositionUpdateListener comp = this.mCompositePositionUpdateListener;
        if (comp != null) {
            CompositePositionUpdateListener comp2 = comp.without(listener);
            this.mCompositePositionUpdateListener = comp2;
            nRequestPositionUpdates(this.mNativeRenderNode, new WeakReference(comp2));
        }
    }

    public RecordingCanvas beginRecording(int width, int height) {
        if (this.mCurrentRecordingCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - missing #endRecording() call?");
        }
        this.mCurrentRecordingCanvas = RecordingCanvas.obtain(this, width, height);
        if (this.mCurrentRecordingCanvas.getCanvasStrategy() != null) {
            this.mCurrentRecordingCanvas.getCanvasStrategy().setView(getView());
        }
        return this.mCurrentRecordingCanvas;
    }

    public RecordingCanvas beginRecording() {
        return beginRecording(nGetWidth(this.mNativeRenderNode), nGetHeight(this.mNativeRenderNode));
    }

    public void endRecording() {
        if (this.mCurrentRecordingCanvas == null) {
            throw new IllegalStateException("No recording in progress, forgot to call #beginRecording()?");
        }
        if (this.mCurrentRecordingCanvas.getCanvasStrategy() != null) {
            this.mCurrentRecordingCanvas.getCanvasStrategy().setView(null);
        }
        RecordingCanvas canvas = this.mCurrentRecordingCanvas;
        this.mCurrentRecordingCanvas = null;
        canvas.finishRecording(this);
        canvas.recycle();
    }

    @Deprecated
    public RecordingCanvas start(int width, int height) {
        return beginRecording(width, height);
    }

    @Deprecated
    public void end(RecordingCanvas canvas) {
        if (canvas != this.mCurrentRecordingCanvas) {
            throw new IllegalArgumentException("Wrong canvas");
        }
        endRecording();
    }

    public void discardDisplayList() {
        nDiscardDisplayList(this.mNativeRenderNode);
    }

    public boolean hasDisplayList() {
        return nIsValid(this.mNativeRenderNode);
    }

    public boolean hasIdentityMatrix() {
        return nHasIdentityMatrix(this.mNativeRenderNode);
    }

    public void getMatrix(Matrix outMatrix) {
        nGetTransformMatrix(this.mNativeRenderNode, outMatrix.ni());
    }

    public void getInverseMatrix(Matrix outMatrix) {
        nGetInverseTransformMatrix(this.mNativeRenderNode, outMatrix.ni());
    }

    @Deprecated
    public boolean setLayerType(int layerType) {
        return nSetLayerType(this.mNativeRenderNode, layerType);
    }

    @Deprecated
    public boolean setLayerPaint(Paint paint) {
        return nSetLayerPaint(this.mNativeRenderNode, paint != null ? paint.getNativeInstance() : 0L);
    }

    public boolean setUseCompositingLayer(boolean forceToLayer, Paint paint) {
        boolean didChange = nSetLayerType(this.mNativeRenderNode, forceToLayer ? 2 : 0);
        return didChange | nSetLayerPaint(this.mNativeRenderNode, paint != null ? paint.getNativeInstance() : 0L);
    }

    public boolean getUseCompositingLayer() {
        return nGetLayerType(this.mNativeRenderNode) != 0;
    }

    public View getView() {
        return this.mView;
    }

    public void setView(View v) {
        this.mView = v;
    }

    public boolean setClipRect(Rect rect) {
        if (rect == null) {
            return nSetClipBoundsEmpty(this.mNativeRenderNode);
        }
        return nSetClipBounds(this.mNativeRenderNode, rect.left, rect.top, rect.right, rect.bottom);
    }

    public boolean setClipToBounds(boolean clipToBounds) {
        return nSetClipToBounds(this.mNativeRenderNode, clipToBounds);
    }

    public boolean getClipToBounds() {
        return nGetClipToBounds(this.mNativeRenderNode);
    }

    public boolean setProjectBackwards(boolean shouldProject) {
        return nSetProjectBackwards(this.mNativeRenderNode, shouldProject);
    }

    public boolean setProjectionReceiver(boolean shouldReceive) {
        return nSetProjectionReceiver(this.mNativeRenderNode, shouldReceive);
    }

    public boolean setOutline(Outline outline) {
        if (outline == null) {
            return nSetOutlineNone(this.mNativeRenderNode);
        }
        switch (outline.mMode) {
            case 0:
                return nSetOutlineEmpty(this.mNativeRenderNode);
            case 1:
                if (outline.mIsG2Style) {
                    return nSetOutlineG2RoundRect(this.mNativeRenderNode, outline.mRect.left, outline.mRect.top, outline.mRect.right, outline.mRect.bottom, outline.mRadius, outline.mAlpha);
                }
                return nSetOutlineRoundRect(this.mNativeRenderNode, outline.mRect.left, outline.mRect.top, outline.mRect.right, outline.mRect.bottom, outline.mRadius, outline.mAlpha);
            case 2:
                return nSetOutlinePath(this.mNativeRenderNode, outline.mPath.mNativePath, outline.mAlpha);
            default:
                throw new IllegalArgumentException("Unrecognized outline?");
        }
    }

    public boolean clearStretch() {
        return nClearStretch(this.mNativeRenderNode);
    }

    public boolean stretch(float vecX, float vecY, float maxStretchAmountX, float maxStretchAmountY) {
        if (Float.isInfinite(vecX) || Float.isNaN(vecX)) {
            throw new IllegalArgumentException("vecX must be a finite, non-NaN value " + vecX);
        }
        if (Float.isInfinite(vecY) || Float.isNaN(vecY)) {
            throw new IllegalArgumentException("vecY must be a finite, non-NaN value " + vecY);
        }
        if (maxStretchAmountX <= 0.0f) {
            throw new IllegalArgumentException("The max horizontal stretch amount must be >0, got " + maxStretchAmountX);
        }
        if (maxStretchAmountY <= 0.0f) {
            throw new IllegalArgumentException("The max vertical stretch amount must be >0, got " + maxStretchAmountY);
        }
        return nStretch(this.mNativeRenderNode, vecX, vecY, maxStretchAmountX, maxStretchAmountY);
    }

    public boolean hasShadow() {
        return nHasShadow(this.mNativeRenderNode);
    }

    public boolean setSpotShadowColor(int color) {
        return nSetSpotShadowColor(this.mNativeRenderNode, color);
    }

    public int getSpotShadowColor() {
        return nGetSpotShadowColor(this.mNativeRenderNode);
    }

    public boolean setAmbientShadowColor(int color) {
        return nSetAmbientShadowColor(this.mNativeRenderNode, color);
    }

    public int getAmbientShadowColor() {
        return nGetAmbientShadowColor(this.mNativeRenderNode);
    }

    public boolean setClipToOutline(boolean clipToOutline) {
        return nSetClipToOutline(this.mNativeRenderNode, clipToOutline);
    }

    public boolean getClipToOutline() {
        return nGetClipToOutline(this.mNativeRenderNode);
    }

    public boolean setRevealClip(boolean shouldClip, float x, float y, float radius) {
        return nSetRevealClip(this.mNativeRenderNode, shouldClip, x, y, radius);
    }

    public boolean setStaticMatrix(Matrix matrix) {
        return nSetStaticMatrix(this.mNativeRenderNode, matrix.ni());
    }

    public boolean setAnimationMatrix(Matrix matrix) {
        return nSetAnimationMatrix(this.mNativeRenderNode, matrix != null ? matrix.ni() : 0L);
    }

    public Matrix getAnimationMatrix() {
        Matrix output = new Matrix();
        if (nGetAnimationMatrix(this.mNativeRenderNode, output.ni())) {
            return output;
        }
        return null;
    }

    public boolean setAlpha(float alpha) {
        return nSetAlpha(this.mNativeRenderNode, alpha);
    }

    public boolean setRenderEffect(RenderEffect renderEffect) {
        return nSetRenderEffect(this.mNativeRenderNode, renderEffect != null ? renderEffect.getNativeInstance() : 0L);
    }

    public boolean setBackdropRenderEffect(RenderEffect renderEffect) {
        return nSetBackdropRenderEffect(this.mNativeRenderNode, renderEffect != null ? renderEffect.getNativeInstance() : 0L);
    }

    public float getAlpha() {
        return nGetAlpha(this.mNativeRenderNode);
    }

    public boolean setHasOverlappingRendering(boolean hasOverlappingRendering) {
        return nSetHasOverlappingRendering(this.mNativeRenderNode, hasOverlappingRendering);
    }

    public void setUsageHint(int usageHint) {
        nSetUsageHint(this.mNativeRenderNode, usageHint);
    }

    public boolean hasOverlappingRendering() {
        return nHasOverlappingRendering(this.mNativeRenderNode);
    }

    public boolean setElevation(float lift) {
        return nSetElevation(this.mNativeRenderNode, lift);
    }

    public float getElevation() {
        return nGetElevation(this.mNativeRenderNode);
    }

    public boolean setTranslationX(float translationX) {
        return nSetTranslationX(this.mNativeRenderNode, translationX);
    }

    public float getTranslationX() {
        return nGetTranslationX(this.mNativeRenderNode);
    }

    public boolean setTranslationY(float translationY) {
        return nSetTranslationY(this.mNativeRenderNode, translationY);
    }

    public float getTranslationY() {
        return nGetTranslationY(this.mNativeRenderNode);
    }

    public boolean setTranslationZ(float translationZ) {
        return nSetTranslationZ(this.mNativeRenderNode, translationZ);
    }

    public float getTranslationZ() {
        return nGetTranslationZ(this.mNativeRenderNode);
    }

    public boolean setRotationZ(float rotation) {
        return nSetRotation(this.mNativeRenderNode, rotation);
    }

    public float getRotationZ() {
        return nGetRotation(this.mNativeRenderNode);
    }

    public boolean setRotationX(float rotationX) {
        return nSetRotationX(this.mNativeRenderNode, rotationX);
    }

    public float getRotationX() {
        return nGetRotationX(this.mNativeRenderNode);
    }

    public boolean setRotationY(float rotationY) {
        return nSetRotationY(this.mNativeRenderNode, rotationY);
    }

    public float getRotationY() {
        return nGetRotationY(this.mNativeRenderNode);
    }

    public boolean setScaleX(float scaleX) {
        return nSetScaleX(this.mNativeRenderNode, scaleX);
    }

    public float getScaleX() {
        return nGetScaleX(this.mNativeRenderNode);
    }

    public boolean setScaleY(float scaleY) {
        return nSetScaleY(this.mNativeRenderNode, scaleY);
    }

    public float getScaleY() {
        return nGetScaleY(this.mNativeRenderNode);
    }

    public boolean setPivotX(float pivotX) {
        return nSetPivotX(this.mNativeRenderNode, pivotX);
    }

    public float getPivotX() {
        return nGetPivotX(this.mNativeRenderNode);
    }

    public boolean setPivotY(float pivotY) {
        return nSetPivotY(this.mNativeRenderNode, pivotY);
    }

    public float getPivotY() {
        return nGetPivotY(this.mNativeRenderNode);
    }

    public boolean isPivotExplicitlySet() {
        return nIsPivotExplicitlySet(this.mNativeRenderNode);
    }

    public boolean resetPivot() {
        return nResetPivot(this.mNativeRenderNode);
    }

    public boolean setCameraDistance(float distance) {
        if (!Float.isFinite(distance) || distance < 0.0f) {
            throw new IllegalArgumentException("distance must be finite & positive, given=" + distance);
        }
        return nSetCameraDistance(this.mNativeRenderNode, -distance);
    }

    public float getCameraDistance() {
        return -nGetCameraDistance(this.mNativeRenderNode);
    }

    public boolean setLeft(int left) {
        return nSetLeft(this.mNativeRenderNode, left);
    }

    public boolean setTop(int top) {
        return nSetTop(this.mNativeRenderNode, top);
    }

    public boolean setRight(int right) {
        return nSetRight(this.mNativeRenderNode, right);
    }

    public boolean setBottom(int bottom) {
        return nSetBottom(this.mNativeRenderNode, bottom);
    }

    public int getLeft() {
        return nGetLeft(this.mNativeRenderNode);
    }

    public int getTop() {
        return nGetTop(this.mNativeRenderNode);
    }

    public int getRight() {
        return nGetRight(this.mNativeRenderNode);
    }

    public int getBottom() {
        return nGetBottom(this.mNativeRenderNode);
    }

    public int getWidth() {
        return nGetWidth(this.mNativeRenderNode);
    }

    public int getHeight() {
        return nGetHeight(this.mNativeRenderNode);
    }

    public boolean setLeftTopRightBottom(int left, int top, int right, int bottom) {
        return nSetLeftTopRightBottom(this.mNativeRenderNode, left, top, right, bottom);
    }

    public boolean setPosition(int left, int top, int right, int bottom) {
        return nSetLeftTopRightBottom(this.mNativeRenderNode, left, top, right, bottom);
    }

    public boolean setPosition(Rect position) {
        return nSetLeftTopRightBottom(this.mNativeRenderNode, position.left, position.top, position.right, position.bottom);
    }

    public boolean offsetLeftAndRight(int offset) {
        return nOffsetLeftAndRight(this.mNativeRenderNode, offset);
    }

    public boolean offsetTopAndBottom(int offset) {
        return nOffsetTopAndBottom(this.mNativeRenderNode, offset);
    }

    public void output() {
        nOutput(this.mNativeRenderNode);
    }

    public long computeApproximateMemoryUsage() {
        return nGetUsageSize(this.mNativeRenderNode);
    }

    public long computeApproximateMemoryAllocated() {
        return nGetAllocatedSize(this.mNativeRenderNode);
    }

    public boolean setForceDarkAllowed(boolean allow) {
        return nSetAllowForceDark(this.mNativeRenderNode, allow);
    }

    public boolean isForceDarkAllowed() {
        return nGetAllowForceDark(this.mNativeRenderNode);
    }

    public long getUniqueId() {
        return nGetUniqueId(this.mNativeRenderNode);
    }

    public void setIsTextureView() {
        nSetIsTextureView(this.mNativeRenderNode);
    }

    public void setForceSyncFunctor() {
        nSetForceSyncFunctor(this.mNativeRenderNode);
    }

    public void setAnimBoostScaleX(float scaleX) {
        nSetAnimBoostScaleX(this.mNativeRenderNode, scaleX);
    }

    public void setAnimBoostScaleY(float scaleY) {
        nSetAnimBoostScaleY(this.mNativeRenderNode, scaleY);
    }

    public void setAnimBoostAlpha(float alpha) {
        nSetAnimBoostAlpha(this.mNativeRenderNode, alpha);
    }

    public void setAnimBoostTranslateX(float x) {
        nSetAnimBoostTranslateX(this.mNativeRenderNode, x);
    }

    public void setAnimBoostTranslateY(float y) {
        nSetAnimBoostTranslateY(this.mNativeRenderNode, y);
    }

    public void cleanupAnimBoostAlphaDirty() {
        nCleanupAnimBoostAlphaDirty(this.mNativeRenderNode);
    }

    public boolean setBackdropBlurEffect(long groupId, float blurRadius, float darkenProgress, RectF clip, float cornerRadius, float backgroundWindowScale, boolean useKawaseBlur, boolean forceUpdateBackground, long nativeRuntimeShader, int vibrancyEffectType, boolean blurredBackground, int style, boolean blendWithBackground, PointF gradientStartPoint, PointF gradientEndPoint, int gradientColor, boolean needLayerRecorder, float scale, int thresholdOfGray, int thresholdOfAreaGray, float thresholdOfMax, int lightMask, int darkMask, float saturation, int maskColor1, float maskOpacity1, int maskFusion1, int maskColor2, float maskOpacity2, int maskFusion2, float finalOpacity, int finalFusion, float alpha, int requestedFps, boolean lowerContentUpdated, boolean invalidated, boolean visibleOnScreen, long noiseHandle, float fallbackMaskOpacity, float vibrancyScaleFix, boolean suppressed, long vbBackgroundHandle, int clearGrayType, boolean enableG2Style, boolean enableClipWhenBlend) {
        float clipLeft = 0.0f;
        float clipTop = 0.0f;
        float clipRight = 0.0f;
        float clipBottom = 0.0f;
        float gradientStartPointX = 0.0f;
        float gradientStartPointY = 0.0f;
        float gradientEndPointX = 0.0f;
        float gradientEndPointY = 0.0f;
        if (clip != null) {
            clipLeft = clip.left;
            clipRight = clip.right;
            clipTop = clip.top;
            clipBottom = clip.bottom;
        }
        if (gradientEndPoint != null) {
            gradientEndPointX = gradientEndPoint.x;
            gradientEndPointY = gradientEndPoint.y;
        }
        if (gradientStartPoint != null) {
            gradientStartPointX = gradientStartPoint.x;
            gradientStartPointY = gradientStartPoint.y;
        }
        return nSetBackdropBlurEffect(this.mNativeRenderNode, groupId, blurRadius, darkenProgress, backgroundWindowScale, clipLeft, clipTop, clipRight, clipBottom, cornerRadius, useKawaseBlur, forceUpdateBackground, nativeRuntimeShader, vibrancyEffectType, blurredBackground, style, blendWithBackground, gradientStartPointX, gradientStartPointY, gradientEndPointX, gradientEndPointY, gradientColor, needLayerRecorder, scale, thresholdOfGray, thresholdOfAreaGray, thresholdOfMax, lightMask, darkMask, saturation, maskColor1, maskOpacity1, maskFusion1, maskColor2, maskOpacity2, maskFusion2, finalOpacity, finalFusion, alpha, requestedFps, lowerContentUpdated, invalidated, visibleOnScreen, noiseHandle, fallbackMaskOpacity, vibrancyScaleFix, suppressed, vbBackgroundHandle, clearGrayType, enableG2Style, enableClipWhenBlend);
    }

    public boolean removeBackdropBlurEffect() {
        return nRemoveBackdropBlurEffect(this.mNativeRenderNode);
    }

    public boolean damageAnimBoostBlurProperties() {
        return nDamageAnimBoostBlurProperties(this.mNativeRenderNode);
    }

    public static boolean setBackgroundTexture(long nativeRenderNode, TextureLayer backgroundTexture, long textureId) {
        if (backgroundTexture != null && backgroundTexture.isValidForUser() && textureId != 0) {
            return nSetBlurBackgroundTexture(nativeRenderNode, backgroundTexture.getLayerHandle(), textureId);
        }
        return nSetBlurBackgroundTexture(nativeRenderNode, 0L, textureId);
    }

    public static boolean setBlurRootNodeProperties(long nativeRenderNode, int x, int y, int rotation, int rotationMode, boolean fullScreen, boolean isRenderRecordedLayerFinished) {
        return nSetBlurGlobalProperties(nativeRenderNode, x, y, rotation, rotationMode, fullScreen, isRenderRecordedLayerFinished);
    }

    public static boolean frameDrawnWithBackgroundTexture(long nativeRenderNode) {
        return nBlurDrawnWithBackgroundTexture(nativeRenderNode);
    }

    public boolean setWindowBlurEffect(boolean isWindowBlurEffect) {
        return nSetWindowBlurEffect(this.mNativeRenderNode, isWindowBlurEffect);
    }

    public void addAnimator(RenderNodeAnimator animator) {
        if (!isAttached()) {
            throw new IllegalStateException("Cannot start this animator on a detached view!");
        }
        nAddAnimator(this.mNativeRenderNode, animator.getNativeAnimator());
        this.mAnimationHost.registerAnimatingRenderNode(this, animator);
    }

    public boolean isAttached() {
        return this.mAnimationHost != null && this.mAnimationHost.isAttached();
    }

    public void registerVectorDrawableAnimator(NativeVectorDrawableAnimator animatorSet) {
        if (!isAttached()) {
            throw new IllegalStateException("Cannot start this animator on a detached view!");
        }
        this.mAnimationHost.registerVectorDrawableAnimator(animatorSet);
    }

    public void endAllAnimators() {
        nEndAllAnimators(this.mNativeRenderNode);
    }

    public void forceEndAnimators() {
        nForceEndAnimators(this.mNativeRenderNode);
    }
}
