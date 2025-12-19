package android.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes4.dex */
public class ToastLinearLayout extends LinearLayout {
    private boolean isPadOs3;
    private int mHeight;
    private int mWidth;

    public ToastLinearLayout(Context context) {
        this(context, null);
    }

    public ToastLinearLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ToastLinearLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.isPadOs3 = IVigourTierConfig.PAD_OS_3_0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int maxWidth = dp2px(this.isPadOs3 ? 304 : 320);
        int maxHeight = dp2px(144);
        if (this.isPadOs3) {
            super.onMeasure(getMeasuredWidth() > maxWidth ? View.MeasureSpec.makeMeasureSpec(maxWidth, 1073741824) : widthMeasureSpec, getMeasuredHeight() > maxHeight ? View.MeasureSpec.makeMeasureSpec(maxHeight, 1073741824) : heightMeasureSpec);
        } else if (getMeasuredWidth() > maxWidth) {
            onMeasure(View.MeasureSpec.makeMeasureSpec(maxWidth, 1073741824), heightMeasureSpec);
        }
    }

    private int dp2px(int dp) {
        float density = Resources.getSystem().getDisplayMetrics().density;
        return (int) ((dp * density) + 0.5f);
    }
}
