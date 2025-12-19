package com.vivo.base.muxer.jpeg;

import com.android.internal.widget.MessagingMessage;
import com.vivo.base.media.common.util.FileUtil;
import com.vivo.base.media.common.util.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.InvalidParameterException;

/* loaded from: classes5.dex */
public class MotionPhotoMuxer {
    public String vmbyte;
    public boolean vmcase;
    public long vmchar;
    public String vmdo;
    public long vmfor;
    public FileInputStream vmlong;
    public FileInputStream vmthis;
    public String vmtry;
    public String vmnew = "image/jpeg";
    public String vmint = "video/mp4";
    public boolean vmif = true;
    public int vmelse = 1;
    public int vmgoto = -1;

    public MotionPhotoMuxer() {
        Logger.i("FMotionPhotoMuxer", "MotionPhotoMuxer version:1.0.0.1");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.vivo.base.media.common.ErrorCode execute() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.base.muxer.jpeg.MotionPhotoMuxer.execute():com.vivo.base.media.common.ErrorCode");
    }

    public void release() {
        Logger.i("FMotionPhotoMuxer", "release");
        FileUtil.closeSilently(this.vmlong);
        FileUtil.closeSilently(this.vmthis);
    }

    public void setAppendMode(boolean z) {
        Logger.v("FMotionPhotoMuxer", "setAppendPhotoFile " + z);
        this.vmcase = z;
    }

    public void setMotionPhoto(boolean z) {
        Logger.v("FMotionPhotoMuxer", "setMotionPhoto " + z);
        this.vmif = z;
    }

    public void setOutput(String str) {
        Logger.v("FMotionPhotoMuxer", "setOutput outputPath:" + str);
        if (str == null) {
            throw new InvalidParameterException("outputPath is null");
        }
        this.vmdo = str;
    }

    public void setPhotoMime(String str) {
        Logger.v("FMotionPhotoMuxer", "setPhotoMime " + str);
        if (str == null || !str.startsWith(MessagingMessage.IMAGE_MIME_TYPE_PREFIX)) {
            return;
        }
        this.vmnew = str;
    }

    public void setPhotoPresentationTimestampUs(long j) {
        Logger.v("FMotionPhotoMuxer", "setPhotoPresentationTimestampUs " + j);
        this.vmfor = j;
    }

    public void setPhotoSource(FileInputStream fileInputStream) throws IOException {
        if (fileInputStream == null) {
            throw new InvalidParameterException("photoInputStream is null");
        }
        Logger.v("FMotionPhotoMuxer", "setDataSource photoInputStream position:" + fileInputStream.getChannel().position() + " available:" + fileInputStream.available());
        this.vmlong = fileInputStream;
    }

    public void setVMotionPhotoSource(int i) {
        Logger.v("FMotionPhotoMuxer", "setVMotionPhotoSource " + i);
        this.vmgoto = i;
    }

    public void setVMotionPhotoVersion(int i) {
        Logger.v("FMotionPhotoMuxer", "setVMotionPhotoVersion " + i);
        if (i > 0) {
            this.vmelse = i;
        }
    }

    public void setVideoFileSize(long j) {
        Logger.v("FMotionPhotoMuxer", "setVideoFileSize " + j);
        this.vmchar = j;
    }

    public void setVideoMime(String str) {
        Logger.v("FMotionPhotoMuxer", "setVideoMime " + str);
        if (str == null || !str.startsWith("video/")) {
            return;
        }
        this.vmint = str;
    }

    public void setVideoSource(FileInputStream fileInputStream) throws IOException {
        if (fileInputStream == null) {
            throw new InvalidParameterException("videoInputStream is null");
        }
        Logger.v("FMotionPhotoMuxer", "setDataSource videoInputStream position:" + fileInputStream.getChannel().position() + " available:" + fileInputStream.available());
        this.vmthis = fileInputStream;
    }

    public void setPhotoSource(String str) throws FileNotFoundException {
        Logger.v("FMotionPhotoMuxer", "setDataSource photoPath:" + str);
        if (str != null) {
            if (new File(str).exists()) {
                this.vmtry = str;
                return;
            }
            throw new FileNotFoundException("photoFile not found");
        }
        throw new InvalidParameterException("photoPath is null");
    }

    public void setVideoSource(String str) throws FileNotFoundException {
        Logger.v("FMotionPhotoMuxer", "setDataSource videoPath:" + str);
        if (str != null) {
            if (new File(str).exists()) {
                this.vmbyte = str;
                return;
            }
            throw new FileNotFoundException("videoFile not found");
        }
        throw new InvalidParameterException("videoPath is null");
    }
}
