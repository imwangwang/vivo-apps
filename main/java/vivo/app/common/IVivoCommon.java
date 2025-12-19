package vivo.app.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoCommon extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.common.IVivoCommon";

    String doCommonJob(String str) throws RemoteException;

    void ping(String str) throws RemoteException;

    public static class Default implements IVivoCommon {
        @Override // vivo.app.common.IVivoCommon
        public void ping(String msg) throws RemoteException {
        }

        @Override // vivo.app.common.IVivoCommon
        public String doCommonJob(String msg) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoCommon {
        static final int TRANSACTION_doCommonJob = 2;
        static final int TRANSACTION_ping = 1;

        public Stub() {
            attachInterface(this, IVivoCommon.DESCRIPTOR);
        }

        public static IVivoCommon asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoCommon.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoCommon)) {
                return (IVivoCommon) iin;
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
                    return "ping";
                case 2:
                    return "doCommonJob";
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
                data.enforceInterface(IVivoCommon.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoCommon.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    ping(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    String _result = doCommonJob(_arg02);
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoCommon {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoCommon.DESCRIPTOR;
            }

            @Override // vivo.app.common.IVivoCommon
            public void ping(String msg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCommon.DESCRIPTOR);
                    _data.writeString(msg);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.common.IVivoCommon
            public String doCommonJob(String msg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCommon.DESCRIPTOR);
                    _data.writeString(msg);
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
