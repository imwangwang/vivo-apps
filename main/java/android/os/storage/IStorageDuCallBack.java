package android.os.storage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IStorageDuCallBack extends IInterface {
    public static final String DESCRIPTOR = "android.os.storage.IStorageDuCallBack";

    void returnDuData(String[] strArr) throws RemoteException;

    public static class Default implements IStorageDuCallBack {
        @Override // android.os.storage.IStorageDuCallBack
        public void returnDuData(String[] duData) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IStorageDuCallBack {
        static final int TRANSACTION_returnDuData = 1;

        public Stub() {
            attachInterface(this, IStorageDuCallBack.DESCRIPTOR);
        }

        public static IStorageDuCallBack asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IStorageDuCallBack.DESCRIPTOR);
            if (iin != null && (iin instanceof IStorageDuCallBack)) {
                return (IStorageDuCallBack) iin;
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
                    return "returnDuData";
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
                data.enforceInterface(IStorageDuCallBack.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IStorageDuCallBack.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String[] _arg0 = data.createStringArray();
                    data.enforceNoDataAvail();
                    returnDuData(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IStorageDuCallBack {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IStorageDuCallBack.DESCRIPTOR;
            }

            @Override // android.os.storage.IStorageDuCallBack
            public void returnDuData(String[] duData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IStorageDuCallBack.DESCRIPTOR);
                    _data.writeStringArray(duData);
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
