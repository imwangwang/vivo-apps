package vivo.app.aivirus;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IAppBehaviorCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.aivirus.IAppBehaviorCallback";

    void onAppBehavior(Bundle bundle) throws RemoteException;

    void onAppBehaviorRealtime(int i, int i2, Bundle bundle) throws RemoteException;

    public static class Default implements IAppBehaviorCallback {
        @Override // vivo.app.aivirus.IAppBehaviorCallback
        public void onAppBehavior(Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IAppBehaviorCallback
        public void onAppBehaviorRealtime(int uid, int action, Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppBehaviorCallback {
        static final int TRANSACTION_onAppBehavior = 1;
        static final int TRANSACTION_onAppBehaviorRealtime = 2;

        public Stub() {
            attachInterface(this, IAppBehaviorCallback.DESCRIPTOR);
        }

        public static IAppBehaviorCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppBehaviorCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppBehaviorCallback)) {
                return (IAppBehaviorCallback) iin;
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
                    return "onAppBehavior";
                case 2:
                    return "onAppBehaviorRealtime";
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
                data.enforceInterface(IAppBehaviorCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppBehaviorCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onAppBehavior(_arg0);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg1 = data.readInt();
                    Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onAppBehaviorRealtime(_arg02, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAppBehaviorCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppBehaviorCallback.DESCRIPTOR;
            }

            @Override // vivo.app.aivirus.IAppBehaviorCallback
            public void onAppBehavior(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAppBehaviorCallback.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IAppBehaviorCallback
            public void onAppBehaviorRealtime(int uid, int action, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAppBehaviorCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(action);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 1;
        }
    }
}
