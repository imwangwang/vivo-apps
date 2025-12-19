package vivo.app.securitydetect;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;
import vivo.app.securitydetect.IDynamicLoadListener;

/* loaded from: classes5.dex */
public interface IDynamicLoadDetectManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.securitydetect.IDynamicLoadDetectManager";

    void registerDynamicLoadCallback(IDynamicLoadListener iDynamicLoadListener) throws RemoteException;

    void reportCommondExec(String str, Map map) throws RemoteException;

    void reportDexLoaded(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws RemoteException;

    void reportDexMemoryLoaded(String str, List<String> list) throws RemoteException;

    void reportElfLoaded(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws RemoteException;

    boolean shutdown() throws RemoteException;

    boolean startDetect() throws RemoteException;

    void updateDetectAppList(List<String> list) throws RemoteException;

    public static class Default implements IDynamicLoadDetectManager {
        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public boolean startDetect() throws RemoteException {
            return false;
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void updateDetectAppList(List<String> appList) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void registerDynamicLoadCallback(IDynamicLoadListener listener) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void reportDexLoaded(String packagename, ParcelFileDescriptor dexFileDescriptor, String dexPath) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void reportDexMemoryLoaded(String packagename, List<String> dexHashArray) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void reportElfLoaded(String packagename, ParcelFileDescriptor elfFileDescriptor, String elfPath) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public void reportCommondExec(String packagename, Map paramMap) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
        public boolean shutdown() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IDynamicLoadDetectManager {
        static final int TRANSACTION_registerDynamicLoadCallback = 3;
        static final int TRANSACTION_reportCommondExec = 7;
        static final int TRANSACTION_reportDexLoaded = 4;
        static final int TRANSACTION_reportDexMemoryLoaded = 5;
        static final int TRANSACTION_reportElfLoaded = 6;
        static final int TRANSACTION_shutdown = 8;
        static final int TRANSACTION_startDetect = 1;
        static final int TRANSACTION_updateDetectAppList = 2;

        public Stub() {
            attachInterface(this, IDynamicLoadDetectManager.DESCRIPTOR);
        }

        public static IDynamicLoadDetectManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IDynamicLoadDetectManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IDynamicLoadDetectManager)) {
                return (IDynamicLoadDetectManager) iin;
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
                    return "startDetect";
                case 2:
                    return "updateDetectAppList";
                case 3:
                    return "registerDynamicLoadCallback";
                case 4:
                    return "reportDexLoaded";
                case 5:
                    return "reportDexMemoryLoaded";
                case 6:
                    return "reportElfLoaded";
                case 7:
                    return "reportCommondExec";
                case 8:
                    return "shutdown";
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
                data.enforceInterface(IDynamicLoadDetectManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDynamicLoadDetectManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = startDetect();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    List<String> _arg0 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    updateDetectAppList(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    IDynamicLoadListener _arg02 = IDynamicLoadListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDynamicLoadCallback(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    ParcelFileDescriptor _arg1 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    reportDexLoaded(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    List<String> _arg12 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    reportDexMemoryLoaded(_arg04, _arg12);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    ParcelFileDescriptor _arg13 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    reportElfLoaded(_arg05, _arg13, _arg22);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg14 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    reportCommondExec(_arg06, _arg14);
                    reply.writeNoException();
                    return true;
                case 8:
                    boolean _result2 = shutdown();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IDynamicLoadDetectManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDynamicLoadDetectManager.DESCRIPTOR;
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public boolean startDetect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void updateDetectAppList(List<String> appList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeStringList(appList);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void registerDynamicLoadCallback(IDynamicLoadListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void reportDexLoaded(String packagename, ParcelFileDescriptor dexFileDescriptor, String dexPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeTypedObject(dexFileDescriptor, 0);
                    _data.writeString(dexPath);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void reportDexMemoryLoaded(String packagename, List<String> dexHashArray) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeStringList(dexHashArray);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void reportElfLoaded(String packagename, ParcelFileDescriptor elfFileDescriptor, String elfPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeTypedObject(elfFileDescriptor, 0);
                    _data.writeString(elfPath);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public void reportCommondExec(String packagename, Map paramMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeMap(paramMap);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadDetectManager
            public boolean shutdown() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicLoadDetectManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 7;
        }
    }
}
