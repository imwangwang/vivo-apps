package android.view;

import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.os.Trace;

/* loaded from: classes4.dex */
public final class InputCallbacksInjector {
    private int mFrameFlags = 0;
    private static final long INTERVAL_PERIOD = SystemProperties.getInt("persist.view.input.period", 300);
    private static final long INTERVAL_DEPT_NANOS = 1000000000 / INTERVAL_PERIOD;

    interface Callback {
        void doInputCallback(long j);
    }

    public void scheduleInputCallbacks(long frameTimeNanos, long frameIntervalNanos, Handler handler, final Callback callback) {
        if (!isVsyncImmediately() || handler == null) {
            return;
        }
        for (long intervalNanos = INTERVAL_DEPT_NANOS; intervalNanos <= frameIntervalNanos - (INTERVAL_DEPT_NANOS / 4); intervalNanos += INTERVAL_DEPT_NANOS) {
            Message message = Message.obtain();
            message.setCallback(new Runnable() { // from class: android.view.InputCallbacksInjector$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    InputCallbacksInjector.lambda$scheduleInputCallbacks$0(callback);
                }
            });
            message.setAsynchronous(true);
            if (handler != null) {
                handler.sendMessageAtTime(message, (frameTimeNanos + intervalNanos) / 1000000);
            }
        }
    }

    static /* synthetic */ void lambda$scheduleInputCallbacks$0(Callback callback) {
        Trace.traceBegin(8L, String.format("Choreographer#II", new Object[0]));
        callback.doInputCallback(INTERVAL_DEPT_NANOS);
        Trace.traceEnd(8L);
    }

    public boolean useFrameTime(int frameFlags) {
        this.mFrameFlags = frameFlags;
        return !isVsyncImmediately();
    }

    private boolean isVsyncImmediately() {
        return this.mFrameFlags != 0 && (this.mFrameFlags & 2048) > 0;
    }
}
