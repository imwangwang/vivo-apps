package vendor.vivo.hardware.sectee;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ISecurityKeyCB extends IInterface {
    public static final String DESCRIPTOR = "vendor$vivo$hardware$sectee$ISecurityKeyCB".replace('$', '.');
    public static final String HASH = "e674d38d403535d18b22b9242d9afc8cc25b0a0b";
    public static final int VERSION = 1;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    void onValues(int i, byte[] bArr, int i2, int i3, String str, byte[] bArr2, int i4) throws RemoteException;

    public static class Default implements ISecurityKeyCB {
        @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
        public void onValues(int resultCode, byte[] outData, int outDataLen, int keyVersion, String uniqueId, byte[] publicKeyHash, int needUpdateKey) throws RemoteException {
        }

        @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISecurityKeyCB {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_onValues = 1;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static ISecurityKeyCB asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ISecurityKeyCB)) {
                return (ISecurityKeyCB) iin;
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
            if (code != 16777215) {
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
                        int _arg3 = data.readInt();
                        String _arg4 = data.readString();
                        byte[] _arg5 = (byte[]) data.createFixedArray(byte[].class, 64);
                        int _arg6 = data.readInt();
                        data.enforceNoDataAvail();
                        onValues(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
                        reply.writeNoException();
                        break;
                }
                return true;
            }
            reply.writeNoException();
            reply.writeInt(getInterfaceVersion());
            return true;
        }

        private static class Proxy implements ISecurityKeyCB {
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

            @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
            public void onValues(int resultCode, byte[] outData, int outDataLen, int keyVersion, String uniqueId, byte[] publicKeyHash, int needUpdateKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(resultCode);
                    _data.writeByteArray(outData);
                    _data.writeInt(outDataLen);
                    _data.writeInt(keyVersion);
                    _data.writeString(uniqueId);
                    _data.writeFixedArray(publicKeyHash, 0, 64);
                    _data.writeInt(needUpdateKey);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method onValues is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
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

            @Override // vendor.vivo.hardware.sectee.ISecurityKeyCB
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
