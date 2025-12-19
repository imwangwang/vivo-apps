package android.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Choreographer;
import com.vivo.softopt.ISoftFPSAnimationMnger;
import com.vivo.softopt.ISoftFPSViewSelfManager;
import com.vivo.softopt.SoftFPSUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class AnimationHandler {
    private static final boolean LOCAL_LOGV = false;
    private static final String TAG = "AnimationHandler";
    private AnimationFrameCallbackProvider mProvider;
    private boolean mSaveAnimTrace;
    private static boolean sAnimatorPausingEnabled = isPauseBgAnimationsEnabledInSystemProperties();
    private static boolean sOverrideAnimatorPausingSystemProperty = false;
    public static final ThreadLocal<AnimationHandler> sAnimatorHandler = new ThreadLocal<>();
    private static AnimationHandler sTestHandler = null;
    private final ArrayMap<AnimationFrameCallback, Long> mDelayedCallbackStartTime = new ArrayMap<>();
    private final ArrayList<AnimationFrameCallback> mAnimationCallbacks = new ArrayList<>();
    private final ArrayList<AnimationFrameCallback> mCommitCallbacks = new ArrayList<>();
    private final ArrayList<Animator> mPausedAnimators = new ArrayList<>();
    private final ArrayList<WeakReference<Object>> mAnimatorRequestors = new ArrayList<>();
    private final Choreographer.FrameCallback mFrameCallback = new Choreographer.FrameCallback() { // from class: android.animation.AnimationHandler.1
        AnonymousClass1() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            if (-1 == frameTimeNanos) {
                if (AnimationHandler.this.mAnimationCallbacks.size() > 0) {
                    AnimationHandler.this.getProvider().postFrameCallback(this);
                }
                AnimationHandler.this.doAnimationFrame(System.nanoTime() / 1000000);
                return;
            }
            AnimationHandler.this.doAnimationFrame(AnimationHandler.this.getProvider().getFrameTime());
            if (AnimationHandler.this.mAnimationCallbacks.size() > 0) {
                if (AnimationHandler.this.mSoftFPSAnimationMnger != null && AnimationHandler.this.mSoftFPSAnimationMnger.isEnable() && AnimationHandler.this.shouldDelegateBySoftFps() && !AnimationHandler.this.mSoftFPSAnimationMnger.isRequestVsycing()) {
                    if (SoftFPSUtils.debugAnimation()) {
                        Log.w(SoftFPSUtils.TAG_ANIMATION, "AnimationHandler.doFrame, frameTimeNanos: " + frameTimeNanos + ", s");
                    }
                    AnimationHandler.this.mSoftFPSAnimationMnger.delegateSchedule();
                } else {
                    if (SoftFPSUtils.debugAnimation()) {
                        Log.w(SoftFPSUtils.TAG_ANIMATION, "AnimationHandler.doFrame, frameTimeNanos: " + frameTimeNanos);
                    }
                    AnimationHandler.this.getProvider().postFrameCallback(this);
                }
            }
        }
    };
    private Handler mTraceUIHandler = new Handler(Looper.myLooper());
    private ISoftFPSAnimationMnger mSoftFPSAnimationMnger = null;
    private boolean mIsSoftFPSAnMngerInit = false;
    private Runnable mSoftFPSTask = new Runnable() { // from class: android.animation.AnimationHandler.2
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimationHandler.this.mFrameCallback.doFrame(-1L);
        }
    };
    private boolean mListDirty = false;
    private Choreographer.FrameCallback mPauser = new Choreographer.FrameCallback() { // from class: android.animation.AnimationHandler$$ExternalSyntheticLambda0
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.f$0.lambda$new$0(j);
        }
    };
    HashMap<Integer, Throwable> mDebugAnimTraceMap = new HashMap<>();

    public interface AnimationFrameCallbackProvider {
        long getFrameDelay();

        long getFrameTime();

        void postCommitCallback(Runnable runnable);

        void postFrameCallback(Choreographer.FrameCallback frameCallback);

        void setFrameDelay(long j);
    }

    /* renamed from: android.animation.AnimationHandler$1 */
    class AnonymousClass1 implements Choreographer.FrameCallback {
        AnonymousClass1() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            if (-1 == frameTimeNanos) {
                if (AnimationHandler.this.mAnimationCallbacks.size() > 0) {
                    AnimationHandler.this.getProvider().postFrameCallback(this);
                }
                AnimationHandler.this.doAnimationFrame(System.nanoTime() / 1000000);
                return;
            }
            AnimationHandler.this.doAnimationFrame(AnimationHandler.this.getProvider().getFrameTime());
            if (AnimationHandler.this.mAnimationCallbacks.size() > 0) {
                if (AnimationHandler.this.mSoftFPSAnimationMnger != null && AnimationHandler.this.mSoftFPSAnimationMnger.isEnable() && AnimationHandler.this.shouldDelegateBySoftFps() && !AnimationHandler.this.mSoftFPSAnimationMnger.isRequestVsycing()) {
                    if (SoftFPSUtils.debugAnimation()) {
                        Log.w(SoftFPSUtils.TAG_ANIMATION, "AnimationHandler.doFrame, frameTimeNanos: " + frameTimeNanos + ", s");
                    }
                    AnimationHandler.this.mSoftFPSAnimationMnger.delegateSchedule();
                } else {
                    if (SoftFPSUtils.debugAnimation()) {
                        Log.w(SoftFPSUtils.TAG_ANIMATION, "AnimationHandler.doFrame, frameTimeNanos: " + frameTimeNanos);
                    }
                    AnimationHandler.this.getProvider().postFrameCallback(this);
                }
            }
        }
    }

    public boolean shouldDelegateBySoftFps() {
        if (!SoftFPSUtils.isEnableAppVRRUIRegionPart()) {
            return false;
        }
        Iterator<AnimationFrameCallback> it = this.mAnimationCallbacks.iterator();
        while (it.hasNext()) {
            AnimationFrameCallback cb = it.next();
            if (cb != null && !cb.isEnableSofpt()) {
                if (SoftFPSUtils.debugAnimation()) {
                    Log.w(SoftFPSUtils.TAG_ANIMATION, "shouldDelegateBySoftFps found with system for " + cb.getDes() + ", mSoftFPSAnimationMnger: " + this.mSoftFPSAnimationMnger);
                }
                return false;
            }
        }
        return true;
    }

    private void initSoftFPSAnimationMnger() {
        if (!SoftFPSUtils.isEnableAppVRRUIRegionPart() || this.mIsSoftFPSAnMngerInit || this.mTraceUIHandler.getLooper().getThread() != Looper.getMainLooper().getThread()) {
            return;
        }
        this.mIsSoftFPSAnMngerInit = true;
        if (this.mSoftFPSAnimationMnger == null) {
            this.mSoftFPSAnimationMnger = SoftFPSUtils.createVivoSoftAniManager();
            if (this.mSoftFPSAnimationMnger != null) {
                this.mSoftFPSAnimationMnger.setRequestVsyncTask(this.mSoftFPSTask);
            } else {
                Log.w(SoftFPSUtils.TAG_ANIMATION, "initSoftFPSAnimationMnger init null");
            }
        }
    }

    /* renamed from: android.animation.AnimationHandler$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimationHandler.this.mFrameCallback.doFrame(-1L);
        }
    }

    public static AnimationHandler getInstance() {
        if (sTestHandler != null) {
            return sTestHandler;
        }
        if (sAnimatorHandler.get() == null) {
            sAnimatorHandler.set(new AnimationHandler());
        }
        return sAnimatorHandler.get();
    }

    public static AnimationHandler setTestHandler(AnimationHandler handler) {
        AnimationHandler oldHandler = sTestHandler;
        sTestHandler = handler;
        return oldHandler;
    }

    private static boolean isPauseBgAnimationsEnabledInSystemProperties() {
        return sOverrideAnimatorPausingSystemProperty ? sAnimatorPausingEnabled : SystemProperties.getBoolean("framework.pause_bg_animations.enabled", true);
    }

    public static void setAnimatorPausingEnabled(boolean enable) {
        sAnimatorPausingEnabled = enable;
    }

    public static void setOverrideAnimatorPausingSystemProperty(boolean enable) {
        sOverrideAnimatorPausingSystemProperty = enable;
    }

    public static void removeRequestor(Object requestor) {
        getInstance().requestAnimatorsEnabledImpl(false, requestor);
    }

    public static void requestAnimatorsEnabled(boolean enable, Object requestor) {
        getInstance().requestAnimatorsEnabledImpl(enable, requestor);
    }

    private void requestAnimatorsEnabledImpl(boolean enable, Object requestor) {
        boolean wasEmpty = this.mAnimatorRequestors.isEmpty();
        setAnimatorPausingEnabled(isPauseBgAnimationsEnabledInSystemProperties());
        synchronized (this.mAnimatorRequestors) {
            if (enable) {
                WeakReference<Object> weakRef = null;
                for (int i = this.mAnimatorRequestors.size() - 1; i >= 0; i--) {
                    WeakReference<Object> ref = this.mAnimatorRequestors.get(i);
                    Object referent = ref.get();
                    if (referent == requestor) {
                        weakRef = ref;
                    } else if (referent == null) {
                        this.mAnimatorRequestors.remove(i);
                    }
                }
                if (weakRef == null) {
                    WeakReference<Object> weakRef2 = new WeakReference<>(requestor);
                    this.mAnimatorRequestors.add(weakRef2);
                }
            } else {
                for (int i2 = this.mAnimatorRequestors.size() - 1; i2 >= 0; i2--) {
                    Object referent2 = this.mAnimatorRequestors.get(i2).get();
                    if (referent2 == requestor || referent2 == null) {
                        this.mAnimatorRequestors.remove(i2);
                    }
                }
            }
        }
        if (!sAnimatorPausingEnabled) {
            resumeAnimators();
            return;
        }
        boolean isEmpty = this.mAnimatorRequestors.isEmpty();
        if (wasEmpty != isEmpty) {
            if (!isEmpty) {
                resumeAnimators();
            } else {
                Choreographer.getInstance().postFrameCallbackDelayed(this.mPauser, Animator.getBackgroundPauseDelay());
            }
        }
    }

    private void resumeAnimators() {
        Choreographer.getInstance().removeFrameCallback(this.mPauser);
        for (int i = this.mPausedAnimators.size() - 1; i >= 0; i--) {
            this.mPausedAnimators.get(i).resume();
        }
        this.mPausedAnimators.clear();
    }

    public /* synthetic */ void lambda$new$0(long frameTimeNanos) {
        if (this.mAnimatorRequestors.size() > 0) {
            return;
        }
        for (int i = 0; i < this.mAnimationCallbacks.size(); i++) {
            Object obj = (AnimationFrameCallback) this.mAnimationCallbacks.get(i);
            if (obj instanceof Animator) {
                Animator animator = (Animator) obj;
                if (animator.getTotalDuration() == -1 && !animator.isPaused()) {
                    this.mPausedAnimators.add(animator);
                    animator.pause();
                }
            }
        }
    }

    public void setProvider(AnimationFrameCallbackProvider provider) {
        if (provider == null) {
            this.mProvider = new MyFrameCallbackProvider();
        } else {
            this.mProvider = provider;
        }
    }

    public AnimationFrameCallbackProvider getProvider() {
        if (this.mProvider == null) {
            this.mProvider = new MyFrameCallbackProvider();
        }
        return this.mProvider;
    }

    public void addAnimationFrameCallback(AnimationFrameCallback callback, long delay) {
        if (this.mAnimationCallbacks.size() == 0) {
            getProvider().postFrameCallback(this.mFrameCallback);
        }
        if (!this.mAnimationCallbacks.contains(callback)) {
            if (this.mSaveAnimTrace) {
                if (this.mDebugAnimTraceMap.size() >= 100) {
                    this.mDebugAnimTraceMap.clear();
                }
                this.mDebugAnimTraceMap.put(Integer.valueOf(callback.hashCode()), new Throwable());
            }
            if (this.mAnimationCallbacks.size() == 0) {
                initSoftFPSAnimationMnger();
            }
            this.mAnimationCallbacks.add(callback);
            if (this.mSoftFPSAnimationMnger != null) {
                this.mSoftFPSAnimationMnger.addAnimationCallback(callback, new ISoftFPSAnimationMnger.SoftFPSAnimationCallback() { // from class: android.animation.AnimationHandler.3
                    final /* synthetic */ AnimationFrameCallback val$callback;

                    AnonymousClass3(AnimationFrameCallback callback2) {
                        animationFrameCallback = callback2;
                    }

                    @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
                    public float getVoteRate() {
                        return animationFrameCallback.getVoteRate();
                    }

                    @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
                    public String getDes() {
                        return animationFrameCallback.getDes();
                    }

                    @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
                    public ISoftFPSViewSelfManager getViewManager() {
                        return animationFrameCallback.getViewManager();
                    }
                });
            }
        }
        if (delay > 0) {
            this.mDelayedCallbackStartTime.put(callback2, Long.valueOf(SystemClock.uptimeMillis() + delay));
        }
    }

    /* renamed from: android.animation.AnimationHandler$3 */
    class AnonymousClass3 implements ISoftFPSAnimationMnger.SoftFPSAnimationCallback {
        final /* synthetic */ AnimationFrameCallback val$callback;

        AnonymousClass3(AnimationFrameCallback callback2) {
            animationFrameCallback = callback2;
        }

        @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
        public float getVoteRate() {
            return animationFrameCallback.getVoteRate();
        }

        @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
        public String getDes() {
            return animationFrameCallback.getDes();
        }

        @Override // com.vivo.softopt.ISoftFPSAnimationMnger.SoftFPSAnimationCallback
        public ISoftFPSViewSelfManager getViewManager() {
            return animationFrameCallback.getViewManager();
        }
    }

    public void addOneShotCommitCallback(AnimationFrameCallback callback) {
        if (!this.mCommitCallbacks.contains(callback)) {
            this.mCommitCallbacks.add(callback);
        }
    }

    public void removeCallback(AnimationFrameCallback callback) {
        if (this.mSaveAnimTrace) {
            this.mDebugAnimTraceMap.remove(Integer.valueOf(callback.hashCode()));
        }
        this.mCommitCallbacks.remove(callback);
        this.mDelayedCallbackStartTime.remove(callback);
        int id = this.mAnimationCallbacks.indexOf(callback);
        if (id >= 0) {
            this.mAnimationCallbacks.set(id, null);
            this.mListDirty = true;
            if (this.mSoftFPSAnimationMnger != null) {
                this.mSoftFPSAnimationMnger.removeAnimationCallback(callback);
            }
        }
    }

    public void doAnimationFrame(long frameTime) {
        long currentTime = SystemClock.uptimeMillis();
        int size = this.mAnimationCallbacks.size();
        for (int i = 0; i < size; i++) {
            AnimationFrameCallback callback = this.mAnimationCallbacks.get(i);
            if (callback != null && isCallbackDue(callback, currentTime)) {
                callback.doAnimationFrame(frameTime);
                if (this.mCommitCallbacks.contains(callback)) {
                    getProvider().postCommitCallback(new Runnable() { // from class: android.animation.AnimationHandler.4
                        final /* synthetic */ AnimationFrameCallback val$callback;

                        AnonymousClass4(AnimationFrameCallback callback2) {
                            animationFrameCallback = callback2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnimationHandler.this.commitAnimationFrame(animationFrameCallback, AnimationHandler.this.getProvider().getFrameTime());
                        }
                    });
                }
            }
        }
        cleanUpList();
    }

    /* renamed from: android.animation.AnimationHandler$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ AnimationFrameCallback val$callback;

        AnonymousClass4(AnimationFrameCallback callback2) {
            animationFrameCallback = callback2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimationHandler.this.commitAnimationFrame(animationFrameCallback, AnimationHandler.this.getProvider().getFrameTime());
        }
    }

    public void commitAnimationFrame(AnimationFrameCallback callback, long frameTime) {
        if (!this.mDelayedCallbackStartTime.containsKey(callback) && this.mCommitCallbacks.contains(callback)) {
            callback.commitAnimationFrame(frameTime);
            this.mCommitCallbacks.remove(callback);
        }
    }

    private boolean isCallbackDue(AnimationFrameCallback callback, long currentTime) {
        Long startTime = this.mDelayedCallbackStartTime.get(callback);
        if (startTime == null) {
            return true;
        }
        if (startTime.longValue() < currentTime) {
            this.mDelayedCallbackStartTime.remove(callback);
            return true;
        }
        return false;
    }

    public static int getAnimationCount() {
        AnimationHandler handler = sTestHandler;
        if (handler == null) {
            handler = sAnimatorHandler.get();
        }
        if (handler == null) {
            return 0;
        }
        return handler.getCallbackSize();
    }

    public static void setFrameDelay(long delay) {
        getInstance().getProvider().setFrameDelay(delay);
    }

    public static long getFrameDelay() {
        return getInstance().getProvider().getFrameDelay();
    }

    void autoCancelBasedOn(ObjectAnimator objectAnimator) {
        for (int i = this.mAnimationCallbacks.size() - 1; i >= 0; i--) {
            AnimationFrameCallback cb = this.mAnimationCallbacks.get(i);
            if (cb != null && objectAnimator.shouldAutoCancel(cb)) {
                ((Animator) this.mAnimationCallbacks.get(i)).cancel();
            }
        }
    }

    private void cleanUpList() {
        if (this.mListDirty) {
            for (int i = this.mAnimationCallbacks.size() - 1; i >= 0; i--) {
                if (this.mAnimationCallbacks.get(i) == null) {
                    this.mAnimationCallbacks.remove(i);
                }
            }
            this.mListDirty = false;
        }
    }

    private int getCallbackSize() {
        int count = 0;
        int size = this.mAnimationCallbacks.size();
        for (int i = size - 1; i >= 0; i--) {
            if (this.mAnimationCallbacks.get(i) != null) {
                count++;
            }
        }
        return count;
    }

    public void setSaveAnimTrace(boolean saveAnimTrace) {
        this.mSaveAnimTrace = saveAnimTrace;
        if (!saveAnimTrace) {
            this.mDebugAnimTraceMap.clear();
        }
    }

    public HashMap<Integer, Throwable> getAnimTraceMap() {
        return this.mDebugAnimTraceMap;
    }

    private class MyFrameCallbackProvider implements AnimationFrameCallbackProvider {
        final Choreographer mChoreographer;

        /* synthetic */ MyFrameCallbackProvider(AnimationHandler animationHandler, MyFrameCallbackProviderIA myFrameCallbackProviderIA) {
            this();
        }

        private MyFrameCallbackProvider() {
            this.mChoreographer = Choreographer.getInstance();
        }

        @Override // android.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void postFrameCallback(Choreographer.FrameCallback callback) {
            this.mChoreographer.postFrameCallback(callback);
        }

        @Override // android.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void postCommitCallback(Runnable runnable) {
            this.mChoreographer.postCallback(4, runnable, null);
        }

        @Override // android.animation.AnimationHandler.AnimationFrameCallbackProvider
        public long getFrameTime() {
            return this.mChoreographer.getFrameTime();
        }

        @Override // android.animation.AnimationHandler.AnimationFrameCallbackProvider
        public long getFrameDelay() {
            return Choreographer.getFrameDelay();
        }

        @Override // android.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void setFrameDelay(long delay) {
            Choreographer.setFrameDelay(delay);
        }
    }

    public interface AnimationFrameCallback {
        void commitAnimationFrame(long j);

        boolean doAnimationFrame(long j);

        default boolean isEnableSofpt() {
            return false;
        }

        default float getVoteRate() {
            return -1.0f;
        }

        default String getDes() {
            return "default " + this;
        }

        default ISoftFPSViewSelfManager getViewManager() {
            return null;
        }
    }
}
