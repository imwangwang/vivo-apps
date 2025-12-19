package com.android.internal.widget;

import android.app.FrameworkFontSizeLimitUtils;
import android.app.Notification;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.FtDeviceInfo;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.android.internal.R;
import java.util.Locale;

@RemoteViews.RemoteView
/* loaded from: classes5.dex */
public class NotificationExpandButton extends FrameLayout {
    private int mDefaultPillColor;
    private int mDefaultTextColor;
    private boolean mExpanded;
    private int mHighlightPillColor;
    private int mHighlightTextColor;
    private ImageView mIconView;
    private int mNumber;
    private TextView mNumberView;
    private View mPillView;

    public NotificationExpandButton(Context context) {
        this(context, null, 0, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public NotificationExpandButton(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mPillView = findViewById(R.id.expand_button_pill);
        this.mNumberView = (TextView) findViewById(R.id.expand_button_number);
        this.mIconView = (ImageView) findViewById(R.id.expand_button_icon);
    }

    @Override // android.view.View
    public void getBoundsOnScreen(Rect outRect, boolean clipToParent) {
        ViewGroup parent = (ViewGroup) getParent();
        if (parent != null && parent.getId() == 16909005) {
            parent.getBoundsOnScreen(outRect, clipToParent);
        } else {
            super.getBoundsOnScreen(outRect, clipToParent);
        }
    }

    @Override // android.view.View
    public boolean pointInView(float localX, float localY, float slop) {
        ViewGroup parent = (ViewGroup) getParent();
        if (parent != null && parent.getId() == 16909005) {
            return true;
        }
        return super.pointInView(localX, localY, slop);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(Button.class.getName());
    }

    @RemotableViewMethod
    public void setExpanded(boolean expanded) throws Resources.NotFoundException {
        this.mExpanded = expanded;
        updateExpandedState();
    }

    private void updateExpandedState() throws Resources.NotFoundException {
        int drawableId;
        int contentDescriptionId;
        if (this.mExpanded) {
            drawableId = R.drawable.ic_collapse_notification;
            contentDescriptionId = R.string.expand_button_content_description_expanded;
        } else {
            drawableId = R.drawable.ic_expand_notification;
            contentDescriptionId = R.string.expand_button_content_description_collapsed;
        }
        setContentDescription(this.mContext.getText(contentDescriptionId));
        this.mIconView.lambda$setImageURIAsync$0(getContext().getDrawable(drawableId));
        updateNumber();
    }

    private void updateNumber() throws Resources.NotFoundException {
        CharSequence text;
        if (shouldShowNumber()) {
            if (this.mNumber >= 100) {
                text = getResources().getString(R.string.unread_convo_overflow, 99);
            } else {
                text = String.format(Locale.getDefault(), "%d", Integer.valueOf(this.mNumber));
            }
            this.mNumberView.lambda$setTextAsync$0(text);
            this.mNumberView.setVisibility(0);
            if (!"flip".equals(FtDeviceInfo.getDeviceType())) {
                this.mNumberView.setTextSize(0, FrameworkFontSizeLimitUtils.getCurrentFontSize(this.mContext, FrameworkFontSizeLimitUtils.mNotificationTextSize));
            }
        } else {
            this.mNumberView.setVisibility(8);
        }
        updateColors();
    }

    private void updateColors() {
        if (Notification.enableVivoNightModeForNotification()) {
            return;
        }
        if (shouldShowNumber()) {
            if (this.mHighlightPillColor != 0) {
                this.mPillView.setBackgroundTintList(ColorStateList.valueOf(this.mHighlightPillColor));
            }
            this.mIconView.setColorFilter(this.mHighlightTextColor);
            if (this.mHighlightTextColor != 0) {
                this.mNumberView.setTextColor(this.mHighlightTextColor);
                return;
            }
            return;
        }
        if (this.mDefaultPillColor != 0) {
            this.mPillView.setBackgroundTintList(ColorStateList.valueOf(this.mDefaultPillColor));
        }
        this.mIconView.setColorFilter(this.mDefaultTextColor);
        if (this.mDefaultTextColor != 0) {
            this.mNumberView.setTextColor(this.mDefaultTextColor);
        }
    }

    private boolean shouldShowNumber() {
        return !this.mExpanded && this.mNumber > 1;
    }

    @RemotableViewMethod
    public void setDefaultTextColor(int color) {
        this.mDefaultTextColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setDefaultPillColor(int color) {
        this.mDefaultPillColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setHighlightTextColor(int color) {
        this.mHighlightTextColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setHighlightPillColor(int color) {
        this.mHighlightPillColor = color;
        updateColors();
    }

    @RemotableViewMethod
    public void setNumber(int number) throws Resources.NotFoundException {
        if (this.mNumber != number) {
            this.mNumber = number;
            updateNumber();
        }
    }
}
