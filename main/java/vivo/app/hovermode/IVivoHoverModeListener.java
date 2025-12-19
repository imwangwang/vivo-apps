package vivo.app.hovermode;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoHoverModeListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.hovermode.IVivoHoverModeListener";

    void onGlobalVisibleChanged(boolean z) throws RemoteException;

    void onStateChanged(boolean z, String str, String str2) throws RemoteException;

    public static class Default implements IVivoHoverModeListener {
        @Override // vivo.app.hovermode.IVivoHoverModeListener
        public void onGlobalVisibleChanged(boolean visible) throws RemoteException {
        }

        @Override // vivo.app.hovermode.IVivoHoverModeListener
        public void onStateChanged(boolean hover, String packageName, String activityName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoHoverModeListener {
        static final int TRANSACTION_onGlobalVisibleChanged = 1;
        static final int TRANSACTION_onStateChanged = 2;

        public Stub() {
            attachInterface(this, IVivoHoverModeListener.DESCRIPTOR);
        }

        public static IVivoHoverModeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoHoverModeListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoHoverModeListener)) {
                return (IVivoHoverModeListener) iin;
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
                    return "onGlobalVisibleChanged";
                case 2:
                    return "onStateChanged";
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
                data.enforceInterface(IVivoHoverModeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoHoverModeListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onGlobalVisibleChanged(_arg0);
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    onStateChanged(_arg02, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoHoverModeListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoHoverModeListener.DESCRIPTOR;
            }

            @Override // vivo.app.hovermode.IVivoHoverModeListener
            public void onGlobalVisibleChanged(boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoHoverModeListener.DESCRIPTOR);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.hovermode.IVivoHoverModeListener
            public void onStateChanged(boolean hover, String packageName, String activityName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoHoverModeListener.DESCRIPTOR);
                    _data.writeBoolean(hover);
                    _data.writeString(packageName);
                    _data.writeString(activityName);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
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
