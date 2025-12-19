package vivo.app.adaptiveui.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;

/* loaded from: classes5.dex */
public class AdaptiveViewStrategy implements Parcelable {
    public static final Parcelable.Creator<AdaptiveViewStrategy> CREATOR = new Parcelable.Creator<AdaptiveViewStrategy>() { // from class: vivo.app.adaptiveui.manager.AdaptiveViewStrategy.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveViewStrategy createFromParcel(Parcel in) {
            return new AdaptiveViewStrategy(in);
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveViewStrategy[] newArray(int size) {
            return new AdaptiveViewStrategy[size];
        }
    };
    private String optional;
    private String param;
    private String scene;
    private String time;
    private String type;

    public AdaptiveViewStrategy() {
    }

    public AdaptiveViewStrategy(String type, String param, String time, String optional, String scene) {
        this.type = type;
        this.param = param;
        this.time = time;
        this.optional = optional;
        this.scene = scene;
    }

    protected AdaptiveViewStrategy(Parcel in) {
        this.type = in.readString();
        this.param = in.readString();
        this.time = in.readString();
        this.optional = in.readString();
        this.scene = in.readString();
    }

    /* renamed from: vivo.app.adaptiveui.manager.AdaptiveViewStrategy$1 */
    class AnonymousClass1 implements Parcelable.Creator<AdaptiveViewStrategy> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveViewStrategy createFromParcel(Parcel in) {
            return new AdaptiveViewStrategy(in);
        }

        @Override // android.os.Parcelable.Creator
        public AdaptiveViewStrategy[] newArray(int size) {
            return new AdaptiveViewStrategy[size];
        }
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getParam() {
        return this.param;
    }

    public void setParam(String param) {
        this.param = param;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getOptional() {
        return this.optional;
    }

    public void setOptional(String optional) {
        this.optional = optional;
    }

    public String getScene() {
        return this.scene;
    }

    public void setScene(String scene) {
        this.scene = scene;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.type);
        parcel.writeString(this.param);
        parcel.writeString(this.time);
        parcel.writeString(this.optional);
        parcel.writeString(this.scene);
    }

    public String toString() {
        return "AdaptiveViewStrategy{type = '" + this.type + DateFormat.QUOTE + ", param = '" + this.param + DateFormat.QUOTE + ", time = '" + this.time + DateFormat.QUOTE + ", optional = '" + this.optional + DateFormat.QUOTE + ", scene = '" + this.scene + DateFormat.QUOTE + '}';
    }
}
