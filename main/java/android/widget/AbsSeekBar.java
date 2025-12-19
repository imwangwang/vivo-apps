package android.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.IntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import com.android.internal.R;
import com.android.internal.util.Preconditions;
import com.android.internal.widget.ExploreByTouchHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class AbsSeekBar extends ProgressBar {
    private static final int NO_ALPHA = 255;
    private boolean allowDispatchTouchEvent;
    private int animaDistance;
    private int currentHeigh;
    private int currentThumbHeight;
    private boolean isHover;
    private boolean isVigourStyle;
    private boolean isVivoRomStyle;
    private int mAnimEndHeight;
    private int mAnimEndThumbHeight;
    private int mBeforeTransPosition;
    private int mCurrentThumbHeight;
    private int mCurrentThumbWidth;
    private int mCurrentTick;
    private float mDensity;
    private float mDisabledAlpha;
    private boolean mDoThumbAnim;
    private boolean mDoThumbTranslateAnim;
    private final List<Rect> mGestureExclusionRects;
    private boolean mHasThumbBlendMode;
    private boolean mHasThumbTint;
    private boolean mHasTickMarkBlendMode;
    private boolean mHasTickMarkTint;
    private boolean mIsDragging;
    boolean mIsUserSeekable;
    private int mKeyProgressIncrement;
    private int[] mLevelProgress;
    private Bitmap mMaxSrcBitmap;
    private Bitmap mMidSrcBitmap;
    private Bitmap mMinSrcBitmap;
    private Paint mPaint;
    private boolean mRefreshTick;
    private boolean mRemeasure;
    private Rect mSavedRect;
    private int mScaledTouchSlop;
    private SeekbarTouchHelper mSeekbarTouchHelper;
    private PathInterpolator mShrinkPathInterpolator;
    private ValueAnimator mShrinkThumbAnimator;
    private boolean mSplitTrack;
    private PathInterpolator mStrengthenPathInterpolator;
    private final Rect mTempRect;
    private Drawable mThumb;
    private ValueAnimator mThumbAnimator;
    private BlendMode mThumbBlendMode;
    private int mThumbExclusionMaxSize;
    private int mThumbHeight;
    private int mThumbOffset;
    private final Rect mThumbRect;
    private ColorStateList mThumbTintList;
    private ValueAnimator mThumbTransAnimator;
    private Interpolator mThumbTransInterpolator;
    private int mThumbWidth;
    private List<String> mTickContentDes;
    private int mTickCount;
    private Drawable mTickMark;
    private BlendMode mTickMarkBlendMode;
    private ColorStateList mTickMarkTintList;
    private float mTouchDownX;
    float mTouchProgressOffset;
    private float mTouchThumbOffset;
    private List<Rect> mUserGestureExclusionRects;
    private int maxHeight;
    private int midSrcHeight;
    private int minHeight;
    private int minSrcHeight;
    private int oldHeight;
    private int oldOrientation;
    private ValueAnimator shrinkAnimator;
    private ValueAnimator shrinkThumbAnimator;
    private int shrink_anim_time;
    private ValueAnimator strengthenAnimator;
    private ValueAnimator strengthenThumbAnimator;
    private int strengthen_anim_time;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<AbsSeekBar> {
        private boolean mPropertiesMapped = false;
        private int mThumbTintId;
        private int mThumbTintModeId;
        private int mTickMarkTintBlendModeId;
        private int mTickMarkTintId;
        private int mTickMarkTintModeId;

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper propertyMapper) {
            this.mThumbTintId = propertyMapper.mapObject("thumbTint", 16843889);
            this.mThumbTintModeId = propertyMapper.mapObject("thumbTintMode", 16843890);
            this.mTickMarkTintId = propertyMapper.mapObject("tickMarkTint", 16844043);
            this.mTickMarkTintBlendModeId = propertyMapper.mapObject("tickMarkTintBlendMode", 7);
            this.mTickMarkTintModeId = propertyMapper.mapObject("tickMarkTintMode", 16844044);
            this.mPropertiesMapped = true;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void readProperties(AbsSeekBar node, PropertyReader propertyReader) {
            if (!this.mPropertiesMapped) {
                throw new InspectionCompanion.UninitializedPropertyMapException();
            }
            propertyReader.readObject(this.mThumbTintId, node.getThumbTintList());
            propertyReader.readObject(this.mThumbTintModeId, node.getThumbTintMode());
            propertyReader.readObject(this.mTickMarkTintId, node.getTickMarkTintList());
            propertyReader.readObject(this.mTickMarkTintBlendModeId, node.getTickMarkTintBlendMode());
            propertyReader.readObject(this.mTickMarkTintModeId, node.getTickMarkTintMode());
        }
    }

    public AbsSeekBar(Context context) {
        super(context);
        this.mTempRect = new Rect();
        this.mThumbTintList = null;
        this.mThumbBlendMode = null;
        this.mHasThumbTint = false;
        this.mHasThumbBlendMode = false;
        this.mTickMarkTintList = null;
        this.mTickMarkBlendMode = null;
        this.mHasTickMarkTint = false;
        this.mHasTickMarkBlendMode = false;
        this.mIsUserSeekable = true;
        this.mKeyProgressIncrement = 1;
        this.mTouchThumbOffset = 0.0f;
        this.mTickContentDes = new ArrayList();
        this.mSavedRect = new Rect();
        this.mDoThumbAnim = false;
        this.mDoThumbTranslateAnim = false;
        this.animaDistance = 80;
        this.mUserGestureExclusionRects = Collections.emptyList();
        this.mGestureExclusionRects = new ArrayList();
        this.mThumbRect = new Rect();
        this.isHover = false;
        this.isVivoRomStyle = true;
        this.oldHeight = 0;
        this.allowDispatchTouchEvent = false;
        this.mTickCount = 0;
        this.mCurrentTick = 0;
        this.mRemeasure = false;
        this.mRefreshTick = false;
    }

    public AbsSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTempRect = new Rect();
        this.mThumbTintList = null;
        this.mThumbBlendMode = null;
        this.mHasThumbTint = false;
        this.mHasThumbBlendMode = false;
        this.mTickMarkTintList = null;
        this.mTickMarkBlendMode = null;
        this.mHasTickMarkTint = false;
        this.mHasTickMarkBlendMode = false;
        this.mIsUserSeekable = true;
        this.mKeyProgressIncrement = 1;
        this.mTouchThumbOffset = 0.0f;
        this.mTickContentDes = new ArrayList();
        this.mSavedRect = new Rect();
        this.mDoThumbAnim = false;
        this.mDoThumbTranslateAnim = false;
        this.animaDistance = 80;
        this.mUserGestureExclusionRects = Collections.emptyList();
        this.mGestureExclusionRects = new ArrayList();
        this.mThumbRect = new Rect();
        this.isHover = false;
        this.isVivoRomStyle = true;
        this.oldHeight = 0;
        this.allowDispatchTouchEvent = false;
        this.mTickCount = 0;
        this.mCurrentTick = 0;
        this.mRemeasure = false;
        this.mRefreshTick = false;
    }

    public AbsSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public AbsSeekBar(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mTempRect = new Rect();
        this.mThumbTintList = null;
        this.mThumbBlendMode = null;
        this.mHasThumbTint = false;
        this.mHasThumbBlendMode = false;
        this.mTickMarkTintList = null;
        this.mTickMarkBlendMode = null;
        this.mHasTickMarkTint = false;
        this.mHasTickMarkBlendMode = false;
        this.mIsUserSeekable = true;
        this.mKeyProgressIncrement = 1;
        this.mTouchThumbOffset = 0.0f;
        this.mTickContentDes = new ArrayList();
        this.mSavedRect = new Rect();
        this.mDoThumbAnim = false;
        this.mDoThumbTranslateAnim = false;
        this.animaDistance = 80;
        this.mUserGestureExclusionRects = Collections.emptyList();
        this.mGestureExclusionRects = new ArrayList();
        this.mThumbRect = new Rect();
        this.isHover = false;
        this.isVivoRomStyle = true;
        this.oldHeight = 0;
        this.allowDispatchTouchEvent = false;
        this.mTickCount = 0;
        this.mCurrentTick = 0;
        this.mRemeasure = false;
        this.mRefreshTick = false;
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.SeekBar, defStyleAttr, defStyleRes);
        saveAttributeDataForStyleable(context, R.styleable.SeekBar, attrs, a, defStyleAttr, defStyleRes);
        Drawable thumb = a.getDrawable(0);
        setThumb(thumb);
        if (a.hasValue(4)) {
            this.mThumbBlendMode = Drawable.parseBlendMode(a.getInt(4, -1), this.mThumbBlendMode);
            this.mHasThumbBlendMode = true;
        }
        if (a.hasValue(3)) {
            this.mThumbTintList = a.getColorStateList(3);
            this.mHasThumbTint = true;
        }
        Drawable tickMark = a.getDrawable(5);
        setTickMark(tickMark);
        if (a.hasValue(7)) {
            this.mTickMarkBlendMode = Drawable.parseBlendMode(a.getInt(7, -1), this.mTickMarkBlendMode);
            this.mHasTickMarkBlendMode = true;
        }
        if (a.hasValue(6)) {
            this.mTickMarkTintList = a.getColorStateList(6);
            this.mHasTickMarkTint = true;
        }
        this.mSplitTrack = a.getBoolean(2, false);
        int thumbOffset = a.getDimensionPixelOffset(1, getThumbOffset());
        setThumbOffset(thumbOffset);
        boolean useDisabledAlpha = a.getBoolean(8, true);
        a.recycle();
        if (useDisabledAlpha) {
            TypedArray ta = context.obtainStyledAttributes(attrs, R.styleable.Theme, 0, 0);
            this.mDisabledAlpha = ta.getFloat(3, 0.5f);
            ta.recycle();
        } else {
            this.mDisabledAlpha = 1.0f;
        }
        applyThumbTint();
        applyTickMarkTint();
        this.mScaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mThumbExclusionMaxSize = getResources().getDimensionPixelSize(R.dimen.seekbar_thumb_exclusion_max_size);
    }

    public void setThumb(Drawable thumb) {
        boolean needUpdate;
        if (this.mThumb != null && thumb != this.mThumb) {
            this.mThumb.setCallback(null);
            needUpdate = true;
        } else {
            needUpdate = false;
        }
        if (thumb != null) {
            thumb.setCallback(this);
            if (canResolveLayoutDirection()) {
                thumb.setLayoutDirection(getLayoutDirection());
            }
            if (!this.isVigourStyle) {
                this.mThumbOffset = thumb.getIntrinsicWidth() / 2;
            }
            if (needUpdate && (thumb.getIntrinsicWidth() != this.mThumb.getIntrinsicWidth() || thumb.getIntrinsicHeight() != this.mThumb.getIntrinsicHeight())) {
                requestLayout();
            }
        }
        this.mThumb = thumb;
        applyThumbTint();
        lambda$onDrawScrollBars$5();
        if (needUpdate) {
            updateThumbAndTrackPos(getWidth(), getHeight());
            if (thumb != null && thumb.isStateful()) {
                int[] state = getDrawableState();
                thumb.setState(state);
            }
        }
    }

    public Drawable getThumb() {
        return this.mThumb;
    }

    public void setThumbTintList(ColorStateList tint) {
        this.mThumbTintList = tint;
        this.mHasThumbTint = true;
        applyThumbTint();
    }

    public ColorStateList getThumbTintList() {
        return this.mThumbTintList;
    }

    public void setThumbTintMode(PorterDuff.Mode tintMode) {
        setThumbTintBlendMode(tintMode != null ? BlendMode.fromValue(tintMode.nativeInt) : null);
    }

    public void setThumbTintBlendMode(BlendMode blendMode) {
        this.mThumbBlendMode = blendMode;
        this.mHasThumbBlendMode = true;
        applyThumbTint();
    }

    public PorterDuff.Mode getThumbTintMode() {
        if (this.mThumbBlendMode != null) {
            return BlendMode.blendModeToPorterDuffMode(this.mThumbBlendMode);
        }
        return null;
    }

    public BlendMode getThumbTintBlendMode() {
        return this.mThumbBlendMode;
    }

    private void applyThumbTint() {
        if (this.mThumb != null) {
            if (this.mHasThumbTint || this.mHasThumbBlendMode) {
                this.mThumb = this.mThumb.mutate();
                if (this.mHasThumbTint) {
                    this.mThumb.setTintList(this.mThumbTintList);
                }
                if (this.mHasThumbBlendMode) {
                    this.mThumb.setTintBlendMode(this.mThumbBlendMode);
                }
                if (this.mThumb.isStateful()) {
                    this.mThumb.setState(getDrawableState());
                }
            }
        }
    }

    public int getThumbOffset() {
        return this.mThumbOffset;
    }

    public void setThumbOffset(int thumbOffset) {
        this.mThumbOffset = thumbOffset;
        lambda$onDrawScrollBars$5();
    }

    public void setSplitTrack(boolean splitTrack) {
        this.mSplitTrack = splitTrack;
        lambda$onDrawScrollBars$5();
    }

    public boolean getSplitTrack() {
        return this.mSplitTrack;
    }

    public void setTickMark(Drawable tickMark) {
        if (this.mTickMark != null) {
            this.mTickMark.setCallback(null);
        }
        this.mTickMark = tickMark;
        if (tickMark != null) {
            tickMark.setCallback(this);
            tickMark.setLayoutDirection(getLayoutDirection());
            if (tickMark.isStateful()) {
                tickMark.setState(getDrawableState());
            }
            applyTickMarkTint();
        }
        lambda$onDrawScrollBars$5();
    }

    public Drawable getTickMark() {
        return this.mTickMark;
    }

    public void setTickMarkTintList(ColorStateList tint) {
        this.mTickMarkTintList = tint;
        this.mHasTickMarkTint = true;
        applyTickMarkTint();
    }

    public ColorStateList getTickMarkTintList() {
        return this.mTickMarkTintList;
    }

    public void setTickMarkTintMode(PorterDuff.Mode tintMode) {
        setTickMarkTintBlendMode(tintMode != null ? BlendMode.fromValue(tintMode.nativeInt) : null);
    }

    public void setTickMarkTintBlendMode(BlendMode blendMode) {
        this.mTickMarkBlendMode = blendMode;
        this.mHasTickMarkBlendMode = true;
        applyTickMarkTint();
    }

    public PorterDuff.Mode getTickMarkTintMode() {
        if (this.mTickMarkBlendMode != null) {
            return BlendMode.blendModeToPorterDuffMode(this.mTickMarkBlendMode);
        }
        return null;
    }

    public BlendMode getTickMarkTintBlendMode() {
        return this.mTickMarkBlendMode;
    }

    private void applyTickMarkTint() {
        if (this.mTickMark != null) {
            if (this.mHasTickMarkTint || this.mHasTickMarkBlendMode) {
                this.mTickMark = this.mTickMark.mutate();
                if (this.mHasTickMarkTint) {
                    this.mTickMark.setTintList(this.mTickMarkTintList);
                }
                if (this.mHasTickMarkBlendMode) {
                    this.mTickMark.setTintBlendMode(this.mTickMarkBlendMode);
                }
                if (this.mTickMark.isStateful()) {
                    this.mTickMark.setState(getDrawableState());
                }
            }
        }
    }

    public void setKeyProgressIncrement(int increment) {
        this.mKeyProgressIncrement = increment < 0 ? -increment : increment;
    }

    public int getKeyProgressIncrement() {
        return this.mKeyProgressIncrement;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setMin(int min) {
        super.setMin(min);
        int range = getMax() - getMin();
        if (this.mKeyProgressIncrement == 0 || range / this.mKeyProgressIncrement > 20) {
            setKeyProgressIncrement(Math.max(1, Math.round(range / 20.0f)));
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setMax(int max) {
        super.setMax(max);
        int range = getMax() - getMin();
        if (this.mKeyProgressIncrement == 0 || range / this.mKeyProgressIncrement > 20) {
            setKeyProgressIncrement(Math.max(1, Math.round(range / 20.0f)));
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected boolean verifyDrawable(Drawable who) {
        return who == this.mThumb || who == this.mTickMark || super.verifyDrawable(who);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        if (this.mThumb != null) {
            this.mThumb.jumpToCurrentState();
        }
        if (this.mTickMark != null) {
            this.mTickMark.jumpToCurrentState();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null && this.mDisabledAlpha < 1.0f) {
            progressDrawable.setAlpha(isEnabled() ? 255 : (int) (this.mDisabledAlpha * 255.0f));
        }
        Drawable thumb = this.mThumb;
        if (thumb != null && thumb.isStateful() && thumb.setState(getDrawableState())) {
            invalidateDrawable(thumb);
        }
        Drawable tickMark = this.mTickMark;
        if (tickMark != null && tickMark.isStateful() && tickMark.setState(getDrawableState())) {
            invalidateDrawable(tickMark);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void drawableHotspotChanged(float x, float y) {
        super.drawableHotspotChanged(x, y);
        if (this.mThumb != null) {
            this.mThumb.setHotspot(x, y);
        }
    }

    @Override // android.widget.ProgressBar
    void onVisualProgressChanged(int id, float scale) {
        Drawable thumb;
        super.onVisualProgressChanged(id, scale);
        if (id == 16908301 && (thumb = this.mThumb) != null) {
            setThumbPos(getWidth(), thumb, scale, Integer.MIN_VALUE);
            lambda$onDrawScrollBars$5();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        updateThumbAndTrackPos(w, h);
        if (this.isVigourStyle) {
            resetSrcBitmap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateThumbAndTrackPos(int w, int h) {
        int trackOffset;
        int offsetHeight;
        int paddedHeight = (h - this.mPaddingTop) - this.mPaddingBottom;
        Drawable track = getCurrentDrawable();
        Drawable thumb = this.mThumb;
        int trackHeight = Math.min(this.mMaxHeight, paddedHeight);
        int thumbHeight = thumb == null ? 0 : thumb.getIntrinsicHeight();
        if (this.isVigourStyle) {
            trackHeight = this.currentHeigh;
        }
        if (thumbHeight > trackHeight) {
            offsetHeight = (paddedHeight - thumbHeight) / 2;
            trackOffset = ((thumbHeight - trackHeight) / 2) + offsetHeight;
        } else {
            int thumbOffset = paddedHeight - trackHeight;
            int offsetHeight2 = thumbOffset / 2;
            trackOffset = offsetHeight2;
            offsetHeight = ((trackHeight - thumbHeight) / 2) + offsetHeight2;
        }
        if (track != null) {
            int trackWidth = (w - this.mPaddingRight) - this.mPaddingLeft;
            track.setBounds(0, trackOffset, trackWidth, trackOffset + trackHeight);
        }
        if (thumb != null) {
            setThumbPos(w, thumb, getScale(), offsetHeight);
        }
    }

    private float getScale() {
        int min = getMin();
        int max = getMax();
        int range = max - min;
        if (range > 0) {
            return (getProgress() - min) / range;
        }
        return 0.0f;
    }

    private void setThumbPos(int w, Drawable thumb, float scale, int offset) {
        Drawable thumb2;
        int top;
        int bottom;
        if (this.mTickCount > 1) {
            this.mThumb.setBounds(this.mSavedRect.left, this.mSavedRect.top, this.mSavedRect.right, this.mSavedRect.bottom);
            thumb2 = this.mThumb;
        } else {
            thumb2 = thumb;
        }
        int available = (w - this.mPaddingLeft) - this.mPaddingRight;
        int thumbWidth = thumb2.getIntrinsicWidth();
        int thumbHeight = thumb2.getIntrinsicHeight();
        if (this.isVigourStyle) {
            int i = this.currentThumbHeight;
            thumbHeight = i;
            thumbWidth = i;
        }
        int available2 = (available - thumbWidth) + (this.mThumbOffset * 2);
        if (this.isVigourStyle) {
            available2 = (w - this.mPaddingLeft) - this.mPaddingRight;
        }
        int thumbPos = (int) ((available2 * scale) + 0.5f);
        if (offset == Integer.MIN_VALUE) {
            Rect oldBounds = thumb2.getBounds();
            top = oldBounds.top;
            bottom = oldBounds.bottom;
        } else if (this.isVigourStyle) {
            int off = (thumb2.getIntrinsicHeight() - this.currentThumbHeight) / 2;
            top = offset + off;
            bottom = top + thumbHeight;
        } else {
            top = offset;
            bottom = offset + thumbHeight;
        }
        int left = (isLayoutRtl() && this.mMirrorForRtl) ? available2 - thumbPos : thumbPos;
        int right = left + thumbWidth;
        if (this.mTickCount > 1) {
            this.mSavedRect.left = left;
            this.mSavedRect.right = right;
            this.mSavedRect.bottom = bottom;
            this.mSavedRect.top = top;
            this.mCurrentThumbWidth = this.mCurrentThumbWidth < this.mThumbWidth ? this.mThumbWidth : this.mCurrentThumbWidth;
            this.mCurrentThumbHeight = this.mCurrentThumbHeight < this.mThumbHeight ? this.mThumbHeight : this.mCurrentThumbHeight;
            left -= (this.mCurrentThumbWidth - this.mThumbWidth) / 2;
            right += (this.mCurrentThumbWidth - this.mThumbWidth) / 2;
            int voffset = this.mCurrentThumbHeight - this.mThumbHeight;
            top -= voffset / 2;
            bottom += voffset / 2;
        }
        Drawable background = getBackground();
        if (background != null) {
            int offsetX = this.mPaddingLeft - this.mThumbOffset;
            int offsetY = this.mPaddingTop;
            int available3 = bottom + offsetY;
            background.setHotspotBounds(left + offsetX, top + offsetY, right + offsetX, available3);
        }
        if (left != this.mBeforeTransPosition && this.mDoThumbTranslateAnim) {
            startThumbTranslateAnimtion(left);
        } else {
            thumb2.setBounds(left, top, right, bottom);
            this.mBeforeTransPosition = thumb2.getBounds().left;
        }
        updateGestureExclusionRects();
    }

    @Override // android.view.View
    public void setSystemGestureExclusionRects(List<Rect> rects) {
        Preconditions.checkNotNull(rects, "rects must not be null");
        this.mUserGestureExclusionRects = rects;
        updateGestureExclusionRects();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGestureExclusionRects() {
        Drawable thumb = this.mThumb;
        if (thumb == null) {
            super.setSystemGestureExclusionRects(this.mUserGestureExclusionRects);
            return;
        }
        this.mGestureExclusionRects.clear();
        thumb.copyBounds(this.mThumbRect);
        this.mThumbRect.offset(this.mPaddingLeft - this.mThumbOffset, this.mPaddingTop);
        growRectTo(this.mThumbRect, Math.min(getHeight(), this.mThumbExclusionMaxSize));
        this.mGestureExclusionRects.add(this.mThumbRect);
        this.mGestureExclusionRects.addAll(this.mUserGestureExclusionRects);
        super.setSystemGestureExclusionRects(this.mGestureExclusionRects);
    }

    public void growRectTo(Rect r, int minimumSize) {
        int dy = minimumSize - r.height();
        if (dy > 0) {
            r.top -= (dy + 1) / 2;
            r.bottom += dy / 2;
        }
        int dx = minimumSize - r.width();
        if (dx > 0) {
            r.left -= (dx + 1) / 2;
            r.right += dx / 2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onResolveDrawables(int layoutDirection) {
        super.onResolveDrawables(layoutDirection);
        if (this.mThumb != null) {
            this.mThumb.setLayoutDirection(layoutDirection);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        if (this.isVigourStyle || this.mTickCount > 1) {
            canvas.setNightMode(0);
        }
        super.onDraw(canvas);
        drawThumb(canvas);
    }

    @Override // android.widget.ProgressBar
    void drawTrack(Canvas canvas) {
        if (this.isVigourStyle || this.mTickCount > 1) {
            canvas.setNightMode(0);
        }
        Drawable thumbDrawable = this.mThumb;
        if (thumbDrawable != null && this.mSplitTrack) {
            Insets insets = thumbDrawable.getOpticalInsets();
            Rect tempRect = this.mTempRect;
            thumbDrawable.copyBounds(tempRect);
            tempRect.offset(this.mPaddingLeft - this.mThumbOffset, this.mPaddingTop);
            tempRect.left += insets.left;
            tempRect.right -= insets.right;
            int saveCount = canvas.save();
            canvas.clipRect(tempRect, Region.Op.DIFFERENCE);
            super.drawTrack(canvas);
            drawTickMarks(canvas);
            canvas.restoreToCount(saveCount);
        } else {
            super.drawTrack(canvas);
            drawTickMarks(canvas);
        }
        if (this.isVigourStyle) {
            drawCircleRect(canvas);
        }
    }

    protected void drawTickMarks(Canvas canvas) {
        int count;
        if (this.mTickCount > 1) {
            drawTickMarksRom13_5(canvas);
            return;
        }
        if (this.mTickMark != null && (count = getMax() - getMin()) > 1) {
            int w = this.mTickMark.getIntrinsicWidth();
            int h = this.mTickMark.getIntrinsicHeight();
            int halfW = w >= 0 ? w / 2 : 1;
            int halfH = h >= 0 ? h / 2 : 1;
            this.mTickMark.setBounds(-halfW, -halfH, halfW, halfH);
            float spacing = ((getWidth() - this.mPaddingLeft) - this.mPaddingRight) / count;
            int saveCount = canvas.save();
            canvas.translate(this.mPaddingLeft, getHeight() / 2);
            for (int i = 0; i <= count; i++) {
                this.mTickMark.draw(canvas);
                canvas.translate(spacing, 0.0f);
            }
            canvas.restoreToCount(saveCount);
        }
    }

    void drawThumb(Canvas canvas) {
        if (this.mThumb != null) {
            int saveCount = canvas.save();
            if (this.isVigourStyle) {
                canvas.translate(this.mPaddingLeft - (this.currentThumbHeight / 2), this.mPaddingTop);
            } else {
                canvas.translate(this.mPaddingLeft - this.mThumbOffset, this.mPaddingTop);
            }
            this.mThumb.draw(canvas);
            canvas.restoreToCount(saveCount);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int thumbHeight;
        Drawable d = getCurrentDrawable();
        if (!this.isVigourStyle && this.mTickCount > 1) {
            thumbHeight = this.mThumb == null ? 0 : this.mThumb.getIntrinsicHeight() + dp2px(4);
        } else {
            thumbHeight = this.mThumb == null ? 0 : this.mThumb.getIntrinsicHeight();
        }
        int dw = 0;
        int dh = 0;
        if (d != null) {
            dw = Math.max(this.mMinWidth, Math.min(this.mMaxWidth, d.getIntrinsicWidth()));
            int dh2 = Math.max(this.mMinHeight, Math.min(this.mMaxHeight, d.getIntrinsicHeight()));
            dh = Math.max(thumbHeight, dh2);
        }
        setMeasuredDimension(resolveSizeAndState(dw + this.mPaddingLeft + this.mPaddingRight, widthMeasureSpec, 0), resolveSizeAndState(dh + this.mPaddingTop + this.mPaddingBottom, heightMeasureSpec, 0));
        this.mRemeasure = true;
    }

    public void setAnimDistance(int distance) {
        this.animaDistance = distance;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.mIsUserSeekable || !isEnabled()) {
            return false;
        }
        switch (event.getAction()) {
            case 0:
                if (this.mThumb != null && this.mTickCount > 1) {
                    float position = event.getX();
                    int leftPadding = getPaddingLeft();
                    Rect thumbRect = this.mThumb.getBounds();
                    int thumbLeftRange = (thumbRect.left + leftPadding) - this.animaDistance;
                    int thumbRightRange = thumbRect.right + leftPadding + this.animaDistance;
                    if (position >= thumbLeftRange && position <= thumbRightRange) {
                        this.mDoThumbAnim = true;
                        this.mDoThumbTranslateAnim = false;
                        startThumbAnimation();
                    } else {
                        this.mDoThumbAnim = false;
                        this.mDoThumbTranslateAnim = true;
                    }
                }
                if (this.mThumb != null) {
                    int availableWidth = (getWidth() - this.mPaddingLeft) - this.mPaddingRight;
                    this.mTouchThumbOffset = ((getProgress() - getMin()) / (getMax() - getMin())) - ((event.getX() - this.mPaddingLeft) / availableWidth);
                    if (Math.abs(this.mTouchThumbOffset * availableWidth) > getThumbOffset()) {
                        this.mTouchThumbOffset = 0.0f;
                    }
                }
                if (isInScrollingContainer()) {
                    this.mTouchDownX = event.getX();
                } else {
                    startDrag(event);
                }
                if (this.isVigourStyle) {
                    startStrengthenAnim();
                }
                return true;
            case 1:
                if (this.mThumbTransAnimator != null && this.mThumbTransAnimator.isRunning()) {
                    onStopTrackingTouch();
                } else {
                    if (this.mIsDragging) {
                        trackTouchEvent(event);
                        onStopTrackingTouch();
                        setPressed(false);
                    } else {
                        onStartTrackingTouch();
                        trackTouchEvent(event);
                        onStopTrackingTouch();
                    }
                    if (this.isVigourStyle) {
                        startShrinkAnim();
                    }
                    startShrinkThumbAnimation();
                    lambda$onDrawScrollBars$5();
                }
                return true;
            case 2:
                if (this.mThumbTransAnimator == null || !this.mThumbTransAnimator.isRunning()) {
                    if (!this.isVigourStyle && this.mDoThumbTranslateAnim) {
                        float x = event.getX();
                        if (Math.abs(x - this.mTouchDownX) < this.mScaledTouchSlop) {
                            this.mDoThumbTranslateAnim = true;
                        } else {
                            this.mDoThumbTranslateAnim = false;
                        }
                    } else {
                        this.mDoThumbTranslateAnim = false;
                    }
                    if (this.mIsDragging) {
                        trackTouchEvent(event);
                    } else {
                        float x2 = event.getX();
                        if (Math.abs(x2 - this.mTouchDownX) > this.mScaledTouchSlop) {
                            startDrag(event);
                        }
                    }
                }
                return true;
            case 3:
                if (this.mIsDragging) {
                    onStopTrackingTouch();
                    setPressed(false);
                }
                if (this.isVigourStyle) {
                    startShrinkAnim();
                }
                lambda$onDrawScrollBars$5();
                return true;
            default:
                return true;
        }
    }

    private void startDrag(MotionEvent event) {
        setPressed(true);
        if (this.mThumb != null) {
            lambda$onDrawScrollBars$7(this.mThumb.getBounds());
        }
        onStartTrackingTouch();
        trackTouchEvent(event);
        attemptClaimDrag();
    }

    private void setHotspot(float x, float y) {
        Drawable bg = getBackground();
        if (bg != null) {
            bg.setHotspot(x, y);
        }
    }

    private void trackTouchEvent(MotionEvent event) {
        float scale;
        int x = Math.round(event.getX());
        int y = Math.round(event.getY());
        int width = getWidth();
        int availableWidth = (width - this.mPaddingLeft) - this.mPaddingRight;
        float progress = 0.0f;
        if (isLayoutRtl() && this.mMirrorForRtl) {
            if (x > width - this.mPaddingRight) {
                scale = 0.0f;
            } else if (x < this.mPaddingLeft) {
                scale = 1.0f;
            } else {
                scale = (((availableWidth - x) + this.mPaddingLeft) / availableWidth) + this.mTouchThumbOffset;
                progress = this.mTouchProgressOffset;
            }
        } else if (x < this.mPaddingLeft) {
            scale = 0.0f;
        } else if (x > width - this.mPaddingRight) {
            scale = 1.0f;
        } else {
            scale = ((x - this.mPaddingLeft) / availableWidth) + this.mTouchThumbOffset;
            progress = this.mTouchProgressOffset;
        }
        int range = getMax() - getMin();
        setHotspot(x, y);
        setProgressInternal(Math.round(progress + (range * scale) + getMin()), true, false);
    }

    private void attemptClaimDrag() {
        if (this.mParent != null) {
            this.mParent.requestDisallowInterceptTouchEvent(true);
        }
    }

    void onStartTrackingTouch() {
        this.mIsDragging = true;
    }

    void onStopTrackingTouch() {
        this.mIsDragging = false;
        this.mDoThumbTranslateAnim = false;
    }

    void onKeyChange() {
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (isEnabled()) {
            int increment = this.mKeyProgressIncrement;
            switch (keyCode) {
                case 21:
                case 69:
                    increment = -increment;
                case 22:
                case 70:
                case 81:
                    if (setProgressInternal(getProgress() + (isLayoutRtl() ? -increment : increment), true, true)) {
                        onKeyChange();
                        return true;
                    }
                default:
                    return super.onKeyDown(keyCode, event);
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public CharSequence getAccessibilityClassName() {
        return AbsSeekBar.class.getName();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onInitializeAccessibilityEventInternal(AccessibilityEvent event) {
        super.onInitializeAccessibilityEventInternal(event);
        if (this.isVigourStyle) {
            if (event.getEventType() == 32768) {
                this.isHover = true;
            } else {
                this.isHover = false;
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo info) throws Resources.NotFoundException {
        super.onInitializeAccessibilityNodeInfoInternal(info);
        if (isEnabled()) {
            int progress = getProgress();
            if (progress > getMin()) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (progress < getMax()) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            if (this.isVigourStyle) {
                if (this.isHover) {
                    String widgetName = this.mContext.getResources().getString(51249742);
                    info.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", widgetName);
                } else {
                    String widgetName2 = this.mContext.getResources().getString(51249861);
                    info.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", widgetName2);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityActionInternal(int action, Bundle arguments) {
        if (super.performAccessibilityActionInternal(action, arguments)) {
            return true;
        }
        if (!isEnabled()) {
            return false;
        }
        switch (action) {
            case 4096:
            case 8192:
                if (!canUserSetProgress()) {
                    return false;
                }
                int range = getMax() - getMin();
                int increment = Math.max(1, Math.round(range / 20.0f));
                if (action == 8192) {
                    increment = -increment;
                }
                if (!setProgressInternal(getProgress() + increment, true, true)) {
                    return false;
                }
                onKeyChange();
                return true;
            case 16908349:
                if (!canUserSetProgress() || arguments == null || !arguments.containsKey(AccessibilityNodeInfo.ACTION_ARGUMENT_PROGRESS_VALUE)) {
                    return false;
                }
                float value = arguments.getFloat(AccessibilityNodeInfo.ACTION_ARGUMENT_PROGRESS_VALUE);
                return setProgressInternal((int) value, true, true);
            default:
                return false;
        }
    }

    boolean canUserSetProgress() {
        return !isIndeterminate() && isEnabled();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        super.onRtlPropertiesChanged(layoutDirection);
        Drawable thumb = this.mThumb;
        if (thumb != null) {
            setThumbPos(getWidth(), thumb, getScale(), Integer.MIN_VALUE);
            lambda$onDrawScrollBars$5();
        }
    }

    public void setAllowDispatchTouchEvent(boolean allow) {
        this.allowDispatchTouchEvent = allow;
    }

    @Override // android.widget.ProgressBar
    public void setVigourStyle(boolean vigourStyle) throws Resources.NotFoundException {
        this.isVigourStyle = vigourStyle;
        setupVigourTheme();
        if (vigourStyle) {
            setNightMode(0);
        }
    }

    private void setupVigourTheme() throws Resources.NotFoundException {
        String theme_style;
        if (this.isVivoRomStyle && (theme_style = Settings.System.getString(getContext().getContentResolver(), "theme_style")) != null && theme_style.equals("whole")) {
            this.isVigourStyle = false;
        }
        this.oldOrientation = getResources().getConfiguration().orientation;
        this.mDensity = this.mContext.getResources().getDisplayMetrics().density;
        this.maxHeight = this.mContext.getResources().getDimensionPixelSize(51119103);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(51119104);
        this.currentHeigh = dimensionPixelSize;
        this.minHeight = dimensionPixelSize;
        if (this.isVigourStyle) {
            int thumbOffset = this.mContext.getResources().getDimensionPixelSize(51119105);
            setThumbOffset(thumbOffset);
            this.mMinWidth = this.minHeight;
            setLayerType(1, null);
        }
        this.mStrengthenPathInterpolator = (PathInterpolator) AnimationUtils.loadInterpolator(getContext(), 50593912);
        this.mShrinkPathInterpolator = (PathInterpolator) AnimationUtils.loadInterpolator(getContext(), 50593911);
        this.strengthen_anim_time = this.mContext.getResources().getInteger(50987048);
        this.shrink_anim_time = this.mContext.getResources().getInteger(50987049);
        this.strengthenAnimator = ValueAnimator.ofInt(this.minHeight, this.maxHeight);
        this.shrinkAnimator = ValueAnimator.ofInt(this.maxHeight, this.minHeight);
        this.strengthenAnimator.setInterpolator(this.mStrengthenPathInterpolator);
        this.strengthenAnimator.setDuration(this.strengthen_anim_time);
        this.shrinkAnimator.setInterpolator(this.mShrinkPathInterpolator);
        this.shrinkAnimator.setDuration(this.shrink_anim_time);
        this.strengthenThumbAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.shrinkThumbAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.currentThumbHeight = this.mThumb.getIntrinsicHeight();
        this.strengthenThumbAnimator.setInterpolator(this.mShrinkPathInterpolator);
        this.strengthenThumbAnimator.setDuration(this.shrink_anim_time);
        this.shrinkThumbAnimator.setInterpolator(this.mShrinkPathInterpolator);
        this.shrinkThumbAnimator.setDuration(this.shrink_anim_time);
        this.mPaint = new Paint(1);
    }

    private void startStrengthenAnim() {
        if (this.isVigourStyle) {
            this.strengthenThumbAnimator.start();
            this.strengthenThumbAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsSeekBar.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    float interpolatedTime = ((Float) animation.getAnimatedValue()).floatValue();
                    AbsSeekBar.this.currentHeigh = (int) (AbsSeekBar.this.minHeight + ((AbsSeekBar.this.maxHeight - AbsSeekBar.this.minHeight) * interpolatedTime));
                    AbsSeekBar.this.currentThumbHeight = (int) (AbsSeekBar.this.mThumb.getIntrinsicHeight() + ((AbsSeekBar.this.maxHeight - AbsSeekBar.this.mThumb.getIntrinsicHeight()) * interpolatedTime));
                    AbsSeekBar.this.updateThumbAndTrackPos(AbsSeekBar.this.getWidth(), AbsSeekBar.this.getHeight());
                }
            });
        }
    }

    private void startShrinkAnim() {
        if (this.isVigourStyle) {
            this.strengthenThumbAnimator.cancel();
            this.mAnimEndHeight = this.currentHeigh;
            this.mAnimEndThumbHeight = this.currentThumbHeight;
            this.shrinkThumbAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.shrinkThumbAnimator.setDuration((this.shrink_anim_time * (this.currentHeigh - this.minHeight)) / (this.maxHeight - this.minHeight));
            this.shrinkThumbAnimator.start();
            this.shrinkThumbAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsSeekBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    float interpolatedTime = ((Float) animation.getAnimatedValue()).floatValue();
                    AbsSeekBar.this.currentHeigh = (int) (AbsSeekBar.this.mAnimEndHeight + ((AbsSeekBar.this.minHeight - AbsSeekBar.this.mAnimEndHeight) * interpolatedTime));
                    AbsSeekBar.this.currentThumbHeight = (int) (AbsSeekBar.this.mAnimEndThumbHeight + ((AbsSeekBar.this.mThumb.getIntrinsicHeight() - AbsSeekBar.this.mAnimEndThumbHeight) * interpolatedTime));
                    AbsSeekBar.this.updateThumbAndTrackPos(AbsSeekBar.this.getWidth(), AbsSeekBar.this.getHeight());
                }
            });
        }
    }

    private void startThumbAnimation() {
        if (this.mDoThumbAnim) {
            this.shrink_anim_time = this.mContext.getResources().getInteger(50987049);
            this.mShrinkPathInterpolator = (PathInterpolator) AnimationUtils.loadInterpolator(getContext(), 50593911);
            this.mThumbAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mThumbAnimator.setInterpolator(this.mShrinkPathInterpolator);
            PathInterpolator thumPressInterpolator = new PathInterpolator(0.25f, 0.45f, 0.3f, 1.0f);
            this.mThumbAnimator.setInterpolator(thumPressInterpolator);
            this.mThumbAnimator.setDuration(200L);
            final int enlargeValue = dp2px(4);
            this.mThumbAnimator.start();
            this.mThumbAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsSeekBar.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    float interpolatedTime = ((Float) animation.getAnimatedValue()).floatValue();
                    if (AbsSeekBar.this.mThumb != null) {
                        AbsSeekBar.this.mThumbWidth = AbsSeekBar.this.mThumb.getIntrinsicWidth();
                        AbsSeekBar.this.mThumbHeight = AbsSeekBar.this.mThumb.getIntrinsicHeight();
                        AbsSeekBar.this.mCurrentThumbWidth = AbsSeekBar.this.mThumbWidth + ((int) (enlargeValue * interpolatedTime));
                        AbsSeekBar.this.mCurrentThumbHeight = AbsSeekBar.this.mThumbHeight + ((int) (enlargeValue * interpolatedTime));
                    }
                    AbsSeekBar.this.updateThumbAndTrackPos(AbsSeekBar.this.getWidth(), AbsSeekBar.this.getHeight());
                }
            });
        }
    }

    private void startThumbTranslateAnimtion(final int left) {
        this.mThumbTransInterpolator = new PathInterpolator(0.28f, 0.4f, 0.2f, 1.0f);
        this.mThumbTransAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mThumbTransAnimator.setInterpolator(this.mThumbTransInterpolator);
        this.mThumbTransAnimator.setDuration(200L);
        this.mThumbTransAnimator.start();
        this.mThumbTransAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsSeekBar.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                int current;
                float interpolatedTime = ((Float) animation.getAnimatedValue()).floatValue();
                Rect thumbRect = AbsSeekBar.this.mThumb.getBounds();
                AbsSeekBar.this.mThumbWidth = AbsSeekBar.this.mThumb.getIntrinsicWidth();
                if (left > AbsSeekBar.this.mBeforeTransPosition) {
                    int total = left - AbsSeekBar.this.mBeforeTransPosition;
                    current = AbsSeekBar.this.mBeforeTransPosition + ((int) (total * interpolatedTime));
                } else {
                    int total2 = AbsSeekBar.this.mBeforeTransPosition - left;
                    current = AbsSeekBar.this.mBeforeTransPosition - ((int) (total2 * interpolatedTime));
                }
                AbsSeekBar.this.mThumb.setBounds(current, thumbRect.top, AbsSeekBar.this.mThumbWidth + current, thumbRect.bottom);
                AbsSeekBar.this.updateGestureExclusionRects();
                if (interpolatedTime == 1.0f) {
                    AbsSeekBar.this.mBeforeTransPosition = AbsSeekBar.this.mThumb.getBounds().left;
                }
            }
        });
    }

    private void startShrinkThumbAnimation() {
        if (this.mTickCount > 1 && this.mDoThumbAnim) {
            this.mThumbAnimator.cancel();
            this.mDoThumbAnim = false;
            this.mDoThumbTranslateAnim = false;
            this.shrink_anim_time = this.mContext.getResources().getInteger(50987049);
            this.mShrinkPathInterpolator = (PathInterpolator) AnimationUtils.loadInterpolator(getContext(), 50593911);
            this.mShrinkThumbAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            PathInterpolator thumbPressInterpolator = new PathInterpolator(0.25f, 0.45f, 0.3f, 1.0f);
            this.mShrinkThumbAnimator.setDuration(250L);
            this.mShrinkThumbAnimator.setInterpolator(thumbPressInterpolator);
            this.mShrinkThumbAnimator.start();
            this.mShrinkThumbAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsSeekBar.5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    float interpolatedTime = ((Float) animation.getAnimatedValue()).floatValue();
                    if (AbsSeekBar.this.mThumb != null) {
                        AbsSeekBar.this.mCurrentThumbWidth -= (int) ((AbsSeekBar.this.mCurrentThumbWidth - AbsSeekBar.this.mThumbWidth) * interpolatedTime);
                        AbsSeekBar.this.mCurrentThumbHeight -= (int) ((AbsSeekBar.this.mCurrentThumbHeight - AbsSeekBar.this.mThumbHeight) * interpolatedTime);
                    }
                    AbsSeekBar.this.updateThumbAndTrackPos(AbsSeekBar.this.getWidth(), AbsSeekBar.this.getHeight());
                }
            });
        }
    }

    private Bitmap makeSrc(int width, int height) {
        Bitmap bm = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bm);
        c.setNightMode(0);
        this.mPaint.setColor(-65536);
        c.drawRoundRect(0.0f, 0.0f, width, height, height / 2, height / 2, this.mPaint);
        return bm;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.isVigourStyle) {
            canvas.setNightMode(0);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if ((this.isVigourStyle && !this.allowDispatchTouchEvent) || (!this.allowDispatchTouchEvent && this.mTickCount > 1)) {
            switch (event.getAction()) {
                case 0:
                    getParent().requestDisallowInterceptTouchEvent(true);
                    break;
                case 1:
                    getParent().requestDisallowInterceptTouchEvent(false);
                    break;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (this.oldOrientation != newConfig.orientation) {
            this.mMaxSrcBitmap = null;
            this.oldOrientation = newConfig.orientation;
        }
    }

    private void resetSrcBitmap() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (width > 0 && this.currentHeigh > 0) {
            this.minSrcHeight = (this.maxHeight + this.minHeight) / 2;
            this.midSrcHeight = (this.minSrcHeight + this.maxHeight) / 2;
            if (this.maxHeight > 0) {
                this.mMaxSrcBitmap = makeSrc(width, this.maxHeight);
            }
            if (this.minSrcHeight > 0) {
                this.mMinSrcBitmap = makeSrc(width, this.minSrcHeight);
            }
            if (this.midSrcHeight > 0) {
                this.mMidSrcBitmap = makeSrc(width, this.midSrcHeight);
            }
        }
    }

    private void drawRoundRect(Canvas canvas) {
        if (this.isVigourStyle) {
            if (this.mMaxSrcBitmap == null || this.mMinSrcBitmap == null || this.mMidSrcBitmap == null) {
                resetSrcBitmap();
            }
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            this.mPaint.reset();
            this.mPaint.setAntiAlias(true);
            this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            if (this.currentHeigh <= this.minSrcHeight) {
                canvas.drawBitmap(this.mMinSrcBitmap, getPaddingLeft(), (getHeight() - this.minSrcHeight) / 2, this.mPaint);
            } else if (this.currentHeigh <= this.midSrcHeight) {
                canvas.drawBitmap(this.mMidSrcBitmap, getPaddingLeft(), (getHeight() - this.midSrcHeight) / 2, this.mPaint);
            } else {
                canvas.drawBitmap(this.mMaxSrcBitmap, getPaddingLeft(), (getHeight() - this.maxHeight) / 2, this.mPaint);
            }
            this.mPaint.setXfermode(null);
        }
    }

    private void drawCircleRect(Canvas canvas) {
        if (this.isVigourStyle) {
            int width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) + this.mThumbOffset;
            if (this.minHeight > 0 && this.currentHeigh > this.minHeight && width > 0) {
                this.mMidSrcBitmap = makeCircleSrc(width, this.currentHeigh);
                int heightOffset = ((getHeight() - this.currentHeigh) - 1) / 2;
                if (getCurrentDrawable() != null) {
                    heightOffset = getCurrentDrawable().getBounds().top;
                }
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                this.mPaint.reset();
                this.mPaint.setAntiAlias(true);
                this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                if (isLayoutRtl() && this.mMirrorForRtl) {
                    canvas.drawBitmap(this.mMidSrcBitmap, getPaddingLeft() - this.mThumbOffset, heightOffset, this.mPaint);
                } else {
                    canvas.drawBitmap(this.mMidSrcBitmap, getPaddingLeft(), heightOffset, this.mPaint);
                }
                this.mPaint.setXfermode(null);
            }
        }
    }

    private void drawTickMarksRom13_5(Canvas canvas) {
        if (this.mTickMark != null) {
            refreshTickLevel();
            canvas.setNightMode(0);
            int count = this.mTickCount - 1;
            int thumbWidth = this.mThumb.getIntrinsicWidth();
            int i = thumbWidth / 2;
            if (count > 1) {
                int w = this.mTickMark.getIntrinsicWidth();
                int h = this.mTickMark.getIntrinsicHeight();
                int halfW = w >= 0 ? w / 2 : 1;
                int halfH = h >= 0 ? h / 2 : 1;
                this.mTickMark.setBounds(-halfW, -halfH, halfW, halfH);
                float spacing = (((getWidth() - this.mPaddingLeft) - this.mPaddingRight) - w) / count;
                int saveCount = canvas.save();
                canvas.translate(this.mPaddingLeft + halfW, getHeight() / 2);
                for (int i2 = 0; i2 < this.mTickCount; i2++) {
                    if (i2 == this.mTickCount - 1) {
                        this.mTickMark.draw(canvas);
                    } else {
                        this.mTickMark.draw(canvas);
                        canvas.translate(spacing, 0.0f);
                    }
                }
                canvas.restoreToCount(saveCount);
            }
        }
    }

    private void initLevelProgressRom13_5() {
        int count = this.mTickCount - 1;
        int thumbWidth = this.mThumb.getIntrinsicWidth();
        int i = thumbWidth / 2;
        this.mThumbWidth = thumbWidth;
        float spacing = ((getWidth() - this.mPaddingLeft) - this.mPaddingRight) / count;
        int width = (getWidth() - this.mPaddingLeft) - this.mPaddingRight;
        int total = getMax() - getMin();
        this.mLevelProgress = new int[this.mTickCount];
        this.mLevelProgress[0] = getMin();
        for (int i2 = 0; i2 < this.mTickCount; i2++) {
            this.mLevelProgress[i2] = (int) (i2 * spacing * (total / width));
        }
        this.mRemeasure = false;
    }

    private Bitmap makeCircleSrc(int width, int height) {
        if (this.mMidSrcBitmap != null) {
            this.mMidSrcBitmap.recycle();
        }
        this.mMidSrcBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.mMidSrcBitmap.setDensity((int) (this.mDensity * 160.0f));
        Canvas c = new Canvas(this.mMidSrcBitmap);
        c.setNightMode(0);
        this.mPaint.setColor(-1);
        c.drawRoundRect(0.0f, 0.0f, width, height, height / 2, height / 2, this.mPaint);
        return this.mMidSrcBitmap;
    }

    private void setProgressRom13_5(int progress, boolean fromUser, boolean animate) {
        if (this.mLevelProgress == null || this.mRemeasure) {
            initLevelProgressRom13_5();
        }
        int total = getMax() - getMin();
        float range = total / (this.mTickCount - 1);
        int level = (int) ((progress / range) + 0.5f);
        if (level >= this.mTickCount - 1) {
            level = this.mTickCount - 1;
        } else if (level < 0) {
            level = 0;
        }
        if (level != this.mCurrentTick) {
            this.mCurrentTick = level;
        }
        super.setProgressInternal(this.mLevelProgress[level], fromUser, animate);
    }

    @Override // android.widget.ProgressBar
    @RemotableViewMethod
    public boolean setProgressInternal(int progress, boolean fromUser, boolean animate) {
        if (this.mTickCount > 1) {
            setProgressRom13_5(progress, fromUser, animate);
            return true;
        }
        return super.setProgressInternal(progress, fromUser, animate);
    }

    public void setTickCount(int count) {
        this.mTickCount = count;
        this.mRemeasure = true;
        initLevelProgressRom13_5();
        this.mSeekbarTouchHelper = new SeekbarTouchHelper(this);
        setAccessibilityDelegate(this.mSeekbarTouchHelper);
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent event) {
        if (this.mSeekbarTouchHelper != null && this.mSeekbarTouchHelper.dispatchHoverEvent(event)) {
            return true;
        }
        return super.dispatchHoverEvent(event);
    }

    public int getCurrentTickLevel() {
        return this.mCurrentTick;
    }

    public void setCurrentTickLevel(int level) {
        if (this.mTickCount > 1) {
            if (level >= this.mTickCount - 1) {
                level = this.mTickCount - 1;
            } else if (level < 0) {
                level = 0;
            }
            if (this.mCurrentTick != level) {
                this.mCurrentTick = level;
                this.mRefreshTick = true;
                lambda$onDrawScrollBars$5();
            }
        }
    }

    private void refreshTickLevel() {
        if (this.mRefreshTick || this.mRemeasure) {
            if (this.mLevelProgress == null || this.mRemeasure) {
                initLevelProgressRom13_5();
            }
            setProgressInternal(this.mLevelProgress[this.mCurrentTick], false, false);
            this.mRefreshTick = false;
        }
    }

    private int dp2px(int dp) {
        float density = Resources.getSystem().getDisplayMetrics().density;
        return (int) ((dp * density) + 0.5f);
    }

    public void setTickContentDes(List<String> contentDes) {
        if (contentDes.size() < this.mTickCount) {
            throw new IllegalArgumentException("contentDes list size must larger than or equal to tickcount");
        }
        this.mTickContentDes = contentDes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getIndexForTick(float x, float y) {
        float spacing = ((getWidth() - this.mPaddingLeft) - this.mPaddingRight) / (this.mTickCount - 1);
        int index = (int) ((x / spacing) + 0.5f);
        return Math.min(this.mTickCount - 1, index);
    }

    private Rect getBoundsForIndex_Rom13(int virtualViewId, Rect tempBounds) {
        int spacing = (int) (((getWidth() - this.mPaddingLeft) - this.mPaddingRight) / this.mTickCount);
        int thumbWidth = this.mThumb.getIntrinsicWidth();
        int thumbHeight = this.mThumb.getIntrinsicHeight();
        int tickMarkWidth = this.mTickMark.getIntrinsicWidth();
        int left = (spacing * virtualViewId) + (spacing / 2) + (tickMarkWidth * virtualViewId);
        int right = (thumbWidth * 3) + left;
        int top = (-thumbHeight) * 2;
        int bottom = thumbHeight * 2;
        tempBounds.set(left, top, right, bottom);
        return tempBounds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getBoundsForIndex(int virtualViewId, Rect tempBounds) {
        this.mTickMark.getIntrinsicWidth();
        getHeight();
        int thumbWidth = this.mThumb.getIntrinsicWidth();
        int thumbHeight = this.mThumb.getIntrinsicHeight();
        int spacing = (int) (((getWidth() - this.mPaddingLeft) - this.mPaddingRight) / (this.mTickCount - 1));
        int left = spacing * virtualViewId;
        int right = left + thumbWidth + (thumbHeight / 2);
        int top = -thumbHeight;
        int bottom = (thumbHeight / 2) + thumbHeight;
        tempBounds.set(left, top, right, bottom);
        return tempBounds;
    }

    private class SeekbarTouchHelper extends ExploreByTouchHelper {
        private final Rect mTempRect;

        public SeekbarTouchHelper(View forView) {
            super(forView);
            this.mTempRect = new Rect();
        }

        @Override // com.android.internal.widget.ExploreByTouchHelper
        protected int getVirtualViewAt(float x, float y) {
            int index = AbsSeekBar.this.getIndexForTick(x, y);
            return index;
        }

        @Override // com.android.internal.widget.ExploreByTouchHelper
        protected void getVisibleVirtualViews(IntArray virtualViewIds) {
            int totalCount = AbsSeekBar.this.mTickCount - 1;
            for (int i = 0; i <= totalCount; i++) {
                virtualViewIds.add(i);
            }
        }

        @Override // com.android.internal.widget.ExploreByTouchHelper
        protected void onPopulateEventForVirtualView(int virtualViewId, AccessibilityEvent event) {
            if (AbsSeekBar.this.mTickContentDes.size() <= 0) {
                event.getText().add("");
            } else {
                String tickDes = (String) AbsSeekBar.this.mTickContentDes.get(virtualViewId);
                event.getText().add(tickDes);
            }
            event.setChecked(virtualViewId == AbsSeekBar.this.mCurrentTick);
        }

        @Override // com.android.internal.widget.ExploreByTouchHelper
        protected void onPopulateNodeForVirtualView(int virtualViewId, AccessibilityNodeInfo node) throws Resources.NotFoundException {
            String tickDes = "";
            if (AbsSeekBar.this.mTickContentDes.size() > 0) {
                tickDes = (String) AbsSeekBar.this.mTickContentDes.get(virtualViewId);
                node.setText(tickDes);
            } else {
                node.setText("");
            }
            Rect boundsForIndex = AbsSeekBar.this.getBoundsForIndex(virtualViewId, this.mTempRect);
            node.setBoundsInParent(boundsForIndex);
            if (AbsSeekBar.this.mCurrentTick != virtualViewId) {
                node.addAction(16);
                node.setCheckable(true);
                node.setChecked(false);
            } else {
                node.setClickable(false);
                node.removeAction(16);
                String selectStr = AbsSeekBar.this.mContext.getResources().getString(51249795);
                node.setText(selectStr + tickDes);
            }
        }

        @Override // com.android.internal.widget.ExploreByTouchHelper
        protected boolean onPerformActionForVirtualView(int virtualViewId, int action, Bundle arguments) throws Resources.NotFoundException {
            switch (action) {
                case 16:
                    boolean returnValue = AbsSeekBar.this.setProgressInternal(AbsSeekBar.this.mLevelProgress[virtualViewId], false, true);
                    if (AbsSeekBar.this.mTickContentDes.size() > 0) {
                        String selectStr = AbsSeekBar.this.mContext.getResources().getString(51249888);
                        String desStr = String.format(selectStr, AbsSeekBar.this.mTickContentDes.get(virtualViewId));
                        AbsSeekBar.this.announceForAccessibility(desStr);
                    }
                    return returnValue;
                default:
                    return false;
            }
        }
    }
}
