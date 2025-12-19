package android.net;

import android.util.ArrayMap;
import com.android.internal.logging.nano.MetricsProto;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class VivoNetworkConstants {
    public static final int EXPORT_OPTIMIZE_TYPE_DUAL_WIFI = 2;
    public static final int EXPORT_OPTIMIZE_TYPE_POINT = 1;
    public static final int EXPORT_OPTIMIZE_TYPE_POINT_AND_DUAL_WIFI = 3;
    public static final int EXPORT_OPTIMIZE_TYPE_POINT_AND_VPN = 5;
    public static final int EXPORT_OPTIMIZE_TYPE_VPN = 4;
    public static final int GAME_LIST_TYPE_CLOSING_EXTRA_SUB = 2;
    public static final int GAME_LIST_TYPE_GAME_CUBE_DISPLAY = 1;
    public static final int GAME_OPTIMIZE_TYPE_CELLULAR_LLM = 4;
    public static final int GAME_OPTIMIZE_TYPE_CONTINUOUS_HIGH_LATENCY_CLOSE_ENDC = 256;
    public static final int GAME_OPTIMIZE_TYPE_CONTINUOUS_HIGH_LATENCY_SNS = 128;
    public static final int GAME_OPTIMIZE_TYPE_DUAL_WIFI_ACC = 4096;
    public static final int GAME_OPTIMIZE_TYPE_FORBID_WIFI_SCANNING = 1024;
    public static final int GAME_OPTIMIZE_TYPE_IMS_NOT_REG_CLOSE_VOLTE = 16;
    public static final int GAME_OPTIMIZE_TYPE_IMS_REREGISTER_RESUBSCRIBE = 32;
    public static final int GAME_OPTIMIZE_TYPE_IMS_REREGISTER_RESUBSCRIBE_DETAIL = 64;
    public static final int GAME_OPTIMIZE_TYPE_NONE = 0;
    public static final int GAME_OPTIMIZE_TYPE_QDISC_GAME_PKG_FIRST = 2;
    public static final int GAME_OPTIMIZE_TYPE_SPECIFIC_SCENE_CLOSE_FIVE_G = 8;
    public static final int GAME_OPTIMIZE_TYPE_SPECIFIC_SCENE_HIGH_LATENCY_CLOSE_FIVE_G = 512;
    public static final int GAME_OPTIMIZE_TYPE_VPN = 32768;
    public static final int GAME_OPTIMIZE_TYPE_WIFI_CELLULAR_ACC = 8192;
    public static final int GAME_OPTIMIZE_TYPE_WIFI_GAME_PKG_LOSS_RETRANSMISSION = 2048;
    public static final int GAME_OPTIMIZE_TYPE_WIFI_GAMING_MODE = 65536;
    public static final int GAME_OPTIMIZE_TYPE_WIFI_ROAMING_OR_SWITCH = 16384;
    public static final int THRESHOLD_LEVEL_BAD = 3;
    public static final int THRESHOLD_LEVEL_GOOD = 1;
    public static final int THRESHOLD_LEVEL_MID = 2;
    public static final ArrayMap<String, LatencyThresholdInfo> sLatencyThresholdInfo = new ArrayMap<>();
    public static final ArrayList<Integer> sPointOptimization = new ArrayList<>();

    public static class LatencyThresholdInfo {
        public final int mLatencyThreshold1;
        public final int mLatencyThreshold2;
        public final int mLatencyThresholdMax;

        public LatencyThresholdInfo(int threshold1, int threshold2, int thresholdMax) {
            this.mLatencyThreshold1 = threshold1;
            this.mLatencyThreshold2 = threshold2;
            this.mLatencyThresholdMax = thresholdMax;
        }
    }

    static {
        sLatencyThresholdInfo.put("com.tencent.tmgp.sgame", new LatencyThresholdInfo(100, 200, 460));
        sLatencyThresholdInfo.put("com.tencent.tmgp.pubgmhd", new LatencyThresholdInfo(100, 300, 999));
        sLatencyThresholdInfo.put("com.tencent.jkchess", new LatencyThresholdInfo(99, 200, 999));
        sLatencyThresholdInfo.put("com.tencent.KiHan", new LatencyThresholdInfo(99, 200, 500));
        sLatencyThresholdInfo.put("com.miHoYo.Yuanshen", new LatencyThresholdInfo(99, 200, 999));
        sLatencyThresholdInfo.put("com.tencent.lolm", new LatencyThresholdInfo(99, 200, 999));
        sLatencyThresholdInfo.put("com.tencent.tmgp.cf", new LatencyThresholdInfo(130, 199, 206));
        sLatencyThresholdInfo.put("com.tencent.tmgp.dnf", new LatencyThresholdInfo(100, 200, 500));
        sLatencyThresholdInfo.put("com.miHoYo.hkrpg", new LatencyThresholdInfo(199, 399, 999));
        sLatencyThresholdInfo.put("com.tencent.mf.uam", new LatencyThresholdInfo(120, 300, 360));
        sLatencyThresholdInfo.put("com.tencent.tmgp.speedmobile", new LatencyThresholdInfo(99, 200, 460));
        sLatencyThresholdInfo.put("com.tencent.tmgp.cod", new LatencyThresholdInfo(130, 200, 200));
        sLatencyThresholdInfo.put("com.netease.party.vivo", new LatencyThresholdInfo(100, 200, 450));
        sLatencyThresholdInfo.put("com.qqgame.hlddz", new LatencyThresholdInfo(199, 299, 1000));
        sLatencyThresholdInfo.put("com.netease.yhtj.vivo", new LatencyThresholdInfo(100, 200, 999));
        sLatencyThresholdInfo.put("com.netease.dwrg5.vivo", new LatencyThresholdInfo(100, 200, MetricsProto.MetricsEvent.FIELD_SETTINGS_PREFERENCE_CHANGE_FLOAT_VALUE));
        sLatencyThresholdInfo.put("com.tencent.af", new LatencyThresholdInfo(100, 200, 298));
        sLatencyThresholdInfo.put("com.netease.hyxd.vivo", new LatencyThresholdInfo(49, 99, 999));
        sLatencyThresholdInfo.put("com.tencent.ig", new LatencyThresholdInfo(230, 460, MetricsProto.MetricsEvent.ACTION_PERMISSION_REVOKE_CALL_PHONE));
        sLatencyThresholdInfo.put("com.ngame.allstar.india", new LatencyThresholdInfo(99, 149, 200));
        sLatencyThresholdInfo.put("com.dts.freefireth", new LatencyThresholdInfo(199, 998, 999));
        sLatencyThresholdInfo.put("com.mobile.legends", new LatencyThresholdInfo(99, 199, 511));
        sLatencyThresholdInfo.put("com.tencent.tmgp.sgamece", new LatencyThresholdInfo(100, 200, 460));
        sLatencyThresholdInfo.put("com.tencent.tmgp.pubgm", new LatencyThresholdInfo(100, 300, 999));
        sLatencyThresholdInfo.put("com.garena.game.kgtw", new LatencyThresholdInfo(99, 149, 200));
        sLatencyThresholdInfo.put("com.netease.ko", new LatencyThresholdInfo(49, 199, 999));
        sPointOptimization.add(64);
        sPointOptimization.add(128);
        sPointOptimization.add(256);
        sPointOptimization.add(512);
        sPointOptimization.add(1024);
        sPointOptimization.add(2048);
        sPointOptimization.add(8192);
        sPointOptimization.add(16384);
    }
}
