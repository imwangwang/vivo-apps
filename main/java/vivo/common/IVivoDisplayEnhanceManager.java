package vivo.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import vivo.common.IVivoDisplayEnhanceCallback;

/* loaded from: classes5.dex */
public interface IVivoDisplayEnhanceManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IVivoDisplayEnhanceManager";

    int getCurrentIcState() throws RemoteException;

    int getDisplayEnhanceConfigure(int i, int[] iArr, int i2) throws RemoteException;

    int getDisplayEnhanceMemcFps() throws RemoteException;

    int getDisplayEnhanceState(int i) throws RemoteException;

    int getDisplayEnhanceStepAllow() throws RemoteException;

    int getMTKMFRCConfigure(int i, int[] iArr, int i2) throws RemoteException;

    int getPackageSettingState(int i, String str) throws RemoteException;

    List<String> getSupportAppList(int i) throws RemoteException;

    void registerIcStateCallback(IVivoDisplayEnhanceCallback iVivoDisplayEnhanceCallback) throws RemoteException;

    void sendCommandToIC(Bundle bundle) throws RemoteException;

    int setDisplayEnhanceConfigure(int i, int[] iArr, int i2) throws RemoteException;

    int setDisplayEnhanceConfigureVGpu(int i, int[] iArr, int i2) throws RemoteException;

    void setDisplayEnhanceState(int i, int i2) throws RemoteException;

    int setMTKMFRCConfigure(int i, int[] iArr, int i2) throws RemoteException;

    void setPackageSettingState(int i, String str, int i2) throws RemoteException;

    void unregisterIcStateCallback(IVivoDisplayEnhanceCallback iVivoDisplayEnhanceCallback) throws RemoteException;

    public static class Default implements IVivoDisplayEnhanceManager {
        @Override // vivo.common.IVivoDisplayEnhanceManager
        public void setDisplayEnhanceState(int type, int state) throws RemoteException {
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getDisplayEnhanceState(int type) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public List<String> getSupportAppList(int type) throws RemoteException {
            return null;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getPackageSettingState(int type, String name) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public void setPackageSettingState(int type, String name, int state) throws RemoteException {
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int setDisplayEnhanceConfigure(int type, int[] values, int count) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getDisplayEnhanceConfigure(int type, int[] values, int count) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public void sendCommandToIC(Bundle bundle) throws RemoteException {
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public void registerIcStateCallback(IVivoDisplayEnhanceCallback callback) throws RemoteException {
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public void unregisterIcStateCallback(IVivoDisplayEnhanceCallback callback) throws RemoteException {
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getCurrentIcState() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int setMTKMFRCConfigure(int type, int[] values, int count) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getMTKMFRCConfigure(int type, int[] values, int count) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int setDisplayEnhanceConfigureVGpu(int type, int[] values, int count) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getDisplayEnhanceMemcFps() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoDisplayEnhanceManager
        public int getDisplayEnhanceStepAllow() throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoDisplayEnhanceManager {
        static final int TRANSACTION_getCurrentIcState = 11;
        static final int TRANSACTION_getDisplayEnhanceConfigure = 7;
        static final int TRANSACTION_getDisplayEnhanceMemcFps = 15;
        static final int TRANSACTION_getDisplayEnhanceState = 2;
        static final int TRANSACTION_getDisplayEnhanceStepAllow = 16;
        static final int TRANSACTION_getMTKMFRCConfigure = 13;
        static final int TRANSACTION_getPackageSettingState = 4;
        static final int TRANSACTION_getSupportAppList = 3;
        static final int TRANSACTION_registerIcStateCallback = 9;
        static final int TRANSACTION_sendCommandToIC = 8;
        static final int TRANSACTION_setDisplayEnhanceConfigure = 6;
        static final int TRANSACTION_setDisplayEnhanceConfigureVGpu = 14;
        static final int TRANSACTION_setDisplayEnhanceState = 1;
        static final int TRANSACTION_setMTKMFRCConfigure = 12;
        static final int TRANSACTION_setPackageSettingState = 5;
        static final int TRANSACTION_unregisterIcStateCallback = 10;

        public Stub() {
            attachInterface(this, IVivoDisplayEnhanceManager.DESCRIPTOR);
        }

        public static IVivoDisplayEnhanceManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoDisplayEnhanceManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoDisplayEnhanceManager)) {
                return (IVivoDisplayEnhanceManager) iin;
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
                    return "setDisplayEnhanceState";
                case 2:
                    return "getDisplayEnhanceState";
                case 3:
                    return "getSupportAppList";
                case 4:
                    return "getPackageSettingState";
                case 5:
                    return "setPackageSettingState";
                case 6:
                    return "setDisplayEnhanceConfigure";
                case 7:
                    return "getDisplayEnhanceConfigure";
                case 8:
                    return "sendCommandToIC";
                case 9:
                    return "registerIcStateCallback";
                case 10:
                    return "unregisterIcStateCallback";
                case 11:
                    return "getCurrentIcState";
                case 12:
                    return "setMTKMFRCConfigure";
                case 13:
                    return "getMTKMFRCConfigure";
                case 14:
                    return "setDisplayEnhanceConfigureVGpu";
                case 15:
                    return "getDisplayEnhanceMemcFps";
                case 16:
                    return "getDisplayEnhanceStepAllow";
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
            int[] _arg1;
            int[] _arg12;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IVivoDisplayEnhanceManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoDisplayEnhanceManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayEnhanceState(_arg0, _arg13);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = getDisplayEnhanceState(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result2 = getSupportAppList(_arg03);
                    reply.writeNoException();
                    reply.writeStringList(_result2);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    int _result3 = getPackageSettingState(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    String _arg15 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    setPackageSettingState(_arg05, _arg15, _arg2);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int[] _arg16 = data.createIntArray();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = setDisplayEnhanceConfigure(_arg06, _arg16, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg1_length = data.readInt();
                    if (_arg1_length < 0) {
                        _arg1 = null;
                    } else {
                        _arg1 = new int[_arg1_length];
                    }
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = getDisplayEnhanceConfigure(_arg07, _arg1, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    reply.writeIntArray(_arg1);
                    return true;
                case 8:
                    Bundle _arg08 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    sendCommandToIC(_arg08);
                    reply.writeNoException();
                    return true;
                case 9:
                    IVivoDisplayEnhanceCallback _arg09 = IVivoDisplayEnhanceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerIcStateCallback(_arg09);
                    reply.writeNoException();
                    return true;
                case 10:
                    IVivoDisplayEnhanceCallback _arg010 = IVivoDisplayEnhanceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterIcStateCallback(_arg010);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _result6 = getCurrentIcState();
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 12:
                    int _arg011 = data.readInt();
                    int[] _arg17 = data.createIntArray();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result7 = setMTKMFRCConfigure(_arg011, _arg17, _arg24);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 13:
                    int _arg012 = data.readInt();
                    int _arg1_length2 = data.readInt();
                    if (_arg1_length2 < 0) {
                        _arg12 = null;
                    } else {
                        _arg12 = new int[_arg1_length2];
                    }
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result8 = getMTKMFRCConfigure(_arg012, _arg12, _arg25);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    reply.writeIntArray(_arg12);
                    return true;
                case 14:
                    int _arg013 = data.readInt();
                    int[] _arg18 = data.createIntArray();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = setDisplayEnhanceConfigureVGpu(_arg013, _arg18, _arg26);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 15:
                    int _result10 = getDisplayEnhanceMemcFps();
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 16:
                    int _result11 = getDisplayEnhanceStepAllow();
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoDisplayEnhanceManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoDisplayEnhanceManager.DESCRIPTOR;
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public void setDisplayEnhanceState(int type, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(state);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getDisplayEnhanceState(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public List<String> getSupportAppList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getPackageSettingState(int type, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(name);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public void setPackageSettingState(int type, String name, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(name);
                    _data.writeInt(state);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int setDisplayEnhanceConfigure(int type, int[] values, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeIntArray(values);
                    _data.writeInt(count);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getDisplayEnhanceConfigure(int type, int[] values, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(values.length);
                    _data.writeInt(count);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readIntArray(values);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public void sendCommandToIC(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public void registerIcStateCallback(IVivoDisplayEnhanceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public void unregisterIcStateCallback(IVivoDisplayEnhanceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getCurrentIcState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int setMTKMFRCConfigure(int type, int[] values, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeIntArray(values);
                    _data.writeInt(count);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getMTKMFRCConfigure(int type, int[] values, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(values.length);
                    _data.writeInt(count);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readIntArray(values);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int setDisplayEnhanceConfigureVGpu(int type, int[] values, int count) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeIntArray(values);
                    _data.writeInt(count);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getDisplayEnhanceMemcFps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoDisplayEnhanceManager
            public int getDisplayEnhanceStepAllow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoDisplayEnhanceManager.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 15;
        }
    }
}
