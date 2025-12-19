package com.motion.core;

import android.database.Cursor;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import com.motion.core.VLivePhoto;
import com.vivo.common.utils.VLog;
import com.vivo.media.mediaextendinfo.LivePhotoUtil;
import com.vivo.media.mediaextendinfo.MediaExtendInfoUtil;
import com.vivo.media.mediaextendinfo.Utils;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes5.dex */
public class VLivePhotoImplV1 extends VLivePhotoBase {
    private static final String TAG = "VLivePhotoImplV1";

    @Override // com.motion.core.VLivePhotoBase, com.motion.core.VLivePhoto
    public HashMap<Long, Boolean> isLivePhoto(List<VLivePhoto.MediaInfo> imageInfos) throws Exception {
        StringBuilder placeholders;
        String[] projection;
        String selection;
        String[] selectionArgs;
        if (!LivePhotoCore.ENABLE_LIVE_PHOTO_VIDEO_CHECK) {
            return super.isLivePhoto(imageInfos);
        }
        final HashMap<Long, Boolean> livePhotos = new HashMap<>();
        if (imageInfos == null || imageInfos.isEmpty()) {
            VLog.e(TAG, "isLivePhoto imageInfos is empty");
            return livePhotos;
        }
        VLog.i(TAG, "isLivePhoto imageInfos count:" + imageInfos.size());
        if (LivePhotoCore.DEBUG) {
            VLog.d(TAG, "isLivePhoto imageInfos:" + imageInfos);
        }
        long beginTime = SystemClock.elapsedRealtime();
        Cursor cursor = null;
        try {
            try {
                placeholders = new StringBuilder();
                int count = imageInfos.size();
                for (int i = 0; i < count; i++) {
                    if (i > 0) {
                        placeholders.append(',');
                    }
                    placeholders.append('?');
                }
                projection = new String[]{"_id", "_data", VLivePhoto.LIVE_PHOTO_COLUMN};
                selection = "live_photo IN (" + placeholders.toString() + NavigationBarInflaterView.KEY_CODE_END;
                selectionArgs = new String[count];
                for (int i2 = 0; i2 < count; i2++) {
                    selectionArgs[i2] = imageInfos.get(i2).getLivePhoto();
                }
            } catch (Exception e) {
                e = e;
            } catch (Throwable th) {
                e = th;
                LivePhotoCore.closeSilently(null);
                throw e;
            }
            try {
                cursor = this.mContext.getContentResolver().query(MediaStore.Video.Media.getContentUri("external"), projection, selection, selectionArgs, null);
                final HashSet<String> videoLivePhotos = new HashSet<>();
                while (cursor != null && cursor.moveToNext()) {
                    cursor.getLong(0);
                    cursor.getString(1);
                    StringBuilder placeholders2 = placeholders;
                    String livePhoto = cursor.getString(2);
                    videoLivePhotos.add(livePhoto);
                    placeholders = placeholders2;
                }
                imageInfos.forEach(new Consumer() { // from class: com.motion.core.VLivePhotoImplV1$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        VLivePhotoImplV1.lambda$isLivePhoto$0(videoLivePhotos, livePhotos, (VLivePhoto.MediaInfo) obj);
                    }
                });
                if (LivePhotoCore.DEBUG) {
                    VLog.d(TAG, "isLivePhoto cost:" + (SystemClock.elapsedRealtime() - beginTime) + "ms, livePhotos:" + livePhotos);
                }
                LivePhotoCore.closeSilently(cursor);
                return livePhotos;
            } catch (Exception e2) {
                e = e2;
                VLog.e(TAG, "isBatchLivePhoto query failed, e:" + e);
                LivePhotoCore.closeSilently(cursor);
                return livePhotos;
            }
        } catch (Throwable th2) {
            e = th2;
            LivePhotoCore.closeSilently(null);
            throw e;
        }
    }

    static /* synthetic */ void lambda$isLivePhoto$0(HashSet videoLivePhotos, HashMap livePhotos, VLivePhoto.MediaInfo info) {
        if (videoLivePhotos.contains(info.getLivePhoto())) {
            livePhotos.put(Long.valueOf(info.getId()), true);
        } else {
            livePhotos.put(Long.valueOf(info.getId()), false);
        }
    }

    @Override // com.motion.core.VLivePhoto
    public Pair<Integer, VLivePhoto.VideoInfo> getVideoMetaData(VLivePhoto.MediaInfo imageInfo, String videoPath) {
        if (imageInfo == null || TextUtils.isEmpty(imageInfo.getLivePhoto())) {
            VLog.e(TAG, "getVideoMetaData imageInfo is null");
            return new Pair<>(1, null);
        }
        String livePhotoHashCode = imageInfo.getLivePhoto();
        VLivePhoto.VideoInfo videoInfo = queryAttachedVideoInfo(MediaStore.Video.Media.getContentUri("external"), livePhotoHashCode);
        if (videoInfo == null || TextUtils.isEmpty(videoInfo.getPath())) {
            VLog.e(TAG, "getVideoMetaData query video failed, videoInfo:" + videoInfo);
            return new Pair<>(4, null);
        }
        String attachedVideoPath = videoInfo.getPath();
        File attachedVideoFile = new File(attachedVideoPath);
        if (!attachedVideoFile.exists()) {
            VLog.e(TAG, "getVideoMetaData attachedVideoFile not exists " + attachedVideoPath);
            return new Pair<>(3, null);
        }
        if (!LivePhotoCore.copyFile(attachedVideoPath, videoPath)) {
            return new Pair<>(3, null);
        }
        int coverTimeStamps = 0;
        long beginTime = SystemClock.elapsedRealtime();
        try {
            Object extendInfo = MediaExtendInfoUtil.getExtendInfo(videoPath, LivePhotoUtil.LIVEPHOTO_NEW_COVER_TIME);
            if (extendInfo != null) {
                coverTimeStamps = ((Integer) extendInfo).intValue();
            } else {
                Object extendInfo2 = MediaExtendInfoUtil.getExtendInfo(videoPath, LivePhotoUtil.LIVEPHOTO_IMAGE_TIME);
                if (extendInfo2 != null) {
                    int frameIndex = ((Integer) extendInfo2).intValue();
                    coverTimeStamps = calculateFramePtsMs(frameIndex);
                }
            }
        } catch (Exception e) {
            VLog.w(TAG, "getVideoMetaData get coverTime failed, e:" + e);
        }
        if (LivePhotoCore.DEBUG) {
            VLog.d(TAG, "getVideoMetaData get coverTime cost:" + (SystemClock.elapsedRealtime() - beginTime) + "ms");
        }
        return new Pair<>(0, videoInfo.buildUpon().setCoverTimeStampMs(coverTimeStamps).build());
    }

    @Override // com.motion.core.VLivePhoto
    public int exportLivePhoto(String coverPath, String videoPath, String outputCoverPath, int coverTimeStampMs) throws ClassCastException {
        String exportFileName;
        if (coverPath == null) {
            return LivePhotoCore.EXPORT_CODE_COVER_FILE_ERR;
        }
        if (videoPath == null) {
            return LivePhotoCore.EXPORT_CODE_VIDEO_FILE_ERR;
        }
        if (outputCoverPath == null) {
            return 7;
        }
        String exportFileName2 = new File(outputCoverPath).getName();
        try {
            exportFileName = exportFileName2.split("\\.")[0];
        } catch (Exception e) {
            exportFileName = exportFileName2;
        }
        String parentFilePath = new File(outputCoverPath).getParent();
        if (parentFilePath == null) {
            return LivePhotoCore.EXPORT_CODE_COVER_FILE_ERR;
        }
        String outputVideoPath = parentFilePath + File.separator + exportFileName + ".mp4";
        if (!LivePhotoCore.copyFile(coverPath, outputCoverPath) || !LivePhotoCore.copyFile(videoPath, outputVideoPath)) {
            return 7;
        }
        String hashCode = Utils.getLivePhotoHashCode();
        String packageName = this.mContext != null ? this.mContext.getPackageName() : null;
        int source = (packageName == null || !packageName.startsWith("com.tencent.mm")) ? -1 : 4;
        boolean res = LivePhotoUtil.addLivePhotoFlag(outputCoverPath, outputVideoPath, true, true, hashCode, coverTimeStampMs, source, false);
        if (!res) {
            VLog.e(TAG, "exportLivePhoto addLivePhotoFlag failed");
            return 7;
        }
        if (LivePhotoCore.DEBUG) {
            VLog.d(TAG, "exportLivePhoto outputCoverPath:" + outputCoverPath + " outputVideoPath:" + outputVideoPath + " coverTimeStampMs:" + coverTimeStampMs + " hashCode:" + hashCode);
        }
        MediaScannerConnection.scanFile(this.mContext, new String[]{outputCoverPath, outputVideoPath}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.motion.core.VLivePhotoImplV1.1
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String path, Uri uri) {
                VLog.d(VLivePhotoImplV1.TAG, "onScanCompleted path:" + path + " uri:" + uri);
            }
        });
        return LivePhotoCore.EXPORT_CODE_OK;
    }

    private VLivePhoto.VideoInfo queryAttachedVideoInfo(Uri uri, String livePhotoHashCode) {
        if (this.mContext == null) {
            VLog.e(TAG, "queryAttachedVideoInfo mContext is null");
            return null;
        }
        long beginTime = SystemClock.elapsedRealtime();
        String[] projection = {"_id", "_data", "_size", "width", "height", "duration"};
        String[] selectionArgs = {livePhotoHashCode};
        Cursor cursor = null;
        try {
            try {
                cursor = this.mContext.getContentResolver().query(uri, projection, "live_photo = ?", selectionArgs, null);
                while (cursor != null && cursor.moveToNext()) {
                    VLivePhoto.VideoInfo videoInfo = new VLivePhoto.VideoInfo.Builder().setId(cursor.getLong(0)).setPath(cursor.getString(1)).setSize(cursor.getLong(2)).setWidth(cursor.getInt(3)).setHeight(cursor.getInt(4)).setDuration(cursor.getLong(5)).build();
                    String path = videoInfo.getPath();
                    if (path != null && new File(path).exists()) {
                        if (LivePhotoCore.DEBUG) {
                            VLog.d(TAG, "queryAttachedVideoInfo cost:" + (SystemClock.elapsedRealtime() - beginTime) + "ms, videoInfo:" + videoInfo + " count:" + cursor.getCount());
                        }
                        return videoInfo;
                    }
                }
            } catch (Exception e) {
                VLog.e(TAG, "queryAttachedVideoInfo error: " + e);
            }
            return null;
        } finally {
            LivePhotoCore.closeSilently(cursor);
        }
    }

    private int calculateFramePtsMs(int frameIndex) {
        if (frameIndex >= 0) {
            return ((frameIndex * 1000) + 15) / 30;
        }
        return 0;
    }
}
