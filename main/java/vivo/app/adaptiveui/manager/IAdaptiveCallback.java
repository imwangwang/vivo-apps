package vivo.app.adaptiveui.manager;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IAdaptiveCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.adaptiveui.manager.IAdaptiveCallback";

    void onAdaptiveModeChanged(int i) throws RemoteException;

    public static class Default implements IAdaptiveCallback {
        @Override // vivo.app.adaptiveui.manager.IAdaptiveCallback
        public void onAdaptiveModeChanged(int mode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAdaptiveCallback {
        static final int TRANSACTION_onAdaptiveModeChanged = 1;

        public Stub() {
            attachInterface(this, IAdaptiveCallback.DESCRIPTOR);
        }

        public static IAdaptiveCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdaptiveCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdaptiveCallback)) {
                return (IAdaptiveCallback) iin;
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
                    return "onAdaptiveModeChanged";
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
                data.enforceInterface(IAdaptiveCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdaptiveCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onAdaptiveModeChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAdaptiveCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdaptiveCallback.DESCRIPTOR;
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveCallback
            public void onAdaptiveModeChanged(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAdaptiveCallback.DESCRIPTOR);
                    _data.writeInt(mode);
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
