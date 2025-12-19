package vivo.app.vivocast;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoFocusedWindowObserver extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoFocusedWindowObserver";

    void windowFocusedStateChanged(int i) throws RemoteException;

    public static class Default implements IVivoFocusedWindowObserver {
        @Override // vivo.app.vivocast.IVivoFocusedWindowObserver
        public void windowFocusedStateChanged(int id) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoFocusedWindowObserver {
        static final int TRANSACTION_windowFocusedStateChanged = 1;

        public Stub() {
            attachInterface(this, IVivoFocusedWindowObserver.DESCRIPTOR);
        }

        public static IVivoFocusedWindowObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoFocusedWindowObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoFocusedWindowObserver)) {
                return (IVivoFocusedWindowObserver) iin;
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
                    return "windowFocusedStateChanged";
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
                data.enforceInterface(IVivoFocusedWindowObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoFocusedWindowObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    windowFocusedStateChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoFocusedWindowObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoFocusedWindowObserver.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoFocusedWindowObserver
            public void windowFocusedStateChanged(int id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFocusedWindowObserver.DESCRIPTOR);
                    _data.writeInt(id);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 0;
        }
    }
}
