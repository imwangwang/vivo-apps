package vivo.app.vivocast;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoActivityObserver extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoActivityObserver";

    void activityDied(int i, int i2, String str) throws RemoteException;

    void activityDisplayChanged(int i, int i2, ComponentName componentName, int i3, boolean z) throws RemoteException;

    void activityFinished(int i, int i2, ComponentName componentName, int i3) throws RemoteException;

    void activityPaused(int i, int i2, ComponentName componentName, int i3) throws RemoteException;

    void activityResumed(int i, int i2, ComponentName componentName, int i3) throws RemoteException;

    public static class Default implements IVivoActivityObserver {
        @Override // vivo.app.vivocast.IVivoActivityObserver
        public void activityResumed(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoActivityObserver
        public void activityPaused(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoActivityObserver
        public void activityFinished(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoActivityObserver
        public void activityDied(int pid, int uid, String processName) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoActivityObserver
        public void activityDisplayChanged(int pid, int uid, ComponentName componentName, int displayId, boolean add) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoActivityObserver {
        static final int TRANSACTION_activityDied = 4;
        static final int TRANSACTION_activityDisplayChanged = 5;
        static final int TRANSACTION_activityFinished = 3;
        static final int TRANSACTION_activityPaused = 2;
        static final int TRANSACTION_activityResumed = 1;

        public Stub() {
            attachInterface(this, IVivoActivityObserver.DESCRIPTOR);
        }

        public static IVivoActivityObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoActivityObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoActivityObserver)) {
                return (IVivoActivityObserver) iin;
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
                    return "activityResumed";
                case 2:
                    return "activityPaused";
                case 3:
                    return "activityFinished";
                case 4:
                    return "activityDied";
                case 5:
                    return "activityDisplayChanged";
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
                data.enforceInterface(IVivoActivityObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoActivityObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    ComponentName _arg2 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    activityResumed(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    ComponentName _arg22 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    activityPaused(_arg02, _arg12, _arg22, _arg32);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    ComponentName _arg23 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg33 = data.readInt();
                    data.enforceNoDataAvail();
                    activityFinished(_arg03, _arg13, _arg23, _arg33);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    activityDied(_arg04, _arg14, _arg24);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    ComponentName _arg25 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg34 = data.readInt();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    activityDisplayChanged(_arg05, _arg15, _arg25, _arg34, _arg4);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoActivityObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoActivityObserver.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoActivityObserver
            public void activityResumed(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoActivityObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeTypedObject(componentName, 0);
                    _data.writeInt(displayId);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoActivityObserver
            public void activityPaused(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoActivityObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeTypedObject(componentName, 0);
                    _data.writeInt(displayId);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoActivityObserver
            public void activityFinished(int pid, int uid, ComponentName componentName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoActivityObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeTypedObject(componentName, 0);
                    _data.writeInt(displayId);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoActivityObserver
            public void activityDied(int pid, int uid, String processName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoActivityObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeString(processName);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoActivityObserver
            public void activityDisplayChanged(int pid, int uid, ComponentName componentName, int displayId, boolean add) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoActivityObserver.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeTypedObject(componentName, 0);
                    _data.writeInt(displayId);
                    _data.writeBoolean(add);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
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
