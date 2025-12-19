package vivo.app.adaptiveui.strategy.image.processor;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.util.Optional;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.strategy.ImageFlag;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.image.action.AppImageAction;
import vivo.app.adaptiveui.utils.ReflectUtils;
import vivo.app.adaptiveui.utils.Utils;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class BaseImageProcessor {
    public static final int IMAGE_NATIVE_ARGB8888_MAX_SIZE = 50;
    public static final int IMAGE_NATIVE_RGB565_MAX_SIZE = 150;
    public static final int IMAGE_SAMPLE_STRATEGY_FULL = 1;

    public static native int blurBitmapBackground(Bitmap bitmap);

    public static native boolean isDistortionWithStretch(Bitmap bitmap);

    public static native int sampleBitmapBackground(Bitmap bitmap, int i, int i2, int[] iArr, int i3);

    public CanvasDrawParams maybeBlurImage(View view, Canvas canvas, CanvasDrawParams params) {
        CanvasDrawParams drawParams = new CanvasDrawParams();
        ImageFlag flag = (ImageFlag) ViewHelper.getViewFlag(view);
        if (!shouldBlurImage(view, canvas, params.bitmap, params)) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("shouldBlurImage--false, view = " + flag.getId());
            }
            return params;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("processHookCanvas drawBlurBitmapIfNeeded, view = " + view + ", width = " + view.getWidth() + ", height = " + view.getHeight());
        }
        if (drawBlurBitmapIfNeeded(view, canvas, params, drawParams)) {
            return drawParams;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("processHookCanvas drawShaderBlurBitmapIfNeeded, view = " + view + ", width = " + view.getWidth() + ", height = " + view.getHeight() + ", flag.getBlurFlag = " + ((int) flag.getBlurFlag()));
        }
        if (drawShaderBlurBitmapIfNeeded(view, canvas, params, drawParams)) {
            return drawParams;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("processHookCanvas drawUnStretchBackgroundIfNeeded, view = " + view + " width = " + view.getWidth() + " height = " + view.getHeight());
        }
        drawUnStretchBackgroundIfNeeded(view, flag, canvas, params);
        return params;
    }

    private boolean drawBlurBitmapIfNeeded(View view, Canvas canvas, CanvasDrawParams params, CanvasDrawParams params2) {
        Bitmap bitmap = params.bitmap;
        if (bitmap == null || params.name == null || !params.name.startsWith("drawBitmap") || bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("drawBlurBitmapIfNeeded---, view = " + view + ", params.name = " + params.name + ", bitmap = " + bitmap + ", path = " + params.path);
                return false;
            }
            return false;
        }
        params2.bitmap = bitmap;
        params2.rectF = params.rectF;
        Bitmap stretchBitmap = updateBitmapParams(view, bitmap, params2, canvas);
        if (stretchBitmap != null) {
            params2.bitmap = stretchBitmap;
        } else {
            params2.skipDraw = true;
        }
        return true;
    }

    private boolean drawShaderBlurBitmapIfNeeded(View view, Canvas canvas, CanvasDrawParams params, CanvasDrawParams drawParam) throws IllegalAccessException, IllegalArgumentException {
        Optional<Bitmap> shaderBitmap = AppImageAction.getShaderBitmap(params);
        if (!shaderBitmap.isPresent() || !Utils.shouldBlurBitmap(view, shaderBitmap.get(), params, canvas)) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("drawShaderBlurBitmapIfNeeded, shaderBitmap.isPresent = " + shaderBitmap.isPresent() + ", view = " + view + ", flag.getBlurFlag() = " + ((int) ((ImageFlag) ViewHelper.getViewFlag(view)).getBlurFlag()));
                return false;
            }
            return false;
        }
        String name = params.name;
        if (TextUtils.equals(name, "drawRoundRect")) {
            drawRoundRectShaderBitmap(view, canvas, params, drawParam, shaderBitmap);
            return true;
        }
        if (!TextUtils.equals(name, "drawPath")) {
            return true;
        }
        drawPathShaderBitmap(view, canvas, params, drawParam, shaderBitmap);
        return true;
    }

    private boolean shouldBlurImage(View view, Canvas canvas, Bitmap bitmap, CanvasDrawParams params) {
        if ((view instanceof ImageView) && view.getWidth() > 0 && view.getHeight() > 0 && canvas != null && params != null) {
            return ((ImageFlag) ViewHelper.getViewFlag(view)).getBlurFlag() != 0;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("shouldBlurImage, view = " + ViewHelper.getViewFlag(view).getId() + ", canvas = " + canvas + ", params = " + params + ", width = " + view.getWidth() + ", height = " + view.getHeight());
        }
        return false;
    }

    protected boolean isBitmapFilledView(View view, Bitmap bitmap) {
        float viewRatio = view.getWidth() / view.getHeight();
        ImageFlag imgFlag = (ImageFlag) ViewHelper.getViewFlag(view);
        if (imgFlag.getBlurFlag() == 2) {
            viewRatio = view.getWidth() / (view.getHeight() / AdaptiveUiManager.getInstance().getFoldableCompressionRatio());
        }
        float bitmapRatio = bitmap.getWidth() / bitmap.getHeight();
        int viewFoldWidth = (int) (view.getWidth() * AdaptiveUiManager.getInstance().getFoldableCompressionRatio());
        float foldWidthRatio = viewFoldWidth / bitmap.getWidth();
        float foldHeightRatio = view.getHeight() / bitmap.getHeight();
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("isBitmapFilledView, viewRatio = " + viewRatio + ", bitmapRatio = " + bitmapRatio + ", foldWidthRatio = " + foldWidthRatio + ", foldHeightRatio = " + foldHeightRatio);
        }
        return Math.abs(foldWidthRatio - foldHeightRatio) >= 1.0f || Math.abs(viewRatio - bitmapRatio) <= 0.21f;
    }

    protected Bitmap updateBitmapParams(View view, Bitmap bitmap, CanvasDrawParams param, Canvas canvas) {
        if (((ImageFlag) ViewHelper.getViewFlag(view)).getBlurFlag() == 2) {
            return handleShrinkHeightBlur(view, bitmap, param, canvas);
        }
        return AppImageAction.updateBlurBitmap(view, bitmap, param, canvas);
    }

    private Bitmap handleShrinkHeightBlur(View view, Bitmap bitmap, CanvasDrawParams param, Canvas canvas) {
        float ratio;
        if (param.rectF == null || !(view instanceof ImageView)) {
            DebugConfig.debugImages("handleShrinkHeightBlur null-rectF or non-ImageView rectF=" + param.rectF + ", view=" + view);
            return AppImageAction.updateBlurBitmap(view, bitmap, param, canvas);
        }
        float[] matrix = new float[9];
        canvas.getMatrix().getValues(matrix);
        float curWidthRatio = matrix[0];
        float curHeightRatio = matrix[4];
        float widthRatio = (view.getWidth() * 1.0f) / bitmap.getWidth();
        float heightRatio = (view.getHeight() * 1.0f) / bitmap.getHeight();
        ImageView imageView = (ImageView) view;
        if (isBitmapFilledView(view, bitmap)) {
            ratio = 1.0f;
        } else {
            ratio = Math.max(heightRatio, widthRatio / curWidthRatio);
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("updateBlurBitmapParams widthRatio=" + widthRatio + ", curWidthRatio=" + curWidthRatio + ", ratio=" + ratio + ", bwidth=" + bitmap.getWidth() + ", bheight=" + bitmap.getHeight() + ", rectF=" + param.rectF + ", view=" + view + ", scaleType=" + imageView.getScaleType() + " curHeightRatio:" + curHeightRatio + " VHeight:" + view.getHeight());
        }
        Bitmap retBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * ratio), Math.round(bitmap.getHeight() * ratio), true);
        param.rectF = new RectF(0.0f, 0.0f, retBitmap.getWidth(), retBitmap.getHeight());
        if (imageView.getScaleType() == ImageView.ScaleType.FIT_CENTER) {
            int left = (-(view.getWidth() - bitmap.getWidth())) / 2;
            int top = (view.getHeight() - retBitmap.getHeight()) / 2;
            if (Math.abs(ratio - 1.0f) < 1.0E-6d) {
                left = 0;
                top = 0;
            }
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("updateBlurBitmapParams, left = " + left + ", top = " + top + ", view.getWidth = " + view.getWidth() + ", bitmap.getWidth = " + bitmap.getWidth() + ", view.getHeight = " + view.getHeight() + ", retBitmap.Height = " + retBitmap.getHeight());
            }
            canvas.translate(left, top);
        }
        return AppImageAction.updateBlurBitmap(view, retBitmap, param, canvas);
    }

    private void updateShaderBitmapParams(View view, Canvas canvas, CanvasDrawParams param, Optional<Bitmap> shaderBitmap) throws IllegalAccessException, IllegalArgumentException {
        Bitmap bitmap = updateBitmapParams(view, shaderBitmap.get(), param, canvas);
        if (bitmap != null) {
            Paint paint = new Paint(param.paint);
            BitmapShader shader = AppImageAction.cloneShader((BitmapShader) param.paint.getShader());
            paint.setShader(shader);
            ReflectUtils reflectObj = ReflectUtils.setClass(shader);
            reflectObj.setField("mBitmap");
            reflectObj.set(bitmap);
            param.paint = paint;
            return;
        }
        param.skipDraw = true;
    }

    protected boolean drawUnStretchBackgroundIfNeeded(View view, ViewFlag flag, Canvas canvas, CanvasDrawParams params) {
        if (params.name == null || params.rectF == null) {
            return false;
        }
        RectF rectF = params.rectF;
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("drawUnStretchBackgroundIfNeeded, view = " + view + ", w = " + view.getWidth() + ", h = " + view.getHeight() + ", name=" + params.name + ", rectF=" + (rectF != null ? rectF : ""));
        }
        if (!params.name.startsWith("drawBitmap") || rectF.width() >= view.getWidth() || rectF.height() != view.getHeight()) {
            return false;
        }
        float[] arr = new float[9];
        canvas.getMatrix().getValues(arr);
        canvas.translate(-arr[2], 0.0f);
        canvas.scale(AdaptiveUiManager.getInstance().getFoldableDeviceWidthRatio(), 1.0f);
        return true;
    }

    protected void drawRoundRectShaderBitmap(View view, Canvas canvas, CanvasDrawParams param, CanvasDrawParams pm, Optional<Bitmap> shaderBitmap) throws IllegalAccessException, IllegalArgumentException {
        pm.left = param.left;
        pm.right = param.right;
        pm.cx = param.cx;
        pm.cy = param.cy;
        pm.paint = param.paint;
        updateShaderBitmapParams(view, canvas, pm, shaderBitmap);
    }

    protected void drawPathShaderBitmap(View view, Canvas canvas, CanvasDrawParams param, CanvasDrawParams pm, Optional<Bitmap> shaderBitmap) throws IllegalAccessException, IllegalArgumentException {
        pm.paint = param.paint;
        pm.path = param.path;
        updateShaderBitmapParams(view, canvas, pm, shaderBitmap);
    }
}
