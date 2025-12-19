package vivo.app.configuration;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class ContentValuesList extends BaseConfig {
    public static final Parcelable.Creator<ContentValuesList> CREATOR = new Parcelable.Creator<ContentValuesList>() { // from class: vivo.app.configuration.ContentValuesList.1
        @Override // android.os.Parcelable.Creator
        public ContentValuesList createFromParcel(Parcel in) {
            return new ContentValuesList(in);
        }

        @Override // android.os.Parcelable.Creator
        public ContentValuesList[] newArray(int size) {
            return new ContentValuesList[size];
        }
    };
    public static final String LIST_TAG = "clist";
    public static final String ROOT_TAG = "customlists";
    private HashMap<String, ContentValues> values;

    public ContentValuesList(boolean uninitialized) {
        super(uninitialized);
        this.values = new HashMap<>();
    }

    public ContentValuesList(String name, String path, boolean uninitialized) {
        super(name, path, uninitialized);
        this.values = new HashMap<>();
    }

    protected ContentValuesList(Parcel in) {
        super(in);
        this.values = new HashMap<>();
        this.values = in.readHashMap(null);
    }

    @Override // vivo.app.configuration.BaseConfig
    public String getName() {
        return this.name;
    }

    @Override // vivo.app.configuration.BaseConfig
    public void setName(String name) {
        this.name = name;
    }

    public HashMap<String, ContentValues> getValues() {
        return this.values;
    }

    private ContentValues getContentValues(String key) {
        if (!this.values.containsKey(key)) {
            return null;
        }
        ContentValues cv = this.values.get(key);
        return cv;
    }

    public String getValue(String key) {
        ContentValues cv = getContentValues(key);
        if (cv == null) {
            return null;
        }
        String value = cv.getAsString(key);
        return value;
    }

    public String getAttr(String key, String attrName) {
        ContentValues cv = getContentValues(key);
        if (cv == null) {
            return null;
        }
        String value = cv.getAsString(attrName);
        return value;
    }

    public void addItem(String key, ContentValues value) {
        this.values.put(key, value);
    }

    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    @Override // vivo.app.configuration.BaseConfig
    public String toString() {
        return "ContentValuesList{name='" + this.name + DateFormat.QUOTE + ", size=" + (this.values != null ? this.values.size() : 0) + ", values=" + this.values + ", uninitialized=" + this.uninitialized + '}';
    }

    @Override // vivo.app.configuration.BaseConfig
    public boolean isInvalid() {
        return false;
    }

    @Override // vivo.app.configuration.BaseConfig, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // vivo.app.configuration.BaseConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeMap(this.values);
    }
}
