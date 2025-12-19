package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IVivoFreeformSettingsStateCallback extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoFreeformSettingsStateCallback";

    void onVivoFreeformSettingsState(int i) throws RemoteException;

    public static class Default implements IVivoFreeformSettingsStateCallback {
        @Override // android.view.IVivoFreeformSettingsStateCallback
        public void onVivoFreeformSettingsState(int settingsState) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoFreeformSettingsStateCallback {
        static final int TRANSACTION_onVivoFreeformSettingsState = 1;

        public Stub() {
            attachInterface(this, IVivoFreeformSettingsStateCallback.DESCRIPTOR);
        }

        public static IVivoFreeformSettingsStateCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoFreeformSettingsStateCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoFreeformSettingsStateCallback)) {
                return (IVivoFreeformSettingsStateCallback) iin;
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
                    return "onVivoFreeformSettingsState";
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
                data.enforceInterface(IVivoFreeformSettingsStateCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoFreeformSettingsStateCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformSettingsState(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoFreeformSettingsStateCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoFreeformSettingsStateCallback.DESCRIPTOR;
            }

            @Override // android.view.IVivoFreeformSettingsStateCallback
            public void onVivoFreeformSettingsState(int settingsState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformSettingsStateCallback.DESCRIPTOR);
                    _data.writeInt(settingsState);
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
