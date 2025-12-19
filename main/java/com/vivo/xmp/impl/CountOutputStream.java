package com.vivo.xmp.impl;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes5.dex */
public final class CountOutputStream extends OutputStream {
    public final OutputStream vcdo;
    public int vcif = 0;

    public CountOutputStream(OutputStream outputStream) {
        this.vcdo = outputStream;
    }

    public int getBytesWritten() {
        return this.vcif;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.vcdo.write(bArr, i, i2);
        this.vcif += i2;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.vcdo.write(bArr);
        this.vcif += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.vcdo.write(i);
        this.vcif++;
    }
}
