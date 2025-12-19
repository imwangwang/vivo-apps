package android.window;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.RemoteAnimationAdapter;
import android.window.IDisplayAreaOrganizerController;
import android.window.ITaskFragmentOrganizerController;
import android.window.ITaskOrganizerController;
import android.window.ITransitionMetricsReporter;
import android.window.ITransitionPlayer;
import android.window.IWindowContainerTransactionCallback;

/* loaded from: classes4.dex */
public interface IWindowOrganizerController extends IInterface {
    public static final String DESCRIPTOR = "android.window.IWindowOrganizerController";

    int applySyncTransaction(WindowContainerTransaction windowContainerTransaction, IWindowContainerTransactionCallback iWindowContainerTransactionCallback) throws RemoteException;

    void applyTransaction(WindowContainerTransaction windowContainerTransaction) throws RemoteException;

    void finishTransition(IBinder iBinder, WindowContainerTransaction windowContainerTransaction) throws RemoteException;

    IBinder getApplyToken() throws RemoteException;

    IDisplayAreaOrganizerController getDisplayAreaOrganizerController() throws RemoteException;

    int getMlandsAssoState(int i) throws RemoteException;

    ITaskFragmentOrganizerController getTaskFragmentOrganizerController() throws RemoteException;

    ITaskOrganizerController getTaskOrganizerController() throws RemoteException;

    ITransitionMetricsReporter getTransitionMetricsReporter() throws RemoteException;

    void notifyActivityAnimationResult(boolean z, String str) throws RemoteException;

    void notifyScreenRotationAnimState(IBinder iBinder, int i) throws RemoteException;

    void notifyStartFinished(WindowContainerToken windowContainerToken, long j, boolean z) throws RemoteException;

    void notifyTransitionMerged(IBinder iBinder, IBinder iBinder2) throws RemoteException;

    void registerTransitionPlayer(ITransitionPlayer iTransitionPlayer) throws RemoteException;

    void setMlandsAssoState(int i, int i2) throws RemoteException;

    void setTransitionRecentsFromRemote(IBinder iBinder, boolean z) throws RemoteException;

    void setTransitionRunningOnRemoteTransitionHandler(IBinder iBinder) throws RemoteException;

    int startLegacyTransition(int i, RemoteAnimationAdapter remoteAnimationAdapter, IWindowContainerTransactionCallback iWindowContainerTransactionCallback, WindowContainerTransaction windowContainerTransaction) throws RemoteException;

    IBinder startNewTransition(int i, WindowContainerTransaction windowContainerTransaction) throws RemoteException;

    void startTransition(IBinder iBinder, WindowContainerTransaction windowContainerTransaction) throws RemoteException;

    void unregisterTransitionPlayer(ITransitionPlayer iTransitionPlayer) throws RemoteException;

    void updateFoldRadioForRecentsFinish(WindowContainerToken windowContainerToken, boolean z) throws RemoteException;

    void updateFoldRadioForRecentsStart(WindowContainerToken windowContainerToken) throws RemoteException;

    public static class Default implements IWindowOrganizerController {
        @Override // android.window.IWindowOrganizerController
        public void applyTransaction(WindowContainerTransaction t) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public int applySyncTransaction(WindowContainerTransaction t, IWindowContainerTransactionCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.window.IWindowOrganizerController
        public IBinder startNewTransition(int type, WindowContainerTransaction t) throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public void startTransition(IBinder transitionToken, WindowContainerTransaction t) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public int startLegacyTransition(int type, RemoteAnimationAdapter adapter, IWindowContainerTransactionCallback syncCallback, WindowContainerTransaction t) throws RemoteException {
            return 0;
        }

        @Override // android.window.IWindowOrganizerController
        public void finishTransition(IBinder transitionToken, WindowContainerTransaction t) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public ITaskOrganizerController getTaskOrganizerController() throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public IDisplayAreaOrganizerController getDisplayAreaOrganizerController() throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public ITaskFragmentOrganizerController getTaskFragmentOrganizerController() throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public void registerTransitionPlayer(ITransitionPlayer player) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void unregisterTransitionPlayer(ITransitionPlayer player) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public ITransitionMetricsReporter getTransitionMetricsReporter() throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public IBinder getApplyToken() throws RemoteException {
            return null;
        }

        @Override // android.window.IWindowOrganizerController
        public void setTransitionRecentsFromRemote(IBinder transitionToken, boolean forBackOrHome) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void setTransitionRunningOnRemoteTransitionHandler(IBinder transitionToken) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void notifyTransitionMerged(IBinder playing, IBinder merged) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void notifyStartFinished(WindowContainerToken openingTask, long endTime, boolean abort) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void setMlandsAssoState(int taskId, int state) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public int getMlandsAssoState(int taskId) throws RemoteException {
            return 0;
        }

        @Override // android.window.IWindowOrganizerController
        public void updateFoldRadioForRecentsStart(WindowContainerToken windowToken) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void updateFoldRadioForRecentsFinish(WindowContainerToken windowToken, boolean toHome) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void notifyScreenRotationAnimState(IBinder transitionToken, int state) throws RemoteException {
        }

        @Override // android.window.IWindowOrganizerController
        public void notifyActivityAnimationResult(boolean hasAnimation, String activityName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IWindowOrganizerController {
        static final int TRANSACTION_applySyncTransaction = 2;
        static final int TRANSACTION_applyTransaction = 1;
        static final int TRANSACTION_finishTransition = 6;
        static final int TRANSACTION_getApplyToken = 13;
        static final int TRANSACTION_getDisplayAreaOrganizerController = 8;
        static final int TRANSACTION_getMlandsAssoState = 19;
        static final int TRANSACTION_getTaskFragmentOrganizerController = 9;
        static final int TRANSACTION_getTaskOrganizerController = 7;
        static final int TRANSACTION_getTransitionMetricsReporter = 12;
        static final int TRANSACTION_notifyActivityAnimationResult = 23;
        static final int TRANSACTION_notifyScreenRotationAnimState = 22;
        static final int TRANSACTION_notifyStartFinished = 17;
        static final int TRANSACTION_notifyTransitionMerged = 16;
        static final int TRANSACTION_registerTransitionPlayer = 10;
        static final int TRANSACTION_setMlandsAssoState = 18;
        static final int TRANSACTION_setTransitionRecentsFromRemote = 14;
        static final int TRANSACTION_setTransitionRunningOnRemoteTransitionHandler = 15;
        static final int TRANSACTION_startLegacyTransition = 5;
        static final int TRANSACTION_startNewTransition = 3;
        static final int TRANSACTION_startTransition = 4;
        static final int TRANSACTION_unregisterTransitionPlayer = 11;
        static final int TRANSACTION_updateFoldRadioForRecentsFinish = 21;
        static final int TRANSACTION_updateFoldRadioForRecentsStart = 20;

        public Stub() {
            attachInterface(this, IWindowOrganizerController.DESCRIPTOR);
        }

        public static IWindowOrganizerController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IWindowOrganizerController.DESCRIPTOR);
            if (iin != null && (iin instanceof IWindowOrganizerController)) {
                return (IWindowOrganizerController) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "applyTransaction";
                case 2:
                    return "applySyncTransaction";
                case 3:
                    return "startNewTransition";
                case 4:
                    return "startTransition";
                case 5:
                    return "startLegacyTransition";
                case 6:
                    return "finishTransition";
                case 7:
                    return "getTaskOrganizerController";
                case 8:
                    return "getDisplayAreaOrganizerController";
                case 9:
                    return "getTaskFragmentOrganizerController";
                case 10:
                    return "registerTransitionPlayer";
                case 11:
                    return "unregisterTransitionPlayer";
                case 12:
                    return "getTransitionMetricsReporter";
                case 13:
                    return "getApplyToken";
                case 14:
                    return "setTransitionRecentsFromRemote";
                case 15:
                    return "setTransitionRunningOnRemoteTransitionHandler";
                case 16:
                    return "notifyTransitionMerged";
                case 17:
                    return "notifyStartFinished";
                case 18:
                    return "setMlandsAssoState";
                case 19:
                    return "getMlandsAssoState";
                case 20:
                    return "updateFoldRadioForRecentsStart";
                case 21:
                    return "updateFoldRadioForRecentsFinish";
                case 22:
                    return "notifyScreenRotationAnimState";
                case 23:
                    return "notifyActivityAnimationResult";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IWindowOrganizerController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IWindowOrganizerController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    WindowContainerTransaction _arg0 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    data.enforceNoDataAvail();
                    applyTransaction(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    WindowContainerTransaction _arg02 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    IWindowContainerTransactionCallback _arg1 = IWindowContainerTransactionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result = applySyncTransaction(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    WindowContainerTransaction _arg12 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    data.enforceNoDataAvail();
                    IBinder _result2 = startNewTransition(_arg03, _arg12);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result2);
                    return true;
                case 4:
                    IBinder _arg04 = data.readStrongBinder();
                    WindowContainerTransaction _arg13 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    data.enforceNoDataAvail();
                    startTransition(_arg04, _arg13);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    RemoteAnimationAdapter _arg14 = (RemoteAnimationAdapter) data.readTypedObject(RemoteAnimationAdapter.CREATOR);
                    IWindowContainerTransactionCallback _arg2 = IWindowContainerTransactionCallback.Stub.asInterface(data.readStrongBinder());
                    WindowContainerTransaction _arg3 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = startLegacyTransition(_arg05, _arg14, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 6:
                    IBinder _arg06 = data.readStrongBinder();
                    WindowContainerTransaction _arg15 = (WindowContainerTransaction) data.readTypedObject(WindowContainerTransaction.CREATOR);
                    data.enforceNoDataAvail();
                    finishTransition(_arg06, _arg15);
                    reply.writeNoException();
                    return true;
                case 7:
                    ITaskOrganizerController _result4 = getTaskOrganizerController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result4);
                    return true;
                case 8:
                    IDisplayAreaOrganizerController _result5 = getDisplayAreaOrganizerController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result5);
                    return true;
                case 9:
                    ITaskFragmentOrganizerController _result6 = getTaskFragmentOrganizerController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result6);
                    return true;
                case 10:
                    ITransitionPlayer _arg07 = ITransitionPlayer.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTransitionPlayer(_arg07);
                    reply.writeNoException();
                    return true;
                case 11:
                    ITransitionPlayer _arg08 = ITransitionPlayer.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterTransitionPlayer(_arg08);
                    reply.writeNoException();
                    return true;
                case 12:
                    ITransitionMetricsReporter _result7 = getTransitionMetricsReporter();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result7);
                    return true;
                case 13:
                    IBinder _result8 = getApplyToken();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result8);
                    return true;
                case 14:
                    IBinder _arg09 = data.readStrongBinder();
                    boolean _arg16 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setTransitionRecentsFromRemote(_arg09, _arg16);
                    return true;
                case 15:
                    IBinder _arg010 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    setTransitionRunningOnRemoteTransitionHandler(_arg010);
                    return true;
                case 16:
                    IBinder _arg011 = data.readStrongBinder();
                    IBinder _arg17 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    notifyTransitionMerged(_arg011, _arg17);
                    return true;
                case 17:
                    WindowContainerToken _arg012 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    long _arg18 = data.readLong();
                    boolean _arg22 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyStartFinished(_arg012, _arg18, _arg22);
                    return true;
                case 18:
                    int _arg013 = data.readInt();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    setMlandsAssoState(_arg013, _arg19);
                    reply.writeNoException();
                    return true;
                case 19:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = getMlandsAssoState(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 20:
                    WindowContainerToken _arg015 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    data.enforceNoDataAvail();
                    updateFoldRadioForRecentsStart(_arg015);
                    return true;
                case 21:
                    WindowContainerToken _arg016 = (WindowContainerToken) data.readTypedObject(WindowContainerToken.CREATOR);
                    boolean _arg110 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateFoldRadioForRecentsFinish(_arg016, _arg110);
                    return true;
                case 22:
                    IBinder _arg017 = data.readStrongBinder();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyScreenRotationAnimState(_arg017, _arg111);
                    return true;
                case 23:
                    boolean _arg018 = data.readBoolean();
                    String _arg112 = data.readString();
                    data.enforceNoDataAvail();
                    notifyActivityAnimationResult(_arg018, _arg112);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IWindowOrganizerController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IWindowOrganizerController.DESCRIPTOR;
            }

            @Override // android.window.IWindowOrganizerController
            public void applyTransaction(WindowContainerTransaction t) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeTypedObject(t, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public int applySyncTransaction(WindowContainerTransaction t, IWindowContainerTransactionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeTypedObject(t, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public IBinder startNewTransition(int type, WindowContainerTransaction t) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeTypedObject(t, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void startTransition(IBinder transitionToken, WindowContainerTransaction t) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeTypedObject(t, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public int startLegacyTransition(int type, RemoteAnimationAdapter adapter, IWindowContainerTransactionCallback syncCallback, WindowContainerTransaction t) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeTypedObject(adapter, 0);
                    _data.writeStrongInterface(syncCallback);
                    _data.writeTypedObject(t, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void finishTransition(IBinder transitionToken, WindowContainerTransaction t) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeTypedObject(t, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public ITaskOrganizerController getTaskOrganizerController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    ITaskOrganizerController _result = ITaskOrganizerController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public IDisplayAreaOrganizerController getDisplayAreaOrganizerController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    IDisplayAreaOrganizerController _result = IDisplayAreaOrganizerController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public ITaskFragmentOrganizerController getTaskFragmentOrganizerController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    ITaskFragmentOrganizerController _result = ITaskFragmentOrganizerController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void registerTransitionPlayer(ITransitionPlayer player) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongInterface(player);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void unregisterTransitionPlayer(ITransitionPlayer player) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongInterface(player);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public ITransitionMetricsReporter getTransitionMetricsReporter() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    ITransitionMetricsReporter _result = ITransitionMetricsReporter.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public IBinder getApplyToken() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void setTransitionRecentsFromRemote(IBinder transitionToken, boolean forBackOrHome) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeBoolean(forBackOrHome);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void setTransitionRunningOnRemoteTransitionHandler(IBinder transitionToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void notifyTransitionMerged(IBinder playing, IBinder merged) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(playing);
                    _data.writeStrongBinder(merged);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void notifyStartFinished(WindowContainerToken openingTask, long endTime, boolean abort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeTypedObject(openingTask, 0);
                    _data.writeLong(endTime);
                    _data.writeBoolean(abort);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void setMlandsAssoState(int taskId, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(state);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public int getMlandsAssoState(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void updateFoldRadioForRecentsStart(WindowContainerToken windowToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeTypedObject(windowToken, 0);
                    this.mRemote.transact(20, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void updateFoldRadioForRecentsFinish(WindowContainerToken windowToken, boolean toHome) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeTypedObject(windowToken, 0);
                    _data.writeBoolean(toHome);
                    this.mRemote.transact(21, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void notifyScreenRotationAnimState(IBinder transitionToken, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeInt(state);
                    this.mRemote.transact(22, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.IWindowOrganizerController
            public void notifyActivityAnimationResult(boolean hasAnimation, String activityName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowOrganizerController.DESCRIPTOR);
                    _data.writeBoolean(hasAnimation);
                    _data.writeString(activityName);
                    this.mRemote.transact(23, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 22;
        }
    }
}
