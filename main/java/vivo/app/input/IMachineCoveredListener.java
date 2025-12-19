package vivo.app.input;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IMachineCoveredListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.input.IMachineCoveredListener";

    void onMachineCovered(long j, boolean z) throws RemoteException;

    public static class Default implements IMachineCoveredListener {
        @Override // vivo.app.input.IMachineCoveredListener
        public void onMachineCovered(long whenNanos, boolean covered) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMachineCoveredListener {
        static final int TRANSACTION_onMachineCovered = 1;

        public Stub() {
            attachInterface(this, IMachineCoveredListener.DESCRIPTOR);
        }

        public static IMachineCoveredListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMachineCoveredListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IMachineCoveredListener)) {
                return (IMachineCoveredListener) iin;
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
                    return "onMachineCovered";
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
                data.enforceInterface(IMachineCoveredListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMachineCoveredListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    long _arg0 = data.readLong();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onMachineCovered(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IMachineCoveredListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMachineCoveredListener.DESCRIPTOR;
            }

            @Override // vivo.app.input.IMachineCoveredListener
            public void onMachineCovered(long whenNanos, boolean covered) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMachineCoveredListener.DESCRIPTOR);
                    _data.writeLong(whenNanos);
                    _data.writeBoolean(covered);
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
