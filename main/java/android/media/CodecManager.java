package android.media;

import android.media.CodecCallback;
import android.media.IMediaResourceMonitor;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.vivo.common.utils.VLog;

/* loaded from: classes2.dex */
public class CodecManager {
    public static final String SERVICE_NAME = "media_resource_monitor";
    private static final String TAG = "CodecManager";
    private IMediaResourceMonitor mService;

    public CodecManager() {
        IBinder binder = ServiceManager.getService(SERVICE_NAME);
        if (binder != null) {
            this.mService = IMediaResourceMonitor.Stub.asInterface(binder);
            VLog.d(TAG, "get IMediaResourceMonitor service");
        }
    }

    public void registerCodecCallback(CodecCallback codecCallback) {
        IBinder binder;
        if (this.mService == null && (binder = ServiceManager.getService(SERVICE_NAME)) != null) {
            this.mService = IMediaResourceMonitor.Stub.asInterface(binder);
            VLog.d(TAG, "get IMediaResourceMonitor service");
        }
        CodecCallback.CodecCallbackProxy proxy = codecCallback.getProxy();
        proxy.initProxy(codecCallback);
        try {
            VLog.d(TAG, "registerCodecCallback");
            this.mService.registerCodecCallback(proxy);
        } catch (RemoteException e) {
            VLog.e(TAG, VLog.getStackTraceString(e));
        }
    }

    public void unregisterCodecCallback(CodecCallback codecCallback) {
        IBinder binder;
        if (this.mService == null && (binder = ServiceManager.getService(SERVICE_NAME)) != null) {
            this.mService = IMediaResourceMonitor.Stub.asInterface(binder);
            VLog.d(TAG, "get IMediaResourceMonitor service");
        }
        try {
            this.mService.unregisterCodecCallback(codecCallback.getProxy());
            VLog.d(TAG, "unRegisterCodecCallback");
        } catch (RemoteException e) {
            VLog.e(TAG, VLog.getStackTraceString(e));
        }
    }
}
