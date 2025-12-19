package vivo.app.epm;

import android.content.ContentValues;
import android.content.pm.ParceledListSlice;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class ContentValuesList extends BaseList implements Parcelable {
    public static final Parcelable.Creator<ContentValuesList> CREATOR = new Parcelable.Creator<ContentValuesList>() { // from class: vivo.app.epm.ContentValuesList.1
        @Override // android.os.Parcelable.Creator
        public ContentValuesList createFromParcel(Parcel in) {
            return new ContentValuesList(in);
        }

        @Override // android.os.Parcelable.Creator
        public ContentValuesList[] newArray(int size) {
            return new ContentValuesList[size];
        }
    };
    public static final String DEFAULT_EPM_POLICY_CONTENTVALUESLIST = "/data/bbkcore/default_epm_policy_cvlist_1.xml";
    public static final String LIST_TAG = "clist";
    public static final String ROOT_TAG = "customlists";
    private List<ContentValues> values;

    public ContentValuesList(boolean uninitialized) {
        this.values = new ArrayList();
        this.uninitialized = uninitialized;
    }

    public ContentValuesList(String name, String path, boolean uninitialized) {
        this.name = name;
        this.mConfigFilePath = path;
        this.values = new ArrayList();
        this.uninitialized = uninitialized;
    }

    protected ContentValuesList(Parcel in) {
        this.values = new ArrayList();
        this.name = in.readString();
        this.mConfigFilePath = in.readString();
        this.uninitialized = in.readByte() != 0;
        ParceledListSlice<ContentValues> pls = (ParceledListSlice) in.readParcelable(null);
        if (pls != null) {
            this.values = pls.getList();
        }
    }

    @Override // vivo.app.epm.BaseList
    public String getName() {
        return this.name;
    }

    @Override // vivo.app.epm.BaseList
    public void setName(String name) {
        this.name = name;
    }

    public List<ContentValues> getValues() {
        return this.values;
    }

    public void addItem(ContentValues t) {
        this.values.add(t);
    }

    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    public ContentValuesList makeMiniCopy() {
        return new ContentValuesList(this.name, this.mConfigFilePath, this.uninitialized);
    }

    public String toString() {
        return "ContentValuesList{name='" + this.name + DateFormat.QUOTE + ", size=" + (this.values != null ? this.values.size() : 0) + ", values=" + this.values + ", uninitialized=" + this.uninitialized + '}';
    }

    public boolean isInvalidList() {
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.mConfigFilePath);
        parcel.writeByte(this.uninitialized ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(new ParceledListSlice(this.values), 0);
    }
}
