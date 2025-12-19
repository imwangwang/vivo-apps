package com.vivo.base.extractor.jpeg;

import com.vivo.base.media.common.motionphoto.MotionPhotoDescription;
import com.vivo.base.media.common.motionphoto.MotionPhotoMetadata;
import com.vivo.base.media.common.util.FileUtil;
import com.vivo.base.media.common.util.Logger;
import com.vivo.base.media.common.util.XmlPullParserUtil;
import com.vivo.base.media.common.util.XmpUtil;
import com.vivo.xmp.XMPMeta;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes5.dex */
public class MotionPhotoXmpParser {
    public static final String[] vedo = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] veif = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] vefor = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static final String[] veint = {"VCamera:VMotionPhotoVersion"};
    public static final String[] venew = {"VCamera:VMotionPhotoSource"};
    public static final String[] vetry = {"VCamera:VMediaKitVersion"};

    public static MotionPhotoDescription parse(String str) throws IOException {
        try {
            return vedo(str);
        } catch (Exception e) {
            Logger.w("FMotionPhotoXmpParser", "Ignoring unexpected XMP metadata e:" + e);
            return null;
        }
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        return parserMotionPhotoMeta(fileDescriptor, j, j2, false);
    }

    public static MotionPhotoMetadata vedo(XMPMeta xMPMeta, long j) {
        if (xMPMeta == null) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMetaInternal xmpMeta is null.");
            return null;
        }
        if (j <= 0) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMetaInternal length is invalid.");
            return null;
        }
        try {
            String xmpString = XmpUtil.getXmpString(xMPMeta);
            if (Logger.getIsVerbose()) {
                Logger.v("FMotionPhotoXmpParser", "parserMotionPhotoMeta xmpString:" + xmpString);
            }
            if (xmpString == null) {
                Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMetaInternal xmpString is null.");
                return null;
            }
            MotionPhotoDescription motionPhotoDescription = parse(xmpString);
            if (motionPhotoDescription == null) {
                Logger.v("FMotionPhotoXmpParser", "parserMotionPhotoMeta not found motion photo meta");
                return null;
            }
            MotionPhotoMetadata motionPhotoMetadata = motionPhotoDescription.getMotionPhotoMetadata(j);
            Logger.i("FMotionPhotoXmpParser", "parserMotionPhotoMeta motionPhotoMeta:" + motionPhotoMetadata);
            return motionPhotoMetadata;
        } catch (Exception e) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMeta failed, e:" + e);
            return null;
        }
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(FileDescriptor fileDescriptor, long j, long j2, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (fileDescriptor == null || !fileDescriptor.valid()) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMeta fd is invalid.");
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileDescriptor);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileInputStream.skip(j);
            Logger.i("FMotionPhotoXmpParser", "parserMotionPhotoMeta fd:" + fileDescriptor + " offset:" + j + " length:" + j2);
            MotionPhotoMetadata motionPhotoMetadata = parserMotionPhotoMeta(fileInputStream, j2, z);
            FileUtil.closeSilently(fileInputStream);
            return motionPhotoMetadata;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            FileUtil.closeSilently(fileInputStream2);
            throw th;
        }
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(InputStream inputStream, long j) throws IOException {
        return parserMotionPhotoMeta(inputStream, j, false);
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMeta path is invalid.");
            return null;
        }
        if (j <= 0) {
            Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMeta length is invalid.");
            return null;
        }
        Logger.i("FMotionPhotoXmpParser", "parserMotionPhotoMeta stream available:" + inputStream.available() + " length:" + j);
        MotionPhotoMetadata motionPhotoMetadataVedo = vedo(XmpUtil.extractXMPMeta(inputStream), j);
        if (z || (motionPhotoMetadataVedo != null && motionPhotoMetadataVedo.motionPhoto)) {
            return motionPhotoMetadataVedo;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0055, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.vivo.base.media.common.motionphoto.MotionPhotoDescription vedo(java.lang.String r27) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.base.extractor.jpeg.MotionPhotoXmpParser.vedo(java.lang.String):com.vivo.base.media.common.motionphoto.MotionPhotoDescription");
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(String str) {
        return parserMotionPhotoMeta(str, false);
    }

    public static MotionPhotoMetadata parserMotionPhotoMeta(String str, boolean z) {
        if (str != null && new File(str).exists()) {
            long length = new File(str).length();
            Logger.i("FMotionPhotoXmpParser", "parserMotionPhotoMeta path:" + str + " length:" + length);
            MotionPhotoMetadata motionPhotoMetadataVedo = vedo(XmpUtil.extractXMPMeta(str), length);
            if (z || (motionPhotoMetadataVedo != null && motionPhotoMetadataVedo.motionPhoto)) {
                return motionPhotoMetadataVedo;
            }
            return null;
        }
        Logger.e("FMotionPhotoXmpParser", "parserMotionPhotoMeta path is invalid.");
        return null;
    }

    public static ArrayList vedo(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat3);
                String attributeValue2 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat4);
                String attributeValue3 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat5);
                String attributeValue4 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat6);
                if (attributeValue == null || attributeValue2 == null) {
                    return arrayList;
                }
                arrayList.add(new MotionPhotoDescription.ContainerItem(attributeValue, attributeValue2, attributeValue3 != null ? Long.parseLong(attributeValue3) : 0L, attributeValue4 != null ? Long.parseLong(attributeValue4) : 0L));
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, strConcat2));
        return arrayList;
    }
}
