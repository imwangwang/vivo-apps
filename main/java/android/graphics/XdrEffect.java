package android.graphics;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;
import java.util.List;

/* loaded from: classes.dex */
public final class XdrEffect {
    public static final int XDR_EXITED = 2;
    public static final int XDR_REGION = 1;

    private static native void nSetEnabled(boolean z);

    private static native void nSetParams(EffectParams effectParams);

    private static native void nSetRegions(long j, long j2, int i, HDRRegion[] hDRRegionArr);

    public static void setRegions(long transactionObj, SurfaceControl sc, int flags, HDRRegion[] regions) {
        if ((flags & 1) != 0 && regions != null && regions.length > 0) {
            nSetRegions(transactionObj, sc.mNativeObject, flags, regions);
        } else {
            nSetRegions(transactionObj, sc.mNativeObject, flags, null);
        }
    }

    public static void setEnabled(boolean enabled) {
        nSetEnabled(enabled);
    }

    public static final class V1Entry implements Parcelable {
        public static final Parcelable.Creator<V1Entry> CREATOR = new Parcelable.Creator<V1Entry>() { // from class: android.graphics.XdrEffect.V1Entry.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public V1Entry createFromParcel(Parcel in) {
                return new V1Entry(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public V1Entry[] newArray(int size) {
                return new V1Entry[size];
            }
        };
        final float factorA;
        final float factorB;
        final int luxBegin;
        final int luxEnd;
        final float portraitA;
        final float portraitB;

        public V1Entry(int luxBegin, int luxEnd, float factorA, float factorB, float portraitA, float portraitB) {
            this.luxBegin = luxBegin;
            this.luxEnd = luxEnd;
            this.factorA = factorA;
            this.factorB = factorB;
            this.portraitA = portraitA;
            this.portraitB = portraitB;
        }

        private V1Entry(Parcel in) {
            this.luxBegin = in.readInt();
            this.luxEnd = in.readInt();
            this.factorA = in.readFloat();
            this.factorB = in.readFloat();
            this.portraitA = in.readFloat();
            this.portraitB = in.readFloat();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeFloat(this.luxBegin);
            dest.writeFloat(this.luxEnd);
            dest.writeFloat(this.factorA);
            dest.writeFloat(this.factorB);
            dest.writeFloat(this.portraitA);
            dest.writeFloat(this.portraitB);
        }
    }

    public static final class V2Param implements Parcelable {
        public static final Parcelable.Creator<V2Param> CREATOR = new Parcelable.Creator<V2Param>() { // from class: android.graphics.XdrEffect.V2Param.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public V2Param createFromParcel(Parcel in) {
                return new V2Param(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public V2Param[] newArray(int size) {
                return new V2Param[size];
            }
        };
        final float centerLight;
        final float coef;
        final float gainMax;
        final float gamma;
        final float intercept;
        final float ratio;
        final float sigma;
        final float slope;

        public V2Param(float slope, float intercept, float sigma, float gamma, float centerLight, float coef, float gainMax, float ratio) {
            this.slope = slope;
            this.intercept = intercept;
            this.sigma = sigma;
            this.gamma = gamma;
            this.centerLight = centerLight;
            this.coef = coef;
            this.gainMax = gainMax;
            this.ratio = ratio;
        }

        private V2Param(Parcel in) {
            this.slope = in.readFloat();
            this.intercept = in.readFloat();
            this.sigma = in.readFloat();
            this.gamma = in.readFloat();
            this.centerLight = in.readFloat();
            this.coef = in.readFloat();
            this.gainMax = in.readFloat();
            this.ratio = in.readFloat();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeFloat(this.slope);
            dest.writeFloat(this.intercept);
            dest.writeFloat(this.sigma);
            dest.writeFloat(this.gamma);
            dest.writeFloat(this.centerLight);
            dest.writeFloat(this.coef);
            dest.writeFloat(this.gainMax);
            dest.writeFloat(this.ratio);
        }
    }

    public static final class EffectParams implements Parcelable {
        public static final Parcelable.Creator<EffectParams> CREATOR = new Parcelable.Creator<EffectParams>() { // from class: android.graphics.XdrEffect.EffectParams.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EffectParams createFromParcel(Parcel in) {
                return new EffectParams(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EffectParams[] newArray(int size) {
                return new EffectParams[size];
            }
        };
        private final V1Entry[] mV1;
        private final V2Param mV2;

        public static EffectParams create(V2Param v2, List<V1Entry> v1) {
            return new EffectParams(v2, (V1Entry[]) v1.toArray(new V1Entry[0]));
        }

        private EffectParams(V2Param v2, V1Entry[] v1) {
            this.mV2 = v2;
            this.mV1 = v1;
        }

        private EffectParams(Parcel in) {
            this.mV2 = new V2Param(in);
            int numEntries = in.readInt();
            if (numEntries > 0) {
                this.mV1 = new V1Entry[in.readInt()];
                in.readTypedArray(this.mV1, V1Entry.CREATOR);
            } else {
                this.mV1 = null;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.mV2, 0);
            if (this.mV1 != null && this.mV1.length > 0) {
                dest.writeInt(this.mV1.length);
                dest.writeTypedArray(this.mV1, 0);
            }
        }
    }

    public static void setParams(EffectParams params) {
        nSetParams(params);
    }
}
