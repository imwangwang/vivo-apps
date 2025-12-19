package android.event;

import android.annotation.UnisocSystemApi;
import android.util.UniFrameworkComponentFactory;

@UnisocSystemApi
/* loaded from: classes.dex */
public class UniEventManager {
    private static String TAG = "UniEventManager";
    static UniEventManager sUniEventManager = null;
    static UniFrameworkComponentFactory uniFrameworkComponentFactory = null;

    public static UniEventManager getInstance() {
        if (sUniEventManager == null || uniFrameworkComponentFactory == null) {
            uniFrameworkComponentFactory = UniFrameworkComponentFactory.getInstance();
            sUniEventManager = uniFrameworkComponentFactory != null ? uniFrameworkComponentFactory.makeUniEventManager() : new UniEventManager();
        }
        return sUniEventManager;
    }

    public void reportEvent(UniEvent event) {
    }
}
