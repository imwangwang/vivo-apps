package vivo.app.adaptiveui.strategy.handler.implement;

import android.graphics.Canvas;
import android.view.View;
import android.widget.ImageView;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.strategy.ImageFlag;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.handler.AbsHandler;
import vivo.app.adaptiveui.strategy.image.processor.BaseImageProcessor;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class BlurHandler extends AbsHandler {
    @Override // vivo.app.adaptiveui.strategy.handler.AbsHandler
    protected CanvasDrawParams handleImage(View view, Canvas canvas, AdaptiveViewStrategy strategy, CanvasDrawParams params, BaseImageProcessor processor) {
        if (!(view instanceof ImageView)) {
            return params;
        }
        ((ImageFlag) ViewHelper.getViewFlag(view)).setBlurFlag(Byte.parseByte(strategy.getParam()));
        CanvasDrawParams pm = processor.maybeBlurImage(view, canvas, params);
        return pm != null ? pm : params;
    }
}
