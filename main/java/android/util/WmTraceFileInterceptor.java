package android.util;

import java.io.File;

/* loaded from: classes4.dex */
public class WmTraceFileInterceptor {
    private final File originFile;

    public WmTraceFileInterceptor(File file) {
        this.originFile = file;
    }

    public File getTmpFile() {
        return this.originFile;
    }

    public void interceptStopTrace() {
    }
}
