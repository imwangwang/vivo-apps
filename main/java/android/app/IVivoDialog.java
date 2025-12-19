package android.app;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public interface IVivoDialog {
    void disableSpringEffect(Window window);

    boolean dismissDelayForShowAnimate(View view, Handler handler, Runnable runnable);

    void initWindowSlide(Context context, Window window);

    boolean isVigourStyle(Context context);

    boolean isWindowSliding(MotionEvent motionEvent);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void refreshWindowParams();

    boolean resetWindowAnimationsForInput(View view, Window window, boolean z);

    void setCancelOnSlideDown(boolean z);

    void setCancelOnTouchOutside(boolean z);

    void setVivoDialogGravity(Window window, Context context);

    void setWindowSlide(boolean z);

    void updateCancelable(boolean z);

    void updateContentMargin(Window window, Context context);

    void updateWindowSlide(MotionEvent motionEvent);
}
