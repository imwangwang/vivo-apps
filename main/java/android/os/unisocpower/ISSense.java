package android.os.unisocpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.unisocpower.ISceneStatsNotifier;
import java.util.List;

/* loaded from: classes3.dex */
public interface ISSense extends IInterface {
    public static final String DESCRIPTOR = "android.os.unisocpower.ISSense";

    List<Scene> getCurrentScene() throws RemoteException;

    void registerSceneStatsNotifier(ISceneStatsNotifier iSceneStatsNotifier, int i) throws RemoteException;

    void reportData(int i, int i2, int i3, int i4, int i5) throws RemoteException;

    void unregisterSceneStatsNotifier(ISceneStatsNotifier iSceneStatsNotifier, int i) throws RemoteException;

    public static class Default implements ISSense {
        @Override // android.os.unisocpower.ISSense
        public void reportData(int type, int data1, int data2, int data3, int data4) throws RemoteException {
        }

        @Override // android.os.unisocpower.ISSense
        public List<Scene> getCurrentScene() throws RemoteException {
            return null;
        }

        @Override // android.os.unisocpower.ISSense
        public void registerSceneStatsNotifier(ISceneStatsNotifier callback, int type) throws RemoteException {
        }

        @Override // android.os.unisocpower.ISSense
        public void unregisterSceneStatsNotifier(ISceneStatsNotifier callback, int type) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISSense {
        static final int TRANSACTION_getCurrentScene = 2;
        static final int TRANSACTION_registerSceneStatsNotifier = 3;
        static final int TRANSACTION_reportData = 1;
        static final int TRANSACTION_unregisterSceneStatsNotifier = 4;

        public Stub() {
            attachInterface(this, ISSense.DESCRIPTOR);
        }

        public static ISSense asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISSense.DESCRIPTOR);
            if (iin != null && (iin instanceof ISSense)) {
                return (ISSense) iin;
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
                    return "reportData";
                case 2:
                    return "getCurrentScene";
                case 3:
                    return "registerSceneStatsNotifier";
                case 4:
                    return "unregisterSceneStatsNotifier";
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
                data.enforceInterface(ISSense.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISSense.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    reportData(_arg0, _arg1, _arg2, _arg3, _arg4);
                    return true;
                case 2:
                    List<Scene> _result = getCurrentScene();
                    reply.writeNoException();
                    reply.writeTypedList(_result, 1);
                    return true;
                case 3:
                    ISceneStatsNotifier _arg02 = ISceneStatsNotifier.Stub.asInterface(data.readStrongBinder());
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    registerSceneStatsNotifier(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 4:
                    ISceneStatsNotifier _arg03 = ISceneStatsNotifier.Stub.asInterface(data.readStrongBinder());
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterSceneStatsNotifier(_arg03, _arg13);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISSense {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISSense.DESCRIPTOR;
            }

            @Override // android.os.unisocpower.ISSense
            public void reportData(int type, int data1, int data2, int data3, int data4) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISSense.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(data1);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.ISSense
            public List<Scene> getCurrentScene() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISSense.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    List<Scene> _result = _reply.createTypedArrayList(Scene.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.ISSense
            public void registerSceneStatsNotifier(ISceneStatsNotifier callback, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISSense.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(type);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.ISSense
            public void unregisterSceneStatsNotifier(ISceneStatsNotifier callback, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISSense.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(type);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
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
