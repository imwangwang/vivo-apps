package android.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.ViewHierarchyEncoder;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.RemoteViews;
import com.android.internal.R;
import com.android.internal.policy.DecorView;
import com.vivo.common.utils.VLog;
import java.io.IOException;
import java.util.ArrayList;

@RemoteViews.RemoteView
/* loaded from: classes4.dex */
public class FrameLayout extends ViewGroup {
    private static final int DEFAULT_CHILD_GRAVITY = 8388659;
    static final String LOG_TAG = "FrameLayout";

    @ViewDebug.ExportedProperty(category = "padding")
    private int mForegroundPaddingBottom;

    @ViewDebug.ExportedProperty(category = "padding")
    private int mForegroundPaddingLeft;

    @ViewDebug.ExportedProperty(category = "padding")
    private int mForegroundPaddingRight;

    @ViewDebug.ExportedProperty(category = "padding")
    private int mForegroundPaddingTop;
    private final ArrayList<View> mMatchParentChildren;

    @ViewDebug.ExportedProperty(category = "measurement")
    boolean mMeasureAllChildren;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int UNSPECIFIED_GRAVITY = -1;
        public int gravity;

        public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<LayoutParams> {
            private int mLayout_gravityId;
            private boolean mPropertiesMapped = false;

            @Override // android.view.inspector.InspectionCompanion
            public void mapProperties(PropertyMapper propertyMapper) {
                this.mLayout_gravityId = propertyMapper.mapGravity("layout_gravity", 16842931);
                this.mPropertiesMapped = true;
            }

            @Override // android.view.inspector.InspectionCompanion
            public void readProperties(LayoutParams node, PropertyReader propertyReader) {
                if (!this.mPropertiesMapped) {
                    throw new InspectionCompanion.UninitializedPropertyMapException();
                }
                propertyReader.readGravity(this.mLayout_gravityId, node.gravity);
            }
        }

        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            this.gravity = -1;
            TypedArray a = c.obtainStyledAttributes(attrs, R.styleable.FrameLayout_Layout);
            this.gravity = a.getInt(0, -1);
            a.recycle();
        }

        public LayoutParams(int width, int height) {
            super(width, height);
            this.gravity = -1;
        }

        public LayoutParams(int width, int height, int gravity) {
            super(width, height);
            this.gravity = -1;
            this.gravity = gravity;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.gravity = -1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.gravity = -1;
        }

        public LayoutParams(LayoutParams source) {
            super((ViewGroup.MarginLayoutParams) source);
            this.gravity = -1;
            this.gravity = source.gravity;
        }
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<FrameLayout> {
        private int mMeasureAllChildrenId;
        private boolean mPropertiesMapped = false;

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper propertyMapper) {
            this.mMeasureAllChildrenId = propertyMapper.mapBoolean("measureAllChildren", 16843018);
            this.mPropertiesMapped = true;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void readProperties(FrameLayout node, PropertyReader propertyReader) {
            if (!this.mPropertiesMapped) {
                throw new InspectionCompanion.UninitializedPropertyMapException();
            }
            propertyReader.readBoolean(this.mMeasureAllChildrenId, node.getMeasureAllChildren());
        }
    }

    public FrameLayout(Context context) {
        super(context);
        this.mMeasureAllChildren = false;
        this.mForegroundPaddingLeft = 0;
        this.mForegroundPaddingTop = 0;
        this.mForegroundPaddingRight = 0;
        this.mForegroundPaddingBottom = 0;
        this.mMatchParentChildren = new ArrayList<>(1);
    }

    public FrameLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FrameLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FrameLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mMeasureAllChildren = false;
        this.mForegroundPaddingLeft = 0;
        this.mForegroundPaddingTop = 0;
        this.mForegroundPaddingRight = 0;
        this.mForegroundPaddingBottom = 0;
        this.mMatchParentChildren = new ArrayList<>(1);
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.FrameLayout, defStyleAttr, defStyleRes);
        saveAttributeDataForStyleable(context, R.styleable.FrameLayout, attrs, a, defStyleAttr, defStyleRes);
        if (a.getBoolean(0, false)) {
            setMeasureAllChildren(true);
        }
        a.recycle();
    }

    @Override // android.view.View
    @RemotableViewMethod
    public void setForegroundGravity(int foregroundGravity) {
        if (getForegroundGravity() != foregroundGravity) {
            super.setForegroundGravity(foregroundGravity);
            Drawable foreground = getForeground();
            if (getForegroundGravity() == 119 && foreground != null) {
                Rect padding = new Rect();
                if (foreground.getPadding(padding)) {
                    this.mForegroundPaddingLeft = padding.left;
                    this.mForegroundPaddingTop = padding.top;
                    this.mForegroundPaddingRight = padding.right;
                    this.mForegroundPaddingBottom = padding.bottom;
                }
            } else {
                this.mForegroundPaddingLeft = 0;
                this.mForegroundPaddingTop = 0;
                this.mForegroundPaddingRight = 0;
                this.mForegroundPaddingBottom = 0;
            }
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    int getPaddingLeftWithForeground() {
        return isForegroundInsidePadding() ? Math.max(this.mPaddingLeft, this.mForegroundPaddingLeft) : this.mPaddingLeft + this.mForegroundPaddingLeft;
    }

    int getPaddingRightWithForeground() {
        return isForegroundInsidePadding() ? Math.max(this.mPaddingRight, this.mForegroundPaddingRight) : this.mPaddingRight + this.mForegroundPaddingRight;
    }

    private int getPaddingTopWithForeground() {
        return isForegroundInsidePadding() ? Math.max(this.mPaddingTop, this.mForegroundPaddingTop) : this.mPaddingTop + this.mForegroundPaddingTop;
    }

    private int getPaddingBottomWithForeground() {
        return isForegroundInsidePadding() ? Math.max(this.mPaddingBottom, this.mForegroundPaddingBottom) : this.mPaddingBottom + this.mForegroundPaddingBottom;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width;
        int height;
        int i;
        int count = getChildCount();
        boolean measureMatchParentChildren = (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) ? false : true;
        this.mMatchParentChildren.clear();
        int heightUsed = getHeightUsedForVivoFreeform();
        int childState = 0;
        int maxHeight = 0;
        int maxWidth = 0;
        int childState2 = 0;
        while (childState < count) {
            View child = getChildAt(childState);
            if (this.mMeasureAllChildren || child.getVisibility() != 8) {
                i = childState;
                measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, heightUsed);
                LayoutParams lp = (LayoutParams) child.getLayoutParams();
                int maxWidth2 = Math.max(maxWidth, child.getMeasuredWidth() + lp.leftMargin + lp.rightMargin);
                int maxHeight2 = Math.max(maxHeight, child.getMeasuredHeight() + lp.topMargin + lp.bottomMargin);
                int childState3 = combineMeasuredStates(childState2, child.getMeasuredState());
                if (measureMatchParentChildren && (lp.width == -1 || lp.height == -1)) {
                    this.mMatchParentChildren.add(child);
                }
                maxWidth = maxWidth2;
                maxHeight = maxHeight2;
                childState2 = childState3;
            } else {
                i = childState;
            }
            childState = i + 1;
        }
        int childState4 = childState2;
        int i2 = -1;
        int maxWidth3 = maxWidth + getPaddingLeftWithForeground() + getPaddingRightWithForeground();
        int maxHeight3 = Math.max(maxHeight + getPaddingTopWithForeground() + getPaddingBottomWithForeground(), getSuggestedMinimumHeight());
        int maxWidth4 = Math.max(maxWidth3, getSuggestedMinimumWidth());
        Drawable drawable = getForeground();
        if (drawable != null) {
            maxHeight3 = Math.max(maxHeight3, drawable.getMinimumHeight());
            maxWidth4 = Math.max(maxWidth4, drawable.getMinimumWidth());
        }
        setMeasuredDimension(resolveSizeAndState(maxWidth4, widthMeasureSpec, childState4), resolveSizeAndState(maxHeight3, heightMeasureSpec, childState4 << 16));
        int count2 = this.mMatchParentChildren.size();
        if (count2 > 1) {
            int i3 = 0;
            while (i3 < count2) {
                View child2 = this.mMatchParentChildren.get(i3);
                ViewGroup.MarginLayoutParams lp2 = (ViewGroup.MarginLayoutParams) child2.getLayoutParams();
                if (lp2.width == i2) {
                    int width2 = Math.max(0, (((getMeasuredWidth() - getPaddingLeftWithForeground()) - getPaddingRightWithForeground()) - lp2.leftMargin) - lp2.rightMargin);
                    width = View.MeasureSpec.makeMeasureSpec(width2, 1073741824);
                } else {
                    width = getChildMeasureSpec(widthMeasureSpec, getPaddingLeftWithForeground() + getPaddingRightWithForeground() + lp2.leftMargin + lp2.rightMargin, lp2.width);
                }
                if (lp2.height == i2) {
                    int height2 = Math.max(0, (((getMeasuredHeight() - getPaddingTopWithForeground()) - getPaddingBottomWithForeground()) - lp2.topMargin) - lp2.bottomMargin);
                    height = View.MeasureSpec.makeMeasureSpec(height2, 1073741824);
                } else {
                    height = getChildMeasureSpec(heightMeasureSpec, getPaddingTopWithForeground() + getPaddingBottomWithForeground() + lp2.topMargin + lp2.bottomMargin, lp2.height);
                }
                child2.measure(width, height);
                i3++;
                i2 = -1;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        layoutChildren(left, top, right, bottom, false);
    }

    void layoutChildren(int left, int top, int right, int bottom, boolean forceLeftGravity) {
        int count;
        int parentLeft;
        int parentRight;
        int parentTop;
        int parentBottom;
        int childLeft;
        int childTop;
        int count2 = getChildCount();
        int parentLeft2 = getPaddingLeftWithForeground();
        int parentRight2 = (right - left) - getPaddingRightWithForeground();
        int parentTop2 = getPaddingTopWithForeground();
        int parentBottom2 = (bottom - top) - getPaddingBottomWithForeground();
        int i = 0;
        while (i < count2) {
            View child = getChildAt(i);
            if (child.getVisibility() == 8) {
                count = count2;
                parentLeft = parentLeft2;
                parentRight = parentRight2;
                parentTop = parentTop2;
                parentBottom = parentBottom2;
            } else {
                LayoutParams lp = (LayoutParams) child.getLayoutParams();
                int width = child.getMeasuredWidth();
                int height = child.getMeasuredHeight();
                int gravity = lp.gravity;
                if (gravity == -1) {
                    gravity = DEFAULT_CHILD_GRAVITY;
                }
                int layoutDirection = getLayoutDirection();
                int absoluteGravity = Gravity.getAbsoluteGravity(gravity, layoutDirection);
                int verticalGravity = gravity & 112;
                switch (absoluteGravity & 7) {
                    case 1:
                        count = count2;
                        int count3 = parentRight2 - parentLeft2;
                        childLeft = ((((count3 - width) / 2) + parentLeft2) + lp.leftMargin) - lp.rightMargin;
                        break;
                    case 5:
                        if (forceLeftGravity) {
                            count = count2;
                            childLeft = parentLeft2 + lp.leftMargin;
                            break;
                        } else {
                            count = count2;
                            int count4 = lp.rightMargin;
                            childLeft = (parentRight2 - width) - count4;
                            break;
                        }
                    default:
                        count = count2;
                        childLeft = parentLeft2 + lp.leftMargin;
                        break;
                }
                switch (verticalGravity) {
                    case 16:
                        parentLeft = parentLeft2;
                        childTop = (((((parentBottom2 - parentTop2) - height) / 2) + parentTop2) + lp.topMargin) - lp.bottomMargin;
                        break;
                    case 48:
                        parentLeft = parentLeft2;
                        childTop = lp.topMargin + parentTop2;
                        break;
                    case 80:
                        int childTop2 = parentBottom2 - height;
                        parentLeft = parentLeft2;
                        int parentLeft3 = lp.bottomMargin;
                        childTop = childTop2 - parentLeft3;
                        break;
                    default:
                        parentLeft = parentLeft2;
                        childTop = lp.topMargin + parentTop2;
                        break;
                }
                int heightUsed = getHeightUsedForVivoFreeform();
                if (heightUsed > 0) {
                    parentRight = parentRight2;
                    if (verticalGravity == 80) {
                        parentTop = parentTop2;
                        parentBottom = parentBottom2;
                    } else {
                        parentTop = parentTop2;
                        int parentTop3 = childLeft + width;
                        parentBottom = parentBottom2;
                        int parentBottom3 = childTop + height + heightUsed;
                        child.layout(childLeft, childTop + heightUsed, parentTop3, parentBottom3);
                    }
                } else {
                    parentRight = parentRight2;
                    parentTop = parentTop2;
                    parentBottom = parentBottom2;
                }
                int parentRight3 = childLeft + width;
                child.layout(childLeft, childTop, parentRight3, childTop + height);
            }
            i++;
            count2 = count;
            parentLeft2 = parentLeft;
            parentRight2 = parentRight;
            parentTop2 = parentTop;
            parentBottom2 = parentBottom;
        }
    }

    @RemotableViewMethod
    public void setMeasureAllChildren(boolean measureAll) {
        this.mMeasureAllChildren = measureAll;
    }

    @Deprecated
    public boolean getConsiderGoneChildrenWhenMeasuring() {
        return getMeasureAllChildren();
    }

    public boolean getMeasureAllChildren() {
        return this.mMeasureAllChildren;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        if (sPreserveMarginParamsInLayoutParamConversion) {
            if (lp instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) lp);
            }
            if (lp instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) lp);
            }
        }
        return new LayoutParams(lp);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return FrameLayout.class.getName();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void encodeProperties(ViewHierarchyEncoder encoder) throws IOException {
        super.encodeProperties(encoder);
        encoder.addProperty("measurement:measureAllChildren", this.mMeasureAllChildren);
        encoder.addProperty("padding:foregroundPaddingLeft", this.mForegroundPaddingLeft);
        encoder.addProperty("padding:foregroundPaddingTop", this.mForegroundPaddingTop);
        encoder.addProperty("padding:foregroundPaddingRight", this.mForegroundPaddingRight);
        encoder.addProperty("padding:foregroundPaddingBottom", this.mForegroundPaddingBottom);
    }

    @RemotableViewMethod
    public void frameLayoutRemoteMethod(Bundle bundle) {
        GradientDrawable.Orientation orientation;
        if (bundle == null) {
            return;
        }
        String method = bundle.getString(CalendarContract.RemindersColumns.METHOD);
        VLog.d(LOG_TAG, "frameLayoutRemoteMethod. method=" + method);
        if ("setGradientDrawableColor".equals(method)) {
            int color = bundle.getInt("color");
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) getBackground();
                gradientDrawable.mutate();
                gradientDrawable.setColor(color);
                return;
            }
            return;
        }
        if ("setGradientDrawableStroke".equals(method)) {
            int width = bundle.getInt("width");
            int color2 = bundle.getInt("color");
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable2 = (GradientDrawable) getBackground();
                gradientDrawable2.mutate();
                gradientDrawable2.setStroke(width, color2);
                return;
            }
            return;
        }
        if ("setGradientDrawableColors".equals(method)) {
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable3 = (GradientDrawable) getBackground();
                gradientDrawable3.mutate();
                if (bundle.containsKey("colors")) {
                    int[] colors = bundle.getIntArray("colors");
                    gradientDrawable3.setColors(colors);
                }
                if (bundle.containsKey("orientation")) {
                    int orientationInt = bundle.getInt("orientation");
                    switch (orientationInt) {
                        case 1:
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                            break;
                        case 2:
                            orientation = GradientDrawable.Orientation.TR_BL;
                            break;
                        case 3:
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                            break;
                        case 4:
                            orientation = GradientDrawable.Orientation.BR_TL;
                            break;
                        case 5:
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                            break;
                        case 6:
                            orientation = GradientDrawable.Orientation.BL_TR;
                            break;
                        case 7:
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                            break;
                        case 8:
                            orientation = GradientDrawable.Orientation.TL_BR;
                            break;
                        default:
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                            break;
                    }
                    gradientDrawable3.setOrientation(orientation);
                    return;
                }
                return;
            }
            return;
        }
        if ("setViewNightMode".equals(method)) {
            int mode = bundle.getInt("mode");
            setNightMode(mode);
        } else {
            VLog.d(LOG_TAG, "frameLayoutRemoteMethod method " + method + " not exist!");
        }
    }

    private int getHeightUsedForVivoFreeform() {
        boolean inVivoFreeformWindowingMode;
        try {
            if (this instanceof DecorView) {
                DecorView decorView = (DecorView) this;
                if (decorView.getViewRootImpl() != null) {
                    inVivoFreeformWindowingMode = decorView.getViewRootImpl().getLastReportedMergedConfiguration().getMergedConfiguration().windowConfiguration.inVivoFreeformWindowingMode();
                } else {
                    inVivoFreeformWindowingMode = decorView.getContext().getResources().getConfiguration().windowConfiguration.inVivoFreeformWindowingMode();
                }
                if (inVivoFreeformWindowingMode) {
                    boolean shouldBeImmersive = decorView.mVivoDecorView.shouldBeImmersive();
                    if (!shouldBeImmersive && decorView.mVivoDecorView.shouldUseCaptionHeight()) {
                        int captionHeight = decorView.mVivoDecorView.getCaptionHeight();
                        VLog.d(LOG_TAG, decorView + " getHeightUsedForVivoFreeform  " + captionHeight);
                        return captionHeight;
                    }
                    return 0;
                }
                return 0;
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
