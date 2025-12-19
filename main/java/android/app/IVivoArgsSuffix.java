package android.app;

import android.content.BroadcastReceiver;
import android.content.Intent;

/* loaded from: classes.dex */
public interface IVivoArgsSuffix {
    void getAction(Intent intent);

    String toString(String str, BroadcastReceiver broadcastReceiver);

    void updateLogStatusIfNeed(Intent intent);
}
