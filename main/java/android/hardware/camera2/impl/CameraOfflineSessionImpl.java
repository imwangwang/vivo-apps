package android.hardware.camera2.impl;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraOfflineSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.ICameraDeviceCallbacks;
import android.hardware.camera2.ICameraOfflineSession;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import com.android.internal.util.Preconditions;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class CameraOfflineSessionImpl extends CameraOfflineSession implements IBinder.DeathRecipient {
    private static final long NANO_PER_SECOND = 1000000000;
    private static final int REQUEST_ID_NONE = -1;
    private static final String TAG = "CameraOfflineSessionImpl";
    private final String mCameraId;
    private SparseArray<CaptureCallbackHolder> mCaptureCallbackMap;
    private final CameraCharacteristics mCharacteristics;
    private SparseArray<OutputConfiguration> mConfiguredOutputs;
    private FrameNumberTracker mFrameNumberTracker;
    private final CameraOfflineSession.CameraOfflineSessionCallback mOfflineCallback;
    private final Executor mOfflineExecutor;
    private AbstractMap.SimpleEntry<Integer, InputConfiguration> mOfflineInput;
    private SparseArray<OutputConfiguration> mOfflineOutputs;
    private ICameraOfflineSession mRemoteSession;
    private final int mTotalPartialCount;
    private final boolean DEBUG = false;
    private final AtomicBoolean mClosing = new AtomicBoolean();
    final Object mInterfaceLock = new Object();
    private final CameraDeviceCallbacks mCallbacks = new CameraDeviceCallbacks();
    private List<RequestLastFrameNumbersHolder> mOfflineRequestLastFrameNumbersList = new ArrayList();

    public CameraOfflineSessionImpl(String cameraId, CameraCharacteristics characteristics, Executor offlineExecutor, CameraOfflineSession.CameraOfflineSessionCallback offlineCallback, SparseArray<OutputConfiguration> offlineOutputs, AbstractMap.SimpleEntry<Integer, InputConfiguration> offlineInput, SparseArray<OutputConfiguration> configuredOutputs, FrameNumberTracker frameNumberTracker, SparseArray<CaptureCallbackHolder> callbackMap, List<RequestLastFrameNumbersHolder> frameNumberList) {
        this.mOfflineInput = new AbstractMap.SimpleEntry<>(-1, null);
        this.mOfflineOutputs = new SparseArray<>();
        this.mConfiguredOutputs = new SparseArray<>();
        this.mFrameNumberTracker = new FrameNumberTracker();
        this.mCaptureCallbackMap = new SparseArray<>();
        if (cameraId == null || characteristics == null) {
            throw new IllegalArgumentException("Null argument given");
        }
        this.mCameraId = cameraId;
        this.mCharacteristics = characteristics;
        Integer partialCount = (Integer) this.mCharacteristics.get(CameraCharacteristics.REQUEST_PARTIAL_RESULT_COUNT);
        if (partialCount == null) {
            this.mTotalPartialCount = 1;
        } else {
            this.mTotalPartialCount = partialCount.intValue();
        }
        this.mOfflineRequestLastFrameNumbersList.addAll(frameNumberList);
        this.mFrameNumberTracker = frameNumberTracker;
        this.mCaptureCallbackMap = callbackMap;
        this.mConfiguredOutputs = configuredOutputs;
        this.mOfflineOutputs = offlineOutputs;
        this.mOfflineInput = offlineInput;
        this.mOfflineExecutor = (Executor) Preconditions.checkNotNull(offlineExecutor, "offline executor must not be null");
        this.mOfflineCallback = (CameraOfflineSession.CameraOfflineSessionCallback) Preconditions.checkNotNull(offlineCallback, "offline callback must not be null");
    }

    public CameraDeviceCallbacks getCallbacks() {
        return this.mCallbacks;
    }

    public class CameraDeviceCallbacks extends ICameraDeviceCallbacks.Stub {
        public CameraDeviceCallbacks() {
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onDeviceError(int errorCode, CaptureResultExtras resultExtras) {
            synchronized (CameraOfflineSessionImpl.this.mInterfaceLock) {
                try {
                    switch (errorCode) {
                        case 3:
                        case 4:
                        case 5:
                            onCaptureErrorLocked(errorCode, resultExtras);
                            break;
                        default:
                            Runnable errorDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.1
                                AnonymousClass1() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (!CameraOfflineSessionImpl.this.isClosed()) {
                                        CameraOfflineSessionImpl.this.mOfflineCallback.onError(CameraOfflineSessionImpl.this, 0);
                                    }
                                }
                            };
                            long ident = Binder.clearCallingIdentity();
                            try {
                                CameraOfflineSessionImpl.this.mOfflineExecutor.execute(errorDispatch);
                                break;
                            } finally {
                                Binder.restoreCallingIdentity(ident);
                            }
                    }
                } catch (Throwable th) {
                    throw th;
                }
                throw th;
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$1 */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!CameraOfflineSessionImpl.this.isClosed()) {
                    CameraOfflineSessionImpl.this.mOfflineCallback.onError(CameraOfflineSessionImpl.this, 0);
                }
            }
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onRepeatingRequestError(long lastFrameNumber, int repeatingRequestId) {
            Log.e(CameraOfflineSessionImpl.TAG, "Unexpected repeating request error received. Last frame number is " + lastFrameNumber);
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onDeviceIdle() {
            synchronized (CameraOfflineSessionImpl.this.mInterfaceLock) {
                if (CameraOfflineSessionImpl.this.mRemoteSession == null) {
                    Log.v(CameraOfflineSessionImpl.TAG, "Ignoring idle state notifications during offline switches");
                    return;
                }
                CameraOfflineSessionImpl.this.removeCompletedCallbackHolderLocked(Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE);
                Runnable idleDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.2
                    AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!CameraOfflineSessionImpl.this.isClosed()) {
                            CameraOfflineSessionImpl.this.mOfflineCallback.onIdle(CameraOfflineSessionImpl.this);
                        }
                    }
                };
                long ident = Binder.clearCallingIdentity();
                try {
                    CameraOfflineSessionImpl.this.mOfflineExecutor.execute(idleDispatch);
                } finally {
                    Binder.restoreCallingIdentity(ident);
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$2 */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!CameraOfflineSessionImpl.this.isClosed()) {
                    CameraOfflineSessionImpl.this.mOfflineCallback.onIdle(CameraOfflineSessionImpl.this);
                }
            }
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onCaptureStarted(CaptureResultExtras resultExtras, long timestamp) throws Throwable {
            int requestId = resultExtras.getRequestId();
            long frameNumber = resultExtras.getFrameNumber();
            long lastCompletedRegularFrameNumber = resultExtras.getLastCompletedRegularFrameNumber();
            long lastCompletedReprocessFrameNumber = resultExtras.getLastCompletedReprocessFrameNumber();
            long lastCompletedZslFrameNumber = resultExtras.getLastCompletedZslFrameNumber();
            Object obj = CameraOfflineSessionImpl.this.mInterfaceLock;
            synchronized (obj) {
                try {
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    CameraOfflineSessionImpl.this.removeCompletedCallbackHolderLocked(lastCompletedRegularFrameNumber, lastCompletedReprocessFrameNumber, lastCompletedZslFrameNumber);
                    CaptureCallbackHolder holder = (CaptureCallbackHolder) CameraOfflineSessionImpl.this.mCaptureCallbackMap.get(requestId);
                    if (holder == null) {
                        return;
                    }
                    Executor executor = holder.getCallback().getExecutor();
                    if (CameraOfflineSessionImpl.this.isClosed() || executor == null) {
                        Object obj2 = obj;
                        return;
                    }
                    long ident = Binder.clearCallingIdentity();
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        executor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.3
                            final /* synthetic */ long val$frameNumber;
                            final /* synthetic */ CaptureCallbackHolder val$holder;
                            final /* synthetic */ CaptureResultExtras val$resultExtras;
                            final /* synthetic */ long val$timestamp;

                            AnonymousClass3(CaptureCallbackHolder holder2, CaptureResultExtras resultExtras2, long timestamp2, long frameNumber2) {
                                captureCallbackHolder = holder2;
                                captureResultExtras = resultExtras2;
                                j = timestamp2;
                                j = frameNumber2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                                    int subsequenceId = captureResultExtras.getSubsequenceId();
                                    CaptureRequest request = captureCallbackHolder.getRequest(subsequenceId);
                                    if (captureCallbackHolder.hasBatchedOutputs()) {
                                        Range<Integer> fpsRange = (Range) request.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
                                        for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                                            CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                                            long cbTimestamp = j - (((subsequenceId - i) * 1000000000) / ((Integer) fpsRange.getUpper()).intValue());
                                            long cbFrameNumber = j - (subsequenceId - i);
                                            callback.onCaptureStarted(CameraOfflineSessionImpl.this, cbRequest, cbTimestamp, cbFrameNumber);
                                        }
                                        return;
                                    }
                                    callback.onCaptureStarted(CameraOfflineSessionImpl.this, captureCallbackHolder.getRequest(captureResultExtras.getSubsequenceId()), j, j);
                                }
                            }
                        });
                        Binder.restoreCallingIdentity(ident);
                    } catch (Throwable th3) {
                        th = th3;
                        Binder.restoreCallingIdentity(ident);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    throw th;
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$3 */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ long val$frameNumber;
            final /* synthetic */ CaptureCallbackHolder val$holder;
            final /* synthetic */ CaptureResultExtras val$resultExtras;
            final /* synthetic */ long val$timestamp;

            AnonymousClass3(CaptureCallbackHolder holder2, CaptureResultExtras resultExtras2, long timestamp2, long frameNumber2) {
                captureCallbackHolder = holder2;
                captureResultExtras = resultExtras2;
                j = timestamp2;
                j = frameNumber2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                    int subsequenceId = captureResultExtras.getSubsequenceId();
                    CaptureRequest request = captureCallbackHolder.getRequest(subsequenceId);
                    if (captureCallbackHolder.hasBatchedOutputs()) {
                        Range<Integer> fpsRange = (Range) request.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
                        for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                            CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                            long cbTimestamp = j - (((subsequenceId - i) * 1000000000) / ((Integer) fpsRange.getUpper()).intValue());
                            long cbFrameNumber = j - (subsequenceId - i);
                            callback.onCaptureStarted(CameraOfflineSessionImpl.this, cbRequest, cbTimestamp, cbFrameNumber);
                        }
                        return;
                    }
                    callback.onCaptureStarted(CameraOfflineSessionImpl.this, captureCallbackHolder.getRequest(captureResultExtras.getSubsequenceId()), j, j);
                }
            }
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onResultReceived(CameraMetadataNative result, CaptureResultExtras resultExtras, PhysicalCaptureResultInfo[] physicalResults) throws Throwable {
            Object obj;
            CameraMetadataNative resultCopy;
            Executor executor;
            long frameNumber;
            Runnable resultDispatch;
            CaptureResult finalResult;
            int requestId = resultExtras.getRequestId();
            long frameNumber2 = resultExtras.getFrameNumber();
            Object obj2 = CameraOfflineSessionImpl.this.mInterfaceLock;
            synchronized (obj2) {
                try {
                    try {
                        result.set((CameraCharacteristics.Key<CameraCharacteristics.Key<Size>>) CameraCharacteristics.LENS_INFO_SHADING_MAP_SIZE, (CameraCharacteristics.Key<Size>) CameraOfflineSessionImpl.this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_SHADING_MAP_SIZE));
                        CaptureCallbackHolder holder = (CaptureCallbackHolder) CameraOfflineSessionImpl.this.mCaptureCallbackMap.get(requestId);
                        CaptureRequest request = holder.getRequest(resultExtras.getSubsequenceId());
                        boolean isPartialResult = resultExtras.getPartialResultCount() < CameraOfflineSessionImpl.this.mTotalPartialCount;
                        int requestType = request.getRequestType();
                        try {
                            if (holder == null) {
                                CameraOfflineSessionImpl.this.mFrameNumberTracker.updateTracker(frameNumber2, null, isPartialResult, requestType);
                                return;
                            }
                            if (CameraOfflineSessionImpl.this.isClosed()) {
                                CameraOfflineSessionImpl.this.mFrameNumberTracker.updateTracker(frameNumber2, null, isPartialResult, requestType);
                                return;
                            }
                            if (holder.hasBatchedOutputs()) {
                                resultCopy = new CameraMetadataNative(result);
                            } else {
                                resultCopy = null;
                            }
                            Executor executor2 = holder.getCallback().getExecutor();
                            if (isPartialResult) {
                                CaptureResult resultAsCapture = new CaptureResult(CameraOfflineSessionImpl.this.mCameraId, result, request, resultExtras);
                                executor = executor2;
                                Runnable resultDispatch2 = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.4
                                    final /* synthetic */ CaptureCallbackHolder val$holder;
                                    final /* synthetic */ CaptureRequest val$request;
                                    final /* synthetic */ CaptureResult val$resultAsCapture;
                                    final /* synthetic */ CameraMetadataNative val$resultCopy;
                                    final /* synthetic */ CaptureResultExtras val$resultExtras;

                                    AnonymousClass4(CaptureCallbackHolder holder2, CameraMetadataNative resultCopy2, CaptureResultExtras resultExtras2, CaptureRequest request2, CaptureResult resultAsCapture2) {
                                        captureCallbackHolder = holder2;
                                        cameraMetadataNative = resultCopy2;
                                        captureResultExtras = resultExtras2;
                                        captureRequest = request2;
                                        captureResult = resultAsCapture2;
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                                        if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                                            if (captureCallbackHolder.hasBatchedOutputs()) {
                                                for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                                                    CameraMetadataNative resultLocal = new CameraMetadataNative(cameraMetadataNative);
                                                    CaptureResult resultInBatch = new CaptureResult(CameraOfflineSessionImpl.this.mCameraId, resultLocal, captureCallbackHolder.getRequest(i), captureResultExtras);
                                                    CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                                                    callback.onCaptureProgressed(CameraOfflineSessionImpl.this, cbRequest, resultInBatch);
                                                }
                                                return;
                                            }
                                            callback.onCaptureProgressed(CameraOfflineSessionImpl.this, captureRequest, captureResult);
                                        }
                                    }
                                };
                                resultDispatch = resultDispatch2;
                                obj = obj2;
                                frameNumber = frameNumber2;
                                finalResult = resultAsCapture2;
                            } else {
                                executor = executor2;
                                List<CaptureResult> partialResults = CameraOfflineSessionImpl.this.mFrameNumberTracker.popPartialResults(frameNumber2);
                                long sensorTimestamp = ((Long) result.get(CaptureResult.SENSOR_TIMESTAMP)).longValue();
                                Range<Integer> fpsRange = (Range) request2.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
                                int subsequenceId = resultExtras2.getSubsequenceId();
                                frameNumber = frameNumber2;
                                try {
                                    TotalCaptureResult resultAsCapture2 = new TotalCaptureResult(CameraOfflineSessionImpl.this.mCameraId, result, request2, resultExtras2, partialResults, holder2.getSessionId(), physicalResults);
                                    obj = obj2;
                                    Runnable resultDispatch3 = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.5
                                        final /* synthetic */ Range val$fpsRange;
                                        final /* synthetic */ CaptureCallbackHolder val$holder;
                                        final /* synthetic */ List val$partialResults;
                                        final /* synthetic */ CaptureRequest val$request;
                                        final /* synthetic */ TotalCaptureResult val$resultAsCapture;
                                        final /* synthetic */ CameraMetadataNative val$resultCopy;
                                        final /* synthetic */ CaptureResultExtras val$resultExtras;
                                        final /* synthetic */ long val$sensorTimestamp;
                                        final /* synthetic */ int val$subsequenceId;

                                        AnonymousClass5(CaptureCallbackHolder holder2, CameraMetadataNative resultCopy2, long sensorTimestamp2, int subsequenceId2, Range fpsRange2, CaptureResultExtras resultExtras2, List partialResults2, CaptureRequest request2, TotalCaptureResult resultAsCapture22) {
                                            captureCallbackHolder = holder2;
                                            cameraMetadataNative = resultCopy2;
                                            j = sensorTimestamp2;
                                            i = subsequenceId2;
                                            range = fpsRange2;
                                            captureResultExtras = resultExtras2;
                                            list = partialResults2;
                                            captureRequest = request2;
                                            totalCaptureResult = resultAsCapture22;
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() throws IllegalArgumentException {
                                            CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                                            if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                                                if (captureCallbackHolder.hasBatchedOutputs()) {
                                                    for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                                                        cameraMetadataNative.set((CaptureResult.Key<CaptureResult.Key<Long>>) CaptureResult.SENSOR_TIMESTAMP, (CaptureResult.Key<Long>) Long.valueOf(j - (((i - i) * 1000000000) / ((Integer) range.getUpper()).intValue())));
                                                        CameraMetadataNative resultLocal = new CameraMetadataNative(cameraMetadataNative);
                                                        TotalCaptureResult resultInBatch = new TotalCaptureResult(CameraOfflineSessionImpl.this.mCameraId, resultLocal, captureCallbackHolder.getRequest(i), captureResultExtras, list, captureCallbackHolder.getSessionId(), new PhysicalCaptureResultInfo[0]);
                                                        CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                                                        callback.onCaptureCompleted(CameraOfflineSessionImpl.this, cbRequest, resultInBatch);
                                                    }
                                                    return;
                                                }
                                                callback.onCaptureCompleted(CameraOfflineSessionImpl.this, captureRequest, totalCaptureResult);
                                            }
                                        }
                                    };
                                    resultDispatch = resultDispatch3;
                                    finalResult = resultAsCapture22;
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            }
                            Executor executor3 = executor;
                            if (executor3 != null) {
                                long ident = Binder.clearCallingIdentity();
                                try {
                                    executor3.execute(resultDispatch);
                                    Binder.restoreCallingIdentity(ident);
                                } catch (Throwable th2) {
                                    Binder.restoreCallingIdentity(ident);
                                    throw th2;
                                }
                            }
                            CameraOfflineSessionImpl.this.mFrameNumberTracker.updateTracker(frameNumber, finalResult, isPartialResult, requestType);
                            if (!isPartialResult) {
                                CameraOfflineSessionImpl.this.checkAndFireSequenceComplete();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$4 */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ CaptureCallbackHolder val$holder;
            final /* synthetic */ CaptureRequest val$request;
            final /* synthetic */ CaptureResult val$resultAsCapture;
            final /* synthetic */ CameraMetadataNative val$resultCopy;
            final /* synthetic */ CaptureResultExtras val$resultExtras;

            AnonymousClass4(CaptureCallbackHolder holder2, CameraMetadataNative resultCopy2, CaptureResultExtras resultExtras2, CaptureRequest request2, CaptureResult resultAsCapture2) {
                captureCallbackHolder = holder2;
                cameraMetadataNative = resultCopy2;
                captureResultExtras = resultExtras2;
                captureRequest = request2;
                captureResult = resultAsCapture2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                    if (captureCallbackHolder.hasBatchedOutputs()) {
                        for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                            CameraMetadataNative resultLocal = new CameraMetadataNative(cameraMetadataNative);
                            CaptureResult resultInBatch = new CaptureResult(CameraOfflineSessionImpl.this.mCameraId, resultLocal, captureCallbackHolder.getRequest(i), captureResultExtras);
                            CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                            callback.onCaptureProgressed(CameraOfflineSessionImpl.this, cbRequest, resultInBatch);
                        }
                        return;
                    }
                    callback.onCaptureProgressed(CameraOfflineSessionImpl.this, captureRequest, captureResult);
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$5 */
        class AnonymousClass5 implements Runnable {
            final /* synthetic */ Range val$fpsRange;
            final /* synthetic */ CaptureCallbackHolder val$holder;
            final /* synthetic */ List val$partialResults;
            final /* synthetic */ CaptureRequest val$request;
            final /* synthetic */ TotalCaptureResult val$resultAsCapture;
            final /* synthetic */ CameraMetadataNative val$resultCopy;
            final /* synthetic */ CaptureResultExtras val$resultExtras;
            final /* synthetic */ long val$sensorTimestamp;
            final /* synthetic */ int val$subsequenceId;

            AnonymousClass5(CaptureCallbackHolder holder2, CameraMetadataNative resultCopy2, long sensorTimestamp2, int subsequenceId2, Range fpsRange2, CaptureResultExtras resultExtras2, List partialResults2, CaptureRequest request2, TotalCaptureResult resultAsCapture22) {
                captureCallbackHolder = holder2;
                cameraMetadataNative = resultCopy2;
                j = sensorTimestamp2;
                i = subsequenceId2;
                range = fpsRange2;
                captureResultExtras = resultExtras2;
                list = partialResults2;
                captureRequest = request2;
                totalCaptureResult = resultAsCapture22;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalArgumentException {
                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                    if (captureCallbackHolder.hasBatchedOutputs()) {
                        for (int i = 0; i < captureCallbackHolder.getRequestCount(); i++) {
                            cameraMetadataNative.set((CaptureResult.Key<CaptureResult.Key<Long>>) CaptureResult.SENSOR_TIMESTAMP, (CaptureResult.Key<Long>) Long.valueOf(j - (((i - i) * 1000000000) / ((Integer) range.getUpper()).intValue())));
                            CameraMetadataNative resultLocal = new CameraMetadataNative(cameraMetadataNative);
                            TotalCaptureResult resultInBatch = new TotalCaptureResult(CameraOfflineSessionImpl.this.mCameraId, resultLocal, captureCallbackHolder.getRequest(i), captureResultExtras, list, captureCallbackHolder.getSessionId(), new PhysicalCaptureResultInfo[0]);
                            CaptureRequest cbRequest = captureCallbackHolder.getRequest(i);
                            callback.onCaptureCompleted(CameraOfflineSessionImpl.this, cbRequest, resultInBatch);
                        }
                        return;
                    }
                    callback.onCaptureCompleted(CameraOfflineSessionImpl.this, captureRequest, totalCaptureResult);
                }
            }
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onPrepared(int streamId) {
            Log.e(CameraOfflineSessionImpl.TAG, "Unexpected stream " + streamId + " is prepared");
        }

        @Override // android.hardware.camera2.ICameraDeviceCallbacks
        public void onRequestQueueEmpty() {
            Log.v(CameraOfflineSessionImpl.TAG, "onRequestQueueEmpty");
        }

        private void onCaptureErrorLocked(int errorCode, CaptureResultExtras resultExtras) throws Throwable {
            long ident;
            OutputConfiguration config;
            int requestId = resultExtras.getRequestId();
            int subsequenceId = resultExtras.getSubsequenceId();
            long frameNumber = resultExtras.getFrameNumber();
            String errorPhysicalCameraId = resultExtras.getErrorPhysicalCameraId();
            CaptureCallbackHolder holder = (CaptureCallbackHolder) CameraOfflineSessionImpl.this.mCaptureCallbackMap.get(requestId);
            if (holder == null) {
                Log.e(CameraOfflineSessionImpl.TAG, String.format("Receive capture error on unknown request ID %d", Integer.valueOf(requestId)));
                return;
            }
            CaptureRequest request = holder.getRequest(subsequenceId);
            if (errorCode == 5) {
                if (CameraOfflineSessionImpl.this.mRemoteSession == null && !CameraOfflineSessionImpl.this.isClosed()) {
                    config = (OutputConfiguration) CameraOfflineSessionImpl.this.mConfiguredOutputs.get(resultExtras.getErrorStreamId());
                } else {
                    config = (OutputConfiguration) CameraOfflineSessionImpl.this.mOfflineOutputs.get(resultExtras.getErrorStreamId());
                }
                if (config == null) {
                    Log.v(CameraOfflineSessionImpl.TAG, String.format("Stream %d has been removed. Skipping buffer lost callback", Integer.valueOf(resultExtras.getErrorStreamId())));
                    return;
                }
                for (Surface surface : config.getSurfaces()) {
                    if (request.containsTarget(surface)) {
                        Executor executor = holder.getCallback().getExecutor();
                        CaptureCallbackHolder holder2 = holder;
                        Runnable failureDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.6
                            final /* synthetic */ long val$frameNumber;
                            final /* synthetic */ CaptureCallbackHolder val$holder;
                            final /* synthetic */ CaptureRequest val$request;
                            final /* synthetic */ Surface val$surface;

                            AnonymousClass6(CaptureCallbackHolder holder3, CaptureRequest request2, Surface surface2, long frameNumber2) {
                                captureCallbackHolder = holder3;
                                captureRequest = request2;
                                surface = surface2;
                                j = frameNumber2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                                    callback.onCaptureBufferLost(CameraOfflineSessionImpl.this, captureRequest, surface, j);
                                }
                            }
                        };
                        if (executor != null) {
                            ident = Binder.clearCallingIdentity();
                            try {
                                executor.execute(failureDispatch);
                            } finally {
                            }
                        }
                        holder3 = holder2;
                    }
                }
                return;
            }
            boolean mayHaveBuffers = errorCode == 4;
            CaptureFailure failure = new CaptureFailure(request2, 0, mayHaveBuffers, requestId, frameNumber2, errorPhysicalCameraId);
            Executor executor2 = holder3.getCallback().getExecutor();
            Runnable failureDispatch2 = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.CameraDeviceCallbacks.7
                final /* synthetic */ CaptureFailure val$failure;
                final /* synthetic */ CaptureCallbackHolder val$holder;
                final /* synthetic */ CaptureRequest val$request;

                AnonymousClass7(CaptureCallbackHolder holder3, CaptureRequest request2, CaptureFailure failure2) {
                    captureCallbackHolder = holder3;
                    captureRequest = request2;
                    captureFailure = failure2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                    if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                        callback.onCaptureFailed(CameraOfflineSessionImpl.this, captureRequest, captureFailure);
                    }
                }
            };
            CameraOfflineSessionImpl.this.mFrameNumberTracker.updateTracker(frameNumber2, true, request2.getRequestType());
            CameraOfflineSessionImpl.this.checkAndFireSequenceComplete();
            if (executor2 != null) {
                ident = Binder.clearCallingIdentity();
                try {
                    executor2.execute(failureDispatch2);
                } finally {
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$6 */
        class AnonymousClass6 implements Runnable {
            final /* synthetic */ long val$frameNumber;
            final /* synthetic */ CaptureCallbackHolder val$holder;
            final /* synthetic */ CaptureRequest val$request;
            final /* synthetic */ Surface val$surface;

            AnonymousClass6(CaptureCallbackHolder holder3, CaptureRequest request2, Surface surface2, long frameNumber2) {
                captureCallbackHolder = holder3;
                captureRequest = request2;
                surface = surface2;
                j = frameNumber2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                    callback.onCaptureBufferLost(CameraOfflineSessionImpl.this, captureRequest, surface, j);
                }
            }
        }

        /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$CameraDeviceCallbacks$7 */
        class AnonymousClass7 implements Runnable {
            final /* synthetic */ CaptureFailure val$failure;
            final /* synthetic */ CaptureCallbackHolder val$holder;
            final /* synthetic */ CaptureRequest val$request;

            AnonymousClass7(CaptureCallbackHolder holder3, CaptureRequest request2, CaptureFailure failure2) {
                captureCallbackHolder = holder3;
                captureRequest = request2;
                captureFailure = failure2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CameraCaptureSession.CaptureCallback callback = captureCallbackHolder.getCallback().getSessionCallback();
                if (!CameraOfflineSessionImpl.this.isClosed() && callback != null) {
                    callback.onCaptureFailed(CameraOfflineSessionImpl.this, captureRequest, captureFailure);
                }
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:? -> B:111:0x00cd). Please report as a decompilation issue!!! */
    public void checkAndFireSequenceComplete() throws Throwable {
        CaptureCallbackHolder holder;
        long completedFrameNumber;
        Executor executor;
        CameraCaptureSession.CaptureCallback callback;
        long completedFrameNumber2 = this.mFrameNumberTracker.getCompletedFrameNumber();
        long completedReprocessFrameNumber = this.mFrameNumberTracker.getCompletedReprocessFrameNumber();
        long completedZslStillFrameNumber = this.mFrameNumberTracker.getCompletedZslStillFrameNumber();
        Iterator<RequestLastFrameNumbersHolder> iter = this.mOfflineRequestLastFrameNumbersList.iterator();
        while (iter.hasNext()) {
            RequestLastFrameNumbersHolder requestLastFrameNumbers = iter.next();
            boolean sequenceCompleted = false;
            int requestId = requestLastFrameNumbers.getRequestId();
            synchronized (this.mInterfaceLock) {
                try {
                    int index = this.mCaptureCallbackMap.indexOfKey(requestId);
                    if (index >= 0) {
                        try {
                            holder = this.mCaptureCallbackMap.valueAt(index);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } else {
                        holder = null;
                    }
                    if (holder != null) {
                        long lastRegularFrameNumber = requestLastFrameNumbers.getLastRegularFrameNumber();
                        long lastReprocessFrameNumber = requestLastFrameNumbers.getLastReprocessFrameNumber();
                        long lastZslStillFrameNumber = requestLastFrameNumbers.getLastZslStillFrameNumber();
                        Executor executor2 = holder.getCallback().getExecutor();
                        CameraCaptureSession.CaptureCallback callback2 = holder.getCallback().getSessionCallback();
                        if (lastRegularFrameNumber > completedFrameNumber2 || lastReprocessFrameNumber > completedReprocessFrameNumber || lastZslStillFrameNumber > completedZslStillFrameNumber) {
                            completedFrameNumber = completedFrameNumber2;
                        } else {
                            sequenceCompleted = true;
                            completedFrameNumber = completedFrameNumber2;
                            try {
                                this.mCaptureCallbackMap.removeAt(index);
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        executor = executor2;
                        callback = callback2;
                    } else {
                        completedFrameNumber = completedFrameNumber2;
                        executor = null;
                        callback = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (holder == null || sequenceCompleted) {
                iter.remove();
            }
            if (sequenceCompleted && callback != null && executor != null) {
                Runnable resultDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.1
                    final /* synthetic */ CameraCaptureSession.CaptureCallback val$callback;
                    final /* synthetic */ int val$requestId;
                    final /* synthetic */ RequestLastFrameNumbersHolder val$requestLastFrameNumbers;

                    AnonymousClass1(CameraCaptureSession.CaptureCallback callback3, int requestId2, RequestLastFrameNumbersHolder requestLastFrameNumbers2) {
                        captureCallback = callback3;
                        i = requestId2;
                        requestLastFrameNumbersHolder = requestLastFrameNumbers2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!CameraOfflineSessionImpl.this.isClosed()) {
                            captureCallback.onCaptureSequenceCompleted(CameraOfflineSessionImpl.this, i, requestLastFrameNumbersHolder.getLastFrameNumber());
                        }
                    }
                };
                long ident = Binder.clearCallingIdentity();
                try {
                    executor.execute(resultDispatch);
                    Binder.restoreCallingIdentity(ident);
                    if (this.mCaptureCallbackMap.size() == 0) {
                        getCallbacks().onDeviceIdle();
                    }
                } catch (Throwable th4) {
                    Binder.restoreCallingIdentity(ident);
                    throw th4;
                }
            }
            completedFrameNumber2 = completedFrameNumber;
        }
    }

    /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ CameraCaptureSession.CaptureCallback val$callback;
        final /* synthetic */ int val$requestId;
        final /* synthetic */ RequestLastFrameNumbersHolder val$requestLastFrameNumbers;

        AnonymousClass1(CameraCaptureSession.CaptureCallback callback3, int requestId2, RequestLastFrameNumbersHolder requestLastFrameNumbers2) {
            captureCallback = callback3;
            i = requestId2;
            requestLastFrameNumbersHolder = requestLastFrameNumbers2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!CameraOfflineSessionImpl.this.isClosed()) {
                captureCallback.onCaptureSequenceCompleted(CameraOfflineSessionImpl.this, i, requestLastFrameNumbersHolder.getLastFrameNumber());
            }
        }
    }

    public void removeCompletedCallbackHolderLocked(long lastCompletedRegularFrameNumber, long lastCompletedReprocessFrameNumber, long lastCompletedZslStillFrameNumber) {
        Iterator<RequestLastFrameNumbersHolder> iter = this.mOfflineRequestLastFrameNumbersList.iterator();
        while (iter.hasNext()) {
            RequestLastFrameNumbersHolder requestLastFrameNumbers = iter.next();
            int requestId = requestLastFrameNumbers.getRequestId();
            int index = this.mCaptureCallbackMap.indexOfKey(requestId);
            CaptureCallbackHolder holder = index >= 0 ? this.mCaptureCallbackMap.valueAt(index) : null;
            if (holder != null) {
                long lastRegularFrameNumber = requestLastFrameNumbers.getLastRegularFrameNumber();
                long lastReprocessFrameNumber = requestLastFrameNumbers.getLastReprocessFrameNumber();
                long lastZslStillFrameNumber = requestLastFrameNumbers.getLastZslStillFrameNumber();
                if (lastRegularFrameNumber <= lastCompletedRegularFrameNumber && lastReprocessFrameNumber <= lastCompletedReprocessFrameNumber && lastZslStillFrameNumber <= lastCompletedZslStillFrameNumber) {
                    if (requestLastFrameNumbers.isSequenceCompleted()) {
                        this.mCaptureCallbackMap.removeAt(index);
                        iter.remove();
                    } else {
                        Log.e(TAG, "Sequence not yet completed for request id " + requestId);
                    }
                }
            }
        }
    }

    /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraOfflineSessionImpl.this.mOfflineCallback.onSwitchFailed(CameraOfflineSessionImpl.this);
        }
    }

    public void notifyFailedSwitch() {
        synchronized (this.mInterfaceLock) {
            Runnable switchFailDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.2
                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    CameraOfflineSessionImpl.this.mOfflineCallback.onSwitchFailed(CameraOfflineSessionImpl.this);
                }
            };
            long ident = Binder.clearCallingIdentity();
            try {
                this.mOfflineExecutor.execute(switchFailDispatch);
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }
    }

    public void setRemoteSession(ICameraOfflineSession remoteSession) throws CameraAccessException {
        synchronized (this.mInterfaceLock) {
            if (remoteSession == null) {
                notifyFailedSwitch();
                return;
            }
            this.mRemoteSession = remoteSession;
            IBinder remoteSessionBinder = remoteSession.asBinder();
            if (remoteSessionBinder == null) {
                throw new CameraAccessException(2, "The camera offline session has encountered a serious error");
            }
            try {
                remoteSessionBinder.linkToDeath(this, 0);
                Runnable readyDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.3
                    AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!CameraOfflineSessionImpl.this.isClosed()) {
                            CameraOfflineSessionImpl.this.mOfflineCallback.onReady(CameraOfflineSessionImpl.this);
                        }
                    }
                };
                long ident = Binder.clearCallingIdentity();
                try {
                    this.mOfflineExecutor.execute(readyDispatch);
                } finally {
                    Binder.restoreCallingIdentity(ident);
                }
            } catch (RemoteException e) {
                throw new CameraAccessException(2, "The camera offline session has encountered a serious error");
            }
        }
    }

    /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$3 */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!CameraOfflineSessionImpl.this.isClosed()) {
                CameraOfflineSessionImpl.this.mOfflineCallback.onReady(CameraOfflineSessionImpl.this);
            }
        }
    }

    public boolean isClosed() {
        return this.mClosing.get();
    }

    private void disconnect() {
        synchronized (this.mInterfaceLock) {
            if (this.mClosing.getAndSet(true)) {
                return;
            }
            if (this.mRemoteSession != null) {
                this.mRemoteSession.asBinder().unlinkToDeath(this, 0);
                try {
                    this.mRemoteSession.disconnect();
                } catch (RemoteException e) {
                    Log.e(TAG, "Exception while disconnecting from offline session: ", e);
                }
                this.mRemoteSession = null;
                Runnable closeDispatch = new Runnable() { // from class: android.hardware.camera2.impl.CameraOfflineSessionImpl.4
                    AnonymousClass4() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        CameraOfflineSessionImpl.this.mOfflineCallback.onClosed(CameraOfflineSessionImpl.this);
                    }
                };
                long ident = Binder.clearCallingIdentity();
                try {
                    this.mOfflineExecutor.execute(closeDispatch);
                    return;
                } finally {
                    Binder.restoreCallingIdentity(ident);
                }
            }
            throw new IllegalStateException("Offline session is not yet ready");
        }
    }

    /* renamed from: android.hardware.camera2.impl.CameraOfflineSessionImpl$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraOfflineSessionImpl.this.mOfflineCallback.onClosed(CameraOfflineSessionImpl.this);
        }
    }

    protected void finalize() throws Throwable {
        try {
            disconnect();
        } finally {
            super.finalize();
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        Log.w(TAG, "CameraOfflineSession on device " + this.mCameraId + " died unexpectedly");
        disconnect();
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public CameraDevice getDevice() {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void prepare(Surface surface) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void prepare(int maxCount, Surface surface) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void tearDown(Surface surface) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void finalizeOutputConfigurations(List<OutputConfiguration> outputConfigs) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int capture(CaptureRequest request, CameraCaptureSession.CaptureCallback callback, Handler handler) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int captureSingleRequest(CaptureRequest request, Executor executor, CameraCaptureSession.CaptureCallback callback) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int captureBurst(List<CaptureRequest> requests, CameraCaptureSession.CaptureCallback callback, Handler handler) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int captureBurstRequests(List<CaptureRequest> requests, Executor executor, CameraCaptureSession.CaptureCallback callback) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int setRepeatingRequest(CaptureRequest request, CameraCaptureSession.CaptureCallback callback, Handler handler) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int setSingleRepeatingRequest(CaptureRequest request, Executor executor, CameraCaptureSession.CaptureCallback callback) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int setRepeatingBurst(List<CaptureRequest> requests, CameraCaptureSession.CaptureCallback callback, Handler handler) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public int setRepeatingBurstRequests(List<CaptureRequest> requests, Executor executor, CameraCaptureSession.CaptureCallback callback) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void stopRepeating() throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void abortCaptures() throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public void updateOutputConfiguration(OutputConfiguration config) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public boolean isReprocessable() {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public Surface getInputSurface() {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public CameraOfflineSession switchToOffline(Collection<Surface> offlineOutputs, Executor executor, CameraOfflineSession.CameraOfflineSessionCallback listener) throws CameraAccessException {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraCaptureSession
    public boolean supportsOfflineProcessing(Surface surface) {
        throw new UnsupportedOperationException("Operation not supported in offline mode");
    }

    @Override // android.hardware.camera2.CameraOfflineSession, android.hardware.camera2.CameraCaptureSession, java.lang.AutoCloseable
    public void close() {
        disconnect();
    }
}
