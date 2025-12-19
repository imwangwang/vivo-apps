package vivo.app.vivofreeform;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class VivoFreeformTaskInfo implements Parcelable {
    public static final int ACTION_FIRST_UNDEFINE = 100;
    public static final int ACTION_RESIZE_BORDER_DISMISS = 103;
    public static final int ACTION_RESIZE_BORDER_DISMISS_NO_ANIM = 104;
    public static final int ACTION_RESIZE_BORDER_SHOW = 101;
    public static final int ACTION_RESIZE_BORDER_SHOW_LIMITED = 105;
    public static final int ACTION_RESIZE_BORDER_SHOW_NIGHT_MODE = 106;
    public static final int ACTION_RESIZE_BORDER_SHOW_NO_ANIM = 102;
    public static final int ACTION_RESIZE_GUIDE_DISMISS = 143;
    public static final int ACTION_RESIZE_GUIDE_SHOW_CORNER = 141;
    public static final int ACTION_RESIZE_GUIDE_SHOW_SIDE = 142;
    public static final int ACTION_WINDOW_GUIDE_MAX_TIPS_SHOW = 121;
    public static final int ACTION_WINDOW_GUIDE_MINI_TIPS_SHOW = 123;
    public static final int ACTION_WINDOW_GUIDE_REGULAR_TIPS_SHOW = 122;
    public static final int ACTION_WINDOW_GUIDE_TIPS_HIDE = 124;
    public static final int ACTION_WINDOW_GUIDE_TIPS_HIDE_NO_ANIM = 125;
    public static final Parcelable.Creator<VivoFreeformTaskInfo> CREATOR = new Parcelable.Creator<VivoFreeformTaskInfo>() { // from class: vivo.app.vivofreeform.VivoFreeformTaskInfo.1
        @Override // android.os.Parcelable.Creator
        public VivoFreeformTaskInfo createFromParcel(Parcel source) {
            return new VivoFreeformTaskInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoFreeformTaskInfo[] newArray(int size) {
            return new VivoFreeformTaskInfo[size];
        }
    };
    public static final int EVENT_FREEFORM_DISMISS_RESIZE_GUIDE = 4;
    public static final int EVENT_FREEFORM_REPORT_FFPM_OR_JANK = 2;
    public static final int EVENT_FREEFORM_SHOW_RESIZE_GUIDE = 3;
    public static final int EVENT_FREEFORM_VISIBLE = 1;
    public static final int EVENT_VIVO_FREEFORM_UPDATE_GUIDE = 5;
    public static final String FREEFORM_ENTRANCE_APP_INSIDE_LANDSCAPE = "app_inside_landscape";
    public static final String FREEFORM_ENTRANCE_APP_INSIDE_PORTRAIT = "app_inside_portrait";
    public static final String FREEFORM_ENTRANCE_APP_THIRD_CALLING = "thirdCalling";
    public static final String FREEFORM_ENTRANCE_GAME_SIDE_BAR = "game_side_bar";
    public static final String FREEFORM_ENTRANCE_MINIMIZE_THUMBNAIL = "minimizeThumbnail";
    public static final String FREEFORM_ENTRANCE_MINIMIZE_VIEW = "minimizeView";
    public static final String FREEFORM_ENTRANCE_NOTIFICATION_PULL_DOWN = "notification_pull_down";
    public static final String FREEFORM_ENTRANCE_RECENT_TASK_GESTURE = "recent_task_gesture";
    public static final String FREEFORM_ENTRANCE_SHARE = "share";
    public static final String FREEFORM_ENTRANCE_SPLIT_TO_FREEFORM = "split_screen_switch_small_window";
    public static final String FREEFORM_ENTRANCE_WAY_FROM_RECENT_TASK = "recent_task";
    public static final String KEY_DESIRED_FREEFORM_DISPLAY_BOUND = "desired_freeform_display_bound";
    public static final String KEY_DESIRED_FREEFORM_REAL_BOUND = "desired_freeform_real_bound";
    public static final String KEY_DESIRED_FREEFORM_SCALE = "desired_freeform_scale";
    public static final String KEY_DESIRED_MERGE_TRANSITION = "desired_merge_transition";
    public static final String KEY_ENTRANCE_WAY_OF_START_FREEFORM_BUNDLE = "entrance_way";
    public static final String KEY_LAST_FREEFORM_DISPLAY_BOUND = "last_freeform_display_bound";
    public static final String KEY_LAST_FREEFORM_SCALE = "last_freeform_scale";
    public static final String KEY_RESIZE_BORDER_ACTION = "resize_border_action";
    public static final String KEY_RESIZE_GUIDE_ACTION = "resize_guide_action";
    public static final String KEY_STATE_FREEFORM_IN_ROTATION = "freeform_in_rotation";
    public static final String KEY_STATE_FREEFORM_IS_EXITING = "freeform_exiting";
    public static final String KEY_STATE_FREEFORM_SCALE = "freeform_scale";
    public static final String KEY_STATE_IN_LAND_MODE = "in_land_mode";
    public static final String KEY_STATE_IN_MINI_MODE = "in_mini_mode";
    public static final String KEY_STATE_IN_VIVO_FREEFORM = "in_vivo_freeform_mode";
    public static final String KEY_STATE_IS_VIVO_STATE = "is_vivo_freeform_state";
    public static final String KEY_STATE_LAST_SCALE = "last_scale";
    public static final String KEY_STATE_MINIMIZE_ANIM_INFO = "minimize_anim_info";
    public static final String KEY_STATE_MINI_CHANGE_ANIM_OP_TYPE = "mini_change_amin_op_type";
    public static final String KEY_STATE_NINI_CHANGE_END_BOUNDS = "mini_change_end_bounds";
    public static final String KEY_STATE_NINI_CHANGE_START_BOUNDS = "mini_change_start_bounds";
    public static final String KEY_STATE_SPECIAL_FREEFORM_MODE = "special_freeform_mode";
    public static final String KEY_STATE_START_CHANGE_BOUNDS = "start_change_bounds";
    public static final String KEY_STATE_START_WAY = "start_way";
    public static final String KEY_STATE_TASK_APPEARED_SENT = "task_appeared_sent";
    public static final String KEY_WINDOW_GUIDE_ACTION = "window_guide_action";
    public float freeformScale;
    public String mAffinity;
    public String mComponentName;
    public Rect mDisplayBounds;
    public Bundle mExtra;
    public Bundle mFreeformShellState;
    public String mPkg;
    public int mTaskId;
    public int mUserId;

    public VivoFreeformTaskInfo() {
        this.freeformScale = 1.0f;
        this.mDisplayBounds = new Rect();
        this.mFreeformShellState = new Bundle();
        this.mExtra = new Bundle();
    }

    public VivoFreeformTaskInfo(Parcel in) {
        this.freeformScale = 1.0f;
        this.mDisplayBounds = new Rect();
        this.mFreeformShellState = new Bundle();
        this.mExtra = new Bundle();
        this.mPkg = in.readString();
        this.mComponentName = in.readString();
        this.mTaskId = in.readInt();
        this.mUserId = in.readInt();
        this.mAffinity = in.readString();
        this.mExtra = in.readBundle();
        this.freeformScale = in.readFloat();
        this.mDisplayBounds = (Rect) in.readTypedObject(Rect.CREATOR);
        this.mFreeformShellState = in.readBundle();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mPkg);
        dest.writeString(this.mComponentName);
        dest.writeInt(this.mTaskId);
        dest.writeInt(this.mUserId);
        dest.writeString(this.mAffinity);
        dest.writeBundle(this.mExtra);
        dest.writeFloat(this.freeformScale);
        dest.writeTypedObject(this.mDisplayBounds, flags);
        dest.writeBundle(this.mFreeformShellState);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VivoFreeformTaskInfo = { ");
        sb.append(" pkg = " + this.mPkg);
        sb.append(" componentName = " + this.mComponentName);
        sb.append(" taskId = " + this.mTaskId);
        sb.append(" userId = " + this.mUserId);
        sb.append(" extra = " + this.mExtra);
        sb.append(" freeformScale = " + this.freeformScale);
        sb.append(" mDisplayBounds = " + this.mDisplayBounds);
        sb.append("}");
        return sb.toString();
    }

    public static boolean fromInsideSlide(String entrance) {
        return FREEFORM_ENTRANCE_APP_INSIDE_LANDSCAPE.equals(entrance) || FREEFORM_ENTRANCE_APP_INSIDE_PORTRAIT.equals(entrance);
    }

    public static boolean fromThirdCalling(String entrance) {
        return FREEFORM_ENTRANCE_APP_THIRD_CALLING.equals(entrance);
    }
}
