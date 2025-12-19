package android.fwkboost;

import android.content.Context;
import android.os.IBinder;

/* loaded from: classes.dex */
public class DefaultUnisocFwkBoostFactory {
    private static DefaultUnisocFwkBoostFactory sInstance = null;

    public static DefaultUnisocFwkBoostFactory getInstance() {
        if (sInstance == null) {
            sInstance = new DefaultUnisocFwkBoostFactory();
        }
        return sInstance;
    }

    public void createBoostSession(Context context, IBinder token, int pids) {
    }

    public void beginBoost(String name, int pids, boolean isTimeout) {
    }

    public void endBoost(String name, int pids) {
    }

    public void closeSession(int pids) {
    }

    public void setThreads(int pids, int[] tids) {
    }

    public int[] getThreadIds(int pids) {
        return new int[0];
    }
}
