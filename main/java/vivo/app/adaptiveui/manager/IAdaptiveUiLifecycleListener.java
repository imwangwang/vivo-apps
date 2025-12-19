package vivo.app.adaptiveui.manager;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;

/* loaded from: classes5.dex */
public interface IAdaptiveUiLifecycleListener {
    void onActivityConfigurationChanged(Configuration configuration, Context context);

    void onActivityCreate(String str);

    void onActivityDestroy(Activity activity);

    void onActivityPaused(Activity activity);

    void onActivityResume(Activity activity);

    void onAppConfigurationChanged(Configuration configuration);

    void onBindApplication(Context context);
}
