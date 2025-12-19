package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class PreferenceCategoryDividerLayout extends LinearLayout {
    private boolean isHideDivider;
    private Drawable mDividerDrawable;
    private ImageView mDividerImg;
    private TextView mTitle;

    public PreferenceCategoryDividerLayout(Context context) {
        this(context, null);
    }

    public PreferenceCategoryDividerLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PreferenceCategoryDividerLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        int[] dividerImgAttrs = {16843284};
        TypedArray ta = context.obtainStyledAttributes(dividerImgAttrs);
        this.mDividerDrawable = ta.getDrawable(0);
        ta.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        if (childCount == 2) {
            if (getChildAt(0) instanceof ImageView) {
                this.mDividerImg = (ImageView) getChildAt(0);
            }
            if (getChildAt(1) instanceof TextView) {
                this.mTitle = (TextView) getChildAt(1);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        if (this.isHideDivider || this.mDividerImg == null) {
            return;
        }
        if (this.mTitle != null && "".equals(this.mTitle.getText())) {
            this.mDividerImg.setBackground(this.mDividerDrawable);
        } else {
            this.mDividerImg.setBackgroundResource(50464634);
        }
        if (this.mTitle != null) {
            this.mTitle.getMeasuredWidth();
        }
        this.mDividerImg.getBackground().setAlpha(255);
        this.mDividerImg.setVisibility(0);
    }

    protected void showDivider(boolean isShowDivider) {
        if (this.mDividerImg == null) {
            return;
        }
        if (isShowDivider) {
            this.mDividerImg.getBackground().setAlpha(255);
            this.mDividerImg.setVisibility(0);
        } else {
            this.isHideDivider = true;
            this.mDividerImg.setVisibility(8);
        }
    }
}
