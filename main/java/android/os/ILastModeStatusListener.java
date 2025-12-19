package android.os;

/* loaded from: classes3.dex */
public interface ILastModeStatusListener extends IInterface {
    public static final String DESCRIPTOR = "android.os.ILastModeStatusListener";

    void onLastStatusChange(int i, int i2) throws RemoteException;

    public static class Default implements ILastModeStatusListener {
        @Override // android.os.ILastModeStatusListener
        public void onLastStatusChange(int status, int keepTime) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ILastModeStatusListener {
        static final int TRANSACTION_onLastStatusChange = 1;

        public Stub() {
            attachInterface(this, ILastModeStatusListener.DESCRIPTOR);
        }

        public static ILastModeStatusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILastModeStatusListener.DESCRIPTOR);
            if (iin != null && (iin instanceof ILastModeStatusListener)) {
                return (ILastModeStatusListener) iin;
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
                    return "onLastStatusChange";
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
                data.enforceInterface(ILastModeStatusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILastModeStatusListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onLastStatusChange(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ILastModeStatusListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILastModeStatusListener.DESCRIPTOR;
            }

            @Override // android.os.ILastModeStatusListener
            public void onLastStatusChange(int status, int keepTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ILastModeStatusListener.DESCRIPTOR);
                    _data.writeInt(status);
                    _data.writeInt(keepTime);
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
