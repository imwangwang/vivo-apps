package android.os;

/* loaded from: classes3.dex */
public interface ICompressProgress extends IInterface {
    public static final String DESCRIPTOR = "android.os.ICompressProgress";

    void onProgress(int i) throws RemoteException;

    public static class Default implements ICompressProgress {
        @Override // android.os.ICompressProgress
        public void onProgress(int curProgress) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICompressProgress {
        static final int TRANSACTION_onProgress = 1;

        public Stub() {
            attachInterface(this, ICompressProgress.DESCRIPTOR);
        }

        public static ICompressProgress asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICompressProgress.DESCRIPTOR);
            if (iin != null && (iin instanceof ICompressProgress)) {
                return (ICompressProgress) iin;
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
                    return "onProgress";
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
                data.enforceInterface(ICompressProgress.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICompressProgress.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onProgress(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ICompressProgress {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICompressProgress.DESCRIPTOR;
            }

            @Override // android.os.ICompressProgress
            public void onProgress(int curProgress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICompressProgress.DESCRIPTOR);
                    _data.writeInt(curProgress);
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
