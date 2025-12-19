package android.os.unisocpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IAppStatsService extends IInterface {
    public static final String DESCRIPTOR = "android.os.unisocpower.IAppStatsService";

    void reportAppProcStateChanged(String str, int i, int i2) throws RemoteException;

    void reportAppStateChanged(String str, int i, int i2) throws RemoteException;

    void reportData(int i, int i2, int i3, int i4, int i5) throws RemoteException;

    public static class Default implements IAppStatsService {
        @Override // android.os.unisocpower.IAppStatsService
        public void reportData(int type, int data1, int data2, int data3, int data4) throws RemoteException {
        }

        @Override // android.os.unisocpower.IAppStatsService
        public void reportAppStateChanged(String packageName, int userId, int state) throws RemoteException {
        }

        @Override // android.os.unisocpower.IAppStatsService
        public void reportAppProcStateChanged(String appName, int uid, int procState) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppStatsService {
        static final int TRANSACTION_reportAppProcStateChanged = 3;
        static final int TRANSACTION_reportAppStateChanged = 2;
        static final int TRANSACTION_reportData = 1;

        public Stub() {
            attachInterface(this, IAppStatsService.DESCRIPTOR);
        }

        public static IAppStatsService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppStatsService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppStatsService)) {
                return (IAppStatsService) iin;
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
                    return "reportData";
                case 2:
                    return "reportAppStateChanged";
                case 3:
                    return "reportAppProcStateChanged";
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
                data.enforceInterface(IAppStatsService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppStatsService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    reportData(_arg0, _arg1, _arg2, _arg3, _arg4);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    reportAppStateChanged(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    reportAppProcStateChanged(_arg03, _arg13, _arg23);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAppStatsService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppStatsService.DESCRIPTOR;
            }

            @Override // android.os.unisocpower.IAppStatsService
            public void reportData(int type, int data1, int data2, int data3, int data4) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAppStatsService.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(data1);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IAppStatsService
            public void reportAppStateChanged(String packageName, int userId, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAppStatsService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(state);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IAppStatsService
            public void reportAppProcStateChanged(String appName, int uid, int procState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAppStatsService.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeInt(uid);
                    _data.writeInt(procState);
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
