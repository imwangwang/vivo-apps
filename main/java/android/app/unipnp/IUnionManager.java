package android.app.unipnp;

import android.Manifest;
import android.app.ActivityThread;
import android.app.unipnp.parcel.BaseCallBack;
import android.app.unipnp.parcel.CpuUtilisationListener;
import android.app.unipnp.parcel.TaskThumbnail;
import android.app.unipnp.parcel.UniEventData;
import android.app.unipnp.parcel.UnionAppUsageInfo;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public interface IUnionManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.unipnp.IUnionManager";

    boolean addTopPkgToStartScene(String str, int i) throws RemoteException;

    void clearCpuAffinity(String str) throws RemoteException;

    int doActionForScene(String str, String str2) throws RemoteException;

    List<UnionAppUsageInfo> getFavoriteAppUsageList(int i, int i2, int i3) throws RemoteException;

    long getLatestUsedTime(String str, int i, int i2) throws RemoteException;

    Bundle getOverrideEnterAnimation(String str, boolean z) throws RemoteException;

    TaskThumbnail getTaskThumbnail(Intent intent) throws RemoteException;

    long getTotalFgDuration(String str, int i, int i2) throws RemoteException;

    int ifNeedDelayedStart(String str) throws RemoteException;

    boolean isBackgroundCtlStartUp() throws RemoteException;

    boolean isBackgroundCtlStartUpForPkg(String str) throws RemoteException;

    boolean isFeatureExist(int i) throws RemoteException;

    boolean isFeatureExistByName(String str) throws RemoteException;

    boolean onCallbackNotify(String str, String str2, int i, int i2, String str3) throws RemoteException;

    void registerCallBack(String str, String str2, BaseCallBack baseCallBack) throws RemoteException;

    void registerCpuUtilisationListener(CpuUtilisationListener cpuUtilisationListener) throws RemoteException;

    boolean removeTopPkgToStartScene(String str, int i) throws RemoteException;

    void reportAudioCodecEvent(String str, String str2) throws RemoteException;

    void reportEvent(UniEventData uniEventData) throws RemoteException;

    void reportFenceEvent(String str, String str2, int i, int i2, int i3) throws RemoteException;

    void reportFrameEvent(String str, String str2, int i, int i2, long j, int i3) throws RemoteException;

    void reportMediaCodecEvent(String str, String str2, int i, int i2, int i3, int i4) throws RemoteException;

    void reportNameNavEvent(String str, String str2, int i, int i2, int i3, int i4) throws RemoteException;

    void reportNavEvent(String str, int i, int i2, int i3, int i4) throws RemoteException;

    void resetDisplayParam() throws RemoteException;

    void scheduleBoostRRForApp(boolean z) throws RemoteException;

    void scheduleBoostRRForAppName(boolean z, String str, int i) throws RemoteException;

    void scheduleBoostRRForThread(int i, String str, boolean z) throws RemoteException;

    void setBackgroundCtlStartUp(boolean z) throws RemoteException;

    void setBackgroundCtlStartUpForPkg(boolean z, String str) throws RemoteException;

    void setCpuAffinity(String str) throws RemoteException;

    void setDisplayParam(int i, int i2) throws RemoteException;

    void stopAction() throws RemoteException;

    void testHello() throws RemoteException;

    void unregisterCallBack(String str, String str2, BaseCallBack baseCallBack) throws RemoteException;

    void unregisterCpuUtilisationListener(CpuUtilisationListener cpuUtilisationListener) throws RemoteException;

    boolean useUnionAnim(String str) throws RemoteException;

    public static class Default implements IUnionManager {
        @Override // android.app.unipnp.IUnionManager
        public void testHello() throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportEvent(UniEventData uniEventData) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportNavEvent(String eventName, int data1, int data2, int data3, int data4) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportNameNavEvent(String eventName, String name, int data1, int data2, int data3, int data4) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportFrameEvent(String eventName, String str, int data2, int data3, long data4, int data5) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportFenceEvent(String eventName, String str, int data2, int data3, int data4) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportMediaCodecEvent(String eventName, String str, int data2, int data3, int data4, int data5) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void reportAudioCodecEvent(String eventName, String str) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean isFeatureExist(int featureid) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean isFeatureExistByName(String featureName) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public void scheduleBoostRRForApp(boolean boost) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void scheduleBoostRRForAppName(boolean boost, String pkgName, int type) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void scheduleBoostRRForThread(int tid, String threadName, boolean boost) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public TaskThumbnail getTaskThumbnail(Intent intent) throws RemoteException {
            return null;
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean useUnionAnim(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public Bundle getOverrideEnterAnimation(String appName, boolean enter) throws RemoteException {
            return null;
        }

        @Override // android.app.unipnp.IUnionManager
        public List<UnionAppUsageInfo> getFavoriteAppUsageList(int size, int type, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.unipnp.IUnionManager
        public long getTotalFgDuration(String packageName, int type, int userId) throws RemoteException {
            return 0L;
        }

        @Override // android.app.unipnp.IUnionManager
        public long getLatestUsedTime(String packageName, int type, int userId) throws RemoteException {
            return 0L;
        }

        @Override // android.app.unipnp.IUnionManager
        public void registerCpuUtilisationListener(CpuUtilisationListener listener) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void unregisterCpuUtilisationListener(CpuUtilisationListener listener) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public int ifNeedDelayedStart(String appName) throws RemoteException {
            return 0;
        }

        @Override // android.app.unipnp.IUnionManager
        public void registerCallBack(String eventName, String key, BaseCallBack callBack) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void unregisterCallBack(String eventName, String key, BaseCallBack callBack) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean onCallbackNotify(String eventName, String key, int data1, int data2, String data3) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean isBackgroundCtlStartUp() throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public void setBackgroundCtlStartUp(boolean enable) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean isBackgroundCtlStartUpForPkg(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public void setBackgroundCtlStartUpForPkg(boolean enable, String pkgName) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean addTopPkgToStartScene(String pkgName, int level) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public boolean removeTopPkgToStartScene(String pkgName, int level) throws RemoteException {
            return false;
        }

        @Override // android.app.unipnp.IUnionManager
        public int doActionForScene(String scene, String actionArgs) throws RemoteException {
            return 0;
        }

        @Override // android.app.unipnp.IUnionManager
        public void stopAction() throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void setCpuAffinity(String value) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void clearCpuAffinity(String value) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void setDisplayParam(int refresh, int fps) throws RemoteException {
        }

        @Override // android.app.unipnp.IUnionManager
        public void resetDisplayParam() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IUnionManager {
        static final int TRANSACTION_addTopPkgToStartScene = 30;
        static final int TRANSACTION_clearCpuAffinity = 35;
        static final int TRANSACTION_doActionForScene = 32;
        static final int TRANSACTION_getFavoriteAppUsageList = 17;
        static final int TRANSACTION_getLatestUsedTime = 19;
        static final int TRANSACTION_getOverrideEnterAnimation = 16;
        static final int TRANSACTION_getTaskThumbnail = 14;
        static final int TRANSACTION_getTotalFgDuration = 18;
        static final int TRANSACTION_ifNeedDelayedStart = 22;
        static final int TRANSACTION_isBackgroundCtlStartUp = 26;
        static final int TRANSACTION_isBackgroundCtlStartUpForPkg = 28;
        static final int TRANSACTION_isFeatureExist = 9;
        static final int TRANSACTION_isFeatureExistByName = 10;
        static final int TRANSACTION_onCallbackNotify = 25;
        static final int TRANSACTION_registerCallBack = 23;
        static final int TRANSACTION_registerCpuUtilisationListener = 20;
        static final int TRANSACTION_removeTopPkgToStartScene = 31;
        static final int TRANSACTION_reportAudioCodecEvent = 8;
        static final int TRANSACTION_reportEvent = 2;
        static final int TRANSACTION_reportFenceEvent = 6;
        static final int TRANSACTION_reportFrameEvent = 5;
        static final int TRANSACTION_reportMediaCodecEvent = 7;
        static final int TRANSACTION_reportNameNavEvent = 4;
        static final int TRANSACTION_reportNavEvent = 3;
        static final int TRANSACTION_resetDisplayParam = 37;
        static final int TRANSACTION_scheduleBoostRRForApp = 11;
        static final int TRANSACTION_scheduleBoostRRForAppName = 12;
        static final int TRANSACTION_scheduleBoostRRForThread = 13;
        static final int TRANSACTION_setBackgroundCtlStartUp = 27;
        static final int TRANSACTION_setBackgroundCtlStartUpForPkg = 29;
        static final int TRANSACTION_setCpuAffinity = 34;
        static final int TRANSACTION_setDisplayParam = 36;
        static final int TRANSACTION_stopAction = 33;
        static final int TRANSACTION_testHello = 1;
        static final int TRANSACTION_unregisterCallBack = 24;
        static final int TRANSACTION_unregisterCpuUtilisationListener = 21;
        static final int TRANSACTION_useUnionAnim = 15;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, IUnionManager.DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IUnionManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IUnionManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IUnionManager)) {
                return (IUnionManager) iin;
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
                    return "reportEvent";
                case 3:
                    return "reportNavEvent";
                case 4:
                    return "reportNameNavEvent";
                case 5:
                    return "reportFrameEvent";
                case 6:
                    return "reportFenceEvent";
                case 7:
                    return "reportMediaCodecEvent";
                case 8:
                    return "reportAudioCodecEvent";
                case 9:
                    return "isFeatureExist";
                case 10:
                    return "isFeatureExistByName";
                case 11:
                    return "scheduleBoostRRForApp";
                case 12:
                    return "scheduleBoostRRForAppName";
                case 13:
                    return "scheduleBoostRRForThread";
                case 14:
                    return "getTaskThumbnail";
                case 15:
                    return "useUnionAnim";
                case 16:
                    return "getOverrideEnterAnimation";
                case 17:
                    return "getFavoriteAppUsageList";
                case 18:
                    return "getTotalFgDuration";
                case 19:
                    return "getLatestUsedTime";
                case 20:
                    return "registerCpuUtilisationListener";
                case 21:
                    return "unregisterCpuUtilisationListener";
                case 22:
                    return "ifNeedDelayedStart";
                case 23:
                    return "registerCallBack";
                case 24:
                    return "unregisterCallBack";
                case 25:
                    return "onCallbackNotify";
                case 26:
                    return "isBackgroundCtlStartUp";
                case 27:
                    return "setBackgroundCtlStartUp";
                case 28:
                    return "isBackgroundCtlStartUpForPkg";
                case 29:
                    return "setBackgroundCtlStartUpForPkg";
                case 30:
                    return "addTopPkgToStartScene";
                case 31:
                    return "removeTopPkgToStartScene";
                case 32:
                    return "doActionForScene";
                case 33:
                    return "stopAction";
                case 34:
                    return "setCpuAffinity";
                case 35:
                    return "clearCpuAffinity";
                case 36:
                    return "setDisplayParam";
                case 37:
                    return "resetDisplayParam";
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
                data.enforceInterface(IUnionManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUnionManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    testHello();
                    reply.writeNoException();
                    return true;
                case 2:
                    UniEventData _arg0 = (UniEventData) data.readTypedObject(UniEventData.CREATOR);
                    data.enforceNoDataAvail();
                    reportEvent(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    reportNavEvent(_arg02, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    String _arg12 = data.readString();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    int _arg42 = data.readInt();
                    int _arg5 = data.readInt();
                    data.enforceNoDataAvail();
                    reportNameNavEvent(_arg03, _arg12, _arg22, _arg32, _arg42, _arg5);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    String _arg13 = data.readString();
                    int _arg23 = data.readInt();
                    int _arg33 = data.readInt();
                    long _arg43 = data.readLong();
                    int _arg52 = data.readInt();
                    data.enforceNoDataAvail();
                    reportFrameEvent(_arg04, _arg13, _arg23, _arg33, _arg43, _arg52);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    String _arg14 = data.readString();
                    int _arg24 = data.readInt();
                    int _arg34 = data.readInt();
                    int _arg44 = data.readInt();
                    data.enforceNoDataAvail();
                    reportFenceEvent(_arg05, _arg14, _arg24, _arg34, _arg44);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    String _arg15 = data.readString();
                    int _arg25 = data.readInt();
                    int _arg35 = data.readInt();
                    int _arg45 = data.readInt();
                    int _arg53 = data.readInt();
                    data.enforceNoDataAvail();
                    reportMediaCodecEvent(_arg06, _arg15, _arg25, _arg35, _arg45, _arg53);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg07 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    reportAudioCodecEvent(_arg07, _arg16);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = isFeatureExist(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 10:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = isFeatureExistByName(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 11:
                    boolean _arg010 = data.readBoolean();
                    data.enforceNoDataAvail();
                    scheduleBoostRRForApp(_arg010);
                    reply.writeNoException();
                    return true;
                case 12:
                    boolean _arg011 = data.readBoolean();
                    String _arg17 = data.readString();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    scheduleBoostRRForAppName(_arg011, _arg17, _arg26);
                    reply.writeNoException();
                    return true;
                case 13:
                    int _arg012 = data.readInt();
                    String _arg18 = data.readString();
                    boolean _arg27 = data.readBoolean();
                    data.enforceNoDataAvail();
                    scheduleBoostRRForThread(_arg012, _arg18, _arg27);
                    reply.writeNoException();
                    return true;
                case 14:
                    Intent _arg013 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    TaskThumbnail _result3 = getTaskThumbnail(_arg013);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 15:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = useUnionAnim(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 16:
                    String _arg015 = data.readString();
                    boolean _arg19 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Bundle _result5 = getOverrideEnterAnimation(_arg015, _arg19);
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 17:
                    int _arg016 = data.readInt();
                    int _arg110 = data.readInt();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    List<UnionAppUsageInfo> _result6 = getFavoriteAppUsageList(_arg016, _arg110, _arg28);
                    reply.writeNoException();
                    reply.writeTypedList(_result6, 1);
                    return true;
                case 18:
                    String _arg017 = data.readString();
                    int _arg111 = data.readInt();
                    int _arg29 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result7 = getTotalFgDuration(_arg017, _arg111, _arg29);
                    reply.writeNoException();
                    reply.writeLong(_result7);
                    return true;
                case 19:
                    String _arg018 = data.readString();
                    int _arg112 = data.readInt();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result8 = getLatestUsedTime(_arg018, _arg112, _arg210);
                    reply.writeNoException();
                    reply.writeLong(_result8);
                    return true;
                case 20:
                    CpuUtilisationListener _arg019 = (CpuUtilisationListener) data.readTypedObject(CpuUtilisationListener.CREATOR);
                    data.enforceNoDataAvail();
                    registerCpuUtilisationListener(_arg019);
                    reply.writeNoException();
                    return true;
                case 21:
                    CpuUtilisationListener _arg020 = (CpuUtilisationListener) data.readTypedObject(CpuUtilisationListener.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterCpuUtilisationListener(_arg020);
                    reply.writeNoException();
                    return true;
                case 22:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    int _result9 = ifNeedDelayedStart(_arg021);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 23:
                    String _arg022 = data.readString();
                    String _arg113 = data.readString();
                    BaseCallBack _arg211 = BaseCallBack.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallBack(_arg022, _arg113, _arg211);
                    reply.writeNoException();
                    return true;
                case 24:
                    String _arg023 = data.readString();
                    String _arg114 = data.readString();
                    BaseCallBack _arg212 = BaseCallBack.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCallBack(_arg023, _arg114, _arg212);
                    reply.writeNoException();
                    return true;
                case 25:
                    String _arg024 = data.readString();
                    String _arg115 = data.readString();
                    int _arg213 = data.readInt();
                    int _arg36 = data.readInt();
                    String _arg46 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result10 = onCallbackNotify(_arg024, _arg115, _arg213, _arg36, _arg46);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 26:
                    boolean _result11 = isBackgroundCtlStartUp();
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 27:
                    boolean _arg025 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBackgroundCtlStartUp(_arg025);
                    reply.writeNoException();
                    return true;
                case 28:
                    String _arg026 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result12 = isBackgroundCtlStartUpForPkg(_arg026);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 29:
                    boolean _arg027 = data.readBoolean();
                    String _arg116 = data.readString();
                    data.enforceNoDataAvail();
                    setBackgroundCtlStartUpForPkg(_arg027, _arg116);
                    reply.writeNoException();
                    return true;
                case 30:
                    String _arg028 = data.readString();
                    int _arg117 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result13 = addTopPkgToStartScene(_arg028, _arg117);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 31:
                    String _arg029 = data.readString();
                    int _arg118 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result14 = removeTopPkgToStartScene(_arg029, _arg118);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 32:
                    String _arg030 = data.readString();
                    String _arg119 = data.readString();
                    data.enforceNoDataAvail();
                    int _result15 = doActionForScene(_arg030, _arg119);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 33:
                    stopAction();
                    reply.writeNoException();
                    return true;
                case 34:
                    String _arg031 = data.readString();
                    data.enforceNoDataAvail();
                    setCpuAffinity(_arg031);
                    reply.writeNoException();
                    return true;
                case 35:
                    String _arg032 = data.readString();
                    data.enforceNoDataAvail();
                    clearCpuAffinity(_arg032);
                    reply.writeNoException();
                    return true;
                case 36:
                    int _arg033 = data.readInt();
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayParam(_arg033, _arg120);
                    reply.writeNoException();
                    return true;
                case 37:
                    resetDisplayParam();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IUnionManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUnionManager.DESCRIPTOR;
            }

            @Override // android.app.unipnp.IUnionManager
            public void testHello() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportEvent(UniEventData uniEventData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeTypedObject(uniEventData, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportNavEvent(String eventName, int data1, int data2, int data3, int data4) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeInt(data1);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportNameNavEvent(String eventName, String name, int data1, int data2, int data3, int data4) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(name);
                    _data.writeInt(data1);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportFrameEvent(String eventName, String str, int data2, int data3, long data4, int data5) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(str);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeLong(data4);
                    _data.writeInt(data5);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportFenceEvent(String eventName, String str, int data2, int data3, int data4) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(str);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportMediaCodecEvent(String eventName, String str, int data2, int data3, int data4, int data5) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(str);
                    _data.writeInt(data2);
                    _data.writeInt(data3);
                    _data.writeInt(data4);
                    _data.writeInt(data5);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void reportAudioCodecEvent(String eventName, String str) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(str);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean isFeatureExist(int featureid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeInt(featureid);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean isFeatureExistByName(String featureName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(featureName);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void scheduleBoostRRForApp(boolean boost) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeBoolean(boost);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void scheduleBoostRRForAppName(boolean boost, String pkgName, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeBoolean(boost);
                    _data.writeString(pkgName);
                    _data.writeInt(type);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void scheduleBoostRRForThread(int tid, String threadName, boolean boost) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeInt(tid);
                    _data.writeString(threadName);
                    _data.writeBoolean(boost);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public TaskThumbnail getTaskThumbnail(Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    TaskThumbnail _result = (TaskThumbnail) _reply.readTypedObject(TaskThumbnail.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean useUnionAnim(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public Bundle getOverrideEnterAnimation(String appName, boolean enter) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(appName);
                    _data.writeBoolean(enter);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public List<UnionAppUsageInfo> getFavoriteAppUsageList(int size, int type, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeInt(size);
                    _data.writeInt(type);
                    _data.writeInt(userId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    List<UnionAppUsageInfo> _result = _reply.createTypedArrayList(UnionAppUsageInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public long getTotalFgDuration(String packageName, int type, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(type);
                    _data.writeInt(userId);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public long getLatestUsedTime(String packageName, int type, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(type);
                    _data.writeInt(userId);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void registerCpuUtilisationListener(CpuUtilisationListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void unregisterCpuUtilisationListener(CpuUtilisationListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeTypedObject(listener, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public int ifNeedDelayedStart(String appName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(appName);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void registerCallBack(String eventName, String key, BaseCallBack callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(key);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void unregisterCallBack(String eventName, String key, BaseCallBack callBack) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(key);
                    _data.writeStrongInterface(callBack);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean onCallbackNotify(String eventName, String key, int data1, int data2, String data3) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(eventName);
                    _data.writeString(key);
                    _data.writeInt(data1);
                    _data.writeInt(data2);
                    _data.writeString(data3);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean isBackgroundCtlStartUp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void setBackgroundCtlStartUp(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean isBackgroundCtlStartUpForPkg(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void setBackgroundCtlStartUpForPkg(boolean enable, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeString(pkgName);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean addTopPkgToStartScene(String pkgName, int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(level);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public boolean removeTopPkgToStartScene(String pkgName, int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(level);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public int doActionForScene(String scene, String actionArgs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(scene);
                    _data.writeString(actionArgs);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void stopAction() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void setCpuAffinity(String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(value);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void clearCpuAffinity(String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeString(value);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void setDisplayParam(int refresh, int fps) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    _data.writeInt(refresh);
                    _data.writeInt(fps);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.unipnp.IUnionManager
            public void resetDisplayParam() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IUnionManager.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void testHello_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void isFeatureExist_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void isFeatureExistByName_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void scheduleBoostRRForApp_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void scheduleBoostRRForAppName_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void scheduleBoostRRForThread_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void getTaskThumbnail_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void useUnionAnim_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void getOverrideEnterAnimation_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void getFavoriteAppUsageList_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.UNIPNP_APPUSAGE_GET, getCallingPid(), getCallingUid());
        }

        protected void getTotalFgDuration_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.UNIPNP_APPUSAGE_GET, getCallingPid(), getCallingUid());
        }

        protected void getLatestUsedTime_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.UNIPNP_APPUSAGE_GET, getCallingPid(), getCallingUid());
        }

        protected void registerCpuUtilisationListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void unregisterCpuUtilisationListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void ifNeedDelayedStart_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void registerCallBack_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void unregisterCallBack_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void onCallbackNotify_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void setBackgroundCtlStartUp_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void isBackgroundCtlStartUpForPkg_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void setBackgroundCtlStartUpForPkg_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void addTopPkgToStartScene_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void removeTopPkgToStartScene_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void doActionForScene_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void stopAction_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void setCpuAffinity_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void clearCpuAffinity_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void setDisplayParam_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        protected void resetDisplayParam_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MANAGER_UNIONPNP, getCallingPid(), getCallingUid());
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 36;
        }
    }
}
