package vivo.app.security;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoSensorPrivacyService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.security.IVivoSensorPrivacyService";

    boolean isSOSOngoing() throws RemoteException;

    boolean isStealthModeSensorPrivacyEnabled(int i, String str) throws RemoteException;

    void notifySOSState(int i, boolean z) throws RemoteException;

    void setSensroPrivacyByCar(int i, boolean z) throws RemoteException;

    public static class Default implements IVivoSensorPrivacyService {
        @Override // vivo.app.security.IVivoSensorPrivacyService
        public boolean isStealthModeSensorPrivacyEnabled(int sensor, String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoSensorPrivacyService
        public void notifySOSState(int userId, boolean state) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoSensorPrivacyService
        public void setSensroPrivacyByCar(int sensor, boolean enabled) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoSensorPrivacyService
        public boolean isSOSOngoing() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSensorPrivacyService {
        static final int TRANSACTION_isSOSOngoing = 4;
        static final int TRANSACTION_isStealthModeSensorPrivacyEnabled = 1;
        static final int TRANSACTION_notifySOSState = 2;
        static final int TRANSACTION_setSensroPrivacyByCar = 3;

        public Stub() {
            attachInterface(this, IVivoSensorPrivacyService.DESCRIPTOR);
        }

        public static IVivoSensorPrivacyService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSensorPrivacyService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSensorPrivacyService)) {
                return (IVivoSensorPrivacyService) iin;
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
                    return "isStealthModeSensorPrivacyEnabled";
                case 2:
                    return "notifySOSState";
                case 3:
                    return "setSensroPrivacyByCar";
                case 4:
                    return "isSOSOngoing";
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
                data.enforceInterface(IVivoSensorPrivacyService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSensorPrivacyService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = isStealthModeSensorPrivacyEnabled(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifySOSState(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    boolean _arg13 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSensroPrivacyByCar(_arg03, _arg13);
                    reply.writeNoException();
                    return true;
                case 4:
                    boolean _result2 = isSOSOngoing();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSensorPrivacyService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSensorPrivacyService.DESCRIPTOR;
            }

            @Override // vivo.app.security.IVivoSensorPrivacyService
            public boolean isStealthModeSensorPrivacyEnabled(int sensor, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorPrivacyService.DESCRIPTOR);
                    _data.writeInt(sensor);
                    _data.writeString(packageName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoSensorPrivacyService
            public void notifySOSState(int userId, boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorPrivacyService.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(state);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoSensorPrivacyService
            public void setSensroPrivacyByCar(int sensor, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorPrivacyService.DESCRIPTOR);
                    _data.writeInt(sensor);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoSensorPrivacyService
            public boolean isSOSOngoing() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSensorPrivacyService.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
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
            return 3;
        }
    }
}
