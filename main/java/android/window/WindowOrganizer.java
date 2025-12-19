package android.window;

import android.app.ActivityTaskManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Singleton;
import android.view.RemoteAnimationAdapter;
import android.view.SurfaceControl;
import vivo.util.VSlog;

/* loaded from: classes4.dex */
public class WindowOrganizer {
    private static final boolean ENABLE_APPLY_TRANSACTION_LOG = SystemProperties.getBoolean("persist.vivo.apply.transaction.log", false);
    private static final Singleton<IWindowOrganizerController> IWindowOrganizerControllerSingleton = new Singleton<IWindowOrganizerController>() { // from class: android.window.WindowOrganizer.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.util.Singleton
        public IWindowOrganizerController create() {
            try {
                return ActivityTaskManager.getService().getWindowOrganizerController();
            } catch (RemoteException e) {
                return null;
            }
        }
    };

    public void applyTransaction(WindowContainerTransaction t) {
        try {
            if (!t.isEmpty()) {
                if (t.getChanges() != null && t.getChanges().toString().contains("bounds:Rect(0, 0 - 0, 0),hasBoundsTransaction")) {
                    VSlog.d("WindowOrganizer", "applyTransaction empty bounds:" + t, new Throwable());
                }
                if (ENABLE_APPLY_TRANSACTION_LOG) {
                    VSlog.d("WindowOrganizer", "applyTransaction " + t, new Throwable());
                }
                getWindowOrganizerController().applyTransaction(t);
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int applySyncTransaction(WindowContainerTransaction t, WindowContainerTransactionCallback callback) {
        try {
            if (ENABLE_APPLY_TRANSACTION_LOG) {
                VSlog.d("WindowOrganizer", "applySyncTransaction " + t + " callback " + callback, new Throwable());
            }
            return getWindowOrganizerController().applySyncTransaction(t, callback.mInterface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public IBinder startNewTransition(int type, WindowContainerTransaction t) {
        try {
            if (ENABLE_APPLY_TRANSACTION_LOG) {
                VSlog.d("WindowOrganizer", "startNewTransition " + type + " t " + t, new Throwable());
            }
            return getWindowOrganizerController().startNewTransition(type, t);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void startTransition(IBinder transitionToken, WindowContainerTransaction t) {
        try {
            if (ENABLE_APPLY_TRANSACTION_LOG) {
                VSlog.d("WindowOrganizer", "startTransition " + transitionToken + " t " + t, new Throwable());
            }
            getWindowOrganizerController().startTransition(transitionToken, t);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void finishTransition(IBinder transitionToken, WindowContainerTransaction t) {
        if (t != null) {
            try {
                if (t.getChanges() != null && t.getChanges().toString().contains("bounds:Rect(0, 0 - 0, 0),hasBoundsTransaction")) {
                    VSlog.d("WindowOrganizer", "finishTransition empty bounds transitionToken:" + transitionToken + " ,t:" + t, new Throwable());
                }
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        if (ENABLE_APPLY_TRANSACTION_LOG) {
            VSlog.d("WindowOrganizer", "finishTransition " + transitionToken + " t " + t, new Throwable());
        }
        getWindowOrganizerController().finishTransition(transitionToken, t);
    }

    public int startLegacyTransition(int type, RemoteAnimationAdapter adapter, WindowContainerTransactionCallback syncCallback, WindowContainerTransaction t) {
        try {
            return getWindowOrganizerController().startLegacyTransition(type, adapter, syncCallback.mInterface, t);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerTransitionPlayer(ITransitionPlayer player) {
        try {
            getWindowOrganizerController().registerTransitionPlayer(player);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterTransitionPlayer(ITransitionPlayer player) {
        try {
            getWindowOrganizerController().unregisterTransitionPlayer(player);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static ITransitionMetricsReporter getTransitionMetricsReporter() {
        try {
            return getWindowOrganizerController().getTransitionMetricsReporter();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean shareTransactionQueue() {
        try {
            IBinder wmApplyToken = getWindowOrganizerController().getApplyToken();
            if (wmApplyToken == null) {
                return false;
            }
            SurfaceControl.Transaction.setDefaultApplyToken(wmApplyToken);
            return true;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    static IWindowOrganizerController getWindowOrganizerController() {
        return IWindowOrganizerControllerSingleton.get();
    }

    public void setTransitionRecentsFromRemote(IBinder transitionToken, boolean forBackOrHome) {
        try {
            getWindowOrganizerController().setTransitionRecentsFromRemote(transitionToken, forBackOrHome);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setTransitionRunningOnRemoteTransitionHandler(IBinder transitionToken) {
        try {
            getWindowOrganizerController().setTransitionRunningOnRemoteTransitionHandler(transitionToken);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void notifyTransitionMerged(IBinder playing, IBinder merged) {
        try {
            getWindowOrganizerController().notifyTransitionMerged(playing, merged);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void notifyStartFinished(WindowContainerToken openingTaskToken, long endTime, boolean abort) {
        try {
            getWindowOrganizerController().notifyStartFinished(openingTaskToken, endTime, abort);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateFoldRadioForRecentsStart(WindowContainerToken windowToken) {
        try {
            getWindowOrganizerController().updateFoldRadioForRecentsStart(windowToken);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateFoldRadioForRecentsFinish(WindowContainerToken windowToken, boolean toHome) {
        try {
            getWindowOrganizerController().updateFoldRadioForRecentsFinish(windowToken, toHome);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
