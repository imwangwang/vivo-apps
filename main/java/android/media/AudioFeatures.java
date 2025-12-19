package android.media;

import android.content.Context;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.IAudioFeatureCallback;
import android.media.IAudioService;
import android.media.PlayerBase;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.os.ServiceManager;
import android.security.keystore.KeyProperties;
import com.vivo.common.utils.VLog;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class AudioFeatures {
    protected static final String COMP_RINGTONE = "RINGTONE";
    private static final boolean DEBUG = false;
    public static final String KEY_COMPONENT = "component";
    public static final String KEY_DURATION = "duration";
    public static final String KEY_LOOPING = "looping";
    public static final String KEY_RETURN = "return";
    public static final String KEY_STATE = "state";
    public static final String KEY_STREAM = "stream";
    public static final String KEY_VOLUME = "volume";
    private static final String TAG = "AudioFeatures";
    public static final String TAG_DMIC = "DMIC";
    public static final String TAG_DMIC_VIVOICE = "DMIC.VIVOICE";
    public static final String TAG_FACE_DETECT = "FACEDT";
    public static final String TAG_FD_START = "start";
    public static final String TAG_FD_STOP = "stop";
    public static final String TAG_HIFI = "HIFI";
    public static final String TAG_HISING_DEVICE = "HISING_DEVICE";
    public static final String TAG_HISING_ENABLE = "HISING_ENABLE";
    public static final String TAG_HISING_MODE = "HISING_MODE";
    public static final String TAG_IMUSIC = "IMUS";
    public static final String TAG_INTF = "INTF";
    public static final String TAG_MAXV = "MAXV";
    public static final String TAG_MUTEKEY = "MUTK";
    private static String TAG_NONE = KeyProperties.DIGEST_NONE;
    public static final String TAG_SPKR_MODE = "SPKR";
    public static final String TAG_SRSVIPPLUS = "SRSVIPPLUS";
    public static final String TAG_VIPPLUSPARA = "VIPPLUSPARA";
    public static final String TAG_VIVOVIDEO = "IVIVOVIDEO";
    public static final String VALUE_ERROR = "ERROR";
    public static final String VALUE_OK = "OK";
    private static IAudioService sService = null;
    private static final boolean temp_disable_VOLUME2 = true;
    private String mComponent;
    private Context mContext;
    private Object mObj;
    private String mTag;
    private final IBinder mICallBack = new Binder();
    private final String FEATURE_MANAGER_CLASS_NAME = "com.vivo.media.FeatureManager";

    private static IAudioService getService() {
        if (sService != null) {
            return sService;
        }
        IBinder b = ServiceManager.getService("audio");
        sService = IAudioService.Stub.asInterface(b);
        return sService;
    }

    public AudioFeatures(Context context, String arg0, Object obj) {
        this.mContext = context;
        TagParameters tp = new TagParameters(arg0);
        this.mTag = tp.tag();
        this.mObj = obj;
        this.mComponent = tp.get("component");
        if (this.mComponent != null && this.mObj == null) {
            VLog.w(TAG, "DEFINE component without obj is danger");
            this.mComponent = null;
        }
    }

    public String setAudioFeature(String feature, Object obj) throws NoSuchMethodException, SecurityException {
        IAudioService service = getService();
        if (service != null) {
            try {
                Method method = service.getClass().getMethod("setAudioFeature", String.class, IBinder.class);
                return (String) method.invoke(service, feature, this.mICallBack);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
                return null;
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
                return null;
            } catch (Exception e4) {
                e4.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public boolean setMicPhoneEnable(String feature, Object obj) throws NoSuchMethodException, SecurityException {
        setAudioFeature(feature, obj);
        return true;
    }

    public String getAudioFeature(String feature, Object obj) throws NoSuchMethodException, SecurityException {
        IAudioService service = getService();
        if (service != null) {
            try {
                Method method = service.getClass().getMethod("getAudioFeature", String.class);
                return (String) method.invoke(service, feature);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
                return null;
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
                return null;
            } catch (Exception e4) {
                e4.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public boolean isSupportDeltaStreamVolume() {
        return false;
    }

    public boolean SetZenModeUtils(String keys, FileDescriptor fd, long length) throws IllegalStateException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        IAudioService service = getService();
        try {
            if (!AdjustZenModeUtils(this.mContext.getOpPackageName())) {
                VLog.e(TAG, "Application cannot support or Zenmode close");
                return false;
            }
            String filePath = SetZenModegetFilePath(fd, Binder.getCallingPid());
            if (filePath.equals("")) {
                VLog.e(TAG, "SetZenModeUtils cannot get the file path");
                return false;
            }
            Method method = service.getClass().getMethod("isZenmodSurpported", String.class, String.class, String.class, Long.TYPE);
            return ((Boolean) method.invoke(service, keys, this.mContext.getOpPackageName(), filePath, Long.valueOf(length))).booleanValue();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return false;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    public String SetZenModegetFilePath(FileDescriptor fd, int pid) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            try {
                Class<?> cl = Class.forName("com.vivo.media.FeatureManager");
                try {
                    Method m = cl.getMethod("getFilePath", FileDescriptor.class, Integer.TYPE);
                    return (String) m.invoke(null, fd, Integer.valueOf(pid));
                } catch (NoSuchMethodException e) {
                    VLog.e(TAG, "getFilePath method not found in class com.vivo.media.FeatureManager");
                    return "";
                } catch (Exception ex) {
                    VLog.e(TAG, "Unknown exception hit while invoke getFilePath");
                    ex.printStackTrace();
                    return "";
                }
            } catch (ClassNotFoundException e2) {
                VLog.e(TAG, "Unable to find class com.vivo.media.FeatureManager");
                return "";
            }
        } catch (Exception e3) {
            VLog.e(TAG, "Unknown exception while invoke getFilePath");
            return "";
        }
    }

    public boolean AdjustZenModeUtils(String PkgName) throws IllegalStateException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        IAudioService service = getService();
        if (service != null) {
            try {
                Method method = service.getClass().getMethod("AdjustZenModeUtils", String.class);
                return ((Boolean) method.invoke(service, PkgName)).booleanValue();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        return false;
    }

    public boolean isMotorModeSupportPlayback() throws NoSuchMethodException, SecurityException {
        IAudioService service = getService();
        if (service != null) {
            try {
                Method method = service.getClass().getMethod("isMotorModeSupportPlayback", String.class);
                return ((Boolean) method.invoke(service, this.mContext.getOpPackageName())).booleanValue();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        return true;
    }

    public void PlaybackDetectionCallBack(String tag, String state, String packageName, int usage, PlayerBase mPlayerBase) {
        IAudioService service = getService();
        try {
            Field f = mPlayerBase.getClass().getField("mPlayerIdCard");
            if (f != null && service != null) {
                try {
                    PlayerBase.PlayerIdCard temp_mPlayerIdCard = (PlayerBase.PlayerIdCard) f.get(mPlayerBase);
                    Field fmIPlayer = temp_mPlayerIdCard.getClass().getField("mIPlayer");
                    IPlayer mPlayer = (IPlayer) fmIPlayer.get(temp_mPlayerIdCard);
                    String mPlayerAddr = mPlayer.toString();
                    VLog.d(TAG, "PlaybackDetectionCallBack start:" + mPlayerAddr);
                    Method method = service.getClass().getMethod("PlaybackDetectionCallBack", String.class, String.class, String.class, Integer.TYPE, String.class, PlayerBase.PlayerIdCard.class);
                    method.invoke(service, tag, state, packageName, Integer.valueOf(usage), mPlayerAddr, temp_mPlayerIdCard);
                } catch (IllegalAccessException e) {
                    e = e;
                    e.printStackTrace();
                } catch (NoSuchMethodException e2) {
                    e = e2;
                    e.printStackTrace();
                } catch (InvocationTargetException e3) {
                    e = e3;
                    e.printStackTrace();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
            }
        } catch (IllegalAccessException e5) {
            e = e5;
        } catch (NoSuchMethodException e6) {
            e = e6;
        } catch (InvocationTargetException e7) {
            e = e7;
        } catch (Exception e8) {
            e = e8;
        }
    }

    public boolean isSmartRingModeEnable() throws IllegalStateException, IOException, IllegalArgumentException {
        IAudioService service = getService();
        if (service != null) {
            try {
                Method method = service.getClass().getMethod("isSmartRingModeEnable", new Class[0]);
                return ((Boolean) method.invoke(service, new Object[0])).booleanValue();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        return false;
    }

    public String registerAudioFeatureCallback(AudioFeatureCallback callback, String arg0, Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IAudioService service = getService();
        try {
            Method method = service.getClass().getMethod("registerAudioFeatureCallback", IAudioFeatureCallback.class, String.class);
            method.invoke(service, callback.getCallback(), arg0);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String unregisterAudioFeatureCallback(AudioFeatureCallback callback, String arg0, Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IAudioService service = getService();
        try {
            Method method = service.getClass().getMethod("unregisterAudioFeatureCallback", IAudioFeatureCallback.class, String.class);
            method.invoke(service, callback.getCallback(), arg0);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static class AudioFeatureCallback {
        private IAudioFeatureCallback mCb;
        private String mComponent;
        private Context mContext;
        Executor mExecutor;
        private Object mObj;
        private int mPid;
        private String mTag;
        private int mTid;

        public AudioFeatureCallback(Executor executor, String tag) {
            this(null, tag, null);
            this.mExecutor = executor;
        }

        public AudioFeatureCallback(Context context, String arg0, Object obj) {
            this.mContext = context;
            TagParameters tp = new TagParameters(arg0);
            this.mTag = tp.tag();
            if (this.mTag == null) {
                this.mTag = AudioFeatures.TAG_NONE;
            }
            this.mObj = obj;
            this.mComponent = tp.get("component");
            if (this.mComponent != null && this.mObj == null) {
                this.mComponent = null;
                VLog.w(AudioFeatures.TAG, "set component without obj is useless");
            }
            this.mExecutor = null;
            this.mPid = Process.myPid();
            this.mTid = Process.myTid();
            if (this.mComponent == null) {
                this.mCb = new AnonymousClass1();
            }
        }

        /* renamed from: android.media.AudioFeatures$AudioFeatureCallback$1, reason: invalid class name */
        class AnonymousClass1 extends IAudioFeatureCallback.Stub {
            AnonymousClass1() {
            }

            @Override // android.media.IAudioFeatureCallback
            public void onFeatureChanged(final String feature) {
                TagParameters tp = new TagParameters(feature);
                if (!AudioFeatureCallback.this.mTag.equals(tp.tag())) {
                    return;
                }
                if (AudioFeatureCallback.this.mExecutor == null) {
                    AudioFeatureCallback.this.onCallback(feature, AudioFeatureCallback.this.mObj);
                } else {
                    AudioFeatureCallback.this.mExecutor.execute(new Runnable() { // from class: android.media.AudioFeatures$AudioFeatureCallback$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$onFeatureChanged$0(feature);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onFeatureChanged$0(String feature) {
                AudioFeatureCallback.this.onCallback(feature, AudioFeatureCallback.this.mObj);
            }

            @Override // android.media.IAudioFeatureCallback
            public int getClientPid() {
                return AudioFeatureCallback.this.mPid;
            }

            @Override // android.media.IAudioFeatureCallback
            public int getClientTid() {
                return AudioFeatureCallback.this.mTid;
            }
        }

        protected IAudioFeatureCallback getCallback() {
            return this.mCb;
        }

        public String onCallback(String arg0, Object obj) {
            return null;
        }
    }

    public static class TagParameters {
        private static final boolean DEBUG = false;
        private static final String TAG = "TagParameters";
        private final HashMap<String, String> mKeyValues = new HashMap<>();
        private String mTag;

        public TagParameters(String arg0) {
            if (arg0 == null) {
                this.mTag = null;
                return;
            }
            StringTokenizer st = new StringTokenizer(arg0, ":=;");
            int tokens = st.countTokens();
            if (tokens < 1 || tokens % 2 == 0) {
                VLog.e(TAG, "malformated string " + arg0);
                this.mTag = null;
                return;
            }
            this.mTag = st.nextToken();
            while (st.hasMoreTokens()) {
                String key = st.nextToken();
                String value = st.nextToken();
                this.mKeyValues.put(key, value);
            }
        }

        public String tag() {
            return this.mTag;
        }

        public boolean contains(String key) {
            return this.mKeyValues.containsKey(key);
        }

        public String get(String key) {
            if (this.mKeyValues.containsKey(key)) {
                return this.mKeyValues.get(key);
            }
            return null;
        }

        public short getShort(String key, short def) {
            String value = get(key);
            if (value != null) {
                return Short.parseShort(value);
            }
            return def;
        }

        public int getInt(String key, int def) {
            String value = get(key);
            if (value != null) {
                return Integer.parseInt(value);
            }
            return def;
        }

        public float getFloat(String key, float def) {
            String value = get(key);
            if (value != null) {
                return Float.parseFloat(value);
            }
            return def;
        }

        public double getDouble(String key, double def) {
            String value = get(key);
            if (value != null) {
                return Double.parseDouble(value);
            }
            return def;
        }

        public boolean getBoolean(String key, boolean def) {
            String value = get(key);
            if (value != null) {
                return Boolean.parseBoolean(value);
            }
            return def;
        }

        public void put(String key, String value) {
            if (key == null || value == null) {
                return;
            }
            this.mKeyValues.put(key, value);
        }

        public void put(String key, short value) {
            put(key, Short.toString(value));
        }

        public void put(String key, int value) {
            put(key, Integer.toString(value));
        }

        public void put(String key, float value) {
            put(key, Float.toString(value));
        }

        public void put(String key, boolean value) {
            put(key, Boolean.toString(value));
        }

        public void put(String key, double value) {
            put(key, Double.toString(value));
        }

        public String toString() {
            String str = this.mTag + ":";
            Set set = this.mKeyValues.entrySet();
            for (Map.Entry<String, String> entry : set) {
                str = str + ((Object) entry.getKey()) + "=" + ((Object) entry.getValue()) + NavigationBarInflaterView.GRAVITY_SEPARATOR;
            }
            return str;
        }
    }
}
