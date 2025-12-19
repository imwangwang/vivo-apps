package vivo.util;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.view.IWindowManager;
import android.view.InputEvent;
import android.view.InputFilter;

/* loaded from: classes5.dex */
public class FtInputFilterUtil {
    private Context mContext;
    private InputFilterProxy mInputFilterProxy;
    private Looper mLooper;
    private IWindowManager wms;
    private final String TAG = "FtInputFilterUtil";
    private InputFilterListener mFilterListener = null;

    public FtInputFilterUtil(Context context, Looper looper) {
        this.mInputFilterProxy = null;
        this.wms = null;
        this.mContext = null;
        this.mLooper = null;
        this.mContext = context;
        this.mLooper = looper;
        this.wms = IWindowManager.Stub.asInterface(ServiceManager.getService("window"));
        this.mInputFilterProxy = new InputFilterProxy(looper);
    }

    public boolean setInputFilter(InputFilterListener filterListener) {
        this.mFilterListener = filterListener;
        try {
            if (this.mFilterListener == null) {
                this.wms.setInputFilterByPackage(null, this.mContext.getPackageName());
            } else {
                this.mFilterListener.setFilterProxy(this.mInputFilterProxy);
                this.wms.setInputFilterByPackage(this.mInputFilterProxy, this.mContext.getPackageName());
            }
            return true;
        } catch (RemoteException e) {
            return false;
        }
    }

    public static abstract class InputFilterListener {
        InputFilterProxy filterProxy = null;

        public abstract void onInputEvent(InputEvent inputEvent, int i);

        /* JADX INFO: Access modifiers changed from: private */
        public void setFilterProxy(InputFilterProxy proxy) {
            this.filterProxy = proxy;
        }

        public void dispatchInputEvent(InputEvent event, int policyFlags) {
            this.filterProxy.dispatchInputEvent(event, policyFlags);
        }
    }

    private class InputFilterProxy extends InputFilter {
        public InputFilterProxy(Looper looper) {
            super(looper);
        }

        @Override // android.view.InputFilter
        public void onInputEvent(InputEvent event, int policyFlags) {
            if (FtInputFilterUtil.this.mFilterListener != null) {
                FtInputFilterUtil.this.mFilterListener.onInputEvent(event, policyFlags);
            }
        }

        public void dispatchInputEvent(InputEvent event, int policyFlags) {
            super.onInputEvent(event, policyFlags);
        }
    }
}
