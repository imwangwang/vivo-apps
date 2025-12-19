package vivo.app.backup;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;
import vivo.app.backup.IPackageBackupRestoreObserver;

/* loaded from: classes5.dex */
public interface IVivoBackupManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.backup.IVivoBackupManager";

    void addBackupCompleteSize(long j, int i) throws RemoteException;

    boolean backupPackage(String str, ParcelFileDescriptor parcelFileDescriptor, IPackageBackupRestoreObserver iPackageBackupRestoreObserver, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) throws RemoteException;

    boolean backupPackageByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver) throws RemoteException;

    boolean backupPackageByZipExpandExternal(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver) throws RemoteException;

    boolean checkSupportFeature(int i) throws RemoteException;

    boolean enableDualPackage(String str) throws RemoteException;

    List<String> getAndroidDataExcludeDirByPackage(String str) throws RemoteException;

    List<String> getAndroidDataRestoreIgnoreDirByPackage(String str) throws RemoteException;

    List<String> getDataDataExcludeDirByPackage(String str) throws RemoteException;

    List<String> getDataDataRestoreIgnoreDirByPackage(String str) throws RemoteException;

    boolean getDirFullBackupEnable() throws RemoteException;

    boolean getDirFullBackupEnableByPackage(String str) throws RemoteException;

    int getDualUserId() throws RemoteException;

    int getFdByPkg(String str) throws RemoteException;

    int getFdByToken(int i) throws RemoteException;

    int getFileFilterFlag() throws RemoteException;

    String[] getRestoreCmdList(int i) throws RemoteException;

    int getSingleUserType(String str) throws RemoteException;

    boolean isAndroidDataFileFilterEnable() throws RemoteException;

    boolean isDataDataFileFilterEnable() throws RemoteException;

    boolean isDualPackageEnabled(String str) throws RemoteException;

    boolean isDualUserByPkg(String str) throws RemoteException;

    boolean isPackageDataCleared(String str) throws RemoteException;

    boolean isParallelBackupEnabled() throws RemoteException;

    boolean isRestoreSkipWaitSp() throws RemoteException;

    boolean isRunningFromVivoBackup(int i) throws RemoteException;

    void onAgentBackupZipComplete(int i, long j) throws RemoteException;

    void onAgentRestoreZipComplete(int i, long j) throws RemoteException;

    void onError(int i, int i2) throws RemoteException;

    void postRestoreCompleteSize(long j, int i) throws RemoteException;

    void putFdByToken(int i, int i2) throws RemoteException;

    void removeToken(int i) throws RemoteException;

    boolean restoreBackupFile(String str, ParcelFileDescriptor parcelFileDescriptor, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver) throws RemoteException;

    boolean restoreNoClearByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver, List<String> list, List<String> list2, int i) throws RemoteException;

    boolean restorePackageByZip(String str, ParcelFileDescriptor parcelFileDescriptor, boolean z, String[] strArr, IPackageBackupRestoreObserver iPackageBackupRestoreObserver) throws RemoteException;

    void setDirFullBackupEnable(boolean z) throws RemoteException;

    void setDirFullBackupEnableByPackage(String str, boolean z) throws RemoteException;

    void setDualUserByPkg(String str, boolean z) throws RemoteException;

    boolean setFileFilterFlag(int i) throws RemoteException;

    boolean setPackageDataCleared(String str) throws RemoteException;

    boolean setParallelBackupEnable(boolean z) throws RemoteException;

    boolean setRestoreSkipWaitSp(boolean z) throws RemoteException;

    boolean setSingleUserType(String str, int i) throws RemoteException;

    void setVivoBackupDir(Map map) throws RemoteException;

    void setVivoBackupDirByPackage(String str, Map map) throws RemoteException;

    void setVivoRestoreDir(Map map) throws RemoteException;

    void setVivoRestoreDirByPackage(String str, Map map) throws RemoteException;

    boolean startConfirmationUi(int i, String str, int i2) throws RemoteException;

    public static class Default implements IVivoBackupManager {
        @Override // vivo.app.backup.IVivoBackupManager
        public boolean checkSupportFeature(int feature) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean backupPackage(String pkgName, ParcelFileDescriptor fd, IPackageBackupRestoreObserver observer, boolean includeApks, boolean includeObbs, boolean includeShared, boolean doWidgets, boolean doAllApps, boolean includeSystem, boolean compress, boolean doKeyValue) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean restoreBackupFile(String pkgName, ParcelFileDescriptor fd, String[] cmdList, IPackageBackupRestoreObserver observer) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean backupPackageByZip(String pkgName, ParcelFileDescriptor writeFile, boolean enableDual, String[] dirs, IPackageBackupRestoreObserver observer) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean restorePackageByZip(String pkgName, ParcelFileDescriptor readFile, boolean enableDual, String[] cmdList, IPackageBackupRestoreObserver observer) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public int getSingleUserType(String pkg) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean setSingleUserType(String pkg, int type) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void onAgentBackupZipComplete(int token, long result) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void onAgentRestoreZipComplete(int token, long result) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isRunningFromVivoBackup(int fd) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isDualPackageEnabled(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean enableDualPackage(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public int getDualUserId() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean startConfirmationUi(int token, String action, int fd) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void addBackupCompleteSize(long size, int fd) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void postRestoreCompleteSize(long size, int fd) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public String[] getRestoreCmdList(int fd) throws RemoteException {
            return null;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void onError(int error, int fd) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void putFdByToken(int token, int fd) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public int getFdByToken(int token) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void removeToken(int token) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public int getFdByPkg(String pkg) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setDualUserByPkg(String pkg, boolean isDualUser) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isDualUserByPkg(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean restoreNoClearByZip(String pkgName, ParcelFileDescriptor readFile, boolean enableDual, String[] cmdList, IPackageBackupRestoreObserver observer, List<String> oldPath, List<String> newPath, int bufferSize) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean backupPackageByZipExpandExternal(String pkgName, ParcelFileDescriptor writeFile, boolean isExternal, String[] dirs, IPackageBackupRestoreObserver observer) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setDirFullBackupEnable(boolean isEnabled) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setDirFullBackupEnableByPackage(String pkgName, boolean isEnabled) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean getDirFullBackupEnable() throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean getDirFullBackupEnableByPackage(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setVivoBackupDir(Map customizeBackupDirMap) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setVivoBackupDirByPackage(String pkgName, Map customizeBackupDirMap) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setVivoRestoreDir(Map customizeRestoreDirMap) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public void setVivoRestoreDirByPackage(String pkgName, Map customizeRestoreDirMap) throws RemoteException {
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public List<String> getDataDataExcludeDirByPackage(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public List<String> getAndroidDataExcludeDirByPackage(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public List<String> getDataDataRestoreIgnoreDirByPackage(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public List<String> getAndroidDataRestoreIgnoreDirByPackage(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean setRestoreSkipWaitSp(boolean b) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isRestoreSkipWaitSp() throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean setPackageDataCleared(String pkgName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isPackageDataCleared(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean setParallelBackupEnable(boolean enable) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isParallelBackupEnabled() throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean setFileFilterFlag(int flag) throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public int getFileFilterFlag() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isDataDataFileFilterEnable() throws RemoteException {
            return false;
        }

        @Override // vivo.app.backup.IVivoBackupManager
        public boolean isAndroidDataFileFilterEnable() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoBackupManager {
        static final int TRANSACTION_addBackupCompleteSize = 15;
        static final int TRANSACTION_backupPackage = 2;
        static final int TRANSACTION_backupPackageByZip = 4;
        static final int TRANSACTION_backupPackageByZipExpandExternal = 26;
        static final int TRANSACTION_checkSupportFeature = 1;
        static final int TRANSACTION_enableDualPackage = 12;
        static final int TRANSACTION_getAndroidDataExcludeDirByPackage = 36;
        static final int TRANSACTION_getAndroidDataRestoreIgnoreDirByPackage = 38;
        static final int TRANSACTION_getDataDataExcludeDirByPackage = 35;
        static final int TRANSACTION_getDataDataRestoreIgnoreDirByPackage = 37;
        static final int TRANSACTION_getDirFullBackupEnable = 29;
        static final int TRANSACTION_getDirFullBackupEnableByPackage = 30;
        static final int TRANSACTION_getDualUserId = 13;
        static final int TRANSACTION_getFdByPkg = 22;
        static final int TRANSACTION_getFdByToken = 20;
        static final int TRANSACTION_getFileFilterFlag = 46;
        static final int TRANSACTION_getRestoreCmdList = 17;
        static final int TRANSACTION_getSingleUserType = 6;
        static final int TRANSACTION_isAndroidDataFileFilterEnable = 48;
        static final int TRANSACTION_isDataDataFileFilterEnable = 47;
        static final int TRANSACTION_isDualPackageEnabled = 11;
        static final int TRANSACTION_isDualUserByPkg = 24;
        static final int TRANSACTION_isPackageDataCleared = 42;
        static final int TRANSACTION_isParallelBackupEnabled = 44;
        static final int TRANSACTION_isRestoreSkipWaitSp = 40;
        static final int TRANSACTION_isRunningFromVivoBackup = 10;
        static final int TRANSACTION_onAgentBackupZipComplete = 8;
        static final int TRANSACTION_onAgentRestoreZipComplete = 9;
        static final int TRANSACTION_onError = 18;
        static final int TRANSACTION_postRestoreCompleteSize = 16;
        static final int TRANSACTION_putFdByToken = 19;
        static final int TRANSACTION_removeToken = 21;
        static final int TRANSACTION_restoreBackupFile = 3;
        static final int TRANSACTION_restoreNoClearByZip = 25;
        static final int TRANSACTION_restorePackageByZip = 5;
        static final int TRANSACTION_setDirFullBackupEnable = 27;
        static final int TRANSACTION_setDirFullBackupEnableByPackage = 28;
        static final int TRANSACTION_setDualUserByPkg = 23;
        static final int TRANSACTION_setFileFilterFlag = 45;
        static final int TRANSACTION_setPackageDataCleared = 41;
        static final int TRANSACTION_setParallelBackupEnable = 43;
        static final int TRANSACTION_setRestoreSkipWaitSp = 39;
        static final int TRANSACTION_setSingleUserType = 7;
        static final int TRANSACTION_setVivoBackupDir = 31;
        static final int TRANSACTION_setVivoBackupDirByPackage = 32;
        static final int TRANSACTION_setVivoRestoreDir = 33;
        static final int TRANSACTION_setVivoRestoreDirByPackage = 34;
        static final int TRANSACTION_startConfirmationUi = 14;

        public Stub() {
            attachInterface(this, IVivoBackupManager.DESCRIPTOR);
        }

        public static IVivoBackupManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoBackupManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoBackupManager)) {
                return (IVivoBackupManager) iin;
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
                    return "checkSupportFeature";
                case 2:
                    return "backupPackage";
                case 3:
                    return "restoreBackupFile";
                case 4:
                    return "backupPackageByZip";
                case 5:
                    return "restorePackageByZip";
                case 6:
                    return "getSingleUserType";
                case 7:
                    return "setSingleUserType";
                case 8:
                    return "onAgentBackupZipComplete";
                case 9:
                    return "onAgentRestoreZipComplete";
                case 10:
                    return "isRunningFromVivoBackup";
                case 11:
                    return "isDualPackageEnabled";
                case 12:
                    return "enableDualPackage";
                case 13:
                    return "getDualUserId";
                case 14:
                    return "startConfirmationUi";
                case 15:
                    return "addBackupCompleteSize";
                case 16:
                    return "postRestoreCompleteSize";
                case 17:
                    return "getRestoreCmdList";
                case 18:
                    return "onError";
                case 19:
                    return "putFdByToken";
                case 20:
                    return "getFdByToken";
                case 21:
                    return "removeToken";
                case 22:
                    return "getFdByPkg";
                case 23:
                    return "setDualUserByPkg";
                case 24:
                    return "isDualUserByPkg";
                case 25:
                    return "restoreNoClearByZip";
                case 26:
                    return "backupPackageByZipExpandExternal";
                case 27:
                    return "setDirFullBackupEnable";
                case 28:
                    return "setDirFullBackupEnableByPackage";
                case 29:
                    return "getDirFullBackupEnable";
                case 30:
                    return "getDirFullBackupEnableByPackage";
                case 31:
                    return "setVivoBackupDir";
                case 32:
                    return "setVivoBackupDirByPackage";
                case 33:
                    return "setVivoRestoreDir";
                case 34:
                    return "setVivoRestoreDirByPackage";
                case 35:
                    return "getDataDataExcludeDirByPackage";
                case 36:
                    return "getAndroidDataExcludeDirByPackage";
                case 37:
                    return "getDataDataRestoreIgnoreDirByPackage";
                case 38:
                    return "getAndroidDataRestoreIgnoreDirByPackage";
                case 39:
                    return "setRestoreSkipWaitSp";
                case 40:
                    return "isRestoreSkipWaitSp";
                case 41:
                    return "setPackageDataCleared";
                case 42:
                    return "isPackageDataCleared";
                case 43:
                    return "setParallelBackupEnable";
                case 44:
                    return "isParallelBackupEnabled";
                case 45:
                    return "setFileFilterFlag";
                case 46:
                    return "getFileFilterFlag";
                case 47:
                    return "isDataDataFileFilterEnable";
                case 48:
                    return "isAndroidDataFileFilterEnable";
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
                data.enforceInterface(IVivoBackupManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoBackupManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = checkSupportFeature(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    ParcelFileDescriptor _arg1 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    IPackageBackupRestoreObserver _arg2 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    boolean _arg3 = data.readBoolean();
                    boolean _arg4 = data.readBoolean();
                    boolean _arg5 = data.readBoolean();
                    boolean _arg6 = data.readBoolean();
                    boolean _arg7 = data.readBoolean();
                    boolean _arg8 = data.readBoolean();
                    boolean _arg9 = data.readBoolean();
                    boolean _arg10 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result2 = backupPackage(_arg02, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    ParcelFileDescriptor _arg12 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    String[] _arg22 = data.createStringArray();
                    IPackageBackupRestoreObserver _arg32 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result3 = restoreBackupFile(_arg03, _arg12, _arg22, _arg32);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    ParcelFileDescriptor _arg13 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    boolean _arg23 = data.readBoolean();
                    String[] _arg33 = data.createStringArray();
                    IPackageBackupRestoreObserver _arg42 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result4 = backupPackageByZip(_arg04, _arg13, _arg23, _arg33, _arg42);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    ParcelFileDescriptor _arg14 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    boolean _arg24 = data.readBoolean();
                    String[] _arg34 = data.createStringArray();
                    IPackageBackupRestoreObserver _arg43 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result5 = restorePackageByZip(_arg05, _arg14, _arg24, _arg34, _arg43);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    int _result6 = getSingleUserType(_arg06);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = setSingleUserType(_arg07, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    long _arg16 = data.readLong();
                    data.enforceNoDataAvail();
                    onAgentBackupZipComplete(_arg08, _arg16);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    long _arg17 = data.readLong();
                    data.enforceNoDataAvail();
                    onAgentRestoreZipComplete(_arg09, _arg17);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = isRunningFromVivoBackup(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 11:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = isDualPackageEnabled(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 12:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result10 = enableDualPackage(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 13:
                    int _result11 = getDualUserId();
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 14:
                    int _arg013 = data.readInt();
                    String _arg18 = data.readString();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = startConfirmationUi(_arg013, _arg18, _arg25);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 15:
                    long _arg014 = data.readLong();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    addBackupCompleteSize(_arg014, _arg19);
                    reply.writeNoException();
                    return true;
                case 16:
                    long _arg015 = data.readLong();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    postRestoreCompleteSize(_arg015, _arg110);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    String[] _result13 = getRestoreCmdList(_arg016);
                    reply.writeNoException();
                    reply.writeStringArray(_result13);
                    return true;
                case 18:
                    int _arg017 = data.readInt();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    onError(_arg017, _arg111);
                    reply.writeNoException();
                    return true;
                case 19:
                    int _arg018 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    putFdByToken(_arg018, _arg112);
                    reply.writeNoException();
                    return true;
                case 20:
                    int _arg019 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = getFdByToken(_arg019);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 21:
                    int _arg020 = data.readInt();
                    data.enforceNoDataAvail();
                    removeToken(_arg020);
                    reply.writeNoException();
                    return true;
                case 22:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    int _result15 = getFdByPkg(_arg021);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 23:
                    String _arg022 = data.readString();
                    boolean _arg113 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDualUserByPkg(_arg022, _arg113);
                    reply.writeNoException();
                    return true;
                case 24:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result16 = isDualUserByPkg(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 25:
                    String _arg024 = data.readString();
                    ParcelFileDescriptor _arg114 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    boolean _arg26 = data.readBoolean();
                    String[] _arg35 = data.createStringArray();
                    IPackageBackupRestoreObserver _arg44 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    List<String> _arg52 = data.createStringArrayList();
                    List<String> _arg62 = data.createStringArrayList();
                    int _arg72 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result17 = restoreNoClearByZip(_arg024, _arg114, _arg26, _arg35, _arg44, _arg52, _arg62, _arg72);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 26:
                    String _arg025 = data.readString();
                    ParcelFileDescriptor _arg115 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    boolean _arg27 = data.readBoolean();
                    String[] _arg36 = data.createStringArray();
                    IPackageBackupRestoreObserver _arg45 = IPackageBackupRestoreObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result18 = backupPackageByZipExpandExternal(_arg025, _arg115, _arg27, _arg36, _arg45);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 27:
                    boolean _arg026 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDirFullBackupEnable(_arg026);
                    reply.writeNoException();
                    return true;
                case 28:
                    String _arg027 = data.readString();
                    boolean _arg116 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDirFullBackupEnableByPackage(_arg027, _arg116);
                    reply.writeNoException();
                    return true;
                case 29:
                    boolean _result19 = getDirFullBackupEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 30:
                    String _arg028 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result20 = getDirFullBackupEnableByPackage(_arg028);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 31:
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg029 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    setVivoBackupDir(_arg029);
                    reply.writeNoException();
                    return true;
                case 32:
                    String _arg030 = data.readString();
                    ClassLoader cl2 = getClass().getClassLoader();
                    Map _arg117 = data.readHashMap(cl2);
                    data.enforceNoDataAvail();
                    setVivoBackupDirByPackage(_arg030, _arg117);
                    reply.writeNoException();
                    return true;
                case 33:
                    ClassLoader cl3 = getClass().getClassLoader();
                    Map _arg031 = data.readHashMap(cl3);
                    data.enforceNoDataAvail();
                    setVivoRestoreDir(_arg031);
                    reply.writeNoException();
                    return true;
                case 34:
                    String _arg032 = data.readString();
                    ClassLoader cl4 = getClass().getClassLoader();
                    Map _arg118 = data.readHashMap(cl4);
                    data.enforceNoDataAvail();
                    setVivoRestoreDirByPackage(_arg032, _arg118);
                    reply.writeNoException();
                    return true;
                case 35:
                    String _arg033 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result21 = getDataDataExcludeDirByPackage(_arg033);
                    reply.writeNoException();
                    reply.writeStringList(_result21);
                    return true;
                case 36:
                    String _arg034 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result22 = getAndroidDataExcludeDirByPackage(_arg034);
                    reply.writeNoException();
                    reply.writeStringList(_result22);
                    return true;
                case 37:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result23 = getDataDataRestoreIgnoreDirByPackage(_arg035);
                    reply.writeNoException();
                    reply.writeStringList(_result23);
                    return true;
                case 38:
                    String _arg036 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result24 = getAndroidDataRestoreIgnoreDirByPackage(_arg036);
                    reply.writeNoException();
                    reply.writeStringList(_result24);
                    return true;
                case 39:
                    boolean _arg037 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result25 = setRestoreSkipWaitSp(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 40:
                    boolean _result26 = isRestoreSkipWaitSp();
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 41:
                    String _arg038 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result27 = setPackageDataCleared(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 42:
                    String _arg039 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result28 = isPackageDataCleared(_arg039);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 43:
                    boolean _arg040 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result29 = setParallelBackupEnable(_arg040);
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 44:
                    boolean _result30 = isParallelBackupEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 45:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result31 = setFileFilterFlag(_arg041);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 46:
                    int _result32 = getFileFilterFlag();
                    reply.writeNoException();
                    reply.writeInt(_result32);
                    return true;
                case 47:
                    boolean _result33 = isDataDataFileFilterEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 48:
                    boolean _result34 = isAndroidDataFileFilterEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoBackupManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoBackupManager.DESCRIPTOR;
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean checkSupportFeature(int feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(feature);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean backupPackage(String pkgName, ParcelFileDescriptor fd, IPackageBackupRestoreObserver observer, boolean includeApks, boolean includeObbs, boolean includeShared, boolean doWidgets, boolean doAllApps, boolean includeSystem, boolean compress, boolean doKeyValue) throws Throwable {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeTypedObject(fd, 0);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeStrongInterface(observer);
                } catch (Throwable th3) {
                    th = th3;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeBoolean(includeApks);
                    try {
                        _data.writeBoolean(includeObbs);
                    } catch (Throwable th4) {
                        th = th4;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeBoolean(includeShared);
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeBoolean(doWidgets);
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
                try {
                    _data.writeBoolean(doAllApps);
                    try {
                        _data.writeBoolean(includeSystem);
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeBoolean(compress);
                        try {
                            _data.writeBoolean(doKeyValue);
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        this.mRemote.transact(2, _data, _reply, 0);
                        _reply.readException();
                        boolean _result = _reply.readBoolean();
                        _reply.recycle();
                        _data.recycle();
                        return _result;
                    } catch (Throwable th11) {
                        th = th11;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean restoreBackupFile(String pkgName, ParcelFileDescriptor fd, String[] cmdList, IPackageBackupRestoreObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(fd, 0);
                    _data.writeStringArray(cmdList);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean backupPackageByZip(String pkgName, ParcelFileDescriptor writeFile, boolean enableDual, String[] dirs, IPackageBackupRestoreObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(writeFile, 0);
                    _data.writeBoolean(enableDual);
                    _data.writeStringArray(dirs);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean restorePackageByZip(String pkgName, ParcelFileDescriptor readFile, boolean enableDual, String[] cmdList, IPackageBackupRestoreObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(readFile, 0);
                    _data.writeBoolean(enableDual);
                    _data.writeStringArray(cmdList);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public int getSingleUserType(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean setSingleUserType(String pkg, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(type);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void onAgentBackupZipComplete(int token, long result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    _data.writeLong(result);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void onAgentRestoreZipComplete(int token, long result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    _data.writeLong(result);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isRunningFromVivoBackup(int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(fd);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isDualPackageEnabled(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean enableDualPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public int getDualUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean startConfirmationUi(int token, String action, int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    _data.writeString(action);
                    _data.writeInt(fd);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void addBackupCompleteSize(long size, int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeLong(size);
                    _data.writeInt(fd);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void postRestoreCompleteSize(long size, int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeLong(size);
                    _data.writeInt(fd);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public String[] getRestoreCmdList(int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(fd);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void onError(int error, int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(error);
                    _data.writeInt(fd);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void putFdByToken(int token, int fd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    _data.writeInt(fd);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public int getFdByToken(int token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void removeToken(int token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(token);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public int getFdByPkg(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setDualUserByPkg(String pkg, boolean isDualUser) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeBoolean(isDualUser);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isDualUserByPkg(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean restoreNoClearByZip(String pkgName, ParcelFileDescriptor readFile, boolean enableDual, String[] cmdList, IPackageBackupRestoreObserver observer, List<String> oldPath, List<String> newPath, int bufferSize) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(readFile, 0);
                    _data.writeBoolean(enableDual);
                    _data.writeStringArray(cmdList);
                    _data.writeStrongInterface(observer);
                    _data.writeStringList(oldPath);
                    _data.writeStringList(newPath);
                    _data.writeInt(bufferSize);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean backupPackageByZipExpandExternal(String pkgName, ParcelFileDescriptor writeFile, boolean isExternal, String[] dirs, IPackageBackupRestoreObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(writeFile, 0);
                    _data.writeBoolean(isExternal);
                    _data.writeStringArray(dirs);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setDirFullBackupEnable(boolean isEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeBoolean(isEnabled);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setDirFullBackupEnableByPackage(String pkgName, boolean isEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeBoolean(isEnabled);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean getDirFullBackupEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean getDirFullBackupEnableByPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setVivoBackupDir(Map customizeBackupDirMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeMap(customizeBackupDirMap);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setVivoBackupDirByPackage(String pkgName, Map customizeBackupDirMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeMap(customizeBackupDirMap);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setVivoRestoreDir(Map customizeRestoreDirMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeMap(customizeRestoreDirMap);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public void setVivoRestoreDirByPackage(String pkgName, Map customizeRestoreDirMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeMap(customizeRestoreDirMap);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public List<String> getDataDataExcludeDirByPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public List<String> getAndroidDataExcludeDirByPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public List<String> getDataDataRestoreIgnoreDirByPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public List<String> getAndroidDataRestoreIgnoreDirByPackage(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean setRestoreSkipWaitSp(boolean b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeBoolean(b);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isRestoreSkipWaitSp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean setPackageDataCleared(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isPackageDataCleared(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean setParallelBackupEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isParallelBackupEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean setFileFilterFlag(int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    _data.writeInt(flag);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public int getFileFilterFlag() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isDataDataFileFilterEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.backup.IVivoBackupManager
            public boolean isAndroidDataFileFilterEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBackupManager.DESCRIPTOR);
                    this.mRemote.transact(48, _data, _reply, 0);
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
            return 47;
        }
    }
}
