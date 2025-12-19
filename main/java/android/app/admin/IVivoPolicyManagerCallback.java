package android.app.admin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IVivoPolicyManagerCallback extends IInterface {
    public static final String DESCRIPTOR = "android.app.admin.IVivoPolicyManagerCallback";

    void onVivoPolicyChanged(int i) throws RemoteException;

    public static class Default implements IVivoPolicyManagerCallback {
        @Override // android.app.admin.IVivoPolicyManagerCallback
        public void onVivoPolicyChanged(int poId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoPolicyManagerCallback {
        static final int TRANSACTION_onVivoPolicyChanged = 1;

        public Stub() {
            attachInterface(this, IVivoPolicyManagerCallback.DESCRIPTOR);
        }

        public static IVivoPolicyManagerCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoPolicyManagerCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoPolicyManagerCallback)) {
                return (IVivoPolicyManagerCallback) iin;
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
                    return "onVivoPolicyChanged";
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
                data.enforceInterface(IVivoPolicyManagerCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoPolicyManagerCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoPolicyChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoPolicyManagerCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoPolicyManagerCallback.DESCRIPTOR;
            }

            @Override // android.app.admin.IVivoPolicyManagerCallback
            public void onVivoPolicyChanged(int poId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoPolicyManagerCallback.DESCRIPTOR);
                    _data.writeInt(poId);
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
