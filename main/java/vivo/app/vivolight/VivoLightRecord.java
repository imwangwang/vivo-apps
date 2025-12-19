package vivo.app.vivolight;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.format.DateFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class VivoLightRecord implements Parcelable {
    public static final Parcelable.Creator<VivoLightRecord> CREATOR = new Parcelable.Creator<VivoLightRecord>() { // from class: vivo.app.vivolight.VivoLightRecord.1
        @Override // android.os.Parcelable.Creator
        public VivoLightRecord createFromParcel(Parcel source) {
            return new VivoLightRecord(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoLightRecord[] newArray(int size) {
            return new VivoLightRecord[size];
        }
    };
    public static final int LIGHT_CYCLE_INVALID = -1;
    public static final int LIGHT_DURATION_INFINITE = 0;
    public static final int LIGHT_DURATION_INVALID = -1;
    public static final int LIGHT_FLAG_ATMOSPHERE_BEFORE = 1048576;
    public static final int LIGHT_FLAG_ATMOSPHERE_LAST = 2097152;
    public static final int LIGHT_FLAG_CAMERA_USE = 24576;
    public static final int LIGHT_FLAG_CAMERA_USE_BEFORE = 8192;
    public static final int LIGHT_FLAG_CAMERA_USE_LAST = 16384;
    public static final int LIGHT_FLAG_DISPLAY_LOCK_BEFORE = 1;
    public static final int LIGHT_FLAG_DISPLAY_NO_LOCK_BEFORE = 4;
    public static final int LIGHT_FLAG_GAME_MODE = 98304;
    public static final int LIGHT_FLAG_GAME_MODE_BEFORE = 32768;
    public static final int LIGHT_FLAG_GAME_MODE_LAST = 65536;
    public static final int LIGHT_FLAG_TIME_LIMIT = 24;
    public static final int LIGHT_FLAG_TIME_LIMIT_BEFORE = 8;
    public static final int LIGHT_FLAG_TIME_LIMIT_LAST = 16;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE = 3072;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_BEFORE = 1024;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_FULL = 786432;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_FULL_BEFORE = 262144;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_FULL_LAST = 524288;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_LAST = 2048;
    public static final int LIGHT_FLAG_TOGGLE_CHARGE_LOW_POWER_BEFORE = 131072;
    public static final int LIGHT_FLAG_TOGGLE_INCOMINT_BEFORE = 128;
    public static final int LIGHT_FLAG_TOGGLE_MAIN = 96;
    public static final int LIGHT_FLAG_TOGGLE_MAIN_BEFORE = 32;
    public static final int LIGHT_FLAG_TOGGLE_MAIN_LAST = 64;
    public static final int LIGHT_FLAG_TOGGLE_MUSIC_LAST = 512;
    public static final int LIGHT_FLAG_TOGGLE_NOTIFICATION_BEFORE = 256;
    public static final int LIGHT_FLAG_TOGGLE_VOLUME_LAST = 4096;
    public static final int LIGHT_STRENGTH_DEFAULT = -1;
    public static final int LIGHT_TYPE_BOO_ON = 820;
    public static final int LIGHT_TYPE_BRIGHTNESS_BAR = 810;
    public static final int LIGHT_TYPE_CHARGE = 800;
    public static final int LIGHT_TYPE_CHARGE_FULL = 512;
    public static final int LIGHT_TYPE_CHARGE_LOW_POWER = 513;
    public static final int LIGHT_TYPE_CHARGE_PLUGIN = 511;
    public static final int LIGHT_TYPE_CONSTANT_TEST = -2;
    public static final int LIGHT_TYPE_GAME_BRIGHTNESS_BAR = 811;
    public static final int LIGHT_TYPE_INCOMING = 300;
    public static final int LIGHT_TYPE_INVALID = 0;
    public static final int LIGHT_TYPE_MEDIA_LIGHT = 710;
    public static final int LIGHT_TYPE_MOOD_SHOW = 502;
    public static final int LIGHT_TYPE_NOTIFICATION = 400;
    public static final int LIGHT_TYPE_NOTIFICATION_SOFT = 401;
    public static final int LIGHT_TYPE_PARAMS_TEST = -1;
    public static final int LIGHT_TYPE_PHOTO_FLASH = 500;
    public static final int LIGHT_TYPE_PHOTO_FLASH_SECOND = 501;
    public static final int LIGHT_TYPE_SETTING_CHARGE_PLUGIN = 602;
    public static final int LIGHT_TYPE_SETTING_INCOMING = 601;
    public static final int LIGHT_TYPE_SETTING_LOW_POWER = 603;
    public static final int LIGHT_TYPE_SETTING_MUSIC_ONE = 700;
    public static final int LIGHT_TYPE_SETTING_MUSIC_THREE = 702;
    public static final int LIGHT_TYPE_SETTING_MUSIC_TWO = 701;
    public static final int LIGHT_TYPE_SETTING_NOTIFICATION = 600;
    private transient long absEndTime;
    private transient int actualCallerPid;
    private transient long beginTime;
    private int continueFlag;
    private final boolean cycleFlag;
    private transient IBinder.DeathRecipient deathRecipient;
    private final int duration;
    private Bundle extra;
    private transient boolean incomingAudioFollowFlag;
    private final boolean isPreview;
    private final int lightBrightness;
    private transient int lightId;
    private final int lightType;
    private transient int localExtra;
    private int offFlag;
    private final String packageName;
    private transient int pid;
    public transient int playSegIndex;
    private int priority;
    private boolean realtimeStatus;
    public transient int repeatCount;
    private transient int repeatIdx;
    private int restartFlag;
    private transient ArrayList<SegmentBase> segments;
    private int specialScreenOnTrigger;
    private final int uid;

    public IBinder.DeathRecipient getDeathRecipient() {
        return this.deathRecipient;
    }

    public void setDeathRecipient(IBinder.DeathRecipient deathRecipient) {
        this.deathRecipient = deathRecipient;
    }

    public VivoLightRecord(int lightCase, String pkg, int lightType, boolean isPreview, boolean cycleFlag, int time) {
        this.continueFlag = 1;
        this.restartFlag = 1;
        this.priority = 0;
        this.realtimeStatus = false;
        this.specialScreenOnTrigger = 0;
        this.pid = -1;
        this.actualCallerPid = -1;
        this.lightId = -1;
        this.incomingAudioFollowFlag = false;
        this.localExtra = 0;
        this.segments = new ArrayList<>();
        this.repeatIdx = -1;
        this.playSegIndex = 0;
        this.repeatCount = 0;
        this.absEndTime = -1L;
        this.packageName = pkg;
        this.lightType = lightType;
        this.isPreview = isPreview;
        this.cycleFlag = cycleFlag;
        this.duration = time;
        this.lightBrightness = -1;
        this.uid = Process.myUid();
        setTagAndPriority(lightCase, lightType, isPreview);
    }

    public VivoLightRecord(int lightCase, int uid, String pkg, int lightType, boolean isPreview, boolean cycleFlag, int time) {
        this.continueFlag = 1;
        this.restartFlag = 1;
        this.priority = 0;
        this.realtimeStatus = false;
        this.specialScreenOnTrigger = 0;
        this.pid = -1;
        this.actualCallerPid = -1;
        this.lightId = -1;
        this.incomingAudioFollowFlag = false;
        this.localExtra = 0;
        this.segments = new ArrayList<>();
        this.repeatIdx = -1;
        this.playSegIndex = 0;
        this.repeatCount = 0;
        this.absEndTime = -1L;
        this.packageName = pkg;
        this.lightType = lightType;
        this.isPreview = isPreview;
        this.cycleFlag = cycleFlag;
        this.duration = time;
        this.lightBrightness = -1;
        this.uid = uid;
        setTagAndPriority(lightCase, lightType, isPreview);
    }

    public VivoLightRecord(int lightCase, String pkg, int lightType, boolean isPreview, boolean cycleFlag, int time, int strength) {
        this.continueFlag = 1;
        this.restartFlag = 1;
        this.priority = 0;
        this.realtimeStatus = false;
        this.specialScreenOnTrigger = 0;
        this.pid = -1;
        this.actualCallerPid = -1;
        this.lightId = -1;
        this.incomingAudioFollowFlag = false;
        this.localExtra = 0;
        this.segments = new ArrayList<>();
        this.repeatIdx = -1;
        this.playSegIndex = 0;
        this.repeatCount = 0;
        this.absEndTime = -1L;
        this.packageName = pkg;
        this.lightType = lightType;
        this.isPreview = isPreview;
        this.cycleFlag = cycleFlag;
        this.duration = time;
        this.lightBrightness = strength;
        this.uid = Process.myUid();
        setTagAndPriority(lightCase, lightType, isPreview);
    }

    public void validate() {
        if (this.packageName == null || this.segments.size() <= 0 || this.lightType <= 0) {
            throw new IllegalArgumentException("Record params error, packageName=" + this.packageName + " segSize=" + this.segments.size() + " lightType=" + this.lightType);
        }
        for (int i = 0; i < this.segments.size(); i++) {
            this.segments.get(i).validate();
        }
    }

    private void setTagAndPriority(int lightCase, int lightType, boolean isPreview) {
        if (isPreview) {
            this.offFlag = 0;
            if (lightType == 710 || lightType == 810 || lightType == 811 || lightType == 800 || lightType == 511) {
                this.priority = 0;
            } else {
                this.priority = 15;
            }
            this.continueFlag = 0;
            this.restartFlag = 1;
            return;
        }
        if (lightType < 1000) {
            switch (lightType) {
                case 300:
                    this.offFlag = 57525;
                    this.priority = 13;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 400:
                    this.offFlag = 57661;
                    this.priority = 11;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 500:
                    this.offFlag = 0;
                    this.priority = 12;
                    this.continueFlag = 0;
                    this.restartFlag = 1;
                    break;
                case 501:
                    this.offFlag = 0;
                    this.priority = 12;
                    this.continueFlag = 0;
                    this.restartFlag = 1;
                    break;
                case 502:
                    this.offFlag = 2187264;
                    this.priority = 15;
                    this.realtimeStatus = true;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 511:
                    this.offFlag = 60528;
                    this.priority = 1;
                    this.realtimeStatus = true;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 512:
                    this.offFlag = 614485;
                    this.priority = 9;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 513:
                    this.offFlag = 188461;
                    this.priority = 1;
                    this.realtimeStatus = true;
                    this.continueFlag = 0;
                    this.restartFlag = 1;
                    break;
                case 514:
                    this.offFlag = 188456;
                    this.priority = 1;
                    this.realtimeStatus = true;
                    this.continueFlag = 0;
                    this.restartFlag = 1;
                    break;
                case 710:
                    this.offFlag = 94800;
                    this.priority = 10;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
                case 800:
                    this.offFlag = 92240;
                    this.priority = 9;
                    this.continueFlag = 1;
                    this.restartFlag = 1;
                    break;
            }
            return;
        }
        this.offFlag = 24576;
        this.priority = 15;
        this.continueFlag = 0;
        if (lightType >= 1503 && lightType <= 1506) {
            this.restartFlag = 0;
        } else {
            this.restartFlag = 1;
        }
    }

    public int getLightType() {
        return this.lightType;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getUid() {
        return this.uid;
    }

    public boolean getPreviewFlag() {
        return this.isPreview;
    }

    public int getLightBrightness() {
        return this.lightBrightness;
    }

    public boolean getCycleFlag() {
        return this.cycleFlag;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getContinueFlag() {
        return this.continueFlag;
    }

    public void setContinueFlag(int continueFlag) {
        this.continueFlag = continueFlag;
    }

    public int getRestartFlag() {
        return this.restartFlag;
    }

    public void setRestartFlag(int flag) {
        this.restartFlag = flag;
    }

    public int getSpecialScreenOnTrigger() {
        return this.specialScreenOnTrigger;
    }

    public void setSpecialScreenOnTrigger(int flag) {
        this.specialScreenOnTrigger = flag;
    }

    public void setLocalExtra(int flag) {
        this.localExtra = flag;
    }

    public int getLocalExtra() {
        return this.localExtra;
    }

    public void setIncomingAudioFollowFlag(boolean flag) {
        this.incomingAudioFollowFlag = flag;
    }

    public boolean getIncomingAudioFollowFlag() {
        return this.incomingAudioFollowFlag;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getOffFlag() {
        return this.offFlag;
    }

    public void setOffFlag(int offFlag) {
        this.offFlag = offFlag;
    }

    public void setRealtimeFlag(boolean status) {
        this.realtimeStatus = status;
    }

    public boolean getRealtimeFlag() {
        return this.realtimeStatus;
    }

    public Bundle getExtra() {
        return this.extra;
    }

    public void setExtra(Bundle extra) {
        this.extra = extra;
    }

    public void setRepeatIdx(int idx) {
        this.repeatIdx = idx;
    }

    public int getRepeatIdx() {
        return this.repeatIdx;
    }

    public void addSegment(SegmentBase seg) {
        this.segments.add(seg);
    }

    public List<SegmentBase> getSegments() {
        return this.segments;
    }

    public int getPid() {
        return this.pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public int getActualCallerPid() {
        return this.actualCallerPid;
    }

    public void setActualCallerPid(int pid) {
        this.actualCallerPid = pid;
    }

    public int getLightId() {
        return this.lightId;
    }

    public void setLightId(int lightId) {
        this.lightId = lightId;
    }

    public long getBeginTime() {
        return this.beginTime;
    }

    public void setBeginTime(long l) {
        this.beginTime = l;
    }

    public void setAbsEndTime(long l) {
        this.absEndTime = l;
    }

    public long getAbsEndTime() {
        return this.absEndTime;
    }

    public long getRepeatCount() {
        return this.repeatCount;
    }

    public String toString() {
        return "VivoLightRecord{ lightType=" + this.lightType + ", packageName='" + this.packageName + DateFormat.QUOTE + ", uid=" + this.uid + ", isPreview=" + this.isPreview + ", lightBrightness=" + this.lightBrightness + ", cycleFlag=" + this.cycleFlag + ", duration=" + this.duration + ", continueFlag=" + this.continueFlag + ", restartFlag=" + this.restartFlag + ", priority=" + this.priority + ", offFlag=" + this.offFlag + ", realtimeStatus=" + this.realtimeStatus + ", specialScreenOnTrigger=" + this.specialScreenOnTrigger + ", extra=" + this.extra + ", repeatIdx=" + this.repeatIdx + ", repeatCount= " + this.repeatCount + ", segments=" + this.segments.toString() + ", pid=" + this.pid + ", actualCallerPid=" + this.actualCallerPid + ", lightId=" + this.lightId + ", playSegIndex=" + this.playSegIndex + ", beginTime=" + this.beginTime + ", absEndTime=" + this.absEndTime + '}';
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lightType);
        dest.writeString(this.packageName);
        dest.writeInt(this.uid);
        dest.writeBoolean(this.isPreview);
        dest.writeInt(this.lightBrightness);
        dest.writeBoolean(this.cycleFlag);
        dest.writeInt(this.duration);
        dest.writeInt(this.continueFlag);
        dest.writeInt(this.restartFlag);
        dest.writeInt(this.priority);
        dest.writeInt(this.offFlag);
        dest.writeBoolean(this.realtimeStatus);
        dest.writeInt(this.specialScreenOnTrigger);
        dest.writeBundle(this.extra);
        dest.writeInt(this.repeatIdx);
        dest.writeList(this.segments);
    }

    protected VivoLightRecord(Parcel in) {
        this.continueFlag = 1;
        this.restartFlag = 1;
        this.priority = 0;
        this.realtimeStatus = false;
        this.specialScreenOnTrigger = 0;
        this.pid = -1;
        this.actualCallerPid = -1;
        this.lightId = -1;
        this.incomingAudioFollowFlag = false;
        this.localExtra = 0;
        this.segments = new ArrayList<>();
        this.repeatIdx = -1;
        this.playSegIndex = 0;
        this.repeatCount = 0;
        this.absEndTime = -1L;
        this.lightType = in.readInt();
        this.packageName = in.readString();
        this.uid = in.readInt();
        this.isPreview = in.readBoolean();
        this.lightBrightness = in.readInt();
        this.cycleFlag = in.readBoolean();
        this.duration = in.readInt();
        this.continueFlag = in.readInt();
        this.restartFlag = in.readInt();
        this.priority = in.readInt();
        this.offFlag = in.readInt();
        this.realtimeStatus = in.readBoolean();
        this.specialScreenOnTrigger = in.readInt();
        this.extra = in.readBundle();
        this.repeatIdx = in.readInt();
        this.segments = new ArrayList<>(in.readArrayList(SegmentBase.class.getClassLoader(), SegmentBase.class));
    }
}
