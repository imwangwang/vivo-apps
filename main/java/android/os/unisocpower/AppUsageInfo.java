package android.os.unisocpower;

import android.text.format.DateFormat;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class AppUsageInfo {
    static final String TAG = "SSense.AppUsageInfo";
    private boolean DEBUG = true;
    public int mFgDurationIndex;
    public float mFgDurationRatio;
    public long mLastFgTime;
    public long mLastTimeUsed;
    public int mLaunchCount;
    public int mLaunchCountIndex;
    public float mLaunchCountRatio;
    public String mPackageName;
    public int mTimeSpanType;
    public long mTotalFgDuration;
    public int mUid;

    public void dump(PrintWriter pw) {
        pw.println("    mPackageName:" + this.mPackageName);
        pw.println("    mUid:" + this.mUid);
        pw.println("    mLastFgTime:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", this.mLastFgTime)));
        pw.println("    mLastTimeUsed:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", this.mLastTimeUsed)));
        pw.println("    mLaunchCount:" + this.mLaunchCount);
        pw.println("    mLaunchCountIndex:" + this.mLaunchCountIndex);
        pw.println("    mTotalFgDuration:" + this.mTotalFgDuration);
        pw.println("    mFgDurationIndex:" + this.mFgDurationIndex);
        pw.println("    mTimeSpanType:" + this.mTimeSpanType);
        pw.println("    mFgDurationRatio:" + this.mFgDurationRatio);
        pw.println("    mLaunchCountRatio:" + this.mLaunchCountRatio);
    }
}
