package vivo.app.nightmode;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface INightModeAppConfigChangeCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.nightmode.INightModeAppConfigChangeCallback";

    void onNightModeAppStateChanged(String str, boolean z) throws RemoteException;

    public static class Default implements INightModeAppConfigChangeCallback {
        @Override // vivo.app.nightmode.INightModeAppConfigChangeCallback
        public void onNightModeAppStateChanged(String appName, boolean isNightModeOn) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements INightModeAppConfigChangeCallback {
        static final int TRANSACTION_onNightModeAppStateChanged = 1;

        public Stub() {
            attachInterface(this, INightModeAppConfigChangeCallback.DESCRIPTOR);
        }

        public static INightModeAppConfigChangeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INightModeAppConfigChangeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INightModeAppConfigChangeCallback)) {
                return (INightModeAppConfigChangeCallback) iin;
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
                    return "onNightModeAppStateChanged";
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
                data.enforceInterface(INightModeAppConfigChangeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INightModeAppConfigChangeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onNightModeAppStateChanged(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements INightModeAppConfigChangeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INightModeAppConfigChangeCallback.DESCRIPTOR;
            }

            @Override // vivo.app.nightmode.INightModeAppConfigChangeCallback
            public void onNightModeAppStateChanged(String appName, boolean isNightModeOn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INightModeAppConfigChangeCallback.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeBoolean(isNightModeOn);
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
