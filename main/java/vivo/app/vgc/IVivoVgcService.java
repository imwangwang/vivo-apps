package vivo.app.vgc;

import android.content.ContentValues;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface IVivoVgcService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vgc.IVivoVgcService";

    boolean getBool(String str, boolean z) throws RemoteException;

    ContentValues getContentValues(String str, ContentValues contentValues) throws RemoteException;

    String getFile(String str, String str2) throws RemoteException;

    String getFileBySlotId(String str, int i, String str2) throws RemoteException;

    String getFileBySubId(String str, int i, String str2) throws RemoteException;

    List<String> getFileList(String str, List<String> list) throws RemoteException;

    List<String> getFileListBySlotId(String str, int i, List<String> list) throws RemoteException;

    List<String> getFileListBySubId(String str, int i, List<String> list) throws RemoteException;

    int getInt(String str, int i) throws RemoteException;

    String getString(String str, String str2) throws RemoteException;

    List<String> getStringList(String str, List<String> list) throws RemoteException;

    VgcParcelable getValueAidl(String str, VgcParcelable vgcParcelable) throws RemoteException;

    VgcParcelable getValueBySlotIdAidl(String str, int i, VgcParcelable vgcParcelable) throws RemoteException;

    VgcParcelable getValueBySubIdAidl(String str, int i, VgcParcelable vgcParcelable) throws RemoteException;

    String getVgcVersion() throws RemoteException;

    boolean isVgcActivated() throws RemoteException;

    public static class Default implements IVivoVgcService {
        @Override // vivo.app.vgc.IVivoVgcService
        public String getVgcVersion() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public String getString(String name, String defaultStr) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public boolean getBool(String name, boolean defaultBool) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public int getInt(String name, int defaultValue) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public List<String> getStringList(String name, List<String> defaultList) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public ContentValues getContentValues(String name, ContentValues mContentValues) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public String getFile(String name, String defaultStr) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public List<String> getFileList(String name, List<String> defaultList) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public boolean isVgcActivated() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public VgcParcelable getValueAidl(String name, VgcParcelable defValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public VgcParcelable getValueBySubIdAidl(String name, int subId, VgcParcelable defValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public VgcParcelable getValueBySlotIdAidl(String name, int slotId, VgcParcelable defValue) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public String getFileBySlotId(String name, int slotId, String defFilePath) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public String getFileBySubId(String name, int subId, String defFilePath) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public List<String> getFileListBySlotId(String name, int slotId, List<String> defaultList) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoVgcService
        public List<String> getFileListBySubId(String name, int subId, List<String> defaultList) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoVgcService {
        static final int TRANSACTION_getBool = 3;
        static final int TRANSACTION_getContentValues = 6;
        static final int TRANSACTION_getFile = 7;
        static final int TRANSACTION_getFileBySlotId = 13;
        static final int TRANSACTION_getFileBySubId = 14;
        static final int TRANSACTION_getFileList = 8;
        static final int TRANSACTION_getFileListBySlotId = 15;
        static final int TRANSACTION_getFileListBySubId = 16;
        static final int TRANSACTION_getInt = 4;
        static final int TRANSACTION_getString = 2;
        static final int TRANSACTION_getStringList = 5;
        static final int TRANSACTION_getValueAidl = 10;
        static final int TRANSACTION_getValueBySlotIdAidl = 12;
        static final int TRANSACTION_getValueBySubIdAidl = 11;
        static final int TRANSACTION_getVgcVersion = 1;
        static final int TRANSACTION_isVgcActivated = 9;

        public Stub() {
            attachInterface(this, IVivoVgcService.DESCRIPTOR);
        }

        public static IVivoVgcService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoVgcService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoVgcService)) {
                return (IVivoVgcService) iin;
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
                    return "getVgcVersion";
                case 2:
                    return "getString";
                case 3:
                    return "getBool";
                case 4:
                    return "getInt";
                case 5:
                    return "getStringList";
                case 6:
                    return "getContentValues";
                case 7:
                    return "getFile";
                case 8:
                    return "getFileList";
                case 9:
                    return "isVgcActivated";
                case 10:
                    return "getValueAidl";
                case 11:
                    return "getValueBySubIdAidl";
                case 12:
                    return "getValueBySlotIdAidl";
                case 13:
                    return "getFileBySlotId";
                case 14:
                    return "getFileBySubId";
                case 15:
                    return "getFileListBySlotId";
                case 16:
                    return "getFileListBySubId";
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
                data.enforceInterface(IVivoVgcService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoVgcService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _result = getVgcVersion();
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    String _result2 = getString(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    boolean _arg12 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result3 = getBool(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = getInt(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    List<String> _arg14 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result5 = getStringList(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    ContentValues _arg15 = (ContentValues) data.readTypedObject(ContentValues.CREATOR);
                    data.enforceNoDataAvail();
                    ContentValues _result6 = getContentValues(_arg05, _arg15);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    String _result7 = getFile(_arg06, _arg16);
                    reply.writeNoException();
                    reply.writeString(_result7);
                    return true;
                case 8:
                    String _arg07 = data.readString();
                    List<String> _arg17 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result8 = getFileList(_arg07, _arg17);
                    reply.writeNoException();
                    reply.writeStringList(_result8);
                    return true;
                case 9:
                    boolean _result9 = isVgcActivated();
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 10:
                    String _arg08 = data.readString();
                    VgcParcelable _arg18 = (VgcParcelable) data.readTypedObject(VgcParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    VgcParcelable _result10 = getValueAidl(_arg08, _arg18);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 11:
                    String _arg09 = data.readString();
                    int _arg19 = data.readInt();
                    VgcParcelable _arg2 = (VgcParcelable) data.readTypedObject(VgcParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    VgcParcelable _result11 = getValueBySubIdAidl(_arg09, _arg19, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 12:
                    String _arg010 = data.readString();
                    int _arg110 = data.readInt();
                    VgcParcelable _arg22 = (VgcParcelable) data.readTypedObject(VgcParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    VgcParcelable _result12 = getValueBySlotIdAidl(_arg010, _arg110, _arg22);
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 13:
                    String _arg011 = data.readString();
                    int _arg111 = data.readInt();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    String _result13 = getFileBySlotId(_arg011, _arg111, _arg23);
                    reply.writeNoException();
                    reply.writeString(_result13);
                    return true;
                case 14:
                    String _arg012 = data.readString();
                    int _arg112 = data.readInt();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    String _result14 = getFileBySubId(_arg012, _arg112, _arg24);
                    reply.writeNoException();
                    reply.writeString(_result14);
                    return true;
                case 15:
                    String _arg013 = data.readString();
                    int _arg113 = data.readInt();
                    List<String> _arg25 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result15 = getFileListBySlotId(_arg013, _arg113, _arg25);
                    reply.writeNoException();
                    reply.writeStringList(_result15);
                    return true;
                case 16:
                    String _arg014 = data.readString();
                    int _arg114 = data.readInt();
                    List<String> _arg26 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result16 = getFileListBySubId(_arg014, _arg114, _arg26);
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoVgcService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoVgcService.DESCRIPTOR;
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public String getVgcVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public String getString(String name, String defaultStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(defaultStr);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public boolean getBool(String name, boolean defaultBool) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeBoolean(defaultBool);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public int getInt(String name, int defaultValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(defaultValue);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public List<String> getStringList(String name, List<String> defaultList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStringList(defaultList);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public ContentValues getContentValues(String name, ContentValues mContentValues) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(mContentValues, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    ContentValues _result = (ContentValues) _reply.readTypedObject(ContentValues.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public String getFile(String name, String defaultStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(defaultStr);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public List<String> getFileList(String name, List<String> defaultList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeStringList(defaultList);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public boolean isVgcActivated() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public VgcParcelable getValueAidl(String name, VgcParcelable defValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(defValue, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    VgcParcelable _result = (VgcParcelable) _reply.readTypedObject(VgcParcelable.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public VgcParcelable getValueBySubIdAidl(String name, int subId, VgcParcelable defValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(subId);
                    _data.writeTypedObject(defValue, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    VgcParcelable _result = (VgcParcelable) _reply.readTypedObject(VgcParcelable.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public VgcParcelable getValueBySlotIdAidl(String name, int slotId, VgcParcelable defValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(slotId);
                    _data.writeTypedObject(defValue, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    VgcParcelable _result = (VgcParcelable) _reply.readTypedObject(VgcParcelable.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public String getFileBySlotId(String name, int slotId, String defFilePath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(slotId);
                    _data.writeString(defFilePath);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public String getFileBySubId(String name, int subId, String defFilePath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(subId);
                    _data.writeString(defFilePath);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public List<String> getFileListBySlotId(String name, int slotId, List<String> defaultList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(slotId);
                    _data.writeStringList(defaultList);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoVgcService
            public List<String> getFileListBySubId(String name, int subId, List<String> defaultList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoVgcService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(subId);
                    _data.writeStringList(defaultList);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 15;
        }
    }
}
