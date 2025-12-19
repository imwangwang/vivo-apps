package android.net;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IGameNetworkLatencyInfoCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.IGameNetworkLatencyInfoCallback";

    void onGameLatencyInfoChange(Bundle bundle) throws RemoteException;

    public static class Default implements IGameNetworkLatencyInfoCallback {
        @Override // android.net.IGameNetworkLatencyInfoCallback
        public void onGameLatencyInfoChange(Bundle latencyInfo) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IGameNetworkLatencyInfoCallback {
        static final int TRANSACTION_onGameLatencyInfoChange = 1;

        public Stub() {
            attachInterface(this, IGameNetworkLatencyInfoCallback.DESCRIPTOR);
        }

        public static IGameNetworkLatencyInfoCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IGameNetworkLatencyInfoCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IGameNetworkLatencyInfoCallback)) {
                return (IGameNetworkLatencyInfoCallback) iin;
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
                    return "onGameLatencyInfoChange";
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
                data.enforceInterface(IGameNetworkLatencyInfoCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGameNetworkLatencyInfoCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onGameLatencyInfoChange(_arg0);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IGameNetworkLatencyInfoCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameNetworkLatencyInfoCallback.DESCRIPTOR;
            }

            @Override // android.net.IGameNetworkLatencyInfoCallback
            public void onGameLatencyInfoChange(Bundle latencyInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGameNetworkLatencyInfoCallback.DESCRIPTOR);
                    _data.writeTypedObject(latencyInfo, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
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
