package android.os;

/* loaded from: classes3.dex */
public interface IVoldDuCallback extends IInterface {
    public static final String DESCRIPTOR = "android.os.IVoldDuCallback";

    void returnDuData(String[] strArr) throws RemoteException;

    public static class Default implements IVoldDuCallback {
        @Override // android.os.IVoldDuCallback
        public void returnDuData(String[] duLog) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVoldDuCallback {
        static final int TRANSACTION_returnDuData = 1;

        public Stub() {
            attachInterface(this, IVoldDuCallback.DESCRIPTOR);
        }

        public static IVoldDuCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoldDuCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoldDuCallback)) {
                return (IVoldDuCallback) iin;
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
                data.enforceInterface(IVoldDuCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoldDuCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String[] _arg0 = data.createStringArray();
                    data.enforceNoDataAvail();
                    returnDuData(_arg0);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVoldDuCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoldDuCallback.DESCRIPTOR;
            }

            @Override // android.os.IVoldDuCallback
            public void returnDuData(String[] duLog) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoldDuCallback.DESCRIPTOR);
                    _data.writeStringArray(duLog);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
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
