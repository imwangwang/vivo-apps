package vivo.app.epm;

import android.content.ContentValues;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.epm.IConfigChangeCallback;

/* loaded from: classes5.dex */
public interface IExceptionPolicyManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.epm.IExceptionPolicyManager";

    ContentValuesList getContentValuesList(String str, String str2) throws RemoteException;

    StringList getStandardList(String str, String str2) throws RemoteException;

    Switch getSwitchState(String str, String str2) throws RemoteException;

    boolean registerContentValuesListCallback(ContentValuesList contentValuesList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    boolean registerStandardListChangeCallback(StringList stringList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    boolean registerSwitchChangeCallback(Switch r1, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void reportEvent(int i, long j, String str) throws RemoteException;

    void reportEventWithMap(int i, long j, ContentValues contentValues) throws RemoteException;

    void unregisterContentValuesListCallback(ContentValuesList contentValuesList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void unregisterStandardListChangeCallback(StringList stringList, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    void unregisterSwitchChangeCallback(Switch r1, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    public static class Default implements IExceptionPolicyManager {
        @Override // vivo.app.epm.IExceptionPolicyManager
        public void reportEvent(int eventType, long timestamp, String message) throws RemoteException {
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public void reportEventWithMap(int eventType, long timestamp, ContentValues content) throws RemoteException {
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public StringList getStandardList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public boolean registerSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public void unregisterSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public boolean registerStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public void unregisterStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public boolean registerContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.epm.IExceptionPolicyManager
        public void unregisterContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IExceptionPolicyManager {
        static final int TRANSACTION_getContentValuesList = 5;
        static final int TRANSACTION_getStandardList = 4;
        static final int TRANSACTION_getSwitchState = 3;
        static final int TRANSACTION_registerContentValuesListCallback = 10;
        static final int TRANSACTION_registerStandardListChangeCallback = 8;
        static final int TRANSACTION_registerSwitchChangeCallback = 6;
        static final int TRANSACTION_reportEvent = 1;
        static final int TRANSACTION_reportEventWithMap = 2;
        static final int TRANSACTION_unregisterContentValuesListCallback = 11;
        static final int TRANSACTION_unregisterStandardListChangeCallback = 9;
        static final int TRANSACTION_unregisterSwitchChangeCallback = 7;

        public Stub() {
            attachInterface(this, IExceptionPolicyManager.DESCRIPTOR);
        }

        public static IExceptionPolicyManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IExceptionPolicyManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IExceptionPolicyManager)) {
                return (IExceptionPolicyManager) iin;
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
                    return "reportEvent";
                case 2:
                    return "reportEventWithMap";
                case 3:
                    return "getSwitchState";
                case 4:
                    return "getStandardList";
                case 5:
                    return "getContentValuesList";
                case 6:
                    return "registerSwitchChangeCallback";
                case 7:
                    return "unregisterSwitchChangeCallback";
                case 8:
                    return "registerStandardListChangeCallback";
                case 9:
                    return "unregisterStandardListChangeCallback";
                case 10:
                    return "registerContentValuesListCallback";
                case 11:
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
                data.enforceInterface(IExceptionPolicyManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IExceptionPolicyManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    long _arg1 = data.readLong();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    reportEvent(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    long _arg12 = data.readLong();
                    ContentValues _arg22 = (ContentValues) data.readTypedObject(ContentValues.CREATOR);
                    data.enforceNoDataAvail();
                    reportEventWithMap(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    Switch _result = getSwitchState(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    StringList _result2 = getStandardList(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    String _arg15 = data.readString();
                    data.enforceNoDataAvail();
                    ContentValuesList _result3 = getContentValuesList(_arg05, _arg15);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 6:
                    Switch _arg06 = (Switch) data.readTypedObject(Switch.CREATOR);
                    IConfigChangeCallback _arg16 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result4 = registerSwitchChangeCallback(_arg06, _arg16);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 7:
                    Switch _arg07 = (Switch) data.readTypedObject(Switch.CREATOR);
                    IConfigChangeCallback _arg17 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSwitchChangeCallback(_arg07, _arg17);
                    reply.writeNoException();
                    return true;
                case 8:
                    StringList _arg08 = (StringList) data.readTypedObject(StringList.CREATOR);
                    IConfigChangeCallback _arg18 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result5 = registerStandardListChangeCallback(_arg08, _arg18);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 9:
                    StringList _arg09 = (StringList) data.readTypedObject(StringList.CREATOR);
                    IConfigChangeCallback _arg19 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStandardListChangeCallback(_arg09, _arg19);
                    reply.writeNoException();
                    return true;
                case 10:
                    ContentValuesList _arg010 = (ContentValuesList) data.readTypedObject(ContentValuesList.CREATOR);
                    IConfigChangeCallback _arg110 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result6 = registerContentValuesListCallback(_arg010, _arg110);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 11:
                    ContentValuesList _arg011 = (ContentValuesList) data.readTypedObject(ContentValuesList.CREATOR);
                    IConfigChangeCallback _arg111 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterContentValuesListCallback(_arg011, _arg111);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IExceptionPolicyManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IExceptionPolicyManager.DESCRIPTOR;
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public void reportEvent(int eventType, long timestamp, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeLong(timestamp);
                    _data.writeString(message);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public void reportEventWithMap(int eventType, long timestamp, ContentValues content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeLong(timestamp);
                    _data.writeTypedObject(content, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeString(switchName);
                    _data.writeString(fileName);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    Switch _result = (Switch) _reply.readTypedObject(Switch.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public StringList getStandardList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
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

            @Override // vivo.app.epm.IExceptionPolicyManager
            public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(fileName);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    ContentValuesList _result = (ContentValuesList) _reply.readTypedObject(ContentValuesList.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public boolean registerSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeTypedObject(w, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public void unregisterSwitchChangeCallback(Switch w, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeTypedObject(w, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public boolean registerStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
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

            @Override // vivo.app.epm.IExceptionPolicyManager
            public void unregisterStandardListChangeCallback(StringList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public boolean registerContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IExceptionPolicyManager
            public void unregisterContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IExceptionPolicyManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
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
