package android.os.unisocpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes3.dex */
public interface IPowerManagerEx extends IInterface {
    public static final String DESCRIPTOR = "android.os.unisocpower.IPowerManagerEx";

    boolean addAllowedAppInUltraSavingMode(String str) throws RemoteException;

    boolean delAllowedAppInUltraSavingMode(String str) throws RemoteException;

    boolean forcePowerSaveMode(boolean z) throws RemoteException;

    List<String> getAllowedAppListInUltraSavingMode() throws RemoteException;

    int getAppNumWithSpecificConfig(int i, int i2) throws RemoteException;

    AppPowerSaveConfig getAppPowerSaveConfig(String str) throws RemoteException;

    int getAppPowerSaveConfigWithType(String str, int i) throws RemoteException;

    int getPowerSaveMode() throws RemoteException;

    int getPrePowerSaveMode() throws RemoteException;

    boolean getSmartSavingModeWhenCharging() throws RemoteException;

    void goToSleepWhenScreenOnBlocked(long j, int i, int i2) throws RemoteException;

    boolean isUltraPowerSaveMode() throws RemoteException;

    void rebootAnimation() throws RemoteException;

    void scheduleButtonLightTimeout(long j) throws RemoteException;

    boolean setAppPowerSaveConfig(String str, AppPowerSaveConfig appPowerSaveConfig) throws RemoteException;

    boolean setAppPowerSaveConfigListWithType(List<String> list, int i, int i2) throws RemoteException;

    boolean setAppPowerSaveConfigWithType(String str, int i, int i2) throws RemoteException;

    void setEventUserActivityNeeded(boolean z) throws RemoteException;

    boolean setPowerSaveMode(int i) throws RemoteException;

    boolean setSmartSavingModeWhenCharging(boolean z) throws RemoteException;

    boolean setUltraPowerSaveMode(boolean z) throws RemoteException;

    void shutdownForAlarm(boolean z, boolean z2) throws RemoteException;

    void unblockScreenOn() throws RemoteException;

    void wakeUpAndBlockScreenOn(long j, int i, String str, String str2) throws RemoteException;

    public static class Default implements IPowerManagerEx {
        @Override // android.os.unisocpower.IPowerManagerEx
        public void shutdownForAlarm(boolean confirm, boolean isPowerOffAlarm) throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void rebootAnimation() throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void scheduleButtonLightTimeout(long now) throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void setEventUserActivityNeeded(boolean bEventNeeded) throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public int getPowerSaveMode() throws RemoteException {
            return 0;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public int getPrePowerSaveMode() throws RemoteException {
            return 0;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setPowerSaveMode(int mode) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean forcePowerSaveMode(boolean mode) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setUltraPowerSaveMode(boolean mode) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean isUltraPowerSaveMode() throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean getSmartSavingModeWhenCharging() throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setSmartSavingModeWhenCharging(boolean bExit) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public AppPowerSaveConfig getAppPowerSaveConfig(String appName) throws RemoteException {
            return null;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public int getAppPowerSaveConfigWithType(String appName, int type) throws RemoteException {
            return 0;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setAppPowerSaveConfig(String appName, AppPowerSaveConfig config) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setAppPowerSaveConfigWithType(String appName, int type, int value) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean setAppPowerSaveConfigListWithType(List<String> appList, int type, int value) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public int getAppNumWithSpecificConfig(int type, int value) throws RemoteException {
            return 0;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean addAllowedAppInUltraSavingMode(String componentNameStr) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public boolean delAllowedAppInUltraSavingMode(String componentNameStr) throws RemoteException {
            return false;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public List<String> getAllowedAppListInUltraSavingMode() throws RemoteException {
            return null;
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void wakeUpAndBlockScreenOn(long time, int reason, String details, String opPackageName) throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void goToSleepWhenScreenOnBlocked(long time, int reason, int flags) throws RemoteException {
        }

        @Override // android.os.unisocpower.IPowerManagerEx
        public void unblockScreenOn() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPowerManagerEx {
        static final int TRANSACTION_addAllowedAppInUltraSavingMode = 19;
        static final int TRANSACTION_delAllowedAppInUltraSavingMode = 20;
        static final int TRANSACTION_forcePowerSaveMode = 8;
        static final int TRANSACTION_getAllowedAppListInUltraSavingMode = 21;
        static final int TRANSACTION_getAppNumWithSpecificConfig = 18;
        static final int TRANSACTION_getAppPowerSaveConfig = 13;
        static final int TRANSACTION_getAppPowerSaveConfigWithType = 14;
        static final int TRANSACTION_getPowerSaveMode = 5;
        static final int TRANSACTION_getPrePowerSaveMode = 6;
        static final int TRANSACTION_getSmartSavingModeWhenCharging = 11;
        static final int TRANSACTION_goToSleepWhenScreenOnBlocked = 23;
        static final int TRANSACTION_isUltraPowerSaveMode = 10;
        static final int TRANSACTION_rebootAnimation = 2;
        static final int TRANSACTION_scheduleButtonLightTimeout = 3;
        static final int TRANSACTION_setAppPowerSaveConfig = 15;
        static final int TRANSACTION_setAppPowerSaveConfigListWithType = 17;
        static final int TRANSACTION_setAppPowerSaveConfigWithType = 16;
        static final int TRANSACTION_setEventUserActivityNeeded = 4;
        static final int TRANSACTION_setPowerSaveMode = 7;
        static final int TRANSACTION_setSmartSavingModeWhenCharging = 12;
        static final int TRANSACTION_setUltraPowerSaveMode = 9;
        static final int TRANSACTION_shutdownForAlarm = 1;
        static final int TRANSACTION_unblockScreenOn = 24;
        static final int TRANSACTION_wakeUpAndBlockScreenOn = 22;

        public Stub() {
            attachInterface(this, IPowerManagerEx.DESCRIPTOR);
        }

        public static IPowerManagerEx asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPowerManagerEx.DESCRIPTOR);
            if (iin != null && (iin instanceof IPowerManagerEx)) {
                return (IPowerManagerEx) iin;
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
                    return "shutdownForAlarm";
                case 2:
                    return "rebootAnimation";
                case 3:
                    return "scheduleButtonLightTimeout";
                case 4:
                    return "setEventUserActivityNeeded";
                case 5:
                    return "getPowerSaveMode";
                case 6:
                    return "getPrePowerSaveMode";
                case 7:
                    return "setPowerSaveMode";
                case 8:
                    return "forcePowerSaveMode";
                case 9:
                    return "setUltraPowerSaveMode";
                case 10:
                    return "isUltraPowerSaveMode";
                case 11:
                    return "getSmartSavingModeWhenCharging";
                case 12:
                    return "setSmartSavingModeWhenCharging";
                case 13:
                    return "getAppPowerSaveConfig";
                case 14:
                    return "getAppPowerSaveConfigWithType";
                case 15:
                    return "setAppPowerSaveConfig";
                case 16:
                    return "setAppPowerSaveConfigWithType";
                case 17:
                    return "setAppPowerSaveConfigListWithType";
                case 18:
                    return "getAppNumWithSpecificConfig";
                case 19:
                    return "addAllowedAppInUltraSavingMode";
                case 20:
                    return "delAllowedAppInUltraSavingMode";
                case 21:
                    return "getAllowedAppListInUltraSavingMode";
                case 22:
                    return "wakeUpAndBlockScreenOn";
                case 23:
                    return "goToSleepWhenScreenOnBlocked";
                case 24:
                    return "unblockScreenOn";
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
                data.enforceInterface(IPowerManagerEx.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPowerManagerEx.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    shutdownForAlarm(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    rebootAnimation();
                    reply.writeNoException();
                    return true;
                case 3:
                    long _arg02 = data.readLong();
                    data.enforceNoDataAvail();
                    scheduleButtonLightTimeout(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    boolean _arg03 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setEventUserActivityNeeded(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _result = getPowerSaveMode();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 6:
                    int _result2 = getPrePowerSaveMode();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 7:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = setPowerSaveMode(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 8:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result4 = forcePowerSaveMode(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 9:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result5 = setUltraPowerSaveMode(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 10:
                    boolean _result6 = isUltraPowerSaveMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 11:
                    boolean _result7 = getSmartSavingModeWhenCharging();
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 12:
                    boolean _arg07 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result8 = setSmartSavingModeWhenCharging(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 13:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    AppPowerSaveConfig _result9 = getAppPowerSaveConfig(_arg08);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 14:
                    String _arg09 = data.readString();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = getAppPowerSaveConfigWithType(_arg09, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 15:
                    String _arg010 = data.readString();
                    AppPowerSaveConfig _arg13 = (AppPowerSaveConfig) data.readTypedObject(AppPowerSaveConfig.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result11 = setAppPowerSaveConfig(_arg010, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 16:
                    String _arg011 = data.readString();
                    int _arg14 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = setAppPowerSaveConfigWithType(_arg011, _arg14, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 17:
                    List<String> _arg012 = data.createStringArrayList();
                    int _arg15 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result13 = setAppPowerSaveConfigListWithType(_arg012, _arg15, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 18:
                    int _arg013 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = getAppNumWithSpecificConfig(_arg013, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 19:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result15 = addAllowedAppInUltraSavingMode(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 20:
                    String _arg015 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result16 = delAllowedAppInUltraSavingMode(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 21:
                    List<String> _result17 = getAllowedAppListInUltraSavingMode();
                    reply.writeNoException();
                    reply.writeStringList(_result17);
                    return true;
                case 22:
                    long _arg016 = data.readLong();
                    int _arg17 = data.readInt();
                    String _arg23 = data.readString();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    wakeUpAndBlockScreenOn(_arg016, _arg17, _arg23, _arg3);
                    reply.writeNoException();
                    return true;
                case 23:
                    long _arg017 = data.readLong();
                    int _arg18 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    goToSleepWhenScreenOnBlocked(_arg017, _arg18, _arg24);
                    reply.writeNoException();
                    return true;
                case 24:
                    unblockScreenOn();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPowerManagerEx {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPowerManagerEx.DESCRIPTOR;
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void shutdownForAlarm(boolean confirm, boolean isPowerOffAlarm) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeBoolean(confirm);
                    _data.writeBoolean(isPowerOffAlarm);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void rebootAnimation() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void scheduleButtonLightTimeout(long now) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeLong(now);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void setEventUserActivityNeeded(boolean bEventNeeded) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeBoolean(bEventNeeded);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public int getPowerSaveMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public int getPrePowerSaveMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setPowerSaveMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean forcePowerSaveMode(boolean mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeBoolean(mode);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setUltraPowerSaveMode(boolean mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeBoolean(mode);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean isUltraPowerSaveMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean getSmartSavingModeWhenCharging() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setSmartSavingModeWhenCharging(boolean bExit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeBoolean(bExit);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public AppPowerSaveConfig getAppPowerSaveConfig(String appName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(appName);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    AppPowerSaveConfig _result = (AppPowerSaveConfig) _reply.readTypedObject(AppPowerSaveConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public int getAppPowerSaveConfigWithType(String appName, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeInt(type);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setAppPowerSaveConfig(String appName, AppPowerSaveConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setAppPowerSaveConfigWithType(String appName, int type, int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeInt(type);
                    _data.writeInt(value);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean setAppPowerSaveConfigListWithType(List<String> appList, int type, int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeStringList(appList);
                    _data.writeInt(type);
                    _data.writeInt(value);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public int getAppNumWithSpecificConfig(int type, int value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(value);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean addAllowedAppInUltraSavingMode(String componentNameStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(componentNameStr);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public boolean delAllowedAppInUltraSavingMode(String componentNameStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeString(componentNameStr);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public List<String> getAllowedAppListInUltraSavingMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void wakeUpAndBlockScreenOn(long time, int reason, String details, String opPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeLong(time);
                    _data.writeInt(reason);
                    _data.writeString(details);
                    _data.writeString(opPackageName);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void goToSleepWhenScreenOnBlocked(long time, int reason, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    _data.writeLong(time);
                    _data.writeInt(reason);
                    _data.writeInt(flags);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.unisocpower.IPowerManagerEx
            public void unblockScreenOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerManagerEx.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 23;
        }
    }
}
