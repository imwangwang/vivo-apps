package android.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes.dex */
public interface IVivoContextImpl {
    boolean isVivoFirewallBlocked(Intent intent, ActivityThread activityThread, int i);

    void onRegisterReceiverInternal(BroadcastReceiver broadcastReceiver, int i, IntentFilter intentFilter, String str, Handler handler, Context context, int i2);

    void recordVivoFirewallEvent(Intent intent, ActivityThread activityThread, int i);
}
