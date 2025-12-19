package android.inputmethodservice.navigationbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import android.widget.Scroller;

/* loaded from: classes2.dex */
public class ImeQuickSwitchScrollView extends ScrollView {
    private Scroller mScroller;

    public ImeQuickSwitchScrollView(Context context) {
        super(context);
        init(context);
    }

    public ImeQuickSwitchScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ImeQuickSwitchScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public void slowSmoothScrollTo(int fx, int fy, int duration) {
        int dx = fx - getScrollX();
        int dy = fy - getScrollY();
        this.mScroller.startScroll(getScrollX(), getScrollY(), dx, dy, duration);
        lambda$onDrawScrollBars$5();
    }

    private void init(Context context) {
        setScroller(new Scroller(context));
    }

    private void setScroller(Scroller scroller) {
        this.mScroller = scroller;
    }

    @Override // android.widget.ScrollView
    public void fling(int velocityY) {
        super.fling(velocityY);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            postInvalidate();
        }
    }
}
