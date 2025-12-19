package android.media;

import android.media.ICodecCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IMediaResourceMonitor extends IInterface {
    void notifyFrameUpdate(int i, int i2, long j, long j2, boolean z) throws RemoteException;

    void notifyFrameUpdateTimeout(int i, int i2, long j, long j2) throws RemoteException;

    void notifyFrameWithEndFlag(int i, int i2, long j, long j2) throws RemoteException;

    void notifyResourceGranted(int i, int i2) throws RemoteException;

    void notifyStreamSmooth(int i, int i2, long j, long j2) throws RemoteException;

    void notifyStreamStart(int i, int i2, long j) throws RemoteException;

    void notifyStreamStop(int i, int i2, long j) throws RemoteException;

    void registerCodecCallback(ICodecCallback iCodecCallback) throws RemoteException;

    void unregisterCodecCallback(ICodecCallback iCodecCallback) throws RemoteException;

    public static class Default implements IMediaResourceMonitor {
        @Override // android.media.IMediaResourceMonitor
        public void notifyResourceGranted(int pid, int type) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyStreamStart(int uid, int streamId, long timestamp) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyStreamStop(int uid, int streamId, long timestamp) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyFrameUpdate(int uid, int streamId, long frameId, long timestamp, boolean hasEndFlag) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyStreamSmooth(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void notifyFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void registerCodecCallback(ICodecCallback callback) throws RemoteException {
        }

        @Override // android.media.IMediaResourceMonitor
        public void unregisterCodecCallback(ICodecCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMediaResourceMonitor {
        public static final String DESCRIPTOR = "android.media.IMediaResourceMonitor";
        static final int TRANSACTION_notifyFrameUpdate = 4;
        static final int TRANSACTION_notifyFrameUpdateTimeout = 6;
        static final int TRANSACTION_notifyFrameWithEndFlag = 7;
        static final int TRANSACTION_notifyResourceGranted = 1;
        static final int TRANSACTION_notifyStreamSmooth = 5;
        static final int TRANSACTION_notifyStreamStart = 2;
        static final int TRANSACTION_notifyStreamStop = 3;
        static final int TRANSACTION_registerCodecCallback = 8;
        static final int TRANSACTION_unregisterCodecCallback = 9;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IMediaResourceMonitor asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IMediaResourceMonitor)) {
                return (IMediaResourceMonitor) iin;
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
                    return "notifyResourceGranted";
                case 2:
                    return "notifyStreamStart";
                case 3:
                    return "notifyStreamStop";
                case 4:
                    return "notifyFrameUpdate";
                case 5:
                    return "notifyStreamSmooth";
                case 6:
                    return "notifyFrameUpdateTimeout";
                case 7:
                    return "notifyFrameWithEndFlag";
                case 8:
                    return "registerCodecCallback";
                case 9:
                    return "unregisterCodecCallback";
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
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyResourceGranted(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    long _arg2 = data.readLong();
                    data.enforceNoDataAvail();
                    notifyStreamStart(_arg02, _arg12, _arg2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    long _arg22 = data.readLong();
                    data.enforceNoDataAvail();
                    notifyStreamStop(_arg03, _arg13, _arg22);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    long _arg23 = data.readLong();
                    long _arg3 = data.readLong();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyFrameUpdate(_arg04, _arg14, _arg23, _arg3, _arg4);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    long _arg24 = data.readLong();
                    long _arg32 = data.readLong();
                    data.enforceNoDataAvail();
                    notifyStreamSmooth(_arg05, _arg15, _arg24, _arg32);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg16 = data.readInt();
                    long _arg25 = data.readLong();
                    long _arg33 = data.readLong();
                    data.enforceNoDataAvail();
                    notifyFrameUpdateTimeout(_arg06, _arg16, _arg25, _arg33);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg17 = data.readInt();
                    long _arg26 = data.readLong();
                    long _arg34 = data.readLong();
                    data.enforceNoDataAvail();
                    notifyFrameWithEndFlag(_arg07, _arg17, _arg26, _arg34);
                    return true;
                case 8:
                    ICodecCallback _arg08 = ICodecCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCodecCallback(_arg08);
                    reply.writeNoException();
                    return true;
                case 9:
                    ICodecCallback _arg09 = ICodecCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCodecCallback(_arg09);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IMediaResourceMonitor {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyResourceGranted(int pid, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(pid);
                    _data.writeInt(type);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyStreamStart(int uid, int streamId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyStreamStop(int uid, int streamId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyFrameUpdate(int uid, int streamId, long frameId, long timestamp, boolean hasEndFlag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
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

            @Override // android.media.IMediaResourceMonitor
            public void notifyStreamSmooth(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void notifyFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(streamId);
                    _data.writeLong(frameId);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void registerCodecCallback(ICodecCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IMediaResourceMonitor
            public void unregisterCodecCallback(ICodecCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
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
