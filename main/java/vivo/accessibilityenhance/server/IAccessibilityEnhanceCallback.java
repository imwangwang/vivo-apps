package vivo.accessibilityenhance.server;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IAccessibilityEnhanceCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback";

    void onCallback(AccessibilityEnhanceInfo accessibilityEnhanceInfo) throws RemoteException;

    public static class Default implements IAccessibilityEnhanceCallback {
        @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback
        public void onCallback(AccessibilityEnhanceInfo enhanceInfo) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAccessibilityEnhanceCallback {
        static final int TRANSACTION_onCallback = 1;

        public Stub() {
            attachInterface(this, IAccessibilityEnhanceCallback.DESCRIPTOR);
        }

        public static IAccessibilityEnhanceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAccessibilityEnhanceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IAccessibilityEnhanceCallback)) {
                return (IAccessibilityEnhanceCallback) iin;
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
                    return "onCallback";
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
                data.enforceInterface(IAccessibilityEnhanceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAccessibilityEnhanceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    AccessibilityEnhanceInfo _arg0 = (AccessibilityEnhanceInfo) data.readTypedObject(AccessibilityEnhanceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onCallback(_arg0);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAccessibilityEnhanceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAccessibilityEnhanceCallback.DESCRIPTOR;
            }

            @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback
            public void onCallback(AccessibilityEnhanceInfo enhanceInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAccessibilityEnhanceCallback.DESCRIPTOR);
                    _data.writeTypedObject(enhanceInfo, 0);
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
