package com.vivo.base.media.common.util;

import android.media.ExifInterface;
import android.media.tv.SignalingDataInfo;
import android.os.SystemClock;
import android.util.Pair;
import com.vivo.xmp.XMPException;
import com.vivo.xmp.XMPMeta;
import com.vivo.xmp.XMPMetaFactory;
import com.vivo.xmp.options.SerializeOptions;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class XmpUtil {
    public static final byte[] vcdo = "Exif\u0000\u0000".getBytes(Charset.forName("US-ASCII"));

    public static class Section {
        public byte[] data;
        public int length;
        public int marker;

        public String toString() {
            return "Section{marker=" + this.marker + ", length=" + this.length + ", data=" + (this.marker == 225 ? new String(this.data, StandardCharsets.UTF_8) : this.data) + '}';
        }
    }

    public static XMPMeta createXMPMeta() {
        return XMPMetaFactory.create();
    }

    public static XMPMeta extractOrCreateXMPMeta(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException e) {
            e = e;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
            fileInputStream = fileInputStream2;
            FileUtil.closeSilently(fileInputStream);
            throw th;
        }
        try {
            XMPMeta xMPMetaExtractOrCreateXMPMeta = extractOrCreateXMPMeta(fileInputStream);
            FileUtil.closeSilently(fileInputStream);
            return xMPMetaExtractOrCreateXMPMeta;
        } catch (FileNotFoundException e2) {
            e = e2;
            try {
                Logger.e("XmpUtil", "extractOrCreateXMPMeta e:" + e);
                FileUtil.closeSilently(fileInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                fileInputStream = fileInputStream2;
                FileUtil.closeSilently(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            FileUtil.closeSilently(fileInputStream);
            throw th;
        }
    }

    public static XMPMeta extractXMPMeta(String str) throws Throwable {
        FileNotFoundException e;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
            FileUtil.closeSilently(fileInputStream2);
            throw th;
        }
        try {
            try {
                XMPMeta xMPMetaExtractXMPMeta = extractXMPMeta(fileInputStream);
                FileUtil.closeSilently(fileInputStream);
                return xMPMetaExtractXMPMeta;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                FileUtil.closeSilently(fileInputStream2);
                throw th;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            Logger.e("XmpUtil", "Could not read file: " + str, e);
            FileUtil.closeSilently(fileInputStream);
            return null;
        }
    }

    public static Pair<Long, Section> findXmp(RandomAccessFile randomAccessFile) throws IOException {
        int i;
        if (randomAccessFile.read() == 255 && randomAccessFile.read() == 216) {
            while (true) {
                int i2 = randomAccessFile.read();
                if (i2 == -1 || i2 != 255) {
                    return null;
                }
                do {
                    i = randomAccessFile.read();
                } while (i == 255);
                if (i == -1 || i == 218) {
                    return null;
                }
                int i3 = randomAccessFile.read();
                int i4 = randomAccessFile.read();
                if (i3 == -1 || i4 == -1) {
                    break;
                }
                int i5 = (i3 << 8) | i4;
                if (i == 225) {
                    Section section = new Section();
                    section.marker = i;
                    section.length = i5;
                    int i6 = i5 - 2;
                    section.data = new byte[i6];
                    long jPosition = randomAccessFile.getChannel().position();
                    randomAccessFile.read(section.data, 0, i6);
                    if (vcdo(section.data)) {
                        return Pair.create(Long.valueOf(jPosition), section);
                    }
                } else {
                    randomAccessFile.skipBytes(i5 - 2);
                }
            }
        }
        return null;
    }

    public static byte[] getXmpData(XMPMeta xMPMeta) {
        try {
            SerializeOptions serializeOptions = new SerializeOptions();
            serializeOptions.setUseCompactFormat(true);
            serializeOptions.setOmitPacketWrapper(true);
            return XMPMetaFactory.serializeToBuffer(xMPMeta, serializeOptions);
        } catch (XMPException e) {
            Logger.d("XmpUtil", "Serialize xmp failed " + e);
            return null;
        }
    }

    public static String getXmpString(XMPMeta xMPMeta) {
        byte[] xmpData = getXmpData(xMPMeta);
        if (xmpData != null) {
            return new String(xmpData, StandardCharsets.UTF_8);
        }
        return null;
    }

    public static List vcdo(ArrayList arrayList, XMPMeta xMPMeta) {
        byte[] xmpData;
        ArrayList arrayList2 = null;
        if (arrayList != null) {
            if (arrayList.size() > 1 && (xmpData = getXmpData(xMPMeta)) != null && xmpData.length <= 65502) {
                Logger.v("XmpUtil", "insertXMPSection xmp size:" + xmpData.length);
                int length = xmpData.length;
                byte[] bArr = new byte[length + 29];
                System.arraycopy("http://ns.adobe.com/xap/1.0/\u0000".getBytes(), 0, bArr, 0, 29);
                System.arraycopy(xmpData, 0, bArr, 29, xmpData.length);
                Section section = new Section();
                section.marker = 225;
                section.length = length + 31;
                section.data = bArr;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Section) arrayList.get(i)).marker == 225 && vcdo(((Section) arrayList.get(i)).data)) {
                        arrayList.set(i, section);
                        return arrayList;
                    }
                }
                arrayList2 = new ArrayList();
                int i2 = ((Section) arrayList.get(0)).marker != 225 ? 0 : 1;
                arrayList2.addAll(arrayList.subList(0, i2));
                arrayList2.add(section);
                arrayList2.addAll(arrayList.subList(i2, arrayList.size()));
            }
        }
        return arrayList2;
    }

    public static boolean writeXMPMeta(String str, XMPMeta xMPMeta) {
        return writeXMPMeta(str, str, xMPMeta);
    }

    public static boolean writeXMPMeta(String str, String str2, XMPMeta xMPMeta) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    boolean zWriteXMPMeta = writeXMPMeta(fileInputStream, str2, xMPMeta);
                    FileUtil.closeSilently(fileInputStream);
                    return zWriteXMPMeta;
                } catch (IOException e) {
                    e = e;
                    fileInputStream2 = fileInputStream;
                    Logger.e("XmpUtil", "Could not read file: " + str, e);
                    FileUtil.closeSilently(fileInputStream2);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    FileUtil.closeSilently(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static XMPMeta extractOrCreateXMPMeta(InputStream inputStream) throws IOException {
        XMPMeta xMPMetaExtractXMPMeta = extractXMPMeta(inputStream);
        return xMPMetaExtractXMPMeta == null ? createXMPMeta() : xMPMetaExtractXMPMeta;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r7 = r3.data;
        r4 = r7.length - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r4 < 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7[r4] != 62) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r7[r4 - 1] == 63) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r4 = r7.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r4 = r4 - 29;
        r0 = new byte[r4];
        java.lang.System.arraycopy(r3.data, 29, r0, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        return com.vivo.xmp.XMPMetaFactory.parseFromBuffer(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        com.vivo.base.media.common.util.Logger.d("XmpUtil", "XMP parse error" + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.vivo.xmp.XMPMeta extractXMPMeta(java.io.InputStream r7) throws java.io.IOException {
        /*
            r0 = 1
            java.util.ArrayList r7 = vcdo(r7, r0)
            java.lang.String r1 = "XmpUtil"
            r2 = 0
            if (r7 != 0) goto L10
            java.lang.String r7 = "extractXMPMeta sections is null"
            com.vivo.base.media.common.util.Logger.w(r1, r7)
            return r2
        L10:
            java.util.Iterator r7 = r7.iterator()
        L14:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L65
            java.lang.Object r3 = r7.next()
            com.vivo.base.media.common.util.XmpUtil$Section r3 = (com.vivo.base.media.common.util.XmpUtil.Section) r3
            byte[] r4 = r3.data
            boolean r4 = vcdo(r4)
            if (r4 == 0) goto L14
            byte[] r7 = r3.data
            int r4 = r7.length
            int r4 = r4 - r0
        L2c:
            if (r4 < r0) goto L41
            r5 = r7[r4]
            r6 = 62
            if (r5 != r6) goto L3e
            int r5 = r4 + (-1)
            r5 = r7[r5]
            r6 = 63
            if (r5 == r6) goto L3e
            int r4 = r4 + r0
            goto L42
        L3e:
            int r4 = r4 + (-1)
            goto L2c
        L41:
            int r4 = r7.length
        L42:
            r7 = 29
            int r4 = r4 - r7
            byte[] r0 = new byte[r4]
            byte[] r3 = r3.data
            r5 = 0
            java.lang.System.arraycopy(r3, r7, r0, r5, r4)
            com.vivo.xmp.XMPMeta r7 = com.vivo.xmp.XMPMetaFactory.parseFromBuffer(r0)     // Catch: com.vivo.xmp.XMPException -> L52
            return r7
        L52:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "XMP parse error"
            r0.<init>(r3)
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r7 = r7.toString()
            com.vivo.base.media.common.util.Logger.d(r1, r7)
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.base.media.common.util.XmpUtil.extractXMPMeta(java.io.InputStream):com.vivo.xmp.XMPMeta");
    }

    public static boolean writeXMPMeta(InputStream inputStream, String str, XMPMeta xMPMeta) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        ExifInterface exifInterface;
        byte[] xmpData;
        byte[] bArr;
        try {
            List listVcdo = vcdo(vcdo(inputStream, false), xMPMeta);
            if (listVcdo == null) {
                return false;
            }
            FileUtil.closeSilently(inputStream);
            FileOutputStream fileOutputStream2 = null;
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    fileOutputStream.write(255);
                    fileOutputStream.write(216);
                    ArrayList arrayList = (ArrayList) listVcdo;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Section section = (Section) it.next();
                        fileOutputStream.write(255);
                        fileOutputStream.write(section.marker);
                        int i = section.length;
                        if (i > 0) {
                            fileOutputStream.write(i >> 8);
                            fileOutputStream.write(i & 255);
                        }
                        fileOutputStream.write(section.data);
                    }
                    FileUtil.closeSilently(fileOutputStream);
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            byte[] bArr2 = ((Section) arrayList.get(i2)).data;
                            if (bArr2 != null && (bArr = vcdo) != null && bArr2.length >= bArr.length && bArr2.length != 0 && bArr.length != 0) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 < bArr.length) {
                                        if (bArr2[i3] != bArr[i3]) {
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        try {
                                            boolean zXmpPartOfExif = ExifUtil.xmpPartOfExif(((Section) arrayList.get(i2)).data);
                                            Logger.d("XmpUtil", "maybeModifyExifXmp xmpPartOfExif:" + zXmpPartOfExif);
                                            if (!zXmpPartOfExif) {
                                                break;
                                            }
                                        } catch (Exception e) {
                                        }
                                        z = true;
                                    }
                                }
                            }
                            i2++;
                        } else if (z) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            try {
                                exifInterface = new ExifInterface(str);
                                xmpData = getXmpData(xMPMeta);
                            } catch (Exception e2) {
                                Logger.e("XmpUtil", "maybeModifyExifXmp e:" + e2);
                            }
                            if (xmpData != null) {
                                exifInterface.setAttribute(ExifInterface.TAG_XMP, new String(xmpData, StandardCharsets.UTF_8));
                                exifInterface.saveAttributes();
                                if (Logger.getIsVerbose()) {
                                    Logger.v("XmpUtil", "maybeModifyExifXmp cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                                }
                            }
                        }
                    }
                    return true;
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream2 = fileOutputStream;
                    try {
                        Logger.e("XmpUtil", "Write file failed:" + str + e);
                        FileUtil.closeSilently(fileOutputStream2);
                        return false;
                    } catch (Throwable th2) {
                        fileOutputStream = fileOutputStream2;
                        th = th2;
                        FileUtil.closeSilently(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    FileUtil.closeSilently(fileOutputStream);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (Throwable th4) {
                fileOutputStream = null;
                th = th4;
            }
        } finally {
            FileUtil.closeSilently(inputStream);
        }
    }

    public static boolean vcdo(byte[] bArr) {
        if (bArr.length < 29) {
            return false;
        }
        try {
            byte[] bArr2 = new byte[29];
            System.arraycopy(bArr, 0, bArr2, 0, 29);
            return new String(bArr2, SignalingDataInfo.CONTENT_ENCODING_UTF_8).equals("http://ns.adobe.com/xap/1.0/\u0000");
        } catch (UnsupportedEncodingException e) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r9 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        r9 = new com.vivo.base.media.common.util.XmpUtil.Section();
        r9.marker = r3;
        r9.length = -1;
        r2 = r8.available();
        r3 = new byte[r2];
        r9.data = r3;
        r8.read(r3, 0, r2);
        r1.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList vcdo(java.io.InputStream r8, boolean r9) throws java.io.IOException {
        /*
            r0 = 0
            int r1 = r8.read()     // Catch: java.io.IOException -> L82
            r2 = 255(0xff, float:3.57E-43)
            if (r1 != r2) goto L81
            int r1 = r8.read()     // Catch: java.io.IOException -> L82
            r3 = 216(0xd8, float:3.03E-43)
            if (r1 == r3) goto L13
            goto L81
        L13:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.io.IOException -> L82
            r1.<init>()     // Catch: java.io.IOException -> L82
        L18:
            int r3 = r8.read()     // Catch: java.io.IOException -> L82
            r4 = -1
            if (r3 == r4) goto L80
            if (r3 == r2) goto L22
            return r0
        L22:
            int r3 = r8.read()     // Catch: java.io.IOException -> L82
            if (r3 != r2) goto L29
            goto L22
        L29:
            if (r3 != r4) goto L2c
            return r0
        L2c:
            r5 = 218(0xda, float:3.05E-43)
            r6 = 0
            if (r3 != r5) goto L4b
            if (r9 != 0) goto L4a
            com.vivo.base.media.common.util.XmpUtil$Section r9 = new com.vivo.base.media.common.util.XmpUtil$Section     // Catch: java.io.IOException -> L82
            r9.<init>()     // Catch: java.io.IOException -> L82
            r9.marker = r3     // Catch: java.io.IOException -> L82
            r9.length = r4     // Catch: java.io.IOException -> L82
            int r2 = r8.available()     // Catch: java.io.IOException -> L82
            byte[] r3 = new byte[r2]     // Catch: java.io.IOException -> L82
            r9.data = r3     // Catch: java.io.IOException -> L82
            r8.read(r3, r6, r2)     // Catch: java.io.IOException -> L82
            r1.add(r9)     // Catch: java.io.IOException -> L82
        L4a:
            return r1
        L4b:
            int r5 = r8.read()     // Catch: java.io.IOException -> L82
            int r7 = r8.read()     // Catch: java.io.IOException -> L82
            if (r5 == r4) goto L7f
            if (r7 != r4) goto L58
            goto L7f
        L58:
            int r4 = r5 << 8
            r4 = r4 | r7
            if (r9 == 0) goto L69
            r5 = 225(0xe1, float:3.15E-43)
            if (r3 != r5) goto L62
            goto L69
        L62:
            int r4 = r4 + (-2)
            long r3 = (long) r4     // Catch: java.io.IOException -> L82
            r8.skip(r3)     // Catch: java.io.IOException -> L82
            goto L18
        L69:
            com.vivo.base.media.common.util.XmpUtil$Section r5 = new com.vivo.base.media.common.util.XmpUtil$Section     // Catch: java.io.IOException -> L82
            r5.<init>()     // Catch: java.io.IOException -> L82
            r5.marker = r3     // Catch: java.io.IOException -> L82
            r5.length = r4     // Catch: java.io.IOException -> L82
            int r4 = r4 + (-2)
            byte[] r3 = new byte[r4]     // Catch: java.io.IOException -> L82
            r5.data = r3     // Catch: java.io.IOException -> L82
            r8.read(r3, r6, r4)     // Catch: java.io.IOException -> L82
            r1.add(r5)     // Catch: java.io.IOException -> L82
            goto L18
        L7f:
            return r0
        L80:
            return r1
        L81:
            return r0
        L82:
            r8 = move-exception
            java.lang.String r9 = "XmpUtil"
            java.lang.String r1 = "Could not parse file. "
            com.vivo.base.media.common.util.Logger.e(r9, r1, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.base.media.common.util.XmpUtil.vcdo(java.io.InputStream, boolean):java.util.ArrayList");
    }

    public static boolean writeXMPMeta(InputStream inputStream, OutputStream outputStream, XMPMeta xMPMeta) throws IOException {
        List listVcdo = vcdo(vcdo(inputStream, false), xMPMeta);
        if (listVcdo == null) {
            return false;
        }
        try {
            outputStream.write(255);
            outputStream.write(216);
            Iterator it = ((ArrayList) listVcdo).iterator();
            while (it.hasNext()) {
                Section section = (Section) it.next();
                outputStream.write(255);
                outputStream.write(section.marker);
                int i = section.length;
                if (i > 0) {
                    outputStream.write(i >> 8);
                    outputStream.write(i & 255);
                }
                outputStream.write(section.data);
            }
            return true;
        } catch (IOException e) {
            Logger.d("XmpUtil", "Write to stream failed" + e);
            return false;
        }
    }
}
