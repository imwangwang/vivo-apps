package vivo.app.adaptiveui.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.strategy.ImageFlag;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.image.action.BitmapIdentifier;

/* loaded from: classes5.dex */
public class Utils {
    private static final float ICON_IMAGE_COND_STRETCH_RATIO = 0.8f;
    private static final float ICON_IMAGE_STRETCH_RATIO = 0.57f;
    private static final float ICON_IMAGE_WIDTH_FACTOR = 0.25f;
    private static final float ICON_PARAM_MIN_RATIO_LANDSCAPE = 2.5f;
    private static final int SELF_STRETCH_PROPER_OFFSET = 3;
    private static final float TITLE_IMAGE_HEIGHT_FACTOR = 0.058f;
    private static final float TITLE_IMAGE_WIDTH_FACTOR = 0.33f;

    public static BitmapIdentifier getBitmapIdentifier(View view, Bitmap bitmap) {
        if (view == null || bitmap == null) {
            return null;
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && ViewHelper.isViewPager((View) parent)) {
            view = (View) parent;
        }
        return BitmapIdentifier.obtain(view, bitmap);
    }

    public static boolean isIconImage(float width, float height) {
        if (height <= 0.0f || width <= 0.0f) {
            return false;
        }
        if (height >= getCompressHeightPixel() * TITLE_IMAGE_HEIGHT_FACTOR || width >= getCompressWidthPixel() * TITLE_IMAGE_WIDTH_FACTOR) {
            return ((width >= height && width / height <= 2.5f) || (height >= width && height / width < 2.0f)) && width <= ((float) getCompressWidthPixel()) * 0.25f;
        }
        return true;
    }

    public static boolean shouldBlurBitmap(View view, Bitmap bitmap, CanvasDrawParams params, Canvas canvas) {
        if (view == null || bitmap == null || view.getWidth() == 0 || view.getHeight() == 0 || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return false;
        }
        ImageFlag imgFlag = (ImageFlag) ViewHelper.getViewFlag(view);
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("shouldBlurBitmap~~~, view = " + view + ", vWidth = " + view.getWidth() + ", vHeight = " + view.getHeight() + ", bWidth = " + bitmap.getWidth() + ", bHeight = " + bitmap.getHeight() + ", param.rect = " + params.rectF + ",flag.hasNeedBlurFlag()" + ((int) imgFlag.getBlurFlag()));
        }
        if (isIconParams(params, canvas)) {
            return false;
        }
        if (imgFlag.getBlurFlag() != 0) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("shouldBlurBitmap~~~return-true");
            }
            return true;
        }
        if (Math.abs((view.getWidth() / view.getHeight()) - (bitmap.getWidth() / bitmap.getHeight())) <= 0.2f) {
            return false;
        }
        if (view.getBackground() != null && !(view.getBackground() instanceof ColorDrawable) && view.getWidth() < getDisplayWidthPixel()) {
            return false;
        }
        float[] matrix = new float[9];
        canvas.getMatrix().getValues(matrix);
        float scaleX = matrix[0];
        float scaleY = matrix[4];
        float rectWidth = bitmap.getWidth();
        float rectHeight = bitmap.getHeight();
        if (params.rectF != null) {
            rectHeight = params.rectF.height();
            rectWidth = params.rectF.width();
        }
        if (rectWidth * scaleX > canvas.getWidth() + 3 || rectHeight * scaleY > canvas.getHeight() + 3) {
            return true;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("shouldBlurBitmap&&&&, view = " + view + ", rectWidth = " + rectWidth + ", rectHeight = " + rectHeight + ", canvas.getWidth() = " + canvas.getWidth() + ", canvas.getHeight() = " + canvas.getHeight() + ", param.rect = " + params.rectF + ",scaleX:" + scaleX + ",scaleY" + scaleY);
        }
        return false;
    }

    private static boolean isIconParams(CanvasDrawParams params, Canvas canvas) {
        RectF rectF = params.rectF;
        float[] arr = new float[9];
        canvas.getMatrix().getValues(arr);
        return rectF != null && isIconImage(rectF.width() * arr[0], rectF.height() * arr[4]);
    }

    private static int getCompressWidthPixel() {
        return AdaptiveUiManager.getInstance().getCompressWidthPixel();
    }

    private static int getCompressHeightPixel() {
        return AdaptiveUiManager.getInstance().getCompressHeightPixel();
    }

    private static int getDisplayWidthPixel() {
        return AdaptiveUiManager.getInstance().getDisplayWidthPixel();
    }
}
