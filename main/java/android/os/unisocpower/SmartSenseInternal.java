package android.os.unisocpower;

import java.util.List;

/* loaded from: classes3.dex */
public abstract class SmartSenseInternal {
    public static final int APP_ACTION_DOWNLOADING = 2;
    public static final int APP_ACTION_LOCATION = 4;
    public static final int APP_ACTION_NONE = 0;
    public static final int APP_ACTION_PLAYING_MUSIC = 1;
    public static final int APP_CATEGORY_TYPE_MESSAGE = 1;
    public static final int APP_CATEGORY_TYPE_UNKNOWN = 0;
    public static final int SORT_BY_DEFAULT = 0;
    public static final int SORT_BY_FOREGROUND = 1;
    public static final int SORT_BY_LAUNCHCOUNT = 2;
    public static final int TIME_IN_FUTURE_TYPE_2HOURS = 0;
    public static final int TIME_IN_FUTURE_TYPE_HALFDAY = 1;
    public static final int TIME_IN_FUTURE_TYPE_ONEDAY = 2;
    public static final int TIME_SPAN_TYPE_DAILY = 1;
    public static final int TIME_SPAN_TYPE_MONTHLY = 3;
    public static final int TIME_SPAN_TYPE_NORMAL = 0;
    public static final int TIME_SPAN_TYPE_WEEKLY = 2;

    public interface AppUsageListener {
        void onAppUsageStateChanged(String str, int i, int i2);
    }

    public abstract int getAppCurrentBehaviorType(String str, int i);

    public abstract AppUsageInfo getAppRanking(String str, int i, int i2, int i3);

    public abstract List<String> getFavoriteAppList(int i, int i2, int i3);

    public abstract List<AppUsageInfo> getFavoriteAppUsageList(int i, int i2, int i3);

    public abstract float getPredictAppUsageProbability(String str, int i, int i2);

    public abstract List<AppUsageInfo> getUsageInfoForUser(int i);

    public abstract AppUsageInfo getUsageInforForPkg(String str, int i);

    public abstract boolean isReady();

    public abstract void onWakefulnessChangeFinished(boolean z);

    public abstract void registerAppUsageListener(AppUsageListener appUsageListener);

    public abstract void registerSceneStatsNotifier(ISceneStatsNotifier iSceneStatsNotifier, int i);

    public abstract void unregisterSceneStatsNotifier(ISceneStatsNotifier iSceneStatsNotifier, int i);
}
