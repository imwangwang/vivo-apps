package android.event;

import android.annotation.UnisocSystemApi;
import android.content.UnisocContext;
import android.event.IUniEventService;
import android.os.RemoteException;
import android.os.ServiceManager;

@UnisocSystemApi
/* loaded from: classes.dex */
public class UniEventService extends UniEventManager {
    private static final String TAG = "UniEventService";
    IUniEventService mService = null;

    @Override // android.event.UniEventManager
    public void reportEvent(UniEvent event) {
        try {
            if (this.mService == null) {
                this.mService = IUniEventService.Stub.asInterface(ServiceManager.getService(UnisocContext.UNISOC_EVENT_SERVICE));
            }
            if (this.mService != null) {
                this.mService.reportEvent(event);
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
