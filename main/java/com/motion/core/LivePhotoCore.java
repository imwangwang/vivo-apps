package com.motion.core;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.net.Uri;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.E2eeContactKeysManager;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import com.motion.core.VLivePhoto;
import com.vivo.common.utils.VLog;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class LivePhotoCore {
    private static final String DEV_VERSION = "20241105_V1.5";
    public static final int EXPORT_CODE_COVER_VIDEO_RATIO_INVALID = 6;
    public static final int EXPORT_CODE_EXPORT_FILE_FAIL = 7;
    public static final int EXPORT_CODE_INPUT_JSON_ERR = 5;
    public static final int GET_VIDEO_CODE_EXTRACT_VIDEO_ERROR = 3;
    public static final int GET_VIDEO_CODE_MEDIA_ID_INVALID = 1;
    public static final int GET_VIDEO_CODE_OBTAIN_METADATA_ERROR = 4;
    public static final int GET_VIDEO_CODE_OK = 0;
    public static final int GET_VIDEO_CODE_VIDEO_PATH_INVALID = 2;
    public static final String KEY_ERROR_CODE = "errorCode";
    static final int MOTION_PHOTO_FIRST_VERSION = 1;
    static final String MOTION_PHOTO_VALUE_PREFIX = "motionphoto";
    private static final String SAFE_CENTER = "com.vivo.safecenter";
    private static final String TAG = "LivePhotoCore";
    private Context mContext;
    private VLivePhoto mLivePhotoV1;
    private VLivePhoto mLivePhotoV2;
    public static String KEY_VIDEO_PATH = "videoPath";
    public static String KEY_COVER_PATH = "coverPath";
    public static String KEY_EXPORT_PATH = "exportPath";
    public static String KEY_VIDEO_SIZE = "videoSize";
    public static String KEY_VIDEO_HEIGHT = "videoHeight";
    public static String KEY_VIDEO_WIDHT = "videoWidth";
    public static String KEY_VIDEO_DURATION = "videoDuration";
    public static String KEY_COVER_TIME_STAMP_MS = "coverTimeStampMs";
    public static int EXPORT_CODE_OK = 0;
    public static int EXPORT_CODE_VIDEO_INVALID = 1;
    public static int EXPORT_CODE_COVER_INVALID = 2;
    public static int EXPORT_CODE_VIDEO_FILE_ERR = 3;
    public static int EXPORT_CODE_COVER_FILE_ERR = 4;
    public static int INIT_CODE_OK = 0;
    public static String KEY_CORE_DATA_CORE_VERSION = "coreVersion";
    public static String KEY_CORE_DATA_SYS_VERSION = "sysVersion";
    public static int CORE_VERSION_1 = 1;
    static final boolean DEBUG = SystemProperties.getBoolean("debug.vivo.livephotocore", false);
    static final int LIVE_PHOTO_VERSION = SystemProperties.getInt("ro.vivo.camera.livephoto.version", -1);
    static final boolean ENABLE_LIVE_PHOTO_VIDEO_CHECK = SystemProperties.getBoolean("persist.vivo.audio.feature.livephoto.video.check.enable", true);
    static final Pattern PATTERN_RELATIVE_PATH = Pattern.compile("(?i)^/storage/(?:emulated/[0-9]+/|[^/]+/)");

    public String getCoreMetaData() throws JSONException {
        JSONObject jsonObject = new JSONObject();
        try {
            String sysVersion = SystemProperties.get("ro.build.software.version", "");
            jsonObject.put(KEY_CORE_DATA_CORE_VERSION, CORE_VERSION_1);
            jsonObject.put(KEY_CORE_DATA_SYS_VERSION, sysVersion);
            jsonObject.put("wechatKey", "303e1e50a7e5a84dc261223a0dd6a083");
            String sysVersion2 = jsonObject.toString();
            return sysVersion2;
        } catch (JSONException e) {
            VLog.e(TAG, "getCoreMetaData failed, e:" + e);
            return null;
        }
    }

    public boolean isSupport() {
        boolean livephotoEnable = SystemProperties.getBoolean("persist.vivo.audio.feature.livephoto.wc.enable", false);
        VLog.i(TAG, "isSupport livephotoEnable:" + livephotoEnable);
        return livephotoEnable;
    }

    public int initCore(Context context) {
        this.mContext = context;
        VLog.d(TAG, "initCore dev version:20241105_V1.5 live photo version:" + LIVE_PHOTO_VERSION);
        return INIT_CODE_OK;
    }

    public HashMap<Long, Boolean> isLivePhoto(List<Long> mediaIdList) {
        if (DEBUG) {
            VLog.d(TAG, "isLivePhoto mediaIdList:" + mediaIdList);
        }
        if (mediaIdList == null || mediaIdList.isEmpty()) {
            VLog.e(TAG, "isLivePhoto mediaIdList is invalid");
            return new HashMap<>();
        }
        if (mediaIdList.size() == 1) {
            Long mediaId = mediaIdList.get(0);
            if (mediaId == null) {
                return new HashMap<>();
            }
            VLivePhoto.MediaInfo mediaInfo = queryLivePhoto(mediaId.longValue());
            if (mediaInfo != null && !TextUtils.isEmpty(mediaInfo.getLivePhoto())) {
                VLivePhoto vLivePhoto = getVLivePhoto(mediaInfo.getLivePhoto(), false);
                List<VLivePhoto.MediaInfo> mediaInfos = Arrays.asList(mediaInfo);
                return vLivePhoto.isLivePhoto(mediaInfos);
            }
            HashMap<Long, Boolean> map = new HashMap<>();
            map.put(mediaId, false);
            return map;
        }
        return isBatchLivePhoto(mediaIdList);
    }

    private HashMap<Long, Boolean> isBatchLivePhoto(List<Long> mediaIdList) {
        StringBuilder placeholders;
        HashMap<Long, Boolean> livePhotos = new HashMap<>();
        if (this.mContext == null) {
            VLog.e(TAG, "isBatchLivePhoto mContext is null");
            return livePhotos;
        }
        if (mediaIdList == null || mediaIdList.isEmpty()) {
            VLog.e(TAG, "isBatchLivePhoto mediaIdList is invalid");
            return livePhotos;
        }
        long beginTime = SystemClock.elapsedRealtime();
        Cursor cursor = null;
        ArrayList<VLivePhoto.MediaInfo> v1ImageInfos = new ArrayList<>();
        ArrayList<VLivePhoto.MediaInfo> v2ImageInfos = new ArrayList<>();
        try {
            try {
                StringBuilder placeholders2 = new StringBuilder();
                int count = mediaIdList.size();
                for (int i = 0; i < count; i++) {
                    if (i > 0) {
                        placeholders2.append(',');
                    }
                    placeholders2.append('?');
                }
                String[] projection = {"_id", "_data", VLivePhoto.LIVE_PHOTO_COLUMN};
                String selection = "_id IN (" + placeholders2.toString() + NavigationBarInflaterView.KEY_CODE_END;
                String[] selectionArgs = new String[count];
                for (int i2 = 0; i2 < count; i2++) {
                    selectionArgs[i2] = Long.toString(mediaIdList.get(i2).longValue());
                }
                cursor = this.mContext.getContentResolver().query(MediaStore.Images.Media.getContentUri("external"), projection, selection, selectionArgs, null);
                while (cursor != null) {
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    long id = cursor.getLong(0);
                    String path = cursor.getString(1);
                    String livePhoto = cursor.getString(2);
                    if (TextUtils.isEmpty(livePhoto)) {
                        placeholders = placeholders2;
                        livePhotos.put(Long.valueOf(id), false);
                    } else {
                        placeholders = placeholders2;
                        VLivePhoto.MediaInfo mediaInfo = new VLivePhoto.MediaInfo.Builder().setId(id).setPath(path).setLivePhoto(livePhoto).build();
                        if (livePhoto.startsWith(MOTION_PHOTO_VALUE_PREFIX)) {
                            v2ImageInfos.add(mediaInfo);
                        } else {
                            v1ImageInfos.add(mediaInfo);
                        }
                    }
                    placeholders2 = placeholders;
                }
                closeSilently(cursor);
                checkVideoValidAndAdd(v1ImageInfos, livePhotos);
                checkVideoValidAndAdd(v2ImageInfos, livePhotos);
                VLog.i(TAG, "isBatchLivePhoto source count:" + mediaIdList.size() + " dst count:" + livePhotos.size() + " cost:" + (SystemClock.elapsedRealtime() - beginTime));
                if (DEBUG) {
                    VLog.d(TAG, "isBatchLivePhoto livePhotos:" + livePhotos);
                }
                return livePhotos;
            } catch (Exception e) {
                VLog.e(TAG, "isBatchLivePhoto query failed, e:" + e);
                closeSilently(cursor);
                return livePhotos;
            }
        } catch (Throwable th) {
            closeSilently(cursor);
            throw th;
        }
    }

    private void checkVideoValidAndAdd(List<VLivePhoto.MediaInfo> imageInfos, HashMap<Long, Boolean> livePhotos) {
        if (imageInfos != null && !imageInfos.isEmpty() && livePhotos != null) {
            VLivePhoto vLivePhoto = getVLivePhoto(imageInfos.get(0).getLivePhoto(), false);
            HashMap<Long, Boolean> result = vLivePhoto.isLivePhoto(imageInfos);
            if (result != null && !result.isEmpty()) {
                livePhotos.putAll(result);
            }
        }
    }

    public String getVideoMetaData(long mediaId, String videoPath) throws JSONException {
        JSONObject jsonObject = new JSONObject();
        if (videoPath == null) {
            VLog.e(TAG, "getVideoMetaData videoPath is null");
            try {
                jsonObject.put("errorCode", 2);
            } catch (JSONException e) {
            }
            return jsonObject.toString();
        }
        VLivePhoto.MediaInfo mediaInfo = queryLivePhoto(mediaId);
        if (mediaInfo == null || TextUtils.isEmpty(mediaInfo.getLivePhoto())) {
            VLog.e(TAG, "getVideoMetaData query photo failed, mediaInfo:" + mediaInfo);
            try {
                jsonObject.put("errorCode", 1);
            } catch (JSONException e2) {
            }
            return jsonObject.toString();
        }
        VLivePhoto vLivePhoto = getVLivePhoto(mediaInfo.getLivePhoto(), false);
        if (vLivePhoto == null) {
            VLog.e(TAG, "getVLivePhoto is null");
            try {
                jsonObject.put("errorCode", 1);
            } catch (JSONException e3) {
            }
            return jsonObject.toString();
        }
        Pair<Integer, VLivePhoto.VideoInfo> videoMetaData = vLivePhoto.getVideoMetaData(mediaInfo, videoPath);
        int errorCode = videoMetaData.first.intValue();
        if (errorCode != 0) {
            try {
                jsonObject.put("errorCode", errorCode);
            } catch (JSONException e4) {
            }
            return jsonObject.toString();
        }
        VLivePhoto.VideoInfo videoInfo = videoMetaData.second;
        if (videoInfo == null) {
            try {
                jsonObject.put("errorCode", 3);
            } catch (JSONException e5) {
            }
            return jsonObject.toString();
        }
        try {
            jsonObject.put("errorCode", 0);
            jsonObject.put(KEY_VIDEO_PATH, videoPath);
            jsonObject.put(KEY_VIDEO_SIZE, videoInfo.getSize());
            jsonObject.put(KEY_VIDEO_HEIGHT, videoInfo.getHeight());
            jsonObject.put(KEY_VIDEO_WIDHT, videoInfo.getWidth());
            jsonObject.put(KEY_VIDEO_DURATION, videoInfo.getDuration());
            jsonObject.put(KEY_COVER_TIME_STAMP_MS, videoInfo.getCoverTimeStampMs());
            VLog.i(TAG, "getVideoMetaData vLivePhoto:" + vLivePhoto + " mediaId:" + mediaId + " meta:" + jsonObject.toString());
            return jsonObject.toString();
        } catch (JSONException e6) {
            VLog.e(TAG, "getVideoMetaData json put failed, e:" + e6);
            return "";
        }
    }

    public int exportLivePhoto(String json) throws JSONException {
        VLog.i(TAG, "exportLivePhoto json:" + json);
        if (this.mContext == null) {
            VLog.e(TAG, "exportLivePhoto mContext is null.");
            return EXPORT_CODE_COVER_FILE_ERR;
        }
        try {
            JSONObject jsonObj = new JSONObject(json);
            String coverPath = jsonObj.getString(KEY_COVER_PATH);
            if (coverPath != null && new File(coverPath).exists()) {
                String videoPath = jsonObj.getString(KEY_VIDEO_PATH);
                if (videoPath != null && new File(videoPath).exists()) {
                    String outputCoverPath = jsonObj.getString(KEY_EXPORT_PATH);
                    if (outputCoverPath == null) {
                        VLog.e(TAG, "exportLivePhoto outputCoverPath is null.");
                        return 5;
                    }
                    int coverTimeStamps = jsonObj.getInt(KEY_COVER_TIME_STAMP_MS);
                    VLivePhoto vLivePhoto = getVLivePhoto(null, true);
                    if (vLivePhoto == null) {
                        VLog.e(TAG, "exportLivePhoto vLivePhoto is null.");
                        return 7;
                    }
                    return vLivePhoto.exportLivePhoto(coverPath, videoPath, outputCoverPath, Math.max(coverTimeStamps, 0));
                }
                VLog.e(TAG, "exportLivePhoto failed, video file not exist, videoPath:" + videoPath);
                return EXPORT_CODE_VIDEO_FILE_ERR;
            }
            VLog.e(TAG, "exportLivePhoto failed, cover file not exist, coverPath:" + coverPath);
            return EXPORT_CODE_COVER_FILE_ERR;
        } catch (JSONException je) {
            VLog.e(TAG, "exportLivePhoto json failed, json:" + json + " e:" + je);
            return 5;
        } catch (Exception e) {
            VLog.e(TAG, "exportLivePhoto failed, json:" + json + " e:" + e);
            return 7;
        }
    }

    private VLivePhoto getVLivePhoto(String livePhoto, boolean export) {
        if ((export && LIVE_PHOTO_VERSION >= 1) || (livePhoto != null && livePhoto.startsWith(MOTION_PHOTO_VALUE_PREFIX))) {
            if (this.mLivePhotoV2 == null) {
                this.mLivePhotoV2 = VLivePhoto.createVLivePhoto(this.mContext, 2);
            }
            return this.mLivePhotoV2;
        }
        if (this.mLivePhotoV1 == null) {
            this.mLivePhotoV1 = VLivePhoto.createVLivePhoto(this.mContext, 1);
        }
        return this.mLivePhotoV1;
    }

    Uri insertMediaToDatabase(String filePath, Uri contentUri, String hash) throws IOException {
        if (this.mContext == null) {
            VLog.e(TAG, "insertMediaToDatabase failed mContext is null, filePath:" + filePath);
            return null;
        }
        String relativePath = extractRelativePath(filePath);
        if (relativePath == null) {
            VLog.e(TAG, "insertMediaToDatabase failed relativePath is null, filePath:" + filePath);
            return null;
        }
        ContentValues values = new ContentValues();
        values.put("relative_path", relativePath);
        values.put("_display_name", new File(filePath).getName());
        values.put(VLivePhoto.LIVE_PHOTO_COLUMN, hash);
        return this.mContext.getContentResolver().insert(contentUri, values);
    }

    void updateMediaStore(Uri uri, String hash) {
        if (this.mContext == null) {
            VLog.e(TAG, "updateMediaStore failed mContext is null, uri:" + uri);
            return;
        }
        ContentValues values = new ContentValues();
        values.put(VLivePhoto.LIVE_PHOTO_COLUMN, hash);
        this.mContext.getContentResolver().update(uri, values, null, null);
    }

    static String extractRelativePath(String data) throws IOException {
        int lastSlash;
        if (data == null) {
            return null;
        }
        try {
            String path = new File(data).getCanonicalPath();
            Matcher matcher = PATTERN_RELATIVE_PATH.matcher(path);
            if (!matcher.find() || (lastSlash = path.lastIndexOf(47)) == -1 || lastSlash < matcher.end()) {
                return null;
            }
            return path.substring(matcher.end(), lastSlash + 1);
        } catch (IOException e) {
            VLog.d(TAG, "Unable to get canonical path from invalid data path: " + data + " e:" + e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean copyFile(java.lang.String r24, java.lang.String r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motion.core.LivePhotoCore.copyFile(java.lang.String, java.lang.String):boolean");
    }

    static void closeSilently(Closeable c) {
        if (c != null) {
            try {
                c.close();
            } catch (Throwable var2) {
                VLog.e(TAG, "close fail e:" + var2);
            }
        }
    }

    private String postCheck(String livePhoto, String path, String ownerPkg) {
        if (livePhoto == null && (SAFE_CENTER.equals(ownerPkg) || (path != null && path.contains(SAFE_CENTER)))) {
            long now = SystemClock.elapsedRealtime();
            livePhoto = getLivePhotoValueFromFile(path);
            if (DEBUG) {
                VLog.d(TAG, "postCheck cost:" + (SystemClock.elapsedRealtime() - now) + " livePhoto:" + livePhoto);
            }
        }
        return livePhoto;
    }

    private static String getLivePhotoValueFromFile(String path) {
        RandomAccessFile randomAccessFile = null;
        byte[] tmpBuff = new byte[47];
        try {
            File videoFile = new File(path);
            randomAccessFile = new RandomAccessFile(videoFile, "r");
            long fileEnd = randomAccessFile.length();
            randomAccessFile.seek(fileEnd - 47);
            randomAccessFile.read(tmpBuff);
            randomAccessFile.seek(0L);
            if ((tmpBuff[0] & 255) != 0 || (tmpBuff[1] & 255) != 0 || (tmpBuff[2] & 255) != 0 || (tmpBuff[3] & 255) != 47 || (tmpBuff[32] & 255) != 255 || (tmpBuff[33] & 255) != 255 || (tmpBuff[34] & 255) != 255 || (tmpBuff[35] & 255) != 255) {
                return null;
            }
            byte[] hashBytes = new byte[28];
            for (int index = 0; index < 28; index++) {
                hashBytes[index] = tmpBuff[index + 4];
            }
            String livephoto = new String(hashBytes);
            return livephoto;
        } catch (Exception e) {
            VLog.e(TAG, "getLivePhoto failed, path:" + path + " e:" + e);
            return null;
        } finally {
            closeSilently(randomAccessFile);
        }
    }

    VLivePhoto.MediaInfo queryLivePhoto(long mediaId) {
        Uri uri = ContentUris.withAppendedId(MediaStore.Files.getContentUri("external_primary"), mediaId);
        return queryLivePhoto(uri);
    }

    VLivePhoto.MediaInfo queryLivePhoto(Uri uri) throws Throwable {
        Context context = this.mContext;
        String str = TAG;
        if (context == null) {
            VLog.e(TAG, "queryLivePhoto mContext is null");
            return null;
        }
        long beginTime = SystemClock.elapsedRealtime();
        String[] projection = {"_id", "_data", E2eeContactKeysManager.E2eeContactKeys.OWNER_PACKAGE_NAME, VLivePhoto.LIVE_PHOTO_COLUMN};
        Cursor cursor = null;
        try {
            try {
                cursor = this.mContext.getContentResolver().query(uri, projection, null, null, null);
                try {
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th) {
                th = th;
                closeSilently(cursor);
                throw th;
            }
            if (cursor == null || !cursor.moveToFirst()) {
                VLog.w(TAG, String.format("%s is not a live photo.", uri));
                closeSilently(cursor);
                return null;
            }
            long id = cursor.getLong(0);
            String path = cursor.getString(1);
            String ownerPkg = cursor.getString(2);
            String livePhoto = postCheck(cursor.getString(3), path, ownerPkg);
            if (livePhoto != null && (livePhoto.startsWith("slim_video") || livePhoto.startsWith("compress_video"))) {
                VLog.w(TAG, "queryLivePhoto never happen, uri:" + uri + " path:" + path + " livePhoto:" + livePhoto);
                livePhoto = null;
            }
            VLivePhoto.MediaInfo mediaInfo = new VLivePhoto.MediaInfo.Builder().setId(id).setPath(path).setLivePhoto(livePhoto).setOwnerPkg(ownerPkg).build();
            if (DEBUG) {
                try {
                    VLog.d(TAG, "queryLivePhoto cost:" + (SystemClock.elapsedRealtime() - beginTime) + "ms, mediaInfo:" + mediaInfo);
                } catch (Exception e3) {
                    e = e3;
                    str = TAG;
                    VLog.e(str, "query error: " + e);
                    closeSilently(cursor);
                    return null;
                }
            }
            closeSilently(cursor);
            return mediaInfo;
        } catch (Throwable th2) {
            th = th2;
            closeSilently(cursor);
            throw th;
        }
    }
}
