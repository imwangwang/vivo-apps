package android.graphics.text;

import android.text.TextUtils;
import dalvik.annotation.optimization.CriticalNative;
import dalvik.annotation.optimization.FastNative;
import java.util.ArrayList;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes.dex */
public class TextLayoutHelper {
    static final String LOG_TAG = "TextLayoutHelper";
    private boolean mFzLayoutEnable;
    private long mNativePtr;
    private int mTextSize;
    private static boolean SWITCH_IS_ENABLE = true;
    private static boolean ENABLE_CN_PUNCTUATION_SQUEEZE = true;
    private static boolean ENABLE_BIG5_PUNCTUATION_SQUEEZE = true;
    private static boolean IS_IN_WHITE_LIST = false;
    static final ArrayList<String> TEXT_FLAYOUT_BLACKLIST = new ArrayList<String>() { // from class: android.graphics.text.TextLayoutHelper.1
        {
            add("com.qiyi.video");
            add("com.lofter.android");
        }
    };
    static final ArrayList<String> PUNCTUATION_SQUEEZE_BLACKLIST = new ArrayList<String>() { // from class: android.graphics.text.TextLayoutHelper.2
        {
            add("com.xunmeng.pinduoduo");
            add("com.izaodao.cd");
        }
    };
    private static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(TextLayoutHelper.class.getClassLoader(), nGetReleaseFunc());

    private static native boolean nCheckTextNeedDoFBoringLayout(char[] cArr, int i);

    private static native boolean nGetEnableBig5PunctuationSqueeze(long j);

    private static native boolean nGetEnableCnEnMixSpaceSqueeze(long j);

    private static native boolean nGetEnableCnPunctuationSqueeze(long j);

    private static native boolean nGetEnableGlyphStretch(long j);

    private static native boolean nGetEnableJustified(long j);

    @CriticalNative
    private static native long nGetReleaseFunc();

    private static native float nGetRunAdvanceAddWidth(long j, int i, int i2);

    @FastNative
    private static native long nInit(int i);

    private static native void nSetCnEnNumberSpaceWidthRatio(float f);

    private static native void nSetCnPunctuationSqueezeWidthRatio(float f);

    private static native void nSetCrtIsFirstParagraph(long j, boolean z);

    private static native void nSetEnableBig5PunctuationSqueeze(long j, boolean z);

    private static native void nSetEnableCnEnMixSpaceSqueeze(long j, boolean z);

    private static native void nSetEnableCnPunctuationSqueeze(long j, boolean z);

    private static native void nSetEnableGlyphStretch(long j, boolean z);

    private static native void nSetEnableJustified(long j, boolean z);

    private static native void nSetEnableLayout(boolean z);

    private static native void nSetGlyphStretchMaxWidthRatio(float f);

    private static native void nSetIsEnablePrintLogs(boolean z);

    private static native void nSetIsForceJustified(boolean z);

    private static native void nSetIsGlobalEnableBig5PunctuationSqueeze(boolean z);

    private static native void nSetIsGlobalEnableCnPunctuationSqueeze(boolean z);

    private static native void nSetIsGlobalEnableGreedyBreakOptimize(boolean z);

    private static native void nSetIsGlobalEnableJustifiedOptimize(boolean z);

    private static native void nSetMaxLines(long j, int i);

    private static native void nSetParagraphLength(long j, int i);

    private static native void nSetTextSize(long j, float f);

    private static native void nStaticLayoutEllipsisClearFLayoutData(long j, int i, int i2);

    private static native void nTextChangedFlushHelperData(long j, int i, int i2, int i3, int i4);

    public static final class Builder {
        private int mEnd;
        private int mStart;
        private CharSequence mText;

        public Builder setText(CharSequence text, int start, int end) {
            this.mText = text;
            this.mStart = start;
            this.mEnd = end;
            return this;
        }

        public TextLayoutHelper build() {
            return new TextLayoutHelper(this);
        }
    }

    public long getNativePtr() {
        return this.mNativePtr;
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    public boolean isFzLayoutEnable() {
        return this.mFzLayoutEnable;
    }

    public void setFzLayoutEnable(boolean enable) {
        this.mFzLayoutEnable = enable;
    }

    public void textChangedFlushHelperData(int textChangedLen, int changeLen, int changeBeforeParagraphEnd, int changeNextParagraphStart) {
        this.mTextSize = textChangedLen;
        nTextChangedFlushHelperData(this.mNativePtr, textChangedLen, changeLen, changeBeforeParagraphEnd, changeNextParagraphStart);
    }

    public void staticLayoutEllipsisClearFLayoutData(int nHelperIndex, int nClearGlyphLen) {
        nStaticLayoutEllipsisClearFLayoutData(this.mNativePtr, nHelperIndex, nClearGlyphLen);
    }

    public float getRunAdvanceAddWidth(int nAllTextStartIndex, int nLength) {
        return nGetRunAdvanceAddWidth(this.mNativePtr, nAllTextStartIndex, nLength);
    }

    public static boolean isEnableLayout() {
        return SWITCH_IS_ENABLE;
    }

    public static void setEnableLayout(boolean enable) {
        SWITCH_IS_ENABLE = enable;
        nSetEnableLayout(enable);
    }

    public static void setForceJustified(boolean enable) {
        nSetIsForceJustified(enable);
    }

    public static void setAppEnableCnPunctuationSqueeze(boolean enable) {
        ENABLE_CN_PUNCTUATION_SQUEEZE = enable;
        nSetIsGlobalEnableCnPunctuationSqueeze(enable);
    }

    public static boolean isAppEnableCnPunctuationSqueeze() {
        return ENABLE_CN_PUNCTUATION_SQUEEZE;
    }

    public static void setAppEnableBig5PunctuationSqueeze(boolean enable) {
        ENABLE_BIG5_PUNCTUATION_SQUEEZE = enable;
        nSetIsGlobalEnableBig5PunctuationSqueeze(enable);
    }

    public static boolean isAppEnableBig5PunctuationSqueeze() {
        return ENABLE_BIG5_PUNCTUATION_SQUEEZE;
    }

    public static void setAppInWhiteList(boolean inWhiteList) {
        IS_IN_WHITE_LIST = inWhiteList;
    }

    public static boolean isAppInWhiteList() {
        return IS_IN_WHITE_LIST;
    }

    public static void setCnPunctuationSqueezeWidthRatio(float ratio) {
        nSetCnPunctuationSqueezeWidthRatio(ratio);
    }

    public static void setCnEnNumberSpaceWidthRatio(float ratio) {
        nSetCnEnNumberSpaceWidthRatio(ratio);
    }

    public static void setGlyphStretchMaxWidthRatio(float ratio) {
        nSetGlyphStretchMaxWidthRatio(ratio);
    }

    public static void setIsEnablePrintLogs(boolean enable) {
        nSetIsEnablePrintLogs(enable);
    }

    public static boolean checkTextNeedDoFBoringLayout(CharSequence text) {
        if (text == null) {
            return false;
        }
        if (text.length() > 50) {
            return true;
        }
        return nCheckTextNeedDoFBoringLayout(text.toString().toCharArray(), text.length());
    }

    public boolean isEnableJustified() {
        return nGetEnableJustified(this.mNativePtr);
    }

    public void setEnableJustified(boolean enable) {
        nSetEnableJustified(this.mNativePtr, enable);
    }

    public void setEnableCnPunctuationSqueeze(boolean enable) {
        nSetEnableCnPunctuationSqueeze(this.mNativePtr, enable);
    }

    public boolean isEnableCnPunctuationSqueeze() {
        return nGetEnableCnPunctuationSqueeze(this.mNativePtr);
    }

    public void setEnableBig5PunctuationSqueeze(boolean enable) {
        nSetEnableBig5PunctuationSqueeze(this.mNativePtr, enable);
    }

    public boolean isEnableBig5PunctuationSqueeze() {
        return isEnableCnPunctuationSqueeze() && nGetEnableBig5PunctuationSqueeze(this.mNativePtr);
    }

    public void setEnableGlyphStretch(boolean enable) {
        nSetEnableGlyphStretch(this.mNativePtr, enable);
    }

    public boolean isEnableGlyphStretch() {
        return nGetEnableGlyphStretch(this.mNativePtr);
    }

    public void setEnableCnEnMixSpaceSqueeze(boolean enable) {
        nSetEnableCnEnMixSpaceSqueeze(this.mNativePtr, enable);
    }

    public boolean getEnableCnEnMixSpaceSqueeze() {
        return nGetEnableCnEnMixSpaceSqueeze(this.mNativePtr);
    }

    public void setMaxLines(int lines) {
        nSetMaxLines(this.mNativePtr, lines);
    }

    public void setTextSize(float size) {
        nSetTextSize(this.mNativePtr, size);
    }

    public void setParagraphLength(int paragraphLength) {
        nSetParagraphLength(this.mNativePtr, paragraphLength);
    }

    public void setCrtIsFirstParagraph(boolean crtIsFirstParagraph) {
        nSetCrtIsFirstParagraph(this.mNativePtr, crtIsFirstParagraph);
    }

    public static void setAppEnableJustifiedOptimize(boolean enable) {
        nSetIsGlobalEnableJustifiedOptimize(enable);
    }

    public static void setAppEnableGreedyBreakOptimize(boolean enable) {
        nSetIsGlobalEnableGreedyBreakOptimize(enable);
    }

    private TextLayoutHelper(Builder b) {
        this.mNativePtr = 0L;
        this.mTextSize = 0;
        this.mFzLayoutEnable = false;
        int nTxtLen = b.mEnd - b.mStart;
        if (b.mText == null || nTxtLen <= 0) {
            this.mTextSize = 0;
            this.mNativePtr = nInit(0);
        } else {
            this.mNativePtr = nInit(nTxtLen);
            this.mTextSize = nTxtLen;
        }
        sRegistry.registerNativeAllocation(this, this.mNativePtr);
    }

    public static void init(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return;
        }
        if (TEXT_FLAYOUT_BLACKLIST.contains(packageName)) {
            setEnableLayout(false);
        } else if (PUNCTUATION_SQUEEZE_BLACKLIST.contains(packageName)) {
            setAppEnableCnPunctuationSqueeze(false);
        }
    }
}
