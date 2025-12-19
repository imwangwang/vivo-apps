package android.hardware.camera2.impl;

import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.SurfaceTexture;
import android.hardware.SyncFence;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.extension.CameraOutputConfig;
import android.hardware.camera2.extension.CameraSessionConfig;
import android.hardware.camera2.extension.IAdvancedExtenderImpl;
import android.hardware.camera2.extension.ICaptureCallback;
import android.hardware.camera2.extension.IImageProcessorImpl;
import android.hardware.camera2.extension.IInitializeSessionCallback;
import android.hardware.camera2.extension.IRequestCallback;
import android.hardware.camera2.extension.IRequestProcessorImpl;
import android.hardware.camera2.extension.ISessionProcessorImpl;
import android.hardware.camera2.extension.LatencyPair;
import android.hardware.camera2.extension.OutputConfigId;
import android.hardware.camera2.extension.OutputSurface;
import android.hardware.camera2.extension.ParcelCaptureResult;
import android.hardware.camera2.extension.ParcelImage;
import android.hardware.camera2.extension.ParcelTotalCaptureResult;
import android.hardware.camera2.extension.Request;
import android.hardware.camera2.impl.CameraExtensionUtils;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.utils.ExtensionSessionStatsAggregator;
import android.hardware.camera2.utils.SurfaceUtils;
import android.hardware.camera2.vivo_ext.PackageLimited;
import android.media.Image;
import android.media.ImageReader;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.IntArray;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.android.internal.camera.flags.Flags;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class CameraAdvancedExtensionSessionImpl extends CameraExtensionSession {
    private static final String TAG = "CameraAdvancedExtensionSessionImpl";
    private IAdvancedExtenderImpl mAdvancedExtender;
    private final CameraExtensionSession.StateCallback mCallbacks;
    private CameraDevice mCameraDevice;
    private final Map<String, CameraMetadataNative> mCharacteristicsMap;
    private OutputConfiguration mClientCaptureOutputConfig;
    private Surface mClientCaptureSurface;
    private OutputConfiguration mClientPostviewOutputConfig;
    private Surface mClientPostviewSurface;
    private OutputConfiguration mClientRepeatingRequestOutputConfig;
    private Surface mClientRepeatingRequestSurface;
    private final Context mContext;
    private final Executor mExecutor;
    private int mExtensionType;
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    private final InitializeSessionHandler mInitializeHandler;
    private boolean mInitialized;
    final Object mInterfaceLock;
    private boolean mSessionClosed;
    private final int mSessionId;
    private final ExtensionSessionStatsAggregator mStatsAggregator;
    private IBinder mToken;
    private final HashMap<Surface, CameraOutputConfig> mCameraConfigMap = new HashMap<>();
    private final HashMap<Integer, ImageReader> mReaderMap = new HashMap<>();
    private RequestProcessor mRequestProcessor = new RequestProcessor();
    private CameraCaptureSession mCaptureSession = null;
    private ISessionProcessorImpl mSessionProcessor = null;

    public static CameraAdvancedExtensionSessionImpl createCameraAdvancedExtensionSession(CameraDeviceImpl cameraDevice, Map<String, CameraCharacteristics> characteristicsMap, Context ctx, ExtensionSessionConfiguration config, int sessionId, IBinder token) throws IllegalAccessException, CameraAccessException, RemoteException, IOException, IllegalArgumentException, InvocationTargetException {
        OutputConfiguration repeatingRequestOutputConfig;
        int suitableSurfaceCount;
        int captureFormat;
        OutputConfiguration burstCaptureOutputConfig;
        int captureFormat2;
        int suitableSurfaceCount2;
        Size burstCaptureSurfaceSize;
        String cameraId = cameraDevice.getId();
        CameraExtensionCharacteristics extensionChars = new CameraExtensionCharacteristics(ctx, cameraId, characteristicsMap);
        Map<String, CameraMetadataNative> characteristicsMapNative = CameraExtensionUtils.getCharacteristicsMapNative(characteristicsMap);
        if (!CameraExtensionCharacteristics.isExtensionSupported(cameraDevice.getId(), config.getExtension(), characteristicsMapNative)) {
            throw new UnsupportedOperationException("Unsupported extension type: " + config.getExtension());
        }
        if (config.getOutputConfigurations().isEmpty() || config.getOutputConfigurations().size() > 2) {
            throw new IllegalArgumentException("Unexpected amount of output surfaces, received: " + config.getOutputConfigurations().size() + " expected <= 2");
        }
        for (OutputConfiguration c : config.getOutputConfigurations()) {
            if (c.getDynamicRangeProfile() != 1) {
                if (Flags.extension10Bit() && Flags.cameraExtensionsCharacteristicsGet()) {
                    DynamicRangeProfiles dynamicProfiles = (DynamicRangeProfiles) extensionChars.get(config.getExtension(), CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES);
                    if (dynamicProfiles == null || !dynamicProfiles.getSupportedProfiles().contains(Long.valueOf(c.getDynamicRangeProfile()))) {
                        throw new IllegalArgumentException("Unsupported dynamic range profile: " + c.getDynamicRangeProfile());
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported dynamic range profile: " + c.getDynamicRangeProfile());
                }
            }
            if (c.getStreamUseCase() != 0) {
                throw new IllegalArgumentException("Unsupported stream use case: " + c.getStreamUseCase());
            }
        }
        int suitableSurfaceCount3 = 0;
        List<Size> supportedPreviewSizes = extensionChars.getExtensionSupportedSizes(config.getExtension(), SurfaceTexture.class);
        Surface repeatingRequestSurface = CameraExtensionUtils.getRepeatingRequestSurface(config.getOutputConfigurations(), supportedPreviewSizes);
        OutputConfiguration repeatingRequestOutputConfig2 = null;
        if (repeatingRequestSurface == null) {
            repeatingRequestOutputConfig = null;
        } else {
            for (OutputConfiguration outputConfig : config.getOutputConfigurations()) {
                if (outputConfig.getSurface() == repeatingRequestSurface) {
                    repeatingRequestOutputConfig2 = outputConfig;
                }
            }
            suitableSurfaceCount3 = 0 + 1;
            repeatingRequestOutputConfig = repeatingRequestOutputConfig2;
        }
        HashMap<Integer, List<Size>> supportedCaptureSizes = new HashMap<>();
        IntArray supportedCaptureOutputFormats = new IntArray(CameraExtensionUtils.SUPPORTED_CAPTURE_OUTPUT_FORMATS.length);
        supportedCaptureOutputFormats.addAll(CameraExtensionUtils.SUPPORTED_CAPTURE_OUTPUT_FORMATS);
        if (Flags.extension10Bit()) {
            supportedCaptureOutputFormats.add(54);
        }
        for (int format : supportedCaptureOutputFormats.toArray()) {
            List<Size> supportedSizes = extensionChars.getExtensionSupportedSizes(config.getExtension(), format);
            if (supportedSizes != null) {
                supportedCaptureSizes.put(Integer.valueOf(format), supportedSizes);
            }
        }
        Surface burstCaptureSurface = CameraExtensionUtils.getBurstCaptureSurface(config.getOutputConfigurations(), supportedCaptureSizes);
        OutputConfiguration burstCaptureOutputConfig2 = null;
        if (burstCaptureSurface == null) {
            suitableSurfaceCount = suitableSurfaceCount3;
            captureFormat = 0;
            burstCaptureOutputConfig = null;
        } else {
            for (OutputConfiguration outputConfig2 : config.getOutputConfigurations()) {
                if (outputConfig2.getSurface() == burstCaptureSurface) {
                    burstCaptureOutputConfig2 = outputConfig2;
                }
            }
            int suitableSurfaceCount4 = suitableSurfaceCount3 + 1;
            if (!Flags.analytics24q3()) {
                suitableSurfaceCount = suitableSurfaceCount4;
                captureFormat = 0;
                burstCaptureOutputConfig = burstCaptureOutputConfig2;
            } else {
                int captureFormat3 = CameraExtensionUtils.querySurface(burstCaptureSurface).mFormat;
                suitableSurfaceCount = suitableSurfaceCount4;
                captureFormat = captureFormat3;
                burstCaptureOutputConfig = burstCaptureOutputConfig2;
            }
        }
        if (suitableSurfaceCount != config.getOutputConfigurations().size()) {
            throw new IllegalArgumentException("One or more unsupported output surfaces found!");
        }
        OutputConfiguration postviewOutputConfig = config.getPostviewOutputConfiguration();
        if (burstCaptureSurface == null || config.getPostviewOutputConfiguration() == null) {
            captureFormat2 = captureFormat;
            suitableSurfaceCount2 = suitableSurfaceCount;
        } else {
            CameraExtensionUtils.SurfaceInfo burstCaptureSurfaceInfo = CameraExtensionUtils.querySurface(burstCaptureSurface);
            Size burstCaptureSurfaceSize2 = new Size(burstCaptureSurfaceInfo.mWidth, burstCaptureSurfaceInfo.mHeight);
            HashMap<Integer, List<Size>> supportedPostviewSizes = new HashMap<>();
            int[] array = supportedCaptureOutputFormats.toArray();
            captureFormat2 = captureFormat;
            int captureFormat4 = array.length;
            suitableSurfaceCount2 = suitableSurfaceCount;
            int suitableSurfaceCount5 = 0;
            while (suitableSurfaceCount5 < captureFormat4) {
                int i = captureFormat4;
                int format2 = array[suitableSurfaceCount5];
                int[] iArr = array;
                List<Size> supportedSizesPostview = extensionChars.getPostviewSupportedSizes(config.getExtension(), burstCaptureSurfaceSize2, format2);
                if (supportedSizesPostview == null) {
                    burstCaptureSurfaceSize = burstCaptureSurfaceSize2;
                } else {
                    burstCaptureSurfaceSize = burstCaptureSurfaceSize2;
                    supportedPostviewSizes.put(Integer.valueOf(format2), supportedSizesPostview);
                }
                suitableSurfaceCount5++;
                captureFormat4 = i;
                array = iArr;
                burstCaptureSurfaceSize2 = burstCaptureSurfaceSize;
            }
            Surface postviewSurface = CameraExtensionUtils.getPostviewSurface(config.getPostviewOutputConfiguration(), supportedPostviewSizes, burstCaptureSurfaceInfo.mFormat);
            if (postviewSurface == null) {
                throw new IllegalArgumentException("Unsupported output surface for postview!");
            }
        }
        IAdvancedExtenderImpl extender = CameraExtensionCharacteristics.initializeAdvancedExtension(config.getExtension());
        extender.init(cameraId, characteristicsMapNative);
        PackageLimited.INSTATNCE.initList();
        PackageLimited.INSTATNCE.enable(ctx, config.getExtension());
        int captureFormat5 = captureFormat2;
        CameraAdvancedExtensionSessionImpl ret = new CameraAdvancedExtensionSessionImpl(ctx, extender, cameraDevice, characteristicsMapNative, repeatingRequestOutputConfig, burstCaptureOutputConfig, postviewOutputConfig, config.getStateCallback(), config.getExecutor(), sessionId, token, config.getExtension());
        if (Flags.analytics24q3()) {
            ret.mStatsAggregator.setCaptureFormat(captureFormat5);
        }
        ret.mStatsAggregator.setClientName(ctx.getOpPackageName());
        ret.mStatsAggregator.setExtensionType(config.getExtension());
        ret.initialize();
        return ret;
    }

    private CameraAdvancedExtensionSessionImpl(Context ctx, IAdvancedExtenderImpl extender, CameraDeviceImpl cameraDevice, Map<String, CameraMetadataNative> characteristicsMap, OutputConfiguration repeatingRequestOutputConfig, OutputConfiguration burstCaptureOutputConfig, OutputConfiguration postviewOutputConfig, CameraExtensionSession.StateCallback callback, Executor executor, int sessionId, IBinder token, int extension) {
        this.mToken = null;
        this.mContext = ctx;
        this.mAdvancedExtender = extender;
        this.mCameraDevice = cameraDevice;
        this.mCharacteristicsMap = characteristicsMap;
        this.mCallbacks = callback;
        this.mExecutor = executor;
        this.mClientRepeatingRequestOutputConfig = repeatingRequestOutputConfig;
        this.mClientCaptureOutputConfig = burstCaptureOutputConfig;
        this.mClientPostviewOutputConfig = postviewOutputConfig;
        if (repeatingRequestOutputConfig != null) {
            this.mClientRepeatingRequestSurface = repeatingRequestOutputConfig.getSurface();
        }
        if (burstCaptureOutputConfig != null) {
            this.mClientCaptureSurface = burstCaptureOutputConfig.getSurface();
        }
        if (postviewOutputConfig != null) {
            this.mClientPostviewSurface = postviewOutputConfig.getSurface();
        }
        this.mHandlerThread = new HandlerThread(TAG);
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
        this.mInitialized = false;
        this.mSessionClosed = false;
        this.mInitializeHandler = new InitializeSessionHandler();
        this.mSessionId = sessionId;
        this.mToken = token;
        this.mInterfaceLock = cameraDevice.mInterfaceLock;
        this.mExtensionType = extension;
        this.mStatsAggregator = new ExtensionSessionStatsAggregator(this.mCameraDevice.getId(), true);
    }

    public synchronized void initialize() throws CameraAccessException, RemoteException {
        if (this.mInitialized) {
            Log.d(TAG, "Session already initialized");
            return;
        }
        OutputSurface previewSurface = initializeParcelable(this.mClientRepeatingRequestOutputConfig);
        OutputSurface captureSurface = initializeParcelable(this.mClientCaptureOutputConfig);
        OutputSurface postviewSurface = initializeParcelable(this.mClientPostviewOutputConfig);
        this.mSessionProcessor = this.mAdvancedExtender.getSessionProcessor();
        CameraSessionConfig sessionConfig = this.mSessionProcessor.initSession(this.mToken, this.mCameraDevice.getId(), this.mCharacteristicsMap, previewSurface, captureSurface, postviewSurface);
        List<CameraOutputConfig> outputConfigs = sessionConfig.outputConfigs;
        ArrayList<OutputConfiguration> outputList = new ArrayList<>();
        for (CameraOutputConfig output : outputConfigs) {
            Surface outputSurface = initializeSurface(output);
            if (outputSurface != null) {
                OutputConfiguration cameraOutput = new OutputConfiguration(output.surfaceGroupId, outputSurface);
                if (output.isMultiResolutionOutput) {
                    cameraOutput.setMultiResolutionOutput();
                }
                if (output.sharedSurfaceConfigs != null && !output.sharedSurfaceConfigs.isEmpty()) {
                    cameraOutput.enableSurfaceSharing();
                    for (CameraOutputConfig sharedOutputConfig : output.sharedSurfaceConfigs) {
                        Surface sharedSurface = initializeSurface(sharedOutputConfig);
                        if (sharedSurface != null) {
                            cameraOutput.addSurface(sharedSurface);
                            this.mCameraConfigMap.put(sharedSurface, sharedOutputConfig);
                        }
                    }
                }
                cameraOutput.setTimestampBase(1);
                cameraOutput.setReadoutTimestampEnabled(false);
                cameraOutput.setPhysicalCameraId(output.physicalCameraId);
                if (Flags.extension10Bit()) {
                    boolean validDynamicRangeProfile = false;
                    long profile = 1;
                    while (true) {
                        if (profile >= 4096) {
                            break;
                        }
                        Surface outputSurface2 = outputSurface;
                        if (output.dynamicRangeProfile != profile) {
                            profile <<= 1;
                            outputSurface = outputSurface2;
                        } else {
                            validDynamicRangeProfile = true;
                            break;
                        }
                    }
                    if (validDynamicRangeProfile) {
                        cameraOutput.setDynamicRangeProfile(output.dynamicRangeProfile);
                    } else {
                        Log.e(TAG, "Extension configured dynamic range profile " + output.dynamicRangeProfile + " is not valid, using default DynamicRangeProfile.STANDARD");
                    }
                }
                outputList.add(cameraOutput);
                this.mCameraConfigMap.put(cameraOutput.getSurface(), output);
            }
        }
        int sessionType = 0;
        if (sessionConfig.sessionType != -1 && sessionConfig.sessionType != 1) {
            sessionType = sessionConfig.sessionType;
            Log.v(TAG, "Using session type: " + sessionType);
        }
        SessionConfiguration sessionConfiguration = new SessionConfiguration(sessionType, outputList, new CameraExtensionUtils.HandlerExecutor(this.mHandler), new SessionStateHandler());
        if (Flags.extension10Bit()) {
            if (sessionConfig.colorSpace >= 0 && sessionConfig.colorSpace < ColorSpace.Named.values().length) {
                sessionConfiguration.setColorSpace(ColorSpace.Named.values()[sessionConfig.colorSpace]);
            } else {
                Log.e(TAG, "Extension configured color space " + sessionConfig.colorSpace + " is not valid, using default unspecified color space");
            }
        }
        if (sessionConfig.sessionParameter != null && !sessionConfig.sessionParameter.isEmpty()) {
            CaptureRequest.Builder requestBuilder = this.mCameraDevice.createCaptureRequest(sessionConfig.sessionTemplateId);
            CaptureRequest sessionRequest = requestBuilder.build();
            CameraMetadataNative.update(sessionRequest.getNativeMetadata(), sessionConfig.sessionParameter);
            sessionConfiguration.setSessionParameters(sessionRequest);
        }
        this.mCameraDevice.createCaptureSession(sessionConfiguration);
    }

    public static ParcelCaptureResult initializeParcelable(CaptureResult result) {
        ParcelCaptureResult ret = new ParcelCaptureResult();
        ret.cameraId = result.getCameraId();
        ret.results = result.getNativeMetadata();
        ret.parent = result.getRequest();
        ret.sequenceId = result.getSequenceId();
        ret.frameNumber = result.getFrameNumber();
        return ret;
    }

    public static ParcelTotalCaptureResult initializeParcelable(TotalCaptureResult totalResult) {
        ParcelTotalCaptureResult ret = new ParcelTotalCaptureResult();
        ret.logicalCameraId = totalResult.getCameraId();
        ret.results = totalResult.getNativeMetadata();
        ret.parent = totalResult.getRequest();
        ret.sequenceId = totalResult.getSequenceId();
        ret.frameNumber = totalResult.getFrameNumber();
        ret.sessionId = totalResult.getSessionId();
        ret.partials = new ArrayList(totalResult.getPartialResults().size());
        for (CaptureResult partial : totalResult.getPartialResults()) {
            ret.partials.add(initializeParcelable(partial));
        }
        Map<String, TotalCaptureResult> physicalResults = totalResult.getPhysicalCameraTotalResults();
        ret.physicalResult = new ArrayList(physicalResults.size());
        for (TotalCaptureResult physicalResult : physicalResults.values()) {
            ret.physicalResult.add(new PhysicalCaptureResultInfo(physicalResult.getCameraId(), physicalResult.getNativeMetadata()));
        }
        return ret;
    }

    private static OutputSurface initializeParcelable(OutputConfiguration o) {
        OutputSurface ret = new OutputSurface();
        if (o != null && o.getSurface() != null) {
            Surface s = o.getSurface();
            ret.surface = s;
            ret.size = new android.hardware.camera2.extension.Size();
            Size surfaceSize = SurfaceUtils.getSurfaceSize(s);
            ret.size.width = surfaceSize.getWidth();
            ret.size.height = surfaceSize.getHeight();
            ret.imageFormat = SurfaceUtils.getSurfaceFormat(s);
            if (Flags.extension10Bit()) {
                ret.dynamicRangeProfile = o.getDynamicRangeProfile();
                ColorSpace colorSpace = o.getColorSpace();
                if (colorSpace != null) {
                    ret.colorSpace = colorSpace.getId();
                } else {
                    ret.colorSpace = -1;
                }
            } else {
                ret.dynamicRangeProfile = 1L;
                ret.colorSpace = -1;
            }
        } else {
            ret.surface = null;
            ret.size = new android.hardware.camera2.extension.Size();
            ret.size.width = -1;
            ret.size.height = -1;
            ret.imageFormat = 0;
            ret.dynamicRangeProfile = 1L;
            ret.colorSpace = -1;
        }
        return ret;
    }

    @Override // android.hardware.camera2.CameraExtensionSession
    public CameraDevice getDevice() {
        CameraDevice cameraDevice;
        synchronized (this.mInterfaceLock) {
            cameraDevice = this.mCameraDevice;
        }
        return cameraDevice;
    }

    @Override // android.hardware.camera2.CameraExtensionSession
    public CameraExtensionSession.StillCaptureLatency getRealtimeStillCaptureLatency() throws CameraAccessException {
        synchronized (this.mInterfaceLock) {
            if (!this.mInitialized) {
                throw new IllegalStateException("Uninitialized component");
            }
            try {
                LatencyPair latency = this.mSessionProcessor.getRealtimeCaptureLatency();
                if (latency == null) {
                    return null;
                }
                return new CameraExtensionSession.StillCaptureLatency(latency.first, latency.second);
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to query realtime latency! Extension service does not respond");
                throw new CameraAccessException(3);
            }
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession
    public int setRepeatingRequest(CaptureRequest request, Executor executor, CameraExtensionSession.ExtensionCaptureCallback listener) throws CameraAccessException {
        int seqId;
        synchronized (this.mInterfaceLock) {
            if (!this.mInitialized) {
                throw new IllegalStateException("Uninitialized component");
            }
            if (this.mClientRepeatingRequestSurface == null) {
                throw new IllegalArgumentException("No registered preview surface");
            }
            if (!request.containsTarget(this.mClientRepeatingRequestSurface) || request.getTargets().size() != 1) {
                throw new IllegalArgumentException("Invalid repeating request output target!");
            }
            try {
                this.mSessionProcessor.setParameters(request);
                seqId = this.mSessionProcessor.startRepeating(new RequestCallbackHandler(request, executor, listener, this.mCameraDevice.getId()));
            } catch (RemoteException e) {
                throw new CameraAccessException(3, "Failed to enable repeating request, extension service failed to respond!");
            }
        }
        return seqId;
    }

    @Override // android.hardware.camera2.CameraExtensionSession
    public int capture(CaptureRequest request, Executor executor, CameraExtensionSession.ExtensionCaptureCallback listener) throws CameraAccessException {
        int seqId;
        synchronized (this.mInterfaceLock) {
            if (!this.mInitialized) {
                throw new IllegalStateException("Uninitialized component");
            }
            validateCaptureRequestTargets(request);
            if (this.mClientCaptureSurface != null && request.containsTarget(this.mClientCaptureSurface)) {
                try {
                    boolean isPostviewRequested = request.containsTarget(this.mClientPostviewSurface);
                    this.mSessionProcessor.setParameters(request);
                    int seqId2 = this.mSessionProcessor.startCapture(new RequestCallbackHandler(request, executor, listener, this.mCameraDevice.getId()), isPostviewRequested);
                    seqId = seqId2;
                } catch (RemoteException e) {
                    throw new CameraAccessException(3, "Failed  to submit capture request, extension service failed to respond!");
                }
            } else if (this.mClientRepeatingRequestSurface != null && request.containsTarget(this.mClientRepeatingRequestSurface)) {
                try {
                    int seqId3 = this.mSessionProcessor.startTrigger(request, new RequestCallbackHandler(request, executor, listener, this.mCameraDevice.getId()));
                    seqId = seqId3;
                } catch (RemoteException e2) {
                    throw new CameraAccessException(3, "Failed  to submit trigger request, extension service failed to respond!");
                }
            } else {
                throw new IllegalArgumentException("Invalid single capture output target!");
            }
        }
        return seqId;
    }

    private void validateCaptureRequestTargets(CaptureRequest request) {
        if (request.getTargets().size() == 1) {
            boolean containsCaptureTarget = this.mClientCaptureSurface != null && request.containsTarget(this.mClientCaptureSurface);
            boolean containsRepeatingTarget = this.mClientRepeatingRequestSurface != null && request.containsTarget(this.mClientRepeatingRequestSurface);
            if (!containsCaptureTarget && !containsRepeatingTarget) {
                throw new IllegalArgumentException("Target output combination requested is not supported!");
            }
        }
        if (request.getTargets().size() == 2 && !request.getTargets().containsAll(Arrays.asList(this.mClientCaptureSurface, this.mClientPostviewSurface))) {
            throw new IllegalArgumentException("Target output combination requested is not supported!");
        }
        if (request.getTargets().size() > 2) {
            throw new IllegalArgumentException("Target output combination requested is not supported!");
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession
    public void stopRepeating() throws CameraAccessException {
        synchronized (this.mInterfaceLock) {
            if (!this.mInitialized) {
                throw new IllegalStateException("Uninitialized component");
            }
            this.mCaptureSession.stopRepeating();
            try {
                this.mSessionProcessor.stopRepeating();
            } catch (RemoteException e) {
                throw new CameraAccessException(3, "Failed to notify about the end of repeating request, extension service failed to respond!");
            }
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession, java.lang.AutoCloseable
    public void close() throws CameraAccessException {
        synchronized (this.mInterfaceLock) {
            if (this.mInitialized) {
                try {
                    try {
                        this.mCaptureSession.stopRepeating();
                    } catch (RemoteException e) {
                        Log.e(TAG, "Failed to stop the repeating request or end the session, , extension service does not respond!");
                    }
                } catch (IllegalStateException e2) {
                }
                this.mSessionProcessor.stopRepeating();
                this.mSessionProcessor.onCaptureSessionEnd();
                PackageLimited.INSTATNCE.disable();
                this.mSessionClosed = true;
                this.mStatsAggregator.commit(true);
                this.mCaptureSession.close();
            }
        }
    }

    public void commitStats() {
        synchronized (this.mInterfaceLock) {
            if (this.mInitialized) {
                this.mStatsAggregator.commit(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0032 A[Catch: all -> 0x0096, TryCatch #2 {, blocks: (B:54:0x0004, B:57:0x000e, B:59:0x0012, B:60:0x0017, B:64:0x0027, B:65:0x002e, B:67:0x0032, B:69:0x0036, B:72:0x0040, B:71:0x003a, B:73:0x0049, B:74:0x0058, B:76:0x005e, B:77:0x0068, B:78:0x0079, B:63:0x0020), top: B:95:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x005e A[Catch: all -> 0x0096, LOOP:0: B:74:0x0058->B:76:0x005e, LOOP_END, TryCatch #2 {, blocks: (B:54:0x0004, B:57:0x000e, B:59:0x0012, B:60:0x0017, B:64:0x0027, B:65:0x002e, B:67:0x0032, B:69:0x0036, B:72:0x0040, B:71:0x003a, B:73:0x0049, B:74:0x0058, B:76:0x005e, B:77:0x0068, B:78:0x0079, B:63:0x0020), top: B:95:0x0004, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void release(boolean r7) {
        /*
            r6 = this;
            r0 = 0
            java.lang.Object r1 = r6.mInterfaceLock
            monitor-enter(r1)
            android.os.HandlerThread r2 = r6.mHandlerThread     // Catch: java.lang.Throwable -> L96
            r2.quitSafely()     // Catch: java.lang.Throwable -> L96
            android.hardware.camera2.extension.ISessionProcessorImpl r2 = r6.mSessionProcessor     // Catch: java.lang.Throwable -> L96
            r3 = 0
            if (r2 == 0) goto L2e
            boolean r2 = r6.mSessionClosed     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
            if (r2 != 0) goto L17
            android.hardware.camera2.extension.ISessionProcessorImpl r2 = r6.mSessionProcessor     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
            r2.onCaptureSessionEnd()     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
        L17:
            android.hardware.camera2.extension.ISessionProcessorImpl r2 = r6.mSessionProcessor     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
            android.os.IBinder r4 = r6.mToken     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
            r2.deInitSession(r4)     // Catch: android.os.RemoteException -> L1f java.lang.Throwable -> L96
            goto L27
        L1f:
            r2 = move-exception
            java.lang.String r4 = "CameraAdvancedExtensionSessionImpl"
            java.lang.String r5 = "Failed to de-initialize session processor, extension service does not respond!"
            android.util.Log.e(r4, r5)     // Catch: java.lang.Throwable -> L96
        L27:
            android.hardware.camera2.vivo_ext.PackageLimited r2 = android.hardware.camera2.vivo_ext.PackageLimited.INSTATNCE     // Catch: java.lang.Throwable -> L96
            r2.disable()     // Catch: java.lang.Throwable -> L96
            r6.mSessionProcessor = r3     // Catch: java.lang.Throwable -> L96
        L2e:
            android.os.IBinder r2 = r6.mToken     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L49
            boolean r2 = r6.mInitialized     // Catch: java.lang.Throwable -> L96
            if (r2 != 0) goto L3a
            android.hardware.camera2.CameraCaptureSession r2 = r6.mCaptureSession     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L40
        L3a:
            r0 = 1
            int r2 = r6.mExtensionType     // Catch: java.lang.Throwable -> L96
            android.hardware.camera2.CameraExtensionCharacteristics.releaseSession(r2)     // Catch: java.lang.Throwable -> L96
        L40:
            android.content.Context r2 = r6.mContext     // Catch: java.lang.Throwable -> L96
            android.os.IBinder r4 = r6.mToken     // Catch: java.lang.Throwable -> L96
            int r5 = r6.mExtensionType     // Catch: java.lang.Throwable -> L96
            android.hardware.camera2.CameraExtensionCharacteristics.unregisterClient(r2, r4, r5)     // Catch: java.lang.Throwable -> L96
        L49:
            r2 = 0
            r6.mInitialized = r2     // Catch: java.lang.Throwable -> L96
            r6.mToken = r3     // Catch: java.lang.Throwable -> L96
            java.util.HashMap<java.lang.Integer, android.media.ImageReader> r2 = r6.mReaderMap     // Catch: java.lang.Throwable -> L96
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L96
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L96
        L58:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L96
            if (r4 == 0) goto L68
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L96
            android.media.ImageReader r4 = (android.media.ImageReader) r4     // Catch: java.lang.Throwable -> L96
            r4.close()     // Catch: java.lang.Throwable -> L96
            goto L58
        L68:
            java.util.HashMap<java.lang.Integer, android.media.ImageReader> r2 = r6.mReaderMap     // Catch: java.lang.Throwable -> L96
            r2.clear()     // Catch: java.lang.Throwable -> L96
            r6.mClientRepeatingRequestSurface = r3     // Catch: java.lang.Throwable -> L96
            r6.mClientCaptureSurface = r3     // Catch: java.lang.Throwable -> L96
            r6.mCaptureSession = r3     // Catch: java.lang.Throwable -> L96
            r6.mRequestProcessor = r3     // Catch: java.lang.Throwable -> L96
            r6.mCameraDevice = r3     // Catch: java.lang.Throwable -> L96
            r6.mAdvancedExtender = r3     // Catch: java.lang.Throwable -> L96
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L95
            if (r7 != 0) goto L95
            long r1 = android.os.Binder.clearCallingIdentity()
            java.util.concurrent.Executor r3 = r6.mExecutor     // Catch: java.lang.Throwable -> L90
            android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$$ExternalSyntheticLambda1 r4 = new android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L90
            r4.<init>()     // Catch: java.lang.Throwable -> L90
            r3.execute(r4)     // Catch: java.lang.Throwable -> L90
            android.os.Binder.restoreCallingIdentity(r1)
            goto L95
        L90:
            r3 = move-exception
            android.os.Binder.restoreCallingIdentity(r1)
            throw r3
        L95:
            return
        L96:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L96
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl.release(boolean):void");
    }

    public /* synthetic */ void lambda$release$0() {
        this.mCallbacks.onClosed(this);
    }

    public void notifyConfigurationFailure() {
        synchronized (this.mInterfaceLock) {
            if (this.mInitialized) {
                return;
            }
            release(true);
            long ident = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$notifyConfigurationFailure$1();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }
    }

    public /* synthetic */ void lambda$notifyConfigurationFailure$1() {
        this.mCallbacks.onConfigureFailed(this);
    }

    private class SessionStateHandler extends CameraCaptureSession.StateCallback {
        /* synthetic */ SessionStateHandler(CameraAdvancedExtensionSessionImpl cameraAdvancedExtensionSessionImpl, SessionStateHandlerIA sessionStateHandlerIA) {
            this();
        }

        private SessionStateHandler() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession session) {
            CameraAdvancedExtensionSessionImpl.this.release(false);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession session) {
            CameraAdvancedExtensionSessionImpl.this.notifyConfigurationFailure();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession session) {
            synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                CameraAdvancedExtensionSessionImpl.this.mCaptureSession = session;
                CameraAdvancedExtensionSessionImpl.this.mStatsAggregator.commit(false);
            }
            try {
                CameraExtensionCharacteristics.initializeSession(CameraAdvancedExtensionSessionImpl.this.mInitializeHandler, CameraAdvancedExtensionSessionImpl.this.mExtensionType);
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to initialize session! Extension service does not respond!");
                CameraAdvancedExtensionSessionImpl.this.notifyConfigurationFailure();
            }
        }
    }

    class InitializeSessionHandler extends IInitializeSessionCallback.Stub {
        /* synthetic */ InitializeSessionHandler(CameraAdvancedExtensionSessionImpl cameraAdvancedExtensionSessionImpl, InitializeSessionHandlerIA initializeSessionHandlerIA) {
            this();
        }

        private InitializeSessionHandler() {
        }

        /* renamed from: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$InitializeSessionHandler$1 */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean status = true;
                synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                    try {
                        if (CameraAdvancedExtensionSessionImpl.this.mSessionProcessor != null) {
                            CameraAdvancedExtensionSessionImpl.this.mInitialized = true;
                            CameraAdvancedExtensionSessionImpl.this.mSessionProcessor.onCaptureSessionStart(CameraAdvancedExtensionSessionImpl.this.mRequestProcessor, CameraAdvancedExtensionSessionImpl.this.mStatsAggregator.getStatsKey());
                        } else {
                            Log.v(CameraAdvancedExtensionSessionImpl.TAG, "Failed to start capture session, session  released before extension start!");
                            status = false;
                        }
                    } catch (RemoteException e) {
                        Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to start capture session, extension service does not respond!");
                        status = false;
                        CameraAdvancedExtensionSessionImpl.this.mInitialized = false;
                    }
                }
                if (status) {
                    long ident = Binder.clearCallingIdentity();
                    try {
                        CameraAdvancedExtensionSessionImpl.this.mExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$InitializeSessionHandler$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$run$0();
                            }
                        });
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(ident);
                    }
                }
                InitializeSessionHandler.this.onFailure();
            }

            public /* synthetic */ void lambda$run$0() {
                CameraAdvancedExtensionSessionImpl.this.mCallbacks.onConfigured(CameraAdvancedExtensionSessionImpl.this);
            }
        }

        @Override // android.hardware.camera2.extension.IInitializeSessionCallback
        public void onSuccess() {
            CameraAdvancedExtensionSessionImpl.this.mHandler.post(new AnonymousClass1());
        }

        /* renamed from: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$InitializeSessionHandler$2 */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CameraAdvancedExtensionSessionImpl.this.mCaptureSession.close();
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to initialize proxy service session! This can happen when trying to configure multiple concurrent extension sessions!");
                CameraAdvancedExtensionSessionImpl.this.notifyConfigurationFailure();
            }
        }

        @Override // android.hardware.camera2.extension.IInitializeSessionCallback
        public void onFailure() {
            CameraAdvancedExtensionSessionImpl.this.mHandler.post(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl.InitializeSessionHandler.2
                AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    CameraAdvancedExtensionSessionImpl.this.mCaptureSession.close();
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to initialize proxy service session! This can happen when trying to configure multiple concurrent extension sessions!");
                    CameraAdvancedExtensionSessionImpl.this.notifyConfigurationFailure();
                }
            });
        }
    }

    final class RequestCallbackHandler extends ICaptureCallback.Stub {
        private final String mCameraId;
        private final CameraExtensionSession.ExtensionCaptureCallback mClientCallbacks;
        private final Executor mClientExecutor;
        private final CaptureRequest mClientRequest;

        /* synthetic */ RequestCallbackHandler(CameraAdvancedExtensionSessionImpl cameraAdvancedExtensionSessionImpl, CaptureRequest captureRequest, Executor executor, CameraExtensionSession.ExtensionCaptureCallback extensionCaptureCallback, String str, RequestCallbackHandlerIA requestCallbackHandlerIA) {
            this(captureRequest, executor, extensionCaptureCallback, str);
        }

        private RequestCallbackHandler(CaptureRequest clientRequest, Executor clientExecutor, CameraExtensionSession.ExtensionCaptureCallback clientCallbacks, String cameraId) {
            this.mClientRequest = clientRequest;
            this.mClientExecutor = clientExecutor;
            this.mClientCallbacks = clientCallbacks;
            this.mCameraId = cameraId;
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureStarted(int captureSequenceId, final long timestamp) {
            long ident = Binder.clearCallingIdentity();
            try {
                this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureStarted$0(timestamp);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureStarted$0(long timestamp) {
            this.mClientCallbacks.onCaptureStarted(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest, timestamp);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureProcessStarted(int captureSequenceId) {
            long ident = Binder.clearCallingIdentity();
            try {
                this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureProcessStarted$1();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureProcessStarted$1() {
            this.mClientCallbacks.onCaptureProcessStarted(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureFailed(int captureSequenceId) {
            long ident = Binder.clearCallingIdentity();
            try {
                this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureFailed$2();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureFailed$2() {
            this.mClientCallbacks.onCaptureFailed(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureProcessFailed(int captureSequenceId, final int captureFailureReason) {
            if (Flags.concertMode()) {
                long ident = Binder.clearCallingIdentity();
                try {
                    this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$onCaptureProcessFailed$3(captureFailureReason);
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(ident);
                }
            }
        }

        public /* synthetic */ void lambda$onCaptureProcessFailed$3(int captureFailureReason) {
            this.mClientCallbacks.onCaptureFailed(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest, captureFailureReason);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureSequenceCompleted(final int captureSequenceId) {
            long ident = Binder.clearCallingIdentity();
            try {
                this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureSequenceCompleted$4(captureSequenceId);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureSequenceCompleted$4(int captureSequenceId) {
            this.mClientCallbacks.onCaptureSequenceCompleted(CameraAdvancedExtensionSessionImpl.this, captureSequenceId);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureSequenceAborted(final int captureSequenceId) {
            long ident = Binder.clearCallingIdentity();
            try {
                this.mClientExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureSequenceAborted$5(captureSequenceId);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureSequenceAborted$5(int captureSequenceId) {
            this.mClientCallbacks.onCaptureSequenceAborted(CameraAdvancedExtensionSessionImpl.this, captureSequenceId);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureCompleted(long timestamp, int requestId, CameraMetadataNative result) throws IllegalArgumentException {
            if (result == null) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture result!");
                return;
            }
            result.set((CaptureResult.Key<CaptureResult.Key<Long>>) CaptureResult.SENSOR_TIMESTAMP, (CaptureResult.Key<Long>) Long.valueOf(timestamp));
            final TotalCaptureResult totalResult = new TotalCaptureResult(this.mCameraId, result, this.mClientRequest, requestId, timestamp, new ArrayList(), CameraAdvancedExtensionSessionImpl.this.mSessionId, new PhysicalCaptureResultInfo[0]);
            long ident = Binder.clearCallingIdentity();
            try {
                CameraAdvancedExtensionSessionImpl.this.mExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureCompleted$6(totalResult);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureCompleted$6(TotalCaptureResult totalResult) {
            this.mClientCallbacks.onCaptureResultAvailable(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest, totalResult);
        }

        @Override // android.hardware.camera2.extension.ICaptureCallback
        public void onCaptureProcessProgressed(final int progress) {
            long ident = Binder.clearCallingIdentity();
            try {
                CameraAdvancedExtensionSessionImpl.this.mExecutor.execute(new Runnable() { // from class: android.hardware.camera2.impl.CameraAdvancedExtensionSessionImpl$RequestCallbackHandler$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCaptureProcessProgressed$7(progress);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(ident);
            }
        }

        public /* synthetic */ void lambda$onCaptureProcessProgressed$7(int progress) {
            this.mClientCallbacks.onCaptureProcessProgressed(CameraAdvancedExtensionSessionImpl.this, this.mClientRequest, progress);
        }
    }

    private final class CaptureCallbackHandler extends CameraCaptureSession.CaptureCallback {
        private final IRequestCallback mCallback;

        public CaptureCallbackHandler(IRequestCallback callback) {
            this.mCallback = callback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession session, CaptureRequest request, Surface target, long frameNumber) {
            try {
                if (!(request.getTag() instanceof Integer)) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture request tag!");
                } else {
                    Integer requestId = (Integer) request.getTag();
                    this.mCallback.onCaptureBufferLost(requestId.intValue(), frameNumber, ((CameraOutputConfig) CameraAdvancedExtensionSessionImpl.this.mCameraConfigMap.get(target)).outputId.id);
                }
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify lost capture buffer, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
            try {
                if (!(request.getTag() instanceof Integer)) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture request tag!");
                } else {
                    Integer requestId = (Integer) request.getTag();
                    this.mCallback.onCaptureCompleted(requestId.intValue(), CameraAdvancedExtensionSessionImpl.initializeParcelable(result));
                }
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify capture result, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession session, CaptureRequest request, CaptureFailure failure) {
            try {
                if (!(request.getTag() instanceof Integer)) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture request tag!");
                } else {
                    Integer requestId = (Integer) request.getTag();
                    android.hardware.camera2.extension.CaptureFailure captureFailure = new android.hardware.camera2.extension.CaptureFailure();
                    captureFailure.request = request;
                    captureFailure.reason = failure.getReason();
                    captureFailure.errorPhysicalCameraId = failure.getPhysicalCameraId();
                    captureFailure.frameNumber = failure.getFrameNumber();
                    captureFailure.sequenceId = failure.getSequenceId();
                    captureFailure.dropped = !failure.wasImageCaptured();
                    this.mCallback.onCaptureFailed(requestId.intValue(), captureFailure);
                }
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify capture failure, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession session, CaptureRequest request, CaptureResult partialResult) {
            try {
                if (!(request.getTag() instanceof Integer)) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture request tag!");
                } else {
                    Integer requestId = (Integer) request.getTag();
                    this.mCallback.onCaptureProgressed(requestId.intValue(), CameraAdvancedExtensionSessionImpl.initializeParcelable(partialResult));
                }
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify capture partial result, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession session, int sequenceId) {
            try {
                this.mCallback.onCaptureSequenceAborted(sequenceId);
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify aborted sequence, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession session, int sequenceId, long frameNumber) {
            try {
                this.mCallback.onCaptureSequenceCompleted(sequenceId, frameNumber);
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify sequence complete, extension service doesn't respond!");
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession session, CaptureRequest request, long timestamp, long frameNumber) {
            try {
                if (!(request.getTag() instanceof Integer)) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid capture request tag!");
                } else {
                    Integer requestId = (Integer) request.getTag();
                    this.mCallback.onCaptureStarted(requestId.intValue(), frameNumber, timestamp);
                }
            } catch (RemoteException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to notify capture started, extension service doesn't respond!");
            }
        }
    }

    private static final class ImageReaderHandler implements ImageReader.OnImageAvailableListener {
        private final IImageProcessorImpl mIImageProcessor;
        private final OutputConfigId mOutputConfigId;
        private final String mPhysicalCameraId;

        /* synthetic */ ImageReaderHandler(int i, IImageProcessorImpl iImageProcessorImpl, String str, ImageReaderHandlerIA imageReaderHandlerIA) {
            this(i, iImageProcessorImpl, str);
        }

        private ImageReaderHandler(int outputConfigId, IImageProcessorImpl iImageProcessor, String physicalCameraId) {
            this.mOutputConfigId = new OutputConfigId();
            this.mOutputConfigId.id = outputConfigId;
            this.mIImageProcessor = iImageProcessor;
            this.mPhysicalCameraId = physicalCameraId;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader reader) {
            if (this.mIImageProcessor == null) {
                return;
            }
            try {
                Image img = reader.acquireNextImage();
                if (img == null) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Invalid image!");
                    return;
                }
                try {
                    reader.detachImage(img);
                    ParcelImage parcelImage = new ParcelImage();
                    parcelImage.buffer = img.getHardwareBuffer();
                    try {
                        SyncFence fd = img.getFence();
                        if (fd.isValid()) {
                            parcelImage.fence = fd.getFdDup();
                        }
                    } catch (IOException e) {
                        Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to parcel buffer fence!");
                    }
                    parcelImage.width = img.getWidth();
                    parcelImage.height = img.getHeight();
                    parcelImage.format = img.getFormat();
                    parcelImage.timestamp = img.getTimestamp();
                    parcelImage.transform = img.getTransform();
                    parcelImage.scalingMode = img.getScalingMode();
                    parcelImage.planeCount = img.getPlaneCount();
                    parcelImage.crop = img.getCropRect();
                    try {
                        try {
                            this.mIImageProcessor.onNextImageAvailable(this.mOutputConfigId, parcelImage, this.mPhysicalCameraId);
                        } finally {
                            parcelImage.buffer.close();
                            img.close();
                        }
                    } catch (RemoteException e2) {
                        Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to propagate image buffer on output surface id: " + this.mOutputConfigId + " extension service does not respond!");
                    }
                } catch (Exception e3) {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to detach image");
                    img.close();
                }
            } catch (IllegalStateException e4) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to acquire image, too many images pending!");
            }
        }
    }

    private final class RequestProcessor extends IRequestProcessorImpl.Stub {
        /* synthetic */ RequestProcessor(CameraAdvancedExtensionSessionImpl cameraAdvancedExtensionSessionImpl, RequestProcessorIA requestProcessorIA) {
            this();
        }

        private RequestProcessor() {
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public void setImageProcessor(OutputConfigId outputConfigId, IImageProcessorImpl imageProcessor) {
            synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                if (CameraAdvancedExtensionSessionImpl.this.mReaderMap.containsKey(Integer.valueOf(outputConfigId.id))) {
                    ImageReader reader = (ImageReader) CameraAdvancedExtensionSessionImpl.this.mReaderMap.get(Integer.valueOf(outputConfigId.id));
                    if (CameraAdvancedExtensionSessionImpl.this.mCameraConfigMap.containsKey(reader.getSurface())) {
                        String physicalCameraId = ((CameraOutputConfig) CameraAdvancedExtensionSessionImpl.this.mCameraConfigMap.get(reader.getSurface())).physicalCameraId;
                        reader.setOnImageAvailableListener(new ImageReaderHandler(outputConfigId.id, imageProcessor, physicalCameraId), CameraAdvancedExtensionSessionImpl.this.mHandler);
                    } else {
                        Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Camera output configuration for ImageReader with  config Id " + outputConfigId.id + " not found!");
                    }
                } else {
                    Log.e(CameraAdvancedExtensionSessionImpl.TAG, "ImageReader with output config id: " + outputConfigId.id + " not found!");
                }
            }
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public int submit(Request request, IRequestCallback callback) {
            ArrayList<Request> captureList = new ArrayList<>();
            captureList.add(request);
            return submitBurst(captureList, callback);
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public int submitBurst(List<Request> requests, IRequestCallback callback) {
            int seqId = -1;
            try {
            } catch (CameraAccessException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to submit capture requests!");
            } catch (IllegalStateException e2) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Capture session closed!");
            }
            synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                if (!CameraAdvancedExtensionSessionImpl.this.mInitialized) {
                    return -1;
                }
                CaptureCallbackHandler captureCallback = CameraAdvancedExtensionSessionImpl.this.new CaptureCallbackHandler(callback);
                ArrayList<CaptureRequest> captureRequests = new ArrayList<>();
                for (Request request : requests) {
                    captureRequests.add(CameraAdvancedExtensionSessionImpl.initializeCaptureRequest(CameraAdvancedExtensionSessionImpl.this.mCameraDevice, request, CameraAdvancedExtensionSessionImpl.this.mCameraConfigMap));
                }
                seqId = CameraAdvancedExtensionSessionImpl.this.mCaptureSession.captureBurstRequests(captureRequests, new CameraExtensionUtils.HandlerExecutor(CameraAdvancedExtensionSessionImpl.this.mHandler), captureCallback);
                return seqId;
            }
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public int setRepeating(Request request, IRequestCallback callback) {
            int seqId = -1;
            try {
            } catch (CameraAccessException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed to enable repeating request!");
            } catch (IllegalStateException e2) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Capture session closed!");
            }
            synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                if (!CameraAdvancedExtensionSessionImpl.this.mInitialized) {
                    return -1;
                }
                CaptureRequest repeatingRequest = CameraAdvancedExtensionSessionImpl.initializeCaptureRequest(CameraAdvancedExtensionSessionImpl.this.mCameraDevice, request, CameraAdvancedExtensionSessionImpl.this.mCameraConfigMap);
                CaptureCallbackHandler captureCallback = CameraAdvancedExtensionSessionImpl.this.new CaptureCallbackHandler(callback);
                seqId = CameraAdvancedExtensionSessionImpl.this.mCaptureSession.setSingleRepeatingRequest(repeatingRequest, new CameraExtensionUtils.HandlerExecutor(CameraAdvancedExtensionSessionImpl.this.mHandler), captureCallback);
                return seqId;
            }
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public void abortCaptures() {
            try {
                synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                    if (CameraAdvancedExtensionSessionImpl.this.mInitialized) {
                        CameraAdvancedExtensionSessionImpl.this.mCaptureSession.abortCaptures();
                    }
                }
            } catch (CameraAccessException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed during capture abort!");
            } catch (IllegalStateException e2) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Capture session closed!");
            }
        }

        @Override // android.hardware.camera2.extension.IRequestProcessorImpl
        public void stopRepeating() {
            try {
                synchronized (CameraAdvancedExtensionSessionImpl.this.mInterfaceLock) {
                    if (CameraAdvancedExtensionSessionImpl.this.mInitialized) {
                        CameraAdvancedExtensionSessionImpl.this.mCaptureSession.stopRepeating();
                    }
                }
            } catch (CameraAccessException e) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Failed during repeating capture stop!");
            } catch (IllegalStateException e2) {
                Log.e(CameraAdvancedExtensionSessionImpl.TAG, "Capture session closed!");
            }
        }
    }

    public static CaptureRequest initializeCaptureRequest(CameraDevice cameraDevice, Request request, HashMap<Surface, CameraOutputConfig> surfaceIdMap) throws CameraAccessException {
        CaptureRequest.Builder builder = cameraDevice.createCaptureRequest(request.templateId);
        for (OutputConfigId configId : request.targetOutputConfigIds) {
            boolean found = false;
            Iterator<Map.Entry<Surface, CameraOutputConfig>> it = surfaceIdMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Surface, CameraOutputConfig> entry = it.next();
                if (entry.getValue().outputId.id == configId.id) {
                    builder.addTarget(entry.getKey());
                    found = true;
                    break;
                }
            }
            if (!found) {
                Log.e(TAG, "Surface with output id: " + configId.id + " not found among registered camera outputs!");
            }
        }
        builder.setTag(Integer.valueOf(request.requestId));
        CaptureRequest ret = builder.build();
        CameraMetadataNative.update(ret.getNativeMetadata(), request.parameters);
        return ret;
    }

    private Surface initializeSurface(CameraOutputConfig output) {
        switch (output.type) {
            case 0:
                if (output.surface == null) {
                    Log.w(TAG, "Unsupported client output id: " + output.outputId.id + ", skipping!");
                    return null;
                }
                return output.surface;
            case 1:
                if (output.imageFormat == 0 || output.size.width <= 0 || output.size.height <= 0) {
                    Log.w(TAG, "Unsupported client output id: " + output.outputId.id + ", skipping!");
                    return null;
                }
                ImageReader reader = ImageReader.newInstance(output.size.width, output.size.height, output.imageFormat, output.capacity, output.usage);
                this.mReaderMap.put(Integer.valueOf(output.outputId.id), reader);
                return reader.getSurface();
            default:
                throw new IllegalArgumentException("Unsupported output config type: " + output.type);
        }
    }
}
