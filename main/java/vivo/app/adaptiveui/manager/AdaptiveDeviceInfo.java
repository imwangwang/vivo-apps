package vivo.app.adaptiveui.manager;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class AdaptiveDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<AdaptiveDeviceInfo> CREATOR = new Parcelable.Creator<AdaptiveDeviceInfo>() { // from class: vivo.app.adaptiveui.manager.AdaptiveDeviceInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveDeviceInfo createFromParcel(Parcel in) {
            return new AdaptiveDeviceInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveDeviceInfo[] newArray(int size) {
            return new AdaptiveDeviceInfo[size];
        }
    };
    private int configuredConfigWidth;
    private float configuredDisplayDensity;
    private int configuredMetricsWidth;
    private float deviceHeightRatio;
    private float deviceWidthRatio;

    public AdaptiveDeviceInfo() {
    }

    public float getDeviceWidthRatio() {
        return this.deviceWidthRatio;
    }

    public void setDeviceWidthRatio(float deviceWidthRatio) {
        this.deviceWidthRatio = deviceWidthRatio;
    }

    public float getDeviceHeightRatio() {
        return this.deviceHeightRatio;
    }

    public void setDeviceHeightRatio(float deviceHeightRatio) {
        this.deviceHeightRatio = deviceHeightRatio;
    }

    public int getConfiguredConfigWidth() {
        return this.configuredConfigWidth;
    }

    public void setConfiguredConfigWidth(int configuredConfigWidth) {
        this.configuredConfigWidth = configuredConfigWidth;
    }

    public int getConfiguredMetricsWidth() {
        return this.configuredMetricsWidth;
    }

    public void setConfiguredMetricsWidth(int configuredMetricsWidth) {
        this.configuredMetricsWidth = configuredMetricsWidth;
    }

    public float getConfiguredDisplayDensity() {
        return this.configuredDisplayDensity;
    }

    public void setConfiguredDisplayDensity(float configuredDisplayDensity) {
        this.configuredDisplayDensity = configuredDisplayDensity;
    }

    protected AdaptiveDeviceInfo(Parcel in) {
        this.deviceWidthRatio = in.readFloat();
        this.deviceHeightRatio = in.readFloat();
        this.configuredConfigWidth = in.readInt();
        this.configuredMetricsWidth = in.readInt();
        this.configuredDisplayDensity = in.readFloat();
    }

    /* renamed from: vivo.app.adaptiveui.manager.AdaptiveDeviceInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<AdaptiveDeviceInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveDeviceInfo createFromParcel(Parcel in) {
            return new AdaptiveDeviceInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveDeviceInfo[] newArray(int size) {
            return new AdaptiveDeviceInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.deviceWidthRatio);
        dest.writeFloat(this.deviceHeightRatio);
        dest.writeInt(this.configuredConfigWidth);
        dest.writeInt(this.configuredMetricsWidth);
        dest.writeFloat(this.configuredDisplayDensity);
    }
}
