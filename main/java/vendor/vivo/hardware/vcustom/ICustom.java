package vendor.vivo.hardware.vcustom;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vendor.vivo.hardware.vcustom.ICustomCB;

/* loaded from: classes5.dex */
public interface ICustom extends IInterface {
    public static final String DESCRIPTOR = "vendor$vivo$hardware$vcustom$ICustom".replace('$', '.');
    public static final String HASH = "6a902920bfe9b8f930100cb1bac484d76dd3e237";
    public static final int VERSION = 2;

    int fieldOperator(int i, String str, String str2, byte[] bArr, ICustomCB iCustomCB) throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    public static class Default implements ICustom {
        @Override // vendor.vivo.hardware.vcustom.ICustom
        public int fieldOperator(int cmd, String fieldName, String value, byte[] inputData, ICustomCB cb) throws RemoteException {
            return 0;
        }

        @Override // vendor.vivo.hardware.vcustom.ICustom
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.vivo.hardware.vcustom.ICustom
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICustom {
        static final int TRANSACTION_fieldOperator = 1;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static ICustom asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ICustom)) {
                return (ICustom) iin;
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
                        String _arg1 = data.readString();
                        String _arg2 = data.readString();
                        byte[] _arg3 = data.createByteArray();
                        ICustomCB _arg4 = ICustomCB.Stub.asInterface(data.readStrongBinder());
                        data.enforceNoDataAvail();
                        int _result = fieldOperator(_arg0, _arg1, _arg2, _arg3, _arg4);
                        reply.writeNoException();
                        reply.writeInt(_result);
                        break;
                }
                return true;
            }
            reply.writeNoException();
            reply.writeInt(getInterfaceVersion());
            return true;
        }

        private static class Proxy implements ICustom {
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

            @Override // vendor.vivo.hardware.vcustom.ICustom
            public int fieldOperator(int cmd, String fieldName, String value, byte[] inputData, ICustomCB cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(cmd);
                    _data.writeString(fieldName);
                    _data.writeString(value);
                    _data.writeByteArray(inputData);
                    _data.writeStrongInterface(cb);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method fieldOperator is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.vivo.hardware.vcustom.ICustom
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

            @Override // vendor.vivo.hardware.vcustom.ICustom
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
