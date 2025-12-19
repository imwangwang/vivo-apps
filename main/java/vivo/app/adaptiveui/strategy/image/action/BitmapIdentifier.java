package vivo.app.adaptiveui.strategy.image.action;

import android.graphics.Bitmap;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.view.View;
import vivo.app.adaptiveui.config.DebugConfig;

/* loaded from: classes5.dex */
public final class BitmapIdentifier {
    private static final int BITMAP_SAMPLE_HEIGHT = 7;
    private static final int BITMAP_SAMPLE_WIDTH = 7;
    private int mBitmapHeight;
    private int mBitmapWidth;
    private int mViewHeight;
    private String mViewId;
    private int mViewWidth;
    private int[] mBitmapSamplePixel = new int[49];
    private boolean mIsValid = false;

    public static BitmapIdentifier obtain(View view, Bitmap bitmap) {
        BitmapIdentifier key = new BitmapIdentifier();
        if (view == null || bitmap == null) {
            return key;
        }
        key.mBitmapWidth = bitmap.getWidth();
        key.mBitmapHeight = bitmap.getHeight();
        key.mViewWidth = view.getWidth();
        key.mViewHeight = view.getHeight();
        key.mViewId = obtainViewIdentifyCode(view);
        if (key.mBitmapHeight <= 7 || key.mBitmapWidth <= 7) {
            return key;
        }
        key.mIsValid = true;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                key.mBitmapSamplePixel[(i * 7) + j] = bitmap.getPixel(((key.mBitmapWidth * (j * 2)) + 1) / 14, ((key.mBitmapHeight * (i * 2)) + 1) / 14);
            }
        }
        return key;
    }

    public static String obtainViewIdentifyCode(View view) {
        return Integer.toHexString(System.identityHashCode(view));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitmapIdentifier)) {
            return false;
        }
        BitmapIdentifier key = (BitmapIdentifier) obj;
        if (this.mViewWidth != key.mViewWidth || this.mViewHeight != key.mViewHeight || this.mBitmapHeight != key.mBitmapHeight || this.mBitmapWidth != key.mBitmapWidth || !this.mViewId.equals(key.mViewId)) {
            return false;
        }
        for (int i = 0; i < this.mBitmapSamplePixel.length; i++) {
            if (this.mBitmapSamplePixel[i] != key.mBitmapSamplePixel[i]) {
                return false;
            }
        }
        return true;
    }

    public String getViewId() {
        return this.mViewId;
    }

    public boolean isValid() {
        return this.mIsValid;
    }

    public int hashCode() {
        int code = this.mBitmapHeight ^ this.mBitmapWidth;
        try {
            code ^= Integer.parseInt(this.mViewId, 16);
        } catch (NumberFormatException e) {
            DebugConfig.printImages("BitmapIdentifier hashCode error : " + e.getMessage());
        }
        for (int p : this.mBitmapSamplePixel) {
            code ^= p;
        }
        return code;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("width = " + this.mBitmapWidth + " height = " + this.mBitmapHeight + " isValid = " + this.mIsValid + " viewId = " + this.mViewId);
        builder.append(" [");
        for (int pixel : this.mBitmapSamplePixel) {
            builder.append(" " + pixel + " ");
        }
        builder.append(NavigationBarInflaterView.SIZE_MOD_END);
        return builder.toString();
    }
}
