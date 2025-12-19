package android.os;

/* loaded from: classes3.dex */
public interface IPackageBackupRestoreObserverCallback extends IInterface {
    public static final String DESCRIPTOR = "android.os.IPackageBackupRestoreObserverCallback";

    boolean isCancel() throws RemoteException;

    void onEnd(String str) throws RemoteException;

    void onError(String str, int i, String str2) throws RemoteException;

    void onProgress(String str, long j, long j2) throws RemoteException;

    void onStart(String str) throws RemoteException;

    public static class Default implements IPackageBackupRestoreObserverCallback {
        @Override // android.os.IPackageBackupRestoreObserverCallback
        public void onStart(String sourcePath) throws RemoteException {
        }

        @Override // android.os.IPackageBackupRestoreObserverCallback
        public void onProgress(String sourcePath, long cur, long total) throws RemoteException {
        }

        @Override // android.os.IPackageBackupRestoreObserverCallback
        public boolean isCancel() throws RemoteException {
            return false;
        }

        @Override // android.os.IPackageBackupRestoreObserverCallback
        public void onEnd(String sourcePath) throws RemoteException {
        }

        @Override // android.os.IPackageBackupRestoreObserverCallback
        public void onError(String sourcePath, int errorCode, String errorMsg) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPackageBackupRestoreObserverCallback {
        static final int TRANSACTION_isCancel = 3;
        static final int TRANSACTION_onEnd = 4;
        static final int TRANSACTION_onError = 5;
        static final int TRANSACTION_onProgress = 2;
        static final int TRANSACTION_onStart = 1;

        public Stub() {
            attachInterface(this, IPackageBackupRestoreObserverCallback.DESCRIPTOR);
        }

        public static IPackageBackupRestoreObserverCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IPackageBackupRestoreObserverCallback)) {
                return (IPackageBackupRestoreObserverCallback) iin;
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
                    return "onStart";
                case 2:
                    return "onProgress";
                case 3:
                    return "isCancel";
                case 4:
                    return "onEnd";
                case 5:
                    return "onError";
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
                data.enforceInterface(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onStart(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    long _arg1 = data.readLong();
                    long _arg2 = data.readLong();
                    data.enforceNoDataAvail();
                    onProgress(_arg02, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 3:
                    boolean _result = isCancel();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    onEnd(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    int _arg12 = data.readInt();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    onError(_arg04, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPackageBackupRestoreObserverCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPackageBackupRestoreObserverCallback.DESCRIPTOR;
            }

            @Override // android.os.IPackageBackupRestoreObserverCallback
            public void onStart(String sourcePath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                    _data.writeString(sourcePath);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IPackageBackupRestoreObserverCallback
            public void onProgress(String sourcePath, long cur, long total) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                    _data.writeString(sourcePath);
                    _data.writeLong(cur);
                    _data.writeLong(total);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IPackageBackupRestoreObserverCallback
            public boolean isCancel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IPackageBackupRestoreObserverCallback
            public void onEnd(String sourcePath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                    _data.writeString(sourcePath);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IPackageBackupRestoreObserverCallback
            public void onError(String sourcePath, int errorCode, String errorMsg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserverCallback.DESCRIPTOR);
                    _data.writeString(sourcePath);
                    _data.writeInt(errorCode);
                    _data.writeString(errorMsg);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 4;
        }
    }
}
