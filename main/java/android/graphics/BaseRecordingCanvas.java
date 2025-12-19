package android.graphics;

import android.app.IVivoBaseRecordingCanvas;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.text.GraphicsOperations;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import com.android.internal.util.Preconditions;
import com.vivo.VivoSystemFrameworkFactory;
import dalvik.annotation.optimization.FastNative;
import java.util.Objects;
import java.util.function.Consumer;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.nightmode.NightModeController;
import vivo.app.nightmode.NightModeUtils;

/* loaded from: classes.dex */
public class BaseRecordingCanvas extends Canvas {
    private boolean isSupportVivoNightMode;
    private IVivoBaseRecordingCanvas mVivoBaseRecordingCanvas;

    @FastNative
    private static native void nDrawArc(long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z, long j2);

    @FastNative
    private static native void nDrawBitmap(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, long j3, int i, int i2);

    @FastNative
    private static native void nDrawBitmap(long j, long j2, float f, float f2, long j3, int i, int i2, int i3);

    @FastNative
    private static native void nDrawBitmap(long j, int[] iArr, int i, int i2, float f, float f2, int i3, int i4, boolean z, long j2);

    @FastNative
    private static native void nDrawBitmapMatrix(long j, long j2, long j3, long j4);

    @FastNative
    private static native void nDrawBitmapMesh(long j, long j2, int i, int i2, float[] fArr, int i3, int[] iArr, int i4, long j3);

    @FastNative
    private static native void nDrawCircle(long j, float f, float f2, float f3, long j2);

    @FastNative
    private static native void nDrawColor(long j, int i, int i2);

    @FastNative
    private static native void nDrawColor(long j, long j2, long j3, int i);

    @FastNative
    private static native void nDrawDoubleRoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, long j2);

    @FastNative
    private static native void nDrawDoubleRoundRect(long j, float f, float f2, float f3, float f4, float[] fArr, float f5, float f6, float f7, float f8, float[] fArr2, long j2);

    @FastNative
    private static native void nDrawGlyphs(long j, int[] iArr, float[] fArr, int i, int i2, int i3, long j2, long j3);

    @FastNative
    private static native void nDrawLine(long j, float f, float f2, float f3, float f4, long j2);

    @FastNative
    private static native void nDrawLines(long j, float[] fArr, int i, int i2, long j2);

    @FastNative
    private static native void nDrawMesh(long j, long j2, int i, long j3);

    @FastNative
    private static native void nDrawNinePatch(long j, long j2, long j3, float f, float f2, float f3, float f4, long j4, int i, int i2);

    @FastNative
    private static native void nDrawOval(long j, float f, float f2, float f3, float f4, long j2);

    @FastNative
    private static native void nDrawPaint(long j, long j2);

    @FastNative
    private static native void nDrawPath(long j, long j2, long j3);

    @FastNative
    private static native void nDrawPoint(long j, float f, float f2, long j2);

    @FastNative
    private static native void nDrawPoints(long j, float[] fArr, int i, int i2, long j2);

    @FastNative
    private static native void nDrawRect(long j, float f, float f2, float f3, float f4, long j2);

    @FastNative
    private static native void nDrawRegion(long j, long j2, long j3);

    @FastNative
    private static native void nDrawRoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    @FastNative
    private static native void nDrawText(long j, String str, int i, int i2, float f, float f2, int i3, long j2);

    @FastNative
    private static native void nDrawText(long j, char[] cArr, int i, int i2, float f, float f2, int i3, long j2);

    @FastNative
    private static native void nDrawTextOnPath(long j, String str, long j2, float f, float f2, int i, long j3);

    @FastNative
    private static native void nDrawTextOnPath(long j, char[] cArr, int i, int i2, long j2, float f, float f2, int i3, long j3);

    @FastNative
    private static native void nDrawTextRun(long j, String str, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2);

    @FastNative
    private static native void nDrawTextRun(long j, char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2, long j3);

    @FastNative
    private static native void nDrawVertices(long j, int i, int i2, float[] fArr, int i3, float[] fArr2, int i4, int[] iArr, int i5, short[] sArr, int i6, int i7, long j2);

    @FastNative
    private static native void nPunchHole(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7);

    public BaseRecordingCanvas(long nativeCanvas) {
        super(nativeCanvas);
        this.isSupportVivoNightMode = NightModeController.getInstance().isSupportVivoNightMode();
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoBaseRecordingCanvas = vivoSystemFrameworkFactory.createVivoBaseRecordingCanvas();
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawArc(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawArc(this.mNightMode, this.mDrawingTextViewBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawArc(this.mNativeCanvasWrapper, left, top, right, bottom, startAngle, sweepAngle, useCenter, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawArc(RectF oval, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        drawArc(oval.left, oval.top, oval.right, oval.bottom, startAngle, sweepAngle, useCenter, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawARGB(int a, int r, int g, int b) {
        drawColor(Color.argb(a, r, g, b));
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawBitmap(Bitmap bitmap, float left, float top, Paint paint) {
        Paint paint2;
        throwIfCannotDraw(bitmap);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
            paint2 = container.exPaint;
        } else {
            paint2 = paint;
        }
        if (getCanvasStrategy() != null) {
            getCanvasStrategy().drawBitmap(bitmap, left, top, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawBitmap$0((CanvasDrawParams) obj);
                }
            });
        } else {
            nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, paint2 != null ? paint2.getNativeInstance() : 0L, this.mDensity, this.mScreenDensity, bitmap.mDensity);
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawBitmap$0(CanvasDrawParams p) {
        nDrawBitmap(this.mNativeCanvasWrapper, p.bitmap.getNativeInstance(), p.left, p.top, p.paint != null ? p.paint.getNativeInstance() : 0L, this.mDensity, this.mScreenDensity, p.bitmap.mDensity);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
            paint = container.exPaint;
        }
        if (getCanvasStrategy() == null) {
            nDrawBitmapMatrix(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), matrix.ni(), paint != null ? paint.getNativeInstance() : 0L);
        } else {
            getCanvasStrategy().drawBitmap(bitmap, matrix, paint, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawBitmap$1((CanvasDrawParams) obj);
                }
            });
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawBitmap$1(CanvasDrawParams p) {
        nDrawBitmapMatrix(this.mNativeCanvasWrapper, p.bitmap.getNativeInstance(), p.matrix.ni(), p.paint != null ? p.paint.getNativeInstance() : 0L);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawBitmap(Bitmap bitmap, Rect src, Rect dst, Paint paint) {
        Paint paint2;
        int left;
        int right;
        int top;
        int bottom;
        NightModeController.PaintContainer container;
        final BaseRecordingCanvas baseRecordingCanvas;
        if (dst == null) {
            throw new NullPointerException();
        }
        throwIfCannotDraw(bitmap);
        NightModeController.PaintContainer container2 = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, NightModeUtils.getRect(dst), this.mDrawBackground, this.isClickable);
            paint2 = container2.exPaint;
        }
        final long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        if (src == null) {
            left = 0;
            top = 0;
            right = bitmap.getWidth();
            bottom = bitmap.getHeight();
        } else {
            left = src.left;
            right = src.right;
            top = src.top;
            bottom = src.bottom;
        }
        if (getCanvasStrategy() == null) {
            float f = bottom;
            container = container2;
            float f2 = dst.left;
            float f3 = dst.top;
            int bottom2 = dst.right;
            int right2 = dst.bottom;
            int i = this.mScreenDensity;
            int top2 = bitmap.mDensity;
            nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, right, f, f2, f3, bottom2, right2, nativePaint, i, top2);
            baseRecordingCanvas = this;
        } else {
            container = container2;
            float f4 = dst.left;
            float f5 = dst.top;
            float f6 = dst.right;
            int left2 = dst.bottom;
            baseRecordingCanvas = this;
            getCanvasStrategy().drawBitmap(bitmap, left, top, right, bottom, f4, f5, f6, left2, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda7
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawBitmap$2(nativePaint, (CanvasDrawParams) obj);
                }
            });
        }
        if (doNightModePreProcess()) {
            baseRecordingCanvas.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawBitmap$2(long nativePaint, CanvasDrawParams p) {
        nDrawBitmap(this.mNativeCanvasWrapper, p.bitmap.getNativeInstance(), p.left, p.top, p.right, p.bottom, (long) p.rectF.left, (long) p.rectF.top, (long) p.rectF.right, (long) p.rectF.bottom, nativePaint, this.mScreenDensity, p.bitmap.mDensity);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawBitmap(Bitmap bitmap, Rect src, RectF dst, Paint paint) {
        Paint paint2;
        float left;
        float right;
        float top;
        float bottom;
        NightModeController.PaintContainer container;
        final BaseRecordingCanvas baseRecordingCanvas;
        if (dst == null) {
            throw new NullPointerException();
        }
        throwIfCannotDraw(bitmap);
        NightModeController.PaintContainer container2 = null;
        if (doNightModePreProcess()) {
            container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, dst, this.mDrawBackground, this.isClickable);
            paint2 = container2.exPaint;
        } else {
            paint2 = paint;
        }
        final long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        if (src == null) {
            left = 0.0f;
            top = 0.0f;
            right = bitmap.getWidth();
            bottom = bitmap.getHeight();
        } else {
            left = src.left;
            right = src.right;
            top = src.top;
            bottom = src.bottom;
        }
        if (getCanvasStrategy() == null) {
            container = container2;
            nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, right, bottom, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mScreenDensity, bitmap.mDensity);
            baseRecordingCanvas = this;
        } else {
            container = container2;
            baseRecordingCanvas = this;
            getCanvasStrategy().drawBitmap(bitmap, left, top, right, bottom, dst.left, dst.top, dst.right, dst.bottom, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawBitmap$3(nativePaint, (CanvasDrawParams) obj);
                }
            });
        }
        if (doNightModePreProcess()) {
            baseRecordingCanvas.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawBitmap$3(long nativePaint, CanvasDrawParams p) {
        nDrawBitmap(this.mNativeCanvasWrapper, p.bitmap.getNativeInstance(), p.left, p.top, p.right, p.bottom, p.rectF.left, p.rectF.top, p.rectF.right, p.rectF.bottom, nativePaint, this.mScreenDensity, p.bitmap.mDensity);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    @Deprecated
    public final void drawBitmap(int[] colors, int offset, int stride, float x, float y, int width, int height, boolean hasAlpha, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        NightModeController.PaintContainer container2;
        if (width < 0) {
            throw new IllegalArgumentException("width must be >= 0");
        }
        if (height < 0) {
            throw new IllegalArgumentException("height must be >= 0");
        }
        if (Math.abs(stride) < width) {
            throw new IllegalArgumentException("abs(stride) must be >= width");
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container3 = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, paint, colors);
            container = container3;
            paint2 = container3.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        int lastScanline = offset + ((height - 1) * stride);
        int length = colors.length;
        if (offset < 0 || offset + width > length || lastScanline < 0 || lastScanline + width > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (width != 0 && height != 0) {
            if (getCanvasStrategy() == null) {
                container2 = container;
                nDrawBitmap(this.mNativeCanvasWrapper, colors, offset, stride, x, y, width, height, hasAlpha, paint2 != null ? paint2.getNativeInstance() : 0L);
            } else {
                container2 = container;
                getCanvasStrategy().drawBitmap(colors, offset, stride, x, y, width, height, hasAlpha, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$drawBitmap$4((CanvasDrawParams) obj);
                    }
                });
            }
            if (doNightModePreProcess()) {
                this.mVivoBaseRecordingCanvas.finishDraw(container2);
            }
        }
    }

    public /* synthetic */ void lambda$drawBitmap$4(CanvasDrawParams p) {
        nDrawBitmap(this.mNativeCanvasWrapper, p.colors, p.offset, p.stride, p.x, p.y, p.width, p.height, p.hasAlpha, p.paint != null ? p.paint.getNativeInstance() : 0L);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    @Deprecated
    public final void drawBitmap(int[] colors, int offset, int stride, int x, int y, int width, int height, boolean hasAlpha, Paint paint) {
        drawBitmap(colors, offset, stride, x, y, width, height, hasAlpha, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawBitmapMesh(Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertOffset, int[] colors, int colorOffset, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if ((meshWidth | meshHeight | vertOffset | colorOffset) < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (meshWidth != 0 && meshHeight != 0) {
            if (doNightModePreProcess()) {
                NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
                paint2 = container2.exPaint;
                container = container2;
            } else {
                paint2 = paint;
                container = null;
            }
            int count = (meshWidth + 1) * (meshHeight + 1);
            checkRange(verts.length, vertOffset, count * 2);
            if (colors != null) {
                checkRange(colors.length, colorOffset, count);
            }
            if (getCanvasStrategy() != null) {
                getCanvasStrategy().drawBitmapMesh(bitmap, meshWidth, meshHeight, verts, vertOffset, colors, colorOffset, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda6
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$drawBitmapMesh$5((CanvasDrawParams) obj);
                    }
                });
            } else {
                nDrawBitmapMesh(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), meshWidth, meshHeight, verts, vertOffset, colors, colorOffset, paint2 != null ? paint2.getNativeInstance() : 0L);
            }
            if (doNightModePreProcess()) {
                this.mVivoBaseRecordingCanvas.finishDraw(container);
            }
        }
    }

    public /* synthetic */ void lambda$drawBitmapMesh$5(CanvasDrawParams p) {
        nDrawBitmapMesh(this.mNativeCanvasWrapper, p.bitmap.getNativeInstance(), p.meshWidth, p.meshHeight, p.verts, p.vertOffset, p.vertsColors, p.colorOffset, p.paint != null ? p.paint.getNativeInstance() : 0L);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawCircle(float cx, float cy, float radius, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(0.0f, 0.0f, radius * 2.0f, 2.0f * radius), true, this.isClickable);
            paint = container.exPaint;
        }
        nDrawCircle(this.mNativeCanvasWrapper, cx, cy, radius, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawColor(int color) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseRecordingCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, BlendMode.SRC_OVER.getXfermode().porterDuffMode);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawColor(int color, PorterDuff.Mode mode) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseRecordingCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, mode.nativeInt);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawColor(int color, BlendMode mode) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseRecordingCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, mode.getXfermode().porterDuffMode);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawColor(long color, BlendMode mode) {
        ColorSpace cs = Color.colorSpace(color);
        nDrawColor(this.mNativeCanvasWrapper, cs.getNativeInstance(), color, mode.getXfermode().porterDuffMode);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawLine(float startX, float startY, float stopX, float stopY, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(startX, startY, stopX, stopY), this.isClickable);
            paint = container.exPaint;
        }
        nDrawLine(this.mNativeCanvasWrapper, startX, startY, stopX, stopY, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawLines(float[] pts, int offset, int count, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawLines(this.mNativeCanvasWrapper, pts, offset, count, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawLines(float[] pts, Paint paint) {
        drawLines(pts, 0, pts.length, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawOval(float left, float top, float right, float bottom, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawOval(this.mNativeCanvasWrapper, left, top, right, bottom, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawOval(RectF oval, Paint paint) {
        if (oval == null) {
            throw new NullPointerException();
        }
        drawOval(oval.left, oval.top, oval.right, oval.bottom, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPaint(Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawPaint(this.mNativeCanvasWrapper, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPatch(NinePatch patch, Rect dst, Paint paint) {
        Paint paint2;
        Bitmap bitmap = patch.getBitmap();
        throwIfCannotDraw(bitmap);
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawPatch(this, this.mDrawTextCallback, bitmap, this.mDrawingTextViewBackground, this.mNightMode, paint, patch, NightModeUtils.getRect(dst), this.mDrawBackground);
            paint2 = container.exPaint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        nDrawNinePatch(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), patch.mNativeChunk, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mDensity, patch.getDensity());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPatch(NinePatch patch, RectF dst, Paint paint) {
        Paint paint2;
        Bitmap bitmap = patch.getBitmap();
        throwIfCannotDraw(bitmap);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawPatch(this, this.mDrawTextCallback, bitmap, this.mDrawingTextViewBackground, this.mNightMode, paint, patch, dst, this.mDrawBackground);
            paint2 = container.exPaint;
        } else {
            paint2 = paint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        nDrawNinePatch(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), patch.mNativeChunk, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mDensity, patch.getDensity());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPath(Path path, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawPath(this.mNightMode, paint, path, NightModeUtils.getRect(0.0f, 0.0f, getWidth(), getHeight()), this.isClickable);
            paint = container.exPaint;
        }
        if (getCanvasStrategy() == null) {
            nDrawPath(this.mNativeCanvasWrapper, path.readOnlyNI(), paint.getNativeInstance());
        } else {
            getCanvasStrategy().drawPath(path, paint, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawPath$6((CanvasDrawParams) obj);
                }
            });
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawPath$6(CanvasDrawParams p) {
        nDrawPath(this.mNativeCanvasWrapper, p.path.readOnlyNI(), p.paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public void drawRegion(Region region, Paint paint) {
        nDrawRegion(this.mNativeCanvasWrapper, region.mNativeRegion, paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        picture.endRecording();
        int restoreCount = save();
        picture.draw(this);
        restoreToCount(restoreCount);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect dst) {
        save();
        translate(dst.left, dst.top);
        if (picture.getWidth() > 0 && picture.getHeight() > 0) {
            scale(dst.width() / picture.getWidth(), dst.height() / picture.getHeight());
        }
        drawPicture(picture);
        restore();
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF dst) {
        save();
        translate(dst.left, dst.top);
        if (picture.getWidth() > 0 && picture.getHeight() > 0) {
            scale(dst.width() / picture.getWidth(), dst.height() / picture.getHeight());
        }
        drawPicture(picture);
        restore();
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPoint(float x, float y, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawPoint(this.mNativeCanvasWrapper, x, y, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPoints(float[] pts, int offset, int count, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawPoints(this.mNativeCanvasWrapper, pts, offset, count, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawPoints(float[] pts, Paint paint) {
        drawPoints(pts, 0, pts.length, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    @Deprecated
    public final void drawPosText(char[] text, int index, int count, float[] pos, Paint paint) {
        if (index < 0 || index + count > text.length || count * 2 > pos.length) {
            throw new IndexOutOfBoundsException();
        }
        for (int i = 0; i < count; i++) {
            drawText(text, index + i, 1, pos[i * 2], pos[(i * 2) + 1], paint);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    @Deprecated
    public final void drawPosText(String text, float[] pos, Paint paint) {
        drawPosText(text.toCharArray(), 0, text.length(), pos, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRect(float left, float top, float right, float bottom, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawingTextViewBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawRect(this.mNativeCanvasWrapper, left, top, right, bottom, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRect(Rect r, Paint paint) {
        drawRect(r.left, r.top, r.right, r.bottom, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRect(RectF rect, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, rect, true, this.isClickable);
            paint = container.exPaint;
        }
        nDrawRect(this.mNativeCanvasWrapper, rect.left, rect.top, rect.right, rect.bottom, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRGB(int r, int g, int b) {
        drawColor(Color.rgb(r, g, b));
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        if (getCanvasStrategy() != null) {
            getCanvasStrategy().drawRoundRect(left, top, right, bottom, rx, ry, paint2, new Consumer() { // from class: android.graphics.BaseRecordingCanvas$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$drawRoundRect$7((CanvasDrawParams) obj);
                }
            });
        } else {
            nDrawRoundRect(this.mNativeCanvasWrapper, left, top, right, bottom, rx, ry, paint2.getNativeInstance());
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    public /* synthetic */ void lambda$drawRoundRect$7(CanvasDrawParams p) {
        nDrawRoundRect(this.mNativeCanvasWrapper, p.left, p.top, p.right, p.bottom, p.rx, p.ry, p.paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawRoundRect(RectF rect, float rx, float ry, Paint paint) {
        drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, paint);
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawDoubleRoundRect(RectF outer, float outerRx, float outerRy, RectF inner, float innerRx, float innerRy, Paint paint) {
        nDrawDoubleRoundRect(this.mNativeCanvasWrapper, outer.left, outer.top, outer.right, outer.bottom, outerRx, outerRy, inner.left, inner.top, inner.right, inner.bottom, innerRx, innerRy, paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawDoubleRoundRect(RectF outer, float[] outerRadii, RectF inner, float[] innerRadii, Paint paint) {
        nDrawDoubleRoundRect(this.mNativeCanvasWrapper, outer.left, outer.top, outer.right, outer.bottom, outerRadii, inner.left, inner.top, inner.right, inner.bottom, innerRadii, paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public void drawGlyphs(int[] glyphIds, int glyphIdOffset, float[] positions, int positionOffset, int glyphCount, Font font, Paint paint) {
        Objects.requireNonNull(glyphIds, "glyphIds must not be null.");
        Objects.requireNonNull(positions, "positions must not be null.");
        Objects.requireNonNull(font, "font must not be null.");
        Objects.requireNonNull(paint, "paint must not be null.");
        Preconditions.checkArgumentNonnegative(glyphCount);
        if (glyphIdOffset < 0 || glyphIdOffset + glyphCount > glyphIds.length) {
            throw new IndexOutOfBoundsException("glyphIds must have at least " + (glyphIdOffset + glyphCount) + " of elements");
        }
        if (positionOffset < 0 || positionOffset + (glyphCount * 2) > positions.length) {
            throw new IndexOutOfBoundsException("positions must have at least " + (positionOffset + (glyphCount * 2)) + " of elements");
        }
        nDrawGlyphs(this.mNativeCanvasWrapper, glyphIds, positions, glyphIdOffset, positionOffset, glyphCount, font.getNativePtr(), paint.getNativeInstance());
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawText(char[] text, int index, int count, float x, float y, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        if ((index | count | (index + count) | ((text.length - index) - count)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            container = container2;
            paint2 = container2.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        nDrawText(this.mNativeCanvasWrapper, text, index, count, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawText(CharSequence text, int start, int end, float x, float y, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        NightModeController.PaintContainer container2;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container3 = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            container = container3;
            paint2 = container3.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        if ((text instanceof String) || (text instanceof SpannedString) || (text instanceof SpannableString)) {
            container2 = container;
            nDrawText(this.mNativeCanvasWrapper, text.toString(), start, end, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
        } else if (text instanceof GraphicsOperations) {
            ((GraphicsOperations) text).drawText(this, start, end, x, y, paint2);
            container2 = container;
        } else {
            char[] buf = TemporaryBuffer.obtain(end - start);
            TextUtils.getChars(text, start, end, buf, 0);
            nDrawText(this.mNativeCanvasWrapper, buf, 0, end - start, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
            TemporaryBuffer.recycle(buf);
            container2 = container;
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container2);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawText(String text, float x, float y, Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint = container.exPaint;
        }
        nDrawText(this.mNativeCanvasWrapper, text, 0, text.length(), x, y, paint.mBidiFlags, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawText(String text, int start, int end, float x, float y, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            container = container2;
            paint2 = container2.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        nDrawText(this.mNativeCanvasWrapper, text, start, end, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawTextOnPath(char[] text, int index, int count, Path path, float hOffset, float vOffset, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        if (index >= 0 && index + count <= text.length) {
            if (doNightModePreProcess()) {
                NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
                container = container2;
                paint2 = container2.exPaint;
            } else {
                container = null;
                paint2 = paint;
            }
            nDrawTextOnPath(this.mNativeCanvasWrapper, text, index, count, path.readOnlyNI(), hOffset, vOffset, paint2.mBidiFlags, paint2.getNativeInstance());
            if (doNightModePreProcess()) {
                this.mVivoBaseRecordingCanvas.finishDraw(container);
                return;
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawTextOnPath(String text, Path path, float hOffset, float vOffset, Paint paint) {
        Paint paint2;
        if (text.length() > 0) {
            NightModeController.PaintContainer container = null;
            if (doNightModePreProcess()) {
                container = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
                paint2 = container.exPaint;
            } else {
                paint2 = paint;
            }
            nDrawTextOnPath(this.mNativeCanvasWrapper, text, path.readOnlyNI(), hOffset, vOffset, paint2.mBidiFlags, paint2.getNativeInstance());
            if (doNightModePreProcess()) {
                this.mVivoBaseRecordingCanvas.finishDraw(container);
            }
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawTextRun(char[] text, int index, int count, int contextIndex, int contextCount, float x, float y, boolean isRtl, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if (text == null) {
            throw new NullPointerException("text is null");
        }
        if (paint == null) {
            throw new NullPointerException("paint is null");
        }
        if ((index | count | contextIndex | contextCount | (index - contextIndex) | ((contextIndex + contextCount) - (index + count)) | (text.length - (contextIndex + contextCount))) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        NightModeController.PaintContainer container3 = container;
        nDrawTextRun(this.mNativeCanvasWrapper, text, index, count, contextIndex, contextCount, x, y, isRtl, paint2.getNativeInstance(), 0L);
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010c  */
    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawTextRun(java.lang.CharSequence r41, int r42, int r43, int r44, int r45, float r46, float r47, boolean r48, android.graphics.Paint r49) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.BaseRecordingCanvas.drawTextRun(java.lang.CharSequence, int, int, int, int, float, float, boolean, android.graphics.Paint):void");
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public void drawTextRun(MeasuredText measuredText, int start, int end, int contextStart, int contextEnd, float x, float y, boolean isRtl, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseRecordingCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(measuredText.getChars()), paint);
            paint2 = container.exPaint;
        }
        nDrawTextRun(this.mNativeCanvasWrapper, measuredText.getChars(), start, end - start, contextStart, contextEnd - contextStart, x, y, isRtl, paint2.getNativeInstance(), measuredText.getNativePtr());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container);
        }
    }

    @Override // android.graphics.Canvas, android.graphics.BaseCanvas
    public final void drawVertices(Canvas.VertexMode mode, int vertexCount, float[] verts, int vertOffset, float[] texs, int texOffset, int[] colors, int colorOffset, short[] indices, int indexOffset, int indexCount, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        checkRange(verts.length, vertOffset, vertexCount);
        if (texs != null) {
            checkRange(texs.length, texOffset, vertexCount);
        }
        if (colors != null) {
            checkRange(colors.length, colorOffset, vertexCount / 2);
        }
        if (indices != null) {
            checkRange(indices.length, indexOffset, indexCount);
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseRecordingCanvas.getContainerForDrawColor(this.mNightMode, paint, colors);
            container = container2;
            paint2 = container2.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        NightModeController.PaintContainer container3 = container;
        nDrawVertices(this.mNativeCanvasWrapper, mode.nativeInt, vertexCount, verts, vertOffset, texs, texOffset, colors, colorOffset, indices, indexOffset, indexCount, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseRecordingCanvas.finishDraw(container3);
        }
    }

    @Override // android.graphics.BaseCanvas
    public final void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        if (blendMode == null) {
            blendMode = BlendMode.MODULATE;
        }
        nDrawMesh(this.mNativeCanvasWrapper, mesh.getNativeWrapperInstance(), blendMode.getXfermode().porterDuffMode, paint.getNativeInstance());
    }

    private boolean doNightModePreProcess() {
        return this.isSupportVivoNightMode && this.mVivoBaseRecordingCanvas != null && NightModeController.getInstance().isNightMode();
    }

    @Override // android.graphics.BaseCanvas
    public void punchHole(float left, float top, float right, float bottom, float rx, float ry, float alpha) {
        nPunchHole(this.mNativeCanvasWrapper, left, top, right, bottom, rx, ry, alpha);
    }
}
