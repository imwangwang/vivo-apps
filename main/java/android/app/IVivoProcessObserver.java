package android.app;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IVivoProcessObserver extends IInterface {
    public static final String DESCRIPTOR = "android.app.IVivoProcessObserver";
    public static final int TYPE_ACTIVITY = 1;
    public static final int TYPE_CREATED = 8;
    public static final int TYPE_DIE = 4;
    public static final int TYPE_SERVICE = 2;

    void onForegroundActivitiesChanged(int i, int i2, boolean z, String str, String str2, ComponentName componentName) throws RemoteException;

    void onForegroundServicesChanged(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void onProcessCreated(int i, int i2, String str, String str2) throws RemoteException;

    void onProcessDied(int i, int i2, String str, String str2) throws RemoteException;

    public static class Default implements IVivoProcessObserver {
        @Override // android.app.IVivoProcessObserver
        public void onForegroundActivitiesChanged(int pid, int uid, boolean foregroundActivities, String packageName, String processName, ComponentName cpn) throws RemoteException {
        }

        @Override // android.app.IVivoProcessObserver
        public void onForegroundServicesChanged(int pid, int uid, int serviceTypes, String packageName, String processName) throws RemoteException {
        }

        @Override // android.app.IVivoProcessObserver
        public void onProcessDied(int pid, int uid, String packageName, String processName) throws RemoteException {
        }

        @Override // android.app.IVivoProcessObserver
        public void onProcessCreated(int pid, int uid, String packageName, String processName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoProcessObserver {
        static final int TRANSACTION_onForegroundActivitiesChanged = 1;
        static final int TRANSACTION_onForegroundServicesChanged = 2;
        static final int TRANSACTION_onProcessCreated = 4;
        static final int TRANSACTION_onProcessDied = 3;

        public Stub() {
            attachInterface(this, IVivoProcessObserver.DESCRIPTOR);
        }

        public static IVivoProcessObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoProcessObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoProcessObserver)) {
                return (IVivoProcessObserver) iin;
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
                    return "onForegroundActivitiesChanged";
                case 2:
                    return "onForegroundServicesChanged";
                case 3:
                    return "onProcessDied";
                case 4:
                    return "onProcessCreated";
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
                data.enforceInterface(IVivoProcessObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoProcessObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    String _arg3 = data.readString();
                    String _arg4 = data.readString();
                    ComponentName _arg5 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    onForegroundActivitiesChanged(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    String _arg32 = data.readString();
                    String _arg42 = data.readString();
                    data.enforceNoDataAvail();
                    onForegroundServicesChanged(_arg02, _arg12, _arg22, _arg32, _arg42);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    String _arg23 = data.readString();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    onProcessDied(_arg03, _arg13, _arg23, _arg33);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    String _arg24 = data.readString();
                    String _arg34 = data.readString();
                    data.enforceNoDataAvail();
                    onProcessCreated(_arg04, _arg14, _arg24, _arg34);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoProcessObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoProcessObserver.DESCRIPTOR;
            }

            @Override // android.app.IVivoProcessObserver
            public void onForegroundActivitiesChanged(int pid, int uid, boolean foregroundActivities, String packageName, String processName, ComponentName cpn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoProcessObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeBoolean(foregroundActivities);
                    _data.writeString(packageName);
                    _data.writeString(processName);
                    _data.writeTypedObject(cpn, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IVivoProcessObserver
            public void onForegroundServicesChanged(int pid, int uid, int serviceTypes, String packageName, String processName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoProcessObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeInt(serviceTypes);
                    _data.writeString(packageName);
                    _data.writeString(processName);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IVivoProcessObserver
            public void onProcessDied(int pid, int uid, String packageName, String processName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoProcessObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeString(processName);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IVivoProcessObserver
            public void onProcessCreated(int pid, int uid, String packageName, String processName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoProcessObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeString(processName);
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
