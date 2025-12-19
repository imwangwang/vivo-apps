package com.vivo.media.mediaextendinfo;

import com.android.internal.content.NativeLibraryHelper;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Random;
import java.util.UUID;

/* loaded from: classes5.dex */
public class Utils {
    protected static MEReader getMEReader(InputStream inputStream) throws Exception {
        if (inputStream instanceof FileInputStream) {
            return new MEReaderFileChannel((FileInputStream) inputStream);
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return new MEReaderByteStream((ByteArrayInputStream) inputStream);
        }
        throw new Exception("current InputStream unSupport");
    }

    public static String getLivePhotoHashCode() {
        String uuid = UUID.randomUUID().toString().replace(NativeLibraryHelper.CLEAR_ABI_OVERRIDE, "");
        if (uuid.length() >= 28) {
            return uuid.substring(0, 28);
        }
        return String.format("%-28s", uuid).replace(' ', '0');
    }

    public static String generateRandomString(int length) {
        StringBuilder randomString = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length());
            randomString.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(randomIndex));
        }
        return randomString.toString();
    }
}
