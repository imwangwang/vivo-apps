package android.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IAudioFeatureCallback extends IInterface {
    public static final String DESCRIPTOR = "android.media.IAudioFeatureCallback";

    int getClientPid() throws RemoteException;

    int getClientTid() throws RemoteException;

    void onFeatureChanged(String str) throws RemoteException;

    public static class Default implements IAudioFeatureCallback {
        @Override // android.media.IAudioFeatureCallback
        public void onFeatureChanged(String feature) throws RemoteException {
        }

        @Override // android.media.IAudioFeatureCallback
        public int getClientPid() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioFeatureCallback
        public int getClientTid() throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAudioFeatureCallback {
        static final int TRANSACTION_getClientPid = 2;
        static final int TRANSACTION_getClientTid = 3;
        static final int TRANSACTION_onFeatureChanged = 1;

        public Stub() {
            attachInterface(this, IAudioFeatureCallback.DESCRIPTOR);
        }

        public static IAudioFeatureCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAudioFeatureCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IAudioFeatureCallback)) {
                return (IAudioFeatureCallback) iin;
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
                    return "onFeatureChanged";
                case 2:
                    return "getClientPid";
                case 3:
                    return "getClientTid";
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
                data.enforceInterface(IAudioFeatureCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAudioFeatureCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onFeatureChanged(_arg0);
                    return true;
                case 2:
                    int _result = getClientPid();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    int _result2 = getClientTid();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAudioFeatureCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAudioFeatureCallback.DESCRIPTOR;
            }

            @Override // android.media.IAudioFeatureCallback
            public void onFeatureChanged(String feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAudioFeatureCallback.DESCRIPTOR);
                    _data.writeString(feature);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioFeatureCallback
            public int getClientPid() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAudioFeatureCallback.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioFeatureCallback
            public int getClientTid() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAudioFeatureCallback.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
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
