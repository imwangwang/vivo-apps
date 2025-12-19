package vivo.app.vivocast;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.view.InputEvent;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.List;
import vivo.app.vivocast.IGptCallback;
import vivo.app.vivocast.ITransitionCompatCallback;
import vivo.app.vivocast.IVivoActivityObserver;
import vivo.app.vivocast.IVivoCarCallback;
import vivo.app.vivocast.IVivoCastActivityController;
import vivo.app.vivocast.IVivoDragEventListener;
import vivo.app.vivocast.IVivoFocusedWindowObserver;
import vivo.app.vivocast.IVivoSystemEventCallback;

/* loaded from: classes5.dex */
public interface IVivoCastManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoCastManager";

    void acquireSpecTokenForDisplay(int i, boolean z) throws RemoteException;

    boolean addAIRunningPackages(List<String> list) throws RemoteException;

    boolean addAIRunningTaskId(String str, int i) throws RemoteException;

    void boostStartingAnim(boolean z) throws RemoteException;

    Bitmap captureDisplay(int i) throws RemoteException;

    void commitInputText(String str, int i) throws RemoteException;

    void computeWindowsForAccessibility(int i) throws RemoteException;

    boolean deleteSplash(String str) throws RemoteException;

    void deleteSurroundingText(int i, int i2) throws RemoteException;

    void dispatchDragEvent(int i, int i2, int i3, ClipDescription clipDescription, ClipData clipData, String str) throws RemoteException;

    boolean dispatchInputEvent(int i, InputEvent inputEvent) throws RemoteException;

    boolean finishTopActivity(int i, boolean z) throws RemoteException;

    void forbidUseHardware(int i, int i2) throws RemoteException;

    int getCastDisplayId(int i) throws RemoteException;

    int getCurrentFocusedWindow() throws RemoteException;

    long getFlags(int i) throws RemoteException;

    ComponentName getForegroundApp(int i) throws RemoteException;

    int getMeetingDisplayId(String str) throws RemoteException;

    String getRemoteWindowAtPoint(int i, int i2) throws RemoteException;

    int getSDKVersion() throws RemoteException;

    IBinder getWmShellInterface() throws RemoteException;

    boolean hideSoftInputFromCast(int i, ResultReceiver resultReceiver) throws RemoteException;

    int injectInputEvent(InputEvent inputEvent, String str, int i) throws RemoteException;

    boolean isAWCDragMode() throws RemoteException;

    boolean isFakePowerMode() throws RemoteException;

    boolean isFeatureSupport(String str) throws RemoteException;

    boolean isInputMethodShownForDisplay(int i) throws RemoteException;

    boolean isPasswordWindow(int i) throws RemoteException;

    boolean isSecureWindow(int i) throws RemoteException;

    void monitorEnabled4CarNetworking(boolean z) throws RemoteException;

    boolean moveAppToDisplay(int i, int i2, boolean z, String str) throws RemoteException;

    boolean moveTaskToBack(int i) throws RemoteException;

    void notifyDragResult(int i, boolean z, String str) throws RemoteException;

    int registerDisplayInfo(String str, String str2, long j) throws RemoteException;

    void registerTransitionCompatCallBack(ITransitionCompatCallback iTransitionCompatCallback) throws RemoteException;

    int registerVirtualDisplayInfo(String str, String str2, int i) throws RemoteException;

    void registerVivoActivityObserver(IVivoActivityObserver iVivoActivityObserver) throws RemoteException;

    void registerVivoDragEventListener(IVivoDragEventListener iVivoDragEventListener) throws RemoteException;

    void registerVivoFocusedWindowObserver(IVivoFocusedWindowObserver iVivoFocusedWindowObserver) throws RemoteException;

    void registerVivoSystemEventCallback(IVivoSystemEventCallback iVivoSystemEventCallback) throws RemoteException;

    void removeAllTask(int i, boolean z) throws RemoteException;

    boolean setAITaskStatus(boolean z, IGptCallback iGptCallback) throws RemoteException;

    void setCastConfigs(int i, List<String> list) throws RemoteException;

    void setComposingText(String str, int i) throws RemoteException;

    void setCustomConfig(Bundle bundle) throws RemoteException;

    void setDisplayForcedSize(int i, int i2, boolean z) throws RemoteException;

    void setDisplayNightMode(int i, int i2) throws RemoteException;

    void setFakePowerMode(boolean z, String str) throws RemoteException;

    void setFeature(String str, boolean z) throws RemoteException;

    void setFilterLayers(int i, List<String> list) throws RemoteException;

    void setFrameRate(int i, int i2) throws RemoteException;

    void setFreezingScreen(boolean z, int i, int i2) throws RemoteException;

    void setPowerSavedTimeout(boolean z, long j) throws RemoteException;

    void setPrivacyProtectionL(int i, List<String> list) throws RemoteException;

    void setRequestOrientation(int i, int i2) throws RemoteException;

    void setSupportApps(int i, List<String> list) throws RemoteException;

    void setVivoCarCallback(IVivoCarCallback iVivoCarCallback) throws RemoteException;

    void setVivoCastActivityController(IVivoCastActivityController iVivoCastActivityController) throws RemoteException;

    boolean supportFeature(String str) throws RemoteException;

    void unregisterVivoActivityObserver(IVivoActivityObserver iVivoActivityObserver) throws RemoteException;

    void unregisterVivoDragEventListener(IVivoDragEventListener iVivoDragEventListener) throws RemoteException;

    void unregisterVivoFocusedWindowObserver(IVivoFocusedWindowObserver iVivoFocusedWindowObserver) throws RemoteException;

    void unregisterVivoSystemEventCallback(IVivoSystemEventCallback iVivoSystemEventCallback) throws RemoteException;

    void updateAccessory4CarNetworking() throws RemoteException;

    void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) throws RemoteException;

    boolean updateFocusedWindowForCast(int i) throws RemoteException;

    public static class Default implements IVivoCastManager {
        @Override // vivo.app.vivocast.IVivoCastManager
        public int getSDKVersion() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public IBinder getWmShellInterface() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void boostStartingAnim(boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean deleteSplash(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean supportFeature(String name) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setFeature(String name, boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setCastConfigs(int type, List<String> config) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int registerVirtualDisplayInfo(String pkg, String name, int flags) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int registerDisplayInfo(String pkg, String name, long flags) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setFrameRate(int displayId, int rate) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setFilterLayers(int displayId, List<String> layers) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setSupportApps(int displayId, List<String> apps) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void acquireSpecTokenForDisplay(int displayId, boolean acquire) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean moveAppToDisplay(int targetId, int sourceId, boolean onTop, String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public ComponentName getForegroundApp(int displayId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setCustomConfig(Bundle config) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public Bitmap captureDisplay(int displayId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setFreezingScreen(boolean enabled, int exitAnim, int enterAnim) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setRequestOrientation(int displayId, int requestedOrientation) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void forbidUseHardware(int displayId, int type) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void commitInputText(String text, int newCursorPosition) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setComposingText(String text, int newCursorPosition) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void deleteSurroundingText(int beforeLength, int afterLength) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setFakePowerMode(boolean enable, String name) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setPowerSavedTimeout(boolean enable, long delayed_time) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isFakePowerMode() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void dispatchDragEvent(int what, int x, int y, ClipDescription desc, ClipData data, String window) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean dispatchInputEvent(int displayId, InputEvent event) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int injectInputEvent(InputEvent event, String targetPackage, int windowId) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean setAITaskStatus(boolean running, IGptCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean addAIRunningPackages(List<String> packageNames) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean addAIRunningTaskId(String packageName, int taskId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void computeWindowsForAccessibility(int displayId) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isSecureWindow(int displayId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isPasswordWindow(int displayId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public long getFlags(int displayId) throws RemoteException {
            return 0L;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int getCastDisplayId(int type) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int getMeetingDisplayId(String params) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isAWCDragMode() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public int getCurrentFocusedWindow() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean updateFocusedWindowForCast(int zone) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isInputMethodShownForDisplay(int displayId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean hideSoftInputFromCast(int flags, ResultReceiver resultReceiver) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void updateAccessory4CarNetworking() throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void monitorEnabled4CarNetworking(boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void removeAllTask(int displayId, boolean destroyContentOnRemoval) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean moveTaskToBack(int taskId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean finishTopActivity(int displayId, boolean finishTask) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public boolean isFeatureSupport(String feature) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setDisplayForcedSize(int width, int height, boolean customized) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void registerVivoActivityObserver(IVivoActivityObserver observer) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void unregisterVivoActivityObserver(IVivoActivityObserver observer) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void registerVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void unregisterVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void registerVivoSystemEventCallback(IVivoSystemEventCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void unregisterVivoSystemEventCallback(IVivoSystemEventCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void registerVivoDragEventListener(IVivoDragEventListener listener) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void unregisterVivoDragEventListener(IVivoDragEventListener listener) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setVivoCastActivityController(IVivoCastActivityController controller) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void registerTransitionCompatCallBack(ITransitionCompatCallback cb) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setVivoCarCallback(IVivoCarCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setDisplayNightMode(int displayId, int on) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public String getRemoteWindowAtPoint(int x, int y) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void notifyDragResult(int action, boolean result, String packageName) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoCastManager
        public void setPrivacyProtectionL(int displayId, List<String> layers) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoCastManager {
        static final int TRANSACTION_acquireSpecTokenForDisplay = 13;
        static final int TRANSACTION_addAIRunningPackages = 32;
        static final int TRANSACTION_addAIRunningTaskId = 33;
        static final int TRANSACTION_boostStartingAnim = 3;
        static final int TRANSACTION_captureDisplay = 17;
        static final int TRANSACTION_commitInputText = 21;
        static final int TRANSACTION_computeWindowsForAccessibility = 34;
        static final int TRANSACTION_deleteSplash = 4;
        static final int TRANSACTION_deleteSurroundingText = 23;
        static final int TRANSACTION_dispatchDragEvent = 28;
        static final int TRANSACTION_dispatchInputEvent = 29;
        static final int TRANSACTION_finishTopActivity = 49;
        static final int TRANSACTION_forbidUseHardware = 20;
        static final int TRANSACTION_getCastDisplayId = 38;
        static final int TRANSACTION_getCurrentFocusedWindow = 41;
        static final int TRANSACTION_getFlags = 37;
        static final int TRANSACTION_getForegroundApp = 15;
        static final int TRANSACTION_getMeetingDisplayId = 39;
        static final int TRANSACTION_getRemoteWindowAtPoint = 64;
        static final int TRANSACTION_getSDKVersion = 1;
        static final int TRANSACTION_getWmShellInterface = 2;
        static final int TRANSACTION_hideSoftInputFromCast = 44;
        static final int TRANSACTION_injectInputEvent = 30;
        static final int TRANSACTION_isAWCDragMode = 40;
        static final int TRANSACTION_isFakePowerMode = 27;
        static final int TRANSACTION_isFeatureSupport = 50;
        static final int TRANSACTION_isInputMethodShownForDisplay = 43;
        static final int TRANSACTION_isPasswordWindow = 36;
        static final int TRANSACTION_isSecureWindow = 35;
        static final int TRANSACTION_monitorEnabled4CarNetworking = 46;
        static final int TRANSACTION_moveAppToDisplay = 14;
        static final int TRANSACTION_moveTaskToBack = 48;
        static final int TRANSACTION_notifyDragResult = 65;
        static final int TRANSACTION_registerDisplayInfo = 9;
        static final int TRANSACTION_registerTransitionCompatCallBack = 61;
        static final int TRANSACTION_registerVirtualDisplayInfo = 8;
        static final int TRANSACTION_registerVivoActivityObserver = 52;
        static final int TRANSACTION_registerVivoDragEventListener = 58;
        static final int TRANSACTION_registerVivoFocusedWindowObserver = 54;
        static final int TRANSACTION_registerVivoSystemEventCallback = 56;
        static final int TRANSACTION_removeAllTask = 47;
        static final int TRANSACTION_setAITaskStatus = 31;
        static final int TRANSACTION_setCastConfigs = 7;
        static final int TRANSACTION_setComposingText = 22;
        static final int TRANSACTION_setCustomConfig = 16;
        static final int TRANSACTION_setDisplayForcedSize = 51;
        static final int TRANSACTION_setDisplayNightMode = 63;
        static final int TRANSACTION_setFakePowerMode = 25;
        static final int TRANSACTION_setFeature = 6;
        static final int TRANSACTION_setFilterLayers = 11;
        static final int TRANSACTION_setFrameRate = 10;
        static final int TRANSACTION_setFreezingScreen = 18;
        static final int TRANSACTION_setPowerSavedTimeout = 26;
        static final int TRANSACTION_setPrivacyProtectionL = 66;
        static final int TRANSACTION_setRequestOrientation = 19;
        static final int TRANSACTION_setSupportApps = 12;
        static final int TRANSACTION_setVivoCarCallback = 62;
        static final int TRANSACTION_setVivoCastActivityController = 60;
        static final int TRANSACTION_supportFeature = 5;
        static final int TRANSACTION_unregisterVivoActivityObserver = 53;
        static final int TRANSACTION_unregisterVivoDragEventListener = 59;
        static final int TRANSACTION_unregisterVivoFocusedWindowObserver = 55;
        static final int TRANSACTION_unregisterVivoSystemEventCallback = 57;
        static final int TRANSACTION_updateAccessory4CarNetworking = 45;
        static final int TRANSACTION_updateCursorAnchorInfo = 24;
        static final int TRANSACTION_updateFocusedWindowForCast = 42;

        public Stub() {
            attachInterface(this, IVivoCastManager.DESCRIPTOR);
        }

        public static IVivoCastManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoCastManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoCastManager)) {
                return (IVivoCastManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getSDKVersion";
                case 2:
                    return "getWmShellInterface";
                case 3:
                    return "boostStartingAnim";
                case 4:
                    return "deleteSplash";
                case 5:
                    return "supportFeature";
                case 6:
                    return "setFeature";
                case 7:
                    return "setCastConfigs";
                case 8:
                    return "registerVirtualDisplayInfo";
                case 9:
                    return "registerDisplayInfo";
                case 10:
                    return "setFrameRate";
                case 11:
                    return "setFilterLayers";
                case 12:
                    return "setSupportApps";
                case 13:
                    return "acquireSpecTokenForDisplay";
                case 14:
                    return "moveAppToDisplay";
                case 15:
                    return "getForegroundApp";
                case 16:
                    return "setCustomConfig";
                case 17:
                    return "captureDisplay";
                case 18:
                    return "setFreezingScreen";
                case 19:
                    return "setRequestOrientation";
                case 20:
                    return "forbidUseHardware";
                case 21:
                    return "commitInputText";
                case 22:
                    return "setComposingText";
                case 23:
                    return "deleteSurroundingText";
                case 24:
                    return "updateCursorAnchorInfo";
                case 25:
                    return "setFakePowerMode";
                case 26:
                    return "setPowerSavedTimeout";
                case 27:
                    return "isFakePowerMode";
                case 28:
                    return "dispatchDragEvent";
                case 29:
                    return "dispatchInputEvent";
                case 30:
                    return "injectInputEvent";
                case 31:
                    return "setAITaskStatus";
                case 32:
                    return "addAIRunningPackages";
                case 33:
                    return "addAIRunningTaskId";
                case 34:
                    return "computeWindowsForAccessibility";
                case 35:
                    return "isSecureWindow";
                case 36:
                    return "isPasswordWindow";
                case 37:
                    return "getFlags";
                case 38:
                    return "getCastDisplayId";
                case 39:
                    return "getMeetingDisplayId";
                case 40:
                    return "isAWCDragMode";
                case 41:
                    return "getCurrentFocusedWindow";
                case 42:
                    return "updateFocusedWindowForCast";
                case 43:
                    return "isInputMethodShownForDisplay";
                case 44:
                    return "hideSoftInputFromCast";
                case 45:
                    return "updateAccessory4CarNetworking";
                case 46:
                    return "monitorEnabled4CarNetworking";
                case 47:
                    return "removeAllTask";
                case 48:
                    return "moveTaskToBack";
                case 49:
                    return "finishTopActivity";
                case 50:
                    return "isFeatureSupport";
                case 51:
                    return "setDisplayForcedSize";
                case 52:
                    return "registerVivoActivityObserver";
                case 53:
                    return "unregisterVivoActivityObserver";
                case 54:
                    return "registerVivoFocusedWindowObserver";
                case 55:
                    return "unregisterVivoFocusedWindowObserver";
                case 56:
                    return "registerVivoSystemEventCallback";
                case 57:
                    return "unregisterVivoSystemEventCallback";
                case 58:
                    return "registerVivoDragEventListener";
                case 59:
                    return "unregisterVivoDragEventListener";
                case 60:
                    return "setVivoCastActivityController";
                case 61:
                    return "registerTransitionCompatCallBack";
                case 62:
                    return "setVivoCarCallback";
                case 63:
                    return "setDisplayNightMode";
                case 64:
                    return "getRemoteWindowAtPoint";
                case 65:
                    return "notifyDragResult";
                case 66:
                    return "setPrivacyProtectionL";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IVivoCastManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoCastManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _result = getSDKVersion();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    IBinder _result2 = getWmShellInterface();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result2);
                    return true;
                case 3:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boostStartingAnim(_arg0);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = deleteSplash(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 5:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = supportFeature(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 6:
                    String _arg04 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setFeature(_arg04, _arg1);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    List<String> _arg12 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setCastConfigs(_arg05, _arg12);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    String _arg13 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = registerVirtualDisplayInfo(_arg06, _arg13, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 9:
                    String _arg07 = data.readString();
                    String _arg14 = data.readString();
                    long _arg22 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result6 = registerDisplayInfo(_arg07, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 10:
                    int _arg08 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    setFrameRate(_arg08, _arg15);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg09 = data.readInt();
                    List<String> _arg16 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setFilterLayers(_arg09, _arg16);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg010 = data.readInt();
                    List<String> _arg17 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setSupportApps(_arg010, _arg17);
                    reply.writeNoException();
                    return true;
                case 13:
                    int _arg011 = data.readInt();
                    boolean _arg18 = data.readBoolean();
                    data.enforceNoDataAvail();
                    acquireSpecTokenForDisplay(_arg011, _arg18);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _arg012 = data.readInt();
                    int _arg19 = data.readInt();
                    boolean _arg23 = data.readBoolean();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = moveAppToDisplay(_arg012, _arg19, _arg23, _arg3);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 15:
                    int _arg013 = data.readInt();
                    data.enforceNoDataAvail();
                    ComponentName _result8 = getForegroundApp(_arg013);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 16:
                    Bundle _arg014 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setCustomConfig(_arg014);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    Bitmap _result9 = captureDisplay(_arg015);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 18:
                    boolean _arg016 = data.readBoolean();
                    int _arg110 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    setFreezingScreen(_arg016, _arg110, _arg24);
                    reply.writeNoException();
                    return true;
                case 19:
                    int _arg017 = data.readInt();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    setRequestOrientation(_arg017, _arg111);
                    reply.writeNoException();
                    return true;
                case 20:
                    int _arg018 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    forbidUseHardware(_arg018, _arg112);
                    reply.writeNoException();
                    return true;
                case 21:
                    String _arg019 = data.readString();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    commitInputText(_arg019, _arg113);
                    reply.writeNoException();
                    return true;
                case 22:
                    String _arg020 = data.readString();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    setComposingText(_arg020, _arg114);
                    reply.writeNoException();
                    return true;
                case 23:
                    int _arg021 = data.readInt();
                    int _arg115 = data.readInt();
                    data.enforceNoDataAvail();
                    deleteSurroundingText(_arg021, _arg115);
                    reply.writeNoException();
                    return true;
                case 24:
                    CursorAnchorInfo _arg022 = (CursorAnchorInfo) data.readTypedObject(CursorAnchorInfo.CREATOR);
                    data.enforceNoDataAvail();
                    updateCursorAnchorInfo(_arg022);
                    reply.writeNoException();
                    return true;
                case 25:
                    boolean _arg023 = data.readBoolean();
                    String _arg116 = data.readString();
                    data.enforceNoDataAvail();
                    setFakePowerMode(_arg023, _arg116);
                    reply.writeNoException();
                    return true;
                case 26:
                    boolean _arg024 = data.readBoolean();
                    long _arg117 = data.readLong();
                    data.enforceNoDataAvail();
                    setPowerSavedTimeout(_arg024, _arg117);
                    reply.writeNoException();
                    return true;
                case 27:
                    boolean _result10 = isFakePowerMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 28:
                    int _arg025 = data.readInt();
                    int _arg118 = data.readInt();
                    int _arg25 = data.readInt();
                    ClipDescription _arg32 = (ClipDescription) data.readTypedObject(ClipDescription.CREATOR);
                    ClipData _arg4 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    String _arg5 = data.readString();
                    data.enforceNoDataAvail();
                    dispatchDragEvent(_arg025, _arg118, _arg25, _arg32, _arg4, _arg5);
                    reply.writeNoException();
                    return true;
                case 29:
                    int _arg026 = data.readInt();
                    InputEvent _arg119 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result11 = dispatchInputEvent(_arg026, _arg119);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 30:
                    InputEvent _arg027 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    String _arg120 = data.readString();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = injectInputEvent(_arg027, _arg120, _arg26);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 31:
                    boolean _arg028 = data.readBoolean();
                    IGptCallback _arg121 = IGptCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result13 = setAITaskStatus(_arg028, _arg121);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 32:
                    List<String> _arg029 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    boolean _result14 = addAIRunningPackages(_arg029);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 33:
                    String _arg030 = data.readString();
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result15 = addAIRunningTaskId(_arg030, _arg122);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 34:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    computeWindowsForAccessibility(_arg031);
                    reply.writeNoException();
                    return true;
                case 35:
                    int _arg032 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result16 = isSecureWindow(_arg032);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 36:
                    int _arg033 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result17 = isPasswordWindow(_arg033);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 37:
                    int _arg034 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result18 = getFlags(_arg034);
                    reply.writeNoException();
                    reply.writeLong(_result18);
                    return true;
                case 38:
                    int _arg035 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result19 = getCastDisplayId(_arg035);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 39:
                    String _arg036 = data.readString();
                    data.enforceNoDataAvail();
                    int _result20 = getMeetingDisplayId(_arg036);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 40:
                    boolean _result21 = isAWCDragMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 41:
                    int _result22 = getCurrentFocusedWindow();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 42:
                    int _arg037 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result23 = updateFocusedWindowForCast(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 43:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result24 = isInputMethodShownForDisplay(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 44:
                    int _arg039 = data.readInt();
                    ResultReceiver _arg123 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result25 = hideSoftInputFromCast(_arg039, _arg123);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 45:
                    updateAccessory4CarNetworking();
                    reply.writeNoException();
                    return true;
                case 46:
                    boolean _arg040 = data.readBoolean();
                    data.enforceNoDataAvail();
                    monitorEnabled4CarNetworking(_arg040);
                    reply.writeNoException();
                    return true;
                case 47:
                    int _arg041 = data.readInt();
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    removeAllTask(_arg041, _arg124);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg042 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = moveTaskToBack(_arg042);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 49:
                    int _arg043 = data.readInt();
                    boolean _arg125 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result27 = finishTopActivity(_arg043, _arg125);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 50:
                    String _arg044 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result28 = isFeatureSupport(_arg044);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 51:
                    int _arg045 = data.readInt();
                    int _arg126 = data.readInt();
                    boolean _arg27 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDisplayForcedSize(_arg045, _arg126, _arg27);
                    reply.writeNoException();
                    return true;
                case 52:
                    IVivoActivityObserver _arg046 = IVivoActivityObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoActivityObserver(_arg046);
                    reply.writeNoException();
                    return true;
                case 53:
                    IVivoActivityObserver _arg047 = IVivoActivityObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoActivityObserver(_arg047);
                    reply.writeNoException();
                    return true;
                case 54:
                    IVivoFocusedWindowObserver _arg048 = IVivoFocusedWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoFocusedWindowObserver(_arg048);
                    reply.writeNoException();
                    return true;
                case 55:
                    IVivoFocusedWindowObserver _arg049 = IVivoFocusedWindowObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoFocusedWindowObserver(_arg049);
                    reply.writeNoException();
                    return true;
                case 56:
                    IVivoSystemEventCallback _arg050 = IVivoSystemEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoSystemEventCallback(_arg050);
                    reply.writeNoException();
                    return true;
                case 57:
                    IVivoSystemEventCallback _arg051 = IVivoSystemEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoSystemEventCallback(_arg051);
                    reply.writeNoException();
                    return true;
                case 58:
                    IVivoDragEventListener _arg052 = IVivoDragEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoDragEventListener(_arg052);
                    reply.writeNoException();
                    return true;
                case 59:
                    IVivoDragEventListener _arg053 = IVivoDragEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterVivoDragEventListener(_arg053);
                    reply.writeNoException();
                    return true;
                case 60:
                    IVivoCastActivityController _arg054 = IVivoCastActivityController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setVivoCastActivityController(_arg054);
                    reply.writeNoException();
                    return true;
                case 61:
                    ITransitionCompatCallback _arg055 = ITransitionCompatCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTransitionCompatCallBack(_arg055);
                    reply.writeNoException();
                    return true;
                case 62:
                    IVivoCarCallback _arg056 = IVivoCarCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setVivoCarCallback(_arg056);
                    reply.writeNoException();
                    return true;
                case 63:
                    int _arg057 = data.readInt();
                    int _arg127 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayNightMode(_arg057, _arg127);
                    reply.writeNoException();
                    return true;
                case 64:
                    int _arg058 = data.readInt();
                    int _arg128 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result29 = getRemoteWindowAtPoint(_arg058, _arg128);
                    reply.writeNoException();
                    reply.writeString(_result29);
                    return true;
                case 65:
                    int _arg059 = data.readInt();
                    boolean _arg129 = data.readBoolean();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    notifyDragResult(_arg059, _arg129, _arg28);
                    reply.writeNoException();
                    return true;
                case 66:
                    int _arg060 = data.readInt();
                    List<String> _arg130 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setPrivacyProtectionL(_arg060, _arg130);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoCastManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoCastManager.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int getSDKVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public IBinder getWmShellInterface() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void boostStartingAnim(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean deleteSplash(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean supportFeature(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setFeature(String name, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setCastConfigs(int type, List<String> config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeStringList(config);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int registerVirtualDisplayInfo(String pkg, String name, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(name);
                    _data.writeInt(flags);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int registerDisplayInfo(String pkg, String name, long flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeString(name);
                    _data.writeLong(flags);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setFrameRate(int displayId, int rate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(rate);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setFilterLayers(int displayId, List<String> layers) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStringList(layers);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setSupportApps(int displayId, List<String> apps) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStringList(apps);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void acquireSpecTokenForDisplay(int displayId, boolean acquire) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(acquire);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean moveAppToDisplay(int targetId, int sourceId, boolean onTop, String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(targetId);
                    _data.writeInt(sourceId);
                    _data.writeBoolean(onTop);
                    _data.writeString(pkg);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public ComponentName getForegroundApp(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    ComponentName _result = (ComponentName) _reply.readTypedObject(ComponentName.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setCustomConfig(Bundle config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public Bitmap captureDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setFreezingScreen(boolean enabled, int exitAnim, int enterAnim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeInt(exitAnim);
                    _data.writeInt(enterAnim);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setRequestOrientation(int displayId, int requestedOrientation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(requestedOrientation);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void forbidUseHardware(int displayId, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(type);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void commitInputText(String text, int newCursorPosition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(text);
                    _data.writeInt(newCursorPosition);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setComposingText(String text, int newCursorPosition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(text);
                    _data.writeInt(newCursorPosition);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void deleteSurroundingText(int beforeLength, int afterLength) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(beforeLength);
                    _data.writeInt(afterLength);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeTypedObject(cursorAnchorInfo, 0);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setFakePowerMode(boolean enable, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeString(name);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setPowerSavedTimeout(boolean enable, long delayed_time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeLong(delayed_time);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isFakePowerMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void dispatchDragEvent(int what, int x, int y, ClipDescription desc, ClipData data, String window) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(what);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(desc, 0);
                    _data.writeTypedObject(data, 0);
                    _data.writeString(window);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean dispatchInputEvent(int displayId, InputEvent event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(event, 0);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int injectInputEvent(InputEvent event, String targetPackage, int windowId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeTypedObject(event, 0);
                    _data.writeString(targetPackage);
                    _data.writeInt(windowId);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean setAITaskStatus(boolean running, IGptCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(running);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean addAIRunningPackages(List<String> packageNames) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStringList(packageNames);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean addAIRunningTaskId(String packageName, int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(taskId);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void computeWindowsForAccessibility(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isSecureWindow(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isPasswordWindow(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public long getFlags(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int getCastDisplayId(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int getMeetingDisplayId(String params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(params);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isAWCDragMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public int getCurrentFocusedWindow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean updateFocusedWindowForCast(int zone) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(zone);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isInputMethodShownForDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean hideSoftInputFromCast(int flags, ResultReceiver resultReceiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(flags);
                    _data.writeTypedObject(resultReceiver, 0);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void updateAccessory4CarNetworking() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void monitorEnabled4CarNetworking(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void removeAllTask(int displayId, boolean destroyContentOnRemoval) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(destroyContentOnRemoval);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean moveTaskToBack(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean finishTopActivity(int displayId, boolean finishTask) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(finishTask);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public boolean isFeatureSupport(String feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeString(feature);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setDisplayForcedSize(int width, int height, boolean customized) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    _data.writeBoolean(customized);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void registerVivoActivityObserver(IVivoActivityObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void unregisterVivoActivityObserver(IVivoActivityObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void registerVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void unregisterVivoFocusedWindowObserver(IVivoFocusedWindowObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void registerVivoSystemEventCallback(IVivoSystemEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void unregisterVivoSystemEventCallback(IVivoSystemEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void registerVivoDragEventListener(IVivoDragEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void unregisterVivoDragEventListener(IVivoDragEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setVivoCastActivityController(IVivoCastActivityController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void registerTransitionCompatCallBack(ITransitionCompatCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setVivoCarCallback(IVivoCarCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setDisplayNightMode(int displayId, int on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(on);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public String getRemoteWindowAtPoint(int x, int y) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void notifyDragResult(int action, boolean result, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeBoolean(result);
                    _data.writeString(packageName);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoCastManager
            public void setPrivacyProtectionL(int displayId, List<String> layers) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCastManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStringList(layers);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 65;
        }
    }
}
