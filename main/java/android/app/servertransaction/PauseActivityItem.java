package android.app.servertransaction;

import android.app.ActivityClient;
import android.app.ActivityThread;
import android.app.ClientTransactionHandler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Slog;
import com.android.internal.os.UIBoostThread;

/* loaded from: classes.dex */
public class PauseActivityItem extends ActivityLifecycleItem {
    public static final Parcelable.Creator<PauseActivityItem> CREATOR = new Parcelable.Creator<PauseActivityItem>() { // from class: android.app.servertransaction.PauseActivityItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PauseActivityItem createFromParcel(Parcel in) {
            return new PauseActivityItem(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PauseActivityItem[] newArray(int size) {
            return new PauseActivityItem[size];
        }
    };
    private static final String TAG = "PauseActivityItem";
    private static boolean sIsLauncher;
    private boolean mAutoEnteringPip;
    private boolean mDontReport;
    private boolean mFinished;
    private boolean mHasCheckLauncher;
    private boolean mStopAdvance;
    private boolean mUserLeaving;

    @Override // android.app.servertransaction.ActivityTransactionItem
    public void execute(ClientTransactionHandler client, ActivityThread.ActivityClientRecord r, PendingTransactionActions pendingActions) {
        Trace.traceBegin(64L, "activityPause");
        client.handlePauseActivity(r, this.mFinished, this.mUserLeaving, this.mAutoEnteringPip, pendingActions, "PAUSE_ACTIVITY_ITEM");
        Trace.traceEnd(64L);
    }

    @Override // android.app.servertransaction.ActivityLifecycleItem
    public int getTargetState() {
        return 4;
    }

    @Override // android.app.servertransaction.BaseClientRequest
    public void postExecute(ClientTransactionHandler client, PendingTransactionActions pendingActions) {
        ActivityThread.ActivityClientRecord r;
        if (this.mDontReport) {
            return;
        }
        if (sIsLauncher) {
            UIBoostThread.getHandler().post(new Runnable() { // from class: android.app.servertransaction.PauseActivityItem$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$postExecute$0();
                }
            });
            return;
        }
        if (!this.mHasCheckLauncher && client != null) {
            this.mHasCheckLauncher = true;
            ActivityThread.ActivityClientRecord r2 = client.getActivityClient(getActivityToken());
            if (r2 != null && r2.packageInfo != null) {
                String packageName = r2.packageInfo.getPackageName();
                if (isLauncher(packageName)) {
                    Slog.v(TAG, "PauseActivityItem activityPaused r:" + r2);
                    UIBoostThread.getHandler().post(new Runnable() { // from class: android.app.servertransaction.PauseActivityItem$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$postExecute$1();
                        }
                    });
                    return;
                }
            }
        }
        ActivityClient.getInstance().activityPaused(getActivityToken());
        if (this.mStopAdvance && client != null && (r = client.getActivityClient(getActivityToken())) != null && r.activity != null) {
            r.activity.onStopAdvance();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postExecute$0() {
        ActivityClient.getInstance().activityPaused(getActivityToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postExecute$1() {
        ActivityClient.getInstance().activityPaused(getActivityToken());
    }

    private PauseActivityItem() {
    }

    public static PauseActivityItem obtain(IBinder activityToken, boolean finished, boolean userLeaving, boolean dontReport, boolean autoEnteringPip) {
        return obtain(activityToken, finished, userLeaving, dontReport, autoEnteringPip, false);
    }

    public static PauseActivityItem obtain(IBinder activityToken, boolean finished, boolean userLeaving, boolean dontReport, boolean autoEnteringPip, boolean stopAdvance) {
        PauseActivityItem instance = (PauseActivityItem) ObjectPool.obtain(PauseActivityItem.class);
        if (instance == null) {
            instance = new PauseActivityItem();
        }
        instance.setActivityToken(activityToken);
        instance.mFinished = finished;
        instance.mUserLeaving = userLeaving;
        instance.mDontReport = dontReport;
        instance.mAutoEnteringPip = autoEnteringPip;
        instance.mStopAdvance = stopAdvance;
        return instance;
    }

    public static PauseActivityItem obtain(IBinder activityToken) {
        return obtain(activityToken, false, false, true, false);
    }

    @Override // android.app.servertransaction.ActivityTransactionItem, android.app.servertransaction.ObjectPoolItem
    public void recycle() {
        super.recycle();
        this.mFinished = false;
        this.mUserLeaving = false;
        this.mDontReport = false;
        this.mAutoEnteringPip = false;
        this.mStopAdvance = false;
        ObjectPool.recycle(this);
    }

    @Override // android.app.servertransaction.ActivityTransactionItem, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeBoolean(this.mFinished);
        dest.writeBoolean(this.mUserLeaving);
        dest.writeBoolean(this.mDontReport);
        dest.writeBoolean(this.mAutoEnteringPip);
        dest.writeBoolean(this.mStopAdvance);
    }

    private PauseActivityItem(Parcel in) {
        super(in);
        this.mFinished = in.readBoolean();
        this.mUserLeaving = in.readBoolean();
        this.mDontReport = in.readBoolean();
        this.mAutoEnteringPip = in.readBoolean();
        this.mStopAdvance = in.readBoolean();
    }

    @Override // android.app.servertransaction.ActivityTransactionItem
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        PauseActivityItem other = (PauseActivityItem) o;
        return this.mFinished == other.mFinished && this.mUserLeaving == other.mUserLeaving && this.mDontReport == other.mDontReport && this.mAutoEnteringPip == other.mAutoEnteringPip && this.mStopAdvance == other.mStopAdvance;
    }

    @Override // android.app.servertransaction.ActivityTransactionItem
    public int hashCode() {
        return (((((((((((17 * 31) + super.hashCode()) * 31) + (this.mFinished ? 1 : 0)) * 31) + (this.mUserLeaving ? 1 : 0)) * 31) + (this.mDontReport ? 1 : 0)) * 31) + (this.mAutoEnteringPip ? 1 : 0)) * 31) + (this.mStopAdvance ? 1 : 0);
    }

    @Override // android.app.servertransaction.ActivityTransactionItem
    public String toString() {
        return "PauseActivityItem{" + super.toString() + ",finished=" + this.mFinished + ",userLeaving=" + this.mUserLeaving + ",dontReport=" + this.mDontReport + ",autoEnteringPip=" + this.mAutoEnteringPip + "}";
    }

    boolean isLauncher(String packageName) {
        sIsLauncher = "com.android.launcher3".equals(packageName) || "com.bbk.launcher2".equals(packageName) || "com.vivo.fliplauncher".equals(packageName);
        return sIsLauncher;
    }
}
