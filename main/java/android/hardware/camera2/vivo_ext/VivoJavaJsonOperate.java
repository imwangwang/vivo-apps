package android.hardware.camera2.vivo_ext;

import android.telephony.ModemStatusTracker;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class VivoJavaJsonOperate {
    public static final int NULL_VALUE_JSON = -100;
    public static configCache jsonConfigCache;
    public static VivoJavaJsonOperate self;

    public static native long getJsonByName(String str);

    public static native long getVivoJsonResourceManager();

    public static native int parseJsonConfigToCache(String str, String str2, String str3, jsonConfigData jsonconfigdata);

    public static native void releaseJson(String str);

    static {
        try {
            System.loadLibrary("VivoJsonResourceManager_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e("StatsImage", "Error loading libVivoJsonResourceManager_jni JNI library");
            e.printStackTrace();
        }
    }

    public class Data {
        public String dataStringValue;
        public double doubleValue;

        public Data() {
        }
    }

    public class jsonConfigData {
        private List<Data> dataVec = new ArrayList();

        public jsonConfigData() {
        }

        public void passDataList(List<Data> list) {
            this.dataVec.addAll(list);
        }

        public String getString(int index) {
            if (index >= this.dataVec.size()) {
                return "";
            }
            return this.dataVec.get(index).dataStringValue;
        }

        public double getDouble(int index) {
            if (index >= this.dataVec.size()) {
                return -100.0d;
            }
            return this.dataVec.get(index).doubleValue;
        }

        public int getInt(int index) {
            return (int) getDouble(index);
        }

        public int size() {
            return this.dataVec.size();
        }
    }

    public class configCache {
        public jsonConfigData CAMERA_MANAGER;
        public jsonConfigData ComponentNameFromJson;
        public jsonConfigData DB_NAME_FromJson;
        public jsonConfigData ForBlockBroadcast;
        public jsonConfigData ForBlockBroadcastActivity;
        public jsonConfigData NeedExposeAllCameraForProtake;
        public jsonConfigData PROXY_NAME;
        public jsonConfigData SUPPORT_EXTENSION;
        public jsonConfigData SceneRecognize;
        public jsonConfigData SortSizeConfig;
        public jsonConfigData VivoCameraConfig;
        public jsonConfigData defaultSuperApps;
        public jsonConfigData isLowConfigPhone;
        public jsonConfigData isSetVibratePropertyOnOpenCloseCamera;
        public jsonConfigData itsMultiCameraAlignmentCfg_appConfig;
        public jsonConfigData itsMultiCameraAlignmentCfg_productFlag;
        public jsonConfigData mConstrainPackages;
        public jsonConfigData mDefaultCameraWhitePackages;
        public jsonConfigData mOEMPackages;
        public jsonConfigData mProjectSpecialPackages;
        public jsonConfigData mProtakePackages;
        public jsonConfigData projectSpecialFullSizeConfig_0;
        public jsonConfigData projectSpecialFullSizeConfig_0_1;
        public jsonConfigData projectSpecialFullSizeConfig_0_2;
        public jsonConfigData projectSpecialFullSizeConfig_1;
        public jsonConfigData projectSpecialFullSizeConfig_1_1;
        public jsonConfigData projectSpecialFullSizeConfig_2;
        public jsonConfigData projectSpecialFullSizeConfig_3;

        public configCache() {
            this.projectSpecialFullSizeConfig_1_1 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_0 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_1 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_0_2 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_0_1 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_2 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.projectSpecialFullSizeConfig_3 = VivoJavaJsonOperate.this.new jsonConfigData();
            this.isLowConfigPhone = VivoJavaJsonOperate.this.new jsonConfigData();
            this.itsMultiCameraAlignmentCfg_appConfig = VivoJavaJsonOperate.this.new jsonConfigData();
            this.itsMultiCameraAlignmentCfg_productFlag = VivoJavaJsonOperate.this.new jsonConfigData();
            this.isSetVibratePropertyOnOpenCloseCamera = VivoJavaJsonOperate.this.new jsonConfigData();
            this.NeedExposeAllCameraForProtake = VivoJavaJsonOperate.this.new jsonConfigData();
            this.DB_NAME_FromJson = VivoJavaJsonOperate.this.new jsonConfigData();
            this.CAMERA_MANAGER = VivoJavaJsonOperate.this.new jsonConfigData();
            this.VivoCameraConfig = VivoJavaJsonOperate.this.new jsonConfigData();
            this.SortSizeConfig = VivoJavaJsonOperate.this.new jsonConfigData();
            this.ComponentNameFromJson = VivoJavaJsonOperate.this.new jsonConfigData();
            this.ForBlockBroadcast = VivoJavaJsonOperate.this.new jsonConfigData();
            this.mProtakePackages = VivoJavaJsonOperate.this.new jsonConfigData();
            this.mProjectSpecialPackages = VivoJavaJsonOperate.this.new jsonConfigData();
            this.mOEMPackages = VivoJavaJsonOperate.this.new jsonConfigData();
            this.mConstrainPackages = VivoJavaJsonOperate.this.new jsonConfigData();
            this.mDefaultCameraWhitePackages = VivoJavaJsonOperate.this.new jsonConfigData();
            this.SUPPORT_EXTENSION = VivoJavaJsonOperate.this.new jsonConfigData();
            this.PROXY_NAME = VivoJavaJsonOperate.this.new jsonConfigData();
            this.SceneRecognize = VivoJavaJsonOperate.this.new jsonConfigData();
            this.defaultSuperApps = VivoJavaJsonOperate.this.new jsonConfigData();
            this.ForBlockBroadcastActivity = VivoJavaJsonOperate.this.new jsonConfigData();
        }
    }

    public static boolean ismDefaultCameraWhitePackagesPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.mDefaultCameraWhitePackages.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:mDefaultCameraWhitePackages");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:mDefaultCameraWhitePackages");
        return true;
    }

    public static boolean ismConstrainPackagesPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.mConstrainPackages.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:mConstrainPackages");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:mConstrainPackages");
        return true;
    }

    public static boolean isForBlockBroadcastPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.ForBlockBroadcast.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:ForBlockBroadcast");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:ForBlockBroadcast");
        return true;
    }

    public static boolean isForBlockBroadcastActivity(String activityName) {
        getInstance();
        String activityList = jsonConfigCache.ForBlockBroadcastActivity.getString(0);
        if (activityName == null || activityList == null || "".equals(activityList) || !activityList.contains(activityName)) {
            Log.d("VivoJavaJsonManager", "failed to find activity from config key:ForBlockBroadcastActivity");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find activityName:" + activityName + " from config key:ForBlockBroadcastActivity");
        return true;
    }

    public static boolean ismProtakePackagesPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.mProtakePackages.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:mProtakePackages");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:mProtakePackages");
        return true;
    }

    public static boolean ismProjectSpecialPackagesPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.mProjectSpecialPackages.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:mProjectSpecialPackages");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:mProjectSpecialPackages");
        return true;
    }

    public static boolean isVivoCameraConfigPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.VivoCameraConfig.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:VivoCameraConfig");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:VivoCameraConfig");
        return true;
    }

    public static boolean isSortSizeConfigPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.SortSizeConfig.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:SortSizeConfig");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:SortSizeConfig");
        return true;
    }

    public static boolean ismOEMPackagesPkg(String appName) {
        getInstance();
        String packageList = jsonConfigCache.mOEMPackages.getString(0);
        if (appName == null || packageList == null || "".equals(packageList) || !packageList.contains(appName)) {
            Log.d("VivoJavaJsonManager", "failed to find appName:" + appName + " from config key:mOEMPackages");
            return false;
        }
        Log.d("VivoJavaJsonManager", "success to find appName:" + appName + " from config key:mOEMPackages");
        return true;
    }

    public static String getitsMultiCameraAlignmentCfg_appConfigString() {
        getInstance();
        if (jsonConfigCache.itsMultiCameraAlignmentCfg_appConfig.size() > 0) {
            getInstance();
            String value = jsonConfigCache.itsMultiCameraAlignmentCfg_appConfig.getString(0);
            Log.d("VivoJavaJsonManager", "find key:itsMultiCameraAlignmentCfg_appConfig value:" + value);
            return value;
        }
        Log.d("VivoJavaJsonManager", "failed to find key:itsMultiCameraAlignmentCfg_appConfig");
        return "";
    }

    public static int getitsMultiCameraAlignmentCfg_productFlagInt() {
        getInstance();
        if (jsonConfigCache.itsMultiCameraAlignmentCfg_productFlag.size() > 0) {
            getInstance();
            int value = jsonConfigCache.itsMultiCameraAlignmentCfg_productFlag.getInt(0);
            Log.d("VivoJavaJsonManager", "find key:itsMultiCameraAlignmentCfg_productFlag value:" + value);
            return value;
        }
        Log.d("VivoJavaJsonManager", "failed to find key:itsMultiCameraAlignmentCfg_productFlag");
        return -100;
    }

    private VivoJavaJsonOperate() {
        jsonConfigCache = new configCache();
    }

    public static VivoJavaJsonOperate getInstance() {
        if (self == null) {
            Log.d("VivoJavaJsonManager", "create() called");
            self = new VivoJavaJsonOperate();
            parseAllJsonConfigToCache();
        }
        return self;
    }

    public static int parseAllJsonConfigToCache() {
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "1_1", jsonConfigCache.projectSpecialFullSizeConfig_1_1);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "0", jsonConfigCache.projectSpecialFullSizeConfig_0);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", ModemStatusTracker.MODEM_RESET_ENABLE, jsonConfigCache.projectSpecialFullSizeConfig_1);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "0_1", jsonConfigCache.projectSpecialFullSizeConfig_0_1);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "0_2", jsonConfigCache.projectSpecialFullSizeConfig_0_2);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "2", jsonConfigCache.projectSpecialFullSizeConfig_2);
        parseJsonConfigToCache("StaticProjectConfig.json", "projectSpecialFullSizeConfig", "3", jsonConfigCache.projectSpecialFullSizeConfig_3);
        parseJsonConfigToCache("StaticProjectConfig.json", "isLowConfigPhone", "", jsonConfigCache.isLowConfigPhone);
        parseJsonConfigToCache("StaticProjectConfig.json", "itsMultiCameraAlignmentCfg", "appConfig", jsonConfigCache.itsMultiCameraAlignmentCfg_appConfig);
        parseJsonConfigToCache("StaticProjectConfig.json", "itsMultiCameraAlignmentCfg", "productFlag", jsonConfigCache.itsMultiCameraAlignmentCfg_productFlag);
        parseJsonConfigToCache("StaticProjectConfig.json", "isSetVibratePropertyOnOpenCloseCamera", "", jsonConfigCache.isSetVibratePropertyOnOpenCloseCamera);
        parseJsonConfigToCache("StaticProjectConfig.json", "NeedExposeAllCameraForProtake", "", jsonConfigCache.NeedExposeAllCameraForProtake);
        parseJsonConfigToCache("StaticProjectConfig.json", "mProjectSpecialPackages", "", jsonConfigCache.mProjectSpecialPackages);
        parseJsonConfigToCache("StaticProjectConfig.json", "ForBlockBroadcastActivity", "", jsonConfigCache.ForBlockBroadcastActivity);
        parseJsonConfigToCache("StaticAppNameConfig.json", "DB_NAME_FromJson", "", jsonConfigCache.DB_NAME_FromJson);
        parseJsonConfigToCache("StaticAppNameConfig.json", "CAMERA_MANAGER", "", jsonConfigCache.CAMERA_MANAGER);
        parseJsonConfigToCache("StaticAppNameConfig.json", "VivoCameraConfig", "", jsonConfigCache.VivoCameraConfig);
        parseJsonConfigToCache("StaticAppNameConfig.json", "SortSizeConfig", "", jsonConfigCache.SortSizeConfig);
        parseJsonConfigToCache("StaticAppNameConfig.json", "ComponentNameFromJson", "", jsonConfigCache.ComponentNameFromJson);
        parseJsonConfigToCache("StaticAppNameConfig.json", "ForBlockBroadcast", "", jsonConfigCache.ForBlockBroadcast);
        parseJsonConfigToCache("StaticAppNameConfig.json", "mProtakePackages", "", jsonConfigCache.mProtakePackages);
        parseJsonConfigToCache("StaticAppNameConfig.json", "mOEMPackages", "", jsonConfigCache.mOEMPackages);
        parseJsonConfigToCache("StaticAppNameConfig.json", "mConstrainPackages", "", jsonConfigCache.mConstrainPackages);
        parseJsonConfigToCache("StaticAppNameConfig.json", "mDefaultCameraWhitePackages", "", jsonConfigCache.mDefaultCameraWhitePackages);
        parseJsonConfigToCache("StaticAppNameConfig.json", "SUPPORT_EXTENSION", "", jsonConfigCache.SUPPORT_EXTENSION);
        parseJsonConfigToCache("StaticAppNameConfig.json", "PROXY_NAME", "", jsonConfigCache.PROXY_NAME);
        parseJsonConfigToCache("StaticAppNameConfig.json", "SceneRecognize", "", jsonConfigCache.SceneRecognize);
        parseJsonConfigToCache("StaticAppNameConfig.json", "defaultSuperApps", "", jsonConfigCache.defaultSuperApps);
        return 0;
    }
}
