package com.vivo.services.security.client.permissionRecord;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class PermissionRecordInfo implements Parcelable {
    public static final Parcelable.Creator<PermissionRecordInfo> CREATOR = new Parcelable.Creator<PermissionRecordInfo>() { // from class: com.vivo.services.security.client.permissionRecord.PermissionRecordInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public PermissionRecordInfo createFromParcel(Parcel in) {
            PermissionRecordInfo config = new PermissionRecordInfo();
            config.mOp = in.readInt();
            config.mResult = in.readInt();
            config.mStartTime = in.readLong();
            config.mUid = in.readInt();
            config.mPackageName = in.readString();
            config.mTimes = in.readInt();
            config.mUidState = in.readInt();
            config.mVivoPermissionId = in.readInt();
            config.mIsHaveIcon = in.readBoolean();
            config.mIsKeyguardLocked = in.readBoolean();
            return config;
        }

        @Override // android.os.Parcelable.Creator
        public PermissionRecordInfo[] newArray(int size) {
            return new PermissionRecordInfo[size];
        }
    };
    private boolean mIsHaveIcon;
    private boolean mIsKeyguardLocked;
    private int mOp;
    private String mPackageName;
    private int mResult;
    private long mStartTime;
    private int mTimes;
    private int mUid;
    private int mUidState;
    private int mUserId;
    private int mVivoPermissionId;

    public PermissionRecordInfo() {
    }

    public PermissionRecordInfo(int op, int result, long startTime, int uid, String packageName, int times, int userId, int uidState, int vivoPermissionId, boolean isHaveIcon, boolean isKeyguardLocked) {
        this.mOp = op;
        this.mResult = result;
        this.mStartTime = startTime;
        this.mUid = uid;
        this.mPackageName = packageName;
        this.mTimes = times;
        this.mUserId = userId;
        this.mUidState = uidState;
        this.mVivoPermissionId = vivoPermissionId;
        this.mIsHaveIcon = isHaveIcon;
        this.mIsKeyguardLocked = isKeyguardLocked;
    }

    public int getOp() {
        return this.mOp;
    }

    public void setOp(int op) {
        this.mOp = op;
    }

    public int getResult() {
        return this.mResult;
    }

    public void setResult(int result) {
        this.mResult = result;
    }

    public long getStartTime() {
        return this.mStartTime;
    }

    public void setStartTime(long time) {
        this.mStartTime = time;
    }

    public int getUid() {
        return this.mUid;
    }

    public void setUid(int uid) {
        this.mUid = uid;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String packageName) {
        this.mPackageName = packageName;
    }

    public int getTimes() {
        return this.mTimes;
    }

    public void setTimes(int times) {
        this.mTimes = times;
    }

    public int getUserId() {
        return this.mUserId;
    }

    public int getVivoPermissionId() {
        return this.mVivoPermissionId;
    }

    public int getUidState() {
        return this.mUidState;
    }

    public boolean checkHaveIcon() {
        return this.mIsHaveIcon;
    }

    public boolean isKeyguardLocked() {
        return this.mIsKeyguardLocked;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mOp);
        dest.writeInt(this.mResult);
        dest.writeLong(this.mStartTime);
        dest.writeInt(this.mUid);
        dest.writeString(this.mPackageName);
        dest.writeInt(this.mTimes);
        dest.writeInt(this.mUidState);
        dest.writeInt(this.mVivoPermissionId);
        dest.writeBoolean(this.mIsHaveIcon);
    }

    /* renamed from: com.vivo.services.security.client.permissionRecord.PermissionRecordInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<PermissionRecordInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public PermissionRecordInfo createFromParcel(Parcel in) {
            PermissionRecordInfo config = new PermissionRecordInfo();
            config.mOp = in.readInt();
            config.mResult = in.readInt();
            config.mStartTime = in.readLong();
            config.mUid = in.readInt();
            config.mPackageName = in.readString();
            config.mTimes = in.readInt();
            config.mUidState = in.readInt();
            config.mVivoPermissionId = in.readInt();
            config.mIsHaveIcon = in.readBoolean();
            config.mIsKeyguardLocked = in.readBoolean();
            return config;
        }

        @Override // android.os.Parcelable.Creator
        public PermissionRecordInfo[] newArray(int size) {
            return new PermissionRecordInfo[size];
        }
    }
}
