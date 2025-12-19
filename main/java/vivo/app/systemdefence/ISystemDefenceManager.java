package vivo.app.systemdefence;

import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface ISystemDefenceManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.systemdefence.ISystemDefenceManager";

    float getNeteaseGameRatio(String str) throws RemoteException;

    List<String> getUseArt2AppList() throws RemoteException;

    boolean isNeteaseGameRatioEnable() throws RemoteException;

    boolean isNeteaseGameRatioModel() throws RemoteException;

    boolean isUseArt2(String str) throws RemoteException;

    void onSetActivityResumed(String str, String str2, int i, ApplicationInfo applicationInfo) throws RemoteException;

    public static class Default implements ISystemDefenceManager {
        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public void onSetActivityResumed(String packageName, String recordInfo, int pid, ApplicationInfo appInfo) throws RemoteException {
        }

        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public boolean isNeteaseGameRatioEnable() throws RemoteException {
            return false;
        }

        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public boolean isNeteaseGameRatioModel() throws RemoteException {
            return false;
        }

        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public float getNeteaseGameRatio(String pkgName) throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public boolean isUseArt2(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.systemdefence.ISystemDefenceManager
        public List<String> getUseArt2AppList() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISystemDefenceManager {
        static final int TRANSACTION_getNeteaseGameRatio = 4;
        static final int TRANSACTION_getUseArt2AppList = 6;
        static final int TRANSACTION_isNeteaseGameRatioEnable = 2;
        static final int TRANSACTION_isNeteaseGameRatioModel = 3;
        static final int TRANSACTION_isUseArt2 = 5;
        static final int TRANSACTION_onSetActivityResumed = 1;

        public Stub() {
            attachInterface(this, ISystemDefenceManager.DESCRIPTOR);
        }

        public static ISystemDefenceManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISystemDefenceManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ISystemDefenceManager)) {
                return (ISystemDefenceManager) iin;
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
                    return "onSetActivityResumed";
                case 2:
                    return "isNeteaseGameRatioEnable";
                case 3:
                    return "isNeteaseGameRatioModel";
                case 4:
                    return "getNeteaseGameRatio";
                case 5:
                    return "isUseArt2";
                case 6:
                    return "getUseArt2AppList";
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
                data.enforceInterface(ISystemDefenceManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISystemDefenceManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    int _arg2 = data.readInt();
                    ApplicationInfo _arg3 = (ApplicationInfo) data.readTypedObject(ApplicationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onSetActivityResumed(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 2:
                    boolean _result = isNeteaseGameRatioEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    boolean _result2 = isNeteaseGameRatioModel();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 4:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    float _result3 = getNeteaseGameRatio(_arg02);
                    reply.writeNoException();
                    reply.writeFloat(_result3);
                    return true;
                case 5:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = isUseArt2(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 6:
                    List<String> _result5 = getUseArt2AppList();
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISystemDefenceManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISystemDefenceManager.DESCRIPTOR;
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public void onSetActivityResumed(String packageName, String recordInfo, int pid, ApplicationInfo appInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(recordInfo);
                    _data.writeInt(pid);
                    _data.writeTypedObject(appInfo, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public boolean isNeteaseGameRatioEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public boolean isNeteaseGameRatioModel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public float getNeteaseGameRatio(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public boolean isUseArt2(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.systemdefence.ISystemDefenceManager
            public List<String> getUseArt2AppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISystemDefenceManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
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
            return 5;
        }
    }
}
