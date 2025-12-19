package android.view;

import android.graphics.FrameInfo;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.util.TimeUtils;
import android.view.DisplayEventReceiver;
import android.view.animation.AnimationUtils;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import com.vivo.perf.bigdata.IVivoPerfBigdata;
import com.vivo.softopt.ISoftFPSGlobal;
import com.vivo.softopt.SoftFPSUtils;
import java.io.PrintWriter;
import vivo.app.VivoFrameworkFactory;
import vivo.app.sbe.BoostFwkAnimationTimeUtils;
import vivo.app.springkit.utils.VivoUtils;
import vivo.app.vperf.AbsVivoPerfManager;

/* loaded from: classes4.dex */
public final class Choreographer {
    public static final int CALLBACK_ANIMATION = 1;
    public static final int CALLBACK_COMMIT = 4;
    public static final int CALLBACK_INPUT = 0;
    public static final int CALLBACK_INSETS_ANIMATION = 2;
    private static final int CALLBACK_LAST = 4;
    public static final int CALLBACK_TRAVERSAL = 3;
    private static final boolean DEBUG_FRAMES = false;
    private static final boolean DEBUG_JANK = false;
    private static final long DEFAULT_FRAME_DELAY = 10;
    private static final int MOTION_EVENT_ACTION_CANCEL = 3;
    private static final int MOTION_EVENT_ACTION_DOWN = 0;
    private static final int MOTION_EVENT_ACTION_MOVE = 2;
    private static final int MOTION_EVENT_ACTION_UP = 1;
    private static final int MSG_DO_FRAME = 0;
    private static final int MSG_DO_PRERENDER_FRAME = 100;
    private static final int MSG_DO_SCHEDULE_CALLBACK = 2;
    private static final int MSG_DO_SCHEDULE_VSYNC = 1;
    private static final String TAG = "Choreographer";
    private static volatile Choreographer mMainInstance;
    private CallbackRecord mCallbackPool;
    private final CallbackQueue[] mCallbackQueues;
    private boolean mCallbacksRunning;
    private boolean mConsumedDown;
    private boolean mConsumedMove;
    private boolean mDebugPrintNextFrameTimeDelta;
    private final FrameDisplayEventReceiver mDisplayEventReceiver;
    private int mFPSDivisor;
    private final FrameData mFrameData;
    FrameInfo mFrameInfo;

    @Deprecated
    private long mFrameIntervalNanos;
    private boolean mFrameScheduled;
    private FrameworkAdapterFactory mFrameworkAdapterFactory;
    private final FrameHandler mHandler;
    InputCallbacksInjector mInputCallbacksInjector;
    private boolean mIsEstimationFrame;
    private long mLastFrameIntervalNanos;
    private long mLastFrameTimeNanos;
    private final DisplayEventReceiver.VsyncEventData mLastVsyncEventData;
    private final Object mLock;
    private final Looper mLooper;
    private int mMotionEventType;
    private boolean mPreAnimCallback;
    private FrameData mPreAnimFrameData;
    private ISoftFPSGlobal mSoftFPSGlobal;
    private boolean mSoftFPSGlobalInited;
    private Runnable mSoftScheduleVsyncTask;
    private int mTouchMoveNum;
    private int mVSyncSource;
    private IVivoChoreographer mVivoChoreographer;
    private IVivoPerfBigdata mVivoPerfBigdata;
    private DisplayEventReceiver.VsyncEventData mVsyncEventData;
    private AbsBoostFwkAdapter mboostfwkAdapter;
    private static final boolean OPTS_INPUT = SystemProperties.getBoolean("persist.vendor.qti.inputopts.enable", false);
    private static volatile long sFrameDelay = 10;
    private static final ThreadLocal<Choreographer> sThreadInstance = new ThreadLocal<Choreographer>() { // from class: android.view.Choreographer.1
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        public Choreographer initialValue() {
            Looper looper = Looper.myLooper();
            if (looper == null) {
                throw new IllegalStateException("The current thread must have a looper!");
            }
            Choreographer choreographer = new Choreographer(looper, 0);
            if (looper == Looper.getMainLooper()) {
                Choreographer.mMainInstance = choreographer;
            }
            return choreographer;
        }
    };
    private static final ThreadLocal<Choreographer> sSfThreadInstance = new ThreadLocal<Choreographer>() { // from class: android.view.Choreographer.2
        AnonymousClass2() {
        }

        @Override // java.lang.ThreadLocal
        public Choreographer initialValue() {
            Looper looper = Looper.myLooper();
            if (looper == null) {
                throw new IllegalStateException("The current thread must have a looper!");
            }
            return new Choreographer(looper, 1);
        }
    };
    private static final boolean USE_VSYNC = SystemProperties.getBoolean("debug.choreographer.vsync", true);
    private static final boolean USE_FRAME_TIME = SystemProperties.getBoolean("debug.choreographer.frametime", true);
    private static final int SKIPPED_FRAME_WARNING_LIMIT = SystemProperties.getInt("debug.choreographer.skipwarning", 30);
    private static final Object FRAME_CALLBACK_TOKEN = new Object() { // from class: android.view.Choreographer.3
        AnonymousClass3() {
        }

        public String toString() {
            return "FRAME_CALLBACK_TOKEN";
        }
    };
    private static final Object VSYNC_CALLBACK_TOKEN = new Object() { // from class: android.view.Choreographer.4
        AnonymousClass4() {
        }

        public String toString() {
            return "VSYNC_CALLBACK_TOKEN";
        }
    };
    private static final String[] CALLBACK_TRACE_TITLES = {"input", "animation", "insets_animation", "traversal", "commit"};
    private static AbsVivoPerfManager mPerf = null;

    public interface FrameCallback {
        void doFrame(long j);
    }

    public interface VsyncCallback {
        void onVsync(FrameData frameData);
    }

    /* synthetic */ Choreographer(Looper looper, int i, ChoreographerIA choreographerIA) {
        this(looper, i);
    }

    /* renamed from: android.view.Choreographer$1 */
    class AnonymousClass1 extends ThreadLocal<Choreographer> {
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        public Choreographer initialValue() {
            Looper looper = Looper.myLooper();
            if (looper == null) {
                throw new IllegalStateException("The current thread must have a looper!");
            }
            Choreographer choreographer = new Choreographer(looper, 0);
            if (looper == Looper.getMainLooper()) {
                Choreographer.mMainInstance = choreographer;
            }
            return choreographer;
        }
    }

    /* renamed from: android.view.Choreographer$2 */
    class AnonymousClass2 extends ThreadLocal<Choreographer> {
        AnonymousClass2() {
        }

        @Override // java.lang.ThreadLocal
        public Choreographer initialValue() {
            Looper looper = Looper.myLooper();
            if (looper == null) {
                throw new IllegalStateException("The current thread must have a looper!");
            }
            return new Choreographer(looper, 1);
        }
    }

    /* renamed from: android.view.Choreographer$3 */
    class AnonymousClass3 {
        AnonymousClass3() {
        }

        public String toString() {
            return "FRAME_CALLBACK_TOKEN";
        }
    }

    /* renamed from: android.view.Choreographer$4 */
    class AnonymousClass4 {
        AnonymousClass4() {
        }

        public String toString() {
            return "VSYNC_CALLBACK_TOKEN";
        }
    }

    private Choreographer(Looper looper, int vsyncSource) {
        this(looper, vsyncSource, 0L);
    }

    private Choreographer(Looper looper, int vsyncSource, long layerHandle) {
        FrameDisplayEventReceiver frameDisplayEventReceiver;
        this.mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        this.mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        this.mPreAnimCallback = false;
        this.mIsEstimationFrame = false;
        this.mVsyncEventData = new DisplayEventReceiver.VsyncEventData();
        this.mLock = new Object();
        this.mFPSDivisor = 1;
        this.mLastVsyncEventData = new DisplayEventReceiver.VsyncEventData();
        this.mFrameData = new FrameData();
        this.mTouchMoveNum = -1;
        this.mMotionEventType = -1;
        this.mConsumedMove = false;
        this.mConsumedDown = false;
        this.mFrameInfo = new FrameInfo();
        this.mSoftFPSGlobal = null;
        this.mSoftFPSGlobalInited = false;
        this.mSoftScheduleVsyncTask = new Runnable() { // from class: android.view.Choreographer.5
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Choreographer.this.scheduleVsyncLocked();
            }
        };
        this.mInputCallbacksInjector = new InputCallbacksInjector();
        this.mLooper = looper;
        this.mHandler = new FrameHandler(looper);
        if (USE_VSYNC) {
            frameDisplayEventReceiver = new FrameDisplayEventReceiver(looper, vsyncSource, layerHandle);
        } else {
            frameDisplayEventReceiver = null;
        }
        this.mDisplayEventReceiver = frameDisplayEventReceiver;
        this.mLastFrameTimeNanos = Long.MIN_VALUE;
        this.mFrameIntervalNanos = (long) (1.0E9f / getRefreshRate());
        if (mPerf == null) {
            mPerf = VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoPerfManager(null);
        }
        mPerf.setFrameInterval(this.mFrameIntervalNanos);
        this.mCallbackQueues = new CallbackQueue[5];
        for (int i = 0; i <= 4; i++) {
            this.mCallbackQueues[i] = new CallbackQueue();
        }
        setFPSDivisor(SystemProperties.getInt(ThreadedRenderer.DEBUG_FPS_DIVISOR, 1));
        VivoSystemFrameworkFactory factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (factory != null) {
            this.mVivoPerfBigdata = factory.createVivoPerfBigdata();
            this.mVivoChoreographer = factory.createVivoChoreographer(this);
        }
        this.mVSyncSource = vsyncSource;
    }

    private static float getRefreshRate() {
        DisplayInfo di = DisplayManagerGlobal.getInstance().getDisplayInfo(0);
        return di.getRefreshRate();
    }

    public static Choreographer getInstance() {
        return sThreadInstance.get();
    }

    public void setMotionEventInfo(int motionEventType, int touchMoveNum) {
        synchronized (this) {
            this.mTouchMoveNum = touchMoveNum;
            this.mMotionEventType = motionEventType;
            mPerf.setMotionType(this.mMotionEventType);
        }
    }

    public static Choreographer getSfInstance() {
        return sSfThreadInstance.get();
    }

    static Choreographer getInstanceForSurfaceControl(long layerHandle, Looper looper) {
        if (looper == null) {
            throw new IllegalStateException("The current thread must have a looper!");
        }
        return new Choreographer(looper, 0, layerHandle);
    }

    public static Choreographer getMainThreadInstance() {
        return mMainInstance;
    }

    public static void releaseInstance() {
        Choreographer old = sThreadInstance.get();
        sThreadInstance.remove();
        old.dispose();
    }

    private void dispose() {
        this.mDisplayEventReceiver.dispose();
    }

    void invalidate() {
        dispose();
    }

    boolean isTheLooperSame(Looper looper) {
        return this.mLooper == looper;
    }

    public Looper getLooper() {
        return this.mLooper;
    }

    public static long getFrameDelay() {
        return sFrameDelay;
    }

    public static void setFrameDelay(long frameDelay) {
        sFrameDelay = frameDelay;
    }

    public static long subtractFrameDelay(long delayMillis) {
        long frameDelay = sFrameDelay;
        if (delayMillis <= frameDelay) {
            return 0L;
        }
        return delayMillis - frameDelay;
    }

    public long getFrameIntervalNanos() {
        long j;
        synchronized (this.mLock) {
            j = this.mLastFrameIntervalNanos;
        }
        return j;
    }

    void dump(String prefix, PrintWriter writer) {
        String innerPrefix = prefix + "  ";
        writer.print(prefix);
        writer.println("Choreographer:");
        writer.print(innerPrefix);
        writer.print("mFrameScheduled=");
        writer.println(this.mFrameScheduled);
        writer.print(innerPrefix);
        writer.print("mLastFrameTime=");
        writer.println(TimeUtils.formatUptime(this.mLastFrameTimeNanos / 1000000));
    }

    public void postCallback(int callbackType, Runnable action, Object token) {
        postCallbackDelayed(callbackType, action, token, 0L);
    }

    public void postCallbackDelayed(int callbackType, Runnable action, Object token, long delayMillis) {
        if (action == null) {
            throw new IllegalArgumentException("action must not be null");
        }
        if (callbackType < 0 || callbackType > 4) {
            throw new IllegalArgumentException("callbackType is invalid");
        }
        postCallbackDelayedInternal(callbackType, action, token, delayMillis);
    }

    private void postCallbackDelayedInternal(int callbackType, Object action, Object token, long delayMillis) {
        traceMessage("Choreographer#postCallbackDelayedInternal");
        synchronized (this.mLock) {
            long now = SystemClock.uptimeMillis();
            long dueTime = now + delayMillis;
            this.mCallbackQueues[callbackType].addCallbackLocked(dueTime, action, token);
            if (dueTime <= now) {
                traceMessage("Choreographer#scheduleFrameLocked");
                scheduleFrameLocked(now);
            } else {
                traceMessage("Choreographer#MSG_DO_SCHEDULE_CALLBACK");
                Message msg = this.mHandler.obtainMessage(2, action);
                msg.arg1 = callbackType;
                msg.setAsynchronous(true);
                this.mHandler.sendMessageAtTime(msg, dueTime);
            }
        }
    }

    public void postVsyncCallback(VsyncCallback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        postCallbackDelayedInternal(1, callback, VSYNC_CALLBACK_TOKEN, 0L);
    }

    public void removeCallbacks(int callbackType, Runnable action, Object token) {
        if (callbackType < 0 || callbackType > 4) {
            throw new IllegalArgumentException("callbackType is invalid");
        }
        removeCallbacksInternal(callbackType, action, token);
    }

    private void removeCallbacksInternal(int callbackType, Object action, Object token) {
        synchronized (this.mLock) {
            this.mCallbackQueues[callbackType].removeCallbacksLocked(action, token);
            if (action != null && token == null) {
                this.mHandler.removeMessages(2, action);
            }
        }
    }

    public void postFrameCallback(FrameCallback callback) {
        postFrameCallbackDelayed(callback, 0L);
    }

    public void postFrameCallbackDelayed(FrameCallback callback, long delayMillis) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        postCallbackDelayedInternal(1, callback, FRAME_CALLBACK_TOKEN, delayMillis);
    }

    public void removeFrameCallback(FrameCallback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        removeCallbacksInternal(1, callback, FRAME_CALLBACK_TOKEN);
    }

    public void removeVsyncCallback(VsyncCallback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        removeCallbacksInternal(1, callback, VSYNC_CALLBACK_TOKEN);
    }

    public long getFrameTime() {
        return getFrameTimeNanos() / 1000000;
    }

    public long getFrameTimeNanos() {
        long jNanoTime;
        synchronized (this.mLock) {
            if (!this.mCallbacksRunning) {
                throw new IllegalStateException("This method must only be called as part of a callback while a frame is in progress.");
            }
            jNanoTime = USE_FRAME_TIME ? this.mLastFrameTimeNanos : System.nanoTime();
        }
        return jNanoTime;
    }

    public long getLastFrameTimeNanos() {
        long jNanoTime;
        synchronized (this.mLock) {
            jNanoTime = USE_FRAME_TIME ? this.mLastFrameTimeNanos : System.nanoTime();
        }
        return jNanoTime;
    }

    public long getExpectedPresentationTimeNanos() {
        return this.mFrameData.getPreferredFrameTimeline().getExpectedPresentationTimeNanos();
    }

    public long getExpectedPresentationTimeMillis() {
        return getExpectedPresentationTimeNanos() / 1000000;
    }

    public long getLatestExpectedPresentTimeNanos() {
        if (this.mDisplayEventReceiver == null) {
            return System.nanoTime();
        }
        return this.mDisplayEventReceiver.getLatestVsyncEventData().preferredFrameTimeline().expectedPresentationTime;
    }

    private void scheduleFrameLocked(long now) {
        if (!this.mFrameScheduled) {
            this.mFrameScheduled = true;
            traceMessage("Choreographer#scheduleFrameLocked 01");
            if (this.mVivoChoreographer != null && this.mVivoChoreographer.doFrameAtFront(this.mHandler, null)) {
                return;
            }
            traceMessage("Choreographer#scheduleFrameLocked 02");
            if (OPTS_INPUT) {
                Trace.traceBegin(8L, "scheduleFrameLocked-mMotionEventType:" + this.mMotionEventType + " mTouchMoveNum:" + this.mTouchMoveNum + " mConsumedDown:" + this.mConsumedDown + " mConsumedMove:" + this.mConsumedMove);
                Trace.traceEnd(8L);
                synchronized (this) {
                    switch (this.mMotionEventType) {
                        case 0:
                            this.mConsumedMove = false;
                            if (!this.mConsumedDown) {
                                Message msg = this.mHandler.obtainMessage(0);
                                msg.setAsynchronous(true);
                                this.mHandler.sendMessageAtFrontOfQueue(msg);
                                this.mConsumedDown = true;
                                return;
                            }
                            break;
                        case 1:
                        case 3:
                            this.mConsumedMove = false;
                            this.mConsumedDown = false;
                            break;
                        case 2:
                            this.mConsumedDown = false;
                            if (this.mTouchMoveNum == 1 && !this.mConsumedMove) {
                                Message msg2 = this.mHandler.obtainMessage(0);
                                msg2.setAsynchronous(true);
                                this.mHandler.sendMessageAtFrontOfQueue(msg2);
                                this.mConsumedMove = true;
                                return;
                            }
                            break;
                    }
                }
            }
            traceMessage("Choreographer#scheduleFrameLocked 03");
            if (mPerf.shouldUseVsync(USE_VSYNC)) {
                traceMessage("Choreographer#scheduleFrameLocked shouldUseVsync");
                if (isRunningOnLooperThreadLocked()) {
                    traceMessage("Choreographer#scheduleFrameLocked scheduleVsyncLocked");
                    scheduleVsyncLocked();
                    return;
                } else {
                    traceMessage("Choreographer#scheduleFrameLocked MSG_DO_SCHEDULE_VSYNC");
                    Message msg3 = this.mHandler.obtainMessage(1);
                    msg3.setAsynchronous(true);
                    this.mHandler.sendMessageAtFrontOfQueue(msg3);
                    return;
                }
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.isListenFrameHint()) {
                this.mboostfwkAdapter.frameScenarioCallBySbe(2, 1);
            }
            sFrameDelay = mPerf.getFrameDelay(sFrameDelay, this.mLastFrameTimeNanos);
            long nextFrameTime = sFrameDelay + now;
            traceMessage("Choreographer#scheduleFrameLocked MSG_DO_PRERENDER_FRAME " + nextFrameTime);
            Message msg4 = this.mHandler.obtainMessage(100);
            msg4.setAsynchronous(true);
            this.mHandler.sendMessageAtTime(msg4, nextFrameTime);
        }
    }

    public long getVsyncId() {
        return this.mLastVsyncEventData.preferredFrameTimeline().vsyncId;
    }

    public long getFrameDeadline() {
        return this.mLastVsyncEventData.preferredFrameTimeline().deadline;
    }

    void setFPSDivisor(int divisor) {
        if (divisor <= 0) {
            divisor = 1;
        }
        this.mFPSDivisor = divisor;
        ThreadedRenderer.setFPSDivisor(divisor);
    }

    private void traceMessage(String msg) {
        Trace.traceBegin(8L, msg);
        Trace.traceEnd(8L);
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Failed to apply debug info
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnoreUnknown(TypeUpdate.java:74)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0319: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:671:0x0319 */
    /* JADX WARN: Not initialized variable reg: 39, insn: 0x0321: MOVE (r13 I:??[long, double]) = (r39 I:??[long, double] A[D('frameIntervalNanos' long)]), block:B:671:0x0319 */
    void doFrame(long r42, int r44, android.view.DisplayEventReceiver.VsyncEventData r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Choreographer.doFrame(long, int, android.view.DisplayEventReceiver$VsyncEventData):void");
    }

    public /* synthetic */ void lambda$doFrame$0(long injectTimeNanos) {
        doCallbacks(0, injectTimeNanos);
    }

    void doCallbacks(int callbackType, long frameIntervalNanos) {
        long frameTimeNanos = this.mFrameData.mFrameTimeNanos;
        if ((this.mboostfwkAdapter != null || mPerf != null) && this.mPreAnimCallback && callbackType == 1) {
            frameTimeNanos = this.mPreAnimFrameData.mFrameTimeNanos;
        }
        synchronized (this.mLock) {
            long now = System.nanoTime();
            CallbackRecord callbacks = this.mCallbackQueues[callbackType].extractDueCallbacksLocked(now / 1000000);
            if (callbacks == null) {
                return;
            }
            this.mCallbacksRunning = true;
            if (callbackType == 4) {
                long jitterNanos = now - frameTimeNanos;
                Trace.traceCounter(8L, "jitterNanos", (int) jitterNanos);
                if (frameIntervalNanos > 0 && jitterNanos >= 2 * frameIntervalNanos) {
                    long lastFrameOffset = (jitterNanos % frameIntervalNanos) + frameIntervalNanos;
                    long frameTimeNanos2 = now - lastFrameOffset;
                    this.mLastFrameTimeNanos = frameTimeNanos2;
                    if (this.mboostfwkAdapter == null && mPerf == null) {
                        this.mFrameData.update(frameTimeNanos2, this.mDisplayEventReceiver, jitterNanos);
                    } else {
                        long jitterNanos2 = jitterNanos;
                        if (this.mPreAnimCallback && callbackType == 1) {
                            this.mPreAnimFrameData.update(frameTimeNanos2, this.mDisplayEventReceiver, jitterNanos2);
                        } else {
                            this.mFrameData.update(frameTimeNanos2, this.mDisplayEventReceiver, jitterNanos2);
                        }
                    }
                }
            }
            try {
                Trace.traceBegin(8L, CALLBACK_TRACE_TITLES[callbackType]);
                if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.isListenFrameHint()) {
                    updateTravesalCount(callbackType, callbacks);
                    this.mboostfwkAdapter.frameScenarioCallBySbe(1, 0, callbackType);
                }
                for (CallbackRecord c = callbacks; c != null; c = c.next) {
                    if (this.mboostfwkAdapter == null && mPerf == null) {
                        c.run(this.mFrameData);
                    } else if (this.mPreAnimCallback && callbackType == 1) {
                        c.run(this.mPreAnimFrameData);
                    } else {
                        c.run(this.mFrameData);
                    }
                }
                synchronized (this.mLock) {
                    this.mCallbacksRunning = false;
                    do {
                        CallbackRecord next = callbacks.next;
                        recycleCallbackLocked(callbacks);
                        callbacks = next;
                    } while (callbacks != null);
                }
                if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.isListenFrameHint()) {
                    this.mboostfwkAdapter.frameScenarioCallBySbe(1, 1, callbackType);
                }
                if (this.mVivoChoreographer != null) {
                    this.mVivoChoreographer.doCallbacksEnd(callbackType);
                }
                Trace.traceEnd(8L);
            } catch (Throwable th) {
                synchronized (this.mLock) {
                    this.mCallbacksRunning = false;
                    do {
                        CallbackRecord next2 = callbacks.next;
                        recycleCallbackLocked(callbacks);
                        callbacks = next2;
                    } while (callbacks != null);
                    if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.isListenFrameHint()) {
                        this.mboostfwkAdapter.frameScenarioCallBySbe(1, 1, callbackType);
                    }
                    if (this.mVivoChoreographer != null) {
                        this.mVivoChoreographer.doCallbacksEnd(callbackType);
                    }
                    Trace.traceEnd(8L);
                    throw th;
                }
            }
        }
    }

    void doScheduleVsync() {
        synchronized (this.mLock) {
            if (this.mFrameScheduled) {
                scheduleVsyncLocked();
            }
        }
    }

    void doScheduleCallback(int callbackType) {
        synchronized (this.mLock) {
            if (!this.mFrameScheduled) {
                long now = SystemClock.uptimeMillis();
                if (this.mCallbackQueues[callbackType].hasDueCallbacksLocked(now)) {
                    scheduleFrameLocked(now);
                }
            }
        }
    }

    private void initSoftFPSGlobal() {
        if (!SoftFPSUtils.isEnableAppVRR() || this.mSoftFPSGlobal != null || this.mSoftFPSGlobalInited) {
            return;
        }
        if (!Looper.getMainLooper().isCurrentThread()) {
            Log.w(TAG, "not UIThread, skip");
            this.mSoftFPSGlobalInited = true;
        } else {
            if (this.mVSyncSource == 0) {
                this.mSoftFPSGlobal = SoftFPSUtils.createSoftGlobalManager(this.mSoftScheduleVsyncTask);
            } else {
                Log.w(TAG, "initSoftFPSGlobal not app source, skip");
            }
            this.mSoftFPSGlobalInited = true;
        }
    }

    /* renamed from: android.view.Choreographer$5 */
    class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Choreographer.this.scheduleVsyncLocked();
        }
    }

    public void scheduleVsyncLocked() {
        AbsBoostFwkAdapter absBoostFwkAdapter;
        boolean zIsFrameScenarioNull;
        initSoftFPSGlobal();
        if (SoftFPSUtils.isEnableAppVRRWindowPriority() && this.mSoftFPSGlobal != null && this.mSoftFPSGlobal.isFullRateMode()) {
            if (this.mSoftFPSGlobal.isRequestVsycing()) {
                if (SoftFPSUtils.debugVsync()) {
                    Log.i(SoftFPSUtils.TAG_VSYNC, "scheduleVsyncLocked to perform in the next");
                }
            } else {
                if (SoftFPSUtils.debugVsync()) {
                    Log.i(SoftFPSUtils.TAG_VSYNC, "scheduleVsyncLocked delegateSchedule");
                }
                this.mSoftFPSGlobal.delegateSchedule();
                traceMessage("Choreographer#scheduleVsyncLocked return");
                return;
            }
        }
        try {
            Trace.traceBegin(8L, "Choreographer#scheduleVsyncLocked");
            this.mDisplayEventReceiver.scheduleVsync();
            if (absBoostFwkAdapter != null) {
                if (zIsFrameScenarioNull) {
                    return;
                }
            }
        } finally {
            Trace.traceEnd(8L);
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.isListenFrameHint()) {
                this.mboostfwkAdapter.frameScenarioCallBySbe(2, 1);
            }
        }
    }

    private boolean isRunningOnLooperThreadLocked() {
        return Looper.myLooper() == this.mLooper;
    }

    public CallbackRecord obtainCallbackLocked(long dueTime, Object action, Object token) {
        CallbackRecord callback = this.mCallbackPool;
        if (callback == null) {
            callback = new CallbackRecord();
        } else {
            this.mCallbackPool = callback.next;
            callback.next = null;
        }
        callback.dueTime = dueTime;
        callback.action = action;
        callback.token = token;
        return callback;
    }

    public void recycleCallbackLocked(CallbackRecord callback) {
        callback.action = null;
        callback.token = null;
        callback.next = this.mCallbackPool;
        this.mCallbackPool = callback;
    }

    public static class FrameTimeline {
        private long mVsyncId = -1;
        private long mExpectedPresentationTimeNanos = -1;
        private long mDeadlineNanos = -1;
        private boolean mInCallback = false;

        /* renamed from: -$$Nest$fgetmDeadlineNanos */
        static /* bridge */ /* synthetic */ long m5117$$Nest$fgetmDeadlineNanos(FrameTimeline frameTimeline) {
            return frameTimeline.mDeadlineNanos;
        }

        /* renamed from: -$$Nest$fgetmExpectedPresentationTimeNanos */
        static /* bridge */ /* synthetic */ long m5118$$Nest$fgetmExpectedPresentationTimeNanos(FrameTimeline frameTimeline) {
            return frameTimeline.mExpectedPresentationTimeNanos;
        }

        /* renamed from: -$$Nest$fgetmVsyncId */
        static /* bridge */ /* synthetic */ long m5119$$Nest$fgetmVsyncId(FrameTimeline frameTimeline) {
            return frameTimeline.mVsyncId;
        }

        FrameTimeline() {
        }

        void setInCallback(boolean inCallback) {
            this.mInCallback = inCallback;
        }

        private void checkInCallback() {
            if (!this.mInCallback) {
                throw new IllegalStateException("FrameTimeline is not valid outside of the vsync callback");
            }
        }

        void update(long vsyncId, long expectedPresentationTimeNanos, long deadlineNanos) {
            this.mVsyncId = vsyncId;
            this.mExpectedPresentationTimeNanos = expectedPresentationTimeNanos;
            this.mDeadlineNanos = deadlineNanos;
        }

        public long getVsyncId() {
            checkInCallback();
            return this.mVsyncId;
        }

        public long getExpectedPresentationTimeNanos() {
            checkInCallback();
            return this.mExpectedPresentationTimeNanos;
        }

        public long getDeadlineNanos() {
            checkInCallback();
            return this.mDeadlineNanos;
        }
    }

    public static class FrameData {
        private long mFrameTimeNanos;
        private FrameTimeline[] mFrameTimelines;
        private boolean mInCallback = false;
        private int mPreferredFrameTimelineIndex;

        FrameData() {
            allocateFrameTimelines(7);
        }

        public long getFrameTimeNanos() {
            checkInCallback();
            return this.mFrameTimeNanos;
        }

        public FrameTimeline[] getFrameTimelines() {
            checkInCallback();
            return this.mFrameTimelines;
        }

        public FrameTimeline getPreferredFrameTimeline() {
            checkInCallback();
            return this.mFrameTimelines[this.mPreferredFrameTimelineIndex];
        }

        void setInCallback(boolean inCallback) {
            this.mInCallback = inCallback;
            for (int i = 0; i < this.mFrameTimelines.length; i++) {
                this.mFrameTimelines[i].setInCallback(inCallback);
            }
        }

        private void checkInCallback() {
            if (!this.mInCallback) {
                throw new IllegalStateException("FrameData is not valid outside of the vsync callback");
            }
        }

        private void allocateFrameTimelines(int length) {
            int length2 = Math.max(1, length);
            if (this.mFrameTimelines == null || this.mFrameTimelines.length != length2) {
                this.mFrameTimelines = new FrameTimeline[length2];
                for (int i = 0; i < this.mFrameTimelines.length; i++) {
                    this.mFrameTimelines[i] = new FrameTimeline();
                }
            }
        }

        FrameTimeline update(long frameTimeNanos, DisplayEventReceiver.VsyncEventData vsyncEventData) {
            allocateFrameTimelines(vsyncEventData.frameTimelinesLength);
            this.mFrameTimeNanos = frameTimeNanos;
            this.mPreferredFrameTimelineIndex = vsyncEventData.preferredFrameTimelineIndex;
            for (int i = 0; i < this.mFrameTimelines.length; i++) {
                DisplayEventReceiver.VsyncEventData.FrameTimeline frameTimeline = vsyncEventData.frameTimelines[i];
                this.mFrameTimelines[i].update(frameTimeline.vsyncId, frameTimeline.expectedPresentationTime, frameTimeline.deadline);
            }
            return this.mFrameTimelines[this.mPreferredFrameTimelineIndex];
        }

        FrameTimeline update(long frameTimeNanos, DisplayEventReceiver displayEventReceiver, long jitterNanos) {
            int newPreferredIndex = 0;
            long minimumDeadline = this.mFrameTimelines[this.mPreferredFrameTimelineIndex].mDeadlineNanos + jitterNanos;
            while (newPreferredIndex < this.mFrameTimelines.length - 1 && this.mFrameTimelines[newPreferredIndex].mDeadlineNanos < minimumDeadline) {
                newPreferredIndex++;
            }
            long newPreferredDeadline = this.mFrameTimelines[newPreferredIndex].mDeadlineNanos;
            if (newPreferredDeadline < minimumDeadline) {
                DisplayEventReceiver.VsyncEventData latestVsyncEventData = displayEventReceiver.getLatestVsyncEventData();
                if (latestVsyncEventData == null) {
                    Log.w(Choreographer.TAG, "Could not get latest VsyncEventData. Did SurfaceFlinger crash?");
                } else {
                    update(frameTimeNanos, latestVsyncEventData);
                }
            } else {
                update(frameTimeNanos, newPreferredIndex);
            }
            return this.mFrameTimelines[this.mPreferredFrameTimelineIndex];
        }

        void update(long frameTimeNanos, int newPreferredFrameTimelineIndex) {
            this.mFrameTimeNanos = frameTimeNanos;
            this.mPreferredFrameTimelineIndex = newPreferredFrameTimelineIndex;
        }
    }

    private final class FrameHandler extends Handler {
        public FrameHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Throwable {
            switch (msg.what) {
                case 0:
                    Choreographer.this.doFrame(System.nanoTime(), 0, new DisplayEventReceiver.VsyncEventData());
                    break;
                case 1:
                    Choreographer.this.doScheduleVsync();
                    break;
                case 2:
                    Choreographer.this.doScheduleCallback(msg.arg1);
                    break;
                case 100:
                    if (Choreographer.this.mLastVsyncEventData.preferredFrameTimelineIndex + 1 < Choreographer.this.mLastVsyncEventData.frameTimelinesLength) {
                        Choreographer.this.mVsyncEventData.copyFrom(Choreographer.this.mLastVsyncEventData);
                        Choreographer.this.mVsyncEventData.preferredFrameTimelineIndex = Choreographer.this.mLastVsyncEventData.preferredFrameTimelineIndex + 1;
                        if (Choreographer.this.mVsyncEventData.preferredFrameTimelineIndex == Choreographer.this.mLastVsyncEventData.frameTimelinesLength - 1) {
                            Choreographer.mPerf.setVsyncIndexFull(true);
                        }
                    } else {
                        Choreographer.this.mVsyncEventData = new DisplayEventReceiver.VsyncEventData();
                    }
                    if (Choreographer.this.mboostfwkAdapter != null && !Choreographer.this.mboostfwkAdapter.isFrameScenarioNull() && Choreographer.this.mVsyncEventData != null) {
                        Choreographer.this.mboostfwkAdapter.frameScenarioCallBySbe(0, 0, Choreographer.this.mVsyncEventData.preferredFrameTimeline().vsyncId);
                    }
                    long nanoTime = System.nanoTime();
                    if (Choreographer.this.mVivoChoreographer != null) {
                        Choreographer.this.mVivoChoreographer.onDoPreRenderFrameStart(nanoTime, Choreographer.this.mVsyncEventData);
                    }
                    Choreographer.this.doFrame(nanoTime, 0, Choreographer.this.mVsyncEventData);
                    break;
            }
        }
    }

    public int setVivoFrameRate(int frameRate, Surface surface, String reason, int flags) {
        if (this.mVivoChoreographer == null || !this.mVivoChoreographer.isVivoFramerateEnable()) {
            return -1;
        }
        boolean isSupportPromotion = this.mVivoChoreographer.isPromotionEnabled();
        VLog.d(TAG, "setVivoFrameRate = " + frameRate + ", reason = " + reason + ", flags=" + flags + ",isSupportPromotion=" + isSupportPromotion);
        return this.mVivoChoreographer.setVivoFrameRate(frameRate, surface, reason, flags);
    }

    public DisplayEventReceiver getFrameDisplayEventReceiver() {
        return this.mDisplayEventReceiver;
    }

    public int getVSyncSource() {
        return this.mVSyncSource;
    }

    public boolean hasDoFrameWaitExec() {
        return this.mHandler.hasMessages(0) || this.mHandler.hasMessages(100) || this.mHandler.hasMessages(1) || this.mFrameScheduled || this.mDisplayEventReceiver.mHavePendingVsync;
    }

    private final class FrameDisplayEventReceiver extends DisplayEventReceiver implements Runnable {
        private int mFrame;
        private boolean mHavePendingVsync;
        private final DisplayEventReceiver.VsyncEventData mLastVsyncEventData;
        private long mTimestampNanos;

        FrameDisplayEventReceiver(Looper looper, int vsyncSource, long layerHandle) {
            super(looper, vsyncSource, 0, layerHandle);
            this.mLastVsyncEventData = new DisplayEventReceiver.VsyncEventData();
        }

        @Override // android.view.DisplayEventReceiver
        public void onVsync(long timestampNanos, long physicalDisplayId, int frame, DisplayEventReceiver.VsyncEventData vsyncEventData) throws Throwable {
            long timestampNanos2;
            try {
                if (Trace.isTagEnabled(8L)) {
                    Trace.traceBegin(8L, "Choreographer#onVsync " + vsyncEventData.preferredFrameTimeline().vsyncId);
                }
                long now = System.nanoTime();
                if (timestampNanos > now) {
                    Log.w(Choreographer.TAG, "Frame time is " + ((timestampNanos - now) * 1.0E-6f) + " ms in the future!  Check that graphics HAL is generating vsync timestamps using the correct timebase.");
                    timestampNanos2 = now;
                } else {
                    timestampNanos2 = timestampNanos;
                }
                try {
                    if (this.mHavePendingVsync) {
                        try {
                            Log.w(Choreographer.TAG, "Already have a pending vsync event.  There should only be one at a time.");
                        } catch (Throwable th) {
                            th = th;
                            Trace.traceEnd(8L);
                            throw th;
                        }
                    } else {
                        this.mHavePendingVsync = true;
                    }
                    if (Choreographer.this.mVivoChoreographer != null) {
                        Choreographer.this.mVivoChoreographer.onVSync(timestampNanos2, vsyncEventData);
                    }
                    this.mTimestampNanos = timestampNanos2;
                    this.mFrame = frame;
                    this.mLastVsyncEventData.copyFrom(vsyncEventData);
                    if (Choreographer.this == Choreographer.getInstance()) {
                        Choreographer.mPerf.setVsyncTime(this.mTimestampNanos);
                    }
                    Message msg = Message.obtain(Choreographer.this.mHandler, this);
                    msg.setAsynchronous(true);
                    if (Choreographer.this.mVivoChoreographer != null && Choreographer.this.mVivoChoreographer.doFrameAtFront(Choreographer.this.mHandler, msg)) {
                        Trace.traceEnd(8L);
                        return;
                    }
                    Choreographer.this.mHandler.sendMessageAtTime(msg, timestampNanos2 / 1000000);
                    if (Choreographer.this.mboostfwkAdapter != null) {
                        if (Choreographer.this.mboostfwkAdapter.isFrameScenarioNull()) {
                            Choreographer.this.mboostfwkAdapter.initFrameScenario();
                        }
                        if (vsyncEventData != null && !Choreographer.this.mboostfwkAdapter.isFrameScenarioNull()) {
                            try {
                                Choreographer.this.mboostfwkAdapter.frameScenarioCallBySbe(0, 0, timestampNanos, vsyncEventData.preferredFrameTimeline().deadline, vsyncEventData.preferredFrameTimeline().vsyncId);
                            } catch (Throwable th2) {
                                th = th2;
                                Trace.traceEnd(8L);
                                throw th;
                            }
                        }
                    }
                    Trace.traceEnd(8L);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            this.mHavePendingVsync = false;
            Choreographer.this.doFrame(this.mTimestampNanos, this.mFrame, this.mLastVsyncEventData);
        }
    }

    private static final class CallbackRecord {
        public Object action;
        public long dueTime;
        public CallbackRecord next;
        public Object token;

        /* synthetic */ CallbackRecord(CallbackRecordIA callbackRecordIA) {
            this();
        }

        private CallbackRecord() {
        }

        public void run(long frameTimeNanos) {
            if (this.token == Choreographer.FRAME_CALLBACK_TOKEN) {
                ((FrameCallback) this.action).doFrame(frameTimeNanos);
            } else {
                ((Runnable) this.action).run();
            }
        }

        void run(FrameData frameData) {
            frameData.setInCallback(true);
            if (this.token == Choreographer.VSYNC_CALLBACK_TOKEN) {
                ((VsyncCallback) this.action).onVsync(frameData);
            } else {
                run(frameData.getFrameTimeNanos());
            }
            frameData.setInCallback(false);
        }
    }

    private final class CallbackQueue {
        private CallbackRecord mHead;

        /* synthetic */ CallbackQueue(Choreographer choreographer, CallbackQueueIA callbackQueueIA) {
            this();
        }

        private CallbackQueue() {
        }

        public boolean hasDueCallbacksLocked(long now) {
            return this.mHead != null && this.mHead.dueTime <= now;
        }

        public CallbackRecord extractDueCallbacksLocked(long now) {
            CallbackRecord callbacks = this.mHead;
            if (callbacks == null || callbacks.dueTime > now) {
                return null;
            }
            CallbackRecord last = callbacks;
            CallbackRecord next = last.next;
            while (true) {
                if (next == null) {
                    break;
                }
                if (next.dueTime > now) {
                    last.next = null;
                    break;
                }
                last = next;
                next = next.next;
            }
            this.mHead = next;
            return callbacks;
        }

        public void addCallbackLocked(long dueTime, Object action, Object token) {
            CallbackRecord callback = Choreographer.this.obtainCallbackLocked(dueTime, action, token);
            CallbackRecord entry = this.mHead;
            if (entry == null) {
                this.mHead = callback;
                return;
            }
            if (dueTime < entry.dueTime) {
                callback.next = entry;
                this.mHead = callback;
                return;
            }
            while (true) {
                if (entry.next == null) {
                    break;
                }
                if (dueTime < entry.next.dueTime) {
                    callback.next = entry.next;
                    break;
                }
                entry = entry.next;
            }
            entry.next = callback;
        }

        public void removeCallbacksLocked(Object action, Object token) {
            CallbackRecord predecessor = null;
            CallbackRecord callback = this.mHead;
            while (callback != null) {
                CallbackRecord next = callback.next;
                if ((action == null || callback.action == action) && (token == null || callback.token == token)) {
                    if (predecessor != null) {
                        predecessor.next = next;
                    } else {
                        this.mHead = next;
                    }
                    Choreographer.this.recycleCallbackLocked(callback);
                } else {
                    predecessor = callback;
                }
                callback = next;
            }
        }
    }

    public void doEstimationFrame(long frameTimeNano) throws Throwable {
        if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull()) {
            try {
                this.mVsyncEventData.frameTimelinesLength = 7;
                this.mIsEstimationFrame = true;
                doFrame(frameTimeNano, 0, this.mVsyncEventData);
                this.mIsEstimationFrame = false;
            } catch (RuntimeException e) {
                Log.w(TAG, "doEstimationFrame maybe error.");
            }
        }
    }

    public void doPreAnimation(long frameTimeNanos, long frameIntervalNanos) {
        if ((this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull()) || mPerf != null) {
            try {
                AnimationUtils.lockAnimationClock(frameTimeNanos / 1000000);
                BoostFwkAnimationTimeUtils.lockAnimationClockNanos(frameTimeNanos);
                VivoUtils.lockAnimationClockNanos(frameTimeNanos);
                VivoUtils.setFrameInterval(frameIntervalNanos / 1000000);
                this.mPreAnimFrameData.update(frameTimeNanos, this.mDisplayEventReceiver, 0L);
                this.mFrameInfo.markAnimationsStart();
                this.mPreAnimCallback = true;
                doCallbacks(1, frameIntervalNanos);
                this.mPreAnimCallback = false;
            } finally {
                AnimationUtils.unlockAnimationClock();
                VivoUtils.unlockAnimationClockNanos();
                BoostFwkAnimationTimeUtils.unlockAnimationClockNanos();
            }
        }
    }

    public void forceFrameScheduled() {
        if (this.mboostfwkAdapter != null) {
            this.mFrameScheduled = true;
        }
    }

    public boolean isEmptyCallback() {
        if (this.mboostfwkAdapter == null) {
            return true;
        }
        long now = SystemClock.uptimeMillis();
        for (int i = 0; i <= 4; i++) {
            if (this.mCallbackQueues[i].hasDueCallbacksLocked(now)) {
                return false;
            }
        }
        return true;
    }

    public boolean isCallbackValid() {
        long now = SystemClock.uptimeMillis();
        if (!this.mCallbackQueues[3].hasDueCallbacksLocked(now)) {
            return false;
        }
        return true;
    }

    public void forceScheduleNexFrame() {
        scheduleFrameLocked(SystemClock.uptimeMillis());
    }

    private void updateTravesalCount(int callbackType, CallbackRecord callbacks) {
        if (callbackType == 3) {
            int count = 0;
            for (CallbackRecord c = callbacks; c != null; c = c.next) {
                count++;
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull()) {
                this.mboostfwkAdapter.setTraversalCallbackCount(count);
            }
        }
    }

    public void resetLastFrameTimeForSFP() {
        if (this.mboostfwkAdapter != null) {
            scheduleFrameLocked(SystemClock.uptimeMillis());
        }
    }

    public long getFrameTimeNanosWithFrameFlags(int flags) {
        long frameTimeNanos;
        synchronized (this.mLock) {
            if (!this.mCallbacksRunning) {
                throw new IllegalStateException("This method must only be called as part of a callback while a frame is in progress.");
            }
            frameTimeNanos = this.mInputCallbacksInjector.useFrameTime(flags) ? getFrameTimeNanos() : System.nanoTime();
        }
        return frameTimeNanos;
    }
}
