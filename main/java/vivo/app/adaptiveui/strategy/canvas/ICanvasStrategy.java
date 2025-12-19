package vivo.app.adaptiveui.strategy.canvas;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.function.Consumer;

/* loaded from: classes5.dex */
public interface ICanvasStrategy {
    void drawBitmap(Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawBitmap(Bitmap bitmap, float f, float f2, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawBitmap(int[] iArr, int i, int i2, float f, float f2, int i3, int i4, boolean z, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawBitmapMesh(Bitmap bitmap, int i, int i2, float[] fArr, int i3, int[] iArr, int i4, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawPath(Path path, Paint paint, Consumer<CanvasDrawParams> consumer);

    void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Paint paint, Consumer<CanvasDrawParams> consumer);

    void setView(View view);
}
