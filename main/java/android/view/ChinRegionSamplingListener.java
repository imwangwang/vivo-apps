package android.view;

import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public abstract class ChinRegionSamplingListener {
    private final Executor mExecutor;
    public long mNativeListener = nativeCreate(this);

    private static native long nativeCreate(ChinRegionSamplingListener chinRegionSamplingListener);

    private static native void nativeDestroy(long j);

    public abstract void onSampleCollected(int i, int i2);

    public ChinRegionSamplingListener(Executor executor) {
        this.mExecutor = executor;
    }

    public void destroy() {
        if (this.mNativeListener == 0) {
            return;
        }
        nativeDestroy(this.mNativeListener);
        this.mNativeListener = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            destroy();
        } finally {
            super.finalize();
        }
    }

    private static void dispatchOnSampleCollected(final ChinRegionSamplingListener listener, final int type, final int color) {
        listener.mExecutor.execute(new Runnable() { // from class: android.view.ChinRegionSamplingListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.onSampleCollected(type, color);
            }
        });
    }
}
