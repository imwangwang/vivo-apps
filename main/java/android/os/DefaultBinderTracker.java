package android.os;

import android.os.Binder;

/* loaded from: classes3.dex */
public class DefaultBinderTracker implements Binder.ProxyTransactListener {
    private static final DefaultBinderTracker INSTANCE = new DefaultBinderTracker();

    DefaultBinderTracker() {
    }

    public static DefaultBinderTracker getInstance() {
        return INSTANCE;
    }

    public boolean isUniBinderTrackerEnabled() {
        return false;
    }

    @Override // android.os.Binder.ProxyTransactListener
    public Object onTransactStarted(IBinder binder, int transactionCode) {
        return null;
    }

    @Override // android.os.Binder.ProxyTransactListener
    public void onTransactEnded(Object session) {
    }
}
