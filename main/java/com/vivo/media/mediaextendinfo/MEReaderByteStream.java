package com.vivo.media.mediaextendinfo;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes5.dex */
public class MEReaderByteStream extends MEReader {
    private static final String TAG = "_V_MediaExtend_MEReaderByteStream";
    private int mCount;
    private byte[] mDataBuff;
    private int mPosition;

    protected MEReaderByteStream(ByteArrayInputStream byteArrayInputStream) throws NullPointerException {
        if (byteArrayInputStream == null) {
            throw new NullPointerException();
        }
        this.mDataBuff = new byte[byteArrayInputStream.available()];
        try {
            byteArrayInputStream.mark(0);
            byteArrayInputStream.read(this.mDataBuff);
            byteArrayInputStream.reset();
        } catch (IOException e) {
            Log.e(TAG, "create MEReaderByteStream error " + e);
        }
        this.mPosition = 0;
        this.mCount = this.mDataBuff.length;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void seek(long position) throws IOException {
        if (position >= this.mCount) {
            throw new IndexOutOfBoundsException();
        }
        this.mPosition = (int) position;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected byte[] read(int dataLength) throws IOException {
        int readLength = dataLength;
        if (this.mPosition + dataLength > this.mCount) {
            readLength = this.mCount - this.mPosition;
            Log.w(TAG, "read length bigger than available read length");
        }
        byte[] data = new byte[readLength];
        System.arraycopy(this.mDataBuff, this.mPosition, data, 0, readLength);
        this.mPosition += readLength;
        return data;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected int read(byte[] data, int offset, int length) throws IOException {
        if (data == null) {
            throw new NullPointerException();
        }
        if (offset < 0 || length < 0 || length > data.length - offset) {
            throw new IndexOutOfBoundsException();
        }
        if (length == 0) {
            return 0;
        }
        int readLength = length;
        if (this.mPosition + length > this.mCount) {
            readLength = this.mCount - this.mPosition;
            Log.w(TAG, "read length bigger than available read length");
        }
        System.arraycopy(this.mDataBuff, this.mPosition, data, offset, readLength);
        this.mPosition += readLength;
        return readLength;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected long size() throws IOException {
        return this.mDataBuff.length;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void close() throws IOException {
    }
}
