package android.app.admin;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IVivoCallStateCallback extends IInterface {
    public static final String DESCRIPTOR = "android.app.admin.IVivoCallStateCallback";

    void onVivoCallStateChanged(Bundle bundle) throws RemoteException;

    public static class Default implements IVivoCallStateCallback {
        @Override // android.app.admin.IVivoCallStateCallback
        public void onVivoCallStateChanged(Bundle state) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoCallStateCallback {
        static final int TRANSACTION_onVivoCallStateChanged = 1;

        public Stub() {
            attachInterface(this, IVivoCallStateCallback.DESCRIPTOR);
        }

        public static IVivoCallStateCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoCallStateCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoCallStateCallback)) {
                return (IVivoCallStateCallback) iin;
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
                    return "onVivoCallStateChanged";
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
                data.enforceInterface(IVivoCallStateCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoCallStateCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoCallStateChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoCallStateCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoCallStateCallback.DESCRIPTOR;
            }

            @Override // android.app.admin.IVivoCallStateCallback
            public void onVivoCallStateChanged(Bundle state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoCallStateCallback.DESCRIPTOR);
                    _data.writeTypedObject(state, 0);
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
