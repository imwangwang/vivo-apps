package vivo.app.hovermode;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.hovermode.IVivoHoverModeListener;

/* loaded from: classes5.dex */
public interface IVivoAppHoverModeManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.hovermode.IVivoAppHoverModeManager";

    boolean exit() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void registerListener(IVivoHoverModeListener iVivoHoverModeListener) throws RemoteException;

    public static class Default implements IVivoAppHoverModeManager {
        @Override // vivo.app.hovermode.IVivoAppHoverModeManager
        public void registerListener(IVivoHoverModeListener listener) throws RemoteException {
        }

        @Override // vivo.app.hovermode.IVivoAppHoverModeManager
        public boolean isVisible() throws RemoteException {
            return false;
        }

        @Override // vivo.app.hovermode.IVivoAppHoverModeManager
        public boolean exit() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoAppHoverModeManager {
        static final int TRANSACTION_exit = 3;
        static final int TRANSACTION_isVisible = 2;
        static final int TRANSACTION_registerListener = 1;

        public Stub() {
            attachInterface(this, IVivoAppHoverModeManager.DESCRIPTOR);
        }

        public static IVivoAppHoverModeManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoAppHoverModeManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoAppHoverModeManager)) {
                return (IVivoAppHoverModeManager) iin;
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
                    return "registerListener";
                case 2:
                    return "isVisible";
                case 3:
                    return "exit";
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
                data.enforceInterface(IVivoAppHoverModeManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoAppHoverModeManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IVivoHoverModeListener _arg0 = IVivoHoverModeListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    boolean _result = isVisible();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    boolean _result2 = exit();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoAppHoverModeManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoAppHoverModeManager.DESCRIPTOR;
            }

            @Override // vivo.app.hovermode.IVivoAppHoverModeManager
            public void registerListener(IVivoHoverModeListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoAppHoverModeManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.hovermode.IVivoAppHoverModeManager
            public boolean isVisible() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoAppHoverModeManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.hovermode.IVivoAppHoverModeManager
            public boolean exit() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoAppHoverModeManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 2;
        }
    }
}
