package android.hardware.camera2.vivo_ext;

import android.app.ActivityThread;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import com.vivo.common.utils.VLog;

/* loaded from: classes2.dex */
public final class VivoCameraGCDeveloper {
    public static final int FLASH_FLAG_API1 = 199;
    public static final int FLASH_FLAG_CAMERA = 100;
    public static final int FLASH_FLAG_CAMERAMANAGER = 99;
    private static final int FLASH_FLAG_DEFAULT = -1;
    private static final String TAG = "VivoCameraGCDeveloper";
    private static int mFlashFlag = -1;

    public static int judgeFlashSettingsAndShowMessage(int value) {
        ActivityThread caller = ActivityThread.currentActivityThread();
        Context context = caller != null ? caller.getApplication() : null;
        if (1 != getSettingsOfFlash(context)) {
            return 1;
        }
        showToast(context, value);
        return 0;
    }

    private static int getSettingsOfFlash(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) context.getSystemService(Context.DEVICE_POLICY_SERVICE);
            int type = dpm.getCustomType();
            if (type > 0) {
                int policy = dpm.getRestrictionPolicy(null, 14, 0);
                return policy;
            }
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    private static void showToast(Context context, int value) {
        EventHandler myHandler;
        if (context == null || value == mFlashFlag) {
            return;
        }
        String msg = context.getString(51249393);
        Looper looper = Looper.getMainLooper();
        if (looper != null) {
            myHandler = new EventHandler(looper);
        } else {
            myHandler = null;
        }
        if (myHandler != null) {
            myHandler.post(new Runnable() { // from class: android.hardware.camera2.vivo_ext.VivoCameraGCDeveloper.1
                final /* synthetic */ String val$msg;
                final /* synthetic */ int val$value;

                AnonymousClass1(String msg2, int value2) {
                    str = msg2;
                    i = value2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast toast = Toast.makeText(context, str, 0);
                    VLog.i(VivoCameraGCDeveloper.TAG, "showToast" + str + " mFlag: " + VivoCameraGCDeveloper.mFlashFlag + " value: " + i);
                    if (toast.getWindowParams() == null) {
                        VLog.i(VivoCameraGCDeveloper.TAG, "showToast toast.getWindowParams null !! SKIP set FLAG_SHOW_WHEN_LOCKED tentative plan for anddroid s");
                    } else {
                        toast.getWindowParams().flags |= 524288;
                    }
                    toast.show();
                }
            });
        }
    }

    /* renamed from: android.hardware.camera2.vivo_ext.VivoCameraGCDeveloper$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$msg;
        final /* synthetic */ int val$value;

        AnonymousClass1(String msg2, int value2) {
            str = msg2;
            i = value2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast toast = Toast.makeText(context, str, 0);
            VLog.i(VivoCameraGCDeveloper.TAG, "showToast" + str + " mFlag: " + VivoCameraGCDeveloper.mFlashFlag + " value: " + i);
            if (toast.getWindowParams() == null) {
                VLog.i(VivoCameraGCDeveloper.TAG, "showToast toast.getWindowParams null !! SKIP set FLAG_SHOW_WHEN_LOCKED tentative plan for anddroid s");
            } else {
                toast.getWindowParams().flags |= 524288;
            }
            toast.show();
        }
    }

    private static class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
        }
    }

    public static int getFlashFlag() {
        return mFlashFlag;
    }

    public static void setFlashFlag(int value) {
        mFlashFlag = value;
    }

    public static int getDefaultFlashFlag() {
        return -1;
    }

    public static void setDefaultFlashFlag() {
        mFlashFlag = -1;
    }
}
