package android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IVivoNetworkEventListener extends IInterface {
    public static final String DESCRIPTOR = "android.net.IVivoNetworkEventListener";

    void onBindedNetwork(int i, int i2) throws RemoteException;

    public static class Default implements IVivoNetworkEventListener {
        @Override // android.net.IVivoNetworkEventListener
        public void onBindedNetwork(int uid, int netId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoNetworkEventListener {
        static final int TRANSACTION_onBindedNetwork = 1;

        public Stub() {
            attachInterface(this, IVivoNetworkEventListener.DESCRIPTOR);
        }

        public static IVivoNetworkEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoNetworkEventListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoNetworkEventListener)) {
                return (IVivoNetworkEventListener) iin;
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
                    return "onBindedNetwork";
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
                data.enforceInterface(IVivoNetworkEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoNetworkEventListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onBindedNetwork(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoNetworkEventListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoNetworkEventListener.DESCRIPTOR;
            }

            @Override // android.net.IVivoNetworkEventListener
            public void onBindedNetwork(int uid, int netId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoNetworkEventListener.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(netId);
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
