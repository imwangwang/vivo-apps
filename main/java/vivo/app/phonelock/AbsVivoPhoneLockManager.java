package vivo.app.phonelock;

/* loaded from: classes5.dex */
public abstract class AbsVivoPhoneLockManager {
    public abstract String getCommercial();

    public abstract byte[] getCommonByte(String str, byte[] bArr);

    public abstract String getCommonField(String str, String str2);

    public abstract String getCountryInfo();

    public abstract String getCustomize();

    public abstract String getDeviceInfo(String str, String str2);

    public abstract String getFieldOperateError();

    public abstract byte[] getPhoneLockBuffer();

    public abstract byte[] getPhoneLockByte(String str, byte[] bArr);

    public abstract String getPhoneLockField(String str, String str2);

    public abstract String getPhoneLockFieldForShow(String str, String str2);

    public abstract String getPhoneLockFieldFromBuffer(byte[] bArr, String str);

    public abstract String getTokenForAuth(String str);

    public abstract int isPhoneActivated();

    public abstract int isPhoneLocked();

    public abstract int isPhoneLockedEnable();

    public abstract int isSimLockNeedPassword();

    public abstract int isSimLocked();

    public abstract int isSimLockedEnable();

    public abstract int setCommercial(String str, String str2);

    public abstract int setCommonByteWithToken(String str, byte[] bArr, String str2);

    public abstract int setCommonFieldWithToken(String str, String str2, String str3);

    public abstract boolean setCountryInfo(String str);

    public abstract int setPhoneActivate(String str, String str2);

    public abstract int setPhoneLockByteWithToken(String str, byte[] bArr, String str2);

    public abstract int setPhoneLockEnable(String str, String str2);

    public abstract int setPhoneLockFieldWithToken(String str, String str2, String str3);

    public abstract int setPhoneLockPwWithAuth(String str, String str2);

    public abstract int setSimLockNeedPassword(String str, String str2);

    public abstract int setSimLockPwWithAuth(String str, String str2);

    public abstract int setSimLockedEnable(String str, String str2);

    public abstract int verifyPhoneLockPw(String str);

    public abstract int verifyPhoneLockPwWithAuth(String str, String str2);

    public abstract int verifySimLock(String str);
}
