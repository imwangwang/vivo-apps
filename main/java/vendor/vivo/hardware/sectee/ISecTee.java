package vendor.vivo.hardware.sectee;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vendor.vivo.hardware.sectee.IAlipayProcessCmdCB;
import vendor.vivo.hardware.sectee.IBioAttestCB;
import vendor.vivo.hardware.sectee.IExportAkCB;
import vendor.vivo.hardware.sectee.IExportAskCB;
import vendor.vivo.hardware.sectee.IExportEcdhPubValueCB;
import vendor.vivo.hardware.sectee.IExportFidoSignCB;
import vendor.vivo.hardware.sectee.IFinishSignCB;
import vendor.vivo.hardware.sectee.IGetAttkTypeCB;
import vendor.vivo.hardware.sectee.IGetDeviceIdCB;
import vendor.vivo.hardware.sectee.IInitSignCB;
import vendor.vivo.hardware.sectee.IOperateStringCB;
import vendor.vivo.hardware.sectee.IPasswordSafeSecurityCB;
import vendor.vivo.hardware.sectee.ISecurityKeyCB;
import vendor.vivo.hardware.sectee.ISimauthProcessCmdCB;

/* loaded from: classes5.dex */
public interface ISecTee extends IInterface {
    public static final String DESCRIPTOR = "vendor$vivo$hardware$sectee$ISecTee".replace('$', '.');
    public static final String HASH = "e674d38d403535d18b22b9242d9afc8cc25b0a0b";
    public static final int VERSION = 1;

    int alipayProcessCmd(int i, byte[] bArr, int i2, int[] iArr, IAlipayProcessCmdCB iAlipayProcessCmdCB) throws RemoteException;

    int alipaySetFaceId(int i, int i2) throws RemoteException;

    int checkVivoSign() throws RemoteException;

    int exportAskPublicKey(int i, int i2, IExportAskCB iExportAskCB) throws RemoteException;

    int exportAuthKeyPublicKey(int i, int i2, String str, IExportAkCB iExportAkCB) throws RemoteException;

    int exportEcdhPubValue(IExportEcdhPubValueCB iExportEcdhPubValueCB) throws RemoteException;

    int exportFidoSign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, IExportFidoSignCB iExportFidoSignCB) throws RemoteException;

    int finishSign(long j, IFinishSignCB iFinishSignCB) throws RemoteException;

    int generateAskKeyPair(int i, int i2) throws RemoteException;

    int generateAuthKeyPair(int i, int i2, String str) throws RemoteException;

    int getAttkType(IGetAttkTypeCB iGetAttkTypeCB) throws RemoteException;

    int getDeviceId(IGetDeviceIdCB iGetDeviceIdCB) throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    int hasAskAlready(int i, int i2) throws RemoteException;

    int hasAuthKey(int i, int i2, String str) throws RemoteException;

    int hasBindRpmb() throws RemoteException;

    int importEcdhPubValue(byte[] bArr, int i) throws RemoteException;

    int initSign(int i, int i2, String str, String str2, IInitSignCB iInitSignCB) throws RemoteException;

    int removeAllUidKey(int i, int i2) throws RemoteException;

    int removeAuthKey(int i, int i2, String str) throws RemoteException;

    int simauthProcessCmd(int i, int i2, byte[] bArr, ISimauthProcessCmdCB iSimauthProcessCmdCB) throws RemoteException;

    int transactVivoBioAttest(int i, int i2, String str, int i3, String str2, byte[] bArr, IBioAttestCB iBioAttestCB) throws RemoteException;

    int vivoOperateString(int i, int i2, String str, String str2, String str3, IOperateStringCB iOperateStringCB) throws RemoteException;

    int vivoPasswordSafeCrypto(int i, byte[] bArr, int i2, IPasswordSafeSecurityCB iPasswordSafeSecurityCB) throws RemoteException;

    int vivoPasswordSafeCryptoClear() throws RemoteException;

    int vivoSecurityKeyOperate(int i, int i2, int i3, int i4, String str, int i5, String str2, String str3, byte[] bArr, int i6, ISecurityKeyCB iSecurityKeyCB) throws RemoteException;

    public static class Default implements ISecTee {
        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int alipayProcessCmd(int nInputSize, byte[] pInput, int nfplistSize, int[] pfplist, IAlipayProcessCmdCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int alipaySetFaceId(int face_id, int display_id) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int checkVivoSign() throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int exportAskPublicKey(int user_id, int uid, IExportAskCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int exportAuthKeyPublicKey(int user_id, int uid, String name, IExportAkCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int exportEcdhPubValue(IExportEcdhPubValueCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int exportFidoSign(byte[] token, int token_length, byte[] third_ecckey, int key_length, byte[] counter, int counter_length, IExportFidoSignCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int finishSign(long session, IFinishSignCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int generateAskKeyPair(int user_id, int uid) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int generateAuthKeyPair(int user_id, int uid, String name) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int getAttkType(IGetAttkTypeCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int getDeviceId(IGetDeviceIdCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int hasAskAlready(int user_id, int uid) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int hasAuthKey(int user_id, int uid, String name) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int hasBindRpmb() throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int importEcdhPubValue(byte[] inputData, int inputDataLen) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int initSign(int user_id, int uid, String name, String challenge, IInitSignCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int removeAllUidKey(int user_id, int uid) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int removeAuthKey(int user_id, int uid, String name) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int simauthProcessCmd(int cmd_id, int nInputSize, byte[] pInput, ISimauthProcessCmdCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int transactVivoBioAttest(int totalLength, int packageNameLength, String packageName, int appPublicKeyLength, String appPublicKey, byte[] inputData, IBioAttestCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int vivoOperateString(int uid, int type, String packageName, String signture, String str, IOperateStringCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int vivoPasswordSafeCrypto(int type, byte[] inputData, int inputDataLen, IPasswordSafeSecurityCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int vivoSecurityKeyOperate(int mode, int operateType, int encryptType, int keyType, String packageName, int keyVersion, String keyName, String publicKey, byte[] inputData, int inputDataLen, ISecurityKeyCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int vivoPasswordSafeCryptoClear() throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecTee
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISecTee {
        static final int TRANSACTION_alipayProcessCmd = 1;
        static final int TRANSACTION_alipaySetFaceId = 2;
        static final int TRANSACTION_checkVivoSign = 3;
        static final int TRANSACTION_exportAskPublicKey = 4;
        static final int TRANSACTION_exportAuthKeyPublicKey = 5;
        static final int TRANSACTION_exportEcdhPubValue = 6;
        static final int TRANSACTION_exportFidoSign = 7;
        static final int TRANSACTION_finishSign = 8;
        static final int TRANSACTION_generateAskKeyPair = 9;
        static final int TRANSACTION_generateAuthKeyPair = 10;
        static final int TRANSACTION_getAttkType = 11;
        static final int TRANSACTION_getDeviceId = 12;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_hasAskAlready = 13;
        static final int TRANSACTION_hasAuthKey = 14;
        static final int TRANSACTION_hasBindRpmb = 15;
        static final int TRANSACTION_importEcdhPubValue = 16;
        static final int TRANSACTION_initSign = 17;
        static final int TRANSACTION_removeAllUidKey = 18;
        static final int TRANSACTION_removeAuthKey = 19;
        static final int TRANSACTION_simauthProcessCmd = 20;
        static final int TRANSACTION_transactVivoBioAttest = 21;
        static final int TRANSACTION_vivoOperateString = 22;
        static final int TRANSACTION_vivoPasswordSafeCrypto = 23;
        static final int TRANSACTION_vivoPasswordSafeCryptoClear = 25;
        static final int TRANSACTION_vivoSecurityKeyOperate = 24;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static ISecTee asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ISecTee)) {
                return (ISecTee) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String descriptor = DESCRIPTOR;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == 16777215) {
                reply.writeNoException();
                reply.writeInt(getInterfaceVersion());
                return true;
            }
            if (code == 16777214) {
                reply.writeNoException();
                reply.writeString(getInterfaceHash());
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    byte[] _arg1 = data.createByteArray();
                    int _arg2 = data.readInt();
                    int[] _arg3 = (int[]) data.createFixedArray(int[].class, 5);
                    IAlipayProcessCmdCB _arg4 = IAlipayProcessCmdCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result = alipayProcessCmd(_arg0, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    break;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result2 = alipaySetFaceId(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    break;
                case 3:
                    int _result3 = checkVivoSign();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    break;
                case 4:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    IExportAskCB _arg22 = IExportAskCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result4 = exportAskPublicKey(_arg03, _arg13, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    break;
                case 5:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    String _arg23 = data.readString();
                    IExportAkCB _arg32 = IExportAkCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result5 = exportAuthKeyPublicKey(_arg04, _arg14, _arg23, _arg32);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    break;
                case 6:
                    IExportEcdhPubValueCB _arg05 = IExportEcdhPubValueCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result6 = exportEcdhPubValue(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    break;
                case 7:
                    byte[] _arg06 = data.createByteArray();
                    int _arg15 = data.readInt();
                    byte[] _arg24 = data.createByteArray();
                    int _arg33 = data.readInt();
                    byte[] _arg42 = data.createByteArray();
                    int _arg5 = data.readInt();
                    IExportFidoSignCB _arg6 = IExportFidoSignCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result7 = exportFidoSign(_arg06, _arg15, _arg24, _arg33, _arg42, _arg5, _arg6);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    break;
                case 8:
                    long _arg07 = data.readLong();
                    IFinishSignCB _arg16 = IFinishSignCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result8 = finishSign(_arg07, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    break;
                case 9:
                    int _arg08 = data.readInt();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = generateAskKeyPair(_arg08, _arg17);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    break;
                case 10:
                    int _arg09 = data.readInt();
                    int _arg18 = data.readInt();
                    String _arg25 = data.readString();
                    data.enforceNoDataAvail();
                    int _result10 = generateAuthKeyPair(_arg09, _arg18, _arg25);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    break;
                case 11:
                    IGetAttkTypeCB _arg010 = IGetAttkTypeCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result11 = getAttkType(_arg010);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    break;
                case 12:
                    IGetDeviceIdCB _arg011 = IGetDeviceIdCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result12 = getDeviceId(_arg011);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    break;
                case 13:
                    int _arg012 = data.readInt();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result13 = hasAskAlready(_arg012, _arg19);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    break;
                case 14:
                    int _arg013 = data.readInt();
                    int _arg110 = data.readInt();
                    String _arg26 = data.readString();
                    data.enforceNoDataAvail();
                    int _result14 = hasAuthKey(_arg013, _arg110, _arg26);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    break;
                case 15:
                    int _result15 = hasBindRpmb();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    break;
                case 16:
                    byte[] _arg014 = data.createByteArray();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result16 = importEcdhPubValue(_arg014, _arg111);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    break;
                case 17:
                    int _arg015 = data.readInt();
                    int _arg112 = data.readInt();
                    String _arg27 = data.readString();
                    String _arg34 = data.readString();
                    IInitSignCB _arg43 = IInitSignCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result17 = initSign(_arg015, _arg112, _arg27, _arg34, _arg43);
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    break;
                case 18:
                    int _arg016 = data.readInt();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result18 = removeAllUidKey(_arg016, _arg113);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    break;
                case 19:
                    int _arg017 = data.readInt();
                    int _arg114 = data.readInt();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    int _result19 = removeAuthKey(_arg017, _arg114, _arg28);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    break;
                case 20:
                    int _arg018 = data.readInt();
                    int _arg115 = data.readInt();
                    byte[] _arg29 = data.createByteArray();
                    ISimauthProcessCmdCB _arg35 = ISimauthProcessCmdCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result20 = simauthProcessCmd(_arg018, _arg115, _arg29, _arg35);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    break;
                case 21:
                    int _arg019 = data.readInt();
                    int _arg116 = data.readInt();
                    String _arg210 = data.readString();
                    int _arg36 = data.readInt();
                    String _arg44 = data.readString();
                    byte[] _arg52 = data.createByteArray();
                    IBioAttestCB _arg62 = IBioAttestCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result21 = transactVivoBioAttest(_arg019, _arg116, _arg210, _arg36, _arg44, _arg52, _arg62);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    break;
                case 22:
                    int _arg020 = data.readInt();
                    int _arg117 = data.readInt();
                    String _arg211 = data.readString();
                    String _arg37 = data.readString();
                    String _arg45 = data.readString();
                    IOperateStringCB _arg53 = IOperateStringCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result22 = vivoOperateString(_arg020, _arg117, _arg211, _arg37, _arg45, _arg53);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    break;
                case 23:
                    int _arg021 = data.readInt();
                    byte[] _arg118 = data.createByteArray();
                    int _arg212 = data.readInt();
                    IPasswordSafeSecurityCB _arg38 = IPasswordSafeSecurityCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result23 = vivoPasswordSafeCrypto(_arg021, _arg118, _arg212, _arg38);
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    break;
                case 24:
                    int _arg022 = data.readInt();
                    int _arg119 = data.readInt();
                    int _arg213 = data.readInt();
                    int _arg39 = data.readInt();
                    String _arg46 = data.readString();
                    int _arg54 = data.readInt();
                    String _arg63 = data.readString();
                    String _arg7 = data.readString();
                    byte[] _arg8 = data.createByteArray();
                    int _arg9 = data.readInt();
                    ISecurityKeyCB _arg10 = ISecurityKeyCB.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result24 = vivoSecurityKeyOperate(_arg022, _arg119, _arg213, _arg39, _arg46, _arg54, _arg63, _arg7, _arg8, _arg9, _arg10);
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    break;
                case 25:
                    int _result25 = vivoPasswordSafeCryptoClear();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    break;
            }
            return true;
        }

        private static class Proxy implements ISecTee {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int alipayProcessCmd(int nInputSize, byte[] pInput, int nfplistSize, int[] pfplist, IAlipayProcessCmdCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(nInputSize);
                    _data.writeByteArray(pInput);
                    _data.writeInt(nfplistSize);
                    _data.writeFixedArray(pfplist, 0, 5);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method alipayProcessCmd is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int alipaySetFaceId(int face_id, int display_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(face_id);
                    _data.writeInt(display_id);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method alipaySetFaceId is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int checkVivoSign() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method checkVivoSign is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int exportAskPublicKey(int user_id, int uid, IExportAskCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method exportAskPublicKey is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int exportAuthKeyPublicKey(int user_id, int uid, String name, IExportAkCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeString(name);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method exportAuthKeyPublicKey is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int exportEcdhPubValue(IExportEcdhPubValueCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method exportEcdhPubValue is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int exportFidoSign(byte[] token, int token_length, byte[] third_ecckey, int key_length, byte[] counter, int counter_length, IExportFidoSignCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeByteArray(token);
                    _data.writeInt(token_length);
                    _data.writeByteArray(third_ecckey);
                    _data.writeInt(key_length);
                    _data.writeByteArray(counter);
                    _data.writeInt(counter_length);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method exportFidoSign is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int finishSign(long session, IFinishSignCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeLong(session);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method finishSign is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int generateAskKeyPair(int user_id, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method generateAskKeyPair is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int generateAuthKeyPair(int user_id, int uid, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeString(name);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method generateAuthKeyPair is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int getAttkType(IGetAttkTypeCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAttkType is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int getDeviceId(IGetDeviceIdCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDeviceId is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int hasAskAlready(int user_id, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hasAskAlready is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int hasAuthKey(int user_id, int uid, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeString(name);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hasAuthKey is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int hasBindRpmb() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hasBindRpmb is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int importEcdhPubValue(byte[] inputData, int inputDataLen) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeByteArray(inputData);
                    _data.writeInt(inputDataLen);
                    boolean _status = this.mRemote.transact(16, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method importEcdhPubValue is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int initSign(int user_id, int uid, String name, String challenge, IInitSignCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeString(name);
                    _data.writeString(challenge);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(17, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method initSign is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int removeAllUidKey(int user_id, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    boolean _status = this.mRemote.transact(18, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method removeAllUidKey is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int removeAuthKey(int user_id, int uid, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(user_id);
                    _data.writeInt(uid);
                    _data.writeString(name);
                    boolean _status = this.mRemote.transact(19, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method removeAuthKey is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int simauthProcessCmd(int cmd_id, int nInputSize, byte[] pInput, ISimauthProcessCmdCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(cmd_id);
                    _data.writeInt(nInputSize);
                    _data.writeByteArray(pInput);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(20, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method simauthProcessCmd is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int transactVivoBioAttest(int totalLength, int packageNameLength, String packageName, int appPublicKeyLength, String appPublicKey, byte[] inputData, IBioAttestCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(totalLength);
                    _data.writeInt(packageNameLength);
                    _data.writeString(packageName);
                    _data.writeInt(appPublicKeyLength);
                    _data.writeString(appPublicKey);
                    _data.writeByteArray(inputData);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(21, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method transactVivoBioAttest is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int vivoOperateString(int uid, int type, String packageName, String signture, String str, IOperateStringCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(type);
                    _data.writeString(packageName);
                    _data.writeString(signture);
                    _data.writeString(str);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(22, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method vivoOperateString is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int vivoPasswordSafeCrypto(int type, byte[] inputData, int inputDataLen, IPasswordSafeSecurityCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeByteArray(inputData);
                    _data.writeInt(inputDataLen);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(23, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method vivoPasswordSafeCrypto is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int vivoSecurityKeyOperate(int mode, int operateType, int encryptType, int keyType, String packageName, int keyVersion, String keyName, String publicKey, byte[] inputData, int inputDataLen, ISecurityKeyCB cb) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(mode);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeInt(operateType);
                    try {
                        _data.writeInt(encryptType);
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(keyType);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(packageName);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(keyVersion);
                    try {
                        _data.writeString(keyName);
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeString(publicKey);
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeByteArray(inputData);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(inputDataLen);
                    try {
                        _data.writeStrongInterface(cb);
                    } catch (Throwable th10) {
                        th = th10;
                    }
                    try {
                        boolean _status = this.mRemote.transact(24, _data, _reply, 0);
                        if (!_status) {
                            throw new RemoteException("Method vivoSecurityKeyOperate is unimplemented.");
                        }
                        _reply.readException();
                        int _result = _reply.readInt();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int vivoPasswordSafeCryptoClear() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(25, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method vivoPasswordSafeCryptoClear is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(16777215, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.vivo.hardware.sectee.ISecTee
            public synchronized String getInterfaceHash() throws RemoteException {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(16777214, data, reply, 0);
                        reply.readException();
                        this.mCachedHash = reply.readString();
                        reply.recycle();
                        data.recycle();
                    } catch (Throwable th) {
                        reply.recycle();
                        data.recycle();
                        throw th;
                    }
                }
                return this.mCachedHash;
            }
        }
    }
}
