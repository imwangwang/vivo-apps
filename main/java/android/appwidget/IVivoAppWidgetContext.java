package android.appwidget;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.Set;

/* loaded from: classes.dex */
public interface IVivoAppWidgetContext {
    void addCustomViewApp(String str);

    void addUpgradeApp(String str);

    boolean isCustomContextWidget(String str);

    boolean isUpgradeApp(String str);

    Context newWidgetContext(Context context, ApplicationInfo applicationInfo);

    void removeCustomViewApp(String str);

    void removeUpgradeApp(String str);

    default void onUpdateVivoWidgetCustomerWhiteList(Set<String> customerWhiteList, boolean addOrRemove) {
    }

    default void onUpdateVivoWidgetCustomerUpgradeWhiteList(Set<String> customerUpgradeWhiteList, boolean addOrRemove) {
    }
}
