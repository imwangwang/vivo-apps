package com.vivo.services.fingerprintpayment;

import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import com.vivo.common.utils.VLog;
import java.util.HashMap;
import vendor.vivo.hardware.sectee.IGetAttkTypeCB;
import vendor.vivo.hardware.sectee.ISecTee;
import vendor.vivo.hardware.sectee.V1_0.IGetAttkTypeCB;

/* loaded from: classes5.dex */
public class SoterModel {
    private static final int AIDL_VERSION_START = 14;
    private static final String ISECTEE_DESCRIPTOR = "vendor.vivo.hardware.sectee.ISecTee/default";
    private static final String TAG = "SoterModel";
    private static HashMap<Integer, String> outMap = new HashMap<>();

    private int getVendorVersion() {
        try {
            String vendorVer = SystemProperties.get("ro.vendor.build.version.release");
            VLog.d(TAG, "vendor version is " + vendorVer);
            if (vendorVer != null) {
                return Integer.parseInt(vendorVer);
            }
            return 0;
        } catch (Exception e) {
            VLog.e(TAG, "Get vendor version error: " + e.getMessage());
            return 0;
        }
    }

    private ISecTee getSecTee() throws InterruptedException {
        VLog.d(TAG, "getSecTee enter");
        IBinder binder = ServiceManager.getService("vendor.vivo.hardware.sectee.ISecTee/default");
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
                    VLog.e(TAG, ie.toString());
                }
                retryCount = retryCount2;
            } else {
                mSecteeService = ISecTee.Stub.asInterface(binder);
                retryCount = retryCount2;
            }
        }
        return mSecteeService;
    }

    public int hasBindRpmb() {
        VLog.d(TAG, "class: SoterModel func: hasBindRpmb enter");
        try {
            int vendorVer = getVendorVersion();
            if (vendorVer >= 14) {
                ISecTee secService = getSecTee();
                if (secService == null) {
                    VLog.e(TAG, "AIDL: ISecTee.getService() failed: secteeService is null");
                    return -1;
                }
                int result = secService.hasBindRpmb();
                return result;
            }
            vendor.vivo.hardware.sectee.V1_0.ISecTee secService2 = vendor.vivo.hardware.sectee.V1_0.ISecTee.getService();
            if (secService2 == null) {
                VLog.e(TAG, "HIDL: ISecTee.getService() failed: secteeService is null");
                return -1;
            }
            int result2 = secService2.hasBindRpmb();
            return result2;
        } catch (RemoteException e) {
            VLog.e(TAG, "Cannot connect to ISecTee Service", e);
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public String getAttkType() {
        VLog.d(TAG, "class: SoterModel func: getAttkType enter");
        String show = null;
        try {
            int vendorVer = getVendorVersion();
            if (vendorVer >= 14) {
                ISecTee secService = getSecTee();
                if (secService == null) {
                    VLog.e(TAG, "AIDL: ISecTee.getService() failed: secteeService is null");
                    return "error";
                }
                GetAttkTypeCB cb = new GetAttkTypeCB();
                secService.getAttkType(cb);
                while (show == null) {
                    show = cb.getResult();
                }
                String str = show;
                return str;
            }
            vendor.vivo.hardware.sectee.V1_0.ISecTee secService2 = vendor.vivo.hardware.sectee.V1_0.ISecTee.getService();
            if (secService2 == null) {
                VLog.e(TAG, "HIDL: ISecTee.getService() failed: secteeService is null");
                return "error";
            }
            HidlGetAttkTypeCB cb2 = new HidlGetAttkTypeCB();
            secService2.getAttkType(cb2);
            while (show == null) {
                show = cb2.getResult();
            }
            String str2 = show;
            return str2;
        } catch (RemoteException e) {
            VLog.e(TAG, "Cannot connect to ISecTee Service", e);
            return "error";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "error";
        }
    }

    public void init() {
        outMap.put(0, "0,无密钥");
        outMap.put(2, "2,一机一密");
        outMap.put(3, "3,证书密钥");
        outMap.put(4, "4,无密钥");
        outMap.put(6, "6,一机一密");
        outMap.put(7, "7,证书密钥");
        outMap.put(8, "8,无密钥");
        outMap.put(10, "10,一机一密");
        outMap.put(11, "11,证书密钥");
        outMap.put(12, "12,无密钥");
        outMap.put(14, "14,一机一密");
        outMap.put(15, "15,证书密钥");
    }

    class GetAttkTypeCB extends IGetAttkTypeCB.Stub {
        private String result = null;

        GetAttkTypeCB() {
        }

        @Override // vendor.vivo.hardware.sectee.IGetAttkTypeCB
        public void onValues(int resultCode, int type) {
            VLog.e(SoterModel.TAG, "GetAttkTypeCB Come In");
            try {
                if (SystemProperties.get("ro.vivo.soter.version").equals("2")) {
                    type += 8;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.result = "ResultCode: " + String.valueOf(resultCode) + ", " + ((String) SoterModel.outMap.get(Integer.valueOf(type)));
        }

        @Override // vendor.vivo.hardware.sectee.IGetAttkTypeCB
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // vendor.vivo.hardware.sectee.IGetAttkTypeCB
        public String getInterfaceHash() {
            return "e674d38d403535d18b22b9242d9afc8cc25b0a0b";
        }

        public String getResult() {
            String str = this.result;
            this.result = null;
            return str;
        }
    }

    class HidlGetAttkTypeCB extends IGetAttkTypeCB.Stub {
        private String result = null;

        HidlGetAttkTypeCB() {
        }

        @Override // vendor.vivo.hardware.sectee.V1_0.IGetAttkTypeCB
        public void onValues(int resultCode, int type) {
            VLog.e(SoterModel.TAG, "GetAttkTypeCB Come In");
            try {
                if (SystemProperties.get("ro.vivo.soter.version").equals("2")) {
                    type += 8;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.result = "ResultCode: " + String.valueOf(resultCode) + ", " + ((String) SoterModel.outMap.get(Integer.valueOf(type)));
        }

        public String getResult() {
            String str = this.result;
            this.result = null;
            return str;
        }
    }
}
