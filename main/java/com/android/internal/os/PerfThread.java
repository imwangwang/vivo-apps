package com.android.internal.os;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes5.dex */
public final class PerfThread extends HandlerThread {
    private static Handler sHandler;
    private static PerfThread sInstance;

    private PerfThread() {
        super("vivo.PerfThread", -4);
    }

    private static void ensureThreadLocked() {
        if (sInstance == null) {
            sInstance = new PerfThread();
            sInstance.start();
            sHandler = new Handler(sInstance.getLooper());
        }
    }

    public static PerfThread get() {
        PerfThread perfThread;
        synchronized (PerfThread.class) {
            ensureThreadLocked();
            perfThread = sInstance;
        }
        return perfThread;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (PerfThread.class) {
            ensureThreadLocked();
            handler = sHandler;
        }
        return handler;
    }
}
