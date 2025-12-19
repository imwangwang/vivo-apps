package vivo.app.adaptiveui.strategy.handler;

import android.graphics.Canvas;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.DeviceConfig;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.strategy.PluginInvoker;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.strategy.canvas.CanvasDrawParams;
import vivo.app.adaptiveui.strategy.handler.implement.BlurHandler;
import vivo.app.adaptiveui.strategy.handler.implement.CustomViewInfoHandler;
import vivo.app.adaptiveui.strategy.handler.implement.NightModeHandler;
import vivo.app.adaptiveui.strategy.image.processor.BaseImageProcessor;
import vivo.app.adaptiveui.strategy.scene.SceneManager;
import vivo.app.adaptiveui.utils.AdaptiveConstant;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class HandlerManager {
    private static final int DEFAULT_VALUE_0 = 0;
    private static final String OPTION_CHILDREN_MAX_COUNT = "MaxC";
    private static final String OPTION_CHILDREN_MIN_COUNT = "MinC";
    private static final String OPTION_CHILDREN_NAME = "CN";
    private static final String OPTION_CONTAINS_PARENT_NAME = "CPN";
    private static final String OPTION_DESCENDANT_NAME = "DN";
    private static final String OPTION_FOLD_EXTERNAL = "FE";
    private static final String OPTION_FOLD_INNER = "FI";
    private static final String OPTION_FOLD_WINDOWMODE = "WM";
    private static final String OPTION_INDEX_OF_CHILD = "IOC";
    private static final String OPTION_LAST_VIEW_NAME = "LV";
    private static final String OPTION_MAX_DESCENDANT_LENGTH = "MaxDL";
    private static final String OPTION_MAX_HEIGHT = "MaxH";
    private static final String OPTION_MAX_LOCATION_SCREEN_X = "MaxLX";
    private static final String OPTION_MAX_PARENT_HEIGHT = "MaxPH";
    private static final String OPTION_MAX_PARENT_WIDTH = "MaxPW";
    private static final String OPTION_MAX_TEXT_SIZE = "MaxTS";
    private static final String OPTION_MAX_WIDTH = "MaxW";
    private static final String OPTION_MIN_DESCENDANT_LENGTH = "MinDL";
    private static final String OPTION_MIN_HEIGHT = "MinH";
    private static final String OPTION_MIN_LOCATION_SCREEN_Y = "MinLY";
    private static final String OPTION_MIN_PARENT_HEIGHT = "MinPH";
    private static final String OPTION_MIN_PARENT_WIDTH = "MinPW";
    private static final String OPTION_MIN_TEXT_SIZE = "MinTS";
    private static final String OPTION_MIN_WIDTH = "MinW";
    private static final String OPTION_NEXT_VIEW_NAME = "NV";
    private static final String OPTION_NOT_CONTAINS_PARENT_NAME = "NCPN";
    private static final String OPTION_PARENT_CONTAINS__NAME = "PCN";
    private static final String OPTION_WIDTH_EQUAL_HEIGHT = "WEH";
    private static final String OPTION_WIDTH_HEIGHT_MAX_RADIO = "MaxWHR";
    private static final String OPTION_WIDTH_HEIGHT_MIN_RADIO = "MinWHR";
    private static DeviceConfig mCurDeviceConfig;
    public static final ArrayMap<String, AbsHandler> sLocalHandlers = new ArrayMap<>();
    private static final WeakHashMap<View, List<AdaptiveViewStrategy>> mTargetMap = new WeakHashMap<>();

    static {
        sLocalHandlers.put(AdaptiveConstant.STRATEGY_BLUR, new BlurHandler());
        sLocalHandlers.put(AdaptiveConstant.STRATEGY_NIGHTMODE, new NightModeHandler());
        sLocalHandlers.put(AdaptiveConstant.STRATEGY_CUSTOM_INFO, new CustomViewInfoHandler());
    }

    public static void dispatchStrategy(View view, String time) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        dispatchStrategy(view, time, null);
    }

    public static void dispatchStrategy(View view, String time, int[] size) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!ViewHelper.getViewFlag(view).isCheckNotMatched()) {
            if (mTargetMap.containsKey(view)) {
                dispatchMatchedView(view, time, size);
            } else {
                updateStrategyContainer(view);
                if (mTargetMap.containsKey(view)) {
                    dispatchMatchedView(view, time, size);
                }
            }
        }
        dispatchRecyclerItem(view, time, size);
    }

    private static void dispatchMatchedView(View view, String time, int[] size) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List<AdaptiveViewStrategy> currentList = mTargetMap.get(view);
        if (currentList != null && !currentList.isEmpty()) {
            for (AdaptiveViewStrategy strategy : currentList) {
                if (time.equals(strategy.getTime()) && validateOptionName(view, strategy.getOptional())) {
                    ViewFlag flag = ViewHelper.getViewFlag(view);
                    AdaptiveUiManager.getInstance().markCurrentView(view, flag.getId());
                    if (DebugConfig.ENABLE_LOG) {
                        DebugConfig.printConfig("beginDispatchMatchedView-ID:" + flag.getId() + ",strategyType:" + strategy.getType() + ",param:" + strategy.getParam() + ",time:" + time + ",curScene:" + strategy.getScene());
                    }
                    if (sLocalHandlers.containsKey(strategy.getType())) {
                        AbsHandler handler = sLocalHandlers.get(strategy.getType());
                        if (handler != null) {
                            handler.handleView(view, strategy, size);
                        }
                    } else {
                        if (AdaptiveConstant.STRATEGY_RECYCLER.equals(strategy.getType())) {
                            flag.setChangeRecycler(true);
                        }
                        flag.setChangeProperty(true);
                        flag.setCurScene(strategy.getScene());
                        PluginInvoker.invoke(view, null, strategy.getType(), strategy.getParam(), time, size);
                    }
                }
            }
        }
    }

    public static CanvasDrawParams dispatchStrategy(View view, String time, Canvas canvas, CanvasDrawParams params, BaseImageProcessor processor) {
        if (!ViewHelper.getViewFlag(view).isCheckNotMatched()) {
            if (mTargetMap.containsKey(view)) {
                return dispatchMatchedCanvas(view, time, canvas, params, processor);
            }
            updateStrategyContainer(view);
            if (mTargetMap.containsKey(view)) {
                return dispatchMatchedCanvas(view, time, canvas, params, processor);
            }
            return null;
        }
        return null;
    }

    private static CanvasDrawParams dispatchMatchedCanvas(View view, String time, Canvas canvas, CanvasDrawParams params, BaseImageProcessor processor) {
        AbsHandler handler;
        List<AdaptiveViewStrategy> currentList = mTargetMap.get(view);
        if (currentList != null && !currentList.isEmpty()) {
            for (AdaptiveViewStrategy strategy : currentList) {
                if (time.equals(strategy.getTime()) && validateOptionName(view, strategy.getOptional())) {
                    ViewFlag flag = ViewHelper.getViewFlag(view);
                    AdaptiveUiManager.getInstance().markCurrentView(view, flag.getId());
                    if (sLocalHandlers.containsKey(strategy.getType()) && (handler = sLocalHandlers.get(strategy.getType())) != null) {
                        return handler.handleImage(view, canvas, strategy, params, processor);
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void clearTargetMap() {
        mTargetMap.clear();
    }

    public static void restoreToNormal(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ViewFlag flag = ViewHelper.getViewFlag(view);
        if (SceneManager.validateCurViewShouldRestore(flag)) {
            PluginInvoker.invoke(view, null, AdaptiveConstant.STRATEGY_RESTORE, null, null, null);
            flag.setChangeProperty(false);
        }
    }

    private static void restoreIfOptionInvalid(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ViewFlag flag = ViewHelper.getViewFlag(view);
        if (flag.isChangeProperty()) {
            PluginInvoker.invoke(view, null, AdaptiveConstant.STRATEGY_RESTORE, null, null, null);
            flag.setChangeProperty(false);
        }
    }

    private static void dispatchRecyclerItem(View view, String time, int[] size) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup parent = (ViewGroup) view.getParent();
            if (ViewHelper.getViewFlag((View) parent).isChangeRecycler()) {
                PluginInvoker.invoke(view, null, AdaptiveConstant.STRATEGY_RECYCLER, "ITEMPROCESS", time, size);
            }
        }
    }

    private static boolean shouldShutdown(AdaptiveViewStrategy strategy) {
        return SceneManager.shouldShutdown() && AdaptiveConstant.ADAPTIVEUI_SCENE_STR.equals(strategy.getScene());
    }

    private static void updateStrategyContainer(View view) {
        ViewFlag flag = ViewHelper.getViewFlag(view);
        List<AdaptiveViewStrategy> strategyList = AdaptiveUiManager.getInstance().getActivityConfig(ViewHelper.getActivityName(view), flag.getId());
        if (strategyList != null && !strategyList.isEmpty()) {
            List<AdaptiveViewStrategy> currentList = new ArrayList<>();
            for (AdaptiveViewStrategy strategy : strategyList) {
                if (!shouldShutdown(strategy) && validateScene(strategy.getScene())) {
                    currentList.add(strategy);
                }
            }
            if (!currentList.isEmpty()) {
                mTargetMap.put(view, currentList);
                return;
            }
            return;
        }
        if (!DebugConfig.ENABLE_DEBUG) {
            flag.setCheckNotMatched(true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean validateOptionName(android.view.View r14, java.lang.String r15) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.adaptiveui.strategy.handler.HandlerManager.validateOptionName(android.view.View, java.lang.String):boolean");
    }

    private static boolean validateDescendants(ViewGroup parent, String childName) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            View view = parent.getChildAt(i);
            if (view.toString().contains(childName)) {
                return true;
            }
            if ((view instanceof ViewGroup) && validateDescendants((ViewGroup) view, childName)) {
                return true;
            }
        }
        return false;
    }

    private static int getDescendantLength(View view) {
        int length = 1;
        View target = view;
        while ((target instanceof ViewGroup) && ((ViewGroup) target).getChildCount() > 0) {
            target = ((ViewGroup) target).getChildAt(0);
            length++;
        }
        return length;
    }

    private static boolean validateScene(String sceneName) {
        return SceneManager.shouldWorkInCurrentScene(sceneName);
    }

    private static ViewGroup getTargetParent(View view, int deepLength) {
        ViewParent parent = view.getParent();
        int level = 1;
        while (parent != null && level < deepLength) {
            parent = parent.getParent();
            if (parent instanceof ViewGroup) {
                level++;
            } else {
                parent = null;
            }
        }
        return (ViewGroup) parent;
    }

    public static void setDeviceConfig(DeviceConfig deviceConfig) {
        mCurDeviceConfig = deviceConfig;
    }
}
