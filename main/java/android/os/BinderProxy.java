package android.os;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaMetrics;
import android.os.Binder;
import android.os.BinderProxy;
import android.os.IBinder;
import android.util.Log;
import android.util.SparseIntArray;
import com.android.internal.os.BackgroundThread;
import com.android.internal.os.BinderInternal;
import com.android.internal.os.IVivoRuntimeInit;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.perf.bigdata.IVivoPerfBigdata;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import libcore.util.NativeAllocationRegistry;
import vivo.util.VSlog;

/* loaded from: classes3.dex */
public final class BinderProxy implements IBinder {
    private static final int NATIVE_ALLOCATION_SIZE = 1000;
    private final long mNativeData;
    private ITransactProxy mTransactProxy;
    private IVivoPerfBigdata mVivoPerfBigdata;
    private static volatile Binder.ProxyTransactListener sTransactListener = null;
    private static final ProxyMap sProxyMap = new ProxyMap();
    private static BinderTransactHelper mProxyTransactHelper = new BinderTransactHelper();
    volatile boolean mWarnOnBlocking = Binder.sWarnOnBlocking;
    private final Runnable mEnableSampling = new Runnable() { // from class: android.os.BinderProxy.1
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Binder.enableSampling();
        }
    };
    private List<IBinder.DeathRecipient> mDeathRecipients = Collections.synchronizedList(new ArrayList());

    public static native long getNativeFinalizer();

    private native void linkToDeathNative(IBinder.DeathRecipient deathRecipient, int i) throws RemoteException;

    private native boolean unlinkToDeathNative(IBinder.DeathRecipient deathRecipient, int i);

    @Override // android.os.IBinder
    public native IBinder getExtension() throws RemoteException;

    @Override // android.os.IBinder
    public native String getInterfaceDescriptor() throws RemoteException;

    @Override // android.os.IBinder
    public native boolean isBinderAlive();

    @Override // android.os.IBinder
    public native boolean pingBinder();

    public native boolean transactNative(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException;

    private static class BinderProxyMapSizeException extends AssertionError {
        BinderProxyMapSizeException(String s) {
            super(s);
        }
    }

    public static void setTransactListener(Binder.ProxyTransactListener listener) {
        sTransactListener = listener;
    }

    static final class ProxyMap {
        private static final int CRASH_AT_SIZE = 25000;
        private static final int LOG_MAIN_INDEX_SIZE = 8;
        private static final int MAIN_INDEX_MASK = 255;
        private static final int MAIN_INDEX_SIZE = 256;
        static final int MAX_NUM_INTERFACES_TO_DUMP = 10;
        private static final int WARN_INCREMENT = 10;
        private final Long[][] mMainIndexKeys;
        private final ArrayList<WeakReference<BinderProxy>>[] mMainIndexValues;
        private int mRandom;
        private int mWarnBucketSize;

        /* synthetic */ ProxyMap(ProxyMapIA proxyMapIA) {
            this();
        }

        private ProxyMap() {
            this.mWarnBucketSize = 20;
            this.mMainIndexKeys = new Long[256][];
            this.mMainIndexValues = new ArrayList[256];
        }

        private static int hash(long arg) {
            return ((int) ((arg >> 2) ^ (arg >> 10))) & 255;
        }

        public int size() {
            int size = 0;
            for (ArrayList<WeakReference<BinderProxy>> a : this.mMainIndexValues) {
                if (a != null) {
                    size += a.size();
                }
            }
            return size;
        }

        private int unclearedSize() {
            int size = 0;
            for (ArrayList<WeakReference<BinderProxy>> a : this.mMainIndexValues) {
                if (a != null) {
                    Iterator<WeakReference<BinderProxy>> it = a.iterator();
                    while (it.hasNext()) {
                        WeakReference<BinderProxy> ref = it.next();
                        if (!ref.refersTo(null)) {
                            size++;
                        }
                    }
                }
            }
            return size;
        }

        private void remove(int hash, int index) {
            Long[] keyArray = this.mMainIndexKeys[hash];
            ArrayList<WeakReference<BinderProxy>> valueArray = this.mMainIndexValues[hash];
            int size = valueArray.size();
            if (index != size - 1) {
                keyArray[index] = keyArray[size - 1];
                valueArray.set(index, valueArray.get(size - 1));
            }
            valueArray.remove(size - 1);
        }

        BinderProxy get(long key) {
            int myHash = hash(key);
            Long[] keyArray = this.mMainIndexKeys[myHash];
            if (keyArray == null) {
                return null;
            }
            ArrayList<WeakReference<BinderProxy>> valueArray = this.mMainIndexValues[myHash];
            int bucketSize = valueArray.size();
            for (int i = 0; i < bucketSize; i++) {
                long foundKey = keyArray[i].longValue();
                if (key == foundKey) {
                    WeakReference<BinderProxy> wr = valueArray.get(i);
                    BinderProxy bp = wr.get();
                    if (bp != null) {
                        return bp;
                    }
                    remove(myHash, i);
                    return null;
                }
            }
            return null;
        }

        void set(long key, BinderProxy value) {
            String des;
            int myHash = hash(key);
            ArrayList<WeakReference<BinderProxy>> valueArray = this.mMainIndexValues[myHash];
            if (valueArray == null) {
                ArrayList<WeakReference<BinderProxy>>[] arrayListArr = this.mMainIndexValues;
                ArrayList<WeakReference<BinderProxy>> arrayList = new ArrayList<>();
                arrayListArr[myHash] = arrayList;
                valueArray = arrayList;
                this.mMainIndexKeys[myHash] = new Long[1];
            }
            int size = valueArray.size();
            WeakReference<BinderProxy> newWr = new WeakReference<>(value);
            int i = 0;
            while (true) {
                if (i < size) {
                    if (!valueArray.get(i).refersTo(null)) {
                        i++;
                    } else {
                        valueArray.set(i, newWr);
                        this.mMainIndexKeys[myHash][i] = Long.valueOf(key);
                        if (i < size - 1) {
                            int i2 = this.mRandom + 1;
                            this.mRandom = i2;
                            int rnd = Math.floorMod(i2, size - (i + 1));
                            if (valueArray.get(i + 1 + rnd).refersTo(null)) {
                                remove(myHash, i + 1 + rnd);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    valueArray.add(size, newWr);
                    Long[] keyArray = this.mMainIndexKeys[myHash];
                    if (keyArray.length == size) {
                        Long[] newArray = new Long[(size / 2) + size + 2];
                        System.arraycopy(keyArray, 0, newArray, 0, size);
                        newArray[size] = Long.valueOf(key);
                        this.mMainIndexKeys[myHash] = newArray;
                    } else {
                        keyArray[size] = Long.valueOf(key);
                    }
                    if (size >= this.mWarnBucketSize) {
                        int totalSize = size();
                        Log.v("Binder", "BinderProxy map growth! bucket size = " + size + " total = " + totalSize);
                        this.mWarnBucketSize += 10;
                        if (totalSize >= CRASH_AT_SIZE) {
                            int totalUnclearedSize = unclearedSize();
                            if (totalUnclearedSize >= CRASH_AT_SIZE) {
                                dumpProxyInterfaceCounts();
                                dumpPerUidProxyCounts();
                                Runtime.getRuntime().gc();
                                if (Binder.sIsSystemServer) {
                                    IVivoRuntimeInit sVivoRuntimeInit = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null ? VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoRuntimeInit() : null;
                                    Log.e("Binder", "BinderProxy leak dump hprof file ....");
                                    if (sVivoRuntimeInit != null) {
                                        sVivoRuntimeInit.dumpSystemServerHprof();
                                    }
                                }
                                throw new BinderProxyMapSizeException("Binder ProxyMap has too many entries: " + totalSize + " (total), " + totalUnclearedSize + " (uncleared), " + unclearedSize() + " (uncleared after GC). BinderProxy leak?");
                            }
                            if (totalSize > (totalUnclearedSize * 3) / 2) {
                                Log.v("Binder", "BinderProxy map has many cleared entries: " + (totalSize - totalUnclearedSize) + " of " + totalSize + " are cleared");
                                return;
                            }
                            if (totalUnclearedSize >= 24920 && totalUnclearedSize < CRASH_AT_SIZE && Binder.sIsSystemServer) {
                                try {
                                    des = value.getInterfaceDescriptor();
                                    if (des == null || des.isEmpty()) {
                                        if (!value.isBinderAlive()) {
                                            des = "<proxy to dead node2>";
                                        }
                                    }
                                } catch (Throwable th) {
                                    des = "<exception during getDescriptor2>";
                                }
                                Log.e("Binder", "BinderProxy: des=" + des + " ,UID=" + Binder.getCallingUid() + " ,PID=" + Binder.getCallingPid(), new AssertionError("here").fillInStackTrace());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }

        public InterfaceCount[] getSortedInterfaceCounts(int maxToReturn) {
            ExecutorService executorService;
            Runnable runnable;
            if (maxToReturn < 0) {
                throw new IllegalArgumentException("negative interface count");
            }
            final Map<String, Integer> counts = new HashMap<>();
            final ArrayList<WeakReference<BinderProxy>> proxiesToQuery = new ArrayList<>();
            synchronized (BinderProxy.sProxyMap) {
                for (ArrayList<WeakReference<BinderProxy>> a : this.mMainIndexValues) {
                    if (a != null) {
                        proxiesToQuery.addAll(a);
                    }
                }
            }
            ExecutorService executorService2 = Executors.newSingleThreadExecutor();
            executorService2.submit(new Runnable() { // from class: android.os.BinderProxy$ProxyMap$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BinderProxy.ProxyMap.lambda$getSortedInterfaceCounts$0(proxiesToQuery, counts);
                }
            });
            try {
                executorService2.shutdown();
                boolean dumpDone = executorService2.awaitTermination(20L, TimeUnit.SECONDS);
                if (!dumpDone) {
                    Log.e("Binder", "Failed to complete binder proxy dump, dumping what we have so far.");
                }
                executorService = Executors.newSingleThreadExecutor();
                runnable = new Runnable() { // from class: android.os.BinderProxy$ProxyMap$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BinderProxy.ProxyMap.lambda$getSortedInterfaceCounts$1();
                    }
                };
            } catch (InterruptedException e) {
                executorService = Executors.newSingleThreadExecutor();
                runnable = new Runnable() { // from class: android.os.BinderProxy$ProxyMap$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BinderProxy.ProxyMap.lambda$getSortedInterfaceCounts$1();
                    }
                };
            } catch (Throwable th) {
                ExecutorService executorService3 = Executors.newSingleThreadExecutor();
                executorService3.submit(new Runnable() { // from class: android.os.BinderProxy$ProxyMap$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BinderProxy.ProxyMap.lambda$getSortedInterfaceCounts$1();
                    }
                });
                executorService3.shutdown();
                throw th;
            }
            executorService.submit(runnable);
            executorService.shutdown();
            Map.Entry<String, Integer>[] sorted = (Map.Entry[]) counts.entrySet().toArray(new Map.Entry[counts.size()]);
            Arrays.sort(sorted, new Comparator() { // from class: android.os.BinderProxy$ProxyMap$$ExternalSyntheticLambda2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((Integer) ((Map.Entry) obj2).getValue()).compareTo((Integer) ((Map.Entry) obj).getValue());
                }
            });
            int returnCount = Math.min(maxToReturn, sorted.length);
            InterfaceCount[] ifaceCounts = new InterfaceCount[returnCount];
            for (int i = 0; i < returnCount; i++) {
                ifaceCounts[i] = new InterfaceCount(sorted[i].getKey(), sorted[i].getValue().intValue());
            }
            return ifaceCounts;
        }

        static /* synthetic */ void lambda$getSortedInterfaceCounts$0(ArrayList proxiesToQuery, Map counts) {
            String key;
            if (Process.myUid() == 1000) {
                try {
                    ActivityManager.getService().enableAppFreezer(false);
                } catch (RemoteException e) {
                    Log.e("Binder", "RemoteException while disabling app freezer");
                }
            }
            Iterator it = proxiesToQuery.iterator();
            while (it.hasNext()) {
                WeakReference<BinderProxy> weakRef = (WeakReference) it.next();
                BinderProxy bp = weakRef.get();
                if (bp == null) {
                    key = "<cleared weak-ref>";
                } else {
                    try {
                        key = bp.getInterfaceDescriptor();
                        if ((key == null || key.isEmpty()) && !bp.isBinderAlive()) {
                            key = "<proxy to dead node>";
                        }
                    } catch (Throwable th) {
                        key = "<exception during getDescriptor>";
                    }
                }
                Integer i = (Integer) counts.get(key);
                if (i != null) {
                    counts.put(key, Integer.valueOf(i.intValue() + 1));
                } else {
                    counts.put(key, 1);
                }
            }
        }

        static /* synthetic */ void lambda$getSortedInterfaceCounts$1() {
            if (Process.myUid() == 1000) {
                try {
                    ActivityManager.getService().enableAppFreezer(true);
                } catch (RemoteException e) {
                    Log.e("Binder", "RemoteException while re-enabling app freezer");
                }
            }
        }

        public void dumpProxyInterfaceCounts() {
            InterfaceCount[] sorted = getSortedInterfaceCounts(10);
            Log.v("Binder", "BinderProxy descriptor histogram (top " + Integer.toString(10) + "):");
            for (int i = 0; i < sorted.length; i++) {
                Log.v("Binder", " #" + (i + 1) + ": " + sorted[i]);
            }
        }

        public void dumpPerUidProxyCounts() {
            SparseIntArray counts = BinderInternal.nGetBinderProxyPerUidCounts();
            if (counts.size() == 0) {
                return;
            }
            Log.d("Binder", "Per Uid Binder Proxy Counts:");
            for (int i = 0; i < counts.size(); i++) {
                int uid = counts.keyAt(i);
                int binderCount = counts.valueAt(i);
                Log.d("Binder", "UID : " + uid + "  count = " + binderCount);
            }
        }
    }

    public static final class InterfaceCount {
        private final int mCount;
        private final String mInterfaceName;

        InterfaceCount(String interfaceName, int count) {
            this.mInterfaceName = interfaceName;
            this.mCount = count;
        }

        public String toString() {
            return this.mInterfaceName + " x" + Integer.toString(this.mCount);
        }
    }

    public static InterfaceCount[] getSortedInterfaceCounts(int num) {
        return sProxyMap.getSortedInterfaceCounts(num);
    }

    public static int getProxyCount() {
        int size;
        synchronized (sProxyMap) {
            size = sProxyMap.size();
        }
        return size;
    }

    public static void dumpProxyDebugInfo() {
        if (Build.IS_DEBUGGABLE) {
            sProxyMap.dumpProxyInterfaceCounts();
            sProxyMap.dumpPerUidProxyCounts();
        }
    }

    private static BinderProxy getInstance(long nativeData, long iBinder) {
        synchronized (sProxyMap) {
            try {
                BinderProxy result = sProxyMap.get(iBinder);
                if (result != null) {
                    return result;
                }
                BinderProxy result2 = new BinderProxy(nativeData);
                NoImagePreloadHolder.sRegistry.registerNativeAllocation(result2, nativeData);
                sProxyMap.set(iBinder, result2);
                return result2;
            } catch (Throwable e) {
                NativeAllocationRegistry.applyFreeFunction(NoImagePreloadHolder.sNativeFinalizer, nativeData);
                throw e;
            }
        }
    }

    private BinderProxy(long nativeData) {
        this.mNativeData = nativeData;
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoPerfBigdata = vivoSystemFrameworkFactory.createVivoPerfBigdata();
        }
    }

    private static class NoImagePreloadHolder {
        public static final long sNativeFinalizer = BinderProxy.getNativeFinalizer();
        public static final NativeAllocationRegistry sRegistry = new NativeAllocationRegistry(BinderProxy.class.getClassLoader(), sNativeFinalizer, 1000);

        private NoImagePreloadHolder() {
        }
    }

    @Override // android.os.IBinder
    public IInterface queryLocalInterface(String descriptor) {
        return null;
    }

    @Override // android.os.IBinder
    public boolean transact(int code, Parcel data, Parcel reply, int flags) throws Throwable {
        Object session;
        int flags2;
        Binder.ProxyTransactListener transactListener;
        Object session2;
        Object session3;
        int flags3;
        Binder.checkParcel(this, code, data, "Unreasonably large binder buffer");
        if (this.mTransactProxy != null && this.mTransactProxy.transact(this, code, data, reply, flags)) {
            return true;
        }
        boolean warnOnBlocking = this.mWarnOnBlocking;
        if (warnOnBlocking && (flags & 1) == 0 && Binder.sWarnOnBlockingOnCurrentThread.get().booleanValue()) {
            this.mWarnOnBlocking = false;
            warnOnBlocking = false;
            if (Build.IS_USERDEBUG || Build.IS_ENG) {
                Log.wtf("Binder", "Outgoing transactions from this process must be FLAG_ONEWAY", new Throwable());
            } else {
                Log.w("Binder", "Outgoing transactions from this process must be FLAG_ONEWAY", new Throwable());
            }
        }
        boolean warnOnBlocking2 = warnOnBlocking;
        boolean tracingEnabled = Binder.isStackTrackingEnabled();
        if (tracingEnabled) {
            Throwable tr = new Throwable();
            Binder.getTransactionTracker().addTrace(tr);
            StackTraceElement stackTraceElement = tr.getStackTrace()[1];
            Trace.traceBegin(1L, stackTraceElement.getClassName() + MediaMetrics.SEPARATOR + stackTraceElement.getMethodName());
        }
        long tempPerfStarttime = SystemClock.uptimeMillis();
        long startedTime = SystemClock.uptimeNanos();
        Binder.ProxyTransactListener transactListener2 = sTransactListener;
        if (transactListener2 != null) {
            int origWorkSourceUid = Binder.getCallingWorkSourceUid();
            Object session4 = transactListener2.onTransactStarted(this, code, flags);
            int updatedWorkSourceUid = Binder.getCallingWorkSourceUid();
            if (origWorkSourceUid != updatedWorkSourceUid) {
                data.replaceCallingWorkSourceUid(updatedWorkSourceUid);
            }
            session = session4;
        } else {
            session = null;
        }
        AppOpsManager.PausedNotedAppOpsCollection prevCollection = AppOpsManager.pauseNotedAppOpsCollection();
        int flags4 = ((flags & 1) == 0 && AppOpsManager.isListeningForOpNoted()) ? flags | 2 : flags;
        try {
            boolean result = transactNative(code, data, reply, flags4);
            if (reply != null && !warnOnBlocking2) {
                try {
                    reply.addFlags(1);
                } catch (Throwable th) {
                    th = th;
                    flags2 = flags4;
                    transactListener = transactListener2;
                    session2 = session;
                    AppOpsManager.resumeNotedAppOpsCollection(prevCollection);
                    Binder.ProxyTransactListener transactListener3 = transactListener;
                    if (transactListener3 != null) {
                        session3 = session2;
                        transactListener3.onTransactEnded(session3);
                    } else {
                        session3 = session2;
                    }
                    if (this.mVivoPerfBigdata != null && this.mVivoPerfBigdata.isTraceTransact(flags2)) {
                        this.mVivoPerfBigdata.traceTransact(this, code, flags2, SystemClock.uptimeMillis() - tempPerfStarttime);
                    }
                    boolean samplingEnabled = Binder.isSamplingEnabled();
                    if (samplingEnabled && (flags2 & 1) == 0) {
                        StackTraceElement[] callStack = new Exception().getStackTrace();
                        long transactTime = (SystemClock.uptimeNanos() - startedTime) / 1000;
                        int pid = Process.myPid();
                        TransactRecordRunnable runnable = new TransactRecordRunnable(callStack, pid, transactTime);
                        BackgroundThread.getHandler().post(runnable);
                    }
                    if (tracingEnabled) {
                        Trace.traceEnd(1L);
                    }
                    throw th;
                }
            }
            AppOpsManager.resumeNotedAppOpsCollection(prevCollection);
            if (transactListener2 != null) {
                transactListener2.onTransactEnded(session);
            }
            if (this.mVivoPerfBigdata == null || !this.mVivoPerfBigdata.isTraceTransact(flags4)) {
                flags3 = flags4;
            } else {
                flags3 = flags4;
                this.mVivoPerfBigdata.traceTransact(this, code, flags4, SystemClock.uptimeMillis() - tempPerfStarttime);
            }
            boolean samplingEnabled2 = Binder.isSamplingEnabled();
            if (samplingEnabled2 && (flags3 & 1) == 0) {
                StackTraceElement[] callStack2 = new Exception().getStackTrace();
                long transactTime2 = (SystemClock.uptimeNanos() - startedTime) / 1000;
                int pid2 = Process.myPid();
                TransactRecordRunnable runnable2 = new TransactRecordRunnable(callStack2, pid2, transactTime2);
                BackgroundThread.getHandler().post(runnable2);
            }
            if (tracingEnabled) {
                Trace.traceEnd(1L);
            }
            return result;
        } catch (Throwable th2) {
            th = th2;
            flags2 = flags4;
            transactListener = transactListener2;
            session2 = session;
        }
    }

    private static class BinderTransactHelper {
        private ArrayList<ActivityManager.BinderTransactRecord> records;

        /* synthetic */ BinderTransactHelper(BinderTransactHelperIA binderTransactHelperIA) {
            this();
        }

        private BinderTransactHelper() {
            this.records = new ArrayList<>();
        }

        public static String classToShortString(String className) {
            String[] cls = className.split("\\$");
            if (cls.length > 0) {
                return cls[0];
            }
            return className;
        }

        public void addRecord(ActivityManager.BinderTransactRecord record) {
            this.records.add(record);
        }

        public int getSize() {
            return this.records.size();
        }

        public void report() {
            try {
                ActivityManager.getService().reportBinderStatsData(this.records);
            } catch (Exception e) {
                Log.e("Binder", "RemoteException while reportBinderStatsData");
            }
            clearRecords();
        }

        public void clearRecords() {
            this.records.clear();
        }
    }

    /* renamed from: android.os.BinderProxy$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Binder.enableSampling();
        }
    }

    private class TransactRecordRunnable implements Runnable {
        final StackTraceElement[] mCallStack;
        final int mPid;
        final long mTransactTime;

        TransactRecordRunnable(StackTraceElement[] callStack, int pid, long transactTime) {
            this.mCallStack = callStack;
            this.mPid = pid;
            this.mTransactTime = transactTime;
        }

        @Override // java.lang.Runnable
        public void run() {
            String methodName;
            if (this.mCallStack == null) {
                VSlog.d("Binder", "error run because call statck is null.");
                return;
            }
            StackTraceElement[] stackTraceElementArr = this.mCallStack;
            int length = stackTraceElementArr.length;
            int i = 0;
            String binderName = null;
            String methodName2 = null;
            String binderName2 = null;
            while (true) {
                if (i >= length) {
                    methodName = methodName2;
                    break;
                }
                StackTraceElement element = stackTraceElementArr[i];
                String stackString = element.toString();
                if (binderName2 == null) {
                    if (binderName != null) {
                        try {
                            stackString = stackString.substring(0, stackString.indexOf(NavigationBarInflaterView.KEY_CODE_START));
                            binderName2 = stackString.substring(0, stackString.lastIndexOf(MediaMetrics.SEPARATOR));
                            String methodName3 = stackString.substring(binderName2.length() + 1, stackString.length());
                            methodName = methodName3;
                            break;
                        } catch (Exception e) {
                            binderName2 = null;
                            methodName2 = null;
                        }
                    } else if (stackString.startsWith("android.os.BinderProxy.transact(")) {
                        binderName = 1;
                    }
                }
                i++;
            }
            if (binderName2 != null && methodName != null) {
                VSlog.d("Binder", "transact from pid = " + this.mPid + ", className = " + binderName2 + ",methodName = " + methodName + ",transactTime = " + this.mTransactTime + ",foreground = " + Binder.sForeground);
                ActivityManager.BinderTransactRecord record = new ActivityManager.BinderTransactRecord(this.mPid, binderName2, methodName, this.mTransactTime, Binder.sForeground);
                BinderProxy.mProxyTransactHelper.addRecord(record);
                if (BinderProxy.mProxyTransactHelper.getSize() >= Binder.mSampleNumber) {
                    BinderProxy.mProxyTransactHelper.report();
                    Binder.disableSampling();
                } else {
                    Binder.disableSampling();
                    BinderProxy.this.enableSampleDelay(Binder.mSampleDelay);
                }
            }
        }
    }

    public void enableSampleDelay(long delay) {
        BackgroundThread.getHandler().postDelayed(this.mEnableSampling, delay);
    }

    @Override // android.os.IBinder
    public void linkToDeath(IBinder.DeathRecipient recipient, int flags) throws RemoteException {
        linkToDeathNative(recipient, flags);
        this.mDeathRecipients.add(recipient);
    }

    @Override // android.os.IBinder
    public boolean unlinkToDeath(IBinder.DeathRecipient recipient, int flags) {
        this.mDeathRecipients.remove(recipient);
        return unlinkToDeathNative(recipient, flags);
    }

    @Override // android.os.IBinder
    public void dump(FileDescriptor fd, String[] args) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        data.writeFileDescriptor(fd);
        data.writeStringArray(args);
        try {
            transact(IBinder.DUMP_TRANSACTION, data, reply, 0);
            reply.readException();
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    @Override // android.os.IBinder
    public void dumpAsync(FileDescriptor fd, String[] args) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        data.writeFileDescriptor(fd);
        data.writeStringArray(args);
        try {
            transact(IBinder.DUMP_TRANSACTION, data, reply, 1);
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    @Override // android.os.IBinder
    public void shellCommand(FileDescriptor in, FileDescriptor out, FileDescriptor err, String[] args, ShellCallback callback, ResultReceiver resultReceiver) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        data.writeFileDescriptor(in);
        data.writeFileDescriptor(out);
        data.writeFileDescriptor(err);
        data.writeStringArray(args);
        ShellCallback.writeToParcel(callback, data);
        resultReceiver.writeToParcel(data, 0);
        try {
            transact(IBinder.SHELL_COMMAND_TRANSACTION, data, reply, 0);
            reply.readException();
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    private static void sendDeathNotice(IBinder.DeathRecipient recipient, IBinder binderProxy) {
        try {
            recipient.binderDied(binderProxy);
        } catch (RuntimeException exc) {
            Log.w("BinderNative", "Uncaught exception from death notification", exc);
        }
    }

    public void setTransactProxy(ITransactProxy proxy) {
        this.mTransactProxy = proxy;
    }

    public ITransactProxy getTransactProxy() {
        return this.mTransactProxy;
    }
}
