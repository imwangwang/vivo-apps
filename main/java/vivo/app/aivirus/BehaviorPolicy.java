package vivo.app.aivirus;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class BehaviorPolicy implements Parcelable {
    public static final Parcelable.Creator<BehaviorPolicy> CREATOR = new Parcelable.Creator<BehaviorPolicy>() { // from class: vivo.app.aivirus.BehaviorPolicy.1
        @Override // android.os.Parcelable.Creator
        public BehaviorPolicy createFromParcel(Parcel in) {
            return new BehaviorPolicy(in);
        }

        @Override // android.os.Parcelable.Creator
        public BehaviorPolicy[] newArray(int size) {
            return new BehaviorPolicy[size];
        }
    };
    private final Map<Integer, Integer> mCountMap;
    private List<Integer> mMonitoredUidList;
    private int mOnceCount;
    private long mOnceTime;
    private int mPkgLimit;
    private int mReportLimit;
    private final Map<Integer, Integer> mReportLimitMap;
    private final Map<Integer, Long> mTimeMap;
    private long mWrapTime;

    public synchronized boolean shouldUidMonitor(int uid) {
        if (this.mMonitoredUidList == null) {
            return false;
        }
        return this.mMonitoredUidList.contains(Integer.valueOf(uid));
    }

    public synchronized void init(Bundle bundle) {
        if (bundle.containsKey(AbsVivoBehaviorEngManager.KEY_MONITORED_UID_LIST)) {
            this.mMonitoredUidList = bundle.getIntegerArrayList(AbsVivoBehaviorEngManager.KEY_MONITORED_UID_LIST);
        } else {
            ArrayList<Integer> list = new ArrayList<>();
            bundle.putIntegerArrayList(AbsVivoBehaviorEngManager.KEY_MONITORED_UID_LIST, list);
            this.mMonitoredUidList = list;
        }
        this.mOnceTime = bundle.getLong(AbsVivoBehaviorEngManager.KEY_ONCE_TIME, 0L);
        this.mOnceCount = bundle.getInt(AbsVivoBehaviorEngManager.KEY_ONCE_COUNT, 0);
        this.mWrapTime = bundle.getLong(AbsVivoBehaviorEngManager.KEY_WRAP_TIME, 0L);
        this.mPkgLimit = bundle.getInt(AbsVivoBehaviorEngManager.KEY_PACKAGE_LIMIT, 0);
        this.mReportLimit = bundle.getInt(AbsVivoBehaviorEngManager.KEY_REPORT_LIMIT, 0);
    }

    public synchronized void addMonitoredUid(int uid) {
        Integer firstUid;
        if (this.mMonitoredUidList != null && !this.mMonitoredUidList.contains(Integer.valueOf(uid))) {
            if (this.mPkgLimit > 0 && this.mMonitoredUidList.size() >= this.mPkgLimit && (firstUid = this.mMonitoredUidList.get(0)) != null) {
                removeMonitoredUid(firstUid.intValue());
            }
            this.mMonitoredUidList.add(Integer.valueOf(uid));
        }
    }

    public synchronized void removeMonitoredUid(int uid) {
        if (this.mMonitoredUidList != null) {
            this.mMonitoredUidList.remove(Integer.valueOf(uid));
            this.mReportLimitMap.remove(Integer.valueOf(uid));
            clearUid(uid);
        }
    }

    public synchronized int getReportedNum(int uid) {
        Integer integer = this.mReportLimitMap.get(Integer.valueOf(uid));
        if (this.mReportLimit > 0) {
            return integer == null ? 0 : integer.intValue();
        }
        return -1;
    }

    public synchronized void reportedUid(int uid, int num) {
        if (num >= this.mReportLimit) {
            removeMonitoredUid(uid);
        } else {
            this.mReportLimitMap.put(Integer.valueOf(uid), Integer.valueOf(num));
        }
    }

    public synchronized void release() {
        this.mMonitoredUidList = null;
        this.mCountMap.clear();
        this.mTimeMap.clear();
        this.mReportLimitMap.clear();
    }

    public synchronized void clearUid(int uid) {
        this.mCountMap.remove(Integer.valueOf(uid));
        this.mTimeMap.remove(Integer.valueOf(uid));
    }

    public synchronized boolean isBehaviorsValid(int uid) {
        Long lastRecordTime = this.mTimeMap.get(Integer.valueOf(uid));
        boolean z = false;
        if (lastRecordTime == null || SystemClock.elapsedRealtime() >= lastRecordTime.longValue()) {
            return false;
        }
        Integer count = this.mCountMap.get(Integer.valueOf(uid));
        if (count != null) {
            if (count.intValue() > 0) {
                z = true;
            }
        }
        return z;
    }

    public synchronized int getTimeStatus(long now, int uid) {
        Long lastRecordTime = this.mTimeMap.get(Integer.valueOf(uid));
        if (lastRecordTime != null) {
            return now < lastRecordTime.longValue() ? 0 : 1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isFirstBehaviors(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.Map<java.lang.Integer, java.lang.Integer> r0 = r3.mCountMap     // Catch: java.lang.Throwable -> L1c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L1c
            int r2 = r3.mOnceCount     // Catch: java.lang.Throwable -> L1c
            if (r1 != r2) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            monitor-exit(r3)
            return r1
        L1c:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.aivirus.BehaviorPolicy.isFirstBehaviors(int):boolean");
    }

    public synchronized long getLastRecordTime(int uid) {
        Long lastRecordTime;
        lastRecordTime = this.mTimeMap.get(Integer.valueOf(uid));
        return lastRecordTime == null ? 0L : lastRecordTime.longValue();
    }

    public synchronized boolean reduceCount(int uid) {
        Integer count = this.mCountMap.get(Integer.valueOf(uid));
        if (count == null) {
            return false;
        }
        this.mCountMap.put(Integer.valueOf(uid), Integer.valueOf(count.intValue() - 1));
        return count.intValue() == 1;
    }

    public int getOnceCount() {
        return this.mOnceCount;
    }

    public long getWrapTime() {
        return this.mWrapTime;
    }

    public synchronized BehaviorPolicy copy(int uid) {
        BehaviorPolicy behaviorPolicy;
        behaviorPolicy = new BehaviorPolicy();
        behaviorPolicy.mCountMap.put(Integer.valueOf(uid), this.mCountMap.get(Integer.valueOf(uid)));
        behaviorPolicy.mTimeMap.put(Integer.valueOf(uid), this.mTimeMap.get(Integer.valueOf(uid)));
        return behaviorPolicy;
    }

    public synchronized void addBehaviorMonitor(int uid) {
        this.mCountMap.put(Integer.valueOf(uid), Integer.valueOf(this.mOnceCount));
        this.mTimeMap.put(Integer.valueOf(uid), Long.valueOf(SystemClock.elapsedRealtime() + this.mOnceTime));
    }

    public synchronized List<Integer> getReadyList() {
        List<Integer> list;
        Integer uid;
        Long value;
        list = new ArrayList<>();
        long now = SystemClock.elapsedRealtime();
        Iterator<Integer> iterator = this.mTimeMap.keySet().iterator();
        while (iterator.hasNext() && ((value = this.mTimeMap.get((uid = iterator.next()))) == null || now > value.longValue())) {
            list.add(uid);
            iterator.remove();
            this.mCountMap.remove(uid);
        }
        return list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel dest, int flags) {
        dest.writeMap(this.mCountMap);
        dest.writeMap(this.mTimeMap);
    }

    public BehaviorPolicy() {
        this.mCountMap = new LinkedHashMap();
        this.mTimeMap = new LinkedHashMap();
        this.mReportLimitMap = new HashMap();
    }

    private BehaviorPolicy(Parcel in) throws ClassNotFoundException, IOException {
        this.mCountMap = new LinkedHashMap();
        this.mTimeMap = new LinkedHashMap();
        this.mReportLimitMap = new HashMap();
        in.readMap(this.mCountMap, getClass().getClassLoader(), Integer.class, Integer.class);
        in.readMap(this.mTimeMap, getClass().getClassLoader(), Integer.class, Long.class);
    }
}
