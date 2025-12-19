package vivo.app.vcodehaltransfer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoVcodeHalTransferService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vcodehaltransfer.IVivoVcodeHalTransferService";

    public static class Default implements IVivoVcodeHalTransferService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoVcodeHalTransferService {
        public Stub() {
            attachInterface(this, IVivoVcodeHalTransferService.DESCRIPTOR);
        }

        public static IVivoVcodeHalTransferService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoVcodeHalTransferService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoVcodeHalTransferService)) {
                return (IVivoVcodeHalTransferService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            return null;
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1598968902) {
                reply.writeString(IVivoVcodeHalTransferService.DESCRIPTOR);
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IVivoVcodeHalTransferService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoVcodeHalTransferService.DESCRIPTOR;
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 0;
        }
    }
}
