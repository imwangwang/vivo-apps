package android.app.unipnp.parcel;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class UnionAppUsageInfo implements Parcelable {
    public static final Parcelable.Creator<UnionAppUsageInfo> CREATOR = new Parcelable.Creator<UnionAppUsageInfo>() { // from class: android.app.unipnp.parcel.UnionAppUsageInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public UnionAppUsageInfo createFromParcel(Parcel in) {
            UnionAppUsageInfo stats = new UnionAppUsageInfo();
            stats.mPackageName = in.readString();
            stats.mBeginTimeStamp = in.readLong();
            stats.mEndTimeStamp = in.readLong();
            stats.mLastTimeUsed = in.readLong();
            stats.mLastTimeVisible = in.readLong();
            stats.mTotalTimeInForeground = in.readLong();
            stats.mTotalTimeVisible = in.readLong();
            stats.mLaunchCount = in.readInt();
            stats.mAppLaunchCount = in.readInt();
            return stats;
        }

        @Override // android.os.Parcelable.Creator
        public UnionAppUsageInfo[] newArray(int size) {
            return new UnionAppUsageInfo[size];
        }
    };
    public int mAppLaunchCount;
    public long mBeginTimeStamp;
    public long mEndTimeStamp;
    public long mLastTimeUsed;
    public long mLastTimeVisible;
    public int mLaunchCount;
    public String mPackageName;
    public long mTotalTimeInForeground;
    public long mTotalTimeVisible;

    public UnionAppUsageInfo() {
    }

    public UnionAppUsageInfo(UnionAppUsageInfo stats) {
        this.mPackageName = stats.mPackageName;
        this.mBeginTimeStamp = stats.mBeginTimeStamp;
        this.mEndTimeStamp = stats.mEndTimeStamp;
        this.mLastTimeUsed = stats.mLastTimeUsed;
        this.mLastTimeVisible = stats.mLastTimeVisible;
        this.mTotalTimeInForeground = stats.mTotalTimeInForeground;
        this.mTotalTimeVisible = stats.mTotalTimeVisible;
        this.mLaunchCount = stats.mLaunchCount;
        this.mAppLaunchCount = stats.mAppLaunchCount;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public long getFirstTimeStamp() {
        return this.mBeginTimeStamp;
    }

    public long getLastTimeStamp() {
        return this.mEndTimeStamp;
    }

    public long getLastTimeUsed() {
        return this.mLastTimeUsed;
    }

    public long getLastTimeVisible() {
        return this.mLastTimeVisible;
    }

    public long getTotalTimeInForeground() {
        return this.mTotalTimeInForeground;
    }

    public long getTotalTimeVisible() {
        return this.mTotalTimeVisible;
    }

    public int getAppLaunchCount() {
        return this.mAppLaunchCount;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mPackageName);
        dest.writeLong(this.mBeginTimeStamp);
        dest.writeLong(this.mEndTimeStamp);
        dest.writeLong(this.mLastTimeUsed);
        dest.writeLong(this.mLastTimeVisible);
        dest.writeLong(this.mTotalTimeInForeground);
        dest.writeLong(this.mTotalTimeVisible);
        dest.writeInt(this.mLaunchCount);
        dest.writeInt(this.mAppLaunchCount);
    }

    /* renamed from: android.app.unipnp.parcel.UnionAppUsageInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<UnionAppUsageInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public UnionAppUsageInfo createFromParcel(Parcel in) {
            UnionAppUsageInfo stats = new UnionAppUsageInfo();
            stats.mPackageName = in.readString();
            stats.mBeginTimeStamp = in.readLong();
            stats.mEndTimeStamp = in.readLong();
            stats.mLastTimeUsed = in.readLong();
            stats.mLastTimeVisible = in.readLong();
            stats.mTotalTimeInForeground = in.readLong();
            stats.mTotalTimeVisible = in.readLong();
            stats.mLaunchCount = in.readInt();
            stats.mAppLaunchCount = in.readInt();
            return stats;
        }

        @Override // android.os.Parcelable.Creator
        public UnionAppUsageInfo[] newArray(int size) {
            return new UnionAppUsageInfo[size];
        }
    }
}
