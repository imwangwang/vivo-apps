package android.view.inputmethod;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class ReverseGesture extends HandwritingGesture implements Parcelable {
    public static final Parcelable.Creator<ReverseGesture> CREATOR = new Parcelable.Creator<ReverseGesture>() { // from class: android.view.inputmethod.ReverseGesture.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public ReverseGesture createFromParcel(Parcel source) {
            return new ReverseGesture(source);
        }

        @Override // android.os.Parcelable.Creator
        public ReverseGesture[] newArray(int size) {
            return new ReverseGesture[size];
        }
    };
    private final PointF mEndPoint;
    private final PointF mMidPoint;
    private final PointF mStartPoint;

    /* synthetic */ ReverseGesture(PointF pointF, PointF pointF2, PointF pointF3, String str, ReverseGestureIA reverseGestureIA) {
        this(pointF, pointF2, pointF3, str);
    }

    /* synthetic */ ReverseGesture(Parcel parcel, ReverseGestureIA reverseGestureIA) {
        this(parcel);
    }

    private ReverseGesture(PointF startPoint, PointF midPoint, PointF endPoint, String fallbackText) {
        this.mType = 256;
        this.mStartPoint = startPoint;
        this.mMidPoint = midPoint;
        this.mEndPoint = endPoint;
        this.mFallbackText = fallbackText;
    }

    private ReverseGesture(Parcel source) {
        this.mType = 256;
        this.mStartPoint = (PointF) source.readTypedObject(PointF.CREATOR);
        this.mMidPoint = (PointF) source.readTypedObject(PointF.CREATOR);
        this.mEndPoint = (PointF) source.readTypedObject(PointF.CREATOR);
        this.mFallbackText = source.readString8();
    }

    public PointF getStartPoint() {
        return this.mStartPoint;
    }

    public PointF getMidPoint() {
        return this.mMidPoint;
    }

    public PointF getEndPoint() {
        return this.mEndPoint;
    }

    public static final class Builder {
        private PointF mEndPoint;
        private String mFallbackText;
        private PointF mMidPoint;
        private PointF mStartPoint;

        public Builder setPoints(PointF startPoint, PointF midPoint, PointF endPoint) {
            this.mStartPoint = startPoint;
            this.mMidPoint = midPoint;
            this.mEndPoint = endPoint;
            return this;
        }

        public Builder setFallbackText(String fallbackText) {
            this.mFallbackText = fallbackText;
            return this;
        }

        public ReverseGesture build() {
            if (this.mStartPoint == null || this.mMidPoint == null || this.mEndPoint == null) {
                throw new IllegalArgumentException("Start and end points must be set.");
            }
            return new ReverseGesture(this.mStartPoint, this.mMidPoint, this.mEndPoint, this.mFallbackText);
        }
    }

    /* renamed from: android.view.inputmethod.ReverseGesture$1 */
    class AnonymousClass1 implements Parcelable.Creator<ReverseGesture> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public ReverseGesture createFromParcel(Parcel source) {
            return new ReverseGesture(source);
        }

        @Override // android.os.Parcelable.Creator
        public ReverseGesture[] newArray(int size) {
            return new ReverseGesture[size];
        }
    }

    public int hashCode() {
        return Objects.hash(this.mStartPoint, this.mMidPoint, this.mEndPoint, this.mFallbackText);
    }

    public boolean equals(Object o) {
        if (!(o instanceof ReverseGesture)) {
            return false;
        }
        ReverseGesture that = (ReverseGesture) o;
        return Objects.equals(this.mStartPoint, that.mStartPoint) && Objects.equals(this.mMidPoint, that.mMidPoint) && Objects.equals(this.mEndPoint, that.mEndPoint) && Objects.equals(this.mFallbackText, that.mFallbackText);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedObject(this.mStartPoint, flags);
        dest.writeTypedObject(this.mMidPoint, flags);
        dest.writeTypedObject(this.mEndPoint, flags);
        dest.writeString8(this.mFallbackText);
    }
}
