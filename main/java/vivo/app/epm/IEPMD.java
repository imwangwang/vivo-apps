package vivo.app.epm;

import android.content.ContentValues;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IEPMD extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.epm.IEPMD";

    ContentValues getResultForCmd(int i, String str, ContentValues contentValues) throws RemoteException;

    void reportEvent(int i, long j, String str) throws RemoteException;

    void reportEventWithMap(int i, long j, ContentValues contentValues) throws RemoteException;

    public static class Default implements IEPMD {
        @Override // vivo.app.epm.IEPMD
        public ContentValues getResultForCmd(int mClass, String cmd, ContentValues content) throws RemoteException {
            return null;
        }

        @Override // vivo.app.epm.IEPMD
        public void reportEvent(int eventType, long timestamp, String message) throws RemoteException {
        }

        @Override // vivo.app.epm.IEPMD
        public void reportEventWithMap(int eventType, long timestamp, ContentValues content) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IEPMD {
        static final int TRANSACTION_getResultForCmd = 1;
        static final int TRANSACTION_reportEvent = 2;
        static final int TRANSACTION_reportEventWithMap = 3;

        public Stub() {
            attachInterface(this, IEPMD.DESCRIPTOR);
        }

        public static IEPMD asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IEPMD.DESCRIPTOR);
            if (iin != null && (iin instanceof IEPMD)) {
                return (IEPMD) iin;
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
                    return "getResultForCmd";
                case 2:
                    return "reportEvent";
                case 3:
                    return "reportEventWithMap";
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
                data.enforceInterface(IEPMD.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IEPMD.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    ContentValues _arg2 = (ContentValues) data.readTypedObject(ContentValues.CREATOR);
                    data.enforceNoDataAvail();
                    ContentValues _result = getResultForCmd(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    long _arg12 = data.readLong();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    reportEvent(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    long _arg13 = data.readLong();
                    ContentValues _arg23 = (ContentValues) data.readTypedObject(ContentValues.CREATOR);
                    data.enforceNoDataAvail();
                    reportEventWithMap(_arg03, _arg13, _arg23);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IEPMD {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEPMD.DESCRIPTOR;
            }

            @Override // vivo.app.epm.IEPMD
            public ContentValues getResultForCmd(int mClass, String cmd, ContentValues content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEPMD.DESCRIPTOR);
                    _data.writeInt(mClass);
                    _data.writeString(cmd);
                    _data.writeTypedObject(content, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ContentValues _result = (ContentValues) _reply.readTypedObject(ContentValues.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IEPMD
            public void reportEvent(int eventType, long timestamp, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IEPMD.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeLong(timestamp);
                    _data.writeString(message);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.epm.IEPMD
            public void reportEventWithMap(int eventType, long timestamp, ContentValues content) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IEPMD.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeLong(timestamp);
                    _data.writeTypedObject(content, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 2;
        }
    }
}
