package vivo.app.configuration;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IConfigChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.configuration.IConfigChangeCallback";

    void onConfigChange(String str, String str2) throws RemoteException;

    public static class Default implements IConfigChangeCallback {
        @Override // vivo.app.configuration.IConfigChangeCallback
        public void onConfigChange(String file, String name) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IConfigChangeCallback {
        static final int TRANSACTION_onConfigChange = 1;

        public Stub() {
            attachInterface(this, IConfigChangeCallback.DESCRIPTOR);
        }

        public static IConfigChangeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IConfigChangeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IConfigChangeCallback)) {
                return (IConfigChangeCallback) iin;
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
                    return "onConfigChange";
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
                data.enforceInterface(IConfigChangeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConfigChangeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onConfigChange(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IConfigChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConfigChangeCallback.DESCRIPTOR;
            }

            @Override // vivo.app.configuration.IConfigChangeCallback
            public void onConfigChange(String file, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IConfigChangeCallback.DESCRIPTOR);
                    _data.writeString(file);
                    _data.writeString(name);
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
