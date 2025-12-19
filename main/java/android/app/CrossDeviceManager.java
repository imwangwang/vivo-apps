package android.app;

import android.Manifest;
import android.app.ICrossDeviceService;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.FtDeviceInfo;
import android.util.Log;
import android.util.Singleton;
import android.view.InputEvent;
import android.view.Surface;
import com.vivo.content.VivoContext;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class CrossDeviceManager {
    public static final int APP_FEATURE_TYPE_MULTIPLE_APPS = 2;
    public static final int APP_FEATURE_TYPE_PHONE_SCREEN_ONLY = 1;
    public static final int APP_FEATURE_TYPE_UNKNOWN = 0;
    public static final int ASSET_CATEGORY_FOLD_HORIZONTAL = 4;
    public static final int ASSET_CATEGORY_FOLD_VERTICAL = 3;
    public static final int ASSET_CATEGORY_PHONE = 1;
    public static final int ASSET_CATEGORY_TABLET = 2;
    public static final int ASSET_CATEGORY_UNKNOWN = 0;
    private static final int CROSS_DEVICE_VERSION = 1;
    public static final String FEATURE_AUDIO_STREAM = "feature_audio_stream";
    public static final String FEATURE_BASIC = "feature_basic";
    public static final String FEATURE_CALLING = "feature_calling";
    public static final String FEATURE_INSTANT_HOTSPOT = "feature_instant_hotspot";
    public static final String FEATURE_MESSAGING = "feature_messaging";
    public static final String FEATURE_OEM_RFCOMM = "feature_oem_rfcomm";
    public static final String FEATURE_PROXIMITY = "feature_proximity";
    public static final String FEATURE_RECENT_APPS = "feature_recent_apps";
    public static final String FEATURE_REMOTE_APPS = "feature_remote_apps";
    private static final String TAG = "CrossDeviceManager";
    public static final boolean SUPPORT_MICROSOFT_LTW = SystemProperties.getBoolean("persist.vivo.ltw.enabled", false);
    public static final boolean FOLDABLE = "foldable".equals(FtDeviceInfo.getDeviceType());
    private static final List<String> CROSS_DEVICE_ALLOW_LIST = new ArrayList(Arrays.asList("com.microsoft.samplesystemapp", "com.microsoft.deviceintegrationservice"));
    private static final Singleton<ICrossDeviceService> SINGLETON = new Singleton<ICrossDeviceService>() { // from class: android.app.CrossDeviceManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.util.Singleton
        public ICrossDeviceService create() {
            IBinder binder = ServiceManager.getService(VivoContext.CROSS_DEVICE_SERVICE);
            return ICrossDeviceService.Stub.asInterface(binder);
        }
    };

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AssetCategory {
    }

    public static ICrossDeviceService getService() {
        return SINGLETON.get();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isFeatureSupported(java.lang.String r3) {
        /*
            int r0 = r3.hashCode()
            r1 = 0
            r2 = 1
            switch(r0) {
                case -1186258523: goto L5b;
                case -946969477: goto L51;
                case -604912974: goto L47;
                case 92401915: goto L3c;
                case 519895057: goto L32;
                case 1042369142: goto L28;
                case 1455693608: goto L1e;
                case 1698422530: goto L14;
                case 1744246285: goto La;
                default: goto L9;
            }
        L9:
            goto L65
        La:
            java.lang.String r0 = "feature_recent_apps"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 2
            goto L66
        L14:
            java.lang.String r0 = "feature_remote_apps"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r2
            goto L66
        L1e:
            java.lang.String r0 = "feature_instant_hotspot"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 3
            goto L66
        L28:
            java.lang.String r0 = "feature_proximity"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 5
            goto L66
        L32:
            java.lang.String r0 = "feature_oem_rfcomm"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 4
            goto L66
        L3c:
            java.lang.String r0 = "feature_messaging"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 8
            goto L66
        L47:
            java.lang.String r0 = "feature_audio_stream"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 6
            goto L66
        L51:
            java.lang.String r0 = "feature_calling"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = 7
            goto L66
        L5b:
            java.lang.String r0 = "feature_basic"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            r0 = r1
            goto L66
        L65:
            r0 = -1
        L66:
            switch(r0) {
                case 0: goto L6d;
                case 1: goto L6c;
                case 2: goto L6c;
                case 3: goto L6c;
                case 4: goto L6c;
                case 5: goto L6c;
                case 6: goto L6b;
                case 7: goto L6a;
                case 8: goto L6a;
                default: goto L69;
            }
        L69:
            return r1
        L6a:
            return r2
        L6b:
            return r2
        L6c:
            return r2
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.CrossDeviceManager.isFeatureSupported(java.lang.String):boolean");
    }

    public static int getMaxFps(int appsFeatureType) {
        switch (appsFeatureType) {
        }
        return 30;
    }

    public static boolean isThreeStageVolumeDevice() {
        return false;
    }

    public static int getAssetCategory() {
        if (FOLDABLE) {
            return 4;
        }
        return 1;
    }

    public static boolean isCallerAllowed(Context context) {
        Context appContext = context.getApplicationContext();
        int result = appContext.checkCallingOrSelfPermission(Manifest.permission.MANAGE_CROSS_DEVICE);
        if (result != 0) {
            return false;
        }
        int callingUid = Binder.getCallingUid();
        String callingPackage = appContext.getPackageManager().getNameForUid(callingUid);
        if (!CROSS_DEVICE_ALLOW_LIST.contains(callingPackage)) {
            return false;
        }
        return true;
    }

    public static int getCrossDeviceVersion() {
        return 1;
    }

    public void injectInputEvent(InputEvent event, int injectInputEventModeAsync) {
        try {
            getService().injectInputEvent(event, injectInputEventModeAsync);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getTopRunningPackageName() {
        try {
            return getService().getTopRunningPackageName();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void wakeUp(long time) {
        try {
            getService().wakeUp(time);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static void notifyConnectionStateChange(boolean isConnected) {
        Log.d(TAG, "Connection State Changed: " + (isConnected ? "Connected" : "Disconnected"));
    }

    public void addRemoteTaskCallback(IRemoteTaskCallback callback) {
        try {
            getService().addRemoteTaskCallback(callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeRemoteTaskCallback(IRemoteTaskCallback callback) {
        try {
            getService().removeRemoteTaskCallback(callback);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateBackgroundActivityList(List<String> activityList) {
        try {
            getService().updateBackgroundActivityList(activityList);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateSurface(String uuid, Surface surface) {
        try {
            getService().updateSurface(uuid, surface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setDisplayInfo(int width, int height, int densityDpi) {
        try {
            getService().updateDisplayInfo(width, height, densityDpi);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getThermalStatus() {
        try {
            return getService().getThermalStatus();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isResumableFromOverheat() {
        try {
            return getService().isResumableFromOverheat();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public IRfcommOemManager getRfcommOemManager() {
        try {
            return getService().getRfcommOemManager();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPermissionGranted(int uid) {
        try {
            getService().setPermissionGranted(uid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getPermissionGranted(int uid) {
        try {
            return getService().getPermissionGranted(uid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setSecurityToken(String securityToken) {
        try {
            getService().setSecurityToken(securityToken);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerTaskChangeListener(ITaskChangeListener listener) {
        try {
            getService().registerTaskChangeListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterTaskChangeListener(ITaskChangeListener listener) {
        try {
            getService().unregisterTaskChangeListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public IProximityService getProximityService() {
        try {
            return getService().getProximityService();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isInstantHotspotCapable() {
        try {
            return getService().isInstantHotspotCapable();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
