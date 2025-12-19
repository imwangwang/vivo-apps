package com.vivo.media.mediaextendinfo;

import android.hardware.biometrics.face.AcquiredInfo;
import android.media.MediaMetrics;
import android.text.Spanned;
import android.util.Log;
import com.vivo.media.mediaextendinfo.MediaExtendInfoUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes5.dex */
public class MediaExtendStream {
    protected static final int CHECK_CODE_COUNT_LENGTH = 11;
    protected static final int CHECK_CODE_DATA_LENGTH = 10;
    protected static final int CHECK_CODE_INFO_LENGTH = 10;
    protected static final String CHECK_MESSAGE_BOX_FORMAT = "BOX format Check failure";
    protected static final String CHECK_MESSAGE_COUNT = "CHECK_CODE_COUNT Check failure";
    protected static final String CHECK_MESSAGE_DATA = "CHECK_CODE_DATA Check failure";
    protected static final String CHECK_MESSAGE_INFO = "CHECK_CODE_INFO Check failure";
    protected static final int STREAM_COUNT_LENGTH = 2;
    protected static final int STREAM_INFO_LENGTH = 9;
    protected static final int STREAM_LIMIT_SIZE = 16777216;
    private static final String TAG = "_V_MediaExtendStream";
    protected static final byte[] CHECK_CODE_DATA = "streamdata".getBytes();
    protected static final byte[] CHECK_CODE_INFO = "streaminfo".getBytes();
    protected static final byte[] CHECK_CODE_COUNT = "streamcount".getBytes();
    protected static boolean IS_NOT_LIMIT = MediaMetrics.Value.YES.equals((String) getStaticValue("android.os.SystemProperties", "get", "debug.camera.extendinfo", MediaMetrics.Value.NO));

    protected static Map<Integer, MediaExtendInfoUtil.MediaBuffer> getSelectStreamData(MEReader reader, int[] streamKeys, boolean isForVideo, Integer extendInfoLength, Integer streamCount, ArrayList<StreamInfo> streamInfoList) throws IndexOutOfBoundsException, IOException {
        Integer streamCount2;
        ArrayList<StreamInfo> streamInfoList2;
        MEReader mEReader = reader;
        HashMap<Integer, MediaExtendInfoUtil.MediaBuffer> stream = new HashMap<>();
        if (streamKeys == null || streamKeys.length < 1) {
            return stream;
        }
        Integer extendInfoLength2 = extendInfoLength == null ? Integer.valueOf(MediaExtendInfo.getExtendInfosLength(mEReader, isForVideo)) : extendInfoLength;
        if (streamCount != null) {
            streamCount2 = streamCount;
        } else {
            streamCount2 = Integer.valueOf(getStreamCount(mEReader, extendInfoLength2.intValue()));
        }
        if (streamCount2.intValue() == 0) {
            Log.d(TAG, "<getSelectStreamData> extend stream count is 0");
            return stream;
        }
        if (streamInfoList != null) {
            streamInfoList2 = streamInfoList;
        } else {
            streamInfoList2 = getStreamInfo(mEReader, streamCount2.intValue(), extendInfoLength2.intValue());
        }
        ArrayList<StreamInfo> needReadStreamInfoList = new ArrayList<>();
        Iterator<StreamInfo> it = streamInfoList2.iterator();
        while (it.hasNext()) {
            StreamInfo streamInfo = it.next();
            for (int i = 0; i < streamKeys.length; i++) {
                if (streamInfo.getKey() == streamKeys[i]) {
                    needReadStreamInfoList.add(streamInfo);
                    Log.d(TAG, "<getSelectStreamData> will read " + Integer.toHexString(streamKeys[i]));
                }
            }
        }
        if (needReadStreamInfoList.size() <= 0) {
            return stream;
        }
        long start = System.currentTimeMillis();
        int i2 = 0;
        while (i2 < needReadStreamInfoList.size()) {
            StreamInfo streamInfo2 = needReadStreamInfoList.get(i2);
            Integer extendInfoLength3 = extendInfoLength2;
            mEReader.seek(reader.size() - streamInfo2.getTailOffset());
            byte[] streamDataCheckCode = mEReader.read(10);
            int streamDataLength = streamInfo2.getStreamSize();
            if (checkCodeCheck(CHECK_CODE_DATA, streamDataCheckCode, 0, CHECK_MESSAGE_DATA) && (streamDataLength <= 16777216 || IS_NOT_LIMIT)) {
                byte[] streamData = mEReader.read(streamDataLength);
                stream.put(Integer.valueOf(streamInfo2.getKey()), new MediaExtendInfoUtil.MediaBuffer(streamInfo2.getStreamType(), streamData));
            } else if (streamDataLength > 16777216 && !IS_NOT_LIMIT) {
                Log.w(TAG, "size " + streamDataLength + " over 16777216 is not allowed to read!");
            } else {
                Log.w(TAG, "<getSelectStreamData> stream data check code mismatch;" + streamInfo2.toString());
            }
            i2++;
            mEReader = reader;
            extendInfoLength2 = extendInfoLength3;
        }
        long end = System.currentTimeMillis();
        Log.i(TAG, "<getSelectStreamData> read stream data time consuming " + (end - start));
        return stream;
    }

    protected static Map<Integer, MediaExtendInfoUtil.MediaBuffer> getAllStreamData(MEReader reader, boolean isForVideo) throws IndexOutOfBoundsException, IOException {
        int i;
        int streamCount;
        int allStreamDataLength;
        ArrayList<StreamInfo> streamInfoList;
        HashMap<Integer, MediaExtendInfoUtil.MediaBuffer> stream = new HashMap<>();
        int extendInfoLength = MediaExtendInfoForPic.getExtendInfosLength(reader, isForVideo);
        int streamCount2 = getStreamCount(reader, extendInfoLength);
        if (streamCount2 == 0) {
            Log.d(TAG, "<getAllStreamData> extend stream count is 0");
            return stream;
        }
        ArrayList<StreamInfo> streamInfoList2 = getStreamInfo(reader, streamCount2, extendInfoLength);
        int allStreamDataLength2 = 0;
        Iterator<StreamInfo> it = streamInfoList2.iterator();
        while (true) {
            i = 10;
            if (!it.hasNext()) {
                break;
            }
            allStreamDataLength2 = it.next().getStreamSize() + allStreamDataLength2 + 10;
        }
        int offset = extendInfoLength + 11 + 2 + (streamCount2 * 19);
        long start = System.currentTimeMillis();
        reader.seek((reader.size() - offset) - allStreamDataLength2);
        int i2 = 0;
        while (i2 < streamCount2) {
            StreamInfo streamInfo = streamInfoList2.get(i2);
            Log.d(TAG, "<getAllStreamData> read " + Integer.toHexString(streamInfo.getKey()));
            byte[] streamDataCheckCode = reader.read(i);
            int streamDataLength = streamInfo.getStreamSize();
            int extendInfoLength2 = extendInfoLength;
            if (!checkCodeCheck(CHECK_CODE_DATA, streamDataCheckCode, 0, CHECK_MESSAGE_DATA)) {
                streamCount = streamCount2;
            } else if (streamDataLength <= 16777216 || IS_NOT_LIMIT) {
                byte[] streamData = reader.read(streamDataLength);
                streamCount = streamCount2;
                stream.put(Integer.valueOf(streamInfo.getKey()), new MediaExtendInfoUtil.MediaBuffer(streamInfo.getStreamType(), streamData));
                streamInfoList = streamInfoList2;
                allStreamDataLength = allStreamDataLength2;
                i2++;
                streamInfoList2 = streamInfoList;
                extendInfoLength = extendInfoLength2;
                streamCount2 = streamCount;
                allStreamDataLength2 = allStreamDataLength;
                i = 10;
            } else {
                streamCount = streamCount2;
            }
            if (streamDataLength > 16777216 && !IS_NOT_LIMIT) {
                Log.w(TAG, "size " + streamDataLength + " over 16777216 is not allowed to read!");
            } else {
                Log.w(TAG, "<getAllStreamData> stream data check code mismatch;" + streamInfo.toString());
            }
            streamInfoList = streamInfoList2;
            allStreamDataLength = allStreamDataLength2;
            reader.seek(reader.size() - streamInfoList2.get(i2 + 1).getTailOffset());
            i2++;
            streamInfoList2 = streamInfoList;
            extendInfoLength = extendInfoLength2;
            streamCount2 = streamCount;
            allStreamDataLength2 = allStreamDataLength;
            i = 10;
        }
        long end = System.currentTimeMillis();
        Log.i(TAG, "<getAllStreamData> read stream data time consuming " + (end - start));
        return stream;
    }

    protected static ArrayList<StreamInfo> getStreamInfo(MEReader reader, int streamCount, int extendInfoLength) throws IOException {
        ArrayList<StreamInfo> streamInfoList = new ArrayList<>();
        if (streamCount == 0) {
            Log.i(TAG, "<getStreamInfo> stream count is 0, return empty stream info");
            return streamInfoList;
        }
        int allStreamInfoLength = streamCount * 19;
        reader.seek((((reader.size() - extendInfoLength) - 11) - 2) - allStreamInfoLength);
        byte[] allStreamInfoBuff = reader.read(allStreamInfoLength);
        for (int i = 0; i < streamCount; i++) {
            if (checkCodeCheck(CHECK_CODE_INFO, allStreamInfoBuff, 19 * i, CHECK_MESSAGE_INFO)) {
                int startPosition = (19 * i) + 10;
                int key = ((allStreamInfoBuff[startPosition] << AcquiredInfo.FIRST_FRAME_RECEIVED) & (-16777216)) | ((allStreamInfoBuff[startPosition + 1] << 16) & Spanned.SPAN_PRIORITY) | ((allStreamInfoBuff[startPosition + 2] << 8) & 65280) | (allStreamInfoBuff[startPosition + 3] & 255);
                int type = allStreamInfoBuff[startPosition + 4] & 255;
                int size = ((-16777216) & (allStreamInfoBuff[startPosition + 5] << AcquiredInfo.FIRST_FRAME_RECEIVED)) | (16711680 & (allStreamInfoBuff[startPosition + 6] << 16)) | ((allStreamInfoBuff[startPosition + 7] << 8) & 65280) | (allStreamInfoBuff[startPosition + 8] & 255);
                StreamInfo streamInfo = new StreamInfo(key, type, size);
                streamInfoList.add(streamInfo);
            }
        }
        calculateStreamOffset(streamInfoList, extendInfoLength);
        return streamInfoList;
    }

    protected static int getStreamCount(MEReader reader, int extendInfoLength) throws IOException {
        reader.seek(((reader.size() - extendInfoLength) - 11) - 2);
        byte[] streamCountBuff = reader.read(13);
        if (!checkCodeCheck(CHECK_CODE_COUNT, streamCountBuff, 0, CHECK_MESSAGE_COUNT)) {
            Log.i(TAG, "stream_count check code mismatch ");
            return 0;
        }
        int streamCount = ((streamCountBuff[11] << 8) & 65280) | (streamCountBuff[12] & 255);
        return streamCount;
    }

    protected static boolean appendStreamData(RandomAccessFile randomAccessFile, Map<Integer, MediaExtendInfoUtil.MediaBuffer> map, ArrayList<StreamInfo> outPicStreamInfoList) throws IOException {
        if (map == null || outPicStreamInfoList.size() <= 0) {
            Log.i(TAG, "<appendStreamData> append 0 stream");
            return true;
        }
        ArrayList<byte[]> dataList = convertExtendedData(map, outPicStreamInfoList);
        if (dataList.size() > 0) {
            for (int i = 0; i < dataList.size(); i++) {
                if (dataList.get(i).length > 16777216 && !IS_NOT_LIMIT) {
                    Log.w(TAG, "size " + dataList.get(i).length + " over 16777216 is not allowed to append!");
                } else {
                    Log.d(TAG, "<appendStreamData> data length " + dataList.get(i).length);
                    randomAccessFile.write(dataList.get(i));
                }
            }
            Log.i(TAG, "<appendStreamData> append " + map.size() + " stream");
            return true;
        }
        Log.i(TAG, "<appendStreamData> append stream false");
        return false;
    }

    protected static boolean checkStreamDataExist(MEReader reader, int streamKey, boolean isForVideo) throws IOException {
        int mediaExtendInfoLength;
        int streamCount;
        ArrayList<StreamInfo> streamInfoList = new ArrayList<>();
        try {
            mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength(reader, isForVideo);
            streamCount = getStreamCount(reader, mediaExtendInfoLength);
        } catch (Exception e) {
            Log.e(TAG, "<checkStreamDataExist> get stream data error " + e);
        }
        if (streamCount == 0) {
            return false;
        }
        streamInfoList = getStreamInfo(reader, streamCount, mediaExtendInfoLength);
        if (streamInfoList == null || streamInfoList.size() <= 0) {
            return false;
        }
        Iterator<StreamInfo> it = streamInfoList.iterator();
        while (it.hasNext()) {
            StreamInfo streamInfo = it.next();
            if (streamKey == streamInfo.getKey()) {
                return true;
            }
        }
        return false;
    }

    protected static boolean checkStreamDataExist(MEReader reader, ArrayList<Integer> streamKeys, boolean isForVideo) throws IOException {
        int mediaExtendInfoLength;
        int streamCount;
        if (streamKeys.size() <= 0) {
            Log.i(TAG, "<checkStreamDataExist> streamKey list is null");
            return false;
        }
        ArrayList<StreamInfo> streamInfoList = new ArrayList<>();
        try {
            mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength(reader, isForVideo);
            streamCount = getStreamCount(reader, mediaExtendInfoLength);
        } catch (Exception e) {
            Log.e(TAG, "<checkStreamDataExist> get stream data error " + e);
        }
        if (streamCount == 0) {
            return false;
        }
        streamInfoList = getStreamInfo(reader, streamCount, mediaExtendInfoLength);
        if (streamInfoList == null || streamInfoList.size() <= 0) {
            return false;
        }
        Iterator<Integer> it = streamKeys.iterator();
        while (it.hasNext()) {
            Integer streamKey = it.next();
            boolean exist = false;
            Iterator<StreamInfo> it2 = streamInfoList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                StreamInfo streamInfo = it2.next();
                if (streamKey.intValue() == streamInfo.getKey()) {
                    exist = true;
                    break;
                }
            }
            if (!exist) {
                return false;
            }
        }
        return true;
    }

    protected static ArrayList<byte[]> convertExtendedData(Map<Integer, MediaExtendInfoUtil.MediaBuffer> map, ArrayList<StreamInfo> streamInfoList) {
        int streamCount = streamInfoList.size();
        ArrayList<byte[]> dataList = new ArrayList<>();
        for (int i = 0; i < streamInfoList.size(); i++) {
            MediaExtendInfoUtil.MediaBuffer mediaBuffer = map.get(Integer.valueOf(streamInfoList.get(i).getKey()));
            if (mediaBuffer != null) {
                dataList.add(CHECK_CODE_DATA);
                dataList.add(mediaBuffer.getData());
            }
        }
        for (int i2 = 0; i2 < streamCount; i2++) {
            try {
                StreamInfo streamInfo = streamInfoList.get(i2);
                byte[] extendStreamInfo = {CHECK_CODE_INFO[0], CHECK_CODE_INFO[1], CHECK_CODE_INFO[2], CHECK_CODE_INFO[3], CHECK_CODE_INFO[4], CHECK_CODE_INFO[5], CHECK_CODE_INFO[6], CHECK_CODE_INFO[7], CHECK_CODE_INFO[8], CHECK_CODE_INFO[9], (byte) ((streamInfo.getKey() & (-16777216)) >> 24), (byte) ((streamInfo.getKey() & Spanned.SPAN_PRIORITY) >> 16), (byte) ((streamInfo.getKey() & 65280) >> 8), (byte) (streamInfo.getKey() & 255), (byte) (streamInfo.getStreamType() & 255), (byte) ((streamInfo.getStreamSize() & (-16777216)) >> 24), (byte) ((streamInfo.getStreamSize() & Spanned.SPAN_PRIORITY) >> 16), (byte) ((streamInfo.getStreamSize() & 65280) >> 8), (byte) (streamInfo.getStreamSize() & 255)};
                dataList.add(extendStreamInfo);
            } catch (IndexOutOfBoundsException e) {
                Log.e(TAG, "<convertExtendedData> IndexOutOfBounds " + e);
            }
        }
        byte[] extendStreamCount = {CHECK_CODE_COUNT[0], CHECK_CODE_COUNT[1], CHECK_CODE_COUNT[2], CHECK_CODE_COUNT[3], CHECK_CODE_COUNT[4], CHECK_CODE_COUNT[5], CHECK_CODE_COUNT[6], CHECK_CODE_COUNT[7], CHECK_CODE_COUNT[8], CHECK_CODE_COUNT[9], CHECK_CODE_COUNT[10], (byte) ((streamCount & 65280) >> 8), (byte) (streamCount & 255)};
        dataList.add(extendStreamCount);
        return dataList;
    }

    protected static void calculateStreamOffset(ArrayList<StreamInfo> streamInfoList, int mediaExtendInfoLength) {
        int count = streamInfoList.size();
        int currentOffset = mediaExtendInfoLength + 11 + 2 + (count * 19);
        for (int i = streamInfoList.size() - 1; i >= 0; i--) {
            StreamInfo streamInfo = streamInfoList.get(i);
            currentOffset = streamInfo.getStreamSize() + currentOffset + 10;
            streamInfo.setTailOffset(currentOffset);
            Log.d(TAG, "<calculateStreamOffset> getStreamInfo " + streamInfo.toString() + " mediaExtendInfoLength " + mediaExtendInfoLength);
        }
    }

    protected static boolean checkCodeCheck(byte[] checkCode, byte[] buff, int start, String checkMessage) {
        for (int i = 0; i < checkCode.length; i++) {
            try {
                if (checkCode[i] != buff[start + i]) {
                    String temp = "";
                    for (int j = 0; j < buff.length && j < 100; j++) {
                        temp = temp + ((char) buff[j]);
                    }
                    Log.d(TAG, "<checkCodeCheck> error" + buff.length + " " + temp + " " + checkMessage);
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                Log.e(TAG, "<checkCodeCheck> IndexOutOfBounds " + e);
                return false;
            }
        }
        return true;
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

    protected static class StreamInfo {
        private int mKey;
        private int mStreamSize;
        private int mStreamType;
        private int mTailOffset = -1;

        public StreamInfo(int key, int streamType, int streamSize) {
            this.mKey = key;
            this.mStreamType = streamType;
            this.mStreamSize = streamSize;
        }

        public int getKey() {
            return this.mKey;
        }

        public int getStreamSize() {
            return this.mStreamSize;
        }

        public int getStreamType() {
            return this.mStreamType;
        }

        public int getTailOffset() {
            if (this.mTailOffset < 0) {
                Log.w(MediaExtendStream.TAG, "tailOffset is not correct " + toString());
                return 0;
            }
            return this.mTailOffset;
        }

        public void setTailOffset(int tailOffset) {
            if (this.mTailOffset != -1) {
                Log.w(MediaExtendStream.TAG, "streamInfo secondary changes");
            }
            this.mTailOffset = tailOffset;
        }

        public String toString() {
            String streamInfo = "Key:" + this.mKey + " Type:" + this.mStreamType + " Size:" + this.mStreamSize + " tailOffset:" + this.mTailOffset;
            return super.toString() + streamInfo;
        }
    }
}
