package com.vivo.services.attest;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.hardware.biometrics.SensorLocationInternal;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Base64;
import com.android.internal.logging.nano.MetricsProto;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import vendor.vivo.hardware.sectee.IBioAttestCB;
import vendor.vivo.hardware.sectee.ISecTee;
import vendor.vivo.hardware.sectee.V1_0.IBioAttestCB;

/* loaded from: classes5.dex */
public class VivoAttestManager extends AttestManagerV1 {
    private static final int AIDL_VERSION_START = 14;
    private static final int BIOAUTH_INVOKE_CMD = 1544;
    private static final int BIOMANAGER_VERSION = 1;
    private static final String BIO_EXT_UDFP_SENSOR_FLAG = "GET_UDFP_SENSOR_LOCATION";
    private static final int BIO_TYPE_FP = 1;
    public static final int DEFAULT_SENSOR_HEIGHT = 190;
    public static final int DEFAULT_SENSOR_WIDTH = 190;
    public static final int DEFAULT_SENSOR_X = 445;
    public static final int DEFAULT_SENSOR_Y = 1829;
    public static final String ISECTEE_DESCRIPTOR = "vendor.vivo.hardware.sectee.ISecTee/default";
    private static final int SENSOR_TYPE_OPTICAL = 3;
    private static final int SENSOR_TYPE_ULTRASONIC = 2;
    private static final int SENSOR_TYPE_ULTRASONIC_AREA = 6;
    private static final String TAG = "vivoAttest";
    private FingerprintManager fpManager;
    private int mBioType;
    private Context mContext;

    public VivoAttestManager(Context context, int bioType) {
        this.fpManager = null;
        this.mContext = context;
        this.mBioType = bioType;
        this.fpManager = (FingerprintManager) context.getSystemService(Context.FINGERPRINT_SERVICE);
    }

    private boolean isFpSupported() {
        if (this.mContext.getPackageManager().hasSystemFeature(PackageManager.FEATURE_FINGERPRINT)) {
            return true;
        }
        return false;
    }

    private static FingerprintSensorPropertiesInternal getFingerprintSensorTypeInternal(Context context) {
        List<FingerprintSensorPropertiesInternal> sensorProperties = getSensorProperties(context);
        if (sensorProperties != null && sensorProperties.size() > 0) {
            return sensorProperties.get(0);
        }
        return null;
    }

    public static List<FingerprintSensorPropertiesInternal> getSensorProperties(Context context) {
        FingerprintManager fm;
        PackageManager pm = context.getPackageManager();
        if (pm != null && pm.hasSystemFeature(PackageManager.FEATURE_FINGERPRINT) && (fm = (FingerprintManager) context.getSystemService(FingerprintManager.class)) != null) {
            return fm.getSensorPropertiesInternal();
        }
        return null;
    }

    public static int getFingerprintType(Context context) {
        FingerprintSensorPropertiesInternal properties = getFingerprintSensorTypeInternal(context);
        if (properties != null) {
            return properties.sensorType;
        }
        return 0;
    }

    public static Rect getFingerprintSensorLocation(Context context) {
        Rect location = new Rect(445, 1910, MetricsProto.MetricsEvent.ACTION_PERMISSION_GRANT_READ_CALENDAR, 2100);
        FingerprintSensorPropertiesInternal properties = getFingerprintSensorTypeInternal(context);
        if (properties != null) {
            propertiesToRect(properties, location);
        }
        return location;
    }

    public static Rect propertiesToRect(FingerprintSensorPropertiesInternal properties, Rect r) {
        Rect location = r != null ? r : new Rect();
        SensorLocationInternal sli = properties.getLocation();
        int deltaX = sli.sensorWidth / 2;
        int deltaY = sli.sensorHeight / 2;
        location.left = sli.sensorLocationX - deltaX;
        location.top = sli.sensorLocationY - deltaY;
        location.right = sli.sensorLocationX + deltaX;
        location.bottom = sli.sensorLocationY + deltaY;
        return location;
    }

    private boolean isUdfp() {
        int sensorType = getFingerprintType(this.mContext);
        if (sensorType == 2 || sensorType == 3 || sensorType == 6) {
            return true;
        }
        return false;
    }

    private String getAppPublicKey(Context context) {
        String pkgname = context.getPackageName();
        PackageManager manager = context.getPackageManager();
        if (pkgname != null && manager != null) {
            try {
                PackageInfo packageInfo = manager.getPackageInfo(pkgname, 64);
                if (packageInfo != null && packageInfo.signatures.length > 0) {
                    Signature signatures = packageInfo.signatures[0];
                    PublicKey publicKey = signatures.getPublicKey();
                    if (publicKey != null) {
                        return new String(Base64.encode(publicKey.getEncoded(), 0));
                    }
                    return null;
                }
                return null;
            } catch (PackageManager.NameNotFoundException e) {
                com.vivo.common.utils.VLog.e(TAG, "NameNotFoundException", e);
                return null;
            } catch (CertificateException e2) {
                com.vivo.common.utils.VLog.e(TAG, "CertificateException", e2);
                return null;
            }
        }
        return null;
    }

    private int getVendorVersion() {
        try {
            String vendorVer = SystemProperties.get("ro.vendor.build.version.release");
            com.vivo.common.utils.VLog.d(TAG, "vendor version is " + vendorVer);
            if (vendorVer != null) {
                return Integer.parseInt(vendorVer);
            }
            return 0;
        } catch (Exception e) {
            com.vivo.common.utils.VLog.e(TAG, "Get vendor version error: " + e.getMessage());
            return 0;
        }
    }

    private ISecTee getSecTee() throws InterruptedException {
        com.vivo.common.utils.VLog.d(TAG, "getSecTee enter");
        IBinder binder = ServiceManager.getService(ISECTEE_DESCRIPTOR);
        ISecTee mSecteeService = null;
        int retryCount = 3;
        while (mSecteeService == null) {
            int retryCount2 = retryCount - 1;
            if (retryCount <= 0) {
                break;
            }
            if (binder == null) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException ie) {
                    com.vivo.common.utils.VLog.e(TAG, ie.toString());
                }
                retryCount = retryCount2;
            } else {
                mSecteeService = ISecTee.Stub.asInterface(binder);
                retryCount = retryCount2;
            }
        }
        return mSecteeService;
    }

    @Override // com.vivo.services.attest.AttestManagerV1
    public int getSupportBIOTypes(Context context) {
        if (isFpSupported()) {
            if (isUdfp()) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override // com.vivo.services.attest.AttestManagerV1
    public boolean startBIOManager(Context context, int authType) {
        com.vivo.common.utils.VLog.i(TAG, "startBIOManager enter");
        try {
            Intent intent = new Intent(Intent.ACTION_MAIN);
            intent.setAction(Settings.ACTION_SETTINGS);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.vivo.services.attest.AttestManager
    public int getVersion() {
        return 1;
    }

    @Override // com.vivo.services.attest.AttestManagerV1
    public String getBIOExtInfo(int bioType, String flag) throws JSONException {
        com.vivo.common.utils.VLog.i(TAG, "getExtInfo enter");
        if (isUdfp() && bioType == 1 && flag.equals(BIO_EXT_UDFP_SENSOR_FLAG)) {
            JSONObject udfp = new JSONObject();
            Rect mRect = getFingerprintSensorLocation(this.mContext);
            try {
                udfp.put("type", "udfp");
                if (mRect != null) {
                    udfp.put("x", mRect.left);
                    udfp.put("y", mRect.top);
                    udfp.put("width", mRect.right - mRect.left);
                    udfp.put("height", mRect.bottom - mRect.top);
                } else {
                    udfp.put("x", 445);
                    udfp.put("y", 1829);
                    udfp.put("width", 190);
                    udfp.put("height", 190);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                com.vivo.common.utils.VLog.i(TAG, "getExtInfo fail");
            }
            return udfp.toString();
        }
        return null;
    }

    private static String bytesToHex(byte[] data) {
        if (data == null) {
            return null;
        }
        StringBuilder str = new StringBuilder();
        for (byte b : data) {
            String hex = Integer.toHexString(b & 255);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            str.append(hex.toLowerCase());
        }
        return str.toString();
    }

    private static byte[] intToArray(int value) {
        byte[] valueArray = new byte[4];
        ByteBuffer bValue = ByteBuffer.wrap(valueArray);
        bValue.putInt(value);
        return bValue.array();
    }

    private ArrayList<Byte> byteArrayToList(byte[] bytes) {
        if (bytes != null) {
            ArrayList<Byte> arrayList = new ArrayList<>();
            for (byte b : bytes) {
                arrayList.add(Byte.valueOf(b));
            }
            return arrayList;
        }
        return null;
    }

    private byte[] byteListToArray(ArrayList<Byte> list) {
        if (list != null) {
            int len = list.size();
            byte[] bytes = new byte[len];
            for (int k = 0; k < len; k++) {
                bytes[k] = list.get(k).byteValue();
            }
            return bytes;
        }
        return null;
    }

    @Override // com.vivo.services.attest.AttestManagerV1
    public byte[] attestationRequest(Context context, byte[] req) {
        com.vivo.common.utils.VLog.d(TAG, "attestationRequest enter");
        if (context == null || req == null) {
            return null;
        }
        int tryTimes = 0;
        while (true) {
            int tryTimes2 = tryTimes + 1;
            if (tryTimes >= 2) {
                return null;
            }
            try {
                int vendorVer = getVendorVersion();
                if (vendorVer >= 14) {
                    ISecTee mSerivce = getSecTee();
                    if (mSerivce == null) {
                        com.vivo.common.utils.VLog.e(TAG, "AIDL: Cannot connect to ISecTee Service");
                    } else {
                        String packageName = context.getPackageName();
                        String appPublicKey = getAppPublicKey(context);
                        if (packageName != null && appPublicKey != null) {
                            int totalLength = packageName.length() + 4 + appPublicKey.length() + 4 + req.length;
                            BioAttestCB bioAttestCB = new BioAttestCB();
                            mSerivce.transactVivoBioAttest(totalLength, packageName.length(), packageName, appPublicKey.length(), appPublicKey, req, bioAttestCB);
                            int ret = bioAttestCB.getResult();
                            if (ret == 0) {
                                com.vivo.common.utils.VLog.d(TAG, "Request was handled successfully!");
                                byte[] result = bioAttestCB.getOutData();
                                if (result == null || result.length == 0) {
                                    byte[] result2 = intToArray(ret);
                                    return result2;
                                }
                                return result;
                            }
                            byte[] result3 = intToArray(ret);
                            return result3;
                        }
                        com.vivo.common.utils.VLog.e(TAG, "get package name of public key failed");
                        return null;
                    }
                } else {
                    vendor.vivo.hardware.sectee.V1_0.ISecTee mSerivce2 = vendor.vivo.hardware.sectee.V1_0.ISecTee.getService();
                    if (mSerivce2 == null) {
                        com.vivo.common.utils.VLog.e(TAG, "HIDL: Cannot connect to ISecTee Service");
                    } else {
                        String packageName2 = context.getPackageName();
                        String appPublicKey2 = getAppPublicKey(context);
                        if (packageName2 != null && appPublicKey2 != null) {
                            int totalLength2 = packageName2.length() + 4 + appPublicKey2.length() + 4 + req.length;
                            ArrayList<Byte> reqList = byteArrayToList(req);
                            HidlBioAttestCB bioAttestCB2 = new HidlBioAttestCB();
                            mSerivce2.transactVivoBioAttest(totalLength2, packageName2.length(), packageName2, appPublicKey2.length(), appPublicKey2, reqList, bioAttestCB2);
                            int ret2 = bioAttestCB2.getResult();
                            if (ret2 == 0) {
                                com.vivo.common.utils.VLog.d(TAG, "Request was handled successfully!");
                                ArrayList<Byte> resp = bioAttestCB2.getOutData();
                                if (resp != null && resp.size() != 0) {
                                    byte[] result4 = byteListToArray(resp);
                                    return result4;
                                }
                                byte[] result5 = intToArray(ret2);
                                return result5;
                            }
                            byte[] result6 = intToArray(ret2);
                            return result6;
                        }
                        com.vivo.common.utils.VLog.e(TAG, "get package name of public key failed");
                        return null;
                    }
                }
            } catch (RemoteException ex) {
                com.vivo.common.utils.VLog.e(TAG, "Cannot connect to ISecTee Service", ex);
            } catch (Exception ex2) {
                ex2.printStackTrace();
            }
            tryTimes = tryTimes2;
        }
    }

    static class BioAttestCB extends IBioAttestCB.Stub {
        private byte[] mOutData = null;
        private int mResult;

        BioAttestCB() {
        }

        @Override // vendor.vivo.hardware.sectee.IBioAttestCB
        public void onValues(int resultCode, byte[] outData) {
            this.mResult = resultCode;
            com.vivo.common.utils.VLog.e(VivoAttestManager.TAG, "outData.length: " + outData.length);
            if (this.mOutData == null && outData.length > 0) {
                this.mOutData = new byte[outData.length];
                System.arraycopy(outData, 0, this.mOutData, 0, outData.length);
            }
        }

        @Override // vendor.vivo.hardware.sectee.IBioAttestCB
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // vendor.vivo.hardware.sectee.IBioAttestCB
        public String getInterfaceHash() {
            return "e674d38d403535d18b22b9242d9afc8cc25b0a0b";
        }

        public int getResult() {
            return this.mResult;
        }

        public byte[] getOutData() {
            return this.mOutData;
        }
    }

    static class HidlBioAttestCB extends IBioAttestCB.Stub {
        private ArrayList<Byte> mOutData;
        private int mResult;

        HidlBioAttestCB() {
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.IBioAttestCB
        public void onValues(int resultCode, ArrayList<Byte> outData) {
            this.mResult = resultCode;
            this.mOutData = outData;
        }

        public int getResult() {
            return this.mResult;
        }

        public ArrayList<Byte> getOutData() {
            return this.mOutData;
        }
    }
}
