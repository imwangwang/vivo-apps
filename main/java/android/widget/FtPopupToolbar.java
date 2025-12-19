package android.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.vivo.internal.R;

/* loaded from: classes4.dex */
public class FtPopupToolbar implements View.OnClickListener {
    private static final String TAG = "PopupToolbar";
    private static final int viewItemPaddingEnd = 2;
    private static final int viewItemPaddingStart = 2;
    private int ID_ARROW;
    private int ID_LEFT;
    private int ID_MIDDLE;
    private int ID_RIGHT;
    private int ID_WHOLE;
    private int ITEM_STYLE;
    private boolean isEditable;
    protected ImageView mArrowImg;
    private float mArrowXPos;
    protected Context mContext;
    protected LinearLayout mHorizontalLayout;
    protected View mHostView;
    private int mHostViewLocX;
    private int mHostViewLocY;
    private boolean mIsTextView;
    private LayoutInflater mLayoutInflater;
    protected final int mMinPaddinTop;
    private OnItemClickListener mOnItemClickListener;
    protected View mPopupToolbarView;
    private PopupWindow mPopupWindow;
    private TextViewToolbarRegulator mRegulator;
    private Resources mRes;
    private int mScreenWidth;
    protected PopupToolLayout mToolBarViewGroup;
    protected int mPopupWindowLocX = 0;
    protected int mPopupWindowLocY = 0;
    private int mArrowLocX = -1;
    protected int mArrowHeight = 0;
    protected int mArrowWidth = 0;
    private int mItemBackgroundPadding = 0;
    private boolean isShouldShowBelow = false;
    private final int mMinpaddingStart = 30;
    private boolean isWhiteStyle = true;

    public interface OnItemClickListener {
        void onItemClick(View view);
    }

    public FtPopupToolbar(View hostView) {
        this.mScreenWidth = 1080;
        this.ID_LEFT = !this.isWhiteStyle ? 50465749 : 50465750;
        this.ID_RIGHT = !this.isWhiteStyle ? 50465762 : 50465763;
        this.ID_WHOLE = !this.isWhiteStyle ? 50465771 : 50465772;
        this.ID_MIDDLE = !this.isWhiteStyle ? 50465736 : 50465737;
        this.ID_ARROW = 50465760;
        this.ITEM_STYLE = 51315168;
        this.mRegulator = null;
        this.mIsTextView = false;
        this.mArrowXPos = 0.0f;
        this.mHostView = hostView;
        if (this.mHostView instanceof TextView) {
            this.mIsTextView = true;
        }
        this.mContext = this.mHostView.getContext();
        this.mRes = this.mContext.getResources();
        this.mMinPaddinTop = this.mRes.getDimensionPixelSize(51118310);
        WindowManager wm = (WindowManager) this.mContext.getSystemService("window");
        Point size = new Point();
        wm.getDefaultDisplay().getSize(size);
        this.mScreenWidth = size.x;
        this.mRegulator = new TextViewToolbarRegulator(this.mContext);
        init();
    }

    private void setLayoutDirectionFromHostView() {
        if (this.mHostView != null && this.mPopupToolbarView != null) {
            this.mPopupToolbarView.setLayoutDirection(this.mHostView.getLayoutDirection());
        }
    }

    protected boolean isSupportHandlers() {
        ViewGroup.LayoutParams params = this.mHostView.getRootView().getLayoutParams();
        if (!(params instanceof WindowManager.LayoutParams)) {
            return false;
        }
        WindowManager.LayoutParams windowParams = (WindowManager.LayoutParams) params;
        boolean windowSupportsHandles = windowParams.type < 1000 || windowParams.type > 1999;
        return windowSupportsHandles;
    }

    private void init() {
        this.mLayoutInflater = LayoutInflater.from(this.mContext);
        this.mPopupToolbarView = this.mLayoutInflater.inflate(50528438, (ViewGroup) null);
        this.mToolBarViewGroup = new PopupToolLayout(this, this.mContext);
        this.mArrowImg = (ImageView) this.mPopupToolbarView.findViewById(51184033);
        if (this.isWhiteStyle) {
            this.mArrowImg.setVisibility(8);
        }
        this.mPopupWindow = new PopupWindow(this.mPopupToolbarView, -2, -2);
        this.mPopupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mPopupWindow.setOutsideTouchable(true);
        this.mPopupWindow.setClippingEnabled(false);
        this.mPopupWindow.setInputMethodMode(2);
        this.mPopupWindow.setWindowLayoutType(1002);
        this.mHorizontalLayout = (LinearLayout) this.mPopupToolbarView.findViewById(51183807);
        this.mHorizontalLayout.addView(this.mToolBarViewGroup);
        TypedArray a = this.mContext.obtainStyledAttributes(null, R.styleable.TextViewToolbar, !this.isWhiteStyle ? 50397385 : 50397386, 51315012);
        this.ID_LEFT = a.getResourceId(6, this.ID_LEFT);
        this.ID_MIDDLE = a.getResourceId(3, this.ID_MIDDLE);
        this.ID_RIGHT = a.getResourceId(4, this.ID_RIGHT);
        this.ID_WHOLE = a.getResourceId(5, this.ID_WHOLE);
        this.ID_ARROW = a.getResourceId(0, this.ID_ARROW);
        this.ITEM_STYLE = a.getResourceId(2, this.ITEM_STYLE);
        a.recycle();
        this.mArrowImg.setImageResource(this.ID_ARROW);
        this.mArrowImg.measure(0, 0);
        this.mArrowHeight = this.mArrowImg.getMeasuredHeight();
        this.mArrowWidth = this.mArrowImg.getMeasuredWidth();
    }

    public boolean isShowing() {
        return this.mPopupWindow.isShowing();
    }

    public void hide() {
        this.mPopupWindow.dismiss();
    }

    private boolean updateToolbarItemsBg() {
        int childNum = this.mToolBarViewGroup.getChildCount();
        if (childNum < 1) {
            new Throwable("no item find in popupToolbar");
        }
        int[] visibilityItems = new int[10];
        int visibilityItemsNum = 0;
        for (int i = 0; i < childNum; i++) {
            if (this.mToolBarViewGroup.getChildAt(i).getVisibility() == 0) {
                visibilityItems[visibilityItemsNum] = i;
                visibilityItemsNum++;
            }
        }
        if (visibilityItemsNum == 0) {
            Log.w(TAG, "There is no visible item need to show");
            return false;
        }
        if (1 == visibilityItemsNum) {
            this.mToolBarViewGroup.getChildAt(visibilityItems[0]).setBackgroundResource(this.ID_WHOLE);
        } else {
            Boolean isRtl = Boolean.valueOf(isRtl());
            this.mToolBarViewGroup.getChildAt(visibilityItems[0]).setBackgroundResource(isRtl.booleanValue() ? this.ID_RIGHT : this.ID_LEFT);
            this.mToolBarViewGroup.getChildAt(visibilityItems[visibilityItemsNum - 1]).setBackgroundResource(isRtl.booleanValue() ? this.ID_LEFT : this.ID_RIGHT);
            if (visibilityItemsNum > 2) {
                for (int i2 = 1; i2 < visibilityItemsNum - 1; i2++) {
                    this.mToolBarViewGroup.getChildAt(visibilityItems[i2]).setBackgroundResource(this.ID_MIDDLE);
                }
            }
        }
        if (this.mItemBackgroundPadding == 0) {
            Rect padding = new Rect();
            this.mToolBarViewGroup.getChildAt(visibilityItems[0]).getBackground().getPadding(padding);
            this.mItemBackgroundPadding = padding.left;
        }
        return true;
    }

    private void updateViewSize() throws Resources.NotFoundException {
        int[] dimen = new int[2];
        getAvailableDimen(dimen);
        this.mRegulator.adjust(this.mToolBarViewGroup, dimen);
    }

    public void show() throws Resources.NotFoundException {
        if (isSupportHandlers()) {
            Log.e(TAG, "the hostView window type is not support PopupToolbar");
        }
        int[] location = new int[2];
        this.mHostView.getLocationInWindow(location);
        this.mHostViewLocX = location[0];
        this.mHostViewLocY = location[1];
        if (isShowing()) {
            return;
        }
        setLayoutDirectionFromHostView();
        if (!updateToolbarItemsBg()) {
            return;
        }
        updateViewSize();
        calculatePosition();
        updateArrowPosition();
        Log.d(TAG, "x:" + this.mPopupWindowLocX + "y:" + this.mPopupWindowLocY);
        this.mPopupWindow.showAtLocation(this.mHostView, 0, this.mPopupWindowLocX, this.mPopupWindowLocY);
    }

    protected void updateArrowPosition() {
        if (this.mArrowLocX < 0) {
            if (isRtl()) {
                if (this.mIsTextView) {
                    this.mArrowLocX = (this.mPopupWindowLocX + this.mToolBarViewGroup.getMeasuredWidth()) - ((int) (this.mArrowXPos + (this.mArrowWidth / 2)));
                } else {
                    this.mArrowLocX = (this.mPopupWindowLocX + this.mToolBarViewGroup.getMeasuredWidth()) - ((this.mHostViewLocX + (this.mHostView.getMeasuredWidth() / 2)) + (this.mArrowWidth / 2));
                }
            } else if (this.mIsTextView) {
                this.mArrowLocX = (int) ((this.mArrowXPos - this.mPopupWindowLocX) - (this.mArrowWidth / 2));
            } else {
                this.mArrowLocX = (this.mHostViewLocX - this.mPopupWindowLocX) + ((this.mHostView.getMeasuredWidth() / 2) - (this.mArrowWidth / 2));
            }
        }
        if (this.mArrowLocX < this.mItemBackgroundPadding) {
            this.mArrowLocX = this.mItemBackgroundPadding + 2;
        } else if (this.mArrowLocX > ((this.mToolBarViewGroup.getMeasuredWidth() - this.mItemBackgroundPadding) - this.mArrowWidth) - 2) {
            this.mArrowLocX = ((this.mToolBarViewGroup.getMeasuredWidth() - this.mItemBackgroundPadding) - this.mArrowWidth) - 2;
        }
        if (!this.isShouldShowBelow) {
            this.mArrowImg.setPaddingRelative(this.mArrowLocX, this.mToolBarViewGroup.getMeasuredHeight(), 0, 0);
        } else {
            this.mArrowImg.setPaddingRelative(0, 0, this.mArrowLocX, 0);
            this.mHorizontalLayout.setPadding(0, this.mArrowImg.getMeasuredHeight(), 0, 0);
        }
        this.mArrowLocX = -1;
        if (!this.isWhiteStyle && this.mArrowImg.getVisibility() != 0) {
            this.mArrowImg.setVisibility(0);
        }
    }

    public void setFocusable(boolean focusable) {
        this.mPopupWindow.setFocusable(focusable);
    }

    public boolean isOutsideTouchable() {
        return this.mPopupWindow.isOutsideTouchable();
    }

    public void setOutsideTouchable(boolean touchable) {
        this.mPopupWindow.setOutsideTouchable(touchable);
    }

    public void setArrowPosition(int poisitionX) {
        this.mArrowLocX = poisitionX;
    }

    public void setPopupToolbarPosition(int x, int y) {
    }

    protected void calculatePosition() {
        isShouldShowBelowHost(this.mHostViewLocY);
        this.mArrowXPos = -1.0f;
        if (this.mIsTextView && getTextViewLayout((TextView) this.mHostView) != null) {
            TextView textView = (TextView) this.mHostView;
            Layout layout = getTextViewLayout((TextView) this.mHostView);
            float start = Float.MAX_VALUE;
            float end = Float.MIN_VALUE;
            int lineCount = layout.getLineCount();
            for (int i = 0; i < lineCount; i++) {
                start = Math.min(start, layout.getLineLeft(i));
                end = Math.max(end, layout.getLineRight(i));
            }
            this.mArrowXPos = this.mHostViewLocX + (((Math.max(start, 0.0f) + Math.max(end, 0.0f)) / 2.0f) - textView.getScrollX()) + textView.getTotalPaddingLeft();
            this.mPopupWindowLocX = (int) (this.mArrowXPos - (this.mToolBarViewGroup.getMeasuredWidth() / 2));
        } else {
            this.mToolBarViewGroup.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.mPopupWindowLocX = (this.mHostViewLocX + (this.mHostView.getWidth() / 2)) - (this.mToolBarViewGroup.getMeasuredWidth() / 2);
        }
        if (this.mPopupWindowLocX + this.mToolBarViewGroup.getMeasuredWidth() + 30 > this.mScreenWidth) {
            this.mPopupWindowLocX = (this.mScreenWidth - 30) - this.mToolBarViewGroup.getMeasuredWidth();
        } else if (this.mPopupWindowLocX < 30) {
            this.mPopupWindowLocX = 30;
        }
        if (!this.isShouldShowBelow) {
            this.mPopupWindowLocY = (this.mHostViewLocY - this.mToolBarViewGroup.getMeasuredHeight()) - this.mArrowHeight;
            Log.d(TAG, "1:" + this.mHostViewLocY + "2:" + this.mToolBarViewGroup.getMeasuredHeight());
        } else {
            this.mPopupWindowLocY = this.mHostViewLocY + this.mHostView.getHeight();
            Log.d(TAG, "2");
        }
    }

    private Layout getTextViewLayout(TextView textView) {
        if (textView == null) {
            return null;
        }
        Layout layout = textView.getLayout();
        if (layout == null) {
            return textView.getLayout();
        }
        return layout;
    }

    private void isShouldShowBelowHost(int ScreenY) {
        Log.d(TAG, "mMinPaddinTop:" + this.mMinPaddinTop + "screenY:" + ScreenY);
        if (this.mMinPaddinTop > ScreenY) {
            this.mArrowImg.setRotation(180.0f);
            this.isShouldShowBelow = true;
        } else {
            this.isShouldShowBelow = false;
        }
    }

    public void initItemTextView(int id, int textResId) {
        TextView textView = new TextView(this.mContext, null, this.ITEM_STYLE, 51315168);
        if (this.isWhiteStyle) {
            textView.setTextColor(this.mContext.getResources().getColor(50856226, null));
        }
        textView.setNightMode(0);
        textView.setGravity(17);
        textView.setMaxLines(2);
        textView.setText(textResId);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        initView(id, textView);
    }

    public void initItemImageView(int id, int imgResId) {
        ImageView imageView = new ImageView(this.mContext, null, this.ITEM_STYLE, 51315168);
        imageView.setImageResource(imgResId);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        initView(id, imageView);
    }

    private void initView(int id, View view) {
        view.setId(id);
        view.setOnClickListener(this);
        this.mToolBarViewGroup.addView(view);
    }

    public void setItemVisibilityById(int id, int visibility) {
        View view = this.mToolBarViewGroup.findViewById(id);
        view.setVisibility(visibility);
    }

    public void hideAllItems() {
        for (int i = 0; i < this.mToolBarViewGroup.getChildCount(); i++) {
            this.mToolBarViewGroup.getChildAt(i).setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.mOnItemClickListener != null) {
            this.mOnItemClickListener.onItemClick(v);
        }
    }

    public void setOnItemClickListener(OnItemClickListener l) {
        this.mOnItemClickListener = l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRtl() {
        return this.mHostView != null && this.mHostView.getLayoutDirection() == 1;
    }

    class PopupToolLayout extends ViewGroup {
        private static final int MAX_ITEM_COUNT = 6;
        private Drawable mDivider;
        private int mDividerWidth;
        private int mWindowWidth;

        public PopupToolLayout(FtPopupToolbar this$0, Context context) {
            this(this$0, context, null);
        }

        public PopupToolLayout(FtPopupToolbar this$0, Context context, AttributeSet attrs) {
            this(this$0, context, attrs, 0);
        }

        public PopupToolLayout(FtPopupToolbar this$0, Context context, AttributeSet attrs, int defStyleAttr) {
            this(context, attrs, defStyleAttr, 0);
        }

        public PopupToolLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
            super(context, attrs, defStyleAttr, defStyleRes);
            setWillNotDraw(false);
            WindowManager wm = (WindowManager) context.getSystemService("window");
            Point size = new Point();
            wm.getDefaultDisplay().getSize(size);
            this.mWindowWidth = Math.min(size.x, size.y);
            this.mDivider = context.getResources().getDrawable(50465744, null);
            this.mDividerWidth = this.mDivider.getIntrinsicWidth();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            int position;
            if (this.mDivider == null || !isShowDivider()) {
                return;
            }
            int count = getChildCount();
            boolean isLayoutRtl = FtPopupToolbar.this.isRtl();
            for (int i = 0; i < count; i++) {
                View child = getChildAt(i);
                if (child != null && child.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
                    if (isLayoutRtl) {
                        position = child.getRight();
                    } else {
                        int position2 = child.getLeft();
                        position = position2 - this.mDividerWidth;
                    }
                    drawDivider(canvas, position);
                }
            }
        }

        private boolean hasDividerBeforeChildAt(int childIndex) {
            if (childIndex == 0) {
                return false;
            }
            if (childIndex == getChildCount()) {
                return true;
            }
            for (int i = childIndex - 1; i >= 0; i--) {
                if (getChildAt(i).getVisibility() != 8) {
                    return true;
                }
            }
            return false;
        }

        private void drawDivider(Canvas canvas, int left) {
            this.mDivider.setBounds(left, 0, this.mDividerWidth + left, getHeight());
            this.mDivider.draw(canvas);
        }

        @Override // android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int count = getChildCount();
            int visibleCount = 0;
            int measuredWidth = 0;
            int measuredHeight = 0;
            for (int i = 0; i < count; i++) {
                View child = getChildAt(i);
                if (child.getVisibility() == 0) {
                    visibleCount++;
                    child.measure(widthMeasureSpec, heightMeasureSpec);
                    measuredWidth += child.getMeasuredWidth();
                    measuredHeight = Math.max(measuredHeight, child.getMeasuredHeight());
                }
            }
            setMeasuredDimension(measuredWidth + (isShowDivider() ? (visibleCount - 1) * this.mDividerWidth : 0), measuredHeight);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int l, int t, int r, int b) {
            int count = getChildCount();
            int left = 0;
            int start = 0;
            int dir = 1;
            if (FtPopupToolbar.this.isRtl()) {
                start = count - 1;
                dir = -1;
            }
            for (int i = 0; i < count; i++) {
                int childIndex = (dir * i) + start;
                View child = getChildAt(childIndex);
                if (child.getVisibility() == 0) {
                    child.layout(left, 0, child.getMeasuredWidth() + left, child.getMeasuredHeight());
                    left += child.getMeasuredWidth() + (isShowDivider() ? this.mDividerWidth : 0);
                }
            }
        }

        private boolean isShowDivider() {
            return false;
        }
    }

    private void getAvailableDimen(int[] dimen) throws Resources.NotFoundException {
        int leftSpaceLen = this.mContext.getResources().getDimensionPixelOffset(51118436);
        int rightSpaceLen = this.mContext.getResources().getDimensionPixelOffset(51118437);
        Rect rect = new Rect();
        this.mToolBarViewGroup.getRootView().getWindowVisibleDisplayFrame(rect);
        dimen[0] = ((rect.right - rect.left) - leftSpaceLen) - rightSpaceLen;
        dimen[1] = rect.bottom - rect.top;
    }

    class TextViewToolbarRegulator {
        private int MAX_HEIGHT_TOLERANCE;
        private int MAX_WIDTH_TOLERANCE;
        private Context mContext;
        private ViewGroup mToolbarGroup;
        private String TAG = "toolbar";
        private boolean Debug = false;
        private int LEFT_SPACE_WIDTH = 20;
        private int RIGHT_SPACE_WIDHT = 20;
        private int originViewWidth = 0;
        private int originViewHeight = 0;
        private int availableAreaWidth = 0;
        private int availableAreaHeight = 0;
        private boolean isViewChanged = false;

        private class AdjustViewInfo {
            TextView[] adjustView;
            int extraWidth;
            int[] marginWidth;
            int maxWidth;
            int[] measuredWidth;
            int viewCount;

            private AdjustViewInfo() {
                this.adjustView = null;
                this.measuredWidth = null;
                this.marginWidth = null;
                this.viewCount = 0;
                this.extraWidth = 0;
                this.maxWidth = 0;
            }
        }

        public TextViewToolbarRegulator(Context con) {
            this.MAX_WIDTH_TOLERANCE = 20;
            this.MAX_HEIGHT_TOLERANCE = 20;
            this.mContext = con;
            this.MAX_WIDTH_TOLERANCE = (int) (this.MAX_WIDTH_TOLERANCE * con.getResources().getDisplayMetrics().density);
            this.MAX_HEIGHT_TOLERANCE = (int) (this.MAX_HEIGHT_TOLERANCE * con.getResources().getDisplayMetrics().density);
        }

        protected boolean adjust(ViewGroup view, int[] dimen) {
            this.mToolbarGroup = view;
            if (this.mToolbarGroup == null || !needChange(dimen[0], dimen[1])) {
                return false;
            }
            return layout();
        }

        private boolean layout() {
            TextView adjustView = null;
            AdjustViewInfo info = getAdjustInformation();
            boolean isDuplicateLine = false;
            if (info == null) {
                return false;
            }
            log(this.TAG, "viewCount = " + info.viewCount + "\nextraWidth = " + info.extraWidth + "\nmaxWidth = " + info.maxWidth);
            for (int i = info.viewCount - 1; i >= 0; i--) {
                adjustView = info.adjustView[i];
                adjustView.getPaint();
                if (info.extraWidth + info.maxWidth < info.measuredWidth[i] + info.marginWidth[i]) {
                    int requiredWidth = getProperWidth(adjustView, info.extraWidth + info.maxWidth);
                    log(this.TAG, " requiredWidth = " + requiredWidth);
                    adjustView.setMaxLines(2);
                    adjustView.setMaxWidth(requiredWidth - info.marginWidth[i]);
                    info.extraWidth += info.maxWidth - requiredWidth;
                    isDuplicateLine = true;
                } else {
                    adjustView.setMaxWidth(info.measuredWidth[i]);
                    info.extraWidth += info.maxWidth - (info.measuredWidth[i] + info.marginWidth[i]);
                }
            }
            changeAllItemHeight(adjustView, isDuplicateLine);
            return true;
        }

        /* renamed from: android.widget.FtPopupToolbar$TextViewToolbarRegulator$1ViewDimension, reason: invalid class name */
        class C1ViewDimension {
            int margin;
            int width;

            C1ViewDimension() {
            }

            int getAreaWidth() {
                return this.width + this.margin;
            }
        }

        private AdjustViewInfo getAdjustInformation() {
            int viewCount = this.mToolbarGroup.getChildCount();
            int adjustWidth = this.availableAreaWidth;
            int textViewCount = 0;
            AdjustViewInfo info = new AdjustViewInfo();
            C1ViewDimension[] viewDimen = new C1ViewDimension[viewCount];
            info.adjustView = new TextView[viewCount];
            info.measuredWidth = new int[viewCount];
            info.marginWidth = new int[viewCount];
            for (int i = 0; i < viewCount; i++) {
                View itemView = this.mToolbarGroup.getChildAt(i);
                viewDimen[i] = new C1ViewDimension();
                if (itemView.getVisibility() == 0) {
                    if (!(itemView instanceof TextView)) {
                        itemView.measure(0, 0);
                        adjustWidth -= itemView.getMeasuredWidth();
                    } else {
                        textViewCount++;
                        Paint paint = ((TextView) itemView).getPaint();
                        itemView.getLayoutParams();
                        viewDimen[i].width = ((int) paint.measureText(((TextView) itemView).getText().toString())) + itemView.getPaddingLeft() + itemView.getPaddingRight();
                        viewDimen[i].margin = 0;
                    }
                }
            }
            if (textViewCount == 0) {
                return null;
            }
            info.maxWidth = adjustWidth / textViewCount;
            for (int i2 = 0; i2 < viewCount; i2++) {
                View itemView2 = this.mToolbarGroup.getChildAt(i2);
                if (itemView2.getVisibility() == 0 && (itemView2 instanceof TextView)) {
                    if (viewDimen[i2].getAreaWidth() > info.maxWidth) {
                        int j = 0;
                        while (j < info.viewCount && info.measuredWidth[j] <= viewDimen[i2].getAreaWidth()) {
                            j++;
                        }
                        for (int k = info.viewCount; k > j; k--) {
                            info.adjustView[k] = info.adjustView[k - 1];
                            info.measuredWidth[k] = info.measuredWidth[k - 1];
                        }
                        info.adjustView[j] = (TextView) itemView2;
                        info.measuredWidth[j] = viewDimen[i2].width;
                        info.marginWidth[j] = viewDimen[i2].margin;
                        info.viewCount++;
                    } else {
                        ((TextView) itemView2).setMaxWidth(viewDimen[i2].width);
                        info.extraWidth += info.maxWidth - viewDimen[i2].getAreaWidth();
                    }
                }
            }
            return info;
        }

        private void changeAllItemHeight(TextView textView, boolean isDuplicateLine) {
            int adjustLineHeight = this.originViewHeight;
            int itemCnt = this.mToolbarGroup.getChildCount();
            if (textView != null && isDuplicateLine) {
                adjustLineHeight += textView.getLineHeight();
                log(this.TAG, " origin = " + this.originViewHeight + " lineHeight = " + textView.getLineHeight());
            }
            for (int i = 0; i < itemCnt; i++) {
                View itemView = this.mToolbarGroup.getChildAt(i);
                itemView.setMinimumHeight(adjustLineHeight);
            }
        }

        protected boolean needChange(int usableWidth, int usableHeight) {
            this.mToolbarGroup.measure(0, 0);
            int requiredWidth = this.mToolbarGroup.getMeasuredWidth();
            int requiredHeight = this.mToolbarGroup.getMeasuredHeight();
            this.availableAreaWidth = usableWidth;
            this.availableAreaHeight = usableHeight;
            if (!this.isViewChanged) {
                this.originViewWidth = requiredWidth;
                this.originViewHeight = requiredHeight;
                this.isViewChanged = true;
            }
            return true;
        }

        protected int getProperWidth(TextView view, int maxWidth) {
            String str = view.getText().toString();
            Paint paint = view.getPaint();
            int properPos = 0;
            if (str.length() <= 1 || ((int) paint.measureText(str)) >= maxWidth * 2) {
                return maxWidth;
            }
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                if (((int) paint.measureText(str.substring(0, i + 1))) < ((int) paint.measureText(str.substring(i + 1, str.length())))) {
                    i++;
                } else {
                    properPos = i + 1;
                    break;
                }
            }
            if (i >= str.length() - 1) {
                properPos = str.length() - 1;
            }
            int firstLineLen = (int) paint.measureText(str.substring(0, properPos));
            int secondLineLen = (int) paint.measureText(str.substring(properPos, str.length()));
            int max = firstLineLen > secondLineLen ? firstLineLen : secondLineLen;
            int padding = view.getPaddingLeft() + view.getPaddingRight();
            int margin = 0;
            ViewGroup.LayoutParams vParam = view.getLayoutParams();
            if (vParam instanceof ViewGroup.LayoutParams) {
                margin = 0;
            }
            return max + padding + margin;
        }

        private void log(String tag, String str) {
            if (this.Debug) {
                Log.d(tag, str);
            }
        }
    }
}
