package vivo.app.clipboard;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;

/* loaded from: classes5.dex */
public class VivoSupClipboardService extends Service {
    public static final boolean DEBUG = true;
    private static final String TAG = "VivoSupClipboardService";
    private IBinder mBinder;
    private Context mContext;
    private IVivoSupClipboardService mVivoSupClipboardService;

    public VivoSupClipboardService() {
        VLog.d(TAG, TAG);
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoSupClipboardService = vivoSystemFrameworkFactory.createVivoSupClipboardService();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        if (this.mVivoSupClipboardService != null) {
            this.mContext = this;
            this.mBinder = this.mVivoSupClipboardService.getVivoSupClipboardService(this);
            VLog.d(TAG, "VivoSupClipboardService onCreate Context:" + this.mContext + " Binder:" + this.mBinder);
            this.mVivoSupClipboardService.registerBbkLogReceiver(this.mContext);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mVivoSupClipboardService.unregisterBbkLogReceiver(this.mContext);
    }
}
