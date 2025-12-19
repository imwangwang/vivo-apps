package android.window;

import android.os.FtBuild;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemProperties;
import android.text.Spanned;
import android.view.WindowManager;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import vivo.app.vivofreeform.VivoFreeformTaskInfo;

/* loaded from: classes4.dex */
public final class WindowAnimBoostManager {
    public static final String QOS_TAG_TRANSITION_ANIM_OPT = "is_ani_optimized";
    public static final String QOS_TAG_TRANSITION_ANIM_OPT_EXCEPTION = "is_exception";
    public static final List<String> ROUTER_ACTIVITY_COMPONENT;
    public static final List<String> SYSTEM_LAUNCHER_ENTRY;
    private static final String TAG = "WindowAnimBoostManager";
    public static final int TRANSITION_STARTING_SURFACE_INFO_DEPRECATED_DURATION = 259200;
    public static final boolean TRANSITION_STARTING_SURFACE_ENABLE = SystemProperties.getBoolean("debug.animboost.shellstartingsurface.enable", !FtBuild.isOverSeas());
    public static final int TRANSITION_STARTING_SURFACE_THRESHOLD = SystemProperties.getInt("debug.animboost.shellstartingsurface.threshold", 0);
    public static final int TRANSITION_STARTING_SURFACE_DISMISS_THRESHOLD = SystemProperties.getInt("debug.animboost.shellstartingsurface.timeout", 2500);
    public static final int TRANSITION_STARTING_SURFACE_DISMISS_DURATION = SystemProperties.getInt("debug.animboost.shellstartingsurface.dissmiss", 120);
    public static final int TRANSITION_STARTING_SURFACE_ANIM_DURATION = SystemProperties.getInt("debug.animboost.shellstartingsurface.defaultanimationduration", 250);
    public static final boolean TRANSITION_STARTING_SURFACE_STRICT_POLICY = SystemProperties.getBoolean("debug.animboost.shellstartingsurface.strictpolicy", true);
    public static final List<String> ROUTER_ACTIVITY_PATTERN = new ArrayList();

    public enum AnimBoostStrategy {
        ADAPTIVE,
        IMMEDIATELY,
        WAIT_CREATED
    }

    public enum ChangingType {
        CHANGING_ACTIVITY,
        CHANGING_TASKFRAGMENT,
        CHANGING_TASK
    }

    public enum StartingSurfaceMode {
        PRE_COLOR,
        ADAPTIVE,
        NIGHT_MODE,
        ALWAYS_LIGHT,
        ALWAYS_DARK
    }

    static {
        ROUTER_ACTIVITY_PATTERN.add("entry");
        ROUTER_ACTIVITY_PATTERN.add(VivoFreeformTaskInfo.FREEFORM_ENTRANCE_SHARE);
        ROUTER_ACTIVITY_PATTERN.add("login");
        ROUTER_ACTIVITY_PATTERN.add("retransmit");
        ROUTER_ACTIVITY_PATTERN.add("jump");
        ROUTER_ACTIVITY_PATTERN.add("router");
        ROUTER_ACTIVITY_PATTERN.add("confirm");
        ROUTER_ACTIVITY_PATTERN.add("transit");
        ROUTER_ACTIVITY_PATTERN.add("splash");
        ROUTER_ACTIVITY_PATTERN.add("bridge");
        ROUTER_ACTIVITY_PATTERN.add("link");
        ROUTER_ACTIVITY_COMPONENT = new ArrayList();
        ROUTER_ACTIVITY_COMPONENT.add("com.tencent.connect.common.AssistActivity");
        SYSTEM_LAUNCHER_ENTRY = new ArrayList();
        SYSTEM_LAUNCHER_ENTRY.add("com.vivo.globalsearch");
        SYSTEM_LAUNCHER_ENTRY.add("com.bbk.launcher2");
        SYSTEM_LAUNCHER_ENTRY.add("com.vivo.hiboard");
    }

    public static final class StartingSurfaceColor {
        private int mOriginColor;
        public static final StartingSurfaceColor LIGHT_COLOR = new StartingSurfaceColor(-1);
        public static final StartingSurfaceColor DARK_COLOR = new StartingSurfaceColor(-16777216);
        public static final StartingSurfaceColor UNKNOWN_COLOR = new StartingSurfaceColor(0);

        public enum ColorMode {
            UNKNOWN,
            LIGHT,
            DARK
        }

        public StartingSurfaceColor(int originColor) {
            this.mOriginColor = 0;
            this.mOriginColor = originColor;
        }

        public void reset() {
            this.mOriginColor = 0;
        }

        public int getOriginColor() {
            return this.mOriginColor;
        }

        public void setOriginColor(int originColor) {
            this.mOriginColor = originColor;
        }

        public ColorMode getColorMode() {
            int r = (this.mOriginColor & Spanned.SPAN_PRIORITY) >> 16;
            int g = (this.mOriginColor & 65280) >> 8;
            int b = this.mOriginColor & 255;
            int gray = (int) ((r * 0.299d) + (g * 0.587d) + (b * 0.114d));
            if (this.mOriginColor == 0) {
                return ColorMode.UNKNOWN;
            }
            if ((gray & 255) > 128) {
                return ColorMode.LIGHT;
            }
            return ColorMode.DARK;
        }

        public int getFinalColor() {
            switch (getColorMode()) {
            }
            return 0;
        }
    }

    public static boolean isOpenTransition(int type) {
        return type == 1 || type == 3;
    }

    public static boolean isCloseTransition(int type) {
        return type == 2 || type == 4;
    }

    public static final class AnimBoostConfig {
        public final String packagesName;
        public final List<String> forbiddenActivities = new ArrayList();
        public final Map<String, StartingSurfaceMode> activityStartingSurfaceMode = new LinkedHashMap();
        public final Map<String, AnimBoostStrategy> activityStartingStrategy = new LinkedHashMap();

        public AnimBoostConfig(String packageName, List<String> activities, Map<String, StartingSurfaceMode> modes, Map<String, AnimBoostStrategy> strategy) {
            this.packagesName = packageName;
            this.forbiddenActivities.addAll(activities);
            this.activityStartingSurfaceMode.putAll(modes);
            this.activityStartingStrategy.putAll(strategy);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AnimBoostConfig:");
            sb.append(" packagesName:").append(this.packagesName);
            sb.append(" forbiddenActivities:").append(this.forbiddenActivities);
            sb.append(" activityStartingSurfaceMode").append(this.activityStartingSurfaceMode);
            sb.append(" activityStartingStrategy").append(this.activityStartingStrategy);
            return sb.toString();
        }
    }

    public static final class StartingSurfaceInfo {
        public int animation;
        public boolean autoNightMode;
        public long captureTime;
        public boolean nightMode;
        public String version;
        public StartingSurfaceColor mainColor = new StartingSurfaceColor(0);
        public StartingSurfaceColor.ColorMode formActivityColorMode = StartingSurfaceColor.ColorMode.UNKNOWN;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("StartingSurfaceInfo:");
            sb.append(" mainColor:0x").append(Integer.toHexString(this.mainColor.getOriginColor()));
            sb.append(" animation:0x").append(this.animation);
            sb.append(" nightMode:").append(this.nightMode);
            sb.append(" autoNightMode:").append(this.autoNightMode);
            sb.append(" version:").append(this.version);
            return sb.toString();
        }
    }

    public static final class WindowAnimBoostInfo implements Parcelable {
        public static final Parcelable.Creator<WindowAnimBoostInfo> CREATOR = new Parcelable.Creator<WindowAnimBoostInfo>() { // from class: android.window.WindowAnimBoostManager.WindowAnimBoostInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WindowAnimBoostInfo createFromParcel(Parcel source) {
                return new WindowAnimBoostInfo(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WindowAnimBoostInfo[] newArray(int size) {
                return new WindowAnimBoostInfo[size];
            }
        };
        public boolean activityCreated;
        public WindowManager.LayoutParams activityCreatedAttr;
        public StartingSurfaceColor mainColor;
        public boolean needResolveMainColor;
        public boolean nightMode;
        public String packageName;
        public int theme;
        public boolean timeOut;
        public boolean translucent;
        public int userId;

        public WindowAnimBoostInfo() {
            this.mainColor = new StartingSurfaceColor(0);
            this.needResolveMainColor = false;
        }

        public void cleanUp() {
            this.activityCreated = false;
            this.activityCreatedAttr = null;
            this.timeOut = false;
        }

        public void coverFrom(WindowAnimBoostInfo in) {
            if (in == null) {
                return;
            }
            cleanUp();
            this.nightMode = in.nightMode;
            if (in.activityCreatedAttr != null) {
                this.activityCreatedAttr = new WindowManager.LayoutParams();
                this.activityCreatedAttr.copyFrom(in.activityCreatedAttr);
            } else {
                VLog.e(WindowAnimBoostManager.TAG, "in.activityCreatedAttr is null can not copy!");
            }
            this.activityCreated = in.activityCreated;
            this.mainColor = in.mainColor;
            this.timeOut = in.timeOut;
            this.translucent = in.translucent;
        }

        private WindowAnimBoostInfo(Parcel source) {
            this.mainColor = new StartingSurfaceColor(0);
            this.needResolveMainColor = false;
            readFromParcel(source);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.theme);
            dest.writeString(this.packageName);
            dest.writeInt(this.userId);
            dest.writeBoolean(this.nightMode);
            dest.writeInt(this.mainColor.getOriginColor());
            dest.writeBoolean(this.activityCreated);
            dest.writeTypedObject(this.activityCreatedAttr, flags);
            dest.writeBoolean(this.timeOut);
            dest.writeBoolean(this.translucent);
        }

        void readFromParcel(Parcel source) {
            this.theme = source.readInt();
            this.packageName = source.readString();
            this.userId = source.readInt();
            this.nightMode = source.readBoolean();
            this.mainColor.setOriginColor(source.readInt());
            this.activityCreated = source.readBoolean();
            this.activityCreatedAttr = (WindowManager.LayoutParams) source.readTypedObject(WindowManager.LayoutParams.CREATOR);
            this.timeOut = source.readBoolean();
            this.translucent = source.readBoolean();
        }

        public String toString() {
            return "WindowAnimBoostInfo{theme = " + this.theme + ", packageName: " + this.packageName + ", userId: " + this.userId + ", nightMode: " + this.nightMode + ", backgroundColor: #0x" + Integer.toHexString(this.mainColor.getOriginColor()) + ", activityCreated: " + this.activityCreated + ", timeOut: " + this.timeOut + ", activityCreatedAttr: " + (this.activityCreatedAttr == null ? "null" : "{animation=" + this.activityCreatedAttr.windowAnimations + ", nightMode=" + this.activityCreatedAttr.nightMode + "}") + ", translucent: " + this.translucent + "}";
        }
    }
}
