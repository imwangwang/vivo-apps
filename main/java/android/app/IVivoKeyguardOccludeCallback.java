package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IVivoKeyguardOccludeCallback extends IInterface {
    public static final String DESCRIPTOR = "android.app.IVivoKeyguardOccludeCallback";

    void onOccludeChange(String str, boolean z, int i) throws RemoteException;

    public static class Default implements IVivoKeyguardOccludeCallback {
        @Override // android.app.IVivoKeyguardOccludeCallback
        public void onOccludeChange(String pkg, boolean occlude, int reason) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoKeyguardOccludeCallback {
        static final int TRANSACTION_onOccludeChange = 1;

        public Stub() {
            attachInterface(this, IVivoKeyguardOccludeCallback.DESCRIPTOR);
        }

        public static IVivoKeyguardOccludeCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoKeyguardOccludeCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoKeyguardOccludeCallback)) {
                return (IVivoKeyguardOccludeCallback) iin;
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
                    return "onOccludeChange";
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
                data.enforceInterface(IVivoKeyguardOccludeCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoKeyguardOccludeCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onOccludeChange(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoKeyguardOccludeCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoKeyguardOccludeCallback.DESCRIPTOR;
            }

            @Override // android.app.IVivoKeyguardOccludeCallback
            public void onOccludeChange(String pkg, boolean occlude, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoKeyguardOccludeCallback.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeBoolean(occlude);
                    _data.writeInt(reason);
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
