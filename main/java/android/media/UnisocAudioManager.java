package android.media;

import android.annotation.UnisocSystemApi;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;

@UnisocSystemApi
/* loaded from: classes2.dex */
public class UnisocAudioManager {
    private static final boolean DEBUG = false;
    static UnisocAudioManager sInstance;
    private Context mApplicationContext;
    private final IBinder mICallBack = new Binder();
    private Context mOriginalContext;
    private static String AUDIO_SERVICEEX = "audio_ex";
    private static final String TAG = UnisocAudioManager.class.getSimpleName();

    protected UnisocAudioManager() {
    }

    public static UnisocAudioManager getInstance(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (sInstance == null) {
            try {
                PathClassLoader sClassLoader = new PathClassLoader("/system_ext/framework/unisoc-framework.jar", UnisocAudioManager.class.getClassLoader());
                Class<?> clazz = Class.forName("android.media.AudioManagerEx", false, sClassLoader);
                Constructor constructor = clazz.getConstructor(Context.class);
                sInstance = (UnisocAudioManager) constructor.newInstance(context);
            } catch (Exception e) {
                Log.e(TAG, "getInstance: " + e.toString());
                sInstance = new UnisocAudioManager();
            }
        }
        return sInstance;
    }

    private Context getContext() {
        if (this.mApplicationContext == null) {
            setContext(this.mOriginalContext);
        }
        if (this.mApplicationContext != null) {
            return this.mApplicationContext;
        }
        return this.mOriginalContext;
    }

    private void setContext(Context context) {
        this.mApplicationContext = context.getApplicationContext();
        if (this.mApplicationContext != null) {
            this.mOriginalContext = null;
        } else {
            this.mOriginalContext = context;
        }
    }

    public boolean setBigVolumeMode(int direction, int device, boolean isInCommunication, int[] mStreamVolumeAlias, int ActiveStreamType, int volIndex, int maxIndex, int voiceMaxIndex, int musicMaxIndex) {
        return false;
    }

    public void resetBigVolumeInCallDeviceChange(int device) {
    }

    public void callOffToExitVoiceBigVolume(int[] mStreamVolumeAlias, int voiceMaxIndex) {
    }

    public boolean isInMusicBigVolumeMode(int streamType, int device) {
        return false;
    }

    public boolean volumeDownToExitBigVolume(int[] mStreamVolumeAlias, int streamType, int device, int oldIndex, int newIndex) {
        return false;
    }

    public int getStreamBigVolumeIndex(int streamType, int device) {
        return 0;
    }

    @UnisocSystemApi
    public void setFmSpeakerOn(boolean on) {
    }

    @UnisocSystemApi
    public void setMediaSpeakerOn(boolean on) {
    }

    @UnisocSystemApi
    public void setDeviceConnectionStateForFM(int device, int state, String device_address, String device_name) {
    }

    public boolean getFmState() {
        return false;
    }

    public void setFmVolume(int streamType, int direction, int curStreamVolume, int maxStreamVolume) {
    }
}
