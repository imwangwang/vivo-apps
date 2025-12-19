package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IWindowBrightnessCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IWindowBrightnessCallback";

    void onWindowBrightnessAnimationEnd(String str, float f) throws RemoteException;

    public static class Default implements IWindowBrightnessCallback {
        @Override // vivo.common.IWindowBrightnessCallback
        public void onWindowBrightnessAnimationEnd(String name, float brightness) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IWindowBrightnessCallback {
        static final int TRANSACTION_onWindowBrightnessAnimationEnd = 1;

        public Stub() {
            attachInterface(this, IWindowBrightnessCallback.DESCRIPTOR);
        }

        public static IWindowBrightnessCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IWindowBrightnessCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IWindowBrightnessCallback)) {
                return (IWindowBrightnessCallback) iin;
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
                    return "onWindowBrightnessAnimationEnd";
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
                data.enforceInterface(IWindowBrightnessCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IWindowBrightnessCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    float _arg1 = data.readFloat();
                    data.enforceNoDataAvail();
                    onWindowBrightnessAnimationEnd(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IWindowBrightnessCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IWindowBrightnessCallback.DESCRIPTOR;
            }

            @Override // vivo.common.IWindowBrightnessCallback
            public void onWindowBrightnessAnimationEnd(String name, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IWindowBrightnessCallback.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeFloat(brightness);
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
