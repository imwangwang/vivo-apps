package vivo.app.vperf;

import android.graphics.BLASTBufferQueue;
import android.view.Choreographer;
import android.view.Surface;

/* loaded from: classes5.dex */
public abstract class AbsVivoPerfManager {
    public abstract long getAdjustedAnimationClock(long j);

    public abstract long getFrameDelay(long j, long j2);

    public abstract String getVperfVersion();

    public abstract boolean isFling();

    public abstract boolean isPreAnim();

    public abstract void onRequestNextVsync();

    public abstract int perfAppLaunchIOBoost(int i, String str, String str2, int i2, int... iArr);

    public abstract int perfAppLaunchIOCaculate(int i, String str, boolean z, boolean z2);

    public abstract String perfCommon(int i, int... iArr);

    public abstract String perfDump(int i);

    public abstract void perfEvent(int i, String str);

    public abstract void perfEvent(int i, String str, int i2, int... iArr);

    public abstract int perfGetFeedback(int i, String str);

    public abstract String perfGetProp(String str, String str2);

    public abstract int perfHint(int i, String str);

    public abstract int perfHint(int i, String str, int i2);

    public abstract int perfHint(int i, String str, int i2, int i3);

    public abstract int perfHintAcqRel(int i, int i2, String str);

    public abstract int perfHintAcqRel(int i, int i2, String str, int i3);

    public abstract int perfHintAcqRel(int i, int i2, String str, int i3, int i4);

    public abstract int perfHintAcqRel(int i, int i2, String str, int i3, int i4, int i5, int... iArr);

    public abstract void perfHintAsync(int i, String str);

    public abstract void perfHintAsync(int i, String str, int i2);

    public abstract void perfHintAsync(int i, String str, int i2, int i3);

    public abstract int perfHintRenew(int i, int i2, String str);

    public abstract int perfHintRenew(int i, int i2, String str, int i3);

    public abstract int perfHintRenew(int i, int i2, String str, int i3, int i4);

    public abstract int perfHintRenew(int i, int i2, String str, int i3, int i4, int i5, int... iArr);

    public abstract int perfIOPrefetchStart(int i, String str, String str2);

    public abstract int perfIOPrefetchStop();

    public abstract int perfLockAcqAndRelease(int i, int i2, int i3, int i4, int... iArr);

    public abstract int perfLockAcqAndRelease(int i, int... iArr);

    public abstract int perfLockAcquire(int i, int... iArr);

    public abstract void perfLockAcquireAsync(int i, int... iArr);

    public abstract int perfLockRelease();

    public abstract int perfLockReleaseHandler(int i);

    public abstract int perfUXEngine_events(int i, int i2, String str, int i3);

    public abstract int perfUXEngine_events(int i, int i2, String str, int i3, String str2);

    public abstract String perfUXEngine_trigger(int i);

    public abstract void setAngle(boolean z);

    public abstract void setBLASTBufferQueue(BLASTBufferQueue bLASTBufferQueue);

    public abstract void setDoframeBegin(Choreographer choreographer);

    public abstract void setDoframeEnd(long j);

    public abstract void setFlingFlag(int i);

    public abstract void setFrameInterval(long j);

    public abstract void setMotionType(int i);

    public abstract int setPerfPath(int i, String str, String str2, String str3);

    public abstract void setSurface(Surface surface);

    public abstract void setUITaskStatus(boolean z);

    public abstract void setVsyncIndexFull(boolean z);

    public abstract void setVsyncTime(long j);

    public abstract boolean shouldUseVsync(boolean z);
}
