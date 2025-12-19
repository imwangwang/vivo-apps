package com.vivo.base.media.common.motionphoto;

import android.text.TextUtils;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMetaFactory;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class MotionPhotoXmpConst {
    public static final String ARRAY_NAME_CONTAINER_DIRECTORY = "Directory";
    public static final String GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE = "http://ns.google.com/photos/1.0/camera/";
    public static final String GOOGLE_MOTION_PHOTO_CONTAINER_ITEM_NAMESPACE = "http://ns.google.com/photos/1.0/container/item/";
    public static final String GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE = "http://ns.google.com/photos/1.0/container/";
    public static final String MOTION_PHOTO_CAMERA_PREFIX = "Camera";
    public static final String MOTION_PHOTO_CAMERA_PREFIX_LEGACY = "GCamera";
    public static final String MOTION_PHOTO_CONTAINER_ITEM_PREFIX = "Item";
    public static final String MOTION_PHOTO_CONTAINER_PREFIX = "Container";
    public static final String MOTION_PHOTO_SEMANTIC = "MotionPhoto";
    public static final String PRIMARY_SEMANTIC = "Primary";
    public static final String PROP_NAME_CONTAINER_ITEM_LENGTH = "Length";
    public static final String PROP_NAME_CONTAINER_ITEM_MIME = "Mime";
    public static final String PROP_NAME_CONTAINER_ITEM_PADDING = "Padding";
    public static final String PROP_NAME_CONTAINER_ITEM_SEMANTIC = "Semantic";
    public static final String PROP_NAME_MICRO_VIDEO = "MicroVideo";
    public static final String PROP_NAME_MICRO_VIDEO_OFFSET = "MicroVideoOffset";
    public static final String PROP_NAME_MICRO_VIDEO_PTS = "MicroVideoPresentationTimestampUs";
    public static final String PROP_NAME_MICRO_VIDEO_VERSION = "MicroVideoVersion";
    public static final String PROP_NAME_MOTION_PHOTO = "MotionPhoto";
    public static final String PROP_NAME_MOTION_PHOTO_PTS = "MotionPhotoPresentationTimestampUs";
    public static final String PROP_NAME_MOTION_PHOTO_VERSION = "MotionPhotoVersion";
    public static final String PROP_NAME_NS_EXTENDED_XMP = "HasExtendedXMP";
    public static final String PROP_NAME_VIVO_MEDIA_KIT_VERSION = "VMediaKitVersion";
    public static final String PROP_NAME_VIVO_MOTION_PHOTO_SOURCE = "VMotionPhotoSource";
    public static final String PROP_NAME_VIVO_MOTION_PHOTO_VERSION = "VMotionPhotoVersion";
    public static final String VIVO_MOTION_PHOTO_CAMERA_NAMESPACE = "http://ns.vivo.com/photos/1.0/camera/";
    public static final String VIVO_MOTION_PHOTO_CAMERA_PREFIX = "VCamera";
    public static final HashMap vcdo;

    static {
        HashMap map = new HashMap();
        vcdo = map;
        map.put("com.android.camera", 1);
        map.put("com.vivo.gallery", 2);
        map.put("com.vivo.easyshare", 3);
        map.put("com.tencent.mm", 4);
        map.put("com.xingin.xhs", 5);
        map.put("com.sina.weibo", 6);
        map.put("com.ss.android.ugc.aweme", 7);
        map.put("com.smile.gifmaker", 8);
        map.put("com.mt.mtxx.mtxx", 9);
        map.put("com.meitu.meiyancamera", 10);
        map.put("com.meitu.wink", 11);
        map.put("dji.mimo", 12);
        map.put("com.shizhuang.duapp", 13);
        map.put("com.dianping.v1", 14);
    }

    public static int getMotionPhotoSource(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (String str2 : vcdo.keySet()) {
            if (str.startsWith(str2)) {
                return ((Integer) vcdo.get(str2)).intValue();
            }
        }
        return -1;
    }

    public static String getSourcePackage(int i) {
        if (i <= 0) {
            return null;
        }
        for (Map.Entry entry : vcdo.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == i) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    public static void registerNamespace(boolean z) {
        try {
            XMPMetaFactory.getSchemaRegistry().registerNamespace(GOOGLE_MOTION_PHOTO_CAMERA_NAMESPACE, z ? MOTION_PHOTO_CAMERA_PREFIX_LEGACY : MOTION_PHOTO_CAMERA_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(GOOGLE_MOTION_PHOTO_CONTAINER_NAMESPACE, MOTION_PHOTO_CONTAINER_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(GOOGLE_MOTION_PHOTO_CONTAINER_ITEM_NAMESPACE, MOTION_PHOTO_CONTAINER_ITEM_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(VIVO_MOTION_PHOTO_CAMERA_NAMESPACE, VIVO_MOTION_PHOTO_CAMERA_PREFIX);
        } catch (XMPException e) {
        }
    }
}
