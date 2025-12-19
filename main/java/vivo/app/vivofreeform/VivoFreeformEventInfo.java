package vivo.app.vivofreeform;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class VivoFreeformEventInfo implements Parcelable {
    public static final Parcelable.Creator<VivoFreeformEventInfo> CREATOR = new Parcelable.Creator<VivoFreeformEventInfo>() { // from class: vivo.app.vivofreeform.VivoFreeformEventInfo.1
        @Override // android.os.Parcelable.Creator
        public VivoFreeformEventInfo createFromParcel(Parcel source) {
            return new VivoFreeformEventInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoFreeformEventInfo[] newArray(int size) {
            return new VivoFreeformEventInfo[size];
        }
    };
    public static final int EVENT_CLOSE = 1;
    public static final int EVENT_EXIT_ALL_PIP_TASKS = 13;
    public static final int EVENT_EXIT_ALL_TASKS = 10;
    public static final int EVENT_EXIT_INVISIBLE_TASKS = 12;
    public static final int EVENT_EXIT_VISIBLE_TASKS = 11;
    public static final int EVENT_FORCE_LAYOUT = 35;
    public static final int EVENT_GET_SYSTEM_DENSITY = 29;
    public static final int EVENT_GET_VIVO_FREEFORM_TASK_INFO = 26;
    public static final int EVENT_HIDE_IME_FOR_VIVO_FREEFORM = 31;
    public static final int EVENT_IME_ANIM_POSITIONING = 30;
    public static final int EVENT_INDICATOR_CLICK_VCODE = 17;
    public static final int EVENT_MAXIMIZE = 3;
    public static final int EVENT_MINIMIZE = 2;
    public static final int EVENT_MINIMIZE_BY_TASK_ID = 8;
    public static final int EVENT_MINIMIZE_BY_TASK_IDS = 9;
    public static final int EVENT_MINIMIZE_CURRENT_VISIBLE_TASK_BY_ID = 6;
    public static final int EVENT_MINIMIZE_CURRENT_VISIBLE_TASK_BY_PKG = 7;
    public static final int EVENT_MOVE_TO_SECOND_DISPLAY = 4;
    public static final int EVENT_MOVE_TO_SPLIT_SCREEN = 5;
    public static final int EVENT_NOTIFY_MINI_FREEFORM_CHANGE_STATUS = 19;
    public static final int EVENT_NOTIFY_TRANSITION_STATUS = 16;
    public static final int EVENT_PREPARE_MINIMIZE = 21;
    public static final int EVENT_REPORT_FFPM_OR_JANK = 15;
    public static final int EVENT_RESIZE_VIVO_FREEFORM_TASK = 25;
    public static final int EVENT_SET_SLIDE_PENDING_INFO = 27;
    public static final int EVENT_SHELL_TASK_POSITIONING = 22;
    public static final int EVENT_SHOW_FREEFORM_RESIZE_GUIDE = 18;
    public static final int EVENT_SHOW_RESIZE_GUIDE_WHEN_WATER_SLIDE_ANIM_END = 28;
    public static final int EVENT_TOGGLE_TO_VIVO_FREEFORM = 24;
    public static final int EVENT_UPDATE_MINIMIZE_TO_POINT = 20;
    public static final int EVENT_UPDATE_TASK_INFO = 23;
    public static final String KEY_DISPLAY_ID = "display_id";
    public static final String KEY_DRAG_RESIZE_ANIM_RUNNING = "drag_resize_anim_running";
    public static final String KEY_EXIT_TO_TOP = "exit_to_top";
    public static final String KEY_FREEFORM_CHANGE_OPERATION_TYPE = "freeform_change_operation_type";
    public static final String KEY_HIDE_IME_REASON = "hide_ime_reason";
    public static final String KEY_IME_ANIM_POSITIONING = "ime_anim_positioning";
    public static final String KEY_MINIMIZE_PKG = "minimize_pkg";
    public static final String KEY_MINIMIZE_TO_POINT_X = "minimize_point_x";
    public static final String KEY_MINIMIZE_TO_POINT_Y = "minimize_point_y";
    public static final String KEY_POSITIONING = "positioning";
    public static final String KEY_PRIMARY = "primary";
    public static final String KEY_STARTING_FREEFORM = "starting_freeform";
    public static final String KEY_SYSTEM_DENSITY = "system_density";
    public static final String KEY_TASK_BOUNDS = "task_bounds";
    public static final String KEY_TASK_DISPLAY_BOUNDS = "task_display_bounds";
    public static final String KEY_TASK_ID = "task_id";
    public static final String KEY_TASK_IDS = "task_ids";
    public static final String KEY_TASK_INFO = "vivofreeform_task_info";
    public static final String KEY_TASK_SCALE = "task_scale";
    public static final String KEY_TRAVERSE_TOP_TO_BOTTOM = "traverse_top_to_bottom";
    public static final String KEY_WAY = "way";
    public int mAction;
    public String mCallPkg;
    public Bundle mExtra;
    public IBinder mToken;

    public VivoFreeformEventInfo() {
        this.mExtra = new Bundle();
    }

    public VivoFreeformEventInfo(Parcel in) {
        this.mExtra = new Bundle();
        this.mAction = in.readInt();
        this.mCallPkg = in.readString();
        this.mExtra = in.readBundle();
        this.mToken = in.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mAction);
        dest.writeString(this.mCallPkg);
        dest.writeBundle(this.mExtra);
        dest.writeStrongBinder(this.mToken);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VivoFreeformEventInfo = { ");
        sb.append(" token = " + this.mToken);
        sb.append(" eventAction = " + this.mAction);
        sb.append(" callPkg = " + this.mCallPkg);
        sb.append(" extra = " + this.mExtra);
        sb.append("}");
        return sb.toString();
    }
}
