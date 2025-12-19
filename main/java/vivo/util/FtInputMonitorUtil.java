package vivo.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.ServiceManager;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import com.vivo.common.utils.VLog;

/* loaded from: classes5.dex */
public class FtInputMonitorUtil {
    private Context mContext;
    private IWindowManager mWms;
    private final String TAG = "FtInputMonitorUtil";
    private InputEventReceiver mInputEventReceiver = null;
    private InputChannel mInputChannel = null;
    private boolean mIsRegisted = false;
    private Handler mHandler = null;
    private MonitorInputListener mMonitorInputListener = null;

    public interface MonitorInputListener {
        boolean onInputEvent(InputEvent inputEvent);
    }

    public FtInputMonitorUtil(Context context) {
        this.mWms = null;
        this.mContext = null;
        this.mContext = context;
        this.mWms = IWindowManager.Stub.asInterface(ServiceManager.getService("window"));
    }

    public boolean registerInputMoniter(MonitorInputListener monitorInputListener) {
        return registerInputMoniter(monitorInputListener, false);
    }

    public boolean registerInputMoniter(MonitorInputListener monitorInputListener, boolean useVsync) {
        return registerInputMoniter(monitorInputListener, useVsync, this.mContext.getMainLooper());
    }

    public boolean registerInputMoniter(MonitorInputListener monitorInputListener, boolean useVsync, Looper looper) {
        if (this.mIsRegisted) {
            throw new IllegalStateException("One FtInputMonitorUtil object only can register one MonitorInputListener.");
        }
        if (looper == null) {
            looper = this.mContext.getMainLooper();
            VLog.w("FtInputMonitorUtil", "specified looper is null, so we use main thread by default");
        }
        if (looper.getThread() != Thread.currentThread()) {
            VLog.w("FtInputMonitorUtil", "Register and receive events not int the same thread, exception such as ANR, NE may be triggered. looper:" + looper.toString() + " currentThread:" + Thread.currentThread());
        }
        this.mHandler = new Handler(looper);
        try {
            this.mMonitorInputListener = monitorInputListener;
            String pkg = this.mContext.getPackageName();
            this.mInputChannel = this.mWms.monitorInputByDisplay("input_hook_" + pkg, 0);
            if (useVsync) {
                this.mInputEventReceiver = new BatchedHookInputEventReceiver(this.mInputChannel, looper, Choreographer.getInstance());
            } else {
                this.mInputEventReceiver = new HookInputEventReceiver(this.mInputChannel, looper);
            }
            this.mIsRegisted = true;
            return true;
        } catch (Exception e) {
            this.mIsRegisted = false;
            this.mHandler = null;
            VLog.e("FtInputMonitorUtil", "registerInputMoniter cause exception ", e);
            return false;
        }
    }

    public void unRegisterInputMoniter() {
        if (this.mHandler != null && this.mHandler.getLooper().getThread() != Thread.currentThread()) {
            VLog.e("FtInputMonitorUtil", "unRegisterInputMoniter not in same thread, post to run unregister");
            this.mHandler.post(new Runnable() { // from class: vivo.util.FtInputMonitorUtil$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$unRegisterInputMoniter$0();
                }
            });
        } else {
            if (this.mHandler == null) {
                VLog.e("FtInputMonitorUtil", "unRegisterInputMoniter mHandler is null");
            }
            lambda$unRegisterInputMoniter$0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unRegisterInput, reason: merged with bridge method [inline-methods] */
    public void lambda$unRegisterInputMoniter$0() {
        if (!this.mIsRegisted) {
            return;
        }
        this.mIsRegisted = false;
        if (this.mInputEventReceiver != null) {
            this.mInputEventReceiver.dispose();
        }
        if (this.mInputChannel != null) {
            this.mInputChannel.dispose();
        }
    }

    private class HookInputEventReceiver extends InputEventReceiver {
        public HookInputEventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
        }

        @Override // android.view.InputEventReceiver
        public void onInputEvent(InputEvent event) {
            boolean handled = false;
            try {
                if (FtInputMonitorUtil.this.mMonitorInputListener != null) {
                    handled = FtInputMonitorUtil.this.mMonitorInputListener.onInputEvent(event);
                }
            } finally {
                finishInputEvent(event, false);
            }
        }
    }

    private class BatchedHookInputEventReceiver extends BatchedInputEventReceiver {
        public BatchedHookInputEventReceiver(InputChannel inputChannel, Looper looper, Choreographer choreographer) {
            super(inputChannel, looper, choreographer);
        }

        @Override // android.view.InputEventReceiver
        public void onInputEvent(InputEvent event) {
            boolean handled = false;
            try {
                if (FtInputMonitorUtil.this.mMonitorInputListener != null) {
                    handled = FtInputMonitorUtil.this.mMonitorInputListener.onInputEvent(event);
                }
            } finally {
                finishInputEvent(event, false);
            }
        }
    }
}
