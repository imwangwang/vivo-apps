package vivo.app.adaptiveui.strategy.handler.implement;

import android.view.View;
import java.util.HashMap;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.strategy.handler.AbsHandler;
import vivo.app.adaptiveui.strategy.handler.ConfigParams;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class CustomViewInfoHandler extends AbsHandler {
    @Override // vivo.app.adaptiveui.strategy.handler.AbsHandler
    protected void handleView(View view, AdaptiveViewStrategy strategy, int[] size) {
        super.handleView(view, strategy, size);
        HashMap<String, String> curViewMap = new HashMap<>();
        HashMap<View, String> curKeyViewMap = new HashMap<>();
        for (ConfigParams configParams : this.mParams) {
            String key = configParams.param1;
            String value = configParams.param2;
            curViewMap.put(key, value);
            curKeyViewMap.put(view, value);
            ActivityConfig activityConfig = AdaptiveUiManager.getInstance().getActivityConfig(ViewHelper.getActivityName(view));
            activityConfig.addCustomInfoByView(view, curViewMap);
            activityConfig.addCustomKeyInfoByKey(key, curKeyViewMap);
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugTraversals("CustomViewInfoHandler, view = " + view + ", id = " + ViewHelper.getViewFlag(view).getId() + ", value = " + value + ", key = " + key);
            }
        }
    }
}
