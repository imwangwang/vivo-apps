package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IExynosDisplaySolutionManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IExynosDisplaySolutionManager";

    void setDisplayFeature(String str, int i, int i2, String str2) throws RemoteException;

    public static class Default implements IExynosDisplaySolutionManager {
        @Override // vivo.common.IExynosDisplaySolutionManager
        public void setDisplayFeature(String arg0, int arg1, int arg2, String arg3) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IExynosDisplaySolutionManager {
        static final int TRANSACTION_setDisplayFeature = 1;

        public Stub() {
            attachInterface(this, IExynosDisplaySolutionManager.DESCRIPTOR);
        }

        public static IExynosDisplaySolutionManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IExynosDisplaySolutionManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IExynosDisplaySolutionManager)) {
                return (IExynosDisplaySolutionManager) iin;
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
                    return "setDisplayFeature";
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
                data.enforceInterface(IExynosDisplaySolutionManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IExynosDisplaySolutionManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    setDisplayFeature(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IExynosDisplaySolutionManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IExynosDisplaySolutionManager.DESCRIPTOR;
            }

            @Override // vivo.common.IExynosDisplaySolutionManager
            public void setDisplayFeature(String arg0, int arg1, int arg2, String arg3) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExynosDisplaySolutionManager.DESCRIPTOR);
                    _data.writeString(arg0);
                    _data.writeInt(arg1);
                    _data.writeInt(arg2);
                    _data.writeString(arg3);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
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
