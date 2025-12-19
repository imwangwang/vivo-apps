package android.event;

import android.annotation.UnisocSystemApi;

@UnisocSystemApi
/* loaded from: classes.dex */
public class UniView {
    public static int report(UniEvent event) {
        UniEventManager.getInstance().reportEvent(event.build());
        return 0;
    }
}
