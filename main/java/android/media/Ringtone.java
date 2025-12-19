package android.media;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.VolumeShaper;
import android.media.audiofx.HapticGenerator;
import android.net.Uri;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import com.android.internal.R;
import com.vivo.common.utils.VLog;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class Ringtone {
    private static final boolean LOGD = true;
    private static final String MEDIA_SELECTION = "mime_type LIKE 'audio/%' OR mime_type IN ('application/ogg', 'application/x-flac')";
    private static final int MSG_CHECK_RING_VOLUME = 1;
    private static final int STREAM_RING_CHECK_PERIOSMS = 200;
    private static final int STREAM_RING_CHECK_TIME = 3000;
    private static final String TAG = "Ringtone";
    private final boolean mAllowRemote;
    private final AudioManager mAudioManager;
    private final Context mContext;
    private HapticGenerator mHapticGenerator;
    private MediaPlayer mLocalPlayer;
    private boolean mPreferBuiltinDevice;
    private final IRingtonePlayer mRemotePlayer;
    private final Binder mRemoteToken;
    private RingHandler mRingHandler;
    private HandlerThread mRingHandlerThread;
    private String mTitle;
    private Uri mUri;
    private VolumeShaper mVolumeShaper;
    private VolumeShaper.Configuration mVolumeShaperConfig;
    private boolean mstopflag;
    private static final String[] MEDIA_COLUMNS = {"_id", "title"};
    private static final ArrayList<Ringtone> sActiveRingtones = new ArrayList<>();
    private final MyOnCompletionListener mCompletionListener = new MyOnCompletionListener();
    private AudioAttributes mAudioAttributes = new AudioAttributes.Builder().setUsage(6).setContentType(4).build();
    private boolean mIsLooping = false;
    private float mVolume = 1.0f;
    private boolean mHapticGeneratorEnabled = false;
    private final Object mPlaybackSettingsLock = new Object();
    private final Object mPlaybackstopstartLock = new Object();
    private int mStreamVolumeChecktimeMs = 0;

    public Ringtone(Context context, boolean allowRemote) {
        this.mstopflag = false;
        this.mRingHandlerThread = null;
        this.mRingHandler = null;
        this.mContext = context;
        this.mAudioManager = (AudioManager) this.mContext.getSystemService("audio");
        this.mAllowRemote = allowRemote;
        this.mRemotePlayer = allowRemote ? this.mAudioManager.getRingtonePlayer() : null;
        this.mRemoteToken = allowRemote ? new Binder() : null;
        this.mstopflag = false;
        this.mRingHandlerThread = new HandlerThread("RING_ONLY_SCO");
        this.mRingHandlerThread.start();
        this.mRingHandler = new RingHandler(this.mRingHandlerThread.getLooper());
    }

    @Deprecated
    public void setStreamType(int streamType) {
        PlayerBase.deprecateStreamTypeForPlayback(streamType, TAG, "setStreamType()");
        setAudioAttributes(new AudioAttributes.Builder().setInternalLegacyStreamType(streamType).build());
    }

    @Deprecated
    public int getStreamType() {
        return AudioAttributes.toLegacyStreamType(this.mAudioAttributes);
    }

    public void setAudioAttributes(AudioAttributes attributes) throws IllegalArgumentException {
        setAudioAttributesField(attributes);
        setUri(this.mUri, this.mVolumeShaperConfig);
        createLocalMediaPlayer();
    }

    public void setAudioAttributesField(AudioAttributes attributes) {
        if (attributes == null) {
            throw new IllegalArgumentException("Invalid null AudioAttributes for Ringtone");
        }
        this.mAudioAttributes = attributes;
    }

    private AudioDeviceInfo getBuiltinDevice(AudioManager audioManager) {
        AudioDeviceInfo[] deviceList = audioManager.getDevices(2);
        for (AudioDeviceInfo device : deviceList) {
            if (device.getType() == 2) {
                return device;
            }
        }
        return null;
    }

    public boolean preferBuiltinDevice(boolean enable) {
        this.mPreferBuiltinDevice = enable;
        if (this.mLocalPlayer == null) {
            return true;
        }
        return this.mLocalPlayer.setPreferredDevice(getBuiltinDevice(this.mAudioManager));
    }

    public boolean createLocalMediaPlayer() throws IllegalStateException {
        Trace.beginSection("createLocalMediaPlayer");
        if (this.mUri == null) {
            Log.e(TAG, "Could not create media player as no URI was provided.");
            return this.mAllowRemote && this.mRemotePlayer != null;
        }
        destroyLocalPlayer();
        this.mLocalPlayer = new MediaPlayer();
        this.mstopflag = false;
        try {
            this.mLocalPlayer.setDataSource(this.mContext, this.mUri);
            this.mLocalPlayer.setAudioAttributes(this.mAudioAttributes);
            this.mLocalPlayer.setPreferredDevice(this.mPreferBuiltinDevice ? getBuiltinDevice(this.mAudioManager) : null);
            synchronized (this.mPlaybackSettingsLock) {
                applyPlaybackProperties_sync();
            }
            if (this.mVolumeShaperConfig != null) {
                this.mVolumeShaper = this.mLocalPlayer.createVolumeShaper(this.mVolumeShaperConfig);
            }
            this.mLocalPlayer.prepare();
        } catch (IOException | SecurityException e) {
            destroyLocalPlayer();
            if (!this.mAllowRemote) {
                Log.w(TAG, "Remote playback not allowed: " + e);
            }
        }
        if (this.mLocalPlayer != null) {
            Log.d(TAG, "Successfully created local player");
        } else {
            Log.d(TAG, "Problem opening; delegating to remote player");
        }
        Trace.endSection();
        if (this.mLocalPlayer == null) {
            return this.mAllowRemote && this.mRemotePlayer != null;
        }
        return true;
    }

    public boolean hasHapticChannels() {
        try {
            Trace.beginSection("Ringtone.hasHapticChannels");
            if (this.mLocalPlayer != null) {
                for (MediaPlayer.TrackInfo trackInfo : this.mLocalPlayer.getTrackInfo()) {
                    if (trackInfo.hasHapticChannels()) {
                        Trace.endSection();
                        return true;
                    }
                }
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }

    public boolean hasLocalPlayer() {
        return this.mLocalPlayer != null;
    }

    public AudioAttributes getAudioAttributes() {
        return this.mAudioAttributes;
    }

    public void setLooping(boolean looping) {
        synchronized (this.mPlaybackSettingsLock) {
            this.mIsLooping = looping;
            applyPlaybackProperties_sync();
        }
    }

    public boolean isLooping() {
        boolean z;
        synchronized (this.mPlaybackSettingsLock) {
            z = this.mIsLooping;
        }
        return z;
    }

    public void setVolume(float volume) {
        synchronized (this.mPlaybackSettingsLock) {
            if (volume < 0.0f) {
                volume = 0.0f;
            }
            if (volume > 1.0f) {
                volume = 1.0f;
            }
            this.mVolume = volume;
            applyPlaybackProperties_sync();
        }
    }

    public float getVolume() {
        float f;
        synchronized (this.mPlaybackSettingsLock) {
            f = this.mVolume;
        }
        return f;
    }

    public boolean setHapticGeneratorEnabled(boolean enabled) {
        if (!HapticGenerator.isAvailable()) {
            return false;
        }
        synchronized (this.mPlaybackSettingsLock) {
            this.mHapticGeneratorEnabled = enabled;
            applyPlaybackProperties_sync();
        }
        return true;
    }

    public boolean isHapticGeneratorEnabled() {
        boolean z;
        synchronized (this.mPlaybackSettingsLock) {
            z = this.mHapticGeneratorEnabled;
        }
        return z;
    }

    private void applyPlaybackProperties_sync() throws IllegalStateException {
        if (this.mLocalPlayer != null) {
            this.mLocalPlayer.setVolume(this.mVolume);
            this.mLocalPlayer.setLooping(this.mIsLooping);
            if (this.mHapticGenerator == null && this.mHapticGeneratorEnabled) {
                this.mHapticGenerator = HapticGenerator.create(this.mLocalPlayer.getAudioSessionId());
            }
            if (this.mHapticGenerator != null) {
                this.mHapticGenerator.setEnabled(this.mHapticGeneratorEnabled);
                return;
            }
            return;
        }
        if (this.mAllowRemote && this.mRemotePlayer != null) {
            try {
                this.mRemotePlayer.setPlaybackProperties(this.mRemoteToken, this.mVolume, this.mIsLooping, this.mHapticGeneratorEnabled);
                return;
            } catch (RemoteException e) {
                Log.w(TAG, "Problem setting playback properties: ", e);
                return;
            }
        }
        Log.w(TAG, "Neither local nor remote player available when applying playback properties");
    }

    public String getTitle(Context context) throws RemoteException {
        if (this.mTitle != null) {
            return this.mTitle;
        }
        String title = getTitle(context, this.mUri, true, this.mAllowRemote);
        this.mTitle = title;
        return title;
    }

    public static String getTitle(Context context, Uri uri, boolean followSettingsUri, boolean allowRemote) throws RemoteException {
        ContentResolver res = context.getContentResolver();
        String title = null;
        if (uri != null) {
            String authority = ContentProvider.getAuthorityWithoutUserId(uri.getAuthority());
            if (!"settings".equals(authority)) {
                Cursor cursor = null;
                try {
                    try {
                        if ("media".equals(authority)) {
                            String mediaSelection = allowRemote ? null : MEDIA_SELECTION;
                            cursor = res.query(uri, MEDIA_COLUMNS, mediaSelection, null, null);
                            if (cursor != null && cursor.getCount() == 1) {
                                cursor.moveToFirst();
                                return cursor.getString(1);
                            }
                        }
                    } catch (SecurityException e) {
                        IRingtonePlayer mRemotePlayer = null;
                        if (allowRemote) {
                            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                            mRemotePlayer = audioManager.getRingtonePlayer();
                        }
                        if (mRemotePlayer != null) {
                            try {
                                title = mRemotePlayer.getTitle(uri);
                            } catch (RemoteException e2) {
                            }
                        }
                        if (cursor != null) {
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (title == null) {
                        title = uri.getLastPathSegment();
                    }
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            } else if (followSettingsUri) {
                Uri actualUri = RingtoneManager.getActualDefaultRingtoneUri(context, RingtoneManager.getDefaultType(uri));
                String actualTitle = getTitle(context, actualUri, false, allowRemote);
                title = context.getString(R.string.ringtone_default_with_actual, actualTitle);
            }
        } else {
            title = context.getString(R.string.ringtone_silent);
        }
        if (title != null) {
            return title;
        }
        String title2 = context.getString(R.string.ringtone_unknown);
        return title2 == null ? "" : title2;
    }

    public void setUri(Uri uri) {
        setUri(uri, null);
    }

    public void setVolumeShaperConfig(VolumeShaper.Configuration volumeShaperConfig) {
        this.mVolumeShaperConfig = volumeShaperConfig;
    }

    public void setUri(Uri uri, VolumeShaper.Configuration volumeShaperConfig) {
        this.mVolumeShaperConfig = volumeShaperConfig;
        this.mUri = uri;
        if (this.mUri == null) {
            destroyLocalPlayer();
        }
    }

    public Uri getUri() {
        return this.mUri;
    }

    private class RingHandler extends Handler {
        public RingHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    synchronized (Ringtone.this.mPlaybackstopstartLock) {
                        if (!Ringtone.this.mstopflag) {
                            if (Ringtone.this.mAudioManager.getStreamVolume(AudioAttributes.toLegacyStreamType(Ringtone.this.mAudioAttributes)) != 0) {
                                Log.d(Ringtone.TAG, "start playback");
                                try {
                                    Ringtone.this.startLocalPlayer();
                                } catch (Exception e) {
                                    Log.d(Ringtone.TAG, "start playback failed illegal state");
                                }
                                Ringtone.this.mStreamVolumeChecktimeMs = 0;
                            } else {
                                Ringtone.this.mStreamVolumeChecktimeMs += 200;
                                if (Ringtone.this.mStreamVolumeChecktimeMs <= 3000) {
                                    if (!Ringtone.this.mRingHandler.hasMessages(1)) {
                                        Ringtone.this.mRingHandler.sendEmptyMessageDelayed(1, 200L);
                                        Log.d(Ringtone.TAG, "retry ");
                                    }
                                } else {
                                    Log.w(Ringtone.TAG, "timeout exit ");
                                    Ringtone.this.mStreamVolumeChecktimeMs = 0;
                                }
                            }
                            return;
                        }
                        return;
                    }
                default:
                    return;
            }
        }
    }

    public void play() {
        boolean looping;
        float volume;
        VLog.i(TAG, "localplayer play begin");
        if (this.mLocalPlayer != null) {
            if (this.mAudioManager.getStreamVolume(AudioAttributes.toLegacyStreamType(this.mAudioAttributes)) != 0 || AudioAttributes.toLegacyStreamType(this.mAudioAttributes) == 5) {
                VLog.d(TAG, "localplayer start play for stream");
                startLocalPlayer();
                return;
            } else if (!this.mAudioAttributes.areHapticChannelsMuted() && hasHapticChannels()) {
                VLog.d(TAG, "localplayer start play for haptic");
                startLocalPlayer();
                return;
            } else {
                if (AudioAttributes.toLegacyStreamType(this.mAudioAttributes) == 2) {
                    VLog.d(TAG, "localplayer start play for ring");
                    this.mRingHandler.sendEmptyMessageDelayed(1, 200L);
                    return;
                }
                return;
            }
        }
        if (this.mAllowRemote && this.mRemotePlayer != null && this.mUri != null) {
            VLog.d(TAG, "remoteplayer start play");
            Uri canonicalUri = this.mUri.getCanonicalUri();
            synchronized (this.mPlaybackSettingsLock) {
                looping = this.mIsLooping;
                volume = this.mVolume;
            }
            try {
                this.mRemotePlayer.playWithVolumeShaping(this.mRemoteToken, canonicalUri, this.mAudioAttributes, volume, looping, this.mVolumeShaperConfig);
                return;
            } catch (RemoteException e) {
                if (!playFallbackRingtone()) {
                    Log.w(TAG, "Problem playing ringtone: " + e);
                    return;
                }
                return;
            }
        }
        if (!playFallbackRingtone()) {
            Log.w(TAG, "Neither local nor remote playback available");
        }
    }

    public void stop() {
        VLog.d(TAG, "stop play");
        synchronized (this.mPlaybackstopstartLock) {
            if (this.mRingHandler != null) {
                this.mRingHandler.removeMessages(1);
            }
            this.mStreamVolumeChecktimeMs = 0;
            if (this.mLocalPlayer != null) {
                destroyLocalPlayer();
                this.mstopflag = true;
            } else {
                if (this.mAllowRemote && this.mRemotePlayer != null) {
                    try {
                        this.mRemotePlayer.stop(this.mRemoteToken);
                    } catch (RemoteException e) {
                        Log.w(TAG, "Problem stopping ringtone: " + e);
                    }
                }
            }
        }
    }

    private void destroyLocalPlayer() throws IllegalStateException {
        if (this.mLocalPlayer != null) {
            if (this.mHapticGenerator != null) {
                this.mHapticGenerator.release();
                this.mHapticGenerator = null;
            }
            this.mLocalPlayer.setOnCompletionListener(null);
            String packageName = this.mContext.getOpPackageName();
            if (!packageName.isEmpty() && ((packageName.compareTo("com.android.soundpicker") == 0 || packageName.compareTo("com.android.server.telecom") == 0) && this.mLocalPlayer.isPlaying())) {
                this.mLocalPlayer.pause();
            }
            VLog.d(TAG, "play reset begin");
            this.mLocalPlayer.reset();
            VLog.d(TAG, "play reset finish");
            this.mLocalPlayer.release();
            VLog.d(TAG, "play release finish");
            this.mLocalPlayer = null;
            this.mVolumeShaper = null;
            synchronized (sActiveRingtones) {
                sActiveRingtones.remove(this);
            }
        }
    }

    public void startLocalPlayer() throws IllegalStateException {
        if (this.mLocalPlayer == null) {
            return;
        }
        synchronized (sActiveRingtones) {
            sActiveRingtones.add(this);
        }
        this.mLocalPlayer.setOnCompletionListener(this.mCompletionListener);
        this.mLocalPlayer.start();
        VLog.d(TAG, "play start finish");
        if (this.mVolumeShaper != null) {
            this.mVolumeShaper.apply(VolumeShaper.Operation.PLAY);
        }
    }

    public boolean isPlaying() {
        if (this.mLocalPlayer != null) {
            return this.mLocalPlayer.isPlaying();
        }
        if (this.mAllowRemote && this.mRemotePlayer != null) {
            try {
                return this.mRemotePlayer.isPlaying(this.mRemoteToken);
            } catch (RemoteException e) {
                Log.w(TAG, "Problem checking ringtone: " + e);
                return false;
            }
        }
        Log.w(TAG, "Neither local nor remote playback available");
        return false;
    }

    private boolean playFallbackRingtone() throws IllegalStateException, IllegalArgumentException {
        int streamType = AudioAttributes.toLegacyStreamType(this.mAudioAttributes);
        if (this.mAudioManager.getStreamVolume(streamType) == 0) {
            return false;
        }
        int ringtoneType = RingtoneManager.getDefaultType(this.mUri);
        if (ringtoneType != -1 && RingtoneManager.getActualDefaultRingtoneUri(this.mContext, ringtoneType) == null) {
            Log.w(TAG, "not playing fallback for " + this.mUri);
            return false;
        }
        try {
            AssetFileDescriptor afd = this.mContext.getResources().openRawResourceFd(R.raw.fallbackring);
            if (afd == null) {
                Log.e(TAG, "Could not load fallback ringtone");
                return false;
            }
            this.mLocalPlayer = new MediaPlayer();
            if (afd.getDeclaredLength() < 0) {
                this.mLocalPlayer.setDataSource(afd.getFileDescriptor());
            } else {
                this.mLocalPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getDeclaredLength());
            }
            this.mLocalPlayer.setAudioAttributes(this.mAudioAttributes);
            synchronized (this.mPlaybackSettingsLock) {
                applyPlaybackProperties_sync();
            }
            if (this.mVolumeShaperConfig != null) {
                this.mVolumeShaper = this.mLocalPlayer.createVolumeShaper(this.mVolumeShaperConfig);
            }
            this.mLocalPlayer.prepare();
            startLocalPlayer();
            afd.close();
            return true;
        } catch (Resources.NotFoundException e) {
            Log.e(TAG, "Fallback ringtone does not exist");
            return false;
        } catch (IOException e2) {
            destroyLocalPlayer();
            Log.e(TAG, "Failed to open fallback ringtone");
            return false;
        }
    }

    void setTitle(String title) {
        this.mTitle = title;
    }

    protected void finalize() {
        if (this.mLocalPlayer != null) {
            this.mLocalPlayer.release();
        }
        if (this.mRingHandlerThread != null) {
            this.mRingHandlerThread.quitSafely();
        }
    }

    class MyOnCompletionListener implements MediaPlayer.OnCompletionListener {
        MyOnCompletionListener() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            synchronized (Ringtone.sActiveRingtones) {
                Ringtone.sActiveRingtones.remove(Ringtone.this);
            }
            mp.setOnCompletionListener(null);
        }
    }
}
