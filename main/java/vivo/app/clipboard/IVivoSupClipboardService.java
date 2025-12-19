package vivo.app.clipboard;

import android.content.Context;
import android.os.IBinder;

/* loaded from: classes5.dex */
public interface IVivoSupClipboardService {
    IBinder getVivoSupClipboardService(Context context);

    void registerBbkLogReceiver(Context context);

    void unregisterBbkLogReceiver(Context context);
}
