package com.motion.core;

import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.SystemClock;
import com.motion.core.VLivePhoto;
import com.vivo.base.media.common.motionphoto.MotionPhotoXmpConst;
import com.vivo.base.media.common.util.FileUtil;
import com.vivo.common.utils.VLog;
import com.vivo.media.mediaextendinfo.LivePhotoUtil;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public class VLivePhotoImplV2 extends VLivePhotoBase {
    private static final String TAG = "VLivePhotoImplV2";

    @Override // com.motion.core.VLivePhotoBase, com.motion.core.VLivePhoto
    public HashMap<Long, Boolean> isLivePhoto(List<VLivePhoto.MediaInfo> imageInfos) {
        if (imageInfos != null) {
            VLog.i(TAG, "isLivePhoto imageInfos count:" + imageInfos.size());
        }
        long beginTime = SystemClock.elapsedRealtime();
        HashMap<Long, Boolean> livePhotos = super.isLivePhoto(imageInfos);
        if (LivePhotoCore.DEBUG) {
            VLog.d(TAG, "isLivePhoto cost:" + (SystemClock.elapsedRealtime() - beginTime) + "ms, livePhotos:" + livePhotos);
        }
        return livePhotos;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0130, code lost:
    
        r10 = new com.motion.core.VLivePhoto.VideoInfo.Builder().setSize(new java.io.File(r21).length()).setWidth(r14.getInteger("width", 0)).setHeight(r14.getInteger("height", 0)).setDuration(r14.getLong(android.media.MediaFormat.KEY_DURATION, 0) / 1000).setCoverTimeStampMs((int) (r4.photoPresentationTimestampUs / 1000)).build();
     */
    @Override // com.motion.core.VLivePhoto
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.Integer, com.motion.core.VLivePhoto.VideoInfo> getVideoMetaData(com.motion.core.VLivePhoto.MediaInfo r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motion.core.VLivePhotoImplV2.getVideoMetaData(com.motion.core.VLivePhoto$MediaInfo, java.lang.String):android.util.Pair");
    }

    @Override // com.motion.core.VLivePhoto
    public int exportLivePhoto(String coverPath, String videoPath, String exportPath, int coverTimeStampMs) throws Throwable {
        File tempFile;
        VLog.i(TAG, "exportLivePhoto coverPath:" + coverPath + " videoPath:" + videoPath + " exportPath:" + exportPath + " coverTimeStampMs:" + coverTimeStampMs);
        if (this.mContext == null) {
            VLog.e(TAG, "exportLivePhoto mContext is null.");
            return LivePhotoCore.EXPORT_CODE_COVER_FILE_ERR;
        }
        File tempFile2 = null;
        try {
            tempFile = File.createTempFile("v_motion_photo", "temp");
        } catch (Throwable th) {
            th = th;
        }
        try {
            String tempFilePath = tempFile.getAbsolutePath();
            long size = FileUtil.copyFile(videoPath, tempFilePath);
            if (size == new File(videoPath).length()) {
                boolean res = LivePhotoUtil.createMotionPhotoFile(coverPath, "image/jpeg", coverTimeStampMs * 1000, true, tempFilePath, "video/mp4", exportPath, LivePhotoCore.LIVE_PHOTO_VERSION, MotionPhotoXmpConst.getMotionPhotoSource(this.mContext.getPackageName()));
                if (res) {
                    MediaScannerConnection.scanFile(this.mContext, new String[]{exportPath}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.motion.core.VLivePhotoImplV2.1
                        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                        public void onScanCompleted(String path, Uri uri) {
                            VLog.d(VLivePhotoImplV2.TAG, "onScanCompleted path:" + path + " uri:" + uri);
                        }
                    });
                }
                int i = res ? LivePhotoCore.EXPORT_CODE_OK : 7;
                if (tempFile != null) {
                    tempFile.delete();
                }
                return i;
            }
            if (tempFile != null) {
                tempFile.delete();
            }
            return 7;
        } catch (Throwable th2) {
            th = th2;
            tempFile2 = tempFile;
            if (tempFile2 != null) {
                tempFile2.delete();
            }
            throw th;
        }
    }
}
