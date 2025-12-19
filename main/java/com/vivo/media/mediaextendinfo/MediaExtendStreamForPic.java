package com.vivo.media.mediaextendinfo;

import android.util.Log;
import com.vivo.media.mediaextendinfo.MediaExtendInfoUtil;
import com.vivo.media.mediaextendinfo.MediaExtendStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes5.dex */
public class MediaExtendStreamForPic extends MediaExtendStream {
    private static final String TAG = "_V_MediaExtendStreamForPic";

    protected static boolean writeStreamAndExtendInfos(String filePath, Map<Integer, MediaExtendInfoUtil.MediaBuffer> streamMap, Map<String, Object> infosMap) throws IOException {
        Exception e;
        StringBuilder sb;
        File file;
        boolean isExist;
        RandomAccessFile randomAccessFile = null;
        ArrayList<MediaExtendStream.StreamInfo> curStreamInfoList = new ArrayList<>();
        try {
            try {
                File file2 = new File(filePath);
                if (!file2.exists()) {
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
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rwd");
                if (streamMap == null) {
                    MediaExtendInfoForPic.appendExtendInfo(randomAccessFile2, infosMap);
                } else {
                    int mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength(randomAccessFile2, false);
                    ArrayList<MediaExtendStream.StreamInfo> picStreamInfoList = getStreamInfo(new MEReaderRAFile(randomAccessFile2), getStreamCount(new MEReaderRAFile(randomAccessFile2), mediaExtendInfoLength), mediaExtendInfoLength);
                    curStreamInfoList.addAll(picStreamInfoList);
                    int firstChangeStream = picStreamInfoList.size();
                    ArrayList<Integer> needReadStream = new ArrayList<>();
                    for (int i = 0; i < picStreamInfoList.size(); i++) {
                        needReadStream.add(Integer.valueOf(picStreamInfoList.get(i).getKey()));
                    }
                    int firstChangeStream2 = firstChangeStream;
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry : streamMap.entrySet()) {
                        boolean isExist2 = false;
                        int i2 = 0;
                        while (i2 < picStreamInfoList.size()) {
                            if (entry.getKey().intValue() == picStreamInfoList.get(i2).getKey()) {
                                if (firstChangeStream2 > i2) {
                                    firstChangeStream2 = i2;
                                }
                                needReadStream.remove(entry.getKey());
                                curStreamInfoList.remove(picStreamInfoList.get(i2));
                                if (entry.getValue() != null) {
                                    isExist = true;
                                    file = file2;
                                    curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                                } else {
                                    isExist = true;
                                    file = file2;
                                }
                                isExist2 = isExist;
                            } else {
                                file = file2;
                            }
                            i2++;
                            file2 = file;
                        }
                        File file3 = file2;
                        if (!isExist2 && entry.getValue() != null) {
                            curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                        }
                        file2 = file3;
                    }
                    for (int i3 = firstChangeStream2; i3 <= picStreamInfoList.size() && i3 >= 0; i3--) {
                        if (i3 != picStreamInfoList.size()) {
                            needReadStream.remove(Integer.valueOf(picStreamInfoList.get(i3).getKey()));
                        }
                    }
                    int i4 = needReadStream.size();
                    int[] needRead = new int[i4];
                    for (int i5 = 0; i5 < needReadStream.size(); i5++) {
                        needRead[i5] = needReadStream.get(i5).intValue();
                    }
                    int firstChangeStream3 = firstChangeStream2;
                    Map<Integer, MediaExtendInfoUtil.MediaBuffer> allNeedWriteStream = getSelectStreamData(new MEReaderRAFile(randomAccessFile2), needRead, false, Integer.valueOf(mediaExtendInfoLength), Integer.valueOf(picStreamInfoList.size()), picStreamInfoList);
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry2 : streamMap.entrySet()) {
                        if (allNeedWriteStream.containsKey(entry2.getKey()) || entry2.getValue() == null) {
                            Log.w(TAG, "<writeStreamAndExtendsInfos> allNeedWriteStream repeat");
                        } else {
                            allNeedWriteStream.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (firstChangeStream3 == picStreamInfoList.size() && picStreamInfoList.size() == curStreamInfoList.size()) {
                        Log.i(TAG, "<writeStreamAndExtendsInfos> no rewriting is required ");
                        try {
                            randomAccessFile2.close();
                            return true;
                        } catch (Exception e3) {
                            Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e3);
                            return true;
                        }
                    }
                    if (firstChangeStream3 == picStreamInfoList.size()) {
                        int cutOffset = firstChangeStream3 != 0 ? mediaExtendInfoLength + 2 + 11 + (picStreamInfoList.size() * 19) : mediaExtendInfoLength;
                        randomAccessFile2.setLength(randomAccessFile2.length() - cutOffset);
                    } else {
                        randomAccessFile2.setLength(randomAccessFile2.length() - picStreamInfoList.get(firstChangeStream3).getTailOffset());
                    }
                    randomAccessFile2.seek(randomAccessFile2.length());
                    appendStreamData(randomAccessFile2, allNeedWriteStream, curStreamInfoList);
                    MediaExtendInfoForPic.appendExtendInfo(randomAccessFile2, infosMap);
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
        File file;
        boolean isExist;
        RandomAccessFile randomAccessFile = null;
        ArrayList<MediaExtendStream.StreamInfo> curStreamInfoList = new ArrayList<>();
        try {
            try {
                try {
                    File file2 = new File(filePath);
                    if (!file2.exists()) {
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
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rwd");
                    Map<String, Object> curInfosMap = MediaExtendInfo.getExtendInfos(new MEReaderRAFile(randomAccessFile2));
                    int mediaExtendInfoLength = MediaExtendInfo.getExtendInfosLength((MEReader) new MEReaderRAFile(randomAccessFile2), false);
                    ArrayList<MediaExtendStream.StreamInfo> picStreamInfoList = getStreamInfo(new MEReaderRAFile(randomAccessFile2), getStreamCount(new MEReaderRAFile(randomAccessFile2), mediaExtendInfoLength), mediaExtendInfoLength);
                    curStreamInfoList.addAll(picStreamInfoList);
                    int firstChangeStream = picStreamInfoList.size();
                    ArrayList<Integer> needReadStream = new ArrayList<>();
                    for (int i = 0; i < picStreamInfoList.size(); i++) {
                        needReadStream.add(Integer.valueOf(picStreamInfoList.get(i).getKey()));
                    }
                    int firstChangeStream2 = firstChangeStream;
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry : streamMap.entrySet()) {
                        boolean isExist2 = false;
                        int i2 = 0;
                        while (i2 < picStreamInfoList.size()) {
                            if (entry.getKey().intValue() == picStreamInfoList.get(i2).getKey()) {
                                if (firstChangeStream2 > i2) {
                                    firstChangeStream2 = i2;
                                }
                                needReadStream.remove(entry.getKey());
                                curStreamInfoList.remove(picStreamInfoList.get(i2));
                                if (entry.getValue() != null) {
                                    isExist = true;
                                    file = file2;
                                    curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                                } else {
                                    isExist = true;
                                    file = file2;
                                }
                                isExist2 = isExist;
                            } else {
                                file = file2;
                            }
                            i2++;
                            file2 = file;
                        }
                        File file3 = file2;
                        if (!isExist2 && entry.getValue() != null) {
                            curStreamInfoList.add(new MediaExtendStream.StreamInfo(entry.getKey().intValue(), entry.getValue().getType(), entry.getValue().getData().length));
                        }
                        file2 = file3;
                    }
                    for (int i3 = firstChangeStream2; i3 <= picStreamInfoList.size() && i3 >= 0; i3--) {
                        if (i3 != picStreamInfoList.size()) {
                            needReadStream.remove(Integer.valueOf(picStreamInfoList.get(i3).getKey()));
                        }
                    }
                    int i4 = needReadStream.size();
                    int[] needRead = new int[i4];
                    for (int i5 = 0; i5 < needReadStream.size(); i5++) {
                        needRead[i5] = needReadStream.get(i5).intValue();
                    }
                    int firstChangeStream3 = firstChangeStream2;
                    Map<Integer, MediaExtendInfoUtil.MediaBuffer> allNeedWriteStream = getSelectStreamData(new MEReaderRAFile(randomAccessFile2), needRead, false, Integer.valueOf(mediaExtendInfoLength), Integer.valueOf(picStreamInfoList.size()), picStreamInfoList);
                    for (Map.Entry<Integer, MediaExtendInfoUtil.MediaBuffer> entry2 : streamMap.entrySet()) {
                        if (allNeedWriteStream.containsKey(entry2.getKey()) || entry2.getValue() == null) {
                            Log.w(TAG, "<writeStreamAndExtendsInfos> allNeedWriteStream repeat");
                        } else {
                            allNeedWriteStream.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (firstChangeStream3 == picStreamInfoList.size() && picStreamInfoList.size() == curStreamInfoList.size()) {
                        Log.i(TAG, "<writeStreamAndExtendsInfos> no rewriting is required ");
                        try {
                            randomAccessFile2.close();
                            return true;
                        } catch (Exception e2) {
                            Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e2);
                            return true;
                        }
                    }
                    if (firstChangeStream3 == picStreamInfoList.size()) {
                        int cutOffset = firstChangeStream3 != 0 ? mediaExtendInfoLength + 2 + 11 + (picStreamInfoList.size() * 19) : mediaExtendInfoLength;
                        randomAccessFile2.setLength(randomAccessFile2.length() - cutOffset);
                    } else {
                        randomAccessFile2.setLength(randomAccessFile2.length() - picStreamInfoList.get(firstChangeStream3).getTailOffset());
                    }
                    randomAccessFile2.seek(randomAccessFile2.length());
                    appendStreamData(randomAccessFile2, allNeedWriteStream, curStreamInfoList);
                    MediaExtendInfoForPic.appendExtendInfo(randomAccessFile2, curInfosMap);
                    try {
                        randomAccessFile2.close();
                        return true;
                    } catch (Exception e3) {
                        Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e3);
                        return true;
                    }
                } catch (Exception e4) {
                    Log.e(TAG, "<writeStreamAndExtendsInfos> operation error " + e4);
                    if (0 == 0) {
                        return true;
                    }
                    try {
                        randomAccessFile.close();
                        return true;
                    } catch (Exception e5) {
                        Log.e(TAG, "<writeStreamAndExtendsInfos> close stream error " + e5);
                        return true;
                    }
                }
            } catch (FileNotFoundException e6) {
                throw e6;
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
            int mediaExtendInfoLength = MediaExtendInfoForPic.getExtendInfosLength(reader, false);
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
            return mediaExtendLength2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    protected static void testImage(String filePath) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(filePath, "r");
            byte[] test = new byte[100];
            randomAccessFile.seek(randomAccessFile.length() - MediaExtendInfoForPic.getExtendInfosLength(randomAccessFile, false));
            randomAccessFile.read(test);
            String out = "out: ";
            for (int i = 0; i < 100; i++) {
                out = out + ((char) test[i]) + " ";
            }
            byte[] bArr = new byte[MediaExtendInfo.getExtendInfosLength(randomAccessFile, false)];
            Log.d(TAG, out);
        } catch (Exception e) {
            Log.e(TAG, "<testImage> " + e);
        }
    }
}
