package com.vivo.media.mediaextendinfo;

import android.util.Log;
import com.vivo.media.mediaextendinfo.MediaExtendInfoUtil;
import com.vivo.media.mediaextendinfo.MediaExtendStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class MediaExtendStreamForVideoBoxFormat extends MediaExtendStream {
    private static final String TAG = "_V_MediaExtendStreamForVBF";
    private static final byte[] BOX_FORMAT_UUID = "uuid".getBytes();
    private static final byte[] VIVO_MP4BOXUUID_STREAM = "vivoMediaEStream".getBytes();

    protected static boolean writeStreamAndExtendInfos(String filePath, Map<Integer, MediaExtendInfoUtil.MediaBuffer> streamMap, Map<String, Object> infosMap) throws IOException {
        Exception e;
        StringBuilder sb;
        int i;
        int firstChangeStream;
        int firstChangeStream2;
        boolean isExist;
        RandomAccessFile randomAccessFile = null;
        ArrayList<MediaExtendStream.StreamInfo> curStreamInfoList = new ArrayList<>();
        try {
            try {
                File file = new File(filePath);
                if (!file.exists()) {
                    Log.i(TAG, "<writeStreamAndExtendsInfos> file not exists!");
                    if (0 != 0) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception e2) {
                            Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e2);
                        }
                    }
                    return false;
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
                if (streamMap == null) {
                    MediaExtendInfoForVideoBoxFormat.appendExtendInfo(randomAccessFile2, infosMap);
                } else {
                    int mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength((MEReader) new MEReaderRAFile(randomAccessFile2), true);
                    ArrayList<MediaExtendStream.StreamInfo> picStreamInfoList = getStreamInfo(new MEReaderRAFile(randomAccessFile2), getStreamCount(new MEReaderRAFile(randomAccessFile2), mediaExtendInfoLength), mediaExtendInfoLength);
                    boolean needToFixToBoxFormat = picStreamInfoList.size() < 1 || needToFixFormat(randomAccessFile2, picStreamInfoList.get(0));
                    curStreamInfoList.addAll(picStreamInfoList);
                    int firstChangeStream3 = picStreamInfoList.size();
                    ArrayList<Integer> needReadStream = new ArrayList<>();
                    for (int i2 = 0; i2 < picStreamInfoList.size(); i2++) {
                        needReadStream.add(Integer.valueOf(picStreamInfoList.get(i2).getKey()));
                    }
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry : streamMap.entrySet()) {
                        boolean isExist2 = false;
                        for (int i3 = 0; i3 < picStreamInfoList.size(); i3++) {
                            if (entry.getKey().intValue() == picStreamInfoList.get(i3).getKey()) {
                                if (firstChangeStream3 > i3) {
                                    firstChangeStream3 = i3;
                                }
                                needReadStream.remove(entry.getKey());
                                curStreamInfoList.remove(picStreamInfoList.get(i3));
                                if (entry.getValue() != null) {
                                    int iIntValue = entry.getKey().intValue();
                                    firstChangeStream2 = firstChangeStream3;
                                    int firstChangeStream4 = entry.getValue().getType();
                                    isExist = true;
                                    curStreamInfoList.add(new MediaExtendStream.StreamInfo(iIntValue, firstChangeStream4, entry.getValue().getData().length));
                                } else {
                                    firstChangeStream2 = firstChangeStream3;
                                    isExist = true;
                                }
                                firstChangeStream3 = firstChangeStream2;
                                isExist2 = isExist;
                            }
                        }
                        if (isExist2 || entry.getValue() == null) {
                            firstChangeStream = firstChangeStream3;
                        } else {
                            firstChangeStream = firstChangeStream3;
                            curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                        }
                        firstChangeStream3 = firstChangeStream;
                    }
                    if (needToFixToBoxFormat) {
                        i = 0;
                    } else {
                        for (int i4 = firstChangeStream3; i4 <= picStreamInfoList.size() && i4 >= 0; i4--) {
                            if (i4 != picStreamInfoList.size()) {
                                needReadStream.remove(Integer.valueOf(picStreamInfoList.get(i4).getKey()));
                            }
                        }
                        i = firstChangeStream3;
                    }
                    int firstChangeStream5 = needReadStream.size();
                    int[] needRead = new int[firstChangeStream5];
                    for (int i5 = 0; i5 < needReadStream.size(); i5++) {
                        needRead[i5] = needReadStream.get(i5).intValue();
                    }
                    Map<Integer, MediaExtendInfoUtil.MediaBuffer> allNeedWriteStream = getSelectStreamData(new MEReaderRAFile(randomAccessFile2), needRead, true, Integer.valueOf(mediaExtendInfoLength), Integer.valueOf(picStreamInfoList.size()), picStreamInfoList);
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry2 : streamMap.entrySet()) {
                        if (allNeedWriteStream.containsKey(entry2.getKey()) || entry2.getValue() == null) {
                            Log.w(TAG, "<writeStreamAndExtendsInfos> allNeedWriteStream repeat");
                        } else {
                            allNeedWriteStream.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (i == picStreamInfoList.size() && picStreamInfoList.size() == curStreamInfoList.size()) {
                        Log.i(TAG, "<writeStreamAndExtendsInfos> no rewriting is required ");
                        try {
                            randomAccessFile2.close();
                            return true;
                        } catch (Exception e3) {
                            Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e3);
                            return true;
                        }
                    }
                    if (i == picStreamInfoList.size()) {
                        int cutOffset = i != 0 ? mediaExtendInfoLength + 2 + 11 + (picStreamInfoList.size() * 19) : mediaExtendInfoLength;
                        randomAccessFile2.setLength(randomAccessFile2.length() - cutOffset);
                    } else {
                        randomAccessFile2.setLength(randomAccessFile2.length() - picStreamInfoList.get(i).getTailOffset());
                    }
                    randomAccessFile2.seek(randomAccessFile2.length());
                    if (needToFixToBoxFormat) {
                        int mediaExtendStreamDataLength = 0 + BOX_FORMAT_UUID.length + VIVO_MP4BOXUUID_STREAM.length + 4;
                        Iterator<MediaExtendStream.StreamInfo> it = curStreamInfoList.iterator();
                        while (it.hasNext()) {
                            MediaExtendStream.StreamInfo streamInfo = it.next();
                            mediaExtendStreamDataLength = mediaExtendStreamDataLength + 10 + streamInfo.getStreamSize();
                        }
                        int mediaExtendStreamDataLength2 = mediaExtendStreamDataLength + (curStreamInfoList.size() * 19) + 2 + 11;
                        byte[] boxSizeData = {(byte) (((-16777216) & mediaExtendStreamDataLength2) >> 24), (byte) ((16711680 & mediaExtendStreamDataLength2) >> 16), (byte) ((65280 & mediaExtendStreamDataLength2) >> 8), (byte) (mediaExtendStreamDataLength2 & 255)};
                        randomAccessFile2.write(boxSizeData);
                        randomAccessFile2.write(BOX_FORMAT_UUID);
                        randomAccessFile2.write(VIVO_MP4BOXUUID_STREAM);
                    }
                    appendStreamData(randomAccessFile2, allNeedWriteStream, curStreamInfoList);
                    MediaExtendInfoForVideoBoxFormat.appendExtendInfo(randomAccessFile2, infosMap);
                }
                try {
                    randomAccessFile2.close();
                    return true;
                } catch (Exception e4) {
                    e = e4;
                    sb = new StringBuilder();
                    Log.e(TAG, sb.append("<writeStreamAndExtendsInfos> close stream error ").append(e).toString());
                    return true;
                }
            } catch (FileNotFoundException e5) {
                throw e5;
            } catch (Exception e6) {
                Log.e(TAG, "<writeStreamAndExtendsInfos> operation error " + e6);
                if (0 == 0) {
                    return true;
                }
                try {
                    randomAccessFile.close();
                    return true;
                } catch (Exception e7) {
                    e = e7;
                    sb = new StringBuilder();
                    Log.e(TAG, sb.append("<writeStreamAndExtendsInfos> close stream error ").append(e).toString());
                    return true;
                }
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                randomAccessFile.close();
                throw th;
            } catch (Exception e8) {
                Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e8);
                throw th;
            }
        }
    }

    protected static boolean writeStreamAndExtendInfos(String filePath, Map<Integer, MediaExtendInfoUtil.MediaBuffer> streamMap) throws IOException {
        int i;
        int firstChangeStream;
        int firstChangeStream2;
        boolean isExist;
        RandomAccessFile randomAccessFile = null;
        ArrayList<MediaExtendStream.StreamInfo> curStreamInfoList = new ArrayList<>();
        try {
            try {
                File file = new File(filePath);
                if (!file.exists()) {
                    Log.i(TAG, "<writeStreamAndExtendsInfos> file not exists!");
                    if (0 != 0) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception e) {
                            Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e);
                        }
                    }
                    return false;
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
                Map<String, Object> curInfosMap = MediaExtendInfo.getExtendInfos(new MEReaderRAFile(randomAccessFile2));
                int mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength((MEReader) new MEReaderRAFile(randomAccessFile2), true);
                ArrayList<MediaExtendStream.StreamInfo> picStreamInfoList = getStreamInfo(new MEReaderRAFile(randomAccessFile2), getStreamCount(new MEReaderRAFile(randomAccessFile2), mediaExtendInfoLength), mediaExtendInfoLength);
                boolean needToFixToBoxFormat = picStreamInfoList.size() < 1 || needToFixFormat(randomAccessFile2, picStreamInfoList.get(0));
                curStreamInfoList.addAll(picStreamInfoList);
                int firstChangeStream3 = picStreamInfoList.size();
                ArrayList<Integer> needReadStream = new ArrayList<>();
                for (int i2 = 0; i2 < picStreamInfoList.size(); i2++) {
                    needReadStream.add(Integer.valueOf(picStreamInfoList.get(i2).getKey()));
                }
                for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry : streamMap.entrySet()) {
                    boolean isExist2 = false;
                    for (int i3 = 0; i3 < picStreamInfoList.size(); i3++) {
                        if (entry.getKey().intValue() == picStreamInfoList.get(i3).getKey()) {
                            if (firstChangeStream3 > i3) {
                                firstChangeStream3 = i3;
                            }
                            needReadStream.remove(entry.getKey());
                            curStreamInfoList.remove(picStreamInfoList.get(i3));
                            if (entry.getValue() != null) {
                                int iIntValue = entry.getKey().intValue();
                                firstChangeStream2 = firstChangeStream3;
                                int firstChangeStream4 = entry.getValue().getType();
                                isExist = true;
                                curStreamInfoList.add(new MediaExtendStream.StreamInfo(iIntValue, firstChangeStream4, entry.getValue().getData().length));
                            } else {
                                firstChangeStream2 = firstChangeStream3;
                                isExist = true;
                            }
                            firstChangeStream3 = firstChangeStream2;
                            isExist2 = isExist;
                        }
                    }
                    if (isExist2 || entry.getValue() == null) {
                        firstChangeStream = firstChangeStream3;
                    } else {
                        firstChangeStream = firstChangeStream3;
                        curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                    }
                    firstChangeStream3 = firstChangeStream;
                }
                if (needToFixToBoxFormat) {
                    i = 0;
                } else {
                    for (int i4 = firstChangeStream3; i4 <= picStreamInfoList.size() && i4 >= 0; i4--) {
                        if (i4 != picStreamInfoList.size()) {
                            needReadStream.remove(Integer.valueOf(picStreamInfoList.get(i4).getKey()));
                        }
                    }
                    i = firstChangeStream3;
                }
                int firstChangeStream5 = needReadStream.size();
                int[] needRead = new int[firstChangeStream5];
                for (int i5 = 0; i5 < needReadStream.size(); i5++) {
                    needRead[i5] = needReadStream.get(i5).intValue();
                }
                Map<Integer, MediaExtendInfoUtil.MediaBuffer> allNeedWriteStream = getSelectStreamData(new MEReaderRAFile(randomAccessFile2), needRead, true, Integer.valueOf(mediaExtendInfoLength), Integer.valueOf(picStreamInfoList.size()), picStreamInfoList);
                for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry2 : streamMap.entrySet()) {
                    if (allNeedWriteStream.containsKey(entry2.getKey()) || entry2.getValue() == null) {
                        Log.w(TAG, "<writeStreamAndExtendsInfos> allNeedWriteStream repeat");
                    } else {
                        allNeedWriteStream.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (i == picStreamInfoList.size() && picStreamInfoList.size() == curStreamInfoList.size()) {
                    Log.i(TAG, "<writeStreamAndExtendsInfos> no rewriting is required ");
                    try {
                        randomAccessFile2.close();
                        return true;
                    } catch (Exception e2) {
                        Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e2);
                        return true;
                    }
                }
                if (i == picStreamInfoList.size()) {
                    int cutOffset = i != 0 ? mediaExtendInfoLength + 2 + 11 + (picStreamInfoList.size() * 19) : mediaExtendInfoLength;
                    randomAccessFile2.setLength(randomAccessFile2.length() - cutOffset);
                } else {
                    randomAccessFile2.setLength(randomAccessFile2.length() - picStreamInfoList.get(i).getTailOffset());
                }
                randomAccessFile2.seek(randomAccessFile2.length());
                if (needToFixToBoxFormat) {
                    int mediaExtendStreamDataLength = 0 + BOX_FORMAT_UUID.length + VIVO_MP4BOXUUID_STREAM.length + 4;
                    Iterator<MediaExtendStream.StreamInfo> it = curStreamInfoList.iterator();
                    while (it.hasNext()) {
                        MediaExtendStream.StreamInfo streamInfo = it.next();
                        mediaExtendStreamDataLength = mediaExtendStreamDataLength + 10 + streamInfo.getStreamSize();
                    }
                    int mediaExtendStreamDataLength2 = mediaExtendStreamDataLength + (curStreamInfoList.size() * 19) + 2 + 11;
                    byte[] boxSizeData = {(byte) (((-16777216) & mediaExtendStreamDataLength2) >> 24), (byte) ((16711680 & mediaExtendStreamDataLength2) >> 16), (byte) ((65280 & mediaExtendStreamDataLength2) >> 8), (byte) (mediaExtendStreamDataLength2 & 255)};
                    randomAccessFile2.write(boxSizeData);
                    randomAccessFile2.write(BOX_FORMAT_UUID);
                    randomAccessFile2.write(VIVO_MP4BOXUUID_STREAM);
                }
                appendStreamData(randomAccessFile2, allNeedWriteStream, curStreamInfoList);
                MediaExtendInfoForVideoBoxFormat.appendExtendInfo(randomAccessFile2, curInfosMap);
                try {
                    randomAccessFile2.close();
                    return true;
                } catch (Exception e3) {
                    Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e3);
                    return true;
                }
            } catch (FileNotFoundException e4) {
                throw e4;
            } catch (Exception e5) {
                Log.e(TAG, "<writeStreamAndExtendsInfos> operation error " + e5);
                if (0 == 0) {
                    return true;
                }
                try {
                    randomAccessFile.close();
                    return true;
                } catch (Exception e6) {
                    Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e6);
                    return true;
                }
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                randomAccessFile.close();
                throw th;
            } catch (Exception e7) {
                Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e7);
                throw th;
            }
        }
    }

    protected static int getMediaExtendLength(MEReader reader) {
        int mediaExtendLength = 0;
        try {
            int mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength(reader, true);
            int streamCount = getStreamCount(reader, mediaExtendInfoLength);
            if (streamCount == 0) {
                return mediaExtendInfoLength;
            }
            ArrayList<MediaExtendStream.StreamInfo> picStreamInfoList = getStreamInfo(reader, streamCount, mediaExtendInfoLength);
            if (picStreamInfoList.size() != streamCount) {
                Log.e(TAG, "<getMediaExtendLength> streamCount is not equal to streamInfo size");
                return mediaExtendInfoLength;
            }
            int mediaExtendLength2 = mediaExtendInfoLength + 11 + 2 + (streamCount * 19);
            for (int i = 0; i < picStreamInfoList.size(); i++) {
                try {
                    mediaExtendLength2 += picStreamInfoList.get(i).getStreamSize() + 10;
                } catch (Exception e) {
                    e = e;
                    mediaExtendLength = mediaExtendLength2;
                    Log.e(TAG, "<getMediaExtendLength> " + e);
                    return mediaExtendLength;
                }
            }
            reader.seek(((reader.size() - BOX_FORMAT_UUID.length) - VIVO_MP4BOXUUID_STREAM.length) - mediaExtendLength2);
            byte[] boxUuidData = reader.read(BOX_FORMAT_UUID.length + VIVO_MP4BOXUUID_STREAM.length);
            if (checkCodeCheck(BOX_FORMAT_UUID, boxUuidData, 0, "BOX format Check failure") && checkCodeCheck(VIVO_MP4BOXUUID_STREAM, boxUuidData, 4, "BOX format Check failure")) {
                return mediaExtendLength2 + BOX_FORMAT_UUID.length + VIVO_MP4BOXUUID_STREAM.length + 4;
            }
            return mediaExtendLength2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static boolean needToFixFormat(RandomAccessFile randomAccessFile, MediaExtendStream.StreamInfo firstStreamInfo) throws JSONException, IOException {
        Object mediaExtendVersionObject = MediaExtendInfo.getExtendInfo(new MEReaderRAFile(randomAccessFile), MediaExtendInfoUtil.VERSION);
        int mediaExtendVersion = mediaExtendVersionObject == null ? 0 : ((Integer) mediaExtendVersionObject).intValue();
        boolean needToFixToBoxFormat = mediaExtendVersion < MediaExtendInfoUtil.VERSIONCODE_SUPPORT_VIDEO_BOX_FORMAT;
        if (!needToFixToBoxFormat) {
            randomAccessFile.seek(((randomAccessFile.length() - firstStreamInfo.getTailOffset()) - BOX_FORMAT_UUID.length) - VIVO_MP4BOXUUID_STREAM.length);
            byte[] boxFormatData = new byte[BOX_FORMAT_UUID.length + VIVO_MP4BOXUUID_STREAM.length];
            randomAccessFile.read(boxFormatData);
            return (checkCodeCheck(BOX_FORMAT_UUID, boxFormatData, 0, "BOX format Check failure") && checkCodeCheck(VIVO_MP4BOXUUID_STREAM, boxFormatData, 4, "BOX format Check failure")) ? false : true;
        }
        return needToFixToBoxFormat;
    }

    protected static void testImage(String filePath) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(filePath, "r");
            byte[] test = new byte[100];
            randomAccessFile.seek(randomAccessFile.length() - MediaExtendInfo.getExtendInfosLength(randomAccessFile, true));
            randomAccessFile.read(test);
            String out = "out: ";
            for (int i = 0; i < 100; i++) {
                out = out + ((char) test[i]) + " ";
            }
            byte[] bArr = new byte[MediaExtendInfo.getExtendInfosLength(randomAccessFile, true)];
            Log.d(TAG, out);
        } catch (Exception e) {
            Log.e(TAG, "<testImage> " + e);
        }
    }
}
