package com.vivo.adapter.cpuinfo;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes5.dex */
public abstract class AbsCpuInfo {
    protected final int DEFAULT_INVALID_VALUE_INT = 0;
    protected final long DEFAULT_INVALID_VALUE_LONG = 0;
    protected int mCpuNumber = 0;
    protected long mMaxCpuRate = 0;
    protected String mDisplayMaxCpuRate = null;
    protected String mCpuType = null;

    public abstract int getCPUCoreNumber();

    public abstract String getCpuModel(Context context);

    public abstract String getDisplayMaxCpuRate();

    public abstract long getMaxCpuRate();

    protected abstract void init();

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0028 -> B:26:0x0038). Please report as a decompilation issue!!! */
    protected String readFileFirstLine(String path) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        String line = null;
        BufferedReader br = null;
        try {
            try {
                try {
                    br = new BufferedReader(new FileReader(file));
                    line = br.readLine();
                    br.close();
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (br != null) {
                        br.close();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return line;
        } catch (Throwable th) {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }
}
