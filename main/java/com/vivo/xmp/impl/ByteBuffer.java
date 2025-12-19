package com.vivo.xmp.impl;

import android.media.tv.SignalingDataInfo;
import com.google.android.mms.pdu.CharacterSets;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes5.dex */
public class ByteBuffer {
    public byte[] vcdo;
    public String vcfor;
    public int vcif;

    public ByteBuffer(int i) {
        this.vcfor = null;
        this.vcdo = new byte[i];
        this.vcif = 0;
    }

    public void append(byte b) {
        int i = this.vcif + 1;
        byte[] bArr = this.vcdo;
        if (i > bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            this.vcdo = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        byte[] bArr3 = this.vcdo;
        int i2 = this.vcif;
        this.vcif = i2 + 1;
        bArr3[i2] = b;
    }

    public byte byteAt(int i) {
        if (i < this.vcif) {
            return this.vcdo[i];
        }
        throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
    }

    public int charAt(int i) {
        if (i < this.vcif) {
            return this.vcdo[i] & 255;
        }
        throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
    }

    public InputStream getByteStream() {
        return new ByteArrayInputStream(this.vcdo, 0, this.vcif);
    }

    public String getEncoding() {
        if (this.vcfor == null) {
            int i = this.vcif;
            if (i < 2) {
                this.vcfor = SignalingDataInfo.CONTENT_ENCODING_UTF_8;
            } else {
                byte[] bArr = this.vcdo;
                byte b = bArr[0];
                if (b != 0) {
                    int i2 = b & 255;
                    if (i2 < 128) {
                        if (bArr[1] != 0) {
                            this.vcfor = SignalingDataInfo.CONTENT_ENCODING_UTF_8;
                        } else if (i < 4 || bArr[2] != 0) {
                            this.vcfor = CharacterSets.MIMENAME_UTF_16LE;
                        } else {
                            this.vcfor = CharacterSets.MIMENAME_UTF_32LE;
                        }
                    } else if (i2 == 239) {
                        this.vcfor = SignalingDataInfo.CONTENT_ENCODING_UTF_8;
                    } else if (i2 != 254 && i >= 4 && bArr[2] == 0) {
                        this.vcfor = CharacterSets.MIMENAME_UTF_32;
                    } else {
                        this.vcfor = "UTF-16";
                    }
                } else if (i < 4 || bArr[1] != 0) {
                    this.vcfor = CharacterSets.MIMENAME_UTF_16BE;
                } else if ((bArr[2] & 255) == 254 && (bArr[3] & 255) == 255) {
                    this.vcfor = CharacterSets.MIMENAME_UTF_32BE;
                } else {
                    this.vcfor = CharacterSets.MIMENAME_UTF_32;
                }
            }
        }
        return this.vcfor;
    }

    public int length() {
        return this.vcif;
    }

    public void append(byte[] bArr, int i, int i2) {
        int i3 = this.vcif + i2;
        byte[] bArr2 = this.vcdo;
        if (i3 > bArr2.length) {
            byte[] bArr3 = new byte[bArr2.length * 2];
            this.vcdo = bArr3;
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        }
        System.arraycopy(bArr, i, this.vcdo, this.vcif, i2);
        this.vcif += i2;
    }

    public ByteBuffer(byte[] bArr) {
        this.vcfor = null;
        this.vcdo = bArr;
        this.vcif = bArr.length;
    }

    public void append(byte[] bArr) {
        append(bArr, 0, bArr.length);
    }

    public void append(ByteBuffer byteBuffer) {
        append(byteBuffer.vcdo, 0, byteBuffer.vcif);
    }

    public ByteBuffer(byte[] bArr, int i) {
        this.vcfor = null;
        if (i <= bArr.length) {
            this.vcdo = bArr;
            this.vcif = i;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Valid length exceeds the buffer length.");
    }

    public ByteBuffer(InputStream inputStream) throws IOException {
        this.vcfor = null;
        this.vcif = 0;
        this.vcdo = new byte[16384];
        while (true) {
            int i = inputStream.read(this.vcdo, this.vcif, 16384);
            if (i <= 0) {
                return;
            }
            int i2 = this.vcif + i;
            this.vcif = i2;
            if (i != 16384) {
                return;
            }
            int i3 = i2 + 16384;
            byte[] bArr = this.vcdo;
            if (i3 > bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                this.vcdo = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
    }

    public ByteBuffer(byte[] bArr, int i, int i2) {
        this.vcfor = null;
        if (i2 <= bArr.length - i) {
            byte[] bArr2 = new byte[i2];
            this.vcdo = bArr2;
            System.arraycopy(bArr, i, bArr2, 0, i2);
            this.vcif = i2;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Valid length exceeds the buffer length.");
    }
}
