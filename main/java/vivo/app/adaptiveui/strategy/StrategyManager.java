package vivo.app.adaptiveui.strategy;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.handler.HandlerManager;
import vivo.app.adaptiveui.strategy.handler.IdentifierBuilder;
import vivo.app.adaptiveui.strategy.image.processor.BaseImageProcessor;
import vivo.app.adaptiveui.utils.AdaptiveConstant;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class StrategyManager {
    private static final BaseImageProcessor sImageProcessor = new BaseImageProcessor();

    public static int[] processBeforeMeasure(View view, int widthMeasureSpec, int heightMeasureSpec) throws Resources.NotFoundException {
        int[] measureResult = {widthMeasureSpec, heightMeasureSpec};
        processView(view, AdaptiveConstant.TIME_BEFORE_MEASURE, measureResult);
        return measureResult;
    }

    public static void processAfterMeasure(View view) throws Resources.NotFoundException {
        processView(view, AdaptiveConstant.TIME_AFTER_MEASURE, null);
    }

    public static void processBeforeSetDimension(View view, int[] measuredDimension) throws Resources.NotFoundException {
        processView(view, AdaptiveConstant.TIME_BEFORE_DIMENSION, measuredDimension);
    }

    public static int[] processBeforeLayout(View view, int[] layoutValue) throws Resources.NotFoundException {
        processView(view, AdaptiveConstant.TIME_BEFORE_LAYOUT, layoutValue);
        return layoutValue;
    }

    public static void processBeforeUpdateDisplayList(View view) throws Resources.NotFoundException {
        processView(view, AdaptiveConstant.TIME_BEFORE_UPDATE, null);
    }

    public static CanvasDrawParams processHookCanvas(View view, Canvas canvas, CanvasDrawParams param) {
        if (view != null && canvas != null && param != null && isValid(view)) {
            return HandlerManager.dispatchStrategy(view, AdaptiveConstant.TIME_ON_DRAW, canvas, param, sImageProcessor);
        }
        return param;
    }

    public static void restoreToNormal(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (isValid(view)) {
            HandlerManager.restoreToNormal(view);
        }
    }

    private static boolean isValid(View view) {
        return view != null && view.getVisibility() == 0;
    }

    private static void processView(View view, String time, int[] size) throws Resources.NotFoundException {
        if (view != null && view.getVisibility() == 0) {
            ViewFlag flag = ViewHelper.getViewFlag(view);
            if (time.equals(AdaptiveConstant.TIME_BEFORE_MEASURE) && flag.getId() == null) {
                IdentifierBuilder.buildViewId(view, false);
            }
            if (time.equals(AdaptiveConstant.TIME_BEFORE_LAYOUT) && flag.getId() == null) {
                IdentifierBuilder.buildViewId(view, true);
            }
            if (time.equals(AdaptiveConstant.TIME_BEFORE_UPDATE) && flag.getId() == null) {
                IdentifierBuilder.buildViewId(view, true);
            }
            if (flag.getId() == null) {
                return;
            }
            try {
                if (size != null) {
                    HandlerManager.dispatchStrategy(view, time, size);
                } else {
                    HandlerManager.dispatchStrategy(view, time);
                }
            } catch (Exception e) {
                DebugConfig.debugTraversals("processView error, " + e);
            }
        }
    }
}
