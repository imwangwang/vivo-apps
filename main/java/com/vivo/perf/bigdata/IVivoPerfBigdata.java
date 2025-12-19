package com.vivo.perf.bigdata;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.os.IBinder;

/* loaded from: classes5.dex */
public interface IVivoPerfBigdata {
    void addBootEvent(String str);

    void addBootEvent(String str, boolean z);

    void beginBootTrace();

    void beginLaunchApp(String str, String str2);

    void destroyActivity(String str);

    void dropFrames(int i, long j);

    void handleBroadcastTimeout(String str, boolean z, long j);

    void handleEventTimeout(int i, long j);

    boolean isTraceTransact(int i);

    void pauseActivity(Activity activity);

    void pauseActivity(ActivityInfo activityInfo);

    void resumeActivity(Activity activity);

    void sSQLiteTrace(long j, String str);

    void setLaunchStatus(boolean z);

    void setListViewState(int i, long j);

    void stopActivity(String str);

    void traceTransact(IBinder iBinder, int i, int i2, long j);
}
