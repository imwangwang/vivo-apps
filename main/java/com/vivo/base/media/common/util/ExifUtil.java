package com.vivo.base.media.common.util;

import android.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes5.dex */
public class ExifUtil {
    public static boolean xmpPartOfExif(byte[] bArr) throws IOException {
        return new ExifInterface(new ByteArrayInputStream(bArr), 1).hasAttribute(ExifInterface.TAG_XMP);
    }
}
