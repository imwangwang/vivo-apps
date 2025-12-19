package vivo.app.adaptiveui.strategy.handler.implement;

import android.view.View;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.strategy.handler.AbsHandler;
import vivo.app.adaptiveui.strategy.handler.ConfigParams;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class NightModeHandler extends AbsHandler {
    @Override // vivo.app.adaptiveui.strategy.handler.AbsHandler
    protected void handleView(View view, AdaptiveViewStrategy strategy, int[] size) throws NumberFormatException {
        super.handleView(view, strategy, size);
        for (ConfigParams configParams : this.mParams) {
            String nightMode = configParams.param1;
            int mode = Integer.parseInt(nightMode);
            view.setNightMode(mode);
            if (DebugConfig.ENABLE_LOG) {
                DebugConfig.debugTraversals("NightModeHandler, view = " + view + ", id = " + ViewHelper.getViewFlag(view).getId() + ", mode = " + mode);
            }
        }
    }
}
