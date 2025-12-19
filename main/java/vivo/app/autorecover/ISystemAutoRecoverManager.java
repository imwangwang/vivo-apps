package vivo.app.autorecover;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.IWindow;

/* loaded from: classes5.dex */
public interface ISystemAutoRecoverManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.autorecover.ISystemAutoRecoverManager";

    boolean ignoreExceptionIfNeed(VivoParcelableException vivoParcelableException) throws RemoteException;

    void reportBackKeyException(IWindow iWindow, int i) throws RemoteException;

    void reportDeadSystemException() throws RemoteException;

    void reportImeBackKeyException(String str, int i, String str2) throws RemoteException;

    void reportSystemException(int i, String str, int i2, int i3, VivoParcelableException vivoParcelableException) throws RemoteException;

    void reportTransparentWindowExceptionHandled(IWindow iWindow, int i) throws RemoteException;

    void requestCheckForInputException(IWindow iWindow, boolean z) throws RemoteException;

    public static class Default implements ISystemAutoRecoverManager {
        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public boolean ignoreExceptionIfNeed(VivoParcelableException exception) throws RemoteException {
            return false;
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void requestCheckForInputException(IWindow window, boolean isOpaque) throws RemoteException {
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void reportBackKeyException(IWindow window, int exceptionType) throws RemoteException {
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void reportImeBackKeyException(String inputMethodId, int exceptionType, String packageName) throws RemoteException {
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void reportDeadSystemException() throws RemoteException {
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void reportSystemException(int callingUid, String descriptor, int transactionCode, int isOneway, VivoParcelableException exception) throws RemoteException {
        }

        @Override // vivo.app.autorecover.ISystemAutoRecoverManager
        public void reportTransparentWindowExceptionHandled(IWindow window, int seq) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISystemAutoRecoverManager {
        static final int TRANSACTION_ignoreExceptionIfNeed = 1;
        static final int TRANSACTION_reportBackKeyException = 3;
        static final int TRANSACTION_reportDeadSystemException = 5;
        static final int TRANSACTION_reportImeBackKeyException = 4;
        static final int TRANSACTION_reportSystemException = 6;
        static final int TRANSACTION_reportTransparentWindowExceptionHandled = 7;
        static final int TRANSACTION_requestCheckForInputException = 2;

        public Stub() {
            attachInterface(this, ISystemAutoRecoverManager.DESCRIPTOR);
        }

        public static ISystemAutoRecoverManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISystemAutoRecoverManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ISystemAutoRecoverManager)) {
                return (ISystemAutoRecoverManager) iin;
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
                    return "ignoreExceptionIfNeed";
                case 2:
                    return "requestCheckForInputException";
                case 3:
                    return "reportBackKeyException";
                case 4:
                    return "reportImeBackKeyException";
                case 5:
                    return "reportDeadSystemException";
                case 6:
                    return "reportSystemException";
                case 7:
                    return "reportTransparentWindowExceptionHandled";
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
                data.enforceInterface(ISystemAutoRecoverManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISystemAutoRecoverManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    VivoParcelableException _arg0 = (VivoParcelableException) data.readTypedObject(VivoParcelableException.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result = ignoreExceptionIfNeed(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    IWindow _arg02 = IWindow.Stub.asInterface(data.readStrongBinder());
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    requestCheckForInputException(_arg02, _arg1);
                    return true;
                case 3:
                    IWindow _arg03 = IWindow.Stub.asInterface(data.readStrongBinder());
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    reportBackKeyException(_arg03, _arg12);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    int _arg13 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    reportImeBackKeyException(_arg04, _arg13, _arg2);
                    return true;
                case 5:
                    reportDeadSystemException();
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg05 = data.readInt();
                    String _arg14 = data.readString();
                    int _arg22 = data.readInt();
                    int _arg3 = data.readInt();
                    VivoParcelableException _arg4 = (VivoParcelableException) data.readTypedObject(VivoParcelableException.CREATOR);
                    data.enforceNoDataAvail();
                    reportSystemException(_arg05, _arg14, _arg22, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 7:
                    IWindow _arg06 = IWindow.Stub.asInterface(data.readStrongBinder());
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    reportTransparentWindowExceptionHandled(_arg06, _arg15);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISystemAutoRecoverManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISystemAutoRecoverManager.DESCRIPTOR;
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public boolean ignoreExceptionIfNeed(VivoParcelableException exception) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeTypedObject(exception, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void requestCheckForInputException(IWindow window, boolean isOpaque) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    _data.writeBoolean(isOpaque);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void reportBackKeyException(IWindow window, int exceptionType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    _data.writeInt(exceptionType);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void reportImeBackKeyException(String inputMethodId, int exceptionType, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeString(inputMethodId);
                    _data.writeInt(exceptionType);
                    _data.writeString(packageName);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void reportDeadSystemException() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void reportSystemException(int callingUid, String descriptor, int transactionCode, int isOneway, VivoParcelableException exception) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeInt(callingUid);
                    _data.writeString(descriptor);
                    _data.writeInt(transactionCode);
                    _data.writeInt(isOneway);
                    _data.writeTypedObject(exception, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.autorecover.ISystemAutoRecoverManager
            public void reportTransparentWindowExceptionHandled(IWindow window, int seq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISystemAutoRecoverManager.DESCRIPTOR);
                    _data.writeStrongInterface(window);
                    _data.writeInt(seq);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 6;
        }
    }
}
