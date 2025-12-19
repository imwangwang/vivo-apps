package vivo.app.nightmode;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;
import vivo.app.nightmode.INightModeAppConfigChangeCallback;

/* loaded from: classes5.dex */
public interface IVivoNightModeManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.nightmode.IVivoNightModeManager";

    void disableNightMode(String str) throws RemoteException;

    boolean disableThirdAppNightMode(String str) throws RemoteException;

    void enableNightMode(String str, boolean z, boolean z2) throws RemoteException;

    boolean enableThirdAppNightMode(String str) throws RemoteException;

    int getCurrentSystemUser() throws RemoteException;

    float getLimitedGreyValue() throws RemoteException;

    String getNightCssString() throws RemoteException;

    Map getNightModeThirdAppMap() throws RemoteException;

    boolean isDisableNightMode(String str) throws RemoteException;

    boolean isForceAppEnabled(String str) throws RemoteException;

    boolean isInlineWhiteActivityList(ComponentName componentName) throws RemoteException;

    boolean isNightModeSwitching() throws RemoteException;

    boolean isNightModeWhiteApp(String str) throws RemoteException;

    boolean isRectifyGreyValueFinished() throws RemoteException;

    boolean isResumedActivity(String str, String str2) throws RemoteException;

    boolean needForWebView(String str) throws RemoteException;

    boolean neverChangedMode() throws RemoteException;

    boolean registerNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback iNightModeAppConfigChangeCallback) throws RemoteException;

    void saveDarkModeStatusForMultiLand(String str, int i, int i2) throws RemoteException;

    boolean unregisterNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback iNightModeAppConfigChangeCallback) throws RemoteException;

    public static class Default implements IVivoNightModeManager {
        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean neverChangedMode() throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isNightModeSwitching() throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isDisableNightMode(String name) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public void disableNightMode(String name) throws RemoteException {
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean needForWebView(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public void enableNightMode(String pkg, boolean enable, boolean byUser) throws RemoteException {
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isNightModeWhiteApp(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isResumedActivity(String pkgName, String activityName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public int getCurrentSystemUser() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isInlineWhiteActivityList(ComponentName activity) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isForceAppEnabled(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean isRectifyGreyValueFinished() throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public float getLimitedGreyValue() throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public Map getNightModeThirdAppMap() throws RemoteException {
            return null;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean enableThirdAppNightMode(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean disableThirdAppNightMode(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean registerNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public boolean unregisterNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public String getNightCssString() throws RemoteException {
            return null;
        }

        @Override // vivo.app.nightmode.IVivoNightModeManager
        public void saveDarkModeStatusForMultiLand(String dbName, int state, int uid) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoNightModeManager {
        static final int TRANSACTION_disableNightMode = 4;
        static final int TRANSACTION_disableThirdAppNightMode = 16;
        static final int TRANSACTION_enableNightMode = 6;
        static final int TRANSACTION_enableThirdAppNightMode = 15;
        static final int TRANSACTION_getCurrentSystemUser = 9;
        static final int TRANSACTION_getLimitedGreyValue = 13;
        static final int TRANSACTION_getNightCssString = 19;
        static final int TRANSACTION_getNightModeThirdAppMap = 14;
        static final int TRANSACTION_isDisableNightMode = 3;
        static final int TRANSACTION_isForceAppEnabled = 11;
        static final int TRANSACTION_isInlineWhiteActivityList = 10;
        static final int TRANSACTION_isNightModeSwitching = 2;
        static final int TRANSACTION_isNightModeWhiteApp = 7;
        static final int TRANSACTION_isRectifyGreyValueFinished = 12;
        static final int TRANSACTION_isResumedActivity = 8;
        static final int TRANSACTION_needForWebView = 5;
        static final int TRANSACTION_neverChangedMode = 1;
        static final int TRANSACTION_registerNightModeAppConfigChangedListener = 17;
        static final int TRANSACTION_saveDarkModeStatusForMultiLand = 20;
        static final int TRANSACTION_unregisterNightModeAppConfigChangedListener = 18;

        public Stub() {
            attachInterface(this, IVivoNightModeManager.DESCRIPTOR);
        }

        public static IVivoNightModeManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoNightModeManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoNightModeManager)) {
                return (IVivoNightModeManager) iin;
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
                    return "neverChangedMode";
                case 2:
                    return "isNightModeSwitching";
                case 3:
                    return "isDisableNightMode";
                case 4:
                    return "disableNightMode";
                case 5:
                    return "needForWebView";
                case 6:
                    return "enableNightMode";
                case 7:
                    return "isNightModeWhiteApp";
                case 8:
                    return "isResumedActivity";
                case 9:
                    return "getCurrentSystemUser";
                case 10:
                    return "isInlineWhiteActivityList";
                case 11:
                    return "isForceAppEnabled";
                case 12:
                    return "isRectifyGreyValueFinished";
                case 13:
                    return "getLimitedGreyValue";
                case 14:
                    return "getNightModeThirdAppMap";
                case 15:
                    return "enableThirdAppNightMode";
                case 16:
                    return "disableThirdAppNightMode";
                case 17:
                    return "registerNightModeAppConfigChangedListener";
                case 18:
                    return "unregisterNightModeAppConfigChangedListener";
                case 19:
                    return "getNightCssString";
                case 20:
                    return "saveDarkModeStatusForMultiLand";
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
                data.enforceInterface(IVivoNightModeManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoNightModeManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = neverChangedMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = isNightModeSwitching();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = isDisableNightMode(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    disableNightMode(_arg02);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = needForWebView(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 6:
                    String _arg04 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    boolean _arg2 = data.readBoolean();
                    data.enforceNoDataAvail();
                    enableNightMode(_arg04, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result5 = isNightModeWhiteApp(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result6 = isResumedActivity(_arg06, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 9:
                    int _result7 = getCurrentSystemUser();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 10:
                    ComponentName _arg07 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result8 = isInlineWhiteActivityList(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = isForceAppEnabled(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 12:
                    boolean _result10 = isRectifyGreyValueFinished();
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 13:
                    float _result11 = getLimitedGreyValue();
                    reply.writeNoException();
                    reply.writeFloat(_result11);
                    return true;
                case 14:
                    Map _result12 = getNightModeThirdAppMap();
                    reply.writeNoException();
                    reply.writeMap(_result12);
                    return true;
                case 15:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = enableThirdAppNightMode(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 16:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result14 = disableThirdAppNightMode(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 17:
                    INightModeAppConfigChangeCallback _arg011 = INightModeAppConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result15 = registerNightModeAppConfigChangedListener(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 18:
                    INightModeAppConfigChangeCallback _arg012 = INightModeAppConfigChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result16 = unregisterNightModeAppConfigChangedListener(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 19:
                    String _result17 = getNightCssString();
                    reply.writeNoException();
                    reply.writeString(_result17);
                    return true;
                case 20:
                    String _arg013 = data.readString();
                    int _arg13 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    saveDarkModeStatusForMultiLand(_arg013, _arg13, _arg22);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoNightModeManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoNightModeManager.DESCRIPTOR;
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean neverChangedMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isNightModeSwitching() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isDisableNightMode(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public void disableNightMode(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean needForWebView(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public void enableNightMode(String pkg, boolean enable, boolean byUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeBoolean(enable);
                    _data.writeBoolean(byUser);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isNightModeWhiteApp(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isResumedActivity(String pkgName, String activityName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(activityName);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public int getCurrentSystemUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isInlineWhiteActivityList(ComponentName activity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeTypedObject(activity, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isForceAppEnabled(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean isRectifyGreyValueFinished() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public float getLimitedGreyValue() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public Map getNightModeThirdAppMap() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean enableThirdAppNightMode(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean disableThirdAppNightMode(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean registerNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public boolean unregisterNightModeAppConfigChangedListener(INightModeAppConfigChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public String getNightCssString() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.nightmode.IVivoNightModeManager
            public void saveDarkModeStatusForMultiLand(String dbName, int state, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNightModeManager.DESCRIPTOR);
                    _data.writeString(dbName);
                    _data.writeInt(state);
                    _data.writeInt(uid);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 19;
        }
    }
}
