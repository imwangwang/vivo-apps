package com.vivo.base.muxer.jpeg;

import android.os.SystemClock;
import android.util.Pair;
import com.vivo.base.media.common.motionphoto.MotionPhotoXmpConst;
import com.vivo.base.media.common.util.FileUtil;
import com.vivo.base.media.common.util.Logger;
import com.vivo.base.media.common.util.XmpUtil;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.XMPPathFactory;
import com.vivo.xmp.properties.XMPProperty;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class MotionPhotoXmpModifier {
    public static final int BOX_FTYP = 1718909296;

    public static boolean modifyXmpMotionPhotoFlag(String str, boolean z) throws Throwable {
        RandomAccessFile randomAccessFile;
        Logger.i("FMotionPhotoXmpModifier", "modifyXmpMotionPhotoFlag path:" + str + " motionPhoto:" + z);
        try {
            randomAccessFile = new RandomAccessFile(str, "rw");
            try {
                Pair<Long, XmpUtil.Section> pairFindXmp = XmpUtil.findXmp(randomAccessFile);
                if (pairFindXmp == null) {
                    FileUtil.closeSilently(randomAccessFile);
                    return false;
                }
                long jLongValue = pairFindXmp.first.longValue();
                int iVmdo = vmdo(pairFindXmp.second.data);
                if (Logger.getIsVerbose()) {
                    Logger.v("FMotionPhotoXmpModifier", "modifyXmpMotionPhotoFlag before xmp:".concat(new String(pairFindXmp.second.data, StandardCharsets.UTF_8)));
                }
                if (iVmdo < 0) {
                    FileUtil.closeSilently(randomAccessFile);
                    return false;
                }
                long j = jLongValue + iVmdo;
                if (j >= 0 && j < new File(str).length()) {
                    randomAccessFile.seek(j);
                    byte b = randomAccessFile.readByte();
                    if (Logger.getIsDebug()) {
                        try {
                            Logger.d("FMotionPhotoXmpModifier", "modifyXmpMotionPhotoFlag currentFlag:" + new String(new byte[]{b}, StandardCharsets.UTF_8) + " current position:" + randomAccessFile.getChannel().position() + " position:" + j);
                        } catch (Throwable th) {
                            th = th;
                            FileUtil.closeSilently(randomAccessFile);
                            throw th;
                        }
                    }
                    if (b != 49 && b != 48) {
                        Logger.w("FMotionPhotoXmpModifier", "modifyXmpMotionPhotoFlag not get motion photo flag " + ((int) b));
                        FileUtil.closeSilently(randomAccessFile);
                        return false;
                    }
                    byte b2 = (byte) (z ? 49 : 48);
                    if (b2 == b) {
                        Logger.w("FMotionPhotoXmpModifier", "modifyXmpMotionPhotoFlag motionPhoto is equal with xmp MotionPhoto");
                        FileUtil.closeSilently(randomAccessFile);
                        return false;
                    }
                    randomAccessFile.seek(j);
                    randomAccessFile.writeByte(b2);
                    FileUtil.closeSilently(randomAccessFile);
                    return true;
                }
                FileUtil.closeSilently(randomAccessFile);
                return false;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    public static boolean removeMotionPhotoXmpInfo(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (str == null || !new File(str).exists()) {
            throw new InvalidParameterException("removeMotionPhotoXmpInfo file not found, path:" + str);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MotionPhotoXmpConst.registerNamespace(true);
        XMPMeta xMPMetaExtractOrCreateXMPMeta = XmpUtil.extractOrCreateXMPMeta(str);
        if (xMPMetaExtractOrCreateXMPMeta == null) {
            return true;
        }
        try {
            if (xMPMetaExtractOrCreateXMPMeta.getProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, "MotionPhoto") == null && xMPMetaExtractOrCreateXMPMeta.getProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO) == null) {
                Logger.w("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo not contain motion photo info");
                return true;
            }
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, "MotionPhoto");
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MOTION_PHOTO_VERSION);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO_VERSION);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MOTION_PHOTO_PTS);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO_PTS);
            XMPProperty property = xMPMetaExtractOrCreateXMPMeta.getProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO_OFFSET);
            long j = property != null ? Long.parseLong((String) property.getValue()) : 0L;
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_MICRO_VIDEO_OFFSET);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.VIVO_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_VIVO_MOTION_PHOTO_VERSION);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.VIVO_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_VIVO_MOTION_PHOTO_SOURCE);
            xMPMetaExtractOrCreateXMPMeta.deleteProperty(MotionPhotoXmpConst.VIVO_MOTION_PHOTO_CAMERA_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_VIVO_MEDIA_KIT_VERSION);
            int iCountArrayItems = xMPMetaExtractOrCreateXMPMeta.countArrayItems(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, MotionPhotoXmpConst.ARRAY_NAME_CONTAINER_DIRECTORY);
            Logger.d("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo path:" + str + " oldContainerItems:" + iCountArrayItems);
            if (iCountArrayItems > 0) {
                for (int i = 1; i < iCountArrayItems + 1; i++) {
                    String str2 = XMPPathFactory.composeArrayItemPath(MotionPhotoXmpConst.ARRAY_NAME_CONTAINER_DIRECTORY, i) + XMPPathFactory.composeStructFieldPath(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, MotionPhotoXmpConst.MOTION_PHOTO_CONTAINER_ITEM_PREFIX);
                    XMPProperty structField = xMPMetaExtractOrCreateXMPMeta.getStructField(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, str2, MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_ITEM_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_CONTAINER_ITEM_SEMANTIC);
                    Logger.d("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo value:" + structField.getValue() + " optionsString:" + structField.getOptions().getOptionsString() + " i:" + i);
                    if ("MotionPhoto".equals(structField.getValue())) {
                        j = Long.parseLong((String) xMPMetaExtractOrCreateXMPMeta.getStructField(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, str2, MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_ITEM_NAMESPACE, MotionPhotoXmpConst.PROP_NAME_CONTAINER_ITEM_LENGTH).getValue());
                        xMPMetaExtractOrCreateXMPMeta.deleteArrayItem(MotionPhotoXmpConst.GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, MotionPhotoXmpConst.ARRAY_NAME_CONTAINER_DIRECTORY, i);
                        if (Logger.getIsDebug()) {
                            Logger.d("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo after remove MotionPhoto item, xmpMeta:" + XmpUtil.getXmpString(xMPMetaExtractOrCreateXMPMeta));
                        }
                    }
                }
            }
            long length = new File(str).length();
            if (j > 0 && length - 8 > j) {
                long j2 = length - j;
                RandomAccessFile randomAccessFile2 = null;
                try {
                    randomAccessFile = new RandomAccessFile(str, "r");
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    randomAccessFile.seek(j2 + 4);
                    int i2 = randomAccessFile.readInt();
                    Logger.i("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo boxType:" + i2);
                    if (i2 == 1718909296) {
                        throw new InvalidParameterException(str + " is a motion photo, can't remove motion photo info.");
                    }
                    FileUtil.closeSilently(randomAccessFile);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile2 = randomAccessFile;
                    FileUtil.closeSilently(randomAccessFile2);
                    throw th;
                }
            }
            boolean zWriteXMPMeta = XmpUtil.writeXMPMeta(str, xMPMetaExtractOrCreateXMPMeta);
            Logger.i("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo res:" + zWriteXMPMeta + " cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            return zWriteXMPMeta;
        } catch (Exception e) {
            if (e instanceof InvalidParameterException) {
                throw new InvalidParameterException(e.getMessage());
            }
            Logger.e("FMotionPhotoXmpModifier", "removeMotionPhotoXmpInfo e:" + e);
            return false;
        }
    }

    public static int vmdo(byte[] bArr) {
        String str = new String(bArr, StandardCharsets.UTF_8);
        HashMap map = new HashMap();
        map.put(20, "Camera:MotionPhoto=\"");
        map.put(19, "Camera:MicroVideo=\"");
        for (Map.Entry entry : map.entrySet()) {
            int iIndexOf = str.indexOf((String) entry.getValue());
            if (iIndexOf >= 0 && iIndexOf < bArr.length - ((Integer) entry.getKey()).intValue()) {
                return ((Integer) entry.getKey()).intValue() + iIndexOf;
            }
        }
        return -1;
    }
}
