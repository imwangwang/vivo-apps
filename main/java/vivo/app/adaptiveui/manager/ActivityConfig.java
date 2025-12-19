package vivo.app.adaptiveui.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public class ActivityConfig implements Parcelable {
    public static final Parcelable.Creator<ActivityConfig> CREATOR = new Parcelable.Creator<ActivityConfig>() { // from class: vivo.app.adaptiveui.manager.ActivityConfig.1
        @Override // android.os.Parcelable.Creator
        public ActivityConfig createFromParcel(Parcel in) {
            return new ActivityConfig(in);
        }

        @Override // android.os.Parcelable.Creator
        public ActivityConfig[] newArray(int size) {
            return new ActivityConfig[size];
        }
    };
    public boolean enableConfig;
    public boolean enableMetrics;
    public boolean enableMetricsWidth;
    public boolean hasAdaptiveConfig;
    public boolean hasCarModeConfig;
    public boolean hasGeneralModeConfig;
    public boolean hasNightModeConfig;
    public boolean hasSplitScreenModeConfig;
    public Map<String, String> mCustomActivityInfoMap;
    public Map<String, HashMap<View, String>> mCustomViewInfoMapByKey;
    public Map<View, Map<String, String>> mCustomViewInfoMapByView;
    public Set<String> mExecutedStrategy;
    public List<String> mUnExecutedViewList;
    public Map<String, List<AdaptiveViewStrategy>> mViewConfig;

    public ActivityConfig() {
        this.mViewConfig = new ArrayMap();
        this.mExecutedStrategy = new HashSet();
        this.mUnExecutedViewList = new ArrayList();
        this.mCustomActivityInfoMap = new HashMap();
        this.mCustomViewInfoMapByView = new HashMap();
        this.mCustomViewInfoMapByKey = new HashMap();
    }

    public ActivityConfig(boolean hasAdaptiveConfig, boolean hasNightModeConfig, boolean hasCarModeConfig, boolean hasGeneralModeConfig, boolean enableConfig, boolean enableMetrics, boolean enableMetricsWidth, ArrayMap<String, List<AdaptiveViewStrategy>> viewConfigMap) {
        this.mViewConfig = new ArrayMap();
        this.mExecutedStrategy = new HashSet();
        this.mUnExecutedViewList = new ArrayList();
        this.mCustomActivityInfoMap = new HashMap();
        this.mCustomViewInfoMapByView = new HashMap();
        this.mCustomViewInfoMapByKey = new HashMap();
        this.hasAdaptiveConfig = hasAdaptiveConfig;
        this.hasNightModeConfig = hasNightModeConfig;
        this.hasCarModeConfig = hasCarModeConfig;
        this.hasGeneralModeConfig = hasGeneralModeConfig;
        this.enableConfig = enableConfig;
        this.enableMetrics = enableMetrics;
        this.enableMetricsWidth = enableMetricsWidth;
        this.mViewConfig = viewConfigMap;
    }

    protected ActivityConfig(Parcel in) {
        this.mViewConfig = new ArrayMap();
        this.mExecutedStrategy = new HashSet();
        this.mUnExecutedViewList = new ArrayList();
        this.mCustomActivityInfoMap = new HashMap();
        this.mCustomViewInfoMapByView = new HashMap();
        this.mCustomViewInfoMapByKey = new HashMap();
        this.hasAdaptiveConfig = in.readBoolean();
        this.hasNightModeConfig = in.readBoolean();
        this.hasCarModeConfig = in.readBoolean();
        this.hasGeneralModeConfig = in.readBoolean();
        this.enableConfig = in.readBoolean();
        this.enableMetrics = in.readBoolean();
        this.enableMetricsWidth = in.readBoolean();
        this.hasSplitScreenModeConfig = in.readBoolean();
        int mapSize = in.readInt();
        this.mViewConfig = new ArrayMap();
        for (int i = 0; i < mapSize; i++) {
            String key = in.readString();
            List<AdaptiveViewStrategy> value = in.createTypedArrayList(AdaptiveViewStrategy.CREATOR);
            this.mViewConfig.put(key, value);
        }
        int customMapSize = in.readInt();
        if (customMapSize > 0) {
            for (int i2 = 0; i2 < customMapSize; i2++) {
                String key2 = in.readString();
                String value2 = in.readString();
                this.mCustomActivityInfoMap.put(key2, value2);
            }
        }
    }

    public List<AdaptiveViewStrategy> getViewConfig(String name) {
        if (this.mViewConfig.containsKey(name)) {
            return this.mViewConfig.get(name);
        }
        return null;
    }

    public void addUnExecutedViewList(List<String> unExecutedViewList) {
        this.mUnExecutedViewList.addAll(this.mUnExecutedViewList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.hasAdaptiveConfig);
        dest.writeBoolean(this.hasNightModeConfig);
        dest.writeBoolean(this.hasCarModeConfig);
        dest.writeBoolean(this.hasGeneralModeConfig);
        dest.writeBoolean(this.enableConfig);
        dest.writeBoolean(this.enableMetrics);
        dest.writeBoolean(this.enableMetricsWidth);
        dest.writeBoolean(this.hasSplitScreenModeConfig);
        dest.writeInt(this.mViewConfig.size());
        for (Map.Entry<String, List<AdaptiveViewStrategy>> entry : this.mViewConfig.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeTypedList(entry.getValue());
        }
        dest.writeInt(this.mCustomActivityInfoMap.size());
        for (Map.Entry<String, String> entry2 : this.mCustomActivityInfoMap.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
    }

    public Map<View, Map<String, String>> getCustomViewInfoMap() {
        return this.mCustomViewInfoMapByView;
    }

    public void addCustomInfoByView(View view, Map<String, String> viewInfoMap) {
        if (!this.mCustomViewInfoMapByView.containsKey(view)) {
            this.mCustomViewInfoMapByView.put(view, viewInfoMap);
        } else {
            Map<String, String> infoMap = this.mCustomViewInfoMapByView.get(view);
            infoMap.putAll(viewInfoMap);
        }
    }

    public void addCustomKeyInfoByKey(String key, HashMap<View, String> viewInfoKeyMap) {
        if (!this.mCustomViewInfoMapByKey.containsKey(key)) {
            this.mCustomViewInfoMapByKey.put(key, viewInfoKeyMap);
        } else {
            Map<View, String> infoMap = this.mCustomViewInfoMapByKey.get(key);
            infoMap.putAll(viewInfoKeyMap);
        }
    }

    public void clearCustomViewInfoMap() {
        this.mCustomViewInfoMapByView.clear();
        this.mCustomViewInfoMapByKey.clear();
    }
}
