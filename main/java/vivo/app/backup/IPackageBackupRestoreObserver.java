package vivo.app.backup;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IPackageBackupRestoreObserver extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.backup.IPackageBackupRestoreObserver";

    void onEnd(String str, int i) throws RemoteException;

    void onError(String str, int i, int i2) throws RemoteException;

    void onProgress(String str, int i, long j, long j2) throws RemoteException;

    void onStart(String str, int i) throws RemoteException;

    public static class Default implements IPackageBackupRestoreObserver {
        @Override // vivo.app.backup.IPackageBackupRestoreObserver
        public void onStart(String pkgName, int feature) throws RemoteException {
        }

        @Override // vivo.app.backup.IPackageBackupRestoreObserver
        public void onEnd(String pkgName, int feature) throws RemoteException {
        }

        @Override // vivo.app.backup.IPackageBackupRestoreObserver
        public void onProgress(String pkgName, int feature, long complete, long total) throws RemoteException {
        }

        @Override // vivo.app.backup.IPackageBackupRestoreObserver
        public void onError(String pkgName, int feature, int errno) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPackageBackupRestoreObserver {
        static final int TRANSACTION_onEnd = 2;
        static final int TRANSACTION_onError = 4;
        static final int TRANSACTION_onProgress = 3;
        static final int TRANSACTION_onStart = 1;

        public Stub() {
            attachInterface(this, IPackageBackupRestoreObserver.DESCRIPTOR);
        }

        public static IPackageBackupRestoreObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPackageBackupRestoreObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IPackageBackupRestoreObserver)) {
                return (IPackageBackupRestoreObserver) iin;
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
                    return "onEnd";
                case 3:
                    return "onProgress";
                case 4:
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
                data.enforceInterface(IPackageBackupRestoreObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPackageBackupRestoreObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onStart(_arg0, _arg1);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onEnd(_arg02, _arg12);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    long _arg2 = data.readLong();
                    long _arg3 = data.readLong();
                    data.enforceNoDataAvail();
                    onProgress(_arg03, _arg13, _arg2, _arg3);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    int _arg14 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    onError(_arg04, _arg14, _arg22);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPackageBackupRestoreObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPackageBackupRestoreObserver.DESCRIPTOR;
            }

            @Override // vivo.app.backup.IPackageBackupRestoreObserver
            public void onStart(String pkgName, int feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserver.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(feature);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IPackageBackupRestoreObserver
            public void onEnd(String pkgName, int feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserver.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(feature);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IPackageBackupRestoreObserver
            public void onProgress(String pkgName, int feature, long complete, long total) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserver.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(feature);
                    _data.writeLong(complete);
                    _data.writeLong(total);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IPackageBackupRestoreObserver
            public void onError(String pkgName, int feature, int errno) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPackageBackupRestoreObserver.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(feature);
                    _data.writeInt(errno);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 3;
        }
    }
}
