package vivo.app.engineerutile;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IBBKEngineerUtileService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.engineerutile.IBBKEngineerUtileService";

    int isServiceWork(String str) throws RemoteException;

    public static class Default implements IBBKEngineerUtileService {
        @Override // vivo.app.engineerutile.IBBKEngineerUtileService
        public int isServiceWork(String serviceName) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IBBKEngineerUtileService {
        static final int TRANSACTION_isServiceWork = 1;

        public Stub() {
            attachInterface(this, IBBKEngineerUtileService.DESCRIPTOR);
        }

        public static IBBKEngineerUtileService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBBKEngineerUtileService.DESCRIPTOR);
            if (iin != null && (iin instanceof IBBKEngineerUtileService)) {
                return (IBBKEngineerUtileService) iin;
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
                    return "isServiceWork";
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
                data.enforceInterface(IBBKEngineerUtileService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBBKEngineerUtileService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = isServiceWork(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IBBKEngineerUtileService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBBKEngineerUtileService.DESCRIPTOR;
            }

            @Override // vivo.app.engineerutile.IBBKEngineerUtileService
            public int isServiceWork(String serviceName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBBKEngineerUtileService.DESCRIPTOR);
                    _data.writeString(serviceName);
                    this.mRemote.transact(1, _data, _reply, 0);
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
            return 0;
        }
    }
}
