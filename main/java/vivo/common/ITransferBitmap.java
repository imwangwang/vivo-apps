package vivo.common;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ITransferBitmap extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.ITransferBitmap";

    Bitmap getCoverBitmap(long j) throws RemoteException;

    public static class Default implements ITransferBitmap {
        @Override // vivo.common.ITransferBitmap
        public Bitmap getCoverBitmap(long mediaId) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITransferBitmap {
        static final int TRANSACTION_getCoverBitmap = 1;

        public Stub() {
            attachInterface(this, ITransferBitmap.DESCRIPTOR);
        }

        public static ITransferBitmap asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITransferBitmap.DESCRIPTOR);
            if (iin != null && (iin instanceof ITransferBitmap)) {
                return (ITransferBitmap) iin;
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
                    return "getCoverBitmap";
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
                data.enforceInterface(ITransferBitmap.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITransferBitmap.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    long _arg0 = data.readLong();
                    data.enforceNoDataAvail();
                    Bitmap _result = getCoverBitmap(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITransferBitmap {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITransferBitmap.DESCRIPTOR;
            }

            @Override // vivo.common.ITransferBitmap
            public Bitmap getCoverBitmap(long mediaId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITransferBitmap.DESCRIPTOR);
                    _data.writeLong(mediaId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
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
