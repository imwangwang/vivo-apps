package android.util;

import android.media.MediaMetrics;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import java.util.HashMap;
import vendor.vivo.hardware.configstore.IVivoConfigStore;
import vivo.app.VivoFrameworkFactory;
import vivo.app.common.AbsVivoCommonManager;

/* loaded from: classes4.dex */
public class VivoConfigStoreHelper {
    private static final String COMMAND_ARGS_DEMILITER = "####";
    private static final String COMMAND_GET_FEATURE_ATTRIBUTE = "getFeatureAttribute";
    private static final String COMMAND_GET_FEATURE_Content = "getFeatureContent";
    private static final String COMMAND_IS_FEATURE_SUPPORT = "isFeatureSupport";
    private static final String TAG = "VivoConfigStore";
    private static final String strNotExistConfigmap = "not exist mConfigMap";
    private static final String strNullFeatureContent = "null featureContent";
    private static final String strVivoSupport = "vivo-support";
    private static HashMap<String, Boolean> sCachedFeatureMap = new HashMap<>();
    private static HashMap<String, String> sCachedConfigMap = new HashMap<>();
    private static final Object sInitLock = new Object();
    private static final Object sFeatureMapLock = new Object();
    private static final Object sConfigMapLock = new Object();
    private static IVivoConfigStore aidlService = null;
    private static vendor.vivo.hardware.configstore.V1_0.IVivoConfigStore hidlService = null;
    private static boolean sInitProject = false;
    private static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));

    public static void getservice() {
        if (aidlService == null) {
            try {
                aidlService = IVivoConfigStore.Stub.asInterface(ServiceManager.getService("vendor.vivo.hardware.configstore.IVivoConfigStore/default"));
            } catch (Exception e) {
                Log.e(TAG, "hasVivoFeature aidl get exception");
                e.printStackTrace();
            }
            if (aidlService == null && hidlService == null) {
                try {
                    hidlService = vendor.vivo.hardware.configstore.V1_0.IVivoConfigStore.getService();
                } catch (Exception e2) {
                    Log.e(TAG, "hasVivoFeature hidl get exception");
                    e2.printStackTrace();
                }
            }
        }
    }

    public static void init() {
        if (VivoConfigStorePropertyHelper.isZygote()) {
            Log.e(TAG, "it is Zygote,don't need init");
            return;
        }
        synchronized (sInitLock) {
            if (!sInitProject) {
                sInitProject = true;
                debugLog("init begin");
                String initContent = getFeatureContent();
                if (initContent.contains("null")) {
                    Log.w(TAG, "should not happened: initContent find null:" + initContent);
                }
                if (!initContent.isEmpty() && !strNullFeatureContent.equals(initContent) && !strNotExistConfigmap.equals(initContent)) {
                    String[] contentList = initContent.split("&");
                    for (String featureInfo : contentList) {
                        String[] featureList = featureInfo.split("\\$");
                        if (featureList != null && featureList.length == 2) {
                            String key = featureList[0];
                            String value = featureList[1];
                            if (strVivoSupport.equals(value)) {
                                if (sCachedFeatureMap.containsKey(key)) {
                                    continue;
                                } else {
                                    synchronized (sFeatureMapLock) {
                                        sCachedFeatureMap.put(key, true);
                                    }
                                }
                            } else if (sCachedConfigMap.containsKey(key)) {
                                continue;
                            } else {
                                synchronized (sFeatureMapLock) {
                                    if (value == null) {
                                        Log.w(TAG, "should not happened: feature attribute=" + key + ", get null when init");
                                    }
                                    sCachedConfigMap.put(key, value);
                                }
                            }
                        }
                    }
                } else {
                    Log.e(TAG, "getFeatureContent return " + initContent);
                }
            }
        }
    }

    public static String getFeatureContent() throws RemoteException {
        String content = "";
        if (VivoConfigStorePropertyHelper.isZygote()) {
            Log.e(TAG, "it is Zygote,don't need getFeatureContent");
            return "";
        }
        if (Process.getUidForPid(Process.myPid()) == 1000) {
            getservice();
            try {
                if (aidlService != null) {
                    content = aidlService.getAllVivoFeature();
                } else if (hidlService != null) {
                    content = hidlService.getAllVivoFeature();
                }
                return content;
            } catch (Exception e) {
                Log.e(TAG, "getFeatureContent get value exception");
                e.printStackTrace();
                return content;
            }
        }
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm == null) {
                return "";
            }
            return vcm.doCommonJob(COMMAND_GET_FEATURE_Content);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean hasVivoFeature(String key) throws InterruptedException {
        boolean isCached;
        init();
        if (key == null || key.length() == 0) {
            return false;
        }
        synchronized (sFeatureMapLock) {
            isCached = sCachedFeatureMap.containsKey(key);
        }
        if (isCached) {
            debugLog("key:" + key + " isCached is true and value is " + sCachedFeatureMap.get(key));
            return sCachedFeatureMap.get(key).booleanValue();
        }
        if (VivoConfigStorePropertyHelper.isZygote()) {
            boolean ret = VivoConfigStorePropertyHelper.hasVivoFeature(key);
            synchronized (sFeatureMapLock) {
                sCachedFeatureMap.put(key, Boolean.valueOf(ret));
            }
            debugLog("key:" + key + " isCached is false and isZygote value is " + ret);
            return ret;
        }
        if (Process.getUidForPid(Process.myPid()) == 1000) {
            boolean ret2 = false;
            getservice();
            try {
                if (aidlService != null) {
                    ret2 = aidlService.hasVivoFeature(key);
                    synchronized (sFeatureMapLock) {
                        sCachedFeatureMap.put(key, Boolean.valueOf(ret2));
                    }
                } else if (hidlService != null) {
                    ret2 = hidlService.hasVivoFeature(key);
                    synchronized (sFeatureMapLock) {
                        sCachedFeatureMap.put(key, Boolean.valueOf(ret2));
                    }
                } else {
                    ret2 = false;
                }
            } catch (Exception e) {
                Log.e(TAG, "hasVivoFeature get value exception");
                e.printStackTrace();
            }
            debugLog("key:" + key + " isCached is false and systemuid value is " + ret2);
            return ret2;
        }
        boolean ret3 = false;
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm != null) {
                String tmp = vcm.doCommonJob("isFeatureSupport####" + key);
                ret3 = Boolean.parseBoolean(tmp);
                synchronized (sFeatureMapLock) {
                    sCachedFeatureMap.put(key, Boolean.valueOf(ret3));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        debugLog("key:" + key + " isCached is false and normal value is " + ret3);
        return ret3;
    }

    public static String getVivoFeatureAttribute(String feature, String key, String defaultValue) throws InterruptedException {
        boolean isCached;
        init();
        if (feature == null || feature.length() == 0 || key == null || key.length() == 0) {
            return defaultValue;
        }
        String combinedKey = feature + ":" + key;
        synchronized (sConfigMapLock) {
            isCached = sCachedConfigMap.containsKey(combinedKey);
        }
        if (isCached) {
            return sCachedConfigMap.get(combinedKey);
        }
        if (VivoConfigStorePropertyHelper.isZygote()) {
            String ret = VivoConfigStorePropertyHelper.getVivoFeatureAttribute(feature, key, defaultValue);
            synchronized (sFeatureMapLock) {
                sCachedConfigMap.put(combinedKey, ret);
            }
            return ret;
        }
        if (Process.getUidForPid(Process.myPid()) == 1000) {
            String ret2 = defaultValue;
            getservice();
            try {
                if (aidlService != null) {
                    ret2 = aidlService.getVivoFeatureAttribute(feature, key, defaultValue);
                    synchronized (sFeatureMapLock) {
                        sCachedConfigMap.put(combinedKey, ret2);
                    }
                } else if (hidlService != null) {
                    ret2 = hidlService.getVivoFeatureAttribute(feature, key, defaultValue);
                    synchronized (sFeatureMapLock) {
                        sCachedConfigMap.put(combinedKey, ret2);
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "getVivoFeatureAttribute get value exception via VivoConfigStore hal");
                e.printStackTrace();
            }
            if (ret2 == null) {
                Log.w(TAG, "should not happened: feaure=" + feature + ", attribute=" + key + ", get null via VivoConfigStore hal or defaultValue=" + defaultValue);
            }
            return ret2;
        }
        String ret3 = defaultValue;
        try {
            AbsVivoCommonManager vcm = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoCommonManager();
            if (vcm != null) {
                ret3 = vcm.doCommonJob("getFeatureAttribute####" + feature + COMMAND_ARGS_DEMILITER + key + COMMAND_ARGS_DEMILITER + defaultValue);
                synchronized (sConfigMapLock) {
                    sCachedConfigMap.put(combinedKey, ret3);
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "getVivoFeatureAttribute get value exception via VivoCommonService");
            e2.printStackTrace();
        }
        if (ret3 == null) {
            Log.w(TAG, "should not happened: feaure=" + feature + ", attribute=" + key + ", get null via VivoCommonService or defaultValue=" + defaultValue);
        }
        return ret3;
    }

    private static void debugLog(String content) {
        if (DEBUG) {
            Log.d(TAG, content);
        }
    }
}
