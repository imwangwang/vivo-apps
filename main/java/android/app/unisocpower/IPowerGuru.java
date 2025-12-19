package android.app.unisocpower;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.WorkSource;
import java.util.List;

/* loaded from: classes.dex */
public interface IPowerGuru extends IInterface {
    public static final String DESCRIPTOR = "android.app.unisocpower.IPowerGuru";

    boolean addConstrainedListAppBySystem(String str) throws RemoteException;

    boolean addWhiteAppfromList(String str) throws RemoteException;

    boolean delWhiteAppfromList(String str) throws RemoteException;

    List<PowerGuruAlarmInfo> getBeatList() throws RemoteException;

    int getOrignalAlignInterval() throws RemoteException;

    int getWakeupAlarmCount(String str) throws RemoteException;

    List<String> getWhiteCandicateList() throws RemoteException;

    List<String> getWhiteList() throws RemoteException;

    void noteWakeupAlarm(String str, int i) throws RemoteException;

    boolean notifyAlarm(int i, long j, long j2, long j3, long j4, long j5, PendingIntent pendingIntent, int i2, WorkSource workSource, AlarmManager.AlarmClockInfo alarmClockInfo, int i3, String str) throws RemoteException;

    void notifyDozeStateChanged() throws RemoteException;

    boolean notifyPowerguruAlarm(int i, long j, long j2, long j3, long j4, long j5, PendingIntent pendingIntent) throws RemoteException;

    boolean removeConstrainedListAppBySystem(String str) throws RemoteException;

    boolean setAlignInterval(int i) throws RemoteException;

    void testHello() throws RemoteException;

    public static class Default implements IPowerGuru {
        @Override // android.app.unisocpower.IPowerGuru
        public void testHello() throws RemoteException {
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean notifyPowerguruAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean notifyAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation, int flags, WorkSource workSource, AlarmManager.AlarmClockInfo alarmClock, int uid, String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public List<PowerGuruAlarmInfo> getBeatList() throws RemoteException {
            return null;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public List<String> getWhiteList() throws RemoteException {
            return null;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean delWhiteAppfromList(String appname) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public List<String> getWhiteCandicateList() throws RemoteException {
            return null;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean addWhiteAppfromList(String appname) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean addConstrainedListAppBySystem(String name) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean removeConstrainedListAppBySystem(String name) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public int getOrignalAlignInterval() throws RemoteException {
            return 0;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public boolean setAlignInterval(int interval) throws RemoteException {
            return false;
        }

        @Override // android.app.unisocpower.IPowerGuru
        public void notifyDozeStateChanged() throws RemoteException {
        }

        @Override // android.app.unisocpower.IPowerGuru
        public void noteWakeupAlarm(String sourcePkg, int sourceUid) throws RemoteException {
        }

        @Override // android.app.unisocpower.IPowerGuru
        public int getWakeupAlarmCount(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPowerGuru {
        static final int TRANSACTION_addConstrainedListAppBySystem = 9;
        static final int TRANSACTION_addWhiteAppfromList = 8;
        static final int TRANSACTION_delWhiteAppfromList = 6;
        static final int TRANSACTION_getBeatList = 4;
        static final int TRANSACTION_getOrignalAlignInterval = 11;
        static final int TRANSACTION_getWakeupAlarmCount = 15;
        static final int TRANSACTION_getWhiteCandicateList = 7;
        static final int TRANSACTION_getWhiteList = 5;
        static final int TRANSACTION_noteWakeupAlarm = 14;
        static final int TRANSACTION_notifyAlarm = 3;
        static final int TRANSACTION_notifyDozeStateChanged = 13;
        static final int TRANSACTION_notifyPowerguruAlarm = 2;
        static final int TRANSACTION_removeConstrainedListAppBySystem = 10;
        static final int TRANSACTION_setAlignInterval = 12;
        static final int TRANSACTION_testHello = 1;

        public Stub() {
            attachInterface(this, IPowerGuru.DESCRIPTOR);
        }

        public static IPowerGuru asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPowerGuru.DESCRIPTOR);
            if (iin != null && (iin instanceof IPowerGuru)) {
                return (IPowerGuru) iin;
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
                    return "testHello";
                case 2:
                    return "notifyPowerguruAlarm";
                case 3:
                    return "notifyAlarm";
                case 4:
                    return "getBeatList";
                case 5:
                    return "getWhiteList";
                case 6:
                    return "delWhiteAppfromList";
                case 7:
                    return "getWhiteCandicateList";
                case 8:
                    return "addWhiteAppfromList";
                case 9:
                    return "addConstrainedListAppBySystem";
                case 10:
                    return "removeConstrainedListAppBySystem";
                case 11:
                    return "getOrignalAlignInterval";
                case 12:
                    return "setAlignInterval";
                case 13:
                    return "notifyDozeStateChanged";
                case 14:
                    return "noteWakeupAlarm";
                case 15:
                    return "getWakeupAlarmCount";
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
                data.enforceInterface(IPowerGuru.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPowerGuru.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    testHello();
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg0 = data.readInt();
                    long _arg1 = data.readLong();
                    long _arg2 = data.readLong();
                    long _arg3 = data.readLong();
                    long _arg4 = data.readLong();
                    long _arg5 = data.readLong();
                    PendingIntent _arg6 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result = notifyPowerguruAlarm(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    long _arg12 = data.readLong();
                    long _arg22 = data.readLong();
                    long _arg32 = data.readLong();
                    long _arg42 = data.readLong();
                    long _arg52 = data.readLong();
                    PendingIntent _arg62 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    int _arg7 = data.readInt();
                    WorkSource _arg8 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    AlarmManager.AlarmClockInfo _arg9 = (AlarmManager.AlarmClockInfo) data.readTypedObject(AlarmManager.AlarmClockInfo.CREATOR);
                    int _arg10 = data.readInt();
                    String _arg11 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = notifyAlarm(_arg02, _arg12, _arg22, _arg32, _arg42, _arg52, _arg62, _arg7, _arg8, _arg9, _arg10, _arg11);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 4:
                    List<PowerGuruAlarmInfo> _result3 = getBeatList();
                    reply.writeNoException();
                    reply.writeTypedList(_result3, 1);
                    return true;
                case 5:
                    List<String> _result4 = getWhiteList();
                    reply.writeNoException();
                    reply.writeStringList(_result4);
                    return true;
                case 6:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result5 = delWhiteAppfromList(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 7:
                    List<String> _result6 = getWhiteCandicateList();
                    reply.writeNoException();
                    reply.writeStringList(_result6);
                    return true;
                case 8:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = addWhiteAppfromList(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 9:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = addConstrainedListAppBySystem(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 10:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = removeConstrainedListAppBySystem(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 11:
                    int _result10 = getOrignalAlignInterval();
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 12:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result11 = setAlignInterval(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 13:
                    notifyDozeStateChanged();
                    reply.writeNoException();
                    return true;
                case 14:
                    String _arg08 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    noteWakeupAlarm(_arg08, _arg13);
                    reply.writeNoException();
                    return true;
                case 15:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    int _result12 = getWakeupAlarmCount(_arg09);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPowerGuru {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPowerGuru.DESCRIPTOR;
            }

            @Override // android.app.unisocpower.IPowerGuru
            public void testHello() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean notifyPowerguruAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeLong(when);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeLong(whenElapsed);
                    try {
                        _data.writeLong(windowLength);
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeLong(maxWhen);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeLong(interval);
                        try {
                            _data.writeTypedObject(operation, 0);
                            try {
                                this.mRemote.transact(2, _data, _reply, 0);
                                _reply.readException();
                                boolean _result = _reply.readBoolean();
                                _reply.recycle();
                                _data.recycle();
                                return _result;
                            } catch (Throwable th4) {
                                th = th4;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean notifyAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation, int flags, WorkSource workSource, AlarmManager.AlarmClockInfo alarmClock, int uid, String pkgName) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeLong(when);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeLong(whenElapsed);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeLong(windowLength);
                    try {
                        _data.writeLong(maxWhen);
                    } catch (Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeLong(interval);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeTypedObject(operation, 0);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(flags);
                        _data.writeTypedObject(workSource, 0);
                        _data.writeTypedObject(alarmClock, 0);
                        _data.writeInt(uid);
                        _data.writeString(pkgName);
                        this.mRemote.transact(3, _data, _reply, 0);
                        _reply.readException();
                        boolean _result = _reply.readBoolean();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th6) {
                        th = th6;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public List<PowerGuruAlarmInfo> getBeatList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<PowerGuruAlarmInfo> _result = _reply.createTypedArrayList(PowerGuruAlarmInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public List<String> getWhiteList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean delWhiteAppfromList(String appname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(appname);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public List<String> getWhiteCandicateList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean addWhiteAppfromList(String appname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(appname);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean addConstrainedListAppBySystem(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean removeConstrainedListAppBySystem(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public int getOrignalAlignInterval() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public boolean setAlignInterval(int interval) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeInt(interval);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public void notifyDozeStateChanged() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public void noteWakeupAlarm(String sourcePkg, int sourceUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(sourcePkg);
                    _data.writeInt(sourceUid);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unisocpower.IPowerGuru
            public int getWakeupAlarmCount(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPowerGuru.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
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
