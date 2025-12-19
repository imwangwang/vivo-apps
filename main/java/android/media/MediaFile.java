package android.media;

import android.mtp.MtpConstants;
import android.telephony.ModemStatusTracker;
import com.android.internal.widget.MessagingMessage;
import com.google.android.mms.ContentType;
import com.vivo.base.media.common.util.MimeTypes;
import java.util.HashMap;
import libcore.content.type.MimeMap;

/* loaded from: classes2.dex */
public class MediaFile {

    @Deprecated
    private static final int FIRST_AUDIO_FILE_TYPE = 1;

    @Deprecated
    private static final int LAST_AUDIO_FILE_TYPE = 10;

    @Deprecated
    private static final HashMap<String, MediaFileType> sFileTypeMap = new HashMap<>();

    @Deprecated
    private static final HashMap<String, Integer> sFileTypeToFormatMap = new HashMap<>();
    private static final HashMap<String, Integer> sMimeTypeToFormatMap = new HashMap<>();
    private static final HashMap<Integer, String> sFormatToMimeTypeMap = new HashMap<>();
    private static final HashMap<String, String> mimeTypeToExtensionMapExt = new HashMap<>();
    private static final HashMap<String, String> extensionToMimeTypeMapExt = new HashMap<>();

    @Deprecated
    public static class MediaFileType {
        public final int fileType;
        public final String mimeType;

        MediaFileType(int fileType, String mimeType) {
            this.fileType = fileType;
            this.mimeType = mimeType;
        }
    }

    static {
        mimeTypeToExtensionMapExt.put("application/ape", "ape");
        mimeTypeToExtensionMapExt.put("application/x-expandedbook", "ebk3");
        mimeTypeToExtensionMapExt.put("application/apk_1", ModemStatusTracker.MODEM_RESET_ENABLE);
        mimeTypeToExtensionMapExt.put("application/mspowerpoint", "pptx");
        mimeTypeToExtensionMapExt.put("application/x-rar-compressed", "rar");
        mimeTypeToExtensionMapExt.put("video/x-real", "rmvb");
        mimeTypeToExtensionMapExt.put("video/mp2tp", "tp");
        mimeTypeToExtensionMapExt.put("audio/ape", "ape");
        mimeTypeToExtensionMapExt.put("audio/x-dts", "dts");
        mimeTypeToExtensionMapExt.put("audio/x-aac", "aac");
        mimeTypeToExtensionMapExt.put("audio/x-ms-asf", "wma");
        extensionToMimeTypeMapExt.put("ape", "audio/ape");
        extensionToMimeTypeMapExt.put("ebk3", "application/x-expandedbook");
        extensionToMimeTypeMapExt.put(ModemStatusTracker.MODEM_RESET_ENABLE, "application/apk_1");
        extensionToMimeTypeMapExt.put("mp1", "audio/mpeg");
        extensionToMimeTypeMapExt.put("rmvb", "video/x-real");
        extensionToMimeTypeMapExt.put("rv", "video/x-real");
        extensionToMimeTypeMapExt.put("tp", "video/mp2tp");
        extensionToMimeTypeMapExt.put("f4v", MimeTypes.VIDEO_FLV);
        extensionToMimeTypeMapExt.put("vob", MimeTypes.VIDEO_MPEG);
        extensionToMimeTypeMapExt.put("dts", "audio/x-dts");
        addFileType(12297, "audio/mpeg");
        addFileType(12296, ContentType.AUDIO_X_WAV);
        addFileType(MtpConstants.FORMAT_WMA, "audio/x-ms-wma");
        addFileType(MtpConstants.FORMAT_OGG, ContentType.AUDIO_OGG2);
        addFileType(MtpConstants.FORMAT_AAC, ContentType.AUDIO_AAC);
        addFileType(MtpConstants.FORMAT_FLAC, MediaFormat.MIMETYPE_AUDIO_FLAC);
        addFileType(12295, "audio/x-aiff");
        addFileType(MtpConstants.FORMAT_MP2, "audio/mpeg");
        addFileType(12299, MimeTypes.VIDEO_MPEG);
        addFileType(MtpConstants.FORMAT_MP4_CONTAINER, "video/mp4");
        addFileType(MtpConstants.FORMAT_3GP_CONTAINER, "video/3gpp");
        addFileType(MtpConstants.FORMAT_3GP_CONTAINER, ContentType.VIDEO_3G2);
        addFileType(12298, "video/avi");
        addFileType(MtpConstants.FORMAT_WMV, "video/x-ms-wmv");
        addFileType(12300, "video/x-ms-asf");
        addFileType(MtpConstants.FORMAT_EXIF_JPEG, "image/jpeg");
        addFileType(MtpConstants.FORMAT_GIF, ContentType.IMAGE_GIF);
        addFileType(MtpConstants.FORMAT_PNG, "image/png");
        addFileType(MtpConstants.FORMAT_BMP, ContentType.IMAGE_X_MS_BMP);
        addFileType(MtpConstants.FORMAT_HEIF, MimeTypes.IMAGE_HEIF);
        addFileType(MtpConstants.FORMAT_DNG, "image/x-adobe-dng");
        addFileType(MtpConstants.FORMAT_TIFF, "image/tiff");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-canon-cr2");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-nikon-nrw");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-sony-arw");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-panasonic-rw2");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-olympus-orf");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-pentax-pef");
        addFileType(MtpConstants.FORMAT_TIFF, "image/x-samsung-srw");
        addFileType(MtpConstants.FORMAT_TIFF_EP, "image/tiff");
        addFileType(MtpConstants.FORMAT_TIFF_EP, "image/x-nikon-nef");
        addFileType(MtpConstants.FORMAT_JP2, "image/jp2");
        addFileType(MtpConstants.FORMAT_JPX, "image/jpx");
        addFileType(MtpConstants.FORMAT_M3U_PLAYLIST, "audio/x-mpegurl");
        addFileType(MtpConstants.FORMAT_PLS_PLAYLIST, "audio/x-scpls");
        addFileType(MtpConstants.FORMAT_WPL_PLAYLIST, "application/vnd.ms-wpl");
        addFileType(MtpConstants.FORMAT_ASX_PLAYLIST, "video/x-ms-asf");
        addFileType(12292, "text/plain");
        addFileType(12293, "text/html");
        addFileType(MtpConstants.FORMAT_XML_DOCUMENT, "text/xml");
        addFileType(MtpConstants.FORMAT_MS_WORD_DOCUMENT, "application/msword");
        addFileType(MtpConstants.FORMAT_MS_WORD_DOCUMENT, "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        addFileType(MtpConstants.FORMAT_MS_EXCEL_SPREADSHEET, "application/vnd.ms-excel");
        addFileType(MtpConstants.FORMAT_MS_EXCEL_SPREADSHEET, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        addFileType(MtpConstants.FORMAT_MS_POWERPOINT_PRESENTATION, "application/vnd.ms-powerpoint");
        addFileType(MtpConstants.FORMAT_MS_POWERPOINT_PRESENTATION, "application/vnd.openxmlformats-officedocument.presentationml.presentation");
    }

    @Deprecated
    static void addFileType(String extension, int fileType, String mimeType) {
    }

    private static void addFileType(int mtpFormatCode, String mimeType) {
        if (!sMimeTypeToFormatMap.containsKey(mimeType)) {
            sMimeTypeToFormatMap.put(mimeType, Integer.valueOf(mtpFormatCode));
        }
        if (!sFormatToMimeTypeMap.containsKey(Integer.valueOf(mtpFormatCode))) {
            sFormatToMimeTypeMap.put(Integer.valueOf(mtpFormatCode), mimeType);
        }
    }

    @Deprecated
    public static boolean isAudioFileType(int fileType) {
        return false;
    }

    @Deprecated
    public static boolean isVideoFileType(int fileType) {
        return false;
    }

    @Deprecated
    public static boolean isImageFileType(int fileType) {
        return false;
    }

    @Deprecated
    public static boolean isPlayListFileType(int fileType) {
        return false;
    }

    @Deprecated
    public static boolean isDrmFileType(int fileType) {
        return false;
    }

    @Deprecated
    public static MediaFileType getFileType(String path) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isDocumentMimeType(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.media.MediaFile.isDocumentMimeType(java.lang.String):boolean");
    }

    public static boolean isExifMimeType(String mimeType) {
        return isImageMimeType(mimeType);
    }

    public static boolean isAudioMimeType(String mimeType) {
        return normalizeMimeType(mimeType).startsWith("audio/");
    }

    public static boolean isVideoMimeType(String mimeType) {
        return normalizeMimeType(mimeType).startsWith("video/");
    }

    public static boolean isImageMimeType(String mimeType) {
        return normalizeMimeType(mimeType).startsWith(MessagingMessage.IMAGE_MIME_TYPE_PREFIX);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isPlayListMimeType(java.lang.String r4) {
        /*
            java.lang.String r0 = normalizeMimeType(r4)
            int r1 = r0.hashCode()
            r2 = 0
            r3 = 1
            switch(r1) {
                case -1165508903: goto L40;
                case -979095690: goto L36;
                case -622808459: goto L2c;
                case -432766831: goto L22;
                case 264230524: goto L18;
                case 1872259501: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4a
        Le:
            java.lang.String r1 = "application/vnd.ms-wpl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r2
            goto L4b
        L18:
            java.lang.String r1 = "audio/x-mpegurl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r3
            goto L4b
        L22:
            java.lang.String r1 = "audio/mpegurl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 2
            goto L4b
        L2c:
            java.lang.String r1 = "application/vnd.apple.mpegurl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 4
            goto L4b
        L36:
            java.lang.String r1 = "application/x-mpegurl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 3
            goto L4b
        L40:
            java.lang.String r1 = "audio/x-scpls"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 5
            goto L4b
        L4a:
            r0 = -1
        L4b:
            switch(r0) {
                case 0: goto L4f;
                case 1: goto L4f;
                case 2: goto L4f;
                case 3: goto L4f;
                case 4: goto L4f;
                case 5: goto L4f;
                default: goto L4e;
            }
        L4e:
            return r2
        L4f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.media.MediaFile.isPlayListMimeType(java.lang.String):boolean");
    }

    public static boolean isDrmMimeType(String mimeType) {
        return normalizeMimeType(mimeType).equals("application/x-android-drm-fl");
    }

    public static String getFileTitle(String path) {
        int lastSlash;
        int lastSlash2 = path.lastIndexOf(47);
        if (lastSlash2 >= 0 && (lastSlash = lastSlash2 + 1) < path.length()) {
            path = path.substring(lastSlash);
        }
        int lastDot = path.lastIndexOf(46);
        if (lastDot > 0) {
            return path.substring(0, lastDot);
        }
        return path;
    }

    public static String getFileExtension(String path) {
        int lastDot;
        if (path == null || (lastDot = path.lastIndexOf(46)) < 0) {
            return null;
        }
        return path.substring(lastDot + 1);
    }

    @Deprecated
    public static int getFileTypeForMimeType(String mimeType) {
        return 0;
    }

    public static String getMimeType(String path, int formatCode) {
        String mimeType = getMimeTypeForFile(path);
        if (!"application/octet-stream".equals(mimeType)) {
            return mimeType;
        }
        return getMimeTypeForFormatCode(formatCode);
    }

    public static String getMimeTypeForFile(String path) {
        String fileExtension = getFileExtension(path);
        String mimeType = MimeMap.getDefault().guessMimeTypeFromExtension(fileExtension);
        if (mimeType == null && fileExtension != null && extensionToMimeTypeMapExt.containsKey(fileExtension)) {
            mimeType = extensionToMimeTypeMapExt.get(fileExtension);
        }
        return mimeType != null ? mimeType : "application/octet-stream";
    }

    public static String getMimeTypeForFormatCode(int formatCode) {
        String mimeType = sFormatToMimeTypeMap.get(Integer.valueOf(formatCode));
        return mimeType != null ? mimeType : "application/octet-stream";
    }

    public static int getFormatCode(String path, String mimeType) {
        int formatCode = getFormatCodeForMimeType(mimeType);
        if (formatCode != 12288) {
            return formatCode;
        }
        return getFormatCodeForFile(path);
    }

    public static int getFormatCodeForFile(String path) {
        return getFormatCodeForMimeType(getMimeTypeForFile(path));
    }

    public static int getFormatCodeForMimeType(String mimeType) {
        if (mimeType == null) {
            return 12288;
        }
        Integer value = sMimeTypeToFormatMap.get(mimeType);
        if (value != null) {
            return value.intValue();
        }
        String mimeType2 = normalizeMimeType(mimeType);
        Integer value2 = sMimeTypeToFormatMap.get(mimeType2);
        if (value2 != null) {
            return value2.intValue();
        }
        if (mimeType2.startsWith("audio/")) {
            return MtpConstants.FORMAT_UNDEFINED_AUDIO;
        }
        if (mimeType2.startsWith("video/")) {
            return MtpConstants.FORMAT_UNDEFINED_VIDEO;
        }
        if (!mimeType2.startsWith(MessagingMessage.IMAGE_MIME_TYPE_PREFIX)) {
            return 12288;
        }
        return 14336;
    }

    private static String normalizeMimeType(String mimeType) {
        MimeMap mimeMap = MimeMap.getDefault();
        String extension = mimeMap.guessExtensionFromMimeType(mimeType);
        if (extension == null && mimeTypeToExtensionMapExt.containsKey(mimeType)) {
            extension = mimeTypeToExtensionMapExt.get(mimeType);
        }
        if (extension != null) {
            String extensionMimeType = mimeMap.guessMimeTypeFromExtension(extension);
            if (extensionMimeType == null && extensionToMimeTypeMapExt.containsKey(extension)) {
                extensionMimeType = extensionToMimeTypeMapExt.get(extension);
            }
            if (extensionMimeType != null) {
                return extensionMimeType;
            }
        }
        return mimeType != null ? mimeType : "application/octet-stream";
    }
}
