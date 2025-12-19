package vivo.app.springkit.utils;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes5.dex */
public class VivoUtils {
    private static ThreadLocal<AnimationState> sAnimationStateNano = new ThreadLocal<AnimationState>() { // from class: vivo.app.springkit.utils.VivoUtils.1
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        public AnimationState initialValue() {
            return new AnimationState();
        }
    };
    private static long sFrameIntervalNanos = 0;

    private static class AnimationState {
        boolean animationClockLocked;
        long currentVsyncTimeNanos;
        long lastReportedTimeNanos;

        /* synthetic */ AnimationState(AnimationStateIA animationStateIA) {
            this();
        }

        private AnimationState() {
        }
    }

    /* renamed from: vivo.app.springkit.utils.VivoUtils$1 */
    class AnonymousClass1 extends ThreadLocal<AnimationState> {
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        public AnimationState initialValue() {
            return new AnimationState();
        }
    }

    public static void lockAnimationClockNanos(long vsyncNanos) {
        AnimationState state = sAnimationStateNano.get();
        state.animationClockLocked = true;
        state.currentVsyncTimeNanos = vsyncNanos;
    }

    public static boolean isAnimationClockLocked() {
        return sAnimationStateNano.get().animationClockLocked;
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

    public static void setFrameInterval(long frameInterval) {
        sFrameIntervalNanos = frameInterval;
    }

    public static long getFrameInterval() {
        return sFrameIntervalNanos;
    }

    public static String getPropertyString(String key, String defaultValue) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> clazz = Class.forName("android.os.SystemProperties");
            Method get = clazz.getMethod("get", String.class, String.class);
            String value = (String) get.invoke(clazz, key, defaultValue);
            return value;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static boolean isRtl() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static int getRefreshRate(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService("window");
        Display display = wm.getDefaultDisplay();
        float rate = display.getRefreshRate();
        if (rate >= 20.0f && rate < 59.0f) {
            return 30;
        }
        if (rate >= 59.0f && rate < 65.0f) {
            return 60;
        }
        if (rate >= 65.0f && rate < 90.0f) {
            return 72;
        }
        if (rate >= 90.0f && rate < 120.0f) {
            return 90;
        }
        if (rate >= 120.0f && rate < 140.0f) {
            return 120;
        }
        if (rate >= 140.0f && rate < 150.0f) {
            return 144;
        }
        return (int) rate;
    }
}
