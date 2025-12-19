package com.vivo.appstatistic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface IAppTopUsageManager extends IInterface {
    public static final String DESCRIPTOR = "com.vivo.appstatistic.IAppTopUsageManager";

    List<String> getTopFgCountList(int i) throws RemoteException;

    List<String> getTopFgTimeList(int i) throws RemoteException;

    public static class Default implements IAppTopUsageManager {
        @Override // com.vivo.appstatistic.IAppTopUsageManager
        public List<String> getTopFgCountList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppTopUsageManager
        public List<String> getTopFgTimeList(int n) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppTopUsageManager {
        static final int TRANSACTION_getTopFgCountList = 1;
        static final int TRANSACTION_getTopFgTimeList = 2;

        public Stub() {
            attachInterface(this, IAppTopUsageManager.DESCRIPTOR);
        }

        public static IAppTopUsageManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppTopUsageManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppTopUsageManager)) {
                return (IAppTopUsageManager) iin;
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
                    return "getTopFgCountList";
                case 2:
                    return "getTopFgTimeList";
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
                data.enforceInterface(IAppTopUsageManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppTopUsageManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result = getTopFgCountList(_arg0);
                    reply.writeNoException();
                    reply.writeStringList(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result2 = getTopFgTimeList(_arg02);
                    reply.writeNoException();
                    reply.writeStringList(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAppTopUsageManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppTopUsageManager.DESCRIPTOR;
            }

            @Override // com.vivo.appstatistic.IAppTopUsageManager
            public List<String> getTopFgCountList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppTopUsageManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppTopUsageManager
            public List<String> getTopFgTimeList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppTopUsageManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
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
