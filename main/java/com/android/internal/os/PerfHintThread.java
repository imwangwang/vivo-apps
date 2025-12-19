package com.android.internal.os;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes5.dex */
public class PerfHintThread extends HandlerThread {
    private static Handler sHandler;
    private static PerfHintThread sInstance;

    private PerfHintThread() {
        super("vivo.PerfHintThread", -4);
    }

    private static void ensureThreadLocked() {
        if (sInstance == null) {
            sInstance = new PerfHintThread();
            sInstance.start();
            sHandler = new Handler(sInstance.getLooper());
        }
    }

    public static PerfHintThread get() {
        PerfHintThread perfHintThread;
        synchronized (PerfHintThread.class) {
            ensureThreadLocked();
            perfHintThread = sInstance;
        }
        return perfHintThread;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (PerfHintThread.class) {
            ensureThreadLocked();
            handler = sHandler;
        }
        return handler;
    }
}
