package vivo.app.clipboard;

import android.content.ClipData;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoOnRemotePrimaryClipLoadedListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener";

    void onClipDataLoadFailed(int i, String str) throws RemoteException;

    void onClipDataLoadSuccess(ClipData clipData) throws RemoteException;

    void onUpdataProgress(int i) throws RemoteException;

    void showProgressDialog(String str, String str2) throws RemoteException;

    public static class Default implements IVivoOnRemotePrimaryClipLoadedListener {
        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadFailed(int errorCode, String errorMsg) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadSuccess(ClipData clipData) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onUpdataProgress(int progress) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void showProgressDialog(String deviceName, String nickName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoOnRemotePrimaryClipLoadedListener {
        static final int TRANSACTION_onClipDataLoadFailed = 1;
        static final int TRANSACTION_onClipDataLoadSuccess = 2;
        static final int TRANSACTION_onUpdataProgress = 3;
        static final int TRANSACTION_showProgressDialog = 4;

        public Stub() {
            attachInterface(this, IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
        }

        public static IVivoOnRemotePrimaryClipLoadedListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoOnRemotePrimaryClipLoadedListener)) {
                return (IVivoOnRemotePrimaryClipLoadedListener) iin;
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
                    return "onClipDataLoadFailed";
                case 2:
                    return "onClipDataLoadSuccess";
                case 3:
                    return "onUpdataProgress";
                case 4:
                    return "showProgressDialog";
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
                data.enforceInterface(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onClipDataLoadFailed(_arg0, _arg1);
                    return true;
                case 2:
                    ClipData _arg02 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    onClipDataLoadSuccess(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    onUpdataProgress(_arg03);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    showProgressDialog(_arg04, _arg12);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoOnRemotePrimaryClipLoadedListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR;
            }

            @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
            public void onClipDataLoadFailed(int errorCode, String errorMsg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
                    _data.writeInt(errorCode);
                    _data.writeString(errorMsg);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
            public void onClipDataLoadSuccess(ClipData clipData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
                    _data.writeTypedObject(clipData, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
            public void onUpdataProgress(int progress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
                    _data.writeInt(progress);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
            public void showProgressDialog(String deviceName, String nickName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoOnRemotePrimaryClipLoadedListener.DESCRIPTOR);
                    _data.writeString(deviceName);
                    _data.writeString(nickName);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 3;
        }
    }
}
