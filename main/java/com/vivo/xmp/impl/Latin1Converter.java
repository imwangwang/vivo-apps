package com.vivo.xmp.impl;

import android.media.tv.SignalingDataInfo;
import com.android.net.module.util.NetworkStackConstants;
import java.io.UnsupportedEncodingException;

/* loaded from: classes5.dex */
public class Latin1Converter {
    public static ByteBuffer convert(ByteBuffer byteBuffer) {
        if (!SignalingDataInfo.CONTENT_ENCODING_UTF_8.equals(byteBuffer.getEncoding())) {
            return byteBuffer;
        }
        byte[] bArr = new byte[8];
        ByteBuffer byteBuffer2 = new ByteBuffer((byteBuffer.length() * 4) / 3);
        int i = 0;
        char c = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < byteBuffer.length()) {
            int iCharAt = byteBuffer.charAt(i);
            if (c != 11) {
                if (iCharAt < 127) {
                    byteBuffer2.append((byte) iCharAt);
                } else if (iCharAt >= 192) {
                    i2 = -1;
                    for (int i4 = iCharAt; i2 < 8 && (i4 & 128) == 128; i4 <<= 1) {
                        i2++;
                    }
                    bArr[i3] = (byte) iCharAt;
                    i3++;
                    c = 11;
                } else {
                    byteBuffer2.append(vcdo((byte) iCharAt));
                }
            } else if (i2 <= 0 || (iCharAt & 192) != 128) {
                byteBuffer2.append(vcdo(bArr[0]));
                i -= i3;
                c = 0;
                i3 = 0;
            } else {
                int i5 = i3 + 1;
                bArr[i3] = (byte) iCharAt;
                i2--;
                if (i2 == 0) {
                    byteBuffer2.append(bArr, 0, i5);
                    c = 0;
                    i3 = 0;
                } else {
                    i3 = i5;
                }
            }
            i++;
        }
        if (c == 11) {
            for (int i6 = 0; i6 < i3; i6++) {
                byteBuffer2.append(vcdo(bArr[i6]));
            }
        }
        return byteBuffer2;
    }

    public static byte[] vcdo(byte b) {
        int i = b & 255;
        if (i >= 128) {
            try {
                return (i == 129 || i == 141 || i == 143 || i == 144 || i == 157) ? new byte[]{NetworkStackConstants.TCPHDR_URG} : new String(new byte[]{b}, "cp1252").getBytes(SignalingDataInfo.CONTENT_ENCODING_UTF_8);
            } catch (UnsupportedEncodingException e) {
            }
        }
        return new byte[]{b};
    }
}
