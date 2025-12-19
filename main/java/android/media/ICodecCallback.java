package android.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface ICodecCallback extends IInterface {
    public static final String DESCRIPTOR = "android.media.ICodecCallback";

    int getUid() throws RemoteException;

    void onFrameUpdate(int i, int i2, long j, long j2, boolean z) throws RemoteException;

    void onFrameUpdateTimeout(int i, int i2, long j, long j2) throws RemoteException;

    void onFrameWithEndFlag(int i, int i2, long j, long j2) throws RemoteException;

    void onStreamEnd(int i, int i2, long j) throws RemoteException;

    void onStreamSmooth(int i, int i2, long j, long j2) throws RemoteException;

    void onStreamStart(int i, int i2, long j) throws RemoteException;

    public static class Default implements ICodecCallback {
        @Override // android.media.ICodecCallback
        public int getUid() throws RemoteException {
            return 0;
        }

        @Override // android.media.ICodecCallback
        public void onStreamStart(int uid, int streamId, long timestamp) throws RemoteException {
        }

        @Override // android.media.ICodecCallback
        public void onStreamEnd(int uid, int streamId, long timestamp) throws RemoteException {
        }

        @Override // android.media.ICodecCallback
        public void onFrameUpdate(int uid, int streamId, long frameId, long timestamp, boolean hasEndFlag) throws RemoteException {
        }

        @Override // android.media.ICodecCallback
        public void onStreamSmooth(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.media.ICodecCallback
        public void onFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.media.ICodecCallback
        public void onFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ICodecCallback {
        static final int TRANSACTION_getUid = 1;
        static final int TRANSACTION_onFrameUpdate = 4;
        static final int TRANSACTION_onFrameUpdateTimeout = 6;
        static final int TRANSACTION_onFrameWithEndFlag = 7;
        static final int TRANSACTION_onStreamEnd = 3;
        static final int TRANSACTION_onStreamSmooth = 5;
        static final int TRANSACTION_onStreamStart = 2;

        public Stub() {
            attachInterface(this, ICodecCallback.DESCRIPTOR);
        }

        public static ICodecCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICodecCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ICodecCallback)) {
                return (ICodecCallback) iin;
            }
            return new Proxy(obj);
        }

        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getUid";
                case 2:
                    return "onStreamStart";
                case 3:
                    return "onStreamEnd";
                case 4:
                    return "onFrameUpdate";
                case 5:
                    return "onStreamSmooth";
                case 6:
                    return "onFrameUpdateTimeout";
                case 7:
                    return "onFrameWithEndFlag";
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
                data.enforceInterface(ICodecCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICodecCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _result = getUid();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    long _arg2 = data.readLong();
                    data.enforceNoDataAvail();
                    onStreamStart(_arg0, _arg1, _arg2);
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    long _arg22 = data.readLong();
                    data.enforceNoDataAvail();
                    onStreamEnd(_arg02, _arg12, _arg22);
                    return true;
                case 4:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    long _arg23 = data.readLong();
                    long _arg3 = data.readLong();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onFrameUpdate(_arg03, _arg13, _arg23, _arg3, _arg4);
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    long _arg24 = data.readLong();
                    long _arg32 = data.readLong();
                    data.enforceNoDataAvail();
                    onStreamSmooth(_arg04, _arg14, _arg24, _arg32);
                    return true;
                case 6:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    long _arg25 = data.readLong();
                    long _arg33 = data.readLong();
                    data.enforceNoDataAvail();
                    onFrameUpdateTimeout(_arg05, _arg15, _arg25, _arg33);
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    int _arg16 = data.readInt();
                    long _arg26 = data.readLong();
                    long _arg34 = data.readLong();
                    data.enforceNoDataAvail();
                    onFrameWithEndFlag(_arg06, _arg16, _arg26, _arg34);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ICodecCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICodecCallback.DESCRIPTOR;
            }

            @Override // android.media.ICodecCallback
            public int getUid() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onStreamStart(int uid, int streamId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onStreamEnd(int uid, int streamId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onFrameUpdate(int uid, int streamId, long frameId, long timestamp, boolean hasEndFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    _data.writeBoolean(hasEndFlag);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onStreamSmooth(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.ICodecCallback
            public void onFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ICodecCallback.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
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
