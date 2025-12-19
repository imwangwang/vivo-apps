package com.android.internal.telecom;

import android.os.Binder;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.os.ResultReceiver;
import android.telecom.CallAttributes;
import android.telecom.CallControl;
import android.telecom.CallControlCallback;
import android.telecom.CallEndpoint;
import android.telecom.CallEventCallback;
import android.telecom.CallException;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.telecom.ClientTransactionalServiceWrapper;
import com.android.internal.telecom.ICallEventCallback;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: classes5.dex */
public class ClientTransactionalServiceWrapper {
    private static final String EXECUTOR_FAIL_MSG = "Telecom hit an exception while handling a CallEventCallback on an executor: ";
    private static final String TAG = ClientTransactionalServiceWrapper.class.getSimpleName();
    private final PhoneAccountHandle mPhoneAccountHandle;
    private final ClientTransactionalServiceRepository mRepository;
    private final ConcurrentHashMap<String, TransactionalCall> mCallIdToTransactionalCall = new ConcurrentHashMap<>();
    private final ICallEventCallback mCallEventCallback = new AnonymousClass1();

    public ClientTransactionalServiceWrapper(PhoneAccountHandle handle, ClientTransactionalServiceRepository repo) {
        this.mPhoneAccountHandle = handle;
        this.mRepository = repo;
    }

    public void untrackCall(String callId) {
        Log.i(TAG, TextUtils.formatSimple("removeCall: with id=[%s]", callId));
        if (this.mCallIdToTransactionalCall.containsKey(callId)) {
            TransactionalCall call = this.mCallIdToTransactionalCall.remove(callId);
            CallControl control = call.getCallControl();
            if (control != null) {
                call.setCallControl(null);
            }
        }
        if (this.mCallIdToTransactionalCall.size() == 0) {
            this.mRepository.removeServiceWrapper(this.mPhoneAccountHandle);
        }
    }

    public String trackCall(CallAttributes callAttributes, Executor executor, OutcomeReceiver<CallControl, CallException> pendingControl, CallControlCallback handshakes, CallEventCallback events) {
        String newCallId = UUID.randomUUID().toString();
        this.mCallIdToTransactionalCall.put(newCallId, new TransactionalCall(newCallId, callAttributes, executor, pendingControl, handshakes, events));
        return newCallId;
    }

    public ICallEventCallback getCallEventCallback() {
        return this.mCallEventCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class ReceiverWrapper implements Consumer<Boolean> {
        private final ResultReceiver mRepeaterReceiver;

        ReceiverWrapper(ResultReceiver resultReceiver) {
            this.mRepeaterReceiver = resultReceiver;
        }

        @Override // java.util.function.Consumer
        public void accept(Boolean clientCompletedCallbackSuccessfully) {
            if (clientCompletedCallbackSuccessfully.booleanValue()) {
                this.mRepeaterReceiver.send(0, null);
            } else {
                this.mRepeaterReceiver.send(1, null);
            }
        }

        @Override // java.util.function.Consumer
        public Consumer<Boolean> andThen(Consumer<? super Boolean> after) {
            return super.andThen(after);
        }
    }

    /* renamed from: com.android.internal.telecom.ClientTransactionalServiceWrapper$1, reason: invalid class name */
    class AnonymousClass1 extends ICallEventCallback.Stub {
        private static final String ON_ANSWER = "onAnswer";
        private static final String ON_AVAILABLE_CALL_ENDPOINTS = "onAvailableCallEndpointsChanged";
        private static final String ON_CALL_STREAMING_FAILED = "onCallStreamingFailed";
        private static final String ON_DISCONNECT = "onDisconnect";
        private static final String ON_EVENT = "onEvent";
        private static final String ON_MUTE_STATE_CHANGED = "onMuteStateChanged";
        private static final String ON_REQ_ENDPOINT_CHANGE = "onRequestEndpointChange";
        private static final String ON_SET_ACTIVE = "onSetActive";
        private static final String ON_SET_INACTIVE = "onSetInactive";
        private static final String ON_STREAMING_STARTED = "onStreamingStarted";
        private static final String ON_VIDEO_STATE_CHANGED = "onVideoStateChanged";

        AnonymousClass1() {
        }

        private void handleCallEventCallback(final String action, final String callId, ResultReceiver ackResultReceiver, final Object... args) {
            Log.i(ClientTransactionalServiceWrapper.TAG, TextUtils.formatSimple("hCEC: id=[%s], action=[%s]", callId, action));
            TransactionalCall call = (TransactionalCall) ClientTransactionalServiceWrapper.this.mCallIdToTransactionalCall.get(callId);
            if (call != null) {
                final CallControlCallback callback = call.getCallControlCallback();
                final ReceiverWrapper outcomeReceiverWrapper = ClientTransactionalServiceWrapper.this.new ReceiverWrapper(ackResultReceiver);
                long identity = Binder.clearCallingIdentity();
                try {
                    try {
                        call.getExecutor().execute(new Runnable() { // from class: com.android.internal.telecom.ClientTransactionalServiceWrapper$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$handleCallEventCallback$0(action, callback, outcomeReceiverWrapper, args, callId);
                            }
                        });
                    } catch (Exception e) {
                        Log.e(ClientTransactionalServiceWrapper.TAG, ClientTransactionalServiceWrapper.EXECUTOR_FAIL_MSG + e);
                    }
                } finally {
                    Binder.restoreCallingIdentity(identity);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public /* synthetic */ void lambda$handleCallEventCallback$0(java.lang.String r3, android.telecom.CallControlCallback r4, com.android.internal.telecom.ClientTransactionalServiceWrapper.ReceiverWrapper r5, java.lang.Object[] r6, java.lang.String r7) {
            /*
                r2 = this;
                int r0 = r3.hashCode()
                r1 = 0
                switch(r0) {
                    case -1801878642: goto L35;
                    case -423970853: goto L2a;
                    case 27661033: goto L1f;
                    case 985601661: goto L14;
                    case 1633591742: goto L9;
                    default: goto L8;
                }
            L8:
                goto L40
            L9:
                java.lang.String r0 = "onStreamingStarted"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L8
                r0 = 4
                goto L41
            L14:
                java.lang.String r0 = "onAnswer"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L8
                r0 = 3
                goto L41
            L1f:
                java.lang.String r0 = "onSetActive"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L8
                r0 = r1
                goto L41
            L2a:
                java.lang.String r0 = "onDisconnect"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L8
                r0 = 2
                goto L41
            L35:
                java.lang.String r0 = "onSetInactive"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L8
                r0 = 1
                goto L41
            L40:
                r0 = -1
            L41:
                switch(r0) {
                    case 0: goto L66;
                    case 1: goto L62;
                    case 2: goto L55;
                    case 3: goto L49;
                    case 4: goto L45;
                    default: goto L44;
                }
            L44:
                goto L6a
            L45:
                r4.onCallStreamingStarted(r5)
                goto L6a
            L49:
                r0 = r6[r1]
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                r4.onAnswer(r0, r5)
                goto L6a
            L55:
                r0 = r6[r1]
                android.telecom.DisconnectCause r0 = (android.telecom.DisconnectCause) r0
                r4.onDisconnect(r0, r5)
                com.android.internal.telecom.ClientTransactionalServiceWrapper r0 = com.android.internal.telecom.ClientTransactionalServiceWrapper.this
                r0.untrackCall(r7)
                goto L6a
            L62:
                r4.onSetInactive(r5)
                goto L6a
            L66:
                r4.onSetActive(r5)
            L6a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telecom.ClientTransactionalServiceWrapper.AnonymousClass1.lambda$handleCallEventCallback$0(java.lang.String, android.telecom.CallControlCallback, com.android.internal.telecom.ClientTransactionalServiceWrapper$ReceiverWrapper, java.lang.Object[], java.lang.String):void");
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onAddCallControl(String callId, int resultCode, ICallControl callControl, CallException transactionalException) {
            Log.i(ClientTransactionalServiceWrapper.TAG, TextUtils.formatSimple("oACC: id=[%s], code=[%d]", callId, Integer.valueOf(resultCode)));
            TransactionalCall call = (TransactionalCall) ClientTransactionalServiceWrapper.this.mCallIdToTransactionalCall.get(callId);
            if (call != null) {
                OutcomeReceiver<CallControl, CallException> pendingControl = call.getPendingControl();
                if (resultCode == 0) {
                    CallControl control = new CallControl(callId, callControl);
                    pendingControl.onResult(control);
                    call.setCallControl(control);
                    return;
                } else {
                    pendingControl.onError(transactionalException);
                    ClientTransactionalServiceWrapper.this.mCallIdToTransactionalCall.remove(callId);
                    return;
                }
            }
            ClientTransactionalServiceWrapper.this.untrackCall(callId);
            Log.e(ClientTransactionalServiceWrapper.TAG, "oACC: TransactionalCall object not found for call w/ id=" + callId);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onSetActive(String callId, ResultReceiver resultReceiver) {
            handleCallEventCallback(ON_SET_ACTIVE, callId, resultReceiver, new Object[0]);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onSetInactive(String callId, ResultReceiver resultReceiver) {
            handleCallEventCallback(ON_SET_INACTIVE, callId, resultReceiver, new Object[0]);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onAnswer(String callId, int videoState, ResultReceiver resultReceiver) {
            handleCallEventCallback(ON_ANSWER, callId, resultReceiver, Integer.valueOf(videoState));
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onDisconnect(String callId, DisconnectCause cause, ResultReceiver resultReceiver) {
            handleCallEventCallback(ON_DISCONNECT, callId, resultReceiver, cause);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onCallEndpointChanged(String callId, CallEndpoint endpoint) {
            handleEventCallback(callId, ON_REQ_ENDPOINT_CHANGE, endpoint);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onAvailableCallEndpointsChanged(String callId, List<CallEndpoint> endpoints) {
            handleEventCallback(callId, ON_AVAILABLE_CALL_ENDPOINTS, endpoints);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onMuteStateChanged(String callId, boolean isMuted) {
            handleEventCallback(callId, ON_MUTE_STATE_CHANGED, Boolean.valueOf(isMuted));
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onVideoStateChanged(String callId, int videoState) {
            handleEventCallback(callId, ON_VIDEO_STATE_CHANGED, Integer.valueOf(videoState));
        }

        public void handleEventCallback(String callId, final String action, final Object arg) {
            Log.d(ClientTransactionalServiceWrapper.TAG, TextUtils.formatSimple("hEC: [%s], callId=[%s]", action, callId));
            TransactionalCall call = (TransactionalCall) ClientTransactionalServiceWrapper.this.mCallIdToTransactionalCall.get(callId);
            if (call != null) {
                final CallEventCallback callback = call.getCallStateCallback();
                Executor executor = call.getExecutor();
                long identity = Binder.clearCallingIdentity();
                try {
                    executor.execute(new Runnable() { // from class: com.android.internal.telecom.ClientTransactionalServiceWrapper$1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ClientTransactionalServiceWrapper.AnonymousClass1.lambda$handleEventCallback$1(action, callback, arg);
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(identity);
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static /* synthetic */ void lambda$handleEventCallback$1(java.lang.String r1, android.telecom.CallEventCallback r2, java.lang.Object r3) {
            /*
                int r0 = r1.hashCode()
                switch(r0) {
                    case -2134827621: goto L34;
                    case -564325214: goto L29;
                    case -103636834: goto L1e;
                    case 581203167: goto L13;
                    case 879322485: goto L8;
                    default: goto L7;
                }
            L7:
                goto L3f
            L8:
                java.lang.String r0 = "onRequestEndpointChange"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L7
                r0 = 0
                goto L40
            L13:
                java.lang.String r0 = "onVideoStateChanged"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L7
                r0 = 3
                goto L40
            L1e:
                java.lang.String r0 = "onAvailableCallEndpointsChanged"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L7
                r0 = 1
                goto L40
            L29:
                java.lang.String r0 = "onCallStreamingFailed"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L7
                r0 = 4
                goto L40
            L34:
                java.lang.String r0 = "onMuteStateChanged"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L7
                r0 = 2
                goto L40
            L3f:
                r0 = -1
            L40:
                switch(r0) {
                    case 0: goto L72;
                    case 1: goto L6b;
                    case 2: goto L60;
                    case 3: goto L4f;
                    case 4: goto L44;
                    default: goto L43;
                }
            L43:
                goto L79
            L44:
                r0 = r3
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                r2.onCallStreamingFailed(r0)
                goto L79
            L4f:
                boolean r0 = com.android.server.telecom.flags.Flags.transactionalVideoState()
                if (r0 == 0) goto L79
                r0 = r3
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                r2.onVideoStateChanged(r0)
                goto L79
            L60:
                r0 = r3
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                r2.onMuteStateChanged(r0)
                goto L79
            L6b:
                r0 = r3
                java.util.List r0 = (java.util.List) r0
                r2.onAvailableCallEndpointsChanged(r0)
                goto L79
            L72:
                r0 = r3
                android.telecom.CallEndpoint r0 = (android.telecom.CallEndpoint) r0
                r2.onCallEndpointChanged(r0)
            L79:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telecom.ClientTransactionalServiceWrapper.AnonymousClass1.lambda$handleEventCallback$1(java.lang.String, android.telecom.CallEventCallback, java.lang.Object):void");
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void removeCallFromTransactionalServiceWrapper(String callId) {
            ClientTransactionalServiceWrapper.this.untrackCall(callId);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onCallStreamingStarted(String callId, ResultReceiver resultReceiver) {
            handleCallEventCallback(ON_STREAMING_STARTED, callId, resultReceiver, new Object[0]);
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onCallStreamingFailed(String callId, int reason) {
            Log.i(ClientTransactionalServiceWrapper.TAG, TextUtils.formatSimple("oCSF: id=[%s], reason=[%s]", callId, Integer.valueOf(reason)));
            handleEventCallback(callId, ON_CALL_STREAMING_FAILED, Integer.valueOf(reason));
        }

        @Override // com.android.internal.telecom.ICallEventCallback
        public void onEvent(String callId, final String event, final Bundle extras) {
            TransactionalCall call = (TransactionalCall) ClientTransactionalServiceWrapper.this.mCallIdToTransactionalCall.get(callId);
            if (call != null) {
                final CallEventCallback callback = call.getCallStateCallback();
                Executor executor = call.getExecutor();
                long identity = Binder.clearCallingIdentity();
                try {
                    executor.execute(new Runnable() { // from class: com.android.internal.telecom.ClientTransactionalServiceWrapper$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onEvent(event, extras);
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(identity);
                }
            }
        }
    }
}
