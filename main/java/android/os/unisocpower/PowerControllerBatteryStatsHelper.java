package android.os.unisocpower;

import android.os.BatteryStats;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Slog;
import android.util.UniFrameworkComponentFactory;

/* loaded from: classes3.dex */
public class PowerControllerBatteryStatsHelper {
    static final int MAX_LEVEL_STEPS = 200;
    static final String TAG = "PowerController.BattStats";
    private static PowerControllerBatteryStatsHelper sInstance;
    private long mLastLevelStepTime;
    private boolean mPowerControllerEnabled;
    private boolean DEBUG = true;
    private boolean DEBUG_MORE = false;
    private final long[] mFactorForModes = {1000, 1000, 1000, 1100, 1200, 1000, 1000};
    final BatteryStats.LevelStepTracker mLowModeDischargeStepTracker = new BatteryStats.LevelStepTracker(200);
    final BatteryStats.LevelStepTracker mNormalModeDischargeStepTracker = new BatteryStats.LevelStepTracker(200);
    final BatteryStats.LevelStepTracker mUltraModeDischargeStepTracker = new BatteryStats.LevelStepTracker(200);
    private long[] mDurationSpentInModes = new long[6];
    private int mCurrentMode = 1;
    private int mPreMode = 1;
    private final Object mLock = new Object();
    private long mLastLowPowerModeTime = 0;
    private long mLastNormalPowerModeTime = 0;
    private long mLastUltraSavingPowerModeTime = 0;

    public PowerControllerBatteryStatsHelper() {
        this.mPowerControllerEnabled = false;
        this.mPowerControllerEnabled = UniFrameworkComponentFactory.getInstance().getPowerManagerEx().isPowerControllerEnabled();
    }

    public static PowerControllerBatteryStatsHelper getInstance() {
        PowerControllerBatteryStatsHelper powerControllerBatteryStatsHelper;
        synchronized (PowerControllerBatteryStatsHelper.class) {
            if (sInstance == null) {
                sInstance = new PowerControllerBatteryStatsHelper();
            }
            powerControllerBatteryStatsHelper = sInstance;
        }
        return powerControllerBatteryStatsHelper;
    }

    public void init() {
        this.mLastLevelStepTime = -1L;
        this.mLowModeDischargeStepTracker.init();
        this.mNormalModeDischargeStepTracker.init();
        this.mUltraModeDischargeStepTracker.init();
    }

    public void clearTime() {
        this.mLastLevelStepTime = -1L;
        this.mLowModeDischargeStepTracker.clearTime();
        this.mNormalModeDischargeStepTracker.clearTime();
        this.mUltraModeDischargeStepTracker.clearTime();
    }

    public long computeTimePerLevel(long timePerLevel) {
        if (!this.mPowerControllerEnabled) {
            return timePerLevel;
        }
        int mode = this.mCurrentMode;
        long timePerLevelForLowMode = getTimePerLevel(3);
        long timePerLevelForNormalMode = getTimePerLevel(1);
        long timePerLevelForUltraMode = getTimePerLevel(4);
        long timePerLevelForCurrent = getTimePerLevel(mode);
        Slog.d(TAG, "timePerLevelForUltraMode:" + timePerLevelForUltraMode + ", timePerLevelForLowMode:" + timePerLevelForLowMode + ", timePerLevelForNormalMode:" + timePerLevelForNormalMode + ", timePerLevelForCurrent:" + timePerLevelForCurrent + ", timePerLevel:" + timePerLevel);
        if (timePerLevelForCurrent > 0) {
            Slog.d(TAG, "new timePerLevel for mode:" + mode + " is:" + timePerLevelForCurrent + ", timePerLevel:" + timePerLevel);
            return timePerLevelForCurrent;
        }
        if (timePerLevelForLowMode < 0 && timePerLevelForNormalMode < 0 && timePerLevelForUltraMode < 0) {
            Slog.d(TAG, "new timePerLevel for mode:" + mode + " is:" + timePerLevel + ", timePerLevel:" + timePerLevel);
            return timePerLevel;
        }
        Slog.d(TAG, "new timePerLevel for mode:" + mode + " is:" + timePerLevel + ", timePerLevel:" + timePerLevel);
        return timePerLevel;
    }

    public void addLevelSteps(int numStepLevels, long modeBits, long elapsedRealtime) {
        long now = SystemClock.elapsedRealtime();
        Slog.d(TAG, "now:" + now + ", elapsedRealtime:" + elapsedRealtime + ", numStepLevels:" + numStepLevels + ", mLastLevelStepTime:" + this.mLastLevelStepTime);
        if (this.mLastLevelStepTime >= 0) {
            updateDurationSpentInMode(this.mCurrentMode, elapsedRealtime);
            long lastLevelStepTime = this.mLastLevelStepTime;
            this.mLastLevelStepTime = elapsedRealtime;
            long timeForLowMode = getTimeSpentInMode(3, lastLevelStepTime, elapsedRealtime);
            long timeForNormalMode = getTimeSpentInMode(1, lastLevelStepTime, elapsedRealtime);
            long timeForUltraMode = getTimeSpentInMode(4, lastLevelStepTime, elapsedRealtime);
            long timeForCurrentMode = getTimeSpentInMode(this.mCurrentMode, lastLevelStepTime, elapsedRealtime);
            Slog.d(TAG, "timeForLowMode:" + timeForLowMode + ", timeForNormalMode:" + timeForNormalMode + ", timeForUltraMode:" + timeForUltraMode + ", timeForCurrentMode:" + timeForCurrentMode + ", ((elapsedRealtime - lastLevelStepTime) *900/1000):" + (((elapsedRealtime - lastLevelStepTime) * 900) / 1000));
            clearDurationSpentInAllMode();
            BatteryStats.LevelStepTracker dischargeStepTracker = getLevelStepTracker(this.mCurrentMode);
            if (dischargeStepTracker == null) {
                return;
            }
            if (timeForCurrentMode >= ((elapsedRealtime - lastLevelStepTime) * 900) / 1000 || (timeForCurrentMode > 0 && dischargeStepTracker.mLastStepTime < 0)) {
                dischargeStepTracker.addLevelSteps(numStepLevels, modeBits, elapsedRealtime);
                Slog.d(TAG, "addLevelSteps: for mode:" + this.mCurrentMode + ", mNumStepDurations:" + dischargeStepTracker.mNumStepDurations + ", timePerLevel:" + dischargeStepTracker.computeTimePerLevel());
                updateLevelStepsForOtherMode(numStepLevels, modeBits, elapsedRealtime, lastLevelStepTime);
                return;
            }
            updateLevelStepsForAllMode(numStepLevels, modeBits, elapsedRealtime);
            return;
        }
        this.mLastLevelStepTime = elapsedRealtime;
        BatteryStats.LevelStepTracker stepTracker = getLevelStepTracker(this.mCurrentMode);
        if (stepTracker != null && stepTracker.mLastStepTime < 0) {
            stepTracker.addLevelSteps(numStepLevels, modeBits, elapsedRealtime);
            Slog.d(TAG, "addLevelSteps: first level update: for mode:" + this.mCurrentMode + ", mNumStepDurations:" + stepTracker.mNumStepDurations + ", timePerLevel:" + stepTracker.computeTimePerLevel());
            updateLevelStepsForOtherMode(numStepLevels, modeBits, elapsedRealtime, this.mLastLevelStepTime);
        }
    }

    public void updatePowerMode(int newMode) {
        long now = SystemClock.elapsedRealtime();
        Slog.d(TAG, "updatePowerMode: new mode:" + newMode + ", now:" + now);
        this.mPreMode = this.mCurrentMode;
        this.mCurrentMode = newMode;
        if (3 == this.mCurrentMode) {
            this.mLastLowPowerModeTime = now;
        } else if (4 == this.mCurrentMode) {
            this.mLastUltraSavingPowerModeTime = now;
        } else if (1 == this.mCurrentMode) {
            this.mLastNormalPowerModeTime = now;
        }
        updateDurationSpentInMode(this.mPreMode, now);
    }

    public void readFromParcel(Parcel in) {
        this.mPreMode = in.readInt();
        this.mCurrentMode = in.readInt();
        this.mLowModeDischargeStepTracker.readFromParcel(in);
        this.mNormalModeDischargeStepTracker.readFromParcel(in);
        this.mUltraModeDischargeStepTracker.readFromParcel(in);
        if (this.DEBUG_MORE) {
            Slog.d(TAG, "readFromParcel: mLowModeDischargeStepTracker.mNumStepDurations:" + this.mLowModeDischargeStepTracker.mNumStepDurations + ", mNormalModeDischargeStepTracker.mNumStepDurations:" + this.mNormalModeDischargeStepTracker.mNumStepDurations + ", mUltraModeDischargeStepTracker.mNumStepDurations:" + this.mUltraModeDischargeStepTracker.mNumStepDurations);
        }
    }

    public void writeToParcel(Parcel out) {
        out.writeInt(this.mPreMode);
        out.writeInt(this.mCurrentMode);
        this.mLowModeDischargeStepTracker.writeToParcel(out);
        this.mNormalModeDischargeStepTracker.writeToParcel(out);
        this.mUltraModeDischargeStepTracker.writeToParcel(out);
        if (this.DEBUG_MORE) {
            Slog.d(TAG, "writeToParcel:mLowModeDischargeStepTracker.mNumStepDurations:" + this.mLowModeDischargeStepTracker.mNumStepDurations + ", mNormalModeDischargeStepTracker.mNumStepDurations:" + this.mNormalModeDischargeStepTracker.mNumStepDurations + ", mUltraModeDischargeStepTracker.mNumStepDurations:" + this.mUltraModeDischargeStepTracker.mNumStepDurations);
        }
    }

    public void dumpTimePerLevel() {
        if (this.DEBUG) {
            Slog.d(TAG, "dumpTimePerLevel:mLowModeDischargeStepTracker.mNumStepDurations:" + this.mLowModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mLowModeDischargeStepTracker: " + this.mLowModeDischargeStepTracker.computeTimePerLevel() + ", mNormalModeDischargeStepTracker.mNumStepDurations:" + this.mNormalModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mNormalModeDischargeStepTracker: " + this.mNormalModeDischargeStepTracker.computeTimePerLevel() + ", mUltraModeDischargeStepTracker.mNumStepDurations:" + this.mUltraModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mUltraModeDischargeStepTracker: " + this.mUltraModeDischargeStepTracker.computeTimePerLevel());
        }
    }

    private long getTimePerLevel(int mode) {
        BatteryStats.LevelStepTracker dischargeStepTracker = getLevelStepTracker(mode);
        if (this.DEBUG_MORE) {
            Slog.d(TAG, "getTimePerLevel: for mode:" + mode + ", dischargeStepTracker:" + dischargeStepTracker);
        }
        if (dischargeStepTracker == null) {
            return -1L;
        }
        if (this.DEBUG_MORE) {
            Slog.d(TAG, "getTimePerLevel: for mode:" + mode + ", mNumStepDurations:" + dischargeStepTracker.mNumStepDurations);
        }
        if (dischargeStepTracker.mNumStepDurations < 1) {
            return -1L;
        }
        long msPerLevel = dischargeStepTracker.computeTimePerLevel();
        if (msPerLevel <= 0) {
            return -1L;
        }
        return msPerLevel;
    }

    private long getLastModeTime(int mode) {
        if (1 == mode) {
            long lastModeTime = this.mLastNormalPowerModeTime;
            return lastModeTime;
        }
        if (3 == mode) {
            long lastModeTime2 = this.mLastLowPowerModeTime;
            return lastModeTime2;
        }
        if (4 != mode) {
            return 0L;
        }
        long lastModeTime3 = this.mLastUltraSavingPowerModeTime;
        return lastModeTime3;
    }

    private BatteryStats.LevelStepTracker getLevelStepTracker(int mode) {
        if (1 == mode) {
            BatteryStats.LevelStepTracker dischargeStepTracker = this.mNormalModeDischargeStepTracker;
            return dischargeStepTracker;
        }
        if (3 == mode) {
            BatteryStats.LevelStepTracker dischargeStepTracker2 = this.mLowModeDischargeStepTracker;
            return dischargeStepTracker2;
        }
        if (4 != mode) {
            return null;
        }
        BatteryStats.LevelStepTracker dischargeStepTracker3 = this.mUltraModeDischargeStepTracker;
        return dischargeStepTracker3;
    }

    private long getTimeSpentInMode(int mode, long lastStepLevelTime, long now) {
        if (mode < 6 && mode >= 0) {
            return this.mDurationSpentInModes[mode];
        }
        long modeTime = getLastModeTime(mode);
        if (modeTime <= 0) {
            return 0L;
        }
        if (mode == this.mCurrentMode) {
            if (lastStepLevelTime > modeTime) {
                return now - lastStepLevelTime;
            }
            return now - modeTime;
        }
        if (mode == this.mPreMode) {
            long currentModeTime = getLastModeTime(this.mCurrentMode);
            if (lastStepLevelTime <= modeTime) {
                return currentModeTime - modeTime;
            }
            if (lastStepLevelTime > currentModeTime) {
                return 0L;
            }
            return currentModeTime - lastStepLevelTime;
        }
        long preModeTime = getLastModeTime(this.mPreMode);
        if (lastStepLevelTime <= modeTime) {
            return preModeTime - modeTime;
        }
        if (lastStepLevelTime > preModeTime) {
            return 0L;
        }
        return preModeTime - lastStepLevelTime;
    }

    private void updateDurationSpentInMode(int mode, long now) {
        if (mode >= 6 || mode < 0) {
            return;
        }
        long modeTime = getLastModeTime(mode);
        if (modeTime <= this.mLastLevelStepTime) {
            long[] jArr = this.mDurationSpentInModes;
            jArr[mode] = jArr[mode] + (now - this.mLastLevelStepTime);
        } else {
            long[] jArr2 = this.mDurationSpentInModes;
            jArr2[mode] = jArr2[mode] + (now - modeTime);
        }
    }

    private void clearDurationSpentInAllMode() {
        for (int i = this.mDurationSpentInModes.length - 1; i >= 0; i--) {
            this.mDurationSpentInModes[i] = 0;
        }
    }

    private void updateLevelStepsForOtherMode(int numStepLevels, long modeBits, long elapsedRealtime, long lastLevelStepTime) {
        if (this.mCurrentMode == 3) {
            long newElapsedRealtime = ((this.mFactorForModes[1] * elapsedRealtime) / this.mFactorForModes[3]) + (((this.mFactorForModes[3] - this.mFactorForModes[1]) * lastLevelStepTime) / this.mFactorForModes[3]);
            this.mNormalModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime);
            this.mNormalModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
            long newElapsedRealtime2 = ((this.mFactorForModes[4] * elapsedRealtime) / this.mFactorForModes[3]) + ((lastLevelStepTime * (this.mFactorForModes[3] - this.mFactorForModes[4])) / this.mFactorForModes[3]);
            this.mUltraModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime2);
            this.mUltraModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
        } else if (this.mCurrentMode == 1) {
            long newElapsedRealtime3 = ((this.mFactorForModes[3] * elapsedRealtime) / this.mFactorForModes[1]) + (((this.mFactorForModes[1] - this.mFactorForModes[3]) * lastLevelStepTime) / this.mFactorForModes[1]);
            this.mLowModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime3);
            this.mLowModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
            long newElapsedRealtime4 = ((this.mFactorForModes[4] * elapsedRealtime) / this.mFactorForModes[1]) + ((lastLevelStepTime * (this.mFactorForModes[1] - this.mFactorForModes[4])) / this.mFactorForModes[1]);
            this.mUltraModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime4);
            this.mUltraModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
        } else if (this.mCurrentMode == 4) {
            long newElapsedRealtime5 = ((this.mFactorForModes[1] * elapsedRealtime) / this.mFactorForModes[4]) + (((this.mFactorForModes[4] - this.mFactorForModes[1]) * lastLevelStepTime) / this.mFactorForModes[4]);
            this.mNormalModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime5);
            this.mNormalModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
            long newElapsedRealtime6 = ((this.mFactorForModes[3] * elapsedRealtime) / this.mFactorForModes[4]) + ((lastLevelStepTime * (this.mFactorForModes[4] - this.mFactorForModes[3])) / this.mFactorForModes[4]);
            this.mLowModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, newElapsedRealtime6);
            this.mLowModeDischargeStepTracker.mLastStepTime = elapsedRealtime;
        }
        if (this.DEBUG) {
            Slog.d(TAG, "updateLevelStepsForOtherMode:mLowModeDischargeStepTracker.mNumStepDurations:" + this.mLowModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mLowModeDischargeStepTracker: " + this.mLowModeDischargeStepTracker.computeTimePerLevel() + ", mNormalModeDischargeStepTracker.mNumStepDurations:" + this.mNormalModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mNormalModeDischargeStepTracker: " + this.mNormalModeDischargeStepTracker.computeTimePerLevel() + ", mUltraModeDischargeStepTracker.mNumStepDurations:" + this.mUltraModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mUltraModeDischargeStepTracker: " + this.mUltraModeDischargeStepTracker.computeTimePerLevel());
        }
    }

    private void updateLevelStepsForAllMode(int numStepLevels, long modeBits, long elapsedRealtime) {
        this.mNormalModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, elapsedRealtime);
        this.mUltraModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, elapsedRealtime);
        this.mLowModeDischargeStepTracker.addLevelSteps(numStepLevels, modeBits, elapsedRealtime);
        if (this.DEBUG) {
            Slog.d(TAG, "updateLevelStepsForAllMode:mLowModeDischargeStepTracker.mNumStepDurations:" + this.mLowModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mLowModeDischargeStepTracker: " + this.mLowModeDischargeStepTracker.computeTimePerLevel() + ", mNormalModeDischargeStepTracker.mNumStepDurations:" + this.mNormalModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mNormalModeDischargeStepTracker: " + this.mNormalModeDischargeStepTracker.computeTimePerLevel() + ", mUltraModeDischargeStepTracker.mNumStepDurations:" + this.mUltraModeDischargeStepTracker.mNumStepDurations + " timePerLevel for mUltraModeDischargeStepTracker: " + this.mUltraModeDischargeStepTracker.computeTimePerLevel());
        }
    }
}
