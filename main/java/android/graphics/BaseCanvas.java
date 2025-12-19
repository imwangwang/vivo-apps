package android.graphics;

import android.app.IVivoBaseCanvas;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.text.GraphicsOperations;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.widget.IVivoTextView;
import com.android.internal.util.Preconditions;
import com.vivo.VivoSystemFrameworkFactory;
import java.util.Objects;
import vivo.app.nightmode.NightModeController;
import vivo.app.nightmode.NightModeUtils;

/* loaded from: classes.dex */
public abstract class BaseCanvas {
    public IVivoTextView.DrawingTextBackground mDrawTextCallback;
    protected long mNativeCanvasWrapper;
    private IVivoBaseCanvas mVivoBaseCanvas;
    protected int mScreenDensity = 0;
    protected int mDensity = 0;
    private boolean mAllowHwFeaturesInSwMode = false;
    protected transient NightModeController mNightModeController = NightModeController.getInstance();
    protected int mNightMode = -1;
    private boolean mEnableInNightMode = true;
    protected boolean isClickable = false;
    protected boolean mDrawingTextViewBackground = false;
    protected boolean mDrawBackground = false;
    public boolean backgroundUnchanged = false;
    private boolean isSupportVivoNightMode = NightModeController.getInstance().isSupportVivoNightMode();

    private static native void nDrawArc(long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z, long j2);

    private static native void nDrawBitmap(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, long j3, int i, int i2);

    private static native void nDrawBitmap(long j, long j2, float f, float f2, long j3, int i, int i2, int i3);

    private static native void nDrawBitmap(long j, int[] iArr, int i, int i2, float f, float f2, int i3, int i4, boolean z, long j2);

    private static native void nDrawBitmapMatrix(long j, long j2, long j3, long j4);

    private static native void nDrawBitmapMesh(long j, long j2, int i, int i2, float[] fArr, int i3, int[] iArr, int i4, long j3);

    private static native void nDrawCircle(long j, float f, float f2, float f3, long j2);

    private static native void nDrawColor(long j, int i, int i2);

    private static native void nDrawColor(long j, long j2, long j3, int i);

    private static native void nDrawDoubleRoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, long j2);

    private static native void nDrawDoubleRoundRect(long j, float f, float f2, float f3, float f4, float[] fArr, float f5, float f6, float f7, float f8, float[] fArr2, long j2);

    private static native void nDrawG2RoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    private static native void nDrawG2RoundRect(long j, float f, float f2, float f3, float f4, float[] fArr, long j2);

    private static native void nDrawGlyphs(long j, int[] iArr, float[] fArr, int i, int i2, int i3, long j2, long j3);

    private static native void nDrawLine(long j, float f, float f2, float f3, float f4, long j2);

    private static native void nDrawLines(long j, float[] fArr, int i, int i2, long j2);

    private static native void nDrawMesh(long j, long j2, int i, long j3);

    private static native void nDrawNinePatch(long j, long j2, long j3, float f, float f2, float f3, float f4, long j4, int i, int i2);

    private static native void nDrawOval(long j, float f, float f2, float f3, float f4, long j2);

    private static native void nDrawPaint(long j, long j2);

    private static native void nDrawPath(long j, long j2, long j3);

    private static native void nDrawPoint(long j, float f, float f2, long j2);

    private static native void nDrawPoints(long j, float[] fArr, int i, int i2, long j2);

    private static native void nDrawRect(long j, float f, float f2, float f3, float f4, long j2);

    private static native void nDrawRegion(long j, long j2, long j3);

    private static native void nDrawRoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    private static native void nDrawText(long j, String str, int i, int i2, float f, float f2, int i3, long j2);

    private static native void nDrawText(long j, char[] cArr, int i, int i2, float f, float f2, int i3, long j2);

    private static native void nDrawTextOnPath(long j, String str, long j2, float f, float f2, int i, long j3);

    private static native void nDrawTextOnPath(long j, char[] cArr, int i, int i2, long j2, float f, float f2, int i3, long j3);

    private static native void nDrawTextRun(long j, String str, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2);

    private static native void nDrawTextRun(long j, char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2, long j3);

    private static native void nDrawTextRunUseTextLayoutHelper(long j, String str, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2, long j3, int i5);

    private static native void nDrawTextRunUseTextLayoutHelper(long j, char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, long j2, long j3, long j4, int i5);

    private static native void nDrawTextUseTextLayoutHelper(long j, String str, int i, int i2, float f, float f2, int i3, long j2, long j3, int i4);

    private static native void nDrawTextUseTextLayoutHelper(long j, char[] cArr, int i, int i2, float f, float f2, int i3, long j2, long j3, int i4);

    private static native void nDrawVertices(long j, int i, int i2, float[] fArr, int i3, float[] fArr2, int i4, int[] iArr, int i5, short[] sArr, int i6, int i7, long j2);

    private static native void nPunchHole(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7);

    public BaseCanvas() {
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoBaseCanvas = vivoSystemFrameworkFactory.createVivoBaseCanvas();
        }
    }

    protected void throwIfCannotDraw(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            throw new RuntimeException("Canvas: trying to use a recycled bitmap " + bitmap);
        }
        if (!bitmap.isPremultiplied() && bitmap.getConfig() == Bitmap.Config.ARGB_8888 && bitmap.hasAlpha()) {
            throw new RuntimeException("Canvas: trying to use a non-premultiplied bitmap " + bitmap);
        }
        throwIfHwBitmapInSwMode(bitmap);
    }

    protected static final void checkRange(int length, int offset, int count) {
        if ((offset | count) < 0 || offset + count > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public boolean isHardwareAccelerated() {
        return false;
    }

    public void drawArc(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawArc(this.mNightMode, this.mDrawingTextViewBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawArc(this.mNativeCanvasWrapper, left, top, right, bottom, startAngle, sweepAngle, useCenter, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawArc(RectF oval, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawArc(oval.left, oval.top, oval.right, oval.bottom, startAngle, sweepAngle, useCenter, paint);
    }

    public void drawARGB(int a, int r, int g, int b) {
        drawColor(Color.argb(a, r, g, b));
    }

    public void drawBitmap(Bitmap bitmap, float left, float top, Paint paint) {
        Paint paint2;
        throwIfCannotDraw(bitmap);
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
            paint2 = container.exPaint;
        } else {
            paint2 = paint;
        }
        nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, paint2 != null ? paint2.getNativeInstance() : 0L, this.mDensity, this.mScreenDensity, bitmap.mDensity);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
            paint = container.exPaint;
        }
        nDrawBitmapMatrix(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), matrix.ni(), paint != null ? paint.getNativeInstance() : 0L);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawBitmap(Bitmap bitmap, Rect src, Rect dst, Paint paint) {
        int left;
        int right;
        int top;
        int bottom;
        if (dst == null) {
            throw new NullPointerException();
        }
        throwIfCannotDraw(bitmap);
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, NightModeUtils.getRect(dst), this.mDrawBackground, this.isClickable);
            paint2 = container.exPaint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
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
        float f = dst.left;
        int left2 = dst.top;
        int top2 = dst.right;
        int right2 = dst.bottom;
        int bottom2 = this.mScreenDensity;
        nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, right, bottom, f, left2, top2, right2, nativePaint, bottom2, bitmap.mDensity);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawBitmap(Bitmap bitmap, Rect src, RectF dst, Paint paint) {
        float left;
        float right;
        float top;
        float bottom;
        if (dst == null) {
            throw new NullPointerException();
        }
        throwIfCannotDraw(bitmap);
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, dst, this.mDrawBackground, this.isClickable);
            paint2 = container.exPaint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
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
        nDrawBitmap(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), left, top, right, bottom, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mScreenDensity, bitmap.mDensity);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    @Deprecated
    public void drawBitmap(int[] colors, int offset, int stride, float x, float y, int width, int height, boolean hasAlpha, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if (width < 0) {
            throw new IllegalArgumentException("width must be >= 0");
        }
        if (height < 0) {
            throw new IllegalArgumentException("height must be >= 0");
        }
        if (Math.abs(stride) < width) {
            throw new IllegalArgumentException("abs(stride) must be >= width");
        }
        int lastScanline = offset + ((height - 1) * stride);
        int length = colors.length;
        if (offset < 0 || offset + width > length || lastScanline < 0 || lastScanline + width > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, paint, colors);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        if (width != 0 && height != 0) {
            NightModeController.PaintContainer container3 = container;
            nDrawBitmap(this.mNativeCanvasWrapper, colors, offset, stride, x, y, width, height, hasAlpha, paint2 != null ? paint2.getNativeInstance() : 0L);
            if (doNightModePreProcess()) {
                this.mVivoBaseCanvas.finishDraw(container3);
            }
        }
    }

    @Deprecated
    public void drawBitmap(int[] colors, int offset, int stride, int x, int y, int width, int height, boolean hasAlpha, Paint paint) {
        drawBitmap(colors, offset, stride, x, y, width, height, hasAlpha, paint);
    }

    public void drawBitmapMesh(Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertOffset, int[] colors, int colorOffset, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if ((meshWidth | meshHeight | vertOffset | colorOffset) < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (meshWidth != 0 && meshHeight != 0) {
            if (doNightModePreProcess()) {
                NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawBitmap(this, this.mDrawTextCallback, this.mDrawingTextViewBackground, this.mNightMode, paint, bitmap, this.mDrawBackground, this.isClickable);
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
            nDrawBitmapMesh(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), meshWidth, meshHeight, verts, vertOffset, colors, colorOffset, paint2 != null ? paint2.getNativeInstance() : 0L);
            if (doNightModePreProcess()) {
                this.mVivoBaseCanvas.finishDraw(container);
            }
        }
    }

    public void drawCircle(float cx, float cy, float radius, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(0.0f, 0.0f, radius * 2.0f, 2.0f * radius), true, this.isClickable);
            paint = container.exPaint;
        }
        nDrawCircle(this.mNativeCanvasWrapper, cx, cy, radius, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawColor(int color) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, BlendMode.SRC_OVER.getXfermode().porterDuffMode);
    }

    public void drawColor(int color, PorterDuff.Mode mode) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, mode.nativeInt);
    }

    public void drawColor(int color, BlendMode mode) {
        if (doNightModePreProcess()) {
            color = this.mVivoBaseCanvas.getDrawColor(this.mNightMode, color);
        }
        nDrawColor(this.mNativeCanvasWrapper, color, mode.getXfermode().porterDuffMode);
    }

    public void drawColor(long color, BlendMode mode) {
        ColorSpace cs = Color.colorSpace(color);
        nDrawColor(this.mNativeCanvasWrapper, cs.getNativeInstance(), color, mode.getXfermode().porterDuffMode);
    }

    public void drawLine(float startX, float startY, float stopX, float stopY, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(startX, startY, stopX, stopY), this.isClickable);
            paint = container.exPaint;
        }
        nDrawLine(this.mNativeCanvasWrapper, startX, startY, stopX, stopY, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawLines(float[] pts, int offset, int count, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawLines(this.mNativeCanvasWrapper, pts, offset, count, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawLines(float[] pts, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawLines(pts, 0, pts.length, paint);
    }

    public void drawOval(float left, float top, float right, float bottom, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawOval(this.mNativeCanvasWrapper, left, top, right, bottom, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawOval(RectF oval, Paint paint) {
        if (oval == null) {
            throw new NullPointerException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        drawOval(oval.left, oval.top, oval.right, oval.bottom, paint);
    }

    public void drawPaint(Paint paint) {
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        throwIfHasHwFeaturesInSwMode(paint);
        nDrawPaint(this.mNativeCanvasWrapper, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawPatch(NinePatch patch, Rect dst, Paint paint) {
        Bitmap bitmap = patch.getBitmap();
        throwIfCannotDraw(bitmap);
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawPatch(this, this.mDrawTextCallback, bitmap, this.mDrawingTextViewBackground, this.mNightMode, paint, patch, NightModeUtils.getRect(dst), this.mDrawBackground);
            paint2 = container.exPaint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        nDrawNinePatch(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), patch.mNativeChunk, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mDensity, patch.getDensity());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawPatch(NinePatch patch, RectF dst, Paint paint) {
        Bitmap bitmap = patch.getBitmap();
        throwIfCannotDraw(bitmap);
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawPatch(this, this.mDrawTextCallback, bitmap, this.mDrawingTextViewBackground, this.mNightMode, paint, patch, dst, this.mDrawBackground);
            paint2 = container.exPaint;
        }
        long nativePaint = paint2 == null ? 0L : paint2.getNativeInstance();
        nDrawNinePatch(this.mNativeCanvasWrapper, bitmap.getNativeInstance(), patch.mNativeChunk, dst.left, dst.top, dst.right, dst.bottom, nativePaint, this.mDensity, patch.getDensity());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawPath(Path path, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawPath(this.mNightMode, paint, path, NightModeUtils.getRect(0.0f, 0.0f, getWidth(), getHeight()), this.isClickable);
            paint = container.exPaint;
        }
        nDrawPath(this.mNativeCanvasWrapper, path.readOnlyNI(), paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawRegion(Region region, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        nDrawRegion(this.mNativeCanvasWrapper, region.mNativeRegion, paint.getNativeInstance());
    }

    public void drawPoint(float x, float y, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawPoint(this.mNativeCanvasWrapper, x, y, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawPoints(float[] pts, int offset, int count, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, this.mDrawBackground, paint, this.isClickable);
            paint = container.exPaint;
        }
        nDrawPoints(this.mNativeCanvasWrapper, pts, offset, count, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawPoints(float[] pts, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawPoints(pts, 0, pts.length, paint);
    }

    @Deprecated
    public void drawPosText(char[] text, int index, int count, float[] pos, Paint paint) {
        if (index < 0 || index + count > text.length || count * 2 > pos.length) {
            throw new IndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        for (int i = 0; i < count; i++) {
            drawText(text, index + i, 1, pos[i * 2], pos[(i * 2) + 1], paint);
        }
    }

    @Deprecated
    public void drawPosText(String text, float[] pos, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawPosText(text.toCharArray(), 0, text.length(), pos, paint);
    }

    public void drawRect(float left, float top, float right, float bottom, Paint paint) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawingTextViewBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawRect(this.mNativeCanvasWrapper, left, top, right, bottom, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawRect(Rect r, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawRect(r.left, r.top, r.right, r.bottom, paint);
    }

    public void drawRect(RectF rect, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, rect, true, this.isClickable);
            paint = container.exPaint;
        }
        nDrawRect(this.mNativeCanvasWrapper, rect.left, rect.top, rect.right, rect.bottom, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawRGB(int r, int g, int b) {
        drawColor(Color.rgb(r, g, b));
    }

    public void drawRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawRoundRect(this.mNativeCanvasWrapper, left, top, right, bottom, rx, ry, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawG2RoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawG2RoundRect(this.mNativeCanvasWrapper, left, top, right, bottom, rx, ry, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawG2RoundRect(float left, float top, float right, float bottom, float[] radii, Paint paint) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawColor(this, this.mDrawTextCallback, this.mNightMode, this.mDrawBackground, paint, NightModeUtils.getRect(left, top, right, bottom), true, this.isClickable);
            paint2 = container.exPaint;
        }
        nDrawG2RoundRect(this.mNativeCanvasWrapper, left, top, right, bottom, radii, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawRoundRect(RectF rect, float rx, float ry, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, paint);
    }

    public void drawDoubleRoundRect(RectF outer, float outerRx, float outerRy, RectF inner, float innerRx, float innerRy, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        float outerLeft = outer.left;
        float outerTop = outer.top;
        float outerRight = outer.right;
        float outerBottom = outer.bottom;
        float innerLeft = inner.left;
        float innerTop = inner.top;
        float innerRight = inner.right;
        float innerBottom = inner.bottom;
        nDrawDoubleRoundRect(this.mNativeCanvasWrapper, outerLeft, outerTop, outerRight, outerBottom, outerRx, outerRy, innerLeft, innerTop, innerRight, innerBottom, innerRx, innerRy, paint.getNativeInstance());
    }

    public void drawDoubleRoundRect(RectF outer, float[] outerRadii, RectF inner, float[] innerRadii, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        if (innerRadii == null || outerRadii == null || innerRadii.length != 8 || outerRadii.length != 8) {
            throw new IllegalArgumentException("Both inner and outer radii arrays must contain exactly 8 values");
        }
        float outerLeft = outer.left;
        float outerTop = outer.top;
        float outerRight = outer.right;
        float outerBottom = outer.bottom;
        float innerLeft = inner.left;
        float innerTop = inner.top;
        float innerRight = inner.right;
        float innerBottom = inner.bottom;
        nDrawDoubleRoundRect(this.mNativeCanvasWrapper, outerLeft, outerTop, outerRight, outerBottom, outerRadii, innerLeft, innerTop, innerRight, innerBottom, innerRadii, paint.getNativeInstance());
    }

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

    public void drawText(char[] text, int index, int count, float x, float y, Paint paint) {
        NightModeController.PaintContainer container;
        Paint paint2;
        if ((index | count | (index + count) | ((text.length - index) - count)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            container = container2;
            paint2 = container2.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        throwIfHasHwFeaturesInSwMode(paint2);
        nDrawText(this.mNativeCanvasWrapper, text, index, count, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawTextUseTextLayoutHelper(char[] text, int index, int count, float x, float y, Paint paint, long helperPtr, int helperStartIndex) {
        NightModeController.PaintContainer container;
        Paint paint2;
        if ((index | count | (index + count) | ((text.length - index) - count)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            container = container2;
            paint2 = container2.exPaint;
        } else {
            container = null;
            paint2 = paint;
        }
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container3 = container;
        nDrawTextUseTextLayoutHelper(this.mNativeCanvasWrapper, text, index, count, x, y, paint2.mBidiFlags, paint2.getNativeInstance(), helperPtr, helperStartIndex);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container3);
        }
    }

    public void drawText(CharSequence text, int start, int end, float x, float y, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        NightModeController.PaintContainer container2;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container3 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container3.exPaint;
            container = container3;
        } else {
            paint2 = paint;
            container = null;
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
            this.mVivoBaseCanvas.finishDraw(container2);
        }
    }

    public void drawTextUseTextLayoutHelper(CharSequence text, int start, int end, float x, float y, Paint paint, long helperPtr, int helperStartIndex) {
        Paint paint2;
        NightModeController.PaintContainer container;
        NightModeController.PaintContainer container2;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container3 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container3.exPaint;
            container = container3;
        } else {
            paint2 = paint;
            container = null;
        }
        if ((text instanceof String) || (text instanceof SpannedString) || (text instanceof SpannableString)) {
            container2 = container;
            nDrawTextUseTextLayoutHelper(this.mNativeCanvasWrapper, text.toString(), start, end, x, y, paint2.mBidiFlags, paint2.getNativeInstance(), helperPtr, helperStartIndex);
        } else if (text instanceof GraphicsOperations) {
            ((GraphicsOperations) text).drawTextUseTextLayoutHelper(this, start, end, x, y, paint2, helperPtr, helperStartIndex);
            container2 = container;
        } else {
            char[] buf = TemporaryBuffer.obtain(end - start);
            TextUtils.getChars(text, start, end, buf, 0);
            nDrawTextUseTextLayoutHelper(this.mNativeCanvasWrapper, buf, 0, end - start, x, y, paint2.mBidiFlags, paint2.getNativeInstance(), helperPtr, helperStartIndex);
            TemporaryBuffer.recycle(buf);
            container2 = container;
        }
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container2);
        }
    }

    public void drawText(String text, float x, float y, Paint paint) {
        throwIfHasHwFeaturesInSwMode(paint);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint = container.exPaint;
        }
        nDrawText(this.mNativeCanvasWrapper, text, 0, text.length(), x, y, paint.mBidiFlags, paint.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawTextUseTextLayoutHelper(String text, float x, float y, Paint paint, long helperPtr, int helperStartIndex) {
        Paint paint2 = paint;
        throwIfHasHwFeaturesInSwMode(paint2);
        NightModeController.PaintContainer container = null;
        if (doNightModePreProcess()) {
            container = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint2);
            paint2 = container.exPaint;
        }
        nDrawTextUseTextLayoutHelper(this.mNativeCanvasWrapper, text, 0, text.length(), x, y, paint2.mBidiFlags, paint2.getNativeInstance(), helperPtr, helperStartIndex);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawText(String text, int start, int end, float x, float y, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        nDrawText(this.mNativeCanvasWrapper, text, start, end, x, y, paint2.mBidiFlags, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawTextUseTextLayoutHelper(String text, int start, int end, float x, float y, Paint paint, long helperPtr, int helperStartIndex) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if ((start | end | (end - start) | (text.length() - end)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        nDrawTextUseTextLayoutHelper(this.mNativeCanvasWrapper, text, start, end, x, y, paint2.mBidiFlags, paint2.getNativeInstance(), helperPtr, helperStartIndex);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawTextOnPath(char[] text, int index, int count, Path path, float hOffset, float vOffset, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
        if (index >= 0 && index + count <= text.length) {
            throwIfHasHwFeaturesInSwMode(paint);
            if (doNightModePreProcess()) {
                NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
                paint2 = container2.exPaint;
                container = container2;
            } else {
                paint2 = paint;
                container = null;
            }
            nDrawTextOnPath(this.mNativeCanvasWrapper, text, index, count, path.readOnlyNI(), hOffset, vOffset, paint2.mBidiFlags, paint2.getNativeInstance());
            if (doNightModePreProcess()) {
                this.mVivoBaseCanvas.finishDraw(container);
                return;
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void drawTextOnPath(String text, Path path, float hOffset, float vOffset, Paint paint) {
        Paint paint2 = paint;
        if (text.length() > 0) {
            throwIfHasHwFeaturesInSwMode(paint2);
            NightModeController.PaintContainer container = null;
            if (doNightModePreProcess()) {
                container = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint2);
                paint2 = container.exPaint;
            }
            nDrawTextOnPath(this.mNativeCanvasWrapper, text, path.readOnlyNI(), hOffset, vOffset, paint2.mBidiFlags, paint2.getNativeInstance());
            if (doNightModePreProcess()) {
                this.mVivoBaseCanvas.finishDraw(container);
            }
        }
    }

    public void drawTextRun(char[] text, int index, int count, int contextIndex, int contextCount, float x, float y, boolean isRtl, Paint paint) {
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
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        NightModeController.PaintContainer container3 = container;
        nDrawTextRun(this.mNativeCanvasWrapper, text, index, count, contextIndex, contextCount, x, y, isRtl, paint2.getNativeInstance(), 0L);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container3);
        }
    }

    public void drawTextRunUseTextLayoutHelper(char[] text, int index, int count, int contextIndex, int contextCount, float x, float y, boolean isRtl, Paint paint, long helperPtr, int helperStartIndex) {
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
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(text), paint);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        NightModeController.PaintContainer container3 = container;
        nDrawTextRunUseTextLayoutHelper(this.mNativeCanvasWrapper, text, index, count, contextIndex, contextCount, x, y, isRtl, paint2.getNativeInstance(), 0L, helperPtr, helperStartIndex);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawTextRun(java.lang.CharSequence r41, int r42, int r43, int r44, int r45, float r46, float r47, boolean r48, android.graphics.Paint r49) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.BaseCanvas.drawTextRun(java.lang.CharSequence, int, int, int, int, float, float, boolean, android.graphics.Paint):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawTextRunUseTextLayoutHelper(java.lang.CharSequence r50, int r51, int r52, int r53, int r54, float r55, float r56, boolean r57, android.graphics.Paint r58, long r59, int r61) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.BaseCanvas.drawTextRunUseTextLayoutHelper(java.lang.CharSequence, int, int, int, int, float, float, boolean, android.graphics.Paint, long, int):void");
    }

    public void drawTextRun(MeasuredText measuredText, int start, int end, int contextStart, int contextEnd, float x, float y, boolean isRtl, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(measuredText.getChars()), paint);
            paint2 = container.exPaint;
        }
        nDrawTextRun(this.mNativeCanvasWrapper, measuredText.getChars(), start, end - start, contextStart, contextEnd - contextStart, x, y, isRtl, paint2.getNativeInstance(), measuredText.getNativePtr());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawTextRunUseTextLayoutHelper(MeasuredText measuredText, int start, int end, int contextStart, int contextEnd, float x, float y, boolean isRtl, Paint paint, long helperPtr, int helperStartIndex) {
        Paint paint2;
        NightModeController.PaintContainer container = null;
        if (!doNightModePreProcess()) {
            paint2 = paint;
        } else {
            container = this.mVivoBaseCanvas.getContainerForDrawText(this.backgroundUnchanged, this.mNightMode, String.valueOf(measuredText.getChars()), paint);
            paint2 = container.exPaint;
        }
        nDrawTextRunUseTextLayoutHelper(this.mNativeCanvasWrapper, measuredText.getChars(), start, end - start, contextStart, contextEnd - contextStart, x, y, isRtl, paint2.getNativeInstance(), measuredText.getNativePtr(), helperPtr, helperStartIndex);
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container);
        }
    }

    public void drawVertices(Canvas.VertexMode mode, int vertexCount, float[] verts, int vertOffset, float[] texs, int texOffset, int[] colors, int colorOffset, short[] indices, int indexOffset, int indexCount, Paint paint) {
        Paint paint2;
        NightModeController.PaintContainer container;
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
        throwIfHasHwFeaturesInSwMode(paint);
        if (doNightModePreProcess()) {
            NightModeController.PaintContainer container2 = this.mVivoBaseCanvas.getContainerForDrawColor(this.mNightMode, paint, colors);
            paint2 = container2.exPaint;
            container = container2;
        } else {
            paint2 = paint;
            container = null;
        }
        NightModeController.PaintContainer container3 = container;
        nDrawVertices(this.mNativeCanvasWrapper, mode.nativeInt, vertexCount, verts, vertOffset, texs, texOffset, colors, colorOffset, indices, indexOffset, indexCount, paint2.getNativeInstance());
        if (doNightModePreProcess()) {
            this.mVivoBaseCanvas.finishDraw(container3);
        }
    }

    public void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        if (!isHardwareAccelerated() && onHwFeatureInSwMode()) {
            throw new RuntimeException("software rendering doesn't support meshes");
        }
        if (blendMode == null) {
            blendMode = BlendMode.MODULATE;
        }
        nDrawMesh(this.mNativeCanvasWrapper, mesh.getNativeWrapperInstance(), blendMode.getXfermode().porterDuffMode, paint.getNativeInstance());
    }

    public void punchHole(float left, float top, float right, float bottom, float rx, float ry, float alpha) {
        nPunchHole(this.mNativeCanvasWrapper, left, top, right, bottom, rx, ry, alpha);
    }

    public void setHwFeaturesInSwModeEnabled(boolean enabled) {
        this.mAllowHwFeaturesInSwMode = enabled;
    }

    public boolean isHwFeaturesInSwModeEnabled() {
        return this.mAllowHwFeaturesInSwMode;
    }

    protected boolean onHwFeatureInSwMode() {
        return !this.mAllowHwFeaturesInSwMode;
    }

    private void throwIfHwBitmapInSwMode(Bitmap bitmap) {
        if (!isHardwareAccelerated() && bitmap.getConfig() == Bitmap.Config.HARDWARE && onHwFeatureInSwMode()) {
            throw new IllegalArgumentException("Software rendering doesn't support hardware bitmaps");
        }
    }

    private void throwIfHasHwFeaturesInSwMode(Paint p) {
        if (isHardwareAccelerated() || p == null) {
            return;
        }
        throwIfHasHwFeaturesInSwMode(p.getShader());
    }

    private void throwIfHasHwFeaturesInSwMode(Shader shader) {
        if (shader == null) {
            return;
        }
        if (shader instanceof BitmapShader) {
            throwIfHwBitmapInSwMode(((BitmapShader) shader).mBitmap);
            return;
        }
        if ((shader instanceof RuntimeShader) && onHwFeatureInSwMode()) {
            throw new IllegalArgumentException("Software rendering doesn't support RuntimeShader");
        }
        if (shader instanceof ComposeShader) {
            throwIfHasHwFeaturesInSwMode(((ComposeShader) shader).mShaderA);
            throwIfHasHwFeaturesInSwMode(((ComposeShader) shader).mShaderB);
        }
    }

    private boolean doNightModePreProcess() {
        return this.isSupportVivoNightMode && this.mVivoBaseCanvas != null && this.mNightModeController.isNightMode();
    }

    public void setDrawingBackground(boolean drawing) {
        this.mDrawBackground = drawing;
    }

    public void setNightMode(int mode) {
        this.mNightMode = mode;
    }

    public int getNightMode() {
        return this.mNightMode;
    }

    public void setClickable(boolean click) {
        this.isClickable = click;
    }

    public void drawingBackground(boolean textview, boolean state, IVivoTextView.DrawingTextBackground callback) {
        if (textview && state) {
            this.mDrawingTextViewBackground = true;
            this.mDrawTextCallback = callback;
        } else {
            this.mDrawingTextViewBackground = false;
            this.mDrawTextCallback = null;
        }
    }

    public int getWidth() {
        return 0;
    }

    public int getHeight() {
        return 0;
    }

    public boolean isNightMode() {
        if (doNightModePreProcess()) {
            return this.mVivoBaseCanvas.isNightMode(this.mNightMode);
        }
        return false;
    }

    public void enableNightMode(boolean enable) {
        this.mEnableInNightMode = enable;
    }

    public NightModeController getNightModeController() {
        return this.mNightModeController;
    }

    public boolean interveneTextDraw(Paint paint) {
        return this.mDrawingTextViewBackground && paint.getStyle() != Paint.Style.STROKE && Color.alpha(paint.getColor()) > 100;
    }
}
