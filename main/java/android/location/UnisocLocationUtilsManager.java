package android.location;

import android.content.Context;
import android.content.Intent;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes2.dex */
public class UnisocLocationUtilsManager {
    private static final int GPS_POSITION_MODE_MS_BASED = 1;
    private static final String TAG = UnisocLocationUtilsManager.class.getSimpleName();
    public static UnisocLocationUtilsManager sInstance;

    public UnisocLocationUtilsManager(Context context) {
    }

    public static synchronized UnisocLocationUtilsManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeUnisocLocationUtilsManager(context);
        }
        return sInstance;
    }

    public int updatePositionMode(int positionMode) {
        return positionMode;
    }

    public void setLocationUpdatesTime(boolean hasLatLong, Location location) {
    }

    public void setGpsTimeSyncFlag(boolean flag) {
    }

    public void setGpsTimeSyncObserver() {
    }

    public boolean isSupportGpsTimeSync() {
        return false;
    }

    public boolean isSupportAgpsSetting() {
        return false;
    }

    public boolean isInEmergency(long emergencyExtensionMillis) {
        return false;
    }

    public boolean setSuplCertificate(String suplCerVerify, String suplCerPath, String suplData) {
        return false;
    }

    public void injectNiSuplMessageData(byte[] data, int length, int slotIndex) {
    }

    public void sendNiResponse(int notifId, int userResponse) {
    }

    public boolean isSupportGnssNi() {
        return false;
    }

    public void initGnssNi() {
    }

    public void init() {
    }

    public boolean validNiMessage(Intent intent) {
        return false;
    }

    public boolean isWifiOnlyDevice() {
        return false;
    }
}
