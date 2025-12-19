package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceControl;
import android.view.blur.IVivoBlurRender;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import vivo.app.vivoscreenshot.IVivoScreenshotManager;
import vivo.util.VSlog;

/* loaded from: classes.dex */
public interface IVivoActivityThread {
    public static final boolean DEBUG_FOR_COST = false;
    public static final int FLAG_CONTINUOUS_SWITCH_PROVIDER = 4;
    public static final int MAX_BLOCK_LIST_SIZE = 30;
    public static final String TAG_VIVOFIREWALL = "VivoFirewall";
    public static final long TIME_INTERVAL_BLOCKED = 200;

    void analyzeActivity(Activity activity, Bundle bundle, Object obj);

    void boostThread(int i, boolean z, int i2, boolean z2, int i3, boolean z3, int i4, int i5);

    void callApplicationOnCreate(Instrumentation instrumentation) throws Exception;

    void dumpANRMonitor(ParcelFileDescriptor parcelFileDescriptor, String str);

    boolean dumpPromotion(FileDescriptor fileDescriptor, String[] strArr);

    boolean forceReportConfigForVivoFreeform(Activity activity, Configuration configuration);

    Object getActivityAnalyzer(Activity activity, Bundle bundle);

    int getBringupContinuousSwitch();

    Application getCallerApplication(Application application, ArrayList<Application> arrayList);

    LinkedList<BlockEvent> getRecentBlockRecords();

    IVivoScreenshotManager getVivoScreenshotManager();

    void handleActivityLaunchFail(ComponentName componentName, String str);

    void handleBindApplication(ApplicationInfo applicationInfo, boolean z);

    void handleBindApplicationBoost(ContextImpl contextImpl);

    void handleBindApplicationBoostInit(ContextImpl contextImpl);

    void handleBindApplicationBoostMarBeginTime();

    boolean ignoreUpdateConfigForVivoFreeformIfNeed(Activity activity, Configuration configuration);

    void init(Context context);

    void initANRManager(ApplicationInfo applicationInfo, Context context, Looper looper, int i);

    void initialize(ActivityThread activityThread, Context context, String str, ApplicationInfo applicationInfo);

    boolean isKeepFrozenProvider(ContentProviderHolder contentProviderHolder, int i, IApplicationThread iApplicationThread);

    boolean isRunningFromVivoBackupByPkg(String str);

    boolean isVivoFreeformNeedSupportMultiWindow(Activity activity, int i);

    Application makeApplicationForProviderIfNeed(Context context, ApplicationInfo applicationInfo, ArrayList<Application> arrayList);

    boolean needEnhanceSuperProcessFeature();

    void onActivityStart();

    void onMEMCEnabled(int i, int i2);

    void onMEMCInfo(String str, String str2);

    void onPromotionFpsUpdate(int i);

    boolean onTransact(ActivityThread activityThread, int i, Parcel parcel, Parcel parcel2, int i2);

    void onVSREnabled(int i, int i2);

    void onWallpaperVisibilityChanged(boolean z, SurfaceControl surfaceControl, Rect rect);

    void pauseActivityBegin(Activity activity);

    void registerToSuperProcessIfNeeded(Application application);

    void registerWallpaperChangeListener(IVivoBlurRender.WallpaperSurfaceChangeListener wallpaperSurfaceChangeListener);

    void resumeActivity(Activity activity);

    void setBringupContinuousSwitch(int i);

    void setPreloadAction(int i);

    void setPreloadStatus(int i);

    void setThreadRT(boolean z, int i);

    void unregisterWallpaperChangeListener(IVivoBlurRender.WallpaperSurfaceChangeListener wallpaperSurfaceChangeListener);

    void updateProcessState(int i);

    public static abstract class BlockEvent {
        final long time = SystemClock.elapsedRealtime();

        public abstract boolean equals(BlockEvent blockEvent);

        public abstract String toString();

        BlockEvent() {
        }
    }

    public static final class BlockProviderEvent extends BlockEvent {
        String authority;

        public BlockProviderEvent(String authority) {
            this.authority = authority;
        }

        @Override // android.app.IVivoActivityThread.BlockEvent
        public boolean equals(BlockEvent o) {
            if (o instanceof BlockProviderEvent) {
                BlockProviderEvent event = (BlockProviderEvent) o;
                if (!TextUtils.isEmpty(this.authority) && this.authority.equals(event.authority)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // android.app.IVivoActivityThread.BlockEvent
        public String toString() {
            return "{BlockProviderEvent:time[+" + this.time + "],authority[" + this.authority + "]}";
        }
    }

    public static final class BlockServiceEvent extends BlockEvent {
        Intent intent;

        public BlockServiceEvent(Intent intent) {
            if (intent != null) {
                this.intent = intent.cloneFilter();
            }
        }

        @Override // android.app.IVivoActivityThread.BlockEvent
        public boolean equals(BlockEvent o) {
            if (o instanceof BlockServiceEvent) {
                BlockServiceEvent event = (BlockServiceEvent) o;
                if (this.intent != null && this.intent.filterEquals(event.intent)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // android.app.IVivoActivityThread.BlockEvent
        public String toString() {
            return "{BlockServiceEvent:time[+" + this.time + "],intent[" + this.intent + "]}";
        }
    }

    static boolean checkAllRecords(LinkedList<BlockEvent> recordsList, BlockEvent event) {
        if (recordsList == null || event == null) {
            return false;
        }
        long nowTime = SystemClock.elapsedRealtime();
        synchronized (recordsList) {
            verifyEventRecords(recordsList);
            Iterator<BlockEvent> iterator = recordsList.iterator();
            while (iterator.hasNext()) {
                if (event.equals(iterator.next())) {
                    checkTime(nowTime, " checkAllRecords true." + event.toString());
                    return true;
                }
            }
            checkTime(nowTime, "checkAllRecords false." + event.toString());
            return false;
        }
    }

    static void addEventRecord(LinkedList<BlockEvent> recordsList, BlockEvent event) {
        if (recordsList == null || event == null) {
            return;
        }
        long nowTime = SystemClock.elapsedRealtime();
        synchronized (recordsList) {
            verifyEventRecords(recordsList);
            recordsList.add(event);
        }
        checkTime(nowTime, "addEventRecord: " + event);
    }

    private static void verifyEventRecords(LinkedList<BlockEvent> recordsList) {
        if (recordsList == null) {
            return;
        }
        long nowTime = SystemClock.elapsedRealtime();
        while (recordsList.size() > 0) {
            if (nowTime - recordsList.getLast().time > 200 || recordsList.size() > 30) {
                recordsList.removeLast();
            } else {
                return;
            }
        }
    }

    private static void checkTime(long startTime, String where) {
        long now = SystemClock.elapsedRealtime();
        if (now - startTime > 50) {
            VSlog.w(TAG_VIVOFIREWALL, "Slow operation: " + (now - startTime) + "ms so far, now at " + where);
        }
    }
}
