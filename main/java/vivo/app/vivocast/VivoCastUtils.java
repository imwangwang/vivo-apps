package vivo.app.vivocast;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.AppGlobals;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.IPackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.telecom.Logging.Session;
import android.util.ArrayMap;
import android.util.IntArray;
import android.view.animation.Animation;
import com.android.internal.policy.TransitionAnimation;
import java.util.List;
import vivo.app.vivocast.ITransitionCompatCallback;
import vivo.util.CastLog;

/* loaded from: classes5.dex */
public class VivoCastUtils {
    public static final String CARLAUNCHER_ACTIVITY_NAME = "com.vivo.carlauncher/.activity.CarLauncherActivity";
    private static final String CAR_ACTIVITY_ANIM_STYLE_NAME = "CarActivityAnimation";
    public static final String CAR_ANIM_PACKAGE = "com.vivo.carlauncher";
    public static final String CAR_BOOST_TAG = "CarBoost";
    private static final String CAR_FOCUS_RES_ID = "system_accessbility_focus";
    private static final String CAR_FOCUS_RES_TYPE = "drawable";
    public static final String CAR_LAUNCHER_PACKAGE = "com.vivo.carlauncher";
    public static final String CAR_NETWORKING_PACKAGE = "com.vivo.car.networking";
    private static final String TAG = "VivoCastUtils";
    private static ITransitionCompatCallback sCallback;
    private static Drawable sCarAccessibilityFocusDrawable;
    private static IntArray sCarDisplayIds;
    private static Resources sCarNetworkingResource;
    private static float sDimension;
    private static int sDimensionPixelOffset;
    private static int sDimensionPixelSize;
    public static String sGaodeMainActivityName;
    public static String sGaodePackageName;
    public static String sGaodeSplashActivityName;
    public static int sRemovingStartingSurfaceDelay;
    private static List<String> sStartingAnimBlacklist;
    private static int sStatusBarHeightIdentifier;
    private static List<String> sWarmStartingAnimBlacklist;
    private static int sCarActivityAnimStyleResId = -1;
    private static boolean sSupportAnim = true;
    private static final ArrayMap<String, ActivityInfo> sActivityInfoMap = new ArrayMap<>();
    public static boolean sBoostStartingAnimEnabled = false;

    public static int getCarActivityAnimResId(Context context) {
        if (sCarActivityAnimStyleResId <= 0) {
            sCarActivityAnimStyleResId = getResId(context, "com.vivo.carlauncher", CAR_ACTIVITY_ANIM_STYLE_NAME, "style");
        }
        return sCarActivityAnimStyleResId;
    }

    public static int getCarIdentifier(String name, String defType, String defPackage) {
        if (VivoCastAppManager.specificStatusBarHeight() && "status_bar_height".equals(name) && "dimen".equals(defType) && "android".equals(defPackage)) {
            if (sStatusBarHeightIdentifier > 0 && sDimension > 0.0f) {
                return sStatusBarHeightIdentifier;
            }
            try {
                if (sCarNetworkingResource == null) {
                    sCarNetworkingResource = ActivityThread.currentActivityThread().getApplication().getPackageManager().getResourcesForApplication(CAR_NETWORKING_PACKAGE);
                }
                if (sCarNetworkingResource != null) {
                    sStatusBarHeightIdentifier = sCarNetworkingResource.getIdentifier(name, defType, CAR_NETWORKING_PACKAGE);
                }
                if (sStatusBarHeightIdentifier > 0) {
                    if (sDimension <= 0.0f) {
                        sDimension = sCarNetworkingResource.getDimension(sStatusBarHeightIdentifier);
                    }
                    if (sDimensionPixelSize <= 0) {
                        sDimensionPixelSize = sCarNetworkingResource.getDimensionPixelSize(sStatusBarHeightIdentifier);
                    }
                    if (sDimensionPixelOffset <= 0) {
                        sDimensionPixelOffset = sCarNetworkingResource.getDimensionPixelOffset(sStatusBarHeightIdentifier);
                    }
                }
                if (CastLog.DEBUG) {
                    CastLog.W(TAG, " ResourcesImpl getIdentifier Package:" + ActivityThread.currentPackageName() + " sStatusBarHeightIdentifier=" + sStatusBarHeightIdentifier + " sDimension=" + sDimension + " sDimensionPixelSize=" + sDimensionPixelSize + " sDimensionPixelOffset=" + sDimensionPixelOffset, new RuntimeException(TAG).fillInStackTrace());
                }
                if (sStatusBarHeightIdentifier > 0 && sDimension > 0.0f) {
                    CastLog.I(TAG, "getCarIdentifier fakeStatusBarHeight sDimension=" + sDimension);
                    return sStatusBarHeightIdentifier;
                }
                return 0;
            } catch (Throwable t) {
                CastLog.E(TAG, "getCarIdentifier failed ", t);
                return 0;
            }
        }
        return 0;
    }

    public static float getDimension(int id) {
        if (VivoCastAppManager.specificStatusBarHeight() && sStatusBarHeightIdentifier == id && sDimension > 0.0f) {
            return sDimension;
        }
        return 0.0f;
    }

    public static int getDimensionPixelSize(int id) {
        if (VivoCastAppManager.specificStatusBarHeight() && sStatusBarHeightIdentifier == id && sDimensionPixelSize > 0) {
            return sDimensionPixelSize;
        }
        return 0;
    }

    public static int getDimensionPixelOffset(int id) {
        if (VivoCastAppManager.specificStatusBarHeight() && sStatusBarHeightIdentifier == id && sDimensionPixelOffset > 0) {
            return sDimensionPixelOffset;
        }
        return 0;
    }

    private static int getResId(Context context, String packageName, String resName, String resType) {
        try {
            Resources appResource = context.getPackageManager().getResourcesForApplication(packageName);
            if (appResource == null) {
                return -1;
            }
            int resId = appResource.getIdentifier(resName, resType, packageName);
            return resId;
        } catch (Throwable t) {
            CastLog.E(TAG, "getResId failed ", t);
            return -1;
        }
    }

    public static void resetCarAnimResIdIfNeed(String packageName, String processName) {
        if (supportAnim() && sCarActivityAnimStyleResId > 0 && "com.vivo.carlauncher".equals(packageName) && "com.vivo.carlauncher".equals(processName)) {
            sCarActivityAnimStyleResId = -1;
        }
    }

    public static boolean isCarMapDisplay(int displayId) {
        return VivoCastManager.isCarMainDisplay(displayId) || VivoCastManager.isCarMiniDisplay(displayId);
    }

    public static boolean supportAnim() {
        return sSupportAnim;
    }

    public static void enableAnim(boolean enable) {
        sSupportAnim = enable;
    }

    public static int getCastDisplayId(int type) {
        try {
            int displayId = VivoCastManager.getService().getCastDisplayId(type);
            return displayId;
        } catch (Throwable t) {
            CastLog.E(TAG, "getCastDisplayId failed ", t);
            return -1;
        }
    }

    public static int getCarMainDisplayId() {
        return getCastDisplayId(0);
    }

    public static int getCarMiniDisplayId() {
        return getCastDisplayId(2);
    }

    public static int getCarModeDisplayId() {
        return getCastDisplayId(3);
    }

    public static boolean isCarDisplayRunning() {
        return getCarMainDisplayId() != -1;
    }

    public static Drawable getCarAccessibilityFocusDrawable(Context context, int displayId) {
        if (displayId == -1 || displayId != getCarMainDisplayId()) {
            return null;
        }
        if (sCarAccessibilityFocusDrawable == null) {
            try {
                sCarNetworkingResource = context.getPackageManager().getResourcesForApplication(CAR_NETWORKING_PACKAGE);
                int resId = -1;
                if (sCarNetworkingResource != null) {
                    resId = sCarNetworkingResource.getIdentifier(CAR_FOCUS_RES_ID, CAR_FOCUS_RES_TYPE, CAR_NETWORKING_PACKAGE);
                }
                if (resId > 0) {
                    sCarAccessibilityFocusDrawable = sCarNetworkingResource.getDrawable(resId);
                }
                if (sCarAccessibilityFocusDrawable == null) {
                    CastLog.W(TAG, "None car accessibility focus drawable!");
                }
            } catch (Throwable t) {
                CastLog.E(TAG, "getCarAccessibilityFocusDrawable failed ", t);
            }
        }
        return sCarAccessibilityFocusDrawable;
    }

    private static boolean initializeTransitionCompat(int startDisplayId, int endDisplayId) {
        CastLog.d(TAG, "initializeTransitionCompat");
        int carMainDisplayId = getCarMainDisplayId();
        if (carMainDisplayId != -1) {
            if (sCarDisplayIds == null) {
                sCarDisplayIds = new IntArray(2);
            }
            if (sCarDisplayIds.indexOf(carMainDisplayId) == -1) {
                sCarDisplayIds.add(carMainDisplayId);
            }
            int carMiniDisplayId = getCarMiniDisplayId();
            if (carMiniDisplayId != -1 && sCarDisplayIds.indexOf(carMiniDisplayId) == -1) {
                sCarDisplayIds.add(carMiniDisplayId);
            }
            if (sCallback == null) {
                sCallback = getTransitionCompatCb();
                try {
                    VivoCastManager.getService().registerTransitionCompatCallBack(sCallback);
                    return true;
                } catch (Throwable t) {
                    CastLog.E(TAG, "registerTransitionCompatCallBack failed ", t);
                    return true;
                }
            }
            return true;
        }
        if (sCarDisplayIds != null) {
            sCarDisplayIds.clear();
            return false;
        }
        return false;
    }

    public static Animation loadCarAnimationAttr(int startDisplayId, int endDisplayId, int animAttr, TransitionAnimation transitionAnim) {
        if (!supportAnim()) {
            return null;
        }
        if (!VivoCastManager.isVivoDisplay(endDisplayId) && !VivoCastManager.isVivoDisplay(startDisplayId)) {
            return null;
        }
        CastLog.d(TAG, "loadCarAnimationAttr sCarDisplayIds=" + sCarDisplayIds);
        synchronized (VivoCastUtils.class) {
            if ((sCarDisplayIds == null || sCarDisplayIds.size() == 0 || (sCarDisplayIds.indexOf(endDisplayId) == -1 && sCarDisplayIds.indexOf(startDisplayId) == -1)) && !initializeTransitionCompat(startDisplayId, endDisplayId)) {
                return null;
            }
            int carAnimStyleResId = getCarActivityAnimResId(transitionAnim.mContext);
            if (carAnimStyleResId > 0) {
                return transitionAnim.loadAnimationAttr("com.vivo.carlauncher", carAnimStyleResId, animAttr, false);
            }
            return null;
        }
    }

    /* renamed from: vivo.app.vivocast.VivoCastUtils$1 */
    class AnonymousClass1 extends ITransitionCompatCallback.Stub {
        AnonymousClass1() {
        }

        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onDisplayAdded(int displayId) {
            CastLog.d(VivoCastUtils.TAG, " onDisplayAdded:" + displayId);
            synchronized (VivoCastUtils.class) {
                if (VivoCastUtils.sCarDisplayIds == null) {
                    VivoCastUtils.sCarDisplayIds = new IntArray(2);
                }
                if (VivoCastUtils.sCarDisplayIds.indexOf(displayId) == -1) {
                    VivoCastUtils.sCarDisplayIds.add(displayId);
                }
            }
        }

        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onCastEnd() {
            CastLog.d(VivoCastUtils.TAG, "onCastEnd");
            synchronized (VivoCastUtils.class) {
                if (VivoCastUtils.sCarDisplayIds != null) {
                    VivoCastUtils.sCarDisplayIds.clear();
                }
            }
            VivoCastUtils.sCarActivityAnimStyleResId = -1;
        }

        @Override // vivo.app.vivocast.ITransitionCompatCallback
        public void onAnimEnable(boolean enable) {
            CastLog.d(VivoCastUtils.TAG, "onAnimEnable enable=" + enable);
            VivoCastUtils.enableAnim(enable);
        }
    }

    private static ITransitionCompatCallback.Stub getTransitionCompatCb() {
        return new ITransitionCompatCallback.Stub() { // from class: vivo.app.vivocast.VivoCastUtils.1
            AnonymousClass1() {
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onDisplayAdded(int displayId) {
                CastLog.d(VivoCastUtils.TAG, " onDisplayAdded:" + displayId);
                synchronized (VivoCastUtils.class) {
                    if (VivoCastUtils.sCarDisplayIds == null) {
                        VivoCastUtils.sCarDisplayIds = new IntArray(2);
                    }
                    if (VivoCastUtils.sCarDisplayIds.indexOf(displayId) == -1) {
                        VivoCastUtils.sCarDisplayIds.add(displayId);
                    }
                }
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onCastEnd() {
                CastLog.d(VivoCastUtils.TAG, "onCastEnd");
                synchronized (VivoCastUtils.class) {
                    if (VivoCastUtils.sCarDisplayIds != null) {
                        VivoCastUtils.sCarDisplayIds.clear();
                    }
                }
                VivoCastUtils.sCarActivityAnimStyleResId = -1;
            }

            @Override // vivo.app.vivocast.ITransitionCompatCallback
            public void onAnimEnable(boolean enable) {
                CastLog.d(VivoCastUtils.TAG, "onAnimEnable enable=" + enable);
                VivoCastUtils.enableAnim(enable);
            }
        };
    }

    public static boolean animEnabled(int startDisplayId, int endDisplayId) {
        if (VivoCastManager.isVivoDisplay(endDisplayId) || VivoCastManager.isVivoDisplay(startDisplayId)) {
            synchronized (VivoCastUtils.class) {
                if (sCarDisplayIds != null && ((sCarDisplayIds.indexOf(endDisplayId) != -1 || sCarDisplayIds.indexOf(startDisplayId) != -1) && !supportAnim())) {
                    CastLog.d(TAG, "Skip Animation");
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    public static void adjustConfig(Configuration config, int dpi) {
        if (config != null) {
            int lastDensityDpi = config.densityDpi;
            if (lastDensityDpi != dpi) {
                config.densityDpi = dpi;
                config.screenWidthDp = scaleDp(config.screenWidthDp, lastDensityDpi, dpi);
                config.screenHeightDp = scaleDp(config.screenHeightDp, lastDensityDpi, dpi);
                config.smallestScreenWidthDp = scaleDp(config.smallestScreenWidthDp, lastDensityDpi, dpi);
                config.compatScreenWidthDp = scaleDp(config.compatScreenWidthDp, lastDensityDpi, dpi);
                config.compatScreenHeightDp = scaleDp(config.compatScreenHeightDp, lastDensityDpi, dpi);
                config.compatSmallestScreenWidthDp = scaleDp(config.compatSmallestScreenWidthDp, lastDensityDpi, dpi);
            }
            if (CastLog.DEBUG) {
                CastLog.D(TAG, "adjustConfig config:" + config + " \n lastDensityDpi=" + lastDensityDpi);
            }
        }
    }

    private static int scaleDp(int originDp, int originDensityDpi, int dpi) {
        return (int) (((originDp * originDensityDpi) / dpi) + 0.5f);
    }

    public static void onCastConfigUpdated(int type, List<String> list) {
        if (list == null) {
        }
        switch (type) {
            case 14:
                updateSplashList(list);
                break;
            case 15:
                sStartingAnimBlacklist = List.copyOf(list);
                break;
            case 16:
                updateGaodeInfo(list);
                break;
            case 18:
                sWarmStartingAnimBlacklist = List.copyOf(list);
                break;
        }
    }

    public static boolean boostAnimForCar(int displayId) {
        return sBoostStartingAnimEnabled && VivoCastManager.isCarMainDisplay(displayId);
    }

    public static boolean isInStartingAnimBlackList(String packageName) {
        return sStartingAnimBlacklist != null && sStartingAnimBlacklist.contains(packageName);
    }

    public static boolean isInWarmStartingAnimBlackList(String packageName) {
        return sWarmStartingAnimBlacklist != null && sWarmStartingAnimBlacklist.contains(packageName);
    }

    public static ActivityInfo getReplacedActivityInfo(int displayId, String packageName) {
        ActivityInfo activityInfo = null;
        if (boostAnimForCar(displayId)) {
            synchronized (sActivityInfoMap) {
                activityInfo = sActivityInfoMap.get(packageName);
            }
        }
        return activityInfo;
    }

    public static boolean shouldAddSplash(String packageName) {
        boolean contains;
        synchronized (sActivityInfoMap) {
            contains = (sActivityInfoMap.containsKey(packageName) && sActivityInfoMap.get(packageName) == null) ? false : true;
        }
        return contains;
    }

    private static void updateGaodeInfo(List<String> list) {
        if (list != null && list.size() > 0) {
            try {
                sGaodePackageName = list.get(0);
                sGaodeSplashActivityName = list.get(1);
                sGaodeMainActivityName = list.get(2);
                sRemovingStartingSurfaceDelay = Integer.parseInt(list.get(3));
            } catch (Exception e) {
                CastLog.W(CAR_BOOST_TAG, "updateGaodeInfo exception", e);
            }
        }
    }

    private static void updateSplashList(List<String> list) {
        if (list != null && list.size() > 0) {
            int userId = ActivityManager.getCurrentUser();
            IPackageManager packageManager = AppGlobals.getPackageManager();
            for (String str : list) {
                ActivityInfo targetActivityInfo = null;
                try {
                    String[] strs = str.split(Session.SESSION_SEPARATION_CHAR_CHILD);
                    String packageName = strs[0];
                    String targetActivityName = strs[1];
                    if (packageName == null) {
                        continue;
                    } else {
                        if (targetActivityName != null) {
                            targetActivityInfo = packageManager.getActivityInfo(new ComponentName(CAR_NETWORKING_PACKAGE, targetActivityName), 1L, userId);
                            CastLog.D(CAR_BOOST_TAG, "updateSplashList packageName=" + packageName + ", targetActivityInfo=" + targetActivityInfo);
                        }
                        synchronized (sActivityInfoMap) {
                            sActivityInfoMap.put(packageName, targetActivityInfo);
                        }
                    }
                } catch (Exception e) {
                    CastLog.W(CAR_BOOST_TAG, "updateSplashList list exception", e);
                }
            }
        }
    }
}
