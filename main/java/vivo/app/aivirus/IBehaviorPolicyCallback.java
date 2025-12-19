package vivo.app.aivirus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IBehaviorPolicyCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.aivirus.IBehaviorPolicyCallback";

    void onPolicyChanged(BehaviorPolicy behaviorPolicy) throws RemoteException;

    public static class Default implements IBehaviorPolicyCallback {
        @Override // vivo.app.aivirus.IBehaviorPolicyCallback
        public void onPolicyChanged(BehaviorPolicy behaviorPolicy) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IBehaviorPolicyCallback {
        static final int TRANSACTION_onPolicyChanged = 1;

        public Stub() {
            attachInterface(this, IBehaviorPolicyCallback.DESCRIPTOR);
        }

        public static IBehaviorPolicyCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBehaviorPolicyCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IBehaviorPolicyCallback)) {
                return (IBehaviorPolicyCallback) iin;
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
                    return "onPolicyChanged";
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
                data.enforceInterface(IBehaviorPolicyCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBehaviorPolicyCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    BehaviorPolicy _arg0 = (BehaviorPolicy) data.readTypedObject(BehaviorPolicy.CREATOR);
                    data.enforceNoDataAvail();
                    onPolicyChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IBehaviorPolicyCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBehaviorPolicyCallback.DESCRIPTOR;
            }

            @Override // vivo.app.aivirus.IBehaviorPolicyCallback
            public void onPolicyChanged(BehaviorPolicy behaviorPolicy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBehaviorPolicyCallback.DESCRIPTOR);
                    _data.writeTypedObject(behaviorPolicy, 0);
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
