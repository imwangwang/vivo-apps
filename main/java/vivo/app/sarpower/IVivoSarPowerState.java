package vivo.app.sarpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoSarPowerState extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.sarpower.IVivoSarPowerState";

    void monitorGameMode() throws RemoteException;

    void monitorSatelliteMode() throws RemoteException;

    void registerProximity() throws RemoteException;

    void registerSarSensor() throws RemoteException;

    void registerSarSensorSarA() throws RemoteException;

    void registerSarSensorSarB() throws RemoteException;

    void registerStepCounter() throws RemoteException;

    int sarPowerSwitchEnable(int i) throws RemoteException;

    void setAudioCallBack() throws RemoteException;

    public static class Default implements IVivoSarPowerState {
        @Override // vivo.app.sarpower.IVivoSarPowerState
        public int sarPowerSwitchEnable(int enable) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void registerProximity() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void registerSarSensor() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void registerSarSensorSarA() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void registerSarSensorSarB() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void setAudioCallBack() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void monitorGameMode() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void registerStepCounter() throws RemoteException {
        }

        @Override // vivo.app.sarpower.IVivoSarPowerState
        public void monitorSatelliteMode() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSarPowerState {
        static final int TRANSACTION_monitorGameMode = 7;
        static final int TRANSACTION_monitorSatelliteMode = 9;
        static final int TRANSACTION_registerProximity = 2;
        static final int TRANSACTION_registerSarSensor = 3;
        static final int TRANSACTION_registerSarSensorSarA = 4;
        static final int TRANSACTION_registerSarSensorSarB = 5;
        static final int TRANSACTION_registerStepCounter = 8;
        static final int TRANSACTION_sarPowerSwitchEnable = 1;
        static final int TRANSACTION_setAudioCallBack = 6;

        public Stub() {
            attachInterface(this, IVivoSarPowerState.DESCRIPTOR);
        }

        public static IVivoSarPowerState asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSarPowerState.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSarPowerState)) {
                return (IVivoSarPowerState) iin;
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
                    return "sarPowerSwitchEnable";
                case 2:
                    return "registerProximity";
                case 3:
                    return "registerSarSensor";
                case 4:
                    return "registerSarSensorSarA";
                case 5:
                    return "registerSarSensorSarB";
                case 6:
                    return "setAudioCallBack";
                case 7:
                    return "monitorGameMode";
                case 8:
                    return "registerStepCounter";
                case 9:
                    return "monitorSatelliteMode";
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
                data.enforceInterface(IVivoSarPowerState.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSarPowerState.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = sarPowerSwitchEnable(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    registerProximity();
                    reply.writeNoException();
                    return true;
                case 3:
                    registerSarSensor();
                    reply.writeNoException();
                    return true;
                case 4:
                    registerSarSensorSarA();
                    reply.writeNoException();
                    return true;
                case 5:
                    registerSarSensorSarB();
                    reply.writeNoException();
                    return true;
                case 6:
                    setAudioCallBack();
                    reply.writeNoException();
                    return true;
                case 7:
                    monitorGameMode();
                    reply.writeNoException();
                    return true;
                case 8:
                    registerStepCounter();
                    reply.writeNoException();
                    return true;
                case 9:
                    monitorSatelliteMode();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSarPowerState {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSarPowerState.DESCRIPTOR;
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public int sarPowerSwitchEnable(int enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    _data.writeInt(enable);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void registerProximity() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void registerSarSensor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void registerSarSensorSarA() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void registerSarSensorSarB() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void setAudioCallBack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void monitorGameMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void registerStepCounter() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.sarpower.IVivoSarPowerState
            public void monitorSatelliteMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoSarPowerState.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 8;
        }
    }
}
