package android.content;

import android.annotation.SystemApi;
import android.content.IClipboard;
import android.content.IOnPrimaryClipChangedListener;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.provider.Settings;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import vivo.app.clipboard.IVivoClipActionListener;
import vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener;
import vivo.app.clipboard.OnRemotePrimaryClipLoadedListener;
import vivo.app.clipboard.VivoClipboardPrivacyPolicy;

/* loaded from: classes.dex */
public class ClipboardManager extends android.text.ClipboardManager {
    public static final String DEVICE_CONFIG_ALLOW_VIRTUALDEVICE_SILOS = "allow_virtualdevice_silos";
    public static final boolean DEVICE_CONFIG_DEFAULT_ALLOW_VIRTUALDEVICE_SILOS = true;
    public static final boolean DEVICE_CONFIG_DEFAULT_SHOW_ACCESS_NOTIFICATIONS = true;
    public static final String DEVICE_CONFIG_SHOW_ACCESS_NOTIFICATIONS = "show_access_notifications";
    private static final ArrayList<String> actionWhiteList;
    private static HashMap<String, String> mStackRules = new HashMap<>();
    private final Context mContext;
    private OnClipActionListener mCurClipActionListener;
    private final Handler mHandler;
    private OnRemotePrimaryClipLoadedListener mPrimaryClipLoadedListener;
    private IVivoClipboardManager mVivoClipboardManager;
    private boolean mVivoClipboradEnable = true;
    private String TAG = "ClipboardManager";
    private String mPrivacyStack = "";
    private final IVivoClipActionListener.Stub mClipActionServiceListener = new IVivoClipActionListener.Stub() { // from class: android.content.ClipboardManager.1
        AnonymousClass1() {
        }

        @Override // vivo.app.clipboard.IVivoClipActionListener
        public void dispatchClipAction(String packName, ClipData clipdata, int action) {
            if (ClipboardManager.this.mCurClipActionListener != null) {
                ClipboardManager.this.mCurClipActionListener.onClipActionListener(packName, clipdata, action);
            }
        }
    };
    private boolean DEBUG = false;
    private final ArrayList<OnPrimaryClipChangedListener> mPrimaryClipChangedListeners = new ArrayList<>();
    private final IOnPrimaryClipChangedListener.Stub mPrimaryClipChangedServiceListener = new AnonymousClass2();
    private final IVivoOnRemotePrimaryClipLoadedListener.Stub mPrimaryClipLoadedServiceListener = new IVivoOnRemotePrimaryClipLoadedListener.Stub() { // from class: android.content.ClipboardManager.3
        AnonymousClass3() {
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadFailed(int errorCode, String errorMsg) {
            VLog.d(ClipboardManager.this.TAG, "onClipDataLoadFailed errorCode:" + errorCode + " errorMsg:" + errorMsg);
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onClipDataLoadFailed(errorCode, errorMsg);
            }
            ClipboardManager.this.mPrimaryClipLoadedListener = null;
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadSuccess(ClipData clipData) {
            VLog.d(ClipboardManager.this.TAG, "onClipDataLoadSuccess clipData:" + clipData.toString());
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onClipDataLoadSuccess(clipData);
            }
            ClipboardManager.this.mPrimaryClipLoadedListener = null;
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onUpdataProgress(int progress) {
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onUpdataProgress(progress);
            }
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void showProgressDialog(String deviceName, String nickName) {
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.showProgressDialog(deviceName, nickName);
            }
        }
    };
    private final IClipboard mService = IClipboard.Stub.asInterface(ServiceManager.getServiceOrThrow("clipboard"));

    public interface OnClipActionListener {
        void onClipActionListener(String str, ClipData clipData, int i);
    }

    public interface OnPrimaryClipChangedListener {
        void onPrimaryClipChanged();
    }

    static {
        mStackRules.put("com.tencent.mm.pluginsdk.ui.chat.ChatFooter", "onLongClick");
        mStackRules.put("com.xunmeng.pinduoduo.search.widgets.SearchSuggestionEditText", "onTextContextMenuItem");
        mStackRules.put("com.tencent.mm.ui.widget.edittext.PasterEditText", "onTextContextMenuItem");
        mStackRules.put("android.widget.TextView", "canPasteAsPlainText|canPaste|paste|onTouchEvent");
        mStackRules.put("android.widget.Editor", "onClick");
        mStackRules.put("org.chromium.ui.base.Clipboard", "getCoercedText|getHTMLText|getImageUri|getImageUriString");
        mStackRules.put("com.ucpro.feature.webwindow.WebWindow", "onLongClick");
        mStackRules.put("com.ui.edittext.TextView", "performLongClick");
        mStackRules.put("com.ucpro.ui.widget.ListViewEx", "performItemClick");
        mStackRules.put("android.view.View", "performClick|performLongClick|dispatchTouchEvent|startActionMode");
        mStackRules.put("android.view.ViewGroup", "performClick|performLongClick|dispatchTouchEvent|startActionMode");
        mStackRules.put("io.flutter.embedding.engine.FlutterJNI", "handlePlatformMessage");
        actionWhiteList = new ArrayList<>();
        actionWhiteList.add("com.vivo.aiengine");
    }

    /* renamed from: android.content.ClipboardManager$1 */
    class AnonymousClass1 extends IVivoClipActionListener.Stub {
        AnonymousClass1() {
        }

        @Override // vivo.app.clipboard.IVivoClipActionListener
        public void dispatchClipAction(String packName, ClipData clipdata, int action) {
            if (ClipboardManager.this.mCurClipActionListener != null) {
                ClipboardManager.this.mCurClipActionListener.onClipActionListener(packName, clipdata, action);
            }
        }
    }

    /* renamed from: android.content.ClipboardManager$2 */
    class AnonymousClass2 extends IOnPrimaryClipChangedListener.Stub {
        AnonymousClass2() {
        }

        @Override // android.content.IOnPrimaryClipChangedListener
        public void dispatchPrimaryClipChanged() {
            ClipboardManager.this.mHandler.post(new Runnable() { // from class: android.content.ClipboardManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$dispatchPrimaryClipChanged$0();
                }
            });
        }

        public /* synthetic */ void lambda$dispatchPrimaryClipChanged$0() {
            ClipboardManager.this.reportPrimaryClipChanged();
        }
    }

    public ClipboardManager(Context context, Handler handler) throws ServiceManager.ServiceNotFoundException {
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory;
        this.mContext = context;
        this.mHandler = handler;
        if (this.mVivoClipboardManager == null && (vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl()) != null) {
            this.mVivoClipboardManager = vivoSystemFrameworkFactory.createVivoClipboardManager();
        }
    }

    @SystemApi
    public boolean areClipboardAccessNotificationsEnabled() {
        try {
            return this.mService.areClipboardAccessNotificationsEnabledForUser(this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void setClipboardAccessNotificationsEnabled(boolean enable) {
        try {
            this.mService.setClipboardAccessNotificationsEnabledForUser(enable, this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPrimaryClip(ClipData clip) {
        try {
            Objects.requireNonNull(clip);
            clip.prepareToLeaveProcess(true);
            boolean userOperate = isUserOperation();
            this.mService.setPrimaryClip(clip, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId(), userOperate);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void setPrimaryClipAsPackage(ClipData clip, String sourcePackage) {
        try {
            Objects.requireNonNull(clip);
            Objects.requireNonNull(sourcePackage);
            clip.prepareToLeaveProcess(true);
            this.mService.setPrimaryClipAsPackage(clip, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId(), sourcePackage);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void clearPrimaryClip() {
        try {
            this.mService.clearPrimaryClip(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ClipData getPrimaryClip() {
        try {
            boolean userOperate = isUserGettingPrimaryClip();
            return this.mService.getPrimaryClip(this.mContext.getOpPackageName(), getAppName(this.mContext.getOpPackageName()), this.mPrivacyStack, this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId(), userOperate);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private String getAppName(String pkgName) {
        VLog.d(this.TAG, "getAppName: pkgName = " + pkgName);
        String appName = null;
        try {
            PackageManager packageManager = this.mContext.getPackageManager();
            ApplicationInfo info = packageManager.getApplicationInfo(pkgName, 0);
            appName = (String) info.loadLabel(packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (appName == null) {
            return "";
        }
        return appName;
    }

    public ClipDescription getPrimaryClipDescription() {
        try {
            return this.mService.getPrimaryClipDescription(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean hasPrimaryClip() {
        try {
            return this.mService.hasPrimaryClip(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setClipActionListener(OnClipActionListener listener) {
        try {
            if (actionWhiteList.contains(this.mContext.getPackageName()) && listener != null) {
                this.mService.addClipActionListener(this.mClipActionServiceListener);
                this.mCurClipActionListener = listener;
                return;
            }
            VLog.d(this.TAG, "package not int  white list" + this.mContext.getPackageName() + ",listener:" + listener);
        } catch (RemoteException e) {
            VLog.d(this.TAG, "setClipActionListener:" + e);
        }
    }

    public void removeClipActionListener(OnClipActionListener listener) {
        try {
            if (actionWhiteList.contains(this.mContext.getPackageName()) && listener != null) {
                this.mService.removeClipActionListener(this.mClipActionServiceListener);
                this.mCurClipActionListener = null;
                return;
            }
            VLog.d(this.TAG, "package not int  white list:" + this.mContext.getPackageName() + ",listener:" + listener);
        } catch (Exception e) {
            VLog.d(this.TAG, "removeClipActionListener:" + e);
        }
    }

    public void addPrimaryClipChangedListener(OnPrimaryClipChangedListener what) {
        synchronized (this.mPrimaryClipChangedListeners) {
            if (this.mPrimaryClipChangedListeners.isEmpty()) {
                try {
                    this.mService.addPrimaryClipChangedListener(this.mPrimaryClipChangedServiceListener, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            this.mPrimaryClipChangedListeners.add(what);
        }
    }

    public void removePrimaryClipChangedListener(OnPrimaryClipChangedListener what) {
        synchronized (this.mPrimaryClipChangedListeners) {
            this.mPrimaryClipChangedListeners.remove(what);
            if (this.mPrimaryClipChangedListeners.isEmpty()) {
                try {
                    this.mService.removePrimaryClipChangedListener(this.mPrimaryClipChangedServiceListener, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        }
    }

    @Override // android.text.ClipboardManager
    @Deprecated
    public CharSequence getText() {
        VLog.d("ClipboardManager", "Clipboardmanager getText : " + this.mContext.getOpPackageName());
        ClipData clip = getPrimaryClip();
        if (clip != null && clip.getItemCount() > 0) {
            return clip.getItemAt(0).coerceToText(this.mContext);
        }
        return null;
    }

    @Override // android.text.ClipboardManager
    @Deprecated
    public void setText(CharSequence text) {
        setPrimaryClip(ClipData.newPlainText(null, text));
    }

    @Override // android.text.ClipboardManager
    @Deprecated
    public boolean hasText() {
        try {
            return this.mService.hasClipboardText(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String getPrimaryClipSource() {
        try {
            return this.mService.getPrimaryClipSource(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    void reportPrimaryClipChanged() {
        synchronized (this.mPrimaryClipChangedListeners) {
            int N = this.mPrimaryClipChangedListeners.size();
            if (N <= 0) {
                return;
            }
            Object[] listeners = this.mPrimaryClipChangedListeners.toArray();
            for (Object obj : listeners) {
                ((OnPrimaryClipChangedListener) obj).onPrimaryClipChanged();
            }
        }
    }

    public void showClipboardInput(View view) {
        if (this.mVivoClipboardManager != null) {
            this.mVivoClipboardManager.showClipboardInput(this.mContext, this.mService, view);
        }
    }

    public void hideClipboardInput(boolean animateExit) {
        if (this.mVivoClipboardManager != null) {
            this.mVivoClipboardManager.hideClipboardInput(this.mService, animateExit);
        }
    }

    public void viewClicked(View view) {
        if (this.mVivoClipboardManager != null) {
            this.mVivoClipboardManager.viewClicked(this.mContext, this.mService, view);
        }
    }

    public boolean isClipboardInputTargetView(View view) {
        if (this.mVivoClipboardManager != null) {
            return this.mVivoClipboardManager.isClipboardInputTargetView(this.mService, view);
        }
        return false;
    }

    public boolean isClipboardInputShowing() {
        if (this.mVivoClipboardManager != null) {
            return this.mVivoClipboardManager.isClipboardInputShowing(this.mService);
        }
        return false;
    }

    public boolean canShowClipboardInput() {
        if (this.mVivoClipboardManager != null) {
            return this.mVivoClipboardManager.canShowClipboardInput(this.mService);
        }
        return false;
    }

    public void reportExtractedText(ExtractedText extractedText, View view) {
        if (this.mVivoClipboardManager != null) {
            this.mVivoClipboardManager.reportExtractedText(this.mService, extractedText, view);
        }
    }

    public void showRemoteStatementDialog(View view) {
        if (this.mVivoClipboardManager != null) {
            this.mVivoClipboardManager.showRemoteStatementDialog(this.mService, view);
        }
    }

    public void writeClipdataToFile() {
        if (!this.mVivoClipboradEnable) {
            return;
        }
        try {
            this.mService.writeClipdataToFile(this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void writePropertyToSetting() {
        if (!this.mVivoClipboradEnable) {
            return;
        }
        try {
            this.mService.writePropertyToSetting(this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private boolean isUserGettingPrimaryClip() {
        boolean nativeCheck = isUserOperation();
        if (nativeCheck) {
            return true;
        }
        String privacySwitch = Settings.Global.getString(this.mContext.getContentResolver(), "CLIPBOARD_PRIVACY_SWITCH");
        boolean isPrivacySwitched = "true".equals(privacySwitch);
        if (isPrivacySwitched) {
            boolean managerCheck = isUserAccessOperation();
            return managerCheck;
        }
        return false;
    }

    private VivoClipboardPrivacyPolicy getPrivacyPolicy() {
        try {
            return this.mService.getPrivacyPolicy();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private boolean isUserAccessOperation() {
        VivoClipboardPrivacyPolicy vivoClipboardPrivacyPolicy = getPrivacyPolicy();
        if (vivoClipboardPrivacyPolicy == null) {
            return true;
        }
        Map<String, String> stackRules = vivoClipboardPrivacyPolicy.getStackRules();
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        int length = stack.length;
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < length; i++) {
            StackTraceElement temp = stack[i];
            String className = stackRules.get(temp.getClassName());
            String method = temp.getMethodName();
            if (className != null && method != null && method.matches(className)) {
                if (this.DEBUG) {
                    VLog.d(this.TAG, "isUserOperation sb:" + sb.toString());
                }
                return true;
            }
            sb.append(stack[i] + NavigationBarInflaterView.GRAVITY_SEPARATOR);
        }
        this.mPrivacyStack = sb.toString();
        return false;
    }

    private boolean isUserOperation() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        int length = stack.length;
        for (int i = 1; i < length; i++) {
            StackTraceElement temp = stack[i];
            String className = temp.getClassName();
            String methodName = mStackRules.get(className);
            String method = temp.getMethodName();
            if (methodName != null && method != null && method.matches(methodName)) {
                if (this.DEBUG) {
                    VLog.d(this.TAG, "isUserOperation methodName:" + methodName + " method:" + method);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public String getPackageName() {
        try {
            return this.mService.getPackageName();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setPackageName(String packageName) {
        if (!this.mVivoClipboradEnable) {
            return;
        }
        try {
            this.mService.setPackageName(packageName);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean checkSupClipboardUri(int callingUid, String cpiAuth) {
        try {
            return this.mService.checkSupClipboardUri(callingUid, cpiAuth);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* renamed from: android.content.ClipboardManager$3 */
    class AnonymousClass3 extends IVivoOnRemotePrimaryClipLoadedListener.Stub {
        AnonymousClass3() {
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadFailed(int errorCode, String errorMsg) {
            VLog.d(ClipboardManager.this.TAG, "onClipDataLoadFailed errorCode:" + errorCode + " errorMsg:" + errorMsg);
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onClipDataLoadFailed(errorCode, errorMsg);
            }
            ClipboardManager.this.mPrimaryClipLoadedListener = null;
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onClipDataLoadSuccess(ClipData clipData) {
            VLog.d(ClipboardManager.this.TAG, "onClipDataLoadSuccess clipData:" + clipData.toString());
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onClipDataLoadSuccess(clipData);
            }
            ClipboardManager.this.mPrimaryClipLoadedListener = null;
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void onUpdataProgress(int progress) {
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.onUpdataProgress(progress);
            }
        }

        @Override // vivo.app.clipboard.IVivoOnRemotePrimaryClipLoadedListener
        public void showProgressDialog(String deviceName, String nickName) {
            if (ClipboardManager.this.mPrimaryClipLoadedListener != null) {
                ClipboardManager.this.mPrimaryClipLoadedListener.showProgressDialog(deviceName, nickName);
            }
        }
    }

    public ClipData getVivoRemotePrimaryClip(OnRemotePrimaryClipLoadedListener listener) {
        VLog.d(this.TAG, "getVivoRemotePrimaryClip");
        this.mPrimaryClipLoadedListener = listener;
        try {
            return this.mService.getVivoRemotePrimaryClip(this.mPrimaryClipLoadedServiceListener, this.mContext.getOpPackageName(), getAppName(this.mContext.getPackageName()), this.mContext.getAttributionTag(), this.mContext.getUserId(), this.mContext.getDeviceId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void cancelLoadRemotePrimaryClip(int type) {
        if (type == 1) {
            this.mPrimaryClipLoadedListener = null;
        }
        try {
            this.mService.cancelLoadRemotePrimaryClip(type, this.mContext.getUserId());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
