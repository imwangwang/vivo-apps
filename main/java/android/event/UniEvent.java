package android.event;

import android.annotation.UnisocSystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@UnisocSystemApi
/* loaded from: classes.dex */
public class UniEvent implements Parcelable {
    public static final Parcelable.Creator<UniEvent> CREATOR = new Parcelable.Creator<UniEvent>() { // from class: android.event.UniEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UniEvent createFromParcel(Parcel in) {
            return new UniEvent(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UniEvent[] newArray(int size) {
            return new UniEvent[size];
        }
    };
    private static final int MAX_LOG_NUM = 10;
    private static final int MAX_PAIR_NUM = 100;
    private long eventId;
    private String eventMsg;
    JSONObject jsonObject;
    private String logPath;
    private int logPathCount;

    public UniEvent(long eventId) {
        this.logPathCount = 0;
        this.eventId = eventId;
        this.jsonObject = new JSONObject();
    }

    UniEvent(Parcel in) {
        this.logPathCount = 0;
        this.eventId = in.readLong();
        this.logPath = in.readString();
        this.eventMsg = in.readString();
    }

    public long getEventId() {
        return this.eventId;
    }

    public String getEventMsg() {
        return this.eventMsg;
    }

    public UniEvent build() {
        this.eventMsg = this.jsonObject.toString();
        return this;
    }

    public String getFilePath() {
        return this.logPath;
    }

    public UniEvent setFilePath(String path) {
        if (this.logPathCount < 10) {
            if (this.logPathCount == 0) {
                this.logPath = path;
            } else {
                this.logPath += ",";
                this.logPath += path;
            }
            this.logPathCount++;
        }
        return this;
    }

    public UniEvent putString(String key, String value) throws JSONException {
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, value);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent putInt(String key, int value) throws JSONException {
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, value);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent putLong(String key, long value) throws JSONException {
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, value);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent putStringArray(String key, String[] value) throws JSONException {
        JSONArray jsonArray = new JSONArray();
        for (String elem : value) {
            jsonArray.put(elem);
        }
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, jsonArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent putIntArray(String key, int[] value) throws JSONException {
        JSONArray jsonArray = new JSONArray();
        for (int elem : value) {
            jsonArray.put(elem);
        }
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, jsonArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent putLongArray(String key, long[] value) throws JSONException {
        JSONArray jsonArray = new JSONArray();
        for (long elem : value) {
            jsonArray.put(elem);
        }
        try {
            if (this.jsonObject.length() < 100) {
                this.jsonObject.put(key, jsonArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UniEvent reset() {
        Set<String> keySet = new HashSet<>();
        keySet.addAll(this.jsonObject.keySet());
        for (String key : keySet) {
            this.jsonObject.remove(key);
        }
        return this;
    }

    public String toString() {
        return this.jsonObject == null ? "" : this.jsonObject.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.eventId);
        dest.writeString(this.logPath);
        dest.writeString(this.eventMsg);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
