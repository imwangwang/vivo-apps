package com.android.internal.widget.floatingtoolbar;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.IVigourTierConfig;
import android.widget.PopupWindow;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import java.util.List;

/* loaded from: classes5.dex */
public interface FloatingToolbarPopup {
    void dismiss();

    void hide();

    boolean isHidden();

    boolean isShowing();

    boolean setOutsideTouchable(boolean z, PopupWindow.OnDismissListener onDismissListener);

    void setSuggestedWidth(int i);

    void setWidthChanged(boolean z);

    void show(List<MenuItem> list, MenuItem.OnMenuItemClickListener onMenuItemClickListener, Rect rect);

    static FloatingToolbarPopup createInstance(Context context, View parent) {
        return createVivoInstance(context, parent);
    }

    static FloatingToolbarPopup createVivoInstance(Context context, View parent) {
        FloatingToolbarPopup ftp = null;
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (!IVigourTierConfig.VOS && vivoSystemFrameworkFactory != null) {
            ftp = vivoSystemFrameworkFactory.createVivoLocalFloatingToolbarPopup(context, parent);
        }
        VLog.d("FloatingToolbarPopup", "FloatingToolbarPopup " + ftp);
        return ftp != null ? ftp : new LocalFloatingToolbarPopup(context, parent);
    }
}
