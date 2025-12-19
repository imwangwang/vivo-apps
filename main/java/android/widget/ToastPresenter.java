package android.widget;

import android.app.ActivityManager;
import android.app.INotificationManager;
import android.app.ITransientNotificationCallback;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.FtDeviceInfo;
import android.util.Log;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.IAccessibilityManager;
import com.android.internal.R;
import com.android.internal.util.ArrayUtils;
import com.android.internal.util.Preconditions;
import com.vivo.common.utils.VLog;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class ToastPresenter {
    private static final int CUR_ENTER_SPLIT_MODE = 1;
    private static final int CUR_EXIT_SPLIT_MODE = 0;
    private static final long LONG_DURATION_TIMEOUT = 7000;
    private static final long SHORT_DURATION_TIMEOUT = 4000;
    private static final String SPLIT_PANEL_MODE_CHANGE_URI = "in_multi_window";
    private static final String TAG = "ToastPresenter";
    public static final int TEXT_TOAST_LAYOUT = 17367373;
    public static final int TEXT_TOAST_LAYOUT_WITH_ICON = 17367374;
    private static final int TOAST_MARGIN_TOP = 44;
    public static final int VIGOUR_TEXT_TOAST_LAYOUT = 50528546;
    private static final String WINDOW_TITLE = "Toast";
    private static boolean isVOS = IVigourTierConfig.VIGOUR_OVER_SEAS_OS;
    private static String mShowingToastBackgroundAppName;
    private static boolean mSystemApp;
    private static boolean mSystemAppFlag;
    private final IAccessibilityManager mAccessibilityManagerService;
    private final WeakReference<Context> mContext;
    private final String mContextPackageName;
    private final INotificationManager mNotificationManager;
    private final String mPackageName;
    private final Resources mResources;
    private IBinder mToken;
    private View mView;
    private boolean isPadOs3 = IVigourTierConfig.PAD_OS_3_0;
    private final WindowManager.LayoutParams mParams = createLayoutParams();

    public static View getTextToastView(Context context, CharSequence text) {
        View view = LayoutInflater.from(context).inflate(17367373, (ViewGroup) null);
        TextView textView = (TextView) view.findViewById(16908299);
        if (!isVOS && text != null) {
            textView.lambda$setTextAsync$0(getDisplayedText(context, text));
        } else {
            textView.lambda$setTextAsync$0(text);
        }
        return view;
    }

    public static View getTextToastViewWithIcon(Context context, CharSequence text, Drawable icon) {
        if (icon == null) {
            return getTextToastView(context, text);
        }
        View view = LayoutInflater.from(context).inflate(17367374, (ViewGroup) null);
        TextView textView = (TextView) view.findViewById(16908299);
        textView.lambda$setTextAsync$0(text);
        ImageView imageView = (ImageView) view.findViewById(16908294);
        if (imageView != null) {
            imageView.lambda$setImageURIAsync$0(icon);
        }
        return view;
    }

    public ToastPresenter(Context context, IAccessibilityManager accessibilityManager, INotificationManager notificationManager, String packageName) {
        this.mContext = new WeakReference<>(context);
        this.mResources = context.getResources();
        this.mNotificationManager = notificationManager;
        this.mPackageName = packageName;
        this.mContextPackageName = context.getPackageName();
        this.mAccessibilityManagerService = accessibilityManager;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public WindowManager.LayoutParams getLayoutParams() {
        return this.mParams;
    }

    public View getView() {
        return this.mView;
    }

    public IBinder getToken() {
        return this.mToken;
    }

    private WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.height = -2;
        params.width = -2;
        params.format = -3;
        params.windowAnimations = 16973828;
        params.type = 2005;
        params.setFitInsetsIgnoringVisibility(true);
        params.setTitle(WINDOW_TITLE);
        params.flags = 152;
        setShowForAllUsersIfApplicable(params, this.mPackageName);
        params.bindToApp = true;
        params.bindPackageName = this.mPackageName;
        return params;
    }

    private void adjustLayoutParams(WindowManager.LayoutParams params, IBinder windowToken, int duration, int gravity, int xOffset, int yOffset, float horizontalMargin, float verticalMargin, boolean removeWindowAnimations) {
        Configuration config = this.mResources.getConfiguration();
        int absGravity = Gravity.getAbsoluteGravity(gravity, config.getLayoutDirection());
        params.gravity = absGravity;
        if ((absGravity & 7) == 7) {
            params.horizontalWeight = 1.0f;
        }
        if ((absGravity & 112) == 112) {
            params.verticalWeight = 1.0f;
        }
        params.x = xOffset;
        params.y = yOffset;
        params.horizontalMargin = horizontalMargin;
        params.verticalMargin = verticalMargin;
        params.packageName = this.mContextPackageName;
        params.hideTimeoutMilliseconds = duration == 1 ? LONG_DURATION_TIMEOUT : SHORT_DURATION_TIMEOUT;
        params.token = windowToken;
        if (removeWindowAnimations && params.windowAnimations == 16973828) {
            params.windowAnimations = 0;
        }
    }

    public void updateLayoutParams(int xOffset, int yOffset, float horizontalMargin, float verticalMargin, int gravity) {
        Preconditions.checkState(this.mView != null, "Toast must be showing to update its layout parameters.");
        Configuration config = this.mResources.getConfiguration();
        this.mParams.gravity = Gravity.getAbsoluteGravity(gravity, config.getLayoutDirection());
        this.mParams.x = xOffset;
        this.mParams.y = yOffset;
        this.mParams.horizontalMargin = horizontalMargin;
        this.mParams.verticalMargin = verticalMargin;
        this.mView.setLayoutParams(this.mParams);
    }

    private void setShowForAllUsersIfApplicable(WindowManager.LayoutParams params, String packageName) {
        if (isCrossUserPackage(packageName)) {
            params.privateFlags = 16;
        }
    }

    private boolean isCrossUserPackage(String packageName) throws Resources.NotFoundException {
        String[] packages = this.mResources.getStringArray(R.array.config_toastCrossUserPackages);
        if (packageName.contains("com.vivo.")) {
            return true;
        }
        return ArrayUtils.contains(packages, packageName);
    }

    public void show(View view, IBinder token, IBinder windowToken, int duration, int gravity, int xOffset, int yOffset, float horizontalMargin, float verticalMargin, ITransientNotificationCallback callback) {
        show(view, token, windowToken, duration, gravity, xOffset, yOffset, horizontalMargin, verticalMargin, callback, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show(android.view.View r17, android.os.IBinder r18, android.os.IBinder r19, int r20, int r21, int r22, int r23, float r24, float r25, android.app.ITransientNotificationCallback r26, boolean r27) throws android.content.res.Resources.NotFoundException {
        /*
            r16 = this;
            r11 = r16
            android.view.View r0 = r11.mView
            r1 = 1
            if (r0 != 0) goto L9
            r0 = r1
            goto La
        L9:
            r0 = 0
        La:
            java.lang.String r2 = "Only one toast at a time is allowed, call hide() first."
            com.android.internal.util.Preconditions.checkState(r0, r2)
            r12 = r17
            r11.mView = r12
            r13 = r18
            r11.mToken = r13
            boolean r0 = android.widget.ToastPresenter.isVOS
            if (r0 != 0) goto L5a
            java.lang.String r0 = "android.server.wm.cts"
            java.lang.String r2 = r11.mPackageName
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5a
            java.lang.String r0 = "android.server.wm.second"
            java.lang.String r2 = r11.mPackageName
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5a
            r0 = 81
            r2 = r21
            if (r2 != r0) goto L52
            r0 = 0
            int r3 = (r24 > r0 ? 1 : (r24 == r0 ? 0 : -1))
            if (r3 != 0) goto L52
            int r0 = (r25 > r0 ? 1 : (r25 == r0 ? 0 : -1))
            if (r0 != 0) goto L52
            r0 = 49
            android.view.WindowManager$LayoutParams r2 = r11.mParams
            int r2 = r11.getToastYOffset(r2)
            android.view.WindowManager$LayoutParams r3 = r11.mParams
            r3.layoutInDisplayCutoutMode = r1
            android.view.WindowManager$LayoutParams r3 = r11.mParams
            r3.setFitInsetsIgnoringVisibility(r1)
            r14 = r0
            r15 = r2
            goto L5f
        L52:
            android.view.WindowManager$LayoutParams r0 = r11.mParams
            r1 = 51314964(0x30f0114, float:4.202516E-37)
            r0.windowAnimations = r1
            goto L5c
        L5a:
            r2 = r21
        L5c:
            r15 = r23
            r14 = r2
        L5f:
            android.view.WindowManager$LayoutParams r2 = r11.mParams
            r1 = r16
            r3 = r19
            r4 = r20
            r5 = r14
            r6 = r22
            r7 = r15
            r8 = r24
            r9 = r25
            r10 = r27
            r1.adjustLayoutParams(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r16.addToastView()
            android.view.View r0 = r11.mView
            java.lang.String r1 = r11.mPackageName
            r11.trySendAccessibilityEvent(r0, r1)
            if (r26 == 0) goto La7
            r26.onToastShown()     // Catch: android.os.RemoteException -> L84
            goto La7
        L84:
            r0 = move-exception
            r1 = r0
            r0 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error calling back "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r11.mPackageName
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " to notify onToastShow()"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ToastPresenter"
            android.util.Log.w(r2, r1, r0)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.widget.ToastPresenter.show(android.view.View, android.os.IBinder, android.os.IBinder, int, int, int, int, float, float, android.app.ITransientNotificationCallback, boolean):void");
    }

    public void hide(ITransientNotificationCallback callback) {
        Preconditions.checkState(this.mView != null, "No toast to hide.");
        WindowManager windowManager = getWindowManager(this.mView);
        if (this.mView.getParent() != null && windowManager != null) {
            windowManager.removeViewImmediate(this.mView);
        }
        try {
            this.mNotificationManager.finishToken(this.mPackageName, this.mToken);
        } catch (RemoteException e) {
            Log.w(TAG, "Error finishing toast window token from package " + this.mPackageName, e);
        }
        if (callback != null) {
            try {
                callback.onToastHidden();
            } catch (RemoteException e2) {
                Log.w(TAG, "Error calling back " + this.mPackageName + " to notify onToastHide()", e2);
            }
        }
        this.mView = null;
        this.mToken = null;
    }

    private WindowManager getWindowManager(View view) {
        Context context = this.mContext.get();
        if (context == null && view != null) {
            context = view.getContext();
        }
        if (context != null) {
            return (WindowManager) context.getSystemService(WindowManager.class);
        }
        return null;
    }

    public void trySendAccessibilityEvent(View view, String packageName) {
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        AccessibilityManager accessibilityManager = new AccessibilityManager(context, this.mAccessibilityManagerService, context.getUserId());
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager.removeClient();
            return;
        }
        AccessibilityEvent event = AccessibilityEvent.obtain(64);
        event.setClassName(Toast.class.getName());
        event.setPackageName(packageName);
        view.dispatchPopulateAccessibilityEvent(event);
        accessibilityManager.sendAccessibilityEvent(event);
        accessibilityManager.removeClient();
    }

    private void addToastView() {
        WindowManager windowManager = getWindowManager(this.mView);
        if (windowManager == null) {
            return;
        }
        if (this.mView.getParent() != null) {
            windowManager.removeView(this.mView);
        }
        try {
            windowManager.addView(this.mView, this.mParams);
        } catch (WindowManager.BadTokenException e) {
            Log.w(TAG, "Error while attempting to show toast from " + this.mPackageName, e);
        } catch (WindowManager.InvalidDisplayException e2) {
            Log.w(TAG, "Cannot show toast from " + this.mPackageName + " on display it was scheduled on.", e2);
        }
    }

    private static String getDisplayedText(Context context, CharSequence text) {
        String packageName = context.getPackageName();
        StringBuilder displayedText = new StringBuilder();
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            if (isVivoSystemApp(packageManager, applicationInfo)) {
                mShowingToastBackgroundAppName = null;
                return text.toString();
            }
            String appName = context.getResources().getString(applicationInfo.labelRes);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            try {
                String currentPackageName = activityManager.getRunningTasks(1).get(0).topActivity.getPackageName();
                if (!TextUtils.isEmpty(appName) && !TextUtils.isEmpty(currentPackageName) && !currentPackageName.equals(packageName)) {
                    mShowingToastBackgroundAppName = appName;
                    return displayedText.append(appName).append(": ").append(text).toString();
                }
                mShowingToastBackgroundAppName = null;
                return text.toString();
            } catch (Exception e) {
                mShowingToastBackgroundAppName = null;
                return text.toString();
            }
        } catch (Exception e2) {
            mShowingToastBackgroundAppName = null;
            return text.toString();
        }
    }

    public static String getToastBackgroundAppName() {
        return mShowingToastBackgroundAppName;
    }

    private static boolean isVivoSystemApp(PackageManager packageManager, ApplicationInfo appInfo) {
        if (mSystemAppFlag) {
            return mSystemApp;
        }
        mSystemApp = (packageManager == null || appInfo == null || (packageManager.checkSignatures("android", appInfo.packageName) != 0 && packageManager.checkSignatures("com.android.providers.contacts", appInfo.packageName) != 0 && packageManager.checkSignatures("com.android.providers.media", appInfo.packageName) != 0 && (appInfo.flags & 1) == 0 && (appInfo.flags & 128) == 0)) ? false : true;
        mSystemAppFlag = true;
        return mSystemApp;
    }

    public static View getTextToastView(Context context, Drawable iconDrawable, CharSequence mainText, CharSequence subText) {
        View view = LayoutInflater.from(context).inflate(50528546, (ViewGroup) null);
        ImageView imageView = (ImageView) view.findViewById(51183809);
        TextView mainTextView = (TextView) view.findViewById(51183891);
        TextView subTextView = (TextView) view.findViewById(51183996);
        if (iconDrawable != null) {
            imageView.lambda$setImageURIAsync$0(iconDrawable);
        } else {
            imageView.setVisibility(8);
        }
        if (mainText == null) {
            mainTextView.setVisibility(8);
        } else {
            mainTextView.lambda$setTextAsync$0(mainText);
        }
        if (subText == null) {
            subTextView.setVisibility(8);
        } else {
            subTextView.lambda$setTextAsync$0(subText);
        }
        return view;
    }

    private int dp2px(int dp) {
        Context context = this.mContext.get();
        float density = 0.0f;
        if (context != null) {
            density = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((dp * density) + 0.5f);
    }

    private int getToastYOffset(WindowManager.LayoutParams params) throws Resources.NotFoundException {
        Configuration config = this.mResources.getConfiguration();
        boolean isMultiWindow = false;
        Context context = this.mContext.get();
        boolean isShowWithoutStatusBarHeight = false;
        if (context != null) {
            try {
                isMultiWindow = Settings.System.getInt(context.getContentResolver(), SPLIT_PANEL_MODE_CHANGE_URI, 0) == 1;
            } catch (Exception e) {
            }
        }
        boolean isLandOrientation = config.orientation == 2;
        if (isLandOrientation && isMultiWindow) {
            isShowWithoutStatusBarHeight = true;
        }
        int toastYOffset = dp2px(this.isPadOs3 ? 50 : 44);
        Display display = null;
        if (context != null) {
            try {
                display = context.getDisplay();
            } catch (Exception e2) {
                VLog.w(TAG, "mContext.getDisplay() == null, pkgName = " + this.mPackageName + " exception: " + e2);
            }
        }
        if (display != null && "flip".equals(FtDeviceInfo.getDeviceType()) && display.getDisplayId() == 1) {
            return dp2px(22);
        }
        if (isShowWithoutStatusBarHeight) {
            return toastYOffset;
        }
        int statusBarHeight = 0;
        if (context != null) {
            statusBarHeight = context.getResources().getDimensionPixelOffset(R.dimen.status_bar_height);
        }
        return toastYOffset - statusBarHeight;
    }
}
