package vivo.app.adaptiveui.config;

import android.app.Activity;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import vivo.app.adaptiveui.manager.ActivityConfig;
import vivo.app.adaptiveui.manager.AdaptiveViewStrategy;
import vivo.app.adaptiveui.manager.AppConfig;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class StrategyConfig {
    private AppConfig mAppConfig;
    private HashMap<String, ActivityConfig> mAppActivityConfig = new HashMap<>();
    private WeakReference<Activity> mCurrentActivity = null;
    public List<String> mResumedActivityList = new ArrayList();
    private String mPausedActivity = null;
    private String mAdjustMetricActivity = null;

    public void getAppActivityInfoFromServer(String pkgName) {
        Map<String, ActivityConfig> appActivityConfigMap = ServiceHelper.getAppActivityConfig(pkgName);
        this.mAppActivityConfig.putAll(appActivityConfigMap);
    }

    public void updatePauseActivity(String pausedActivity) {
        this.mPausedActivity = pausedActivity;
    }

    public void addResumeActivityInList(String resumeActivity) {
        if (!this.mResumedActivityList.contains(resumeActivity)) {
            this.mResumedActivityList.add(resumeActivity);
        }
    }

    public void removeActivityInList(String activityName) {
        if (this.mResumedActivityList.contains(activityName)) {
            this.mResumedActivityList.remove(activityName);
        }
    }

    public List<String> getResumeActivityList() {
        return this.mResumedActivityList;
    }

    public String getPauseActivity() {
        return this.mPausedActivity;
    }

    public void setCurAdjustMetricActivity(String activityName) {
        this.mAdjustMetricActivity = activityName;
    }

    public String getCurAdjustMetricActivity() {
        return this.mAdjustMetricActivity;
    }

    public List<ActivityConfig> getCurActivityConfig() {
        List<ActivityConfig> curActivityConfigList = new ArrayList<>();
        for (String activityName : this.mResumedActivityList) {
            ActivityConfig activityConfig = this.mAppActivityConfig.get(activityName);
            if (activityConfig != null) {
                curActivityConfigList.add(activityConfig);
            }
        }
        return curActivityConfigList;
    }

    public ActivityConfig getActivityConfig(String activityName) {
        return this.mAppActivityConfig.get(activityName);
    }

    public void setCurAppConfig(AppConfig appConfig) {
        this.mAppConfig = appConfig;
    }

    public AppConfig getCurAppConfig() {
        return this.mAppConfig;
    }

    public boolean needModifyConfig(String activityName) {
        ActivityConfig activityConfig;
        if (activityName == null && this.mAppConfig != null) {
            return this.mAppConfig.hasModifyConfig;
        }
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            return activityConfig.enableConfig;
        }
        return false;
    }

    public boolean needModifyMetrics(String activityName) {
        ActivityConfig activityConfig;
        if (activityName == null && this.mAppConfig != null) {
            return this.mAppConfig.hasModifyMetrics;
        }
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            return activityConfig.enableMetrics;
        }
        return false;
    }

    public boolean needModifyMetricsWidth(String activityName) {
        ActivityConfig activityConfig;
        if (activityName == null && this.mAppConfig != null) {
            return this.mAppConfig.hasModifyMetricsWidth;
        }
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            return activityConfig.enableMetricsWidth;
        }
        return false;
    }

    public void updateStrategyForDebug() {
        final Activity activity;
        if (this.mCurrentActivity != null && (activity = this.mCurrentActivity.get()) != null) {
            activity.runOnUiThread(new Runnable() { // from class: vivo.app.adaptiveui.config.StrategyConfig$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StrategyConfig.lambda$updateStrategyForDebug$0(activity);
                }
            });
        }
    }

    static /* synthetic */ void lambda$updateStrategyForDebug$0(Activity activity) {
        View decorView;
        Window window = activity.getWindow();
        if (window != null && (decorView = window.peekDecorView()) != null && decorView.getViewRootImpl() != null) {
            decorView.getViewRootImpl().forceRelayout();
        }
    }

    public List<AdaptiveViewStrategy> getViewConfig(String activityName, String viewName) {
        ActivityConfig activityConfig;
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            return activityConfig.getViewConfig(viewName);
        }
        return null;
    }

    public void setCurrentActivity(Activity activity) {
        this.mCurrentActivity = new WeakReference<>(activity);
        updateStrategyForDebug();
    }

    public void debugConfigInfo(String pkgName, boolean init) {
        String type = init ? "init" : "callback";
        StringBuilder builder = new StringBuilder();
        builder.append("Strategy ").append(type).append("====================begin").append("\n");
        builder.append("[app=").append(pkgName).append(", ");
        builder.append("activitySize=").append(this.mAppActivityConfig.size()).append(NavigationBarInflaterView.SIZE_MOD_END).append("\n");
        for (Map.Entry<String, ActivityConfig> entry : this.mAppActivityConfig.entrySet()) {
            builder.append("[activity=").append(entry.getKey()).append(", ");
            builder.append("needModifyConfig=").append(entry.getValue().enableConfig).append(", ");
            builder.append("needModifyMetrics=").append(entry.getValue().enableMetrics).append(", ");
            builder.append("hasNightModeConfig=").append(entry.getValue().hasNightModeConfig).append(", ");
            builder.append("hasCarModeConfig=").append(entry.getValue().hasCarModeConfig).append(", ");
            builder.append("hasGeneralModeConfig=").append(entry.getValue().hasGeneralModeConfig).append(", ");
            builder.append("hasSplitScreenModeConfig=").append(entry.getValue().hasSplitScreenModeConfig).append(", ");
            builder.append("needModifyMetricsWidth=").append(entry.getValue().enableMetricsWidth).append(NavigationBarInflaterView.SIZE_MOD_END).append("\n");
        }
        builder.append("Strategy ").append(type).append("====================end");
        DebugConfig.debugConfig(builder.toString());
    }

    public void markCurrentView(View view, String id) {
        ActivityConfig activityConfig;
        String activityName = ViewHelper.getActivityName(view);
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            activityConfig.mExecutedStrategy.add(id);
        }
    }

    public void updateExecuteState(String pkgName, String activityName) {
        ActivityConfig activityConfig;
        if (this.mAppActivityConfig.containsKey(activityName) && (activityConfig = this.mAppActivityConfig.get(activityName)) != null) {
            List<String> notMatchedList = new ArrayList<>();
            for (Map.Entry<String, List<AdaptiveViewStrategy>> entry : activityConfig.mViewConfig.entrySet()) {
                String name = entry.getKey();
                if (!activityConfig.mExecutedStrategy.contains(name)) {
                    notMatchedList.add(name);
                }
            }
            if (!notMatchedList.isEmpty()) {
                ServiceHelper.updateExecuteState(notMatchedList, pkgName, activityName);
            }
        }
    }
}
