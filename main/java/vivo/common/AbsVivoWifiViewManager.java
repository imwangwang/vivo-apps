package vivo.common;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes5.dex */
public abstract class AbsVivoWifiViewManager {
    public abstract void init(Context context);

    public abstract void onActivityPause(String str);

    public abstract void onActivityResume(Activity activity);
}
