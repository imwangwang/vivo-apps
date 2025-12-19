package vivo.app.adaptiveui.strategy.canvas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.function.Consumer;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.strategy.scene.SceneManager;

/* loaded from: classes5.dex */
public class BaseCanvasStrategy extends DefaultCanvasStrategy {
    private final Canvas mCanvas;
    private View mView;

    public BaseCanvasStrategy(Canvas canvas) {
        super(canvas);
        if (canvas != null) {
            this.mCanvas = canvas;
            return;
        }
        throw new IllegalArgumentException("Not null canvas");
    }

    private void drawCanvasParam(Consumer<CanvasDrawParams> consumer, CanvasDrawParams param) {
        this.mCanvas.save();
        AdaptiveUiManager.getInstance().processHookCanvas(this.mView, this.mCanvas, param);
        consumer.accept(param);
        this.mCanvas.restore();
    }

    private void drawBitmapInner(CanvasDrawParams param, Consumer<CanvasDrawParams> consumer) {
        this.mCanvas.save();
        CanvasDrawParams pm = AdaptiveUiManager.getInstance().processHookCanvas(this.mView, this.mCanvas, param);
        if (pm == null) {
            consumer.accept(param);
        } else if (!pm.skipDraw) {
            RectF rect = pm.rectF;
            if (rect != null && !rect.equals(param.rectF)) {
                param.rectF = rect;
                param.left = rect.left;
                param.top = rect.top;
                param.right = rect.right;
                param.bottom = rect.bottom;
            }
            if (pm.bitmap != null) {
                param.bitmap = pm.bitmap;
            }
            consumer.accept(param);
        }
        this.mCanvas.restore();
    }

    private boolean isAppAdaptiveStatus() {
        return AdaptiveUiManager.getInstance().isAppAdaptiveEnabled() && SceneManager.shouldWorkInCurTime(6);
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, float left, float top, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawBitmap";
        param.left = left;
        param.top = top;
        param.bitmap = bitmap;
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
        } else {
            drawCanvasParam(consumer, param);
        }
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, float left, float top, float right, float bottom, float dstLeft, float dstTop, float dstRight, float dstBottom, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawBitmapRect";
        param.bitmap = bitmap;
        param.left = left;
        param.top = top;
        param.right = right;
        param.bottom = bottom;
        param.rectF = new RectF(dstLeft, dstTop, dstRight, dstBottom);
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
        } else {
            drawBitmapInner(param, consumer);
        }
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawBitmapMatrix";
        param.matrix = matrix;
        param.bitmap = bitmap;
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
        } else {
            drawCanvasParam(consumer, param);
        }
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmap(int[] colors, int offset, int stride, float x, float y, int width, int height, boolean hasAlpha, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawBitmapColor";
        param.colors = colors;
        param.offset = offset;
        param.stride = stride;
        param.x = x;
        param.y = y;
        param.width = width;
        param.height = height;
        param.hasAlpha = hasAlpha;
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
        } else {
            drawCanvasParam(consumer, param);
        }
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawBitmapMesh(Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertsOffset, int[] colors, int colorsOffset, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawBitmapMesh";
        param.bitmap = bitmap;
        param.meshWidth = meshWidth;
        param.meshHeight = meshHeight;
        param.verts = verts;
        param.vertOffset = vertsOffset;
        param.vertsColors = colors;
        param.colorOffset = colorsOffset;
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
        } else {
            drawCanvasParam(consumer, param);
        }
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawPath(Path path, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawPath";
        param.paint = paint;
        param.path = path;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
            return;
        }
        this.mCanvas.save();
        CanvasDrawParams pm = AdaptiveUiManager.getInstance().processHookCanvas(this.mView, this.mCanvas, param);
        if (pm == null) {
            consumer.accept(param);
        } else if (!pm.skipDraw) {
            param.path = pm.path == null ? path : pm.path;
            param.paint = pm.paint == null ? paint : pm.paint;
            consumer.accept(param);
        }
        this.mCanvas.restore();
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void drawRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint, Consumer<CanvasDrawParams> consumer) {
        CanvasDrawParams param = new CanvasDrawParams();
        param.name = "drawRoundRect";
        param.left = left;
        param.top = top;
        param.right = right;
        param.bottom = bottom;
        param.rx = rx;
        param.ry = ry;
        param.paint = paint;
        if (!isAppAdaptiveStatus()) {
            consumer.accept(param);
            return;
        }
        this.mCanvas.save();
        CanvasDrawParams pm = AdaptiveUiManager.getInstance().processHookCanvas(this.mView, this.mCanvas, param);
        if (pm == null) {
            consumer.accept(param);
        } else if (!pm.skipDraw) {
            param.left = pm.left;
            param.right = pm.right;
            param.rx = pm.rx;
            param.ry = pm.ry;
            if (pm.paint != null) {
                param.paint = pm.paint;
            }
            consumer.accept(param);
        }
        this.mCanvas.restore();
    }

    @Override // vivo.app.adaptiveui.strategy.canvas.DefaultCanvasStrategy, vivo.app.adaptiveui.strategy.canvas.ICanvasStrategy
    public void setView(View view) {
        this.mView = view;
    }
}
