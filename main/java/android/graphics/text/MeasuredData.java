package android.graphics.text;

import dalvik.annotation.optimization.CriticalNative;
import dalvik.annotation.optimization.FastNative;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes.dex */
public class MeasuredData {
    private static final NativeAllocationRegistry sRegistry = NativeAllocationRegistry.createMalloced(MeasuredData.class.getClassLoader(), nGetReleaseFunc());
    private long mNativePtr;
    private boolean mNeedDoFBoringLayout = false;

    private static native float nBoringLayoutGetFLayoutAllGlyphWidth(long j, float[] fArr, int i, boolean z);

    private static native float nBoringLayoutUseMeasuredDataDoFLayout(long j, char[] cArr, int i, float f, boolean z, boolean z2, boolean z3, boolean z4);

    private static native float nComputeAddLayoutWidth(long j, char[] cArr, int i, int i2, int i3, boolean z, float f, boolean z2, boolean z3, boolean z4, boolean z5);

    @CriticalNative
    private static native long nGetReleaseFunc();

    @FastNative
    private static native long nInit();

    private static native void nMoveFLayoutDataToTextLayoutHelper(long j, long j2);

    private static native void nSetTextLength(long j, int i);

    public boolean isNeedDoFBoringLayout() {
        return this.mNeedDoFBoringLayout;
    }

    public void setNeedDoFBoringLayout(boolean need) {
        this.mNeedDoFBoringLayout = need;
    }

    public MeasuredData() {
        this.mNativePtr = 0L;
        this.mNativePtr = nInit();
        sRegistry.registerNativeAllocation(this, this.mNativePtr);
    }

    public long getNativePtr() {
        return this.mNativePtr;
    }

    public float computeAddLayoutWidth(CharSequence text, int start, int end, boolean runIsRtl, float cnGlyphWidth, boolean isEnableCnPunctuationSqueeze, boolean isEnableGlyphStretch, boolean isEnableBig5PunctuationSqueeze, boolean isEnableCnEnMixSpaceSqueeze) {
        if (text == null) {
            return 0.0f;
        }
        return nComputeAddLayoutWidth(this.mNativePtr, text.toString().toCharArray(), text.length(), start, end, runIsRtl, cnGlyphWidth, isEnableCnPunctuationSqueeze, isEnableGlyphStretch, isEnableBig5PunctuationSqueeze, isEnableCnEnMixSpaceSqueeze);
    }

    public void setTextLength(int length) {
        nSetTextLength(this.mNativePtr, length);
    }

    public void clearTextLength() {
        nSetTextLength(this.mNativePtr, 0);
    }

    public float boringLayoutUseMeasuredDataDoFLayout(CharSequence text, float cnGlyphWidth, boolean bEnableCnPunctuationSqueeze, boolean bEnableGlyphStretch, boolean bEnableBig5PunctuationSqueeze, boolean bEnableCnEnMixSpaceSqueeze) {
        return nBoringLayoutUseMeasuredDataDoFLayout(this.mNativePtr, text.toString().toCharArray(), text.length(), cnGlyphWidth, bEnableCnPunctuationSqueeze, bEnableGlyphStretch, bEnableBig5PunctuationSqueeze, bEnableCnEnMixSpaceSqueeze);
    }

    public void moveFLayoutDataToTextLayoutHelper(TextLayoutHelper helper) {
        if (helper != null) {
            nMoveFLayoutDataToTextLayoutHelper(this.mNativePtr, helper.getNativePtr());
        }
    }

    public float boringLayoutGetFLayoutAllGlyphWidth(float[] outAllGlyphWidthOffset, int nLength, boolean bEnableGlyphStretch) {
        return nBoringLayoutGetFLayoutAllGlyphWidth(this.mNativePtr, outAllGlyphWidthOffset, nLength, bEnableGlyphStretch);
    }
}
