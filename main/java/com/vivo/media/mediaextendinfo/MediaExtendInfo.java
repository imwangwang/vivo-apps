package com.vivo.media.mediaextendinfo;

import android.hardware.biometrics.face.AcquiredInfo;
import android.media.MediaMetrics;
import android.text.Spanned;
import android.util.Log;
import com.android.internal.telephony.GsmAlphabet;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class MediaExtendInfo {
    protected static boolean IS_NOT_LIMIT = MediaMetrics.Value.YES.equals((String) getStaticValue("android.os.SystemProperties", "get", "debug.camera.extendinfo", MediaMetrics.Value.NO));
    protected static final int JOINT_ENDDATA_LENGTH = 31;
    protected static final int LIVEPHOTO_ENDDATA_LENGTH = 47;
    protected static final int NO_ENDDATA_LENGTH = -1;
    protected static final int REFOCUS_ENDDATA_LENGTH = 59;
    protected static final int SIZE_LIMIT = 10240;
    private static final String TAG = "_V_MediaExtendInfo";

    protected static byte[] convertExtendedData(JSONObject infosJson) {
        if (infosJson == null) {
            Log.d(TAG, "convertExtendedData infosJson is null");
            return null;
        }
        String infos = infosJson.toString();
        byte[] bytes = infos.getBytes();
        int infosLen = bytes.length;
        int datasLength = infosLen + 4 + 4 + 11;
        byte[] datas = new byte[datasLength];
        int index = 0 + 1;
        datas[0] = 118;
        int index2 = index + 1;
        datas[index] = 105;
        int index3 = index2 + 1;
        datas[index2] = 118;
        int index4 = index3 + 1;
        datas[index3] = 111;
        while (index4 < infosLen + 4) {
            datas[index4] = bytes[index4 - 4];
            index4++;
        }
        int index5 = index4 + 1;
        datas[index4] = (byte) (((-16777216) & infosLen) >> 24);
        int index6 = index5 + 1;
        datas[index5] = (byte) ((16711680 & infosLen) >> 16);
        int index7 = index6 + 1;
        datas[index6] = (byte) ((65280 & infosLen) >> 8);
        int index8 = index7 + 1;
        datas[index7] = (byte) (infosLen & 255);
        int index9 = index8 + 1;
        datas[index8] = 99;
        int index10 = index9 + 1;
        datas[index9] = 97;
        int index11 = index10 + 1;
        datas[index10] = 109;
        int index12 = index11 + 1;
        datas[index11] = 101;
        int index13 = index12 + 1;
        datas[index12] = 114;
        int index14 = index13 + 1;
        datas[index13] = 97;
        int index15 = index14 + 1;
        datas[index14] = 108;
        int index16 = index15 + 1;
        datas[index15] = 98;
        int index17 = index16 + 1;
        datas[index16] = 117;
        int index18 = index17 + 1;
        datas[index17] = 109;
        int i = index18 + 1;
        datas[index18] = 33;
        return datas;
    }

    protected static byte[] convertLivePhotoData(String hashcode) {
        byte[] endData = new byte[47];
        byte[] hashBytes = hashcode.getBytes();
        int index = 0 + 1;
        endData[0] = 0;
        int index2 = index + 1;
        endData[index] = 0;
        int index3 = index2 + 1;
        endData[index2] = 0;
        endData[index3] = 47;
        for (int index4 = index3 + 1; index4 < 32 && index4 < hashBytes.length + 4; index4++) {
            endData[index4] = hashBytes[index4 - 4];
        }
        int index5 = 32 + 1;
        endData[32] = -1;
        int index6 = index5 + 1;
        endData[index5] = -1;
        int index7 = index6 + 1;
        endData[index6] = -1;
        int index8 = index7 + 1;
        endData[index7] = -1;
        int index9 = index8 + 1;
        endData[index8] = GsmAlphabet.GSM_EXTENDED_ESCAPE;
        int index10 = index9 + 1;
        endData[index9] = 42;
        int index11 = index10 + 1;
        endData[index10] = 57;
        int index12 = index11 + 1;
        endData[index11] = 72;
        int index13 = index12 + 1;
        endData[index12] = 87;
        int index14 = index13 + 1;
        endData[index13] = 102;
        int index15 = index14 + 1;
        endData[index14] = 117;
        int index16 = index15 + 1;
        endData[index15] = -124;
        int index17 = index16 + 1;
        endData[index16] = -109;
        int index18 = index17 + 1;
        endData[index17] = -94;
        int i = index18 + 1;
        endData[index18] = -77;
        return endData;
    }

    protected static byte[] convertJointData(boolean fullview, int orientation, int groupId, int bestMomentFlag) {
        byte[] endData = new byte[31];
        int index = 0 + 1;
        endData[0] = 0;
        int index2 = index + 1;
        endData[index] = 0;
        int index3 = index2 + 1;
        endData[index2] = 0;
        int index4 = index3 + 1;
        endData[index3] = (byte) bestMomentFlag;
        int index5 = index4 + 1;
        endData[index4] = 0;
        int index6 = index5 + 1;
        endData[index5] = 0;
        int index7 = index6 + 1;
        endData[index6] = 0;
        int index8 = index7 + 1;
        endData[index7] = 31;
        int index9 = index8 + 1;
        endData[index8] = 0;
        int index10 = index9 + 1;
        endData[index9] = 0;
        int index11 = index10 + 1;
        endData[index10] = 0;
        int index12 = index11 + 1;
        endData[index11] = (byte) (fullview ? (orientation + 90) / 90 : 0);
        int index13 = index12 + 1;
        endData[index12] = (byte) ((groupId >> 24) & 255);
        int index14 = index13 + 1;
        endData[index13] = (byte) ((groupId >> 16) & 255);
        int index15 = index14 + 1;
        endData[index14] = (byte) ((groupId >> 8) & 255);
        int index16 = index15 + 1;
        endData[index15] = (byte) (groupId & 255);
        int index17 = index16 + 1;
        endData[index16] = -1;
        int index18 = index17 + 1;
        endData[index17] = -1;
        int index19 = index18 + 1;
        endData[index18] = -1;
        int index20 = index19 + 1;
        endData[index19] = -1;
        int index21 = index20 + 1;
        endData[index20] = GsmAlphabet.GSM_EXTENDED_ESCAPE;
        int index22 = index21 + 1;
        endData[index21] = 42;
        int index23 = index22 + 1;
        endData[index22] = 57;
        int index24 = index23 + 1;
        endData[index23] = 72;
        int index25 = index24 + 1;
        endData[index24] = 87;
        int index26 = index25 + 1;
        endData[index25] = 102;
        int index27 = index26 + 1;
        endData[index26] = 117;
        int index28 = index27 + 1;
        endData[index27] = -124;
        int index29 = index28 + 1;
        endData[index28] = -109;
        int index30 = index29 + 1;
        endData[index29] = -94;
        int i = index30 + 1;
        endData[index30] = -79;
        return endData;
    }

    protected static int getCompatibleJointData(MEReader reader, Map<String, Object> map) throws IOException {
        long fileEnd = reader.size();
        reader.seek(fileEnd - 47);
        byte[] tmpBuff = reader.read(47);
        if ((tmpBuff[45] & 255) == 255 && (tmpBuff[46] & 255) == 217) {
            return -1;
        }
        if ((tmpBuff[36] & 255) == 27 && (tmpBuff[37] & 255) == 42 && (tmpBuff[38] & 255) == 57 && (tmpBuff[39] & 255) == 72 && (tmpBuff[40] & 255) == 87 && (tmpBuff[41] & 255) == 102 && (tmpBuff[42] & 255) == 117 && (tmpBuff[43] & 255) == 132 && (tmpBuff[44] & 255) == 147 && (tmpBuff[45] & 255) == 162) {
            if ((tmpBuff[46] & 255) == 177) {
                int group_id = ((tmpBuff[28] << AcquiredInfo.FIRST_FRAME_RECEIVED) & (-1)) + ((tmpBuff[29] << 16) & 16777215) + ((tmpBuff[30] << 8) & 65535) + (tmpBuff[31] & 255);
                int fullview = tmpBuff[27] & 255;
                int bestphoto = tmpBuff[19] & 255;
                map.put(MediaExtendInfoUtil.CAMERA_JOINT_CONTINUOUSHOOT, Integer.valueOf(group_id));
                map.put(MediaExtendInfoUtil.CAMERA_JOINT_FULLVIEW, Integer.valueOf(fullview));
                map.put(MediaExtendInfoUtil.CAMERA_JOINT_MOTIONCAPTURE, Integer.valueOf(bestphoto));
                return 31;
            }
            int fullview2 = tmpBuff[46];
            if ((fullview2 & 255) == 179) {
                byte[] hashBytes = new byte[28];
                for (int index = 0; index < 28; index++) {
                    hashBytes[index] = tmpBuff[index + 4];
                }
                String live_photo = new String(hashBytes);
                map.put(MediaExtendInfoUtil.CAMERA_JOINT_LIVEPHOTO, live_photo);
                return 47;
            }
            int index2 = tmpBuff[46];
            if ((index2 & 255) == 178) {
                int camera_refocus = ((tmpBuff[28] << AcquiredInfo.FIRST_FRAME_RECEIVED) & (-1)) + ((tmpBuff[29] << 16) & 16777215) + ((tmpBuff[30] << 8) & 65535) + (tmpBuff[31] & 255);
                map.put(MediaExtendInfoUtil.CAMERA_JOINT_REFOCUS, Integer.valueOf(camera_refocus));
                return -1;
            }
            return 0;
        }
        return 0;
    }

    protected static int getCompatibleJointDataLength(MEReader reader) throws IOException {
        ByteBuffer.allocate(47);
        long fileEnd = reader.size();
        reader.seek(fileEnd - 47);
        byte[] tmpBuff = reader.read(47);
        if ((tmpBuff[45] & 255) == 255 && (tmpBuff[46] & 255) == 217) {
            return -1;
        }
        if ((tmpBuff[36] & 255) == 27 && (tmpBuff[37] & 255) == 42 && (tmpBuff[38] & 255) == 57 && (tmpBuff[39] & 255) == 72 && (tmpBuff[40] & 255) == 87 && (tmpBuff[41] & 255) == 102 && (tmpBuff[42] & 255) == 117 && (tmpBuff[43] & 255) == 132 && (tmpBuff[44] & 255) == 147 && (tmpBuff[45] & 255) == 162) {
            if ((tmpBuff[46] & 255) == 177) {
                return 31;
            }
            if ((tmpBuff[46] & 255) == 179) {
                return 47;
            }
            if ((tmpBuff[46] & 255) == 178) {
                return 59;
            }
            return 0;
        }
        return 0;
    }

    protected static Object getExtendInfo(MEReader reader, String key) throws JSONException, IOException {
        Map<String, Object> map = getExtendInfos(reader);
        if (map != null && !map.isEmpty()) {
            return map.get(key);
        }
        return null;
    }

    protected static Map<String, Object> getExtendInfos(MEReader reader) throws JSONException, IOException {
        Map<String, Object> map = new HashMap<>();
        int offset = getCompatibleJointData(reader, map);
        if (offset == -1) {
            return map;
        }
        long fileEnd = reader.size();
        reader.seek((fileEnd - offset) - 15);
        byte[] tmpBuff = reader.read(15);
        int infoLen = ((tmpBuff[3] << 0) & 255) | ((tmpBuff[0] << AcquiredInfo.FIRST_FRAME_RECEIVED) & (-16777216)) | ((tmpBuff[1] << 16) & Spanned.SPAN_PRIORITY) | ((tmpBuff[2] << 8) & 65280);
        if (infoLen > 10240 && !IS_NOT_LIMIT) {
            Log.w(TAG, "size " + infoLen + " over 10240 is not allowed to read!");
            return map;
        }
        if (tmpBuff[4] == 99 && tmpBuff[5] == 97 && tmpBuff[6] == 109 && tmpBuff[7] == 101 && tmpBuff[8] == 114 && tmpBuff[9] == 97 && tmpBuff[10] == 108 && tmpBuff[11] == 98 && tmpBuff[12] == 117 && tmpBuff[13] == 109 && tmpBuff[14] == 33) {
            long pos = ((fileEnd - offset) - 15) - infoLen;
            reader.seek(pos);
            byte[] infoDatas = reader.read(infoLen);
            String infos = new String(infoDatas);
            JSONObject obj = new JSONObject(infos);
            Iterator<String> iter = obj.keys();
            while (iter.hasNext()) {
                String key = iter.next();
                map.put(key, obj.get(key));
            }
        }
        return map;
    }

    protected static int getExtendInfosLength(MEReader reader, boolean isForVideo) throws IOException {
        int offset = getCompatibleJointDataLength(reader);
        if (offset == -1) {
            return 0;
        }
        long fileEnd = reader.size();
        reader.seek((fileEnd - offset) - 15);
        byte[] tmpBuff = reader.read(15);
        if (tmpBuff[4] != 99 || tmpBuff[5] != 97 || tmpBuff[6] != 109 || tmpBuff[7] != 101 || tmpBuff[8] != 114 || tmpBuff[9] != 97 || tmpBuff[10] != 108 || tmpBuff[11] != 98 || tmpBuff[12] != 117 || tmpBuff[13] != 109 || tmpBuff[14] != 33) {
            return offset;
        }
        int infoLen = ((tmpBuff[2] << 8) & 65280) | ((tmpBuff[0] << AcquiredInfo.FIRST_FRAME_RECEIVED) & (-16777216)) | ((tmpBuff[1] << 16) & Spanned.SPAN_PRIORITY) | ((tmpBuff[3] << 0) & 255);
        if (infoLen > 10240 && !IS_NOT_LIMIT) {
            Log.w(TAG, "size " + infoLen + " over 10240 is not allowed to read!");
        }
        if (isForVideo) {
            reader.seek(((((fileEnd - offset) - 15) - infoLen) - 4) - 20);
            byte[] boxUuidAndUsertype = reader.read(20);
            if (!MediaExtendStream.checkCodeCheck(MediaExtendInfoForVideoBoxFormat.BOX_FORMAT_UUID, boxUuidAndUsertype, 0, "BOX format Check failure") || !MediaExtendStream.checkCodeCheck(MediaExtendInfoForVideoBoxFormat.VIVO_MP4BOXUUID_INFO, boxUuidAndUsertype, 4, "BOX format Check failure")) {
                Log.i(TAG, "box format uuid mismatch");
                return offset + 15 + infoLen + 4;
            }
            return offset + 15 + infoLen + 4 + 20 + 4;
        }
        return offset + 15 + infoLen + 4;
    }

    protected static int getExtendInfosLength(RandomAccessFile randomAccessFile, boolean isForVideo) throws IOException {
        MEReader reader = new MEReaderRAFile(randomAccessFile);
        return getExtendInfosLength(reader, isForVideo);
    }

    private static Object getStaticValue(String className, String methodName, Object... args) {
        try {
            return invokeStaticMethod(className, methodName, args);
        } catch (Exception e) {
            Log.e(TAG, "getStaticValue: className= " + className + ", methodName= " + methodName + ", e= " + e);
            return null;
        }
    }

    private static Object invokeStaticMethod(String className, String methodName, Object... args) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, InvocationTargetException {
        Class<?> ownerClass = Class.forName(className);
        Class<?>[] argsClass = new Class[args.length];
        int j = args.length;
        for (int i = 0; i < j; i++) {
            if (args[i] instanceof Integer) {
                argsClass[i] = Integer.TYPE;
            } else if (args[i] instanceof Long) {
                argsClass[i] = Long.TYPE;
            } else {
                argsClass[i] = args[i].getClass();
            }
        }
        Method method = ownerClass.getMethod(methodName, argsClass);
        method.setAccessible(true);
        return method.invoke(null, args);
    }
}
