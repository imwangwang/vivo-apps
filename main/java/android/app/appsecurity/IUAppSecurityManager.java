package android.app.appsecurity;

import android.Manifest;
import android.app.ActivityThread;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public interface IUAppSecurityManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.appsecurity.IUAppSecurityManager";

    void clearAllNotRecordApps() throws RemoteException;

    void clearAllNotRecordAppsAsUser(int i) throws RemoteException;

    List<String> getNotRecordAppsAsUser(int i) throws RemoteException;

    boolean isNotRecordApp(int i, String str) throws RemoteException;

    boolean isNotRecordAppAsUser(String str, int i) throws RemoteException;

    void removeNotRecordAppAsUser(String str, int i) throws RemoteException;

    void setNotRecordAppAsUser(String str, int i) throws RemoteException;

    void setRecordOps(String str) throws RemoteException;

    public static class Default implements IUAppSecurityManager {
        @Override // android.app.appsecurity.IUAppSecurityManager
        public void setRecordOps(String ops) throws RemoteException {
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public void setNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public void removeNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public List<String> getNotRecordAppsAsUser(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public boolean isNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public boolean isNotRecordApp(int uid, String packageName) throws RemoteException {
            return false;
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public void clearAllNotRecordApps() throws RemoteException {
        }

        @Override // android.app.appsecurity.IUAppSecurityManager
        public void clearAllNotRecordAppsAsUser(int userId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IUAppSecurityManager {
        static final int TRANSACTION_clearAllNotRecordApps = 7;
        static final int TRANSACTION_clearAllNotRecordAppsAsUser = 8;
        static final int TRANSACTION_getNotRecordAppsAsUser = 4;
        static final int TRANSACTION_isNotRecordApp = 6;
        static final int TRANSACTION_isNotRecordAppAsUser = 5;
        static final int TRANSACTION_removeNotRecordAppAsUser = 3;
        static final int TRANSACTION_setNotRecordAppAsUser = 2;
        static final int TRANSACTION_setRecordOps = 1;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, IUAppSecurityManager.DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IUAppSecurityManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IUAppSecurityManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IUAppSecurityManager)) {
                return (IUAppSecurityManager) iin;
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
                    return "setRecordOps";
                case 2:
                    return "setNotRecordAppAsUser";
                case 3:
                    return "removeNotRecordAppAsUser";
                case 4:
                    return "getNotRecordAppsAsUser";
                case 5:
                    return "isNotRecordAppAsUser";
                case 6:
                    return "isNotRecordApp";
                case 7:
                    return "clearAllNotRecordApps";
                case 8:
                    return "clearAllNotRecordAppsAsUser";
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
                data.enforceInterface(IUAppSecurityManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUAppSecurityManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    setRecordOps(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    setNotRecordAppAsUser(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    removeNotRecordAppAsUser(_arg03, _arg12);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result = getNotRecordAppsAsUser(_arg04);
                    reply.writeNoException();
                    reply.writeStringList(_result);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result2 = isNotRecordAppAsUser(_arg05, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = isNotRecordApp(_arg06, _arg14);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 7:
                    clearAllNotRecordApps();
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    clearAllNotRecordAppsAsUser(_arg07);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IUAppSecurityManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUAppSecurityManager.DESCRIPTOR;
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public void setRecordOps(String ops) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeString(ops);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public void setNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public void removeNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public List<String> getNotRecordAppsAsUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public boolean isNotRecordAppAsUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public boolean isNotRecordApp(int uid, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public void clearAllNotRecordApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.appsecurity.IUAppSecurityManager
            public void clearAllNotRecordAppsAsUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUAppSecurityManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void setRecordOps_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_DEVICE_CONFIG, getCallingPid(), getCallingUid());
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 7;
        }
    }
}
