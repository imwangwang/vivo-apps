package vivo.app.pem;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.pem.IVivoEventCallback;

/* loaded from: classes5.dex */
public interface IVivoEventService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.pem.IVivoEventService";

    void getAllStats() throws RemoteException;

    String getStats(String str) throws RemoteException;

    void noteEvent(String str, String str2) throws RemoteException;

    void registerEventsListener(String str, String[] strArr, IVivoEventCallback iVivoEventCallback) throws RemoteException;

    void unregisterEventsListener(IVivoEventCallback iVivoEventCallback) throws RemoteException;

    void updateConfig(String str, Bundle bundle) throws RemoteException;

    public static class Default implements IVivoEventService {
        @Override // vivo.app.pem.IVivoEventService
        public void registerEventsListener(String tag, String[] events, IVivoEventCallback callback) throws RemoteException {
        }

        @Override // vivo.app.pem.IVivoEventService
        public void unregisterEventsListener(IVivoEventCallback callback) throws RemoteException {
        }

        @Override // vivo.app.pem.IVivoEventService
        public void getAllStats() throws RemoteException {
        }

        @Override // vivo.app.pem.IVivoEventService
        public String getStats(String event) throws RemoteException {
            return null;
        }

        @Override // vivo.app.pem.IVivoEventService
        public void noteEvent(String event, String message) throws RemoteException {
        }

        @Override // vivo.app.pem.IVivoEventService
        public void updateConfig(String module, Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoEventService {
        static final int TRANSACTION_getAllStats = 3;
        static final int TRANSACTION_getStats = 4;
        static final int TRANSACTION_noteEvent = 5;
        static final int TRANSACTION_registerEventsListener = 1;
        static final int TRANSACTION_unregisterEventsListener = 2;
        static final int TRANSACTION_updateConfig = 6;

        public Stub() {
            attachInterface(this, IVivoEventService.DESCRIPTOR);
        }

        public static IVivoEventService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoEventService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoEventService)) {
                return (IVivoEventService) iin;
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
                    return "registerEventsListener";
                case 2:
                    return "unregisterEventsListener";
                case 3:
                    return "getAllStats";
                case 4:
                    return "getStats";
                case 5:
                    return "noteEvent";
                case 6:
                    return "updateConfig";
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
                data.enforceInterface(IVivoEventService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoEventService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String[] _arg1 = data.createStringArray();
                    IVivoEventCallback _arg2 = IVivoEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerEventsListener(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    IVivoEventCallback _arg02 = IVivoEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterEventsListener(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    getAllStats();
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    String _result = getStats(_arg03);
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    noteEvent(_arg04, _arg12);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    Bundle _arg13 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    updateConfig(_arg05, _arg13);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoEventService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoEventService.DESCRIPTOR;
            }

            @Override // vivo.app.pem.IVivoEventService
            public void registerEventsListener(String tag, String[] events, IVivoEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    _data.writeString(tag);
                    _data.writeStringArray(events);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.pem.IVivoEventService
            public void unregisterEventsListener(IVivoEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.pem.IVivoEventService
            public void getAllStats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.pem.IVivoEventService
            public String getStats(String event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    _data.writeString(event);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.pem.IVivoEventService
            public void noteEvent(String event, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    _data.writeString(event);
                    _data.writeString(message);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.pem.IVivoEventService
            public void updateConfig(String module, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoEventService.DESCRIPTOR);
                    _data.writeString(module);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 5;
        }
    }
}
