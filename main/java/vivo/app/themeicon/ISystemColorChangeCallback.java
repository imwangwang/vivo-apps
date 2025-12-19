package vivo.app.themeicon;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ISystemColorChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.themeicon.ISystemColorChangeCallback";

    int getUserId() throws RemoteException;

    void onSystemColorChanged(int i, int i2, int i3) throws RemoteException;

    void setUserId(int i) throws RemoteException;

    public static class Default implements ISystemColorChangeCallback {
        @Override // vivo.app.themeicon.ISystemColorChangeCallback
        public void onSystemColorChanged(int mode, int primaryColor, int secondaryColor) throws RemoteException {
        }

        @Override // vivo.app.themeicon.ISystemColorChangeCallback
        public void setUserId(int userId) throws RemoteException {
        }

        @Override // vivo.app.themeicon.ISystemColorChangeCallback
        public int getUserId() throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISystemColorChangeCallback {
        static final int TRANSACTION_getUserId = 3;
        static final int TRANSACTION_onSystemColorChanged = 1;
        static final int TRANSACTION_setUserId = 2;

        public Stub() {
            attachInterface(this, ISystemColorChangeCallback.DESCRIPTOR);
        }

        public static ISystemColorChangeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISystemColorChangeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISystemColorChangeCallback)) {
                return (ISystemColorChangeCallback) iin;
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
                    return "onSystemColorChanged";
                case 2:
                    return "setUserId";
                case 3:
                    return "getUserId";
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
                data.enforceInterface(ISystemColorChangeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISystemColorChangeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onSystemColorChanged(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    setUserId(_arg02);
                    return true;
                case 3:
                    int _result = getUserId();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISystemColorChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISystemColorChangeCallback.DESCRIPTOR;
            }

            @Override // vivo.app.themeicon.ISystemColorChangeCallback
            public void onSystemColorChanged(int mode, int primaryColor, int secondaryColor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemColorChangeCallback.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeInt(primaryColor);
                    _data.writeInt(secondaryColor);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.ISystemColorChangeCallback
            public void setUserId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemColorChangeCallback.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.ISystemColorChangeCallback
            public int getUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemColorChangeCallback.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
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
            return 2;
        }
    }
}
