package vivo.app.phonelock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoPhoneLockService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.phonelock.IVivoPhoneLockService";

    String getCommercial() throws RemoteException;

    byte[] getCommonByte(String str, byte[] bArr) throws RemoteException;

    String getCommonField(String str, String str2) throws RemoteException;

    String getCountryInfo() throws RemoteException;

    String getCustomize() throws RemoteException;

    String getDeviceInfo(String str, String str2) throws RemoteException;

    String getFieldOperateError() throws RemoteException;

    byte[] getPhoneLockBuffer() throws RemoteException;

    byte[] getPhoneLockByte(String str, byte[] bArr) throws RemoteException;

    String getPhoneLockField(String str, String str2) throws RemoteException;

    String getPhoneLockFieldForShow(String str, String str2) throws RemoteException;

    String getPhoneLockFieldFromBuffer(byte[] bArr, String str) throws RemoteException;

    String getTokenForAuth(String str) throws RemoteException;

    int isPhoneActivated() throws RemoteException;

    int isPhoneLocked() throws RemoteException;

    int isPhoneLockedEnable() throws RemoteException;

    int isSimLockNeedPassword() throws RemoteException;

    int isSimLocked() throws RemoteException;

    int isSimLockedEnable() throws RemoteException;

    int setCommercial(String str, String str2) throws RemoteException;

    int setCommonByteWithToken(String str, byte[] bArr, String str2) throws RemoteException;

    int setCommonFieldWithToken(String str, String str2, String str3) throws RemoteException;

    boolean setCountryInfo(String str) throws RemoteException;

    int setPhoneActivate(String str, String str2) throws RemoteException;

    int setPhoneLockByteWithToken(String str, byte[] bArr, String str2) throws RemoteException;

    int setPhoneLockEnable(String str, String str2) throws RemoteException;

    int setPhoneLockFieldWithToken(String str, String str2, String str3) throws RemoteException;

    int setPhoneLockPwWithAuth(String str, String str2) throws RemoteException;

    int setSimLockNeedPassword(String str, String str2) throws RemoteException;

    int setSimLockPwWithAuth(String str, String str2) throws RemoteException;

    int setSimLockedEnable(String str, String str2) throws RemoteException;

    int verifyPhoneLockPw(String str) throws RemoteException;

    int verifyPhoneLockPwWithAuth(String str, String str2) throws RemoteException;

    int verifySimLock(String str) throws RemoteException;

    public static class Default implements IVivoPhoneLockService {
        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setPhoneLockFieldWithToken(String key, String value, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getPhoneLockField(String key, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getPhoneLockFieldForShow(String key, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setPhoneLockByteWithToken(String key, byte[] value, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public byte[] getPhoneLockByte(String key, byte[] defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setPhoneLockEnable(String enable, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isPhoneLockedEnable() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isPhoneLocked() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setPhoneLockPwWithAuth(String password, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int verifyPhoneLockPwWithAuth(String password, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int verifyPhoneLockPw(String password) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setSimLockedEnable(String enable, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isSimLockedEnable() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isSimLocked() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setSimLockPwWithAuth(String pin, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int verifySimLock(String pin) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getTokenForAuth(String key) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isPhoneActivated() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setPhoneActivate(String isActivate, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getCustomize() throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getCommercial() throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setCommercial(String value, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int isSimLockNeedPassword() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setSimLockNeedPassword(String isNeed, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public byte[] getPhoneLockBuffer() throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getPhoneLockFieldFromBuffer(byte[] buffer, String field) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getDeviceInfo(String field, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setCommonFieldWithToken(String key, String value, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getCommonField(String key, String defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public int setCommonByteWithToken(String key, byte[] value, String token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public byte[] getCommonByte(String key, byte[] defaultValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getCountryInfo() throws RemoteException {
            return null;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public boolean setCountryInfo(String info) throws RemoteException {
            return false;
        }

        @Override // vivo.app.phonelock.IVivoPhoneLockService
        public String getFieldOperateError() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoPhoneLockService {
        static final int TRANSACTION_getCommercial = 21;
        static final int TRANSACTION_getCommonByte = 31;
        static final int TRANSACTION_getCommonField = 29;
        static final int TRANSACTION_getCountryInfo = 32;
        static final int TRANSACTION_getCustomize = 20;
        static final int TRANSACTION_getDeviceInfo = 27;
        static final int TRANSACTION_getFieldOperateError = 34;
        static final int TRANSACTION_getPhoneLockBuffer = 25;
        static final int TRANSACTION_getPhoneLockByte = 5;
        static final int TRANSACTION_getPhoneLockField = 2;
        static final int TRANSACTION_getPhoneLockFieldForShow = 3;
        static final int TRANSACTION_getPhoneLockFieldFromBuffer = 26;
        static final int TRANSACTION_getTokenForAuth = 17;
        static final int TRANSACTION_isPhoneActivated = 18;
        static final int TRANSACTION_isPhoneLocked = 8;
        static final int TRANSACTION_isPhoneLockedEnable = 7;
        static final int TRANSACTION_isSimLockNeedPassword = 23;
        static final int TRANSACTION_isSimLocked = 14;
        static final int TRANSACTION_isSimLockedEnable = 13;
        static final int TRANSACTION_setCommercial = 22;
        static final int TRANSACTION_setCommonByteWithToken = 30;
        static final int TRANSACTION_setCommonFieldWithToken = 28;
        static final int TRANSACTION_setCountryInfo = 33;
        static final int TRANSACTION_setPhoneActivate = 19;
        static final int TRANSACTION_setPhoneLockByteWithToken = 4;
        static final int TRANSACTION_setPhoneLockEnable = 6;
        static final int TRANSACTION_setPhoneLockFieldWithToken = 1;
        static final int TRANSACTION_setPhoneLockPwWithAuth = 9;
        static final int TRANSACTION_setSimLockNeedPassword = 24;
        static final int TRANSACTION_setSimLockPwWithAuth = 15;
        static final int TRANSACTION_setSimLockedEnable = 12;
        static final int TRANSACTION_verifyPhoneLockPw = 11;
        static final int TRANSACTION_verifyPhoneLockPwWithAuth = 10;
        static final int TRANSACTION_verifySimLock = 16;

        public Stub() {
            attachInterface(this, IVivoPhoneLockService.DESCRIPTOR);
        }

        public static IVivoPhoneLockService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoPhoneLockService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoPhoneLockService)) {
                return (IVivoPhoneLockService) iin;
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
                    return "setPhoneLockFieldWithToken";
                case 2:
                    return "getPhoneLockField";
                case 3:
                    return "getPhoneLockFieldForShow";
                case 4:
                    return "setPhoneLockByteWithToken";
                case 5:
                    return "getPhoneLockByte";
                case 6:
                    return "setPhoneLockEnable";
                case 7:
                    return "isPhoneLockedEnable";
                case 8:
                    return "isPhoneLocked";
                case 9:
                    return "setPhoneLockPwWithAuth";
                case 10:
                    return "verifyPhoneLockPwWithAuth";
                case 11:
                    return "verifyPhoneLockPw";
                case 12:
                    return "setSimLockedEnable";
                case 13:
                    return "isSimLockedEnable";
                case 14:
                    return "isSimLocked";
                case 15:
                    return "setSimLockPwWithAuth";
                case 16:
                    return "verifySimLock";
                case 17:
                    return "getTokenForAuth";
                case 18:
                    return "isPhoneActivated";
                case 19:
                    return "setPhoneActivate";
                case 20:
                    return "getCustomize";
                case 21:
                    return "getCommercial";
                case 22:
                    return "setCommercial";
                case 23:
                    return "isSimLockNeedPassword";
                case 24:
                    return "setSimLockNeedPassword";
                case 25:
                    return "getPhoneLockBuffer";
                case 26:
                    return "getPhoneLockFieldFromBuffer";
                case 27:
                    return "getDeviceInfo";
                case 28:
                    return "setCommonFieldWithToken";
                case 29:
                    return "getCommonField";
                case 30:
                    return "setCommonByteWithToken";
                case 31:
                    return "getCommonByte";
                case 32:
                    return "getCountryInfo";
                case 33:
                    return "setCountryInfo";
                case 34:
                    return "getFieldOperateError";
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
                data.enforceInterface(IVivoPhoneLockService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoPhoneLockService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = setPhoneLockFieldWithToken(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    String _result2 = getPhoneLockField(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    String _result3 = getPhoneLockFieldForShow(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeString(_result3);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    byte[] _arg14 = data.createByteArray();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    int _result4 = setPhoneLockByteWithToken(_arg04, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    byte[] _arg15 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result5 = getPhoneLockByte(_arg05, _arg15);
                    reply.writeNoException();
                    reply.writeByteArray(_result5);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    int _result6 = setPhoneLockEnable(_arg06, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    int _result7 = isPhoneLockedEnable();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    int _result8 = isPhoneLocked();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    String _arg07 = data.readString();
                    String _arg17 = data.readString();
                    data.enforceNoDataAvail();
                    int _result9 = setPhoneLockPwWithAuth(_arg07, _arg17);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 10:
                    String _arg08 = data.readString();
                    String _arg18 = data.readString();
                    data.enforceNoDataAvail();
                    int _result10 = verifyPhoneLockPwWithAuth(_arg08, _arg18);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 11:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    int _result11 = verifyPhoneLockPw(_arg09);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 12:
                    String _arg010 = data.readString();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    int _result12 = setSimLockedEnable(_arg010, _arg19);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 13:
                    int _result13 = isSimLockedEnable();
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 14:
                    int _result14 = isSimLocked();
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 15:
                    String _arg011 = data.readString();
                    String _arg110 = data.readString();
                    data.enforceNoDataAvail();
                    int _result15 = setSimLockPwWithAuth(_arg011, _arg110);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 16:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    int _result16 = verifySimLock(_arg012);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 17:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    String _result17 = getTokenForAuth(_arg013);
                    reply.writeNoException();
                    reply.writeString(_result17);
                    return true;
                case 18:
                    int _result18 = isPhoneActivated();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 19:
                    String _arg014 = data.readString();
                    String _arg111 = data.readString();
                    data.enforceNoDataAvail();
                    int _result19 = setPhoneActivate(_arg014, _arg111);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 20:
                    String _result20 = getCustomize();
                    reply.writeNoException();
                    reply.writeString(_result20);
                    return true;
                case 21:
                    String _result21 = getCommercial();
                    reply.writeNoException();
                    reply.writeString(_result21);
                    return true;
                case 22:
                    String _arg015 = data.readString();
                    String _arg112 = data.readString();
                    data.enforceNoDataAvail();
                    int _result22 = setCommercial(_arg015, _arg112);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 23:
                    int _result23 = isSimLockNeedPassword();
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 24:
                    String _arg016 = data.readString();
                    String _arg113 = data.readString();
                    data.enforceNoDataAvail();
                    int _result24 = setSimLockNeedPassword(_arg016, _arg113);
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 25:
                    byte[] _result25 = getPhoneLockBuffer();
                    reply.writeNoException();
                    reply.writeByteArray(_result25);
                    return true;
                case 26:
                    byte[] _arg017 = data.createByteArray();
                    String _arg114 = data.readString();
                    data.enforceNoDataAvail();
                    String _result26 = getPhoneLockFieldFromBuffer(_arg017, _arg114);
                    reply.writeNoException();
                    reply.writeString(_result26);
                    return true;
                case 27:
                    String _arg018 = data.readString();
                    String _arg115 = data.readString();
                    data.enforceNoDataAvail();
                    String _result27 = getDeviceInfo(_arg018, _arg115);
                    reply.writeNoException();
                    reply.writeString(_result27);
                    return true;
                case 28:
                    String _arg019 = data.readString();
                    String _arg116 = data.readString();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    int _result28 = setCommonFieldWithToken(_arg019, _arg116, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result28);
                    return true;
                case 29:
                    String _arg020 = data.readString();
                    String _arg117 = data.readString();
                    data.enforceNoDataAvail();
                    String _result29 = getCommonField(_arg020, _arg117);
                    reply.writeNoException();
                    reply.writeString(_result29);
                    return true;
                case 30:
                    String _arg021 = data.readString();
                    byte[] _arg118 = data.createByteArray();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    int _result30 = setCommonByteWithToken(_arg021, _arg118, _arg24);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 31:
                    String _arg022 = data.readString();
                    byte[] _arg119 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result31 = getCommonByte(_arg022, _arg119);
                    reply.writeNoException();
                    reply.writeByteArray(_result31);
                    return true;
                case 32:
                    String _result32 = getCountryInfo();
                    reply.writeNoException();
                    reply.writeString(_result32);
                    return true;
                case 33:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result33 = setCountryInfo(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 34:
                    String _result34 = getFieldOperateError();
                    reply.writeNoException();
                    reply.writeString(_result34);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoPhoneLockService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoPhoneLockService.DESCRIPTOR;
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setPhoneLockFieldWithToken(String key, String value, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(value);
                    _data.writeString(token);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getPhoneLockField(String key, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getPhoneLockFieldForShow(String key, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setPhoneLockByteWithToken(String key, byte[] value, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeByteArray(value);
                    _data.writeString(token);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public byte[] getPhoneLockByte(String key, byte[] defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeByteArray(defaultValue);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setPhoneLockEnable(String enable, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(enable);
                    _data.writeString(token);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isPhoneLockedEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isPhoneLocked() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setPhoneLockPwWithAuth(String password, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(password);
                    _data.writeString(token);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int verifyPhoneLockPwWithAuth(String password, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(password);
                    _data.writeString(token);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int verifyPhoneLockPw(String password) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(password);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setSimLockedEnable(String enable, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(enable);
                    _data.writeString(token);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isSimLockedEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isSimLocked() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setSimLockPwWithAuth(String pin, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(pin);
                    _data.writeString(token);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int verifySimLock(String pin) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(pin);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getTokenForAuth(String key) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isPhoneActivated() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setPhoneActivate(String isActivate, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(isActivate);
                    _data.writeString(token);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getCustomize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getCommercial() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setCommercial(String value, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(value);
                    _data.writeString(token);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int isSimLockNeedPassword() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setSimLockNeedPassword(String isNeed, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(isNeed);
                    _data.writeString(token);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public byte[] getPhoneLockBuffer() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getPhoneLockFieldFromBuffer(byte[] buffer, String field) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeByteArray(buffer);
                    _data.writeString(field);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getDeviceInfo(String field, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(field);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setCommonFieldWithToken(String key, String value, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(value);
                    _data.writeString(token);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getCommonField(String key, String defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(defaultValue);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public int setCommonByteWithToken(String key, byte[] value, String token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeByteArray(value);
                    _data.writeString(token);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public byte[] getCommonByte(String key, byte[] defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeByteArray(defaultValue);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getCountryInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public boolean setCountryInfo(String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    _data.writeString(info);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.phonelock.IVivoPhoneLockService
            public String getFieldOperateError() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPhoneLockService.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 33;
        }
    }
}
