package com.vivo.media.mediaextendinfo;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class MediaExtendInfoForVideoBoxFormat extends MediaExtendInfo {
    private static final String TAG = "_V_MediaExtendInfoForVideoBoxFormat";
    protected static final byte[] BOX_FORMAT_UUID = "uuid".getBytes();
    protected static final byte[] VIVO_MP4BOXUUID_INFO = "vivoMediaExtInfo".getBytes();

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

    protected static int appendExtendInfo(OutputStream outStream, Map<String, Object> infos) throws IOException, ClassCastException {
        boolean isFullView;
        int orientation;
        int groupId;
        int bestMomentFlag;
        byte[] livephotoOrjointData;
        int addDatasLength = 0;
        if (outStream == null) {
            Log.w(TAG, "appendExtendInfo outStream null!");
            return 0;
        }
        if (infos == null || infos.isEmpty()) {
            Log.i(TAG, "appendExtendInfo empty infos ");
            return 0;
        }
        try {
            try {
                byte[] boxSizeData = new byte[4];
                byte[] boxUuid = {117, 117, 105, 100};
                int addDatasLength2 = boxSizeData.length + 0 + boxUuid.length + VIVO_MP4BOXUUID_INFO.length;
                infos.put(MediaExtendInfoUtil.VERSION, Integer.valueOf(MediaExtendInfoUtil.VERSIONCODE));
                JSONObject object = new JSONObject(infos);
                byte[] datas = convertExtendedData(object);
                addDatasLength = addDatasLength2 + datas.length;
                boolean hasFullKey = false;
                boolean hasGroupKey = false;
                boolean hasBestKey = false;
                boolean hasLiveKey = false;
                if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW)) {
                    hasFullKey = true;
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
                    byte[] livephotoOrjointData2 = convertLivePhotoData(livePhotoHashcode);
                    addDatasLength += livephotoOrjointData2.length;
                    livephotoOrjointData = livephotoOrjointData2;
                } else if (!hasFullKey && !hasGroupKey && !hasBestKey) {
                    livephotoOrjointData = null;
                } else {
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
                        orientation = 0;
                    } else {
                        int orientation2 = ((Integer) object2).intValue();
                        orientation = orientation2;
                    }
                    if (object3 == null) {
                        groupId = 0;
                    } else {
                        int groupId2 = ((Integer) object3).intValue();
                        groupId = groupId2;
                    }
                    if (object4 == null) {
                        bestMomentFlag = 0;
                    } else {
                        int bestMomentFlag2 = ((Integer) object4).intValue();
                        bestMomentFlag = bestMomentFlag2;
                    }
                    Log.i(TAG, "appendExtendInfo isFullView = " + isFullView + " orientation = " + orientation + " groupId = " + groupId + " bestMomentFlag = " + bestMomentFlag);
                    livephotoOrjointData = convertJointData(isFullView, orientation, groupId, bestMomentFlag);
                    addDatasLength += livephotoOrjointData.length;
                }
                boxSizeData[0] = (byte) (((-16777216) & addDatasLength) >> 24);
                boxSizeData[1] = (byte) ((16711680 & addDatasLength) >> 16);
                boxSizeData[2] = (byte) ((65280 & addDatasLength) >> 8);
                boxSizeData[3] = (byte) (addDatasLength & 255);
                outStream.write(boxSizeData);
                outStream.write(boxUuid);
                outStream.write(VIVO_MP4BOXUUID_INFO);
                if (datas != null && datas.length > 0) {
                    int length = datas.length;
                    if (length <= 0 || (length >= 10240 && !IS_NOT_LIMIT)) {
                        Log.w(TAG, "size " + length + " over 10240 is not allowed to append!");
                    } else {
                        int index = 0;
                        int offset = 0;
                        while (length > offset + 1024) {
                            outStream.write(datas, offset, 1024);
                            index++;
                            offset = index * 1024;
                        }
                        if (length > offset) {
                            outStream.write(datas, offset, length - offset);
                        }
                    }
                }
                if (livephotoOrjointData != null) {
                    outStream.write(livephotoOrjointData);
                }
                if (outStream != null) {
                    try {
                        outStream.close();
                    } catch (Exception e) {
                        Log.e(TAG, "appendExtendInfo Error2 = " + e);
                    }
                }
                return addDatasLength;
            } catch (ClassCastException e2) {
                throw e2;
            } catch (Exception e3) {
                Log.e(TAG, "appendExtendInfo Error = " + e3);
                if (outStream != null) {
                    try {
                        outStream.close();
                    } catch (Exception e4) {
                        Log.e(TAG, "appendExtendInfo Error2 = " + e4);
                    }
                }
                return addDatasLength;
            }
        } finally {
        }
    }

    protected static int appendExtendInfo(RandomAccessFile randomAccessFile, Map<String, Object> infos) throws IOException, ClassCastException {
        boolean isFullView;
        int mediaExtendInfoLength;
        int groupId;
        int bestMomentFlag;
        byte[] livephotoOrjointData;
        int mediaExtendInfoLength2 = getExtendInfosLength(randomAccessFile, true);
        if (mediaExtendInfoLength2 > 0) {
            randomAccessFile.setLength(randomAccessFile.length() - mediaExtendInfoLength2);
        }
        if (randomAccessFile == null) {
            Log.w(TAG, "appendExtendInfo randomAccessFile null!");
            return 0;
        }
        if (infos != null && !infos.isEmpty()) {
            randomAccessFile.seek(randomAccessFile.length());
            byte[] boxSizeData = new byte[4];
            byte[] boxUuid = {117, 117, 105, 100};
            int addDatasLength = boxSizeData.length + 0 + boxUuid.length + VIVO_MP4BOXUUID_INFO.length;
            infos.put(MediaExtendInfoUtil.VERSION, Integer.valueOf(MediaExtendInfoUtil.VERSIONCODE));
            JSONObject object = new JSONObject(infos);
            byte[] datas = convertExtendedData(object);
            int addDatasLength2 = addDatasLength + datas.length;
            boolean hasFullKey = false;
            boolean hasGroupKey = false;
            boolean hasBestKey = false;
            boolean hasLiveKey = false;
            if (infos.containsKey(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW)) {
                hasFullKey = true;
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
                livephotoOrjointData = convertLivePhotoData(livePhotoHashcode);
                addDatasLength2 += livephotoOrjointData.length;
            } else if (!hasFullKey && !hasGroupKey && !hasBestKey) {
                livephotoOrjointData = null;
            } else {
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
                    int orientation = ((Integer) object2).intValue();
                    mediaExtendInfoLength = orientation;
                }
                if (object3 == null) {
                    groupId = 0;
                } else {
                    int groupId2 = ((Integer) object3).intValue();
                    groupId = groupId2;
                }
                if (object4 == null) {
                    bestMomentFlag = 0;
                } else {
                    int bestMomentFlag2 = ((Integer) object4).intValue();
                    bestMomentFlag = bestMomentFlag2;
                }
                Log.i(TAG, "appendExtendInfo isFullView = " + isFullView + " orientation = " + mediaExtendInfoLength + " groupId = " + groupId + " bestMomentFlag = " + bestMomentFlag);
                byte[] livephotoOrjointData2 = convertJointData(isFullView, mediaExtendInfoLength, groupId, bestMomentFlag);
                addDatasLength2 += livephotoOrjointData2.length;
                livephotoOrjointData = livephotoOrjointData2;
            }
            boxSizeData[0] = (byte) (((-16777216) & addDatasLength2) >> 24);
            boxSizeData[1] = (byte) ((16711680 & addDatasLength2) >> 16);
            boxSizeData[2] = (byte) ((65280 & addDatasLength2) >> 8);
            boxSizeData[3] = (byte) (addDatasLength2 & 255);
            randomAccessFile.write(boxSizeData);
            randomAccessFile.write(boxUuid);
            randomAccessFile.write(VIVO_MP4BOXUUID_INFO);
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
                }
            }
            if (livephotoOrjointData != null) {
                randomAccessFile.write(livephotoOrjointData);
            }
            return addDatasLength2;
        }
        Log.i(TAG, "appendExtendInfo empty infos ");
        return 0;
    }
}
