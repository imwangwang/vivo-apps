package com.vivo.smartmultiwindow;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.window.RemoteTransition;
import android.window.WindowContainerToken;

/* loaded from: classes5.dex */
public class VivoSplitRequest {
    private static final String KEY_CALLER = "splitscreen.caller";
    public static final String KEY_EXIT_POSITION = "splitscreen.exitPosition";
    public static final String KEY_EXIT_TASK_ID = "splitscreen.exitTaskId";
    public static final String KEY_EXIT_TASK_TOKEN = "splitscreen.exitTaskToken";
    public static final String KEY_EXTRA = "splitscreen.extraData";
    private static final String KEY_HOVER_TASK_INFO = "splitscreen.hovertaskinfo";
    private static final String KEY_INSTANCE_ID = "splitscreen.instanceId";
    private static final String KEY_INTENT_1 = "splitscreen.intent1";
    private static final String KEY_INTENT_2 = "splitscreen.intent2";
    private static final String KEY_OPTIONS_1 = "splitscreen.opts1";
    private static final String KEY_OPTIONS_2 = "splitscreen.opts2";
    private static final String KEY_ORIENTATION = "splitscreen.orientation";
    private static final String KEY_PACKAGE_NAME_1 = "splitscreen.packageName1";
    private static final String KEY_PACKAGE_NAME_2 = "splitscreen.packageName2";
    private static final String KEY_PENDING_INTENT_1 = "splitscreen.pendingIntent1";
    private static final String KEY_PENDING_INTENT_2 = "splitscreen.pendingIntent2";
    private static final String KEY_REASON = "splitscreen.reason";
    private static final String KEY_REMOTE_TRANSITION = "splitscreen.remote";
    public static final String KEY_REQUEST_CODE = "splitscreen.request";
    private static final String KEY_REQUEST_WAY = "splitscreen.enterWay";
    private static final String KEY_SPLIT_POSITION = "splitscreen.position";
    private static final String KEY_SPLIT_RATIO = "splitscreen.ratio";
    public static final String KEY_SWAP_TASK_BOUNDS = "splitscreen.updateBounds";
    private static final String KEY_TASK_ID_1 = "splitscreen.taskId1";
    private static final String KEY_TASK_ID_2 = "splitscreen.taskId2";
    private static final String KEY_TASK_INFO_1 = "splitscreen.taskInfo1";
    private static final String KEY_TASK_INFO_2 = "splitscreen.taskInfo2";
    private static final String KEY_USER_1 = "splitscreen.user1";
    private static final String KEY_USER_2 = "splitscreen.user2";
    public static final int SPLIT_FOCUSED = 3;
    public static final int SPLIT_NO_FOCUSED = 4;
    public static final int SPLIT_POSITION_BOTTOM_OR_RIGHT = 1;
    public static final int SPLIT_POSITION_FULLSCREEN = 2;
    public static final int SPLIT_POSITION_TOP_OR_LEFT = 0;
    public static final int SPLIT_POSITION_UNDEFINED = -1;
    public static final int SPLIT_REQUEST_ENTER = 1;
    public static final int SPLIT_REQUEST_ENTER_APP_MENU = 50;
    public static final int SPLIT_REQUEST_ENTER_WAY_APP_PAIR_INTENTS = 20;
    public static final int SPLIT_REQUEST_ENTER_WAY_APP_PAIR_SHORTCUT = 5;
    public static final int SPLIT_REQUEST_ENTER_WAY_APP_TOP_BAR = 9;
    public static final int SPLIT_REQUEST_ENTER_WAY_BLEND = 14;
    public static final int SPLIT_REQUEST_ENTER_WAY_DOCK_BAR = 2;
    public static final int SPLIT_REQUEST_ENTER_WAY_DRAG_APP_ICON = 7;
    public static final int SPLIT_REQUEST_ENTER_WAY_DRAG_FREEFORM = 8;
    public static final int SPLIT_REQUEST_ENTER_WAY_FLOAT_BALL = 17;
    public static final int SPLIT_REQUEST_ENTER_WAY_FREEFORM_TOP_BAR = 16;
    public static final int SPLIT_REQUEST_ENTER_WAY_HOVER = 30;
    public static final int SPLIT_REQUEST_ENTER_WAY_KEYBOARD = 13;
    public static final int SPLIT_REQUEST_ENTER_WAY_MESSAGE = 6;
    public static final int SPLIT_REQUEST_ENTER_WAY_RECENTS = 3;
    public static final int SPLIT_REQUEST_ENTER_WAY_RECENTS_GESTURE = 11;
    public static final int SPLIT_REQUEST_ENTER_WAY_RECENTS_TASKS = 15;
    public static final int SPLIT_REQUEST_ENTER_WAY_TASK_BAR = 10;
    public static final int SPLIT_REQUEST_ENTER_WAY_THREE_FINGER = 1;
    public static final int SPLIT_REQUEST_ENTER_WAY_UPSLIDE = 4;
    public static final int SPLIT_REQUEST_ENTER_WAY_WPS = 12;
    public static final int SPLIT_REQUEST_EXIT = 2;
    public static final int SPLIT_REQUEST_EXIT_MINI_LAUNCHER_EXIT = 1;
    public static final int SPLIT_REQUEST_EXIT_WAY_APP_TOP_BAR = 8;
    public static final int SPLIT_REQUEST_EXIT_WAY_BLEND = 10;
    public static final int SPLIT_REQUEST_EXIT_WAY_DRAG_DIVIDER = 3;
    public static final int SPLIT_REQUEST_EXIT_WAY_HOVER = 30;
    public static final int SPLIT_REQUEST_EXIT_WAY_KEYBOARD = 9;
    public static final int SPLIT_REQUEST_EXIT_WAY_KEY_BACK = 4;
    public static final int SPLIT_REQUEST_EXIT_WAY_MINIMIZED_CLICK = 5;
    public static final int SPLIT_REQUEST_EXIT_WAY_MINIMIZED_DRAG = 6;
    public static final int SPLIT_REQUEST_EXIT_WAY_NOT_SUPPORT = 7;
    public static final int SPLIT_REQUEST_EXIT_WAY_OTHER = 12;
    public static final int SPLIT_REQUEST_EXIT_WAY_POP_MENU = 2;
    public static final int SPLIT_REQUEST_EXIT_WAY_RETURN_HOME = 11;
    public static final int SPLIT_REQUEST_SET_SPLIT_RATIO = 4;
    public static final int SPLIT_REQUEST_SWAP_TASKS = 3;
    public static final int SPLIT_REQUEST_UNKNOWN = 0;
    public static final int SPLIT_REQUEST_WAY_UNKNOWN = 0;
    public static final int SPLIT_TO_HOME = 5;
    public final String callerPackage;
    public final String callerReason;
    public final int exitPosition;
    public final int exitTaskId;
    public final WindowContainerToken exitTaskToken;
    private final Bundle extraData;
    public final ActivityManager.RunningTaskInfo hoverTaskInfo;
    public final int instanceId;
    public final Intent intent1;
    public final Intent intent2;
    public final Bundle options1;
    public final Bundle options2;
    public final String packageName1;
    public final String packageName2;
    public final PendingIntent pendingIntent1;
    public final PendingIntent pendingIntent2;
    public final RemoteTransition remoteTransition;
    public final int requestCode;
    public final int requestWay;
    public final int splitOrientation;
    public final int splitPosition;
    public final float splitRatio;
    public final boolean swapTaskBounds;
    public final int taskId1;
    public final int taskId2;
    public final ActivityManager.RunningTaskInfo taskInfo1;
    public final ActivityManager.RunningTaskInfo taskInfo2;
    public final int userId1;
    public final int userId2;

    private VivoSplitRequest(Builder builder) {
        this.callerPackage = builder.callerPackage;
        this.callerReason = builder.callerReason;
        this.requestCode = builder.requestCode;
        this.requestWay = builder.requestWay;
        this.packageName1 = builder.packageName1;
        this.taskId1 = builder.taskId1;
        this.intent1 = builder.intent1;
        this.pendingIntent1 = builder.pendingIntent1;
        this.taskInfo1 = builder.taskInfo1;
        this.userId1 = builder.userId1;
        this.options1 = builder.options1;
        this.packageName2 = builder.packageName2;
        this.taskId2 = builder.taskId2;
        this.intent2 = builder.intent2;
        this.pendingIntent2 = builder.pendingIntent2;
        this.taskInfo2 = builder.taskInfo2;
        this.userId2 = builder.userId2;
        this.options2 = builder.options2;
        this.splitPosition = builder.splitPosition;
        this.splitRatio = builder.splitRatio;
        this.splitOrientation = builder.splitOrientation;
        this.remoteTransition = builder.remoteTransition;
        this.instanceId = builder.instanceId;
        this.exitPosition = builder.exitPosition;
        this.exitTaskId = builder.exitTaskId;
        this.exitTaskToken = builder.exitTaskToken;
        this.swapTaskBounds = builder.swapTaskBounds;
        this.extraData = builder.extraData;
        this.hoverTaskInfo = builder.hoverTaskInfo;
    }

    public boolean isValid() {
        return this.requestCode > 0;
    }

    public boolean hasLeftTop() {
        return (this.taskId1 == -1 && this.intent1 == null && this.pendingIntent1 == null && this.taskInfo1 == null && this.options1 == null) ? false : true;
    }

    public boolean hasRightBottom() {
        return (this.taskId2 == -1 && this.intent2 == null && this.pendingIntent2 == null && this.taskInfo2 == null && this.options2 == null) ? false : true;
    }

    public boolean isExitLeftTop() {
        return this.exitPosition == 0;
    }

    public boolean isExitRightBottom() {
        return this.exitPosition == 1;
    }

    public boolean isExitAll() {
        return this.exitPosition == 2;
    }

    public int getExtraInt(String key, int defaultValue) {
        if (this.extraData == null) {
            return defaultValue;
        }
        return this.extraData.getInt(key, defaultValue);
    }

    public String getExtraString(String key, String defaultValue) {
        if (this.extraData == null) {
            return defaultValue;
        }
        return this.extraData.getString(key, defaultValue);
    }

    public static VivoSplitRequest fromBundle(Bundle bundle) {
        return createBuilder(bundle).build();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        return toBundle(bundle);
    }

    public Bundle toBundle(Bundle bundle) {
        bundle.putString(KEY_CALLER, this.callerPackage);
        bundle.putString(KEY_REASON, this.callerReason);
        bundle.putInt(KEY_REQUEST_CODE, this.requestCode);
        bundle.putInt(KEY_REQUEST_WAY, this.requestWay);
        bundle.putString(KEY_PACKAGE_NAME_1, this.packageName1);
        bundle.putInt(KEY_TASK_ID_1, this.taskId1);
        bundle.putParcelable(KEY_INTENT_1, this.intent1);
        bundle.putParcelable(KEY_PENDING_INTENT_1, this.pendingIntent1);
        bundle.putParcelable(KEY_TASK_INFO_1, this.taskInfo1);
        bundle.putInt(KEY_USER_1, this.userId1);
        bundle.putBundle(KEY_OPTIONS_1, this.options1);
        bundle.putString(KEY_PACKAGE_NAME_2, this.packageName2);
        bundle.putInt(KEY_TASK_ID_2, this.taskId2);
        bundle.putParcelable(KEY_INTENT_2, this.intent2);
        bundle.putParcelable(KEY_PENDING_INTENT_2, this.pendingIntent2);
        bundle.putParcelable(KEY_TASK_INFO_2, this.taskInfo2);
        bundle.putInt(KEY_USER_2, this.userId2);
        bundle.putBundle(KEY_OPTIONS_2, this.options2);
        bundle.putInt(KEY_SPLIT_POSITION, this.splitPosition);
        bundle.putFloat(KEY_SPLIT_RATIO, this.splitRatio);
        bundle.putInt(KEY_ORIENTATION, this.splitOrientation);
        bundle.putParcelable(KEY_REMOTE_TRANSITION, this.remoteTransition);
        bundle.putInt(KEY_INSTANCE_ID, this.instanceId);
        bundle.putInt(KEY_EXIT_POSITION, this.exitPosition);
        bundle.putInt(KEY_EXIT_TASK_ID, this.exitTaskId);
        bundle.putParcelable(KEY_EXIT_TASK_TOKEN, this.exitTaskToken);
        bundle.putBoolean(KEY_SWAP_TASK_BOUNDS, this.swapTaskBounds);
        bundle.putBundle(KEY_EXTRA, this.extraData);
        bundle.putParcelable(KEY_HOVER_TASK_INFO, this.hoverTaskInfo);
        return bundle;
    }

    public Builder copyBuilder(VivoSplitRequest request) {
        return createBuilder().copyFrom(request);
    }

    public String toString() {
        return "VivoSplitRequest{callerPackage='" + this.callerPackage + DateFormat.QUOTE + ", callerReason='" + this.callerReason + DateFormat.QUOTE + ", requestCode=" + this.requestCode + (this.requestWay != 0 ? ", requestWay=" + this.requestWay : "") + (this.taskId1 != -1 ? ", taskId1=" + this.taskId1 : "") + (this.intent1 != null ? ", intent1=" + this.intent1 : "") + (this.pendingIntent1 != null ? ", pendingIntent1=" + this.pendingIntent1 : "") + (this.userId1 != -1 ? ", userId1=" + this.userId1 : "") + (this.options1 != null ? ", options1=" + this.options1 : "") + (this.taskId2 != -1 ? ", taskId2=" + this.taskId2 : "") + (this.intent2 != null ? ", intent2=" + this.intent2 : "") + (this.pendingIntent2 != null ? ", pendingIntent2=" + this.pendingIntent2 : "") + (this.userId2 != -1 ? ", userId2=" + this.userId2 : "") + (this.options2 != null ? ", options2=" + this.options2 : "") + (this.splitPosition != -1 ? ", splitPosition=" + this.splitPosition : "") + (this.splitRatio != 0.0f ? ", splitRatio=" + this.splitRatio : "") + (this.splitOrientation != -1 ? ", splitOrientation=" + this.splitOrientation : "") + (this.remoteTransition != null ? ", remoteTransition=" + this.remoteTransition : "") + (this.instanceId != -1 ? ", instanceId=" + this.instanceId : "") + (this.exitPosition != -1 ? ", exitPosition=" + this.exitPosition : "") + (this.exitTaskId != -1 ? ", exitTaskId=" + this.exitTaskId : "") + (this.exitTaskToken != null ? ", exitTaskToken=" + this.exitTaskToken : "") + (this.swapTaskBounds ? ", swapTaskBounds=true" : "") + '}';
    }

    public static Builder createBuilder() {
        return createBuilder(null);
    }

    public static Builder createBuilder(Bundle bundle) {
        return new Builder(bundle);
    }

    public static class Builder {
        private String callerPackage;
        private String callerReason;
        private int exitPosition;
        private int exitTaskId;
        private WindowContainerToken exitTaskToken;
        private Bundle extraData;
        private ActivityManager.RunningTaskInfo hoverTaskInfo;
        private int instanceId;
        private Intent intent1;
        private Intent intent2;
        private Bundle options1;
        private Bundle options2;
        private String packageName1;
        private String packageName2;
        private PendingIntent pendingIntent1;
        private PendingIntent pendingIntent2;
        private RemoteTransition remoteTransition;
        private int requestCode;
        private int requestWay;
        private int splitOrientation;
        private int splitPosition;
        private float splitRatio;
        private boolean swapTaskBounds;
        private int taskId1;
        private int taskId2;
        private ActivityManager.RunningTaskInfo taskInfo1;
        private ActivityManager.RunningTaskInfo taskInfo2;
        private int userId1;
        private int userId2;

        private Builder(Bundle bundle) {
            this.requestCode = 0;
            this.requestWay = 0;
            this.taskId1 = -1;
            this.userId1 = -1;
            this.taskId2 = -1;
            this.userId2 = -1;
            this.splitPosition = -1;
            this.splitOrientation = 0;
            this.instanceId = -1;
            this.exitPosition = -1;
            this.exitTaskId = -1;
            this.swapTaskBounds = false;
            if (bundle != null) {
                this.callerPackage = bundle.getString(VivoSplitRequest.KEY_CALLER, this.callerPackage);
                this.callerReason = bundle.getString(VivoSplitRequest.KEY_REASON, this.callerReason);
                this.requestCode = bundle.getInt(VivoSplitRequest.KEY_REQUEST_CODE);
                this.requestWay = bundle.getInt(VivoSplitRequest.KEY_REQUEST_WAY, 1);
                this.packageName1 = bundle.getString(VivoSplitRequest.KEY_PACKAGE_NAME_1);
                this.taskId1 = bundle.getInt(VivoSplitRequest.KEY_TASK_ID_1, -1);
                this.intent1 = (Intent) bundle.getParcelable(VivoSplitRequest.KEY_INTENT_1, Intent.class);
                this.pendingIntent1 = (PendingIntent) bundle.getParcelable(VivoSplitRequest.KEY_PENDING_INTENT_1, PendingIntent.class);
                this.taskInfo1 = (ActivityManager.RunningTaskInfo) bundle.getParcelable(VivoSplitRequest.KEY_TASK_INFO_1, ActivityManager.RunningTaskInfo.class);
                this.userId1 = bundle.getInt(VivoSplitRequest.KEY_USER_1);
                this.options1 = bundle.getBundle(VivoSplitRequest.KEY_OPTIONS_1);
                this.packageName2 = bundle.getString(VivoSplitRequest.KEY_PACKAGE_NAME_2);
                this.taskId2 = bundle.getInt(VivoSplitRequest.KEY_TASK_ID_2, -1);
                this.intent2 = (Intent) bundle.getParcelable(VivoSplitRequest.KEY_INTENT_2, Intent.class);
                this.pendingIntent2 = (PendingIntent) bundle.getParcelable(VivoSplitRequest.KEY_PENDING_INTENT_2, PendingIntent.class);
                this.taskInfo2 = (ActivityManager.RunningTaskInfo) bundle.getParcelable(VivoSplitRequest.KEY_TASK_INFO_2, ActivityManager.RunningTaskInfo.class);
                this.userId2 = bundle.getInt(VivoSplitRequest.KEY_USER_2);
                this.options2 = bundle.getBundle(VivoSplitRequest.KEY_OPTIONS_2);
                this.splitPosition = bundle.getInt(VivoSplitRequest.KEY_SPLIT_POSITION, -1);
                this.splitRatio = bundle.getFloat(VivoSplitRequest.KEY_SPLIT_RATIO);
                this.splitOrientation = bundle.getInt(VivoSplitRequest.KEY_ORIENTATION, 0);
                this.remoteTransition = (RemoteTransition) bundle.getParcelable(VivoSplitRequest.KEY_REMOTE_TRANSITION, RemoteTransition.class);
                this.instanceId = bundle.getInt(VivoSplitRequest.KEY_INSTANCE_ID);
                this.exitPosition = bundle.getInt(VivoSplitRequest.KEY_EXIT_POSITION, -1);
                this.exitTaskId = bundle.getInt(VivoSplitRequest.KEY_EXIT_TASK_ID);
                this.exitTaskToken = (WindowContainerToken) bundle.getParcelable(VivoSplitRequest.KEY_EXIT_TASK_TOKEN, WindowContainerToken.class);
                this.swapTaskBounds = bundle.getBoolean(VivoSplitRequest.KEY_SWAP_TASK_BOUNDS);
                this.extraData = bundle.getBundle(VivoSplitRequest.KEY_EXTRA);
                this.hoverTaskInfo = (ActivityManager.RunningTaskInfo) bundle.getParcelable(VivoSplitRequest.KEY_HOVER_TASK_INFO, ActivityManager.RunningTaskInfo.class);
            }
        }

        public Builder setCallerPackage(String callerPackage) {
            this.callerPackage = callerPackage;
            return this;
        }

        public Builder setCallerReason(String callerReason) {
            this.callerReason = callerReason;
            return this;
        }

        public Builder setRequestCode(int requestCode) {
            this.requestCode = requestCode;
            return this;
        }

        public Builder setRequestWay(int requestWay) {
            this.requestWay = requestWay;
            return this;
        }

        public Builder setPackageName1(String packageName1) {
            this.packageName1 = packageName1;
            return this;
        }

        public Builder setTaskId1(int taskId1) {
            this.taskId1 = taskId1;
            return this;
        }

        public Builder setIntent1(Intent intent1) {
            this.intent1 = intent1;
            return this;
        }

        public Builder setPendingIntent1(PendingIntent pendingIntent1) {
            this.pendingIntent1 = pendingIntent1;
            return this;
        }

        public Builder setTaskInfo1(ActivityManager.RunningTaskInfo taskInfo1) {
            this.taskInfo1 = taskInfo1;
            return this;
        }

        public Builder setUserId1(int userId1) {
            this.userId1 = userId1;
            return this;
        }

        public Builder setOptions1(Bundle options1) {
            this.options1 = options1;
            return this;
        }

        public Builder setPackageName2(String packageName2) {
            this.packageName2 = packageName2;
            return this;
        }

        public Builder setTaskId2(int taskId2) {
            this.taskId2 = taskId2;
            return this;
        }

        public Builder setIntent2(Intent intent2) {
            this.intent2 = intent2;
            return this;
        }

        public Builder setPendingIntent2(PendingIntent pendingIntent2) {
            this.pendingIntent2 = pendingIntent2;
            return this;
        }

        public Builder setTaskInfo2(ActivityManager.RunningTaskInfo taskInfo2) {
            this.taskInfo2 = taskInfo2;
            return this;
        }

        public Builder setUserId2(int userId2) {
            this.userId2 = userId2;
            return this;
        }

        public Builder setOptions2(Bundle options2) {
            this.options2 = options2;
            return this;
        }

        public Builder setSplitPosition(int splitPosition) {
            this.splitPosition = splitPosition;
            return this;
        }

        public Builder setSplitOrientation(int splitOrientation) {
            this.splitOrientation = splitOrientation;
            return this;
        }

        public Builder setSplitRatio(float splitRatio) {
            this.splitRatio = splitRatio;
            return this;
        }

        public Builder setRemoteTransition(RemoteTransition remoteTransition) {
            this.remoteTransition = remoteTransition;
            return this;
        }

        public Builder setInstanceId(int instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        public Builder setExitLeftTop() {
            this.exitPosition = 0;
            return this;
        }

        public Builder setExitRightBottom() {
            this.exitPosition = 1;
            return this;
        }

        public Builder setExitAll() {
            this.exitPosition = 2;
            return this;
        }

        public Builder setExitPosition(int exitPosition) {
            this.exitPosition = exitPosition;
            return this;
        }

        public Builder setExitTaskId(int exitTaskId) {
            this.exitTaskId = exitTaskId;
            return this;
        }

        public Builder setExitTaskToken(WindowContainerToken exitTaskToken) {
            this.exitTaskToken = exitTaskToken;
            return this;
        }

        public Builder setSwapTaskBounds(boolean swapTaskBounds) {
            this.swapTaskBounds = swapTaskBounds;
            return this;
        }

        public Builder putIntExtra(String key, int value) {
            if (this.extraData == null) {
                this.extraData = new Bundle();
            }
            this.extraData.putInt(key, value);
            return this;
        }

        public Builder putStringExtra(String key, String value) {
            if (this.extraData == null) {
                this.extraData = new Bundle();
            }
            this.extraData.putString(key, value);
            return this;
        }

        public Builder setHoverTaskInfo(ActivityManager.RunningTaskInfo hoverTaskInfo) {
            this.hoverTaskInfo = hoverTaskInfo;
            return this;
        }

        public Builder copyFrom(VivoSplitRequest request) {
            this.callerPackage = request.callerPackage;
            this.callerReason = request.callerReason;
            this.requestCode = request.requestCode;
            this.requestWay = request.requestWay;
            this.packageName1 = request.packageName1;
            this.taskId1 = request.taskId1;
            this.intent1 = request.intent1;
            this.pendingIntent1 = request.pendingIntent1;
            this.taskInfo1 = request.taskInfo1;
            this.userId1 = request.userId1;
            this.options1 = request.options1;
            this.packageName2 = request.packageName2;
            this.taskId2 = request.taskId2;
            this.intent2 = request.intent2;
            this.pendingIntent2 = request.pendingIntent2;
            this.taskInfo2 = request.taskInfo2;
            this.userId2 = request.userId2;
            this.options2 = request.options2;
            this.splitPosition = request.splitPosition;
            this.splitRatio = request.splitRatio;
            this.splitOrientation = request.splitOrientation;
            this.remoteTransition = request.remoteTransition;
            this.instanceId = request.instanceId;
            this.exitPosition = request.exitPosition;
            this.exitTaskId = request.exitTaskId;
            this.swapTaskBounds = request.swapTaskBounds;
            this.exitTaskToken = request.exitTaskToken;
            this.extraData = request.extraData;
            this.hoverTaskInfo = request.hoverTaskInfo;
            return this;
        }

        public VivoSplitRequest build() {
            return new VivoSplitRequest(this);
        }
    }

    public void execute() {
        ActivityTaskManager.getInstance().performSplitPolicy(16, toBundle());
    }
}
