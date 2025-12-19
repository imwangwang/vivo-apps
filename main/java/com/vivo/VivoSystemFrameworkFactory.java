package com.vivo;

import android.animation.Animator;
import android.animation.IVivoAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.ApplicationErrorReport;
import android.app.Dialog;
import android.app.IVivoActivity;
import android.app.IVivoActivityManager;
import android.app.IVivoActivityThread;
import android.app.IVivoAlertDialogBuilder;
import android.app.IVivoAppBindData;
import android.app.IVivoApplicationContentResolver;
import android.app.IVivoArgsSuffix;
import android.app.IVivoBaseCanvas;
import android.app.IVivoBaseRecordingCanvas;
import android.app.IVivoContextImpl;
import android.app.IVivoCrashInfo;
import android.app.IVivoDialog;
import android.app.IVivoNotificationManager;
import android.app.IVivoResourcesManager;
import android.app.IVivoStatusBarManager;
import android.app.IVivoWallpaperManager;
import android.app.StatusBarManager;
import android.app.admin.IDevicePolicyManager;
import android.app.admin.IVivoCustomDevicePolicyManager;
import android.app.backup.IVivoBackupAgent;
import android.app.backup.IVivoFullBackup;
import android.appwidget.IVivoAppWidgetContext;
import android.content.ComponentName;
import android.content.Context;
import android.content.IVivoClipboardManager;
import android.content.IVivoContentProvider;
import android.content.IVivoIntent;
import android.content.pm.IVivoPackageItemInfo;
import android.content.res.IVivoConfiguration;
import android.content.res.IVivoNightModeConfiguration;
import android.content.res.IVivoResources;
import android.content.res.IVivoResourcesImpl;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.graphics.Bitmap;
import android.graphics.IVivoBitmap;
import android.graphics.drawable.IVivoDrawableInflater;
import android.hardware.IVivoSensorEventQueue;
import android.hardware.IVivoSystemSensorManager;
import android.hardware.input.IInputManager;
import android.hardware.input.IVivoInputManager;
import android.hardware.input.IVivoInputManagerGlobal;
import android.location.IVivoLocation;
import android.media.IVivoAudioRecord;
import android.media.IVivoMediaPlayer;
import android.media.MediaPlayer;
import android.os.IVivoLooper;
import android.os.storage.IVivoStorageManager;
import android.preference.DialogPreference;
import android.preference.IVivoDialogPreference;
import android.preference.IVivoEditTextPreference;
import android.preference.IVivoPreference;
import android.preference.IVivoPreferenceScreen;
import android.preference.Preference;
import android.preference.PreferenceScreen;
import android.provider.IVivoSettings;
import android.service.notification.IVivoZenModeConfig;
import android.util.IVivoApkSignatureVerifier;
import android.util.IVivoDomainHelper;
import android.util.IVivoNtpTrustedTime;
import android.util.Log;
import android.util.NtpTrustedTime;
import android.view.Choreographer;
import android.view.IVivoChoreographer;
import android.view.IVivoInputEventReceiver;
import android.view.IVivoInsetsController;
import android.view.IVivoLayoutParams;
import android.view.IVivoSurfaceView;
import android.view.IVivoVelocityTracker;
import android.view.IVivoView;
import android.view.IVivoViewGroup;
import android.view.IVivoViewRootImpl;
import android.view.IVivoViewTreeObserver;
import android.view.IVivoWindowLayout;
import android.view.InputChannel;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowLayout;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.IVivoAnimation;
import android.view.animation.IVivoAnimationUtils;
import android.view.inputmethod.IVivoInputMethodManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.IVivoTextClassification;
import android.widget.Editor;
import android.widget.IFontSymbol;
import android.widget.IVivoAbsListView;
import android.widget.IVivoEditor;
import android.widget.IVivoMagnifier;
import android.widget.IVivoScrollView;
import android.widget.IVivoTextView;
import android.widget.IVivoTextViewOnReceiveContentListener;
import android.widget.TextView;
import com.android.internal.accessibility.IVivoAccessibilityShortcutController;
import com.android.internal.app.IVivoAlertController;
import com.android.internal.app.IVivoSuggestedLocaleAdapter;
import com.android.internal.os.IVivoRuntimeInit;
import com.android.internal.os.IVivoStats;
import com.android.internal.os.IVivoZygoteInit;
import com.android.internal.policy.DecorView;
import com.android.internal.policy.IVivoDecorView;
import com.android.internal.policy.IVivoPhoneWindow;
import com.android.internal.policy.PhoneWindow;
import com.android.internal.widget.IVivoFloatingToolbar;
import com.android.internal.widget.floatingtoolbar.FloatingToolbarPopup;
import com.android.server.IVivoBootReceiver;
import com.android.server.IVivoSystemConfig;
import com.vivo.camera.IVivoCameraAction;
import com.vivo.perf.bigdata.IVivoPerfBigdata;
import com.vivo.softopt.ISoftFPSAnimationMnger;
import com.vivo.softopt.ISoftFPSGlobal;
import com.vivo.softopt.ISoftFPSManager;
import com.vivo.softopt.ISoftFPSViewSelfManager;
import com.vivo.superprocess.IVivoSpManagerApp;
import com.vivo.vspa.promotion.IPromotionManager;
import java.util.List;
import vivo.app.clipboard.IVivoSupClipboardService;

/* loaded from: classes5.dex */
public abstract class VivoSystemFrameworkFactory {
    static final String TAG = "VivoSystemFrameworkFactory";
    static final String implClass = "com.vivo.VivoSystemFrameworkFactoryImpl";
    private static VivoSystemFrameworkFactory mFactoryImpl;
    private static final Object mLock = new Object();

    public abstract IVivoAppWidgetContext createAppWidgetContext();

    public abstract IFontSymbol createFontSymbol();

    public abstract IPromotionManager createPromotionManager();

    public abstract ISoftFPSViewSelfManager createViewSoftManager(ClassLoader classLoader);

    public abstract IVivoAbsListView createVivoAbsListView();

    public abstract IVivoAccessibilityShortcutController createVivoAccessibilityShortcutController(Context context);

    public abstract IVivoActivity createVivoActivity(Activity activity);

    public abstract IVivoActivityManager createVivoActivityManager(ActivityManager activityManager);

    public abstract IVivoActivityThread createVivoActivityThreadImpl(ActivityThread activityThread);

    public abstract IVivoAlertController createVivoAlertController();

    public abstract IVivoAlertDialogBuilder createVivoAlertDialogBuilder();

    public abstract IVivoAnimation createVivoAnimation(Animation animation);

    public abstract IVivoAnimationUtils createVivoAnimationUtils();

    public abstract IVivoAnimator createVivoAnimator(Animator animator);

    public abstract IVivoApkSignatureVerifier createVivoApkSignatureVerifier();

    public abstract IVivoAppBindData createVivoAppBindDataImpl();

    public abstract IVivoApplicationContentResolver createVivoApplicationContentResolverImpl();

    public abstract IVivoArgsSuffix createVivoArgs();

    public abstract IVivoAudioRecord createVivoAudioRecordImpl();

    public abstract IVivoBackupAgent createVivoBackupAgent();

    public abstract IVivoBaseCanvas createVivoBaseCanvas();

    public abstract IVivoBaseRecordingCanvas createVivoBaseRecordingCanvas();

    public abstract IVivoBitmap createVivoBitmap(Bitmap bitmap);

    public abstract IVivoBootReceiver createVivoBootReceiver();

    public abstract List<IVivoCameraAction> createVivoCameraActionList(Context context);

    public abstract IVivoChoreographer createVivoChoreographer(Choreographer choreographer);

    public abstract IVivoClipboardManager createVivoClipboardManager();

    public abstract IVivoConfiguration createVivoConfiguration();

    public abstract IVivoContentProvider createVivoContentProvider();

    public abstract IVivoContextImpl createVivoContextImpl();

    public abstract IVivoCrashInfo createVivoCrashInfo(ApplicationErrorReport.CrashInfo crashInfo);

    public abstract IVivoCustomDevicePolicyManager createVivoCustomDevicePolicyManagerImpl(Context context, IDevicePolicyManager iDevicePolicyManager);

    public abstract IVivoDecorView createVivoDecorView(DecorView decorView);

    public abstract IVivoDialog createVivoDialog(Dialog dialog);

    public abstract IVivoDialogPreference createVivoDialogPreference(DialogPreference dialogPreference, Context context);

    public abstract IVivoDomainHelper createVivoDomainHelper();

    public abstract IVivoDrawableInflater createVivoDrawableInflater();

    public abstract IVivoEditTextPreference createVivoEditTextPreference(Context context);

    public abstract IVivoEditor createVivoEditor(Editor editor, TextView textView);

    public abstract IVivoFloatingToolbar createVivoFloatingToolbar();

    public abstract IVivoFullBackup createVivoFullBackup();

    public abstract IVivoInputEventReceiver createVivoInputEventReceiver(InputChannel inputChannel);

    public abstract IVivoInputManager createVivoInputManager(IInputManager iInputManager);

    public abstract IVivoInputManagerGlobal createVivoInputManagerGlobal(IInputManager iInputManager);

    public abstract IVivoInputMethodManager createVivoInputMethodManager(InputMethodManager inputMethodManager);

    public abstract IVivoInsetsController createVivoInsetsController();

    public abstract IVivoIntent createVivoIntentImpl();

    public abstract IVivoLayoutParams createVivoLayoutParams(WindowManager.LayoutParams layoutParams);

    public abstract FloatingToolbarPopup createVivoLocalFloatingToolbarPopup(Context context, View view);

    public abstract IVivoLocation createVivoLocation();

    public abstract IVivoLooper createVivoLooper();

    public abstract IVivoMagnifier createVivoMagnifier();

    public abstract IVivoMediaPlayer createVivoMediaPlayer(MediaPlayer mediaPlayer);

    public abstract IVivoNightModeConfiguration createVivoNightModeConfiguration();

    public abstract IVivoNotificationManager createVivoNotificationManager();

    public abstract IVivoNtpTrustedTime createVivoNtpTrustedTime(Context context, NtpTrustedTime ntpTrustedTime);

    public abstract IVivoPackageItemInfo createVivoPackageItemInfo();

    public abstract IVivoPerfBigdata createVivoPerfBigdata();

    public abstract IVivoPhoneWindow createVivoPhoneWindow(PhoneWindow phoneWindow, ComponentName componentName);

    public abstract IVivoPreference createVivoPreference(Preference preference);

    public abstract IVivoPreferenceScreen createVivoPreferenceScreen(PreferenceScreen preferenceScreen, Context context);

    public abstract IVivoResources createVivoResources(Resources resources);

    public abstract IVivoResourcesImpl createVivoResourcesImpl(ResourcesImpl resourcesImpl);

    public abstract IVivoResourcesManager createVivoResourcesManager();

    public abstract IVivoRuntimeInit createVivoRuntimeInit();

    public abstract IVivoScrollView createVivoScrollView(Context context);

    public abstract IVivoSensorEventQueue createVivoSensorEventQueueImpl();

    public abstract IVivoSettings createVivoSettings();

    public abstract ISoftFPSAnimationMnger createVivoSoftAniManager(ClassLoader classLoader);

    public abstract ISoftFPSGlobal createVivoSoftFPSGlobal(ClassLoader classLoader);

    public abstract ISoftFPSManager createVivoSoftFPSManager(ClassLoader classLoader);

    public abstract IVivoSpManagerApp createVivoSpManagerApp();

    public abstract IVivoStats createVivoStats();

    public abstract IVivoStatusBarManager createVivoStatusBarManager(StatusBarManager statusBarManager);

    public abstract IVivoStorageManager createVivoStorageManagerImpl();

    public abstract IVivoSuggestedLocaleAdapter createVivoSuggestedLocaleAdapter();

    public abstract IVivoSupClipboardService createVivoSupClipboardService();

    public abstract IVivoSurfaceView createVivoSurfaceView(SurfaceView surfaceView);

    public abstract IVivoSystemConfig createVivoSystemConfig();

    public abstract IVivoSystemSensorManager createVivoSystemSensorManagerImpl();

    public abstract IVivoTextClassification createVivoTextClassification();

    public abstract IVivoTextView createVivoTextView(TextView textView);

    public abstract IVivoTextViewOnReceiveContentListener createVivoTextViewOnReceiveContentListener();

    public abstract IVivoVelocityTracker createVivoVelocityTrakcer(VelocityTracker velocityTracker);

    public abstract IVivoView createVivoView(View view);

    public abstract IVivoViewGroup createVivoViewGroup(ViewGroup viewGroup);

    public abstract IVivoViewRootImpl createVivoViewRootImpl(ViewRootImpl viewRootImpl);

    public abstract IVivoViewTreeObserver createVivoViewTreeObserver(ViewTreeObserver viewTreeObserver);

    public abstract IVivoWallpaperManager createVivoWallpaperManager();

    public abstract IVivoWindowLayout createVivoWindowLayout(WindowLayout windowLayout);

    public abstract IVivoZenModeConfig createVivoZenModeConfig();

    public abstract IVivoZygoteInit createVivoZygoteInit();

    public static VivoSystemFrameworkFactory getSystemFrameworkFactoryImpl() {
        synchronized (mLock) {
            if (mFactoryImpl != null) {
                return mFactoryImpl;
            }
            try {
                mFactoryImpl = (VivoSystemFrameworkFactory) Class.forName(implClass).newInstance();
                if (mFactoryImpl != null) {
                    Log.i(TAG, "Instance implClass com.vivo.VivoSystemFrameworkFactoryImpl");
                    return mFactoryImpl;
                }
                Log.i(TAG, "Cannot instance implClass com.vivo.VivoSystemFrameworkFactoryImpl");
                return null;
            } catch (Exception localException) {
                Log.i(TAG, "Cannot instance implClass com.vivo.VivoSystemFrameworkFactoryImpl with exception", localException);
                return null;
            }
        }
    }
}
