package android.window;

import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceControl;

/* loaded from: classes4.dex */
public interface ITransitionPlayer extends IInterface {
    public static final String DESCRIPTOR = "android.window.ITransitionPlayer";

    void notifyShellCancelRecents() throws RemoteException;

    void notifySurfaceDrawn(String str, String str2, String str3) throws RemoteException;

    void onTransitionAbort(IBinder iBinder) throws RemoteException;

    void onTransitionInfoChangedForVivoSpecialVideoRotation(IBinder iBinder, Rect rect) throws RemoteException;

    void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) throws RemoteException;

    void requestStartTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) throws RemoteException;

    public static class Default implements ITransitionPlayer {
        @Override // android.window.ITransitionPlayer
        public void onTransitionReady(IBinder transitionToken, TransitionInfo info, SurfaceControl.Transaction t, SurfaceControl.Transaction finishT) throws RemoteException {
        }

        @Override // android.window.ITransitionPlayer
        public void requestStartTransition(IBinder transitionToken, TransitionRequestInfo request) throws RemoteException {
        }

        @Override // android.window.ITransitionPlayer
        public void notifySurfaceDrawn(String taskLeash, String taskFragmentLeash, String activityRecordLeash) throws RemoteException {
        }

        @Override // android.window.ITransitionPlayer
        public void onTransitionInfoChangedForVivoSpecialVideoRotation(IBinder transitionToken, Rect endSurfaceRect) throws RemoteException {
        }

        @Override // android.window.ITransitionPlayer
        public void onTransitionAbort(IBinder transitionToken) throws RemoteException {
        }

        @Override // android.window.ITransitionPlayer
        public void notifyShellCancelRecents() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITransitionPlayer {
        static final int TRANSACTION_notifyShellCancelRecents = 6;
        static final int TRANSACTION_notifySurfaceDrawn = 3;
        static final int TRANSACTION_onTransitionAbort = 5;
        static final int TRANSACTION_onTransitionInfoChangedForVivoSpecialVideoRotation = 4;
        static final int TRANSACTION_onTransitionReady = 1;
        static final int TRANSACTION_requestStartTransition = 2;

        public Stub() {
            attachInterface(this, ITransitionPlayer.DESCRIPTOR);
        }

        public static ITransitionPlayer asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITransitionPlayer.DESCRIPTOR);
            if (iin != null && (iin instanceof ITransitionPlayer)) {
                return (ITransitionPlayer) iin;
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
                    return "onTransitionReady";
                case 2:
                    return "requestStartTransition";
                case 3:
                    return "notifySurfaceDrawn";
                case 4:
                    return "onTransitionInfoChangedForVivoSpecialVideoRotation";
                case 5:
                    return "onTransitionAbort";
                case 6:
                    return "notifyShellCancelRecents";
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
                data.enforceInterface(ITransitionPlayer.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITransitionPlayer.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IBinder _arg0 = data.readStrongBinder();
                    TransitionInfo _arg1 = (TransitionInfo) data.readTypedObject(TransitionInfo.CREATOR);
                    SurfaceControl.Transaction _arg2 = (SurfaceControl.Transaction) data.readTypedObject(SurfaceControl.Transaction.CREATOR);
                    SurfaceControl.Transaction _arg3 = (SurfaceControl.Transaction) data.readTypedObject(SurfaceControl.Transaction.CREATOR);
                    data.enforceNoDataAvail();
                    onTransitionReady(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    IBinder _arg02 = data.readStrongBinder();
                    TransitionRequestInfo _arg12 = (TransitionRequestInfo) data.readTypedObject(TransitionRequestInfo.CREATOR);
                    data.enforceNoDataAvail();
                    requestStartTransition(_arg02, _arg12);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg13 = data.readString();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    notifySurfaceDrawn(_arg03, _arg13, _arg22);
                    return true;
                case 4:
                    IBinder _arg04 = data.readStrongBinder();
                    Rect _arg14 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    onTransitionInfoChangedForVivoSpecialVideoRotation(_arg04, _arg14);
                    return true;
                case 5:
                    IBinder _arg05 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    onTransitionAbort(_arg05);
                    return true;
                case 6:
                    notifyShellCancelRecents();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITransitionPlayer {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITransitionPlayer.DESCRIPTOR;
            }

            @Override // android.window.ITransitionPlayer
            public void onTransitionReady(IBinder transitionToken, TransitionInfo info, SurfaceControl.Transaction t, SurfaceControl.Transaction finishT) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeTypedObject(info, 0);
                    _data.writeTypedObject(t, 0);
                    _data.writeTypedObject(finishT, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.ITransitionPlayer
            public void requestStartTransition(IBinder transitionToken, TransitionRequestInfo request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.ITransitionPlayer
            public void notifySurfaceDrawn(String taskLeash, String taskFragmentLeash, String activityRecordLeash) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    _data.writeString(taskLeash);
                    _data.writeString(taskFragmentLeash);
                    _data.writeString(activityRecordLeash);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.ITransitionPlayer
            public void onTransitionInfoChangedForVivoSpecialVideoRotation(IBinder transitionToken, Rect endSurfaceRect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    _data.writeTypedObject(endSurfaceRect, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.ITransitionPlayer
            public void onTransitionAbort(IBinder transitionToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    _data.writeStrongBinder(transitionToken);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.window.ITransitionPlayer
            public void notifyShellCancelRecents() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionPlayer.DESCRIPTOR);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 5;
        }
    }
}
