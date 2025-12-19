package android.view;

import android.os.IBinder;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Trace;
import android.util.Log;
import android.util.SparseIntArray;
import com.vivo.VivoSystemFrameworkFactory;
import dalvik.system.CloseGuard;
import java.io.PrintWriter;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public abstract class InputEventReceiver {
    private static final String TAG = "InputEventReceiver";
    Choreographer mChoreographer;
    private InputChannel mInputChannel;
    private MessageQueue mMessageQueue;
    private long mReceiverPtr;
    private IVivoInputEventReceiver mVivoInputEventReceiver;
    public static boolean DEBUG_VIVO_MOTION = false;
    public static boolean DEBUG_VIVO_INPUT = false;
    public static boolean DEBUG_VIVO_CTRL = false;
    private final CloseGuard mCloseGuard = CloseGuard.get();
    private final SparseIntArray mSeqMap = new SparseIntArray();

    private static native boolean nativeConsumeBatchedInputEvents(long j, long j2);

    private static native void nativeDispose(long j);

    private static native String nativeDump(long j, String str);

    private static native void nativeFinishInputEvent(long j, int i, boolean z);

    private static native long nativeInit(WeakReference<InputEventReceiver> weakReference, InputChannel inputChannel, MessageQueue messageQueue);

    private static native boolean nativeProbablyHasInput(long j);

    private static native void nativeReportTimeline(long j, int i, long j2, long j3);

    public InputEventReceiver(InputChannel inputChannel, Looper looper) {
        if (inputChannel == null) {
            throw new IllegalArgumentException("inputChannel must not be null");
        }
        if (looper == null) {
            throw new IllegalArgumentException("looper must not be null");
        }
        this.mInputChannel = inputChannel;
        this.mMessageQueue = looper.getQueue();
        this.mReceiverPtr = nativeInit(new WeakReference(this), this.mInputChannel, this.mMessageQueue);
        this.mCloseGuard.open("InputEventReceiver.dispose");
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoInputEventReceiver = vivoSystemFrameworkFactory.createVivoInputEventReceiver(this.mInputChannel);
        }
    }

    protected void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public boolean probablyHasInput() {
        if (this.mReceiverPtr == 0) {
            return false;
        }
        return nativeProbablyHasInput(this.mReceiverPtr);
    }

    public void dispose() {
        dispose(false);
    }

    private void dispose(boolean finalized) {
        if (this.mCloseGuard != null) {
            if (finalized) {
                this.mCloseGuard.warnIfOpen();
            }
            this.mCloseGuard.close();
        }
        if (this.mReceiverPtr != 0) {
            nativeDispose(this.mReceiverPtr);
            this.mReceiverPtr = 0L;
        }
        if (this.mInputChannel != null) {
            this.mInputChannel.dispose();
            this.mInputChannel = null;
        }
        this.mMessageQueue = null;
        Reference.reachabilityFence(this);
    }

    public void onInputEvent(InputEvent event) {
        finishInputEvent(event, false);
    }

    public void onFocusEvent(boolean hasFocus) {
    }

    public void onPointerCaptureEvent(boolean pointerCaptureEnabled) {
    }

    public void onDragEvent(boolean isExiting, float x, float y) {
    }

    public void onTouchModeChanged(boolean inTouchMode) {
    }

    public void onBatchedInputEventPending(int source) {
        consumeBatchedInputEvents(-1L);
    }

    public final void finishInputEvent(InputEvent event, boolean handled) {
        if (event == null) {
            throw new IllegalArgumentException("event must not be null");
        }
        if (this.mReceiverPtr == 0) {
            Log.w(TAG, "Attempted to finish an input event but the input event receiver has already been disposed.");
        } else {
            int index = this.mSeqMap.indexOfKey(event.getSequenceNumber());
            if (index < 0) {
                Log.w(TAG, "Attempted to finish an input event that is not in progress.");
            } else {
                int seq = this.mSeqMap.valueAt(index);
                this.mSeqMap.removeAt(index);
                nativeFinishInputEvent(this.mReceiverPtr, seq, handled);
            }
        }
        event.recycleIfNeededAfterDispatch();
    }

    public final void reportTimeline(int inputEventId, long gpuCompletedTime, long presentTime) {
        Trace.traceBegin(4L, "reportTimeline");
        nativeReportTimeline(this.mReceiverPtr, inputEventId, gpuCompletedTime, presentTime);
        Trace.traceEnd(4L);
    }

    public final boolean consumeBatchedInputEvents(long frameTimeNanos) {
        if (this.mReceiverPtr == 0) {
            Log.w(TAG, "Attempted to consume batched input events but the input event receiver has already been disposed.");
            return false;
        }
        return nativeConsumeBatchedInputEvents(this.mReceiverPtr, frameTimeNanos);
    }

    public IBinder getToken() {
        if (this.mInputChannel == null) {
            return null;
        }
        return this.mInputChannel.getToken();
    }

    private String getShortDescription(InputEvent event) {
        if (event instanceof MotionEvent) {
            MotionEvent motion = (MotionEvent) event;
            return "MotionEvent " + MotionEvent.actionToString(motion.getAction()) + " deviceId=" + motion.getDeviceId() + " source=0x" + Integer.toHexString(motion.getSource()) + " historySize=" + motion.getHistorySize();
        }
        if (event instanceof KeyEvent) {
            KeyEvent key = (KeyEvent) event;
            return "KeyEvent " + KeyEvent.actionToString(key.getAction()) + " deviceId=" + key.getDeviceId();
        }
        Log.wtf(TAG, "Illegal InputEvent type: " + event);
        return "InputEvent";
    }

    private void dispatchInputEvent(int seq, InputEvent event) {
        if (Trace.isTagEnabled(4L)) {
            Trace.traceBegin(4L, "dispatchInputEvent " + getShortDescription(event));
        }
        if (this.mVivoInputEventReceiver != null) {
            this.mVivoInputEventReceiver.debugVivoInputEvent("dispatchInputEvent", event);
        }
        this.mSeqMap.put(event.getSequenceNumber(), seq);
        onInputEvent(event);
        if (Trace.isTagEnabled(4L)) {
            Trace.traceEnd(4L);
        }
    }

    private void dispatchMotionEventInfo(int motionEventType, int touchMoveNum) {
        try {
            if (this.mChoreographer == null) {
                this.mChoreographer = Choreographer.getInstance();
            }
            if (this.mChoreographer != null) {
                this.mChoreographer.setMotionEventInfo(motionEventType, touchMoveNum);
            }
        } catch (Exception e) {
            Log.e(TAG, "cannot invoke setMotionEventInfo.");
        }
    }

    public void dump(String prefix, PrintWriter writer) {
        writer.println(prefix + getClass().getName());
        writer.println(prefix + " mInputChannel: " + this.mInputChannel);
        writer.println(prefix + " mSeqMap: " + this.mSeqMap);
        writer.println(prefix + " mReceiverPtr:\n" + nativeDump(this.mReceiverPtr, prefix + "  "));
    }
}
