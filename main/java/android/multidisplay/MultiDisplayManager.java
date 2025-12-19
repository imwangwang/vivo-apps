package android.multidisplay;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaMetrics;
import android.multidisplay.IMultiDisplayManager;
import android.multidisplay.IMultiDisplayManagerCallback;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import android.util.Slog;
import com.vivo.content.VivoContext;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class MultiDisplayManager {
    public static final int DISPLAY_ID_APP_SHARE = 10086;
    public static final int DISPLAY_ID_PRIMARY = 0;
    public static final int DISPLAY_ID_SECONDARY = 4096;
    public static final String DISPLAY_NAME_APP_SHARE = "share_display_vivo_screen";
    public static final String KEY_VIVO_LOG_CTRL = "persist.sys.log.ctrl";
    public static final int MODE_PRIMARY = 0;
    public static final int MODE_SECONDARY = 1;
    public static final int MODULE_ID_FROM_PMS = 2;
    public static final int MODULE_ID_OFF_SHOW = 1;
    public static final boolean SUPPORT_APP_SHARE;
    private static final String TAG = "MultiDisplayManager";
    static IMultiDisplayManager sService;
    private MultiDisplayManagerCallback mCallback;
    final Context mContext;
    private DisplayManager mDisplayManager;
    private final ArrayList<FocusDisplayListener> mFocusDisplayListeners = new ArrayList<>();
    final Handler mHandler;
    public static boolean isMultiDisplay = false;
    public static boolean DEBUG = SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);

    public interface FocusDisplayListener {
        void onFocusDisplayChanged(int i);
    }

    static {
        SUPPORT_APP_SHARE = SystemProperties.getInt("persist.vivo.support.appshare", 0) == 1;
    }

    public MultiDisplayManager(Context context, Handler handler) {
        this.mContext = context;
        this.mHandler = handler;
        this.mDisplayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
    }

    public static IMultiDisplayManager getService() {
        if (sService != null) {
            return sService;
        }
        IBinder b = ServiceManager.getService(VivoContext.MULTI_DISPLAY_SERVICE);
        if (b != null) {
            sService = IMultiDisplayManager.Stub.asInterface(b);
            return sService;
        }
        return null;
    }

    public void requestFocusedDisplay(int displayId) {
        try {
            getService().requestFocusedDisplay(displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getFocusedDisplayId() {
        try {
            return getService().getFocusedDisplayId();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void requestMultiDisplayState(int mode) {
        try {
            getService().requestMultiDisplayState(mode);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void moveTaskToDisplay(int taskId, String packageName, int displayId) {
        try {
            getService().moveTaskToDisplay(taskId, packageName, displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void moveTaskToDisplayAndResume(int taskId, String packageName, int displayId) {
        try {
            getService().moveTaskToDisplayAndResume(taskId, packageName, displayId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static boolean isMultiDisplayForClient() {
        try {
            if (getService() != null) {
                return sService.isMultiDisplayForClient();
            }
            return false;
        } catch (RemoteException ex) {
            throw ex.rethrowFromSystemServer();
        }
    }

    private void registerCallbackIfNeededLocked() {
        if (this.mCallback == null) {
            this.mCallback = new MultiDisplayManagerCallback();
            try {
                getService().registerCallback(this.mCallback);
            } catch (RemoteException ex) {
                throw ex.rethrowFromSystemServer();
            }
        }
    }

    public void registerFocusDisplayListener(FocusDisplayListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        synchronized (this) {
            int index = findFocusDisplayListenerLocked(listener);
            if (index < 0) {
                this.mFocusDisplayListeners.add(listener);
                registerCallbackIfNeededLocked();
            }
        }
    }

    public void unregisterFocusDisplayListener(FocusDisplayListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        synchronized (this) {
            int index = findFocusDisplayListenerLocked(listener);
            if (index >= 0) {
                this.mFocusDisplayListeners.remove(index);
            }
        }
    }

    private int findFocusDisplayListenerLocked(FocusDisplayListener listener) {
        int numListeners = this.mFocusDisplayListeners.size();
        for (int i = 0; i < numListeners; i++) {
            if (this.mFocusDisplayListeners.get(i) == listener) {
                return i;
            }
        }
        return -1;
    }

    private final class MultiDisplayManagerCallback extends IMultiDisplayManagerCallback.Stub {
        private MultiDisplayManagerCallback() {
        }

        @Override // android.multidisplay.IMultiDisplayManagerCallback
        public void onMultiDisplayEvent(int displayId) {
            if (MultiDisplayManager.DEBUG) {
                Log.d(MultiDisplayManager.TAG, "onMultiDisplayEvent: displayId=" + displayId);
            }
            MultiDisplayManager.this.notifyFocusDisplayChangeLocked(displayId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFocusDisplayChangeLocked(int displayId) {
        synchronized (this) {
            int numListeners = this.mFocusDisplayListeners.size();
            for (int i = 0; i < numListeners; i++) {
                this.mFocusDisplayListeners.get(i).onFocusDisplayChanged(displayId);
            }
        }
    }

    public static boolean isBuiltInDisplayId(int displayId) {
        return displayId == 0 || displayId == 4096;
    }

    public boolean shouldRebootWhileSwitch(String pkgName) {
        try {
            return getService().shouldRebootWhileSwitch(pkgName);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean shouldAllowSwitch() {
        try {
            return getService().shouldAllowSwitch();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TurnLock newTurnLock(String tag) {
        return new TurnLock(tag, this.mContext.getOpPackageName());
    }

    public static boolean isAppShareDisplayId(int displayId) {
        return SUPPORT_APP_SHARE && displayId == 10086;
    }

    public boolean isAppShareDisplayExist() {
        if (!SUPPORT_APP_SHARE) {
            return false;
        }
        if (this.mDisplayManager == null) {
            this.mDisplayManager = (DisplayManager) this.mContext.getSystemService(DisplayManager.class);
        }
        return (this.mDisplayManager == null || this.mDisplayManager.getDisplay(10086) == null) ? false : true;
    }

    public static boolean isVCarDisplayRunning() {
        return false;
    }

    public final class TurnLock {
        private final String mPackageName;
        private String mTag;
        private boolean mHeld = false;
        private final IBinder mToken = new Binder();

        TurnLock(String tag, String packageName) {
            this.mTag = tag;
            this.mPackageName = packageName;
        }

        public void acquireTurnLock() {
            synchronized (this.mToken) {
                if (this.mHeld) {
                    Slog.d("shuangping", "Lock :" + this.mToken + " tag : " + this.mTag + " has already been acquired !");
                    return;
                }
                try {
                    MultiDisplayManager.getService().acquireTurnLock(this.mToken, this.mTag, this.mPackageName);
                    this.mHeld = true;
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        }

        public void releaseTurnLock() {
            synchronized (this.mToken) {
                if (!this.mHeld) {
                    Slog.d("shuangping", "Lock :" + this.mToken + " tag : " + this.mTag + " has already been released !");
                    return;
                }
                try {
                    MultiDisplayManager.getService().releaseTurnLock(this.mToken, this.mTag, this.mPackageName);
                    this.mHeld = false;
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        }

        public boolean isHeld() {
            boolean z;
            synchronized (this.mToken) {
                z = this.mHeld;
            }
            return z;
        }
    }
}
