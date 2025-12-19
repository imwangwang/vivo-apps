package vivo.accessibilityenhance.server;

import android.net.LinkTurboManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.accessibility.IAccessibilityManager;
import java.util.HashSet;
import java.util.Iterator;
import vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback;
import vivo.accessibilityenhance.server.IAccessibilityEnhanceClient;
import vivo.accessibilityenhance.server.IAccessibilityEnhanceServer;

/* loaded from: classes5.dex */
public final class AccessibilityEnhanceClient {
    private static final String LOG_TAG = "AccessibilityEnhanceClient";
    private IAccessibilityEnhanceServer mAccessibilityEnhanceServer;
    private final ArrayMap<String, AccessibilityEnhanceCallback> mRequestedClients = new ArrayMap<>();
    private final HashSet<AccessibilityEnhanceConnection> mRegisterConnections = new HashSet<>();
    private final HashSet<AccessibilityEnhanceConnection> mHandlerConnections = new HashSet<>();
    private final HashSet<AccessibilityEnhanceConnection> mHandlerDisconnections = new HashSet<>();
    private final Object mLock = new Object();
    private final IAccessibilityEnhanceCallback mAccessibilityEnhanceCallback = new IAccessibilityEnhanceCallback.Stub() { // from class: vivo.accessibilityenhance.server.AccessibilityEnhanceClient.1
        @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceCallback
        public void onCallback(AccessibilityEnhanceInfo enhanceInfo) throws RemoteException {
            AccessibilityEnhanceClient.this.broadcastRequestResultLocked(enhanceInfo);
            Log.d(AccessibilityEnhanceClient.LOG_TAG, "onCallback request result is " + enhanceInfo);
        }
    };
    private final IAccessibilityEnhanceClient mServiceClient = new IAccessibilityEnhanceClient.Stub() { // from class: vivo.accessibilityenhance.server.AccessibilityEnhanceClient.2
        @Override // vivo.accessibilityenhance.server.IAccessibilityEnhanceClient
        public void notifyServicesStateChanged(IBinder binder, boolean disconnected) throws RemoteException {
            AccessibilityEnhanceClient.this.broadcastServiceStateClientLocked(binder, disconnected);
            Log.d(AccessibilityEnhanceClient.LOG_TAG, "notifyServicesStateChanged enhance server is " + binder + ",disconnected is " + disconnected);
        }
    };

    public interface AccessibilityEnhanceCallback {
        void onRequestResult(AccessibilityEnhanceInfo accessibilityEnhanceInfo);
    }

    public interface AccessibilityEnhanceConnection {
        void onServiceConnected();

        void onServiceDisconnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastServiceStateClientLocked(IBinder binder, boolean disconnected) {
        synchronized (this.mLock) {
            if (this.mAccessibilityEnhanceServer == null) {
                this.mAccessibilityEnhanceServer = IAccessibilityEnhanceServer.Stub.asInterface(binder);
            }
            Iterator<AccessibilityEnhanceConnection> it = this.mRegisterConnections.iterator();
            while (it.hasNext()) {
                AccessibilityEnhanceConnection connection = it.next();
                if (!disconnected && !this.mHandlerConnections.contains(connection)) {
                    connection.onServiceConnected();
                    this.mHandlerConnections.add(connection);
                } else if (disconnected && !this.mHandlerDisconnections.contains(connection)) {
                    connection.onServiceDisconnected();
                    this.mHandlerDisconnections.add(connection);
                }
            }
            if (disconnected) {
                releaseMemory();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastRequestResultLocked(AccessibilityEnhanceInfo result) {
        synchronized (this.mLock) {
            int size = this.mRequestedClients.size();
            String targetId = "";
            int index = 0;
            while (true) {
                if (index >= size) {
                    break;
                }
                String id = this.mRequestedClients.keyAt(index);
                if (!id.equalsIgnoreCase(result.getRequestId())) {
                    index++;
                } else {
                    AccessibilityEnhanceCallback enhanceCallback = this.mRequestedClients.valueAt(index);
                    enhanceCallback.onRequestResult(result);
                    targetId = id;
                    break;
                }
            }
            this.mRequestedClients.remove(targetId);
        }
    }

    public void attachAccessibilityEnhanceService(IAccessibilityManager service, AccessibilityEnhanceConnection connection, boolean bind) throws RemoteException, IllegalArgumentException {
        synchronized (this.mLock) {
            if (connection == null) {
                throw new IllegalArgumentException("connection can not be null");
            }
            if (bind) {
                Log.d(LOG_TAG, "enhanceServer start, connections size " + this.mRegisterConnections.size() + ",callingPid " + Binder.getCallingPid() + ", mAccessibilityEnhanceServer is " + this.mAccessibilityEnhanceServer);
                if (this.mAccessibilityEnhanceServer == null) {
                    service.attachAccessibilityEnhanceService(this.mServiceClient, true);
                } else if (!this.mHandlerConnections.contains(connection)) {
                    Log.d(LOG_TAG, "enhanceServer is not null, back directly");
                    connection.onServiceConnected();
                }
                this.mRegisterConnections.add(connection);
            } else if (this.mRegisterConnections.contains(connection)) {
                if (this.mRegisterConnections.size() == 1) {
                    service.attachAccessibilityEnhanceService(this.mServiceClient, false);
                    releaseMemory();
                } else {
                    this.mRegisterConnections.remove(connection);
                }
            } else {
                throw new IllegalArgumentException("the connection is never registered");
            }
        }
    }

    private void releaseMemory() {
        this.mRequestedClients.clear();
        this.mRegisterConnections.clear();
        this.mHandlerConnections.clear();
        this.mHandlerDisconnections.clear();
        this.mAccessibilityEnhanceServer = null;
    }

    public void enhanceAccessibility(Bundle bundle, AccessibilityEnhanceCallback callback) throws IllegalStateException, RemoteException, IllegalArgumentException {
        synchronized (this.mLock) {
            if (this.mAccessibilityEnhanceServer == null) {
                Log.w(LOG_TAG, "enhanceAccessibility mAccessibilityEnhanceServer is null");
                throw new IllegalStateException("never call registerAccessibilityEnhance, can not find server");
            }
            if (callback == null) {
                Log.w(LOG_TAG, "enhanceAccessibility result is null");
                throw new IllegalArgumentException("AccessibilityEnhanceResult can not be null");
            }
            String requestId = bundle.getString(LinkTurboManager.REQUEST_ID_KEY);
            if (TextUtils.isEmpty(requestId)) {
                throw new IllegalArgumentException("requestId can not be null or empty");
            }
            if (this.mRequestedClients.containsKey(requestId)) {
                throw new IllegalArgumentException("requestId is already in use");
            }
            this.mRequestedClients.put(requestId, callback);
            this.mAccessibilityEnhanceServer.enhanceAccessibility(bundle, this.mAccessibilityEnhanceCallback);
        }
    }
}
