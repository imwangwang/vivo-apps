package android.util;

import android.content.Context;
import android.graphics.Point;
import android.os.FtBuild;
import android.os.SystemProperties;
import com.vivo.common.utils.VLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import vivo.app.VivoFrameworkFactory;
import vivo.app.common.AbsVivoCommonManager;

/* loaded from: classes4.dex */
public class FtDeviceInfo {
    public static final boolean COMMON_RADIUS_SUPPORT;
    private static final String TAG = "FtDeviceInfo";
    private static final String THM_PATH;
    private static final String UNKNOWN = "unknown";
    private static final String deviceType;
    private static final String mProductName;
    private static String thermal_path = null;
    private static String shell_therm_path = null;
    private static String soc_max_therm_path = null;
    private static String vir_amb_therm_path = null;
    private static String soc_qcom_therm_path0 = null;
    private static String soc_qcom_therm_path1 = null;
    private static String soc_qcom_therm_path2 = null;

    static {
        THM_PATH = FtBuild.isUnisocPlatform() ? "sys/devices/virtual/thermal/" : "sys/class/thermal/";
        deviceType = SystemProperties.get("ro.vivo.device.type", "phone");
        mProductName = SystemProperties.get("ro.vivo.product.model", "unknown");
        COMMON_RADIUS_SUPPORT = FtFeature.isFeatureSupport("vivo.software.commonradius");
    }

    public static int getUpRoundRaidus(Context context) {
        if (COMMON_RADIUS_SUPPORT) {
            return (int) context.getResources().getDimension(51118207);
        }
        return (int) context.getResources().getDimension(51118397);
    }

    public static int getDnRoundRaidus(Context context) {
        if (COMMON_RADIUS_SUPPORT) {
            return (int) context.getResources().getDimension(51118206);
        }
        return (int) context.getResources().getDimension(51118396);
    }

    public static int getFoldedUpRoundRaidus(Context context) {
        return (int) context.getResources().getDimension(51118241);
    }

    public static int getFoldedDnRoundRaidus(Context context) {
        return (int) context.getResources().getDimension(51118240);
    }

    public static int getEarUpWidth(Context context) {
        return (int) context.getResources().getDimension(51118235);
    }

    public static int getEarDnWidth(Context context) {
        return (int) context.getResources().getDimension(51118231);
    }

    public static int getEarHeight(Context context) {
        return (int) context.getResources().getDimension(51118232);
    }

    public static Point getPortraitEarPosition(Context context) {
        return new Point((int) context.getResources().getDimension(51118233), (int) context.getResources().getDimension(51118234));
    }

    public static int getGestureBarHeight(Context context) {
        return (int) context.getResources().getDimension(51118299);
    }

    public static String getEmmcId() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_emmc_id");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getUFSId() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_ufs_id");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getEmmcName() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_emmc_name");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getUFSModel() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_ufs_model");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getStorageLifeTimeA() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_st_life_a");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getStorageLifeTimeB() {
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return null;
            }
            String id = vcm.doCommonJob("get_st_life_b");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean initShellThermalPath() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.initShellThermalPath():boolean");
    }

    public static int getShellTempure() throws IOException {
        StringBuilder sb;
        BufferedReader br = null;
        if (shell_therm_path == null) {
            VLog.v(TAG, " shell_therm_path is null");
            if (!initShellThermalPath()) {
                VLog.v(TAG, " initShellThermalPath failed ");
                return -1;
            }
        }
        try {
            try {
                File f = new File(shell_therm_path);
                br = new BufferedReader(new FileReader(f));
                String getline = br.readLine();
                realtemp = getline != null ? Integer.parseInt(getline) / 1000 : -1;
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (Exception e) {
                    VLog.e(TAG, " getShellTempure BufferedReader close failed " + e.getMessage());
                }
                throw th;
            }
        } catch (Exception e2) {
            VLog.e(TAG, "getShellTempure get Shell Tempure error : " + e2.getMessage());
            try {
                br.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append(" getShellTempure BufferedReader close failed ").append(e.getMessage()).toString());
                return realtemp;
            }
        }
        try {
            br.close();
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            VLog.e(TAG, sb.append(" getShellTempure BufferedReader close failed ").append(e.getMessage()).toString());
            return realtemp;
        }
        return realtemp;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean initSocThermalPath() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.initSocThermalPath():boolean");
    }

    public static int getSocTempure() throws IOException {
        StringBuilder sb;
        BufferedReader br = null;
        if (soc_max_therm_path == null) {
            VLog.v(TAG, " soc_max_therm_path is null");
            if (!initSocThermalPath()) {
                VLog.v(TAG, " initSoc_maxThermalPath failed ");
                return -1;
            }
        }
        try {
            try {
                File f = new File(soc_max_therm_path);
                br = new BufferedReader(new FileReader(f));
                String getline = br.readLine();
                realtemp = getline != null ? Integer.parseInt(getline) / 1000 : -1;
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (Exception e) {
                    VLog.e(TAG, " getSoc_maxTempure BufferedReader close failed " + e.getMessage());
                }
                throw th;
            }
        } catch (Exception e2) {
            VLog.e(TAG, "getSoc_maxTempure get Soc Tempure error : " + e2.getMessage());
            try {
                br.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append(" getSoc_maxTempure BufferedReader close failed ").append(e.getMessage()).toString());
                return realtemp;
            }
        }
        try {
            br.close();
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            VLog.e(TAG, sb.append(" getSoc_maxTempure BufferedReader close failed ").append(e.getMessage()).toString());
            return realtemp;
        }
        return realtemp;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean initSocQcomThermalPath() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.initSocQcomThermalPath():boolean");
    }

    public static int[] getSocQcomTempure() throws IOException {
        StringBuilder sb;
        int[] arr = new int[3];
        int realtemp0 = -1;
        int realtemp1 = -1;
        int realtemp2 = -1;
        BufferedReader br = null;
        BufferedReader br1 = null;
        BufferedReader br2 = null;
        if ("PD2303".equals(getProductName())) {
            if (soc_qcom_therm_path0 == null && soc_qcom_therm_path1 == null && soc_qcom_therm_path2 == null && !initSocQcomThermalPath()) {
                VLog.v(TAG, " initSoc_maxThermalPath failed ");
                return arr;
            }
            try {
                try {
                    File f = new File(soc_qcom_therm_path0);
                    File f1 = new File(soc_qcom_therm_path1);
                    File f2 = new File(soc_qcom_therm_path2);
                    br = new BufferedReader(new FileReader(f));
                    br1 = new BufferedReader(new FileReader(f1));
                    br2 = new BufferedReader(new FileReader(f2));
                    String getline = br.readLine();
                    String getline1 = br1.readLine();
                    String getline2 = br2.readLine();
                    if (getline != null) {
                        realtemp0 = Integer.parseInt(getline) / 1000;
                        realtemp1 = Integer.parseInt(getline1) / 1000;
                        realtemp2 = Integer.parseInt(getline2) / 1000;
                    }
                    arr[0] = realtemp0;
                    arr[1] = realtemp1;
                    arr[2] = realtemp2;
                } catch (Exception e) {
                    VLog.e(TAG, "getSoc_qcomTempure get Soc Tempure error : " + e.getMessage());
                    try {
                        br.close();
                        br1.close();
                        br2.close();
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        VLog.e(TAG, sb.append(" getSoc_qcomTempure BufferedReader close failed ").append(e.getMessage()).toString());
                        return arr;
                    }
                }
                try {
                    br.close();
                    br1.close();
                    br2.close();
                } catch (Exception e3) {
                    e = e3;
                    sb = new StringBuilder();
                    VLog.e(TAG, sb.append(" getSoc_qcomTempure BufferedReader close failed ").append(e.getMessage()).toString());
                    return arr;
                }
                return arr;
            } catch (Throwable th) {
                try {
                    br.close();
                    br1.close();
                    br2.close();
                } catch (Exception e4) {
                    VLog.e(TAG, " getSoc_qcomTempure BufferedReader close failed " + e4.getMessage());
                }
                throw th;
            }
        }
        return null;
    }

    public static String getProductName() {
        return mProductName;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00fd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean initAmbThermalPath() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.initAmbThermalPath():boolean");
    }

    public static int getAmbTempure() throws IOException {
        StringBuilder sb;
        BufferedReader br = null;
        if (vir_amb_therm_path == null) {
            VLog.v(TAG, " vir_amb_therm_path is null");
            if (!initAmbThermalPath()) {
                VLog.v(TAG, " initVir_ambThermalPath failed ");
                return -1;
            }
        }
        try {
            try {
                File f = new File(vir_amb_therm_path);
                br = new BufferedReader(new FileReader(f));
                String getline = br.readLine();
                realtemp = getline != null ? Integer.parseInt(getline) / 1000 : -1;
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (Exception e) {
                    VLog.e(TAG, " getVir_ambTempure BufferedReader close failed " + e.getMessage());
                }
                throw th;
            }
        } catch (Exception e2) {
            VLog.e(TAG, "getVir_ambTempure get Amb Tempure error : " + e2.getMessage());
            try {
                br.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append(" getVir_ambTempure BufferedReader close failed ").append(e.getMessage()).toString());
                return realtemp;
            }
        }
        try {
            br.close();
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            VLog.e(TAG, sb.append(" getVir_ambTempure BufferedReader close failed ").append(e.getMessage()).toString());
            return realtemp;
        }
        return realtemp;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00fc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean initBoardThermalPath() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.initBoardThermalPath():boolean");
    }

    public static int getBoardTempure() throws IOException {
        StringBuilder sb;
        BufferedReader br = null;
        if (thermal_path == null) {
            VLog.v(TAG, " thermal_path is null");
            if (!initBoardThermalPath()) {
                VLog.v(TAG, " initBoardThermalPath failed ");
                return -1;
            }
        }
        try {
            try {
                File f = new File(thermal_path);
                br = new BufferedReader(new FileReader(f));
                String getline = br.readLine();
                realtemp = getline != null ? Integer.parseInt(getline) / 1000 : -1;
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (Exception e) {
                    VLog.e(TAG, " BufferedReader close failed " + e.getMessage());
                }
                throw th;
            }
        } catch (Exception e2) {
            VLog.e(TAG, "get Board Tempure error : " + e2.getMessage());
            try {
                br.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append(" BufferedReader close failed ").append(e.getMessage()).toString());
                return realtemp;
            }
        }
        try {
            br.close();
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            VLog.e(TAG, sb.append(" BufferedReader close failed ").append(e.getMessage()).toString());
            return realtemp;
        }
        return realtemp;
    }

    public static String getDeviceType() {
        return deviceType;
    }

    public static String getInitHallState() throws IOException {
        String state;
        StringBuilder sb;
        state = "";
        FileInputStream is = null;
        try {
            try {
                is = new FileInputStream("sys/module/hall_sensor/parameters/hall_status");
                byte[] buffer = new byte[4096];
                int count = is.read(buffer);
                state = count > 0 ? new String(buffer, 0, count) : "";
            } catch (IOException e) {
                Slog.d(TAG, "No sys/module/hall_sensor/parameters/hall_status exception= " + e);
                if (is != null) {
                    try {
                        is.close();
                    } catch (IOException e2) {
                        e = e2;
                        sb = new StringBuilder();
                        Slog.d(TAG, sb.append("is.close failed exception= ").append(e).toString());
                        Slog.d(TAG, "sys/module/hall_sensor/parameters/hall_status : " + state);
                        return state;
                    }
                }
            }
            try {
                is.close();
            } catch (IOException e3) {
                e = e3;
                sb = new StringBuilder();
                Slog.d(TAG, sb.append("is.close failed exception= ").append(e).toString());
                Slog.d(TAG, "sys/module/hall_sensor/parameters/hall_status : " + state);
                return state;
            }
            Slog.d(TAG, "sys/module/hall_sensor/parameters/hall_status : " + state);
            return state;
        } catch (Throwable th) {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e4) {
                    Slog.d(TAG, "is.close failed exception= " + e4);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isShieldCertificated() throws java.io.IOException {
        /*
            java.lang.String r0 = "is.close failed exception= "
            java.lang.String r1 = "FtDeviceInfo"
            java.lang.String r2 = "ro.product.customize.comercial"
            java.lang.String r3 = ""
            java.lang.String r2 = android.os.SystemProperties.get(r2, r3)
            java.lang.String r3 = "VVT"
            boolean r2 = r3.equals(r2)
            r3 = 1
            if (r2 == 0) goto L17
            return r3
        L17:
            java.lang.String r2 = ""
            r4 = 0
            r5 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.lang.String r7 = "/sys/firmware/devicetree/base/chosen/vflag"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r4 = r6
            r6 = 64
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            int r7 = r4.read(r6)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            if (r7 <= r3) goto L35
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            int r9 = r7 + (-1)
            r8.<init>(r6, r5, r9)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r2 = r8
        L35:
            r4.close()     // Catch: java.lang.Exception -> L3a
        L39:
            goto L77
        L3a:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
        L40:
            java.lang.StringBuilder r0 = r7.append(r0)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            vivo.util.VSlog.d(r1, r0)
            goto L39
        L50:
            r3 = move-exception
            goto La0
        L52:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r7.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r8 = "No Certificate file exception= "
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> L50
            java.lang.StringBuilder r7 = r7.append(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L50
            vivo.util.VSlog.d(r1, r7)     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L77
            r4.close()     // Catch: java.lang.Exception -> L70
            goto L39
        L70:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            goto L40
        L77:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "isCertificate :"
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            vivo.util.VSlog.d(r1, r0)
            java.lang.String r0 = "0x"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L9e
            java.lang.String r0 = "04"
            boolean r0 = r2.endsWith(r0)
            if (r0 == 0) goto L9e
            goto L9f
        L9e:
            r3 = r5
        L9f:
            return r3
        La0:
            if (r4 == 0) goto Lbb
            r4.close()     // Catch: java.lang.Exception -> La6
            goto Lbb
        La6:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            vivo.util.VSlog.d(r1, r0)
        Lbb:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.util.FtDeviceInfo.isShieldCertificated():boolean");
    }
}
