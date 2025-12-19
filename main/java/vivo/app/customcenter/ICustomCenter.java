package vivo.app.customcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ICustomCenter extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.customcenter.ICustomCenter";

    String getVersion() throws RemoteException;

    IBinder queryBinder(int i) throws RemoteException;

    public static class Default implements ICustomCenter {
        @Override // vivo.app.customcenter.ICustomCenter
        public IBinder queryBinder(int binderCode) throws RemoteException {
            return null;
        }

        @Override // vivo.app.customcenter.ICustomCenter
        public String getVersion() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICustomCenter {
        static final int TRANSACTION_getVersion = 2;
        static final int TRANSACTION_queryBinder = 1;

        public Stub() {
            attachInterface(this, ICustomCenter.DESCRIPTOR);
        }

        public static ICustomCenter asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICustomCenter.DESCRIPTOR);
            if (iin != null && (iin instanceof ICustomCenter)) {
                return (ICustomCenter) iin;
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
                    return "queryBinder";
                case 2:
                    return "getVersion";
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
                data.enforceInterface(ICustomCenter.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICustomCenter.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    IBinder _result = queryBinder(_arg0);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result);
                    return true;
                case 2:
                    String _result2 = getVersion();
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ICustomCenter {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICustomCenter.DESCRIPTOR;
            }

            @Override // vivo.app.customcenter.ICustomCenter
            public IBinder queryBinder(int binderCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomCenter.DESCRIPTOR);
                    _data.writeInt(binderCode);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.customcenter.ICustomCenter
            public String getVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomCenter.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 1;
        }
    }
}
