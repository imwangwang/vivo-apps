package com.vivo.common;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class VivoCollectData {
    private static final String KEY_ANALYSIS_DATE = "analysisdate";
    private static final String KEY_DURATION = "duration";
    private static final String KEY_END_TIME = "end_time";
    private static final String KEY_EVENT_ID = "event_id";
    private static final String KEY_EVENT_STATUS = "event_status";
    private static final String KEY_EVENT_VALUE = "event_value";
    private static final String KEY_LABEL = "event_label";
    private static final String KEY_LUNCH_COUNT = "lunchcount";
    private static final String KEY_PARAM_NAME = "param_name";
    private static final String KEY_PARAM_VALUE = "param_value";
    private static final String KEY_START_TIME = "start_time";
    private static VivoCollectData sInstance;
    private boolean isDebug;
    private Context mContext;
    private Looper mLooper;
    private String mPackageName;
    private BroadcastReceiver mReceiver;
    private ContentResolver mResolver;
    private String mVersionName;
    private static final String TAG = ToolUtils.makeTag("CollectData");
    private static final Uri URI_APP = Uri.parse("content://com.bbk.iqoo.logsystemes/aaa");
    private static final Uri URI_SETTING = Uri.parse("content://com.bbk.iqoo.logsystemes/sss");
    private static final Uri URI_CTRL_SWITCH = Uri.parse("content://com.bbk.iqoo.logsystemes/eic");
    private static final ExecutorService THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadPoolExecutor.DiscardOldestPolicy());
    private VectorList<ContentValues> mAppDatas = new VectorList<>(100);
    private VectorList<ContentValues> mSettingDatas = new VectorList<>(100);
    private final int mVersion = 6;
    private int mVersionCode = 0;

    public interface IResponed {
        void onChange();

        void onChange(boolean z);
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public void setDebug(boolean isDebug) {
        this.isDebug = isDebug;
    }

    @Deprecated
    public VivoCollectData(Context context) {
        this.mContext = context.getApplicationContext();
        this.mResolver = this.mContext.getContentResolver();
        this.mPackageName = this.mContext.getPackageName();
    }

    @Deprecated
    public static VivoCollectData getInstance(Context context) {
        if (sInstance == null) {
            synchronized (VivoCollectData.class) {
                if (sInstance == null) {
                    sInstance = new VivoCollectData(context);
                }
            }
        }
        return sInstance;
    }

    public int getVersion() {
        return 6;
    }

    @Deprecated
    public int getCollectDataVersion() {
        return 6;
    }

    public boolean getControlInfo(String eventId) {
        return false;
    }

    public void writeData(String eventId, String label, long startTime, long endTime, long duration, int lunchCount, HashMap<String, String> params) {
    }

    public void writeData(String eventId, String label, long startTime, long endTime, long duration, int lunchCount, HashMap<String, String> params, boolean immediately) {
    }

    public void writeData(String eventId, String key, String value) {
    }

    public void writeData(String eventId, String key, String value, boolean immediately) {
    }

    public void flush() {
    }

    private void flush(Uri url, ArrayList<ContentValues> data) {
    }

    private ContentValues encapsulateData(String eventId, String label, long startTime, long endTime, long duration, int lunchCount, HashMap<String, String> params) {
        ContentValues data = new ContentValues();
        data.put("event_id", eventId);
        data.put(KEY_LABEL, label);
        data.put("start_time", Long.valueOf(startTime));
        data.put("end_time", Long.valueOf(endTime));
        data.put("duration", Long.valueOf(duration));
        data.put(KEY_LUNCH_COUNT, Integer.valueOf(lunchCount));
        data.put(KEY_ANALYSIS_DATE, Long.valueOf(System.currentTimeMillis()));
        if (!ToolUtils.isEmpty(params)) {
            data.put(KEY_EVENT_VALUE, createJsonStr(params));
        }
        return data;
    }

    private ContentValues encapsulateData(String eventId, String key, String value) {
        ContentValues data = new ContentValues();
        data.put("event_id", eventId);
        data.put(KEY_PARAM_NAME, key);
        data.put(KEY_PARAM_VALUE, value);
        data.put(KEY_ANALYSIS_DATE, Long.valueOf(System.currentTimeMillis()));
        return data;
    }

    private String createJsonStr(HashMap<String, String> params) throws JSONException {
        try {
            JSONObject jo = new JSONObject(params);
            if (!ToolUtils.isEmpty(this.mPackageName)) {
                jo.put("log_from", this.mPackageName);
                if (this.mVersionCode == 0) {
                    this.mVersionCode = ToolUtils.getAppVersionCode(this.mContext);
                }
                if (ToolUtils.isEmpty(this.mVersionName)) {
                    this.mVersionName = ToolUtils.getAppVersionName(this.mContext);
                }
                jo.put("version_code", this.mVersionCode);
                jo.put("version_name", this.mVersionName);
            }
            return jo.toString();
        } catch (Exception e) {
            Log.w(TAG, "Assemble json data failed.", e);
            return "";
        }
    }

    public static class VectorList<E> extends ArrayList<E> {
        public VectorList(int capacity) {
            super(capacity);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public synchronized boolean add(E e) {
            return super.add(e);
        }

        public synchronized ArrayList<E> cloneAndClear() {
            ArrayList<E> list;
            list = new ArrayList<>(this);
            super.clear();
            return list;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public synchronized int size() {
            return super.size();
        }
    }

    public void registerReceiver(final IResponed rp) {
        if (rp == null) {
            throw new NullPointerException("The rp is null!");
        }
        HandlerThread ht = new HandlerThread("DBObserver[Thread]");
        ht.start();
        this.mLooper = ht.getLooper();
        Handler handler = new Handler(this.mLooper);
        IntentFilter ift = new IntentFilter("com.vivo.intent.action.logsystem.USER_BEHAVIOR_SWITCH_CHANGE");
        this.mReceiver = new BroadcastReceiver() { // from class: com.vivo.common.VivoCollectData.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (VivoCollectData.this.isDebug) {
                    Log.d(VivoCollectData.TAG, "onReceive: intent = " + intent.getAction());
                }
                rp.onChange();
            }
        };
        this.mContext.registerReceiver(this.mReceiver, ift, "com.bbk.iqoo.logsystem.permission.SIGN_OR_SYSTEM", handler);
    }

    public void registerReceiver(final IResponed rp, final String eventId) {
        if (rp == null) {
            throw new NullPointerException("The rp is null!");
        }
        if (ToolUtils.isEmpty(eventId)) {
            throw new NullPointerException("The name is null!");
        }
        HandlerThread ht = new HandlerThread("DBObserver[Thread]");
        ht.start();
        this.mLooper = ht.getLooper();
        Handler handler = new Handler(this.mLooper);
        IntentFilter ift = new IntentFilter("com.vivo.intent.action.logsystem.USER_BEHAVIOR_SWITCH_CHANGE");
        this.mReceiver = new BroadcastReceiver() { // from class: com.vivo.common.VivoCollectData.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (VivoCollectData.this.isDebug) {
                    Log.d(VivoCollectData.TAG, "onReceive: intent = " + intent.getAction());
                }
                boolean isOpen = VivoCollectData.this.getControlInfo(eventId);
                if (VivoCollectData.this.isDebug) {
                    Log.d(VivoCollectData.TAG, "onReceive: isOpen = " + isOpen);
                }
                rp.onChange(isOpen);
            }
        };
        this.mContext.registerReceiver(this.mReceiver, ift, "com.bbk.iqoo.logsystem.permission.SIGN_OR_SYSTEM", handler);
    }

    public void unregisterReceiver() {
        if (this.mReceiver != null) {
            try {
                this.mContext.unregisterReceiver(this.mReceiver);
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            this.mReceiver = null;
        }
        if (this.mLooper != null) {
            this.mLooper.quit();
        }
    }
}
