package android.app;

import android.graphics.BaseCanvas;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.IVivoTextView;
import vivo.app.nightmode.NightModeController;

/* loaded from: classes.dex */
public interface IVivoBaseRecordingCanvas {
    void finishDraw(NightModeController.PaintContainer paintContainer);

    NightModeController.PaintContainer getContainerForDrawArc(int i, boolean z, Paint paint, RectF rectF, boolean z2, boolean z3);

    NightModeController.PaintContainer getContainerForDrawBitmap(BaseCanvas baseCanvas, IVivoTextView.DrawingTextBackground drawingTextBackground, boolean z, int i, Paint paint, Bitmap bitmap, RectF rectF, boolean z2, boolean z3);

    NightModeController.PaintContainer getContainerForDrawBitmap(BaseCanvas baseCanvas, IVivoTextView.DrawingTextBackground drawingTextBackground, boolean z, int i, Paint paint, Bitmap bitmap, boolean z2, boolean z3);

    NightModeController.PaintContainer getContainerForDrawColor(int i, Paint paint, int[] iArr);

    NightModeController.PaintContainer getContainerForDrawColor(int i, boolean z, Paint paint, RectF rectF, boolean z2);

    NightModeController.PaintContainer getContainerForDrawColor(int i, boolean z, Paint paint, RectF rectF, boolean z2, boolean z3);

    NightModeController.PaintContainer getContainerForDrawColor(int i, boolean z, Paint paint, boolean z2);

    NightModeController.PaintContainer getContainerForDrawColor(BaseCanvas baseCanvas, IVivoTextView.DrawingTextBackground drawingTextBackground, int i, boolean z, Paint paint, RectF rectF, boolean z2, boolean z3);

    NightModeController.PaintContainer getContainerForDrawColor(BaseCanvas baseCanvas, IVivoTextView.DrawingTextBackground drawingTextBackground, int i, boolean z, Paint paint, boolean z2);

    NightModeController.PaintContainer getContainerForDrawPatch(BaseCanvas baseCanvas, IVivoTextView.DrawingTextBackground drawingTextBackground, Bitmap bitmap, boolean z, int i, Paint paint, NinePatch ninePatch, RectF rectF, boolean z2);

    NightModeController.PaintContainer getContainerForDrawPath(int i, Paint paint, Path path, RectF rectF, boolean z);

    NightModeController.PaintContainer getContainerForDrawText(boolean z, int i, String str, Paint paint);

    int getDrawColor(int i, int i2);

    boolean isNightMode(int i);
}
