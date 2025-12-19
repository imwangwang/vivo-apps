package com.vivo.common;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.ModemStatusTracker;
import android.util.ArrayMap;
import android.util.Log;
import com.android.internal.content.NativeLibraryHelper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class VivoCloudLog {
    private static final String KEY_FILTER_ID = "filterid";
    private static final String KEY_LABLE = "lable";
    private static final String KEY_MODULE_ID = "module_id";
    private static VivoCloudLog sInstance;
    private boolean isDebug;
    private Context mContext;
    private ArrayMap<String, Boolean> mEvent2Eic = new ArrayMap<>();
    private ContentResolver mResolver;
    private static final String TAG = ToolUtils.makeTag("CloudLog");
    private static final Uri URI_FILTER_ID = Uri.parse("content://com.bbk.iqoo.logsystem.moduleloginfo/filterid");
    private static final Uri URI_NEEDUPDATA = Uri.parse("content://com.bbk.iqoo.logsystem.moduleloginfo/needUpdata");
    private static final ExecutorService THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadPoolExecutor.DiscardOldestPolicy());

    public static VivoCloudLog getInstance(Context context) {
        if (sInstance == null) {
            synchronized (VivoCloudLog.class) {
                if (sInstance == null) {
                    sInstance = new VivoCloudLog(context);
                }
            }
        }
        return sInstance;
    }

    private VivoCloudLog(Context context) {
        this.mContext = context.getApplicationContext();
        this.mResolver = this.mContext.getContentResolver();
    }

    public boolean getFilterIdInfo(String eventId, String filterid) {
        if (getControlInfo(eventId, filterid)) {
            return true;
        }
        String[] projection = {KEY_LABLE};
        String[] selectionArgs = {filterid};
        Cursor cursor = null;
        try {
            try {
                cursor = this.mResolver.query(URI_NEEDUPDATA, projection, "filterid=?", selectionArgs, null);
                if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
                    writeNeedUpdata(eventId, filterid);
                }
                if (cursor == null) {
                    return false;
                }
            } catch (Exception e) {
                if (this.isDebug) {
                    Log.d(TAG, "Query data failed, or failed to read the value of the switch!", e);
                }
                if (cursor == null) {
                    return false;
                }
            }
            cursor.close();
            return false;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private boolean getControlInfo(String eventId, String filterid) {
        if (eventId == null || filterid == null) {
            return false;
        }
        if (this.mEvent2Eic.size() > 0 && this.mEvent2Eic.get(filterid) != null) {
            if (this.isDebug) {
                Log.d(TAG, "getControlInfo: " + eventId + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + filterid + ":" + this.mEvent2Eic.get(filterid));
            }
            Boolean result = this.mEvent2Eic.get(filterid);
            this.mEvent2Eic.remove(filterid);
            return result.booleanValue();
        }
        return updateEvent2Eic(eventId, filterid);
    }

    private boolean updateEvent2Eic(String eventId, String filterid) {
        if (this.isDebug) {
            Log.d(TAG, "updateEvent2Eic: " + eventId + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + filterid);
        }
        String[] projection = {KEY_FILTER_ID};
        String[] selectionArgs = {eventId};
        Cursor cursor = null;
        Boolean result = false;
        try {
            try {
                cursor = this.mResolver.query(URI_FILTER_ID, projection, "module_id=?", selectionArgs, null);
                if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
                    do {
                        setEvent2EicCtrInfo(cursor.getString(cursor.getColumnIndex(KEY_FILTER_ID)), true);
                    } while (cursor.moveToNext());
                    this.mResolver.delete(URI_FILTER_ID, "module_id=?", selectionArgs);
                }
                if (this.mEvent2Eic.size() > 0 && this.mEvent2Eic.get(filterid) != null) {
                    if (this.isDebug) {
                        Log.d(TAG, "getControlInfo: " + eventId + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + filterid + ":" + this.mEvent2Eic.get(filterid));
                    }
                    result = this.mEvent2Eic.get(filterid);
                    this.mEvent2Eic.remove(filterid);
                }
            } catch (Exception e) {
                if (this.isDebug) {
                    Log.d(TAG, "Query data failed, or failed to read the value of the switch!", e);
                }
                if (cursor != null) {
                }
            }
            return result.booleanValue();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private void setEvent2EicCtrInfo(String filterid, boolean is) {
        if (this.isDebug) {
            Log.d(TAG, "setEvent2EicCtrInfo fullhash :" + filterid + ",is :" + is);
        }
        this.mEvent2Eic.put(filterid, Boolean.valueOf(is));
    }

    public void setDebug(boolean isDebug) {
        this.isDebug = isDebug;
    }

    private void writeNeedUpdata(String moduleid, String filterid) {
        try {
            ContentValues cv = new ContentValues();
            cv.put(KEY_MODULE_ID, moduleid);
            cv.put(KEY_FILTER_ID, filterid);
            cv.put(KEY_LABLE, ModemStatusTracker.MODEM_RESET_ENABLE);
            this.mResolver.insert(URI_NEEDUPDATA, cv);
        } catch (Exception e) {
            if (this.isDebug) {
                Log.d(TAG, "Query data failed, or failed to read the value of the switch!", e);
            }
        }
    }
}
