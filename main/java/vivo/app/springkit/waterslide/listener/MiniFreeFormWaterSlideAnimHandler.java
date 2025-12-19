package vivo.app.springkit.waterslide.listener;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;

/* loaded from: classes5.dex */
public class MiniFreeFormWaterSlideAnimHandler {
    private static long FRAME_DELAY_MS = 16;
    public static volatile MiniFreeFormWaterSlideAnimHandler sAnimHandler;
    private int action;
    private boolean isStartUpdate = false;
    private AnimUpdateDispatcher mDispatcher = new AnimUpdateDispatcher();
    private AnimUpdateProvider mProvider;
    private OnUpdateHandlerListener mUpdateListener;
    private int x;
    private int y;

    public void setValue(int x, int y, int action) {
        this.x = x;
        this.y = y;
        this.action = action;
    }

    public void addUpdateListener(OnUpdateHandlerListener listener) {
        this.mUpdateListener = listener;
    }

    public void removeUpdateListener() {
        this.mUpdateListener = null;
    }

    public OnUpdateHandlerListener getUpdateListener() {
        return this.mUpdateListener;
    }

    void animUpdateListenerInternal() {
        if (this.mUpdateListener != null) {
            this.mUpdateListener.onUpdate(this.x, this.y, this.action);
        }
    }

    public static MiniFreeFormWaterSlideAnimHandler getInstance() {
        if (sAnimHandler == null) {
            synchronized (MiniFreeFormWaterSlideAnimHandler.class) {
                if (sAnimHandler == null) {
                    sAnimHandler = new MiniFreeFormWaterSlideAnimHandler();
                }
            }
        }
        return sAnimHandler;
    }

    public void startUpdate() {
        if (!this.isStartUpdate) {
            this.isStartUpdate = true;
            getProvider().postCallback();
        }
    }

    public void endUpdate() {
        if (this.isStartUpdate) {
            this.isStartUpdate = false;
        }
    }

    class AnimUpdateDispatcher {
        AnimUpdateDispatcher() {
        }

        void dispatchAnimUpdate() {
            if (MiniFreeFormWaterSlideAnimHandler.this.isStartUpdate) {
                MiniFreeFormWaterSlideAnimHandler.this.animUpdateListenerInternal();
                MiniFreeFormWaterSlideAnimHandler.this.getProvider().postCallback();
            }
        }
    }

    public void setProvider(int rate) {
        setRefreshRate(rate);
        this.mProvider = new AnimUpdateProvider14(this.mDispatcher);
    }

    AnimUpdateProvider getProvider() {
        if (this.mProvider == null) {
            this.mProvider = new AnimUpdateProvider16(this.mDispatcher);
        }
        return this.mProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class AnimUpdateProvider16 extends AnimUpdateProvider {
        private final Choreographer mChoreographer;
        private final Choreographer.FrameCallback mChoreographerCallback;

        AnimUpdateProvider16(AnimUpdateDispatcher dispatcher) {
            super(dispatcher);
            this.mChoreographer = Choreographer.getInstance();
            this.mChoreographerCallback = new Choreographer.FrameCallback() { // from class: vivo.app.springkit.waterslide.listener.MiniFreeFormWaterSlideAnimHandler$AnimUpdateProvider16$$ExternalSyntheticLambda0
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    this.f$0.lambda$new$0(j);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(long frameTimeNanos) {
            this.mDispatcher.dispatchAnimUpdate();
        }

        @Override // vivo.app.springkit.waterslide.listener.MiniFreeFormWaterSlideAnimHandler.AnimUpdateProvider
        void postCallback() {
            this.mChoreographer.postFrameCallback(this.mChoreographerCallback);
        }
    }

    public static class AnimUpdateProvider14 extends AnimUpdateProvider {
        private final Handler mHandler;
        long mLastFrameTime;
        private final Runnable mRunnable;

        AnimUpdateProvider14(AnimUpdateDispatcher dispatcher) {
            super(dispatcher);
            this.mLastFrameTime = -1L;
            this.mRunnable = new Runnable() { // from class: vivo.app.springkit.waterslide.listener.MiniFreeFormWaterSlideAnimHandler$AnimUpdateProvider14$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$new$0();
                }
            };
            this.mHandler = new Handler(Looper.myLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() {
            this.mLastFrameTime = SystemClock.uptimeMillis();
            this.mDispatcher.dispatchAnimUpdate();
        }

        @Override // vivo.app.springkit.waterslide.listener.MiniFreeFormWaterSlideAnimHandler.AnimUpdateProvider
        void postCallback() {
            long delay = MiniFreeFormWaterSlideAnimHandler.FRAME_DELAY_MS - (SystemClock.uptimeMillis() - this.mLastFrameTime);
            this.mHandler.postDelayed(this.mRunnable, Math.max(delay, 0L));
        }
    }

    static abstract class AnimUpdateProvider {
        final AnimUpdateDispatcher mDispatcher;

        abstract void postCallback();

        AnimUpdateProvider(AnimUpdateDispatcher dispatcher) {
            this.mDispatcher = dispatcher;
        }
    }

    private void setRefreshRate(int rate) {
        switch (rate) {
            case 30:
                FRAME_DELAY_MS = 33L;
                break;
            case 60:
                FRAME_DELAY_MS = 16L;
                break;
            case 72:
                FRAME_DELAY_MS = 13L;
                break;
            case 90:
                FRAME_DELAY_MS = 11L;
                break;
            case 120:
                FRAME_DELAY_MS = 8L;
                break;
            case 144:
                FRAME_DELAY_MS = 7L;
                break;
            default:
                FRAME_DELAY_MS = 16L;
                break;
        }
    }
}
