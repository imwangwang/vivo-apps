package vendor.vivo.hardware.sectee.V1_0;

import android.hardware.biometrics.face.AcquiredInfo;
import android.internal.hidl.base.V1_0.DebugInfo;
import android.internal.hidl.base.V1_0.IBase;
import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.NativeHandle;
import android.os.RemoteException;
import com.android.internal.midi.MidiConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes5.dex */
public interface ISecTee extends IBase {
    public static final String kInterfaceName = "vendor.vivo.hardware.sectee@1.0::ISecTee";

    int alipayProcessCmd(int i, ArrayList<Byte> arrayList, int i2, int[] iArr, IAlipayProcessCmdCB iAlipayProcessCmdCB) throws RemoteException;

    int alipaySetFaceId(int i, int i2) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase, android.os.IHwInterface
    IHwBinder asBinder();

    int checkVivoSign() throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    void debug(NativeHandle nativeHandle, ArrayList<String> arrayList) throws RemoteException;

    int exportAskPublicKey(int i, int i2, IExportAskCB iExportAskCB) throws RemoteException;

    int exportAuthKeyPublicKey(int i, int i2, String str, IExportAkCB iExportAkCB) throws RemoteException;

    int exportEcdhPubValue(IExportEcdhPubValueCB iExportEcdhPubValueCB) throws RemoteException;

    int exportFidoSign(ArrayList<Byte> arrayList, int i, ArrayList<Byte> arrayList2, int i2, ArrayList<Byte> arrayList3, int i3, IExportFidoSignCB iExportFidoSignCB) throws RemoteException;

    int finishSign(long j, IFinishSignCB iFinishSignCB) throws RemoteException;

    int generateAskKeyPair(int i, int i2) throws RemoteException;

    int generateAuthKeyPair(int i, int i2, String str) throws RemoteException;

    int getAttkType(IGetAttkTypeCB iGetAttkTypeCB) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    DebugInfo getDebugInfo() throws RemoteException;

    int getDeviceId(IGetDeviceIdCB iGetDeviceIdCB) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    ArrayList<byte[]> getHashChain() throws RemoteException;

    int hasAskAlready(int i, int i2) throws RemoteException;

    int hasAuthKey(int i, int i2, String str) throws RemoteException;

    int hasBindRpmb() throws RemoteException;

    int importEcdhPubValue(ArrayList<Byte> arrayList, int i) throws RemoteException;

    int initSign(int i, int i2, String str, String str2, IInitSignCB iInitSignCB) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    ArrayList<String> interfaceChain() throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    String interfaceDescriptor() throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    void notifySyspropsChanged() throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    void ping() throws RemoteException;

    int removeAllUidKey(int i, int i2) throws RemoteException;

    int removeAuthKey(int i, int i2, String str) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    void setHALInstrumentation() throws RemoteException;

    int simauthProcessCmd(int i, int i2, ArrayList<Byte> arrayList, ISimauthProcessCmdCB iSimauthProcessCmdCB) throws RemoteException;

    int transactVivoBioAttest(int i, int i2, String str, int i3, String str2, ArrayList<Byte> arrayList, IBioAttestCB iBioAttestCB) throws RemoteException;

    @Override // android.internal.hidl.base.V1_0.IBase
    boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) throws RemoteException;

    int vivoOperateString(int i, int i2, String str, String str2, String str3, IOperateStringCB iOperateStringCB) throws RemoteException;

    int vivoPasswordSafeCrypto(int i, ArrayList<Byte> arrayList, int i2, IPasswordSafeSecurityCB iPasswordSafeSecurityCB) throws RemoteException;

    int vivoSecurityKeyOperate(int i, int i2, int i3, int i4, String str, int i5, String str2, String str3, ArrayList<Byte> arrayList, int i6, ISecurityKeyCB iSecurityKeyCB) throws RemoteException;

    static ISecTee asInterface(IHwBinder binder) {
        if (binder == null) {
            return null;
        }
        IHwInterface iface = binder.queryLocalInterface(kInterfaceName);
        if (iface != null && (iface instanceof ISecTee)) {
            return (ISecTee) iface;
        }
        ISecTee proxy = new Proxy(binder);
        try {
            Iterator<String> it = proxy.interfaceChain().iterator();
            while (it.hasNext()) {
                String descriptor = it.next();
                if (descriptor.equals(kInterfaceName)) {
                    return proxy;
                }
            }
        } catch (RemoteException e) {
        }
        return null;
    }

    static ISecTee castFrom(IHwInterface iface) {
        if (iface == null) {
            return null;
        }
        return asInterface(iface.asBinder());
    }

    static ISecTee getService(String serviceName, boolean retry) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName, retry));
    }

    static ISecTee getService(boolean retry) throws RemoteException {
        return getService("default", retry);
    }

    @Deprecated
    static ISecTee getService(String serviceName) throws RemoteException {
        return asInterface(HwBinder.getService(kInterfaceName, serviceName));
    }

    @Deprecated
    static ISecTee getService() throws RemoteException {
        return getService("default");
    }

    public static final class Proxy implements ISecTee {
        private IHwBinder mRemote;

        public Proxy(IHwBinder remote) {
            this.mRemote = (IHwBinder) Objects.requireNonNull(remote);
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this.mRemote;
        }

        public String toString() {
            try {
                return interfaceDescriptor() + "@Proxy";
            } catch (RemoteException e) {
                return "[class or subclass of vendor.vivo.hardware.sectee@1.0::ISecTee]@Proxy";
            }
        }

        public final boolean equals(Object other) {
            return HidlSupport.interfacesEqual(this, other);
        }

        public final int hashCode() {
            return asBinder().hashCode();
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int generateAskKeyPair(int user_id, int uid) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(1, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int exportAskPublicKey(int user_id, int uid, IExportAskCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(2, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int hasAskAlready(int user_id, int uid) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(3, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int generateAuthKeyPair(int user_id, int uid, String name) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeString(name);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(4, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int hasAuthKey(int user_id, int uid, String name) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeString(name);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(5, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int removeAuthKey(int user_id, int uid, String name) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeString(name);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(6, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int exportAuthKeyPublicKey(int user_id, int uid, String name, IExportAkCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeString(name);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(7, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int removeAllUidKey(int user_id, int uid) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(8, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int initSign(int user_id, int uid, String name, String challenge, IInitSignCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(user_id);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeString(name);
            _hidl_request.writeString(challenge);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(9, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int finishSign(long session, IFinishSignCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt64(session);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(10, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int getDeviceId(IGetDeviceIdCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(11, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int transactVivoBioAttest(int totalLength, int packageNameLength, String packageName, int appPublicKeyLength, String appPublicKey, ArrayList<Byte> inputData, IBioAttestCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(totalLength);
            _hidl_request.writeInt32(packageNameLength);
            _hidl_request.writeString(packageName);
            _hidl_request.writeInt32(appPublicKeyLength);
            _hidl_request.writeString(appPublicKey);
            _hidl_request.writeInt8Vector(inputData);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(12, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int vivoSecurityKeyOperate(int mode, int operateType, int encryptType, int keyType, String packageName, int keyVersion, String keyName, String publicKey, ArrayList<Byte> inputData, int inputDataLen, ISecurityKeyCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(mode);
            _hidl_request.writeInt32(operateType);
            _hidl_request.writeInt32(encryptType);
            _hidl_request.writeInt32(keyType);
            _hidl_request.writeString(packageName);
            _hidl_request.writeInt32(keyVersion);
            _hidl_request.writeString(keyName);
            _hidl_request.writeString(publicKey);
            _hidl_request.writeInt8Vector(inputData);
            _hidl_request.writeInt32(inputDataLen);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(13, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int alipayProcessCmd(int nInputSize, ArrayList<Byte> pInput, int nfplistSize, int[] pfplist, IAlipayProcessCmdCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(nInputSize);
            _hidl_request.writeInt8Vector(pInput);
            _hidl_request.writeInt32(nfplistSize);
            HwBlob _hidl_blob = new HwBlob(20);
            if (pfplist == null || pfplist.length != 5) {
                throw new IllegalArgumentException("Array element is not of the expected length");
            }
            _hidl_blob.putInt32Array(0L, pfplist);
            _hidl_request.writeBuffer(_hidl_blob);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(14, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int simauthProcessCmd(int cmd_id, int nInputSize, ArrayList<Byte> pInput, ISimauthProcessCmdCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(cmd_id);
            _hidl_request.writeInt32(nInputSize);
            _hidl_request.writeInt8Vector(pInput);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(15, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int vivoOperateString(int uid, int type, String packageName, String signture, String str, IOperateStringCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(uid);
            _hidl_request.writeInt32(type);
            _hidl_request.writeString(packageName);
            _hidl_request.writeString(signture);
            _hidl_request.writeString(str);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(16, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int alipaySetFaceId(int face_id, int display_id) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(face_id);
            _hidl_request.writeInt32(display_id);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(17, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int getAttkType(IGetAttkTypeCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(18, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_result = _hidl_reply.readInt32();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int hasBindRpmb() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(19, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int checkVivoSign() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(20, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_result = _hidl_reply.readInt32();
                return _hidl_out_result;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int vivoPasswordSafeCrypto(int type, ArrayList<Byte> inputData, int inputDataLen, IPasswordSafeSecurityCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt32(type);
            _hidl_request.writeInt8Vector(inputData);
            _hidl_request.writeInt32(inputDataLen);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(21, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int exportEcdhPubValue(IExportEcdhPubValueCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(22, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int importEcdhPubValue(ArrayList<Byte> inputData, int inputDataLen) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt8Vector(inputData);
            _hidl_request.writeInt32(inputDataLen);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(23, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee
        public int exportFidoSign(ArrayList<Byte> token, int token_length, ArrayList<Byte> third_ecckey, int key_length, ArrayList<Byte> counter, int counter_length, IExportFidoSignCB cb) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(ISecTee.kInterfaceName);
            _hidl_request.writeInt8Vector(token);
            _hidl_request.writeInt32(token_length);
            _hidl_request.writeInt8Vector(third_ecckey);
            _hidl_request.writeInt32(key_length);
            _hidl_request.writeInt8Vector(counter);
            _hidl_request.writeInt32(counter_length);
            _hidl_request.writeStrongBinder(cb == null ? null : cb.asBinder());
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(24, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                int _hidl_out_error = _hidl_reply.readInt32();
                return _hidl_out_error;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public ArrayList<String> interfaceChain() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256067662, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<String> _hidl_out_descriptors = _hidl_reply.readStringVector();
                return _hidl_out_descriptors;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public void debug(NativeHandle fd, ArrayList<String> options) throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            _hidl_request.writeNativeHandle(fd);
            _hidl_request.writeStringVector(options);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256131655, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public String interfaceDescriptor() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256136003, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                String _hidl_out_descriptor = _hidl_reply.readString();
                return _hidl_out_descriptor;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public ArrayList<byte[]> getHashChain() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256398152, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                ArrayList<byte[]> _hidl_out_hashchain = new ArrayList<>();
                HwBlob _hidl_blob = _hidl_reply.readBuffer(16L);
                int _hidl_vec_size = _hidl_blob.getInt32(8L);
                HwBlob childBlob = _hidl_reply.readEmbeddedBuffer(_hidl_vec_size * 32, _hidl_blob.handle(), 0L, true);
                _hidl_out_hashchain.clear();
                for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
                    byte[] _hidl_vec_element = new byte[32];
                    long _hidl_array_offset_1 = _hidl_index_0 * 32;
                    childBlob.copyToInt8Array(_hidl_array_offset_1, _hidl_vec_element, 32);
                    _hidl_out_hashchain.add(_hidl_vec_element);
                }
                return _hidl_out_hashchain;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public void setHALInstrumentation() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256462420, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) throws RemoteException {
            return this.mRemote.linkToDeath(recipient, cookie);
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public void ping() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(256921159, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public DebugInfo getDebugInfo() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(257049926, _hidl_request, _hidl_reply, 0);
                _hidl_reply.verifySuccess();
                _hidl_request.releaseTemporaryStorage();
                DebugInfo _hidl_out_info = new DebugInfo();
                _hidl_out_info.readFromParcel(_hidl_reply);
                return _hidl_out_info;
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public void notifySyspropsChanged() throws RemoteException {
            HwParcel _hidl_request = new HwParcel();
            _hidl_request.writeInterfaceToken(IBase.kInterfaceName);
            HwParcel _hidl_reply = new HwParcel();
            try {
                this.mRemote.transact(257120595, _hidl_request, _hidl_reply, 1);
                _hidl_request.releaseTemporaryStorage();
            } finally {
                _hidl_reply.release();
            }
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) throws RemoteException {
            return this.mRemote.unlinkToDeath(recipient);
        }
    }

    public static abstract class Stub extends HwBinder implements ISecTee {
        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase, android.os.IHwInterface
        public IHwBinder asBinder() {
            return this;
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final ArrayList<String> interfaceChain() {
            return new ArrayList<>(Arrays.asList(ISecTee.kInterfaceName, IBase.kInterfaceName));
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public void debug(NativeHandle fd, ArrayList<String> options) {
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final String interfaceDescriptor() {
            return ISecTee.kInterfaceName;
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{-106, 59, -10, -73, -16, 2, -75, 83, -2, -85, 60, 0, -27, 102, -62, -99, 105, 31, 86, -21, 78, -17, AcquiredInfo.SENSOR_DIRTY, 120, 64, -18, -100, 82, -78, 79, -43, 6}, new byte[]{-20, 127, -41, -98, MidiConstants.STATUS_CHANNEL_PRESSURE, 45, -6, -123, -68, 73, -108, 38, -83, -82, 62, -66, 35, -17, 5, 36, MidiConstants.STATUS_SONG_SELECT, -51, 105, 87, AcquiredInfo.ROLL_TOO_EXTREME, -109, 36, -72, 59, AcquiredInfo.FIRST_FRAME_RECEIVED, -54, 76}));
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final void setHALInstrumentation() {
        }

        @Override // android.os.IHwBinder, android.hardware.cas.V1_0.ICas, android.internal.hidl.base.V1_0.IBase
        public final boolean linkToDeath(IHwBinder.DeathRecipient recipient, long cookie) {
            return true;
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final void ping() {
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final DebugInfo getDebugInfo() {
            DebugInfo info = new DebugInfo();
            info.pid = HidlSupport.getPidIfSharable();
            info.ptr = 0L;
            info.arch = 0;
            return info;
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.ISecTee, android.internal.hidl.base.V1_0.IBase
        public final void notifySyspropsChanged() {
            HwBinder.enableInstrumentation();
        }

        @Override // android.os.IHwBinder, android.hardware.cas.V1_0.ICas, android.internal.hidl.base.V1_0.IBase
        public final boolean unlinkToDeath(IHwBinder.DeathRecipient recipient) {
            return true;
        }

        @Override // android.os.IHwBinder
        public IHwInterface queryLocalInterface(String descriptor) {
            if (ISecTee.kInterfaceName.equals(descriptor)) {
                return this;
            }
            return null;
        }

        public void registerAsService(String serviceName) throws RemoteException {
            registerService(serviceName);
        }

        public String toString() {
            return interfaceDescriptor() + "@Stub";
        }

        @Override // android.os.HwBinder
        public void onTransact(int _hidl_code, HwParcel _hidl_request, HwParcel _hidl_reply, int _hidl_flags) throws RemoteException {
            switch (_hidl_code) {
                case 1:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id = _hidl_request.readInt32();
                    int uid = _hidl_request.readInt32();
                    int _hidl_out_error = generateAskKeyPair(user_id, uid);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error);
                    _hidl_reply.send();
                    return;
                case 2:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id2 = _hidl_request.readInt32();
                    int uid2 = _hidl_request.readInt32();
                    IExportAskCB cb = IExportAskCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error2 = exportAskPublicKey(user_id2, uid2, cb);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error2);
                    _hidl_reply.send();
                    return;
                case 3:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id3 = _hidl_request.readInt32();
                    int uid3 = _hidl_request.readInt32();
                    int _hidl_out_error3 = hasAskAlready(user_id3, uid3);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error3);
                    _hidl_reply.send();
                    return;
                case 4:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id4 = _hidl_request.readInt32();
                    int uid4 = _hidl_request.readInt32();
                    String name = _hidl_request.readString();
                    int _hidl_out_error4 = generateAuthKeyPair(user_id4, uid4, name);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error4);
                    _hidl_reply.send();
                    return;
                case 5:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id5 = _hidl_request.readInt32();
                    int uid5 = _hidl_request.readInt32();
                    String name2 = _hidl_request.readString();
                    int _hidl_out_error5 = hasAuthKey(user_id5, uid5, name2);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error5);
                    _hidl_reply.send();
                    return;
                case 6:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id6 = _hidl_request.readInt32();
                    int uid6 = _hidl_request.readInt32();
                    String name3 = _hidl_request.readString();
                    int _hidl_out_error6 = removeAuthKey(user_id6, uid6, name3);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error6);
                    _hidl_reply.send();
                    return;
                case 7:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id7 = _hidl_request.readInt32();
                    int uid7 = _hidl_request.readInt32();
                    String name4 = _hidl_request.readString();
                    IExportAkCB cb2 = IExportAkCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error7 = exportAuthKeyPublicKey(user_id7, uid7, name4, cb2);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error7);
                    _hidl_reply.send();
                    return;
                case 8:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id8 = _hidl_request.readInt32();
                    int uid8 = _hidl_request.readInt32();
                    int _hidl_out_error8 = removeAllUidKey(user_id8, uid8);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error8);
                    _hidl_reply.send();
                    return;
                case 9:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int user_id9 = _hidl_request.readInt32();
                    int uid9 = _hidl_request.readInt32();
                    String name5 = _hidl_request.readString();
                    String challenge = _hidl_request.readString();
                    IInitSignCB cb3 = IInitSignCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error9 = initSign(user_id9, uid9, name5, challenge, cb3);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error9);
                    _hidl_reply.send();
                    return;
                case 10:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    long session = _hidl_request.readInt64();
                    IFinishSignCB cb4 = IFinishSignCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error10 = finishSign(session, cb4);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error10);
                    _hidl_reply.send();
                    return;
                case 11:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    IGetDeviceIdCB cb5 = IGetDeviceIdCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error11 = getDeviceId(cb5);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error11);
                    _hidl_reply.send();
                    return;
                case 12:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int totalLength = _hidl_request.readInt32();
                    int packageNameLength = _hidl_request.readInt32();
                    String packageName = _hidl_request.readString();
                    int appPublicKeyLength = _hidl_request.readInt32();
                    String appPublicKey = _hidl_request.readString();
                    ArrayList<Byte> inputData = _hidl_request.readInt8Vector();
                    IBioAttestCB cb6 = IBioAttestCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error12 = transactVivoBioAttest(totalLength, packageNameLength, packageName, appPublicKeyLength, appPublicKey, inputData, cb6);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error12);
                    _hidl_reply.send();
                    return;
                case 13:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int mode = _hidl_request.readInt32();
                    int operateType = _hidl_request.readInt32();
                    int encryptType = _hidl_request.readInt32();
                    int keyType = _hidl_request.readInt32();
                    String packageName2 = _hidl_request.readString();
                    int keyVersion = _hidl_request.readInt32();
                    String keyName = _hidl_request.readString();
                    String publicKey = _hidl_request.readString();
                    ArrayList<Byte> inputData2 = _hidl_request.readInt8Vector();
                    int inputDataLen = _hidl_request.readInt32();
                    ISecurityKeyCB cb7 = ISecurityKeyCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error13 = vivoSecurityKeyOperate(mode, operateType, encryptType, keyType, packageName2, keyVersion, keyName, publicKey, inputData2, inputDataLen, cb7);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error13);
                    _hidl_reply.send();
                    return;
                case 14:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int nInputSize = _hidl_request.readInt32();
                    ArrayList<Byte> pInput = _hidl_request.readInt8Vector();
                    int nfplistSize = _hidl_request.readInt32();
                    int[] pfplist = new int[5];
                    _hidl_request.readBuffer(20L).copyToInt32Array(0L, pfplist, 5);
                    IAlipayProcessCmdCB cb8 = IAlipayProcessCmdCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error14 = alipayProcessCmd(nInputSize, pInput, nfplistSize, pfplist, cb8);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error14);
                    _hidl_reply.send();
                    return;
                case 15:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int cmd_id = _hidl_request.readInt32();
                    int nInputSize2 = _hidl_request.readInt32();
                    ArrayList<Byte> pInput2 = _hidl_request.readInt8Vector();
                    ISimauthProcessCmdCB cb9 = ISimauthProcessCmdCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error15 = simauthProcessCmd(cmd_id, nInputSize2, pInput2, cb9);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error15);
                    _hidl_reply.send();
                    return;
                case 16:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int uid10 = _hidl_request.readInt32();
                    int type = _hidl_request.readInt32();
                    String packageName3 = _hidl_request.readString();
                    String signture = _hidl_request.readString();
                    String str = _hidl_request.readString();
                    IOperateStringCB cb10 = IOperateStringCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error16 = vivoOperateString(uid10, type, packageName3, signture, str, cb10);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error16);
                    _hidl_reply.send();
                    return;
                case 17:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int face_id = _hidl_request.readInt32();
                    int display_id = _hidl_request.readInt32();
                    int _hidl_out_error17 = alipaySetFaceId(face_id, display_id);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error17);
                    _hidl_reply.send();
                    return;
                case 18:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    IGetAttkTypeCB cb11 = IGetAttkTypeCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_result = getAttkType(cb11);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_result);
                    _hidl_reply.send();
                    return;
                case 19:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int _hidl_out_error18 = hasBindRpmb();
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error18);
                    _hidl_reply.send();
                    return;
                case 20:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int _hidl_out_result2 = checkVivoSign();
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_result2);
                    _hidl_reply.send();
                    return;
                case 21:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    int type2 = _hidl_request.readInt32();
                    ArrayList<Byte> inputData3 = _hidl_request.readInt8Vector();
                    int inputDataLen2 = _hidl_request.readInt32();
                    IPasswordSafeSecurityCB cb12 = IPasswordSafeSecurityCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error19 = vivoPasswordSafeCrypto(type2, inputData3, inputDataLen2, cb12);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error19);
                    _hidl_reply.send();
                    return;
                case 22:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    IExportEcdhPubValueCB cb13 = IExportEcdhPubValueCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error20 = exportEcdhPubValue(cb13);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error20);
                    _hidl_reply.send();
                    return;
                case 23:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    ArrayList<Byte> inputData4 = _hidl_request.readInt8Vector();
                    int inputDataLen3 = _hidl_request.readInt32();
                    int _hidl_out_error21 = importEcdhPubValue(inputData4, inputDataLen3);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error21);
                    _hidl_reply.send();
                    return;
                case 24:
                    _hidl_request.enforceInterface(ISecTee.kInterfaceName);
                    ArrayList<Byte> token = _hidl_request.readInt8Vector();
                    int token_length = _hidl_request.readInt32();
                    ArrayList<Byte> third_ecckey = _hidl_request.readInt8Vector();
                    int key_length = _hidl_request.readInt32();
                    ArrayList<Byte> counter = _hidl_request.readInt8Vector();
                    int counter_length = _hidl_request.readInt32();
                    IExportFidoSignCB cb14 = IExportFidoSignCB.asInterface(_hidl_request.readStrongBinder());
                    int _hidl_out_error22 = exportFidoSign(token, token_length, third_ecckey, key_length, counter, counter_length, cb14);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeInt32(_hidl_out_error22);
                    _hidl_reply.send();
                    return;
                case 256067662:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    ArrayList<String> _hidl_out_descriptors = interfaceChain();
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeStringVector(_hidl_out_descriptors);
                    _hidl_reply.send();
                    return;
                case 256131655:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    NativeHandle fd = _hidl_request.readNativeHandle();
                    ArrayList<String> options = _hidl_request.readStringVector();
                    debug(fd, options);
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.send();
                    return;
                case 256136003:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    String _hidl_out_descriptor = interfaceDescriptor();
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.writeString(_hidl_out_descriptor);
                    _hidl_reply.send();
                    return;
                case 256398152:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    ArrayList<byte[]> _hidl_out_hashchain = getHashChain();
                    _hidl_reply.writeStatus(0);
                    HwBlob _hidl_blob = new HwBlob(16);
                    int _hidl_vec_size = _hidl_out_hashchain.size();
                    _hidl_blob.putInt32(8L, _hidl_vec_size);
                    _hidl_blob.putBool(12L, false);
                    HwBlob childBlob = new HwBlob(_hidl_vec_size * 32);
                    for (int _hidl_index_0 = 0; _hidl_index_0 < _hidl_vec_size; _hidl_index_0++) {
                        long _hidl_array_offset_1 = _hidl_index_0 * 32;
                        byte[] _hidl_array_item_1 = _hidl_out_hashchain.get(_hidl_index_0);
                        if (_hidl_array_item_1 == null || _hidl_array_item_1.length != 32) {
                            throw new IllegalArgumentException("Array element is not of the expected length");
                        }
                        childBlob.putInt8Array(_hidl_array_offset_1, _hidl_array_item_1);
                    }
                    _hidl_blob.putBlob(0L, childBlob);
                    _hidl_reply.writeBuffer(_hidl_blob);
                    _hidl_reply.send();
                    return;
                case 256462420:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    setHALInstrumentation();
                    return;
                case 256660548:
                default:
                    return;
                case 256921159:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    ping();
                    _hidl_reply.writeStatus(0);
                    _hidl_reply.send();
                    return;
                case 257049926:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    DebugInfo _hidl_out_info = getDebugInfo();
                    _hidl_reply.writeStatus(0);
                    _hidl_out_info.writeToParcel(_hidl_reply);
                    _hidl_reply.send();
                    return;
                case 257120595:
                    _hidl_request.enforceInterface(IBase.kInterfaceName);
                    notifySyspropsChanged();
                    return;
            }
        }
    }
}
