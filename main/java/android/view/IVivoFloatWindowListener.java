package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IVivoFloatWindowListener extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoFloatWindowListener";

    void onFloatWindowChanged(String str, boolean z) throws RemoteException;

    public static class Default implements IVivoFloatWindowListener {
        @Override // android.view.IVivoFloatWindowListener
        public void onFloatWindowChanged(String packageName, boolean hasFloatWin) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoFloatWindowListener {
        static final int TRANSACTION_onFloatWindowChanged = 1;

        public Stub() {
            attachInterface(this, IVivoFloatWindowListener.DESCRIPTOR);
        }

        public static IVivoFloatWindowListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoFloatWindowListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoFloatWindowListener)) {
                return (IVivoFloatWindowListener) iin;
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
                    return "onFloatWindowChanged";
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
                data.enforceInterface(IVivoFloatWindowListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoFloatWindowListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onFloatWindowChanged(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoFloatWindowListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoFloatWindowListener.DESCRIPTOR;
            }

            @Override // android.view.IVivoFloatWindowListener
            public void onFloatWindowChanged(String packageName, boolean hasFloatWin) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFloatWindowListener.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(hasFloatWin);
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
