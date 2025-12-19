package vivo.app.securitydetect;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IDynamicLoadListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.securitydetect.IDynamicLoadListener";

    void onCommondExec(String str, int i, Map map) throws RemoteException;

    void onDexLoaded(String str, int i, String str2, String str3) throws RemoteException;

    void onElfLoaded(String str, int i, String str2, String str3) throws RemoteException;

    public static class Default implements IDynamicLoadListener {
        @Override // vivo.app.securitydetect.IDynamicLoadListener
        public void onDexLoaded(String packagename, int uid, String dexHash, String dexPath) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadListener
        public void onElfLoaded(String packagename, int uid, String elfHash, String elfPath) throws RemoteException {
        }

        @Override // vivo.app.securitydetect.IDynamicLoadListener
        public void onCommondExec(String packagename, int uid, Map paramMap) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IDynamicLoadListener {
        static final int TRANSACTION_onCommondExec = 3;
        static final int TRANSACTION_onDexLoaded = 1;
        static final int TRANSACTION_onElfLoaded = 2;

        public Stub() {
            attachInterface(this, IDynamicLoadListener.DESCRIPTOR);
        }

        public static IDynamicLoadListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IDynamicLoadListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IDynamicLoadListener)) {
                return (IDynamicLoadListener) iin;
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
                    return "onDexLoaded";
                case 2:
                    return "onElfLoaded";
                case 3:
                    return "onCommondExec";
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
                data.enforceInterface(IDynamicLoadListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDynamicLoadListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    onDexLoaded(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    String _arg22 = data.readString();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    onElfLoaded(_arg02, _arg12, _arg22, _arg32);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg23 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    onCommondExec(_arg03, _arg13, _arg23);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IDynamicLoadListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDynamicLoadListener.DESCRIPTOR;
            }

            @Override // vivo.app.securitydetect.IDynamicLoadListener
            public void onDexLoaded(String packagename, int uid, String dexHash, String dexPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDynamicLoadListener.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeInt(uid);
                    _data.writeString(dexHash);
                    _data.writeString(dexPath);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadListener
            public void onElfLoaded(String packagename, int uid, String elfHash, String elfPath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDynamicLoadListener.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeInt(uid);
                    _data.writeString(elfHash);
                    _data.writeString(elfPath);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.securitydetect.IDynamicLoadListener
            public void onCommondExec(String packagename, int uid, Map paramMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDynamicLoadListener.DESCRIPTOR);
                    _data.writeString(packagename);
                    _data.writeInt(uid);
                    _data.writeMap(paramMap);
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
