package vivo.app.clipboard;

import android.content.ClipData;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoClipActionListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.clipboard.IVivoClipActionListener";

    void dispatchClipAction(String str, ClipData clipData, int i) throws RemoteException;

    public static class Default implements IVivoClipActionListener {
        @Override // vivo.app.clipboard.IVivoClipActionListener
        public void dispatchClipAction(String packName, ClipData clipdata, int action) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoClipActionListener {
        static final int TRANSACTION_dispatchClipAction = 1;

        public Stub() {
            attachInterface(this, IVivoClipActionListener.DESCRIPTOR);
        }

        public static IVivoClipActionListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoClipActionListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoClipActionListener)) {
                return (IVivoClipActionListener) iin;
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
                    return "dispatchClipAction";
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
                data.enforceInterface(IVivoClipActionListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoClipActionListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    ClipData _arg1 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    dispatchClipAction(_arg0, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoClipActionListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoClipActionListener.DESCRIPTOR;
            }

            @Override // vivo.app.clipboard.IVivoClipActionListener
            public void dispatchClipAction(String packName, ClipData clipdata, int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoClipActionListener.DESCRIPTOR);
                    _data.writeString(packName);
                    _data.writeTypedObject(clipdata, 0);
                    _data.writeInt(action);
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
