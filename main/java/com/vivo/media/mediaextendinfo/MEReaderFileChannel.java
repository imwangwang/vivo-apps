package com.vivo.media.mediaextendinfo;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes5.dex */
public class MEReaderFileChannel extends MEReader {
    private static final String TAG = "_V_MediaExtend_ReaderFileChannel";
    private FileChannel mFileChannel;

    protected MEReaderFileChannel(FileInputStream fileInputStream) throws NullPointerException {
        if (fileInputStream == null) {
            throw new NullPointerException();
        }
        this.mFileChannel = fileInputStream.getChannel();
    }

    protected MEReaderFileChannel(FileChannel fileChannel) throws NullPointerException {
        if (fileChannel == null) {
            throw new NullPointerException();
        }
        this.mFileChannel = fileChannel;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void seek(long position) throws IOException {
        this.mFileChannel.position(position);
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected byte[] read(int dataLength) throws IOException {
        ByteBuffer byteBuffer = ByteBuffer.allocate(dataLength);
        this.mFileChannel.read(byteBuffer);
        byte[] data = byteBuffer.array();
        return data;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected int read(byte[] data, int offset, int length) throws IOException {
        ByteBuffer byteBuffer = ByteBuffer.allocate(length);
        this.mFileChannel.read(byteBuffer);
        byte[] temp = byteBuffer.array();
        System.arraycopy(temp, 0, data, offset, temp.length);
        return temp.length;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected long size() throws IOException {
        return this.mFileChannel.size();
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void close() throws IOException {
        this.mFileChannel.close();
    }
}
