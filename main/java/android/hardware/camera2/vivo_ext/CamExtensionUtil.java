package android.hardware.camera2.vivo_ext;

import com.vivo.common.utils.VLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class CamExtensionUtil {
    private static final String DEBUG_VCAMERAENGINE_ENABLE = "debug.vcamera.engine.enable";
    private static final String METHOD_GET_INFO = "getInfo";
    private static final String METHOD_GET_INSTANCE = "getInstance";
    private static final String METHOD_SET_VALUE = "setValue";
    private static final String NAME_VIVO_CAMERA_MANAGER = "android.hardware.vivocamera.VivoCameraManager";
    private static final int SYSTEM_CAMERA_PERMISSION = 1;
    private static final String TAG = "CamExtensionUtil";
    private Method mMethodGetInfo;
    private Method mMethodSetValue;
    private Object mVivoCameraManager;
    private static CamExtensionUtil mCamUtil = new CamExtensionUtil();
    private static final int TAG_SYSTEM_PERMISSIONS = 40;

    public static CamExtensionUtil getInstance() {
        return mCamUtil;
    }

    private CamExtensionUtil() {
    }

    public void setValue(int value) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodGetInstance;
        try {
            if (this.mVivoCameraManager == null && (methodGetInstance = ReflectUtil.getMethod(NAME_VIVO_CAMERA_MANAGER, METHOD_GET_INSTANCE, new Class[0])) != null) {
                this.mVivoCameraManager = ReflectUtil.invokeMethod(null, methodGetInstance, new Object[0]);
            }
            if (this.mVivoCameraManager != null) {
                if (this.mMethodSetValue == null) {
                    this.mMethodSetValue = ReflectUtil.getMethod(this.mVivoCameraManager.getClass(), METHOD_SET_VALUE, Integer.TYPE, Integer.TYPE);
                }
                VLog.d(TAG, "set value = " + value);
                if (this.mMethodSetValue != null) {
                    this.mMethodSetValue.invoke(this.mVivoCameraManager, Integer.valueOf(TAG_SYSTEM_PERMISSIONS), Integer.valueOf(value));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean getInfo() {
        int value;
        try {
            if (this.mVivoCameraManager != null) {
                if (this.mMethodGetInfo == null) {
                    this.mMethodGetInfo = ReflectUtil.getMethod(this.mVivoCameraManager.getClass(), METHOD_GET_INFO, Integer.TYPE);
                }
                if (this.mMethodGetInfo != null && (value = ((Integer) this.mMethodGetInfo.invoke(this.mVivoCameraManager, Integer.valueOf(TAG_SYSTEM_PERMISSIONS))).intValue()) == 1) {
                    VLog.d(TAG, "getInfo = " + value);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
