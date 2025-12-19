package android.os;

import android.text.TextUtils;
import com.vivo.common.utils.VLog;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class DynamicEffect {
    public static final int PARCEL_TOKEN_DYNAMIC_EFFECT = 10010;
    private static final String TAG = "DynamicEffect";
    private String mPatternJson;

    private DynamicEffect(String patternJson) {
        this.mPatternJson = new String(patternJson);
    }

    public static DynamicEffect create(String json) {
        if (TextUtils.isEmpty(json)) {
            VLog.e(TAG, "VHaptic empty pattern, do nothing");
            return null;
        }
        VLog.d(TAG, "VHaptic tencent create, details: " + json);
        DynamicEffect ret = new DynamicEffect(json);
        return ret;
    }

    public String getPatternInfo() {
        return this.mPatternJson;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DynamicEffect)) {
            return false;
        }
        DynamicEffect other = (DynamicEffect) o;
        return other.mPatternJson.equals(this.mPatternJson);
    }

    public int hashCode() {
        return Objects.hash(this.mPatternJson);
    }

    public String toString() {
        return "DynamicEffect {json=" + this.mPatternJson + "}";
    }
}
