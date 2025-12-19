package vivo.app.epm;

import android.content.ContentValues;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.vivo.content.VivoContext;
import java.util.ArrayList;
import vivo.app.epm.IConfigChangeCallback;
import vivo.app.epm.IExceptionPolicyManager;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class ExceptionPolicyManager {
    private static final int DEFAULT_LIMIT_COUNT = 9;
    private static final int DEFAULT_LIMIT_TIME = 10000;
    private static final String KEY_REPORT_LIMIT = "epm_report_limit_key";
    public static final String LOG_KEYS_STRINGLIST_NAME = "epm-keys";
    public static final String LOG_VALUES_STRINGLIST_NAME = "epm-values";
    private static final String REPORT_LIMIT_COUNT = "epm_report_limit_count";
    private static final String REPORT_LIMIT_TIME = "epm_report_limit_time";
    private static final String TAG = "ExceptionPolicyManager";
    private static ContentValuesList mContentValuesList;
    private int count;
    private long lastTime;
    private int lastType;
    private static int limit_time = 10000;
    private static int limit_count = 9;
    private static IExceptionPolicyManager sService = null;
    private static ExceptionPolicyManager sInstance = null;
    private static DeathToDo mDeathToDo = new DeathToDo();

    private ExceptionPolicyManager() {
        sService = getService();
    }

    public static synchronized ExceptionPolicyManager getInstance() {
        if (sInstance == null) {
            sInstance = new ExceptionPolicyManager();
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IExceptionPolicyManager getService() {
        synchronized (ExceptionPolicyManager.class) {
            if (sService != null) {
                return sService;
            }
            IBinder b = ServiceManager.getService(VivoContext.EXCEPTION_POLICY_SERVICE);
            if (b == null) {
                return null;
            }
            try {
                b.linkToDeath(mDeathToDo, 0);
            } catch (RemoteException e) {
            }
            sService = IExceptionPolicyManager.Stub.asInterface(b);
            try {
                if (sService != null) {
                    initConfig(sService);
                }
            } catch (Exception e2) {
                VSlog.e(TAG, "initConfig failed", e2);
            }
            return sService;
        }
    }

    private static void initConfig(IExceptionPolicyManager service) throws Exception {
        mContentValuesList = service.getContentValuesList(KEY_REPORT_LIMIT, ContentValuesList.DEFAULT_EPM_POLICY_CONTENTVALUESLIST);
        loadContentValues();
        service.registerContentValuesListCallback(mContentValuesList, new IConfigChangeCallback.Stub() { // from class: vivo.app.epm.ExceptionPolicyManager.1
            @Override // vivo.app.epm.IConfigChangeCallback
            public void onConfigChange(String file, String name) {
                IExceptionPolicyManager service2 = ExceptionPolicyManager.getService();
                if (service2 == null) {
                    return;
                }
                try {
                    ExceptionPolicyManager.mContentValuesList = service2.getContentValuesList(ExceptionPolicyManager.KEY_REPORT_LIMIT, ContentValuesList.DEFAULT_EPM_POLICY_CONTENTVALUESLIST);
                } catch (RemoteException e) {
                    VSlog.e(ExceptionPolicyManager.TAG, "Dead object in getContentValuesList", e);
                }
                ExceptionPolicyManager.loadContentValues();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadContentValues() {
        if (mContentValuesList != null && !mContentValuesList.isUninitialized() && !mContentValuesList.isEmpty()) {
            for (ContentValues cv : mContentValuesList.getValues()) {
                if (REPORT_LIMIT_TIME.equals(cv.getAsString("name"))) {
                    limit_time = Integer.parseInt(cv.getAsString("value"));
                } else if (REPORT_LIMIT_COUNT.equals(cv.getAsString("name"))) {
                    limit_count = Integer.parseInt(cv.getAsString("value"));
                }
            }
        }
    }

    public void reportEvent(int eventType, long timestamp, String message) {
        if (eventType == this.lastType && Math.abs(timestamp - this.lastTime) < limit_time) {
            this.count++;
            if (this.count > limit_count) {
                return;
            }
        } else {
            if (this.count > limit_count) {
                VSlog.w(TAG, "over count = " + this.count);
            }
            this.lastType = eventType;
            this.lastTime = timestamp;
            this.count = 0;
        }
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return;
        }
        try {
            service.reportEvent(eventType, timestamp, message);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in reportEvent", e);
        }
    }

    public void reportEvent(int eventType, long timestamp, ContentValues content) {
        if (eventType == this.lastType && Math.abs(timestamp - this.lastTime) < limit_time) {
            this.count++;
            if (this.count > limit_count) {
                return;
            }
        } else {
            if (this.count > limit_count) {
                VSlog.w(TAG, "over count = " + this.count);
            }
            this.lastType = eventType;
            this.lastTime = timestamp;
            this.count = 0;
        }
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return;
        }
        if (!service.asBinder().isBinderAlive()) {
            VSlog.e(TAG, "binder died!!");
            return;
        }
        try {
            service.reportEventWithMap(eventType, timestamp, content);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in reportEvent", e);
        }
    }

    public Switch getSwitchState(String name) {
        return getSwitchState(name, Switch.DEFAULT_EPM_POLICY_SWITCH);
    }

    public Switch getSwitchState(String switchName, String fileName) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return null;
        }
        try {
            return service.getSwitchState(switchName, fileName);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in getSwitchState", e);
            return null;
        }
    }

    public StringList getStandardList(String name) {
        return getStandardList(name, StringList.DEFAULT_EPM_POLICY_STRINGLIST);
    }

    public StringList getStandardList(String name, String fileName) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return null;
        }
        try {
            return service.getStandardList(name, fileName);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in getStandardList", e);
            return null;
        }
    }

    public ContentValuesList getContentValuesList(String name) {
        return getContentValuesList(name, ContentValuesList.DEFAULT_EPM_POLICY_CONTENTVALUESLIST);
    }

    public ContentValuesList getContentValuesList(String name, String fileName) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return null;
        }
        try {
            return service.getContentValuesList(name, fileName);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in getContentValuesList", e);
            return null;
        }
    }

    public boolean registerSwitchChangeCallback(Switch w, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return false;
        }
        try {
            return service.registerSwitchChangeCallback(w, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in registerSwitchChangeCallback", e);
            return false;
        }
    }

    public boolean registerStandardListChangeCallback(StringList list, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return false;
        }
        try {
            return service.registerStandardListChangeCallback(list, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in registerStandardListChangeCallback", e);
            return false;
        }
    }

    public boolean registerContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return false;
        }
        try {
            return service.registerContentValuesListCallback(list, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in registerContentValuesListCallback", e);
            return false;
        }
    }

    public void unregisterSwitchChangeCallback(Switch w, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return;
        }
        try {
            service.unregisterSwitchChangeCallback(w, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in unregisterSwitchChangeCallback", e);
        }
    }

    public void unregisterStandardListChangeCallback(StringList list, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return;
        }
        try {
            service.unregisterStandardListChangeCallback(list, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in unregisterStandardListChangeCallback", e);
        }
    }

    public void unregisterContentValuesListCallback(ContentValuesList list, IConfigChangeCallback callback) {
        IExceptionPolicyManager service = getService();
        if (service == null) {
            return;
        }
        try {
            service.unregisterContentValuesListCallback(list, callback);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in unregisterContentValuesListCallback", e);
        }
    }

    public void recordEvent(int eventType, long timestamp, ContentValues content) {
        if (eventType == this.lastType && Math.abs(timestamp - this.lastTime) < limit_time) {
            this.count++;
            if (this.count > limit_count) {
                return;
            }
        } else {
            if (this.count > limit_count) {
                VSlog.w(TAG, "over count = " + this.count);
            }
            this.lastType = eventType;
            this.lastTime = timestamp;
            this.count = 0;
        }
        IExceptionPolicyManager service = getService();
        if (service == null || content == null) {
            return;
        }
        ArrayList<String> keys = new ArrayList<>();
        ArrayList<String> values = new ArrayList<>();
        for (String key : content.keySet()) {
            keys.add(key);
            values.add(content.getAsString(key));
        }
        if (!checkLogArgsValid(keys, values)) {
            return;
        }
        try {
            ContentValues ct = new ContentValues();
            ct.putStringArrayList(LOG_KEYS_STRINGLIST_NAME, keys);
            ct.putStringArrayList(LOG_VALUES_STRINGLIST_NAME, values);
            service.reportEventWithMap(eventType, timestamp, ct);
        } catch (RemoteException e) {
            VSlog.e(TAG, "Dead object in recordEvent", e);
        }
    }

    private boolean checkLogArgsValid(ArrayList<String> keys, ArrayList<String> values) {
        if (keys == null || keys.size() == 0 || values == null || values.size() == 0 || keys.size() != values.size()) {
            return false;
        }
        return true;
    }

    private static class DeathToDo implements IBinder.DeathRecipient {
        private DeathToDo() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            synchronized (ExceptionPolicyManager.class) {
                VSlog.e(ExceptionPolicyManager.TAG, "found epm Service Died");
                if (ExceptionPolicyManager.sService == null) {
                    return;
                }
                ExceptionPolicyManager.sService.asBinder().unlinkToDeath(ExceptionPolicyManager.mDeathToDo, 0);
                ExceptionPolicyManager.sService = null;
            }
        }
    }
}
