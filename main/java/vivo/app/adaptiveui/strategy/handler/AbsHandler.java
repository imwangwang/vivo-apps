package vivo.app.adaptiveui.strategy.handler;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.image.processor.BaseImageProcessor;

/* loaded from: classes5.dex */
public abstract class AbsHandler {
    protected static final int DEFAULT_VALUE_0 = 0;
    protected static final int DEFAULT_VALUE_1 = 1;
    protected static final String SEPARATOR_COMMA = ",";
    protected static final String SEPARATOR_LINE = "\\|";
    protected List<ConfigParams> mParams = new ArrayList();

    protected void parseParams(AdaptiveViewStrategy strategy) {
        this.mParams.clear();
        String rawParam = strategy.getParam();
        if (rawParam == null || TextUtils.isEmpty(rawParam)) {
            return;
        }
        String[] multiParams = rawParam.split(",");
        for (String multiParam : multiParams) {
            String[] params = multiParam.trim().split(SEPARATOR_LINE);
            String param1 = ConfigParams.NO_PARAM;
            String param2 = ConfigParams.NO_PARAM;
            if (params.length > 0) {
                param1 = params[0].trim();
                if (params.length > 1) {
                    param2 = params[1].trim();
                }
            }
            this.mParams.add(new ConfigParams(param1, param2));
        }
    }

    protected void handleView(View view, AdaptiveViewStrategy strategy, int[] size) {
        parseParams(strategy);
    }

    protected CanvasDrawParams handleImage(View view, Canvas canvas, AdaptiveViewStrategy strategy, CanvasDrawParams params, BaseImageProcessor processor) {
        return null;
    }
}
