package android.media;

import android.media.tv.interactive.TvInteractiveAppService;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import dalvik.system.CloseGuard;

/* loaded from: classes2.dex */
public final class RemoteDisplay {
    public static final int DISPLAY_ERROR_CONNECTION_DROPPED = 2;
    public static final int DISPLAY_ERROR_UNKOWN = 1;
    public static final int DISPLAY_FLAG_SECURE = 1;
    private static final String TAG = "RemoteDisplay";
    private final CloseGuard mGuard = CloseGuard.get();
    private final Handler mHandler;
    private final Listener mListener;
    private final String mOpPackageName;
    private long mPtr;

    public interface Listener {
        void onDisplayConnected(Surface surface, int i, int i2, int i3, int i4);

        void onDisplayDisconnected();

        void onDisplayError(int i);
    }

    private native void nativeDispose(long j);

    private native long nativeListen(String str, String str2);

    private native void nativePause(long j);

    private native void nativeResume(long j);

    private native void nativeSetHDCPDisable(long j);

    private native void nativeSetHDCPEnable(long j);

    private native void nativeSetParameter(long j, String str);

    private native void nativeSetParameterH264(long j);

    private native void nativeSetParameterTransportTCP(long j);

    private native void nativeSetParameterTransportUDP(long j);

    private native void nativeSetTriggerPlay(long j);

    private RemoteDisplay(Listener listener, Handler handler, String opPackageName) {
        this.mListener = listener;
        this.mHandler = handler;
        this.mOpPackageName = opPackageName;
    }

    protected void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public static RemoteDisplay listen(String iface, Listener listener, Handler handler, String opPackageName) {
        if (iface == null) {
            throw new IllegalArgumentException("iface must not be null");
        }
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        if (handler == null) {
            throw new IllegalArgumentException("handler must not be null");
        }
        RemoteDisplay display = new RemoteDisplay(listener, handler, opPackageName);
        display.startListening(iface);
        return display;
    }

    public void dispose() {
        Log.w(TAG, "dispose");
        dispose(false);
    }

    public void pause() {
        Log.w(TAG, TvInteractiveAppService.TIME_SHIFT_COMMAND_TYPE_PAUSE);
        nativePause(this.mPtr);
    }

    public void resume() {
        Log.w(TAG, TvInteractiveAppService.TIME_SHIFT_COMMAND_TYPE_RESUME);
        nativeResume(this.mPtr);
    }

    public void setParameter(String param) {
        Log.w(TAG, "setParameter");
        nativeSetParameter(this.mPtr, param);
    }

    public void setTriggerPlay() {
        Log.w(TAG, "setTriggerPlay");
        nativeSetTriggerPlay(this.mPtr);
    }

    public void setHDCPDisable() {
        Log.w(TAG, "setHDCPDisable");
        nativeSetHDCPDisable(this.mPtr);
    }

    public void setHDCPEnable() {
        Log.w(TAG, "setHDCPEnable");
        nativeSetHDCPEnable(this.mPtr);
    }

    public void setParameterH264() {
        Log.w(TAG, "setParameterH264");
        nativeSetParameterH264(this.mPtr);
    }

    public void setParameterTransportTCP() {
        Log.w(TAG, "setParameterTransportTCP");
        nativeSetParameterTransportTCP(this.mPtr);
    }

    public void setParameterTransportUDP() {
        Log.w(TAG, "setParameterTransportUDP");
        nativeSetParameterTransportUDP(this.mPtr);
    }

    private void dispose(boolean finalized) {
        if (this.mPtr != 0) {
            if (this.mGuard != null) {
                if (finalized) {
                    this.mGuard.warnIfOpen();
                } else {
                    this.mGuard.close();
                }
            }
            nativeDispose(this.mPtr);
            this.mPtr = 0L;
        }
    }

    private void startListening(String iface) {
        this.mPtr = nativeListen(iface, this.mOpPackageName);
        if (this.mPtr == 0) {
            throw new IllegalStateException("Could not start listening for remote display connection on \"" + iface + "\"");
        }
        this.mGuard.open("dispose");
    }

    private void notifyDisplayConnected(final Surface surface, final int width, final int height, final int flags, final int session) {
        this.mHandler.post(new Runnable() { // from class: android.media.RemoteDisplay.1
            @Override // java.lang.Runnable
            public void run() {
                RemoteDisplay.this.mListener.onDisplayConnected(surface, width, height, flags, session);
            }
        });
    }

    private void notifyDisplayDisconnected() {
        this.mHandler.post(new Runnable() { // from class: android.media.RemoteDisplay.2
            @Override // java.lang.Runnable
            public void run() {
                RemoteDisplay.this.mListener.onDisplayDisconnected();
            }
        });
    }

    private void notifyDisplayError(final int error) {
        this.mHandler.post(new Runnable() { // from class: android.media.RemoteDisplay.3
            @Override // java.lang.Runnable
            public void run() {
                RemoteDisplay.this.mListener.onDisplayError(error);
            }
        });
    }
}
