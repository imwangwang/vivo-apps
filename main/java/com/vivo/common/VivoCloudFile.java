package com.vivo.common;

import android.media.tv.SignalingDataInfo;
import android.os.FileUtils;
import android.security.keystore.KeyProperties;
import android.telecom.Logging.Session;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes5.dex */
public class VivoCloudFile {
    private static final long MAX_SIZE = 1048576;
    private static final int RESERVED_SPACE = 104857600;
    private static final String ROOT_DIR = "/data/logData/modules/";
    private static final String TAG = ToolUtils.makeTag("CloudFile");

    public static void setMaxSize(long size) {
    }

    public static final String write(int moduleId, int extype, int subtype, String content) throws IOException {
        if (ToolUtils.isEmpty(content)) {
            return "-1";
        }
        if (checkDir(moduleId) < 0) {
            return "-2";
        }
        try {
            byte[] buff = content.getBytes(Charset.forName(SignalingDataInfo.CONTENT_ENCODING_UTF_8));
            if (buff.length > 1048576) {
                return "-3";
            }
            StringBuffer fn = new StringBuffer();
            fn.append(extype).append(Session.SESSION_SEPARATION_CHAR_CHILD);
            fn.append(subtype).append(Session.SESSION_SEPARATION_CHAR_CHILD);
            fn.append(computeStrHash(content));
            fn.append("@").append(System.currentTimeMillis()).append(".info");
            File targetFile = new File(ROOT_DIR + moduleId, fn.toString());
            OutputStream fos = null;
            try {
                try {
                    fos = new BufferedOutputStream(new FileOutputStream(targetFile));
                    fos.write(buff);
                    fos.flush();
                    FileUtils.setPermissions(targetFile, 511, -1, -1);
                    String absolutePath = targetFile.getAbsolutePath();
                    fos.close();
                    return absolutePath;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                if (fos != null) {
                    fos.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return null;
        }
    }

    public static final String write(int moduleId, String extype, String subtype, String content) throws IOException {
        if (ToolUtils.isEmpty(content)) {
            return "-1";
        }
        if (checkDir(moduleId) < 0) {
            return "-2";
        }
        try {
            byte[] buff = content.getBytes(Charset.forName(SignalingDataInfo.CONTENT_ENCODING_UTF_8));
            if (buff.length > 1048576) {
                return "-3";
            }
            StringBuffer fn = new StringBuffer();
            fn.append(extype).append(Session.SESSION_SEPARATION_CHAR_CHILD);
            fn.append(subtype).append(Session.SESSION_SEPARATION_CHAR_CHILD);
            fn.append(computeStrHash(content));
            fn.append("@").append(System.currentTimeMillis()).append(".info");
            File targetFile = new File(ROOT_DIR + moduleId, fn.toString());
            OutputStream fos = null;
            try {
                try {
                    fos = new BufferedOutputStream(new FileOutputStream(targetFile));
                    fos.write(buff);
                    fos.flush();
                    FileUtils.setPermissions(targetFile, 511, -1, -1);
                    String absolutePath = targetFile.getAbsolutePath();
                    fos.close();
                    return absolutePath;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                if (fos != null) {
                    fos.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return null;
        }
    }

    public static String computeStrHash(String content) throws NoSuchAlgorithmException {
        MessageDigest complete = MessageDigest.getInstance(KeyProperties.DIGEST_MD5);
        complete.update(content.getBytes());
        StringBuilder sb = new StringBuilder();
        byte[] bArrDigest = complete.digest();
        for (int i = 0; i < bArrDigest.length; i++) {
            int i2 = bArrDigest[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }

    private static int checkDir(int moduleId) {
        File dataDir = new File("/data");
        if (dataDir.getFreeSpace() <= 104857600) {
            return -1;
        }
        File modulesDir = new File(ROOT_DIR);
        if (!modulesDir.exists() && !modulesDir.mkdir()) {
            return -1;
        }
        if (modulesDir.isFile() && modulesDir.delete() && !modulesDir.mkdir()) {
            return -1;
        }
        File modulesDir2 = new File(ROOT_DIR);
        FileUtils.setPermissions(modulesDir2, 511, -1, -1);
        deleteOldDir(modulesDir2);
        File moduleDir = new File(ROOT_DIR, String.valueOf(moduleId));
        if (!moduleDir.exists()) {
            if (!moduleDir.mkdir()) {
                return -1;
            }
        } else {
            deleteOldFile(moduleDir, 1048576L);
        }
        return FileUtils.setPermissions(moduleDir, 511, -1, -1);
    }

    private static void deleteOldDir(File file) {
        File[] files = file.listFiles();
        if (files == null) {
            return;
        }
        long size = 0;
        long modifyTime = Long.MAX_VALUE;
        File oldFile = null;
        for (File f : files) {
            if (!f.isDirectory()) {
                f.delete();
            } else {
                if (f.lastModified() < modifyTime) {
                    oldFile = f;
                    modifyTime = f.lastModified();
                }
                File[] tmpFiles = f.listFiles();
                if (tmpFiles == null || tmpFiles.length <= 0) {
                    f.delete();
                } else {
                    for (File t : tmpFiles) {
                        if (t.isFile()) {
                            size += t.length();
                        } else {
                            f.delete();
                        }
                    }
                }
            }
        }
        if (size >= 1048576 && oldFile != null) {
            File[] files2 = oldFile.listFiles();
            if (files2 != null) {
                for (File file2 : files2) {
                    file2.delete();
                }
            }
            oldFile.delete();
        }
    }

    private static void deleteOldFile(File file, long maxSize) {
        File[] files = file.listFiles();
        if (files == null) {
            return;
        }
        long size = 0;
        for (File f : files) {
            if (f.isFile()) {
                size += f.length();
            } else {
                f.delete();
            }
        }
        if (size >= maxSize) {
            File oldFile = null;
            long modifyTime = Long.MAX_VALUE;
            for (File f2 : files) {
                if (f2.lastModified() < modifyTime) {
                    oldFile = f2;
                    modifyTime = f2.lastModified();
                }
            }
            if (oldFile != null) {
                oldFile.delete();
            }
        }
    }
}
