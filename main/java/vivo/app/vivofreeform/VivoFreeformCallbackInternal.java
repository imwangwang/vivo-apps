package vivo.app.vivofreeform;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import vivo.app.vivofreeform.IVivoFreeformCallback;

/* loaded from: classes5.dex */
public abstract class VivoFreeformCallbackInternal extends IVivoFreeformCallback.Stub {
    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformMinimized(ComponentName realActivity, int taskId, int userId) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformUnMinimized(int taskId) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void getMaxVivoFreeformNum(int max_num) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformAdded(boolean create, int taskId) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformRemoved(boolean finish, int taskId) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onMovableIconShowOrHideDescriptions(boolean status) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void notifyVivoFreeFormMinimizeStatus(Bundle bundle) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformFocusChanged(int newFocusTaskId) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformStateChanged(int action, VivoFreeformTaskInfo info) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformPersistenceMapChanged(List<Bundle> bundleList) throws RemoteException {
    }

    @Override // vivo.app.vivofreeform.IVivoFreeformCallback
    public void onVivoFreeformToFront(int taskId, Bundle params) throws RemoteException {
    }
}
