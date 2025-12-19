package vivo.app.vivolight;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ILightChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivolight.ILightChangeCallback";

    void onLightStateChange(int i) throws RemoteException;

    public static class Default implements ILightChangeCallback {
        @Override // vivo.app.vivolight.ILightChangeCallback
        public void onLightStateChange(int lightType) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ILightChangeCallback {
        static final int TRANSACTION_onLightStateChange = 1;

        public Stub() {
            attachInterface(this, ILightChangeCallback.DESCRIPTOR);
        }

        public static ILightChangeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILightChangeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ILightChangeCallback)) {
                return (ILightChangeCallback) iin;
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
                    return "onLightStateChange";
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
                data.enforceInterface(ILightChangeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILightChangeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onLightStateChange(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ILightChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILightChangeCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vivolight.ILightChangeCallback
            public void onLightStateChange(int lightType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ILightChangeCallback.DESCRIPTOR);
                    _data.writeInt(lightType);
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
