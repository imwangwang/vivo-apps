package vivo.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes5.dex */
public class NetEntryUtil {
    public static final int ACCESS_AUDIO = 16;
    public static final int ACCESS_FACE_INFO = 40;
    public static final int ACCESS_FINGERPRINT_INFO = 39;
    public static final int ACCESS_IMAGE = 14;
    public static final int ACCESS_IMEI_INFO = 41;
    public static final int ACCESS_INSTALLED_PACKAGES = 43;
    public static final int ACCESS_LOCATION_INFO = 17;
    public static final int ACCESS_MAC_INFO = 42;
    public static final int ACCESS_MEDIA_FILES = 38;
    public static final int ACCESS_VIDEO = 15;
    public static final int BLUETOOTH_WIRELESS_INTERFACE = 31;
    public static final int CALL_PHONE = 32;
    public static final int COLLECT_FACE_INFO = 37;
    public static final int DATA_NETWORK_TRANSMIT_DATA = 28;
    private static SimpleDateFormat DATE_FORMAT = null;
    public static final int DELETE_CALENDAR = 22;
    public static final int DELETE_CALL_LOG = 19;
    public static final int DELETE_CONTACTS = 18;
    public static final int DELETE_MMS = 21;
    public static final int DELETE_SMS = 20;
    public static final int EDIT_CALENDAR = 27;
    public static final int EDIT_CALL_LOG = 24;
    public static final int EDIT_CONTACTS = 23;
    public static final int EDIT_MMS = 26;
    public static final int EDIT_SMS = 25;
    public static final int LOCAL_RECORDING = 2;
    public static final int LOCATION = 6;
    public static final int NFC_WIRELESS_INTERFACE = 30;
    public static final int PHOTO_OR_CAMERA = 4;
    public static final int READ_BROWSER_HISTORY = 12;
    public static final int READ_CALENDAR = 13;
    public static final int READ_CALL_LOG = 9;
    public static final int READ_CONTACTS = 8;
    public static final int READ_MMS = 11;
    public static final int READ_PHONE_NUMBER = 7;
    public static final int READ_SMS = 10;
    public static final int RECEIVED_MESSAGE = 5;
    public static final int SCREENSHOT_OR_RECORD = 3;
    public static final int SEND_MMS = 34;
    public static final int SEND_SMS = 33;
    private static final String TAG = "cnalifs";
    public static final int TURN_ON_BLUETOOTH = 45;
    public static final int TURN_ON_CALL_RECORDING = 1;
    public static final int TURN_ON_DATA_NETWORK = 35;
    public static final int TURN_ON_NFC = 44;
    public static final int TURN_ON_WLAN = 36;
    public static final int WLAN_TRANSMIT_DATA = 29;
    private static final String NET_ENTRY_PROPERTY = "ro.vivo.net.entry";
    private static boolean sIsNetEntryOpen = MediaMetrics.Value.YES.equals(SystemProperties.get(NET_ENTRY_PROPERTY, MediaMetrics.Value.NO));
    private static ArrayMap<Integer, String> sOperationMap = new ArrayMap<>();

    static {
        sOperationMap.put(1, "开启通话录音");
        sOperationMap.put(2, "本地录音");
        sOperationMap.put(3, "后台截屏/录屏");
        sOperationMap.put(4, "拍照/摄像（打开摄像头）");
        sOperationMap.put(5, "接收短信");
        sOperationMap.put(6, "定位");
        sOperationMap.put(37, "采集人脸识别信息");
        sOperationMap.put(7, "读取用户本机号码");
        sOperationMap.put(8, "读取电话本数据");
        sOperationMap.put(9, "读取通话记录");
        sOperationMap.put(10, "读取短信数据");
        sOperationMap.put(11, "读取彩信数据");
        sOperationMap.put(12, "读取上网记录");
        sOperationMap.put(13, "读取日程表数据");
        sOperationMap.put(14, "读取图片");
        sOperationMap.put(15, "读取视频");
        sOperationMap.put(16, "读取音频");
        sOperationMap.put(38, "读取多媒体影音文件");
        sOperationMap.put(39, "读取指纹识别信息");
        sOperationMap.put(40, "读取人脸识别信息");
        sOperationMap.put(41, "读取IMEI信息");
        sOperationMap.put(42, "读取MAC信息");
        sOperationMap.put(43, "读取应用软件列表");
        sOperationMap.put(17, "读取定位信息");
        sOperationMap.put(18, "删除电话本数据");
        sOperationMap.put(19, "删除通话记录");
        sOperationMap.put(20, "删除短信数据");
        sOperationMap.put(21, "删除彩信数据");
        sOperationMap.put(22, "删除日程表数据");
        sOperationMap.put(23, "修改用户电话本数据");
        sOperationMap.put(24, "修改通话记录");
        sOperationMap.put(25, "修改短信数据");
        sOperationMap.put(26, "修改彩信数据");
        sOperationMap.put(27, "修改日程表数据");
        sOperationMap.put(28, "移动通信网络数据连接传送数据");
        sOperationMap.put(29, "WLAN 网络连接传送数据");
        sOperationMap.put(30, "NFC传送数据");
        sOperationMap.put(31, "蓝牙传送数据");
        sOperationMap.put(32, "拨打电话");
        sOperationMap.put(33, "发送短信");
        sOperationMap.put(34, "发送彩信");
        sOperationMap.put(35, "开启数据网络连接");
        sOperationMap.put(36, "开启WLAN");
        sOperationMap.put(44, "开启NFC");
        sOperationMap.put(45, "开启蓝牙");
        DATE_FORMAT = new SimpleDateFormat("MM月dd日 HH:mm:ss");
    }

    private static String getTimeToDate() {
        return DATE_FORMAT.format(new Date(System.currentTimeMillis()));
    }

    public static boolean isNetEntryOpen() {
        return sIsNetEntryOpen;
    }

    public static void outputOperationInfoNoCallerInfo(int operaKey, String method, String... params) {
        if (sIsNetEntryOpen) {
            String timeStr = getTimeToDate();
            String operStr = sOperationMap.get(Integer.valueOf(operaKey));
            String operation = " " + operStr;
            if (TextUtils.isEmpty(method)) {
                method = Thread.currentThread().getStackTrace()[3].getMethodName();
            }
            StringBuffer stringBuffer = new StringBuffer().append(timeStr).append(" :[" + method + NavigationBarInflaterView.SIZE_MOD_END).append(operation);
            if (params != null && params.length > 0) {
                stringBuffer = stringBuffer.append("..");
                for (String param : params) {
                    stringBuffer = stringBuffer.append(param).append(" ");
                }
            }
            Log.i(TAG, stringBuffer.toString());
        }
    }

    public static void outputOperationInfo(Context context, String pkgName, int uid, CharSequence appLabel, int operaKey, String method, String... params) {
        String pkgName2;
        CharSequence appLabel2;
        String method2;
        if (sIsNetEntryOpen) {
            String timeStr = getTimeToDate();
            if (context != null) {
                PackageManager packageManager = context.getPackageManager();
                pkgName2 = TextUtils.isEmpty(pkgName) ? getAppPkgName(packageManager, uid) : pkgName;
                if (!TextUtils.isEmpty(appLabel)) {
                    appLabel2 = appLabel;
                } else {
                    appLabel2 = getAppLabel(packageManager, pkgName2);
                }
            } else {
                pkgName2 = pkgName;
                appLabel2 = appLabel;
            }
            CharSequence appLabel3 = " <" + ((Object) appLabel2) + ">";
            String operStr = sOperationMap.get(Integer.valueOf(operaKey));
            String keyWord = NavigationBarInflaterView.SIZE_MOD_START + pkgName2 + NavigationBarInflaterView.SIZE_MOD_END;
            String operation = " " + operStr;
            if (!TextUtils.isEmpty(method)) {
                method2 = method;
            } else {
                method2 = Thread.currentThread().getStackTrace()[3].getMethodName();
            }
            StringBuffer stringBuffer = new StringBuffer().append(timeStr).append(appLabel3).append(keyWord).append(keyWord).append(":[" + method2 + NavigationBarInflaterView.SIZE_MOD_END).append(operation);
            if (params != null && params.length > 0) {
                stringBuffer = stringBuffer.append("..");
                for (String param : params) {
                    stringBuffer = stringBuffer.append(param).append(" ");
                }
            }
            Log.i(TAG, stringBuffer.toString());
        }
    }

    private static String getAppPkgName(PackageManager packageManager, int uid) {
        try {
            String[] pkgs = packageManager.getPackagesForUid(uid);
            if (pkgs == null || pkgs.length <= 0) {
                return null;
            }
            String pkgName = pkgs[0];
            return pkgName;
        } catch (Exception e) {
            return null;
        }
    }

    private static CharSequence getAppLabel(PackageManager packageManager, String pkgName) {
        if (TextUtils.isEmpty(pkgName)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(pkgName, 0);
            CharSequence lable = applicationInfo.loadLabel(packageManager);
            return lable;
        } catch (Exception e) {
            return pkgName;
        }
    }
}
