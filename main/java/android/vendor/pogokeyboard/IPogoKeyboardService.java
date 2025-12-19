package android.vendor.pogokeyboard;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public interface IPogoKeyboardService extends IInterface {
    public static final String DESCRIPTOR = "android.vendor.pogokeyboard.IPogoKeyboardService";

    void kb_close(int i) throws RemoteException;

    byte[] kb_getfeature(int i, int i2, byte[] bArr) throws RemoteException;

    byte[] kb_getrawinfo(int i) throws RemoteException;

    String kb_getrawname(int i) throws RemoteException;

    int kb_open(String str) throws RemoteException;

    String kb_read(int i, int i2) throws RemoteException;

    byte[] kb_read_data(int i, int i2) throws RemoteException;

    int kb_setfeature(int i, byte[] bArr, int i2) throws RemoteException;

    int kb_write_data(int i, int i2, byte[] bArr) throws RemoteException;

    public static class Default implements IPogoKeyboardService {
        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public int kb_open(String path) throws RemoteException {
            return 0;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public String kb_read(int fd, int size) throws RemoteException {
            return null;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public byte[] kb_read_data(int fd, int size) throws RemoteException {
            return null;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public int kb_write_data(int fd, int size, byte[] data) throws RemoteException {
            return 0;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public void kb_close(int fd) throws RemoteException {
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public byte[] kb_getfeature(int fd, int size, byte[] data_v) throws RemoteException {
            return null;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public int kb_setfeature(int fd, byte[] data, int size) throws RemoteException {
            return 0;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public String kb_getrawname(int fd) throws RemoteException {
            return null;
        }

        @Override // android.vendor.pogokeyboard.IPogoKeyboardService
        public byte[] kb_getrawinfo(int fd) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPogoKeyboardService {
        static final int TRANSACTION_kb_close = 5;
        static final int TRANSACTION_kb_getfeature = 6;
        static final int TRANSACTION_kb_getrawinfo = 9;
        static final int TRANSACTION_kb_getrawname = 8;
        static final int TRANSACTION_kb_open = 1;
        static final int TRANSACTION_kb_read = 2;
        static final int TRANSACTION_kb_read_data = 3;
        static final int TRANSACTION_kb_setfeature = 7;
        static final int TRANSACTION_kb_write_data = 4;

        public Stub() {
            attachInterface(this, IPogoKeyboardService.DESCRIPTOR);
        }

        public static IPogoKeyboardService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPogoKeyboardService.DESCRIPTOR);
            if (iin != null && (iin instanceof IPogoKeyboardService)) {
                return (IPogoKeyboardService) iin;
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
                    return "kb_open";
                case 2:
                    return "kb_read";
                case 3:
                    return "kb_read_data";
                case 4:
                    return "kb_write_data";
                case 5:
                    return "kb_close";
                case 6:
                    return "kb_getfeature";
                case 7:
                    return "kb_setfeature";
                case 8:
                    return "kb_getrawname";
                case 9:
                    return "kb_getrawinfo";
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
                data.enforceInterface(IPogoKeyboardService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPogoKeyboardService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = kb_open(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result2 = kb_read(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    byte[] _result3 = kb_read_data(_arg03, _arg12);
                    reply.writeNoException();
                    reply.writeByteArray(_result3);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg13 = data.readInt();
                    byte[] _arg2 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result4 = kb_write_data(_arg04, _arg13, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    reply.writeByteArray(_arg2);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    kb_close(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg14 = data.readInt();
                    byte[] _arg22 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result5 = kb_getfeature(_arg06, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeByteArray(_result5);
                    reply.writeByteArray(_arg22);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    byte[] _arg15 = data.createByteArray();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = kb_setfeature(_arg07, _arg15, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    reply.writeByteArray(_arg15);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result7 = kb_getrawname(_arg08);
                    reply.writeNoException();
                    reply.writeString(_result7);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    byte[] _result8 = kb_getrawinfo(_arg09);
                    reply.writeNoException();
                    reply.writeByteArray(_result8);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPogoKeyboardService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPogoKeyboardService.DESCRIPTOR;
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public int kb_open(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public String kb_read(int fd, int size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    _data.writeInt(size);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public byte[] kb_read_data(int fd, int size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    _data.writeInt(size);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public int kb_write_data(int fd, int size, byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    _data.writeInt(size);
                    _data.writeByteArray(data);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readByteArray(data);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public void kb_close(int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public byte[] kb_getfeature(int fd, int size, byte[] data_v) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    _data.writeInt(size);
                    _data.writeByteArray(data_v);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    _reply.readByteArray(data_v);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public int kb_setfeature(int fd, byte[] data, int size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    _data.writeByteArray(data);
                    _data.writeInt(size);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readByteArray(data);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public String kb_getrawname(int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.vendor.pogokeyboard.IPogoKeyboardService
            public byte[] kb_getrawinfo(int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPogoKeyboardService.DESCRIPTOR);
                    _data.writeInt(fd);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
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
