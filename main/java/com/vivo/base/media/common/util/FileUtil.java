package com.vivo.base.media.common.util;

import android.content.Context;
import android.os.FileUtils;
import android.os.SystemClock;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class FileUtil {
    public static final Pattern vcdo = Pattern.compile("%([A-Fa-f0-9]{2})");

    public static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
            }
        }
    }

    public static long copyFile(String str, String str2) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        if (str2 == null || str == null || !new File(str).exists()) {
            return 0L;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                fileOutputStream = new FileOutputStream(str2, true);
            } catch (Exception e) {
                e = e;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        try {
            long jCopyFile = copyFile(fileInputStream, fileOutputStream);
            closeSilently(fileInputStream);
            closeSilently(fileOutputStream);
            return jCopyFile;
        } catch (Exception e3) {
            fileOutputStream2 = fileOutputStream;
            e = e3;
            try {
                Logger.e("FileUtil", "write failed, outFilePath:" + str2 + " e:" + e);
                closeSilently(fileInputStream);
                closeSilently(fileOutputStream2);
                return 0L;
            } catch (Throwable th4) {
                th = th4;
                closeSilently(fileInputStream);
                closeSilently(fileOutputStream2);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            closeSilently(fileInputStream);
            closeSilently(fileOutputStream2);
            throw th;
        }
    }

    public static long copyInternalUserspace(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += i;
        }
    }

    public static long copyToFile(InputStream inputStream, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (inputStream == null || str == null) {
            return 0L;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str, true);
        } catch (IOException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        try {
            long jCopyFile = copyFile(inputStream, fileOutputStream);
            closeSilently(fileOutputStream);
            return jCopyFile;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            try {
                Logger.e("FileUtil", "copyToFile failed, e:" + e);
                closeSilently(fileOutputStream2);
                return 0L;
            } catch (Throwable th2) {
                th = th2;
                closeSilently(fileOutputStream2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            closeSilently(fileOutputStream2);
            throw th;
        }
    }

    public static File createTempDirectory(Context context, String str) throws IOException {
        File fileCreateTempFile = createTempFile(context, str);
        fileCreateTempFile.delete();
        fileCreateTempFile.mkdir();
        return fileCreateTempFile;
    }

    public static File createTempFile(Context context, String str) throws IOException {
        return File.createTempFile(str, null, (File) Assertions.checkNotNull(context.getCacheDir()));
    }

    public static String escapeFileName(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            switch (str.charAt(i3)) {
                case '\"':
                case '%':
                case '*':
                case '/':
                case ':':
                case '<':
                case '>':
                case '?':
                case '\\':
                case '|':
                    i2++;
                    break;
            }
        }
        if (i2 == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder((i2 * 2) + length);
        while (i2 > 0) {
            int i4 = i + 1;
            char cCharAt = str.charAt(i);
            switch (cCharAt) {
                case '\"':
                case '%':
                case '*':
                case '/':
                case ':':
                case '<':
                case '>':
                case '?':
                case '\\':
                case '|':
                    sb.append('%').append(Integer.toHexString(cCharAt));
                    i2--;
                    break;
                default:
                    sb.append(cCharAt);
                    break;
            }
            i = i4;
        }
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    public static void recursiveDelete(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                recursiveDelete(file2);
            }
        }
        file.delete();
    }

    public static String unescapeFileName(String str) {
        int length = str.length();
        int iEnd = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) == '%') {
                i++;
            }
        }
        if (i == 0) {
            return str;
        }
        int i3 = length - (i * 2);
        StringBuilder sb = new StringBuilder(i3);
        Matcher matcher = vcdo.matcher(str);
        while (i > 0 && matcher.find()) {
            sb.append((CharSequence) str, iEnd, matcher.start()).append((char) Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)), 16));
            iEnd = matcher.end();
            i--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i3) {
            return null;
        }
        return sb.toString();
    }

    public static long copyInternalUserspace(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        SizedInputStream sizedInputStream = new SizedInputStream(inputStream, j);
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int i = sizedInputStream.read(bArr);
            if (i == -1) {
                return j2;
            }
            outputStream.write(bArr, 0, i);
            j2 += i;
        }
    }

    public static long copyFile(InputStream inputStream, OutputStream outputStream) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            try {
                long jCopy = FileUtils.copy(inputStream, outputStream);
                Logger.v("FileUtil", "copyFile cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, size:" + jCopy);
                return jCopy;
            } catch (IOException e) {
                Logger.e("FileUtil", "copyFile failed, e:" + e);
                Logger.v("FileUtil", "copyFile cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, size:0");
                return 0L;
            }
        } catch (Throwable th) {
            Logger.v("FileUtil", "copyFile cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, size:0");
            throw th;
        }
    }
}
