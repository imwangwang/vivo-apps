package vivo.app.adaptiveui.strategy.image.action;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.strategy.ImageFlag;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.image.processor.BaseImageProcessor;
import vivo.app.adaptiveui.utils.ReflectUtils;
import vivo.app.adaptiveui.utils.Utils;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public final class AppImageAction {
    private static final int MAX_STRETCH_BITMAP_CACHE_NUM = 16;
    private static final Map<BitmapIdentifier, Bitmap> STRETCH_BITMAP_CACHE = new LinkedHashMap<BitmapIdentifier, Bitmap>() { // from class: vivo.app.adaptiveui.strategy.image.action.AppImageAction.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<BitmapIdentifier, Bitmap> entry) {
            return size() >= 16;
        }
    };
    private static final Object STRETCH_BITMAP_LOCK = new Object();
    private static ExecutorService STRETCH_THREAD_POOL = new ThreadPoolExecutor(15, 15, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(15));

    /* JADX INFO: Access modifiers changed from: private */
    static class StretchBitmapRunnable implements Runnable {
        private Bitmap mBitmap;
        private BitmapIdentifier mIdentifier;
        private CanvasDrawParams mParam;
        private float mRatio;
        private View mView;

        public StretchBitmapRunnable(Bitmap bitmap, View view, float ratio, BitmapIdentifier identifier, CanvasDrawParams param) {
            this.mBitmap = bitmap;
            this.mView = view;
            this.mIdentifier = identifier;
            this.mRatio = ratio;
            this.mParam = param;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("blurBitmap, mIdentifier:" + this.mIdentifier);
            }
            Bitmap backgroundBitmap = AppImageAction.createStretchBitmap(this.mBitmap, this.mBitmap.getHeight(), this.mBitmap.getWidth());
            Bitmap blurBitmap = AppImageAction.mergeStretchBitmap(this.mView, this.mBitmap, backgroundBitmap, this.mParam);
            synchronized (AppImageAction.STRETCH_BITMAP_LOCK) {
                if (blurBitmap != null) {
                    AppImageAction.STRETCH_BITMAP_CACHE.put(this.mIdentifier, blurBitmap);
                    ((ImageFlag) ViewHelper.getViewFlag(this.mView)).setBitmapIdentifier(this.mIdentifier);
                } else {
                    AppImageAction.STRETCH_BITMAP_CACHE.remove(this.mIdentifier);
                    ((ImageFlag) ViewHelper.getViewFlag(this.mView)).setBitmapIdentifier(null);
                }
            }
            this.mView.post(new Runnable() { // from class: vivo.app.adaptiveui.strategy.image.action.AppImageAction$StretchBitmapRunnable$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$run$0();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            if (this.mView.isShown()) {
                this.mView.lambda$onDrawScrollBars$5();
            }
        }
    }

    public static void drawStretchBitmap(View view, Bitmap bitmap, Canvas canvas, BitmapIdentifier key, ViewFlag viewFlag, CanvasDrawParams param) {
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("drawStretchBitmap, view = " + view + ", viewWidth = " + view.getWidth() + ", viewHeight = " + view.getHeight() + ", bitmap = " + bitmap + ", key = " + key);
        }
        try {
            STRETCH_THREAD_POOL.submit(new StretchBitmapRunnable(bitmap, view, 0.0f, key, param));
        } catch (RejectedExecutionException e) {
            DebugConfig.printImages("subject stretch Task fail : " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap mergeStretchBitmap(View view, Bitmap conBitmap, Bitmap bgBitmap, CanvasDrawParams param) {
        ImageFlag imgFlag = (ImageFlag) ViewHelper.getViewFlag(view);
        int foldWidth = conBitmap.getWidth();
        int foldHeight = conBitmap.getHeight();
        int compWidth = (int) (AdaptiveUiManager.getInstance().getFoldableCompressionRatio() * foldWidth);
        int compHeight = (int) (AdaptiveUiManager.getInstance().getFoldableCompressionRatio() * foldHeight);
        if (imgFlag.getBlurFlag() == 4) {
            compHeight = conBitmap.getHeight();
        }
        int width = bgBitmap.getWidth();
        int height = bgBitmap.getHeight();
        Bitmap copy = bgBitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(copy);
        Paint paint = new Paint(1);
        int viewWidth = view.getWidth();
        int viewHeight = view.getHeight();
        int offset = (foldWidth - compWidth) / 2;
        int voffset = (foldHeight - compHeight) / 2;
        if (view.getMeasuredHeight() != view.getHeight() && imgFlag.getBlurFlag() == 2) {
            voffset = (view.getMeasuredHeight() - compHeight) / 2;
        }
        if (imgFlag.getBlurFlag() == 5) {
            voffset = 0;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("mergeStretchBitmap,view:" + view + ",viewId," + imgFlag.getName() + ", foldWidth = " + foldWidth + ", foldHeight = " + foldHeight + ", compWidth = " + compWidth + ", compHeight = " + compHeight + ", width = " + width + ", height = " + height + ", viewWidth = " + viewWidth + ", viewHeight = " + viewHeight + ", offset = " + offset + ", voffset = " + voffset);
        }
        canvas.drawBitmap(conBitmap, new Rect(0, 0, foldWidth, foldHeight), new Rect(offset, voffset, offset + compWidth, voffset + compHeight), paint);
        return copy;
    }

    private static Optional<BitmapIdentifier> findSameBitmap(BitmapIdentifier key) {
        synchronized (STRETCH_BITMAP_LOCK) {
            if (STRETCH_BITMAP_CACHE.containsKey(key)) {
                return Optional.of(key);
            }
            return Optional.empty();
        }
    }

    public static Bitmap getBitmap(BitmapIdentifier key) {
        Bitmap bitmap;
        synchronized (STRETCH_BITMAP_LOCK) {
            bitmap = STRETCH_BITMAP_CACHE.get(key);
        }
        return bitmap;
    }

    public static Bitmap updateBlurBitmap(View view, Bitmap bitmap, CanvasDrawParams param, Canvas canvas) {
        Bitmap updateBitmap;
        Bitmap updateBitmap2;
        Bitmap updateBitmap3;
        ImageFlag viewFlag = (ImageFlag) ViewHelper.getViewFlag(view);
        BitmapIdentifier bitmapKey = Utils.getBitmapIdentifier(view, bitmap);
        Optional<BitmapIdentifier> sameKey = findSameBitmap(bitmapKey);
        if (sameKey.isPresent()) {
            synchronized (STRETCH_BITMAP_LOCK) {
                updateBitmap3 = STRETCH_BITMAP_CACHE.get(sameKey.get());
                if (updateBitmap3 == null) {
                    updateBitmap3 = STRETCH_BITMAP_CACHE.get(viewFlag.getBitmapIdentifier());
                }
            }
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("updateStretchBitmap, sameKey = " + sameKey + ", blurBitmap = " + updateBitmap3);
            }
            if (updateBitmap3 == null && !sameKey.get().getViewId().equals(BitmapIdentifier.obtainViewIdentifyCode(view))) {
                view.lambda$onDrawScrollBars$5();
            }
        } else {
            if (viewFlag.getBitmapIdentifier() == null) {
                param.skipDraw = true;
                Paint paint = new Paint(1);
                if (param.rectF != null) {
                    canvas.drawRect(param.rectF, paint);
                }
                updateBitmap2 = null;
            } else {
                synchronized (STRETCH_BITMAP_LOCK) {
                    updateBitmap = STRETCH_BITMAP_CACHE.get(viewFlag.getBitmapIdentifier());
                }
                updateBitmap2 = updateBitmap;
            }
            synchronized (STRETCH_BITMAP_LOCK) {
                STRETCH_BITMAP_CACHE.put(bitmapKey, null);
            }
            drawStretchBitmap(view, bitmap, canvas, bitmapKey, viewFlag, param);
            updateBitmap3 = updateBitmap2;
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("updateStretchBitmap, blurBitmap999 = " + updateBitmap3);
        }
        return updateBitmap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap createStretchBitmap(Bitmap bitmap, int height, int width) {
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bgBitmap = createSampleBackground(bitmap, width, height);
        if (bgBitmap == null) {
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugImages("getSampleBackgroundBitmap null");
            }
            return bitmap.copy(config, false);
        }
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("bgBitmap = " + bgBitmap + ", bgWidth = " + bgBitmap.getWidth() + ", bgHeight = " + bgBitmap.getHeight());
        }
        return bgBitmap;
    }

    private static Bitmap createSampleBackground(Bitmap bitmap, int width, int height) {
        int sWidth;
        int sHeight;
        Bitmap.Config config = bitmap.getConfig();
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugImages("getSampleBackgroundBitmap, BitmapConfig = " + config);
        }
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_8888) {
            int sWidth2 = bitmap.getWidth();
            int sHeight2 = bitmap.getHeight();
            if (config == Bitmap.Config.RGB_565) {
                sWidth = Math.min(150, sWidth2);
                sHeight = Math.min(150, sHeight2);
            } else {
                sWidth = Math.min(50, sWidth2);
                sHeight = Math.min(50, sHeight2);
            }
            Bitmap scaleBitmap = Bitmap.createScaledBitmap(bitmap, sWidth, sHeight, true);
            if (!BaseImageProcessor.isDistortionWithStretch(scaleBitmap) && BaseImageProcessor.blurBitmapBackground(scaleBitmap) > 0) {
                return Bitmap.createScaledBitmap(scaleBitmap, width, height, true);
            }
        }
        return null;
    }

    public static Optional<Bitmap> getShaderBitmap(CanvasDrawParams param) {
        if (param.paint == null) {
            return Optional.empty();
        }
        Shader shader = param.paint.getShader();
        return getShaderBitmap(shader);
    }

    public static Optional<Bitmap> getShaderBitmap(Shader shader) {
        if (!(shader instanceof BitmapShader)) {
            return Optional.empty();
        }
        ReflectUtils reflectObj = ReflectUtils.setClass((BitmapShader) shader);
        reflectObj.setField("mBitmap");
        Bitmap bitmap = (Bitmap) reflectObj.get();
        return (bitmap == null || bitmap.getConfig() == Bitmap.Config.HARDWARE) ? Optional.empty() : Optional.of(bitmap);
    }

    private static Shader.TileMode obtainShaderMode(int mode) {
        return mode == 1 ? Shader.TileMode.REPEAT : mode == 2 ? Shader.TileMode.MIRROR : Shader.TileMode.CLAMP;
    }

    public static BitmapShader cloneShader(BitmapShader shader) {
        ReflectUtils reflectObj = ReflectUtils.setClass(shader);
        reflectObj.setField("mTileX");
        Shader.TileMode tileX = obtainShaderMode(((Integer) reflectObj.get()).intValue());
        reflectObj.setField("mTileY");
        Shader.TileMode tileY = obtainShaderMode(((Integer) reflectObj.get()).intValue());
        reflectObj.setField("mBitmap");
        Bitmap bitmap = (Bitmap) reflectObj.get();
        BitmapShader retShader = new BitmapShader(bitmap, tileX, tileY);
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        retShader.setLocalMatrix(matrix);
        return retShader;
    }
}
