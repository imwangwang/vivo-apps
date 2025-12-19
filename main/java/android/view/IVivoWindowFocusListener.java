package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IVivoWindowFocusListener extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoWindowFocusListener";

    void onWindowFocusChanged(int i) throws RemoteException;

    public static class Default implements IVivoWindowFocusListener {
        @Override // android.view.IVivoWindowFocusListener
        public void onWindowFocusChanged(int focusSide) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoWindowFocusListener {
        static final int TRANSACTION_onWindowFocusChanged = 1;

        public Stub() {
            attachInterface(this, IVivoWindowFocusListener.DESCRIPTOR);
        }

        public static IVivoWindowFocusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoWindowFocusListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoWindowFocusListener)) {
                return (IVivoWindowFocusListener) iin;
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
                    return "onWindowFocusChanged";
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
                data.enforceInterface(IVivoWindowFocusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoWindowFocusListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onWindowFocusChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoWindowFocusListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoWindowFocusListener.DESCRIPTOR;
            }

            @Override // android.view.IVivoWindowFocusListener
            public void onWindowFocusChanged(int focusSide) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoWindowFocusListener.DESCRIPTOR);
                    _data.writeInt(focusSide);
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
