package vivo.app.epm;

import android.app.ActivityThread;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.os.FileUtils;
import android.system.OsConstants;
import android.telephony.ModemStatusTracker;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class EpmUtil {
    private static final int CAMERA_API_1 = 1;
    private static final int CAMERA_API_2 = 2;
    private static final int EACCESS = OsConstants.EACCES;
    private static final int EBUSY = -16;
    private static final int EINVAL = -22;
    private static final int ENODEV = -19;
    private static final int ENOSYS = -38;
    private static final int EOPNOTSUPP = -95;
    private static final int EUSERS = -87;
    private static final int EXCEPTION_TYPE_CAMERA_OPEN_ERROR = 36;
    private static final String TAG = "EpmUtil";
    private static EpmUtil sIntance;

    public static synchronized EpmUtil getInstance() {
        if (sIntance == null) {
            sIntance = new EpmUtil();
        }
        return sIntance;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0035 -> B:28:0x0045). Please report as a decompilation issue!!! */
    public static String[] readTaskStat(int pid) throws IOException {
        String[] appStats = null;
        RandomAccessFile appStatFile = null;
        try {
            try {
                try {
                    appStatFile = new RandomAccessFile("/proc/" + pid + "/stat", "r");
                    String appStatString = appStatFile.readLine();
                    appStats = appStatString.split(" ");
                    appStatFile.close();
                } catch (Throwable th) {
                    if (appStatFile != null) {
                        try {
                            appStatFile.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (appStatFile != null) {
                    appStatFile.close();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (appStats != null) {
            return appStats;
        }
        return null;
    }

    public static String getCmdlineFromPid(int pid) {
        byte[] bytes;
        int len;
        try {
            String cmdline = FileUtils.readTextFile(new File("/proc/" + pid + "/cmdline"), 0, null);
            if (cmdline == null || (len = (bytes = cmdline.getBytes()).length) <= 0) {
                return "";
            }
            int i = 0;
            while (i < len && bytes[i] != 0) {
                i++;
            }
            return new String(bytes, 0, i);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int getPackageCode(Context context, String packageName) {
        PackageManager manager = context.getPackageManager();
        try {
            PackageInfo info = manager.getPackageInfo(packageName, 0);
            int code = info.versionCode;
            return code;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void reportLostStackEvent(int pid, String str) throws IOException {
        String[] appStat = readTaskStat(pid);
        String pN = getCmdlineFromPid(pid);
        ContentValues cv = new ContentValues();
        cv.put("trouble", "0");
        cv.put("level", "4");
        if (appStat != null && "T".equals(appStat[2])) {
            cv.put("reason", ModemStatusTracker.MODEM_RESET_ENABLE);
        } else {
            cv.put("reason", "2");
        }
        if (pN == null) {
            cv.put("expsrc", "Unknow");
        } else {
            cv.put("expsrc", pN);
        }
        cv.put("data1", str);
        VSlog.e(TAG, "dumpJavaBacktraceToFileTimeout recordEvent");
        ExceptionPolicyManager.getInstance().recordEvent(35, System.currentTimeMillis(), cv);
    }

    public static void reportToEPM(int err, int cameraId) {
        String errStr = "Unknown camera error";
        switch (err) {
            case 16:
                errStr = "initialization failed because the camera device was already opened";
                break;
            case 19:
                errStr = "initialization failed";
                break;
            case 22:
                errStr = "initialization failed because the input arugments are invalid";
                break;
            case 38:
                errStr = "initialization failed because some methods are not implemented";
                break;
            case 87:
                errStr = "initialization failed because the max number of camera devices were already opened";
                break;
            case 95:
                errStr = "initialization failed because the hal version is not supported by this device";
                break;
        }
        if (err == (-EACCESS)) {
            errStr = "Fail to connect to camera service";
        }
        ContentValues cv = new ContentValues();
        String pn = ActivityThread.currentPackageName();
        if (pn != null) {
            cv.put("trouble", ModemStatusTracker.MODEM_RESET_ENABLE);
            cv.put("level", ModemStatusTracker.MODEM_RESET_ENABLE);
            cv.put("expsrc", pn);
            cv.put("reason", Integer.valueOf(-err));
            cv.put("infovalue", Integer.valueOf(cameraId));
            cv.put("data1", errStr);
            cv.put("subtype", "36_1");
            ExceptionPolicyManager.getInstance().recordEvent(36, System.currentTimeMillis(), cv);
        }
    }

    public static void reportToEPM(CameraAccessException cae, String cameraId) {
        if (cae == null) {
            return;
        }
        int subt = cae.getReason();
        String errStr = getProblemString(subt);
        ContentValues cv = new ContentValues();
        String pn = ActivityThread.currentPackageName();
        if (pn != null) {
            cv.put("trouble", ModemStatusTracker.MODEM_RESET_ENABLE);
            cv.put("level", ModemStatusTracker.MODEM_RESET_ENABLE);
            cv.put("expsrc", pn);
            cv.put("reason", Integer.valueOf(subt));
            cv.put("infovalue", cameraId);
            cv.put("data1", errStr);
            cv.put("subtype", "36_2");
            ExceptionPolicyManager.getInstance().recordEvent(36, System.currentTimeMillis(), cv);
        }
    }

    private static String getProblemString(int problem) {
        switch (problem) {
            case 1:
                return "CAMERA_DISABLED";
            case 2:
                return "CAMERA_DISCONNECTED";
            case 3:
                return "CAMERA_ERROR";
            case 4:
                return "CAMERA_IN_USE";
            case 5:
                return "MAX_CAMERAS_IN_USE";
            case 1000:
                return "CAMERA_DEPRECATED_HAL";
            default:
                return "<UNKNOWN ERROR>";
        }
    }

    public static void reportToEPM(Exception ex, Object data) {
        ContentValues cv = new ContentValues();
        String pn = "null";
        String version = "null";
        Application ac = ActivityThread.currentApplication();
        if (ac != null && ac.getApplicationInfo() != null) {
            if (ac.getApplicationInfo().isSystemApp() || ac.getApplicationInfo().isUpdatedSystemApp()) {
                return;
            }
            pn = ac.getApplicationInfo().packageName;
            version = ac.getApplicationInfo().longVersionCode + "";
        }
        cv.put("level", "3");
        cv.put("expsrc", pn);
        cv.put("reason", ex.getClass().getName());
        cv.put("version", version);
        cv.put("data1", ex.getLocalizedMessage());
        if (data != null) {
            cv.put("data2", data.toString());
        }
        StackTraceElement[] ste = ex.getStackTrace();
        if (ste != null) {
            if (ste.length > 40) {
                cv.put("data3", Arrays.toString(Arrays.copyOfRange(ste, 0, 10)));
                cv.put("data4", Arrays.toString(Arrays.copyOfRange(ste, 10, 20)));
                cv.put("data5", Arrays.toString(Arrays.copyOfRange(ste, 20, 30)));
                cv.put("data6", Arrays.toString(Arrays.copyOfRange(ste, 30, 40)));
                cv.put("data7", Arrays.toString(Arrays.copyOfRange(ste, 40, ste.length)));
            } else if (ste.length > 30) {
                cv.put("data3", Arrays.toString(Arrays.copyOfRange(ste, 0, 10)));
                cv.put("data4", Arrays.toString(Arrays.copyOfRange(ste, 10, 20)));
                cv.put("data5", Arrays.toString(Arrays.copyOfRange(ste, 20, 30)));
                cv.put("data6", Arrays.toString(Arrays.copyOfRange(ste, 30, ste.length)));
            } else if (ste.length > 20) {
                cv.put("data3", Arrays.toString(Arrays.copyOfRange(ste, 0, 10)));
                cv.put("data4", Arrays.toString(Arrays.copyOfRange(ste, 10, 20)));
                cv.put("data5", Arrays.toString(Arrays.copyOfRange(ste, 20, ste.length)));
            } else if (ste.length > 10) {
                cv.put("data3", Arrays.toString(Arrays.copyOfRange(ste, 0, 10)));
                cv.put("data4", Arrays.toString(Arrays.copyOfRange(ste, 10, ste.length)));
            } else {
                cv.put("data3", Arrays.toString(ste));
            }
        }
        cv.put("subtype", "45_1");
        ExceptionPolicyManager.getInstance().recordEvent(45, System.currentTimeMillis(), cv);
    }
}
