package vivo.app.epm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.epm.IConfigChangeCallback;

/* loaded from: classes5.dex */
public interface IConfigurationManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.epm.IConfigurationManager";

    ContentValuesList getContentValuesList(String str, String str2) throws RemoteException;

    StringList getStandardList(String str, String str2) throws RemoteException;

    Switch getSwitchState(String str, String str2) throws RemoteException;

    boolean registerContentValuesListCallback(ContentValuesList contentValuesList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    boolean registerStandardListChangeCallback(StringList stringList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    boolean registerSwitchChangeCallback(Switch r1, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void unregisterContentValuesListCallback(ContentValuesList contentValuesList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void unregisterStandardListChangeCallback(StringList stringList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void unregisterSwitchChangeCallback(Switch r1, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    public static class Default implements IConfigurationManager {
        @Override // vivo.app.epm.IConfigurationManager
        public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public boolean registerSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public void unregisterSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.epm.IConfigurationManager
        public StringList getStandardList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public boolean registerStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public void unregisterStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.epm.IConfigurationManager
        public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public boolean registerContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IConfigurationManager
        public void unregisterContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IConfigurationManager {
        static final int TRANSACTION_getContentValuesList = 7;
        static final int TRANSACTION_getStandardList = 4;
        static final int TRANSACTION_getSwitchState = 1;
        static final int TRANSACTION_registerContentValuesListCallback = 8;
        static final int TRANSACTION_registerStandardListChangeCallback = 5;
        static final int TRANSACTION_registerSwitchChangeCallback = 2;
        static final int TRANSACTION_unregisterContentValuesListCallback = 9;
        static final int TRANSACTION_unregisterStandardListChangeCallback = 6;
        static final int TRANSACTION_unregisterSwitchChangeCallback = 3;

        public Stub() {
            attachInterface(this, IConfigurationManager.DESCRIPTOR);
        }

        public static IConfigurationManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IConfigurationManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IConfigurationManager)) {
                return (IConfigurationManager) iin;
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
                    return "getSwitchState";
                case 2:
                    return "registerSwitchChangeCallback";
                case 3:
                    return "unregisterSwitchChangeCallback";
                case 4:
                    return "getStandardList";
                case 5:
                    return "registerStandardListChangeCallback";
                case 6:
                    return "unregisterStandardListChangeCallback";
                case 7:
                    return "getContentValuesList";
                case 8:
                    return "registerContentValuesListCallback";
                case 9:
                    return "unregisterContentValuesListCallback";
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
                data.enforceInterface(IConfigurationManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConfigurationManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    Switch _result = getSwitchState(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    Switch _arg02 = (Switch) data.readTypedObject(Switch.CREATOR);
                    IConfigChangeCallback _arg12 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result2 = registerSwitchChangeCallback(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    Switch _arg03 = (Switch) data.readTypedObject(Switch.CREATOR);
                    IConfigChangeCallback _arg13 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSwitchChangeCallback(_arg03, _arg13);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    StringList _result3 = getStandardList(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 5:
                    StringList _arg05 = (StringList) data.readTypedObject(StringList.CREATOR);
                    IConfigChangeCallback _arg15 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result4 = registerStandardListChangeCallback(_arg05, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 6:
                    StringList _arg06 = (StringList) data.readTypedObject(StringList.CREATOR);
                    IConfigChangeCallback _arg16 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStandardListChangeCallback(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    String _arg17 = data.readString();
                    data.enforceNoDataAvail();
                    ContentValuesList _result5 = getContentValuesList(_arg07, _arg17);
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 8:
                    ContentValuesList _arg08 = (ContentValuesList) data.readTypedObject(ContentValuesList.CREATOR);
                    IConfigChangeCallback _arg18 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result6 = registerContentValuesListCallback(_arg08, _arg18);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 9:
                    ContentValuesList _arg09 = (ContentValuesList) data.readTypedObject(ContentValuesList.CREATOR);
                    IConfigChangeCallback _arg19 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterContentValuesListCallback(_arg09, _arg19);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IConfigurationManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConfigurationManager.DESCRIPTOR;
            }

            @Override // vivo.app.epm.IConfigurationManager
            public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(switchName);
                    _data.writeString(fileName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    Switch _result = (Switch) _reply.readTypedObject(Switch.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public boolean registerSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(w, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public void unregisterSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(w, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public StringList getStandardList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(fileName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    StringList _result = (StringList) _reply.readTypedObject(StringList.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public boolean registerStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public void unregisterStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(fileName);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    ContentValuesList _result = (ContentValuesList) _reply.readTypedObject(ContentValuesList.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public boolean registerContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IConfigurationManager
            public void unregisterContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 8;
        }
    }
}
