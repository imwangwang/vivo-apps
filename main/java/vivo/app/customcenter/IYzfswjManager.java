package vivo.app.customcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.textclassifier.ConversationAction;

/* loaded from: classes5.dex */
public interface IYzfswjManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.customcenter.IYzfswjManager";

    int addAttribution(String str, String str2, String str3) throws RemoteException;

    int copy(String str, String str2) throws RemoteException;

    int deleteFile(String str, boolean z) throws RemoteException;

    String getVersion() throws RemoteException;

    int removeAttribution(String str, String str2, boolean z) throws RemoteException;

    int writeFile(String str, byte[] bArr) throws RemoteException;

    public static class Default implements IYzfswjManager {
        @Override // vivo.app.customcenter.IYzfswjManager
        public String getVersion() throws RemoteException {
            return null;
        }

        @Override // vivo.app.customcenter.IYzfswjManager
        public int writeFile(String path, byte[] content) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.customcenter.IYzfswjManager
        public int deleteFile(String path, boolean recursive) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.customcenter.IYzfswjManager
        public int addAttribution(String path, String packageName, String content) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.customcenter.IYzfswjManager
        public int removeAttribution(String path, String packageName, boolean recursive) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.customcenter.IYzfswjManager
        public int copy(String from, String to) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IYzfswjManager {
        static final int TRANSACTION_addAttribution = 4;
        static final int TRANSACTION_copy = 6;
        static final int TRANSACTION_deleteFile = 3;
        static final int TRANSACTION_getVersion = 1;
        static final int TRANSACTION_removeAttribution = 5;
        static final int TRANSACTION_writeFile = 2;

        public Stub() {
            attachInterface(this, IYzfswjManager.DESCRIPTOR);
        }

        public static IYzfswjManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IYzfswjManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IYzfswjManager)) {
                return (IYzfswjManager) iin;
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
                    return "getVersion";
                case 2:
                    return "writeFile";
                case 3:
                    return "deleteFile";
                case 4:
                    return "addAttribution";
                case 5:
                    return "removeAttribution";
                case 6:
                    return ConversationAction.TYPE_COPY;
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
                data.enforceInterface(IYzfswjManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IYzfswjManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _result = getVersion();
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    byte[] _arg1 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result2 = writeFile(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    boolean _arg12 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result3 = deleteFile(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    String _arg13 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    int _result4 = addAttribution(_arg03, _arg13, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    String _arg14 = data.readString();
                    boolean _arg22 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result5 = removeAttribution(_arg04, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    String _arg15 = data.readString();
                    data.enforceNoDataAvail();
                    int _result6 = copy(_arg05, _arg15);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IYzfswjManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IYzfswjManager.DESCRIPTOR;
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public String getVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public int writeFile(String path, byte[] content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeByteArray(content);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public int deleteFile(String path, boolean recursive) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeBoolean(recursive);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public int addAttribution(String path, String packageName, String content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeString(packageName);
                    _data.writeString(content);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public int removeAttribution(String path, String packageName, boolean recursive) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeString(packageName);
                    _data.writeBoolean(recursive);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.IYzfswjManager
            public int copy(String from, String to) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IYzfswjManager.DESCRIPTOR);
                    _data.writeString(from);
                    _data.writeString(to);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 5;
        }
    }
}
