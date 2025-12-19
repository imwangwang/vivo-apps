package com.vivo.media.mediaextendinfo;

import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes5.dex */
public class MEReaderRAFile extends MEReader {
    private static final String TAG = "_V_MediaExtend_ReaderRAFile";
    private RandomAccessFile mRandomAccessFile;

    protected MEReaderRAFile(String filePath, String mode) throws FileNotFoundException {
        File file = new File(filePath);
        if (!file.exists()) {
            Log.i(TAG, "<MEReaderRAFile> file not exists!");
        } else {
            this.mRandomAccessFile = new RandomAccessFile(file, mode);
        }
    }

    protected MEReaderRAFile(RandomAccessFile randomAccessFile) {
        this.mRandomAccessFile = randomAccessFile;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void seek(long position) throws IOException {
        this.mRandomAccessFile.seek(position);
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected byte[] read(int dataLength) throws IOException {
        byte[] data = new byte[dataLength];
        this.mRandomAccessFile.read(data);
        return data;
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected int read(byte[] data, int offset, int length) throws IOException {
        return this.mRandomAccessFile.read(data, offset, length);
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected long size() throws IOException {
        return this.mRandomAccessFile.length();
    }

    @Override // com.vivo.media.mediaextendinfo.MEReader
    protected void close() throws IOException {
        this.mRandomAccessFile.close();
    }
}
