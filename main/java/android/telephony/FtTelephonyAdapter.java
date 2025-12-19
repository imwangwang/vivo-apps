package android.telephony;

import android.content.Context;
import java.lang.reflect.Constructor;

/* loaded from: classes3.dex */
public class FtTelephonyAdapter {
    private static FtTelephony sImpl = null;

    private FtTelephonyAdapter() {
    }

    public static FtTelephony getFtTelephony(Context context) {
        if (sImpl != null) {
            return sImpl;
        }
        if (context == null) {
            return null;
        }
        try {
            Class<?> c = Class.forName("com.android.internal.telephony.FtTelephonyAdapterImpl");
            Constructor<?> constructor = c.getConstructor(Context.class);
            sImpl = (FtTelephony) constructor.newInstance(context);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sImpl;
    }
}
