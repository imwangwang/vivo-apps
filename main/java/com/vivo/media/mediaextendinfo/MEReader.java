package com.vivo.media.mediaextendinfo;

import java.io.IOException;

/* loaded from: classes5.dex */
public abstract class MEReader {
    protected abstract void close() throws IOException;

    protected abstract int read(byte[] bArr, int i, int i2) throws IOException;

    protected abstract byte[] read(int i) throws IOException;

    protected abstract void seek(long j) throws IOException;

    protected abstract long size() throws IOException;
}
