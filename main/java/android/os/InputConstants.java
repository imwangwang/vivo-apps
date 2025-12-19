package android.os;

/* loaded from: classes3.dex */
public class InputConstants {
    public static final int DEFAULT_DISPATCHING_TIMEOUT_MILLIS = Math.max(Build.HW_TIMEOUT_MULTIPLIER * 5000, (SystemProperties.getInt("persist.vivo.timeout.multiplier", 100) * 5000) / 100);
}
