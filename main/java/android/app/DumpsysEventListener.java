package android.app;

import android.annotation.UnisocSystemApi;
import android.app.IDumpsysEventListener;
import android.os.RemoteException;

@UnisocSystemApi
/* loaded from: classes.dex */
public abstract class DumpsysEventListener extends IDumpsysEventListener.Stub {
    @Override // android.app.IDumpsysEventListener
    public void onDumpsysEventNotified(int flag) throws RemoteException {
    }
}
