package android.media;

import java.io.FileDescriptor;
import java.io.IOException;

/* loaded from: classes2.dex */
public interface IVivoMediaPlayer {
    void dummy();

    boolean isInVivoZenMode();

    void resetEx();

    void setDataSourceEx(FileDescriptor fileDescriptor, long j, long j2) throws IOException;

    boolean start();

    public interface IVivoMediaPlayerExport {
        IVivoMediaPlayer getIVivoMediaPlayerInstance();

        default void dummyExport() {
            if (getIVivoMediaPlayerInstance() != null) {
                getIVivoMediaPlayerInstance().dummy();
            }
        }
    }
}
