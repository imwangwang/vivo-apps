package vendor.vivo.hardware.vcustom;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ICustomCB extends IInterface {
    public static final String DESCRIPTOR = "vendor$vivo$hardware$vcustom$ICustomCB".replace('$', '.');
    public static final String HASH = "6a902920bfe9b8f930100cb1bac484d76dd3e237";
    public static final int VERSION = 2;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    void onNotify(int i, byte[] bArr, int i2, int i3) throws RemoteException;

    void onNotify_2_0(int i, byte[] bArr, int i2, int i3, String str) throws RemoteException;

    public static class Default implements ICustomCB {
        @Override // vendor.vivo.hardware.vcustom.ICustomCB
        public void onNotify(int result, byte[] outValue, int outValueLen, int outData) throws RemoteException {
        }

        @Override // vendor.vivo.hardware.vcustom.ICustomCB
        public void onNotify_2_0(int result, byte[] outValue, int outValueLen, int outData, String errorMsg) throws RemoteException {
        }

        @Override // vendor.vivo.hardware.vcustom.ICustomCB
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.vivo.hardware.vcustom.ICustomCB
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICustomCB {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_onNotify = 1;
        static final int TRANSACTION_onNotify_2_0 = 2;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static ICustomCB asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ICustomCB)) {
                return (ICustomCB) iin;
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
                        data.enforceNoDataAvail();
                        onNotify(_arg0, _arg1, _arg2, _arg3);
                        reply.writeNoException();
                        return true;
                    case 2:
                        int _arg02 = data.readInt();
                        byte[] _arg12 = data.createByteArray();
                        int _arg22 = data.readInt();
                        int _arg32 = data.readInt();
                        String _arg4 = data.readString();
                        data.enforceNoDataAvail();
                        onNotify_2_0(_arg02, _arg12, _arg22, _arg32, _arg4);
                        reply.writeNoException();
                        return true;
                    default:
                        return super.onTransact(code, data, reply, flags);
                }
            }
            reply.writeNoException();
            reply.writeInt(getInterfaceVersion());
            return true;
        }

        private static class Proxy implements ICustomCB {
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

            @Override // vendor.vivo.hardware.vcustom.ICustomCB
            public void onNotify(int result, byte[] outValue, int outValueLen, int outData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(result);
                    _data.writeByteArray(outValue);
                    _data.writeInt(outValueLen);
                    _data.writeInt(outData);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method onNotify is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.vcustom.ICustomCB
            public void onNotify_2_0(int result, byte[] outValue, int outValueLen, int outData, String errorMsg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(result);
                    _data.writeByteArray(outValue);
                    _data.writeInt(outValueLen);
                    _data.writeInt(outData);
                    _data.writeString(errorMsg);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method onNotify_2_0 is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.vcustom.ICustomCB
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

            @Override // vendor.vivo.hardware.vcustom.ICustomCB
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
