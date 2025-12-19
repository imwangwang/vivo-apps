package com.vivo.base.media.common.util;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes5.dex */
public class SizedInputStream extends InputStream {
    public final InputStream vcdo;
    public long vcif;

    public SizedInputStream(InputStream inputStream, long j) {
        this.vcdo = inputStream;
        this.vcif = j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.vcdo.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) != -1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.vcif;
        if (j <= 0) {
            return -1;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        int i3 = this.vcdo.read(bArr, i, i2);
        if (i3 != -1) {
            this.vcif -= i3;
        } else if (this.vcif > 0) {
            throw new IOException("Unexpected EOF; expected " + this.vcif + " more bytes");
        }
        return i3;
    }
}
