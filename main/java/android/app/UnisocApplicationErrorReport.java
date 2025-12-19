package android.app;

import android.util.Log;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes.dex */
public class UnisocApplicationErrorReport {
    private static UnisocApplicationErrorReport sInstance;

    public static UnisocApplicationErrorReport getInstance() {
        if (sInstance == null) {
            try {
                sInstance = UniFrameworkComponentFactory.getInstance().makeUnisocApplicationErrorReport();
                if (sInstance == null) {
                    Log.w("UnisocApplicationErrorReport", "sInstance == null");
                }
            } catch (Exception e) {
                Log.w("UnisocApplicationErrorReport", "can't access UnisocApplicationErrorReportImpl:", e);
                sInstance = new UnisocApplicationErrorReport();
            }
        }
        return sInstance;
    }

    public void getMapsInfo(int pid) {
    }
}
