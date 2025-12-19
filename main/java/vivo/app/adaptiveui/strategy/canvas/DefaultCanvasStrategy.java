package vivo.app.adaptiveui.strategy.canvas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.function.Consumer;

/* loaded from: classes5.dex */
public class DefaultCanvasStrategy implements ICanvasStrategy {
    public DefaultCanvasStrategy(Canvas canvas) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, float left, float top, float right, float bottom, float dstLeft, float dstTop, float dstRight, float dstBottom, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, float left, float top, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(int[] colors, int offset, int stride, float x, float y, int width, int height, boolean hasAlpha, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmapMesh(Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertsOffset, int[] colors, int colorsOffset, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawPath(Path path, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint, Consumer<CanvasDrawParams> consumer) {
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void setView(View view) {
    }
}
