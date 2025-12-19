package vivo.app.configuration;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IConfigReportCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.configuration.IConfigReportCallback";

    void onConfigReport(String str, int i, String str2) throws RemoteException;

    public static class Default implements IConfigReportCallback {
        @Override // vivo.app.configuration.IConfigReportCallback
        public void onConfigReport(String filePath, int eventCode, String callerPackage) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IConfigReportCallback {
        static final int TRANSACTION_onConfigReport = 1;

        public Stub() {
            attachInterface(this, IConfigReportCallback.DESCRIPTOR);
        }

        public static IConfigReportCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IConfigReportCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IConfigReportCallback)) {
                return (IConfigReportCallback) iin;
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
                    return "onConfigReport";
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
                data.enforceInterface(IConfigReportCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConfigReportCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    onConfigReport(_arg0, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IConfigReportCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConfigReportCallback.DESCRIPTOR;
            }

            @Override // vivo.app.configuration.IConfigReportCallback
            public void onConfigReport(String filePath, int eventCode, String callerPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IConfigReportCallback.DESCRIPTOR);
                    _data.writeString(filePath);
                    _data.writeInt(eventCode);
                    _data.writeString(callerPackage);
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
