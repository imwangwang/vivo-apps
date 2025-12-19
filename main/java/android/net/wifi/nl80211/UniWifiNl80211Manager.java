package android.net.wifi.nl80211;

import android.content.Context;
import android.net.wifi.nl80211.WifiNl80211Manager;
import android.util.UniFrameworkComponentFactory;
import java.util.List;

/* loaded from: classes3.dex */
public class UniWifiNl80211Manager {
    private static UniWifiNl80211Manager sInstance;

    public static UniWifiNl80211Manager getInstance(Context context) {
        UniWifiNl80211Manager uniWifiNl80211Manager;
        synchronized (UniWifiNl80211Manager.class) {
            if (sInstance == null) {
                sInstance = UniFrameworkComponentFactory.getInstance().makeUniWifiNl80211Manager(context);
            }
            uniWifiNl80211Manager = sInstance;
        }
        return uniWifiNl80211Manager;
    }

    public void enableVerboseLogging(boolean enable) {
    }

    public void updateScanStartTime(long timeNanos) {
    }

    public WifiNl80211Manager.OemSecurityType parseWapiSecurityTypeElement(int id, int idExt, byte[] bytes) {
        return null;
    }

    public List<NativeScanResult> filterAndUpdateNativeScanResults(List<NativeScanResult> results) {
        return results;
    }
}
