package android.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes4.dex */
public interface IVivoView {
    public static final int SYSTEM_UI_FLAG_BLACK_BACKGROUND = 32;

    public interface OnMultiSelectionTouchListener {
        boolean onMultiSelectionTouch(View view, MotionEvent motionEvent);
    }

    public interface VivoViewDelegate {
        void dispatchDraw(Canvas canvas);

        void onApplyWindowInsets(WindowInsets windowInsets);

        void onAttachedToWindow();

        void onDetachedFromWindow();
    }

    int adjustLayerType(int i, int i2);

    void clearAggregatorFrameRtUpdates();

    void clearBackdropBlurEffect();

    void clearMaterial();

    void clearVibrancyEffect();

    void clearWindowBlurEffect();

    void clearWindowBlurMarkerColor();

    void debugVivoInputEvent(String str, String str2, InputEvent inputEvent);

    boolean disableOnClickForHoverMode(View view, InputEvent inputEvent);

    WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets);

    void dispatchAttachedToWindow(View.AttachInfo attachInfo, int i);

    void dispatchDetachedFromWindow();

    void dispatchDraw(Canvas canvas);

    void dispatchSetNightMode(int i);

    void drawNoChildren(Canvas canvas, boolean z);

    void dummy();

    void enableBlurG2Style(boolean z);

    void enableForceUpdateInFirstFrame(boolean z);

    void enableMaterialClipWhenBlend(boolean z);

    void enableMaterialG2Style(boolean z);

    void enableWindowBlurDrawFallbackColor(boolean z);

    void enableWindowBlurDrawTransparent(boolean z);

    void enableWindowBlurG2Style(boolean z);

    void enableWindowBlurSkipDraw(boolean z);

    void endDrawBackground(Canvas canvas);

    void forceUpdateBackdropBlurEffectBackground(boolean z);

    boolean getBackgroundUnchanged();

    boolean getDirtyForImmersive();

    boolean getGlobalVisibleRect(Rect rect, Point point, boolean z);

    int getLayerType(Context context, int i);

    int getMaterialContentType();

    int getNightMode();

    OnMultiSelectionTouchListener getOnMultiSelectionListener();

    Integer getRecordedColor();

    boolean getResolveOutlineSuccess();

    boolean getWindowBlurAutoAlpha();

    int getWindowBlurParams(float[] fArr);

    int getWindowBlurParamsLength();

    boolean hasBackdropBlurEffect();

    boolean isSupportViewBlur();

    void maybeOptimize();

    void onAttachedToWindow(int i);

    void onDetachedFromWindow();

    void onSizeChanged(int i, int i2, int i3, int i4);

    void resolveWindowBlurOutline();

    void scrollTo(int i, int i2, int i3, int i4);

    void setBackdropBlurEffect(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    void setBackdropBlurEffect(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    void setBackgroundUnchanged(boolean z);

    void setBlurAlpha(float f);

    void setBlurBackgroundScale(float f);

    void setBlurCornerRadius(float f);

    void setBlurCustomized(float f, float f2, int i, float f3, int i2, int i3, float f4, int i4, float f5, int i5);

    void setBlurDarkenPercent(float f);

    void setBlurGradient(float f, float f2, float f3, float f4, int[] iArr);

    void setBlurGroupID(int i);

    void setBlurInvalidated();

    void setBlurMaskColor(int i, int i2, float f, int i3, int i4);

    void setBlurMaskFusion(float f, int i, float f2, int i2, int i3, float f3, int i4, float f4, int i5);

    void setBlurRadius(float f);

    void setBlurRegion(RectF rectF, float f);

    void setBlurScale(float f);

    void setBlurredBackground(boolean z);

    void setClearWindowBlurParamsWhenDetach(boolean z);

    void setDirtyForImmersive(boolean z);

    void setFallbackMaskOpacity(float f);

    void setGrayClear(int i);

    boolean setMaterial(int i, int i2);

    boolean setMaterial(Bundle bundle);

    void setMaterialAlpha(float f);

    void setMaterialBackgroundScale(float f);

    void setMaterialBlurRadius(float f);

    void setMaterialCornerRadius(float f);

    void setMaterialCornerRadius(float f, float f2, float f3, float f4);

    void setMaterialCornerRadius(Bundle bundle);

    void setMaterialCustomized(float f, float f2, int i, float f3, int i2, int i3, float f4, int i4, float f5, int i5);

    void setMaterialCustomized(Bundle bundle);

    void setMaterialDarkenPercent(float f);

    void setMaterialFPS(int i);

    void setMaterialForce(int i, int i2);

    void setMaterialForceUpdateBg(boolean z);

    void setMaterialGradient(float f, float f2, float f3, float f4, int[] iArr);

    void setMaterialGradient(Bundle bundle);

    void setMaterialGroupID(int i);

    void setMaterialMaskColor(int i, int i2, float f, int i3, int i4);

    void setMaterialMaskColor(Bundle bundle);

    void setMaterialMaskFusion(float f, int i, float f2, int i2, int i3, float f3, int i4, float f4, int i5);

    void setMaterialMaskFusion(Bundle bundle);

    void setMaterialNoise(Bitmap bitmap);

    void setMaterialRegion(RectF rectF, float f);

    void setMaterialRegion(RectF rectF, float f, float f2, float f3, float f4);

    void setMaterialRegion(RectF rectF, float f, float f2, float f3, float f4, boolean z);

    void setMaterialRegion(Bundle bundle);

    void setMaterialScale(float f);

    void setMaterialUpdateSuppressed(boolean z);

    void setMaxBlurFps(int i);

    void setNightMode(int i);

    void setOnMultiSelectionListener(OnMultiSelectionTouchListener onMultiSelectionTouchListener);

    void setPreserveVibrancyWhenDetach(boolean z);

    void setPreserveWindowBlurWhenDetach(boolean z);

    void setRecordedColor(Integer num);

    void setRecorderBlurredBackground(boolean z);

    void setTranslationX();

    void setVibrancyBackground(Bitmap bitmap);

    void setVibrancyEffect(int i, int i2);

    void setVibrancyEffect(int i, int i2, int i3);

    void setVibrancyEffect(long j);

    void setVibrancyEffect(long j, int i);

    void setVibrancyEffect(Bundle bundle);

    void setVibrancyScaleFix(float f);

    void setViewDelegate(VivoViewDelegate vivoViewDelegate);

    void setVisibility(int i);

    void setWindowBlurAlpha(float f);

    void setWindowBlurAutoAlpha(boolean z);

    void setWindowBlurAutoClipToOutline(boolean z);

    void setWindowBlurClipToOutline(boolean z);

    void setWindowBlurCornerRadius(float f, float f2, float f3, float f4);

    void setWindowBlurCustomized(float f, float f2, int i, float f3, int i2, int i3, float f4, int i4, float f5, int i5);

    void setWindowBlurDarkPercent(float f);

    void setWindowBlurEffect(int i);

    void setWindowBlurGradient(float f, float f2, float f3, float f4, int[] iArr);

    void setWindowBlurMarkerColor(int i);

    void setWindowBlurMaskColor(int i, int i2, float f, int i3, int i4);

    void setWindowBlurMaskFusion(float f, int i, float f2, int i2, int i3, float f3, int i4, float f4, int i5);

    void setWindowBlurPerfLevel(int i);

    void setWindowBlurRadius(float f);

    void setWindowBlurRegion(RectF rectF, float f, float f2, float f3, float f4);

    void setWindowBlurScale(float f);

    boolean skipDrawChild();

    void startDrawBackground(Canvas canvas);

    void suppressBlurUpdate(boolean z);

    void touchEventHandled(MotionEvent motionEvent);

    void triggerHandleDragAndDrop(View view, MotionEvent motionEvent);

    void usePreservedTexture(boolean z);
}
