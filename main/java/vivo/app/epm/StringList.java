package vivo.app.epm;

import android.content.pm.ParceledListSlice;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class StringList extends BaseList implements Parcelable {
    public static final Parcelable.Creator<StringList> CREATOR = new Parcelable.Creator<StringList>() { // from class: vivo.app.epm.StringList.1
        @Override // android.os.Parcelable.Creator
        public StringList createFromParcel(Parcel in) {
            return new StringList(in);
        }

        @Override // android.os.Parcelable.Creator
        public StringList[] newArray(int size) {
            return new StringList[size];
        }
    };
    public static final String DEFAULT_EPM_POLICY_STRINGLIST = "/data/bbkcore/default_epm_policy_stringlist_1.xml";
    public static final String LIST_TAG = "list";
    public static final String ROOT_TAG = "lists";
    private List<ParcelableString> values;

    private static class ParcelableString implements Parcelable {
        public static final Parcelable.Creator<ParcelableString> CREATOR = new Parcelable.Creator<ParcelableString>() { // from class: vivo.app.epm.StringList.ParcelableString.1
            @Override // android.os.Parcelable.Creator
            public ParcelableString createFromParcel(Parcel in) {
                return new ParcelableString(in);
            }

            @Override // android.os.Parcelable.Creator
            public ParcelableString[] newArray(int size) {
                return new ParcelableString[size];
            }
        };
        public String content;

        public ParcelableString(String content) {
            this.content = content;
        }

        protected ParcelableString(Parcel in) {
            this.content = in.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.content);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return this.content;
        }
    }

    public StringList(boolean uninitialized) {
        this.values = new ArrayList();
        this.uninitialized = uninitialized;
    }

    public StringList(String name, String path, boolean uninitialized) {
        this.name = name;
        this.mConfigFilePath = path;
        this.values = new ArrayList();
        this.uninitialized = uninitialized;
    }

    protected StringList(Parcel in) {
        this.values = new ArrayList();
        this.name = in.readString();
        this.mConfigFilePath = in.readString();
        this.uninitialized = in.readByte() != 0;
        ParceledListSlice<ParcelableString> pls = (ParceledListSlice) in.readParcelable(null);
        if (pls != null) {
            this.values = pls.getList();
        }
    }

    public StringList makeMiniCopy() {
        return new StringList(this.name, this.mConfigFilePath, this.uninitialized);
    }

    public List<String> getValues() {
        List<String> ret = new ArrayList<>();
        if (this.values == null) {
            return ret;
        }
        for (ParcelableString ps : this.values) {
            ret.add(ps.content);
        }
        return ret;
    }

    public void addItem(String t) {
        this.uninitialized = false;
        this.values.add(new ParcelableString(t));
    }

    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    public String toString() {
        return "StringList{name='" + this.name + DateFormat.QUOTE + ", size=" + (this.values != null ? this.values.size() : 0) + ", values=" + getValues() + ", uninitialized=" + this.uninitialized + '}';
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
