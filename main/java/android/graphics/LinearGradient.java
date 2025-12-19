package android.graphics;

import android.graphics.ColorSpace;
import android.graphics.Shader;
import vivo.app.nightmode.NightModeController;
import vivo.app.nightmode.NightModeUtils;

/* loaded from: classes.dex */
public class LinearGradient extends Shader {
    private int mColor0;
    private int mColor1;
    private final long[] mColorLongs;
    private int[] mColors;
    private float[] mPositions;
    private Shader.TileMode mTileMode;
    private float mX0;
    private float mX1;
    private float mY0;
    private float mY1;

    private native long nativeCreate(long j, float f, float f2, float f3, float f4, long[] jArr, float[] fArr, int i, long j2);

    public LinearGradient(float x0, float y0, float x1, float y1, int[] colors, float[] positions, Shader.TileMode tile) {
        this(x0, y0, x1, y1, convertColors(colors), positions, tile, ColorSpace.get(ColorSpace.Named.SRGB));
    }

    public LinearGradient(float x0, float y0, float x1, float y1, long[] colors, float[] positions, Shader.TileMode tile) {
        this(x0, y0, x1, y1, (long[]) colors.clone(), positions, tile, detectColorSpace(colors));
    }

    private LinearGradient(float x0, float y0, float x1, float y1, long[] colors, float[] positions, Shader.TileMode tile, ColorSpace colorSpace) {
        super(colorSpace);
        if (positions != null && colors.length != positions.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        }
        this.mX0 = x0;
        this.mY0 = y0;
        this.mX1 = x1;
        this.mY1 = y1;
        this.mColors = colorLongToArgb(colors);
        this.mColorLongs = colors;
        this.mPositions = positions != null ? (float[]) positions.clone() : null;
        this.mTileMode = tile;
    }

    public LinearGradient(float x0, float y0, float x1, float y1, int color0, int color1, Shader.TileMode tile) {
        this(x0, y0, x1, y1, Color.pack(color0), Color.pack(color1), tile);
    }

    public LinearGradient(float x0, float y0, float x1, float y1, long color0, long color1, Shader.TileMode tile) {
        this(x0, y0, x1, y1, new long[]{color0, color1}, (float[]) null, tile);
    }

    @Override // android.graphics.Shader
    protected long createNativeInstance(long nativeMatrix, boolean filterFromPaint) {
        return nativeCreate(nativeMatrix, this.mX0, this.mY0, this.mX1, this.mY1, this.mColorLongs, this.mPositions, this.mTileMode.nativeInt, colorSpace().getNativeInstance());
    }

    @Override // android.graphics.Shader
    protected Shader copy() {
        LinearGradient copy = new LinearGradient(this.mX0, this.mY0, this.mX1, this.mY1, (int[]) this.mColors.clone(), this.mPositions != null ? (float[]) this.mPositions.clone() : null, this.mTileMode);
        copyLocalMatrix(copy);
        return copy;
    }

    @Override // android.graphics.Shader
    public Shader copyShader(boolean isText) {
        if (NightModeUtils.haveSaturation(this.mColors)) {
            return this;
        }
        float x0 = this.mX0;
        float y0 = this.mY0;
        float x1 = this.mX1;
        float y1 = this.mY1;
        int[] colors = NightModeController.getInstance().preDrawColors(isText, this.mColors);
        float[] arrays = this.mPositions != null ? (float[]) this.mPositions.clone() : null;
        LinearGradient copy = new LinearGradient(x0, y0, x1, y1, colors, arrays, this.mTileMode);
        return copy;
    }
}
