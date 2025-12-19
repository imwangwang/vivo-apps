package android.os;

import android.app.ActivityThread;
import android.content.Context;
import android.os.VibrationAttributes;
import android.os.vibrator.VivoHeParse;
import com.vivo.common.utils.VLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HapticPlayer {
    private static final int ANDROID_VERSIONCODE_O = 26;
    private static final int FORMAT_VERSION = 2;
    private static final String HE_META_DATA_KEY = "Metadata";
    private static final String HE_VERSION_KEY = "Version";
    private static final String PATTERN_KEY_PATTERN = "Pattern";
    private static final String PATTERN_KEY_PATTERN_ABS_TIME = "AbsoluteTime";
    private static final String PATTERN_KEY_PATTERN_LIST = "PatternList";
    private static final String TAG = "HapticPlayer";
    private static final int VIBRATION_EFFECT_SUPPORT_NO = 2;
    private DynamicEffect mEffect;
    private final String mPackageName;
    private boolean mStarted;
    private final Binder mToken;
    private final Vibrator mVibrator;
    private static boolean mAvailable = isSupportRichtap();
    private static ExecutorService mExcutor = Executors.newSingleThreadExecutor();
    private static AtomicInteger mSeq = new AtomicInteger();
    private static int mRichtapMajorVersion = 0;

    private HapticPlayer() {
        this.mToken = new Binder();
        this.mStarted = false;
        this.mPackageName = ActivityThread.currentPackageName();
        Context ctx = ActivityThread.currentActivityThread().getSystemContext();
        this.mVibrator = (Vibrator) ctx.getSystemService(Vibrator.class);
    }

    public HapticPlayer(DynamicEffect effect) {
        this();
        this.mEffect = effect;
    }

    private boolean isInTheInterval(int data, int a, int b) {
        return data >= a && data <= b;
    }

    private static boolean isSupportRichtap() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return false;
        }
        return true;
    }

    public static boolean isAvailable() {
        return mAvailable;
    }

    private static int getMajorVersion() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return 0;
        }
        int clientCode = (16711680 & support) >> 16;
        int majorVersion = (65280 & support) >> 8;
        int minorVersion = (support & 255) >> 0;
        VLog.d(TAG, "clientCode:" + clientCode + " majorVersion:" + majorVersion + " minorVersion:" + minorVersion);
        return majorVersion;
    }

    public static int getMinorVersion() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return 0;
        }
        int clientCode = (16711680 & support) >> 16;
        int majorVersion = (65280 & support) >> 8;
        int minorVersion = (support & 255) >> 0;
        VLog.d(TAG, "clientCode:" + clientCode + " majorVersion:" + majorVersion + " minorVersion:" + minorVersion);
        return minorVersion;
    }

    private static boolean checkSdkSupport(int richTapMajorVersion, int richTapMinorVersion, int heVersion) {
        if (richTapMajorVersion < 22) {
            VLog.e(TAG, "VHaptic can not support he in version:" + String.format("%x", Integer.valueOf(richTapMajorVersion)));
            return false;
        }
        if (richTapMajorVersion == 22) {
            if (heVersion != 1) {
                VLog.e(TAG, "VHaptic version is " + String.format("%x", Integer.valueOf(richTapMajorVersion)) + " can not support he version: " + heVersion);
                return false;
            }
        } else if (richTapMajorVersion == 23 && heVersion != 1 && heVersion != 2) {
            VLog.e(TAG, "VHaptic version is " + String.format("%x", Integer.valueOf(richTapMajorVersion)) + " can not support he version: " + heVersion);
            return false;
        }
        return true;
    }

    private void parseAndSendDataHe_2_0(int seq, int pid, int heVersion, int loop, int interval, int amplitude, int freq, String patternString) throws JSONException {
        JSONObject hapticObject;
        VivoHeParse.SendData send;
        try {
            VivoHeParse.SendData send2 = new VivoHeParse.SendData();
            send2.pid = pid;
            send2.seq = seq;
            try {
                JSONObject hapticObject2 = new JSONObject(patternString);
                JSONArray patternArray = hapticObject2.getJSONArray(PATTERN_KEY_PATTERN_LIST);
                int patternCnt = patternArray.length();
                send2.patternLen = 65535 & patternCnt;
                int i = 0;
                while (i < patternCnt) {
                    JSONObject patternObject = patternArray.getJSONObject(i);
                    int absolutime = patternObject.getInt(PATTERN_KEY_PATTERN_ABS_TIME);
                    JSONArray pattern = patternObject.getJSONArray(PATTERN_KEY_PATTERN);
                    try {
                        VivoHeParse.Pattern ptn = VivoHeParse.getSerializationDataHe_2_0(heVersion, pattern, i, absolutime);
                        VivoHeParse.Pattern[] patternArr = send2.pattern;
                        int i2 = send2.patternWrapIdx;
                        send2.patternWrapIdx = i2 + 1;
                        patternArr[i2] = ptn;
                        if (send2.patternWrapIdx == 10 || i + 1 >= patternCnt) {
                            send2.patternLen |= (send2.patternWrapIdx << 16) & (-65536);
                            int[] data = send2.sendDataSerialization();
                            send2.patternWrapIdx = 0;
                            send2.clearData();
                            hapticObject = hapticObject2;
                            try {
                                VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeWithParam(data, loop, interval, amplitude, freq);
                                VibrationAttributes atr = new VibrationAttributes.Builder().build();
                                send = send2;
                                this.mVibrator.vibrate(Process.myUid(), this.mPackageName, createPatternHe, "TCT-RICHTAP", atr);
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                return;
                            }
                        } else {
                            send = send2;
                            hapticObject = hapticObject2;
                        }
                        i++;
                        hapticObject2 = hapticObject;
                        send2 = send;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        return;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyPatternHeWithString(String patternString, int loop, int interval, int amplitude, int freq) throws JSONException {
        int heVersion;
        int[] data;
        VLog.d(TAG, "play new he api");
        if (loop < 1) {
            VLog.e(TAG, "The minimum count of loop pattern is 1");
            return;
        }
        try {
            JSONObject hapticObject = new JSONObject(patternString);
            if (!mAvailable) {
                heVersion = 0;
            } else {
                JSONObject metaData = hapticObject.getJSONObject(HE_META_DATA_KEY);
                int heVersion2 = metaData.getInt(HE_VERSION_KEY);
                int richTapMajorVersion = getMajorVersion();
                int richTapMinorVersion = getMinorVersion();
                boolean checkPass = checkSdkSupport(richTapMajorVersion, richTapMinorVersion, heVersion2);
                if (checkPass) {
                    heVersion = heVersion2;
                } else {
                    VLog.e(TAG, "richtap version check failed, richTapMajorVersion:" + String.format("%x02", Integer.valueOf(richTapMajorVersion)) + " heVersion:" + heVersion2);
                    return;
                }
            }
            try {
                if (heVersion != 1) {
                    if (heVersion == 2) {
                        int seq = mSeq.getAndIncrement();
                        int pid = Process.myPid();
                        parseAndSendDataHe_2_0(seq, pid, heVersion, loop, interval, amplitude, freq, patternString);
                        return;
                    }
                    VLog.e(TAG, "unsupport he version heVersion:" + heVersion);
                    return;
                }
                try {
                    VivoHeParse.Pattern ptn = VivoHeParse.getSerializationDataHe_1_0(heVersion, patternString);
                    try {
                        data = ptn.getPatternData();
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeWithParam(data, loop, interval, amplitude, freq);
                        VibrationAttributes atrr = new VibrationAttributes.Builder().build();
                        this.mVibrator.vibrate(Process.myUid(), this.mPackageName, createPatternHe, "TCT-RICHTAP", atrr);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        VLog.w(TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    private int getRealLooper(int looper) {
        if (looper < 0) {
            if (looper == -1) {
                return Integer.MAX_VALUE;
            }
            return 0;
        }
        if (looper == 0) {
            return 1;
        }
        return looper;
    }

    public void start(int loop) {
        VLog.d(TAG, "start play pattern loop: " + loop);
        if (this.mEffect == null) {
            VLog.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            VLog.e(TAG, "looper is not correct realLooper: " + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    VLog.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        VLog.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        VLog.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, 0, 255, 0);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    VLog.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    public void start(int loop, final int interval, final int amplitude) {
        VLog.d(TAG, "start with loop:" + loop + " interval:" + interval + " amplitude:" + amplitude);
        boolean checkResult = checkParam(interval, amplitude, -1);
        if (!checkResult) {
            VLog.e(TAG, "wrong start param");
            return;
        }
        if (this.mEffect == null) {
            VLog.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            VLog.e(TAG, "looper is not correct realLooper:" + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    VLog.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        VLog.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        VLog.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, interval, amplitude, 0);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    VLog.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    public void start(int loop, final int interval, final int amplitude, final int freq) {
        VLog.d(TAG, "start with loop:" + loop + " interval:" + interval + " amplitude:" + amplitude + " freq:" + freq);
        boolean checkResult = checkParam(interval, amplitude, freq);
        if (!checkResult) {
            VLog.e(TAG, "wrong start param");
            return;
        }
        if (this.mEffect == null) {
            VLog.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            VLog.e(TAG, "looper is not correct realLooper:" + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    VLog.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        VLog.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        VLog.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, interval, amplitude, freq);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    VLog.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    public void updateInterval(int interval) {
        applyPatternHeParam(interval, -1, -1);
    }

    public void updateAmplitude(int amplitude) {
        applyPatternHeParam(-1, amplitude, -1);
    }

    public void updateFrequency(int freq) {
        applyPatternHeParam(-1, -1, freq);
    }

    public void updateParameter(int interval, int amplitude, int freq) {
        applyPatternHeParam(interval, amplitude, freq);
    }

    private boolean checkParam(int interval, int amplitude, int freq) {
        if (interval < -1 || amplitude < -1 || freq < -1 || freq > 255) {
            return false;
        }
        return true;
    }

    private void applyPatternHeParam(final int interval, final int amplitude, final int freq) {
        VLog.d(TAG, "start with  interval:" + interval + " amplitude:" + amplitude + " freq:" + freq);
        boolean checkResult = checkParam(interval, amplitude, freq);
        if (!checkResult) {
            VLog.e(TAG, "wrong param!");
            return;
        }
        try {
            if (this.mStarted) {
                mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeParameter(interval, amplitude, freq);
                            HapticPlayer.this.mVibrator.vibrate(Process.myUid(), HapticPlayer.this.mPackageName, createPatternHe, "TCT-RICHTAP", null);
                            VLog.d(HapticPlayer.TAG, "haptic apply param");
                        } catch (Exception e) {
                            e.printStackTrace();
                            VLog.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                        }
                    }
                });
            } else {
                VLog.d(TAG, "haptic player has not started");
            }
        } catch (Exception e) {
            e.printStackTrace();
            VLog.w(TAG, "The system doesn't integrate richTap software");
        }
    }

    public void stop() {
        if (this.mStarted) {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeParameter(0, 0, 0);
                        HapticPlayer.this.mVibrator.vibrate(Process.myUid(), HapticPlayer.this.mPackageName, createPatternHe, "TCT-RICHTAP", null);
                        VLog.d(HapticPlayer.TAG, "VHaptic play stop");
                    } catch (Exception e) {
                        e.printStackTrace();
                        VLog.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                }
            });
        } else {
            VLog.d(TAG, "haptic player has not started");
        }
    }
}
