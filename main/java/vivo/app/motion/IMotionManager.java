package vivo.app.motion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface IMotionManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.motion.IMotionManager";

    List getClients() throws RemoteException;

    int register(String str, String str2, String str3, IBinder iBinder) throws RemoteException;

    int unregister(String str) throws RemoteException;

    public static class Default implements IMotionManager {
        @Override // vivo.app.motion.IMotionManager
        public int register(String clientId, String callingPackageName, String type, IBinder cb) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.motion.IMotionManager
        public int unregister(String clientId) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.motion.IMotionManager
        public List getClients() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMotionManager {
        static final int TRANSACTION_getClients = 3;
        static final int TRANSACTION_register = 1;
        static final int TRANSACTION_unregister = 2;

        public Stub() {
            attachInterface(this, IMotionManager.DESCRIPTOR);
        }

        public static IMotionManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMotionManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IMotionManager)) {
                return (IMotionManager) iin;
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
                    return "register";
                case 2:
                    return "unregister";
                case 3:
                    return "getClients";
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
                data.enforceInterface(IMotionManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMotionManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    IBinder _arg3 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result = register(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    int _result2 = unregister(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    List _result3 = getClients();
                    reply.writeNoException();
                    reply.writeList(_result3);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IMotionManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMotionManager.DESCRIPTOR;
            }

            @Override // vivo.app.motion.IMotionManager
            public int register(String clientId, String callingPackageName, String type, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMotionManager.DESCRIPTOR);
                    _data.writeString(clientId);
                    _data.writeString(callingPackageName);
                    _data.writeString(type);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.motion.IMotionManager
            public int unregister(String clientId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMotionManager.DESCRIPTOR);
                    _data.writeString(clientId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.motion.IMotionManager
            public List getClients() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMotionManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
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
