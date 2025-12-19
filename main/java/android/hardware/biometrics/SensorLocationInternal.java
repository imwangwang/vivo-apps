package android.hardware.biometrics;

import android.graphics.Rect;
import android.graphics.RectF;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class SensorLocationInternal implements Parcelable {
    public final String displayId;
    public final int sensorHeight;
    public final float sensorHeightRatio;
    public final int sensorLocationX;
    public final float sensorLocationXRatio;
    public final int sensorLocationY;
    public final float sensorLocationYRatio;
    public final int sensorRadius;
    public final int sensorWidth;
    public final float sensorWidthRatio;
    public static final SensorLocationInternal DEFAULT = new SensorLocationInternal("", 0, 0, 0, 0);
    public static final Parcelable.Creator<SensorLocationInternal> CREATOR = new Parcelable.Creator<SensorLocationInternal>() { // from class: android.hardware.biometrics.SensorLocationInternal.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public SensorLocationInternal createFromParcel(Parcel in) {
            return new SensorLocationInternal(in);
        }

        @Override // android.os.Parcelable.Creator
        public SensorLocationInternal[] newArray(int size) {
            return new SensorLocationInternal[size];
        }
    };

    public SensorLocationInternal(String displayId, int sensorLocationX, int sensorLocationY, int sensorRadius) {
        this(displayId, sensorLocationX, sensorLocationY, sensorRadius * 2, sensorRadius * 2);
    }

    public SensorLocationInternal(String displayId, int sensorLocationX, int sensorLocationY, int sensorWidth, int sensorHeight) {
        this.displayId = displayId != null ? displayId : "";
        this.sensorLocationX = sensorLocationX;
        this.sensorLocationY = sensorLocationY;
        this.sensorRadius = sensorWidth / 2;
        this.sensorWidth = sensorWidth;
        this.sensorHeight = sensorHeight;
        this.sensorLocationXRatio = 0.0f;
        this.sensorLocationYRatio = 0.0f;
        this.sensorWidthRatio = 0.0f;
        this.sensorHeightRatio = 0.0f;
    }

    public SensorLocationInternal(String displayId, int sensorLocationX, int sensorLocationY, int sensorWidth, int sensorHeight, float rx, float ry, float rw, float rh) {
        this.displayId = displayId != null ? displayId : "";
        this.sensorLocationX = sensorLocationX;
        this.sensorLocationY = sensorLocationY;
        this.sensorRadius = sensorWidth / 2;
        this.sensorWidth = sensorWidth;
        this.sensorHeight = sensorHeight;
        this.sensorLocationXRatio = rx;
        this.sensorLocationYRatio = ry;
        this.sensorWidthRatio = rw;
        this.sensorHeightRatio = rh;
    }

    protected SensorLocationInternal(Parcel in) {
        this.displayId = in.readString16NoHelper();
        this.sensorLocationX = in.readInt();
        this.sensorLocationY = in.readInt();
        this.sensorRadius = in.readInt();
        this.sensorWidth = in.readInt();
        this.sensorHeight = in.readInt();
        this.sensorLocationXRatio = in.readFloat();
        this.sensorLocationYRatio = in.readFloat();
        this.sensorWidthRatio = in.readFloat();
        this.sensorHeightRatio = in.readFloat();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.displayId);
        dest.writeInt(this.sensorLocationX);
        dest.writeInt(this.sensorLocationY);
        dest.writeInt(this.sensorRadius);
        dest.writeInt(this.sensorWidth);
        dest.writeInt(this.sensorHeight);
        dest.writeFloat(this.sensorLocationXRatio);
        dest.writeFloat(this.sensorLocationYRatio);
        dest.writeFloat(this.sensorWidthRatio);
        dest.writeFloat(this.sensorHeightRatio);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: android.hardware.biometrics.SensorLocationInternal$1 */
    class AnonymousClass1 implements Parcelable.Creator<SensorLocationInternal> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public SensorLocationInternal createFromParcel(Parcel in) {
            return new SensorLocationInternal(in);
        }

        @Override // android.os.Parcelable.Creator
        public SensorLocationInternal[] newArray(int size) {
            return new SensorLocationInternal[size];
        }
    }

    public String toString() {
        return "[id: " + this.displayId + ", x: " + this.sensorLocationX + ", y: " + this.sensorLocationY + ", r: " + this.sensorRadius + ", w: " + this.sensorWidth + ", h: " + this.sensorHeight + ", xr: " + this.sensorLocationXRatio + ", yr: " + this.sensorLocationYRatio + ", wr: " + this.sensorWidthRatio + ", hr: " + this.sensorHeightRatio + NavigationBarInflaterView.SIZE_MOD_END;
    }

    public Rect getRect() {
        return new Rect(this.sensorLocationX - (this.sensorWidth / 2), this.sensorLocationY - (this.sensorHeight / 2), this.sensorLocationX + (this.sensorWidth / 2), this.sensorLocationY + (this.sensorHeight / 2));
    }

    public RectF getRectF() {
        return new RectF(this.sensorLocationXRatio - (this.sensorWidthRatio / 2.0f), this.sensorLocationYRatio - (this.sensorHeightRatio / 2.0f), this.sensorLocationXRatio + (this.sensorWidthRatio / 2.0f), this.sensorLocationYRatio + (this.sensorHeightRatio / 2.0f));
    }
}
