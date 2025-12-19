package vivo.app.popupcamera;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IPopupCameraManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.popupcamera.IPopupCameraManager";

    int getFrontCameraStatus() throws RemoteException;

    boolean notifyCameraStatus(int i, int i2, String str) throws RemoteException;

    boolean popupFrontCamera() throws RemoteException;

    boolean takeupFrontCamera() throws RemoteException;

    public static class Default implements IPopupCameraManager {
        @Override // vivo.app.popupcamera.IPopupCameraManager
        public boolean popupFrontCamera() throws RemoteException {
            return false;
        }

        @Override // vivo.app.popupcamera.IPopupCameraManager
        public boolean takeupFrontCamera() throws RemoteException {
            return false;
        }

        @Override // vivo.app.popupcamera.IPopupCameraManager
        public int getFrontCameraStatus() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.popupcamera.IPopupCameraManager
        public boolean notifyCameraStatus(int cameraId, int status, String packageName) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPopupCameraManager {
        static final int TRANSACTION_getFrontCameraStatus = 3;
        static final int TRANSACTION_notifyCameraStatus = 4;
        static final int TRANSACTION_popupFrontCamera = 1;
        static final int TRANSACTION_takeupFrontCamera = 2;

        public Stub() {
            attachInterface(this, IPopupCameraManager.DESCRIPTOR);
        }

        public static IPopupCameraManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPopupCameraManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IPopupCameraManager)) {
                return (IPopupCameraManager) iin;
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
                    return "popupFrontCamera";
                case 2:
                    return "takeupFrontCamera";
                case 3:
                    return "getFrontCameraStatus";
                case 4:
                    return "notifyCameraStatus";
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
                data.enforceInterface(IPopupCameraManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPopupCameraManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = popupFrontCamera();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = takeupFrontCamera();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _result3 = getFrontCameraStatus();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = notifyCameraStatus(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPopupCameraManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPopupCameraManager.DESCRIPTOR;
            }

            @Override // vivo.app.popupcamera.IPopupCameraManager
            public boolean popupFrontCamera() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPopupCameraManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.popupcamera.IPopupCameraManager
            public boolean takeupFrontCamera() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPopupCameraManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.popupcamera.IPopupCameraManager
            public int getFrontCameraStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPopupCameraManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.popupcamera.IPopupCameraManager
            public boolean notifyCameraStatus(int cameraId, int status, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPopupCameraManager.DESCRIPTOR);
                    _data.writeInt(cameraId);
                    _data.writeInt(status);
                    _data.writeString(packageName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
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
