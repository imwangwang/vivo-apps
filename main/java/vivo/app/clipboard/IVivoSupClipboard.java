package vivo.app.clipboard;

import android.content.ClipData;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoSupClipboard extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.clipboard.IVivoSupClipboard";

    void hideClipboard(int i) throws RemoteException;

    void setPrimaryClip(ClipData clipData, int i) throws RemoteException;

    void showClipboard(int i) throws RemoteException;

    public static class Default implements IVivoSupClipboard {
        @Override // vivo.app.clipboard.IVivoSupClipboard
        public void setPrimaryClip(ClipData clipData, int userId) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoSupClipboard
        public void showClipboard(int userId) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoSupClipboard
        public void hideClipboard(int userId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoSupClipboard {
        static final int TRANSACTION_hideClipboard = 3;
        static final int TRANSACTION_setPrimaryClip = 1;
        static final int TRANSACTION_showClipboard = 2;

        public Stub() {
            attachInterface(this, IVivoSupClipboard.DESCRIPTOR);
        }

        public static IVivoSupClipboard asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoSupClipboard.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoSupClipboard)) {
                return (IVivoSupClipboard) iin;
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
                    return "setPrimaryClip";
                case 2:
                    return "showClipboard";
                case 3:
                    return "hideClipboard";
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
                data.enforceInterface(IVivoSupClipboard.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoSupClipboard.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ClipData _arg0 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    setPrimaryClip(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    showClipboard(_arg02);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    hideClipboard(_arg03);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoSupClipboard {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoSupClipboard.DESCRIPTOR;
            }

            @Override // vivo.app.clipboard.IVivoSupClipboard
            public void setPrimaryClip(ClipData clipData, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSupClipboard.DESCRIPTOR);
                    _data.writeTypedObject(clipData, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoSupClipboard
            public void showClipboard(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSupClipboard.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoSupClipboard
            public void hideClipboard(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoSupClipboard.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 2;
        }
    }
}
