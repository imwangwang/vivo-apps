package vivo.app.vgc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVgcCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vgc.IVgcCallback";

    void onCallback(Bundle bundle) throws RemoteException;

    public static class Default implements IVgcCallback {
        @Override // vivo.app.vgc.IVgcCallback
        public void onCallback(Bundle param) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVgcCallback {
        static final int TRANSACTION_onCallback = 1;

        public Stub() {
            attachInterface(this, IVgcCallback.DESCRIPTOR);
        }

        public static IVgcCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVgcCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVgcCallback)) {
                return (IVgcCallback) iin;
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
                    return "onCallback";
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
                data.enforceInterface(IVgcCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVgcCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onCallback(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVgcCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVgcCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vgc.IVgcCallback
            public void onCallback(Bundle param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVgcCallback.DESCRIPTOR);
                    _data.writeTypedObject(param, 0);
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
