package android.window;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.ComponentName;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.IRemoteCallback;
import android.os.Parcel;
import android.os.Parcelable;
import android.security.keystore.KeyProperties;
import android.telecom.Logging.Session;
import android.util.Log;
import android.util.NtpTrustedTime;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.WindowAnimBoostManager;
import com.android.internal.accessibility.common.ShortcutConstants;
import com.android.window.flags.Flags;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class TransitionInfo implements Parcelable {
    public static final Parcelable.Creator<TransitionInfo> CREATOR = new Parcelable.Creator<TransitionInfo>() { // from class: android.window.TransitionInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public TransitionInfo createFromParcel(Parcel in) {
            return new TransitionInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public TransitionInfo[] newArray(int size) {
            return new TransitionInfo[size];
        }
    };
    public static final int EMBEDDING_FLAG_HALF_EXPANDING = 16;
    public static final int EMBEDDING_FLAG_HAS_ADJACENT = 8;
    public static final int EMBEDDING_FLAG_IGNORE_DEPENDENT = 4;
    public static final int EMBEDDING_FLAG_NONE = 0;
    public static final int EMBEDDING_FLAG_NO_ANIM = 1;
    public static final int FLAGS_IS_NON_APP_WINDOW = 117506370;
    public static final int FLAGS_IS_OCCLUDED_NO_ANIMATION = 294912;
    public static final int FLAG_BACK_GESTURE_ANIMATED = 131072;
    public static final int FLAG_COLLECT_FROM_START = 134217728;
    public static final int FLAG_CONFIG_AT_END = 4194304;
    public static final int FLAG_CROSS_PROFILE_OWNER_THUMBNAIL = 4096;
    public static final int FLAG_CROSS_PROFILE_WORK_THUMBNAIL = 8192;
    public static final int FLAG_DISPLAY_HAS_ALERT_WINDOWS = 128;
    public static final int FLAG_EMBEDDING_NO_ANIM = 268435456;
    public static final int FLAG_FILLS_TASK = 1024;
    public static final int FLAG_FIRST_CUSTOM = 8388608;
    public static final int FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY = 512;
    public static final int FLAG_IS_BEHIND_STARTING_WINDOW = 16384;
    public static final int FLAG_IS_DISPLAY = 32;
    public static final int FLAG_IS_INPUT_METHOD = 256;
    public static final int FLAG_IS_OCCLUDED = 32768;
    public static final int FLAG_IS_SYSTEM_WINDOW = 65536;
    public static final int FLAG_IS_VOICE_INTERACTION = 16;
    public static final int FLAG_IS_WALLPAPER = 2;
    public static final int FLAG_MOVED_TO_TOP = 1048576;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_NO_ANIMATION = 262144;
    public static final int FLAG_SHOW_WALLPAPER = 1;
    public static final int FLAG_STARTING_WINDOW_TRANSFER_RECIPIENT = 8;
    public static final int FLAG_SYNC = 2097152;
    public static final int FLAG_TASK_LAUNCHING_BEHIND = 524288;
    public static final int FLAG_TRANSLUCENT = 4;
    public static final int FLAG_VIVO_FREEFORM_TRANSIT = 536870912;
    public static final int FLAG_VIVO_PIP_PAUSEADVANCE = Integer.MIN_VALUE;
    public static final int FLAG_WILL_IME_SHOWN = 2048;
    public static final int MW_FLAG_MIDDLE_MOVE_ANIM = 2;
    public static final int MW_FLAG_MULTILAND_RUN_BELOW = 1;
    public static final int MW_FLAG_NOT_DEPENDENT = 4;
    private static final String TAG = "TransitionInfo";
    public static final int VIVOFLAG_OPEN_DIALOG_ACTIVITY = 2;
    public static final int VIVOFLAG_TO_LAUNCHER = 1;
    public static final int VIVO_FLAG_HAS_NO_FULLSCREEN_WINDOW = 4;
    public static final int VIVO_FLAG_HAS_OVERRIDE_OPTIONS = 1;
    public static final int VIVO_FLAG_IS_FAKE_GESTURE = 67108864;
    public static final int VIVO_FLAG_IS_FAKE_STATUS = 16777216;
    public static final int VIVO_FLAG_IS_GESTURE = 33554432;
    public static final int VIVO_FLAG_IS_STATUS = 64;
    public static final int VIVO_FLAG_MOVE_OLD_TOBACK = 1073741824;
    public static final int VIVO_FLAG_NONE = 0;
    public static final int VIVO_FLAG_NOT_RUN_BBKLAUNCHER_ANIM = 2;
    public static final int VIVO_MULTILANDS_MODE_ANAN_EXIT_MASTER_AND_SLAVE = 12;
    public static final int VIVO_MULTILANDS_MODE_ANAN_SLAVE_TO_MASTER = 8;
    public static final int VIVO_MULTILANDS_MODE_EXIT = 2;
    public static final int VIVO_MULTILANDS_MODE_EXIT_SLAVE_TO_SLAVE = 7;
    public static final int VIVO_MULTILANDS_MODE_MASTER_TO_SLAVE = 9;
    public static final int VIVO_MULTILANDS_MODE_MIDDILE = 5;
    public static final int VIVO_MULTILANDS_MODE_MIDDILE_TO_SLAVE = 4;
    public static final int VIVO_MULTILANDS_MODE_MIDDLE_OPEN_APP = 6;
    public static final int VIVO_MULTILANDS_MODE_MOVE_ANIM = 10;
    public static final int VIVO_MULTILANDS_MODE_SET_NULL = 1;
    public static final int VIVO_MULTILANDS_MODE_SLAVE_TO_SLAVE = 3;
    public static final int VIVO_MULTILANDS_MODE_UNSET = 0;
    public static final int VIVO_MULTILANDS_MODE_WALLPAPER_CLOSE = 11;
    private boolean mCanAbortByRecents;
    private int mChangedType;
    private final ArrayList<Change> mChanges;
    private int mDebugId;
    private int mFlags;

    @Deprecated
    private AnimationOptions mOptions;
    private final ArrayList<Root> mRoots;
    private boolean mSkipBlurWallpaper;
    private boolean mStartFromHome;
    private int mTrack;
    private final int mType;
    private int mVivoInfoFlags;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChangeFlags {
    }

    public @interface EmbeddingFlags {
    }

    public @interface MwFlag {
    }

    public @interface MwMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TransitionMode {
    }

    public @interface VivoChangeFlags {
    }

    /* synthetic */ TransitionInfo(Parcel parcel, TransitionInfoIA transitionInfoIA) {
        this(parcel);
    }

    public TransitionInfo(int type, int flags) {
        this.mStartFromHome = false;
        this.mCanAbortByRecents = true;
        this.mSkipBlurWallpaper = false;
        this.mTrack = 0;
        this.mChanges = new ArrayList<>();
        this.mRoots = new ArrayList<>();
        this.mDebugId = -1;
        this.mType = type;
        this.mFlags = flags;
    }

    public TransitionInfo(int type, int flags, int vivoInfoFlags) {
        this.mStartFromHome = false;
        this.mCanAbortByRecents = true;
        this.mSkipBlurWallpaper = false;
        this.mTrack = 0;
        this.mChanges = new ArrayList<>();
        this.mRoots = new ArrayList<>();
        this.mDebugId = -1;
        this.mType = type;
        this.mFlags = flags;
        this.mVivoInfoFlags = vivoInfoFlags;
    }

    private TransitionInfo(Parcel in) {
        this.mStartFromHome = false;
        this.mCanAbortByRecents = true;
        this.mSkipBlurWallpaper = false;
        this.mTrack = 0;
        this.mChanges = new ArrayList<>();
        this.mRoots = new ArrayList<>();
        this.mDebugId = -1;
        this.mType = in.readInt();
        this.mFlags = in.readInt();
        in.readTypedList(this.mChanges, Change.CREATOR);
        in.readTypedList(this.mRoots, Root.CREATOR);
        this.mOptions = (AnimationOptions) in.readTypedObject(AnimationOptions.CREATOR);
        this.mDebugId = in.readInt();
        this.mStartFromHome = in.readBoolean();
        this.mSkipBlurWallpaper = in.readBoolean();
        this.mTrack = in.readInt();
        this.mCanAbortByRecents = in.readBoolean();
        this.mVivoInfoFlags = in.readInt();
        this.mChangedType = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mType);
        dest.writeInt(this.mFlags);
        dest.writeTypedList(this.mChanges);
        dest.writeTypedList(this.mRoots, flags);
        dest.writeTypedObject(this.mOptions, flags);
        dest.writeInt(this.mDebugId);
        dest.writeBoolean(this.mStartFromHome);
        dest.writeBoolean(this.mSkipBlurWallpaper);
        dest.writeInt(this.mTrack);
        dest.writeBoolean(this.mCanAbortByRecents);
        dest.writeInt(this.mVivoInfoFlags);
        dest.writeInt(this.mChangedType);
    }

    /* renamed from: android.window.TransitionInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<TransitionInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public TransitionInfo createFromParcel(Parcel in) {
            return new TransitionInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public TransitionInfo[] newArray(int size) {
            return new TransitionInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addRootLeash(int displayId, SurfaceControl leash, int offsetLeft, int offsetTop) {
        this.mRoots.add(new Root(displayId, leash, offsetLeft, offsetTop));
    }

    public void addRoot(Root other) {
        this.mRoots.add(other);
    }

    @Deprecated
    public void setAnimationOptions(AnimationOptions options) {
        if (Flags.moveAnimationOptionsToChange()) {
            return;
        }
        this.mOptions = options;
    }

    public int getType() {
        return this.mType;
    }

    public void setFlags(int flags) {
        this.mFlags = flags;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public void setVivoInfoFlags(int flags) {
        this.mVivoInfoFlags = flags;
    }

    public int getVivoInfoFlags() {
        return this.mVivoInfoFlags;
    }

    public void setChangedType(int changedType) {
        this.mChangedType = changedType;
    }

    public int getChangedType() {
        return this.mChangedType;
    }

    public void setIsFromHome(boolean fromHome) {
        this.mStartFromHome = fromHome;
    }

    public boolean getIsFromHome() {
        return this.mStartFromHome;
    }

    public boolean hasTaskChange() {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            Change change = this.mChanges.get(i);
            if (change.getTaskInfo() != null) {
                return true;
            }
        }
        return false;
    }

    public void setCanAbortByRecents(boolean abortByRecents) {
        this.mCanAbortByRecents = abortByRecents;
    }

    public boolean getCanAbortByRecents() {
        return this.mCanAbortByRecents;
    }

    public void setSkipBlurWallpaper(boolean skipBlurWallpaper) {
        this.mSkipBlurWallpaper = skipBlurWallpaper;
    }

    public boolean getSkipBlurWallpaper() {
        return this.mSkipBlurWallpaper;
    }

    public int getRootCount() {
        return this.mRoots.size();
    }

    public Root getRoot(int idx) {
        return this.mRoots.get(idx);
    }

    public int findRootIndex(int displayId) {
        for (int i = 0; i < this.mRoots.size(); i++) {
            if (this.mRoots.get(i).mDisplayId == displayId) {
                return i;
            }
        }
        return -1;
    }

    @Deprecated
    public SurfaceControl getRootLeash() {
        if (this.mRoots.isEmpty()) {
            throw new IllegalStateException("Trying to get a root leash from a no-op transition.");
        }
        if (this.mRoots.size() > 1) {
            Log.e(TAG, "Assuming one animation root when there are more.", new Throwable());
        }
        return this.mRoots.get(0).mLeash;
    }

    @Deprecated
    public AnimationOptions getAnimationOptions() {
        return this.mOptions;
    }

    public List<Change> getChanges() {
        return this.mChanges;
    }

    public Change getChange(WindowContainerToken token) {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            if (token.equals(this.mChanges.get(i).mContainer)) {
                return this.mChanges.get(i);
            }
        }
        return null;
    }

    public void addChange(Change change) {
        this.mChanges.add(change);
    }

    public boolean hasChangesOrSideEffects() {
        return (this.mChanges.isEmpty() && !isKeyguardGoingAway() && (this.mFlags & 2048) == 0) ? false : true;
    }

    public boolean isKeyguardGoingAway() {
        return (this.mFlags & 256) != 0;
    }

    public int getTrack() {
        return this.mTrack;
    }

    public void setTrack(int track) {
        this.mTrack = track;
    }

    public void setDebugId(int id) {
        this.mDebugId = id;
    }

    public int getDebugId() {
        return this.mDebugId;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String prefix) {
        String changesLineStart;
        boolean shouldPrettyPrint = (prefix.isEmpty() || this.mChanges.isEmpty()) ? false : true;
        String perChangeLineStart = "";
        String innerPrefix = shouldPrettyPrint ? prefix + "    " : "";
        if (!shouldPrettyPrint) {
            changesLineStart = "";
        } else {
            changesLineStart = "\n" + prefix;
        }
        if (shouldPrettyPrint) {
            perChangeLineStart = "\n" + innerPrefix;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{id=").append(this.mDebugId).append(" t=").append(WindowManager.transitTypeToString(this.mType)).append(" fromHome=").append(this.mStartFromHome).append(" skipBlurWallpaper=").append(this.mSkipBlurWallpaper).append(" canAbortByRecents=").append(this.mCanAbortByRecents).append(" f=0x").append(Integer.toHexString(this.mFlags)).append(" trk=").append(this.mTrack);
        if (this.mOptions != null) {
            sb.append(" opt=").append(this.mOptions);
        }
        sb.append(" r=[");
        for (int i = 0; i < this.mRoots.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(this.mRoots.get(i).mDisplayId).append("@").append(this.mRoots.get(i).mOffset);
        }
        sb.append("] c=[");
        sb.append(perChangeLineStart);
        for (int i2 = 0; i2 < this.mChanges.size(); i2++) {
            if (i2 > 0) {
                sb.append(',');
                sb.append(perChangeLineStart);
            }
            sb.append(this.mChanges.get(i2));
        }
        sb.append(changesLineStart);
        sb.append("]}");
        return sb.toString();
    }

    public static String modeToString(int mode) {
        switch (mode) {
            case 0:
                return KeyProperties.DIGEST_NONE;
            case 1:
                return "OPEN";
            case 2:
                return "CLOSE";
            case 3:
                return "TO_FRONT";
            case 4:
                return "TO_BACK";
            case 5:
            default:
                return "<unknown:" + mode + ">";
            case 6:
                return "CHANGE";
        }
    }

    public static String mwModeToString(int mwMode) {
        switch (mwMode) {
            case 0:
                return "VIVO_MULTILANDS_MODE_UNSET";
            case 1:
                return "VIVO_MULTILANDS_MODE_SET_NULL";
            case 2:
                return "VIVO_MULTILANDS_MODE_EXIT";
            case 3:
                return "VIVO_MULTILANDS_MODE_SLAVE_TO_SLAVE";
            case 4:
                return "VIVO_MULTILANDS_MODE_MIDDILE_TO_SLAVE";
            case 5:
                return "VIVO_MULTILANDS_MODE_MIDDILE";
            case 6:
                return "VIVO_MULTILANDS_MODE_MIDDLE_OPEN_APP";
            case 7:
                return "VIVO_MULTILANDS_MODE_EXIT_SLAVE_TO_SLAVE";
            case 8:
                return "VIVO_MULTILANDS_MODE_ANAN_SLAVE_TO_MASTER";
            case 9:
                return "VIVO_MULTILANDS_MODE_MASTER_TO_SLAVE";
            case 10:
                return "VIVO_MULTILANDS_MODE_MOVE_ANIM";
            case 11:
                return "VIVO_MULTILANDS_MODE_WALLPAPER_CLOSE";
            case 12:
                return "VIVO_MULTILANDS_MODE_ANAN_EXIT_MASTER_AND_SLAVE";
            default:
                return "<unknown:" + mwMode + ">";
        }
    }

    public static String flagsToString(int flags) {
        if (flags == 0) {
            return KeyProperties.DIGEST_NONE;
        }
        StringBuilder sb = new StringBuilder();
        if ((flags & 1) != 0) {
            sb.append("SHOW_WALLPAPER");
        }
        if ((flags & 2) != 0) {
            sb.append("IS_WALLPAPER");
        }
        if ((flags & 256) != 0) {
            sb.append("IS_INPUT_METHOD");
        }
        if ((flags & 4) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("TRANSLUCENT");
        }
        if ((flags & 8) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("STARTING_WINDOW_TRANSFER");
        }
        if ((flags & 16) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_VOICE_INTERACTION");
        }
        if ((flags & 32) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_DISPLAY");
        }
        if ((flags & 128) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("DISPLAY_HAS_ALERT_WINDOWS");
        }
        if ((flags & 512) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IN_TASK_WITH_EMBEDDED_ACTIVITY");
        }
        if ((flags & 1024) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FILLS_TASK");
        }
        if ((flags & 16384) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_BEHIND_STARTING_WINDOW");
        }
        if ((32768 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_OCCLUDED");
        }
        if ((65536 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FLAG_IS_SYSTEM_WINDOW");
        }
        if ((131072 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FLAG_BACK_GESTURE_ANIMATED");
        }
        if ((262144 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("NO_ANIMATION");
        }
        if ((524288 & flags) != 0) {
            sb.append((sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER) + "TASK_LAUNCHING_BEHIND");
        }
        if ((2097152 & flags) != 0) {
            sb.append((sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER) + "SYNC");
        }
        if ((8388608 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FIRST_CUSTOM");
        }
        if ((4194304 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("CONFIG_AT_END");
        }
        if ((1048576 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("MOVE_TO_TOP");
        }
        if ((134217728 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("COLLECT_FROM_START");
        }
        if ((536870912 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FREEFORM_TRANSIT");
        }
        if ((268435456 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FLAG_EMBEDDING_NO_ANIM");
        }
        if ((Integer.MIN_VALUE & flags) != 0) {
            sb.append(sb.length() != 0 ? NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER : "").append("FLAG_VIVO_PIP_PAUSEADVANCE");
        }
        return sb.toString();
    }

    public static String mwFlagsToString(int mwFlags) {
        if (mwFlags == 0) {
            return KeyProperties.DIGEST_NONE;
        }
        StringBuilder sb = new StringBuilder();
        if ((mwFlags & 1) != 0) {
            sb.append("MW_FLAG_MULTILAND_RUN_BELOW");
        }
        if ((mwFlags & 2) != 0) {
            sb.append("MW_FLAG_MIDDLE_MOVE_ANIM");
        }
        if ((mwFlags & 4) != 0) {
            sb.append("MW_FLAG_NOT_DEPENDENT");
        }
        return sb.toString();
    }

    public static String vivoFlagsToString(int flags) {
        if (flags == 0) {
            return KeyProperties.DIGEST_NONE;
        }
        StringBuilder sb = new StringBuilder();
        if ((flags & 1) != 0) {
            sb.append("VIVO_FLAG_HAS_OVERRIDE_OPTIONS");
        }
        if ((flags & 2) != 0) {
            sb.append("VIVO_FLAG_NOT_RUN_BBKLAUNCHER_ANIM");
        }
        if ((flags & 4) != 0) {
            sb.append("has_no_full_window");
        }
        return sb.toString();
    }

    public static String embeddingFlagsToString(int embeddingFlags) {
        if (embeddingFlags == 0) {
            return KeyProperties.DIGEST_NONE;
        }
        StringBuilder sb = new StringBuilder();
        if ((embeddingFlags & 1) != 0) {
            sb.append("EMBEDDING_FLAG_NO_ANIM");
        }
        if ((embeddingFlags & 4) != 0) {
            sb.append("EMBEDDING_FLAG_IGNORE_DEPENDENT");
        }
        if ((embeddingFlags & 8) != 0) {
            sb.append("EMBEDDING_FLAG_HAS_ADJACENT");
        }
        if ((embeddingFlags & 16) != 0) {
            sb.append("EMBEDDING_FLAG_HALF_EXPANDING");
        }
        return sb.toString();
    }

    public static boolean isIndependent(Change change, TransitionInfo info) {
        if (change.getParent() == null) {
            return true;
        }
        if (change.getLastParent() != null && !change.getLastParent().equals(change.getParent())) {
            return true;
        }
        if (change.getMode() == 6 || change.hasFlags(512)) {
            return false;
        }
        Change parentChg = info.getChange(change.getParent());
        while (parentChg != null && parentChg.getMode() == 6) {
            if (parentChg.getParent() == null) {
                return true;
            }
            parentChg = info.getChange(parentChg.getParent());
        }
        return false;
    }

    public void releaseAnimSurfaces() {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            Change c = this.mChanges.get(i);
            if (c.mSnapshot != null) {
                c.mSnapshot.release();
                c.mSnapshot = null;
            }
            if (c.getMwMoveAnimLeash() != null) {
                c.getMwMoveAnimLeash().release();
                c.setMwMoveAnimLeash(null);
            }
        }
        for (int i2 = 0; i2 < this.mRoots.size(); i2++) {
            this.mRoots.get(i2).mLeash.release();
        }
    }

    public void releaseAllSurfaces() {
        releaseAnimSurfaces();
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            this.mChanges.get(i).getLeash().release();
            if (this.mChanges.get(i).getVideoParentSc() != null) {
                this.mChanges.get(i).getVideoParentSc().release();
            }
        }
    }

    public void setUnreleasedWarningCallSiteForAllSurfaces(String callsite) {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            this.mChanges.get(i).getLeash().setUnreleasedWarningCallSite(callsite);
        }
    }

    public TransitionInfo localRemoteCopy() {
        TransitionInfo out = new TransitionInfo(this.mType, this.mFlags);
        out.mTrack = this.mTrack;
        out.mDebugId = this.mDebugId;
        out.mStartFromHome = this.mStartFromHome;
        out.mSkipBlurWallpaper = this.mSkipBlurWallpaper;
        out.mCanAbortByRecents = this.mCanAbortByRecents;
        for (int i = 0; i < this.mChanges.size(); i++) {
            out.mChanges.add(this.mChanges.get(i).localRemoteCopy());
        }
        for (int i2 = 0; i2 < this.mRoots.size(); i2++) {
            out.mRoots.add(this.mRoots.get(i2).localRemoteCopy());
        }
        out.mOptions = this.mOptions;
        return out;
    }

    public static final class Change implements Parcelable {
        public static final Parcelable.Creator<Change> CREATOR = new Parcelable.Creator<Change>() { // from class: android.window.TransitionInfo.Change.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Change createFromParcel(Parcel in) {
                return new Change(in);
            }

            @Override // android.os.Parcelable.Creator
            public Change[] newArray(int size) {
                return new Change[size];
            }
        };
        public boolean displayChangePip;
        private ComponentName mActivityComponent;
        private boolean mAllowEnterPip;
        private WindowAnimBoostManager.WindowAnimBoostInfo mAnimBoostInfo;
        private float mAnimCornerRadius;
        private AnimationOptions mAnimationOptions;
        private int mBackgroundColor;
        private final WindowContainerToken mContainer;
        private int mEmbeddingFlags;
        private final Rect mEndAbsBounds;
        private int mEndDisplayId;
        private int mEndFixedRotation;
        private final Point mEndRelOffset;
        private int mEndRotation;
        private int mFlags;
        private float mFreeFormScale;
        private boolean mInVisibleBehindStartingSurface;
        private boolean mInVivoFreeform;
        private boolean mIsMwRtl;
        private boolean mIsOnHome;
        private boolean mIsSkipForSplitHover;
        private boolean mIsVideoInFold;
        private WindowContainerToken mLastParent;
        private int mLastWindowingMode;
        private SurfaceControl mLeash;
        private int mMode;
        private int mMwFlags;
        private int mMwMode;
        private SurfaceControl mMwMoveAnimLeash;
        private boolean mNoRotationAnim;
        private WindowContainerToken mParent;
        private SurfaceControl mParentScForVideoAppTask;
        private int mRotationAnimation;
        private SurfaceControl mSnapshot;
        private boolean mSnapshotContainsHdrLayers;
        private float mSnapshotLuma;
        private final Rect mStartAbsBounds;
        private int mStartDisplayId;
        private int mStartRotation;
        private SurfaceControl mStartingSurface;
        private ActivityManager.RunningTaskInfo mTaskInfo;
        private int mUnfoldSplitScreenOrientation;
        private Rect mVideoEndRect;
        private Rect mVideoStartRect;
        private boolean mVivoAnimSupport;
        private int mVivoFlags;
        private Bundle mVivoFreeformChangeState;
        private int mVivoVideoAnimHint;
        private int mVivoVideoAnimLeashLayer;
        private int mWallpaperType;

        /* synthetic */ Change(Parcel parcel, ChangeIA changeIA) {
            this(parcel);
        }

        public Change(WindowContainerToken container, SurfaceControl leash, SurfaceControl startingSurface) {
            this.mMode = 0;
            this.mLastWindowingMode = 0;
            this.mIsSkipForSplitHover = false;
            this.mMwMode = 0;
            this.mIsMwRtl = false;
            this.mMwMoveAnimLeash = null;
            this.mVivoFreeformChangeState = new Bundle();
            this.mFreeFormScale = 1.0f;
            this.mInVivoFreeform = false;
            this.mVivoFlags = 0;
            this.mFlags = 0;
            this.mMwFlags = 0;
            this.mEmbeddingFlags = 0;
            this.mStartAbsBounds = new Rect();
            this.mEndAbsBounds = new Rect();
            this.mEndRelOffset = new Point();
            this.mTaskInfo = null;
            this.mStartDisplayId = -1;
            this.mEndDisplayId = -1;
            this.mStartRotation = -1;
            this.mEndRotation = -1;
            this.mEndFixedRotation = -1;
            this.mRotationAnimation = -1;
            this.mSnapshot = null;
            this.mActivityComponent = null;
            this.mAnimationOptions = null;
            this.mAnimBoostInfo = null;
            this.displayChangePip = false;
            this.mVivoVideoAnimHint = -1;
            this.mVivoAnimSupport = true;
            this.mVideoStartRect = new Rect();
            this.mVideoEndRect = new Rect();
            this.mParentScForVideoAppTask = null;
            this.mIsVideoInFold = false;
            this.mInVisibleBehindStartingSurface = false;
            this.mNoRotationAnim = false;
            this.mWallpaperType = 0;
            this.mContainer = container;
            this.mLeash = leash;
            this.mStartingSurface = startingSurface;
        }

        public Change(WindowContainerToken container, SurfaceControl leash) {
            this.mMode = 0;
            this.mLastWindowingMode = 0;
            this.mIsSkipForSplitHover = false;
            this.mMwMode = 0;
            this.mIsMwRtl = false;
            this.mMwMoveAnimLeash = null;
            this.mVivoFreeformChangeState = new Bundle();
            this.mFreeFormScale = 1.0f;
            this.mInVivoFreeform = false;
            this.mVivoFlags = 0;
            this.mFlags = 0;
            this.mMwFlags = 0;
            this.mEmbeddingFlags = 0;
            this.mStartAbsBounds = new Rect();
            this.mEndAbsBounds = new Rect();
            this.mEndRelOffset = new Point();
            this.mTaskInfo = null;
            this.mStartDisplayId = -1;
            this.mEndDisplayId = -1;
            this.mStartRotation = -1;
            this.mEndRotation = -1;
            this.mEndFixedRotation = -1;
            this.mRotationAnimation = -1;
            this.mSnapshot = null;
            this.mActivityComponent = null;
            this.mAnimationOptions = null;
            this.mAnimBoostInfo = null;
            this.displayChangePip = false;
            this.mVivoVideoAnimHint = -1;
            this.mVivoAnimSupport = true;
            this.mVideoStartRect = new Rect();
            this.mVideoEndRect = new Rect();
            this.mParentScForVideoAppTask = null;
            this.mIsVideoInFold = false;
            this.mInVisibleBehindStartingSurface = false;
            this.mNoRotationAnim = false;
            this.mWallpaperType = 0;
            this.mContainer = container;
            this.mLeash = leash;
        }

        private Change(Parcel in) {
            this.mMode = 0;
            this.mLastWindowingMode = 0;
            this.mIsSkipForSplitHover = false;
            this.mMwMode = 0;
            this.mIsMwRtl = false;
            this.mMwMoveAnimLeash = null;
            this.mVivoFreeformChangeState = new Bundle();
            this.mFreeFormScale = 1.0f;
            this.mInVivoFreeform = false;
            this.mVivoFlags = 0;
            this.mFlags = 0;
            this.mMwFlags = 0;
            this.mEmbeddingFlags = 0;
            this.mStartAbsBounds = new Rect();
            this.mEndAbsBounds = new Rect();
            this.mEndRelOffset = new Point();
            this.mTaskInfo = null;
            this.mStartDisplayId = -1;
            this.mEndDisplayId = -1;
            this.mStartRotation = -1;
            this.mEndRotation = -1;
            this.mEndFixedRotation = -1;
            this.mRotationAnimation = -1;
            this.mSnapshot = null;
            this.mActivityComponent = null;
            this.mAnimationOptions = null;
            this.mAnimBoostInfo = null;
            this.displayChangePip = false;
            this.mVivoVideoAnimHint = -1;
            this.mVivoAnimSupport = true;
            this.mVideoStartRect = new Rect();
            this.mVideoEndRect = new Rect();
            this.mParentScForVideoAppTask = null;
            this.mIsVideoInFold = false;
            this.mInVisibleBehindStartingSurface = false;
            this.mNoRotationAnim = false;
            this.mWallpaperType = 0;
            this.mContainer = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mParent = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mLastParent = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mLeash = new SurfaceControl();
            this.mLeash.readFromParcel(in);
            this.mMode = in.readInt();
            this.mMwMode = in.readInt();
            this.mIsMwRtl = in.readBoolean();
            this.mMwMoveAnimLeash = (SurfaceControl) in.readTypedObject(SurfaceControl.CREATOR);
            if (this.mMwMoveAnimLeash != null) {
                this.mMwMoveAnimLeash.setUnreleasedWarningCallSite("MwMoveAnimLeash");
            }
            this.mIsSkipForSplitHover = in.readBoolean();
            this.mVivoFreeformChangeState = in.readBundle();
            this.mFreeFormScale = in.readFloat();
            this.mInVivoFreeform = in.readBoolean();
            this.mFlags = in.readInt();
            this.mMwFlags = in.readInt();
            this.mEmbeddingFlags = in.readInt();
            this.mStartAbsBounds.readFromParcel(in);
            this.mEndAbsBounds.readFromParcel(in);
            this.mEndRelOffset.readFromParcel(in);
            this.mTaskInfo = (ActivityManager.RunningTaskInfo) in.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
            this.mAllowEnterPip = in.readBoolean();
            this.mStartDisplayId = in.readInt();
            this.mEndDisplayId = in.readInt();
            this.mStartRotation = in.readInt();
            this.mEndRotation = in.readInt();
            this.mEndFixedRotation = in.readInt();
            this.mRotationAnimation = in.readInt();
            this.mBackgroundColor = in.readInt();
            this.mSnapshot = (SurfaceControl) in.readTypedObject(SurfaceControl.CREATOR);
            this.mSnapshotLuma = in.readFloat();
            this.mActivityComponent = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mAnimationOptions = (AnimationOptions) in.readTypedObject(AnimationOptions.CREATOR);
            this.mStartingSurface = (SurfaceControl) in.readTypedObject(SurfaceControl.CREATOR);
            if (this.mStartingSurface != null) {
                this.mStartingSurface.setUnreleasedWarningCallSite("mStartingSurface");
            }
            this.mIsOnHome = in.readBoolean();
            this.mVivoFlags = in.readInt();
            this.mNoRotationAnim = in.readBoolean();
            this.mLastWindowingMode = in.readInt();
            this.mUnfoldSplitScreenOrientation = in.readInt();
            this.mSnapshotContainsHdrLayers = in.readBoolean();
            this.mAnimBoostInfo = (WindowAnimBoostManager.WindowAnimBoostInfo) in.readTypedObject(WindowAnimBoostManager.WindowAnimBoostInfo.CREATOR);
            this.mVivoVideoAnimHint = in.readInt();
            this.mVivoVideoAnimLeashLayer = in.readInt();
            this.mVivoAnimSupport = in.readBoolean();
            this.mVideoStartRect.readFromParcel(in);
            this.mVideoEndRect.readFromParcel(in);
            this.mParentScForVideoAppTask = (SurfaceControl) in.readTypedObject(SurfaceControl.CREATOR);
            if (this.mParentScForVideoAppTask != null) {
                this.mParentScForVideoAppTask.setUnreleasedWarningCallSite("ParentScForVideoAppTask");
            }
            this.mIsVideoInFold = in.readBoolean();
            this.mWallpaperType = in.readInt();
            this.mInVisibleBehindStartingSurface = in.readBoolean();
        }

        public Change localRemoteCopy() {
            Change out = new Change(this.mContainer, new SurfaceControl(this.mLeash, "localRemote"));
            out.mParent = this.mParent;
            out.mLastParent = this.mLastParent;
            out.mMode = this.mMode;
            out.mMwMode = this.mMwMode;
            out.mIsMwRtl = this.mIsMwRtl;
            out.mMwMoveAnimLeash = this.mMwMoveAnimLeash;
            out.mIsSkipForSplitHover = this.mIsSkipForSplitHover;
            out.mVivoFreeformChangeState = new Bundle(this.mVivoFreeformChangeState);
            out.mFreeFormScale = this.mFreeFormScale;
            out.mInVivoFreeform = this.mInVivoFreeform;
            out.mFlags = this.mFlags;
            out.mMwFlags = this.mMwFlags;
            out.mEmbeddingFlags = this.mEmbeddingFlags;
            out.mStartAbsBounds.set(this.mStartAbsBounds);
            out.mEndAbsBounds.set(this.mEndAbsBounds);
            out.mEndRelOffset.set(this.mEndRelOffset);
            out.mTaskInfo = this.mTaskInfo;
            out.mAllowEnterPip = this.mAllowEnterPip;
            out.mStartDisplayId = this.mStartDisplayId;
            out.mEndDisplayId = this.mEndDisplayId;
            out.mStartRotation = this.mStartRotation;
            out.mEndRotation = this.mEndRotation;
            out.mEndFixedRotation = this.mEndFixedRotation;
            out.mRotationAnimation = this.mRotationAnimation;
            out.mBackgroundColor = this.mBackgroundColor;
            out.mSnapshot = this.mSnapshot != null ? new SurfaceControl(this.mSnapshot, "localRemote") : null;
            out.mSnapshotLuma = this.mSnapshotLuma;
            out.mActivityComponent = this.mActivityComponent;
            out.mAnimationOptions = this.mAnimationOptions;
            out.mIsOnHome = this.mIsOnHome;
            out.mVivoFlags = this.mVivoFlags;
            out.mNoRotationAnim = this.mNoRotationAnim;
            out.mLastWindowingMode = this.mLastWindowingMode;
            out.mUnfoldSplitScreenOrientation = this.mUnfoldSplitScreenOrientation;
            out.mAnimCornerRadius = this.mAnimCornerRadius;
            out.mSnapshotContainsHdrLayers = this.mSnapshotContainsHdrLayers;
            out.mAnimBoostInfo = this.mAnimBoostInfo;
            out.mVivoVideoAnimHint = this.mVivoVideoAnimHint;
            out.mVivoVideoAnimLeashLayer = this.mVivoVideoAnimLeashLayer;
            out.mVivoAnimSupport = this.mVivoAnimSupport;
            out.mVideoStartRect.set(this.mVideoStartRect);
            out.mVideoEndRect.set(this.mVideoEndRect);
            out.mParentScForVideoAppTask = this.mParentScForVideoAppTask;
            out.mIsVideoInFold = this.mIsVideoInFold;
            out.mWallpaperType = this.mWallpaperType;
            return out;
        }

        public void setParent(WindowContainerToken parent) {
            this.mParent = parent;
        }

        public void setLastParent(WindowContainerToken lastParent) {
            this.mLastParent = lastParent;
        }

        public void setLeash(SurfaceControl leash) {
            this.mLeash = (SurfaceControl) Objects.requireNonNull(leash);
        }

        public void setMode(int mode) {
            this.mMode = mode;
        }

        public void setMwMode(int mwMode) {
            this.mMwMode = mwMode;
        }

        public int getMwMode() {
            return this.mMwMode;
        }

        public void setMwRtl(boolean rtl) {
            this.mIsMwRtl = rtl;
        }

        public boolean isMwRtl() {
            return this.mIsMwRtl;
        }

        public void setMwMoveAnimLeash(SurfaceControl leash) {
            this.mMwMoveAnimLeash = leash;
        }

        public SurfaceControl getMwMoveAnimLeash() {
            return this.mMwMoveAnimLeash;
        }

        public void setSkipForSplitHover(boolean isSkip) {
            this.mIsSkipForSplitHover = isSkip;
        }

        public boolean getSkipForSplitHover() {
            return this.mIsSkipForSplitHover;
        }

        public void setFlags(int flags) {
            this.mFlags = flags;
        }

        public void setVivoFreeformChangeState(Bundle state) {
            this.mVivoFreeformChangeState = state;
        }

        public Bundle getVivoFreeformChangeState() {
            return this.mVivoFreeformChangeState;
        }

        public void setFreeFormScale(float scale) {
            this.mFreeFormScale = scale;
        }

        public float getFreeFormScale() {
            return this.mFreeFormScale;
        }

        public void setInVivoFreeform(boolean inVivoFreeform) {
            this.mInVivoFreeform = inVivoFreeform;
        }

        public boolean isInVivoFreeform() {
            return this.mInVivoFreeform;
        }

        public void setMwFlags(int mwFlags) {
            this.mMwFlags = mwFlags;
        }

        public void setAnimBoostInfo(WindowAnimBoostManager.WindowAnimBoostInfo animBoostInfo) {
            this.mAnimBoostInfo = animBoostInfo;
        }

        public WindowAnimBoostManager.WindowAnimBoostInfo getAnimBoostInfo() {
            return this.mAnimBoostInfo;
        }

        public void setEmbeddingFlags(int embeddingFlags) {
            this.mEmbeddingFlags = embeddingFlags;
        }

        public void setStartAbsBounds(Rect rect) {
            this.mStartAbsBounds.set(rect);
        }

        public void setEndAbsBounds(Rect rect) {
            this.mEndAbsBounds.set(rect);
        }

        public void setEndRelOffset(int left, int top) {
            this.mEndRelOffset.set(left, top);
        }

        public void setTaskInfo(ActivityManager.RunningTaskInfo taskInfo) {
            this.mTaskInfo = taskInfo;
        }

        public void setAllowEnterPip(boolean allowEnterPip) {
            this.mAllowEnterPip = allowEnterPip;
        }

        public void setDisplayId(int start, int end) {
            this.mStartDisplayId = start;
            this.mEndDisplayId = end;
        }

        public void setRotation(int start, int end) {
            this.mStartRotation = start;
            this.mEndRotation = end;
        }

        public void setEndFixedRotation(int endFixedRotation) {
            this.mEndFixedRotation = endFixedRotation;
        }

        public void setRotationAnimation(int anim) {
            this.mRotationAnimation = anim;
        }

        public void setBackgroundColor(int backgroundColor) {
            this.mBackgroundColor = backgroundColor;
        }

        public void setSnapshot(SurfaceControl snapshot, float luma) {
            this.mSnapshot = snapshot;
            this.mSnapshotLuma = luma;
        }

        public void setActivityComponent(ComponentName component) {
            this.mActivityComponent = component;
        }

        public void setAnimationOptions(AnimationOptions options) {
            if (!Flags.moveAnimationOptionsToChange()) {
                return;
            }
            this.mAnimationOptions = options;
        }

        public WindowContainerToken getContainer() {
            return this.mContainer;
        }

        public WindowContainerToken getParent() {
            return this.mParent;
        }

        public WindowContainerToken getLastParent() {
            return this.mLastParent;
        }

        public int getMode() {
            return this.mMode;
        }

        public int getFlags() {
            return this.mFlags;
        }

        public boolean hasFlags(int flags) {
            return (this.mFlags & flags) != 0;
        }

        public int getMwFlags() {
            return this.mMwFlags;
        }

        public boolean hasMwFlags(int mwFlags) {
            return (this.mMwFlags & mwFlags) != 0;
        }

        public int getEmbeddingFlags() {
            return this.mEmbeddingFlags;
        }

        public boolean hasEmbeddingFlags(int embeddingFlags) {
            return (this.mEmbeddingFlags & embeddingFlags) != 0;
        }

        public boolean hasAllFlags(int flags) {
            return (this.mFlags & flags) == flags;
        }

        public Rect getStartAbsBounds() {
            return this.mStartAbsBounds;
        }

        public Rect getEndAbsBounds() {
            return this.mEndAbsBounds;
        }

        public Point getEndRelOffset() {
            return this.mEndRelOffset;
        }

        public SurfaceControl getLeash() {
            return this.mLeash;
        }

        public SurfaceControl getStartingSurface() {
            return this.mStartingSurface;
        }

        public ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.mTaskInfo;
        }

        public boolean isAllowEnterPip() {
            return this.mAllowEnterPip;
        }

        public int getStartDisplayId() {
            return this.mStartDisplayId;
        }

        public int getEndDisplayId() {
            return this.mEndDisplayId;
        }

        public int getStartRotation() {
            return this.mStartRotation;
        }

        public int getEndRotation() {
            return this.mEndRotation;
        }

        public int getEndFixedRotation() {
            return this.mEndFixedRotation;
        }

        public int getRotationAnimation() {
            return this.mRotationAnimation;
        }

        public int getBackgroundColor() {
            return this.mBackgroundColor;
        }

        public SurfaceControl getSnapshot() {
            return this.mSnapshot;
        }

        public float getSnapshotLuma() {
            return this.mSnapshotLuma;
        }

        public ComponentName getActivityComponent() {
            return this.mActivityComponent;
        }

        public AnimationOptions getAnimationOptions() {
            return this.mAnimationOptions;
        }

        public void setIsOnHome(boolean onHome) {
            this.mIsOnHome = onHome;
        }

        public void setVivoVideoAnimHint(int animHint) {
            this.mVivoVideoAnimHint = animHint;
        }

        public int getVivoVideoAnimHint() {
            return this.mVivoVideoAnimHint;
        }

        public void setVivoAnimSupport(boolean support) {
            this.mVivoAnimSupport = support;
        }

        public boolean getVivoAnimSupport() {
            return this.mVivoAnimSupport;
        }

        public void setVideoRect(Rect startRect, Rect endRect) {
            this.mVideoStartRect.set(startRect);
            this.mVideoEndRect.set(endRect);
        }

        public Rect getVideoStartRect() {
            return this.mVideoStartRect;
        }

        public Rect getVideoEndRect() {
            return this.mVideoEndRect;
        }

        public void setVideoAnimleashLayer(int layer) {
            this.mVivoVideoAnimLeashLayer = layer;
        }

        public int getVideoAnimLeashLayer() {
            return this.mVivoVideoAnimLeashLayer;
        }

        public void setVideoParentSc(SurfaceControl sc) {
            this.mParentScForVideoAppTask = sc;
        }

        public SurfaceControl getVideoParentSc() {
            return this.mParentScForVideoAppTask;
        }

        public void setVideoInFold(boolean bool) {
            this.mIsVideoInFold = bool;
        }

        public boolean getIsVideoInFold() {
            return this.mIsVideoInFold;
        }

        public boolean getIsOnHome() {
            return this.mIsOnHome;
        }

        public void setVivoFlags(int flags) {
            this.mVivoFlags = flags;
        }

        public int getVivoFlags() {
            return this.mVivoFlags;
        }

        public void setInVisibleBehindStartingSurface(boolean visible) {
            this.mInVisibleBehindStartingSurface = visible;
        }

        public boolean isInVisibleBehindStartingSurface() {
            return this.mInVisibleBehindStartingSurface;
        }

        public void setNoRotationAnim(boolean noRotationAnim) {
            this.mNoRotationAnim = noRotationAnim;
        }

        public boolean getNoRotationAnim() {
            return this.mNoRotationAnim;
        }

        public void setLastWindowingMode(int windowingMode) {
            this.mLastWindowingMode = windowingMode;
        }

        public int getLastWindowingMode() {
            return this.mLastWindowingMode;
        }

        public void setAnimCornerRadius(float animCornerRadius) {
            this.mAnimCornerRadius = animCornerRadius;
        }

        public float getAnimCornerRadius() {
            return this.mAnimCornerRadius;
        }

        public void setUnfoldSplitScreenOrientation(int unfoldSplitScreenOrientation) {
            this.mUnfoldSplitScreenOrientation = unfoldSplitScreenOrientation;
        }

        public int getUnfoldSplitScreenOrientation() {
            return this.mUnfoldSplitScreenOrientation;
        }

        public void setSnapshotContainsHdrLayers(boolean containsHdrLayers) {
            this.mSnapshotContainsHdrLayers = containsHdrLayers;
        }

        public boolean snapshotContainsHdrLayers() {
            return this.mSnapshotContainsHdrLayers;
        }

        public void setWallpaperType(int type) {
            this.mWallpaperType = type;
        }

        public int getWallpaperType() {
            return this.mWallpaperType;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedObject(this.mContainer, flags);
            dest.writeTypedObject(this.mParent, flags);
            dest.writeTypedObject(this.mLastParent, flags);
            this.mLeash.writeToParcel(dest, flags);
            dest.writeInt(this.mMode);
            dest.writeInt(this.mMwMode);
            dest.writeBoolean(this.mIsMwRtl);
            dest.writeTypedObject(this.mMwMoveAnimLeash, 0);
            dest.writeBoolean(this.mIsSkipForSplitHover);
            dest.writeBundle(this.mVivoFreeformChangeState);
            dest.writeFloat(this.mFreeFormScale);
            dest.writeBoolean(this.mInVivoFreeform);
            dest.writeInt(this.mFlags);
            dest.writeInt(this.mMwFlags);
            dest.writeInt(this.mEmbeddingFlags);
            this.mStartAbsBounds.writeToParcel(dest, flags);
            this.mEndAbsBounds.writeToParcel(dest, flags);
            this.mEndRelOffset.writeToParcel(dest, flags);
            dest.writeTypedObject(this.mTaskInfo, flags);
            dest.writeBoolean(this.mAllowEnterPip);
            dest.writeInt(this.mStartDisplayId);
            dest.writeInt(this.mEndDisplayId);
            dest.writeInt(this.mStartRotation);
            dest.writeInt(this.mEndRotation);
            dest.writeInt(this.mEndFixedRotation);
            dest.writeInt(this.mRotationAnimation);
            dest.writeInt(this.mBackgroundColor);
            dest.writeTypedObject(this.mSnapshot, flags);
            dest.writeFloat(this.mSnapshotLuma);
            dest.writeTypedObject(this.mActivityComponent, flags);
            dest.writeTypedObject(this.mAnimationOptions, flags);
            dest.writeTypedObject(this.mStartingSurface, 0);
            dest.writeBoolean(this.mIsOnHome);
            dest.writeInt(this.mVivoFlags);
            dest.writeBoolean(this.mNoRotationAnim);
            dest.writeInt(this.mLastWindowingMode);
            dest.writeInt(this.mUnfoldSplitScreenOrientation);
            dest.writeBoolean(this.mSnapshotContainsHdrLayers);
            dest.writeTypedObject(this.mAnimBoostInfo, flags);
            dest.writeInt(this.mVivoVideoAnimHint);
            dest.writeInt(this.mVivoVideoAnimLeashLayer);
            dest.writeBoolean(this.mVivoAnimSupport);
            this.mVideoStartRect.writeToParcel(dest, flags);
            this.mVideoEndRect.writeToParcel(dest, flags);
            dest.writeTypedObject(this.mParentScForVideoAppTask, 0);
            dest.writeBoolean(this.mIsVideoInFold);
            dest.writeInt(this.mWallpaperType);
            dest.writeBoolean(this.mInVisibleBehindStartingSurface);
        }

        /* renamed from: android.window.TransitionInfo$Change$1 */
        class AnonymousClass1 implements Parcelable.Creator<Change> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Change createFromParcel(Parcel in) {
                return new Change(in);
            }

            @Override // android.os.Parcelable.Creator
            public Change[] newArray(int size) {
                return new Change[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            sb.append(this.mContainer);
            sb.append(" m=");
            sb.append(TransitionInfo.modeToString(this.mMode));
            if (this.mMwMode != 0) {
                sb.append(" mw =");
                sb.append(TransitionInfo.mwModeToString(this.mMwMode));
                sb.append(" mwrtl =");
                sb.append(this.mIsMwRtl);
                if (this.mMwMoveAnimLeash != null) {
                    sb.append(" mwleash=");
                }
                sb.append(this.mMwMoveAnimLeash);
            }
            sb.append(" fs=");
            sb.append(this.mFreeFormScale);
            if (this.mInVivoFreeform) {
                sb.append(" vfreeform=");
                sb.append(this.mInVivoFreeform);
                sb.append(" mVivoFreeformChangeState=");
                sb.append(this.mVivoFreeformChangeState);
            }
            sb.append(" f=");
            sb.append(TransitionInfo.flagsToString(this.mFlags));
            if (this.mMwFlags != 0) {
                sb.append(" mwFlag=");
                sb.append(TransitionInfo.mwFlagsToString(this.mMwFlags));
            }
            sb.append(" vivof=");
            sb.append(TransitionInfo.vivoFlagsToString(this.mVivoFlags));
            if (this.mEmbeddingFlags != 0) {
                sb.append(" aeF=");
                sb.append(TransitionInfo.embeddingFlagsToString(this.mEmbeddingFlags));
            }
            if (this.mParent != null) {
                sb.append(" p=");
                sb.append(this.mParent);
            }
            if (this.mLeash != null) {
                sb.append(" leash=");
                sb.append(this.mLeash);
            }
            sb.append(" sb=");
            sb.append(this.mStartAbsBounds);
            sb.append(" eb=");
            sb.append(this.mEndAbsBounds);
            if (this.mEndRelOffset.x != 0 || this.mEndRelOffset.y != 0) {
                sb.append(" eo=");
                sb.append(this.mEndRelOffset);
            }
            sb.append(" d=");
            if (this.mStartDisplayId != this.mEndDisplayId) {
                sb.append(this.mStartDisplayId).append(Session.SUBSESSION_SEPARATION_CHAR);
            }
            sb.append(this.mEndDisplayId);
            if (this.mStartRotation != this.mEndRotation) {
                sb.append(" r=");
                sb.append(this.mStartRotation);
                sb.append(Session.SUBSESSION_SEPARATION_CHAR);
                sb.append(this.mEndRotation);
                sb.append(ShortcutConstants.SERVICES_SEPARATOR);
                sb.append(this.mRotationAnimation);
            }
            if (this.mEndFixedRotation != -1) {
                sb.append(" endFixedRotation=");
                sb.append(this.mEndFixedRotation);
            }
            if (this.mBackgroundColor != 0) {
                sb.append(" bc=").append(Integer.toHexString(this.mBackgroundColor));
            }
            if (this.mSnapshot != null) {
                sb.append(" snapshot=");
                sb.append(this.mSnapshot);
            }
            if (this.mLastParent != null) {
                sb.append(" lastParent=");
                sb.append(this.mLastParent);
            }
            if (this.mActivityComponent != null) {
                sb.append(" component=");
                sb.append(this.mActivityComponent.flattenToShortString());
            }
            if (this.mTaskInfo != null) {
                sb.append(" taskParent=");
                sb.append(this.mTaskInfo.parentTaskId);
            }
            if (this.mAnimationOptions != null) {
                sb.append(" opt=").append(this.mAnimationOptions);
            }
            if (this.mIsOnHome) {
                sb.append(" isOnHome=");
                sb.append(this.mIsOnHome);
            }
            if (this.mNoRotationAnim) {
                sb.append(" mNoRotationAnim=");
                sb.append(this.mNoRotationAnim);
            }
            sb.append(" lastWindowMode= ");
            sb.append(WindowConfiguration.windowingModeToString(this.mLastWindowingMode));
            if (this.mUnfoldSplitScreenOrientation != 0) {
                sb.append(" unfoldSplitScreenOrientation=");
                sb.append(this.mUnfoldSplitScreenOrientation);
            }
            if (this.mAnimBoostInfo != null) {
                sb.append(" animBoostInfo=");
                sb.append(this.mAnimBoostInfo);
            }
            if (this.mVivoVideoAnimHint != -1) {
                sb.append(" vivoVideoAnimHint=");
                sb.append(this.mVivoVideoAnimHint);
                sb.append(" videosr=");
                sb.append(this.mVideoStartRect);
                sb.append(" videoer=");
                sb.append(this.mVideoEndRect);
                if (this.mParentScForVideoAppTask != null) {
                    sb.append(" parentScForVideo=");
                    sb.append(this.mParentScForVideoAppTask);
                    sb.append(" vivoVideoAnimLeashLayer=");
                    sb.append(this.mVivoVideoAnimLeashLayer);
                }
            }
            sb.append(" invisibleBehindStartingSurface=");
            sb.append(this.mInVisibleBehindStartingSurface);
            sb.append('}');
            return sb.toString();
        }
    }

    public static final class AnimationOptions implements Parcelable {
        public static final Parcelable.Creator<AnimationOptions> CREATOR = new Parcelable.Creator<AnimationOptions>() { // from class: android.window.TransitionInfo.AnimationOptions.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public AnimationOptions createFromParcel(Parcel in) {
                return new AnimationOptions(in);
            }

            @Override // android.os.Parcelable.Creator
            public AnimationOptions[] newArray(int size) {
                return new AnimationOptions[size];
            }
        };
        public static final int DEFAULT_ANIMATION_RESOURCES_ID = -1;
        private boolean mAnimateExit;
        private int mAnimations;
        private int mBackgroundColor;
        private int mChangeResId;
        private CustomActivityTransition mCustomActivityCloseTransition;
        private CustomActivityTransition mCustomActivityOpenTransition;
        private int mEnterResId;
        private int mExitResId;
        private boolean mOverrideTaskTransition;
        private String mPackageName;
        private HardwareBuffer mThumbnail;
        private final Rect mTransitionBounds;
        private int mType;

        /* synthetic */ AnimationOptions(Parcel parcel, AnimationOptionsIA animationOptionsIA) {
            this(parcel);
        }

        private AnimationOptions(int type) {
            this.mEnterResId = -1;
            this.mChangeResId = -1;
            this.mExitResId = -1;
            this.mTransitionBounds = new Rect();
            this.mType = type;
        }

        private AnimationOptions(Parcel in) {
            this.mEnterResId = -1;
            this.mChangeResId = -1;
            this.mExitResId = -1;
            this.mTransitionBounds = new Rect();
            this.mType = in.readInt();
            this.mEnterResId = in.readInt();
            this.mChangeResId = in.readInt();
            this.mExitResId = in.readInt();
            this.mBackgroundColor = in.readInt();
            this.mOverrideTaskTransition = in.readBoolean();
            this.mPackageName = in.readString();
            this.mTransitionBounds.readFromParcel(in);
            this.mThumbnail = (HardwareBuffer) in.readTypedObject(HardwareBuffer.CREATOR);
            this.mAnimations = in.readInt();
            this.mCustomActivityOpenTransition = (CustomActivityTransition) in.readTypedObject(CustomActivityTransition.CREATOR);
            this.mCustomActivityCloseTransition = (CustomActivityTransition) in.readTypedObject(CustomActivityTransition.CREATOR);
            this.mAnimateExit = in.readBoolean();
        }

        public static AnimationOptions makeCommonAnimOptions(String packageName) {
            AnimationOptions options = new AnimationOptions(14);
            options.mPackageName = packageName;
            return options;
        }

        public static AnimationOptions makeAnimOptionsFromLayoutParameters(WindowManager.LayoutParams lp) {
            AnimationOptions options = new AnimationOptions(14);
            options.mPackageName = lp.packageName;
            options.mAnimations = lp.windowAnimations;
            return options;
        }

        public void addOptionsFromLayoutParameters(WindowManager.LayoutParams lp) {
            this.mAnimations = lp.windowAnimations;
        }

        public void addCustomActivityTransition(boolean isOpen, int enterResId, int exitResId, int backgroundColor) {
            CustomActivityTransition customTransition = isOpen ? this.mCustomActivityOpenTransition : this.mCustomActivityCloseTransition;
            if (customTransition == null) {
                customTransition = new CustomActivityTransition();
                if (isOpen) {
                    this.mCustomActivityOpenTransition = customTransition;
                } else {
                    this.mCustomActivityCloseTransition = customTransition;
                }
            }
            customTransition.addCustomActivityTransition(enterResId, exitResId, backgroundColor);
        }

        public static AnimationOptions makeCustomAnimOptions(String packageName, int enterResId, int exitResId, int backgroundColor, boolean overrideTaskTransition) {
            return makeCustomAnimOptions(packageName, enterResId, -1, exitResId, backgroundColor, overrideTaskTransition);
        }

        public static AnimationOptions makeCustomAnimOptions(String packageName, int enterResId, int changeResId, int exitResId, int backgroundColor, boolean overrideTaskTransition) {
            AnimationOptions options = new AnimationOptions(1);
            options.mPackageName = packageName;
            options.mEnterResId = enterResId;
            options.mChangeResId = changeResId;
            options.mExitResId = exitResId;
            options.mBackgroundColor = backgroundColor;
            options.mOverrideTaskTransition = overrideTaskTransition;
            return options;
        }

        public static AnimationOptions makeClipRevealAnimOptions(int startX, int startY, int width, int height) {
            AnimationOptions options = new AnimationOptions(11);
            options.mTransitionBounds.set(startX, startY, startX + width, startY + height);
            return options;
        }

        public static AnimationOptions makeScaleUpAnimOptions(int startX, int startY, int width, int height) {
            AnimationOptions options = new AnimationOptions(2);
            options.mTransitionBounds.set(startX, startY, startX + width, startY + height);
            return options;
        }

        public static AnimationOptions makeThumbnailAnimOptions(HardwareBuffer srcThumb, int startX, int startY, boolean scaleUp) {
            AnimationOptions options = new AnimationOptions(scaleUp ? 3 : 4);
            options.mTransitionBounds.set(startX, startY, startX, startY);
            options.mThumbnail = srcThumb;
            return options;
        }

        public static AnimationOptions makeVivoThumbnailAnimOptions(HardwareBuffer srcThumb, int startX, int startY, boolean scaleUp, boolean animateExit, IRemoteCallback animateCallback) {
            AnimationOptions options = new AnimationOptions(scaleUp ? 1009 : 1010);
            options.mTransitionBounds.set(startX, startY, startX, startY);
            options.mThumbnail = srcThumb;
            options.mAnimateExit = animateExit;
            return options;
        }

        public boolean getAnimateExit() {
            return this.mAnimateExit;
        }

        public static AnimationOptions makeVivoThumbnailFromLauncher(int startX, int startY, int width, int height) {
            AnimationOptions options = new AnimationOptions(50);
            options.mTransitionBounds.set(startX, startY, startX + width, startY + height);
            return options;
        }

        public static AnimationOptions makeCrossProfileAnimOptions() {
            AnimationOptions options = new AnimationOptions(12);
            return options;
        }

        public static AnimationOptions makeSceneTransitionAnimOptions() {
            AnimationOptions options = new AnimationOptions(5);
            return options;
        }

        public int getType() {
            return this.mType;
        }

        public int getEnterResId() {
            return this.mEnterResId;
        }

        public int getChangeResId() {
            return this.mChangeResId;
        }

        public int getExitResId() {
            return this.mExitResId;
        }

        public int getBackgroundColor() {
            return this.mBackgroundColor;
        }

        public boolean getOverrideTaskTransition() {
            return this.mOverrideTaskTransition;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public Rect getTransitionBounds() {
            return this.mTransitionBounds;
        }

        public HardwareBuffer getThumbnail() {
            return this.mThumbnail;
        }

        public int getAnimations() {
            return this.mAnimations;
        }

        public CustomActivityTransition getCustomActivityTransition(boolean open) {
            return open ? this.mCustomActivityOpenTransition : this.mCustomActivityCloseTransition;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mType);
            dest.writeInt(this.mEnterResId);
            dest.writeInt(this.mChangeResId);
            dest.writeInt(this.mExitResId);
            dest.writeInt(this.mBackgroundColor);
            dest.writeBoolean(this.mOverrideTaskTransition);
            dest.writeString(this.mPackageName);
            this.mTransitionBounds.writeToParcel(dest, flags);
            dest.writeTypedObject(this.mThumbnail, flags);
            dest.writeInt(this.mAnimations);
            dest.writeTypedObject(this.mCustomActivityOpenTransition, flags);
            dest.writeTypedObject(this.mCustomActivityCloseTransition, flags);
            dest.writeBoolean(this.mAnimateExit);
        }

        /* renamed from: android.window.TransitionInfo$AnimationOptions$1 */
        class AnonymousClass1 implements Parcelable.Creator<AnimationOptions> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public AnimationOptions createFromParcel(Parcel in) {
                return new AnimationOptions(in);
            }

            @Override // android.os.Parcelable.Creator
            public AnimationOptions[] newArray(int size) {
                return new AnimationOptions[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private static String typeToString(int mode) {
            switch (mode) {
                case 1:
                    return "CUSTOM";
                case 2:
                    return "SCALE_UP";
                case 3:
                    return "THUMBNAIL_SCALE_UP";
                case 4:
                    return "THUMBNAIL_SCALE_DOWN";
                case 5:
                    return "SCENE_TRANSITION";
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 13:
                default:
                    return "<" + mode + ">";
                case 11:
                    return "CLIP_REVEAL";
                case 12:
                    return "OPEN_CROSS_PROFILE_APPS";
                case 14:
                    return "FROM_STYLE";
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(32);
            sb.append("{t=").append(typeToString(this.mType));
            if (this.mOverrideTaskTransition) {
                sb.append(" overrideTask=true");
            }
            if (!this.mTransitionBounds.isEmpty()) {
                sb.append(" bounds=").append(this.mTransitionBounds);
            }
            if (this.mEnterResId != -1) {
                sb.append(" enterResId=").append(this.mEnterResId);
            }
            if (this.mChangeResId != -1) {
                sb.append(" changeResId=").append(this.mChangeResId);
            }
            if (this.mExitResId != -1) {
                sb.append(" exitResId=").append(this.mExitResId);
            }
            sb.append('}');
            return sb.toString();
        }

        public static final class CustomActivityTransition implements Parcelable {
            public static final Parcelable.Creator<CustomActivityTransition> CREATOR = new Parcelable.Creator<CustomActivityTransition>() { // from class: android.window.TransitionInfo.AnimationOptions.CustomActivityTransition.1
                AnonymousClass1() {
                }

                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition createFromParcel(Parcel in) {
                    return new CustomActivityTransition(in);
                }

                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition[] newArray(int size) {
                    return new CustomActivityTransition[size];
                }
            };
            private int mCustomBackgroundColor;
            private int mCustomEnterResId;
            private int mCustomExitResId;

            public int getCustomEnterResId() {
                return this.mCustomEnterResId;
            }

            public int getCustomExitResId() {
                return this.mCustomExitResId;
            }

            public int getCustomBackgroundColor() {
                return this.mCustomBackgroundColor;
            }

            CustomActivityTransition() {
            }

            CustomActivityTransition(Parcel in) {
                this.mCustomEnterResId = in.readInt();
                this.mCustomExitResId = in.readInt();
                this.mCustomBackgroundColor = in.readInt();
            }

            public void addCustomActivityTransition(int enterResId, int exitResId, int backgroundColor) {
                this.mCustomEnterResId = enterResId;
                this.mCustomExitResId = exitResId;
                this.mCustomBackgroundColor = backgroundColor;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.mCustomEnterResId);
                dest.writeInt(this.mCustomExitResId);
                dest.writeInt(this.mCustomBackgroundColor);
            }

            /* renamed from: android.window.TransitionInfo$AnimationOptions$CustomActivityTransition$1 */
            class AnonymousClass1 implements Parcelable.Creator<CustomActivityTransition> {
                AnonymousClass1() {
                }

                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition createFromParcel(Parcel in) {
                    return new CustomActivityTransition(in);
                }

                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition[] newArray(int size) {
                    return new CustomActivityTransition[size];
                }
            }
        }
    }

    public static final class Root implements Parcelable {
        public static final Parcelable.Creator<Root> CREATOR = new Parcelable.Creator<Root>() { // from class: android.window.TransitionInfo.Root.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Root createFromParcel(Parcel in) {
                return new Root(in);
            }

            @Override // android.os.Parcelable.Creator
            public Root[] newArray(int size) {
                return new Root[size];
            }
        };
        private final int mDisplayId;
        private final SurfaceControl mLeash;
        private final Point mOffset;

        /* synthetic */ Root(Parcel parcel, RootIA rootIA) {
            this(parcel);
        }

        public Root(int displayId, SurfaceControl leash, int offsetLeft, int offsetTop) {
            this.mOffset = new Point();
            this.mDisplayId = displayId;
            this.mLeash = leash;
            this.mOffset.set(offsetLeft, offsetTop);
        }

        private Root(Parcel in) {
            this.mOffset = new Point();
            this.mDisplayId = in.readInt();
            this.mLeash = new SurfaceControl();
            this.mLeash.readFromParcel(in);
            this.mLeash.setUnreleasedWarningCallSite("TransitionInfo.Root");
            this.mOffset.readFromParcel(in);
        }

        public Root localRemoteCopy() {
            return new Root(this.mDisplayId, new SurfaceControl(this.mLeash, "localRemote"), this.mOffset.x, this.mOffset.y);
        }

        public int getDisplayId() {
            return this.mDisplayId;
        }

        public SurfaceControl getLeash() {
            return this.mLeash;
        }

        public Point getOffset() {
            return this.mOffset;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mDisplayId);
            this.mLeash.writeToParcel(dest, flags);
            this.mOffset.writeToParcel(dest, flags);
        }

        /* renamed from: android.window.TransitionInfo$Root$1 */
        class AnonymousClass1 implements Parcelable.Creator<Root> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Root createFromParcel(Parcel in) {
                return new Root(in);
            }

            @Override // android.os.Parcelable.Creator
            public Root[] newArray(int size) {
                return new Root[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return this.mDisplayId + "@" + this.mOffset + ":" + this.mLeash;
        }
    }
}
