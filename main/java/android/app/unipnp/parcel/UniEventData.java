package android.app.unipnp.parcel;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class UniEventData implements Parcelable {
    private static final int MAX_POOL_SIZE = 10;
    private static UniEventData sPool;
    private Bundle mBundle;
    private String mData;
    private String mEventName;
    private long mTimeStamp;
    UniEventData next;
    private static final Object POOL_SYNC = new Object();
    private static int sPoolSize = 0;
    public static final Parcelable.Creator<UniEventData> CREATOR = new Parcelable.Creator<UniEventData>() { // from class: android.app.unipnp.parcel.UniEventData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UniEventData createFromParcel(Parcel parcel) {
            UniEventData uniEventData = new UniEventData(parcel);
            return uniEventData;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UniEventData[] newArray(int i) {
            return new UniEventData[i];
        }
    };

    public UniEventData() {
        this("", "", null);
    }

    public UniEventData(String eventName) {
        this(eventName, "", null);
    }

    public UniEventData(String eventName, String data) {
        this(eventName, data, null);
    }

    public UniEventData(String name, Bundle bundle) {
        this(name, "", bundle);
    }

    public UniEventData(String name, String data, Bundle bundle) {
        this.mEventName = name;
        this.mData = data;
        this.mTimeStamp = System.currentTimeMillis();
        this.mBundle = bundle;
    }

    public static UniEventData obtain() {
        synchronized (POOL_SYNC) {
            if (sPool == null) {
                return new UniEventData();
            }
            UniEventData data = sPool;
            sPool = data.next;
            data.next = null;
            sPoolSize--;
            return data;
        }
    }

    public void recycle() {
        this.mEventName = "";
        this.mData = "";
        this.mTimeStamp = 0L;
        this.mBundle = null;
        synchronized (POOL_SYNC) {
            if (sPoolSize < 10) {
                this.next = sPool;
                sPool = this;
                sPoolSize++;
            }
        }
    }

    public static UniEventData obtain(String eventName) {
        return obtain(eventName, "", null);
    }

    public static UniEventData obtain(String eventName, String data) {
        return obtain(eventName, data, null);
    }

    public static UniEventData obtain(String eventName, Bundle bundle) {
        return obtain(eventName, "", bundle);
    }

    public static UniEventData obtain(String name, String data, Bundle bundle) {
        UniEventData obtain = obtain();
        obtain.mEventName = name;
        obtain.mTimeStamp = System.currentTimeMillis();
        obtain.mData = data;
        obtain.mBundle = bundle;
        return obtain;
    }

    public UniEventData(Parcel in) {
        readFromParcel(in);
    }

    public String getEventName() {
        return this.mEventName;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public String getData() {
        return this.mData;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String toString() {
        String sb = "[mEventName=" + this.mEventName + ", mData=" + this.mData + ", mTimeStamp=" + this.mTimeStamp + ", mBundle=" + (this.mBundle != null ? this.mBundle.toString() : this.mBundle) + NavigationBarInflaterView.SIZE_MOD_END;
        return sb;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flag) {
        parcel.writeString(this.mEventName);
        if (!TextUtils.isEmpty(this.mData)) {
            parcel.writeInt(1);
            parcel.writeString(this.mData);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeLong(this.mTimeStamp);
        if (this.mBundle != null) {
            parcel.writeInt(1);
            parcel.writeBundle(this.mBundle);
        } else {
            parcel.writeInt(0);
        }
    }

    public void readFromParcel(Parcel in) {
        this.mEventName = in.readString();
        if (in.readInt() != 0) {
            this.mData = in.readString();
        }
        this.mTimeStamp = in.readLong();
        if (in.readInt() != 0) {
            this.mBundle = in.readBundle();
        }
    }
}
