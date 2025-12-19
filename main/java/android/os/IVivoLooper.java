package android.os;

import android.util.Printer;

/* loaded from: classes3.dex */
public interface IVivoLooper {
    void beginDispatch(Message message);

    void dump(String str, Handler handler, Printer printer);

    void dump(String str, Printer printer);

    void postDispatch();

    void setMonitor(Object obj);
}
