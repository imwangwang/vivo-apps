package vivo.app.vivocast;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ITransitionCompatCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.ITransitionCompatCallback";

    void onAnimEnable(boolean z) throws RemoteException;

    void onCastEnd() throws RemoteException;

    void onDisplayAdded(int i) throws RemoteException;

    public static class Default implements ITransitionCompatCallback {
        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onDisplayAdded(int displayId) throws RemoteException {
        }

        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onCastEnd() throws RemoteException {
        }

        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onAnimEnable(boolean enable) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITransitionCompatCallback {
        static final int TRANSACTION_onAnimEnable = 3;
        static final int TRANSACTION_onCastEnd = 2;
        static final int TRANSACTION_onDisplayAdded = 1;

        public Stub() {
            attachInterface(this, ITransitionCompatCallback.DESCRIPTOR);
        }

        public static ITransitionCompatCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITransitionCompatCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ITransitionCompatCallback)) {
                return (ITransitionCompatCallback) iin;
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
                    return "onDisplayAdded";
                case 2:
                    return "onCastEnd";
                case 3:
                    return "onAnimEnable";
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
                data.enforceInterface(ITransitionCompatCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITransitionCompatCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onDisplayAdded(_arg0);
                    return true;
                case 2:
                    onCastEnd();
                    return true;
                case 3:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onAnimEnable(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITransitionCompatCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITransitionCompatCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onDisplayAdded(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionCompatCallback.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onCastEnd() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionCompatCallback.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onAnimEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITransitionCompatCallback.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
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
