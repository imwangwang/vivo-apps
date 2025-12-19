package com.vivo.content;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes5.dex */
public class NinePatchUtil {
    private static final int NO_COLOR = 1;
    private static final String TAG = "NinePatchUtil";

    private NinePatchUtil() {
    }

    public static Drawable decodeDrawableFromAsset(Context context, String assetPath) throws Exception {
        Bitmap bm = decodeFromAsset(context, assetPath);
        if (bm.getNinePatchChunk() == null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bm);
            return bitmapDrawable;
        }
        Rect padding = new Rect();
        readPaddingFromChunk(bm.getNinePatchChunk(), padding);
        NinePatchDrawable d = new NinePatchDrawable(context.getResources(), bm, bm.getNinePatchChunk(), padding, null);
        return d;
    }

    public static Bitmap decodeFromStream(InputStream in) throws Exception {
        Bitmap srcBm = BitmapFactory.decodeStream(in);
        byte[] chunk = readChunk(srcBm);
        boolean isNinePatchChunk = NinePatch.isNinePatchChunk(chunk);
        if (isNinePatchChunk) {
            Bitmap tgtBm = Bitmap.createBitmap(srcBm, 1, 1, srcBm.getWidth() - 2, srcBm.getHeight() - 2);
            srcBm.recycle();
            Field f = tgtBm.getClass().getDeclaredField("mNinePatchChunk");
            f.setAccessible(true);
            f.set(tgtBm, chunk);
            return tgtBm;
        }
        return srcBm;
    }

    public static Drawable decodeDrawableFromStream(InputStream in, Resources res, int id, String file) throws Exception {
        Bitmap srcBm;
        if (!file.endsWith(".9.png") || isNotNinePatchDrawable(res, id, file) || (srcBm = BitmapFactory.decodeStream(in)) == null) {
            return null;
        }
        byte[] chunk = readChunk(srcBm);
        boolean isNinePatchChunk = NinePatch.isNinePatchChunk(chunk);
        if (!isNinePatchChunk || !file.endsWith(".9.png")) {
            return null;
        }
        Bitmap tgtBm = Bitmap.createBitmap(srcBm, 1, 1, srcBm.getWidth() - 2, srcBm.getHeight() - 2);
        srcBm.recycle();
        Field f = tgtBm.getClass().getDeclaredField("mNinePatchChunk");
        f.setAccessible(true);
        f.set(tgtBm, chunk);
        Rect padding = new Rect();
        readPaddingFromChunk(chunk, padding);
        NinePatchDrawable d = new NinePatchDrawable(res, tgtBm, chunk, NinePatchChunk.deserialize(chunk).mPaddings, null);
        return d;
    }

    public static Bitmap decodeBitmap(Bitmap srcBm) throws Exception {
        byte[] chunk = readChunk(srcBm);
        boolean isNinePatchChunk = NinePatch.isNinePatchChunk(chunk);
        if (isNinePatchChunk) {
            Bitmap tgtBm = Bitmap.createBitmap(srcBm, 1, 1, srcBm.getWidth() - 2, srcBm.getHeight() - 2);
            srcBm.recycle();
            Field f = tgtBm.getClass().getDeclaredField("mNinePatchChunk");
            f.setAccessible(true);
            f.set(tgtBm, chunk);
            return tgtBm;
        }
        return srcBm;
    }

    public static Bitmap decodeFromFile(String path) throws Exception {
        InputStream in = new FileInputStream(path);
        Bitmap bm = decodeFromStream(in);
        in.close();
        return bm;
    }

    public static Bitmap decodeFromAsset(Context context, String ninePatchPngPath) throws Exception {
        InputStream is = context.getAssets().open(ninePatchPngPath);
        Bitmap bm = decodeFromStream(is);
        is.close();
        return bm;
    }

    public static void readPaddingFromChunk(byte[] chunk, Rect paddingRect) {
        paddingRect.left = getInt(chunk, 12);
        paddingRect.right = getInt(chunk, 16);
        paddingRect.top = getInt(chunk, 20);
        paddingRect.bottom = getInt(chunk, 24);
    }

    public static byte[] readChunk(Bitmap yuantuBmp) throws IOException {
        int BM_W = yuantuBmp.getWidth();
        int BM_H = yuantuBmp.getHeight();
        int xPointCount = 0;
        int yPointCount = 0;
        ByteArrayOutputStream ooo = new ByteArrayOutputStream();
        int i = 0;
        while (true) {
            if (i >= 32) {
                break;
            }
            ooo.write(0);
            i++;
        }
        int i2 = BM_W - 2;
        int[] pixelsTop = new int[i2];
        yuantuBmp.getPixels(pixelsTop, 0, BM_W, 1, 0, BM_W - 2, 1);
        boolean topFirstPixelIsBlack = pixelsTop[0] == -16777216;
        boolean topLastPixelIsBlack = pixelsTop[pixelsTop.length - 1] == -16777216;
        int tmpLastColor = 0;
        int len = pixelsTop.length;
        for (int i3 = 0; i3 < len; i3++) {
            if (tmpLastColor != pixelsTop[i3]) {
                xPointCount++;
                writeInt(ooo, i3);
                tmpLastColor = pixelsTop[i3];
            }
        }
        if (topLastPixelIsBlack) {
            xPointCount++;
            writeInt(ooo, pixelsTop.length);
        }
        int xBlockCount = xPointCount + 1;
        if (topFirstPixelIsBlack) {
            xBlockCount--;
        }
        if (topLastPixelIsBlack) {
            xBlockCount--;
        }
        int[] pixelsLeft = new int[BM_H - 2];
        yuantuBmp.getPixels(pixelsLeft, 0, 1, 0, 1, 1, BM_H - 2);
        boolean firstPixelIsBlack = pixelsLeft[0] == -16777216;
        boolean lastPixelIsBlack = pixelsLeft[pixelsLeft.length - 1] == -16777216;
        int tmpLastColor2 = 0;
        int len2 = pixelsLeft.length;
        for (int i4 = 0; i4 < len2; i4++) {
            if (tmpLastColor2 != pixelsLeft[i4]) {
                yPointCount++;
                writeInt(ooo, i4);
                tmpLastColor2 = pixelsLeft[i4];
            }
        }
        if (lastPixelIsBlack) {
            yPointCount++;
            writeInt(ooo, pixelsLeft.length);
        }
        int yBlockCount = yPointCount + 1;
        if (firstPixelIsBlack) {
            yBlockCount--;
        }
        if (lastPixelIsBlack) {
            yBlockCount--;
        }
        for (int i5 = 0; i5 < xBlockCount * yBlockCount; i5++) {
            writeInt(ooo, 1);
        }
        ByteBuffer buf = ByteBuffer.wrap(ooo.toByteArray()).order(ByteOrder.nativeOrder());
        buf.put((byte) 1);
        buf.put((byte) xPointCount);
        buf.put((byte) yPointCount);
        buf.putInt(xBlockCount * yBlockCount);
        byte[] data = buf.array();
        dealPaddingInfo(yuantuBmp, data);
        return data;
    }

    private static void dealPaddingInfo(Bitmap bm, byte[] data) {
        int[] bottomPixels = new int[bm.getWidth() - 2];
        bm.getPixels(bottomPixels, 0, bottomPixels.length, 1, bm.getHeight() - 1, bottomPixels.length, 1);
        int i = 0;
        while (true) {
            if (i >= bottomPixels.length) {
                break;
            }
            if (-16777216 != bottomPixels[i]) {
                i++;
            } else {
                writeInt(data, 12, i);
                break;
            }
        }
        int i2 = bottomPixels.length;
        int i3 = i2 - 1;
        int j = 0;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (-16777216 != bottomPixels[i3]) {
                i3--;
                j++;
            } else {
                writeInt(data, 16, j);
                break;
            }
        }
        int[] rightPixels = new int[bm.getHeight() - 2];
        bm.getPixels(rightPixels, 0, 1, bm.getWidth() - 1, 1, 1, rightPixels.length);
        int i4 = 0;
        while (true) {
            if (i4 >= rightPixels.length) {
                break;
            }
            if (-16777216 != rightPixels[i4]) {
                i4++;
            } else {
                writeInt(data, 20, i4);
                break;
            }
        }
        int i5 = rightPixels.length;
        int i6 = i5 - 1;
        int j2 = 0;
        while (i6 >= 0) {
            if (-16777216 != rightPixels[i6]) {
                i6--;
                j2++;
            } else {
                writeInt(data, 24, j2);
                return;
            }
        }
    }

    private static void writeInt(OutputStream out, int v) throws IOException {
        out.write((v >> 0) & 255);
        out.write((v >> 8) & 255);
        out.write((v >> 16) & 255);
        out.write((v >> 24) & 255);
    }

    private static void writeInt(byte[] b, int offset, int v) {
        b[offset + 0] = (byte) (v >> 0);
        b[offset + 1] = (byte) (v >> 8);
        b[offset + 2] = (byte) (v >> 16);
        b[offset + 3] = (byte) (v >> 24);
    }

    private static int getInt(byte[] bs, int from) {
        int b1 = bs[from + 0];
        int b2 = bs[from + 1];
        int b3 = bs[from + 2];
        int b4 = bs[from + 3];
        int i = (b2 << 8) | b1 | (b3 << 16) | (b4 << 24);
        return i;
    }

    public static void printChunkInfo(Bitmap bm) {
        byte[] chunk = bm.getNinePatchChunk();
        if (chunk == null) {
            System.out.println("can't find chunk info from this bitmap(" + bm + NavigationBarInflaterView.KEY_CODE_END);
            return;
        }
        int xLen = chunk[1];
        int yLen = chunk[2];
        int cLen = chunk[3];
        StringBuilder sb = new StringBuilder();
        int peddingLeft = getInt(chunk, 12);
        int paddingRight = getInt(chunk, 16);
        int paddingTop = getInt(chunk, 20);
        int paddingBottom = getInt(chunk, 24);
        sb.append("peddingLeft=" + peddingLeft);
        sb.append("\r\n");
        sb.append("paddingRight=" + paddingRight);
        sb.append("\r\n");
        sb.append("paddingTop=" + paddingTop);
        sb.append("\r\n");
        sb.append("paddingBottom=" + paddingBottom);
        sb.append("\r\n");
        sb.append("x info=");
        for (int i = 0; i < xLen; i++) {
            int vv = getInt(chunk, (i * 4) + 32);
            sb.append("," + vv);
        }
        sb.append("\r\n");
        sb.append("y info=");
        for (int i2 = 0; i2 < yLen; i2++) {
            int vv2 = getInt(chunk, (xLen * 4) + 32 + (i2 * 4));
            sb.append("," + vv2);
        }
        sb.append("\r\n");
        sb.append("color info=");
        for (int i3 = 0; i3 < cLen; i3++) {
            int vv3 = getInt(chunk, (xLen * 4) + (yLen * 4) + 32 + (i3 * 4));
            sb.append("," + vv3);
        }
        System.err.println("" + ((Object) sb));
    }

    private static boolean isNotNinePatchDrawable(Resources res, int id, String file) throws Resources.NotFoundException {
        String packageName = res.getResourcePackageName(id);
        if (packageName.equals("com.android.settings") && file.endsWith("header_category_background.9.png")) {
            return true;
        }
        return false;
    }

    static class NinePatchChunk {
        public static final int NO_COLOR = 1;
        public static final int TRANSPARENT_COLOR = 0;
        public int[] mColor;
        public int[] mDivX;
        public int[] mDivY;
        public final Rect mPaddings = new Rect();

        NinePatchChunk() {
        }

        private static void readIntArray(int[] data, ByteBuffer buffer) {
            int n = data.length;
            for (int i = 0; i < n; i++) {
                data[i] = buffer.getInt();
            }
        }

        private static void checkDivCount(int length) {
            if (length == 0 || (length & 1) != 0) {
                throw new RuntimeException("invalid nine-patch: " + length);
            }
        }

        public static NinePatchChunk deserialize(byte[] data) {
            ByteBuffer byteBuffer = ByteBuffer.wrap(data).order(ByteOrder.nativeOrder());
            if (byteBuffer.get() == 0) {
                return null;
            }
            NinePatchChunk chunk = new NinePatchChunk();
            chunk.mDivX = new int[byteBuffer.get()];
            chunk.mDivY = new int[byteBuffer.get()];
            chunk.mColor = new int[byteBuffer.getInt()];
            byteBuffer.get();
            byteBuffer.getInt();
            chunk.mPaddings.left = byteBuffer.getInt();
            chunk.mPaddings.right = byteBuffer.getInt();
            chunk.mPaddings.top = byteBuffer.getInt();
            chunk.mPaddings.bottom = byteBuffer.getInt();
            byteBuffer.getInt();
            readIntArray(chunk.mDivX, byteBuffer);
            readIntArray(chunk.mDivY, byteBuffer);
            readIntArray(chunk.mColor, byteBuffer);
            return chunk;
        }
    }
}
