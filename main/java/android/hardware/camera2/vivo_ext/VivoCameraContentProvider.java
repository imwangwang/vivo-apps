package android.hardware.camera2.vivo_ext;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.telephony.ModemStatusTracker;
import com.vivo.common.utils.VLog;

/* loaded from: classes2.dex */
public final class VivoCameraContentProvider extends ContentProvider {
    private static final String AUTHORITY_NAME = "VivoCameraContentProvider";
    private static final boolean DEBUG = false;
    private static final int PROPERTY = 1;
    private static final String PROPERTY_KEY = "property_key";
    private static final String PROPERTY_NAME = "property";
    private static final String PROPERTY_TABLE_NAME = "table_property";
    private static final String PROPERTY_VALUE = "property_value";
    private static final String TAG = "VivoCameraContentProvider";
    private static UriMatcher matcher = new UriMatcher(-1);
    private SQLiteDatabase db;

    static {
        matcher.addURI("VivoCameraContentProvider", PROPERTY_NAME, 1);
    }

    private static class VivoCameraDataBaseHelper extends SQLiteOpenHelper {
        private static final String DB_NAME = "VivoCamera.db";
        private static final int DB_VERSION = 1;

        public VivoCameraDataBaseHelper(Context context) {
            super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            try {
                db.execSQL("CREATE TABLE table_property(property_key CHAR(20) PRIMARY KEY NOT NULL,property_value CHAR(20) )");
            } catch (Exception e) {
                VLog.e("VivoCameraContentProvider", "init VivoCamera Database fail for ", e);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        VivoCameraDataBaseHelper helper = new VivoCameraDataBaseHelper(getContext());
        this.db = helper.getWritableDatabase();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        int match = matcher.match(uri);
        switch (match) {
            case 1:
                return this.db.query(PROPERTY_TABLE_NAME, projection, selection, selectionArgs, null, null, sortOrder);
            default:
                return null;
        }
    }

    @Override // android.content.ContentProvider, android.content.ContentInterface
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        int match = matcher.match(uri);
        switch (match) {
            case 1:
                String property_key = values.getAsString(PROPERTY_KEY);
                String property_value = values.getAsString(PROPERTY_VALUE);
                if (!"camera.vibrate.skip".equals(property_key) || (!"0".equals(property_value) && !ModemStatusTracker.MODEM_RESET_ENABLE.equals(property_value))) {
                    return null;
                }
                String sql = "REPLACE INTO table_property(property_key,property_value) VALUES('" + property_key + "','" + property_value + "')";
                try {
                    this.db.execSQL(sql);
                } catch (Exception e) {
                    VLog.e("VivoCameraContentProvider", "execSQL SQL:" + sql + " failed for " + e);
                }
                return ContentUris.withAppendedId(uri, 1L);
            default:
                return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
