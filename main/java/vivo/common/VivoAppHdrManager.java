package vivo.common;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.IRemoteCallback;
import android.text.TextUtils;
import android.view.SurfaceView;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class VivoAppHdrManager {
    private static final String TAG = "VivoAppHdrManager";
    private static DisplayManager mService = null;
    private String mAppPackageName;
    private Context mContext;

    public VivoAppHdrManager(Context context) {
        this.mContext = context;
        this.mAppPackageName = context.getPackageName();
        getService();
    }

    private void getService() {
        mService = (DisplayManager) this.mContext.getSystemService(Context.DISPLAY_SERVICE);
    }

    public void setAppHdrStatus(int value) {
        if (mService == null) {
            return;
        }
        mService.setAppHdrStatus(value);
    }

    public boolean isSupportAppHdr() {
        if (mService == null) {
            return false;
        }
        if (hasPermission(this.mAppPackageName)) {
            return mService.isSupportAppHdr();
        }
        VSlog.i(TAG, "Permission denied");
        return false;
    }

    public void registerAppHdrCallBack(IRemoteCallback callBack) {
        if (mService == null) {
            return;
        }
        if (hasPermission(this.mAppPackageName)) {
            mService.registerAppHdrCallBack(callBack);
        } else {
            VSlog.i(TAG, "Permission denied");
        }
    }

    public void unregisterAppHdrCallBack(IRemoteCallback callBack) {
        if (mService == null) {
            return;
        }
        if (hasPermission(this.mAppPackageName)) {
            mService.unregisterAppHdrCallBack(callBack);
        } else {
            VSlog.i(TAG, "Permission denied");
        }
    }

    public void setHdrEnable(SurfaceView surfaceview, int enabled) {
        VSlog.i(TAG, "enabled = " + enabled + "  packageName =" + this.mAppPackageName);
        if (hasPermission(this.mAppPackageName)) {
            if (surfaceview != null) {
                surfaceview.setHdrEnable(enabled == 1);
            }
            setAppHdrStatus(enabled);
            return;
        }
        VSlog.i(TAG, "Permission denied");
    }

    private boolean hasPermission(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        return "com.youku.phone".equals(packageName) || "com.example.youkutestapp".equals(packageName) || "com.youku.zrealauth".equals(packageName) || "com.vivo.gallery".equals(packageName) || "com.raybin.underdisplaylight".equals(packageName);
    }
}
