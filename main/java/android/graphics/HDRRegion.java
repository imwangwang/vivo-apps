package android.graphics;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: classes.dex */
public final class HDRRegion implements Parcelable {
    public static final Parcelable.Creator<HDRRegion> CREATOR = new Parcelable.Creator<HDRRegion>() { // from class: android.graphics.HDRRegion.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public HDRRegion createFromParcel(Parcel in) {
            return new HDRRegion(in);
        }

        @Override // android.os.Parcelable.Creator
        public HDRRegion[] newArray(int size) {
            return new HDRRegion[size];
        }
    };
    private final boolean mCompatible;
    private final RectF mCrop;
    private final Gainmap mGainmap;
    private final Params mParams;
    private final Poly mPoly;

    /* synthetic */ HDRRegion(Parcel parcel, HDRRegionIA hDRRegionIA) {
        this(parcel);
    }

    public static final class Params {
        public static final Params DEFAULT = new Builder().create();
        private final int mData;

        @Retention(RetentionPolicy.SOURCE)
        private @interface Mask {
            public static final int DstOut = 1;
            public static final int Face = 1;
            public static final int Hdr10 = 1;
            public static final int Lux = 65535;
            public static final int Rotation = 3;
            public static final int Scene = 15;
            public static final int State = 3;
        }

        @Retention(RetentionPolicy.SOURCE)
        private @interface Rotation {
            public static final int Rotation0 = 0;
            public static final int Rotation180 = 2;
            public static final int Rotation270 = 3;
            public static final int Rotation90 = 1;
        }

        @Retention(RetentionPolicy.SOURCE)
        private @interface Scene {
            public static final int CameraToXdr = 4;
            public static final int Default = 0;
            public static final int ImageSlideToSdr = 3;
            public static final int ImageSlideToXdr = 2;
            public static final int ThumbnailToXdr = 1;
        }

        @Retention(RetentionPolicy.SOURCE)
        private @interface Shift {
            public static final int DstOut = 12;
            public static final int Face = 15;
            public static final int Hdr10 = 9;
            public static final int Lux = 16;
            public static final int Rotation = 10;
            public static final int Scene = 5;
            public static final int State = 13;
        }

        @Retention(RetentionPolicy.SOURCE)
        private @interface State {
            public static final int Cache = 1;
            public static final int Fake = 3;
            public static final int Once = 0;
            public static final int Remove = 2;
        }

        public Params(int data) {
            this.mData = data;
        }

        public int get() {
            return this.mData;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Params params = (Params) o;
            if (this.mData == params.mData) {
                return true;
            }
            return false;
        }

        public String toString() {
            return String.format("Params[lux:%d, face:%d, state:%d, dstOut:%d, rotation:%d, hdr10:%d, scene:%d]", Integer.valueOf((this.mData >> 16) & 65535), Integer.valueOf((this.mData >> 15) & 1), Integer.valueOf((this.mData >> 13) & 3), Integer.valueOf((this.mData >> 12) & 1), Integer.valueOf((this.mData >> 10) & 3), Integer.valueOf((this.mData >> 9) & 1), Integer.valueOf((this.mData >> 5) & 15));
        }

        public static final class Builder {
            private int lux = 300;
            private int face = 0;
            private int state = 0;
            private int dstOut = 0;
            private int rotation = 0;
            private int hdr10 = 0;
            private int scene = 0;

            public Builder setLux(int lux) {
                this.lux = (65535 & lux) << 16;
                return this;
            }

            public Builder setFace(boolean z) {
                this.face = ((z ? 1 : 0) & 1) << 15;
                return this;
            }

            public Builder setState(int state) {
                this.state = (state & 3) << 13;
                return this;
            }

            public Builder setDstOut(boolean z) {
                this.dstOut = ((z ? 1 : 0) & 1) << 12;
                return this;
            }

            public Builder setRotation(int rotation) {
                this.rotation = (rotation & 3) << 10;
                return this;
            }

            public Builder setHdr10(boolean z) {
                this.hdr10 = ((z ? 1 : 0) & 1) << 9;
                return this;
            }

            public Builder setScene(int scene) {
                this.scene = (scene & 15) << 5;
                return this;
            }

            public Params create() {
                return new Params(this.lux | this.face | this.state | this.dstOut | this.rotation | this.hdr10 | this.scene);
            }
        }
    }

    public static final class Poly implements Parcelable {
        public static final Parcelable.Creator<Poly> CREATOR = new Parcelable.Creator<Poly>() { // from class: android.graphics.HDRRegion.Poly.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Poly createFromParcel(Parcel in) {
                return new Poly(in);
            }

            @Override // android.os.Parcelable.Creator
            public Poly[] newArray(int size) {
                return new Poly[size];
            }
        };
        public Point leftBottom;
        public Point leftTop;
        public Point rightBottom;
        public Point rightTop;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Index {
            public static final int LeftBottom = 1;
            public static final int LeftTop = 0;
            public static final int RightBottom = 2;
            public static final int RightTop = 3;
        }

        /* synthetic */ Poly(Parcel parcel, PolyIA polyIA) {
            this(parcel);
        }

        public Poly(int width, int height) {
            this(new Rect(0, 0, width, height));
        }

        public Poly() {
            this(0, 0);
        }

        public Poly(Point leftTop, Point leftBottom, Point rightBottom, Point rightTop) {
            this.leftTop = leftTop;
            this.leftBottom = leftBottom;
            this.rightBottom = rightBottom;
            this.rightTop = rightTop;
        }

        public Poly(Rect rect) {
            this(new Point(rect.left, rect.top), new Point(rect.left, rect.bottom), new Point(rect.right, rect.bottom), new Point(rect.right, rect.top));
        }

        public Poly(Poly rhs) {
            this.leftTop = rhs.leftTop;
            this.leftBottom = rhs.leftBottom;
            this.rightBottom = rhs.rightBottom;
            this.rightTop = rhs.rightTop;
        }

        public void set(int index, int x, int y) {
            if (index == 0) {
                this.leftTop = new Point(x, y);
                return;
            }
            if (index == 1) {
                this.leftBottom = new Point(x, y);
            } else if (index == 2) {
                this.rightBottom = new Point(x, y);
            } else if (index == 3) {
                this.rightTop = new Point(x, y);
            }
        }

        public Poly(Point[] points) {
            int len = Math.min(points.length, 4);
            for (int i = 0; i < len; i++) {
                set(i, points[i].x, points[i].y);
            }
        }

        private Poly(Parcel in) {
            this.leftTop = (Point) in.readTypedObject(Point.CREATOR);
            this.leftBottom = (Point) in.readTypedObject(Point.CREATOR);
            this.rightBottom = (Point) in.readTypedObject(Point.CREATOR);
            this.rightTop = (Point) in.readTypedObject(Point.CREATOR);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Poly poly = (Poly) o;
            if (this.leftTop.equals(poly.leftTop) && this.leftBottom.equals(poly.leftBottom) && this.rightBottom.equals(poly.rightBottom) && this.rightTop.equals(poly.rightTop)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int result = this.leftTop.hashCode();
            return (((((result * 31) + this.leftBottom.hashCode()) * 31) + this.rightBottom.hashCode()) * 31) + this.rightTop.hashCode();
        }

        public String toString() {
            return "Poly[leftTop:" + this.leftTop + ", leftBottom:" + this.leftBottom + ", rightBottom:" + this.rightBottom + ", rightTop:" + this.rightTop + NavigationBarInflaterView.SIZE_MOD_END;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeTypedObject(this.leftTop, 0);
            out.writeTypedObject(this.leftBottom, 0);
            out.writeTypedObject(this.rightBottom, 0);
            out.writeTypedObject(this.rightTop, 0);
        }

        /* renamed from: android.graphics.HDRRegion$Poly$1 */
        class AnonymousClass1 implements Parcelable.Creator<Poly> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public Poly createFromParcel(Parcel in) {
                return new Poly(in);
            }

            @Override // android.os.Parcelable.Creator
            public Poly[] newArray(int size) {
                return new Poly[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }
    }

    public HDRRegion(Poly poly, int params, Gainmap gainmap, RectF crop) {
        this.mPoly = poly;
        this.mParams = new Params(params);
        this.mGainmap = gainmap;
        this.mCrop = crop;
        this.mCompatible = false;
    }

    public HDRRegion(Point[] points, int params, Gainmap gainmap, RectF crop) {
        this(new Poly(points), params, gainmap, crop);
    }

    @Deprecated
    public HDRRegion(Point[] points, int params, Bitmap gainmapContents, RectF crop, float gainValue) {
        Gainmap gainmap = null;
        if (gainmapContents != null) {
            gainmap = new Gainmap(gainmapContents);
            gainmap.setRatioMax(gainValue + 1.0f, gainValue + 1.0f, gainValue + 1.0f);
            gainmap.setDisplayRatioForFullHdr(1.0f + gainValue);
        }
        this.mPoly = new Poly(points);
        this.mParams = new Params(params);
        this.mGainmap = gainmap;
        this.mCrop = crop;
        this.mCompatible = gainmap != null;
    }

    public HDRRegion(Point leftTop, Point rightTop, Point leftBottom, Point rightBottom, int params, Gainmap gainmap, RectF crop) {
        this(new Poly(leftTop, leftBottom, rightTop, rightBottom), params, gainmap, crop);
    }

    public HDRRegion(Point leftTop, Point rightTop, Point leftBottom, Point rightBottom, int params) {
        this(new Poly(leftTop, leftBottom, rightTop, rightBottom), params, (Gainmap) null, (RectF) null);
    }

    public HDRRegion(PointF leftTop, PointF rightTop, PointF leftBottom, PointF rightBottom, int params) {
        this(new RectF(leftTop.x, leftTop.y, rightBottom.x, rightBottom.y), params);
    }

    public HDRRegion(RectF rectF, int params, Gainmap gainmap, RectF crop) {
        this(new Poly(new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom)), params, gainmap, crop);
    }

    public HDRRegion(RectF rectF, int params) {
        this(rectF, params, (Gainmap) null, (RectF) null);
    }

    private HDRRegion(Parcel in) {
        this.mParams = new Params(in.readInt());
        this.mPoly = (Poly) in.readTypedObject(Poly.CREATOR);
        this.mGainmap = (Gainmap) in.readTypedObject(Gainmap.CREATOR);
        this.mCrop = (RectF) in.readTypedObject(RectF.CREATOR);
        this.mCompatible = in.readInt() > 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HDRRegion rhs = (HDRRegion) o;
        if (this.mCompatible != rhs.mCompatible || !Objects.equals(this.mParams, rhs.mParams) || !Objects.equals(this.mPoly, rhs.mPoly) || !Objects.equals(this.mGainmap, rhs.mGainmap)) {
            return false;
        }
        if ((this.mGainmap != null && rhs.mGainmap != null && !Objects.equals(this.mGainmap.getGainmapContents(), rhs.mGainmap.getGainmapContents())) || !Objects.equals(this.mCrop, rhs.mCrop)) {
            return false;
        }
        return super.equals(o);
    }

    public int hashCode() {
        int iHashCode = (this.mParams.get() * 31) + this.mPoly.hashCode();
        if (this.mGainmap != null) {
            int iHashCode2 = (iHashCode * 31) + this.mGainmap.hashCode();
            if (this.mGainmap.getGainmapContents() != null) {
                iHashCode2 = (iHashCode2 * 31) + this.mGainmap.getGainmapContents().hashCode();
            }
            return (((iHashCode2 * 31) + this.mCrop.hashCode()) * 31) + (this.mCompatible ? 1 : 0);
        }
        return iHashCode;
    }

    public String toString() {
        return String.format("{%s, %s, Gainmap[%s], Crop[%s], Compatible[%s]}", this.mPoly, this.mParams, this.mGainmap, this.mCrop, this.mCompatible ? "true" : "false");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mParams.get());
        parcel.writeTypedObject(this.mPoly, 0);
        parcel.writeTypedObject(this.mGainmap, 0);
        parcel.writeTypedObject(this.mCrop, 0);
        parcel.writeInt(this.mCompatible ? 1 : 0);
    }

    /* renamed from: android.graphics.HDRRegion$1 */
    class AnonymousClass1 implements Parcelable.Creator<HDRRegion> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public HDRRegion createFromParcel(Parcel in) {
            return new HDRRegion(in);
        }

        @Override // android.os.Parcelable.Creator
        public HDRRegion[] newArray(int size) {
            return new HDRRegion[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
