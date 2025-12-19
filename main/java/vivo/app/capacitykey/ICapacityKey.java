package vivo.app.capacitykey;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ICapacityKey extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.capacitykey.ICapacityKey";

    void CapacityLcdBacklightStateSet(boolean z) throws RemoteException;

    void notifyCapacityState(String str) throws RemoteException;

    int setSensitivity(int i, int i2) throws RemoteException;

    void transCapacityInfo(String str) throws RemoteException;

    public static class Default implements ICapacityKey {
        @Override // vivo.app.capacitykey.ICapacityKey
        public int setSensitivity(int index, int sensitivity) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.capacitykey.ICapacityKey
        public void CapacityLcdBacklightStateSet(boolean isScreenOn) throws RemoteException {
        }

        @Override // vivo.app.capacitykey.ICapacityKey
        public void transCapacityInfo(String CapacityInfo) throws RemoteException {
        }

        @Override // vivo.app.capacitykey.ICapacityKey
        public void notifyCapacityState(String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICapacityKey {
        static final int TRANSACTION_CapacityLcdBacklightStateSet = 2;
        static final int TRANSACTION_notifyCapacityState = 4;
        static final int TRANSACTION_setSensitivity = 1;
        static final int TRANSACTION_transCapacityInfo = 3;

        public Stub() {
            attachInterface(this, ICapacityKey.DESCRIPTOR);
        }

        public static ICapacityKey asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICapacityKey.DESCRIPTOR);
            if (iin != null && (iin instanceof ICapacityKey)) {
                return (ICapacityKey) iin;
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
                    return "setSensitivity";
                case 2:
                    return "CapacityLcdBacklightStateSet";
                case 3:
                    return "transCapacityInfo";
                case 4:
                    return "notifyCapacityState";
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
                data.enforceInterface(ICapacityKey.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICapacityKey.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = setSensitivity(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    CapacityLcdBacklightStateSet(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    transCapacityInfo(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    notifyCapacityState(_arg04);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ICapacityKey {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICapacityKey.DESCRIPTOR;
            }

            @Override // vivo.app.capacitykey.ICapacityKey
            public int setSensitivity(int index, int sensitivity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICapacityKey.DESCRIPTOR);
                    _data.writeInt(index);
                    _data.writeInt(sensitivity);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.capacitykey.ICapacityKey
            public void CapacityLcdBacklightStateSet(boolean isScreenOn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICapacityKey.DESCRIPTOR);
                    _data.writeBoolean(isScreenOn);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.capacitykey.ICapacityKey
            public void transCapacityInfo(String CapacityInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICapacityKey.DESCRIPTOR);
                    _data.writeString(CapacityInfo);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.capacitykey.ICapacityKey
            public void notifyCapacityState(String str) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICapacityKey.DESCRIPTOR);
                    _data.writeString(str);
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
