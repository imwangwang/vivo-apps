package vivo.app.vivocast;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoSystemEventCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoSystemEventCallback";

    void customAction(Bundle bundle) throws RemoteException;

    void notifyDisplayStateChanged(boolean z) throws RemoteException;

    void notifyPowerModeChanged(boolean z) throws RemoteException;

    void notifyPwdMode(boolean z) throws RemoteException;

    void notifySnapshots() throws RemoteException;

    void notifyTaskSecure(boolean z) throws RemoteException;

    public static class Default implements IVivoSystemEventCallback {
        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void notifyPwdMode(boolean isPwdMode) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void notifyTaskSecure(boolean isSecure) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void notifyPowerModeChanged(boolean enabled) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void notifySnapshots() throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void notifyDisplayStateChanged(boolean on) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoSystemEventCallback
        public void customAction(Bundle data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSystemEventCallback {
        static final int TRANSACTION_customAction = 6;
        static final int TRANSACTION_notifyDisplayStateChanged = 5;
        static final int TRANSACTION_notifyPowerModeChanged = 3;
        static final int TRANSACTION_notifyPwdMode = 1;
        static final int TRANSACTION_notifySnapshots = 4;
        static final int TRANSACTION_notifyTaskSecure = 2;

        public Stub() {
            attachInterface(this, IVivoSystemEventCallback.DESCRIPTOR);
        }

        public static IVivoSystemEventCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSystemEventCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSystemEventCallback)) {
                return (IVivoSystemEventCallback) iin;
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
                    return "notifyPwdMode";
                case 2:
                    return "notifyTaskSecure";
                case 3:
                    return "notifyPowerModeChanged";
                case 4:
                    return "notifySnapshots";
                case 5:
                    return "notifyDisplayStateChanged";
                case 6:
                    return "customAction";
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
                data.enforceInterface(IVivoSystemEventCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSystemEventCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyPwdMode(_arg0);
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyTaskSecure(_arg02);
                    return true;
                case 3:
                    boolean _arg03 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyPowerModeChanged(_arg03);
                    return true;
                case 4:
                    notifySnapshots();
                    return true;
                case 5:
                    boolean _arg04 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyDisplayStateChanged(_arg04);
                    return true;
                case 6:
                    Bundle _arg05 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    customAction(_arg05);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSystemEventCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSystemEventCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void notifyPwdMode(boolean isPwdMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    _data.writeBoolean(isPwdMode);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void notifyTaskSecure(boolean isSecure) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    _data.writeBoolean(isSecure);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void notifyPowerModeChanged(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void notifySnapshots() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void notifyDisplayStateChanged(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoSystemEventCallback
            public void customAction(Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSystemEventCallback.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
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
