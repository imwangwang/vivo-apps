package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ILcmConfigManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.ILcmConfigManager";

    String getFeatureAttribute(String str, String str2, String str3) throws RemoteException;

    String getFeatureVersion() throws RemoteException;

    String getProp(String str, String str2) throws RemoteException;

    String getPropVersion() throws RemoteException;

    boolean hasFeature(String str) throws RemoteException;

    boolean hasProperty(String str) throws RemoteException;

    boolean isFeatureSupport() throws RemoteException;

    boolean isPropSupport() throws RemoteException;

    boolean setProp(String str, String str2) throws RemoteException;

    public static class Default implements ILcmConfigManager {
        @Override // vivo.common.ILcmConfigManager
        public boolean isFeatureSupport() throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmConfigManager
        public String getFeatureVersion() throws RemoteException {
            return null;
        }

        @Override // vivo.common.ILcmConfigManager
        public boolean hasFeature(String feature) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmConfigManager
        public String getFeatureAttribute(String feature, String attr, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.common.ILcmConfigManager
        public boolean isPropSupport() throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmConfigManager
        public boolean hasProperty(String prop) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmConfigManager
        public String getPropVersion() throws RemoteException {
            return null;
        }

        @Override // vivo.common.ILcmConfigManager
        public String getProp(String prop, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.common.ILcmConfigManager
        public boolean setProp(String prop, String value) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ILcmConfigManager {
        static final int TRANSACTION_getFeatureAttribute = 4;
        static final int TRANSACTION_getFeatureVersion = 2;
        static final int TRANSACTION_getProp = 8;
        static final int TRANSACTION_getPropVersion = 7;
        static final int TRANSACTION_hasFeature = 3;
        static final int TRANSACTION_hasProperty = 6;
        static final int TRANSACTION_isFeatureSupport = 1;
        static final int TRANSACTION_isPropSupport = 5;
        static final int TRANSACTION_setProp = 9;

        public Stub() {
            attachInterface(this, ILcmConfigManager.DESCRIPTOR);
        }

        public static ILcmConfigManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILcmConfigManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ILcmConfigManager)) {
                return (ILcmConfigManager) iin;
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
                    return "isFeatureSupport";
                case 2:
                    return "getFeatureVersion";
                case 3:
                    return "hasFeature";
                case 4:
                    return "getFeatureAttribute";
                case 5:
                    return "isPropSupport";
                case 6:
                    return "hasProperty";
                case 7:
                    return "getPropVersion";
                case 8:
                    return "getProp";
                case 9:
                    return "setProp";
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
                data.enforceInterface(ILcmConfigManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILcmConfigManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = isFeatureSupport();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    String _result2 = getFeatureVersion();
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = hasFeature(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    String _arg02 = data.readString();
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    String _result4 = getFeatureAttribute(_arg02, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeString(_result4);
                    return true;
                case 5:
                    boolean _result5 = isPropSupport();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result6 = hasProperty(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    String _result7 = getPropVersion();
                    reply.writeNoException();
                    reply.writeString(_result7);
                    return true;
                case 8:
                    String _arg04 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    String _result8 = getProp(_arg04, _arg12);
                    reply.writeNoException();
                    reply.writeString(_result8);
                    return true;
                case 9:
                    String _arg05 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = setProp(_arg05, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ILcmConfigManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILcmConfigManager.DESCRIPTOR;
            }

            @Override // vivo.common.ILcmConfigManager
            public boolean isFeatureSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public String getFeatureVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public boolean hasFeature(String feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    _data.writeString(feature);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public String getFeatureAttribute(String feature, String attr, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    _data.writeString(feature);
                    _data.writeString(attr);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public boolean isPropSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public boolean hasProperty(String prop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    _data.writeString(prop);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public String getPropVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public String getProp(String prop, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    _data.writeString(prop);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmConfigManager
            public boolean setProp(String prop, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmConfigManager.DESCRIPTOR);
                    _data.writeString(prop);
                    _data.writeString(value);
                    this.mRemote.transact(9, _data, _reply, 0);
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
            return 8;
        }
    }
}
