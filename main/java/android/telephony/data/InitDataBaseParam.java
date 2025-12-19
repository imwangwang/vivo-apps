package android.telephony.data;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes3.dex */
public final class InitDataBaseParam {
    private SQLiteDatabase mDb;
    private boolean mIsRestoreApn;
    private int mSubId;
    private String mType;

    public InitDataBaseParam(String type, SQLiteDatabase db, boolean isRestoreApn, int subId) {
        this.mType = "";
        this.mDb = null;
        this.mIsRestoreApn = false;
        this.mSubId = -1;
        this.mType = type;
        this.mDb = db;
        this.mIsRestoreApn = isRestoreApn;
        this.mSubId = subId;
    }

    public String getType() {
        return this.mType;
    }

    public SQLiteDatabase getSQLiteDatabase() {
        return this.mDb;
    }

    public boolean isRestoreApn() {
        return this.mIsRestoreApn;
    }

    public int getSubId() {
        return this.mSubId;
    }
}
