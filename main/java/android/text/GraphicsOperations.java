package android.text;

import android.graphics.BaseCanvas;
import android.graphics.Paint;

/* loaded from: classes4.dex */
public interface GraphicsOperations extends CharSequence {
    void drawText(BaseCanvas baseCanvas, int i, int i2, float f, float f2, Paint paint);

    void drawTextRun(BaseCanvas baseCanvas, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint);

    float getTextRunAdvances(int i, int i2, int i3, int i4, boolean z, float[] fArr, int i5, Paint paint);

    int getTextRunCursor(int i, int i2, boolean z, int i3, int i4, Paint paint);

    int getTextWidths(int i, int i2, float[] fArr, Paint paint);

    float measureText(int i, int i2, Paint paint);

    default void drawTextUseTextLayoutHelper(BaseCanvas c, int start, int end, float x, float y, Paint p, long helperPtr, int helperStartIndex) {
        drawText(c, start, end, x, y, p);
    }

    default void drawTextRunUseTextLayoutHelper(BaseCanvas c, int start, int end, int contextStart, int contextEnd, float x, float y, boolean isRtl, Paint p, long helperPtr, int helperStartIndex) {
        drawTextRun(c, start, end, contextStart, contextEnd, x, y, isRtl, p);
    }

    default float measureTextUseFLayout(int start, int end, Paint p) {
        return measureText(start, end, p);
    }
}
