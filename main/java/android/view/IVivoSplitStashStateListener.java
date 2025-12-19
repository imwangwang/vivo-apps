package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IVivoSplitStashStateListener extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoSplitStashStateListener";

    void onSplitAnimFinished() throws RemoteException;

    void onSplitStashStateChanged(boolean z) throws RemoteException;

    public static class Default implements IVivoSplitStashStateListener {
        @Override // android.view.IVivoSplitStashStateListener
        public void onSplitStashStateChanged(boolean isInSplitStashState) throws RemoteException {
        }

        @Override // android.view.IVivoSplitStashStateListener
        public void onSplitAnimFinished() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSplitStashStateListener {
        static final int TRANSACTION_onSplitAnimFinished = 2;
        static final int TRANSACTION_onSplitStashStateChanged = 1;

        public Stub() {
            attachInterface(this, IVivoSplitStashStateListener.DESCRIPTOR);
        }

        public static IVivoSplitStashStateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSplitStashStateListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSplitStashStateListener)) {
                return (IVivoSplitStashStateListener) iin;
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
                    return "onSplitStashStateChanged";
                case 2:
                    return "onSplitAnimFinished";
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
                data.enforceInterface(IVivoSplitStashStateListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSplitStashStateListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onSplitStashStateChanged(_arg0);
                    return true;
                case 2:
                    onSplitAnimFinished();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSplitStashStateListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSplitStashStateListener.DESCRIPTOR;
            }

            @Override // android.view.IVivoSplitStashStateListener
            public void onSplitStashStateChanged(boolean isInSplitStashState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSplitStashStateListener.DESCRIPTOR);
                    _data.writeBoolean(isInSplitStashState);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IVivoSplitStashStateListener
            public void onSplitAnimFinished() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSplitStashStateListener.DESCRIPTOR);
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
