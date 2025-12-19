package vivo.app.security;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.vivo.services.security.client.IVivoPermissionCallback;
import com.vivo.services.security.client.VivoPermissionInfo;
import com.vivo.services.security.client.permissionRecord.PermissionRecordInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IVivoPermissionService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.security.IVivoPermissionService";

    String checkAppFilter(int i, String str, String str2) throws RemoteException;

    int checkBlankPermission(String str, int i, int i2, IVivoPermissionCallback iVivoPermissionCallback) throws RemoteException;

    int checkCallingVivoNewBlankPermission(String str, int i, int i2) throws RemoteException;

    int checkLANPermission(String str, int i, int i2, IVivoPermissionCallback iVivoPermissionCallback) throws RemoteException;

    boolean checkNewBlankPermission(String str, String str2, int i) throws RemoteException;

    int checkOnePermission(String str, String str2, int i) throws RemoteException;

    int checkPermission(String str, int i, int i2, IVivoPermissionCallback iVivoPermissionCallback) throws RemoteException;

    int countByUid(int i, String str, long j) throws RemoteException;

    void deleteRecord(int i, String str, int i2) throws RemoteException;

    void doForClearRole(int i, String str) throws RemoteException;

    void enableNewBlankPermission(String str, String str2, boolean z, int i) throws RemoteException;

    VivoPermissionInfo getAppPermission(String str) throws RemoteException;

    VivoPermissionInfo getAppPermissionForUserId(String str, int i) throws RemoteException;

    List<VivoPermissionInfo> getMonitorAppList() throws RemoteException;

    List<VivoPermissionInfo> getMonitorAppListForUserId(int i) throws RemoteException;

    Map getPermissionConfig(int i) throws RemoteException;

    List<String> getPermissionWhiteList(int i) throws RemoteException;

    List<VivoPermissionInfo> getSpecifiedPermAppList(int i) throws RemoteException;

    List<VivoPermissionInfo> getTrustedAppList() throws RemoteException;

    List<VivoPermissionInfo> getTrustedAppListForUserId(int i) throws RemoteException;

    int getVPMDataBaseState() throws RemoteException;

    int getVPMVersion() throws RemoteException;

    boolean isBuildInThirdPartApp(String str) throws RemoteException;

    boolean isCheckingPermission(int i) throws RemoteException;

    boolean isLauncherIconApp(String str) throws RemoteException;

    boolean isMainSpaceSensorPrivacyEnabled(String str) throws RemoteException;

    boolean isSensorPrivacyEnabled(int i, String str) throws RemoteException;

    boolean isSupportNewBlankPermission() throws RemoteException;

    boolean isVivoImeiPkg(String str) throws RemoteException;

    boolean isXspaceSensorPrivacyEnabled(String str) throws RemoteException;

    void notePermissionRecord(int i, String str, int i2, int i3) throws RemoteException;

    void noteScreenShot(int i, String str, int i2) throws RemoteException;

    void noteStartActivityProcess(String str) throws RemoteException;

    List<PermissionRecordInfo> queryByOps(int[] iArr, long j, int i, int i2) throws RemoteException;

    List<PermissionRecordInfo> queryByUid(int i, String str, long j, int i2, int i3) throws RemoteException;

    List<PermissionRecordInfo> queryLimit(long j, int i, int i2) throws RemoteException;

    void readAppFilterRole() throws RemoteException;

    void saveAppFilterRole(int i, String str, String str2, String str3) throws RemoteException;

    void setAppPermission(String str, int i, int i2) throws RemoteException;

    void setAppPermissionExt(VivoPermissionInfo vivoPermissionInfo) throws RemoteException;

    void setAppPermissionExtForUserId(VivoPermissionInfo vivoPermissionInfo, int i) throws RemoteException;

    void setAppPermissionForUserId(String str, int i, int i2, int i3) throws RemoteException;

    void setBlackListApp(String str, boolean z) throws RemoteException;

    void setMainSpacePrivacy(String str, boolean z) throws RemoteException;

    boolean setOnePermission(String str, String str2, int i, boolean z) throws RemoteException;

    boolean setOnePermissionExt(String str, String str2, int i, int i2) throws RemoteException;

    void setPermissionConfig(int i, int i2, int i3) throws RemoteException;

    void setWhiteListApp(String str, boolean z) throws RemoteException;

    void setXspacePrivacy(String str, boolean z) throws RemoteException;

    void shutdownVivoAppFilter() throws RemoteException;

    void startWatching() throws RemoteException;

    void stopWatching() throws RemoteException;

    void systemReady() throws RemoteException;

    public static class Default implements IVivoPermissionService {
        @Override // vivo.app.security.IVivoPermissionService
        public int checkPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isCheckingPermission(int pid) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<VivoPermissionInfo> getSpecifiedPermAppList(int vpTypeId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<VivoPermissionInfo> getTrustedAppList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<VivoPermissionInfo> getMonitorAppList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public VivoPermissionInfo getAppPermission(String packageName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setAppPermissionExt(VivoPermissionInfo vpi) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setAppPermission(String packageName, int vpTypeId, int result) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setWhiteListApp(String packageName, boolean enable) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setBlackListApp(String packageName, boolean enable) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void noteStartActivityProcess(String packageName) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isBuildInThirdPartApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int getVPMVersion() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int getVPMDataBaseState() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int checkOnePermission(String packageName, String perm, int uid) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean setOnePermission(String packageName, String perm, int uid, boolean granted) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean setOnePermissionExt(String packageName, String perm, int uid, int result) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void systemReady() throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isVivoImeiPkg(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<PermissionRecordInfo> queryByUid(int uid, String pkgName, long startTime, int limit, int offset) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<PermissionRecordInfo> queryLimit(long startTime, int limit, int offset) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<PermissionRecordInfo> queryByOps(int[] ops, long startTime, int limit, int offset) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public String checkAppFilter(int userId, String sourceApp, String toApp) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void saveAppFilterRole(int userId, String sourceApp, String toApp, String role) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void doForClearRole(int userId, String sourceApp) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void shutdownVivoAppFilter() throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void readAppFilterRole() throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void startWatching() throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void stopWatching() throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int countByUid(int uid, String pkgName, long startTime) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void noteScreenShot(int uid, String packageName, int result) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void notePermissionRecord(int uid, String packageName, int result, int code) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setPermissionConfig(int op, int result, int userId) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isLauncherIconApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<String> getPermissionWhiteList(int vpTypeId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public Map getPermissionConfig(int userId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void deleteRecord(int op, String packageName, int userId) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int checkBlankPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int checkLANPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setXspacePrivacy(String func, boolean enable) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isSensorPrivacyEnabled(int uid, String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setMainSpacePrivacy(String func, boolean enable) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isXspaceSensorPrivacyEnabled(String func) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isMainSpaceSensorPrivacyEnabled(String func) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public VivoPermissionInfo getAppPermissionForUserId(String packageName, int userId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setAppPermissionForUserId(String packageName, int vpTypeId, int result, int userId) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<VivoPermissionInfo> getTrustedAppListForUserId(int userId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public List<VivoPermissionInfo> getMonitorAppListForUserId(int userId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void setAppPermissionExtForUserId(VivoPermissionInfo vpi, int userId) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public void enableNewBlankPermission(String packageName, String permission, boolean result, int userId) throws RemoteException {
        }

        @Override // vivo.app.security.IVivoPermissionService
        public int checkCallingVivoNewBlankPermission(String permission, int pid, int uid) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean checkNewBlankPermission(String permission, String packageName, int userId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.security.IVivoPermissionService
        public boolean isSupportNewBlankPermission() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoPermissionService {
        static final int TRANSACTION_checkAppFilter = 23;
        static final int TRANSACTION_checkBlankPermission = 38;
        static final int TRANSACTION_checkCallingVivoNewBlankPermission = 51;
        static final int TRANSACTION_checkLANPermission = 39;
        static final int TRANSACTION_checkNewBlankPermission = 52;
        static final int TRANSACTION_checkOnePermission = 15;
        static final int TRANSACTION_checkPermission = 1;
        static final int TRANSACTION_countByUid = 30;
        static final int TRANSACTION_deleteRecord = 37;
        static final int TRANSACTION_doForClearRole = 25;
        static final int TRANSACTION_enableNewBlankPermission = 50;
        static final int TRANSACTION_getAppPermission = 6;
        static final int TRANSACTION_getAppPermissionForUserId = 45;
        static final int TRANSACTION_getMonitorAppList = 5;
        static final int TRANSACTION_getMonitorAppListForUserId = 48;
        static final int TRANSACTION_getPermissionConfig = 36;
        static final int TRANSACTION_getPermissionWhiteList = 35;
        static final int TRANSACTION_getSpecifiedPermAppList = 3;
        static final int TRANSACTION_getTrustedAppList = 4;
        static final int TRANSACTION_getTrustedAppListForUserId = 47;
        static final int TRANSACTION_getVPMDataBaseState = 14;
        static final int TRANSACTION_getVPMVersion = 13;
        static final int TRANSACTION_isBuildInThirdPartApp = 12;
        static final int TRANSACTION_isCheckingPermission = 2;
        static final int TRANSACTION_isLauncherIconApp = 34;
        static final int TRANSACTION_isMainSpaceSensorPrivacyEnabled = 44;
        static final int TRANSACTION_isSensorPrivacyEnabled = 41;
        static final int TRANSACTION_isSupportNewBlankPermission = 53;
        static final int TRANSACTION_isVivoImeiPkg = 19;
        static final int TRANSACTION_isXspaceSensorPrivacyEnabled = 43;
        static final int TRANSACTION_notePermissionRecord = 32;
        static final int TRANSACTION_noteScreenShot = 31;
        static final int TRANSACTION_noteStartActivityProcess = 11;
        static final int TRANSACTION_queryByOps = 22;
        static final int TRANSACTION_queryByUid = 20;
        static final int TRANSACTION_queryLimit = 21;
        static final int TRANSACTION_readAppFilterRole = 27;
        static final int TRANSACTION_saveAppFilterRole = 24;
        static final int TRANSACTION_setAppPermission = 8;
        static final int TRANSACTION_setAppPermissionExt = 7;
        static final int TRANSACTION_setAppPermissionExtForUserId = 49;
        static final int TRANSACTION_setAppPermissionForUserId = 46;
        static final int TRANSACTION_setBlackListApp = 10;
        static final int TRANSACTION_setMainSpacePrivacy = 42;
        static final int TRANSACTION_setOnePermission = 16;
        static final int TRANSACTION_setOnePermissionExt = 17;
        static final int TRANSACTION_setPermissionConfig = 33;
        static final int TRANSACTION_setWhiteListApp = 9;
        static final int TRANSACTION_setXspacePrivacy = 40;
        static final int TRANSACTION_shutdownVivoAppFilter = 26;
        static final int TRANSACTION_startWatching = 28;
        static final int TRANSACTION_stopWatching = 29;
        static final int TRANSACTION_systemReady = 18;

        public Stub() {
            attachInterface(this, IVivoPermissionService.DESCRIPTOR);
        }

        public static IVivoPermissionService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoPermissionService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoPermissionService)) {
                return (IVivoPermissionService) iin;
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
                    return "checkPermission";
                case 2:
                    return "isCheckingPermission";
                case 3:
                    return "getSpecifiedPermAppList";
                case 4:
                    return "getTrustedAppList";
                case 5:
                    return "getMonitorAppList";
                case 6:
                    return "getAppPermission";
                case 7:
                    return "setAppPermissionExt";
                case 8:
                    return "setAppPermission";
                case 9:
                    return "setWhiteListApp";
                case 10:
                    return "setBlackListApp";
                case 11:
                    return "noteStartActivityProcess";
                case 12:
                    return "isBuildInThirdPartApp";
                case 13:
                    return "getVPMVersion";
                case 14:
                    return "getVPMDataBaseState";
                case 15:
                    return "checkOnePermission";
                case 16:
                    return "setOnePermission";
                case 17:
                    return "setOnePermissionExt";
                case 18:
                    return "systemReady";
                case 19:
                    return "isVivoImeiPkg";
                case 20:
                    return "queryByUid";
                case 21:
                    return "queryLimit";
                case 22:
                    return "queryByOps";
                case 23:
                    return "checkAppFilter";
                case 24:
                    return "saveAppFilterRole";
                case 25:
                    return "doForClearRole";
                case 26:
                    return "shutdownVivoAppFilter";
                case 27:
                    return "readAppFilterRole";
                case 28:
                    return "startWatching";
                case 29:
                    return "stopWatching";
                case 30:
                    return "countByUid";
                case 31:
                    return "noteScreenShot";
                case 32:
                    return "notePermissionRecord";
                case 33:
                    return "setPermissionConfig";
                case 34:
                    return "isLauncherIconApp";
                case 35:
                    return "getPermissionWhiteList";
                case 36:
                    return "getPermissionConfig";
                case 37:
                    return "deleteRecord";
                case 38:
                    return "checkBlankPermission";
                case 39:
                    return "checkLANPermission";
                case 40:
                    return "setXspacePrivacy";
                case 41:
                    return "isSensorPrivacyEnabled";
                case 42:
                    return "setMainSpacePrivacy";
                case 43:
                    return "isXspaceSensorPrivacyEnabled";
                case 44:
                    return "isMainSpaceSensorPrivacyEnabled";
                case 45:
                    return "getAppPermissionForUserId";
                case 46:
                    return "setAppPermissionForUserId";
                case 47:
                    return "getTrustedAppListForUserId";
                case 48:
                    return "getMonitorAppListForUserId";
                case 49:
                    return "setAppPermissionExtForUserId";
                case 50:
                    return "enableNewBlankPermission";
                case 51:
                    return "checkCallingVivoNewBlankPermission";
                case 52:
                    return "checkNewBlankPermission";
                case 53:
                    return "isSupportNewBlankPermission";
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
                data.enforceInterface(IVivoPermissionService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoPermissionService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    IVivoPermissionCallback _arg3 = IVivoPermissionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result = checkPermission(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result2 = isCheckingPermission(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    List<VivoPermissionInfo> _result3 = getSpecifiedPermAppList(_arg03);
                    reply.writeNoException();
                    reply.writeTypedList(_result3, 1);
                    return true;
                case 4:
                    List<VivoPermissionInfo> _result4 = getTrustedAppList();
                    reply.writeNoException();
                    reply.writeTypedList(_result4, 1);
                    return true;
                case 5:
                    List<VivoPermissionInfo> _result5 = getMonitorAppList();
                    reply.writeNoException();
                    reply.writeTypedList(_result5, 1);
                    return true;
                case 6:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    VivoPermissionInfo _result6 = getAppPermission(_arg04);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    VivoPermissionInfo _arg05 = (VivoPermissionInfo) data.readTypedObject(VivoPermissionInfo.CREATOR);
                    data.enforceNoDataAvail();
                    setAppPermissionExt(_arg05);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    setAppPermission(_arg06, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg07 = data.readString();
                    boolean _arg13 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setWhiteListApp(_arg07, _arg13);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg08 = data.readString();
                    boolean _arg14 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBlackListApp(_arg08, _arg14);
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    noteStartActivityProcess(_arg09);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = isBuildInThirdPartApp(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 13:
                    int _result8 = getVPMVersion();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 14:
                    int _result9 = getVPMDataBaseState();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 15:
                    String _arg011 = data.readString();
                    String _arg15 = data.readString();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = checkOnePermission(_arg011, _arg15, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 16:
                    String _arg012 = data.readString();
                    String _arg16 = data.readString();
                    int _arg24 = data.readInt();
                    boolean _arg32 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result11 = setOnePermission(_arg012, _arg16, _arg24, _arg32);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 17:
                    String _arg013 = data.readString();
                    String _arg17 = data.readString();
                    int _arg25 = data.readInt();
                    int _arg33 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = setOnePermissionExt(_arg013, _arg17, _arg25, _arg33);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 18:
                    systemReady();
                    reply.writeNoException();
                    return true;
                case 19:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = isVivoImeiPkg(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 20:
                    int _arg015 = data.readInt();
                    String _arg18 = data.readString();
                    long _arg26 = data.readLong();
                    int _arg34 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    List<PermissionRecordInfo> _result14 = queryByUid(_arg015, _arg18, _arg26, _arg34, _arg4);
                    reply.writeNoException();
                    reply.writeTypedList(_result14, 1);
                    return true;
                case 21:
                    long _arg016 = data.readLong();
                    int _arg19 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    List<PermissionRecordInfo> _result15 = queryLimit(_arg016, _arg19, _arg27);
                    reply.writeNoException();
                    reply.writeTypedList(_result15, 1);
                    return true;
                case 22:
                    int[] _arg017 = data.createIntArray();
                    long _arg110 = data.readLong();
                    int _arg28 = data.readInt();
                    int _arg35 = data.readInt();
                    data.enforceNoDataAvail();
                    List<PermissionRecordInfo> _result16 = queryByOps(_arg017, _arg110, _arg28, _arg35);
                    reply.writeNoException();
                    reply.writeTypedList(_result16, 1);
                    return true;
                case 23:
                    int _arg018 = data.readInt();
                    String _arg111 = data.readString();
                    String _arg29 = data.readString();
                    data.enforceNoDataAvail();
                    String _result17 = checkAppFilter(_arg018, _arg111, _arg29);
                    reply.writeNoException();
                    reply.writeString(_result17);
                    return true;
                case 24:
                    int _arg019 = data.readInt();
                    String _arg112 = data.readString();
                    String _arg210 = data.readString();
                    String _arg36 = data.readString();
                    data.enforceNoDataAvail();
                    saveAppFilterRole(_arg019, _arg112, _arg210, _arg36);
                    reply.writeNoException();
                    return true;
                case 25:
                    int _arg020 = data.readInt();
                    String _arg113 = data.readString();
                    data.enforceNoDataAvail();
                    doForClearRole(_arg020, _arg113);
                    reply.writeNoException();
                    return true;
                case 26:
                    shutdownVivoAppFilter();
                    reply.writeNoException();
                    return true;
                case 27:
                    readAppFilterRole();
                    reply.writeNoException();
                    return true;
                case 28:
                    startWatching();
                    reply.writeNoException();
                    return true;
                case 29:
                    stopWatching();
                    reply.writeNoException();
                    return true;
                case 30:
                    int _arg021 = data.readInt();
                    String _arg114 = data.readString();
                    long _arg211 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result18 = countByUid(_arg021, _arg114, _arg211);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 31:
                    int _arg022 = data.readInt();
                    String _arg115 = data.readString();
                    int _arg212 = data.readInt();
                    data.enforceNoDataAvail();
                    noteScreenShot(_arg022, _arg115, _arg212);
                    reply.writeNoException();
                    return true;
                case 32:
                    int _arg023 = data.readInt();
                    String _arg116 = data.readString();
                    int _arg213 = data.readInt();
                    int _arg37 = data.readInt();
                    data.enforceNoDataAvail();
                    notePermissionRecord(_arg023, _arg116, _arg213, _arg37);
                    reply.writeNoException();
                    return true;
                case 33:
                    int _arg024 = data.readInt();
                    int _arg117 = data.readInt();
                    int _arg214 = data.readInt();
                    data.enforceNoDataAvail();
                    setPermissionConfig(_arg024, _arg117, _arg214);
                    reply.writeNoException();
                    return true;
                case 34:
                    String _arg025 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result19 = isLauncherIconApp(_arg025);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 35:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result20 = getPermissionWhiteList(_arg026);
                    reply.writeNoException();
                    reply.writeStringList(_result20);
                    return true;
                case 36:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    Map _result21 = getPermissionConfig(_arg027);
                    reply.writeNoException();
                    reply.writeMap(_result21);
                    return true;
                case 37:
                    int _arg028 = data.readInt();
                    String _arg118 = data.readString();
                    int _arg215 = data.readInt();
                    data.enforceNoDataAvail();
                    deleteRecord(_arg028, _arg118, _arg215);
                    reply.writeNoException();
                    return true;
                case 38:
                    String _arg029 = data.readString();
                    int _arg119 = data.readInt();
                    int _arg216 = data.readInt();
                    IVivoPermissionCallback _arg38 = IVivoPermissionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result22 = checkBlankPermission(_arg029, _arg119, _arg216, _arg38);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 39:
                    String _arg030 = data.readString();
                    int _arg120 = data.readInt();
                    int _arg217 = data.readInt();
                    IVivoPermissionCallback _arg39 = IVivoPermissionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result23 = checkLANPermission(_arg030, _arg120, _arg217, _arg39);
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 40:
                    String _arg031 = data.readString();
                    boolean _arg121 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setXspacePrivacy(_arg031, _arg121);
                    reply.writeNoException();
                    return true;
                case 41:
                    int _arg032 = data.readInt();
                    String _arg122 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result24 = isSensorPrivacyEnabled(_arg032, _arg122);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 42:
                    String _arg033 = data.readString();
                    boolean _arg123 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMainSpacePrivacy(_arg033, _arg123);
                    reply.writeNoException();
                    return true;
                case 43:
                    String _arg034 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result25 = isXspaceSensorPrivacyEnabled(_arg034);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 44:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result26 = isMainSpaceSensorPrivacyEnabled(_arg035);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 45:
                    String _arg036 = data.readString();
                    int _arg124 = data.readInt();
                    data.enforceNoDataAvail();
                    VivoPermissionInfo _result27 = getAppPermissionForUserId(_arg036, _arg124);
                    reply.writeNoException();
                    reply.writeTypedObject(_result27, 1);
                    return true;
                case 46:
                    String _arg037 = data.readString();
                    int _arg125 = data.readInt();
                    int _arg218 = data.readInt();
                    int _arg310 = data.readInt();
                    data.enforceNoDataAvail();
                    setAppPermissionForUserId(_arg037, _arg125, _arg218, _arg310);
                    reply.writeNoException();
                    return true;
                case 47:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    List<VivoPermissionInfo> _result28 = getTrustedAppListForUserId(_arg038);
                    reply.writeNoException();
                    reply.writeTypedList(_result28, 1);
                    return true;
                case 48:
                    int _arg039 = data.readInt();
                    data.enforceNoDataAvail();
                    List<VivoPermissionInfo> _result29 = getMonitorAppListForUserId(_arg039);
                    reply.writeNoException();
                    reply.writeTypedList(_result29, 1);
                    return true;
                case 49:
                    VivoPermissionInfo _arg040 = (VivoPermissionInfo) data.readTypedObject(VivoPermissionInfo.CREATOR);
                    int _arg126 = data.readInt();
                    data.enforceNoDataAvail();
                    setAppPermissionExtForUserId(_arg040, _arg126);
                    reply.writeNoException();
                    return true;
                case 50:
                    String _arg041 = data.readString();
                    String _arg127 = data.readString();
                    boolean _arg219 = data.readBoolean();
                    int _arg311 = data.readInt();
                    data.enforceNoDataAvail();
                    enableNewBlankPermission(_arg041, _arg127, _arg219, _arg311);
                    reply.writeNoException();
                    return true;
                case 51:
                    String _arg042 = data.readString();
                    int _arg128 = data.readInt();
                    int _arg220 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result30 = checkCallingVivoNewBlankPermission(_arg042, _arg128, _arg220);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 52:
                    String _arg043 = data.readString();
                    String _arg129 = data.readString();
                    int _arg221 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result31 = checkNewBlankPermission(_arg043, _arg129, _arg221);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 53:
                    boolean _result32 = isSupportNewBlankPermission();
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoPermissionService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoPermissionService.DESCRIPTOR;
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int checkPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isCheckingPermission(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(pid);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<VivoPermissionInfo> getSpecifiedPermAppList(int vpTypeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(vpTypeId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    List<VivoPermissionInfo> _result = _reply.createTypedArrayList(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<VivoPermissionInfo> getTrustedAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<VivoPermissionInfo> _result = _reply.createTypedArrayList(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<VivoPermissionInfo> getMonitorAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<VivoPermissionInfo> _result = _reply.createTypedArrayList(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public VivoPermissionInfo getAppPermission(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    VivoPermissionInfo _result = (VivoPermissionInfo) _reply.readTypedObject(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setAppPermissionExt(VivoPermissionInfo vpi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeTypedObject(vpi, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setAppPermission(String packageName, int vpTypeId, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(vpTypeId);
                    _data.writeInt(result);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setWhiteListApp(String packageName, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setBlackListApp(String packageName, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void noteStartActivityProcess(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isBuildInThirdPartApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int getVPMVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int getVPMDataBaseState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int checkOnePermission(String packageName, String perm, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(perm);
                    _data.writeInt(uid);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean setOnePermission(String packageName, String perm, int uid, boolean granted) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(perm);
                    _data.writeInt(uid);
                    _data.writeBoolean(granted);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean setOnePermissionExt(String packageName, String perm, int uid, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(perm);
                    _data.writeInt(uid);
                    _data.writeInt(result);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void systemReady() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isVivoImeiPkg(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<PermissionRecordInfo> queryByUid(int uid, String pkgName, long startTime, int limit, int offset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(pkgName);
                    _data.writeLong(startTime);
                    _data.writeInt(limit);
                    _data.writeInt(offset);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    List<PermissionRecordInfo> _result = _reply.createTypedArrayList(PermissionRecordInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<PermissionRecordInfo> queryLimit(long startTime, int limit, int offset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeLong(startTime);
                    _data.writeInt(limit);
                    _data.writeInt(offset);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    List<PermissionRecordInfo> _result = _reply.createTypedArrayList(PermissionRecordInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<PermissionRecordInfo> queryByOps(int[] ops, long startTime, int limit, int offset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeIntArray(ops);
                    _data.writeLong(startTime);
                    _data.writeInt(limit);
                    _data.writeInt(offset);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    List<PermissionRecordInfo> _result = _reply.createTypedArrayList(PermissionRecordInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public String checkAppFilter(int userId, String sourceApp, String toApp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(sourceApp);
                    _data.writeString(toApp);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void saveAppFilterRole(int userId, String sourceApp, String toApp, String role) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(sourceApp);
                    _data.writeString(toApp);
                    _data.writeString(role);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void doForClearRole(int userId, String sourceApp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(sourceApp);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void shutdownVivoAppFilter() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void readAppFilterRole() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void startWatching() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void stopWatching() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int countByUid(int uid, String pkgName, long startTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(pkgName);
                    _data.writeLong(startTime);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void noteScreenShot(int uid, String packageName, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeInt(result);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void notePermissionRecord(int uid, String packageName, int result, int code) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeInt(result);
                    _data.writeInt(code);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setPermissionConfig(int op, int result, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(op);
                    _data.writeInt(result);
                    _data.writeInt(userId);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isLauncherIconApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<String> getPermissionWhiteList(int vpTypeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(vpTypeId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public Map getPermissionConfig(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void deleteRecord(int op, String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(op);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int checkBlankPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int checkLANPermission(String permission, int pid, int uid, IVivoPermissionCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setXspacePrivacy(String func, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(func);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isSensorPrivacyEnabled(int uid, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setMainSpacePrivacy(String func, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(func);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isXspaceSensorPrivacyEnabled(String func) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(func);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isMainSpaceSensorPrivacyEnabled(String func) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(func);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public VivoPermissionInfo getAppPermissionForUserId(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    VivoPermissionInfo _result = (VivoPermissionInfo) _reply.readTypedObject(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setAppPermissionForUserId(String packageName, int vpTypeId, int result, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(vpTypeId);
                    _data.writeInt(result);
                    _data.writeInt(userId);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<VivoPermissionInfo> getTrustedAppListForUserId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    List<VivoPermissionInfo> _result = _reply.createTypedArrayList(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public List<VivoPermissionInfo> getMonitorAppListForUserId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    List<VivoPermissionInfo> _result = _reply.createTypedArrayList(VivoPermissionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void setAppPermissionExtForUserId(VivoPermissionInfo vpi, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeTypedObject(vpi, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public void enableNewBlankPermission(String packageName, String permission, boolean result, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(permission);
                    _data.writeBoolean(result);
                    _data.writeInt(userId);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public int checkCallingVivoNewBlankPermission(String permission, int pid, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeInt(pid);
                    _data.writeInt(uid);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean checkNewBlankPermission(String permission, String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    _data.writeString(permission);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.security.IVivoPermissionService
            public boolean isSupportNewBlankPermission() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoPermissionService.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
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
            return 52;
        }
    }
}
