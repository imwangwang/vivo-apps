package android.widget;

import android.app.INotificationManager;
import android.app.ITransientNotification;
import android.app.ITransientNotificationCallback;
import android.compat.Compatibility;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.IAccessibilityManager;
import android.widget.flags.Flags;
import com.android.internal.R;
import com.android.internal.util.Preconditions;
import com.vivo.common.utils.VLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class Toast {
    private static final long CHANGE_TEXT_TOASTS_IN_THE_SYSTEM = 147798919;
    public static final int LENGTH_LONG = 1;
    public static final int LENGTH_SHORT = 0;
    static final String TAG = "Toast";
    static final boolean localLOGV = false;
    private static INotificationManager sService;
    private final List<Callback> mCallbacks;
    private final Context mContext;
    private int mDisplayId;
    int mDuration;
    private final Handler mHandler;
    private View mNextView;
    final TN mTN;
    private CharSequence mText;
    private final Binder mToken;
    private static boolean isTierOS = IVigourTierConfig.VIGOUR_OVER_SEAS_OS;
    private static boolean isOverFos12 = true;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    public Toast(Context context) {
        this(context, null);
    }

    public Toast(Context context, Looper looper) {
        this.mDisplayId = -1;
        this.mContext = context;
        this.mToken = new Binder();
        Looper looper2 = getLooper(looper);
        this.mHandler = new Handler(looper2);
        this.mCallbacks = new ArrayList();
        this.mTN = new TN(context, context.getPackageName(), this.mToken, this.mCallbacks, looper2);
        this.mTN.mY = context.getResources().getDimensionPixelSize(R.dimen.toast_y_offset);
        this.mTN.mGravity = context.getResources().getInteger(R.integer.config_toastDefaultGravity);
    }

    private Looper getLooper(Looper looper) {
        if (looper != null) {
            return looper;
        }
        return (Looper) Preconditions.checkNotNull(Looper.myLooper(), "Can't toast on a thread that has not called Looper.prepare()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, java.lang.ref.WeakReference<android.view.View>] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.view.View, java.lang.ref.WeakReference<android.view.View>] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.widget.Toast$TN] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void show() {
        ?? r5;
        TN tn;
        ?? r4;
        CharSequence charSequence;
        if (Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM)) {
            Preconditions.checkState((this.mNextView == null && this.mText == null) ? false : true, "You must either set a text or a view");
        } else if (this.mNextView == null) {
            throw new RuntimeException("setView must have been called");
        }
        INotificationManager service = getService();
        String opPackageName = this.mContext.getOpPackageName();
        TN tn2 = this.mTN;
        if (Flags.toastNoWeakref()) {
            tn2.mNextView = this.mNextView;
        } else {
            tn2.mNextViewWeakRef = new WeakReference<>(this.mNextView);
        }
        boolean zIsUiContext = this.mContext.isUiContext();
        boolean zEnqueueToast = false;
        if (!isTierOS) {
            if ("com.tencent.mm".equals(opPackageName) && this.mNextView != null) {
                TextView textView = (TextView) this.mNextView.findViewById(16908299);
                charSequence = null;
                if (textView != null) {
                    CharSequence text = textView.getText();
                    String string = this.mContext.getResources().getString(51250581);
                    charSequence = text;
                    if (text != null) {
                        boolean zContains = text.toString().contains(string);
                        charSequence = text;
                        if (zContains) {
                            VLog.d(TAG, "Toast : " + ((Object) text) + "-----from pkg (" + opPackageName + ") return");
                            return;
                        }
                    }
                }
            }
            r5 = charSequence;
            if ("com.tencent.tmgp.sgame".equals(opPackageName)) {
                r5 = charSequence;
                if (this.mNextView != null) {
                    TextView textView2 = (TextView) this.mNextView.findViewById(16908299);
                    r5 = charSequence;
                    if (textView2 != null) {
                        r5 = 1096810496;
                        textView2.setTextSize(2, 14.0f);
                    }
                }
            }
        }
        ?? r42 = -1;
        r42 = -1;
        int displayId = this.mDisplayId != -1 ? this.mDisplayId : this.mContext.getDisplayId();
        try {
            try {
            } catch (RemoteException e) {
            } catch (Throwable th) {
                th = th;
            }
        } catch (RemoteException e2) {
            r42 = 0;
            r5 = tn2;
        } catch (Throwable th2) {
            th = th2;
            r42 = 0;
            r5 = tn2;
        }
        if (!Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM)) {
            r42 = 0;
            TN tn3 = tn2;
            zEnqueueToast = service.enqueueToast(opPackageName, this.mToken, tn3, this.mDuration, zIsUiContext, displayId);
            r5 = tn3;
        } else {
            if (this.mNextView != null) {
                try {
                    zEnqueueToast = service.enqueueToast(opPackageName, this.mToken, tn2, this.mDuration, zIsUiContext, displayId);
                    r42 = 0;
                    r5 = tn2;
                    r4 = r42;
                    tn = r5;
                    if (Flags.toastNoWeakref() || zEnqueueToast) {
                    }
                } catch (RemoteException e3) {
                    r42 = 0;
                    r5 = tn2;
                    r4 = r42;
                    tn = r5;
                    if (!Flags.toastNoWeakref() || zEnqueueToast) {
                        return;
                    }
                    tn.mNextViewWeakRef = r4;
                    tn.mNextView = r4;
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    r42 = 0;
                    r5 = tn2;
                    if (Flags.toastNoWeakref() && !zEnqueueToast) {
                        r5.mNextViewWeakRef = r42;
                        r5.mNextView = r42;
                    }
                    throw th;
                }
                tn.mNextViewWeakRef = r4;
                tn.mNextView = r4;
                return;
            }
            r42 = 0;
            r5 = tn2;
            zEnqueueToast = service.enqueueTextToast(opPackageName, this.mToken, this.mText, this.mDuration, zIsUiContext, displayId, new CallbackBinder(this.mCallbacks, this.mHandler));
        }
        r4 = r42;
        tn = r5;
        if (Flags.toastNoWeakref()) {
        }
    }

    public void cancel() {
        if (Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM) && this.mNextView == null) {
            try {
                getService().cancelToast(this.mContext.getOpPackageName(), this.mToken);
            } catch (RemoteException e) {
            }
        } else {
            this.mTN.cancel();
        }
    }

    @Deprecated
    public void setView(View view) {
        this.mNextView = view;
    }

    @Deprecated
    public View getView() {
        return this.mNextView;
    }

    public void setDuration(int duration) {
        this.mDuration = duration;
        this.mTN.mDuration = duration;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setMargin(float horizontalMargin, float verticalMargin) {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "setMargin() shouldn't be called on text toasts, the values won't be used");
        }
        this.mTN.mHorizontalMargin = horizontalMargin;
        this.mTN.mVerticalMargin = verticalMargin;
    }

    public float getHorizontalMargin() {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "getHorizontalMargin() shouldn't be called on text toasts, the result may not reflect actual values.");
        }
        return this.mTN.mHorizontalMargin;
    }

    public float getVerticalMargin() {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "getVerticalMargin() shouldn't be called on text toasts, the result may not reflect actual values.");
        }
        return this.mTN.mVerticalMargin;
    }

    public void setGravity(int gravity, int xOffset, int yOffset) {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "setGravity() shouldn't be called on text toasts, the values won't be used");
        }
        this.mTN.mGravity = gravity;
        this.mTN.mX = xOffset;
        this.mTN.mY = yOffset;
    }

    public int getGravity() {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "getGravity() shouldn't be called on text toasts, the result may not reflect actual values.");
        }
        return this.mTN.mGravity;
    }

    public int getXOffset() {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "getXOffset() shouldn't be called on text toasts, the result may not reflect actual values.");
        }
        return this.mTN.mX;
    }

    public int getYOffset() {
        if (isSystemRenderedTextToast()) {
            Log.e(TAG, "getYOffset() shouldn't be called on text toasts, the result may not reflect actual values.");
        }
        return this.mTN.mY;
    }

    private boolean isSystemRenderedTextToast() {
        return Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM) && this.mNextView == null;
    }

    public void addCallback(Callback callback) {
        Preconditions.checkNotNull(callback);
        synchronized (this.mCallbacks) {
            this.mCallbacks.add(callback);
        }
    }

    public void removeCallback(Callback callback) {
        synchronized (this.mCallbacks) {
            this.mCallbacks.remove(callback);
        }
    }

    public WindowManager.LayoutParams getWindowParams() {
        if (Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM)) {
            if (this.mNextView != null) {
                return this.mTN.mParams;
            }
            return null;
        }
        return this.mTN.mParams;
    }

    public static Toast makeText(Context context, CharSequence text, int duration) {
        return makeText(context, (Looper) null, text, duration);
    }

    public static Toast makeText(Context context, CharSequence text, int duration, int displayId) {
        return makeText(context, (Looper) null, text, duration, displayId);
    }

    public static Toast makeText(Context context, Looper looper, CharSequence text, int duration) {
        return makeText(context, looper, text, duration, -1);
    }

    public static Toast makeText(Context context, Looper looper, CharSequence text, int duration, int displayId) {
        Toast result = new Toast(context, looper);
        if (Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM)) {
            result.mText = text;
        } else {
            result.mNextView = ToastPresenter.getTextToastView(context, text);
        }
        result.mDuration = duration;
        result.mDisplayId = displayId;
        return result;
    }

    public static Toast makeCustomToastWithIcon(Context context, Looper looper, CharSequence text, int duration, Drawable icon) {
        if (icon == null) {
            throw new IllegalArgumentException("Drawable icon should not be null for makeCustomToastWithIcon");
        }
        Toast result = new Toast(context, looper);
        result.mNextView = ToastPresenter.getTextToastViewWithIcon(context, text, icon);
        result.mDuration = duration;
        return result;
    }

    public static Toast makeText(Context context, int resId, int duration) throws Resources.NotFoundException {
        return makeText(context, context.getResources().getText(resId), duration);
    }

    public void setText(int resId) {
        setText(this.mContext.getText(resId));
    }

    public void setText(CharSequence s) {
        if (Compatibility.isChangeEnabled(CHANGE_TEXT_TOASTS_IN_THE_SYSTEM)) {
            if (this.mNextView != null) {
                throw new IllegalStateException("Text provided for custom toast, remove previous setView() calls if you want a text toast instead.");
            }
            this.mText = s;
        } else {
            if (this.mNextView == null) {
                throw new RuntimeException("This Toast was not created with Toast.makeText()");
            }
            TextView tv = (TextView) this.mNextView.findViewById(16908299);
            if (tv == null) {
                throw new RuntimeException("This Toast was not created with Toast.makeText()");
            }
            if (ToastPresenter.getToastBackgroundAppName() != null) {
                StringBuilder displayedText = new StringBuilder();
                displayedText.append(ToastPresenter.getToastBackgroundAppName()).append(": ").append(s).toString();
                tv.lambda$setTextAsync$0(displayedText);
                return;
            }
            tv.lambda$setTextAsync$0(s);
        }
    }

    public TN getTn() {
        return this.mTN;
    }

    public static INotificationManager getService() {
        if (sService != null) {
            return sService;
        }
        sService = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
        return sService;
    }

    public static class TN extends ITransientNotification.Stub {
        private static final int CANCEL = 2;
        private static final int HIDE = 1;
        private static final int SHOW = 0;
        private final WeakReference<List<Callback>> mCallbacks;
        int mDuration;
        int mGravity;
        final Handler mHandler;
        float mHorizontalMargin;
        View mNextView;
        WeakReference<View> mNextViewWeakRef;
        final String mPackageName;
        private final WindowManager.LayoutParams mParams;
        private final ToastPresenter mPresenter;
        final Binder mToken;
        float mVerticalMargin;
        View mView;
        WindowManager mWM;
        int mX;
        int mY;

        TN(Context context, String packageName, Binder token, List<Callback> callbacks, Looper looper) {
            IAccessibilityManager accessibilityManager = IAccessibilityManager.Stub.asInterface(ServiceManager.getService(Context.ACCESSIBILITY_SERVICE));
            this.mPresenter = new ToastPresenter(context, accessibilityManager, Toast.getService(), packageName);
            this.mParams = this.mPresenter.getLayoutParams();
            this.mPackageName = packageName;
            this.mToken = token;
            this.mCallbacks = new WeakReference<>(callbacks);
            this.mHandler = new Handler(looper, null) { // from class: android.widget.Toast.TN.1
                AnonymousClass1(Looper looper2, Handler.Callback callback) {
                    super(looper2, callback);
                }

                @Override // android.os.Handler
                public void handleMessage(Message msg) {
                    switch (msg.what) {
                        case 0:
                            IBinder token2 = (IBinder) msg.obj;
                            TN.this.handleShow(token2);
                            break;
                        case 1:
                            TN.this.handleHide();
                            if (Flags.toastNoWeakref()) {
                                TN.this.mNextView = null;
                                break;
                            } else {
                                TN.this.mNextViewWeakRef = null;
                                break;
                            }
                        case 2:
                            TN.this.handleHide();
                            if (Flags.toastNoWeakref()) {
                                TN.this.mNextView = null;
                            } else {
                                TN.this.mNextViewWeakRef = null;
                            }
                            try {
                                Toast.getService().cancelToast(TN.this.mPackageName, TN.this.mToken);
                                break;
                            } catch (RemoteException e) {
                                return;
                            }
                    }
                }
            };
        }

        /* renamed from: android.widget.Toast$TN$1 */
        class AnonymousClass1 extends Handler {
            AnonymousClass1(Looper looper2, Handler.Callback callback) {
                super(looper2, callback);
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 0:
                        IBinder token2 = (IBinder) msg.obj;
                        TN.this.handleShow(token2);
                        break;
                    case 1:
                        TN.this.handleHide();
                        if (Flags.toastNoWeakref()) {
                            TN.this.mNextView = null;
                            break;
                        } else {
                            TN.this.mNextViewWeakRef = null;
                            break;
                        }
                    case 2:
                        TN.this.handleHide();
                        if (Flags.toastNoWeakref()) {
                            TN.this.mNextView = null;
                        } else {
                            TN.this.mNextViewWeakRef = null;
                        }
                        try {
                            Toast.getService().cancelToast(TN.this.mPackageName, TN.this.mToken);
                            break;
                        } catch (RemoteException e) {
                            return;
                        }
                }
            }
        }

        private List<Callback> getCallbacks() {
            synchronized (this.mCallbacks) {
                if (this.mCallbacks.get() != null) {
                    return new ArrayList(this.mCallbacks.get());
                }
                return new ArrayList();
            }
        }

        @Override // android.app.ITransientNotification
        public void show(IBinder windowToken) {
            this.mHandler.obtainMessage(0, windowToken).sendToTarget();
        }

        @Override // android.app.ITransientNotification
        public void hide() {
            this.mHandler.obtainMessage(1).sendToTarget();
        }

        public void cancel() {
            this.mHandler.obtainMessage(2).sendToTarget();
        }

        public void handleShow(IBinder windowToken) {
            Flags.toastNoWeakref();
            if (this.mHandler.hasMessages(2) || this.mHandler.hasMessages(1)) {
                return;
            }
            if (Flags.toastNoWeakref()) {
                if (this.mNextView != null && this.mView != this.mNextView) {
                    handleHide();
                    this.mView = this.mNextView;
                    if (this.mView != null) {
                        this.mPresenter.show(this.mView, this.mToken, windowToken, this.mDuration, this.mGravity, this.mX, this.mY, this.mHorizontalMargin, this.mVerticalMargin, new CallbackBinder(getCallbacks(), this.mHandler));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.mNextViewWeakRef != null && this.mView != this.mNextViewWeakRef.get()) {
                handleHide();
                this.mView = this.mNextViewWeakRef.get();
                if (this.mView != null) {
                    this.mPresenter.show(this.mView, this.mToken, windowToken, this.mDuration, this.mGravity, this.mX, this.mY, this.mHorizontalMargin, this.mVerticalMargin, new CallbackBinder(getCallbacks(), this.mHandler));
                }
            }
        }

        public void handleHide() {
            if (this.mView != null) {
                Preconditions.checkState(this.mView == this.mPresenter.getView(), "Trying to hide toast view different than the last one displayed");
                this.mPresenter.hide(new CallbackBinder(getCallbacks(), this.mHandler));
                this.mView = null;
            }
        }

        public View getNextView() {
            if (Flags.toastNoWeakref()) {
                return this.mNextView;
            }
            if (this.mNextViewWeakRef != null) {
                return this.mNextViewWeakRef.get();
            }
            return null;
        }
    }

    public static abstract class Callback {
        public void onToastShown() {
        }

        public void onToastHidden() {
        }
    }

    static class CallbackBinder extends ITransientNotificationCallback.Stub {
        private final List<Callback> mCallbacks;
        private final Handler mHandler;

        /* synthetic */ CallbackBinder(List list, Handler handler, CallbackBinderIA callbackBinderIA) {
            this(list, handler);
        }

        private CallbackBinder(List<Callback> callbacks, Handler handler) {
            this.mCallbacks = callbacks;
            this.mHandler = handler;
        }

        @Override // android.app.ITransientNotificationCallback
        public void onToastShown() {
            this.mHandler.post(new Runnable() { // from class: android.widget.Toast$CallbackBinder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onToastShown$0();
                }
            });
        }

        public /* synthetic */ void lambda$onToastShown$0() {
            for (Callback callback : getCallbacks()) {
                callback.onToastShown();
            }
        }

        @Override // android.app.ITransientNotificationCallback
        public void onToastHidden() {
            this.mHandler.post(new Runnable() { // from class: android.widget.Toast$CallbackBinder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onToastHidden$1();
                }
            });
        }

        public /* synthetic */ void lambda$onToastHidden$1() {
            for (Callback callback : getCallbacks()) {
                callback.onToastHidden();
            }
        }

        private List<Callback> getCallbacks() {
            ArrayList arrayList;
            synchronized (this.mCallbacks) {
                arrayList = new ArrayList(this.mCallbacks);
            }
            return arrayList;
        }
    }

    public static Toast makeText(Context context, int iconResId, int mainTextResId, int subTextResId, int duration) throws Resources.NotFoundException {
        return makeText(context, iconResId, context.getResources().getText(mainTextResId), context.getResources().getText(subTextResId), duration);
    }

    public static Toast makeText(Context context, int iconResId, CharSequence mainText, CharSequence subText, int duration) {
        if (!isOverFos12) {
            return makeText(context, mainText, duration);
        }
        Drawable iconDrawable = context.getDrawable(iconResId);
        return makeText(context, null, iconDrawable, mainText, subText, duration);
    }

    public static Toast makeText(Context context, Drawable iconDrawable, CharSequence mainText, CharSequence subText, int duration) {
        if (!isOverFos12) {
            return makeText(context, mainText, duration);
        }
        return makeText(context, null, iconDrawable, mainText, subText, duration);
    }

    public static Toast makeText(Context context, Looper looper, Drawable iconDrawable, CharSequence mainText, CharSequence subText, int duration) {
        Toast result = new Toast(context, looper);
        View v = ToastPresenter.getTextToastView(context, iconDrawable, mainText, subText);
        result.mNextView = v;
        result.mDuration = duration;
        return result;
    }
}
