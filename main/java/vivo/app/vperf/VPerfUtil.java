package vivo.app.vperf;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class VPerfUtil {
    public static final int MPCTLV3_GPU_IS_APP_BG = 1115832320;
    public static final int MPCTLV3_GPU_IS_APP_FG = 1115815936;
    public static final int UXE_EVENT_BINDAPP = 2;
    public static final int UXE_EVENT_DISPLAYED_ACT = 3;
    public static final int UXE_EVENT_GAME = 5;
    public static final int UXE_EVENT_KILL = 4;
    public static final int UXE_EVENT_PKG_INSTALL = 8;
    public static final int UXE_EVENT_PKG_UNINSTALL = 7;
    public static final int UXE_EVENT_SUB_LAUNCH = 6;
    public static final int UXE_TRIGGER = 1;
    public static final int VENDOR_FEEDBACK_LAUNCH_END_POINT = 5634;
    public static final int VENDOR_FEEDBACK_PA_FW = 5636;
    public static final int VENDOR_FEEDBACK_WORKLOAD_TYPE = 5633;
    public static final int VENDOR_HINT_ACTIVITY_BOOST = 4228;
    public static final int VENDOR_HINT_ANIM_BOOST = 4227;
    public static final int VENDOR_HINT_APP_UPDATE = 4242;
    public static final int VENDOR_HINT_BINDAPP = 4256;
    public static final int VENDOR_HINT_BOOST_RENDERTHREAD = 4246;
    public static final int VENDOR_HINT_DRAG_BOOST = 4231;
    public static final int VENDOR_HINT_DRAG_END = 4178;
    public static final int VENDOR_HINT_DRAG_START = 4177;
    public static final int VENDOR_HINT_FIRST_DRAW = 4162;
    public static final int VENDOR_HINT_FIRST_LAUNCH_BOOST = 4225;
    public static final int VENDOR_HINT_FOLD_BOOST = 4253;
    public static final int VENDOR_HINT_IME_LAUNCH_EVENT = 4255;
    public static final int VENDOR_HINT_KILL = 4243;
    public static final int VENDOR_HINT_MTP_BOOST = 4230;
    public static final int VENDOR_HINT_PACKAGE_INSTALL_BOOST = 4232;
    public static final int VENDOR_HINT_PERFORMANCE_MODE = 4241;
    public static final int VENDOR_HINT_PKG_INSTALL = 4259;
    public static final int VENDOR_HINT_PKG_UNINSTALL = 4260;
    public static final int VENDOR_HINT_ROTATION_ANIM_BOOST = 4240;
    public static final int VENDOR_HINT_ROTATION_LATENCY_BOOST = 4233;
    public static final int VENDOR_HINT_SCROLL_BOOST = 4224;
    public static final int VENDOR_HINT_SUBSEQ_LAUNCH_BOOST = 4226;
    public static final int VENDOR_HINT_TAP_EVENT = 4163;
    public static final int VENDOR_HINT_TOUCH_BOOST = 4229;
    public static final int VENDOR_HINT_VIVO_BOOST = 4230;
    public static final int VENDOR_HINT_WARM_LAUNCH = 4257;
    public static final int VIVO_ACTIVITY_SWITCH = 5;
    public static final int VIVO_COLD_LAUNCH = 1;
    public static final int VIVO_PACKAGE_SWITCH = 4;
    public static final int VIVO_SLIDE_UP = 6;
    public static final int VIVO_TECKET_SWITCH = 10;

    public class Scroll {
        public static final int HORIZONTAL = 2;
        public static final int PANEL_VIEW = 3;
        public static final int PREFILING = 4;
        public static final int VERTICAL = 1;

        public Scroll() {
        }
    }

    public class Launch {
        public static final int BOOST_CAMERA_COLD = 40;
        public static final int BOOST_GAME = 4;
        public static final int BOOST_V1 = 1;
        public static final int BOOST_V2 = 2;
        public static final int BOOST_V3 = 3;
        public static final int RESERVED_1 = 5;
        public static final int RESERVED_2 = 6;
        public static final int TYPE_ATTACH_APPLICATION = 103;
        public static final int TYPE_SERVICE_START = 100;
        public static final int TYPE_START_APP_FROM_BG = 102;
        public static final int TYPE_START_PROC = 101;

        public Launch() {
        }
    }

    public class Draw {
        public static final int EVENT_TYPE_V1 = 1;

        public Draw() {
        }
    }

    public class WorkloadType {
        public static final int APP = 1;
        public static final int BROWSER = 3;
        public static final int GAME = 2;
        public static final int NOT_KNOWN = 0;
        public static final int PREPROAPP = 4;

        public WorkloadType() {
        }
    }

    public class ScrollOptimizer {
        public static final int FLING_END = 0;
        public static final int FLING_START = 1;

        public ScrollOptimizer() {
        }
    }

    public class VivoCommonHint {
        public static final int VIVO_COMMON_HINT_SCROLL_BOOST_1 = 3412103;
        public static final int VIVO_COMMON_HINT_SCROLL_BOOST_2 = 429330560;

        public VivoCommonHint() {
        }
    }

    public static class Builder {
        private static final int BIG_CPU_MAX_FREQ_KEY = 1082146816;
        private static final int BIG_CPU_MIN_FREQ_KEY = 1082130432;
        private static final int GPU_DISABLE_KEY = 1115799552;
        private static final int L3_KEY = 1128267776;
        private static final int LLCCBW_KEY = 1124073472;
        private static final int POWER_COLLAPSE = 1077936128;
        private static final int SCHED_BOOST_KEY = 1086324736;
        private static final int SMALL_CPU_MAX_FREQ_KEY = 1082147072;
        private static final int SMALL_CPU_MIN_FREQ_KEY = 1082130688;
        private static final int STORAGE_CLK_SCALING_KEY = 1119944704;
        private static final int SUPER_CPU_MAX_FREQ_KEY = 1082147328;
        private static final int SUPER_CPU_MIN_FREQ_KEY = 1082130944;
        private int mBigCpuMaxFreq;
        private int mBigCpuMinFreq;
        private int mGpuDisable;
        private int mL3;
        private int mLLCCBW;
        private int mPowerCollapse;
        private int mSchedBoost;
        private int mSmallCpuMaxFreq;
        private int mSmallCpuMinFreq;
        private int mStorageClkScaling;
        private int mSuperCpuMaxFreq;
        private int mSuperCpuMinFreq;
        private HashMap<Integer, Integer> perfMaps;

        public class SDCHED_BOOST {
            public static final int SCHED_BOOST_0 = 0;
            public static final int SCHED_BOOST_1 = 1;
            public static final int SCHED_BOOST_2 = 2;
            public static final int SCHED_BOOST_3 = 3;

            public SDCHED_BOOST() {
            }
        }

        public Builder(HashMap<Integer, Integer> perfMaps) {
            this.mSchedBoost = 0;
            this.perfMaps = perfMaps;
        }

        public Builder() {
            this.mSchedBoost = 0;
            this.perfMaps = new HashMap<>();
        }

        public int[] translateToPerfList() throws Exception {
            int perfMapsSzie = this.perfMaps.size();
            if (perfMapsSzie <= 0) {
                try {
                    throw new Exception("EEOR:you must input right value for vperf !");
                } catch (Exception e) {
                    e.printStackTrace();
                    return new int[]{SCHED_BOOST_KEY, 0};
                }
            }
            int[] perfdata = new int[perfMapsSzie * 2];
            int i = 0;
            for (Map.Entry<Integer, Integer> entry : this.perfMaps.entrySet()) {
                int i2 = i + 1;
                perfdata[i] = entry.getKey().intValue();
                i = i2 + 1;
                perfdata[i2] = entry.getValue().intValue();
            }
            return perfdata;
        }

        public Builder setBigCpuMinFreq(int mBigCpuMinFreq) {
            this.mBigCpuMinFreq = mBigCpuMinFreq;
            this.perfMaps.put(Integer.valueOf(BIG_CPU_MIN_FREQ_KEY), Integer.valueOf(mBigCpuMinFreq));
            return this;
        }

        public Builder setBigCpuMaxFreq(int mBigCpuMaxFreq) {
            this.mBigCpuMaxFreq = mBigCpuMaxFreq;
            this.perfMaps.put(Integer.valueOf(BIG_CPU_MAX_FREQ_KEY), Integer.valueOf(mBigCpuMaxFreq));
            return this;
        }

        public Builder setSmallCpuMaxFreq(int mSmallCpuMaxFreq) {
            this.mSmallCpuMaxFreq = mSmallCpuMaxFreq;
            this.perfMaps.put(Integer.valueOf(SMALL_CPU_MAX_FREQ_KEY), Integer.valueOf(mSmallCpuMaxFreq));
            return this;
        }

        public Builder setSmallCpuMinFreq(int mSmallCpuMinFreq) {
            this.mSmallCpuMinFreq = mSmallCpuMinFreq;
            this.perfMaps.put(Integer.valueOf(SMALL_CPU_MIN_FREQ_KEY), Integer.valueOf(mSmallCpuMinFreq));
            return this;
        }

        public Builder setSuperCpuMaxFreq(int mSuperCpuMaxFreq) {
            this.mSuperCpuMaxFreq = mSuperCpuMaxFreq;
            this.perfMaps.put(Integer.valueOf(SUPER_CPU_MAX_FREQ_KEY), Integer.valueOf(mSuperCpuMaxFreq));
            return this;
        }

        public Builder setSuperCpuMinFreq(int mSuperCpuMinFreq) {
            this.mSuperCpuMinFreq = mSuperCpuMinFreq;
            this.perfMaps.put(Integer.valueOf(SUPER_CPU_MIN_FREQ_KEY), Integer.valueOf(mSuperCpuMinFreq));
            return this;
        }

        public Builder setSchedBoost(int mSchedBoost) {
            this.mSchedBoost = mSchedBoost;
            this.perfMaps.put(Integer.valueOf(SCHED_BOOST_KEY), Integer.valueOf(mSchedBoost));
            return this;
        }

        public Builder setPowerCollapse(int mPowerCollapse) {
            this.mPowerCollapse = mPowerCollapse;
            this.perfMaps.put(Integer.valueOf(POWER_COLLAPSE), Integer.valueOf(mPowerCollapse));
            return this;
        }

        public Builder setStorageClkScaling(int mStorageClkScaling) {
            this.mStorageClkScaling = mStorageClkScaling;
            this.perfMaps.put(Integer.valueOf(STORAGE_CLK_SCALING_KEY), Integer.valueOf(mStorageClkScaling));
            return this;
        }

        public Builder setLLCCBW(int mLLCCBW) {
            this.mLLCCBW = mLLCCBW;
            this.perfMaps.put(Integer.valueOf(LLCCBW_KEY), Integer.valueOf(mLLCCBW));
            return this;
        }

        public Builder setGpuDisable(int mGpuDisable) {
            this.mGpuDisable = mGpuDisable;
            this.perfMaps.put(Integer.valueOf(GPU_DISABLE_KEY), Integer.valueOf(mGpuDisable));
            return this;
        }

        public Builder setL3(int mL3) {
            this.mL3 = mL3;
            this.perfMaps.put(Integer.valueOf(L3_KEY), Integer.valueOf(mL3));
            return this;
        }
    }
}
