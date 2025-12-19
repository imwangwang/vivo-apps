package android.telephony.ims.stub;

import android.annotation.SystemApi;
import android.app.PendingIntent$$ExternalSyntheticLambda0;
import android.os.Bundle;
import android.os.FtBuild;
import android.os.RemoteException;
import android.telephony.ims.ImsUtListener;
import android.util.Log;
import com.android.ims.internal.IImsUt;
import com.android.ims.internal.IImsUtListener;
import com.android.internal.telephony.util.TelephonyUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

@SystemApi
/* loaded from: classes4.dex */
public class ImsUtImplBase {
    public static final int CALL_BARRING_ALL = 7;
    public static final int CALL_BARRING_ALL_INCOMING = 1;
    public static final int CALL_BARRING_ALL_OUTGOING = 2;
    public static final int CALL_BARRING_ANONYMOUS_INCOMING = 6;
    public static final int CALL_BARRING_INCOMING_ALL_SERVICES = 9;
    public static final int CALL_BARRING_OUTGOING_ALL_SERVICES = 8;
    public static final int CALL_BARRING_OUTGOING_INTL = 3;
    public static final int CALL_BARRING_OUTGOING_INTL_EXCL_HOME = 4;
    public static final int CALL_BARRING_SPECIFIC_INCOMING_CALLS = 10;
    public static final int CALL_BLOCKING_INCOMING_WHEN_ROAMING = 5;
    public static final int INVALID_RESULT = -1;
    private static final String TAG = "ImsUtImplBase";
    private Executor mExecutor = new PendingIntent$$ExternalSyntheticLambda0();
    private final IImsUt.Stub mServiceImpl = new AnonymousClass1();

    @Retention(RetentionPolicy.SOURCE)
    public @interface CallBarringMode {
    }

    /* renamed from: android.telephony.ims.stub.ImsUtImplBase$1, reason: invalid class name */
    class AnonymousClass1 extends IImsUt.Stub {
        private final Object mLock = new Object();
        private ImsUtListener mUtListener;

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$close$0() {
            ImsUtImplBase.this.close();
        }

        @Override // com.android.ims.internal.IImsUt
        public void close() throws RemoteException {
            executeMethodAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$close$0();
                }
            }, "close");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallBarring$1(int cbType) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallBarring(cbType));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallBarring(final int cbType) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda10
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCallBarring$1(cbType);
                }
            }, "queryCallBarring")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallForward$2(int condition, String number) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallForward(condition, number));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallForward(final int condition, final String number) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda5
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCallForward$2(condition, number);
                }
            }, "queryCallForward")).intValue();
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCFForServiceClass(final int condition, final String number, final int serviceClass) throws RemoteException {
            if (FtBuild.isQCOMPlatform()) {
                return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda12
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f$0.lambda$queryCFForServiceClass$3(condition, number, serviceClass);
                    }
                }, "queryCFForServiceClass")).intValue();
            }
            if (FtBuild.isSamsungPlatform()) {
                return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda13
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f$0.lambda$queryCFForServiceClass$4(condition, serviceClass, number);
                    }
                }, "queryCallForwardForServiceClass")).intValue();
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCFForServiceClass$3(int condition, String number, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.queryCFForServiceClass(condition, number, serviceClass));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCFForServiceClass$4(int condition, int serviceClass, String number) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallForwardForServiceClass(condition, serviceClass, number));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallWaiting$5() {
            return Integer.valueOf(ImsUtImplBase.this.queryCallWaiting());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallWaiting() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCallWaiting$5();
                }
            }, "queryCallWaiting")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCLIR$6() {
            return Integer.valueOf(ImsUtImplBase.this.queryCLIR());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCLIR() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda3
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCLIR$6();
                }
            }, "queryCLIR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCLIP$7() {
            return Integer.valueOf(ImsUtImplBase.this.queryCLIP());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCLIP() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda2
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCLIP$7();
                }
            }, "queryCLIP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCOLR$8() {
            return Integer.valueOf(ImsUtImplBase.this.queryCOLR());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCOLR() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda11
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCOLR$8();
                }
            }, "queryCOLR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCOLP$9() {
            return Integer.valueOf(ImsUtImplBase.this.queryCOLP());
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCOLP() throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCOLP$9();
                }
            }, "queryCOLP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$transact$10(Bundle ssInfo) {
            return Integer.valueOf(ImsUtImplBase.this.transact(ssInfo));
        }

        @Override // com.android.ims.internal.IImsUt
        public int transact(final Bundle ssInfo) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda19
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$transact$10(ssInfo);
                }
            }, "transact")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarring$11(int cbType, int action, String[] barrList) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarring(cbType, action, barrList));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarring(final int cbType, final int action, final String[] barrList) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda9
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallBarring$11(cbType, action, barrList);
                }
            }, "updateCallBarring")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallForward$12(int action, int condition, String number, int serviceClass, int timeSeconds) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallForward(action, condition, number, serviceClass, timeSeconds));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallForward(final int action, final int condition, final String number, final int serviceClass, final int timeSeconds) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda20
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallForward$12(action, condition, number, serviceClass, timeSeconds);
                }
            }, "updateCallForward")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallWaiting$13(boolean enable, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallWaiting(enable, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallWaiting(final boolean enable, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda21
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallWaiting$13(enable, serviceClass);
                }
            }, "updateCallWaiting")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCLIR$14(int clirMode) {
            return Integer.valueOf(ImsUtImplBase.this.updateCLIR(clirMode));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCLIR(final int clirMode) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCLIR$14(clirMode);
                }
            }, "updateCLIR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCLIP$15(boolean enable) {
            return Integer.valueOf(ImsUtImplBase.this.updateCLIP(enable));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCLIP(final boolean enable) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda26
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCLIP$15(enable);
                }
            }, "updateCLIP")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCOLR$16(int presentation) {
            return Integer.valueOf(ImsUtImplBase.this.updateCOLR(presentation));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCOLR(final int presentation) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda15
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCOLR$16(presentation);
                }
            }, "updateCOLR")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCOLP$17(boolean enable) {
            return Integer.valueOf(ImsUtImplBase.this.updateCOLP(enable));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCOLP(final boolean enable) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda16
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCOLP$17(enable);
                }
            }, "updateCOLP")).intValue();
        }

        @Override // com.android.ims.internal.IImsUt
        public void setListener(final IImsUtListener listener) throws RemoteException {
            executeMethodAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setListener$18(listener);
                }
            }, "setListener");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setListener$18(IImsUtListener listener) {
            if (this.mUtListener != null && !this.mUtListener.getListenerInterface().asBinder().isBinderAlive()) {
                Log.w(ImsUtImplBase.TAG, "setListener: discarding dead Binder");
                this.mUtListener = null;
            }
            if (this.mUtListener != null && listener != null && Objects.equals(this.mUtListener.getListenerInterface().asBinder(), listener.asBinder())) {
                return;
            }
            if (listener == null) {
                this.mUtListener = null;
            } else if (listener != null && this.mUtListener == null) {
                this.mUtListener = new ImsUtListener(listener);
            } else {
                Log.w(ImsUtImplBase.TAG, "setListener is being called when there is already an active listener");
                this.mUtListener = new ImsUtListener(listener);
            }
            ImsUtImplBase.this.setListener(this.mUtListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallBarringForServiceClass$19(int cbType, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallBarringForServiceClass(cbType, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallBarringForServiceClass(final int cbType, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda25
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCallBarringForServiceClass$19(cbType, serviceClass);
                }
            }, "queryCallBarringForServiceClass")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarringForServiceClass$20(int cbType, int action, String[] barrList, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarringForServiceClass(cbType, action, barrList, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarringForServiceClass(final int cbType, final int action, final String[] barrList, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda22
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallBarringForServiceClass$20(cbType, action, barrList, serviceClass);
                }
            }, "updateCallBarringForServiceClass")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallBarringWithPassword$21(int cbType, int action, String[] barrList, int serviceClass, String password) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallBarringWithPassword(cbType, action, barrList, serviceClass, password));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallBarringWithPassword(final int cbType, final int action, final String[] barrList, final int serviceClass, final String password) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallBarringWithPassword$21(cbType, action, barrList, serviceClass, password);
                }
            }, "updateCallBarringWithPassword")).intValue();
        }

        private void executeMethodAsync(final Runnable r, String errorLogName) throws RemoteException {
            try {
                CompletableFuture.runAsync(new Runnable() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda23
                    @Override // java.lang.Runnable
                    public final void run() {
                        TelephonyUtils.runWithCleanCallingIdentity(r);
                    }
                }, ImsUtImplBase.this.mExecutor).join();
            } catch (CancellationException | CompletionException e) {
                Log.w(ImsUtImplBase.TAG, "ImsUtImplBase Binder - " + errorLogName + " exception: " + e.getMessage());
                throw new RemoteException(e.getMessage());
            }
        }

        private <T> T executeMethodAsyncForResult(final Supplier<T> r, String errorLogName) throws RemoteException {
            CompletableFuture<T> future = CompletableFuture.supplyAsync(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda24
                @Override // java.util.function.Supplier
                public final Object get() {
                    return TelephonyUtils.runWithCleanCallingIdentity(r);
                }
            }, ImsUtImplBase.this.mExecutor);
            try {
                return future.get();
            } catch (InterruptedException | ExecutionException e) {
                Log.w(ImsUtImplBase.TAG, "ImsUtImplBase Binder - " + errorLogName + " exception: " + e.getMessage());
                throw new RemoteException(e.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$isSupportCFT$24() {
            return Boolean.valueOf(ImsUtImplBase.this.isSupportCFT());
        }

        @Override // com.android.ims.internal.IImsUt
        public boolean isSupportCFT() throws RemoteException {
            return ((Boolean) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda17
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$isSupportCFT$24();
                }
            }, "isSupportCFT")).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$queryCallForwardUncondTimer$25(int condition, int serviceClass) {
            return Integer.valueOf(ImsUtImplBase.this.queryCallForwardWithPeriodOption(condition, serviceClass));
        }

        @Override // com.android.ims.internal.IImsUt
        public int queryCallForwardUncondTimer(final int condition, final int serviceClass) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$queryCallForwardUncondTimer$25(condition, serviceClass);
                }
            }, "queryCallForwardWithPeriodOption")).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Integer lambda$updateCallForwardUncondTimer$26(int action, int condition, String number, int serviceClass, int timeSeconds, int startHour, int startMinute, int endHour, int endMinute) {
            return Integer.valueOf(ImsUtImplBase.this.updateCallForwardWithPeriodOption(action, condition, number, serviceClass, timeSeconds, startHour, startMinute, endHour, endMinute));
        }

        @Override // com.android.ims.internal.IImsUt
        public int updateCallForwardUncondTimer(final int action, final int condition, final String number, final int serviceClass, final int timeSeconds, final int startHour, final int startMinute, final int endHour, final int endMinute) throws RemoteException {
            return ((Integer) executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.stub.ImsUtImplBase$1$$ExternalSyntheticLambda14
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$updateCallForwardUncondTimer$26(action, condition, number, serviceClass, timeSeconds, startHour, startMinute, endHour, endMinute);
                }
            }, "updateCallForwardWithPeriodOption")).intValue();
        }
    }

    public void close() {
    }

    public int queryCallBarring(int cbType) {
        return -1;
    }

    public int queryCallBarringForServiceClass(int cbType, int serviceClass) {
        return -1;
    }

    public int queryCallForward(int condition, String number) {
        return -1;
    }

    public int queryCallWaiting() {
        return -1;
    }

    public int queryCLIR() {
        return queryClir();
    }

    public int queryCLIP() {
        return queryClip();
    }

    public int queryCOLR() {
        return queryColr();
    }

    public int queryCOLP() {
        return queryColp();
    }

    public int queryClir() {
        return -1;
    }

    public int queryClip() {
        return -1;
    }

    public int queryColr() {
        return -1;
    }

    public int queryColp() {
        return -1;
    }

    public int transact(Bundle ssInfo) {
        return -1;
    }

    public int updateCallBarring(int cbType, int action, String[] barrList) {
        return -1;
    }

    public int updateCallBarringForServiceClass(int cbType, int action, String[] barrList, int serviceClass) {
        return -1;
    }

    public int updateCallBarringWithPassword(int cbType, int action, String[] barrList, int serviceClass, String password) {
        return -1;
    }

    public int updateCallForward(int action, int condition, String number, int serviceClass, int timeSeconds) {
        return 0;
    }

    public int updateCallWaiting(boolean enable, int serviceClass) {
        return -1;
    }

    public int updateCLIR(int clirMode) {
        return updateClir(clirMode);
    }

    public int updateCLIP(boolean enable) {
        return updateClip(enable);
    }

    public int updateCOLR(int presentation) {
        return updateColr(presentation);
    }

    public int updateCOLP(boolean enable) {
        return updateColp(enable);
    }

    public int updateClir(int clirMode) {
        return -1;
    }

    public int updateClip(boolean enable) {
        return -1;
    }

    public int updateColr(int presentation) {
        return -1;
    }

    public int updateColp(boolean enable) {
        return -1;
    }

    public void setListener(ImsUtListener listener) {
    }

    public IImsUt getInterface() {
        return this.mServiceImpl;
    }

    public final void setDefaultExecutor(Executor executor) {
        this.mExecutor = executor;
    }

    public int queryCFForServiceClass(int condition, String number, int serviceClass) {
        return -1;
    }

    public int queryCallForwardForServiceClass(int condition, int serviceClass, String number) {
        return -1;
    }

    public boolean isSupportCFT() {
        return false;
    }

    public int queryCallForwardWithPeriodOption(int condition, int serviceClass) {
        return -1;
    }

    public int updateCallForwardWithPeriodOption(int action, int condition, String number, int serviceClass, int timeSeconds, int startHour, int startMinute, int endHour, int endMinute) {
        return -1;
    }
}
