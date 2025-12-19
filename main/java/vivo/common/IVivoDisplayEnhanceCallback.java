package vivo.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoDisplayEnhanceCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IVivoDisplayEnhanceCallback";

    void sendResult(Bundle bundle) throws RemoteException;

    public static class Default implements IVivoDisplayEnhanceCallback {
        @Override // vivo.common.IVivoDisplayEnhanceCallback
        public void sendResult(Bundle data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoDisplayEnhanceCallback {
        static final int TRANSACTION_sendResult = 1;

        public Stub() {
            attachInterface(this, IVivoDisplayEnhanceCallback.DESCRIPTOR);
        }

        public static IVivoDisplayEnhanceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoDisplayEnhanceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoDisplayEnhanceCallback)) {
                return (IVivoDisplayEnhanceCallback) iin;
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
                    return "sendResult";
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
                data.enforceInterface(IVivoDisplayEnhanceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoDisplayEnhanceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    sendResult(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoDisplayEnhanceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoDisplayEnhanceCallback.DESCRIPTOR;
            }

            @Override // vivo.common.IVivoDisplayEnhanceCallback
            public void sendResult(Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceCallback.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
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
