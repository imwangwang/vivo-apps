package android.view;

import android.app.WindowConfiguration;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BLASTBufferQueue;
import android.graphics.FrameInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.WindowManager;
import android.view.blur.IVivoBlurRender;
import android.window.ClientWindowFrames;
import java.io.PrintWriter;

/* loaded from: classes4.dex */
public interface IVivoViewRootImpl {
    void addAttachingSurfaceView(SurfaceView surfaceView);

    boolean adjustRawEventForFreeform(Context context, View view, MotionEvent motionEvent);

    boolean adjustWhatsappRawEventForFreeform(Context context, View view, MotionEvent motionEvent);

    void beginInputEvent(InputEvent inputEvent);

    void clearBackgroundBlurParams();

    void clearBackgroundBlurParamsNoDelay();

    void computeFramesForMultiLandOrEmbedding(WindowManager.LayoutParams layoutParams, InsetsState insetsState, Rect rect, Rect rect2, int i, int i2, int i3, ClientWindowFrames clientWindowFrames, WindowLayout windowLayout, WindowConfiguration windowConfiguration);

    void detectMainWindow(View view);

    boolean disableOnClickForHoverMode(View view, InputEvent inputEvent);

    void dispatchApplyWindowInsets(WindowInsets windowInsets);

    void dispatchOnWindowRemovedFromServer();

    void dispatchTransparentWindowException(Bundle bundle);

    void doProcessInputEvents(BLASTBufferQueue bLASTBufferQueue, Surface surface);

    void dummy();

    void dump(String str, PrintWriter printWriter);

    boolean dumpViewHierarchy(String str, ParcelFileDescriptor parcelFileDescriptor);

    void enableLog(boolean z);

    void forceIgnoreWallpaperType(boolean z);

    int getAppScrollTopBackConfig(Context context, View view);

    Object getMotionTrackingManager();

    Object getNavigationBarWindow();

    int[] getSystemColorIntArray();

    IVivoBlurRender getVivoBlurRender();

    int getWindowBlurMarkerColor();

    void handleInputForFoldRatio(Configuration configuration, InputEvent inputEvent);

    boolean hasVivoWindowBlur();

    void initThreadedRenderer(String str);

    boolean isCopyBlurRegionWhenRtFrameCallback();

    boolean isScrollTopBackForSystemApp(Context context);

    boolean isWindowOpacityFullWhenTranslucent(boolean z);

    void loadInputLogStatus();

    void logDispatchFromIME(Object obj, View view);

    void logDoProcessInputEvents(InputEvent inputEvent);

    void logDropInputEvent(InputEvent inputEvent, String str);

    void logFinishInputEvent(InputEvent inputEvent, boolean z);

    void logImeInputStageOnProcess(InputEvent inputEvent);

    void logInputStateFinish(InputEvent inputEvent, int i, boolean z, String str);

    void logOnDeliverToNext(InputEvent inputEvent, String str);

    void logViewPostImeprocessKeyEvent(InputEvent inputEvent, View view, boolean z);

    void markDrawFinished();

    void markTraceBegin(String str);

    void markTraceEnd();

    boolean needTranslucentToTransparent();

    void notifyIMELayeringTargetChanged(SurfaceControl surfaceControl, boolean z);

    void notifyScreenRotationAnimState(int i);

    void notifySurfaceViewChange(boolean z);

    void onAttributesChanged();

    void onConfigurationChanged();

    void onDetachedFromWindow();

    void onDisplayStateChanged(int i);

    void onFocusChanged(boolean z);

    void onHoverModeStateChanged(String str, boolean z, boolean z2);

    void onInputEvent(InputEvent inputEvent);

    void onInputForFramePacing(InputEvent inputEvent, BLASTBufferQueue bLASTBufferQueue, int i);

    void onLayoutViewRoot(int i, int i2, int i3, int i4);

    void onPostDraw(Rect rect, boolean z);

    void onRenderDrawBegin(ViewRootImpl viewRootImpl, long j);

    void onSurfaceViewSurfaceControlChange(SurfaceView surfaceView, SurfaceControl surfaceControl);

    void onSystemUiVisibilityChanged();

    void onWindowAdded();

    void onWindowVisibilityChanged();

    void postInputEvent(InputEvent inputEvent);

    void processInputEventForMagicMiddle(Configuration configuration, InputEvent inputEvent);

    void recordInputEventForChinEffect(MotionEvent motionEvent);

    void recordKeyBackForChinEffect();

    void refreshOnChinEffectWhenFirstDraw();

    void registerChinbarListener();

    void registerVivoBlurRender();

    void removeAttachingSurfaceView(SurfaceView surfaceView);

    void reportWindowOpacityForMultilands();

    boolean requestRecordNewFrame();

    void setBackgroundBlurRadius(int i);

    void setBlurStyle(int i);

    void setBlurWindowScale(float f);

    void setHasWindowBlurViews(boolean z);

    void setMaterialForceRecording(boolean z);

    void setMaterialGlobalRecordingFrameRate(int i);

    void setMaterialPreserveTexture(boolean z);

    void setMaterialSuppressLayerRecorder(boolean z);

    void setNoDelayBlur(boolean z);

    void setTag(String str);

    void setTargetingSurfaceView(SurfaceView surfaceView);

    void setVivoScreenshotManagerToSession();

    void setWindowBlurDarkPercent(float f);

    void setWindowBlurMarkerColor(int i);

    void setWindowBlurMaskColor(int i, int i2, float f, int i3, int i4);

    void setWindowBlurMaskFusion(float f, int i, float f2, int i2, int i3, float f3, int i4, float f4, int i5);

    void setWindowBlurPerfLevel(int i);

    void setWindowRemovedListener(IVivoWindowRemovedListener iVivoWindowRemovedListener);

    boolean shouldForceLayoutForVivoFreeform(View view, Configuration configuration);

    void showSurfaceViewNavBlurBackground(SurfaceView surfaceView);

    void triggerPointerEvent(MotionEvent motionEvent);

    void unregisterChinbarListener();

    void unregisterVivoBlurRender();

    void updateBackgroundBlurParams();

    void updateBlastSurfaceIfNeeded(BLASTBufferQueue bLASTBufferQueue);

    void updateFloatWindowParamsIfNeed(boolean z, Context context, View view, WindowManager.LayoutParams layoutParams);

    void updateFrameRateLineInfo(FrameInfo frameInfo);

    boolean updateShowChinBar();
}
