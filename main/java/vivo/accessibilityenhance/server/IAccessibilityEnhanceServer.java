package vivo.accessibilityenhance.server;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback;

/* loaded from: classes5.dex */
public interface IAccessibilityEnhanceServer extends IInterface {
    public static final String DESCRIPTOR = "vivo.accessibilityenhance.server.IAccessibilityEnhanceServer";

    void enhanceAccessibility(Bundle bundle, IAccessibilityEnhanceCallback iAccessibilityEnhanceCallback) throws RemoteException;

    public static class Default implements IAccessibilityEnhanceServer {
        @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceServer
        public void enhanceAccessibility(Bundle bundle, IAccessibilityEnhanceCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAccessibilityEnhanceServer {
        static final int TRANSACTION_enhanceAccessibility = 1;

        public Stub() {
            attachInterface(this, IAccessibilityEnhanceServer.DESCRIPTOR);
        }

        public static IAccessibilityEnhanceServer asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAccessibilityEnhanceServer.DESCRIPTOR);
            if (iin != null && (iin instanceof IAccessibilityEnhanceServer)) {
                return (IAccessibilityEnhanceServer) iin;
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
                    return "enhanceAccessibility";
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
                data.enforceInterface(IAccessibilityEnhanceServer.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAccessibilityEnhanceServer.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    IAccessibilityEnhanceCallback _arg1 = IAccessibilityEnhanceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    enhanceAccessibility(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAccessibilityEnhanceServer {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAccessibilityEnhanceServer.DESCRIPTOR;
            }

            @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceServer
            public void enhanceAccessibility(Bundle bundle, IAccessibilityEnhanceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAccessibilityEnhanceServer.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    _data.writeStrongInterface(callback);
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
