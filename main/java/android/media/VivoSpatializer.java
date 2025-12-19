package android.media;

import android.content.Context;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.AudioFeatures;
import android.media.IVivoSpatializer;
import android.media.MediaMetrics;
import android.media.Spatializer;
import android.media.VivoCallbackUtil;
import android.os.Process;
import android.os.SystemProperties;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public class VivoSpatializer extends Spatializer implements IVivoSpatializer {
    private static final String DENIED_P = "droid.media.audio.ct";
    private static final String DENIED_P_S = "roid.media.ct";
    private static final String KEY_STATE = "state";
    private static final String KEY_SYS_PROP_VIVO_SPAT_MULTI_CHANNEL_DISABLE = "persist.vivo.audio.feature.vivo_spat_multi_channel.disable";
    private static final String KEY_VIVO_SPAT_FLAG_EFFECT_DISABLE = "effectDisableFlag";
    private static final String KEY_VIVO_SPAT_FLAG_EFFECT_PID = "pid";
    private static final String KEY_V_SPAT_CUR_MODE = "key_v_spat_cur_mode";
    private static final String KEY_V_SPAT_TYPE = "type";
    private static final int SPATIALIZER_MODE_DISABLE = 0;
    private static final int SPATIALIZER_MODE_HEAD_TRACKING = 2;
    private static final int SPATIALIZER_MODE_NORMAL = 1;
    private static final String TAG = "VivoSpatializer";
    private static final String TAG_NOTIFY_V_SPAT_HEAD_TRACKER_AVAILABLE = "NOTIFY_V_SPAT_HEAD_TRACKER_AVAILABLE";
    private static final String TAG_NOTIFY_V_SPAT_HEAD_TRACKER_DATA = "VIVO_SPATIALIZER";
    private static final String TAG_NOTIFY_V_SPAT_STATE_CHANGED = "NOTIFY_V_SPAT_STATE_CHANGED";
    private static final String TAG_VIVO_SPATIALIZER = "VIVO_SPATIALIZER";
    private static final String TAG_VIVO_SPAT_FLAG_EFFECT = "VIVO_SPAT_FLAG";
    private static final int TIRAMISU = 33;
    private static final String VALUE_V_SPAT_CUR_MODE = "value_v_spat_cur_mode";
    private static final int VIVO_SPAT_FLAG_EFFECT_DISABLE = 1;
    private static final int VIVO_SPAT_FLAG_EFFECT_ENABLE = 0;
    private static final int VIVO_SPAT_FLAG_EFFECT_NONE = -1;
    private static final boolean V_DEBUG = false;
    private static final int V_SDK_CURRENT_VERSION = 10000;
    private static final int V_SDK_VERSION_INVALID = -100;
    private static final int V_SPAT_VERSION_WITH_GOOGLE_API = 2;
    private static final int V_SPAT_VERSION_WITH_NO_GOOGLE_API = 1;
    private final AudioManager mAm;
    private final Context mAppCtx;
    private int mFlag;
    private boolean mGoogleApiEnabled;
    private final VivoCallbackUtil.LazyListenerManager<Spatializer.OnHeadTrackerAvailableListener> mHeadTrackerListenerMgr;
    private final VivoCallbackUtil.LazyListenerManager<Spatializer.OnSpatializerStateChangedListener> mStateListenerMgr;
    private final VivoCallbackUtil.LazyListenerManager<IVivoSpatializer.OnHeadTrackerAvailableListener> mVHeadTrackerListenerMgr;
    private final VivoCallbackUtil.LazyListenerManager<IVivoSpatializer.OnVHeadToSoundstagePoseUpdatedListener> mVPoseUpdatedListenerMgr;
    private final AudioFeatures mVSpatAf;
    private final VivoCallbackUtil.LazyListenerManager<IVivoSpatializer.OnSpatializerStateChangedListener> mVStateListenerMgr;

    public VivoSpatializer(AudioManager am) {
        this(null, am);
    }

    protected VivoSpatializer(Context applicationContext, AudioManager am) {
        super(am);
        this.mFlag = -1;
        this.mHeadTrackerListenerMgr = new VivoCallbackUtil.LazyListenerManager<>();
        this.mVHeadTrackerListenerMgr = new VivoCallbackUtil.LazyListenerManager<>();
        this.mStateListenerMgr = new VivoCallbackUtil.LazyListenerManager<>();
        this.mVStateListenerMgr = new VivoCallbackUtil.LazyListenerManager<>();
        this.mVPoseUpdatedListenerMgr = new VivoCallbackUtil.LazyListenerManager<>();
        this.mAm = (AudioManager) Objects.requireNonNull(am, "AudioManager is null for VivoSpatializer");
        this.mAppCtx = applicationContext;
        this.mVSpatAf = new AudioFeatures(null, null, null);
        checkGoogleApiEnabled();
    }

    @Override // android.media.Spatializer
    public void addOnHeadTrackerAvailableListener(Executor executor, Spatializer.OnHeadTrackerAvailableListener listener) {
        if (isGoogleApiEnabled()) {
            super.addOnHeadTrackerAvailableListener(executor, listener);
        } else {
            this.mHeadTrackerListenerMgr.addListener(executor, listener, "addOnHeadTrackerAvailableListener", new Supplier() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$addOnHeadTrackerAvailableListener$0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ VivoCallbackUtil.DispatcherStub lambda$addOnHeadTrackerAvailableListener$0() {
        return new AudioCallbackProxyDispatcherStub(null, TAG_NOTIFY_V_SPAT_HEAD_TRACKER_AVAILABLE, true);
    }

    @Override // android.media.Spatializer
    public void removeOnHeadTrackerAvailableListener(Spatializer.OnHeadTrackerAvailableListener listener) {
        if (isGoogleApiEnabled()) {
            super.removeOnHeadTrackerAvailableListener(listener);
        } else {
            this.mHeadTrackerListenerMgr.removeListener(listener, "removeOnHeadTrackerAvailableListener");
        }
    }

    @Override // android.media.Spatializer
    public void addOnSpatializerStateChangedListener(Executor executor, Spatializer.OnSpatializerStateChangedListener listener) {
        if (isGoogleApiEnabled()) {
            super.addOnSpatializerStateChangedListener(executor, listener);
        } else {
            this.mStateListenerMgr.addListener(executor, listener, "addOnSpatializerStateChangedListener", new Supplier() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda5
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$addOnSpatializerStateChangedListener$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ VivoCallbackUtil.DispatcherStub lambda$addOnSpatializerStateChangedListener$1() {
        return new AudioCallbackProxyDispatcherStub(null, TAG_NOTIFY_V_SPAT_STATE_CHANGED, true);
    }

    @Override // android.media.Spatializer
    public void removeOnSpatializerStateChangedListener(Spatializer.OnSpatializerStateChangedListener listener) {
        if (isGoogleApiEnabled()) {
            super.removeOnSpatializerStateChangedListener(listener);
        } else {
            this.mStateListenerMgr.removeListener(listener, "removeOnSpatializerStateChangedListener");
        }
    }

    @Override // android.media.Spatializer, android.media.IVivoSpatializer
    public boolean isEnabled() {
        if (isGoogleApiEnabled()) {
            return super.isEnabled();
        }
        return isEnabledV();
    }

    @Override // android.media.Spatializer, android.media.IVivoSpatializer
    public boolean isAvailable() {
        if (isGoogleApiEnabled()) {
            return super.isAvailable();
        }
        return isAvailableV();
    }

    @Override // android.media.Spatializer, android.media.IVivoSpatializer
    public boolean isHeadTrackerAvailable() {
        if (isGoogleApiEnabled()) {
            return super.isHeadTrackerAvailable();
        }
        return isHeadTrackerAvailableV();
    }

    @Override // android.media.IVivoSpatializer
    public void addOnHeadTrackerAvailableListener(Executor executor, IVivoSpatializer.OnHeadTrackerAvailableListener listener) {
        if (!isGoogleApiEnabledToLog("addOnVHeadTrackerAvailableListener")) {
            this.mVHeadTrackerListenerMgr.addListener(executor, listener, "addOnVHeadTrackerAvailableListener", new Supplier() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$addOnHeadTrackerAvailableListener$2();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ VivoCallbackUtil.DispatcherStub lambda$addOnHeadTrackerAvailableListener$2() {
        return new AudioCallbackProxyDispatcherStub(null, TAG_NOTIFY_V_SPAT_HEAD_TRACKER_AVAILABLE, false);
    }

    @Override // android.media.IVivoSpatializer
    public void removeOnHeadTrackerAvailableListener(IVivoSpatializer.OnHeadTrackerAvailableListener listener) {
        if (!isGoogleApiEnabledToLog("removeOnVHeadTrackerAvailableListener")) {
            this.mVHeadTrackerListenerMgr.removeListener(listener, "removeOnVHeadTrackerAvailableListener");
        }
    }

    @Override // android.media.Spatializer, android.media.IVivoSpatializer
    public int getImmersiveAudioLevel() {
        if (isGoogleApiEnabled()) {
            return super.getImmersiveAudioLevel();
        }
        return getImmersiveAudioLevelV();
    }

    @Override // android.media.Spatializer, android.media.IVivoSpatializer
    public boolean canBeSpatialized(AudioAttributes attributes, AudioFormat format) {
        return canBeSpatializedGv(attributes, format);
    }

    private boolean canBeSpatializedGv(AudioAttributes attributes, AudioFormat format) {
        if (checkMultiChannelDisabledForAllConditions()) {
            String errMsg = "canBeSpatializedGv, warning: DO NOT support vivo or google spatializer feature of vivo spatializer multi channel effect disabled by " + (isFlagEffectDisabled() ? MediaMetrics.VivoAnchorName.CLIENT : "vivo audio policy") + " for this device.";
            Log.e(TAG, errMsg);
            return false;
        }
        if (isGoogleApiEnabled()) {
            return super.canBeSpatialized(attributes, format);
        }
        return canBeSpatializedV(attributes, format);
    }

    @Override // android.media.IVivoSpatializer
    public void addOnSpatializerStateChangedListener(Executor executor, IVivoSpatializer.OnSpatializerStateChangedListener listener) {
        if (!isGoogleApiEnabledToLog("addOnVSpatializerStateChangedListener")) {
            this.mVStateListenerMgr.addListener(executor, listener, "addOnVSpatializerStateChangedListener", new Supplier() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$addOnSpatializerStateChangedListener$3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ VivoCallbackUtil.DispatcherStub lambda$addOnSpatializerStateChangedListener$3() {
        return new AudioCallbackProxyDispatcherStub(null, TAG_NOTIFY_V_SPAT_STATE_CHANGED, false);
    }

    @Override // android.media.IVivoSpatializer
    public void removeOnSpatializerStateChangedListener(IVivoSpatializer.OnSpatializerStateChangedListener listener) {
        if (!isGoogleApiEnabledToLog("removeOnVSpatializerStateChangedListener")) {
            this.mVStateListenerMgr.removeListener(listener, "removeOnVSpatializerStateChangedListener");
        }
    }

    private void dispatchSpatializerHeadTrackerAvailable(final boolean available) {
        this.mHeadTrackerListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda10
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerHeadTrackerAvailable$4(available, (Spatializer.OnHeadTrackerAvailableListener) obj);
            }
        });
        this.mVHeadTrackerListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda11
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerHeadTrackerAvailable$5(available, (IVivoSpatializer.OnHeadTrackerAvailableListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerHeadTrackerAvailable$4(boolean available, Spatializer.OnHeadTrackerAvailableListener listener) {
        listener.onHeadTrackerAvailableChanged(this, available);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerHeadTrackerAvailable$5(boolean available, IVivoSpatializer.OnHeadTrackerAvailableListener listener) {
        listener.onHeadTrackerAvailableChanged(this, available);
    }

    private void dispatchSpatializerEnabledChanged(final boolean enabled) {
        this.mStateListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda8
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerEnabledChanged$6(enabled, (Spatializer.OnSpatializerStateChangedListener) obj);
            }
        });
        this.mVStateListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda9
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerEnabledChanged$7(enabled, (IVivoSpatializer.OnSpatializerStateChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerEnabledChanged$6(boolean enabled, Spatializer.OnSpatializerStateChangedListener listener) {
        listener.onSpatializerEnabledChanged(this, enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerEnabledChanged$7(boolean enabled, IVivoSpatializer.OnSpatializerStateChangedListener listener) {
        listener.onSpatializerEnabledChanged(this, enabled);
    }

    private void dispatchSpatializerAvailableChanged(final boolean available) {
        this.mStateListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda1
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerAvailableChanged$8(available, (Spatializer.OnSpatializerStateChangedListener) obj);
            }
        });
        this.mVStateListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda2
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$dispatchSpatializerAvailableChanged$9(available, (IVivoSpatializer.OnSpatializerStateChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerAvailableChanged$8(boolean available, Spatializer.OnSpatializerStateChangedListener listener) {
        listener.onSpatializerAvailableChanged(this, available);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSpatializerAvailableChanged$9(boolean available, IVivoSpatializer.OnSpatializerStateChangedListener listener) {
        listener.onSpatializerAvailableChanged(this, available);
    }

    @Override // android.media.Spatializer
    public boolean isAvailableForDevice(AudioDeviceAttributes device) {
        if (isGoogleApiEnabled()) {
            return super.isAvailableForDevice(device);
        }
        return false;
    }

    @Override // android.media.Spatializer
    public boolean hasHeadTracker(AudioDeviceAttributes device) {
        if (isGoogleApiEnabled()) {
            return super.hasHeadTracker(device);
        }
        return false;
    }

    @Override // android.media.Spatializer
    public void setHeadTrackerEnabled(boolean enabled, AudioDeviceAttributes device) {
        if (isGoogleApiEnabled()) {
            super.setHeadTrackerEnabled(enabled, device);
        }
    }

    @Override // android.media.Spatializer
    public boolean isHeadTrackerEnabled(AudioDeviceAttributes device) {
        if (isGoogleApiEnabled()) {
            return super.isHeadTrackerEnabled(device);
        }
        return false;
    }

    @Override // android.media.Spatializer
    public void setEnabled(boolean enabled) {
        if (isGoogleApiEnabled()) {
            super.setEnabled(enabled);
        }
    }

    @Override // android.media.Spatializer
    public List<AudioDeviceAttributes> getCompatibleAudioDevices() {
        if (isGoogleApiEnabled()) {
            return super.getCompatibleAudioDevices();
        }
        return new ArrayList(0);
    }

    @Override // android.media.Spatializer
    public void addCompatibleAudioDevice(AudioDeviceAttributes ada) {
        if (isGoogleApiEnabled()) {
            super.addCompatibleAudioDevice(ada);
        }
    }

    @Override // android.media.Spatializer
    public void removeCompatibleAudioDevice(AudioDeviceAttributes ada) {
        if (isGoogleApiEnabled()) {
            super.removeCompatibleAudioDevice(ada);
        }
    }

    @Override // android.media.Spatializer
    public void setEffectParameter(int key, byte[] value) {
        if (isGoogleApiEnabled()) {
            super.setEffectParameter(key, value);
        }
    }

    @Override // android.media.IVivoSpatializer
    public int getVersion() {
        return getVSpatVersion() >= 1 ? 10000 : -100;
    }

    @Override // android.media.IVivoSpatializer
    public void addOnVHeadToSoundstagePoseUpdatedListener(Executor executor, IVivoSpatializer.OnVHeadToSoundstagePoseUpdatedListener listener) {
        setFlag(1);
        this.mVPoseUpdatedListenerMgr.addListener(executor, listener, "addOnVHeadToSoundstagePoseUpdatedListener", new Supplier() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda3
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.f$0.lambda$addOnVHeadToSoundstagePoseUpdatedListener$10();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ VivoCallbackUtil.DispatcherStub lambda$addOnVHeadToSoundstagePoseUpdatedListener$10() {
        return new AudioCallbackProxyDispatcherStub(null, "VIVO_SPATIALIZER", false);
    }

    @Override // android.media.IVivoSpatializer
    public void removeOnVHeadToSoundstagePoseUpdatedListener(IVivoSpatializer.OnVHeadToSoundstagePoseUpdatedListener listener) {
        setFlag(0);
        this.mVPoseUpdatedListenerMgr.removeListener(listener, "removeOnVHeadToSoundstagePoseUpdatedListener");
    }

    private void onDispatchHeadPoseUpdated(final float[] pose) {
        this.mVPoseUpdatedListenerMgr.callListeners(new VivoCallbackUtil.CallbackMethod() { // from class: android.media.VivoSpatializer$$ExternalSyntheticLambda0
            @Override // android.media.VivoCallbackUtil.CallbackMethod
            public final void callbackMethod(Object obj) {
                this.f$0.lambda$onDispatchHeadPoseUpdated$11(pose, (IVivoSpatializer.OnVHeadToSoundstagePoseUpdatedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDispatchHeadPoseUpdated$11(float[] pose, IVivoSpatializer.OnVHeadToSoundstagePoseUpdatedListener listener) {
        listener.onHeadToSoundstagePoseUpdated(this, pose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseVSpatParams(String params, String targetTag) {
        AudioFeatures.TagParameters tp = new AudioFeatures.TagParameters(params);
        if (!targetTag.equals(tp.tag())) {
            return;
        }
        if (targetTag.equals("VIVO_SPATIALIZER")) {
            float dataType = tp.getFloat("data_type", -1.0f);
            float[] pose = new float[3];
            if (dataType == 1.0f) {
                pose[0] = tp.getFloat("roll", 0.0f);
                pose[1] = tp.getFloat(TextToSpeech.Engine.KEY_PARAM_PITCH, 0.0f);
                pose[2] = tp.getFloat("yaw", 0.0f);
            }
            onDispatchHeadPoseUpdated(pose);
            return;
        }
        if (targetTag.equals(TAG_NOTIFY_V_SPAT_STATE_CHANGED)) {
            onDispatchStateChanged(tp.getBoolean("state", false));
        } else if (targetTag.equals(TAG_NOTIFY_V_SPAT_HEAD_TRACKER_AVAILABLE)) {
            dispatchSpatializerHeadTrackerAvailable(tp.getBoolean("state", false));
        } else {
            Log.e(TAG, "parseVSpatParams, shouldn't happen, client targetTag is unknown, targetTag: " + targetTag);
        }
    }

    private void onDispatchStateChanged(boolean newState) {
        if (newState) {
            dispatchSpatializerEnabledChanged(true);
            dispatchSpatializerAvailableChanged(true);
        } else {
            dispatchSpatializerAvailableChanged(false);
            dispatchSpatializerEnabledChanged(false);
        }
    }

    private boolean isEnabledV() {
        return isAvailableV();
    }

    private boolean isAvailableV() throws NumberFormatException {
        int curMode = getVSpatCurMode();
        switch (curMode) {
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    private boolean isHeadTrackerAvailableV() throws NumberFormatException {
        int curMode = getVSpatCurMode();
        switch (curMode) {
            case 2:
                return true;
            default:
                return false;
        }
    }

    private int getVSpatCurMode() throws NumberFormatException {
        int vSpatCurMode = parseIntSafe(getAudioFeatureParams(KEY_V_SPAT_CUR_MODE, VALUE_V_SPAT_CUR_MODE));
        if (vSpatCurMode < 0) {
            return 0;
        }
        return vSpatCurMode;
    }

    private int getImmersiveAudioLevelV() {
        if (getVersion() >= 10000) {
            return 1;
        }
        return 0;
    }

    private boolean canBeSpatializedV(AudioAttributes attributes, AudioFormat format) {
        Objects.requireNonNull(attributes);
        Objects.requireNonNull(format);
        return canBeSpatializedV_1(attributes, format);
    }

    private boolean canBeSpatializedV_1(AudioAttributes attributes, AudioFormat format) throws NumberFormatException {
        int curMode = getVSpatCurMode();
        switch (curMode) {
            case 1:
            case 2:
                switch (attributes.getUsage()) {
                    case 1:
                    case 14:
                        Log.d(TAG, "canBeSpatializedV_1 END, usage:" + attributes.getUsage() + " format:" + format.toString() + " returning true");
                        break;
                    default:
                        Log.e(TAG, "canBeSpatializedV_1 false due to unsupported usage:" + attributes.getUsage());
                        break;
                }
            default:
                Log.e(TAG, "canBeSpatializedV_1 false due to current mode state:" + vSpatModeToString(curMode));
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerAudioFeatureCallback(AudioFeatures.AudioFeatureCallback remoteStub, String tag) {
        try {
            this.mVSpatAf.registerAudioFeatureCallback(remoteStub, tag, null);
            Log.d(TAG, "registerAudioFeatureCallback succeeded for tag: " + tag);
        } catch (Exception e) {
            Log.e(TAG, "registerAudioFeatureCallback, err: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterAudioFeatureCallback(AudioFeatures.AudioFeatureCallback remoteStub, String tag) {
        try {
            this.mVSpatAf.unregisterAudioFeatureCallback(remoteStub, tag, null);
            Log.d(TAG, "unregisterAudioFeatureCallback succeeded for tag: " + tag);
        } catch (Exception e) {
            Log.e(TAG, "unregisterAudioFeatureCallback, err: " + e.getMessage());
        }
    }

    private final class AudioCallbackProxyDispatcherStub extends AudioFeatures.AudioFeatureCallback implements VivoCallbackUtil.DispatcherStub {
        private final String mTag;

        public AudioCallbackProxyDispatcherStub(Executor executor, String tag, boolean isGoogleApiUsed) {
            super(executor, tag);
            this.mTag = tag;
        }

        @Override // android.media.VivoCallbackUtil.DispatcherStub
        public void register(boolean register) {
            if (register) {
                VivoSpatializer.this.registerAudioFeatureCallback(this, this.mTag);
            } else {
                VivoSpatializer.this.unregisterAudioFeatureCallback(this, this.mTag);
            }
        }

        @Override // android.media.AudioFeatures.AudioFeatureCallback
        public String onCallback(String params, Object obj) {
            try {
                VivoSpatializer.this.parseVSpatParams(params, this.mTag);
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                Log.e(VivoSpatializer.TAG, "onCallback, params: " + params + ", err: " + e.getMessage());
                return null;
            }
        }
    }

    private static String vSpatModeToString(int mode) {
        switch (mode) {
            case 0:
                return "SPATIALIZER_MODE_DISABLE";
            case 1:
                return "SPATIALIZER_MODE_NORMAL";
            case 2:
                return "SPATIALIZER_MODE_HEAD_TRACKING";
            default:
                return "vivo spatializer mode unknown " + mode;
        }
    }

    private boolean isGoogleApiEnabledToLog(String listenMethodName) {
        if (isGoogleApiEnabled()) {
            Log.e(TAG, listenMethodName + ": FATAL NOTE: CAN NOT Do this with Google API enabled! Please directly use Google API.");
            return true;
        }
        return false;
    }

    private synchronized void setFlag(int flag) {
        Log.d(TAG, "setFlag, old flag: " + this.mFlag + ", new flag: " + flag);
        this.mFlag = flag;
        setFlagToSystem(flag);
    }

    private synchronized int getFlag() {
        return this.mFlag;
    }

    private void setFlagToSystem(int newFlag) throws NoSuchMethodException, SecurityException {
        int clientPid = Process.myPid();
        String feature = "VIVO_SPAT_FLAG:pid=" + clientPid + NavigationBarInflaterView.GRAVITY_SEPARATOR + KEY_VIVO_SPAT_FLAG_EFFECT_DISABLE + "=" + newFlag + NavigationBarInflaterView.GRAVITY_SEPARATOR;
        setAudioFeatureParams(feature);
    }

    private synchronized boolean isFlagEffectDisabled() {
        return this.mFlag == 1;
    }

    private boolean checkMultiChannelDisabledForAllConditions() {
        return isMultiChannelDisabledFromSysProp() || isFlagEffectDisabled();
    }

    private boolean isMultiChannelDisabledFromSysProp() {
        return SystemProperties.getBoolean(KEY_SYS_PROP_VIVO_SPAT_MULTI_CHANNEL_DISABLE, false);
    }

    private boolean isGoogleApiEnabled() {
        return this.mGoogleApiEnabled;
    }

    private int getVSpatVersion() {
        return parseIntSafe(getAudioFeatureParams("VIVO_SPATIALIZER", "type"));
    }

    private void checkGoogleApiEnabled() {
        int originalArdVersion = SystemProperties.getInt("ro.product.first_api_level", -1);
        String clientPkg = this.mAppCtx == null ? null : this.mAppCtx.getOpPackageName();
        boolean z = true;
        boolean denied = !TextUtils.isEmpty(clientPkg) && (clientPkg.contains(DENIED_P) || clientPkg.contains(DENIED_P_S));
        if (!denied && (originalArdVersion < 33 || getVSpatVersion() < 2)) {
            z = false;
        }
        this.mGoogleApiEnabled = z;
        Log.d(TAG, "checkGoogleApiEnabled, mGoogleApiEnabled: " + this.mGoogleApiEnabled + ", originalArdVersion: " + originalArdVersion + ", deniedPkg: " + denied + ", clientPkg: " + clientPkg);
    }

    private void setAudioFeatureParams(String feature) throws NoSuchMethodException, SecurityException {
        if (TextUtils.isEmpty(feature)) {
            return;
        }
        this.mVSpatAf.setAudioFeature(feature, null);
    }

    private String getAudioFeatureParams(String tag, String key) {
        try {
            String value = getAudioFeatureParams_1(tag, key);
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "getAudioFeatureParams err: " + e.getMessage());
            return null;
        }
    }

    private String getAudioFeatureParams_1(String tag, String key) throws NoSuchMethodException, SecurityException {
        AudioFeatures.TagParameters tpSent = new AudioFeatures.TagParameters(tag);
        tpSent.put("state", false);
        String msg = tpSent.toString();
        String retMsg = this.mVSpatAf.getAudioFeature(msg, null);
        AudioFeatures.TagParameters tpRet = new AudioFeatures.TagParameters(retMsg);
        String receivedTag = tpRet.tag();
        if (tag.equals(receivedTag)) {
            return tpRet.get(key);
        }
        return null;
    }

    private static int parseIntSafe(String v) throws NumberFormatException {
        try {
            int ret = Integer.parseInt(v);
            return ret;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "parseIntSafe, err: " + e.getMessage());
            return -1;
        }
    }
}
