package com.vivo.media.mediaextendinfo;

import android.util.Log;
import com.vivo.base.media.common.ErrorCode;
import com.vivo.base.muxer.jpeg.MotionPhotoMuxer;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class LivePhotoUtil {
    public static final String LIVEPHOTO_IMAGE_TIME = "com.android.camera.imageTime";
    public static final String LIVEPHOTO_IOS_VERSION = "com.vivo.gallery.livePhoto.iosVersion";
    public static final String LIVEPHOTO_NEW_COVER_TIME = "com.vivo.gallery.livePhoto.newCoverTime";
    public static final String LIVEPHOTO_SOURCE = "com.vivo.gallery.livephoto.source";
    public static final int LIVEPHOTO_SOURCE_WC = 4;
    private static final String MOTION_PHOTO_VALUE_PREFIX = "motionphoto";
    private static final String TAG = "LivePhotoUtil";

    public static boolean addLivePhotoFlag(String imageFilePath, String videoFilePath, boolean canCoverOldInfos, boolean useOldModified) {
        if (imageFilePath == null || videoFilePath == null) {
            return false;
        }
        String hashCode = Utils.getLivePhotoHashCode();
        return addLivePhotoFlag(imageFilePath, videoFilePath, canCoverOldInfos, useOldModified, hashCode);
    }

    public static boolean addLivePhotoFlag(String imageFilePath, String videoFilePath, boolean canCoverOldInfos, boolean useOldModified, String hashCode) {
        return addLivePhotoFlag(imageFilePath, videoFilePath, canCoverOldInfos, useOldModified, hashCode, -1, -1, true);
    }

    public static boolean addLivePhotoFlag(String imageFilePath, String videoFilePath, boolean canCoverOldInfos, boolean useOldModified, String hashCode, int newCoverTimeMs, int source, boolean forIOS) throws ClassCastException {
        Map<String, Object> imageInfos;
        Map<String, Object> videoInfos;
        String hashCode2;
        if (imageFilePath == null || videoFilePath == null) {
            return false;
        }
        if (canCoverOldInfos) {
            imageInfos = new HashMap<>();
        } else {
            imageInfos = MediaExtendInfoUtil.getExtendInfos(imageFilePath);
        }
        if (canCoverOldInfos) {
            videoInfos = new HashMap<>();
        } else {
            videoInfos = MediaExtendInfoUtil.getExtendInfos(videoFilePath);
        }
        Object imageHashcode = imageInfos.get(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO);
        Object videoHashcode = videoInfos.get(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO);
        if (imageHashcode != null && imageHashcode.equals(videoHashcode)) {
            Log.d(TAG, "addLivePhotoFlag already has flag");
            return true;
        }
        long lastModified = -1;
        File fileImage = new File(imageFilePath);
        if (useOldModified) {
            lastModified = fileImage.exists() ? fileImage.lastModified() : -1L;
        }
        if (imageHashcode instanceof String) {
            Log.d(TAG, "addLivePhotoFlag-0 imageHashcode= " + imageHashcode + ", videoHashcode= " + videoHashcode);
            hashCode2 = (String) imageHashcode;
        } else if (!(videoHashcode instanceof String)) {
            hashCode2 = hashCode;
        } else {
            Log.d(TAG, "addLivePhotoFlag-1 imageHashcode= " + imageHashcode + ", videoHashcode= " + videoHashcode);
            hashCode2 = (String) videoHashcode;
        }
        while (hashCode2.length() < 28) {
            hashCode2 = hashCode2 + "0";
        }
        imageInfos.put(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO, hashCode2);
        if (forIOS) {
            imageInfos.put(LIVEPHOTO_IOS_VERSION, 1);
        }
        if (source > 0) {
            imageInfos.put(LIVEPHOTO_SOURCE, Integer.valueOf(source));
        }
        int imageResult = MediaExtendInfoUtil.appendExtendInfo(imageFilePath, imageInfos, false);
        if (lastModified != -1) {
            fileImage.setLastModified(lastModified);
        }
        File fileVideo = new File(videoFilePath);
        if (useOldModified) {
            lastModified = fileVideo.exists() ? fileVideo.lastModified() : -1L;
        }
        videoInfos.put(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO, hashCode2);
        if (forIOS) {
            videoInfos.put(LIVEPHOTO_IOS_VERSION, 1);
        }
        if (newCoverTimeMs >= 0) {
            videoInfos.put(LIVEPHOTO_NEW_COVER_TIME, Integer.valueOf(newCoverTimeMs));
        }
        int videoResult = MediaExtendInfoUtil.appendExtendInfo(videoFilePath, videoInfos, true);
        if (lastModified != -1) {
            fileVideo.setLastModified(lastModified);
        }
        return imageResult > 0 && videoResult > 0;
    }

    public static boolean isSupportMovSidedataRotationParse() {
        return true;
    }

    public static boolean createMotionPhotoFile(String photoPath, String photoMime, long photoPresentationTimestampUs, boolean motionPhoto, String videoPath, String videoMime, String outputFilePath, int vMotionPhotoVersion, int vMotionPhotoSource) throws Throwable {
        int imageResult;
        MotionPhotoMuxer motionPhotoMuxer = new MotionPhotoMuxer();
        try {
            Map<String, Object> videoInfos = new HashMap<>();
            String livePhotoStr = String.format("%-28s", "motionphoto000" + vMotionPhotoVersion).replace(' ', '0');
            videoInfos.put(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO, livePhotoStr);
            videoInfos.put(LIVEPHOTO_NEW_COVER_TIME, Integer.valueOf((int) (photoPresentationTimestampUs / 1000)));
            imageResult = MediaExtendInfoUtil.appendExtendInfo(videoPath, videoInfos, true);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (imageResult <= 0) {
                throw new IOException("exportLivePhoto appendExtendInfo failed");
            }
            try {
                motionPhotoMuxer.setPhotoSource(photoPath);
                motionPhotoMuxer.setVideoSource(videoPath);
                try {
                    motionPhotoMuxer.setOutput(outputFilePath);
                    motionPhotoMuxer.setPhotoPresentationTimestampUs(photoPresentationTimestampUs);
                    motionPhotoMuxer.setVideoFileSize(new File(videoPath).length());
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                motionPhotoMuxer.release();
                throw th;
            }
            try {
                motionPhotoMuxer.setPhotoMime(photoMime);
                try {
                    motionPhotoMuxer.setVideoMime(videoMime);
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    motionPhotoMuxer.setMotionPhoto(motionPhoto);
                    motionPhotoMuxer.setVMotionPhotoVersion(vMotionPhotoVersion);
                    motionPhotoMuxer.setVMotionPhotoSource(vMotionPhotoSource);
                    ErrorCode errorCode = motionPhotoMuxer.execute();
                    if (errorCode != ErrorCode.OK) {
                        throw new IOException("exportLivePhoto execute failed, errorCode:" + errorCode);
                    }
                    motionPhotoMuxer.release();
                    return true;
                } catch (Throwable th5) {
                    th = th5;
                    motionPhotoMuxer.release();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                motionPhotoMuxer.release();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            motionPhotoMuxer.release();
            throw th;
        }
    }

    public static boolean removeLivePhotoExtendInfo(String videoPath) {
        Map<String, Object> infos = MediaExtendInfoUtil.getExtendInfos(videoPath);
        if (infos != null && infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO)) {
            infos.remove(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO);
            if (MediaExtendInfoUtil.appendExtendInfo(videoPath, infos, true) <= 0) {
                VLog.w(TAG, "getVideoMetaData remove extend infos failed");
                return false;
            }
        }
        return true;
    }
}
