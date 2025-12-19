package vivo.app.sensorhub;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoSensorHub extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.sensorhub.IVivoSensorHub";

    void notifyRealHardwareBrightness(int i) throws RemoteException;

    void notifySensorActiveInfo(int i, int i2) throws RemoteException;

    void notifySensorRegisterInfo(String str, int i, int i2) throws RemoteException;

    public static class Default implements IVivoSensorHub {
        @Override // vivo.app.sensorhub.IVivoSensorHub
        public void notifySensorActiveInfo(int type, int enable) throws RemoteException {
        }

        @Override // vivo.app.sensorhub.IVivoSensorHub
        public void notifySensorRegisterInfo(String pkg, int type, int enable) throws RemoteException {
        }

        @Override // vivo.app.sensorhub.IVivoSensorHub
        public void notifyRealHardwareBrightness(int br) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSensorHub {
        static final int TRANSACTION_notifyRealHardwareBrightness = 3;
        static final int TRANSACTION_notifySensorActiveInfo = 1;
        static final int TRANSACTION_notifySensorRegisterInfo = 2;

        public Stub() {
            attachInterface(this, IVivoSensorHub.DESCRIPTOR);
        }

        public static IVivoSensorHub asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSensorHub.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSensorHub)) {
                return (IVivoSensorHub) iin;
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
                    return "notifySensorActiveInfo";
                case 2:
                    return "notifySensorRegisterInfo";
                case 3:
                    return "notifyRealHardwareBrightness";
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
                data.enforceInterface(IVivoSensorHub.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSensorHub.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    notifySensorActiveInfo(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    notifySensorRegisterInfo(_arg02, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyRealHardwareBrightness(_arg03);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSensorHub {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSensorHub.DESCRIPTOR;
            }

            @Override // vivo.app.sensorhub.IVivoSensorHub
            public void notifySensorActiveInfo(int type, int enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorHub.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(enable);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sensorhub.IVivoSensorHub
            public void notifySensorRegisterInfo(String pkg, int type, int enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorHub.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(type);
                    _data.writeInt(enable);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sensorhub.IVivoSensorHub
            public void notifyRealHardwareBrightness(int br) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorHub.DESCRIPTOR);
                    _data.writeInt(br);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 2;
        }
    }
}
