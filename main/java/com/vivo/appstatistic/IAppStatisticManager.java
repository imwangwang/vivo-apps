package com.vivo.appstatistic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface IAppStatisticManager extends IInterface {
    public static final String DESCRIPTOR = "com.vivo.appstatistic.IAppStatisticManager";

    void addPredictIntervalPkgs(List<String> list) throws RemoteException;

    String getAppUsageCountString(int i) throws RemoteException;

    List<String> getInstallButNotOpen() throws RemoteException;

    List<String> getLaunchableIncludeHybridPredictList(int i) throws RemoteException;

    List<String> getLaunchablePredictList(int i) throws RemoteException;

    List<String> getPeriodTopFgCountList(int i, int i2) throws RemoteException;

    List<String> getPeriodTopFgTimeList(int i, int i2) throws RemoteException;

    List<String> getPredictIntervalPkgs() throws RemoteException;

    int[] getPredictIntervals(String str) throws RemoteException;

    List<String> getPredictList(int i) throws RemoteException;

    List<String> getTopFgCountList(int i) throws RemoteException;

    List<String> getTopFgTimeList(int i) throws RemoteException;

    void removePredictIntervalPkgs(List<String> list) throws RemoteException;

    List<String> updateAndGetPredictList(String str, int i) throws RemoteException;

    void updatePredictListByPkgName(String str) throws RemoteException;

    public static class Default implements IAppStatisticManager {
        @Override // com.vivo.appstatistic.IAppStatisticManager
        public void updatePredictListByPkgName(String pkgName) throws RemoteException {
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> updateAndGetPredictList(String pkgName, int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getPredictList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getLaunchablePredictList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getTopFgCountList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getTopFgTimeList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getPeriodTopFgCountList(int hour, int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getPeriodTopFgTimeList(int hour, int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public int[] getPredictIntervals(String pkgName) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public void addPredictIntervalPkgs(List<String> pkgs) throws RemoteException {
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public void removePredictIntervalPkgs(List<String> pkgs) throws RemoteException {
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getPredictIntervalPkgs() throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getLaunchableIncludeHybridPredictList(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public String getAppUsageCountString(int n) throws RemoteException {
            return null;
        }

        @Override // com.vivo.appstatistic.IAppStatisticManager
        public List<String> getInstallButNotOpen() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAppStatisticManager {
        static final int TRANSACTION_addPredictIntervalPkgs = 10;
        static final int TRANSACTION_getAppUsageCountString = 14;
        static final int TRANSACTION_getInstallButNotOpen = 15;
        static final int TRANSACTION_getLaunchableIncludeHybridPredictList = 13;
        static final int TRANSACTION_getLaunchablePredictList = 4;
        static final int TRANSACTION_getPeriodTopFgCountList = 7;
        static final int TRANSACTION_getPeriodTopFgTimeList = 8;
        static final int TRANSACTION_getPredictIntervalPkgs = 12;
        static final int TRANSACTION_getPredictIntervals = 9;
        static final int TRANSACTION_getPredictList = 3;
        static final int TRANSACTION_getTopFgCountList = 5;
        static final int TRANSACTION_getTopFgTimeList = 6;
        static final int TRANSACTION_removePredictIntervalPkgs = 11;
        static final int TRANSACTION_updateAndGetPredictList = 2;
        static final int TRANSACTION_updatePredictListByPkgName = 1;

        public Stub() {
            attachInterface(this, IAppStatisticManager.DESCRIPTOR);
        }

        public static IAppStatisticManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppStatisticManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppStatisticManager)) {
                return (IAppStatisticManager) iin;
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
                    return "updatePredictListByPkgName";
                case 2:
                    return "updateAndGetPredictList";
                case 3:
                    return "getPredictList";
                case 4:
                    return "getLaunchablePredictList";
                case 5:
                    return "getTopFgCountList";
                case 6:
                    return "getTopFgTimeList";
                case 7:
                    return "getPeriodTopFgCountList";
                case 8:
                    return "getPeriodTopFgTimeList";
                case 9:
                    return "getPredictIntervals";
                case 10:
                    return "addPredictIntervalPkgs";
                case 11:
                    return "removePredictIntervalPkgs";
                case 12:
                    return "getPredictIntervalPkgs";
                case 13:
                    return "getLaunchableIncludeHybridPredictList";
                case 14:
                    return "getAppUsageCountString";
                case 15:
                    return "getInstallButNotOpen";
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
                data.enforceInterface(IAppStatisticManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppStatisticManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    updatePredictListByPkgName(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result = updateAndGetPredictList(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeStringList(_result);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result2 = getPredictList(_arg03);
                    reply.writeNoException();
                    reply.writeStringList(_result2);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result3 = getLaunchablePredictList(_arg04);
                    reply.writeNoException();
                    reply.writeStringList(_result3);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result4 = getTopFgCountList(_arg05);
                    reply.writeNoException();
                    reply.writeStringList(_result4);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result5 = getTopFgTimeList(_arg06);
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result6 = getPeriodTopFgCountList(_arg07, _arg12);
                    reply.writeNoException();
                    reply.writeStringList(_result6);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result7 = getPeriodTopFgTimeList(_arg08, _arg13);
                    reply.writeNoException();
                    reply.writeStringList(_result7);
                    return true;
                case 9:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    int[] _result8 = getPredictIntervals(_arg09);
                    reply.writeNoException();
                    reply.writeIntArray(_result8);
                    return true;
                case 10:
                    List<String> _arg010 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    addPredictIntervalPkgs(_arg010);
                    reply.writeNoException();
                    return true;
                case 11:
                    List<String> _arg011 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    removePredictIntervalPkgs(_arg011);
                    reply.writeNoException();
                    return true;
                case 12:
                    List<String> _result9 = getPredictIntervalPkgs();
                    reply.writeNoException();
                    reply.writeStringList(_result9);
                    return true;
                case 13:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result10 = getLaunchableIncludeHybridPredictList(_arg012);
                    reply.writeNoException();
                    reply.writeStringList(_result10);
                    return true;
                case 14:
                    int _arg013 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result11 = getAppUsageCountString(_arg013);
                    reply.writeNoException();
                    reply.writeString(_result11);
                    return true;
                case 15:
                    List<String> _result12 = getInstallButNotOpen();
                    reply.writeNoException();
                    reply.writeStringList(_result12);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAppStatisticManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppStatisticManager.DESCRIPTOR;
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public void updatePredictListByPkgName(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> updateAndGetPredictList(String pkgName, int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(n);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getPredictList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getLaunchablePredictList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getTopFgCountList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getTopFgTimeList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getPeriodTopFgCountList(int hour, int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(hour);
                    _data.writeInt(n);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getPeriodTopFgTimeList(int hour, int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(hour);
                    _data.writeInt(n);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public int[] getPredictIntervals(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public void addPredictIntervalPkgs(List<String> pkgs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeStringList(pkgs);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public void removePredictIntervalPkgs(List<String> pkgs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeStringList(pkgs);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getPredictIntervalPkgs() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getLaunchableIncludeHybridPredictList(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public String getAppUsageCountString(int n) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    _data.writeInt(n);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.vivo.appstatistic.IAppStatisticManager
            public List<String> getInstallButNotOpen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppStatisticManager.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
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
            return 14;
        }
    }
}
