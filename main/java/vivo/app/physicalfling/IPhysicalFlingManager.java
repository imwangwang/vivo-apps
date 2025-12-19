package vivo.app.physicalfling;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IPhysicalFlingManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.physicalfling.IPhysicalFlingManager";

    boolean isSupportPhysicalFling(String str) throws RemoteException;

    public static class Default implements IPhysicalFlingManager {
        @Override // vivo.app.physicalfling.IPhysicalFlingManager
        public boolean isSupportPhysicalFling(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPhysicalFlingManager {
        static final int TRANSACTION_isSupportPhysicalFling = 1;

        public Stub() {
            attachInterface(this, IPhysicalFlingManager.DESCRIPTOR);
        }

        public static IPhysicalFlingManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPhysicalFlingManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IPhysicalFlingManager)) {
                return (IPhysicalFlingManager) iin;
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
                    return "isSupportPhysicalFling";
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
                data.enforceInterface(IPhysicalFlingManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPhysicalFlingManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = isSupportPhysicalFling(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPhysicalFlingManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPhysicalFlingManager.DESCRIPTOR;
            }

            @Override // vivo.app.physicalfling.IPhysicalFlingManager
            public boolean isSupportPhysicalFling(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPhysicalFlingManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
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
