package android.os;

import android.content.Context;
import android.media.AudioManager;
import android.os.RichTapVibrationEffect;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.vibrator.SystemVibratorExtension;
import android.os.vibrator.VibratorInfoFactory;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class SystemVibrator extends Vibrator {
    private static final String TAG = "Vibrator";
    private AudioManager mAudioManager;
    private final ArrayList<MultiVibratorStateListener> mBrokenListeners;
    private final String mCallerPackageName;
    private final Context mContext;
    private final Object mLock;
    private final ArrayMap<Vibrator.OnVibratorStateChangedListener, MultiVibratorStateListener> mRegisteredListeners;
    private final int[] mVibratorIds;
    private VibratorInfo mVibratorInfo;
    private final VibratorManager mVibratorManager;

    public SystemVibrator(Context context) {
        super(context);
        this.mBrokenListeners = new ArrayList<>();
        this.mRegisteredListeners = new ArrayMap<>();
        this.mLock = new Object();
        this.mContext = context;
        this.mVibratorManager = (VibratorManager) this.mContext.getSystemService(VibratorManager.class);
        if (this.mVibratorManager != null) {
            this.mVibratorIds = this.mVibratorManager.getVibratorIds();
        } else {
            this.mVibratorIds = new int[0];
        }
        this.mCallerPackageName = context.getOpPackageName();
        this.mAudioManager = (AudioManager) this.mContext.getSystemService("audio");
    }

    @Override // android.os.Vibrator
    public VibratorInfo getInfo() {
        synchronized (this.mLock) {
            if (this.mVibratorInfo != null) {
                return this.mVibratorInfo;
            }
            if (this.mVibratorManager == null) {
                Log.w(TAG, "Failed to retrieve vibrator info; no vibrator manager.");
                return VibratorInfo.EMPTY_VIBRATOR_INFO;
            }
            int[] vibratorIds = this.mVibratorManager.getVibratorIds();
            if (vibratorIds.length == 0) {
                VibratorInfo vibratorInfo = VibratorInfo.EMPTY_VIBRATOR_INFO;
                this.mVibratorInfo = vibratorInfo;
                return vibratorInfo;
            }
            VibratorInfo[] vibratorInfos = new VibratorInfo[vibratorIds.length];
            for (int i = 0; i < vibratorIds.length; i++) {
                Vibrator vibrator = this.mVibratorManager.getVibrator(vibratorIds[i]);
                if (vibrator instanceof NullVibrator) {
                    Log.w(TAG, "Vibrator manager service not ready; Info not yet available for vibrator: " + vibratorIds[i]);
                    return VibratorInfo.EMPTY_VIBRATOR_INFO;
                }
                vibratorInfos[i] = vibrator.getInfo();
            }
            VibratorInfo vibratorInfoCreate = VibratorInfoFactory.create(-1, vibratorInfos);
            this.mVibratorInfo = vibratorInfoCreate;
            return vibratorInfoCreate;
        }
    }

    @Override // android.os.Vibrator
    public boolean hasVibrator() {
        if (this.mVibratorManager != null) {
            return this.mVibratorManager.getVibratorIds().length > 0;
        }
        Log.w(TAG, "Failed to check if vibrator exists; no vibrator manager.");
        return false;
    }

    @Override // android.os.Vibrator
    public boolean isVibrating() {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return false;
        }
        for (int vibratorId : this.mVibratorManager.getVibratorIds()) {
            if (this.mVibratorManager.getVibrator(vibratorId).isVibrating()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Vibrator
    public void addVibratorStateListener(Vibrator.OnVibratorStateChangedListener listener) {
        Objects.requireNonNull(listener);
        if (this.mContext == null) {
            Log.w(TAG, "Failed to add vibrate state listener; no vibrator context.");
        } else {
            addVibratorStateListener(this.mContext.getMainExecutor(), listener);
        }
    }

    @Override // android.os.Vibrator
    public void addVibratorStateListener(Executor executor, Vibrator.OnVibratorStateChangedListener listener) {
        Objects.requireNonNull(listener);
        Objects.requireNonNull(executor);
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to add vibrate state listener; no vibrator manager.");
            return;
        }
        MultiVibratorStateListener delegate = null;
        try {
            synchronized (this.mRegisteredListeners) {
                if (this.mRegisteredListeners.containsKey(listener)) {
                    Log.w(TAG, "Listener already registered.");
                    if (0 != 0 && delegate.hasRegisteredListeners()) {
                        synchronized (this.mBrokenListeners) {
                            this.mBrokenListeners.add(null);
                        }
                    }
                    tryUnregisterBrokenListeners();
                    return;
                }
                MultiVibratorStateListener delegate2 = new MultiVibratorStateListener(executor, listener);
                delegate2.register(this.mVibratorManager);
                this.mRegisteredListeners.put(listener, delegate2);
                MultiVibratorStateListener delegate3 = null;
                if (0 != 0 && delegate3.hasRegisteredListeners()) {
                    synchronized (this.mBrokenListeners) {
                        this.mBrokenListeners.add(null);
                    }
                }
                tryUnregisterBrokenListeners();
            }
        } catch (Throwable th) {
            if (0 != 0 && delegate.hasRegisteredListeners()) {
                synchronized (this.mBrokenListeners) {
                    this.mBrokenListeners.add(null);
                }
            }
            tryUnregisterBrokenListeners();
            throw th;
        }
    }

    @Override // android.os.Vibrator
    public void removeVibratorStateListener(Vibrator.OnVibratorStateChangedListener listener) {
        Objects.requireNonNull(listener);
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to remove vibrate state listener; no vibrator manager.");
            return;
        }
        synchronized (this.mRegisteredListeners) {
            if (this.mRegisteredListeners.containsKey(listener)) {
                MultiVibratorStateListener delegate = this.mRegisteredListeners.get(listener);
                delegate.unregister(this.mVibratorManager);
                this.mRegisteredListeners.remove(listener);
            }
        }
        tryUnregisterBrokenListeners();
    }

    @Override // android.os.Vibrator
    public boolean hasAmplitudeControl() {
        return getInfo().hasAmplitudeControl();
    }

    @Override // android.os.Vibrator
    public boolean setAlwaysOnEffect(int uid, String opPkg, int alwaysOnId, VibrationEffect effect, VibrationAttributes attrs) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to set always-on effect; no vibrator manager.");
            return false;
        }
        CombinedVibration combinedEffect = CombinedVibration.createParallel(effect);
        return this.mVibratorManager.setAlwaysOnEffect(uid, opPkg, alwaysOnId, combinedEffect, attrs);
    }

    @Override // android.os.Vibrator
    public void vibrate(int uid, String opPkg, VibrationEffect effect, String reason, VibrationAttributes attributes) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return;
        }
        if (SystemVibratorExtension.IS_LINEAR_MOTOR) {
            if (!(effect instanceof VibrationEffect.Composed)) {
                if (effect instanceof RichTapVibrationEffect.PatternHe) {
                    CombinedVibration combinedEffect = CombinedVibration.createParallel(effect);
                    this.mVibratorManager.vibrate(uid, opPkg, combinedEffect, "VHapticHeConfig", attributes);
                    return;
                } else if (effect instanceof RichTapVibrationEffect.PatternHeParameter) {
                    RichTapVibrationEffect.PatternHeParameter o = (RichTapVibrationEffect.PatternHeParameter) effect;
                    ((SystemVibratorManager) this.mVibratorManager).updateHeVibratonBaseParams(uid, o.getInterval(), o.getAmplitude(), o.getFreq());
                    return;
                } else if (effect instanceof RichTapVibrationEffect.ExtPrebaked) {
                    Log.d(TAG, "VHaptic aac prabked details: " + effect.toString());
                    return;
                }
            }
            int id = SystemVibratorExtension.inputMethodCastToEffectID(opPkg, effect);
            if (id > 0) {
                vibratorPro(id, -1L, 2);
                return;
            }
        }
        if (SystemVibratorExtension.isSegmentContinuousZeroInvalidComposed(effect) != null) {
            effect = SystemVibratorExtension.isSegmentContinuousZeroInvalidComposed(effect);
        }
        if (this.mVibratorIds.length > 1) {
            CombinedVibration combinedEffect2 = CombinedVibration.startParallel().addVibrator(this.mVibratorIds[0], effect).combine();
            this.mVibratorManager.vibrate(uid, opPkg, combinedEffect2, reason, attributes);
        } else {
            CombinedVibration combinedEffect3 = CombinedVibration.createParallel(effect);
            this.mVibratorManager.vibrate(uid, opPkg, combinedEffect3, reason, attributes);
        }
    }

    @Override // android.os.Vibrator
    public void performHapticFeedback(int constant, boolean always, String reason, boolean fromIme) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to perform haptic feedback; no vibrator manager.");
        } else if (constant >= 50 && constant <= 300) {
            SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(constant, always, reason, fromIme);
            vibrateInternal(config);
        } else {
            this.mVibratorManager.performHapticFeedback(constant, always, reason, fromIme);
        }
    }

    @Override // android.os.Vibrator
    public void cancel() {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to cancel vibrate; no vibrator manager.");
        } else {
            this.mVibratorManager.cancel();
        }
    }

    @Override // android.os.Vibrator
    public void cancel(int usageFilter) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to cancel vibrate; no vibrator manager.");
        } else {
            this.mVibratorManager.cancel(usageFilter);
        }
    }

    private void tryUnregisterBrokenListeners() {
        synchronized (this.mBrokenListeners) {
            try {
                int i = this.mBrokenListeners.size();
                while (true) {
                    i--;
                    if (i < 0) {
                        break;
                    }
                    this.mBrokenListeners.get(i).unregister(this.mVibratorManager);
                    this.mBrokenListeners.remove(i);
                }
            } catch (RuntimeException e) {
                Log.w(TAG, "Failed to unregister broken listener", e);
            }
        }
    }

    private static class SingleVibratorStateListener implements Vibrator.OnVibratorStateChangedListener {
        private final MultiVibratorStateListener mAllVibratorsListener;
        private final int mVibratorIdx;

        SingleVibratorStateListener(MultiVibratorStateListener listener, int vibratorIdx) {
            this.mAllVibratorsListener = listener;
            this.mVibratorIdx = vibratorIdx;
        }

        @Override // android.os.Vibrator.OnVibratorStateChangedListener
        public void onVibratorStateChanged(boolean isVibrating) {
            this.mAllVibratorsListener.onVibrating(this.mVibratorIdx, isVibrating);
        }
    }

    public static class MultiVibratorStateListener {
        private final Vibrator.OnVibratorStateChangedListener mDelegate;
        private final Executor mExecutor;
        private int mInitializedMask;
        private int mVibratingMask;
        private final Object mLock = new Object();
        private final SparseArray<SingleVibratorStateListener> mVibratorListeners = new SparseArray<>();

        public MultiVibratorStateListener(Executor executor, Vibrator.OnVibratorStateChangedListener listener) {
            this.mExecutor = executor;
            this.mDelegate = listener;
        }

        public boolean hasRegisteredListeners() {
            boolean z;
            synchronized (this.mLock) {
                z = this.mVibratorListeners.size() > 0;
            }
            return z;
        }

        public void register(VibratorManager vibratorManager) {
            int[] vibratorIds = vibratorManager.getVibratorIds();
            synchronized (this.mLock) {
                for (int i = 0; i < vibratorIds.length; i++) {
                    int vibratorId = vibratorIds[i];
                    SingleVibratorStateListener listener = new SingleVibratorStateListener(this, i);
                    try {
                        vibratorManager.getVibrator(vibratorId).addVibratorStateListener(this.mExecutor, listener);
                        this.mVibratorListeners.put(vibratorId, listener);
                    } catch (RuntimeException e) {
                        try {
                            unregister(vibratorManager);
                        } catch (RuntimeException e1) {
                            Log.w(SystemVibrator.TAG, "Failed to unregister listener while recovering from a failed register call", e1);
                        }
                        throw e;
                    }
                }
            }
        }

        public void unregister(VibratorManager vibratorManager) {
            synchronized (this.mLock) {
                int i = this.mVibratorListeners.size();
                while (true) {
                    i--;
                    if (i >= 0) {
                        int vibratorId = this.mVibratorListeners.keyAt(i);
                        SingleVibratorStateListener listener = this.mVibratorListeners.valueAt(i);
                        vibratorManager.getVibrator(vibratorId).removeVibratorStateListener(listener);
                        this.mVibratorListeners.removeAt(i);
                    }
                }
            }
        }

        public void onVibrating(final int vibratorIdx, final boolean vibrating) {
            this.mExecutor.execute(new Runnable() { // from class: android.os.SystemVibrator$MultiVibratorStateListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onVibrating$0(vibratorIdx, vibrating);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVibrating$0(int vibratorIdx, boolean vibrating) {
            boolean isAnyVibrating;
            int allInitializedMask;
            synchronized (this.mLock) {
                int i = 1;
                int allInitializedMask2 = (1 << this.mVibratorListeners.size()) - 1;
                boolean previousIsAnyVibrating = this.mVibratingMask != 0;
                boolean previousAreAllInitialized = this.mInitializedMask == allInitializedMask2;
                int vibratorMask = 1 << vibratorIdx;
                this.mInitializedMask |= vibratorMask;
                boolean previousVibrating = (this.mVibratingMask & vibratorMask) != 0;
                if (previousVibrating != vibrating) {
                    this.mVibratingMask ^= vibratorMask;
                }
                isAnyVibrating = this.mVibratingMask != 0;
                boolean areAllInitialized = this.mInitializedMask == allInitializedMask2;
                boolean isStateChanging = previousIsAnyVibrating != isAnyVibrating;
                if (!areAllInitialized || (previousAreAllInitialized && !isStateChanging)) {
                    i = 0;
                }
                allInitializedMask = i;
            }
            if (allInitializedMask != 0) {
                this.mDelegate.onVibratorStateChanged(isAnyVibrating);
            }
        }
    }

    public long vibratorPro(int id) {
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(id, -1, -1, this.mCallerPackageName);
        return vibrateInternal(config);
    }

    @Deprecated
    public long vibratorPro(int id, long durationMs) {
        Log.d(TAG, "vibratorPro 2, id=" + id + " durationMs=" + durationMs);
        return vibratorPro(id, -1L, -1);
    }

    public long vibratorPro(int id, long durationMs, int strength) {
        if (durationMs > 0 && id < 0) {
            vibrate(VibrationEffect.createOneShot(durationMs, -1), VibrationAttributes.createForUsage(66));
            return 0L;
        }
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(id, strength, -1, this.mCallerPackageName);
        return vibrateInternal(config);
    }

    public long vibratorPro(int id, long durationMs, int strength, int deviceID) {
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(id, strength, deviceID, this.mCallerPackageName);
        return vibrateInternal(config);
    }

    @Deprecated
    public long vibratorPro(int id, int strength, int useAge, int flag) {
        Log.d(TAG, "vibratorPro special, id=" + id + " strength=" + strength + " useAge=" + useAge + " flag=" + flag);
        if (id == 28001) {
            useAge = 17;
        }
        return vibratorProWithAttr(id, strength, useAge, flag, -1);
    }

    public long vibratorProWithAttr(int id, int strength, int useAge, int flag, int deviceId) {
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(id, strength, useAge, flag, deviceId);
        return vibrateInternal(config);
    }

    public long gameVibrate(int id) {
        return gameVibrate(id, -1);
    }

    public long gameVibrate(int id, int deviceID) {
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(id, deviceID);
        return vibrateInternal(config);
    }

    public long ringVibrate(String ring, boolean cycle) {
        Log.w(TAG, "ringVibrate 1,  str:" + ring + " cycle:" + cycle);
        return ringVibrate(ring, cycle, true);
    }

    public long ringVibrate(String ring, boolean cycle, boolean monitorSound) {
        Log.w(TAG, "ringVibrate 2,  str:" + ring + " cycle:" + cycle + " monitorSound:" + monitorSound);
        return ringVibrate(ring, cycle, monitorSound, -1);
    }

    public long ringVibrate(String ring, boolean cycle, boolean monitorSound, int deviceID) {
        Log.w(TAG, "ringVibrate 3,  str:" + ring + " cycle:" + cycle + " monitorSound:" + monitorSound + " deviceID:" + deviceID);
        SystemVibratorExtension.VibrationConfig config = new SystemVibratorExtension.VibrationConfig(ring, cycle, monitorSound, deviceID, this.mAudioManager);
        return vibrateInternal(config);
    }

    private long vibrateInternal(SystemVibratorExtension.VibrationConfig config) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return -1L;
        }
        if (this.mVibratorIds.length == 0) {
            Log.w(TAG, "Failed to vibrate; mVibratorIds zero.");
            return -1L;
        }
        CombinedVibration cmb = config.getCombineEffect(this.mVibratorIds);
        if (cmb == null) {
            return -1L;
        }
        if (config.getOnewayFlag()) {
            ((SystemVibratorManager) this.mVibratorManager).vibrateForLRAOneway(Process.myUid(), this.mCallerPackageName, cmb, config.getReason(), config.getAttribute());
            return 0L;
        }
        ((SystemVibratorManager) this.mVibratorManager).vibrateForLRA(Process.myUid(), this.mCallerPackageName, cmb, config.getReason(), config.getAttribute());
        return 0L;
    }

    public void cancelVibPro() {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to cancelVibPro; no vibrator manager.");
        } else {
            this.mVibratorManager.cancel();
        }
    }

    public void cancelVibPro(int deviceID) {
        cancelVibPro();
    }

    public boolean isEffectIdSupported(int id) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return false;
        }
        int ret = ((SystemVibratorManager) this.mVibratorManager).queryMotorInfo(4, id);
        return ret != 0;
    }

    public int passVibrationStatus(int moduleId, String pkg, int status) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to passVibrationStatus; no vibrator manager.");
            return -1;
        }
        int ret = ((SystemVibratorManager) this.mVibratorManager).passVibrationStatus(moduleId, pkg, status);
        return ret;
    }

    public int getBlackAxisKeyboardSetting() {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return -1;
        }
        return ((SystemVibratorManager) this.mVibratorManager).queryMotorInfo(5, 0);
    }

    public int vibratorFeatureQuery(int featureType) {
        if (this.mVibratorManager == null) {
            Log.w(TAG, "Failed to vibrate; no vibrator manager.");
            return -1;
        }
        return ((SystemVibratorManager) this.mVibratorManager).queryMotorInfo(featureType, 0);
    }

    public boolean isDualRingtone(String displayName) {
        return SystemVibratorExtension.isDualVibrateScene(displayName);
    }

    public boolean isVibratingForApp() {
        if (this.mVibratorManager == null) {
            VLog.w(TAG, "Failed to get isRealVibrating; no vibrator manager.");
            return false;
        }
        return ((SystemVibratorManager) this.mVibratorManager).isVibratingForApp();
    }
}
