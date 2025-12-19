package vivo.app.themeicon;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ISystemShadowChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.themeicon.ISystemShadowChangeCallback";

    void onSystemShadowChanged(int i) throws RemoteException;

    public static class Default implements ISystemShadowChangeCallback {
        @Override // vivo.app.themeicon.ISystemShadowChangeCallback
        public void onSystemShadowChanged(int shadow) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISystemShadowChangeCallback {
        static final int TRANSACTION_onSystemShadowChanged = 1;

        public Stub() {
            attachInterface(this, ISystemShadowChangeCallback.DESCRIPTOR);
        }

        public static ISystemShadowChangeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISystemShadowChangeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISystemShadowChangeCallback)) {
                return (ISystemShadowChangeCallback) iin;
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
                    return "onSystemShadowChanged";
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
                data.enforceInterface(ISystemShadowChangeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISystemShadowChangeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onSystemShadowChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISystemShadowChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISystemShadowChangeCallback.DESCRIPTOR;
            }

            @Override // vivo.app.themeicon.ISystemShadowChangeCallback
            public void onSystemShadowChanged(int shadow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemShadowChangeCallback.DESCRIPTOR);
                    _data.writeInt(shadow);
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
