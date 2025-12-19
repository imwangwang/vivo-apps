package android.os.ufw;

import android.content.Context;
import android.os.SystemProperties;
import android.util.Dumpable;
import android.util.Log;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class ResLeakDetector implements Dumpable {
    private static final String TAG = "ResLeakDetector";
    public static final String PROP_LEAK_DETECT_ENABLED = "persist.debug.leakdetector.enabled";
    public static final boolean IS_ENABLED = SystemProperties.getBoolean(PROP_LEAK_DETECT_ENABLED, false);

    public void init(Context context, boolean isSystem) {
    }

    public boolean trigger(boolean forceGc, boolean instantly) {
        Log.d(TAG, "trigger");
        return false;
    }

    public boolean doReport() {
        Log.d(TAG, "doReport");
        return false;
    }

    @Override // android.util.Dumpable
    public void dump(PrintWriter writer, String[] args) {
        Log.d(TAG, "dump args: " + args);
    }
}
