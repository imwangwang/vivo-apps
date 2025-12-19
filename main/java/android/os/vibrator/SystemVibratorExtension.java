package android.os.vibrator;

import android.app.settings.SettingsEnums;
import android.app.wearsettings.WearSettingsEnums;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaMetrics;
import android.os.CombinedVibration;
import android.os.IVibratorManagerService;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import com.android.internal.logging.nano.MetricsProto;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SystemVibratorExtension {
    private static final String BAIDU = "com.baidu.input";
    private static final String BAIDU_CUSTOM = "com.baidu.input_vivo";
    public static final int DEFAULT_VIBRATOR_MODE = -1;
    public static final int DOUBLE_VIBRATOR_MODE = 0;
    private static ArrayList<Integer> DUAL_EFFECTID = null;
    public static final int FIX_STRENGTH_LIGHT = 0;
    public static final int FIX_STRENGTH_MEDIUM = 1;
    public static final int FIX_STRENGTH_NONE = -1;
    public static final int FIX_STRENGTH_STRONG = 2;
    public static final int FT_BLACK_AXIS = 5;
    public static final int FT_ID_SUPPORT = 4;
    public static final int FT_MECHANICAL_KEYBOARD = 3;
    public static final int FT_NAV_BACKGROUD = 1;
    public static final int FT_SETTING_VEDIO = 2;
    public static final int FT_TOUCH_STYPE = 6;
    public static final int GAME_MODE = 1;
    public static final int GENERAL_MODE = 0;
    private static final String IFLYTEK = "com.iflytek.inputmethod";
    private static final int INPUT_ID_DEFAULT = 145;
    private static final int INPUT_ID_END = 150;
    private static final int INPUT_ID_START = 141;
    public static final boolean IS_EX_PROJECT;
    public static final boolean IS_LINEAR_MOTOR;
    public static final boolean IS_SUPPORT_HBOOST;
    private static final String JOVI_CUSTOM = "com.vivo.ai.ime.nex";
    private static final String KK = "im.weshine.keyboard";
    public static final int MAIN_VIBRATOR_ID = 0;
    public static final int MAIN_VIBRATOR_MODE = 1;
    private static final String OCTOPUS = "com.komoxo.octopusime";
    public static final String PROJECT_NAME;
    private static final String QQ_PINYIN = "com.tencent.qqpinyin";
    private static HashMap<String, List<String>> RICHTAP_PASS_LIST = null;
    public static final int RING_MODE = 2;
    private static final String SOGOU = "com.sohu.inputmethod.sogou";
    private static final String SOGOU_CUSTOM = "com.sohu.inputmethod.sogou.vivo";
    private static final String[] SPECIAL_UN_PACK_LIST;
    private static final String TAG = "Vibrator";
    private static final ArrayList<String> VIBRATOR_CUSTOM_IME_LIST;
    private static final ArrayList<String> VIBRATOR_IME_LIST;
    public static final int VICE_VIBRATOR_ID = 1;
    public static final int VICE_VIBRATOR_MODE = 2;

    static {
        IS_LINEAR_MOTOR = 1 == SystemProperties.getInt("persist.vivo.support.lra", 0);
        IS_SUPPORT_HBOOST = SystemProperties.getInt("persist.vivo.lra.noboost", 0) == 0;
        PROJECT_NAME = SystemProperties.get("ro.product.model.bbk");
        IS_EX_PROJECT = MediaMetrics.Value.YES.equals(SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO));
        VIBRATOR_IME_LIST = new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.1
            {
                add(SystemVibratorExtension.OCTOPUS);
                add(SystemVibratorExtension.BAIDU);
                add(SystemVibratorExtension.QQ_PINYIN);
                add(SystemVibratorExtension.SOGOU);
                add(SystemVibratorExtension.IFLYTEK);
                add(SystemVibratorExtension.KK);
            }
        };
        VIBRATOR_CUSTOM_IME_LIST = new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.2
            {
                add(SystemVibratorExtension.JOVI_CUSTOM);
                add(SystemVibratorExtension.BAIDU_CUSTOM);
                add(SystemVibratorExtension.SOGOU_CUSTOM);
            }
        };
        DUAL_EFFECTID = new ArrayList() { // from class: android.os.vibrator.SystemVibratorExtension.3
            {
                add(309);
                add(311);
                add(315);
                add(323);
                add(330);
                add(331);
                add(970);
                add(Integer.valueOf(MetricsProto.MetricsEvent.FIELD_GESTURE_VELOCITY));
                add(830);
                add(Integer.valueOf(SettingsEnums.ACTION_MOBILE_NETWORK_DB_GET_UICC_INFO));
                add(1827);
                add(1830);
                add(2970);
                add(2827);
                add(2830);
                add(25001);
                add(26001);
            }
        };
        SPECIAL_UN_PACK_LIST = new String[]{"com.tencent.mm"};
        RICHTAP_PASS_LIST = new HashMap<String, List<String>>() { // from class: android.os.vibrator.SystemVibratorExtension.4
            {
                put("PD2307", new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.4.1
                    {
                        add("com.tencent.mm");
                    }
                });
                put("PD2307F_EX", new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.4.2
                    {
                        add("com.tencent.mm");
                    }
                });
                put("PD2329", new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.4.3
                    {
                        add("com.tencent.mm");
                    }
                });
                put("PD2408", new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.4.4
                    {
                        add("com.tencent.mm");
                    }
                });
                put("PD2408F_EX", new ArrayList<String>() { // from class: android.os.vibrator.SystemVibratorExtension.4.5
                    {
                        add("com.tencent.mm");
                    }
                });
            }
        };
    }

    public static final class VibrationConfig {
        private static ArrayList<Integer> ALWAYS_ON_SCENE_FILTER = new ArrayList() { // from class: android.os.vibrator.SystemVibratorExtension.VibrationConfig.1
            {
                add(51);
                add(54);
                add(57);
                add(25001);
                add(171);
                add(703);
                add(Integer.valueOf(MetricsProto.MetricsEvent.ACTION_PERMISSION_DENIED_BODY_SENSORS));
                add(191);
                add(192);
                add(193);
                add(180);
                add(181);
                add(172);
                add(173);
                add(Integer.valueOf(MetricsProto.MetricsEvent.PROVISIONING_TOTAL_TASK_TIME_MS));
                add(628);
                add(Integer.valueOf(MetricsProto.MetricsEvent.TEXT_LONGPRESS));
                add(702);
            }
        };
        private VibrationAttributes mAttr;
        private boolean mCycle;
        private int mDefaultStrength;
        private int mDeviceId;
        private boolean mFixStrengthFlag;
        private int mId;
        private boolean mMonitorSoundFlag;
        private boolean mOnewayFlag;
        private String mReason;

        public VibrationConfig(int id, int strength, int deviceID, String opPkg) {
            this.mDeviceId = 1;
            this.mDefaultStrength = 1;
            this.mFixStrengthFlag = false;
            this.mMonitorSoundFlag = false;
            this.mCycle = false;
            this.mId = id;
            this.mDeviceId = deviceID;
            if (strength > -1) {
                if (id == 171) {
                    this.mDefaultStrength = strength > 2 ? 2 : strength;
                    this.mDeviceId = deviceID != 1 ? 1 : 2;
                } else {
                    this.mDefaultStrength = 2;
                }
                this.mFixStrengthFlag = true;
            }
            this.mAttr = getAttributeInfoFromId(id, opPkg);
        }

        public VibrationConfig(int id, int strength, int useAge, int flag, int deviceId) {
            this.mDeviceId = 1;
            this.mDefaultStrength = 1;
            this.mFixStrengthFlag = false;
            this.mMonitorSoundFlag = false;
            this.mCycle = false;
            this.mId = id;
            this.mDeviceId = deviceId;
            if (strength > -1) {
                this.mDefaultStrength = strength <= 2 ? strength : 2;
                this.mFixStrengthFlag = true;
            }
            this.mReason = "special_use";
            this.mAttr = new VibrationAttributes.Builder().setUsage(useAge).setFlags(flag).build();
        }

        public VibrationConfig(String ring, boolean cycle, boolean monitorSound, int deviceID, AudioManager audioManager) {
            this.mDeviceId = 1;
            this.mDefaultStrength = 1;
            this.mFixStrengthFlag = false;
            this.mMonitorSoundFlag = false;
            this.mCycle = false;
            this.mId = SystemVibratorExtension.castStringToEffectID(ring);
            if (this.mId < 0) {
                return;
            }
            this.mAttr = getAttributeInfoFromId(this.mId, null);
            int vol = getAudioSyncModeVolume(audioManager, this.mAttr);
            monitorSound = vol <= 0 ? false : monitorSound;
            this.mDeviceId = deviceID;
            this.mMonitorSoundFlag = monitorSound;
            if (monitorSound && cycle) {
                this.mCycle = false;
                this.mReason = "CyCle:TRUE";
            } else {
                this.mCycle = cycle;
                this.mReason = "CyCle:FALSE";
            }
        }

        public VibrationConfig(int id, int deviceID) {
            this.mDeviceId = 1;
            this.mDefaultStrength = 1;
            this.mFixStrengthFlag = false;
            this.mMonitorSoundFlag = false;
            this.mCycle = false;
            this.mId = id;
            this.mDeviceId = deviceID;
            this.mDefaultStrength = 2;
            this.mFixStrengthFlag = true;
            this.mReason = "vgames";
            this.mAttr = new VibrationAttributes.Builder().setUsage(19).setFlags(18).build();
        }

        public VibrationConfig(int constant, boolean always, String reason, boolean fromIme) {
            this.mDeviceId = 1;
            this.mDefaultStrength = 1;
            this.mFixStrengthFlag = false;
            this.mMonitorSoundFlag = false;
            this.mCycle = false;
            int flags = 0;
            this.mOnewayFlag = true;
            this.mId = constant;
            if (fromIme) {
                this.mDefaultStrength = 2;
                this.mFixStrengthFlag = true;
                flags = 0 | 16;
            }
            this.mReason = reason;
            this.mAttr = new VibrationAttributes.Builder().setUsage(18).setFlags(always ? flags | 2 : flags).build();
        }

        public String toString() {
            return "VHaptic details: { mOnewayFlag=" + this.mOnewayFlag + ", mId=" + this.mId + ", mDeviceId=" + this.mDeviceId + ", mDefaultStrength=" + this.mDefaultStrength + ", mMonitorSoundFlag=" + this.mMonitorSoundFlag + ", mFixStrengthFlag=" + this.mFixStrengthFlag + ", mCycle=" + this.mCycle + "}";
        }

        public CombinedVibration getCombineEffect(int[] ids) {
            VLog.e(SystemVibratorExtension.TAG, "Ids size=" + ids.length + " effect ---> " + toString());
            if (!SystemVibratorExtension.IS_LINEAR_MOTOR) {
                VLog.w(SystemVibratorExtension.TAG, "VHaptic not linear vibrator.");
                return null;
            }
            if (this.mId < 0) {
                VLog.e(SystemVibratorExtension.TAG, "VHaptic mId invalid - " + this.mId);
                return null;
            }
            if (this.mDeviceId == -1) {
                this.mDeviceId = 1;
            }
            if (ids.length == 1) {
                if (this.mDeviceId == 0) {
                    this.mDeviceId = 1;
                } else if (this.mDeviceId == 2) {
                    VLog.e(SystemVibratorExtension.TAG, "createCombineVibration fail, deviceID not match");
                    return null;
                }
            } else if (ids.length == 2 && SystemVibratorExtension.isDualVibrateScene(this.mId)) {
                this.mDeviceId = 0;
            }
            switch (this.mDeviceId) {
                case 0:
                    CombinedVibration combined = CombinedVibration.startParallel().addVibrator(ids[0], createExtPredefined(this.mId, this.mDefaultStrength, this.mMonitorSoundFlag, this.mFixStrengthFlag, this.mCycle)).addVibrator(ids[1], createExtPredefined(this.mId, this.mDefaultStrength, this.mMonitorSoundFlag, this.mFixStrengthFlag, this.mCycle)).combine();
                    break;
                case 1:
                    CombinedVibration combined2 = CombinedVibration.startParallel().addVibrator(ids[0], createExtPredefined(this.mId, this.mDefaultStrength, this.mMonitorSoundFlag, this.mFixStrengthFlag, this.mCycle)).combine();
                    break;
                case 2:
                    CombinedVibration combined3 = CombinedVibration.startParallel().addVibrator(ids[1], createExtPredefined(this.mId, this.mDefaultStrength, this.mMonitorSoundFlag, this.mFixStrengthFlag, this.mCycle)).combine();
                    break;
                default:
                    VLog.e(SystemVibratorExtension.TAG, "createCombineVibration fail, invalid deviceID");
                    break;
            }
            return null;
        }

        public String getReason() {
            return this.mReason;
        }

        public boolean getOnewayFlag() {
            return this.mOnewayFlag;
        }

        public VibrationAttributes getAttribute() {
            return this.mAttr;
        }

        private int getAudioSyncModeVolume(AudioManager audioManager, VibrationAttributes attrs) {
            int volume = 0;
            if (attrs == null || audioManager == null) {
                VLog.e(SystemVibratorExtension.TAG, "audioManager status: " + (audioManager != null));
                return 0;
            }
            switch (attrs.getUsage()) {
                case 17:
                    volume = audioManager.getStreamVolume(4);
                    break;
                case 33:
                    volume = audioManager.getStreamVolume(2);
                    break;
                case 49:
                    volume = audioManager.getStreamVolume(5);
                    break;
            }
            VLog.d(SystemVibratorExtension.TAG, "volume = " + volume);
            return volume;
        }

        private VibrationAttributes getAttributeInfoFromId(int id, String pkg) {
            int useage = 0;
            int flags = 0;
            int category = 0;
            if (id <= 300) {
                this.mOnewayFlag = true;
                useage = 18;
            } else if (id <= 400) {
                useage = 33;
            } else if (id <= 500) {
                useage = 49;
            } else if (id <= 600) {
                useage = 17;
            } else if (id <= 9000) {
                useage = 19;
            } else if (id <= 9100) {
                useage = 65;
            } else if (id <= 9200) {
                useage = 34;
            } else if (id <= 9300) {
                useage = 50;
            } else if (id <= 9500) {
                useage = 66;
            }
            if (shouldAlwaysOn(id)) {
                flags = 0 | 2;
            }
            if (this.mFixStrengthFlag) {
                flags |= 16;
            }
            if (pkg != null && SystemVibratorExtension.VIBRATOR_CUSTOM_IME_LIST.contains(pkg)) {
                category = 1;
            }
            return new VibrationAttributes.Builder().setUsage(useage).setFlags(flags).setCategory(category).build();
        }

        private static boolean shouldAlwaysOn(int id) {
            return (id > 140 && id <= 150) || (id > 200 && id <= 260) || ALWAYS_ON_SCENE_FILTER.contains(Integer.valueOf(id));
        }

        private static VibrationEffect createExtPredefined(int effectID, int strength, boolean monitorSound, boolean fixStrength, boolean cycle) {
            VibrationEffect effect = new VibrationEffect.Composed(Arrays.asList(new VivoEffectIDSegment(effectID, strength, monitorSound, fixStrength)), cycle ? 0 : -1);
            effect.validate();
            return effect;
        }
    }

    public static boolean isDualVibrateScene(int effectId) {
        if (DUAL_EFFECTID.contains(Integer.valueOf(effectId))) {
            return true;
        }
        return false;
    }

    public static boolean isDualVibrateScene(String name) {
        int id = castStringToEffectID(name);
        return isDualVibrateScene(id);
    }

    public static int castStringToEffectID(String ring) {
        int index = ring.indexOf(MediaMetrics.SEPARATOR);
        if (index != -1) {
            ring = ring.substring(0, index);
        }
        Integer id = RingStrMap.EFFECTID_MAP.get(ring.replaceAll("[^(A-Za-z)]", " ").trim());
        if (id == null) {
            return -1;
        }
        return id.intValue();
    }

    private static class RingStrMap extends HashMap<String, Integer> {
        private static final RingStrMap EFFECTID_MAP = new RingStrMap() { // from class: android.os.vibrator.SystemVibratorExtension.RingStrMap.1
            {
                put("Array Mbira", (Integer) 301);
                put("Blue Meteor Showers", (Integer) 302);
                put("Elec Synth", (Integer) 303);
                put("Harp Bell", (Integer) 304);
                put("High Didi", (Integer) 305);
                put("Labyrinth", (Integer) 306);
                put("Limpid Drop", (Integer) 307);
                put("Lovely Xylophone", (Integer) 308);
                put("Marimba", (Integer) 309);
                put("Occarina", (Integer) 310);
                put("Resound", (Integer) 311);
                put("Rhythm", (Integer) 312);
                put("Ripples", (Integer) 313);
                put("Scene play", (Integer) 314);
                put("Set out", (Integer) 315);
                put("Spacious", (Integer) 316);
                put("Spring Charm", (Integer) 317);
                put("Sunrise View", (Integer) 318);
                put("Sunrise View Dubstep", (Integer) 319);
                put("Sunrise View Harp", (Integer) 320);
                put("Sunrise View Lyric", (Integer) 321);
                put("Sunrise View Piano", (Integer) 322);
                put("Sunrise View Relax", (Integer) 323);
                put("Tunk", (Integer) 324);
                put("Vintage Ring", (Integer) 325);
                put("Xtreme Tone", (Integer) 326);
                put("Xylophone Roll", (Integer) 327);
                put("Xyl Roll", (Integer) 327);
                put("Fantasy Blue", (Integer) 328);
                put("Indomitable Will", (Integer) 329);
                put("Jovi Lifestyle", (Integer) 330);
                put("Jovi Lifestyle Full", (Integer) 331);
                put("Newborn", (Integer) 332);
                put("Gamelan", (Integer) 333);
                put("Infinite", (Integer) 334);
                put("Fleeting Moments", (Integer) 335);
                put("Bliss by vivo Ringtone", (Integer) 336);
                put("Andes", (Integer) 401);
                put("Bell", (Integer) 402);
                put("Bird", (Integer) 403);
                put("Bubble", (Integer) 404);
                put("Childlike", (Integer) 405);
                put("Circle", (Integer) 406);
                put("Cuckoo", (Integer) 407);
                put("Default", (Integer) 408);
                put("Dita", (Integer) 409);
                put("Dobe", (Integer) 410);
                put("Doda", (Integer) 411);
                put("DoReMi", (Integer) 412);
                put("Dust", (Integer) 413);
                put("Echo", (Integer) 414);
                put("Grain", (Integer) 415);
                put("Harmonic", (Integer) 416);
                put("Klock", (Integer) 417);
                put("Little", (Integer) 418);
                put("Money", (Integer) 419);
                put("MusicBox", (Integer) 420);
                put("Naughty", (Integer) 421);
                put("Peristalsis", (Integer) 422);
                put("Promote", (Integer) 423);
                put("Scale", (Integer) 424);
                put("Simple", (Integer) 425);
                put("Surprised", (Integer) 426);
                put("Theme", (Integer) 427);
                put("Twist", (Integer) 428);
                put("Unobtrusive", (Integer) 429);
                put("Whisper", (Integer) 430);
                put("Whistle", (Integer) 431);
                put("Arrival", (Integer) 432);
                put("Emergence", (Integer) 433);
                put("Transformation", (Integer) 434);
                put("Happy", Integer.valueOf(WearSettingsEnums.ACCOUNT_SETTING));
                put("Arrangement", Integer.valueOf(WearSettingsEnums.DIVIDER_PREFERENCE));
                put("Encounter", (Integer) 437);
                put("Fresh", Integer.valueOf(WearSettingsEnums.ENTERPRISE_INSTALLED_PACKAGES));
                put("Ding", Integer.valueOf(WearSettingsEnums.LOCATION_ACCESS_PACKAGES));
                put("SleepWell", (Integer) 440);
                put("Timer", (Integer) 441);
                put("Pervading Light", (Integer) 442);
                put("Fleeting Time", (Integer) 443);
                put("Today", Integer.valueOf(WearSettingsEnums.ESIM_PROFILE_NICKNAME));
                put("Like the Wind", (Integer) 445);
                put("Whirlwind", (Integer) 446);
                put("Discover", Integer.valueOf(WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_SWITCH));
                put("Bliss by vivo Notification", (Integer) 448);
                put("Beautiful Touching", (Integer) 501);
                put("Clock Alert", (Integer) 502);
                put("Crisp ring", (Integer) 503);
                put("Cycle Oscillation", (Integer) 504);
                put("Early in the morning", (Integer) 505);
                put("Fine Day", (Integer) 506);
                put("Flush of dawn", (Integer) 507);
                put("Get Up Action", (Integer) 508);
                put("Glassy Lustre", (Integer) 509);
                put("Lights", (Integer) 510);
                put("Moonlight", (Integer) 511);
                put("Morning scene", (Integer) 512);
                put("Sound of the sea", (Integer) 513);
                put("Thump", (Integer) 514);
                put("New world", (Integer) 515);
                put("Intense", (Integer) 516);
                put("Spring Is Everywhere", (Integer) 517);
                put("Sunny and Cloudless", (Integer) 518);
            }
        };

        private RingStrMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Integer put(String key, Integer value) {
            return (Integer) super.put((RingStrMap) key.toLowerCase(), (String) value);
        }

        public Integer get(String key) {
            return (Integer) super.get((Object) key.toLowerCase());
        }
    }

    private static synchronized void reportRichtapPackVCD(String newPkg) {
        IVibratorManagerService mService = IVibratorManagerService.Stub.asInterface(ServiceManager.getService(Context.VIBRATOR_MANAGER_SERVICE));
        if (mService != null) {
            try {
                mService.reportExceptionVCD(3, newPkg, 0, "richtapSupport");
            } catch (RemoteException e) {
                VLog.w(TAG, "Failed to report richtap.", e);
            }
        }
    }

    public static boolean checkVHapticSupport(String pkg) {
        if (pkg == null || !IS_LINEAR_MOTOR) {
            return false;
        }
        if (!IS_EX_PROJECT) {
            reportRichtapPackVCD(pkg);
        }
        for (int i = 0; i < SPECIAL_UN_PACK_LIST.length; i++) {
            if (pkg.contains(SPECIAL_UN_PACK_LIST[i])) {
                List<String> list = RICHTAP_PASS_LIST.get(PROJECT_NAME);
                if (list != null) {
                    for (int j = 0; j < list.size(); j++) {
                        if (pkg.contains(list.get(j))) {
                            VLog.e(TAG, "support single config richtap wechat");
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int inputMethodCastToEffectID(java.lang.String r12, android.os.VibrationEffect r13) {
        /*
            r0 = 0
            r1 = -1
            java.util.ArrayList<java.lang.String> r2 = android.os.vibrator.SystemVibratorExtension.VIBRATOR_IME_LIST
            boolean r2 = r2.contains(r12)
            if (r2 == 0) goto Ld4
            long r2 = r13.getDuration()
            int r2 = (int) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Input method duration "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "Vibrator"
            com.vivo.common.utils.VLog.d(r4, r3)
            int r3 = r12.hashCode()
            r4 = 0
            r5 = 5
            r6 = 1
            switch(r3) {
                case -1805061386: goto L65;
                case -681243162: goto L5b;
                case 332706122: goto L51;
                case 919110943: goto L47;
                case 1407696064: goto L3d;
                case 2066625250: goto L32;
                default: goto L31;
            }
        L31:
            goto L6f
        L32:
            java.lang.String r3 = "im.weshine.keyboard"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = r5
            goto L70
        L3d:
            java.lang.String r3 = "com.iflytek.inputmethod"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = 4
            goto L70
        L47:
            java.lang.String r3 = "com.tencent.qqpinyin"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = 3
            goto L70
        L51:
            java.lang.String r3 = "com.baidu.input"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = 2
            goto L70
        L5b:
            java.lang.String r3 = "com.komoxo.octopusime"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = r6
            goto L70
        L65:
            java.lang.String r3 = "com.sohu.inputmethod.sogou"
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L31
            r3 = r4
            goto L70
        L6f:
            r3 = -1
        L70:
            switch(r3) {
                case 0: goto Lce;
                case 1: goto Lc8;
                case 2: goto Lbf;
                case 3: goto Lb9;
                case 4: goto L7d;
                case 5: goto L76;
                default: goto L73;
            }
        L73:
            r1 = 145(0x91, float:2.03E-43)
            goto Ld4
        L76:
            r0 = 20
            int r1 = inputMethodTimeToId(r2, r0)
            goto Ld4
        L7d:
            if (r2 >= 0) goto Ld4
            boolean r3 = r13 instanceof android.os.VibrationEffect.Composed
            if (r3 == 0) goto Ld4
            r3 = r13
            android.os.VibrationEffect$Composed r3 = (android.os.VibrationEffect.Composed) r3
            java.util.List r7 = r3.getSegments()
            int r8 = r7.size()
            if (r8 < r6) goto Lb8
            java.lang.Object r4 = r7.get(r4)
            android.os.vibrator.VibrationEffectSegment r4 = (android.os.vibrator.VibrationEffectSegment) r4
            boolean r6 = r4 instanceof android.os.vibrator.PrimitiveSegment
            if (r6 == 0) goto Lb8
            r6 = r4
            android.os.vibrator.PrimitiveSegment r6 = (android.os.vibrator.PrimitiveSegment) r6
            float r6 = r6.getScale()
            double r8 = (double) r6
            r10 = 4581421828931458171(0x3f947ae147ae147b, double:0.02)
            double r8 = r8 / r10
            int r8 = (int) r8
            int r9 = r8 / 5
            r10 = 10
            if (r9 <= r10) goto Lb2
            r5 = 145(0x91, float:2.03E-43)
            goto Lb7
        Lb2:
            int r9 = r8 + (-1)
            int r9 = r9 / r5
            int r5 = r9 + 141
        Lb7:
            return r5
        Lb8:
            goto Ld4
        Lb9:
            r0 = 7
            int r1 = inputMethodTimeToId(r2, r0)
            goto Ld4
        Lbf:
            if (r2 <= 0) goto Ld4
            r0 = 9
            int r1 = inputMethodTimeToId(r2, r0)
            goto Ld4
        Lc8:
            r0 = 5
            int r1 = inputMethodTimeToId(r2, r0)
            goto Ld4
        Lce:
            r0 = 5
            int r1 = inputMethodTimeToId(r2, r0)
        Ld4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.vibrator.SystemVibratorExtension.inputMethodCastToEffectID(java.lang.String, android.os.VibrationEffect):int");
    }

    public static int inputMethodTimeToId(int timeoutMs, int factor) {
        int effectId = (timeoutMs / factor) + 141;
        if (effectId > 150) {
            return 145;
        }
        return effectId;
    }

    public static VibrationEffect.Composed isSegmentContinuousZeroInvalidComposed(VibrationEffect vibe) {
        int count = 0;
        if (vibe != null && (vibe instanceof VibrationEffect.Composed)) {
            VibrationEffect.Composed cp = (VibrationEffect.Composed) vibe;
            int rpt = cp.getRepeatIndex();
            List<VibrationEffectSegment> segs = cp.getSegments();
            if (segs == null || rpt < 0 || rpt >= segs.size()) {
                return null;
            }
            for (int i = rpt; i < segs.size(); i++) {
                VibrationEffectSegment seg = segs.get(i);
                if (!(seg instanceof StepSegment)) {
                    return null;
                }
                if (0.0f == ((StepSegment) seg).getAmplitude()) {
                    count++;
                }
            }
            int i2 = segs.size();
            if (count == i2 - rpt) {
                return new VibrationEffect.Composed(segs, -1);
            }
        }
        return null;
    }
}
