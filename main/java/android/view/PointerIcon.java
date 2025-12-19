package android.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.VectorDrawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.FtDeviceInfo;
import android.util.Log;
import android.util.SparseArray;
import android.view.flags.Flags;
import com.android.internal.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes4.dex */
public final class PointerIcon implements Parcelable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CURSOR_EFFECT_1 = 1;
    public static final int CURSOR_EFFECT_2 = 2;
    public static final int CURSOR_EFFECT_3 = 3;
    public static final int CURSOR_EFFECT_4 = 4;
    public static final float DEFAULT_POINTER_SCALE = 1.0f;
    public static final float LARGE_POINTER_SCALE = 2.5f;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BEGIN = 0;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BLACK = 0;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BLUE = 4;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_END = 4;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_GREEN = 1;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_PINK = 3;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_YELLOW = 2;
    private static final String TAG = "PointerIcon";
    public static final int TYPE_ALIAS = 1010;
    public static final int TYPE_ALL_SCROLL = 1013;
    public static final int TYPE_ARROW = 1000;
    public static final int TYPE_ARROW_CLICK = 1023;
    public static final int TYPE_CELL = 1006;
    public static final int TYPE_CONTEXT_MENU = 1001;
    public static final int TYPE_COPY = 1011;
    public static final int TYPE_CROSSHAIR = 1007;
    public static final int TYPE_CUSTOM = -1;
    public static final int TYPE_DEFAULT = 1000;
    public static final int TYPE_GRAB = 1020;
    public static final int TYPE_GRABBING = 1021;
    public static final int TYPE_HAND = 1002;
    public static final int TYPE_HANDWRITING = 1022;
    public static final int TYPE_HELP = 1003;
    public static final int TYPE_HORIZONTAL_DOUBLE_ARROW = 1014;
    public static final int TYPE_NOT_SPECIFIED = 1;
    public static final int TYPE_NO_DROP = 1012;
    public static final int TYPE_NULL = 0;
    private static final int TYPE_OEM_FIRST = 10000;
    public static final int TYPE_SPOT_ANCHOR = 2002;
    public static final int TYPE_SPOT_HOVER = 2000;
    public static final int TYPE_SPOT_TOUCH = 2001;
    public static final int TYPE_TEXT = 1008;
    public static final int TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW = 1017;
    public static final int TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW = 1016;
    public static final int TYPE_VERTICAL_DOUBLE_ARROW = 1015;
    public static final int TYPE_VERTICAL_TEXT = 1009;
    public static final int TYPE_WAIT = 1004;
    public static final int TYPE_ZOOM_IN = 1018;
    public static final int TYPE_ZOOM_OUT = 1019;
    private Bitmap mBitmap;
    private Bitmap[] mBitmapFrames;
    private boolean mCircularIcon = false;
    private boolean mDrawNativeDropShadow;
    private int mDurationPerFrame;
    private float mHotSpotX;
    private float mHotSpotY;
    private final int mType;
    public static boolean HAD_EXCEPTION_IN_LOAD_ICON = false;
    private static int sCursorEffectId = 1;
    private static final SparseArray<PointerIcon> SYSTEM_ICONS = new SparseArray<>();
    public static final Parcelable.Creator<PointerIcon> CREATOR = new Parcelable.Creator<PointerIcon>() { // from class: android.view.PointerIcon.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public PointerIcon createFromParcel(Parcel in) {
            int type = in.readInt();
            if (type != -1) {
                return PointerIcon.getSystemIcon(type);
            }
            PointerIcon icon = PointerIcon.create(Bitmap.CREATOR.createFromParcel(in), in.readFloat(), in.readFloat());
            icon.mDrawNativeDropShadow = in.readBoolean();
            return icon;
        }

        @Override // android.os.Parcelable.Creator
        public PointerIcon[] newArray(int size) {
            return new PointerIcon[size];
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    public @interface PointerIconVectorStyleFill {
    }

    private PointerIcon(int type) {
        this.mType = type;
    }

    public static PointerIcon getSystemIcon(Context context, int type) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        return getSystemIcon(type);
    }

    public static PointerIcon getSystemIcon(int type) {
        if (type == -1) {
            throw new IllegalArgumentException("cannot get system icon for TYPE_CUSTOM");
        }
        PointerIcon icon = SYSTEM_ICONS.get(type);
        if (icon == null) {
            PointerIcon icon2 = new PointerIcon(type);
            SYSTEM_ICONS.put(type, icon2);
            return icon2;
        }
        return icon;
    }

    public static PointerIcon getLoadedSystemIcon(Context context, int type, boolean useLargeIcons, float pointerScale) throws Resources.NotFoundException {
        int defStyle;
        if (type == 1) {
            throw new IllegalStateException("Cannot load icon for type TYPE_NOT_SPECIFIED");
        }
        if (type == -1) {
            throw new IllegalArgumentException("Custom icons must be loaded when they're created");
        }
        int typeIndex = getSystemIconTypeIndex(type);
        if (typeIndex < 0) {
            typeIndex = getSystemIconTypeIndex(1000);
        }
        if (Flags.enableVectorCursorA11ySettings()) {
            defStyle = R.style.VectorPointer;
        } else if (useLargeIcons) {
            defStyle = R.style.LargePointer;
        } else if (Flags.enableVectorCursors()) {
            defStyle = R.style.VectorPointer;
        } else {
            defStyle = R.style.Pointer;
        }
        TypedArray a = context.obtainStyledAttributes(null, R.styleable.Pointer, 0, defStyle);
        int resourceId = a.getResourceId(typeIndex, -1);
        a.recycle();
        if ("tablet".equals(FtDeviceInfo.getDeviceType())) {
            if (type == 1000 && getArrowResourceId(sCursorEffectId, useLargeIcons) != 0) {
                resourceId = getArrowResourceId(sCursorEffectId, useLargeIcons);
            }
            if (type == 1023 && getArrowClickResourceId(sCursorEffectId) != 0) {
                resourceId = getArrowClickResourceId(sCursorEffectId);
            }
        }
        if (resourceId == -1) {
            Log.w(TAG, "Missing theme resources for pointer icon type " + type);
            if (type == 1000) {
                return getSystemIcon(0);
            }
            return getLoadedSystemIcon(context, 1000, useLargeIcons, pointerScale);
        }
        PointerIcon icon = new PointerIcon(type);
        icon.loadResource(context.getResources(), resourceId, context.getTheme(), pointerScale);
        return icon;
    }

    private boolean isLoaded() {
        return this.mBitmap != null && this.mHotSpotX >= 0.0f && this.mHotSpotX < ((float) this.mBitmap.getWidth()) && this.mHotSpotY >= 0.0f && this.mHotSpotY < ((float) this.mBitmap.getHeight());
    }

    public static PointerIcon create(Bitmap bitmap, float hotSpotX, float hotSpotY) {
        if (bitmap == null) {
            throw new IllegalArgumentException("bitmap must not be null");
        }
        validateHotSpot(bitmap, hotSpotX, hotSpotY, false);
        PointerIcon icon = new PointerIcon(-1);
        icon.mBitmap = bitmap;
        icon.mHotSpotX = hotSpotX;
        icon.mHotSpotY = hotSpotY;
        return icon;
    }

    public static PointerIcon load(Resources resources, int resourceId) throws Resources.NotFoundException {
        if (resources == null) {
            throw new IllegalArgumentException("resources must not be null");
        }
        PointerIcon icon = new PointerIcon(-1);
        icon.loadResource(resources, resourceId, null, 1.0f);
        return icon;
    }

    public int getType() {
        return this.mType;
    }

    /* renamed from: android.view.PointerIcon$1 */
    class AnonymousClass1 implements Parcelable.Creator<PointerIcon> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public PointerIcon createFromParcel(Parcel in) {
            int type = in.readInt();
            if (type != -1) {
                return PointerIcon.getSystemIcon(type);
            }
            PointerIcon icon = PointerIcon.create(Bitmap.CREATOR.createFromParcel(in), in.readFloat(), in.readFloat());
            icon.mDrawNativeDropShadow = in.readBoolean();
            return icon;
        }

        @Override // android.os.Parcelable.Creator
        public PointerIcon[] newArray(int size) {
            return new PointerIcon[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mType);
        if (this.mType != -1) {
            return;
        }
        if (!isLoaded()) {
            throw new IllegalStateException("Custom icon should be loaded upon creation");
        }
        this.mBitmap.writeToParcel(out, flags);
        out.writeFloat(this.mHotSpotX);
        out.writeFloat(this.mHotSpotY);
        out.writeBoolean(this.mDrawNativeDropShadow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof PointerIcon)) {
            return false;
        }
        PointerIcon otherIcon = (PointerIcon) other;
        if (this.mType == otherIcon.mType && this.mBitmap == otherIcon.mBitmap && this.mHotSpotX == otherIcon.mHotSpotX && this.mHotSpotY == otherIcon.mHotSpotY) {
            return true;
        }
        return false;
    }

    private Bitmap getBitmapFromDrawable(BitmapDrawable bitmapDrawable) {
        Bitmap bitmap = bitmapDrawable.getBitmap();
        int scaledWidth = bitmapDrawable.getIntrinsicWidth();
        int scaledHeight = bitmapDrawable.getIntrinsicHeight();
        if (scaledWidth == bitmap.getWidth() && scaledHeight == bitmap.getHeight()) {
            return bitmap;
        }
        Rect src = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF dst = new RectF(0.0f, 0.0f, scaledWidth, scaledHeight);
        Bitmap scaled = Bitmap.createBitmap(scaledWidth, scaledHeight, bitmap.getConfig());
        Canvas canvas = new Canvas(scaled);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, src, dst, paint);
        return scaled;
    }

    private BitmapDrawable getBitmapDrawableFromVectorDrawable(Resources resources, VectorDrawable vectorDrawable, float pointerScale) {
        Bitmap bitmap = Bitmap.createBitmap(resources.getDisplayMetrics(), (int) (vectorDrawable.getIntrinsicWidth() * pointerScale), (int) (vectorDrawable.getIntrinsicHeight() * pointerScale), Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return new BitmapDrawable(resources, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0146 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void loadResource(android.content.res.Resources r22, int r23, android.content.res.Resources.Theme r24, float r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 875
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.PointerIcon.loadResource(android.content.res.Resources, int, android.content.res.Resources$Theme, float):void");
    }

    public String toString() {
        return "PointerIcon{type=" + typeToString(this.mType) + ", hotspotX=" + this.mHotSpotX + ", hotspotY=" + this.mHotSpotY + "}";
    }

    private static void validateHotSpot(Bitmap bitmap, float hotSpotX, float hotSpotY, boolean isScaled) {
        if (hotSpotX < 0.0f || (!isScaled ? hotSpotX >= bitmap.getWidth() : ((int) hotSpotX) > bitmap.getWidth())) {
            throw new IllegalArgumentException("x hotspot lies outside of the bitmap area");
        }
        if (hotSpotY >= 0.0f) {
            if (isScaled) {
                if (((int) hotSpotY) <= bitmap.getHeight()) {
                    return;
                }
            } else if (hotSpotY < bitmap.getHeight()) {
                return;
            }
        }
        throw new IllegalArgumentException("y hotspot lies outside of the bitmap area");
    }

    private static int getSystemIconTypeIndex(int type) {
        switch (type) {
            case 1000:
                return 2;
            case 1001:
                return 4;
            case 1002:
                return 9;
            case 1003:
                return 11;
            case 1004:
                return 22;
            case 1006:
                return 3;
            case 1007:
                return 6;
            case 1008:
                return 17;
            case 1009:
                return 21;
            case 1010:
                return 0;
            case 1011:
                return 5;
            case 1012:
                return 13;
            case 1013:
                return 1;
            case 1014:
                return 12;
            case 1015:
                return 20;
            case 1016:
                return 19;
            case 1017:
                return 18;
            case 1018:
                return 23;
            case 1019:
                return 24;
            case 1020:
                return 7;
            case 1021:
                return 8;
            case 1022:
                return 10;
            case 2000:
                return 15;
            case 2001:
                return 16;
            case 2002:
                return 14;
            default:
                return -1;
        }
    }

    public static String typeToString(int type) {
        switch (type) {
            case -1:
                return "CUSTOM";
            case 0:
                return "NULL";
            case 1:
                return "NOT_SPECIFIED";
            case 1000:
                return "ARROW";
            case 1001:
                return "CONTEXT_MENU";
            case 1002:
                return "HAND";
            case 1003:
                return "HELP";
            case 1004:
                return "WAIT";
            case 1006:
                return "CELL";
            case 1007:
                return "CROSSHAIR";
            case 1008:
                return "TEXT";
            case 1009:
                return "VERTICAL_TEXT";
            case 1010:
                return "ALIAS";
            case 1011:
                return "COPY";
            case 1012:
                return "NO_DROP";
            case 1013:
                return "ALL_SCROLL";
            case 1014:
                return "HORIZONTAL_DOUBLE_ARROW";
            case 1015:
                return "VERTICAL_DOUBLE_ARROW";
            case 1016:
                return "TOP_RIGHT_DIAGONAL_DOUBLE_ARROW";
            case 1017:
                return "TOP_LEFT_DIAGONAL_DOUBLE_ARROW";
            case 1018:
                return "ZOOM_IN";
            case 1019:
                return "ZOOM_OUT";
            case 1020:
                return "GRAB";
            case 1021:
                return "GRABBING";
            case 1022:
                return "HANDWRITING";
            case 2000:
                return "SPOT_HOVER";
            case 2001:
                return "SPOT_TOUCH";
            case 2002:
                return "SPOT_ANCHOR";
            default:
                return Integer.toString(type);
        }
    }

    public static int vectorFillStyleToResource(int fillStyle) {
        switch (fillStyle) {
            case 0:
            default:
                return R.style.PointerIconVectorStyleFillBlack;
            case 1:
                return R.style.PointerIconVectorStyleFillGreen;
            case 2:
                return R.style.PointerIconVectorStyleFillYellow;
            case 3:
                return R.style.PointerIconVectorStyleFillPink;
            case 4:
                return R.style.PointerIconVectorStyleFillBlue;
        }
    }

    public void setDrawNativeDropShadow(boolean drawNativeDropShadow) {
        this.mDrawNativeDropShadow = drawNativeDropShadow;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    private static int getArrowResourceId(int effectId, boolean useLargeIcons) {
        if (useLargeIcons) {
            switch (effectId) {
                case 1:
                    return 50464107;
                case 2:
                    return 50464108;
                case 3:
                    return 50464109;
                case 4:
                    return 50464110;
                default:
                    return 0;
            }
        }
        switch (effectId) {
            case 1:
                return 50464111;
            case 2:
                return 50464112;
            case 3:
                return 50464113;
            case 4:
                return 50464114;
            default:
                return 0;
        }
    }

    private static int getArrowClickResourceId(int effectId) {
        switch (effectId) {
            case 1:
                return 50464099;
            case 2:
                return 50464100;
            case 3:
                return 50464101;
            case 4:
                return 50464102;
            default:
                return 0;
        }
    }

    private static int getClickAnimationResourceId(int effectId) {
        switch (effectId) {
            case 1:
                return 50464123;
            case 2:
                return 50464124;
            case 3:
                return 50464125;
            case 4:
                return 50464126;
            default:
                return 0;
        }
    }

    public static void changeCursorEffectId(int cursorEffectId) {
        sCursorEffectId = cursorEffectId;
    }

    public static int getCursorEffectId() {
        return sCursorEffectId;
    }

    private Bitmap placeBitmapInTargetSize(Bitmap bitmap, int dstW, int dstH, boolean isCircularIcon) {
        float bitmapPositionX;
        float bitmapPositionY;
        if (bitmap.getWidth() == dstW && bitmap.getHeight() == dstH) {
            return bitmap;
        }
        if (bitmap.getWidth() > dstW || bitmap.getHeight() > dstH) {
            Log.w(TAG, "resizeBimap failed " + bitmap.getWidth() + "x" + bitmap.getHeight() + " dst:" + dstW + "x" + dstH);
            return bitmap;
        }
        if (isCircularIcon) {
            bitmapPositionX = (dstW / 2) - (bitmap.getWidth() / 2);
            bitmapPositionY = (dstH / 2) - (bitmap.getHeight() / 2);
        } else {
            bitmapPositionX = 0.0f;
            bitmapPositionY = 0.0f;
        }
        Bitmap resizedBitmap = Bitmap.createBitmap(dstW, dstH, bitmap.getConfig());
        Canvas canvas = new Canvas(resizedBitmap);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, bitmapPositionX, bitmapPositionY, paint);
        return resizedBitmap;
    }

    public String getDebugString() {
        return "PointerIcon(mType:" + typeToString(this.mType) + " mBitmap:" + (this.mBitmap == null ? "null" : "not null") + " mHotSpotX:" + this.mHotSpotX + " mHotSpotY:" + this.mHotSpotY + NavigationBarInflaterView.KEY_CODE_END;
    }
}
