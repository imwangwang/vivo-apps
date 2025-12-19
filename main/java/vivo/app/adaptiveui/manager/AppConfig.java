package vivo.app.adaptiveui.manager;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class AppConfig implements Parcelable {
    public static final Parcelable.Creator<AppConfig> CREATOR = new Parcelable.Creator<AppConfig>() { // from class: vivo.app.adaptiveui.manager.AppConfig.1
        @Override // android.os.Parcelable.Creator
        public AppConfig createFromParcel(Parcel in) {
            return new AppConfig(in);
        }

        @Override // android.os.Parcelable.Creator
        public AppConfig[] newArray(int size) {
            return new AppConfig[size];
        }
    };
    public final HashMap<String, ActivityConfig> appActivityConfig;
    public boolean defaultDisable;
    public float density;
    public boolean hasAdaptiveConfig;
    public boolean hasCarModeConfig;
    public boolean hasGeneralModeConfig;
    public boolean hasModifyConfig;
    public boolean hasModifyMetrics;
    public boolean hasModifyMetricsWidth;
    public boolean hasNightModeConfig;
    public boolean hasSplitScreenModeConfig;
    public boolean hasViewAdaptiveStrategy;
    public boolean hasWebViewConfig;
    public boolean isAdaptiveVersionEnabled;
    public boolean isAppAdaptiveEnabled;
    public boolean isAppCrashed;
    public boolean isAppWebViewEnabled;
    public boolean isWebViewVersionEnabled;
    public Map<String, String> mCustomAppInfoMap;
    public String maxVersionName;
    public String maxWebVersionName;
    public String minVersionName;
    public String minWebVersionName;
    public int screenWidthDp;
    public int widthPixel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.isAppAdaptiveEnabled);
        dest.writeBoolean(this.isAppWebViewEnabled);
        dest.writeBoolean(this.hasViewAdaptiveStrategy);
        dest.writeBoolean(this.hasModifyConfig);
        dest.writeBoolean(this.hasModifyMetrics);
        dest.writeBoolean(this.hasModifyMetricsWidth);
        dest.writeBoolean(this.hasNightModeConfig);
        dest.writeBoolean(this.isAppCrashed);
        dest.writeBoolean(this.hasCarModeConfig);
        dest.writeBoolean(this.hasGeneralModeConfig);
        dest.writeBoolean(this.hasSplitScreenModeConfig);
        dest.writeInt(this.mCustomAppInfoMap.size());
        for (Map.Entry<String, String> entry : this.mCustomAppInfoMap.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public AppConfig() {
        this.appActivityConfig = new HashMap<>();
        this.minVersionName = null;
        this.maxVersionName = null;
        this.minWebVersionName = null;
        this.maxWebVersionName = null;
        this.widthPixel = -1;
        this.screenWidthDp = -1;
        this.density = -1.0f;
        this.hasModifyMetrics = false;
        this.hasModifyConfig = false;
        this.hasModifyMetricsWidth = false;
        this.isAppAdaptiveEnabled = false;
        this.isAppWebViewEnabled = false;
        this.hasAdaptiveConfig = false;
        this.hasWebViewConfig = false;
        this.isAdaptiveVersionEnabled = true;
        this.isWebViewVersionEnabled = true;
        this.hasViewAdaptiveStrategy = false;
        this.hasNightModeConfig = false;
        this.hasCarModeConfig = false;
        this.hasGeneralModeConfig = false;
        this.defaultDisable = false;
        this.isAppCrashed = false;
        this.hasSplitScreenModeConfig = false;
        this.mCustomAppInfoMap = new ArrayMap();
    }

    protected AppConfig(Parcel in) {
        this.appActivityConfig = new HashMap<>();
        this.minVersionName = null;
        this.maxVersionName = null;
        this.minWebVersionName = null;
        this.maxWebVersionName = null;
        this.widthPixel = -1;
        this.screenWidthDp = -1;
        this.density = -1.0f;
        this.hasModifyMetrics = false;
        this.hasModifyConfig = false;
        this.hasModifyMetricsWidth = false;
        this.isAppAdaptiveEnabled = false;
        this.isAppWebViewEnabled = false;
        this.hasAdaptiveConfig = false;
        this.hasWebViewConfig = false;
        this.isAdaptiveVersionEnabled = true;
        this.isWebViewVersionEnabled = true;
        this.hasViewAdaptiveStrategy = false;
        this.hasNightModeConfig = false;
        this.hasCarModeConfig = false;
        this.hasGeneralModeConfig = false;
        this.defaultDisable = false;
        this.isAppCrashed = false;
        this.hasSplitScreenModeConfig = false;
        this.mCustomAppInfoMap = new ArrayMap();
        this.isAppAdaptiveEnabled = in.readBoolean();
        this.isAppWebViewEnabled = in.readBoolean();
        this.hasViewAdaptiveStrategy = in.readBoolean();
        this.hasModifyConfig = in.readBoolean();
        this.hasModifyMetrics = in.readBoolean();
        this.hasModifyMetricsWidth = in.readBoolean();
        this.hasNightModeConfig = in.readBoolean();
        this.isAppCrashed = in.readBoolean();
        this.hasCarModeConfig = in.readBoolean();
        this.hasGeneralModeConfig = in.readBoolean();
        this.hasSplitScreenModeConfig = in.readBoolean();
        int mapSize = in.readInt();
        if (mapSize > 0) {
            for (int i = 0; i < mapSize; i++) {
                String key = in.readString();
                String value = in.readString();
                this.mCustomAppInfoMap.put(key, value);
            }
        }
    }

    public String toString() {
        return "[ initAppConfig,pkgName:" + AdaptiveUiManager.getInstance().getPkgName() + ",adaptiveEnabled=" + this.isAppAdaptiveEnabled + ",webViewEnabled=" + this.isAppWebViewEnabled + ",hasModifyConfig=" + this.hasModifyConfig + ",hasModifyMetrics=" + this.hasModifyMetrics + ",hasModifyMetricWidth=" + this.hasModifyMetricsWidth + ",nightModeConfig=" + this.hasNightModeConfig + ",crashed=" + this.isAppCrashed + ",hasCarModeConfig=" + this.hasCarModeConfig + ",hasGeneralModeConfig=" + this.hasGeneralModeConfig + ",hasSplitScreenModeConfig=" + this.hasSplitScreenModeConfig + NavigationBarInflaterView.SIZE_MOD_END;
    }
}
