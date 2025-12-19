package com.vivo.base.extractor.jpeg;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.vivo.base.extractor.Extractor;
import com.vivo.base.media.common.motionphoto.MotionPhotoMetadata;
import com.vivo.base.media.common.util.Logger;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class MotionPhotoExtractor implements Extractor {
    public MediaExtractor vedo;
    public MotionPhotoMetadata veif;

    public MotionPhotoExtractor() {
        Logger.i("FMotionPhotoExtractor", "MotionPhotoExtractor version:1.0.0.1");
    }

    @Override // com.vivo.base.extractor.Extractor
    public boolean advance() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.advance();
        }
        return false;
    }

    @Override // com.vivo.base.extractor.Extractor
    public int getSampleFlags() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getSampleFlags();
        }
        return -1;
    }

    @Override // com.vivo.base.extractor.Extractor
    public long getSampleSize() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getSampleSize();
        }
        return -1L;
    }

    @Override // com.vivo.base.extractor.Extractor
    public long getSampleTime() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getSampleTime();
        }
        return -1L;
    }

    @Override // com.vivo.base.extractor.Extractor
    public int getSampleTrackIndex() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getSampleTrackIndex();
        }
        return -1;
    }

    @Override // com.vivo.base.extractor.Extractor
    public int getTrackCount() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getTrackCount();
        }
        return 0;
    }

    @Override // com.vivo.base.extractor.Extractor
    public MediaFormat getTrackFormat(int i) {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.getTrackFormat(i);
        }
        return null;
    }

    @Override // com.vivo.base.extractor.Extractor
    public int readSampleData(ByteBuffer byteBuffer, int i) {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            return mediaExtractor.readSampleData(byteBuffer, i);
        }
        return -1;
    }

    @Override // com.vivo.base.extractor.Extractor
    public void release() {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.vedo = null;
        }
    }

    @Override // com.vivo.base.extractor.Extractor
    public void seekTo(long j, int i) {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            mediaExtractor.seekTo(j, i);
        }
    }

    @Override // com.vivo.base.extractor.Extractor
    public void selectTrack(int i) {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            mediaExtractor.selectTrack(i);
        }
    }

    @Override // com.vivo.base.extractor.Extractor
    public boolean setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        Logger.i("FMotionPhotoExtractor", "setDataSource fd:" + fileDescriptor + " offset:" + j + " length:" + j2);
        if (fileDescriptor == null || !fileDescriptor.valid()) {
            Logger.e("FMotionPhotoExtractor", "setDataSource fd is invalid");
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = MotionPhotoXmpParser.parserMotionPhotoMeta(fileDescriptor, j, j2);
        this.veif = motionPhotoMetadata;
        if (motionPhotoMetadata == null) {
            Logger.w("FMotionPhotoExtractor", "setDataSource motion photo meta is null");
            return false;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.vedo = mediaExtractor;
        MotionPhotoMetadata motionPhotoMetadata2 = this.veif;
        mediaExtractor.setDataSource(fileDescriptor, j + motionPhotoMetadata2.videoStartPosition, motionPhotoMetadata2.videoSize);
        return true;
    }

    @Override // com.vivo.base.extractor.Extractor
    public void unselectTrack(int i) {
        MediaExtractor mediaExtractor = this.vedo;
        if (mediaExtractor != null) {
            mediaExtractor.unselectTrack(i);
        }
    }

    @Override // com.vivo.base.extractor.Extractor
    public MotionPhotoMetadata getMetadata() {
        return this.veif;
    }

    @Override // com.vivo.base.extractor.Extractor
    public boolean setDataSource(String str) throws IOException, ErrnoException {
        Logger.i("FMotionPhotoExtractor", "setDataSource path:" + str);
        if (str == null) {
            return false;
        }
        if (!new File(str).exists()) {
            Logger.e("FMotionPhotoExtractor", "setDataSource file not found, path:".concat(str));
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = MotionPhotoXmpParser.parserMotionPhotoMeta(str);
        this.veif = motionPhotoMetadata;
        if (motionPhotoMetadata == null) {
            Logger.w("FMotionPhotoExtractor", "setDataSource motion photo meta is null");
            return false;
        }
        this.vedo = new MediaExtractor();
        FileDescriptor fileDescriptorOpen = null;
        try {
            fileDescriptorOpen = Os.open(str, OsConstants.O_RDONLY, OsConstants.S_IRWXU | OsConstants.S_IRWXG);
            MediaExtractor mediaExtractor = this.vedo;
            MotionPhotoMetadata motionPhotoMetadata2 = this.veif;
            mediaExtractor.setDataSource(fileDescriptorOpen, motionPhotoMetadata2.videoStartPosition, motionPhotoMetadata2.videoSize);
            if (fileDescriptorOpen == null) {
                return true;
            }
            try {
                Os.close(fileDescriptorOpen);
                return true;
            } catch (ErrnoException e) {
                return true;
            }
        } catch (Throwable th) {
            if (fileDescriptorOpen != null) {
                try {
                    Os.close(fileDescriptorOpen);
                } catch (ErrnoException e2) {
                }
            }
            throw th;
        }
    }
}
