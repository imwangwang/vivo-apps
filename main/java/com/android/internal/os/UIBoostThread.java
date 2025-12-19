package com.android.internal.os;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import java.io.FileWriter;
import java.io.IOException;
import libcore.io.IoUtils;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public final class UIBoostThread extends HandlerThread {
    private static Handler sHandler;
    private static UIBoostThread sInstance;

    private UIBoostThread() {
        super("vivo.UIBoostThread", -4);
    }

    public void systemReady(Context ctx) {
        sHandler.post(new Runnable() { // from class: com.android.internal.os.UIBoostThread$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UIBoostThread.setSvpThread(Process.myTid());
            }
        });
    }

    private static void ensureThreadLocked() {
        if (sInstance == null) {
            sInstance = new UIBoostThread();
            sInstance.start();
            sHandler = new Handler(sInstance.getLooper());
        }
    }

    public static UIBoostThread get() {
        UIBoostThread uIBoostThread;
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (UIBoostThread.class) {
            ensureThreadLocked();
            uIBoostThread = sInstance;
        }
        return uIBoostThread;
    }

    public static Handler getHandler() {
        Handler handler;
        if (sInstance != null) {
            return sHandler;
        }
        synchronized (UIBoostThread.class) {
            ensureThreadLocked();
            handler = sHandler;
        }
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setSvpThread(int tid) {
        FileWriter fileWriter = null;
        try {
            try {
                String svp = tid + " 1 4";
                fileWriter = new FileWriter("/sys/rsc/rsc_svp");
                fileWriter.write(svp);
                fileWriter.close();
            } catch (IOException e) {
                VSlog.w("UIBoostThread", "Failed to write to /sys/rsc/rsc_svp", e);
            }
        } finally {
            IoUtils.closeQuietly(fileWriter);
        }
    }
}
