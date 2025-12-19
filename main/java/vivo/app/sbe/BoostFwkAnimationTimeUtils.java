package vivo.app.sbe;

import android.os.SystemClock;

/* loaded from: classes5.dex */
public class BoostFwkAnimationTimeUtils {
    private static ThreadLocal<AnimationState> sAnimationStateNano = new ThreadLocal<AnimationState>() { // from class: vivo.app.sbe.BoostFwkAnimationTimeUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public AnimationState initialValue() {
            return new AnimationState();
        }
    };

    private static class AnimationState {
        boolean animationClockLocked;
        long currentVsyncTimeNanos;
        long lastReportedTimeNanos;

        private AnimationState() {
        }
    }

    public static void lockAnimationClockNanos(long vsyncNanos) {
        AnimationState state = sAnimationStateNano.get();
        state.animationClockLocked = true;
        state.currentVsyncTimeNanos = vsyncNanos;
    }

    public static void unlockAnimationClockNanos() {
        sAnimationStateNano.get().animationClockLocked = false;
    }

    public static long currentAnimationTimeNanos() {
        AnimationState state = sAnimationStateNano.get();
        if (state.animationClockLocked) {
            return Math.max(state.currentVsyncTimeNanos, state.lastReportedTimeNanos);
        }
        state.lastReportedTimeNanos = SystemClock.uptimeNanos();
        return state.lastReportedTimeNanos;
    }
}
