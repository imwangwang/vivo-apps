package android.text;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.text.LineBreakConfig;
import android.graphics.text.TextLayoutHelper;
import android.text.Layout;
import android.text.TextUtils;
import android.text.style.ParagraphStyle;

/* loaded from: classes4.dex */
public class BoringLayout extends Layout implements TextUtils.EllipsizeCallback {
    int mBottom;
    private int mBottomPadding;
    int mDesc;
    private String mDirect;
    private final RectF mDrawingBounds;
    private int mEllipsizedCount;
    private int mEllipsizedStart;
    private int mEllipsizedWidth;
    private float mMax;
    private Paint mPaint;
    private int mTopPadding;
    private boolean mUseFallbackLineSpacing;

    public static BoringLayout make(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad) {
        return new BoringLayout(source, paint, outerWidth, align, spacingMult, spacingAdd, metrics, includePad);
    }

    public static BoringLayout make(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingmult, float spacingadd, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth) {
        return new BoringLayout(source, paint, outerWidth, align, spacingmult, spacingadd, metrics, includePad, ellipsize, ellipsizedWidth);
    }

    public static BoringLayout make(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, boolean useFallbackLineSpacing) {
        return new BoringLayout(source, paint, outerWidth, align, 1.0f, 0.0f, metrics, includePad, ellipsize, ellipsizedWidth, useFallbackLineSpacing);
    }

    public BoringLayout replaceOrMake(CharSequence source, TextPaint paint, int outerwidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad) {
        flushFLayoutSwitchIfNecessary(paint);
        replaceWith(source, paint, outerwidth, align, spacingMult, spacingAdd);
        this.mEllipsizedWidth = outerwidth;
        this.mEllipsizedStart = 0;
        this.mEllipsizedCount = 0;
        this.mUseFallbackLineSpacing = false;
        init(source, paint, align, metrics, includePad, true, false);
        return this;
    }

    public BoringLayout replaceOrMake(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, boolean useFallbackLineSpacing) {
        return replaceOrMake(source, paint, outerWidth, align, 1.0f, 0.0f, metrics, includePad, ellipsize, ellipsizedWidth, useFallbackLineSpacing, false, null);
    }

    public BoringLayout replaceOrMake(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingMultiplier, float spacingAmount, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, boolean useFallbackLineSpacing, boolean useBoundsForWidth, Paint.FontMetrics minimumFontMetrics) {
        boolean trust;
        flushFLayoutSwitchIfNecessary(paint);
        if (ellipsize == null || ellipsize == TextUtils.TruncateAt.MARQUEE) {
            replaceWith(source, paint, outerWidth, align, 1.0f, 0.0f);
            this.mEllipsizedWidth = outerWidth;
            this.mEllipsizedStart = 0;
            this.mEllipsizedCount = 0;
            trust = true;
        } else {
            if (paint != null) {
                paint.setEnableBoringLayoutEllipUseFLayout(TextLayoutHelper.isEnableLayout() && paint.isFzLayoutEnable());
            }
            replaceWith(TextUtils.ellipsize(source, paint, ellipsizedWidth, ellipsize, true, this), paint, outerWidth, align, spacingMultiplier, spacingAmount);
            if (paint != null) {
                paint.setEnableBoringLayoutEllipUseFLayout(false);
            }
            this.mEllipsizedWidth = ellipsizedWidth;
            trust = false;
        }
        this.mUseFallbackLineSpacing = useFallbackLineSpacing;
        init(getText(), paint, align, metrics, includePad, trust, useFallbackLineSpacing);
        return this;
    }

    public BoringLayout replaceOrMake(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth) {
        return replaceOrMake(source, paint, outerWidth, align, metrics, includePad, ellipsize, ellipsizedWidth, false);
    }

    public BoringLayout(CharSequence source, TextPaint paint, int outerwidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad) {
        super(source, paint, outerwidth, align, TextDirectionHeuristics.LTR, spacingMult, spacingAdd, includePad, false, outerwidth, null, 1, 0, 0, null, null, 0, LineBreakConfig.NONE, false, false, null);
        this.mDrawingBounds = new RectF();
        this.mEllipsizedWidth = outerwidth;
        this.mEllipsizedStart = 0;
        this.mEllipsizedCount = 0;
        this.mUseFallbackLineSpacing = false;
        flushFLayoutSwitchIfNecessary(paint);
        init(source, paint, align, metrics, includePad, true, false);
    }

    public BoringLayout(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth) {
        this(source, paint, outerWidth, align, spacingMult, spacingAdd, metrics, includePad, ellipsize, ellipsizedWidth, false);
    }

    public BoringLayout(CharSequence source, TextPaint paint, int outerWidth, Layout.Alignment align, float spacingMult, float spacingAdd, Metrics metrics, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, boolean useFallbackLineSpacing) {
        this(source, paint, outerWidth, align, TextDirectionHeuristics.LTR, spacingMult, spacingAdd, includePad, useFallbackLineSpacing, ellipsizedWidth, ellipsize, 1, 0, 0, null, null, 0, LineBreakConfig.NONE, metrics, false, false, null);
    }

    public BoringLayout(CharSequence text, TextPaint paint, int width, Layout.Alignment align, float spacingMult, float spacingAdd, boolean includePad, boolean fallbackLineSpacing, int ellipsizedWidth, TextUtils.TruncateAt ellipsize, Metrics metrics, boolean useBoundsForWidth, boolean shiftDrawingOffsetForStartOverhang, Paint.FontMetrics minimumFontMetrics) {
        this(text, paint, width, align, TextDirectionHeuristics.LTR, spacingMult, spacingAdd, includePad, fallbackLineSpacing, ellipsizedWidth, ellipsize, 1, 0, 0, null, null, 0, LineBreakConfig.NONE, metrics, useBoundsForWidth, shiftDrawingOffsetForStartOverhang, minimumFontMetrics);
    }

    BoringLayout(CharSequence text, TextPaint paint, int width, Layout.Alignment align, TextDirectionHeuristic textDir, float spacingMult, float spacingAdd, boolean includePad, boolean fallbackLineSpacing, int ellipsizedWidth, TextUtils.TruncateAt ellipsize, int maxLines, int breakStrategy, int hyphenationFrequency, int[] leftIndents, int[] rightIndents, int justificationMode, LineBreakConfig lineBreakConfig, Metrics metrics, boolean useBoundsForWidth, boolean shiftDrawingOffsetForStartOverhang, Paint.FontMetrics minimumFontMetrics) {
        boolean trust;
        super(text, paint, width, align, textDir, spacingMult, spacingAdd, includePad, fallbackLineSpacing, ellipsizedWidth, ellipsize, maxLines, breakStrategy, hyphenationFrequency, leftIndents, rightIndents, justificationMode, lineBreakConfig, useBoundsForWidth, shiftDrawingOffsetForStartOverhang, minimumFontMetrics);
        this.mDrawingBounds = new RectF();
        flushFLayoutSwitchIfNecessary(paint);
        if (ellipsize == null || ellipsize == TextUtils.TruncateAt.MARQUEE) {
            this.mEllipsizedWidth = width;
            this.mEllipsizedStart = 0;
            this.mEllipsizedCount = 0;
            trust = true;
            this.mUseFallbackLineSpacing = fallbackLineSpacing;
            init(getText(), paint, align, metrics, includePad, trust, fallbackLineSpacing);
        }
        if (paint != null) {
            paint.setEnableBoringLayoutEllipUseFLayout(TextLayoutHelper.isEnableLayout() && paint.isFzLayoutEnable());
        }
        replaceWith(TextUtils.ellipsize(text, paint, ellipsizedWidth, ellipsize, true, this), paint, width, align, spacingMult, spacingAdd);
        if (paint != null) {
            paint.setEnableBoringLayoutEllipUseFLayout(false);
        }
        this.mEllipsizedWidth = ellipsizedWidth;
        trust = false;
        this.mUseFallbackLineSpacing = fallbackLineSpacing;
        init(getText(), paint, align, metrics, includePad, trust, fallbackLineSpacing);
    }

    void init(CharSequence source, TextPaint paint, Layout.Alignment align, Metrics metrics, boolean includePad, boolean trustWidth, boolean useFallbackLineSpacing) {
        int spacing;
        int i;
        flushFLayoutSwitchIfNecessary(paint);
        if ((source instanceof String) && align == Layout.Alignment.ALIGN_NORMAL) {
            this.mDirect = source.toString();
        } else {
            this.mDirect = null;
        }
        this.mPaint = paint;
        if (includePad) {
            int spacing2 = metrics.bottom - metrics.top;
            this.mDesc = metrics.bottom;
            spacing = spacing2;
        } else {
            int spacing3 = metrics.descent;
            int spacing4 = spacing3 - metrics.ascent;
            this.mDesc = metrics.descent;
            spacing = spacing4;
        }
        this.mBottom = spacing;
        if (trustWidth) {
            this.mMax = metrics.width;
            i = 0;
        } else {
            if (paint != null) {
                flushFLayoutSwitchIfNecessary(paint);
                boolean isMeasureBeforeLayout = TextLayoutHelper.isEnableLayout() && paint.isFzLayoutEnable();
                if (isMeasureBeforeLayout) {
                    isMeasureBeforeLayout = TextLayoutHelper.checkTextNeedDoFBoringLayout(source);
                }
                paint.setCurrentTextNeedDoFBoringLayout(isMeasureBeforeLayout);
                paint.setIsMeasureBeforeLayout(isMeasureBeforeLayout);
                paint.setTextLineMeasureForBoringLayout(true);
                if (isMeasureBeforeLayout) {
                    paint.setCurrentMeasuredDataTextLength(source != null ? source.length() : 0);
                }
            }
            TextLine line = TextLine.obtain();
            line.set(paint, source, 0, source.length(), 1, Layout.DIRS_ALL_LEFT_TO_RIGHT, false, null, this.mEllipsizedStart, this.mEllipsizedStart + this.mEllipsizedCount, useFallbackLineSpacing);
            i = 0;
            this.mMax = (int) Math.ceil(line.metrics(null, null, false, null));
            TextLine.recycle(line);
            if (TextLayoutHelper.isEnableLayout() && paint != null && paint.isFzLayoutEnable() && paint.isCurrentTextNeedDoFBoringLayout()) {
                boolean bIsEnableCnPunctuationSqueeze = paint.getIsEnableCnPunctuationSqueeze() && TextLayoutHelper.isAppEnableCnPunctuationSqueeze();
                boolean bIsEnableBig5PunctuationSqueeze = paint.getIsEnableBig5PunctuationSqueeze() && TextLayoutHelper.isAppEnableBig5PunctuationSqueeze();
                boolean bIsEnableCnEnMixSpaceSqueeze = paint.getEnableCnEnMixSpaceSqueeze();
                float nAddW = paint.boringLayoutUseMeasuredDataDoFLayout(source, this.mPaint.getTextSize(), bIsEnableCnPunctuationSqueeze, this.mPaint.getEnableGlyphStretch(), bIsEnableBig5PunctuationSqueeze, bIsEnableCnEnMixSpaceSqueeze);
                this.mMax = (int) Math.ceil(this.mMax + nAddW);
            }
            if (paint != null) {
                if (paint.getIsMeasureBeforeLayout()) {
                    paint.setCurrentMeasuredDataTextLength(0);
                }
                paint.setIsMeasureBeforeLayout(false);
                paint.setTextLineMeasureForBoringLayout(false);
            }
        }
        initTextLayoutHelper(source, i, source == null ? i : source.length());
        if (TextLayoutHelper.isEnableLayout() && paint != null && paint.isFzLayoutEnable() && paint.isCurrentTextNeedDoFBoringLayout() && getTextLayoutHelper() != null) {
            getTextLayoutHelper().setMaxLines(1);
            getTextLayoutHelper().setParagraphLength(1);
            getTextLayoutHelper().setEnableGlyphStretch(this.mPaint.getEnableGlyphStretch());
            getTextLayoutHelper().setEnableCnPunctuationSqueeze(this.mPaint.getIsEnableCnPunctuationSqueeze());
            getTextLayoutHelper().setEnableBig5PunctuationSqueeze(this.mPaint.getIsEnableBig5PunctuationSqueeze());
            getTextLayoutHelper().setFzLayoutEnable(true);
            paint.moveFLayoutDataToTextLayoutHelper(getTextLayoutHelper());
        }
        if (includePad) {
            this.mTopPadding = metrics.top - metrics.ascent;
            this.mBottomPadding = metrics.bottom - metrics.descent;
        }
        this.mDrawingBounds.set(metrics.mDrawingBounds);
        this.mDrawingBounds.offset(0.0f, this.mBottom - this.mDesc);
    }

    public static Metrics isBoring(CharSequence text, TextPaint paint) {
        return isBoring(text, paint, TextDirectionHeuristics.FIRSTSTRONG_LTR, null);
    }

    public static Metrics isBoring(CharSequence text, TextPaint paint, Metrics metrics) {
        return isBoring(text, paint, TextDirectionHeuristics.FIRSTSTRONG_LTR, metrics);
    }

    private static boolean hasAnyInterestingChars(CharSequence text, int textLength) {
        char[] buffer = TextUtils.obtain(500);
        for (int start = 0; start < textLength; start += 500) {
            try {
                int end = Math.min(start + 500, textLength);
                TextUtils.getChars(text, start, end, buffer, 0);
                int len = end - start;
                for (int i = 0; i < len; i++) {
                    char c = buffer[i];
                    if (c == '\n' || c == '\t' || TextUtils.couldAffectRtl(c)) {
                        TextUtils.recycle(buffer);
                        return true;
                    }
                }
            } finally {
                TextUtils.recycle(buffer);
            }
        }
        return false;
    }

    public static Metrics isBoring(CharSequence text, TextPaint paint, TextDirectionHeuristic textDir, Metrics metrics) {
        return isBoring(text, paint, textDir, false, metrics);
    }

    public static Metrics isBoring(CharSequence text, TextPaint paint, TextDirectionHeuristic textDir, boolean useFallbackLineSpacing, Metrics metrics) {
        return isBoring(text, paint, textDir, useFallbackLineSpacing, null, metrics);
    }

    public static Metrics isBoring(CharSequence text, TextPaint paint, TextDirectionHeuristic textDir, boolean useFallbackLineSpacing, Paint.FontMetrics minimumFontMetrics, Metrics metrics) {
        Metrics fm;
        boolean isMeasureBeforeLayout;
        int textLength = text.length();
        if (hasAnyInterestingChars(text, textLength)) {
            return null;
        }
        if (textDir != null && textDir.isRtl(text, 0, textLength)) {
            return null;
        }
        if (text instanceof Spanned) {
            Spanned sp = (Spanned) text;
            Object[] styles = sp.getSpans(0, textLength, ParagraphStyle.class);
            if (styles.length > 0) {
                return null;
            }
        }
        if (metrics == null) {
            Metrics fm2 = new Metrics();
            fm = fm2;
        } else {
            metrics.reset();
            fm = metrics;
        }
        if (ClientFlags.fixLineHeightForLocale() && minimumFontMetrics != null) {
            fm.set(minimumFontMetrics);
            fm.top = Math.min(fm.top, fm.ascent);
            fm.bottom = Math.max(fm.bottom, fm.descent);
        }
        if (paint != null) {
            if (!TextLayoutHelper.isEnableLayout() || !paint.isFzLayoutEnable()) {
                isMeasureBeforeLayout = false;
            } else {
                isMeasureBeforeLayout = true;
            }
            if (isMeasureBeforeLayout) {
                isMeasureBeforeLayout = TextLayoutHelper.checkTextNeedDoFBoringLayout(text);
            }
            paint.setCurrentTextNeedDoFBoringLayout(isMeasureBeforeLayout);
            paint.setIsMeasureBeforeLayout(isMeasureBeforeLayout);
            paint.setTextLineMeasureForBoringLayout(true);
            if (isMeasureBeforeLayout) {
                paint.setCurrentMeasuredDataTextLength(textLength);
            }
        }
        TextLine line = TextLine.obtain();
        Metrics fm3 = fm;
        line.set(paint, text, 0, textLength, 1, Layout.DIRS_ALL_LEFT_TO_RIGHT, false, null, 0, 0, useFallbackLineSpacing);
        fm3.width = (int) Math.ceil(line.metrics(fm3, fm3.mDrawingBounds, false, null));
        TextLine.recycle(line);
        if (TextLayoutHelper.isEnableLayout() && paint != null && paint.isFzLayoutEnable() && paint.isCurrentTextNeedDoFBoringLayout()) {
            boolean bIsEnableCnPunctuationSqueeze = paint.getIsEnableCnPunctuationSqueeze() && TextLayoutHelper.isAppEnableCnPunctuationSqueeze();
            boolean bIsEnableBig5PunctuationSqueeze = paint.getIsEnableBig5PunctuationSqueeze() && TextLayoutHelper.isAppEnableBig5PunctuationSqueeze();
            boolean bIsEnableCnEnMixSpaceSqueeze = paint.getEnableCnEnMixSpaceSqueeze();
            float nAddW = paint.boringLayoutUseMeasuredDataDoFLayout(text, paint.getTextSize(), bIsEnableCnPunctuationSqueeze, paint.getEnableGlyphStretch(), bIsEnableBig5PunctuationSqueeze, bIsEnableCnEnMixSpaceSqueeze);
            fm3.width = (int) Math.ceil(fm3.width + nAddW);
        }
        if (paint != null) {
            if (paint.getIsMeasureBeforeLayout()) {
                paint.setCurrentMeasuredDataTextLength(0);
            }
            paint.setIsMeasureBeforeLayout(false);
            paint.setTextLineMeasureForBoringLayout(false);
        }
        return fm3;
    }

    @Override // android.text.Layout
    public int getHeight() {
        return this.mBottom;
    }

    @Override // android.text.Layout
    public int getLineCount() {
        return 1;
    }

    @Override // android.text.Layout
    public int getLineTop(int line) {
        if (line == 0) {
            return 0;
        }
        return this.mBottom;
    }

    @Override // android.text.Layout
    public int getLineDescent(int line) {
        return this.mDesc;
    }

    @Override // android.text.Layout
    public int getLineStart(int line) {
        if (line == 0) {
            return 0;
        }
        return getText().length();
    }

    @Override // android.text.Layout
    public int getParagraphDirection(int line) {
        return 1;
    }

    @Override // android.text.Layout
    public boolean getLineContainsTab(int line) {
        return false;
    }

    @Override // android.text.Layout
    public float getLineMax(int line) {
        if (getUseBoundsForWidth()) {
            return super.getLineMax(line);
        }
        return this.mMax;
    }

    @Override // android.text.Layout
    public float getLineWidth(int line) {
        if (getUseBoundsForWidth()) {
            return super.getLineWidth(line);
        }
        if (line == 0) {
            return this.mMax;
        }
        return 0.0f;
    }

    @Override // android.text.Layout
    public final Layout.Directions getLineDirections(int line) {
        return Layout.DIRS_ALL_LEFT_TO_RIGHT;
    }

    @Override // android.text.Layout
    public int getTopPadding() {
        return this.mTopPadding;
    }

    @Override // android.text.Layout
    public int getBottomPadding() {
        return this.mBottomPadding;
    }

    @Override // android.text.Layout
    public int getEllipsisCount(int line) {
        return this.mEllipsizedCount;
    }

    @Override // android.text.Layout
    public int getEllipsisStart(int line) {
        return this.mEllipsizedStart;
    }

    @Override // android.text.Layout
    public int getEllipsizedWidth() {
        return this.mEllipsizedWidth;
    }

    @Override // android.text.Layout
    public boolean isFallbackLineSpacingEnabled() {
        return this.mUseFallbackLineSpacing;
    }

    @Override // android.text.Layout
    public RectF computeDrawingBoundingBox() {
        return this.mDrawingBounds;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // android.text.Layout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r16, android.graphics.Path r17, android.graphics.Paint r18, int r19) {
        /*
            r15 = this;
            r0 = r15
            r9 = r16
            java.lang.String r1 = r0.mDirect
            if (r1 == 0) goto L72
            if (r17 != 0) goto L72
            r1 = 0
            boolean r2 = r15.getUseBoundsForWidth()
            r10 = 0
            if (r2 == 0) goto L29
            boolean r2 = r15.getShiftDrawingOffsetForStartOverhang()
            if (r2 == 0) goto L29
            android.graphics.RectF r2 = r15.computeDrawingBoundingBox()
            float r3 = r2.left
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L29
            float r3 = r2.left
            float r1 = -r3
            r9.translate(r1, r10)
            r11 = r1
            goto L2a
        L29:
            r11 = r1
        L2a:
            boolean r1 = android.graphics.text.TextLayoutHelper.isEnableLayout()
            if (r1 == 0) goto L5c
            android.graphics.text.TextLayoutHelper r1 = r15.getTextLayoutHelper()
            if (r1 == 0) goto L5c
            android.graphics.text.TextLayoutHelper r1 = r15.getTextLayoutHelper()
            boolean r1 = r1.isFzLayoutEnable()
            if (r1 == 0) goto L5c
            android.graphics.text.TextLayoutHelper r1 = r15.getTextLayoutHelper()
            long r12 = r1.getNativePtr()
            r14 = 0
            java.lang.String r2 = r0.mDirect
            int r1 = r0.mBottom
            int r3 = r0.mDesc
            int r1 = r1 - r3
            float r4 = (float) r1
            android.graphics.Paint r5 = r0.mPaint
            r3 = 0
            r1 = r16
            r6 = r12
            r8 = r14
            r1.drawTextUseTextLayoutHelper(r2, r3, r4, r5, r6, r8)
            goto L69
        L5c:
            java.lang.String r1 = r0.mDirect
            int r2 = r0.mBottom
            int r3 = r0.mDesc
            int r2 = r2 - r3
            float r2 = (float) r2
            android.graphics.Paint r3 = r0.mPaint
            r9.drawText(r1, r10, r2, r3)
        L69:
            int r1 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r1 == 0) goto L71
            float r1 = -r11
            r9.translate(r1, r10)
        L71:
            goto L75
        L72:
            super.draw(r16, r17, r18, r19)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.text.BoringLayout.draw(android.graphics.Canvas, android.graphics.Path, android.graphics.Paint, int):void");
    }

    @Override // android.text.TextUtils.EllipsizeCallback
    public void ellipsized(int start, int end) {
        this.mEllipsizedStart = start;
        this.mEllipsizedCount = end - start;
    }

    public static class Metrics extends Paint.FontMetricsInt {
        private final RectF mDrawingBounds = new RectF();
        public int width;

        public RectF getDrawingBoundingBox() {
            return this.mDrawingBounds;
        }

        @Override // android.graphics.Paint.FontMetricsInt
        public String toString() {
            return super.toString() + " width=" + this.width + ", drawingBounds = " + this.mDrawingBounds;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void reset() {
            this.top = 0;
            this.bottom = 0;
            this.ascent = 0;
            this.descent = 0;
            this.width = 0;
            this.leading = 0;
            this.mDrawingBounds.setEmpty();
        }
    }
}
