package com.vivo.services.security.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.vivo.services.security.client.VivoPermissionType;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class VivoPermissionInfo implements Parcelable {
    public static final int BLANK = 7;
    public static final Parcelable.Creator<VivoPermissionInfo> CREATOR = new Parcelable.Creator<VivoPermissionInfo>() { // from class: com.vivo.services.security.client.VivoPermissionInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public VivoPermissionInfo createFromParcel(Parcel in) {
            VivoPermissionInfo config = new VivoPermissionInfo(in.readString());
            config.mIsWhiteListApp = in.readInt() != 0;
            config.mIsBlackListApp = in.readInt() != 0;
            in.readIntArray(config.mPermissionResults);
            in.readIntArray(config.mPermissionBackup);
            config.mIsConfigured = in.readInt() != 0;
            return config;
        }

        @Override // android.os.Parcelable.Creator
        public VivoPermissionInfo[] newArray(int size) {
            return new VivoPermissionInfo[size];
        }
    };
    public static final int DENIED = 2;
    public static final int DENIED_DIALOG_FLAG = 3840;
    public static final int DENIED_DIALOG_MAXVALUE = 1024;
    public static final int DENIED_DIALOG_MODE_COUNTDOWN_CHOOSE = 768;
    public static final int DENIED_DIALOG_MODE_NO_COUNTDOWN_CHOOSE = 512;
    public static final int DENIED_DIALOG_MODE_NO_COUNTDOWN_SETTING = 256;
    public static final int DENIED_IMEI_TIPS_ONE_FLAG = 61440;
    public static final int DENIED_IMEI_TIPS_ONE_FLAG_BASE = 4096;
    public static final int DENIED_IMEI_TIPS_TWO_FLAG = 983040;
    public static final int DENIED_IMEI_TIPS_TWO_FLAG_BASE = 65536;
    public static final int DENIED_MODE_FLAG = 240;
    public static final int DENIED_MODE_MAXVALUE = 96;
    public static final int DENIED_MODE_NOT_SHOW = 16;
    public static final int DENIED_MODE_SHOWDIALOG_EVERY_TIME = 64;
    public static final int DENIED_MODE_SHOWDIALOG_ONE_TIME = 48;
    public static final int DENIED_MODE_SHOWDIALOG_ONE_TIMES_USED = 80;
    public static final int DENIED_MODE_SHOWDIALOG_ZERO_TIME = 32;
    public static final int GRANTED = 1;
    public static final int GRANTED_FG = 5;
    public static final int GRANTED_ONE_TIME = 6;
    public static final int INITIAL = 4;
    public static final int MAX_VALUE = 9;
    public static final int NEW_BLANK_FLAG = 3145728;
    public static final int NEW_BLANK_FLAG_RETURN_BLANK_PERMISSION = 1048576;
    public static final int NEW_BLANK_FLAG_RETURN_REAL_PERMISSION = 2097152;
    public static final int OPTION_MODE_FLAG = 251658240;
    public static final int PERMISSION_FLAG = 15;
    public static final int SHOW_DENIED_OPTION = 33554432;
    public static final int SHOW_WARNING_OPTION = 16777216;
    public static final int TEMPORARY_DENIED = 8;
    public static final int UNKNOWN = 0;
    public static final int WARNING = 3;
    private String mPackageName;
    private int[] mPermissionBackup;
    private int[] mPermissionResults;
    private boolean mIsWhiteListApp = false;
    private boolean mIsBlackListApp = false;
    private boolean mIsConfigured = false;
    private HashMap<Integer, Boolean> mOnePermissionMap = new HashMap<>();
    private HashMap<Integer, Boolean> mFirstPermissionMap = new HashMap<>();

    public VivoPermissionInfo(String packageName) {
        this.mPackageName = null;
        this.mPermissionResults = null;
        this.mPermissionBackup = null;
        this.mPackageName = packageName;
        this.mPermissionResults = new int[51];
        this.mPermissionBackup = new int[51];
        for (int index = 0; index < 51; index++) {
            this.mPermissionResults[index] = 0;
            this.mPermissionBackup[index] = 0;
        }
    }

    public String toString() {
        StringBuffer buf = new StringBuffer();
        buf.append("" + this.mPackageName + " {");
        for (int index = 0; index < 51; index++) {
            if (VivoPermissionType.getVPType(index).getVPCategory() != VivoPermissionType.VivoPermissionCategory.OTHERS) {
                buf.append(VivoPermissionType.getVPType(index) + " = " + this.mPermissionResults[index]);
                buf.append(" ,");
            }
        }
        buf.append("}");
        return buf.toString();
    }

    public void copyFrom(VivoPermissionInfo newVpi) {
        if (!this.mPackageName.equals(newVpi.getPackageName())) {
            return;
        }
        this.mIsWhiteListApp = newVpi.isWhiteListApp();
        this.mIsBlackListApp = newVpi.isBlackListApp();
        this.mIsConfigured = newVpi.isConfigured();
        for (int index = 0; index < 51; index++) {
            this.mPermissionResults[index] = newVpi.getAllPermission(index);
            this.mPermissionBackup[index] = newVpi.getAllPermissionBackup(index);
        }
    }

    public void updateFrom(VivoPermissionInfo oldVpi) {
        if (!this.mPackageName.equals(oldVpi.getPackageName())) {
            return;
        }
        boolean isCopyBlackWhiteList = true;
        for (int index = 0; index < 51; index++) {
            if (oldVpi.getPermissionResult(index) == 0) {
                if (getPermissionResult(index) != 0) {
                    VivoPermissionManager.printfInfo("updateFrom add permission:" + VivoPermissionType.getVPType(index));
                    isCopyBlackWhiteList = false;
                }
            } else if (getPermissionResult(index) == 0 && index != 45) {
                VivoPermissionManager.printfInfo("updateFrom remove permission:" + VivoPermissionType.getVPType(index));
            } else {
                setAllPermission(index, oldVpi.getAllPermission(index));
                setAllPermissionBackup(index, oldVpi.getAllPermissionBackup(index));
            }
        }
        this.mIsBlackListApp = oldVpi.isBlackListApp();
        this.mIsConfigured = oldVpi.isConfigured();
        this.mIsWhiteListApp = oldVpi.isWhiteListApp();
        if (!isCopyBlackWhiteList) {
            this.mIsWhiteListApp = false;
        }
    }

    public static boolean isValidPermissionResult(int premResult) {
        int valuePerm = premResult & 15;
        int valueDenideMode = premResult & 240;
        int valueDialogDialogMode = premResult & 3840;
        if (valuePerm < 9 && valueDenideMode < 96 && valueDialogDialogMode < 1024) {
            return true;
        }
        VivoPermissionManager.printfInfo("VPI isValidPermissionResult false premResult=" + premResult);
        return false;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String packageName) {
        this.mPackageName = packageName;
    }

    public boolean isWhiteListApp() {
        return this.mIsWhiteListApp;
    }

    public void setWhiteListApp(boolean isWhiteListApp) {
        float osVer = VivoPermissionManager.getOSVersion();
        if (this.mIsWhiteListApp != isWhiteListApp) {
            if (isWhiteListApp) {
                resetAllDeniedModeToOneTime();
                for (int index = 0; index < 51; index++) {
                    if (osVer < 3.0f) {
                        this.mPermissionBackup[index] = this.mPermissionResults[index];
                    }
                    if (getPermissionResult(index) != 0 && getDeniedMode(index) != 16) {
                        setPermissionResult(index, 1);
                    }
                }
            } else if (osVer < 3.0f) {
                for (int index2 = 0; index2 < 51; index2++) {
                    this.mPermissionResults[index2] = this.mPermissionBackup[index2];
                }
            }
            this.mIsWhiteListApp = isWhiteListApp;
        }
    }

    private void resetAllDeniedModeToOneTime() {
        for (int index = 0; index < 51; index++) {
            if (getDeniedMode(index) == 80) {
                setDeniedMode(index, 48);
            }
        }
    }

    public void grantAllPermissions() {
        resetAllDeniedModeToOneTime();
        for (int index = 0; index < 51; index++) {
            if (index != 33 && index != 34 && index != 36 && getPermissionResult(index) != 0) {
                setPermissionResult(index, 1);
            }
        }
    }

    public boolean isBlackListApp() {
        return this.mIsBlackListApp;
    }

    public void setBlackListApp(boolean isBlackListApp) {
        this.mIsBlackListApp = isBlackListApp;
    }

    public int getPermissionResult(int vpTypeId) {
        return this.mPermissionResults[vpTypeId] & 15;
    }

    public void setPermissionResult(int vpTypeId, int permResult) {
        if (permResult >= 9) {
            VivoPermissionManager.printfError("VPI setPermissionResult error permResult:" + permResult);
            return;
        }
        if (this.mPermissionResults[vpTypeId] != permResult && getDeniedMode(vpTypeId) == 80) {
            setDeniedMode(vpTypeId, 48);
        }
        if (permResult == 1) {
            setTipsDialogOneMode(vpTypeId, 0);
            setTipsDialogTwoMode(vpTypeId, 0);
        }
        this.mPermissionResults[vpTypeId] = (this.mPermissionResults[vpTypeId] & (-16)) | permResult;
        float osVer = VivoPermissionManager.getOSVersion();
        if (osVer >= 3.0f || !this.mIsWhiteListApp) {
            return;
        }
        if (permResult == 2 || permResult == 3) {
            this.mIsWhiteListApp = false;
        }
    }

    public void setAllPermission(int vpTypeId, int perm) {
        this.mPermissionResults[vpTypeId] = perm;
    }

    public int getAllPermission(int vpTypeId) {
        return this.mPermissionResults[vpTypeId];
    }

    public void setAllPermissionBackup(int vpTypeId, int perm) {
        this.mPermissionBackup[vpTypeId] = perm;
    }

    public int getAllPermissionBackup(int vpTypeId) {
        return this.mPermissionBackup[vpTypeId];
    }

    public int getDeniedMode(int vpTypeId) {
        return this.mPermissionResults[vpTypeId] & 240;
    }

    public void setDeniedMode(int vpTypeId, int deniedMode) {
        int deniedModeTemp = deniedMode & 240;
        if (deniedModeTemp >= 96 || deniedModeTemp <= 0) {
            VivoPermissionManager.printfError("VPI setDeniedMode error deniedMode:" + deniedMode);
            return;
        }
        this.mPermissionResults[vpTypeId] = (this.mPermissionResults[vpTypeId] & (-241)) | deniedModeTemp;
        float osVer = VivoPermissionManager.getOSVersion();
        if (osVer < 3.0f && this.mIsWhiteListApp) {
            if (deniedModeTemp == 80) {
                VivoPermissionManager.printfError("have some error problem check check check ");
            }
            this.mPermissionBackup[vpTypeId] = (this.mPermissionBackup[vpTypeId] & (-241)) | deniedModeTemp;
        }
    }

    public int getDeniedDialogMode(int vpTypeId) {
        return this.mPermissionResults[vpTypeId] & 3840;
    }

    public void setDeniedDialogMode(int vpTypeId, int deniedDialogMode) {
        int deniedDialogModeTemp = deniedDialogMode & 3840;
        if (deniedDialogModeTemp >= 1024 || deniedDialogModeTemp <= 0) {
            VivoPermissionManager.printfInfo("VPI setDeniedDialogMode error deniedDialogMode:" + deniedDialogMode);
            return;
        }
        this.mPermissionResults[vpTypeId] = (this.mPermissionResults[vpTypeId] & (-3841)) | deniedDialogModeTemp;
        float osVer = VivoPermissionManager.getOSVersion();
        if (osVer < 3.0f && this.mIsWhiteListApp) {
            this.mPermissionBackup[vpTypeId] = (this.mPermissionBackup[vpTypeId] & (-3841)) | deniedDialogModeTemp;
        }
    }

    public boolean isConfigured() {
        return this.mIsConfigured;
    }

    public void setConfigured(boolean isConfigured) {
        this.mIsConfigured = isConfigured;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPackageName);
        parcel.writeInt(this.mIsWhiteListApp ? 1 : 0);
        parcel.writeInt(this.mIsBlackListApp ? 1 : 0);
        parcel.writeIntArray(this.mPermissionResults);
        parcel.writeIntArray(this.mPermissionBackup);
        parcel.writeInt(this.mIsConfigured ? 1 : 0);
    }

    /* renamed from: com.vivo.services.security.client.VivoPermissionInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<VivoPermissionInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public VivoPermissionInfo createFromParcel(Parcel in) {
            VivoPermissionInfo config = new VivoPermissionInfo(in.readString());
            config.mIsWhiteListApp = in.readInt() != 0;
            config.mIsBlackListApp = in.readInt() != 0;
            in.readIntArray(config.mPermissionResults);
            in.readIntArray(config.mPermissionBackup);
            config.mIsConfigured = in.readInt() != 0;
            return config;
        }

        @Override // android.os.Parcelable.Creator
        public VivoPermissionInfo[] newArray(int size) {
            return new VivoPermissionInfo[size];
        }
    }

    public int getTipsDialogOneMode(int vpTypeId) {
        return (this.mPermissionResults[vpTypeId] & DENIED_IMEI_TIPS_ONE_FLAG) / 4096;
    }

    public void setTipsDialogOneMode(int vpTypeId, int mode) {
        int[] iArr = this.mPermissionResults;
        iArr[vpTypeId] = iArr[vpTypeId] & (-61441);
        int[] iArr2 = this.mPermissionResults;
        iArr2[vpTypeId] = iArr2[vpTypeId] | (mode * 4096);
    }

    public int getTipsDialogTwoMode(int vpTypeId) {
        return (this.mPermissionResults[vpTypeId] & 983040) / 65536;
    }

    public void setTipsDialogTwoMode(int vpTypeId, int mode) {
        int[] iArr = this.mPermissionResults;
        iArr[vpTypeId] = iArr[vpTypeId] & (-983041);
        int[] iArr2 = this.mPermissionResults;
        iArr2[vpTypeId] = iArr2[vpTypeId] | (65536 * mode);
    }

    public void setIsOnetime(boolean onetime, int vpTypeId) {
        this.mOnePermissionMap.put(Integer.valueOf(vpTypeId), Boolean.valueOf(onetime));
    }

    public boolean getIsOnetime(int vpTypeId) {
        if (this.mOnePermissionMap != null && this.mOnePermissionMap.containsKey(Integer.valueOf(vpTypeId))) {
            return this.mOnePermissionMap.get(Integer.valueOf(vpTypeId)).booleanValue();
        }
        return false;
    }

    public void setIsFirst(boolean first, int vpTypeId) {
        if (first) {
            this.mPermissionResults[vpTypeId] = ((-251658241) & this.mPermissionResults[vpTypeId]) | 33554432;
        } else {
            this.mPermissionResults[vpTypeId] = ((-251658241) & this.mPermissionResults[vpTypeId]) | 16777216;
        }
    }

    public boolean getIsFirst(int vpTypeId) {
        return (this.mPermissionResults[vpTypeId] & OPTION_MODE_FLAG) == 33554432 || (this.mPermissionResults[vpTypeId] & OPTION_MODE_FLAG) == 0;
    }

    public int getBlankPermissionMode(int vpTypeId) {
        return this.mPermissionResults[vpTypeId] & 3145728;
    }

    public void setBlankPermissionMode(int vpTypeId, int mode) {
        int blankPermissionModeTemp = 3145728 & mode;
        if (blankPermissionModeTemp != 1048576 && blankPermissionModeTemp != 2097152) {
            VivoPermissionManager.printfInfo("VPI set blank permission mode error mode:" + mode);
        } else {
            this.mPermissionResults[vpTypeId] = (this.mPermissionResults[vpTypeId] & (-3145729)) | blankPermissionModeTemp;
        }
    }
}
