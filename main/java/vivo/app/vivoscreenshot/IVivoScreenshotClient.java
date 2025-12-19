package vivo.app.vivoscreenshot;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoScreenshotClient extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivoscreenshot.IVivoScreenshotClient";

    void notifyInfo(Bundle bundle) throws RemoteException;

    void notifyState(Bundle bundle) throws RemoteException;

    public static class Default implements IVivoScreenshotClient {
        @Override // vivo.app.vivoscreenshot.IVivoScreenshotClient
        public void notifyState(Bundle state) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotClient
        public void notifyInfo(Bundle info) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoScreenshotClient {
        static final int TRANSACTION_notifyInfo = 2;
        static final int TRANSACTION_notifyState = 1;

        public Stub() {
            attachInterface(this, IVivoScreenshotClient.DESCRIPTOR);
        }

        public static IVivoScreenshotClient asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoScreenshotClient.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoScreenshotClient)) {
                return (IVivoScreenshotClient) iin;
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
                    return "notifyState";
                case 2:
                    return "notifyInfo";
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
                data.enforceInterface(IVivoScreenshotClient.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoScreenshotClient.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyState(_arg0);
                    return true;
                case 2:
                    Bundle _arg02 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyInfo(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoScreenshotClient {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoScreenshotClient.DESCRIPTOR;
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotClient
            public void notifyState(Bundle state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoScreenshotClient.DESCRIPTOR);
                    _data.writeTypedObject(state, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotClient
            public void notifyInfo(Bundle info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoScreenshotClient.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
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
