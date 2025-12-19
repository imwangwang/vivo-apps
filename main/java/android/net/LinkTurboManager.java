package android.net;

import android.content.Context;
import android.os.Handler;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes3.dex */
public class LinkTurboManager {
    private static final int ALREADY_UNREGISTERED = -1;
    private static final int BASE = 0;
    public static final int NEED_TO_BIND_TO_MOBILE = 1;
    public static final int NEED_TO_BIND_TO_NETWORK = 3;
    public static final int NEED_TO_CLEAR_BINDING = 2;
    public static final int NOTIFY_MPHTTP_NETWORK_AVAILABLE = 4;
    public static final int NOTIFY_MPHTTP_NETWORK_LOST = 5;
    public static final String REQUEST_ID_KEY = "requestId";
    public static final int REQUEST_ID_UNSET = 0;
    private static final String TAG = "SmartLink2.0:LinkTurboManager";
    private static LinkTurboManager sInstance;

    public static LinkTurboManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeLinkTurboManager(context);
        }
        return sInstance;
    }

    public void destroy() {
    }

    public static class LinkTurboCallback {
        public int networkRequestId = 0;

        public void onClearBindingRequest() {
        }

        public void onBindProcessToNetwork(Network network) {
        }
    }

    public static class MpHttpCallback {
        public int networkRequestId = 0;

        public void notifyNetworkAvailable(String interfaceName) {
        }

        public void notifyNetworkLost(String interfaceName) {
        }
    }

    public static String getCallbackName(int whichCallback) {
        switch (whichCallback) {
            case 1:
                return "NEED_TO_BIND_TO_MOBILE";
            case 2:
                return "NEED_TO_CLEAR_BINDING";
            case 3:
                return "NEED_TO_BIND_TO_NETWORK";
            case 4:
                return "NOTIFY_MPHTTP_NETWORK_AVAILABLE";
            case 5:
                return "NOTIFY_MPHTTP_NETWORK_LOST";
            default:
                return Integer.toString(whichCallback);
        }
    }

    public void registerMpHttpNetworkCallback(MpHttpCallback callback) {
    }

    public void registerMpHttpNetworkCallback(MpHttpCallback callback, Handler handler) {
    }

    public void unregisterMpHttpNetworkCallback(MpHttpCallback callback) {
    }

    public Network getNetwork(String interfaceName) {
        return null;
    }

    public void registerNetworkCallback(LinkTurboCallback linkTurboCallback, String packageName) {
    }

    public void registerNetworkCallback(LinkTurboCallback linkTurboCallback, Handler handler, String packageName) {
    }

    public void unregisterNetworkCallback(LinkTurboCallback linkTurboCallback) {
    }

    public void onBindedNetworkFinished(int netId, int pid) {
    }
}
