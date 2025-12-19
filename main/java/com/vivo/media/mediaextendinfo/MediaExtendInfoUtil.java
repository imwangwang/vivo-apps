package com.vivo.media.mediaextendinfo;

import com.vivo.common.utils.VLog;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class MediaExtendInfoUtil {
    public static final String CAMERA_JOINT_CONTINUOUSHOOT = "com.android.camera.joint.conshoot";
    public static final String CAMERA_JOINT_FULLVIEW = "com.android.camera.joint.fullview";
    public static final String CAMERA_JOINT_FULLVIEW_ORIENTATION = "com.android.camera.joint.fullview.orientation";
    public static final String CAMERA_JOINT_LIVEPHOTO = "com.android.camera.livephoto";
    public static final String CAMERA_JOINT_MOTIONCAPTURE = "com.android.camera.joint.motioncapture";
    public static final String CAMERA_JOINT_REFOCUS = "com.android.camera.joint.refocus";
    public static final int MEDIA_EXTEND_INFO_MODE_PIC = 1;
    public static final int MEDIA_EXTEND_INFO_MODE_VIDEO_BOX_FORMAT = 2;
    public static final int STREAM_TYPE_BITMAP = 4;
    public static final int STREAM_TYPE_DEFAULT = 0;
    public static final int STREAM_TYPE_GRAY = 5;
    public static final int STREAM_TYPE_JPG = 1;
    public static final int STREAM_TYPE_PARAMS = 10;
    public static final int STREAM_TYPE_PNG = 2;
    public static final int STREAM_TYPE_YUV = 3;
    private static final String TAG = "MediaExtendInfoUtil";
    protected static String VERSION = "version";
    protected static int VERSIONCODE = 2016;
    protected static int VERSIONCODE_SUPPORT_VIDEO_BOX_FORMAT = 2010;

    public static class MediaBuffer {
        byte[] data;
        int type;

        public MediaBuffer(int type, byte[] data) {
            this.type = type;
            this.data = data;
        }

        public void setType(int type) {
            this.type = type;
        }

        public void setData(byte[] data) {
            this.data = data;
        }

        public int getType() {
            return this.type;
        }

        public byte[] getData() {
            return this.data;
        }
    }

    public static int appendExtendInfo(String filePath, Map<String, Object> infos, boolean isForVideo) throws ClassCastException {
        int res;
        if (isForVideo) {
            res = MediaExtendInfoForVideoBoxFormat.appendExtendInfo(filePath, infos);
        } else {
            res = MediaExtendInfoForPic.appendExtendInfo(filePath, infos);
        }
        VLog.i(TAG, "appendExtendInfo filePath:" + filePath + " infos:" + infos + " isForVideo:" + isForVideo + " res:" + res);
        return res;
    }

    public static int appendExtendInfo(OutputStream outStream, Map<String, Object> infos, boolean isForVideo) throws ClassCastException {
        if (isForVideo) {
            return MediaExtendInfoForVideoBoxFormat.appendExtendInfo(outStream, infos);
        }
        return MediaExtendInfoForPic.appendExtendInfo(outStream, infos);
    }

    public static Map<String, Object> getExtendInfos(String filePath) {
        StringBuilder sb;
        MEReader reader = null;
        Map<String, Object> map = new HashMap<>();
        try {
            try {
                reader = new MEReaderRAFile(filePath, "r");
                map = MediaExtendInfo.getExtendInfos(reader);
                VLog.i(TAG, "getExtendInfos filePath:" + filePath + " res:" + map);
            } catch (Exception e) {
                VLog.e(TAG, "getExtendInfos Error=" + e);
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        VLog.e(TAG, sb.append("getExtendInfos Error2=").append(e).toString());
                        return map;
                    }
                }
            }
            try {
                reader.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append("getExtendInfos Error2=").append(e).toString());
                return map;
            }
            return map;
        } catch (Throwable th) {
            if (reader != null) {
                try {
                    reader.close();
                } catch (Exception e4) {
                    VLog.e(TAG, "getExtendInfos Error2=" + e4);
                }
            }
            throw th;
        }
    }

    public static Object getExtendInfo(String filePath, String key) {
        Map<String, Object> map = getExtendInfos(filePath);
        if (map != null && !map.isEmpty()) {
            return map.get(key);
        }
        return null;
    }

    public static Object getExtendInfo(InputStream inputStream, String key) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        Map<String, Object> map = MediaExtendInfo.getExtendInfos(reader);
        if (map != null && !map.isEmpty()) {
            return map.get(key);
        }
        return null;
    }

    public static Map<String, Object> getExtendInfos(InputStream inputStream) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        return MediaExtendInfo.getExtendInfos(reader);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.vivo.media.mediaextendinfo.MediaExtendInfoUtil.MediaBuffer getStreamData(java.lang.String r11, int r12, boolean r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "<getExtendInfos> close stream error "
            java.lang.String r1 = "MediaExtendInfoUtil"
            r2 = 0
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.vivo.media.mediaextendinfo.MEReaderRAFile r4 = new com.vivo.media.mediaextendinfo.MEReaderRAFile     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            java.lang.String r5 = "r"
            r4.<init>(r11, r5)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            int[] r5 = new int[]{r12}     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L73
            r8 = 0
            r9 = 0
            r7 = 0
            r6 = r13
            java.util.Map r2 = com.vivo.media.mediaextendinfo.MediaExtendStream.getSelectStreamData(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L73
            r3 = r2
            r4.close()     // Catch: java.lang.Exception -> L24
        L23:
            goto L68
        L24:
            r2 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L2a:
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.vivo.common.utils.VLog.e(r1, r0)
            goto L68
        L3a:
            r2 = move-exception
            goto L45
        L3c:
            r4 = move-exception
            r10 = r4
            r4 = r2
            r2 = r10
            goto L74
        L41:
            r4 = move-exception
            r10 = r4
            r4 = r2
            r2 = r10
        L45:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r5.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r6 = "<getStreamData> get stream data error "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r5 = r5.append(r2)     // Catch: java.lang.Throwable -> L73
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L73
            com.vivo.common.utils.VLog.e(r1, r5)     // Catch: java.lang.Throwable -> L73
            if (r4 == 0) goto L23
            r4.close()     // Catch: java.lang.Exception -> L61
            goto L23
        L61:
            r2 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L2a
        L68:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            java.lang.Object r0 = r3.get(r0)
            com.vivo.media.mediaextendinfo.MediaExtendInfoUtil$MediaBuffer r0 = (com.vivo.media.mediaextendinfo.MediaExtendInfoUtil.MediaBuffer) r0
            return r0
        L73:
            r2 = move-exception
        L74:
            if (r4 == 0) goto L90
            r4.close()     // Catch: java.lang.Exception -> L7a
            goto L90
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.vivo.common.utils.VLog.e(r1, r0)
            goto L91
        L90:
        L91:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.media.mediaextendinfo.MediaExtendInfoUtil.getStreamData(java.lang.String, int, boolean):com.vivo.media.mediaextendinfo.MediaExtendInfoUtil$MediaBuffer");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.Integer, com.vivo.media.mediaextendinfo.MediaExtendInfoUtil.MediaBuffer> getStreamData(java.lang.String r11, int[] r12, boolean r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "<getExtendInfos> close stream error "
            java.lang.String r1 = "MediaExtendInfoUtil"
            r2 = 0
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.vivo.media.mediaextendinfo.MEReaderRAFile r4 = new com.vivo.media.mediaextendinfo.MEReaderRAFile     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3e
            java.lang.String r5 = "r"
            r4.<init>(r11, r5)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3e
            r8 = 0
            r9 = 0
            r7 = 0
            r5 = r12
            r6 = r13
            java.util.Map r2 = com.vivo.media.mediaextendinfo.MediaExtendStream.getSelectStreamData(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            r3 = r2
            r4.close()     // Catch: java.lang.Exception -> L21
        L20:
            goto L65
        L21:
            r2 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L27:
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.vivo.common.utils.VLog.e(r1, r0)
            goto L65
        L37:
            r2 = move-exception
            goto L42
        L39:
            r4 = move-exception
            r10 = r4
            r4 = r2
            r2 = r10
            goto L67
        L3e:
            r4 = move-exception
            r10 = r4
            r4 = r2
            r2 = r10
        L42:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r5.<init>()     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = "<getStreamData> get stream data error "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r5 = r5.append(r2)     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L66
            com.vivo.common.utils.VLog.e(r1, r5)     // Catch: java.lang.Throwable -> L66
            if (r4 == 0) goto L20
            r4.close()     // Catch: java.lang.Exception -> L5e
            goto L20
        L5e:
            r2 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L27
        L65:
            return r3
        L66:
            r2 = move-exception
        L67:
            if (r4 == 0) goto L83
            r4.close()     // Catch: java.lang.Exception -> L6d
            goto L83
        L6d:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.vivo.common.utils.VLog.e(r1, r0)
            goto L84
        L83:
        L84:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.media.mediaextendinfo.MediaExtendInfoUtil.getStreamData(java.lang.String, int[], boolean):java.util.Map");
    }

    public static Map<Integer, MediaBuffer> getStreamData(String filePath, boolean isForVideo) throws IndexOutOfBoundsException, IOException {
        StringBuilder sb;
        MEReader readerRAFile = null;
        Map<Integer, MediaBuffer> resultMap = new HashMap<>();
        try {
            try {
                readerRAFile = new MEReaderRAFile(filePath, "r");
                resultMap = MediaExtendStream.getAllStreamData(readerRAFile, isForVideo);
            } catch (Exception e) {
                VLog.e(TAG, "<getStreamData> get stream data error " + e);
                if (readerRAFile != null) {
                    try {
                        readerRAFile.close();
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        VLog.e(TAG, sb.append("<getExtendInfos> close stream error ").append(e).toString());
                        return resultMap;
                    }
                }
            }
            try {
                readerRAFile.close();
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder();
                VLog.e(TAG, sb.append("<getExtendInfos> close stream error ").append(e).toString());
                return resultMap;
            }
            return resultMap;
        } catch (Throwable th) {
            if (readerRAFile != null) {
                try {
                    readerRAFile.close();
                } catch (Exception e4) {
                    VLog.e(TAG, "<getExtendInfos> close stream error " + e4);
                }
            }
            throw th;
        }
    }

    public static MediaBuffer getStreamData(InputStream inputStream, int streamKey, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        new HashMap();
        Map<Integer, MediaBuffer> resultMap = MediaExtendStream.getSelectStreamData(reader, new int[]{streamKey}, isForVideo, null, null, null);
        return resultMap.get(Integer.valueOf(streamKey));
    }

    public static Map<Integer, MediaBuffer> getStreamData(InputStream inputStream, int[] streamKeys, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        new HashMap();
        Map<Integer, MediaBuffer> resultMap = MediaExtendStream.getSelectStreamData(reader, streamKeys, isForVideo, null, null, null);
        return resultMap;
    }

    public static Map<Integer, MediaBuffer> getStreamData(InputStream inputStream, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        new HashMap();
        Map<Integer, MediaBuffer> resultMap = MediaExtendStream.getAllStreamData(reader, isForVideo);
        return resultMap;
    }

    public static boolean writeStreamAndExtendInfos(String filePath, Map<Integer, MediaBuffer> streamMap, Map<String, Object> infosMap, boolean isForVideo) throws FileNotFoundException {
        if (isForVideo) {
            return MediaExtendStreamForVideoBoxFormat.writeStreamAndExtendInfos(filePath, streamMap, infosMap);
        }
        return MediaExtendStreamForPic.writeStreamAndExtendInfos(filePath, streamMap, infosMap);
    }

    public static boolean writeStreamAndExtendInfos(String filePath, Map<Integer, MediaBuffer> streamMap, boolean isForVideo) throws FileNotFoundException {
        if (isForVideo) {
            return MediaExtendStreamForVideoBoxFormat.writeStreamAndExtendInfos(filePath, streamMap);
        }
        return MediaExtendStreamForPic.writeStreamAndExtendInfos(filePath, streamMap);
    }

    public static boolean checkStreamDataExist(String filePath, int streamKey, boolean isForVideo) {
        MEReader reader = null;
        try {
            try {
                reader = new MEReaderRAFile(filePath, "r");
                boolean zCheckStreamDataExist = MediaExtendStream.checkStreamDataExist(reader, streamKey, isForVideo);
                try {
                    reader.close();
                } catch (Exception e) {
                    VLog.e(TAG, "<checkStreamDataExist> close stream error " + e);
                }
                return zCheckStreamDataExist;
            } catch (Throwable th) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (Exception e2) {
                        VLog.e(TAG, "<checkStreamDataExist> close stream error " + e2);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            VLog.e(TAG, "<checkStreamDataExist> get stream data error " + e3);
            if (reader != null) {
                try {
                    reader.close();
                    return false;
                } catch (Exception e4) {
                    VLog.e(TAG, "<checkStreamDataExist> close stream error " + e4);
                    return false;
                }
            }
            return false;
        }
    }

    public static boolean checkStreamDataExist(String filePath, ArrayList<Integer> streamKeys, boolean isForVideo) {
        MEReader reader = null;
        try {
            try {
                reader = new MEReaderRAFile(filePath, "r");
                boolean zCheckStreamDataExist = MediaExtendStream.checkStreamDataExist(reader, streamKeys, isForVideo);
                try {
                    reader.close();
                } catch (Exception e) {
                    VLog.e(TAG, "<checkStreamDataExist> close stream error " + e);
                }
                return zCheckStreamDataExist;
            } catch (Throwable th) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (Exception e2) {
                        VLog.e(TAG, "<checkStreamDataExist> close stream error " + e2);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            VLog.e(TAG, "<checkStreamDataExist> get stream data error " + e3);
            if (reader != null) {
                try {
                    reader.close();
                    return false;
                } catch (Exception e4) {
                    VLog.e(TAG, "<checkStreamDataExist> close stream error " + e4);
                    return false;
                }
            }
            return false;
        }
    }

    public static boolean checkStreamDataExist(InputStream inputStream, int streamKey, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        return MediaExtendStream.checkStreamDataExist(reader, streamKey, isForVideo);
    }

    public static boolean checkStreamDataExist(InputStream inputStream, ArrayList<Integer> streamKeys, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        return MediaExtendStream.checkStreamDataExist(reader, streamKeys, isForVideo);
    }

    public static int getMediaExtendLength(String filePath, boolean isForVideo) throws FileNotFoundException {
        int length;
        MEReader reader = new MEReaderRAFile(filePath, "r");
        if (isForVideo) {
            length = MediaExtendStreamForVideoBoxFormat.getMediaExtendLength(reader);
        } else {
            length = MediaExtendStreamForPic.getMediaExtendLength(reader);
        }
        try {
            reader.close();
        } catch (IOException e) {
            VLog.e(TAG, "<getMediaExtendLength> reader close failed");
        }
        return length;
    }

    public static int getMediaExtendLength(InputStream inputStream, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        if (isForVideo) {
            return MediaExtendStreamForVideoBoxFormat.getMediaExtendLength(reader);
        }
        return MediaExtendStreamForPic.getMediaExtendLength(reader);
    }

    public static int getMediaExtendLength(RandomAccessFile randomAccessFile, boolean isForVideo) {
        MEReader reader = new MEReaderRAFile(randomAccessFile);
        if (isForVideo) {
            return MediaExtendStreamForVideoBoxFormat.getMediaExtendLength(reader);
        }
        return MediaExtendStreamForPic.getMediaExtendLength(reader);
    }

    public static int getMediaExtendInfoLength(String filePath, boolean isForVideo) throws FileNotFoundException {
        MEReader reader = new MEReaderRAFile(filePath, "r");
        int length = 0;
        try {
            length = MediaExtendInfo.getExtendInfosLength(reader, isForVideo);
            reader.close();
            return length;
        } catch (IOException e) {
            VLog.e(TAG, "<getMediaExtendInfoLength> error " + e);
            return length;
        }
    }

    public static int getMediaExtendInfoLength(InputStream inputStream, boolean isForVideo) throws Exception {
        MEReader reader = Utils.getMEReader(inputStream);
        return MediaExtendInfo.getExtendInfosLength(reader, isForVideo);
    }

    public static int getMediaExtendInfoLength(RandomAccessFile randomAccessFile, boolean isForVideo) {
        MEReader reader = new MEReaderRAFile(randomAccessFile);
        try {
            int length = MediaExtendInfo.getExtendInfosLength(reader, isForVideo);
            return length;
        } catch (IOException e) {
            VLog.e(TAG, "<getMediaExtendInfoLength> error " + e);
            return 0;
        }
    }
}
