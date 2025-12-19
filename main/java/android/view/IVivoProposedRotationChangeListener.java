package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IVivoProposedRotationChangeListener extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoProposedRotationChangeListener";

    void onProposedRotationChange(int i, boolean z) throws RemoteException;

    public static class Default implements IVivoProposedRotationChangeListener {
        @Override // android.view.IVivoProposedRotationChangeListener
        public void onProposedRotationChange(int rotation, boolean isValid) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoProposedRotationChangeListener {
        static final int TRANSACTION_onProposedRotationChange = 1;

        public Stub() {
            attachInterface(this, IVivoProposedRotationChangeListener.DESCRIPTOR);
        }

        public static IVivoProposedRotationChangeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoProposedRotationChangeListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoProposedRotationChangeListener)) {
                return (IVivoProposedRotationChangeListener) iin;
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
                    return "onProposedRotationChange";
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
                data.enforceInterface(IVivoProposedRotationChangeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoProposedRotationChangeListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onProposedRotationChange(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoProposedRotationChangeListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoProposedRotationChangeListener.DESCRIPTOR;
            }

            @Override // android.view.IVivoProposedRotationChangeListener
            public void onProposedRotationChange(int rotation, boolean isValid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoProposedRotationChangeListener.DESCRIPTOR);
                    _data.writeInt(rotation);
                    _data.writeBoolean(isValid);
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
