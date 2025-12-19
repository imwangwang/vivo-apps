package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoWifiViewManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IVivoWifiViewManager";

    void init(String str) throws RemoteException;

    void onActivityPause(String str) throws RemoteException;

    void onActivityResume(String str) throws RemoteException;

    public static class Default implements IVivoWifiViewManager {
        @Override // vivo.common.IVivoWifiViewManager
        public void init(String pkg) throws RemoteException {
        }

        @Override // vivo.common.IVivoWifiViewManager
        public void onActivityResume(String a) throws RemoteException {
        }

        @Override // vivo.common.IVivoWifiViewManager
        public void onActivityPause(String a) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoWifiViewManager {
        static final int TRANSACTION_init = 1;
        static final int TRANSACTION_onActivityPause = 3;
        static final int TRANSACTION_onActivityResume = 2;

        public Stub() {
            attachInterface(this, IVivoWifiViewManager.DESCRIPTOR);
        }

        public static IVivoWifiViewManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoWifiViewManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoWifiViewManager)) {
                return (IVivoWifiViewManager) iin;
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
                    return "init";
                case 2:
                    return "onActivityResume";
                case 3:
                    return "onActivityPause";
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
                data.enforceInterface(IVivoWifiViewManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoWifiViewManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    init(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    onActivityResume(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    onActivityPause(_arg03);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoWifiViewManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoWifiViewManager.DESCRIPTOR;
            }

            @Override // vivo.common.IVivoWifiViewManager
            public void init(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoWifiViewManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoWifiViewManager
            public void onActivityResume(String a) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoWifiViewManager.DESCRIPTOR);
                    _data.writeString(a);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoWifiViewManager
            public void onActivityPause(String a) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoWifiViewManager.DESCRIPTOR);
                    _data.writeString(a);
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
