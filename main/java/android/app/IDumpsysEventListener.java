package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IDumpsysEventListener extends IInterface {
    public static final String DESCRIPTOR = "android.app.IDumpsysEventListener";

    void onDumpsysEventNotified(int i) throws RemoteException;

    public static class Default implements IDumpsysEventListener {
        @Override // android.app.IDumpsysEventListener
        public void onDumpsysEventNotified(int flag) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IDumpsysEventListener {
        static final int TRANSACTION_onDumpsysEventNotified = 1;

        public Stub() {
            attachInterface(this, IDumpsysEventListener.DESCRIPTOR);
        }

        public static IDumpsysEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IDumpsysEventListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IDumpsysEventListener)) {
                return (IDumpsysEventListener) iin;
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
                    return "onDumpsysEventNotified";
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
                data.enforceInterface(IDumpsysEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDumpsysEventListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onDumpsysEventNotified(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IDumpsysEventListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDumpsysEventListener.DESCRIPTOR;
            }

            @Override // android.app.IDumpsysEventListener
            public void onDumpsysEventNotified(int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDumpsysEventListener.DESCRIPTOR);
                    _data.writeInt(flag);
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
