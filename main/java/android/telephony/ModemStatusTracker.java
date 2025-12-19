package android.telephony;

import android.content.Context;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes3.dex */
public class ModemStatusTracker {
    public static final String MODEM_RESET_ENABLE = "1";
    public static final int MODEM_RESET_TIME_OUT = 20000;
    public static final int MODEM_STATUS_ALIVE = 0;
    public static final int MODEM_STATUS_ASSERT = 1;
    public static final int MODEM_STATUS_BLOCKED = 2;
    public static final int MODEM_STATUS_RESET = 3;
    public static final String PROP_KEY_MODEM_RESET = "persist.vendor.sys.modemreset";
    public static final int WCND_STATUS_ALIVE = 4;
    public static final int WCND_STATUS_ASSERT = 5;
    private static ModemStatusTracker sInstance;

    public interface OnModemStatusChangedListener {
        void onModemStatusChanged(int i);
    }

    public static ModemStatusTracker init(Context context) {
        if (sInstance == null) {
            return UniFrameworkComponentFactory.getInstance().makeModemStatusTracker(context);
        }
        return sInstance;
    }

    public void addListener(OnModemStatusChangedListener listener) {
    }

    public void removeListener(OnModemStatusChangedListener listener) {
    }
}
