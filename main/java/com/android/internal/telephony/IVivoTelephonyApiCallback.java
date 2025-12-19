package com.android.internal.telephony;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoTelephonyApiCallback extends IInterface {
    public static final String DESCRIPTOR = "com.android.internal.telephony.IVivoTelephonyApiCallback";

    VivoTelephonyApiParams onCallback(VivoTelephonyApiParams vivoTelephonyApiParams) throws RemoteException;

    public static class Default implements IVivoTelephonyApiCallback {
        @Override // com.android.internal.telephony.IVivoTelephonyApiCallback
        public VivoTelephonyApiParams onCallback(VivoTelephonyApiParams v) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoTelephonyApiCallback {
        static final int TRANSACTION_onCallback = 1;

        public Stub() {
            attachInterface(this, IVivoTelephonyApiCallback.DESCRIPTOR);
        }

        public static IVivoTelephonyApiCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoTelephonyApiCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoTelephonyApiCallback)) {
                return (IVivoTelephonyApiCallback) iin;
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
                data.enforceInterface(IVivoTelephonyApiCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoTelephonyApiCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    VivoTelephonyApiParams _arg0 = (VivoTelephonyApiParams) data.readTypedObject(VivoTelephonyApiParams.CREATOR);
                    data.enforceNoDataAvail();
                    VivoTelephonyApiParams _result = onCallback(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoTelephonyApiCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoTelephonyApiCallback.DESCRIPTOR;
            }

            @Override // com.android.internal.telephony.IVivoTelephonyApiCallback
            public VivoTelephonyApiParams onCallback(VivoTelephonyApiParams v) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoTelephonyApiCallback.DESCRIPTOR);
                    _data.writeTypedObject(v, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    VivoTelephonyApiParams _result = (VivoTelephonyApiParams) _reply.readTypedObject(VivoTelephonyApiParams.CREATOR);
                    return _result;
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
