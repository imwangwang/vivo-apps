package android.hardware.radio.V1_0;

import java.util.ArrayList;
import vivo.app.adaptiveui.utils.AdaptiveConstant;

/* loaded from: classes2.dex */
public final class SapTransferProtocol {
    public static final int T0 = 0;
    public static final int T1 = 1;

    public static final String toString(int o) {
        if (o == 0) {
            return "T0";
        }
        if (o == 1) {
            return AdaptiveConstant.TIME_BEFORE_MEASURE;
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("T0");
        if ((o & 1) == 1) {
            list.add(AdaptiveConstant.TIME_BEFORE_MEASURE);
            flipped = 0 | 1;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
