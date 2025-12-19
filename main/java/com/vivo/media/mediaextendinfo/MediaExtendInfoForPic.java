package com.vivo.media.mediaextendinfo;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class MediaExtendInfoForPic extends MediaExtendInfo {
    private static final String TAG = "_V_MediaExtendInfoForPic";

    protected static int appendExtendInfo(String filePath, Map<String, Object> infos) throws ClassCastException {
        if (infos == null || infos.isEmpty()) {
            Log.i(TAG, "appendExtendInfo empty infos ");
            return 0;
        }
        File file = new File(filePath);
        if (!file.exists()) {
            Log.w(TAG, "appendExtendInfo file not exists!");
            return 0;
        }
        try {
            RandomAccessFile outStream = new RandomAccessFile(file, "rwd");
            return appendExtendInfo(outStream, infos);
        } catch (IOException e) {
            Log.w(TAG, "appendExtendInfo IOException e = " + e);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static int appendExtendInfo(java.io.OutputStream r21, java.util.Map<java.lang.String, java.lang.Object> r22) throws java.io.IOException, java.lang.ClassCastException {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.media.mediaextendinfo.MediaExtendInfoForPic.appendExtendInfo(java.io.OutputStream, java.util.Map):int");
    }

    protected static int appendExtendInfo(RandomAccessFile randomAccessFile, Map<String, Object> infos) throws IOException, ClassCastException {
        boolean isFullView;
        int mediaExtendInfoLength;
        int groupId;
        int bestMomentFlag;
        int mediaExtendInfoLength2 = getExtendInfosLength(randomAccessFile, false);
        if (mediaExtendInfoLength2 > 0) {
            randomAccessFile.setLength(randomAccessFile.length() - mediaExtendInfoLength2);
        }
        int addDatasLength = 0;
        if (randomAccessFile == null) {
            Log.w(TAG, "appendExtendInfo randomAccessFile null!");
            return 0;
        }
        if (infos != null && !infos.isEmpty()) {
            randomAccessFile.seek(randomAccessFile.length());
            infos.put(MediaExtendInfoUtil.VERSION, Integer.valueOf(MediaExtendInfoUtil.VERSIONCODE));
            JSONObject object = new JSONObject(infos);
            byte[] datas = convertExtendedData(object);
            if (datas != null && datas.length > 0) {
                int length = datas.length;
                if (length <= 0 || (length >= 10240 && !IS_NOT_LIMIT)) {
                    Log.w(TAG, "size " + length + " over 10240 is not allowed to append!");
                } else {
                    int index = 0;
                    int offset = 0;
                    while (length > offset + 1024) {
                        randomAccessFile.write(datas, offset, 1024);
                        index++;
                        offset = index * 1024;
                    }
                    if (length > offset) {
                        randomAccessFile.write(datas, offset, length - offset);
                    }
                    addDatasLength = 0 + datas.length;
                }
            }
            int length2 = 0;
            boolean hasGroupKey = false;
            boolean hasBestKey = false;
            boolean hasLiveKey = false;
            if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW)) {
                length2 = 1;
            }
            if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_CONTINUOUSHOOT)) {
                hasGroupKey = true;
            }
            if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_MOTIONCAPTURE)) {
                hasBestKey = true;
            }
            if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO)) {
                hasLiveKey = true;
            }
            if (hasLiveKey) {
                String livePhotoHashcode = (String) infos.get(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO);
                byte[] livephotoData = convertLivePhotoData(livePhotoHashcode);
                randomAccessFile.write(livephotoData);
                addDatasLength += livephotoData.length;
            } else if (length2 != 0 || hasGroupKey || hasBestKey) {
                Object object1 = infos.get(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW);
                Object object2 = infos.get(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW_ORIENTATION);
                Object object3 = infos.get(MediaExtendInfoUtil.CAMERA_JOINT_CONTINUOUSHOOT);
                Object object4 = infos.get(MediaExtendInfoUtil.CAMERA_JOINT_MOTIONCAPTURE);
                if (object1 == null) {
                    isFullView = false;
                } else {
                    boolean isFullView2 = ((Boolean) object1).booleanValue();
                    isFullView = isFullView2;
                }
                if (object2 == null) {
                    mediaExtendInfoLength = 0;
                } else {
                    mediaExtendInfoLength = ((Integer) object2).intValue();
                }
                if (object3 == null) {
                    groupId = 0;
                } else {
                    groupId = ((Integer) object3).intValue();
                }
                if (object4 == null) {
                    bestMomentFlag = 0;
                } else {
                    bestMomentFlag = ((Integer) object4).intValue();
                }
                Log.i(TAG, "appendExtendInfo isFullView = " + isFullView + " orientation = " + mediaExtendInfoLength + " groupId = " + groupId + " bestMomentFlag = " + bestMomentFlag);
                byte[] jointData = convertJointData(isFullView, mediaExtendInfoLength, groupId, bestMomentFlag);
                randomAccessFile.write(jointData);
                return addDatasLength + jointData.length;
            }
            return addDatasLength;
        }
        Log.i(TAG, "appendExtendInfo empty infos ");
        return 0;
    }
}
