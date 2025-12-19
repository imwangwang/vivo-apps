package com.vivo.softopt;

/* loaded from: classes5.dex */
public interface ISoftFPSGlobal extends ISoftFPSBase {

    public interface IVsyncCallback {
        float getBaseVoteRate();

        String getDes();

        float getVoteRate();

        boolean isDelegated();

        void onGlobalVoteRateChange(float f);

        boolean onNotifyAlignVsyncBegin(long j);

        boolean onNotifyAlignVsyncEnd(long j);

        void requestScheduleTraversalsTask();
    }

    void addVsyncListener(IVsyncCallback iVsyncCallback);

    float getRunningRate();

    void recomputeRateMode(String str);

    void removeVsyncListener(IVsyncCallback iVsyncCallback);

    void requestInstantSchedule();

    void resetVsynTime();
}
