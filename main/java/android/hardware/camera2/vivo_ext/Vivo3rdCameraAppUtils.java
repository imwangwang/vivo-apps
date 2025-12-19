package android.hardware.camera2.vivo_ext;

import android.app.ActivityThread;
import android.graphics.Rect;
import android.hardware.ICameraService;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.hardware.camera2.params.StreamConfiguration;
import android.hardware.camera2.vivo_ext.VivoJavaJsonOperate;
import android.hardware.camera2.vivo_ext.VivoJavaJsonOperate.jsonConfigData;
import android.os.RemoteException;
import android.os.ServiceSpecificException;
import android.os.SystemProperties;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Vivo3rdCameraAppUtils {
    private static final boolean DEBUG = false;
    private static final String TAG = "VivoCameraGCDeveloper";

    public static void extendStreamConfiguration(CameraMetadataNative info, String cameraId) throws IllegalArgumentException {
        int QCFA_height;
        int QCFA_width;
        String fullSizeCameraId = SystemProperties.get("vendor.camera.fullsize.cameraId");
        if (fullSizeCameraId.length() > 0 && !cameraId.equalsIgnoreCase(fullSizeCameraId)) {
            return;
        }
        boolean exposeFullSize = false;
        String packageName = ActivityThread.currentOpPackageName();
        String packageList = SystemProperties.get("vendor.camera.fullsize.packagelist");
        String extraPackageList = SystemProperties.get("vendor.camera.fullsize.extrapackagelist");
        if (packageList.length() > 0) {
            packageList = packageList + ",";
        }
        if (extraPackageList.length() > 0) {
            packageList = packageList + extraPackageList;
        }
        if (packageList.length() > 0) {
            TextUtils.StringSplitter splitter = new TextUtils.SimpleStringSplitter(',');
            splitter.setString(packageList);
            Iterator<String> it = splitter.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = it.next();
                if (packageName.equals(str)) {
                    exposeFullSize = true;
                    break;
                }
            }
        }
        if (exposeFullSize) {
            SystemProperties.get("ro.product.model.bbk", "unknown");
            String key = adjustCameraKey(cameraId);
            int width = -100;
            int hight = -100;
            VivoJavaJsonOperate operate = VivoJavaJsonOperate.getInstance();
            Objects.requireNonNull(operate);
            VivoJavaJsonOperate.jsonConfigData cfg = operate.new jsonConfigData();
            if (key.equals("1_1")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_1_1;
            } else if (key.equals("0")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_0;
            } else if (key.equals(ModemStatusTracker.MODEM_RESET_ENABLE)) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_1;
            } else if (key.equals("0_1")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_0_1;
            } else if (key.equals("0_2")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_0_2;
            } else if (key.equals("2")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_2;
            } else if (key.equals("3")) {
                cfg = VivoJavaJsonOperate.jsonConfigCache.projectSpecialFullSizeConfig_3;
            }
            if (cfg.size() > 0) {
                width = cfg.getInt(0);
                hight = cfg.getInt(1);
            }
            if (width == -100 || hight == -100) {
                Size QCFA_Size = (Size) info.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
                int QCFA_height2 = QCFA_Size.getHeight() * 2;
                int QCFA_height3 = QCFA_Size.getWidth();
                QCFA_height = QCFA_height2;
                QCFA_width = QCFA_height3 * 2;
            } else {
                Size QCFA_Size2 = new Size(width, hight);
                if (QCFA_Size2.getHeight() == 0 && QCFA_Size2.getHeight() == 0) {
                    QCFA_Size2 = (Size) info.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
                }
                QCFA_height = QCFA_Size2.getHeight();
                QCFA_width = QCFA_Size2.getWidth();
            }
            int[] extendSize = {34, 0, 35, 0, 33, 0, 34, 1, 35, 1};
            if (extendSize.length % 2 == 0) {
                List<StreamConfiguration> extensionConfigs = new ArrayList<>();
                int i = 0;
                while (true) {
                    boolean exposeFullSize2 = exposeFullSize;
                    if (i >= extendSize.length) {
                        break;
                    }
                    String packageName2 = packageName;
                    String packageList2 = packageList;
                    String extraPackageList2 = extraPackageList;
                    StreamConfiguration streamConfiguration = new StreamConfiguration(extendSize[i], QCFA_width, QCFA_height, extendSize[i + 1] == 1);
                    extensionConfigs.add(streamConfiguration);
                    i += 2;
                    exposeFullSize = exposeFullSize2;
                    packageName = packageName2;
                    extraPackageList = extraPackageList2;
                    packageList = packageList2;
                }
                new ArrayList();
                StreamConfiguration[] allConfigs = (StreamConfiguration[]) info.get(CameraCharacteristics.SCALER_AVAILABLE_STREAM_CONFIGURATIONS);
                for (StreamConfiguration config : allConfigs) {
                    extensionConfigs.add(config);
                }
                Size SensorPixelSize = new Size(QCFA_width, QCFA_height);
                Rect QCFA_Rect = new Rect(0, 0, QCFA_width, QCFA_height);
                info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<StreamConfiguration[]>>) CameraCharacteristics.SCALER_AVAILABLE_STREAM_CONFIGURATIONS, (CameraCharacteristics.Key<StreamConfiguration[]>) extensionConfigs.toArray(new StreamConfiguration[0]));
                info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Size>>) CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE, (CameraCharacteristics.Key<Size>) SensorPixelSize);
                info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Rect>>) CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE, (CameraCharacteristics.Key<Rect>) QCFA_Rect);
                info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Rect>>) CameraCharacteristics.SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE, (CameraCharacteristics.Key<Rect>) QCFA_Rect);
            }
        }
    }

    private static String adjustCameraKey(String cameraId) {
        VivoJavaJsonOperate.getInstance();
        VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.isLowConfigPhone;
        if (cfg.size() > 0) {
            String cameraIdJson = cfg.getString(0);
            if (cameraIdJson.equals(cameraId)) {
                String Propertie = SystemProperties.get(cfg.getString(1), cfg.getString(2));
                String valueList = cfg.getString(3);
                if (!valueList.contains(Propertie)) {
                    if (!cfg.getString(4).contains("NA")) {
                        return cfg.getString(4);
                    }
                    return cameraId;
                }
                if (!cfg.getString(5).contains("NA")) {
                    return cfg.getString(5);
                }
                return cameraId;
            }
            return cameraId;
        }
        return cameraId;
    }

    public static void extendAllZoomRange(CameraMetadataNative info, String cameraId) throws IllegalArgumentException {
        boolean exposeFullZoomRange = false;
        String packageName = ActivityThread.currentOpPackageName();
        VivoJavaJsonOperate.getInstance();
        VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.mDefaultCameraWhitePackages;
        for (int i = 0; i < cfg.size(); i++) {
            if (cfg.getString(i).equals(packageName)) {
                exposeFullZoomRange = true;
            }
        }
        if (!exposeFullZoomRange) {
            String platform = SystemProperties.get("ro.vivo.product.platform", "unknown");
            String project_name = SystemProperties.get("ro.vivo.product.model");
            int id = Integer.parseInt(cameraId);
            Float third_app_zoom_min_1x = Float.valueOf(1.0f);
            Float third_app_zoom_max_10x = Float.valueOf(10.0f);
            Float third_app_max_digital_zoom_10x = Float.valueOf(10.0f);
            Float.valueOf(0.0f);
            Float.valueOf(0.0f);
            Float.valueOf(0.0f);
            if (id == 0) {
                if ("SM8350".equals(platform) || ("SM8475".equals(platform) && project_name.equals("PD2301"))) {
                    Range<Float> third_app_zoom_range = new Range<>(third_app_zoom_min_1x, third_app_zoom_max_10x);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Range<Float>>>) CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE, (CameraCharacteristics.Key<Range<Float>>) third_app_zoom_range);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Float>>) CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, (CameraCharacteristics.Key<Float>) third_app_max_digital_zoom_10x);
                }
                if ("MTK6989".equals(platform) || "MTK6991".equals(platform)) {
                    Float third_app_zoom_min = Float.valueOf(0.67f);
                    Range<Float> third_app_zoom_range2 = new Range<>((VivoJavaJsonOperate.ismConstrainPackagesPkg(packageName) || VivoJavaJsonOperate.ismProjectSpecialPackagesPkg(packageName)) ? third_app_zoom_min_1x : third_app_zoom_min, third_app_zoom_max_10x);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Range<Float>>>) CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE, (CameraCharacteristics.Key<Range<Float>>) third_app_zoom_range2);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Float>>) CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, (CameraCharacteristics.Key<Float>) third_app_max_digital_zoom_10x);
                }
            }
            if (id == 1) {
                if ("SM8475".equals(platform) && project_name.equals("PD2301")) {
                    Range<Float> third_app_zoom_range3 = new Range<>(third_app_zoom_min_1x, third_app_zoom_max_10x);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Range<Float>>>) CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE, (CameraCharacteristics.Key<Range<Float>>) third_app_zoom_range3);
                    info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Float>>) CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, (CameraCharacteristics.Key<Float>) third_app_max_digital_zoom_10x);
                }
            }
        }
    }

    public static void SetMultiCameraCharacteristics2Void(CameraMetadataNative info, ICameraService cameraService, int targetSdkVersion, int rotationOverride, String[] cameraIds) throws IllegalArgumentException {
        SystemProperties.get("ro.vivo.product.model");
        String packageName = ActivityThread.currentOpPackageName();
        if (VivoJavaJsonOperate.getitsMultiCameraAlignmentCfg_productFlagInt() == 1 && VivoJavaJsonOperate.getitsMultiCameraAlignmentCfg_appConfigString().equals(packageName)) {
            try {
                int length = cameraIds.length;
                int i = 0;
                while (i < length) {
                    String id = cameraIds[i];
                    CameraMetadataNative _characteristics = cameraService.getCameraCharacteristics(id, targetSdkVersion, rotationOverride, 0, 0);
                    CameraCharacteristics characteristics = new CameraCharacteristics(_characteristics);
                    int index = 0;
                    int[] actualCapabilities = (int[]) characteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                    int[] modifyCapabilities = new int[actualCapabilities.length];
                    boolean isMultiCamera = false;
                    int length2 = actualCapabilities.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        int capability = actualCapabilities[i2];
                        int i3 = length;
                        if (capability == 11) {
                            isMultiCamera = true;
                        } else {
                            modifyCapabilities[index] = capability;
                            index++;
                        }
                        i2++;
                        length = i3;
                    }
                    int i4 = length;
                    if (isMultiCamera) {
                        try {
                            info.set((CameraCharacteristics.Key<CameraCharacteristics.Key<int[]>>) CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES, (CameraCharacteristics.Key<int[]>) modifyCapabilities);
                        } catch (RemoteException e) {
                            return;
                        } catch (ServiceSpecificException e2) {
                            return;
                        }
                    }
                    i++;
                    length = i4;
                }
            } catch (RemoteException e3) {
            } catch (ServiceSpecificException e4) {
            }
        }
    }
}
