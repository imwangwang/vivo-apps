package android.hardware.camera2.vivo_ext;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.hardware.Camera;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.hardware.camera2.utils.SurfaceUtils;
import android.hardware.camera2.vivo_ext.VivoJavaJsonOperate;
import android.media.MediaMetrics;
import android.net.Uri;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemProperties;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class VivoCameraUtils {
    private static final String ACTION_CLOSE_CAMERA = "com.android.camera.ACTION_CLOSE_CAMERA";
    private static final String ACTION_OPEN_CAMERA = "com.android.camera.ACTION_OPEN_CAMERA";
    private static final boolean DEBUG = false;
    public static final String IS_VIVO_SUPPORT_EXTENSION;
    private static final String PROPERTY_KEY = "property_key";
    private static final Uri PROPERTY_URI;
    private static final String PROPERTY_VALUE = "property_value";
    private static final String TAG = "VivoCameraUtils";
    public static final String TAG_CAM_LIFE = "CameraLife";
    public static boolean THIRD_DEBUG = false;
    public static final String VIDEO_RECORD_STATUS = "video_record_status";
    public static final boolean VIVO_CAMERA_CUSTOMIZED = true;
    private static boolean mIsPrivilegedApp = false;
    private static Handler postThaskHandler = null;
    private static final String uri = "content://VivoCameraContentProvider/property";
    private static final String postThreadName = "VCameraUtils_postThread";
    private static HandlerThread postHandlerThread = new HandlerThread(postThreadName);

    static {
        postHandlerThread.start();
        postThaskHandler = new Handler(postHandlerThread.getLooper());
        PROPERTY_URI = Uri.parse(uri);
        IS_VIVO_SUPPORT_EXTENSION = SystemProperties.get("com.extension.camera.isSupport", MediaMetrics.Value.NO);
        boolean z = false;
        mIsPrivilegedApp = false;
        if (MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO)) && (SystemProperties.getInt("persist.sys.vivolog.logtype", 0) & 262144) != 0) {
            z = true;
        }
        THIRD_DEBUG = z;
    }

    private VivoCameraUtils() {
    }

    public static void sendOpenCloseCameraBroadcast(String cameraId, boolean isOpen, int errorCode) {
        Intent intent;
        String sendLists;
        ActivityThread caller = ActivityThread.currentActivityThread();
        Context context = caller != null ? caller.getApplication() : null;
        if (isOpen) {
            intent = new Intent(ACTION_OPEN_CAMERA);
        } else {
            intent = new Intent(ACTION_CLOSE_CAMERA);
        }
        String pkgName = context != null ? context.getBasePackageName() : ActivityThread.currentPackageName();
        if (VivoJavaJsonOperate.isForBlockBroadcastPkg(ActivityThread.currentProcessName()) || isForBlockBroadcastActivity(caller)) {
            return;
        }
        String isNormalCamera = isNormalCamera(pkgName, context) ? "true" : "false";
        intent.putExtra("mCameraId", cameraId);
        intent.putExtra("packageName", pkgName);
        intent.putExtra("isNormalCamera", isNormalCamera);
        intent.putExtra("errorCode", errorCode);
        VLog.i(TAG, "sendOpenCloseCameraBroadcast: camera " + cameraId + ", isOpen " + isOpen + ", errorCode " + errorCode);
        if (context != null) {
            context.sendBroadcast(intent);
        }
        String packageName = ActivityThread.currentPackageName();
        if (context != null && (sendLists = Settings.Global.getString(context.getContentResolver(), "flt_white_pkg_list")) != null && packageName != null && sendLists.contains(packageName)) {
            Intent intent2 = new Intent("com.android.camera.WHITELIST_CLOSE");
            intent2.putExtra("pkg", packageName);
            intent2.putExtra("id", cameraId);
            intent2.setComponent(new ComponentName("com.vivo.video.floating", "com.vivo.video.floating.receiver.ActivationReceiver"));
            intent2.addFlags(268435456);
            VLog.i(TAG, "send WHITELIST_CLOSE packageName = " + packageName + " id=" + cameraId);
            context.sendBroadcast(intent2);
        }
        setVibratePropertyOnOpenCloseCamera(isOpen, Integer.parseInt(cameraId));
    }

    public static void sendStartPreviewBroadCast(String cameraId) {
        String sendLists;
        ActivityThread caller = ActivityThread.currentActivityThread();
        Context context = caller != null ? caller.getApplication() : null;
        Intent intent = new Intent("com.android.camera.ACTION_START_PREVIEW");
        VLog.i(TAG, "sendStartPreviewBroadCast");
        if (VivoJavaJsonOperate.isForBlockBroadcastPkg(ActivityThread.currentProcessName()) || isForBlockBroadcastActivity(caller)) {
            return;
        }
        if (context != null) {
            context.sendBroadcast(intent);
        }
        String packageName = ActivityThread.currentPackageName();
        if (context != null && (sendLists = Settings.Global.getString(context.getContentResolver(), "flt_white_pkg_list")) != null && packageName != null && sendLists.contains(packageName)) {
            Intent intent2 = new Intent("com.android.camera.WHITELIST_STARTPREVIEW");
            intent2.putExtra("pkg", packageName);
            intent2.putExtra("id", Integer.parseInt(cameraId));
            intent2.setComponent(new ComponentName("com.vivo.video.floating", "com.vivo.video.floating.receiver.ActivationReceiver"));
            VLog.i(TAG, "sendStartPreviewBroadCast packageName = " + packageName + " id=" + cameraId);
            context.sendBroadcast(intent2);
        }
    }

    private static boolean isForBlockBroadcastActivity(ActivityThread caller) {
        if (caller == null) {
            return false;
        }
        for (ActivityThread.ActivityClientRecord activityClientRecord : caller.mActivities.values()) {
            if (activityClientRecord.activity != null) {
                ComponentName componentName = activityClientRecord.activity.getComponentName();
                String activityName = componentName != null ? componentName.getClassName() : "";
                if (VivoJavaJsonOperate.isForBlockBroadcastActivity(activityName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean exposeAuxCamera() {
        String pkgName = ActivityThread.currentOpPackageName();
        VivoJavaJsonOperate.getInstance();
        VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.mDefaultCameraWhitePackages;
        for (int i = 0; i < cfg.size(); i++) {
            if (cfg.getString(i).equals(pkgName)) {
                return true;
            }
        }
        boolean isProtake = isProtakeCamera();
        if (isProtake) {
            return true;
        }
        String pkgList = SystemProperties.get("vendor.camera.aux.packagelist");
        if (pkgList.length() > 0) {
            TextUtils.StringSplitter splitter = new TextUtils.SimpleStringSplitter(',');
            splitter.setString(pkgList);
            for (String str : splitter) {
                if (pkgName.equals(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean isProtakeCamera() {
        String pkgName = ActivityThread.currentOpPackageName();
        if (VivoJavaJsonOperate.ismProtakePackagesPkg(pkgName)) {
            return true;
        }
        return false;
    }

    private static boolean isNormalCamera(String pkgName, Context ctx) {
        return isTopActivity(pkgName, ctx);
    }

    private static boolean isTopActivity(String pkgName, Context ctx) throws SecurityException {
        if (ctx != null) {
            ActivityManager am = (ActivityManager) ctx.getSystemService("activity");
            if (am == null) {
                Log.w(TAG, "isTopActivity: could not get am service");
            } else {
                List<ActivityManager.RunningTaskInfo> runningTaskInfos = am.getRunningTasks(1);
                if (runningTaskInfos == null || runningTaskInfos.isEmpty()) {
                    Log.w(TAG, "isTopActivity: could not get running task info");
                } else {
                    String topAppName = runningTaskInfos.get(0).topActivity.getPackageName().toString();
                    Log.v(TAG, "top app is: " + topAppName + ", current app: " + pkgName);
                    if (topAppName.equals(pkgName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void setVibratePropertyOnOpenCloseCamera(boolean isVibrateSkip, int cameraId) {
        SystemProperties.get("ro.vivo.product.model", "unknown");
        int isSetVibratePropertyOnOpenCloseCamera = 0;
        VivoJavaJsonOperate.getInstance();
        VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.isSetVibratePropertyOnOpenCloseCamera;
        if (cfg.size() > 0) {
            isSetVibratePropertyOnOpenCloseCamera = cfg.getInt(0);
        }
        if (isSetVibratePropertyOnOpenCloseCamera == 1) {
            String propertyValue = isVibrateSkip ? ModemStatusTracker.MODEM_RESET_ENABLE : "0";
            postThaskHandler.post(new Runnable() { // from class: android.hardware.camera2.vivo_ext.VivoCameraUtils.1
                final /* synthetic */ int val$cameraId;
                final /* synthetic */ String val$propertyKey;
                final /* synthetic */ String val$propertyValue;

                AnonymousClass1(String str, String propertyValue2, int cameraId2) {
                    str = str;
                    str = propertyValue2;
                    i = cameraId2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    VivoCameraUtils.setPropertyOnOpenCloseCameraByContentProvider(str, str, i);
                }
            });
        }
    }

    /* renamed from: android.hardware.camera2.vivo_ext.VivoCameraUtils$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ int val$cameraId;
        final /* synthetic */ String val$propertyKey;
        final /* synthetic */ String val$propertyValue;

        AnonymousClass1(String str, String propertyValue2, int cameraId2) {
            str = str;
            str = propertyValue2;
            i = cameraId2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VivoCameraUtils.setPropertyOnOpenCloseCameraByContentProvider(str, str, i);
        }
    }

    public static void setPropertyOnOpenCloseCameraByContentProvider(String propertyKey, String propertyValue, int cameraId) {
        ActivityThread caller = ActivityThread.currentActivityThread();
        Context context = caller != null ? caller.getApplication() : null;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        if (propertyKey.equals("camera.vibrate.skip") && cameraId == 1) {
            Log.i(TAG, "Don't need skip vibrate for front case");
            return;
        }
        ContentValues insertContentValues = new ContentValues();
        insertContentValues.put(PROPERTY_KEY, propertyKey);
        insertContentValues.put(PROPERTY_VALUE, propertyValue);
        try {
            contentResolver.insert(PROPERTY_URI, insertContentValues);
            contentResolver.notifyChange(PROPERTY_URI, null);
            Log.i(TAG, "insert and notifyChange key : " + propertyKey + ", value : " + propertyValue);
        } catch (Exception e) {
            Log.e(TAG, "VivoCameraContentProvider insert and notifyChange fail for ", e);
        }
    }

    public static boolean needExposeAllCameraForProtake() {
        int needExposeAllCameraForProtake = 0;
        VivoJavaJsonOperate.getInstance();
        VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.NeedExposeAllCameraForProtake;
        if (cfg.size() > 0) {
            needExposeAllCameraForProtake = cfg.getInt(0);
        }
        if (needExposeAllCameraForProtake == 1) {
            Log.d(TAG, "NeedExposeAllCameraForProtake");
            return true;
        }
        Log.d(TAG, "Don't NeedExposeAllCameraForProtake");
        return false;
    }

    public static int getHighSpeedRequestListSize(Range<Integer> fpsRange, Collection<Surface> surfaces, CameraCharacteristics characteristics) {
        int requestListSize = 0;
        Iterator<Surface> it = surfaces.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Surface surface = it.next();
            if (SurfaceUtils.isSurfaceForHwVideoEncoder(surface)) {
                Size surfaceSize = SurfaceUtils.getSurfaceSize(surface);
                HighSpeedVideoConfiguration[] highSpeedVideoConfigurations = (HighSpeedVideoConfiguration[]) characteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_HIGH_SPEED_VIDEO_CONFIGURATIONS);
                int length = highSpeedVideoConfigurations.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    HighSpeedVideoConfiguration config = highSpeedVideoConfigurations[i];
                    if (!config.getSize().equals(surfaceSize) || !config.getFpsRange().equals(fpsRange)) {
                        i++;
                    } else {
                        requestListSize = config.getBatchSizeMax();
                        break;
                    }
                }
            }
        }
        if (requestListSize == 0) {
            return ((Integer) fpsRange.getUpper()).intValue() / 30;
        }
        return requestListSize;
    }

    public static boolean isPrivilegedApp() {
        return mIsPrivilegedApp;
    }

    public static void setPrivilegedApp() {
        mIsPrivilegedApp = checkPrivilegedAppList();
    }

    public static boolean checkPrivilegedAppList() {
        String packageName = ActivityThread.currentOpPackageName();
        String packageList = SystemProperties.get("persist.vendor.camera.privapp.list");
        if (packageList.length() > 0) {
            TextUtils.StringSplitter splitter = new TextUtils.SimpleStringSplitter(',');
            splitter.setString(packageList);
            for (String str : splitter) {
                if (packageName.equals(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean checkPrivilegedApp() {
        String packageName = ActivityThread.currentOpPackageName();
        String packageList = SystemProperties.get("persist.camera.privapp.list");
        if (packageList.length() > 0) {
            TextUtils.StringSplitter splitter = new TextUtils.SimpleStringSplitter(',');
            splitter.setString(packageList);
            for (String str : splitter) {
                if (packageName.equals(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void resetVideoRecordStatus(ContentResolver resolver) {
        if (resolver != null) {
            long identity = Binder.clearCallingIdentity();
            try {
                try {
                    Settings.System.putInt(resolver, VIDEO_RECORD_STATUS, 2);
                    Log.d(TAG, "set video_record_status 2");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }
    }

    public static void sortSizeList(ArrayList<Camera.Size> list) {
        String pkgName = ActivityThread.currentPackageName();
        if (!VivoJavaJsonOperate.isSortSizeConfigPkg(pkgName)) {
            return;
        }
        VLog.d(TAG, "Sort the Size list of Camera Api1 for special apps from large to small.");
        list.sort(new Comparator<Camera.Size>() { // from class: android.hardware.camera2.vivo_ext.VivoCameraUtils.2
            AnonymousClass2() {
            }

            @Override // java.util.Comparator
            public int compare(Camera.Size o1, Camera.Size o2) {
                if (o1.width > o2.width) {
                    return -1;
                }
                if (o1.width < o2.width) {
                    return 1;
                }
                return 0;
            }
        });
    }

    /* renamed from: android.hardware.camera2.vivo_ext.VivoCameraUtils$2 */
    class AnonymousClass2 implements Comparator<Camera.Size> {
        AnonymousClass2() {
        }

        @Override // java.util.Comparator
        public int compare(Camera.Size o1, Camera.Size o2) {
            if (o1.width > o2.width) {
                return -1;
            }
            if (o1.width < o2.width) {
                return 1;
            }
            return 0;
        }
    }

    public static boolean isVivoCamera() {
        String packageName = ActivityThread.currentPackageName();
        if (VivoJavaJsonOperate.isVivoCameraConfigPkg(packageName)) {
            return true;
        }
        return false;
    }

    public static boolean isOEMCamera() {
        String packageName = ActivityThread.currentPackageName();
        if (VivoJavaJsonOperate.ismOEMPackagesPkg(packageName)) {
            return true;
        }
        return false;
    }

    public static boolean isCtsCamera() {
        String packageName = ActivityThread.currentPackageName();
        if ("android.camera.cts".equals(packageName)) {
            return true;
        }
        return false;
    }
}
