package com.vivo.base.extractor;

import android.media.MediaFormat;
import android.system.ErrnoException;
import com.vivo.base.media.common.Metadata;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public interface Extractor {
    boolean advance();

    <T extends Metadata> T getMetadata();

    int getSampleFlags();

    long getSampleSize();

    long getSampleTime();

    int getSampleTrackIndex();

    int getTrackCount();

    MediaFormat getTrackFormat(int i);

    int readSampleData(ByteBuffer byteBuffer, int i);

    void release();

    void seekTo(long j, int i);

    void selectTrack(int i);

    boolean setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IOException;

    boolean setDataSource(String str) throws IOException, ErrnoException;

    void unselectTrack(int i);
}
