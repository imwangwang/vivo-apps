package com.vivo.softopt;

/* loaded from: classes5.dex */
public interface ISoftFPSBase {
    boolean alignVsyncAfterAnimation(long j);

    boolean alignVsyncBegin(long j);

    void cancelVoteRate(float f, String str);

    void delegateSchedule();

    boolean isEnable();

    boolean isEnableRateMode();

    boolean isFullRateMode();

    boolean isRequestVsycing();

    void setFrameParam(boolean z, float f, boolean z2, String str);

    void setRequestVsyncTask(Runnable runnable);

    void tempVoteRate(float f, int i, String str);

    void voteRateChange(float f, String str);
}
