package android.media;

import android.media.AudioRecord;
import com.vivo.common.utils.VLog;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class VivoAudioRecord {
    private static final String TAG = "VivoAudioRecord";
    private AudioFormat mFormat;
    private AudioRecord mMicRecord;
    private AudioRecord mPlaybackRecord;
    private int mRecordMode;

    public VivoAudioRecord(AudioFormat format, int bufferSizeInBytes, AudioPlaybackCaptureConfiguration config, int recordMode) throws IllegalArgumentException {
        this.mRecordMode = 0;
        VLog.d(TAG, "beign constructor");
        this.mPlaybackRecord = new AudioRecord.Builder().setAudioFormat(format).setBufferSizeInBytes(bufferSizeInBytes).setAudioPlaybackCaptureConfig(config).build();
        this.mMicRecord = new AudioRecord.Builder().setAudioFormat(format).setBufferSizeInBytes(bufferSizeInBytes).setAudioSource(1).build();
        this.mRecordMode = recordMode;
        this.mFormat = format;
        VLog.d(TAG, "end of constructor");
    }

    public void setRecordMode(int recordMode) throws IllegalStateException {
        VLog.d(TAG, "setRecordMode " + recordMode);
        this.mRecordMode = recordMode;
        if (this.mRecordMode == 0) {
            stop();
        } else if (this.mRecordMode == 1) {
            this.mMicRecord.stop();
            this.mPlaybackRecord.startRecording();
        } else if (this.mRecordMode == 2) {
            this.mPlaybackRecord.stop();
            this.mMicRecord.startRecording();
        } else if (this.mRecordMode == 3) {
            this.mMicRecord.startRecording();
            this.mPlaybackRecord.startRecording();
        }
        VLog.d(TAG, "setRecordMode end");
    }

    public void release() {
        VLog.d(TAG, "release begin");
        this.mMicRecord.release();
        this.mPlaybackRecord.release();
        VLog.d(TAG, "release end");
    }

    public void stop() throws IllegalStateException {
        VLog.d(TAG, "stop begin");
        this.mMicRecord.stop();
        this.mPlaybackRecord.stop();
        VLog.d(TAG, "stop end");
    }

    public void startRecording() throws IllegalStateException {
        VLog.d(TAG, "startRecording begin");
        if (this.mRecordMode != 0) {
            if (this.mRecordMode == 1) {
                this.mPlaybackRecord.startRecording();
            } else if (this.mRecordMode == 2) {
                this.mMicRecord.startRecording();
            } else if (this.mRecordMode == 3) {
                this.mMicRecord.startRecording();
                this.mPlaybackRecord.startRecording();
            }
        }
        VLog.d(TAG, "startRecording end");
    }

    private void domix(byte[] a, byte[] b, int size) {
        for (int i = 0; i < size; i++) {
            int temp = a[i] + b[i];
            if (temp > 127) {
                temp = 127;
            } else if (temp < -128) {
                temp = -128;
            }
            a[i] = (byte) temp;
        }
    }

    public int read(byte[] audioData, int offsetInBytes, int sizeInBytes) throws InterruptedException {
        if (this.mRecordMode == 0) {
            int delay = (sizeInBytes * 1000) / ((this.mFormat.getSampleRate() * this.mFormat.getChannelCount()) * AudioFormat.getBytesPerSample(this.mFormat.getEncoding()));
            try {
                Thread.sleep(delay);
                Arrays.fill(audioData, (byte) 0);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return sizeInBytes;
        }
        int delay2 = this.mRecordMode;
        if (delay2 == 1) {
            return this.mPlaybackRecord.read(audioData, offsetInBytes, sizeInBytes);
        }
        if (this.mRecordMode == 2) {
            return this.mMicRecord.read(audioData, offsetInBytes, sizeInBytes);
        }
        if (this.mRecordMode == 3) {
            byte[] micData = new byte[sizeInBytes];
            int micReadSize = this.mMicRecord.read(micData, offsetInBytes, sizeInBytes);
            int playbackReadSize = this.mPlaybackRecord.read(audioData, offsetInBytes, sizeInBytes);
            if (micReadSize != sizeInBytes || playbackReadSize != sizeInBytes) {
                VLog.d(TAG, "read size abnormal mic read:" + micReadSize + ",playback read:" + playbackReadSize + ",need size:" + sizeInBytes);
            }
            domix(audioData, micData, sizeInBytes);
            return playbackReadSize;
        }
        return sizeInBytes;
    }

    public int read(byte[] audioDataMic, byte[] audioDataPlayback, int offsetInBytes, int sizeInBytes) {
        int micReadSize = this.mMicRecord.read(audioDataMic, offsetInBytes, sizeInBytes);
        int playbackReadSize = this.mPlaybackRecord.read(audioDataPlayback, offsetInBytes, sizeInBytes);
        if (micReadSize != sizeInBytes || playbackReadSize != sizeInBytes) {
            VLog.d(TAG, "read size abnormal mic read:" + micReadSize + ",playback read:" + playbackReadSize + ",need size:" + sizeInBytes);
        }
        return playbackReadSize;
    }
}
