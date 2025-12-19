package android.telephony.ims;

import android.annotation.SystemApi;
import android.app.PendingIntent$$ExternalSyntheticLambda0;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.telephony.ims.aidl.IImsConfig;
import android.telephony.ims.aidl.IImsMmTelFeature;
import android.telephony.ims.aidl.IImsRcsFeature;
import android.telephony.ims.aidl.IImsRegistration;
import android.telephony.ims.aidl.IImsServiceController;
import android.telephony.ims.aidl.IImsServiceControllerListener;
import android.telephony.ims.aidl.ISipTransport;
import android.telephony.ims.feature.ImsFeature;
import android.telephony.ims.feature.MmTelFeature;
import android.telephony.ims.feature.RcsFeature;
import android.telephony.ims.stub.ImsConfigImplBase;
import android.telephony.ims.stub.ImsFeatureConfiguration;
import android.telephony.ims.stub.ImsRegistrationImplBase;
import android.telephony.ims.stub.SipTransportImplBase;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.android.ims.internal.IImsFeatureStatusCallback;
import com.android.internal.telephony.util.TelephonyUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

@SystemApi
/* loaded from: classes3.dex */
public class ImsService extends Service {
    public static final long CAPABILITY_EMERGENCY_OVER_MMTEL = 1;
    public static final long CAPABILITY_SIP_DELEGATE_CREATION = 2;
    public static final long CAPABILITY_SUPPORTS_SIMULTANEOUS_CALLING = 8;
    public static final long CAPABILITY_TERMINAL_BASED_CALL_WAITING = 4;
    private static final String LOG_TAG = "ImsService";
    public static final String SERVICE_INTERFACE = "android.telephony.ims.ImsService";
    private Executor mExecutor;
    private IImsServiceControllerListener mListener;
    public static final long CAPABILITY_MAX_INDEX = Long.numberOfTrailingZeros(8);
    private static final Map<Long, String> CAPABILITIES_LOG_MAP = Map.of(1L, "EMERGENCY_OVER_MMTEL", 2L, "SIP_DELEGATE_CREATION", 4L, "TERMINAL_BASED_CALL_WAITING", 8L, "SIMULTANEOUS_CALLING");
    private final SparseArray<SparseArray<ImsFeature>> mFeaturesBySlot = new SparseArray<>();
    private final SparseArray<SparseBooleanArray> mCreateImsFeatureWithSlotIdFlagMap = new SparseArray<>();
    private final Object mListenerLock = new Object();
    private final Object mExecutorLock = new Object();
    protected final IBinder mImsServiceController = new AnonymousClass1();
    private final IBinder.DeathRecipient mDeathRecipient = new AnonymousClass2();

    @Retention(RetentionPolicy.SOURCE)
    public @interface ImsServiceCapability {
    }

    public static class Listener extends IImsServiceControllerListener.Stub {
        @Override // android.telephony.ims.aidl.IImsServiceControllerListener
        public void onUpdateSupportedImsFeatures(ImsFeatureConfiguration c) {
        }
    }

    /* renamed from: android.telephony.ims.ImsService$1 */
    class AnonymousClass1 extends IImsServiceController.Stub {
        AnonymousClass1() {
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0049 A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:35:0x0007, B:37:0x0010, B:39:0x0020, B:42:0x0035, B:43:0x003c, B:45:0x0049, B:46:0x0056, B:48:0x0058, B:52:0x0082, B:51:0x0075), top: B:57:0x0007, inners: #1, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.telephony.ims.aidl.IImsServiceController
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void setListener(android.telephony.ims.aidl.IImsServiceControllerListener r6) {
            /*
                r5 = this;
                android.telephony.ims.ImsService r0 = android.telephony.ims.ImsService.this
                java.lang.Object r0 = android.telephony.ims.ImsService.m4703$$Nest$fgetmListenerLock(r0)
                monitor-enter(r0)
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.aidl.IImsServiceControllerListener r1 = android.telephony.ims.ImsService.m4702$$Nest$fgetmListener(r1)     // Catch: java.lang.Throwable -> L84
                r2 = 0
                if (r1 == 0) goto L3c
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.aidl.IImsServiceControllerListener r1 = android.telephony.ims.ImsService.m4702$$Nest$fgetmListener(r1)     // Catch: java.lang.Throwable -> L84
                android.os.IBinder r1 = r1.asBinder()     // Catch: java.lang.Throwable -> L84
                boolean r1 = r1.isBinderAlive()     // Catch: java.lang.Throwable -> L84
                if (r1 == 0) goto L3c
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                android.telephony.ims.aidl.IImsServiceControllerListener r1 = android.telephony.ims.ImsService.m4702$$Nest$fgetmListener(r1)     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                android.os.IBinder r1 = r1.asBinder()     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                android.telephony.ims.ImsService r3 = android.telephony.ims.ImsService.this     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                android.os.IBinder$DeathRecipient r3 = android.telephony.ims.ImsService.m4701$$Nest$fgetmDeathRecipient(r3)     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                r1.unlinkToDeath(r3, r2)     // Catch: java.util.NoSuchElementException -> L34 java.lang.Throwable -> L84
                goto L3c
            L34:
                r1 = move-exception
                java.lang.String r3 = "ImsService"
                java.lang.String r4 = "IImsServiceControllerListener does not exist"
                android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L84
            L3c:
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.ImsService.m4704$$Nest$fputmListener(r1, r6)     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.aidl.IImsServiceControllerListener r1 = android.telephony.ims.ImsService.m4702$$Nest$fgetmListener(r1)     // Catch: java.lang.Throwable -> L84
                if (r1 != 0) goto L58
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.ImsService$1$$ExternalSyntheticLambda10 r2 = new android.telephony.ims.ImsService$1$$ExternalSyntheticLambda10     // Catch: java.lang.Throwable -> L84
                r2.<init>()     // Catch: java.lang.Throwable -> L84
                java.lang.String r3 = "releaseResource"
                android.telephony.ims.ImsService.m4709$$Nest$mexecuteMethodAsync(r1, r2, r3)     // Catch: java.lang.Throwable -> L84
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
                return
            L58:
                android.telephony.ims.ImsService r1 = android.telephony.ims.ImsService.this     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                android.telephony.ims.aidl.IImsServiceControllerListener r1 = android.telephony.ims.ImsService.m4702$$Nest$fgetmListener(r1)     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                android.os.IBinder r1 = r1.asBinder()     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                android.telephony.ims.ImsService r3 = android.telephony.ims.ImsService.this     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                android.os.IBinder$DeathRecipient r3 = android.telephony.ims.ImsService.m4701$$Nest$fgetmDeathRecipient(r3)     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                r1.linkToDeath(r3, r2)     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                java.lang.String r1 = "ImsService"
                java.lang.String r2 = "setListener: register linkToDeath"
                android.util.Log.i(r1, r2)     // Catch: android.os.RemoteException -> L74 java.lang.Throwable -> L84
                goto L82
            L74:
                r1 = move-exception
                android.telephony.ims.ImsService r2 = android.telephony.ims.ImsService.this     // Catch: java.lang.Throwable -> L84
                android.telephony.ims.ImsService$1$$ExternalSyntheticLambda11 r3 = new android.telephony.ims.ImsService$1$$ExternalSyntheticLambda11     // Catch: java.lang.Throwable -> L84
                r3.<init>()     // Catch: java.lang.Throwable -> L84
                java.lang.String r4 = "releaseResource"
                android.telephony.ims.ImsService.m4709$$Nest$mexecuteMethodAsync(r2, r3, r4)     // Catch: java.lang.Throwable -> L84
            L82:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
                return
            L84:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.telephony.ims.ImsService.AnonymousClass1.setListener(android.telephony.ims.aidl.IImsServiceControllerListener):void");
        }

        public /* synthetic */ void lambda$setListener$0() {
            ImsService.this.releaseResource();
        }

        public /* synthetic */ void lambda$setListener$1() {
            ImsService.this.releaseResource();
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public IImsMmTelFeature createMmTelFeature(final int slotId, final int subId) {
            MmTelFeature f = (MmTelFeature) ImsService.this.getImsFeature(slotId, 1);
            if (f == null) {
                return (IImsMmTelFeature) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda0
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f$0.lambda$createMmTelFeature$2(slotId, subId);
                    }
                }, "createMmTelFeature");
            }
            return f.getBinder();
        }

        public /* synthetic */ IImsMmTelFeature lambda$createMmTelFeature$2(int slotId, int subId) {
            return ImsService.this.createMmTelFeatureInternal(slotId, subId);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public IImsMmTelFeature createEmergencyOnlyMmTelFeature(final int slotId) {
            MmTelFeature f = (MmTelFeature) ImsService.this.getImsFeature(slotId, 1);
            if (f == null) {
                return (IImsMmTelFeature) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda12
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f$0.lambda$createEmergencyOnlyMmTelFeature$3(slotId);
                    }
                }, "createEmergencyOnlyMmTelFeature");
            }
            return f.getBinder();
        }

        public /* synthetic */ IImsMmTelFeature lambda$createEmergencyOnlyMmTelFeature$3(int slotId) {
            return ImsService.this.createEmergencyOnlyMmTelFeatureInternal(slotId);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public IImsRcsFeature createRcsFeature(final int slotId, final int subId) {
            RcsFeature f = (RcsFeature) ImsService.this.getImsFeature(slotId, 2);
            if (f == null) {
                return (IImsRcsFeature) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda15
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f$0.lambda$createRcsFeature$4(slotId, subId);
                    }
                }, "createRcsFeature");
            }
            return f.getBinder();
        }

        public /* synthetic */ IImsRcsFeature lambda$createRcsFeature$4(int slotId, int subId) {
            return ImsService.this.createRcsFeatureInternal(slotId, subId);
        }

        public /* synthetic */ void lambda$addFeatureStatusCallback$5(int slotId, int featureType, IImsFeatureStatusCallback c) {
            ImsService.this.addImsFeatureStatusCallback(slotId, featureType, c);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void addFeatureStatusCallback(final int slotId, final int featureType, final IImsFeatureStatusCallback c) {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$addFeatureStatusCallback$5(slotId, featureType, c);
                }
            }, "addFeatureStatusCallback");
        }

        public /* synthetic */ void lambda$removeFeatureStatusCallback$6(int slotId, int featureType, IImsFeatureStatusCallback c) {
            ImsService.this.removeImsFeatureStatusCallback(slotId, featureType, c);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void removeFeatureStatusCallback(final int slotId, final int featureType, final IImsFeatureStatusCallback c) {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$removeFeatureStatusCallback$6(slotId, featureType, c);
                }
            }, "removeFeatureStatusCallback");
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void removeImsFeature(final int slotId, final int featureType, boolean changeSubId) {
            if (changeSubId && ImsService.this.isImsFeatureCreatedForSlot(slotId, featureType)) {
                Log.w(ImsService.LOG_TAG, "Do not remove Ims feature for compatibility");
                ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$removeImsFeature$7(slotId);
                    }
                }, "notifySubscriptionRemoved");
            } else {
                ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$removeImsFeature$8(slotId, featureType);
                    }
                }, "removeImsFeature");
                ImsService.this.setImsFeatureCreatedForSlot(slotId, featureType, false);
            }
        }

        public /* synthetic */ void lambda$removeImsFeature$7(int slotId) {
            ImsService.this.notifySubscriptionRemoved(slotId);
        }

        public /* synthetic */ void lambda$removeImsFeature$8(int slotId, int featureType) {
            ImsService.this.removeImsFeature(slotId, featureType);
        }

        public /* synthetic */ ImsFeatureConfiguration lambda$querySupportedImsFeatures$9() {
            return ImsService.this.querySupportedImsFeatures();
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public ImsFeatureConfiguration querySupportedImsFeatures() {
            return (ImsFeatureConfiguration) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda13
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$querySupportedImsFeatures$9();
                }
            }, "ImsFeatureConfiguration");
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public long getImsServiceCapabilities() {
            return ((Long) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$getImsServiceCapabilities$10();
                }
            }, "getImsServiceCapabilities")).longValue();
        }

        public /* synthetic */ Long lambda$getImsServiceCapabilities$10() {
            long caps = ImsService.this.getImsServiceCapabilities();
            long sanitizedCaps = ImsService.sanitizeCapabilities(caps);
            if (caps != sanitizedCaps) {
                Log.w(ImsService.LOG_TAG, "removing invalid bits from field: 0x" + Long.toHexString(caps ^ sanitizedCaps));
            }
            return Long.valueOf(sanitizedCaps);
        }

        public /* synthetic */ void lambda$notifyImsServiceReadyForFeatureCreation$11() {
            ImsService.this.readyForFeatureCreation();
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void notifyImsServiceReadyForFeatureCreation() {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notifyImsServiceReadyForFeatureCreation$11();
                }
            }, "notifyImsServiceReadyForFeatureCreation");
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public IImsConfig getConfig(final int slotId, final int subId) {
            return (IImsConfig) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda14
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$getConfig$12(slotId, subId);
                }
            }, "getConfig");
        }

        public /* synthetic */ IImsConfig lambda$getConfig$12(int slotId, int subId) {
            ImsConfigImplBase c = ImsService.this.getConfigForSubscription(slotId, subId);
            if (c != null) {
                c.setDefaultExecutor(ImsService.this.getCachedExecutor());
                return c.getIImsConfig();
            }
            return null;
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public IImsRegistration getRegistration(final int slotId, final int subId) {
            return (IImsRegistration) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda16
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$getRegistration$13(slotId, subId);
                }
            }, "getRegistration");
        }

        public /* synthetic */ IImsRegistration lambda$getRegistration$13(int slotId, int subId) {
            ImsRegistrationImplBase r = ImsService.this.getRegistrationForSubscription(slotId, subId);
            if (r != null) {
                r.setDefaultExecutor(ImsService.this.getCachedExecutor());
                return r.getBinder();
            }
            return null;
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public ISipTransport getSipTransport(final int slotId) {
            return (ISipTransport) ImsService.this.executeMethodAsyncForResult(new Supplier() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.f$0.lambda$getSipTransport$14(slotId);
                }
            }, "getSipTransport");
        }

        public /* synthetic */ ISipTransport lambda$getSipTransport$14(int slotId) {
            SipTransportImplBase s = ImsService.this.getSipTransport(slotId);
            if (s != null) {
                s.setDefaultExecutor(ImsService.this.getCachedExecutor());
                return s.getBinder();
            }
            return null;
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void enableIms(final int slotId, final int subId) {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$enableIms$15(slotId, subId);
                }
            }, "enableIms");
        }

        public /* synthetic */ void lambda$enableIms$15(int slotId, int subId) {
            ImsService.this.enableImsForSubscription(slotId, subId);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void disableIms(final int slotId, final int subId) {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$disableIms$16(slotId, subId);
                }
            }, "disableIms");
        }

        public /* synthetic */ void lambda$disableIms$16(int slotId, int subId) {
            ImsService.this.disableImsForSubscription(slotId, subId);
        }

        @Override // android.telephony.ims.aidl.IImsServiceController
        public void resetIms(final int slotId, final int subId) {
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$1$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$resetIms$17(slotId, subId);
                }
            }, "resetIms");
        }

        public /* synthetic */ void lambda$resetIms$17(int slotId, int subId) {
            ImsService.this.resetImsInternal(slotId, subId);
        }
    }

    /* renamed from: android.telephony.ims.ImsService$2 */
    class AnonymousClass2 implements IBinder.DeathRecipient {
        AnonymousClass2() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.w(ImsService.LOG_TAG, "IImsServiceControllerListener binder to framework has died. Cleaning up");
            ImsService.this.executeMethodAsync(new Runnable() { // from class: android.telephony.ims.ImsService$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$binderDied$0();
                }
            }, "releaseResource");
        }

        public /* synthetic */ void lambda$binderDied$0() {
            ImsService.this.releaseResource();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (SERVICE_INTERFACE.equals(intent.getAction())) {
            Log.i(LOG_TAG, "ImsService Bound.");
            return this.mImsServiceController;
        }
        return null;
    }

    public Executor getCachedExecutor() {
        Executor e;
        synchronized (this.mExecutorLock) {
            if (this.mExecutor == null) {
                Executor e2 = getExecutor();
                this.mExecutor = e2 != null ? e2 : new PendingIntent$$ExternalSyntheticLambda0();
            }
            e = this.mExecutor;
        }
        return e;
    }

    public IImsMmTelFeature createMmTelFeatureInternal(int slotId, int subscriptionId) {
        MmTelFeature f = createMmTelFeatureForSubscription(slotId, subscriptionId);
        if (f != null) {
            setupFeature(f, slotId, 1);
            f.setDefaultExecutor(getCachedExecutor());
            return f.getBinder();
        }
        Log.e(LOG_TAG, "createMmTelFeatureInternal: null feature returned.");
        return null;
    }

    public IImsMmTelFeature createEmergencyOnlyMmTelFeatureInternal(int slotId) {
        MmTelFeature f = createEmergencyOnlyMmTelFeature(slotId);
        if (f != null) {
            setupFeature(f, slotId, 1);
            f.setDefaultExecutor(getCachedExecutor());
            return f.getBinder();
        }
        Log.e(LOG_TAG, "createEmergencyOnlyMmTelFeatureInternal: null feature returned.");
        return null;
    }

    public IImsRcsFeature createRcsFeatureInternal(int slotId, int subId) {
        RcsFeature f = createRcsFeatureForSubscription(slotId, subId);
        if (f != null) {
            f.setDefaultExecutor(getCachedExecutor());
            setupFeature(f, slotId, 2);
            return f.getBinder();
        }
        Log.e(LOG_TAG, "createRcsFeatureInternal: null feature returned.");
        return null;
    }

    private void setupFeature(ImsFeature f, int slotId, int featureType) {
        f.initialize(this, slotId);
        addImsFeature(slotId, featureType, f);
    }

    public void addImsFeatureStatusCallback(int slotId, int featureType, IImsFeatureStatusCallback c) {
        synchronized (this.mFeaturesBySlot) {
            SparseArray<ImsFeature> features = this.mFeaturesBySlot.get(slotId);
            if (features == null) {
                Log.w(LOG_TAG, "Can not add ImsFeatureStatusCallback - no features on slot " + slotId);
                return;
            }
            ImsFeature f = features.get(featureType);
            if (f != null) {
                f.addImsFeatureStatusCallback(c);
            }
        }
    }

    public void removeImsFeatureStatusCallback(int slotId, int featureType, IImsFeatureStatusCallback c) {
        synchronized (this.mFeaturesBySlot) {
            SparseArray<ImsFeature> features = this.mFeaturesBySlot.get(slotId);
            if (features == null) {
                Log.w(LOG_TAG, "Can not remove ImsFeatureStatusCallback - no features on slot " + slotId);
                return;
            }
            ImsFeature f = features.get(featureType);
            if (f != null) {
                f.removeImsFeatureStatusCallback(c);
            }
        }
    }

    private void addImsFeature(int slotId, int featureType, ImsFeature f) {
        synchronized (this.mFeaturesBySlot) {
            SparseArray<ImsFeature> features = this.mFeaturesBySlot.get(slotId);
            if (features == null) {
                features = new SparseArray<>();
                this.mFeaturesBySlot.put(slotId, features);
            }
            features.put(featureType, f);
        }
    }

    public void removeImsFeature(int slotId, int featureType) {
        notifySubscriptionRemoved(slotId);
        synchronized (this.mFeaturesBySlot) {
            SparseArray<ImsFeature> features = this.mFeaturesBySlot.get(slotId);
            if (features == null) {
                Log.w(LOG_TAG, "Can not remove ImsFeature. No ImsFeatures exist on slot " + slotId);
                return;
            }
            ImsFeature f = features.get(featureType);
            if (f == null) {
                Log.w(LOG_TAG, "Can not remove ImsFeature. No feature with type " + featureType + " exists on slot " + slotId);
            } else {
                f.onFeatureRemoved();
                features.remove(featureType);
            }
        }
    }

    public ImsFeature getImsFeature(int slotId, int featureType) {
        synchronized (this.mFeaturesBySlot) {
            SparseArray<ImsFeature> features = this.mFeaturesBySlot.get(slotId);
            if (features == null) {
                return null;
            }
            return features.get(featureType);
        }
    }

    public void setImsFeatureCreatedForSlot(int slotId, int featureType, boolean createdForSlot) {
        synchronized (this.mCreateImsFeatureWithSlotIdFlagMap) {
            getImsFeatureCreatedForSlot(slotId).put(featureType, createdForSlot);
        }
    }

    public boolean isImsFeatureCreatedForSlot(int slotId, int featureType) {
        boolean z;
        synchronized (this.mCreateImsFeatureWithSlotIdFlagMap) {
            z = getImsFeatureCreatedForSlot(slotId).get(featureType);
        }
        return z;
    }

    private SparseBooleanArray getImsFeatureCreatedForSlot(int slotId) {
        SparseBooleanArray createFlag = this.mCreateImsFeatureWithSlotIdFlagMap.get(slotId);
        if (createFlag == null) {
            SparseBooleanArray createFlag2 = new SparseBooleanArray();
            this.mCreateImsFeatureWithSlotIdFlagMap.put(slotId, createFlag2);
            return createFlag2;
        }
        return createFlag;
    }

    public void releaseResource() {
        Log.w(LOG_TAG, "cleaning up features");
        synchronized (this.mFeaturesBySlot) {
            for (int i = 0; i < this.mFeaturesBySlot.size(); i++) {
                SparseArray<ImsFeature> features = this.mFeaturesBySlot.valueAt(i);
                if (features != null) {
                    for (int index = 0; index < features.size(); index++) {
                        ImsFeature imsFeature = features.valueAt(index);
                        if (imsFeature != null) {
                            imsFeature.onFeatureRemoved();
                        }
                    }
                    features.clear();
                }
            }
            this.mFeaturesBySlot.clear();
        }
    }

    public void executeMethodAsync(final Runnable r, String errorLogName) {
        try {
            CompletableFuture.runAsync(new Runnable() { // from class: android.telephony.ims.ImsService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyUtils.runWithCleanCallingIdentity(r);
                }
            }, getCachedExecutor()).join();
        } catch (CancellationException | CompletionException e) {
            Log.w(LOG_TAG, "ImsService Binder - " + errorLogName + " exception: " + e.getMessage());
        }
    }

    public <T> T executeMethodAsyncForResult(final Supplier<T> r, String errorLogName) {
        CompletableFuture<T> future = CompletableFuture.supplyAsync(new Supplier() { // from class: android.telephony.ims.ImsService$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                return TelephonyUtils.runWithCleanCallingIdentity(r);
            }
        }, getCachedExecutor());
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            Log.w(LOG_TAG, "ImsService Binder - " + errorLogName + " exception: " + e.getMessage());
            return null;
        }
    }

    public void resetImsInternal(int slotId, int subId) {
        try {
            resetIms(slotId);
        } catch (UnsupportedOperationException e) {
            disableImsForSubscription(slotId, subId);
        }
    }

    public ImsFeatureConfiguration querySupportedImsFeatures() {
        return new ImsFeatureConfiguration();
    }

    public final void onUpdateSupportedImsFeatures(ImsFeatureConfiguration c) throws RemoteException {
        IImsServiceControllerListener l;
        synchronized (this.mListenerLock) {
            if (this.mListener == null) {
                throw new IllegalStateException("Framework is not ready");
            }
            l = this.mListener;
        }
        l.onUpdateSupportedImsFeatures(c);
    }

    public long getImsServiceCapabilities() {
        return 0L;
    }

    public void readyForFeatureCreation() {
    }

    public void enableImsForSubscription(int slotId, int subscriptionId) {
        enableIms(slotId);
    }

    public void disableImsForSubscription(int slotId, int subscriptionId) {
        disableIms(slotId);
    }

    public void notifySubscriptionRemoved(int slotId) {
        ImsRegistrationImplBase registrationImplBase = getRegistration(slotId);
        if (registrationImplBase != null) {
            registrationImplBase.clearRegistrationCache();
        }
        ImsConfigImplBase imsConfigImplBase = getConfig(slotId);
        if (imsConfigImplBase != null) {
            imsConfigImplBase.clearConfigurationCache();
        }
    }

    @Deprecated
    public void enableIms(int slotId) {
    }

    @Deprecated
    public void disableIms(int slotId) {
    }

    public void resetIms(int slotId) {
        throw new UnsupportedOperationException();
    }

    public MmTelFeature createMmTelFeatureForSubscription(int slotId, int subscriptionId) {
        setImsFeatureCreatedForSlot(slotId, 1, true);
        return createMmTelFeature(slotId);
    }

    public RcsFeature createRcsFeatureForSubscription(int slotId, int subscriptionId) {
        setImsFeatureCreatedForSlot(slotId, 2, true);
        return createRcsFeature(slotId);
    }

    public MmTelFeature createEmergencyOnlyMmTelFeature(int slotId) {
        setImsFeatureCreatedForSlot(slotId, 1, true);
        return createMmTelFeature(slotId);
    }

    @Deprecated
    public MmTelFeature createMmTelFeature(int slotId) {
        return null;
    }

    @Deprecated
    public RcsFeature createRcsFeature(int slotId) {
        return null;
    }

    public ImsConfigImplBase getConfigForSubscription(int slotId, int subscriptionId) {
        return getConfig(slotId);
    }

    public ImsRegistrationImplBase getRegistrationForSubscription(int slotId, int subscriptionId) {
        return getRegistration(slotId);
    }

    @Deprecated
    public ImsConfigImplBase getConfig(int slotId) {
        return new ImsConfigImplBase();
    }

    @Deprecated
    public ImsRegistrationImplBase getRegistration(int slotId) {
        return new ImsRegistrationImplBase();
    }

    public SipTransportImplBase getSipTransport(int slotId) {
        return null;
    }

    public static long sanitizeCapabilities(long caps) {
        long filter = (-1) << ((int) (CAPABILITY_MAX_INDEX + 1));
        return caps & (~filter) & (-2);
    }

    public static String getCapabilitiesString(long caps) {
        StringBuffer result = new StringBuffer();
        result.append("capabilities={ ");
        long filter = -1;
        for (long i = 0; (caps & filter) != 0 && i <= 63; i++) {
            long bitToCheck = 1 << ((int) i);
            if ((caps & bitToCheck) != 0) {
                result.append(CAPABILITIES_LOG_MAP.getOrDefault(Long.valueOf(bitToCheck), bitToCheck + "?"));
                result.append(" ");
            }
            filter <<= 1;
        }
        result.append("}");
        return result.toString();
    }

    public Executor getExecutor() {
        return new PendingIntent$$ExternalSyntheticLambda0();
    }
}
