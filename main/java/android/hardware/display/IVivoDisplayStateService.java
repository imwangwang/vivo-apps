package android.hardware.display;

import android.hardware.display.IVivoDisplayStateServiceCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IVivoDisplayStateService extends IInterface {
    public static final String DESCRIPTOR = "android.hardware.display.IVivoDisplayStateService";

    VivoDisplayModule getVivoDisplayModuleInfo(int i, int i2, String str) throws RemoteException;

    void notifyContentState(int i, int i2, boolean z) throws RemoteException;

    void registerCallback(IVivoDisplayStateServiceCallback iVivoDisplayStateServiceCallback) throws RemoteException;

    int registerDisplayModule(IBinder iBinder, int i, VivoDisplayModule vivoDisplayModule) throws RemoteException;

    int registerModule(IBinder iBinder, int i, String str) throws RemoteException;

    void requestDisplayState(int i, int i2, int i3, int i4) throws RemoteException;

    void requestOverlayState(int i, int i2, boolean z) throws RemoteException;

    public static class Default implements IVivoDisplayStateService {
        @Override // android.hardware.display.IVivoDisplayStateService
        public int registerModule(IBinder token, int displayId, String module) throws RemoteException {
            return 0;
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public int registerDisplayModule(IBinder token, int displayId, VivoDisplayModule displayModule) throws RemoteException {
            return 0;
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public void notifyContentState(int displayId, int moduleId, boolean visible) throws RemoteException {
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public void requestDisplayState(int displayId, int moduleId, int state, int brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public void registerCallback(IVivoDisplayStateServiceCallback callback) throws RemoteException {
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public VivoDisplayModule getVivoDisplayModuleInfo(int displayId, int moduleId, String moduleStr) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IVivoDisplayStateService
        public void requestOverlayState(int displayId, int moduleId, boolean show) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoDisplayStateService {
        static final int TRANSACTION_getVivoDisplayModuleInfo = 6;
        static final int TRANSACTION_notifyContentState = 3;
        static final int TRANSACTION_registerCallback = 5;
        static final int TRANSACTION_registerDisplayModule = 2;
        static final int TRANSACTION_registerModule = 1;
        static final int TRANSACTION_requestDisplayState = 4;
        static final int TRANSACTION_requestOverlayState = 7;

        public Stub() {
            attachInterface(this, IVivoDisplayStateService.DESCRIPTOR);
        }

        public static IVivoDisplayStateService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoDisplayStateService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoDisplayStateService)) {
                return (IVivoDisplayStateService) iin;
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
                    return "registerModule";
                case 2:
                    return "registerDisplayModule";
                case 3:
                    return "notifyContentState";
                case 4:
                    return "requestDisplayState";
                case 5:
                    return "registerCallback";
                case 6:
                    return "getVivoDisplayModuleInfo";
                case 7:
                    return "requestOverlayState";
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
                data.enforceInterface(IVivoDisplayStateService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoDisplayStateService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IBinder _arg0 = data.readStrongBinder();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = registerModule(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    IBinder _arg02 = data.readStrongBinder();
                    int _arg12 = data.readInt();
                    VivoDisplayModule _arg22 = (VivoDisplayModule) data.readTypedObject(VivoDisplayModule.CREATOR);
                    data.enforceNoDataAvail();
                    int _result2 = registerDisplayModule(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    boolean _arg23 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyContentState(_arg03, _arg13, _arg23);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    int _arg24 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    requestDisplayState(_arg04, _arg14, _arg24, _arg3);
                    reply.writeNoException();
                    return true;
                case 5:
                    IVivoDisplayStateServiceCallback _arg05 = IVivoDisplayStateServiceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallback(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg15 = data.readInt();
                    String _arg25 = data.readString();
                    data.enforceNoDataAvail();
                    VivoDisplayModule _result3 = getVivoDisplayModuleInfo(_arg06, _arg15, _arg25);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg16 = data.readInt();
                    boolean _arg26 = data.readBoolean();
                    data.enforceNoDataAvail();
                    requestOverlayState(_arg07, _arg16, _arg26);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoDisplayStateService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoDisplayStateService.DESCRIPTOR;
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public int registerModule(IBinder token, int displayId, String module) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    _data.writeString(module);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public int registerDisplayModule(IBinder token, int displayId, VivoDisplayModule displayModule) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(displayModule, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public void notifyContentState(int displayId, int moduleId, boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(moduleId);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public void requestDisplayState(int displayId, int moduleId, int state, int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(moduleId);
                    _data.writeInt(state);
                    _data.writeInt(brightness);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public void registerCallback(IVivoDisplayStateServiceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public VivoDisplayModule getVivoDisplayModuleInfo(int displayId, int moduleId, String moduleStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(moduleId);
                    _data.writeString(moduleStr);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    VivoDisplayModule _result = (VivoDisplayModule) _reply.readTypedObject(VivoDisplayModule.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateService
            public void requestOverlayState(int displayId, int moduleId, boolean show) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateService.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(moduleId);
                    _data.writeBoolean(show);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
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
