package android.net;

import android.content.Context;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes3.dex */
public class LinkTurboMonitor {
    private static LinkTurboMonitor sInstance;

    public static LinkTurboMonitor getInstance(Context context) {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeLinkTurboMonitor(context);
        }
        return sInstance;
    }

    public void stopLinkTurboMonitor() {
    }

    public void processLinkTurboMonitor() {
    }

    public void processAfterBindSuccess() {
    }

    public void setSlaStatus(boolean enabled) {
    }
}
