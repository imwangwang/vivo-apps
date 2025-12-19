package android.app.unipnp.parcel;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CpuUtilisationListener implements Parcelable {
    public static final Parcelable.Creator<CpuUtilisationListener> CREATOR = new Parcelable.Creator<CpuUtilisationListener>() { // from class: android.app.unipnp.parcel.CpuUtilisationListener.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public CpuUtilisationListener createFromParcel(Parcel parcel) {
            CpuUtilisationListener listener = new CpuUtilisationListener(parcel);
            return listener;
        }

        @Override // android.os.Parcelable.Creator
        public CpuUtilisationListener[] newArray(int i) {
            return new CpuUtilisationListener[i];
        }
    };
    private static final float DEFAULT_LEVEL = 80.0f;
    private static final int DEFAULT_MAX_OVER_THRESHOLD_COUNT = 3;
    private int mMaxOverThresholdCount;
    private boolean mNeedRegisterAgain;
    private int mOverThresholdCount;
    private float mOverrunLevel;
    private String mPackageName;

    /* synthetic */ CpuUtilisationListener(Parcel parcel, CpuUtilisationListenerIA cpuUtilisationListenerIA) {
        this(parcel);
    }

    /* renamed from: android.app.unipnp.parcel.CpuUtilisationListener$1 */
    class AnonymousClass1 implements Parcelable.Creator<CpuUtilisationListener> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public CpuUtilisationListener createFromParcel(Parcel parcel) {
            CpuUtilisationListener listener = new CpuUtilisationListener(parcel);
            return listener;
        }

        @Override // android.os.Parcelable.Creator
        public CpuUtilisationListener[] newArray(int i) {
            return new CpuUtilisationListener[i];
        }
    }

    public CpuUtilisationListener(float overrunLevel) {
        this(overrunLevel, 1, "");
    }

    public CpuUtilisationListener(float overrunLevel, int maxOverThresholdCount) {
        this(overrunLevel, maxOverThresholdCount, "");
    }

    public CpuUtilisationListener(float overrunLevel, int maxOverThresholdCount, String packageName) {
        this.mOverrunLevel = 0.0f;
        this.mOverThresholdCount = 0;
        this.mMaxOverThresholdCount = 3;
        this.mPackageName = "";
        this.mNeedRegisterAgain = true;
        this.mOverrunLevel = (overrunLevel < 0.0f || overrunLevel > 100.0f) ? DEFAULT_LEVEL : overrunLevel;
        this.mPackageName = packageName;
        this.mMaxOverThresholdCount = maxOverThresholdCount;
        this.mNeedRegisterAgain = true;
    }

    private CpuUtilisationListener(Parcel in) {
        this.mOverrunLevel = 0.0f;
        this.mOverThresholdCount = 0;
        this.mMaxOverThresholdCount = 3;
        this.mPackageName = "";
        this.mNeedRegisterAgain = true;
        readFromParcel(in);
    }

    public boolean getNeedRegisterAgain() {
        return this.mNeedRegisterAgain;
    }

    public void setNeedRegisterAgain(boolean needRegisterAgain) {
        this.mNeedRegisterAgain = needRegisterAgain;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String packageName) {
        this.mPackageName = packageName;
    }

    public int getOverThresholdCount() {
        return this.mOverThresholdCount;
    }

    public void setOverThresholdCount(int mOverThresholdCount) {
        this.mOverThresholdCount = mOverThresholdCount;
    }

    public void addOverThresholdCount() {
        this.mOverThresholdCount++;
    }

    public int getMaxOverThresholdCount() {
        return this.mMaxOverThresholdCount;
    }

    public void setMaxOverThresholdCount(int mMaxOverThresholdCount) {
        this.mMaxOverThresholdCount = mMaxOverThresholdCount;
    }

    public float getOverrunLevel() {
        return this.mOverrunLevel;
    }

    public void reset() {
        this.mOverThresholdCount = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flag) {
        parcel.writeFloat(this.mOverrunLevel);
        parcel.writeInt(this.mOverThresholdCount);
        parcel.writeInt(this.mMaxOverThresholdCount);
        parcel.writeString(this.mPackageName);
        parcel.writeBoolean(this.mNeedRegisterAgain);
    }

    public void readFromParcel(Parcel in) {
        this.mOverrunLevel = in.readFloat();
        this.mOverThresholdCount = in.readInt();
        this.mMaxOverThresholdCount = in.readInt();
        this.mPackageName = in.readString();
        this.mNeedRegisterAgain = in.readBoolean();
    }

    public void onNotify(float utilisation, boolean over) {
    }

    public String toString() {
        return "CpuUtilisationListener{mOverrunLevel=" + this.mOverrunLevel + ", mOverThresholdCount=" + this.mOverThresholdCount + ", mMaxOverThresholdCount=" + this.mMaxOverThresholdCount + ", mPackageName=" + this.mPackageName + ", mNeedRegisterAgain=" + this.mNeedRegisterAgain + ", hashCode=" + hashCode() + '}';
    }
}
