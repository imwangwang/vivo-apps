package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface ITaskChangeListener extends IInterface {
    public static final String DESCRIPTOR = "android.app.ITaskChangeListener";

    void onTaskChanged() throws RemoteException;

    public static class Default implements ITaskChangeListener {
        @Override // android.app.ITaskChangeListener
        public void onTaskChanged() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITaskChangeListener {
        static final int TRANSACTION_onTaskChanged = 1;

        public Stub() {
            attachInterface(this, ITaskChangeListener.DESCRIPTOR);
        }

        public static ITaskChangeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITaskChangeListener.DESCRIPTOR);
            if (iin != null && (iin instanceof ITaskChangeListener)) {
                return (ITaskChangeListener) iin;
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
                    return "onTaskChanged";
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
                data.enforceInterface(ITaskChangeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITaskChangeListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onTaskChanged();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITaskChangeListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITaskChangeListener.DESCRIPTOR;
            }

            @Override // android.app.ITaskChangeListener
            public void onTaskChanged() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITaskChangeListener.DESCRIPTOR);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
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
