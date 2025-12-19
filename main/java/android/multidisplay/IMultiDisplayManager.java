package android.multidisplay;

import android.multidisplay.IMultiDisplayManagerCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IMultiDisplayManager extends IInterface {
    public static final String DESCRIPTOR = "android.multidisplay.IMultiDisplayManager";

    void acquireTurnLock(IBinder iBinder, String str, String str2) throws RemoteException;

    int getFocusedDisplayId() throws RemoteException;

    boolean isMultiDisplayForClient() throws RemoteException;

    void moveTaskToDisplay(int i, String str, int i2) throws RemoteException;

    void moveTaskToDisplayAndResume(int i, String str, int i2) throws RemoteException;

    void registerCallback(IMultiDisplayManagerCallback iMultiDisplayManagerCallback) throws RemoteException;

    void releaseTurnLock(IBinder iBinder, String str, String str2) throws RemoteException;

    void requestFocusedDisplay(int i) throws RemoteException;

    void requestMultiDisplayState(int i) throws RemoteException;

    boolean shouldAllowSwitch() throws RemoteException;

    boolean shouldRebootWhileSwitch(String str) throws RemoteException;

    public static class Default implements IMultiDisplayManager {
        @Override // android.multidisplay.IMultiDisplayManager
        public void requestFocusedDisplay(int displayId) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public int getFocusedDisplayId() throws RemoteException {
            return 0;
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void requestMultiDisplayState(int mode) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void moveTaskToDisplay(int taskId, String packageName, int displayId) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void moveTaskToDisplayAndResume(int taskId, String packageName, int displayId) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void registerCallback(IMultiDisplayManagerCallback callback) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public boolean shouldRebootWhileSwitch(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void acquireTurnLock(IBinder lock, String tag, String packageName) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public void releaseTurnLock(IBinder lock, String tag, String packageName) throws RemoteException {
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public boolean shouldAllowSwitch() throws RemoteException {
            return false;
        }

        @Override // android.multidisplay.IMultiDisplayManager
        public boolean isMultiDisplayForClient() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMultiDisplayManager {
        static final int TRANSACTION_acquireTurnLock = 8;
        static final int TRANSACTION_getFocusedDisplayId = 2;
        static final int TRANSACTION_isMultiDisplayForClient = 11;
        static final int TRANSACTION_moveTaskToDisplay = 4;
        static final int TRANSACTION_moveTaskToDisplayAndResume = 5;
        static final int TRANSACTION_registerCallback = 6;
        static final int TRANSACTION_releaseTurnLock = 9;
        static final int TRANSACTION_requestFocusedDisplay = 1;
        static final int TRANSACTION_requestMultiDisplayState = 3;
        static final int TRANSACTION_shouldAllowSwitch = 10;
        static final int TRANSACTION_shouldRebootWhileSwitch = 7;

        public Stub() {
            attachInterface(this, IMultiDisplayManager.DESCRIPTOR);
        }

        public static IMultiDisplayManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMultiDisplayManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IMultiDisplayManager)) {
                return (IMultiDisplayManager) iin;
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
                    return "requestFocusedDisplay";
                case 2:
                    return "getFocusedDisplayId";
                case 3:
                    return "requestMultiDisplayState";
                case 4:
                    return "moveTaskToDisplay";
                case 5:
                    return "moveTaskToDisplayAndResume";
                case 6:
                    return "registerCallback";
                case 7:
                    return "shouldRebootWhileSwitch";
                case 8:
                    return "acquireTurnLock";
                case 9:
                    return "releaseTurnLock";
                case 10:
                    return "shouldAllowSwitch";
                case 11:
                    return "isMultiDisplayForClient";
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
                data.enforceInterface(IMultiDisplayManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMultiDisplayManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    requestFocusedDisplay(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _result = getFocusedDisplayId();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    requestMultiDisplayState(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg03 = data.readInt();
                    String _arg1 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    moveTaskToDisplay(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    String _arg12 = data.readString();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    moveTaskToDisplayAndResume(_arg04, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 6:
                    IMultiDisplayManagerCallback _arg05 = IMultiDisplayManagerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallback(_arg05);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = shouldRebootWhileSwitch(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 8:
                    IBinder _arg07 = data.readStrongBinder();
                    String _arg13 = data.readString();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    acquireTurnLock(_arg07, _arg13, _arg23);
                    reply.writeNoException();
                    return true;
                case 9:
                    IBinder _arg08 = data.readStrongBinder();
                    String _arg14 = data.readString();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    releaseTurnLock(_arg08, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 10:
                    boolean _result3 = shouldAllowSwitch();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 11:
                    boolean _result4 = isMultiDisplayForClient();
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IMultiDisplayManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMultiDisplayManager.DESCRIPTOR;
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void requestFocusedDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public int getFocusedDisplayId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void requestMultiDisplayState(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void moveTaskToDisplay(int taskId, String packageName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeString(packageName);
                    _data.writeInt(displayId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void moveTaskToDisplayAndResume(int taskId, String packageName, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeString(packageName);
                    _data.writeInt(displayId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void registerCallback(IMultiDisplayManagerCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public boolean shouldRebootWhileSwitch(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void acquireTurnLock(IBinder lock, String tag, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeStrongBinder(lock);
                    _data.writeString(tag);
                    _data.writeString(packageName);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public void releaseTurnLock(IBinder lock, String tag, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    _data.writeStrongBinder(lock);
                    _data.writeString(tag);
                    _data.writeString(packageName);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public boolean shouldAllowSwitch() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.multidisplay.IMultiDisplayManager
            public boolean isMultiDisplayForClient() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMultiDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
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
            return 10;
        }
    }
}
