package vivo.app.epm;

import android.content.ContentValues;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.vivo.content.VivoContext;
import vivo.app.epm.IEPMD;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class ExceptionPolicyCompanionManager {
    private static final String TAG = "ExceptionPolicyCompanionManager";
    private static IEPMD sService = null;
    private static ExceptionPolicyCompanionManager sInstance = null;
    private static DeathToDo mDeathToDo = new DeathToDo();

    private ExceptionPolicyCompanionManager() {
        sService = getService();
    }

    public static synchronized ExceptionPolicyCompanionManager getInstance() {
        if (sInstance == null) {
            sInstance = new ExceptionPolicyCompanionManager();
        }
        return sInstance;
    }

    private static IEPMD getService() {
        synchronized (ExceptionPolicyCompanionManager.class) {
            if (sService != null) {
                return sService;
            }
            IBinder b = ServiceManager.getService(VivoContext.EPMD);
            if (b == null) {
                return null;
            }
            try {
                b.linkToDeath(mDeathToDo, 0);
            } catch (RemoteException e) {
            }
            sService = IEPMD.Stub.asInterface(b);
            return sService;
        }
    }

    public ContentValues getResultForCmd(int mClass, String cmd, ContentValues content) {
        IEPMD service = getService();
        if (service == null) {
            return null;
        }
        ContentValues mContentValues = new ContentValues();
        try {
            ContentValues mContentValues2 = service.getResultForCmd(mClass, cmd, content);
            return mContentValues2;
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in reportEvent", e);
            return mContentValues;
        }
    }

    private static class DeathToDo implements IBinder.DeathRecipient {
        private DeathToDo() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            synchronized (ExceptionPolicyCompanionManager.class) {
                VSlog.e(ExceptionPolicyCompanionManager.TAG, "found epm Service Died");
                if (ExceptionPolicyCompanionManager.sService == null) {
                    return;
                }
                ExceptionPolicyCompanionManager.sService.asBinder().unlinkToDeath(ExceptionPolicyCompanionManager.mDeathToDo, 0);
                ExceptionPolicyCompanionManager.sService = null;
            }
        }
    }
}
