package vivo.app.configuration;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.configuration.IConfigChangeCallback;
import vivo.app.configuration.IConfigReportCallback;

/* loaded from: classes5.dex */
public interface IConfigurationManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.configuration.IConfigurationManager";

    ContentValuesList getContentValuesList(String str, String str2) throws RemoteException;

    RawFileContent getRawFileContent(String str) throws RemoteException;

    StringList getStandardList(String str, String str2) throws RemoteException;

    Switch getSwitchState(String str, String str2) throws RemoteException;

    boolean registerCallback(BaseConfig baseConfig, int i, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    boolean registerReportCallback(IConfigReportCallback iConfigReportCallback) throws RemoteException;

    void unregisterCallback(BaseConfig baseConfig, int i, IConfigChangeCallback iConfigChangeCallback) throws RemoteException;

    public static class Default implements IConfigurationManager {
        @Override // vivo.app.configuration.IConfigurationManager
        public RawFileContent getRawFileContent(String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public StringList getStandardList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public boolean registerCallback(BaseConfig list, int type, IConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public void unregisterCallback(BaseConfig list, int type, IConfigChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.configuration.IConfigurationManager
        public boolean registerReportCallback(IConfigReportCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IConfigurationManager {
        static final int TRANSACTION_getContentValuesList = 4;
        static final int TRANSACTION_getRawFileContent = 1;
        static final int TRANSACTION_getStandardList = 3;
        static final int TRANSACTION_getSwitchState = 2;
        static final int TRANSACTION_registerCallback = 5;
        static final int TRANSACTION_registerReportCallback = 7;
        static final int TRANSACTION_unregisterCallback = 6;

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
                    return "getRawFileContent";
                case 2:
                    return "getSwitchState";
                case 3:
                    return "getStandardList";
                case 4:
                    return "getContentValuesList";
                case 5:
                    return "registerCallback";
                case 6:
                    return "unregisterCallback";
                case 7:
                    return "registerReportCallback";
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
                    data.enforceNoDataAvail();
                    RawFileContent _result = getRawFileContent(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    Switch _result2 = getSwitchState(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    StringList _result3 = getStandardList(_arg03, _arg12);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    ContentValuesList _result4 = getContentValuesList(_arg04, _arg13);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    BaseConfig _arg05 = (BaseConfig) data.readTypedObject(BaseConfig.CREATOR);
                    int _arg14 = data.readInt();
                    IConfigChangeCallback _arg2 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result5 = registerCallback(_arg05, _arg14, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    BaseConfig _arg06 = (BaseConfig) data.readTypedObject(BaseConfig.CREATOR);
                    int _arg15 = data.readInt();
                    IConfigChangeCallback _arg22 = IConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCallback(_arg06, _arg15, _arg22);
                    reply.writeNoException();
                    return true;
                case 7:
                    IConfigReportCallback _arg07 = IConfigReportCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result6 = registerReportCallback(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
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

            @Override // vivo.app.configuration.IConfigurationManager
            public RawFileContent getRawFileContent(String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(fileName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    RawFileContent _result = (RawFileContent) _reply.readTypedObject(RawFileContent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.configuration.IConfigurationManager
            public Switch getSwitchState(String switchName, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(switchName);
                    _data.writeString(fileName);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    Switch _result = (Switch) _reply.readTypedObject(Switch.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.configuration.IConfigurationManager
            public StringList getStandardList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(fileName);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    StringList _result = (StringList) _reply.readTypedObject(StringList.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.configuration.IConfigurationManager
            public ContentValuesList getContentValuesList(String name, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(fileName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    ContentValuesList _result = (ContentValuesList) _reply.readTypedObject(ContentValuesList.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.configuration.IConfigurationManager
            public boolean registerCallback(BaseConfig list, int type, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeInt(type);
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

            @Override // vivo.app.configuration.IConfigurationManager
            public void unregisterCallback(BaseConfig list, int type, IConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeTypedObject(list, 0);
                    _data.writeInt(type);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.configuration.IConfigurationManager
            public boolean registerReportCallback(IConfigReportCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConfigurationManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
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
            return 6;
        }
    }
}
