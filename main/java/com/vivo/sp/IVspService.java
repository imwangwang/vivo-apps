package com.vivo.sp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVspService extends IInterface {
    public static final String DESCRIPTOR = "com.vivo.sp.IVspService";

    int createInvariantProfile(String str, String str2, String str3, String str4) throws RemoteException;

    public static class Default implements IVspService {
        @Override // com.vivo.sp.IVspService
        public int createInvariantProfile(String oldBaseCodePath, String newBaseCodePath, String packageName, String refProfPath) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVspService {
        static final int TRANSACTION_createInvariantProfile = 1;

        public Stub() {
            attachInterface(this, IVspService.DESCRIPTOR);
        }

        public static IVspService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVspService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVspService)) {
                return (IVspService) iin;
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
                    return "createInvariantProfile";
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
                data.enforceInterface(IVspService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVspService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = createInvariantProfile(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVspService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVspService.DESCRIPTOR;
            }

            @Override // com.vivo.sp.IVspService
            public int createInvariantProfile(String oldBaseCodePath, String newBaseCodePath, String packageName, String refProfPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVspService.DESCRIPTOR);
                    _data.writeString(oldBaseCodePath);
                    _data.writeString(newBaseCodePath);
                    _data.writeString(packageName);
                    _data.writeString(refProfPath);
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
