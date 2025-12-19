package vivo.app.vivocast;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceControl;

/* loaded from: classes5.dex */
public interface IVivoCarCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoCarCallback";

    void windowDrawn(SurfaceControl surfaceControl) throws RemoteException;

    public static class Default implements IVivoCarCallback {
        @Override // vivo.app.vivocast.IVivoCarCallback
        public void windowDrawn(SurfaceControl sc) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoCarCallback {
        static final int TRANSACTION_windowDrawn = 1;

        public Stub() {
            attachInterface(this, IVivoCarCallback.DESCRIPTOR);
        }

        public static IVivoCarCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoCarCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoCarCallback)) {
                return (IVivoCarCallback) iin;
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
                    return "windowDrawn";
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
                data.enforceInterface(IVivoCarCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoCarCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    SurfaceControl _arg0 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    windowDrawn(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoCarCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoCarCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoCarCallback
            public void windowDrawn(SurfaceControl sc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoCarCallback.DESCRIPTOR);
                    _data.writeTypedObject(sc, 0);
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
