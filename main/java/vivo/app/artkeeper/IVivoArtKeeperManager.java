package vivo.app.artkeeper;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import vivo.app.artkeeper.IVivoDexoptStatusCallback;

/* loaded from: classes5.dex */
public interface IVivoArtKeeperManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.artkeeper.IVivoArtKeeperManager";

    boolean cancelDexoptJob() throws RemoteException;

    int createDexMetadata(String str) throws RemoteException;

    int getDexoptEstimatedTimeInMinutes() throws RemoteException;

    List<String> getDexoptPackages() throws RemoteException;

    boolean isArtppSupported() throws RemoteException;

    boolean isSupportedSdkVersion(int i) throws RemoteException;

    boolean notifyDexoptForegroundStatus(boolean z) throws RemoteException;

    boolean prepareUsableProfileMethodTask(String str, String str2, boolean z, int i, boolean z2) throws RemoteException;

    int removeDexMetadata(String str) throws RemoteException;

    boolean startDexoptJob(IVivoDexoptStatusCallback iVivoDexoptStatusCallback) throws RemoteException;

    public static class Default implements IVivoArtKeeperManager {
        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean prepareUsableProfileMethodTask(String packageName, String md5, boolean forceDownload, int timeOut, boolean block) throws RemoteException {
            return false;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean isArtppSupported() throws RemoteException {
            return false;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public int createDexMetadata(String packageName) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public int removeDexMetadata(String packageName) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean isSupportedSdkVersion(int sdkVersion) throws RemoteException {
            return false;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public List<String> getDexoptPackages() throws RemoteException {
            return null;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean startDexoptJob(IVivoDexoptStatusCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean notifyDexoptForegroundStatus(boolean foreground) throws RemoteException {
            return false;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public int getDexoptEstimatedTimeInMinutes() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.artkeeper.IVivoArtKeeperManager
        public boolean cancelDexoptJob() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoArtKeeperManager {
        static final int TRANSACTION_cancelDexoptJob = 10;
        static final int TRANSACTION_createDexMetadata = 3;
        static final int TRANSACTION_getDexoptEstimatedTimeInMinutes = 9;
        static final int TRANSACTION_getDexoptPackages = 6;
        static final int TRANSACTION_isArtppSupported = 2;
        static final int TRANSACTION_isSupportedSdkVersion = 5;
        static final int TRANSACTION_notifyDexoptForegroundStatus = 8;
        static final int TRANSACTION_prepareUsableProfileMethodTask = 1;
        static final int TRANSACTION_removeDexMetadata = 4;
        static final int TRANSACTION_startDexoptJob = 7;

        public Stub() {
            attachInterface(this, IVivoArtKeeperManager.DESCRIPTOR);
        }

        public static IVivoArtKeeperManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoArtKeeperManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoArtKeeperManager)) {
                return (IVivoArtKeeperManager) iin;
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
                    return "prepareUsableProfileMethodTask";
                case 2:
                    return "isArtppSupported";
                case 3:
                    return "createDexMetadata";
                case 4:
                    return "removeDexMetadata";
                case 5:
                    return "isSupportedSdkVersion";
                case 6:
                    return "getDexoptPackages";
                case 7:
                    return "startDexoptJob";
                case 8:
                    return "notifyDexoptForegroundStatus";
                case 9:
                    return "getDexoptEstimatedTimeInMinutes";
                case 10:
                    return "cancelDexoptJob";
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
                data.enforceInterface(IVivoArtKeeperManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoArtKeeperManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    boolean _arg2 = data.readBoolean();
                    int _arg3 = data.readInt();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result = prepareUsableProfileMethodTask(_arg0, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = isArtppSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    int _result3 = createDexMetadata(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    int _result4 = removeDexMetadata(_arg03);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result5 = isSupportedSdkVersion(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    List<String> _result6 = getDexoptPackages();
                    reply.writeNoException();
                    reply.writeStringList(_result6);
                    return true;
                case 7:
                    IVivoDexoptStatusCallback _arg05 = IVivoDexoptStatusCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result7 = startDexoptJob(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 8:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result8 = notifyDexoptForegroundStatus(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 9:
                    int _result9 = getDexoptEstimatedTimeInMinutes();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 10:
                    boolean _result10 = cancelDexoptJob();
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoArtKeeperManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoArtKeeperManager.DESCRIPTOR;
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean prepareUsableProfileMethodTask(String packageName, String md5, boolean forceDownload, int timeOut, boolean block) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(md5);
                    _data.writeBoolean(forceDownload);
                    _data.writeInt(timeOut);
                    _data.writeBoolean(block);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean isArtppSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public int createDexMetadata(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public int removeDexMetadata(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean isSupportedSdkVersion(int sdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeInt(sdkVersion);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public List<String> getDexoptPackages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean startDexoptJob(IVivoDexoptStatusCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean notifyDexoptForegroundStatus(boolean foreground) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    _data.writeBoolean(foreground);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public int getDexoptEstimatedTimeInMinutes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.artkeeper.IVivoArtKeeperManager
            public boolean cancelDexoptJob() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoArtKeeperManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 9;
        }
    }
}
