package android.telephony.mbms;

import android.os.Binder;
import android.telephony.mbms.IMbmsGroupCallSessionCallback;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class InternalGroupCallSessionCallback extends IMbmsGroupCallSessionCallback.Stub {
    private final MbmsGroupCallSessionCallback mAppCallback;
    private final Executor mExecutor;
    private volatile boolean mIsStopped = false;

    public InternalGroupCallSessionCallback(MbmsGroupCallSessionCallback appCallback, Executor executor) {
        this.mAppCallback = appCallback;
        this.mExecutor = executor;
    }

    @Override // android.telephony.mbms.IMbmsGroupCallSessionCallback
    public void onError(int errorCode, String message) {
        if (this.mIsStopped) {
            return;
        }
        long token = Binder.clearCallingIdentity();
        try {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.mbms.InternalGroupCallSessionCallback.1
                final /* synthetic */ int val$errorCode;
                final /* synthetic */ String val$message;

                AnonymousClass1(int errorCode2, String message2) {
                    i = errorCode2;
                    str = message2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    InternalGroupCallSessionCallback.this.mAppCallback.onError(i, str);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    /* renamed from: android.telephony.mbms.InternalGroupCallSessionCallback$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ int val$errorCode;
        final /* synthetic */ String val$message;

        AnonymousClass1(int errorCode2, String message2) {
            i = errorCode2;
            str = message2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InternalGroupCallSessionCallback.this.mAppCallback.onError(i, str);
        }
    }

    @Override // android.telephony.mbms.IMbmsGroupCallSessionCallback
    public void onAvailableSaisUpdated(List currentSais, List availableSais) {
        if (this.mIsStopped) {
            return;
        }
        long token = Binder.clearCallingIdentity();
        try {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.mbms.InternalGroupCallSessionCallback.2
                final /* synthetic */ List val$availableSais;
                final /* synthetic */ List val$currentSais;

                AnonymousClass2(List currentSais2, List availableSais2) {
                    list = currentSais2;
                    list = availableSais2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    InternalGroupCallSessionCallback.this.mAppCallback.onAvailableSaisUpdated(list, list);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    /* renamed from: android.telephony.mbms.InternalGroupCallSessionCallback$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ List val$availableSais;
        final /* synthetic */ List val$currentSais;

        AnonymousClass2(List currentSais2, List availableSais2) {
            list = currentSais2;
            list = availableSais2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InternalGroupCallSessionCallback.this.mAppCallback.onAvailableSaisUpdated(list, list);
        }
    }

    @Override // android.telephony.mbms.IMbmsGroupCallSessionCallback
    public void onServiceInterfaceAvailable(String interfaceName, int index) {
        if (this.mIsStopped) {
            return;
        }
        long token = Binder.clearCallingIdentity();
        try {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.mbms.InternalGroupCallSessionCallback.3
                final /* synthetic */ int val$index;
                final /* synthetic */ String val$interfaceName;

                AnonymousClass3(String interfaceName2, int index2) {
                    str = interfaceName2;
                    i = index2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    InternalGroupCallSessionCallback.this.mAppCallback.onServiceInterfaceAvailable(str, i);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    /* renamed from: android.telephony.mbms.InternalGroupCallSessionCallback$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ int val$index;
        final /* synthetic */ String val$interfaceName;

        AnonymousClass3(String interfaceName2, int index2) {
            str = interfaceName2;
            i = index2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InternalGroupCallSessionCallback.this.mAppCallback.onServiceInterfaceAvailable(str, i);
        }
    }

    @Override // android.telephony.mbms.IMbmsGroupCallSessionCallback
    public void onMiddlewareReady() {
        if (this.mIsStopped) {
            return;
        }
        long token = Binder.clearCallingIdentity();
        try {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.mbms.InternalGroupCallSessionCallback.4
                AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    InternalGroupCallSessionCallback.this.mAppCallback.onMiddlewareReady();
                }
            });
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    /* renamed from: android.telephony.mbms.InternalGroupCallSessionCallback$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InternalGroupCallSessionCallback.this.mAppCallback.onMiddlewareReady();
        }
    }

    public void stop() {
        this.mIsStopped = true;
    }
}
