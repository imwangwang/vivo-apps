package vivo.app.adaptiveui.strategy;

import vivo.app.adaptiveui.strategy.image.action.BitmapIdentifier;

/* loaded from: classes5.dex */
public class ImageFlag extends ViewFlag {
    public static final byte FLAG_BLUR_FORBIDDEN = 3;
    public static final byte FLAG_BLUR_HEIGHT_SAMPLE_SIZE = 2;
    public static final byte FLAG_BLUR_NONE_SAMPLE_SIZE = 1;
    public static final byte FLAG_BLUR_NONE_SAMPLE_SIZE_OFFSET_Y = 5;
    public static final byte FLAG_BLUR_NONE_SAMPLE_WIDTH = 4;
    private CanvasProperty mCanvasProperty = null;

    private static class CanvasProperty {
        private BitmapIdentifier bitmapIdentifier;
        private byte blurFlag;

        private CanvasProperty() {
            this.bitmapIdentifier = null;
            this.blurFlag = (byte) 0;
        }
    }

    public void setBitmapIdentifier(BitmapIdentifier identifier) {
        ensureCanvasProperty();
        this.mCanvasProperty.bitmapIdentifier = identifier;
    }

    public BitmapIdentifier getBitmapIdentifier() {
        ensureCanvasProperty();
        return this.mCanvasProperty.bitmapIdentifier;
    }

    public byte getBlurFlag() {
        ensureCanvasProperty();
        return this.mCanvasProperty.blurFlag;
    }

    public void setBlurFlag(byte flag) {
        ensureCanvasProperty();
        this.mCanvasProperty.blurFlag = flag;
    }

    private void ensureCanvasProperty() {
        if (this.mCanvasProperty == null) {
            this.mCanvasProperty = new CanvasProperty();
        }
    }
}
