package android.view;

import android.Manifest;
import android.animation.AnimationHandler;
import android.animation.LayoutTransition;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.CrossDeviceManager;
import android.app.ICompatCameraControlCallback;
import android.app.NativeActivity;
import android.app.PendingIntent$$ExternalSyntheticLambda0;
import android.app.ResourcesManager;
import android.app.WindowConfiguration;
import android.app.servertransaction.WindowStateTransactionItem;
import android.app.slice.Slice;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.ContentObserver;
import android.graphics.BLASTBufferQueue;
import android.graphics.Canvas;
import android.graphics.FrameInfo;
import android.graphics.HDRRegion;
import android.graphics.HardwareRenderer;
import android.graphics.HardwareRendererObserver;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.SyncFence;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayManagerGlobal;
import android.hardware.gnss.GnssSignalType;
import android.hardware.input.InputManagerGlobal;
import android.hardware.input.InputSettings;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.AudioManager;
import android.media.MediaMetrics;
import android.media.TtmlUtils;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.FtBuild;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.sysprop.DisplayProperties;
import android.sysprop.ViewProperties;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.DisplayMetrics;
import android.util.EventLog;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.LongArray;
import android.util.MergedConfiguration;
import android.util.NtpTrustedTime;
import android.util.Slog;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.VivoMwUtils;
import android.util.proto.ProtoOutputStream;
import android.view.ActionMode;
import android.view.AttachedSurfaceControl;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.ISensitiveContentProtectionManager;
import android.view.IWindow;
import android.view.InputQueue;
import android.view.InsetsSourceControl;
import android.view.KeyCharacterMap;
import android.view.ScrollCaptureResponse;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.ThreadedRenderer;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityInteractionClient;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeIdManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.accessibility.AccessibilityWindowAttributes;
import android.view.accessibility.IAccessibilityEmbeddedConnection;
import android.view.accessibility.IAccessibilityInteractionConnection;
import android.view.accessibility.IAccessibilityInteractionConnectionCallback;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.autofill.AutofillManager;
import android.view.blur.IVivoBlurRender;
import android.view.contentcapture.ContentCaptureManager;
import android.view.contentcapture.ContentCaptureSession;
import android.view.flags.Flags;
import android.view.inputmethod.ImeTracker;
import android.view.inputmethod.InputMethodManager;
import android.widget.Scroller;
import android.window.ActivityWindowInfo;
import android.window.BackEvent;
import android.window.ClientWindowFrames;
import android.window.CompatOnBackInvokedCallback;
import android.window.InputTransferToken;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import android.window.ScreenCapture;
import android.window.SurfaceSyncGroup;
import android.window.WindowAnimBoostManager;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.internal.R;
import com.android.internal.content.NativeLibraryHelper;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.internal.graphics.drawable.XdrEffectDrawable;
import com.android.internal.inputmethod.ImeTracing;
import com.android.internal.inputmethod.InputMethodDebug;
import com.android.internal.os.IResultReceiver;
import com.android.internal.os.IVivoStats;
import com.android.internal.os.SomeArgs;
import com.android.internal.policy.DecorContext;
import com.android.internal.policy.DecorView;
import com.android.internal.policy.PhoneFallbackEventHandler;
import com.android.internal.util.FastPrintWriter;
import com.android.internal.view.BaseSurfaceHolder;
import com.android.internal.view.RootViewSurfaceTaker;
import com.android.internal.view.SurfaceCallbackHelper;
import com.android.modules.expresslog.Counter;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import com.vivo.softopt.ISoftFPSManager;
import com.vivo.softopt.SoftFPSUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import libcore.io.IoUtils;
import vivo.app.VivoFrameworkFactory;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.gfxdisp.AbsVivoGfxDisplayManager;
import vivo.app.vivocast.VivoCastAppManager;
import vivo.app.vivocast.VivoCastUtils;
import vivo.common.AbsVivoColorManager;
import vivo.util.CastLog;
import vivo.util.VSlog;

/* loaded from: classes4.dex */
public class ViewRootImpl implements ViewParent, View.AttachInfo.Callbacks, ThreadedRenderer.DrawCallbacks, AttachedSurfaceControl {
    public static final boolean CLIENT_IMMERSIVE_CONFIRMATION;
    public static final boolean CLIENT_TRANSIENT;
    private static final int CONTENT_CAPTURE_ENABLED_FALSE = 2;
    private static final int CONTENT_CAPTURE_ENABLED_NOT_CHECKED = 0;
    private static final int CONTENT_CAPTURE_ENABLED_TRUE = 1;
    private static boolean DEBUG_RELAYOUT = false;
    private static boolean DEBUG_TRAVERSAL = false;
    static final boolean DEBUG_VIEWDRAG;
    private static final boolean ENABLE_INPUT_LATENCY_TRACKING = true;
    private static final boolean FOLDABLE_DEVICE_SUPPORT;
    private static final float FOLD_RATIO = 1.8f;
    private static final int FRAME_RATE_BOOST_TIME = 3000;
    private static final int FRAME_RATE_CATEGORY_COUNT = 5;
    private static final int FRAME_RATE_SETTING_REEVALUATE_TIME = 100;
    private static final int FRAME_RATE_TOUCH_BOOST_TIME = 3000;
    private static boolean HAD_TRIGGER_DUMP = false;
    private static final int IDLE_TIME_MILLIS = 750;
    private static final int INFREQUENT_UPDATE_COUNTS = 2;
    private static final int INFREQUENT_UPDATE_INTERVAL_MILLIS = 100;
    public static final int INTERMITTENT_STATE_INTERMITTENT = 0;
    public static final int INTERMITTENT_STATE_IN_TRANSITION = -1;
    public static final int INTERMITTENT_STATE_NOT_INTERMITTENT = 1;
    private static final int INVALID_VALUE = Integer.MIN_VALUE;
    private static final int KEEP_CLEAR_AREA_REPORT_RATE_MILLIS = 100;
    private static final int LOGTAG_INPUT_FOCUS = 62001;
    private static final int LOGTAG_VIEWROOT_DRAW_EVENT = 60004;
    private static final int MAX_QUEUED_INPUT_EVENT_POOL_SIZE = 10;
    static final int MAX_TRACKBALL_DELAY = 250;
    private static final int MSG_CHECK_FOCUS = 13;
    private static final int MSG_CHECK_INVALIDATION_IDLE = 40;
    private static final int MSG_CLEAR_ACCESSIBILITY_FOCUS_HOST = 21;
    private static final int MSG_CLOSE_SYSTEM_DIALOGS = 14;
    private static final int MSG_DECOR_VIEW_GESTURE_INTERCEPTION = 38;
    private static final int MSG_DIE = 3;
    private static final int MSG_DISPATCH_APP_VISIBILITY = 8;
    private static final int MSG_DISPATCH_DRAG_EVENT = 15;
    private static final int MSG_DISPATCH_DRAG_LOCATION_EVENT = 16;
    private static final int MSG_DISPATCH_GET_NEW_SURFACE = 9;
    private static final int MSG_DISPATCH_INPUT_EVENT = 7;
    private static final int MSG_DISPATCH_KEY_FROM_AUTOFILL = 12;
    private static final int MSG_DISPATCH_KEY_FROM_IME = 11;
    private static final int MSG_DISPATCH_SYSTEM_UI_VISIBILITY = 17;
    private static final int MSG_DISPATCH_WINDOW_SHOWN = 25;
    private static final int MSG_FRAME_RATE_SETTING = 42;
    private static final int MSG_HIDE_INSETS = 32;
    private static final int MSG_INSETS_CONTROL_CHANGED = 29;
    private static final int MSG_INVALIDATE = 1;
    private static final int MSG_INVALIDATE_RECT = 2;
    private static final int MSG_INVALIDATE_WORLD = 22;
    private static final int MSG_KEEP_CLEAR_RECTS_CHANGED = 35;
    private static final int MSG_PAUSED_FOR_SYNC_TIMEOUT = 37;
    private static final int MSG_POINTER_CAPTURE_CHANGED = 28;
    private static final int MSG_PROCESS_INPUT_EVENTS = 19;
    private static final int MSG_REFRESH_POINTER_ICON = 41;
    private static final int MSG_REPORT_KEEP_CLEAR_RECTS = 36;
    private static final int MSG_REQUEST_KEYBOARD_SHORTCUTS = 26;
    private static final int MSG_REQUEST_SCROLL_CAPTURE = 33;
    private static final int MSG_RESIZED = 4;
    private static final int MSG_RESIZED_REPORT = 5;
    private static final int MSG_SHOW_INSETS = 31;
    private static final int MSG_SYNTHESIZE_INPUT_EVENT = 24;
    private static final int MSG_SYSTEM_GESTURE_EXCLUSION_CHANGED = 30;
    private static final int MSG_TOUCH_BOOST_TIMEOUT = 39;
    private static final int MSG_UPDATE_CONFIGURATION = 18;
    private static final int MSG_WINDOW_FOCUS_CHANGED = 6;
    private static final int MSG_WINDOW_MOVED = 23;
    private static final int MSG_WINDOW_TOUCH_MODE_CHANGED = 34;
    private static final boolean MT_RENDERER_AVAILABLE = true;
    private static final long NANOS_PER_MILLI = 1000000;
    private static final long NANOS_PER_SEC = 1000000000;
    private static final boolean N_ENABLE;
    private static final String PROPERTY_PROFILE_RENDERING = "viewroot.profile_rendering";
    private static final int SCROLL_CAPTURE_REQUEST_TIMEOUT_MILLIS = 2500;
    private static final String TAG = "ViewRootImpl";
    private static final boolean TRY_RESET_DISPLAY_STATE = true;
    private static final int UNSET_SYNC_ID = -1;
    private static final boolean USE_ASYNC_PERFORM_HAPTIC_FEEDBACK = true;
    private static final int WMS_SYNC_MERGED = 3;
    private static final int WMS_SYNC_NONE = 0;
    private static final int WMS_SYNC_PENDING = 1;
    private static final int WMS_SYNC_RETURNED = 2;
    public static final boolean mColorManageOffIfEnhanceMode;
    public static final boolean mColorManageOffIfManagedMode;
    static final Interpolator mResizeInterpolator;
    private static boolean sAlwaysAssignFocus;
    private static volatile boolean sAnrReported;
    private static boolean sCompatibilityDone;
    private static final ArrayList<ConfigChangedCallback> sConfigCallbacks;
    private static final boolean sEnableVrr;
    static boolean sFirstDrawComplete;
    static final ArrayList<Runnable> sFirstDrawHandlers;
    private static int sNumSyncsInProgress;
    static final ThreadLocal<HandlerActionQueue> sRunQueues;
    private static boolean sSurfaceFlingerBugfixFlagValue;
    private static final Object sSyncProgressLock;
    private static boolean sToolkitEnableInvalidateCheckThreadFlagValue;
    private static boolean sToolkitFrameRateFunctionEnablingReadOnlyFlagValue;
    private static boolean sToolkitFrameRateTypingReadOnlyFlagValue;
    private static boolean sToolkitFrameRateVelocityMappingReadOnlyFlagValue;
    private static final boolean sToolkitFrameRateViewEnablingReadOnlyFlagValue;
    private static boolean sToolkitMetricsForFrameRateDecisionFlagValue;
    private static boolean sToolkitSetFrameRateReadOnlyFlagValue;
    static BLASTBufferQueue.TransactionHangCallback sTransactionHangCallback;
    private boolean isConfigChangesForFold;
    private AbsVivoColorManager mAbsVivoColorManager;
    private IAccessibilityEmbeddedConnection mAccessibilityEmbeddedConnection;
    View mAccessibilityFocusedHost;
    AccessibilityNodeInfo mAccessibilityFocusedVirtualView;
    final AccessibilityInteractionConnectionManager mAccessibilityInteractionConnectionManager;
    AccessibilityInteractionController mAccessibilityInteractionController;
    final AccessibilityManager mAccessibilityManager;
    private AccessibilityWindowAttributes mAccessibilityWindowAttributes;
    private SurfaceSyncGroup mActiveSurfaceSyncGroup;
    private ActivityConfigCallback mActivityConfigCallback;
    boolean mAdded;
    boolean mAddedTouchMode;
    private final boolean mAppStartInfoTimestampsFlagValue;
    private AtomicBoolean mAppStartTimestampsSent;
    private boolean mAppStartTrackingStarted;
    private boolean mAppVisibilityChanged;
    boolean mAppVisible;
    boolean mApplyInsetsRequested;
    final View.AttachInfo mAttachInfo;
    AudioManager mAudioManager;
    private volatile ArrayList<Integer> mBarrierList;
    final String mBasePackageName;
    private IBinder mBbqApplyToken;
    private BLASTBufferQueue mBlastBufferQueue;
    private final BackgroundBlurDrawable.Aggregator mBlurRegionAggregator;
    private SurfaceControl mBoundsLayer;
    private int mCanvasOffsetX;
    private int mCanvasOffsetY;
    private boolean mCheckIfCanDraw;
    private final Rect mChildBoundingInsets;
    private boolean mChildBoundingInsetsChanged;
    final Choreographer mChoreographer;
    int mClientWindowLayoutFlags;
    private CompatOnBackInvokedCallback mCompatOnBackInvokedCallback;
    final SystemUiVisibilityInfo mCompatibleVisibilityInfo;
    final ConsumeBatchedInputImmediatelyRunnable mConsumeBatchedInputImmediatelyRunnable;
    boolean mConsumeBatchedInputImmediatelyScheduled;
    boolean mConsumeBatchedInputScheduled;
    final ConsumeBatchedInputRunnable mConsumedBatchedInputRunnable;
    int mContentCaptureEnabled;
    public final Context mContext;
    int mCurScrollY;
    View mCurrentDragView;
    private final int mDensity;
    private Rect mDirty;
    int mDispatchedSystemBarAppearance;
    int mDispatchedSystemUiVisibility;
    Display mDisplay;
    boolean mDisplayDecorationCached;
    int mDisplayHeight;
    private final DisplayManager.DisplayListener mDisplayListener;
    ClipDescription mDragDescription;
    final PointF mDragPoint;
    private boolean mDragResizing;
    boolean mDrawingAllowed;
    private boolean mDrawnThisFrame;
    private boolean mDrewOnceForSync;
    boolean mDroppable;
    final Executor mExecutor;
    final boolean mExtraDisplayListenerLogging;
    FallbackEventHandler mFallbackEventHandler;
    private boolean mFastScrollSoundEffectsEnabled;
    boolean mFirst;
    boolean mFirstDrag;
    private long mFirstFramePresentedTimeNs;
    InputStage mFirstInputStage;
    InputStage mFirstPostImeInputStage;
    InsetsSourceControl[] mFirstWaitMsgControl;
    private boolean mForceDecorViewVisibility;
    private int mForceInvertEnabled;
    private ContentObserver mForceInvertObserver;
    private boolean mForceNextConfigUpdate;
    boolean mForceNextWindowRelayout;
    private int mFpsNumFrames;
    private long mFpsPrevTime;
    private long mFpsStartTime;
    private String mFpsTraceName;
    public int mFrame;
    private int mFrameFlags;
    private int mFrameRateCategoryChangeReason;
    private int mFrameRateCategoryHighCount;
    private int mFrameRateCategoryHighHintCount;
    private int mFrameRateCategoryLowCount;
    private int mFrameRateCategoryNormalCount;
    private String mFrameRateCategoryView;
    int mFrameRateCompatibility;
    private final SurfaceControl.Transaction mFrameRateTransaction;
    private FrameworkAdapterFactory mFrameworkAdapterFactory;
    boolean mFullRedrawNeeded;
    private final ViewRootRectTracker mGestureExclusionTracker;
    final ViewRootHandler mHandler;
    boolean mHandlingLayoutInLayoutRequest;
    private final HandwritingInitiator mHandwritingInitiator;
    HardwareRendererObserver mHardwareRendererObserver;
    int mHardwareXOffset;
    int mHardwareYOffset;
    private boolean mHasPendingKeepClearAreaChange;
    boolean mHasPendingTransactions;
    private final HdrRenderState mHdrRenderState;
    int mHeight;
    private final int mHeightPixels;
    final HighContrastTextManager mHighContrastTextManager;
    public long mIdent;
    private final ImeBackAnimationController mImeBackAnimationController;
    private final ImeFocusController mImeFocusController;
    private boolean mInLayout;
    private int mInfrequentUpdateCount;
    private final InputEventCompatProcessor mInputCompatProcessor;
    private final InputEventAssigner mInputEventAssigner;
    protected final InputEventConsistencyVerifier mInputEventConsistencyVerifier;
    private WindowInputEventReceiver mInputEventReceiver;
    InputQueue mInputQueue;
    InputQueue.Callback mInputQueueCallback;
    private boolean mInsetsAnimationRunning;
    private final InsetsController mInsetsController;
    private float mInvCompatScale;
    final InvalidateOnAnimationRunnable mInvalidateOnAnimationRunnable;
    private boolean mInvalidateRootRequested;
    private boolean mInvalidationIdleMessagePosted;
    boolean mIsAmbientMode;
    public boolean mIsAnimating;
    boolean mIsCreating;
    private boolean mIsCustomBlurMarkerColor;
    private boolean mIsDebugAfterDownUp;
    private boolean mIsDebugSubThreadCrash;
    private boolean mIsDebugSubThreadLog;
    public boolean mIsDelayShowNavForMultiLands;
    boolean mIsDrawing;
    private boolean mIsFrameRateBoosting;
    private boolean mIsFrameRateConflicted;
    boolean mIsInTraversal;
    private boolean mIsNativeActivity;
    private boolean mIsNotificationShade;
    private final boolean mIsStylusPointerIconEnabled;
    private boolean mIsSurfaceOpaque;
    private boolean mIsTouchBoosting;
    private Rect mKeepClearAccessibilityFocusRect;
    private final ViewRootRectTracker mKeepClearRectsTracker;
    private float mLargestChildPercentage;
    private String mLargestViewTraceName;
    private int mLastClickToolType;
    private final Configuration mLastConfigurationFromResources;
    private boolean mLastDrawClearNavRect;
    private boolean mLastDrawScreenOff;
    final ViewTreeObserver.InternalInsetsInfo mLastGivenInsets;
    private final Rect mLastLayoutFrame;
    String mLastPerformDrawSkippedReason;
    String mLastPerformTraversalsSkipDrawReason;
    private float mLastPreferredFrameRate;
    private int mLastPreferredFrameRateCategory;
    String mLastReportNextDrawReason;
    private ActivityWindowInfo mLastReportedActivityWindowInfo;
    private final MergedConfiguration mLastReportedMergedConfiguration;
    WeakReference<View> mLastScrolledFocus;
    private final Point mLastSurfaceSize;
    int mLastSyncSeqId;
    int mLastSystemUiVisibility;
    int mLastTouchDeviceId;
    final PointF mLastTouchPoint;
    int mLastTouchPointerId;
    int mLastTouchSource;
    private boolean mLastTraversalWasVisible;
    private long mLastUpdateTimeMillis;
    private WindowInsets mLastWindowInsets;
    boolean mLayoutRequested;
    ArrayList<View> mLayoutRequesters;
    final IBinder mLeashToken;
    volatile Object mLocalDragState;
    final WindowLeaked mLocation;
    private boolean mMayIgnoreSpecInsets;
    private int mMeasuredHeight;
    private int mMeasuredWidth;
    private int mMinusOneFrameIntervalMillis;
    private int mMinusTwoFrameIntervalMillis;
    private boolean mNeedCheckAndMaybeClearCache;
    private boolean mNeedRelayoutWindow;
    private boolean mNeedsRendererSetup;
    boolean mNewSurfaceNeeded;
    private final int mNoncompatDensity;
    public boolean mNotShowChinBarForIme;
    private final IVivoStats.NoteDrawInfo mNoteInfo;
    private int mNumPausedForSync;
    private final WindowOnBackInvokedDispatcher mOnBackInvokedDispatcher;
    private boolean mOpenTestingLog;
    int mOrigWindowType;
    Rect mOverrideInsetsFrame;
    boolean mPausedForTransition;
    private ActivityWindowInfo mPendingActivityWindowInfo;
    boolean mPendingAlwaysConsumeSystemBars;
    final Rect mPendingBackDropFrame;
    private boolean mPendingDragResizing;
    int mPendingInputEventCount;
    QueuedInputEvent mPendingInputEventHead;
    String mPendingInputEventQueueLengthCounterName;
    QueuedInputEvent mPendingInputEventTail;
    private final MergedConfiguration mPendingMergedConfiguration;
    private SurfaceControl.Transaction mPendingTransaction;
    private ArrayList<LayoutTransition> mPendingTransitions;
    boolean mPerformContentCapture;
    boolean mPointerCapture;
    private MotionEvent mPointerIconEvent;
    private float mPreferredFrameRate;
    private int mPreferredFrameRateCategory;
    private long mPreviousFrameDrawnTime;
    private SurfaceSyncGroup mPreviousSyncSafeguard;
    private final Object mPreviousSyncSafeguardLock;
    Region mPreviousTouchableRegion;
    private int mPreviousTransformHint;
    final Region mPreviousTransparentRegion;
    boolean mProcessInputEventsScheduled;
    private boolean mProcessingBackKey;
    private boolean mProfile;
    private boolean mProfileRendering;
    private QueuedInputEvent mQueuedInputEventPool;
    private int mQueuedInputEventPoolSize;
    private final RemoteTaskWindowInsetHelper mRTWindowInsetHelper;
    private boolean mRefreshOnChinBarIfFirstDraw;
    private final Bundle mRelayoutBundle;
    private boolean mRelayoutRequested;
    private final WindowRelayoutResult mRelayoutResult;
    private int mRelayoutSeq;
    private boolean mRemoved;
    private Choreographer.FrameCallback mRenderProfiler;
    private boolean mRenderProfilingEnabled;
    private long mRenderThreadDrawStartTimeNs;
    private boolean mReportMainColor;
    boolean mReportNextDraw;
    private PointerIcon mResolvedPointerIcon;
    private HashSet<ScrollCaptureCallback> mRootScrollCaptureCallbacks;
    private boolean mRotationChanging;
    Paint mRoundDisplayAccessibilityHighlightPaint;
    private Runnable mScheduleTraversalsTask1;
    private long mScrollCaptureRequestTimeout;
    boolean mScrollMayChange;
    int mScrollY;
    Scroller mScroller;
    SendWindowContentChangedAccessibilityEvent mSendWindowContentChangedAccessibilityEvent;
    private final ISensitiveContentProtectionManager mSensitiveContentProtectionService;
    private final Executor mSimpleExecutor;
    private boolean mSkipRelayoutAsyncForRelaunch;
    private ISoftFPSManager mSoftFPSManager;
    private boolean mSoftFPSManagerInit;
    int mSoftInputMode;
    View mStartedDragViewForA11y;
    boolean mStopped;
    public final Surface mSurface;
    private final ArrayList<SurfaceChangedCallback> mSurfaceChangedCallbacks;
    private final SurfaceControl mSurfaceControl;
    BaseSurfaceHolder mSurfaceHolder;
    SurfaceHolder.Callback2 mSurfaceHolderCallback;
    private int mSurfaceSequenceId;
    private final SurfaceSession mSurfaceSession;
    private final Point mSurfaceSize;
    private int mSurfaceViewNum;
    private boolean mSyncBuffer;
    int mSyncSeqId;
    InputStage mSyntheticInputStage;
    private String mTag;
    final int mTargetSdkVersion;
    private final InsetsSourceControl.Array mTempControls;
    HashSet<View> mTempHashSet;
    private final InsetsState mTempInsets;
    private final Rect mTempRect;
    private final WindowConfiguration mTempWinConfig;
    final Thread mThread;
    private ArrayList<View> mThreadedRendererViews;
    private final ClientWindowFrames mTmpFrames;
    final int[] mTmpLocation;
    final TypedValue mTmpValue;
    Region mTouchableRegion;
    private final SurfaceControl.Transaction mTransaction;
    private ArrayList<AttachedSurfaceControl.OnBufferTransformHintChangedListener> mTransformHintListeners;
    CompatibilityInfo.Translator mTranslator;
    final Region mTransparentRegion;
    int mTraversalBarrier;
    final TraversalRunnable mTraversalRunnable;
    public boolean mTraversalScheduled;
    private int mTypesHiddenByFlags;
    boolean mUnbufferedInputDispatch;
    int mUnbufferedInputSource;
    private final UnhandledKeyManager mUnhandledKeyManager;
    private final ViewRootRectTracker mUnrestrictedKeepClearRectsTracker;
    boolean mUpcomingInTouchMode;
    boolean mUpcomingWindowFocus;
    private boolean mUpdateSurfaceNeeded;
    private boolean mUseMTRenderer;
    View mView;
    private final boolean mViewBoundsSandboxingEnabled;
    final ViewConfiguration mViewConfiguration;
    protected final ViewFrameInfo mViewFrameInfo;
    private int mViewLayoutDirectionInitial;
    private boolean mViewMeasureDeferred;
    int mViewVisibility;
    private final Rect mVisRect;
    private AbsVivoGfxDisplayManager mVivoGfxDisplayManager;
    private IVivoStats mVivoStats;
    private IVivoViewRootImpl mVivoViewRootImpl;
    ArrayList<InsetsSourceControl.Array> mWaitMsgControlsList;
    private boolean mWasLastDrawCanceled;
    private ArrayList<String> mWideColorGamutPackageList;
    int mWidth;
    private final int mWidthPixels;
    boolean mWillDrawSoon;
    final Rect mWinFrame;
    private final Rect mWinFrameInScreen;
    final W mWindow;
    public final WindowManager.LayoutParams mWindowAttributes;
    boolean mWindowAttributesChanged;
    final ArrayList<WindowCallbacks> mWindowCallbacks;
    CountDownLatch mWindowDrawCountDown;
    boolean mWindowFocusChanged;
    private final WindowLayout mWindowLayout;
    final IWindowSession mWindowSession;
    private Predicate<KeyEvent> mWindowlessBackKeyCallback;
    private SurfaceSyncGroup mWmsRequestSyncGroup;
    int mWmsRequestSyncGroupState;
    private final XdrEffectDrawable.Aggregator mXdrAggregator;
    private AbsBoostFwkAdapter mboostfwkAdapter;
    private VivoFrameworkFactory vivoTouchscreenFactory;
    public static boolean DBG = false;
    public static boolean LOCAL_LOGV = false;
    public static boolean DEBUG_DRAW = LOCAL_LOGV;
    public static boolean DEBUG_LAYOUT = LOCAL_LOGV;
    public static boolean DEBUG_DIALOG = LOCAL_LOGV;
    public static boolean DEBUG_INPUT_RESIZE = LOCAL_LOGV;
    public static boolean DEBUG_ORIENTATION = LOCAL_LOGV;
    public static boolean DEBUG_TRACKBALL = LOCAL_LOGV;
    public static boolean DEBUG_IMF = LOCAL_LOGV;
    public static boolean DEBUG_CONFIGURATION = LOCAL_LOGV;
    public static boolean DEBUG_FPS = false;
    public static boolean DEBUG_INPUT_STAGES = LOCAL_LOGV;
    public static boolean DEBUG_KEEP_SCREEN_ON = LOCAL_LOGV;
    private static final boolean DEBUG_SENSITIVE_CONTENT = LOCAL_LOGV;
    public static boolean DEBUG_CONTENT_CAPTURE = LOCAL_LOGV;
    public static boolean DEBUG_SCROLL_CAPTURE = LOCAL_LOGV;
    public static boolean DEBUG_TOUCH_NAVIGATION = LOCAL_LOGV;
    public static boolean DEBUG_BLAST = LOCAL_LOGV;

    public interface ConfigChangedCallback {
        void onConfigurationChanged(Configuration configuration);
    }

    static {
        N_ENABLE = FtBuild.getRomVersion() > 14.0f && SystemProperties.getBoolean("persist.vivo.vivoglobaldragdrop", true);
        DEBUG_VIEWDRAG = SystemProperties.getBoolean("persist.vivo.globaldragdebug", true);
        DEBUG_TRAVERSAL = SystemProperties.getBoolean("debug.viewroot.traversal", false);
        HAD_TRIGGER_DUMP = false;
        DEBUG_RELAYOUT = SystemProperties.getBoolean("debug.viewroot.relayoutDebug", false);
        CLIENT_TRANSIENT = SystemProperties.getBoolean("persist.wm.debug.client_transient", false);
        CLIENT_IMMERSIVE_CONFIRMATION = SystemProperties.getBoolean("persist.wm.debug.client_immersive_confirmation", false);
        sRunQueues = new ThreadLocal<>();
        sFirstDrawHandlers = new ArrayList<>();
        sFirstDrawComplete = false;
        sConfigCallbacks = new ArrayList<>();
        sCompatibilityDone = false;
        mResizeInterpolator = new AccelerateDecelerateInterpolator();
        sSyncProgressLock = new Object();
        sNumSyncsInProgress = 0;
        sAnrReported = false;
        sTransactionHangCallback = new BLASTBufferQueue.TransactionHangCallback() { // from class: android.view.ViewRootImpl.1
            AnonymousClass1() {
            }

            @Override // android.graphics.BLASTBufferQueue.TransactionHangCallback
            public void onTransactionHang(String reason) {
                if (ViewRootImpl.sAnrReported) {
                    return;
                }
                ViewRootImpl.sAnrReported = true;
                long identityToken = Binder.clearCallingIdentity();
                try {
                    ActivityManager.getService().appNotResponding(reason);
                } catch (RemoteException e) {
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(identityToken);
                    throw th;
                }
                Binder.restoreCallingIdentity(identityToken);
            }
        };
        sToolkitFrameRateVelocityMappingReadOnlyFlagValue = Flags.toolkitFrameRateVelocityMappingReadOnly();
        sToolkitEnableInvalidateCheckThreadFlagValue = Flags.enableInvalidateCheckThread();
        sSurfaceFlingerBugfixFlagValue = com.android.graphics.surfaceflinger.flags.Flags.vrrBugfix24q4();
        sEnableVrr = ViewProperties.vrr_enabled().orElse(true).booleanValue();
        sToolkitSetFrameRateReadOnlyFlagValue = Flags.toolkitSetFrameRateReadOnly();
        sToolkitMetricsForFrameRateDecisionFlagValue = Flags.toolkitMetricsForFrameRateDecision();
        sToolkitFrameRateTypingReadOnlyFlagValue = Flags.toolkitFrameRateTypingReadOnly();
        sToolkitFrameRateFunctionEnablingReadOnlyFlagValue = Flags.toolkitFrameRateFunctionEnablingReadOnly();
        sToolkitFrameRateViewEnablingReadOnlyFlagValue = Flags.toolkitFrameRateViewEnablingReadOnly();
        mColorManageOffIfEnhanceMode = "true".equals(FtFeature.getFeatureAttribute("vivo.hardware.color.management", "enhance_mode_color_manage_off", "false"));
        mColorManageOffIfManagedMode = "true".equals(FtFeature.getFeatureAttribute("vivo.hardware.color.management", "managed_mode_color_manage_off", "false"));
        FOLDABLE_DEVICE_SUPPORT = "foldable".equals(FtDeviceInfo.getDeviceType());
    }

    public interface ActivityConfigCallback {
        void requestCompatCameraControl(boolean z, boolean z2, ICompatCameraControlCallback iCompatCameraControlCallback);

        default void onConfigurationChanged(Configuration overrideConfig, int newDisplayId) {
            throw new IllegalStateException("Not implemented");
        }

        default void onConfigurationChanged(Configuration overrideConfig, int newDisplayId, ActivityWindowInfo activityWindowInfo) {
            onConfigurationChanged(overrideConfig, newDisplayId);
        }
    }

    protected FrameInfo getUpdatedFrameInfo() {
        FrameInfo frameInfo = this.mChoreographer.mFrameInfo;
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.updateFrameRateLineInfo(frameInfo);
        }
        this.mViewFrameInfo.populateFrameInfo(frameInfo);
        this.mViewFrameInfo.reset();
        this.mInputEventAssigner.notifyFrameProcessed();
        return frameInfo;
    }

    public ImeFocusController getImeFocusController() {
        return this.mImeFocusController;
    }

    static final class SystemUiVisibilityInfo {
        int globalVisibility;
        int localChanges;
        int localValue;

        SystemUiVisibilityInfo() {
        }
    }

    public HandwritingInitiator getHandwritingInitiator() {
        return this.mHandwritingInitiator;
    }

    /* renamed from: android.view.ViewRootImpl$1 */
    class AnonymousClass1 implements BLASTBufferQueue.TransactionHangCallback {
        AnonymousClass1() {
        }

        @Override // android.graphics.BLASTBufferQueue.TransactionHangCallback
        public void onTransactionHang(String reason) {
            if (ViewRootImpl.sAnrReported) {
                return;
            }
            ViewRootImpl.sAnrReported = true;
            long identityToken = Binder.clearCallingIdentity();
            try {
                ActivityManager.getService().appNotResponding(reason);
            } catch (RemoteException e) {
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(identityToken);
                throw th;
            }
            Binder.restoreCallingIdentity(identityToken);
        }
    }

    public ViewRootImpl(Context context, Display display) {
        this(context, display, WindowManagerGlobal.getWindowSession(), new WindowLayout());
    }

    public ViewRootImpl(Context context, Display display, IWindowSession session, WindowLayout windowLayout) throws Resources.NotFoundException {
        String processName;
        this.isConfigChangesForFold = false;
        this.mDisplayHeight = -1;
        this.mBarrierList = new ArrayList<>();
        this.mIsDebugSubThreadLog = false;
        this.mIsDebugSubThreadCrash = false;
        this.mIsDebugAfterDownUp = false;
        this.mNeedCheckAndMaybeClearCache = false;
        this.mRefreshOnChinBarIfFirstDraw = false;
        this.mTransformHintListeners = new ArrayList<>();
        this.mPreviousTransformHint = 0;
        this.mForceInvertEnabled = Integer.MIN_VALUE;
        this.mNoteInfo = new IVivoStats.NoteDrawInfo();
        this.mFastScrollSoundEffectsEnabled = false;
        this.mWindowCallbacks = new ArrayList<>();
        this.mTmpLocation = new int[2];
        this.mTmpValue = new TypedValue();
        this.mWindowAttributes = new WindowManager.LayoutParams();
        this.mAppVisible = true;
        this.mForceDecorViewVisibility = false;
        this.mOrigWindowType = -1;
        this.mStopped = false;
        this.mIsAmbientMode = false;
        this.mPausedForTransition = false;
        this.mViewFrameInfo = new ViewFrameInfo();
        this.mInputEventAssigner = new InputEventAssigner();
        this.mDisplayDecorationCached = false;
        this.mInfrequentUpdateCount = 0;
        this.mLastUpdateTimeMillis = 0L;
        this.mMinusOneFrameIntervalMillis = 0;
        this.mMinusTwoFrameIntervalMillis = 0;
        this.mInvalidationIdleMessagePosted = false;
        this.mThreadedRendererViews = new ArrayList<>();
        this.mSurfaceSize = new Point();
        this.mLastSurfaceSize = new Point();
        this.mVisRect = new Rect();
        this.mTempRect = new Rect();
        this.mContentCaptureEnabled = 0;
        this.mSyncBuffer = false;
        this.mCheckIfCanDraw = false;
        this.mLastTraversalWasVisible = true;
        this.mDrewOnceForSync = false;
        this.mSyncSeqId = 0;
        this.mLastSyncSeqId = 0;
        this.mPendingTransaction = new SurfaceControl.Transaction();
        this.mUnbufferedInputSource = 0;
        this.mPendingInputEventQueueLengthCounterName = "pq";
        this.mUnhandledKeyManager = new UnhandledKeyManager();
        this.mWindowAttributesChanged = false;
        this.mSurface = new Surface();
        this.mSurfaceControl = new SurfaceControl();
        this.mBbqApplyToken = new Binder();
        this.mHdrRenderState = new HdrRenderState(this);
        this.mSurfaceSession = new SurfaceSession();
        this.mTransaction = new SurfaceControl.Transaction();
        this.mFrameRateTransaction = new SurfaceControl.Transaction();
        this.mTmpFrames = new ClientWindowFrames();
        this.mPendingBackDropFrame = new Rect();
        this.mWinFrameInScreen = new Rect();
        this.mTempInsets = new InsetsState();
        this.mTempControls = new InsetsSourceControl.Array();
        this.mTempWinConfig = new WindowConfiguration();
        this.mInvCompatScale = 1.0f;
        this.mLastGivenInsets = new ViewTreeObserver.InternalInsetsInfo();
        this.mTypesHiddenByFlags = 0;
        this.mLastConfigurationFromResources = new Configuration();
        this.mLastReportedMergedConfiguration = new MergedConfiguration();
        this.mPendingMergedConfiguration = new MergedConfiguration();
        this.mDragPoint = new PointF();
        this.mLastTouchPoint = new PointF();
        this.mLastTouchDeviceId = -1;
        this.mFpsStartTime = -1L;
        this.mFpsPrevTime = -1L;
        this.mPreviousFrameDrawnTime = -1L;
        this.mLargestChildPercentage = 0.0f;
        this.mFrameRateCategoryChangeReason = 0;
        this.mResolvedPointerIcon = null;
        this.mAccessibilityInteractionConnectionManager = new AccessibilityInteractionConnectionManager();
        this.mInLayout = false;
        this.mLayoutRequesters = new ArrayList<>();
        this.mHandlingLayoutInLayoutRequest = false;
        this.mInputEventConsistencyVerifier = InputEventConsistencyVerifier.isInstrumentationEnabled() ? new InputEventConsistencyVerifier(this, 0) : null;
        this.mBlurRegionAggregator = new BackgroundBlurDrawable.Aggregator(this);
        this.mGestureExclusionTracker = new ViewRootRectTracker(new Function() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda14
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((View) obj).getSystemGestureExclusionRects();
            }
        });
        this.mKeepClearRectsTracker = new ViewRootRectTracker(new Function() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda15
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((View) obj).collectPreferKeepClearRects();
            }
        });
        this.mUnrestrictedKeepClearRectsTracker = new ViewRootRectTracker(new Function() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda16
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((View) obj).collectUnrestrictedPreferKeepClearRects();
            }
        });
        this.mPreviousSyncSafeguardLock = new Object();
        this.mNumPausedForSync = 0;
        this.mScrollCaptureRequestTimeout = 2500L;
        this.mSurfaceSequenceId = 0;
        this.mPreferredFrameRateCategory = 0;
        this.mLastPreferredFrameRateCategory = 0;
        this.mPreferredFrameRate = 0.0f;
        this.mLastPreferredFrameRate = 0.0f;
        this.mIsFrameRateBoosting = false;
        this.mIsTouchBoosting = false;
        this.mDrawnThisFrame = false;
        this.mIsFrameRateConflicted = false;
        this.mFrameRateCompatibility = 1;
        this.mFrameRateCategoryHighCount = 0;
        this.mFrameRateCategoryHighHintCount = 0;
        this.mFrameRateCategoryNormalCount = 0;
        this.mFrameRateCategoryLowCount = 0;
        this.mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        this.mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        this.mNeedRelayoutWindow = false;
        this.mRelayoutBundle = com.android.window.flags.Flags.windowSessionRelayoutInfo() ? null : new Bundle();
        this.mRelayoutResult = com.android.window.flags.Flags.windowSessionRelayoutInfo() ? new WindowRelayoutResult(this.mTmpFrames, this.mPendingMergedConfiguration, this.mSurfaceControl, this.mTempInsets, this.mTempControls) : null;
        this.mChildBoundingInsets = new Rect();
        this.mChildBoundingInsetsChanged = false;
        this.mTag = TAG;
        this.mAppStartTimestampsSent = new AtomicBoolean(false);
        this.mAppStartTrackingStarted = false;
        this.mRenderThreadDrawStartTimeNs = -1L;
        this.mFirstFramePresentedTimeNs = -1L;
        this.mPointerIconEvent = null;
        this.mIsNotificationShade = false;
        this.mReportMainColor = false;
        this.mSkipRelayoutAsyncForRelaunch = false;
        this.mIsNativeActivity = false;
        this.mIsCustomBlurMarkerColor = false;
        this.mIsDelayShowNavForMultiLands = false;
        this.mProfile = false;
        this.mDisplayListener = new DisplayManager.DisplayListener() { // from class: android.view.ViewRootImpl.4
            AnonymousClass4() {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int displayId) {
                if (ViewRootImpl.this.mExtraDisplayListenerLogging) {
                    Slog.i(ViewRootImpl.this.mTag, "Received onDisplayChanged - " + ViewRootImpl.this.mView);
                }
                if (ViewRootImpl.this.mView != null && ViewRootImpl.this.mDisplay.getDisplayId() == displayId) {
                    int oldDisplayState = ViewRootImpl.this.mAttachInfo.mDisplayState;
                    int newDisplayState = ViewRootImpl.this.mDisplay.getState();
                    if (ViewRootImpl.this.mExtraDisplayListenerLogging) {
                        Slog.i(ViewRootImpl.this.mTag, "DisplayState - old: " + oldDisplayState + ", new: " + newDisplayState);
                    }
                    if (Trace.isTagEnabled(32L)) {
                        Trace.traceCounter(32L, "vri#screenState[" + ViewRootImpl.this.mTag + "] state=", newDisplayState);
                    }
                    if (oldDisplayState != newDisplayState) {
                        Trace.traceBegin(8L, "onDisplayChanged: " + ((Object) ViewRootImpl.this.getTitle()) + ", newDisplayState = " + newDisplayState);
                        ViewRootImpl.this.mAttachInfo.mDisplayState = newDisplayState;
                        if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                            ViewRootImpl.this.mVivoViewRootImpl.onDisplayStateChanged(newDisplayState);
                        }
                        ViewRootImpl.this.pokeDrawLockIfNeeded();
                        if (oldDisplayState != 0) {
                            int oldScreenState = toViewScreenState(oldDisplayState);
                            int newScreenState = toViewScreenState(newDisplayState);
                            if (oldScreenState != newScreenState) {
                                ViewRootImpl.this.mView.dispatchScreenStateChanged(newScreenState);
                            }
                            if (oldDisplayState == 1) {
                                ViewRootImpl.this.mFullRedrawNeeded = true;
                                ViewRootImpl.this.scheduleTraversals();
                            }
                        }
                        Trace.traceEnd(8L);
                    }
                }
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int displayId) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int displayId) {
            }

            private int toViewScreenState(int displayState) {
                if (displayState != 1) {
                    return 1;
                }
                return 0;
            }
        };
        this.mSurfaceChangedCallbacks = new ArrayList<>();
        this.mSurfaceViewNum = 0;
        this.mSoftFPSManager = null;
        this.mSoftFPSManagerInit = false;
        this.mScheduleTraversalsTask1 = new Runnable() { // from class: android.view.ViewRootImpl.5
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewRootImpl.this.mTraversalScheduled = false;
                ViewRootImpl.this.scheduleTraversals();
            }
        };
        this.mHandler = new ViewRootHandler();
        this.mExecutor = new Executor() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda17
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f$0.lambda$new$9(runnable);
            }
        };
        this.mDroppable = true;
        this.mFirstDrag = true;
        this.mWaitMsgControlsList = new ArrayList<>();
        this.mFirstWaitMsgControl = null;
        this.mTraversalRunnable = new TraversalRunnable();
        this.mConsumedBatchedInputRunnable = new ConsumeBatchedInputRunnable();
        this.mConsumeBatchedInputImmediatelyRunnable = new ConsumeBatchedInputImmediatelyRunnable();
        this.mInvalidateOnAnimationRunnable = new InvalidateOnAnimationRunnable();
        this.mFrame = 0;
        this.mSimpleExecutor = new PendingIntent$$ExternalSyntheticLambda0();
        this.mXdrAggregator = new XdrEffectDrawable.Aggregator(this);
        this.mMayIgnoreSpecInsets = false;
        this.mNotShowChinBarForIme = false;
        this.mLastDrawClearNavRect = false;
        this.mContext = context;
        this.mWindowSession = session;
        this.mWindowLayout = windowLayout;
        this.mDisplay = display;
        this.mBasePackageName = context.getBasePackageName();
        String name = DisplayProperties.debug_vri_package().orElse(null);
        this.mExtraDisplayListenerLogging = !TextUtils.isEmpty(name) && name.equals(this.mBasePackageName);
        this.mThread = Thread.currentThread();
        this.mLocation = new WindowLeaked(null);
        this.mLocation.fillInStackTrace();
        this.mWidth = -1;
        this.mHeight = -1;
        this.mDirty = new Rect();
        this.mWinFrame = new Rect();
        this.mLastLayoutFrame = new Rect();
        this.mWindow = new W(this);
        this.mLeashToken = new Binder();
        this.mTargetSdkVersion = context.getApplicationInfo().targetSdkVersion;
        this.mViewVisibility = 8;
        this.mTransparentRegion = new Region();
        this.mPreviousTransparentRegion = new Region();
        this.mFirst = true;
        this.mPerformContentCapture = true;
        this.mAdded = false;
        this.mAttachInfo = new View.AttachInfo(this.mWindowSession, this.mWindow, display, this, this.mHandler, this, context);
        this.mCompatibleVisibilityInfo = new SystemUiVisibilityInfo();
        this.mAccessibilityManager = AccessibilityManager.getInstance(context);
        this.mHighContrastTextManager = new HighContrastTextManager();
        this.mViewConfiguration = ViewConfiguration.get(context);
        this.mDensity = context.getResources().getDisplayMetrics().densityDpi;
        this.mNoncompatDensity = context.getResources().getDisplayMetrics().noncompatDensityDpi;
        this.mWidthPixels = context.getResources().getDisplayMetrics().widthPixels;
        this.mHeightPixels = context.getResources().getDisplayMetrics().heightPixels;
        this.mFallbackEventHandler = new PhoneFallbackEventHandler(context);
        this.mChoreographer = Choreographer.getInstance();
        this.mInsetsController = new InsetsController(new ViewRootInsetsControllerHost(this));
        this.mImeBackAnimationController = new ImeBackAnimationController(this, this.mInsetsController);
        this.mHandwritingInitiator = new HandwritingInitiator(this.mViewConfiguration, (InputMethodManager) this.mContext.getSystemService(InputMethodManager.class));
        this.mViewBoundsSandboxingEnabled = getViewBoundsSandboxingEnabled();
        this.mIsStylusPointerIconEnabled = InputSettings.isStylusPointerIconEnabled(this.mContext);
        String processorOverrideName = context.getResources().getString(R.string.config_inputEventCompatProcessorOverrideClassName);
        if (processorOverrideName.isEmpty()) {
            this.mInputCompatProcessor = new InputEventCompatProcessor(context);
        } else {
            InputEventCompatProcessor compatProcessor = null;
            try {
                compatProcessor = (InputEventCompatProcessor) Class.forName(processorOverrideName).getConstructor(Context.class).newInstance(context);
            } catch (Exception e) {
                Log.e(TAG, "Unable to create the InputEventCompatProcessor. ", e);
            } finally {
                this.mInputCompatProcessor = compatProcessor;
            }
        }
        if (!sCompatibilityDone) {
            sAlwaysAssignFocus = this.mTargetSdkVersion < 28;
            sCompatibilityDone = true;
        }
        loadSystemProperties();
        this.mImeFocusController = new ImeFocusController(this);
        this.mScrollCaptureRequestTimeout = 2500L;
        this.mOnBackInvokedDispatcher = new WindowOnBackInvokedDispatcher(context, Looper.myLooper());
        if (Flags.sensitiveContentAppProtection()) {
            this.mSensitiveContentProtectionService = ISensitiveContentProtectionManager.Stub.asInterface(ServiceManager.getService(Context.SENSITIVE_CONTENT_PROTECTION_SERVICE));
            if (this.mSensitiveContentProtectionService == null) {
                Log.e(TAG, "SensitiveContentProtectionService shouldn't be null");
            }
        } else {
            this.mSensitiveContentProtectionService = null;
        }
        this.mAppStartInfoTimestampsFlagValue = android.app.Flags.appStartInfoTimestamps();
        this.mRTWindowInsetHelper = new RemoteTaskWindowInsetHelper(context);
        if (CrossDeviceManager.SUPPORT_MICROSOFT_LTW) {
            this.mInsetsController.getState().setRTWindowInsetHelper(this.mRTWindowInsetHelper);
        }
        VivoFrameworkFactory vivoFrameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
        if (vivoFrameworkFactory != null) {
            this.mVivoGfxDisplayManager = vivoFrameworkFactory.getVivoGfxDisplayManager();
        }
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoViewRootImpl = vivoSystemFrameworkFactory.createVivoViewRootImpl(this);
            this.mVivoStats = vivoSystemFrameworkFactory.createVivoStats();
            if (this.mVivoStats != null) {
                this.mVivoStats.initDrawVisible(this.mBasePackageName, this.mNoteInfo);
            }
        }
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.loadInputLogStatus();
        }
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setVivoScreenshotManagerToSession();
        }
        if (this.mboostfwkAdapter != null) {
            this.mboostfwkAdapter.initFrameScenario();
            this.mboostfwkAdapter.initScrollScenario();
        }
        if (FOLDABLE_DEVICE_SUPPORT && (processName = ActivityThread.currentProcessName()) != null && processName.equals("com.ss.android.article.news")) {
            this.mMayIgnoreSpecInsets = true;
        }
        this.mAbsVivoColorManager = AbsVivoColorManager.getInstance(context);
        if (this.mAbsVivoColorManager == null || !this.mAbsVivoColorManager.isWideColorGamutSupport()) {
            return;
        }
        this.mWideColorGamutPackageList = this.mAbsVivoColorManager.getColorManagerWhiteList();
    }

    public Object getMotionTrackingManager() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.getMotionTrackingManager();
        }
        return null;
    }

    public static void addFirstDrawHandler(Runnable callback) {
        synchronized (sFirstDrawHandlers) {
            if (!sFirstDrawComplete) {
                sFirstDrawHandlers.add(callback);
            }
        }
    }

    public static void addConfigCallback(ConfigChangedCallback callback) {
        synchronized (sConfigCallbacks) {
            sConfigCallbacks.add(callback);
        }
    }

    public static void removeConfigCallback(ConfigChangedCallback callback) {
        synchronized (sConfigCallbacks) {
            sConfigCallbacks.remove(callback);
        }
    }

    public void setActivityConfigCallback(ActivityConfigCallback callback) {
        this.mActivityConfigCallback = callback;
        if (!com.android.window.flags.Flags.activityWindowInfoFlag()) {
            return;
        }
        if (callback == null) {
            this.mPendingActivityWindowInfo = null;
            this.mLastReportedActivityWindowInfo = null;
        } else {
            this.mPendingActivityWindowInfo = new ActivityWindowInfo();
            this.mLastReportedActivityWindowInfo = new ActivityWindowInfo();
        }
    }

    public void setOnContentApplyWindowInsetsListener(Window.OnContentApplyWindowInsetsListener listener) {
        this.mAttachInfo.mContentOnApplyWindowInsetsListener = listener;
        if (!this.mFirst) {
            requestFitSystemWindows();
        }
    }

    public void addWindowCallbacks(WindowCallbacks callback) {
        this.mWindowCallbacks.add(callback);
    }

    public void removeWindowCallbacks(WindowCallbacks callback) {
        this.mWindowCallbacks.remove(callback);
    }

    public void reportDrawFinish() {
        if (this.mWindowDrawCountDown != null) {
            this.mWindowDrawCountDown.countDown();
        }
    }

    public void profile() {
        this.mProfile = true;
    }

    private boolean isInTouchMode() {
        if (this.mAttachInfo == null) {
            return this.mContext.getResources().getBoolean(R.bool.config_defaultInTouchMode);
        }
        return this.mAttachInfo.mInTouchMode;
    }

    public void notifyChildRebuilt() {
        if (this.mView instanceof RootViewSurfaceTaker) {
            if (this.mSurfaceHolderCallback != null) {
                this.mSurfaceHolder.removeCallback(this.mSurfaceHolderCallback);
            }
            this.mSurfaceHolderCallback = ((RootViewSurfaceTaker) this.mView).willYouTakeTheSurface();
            if (this.mSurfaceHolderCallback != null) {
                this.mSurfaceHolder = new TakenSurfaceHolder();
                this.mSurfaceHolder.setFormat(0);
                this.mSurfaceHolder.addCallback(this.mSurfaceHolderCallback);
            } else {
                this.mSurfaceHolder = null;
            }
            this.mIsNativeActivity = this.mSurfaceHolderCallback instanceof NativeActivity;
            this.mInputQueueCallback = ((RootViewSurfaceTaker) this.mView).willYouTakeTheInputQueue();
            if (this.mInputQueueCallback != null) {
                this.mInputQueueCallback.onInputQueueCreated(this.mInputQueue);
            }
        }
        updateLastConfigurationFromResources(getConfiguration());
        reportNextDraw("rebuilt");
        if (this.mStopped) {
            setWindowStopped(false);
        }
        this.mSkipRelayoutAsyncForRelaunch = true;
    }

    public Configuration getConfiguration() {
        return this.mContext.getResources().getConfiguration();
    }

    private WindowConfiguration getCompatWindowConfiguration() {
        WindowConfiguration winConfig = getConfiguration().windowConfiguration;
        if (this.mInvCompatScale == 1.0f) {
            return winConfig;
        }
        this.mTempWinConfig.setTo(winConfig);
        this.mTempWinConfig.scale(this.mInvCompatScale);
        return this.mTempWinConfig;
    }

    public void setView(View view, WindowManager.LayoutParams attrs, View panelParentView) throws Throwable {
        setView(view, attrs, panelParentView, UserHandle.myUserId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:428:0x06de A[Catch: all -> 0x0732, TryCatch #0 {all -> 0x0732, blocks: (B:248:0x002d, B:250:0x0069, B:252:0x006f, B:254:0x0075, B:255:0x007d, B:257:0x008d, B:259:0x009a, B:260:0x00ad, B:261:0x00b3, B:263:0x00b8, B:264:0x00bb, B:266:0x00cf, B:270:0x00db, B:272:0x00df, B:273:0x00e4, B:275:0x00e9, B:276:0x00f9, B:278:0x00fd, B:279:0x0115, B:281:0x0122, B:284:0x0153, B:288:0x0160, B:292:0x0170, B:294:0x0174, B:295:0x017c, B:297:0x0184, B:299:0x0188, B:301:0x018c, B:306:0x01a3, B:308:0x01a7, B:309:0x01b2, B:311:0x01bf, B:312:0x01c5, B:316:0x01d0, B:318:0x01d8, B:320:0x01e2, B:321:0x01e7, B:323:0x01ed, B:340:0x028c, B:341:0x028f, B:345:0x0298, B:347:0x0300, B:349:0x031c, B:350:0x032e, B:351:0x0331, B:378:0x04f9, B:379:0x050f, B:352:0x0335, B:353:0x0355, B:354:0x0356, B:355:0x0376, B:356:0x0377, B:357:0x0397, B:358:0x0398, B:359:0x03b8, B:360:0x03b9, B:362:0x03bb, B:363:0x03e9, B:364:0x03ea, B:365:0x0412, B:366:0x0413, B:367:0x0433, B:368:0x0434, B:369:0x0462, B:370:0x0463, B:371:0x0483, B:372:0x0484, B:373:0x04aa, B:374:0x04ab, B:375:0x04d1, B:376:0x04d2, B:377:0x04f8, B:380:0x0510, B:382:0x0521, B:383:0x054e, B:385:0x0552, B:387:0x055d, B:389:0x0561, B:390:0x056f, B:392:0x0580, B:393:0x059a, B:394:0x05a0, B:398:0x05aa, B:401:0x05b3, B:403:0x05b9, B:405:0x05bd, B:406:0x05c6, B:408:0x05ce, B:409:0x05d6, B:411:0x05dc, B:412:0x05e0, B:414:0x0614, B:416:0x0621, B:420:0x06b3, B:422:0x06cc, B:425:0x06d1, B:427:0x06d5, B:429:0x06e3, B:450:0x0729, B:428:0x06de, B:419:0x0675, B:444:0x071f, B:446:0x0723, B:291:0x016c, B:283:0x0126, B:455:0x0730), top: B:459:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x071f A[Catch: all -> 0x0732, TRY_ENTER, TryCatch #0 {all -> 0x0732, blocks: (B:248:0x002d, B:250:0x0069, B:252:0x006f, B:254:0x0075, B:255:0x007d, B:257:0x008d, B:259:0x009a, B:260:0x00ad, B:261:0x00b3, B:263:0x00b8, B:264:0x00bb, B:266:0x00cf, B:270:0x00db, B:272:0x00df, B:273:0x00e4, B:275:0x00e9, B:276:0x00f9, B:278:0x00fd, B:279:0x0115, B:281:0x0122, B:284:0x0153, B:288:0x0160, B:292:0x0170, B:294:0x0174, B:295:0x017c, B:297:0x0184, B:299:0x0188, B:301:0x018c, B:306:0x01a3, B:308:0x01a7, B:309:0x01b2, B:311:0x01bf, B:312:0x01c5, B:316:0x01d0, B:318:0x01d8, B:320:0x01e2, B:321:0x01e7, B:323:0x01ed, B:340:0x028c, B:341:0x028f, B:345:0x0298, B:347:0x0300, B:349:0x031c, B:350:0x032e, B:351:0x0331, B:378:0x04f9, B:379:0x050f, B:352:0x0335, B:353:0x0355, B:354:0x0356, B:355:0x0376, B:356:0x0377, B:357:0x0397, B:358:0x0398, B:359:0x03b8, B:360:0x03b9, B:362:0x03bb, B:363:0x03e9, B:364:0x03ea, B:365:0x0412, B:366:0x0413, B:367:0x0433, B:368:0x0434, B:369:0x0462, B:370:0x0463, B:371:0x0483, B:372:0x0484, B:373:0x04aa, B:374:0x04ab, B:375:0x04d1, B:376:0x04d2, B:377:0x04f8, B:380:0x0510, B:382:0x0521, B:383:0x054e, B:385:0x0552, B:387:0x055d, B:389:0x0561, B:390:0x056f, B:392:0x0580, B:393:0x059a, B:394:0x05a0, B:398:0x05aa, B:401:0x05b3, B:403:0x05b9, B:405:0x05bd, B:406:0x05c6, B:408:0x05ce, B:409:0x05d6, B:411:0x05dc, B:412:0x05e0, B:414:0x0614, B:416:0x0621, B:420:0x06b3, B:422:0x06cc, B:425:0x06d1, B:427:0x06d5, B:429:0x06e3, B:450:0x0729, B:428:0x06de, B:419:0x0675, B:444:0x071f, B:446:0x0723, B:291:0x016c, B:283:0x0126, B:455:0x0730), top: B:459:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:? A[Catch: all -> 0x0732, SYNTHETIC, TryCatch #0 {all -> 0x0732, blocks: (B:248:0x002d, B:250:0x0069, B:252:0x006f, B:254:0x0075, B:255:0x007d, B:257:0x008d, B:259:0x009a, B:260:0x00ad, B:261:0x00b3, B:263:0x00b8, B:264:0x00bb, B:266:0x00cf, B:270:0x00db, B:272:0x00df, B:273:0x00e4, B:275:0x00e9, B:276:0x00f9, B:278:0x00fd, B:279:0x0115, B:281:0x0122, B:284:0x0153, B:288:0x0160, B:292:0x0170, B:294:0x0174, B:295:0x017c, B:297:0x0184, B:299:0x0188, B:301:0x018c, B:306:0x01a3, B:308:0x01a7, B:309:0x01b2, B:311:0x01bf, B:312:0x01c5, B:316:0x01d0, B:318:0x01d8, B:320:0x01e2, B:321:0x01e7, B:323:0x01ed, B:340:0x028c, B:341:0x028f, B:345:0x0298, B:347:0x0300, B:349:0x031c, B:350:0x032e, B:351:0x0331, B:378:0x04f9, B:379:0x050f, B:352:0x0335, B:353:0x0355, B:354:0x0356, B:355:0x0376, B:356:0x0377, B:357:0x0397, B:358:0x0398, B:359:0x03b8, B:360:0x03b9, B:362:0x03bb, B:363:0x03e9, B:364:0x03ea, B:365:0x0412, B:366:0x0413, B:367:0x0433, B:368:0x0434, B:369:0x0462, B:370:0x0463, B:371:0x0483, B:372:0x0484, B:373:0x04aa, B:374:0x04ab, B:375:0x04d1, B:376:0x04d2, B:377:0x04f8, B:380:0x0510, B:382:0x0521, B:383:0x054e, B:385:0x0552, B:387:0x055d, B:389:0x0561, B:390:0x056f, B:392:0x0580, B:393:0x059a, B:394:0x05a0, B:398:0x05aa, B:401:0x05b3, B:403:0x05b9, B:405:0x05bd, B:406:0x05c6, B:408:0x05ce, B:409:0x05d6, B:411:0x05dc, B:412:0x05e0, B:414:0x0614, B:416:0x0621, B:420:0x06b3, B:422:0x06cc, B:425:0x06d1, B:427:0x06d5, B:429:0x06e3, B:450:0x0729, B:428:0x06de, B:419:0x0675, B:444:0x071f, B:446:0x0723, B:291:0x016c, B:283:0x0126, B:455:0x0730), top: B:459:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setView(android.view.View r25, android.view.WindowManager.LayoutParams r26, android.view.View r27, int r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.setView(android.view.View, android.view.WindowManager$LayoutParams, android.view.View, int):void");
    }

    public void setAccessibilityWindowAttributesIfNeeded() {
        boolean registered = this.mAttachInfo.mAccessibilityWindowId != -1;
        if (registered) {
            AccessibilityWindowAttributes attributes = new AccessibilityWindowAttributes(this.mWindowAttributes, this.mContext.getResources().getConfiguration().getLocales());
            if (!attributes.equals(this.mAccessibilityWindowAttributes)) {
                this.mAccessibilityWindowAttributes = attributes;
                this.mAccessibilityManager.setAccessibilityWindowAttributes(getDisplayId(), this.mAttachInfo.mAccessibilityWindowId, attributes);
            }
        }
    }

    private boolean isForceInvertEnabled() {
        if (this.mForceInvertEnabled == Integer.MIN_VALUE) {
            reloadForceInvertEnabled();
        }
        return this.mForceInvertEnabled == 1;
    }

    public void reloadForceInvertEnabled() {
        if (android.view.accessibility.Flags.forceInvertColor()) {
            this.mForceInvertEnabled = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), Settings.Secure.ACCESSIBILITY_FORCE_INVERT_COLOR_ENABLED, 0, UserHandle.myUserId());
        }
    }

    private void registerListeners() {
        if (this.mExtraDisplayListenerLogging) {
            Slog.i(this.mTag, "Register listeners: " + this.mBasePackageName);
        }
        this.mAccessibilityManager.addAccessibilityStateChangeListener(this.mAccessibilityInteractionConnectionManager, this.mHandler);
        this.mAccessibilityManager.addHighTextContrastStateChangeListener(this.mHighContrastTextManager, this.mHandler);
        DisplayManagerGlobal.getInstance().registerDisplayListener(this.mDisplayListener, this.mHandler, 7L, this.mBasePackageName);
        if (android.view.accessibility.Flags.forceInvertColor() && this.mForceInvertObserver == null) {
            this.mForceInvertObserver = new ContentObserver(this.mHandler) { // from class: android.view.ViewRootImpl.2
                AnonymousClass2(Handler handler) {
                    super(handler);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    ViewRootImpl.this.reloadForceInvertEnabled();
                    ViewRootImpl.this.updateForceDarkMode();
                }
            };
            this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.ACCESSIBILITY_FORCE_INVERT_COLOR_ENABLED), false, this.mForceInvertObserver, UserHandle.myUserId());
        }
    }

    /* renamed from: android.view.ViewRootImpl$2 */
    class AnonymousClass2 extends ContentObserver {
        AnonymousClass2(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            ViewRootImpl.this.reloadForceInvertEnabled();
            ViewRootImpl.this.updateForceDarkMode();
        }
    }

    private void unregisterListeners() {
        this.mAccessibilityManager.removeAccessibilityStateChangeListener(this.mAccessibilityInteractionConnectionManager);
        this.mAccessibilityManager.removeHighTextContrastStateChangeListener(this.mHighContrastTextManager);
        DisplayManagerGlobal.getInstance().unregisterDisplayListener(this.mDisplayListener);
        if (android.view.accessibility.Flags.forceInvertColor() && this.mForceInvertObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mForceInvertObserver);
            this.mForceInvertObserver = null;
        }
        if (this.mExtraDisplayListenerLogging) {
            Slog.w(this.mTag, "Unregister listeners: " + this.mBasePackageName, new Throwable());
        }
    }

    private void setTag() {
        String[] split = this.mWindowAttributes.getTitle().toString().split("\\.");
        if (split.length > 0) {
            this.mTag = "VRI[" + split[split.length - 1] + NavigationBarInflaterView.SIZE_MOD_END;
            if (this.mVivoViewRootImpl != null) {
                this.mVivoViewRootImpl.setTag(this.mTag);
            }
            this.mNoteInfo.mTag = split[split.length - 1] + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + System.identityHashCode(this);
        }
    }

    public int getWindowFlags() {
        return this.mWindowAttributes.flags;
    }

    public int getDisplayId() {
        return this.mDisplay.getDisplayId();
    }

    public void detectMainWindow(View v) {
        this.mVivoViewRootImpl.detectMainWindow(v);
    }

    public void reportWindowOpacityForMultilands() {
        this.mVivoViewRootImpl.reportWindowOpacityForMultilands();
    }

    public boolean isWindowOpacityFullWhenTranslucent(boolean isChangeCanvasToTranslucent) {
        return this.mVivoViewRootImpl.isWindowOpacityFullWhenTranslucent(isChangeCanvasToTranslucent);
    }

    public CharSequence getTitle() {
        return this.mWindowAttributes.getTitle();
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    void destroyHardwareResources() {
        ThreadedRenderer renderer = this.mAttachInfo.mThreadedRenderer;
        if (renderer != null) {
            if (Looper.myLooper() != this.mAttachInfo.mHandler.getLooper()) {
                this.mAttachInfo.mHandler.postAtFrontOfQueue(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.destroyHardwareResources();
                    }
                });
            } else {
                renderer.destroyHardwareResources(this.mView);
                renderer.destroy();
            }
        }
    }

    public void detachFunctor(long functor) {
    }

    public static void invokeFunctor(long functor, boolean waitForCompletion) {
    }

    public void registerAnimatingRenderNode(RenderNode animator) {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.registerAnimatingRenderNode(animator);
            return;
        }
        if (this.mAttachInfo.mPendingAnimatingRenderNodes == null) {
            this.mAttachInfo.mPendingAnimatingRenderNodes = new ArrayList();
        }
        this.mAttachInfo.mPendingAnimatingRenderNodes.add(animator);
    }

    public void registerVectorDrawableAnimator(NativeVectorDrawableAnimator animator) {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.registerVectorDrawableAnimator(animator);
        }
    }

    /* renamed from: android.view.ViewRootImpl$3 */
    class AnonymousClass3 implements HardwareRenderer.FrameDrawingCallback {
        final /* synthetic */ HardwareRenderer.FrameDrawingCallback val$callback;

        AnonymousClass3(HardwareRenderer.FrameDrawingCallback frameDrawingCallback) {
            frameDrawingCallback = frameDrawingCallback;
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public void onFrameDraw(long frame) {
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public HardwareRenderer.FrameCommitCallback onFrameDraw(int syncResult, long frame) {
            try {
                return frameDrawingCallback.onFrameDraw(syncResult, frame);
            } catch (Exception e) {
                Log.e(ViewRootImpl.TAG, "Exception while executing onFrameDraw", e);
                return null;
            }
        }
    }

    public void registerRtFrameCallback(HardwareRenderer.FrameDrawingCallback callback) {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.registerRtFrameCallback(new HardwareRenderer.FrameDrawingCallback() { // from class: android.view.ViewRootImpl.3
                final /* synthetic */ HardwareRenderer.FrameDrawingCallback val$callback;

                AnonymousClass3(HardwareRenderer.FrameDrawingCallback callback2) {
                    frameDrawingCallback = callback2;
                }

                @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
                public void onFrameDraw(long frame) {
                }

                @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
                public HardwareRenderer.FrameCommitCallback onFrameDraw(int syncResult, long frame) {
                    try {
                        return frameDrawingCallback.onFrameDraw(syncResult, frame);
                    } catch (Exception e) {
                        Log.e(ViewRootImpl.TAG, "Exception while executing onFrameDraw", e);
                        return null;
                    }
                }
            });
        }
    }

    public void registerFrameMonitorCallback(boolean set, HardwareRenderer.FrameMonitorCallback callback) {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.setFrameMonitorCallback(set, callback);
        }
    }

    public int getRenderThreadTid() {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            return this.mAttachInfo.mThreadedRenderer.getRenderThreadTid();
        }
        return -1;
    }

    public int getBufferQuota() {
        if (this.mBlastBufferQueue != null) {
            return this.mBlastBufferQueue.getBufferQuota();
        }
        return -1;
    }

    public int getUnAcquiredBufferCount() {
        if (this.mBlastBufferQueue != null) {
            return this.mBlastBufferQueue.getUnAcquiredBufferCount();
        }
        return -1;
    }

    public void onRenderDrawBegin(ViewRootImpl viewRootImpl, long vsyncId) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onRenderDrawBegin(viewRootImpl, vsyncId);
        }
    }

    private void enableHardwareAcceleration(WindowManager.LayoutParams attrs) {
        this.mAttachInfo.mHardwareAccelerated = false;
        this.mAttachInfo.mHardwareAccelerationRequested = false;
        if (this.mTranslator != null) {
            return;
        }
        boolean hardwareAccelerated = (attrs.flags & 16777216) != 0;
        if (hardwareAccelerated) {
            boolean forceHwAccelerated = (attrs.privateFlags & 2) != 0;
            if (ThreadedRenderer.sRendererEnabled || forceHwAccelerated) {
                if (this.mAttachInfo.mThreadedRenderer != null) {
                    this.mAttachInfo.mThreadedRenderer.destroy();
                }
                Rect insets = attrs.surfaceInsets;
                boolean hasSurfaceInsets = (insets.left == 0 && insets.right == 0 && insets.top == 0 && insets.bottom == 0) ? false : true;
                boolean translucent = attrs.format != -1 || hasSurfaceInsets;
                ThreadedRenderer renderer = ThreadedRenderer.create(this.mContext, translucent, attrs.getTitle().toString());
                this.mAttachInfo.mThreadedRenderer = renderer;
                renderer.setSurfaceControl(this.mSurfaceControl, this.mBlastBufferQueue);
                updateColorModeIfNeeded(attrs.getColorMode(), attrs.getDesiredHdrHeadroom());
                this.mHdrRenderState.forceUpdateHdrSdrRatio();
                updateForceDarkMode();
                this.mAttachInfo.mHardwareAccelerated = true;
                this.mAttachInfo.mHardwareAccelerationRequested = true;
                if (this.mHardwareRendererObserver != null) {
                    renderer.addObserver(this.mHardwareRendererObserver);
                }
            }
        }
    }

    private int getNightMode() {
        return getConfiguration().uiMode & 48;
    }

    public int determineForceDarkType() {
        if (android.view.accessibility.Flags.forceInvertColor() && isForceInvertEnabled()) {
            return 2;
        }
        boolean useAutoDark = getNightMode() == 32;
        if (useAutoDark) {
            boolean forceDarkAllowedDefault = SystemProperties.getBoolean(ThreadedRenderer.DEBUG_FORCE_DARK, false);
            TypedArray a = this.mContext.obtainStyledAttributes(R.styleable.Theme);
            useAutoDark = a.getBoolean(279, true) && a.getBoolean(278, forceDarkAllowedDefault);
            a.recycle();
        }
        return useAutoDark ? 1 : 0;
    }

    public void updateForceDarkMode() {
        if (this.mAttachInfo.mThreadedRenderer != null && this.mAttachInfo.mThreadedRenderer.setForceDark(determineForceDarkType())) {
            invalidateWorld(this.mView);
        }
    }

    public View getView() {
        return this.mView;
    }

    final WindowLeaked getLocation() {
        return this.mLocation;
    }

    public void setLayoutParams(WindowManager.LayoutParams attrs, boolean newView) {
        int oldSoftInputMode;
        int oldSoftInputMode2;
        synchronized (this) {
            int oldInsetLeft = this.mWindowAttributes.surfaceInsets.left;
            int oldInsetTop = this.mWindowAttributes.surfaceInsets.top;
            int oldInsetRight = this.mWindowAttributes.surfaceInsets.right;
            int oldInsetBottom = this.mWindowAttributes.surfaceInsets.bottom;
            int oldSoftInputMode3 = this.mWindowAttributes.softInputMode;
            boolean oldHasManualSurfaceInsets = this.mWindowAttributes.hasManualSurfaceInsets;
            if (DEBUG_KEEP_SCREEN_ON && (this.mClientWindowLayoutFlags & 128) != 0 && (attrs.flags & 128) == 0) {
                Slog.d(this.mTag, "setLayoutParams: FLAG_KEEP_SCREEN_ON from true to false!");
            }
            this.mClientWindowLayoutFlags = attrs.flags;
            int systemUiVisibility = this.mWindowAttributes.systemUiVisibility;
            int subtreeSystemUiVisibility = this.mWindowAttributes.subtreeSystemUiVisibility;
            int appearance = this.mWindowAttributes.insetsFlags.appearance;
            int behavior = this.mWindowAttributes.insetsFlags.behavior;
            int layoutInDisplayCutoutModeFromCaller = adjustLayoutInDisplayCutoutMode(attrs);
            if (DEBUG_LAYOUT || DEBUG_RELAYOUT) {
                oldSoftInputMode = oldSoftInputMode3;
                VLog.d("relayout_log", "mView=" + this.mView + " packageName=" + this.mBasePackageName + " oldAttr=" + this.mWindowAttributes + " newAttr=" + attrs, new RuntimeException("here").fillInStackTrace());
            } else {
                oldSoftInputMode = oldSoftInputMode3;
            }
            int changes = this.mWindowAttributes.copyFrom(attrs);
            if ((524288 & changes) != 0) {
                this.mAttachInfo.mRecomputeGlobalAttributes = true;
            }
            if ((changes & 1) != 0) {
                this.mAttachInfo.mNeedsUpdateLightCenter = true;
            }
            if ((67108864 & changes) != 0) {
                invalidate();
            }
            if (this.mWindowAttributes.packageName == null) {
                this.mWindowAttributes.packageName = this.mBasePackageName;
            }
            attrs.layoutInDisplayCutoutMode = layoutInDisplayCutoutModeFromCaller;
            this.mWindowAttributes.systemUiVisibility = systemUiVisibility;
            this.mWindowAttributes.subtreeSystemUiVisibility = subtreeSystemUiVisibility;
            this.mWindowAttributes.insetsFlags.appearance = appearance;
            this.mWindowAttributes.insetsFlags.behavior = behavior;
            if (this.mWindowAttributes.preservePreviousSurfaceInsets) {
                this.mWindowAttributes.surfaceInsets.set(oldInsetLeft, oldInsetTop, oldInsetRight, oldInsetBottom);
                this.mWindowAttributes.hasManualSurfaceInsets = oldHasManualSurfaceInsets;
            } else if (this.mWindowAttributes.surfaceInsets.left != oldInsetLeft || this.mWindowAttributes.surfaceInsets.top != oldInsetTop || this.mWindowAttributes.surfaceInsets.right != oldInsetRight || this.mWindowAttributes.surfaceInsets.bottom != oldInsetBottom) {
                this.mNeedsRendererSetup = true;
            }
            applyKeepScreenOnFlag(this.mWindowAttributes);
            if (newView) {
                this.mSoftInputMode = attrs.softInputMode;
                requestLayout();
            }
            if ((attrs.softInputMode & 240) != 0) {
                oldSoftInputMode2 = oldSoftInputMode;
            } else {
                oldSoftInputMode2 = oldSoftInputMode;
                this.mWindowAttributes.softInputMode = (oldSoftInputMode2 & 240) | (this.mWindowAttributes.softInputMode & (-241));
            }
            if (this.mWindowAttributes.softInputMode != oldSoftInputMode2) {
                requestFitSystemWindows();
            }
            this.mWindowAttributesChanged = true;
            updateShowChinBar();
            scheduleTraversals();
            setAccessibilityWindowAttributesIfNeeded();
            onAttributesChanged();
        }
    }

    private int adjustLayoutInDisplayCutoutMode(WindowManager.LayoutParams attrs) {
        int originalMode = attrs.layoutInDisplayCutoutMode;
        if ((attrs.privateFlags & 264192) != 0 && attrs.isFullscreen() && attrs.getFitInsetsTypes() == 0 && attrs.getFitInsetsSides() == 0 && originalMode != 3) {
            attrs.layoutInDisplayCutoutMode = 3;
        }
        return originalMode;
    }

    void handleAppVisibility(boolean visible) {
        if (Trace.isTagEnabled(8L)) {
            Trace.instant(8L, TextUtils.formatSimple("%s visibilityChanged oldVisibility=%b newVisibility=%b", this.mTag, Boolean.valueOf(this.mAppVisible), Boolean.valueOf(visible)));
        }
        if (this.mAppVisible != visible) {
            boolean previousVisible = getHostVisibility() == 0;
            this.mAppVisible = visible;
            if (this.mVivoStats != null) {
                this.mVivoStats.noteDrawVisible(this.mNoteInfo, this.mAppVisible);
            }
            boolean currentVisible = getHostVisibility() == 0;
            if (previousVisible != currentVisible) {
                Log.d(this.mTag, "visibilityChanged oldVisibility=" + previousVisible + " newVisibility=" + currentVisible);
                this.mAppVisibilityChanged = true;
                scheduleTraversals();
            }
            if (!this.mRemoved || !this.mAppVisible) {
                AnimationHandler.requestAnimatorsEnabled(this.mAppVisible, this);
            } else if (LOCAL_LOGV) {
                Log.v(this.mTag, "handleAppVisibility() enabling visibility when removed");
            }
        }
    }

    void handleGetNewSurface() {
        this.mNewSurfaceNeeded = true;
        this.mFullRedrawNeeded = true;
        scheduleTraversals();
    }

    public void handleResized(ClientWindowFrames frames, boolean reportDraw, MergedConfiguration mergedConfiguration, InsetsState insetsState, boolean forceLayout, boolean alwaysConsumeSystemBars, int displayId, int syncSeqId, boolean dragResizing, ActivityWindowInfo activityWindowInfo) {
        boolean z;
        if (!this.mAdded) {
            return;
        }
        CompatibilityInfo.applyOverrideScaleIfNeeded(mergedConfiguration);
        Rect frame = frames.frame;
        Rect displayFrame = frames.displayFrame;
        Rect attachedFrame = frames.attachedFrame;
        if (this.mTranslator != null) {
            this.mTranslator.translateInsetsStateInScreenToAppWindow(insetsState);
            this.mTranslator.translateRectInScreenToAppWindow(frame);
            this.mTranslator.translateRectInScreenToAppWindow(displayFrame);
            this.mTranslator.translateRectInScreenToAppWindow(attachedFrame);
        }
        this.mInsetsController.onStateChanged(insetsState);
        float compatScale = frames.compatScale;
        boolean frameChanged = !this.mWinFrame.equals(frame);
        boolean shouldReportActivityWindowInfoChanged = (this.mLastReportedActivityWindowInfo == null || activityWindowInfo == null || this.mLastReportedActivityWindowInfo.equals(activityWindowInfo)) ? false : true;
        boolean isKeyguardConfigChange = true;
        if (this.mIsNotificationShade && !this.mLastReportedMergedConfiguration.equals(mergedConfiguration) && !(isKeyguardConfigChange = this.mLastReportedMergedConfiguration.getMergedConfiguration().isOtherSeqNewer(mergedConfiguration.getMergedConfiguration()))) {
            VLog.d(TAG, "handleResized Keyguard config error! lastMergeConfig = " + this.mLastReportedMergedConfiguration.getMergedConfiguration() + " mergeConfig=" + mergedConfiguration.getMergedConfiguration());
        }
        boolean configChanged = (!this.mLastReportedMergedConfiguration.equals(mergedConfiguration) && isKeyguardConfigChange) || shouldReportActivityWindowInfoChanged;
        boolean attachedFrameChanged = !Objects.equals(this.mTmpFrames.attachedFrame, attachedFrame);
        boolean displayChanged = (this.mDisplay.getDisplayId() == displayId && this.mView.mContext.getDisplayId() == displayId) ? false : true;
        boolean compatScaleChanged = this.mTmpFrames.compatScale != compatScale;
        boolean dragResizingChanged = this.mPendingDragResizing != dragResizing;
        if (!reportDraw && !frameChanged && !configChanged && !attachedFrameChanged && !displayChanged && !forceLayout && !compatScaleChanged && !dragResizingChanged) {
            return;
        }
        this.mPendingDragResizing = dragResizing;
        this.mTmpFrames.compatScale = compatScale;
        this.mInvCompatScale = 1.0f / compatScale;
        Trace.traceBegin(8L, "handleResized: " + ((Object) getTitle()) + ", reportDraw = " + reportDraw + ", frameChanged = " + frameChanged + ", frame = " + frames.frame + ", configChanged = " + configChanged + ", displayChanged = " + displayChanged);
        if ((getDisplayId() != this.mContext.getDisplayId() || this.mView.mContext.getDisplayId() != displayId) && "flip".equals(FtDeviceInfo.getDeviceType())) {
            this.mOpenTestingLog = true;
            VLog.d(TAG, ((Object) getTitle()) + " handleResized configChanged=" + configChanged + " win-displayId=" + displayId + " mDisplay-displayId=" + getDisplayId() + " context-displayId=" + this.mContext.getDisplayId() + " mView-context-displayId=" + this.mView.mContext.getDisplayId());
        }
        if (configChanged) {
            z = false;
            performConfigurationChange(mergedConfiguration, false, displayChanged ? displayId : -1, activityWindowInfo);
        } else {
            z = false;
            if (displayChanged) {
                onMovedToDisplay(displayId, this.mLastConfigurationFromResources);
            }
        }
        setFrame(frame, z);
        this.mTmpFrames.displayFrame.set(displayFrame);
        if (this.mTmpFrames.attachedFrame != null && attachedFrame != null) {
            this.mTmpFrames.attachedFrame.set(attachedFrame);
        }
        if (this.mDragResizing && this.mUseMTRenderer) {
            boolean fullscreen = frame.equals(this.mPendingBackDropFrame);
            for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
                this.mWindowCallbacks.get(i).onWindowSizeIsChanging(this.mPendingBackDropFrame, fullscreen, this.mAttachInfo.mVisibleInsets, this.mAttachInfo.mStableInsets);
            }
        }
        this.mForceNextWindowRelayout |= forceLayout;
        this.mPendingAlwaysConsumeSystemBars = alwaysConsumeSystemBars;
        this.mSyncSeqId = syncSeqId > this.mSyncSeqId ? syncSeqId : this.mSyncSeqId;
        if (reportDraw) {
            reportNextDraw("resized");
        }
        if (this.mView != null && (frameChanged || configChanged)) {
            forceLayout(this.mView);
        } else if (this.mView != null && this.mVivoViewRootImpl != null && this.mVivoViewRootImpl.shouldForceLayoutForVivoFreeform(this.mView, this.mLastReportedMergedConfiguration.getMergedConfiguration())) {
            forceLayout(this.mView);
        }
        requestLayout();
        Trace.traceEnd(8L);
    }

    public void handleInsetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array activeControls) {
        InsetsSourceControl[] controls = activeControls.get();
        if (this.mTranslator != null) {
            this.mTranslator.translateInsetsStateInScreenToAppWindow(insetsState);
            this.mTranslator.translateSourceControlsInScreenToAppWindow(controls);
        }
        this.mInsetsController.onStateChanged(insetsState);
        if (this.mAdded) {
            this.mInsetsController.onControlsChanged(controls);
        } else {
            activeControls.release();
        }
    }

    /* renamed from: android.view.ViewRootImpl$4 */
    class AnonymousClass4 implements DisplayManager.DisplayListener {
        AnonymousClass4() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int displayId) {
            if (ViewRootImpl.this.mExtraDisplayListenerLogging) {
                Slog.i(ViewRootImpl.this.mTag, "Received onDisplayChanged - " + ViewRootImpl.this.mView);
            }
            if (ViewRootImpl.this.mView != null && ViewRootImpl.this.mDisplay.getDisplayId() == displayId) {
                int oldDisplayState = ViewRootImpl.this.mAttachInfo.mDisplayState;
                int newDisplayState = ViewRootImpl.this.mDisplay.getState();
                if (ViewRootImpl.this.mExtraDisplayListenerLogging) {
                    Slog.i(ViewRootImpl.this.mTag, "DisplayState - old: " + oldDisplayState + ", new: " + newDisplayState);
                }
                if (Trace.isTagEnabled(32L)) {
                    Trace.traceCounter(32L, "vri#screenState[" + ViewRootImpl.this.mTag + "] state=", newDisplayState);
                }
                if (oldDisplayState != newDisplayState) {
                    Trace.traceBegin(8L, "onDisplayChanged: " + ((Object) ViewRootImpl.this.getTitle()) + ", newDisplayState = " + newDisplayState);
                    ViewRootImpl.this.mAttachInfo.mDisplayState = newDisplayState;
                    if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                        ViewRootImpl.this.mVivoViewRootImpl.onDisplayStateChanged(newDisplayState);
                    }
                    ViewRootImpl.this.pokeDrawLockIfNeeded();
                    if (oldDisplayState != 0) {
                        int oldScreenState = toViewScreenState(oldDisplayState);
                        int newScreenState = toViewScreenState(newDisplayState);
                        if (oldScreenState != newScreenState) {
                            ViewRootImpl.this.mView.dispatchScreenStateChanged(newScreenState);
                        }
                        if (oldDisplayState == 1) {
                            ViewRootImpl.this.mFullRedrawNeeded = true;
                            ViewRootImpl.this.scheduleTraversals();
                        }
                    }
                    Trace.traceEnd(8L);
                }
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int displayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int displayId) {
        }

        private int toViewScreenState(int displayState) {
            if (displayState != 1) {
                return 1;
            }
            return 0;
        }
    }

    public void onMovedToDisplay(int displayId, Configuration config) {
        if (this.mOpenTestingLog) {
            VLog.d(TAG, ((Object) getTitle()) + " onMovedToDisplay displayId=" + displayId + " mDisplay-display=" + getDisplayId() + " mView-context-displayId=" + this.mView.mContext.getDisplayId());
        }
        if (this.mDisplay.getDisplayId() == displayId && this.mView.mContext.getDisplayId() == displayId) {
            return;
        }
        if (CrossDeviceManager.SUPPORT_MICROSOFT_LTW) {
            this.mRTWindowInsetHelper.updateDisplayId(displayId);
        }
        updateInternalDisplay(displayId, this.mView.getResources());
        this.mImeFocusController.onMovedToDisplay();
        this.mAttachInfo.mDisplayState = this.mDisplay.getState();
        this.mView.dispatchMovedToDisplay(this.mDisplay, config);
    }

    private void updateInternalDisplay(int displayId, Resources resources) {
        Display preferredDisplay = ResourcesManager.getInstance().getAdjustedDisplay(displayId, resources);
        this.mHdrRenderState.stopListening();
        if (preferredDisplay == null) {
            Slog.w(TAG, "Cannot get desired display with Id: " + displayId);
            this.mDisplay = ResourcesManager.getInstance().getAdjustedDisplay(0, resources);
        } else {
            this.mDisplay = preferredDisplay;
        }
        this.mHdrRenderState.startListening();
        this.mContext.updateDisplay(this.mDisplay.getDisplayId());
        if (this.mOpenTestingLog) {
            this.mOpenTestingLog = false;
            VLog.d(TAG, ((Object) getTitle()) + " updateInternalDisplay displayId=" + displayId + " preferredDisplay=" + preferredDisplay + " mDisplay-displayId=" + getDisplayId() + " context-displayId=" + this.mContext.getDisplayId() + " mView-context-displayId=" + this.mView.mContext.getDisplayId());
        }
    }

    void pokeDrawLockIfNeeded() {
        if (!Display.isDozeState(this.mAttachInfo.mDisplayState)) {
            return;
        }
        if (this.mAdded && this.mTraversalScheduled && ("com.vivo.nightpearl".equals(this.mWindowAttributes.packageName) || "com.vivo.fingerprintui".equals(this.mWindowAttributes.packageName) || "com.vivo.globalanimation".equals(this.mWindowAttributes.packageName) || "com.android.systemui".equals(this.mWindowAttributes.packageName))) {
            try {
                this.mWindowSession.pokeDrawLock(this.mWindow);
                return;
            } catch (RemoteException e) {
            }
        }
        if (this.mWindowAttributes.type == 1 && this.mAdded && this.mTraversalScheduled && this.mAttachInfo.mHasWindowFocus) {
            try {
                this.mWindowSession.pokeDrawLock(this.mWindow);
            } catch (RemoteException e2) {
            }
        }
    }

    @Override // android.view.ViewParent
    public void requestFitSystemWindows() {
        checkThread();
        this.mApplyInsetsRequested = true;
        scheduleTraversals();
    }

    void notifyInsetsChanged() {
        this.mApplyInsetsRequested = true;
        requestLayout();
        if (View.sForceLayoutWhenInsetsChanged && this.mView != null && (this.mWindowAttributes.softInputMode & 240) == 16) {
            forceLayout(this.mView);
        }
        if (!this.mIsInTraversal) {
            scheduleTraversals();
        }
    }

    public void notifyInsetsAnimationRunningStateChanged(boolean running) {
        if (sToolkitSetFrameRateReadOnlyFlagValue) {
            this.mInsetsAnimationRunning = running;
        }
    }

    @Override // android.view.ViewParent
    public void requestLayout() {
        if (DEBUG_DRAW && this.mContext.getPackageName().contains("com.bbk.launcher2")) {
            Trace.traceBegin(8L, " viewDebug requestLayout " + this.mHandlingLayoutInLayoutRequest + " currentThread: " + Thread.currentThread() + " mainThread: " + this.mThread);
            Trace.traceEnd(8L);
        }
        if (!this.mHandlingLayoutInLayoutRequest) {
            checkThread();
            this.mLayoutRequested = true;
            scheduleTraversals();
        }
    }

    @Override // android.view.ViewParent
    public boolean isLayoutRequested() {
        return this.mLayoutRequested;
    }

    @Override // android.view.ViewParent
    public void onDescendantInvalidated(View child, View descendant) {
        if (sToolkitEnableInvalidateCheckThreadFlagValue) {
            checkThread();
        }
        if ((descendant.mPrivateFlags & 64) != 0) {
            this.mIsAnimating = true;
        }
        invalidate(descendant);
    }

    private void invalidate(View target) {
        this.mDirty.set(0, 0, this.mWidth, this.mHeight);
        boolean skipTraversal = this.mAttachInfo.mTreeObserver.dispatchOnInvalidate(target, this.mDirty);
        if (!this.mWillDrawSoon && !skipTraversal) {
            scheduleTraversals();
        }
    }

    void invalidate() {
        invalidate(this.mView);
    }

    void invalidateWorld(View view) {
        view.lambda$onDrawScrollBars$5();
        if (view instanceof ViewGroup) {
            ViewGroup parent = (ViewGroup) view;
            for (int i = 0; i < parent.getChildCount(); i++) {
                invalidateWorld(parent.getChildAt(i));
            }
        }
    }

    @Override // android.view.ViewParent
    public void invalidateChild(View child, Rect dirty) {
        invalidateChildInParent(null, dirty);
    }

    @Override // android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] location, Rect dirty) {
        checkThread();
        if (DEBUG_DRAW) {
            Log.v(this.mTag, "Invalidate child: " + dirty);
        }
        if (dirty == null) {
            invalidate();
            return null;
        }
        if (dirty.isEmpty() && !this.mIsAnimating) {
            return null;
        }
        if (this.mCurScrollY != 0 || this.mTranslator != null) {
            this.mTempRect.set(dirty);
            dirty = this.mTempRect;
            if (this.mCurScrollY != 0) {
                dirty.offset(0, -this.mCurScrollY);
            }
            if (this.mTranslator != null) {
                this.mTranslator.translateRectInAppWindowToScreen(dirty);
            }
            if (this.mAttachInfo.mScalingRequired) {
                dirty.inset(-1, -1);
            }
        }
        invalidateRectOnScreen(dirty);
        return null;
    }

    private void invalidateRectOnScreen(Rect dirty) {
        if (DEBUG_DRAW) {
            Log.v(this.mTag, "invalidateRectOnScreen: " + dirty);
        }
        Rect localDirty = this.mDirty;
        localDirty.union(dirty.left, dirty.top, dirty.right, dirty.bottom);
        float appScale = this.mAttachInfo.mApplicationScale;
        boolean intersected = localDirty.intersect(0, 0, (int) ((this.mWidth * appScale) + 0.5f), (int) ((this.mHeight * appScale) + 0.5f));
        if (!intersected) {
            localDirty.setEmpty();
        }
        boolean skipTraversal = this.mAttachInfo.mTreeObserver.dispatchOnInvalidate(this.mView, this.mDirty);
        if (skipTraversal || this.mWillDrawSoon) {
            return;
        }
        if (intersected || this.mIsAnimating) {
            scheduleTraversals();
        }
    }

    public void setIsAmbientMode(boolean ambient) {
        this.mIsAmbientMode = ambient;
    }

    public void setWindowStopped(boolean stopped) {
        checkThread();
        if (this.mStopped != stopped) {
            this.mStopped = stopped;
            ThreadedRenderer renderer = this.mAttachInfo.mThreadedRenderer;
            if (renderer != null) {
                if (DEBUG_DRAW) {
                    Log.d(this.mTag, "WindowStopped on " + ((Object) getTitle()) + " set to " + this.mStopped);
                }
                renderer.setStopped(this.mStopped);
            }
            if (!this.mStopped) {
                this.mAppVisibilityChanged = true;
                scheduleTraversals();
                return;
            }
            if (renderer != null) {
                renderer.destroyHardwareResources(this.mView);
            }
            if (this.mSurface.isValid()) {
                if (this.mSurfaceHolder != null) {
                    notifyHolderSurfaceDestroyed();
                }
                notifySurfaceDestroyed();
            }
            destroySurface();
            this.mAppStartTimestampsSent.set(false);
            this.mAppStartTrackingStarted = false;
            this.mRenderThreadDrawStartTimeNs = -1L;
            this.mFirstFramePresentedTimeNs = -1L;
        }
    }

    public interface SurfaceChangedCallback {
        void surfaceCreated(SurfaceControl.Transaction transaction);

        void surfaceDestroyed();

        void surfaceReplaced(SurfaceControl.Transaction transaction);

        default void vriDrawStarted(boolean isWmSync) {
        }
    }

    public void addSurfaceChangedCallback(SurfaceChangedCallback c) {
        this.mSurfaceChangedCallbacks.add(c);
    }

    public void removeSurfaceChangedCallback(SurfaceChangedCallback c) {
        this.mSurfaceChangedCallbacks.remove(c);
    }

    private void notifySurfaceCreated(SurfaceControl.Transaction t) {
        for (int i = 0; i < this.mSurfaceChangedCallbacks.size(); i++) {
            this.mSurfaceChangedCallbacks.get(i).surfaceCreated(t);
        }
    }

    private void notifySurfaceReplaced(SurfaceControl.Transaction t) {
        for (int i = 0; i < this.mSurfaceChangedCallbacks.size(); i++) {
            this.mSurfaceChangedCallbacks.get(i).surfaceReplaced(t);
        }
    }

    private void notifySurfaceDestroyed() {
        for (int i = 0; i < this.mSurfaceChangedCallbacks.size(); i++) {
            this.mSurfaceChangedCallbacks.get(i).surfaceDestroyed();
        }
    }

    private void notifyDrawStarted(boolean isWmSync) {
        for (int i = 0; i < this.mSurfaceChangedCallbacks.size(); i++) {
            this.mSurfaceChangedCallbacks.get(i).vriDrawStarted(isWmSync);
        }
    }

    protected void increaseNum() {
        this.mSurfaceViewNum++;
        if (this.mSurfaceViewNum > 200) {
            VSlog.e(TAG, "vivo kill process: " + Process.myPid() + " ,hava too many SurfaceView > 200");
            Process.killProcess(Process.myPid());
        }
    }

    protected void decreaseNum() {
        this.mSurfaceViewNum--;
        if (this.mSurfaceViewNum < 0) {
            this.mSurfaceViewNum = 0;
        }
    }

    public SurfaceControl updateAndGetBoundsLayer(SurfaceControl.Transaction t) {
        if (this.mBoundsLayer == null) {
            this.mBoundsLayer = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName("Bounds for - " + getTitle().toString()).setParent(getSurfaceControl()).setCallsite("ViewRootImpl.getBoundsLayer").build();
            setBoundsLayerCrop(t);
            t.show(this.mBoundsLayer);
        }
        return this.mBoundsLayer;
    }

    void updateBlastSurfaceIfNeeded() {
        Surface blastSurface;
        if (!this.mSurfaceControl.isValid()) {
            return;
        }
        if (this.mBlastBufferQueue != null && this.mBlastBufferQueue.isSameSurfaceControl(this.mSurfaceControl)) {
            this.mBlastBufferQueue.update(this.mSurfaceControl, this.mSurfaceSize.x, this.mSurfaceSize.y, this.mWindowAttributes.format);
            if (this.mWindowAttributes.type == 2024 && "VRI[SideSlideGestureBar-Bottom]".equals(this.mTag)) {
                VLog.d(TAG, "updateBlastSurfaceIfNeeded, mSurfaceSize.x:" + this.mSurfaceSize.x + " mSurfaceSize.y:" + this.mSurfaceSize.y + " mTag:" + this.mTag);
                return;
            }
            return;
        }
        if (this.mBlastBufferQueue != null) {
            this.mBlastBufferQueue.destroy();
        }
        this.mBlastBufferQueue = new BLASTBufferQueue(this.mTag, this.mSurfaceControl, this.mSurfaceSize.x, this.mSurfaceSize.y, this.mWindowAttributes.format, this.mIsNativeActivity);
        this.mBlastBufferQueue.setTransactionHangCallback(sTransactionHangCallback);
        this.mBlastBufferQueue.setApplyToken(this.mBbqApplyToken);
        if (Flags.addSchandleToVriSurface()) {
            blastSurface = this.mBlastBufferQueue.createSurfaceWithHandle();
        } else {
            blastSurface = this.mBlastBufferQueue.createSurface();
        }
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.updateBlastSurfaceIfNeeded(this.mBlastBufferQueue);
        }
        this.mSurface.transferFrom(blastSurface);
    }

    private void setBoundsLayerCrop(SurfaceControl.Transaction t) {
        this.mTempRect.set(0, 0, this.mSurfaceSize.x, this.mSurfaceSize.y);
        this.mTempRect.inset(this.mWindowAttributes.surfaceInsets.left, this.mWindowAttributes.surfaceInsets.top, this.mWindowAttributes.surfaceInsets.right, this.mWindowAttributes.surfaceInsets.bottom);
        this.mTempRect.inset(this.mChildBoundingInsets.left, this.mChildBoundingInsets.top, this.mChildBoundingInsets.right, this.mChildBoundingInsets.bottom);
        t.setWindowCrop(this.mBoundsLayer, this.mTempRect);
    }

    private boolean updateBoundsLayer(SurfaceControl.Transaction t) {
        if (this.mBoundsLayer != null) {
            setBoundsLayerCrop(t);
            return true;
        }
        return false;
    }

    private void prepareSurfaces() {
        SurfaceControl.Transaction t = this.mTransaction;
        SurfaceControl sc = getSurfaceControl();
        if (sc.isValid()) {
            if (updateBoundsLayer(t)) {
                applyTransactionOnDraw(t);
            }
            if (shouldEnableDvrr()) {
                try {
                    if (sToolkitFrameRateFunctionEnablingReadOnlyFlagValue) {
                        this.mFrameRateTransaction.setFrameRateSelectionStrategy(sc, 2).applyAsyncUnsafe();
                    }
                } catch (Exception e) {
                    Log.e(this.mTag, "Unable to set frame rate selection strategy ", e);
                }
            }
        }
    }

    private void destroySurface() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.unregisterChinbarListener();
        }
        if (this.mBoundsLayer != null) {
            this.mBoundsLayer.release();
            this.mBoundsLayer = null;
        }
        this.mSurface.release();
        this.mSurfaceControl.release();
        if (this.mBlastBufferQueue != null) {
            this.mBlastBufferQueue.destroy();
            this.mBlastBufferQueue = null;
        }
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.setSurfaceControl(null, null);
        }
    }

    public void setPausedForTransition(boolean paused) {
        this.mPausedForTransition = paused;
    }

    @Override // android.view.ViewParent
    public ViewParent getParent() {
        return null;
    }

    @Override // android.view.ViewParent
    public boolean getChildVisibleRect(View child, Rect r, Point offset) {
        if (child != this.mView) {
            throw new RuntimeException("child is not mine, honest!");
        }
        return r.intersect(0, 0, this.mWidth, this.mHeight);
    }

    @Override // android.view.ViewParent
    public boolean getChildLocalHitRegion(View child, Region region, Matrix matrix, boolean isHover) {
        if (child != this.mView) {
            throw new IllegalArgumentException("child " + child + " is not the root view " + this.mView + " managed by this ViewRootImpl");
        }
        RectF rectF = new RectF(0.0f, 0.0f, this.mWidth, this.mHeight);
        matrix.mapRect(rectF);
        return region.op(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom), Region.Op.INTERSECT);
    }

    @Override // android.view.ViewParent
    public void bringChildToFront(View child) {
    }

    int getHostVisibility() {
        if (this.mView == null || !(this.mAppVisible || this.mForceDecorViewVisibility)) {
            return 8;
        }
        return this.mView.getVisibility();
    }

    String getHostVisibilityReason() {
        if (this.mView == null) {
            return "mView is null";
        }
        if (!this.mAppVisible && !this.mForceDecorViewVisibility) {
            return "!mAppVisible && !mForceDecorViewVisibility";
        }
        switch (this.mView.getVisibility()) {
            case 0:
                return "View.VISIBLE";
            case 4:
                return "View.INVISIBLE";
            case 8:
                return "View.GONE";
            default:
                return "";
        }
    }

    public void requestTransitionStart(LayoutTransition transition) {
        if (this.mPendingTransitions == null || !this.mPendingTransitions.contains(transition)) {
            if (this.mPendingTransitions == null) {
                this.mPendingTransitions = new ArrayList<>();
            }
            this.mPendingTransitions.add(transition);
        }
    }

    void notifyRendererOfFramePending() {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.notifyFramePending();
        }
    }

    public void notifyRendererOfExpensiveFrame() {
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.notifyExpensiveFrame();
        }
    }

    private void initSoftFPS() {
        if (!SoftFPSUtils.isEnableAppVRR() || this.mSoftFPSManager != null || this.mSoftFPSManagerInit) {
            return;
        }
        this.mSoftFPSManagerInit = true;
        this.mSoftFPSManager = SoftFPSUtils.createSoftManager(this, this.mScheduleTraversalsTask1);
    }

    protected ISoftFPSManager getSoftFPSManager() {
        return this.mSoftFPSManager;
    }

    /* renamed from: android.view.ViewRootImpl$5 */
    class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewRootImpl.this.mTraversalScheduled = false;
            ViewRootImpl.this.scheduleTraversals();
        }
    }

    void scheduleTraversals() {
        if (SoftFPSUtils.isEnableAppVRR() && !this.mTraversalScheduled) {
            initSoftFPS();
            if (getTitle() != null) {
                SoftFPSUtils.logScheduleTrace(getTitle().toString());
            }
            if (this.mSoftFPSManager != null) {
                this.mSoftFPSManager.onWindowVisChange(getHostVisibility());
                if (SoftFPSUtils.isEnableAppVRRWindowPriority() && this.mSoftFPSManager.isEnableGlobalRateMode()) {
                    if (this.mSoftFPSManager.isEnable() && this.mSoftFPSManager.isFullRateMode()) {
                        if (!this.mSoftFPSManager.isRequestVsycing()) {
                            this.mTraversalScheduled = true;
                            this.mSoftFPSManager.delegateSchedule();
                            return;
                        }
                    } else {
                        this.mSoftFPSManager.voteSystemRate();
                    }
                }
            }
        }
        if (!this.mTraversalScheduled) {
            if (this.mThread != Thread.currentThread()) {
                if (DEBUG_TRAVERSAL || this.mIsDebugSubThreadLog) {
                    VSlog.d(TAG, NavigationBarInflaterView.SIZE_MOD_START + this.mContext.getPackageName() + "] scheduleTraversals in Sub-Thread!! mThread = " + this.mThread + " currentThread = " + Thread.currentThread(), new RuntimeException(TAG).fillInStackTrace());
                }
                if (this.mIsDebugSubThreadCrash) {
                    throw new CalledFromWrongThreadException("Only the original thread that created a view hierarchy can touch its views.");
                }
            }
            this.mTraversalScheduled = true;
            synchronized (this.mBarrierList) {
                this.mTraversalBarrier = this.mHandler.getLooper().getQueue().postSyncBarrier();
                traceMessage("ViewRootImpl#postSyncBarrier");
                if (SoftFPSUtils.debugBarrier()) {
                    VSlog.v(SoftFPSUtils.TAG_BARRIER, "scheduleTraversals, postBarrier: " + this.mTraversalBarrier + " " + ((Object) getTitle()));
                }
                this.mBarrierList.add(Integer.valueOf(this.mTraversalBarrier));
                if (this.mBarrierList.size() > 1) {
                    VSlog.e(TAG, "more than one barrier posted!");
                }
            }
            this.mChoreographer.postCallback(3, this.mTraversalRunnable, null);
            notifyRendererOfFramePending();
            pokeDrawLockIfNeeded();
        }
    }

    void unscheduleTraversals() {
        if (this.mTraversalScheduled) {
            this.mTraversalScheduled = false;
            synchronized (this.mBarrierList) {
                for (int i = this.mBarrierList.size() - 1; i >= 0; i--) {
                    try {
                        if (this.mBarrierList.size() > 1) {
                            VSlog.e(TAG, "remove more than one barrier!");
                        }
                        this.mHandler.getLooper().getQueue().removeSyncBarrier(this.mBarrierList.get(i).intValue());
                        if (SoftFPSUtils.debugBarrier()) {
                            VSlog.v(SoftFPSUtils.TAG_BARRIER, "scheduleTraversals, unscheduleTraversals removeBarrier: " + this.mBarrierList.get(i) + ", i: " + i + " " + ((Object) getTitle()));
                        }
                        traceMessage("ViewRootImpl#unscheduleTraversals removeSyncBarrier");
                    } catch (IllegalStateException e) {
                        VSlog.v(TAG, "The specified message queue synchronization  barrier token has not been posted or has already been removed. token = " + this.mTraversalBarrier);
                    }
                }
                this.mBarrierList.clear();
            }
            this.mChoreographer.removeCallbacks(3, this.mTraversalRunnable, null);
        }
    }

    void doTraversal() throws Throwable {
        if (this.mTraversalScheduled) {
            this.mTraversalScheduled = false;
            synchronized (this.mBarrierList) {
                for (int i = this.mBarrierList.size() - 1; i >= 0; i--) {
                    try {
                        if (this.mBarrierList.size() > 1) {
                            VSlog.e(TAG, "remove more than one barrier!");
                        }
                        this.mHandler.getLooper().getQueue().removeSyncBarrier(this.mBarrierList.get(i).intValue());
                        if (SoftFPSUtils.debugBarrier()) {
                            VSlog.v(SoftFPSUtils.TAG_BARRIER, "scheduleTraversals, doTraversal removeSyncBarrier: " + this.mTraversalBarrier + " " + ((Object) getTitle()));
                        }
                        traceMessage("ViewRootImpl#doTraversal removeSyncBarrier");
                    } catch (IllegalStateException e) {
                        VSlog.v(TAG, "The specified message queue synchronization  barrier token has not been posted or has already been removed. token = " + this.mTraversalBarrier);
                    }
                }
                this.mBarrierList.clear();
            }
            if (this.mProfile) {
                Debug.startMethodTracing("ViewAncestor");
            }
            performTraversals();
            if (this.mProfile) {
                Debug.stopMethodTracing();
                this.mProfile = false;
            }
        }
    }

    private void applyKeepScreenOnFlag(WindowManager.LayoutParams params) {
        if (this.mAttachInfo.mKeepScreenOn) {
            params.flags |= 128;
        } else {
            params.flags = (params.flags & PackageManager.INSTALL_FAILED_PRE_APPROVAL_NOT_AVAILABLE) | (this.mClientWindowLayoutFlags & 128);
        }
    }

    private boolean collectViewAttributes() {
        if (this.mAttachInfo.mRecomputeGlobalAttributes) {
            this.mAttachInfo.mRecomputeGlobalAttributes = false;
            boolean oldScreenOn = this.mAttachInfo.mKeepScreenOn;
            this.mAttachInfo.mKeepScreenOn = false;
            this.mAttachInfo.mSystemUiVisibility = 0;
            this.mAttachInfo.mHasSystemUiListeners = false;
            this.mView.dispatchCollectViewAttributes(this.mAttachInfo, 0);
            this.mAttachInfo.mSystemUiVisibility &= ~this.mAttachInfo.mDisabledSystemUiVisibility;
            WindowManager.LayoutParams params = this.mWindowAttributes;
            this.mAttachInfo.mSystemUiVisibility |= getImpliedSystemUiVisibility(params);
            this.mCompatibleVisibilityInfo.globalVisibility = (this.mCompatibleVisibilityInfo.globalVisibility & (-2)) | (this.mAttachInfo.mSystemUiVisibility & 1);
            dispatchDispatchSystemUiVisibilityChanged();
            if (this.mAttachInfo.mKeepScreenOn != oldScreenOn || this.mAttachInfo.mSystemUiVisibility != params.subtreeSystemUiVisibility || this.mAttachInfo.mHasSystemUiListeners != params.hasSystemUiListeners) {
                applyKeepScreenOnFlag(params);
                params.subtreeSystemUiVisibility = this.mAttachInfo.mSystemUiVisibility;
                params.hasSystemUiListeners = this.mAttachInfo.mHasSystemUiListeners;
                this.mView.dispatchWindowSystemUiVisiblityChanged(this.mAttachInfo.mSystemUiVisibility);
                updateShowChinBar();
                onSystemUiVisibilityChanged();
                return true;
            }
        }
        return false;
    }

    private int getImpliedSystemUiVisibility(WindowManager.LayoutParams params) {
        int vis = 0;
        if ((params.flags & 67108864) != 0) {
            vis = 0 | 1280;
        }
        if ((params.flags & 134217728) != 0) {
            return vis | 768;
        }
        return vis;
    }

    void updateCompatSysUiVisibility(int visibleTypes, int requestedVisibleTypes, int controllableTypes) {
        int visibleTypes2 = (requestedVisibleTypes & controllableTypes) | ((~controllableTypes) & visibleTypes);
        updateCompatSystemUiVisibilityInfo(4, WindowInsets.Type.statusBars(), visibleTypes2, controllableTypes);
        updateCompatSystemUiVisibilityInfo(2, WindowInsets.Type.navigationBars(), visibleTypes2, controllableTypes);
        dispatchDispatchSystemUiVisibilityChanged();
    }

    private void updateCompatSystemUiVisibilityInfo(int systemUiFlag, int insetsType, int visibleTypes, int controllableTypes) {
        SystemUiVisibilityInfo info = this.mCompatibleVisibilityInfo;
        boolean willBeVisible = (visibleTypes & insetsType) != 0;
        boolean hasControl = (controllableTypes & insetsType) != 0;
        boolean wasInvisible = (this.mAttachInfo.mSystemUiVisibility & systemUiFlag) != 0;
        if (willBeVisible) {
            info.globalVisibility &= ~systemUiFlag;
            if (hasControl && wasInvisible) {
                info.localChanges |= systemUiFlag;
                return;
            }
            return;
        }
        info.globalVisibility |= systemUiFlag;
        info.localChanges &= ~systemUiFlag;
    }

    public void clearLowProfileModeIfNeeded(int showTypes, boolean fromIme) {
        SystemUiVisibilityInfo info = this.mCompatibleVisibilityInfo;
        if ((WindowInsets.Type.systemBars() & showTypes) != 0 && !fromIme && (info.globalVisibility & 1) != 0) {
            info.globalVisibility &= -2;
            info.localChanges |= 1;
            dispatchDispatchSystemUiVisibilityChanged();
        }
    }

    private void dispatchDispatchSystemUiVisibilityChanged() {
        if (this.mDispatchedSystemUiVisibility != this.mCompatibleVisibilityInfo.globalVisibility) {
            this.mHandler.removeMessages(17);
            this.mHandler.sendMessage(this.mHandler.obtainMessage(17));
        }
    }

    public void handleDispatchSystemUiVisibilityChanged() {
        if (this.mView == null) {
            return;
        }
        SystemUiVisibilityInfo info = this.mCompatibleVisibilityInfo;
        if (info.localChanges != 0) {
            this.mView.updateLocalSystemUiVisibility(info.localValue, info.localChanges);
            info.localChanges = 0;
        }
        int visibility = info.globalVisibility & 7;
        if (this.mDispatchedSystemUiVisibility != visibility) {
            this.mDispatchedSystemUiVisibility = visibility;
            this.mView.dispatchSystemUiVisibilityChanged(visibility);
        }
    }

    public static void adjustLayoutParamsForCompatibility(WindowManager.LayoutParams inOutParams, int appearanceControlled, boolean behaviorControlled) {
        int i;
        int i2;
        int sysUiVis = inOutParams.systemUiVisibility | inOutParams.subtreeSystemUiVisibility;
        if (VivoCastAppManager.navHideForbidden()) {
            if (CastLog.DEBUG) {
                CastLog.D(TAG, ActivityThread.currentPackageName() + " adjustLayoutParamsForCompatibility  systemUiVisibility:" + ViewDebug.flagsToString(View.class, "mSystemUiVisibility", inOutParams.systemUiVisibility) + " subtreeSystemUiVisibility:" + ViewDebug.flagsToString(View.class, "mSystemUiVisibility", inOutParams.subtreeSystemUiVisibility) + " flags:" + ViewDebug.flagsToString(WindowManager.LayoutParams.class, "flags", inOutParams.flags));
            }
            inOutParams.flags &= -134217729;
            inOutParams.flags &= -513;
        }
        int flags = inOutParams.flags;
        int type = inOutParams.type;
        int adjust = inOutParams.softInputMode & 240;
        int appearance = inOutParams.insetsFlags.appearance;
        if ((appearanceControlled & 4) == 0) {
            int appearance2 = appearance & (-5);
            if ((sysUiVis & 1) != 0) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            appearance = appearance2 | i2;
        }
        if ((appearanceControlled & 8) == 0) {
            int appearance3 = appearance & (-9);
            if ((sysUiVis & 8192) != 0) {
                i = 8;
            } else {
                i = 0;
            }
            appearance = appearance3 | i;
        }
        if ((appearanceControlled & 16) == 0) {
            appearance = (appearance & (-17)) | ((sysUiVis & 16) != 0 ? 16 : 0);
        }
        inOutParams.insetsFlags.appearance = appearance;
        if (!behaviorControlled) {
            if ((sysUiVis & 4096) != 0 || (flags & 1024) != 0) {
                inOutParams.insetsFlags.behavior = 2;
            } else {
                inOutParams.insetsFlags.behavior = 1;
            }
        }
        inOutParams.privateFlags &= -1073741825;
        if ((inOutParams.privateFlags & 268435456) != 0) {
            return;
        }
        int types = inOutParams.getFitInsetsTypes();
        boolean ignoreVis = inOutParams.isFitInsetsIgnoringVisibility();
        if ((sysUiVis & 1024) != 0 || (flags & 256) != 0 || (67108864 & flags) != 0) {
            types &= ~WindowInsets.Type.statusBars();
        }
        if ((sysUiVis & 512) != 0 || (134217728 & flags) != 0) {
            types &= ~WindowInsets.Type.systemBars();
        }
        if (type == 2005 || type == 2003) {
            ignoreVis = true;
        } else if ((WindowInsets.Type.systemBars() & types) == WindowInsets.Type.systemBars()) {
            if (adjust == 16) {
                types = types | WindowInsets.Type.secIme() | WindowInsets.Type.ime();
            } else {
                inOutParams.privateFlags |= 1073741824;
            }
        }
        inOutParams.setFitInsetsTypes(types);
        inOutParams.setFitInsetsIgnoringVisibility(ignoreVis);
        inOutParams.privateFlags &= -268435457;
    }

    private void controlInsetsForCompatibility(WindowManager.LayoutParams params) {
        int sysUiVis = params.systemUiVisibility | params.subtreeSystemUiVisibility;
        int flags = params.flags;
        boolean matchParent = params.width == -1 && params.height == -1;
        boolean nonAttachedAppWindow = params.type >= 1 && params.type <= 99;
        boolean statusWasHiddenByFlags = (this.mTypesHiddenByFlags & WindowInsets.Type.statusBars()) != 0;
        boolean statusIsHiddenByFlags = (sysUiVis & 4) != 0 || ((flags & 1024) != 0 && matchParent && nonAttachedAppWindow);
        boolean navWasHiddenByFlags = (this.mTypesHiddenByFlags & WindowInsets.Type.navigationBars()) != 0;
        boolean navIsHiddenByFlags = (sysUiVis & 2) != 0;
        int typesToHide = 0;
        int typesToShow = 0;
        if (statusIsHiddenByFlags && !statusWasHiddenByFlags) {
            typesToHide = 0 | WindowInsets.Type.statusBars();
        } else if (!statusIsHiddenByFlags && statusWasHiddenByFlags) {
            typesToShow = 0 | WindowInsets.Type.statusBars();
        }
        if (navIsHiddenByFlags && !navWasHiddenByFlags) {
            typesToHide |= WindowInsets.Type.navigationBars();
        } else if (!navIsHiddenByFlags && navWasHiddenByFlags) {
            typesToShow |= WindowInsets.Type.navigationBars();
        }
        if (typesToHide != 0) {
            getInsetsController().hide(typesToHide);
        }
        if (typesToShow != 0) {
            getInsetsController().show(typesToShow);
        }
        this.mTypesHiddenByFlags |= typesToHide;
        this.mTypesHiddenByFlags &= ~typesToShow;
        updateShowChinBar();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean measureHierarchy(android.view.View r20, android.view.WindowManager.LayoutParams r21, android.content.res.Resources r22, int r23, int r24, boolean r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.measureHierarchy(android.view.View, android.view.WindowManager$LayoutParams, android.content.res.Resources, int, int, boolean):boolean");
    }

    private boolean setMeasuredRootSizeFromSpec(int widthMeasureSpec, int heightMeasureSpec) {
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (widthMode != 1073741824 || heightMode != 1073741824) {
            return false;
        }
        this.mMeasuredWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        this.mMeasuredHeight = View.MeasureSpec.getSize(heightMeasureSpec);
        return true;
    }

    void transformMatrixToGlobal(Matrix m) {
        m.preTranslate(this.mAttachInfo.mWindowLeft, this.mAttachInfo.mWindowTop);
    }

    void transformMatrixToLocal(Matrix m) {
        m.postTranslate(-this.mAttachInfo.mWindowLeft, -this.mAttachInfo.mWindowTop);
    }

    WindowInsets getWindowInsets(boolean forceConstruct) {
        if (this.mLastWindowInsets == null || forceConstruct) {
            Configuration config = getConfiguration();
            this.mLastWindowInsets = this.mInsetsController.calculateInsets(config.isScreenRound(), this.mWindowAttributes.type, config.windowConfiguration.getActivityType(), this.mWindowAttributes.softInputMode, this.mWindowAttributes.flags, this.mWindowAttributes.systemUiVisibility | this.mWindowAttributes.subtreeSystemUiVisibility);
            this.mAttachInfo.mContentInsets.set(this.mLastWindowInsets.getSystemWindowInsets().toRect());
            this.mAttachInfo.mStableInsets.set(this.mLastWindowInsets.getStableInsets().toRect());
            this.mAttachInfo.mVisibleInsets.set(this.mInsetsController.calculateVisibleInsets(this.mWindowAttributes.type, config.windowConfiguration.getActivityType(), this.mWindowAttributes.softInputMode, this.mWindowAttributes.flags).toRect());
        }
        if (this.mLastWindowInsets != null && this.mLastWindowInsets.isVisible(WindowInsets.Type.secIme()) && !this.mLastWindowInsets.isVisible(WindowInsets.Type.ime())) {
            return new WindowInsets.Builder(this.mLastWindowInsets, true).setInsets(WindowInsets.Type.ime(), this.mLastWindowInsets.getInsets(WindowInsets.Type.secIme())).setVisible(WindowInsets.Type.ime(), true).build();
        }
        return this.mLastWindowInsets;
    }

    public void dispatchApplyInsets(View host) {
        Trace.traceBegin(8L, "dispatchApplyInsets");
        boolean isInLandFullScreen = false;
        this.mApplyInsetsRequested = false;
        WindowInsets insets = getWindowInsets(true);
        if (this.mMayIgnoreSpecInsets) {
            WindowConfiguration winConfig = getConfiguration().windowConfiguration;
            winConfig.getRotation();
            Rect bounds = winConfig.getBounds();
            int windowMode = winConfig.getWindowingMode();
            if (bounds.width() > bounds.height() && windowMode == 1 && isInExpand(bounds.width(), bounds.height())) {
                isInLandFullScreen = true;
            }
            VLog.i(TAG, "dispatchApplyInsets mMayIgnoreSpecInsets mTag=" + this.mTag + " isInLandFullScreen=" + isInLandFullScreen + " bounds=" + bounds + " windowMode=" + windowMode);
            if (isInLandFullScreen) {
                insets.setDisplaycutoutInsetsNone();
                insets.setDisplaycutoutInsetsNoneForMax();
            }
        }
        if (!shouldDispatchCutout()) {
            insets = insets.consumeDisplayCutout();
        }
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.dispatchApplyWindowInsets(insets);
            if (updateShowChinBar()) {
                this.mWindowAttributesChanged = true;
                if (this.mNeedRelayoutWindow) {
                    try {
                        int requestedWidth = (int) ((this.mMeasuredWidth * this.mAttachInfo.mApplicationScale) + 0.5f);
                        int requestedHeight = (int) ((this.mMeasuredHeight * this.mAttachInfo.mApplicationScale) + 0.5f);
                        this.mRelayoutSeq++;
                        this.mWindowSession.relayoutAsync(this.mWindow, this.mWindowAttributes, requestedWidth, requestedHeight, this.mView.getVisibility(), 0, this.mRelayoutSeq, this.mLastSyncSeqId);
                    } catch (RemoteException e) {
                        this.mRelayoutSeq--;
                    }
                }
            }
        }
        host.dispatchApplyWindowInsets(insets);
        this.mAttachInfo.delayNotifyContentCaptureInsetsEvent(insets.getInsets(WindowInsets.Type.all()));
        Trace.traceEnd(8L);
    }

    private boolean shouldDispatchCutout() {
        return this.mWindowAttributes.layoutInDisplayCutoutMode == 3 || this.mWindowAttributes.layoutInDisplayCutoutMode == 1;
    }

    public InsetsController getInsetsController() {
        return this.mInsetsController;
    }

    private static boolean shouldUseDisplaySize(WindowManager.LayoutParams lp) {
        return lp.type == 2041 || lp.type == 2011 || lp.type == 2020;
    }

    private static boolean shouldOptimizeMeasure(WindowManager.LayoutParams lp) {
        return (lp.privateFlags & 512) != 0;
    }

    private Rect getWindowBoundsInsetSystemBars() {
        Rect bounds = new Rect(this.mContext.getResources().getConfiguration().windowConfiguration.getBounds());
        int types = WindowInsets.Type.systemBars();
        if ("flip".equals(FtDeviceInfo.getDeviceType()) && !this.mInsetsController.isStatusInsetsReal()) {
            types &= ~WindowInsets.Type.statusBars();
        }
        bounds.inset(this.mInsetsController.getState().calculateInsets(bounds, types, false));
        return bounds;
    }

    int dipToPx(int dip) {
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        return (int) ((displayMetrics.density * dip) + 0.5f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:1563|1564|(1:1568)(1:1567)|1569|1570|(1:1589)(3:2267|1573|(7:1575|1576|2265|1577|1578|2290|1579)(1:1583))|(4:2299|1590|(1:1618)(9:2273|1593|(1:1595)(1:1601)|1602|(1:1604)(1:1605)|1606|(4:1608|1609|2296|1610)(1:1611)|1612|1613)|(4:2288|1619|(5:1621|2305|1622|1623|1624)(1:1634)|(13:2277|1635|(1:1637)(1:1638)|1639|(1:1644)(1:1643)|1645|(1:1650)(1:1649)|1651|1652|(1:1657)(1:1658)|1659|(1:1661)|(2:1663|1664)(1:1665))))|(3:2312|1667|(18:1669|(0)(1:1672)|2287|(4:1687|2307|1688|(27:2320|1690|(1:1692)|1693|1694|(3:2318|1696|(1:1698))|1706|2316|1768|2309|(1:1785)(1:(7:1771|(1:1776)(1:1775)|1777|(1:1779)(1:1780)|1781|1782|1783)(1:1784))|1786|(1:(1:1789)(1:1790))|1791|(1:1793)|1794|1847|(1:1849)(1:1850)|1851|(1:1855)|1856|(6:1858|(1:1860)|1861|(2:1863|(4:1865|(1:1867)|2324|1868)(1:1869))|(3:1878|(4:1880|(1:1882)|2325|1883)(1:1884)|1885)(1:1886)|(4:1888|2261|1889|1890))(1:1894)|1895|(1:1906)|1907|(2:1915|(8:1923|(1:1925)|1926|(1:1928)(1:1929)|1930|(1:1932)(1:1933)|(3:1935|(1:1937)(1:1938)|1939)(1:1940)|1941)(1:1922))(1:1942)|1943)(1:1728))(2:1733|(8:1735|(1:1737)|1738|(1:1740)|1741|(1:1743)|1744|(1:1746))(1:(2:1751|(3:1757|2257|1758))))|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(8:1853|1855|1856|(0)(0)|1895|(2:1897|1906)|1907|(4:1909|1913|1915|(10:1917|1923|(0)|1926|(0)(0)|1930|(0)(0)|(0)(0)|1941|1943)(0))(3:1913|1915|(0)(0)))(0)))(1:1677)|2271|1678|1679|(1:1683)|1684|1685|2287|(0)(0)|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:1563|1564|(1:1568)(1:1567)|1569|1570|(1:1589)(3:2267|1573|(7:1575|1576|2265|1577|1578|2290|1579)(1:1583))|2299|1590|(1:1618)(9:2273|1593|(1:1595)(1:1601)|1602|(1:1604)(1:1605)|1606|(4:1608|1609|2296|1610)(1:1611)|1612|1613)|2288|1619|(5:1621|2305|1622|1623|1624)(1:1634)|(13:2277|1635|(1:1637)(1:1638)|1639|(1:1644)(1:1643)|1645|(1:1650)(1:1649)|1651|1652|(1:1657)(1:1658)|1659|(1:1661)|(2:1663|1664)(1:1665))|(3:2312|1667|(18:1669|(0)(1:1672)|2287|(4:1687|2307|1688|(27:2320|1690|(1:1692)|1693|1694|(3:2318|1696|(1:1698))|1706|2316|1768|2309|(1:1785)(1:(7:1771|(1:1776)(1:1775)|1777|(1:1779)(1:1780)|1781|1782|1783)(1:1784))|1786|(1:(1:1789)(1:1790))|1791|(1:1793)|1794|1847|(1:1849)(1:1850)|1851|(1:1855)|1856|(6:1858|(1:1860)|1861|(2:1863|(4:1865|(1:1867)|2324|1868)(1:1869))|(3:1878|(4:1880|(1:1882)|2325|1883)(1:1884)|1885)(1:1886)|(4:1888|2261|1889|1890))(1:1894)|1895|(1:1906)|1907|(2:1915|(8:1923|(1:1925)|1926|(1:1928)(1:1929)|1930|(1:1932)(1:1933)|(3:1935|(1:1937)(1:1938)|1939)(1:1940)|1941)(1:1922))(1:1942)|1943)(1:1728))(2:1733|(8:1735|(1:1737)|1738|(1:1740)|1741|(1:1743)|1744|(1:1746))(1:(2:1751|(3:1757|2257|1758))))|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(8:1853|1855|1856|(0)(0)|1895|(2:1897|1906)|1907|(4:1909|1913|1915|(10:1917|1923|(0)|1926|(0)(0)|1930|(0)(0)|(0)(0)|1941|1943)(0))(3:1913|1915|(0)(0)))(0)))(1:1677)|2271|1678|1679|(1:1683)|1684|1685|2287|(0)(0)|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:1563|1564|(1:1568)(1:1567)|1569|1570|(1:1589)(3:2267|1573|(7:1575|1576|2265|1577|1578|2290|1579)(1:1583))|2299|1590|(1:1618)(9:2273|1593|(1:1595)(1:1601)|1602|(1:1604)(1:1605)|1606|(4:1608|1609|2296|1610)(1:1611)|1612|1613)|2288|1619|(5:1621|2305|1622|1623|1624)(1:1634)|2277|1635|(1:1637)(1:1638)|1639|(1:1644)(1:1643)|1645|(1:1650)(1:1649)|1651|1652|(1:1657)(1:1658)|1659|(1:1661)|(2:1663|1664)(1:1665)|(3:2312|1667|(18:1669|(0)(1:1672)|2287|(4:1687|2307|1688|(27:2320|1690|(1:1692)|1693|1694|(3:2318|1696|(1:1698))|1706|2316|1768|2309|(1:1785)(1:(7:1771|(1:1776)(1:1775)|1777|(1:1779)(1:1780)|1781|1782|1783)(1:1784))|1786|(1:(1:1789)(1:1790))|1791|(1:1793)|1794|1847|(1:1849)(1:1850)|1851|(1:1855)|1856|(6:1858|(1:1860)|1861|(2:1863|(4:1865|(1:1867)|2324|1868)(1:1869))|(3:1878|(4:1880|(1:1882)|2325|1883)(1:1884)|1885)(1:1886)|(4:1888|2261|1889|1890))(1:1894)|1895|(1:1906)|1907|(2:1915|(8:1923|(1:1925)|1926|(1:1928)(1:1929)|1930|(1:1932)(1:1933)|(3:1935|(1:1937)(1:1938)|1939)(1:1940)|1941)(1:1922))(1:1942)|1943)(1:1728))(2:1733|(8:1735|(1:1737)|1738|(1:1740)|1741|(1:1743)|1744|(1:1746))(1:(2:1751|(3:1757|2257|1758))))|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(8:1853|1855|1856|(0)(0)|1895|(2:1897|1906)|1907|(4:1909|1913|1915|(10:1917|1923|(0)|1926|(0)(0)|1930|(0)(0)|(0)(0)|1941|1943)(0))(3:1913|1915|(0)(0)))(0)))(1:1677)|2271|1678|1679|(1:1683)|1684|1685|2287|(0)(0)|1767|2316|1768|2309|(0)(0)|1786|(0)|1791|(0)|1794|1847|(0)(0)|1851|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:1720:0x0b49, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1721:0x0b4a, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1723:0x0b54, code lost:
    
        r5 = r44;
        r6 = 8;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1795:0x0c7b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1796:0x0c7c, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1798:0x0c84, code lost:
    
        r5 = r44;
        r6 = 8;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1799:0x0c8a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1800:0x0c8b, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1802:0x0c95, code lost:
    
        r5 = r44;
        r6 = 8;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1803:0x0c9d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1804:0x0c9e, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1806:0x0ca9, code lost:
    
        r38 = r5;
        r10 = r39;
        r5 = r44;
        r6 = 8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1207:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:1384:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:1391:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:1395:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:1398:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:1399:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:1401:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:1412:0x0541 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1419:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:1421:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:1426:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:1431:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:1433:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:1437:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:1438:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:1441:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:1442:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:1445:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:1446:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:1449:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:1456:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:1459:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:1482:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:1486:0x071a A[Catch: all -> 0x0d71, RemoteException -> 0x0d84, TryCatch #47 {RemoteException -> 0x0d84, all -> 0x0d71, blocks: (B:1483:0x0714, B:1487:0x0724, B:1486:0x071a), top: B:2303:0x0714 }] */
    /* JADX WARN: Removed duplicated region for block: B:1490:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:1491:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:1510:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:1511:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:1546:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:1549:0x0836 A[Catch: all -> 0x0860, RemoteException -> 0x0870, TRY_ENTER, TRY_LEAVE, TryCatch #50 {RemoteException -> 0x0870, all -> 0x0860, blocks: (B:1525:0x07b5, B:1532:0x07e7, B:1536:0x07f1, B:1540:0x07fb, B:1549:0x0836, B:1557:0x088b, B:1563:0x089b), top: B:2297:0x07b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:1561:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:1563:0x089b A[Catch: all -> 0x0860, RemoteException -> 0x0870, TRY_LEAVE, TryCatch #50 {RemoteException -> 0x0870, all -> 0x0860, blocks: (B:1525:0x07b5, B:1532:0x07e7, B:1536:0x07f1, B:1540:0x07fb, B:1549:0x0836, B:1557:0x088b, B:1563:0x089b), top: B:2297:0x07b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:1568:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:1687:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:1733:0x0b92  */
    /* JADX WARN: Removed duplicated region for block: B:1770:0x0c0a  */
    /* JADX WARN: Removed duplicated region for block: B:1785:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:1788:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:1793:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:1839:0x0db6  */
    /* JADX WARN: Removed duplicated region for block: B:1845:0x0dd7  */
    /* JADX WARN: Removed duplicated region for block: B:1849:0x0de0  */
    /* JADX WARN: Removed duplicated region for block: B:1850:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:1853:0x0e1b  */
    /* JADX WARN: Removed duplicated region for block: B:1855:0x0e23  */
    /* JADX WARN: Removed duplicated region for block: B:1858:0x0e33  */
    /* JADX WARN: Removed duplicated region for block: B:1894:0x0ef8  */
    /* JADX WARN: Removed duplicated region for block: B:1917:0x0f49  */
    /* JADX WARN: Removed duplicated region for block: B:1923:0x0f5a  */
    /* JADX WARN: Removed duplicated region for block: B:1925:0x0f72  */
    /* JADX WARN: Removed duplicated region for block: B:1928:0x0fd4  */
    /* JADX WARN: Removed duplicated region for block: B:1929:0x0fe7  */
    /* JADX WARN: Removed duplicated region for block: B:1932:0x0ff1  */
    /* JADX WARN: Removed duplicated region for block: B:1933:0x1004  */
    /* JADX WARN: Removed duplicated region for block: B:1935:0x1008  */
    /* JADX WARN: Removed duplicated region for block: B:1940:0x1037  */
    /* JADX WARN: Removed duplicated region for block: B:1946:0x1051  */
    /* JADX WARN: Removed duplicated region for block: B:1949:0x106a  */
    /* JADX WARN: Removed duplicated region for block: B:1960:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:1962:0x10a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1967:0x10b2  */
    /* JADX WARN: Removed duplicated region for block: B:1969:0x10ba  */
    /* JADX WARN: Removed duplicated region for block: B:1974:0x10c4  */
    /* JADX WARN: Removed duplicated region for block: B:1976:0x10c7  */
    /* JADX WARN: Removed duplicated region for block: B:1980:0x10d0  */
    /* JADX WARN: Removed duplicated region for block: B:1983:0x10d5  */
    /* JADX WARN: Removed duplicated region for block: B:1987:0x1120  */
    /* JADX WARN: Removed duplicated region for block: B:2006:0x11c4  */
    /* JADX WARN: Removed duplicated region for block: B:2009:0x11cb  */
    /* JADX WARN: Removed duplicated region for block: B:2010:0x11d2  */
    /* JADX WARN: Removed duplicated region for block: B:2015:0x11e2  */
    /* JADX WARN: Removed duplicated region for block: B:2017:0x11e9  */
    /* JADX WARN: Removed duplicated region for block: B:2020:0x11fc  */
    /* JADX WARN: Removed duplicated region for block: B:2032:0x1262  */
    /* JADX WARN: Removed duplicated region for block: B:2035:0x1275  */
    /* JADX WARN: Removed duplicated region for block: B:2038:0x127b  */
    /* JADX WARN: Removed duplicated region for block: B:2041:0x127f  */
    /* JADX WARN: Removed duplicated region for block: B:2066:0x12e3  */
    /* JADX WARN: Removed duplicated region for block: B:2078:0x1301  */
    /* JADX WARN: Removed duplicated region for block: B:2105:0x13ae  */
    /* JADX WARN: Removed duplicated region for block: B:2106:0x13b4  */
    /* JADX WARN: Removed duplicated region for block: B:2108:0x13b8  */
    /* JADX WARN: Removed duplicated region for block: B:2112:0x13c0  */
    /* JADX WARN: Removed duplicated region for block: B:2114:0x13c4  */
    /* JADX WARN: Removed duplicated region for block: B:2117:0x13c9  */
    /* JADX WARN: Removed duplicated region for block: B:2119:0x13ce A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2123:0x13e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2125:0x13ec  */
    /* JADX WARN: Removed duplicated region for block: B:2128:0x13fc  */
    /* JADX WARN: Removed duplicated region for block: B:2130:0x1403 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2133:0x1408  */
    /* JADX WARN: Removed duplicated region for block: B:2136:0x1415 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2141:0x141e  */
    /* JADX WARN: Removed duplicated region for block: B:2143:0x1421  */
    /* JADX WARN: Removed duplicated region for block: B:2152:0x144c  */
    /* JADX WARN: Removed duplicated region for block: B:2154:0x1450  */
    /* JADX WARN: Removed duplicated region for block: B:2169:0x14b9  */
    /* JADX WARN: Removed duplicated region for block: B:2204:0x157d  */
    /* JADX WARN: Removed duplicated region for block: B:2207:0x1587  */
    /* JADX WARN: Removed duplicated region for block: B:2216:0x15b2  */
    /* JADX WARN: Removed duplicated region for block: B:2244:0x1638  */
    /* JADX WARN: Removed duplicated region for block: B:2294:0x073f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2301:0x0657 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2314:0x0793 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2331:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v175 */
    /* JADX WARN: Type inference failed for: r10v176 */
    /* JADX WARN: Type inference failed for: r10v77 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v86, types: [boolean] */
    /* JADX WARN: Type inference failed for: r39v16 */
    /* JADX WARN: Type inference failed for: r39v17 */
    /* JADX WARN: Type inference failed for: r39v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void performTraversals() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 5716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.performTraversals():void");
    }

    private void createSyncIfNeeded() {
        if (isInWMSRequestedSync() || !this.mReportNextDraw) {
            return;
        }
        final int seqId = this.mSyncSeqId;
        this.mWmsRequestSyncGroupState = 1;
        this.mWmsRequestSyncGroup = new SurfaceSyncGroup("wmsSync-" + this.mTag, new Consumer() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$createSyncIfNeeded$4(seqId, (SurfaceControl.Transaction) obj);
            }
        });
        if (this.mAppStartInfoTimestampsFlagValue && !this.mAppStartTrackingStarted) {
            this.mAppStartTrackingStarted = true;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.addTransactionCompletedListener(this.mSimpleExecutor, new Consumer<SurfaceControl.TransactionStats>() { // from class: android.view.ViewRootImpl.6
                AnonymousClass6() {
                }

                @Override // java.util.function.Consumer
                public void accept(SurfaceControl.TransactionStats transactionStats) {
                    SyncFence presentFence = transactionStats.getPresentFence();
                    if (presentFence.awaitForever() && ViewRootImpl.this.mFirstFramePresentedTimeNs == -1) {
                        ViewRootImpl.this.mFirstFramePresentedTimeNs = presentFence.getSignalTime();
                        ViewRootImpl.this.maybeSendAppStartTimes();
                    }
                    presentFence.close();
                }
            });
            applyTransactionOnDraw(transaction);
        }
        if (DEBUG_BLAST) {
            Log.d(this.mTag, "Setup new sync=" + this.mWmsRequestSyncGroup.getName());
        }
        this.mWmsRequestSyncGroup.add(this, (Runnable) null);
    }

    public /* synthetic */ void lambda$createSyncIfNeeded$4(final int seqId, SurfaceControl.Transaction t) {
        this.mWmsRequestSyncGroupState = 3;
        if (this.mWindowSession instanceof Binder) {
            final SurfaceControl.Transaction transactionCopy = new SurfaceControl.Transaction();
            transactionCopy.merge(t);
            this.mHandler.postAtFrontOfQueue(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$createSyncIfNeeded$3(transactionCopy, seqId);
                }
            });
            return;
        }
        lambda$createSyncIfNeeded$3(t, seqId);
    }

    /* renamed from: android.view.ViewRootImpl$6 */
    class AnonymousClass6 implements Consumer<SurfaceControl.TransactionStats> {
        AnonymousClass6() {
        }

        @Override // java.util.function.Consumer
        public void accept(SurfaceControl.TransactionStats transactionStats) {
            SyncFence presentFence = transactionStats.getPresentFence();
            if (presentFence.awaitForever() && ViewRootImpl.this.mFirstFramePresentedTimeNs == -1) {
                ViewRootImpl.this.mFirstFramePresentedTimeNs = presentFence.getSignalTime();
                ViewRootImpl.this.maybeSendAppStartTimes();
            }
            presentFence.close();
        }
    }

    public void maybeSendAppStartTimes() {
        if (this.mAppStartTimestampsSent.get()) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl.7
            AnonymousClass7() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ViewRootImpl.this.mRenderThreadDrawStartTimeNs == -1) {
                    return;
                }
                try {
                    ActivityManager.getService().reportStartInfoViewTimestamps(ViewRootImpl.this.mRenderThreadDrawStartTimeNs, ViewRootImpl.this.mFirstFramePresentedTimeNs);
                    ViewRootImpl.this.mAppStartTimestampsSent.set(true);
                } catch (RemoteException e) {
                    if (ViewRootImpl.DBG) {
                        Log.d(ViewRootImpl.TAG, "Exception attempting to report start timestamps.", e);
                    }
                }
            }
        });
    }

    /* renamed from: android.view.ViewRootImpl$7 */
    class AnonymousClass7 implements Runnable {
        AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewRootImpl.this.mRenderThreadDrawStartTimeNs == -1) {
                return;
            }
            try {
                ActivityManager.getService().reportStartInfoViewTimestamps(ViewRootImpl.this.mRenderThreadDrawStartTimeNs, ViewRootImpl.this.mFirstFramePresentedTimeNs);
                ViewRootImpl.this.mAppStartTimestampsSent.set(true);
            } catch (RemoteException e) {
                if (ViewRootImpl.DBG) {
                    Log.d(ViewRootImpl.TAG, "Exception attempting to report start timestamps.", e);
                }
            }
        }
    }

    private void applySensitiveContentAppProtection(boolean enableProtection) {
        try {
            if (this.mSensitiveContentProtectionService == null) {
                return;
            }
            if (DEBUG_SENSITIVE_CONTENT) {
                Log.d(TAG, "Notify sensitive content, package=" + this.mContext.getPackageName() + ", token=" + getWindowToken() + ", flag=" + enableProtection);
            }
            this.mSensitiveContentProtectionService.setSensitiveContentProtection(getWindowToken(), this.mContext.getPackageName(), enableProtection);
        } catch (RemoteException ex) {
            Log.e(TAG, "Unable to protect sensitive content during screen share", ex);
        }
    }

    void addSensitiveContentAppProtection() {
        applySensitiveContentAppProtection(true);
    }

    void removeSensitiveContentAppProtection() {
        if (!Flags.sensitiveContentPrematureProtectionRemovedFix()) {
            applySensitiveContentAppProtection(false);
            return;
        }
        if (DEBUG_SENSITIVE_CONTENT) {
            Log.d(TAG, "Add transaction to remove sensitive content protection, package=" + this.mContext.getPackageName() + ", token=" + getWindowToken());
        }
        SurfaceControl.Transaction t = new SurfaceControl.Transaction();
        t.addTransactionCommittedListener(this.mExecutor, new SurfaceControl.TransactionCommittedListener() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda5
            @Override // android.view.SurfaceControl.TransactionCommittedListener
            public final void onTransactionCommitted() {
                this.f$0.lambda$removeSensitiveContentAppProtection$5();
            }
        });
        applyTransactionOnDraw(t);
    }

    public /* synthetic */ void lambda$removeSensitiveContentAppProtection$5() {
        if (this.mAttachInfo.mSensitiveViewsCount == 0) {
            applySensitiveContentAppProtection(false);
        }
    }

    private void notifyContentCaptureEvents() {
        if (!isContentCaptureEnabled()) {
            if (DEBUG_CONTENT_CAPTURE) {
                Log.d(this.mTag, "notifyContentCaptureEvents while disabled");
            }
            this.mAttachInfo.mContentCaptureEvents = null;
        } else {
            ContentCaptureManager manager = this.mAttachInfo.mContentCaptureManager;
            if (manager != null && this.mAttachInfo.mContentCaptureEvents != null) {
                ContentCaptureSession session = manager.getMainContentCaptureSession();
                session.notifyContentCaptureEvents(this.mAttachInfo.mContentCaptureEvents);
            }
            this.mAttachInfo.mContentCaptureEvents = null;
        }
    }

    private void notifyHolderSurfaceDestroyed() {
        this.mSurfaceHolder.ungetCallbacks();
        SurfaceHolder.Callback[] callbacks = this.mSurfaceHolder.getCallbacks();
        if (callbacks != null) {
            for (SurfaceHolder.Callback c : callbacks) {
                c.surfaceDestroyed(this.mSurfaceHolder);
            }
        }
    }

    public void maybeHandleWindowMove(Rect frame) {
        boolean windowMoved = (this.mAttachInfo.mWindowLeft == frame.left && this.mAttachInfo.mWindowTop == frame.top) ? false : true;
        if (windowMoved) {
            this.mAttachInfo.mWindowLeft = frame.left;
            this.mAttachInfo.mWindowTop = frame.top;
        }
        if (windowMoved || this.mAttachInfo.mNeedsUpdateLightCenter) {
            if (this.mAttachInfo.mThreadedRenderer != null) {
                this.mAttachInfo.mThreadedRenderer.setLightCenter(this.mAttachInfo);
            }
            this.mAttachInfo.mNeedsUpdateLightCenter = false;
        }
    }

    public void handleWindowFocusChanged() {
        synchronized (this) {
            if (this.mWindowFocusChanged) {
                this.mWindowFocusChanged = false;
                boolean hasWindowFocus = this.mUpcomingWindowFocus;
                if (hasWindowFocus) {
                    this.mInsetsController.onWindowFocusGained(getFocusedViewOrNull() != null);
                } else {
                    this.mInsetsController.onWindowFocusLost();
                }
                if (this.mAdded) {
                    dispatchFocusEvent(hasWindowFocus, false);
                    this.mImeFocusController.onPostWindowFocus(getFocusedViewOrNull(), hasWindowFocus, this.mWindowAttributes);
                    if (hasWindowFocus) {
                        this.mWindowAttributes.softInputMode &= -257;
                        ((WindowManager.LayoutParams) this.mView.getLayoutParams()).softInputMode &= -257;
                        maybeFireAccessibilityWindowStateChangedEvent();
                        fireAccessibilityFocusEventIfHasFocusedNode();
                    } else if (this.mPointerCapture) {
                        handlePointerCaptureChanged(false);
                    }
                    if (this.mVivoViewRootImpl != null) {
                        this.mVivoViewRootImpl.onFocusChanged(hasWindowFocus);
                    }
                }
                this.mFirstInputStage.onWindowFocusChanged(hasWindowFocus);
                if (hasWindowFocus) {
                    handleContentCaptureFlush();
                }
            }
        }
    }

    public void dispatchCompatFakeFocus() {
        boolean aboutToHaveFocus;
        synchronized (this) {
            aboutToHaveFocus = this.mWindowFocusChanged && this.mUpcomingWindowFocus;
        }
        boolean alreadyHaveFocus = this.mAttachInfo.mHasWindowFocus;
        if (aboutToHaveFocus || alreadyHaveFocus) {
            return;
        }
        EventLog.writeEvent(LOGTAG_INPUT_FOCUS, "Giving fake focus to " + this.mBasePackageName, "reason=unity bug workaround");
        dispatchFocusEvent(true, true);
        EventLog.writeEvent(LOGTAG_INPUT_FOCUS, "Removing fake focus from " + this.mBasePackageName, "reason=timeout callback");
        dispatchFocusEvent(false, true);
    }

    private void dispatchFocusEvent(boolean hasWindowFocus, boolean fakeFocus) {
        profileRendering(hasWindowFocus);
        if (hasWindowFocus && this.mAttachInfo.mThreadedRenderer != null && this.mSurface.isValid()) {
            this.mFullRedrawNeeded = true;
            try {
                Rect surfaceInsets = this.mWindowAttributes.surfaceInsets;
                this.mAttachInfo.mThreadedRenderer.initializeIfNeeded(this.mWidth, this.mHeight, this.mAttachInfo, this.mSurface, surfaceInsets);
            } catch (Surface.OutOfResourcesException e) {
                Log.e(this.mTag, "OutOfResourcesException locking surface", e);
                try {
                    if (!this.mWindowSession.outOfMemory(this.mWindow)) {
                        Slog.w(this.mTag, "No processes killed for memory; killing self");
                        Process.killProcess(Process.myPid());
                    }
                } catch (RemoteException e2) {
                }
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(6), 500L);
                return;
            }
        }
        this.mAttachInfo.mHasWindowFocus = hasWindowFocus;
        if (!fakeFocus) {
            this.mImeFocusController.onPreWindowFocus(hasWindowFocus, this.mWindowAttributes);
        }
        if (this.mView != null) {
            this.mAttachInfo.mKeyDispatchState.reset();
            WindowConfiguration winConfig = getCompatWindowConfiguration();
            if ((this.mWindowAttributes != null && this.mWindowAttributes.getTitle() != null && !"com.amazon.avod.thirdpartyclient/com.amazon.avod.thirdpartyclient.ThirdPartyPlaybackActivity".equals(this.mWindowAttributes.getTitle().toString())) || winConfig.getWindowingMode() != 106 || hasWindowFocus) {
                this.mView.dispatchWindowFocusChanged(hasWindowFocus);
                this.mAttachInfo.mTreeObserver.dispatchOnWindowFocusChange(hasWindowFocus);
            }
            if (this.mAttachInfo.mTooltipHost != null) {
                this.mAttachInfo.mTooltipHost.hideTooltip();
            }
        }
    }

    public void handleWindowTouchModeChanged() {
        boolean inTouchMode;
        synchronized (this) {
            inTouchMode = this.mUpcomingInTouchMode;
        }
        ensureTouchModeLocally(inTouchMode);
    }

    private void maybeFireAccessibilityWindowStateChangedEvent() {
        boolean isToast = this.mWindowAttributes != null && this.mWindowAttributes.type == 2005;
        if (!isToast && this.mView != null) {
            this.mView.sendAccessibilityEvent(32);
        }
    }

    private void fireAccessibilityFocusEventIfHasFocusedNode() {
        View focusedView;
        if (!this.mAccessibilityManager.isEnabled() || (focusedView = this.mView.findFocus()) == null) {
            return;
        }
        AccessibilityNodeProvider provider = focusedView.getAccessibilityNodeProvider();
        if (provider == null) {
            focusedView.sendAccessibilityEvent(8);
            return;
        }
        AccessibilityNodeInfo focusedNode = findFocusedVirtualNode(provider);
        if (focusedNode != null) {
            int virtualId = AccessibilityNodeInfo.getVirtualDescendantId(focusedNode.getSourceNodeId());
            AccessibilityEvent event = AccessibilityEvent.obtain(8);
            event.setSource(focusedView, virtualId);
            event.setPackageName(focusedNode.getPackageName());
            event.setChecked(focusedNode.isChecked());
            event.setContentDescription(focusedNode.getContentDescription());
            event.setPassword(focusedNode.isPassword());
            event.getText().add(focusedNode.getText());
            event.setEnabled(focusedNode.isEnabled());
            focusedView.getParent().requestSendAccessibilityEvent(focusedView, event);
            focusedNode.recycle();
        }
    }

    private AccessibilityNodeInfo findFocusedVirtualNode(AccessibilityNodeProvider provider) {
        AccessibilityNodeInfo current;
        AccessibilityNodeInfo focusedNode = provider.findFocus(1);
        if (focusedNode != null) {
            return focusedNode;
        }
        if (!this.mContext.isAutofillCompatibilityEnabled() || (current = provider.createAccessibilityNodeInfo(-1)) == null) {
            return null;
        }
        if (current.isFocused()) {
            return current;
        }
        Queue<AccessibilityNodeInfo> fringe = new ArrayDeque<>();
        fringe.offer(current);
        while (!fringe.isEmpty()) {
            AccessibilityNodeInfo current2 = fringe.poll();
            LongArray childNodeIds = current2.getChildNodeIds();
            if (childNodeIds != null && childNodeIds.size() > 0) {
                int childCount = childNodeIds.size();
                for (int i = 0; i < childCount; i++) {
                    int virtualId = AccessibilityNodeInfo.getVirtualDescendantId(childNodeIds.get(i));
                    AccessibilityNodeInfo child = provider.createAccessibilityNodeInfo(virtualId);
                    if (child != null) {
                        if (child.isFocused()) {
                            return child;
                        }
                        fringe.offer(child);
                    }
                }
                current2.recycle();
            }
        }
        return null;
    }

    private void handleOutOfResourcesException(Surface.OutOfResourcesException e) {
        Log.e(this.mTag, "OutOfResourcesException initializing HW surface", e);
        try {
            if (!this.mWindowSession.outOfMemory(this.mWindow) && Process.myUid() != 1000) {
                Slog.w(this.mTag, "No processes killed for memory; killing self");
                Process.killProcess(Process.myPid());
            }
        } catch (RemoteException e2) {
        }
        this.mLayoutRequested = true;
    }

    private void performMeasure(int childWidthMeasureSpec, int childHeightMeasureSpec) {
        if (this.mView == null) {
            return;
        }
        Trace.traceBegin(8L, "measure");
        try {
            this.mView.measure(childWidthMeasureSpec, childHeightMeasureSpec);
            Trace.traceEnd(8L);
            this.mMeasuredWidth = this.mView.getMeasuredWidth();
            this.mMeasuredHeight = this.mView.getMeasuredHeight();
            this.mViewMeasureDeferred = false;
        } catch (Throwable th) {
            Trace.traceEnd(8L);
            throw th;
        }
    }

    boolean isInLayout() {
        return this.mInLayout;
    }

    boolean requestLayoutDuringLayout(View view) {
        if (view.mParent == null || view.mAttachInfo == null) {
            return true;
        }
        if (!this.mLayoutRequesters.contains(view)) {
            this.mLayoutRequesters.add(view);
        }
        return !this.mHandlingLayoutInLayoutRequest;
    }

    private void performLayout(WindowManager.LayoutParams lp, int desiredWindowWidth, int desiredWindowHeight) {
        ArrayList<View> validLayoutRequesters;
        this.mScrollMayChange = true;
        this.mInLayout = true;
        View host = this.mView;
        if (host == null) {
            return;
        }
        if (DEBUG_ORIENTATION || DEBUG_LAYOUT) {
            Log.v(this.mTag, "Laying out " + host + " to (" + host.getMeasuredWidth() + ", " + host.getMeasuredHeight() + NavigationBarInflaterView.KEY_CODE_END);
        }
        Trace.traceBegin(8L, TtmlUtils.TAG_LAYOUT);
        try {
            if (this.mVivoViewRootImpl != null) {
                this.mVivoViewRootImpl.onLayoutViewRoot(0, 0, host.getMeasuredWidth(), host.getMeasuredHeight());
            }
            host.layout(0, 0, host.getMeasuredWidth(), host.getMeasuredHeight());
            this.mInLayout = false;
            int numViewsRequestingLayout = this.mLayoutRequesters.size();
            if (numViewsRequestingLayout > 0 && (validLayoutRequesters = getValidLayoutRequesters(this.mLayoutRequesters, false)) != null) {
                this.mHandlingLayoutInLayoutRequest = true;
                int numValidRequests = validLayoutRequesters.size();
                for (int i = 0; i < numValidRequests; i++) {
                    View view = validLayoutRequesters.get(i);
                    Log.w("View", "requestLayout() improperly called by " + view + " during layout: running second layout pass");
                    view.requestLayout();
                }
                measureHierarchy(host, lp, this.mView.getContext().getResources(), desiredWindowWidth, desiredWindowHeight, false);
                this.mInLayout = true;
                host.layout(0, 0, host.getMeasuredWidth(), host.getMeasuredHeight());
                this.mHandlingLayoutInLayoutRequest = false;
                ArrayList<View> validLayoutRequesters2 = getValidLayoutRequesters(this.mLayoutRequesters, true);
                if (validLayoutRequesters2 != null) {
                    getRunQueue().post(new Runnable() { // from class: android.view.ViewRootImpl.8
                        final /* synthetic */ ArrayList val$finalRequesters;

                        AnonymousClass8(ArrayList validLayoutRequesters22) {
                            arrayList = validLayoutRequesters22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            int numValidRequests2 = arrayList.size();
                            for (int i2 = 0; i2 < numValidRequests2; i2++) {
                                View view2 = (View) arrayList.get(i2);
                                Log.w("View", "requestLayout() improperly called by " + view2 + " during second layout pass: posting in next frame");
                                view2.requestLayout();
                            }
                        }
                    });
                }
            }
            Trace.traceEnd(8L);
            this.mInLayout = false;
        } catch (Throwable th) {
            Trace.traceEnd(8L);
            throw th;
        }
    }

    /* renamed from: android.view.ViewRootImpl$8 */
    class AnonymousClass8 implements Runnable {
        final /* synthetic */ ArrayList val$finalRequesters;

        AnonymousClass8(ArrayList validLayoutRequesters22) {
            arrayList = validLayoutRequesters22;
        }

        @Override // java.lang.Runnable
        public void run() {
            int numValidRequests2 = arrayList.size();
            for (int i2 = 0; i2 < numValidRequests2; i2++) {
                View view2 = (View) arrayList.get(i2);
                Log.w("View", "requestLayout() improperly called by " + view2 + " during second layout pass: posting in next frame");
                view2.requestLayout();
            }
        }
    }

    private ArrayList<View> getValidLayoutRequesters(ArrayList<View> layoutRequesters, boolean secondLayoutRequests) {
        int numViewsRequestingLayout = layoutRequesters.size();
        ArrayList<View> validLayoutRequesters = null;
        for (int i = 0; i < numViewsRequestingLayout; i++) {
            View view = layoutRequesters.get(i);
            if (view != null && view.mAttachInfo != null && view.mParent != null && (secondLayoutRequests || (view.mPrivateFlags & 4096) == 4096)) {
                boolean gone = false;
                View parent = view;
                while (true) {
                    if (parent == null) {
                        break;
                    }
                    if ((parent.mViewFlags & 12) == 8) {
                        gone = true;
                        break;
                    }
                    if (parent.mParent instanceof View) {
                        parent = (View) parent.mParent;
                    } else {
                        parent = null;
                    }
                }
                if (!gone) {
                    if (validLayoutRequesters == null) {
                        validLayoutRequesters = new ArrayList<>();
                    }
                    validLayoutRequesters.add(view);
                }
            }
        }
        if (!secondLayoutRequests) {
            for (int i2 = 0; i2 < numViewsRequestingLayout; i2++) {
                View view2 = layoutRequesters.get(i2);
                while (view2 != null && (view2.mPrivateFlags & 4096) != 0) {
                    view2.mPrivateFlags &= -4097;
                    if (view2.mParent instanceof View) {
                        view2 = (View) view2.mParent;
                    } else {
                        view2 = null;
                    }
                }
            }
        }
        layoutRequesters.clear();
        return validLayoutRequesters;
    }

    @Override // android.view.ViewParent
    public void requestTransparentRegion(View child) {
        checkThread();
        if (this.mView != child) {
            return;
        }
        if ((this.mView.mPrivateFlags & 512) == 0) {
            this.mView.mPrivateFlags |= 512;
            this.mWindowAttributesChanged = true;
            if (DEBUG_LAYOUT || DEBUG_RELAYOUT) {
                VLog.d("relayout_log", "mView=" + this.mView + " packageName=" + this.mBasePackageName + " mWindowAttributesChanged due requestTransparentRegion", new RuntimeException("here").fillInStackTrace());
            }
        }
        requestLayout();
    }

    private static int getRootMeasureSpec(int windowSize, int measurement, int privateFlags) {
        int rootDimension = (privateFlags & 4096) != 0 ? -1 : measurement;
        switch (rootDimension) {
            case -2:
                int measureSpec = View.MeasureSpec.makeMeasureSpec(windowSize, Integer.MIN_VALUE);
                return measureSpec;
            case -1:
                int measureSpec2 = View.MeasureSpec.makeMeasureSpec(windowSize, 1073741824);
                return measureSpec2;
            default:
                int measureSpec3 = View.MeasureSpec.makeMeasureSpec(rootDimension, 1073741824);
                return measureSpec3;
        }
    }

    @Override // android.view.ThreadedRenderer.DrawCallbacks
    public void onPreDraw(RecordingCanvas canvas) {
        if (this.mCurScrollY != 0 && this.mHardwareYOffset != 0 && this.mAttachInfo.mThreadedRenderer.isOpaque()) {
            canvas.drawColor(-16777216);
        }
        canvas.translate(-this.mHardwareXOffset, -this.mHardwareYOffset);
    }

    @Override // android.view.ThreadedRenderer.DrawCallbacks
    public void onPostDraw(RecordingCanvas canvas) {
        drawAccessibilityFocusedDrawableIfNeeded(canvas);
        if (this.mUseMTRenderer) {
            for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
                this.mWindowCallbacks.get(i).onPostDraw(canvas);
            }
        }
    }

    void outputDisplayList(View view) {
        view.mRenderNode.output();
    }

    public void profileRendering(boolean enabled) {
        if (this.mProfileRendering) {
            this.mRenderProfilingEnabled = enabled;
            if (this.mRenderProfiler != null) {
                this.mChoreographer.removeFrameCallback(this.mRenderProfiler);
            }
            if (this.mRenderProfilingEnabled) {
                if (this.mRenderProfiler == null) {
                    this.mRenderProfiler = new Choreographer.FrameCallback() { // from class: android.view.ViewRootImpl.9
                        AnonymousClass9() {
                        }

                        @Override // android.view.Choreographer.FrameCallback
                        public void doFrame(long frameTimeNanos) {
                            ViewRootImpl.this.mDirty.set(0, 0, ViewRootImpl.this.mWidth, ViewRootImpl.this.mHeight);
                            ViewRootImpl.this.scheduleTraversals();
                            if (ViewRootImpl.this.mRenderProfilingEnabled) {
                                ViewRootImpl.this.mChoreographer.postFrameCallback(ViewRootImpl.this.mRenderProfiler);
                            }
                        }
                    };
                }
                this.mChoreographer.postFrameCallback(this.mRenderProfiler);
                return;
            }
            this.mRenderProfiler = null;
        }
    }

    /* renamed from: android.view.ViewRootImpl$9 */
    class AnonymousClass9 implements Choreographer.FrameCallback {
        AnonymousClass9() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            ViewRootImpl.this.mDirty.set(0, 0, ViewRootImpl.this.mWidth, ViewRootImpl.this.mHeight);
            ViewRootImpl.this.scheduleTraversals();
            if (ViewRootImpl.this.mRenderProfilingEnabled) {
                ViewRootImpl.this.mChoreographer.postFrameCallback(ViewRootImpl.this.mRenderProfiler);
            }
        }
    }

    private void trackFPS() {
        long nowTime = System.currentTimeMillis();
        if (this.mFpsStartTime < 0) {
            this.mFpsPrevTime = nowTime;
            this.mFpsStartTime = nowTime;
            this.mFpsNumFrames = 0;
            return;
        }
        this.mFpsNumFrames++;
        String thisHash = Integer.toHexString(System.identityHashCode(this));
        long frameTime = nowTime - this.mFpsPrevTime;
        long totalTime = nowTime - this.mFpsStartTime;
        Log.v(this.mTag, "0x" + thisHash + "\tFrame time:\t" + frameTime);
        this.mFpsPrevTime = nowTime;
        if (totalTime > 1000) {
            float fps = (this.mFpsNumFrames * 1000.0f) / totalTime;
            Log.v(this.mTag, "0x" + thisHash + "\tFPS:\t" + fps);
            this.mFpsStartTime = nowTime;
            this.mFpsNumFrames = 0;
        }
    }

    private void collectFrameRateDecisionMetrics() {
        if (!Trace.isEnabled()) {
            if (this.mPreviousFrameDrawnTime > 0) {
                this.mPreviousFrameDrawnTime = -1L;
            }
        } else {
            if (this.mPreviousFrameDrawnTime < 0) {
                this.mPreviousFrameDrawnTime = this.mChoreographer.getExpectedPresentationTimeNanos();
                return;
            }
            long expectedDrawnTime = this.mChoreographer.getExpectedPresentationTimeNanos();
            long timeDiff = expectedDrawnTime - this.mPreviousFrameDrawnTime;
            if (timeDiff <= 0) {
                return;
            }
            long fps = 1000000000 / timeDiff;
            Trace.setCounter(this.mFpsTraceName, fps);
            this.mPreviousFrameDrawnTime = expectedDrawnTime;
            long percentage = (long) (this.mLargestChildPercentage * 100.0f);
            Trace.setCounter(this.mLargestViewTraceName, percentage);
            this.mLargestChildPercentage = 0.0f;
        }
    }

    /* renamed from: reportDrawFinished */
    public void lambda$createSyncIfNeeded$3(SurfaceControl.Transaction t, int seqId) {
        logAndTrace("reportDrawFinished seqId=" + seqId);
        try {
            try {
                Trace.traceBegin(8L, "finishDrawing: " + ((Object) getTitle()) + ", seqId = " + seqId);
                this.mRotationChanging = false;
                this.mWindowSession.finishDrawing(this.mWindow, t, seqId);
                if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull() && this.mboostfwkAdapter.canInitRenderThreadId()) {
                    if (isHardwareEnabled()) {
                        this.mboostfwkAdapter.frameScenarioInitRenderthread(this.mAttachInfo.mThreadedRenderer, this.mBlastBufferQueue);
                    }
                    Context ctx = this.mView == null ? null : this.mView.getContext();
                    this.mboostfwkAdapter.frameScenarioCallBySbe(3, ctx == null ? "" : ctx.getPackageName());
                }
            } catch (RemoteException e) {
                Log.e(this.mTag, "Unable to report draw finished", e);
                if (t != null) {
                    t.apply();
                }
                if (t != null) {
                }
            }
            if (t != null) {
                t.clear();
            }
            Trace.traceEnd(8L);
        } catch (Throwable th) {
            if (t != null) {
                t.clear();
            }
            Trace.traceEnd(8L);
            throw th;
        }
    }

    public boolean isHardwareEnabled() {
        return this.mAttachInfo.mThreadedRenderer != null && this.mAttachInfo.mThreadedRenderer.isEnabled();
    }

    public boolean isInWMSRequestedSync() {
        return this.mWmsRequestSyncGroup != null;
    }

    private void addFrameCommitCallbackIfNeeded() {
        if (!isHardwareEnabled()) {
            return;
        }
        final ArrayList<Runnable> commitCallbacks = this.mAttachInfo.mTreeObserver.captureFrameCommitCallbacks();
        boolean needFrameCommitCallback = commitCallbacks != null && commitCallbacks.size() > 0;
        if (!needFrameCommitCallback) {
            return;
        }
        if (DEBUG_DRAW) {
            Log.d(this.mTag, "Creating frameCommitCallback commitCallbacks size=" + commitCallbacks.size());
        }
        this.mAttachInfo.mThreadedRenderer.setFrameCommitCallback(new HardwareRenderer.FrameCommitCallback() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda12
            @Override // android.graphics.HardwareRenderer.FrameCommitCallback
            public final void onFrameCommit(boolean z) {
                this.f$0.lambda$addFrameCommitCallbackIfNeeded$7(commitCallbacks, z);
            }
        });
    }

    public /* synthetic */ void lambda$addFrameCommitCallbackIfNeeded$7(final ArrayList commitCallbacks, boolean didProduceBuffer) {
        if (DEBUG_DRAW) {
            Log.d(this.mTag, "Received frameCommitCallback didProduceBuffer=" + didProduceBuffer);
        }
        this.mHandler.postAtFrontOfQueue(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                ViewRootImpl.lambda$addFrameCommitCallbackIfNeeded$6(commitCallbacks);
            }
        });
    }

    static /* synthetic */ void lambda$addFrameCommitCallbackIfNeeded$6(ArrayList commitCallbacks) {
        for (int i = 0; i < commitCallbacks.size(); i++) {
            ((Runnable) commitCallbacks.get(i)).run();
        }
    }

    private void registerCallbackForPendingTransactions() {
        SurfaceControl.Transaction t = new SurfaceControl.Transaction();
        t.merge(this.mPendingTransaction);
        registerRtFrameCallback(new AnonymousClass10(t));
    }

    /* renamed from: android.view.ViewRootImpl$10 */
    class AnonymousClass10 implements HardwareRenderer.FrameDrawingCallback {
        final /* synthetic */ SurfaceControl.Transaction val$t;

        AnonymousClass10(SurfaceControl.Transaction transaction) {
            this.val$t = transaction;
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public HardwareRenderer.FrameCommitCallback onFrameDraw(int syncResult, final long frame) {
            ViewRootImpl.this.mergeWithNextTransaction(this.val$t, frame);
            if ((syncResult & 6) != 0) {
                ViewRootImpl.this.mBlastBufferQueue.applyPendingTransactions(frame);
                return null;
            }
            return new HardwareRenderer.FrameCommitCallback() { // from class: android.view.ViewRootImpl$10$$ExternalSyntheticLambda0
                @Override // android.graphics.HardwareRenderer.FrameCommitCallback
                public final void onFrameCommit(boolean z) {
                    this.f$0.lambda$onFrameDraw$0(frame, z);
                }
            };
        }

        public /* synthetic */ void lambda$onFrameDraw$0(long frame, boolean didProduceBuffer) {
            if (ViewRootImpl.this.mboostfwkAdapter != null && !ViewRootImpl.this.mboostfwkAdapter.isFrameScenarioNull()) {
                ViewRootImpl.this.mboostfwkAdapter.setRenderThreadId();
            }
            if (!didProduceBuffer) {
                ViewRootImpl.this.logAndTrace("Transaction not synced due to no frame drawn");
                ViewRootImpl.this.mBlastBufferQueue.applyPendingTransactions(frame);
            }
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public void onFrameDraw(long frame) {
        }
    }

    private boolean performDraw(final SurfaceSyncGroup surfaceSyncGroup) throws InterruptedException {
        final SurfaceControl.Transaction pendingTransaction;
        boolean debugAfterDownUp = this.mIsDebugAfterDownUp;
        boolean needCheckAndMaybeClearCache = this.mNeedCheckAndMaybeClearCache;
        this.mIsDebugAfterDownUp = false;
        this.mNeedCheckAndMaybeClearCache = false;
        boolean willSkip = this.mAttachInfo.mDisplayState == 1 && !this.mReportNextDraw;
        if (getDisplayId() == 0 && needCheckAndMaybeClearCache && willSkip) {
            int oldStateFromDisplay = this.mDisplay.getState();
            this.mDisplayListener.onDisplayChanged(getDisplayId());
            VLog.e(TAG, "Display is OFF will skip draw, to get the latest status. stateFromDisplay:" + oldStateFromDisplay + "after reset state:" + this.mAttachInfo.mDisplayState);
        }
        this.mLastPerformDrawSkippedReason = null;
        if (this.mAttachInfo.mDisplayState == 1 && !this.mReportNextDraw) {
            this.mLastPerformDrawSkippedReason = "screen_off";
            if (!this.mLastDrawScreenOff) {
                logAndTrace("Not drawing due to screen off");
            }
            this.mLastDrawScreenOff = true;
            if (getDisplayId() == 0 && debugAfterDownUp) {
                VLog.e(TAG, "skip performDraw because of DisplayState is OFF");
                if (!HAD_TRIGGER_DUMP) {
                    HAD_TRIGGER_DUMP = true;
                    try {
                        this.mWindowSession.checkDisplayStateIsError(this.mWindow);
                    } catch (RemoteException ex) {
                        VLog.d(TAG, "checkDisplayStateIsError fail:" + ex);
                    }
                }
            }
            return false;
        }
        if (this.mView == null) {
            this.mLastPerformDrawSkippedReason = "no_root_view";
            return false;
        }
        if (this.mLastDrawScreenOff) {
            logAndTrace("Resumed drawing after screen turned on");
            this.mLastDrawScreenOff = false;
        }
        boolean fullRedrawNeeded = this.mFullRedrawNeeded || surfaceSyncGroup != null;
        this.mFullRedrawNeeded = false;
        this.mIsDrawing = true;
        Trace.traceBegin(8L, "draw-" + this.mTag);
        addFrameCommitCallbackIfNeeded();
        if (WindowAnimBoostManager.TRANSITION_STARTING_SURFACE_ENABLE && this.mReportMainColor && this.mAttachInfo != null && this.mAttachInfo.mThreadedRenderer != null && (this.mContext instanceof DecorContext)) {
            Trace.traceBegin(8L, "setMainColorResolvedCallback");
            this.mReportMainColor = false;
            this.mAttachInfo.mThreadedRenderer.setMainColorResolvedCallback(new HardwareRenderer.MainColorResolvedCallback() { // from class: android.view.ViewRootImpl.11
                AnonymousClass11() {
                }

                /* renamed from: android.view.ViewRootImpl$11$1 */
                class AnonymousClass1 implements Runnable {
                    final /* synthetic */ int val$mainColor;

                    AnonymousClass1(int i) {
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewRootImpl.this.mWindowSession.reportMainColor(ViewRootImpl.this.mWindow, i);
                        } catch (RemoteException e) {
                            Log.e(ViewRootImpl.this.mTag, "Unable to reportMainColor", e);
                        }
                    }
                }

                @Override // android.graphics.HardwareRenderer.MainColorResolvedCallback
                public void onMainColorResolved(int mainColor) {
                    ViewRootImpl.this.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl.11.1
                        final /* synthetic */ int val$mainColor;

                        AnonymousClass1(int mainColor2) {
                            i = mainColor2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewRootImpl.this.mWindowSession.reportMainColor(ViewRootImpl.this.mWindow, i);
                            } catch (RemoteException e) {
                                Log.e(ViewRootImpl.this.mTag, "Unable to reportMainColor", e);
                            }
                        }
                    });
                }
            });
            Trace.traceEnd(8L);
        }
        if (this.mRefreshOnChinBarIfFirstDraw) {
            this.mRefreshOnChinBarIfFirstDraw = false;
            refreshOnChinEffectWhenFirstDraw();
        }
        try {
            boolean usingAsyncReport = draw(fullRedrawNeeded, surfaceSyncGroup, this.mSyncBuffer);
            if (this.mAttachInfo.mThreadedRenderer != null && !usingAsyncReport) {
                this.mAttachInfo.mThreadedRenderer.setFrameCallback(null);
            }
            this.mIsDrawing = false;
            Trace.traceEnd(8L);
            if (this.mVivoViewRootImpl != null) {
                this.mVivoViewRootImpl.markDrawFinished();
            }
            if (this.mAttachInfo.mPendingAnimatingRenderNodes != null) {
                int count = this.mAttachInfo.mPendingAnimatingRenderNodes.size();
                for (int i = 0; i < count; i++) {
                    this.mAttachInfo.mPendingAnimatingRenderNodes.get(i).endAllAnimators();
                }
                this.mAttachInfo.mPendingAnimatingRenderNodes.clear();
            }
            if (!usingAsyncReport && this.mHasPendingTransactions) {
                pendingTransaction = new SurfaceControl.Transaction();
                pendingTransaction.merge(this.mPendingTransaction);
            } else {
                pendingTransaction = null;
            }
            if (this.mReportNextDraw) {
                if (this.mWindowDrawCountDown != null) {
                    try {
                        this.mWindowDrawCountDown.await();
                    } catch (InterruptedException e) {
                        Log.e(this.mTag, "Window redraw count down interrupted!");
                    }
                    this.mWindowDrawCountDown = null;
                }
                if (this.mAttachInfo.mThreadedRenderer != null) {
                    this.mAttachInfo.mThreadedRenderer.setStopped(this.mStopped);
                }
                if (LOCAL_LOGV) {
                    Log.v(this.mTag, "FINISHED DRAWING: " + ((Object) this.mWindowAttributes.getTitle()));
                }
                if (this.mSurfaceHolder != null && this.mSurface.isValid()) {
                    usingAsyncReport = true;
                    SurfaceCallbackHelper sch = new SurfaceCallbackHelper(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$performDraw$8(surfaceSyncGroup, pendingTransaction);
                        }
                    });
                    SurfaceHolder.Callback[] callbacks = this.mSurfaceHolder.getCallbacks();
                    sch.dispatchSurfaceRedrawNeededAsync(this.mSurfaceHolder, callbacks);
                } else if (!usingAsyncReport && this.mAttachInfo.mThreadedRenderer != null) {
                    this.mAttachInfo.mThreadedRenderer.fence();
                }
            }
            if (!usingAsyncReport) {
                handleSyncRequestWhenNoAsyncDraw(surfaceSyncGroup, pendingTransaction != null, pendingTransaction, "no async report");
            }
            if (this.mPerformContentCapture) {
                performContentCaptureInitialReport();
            }
            return true;
        } catch (Throwable th) {
            this.mIsDrawing = false;
            Trace.traceEnd(8L);
            throw th;
        }
    }

    /* renamed from: android.view.ViewRootImpl$11 */
    class AnonymousClass11 implements HardwareRenderer.MainColorResolvedCallback {
        AnonymousClass11() {
        }

        /* renamed from: android.view.ViewRootImpl$11$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ int val$mainColor;

            AnonymousClass1(int mainColor2) {
                i = mainColor2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ViewRootImpl.this.mWindowSession.reportMainColor(ViewRootImpl.this.mWindow, i);
                } catch (RemoteException e) {
                    Log.e(ViewRootImpl.this.mTag, "Unable to reportMainColor", e);
                }
            }
        }

        @Override // android.graphics.HardwareRenderer.MainColorResolvedCallback
        public void onMainColorResolved(int mainColor2) {
            ViewRootImpl.this.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl.11.1
                final /* synthetic */ int val$mainColor;

                AnonymousClass1(int mainColor22) {
                    i = mainColor22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewRootImpl.this.mWindowSession.reportMainColor(ViewRootImpl.this.mWindow, i);
                    } catch (RemoteException e) {
                        Log.e(ViewRootImpl.this.mTag, "Unable to reportMainColor", e);
                    }
                }
            });
        }
    }

    public /* synthetic */ void lambda$performDraw$8(SurfaceSyncGroup surfaceSyncGroup, SurfaceControl.Transaction pendingTransaction) {
        handleSyncRequestWhenNoAsyncDraw(surfaceSyncGroup, pendingTransaction != null, pendingTransaction, "SurfaceHolder");
    }

    private void handleSyncRequestWhenNoAsyncDraw(SurfaceSyncGroup surfaceSyncGroup, boolean hasPendingTransaction, SurfaceControl.Transaction pendingTransaction, String logReason) {
        if (surfaceSyncGroup != null) {
            if (hasPendingTransaction && pendingTransaction != null) {
                surfaceSyncGroup.addTransaction(pendingTransaction);
            }
            surfaceSyncGroup.markSyncReady();
            return;
        }
        if (hasPendingTransaction && pendingTransaction != null) {
            Trace.instant(8L, "Transaction not synced due to " + logReason + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + this.mTag);
            if (DEBUG_BLAST) {
                Log.d(this.mTag, "Pending transaction will not be applied in sync with a draw due to " + logReason);
            }
            pendingTransaction.apply();
        }
    }

    private boolean isContentCaptureEnabled() {
        switch (this.mContentCaptureEnabled) {
            case 0:
                boolean reallyEnabled = isContentCaptureReallyEnabled();
                this.mContentCaptureEnabled = reallyEnabled ? 1 : 2;
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                Log.w(TAG, "isContentCaptureEnabled(): invalid state " + this.mContentCaptureEnabled);
                break;
        }
        return false;
    }

    private boolean isContentCaptureReallyEnabled() {
        ContentCaptureManager ccm;
        return (this.mContext.getContentCaptureOptions() == null || (ccm = this.mAttachInfo.getContentCaptureManager(this.mContext)) == null || !ccm.isContentCaptureEnabled()) ? false : true;
    }

    private void performContentCaptureInitialReport() {
        this.mPerformContentCapture = false;
        View rootView = this.mView;
        if (DEBUG_CONTENT_CAPTURE) {
            Log.v(this.mTag, "performContentCaptureInitialReport() on " + rootView);
        }
        boolean traceDispatchCapture = false;
        try {
            if (isContentCaptureEnabled()) {
                traceDispatchCapture = Trace.isTagEnabled(8L);
                if (traceDispatchCapture) {
                    Trace.traceBegin(8L, "dispatchContentCapture() for " + getClass().getSimpleName());
                }
                if (this.mAttachInfo.mContentCaptureManager != null) {
                    ContentCaptureSession session = this.mAttachInfo.mContentCaptureManager.getMainContentCaptureSession();
                    session.notifyWindowBoundsChanged(session.getId(), getConfiguration().windowConfiguration.getBounds());
                }
                rootView.dispatchInitialProvideContentCaptureStructure();
                if (traceDispatchCapture) {
                    Trace.traceEnd(8L);
                    return;
                }
                return;
            }
        } finally {
            if (traceDispatchCapture) {
                Trace.traceEnd(8L);
            }
        }
    }

    private void handleContentCaptureFlush() {
        if (DEBUG_CONTENT_CAPTURE) {
            Log.v(this.mTag, "handleContentCaptureFlush()");
        }
        try {
            if (!isContentCaptureEnabled()) {
                if (traceFlushContentCapture) {
                    return;
                } else {
                    return;
                }
            }
            boolean traceFlushContentCapture = Trace.isTagEnabled(8L);
            if (traceFlushContentCapture) {
                Trace.traceBegin(8L, "flushContentCapture for " + getClass().getSimpleName());
            }
            ContentCaptureManager ccm = this.mAttachInfo.mContentCaptureManager;
            if (ccm == null) {
                Log.w(TAG, "No ContentCapture on AttachInfo");
                if (traceFlushContentCapture) {
                    Trace.traceEnd(8L);
                    return;
                }
                return;
            }
            ccm.flush(2);
            if (traceFlushContentCapture) {
                Trace.traceEnd(8L);
            }
        } finally {
            if (0 != 0) {
                Trace.traceEnd(8L);
            }
        }
    }

    private boolean draw(boolean fullRedrawNeeded, SurfaceSyncGroup activeSyncGroup, boolean syncBuffer) {
        int curScrollY;
        boolean fullRedrawNeeded2;
        int xOffset;
        Surface surface = this.mSurface;
        if (!surface.isValid()) {
            return false;
        }
        if (DEBUG_FPS) {
            trackFPS();
        }
        if (sToolkitMetricsForFrameRateDecisionFlagValue) {
            collectFrameRateDecisionMetrics();
        }
        if (!sFirstDrawComplete) {
            synchronized (sFirstDrawHandlers) {
                sFirstDrawComplete = true;
                int count = sFirstDrawHandlers.size();
                for (int i = 0; i < count; i++) {
                    this.mHandler.post(sFirstDrawHandlers.get(i));
                }
            }
        }
        scrollToRectOrFocus(null, false);
        if (this.mAttachInfo.mViewScrollChanged) {
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenarioCallBySbe(1, 0, this.mContext);
            }
            this.mAttachInfo.mViewScrollChanged = false;
            this.mAttachInfo.mTreeObserver.dispatchOnScrollChanged();
        }
        boolean animating = this.mScroller != null && this.mScroller.computeScrollOffset();
        if (animating) {
            curScrollY = this.mScroller.getCurrY();
        } else {
            int curScrollY2 = this.mScrollY;
            curScrollY = curScrollY2;
        }
        if (this.mCurScrollY == curScrollY) {
            fullRedrawNeeded2 = fullRedrawNeeded;
        } else {
            this.mCurScrollY = curScrollY;
            if (this.mView instanceof RootViewSurfaceTaker) {
                ((RootViewSurfaceTaker) this.mView).onRootViewScrollYChanged(this.mCurScrollY);
            }
            fullRedrawNeeded2 = true;
        }
        float appScale = this.mAttachInfo.mApplicationScale;
        boolean scalingRequired = this.mAttachInfo.mScalingRequired;
        Rect dirty = this.mDirty;
        if (this.mSurfaceHolder != null) {
            dirty.setEmpty();
            if (animating && this.mScroller != null) {
                this.mScroller.abortAnimation();
            }
            return false;
        }
        if (fullRedrawNeeded2) {
            dirty.set(0, 0, (int) ((this.mWidth * appScale) + 0.5f), (int) ((this.mHeight * appScale) + 0.5f));
        }
        this.mNoteInfo.mDrawCnt++;
        if (DEBUG_ORIENTATION || DEBUG_DRAW) {
            Log.v(this.mTag, "Draw " + this.mView + "/" + ((Object) this.mWindowAttributes.getTitle()) + ": dirty={" + dirty.left + "," + dirty.top + "," + dirty.right + "," + dirty.bottom + "} surface=" + surface + " surface.isValid()=" + surface.isValid() + ", appScale:" + appScale + ", width=" + this.mWidth + ", height=" + this.mHeight);
        }
        this.mAttachInfo.mTreeObserver.dispatchOnDraw();
        int xOffset2 = -this.mCanvasOffsetX;
        int yOffset = (-this.mCanvasOffsetY) + curScrollY;
        WindowManager.LayoutParams params = this.mWindowAttributes;
        Rect surfaceInsets = params != null ? params.surfaceInsets : null;
        if (surfaceInsets == null) {
            xOffset = xOffset2;
        } else {
            int xOffset3 = xOffset2 - surfaceInsets.left;
            yOffset -= surfaceInsets.top;
            dirty.offset(surfaceInsets.left, surfaceInsets.top);
            xOffset = xOffset3;
        }
        onPostDraw(dirty, fullRedrawNeeded2);
        boolean accessibilityFocusDirty = isAccessibilityFocusDirty();
        if (accessibilityFocusDirty) {
            Rect bounds = this.mAttachInfo.mTmpInvalRect;
            if (getAccessibilityFocusedRect(bounds)) {
                requestLayout();
            }
        }
        this.mAttachInfo.mDrawingTime = this.mChoreographer.getFrameTimeNanos() / 1000000;
        boolean useAsyncReport = false;
        if (!dirty.isEmpty() || this.mIsAnimating || accessibilityFocusDirty) {
            if (isHardwareEnabled()) {
                boolean invalidateRoot = accessibilityFocusDirty || this.mInvalidateRootRequested;
                this.mInvalidateRootRequested = false;
                this.mIsAnimating = false;
                if (this.mHardwareYOffset != yOffset || this.mHardwareXOffset != xOffset) {
                    this.mHardwareYOffset = yOffset;
                    this.mHardwareXOffset = xOffset;
                    invalidateRoot = true;
                }
                if (invalidateRoot) {
                    this.mAttachInfo.mThreadedRenderer.invalidateRoot();
                }
                dirty.setEmpty();
                boolean updated = updateContentDrawBounds();
                if (this.mReportNextDraw) {
                    this.mAttachInfo.mThreadedRenderer.setStopped(false);
                }
                if (updated) {
                    requestDrawWindow();
                }
                useAsyncReport = true;
                if (this.mHdrRenderState.updateForFrame(this.mAttachInfo.mDrawingTime)) {
                    float renderRatio = this.mHdrRenderState.getRenderHdrSdrRatio();
                    applyTransactionOnDraw(this.mTransaction.setExtendedRangeBrightness(getSurfaceControl(), renderRatio, this.mHdrRenderState.getDesiredHdrSdrRatio()));
                    this.mAttachInfo.mThreadedRenderer.setTargetHdrSdrRatio(renderRatio);
                }
                if (activeSyncGroup != null) {
                    registerCallbacksForSync(syncBuffer, activeSyncGroup);
                    if (syncBuffer) {
                        this.mAttachInfo.mThreadedRenderer.forceDrawNextFrame();
                    }
                } else if (this.mHasPendingTransactions) {
                    registerCallbackForPendingTransactions();
                }
                long timeNs = SystemClock.uptimeNanos();
                this.mAttachInfo.mThreadedRenderer.draw(this.mView, this.mAttachInfo, this);
                if (this.mAppStartInfoTimestampsFlagValue && this.mRenderThreadDrawStartTimeNs == -1) {
                    this.mRenderThreadDrawStartTimeNs = timeNs;
                }
                if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull()) {
                    this.mboostfwkAdapter.frameScenarioCallBySbe(6, 0);
                }
            } else {
                int yOffset2 = yOffset;
                if (this.mAttachInfo.mThreadedRenderer == null || this.mAttachInfo.mThreadedRenderer.isEnabled() || !this.mAttachInfo.mThreadedRenderer.isRequested() || !this.mSurface.isValid()) {
                    if (!drawSoftware(surface, this.mAttachInfo, xOffset, yOffset2, scalingRequired, dirty, surfaceInsets)) {
                        return false;
                    }
                } else {
                    try {
                        this.mAttachInfo.mThreadedRenderer.initializeIfNeeded(this.mWidth, this.mHeight, this.mAttachInfo, this.mSurface, surfaceInsets);
                        this.mFullRedrawNeeded = true;
                        scheduleTraversals();
                        return false;
                    } catch (Surface.OutOfResourcesException e) {
                        handleOutOfResourcesException(e);
                        return false;
                    }
                }
            }
        }
        if (animating) {
            this.mFullRedrawNeeded = true;
            scheduleTraversals();
        }
        return useAsyncReport;
    }

    private boolean drawSoftware(Surface surface, View.AttachInfo attachInfo, int xoff, int yoff, boolean scalingRequired, Rect dirty, Rect surfaceInsets) {
        onRenderDrawBegin(attachInfo.mViewRootImpl, -999999L);
        try {
            Canvas canvas = this.mSurface.lockCanvas(dirty);
            canvas.setDensity(this.mDensity);
            try {
                try {
                    if (DEBUG_ORIENTATION || DEBUG_DRAW) {
                        Log.v(this.mTag, "Surface " + surface + " drawing to bitmap w=" + canvas.getWidth() + ", h=" + canvas.getHeight() + ", dirty: " + dirty + ", xOff=" + xoff + ", yOff=" + yoff);
                    }
                    if (!canvas.isOpaque() || yoff != 0 || xoff != 0) {
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    }
                    dirty.setEmpty();
                    this.mIsAnimating = false;
                    this.mView.mPrivateFlags |= 32;
                    if (DEBUG_DRAW) {
                        Context cxt = this.mView.getContext();
                        Log.i(this.mTag, "Drawing: package:" + cxt.getPackageName() + ", metrics=" + cxt.getResources().getDisplayMetrics() + ", compatibilityInfo=" + cxt.getResources().getCompatibilityInfo());
                    }
                    canvas.translate(-xoff, -yoff);
                    if (this.mTranslator != null) {
                        this.mTranslator.translateCanvas(canvas);
                    }
                    canvas.setScreenDensity(scalingRequired ? this.mNoncompatDensity : 0);
                    this.mView.draw(canvas);
                    drawAccessibilityFocusedDrawableIfNeeded(canvas);
                    return true;
                } finally {
                    surface.unlockCanvasAndPost(canvas);
                    if (LOCAL_LOGV) {
                        Log.v(this.mTag, "Surface " + surface + " unlockCanvasAndPost");
                    }
                }
            } catch (IllegalArgumentException e) {
                Log.e(this.mTag, "Could not unlock surface", e);
                this.mLayoutRequested = true;
                return false;
            }
        } catch (Surface.OutOfResourcesException e2) {
            handleOutOfResourcesException(e2);
            return false;
        } catch (IllegalArgumentException e3) {
            Log.e(this.mTag, "Could not lock surface", e3);
            this.mLayoutRequested = true;
            return false;
        }
    }

    private void drawAccessibilityFocusedDrawableIfNeeded(Canvas canvas) {
        Rect bounds = this.mAttachInfo.mTmpInvalRect;
        boolean z = false;
        if (getAccessibilityFocusedRect(bounds)) {
            if (this.mContext.getResources().getConfiguration().isScreenRound() && this.mContext.getPackageManager().hasSystemFeature(PackageManager.FEATURE_WATCH)) {
                z = true;
            }
            boolean isRoundWatch = z;
            Drawable drawable = getAccessibilityFocusedDrawable();
            if (drawable != null) {
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                if (this.mDisplay != null && isRoundWatch) {
                    drawAccessibilityFocusedBorderOnRoundDisplay(canvas, bounds, getRoundDisplayRadius(), getRoundDisplayAccessibilityHighlightPaint());
                    return;
                }
                return;
            }
            return;
        }
        if (this.mAttachInfo.mAccessibilityFocusDrawable != null) {
            this.mAttachInfo.mAccessibilityFocusDrawable.setBounds(0, 0, 0, 0);
        }
    }

    private int getRoundDisplayRadius() {
        Point displaySize = new Point();
        this.mDisplay.getRealSize(displaySize);
        return displaySize.x / 2;
    }

    private Paint getRoundDisplayAccessibilityHighlightPaint() {
        if (this.mRoundDisplayAccessibilityHighlightPaint == null) {
            this.mRoundDisplayAccessibilityHighlightPaint = new Paint();
            this.mRoundDisplayAccessibilityHighlightPaint.setStyle(Paint.Style.STROKE);
            this.mRoundDisplayAccessibilityHighlightPaint.setAntiAlias(true);
        }
        this.mRoundDisplayAccessibilityHighlightPaint.setStrokeWidth(this.mAccessibilityManager.getAccessibilityFocusStrokeWidth());
        this.mRoundDisplayAccessibilityHighlightPaint.setColor(this.mAccessibilityManager.getAccessibilityFocusColor());
        return this.mRoundDisplayAccessibilityHighlightPaint;
    }

    private void drawAccessibilityFocusedBorderOnRoundDisplay(Canvas canvas, Rect bounds, int roundDisplayRadius, Paint accessibilityFocusHighlightPaint) {
        int saveCount = canvas.save();
        canvas.clipRect(bounds);
        canvas.drawCircle(roundDisplayRadius, roundDisplayRadius, roundDisplayRadius - (this.mAccessibilityManager.getAccessibilityFocusStrokeWidth() / 2.0f), accessibilityFocusHighlightPaint);
        canvas.restoreToCount(saveCount);
    }

    private boolean getAccessibilityFocusedRect(Rect bounds) {
        View host;
        if (this.mView == null) {
            Slog.w(TAG, "calling getAccessibilityFocusedRect() while the mView is null");
            return false;
        }
        if (!this.mAccessibilityManager.isEnabled() || !this.mAccessibilityManager.isTouchExplorationEnabled() || (host = this.mAccessibilityFocusedHost) == null || host.mAttachInfo == null) {
            return false;
        }
        AccessibilityNodeProvider provider = host.getAccessibilityNodeProvider();
        if (provider == null) {
            host.getBoundsOnScreen(bounds, true);
        } else {
            if (this.mAccessibilityFocusedVirtualView == null) {
                return false;
            }
            this.mAccessibilityFocusedVirtualView.getBoundsInScreen(bounds);
        }
        View.AttachInfo attachInfo = this.mAttachInfo;
        bounds.offset(0, attachInfo.mViewRootImpl.mScrollY);
        bounds.offset(-attachInfo.mWindowLeft, -attachInfo.mWindowTop);
        if (!bounds.intersect(0, 0, attachInfo.mViewRootImpl.mWidth, attachInfo.mViewRootImpl.mHeight)) {
            bounds.setEmpty();
        }
        return !bounds.isEmpty();
    }

    private Drawable getAccessibilityFocusedDrawable() {
        Drawable carFocusDrawable = VivoCastUtils.getCarAccessibilityFocusDrawable(this.mView.mContext, getDisplayId());
        if (carFocusDrawable != null) {
            this.mAttachInfo.mAccessibilityFocusDrawable = carFocusDrawable;
        } else {
            int carMainDisplayId = VivoCastUtils.getCarMainDisplayId();
            if (carMainDisplayId != -1 && carMainDisplayId != getDisplayId()) {
                return null;
            }
            if (this.mAttachInfo.mAccessibilityFocusDrawable == null) {
                TypedValue value = new TypedValue();
                boolean resolved = this.mView.mContext.getTheme().resolveAttribute(R.attr.accessibilityFocusedDrawable, value, true);
                if (resolved) {
                    this.mAttachInfo.mAccessibilityFocusDrawable = this.mView.mContext.getDrawable(value.resourceId);
                }
            }
            if (this.mAttachInfo.mAccessibilityFocusDrawable instanceof GradientDrawable) {
                GradientDrawable drawable = (GradientDrawable) this.mAttachInfo.mAccessibilityFocusDrawable;
                drawable.setStroke(this.mAccessibilityManager.getAccessibilityFocusStrokeWidth(), this.mAccessibilityManager.getAccessibilityFocusColor());
            }
        }
        return this.mAttachInfo.mAccessibilityFocusDrawable;
    }

    void updateSystemGestureExclusionRectsForView(View view) {
        this.mGestureExclusionTracker.updateRectsForView(view);
        this.mHandler.sendEmptyMessage(30);
    }

    void systemGestureExclusionChanged() {
        List<Rect> rectsForWindowManager = this.mGestureExclusionTracker.computeChangedRects();
        if (rectsForWindowManager != null && this.mView != null) {
            try {
                this.mWindowSession.reportSystemGestureExclusionChanged(this.mWindow, rectsForWindowManager);
                this.mAttachInfo.mTreeObserver.dispatchOnSystemGestureExclusionRectsChanged(rectsForWindowManager);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void updateDecorViewGestureInterception(boolean z) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(38, z ? 1 : 0, 0));
    }

    void decorViewInterceptionChanged(boolean intercepted) {
        if (this.mView != null) {
            try {
                this.mWindowSession.reportDecorViewGestureInterceptionChanged(this.mWindow, intercepted);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void setRootSystemGestureExclusionRects(List<Rect> rects) {
        this.mGestureExclusionTracker.setRootRects(rects);
        this.mHandler.sendEmptyMessage(30);
    }

    public List<Rect> getRootSystemGestureExclusionRects() {
        return this.mGestureExclusionTracker.getRootRects();
    }

    void updateKeepClearRectsForView(View view) {
        this.mKeepClearRectsTracker.updateRectsForView(view);
        this.mUnrestrictedKeepClearRectsTracker.updateRectsForView(view);
        this.mHandler.sendEmptyMessage(35);
    }

    private void updateKeepClearForAccessibilityFocusRect() {
        if (this.mViewConfiguration.isPreferKeepClearForFocusEnabled()) {
            if (this.mKeepClearAccessibilityFocusRect == null) {
                this.mKeepClearAccessibilityFocusRect = new Rect();
            }
            boolean hasAccessibilityFocus = getAccessibilityFocusedRect(this.mKeepClearAccessibilityFocusRect);
            if (!hasAccessibilityFocus) {
                this.mKeepClearAccessibilityFocusRect.setEmpty();
            }
            this.mHandler.obtainMessage(35, 1, 0).sendToTarget();
        }
    }

    void keepClearRectsChanged(boolean accessibilityFocusRectChanged) {
        boolean restrictedKeepClearRectsChanged = this.mKeepClearRectsTracker.computeChanges();
        boolean unrestrictedKeepClearRectsChanged = this.mUnrestrictedKeepClearRectsTracker.computeChanges();
        if ((restrictedKeepClearRectsChanged || unrestrictedKeepClearRectsChanged || accessibilityFocusRectChanged) && this.mView != null) {
            this.mHasPendingKeepClearAreaChange = true;
            if (!this.mHandler.hasMessages(36)) {
                this.mHandler.sendEmptyMessageDelayed(36, 100L);
                reportKeepClearAreasChanged();
            }
        }
    }

    void reportKeepClearAreasChanged() {
        if (!this.mHasPendingKeepClearAreaChange || this.mView == null) {
            return;
        }
        this.mHasPendingKeepClearAreaChange = false;
        List<Rect> restrictedKeepClearRects = this.mKeepClearRectsTracker.getLastComputedRects();
        List<Rect> unrestrictedKeepClearRects = this.mUnrestrictedKeepClearRectsTracker.getLastComputedRects();
        if (this.mKeepClearAccessibilityFocusRect != null && !this.mKeepClearAccessibilityFocusRect.isEmpty()) {
            restrictedKeepClearRects = new ArrayList(restrictedKeepClearRects);
            restrictedKeepClearRects.add(this.mKeepClearAccessibilityFocusRect);
        }
        try {
            this.mWindowSession.reportKeepClearAreasChanged(this.mWindow, restrictedKeepClearRects, unrestrictedKeepClearRects);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void requestInvalidateRootRenderNode() {
        this.mInvalidateRootRequested = true;
    }

    boolean scrollToRectOrFocus(Rect rectangle, boolean immediate) {
        int scrollY;
        Rect ci = this.mAttachInfo.mContentInsets;
        Rect vi = this.mAttachInfo.mVisibleInsets;
        int scrollY2 = 0;
        boolean handled = false;
        if (vi.left > ci.left || vi.top > ci.top || vi.right > ci.right || vi.bottom > ci.bottom) {
            scrollY2 = this.mScrollY;
            View focus = this.mView.findFocus();
            if (focus == null) {
                return false;
            }
            View lastScrolledFocus = this.mLastScrolledFocus != null ? this.mLastScrolledFocus.get() : null;
            if (focus != lastScrolledFocus) {
                rectangle = null;
            }
            if (DEBUG_INPUT_RESIZE) {
                Log.v(this.mTag, "Eval scroll: focus=" + focus + " rectangle=" + rectangle + " ci=" + ci + " vi=" + vi);
            }
            if (focus == lastScrolledFocus && !this.mScrollMayChange && rectangle == null) {
                if (DEBUG_INPUT_RESIZE) {
                    Log.v(this.mTag, "Keeping scroll y=" + this.mScrollY + " vi=" + vi.toShortString());
                }
            } else {
                this.mLastScrolledFocus = new WeakReference<>(focus);
                this.mScrollMayChange = false;
                if (DEBUG_INPUT_RESIZE) {
                    Log.v(this.mTag, "Need to scroll?");
                }
                if (focus.getGlobalVisibleRect(this.mVisRect, null)) {
                    if (DEBUG_INPUT_RESIZE) {
                        Log.v(this.mTag, "Root w=" + this.mView.getWidth() + " h=" + this.mView.getHeight() + " ci=" + ci.toShortString() + " vi=" + vi.toShortString());
                    }
                    if (rectangle == null) {
                        focus.getFocusedRect(this.mTempRect);
                        if (DEBUG_INPUT_RESIZE) {
                            Log.v(this.mTag, "Focus " + focus + ": focusRect=" + this.mTempRect.toShortString());
                        }
                        if (this.mView instanceof ViewGroup) {
                            ((ViewGroup) this.mView).offsetDescendantRectToMyCoords(focus, this.mTempRect);
                        }
                        if (DEBUG_INPUT_RESIZE) {
                            Log.v(this.mTag, "Focus in window: focusRect=" + this.mTempRect.toShortString() + " visRect=" + this.mVisRect.toShortString());
                        }
                    } else {
                        this.mTempRect.set(rectangle);
                        if (DEBUG_INPUT_RESIZE) {
                            Log.v(this.mTag, "Request scroll to rect: " + this.mTempRect.toShortString() + " visRect=" + this.mVisRect.toShortString());
                        }
                    }
                    if (this.mTempRect.intersect(this.mVisRect)) {
                        if (DEBUG_INPUT_RESIZE) {
                            Log.v(this.mTag, "Focus window visible rect: " + this.mTempRect.toShortString());
                        }
                        if (this.mTempRect.height() > (this.mView.getHeight() - vi.top) - vi.bottom) {
                            if (DEBUG_INPUT_RESIZE) {
                                Log.v(this.mTag, "Too tall; leaving scrollY=" + scrollY2);
                            }
                        } else {
                            if (this.mTempRect.top < vi.top) {
                                scrollY = this.mTempRect.top - vi.top;
                                if (DEBUG_INPUT_RESIZE) {
                                    Log.v(this.mTag, "Top covered; scrollY=" + scrollY);
                                }
                            } else if (this.mTempRect.bottom > this.mView.getHeight() - vi.bottom) {
                                scrollY = this.mTempRect.bottom - (this.mView.getHeight() - vi.bottom);
                                if (DEBUG_INPUT_RESIZE) {
                                    Log.v(this.mTag, "Bottom covered; scrollY=" + scrollY);
                                }
                            } else {
                                scrollY2 = 0;
                            }
                            scrollY2 = scrollY;
                        }
                        handled = true;
                    }
                }
            }
        }
        if (scrollY2 != this.mScrollY) {
            if (DEBUG_INPUT_RESIZE) {
                Log.v(this.mTag, "Pan scroll changed: old=" + this.mScrollY + " , new=" + scrollY2);
            }
            if (!immediate) {
                if (this.mScroller == null) {
                    this.mScroller = new Scroller(this.mView.getContext());
                }
                this.mScroller.startScroll(0, this.mScrollY, 0, scrollY2 - this.mScrollY);
            } else if (this.mScroller != null) {
                this.mScroller.abortAnimation();
            }
            this.mScrollY = scrollY2;
        }
        return handled;
    }

    public void setScrollY(int scrollY) {
        if (this.mScroller != null) {
            this.mScroller.abortAnimation();
        }
        this.mScrollY = scrollY;
    }

    public int getScrollY() {
        return this.mScrollY;
    }

    public View getAccessibilityFocusedHost() {
        return this.mAccessibilityFocusedHost;
    }

    public AccessibilityNodeInfo getAccessibilityFocusedVirtualView() {
        return this.mAccessibilityFocusedVirtualView;
    }

    void setAccessibilityFocus(View view, AccessibilityNodeInfo node) {
        if (this.mAccessibilityFocusedVirtualView != null) {
            AccessibilityNodeInfo focusNode = this.mAccessibilityFocusedVirtualView;
            View focusHost = this.mAccessibilityFocusedHost;
            this.mAccessibilityFocusedHost = null;
            this.mAccessibilityFocusedVirtualView = null;
            focusHost.clearAccessibilityFocusNoCallbacks(64);
            AccessibilityNodeProvider provider = focusHost.getAccessibilityNodeProvider();
            if (provider != null) {
                focusNode.getBoundsInParent(this.mTempRect);
                focusHost.lambda$onDrawScrollBars$7(this.mTempRect);
                int virtualNodeId = AccessibilityNodeInfo.getVirtualDescendantId(focusNode.getSourceNodeId());
                provider.performAction(virtualNodeId, 128, null);
            }
            focusNode.recycle();
        }
        if (this.mAccessibilityFocusedHost != null && this.mAccessibilityFocusedHost != view) {
            this.mAccessibilityFocusedHost.clearAccessibilityFocusNoCallbacks(64);
        }
        this.mAccessibilityFocusedHost = view;
        this.mAccessibilityFocusedVirtualView = node;
        updateKeepClearForAccessibilityFocusRect();
        requestInvalidateRootRenderNode();
        if (isAccessibilityFocusDirty()) {
            scheduleTraversals();
        }
    }

    boolean hasPointerCapture() {
        return this.mPointerCapture;
    }

    void requestPointerCapture(boolean enabled) {
        IBinder inputToken = getInputToken();
        if (inputToken == null) {
            Log.e(this.mTag, "No input channel to request Pointer Capture.");
        } else {
            InputManagerGlobal.getInstance().requestPointerCapture(inputToken, enabled);
        }
    }

    public void handlePointerCaptureChanged(boolean hasCapture) {
        if (this.mPointerCapture == hasCapture) {
            return;
        }
        this.mPointerCapture = hasCapture;
        if (this.mView != null) {
            this.mView.dispatchPointerCaptureChanged(hasCapture);
        }
    }

    private void updateColorModeIfNeeded(int colorMode, float desiredRatio) {
        if (this.mAttachInfo.mThreadedRenderer == null) {
            return;
        }
        int vivoColorMode = 0;
        if (this.mAbsVivoColorManager != null && this.mAbsVivoColorManager.isWideColorGamutSupport()) {
            vivoColorMode = this.mAbsVivoColorManager.getColorMode();
            if (colorMode == 0 && this.mWideColorGamutPackageList != null && !this.mWideColorGamutPackageList.isEmpty() && this.mWideColorGamutPackageList.contains(this.mBasePackageName)) {
                colorMode = 100;
            }
            if (colorMode == 100) {
                colorMode = 0;
                if (this.mSurfaceControl.isValid()) {
                    if (vivoColorMode == 0 || ((vivoColorMode == 1 && !mColorManageOffIfManagedMode) || (vivoColorMode == 2 && !mColorManageOffIfEnhanceMode))) {
                        this.mTransaction.setDataSpace(this.mSurfaceControl, 143261696).apply();
                    } else if (mColorManageOffIfEnhanceMode || mColorManageOffIfManagedMode) {
                        this.mTransaction.setDataSpace(this.mSurfaceControl, 142671872).apply();
                    }
                }
            }
        }
        boolean isHdr = colorMode == 2 || colorMode == 3;
        if (isHdr && !this.mDisplay.isHdrSdrRatioAvailable()) {
            colorMode = 1;
            isHdr = false;
        }
        if (colorMode != 4 && !getConfiguration().isScreenWideColorGamut()) {
            colorMode = 0;
        }
        if (this.mAbsVivoColorManager != null && this.mAbsVivoColorManager.isWideColorGamutSupport() && colorMode == 1 && ((vivoColorMode == 2 && mColorManageOffIfEnhanceMode) || (vivoColorMode == 1 && mColorManageOffIfManagedMode && !"com.tencent.mm".equals(this.mBasePackageName)))) {
            colorMode = 0;
            Log.i(this.mTag, "Title:" + ((Object) this.mWindowAttributes.getTitle()) + " force to srgb");
        }
        float automaticRatio = this.mAttachInfo.mThreadedRenderer.setColorMode(colorMode);
        if (desiredRatio == 0.0f || desiredRatio > automaticRatio) {
            desiredRatio = automaticRatio;
        }
        this.mHdrRenderState.setDesiredHdrSdrRatio(isHdr, desiredRatio);
    }

    @Override // android.view.ViewParent
    public void requestChildFocus(View child, View focused) {
        if (DEBUG_INPUT_RESIZE) {
            Log.v(this.mTag, "Request child focus: focus now " + focused);
        }
        checkThread();
        scheduleTraversals();
    }

    @Override // android.view.ViewParent
    public void clearChildFocus(View child) {
        if (DEBUG_INPUT_RESIZE) {
            Log.v(this.mTag, "Clearing child focus");
        }
        checkThread();
        scheduleTraversals();
    }

    @Override // android.view.ViewParent
    public ViewParent getParentForAccessibility() {
        return null;
    }

    @Override // android.view.ViewParent
    public void focusableViewAvailable(View v) {
        checkThread();
        if (this.mView != null) {
            if (!this.mView.hasFocus()) {
                if (sAlwaysAssignFocus || !this.mAttachInfo.mInTouchMode) {
                    v.requestFocus();
                    return;
                }
                return;
            }
            View focused = this.mView.findFocus();
            if (focused instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) focused;
                if (group.getDescendantFocusability() == 262144 && isViewDescendantOf(v, focused)) {
                    v.requestFocus();
                }
            }
        }
    }

    @Override // android.view.ViewParent
    public void recomputeViewAttributes(View child) {
        checkThread();
        if (this.mView == child) {
            this.mAttachInfo.mRecomputeGlobalAttributes = true;
            if (!this.mWillDrawSoon) {
                scheduleTraversals();
            }
        }
    }

    void dispatchDetachedFromWindow() {
        this.mInsetsController.onWindowFocusLost();
        this.mFirstInputStage.onDetachedFromWindow();
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onDetachedFromWindow();
        }
        if (this.mView != null && this.mView.mAttachInfo != null) {
            this.mAttachInfo.mTreeObserver.dispatchOnWindowAttachedChange(false);
            this.mView.dispatchDetachedFromWindow();
        }
        this.mAccessibilityInteractionConnectionManager.ensureNoConnection();
        this.mAccessibilityInteractionConnectionManager.ensureNoDirectConnection();
        removeSendWindowContentChangedCallback();
        if (android.view.accessibility.Flags.preventLeakingViewrootimpl() && this.mAccessibilityInteractionController != null) {
            this.mAccessibilityInteractionController.destroy();
            this.mAccessibilityInteractionController = null;
        }
        destroyHardwareRenderer();
        setAccessibilityFocus(null, null);
        this.mInsetsController.cancelExistingAnimations();
        this.mView.assignParent(null);
        this.mView = null;
        this.mAttachInfo.mRootView = null;
        destroySurface();
        if (this.mInputQueueCallback != null && this.mInputQueue != null) {
            this.mInputQueueCallback.onInputQueueDestroyed(this.mInputQueue);
            this.mInputQueue.dispose();
            this.mInputQueueCallback = null;
            this.mInputQueue = null;
        }
        try {
            this.mWindowSession.remove(this.mWindow.asBinder());
        } catch (RemoteException e) {
        }
        if (this.mInputEventReceiver != null) {
            this.mInputEventReceiver.dispose();
            this.mInputEventReceiver = null;
        }
        unregisterListeners();
        unscheduleTraversals();
    }

    public void performConfigurationChange(MergedConfiguration mergedConfiguration, boolean force, int newDisplayId, ActivityWindowInfo activityWindowInfo) {
        if (mergedConfiguration == null) {
            throw new IllegalArgumentException("No merged config provided.");
        }
        this.mIsDelayShowNavForMultiLands = false;
        if (SoftFPSUtils.isEnableAppVRR() && this.mSoftFPSManager != null) {
            this.mSoftFPSManager.onConfigurationChanged(mergedConfiguration.getMergedConfiguration());
        }
        int lastRotation = this.mLastReportedMergedConfiguration.getMergedConfiguration().windowConfiguration.getRotation();
        int newRotation = mergedConfiguration.getMergedConfiguration().windowConfiguration.getRotation();
        if (lastRotation != newRotation) {
            this.mUpdateSurfaceNeeded = true;
            if (!this.mIsInTraversal) {
                this.mForceNextWindowRelayout = true;
            }
            this.mRotationChanging = true;
        }
        updateAdaptiveUiConfig(mergedConfiguration.getMergedConfiguration());
        Configuration globalConfig = mergedConfiguration.getGlobalConfiguration();
        Configuration overrideConfig = mergedConfiguration.getOverrideConfiguration();
        if (DEBUG_CONFIGURATION) {
            Log.v(this.mTag, "Applying new config to window " + ((Object) this.mWindowAttributes.getTitle()) + ", globalConfig: " + globalConfig + ", overrideConfig: " + overrideConfig);
        }
        CompatibilityInfo ci = this.mDisplay.getDisplayAdjustments().getCompatibilityInfo();
        if (!ci.equals(CompatibilityInfo.DEFAULT_COMPATIBILITY_INFO)) {
            globalConfig = new Configuration(globalConfig);
            ci.applyToConfiguration(this.mNoncompatDensity, globalConfig);
        }
        synchronized (sConfigCallbacks) {
            for (int i = sConfigCallbacks.size() - 1; i >= 0; i--) {
                sConfigCallbacks.get(i).onConfigurationChanged(globalConfig);
            }
        }
        this.mLastReportedMergedConfiguration.setConfiguration(globalConfig, overrideConfig);
        if (this.mLastReportedActivityWindowInfo != null && activityWindowInfo != null) {
            this.mLastReportedActivityWindowInfo.set(activityWindowInfo);
        }
        this.mForceNextConfigUpdate = force;
        if (this.mActivityConfigCallback != null) {
            this.mActivityConfigCallback.onConfigurationChanged(overrideConfig, newDisplayId, activityWindowInfo);
        } else {
            updateConfiguration(newDisplayId);
        }
        this.mForceNextConfigUpdate = false;
    }

    public void updateConfiguration(int newDisplayId) {
        if (this.mView == null) {
            return;
        }
        Resources localResources = this.mView.getResources();
        Configuration config = localResources.getConfiguration();
        if (newDisplayId != -1) {
            onMovedToDisplay(newDisplayId, config);
        }
        if (this.mForceNextConfigUpdate || this.mLastConfigurationFromResources.diff(config) != 0) {
            setSkipMeasureForSystemUi(this.mLastConfigurationFromResources.diff(config));
            updateInternalDisplay(this.mDisplay.getDisplayId(), localResources);
            updateLastConfigurationFromResources(config);
            int rotation = this.mDisplay.getRotation();
            boolean shouldUpdateFloatWindow = ActivityThread.currentActivityThread().isWechatFloatWindowEnabled && VivoMwUtils.IS_SUPPORT_MULTI_LANDSCAPE && VivoMwUtils.IS_FOLD_SCREEN_DEVICE && getConfiguration().windowConfiguration.inVivoMagicWindowingMode() && (rotation == 0 || rotation == 2);
            if (shouldUpdateFloatWindow && this.mVivoViewRootImpl != null) {
                this.mVivoViewRootImpl.updateFloatWindowParamsIfNeed(true, this.mContext, this.mView, this.mWindowAttributes);
            }
            this.mView.dispatchConfigurationChanged(config);
            if (shouldUpdateFloatWindow && this.mVivoViewRootImpl != null) {
                this.mVivoViewRootImpl.updateFloatWindowParamsIfNeed(false, this.mContext, this.mView, this.mWindowAttributes);
            }
            this.mForceNextWindowRelayout = true;
            requestLayout();
        }
        updateForceDarkMode();
        onConfigurationChanged();
    }

    private void updateLastConfigurationFromResources(Configuration resConfig) {
        int lastLayoutDirection = this.mLastConfigurationFromResources.getLayoutDirection();
        int currentLayoutDirection = resConfig.getLayoutDirection();
        this.mLastConfigurationFromResources.setTo(resConfig);
        if (lastLayoutDirection != currentLayoutDirection && this.mView != null && this.mViewLayoutDirectionInitial == 2) {
            this.mView.setLayoutDirection(currentLayoutDirection);
        }
    }

    public static boolean isViewDescendantOf(View child, View parent) {
        if (child == parent) {
            return true;
        }
        Object parent2 = child.getParent();
        return (parent2 instanceof ViewGroup) && isViewDescendantOf((View) parent2, parent);
    }

    private static void forceLayout(View view) {
        view.forceLayout();
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            int count = group.getChildCount();
            for (int i = 0; i < count; i++) {
                forceLayout(group.getChildAt(i));
            }
        }
    }

    final class ViewRootHandler extends Handler {
        ViewRootHandler() {
        }

        @Override // android.os.Handler
        public String getMessageName(Message message) {
            switch (message.what) {
                case 1:
                    return "MSG_INVALIDATE";
                case 2:
                    return "MSG_INVALIDATE_RECT";
                case 3:
                    return "MSG_DIE";
                case 4:
                    return "MSG_RESIZED";
                case 5:
                    return "MSG_RESIZED_REPORT";
                case 6:
                    return "MSG_WINDOW_FOCUS_CHANGED";
                case 7:
                    return "MSG_DISPATCH_INPUT_EVENT";
                case 8:
                    return "MSG_DISPATCH_APP_VISIBILITY";
                case 9:
                    return "MSG_DISPATCH_GET_NEW_SURFACE";
                case 10:
                case 20:
                case 22:
                case 26:
                case 27:
                case 33:
                case 36:
                case 37:
                case 38:
                default:
                    return super.getMessageName(message);
                case 11:
                    return "MSG_DISPATCH_KEY_FROM_IME";
                case 12:
                    return "MSG_DISPATCH_KEY_FROM_AUTOFILL";
                case 13:
                    return "MSG_CHECK_FOCUS";
                case 14:
                    return "MSG_CLOSE_SYSTEM_DIALOGS";
                case 15:
                    return "MSG_DISPATCH_DRAG_EVENT";
                case 16:
                    return "MSG_DISPATCH_DRAG_LOCATION_EVENT";
                case 17:
                    return "MSG_DISPATCH_SYSTEM_UI_VISIBILITY";
                case 18:
                    return "MSG_UPDATE_CONFIGURATION";
                case 19:
                    return "MSG_PROCESS_INPUT_EVENTS";
                case 21:
                    return "MSG_CLEAR_ACCESSIBILITY_FOCUS_HOST";
                case 23:
                    return "MSG_WINDOW_MOVED";
                case 24:
                    return "MSG_SYNTHESIZE_INPUT_EVENT";
                case 25:
                    return "MSG_DISPATCH_WINDOW_SHOWN";
                case 28:
                    return "MSG_POINTER_CAPTURE_CHANGED";
                case 29:
                    return "MSG_INSETS_CONTROL_CHANGED";
                case 30:
                    return "MSG_SYSTEM_GESTURE_EXCLUSION_CHANGED";
                case 31:
                    return "MSG_SHOW_INSETS";
                case 32:
                    return "MSG_HIDE_INSETS";
                case 34:
                    return "MSG_WINDOW_TOUCH_MODE_CHANGED";
                case 35:
                    return "MSG_KEEP_CLEAR_RECTS_CHANGED";
                case 39:
                    return "MSG_TOUCH_BOOST_TIMEOUT";
                case 40:
                    return "MSG_CHECK_INVALIDATION_IDLE";
                case 41:
                    return "MSG_REFRESH_POINTER_ICON";
                case 42:
                    return "MSG_FRAME_RATE_SETTING";
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message msg, long uptimeMillis) {
            if (msg.what == 26 && msg.obj == null) {
                throw new NullPointerException("Attempted to call MSG_REQUEST_KEYBOARD_SHORTCUTS with null receiver:");
            }
            return super.sendMessageAtTime(msg, uptimeMillis);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (Trace.isTagEnabled(8L)) {
                Trace.traceBegin(8L, getMessageName(msg));
            }
            try {
                handleMessageImpl(msg);
            } finally {
                Trace.traceEnd(8L);
            }
        }

        private void handleMessageImpl(Message msg) {
            long delta;
            switch (msg.what) {
                case 1:
                    ((View) msg.obj).lambda$onDrawScrollBars$5();
                    return;
                case 2:
                    View.AttachInfo.InvalidateInfo info = (View.AttachInfo.InvalidateInfo) msg.obj;
                    info.target.invalidate(info.left, info.top, info.right, info.bottom);
                    info.recycle();
                    return;
                case 3:
                    ViewRootImpl.this.doDie();
                    return;
                case 4:
                case 5:
                    SomeArgs args = (SomeArgs) msg.obj;
                    ClientWindowFrames frames = (ClientWindowFrames) args.arg1;
                    boolean reportDraw = msg.what == 5;
                    MergedConfiguration mergedConfiguration = (MergedConfiguration) args.arg2;
                    InsetsState insetsState = (InsetsState) args.arg3;
                    ActivityWindowInfo activityWindowInfo = (ActivityWindowInfo) args.arg4;
                    boolean forceLayout = args.argi1 != 0;
                    boolean alwaysConsumeSystemBars = args.argi2 != 0;
                    int displayId = args.argi3;
                    int syncSeqId = args.argi4;
                    boolean dragResizing = args.argi5 != 0;
                    ViewRootImpl.this.handleResized(frames, reportDraw, mergedConfiguration, insetsState, forceLayout, alwaysConsumeSystemBars, displayId, syncSeqId, dragResizing, activityWindowInfo);
                    args.recycle();
                    return;
                case 6:
                    ViewRootImpl.this.handleWindowFocusChanged();
                    return;
                case 7:
                    SomeArgs args2 = (SomeArgs) msg.obj;
                    InputEvent event = (InputEvent) args2.arg1;
                    InputEventReceiver receiver = (InputEventReceiver) args2.arg2;
                    ViewRootImpl.this.enqueueInputEvent(event, receiver, 0, true);
                    args2.recycle();
                    return;
                case 8:
                    ViewRootImpl.this.handleAppVisibility(msg.arg1 != 0);
                    return;
                case 9:
                    ViewRootImpl.this.handleGetNewSurface();
                    return;
                case 10:
                case 20:
                case 27:
                default:
                    return;
                case 11:
                    if (!ViewRootImpl.LOCAL_LOGV) {
                        ViewRootImpl.this.logDispatchFromIME(msg.obj, ViewRootImpl.this.mView);
                    } else {
                        Log.v(ViewRootImpl.TAG, "Dispatching key " + msg.obj + " from IME to " + ViewRootImpl.this.mView);
                    }
                    KeyEvent event2 = (KeyEvent) msg.obj;
                    if ((event2.getFlags() & 8) != 0) {
                        event2 = KeyEvent.changeFlags(event2, event2.getFlags() & (-9));
                    }
                    ViewRootImpl.this.enqueueInputEvent(event2, null, 1, true);
                    return;
                case 12:
                    if (ViewRootImpl.LOCAL_LOGV) {
                        Log.v(ViewRootImpl.TAG, "Dispatching key " + msg.obj + " from Autofill to " + ViewRootImpl.this.mView);
                    }
                    KeyEvent event3 = (KeyEvent) msg.obj;
                    ViewRootImpl.this.enqueueInputEvent(event3, null, 0, true);
                    return;
                case 13:
                    ViewRootImpl.this.getImeFocusController().onScheduledCheckFocus();
                    return;
                case 14:
                    if (ViewRootImpl.this.mView != null) {
                        ViewRootImpl.this.mView.onCloseSystemDialogs((String) msg.obj);
                        return;
                    }
                    return;
                case 15:
                case 16:
                    DragEvent event4 = (DragEvent) msg.obj;
                    event4.mLocalState = ViewRootImpl.this.mLocalDragState;
                    boolean traceDragEvent = event4.mAction != 2;
                    if (traceDragEvent) {
                        try {
                            Trace.traceBegin(8L, "c#" + DragEvent.actionToString(event4.mAction));
                        } finally {
                            if (traceDragEvent) {
                                Trace.traceEnd(8L);
                            }
                        }
                    }
                    ViewRootImpl.this.handleDragEvent(event4);
                    if (traceDragEvent) {
                        return;
                    } else {
                        return;
                    }
                case 17:
                    ViewRootImpl.this.handleDispatchSystemUiVisibilityChanged();
                    return;
                case 18:
                    Configuration config = (Configuration) msg.obj;
                    if (config.isOtherSeqNewer(ViewRootImpl.this.mLastReportedMergedConfiguration.getMergedConfiguration())) {
                        config = ViewRootImpl.this.mLastReportedMergedConfiguration.getGlobalConfiguration();
                    }
                    ViewRootImpl.this.mPendingMergedConfiguration.setConfiguration(config, ViewRootImpl.this.mLastReportedMergedConfiguration.getOverrideConfiguration());
                    if (ViewRootImpl.this.mPendingActivityWindowInfo != null) {
                        ViewRootImpl.this.mPendingActivityWindowInfo.set(ViewRootImpl.this.mLastReportedActivityWindowInfo);
                    }
                    ViewRootImpl.this.performConfigurationChange(new MergedConfiguration(ViewRootImpl.this.mPendingMergedConfiguration), false, -1, ViewRootImpl.this.mPendingActivityWindowInfo != null ? new ActivityWindowInfo(ViewRootImpl.this.mPendingActivityWindowInfo) : null);
                    return;
                case 19:
                    ViewRootImpl.this.mProcessInputEventsScheduled = false;
                    ViewRootImpl.this.doProcessInputEvents();
                    return;
                case 21:
                    ViewRootImpl.this.setAccessibilityFocus(null, null);
                    return;
                case 22:
                    if (ViewRootImpl.this.mView != null) {
                        ViewRootImpl.this.invalidateWorld(ViewRootImpl.this.mView);
                        return;
                    }
                    return;
                case 23:
                    if (ViewRootImpl.this.mAdded) {
                        int w = ViewRootImpl.this.mWinFrame.width();
                        int h = ViewRootImpl.this.mWinFrame.height();
                        int l = msg.arg1;
                        int t = msg.arg2;
                        ViewRootImpl.this.mTmpFrames.frame.left = l;
                        ViewRootImpl.this.mTmpFrames.frame.right = l + w;
                        ViewRootImpl.this.mTmpFrames.frame.top = t;
                        ViewRootImpl.this.mTmpFrames.frame.bottom = t + h;
                        ViewRootImpl.this.setFrame(ViewRootImpl.this.mTmpFrames.frame, false);
                        ViewRootImpl.this.maybeHandleWindowMove(ViewRootImpl.this.mWinFrame);
                        return;
                    }
                    return;
                case 24:
                    InputEvent event5 = (InputEvent) msg.obj;
                    ViewRootImpl.this.enqueueInputEvent(event5, null, 32, true);
                    return;
                case 25:
                    ViewRootImpl.this.handleDispatchWindowShown();
                    return;
                case 26:
                    long now = SystemClock.uptimeMillis();
                    long requestTime = msg.getData() != null ? msg.getData().getLong("request_time", now) : now;
                    IResultReceiver receiver2 = (IResultReceiver) msg.obj;
                    int deviceId = msg.arg1;
                    ViewRootImpl.this.handleRequestKeyboardShortcuts(receiver2, deviceId);
                    long endTime = SystemClock.uptimeMillis();
                    if (endTime - now > 400) {
                        VLog.d(ViewRootImpl.TAG, "REQUEST_KEYBOARD_SHORTCUTS cost much time request2exe:" + (now - requestTime) + " ms appCost:" + (endTime - now) + " ms");
                        return;
                    }
                    return;
                case 28:
                    boolean hasCapture = msg.arg1 != 0;
                    ViewRootImpl.this.handlePointerCaptureChanged(hasCapture);
                    return;
                case 29:
                    SomeArgs args3 = (SomeArgs) msg.obj;
                    InsetsState insetsState2 = (InsetsState) args3.arg1;
                    InsetsSourceControl.Array activeControls = (InsetsSourceControl.Array) args3.arg2;
                    synchronized (ViewRootImpl.this.mWaitMsgControlsList) {
                        ViewRootImpl.this.mWaitMsgControlsList.remove(activeControls);
                        if (activeControls != null && activeControls.get() == ViewRootImpl.this.mFirstWaitMsgControl) {
                            ViewRootImpl.this.mFirstWaitMsgControl = null;
                        }
                    }
                    ViewRootImpl.this.handleInsetsControlChanged(insetsState2, activeControls);
                    args3.recycle();
                    return;
                case 30:
                    ViewRootImpl.this.systemGestureExclusionChanged();
                    return;
                case 31:
                    ImeTracker.Token statsToken = (ImeTracker.Token) msg.obj;
                    ImeTracker.forLogging().onProgress(statsToken, 30);
                    if (ViewRootImpl.this.mView == null) {
                        Log.e(ViewRootImpl.TAG, String.format("Calling showInsets(%d,%b) on window that no longer has views.", Integer.valueOf(msg.arg1), Boolean.valueOf(msg.arg2 == 1)));
                    }
                    ViewRootImpl.this.clearLowProfileModeIfNeeded(msg.arg1, msg.arg2 == 1);
                    ViewRootImpl.this.mInsetsController.show(msg.arg1, msg.arg2 == 1, statsToken);
                    return;
                case 32:
                    ImeTracker.Token statsToken2 = (ImeTracker.Token) msg.obj;
                    ImeTracker.forLogging().onProgress(statsToken2, 31);
                    ViewRootImpl.this.mInsetsController.hide(msg.arg1, msg.arg2 == 1, statsToken2);
                    return;
                case 33:
                    ViewRootImpl.this.handleScrollCaptureRequest((IScrollCaptureResponseListener) msg.obj);
                    return;
                case 34:
                    ViewRootImpl.this.handleWindowTouchModeChanged();
                    return;
                case 35:
                    ViewRootImpl.this.keepClearRectsChanged(msg.arg1 == 1);
                    return;
                case 36:
                    ViewRootImpl.this.reportKeepClearAreasChanged();
                    return;
                case 37:
                    Log.e(ViewRootImpl.this.mTag, "Timedout waiting to unpause for sync");
                    ViewRootImpl.this.mNumPausedForSync = 0;
                    ViewRootImpl.this.scheduleTraversals();
                    return;
                case 38:
                    ViewRootImpl.this.decorViewInterceptionChanged(msg.arg1 == 1);
                    return;
                case 39:
                    ViewRootImpl.this.mIsFrameRateBoosting = false;
                    ViewRootImpl.this.mIsTouchBoosting = false;
                    return;
                case 40:
                    if (!ViewRootImpl.this.mIsTouchBoosting && !ViewRootImpl.this.mIsFrameRateBoosting && !ViewRootImpl.this.mInsetsAnimationRunning) {
                        delta = (System.nanoTime() / 1000000) - ViewRootImpl.this.mLastUpdateTimeMillis;
                    } else {
                        delta = 0;
                    }
                    if (delta >= 750) {
                        ViewRootImpl.this.mFrameRateCategoryHighCount = 0;
                        ViewRootImpl.this.mFrameRateCategoryHighHintCount = 0;
                        ViewRootImpl.this.mFrameRateCategoryNormalCount = 0;
                        ViewRootImpl.this.mFrameRateCategoryLowCount = 0;
                        ViewRootImpl.this.mPreferredFrameRate = 0.0f;
                        ViewRootImpl.this.mPreferredFrameRateCategory = 1;
                        ViewRootImpl.this.updateFrameRateFromThreadedRendererViews();
                        ViewRootImpl.this.setPreferredFrameRate(ViewRootImpl.this.mPreferredFrameRate);
                        ViewRootImpl.this.setPreferredFrameRateCategory(ViewRootImpl.this.mPreferredFrameRateCategory);
                        ViewRootImpl.this.mInvalidationIdleMessagePosted = false;
                        return;
                    }
                    ViewRootImpl.this.mInvalidationIdleMessagePosted = true;
                    ViewRootImpl.this.mHandler.sendEmptyMessageDelayed(40, 750 - delta);
                    return;
                case 41:
                    if (ViewRootImpl.this.mPointerIconEvent != null) {
                        ViewRootImpl.this.updatePointerIcon(ViewRootImpl.this.mPointerIconEvent);
                        return;
                    }
                    return;
                case 42:
                    ViewRootImpl.this.mPreferredFrameRate = 0.0f;
                    ViewRootImpl.this.mFrameRateCompatibility = 1;
                    return;
            }
        }
    }

    public /* synthetic */ void lambda$new$9(Runnable r) {
        this.mHandler.post(r);
    }

    boolean ensureTouchMode(boolean inTouchMode) {
        if (DBG) {
            Log.d("touchmode", "ensureTouchMode(" + inTouchMode + "), current touch mode is " + this.mAttachInfo.mInTouchMode);
        }
        if (this.mAttachInfo.mInTouchMode == inTouchMode) {
            return false;
        }
        try {
            IWindowManager windowManager = WindowManagerGlobal.getWindowManagerService();
            windowManager.setInTouchMode(inTouchMode, getDisplayId());
            return ensureTouchModeLocally(inTouchMode);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean ensureTouchModeLocally(boolean inTouchMode) {
        if (DBG) {
            Log.d("touchmode", "ensureTouchModeLocally(" + inTouchMode + "), current touch mode is " + this.mAttachInfo.mInTouchMode);
        }
        if (this.mAttachInfo.mInTouchMode == inTouchMode) {
            return false;
        }
        this.mAttachInfo.mInTouchMode = inTouchMode;
        this.mAttachInfo.mTreeObserver.dispatchOnTouchModeChanged(inTouchMode);
        return inTouchMode ? enterTouchMode() : leaveTouchMode();
    }

    private boolean enterTouchMode() {
        View focused;
        if (this.mView == null || !this.mView.hasFocus() || (focused = this.mView.findFocus()) == null || focused.isFocusableInTouchMode()) {
            return false;
        }
        ViewGroup ancestorToTakeFocus = findAncestorToTakeFocusInTouchMode(focused);
        if (ancestorToTakeFocus != null) {
            return ancestorToTakeFocus.requestFocus();
        }
        focused.clearFocusInternal(null, true, false);
        return true;
    }

    private static ViewGroup findAncestorToTakeFocusInTouchMode(View focused) {
        ViewParent parent = focused.getParent();
        while (parent instanceof ViewGroup) {
            ViewGroup vgParent = (ViewGroup) parent;
            if (vgParent.getDescendantFocusability() == 262144 && vgParent.isFocusableInTouchMode()) {
                return vgParent;
            }
            if (vgParent.isRootNamespace()) {
                return null;
            }
            parent = vgParent.getParent();
        }
        return null;
    }

    private boolean leaveTouchMode() {
        if (this.mView == null) {
            return false;
        }
        if (this.mView.hasFocus()) {
            View focusedView = this.mView.findFocus();
            if (!(focusedView instanceof ViewGroup) || ((ViewGroup) focusedView).getDescendantFocusability() != 262144) {
                return false;
            }
        }
        return this.mView.restoreDefaultFocus();
    }

    abstract class InputStage {
        protected static final int FINISH_HANDLED = 1;
        protected static final int FINISH_NOT_HANDLED = 2;
        protected static final int FORWARD = 0;
        private final InputStage mNext;
        private String mTracePrefix;

        public InputStage(InputStage next) {
            this.mNext = next;
        }

        public final void deliver(QueuedInputEvent q) {
            if ((q.mFlags & 4) != 0) {
                forward(q);
                return;
            }
            if (shouldDropInputEvent(q)) {
                finish(q, false);
                return;
            }
            traceEvent(q, 8L);
            try {
                int result = onProcess(q);
                Trace.traceEnd(8L);
                apply(q, result);
            } catch (Throwable th) {
                Trace.traceEnd(8L);
                throw th;
            }
        }

        protected void finish(QueuedInputEvent q, boolean handled) {
            q.mFlags |= 4;
            if (handled) {
                q.mFlags |= 8;
            }
            ViewRootImpl.this.logInputStateFinish(q, handled, getClass().getSimpleName());
            forward(q);
        }

        protected void forward(QueuedInputEvent q) {
            onDeliverToNext(q);
        }

        protected void apply(QueuedInputEvent q, int result) {
            if (result == 0) {
                forward(q);
            } else if (result == 1) {
                finish(q, true);
            } else {
                if (result == 2) {
                    finish(q, false);
                    return;
                }
                throw new IllegalArgumentException("Invalid result: " + result);
            }
        }

        protected int onProcess(QueuedInputEvent q) {
            return 0;
        }

        protected void onDeliverToNext(QueuedInputEvent q) {
            if (ViewRootImpl.DEBUG_INPUT_STAGES) {
                Log.v(ViewRootImpl.this.mTag, "Done with " + getClass().getSimpleName() + ". " + q);
            }
            ViewRootImpl.this.logOnDeliverToNext(q, getClass().getSimpleName());
            if (this.mNext != null) {
                this.mNext.deliver(q);
            } else {
                ViewRootImpl.this.finishInputEvent(q);
            }
        }

        protected void onWindowFocusChanged(boolean hasWindowFocus) {
            if (this.mNext != null) {
                this.mNext.onWindowFocusChanged(hasWindowFocus);
            }
        }

        protected void onDetachedFromWindow() {
            if (this.mNext != null) {
                this.mNext.onDetachedFromWindow();
            }
        }

        protected boolean shouldDropInputEvent(QueuedInputEvent q) {
            String reason;
            if (ViewRootImpl.this.mView == null || !ViewRootImpl.this.mAdded) {
                Slog.w(ViewRootImpl.this.mTag, "Dropping event due to root view being removed: " + q.mEvent);
                return true;
            }
            if (!ViewRootImpl.this.mAttachInfo.mHasWindowFocus && ((!ViewRootImpl.this.mProcessingBackKey || !isBack(q.mEvent)) && !q.mEvent.isFromSource(2) && !ViewRootImpl.this.isAutofillUiShowing())) {
                reason = "no window focus";
            } else if (ViewRootImpl.this.mStopped) {
                reason = "window is stopped";
            } else if (ViewRootImpl.this.mIsAmbientMode && !q.mEvent.isFromSource(1)) {
                reason = "non-button event in ambient mode";
            } else {
                if (!ViewRootImpl.this.mPausedForTransition || isBack(q.mEvent)) {
                    return false;
                }
                reason = "paused for transition";
            }
            if (ViewRootImpl.isTerminalInputEvent(q.mEvent)) {
                q.mEvent.cancel();
                Slog.w(ViewRootImpl.this.mTag, "Cancelling event (" + reason + "):" + q.mEvent);
                return false;
            }
            Slog.w(ViewRootImpl.this.mTag, "Dropping event (" + reason + "):" + q.mEvent);
            ViewRootImpl.this.logDropInputEvent(q, reason);
            return true;
        }

        void dump(String prefix, PrintWriter writer) {
            if (this.mNext != null) {
                this.mNext.dump(prefix, writer);
            }
        }

        boolean isBack(InputEvent event) {
            return (event instanceof KeyEvent) && ((KeyEvent) event).getKeyCode() == 4;
        }

        private void traceEvent(QueuedInputEvent q, long traceTag) {
            if (!Trace.isTagEnabled(traceTag)) {
                return;
            }
            if (this.mTracePrefix == null) {
                this.mTracePrefix = getClass().getSimpleName();
            }
            Trace.traceBegin(traceTag, this.mTracePrefix + " id=0x" + Integer.toHexString(q.mEvent.getId()));
        }
    }

    abstract class AsyncInputStage extends InputStage {
        protected static final int DEFER = 3;
        private QueuedInputEvent mQueueHead;
        private int mQueueLength;
        private QueuedInputEvent mQueueTail;
        private final String mTraceCounter;

        public AsyncInputStage(InputStage next, String traceCounter) {
            super(next);
            this.mTraceCounter = traceCounter;
        }

        protected void defer(QueuedInputEvent q) {
            q.mFlags |= 2;
            enqueue(q);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void forward(QueuedInputEvent q) {
            q.mFlags &= -3;
            QueuedInputEvent curr = this.mQueueHead;
            if (curr == null) {
                super.forward(q);
                return;
            }
            int deviceId = q.mEvent.getDeviceId();
            QueuedInputEvent prev = null;
            boolean blocked = false;
            while (curr != null && curr != q) {
                if (!blocked && deviceId == curr.mEvent.getDeviceId()) {
                    blocked = true;
                }
                prev = curr;
                curr = curr.mNext;
            }
            if (blocked) {
                if (curr == null) {
                    enqueue(q);
                    return;
                }
                return;
            }
            if (curr != null) {
                curr = curr.mNext;
                dequeue(q, prev);
            }
            super.forward(q);
            while (curr != null) {
                if (deviceId == curr.mEvent.getDeviceId()) {
                    if ((curr.mFlags & 2) == 0) {
                        QueuedInputEvent next = curr.mNext;
                        dequeue(curr, prev);
                        super.forward(curr);
                        curr = next;
                    } else {
                        return;
                    }
                } else {
                    prev = curr;
                    curr = curr.mNext;
                }
            }
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void apply(QueuedInputEvent q, int result) {
            if (result == 3) {
                defer(q);
            } else {
                super.apply(q, result);
            }
        }

        private void enqueue(QueuedInputEvent q) {
            if (this.mQueueTail == null) {
                this.mQueueHead = q;
                this.mQueueTail = q;
            } else {
                this.mQueueTail.mNext = q;
                this.mQueueTail = q;
            }
            this.mQueueLength++;
            Trace.traceCounter(4L, this.mTraceCounter, this.mQueueLength);
        }

        private void dequeue(QueuedInputEvent q, QueuedInputEvent prev) {
            if (prev == null) {
                this.mQueueHead = q.mNext;
            } else {
                prev.mNext = q.mNext;
            }
            if (this.mQueueTail == q) {
                this.mQueueTail = prev;
            }
            q.mNext = null;
            this.mQueueLength--;
            Trace.traceCounter(4L, this.mTraceCounter, this.mQueueLength);
        }

        @Override // android.view.ViewRootImpl.InputStage
        void dump(String prefix, PrintWriter writer) {
            writer.print(prefix);
            writer.print(getClass().getName());
            writer.print(": mQueueLength=");
            writer.println(this.mQueueLength);
            super.dump(prefix, writer);
        }
    }

    final class NativePreImeInputStage extends AsyncInputStage implements InputQueue.FinishedInputEventCallback {
        public NativePreImeInputStage(InputStage next, String traceCounter) {
            super(next, traceCounter);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            if (q.mEvent instanceof KeyEvent) {
                KeyEvent keyEvent = (KeyEvent) q.mEvent;
                if (isBack(keyEvent)) {
                    if (ViewRootImpl.this.mWindowlessBackKeyCallback != null) {
                        if (ViewRootImpl.this.mWindowlessBackKeyCallback.test(keyEvent)) {
                            return (keyEvent.getAction() != 1 || keyEvent.isCanceled()) ? 2 : 1;
                        }
                        return 0;
                    }
                    if (ViewRootImpl.this.mContext != null && ViewRootImpl.this.mOnBackInvokedDispatcher.isOnBackInvokedCallbackEnabled() && !checkTopDispatcherBackIsCompatBack()) {
                        return doOnBackKeyEvent(keyEvent);
                    }
                }
                if (ViewRootImpl.this.mInputQueue != null) {
                    ViewRootImpl.this.mInputQueue.sendInputEvent(q.mEvent, q, true, this);
                    return 3;
                }
            }
            return 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int doOnBackKeyEvent(KeyEvent keyEvent) {
            WindowOnBackInvokedDispatcher dispatcher = ViewRootImpl.this.getOnBackInvokedDispatcher();
            OnBackInvokedCallback topCallback = dispatcher.getTopCallback();
            if (dispatcher.isBackGestureInProgress()) {
                return 2;
            }
            if ((topCallback instanceof OnBackAnimationCallback) && !(topCallback instanceof ImeBackAnimationController)) {
                OnBackAnimationCallback animationCallback = (OnBackAnimationCallback) topCallback;
                switch (keyEvent.getAction()) {
                    case 0:
                        if (keyEvent.getRepeatCount() == 0) {
                            animationCallback.onBackStarted(new BackEvent(0.0f, 0.0f, 0.0f, 0));
                            break;
                        }
                        break;
                    case 1:
                        if (keyEvent.isCanceled()) {
                            animationCallback.onBackCancelled();
                            break;
                        } else {
                            topCallback.onBackInvoked();
                            return 1;
                        }
                }
            } else if (topCallback != null && keyEvent.getAction() == 1) {
                if (!keyEvent.isCanceled()) {
                    topCallback.onBackInvoked();
                    return 1;
                }
                Log.d(ViewRootImpl.this.mTag, "Skip onBackInvoked(), reason: keyEvent.isCanceled=true");
            }
            return 2;
        }

        @Override // android.view.InputQueue.FinishedInputEventCallback
        public void onFinishedInputEvent(Object token, boolean handled) {
            QueuedInputEvent q = (QueuedInputEvent) token;
            if (handled) {
                finish(q, true);
            } else {
                forward(q);
            }
        }

        private boolean checkTopDispatcherBackIsCompatBack() {
            OnBackInvokedCallback topCallback = ViewRootImpl.this.mOnBackInvokedDispatcher.getTopCallback();
            boolean result = ViewRootImpl.this.mCompatOnBackInvokedCallback != null && Objects.equals(ViewRootImpl.this.mCompatOnBackInvokedCallback, topCallback);
            if (result) {
                Log.w(ViewRootImpl.TAG, "check isOnBackInvokedCallbackEnabled is true, but compat callback are topCallback, which is an impossible thing");
            }
            return result;
        }
    }

    final class ViewPreImeInputStage extends InputStage {
        public ViewPreImeInputStage(InputStage next) {
            super(next);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            if (!(q.mEvent instanceof KeyEvent) || ViewRootImpl.this.needSkip((KeyEvent) q.mEvent)) {
                return 0;
            }
            return processKeyEvent(q);
        }

        private int processKeyEvent(QueuedInputEvent q) {
            KeyEvent event = (KeyEvent) q.mEvent;
            if (ViewRootImpl.this.mView.dispatchKeyEventPreIme(event)) {
                return 1;
            }
            return 0;
        }
    }

    final class ImeInputStage extends AsyncInputStage implements InputMethodManager.FinishedInputEventCallback {
        public ImeInputStage(InputStage next, String traceCounter) {
            super(next, traceCounter);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            int result = ViewRootImpl.this.mImeFocusController.onProcessImeInputStage(q, q.mEvent, ViewRootImpl.this.mWindowAttributes, this);
            switch (result) {
                case -1:
                    return 3;
                case 0:
                    return 0;
                case 1:
                    return 1;
                default:
                    throw new IllegalStateException("Unexpected result=" + result);
            }
        }

        @Override // android.view.inputmethod.InputMethodManager.FinishedInputEventCallback
        public void onFinishedInputEvent(Object token, boolean handled) {
            QueuedInputEvent q = (QueuedInputEvent) token;
            if (handled) {
                finish(q, true);
            } else {
                forward(q);
            }
        }
    }

    final class EarlyPostImeInputStage extends InputStage {
        public EarlyPostImeInputStage(InputStage next) {
            super(next);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            if (q.mEvent instanceof KeyEvent) {
                return processKeyEvent(q);
            }
            if (q.mEvent instanceof MotionEvent) {
                return processMotionEvent(q);
            }
            return 0;
        }

        private int processKeyEvent(QueuedInputEvent q) {
            KeyEvent event = (KeyEvent) q.mEvent;
            if (ViewRootImpl.this.mAttachInfo.mTooltipHost != null) {
                ViewRootImpl.this.mAttachInfo.mTooltipHost.handleTooltipKey(event);
            }
            if (ViewRootImpl.this.checkForLeavingTouchModeAndConsume(event)) {
                return 1;
            }
            ViewRootImpl.this.mFallbackEventHandler.preDispatchKeyEvent(event);
            if (event.getAction() == 0) {
                ViewRootImpl.this.mLastClickToolType = 0;
            }
            return 0;
        }

        private int processMotionEvent(QueuedInputEvent q) {
            MotionEvent event = (MotionEvent) q.mEvent;
            if (event.isFromSource(2)) {
                return processPointerEvent(q);
            }
            int action = event.getActionMasked();
            if ((action == 0 || action == 8) && event.isFromSource(8)) {
                ViewRootImpl.this.ensureTouchMode(false);
            }
            return 0;
        }

        private int processPointerEvent(QueuedInputEvent q) {
            AutofillManager afm;
            MotionEvent event = (MotionEvent) q.mEvent;
            if (ViewRootImpl.this.mTranslator != null) {
                ViewRootImpl.this.mTranslator.translateEventInScreenToAppWindow(event);
            }
            int action = event.getAction();
            if (action == 0 || action == 8) {
                ViewRootImpl.this.ensureTouchMode(true);
            }
            if (action == 0 && (afm = ViewRootImpl.this.getAutofillManager()) != null) {
                afm.requestHideFillUi();
            }
            if (action == 0 && ViewRootImpl.this.mAttachInfo.mTooltipHost != null) {
                ViewRootImpl.this.mAttachInfo.mTooltipHost.hideTooltip();
            }
            if (ViewRootImpl.this.mCurScrollY != 0) {
                event.offsetLocation(0.0f, ViewRootImpl.this.mCurScrollY);
            }
            if (event.isTouchEvent()) {
                ViewRootImpl.this.mLastTouchPoint.x = event.getRawX();
                ViewRootImpl.this.mLastTouchPoint.y = event.getRawY();
                ViewRootImpl.this.mLastTouchSource = event.getSource();
                ViewRootImpl.this.mLastTouchDeviceId = event.getDeviceId();
                ViewRootImpl.this.mLastTouchPointerId = event.getPointerId(0);
                if (event.getActionMasked() == 1) {
                    ViewRootImpl.this.mLastClickToolType = event.getToolType(event.getActionIndex());
                }
            }
            return 0;
        }
    }

    final class NativePostImeInputStage extends AsyncInputStage implements InputQueue.FinishedInputEventCallback {
        public NativePostImeInputStage(InputStage next, String traceCounter) {
            super(next, traceCounter);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            if (ViewRootImpl.this.mInputQueue == null) {
                return 0;
            }
            ViewRootImpl.this.mInputQueue.sendInputEvent(q.mEvent, q, false, this);
            return 3;
        }

        @Override // android.view.InputQueue.FinishedInputEventCallback
        public void onFinishedInputEvent(Object token, boolean handled) {
            QueuedInputEvent q = (QueuedInputEvent) token;
            if (handled) {
                finish(q, true);
            } else {
                forward(q);
            }
        }
    }

    final class ViewPostImeInputStage extends InputStage {
        public static final String NAVIGATION_GESTURE_SIDE_SLIDE_BAR_SIZE = "navigation_gesture_sideslide_bar_size";
        private long mInputMethodCancelTimestamp;
        private long mInputMethodUpSlideTimestamp;

        public ViewPostImeInputStage(InputStage next) {
            super(next);
            this.mInputMethodCancelTimestamp = 0L;
            this.mInputMethodUpSlideTimestamp = 0L;
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            try {
                if (ViewRootImpl.this.mVivoViewRootImpl != null && (q.mEvent instanceof MotionEvent) && (q.mEvent.getSource() & 2) != 0) {
                    ViewRootImpl.this.mVivoViewRootImpl.triggerPointerEvent((MotionEvent) q.mEvent);
                }
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.beginInputEvent(q.mEvent);
                }
                if (q.mEvent instanceof KeyEvent) {
                    return processKeyEvent(q);
                }
                int source = q.mEvent.getSource();
                if ((source & 2) != 0) {
                    int iProcessPointerEvent = processPointerEvent(q);
                    if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                        ViewRootImpl.this.mVivoViewRootImpl.postInputEvent(q.mEvent);
                    }
                    return iProcessPointerEvent;
                }
                if ((source & 4) != 0) {
                    int iProcessTrackballEvent = processTrackballEvent(q);
                    if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                        ViewRootImpl.this.mVivoViewRootImpl.postInputEvent(q.mEvent);
                    }
                    return iProcessTrackballEvent;
                }
                int iProcessGenericMotionEvent = processGenericMotionEvent(q);
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.postInputEvent(q.mEvent);
                }
                return iProcessGenericMotionEvent;
            } finally {
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.postInputEvent(q.mEvent);
                }
            }
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void onDeliverToNext(QueuedInputEvent q) {
            if (ViewRootImpl.this.mUnbufferedInputDispatch && (q.mEvent instanceof MotionEvent) && ((MotionEvent) q.mEvent).isTouchEvent() && ViewRootImpl.isTerminalInputEvent(q.mEvent)) {
                ViewRootImpl.this.mUnbufferedInputDispatch = false;
                ViewRootImpl.this.scheduleConsumeBatchedInput();
            }
            super.onDeliverToNext(q);
        }

        private boolean performFocusNavigation(KeyEvent event) {
            int direction = 0;
            switch (event.getKeyCode()) {
                case 19:
                    if (event.hasNoModifiers()) {
                        direction = 33;
                        break;
                    }
                    break;
                case 20:
                    if (event.hasNoModifiers()) {
                        direction = 130;
                        break;
                    }
                    break;
                case 21:
                    if (event.hasNoModifiers()) {
                        direction = 17;
                        break;
                    }
                    break;
                case 22:
                    if (event.hasNoModifiers()) {
                        direction = 66;
                        break;
                    }
                    break;
                case 61:
                    if (event.hasNoModifiers()) {
                        direction = 2;
                        break;
                    } else if (event.hasModifiers(1)) {
                        direction = 1;
                        break;
                    }
                    break;
            }
            if (direction != 0) {
                View focused = ViewRootImpl.this.mView.findFocus();
                if (focused != null) {
                    ViewRootImpl.this.mAttachInfo.mNextFocusLooped = false;
                    View v = focused.focusSearch(direction);
                    if (v != null && v != focused) {
                        if (ViewRootImpl.this.mAttachInfo.mNextFocusLooped) {
                            moveFocusToAdjacentWindow(direction);
                        }
                        focused.getFocusedRect(ViewRootImpl.this.mTempRect);
                        if (ViewRootImpl.this.mView instanceof ViewGroup) {
                            ((ViewGroup) ViewRootImpl.this.mView).offsetDescendantRectToMyCoords(focused, ViewRootImpl.this.mTempRect);
                            ((ViewGroup) ViewRootImpl.this.mView).offsetRectIntoDescendantCoords(v, ViewRootImpl.this.mTempRect);
                        }
                        if (v.requestFocus(direction, ViewRootImpl.this.mTempRect)) {
                            boolean isFastScrolling = event.getRepeatCount() > 0;
                            ViewRootImpl.this.playSoundEffect(SoundEffectConstants.getConstantForFocusDirection(direction, isFastScrolling));
                            return true;
                        }
                    } else if (moveFocusToAdjacentWindow(direction)) {
                        return true;
                    }
                    if (ViewRootImpl.this.mView.dispatchUnhandledMove(focused, direction)) {
                        return true;
                    }
                } else if (ViewRootImpl.this.mView.restoreDefaultFocus() || moveFocusToAdjacentWindow(direction)) {
                    return true;
                }
            }
            return false;
        }

        private boolean moveFocusToAdjacentWindow(int direction) {
            if (ViewRootImpl.this.getConfiguration().windowConfiguration.getWindowingMode() != 6) {
                return false;
            }
            try {
                return ViewRootImpl.this.mWindowSession.moveFocusToAdjacentWindow(ViewRootImpl.this.mWindow, direction);
            } catch (RemoteException e) {
                return false;
            }
        }

        private boolean performKeyboardGroupNavigation(int direction) {
            View cluster;
            View focused = ViewRootImpl.this.mView.findFocus();
            if (focused == null && ViewRootImpl.this.mView.restoreDefaultFocus()) {
                return true;
            }
            if (focused == null) {
                cluster = ViewRootImpl.this.keyboardNavigationClusterSearch(null, direction);
            } else {
                cluster = focused.keyboardNavigationClusterSearch(null, direction);
            }
            int realDirection = direction;
            if (direction == 2 || direction == 1) {
                realDirection = 130;
            }
            if (cluster != null && cluster.isRootNamespace()) {
                if (!cluster.restoreFocusNotInCluster()) {
                    cluster = ViewRootImpl.this.keyboardNavigationClusterSearch(null, direction);
                } else {
                    ViewRootImpl.this.playSoundEffect(SoundEffectConstants.getContantForFocusDirection(direction));
                    return true;
                }
            }
            if (cluster != null && cluster.restoreFocusInCluster(realDirection)) {
                ViewRootImpl.this.playSoundEffect(SoundEffectConstants.getContantForFocusDirection(direction));
                return true;
            }
            return false;
        }

        private int processKeyEvent(QueuedInputEvent q) {
            KeyEvent event = (KeyEvent) q.mEvent;
            ViewRootImpl.this.logViewPostImeprocessKeyEvent(q);
            if (ViewRootImpl.this.mUnhandledKeyManager.preViewDispatch(event)) {
                return 1;
            }
            if (event.getKeyCode() == 542 && ViewRootImpl.this.mVivoViewRootImpl != null && ViewRootImpl.this.mView != null && (ViewRootImpl.this.mView instanceof ViewGroup)) {
                if (ViewRootImpl.this.mContext.getPackageManager().hasSystemFeature("com.vivo.software.support.frameworkui.scrolltopback")) {
                    int appScrollTopBackConfig = ViewRootImpl.this.mVivoViewRootImpl.getAppScrollTopBackConfig(ViewRootImpl.this.mContext, ViewRootImpl.this.mView);
                    if (appScrollTopBackConfig == 0) {
                        VLog.v(ViewRootImpl.TAG, " processKeyEvent app not SupportScrollTopBack");
                        return 2;
                    }
                    if (appScrollTopBackConfig == 1) {
                        long startDispatchTime = System.currentTimeMillis();
                        ViewGroup viewGroup = (ViewGroup) ViewRootImpl.this.mView;
                        viewGroup.dispatchKeyScrollTopBack(event);
                        if (event.getAction() == 1) {
                            VLog.d(ViewRootImpl.TAG, "dispatchKeyScrollTopBack times: " + (System.currentTimeMillis() - startDispatchTime) + " ms");
                        }
                        return 1;
                    }
                    if (ViewRootImpl.this.mVivoViewRootImpl.isScrollTopBackForSystemApp(ViewRootImpl.this.mContext)) {
                        ViewRootImpl.this.mView.dispatchKeyEvent(event);
                        return 1;
                    }
                }
                VLog.v(ViewRootImpl.TAG, " processKeyEvent not SupportScrollTopBack");
                return 2;
            }
            if (ViewRootImpl.this.mView.dispatchKeyEvent(event)) {
                if (InputEventReceiver.DEBUG_VIVO_CTRL) {
                    Log.d(ViewRootImpl.TAG, "App handle keyevent.");
                }
                return 1;
            }
            if (InputEventReceiver.DEBUG_VIVO_CTRL) {
                Log.d(ViewRootImpl.TAG, "No app handle.");
            }
            if (shouldDropInputEvent(q)) {
                return 2;
            }
            if (ViewRootImpl.this.mUnhandledKeyManager.dispatch(ViewRootImpl.this.mView, event)) {
                return 1;
            }
            int groupNavigationDirection = 0;
            if (event.getAction() == 0 && event.getKeyCode() == 61) {
                if (KeyEvent.metaStateHasModifiers(event.getMetaState(), 4096)) {
                    groupNavigationDirection = 2;
                } else if (KeyEvent.metaStateHasModifiers(event.getMetaState(), 4097)) {
                    groupNavigationDirection = 1;
                }
            }
            if (event.getAction() == 0 && !KeyEvent.metaStateHasNoModifiers(event.getMetaState()) && event.getRepeatCount() == 0 && !KeyEvent.isModifierKey(event.getKeyCode()) && groupNavigationDirection == 0) {
                if (ViewRootImpl.this.mView.dispatchKeyShortcutEvent(event)) {
                    return 1;
                }
                if (shouldDropInputEvent(q)) {
                    return 2;
                }
            }
            if (ViewRootImpl.this.mFallbackEventHandler.dispatchKeyEvent(event)) {
                return 1;
            }
            if (shouldDropInputEvent(q)) {
                return 2;
            }
            if (event.getAction() == 0) {
                return groupNavigationDirection != 0 ? performKeyboardGroupNavigation(groupNavigationDirection) ? 1 : 0 : performFocusNavigation(event) ? 1 : 0;
            }
            return 0;
        }

        private int getSideGestureBarSize(Context context, int defaultValue) {
            return Settings.Secure.getInt(context.getContentResolver(), NAVIGATION_GESTURE_SIDE_SLIDE_BAR_SIZE, defaultValue);
        }

        private void inputMethodCancelNotifyTouchService(String str) {
            if (ViewRootImpl.this.vivoTouchscreenFactory == null) {
                ViewRootImpl.this.vivoTouchscreenFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
                if (ViewRootImpl.this.vivoTouchscreenFactory == null) {
                    VLog.v(ViewRootImpl.TAG, " inputMethodCancelNotifyTouchService vivoTouchscreenFactory is null");
                    return;
                }
            }
            ViewRootImpl.this.vivoTouchscreenFactory.getTouchScreenManager().touchScreenPhoneStateSet(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:192:0x0191 A[PHI: r10
          0x0191: PHI (r10v16 'density' float) = (r10v10 'density' float), (r10v13 'density' float), (r10v34 'density' float), (r10v34 'density' float) binds: [B:182:0x015e, B:180:0x015b, B:185:0x0167, B:190:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:194:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x0345  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int processPointerEvent(android.view.ViewRootImpl.QueuedInputEvent r22) {
            /*
                Method dump skipped, instructions count: 1111
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.ViewPostImeInputStage.processPointerEvent(android.view.ViewRootImpl$QueuedInputEvent):int");
        }

        private void maybeUpdatePointerIcon(MotionEvent event) {
            if (event.getPointerCount() != 1) {
            }
            int action = event.getActionMasked();
            boolean needsStylusPointerIcon = event.isStylusPointer() && event.isHoverEvent() && ViewRootImpl.this.mIsStylusPointerIconEnabled;
            if (!needsStylusPointerIcon && !event.isFromSource(8194)) {
                return;
            }
            if (action == 9 || action == 10) {
                ViewRootImpl.this.mResolvedPointerIcon = null;
            }
            if (action != 10 && !ViewRootImpl.this.updatePointerIcon(event) && action == 7) {
                ViewRootImpl.this.mResolvedPointerIcon = null;
            }
            switch (action) {
                case 1:
                case 3:
                case 6:
                case 10:
                    if (ViewRootImpl.this.mPointerIconEvent != null) {
                        ViewRootImpl.this.mPointerIconEvent.recycle();
                    }
                    ViewRootImpl.this.mPointerIconEvent = null;
                    break;
                default:
                    ViewRootImpl.this.mPointerIconEvent = MotionEvent.obtain(event);
                    break;
            }
        }

        private int processTrackballEvent(QueuedInputEvent q) {
            MotionEvent event = (MotionEvent) q.mEvent;
            return ((!event.isFromSource(InputDevice.SOURCE_MOUSE_RELATIVE) || (ViewRootImpl.this.hasPointerCapture() && !ViewRootImpl.this.mView.dispatchCapturedPointerEvent(event))) && !ViewRootImpl.this.mView.dispatchTrackballEvent(event)) ? 0 : 1;
        }

        private int processGenericMotionEvent(QueuedInputEvent q) {
            MotionEvent event = (MotionEvent) q.mEvent;
            return ((event.isFromSource(InputDevice.SOURCE_TOUCHPAD) && ViewRootImpl.this.hasPointerCapture() && ViewRootImpl.this.mView.dispatchCapturedPointerEvent(event)) || ViewRootImpl.this.mView.dispatchGenericMotionEvent(event)) ? 1 : 0;
        }
    }

    public boolean isHandlingPointerEvent() {
        return this.mAttachInfo.mHandlingPointerEvent;
    }

    public void refreshPointerIcon() {
        this.mHandler.removeMessages(41);
        this.mHandler.sendEmptyMessage(41);
    }

    public boolean updatePointerIcon(MotionEvent event) {
        float x = event.getX(0);
        float y = event.getY(0);
        if (this.mView == null) {
            Slog.d(this.mTag, "updatePointerIcon called after view was removed");
            return false;
        }
        if (x < 0.0f || x >= this.mView.getWidth() || y < 0.0f || y >= this.mView.getHeight()) {
            Slog.d(this.mTag, "updatePointerIcon called with position out of bounds");
            return false;
        }
        PointerIcon pointerIcon = null;
        if (event.isStylusPointer() && this.mIsStylusPointerIconEnabled && (!com.android.text.flags.Flags.disableHandwritingInitiatorForIme() || this.mWindowAttributes.type != 2011)) {
            pointerIcon = this.mHandwritingInitiator.onResolvePointerIcon(this.mContext, event);
        }
        if (pointerIcon == null) {
            pointerIcon = this.mView.onResolvePointerIcon(event, 0);
        }
        if (pointerIcon == null) {
            pointerIcon = PointerIcon.getSystemIcon(this.mContext, 1);
        }
        if (Objects.equals(this.mResolvedPointerIcon, pointerIcon)) {
            return true;
        }
        this.mResolvedPointerIcon = pointerIcon;
        InputManagerGlobal.getInstance().setPointerIcon(pointerIcon, event.getDisplayId(), event.getDeviceId(), event.getPointerId(0), getInputToken());
        return true;
    }

    public void maybeUpdateTooltip(MotionEvent event) {
        if (event.getPointerCount() != 1) {
            return;
        }
        int action = event.getActionMasked();
        if (action != 9 && action != 7 && action != 10) {
            return;
        }
        if (this.mAccessibilityManager.isEnabled() && this.mAccessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        if (this.mView == null) {
            Slog.d(this.mTag, "maybeUpdateTooltip called after view was removed");
        } else {
            this.mView.dispatchTooltipHoverEvent(event);
        }
    }

    private View getFocusedViewOrNull() {
        if (this.mView != null) {
            return this.mView.findFocus();
        }
        return null;
    }

    final class SyntheticInputStage extends InputStage {
        private final SyntheticJoystickHandler mJoystick;
        private final SyntheticKeyboardHandler mKeyboard;
        private final SyntheticTouchNavigationHandler mTouchNavigation;
        private final SyntheticTrackballHandler mTrackball;

        public SyntheticInputStage() {
            super(null);
            this.mTrackball = ViewRootImpl.this.new SyntheticTrackballHandler();
            this.mJoystick = ViewRootImpl.this.new SyntheticJoystickHandler();
            this.mTouchNavigation = ViewRootImpl.this.new SyntheticTouchNavigationHandler();
            this.mKeyboard = ViewRootImpl.this.new SyntheticKeyboardHandler();
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected int onProcess(QueuedInputEvent q) {
            q.mFlags |= 16;
            if (q.mEvent instanceof MotionEvent) {
                MotionEvent event = (MotionEvent) q.mEvent;
                int source = event.getSource();
                if ((source & 4) != 0) {
                    if (!event.isFromSource(InputDevice.SOURCE_MOUSE_RELATIVE)) {
                        this.mTrackball.process(event);
                    }
                    return 1;
                }
                if ((source & 16) != 0) {
                    this.mJoystick.process(event);
                    return 1;
                }
                if ((source & 2097152) == 2097152) {
                    this.mTouchNavigation.process(event);
                    return 1;
                }
                return 0;
            }
            if ((q.mFlags & 32) != 0) {
                this.mKeyboard.process((KeyEvent) q.mEvent);
                return 1;
            }
            return 0;
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void onDeliverToNext(QueuedInputEvent q) {
            if ((q.mFlags & 16) == 0 && (q.mEvent instanceof MotionEvent)) {
                MotionEvent event = (MotionEvent) q.mEvent;
                int source = event.getSource();
                if ((source & 4) != 0) {
                    this.mTrackball.cancel();
                } else if ((source & 16) != 0) {
                    this.mJoystick.cancel();
                }
            }
            super.onDeliverToNext(q);
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void onWindowFocusChanged(boolean hasWindowFocus) {
            if (!hasWindowFocus) {
                this.mJoystick.cancel();
            }
        }

        @Override // android.view.ViewRootImpl.InputStage
        protected void onDetachedFromWindow() {
            this.mJoystick.cancel();
        }
    }

    final class SyntheticTrackballHandler {
        private long mLastTime;
        private final TrackballAxis mX = new TrackballAxis();
        private final TrackballAxis mY = new TrackballAxis();

        SyntheticTrackballHandler() {
        }

        public void process(MotionEvent event) {
            long curTime;
            int keycode;
            float accel;
            String str;
            int keycode2;
            long curTime2;
            String str2;
            long curTime3 = SystemClock.uptimeMillis();
            if (this.mLastTime + 250 < curTime3) {
                this.mX.reset(0);
                this.mY.reset(0);
                this.mLastTime = curTime3;
            }
            int action = event.getAction();
            int metaState = event.getMetaState();
            switch (action) {
                case 0:
                    curTime = curTime3;
                    this.mX.reset(2);
                    this.mY.reset(2);
                    ViewRootImpl.this.enqueueInputEvent(new KeyEvent(curTime, curTime, 0, 23, 0, metaState, -1, 0, 1024, 257));
                    break;
                case 1:
                    this.mX.reset(2);
                    this.mY.reset(2);
                    curTime = curTime3;
                    ViewRootImpl.this.enqueueInputEvent(new KeyEvent(curTime3, curTime3, 1, 23, 0, metaState, -1, 0, 1024, 257));
                    break;
                default:
                    curTime = curTime3;
                    break;
            }
            if (ViewRootImpl.DEBUG_TRACKBALL) {
                Log.v(ViewRootImpl.this.mTag, "TB X=" + this.mX.position + " step=" + this.mX.step + " dir=" + this.mX.dir + " acc=" + this.mX.acceleration + " move=" + event.getX() + " / Y=" + this.mY.position + " step=" + this.mY.step + " dir=" + this.mY.dir + " acc=" + this.mY.acceleration + " move=" + event.getY());
            }
            float xOff = this.mX.collect(event.getX(), event.getEventTime(), GnssSignalType.CODE_TYPE_X);
            float yOff = this.mY.collect(event.getY(), event.getEventTime(), GnssSignalType.CODE_TYPE_Y);
            int movement = 0;
            if (xOff > yOff) {
                movement = this.mX.generate();
                if (movement == 0) {
                    keycode = 0;
                    accel = 1.0f;
                } else {
                    int keycode3 = movement > 0 ? 22 : 21;
                    float accel2 = this.mX.acceleration;
                    this.mY.reset(2);
                    keycode = keycode3;
                    accel = accel2;
                }
            } else if (yOff <= 0.0f || (movement = this.mY.generate()) == 0) {
                keycode = 0;
                accel = 1.0f;
            } else {
                int keycode4 = movement > 0 ? 20 : 19;
                float accel3 = this.mY.acceleration;
                this.mX.reset(2);
                keycode = keycode4;
                accel = accel3;
            }
            if (keycode != 0) {
                if (movement < 0) {
                    movement = -movement;
                }
                int accelMovement = (int) (movement * accel);
                if (ViewRootImpl.DEBUG_TRACKBALL) {
                    Log.v(ViewRootImpl.this.mTag, "Move: movement=" + movement + " accelMovement=" + accelMovement + " accel=" + accel);
                }
                if (accelMovement <= movement) {
                    str = "Delivering fake DPAD: ";
                    keycode2 = keycode;
                    curTime2 = curTime;
                } else {
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        Log.v(ViewRootImpl.this.mTag, "Delivering fake DPAD: " + keycode);
                    }
                    int movement2 = movement - 1;
                    int repeatCount = accelMovement - movement2;
                    str = "Delivering fake DPAD: ";
                    keycode2 = keycode;
                    ViewRootImpl.this.enqueueInputEvent(new KeyEvent(curTime, curTime, 2, keycode, repeatCount, metaState, -1, 0, 1024, 257));
                    movement = movement2;
                    curTime2 = curTime;
                }
                while (movement > 0) {
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        str2 = str;
                        Log.v(ViewRootImpl.this.mTag, str2 + keycode2);
                    } else {
                        str2 = str;
                    }
                    long curTime4 = SystemClock.uptimeMillis();
                    int i = keycode2;
                    ViewRootImpl.this.enqueueInputEvent(new KeyEvent(curTime4, curTime4, 0, i, 0, metaState, -1, 0, 1024, 257));
                    ViewRootImpl.this.enqueueInputEvent(new KeyEvent(curTime4, curTime4, 1, i, 0, metaState, -1, 0, 1024, 257));
                    movement--;
                    str = str2;
                    keycode2 = keycode2;
                    curTime2 = curTime4;
                }
                this.mLastTime = curTime2;
            }
        }

        public void cancel() {
            this.mLastTime = -2147483648L;
            if (ViewRootImpl.this.mView != null && ViewRootImpl.this.mAdded) {
                ViewRootImpl.this.ensureTouchMode(false);
            }
        }
    }

    static final class TrackballAxis {
        static final float ACCEL_MOVE_SCALING_FACTOR = 0.025f;
        static final long FAST_MOVE_TIME = 150;
        static final float FIRST_MOVEMENT_THRESHOLD = 0.5f;
        static final float MAX_ACCELERATION = 20.0f;
        static final float SECOND_CUMULATIVE_MOVEMENT_THRESHOLD = 2.0f;
        static final float SUBSEQUENT_INCREMENTAL_MOVEMENT_THRESHOLD = 1.0f;
        int dir;
        int nonAccelMovement;
        float position;
        int step;
        float acceleration = 1.0f;
        long lastMoveTime = 0;

        TrackballAxis() {
        }

        void reset(int _step) {
            this.position = 0.0f;
            this.acceleration = 1.0f;
            this.lastMoveTime = 0L;
            this.step = _step;
            this.dir = 0;
        }

        float collect(float off, long time, String axis) {
            long normTime;
            if (off > 0.0f) {
                normTime = (long) (off * 150.0f);
                if (this.dir < 0) {
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        Log.v(ViewRootImpl.TAG, axis + " reversed to positive!");
                    }
                    this.position = 0.0f;
                    this.step = 0;
                    this.acceleration = 1.0f;
                    this.lastMoveTime = 0L;
                }
                this.dir = 1;
            } else if (off < 0.0f) {
                normTime = (long) ((-off) * 150.0f);
                if (this.dir > 0) {
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        Log.v(ViewRootImpl.TAG, axis + " reversed to negative!");
                    }
                    this.position = 0.0f;
                    this.step = 0;
                    this.acceleration = 1.0f;
                    this.lastMoveTime = 0L;
                }
                this.dir = -1;
            } else {
                normTime = 0;
            }
            if (normTime > 0) {
                long delta = time - this.lastMoveTime;
                this.lastMoveTime = time;
                float acc = this.acceleration;
                if (delta < normTime) {
                    float scale = (normTime - delta) * ACCEL_MOVE_SCALING_FACTOR;
                    if (scale > 1.0f) {
                        acc *= scale;
                    }
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        Log.v(ViewRootImpl.TAG, axis + " accelerate: off=" + off + " normTime=" + normTime + " delta=" + delta + " scale=" + scale + " acc=" + acc);
                    }
                    float f = MAX_ACCELERATION;
                    if (acc < MAX_ACCELERATION) {
                        f = acc;
                    }
                    this.acceleration = f;
                } else {
                    float scale2 = (delta - normTime) * ACCEL_MOVE_SCALING_FACTOR;
                    if (scale2 > 1.0f) {
                        acc /= scale2;
                    }
                    if (ViewRootImpl.DEBUG_TRACKBALL) {
                        Log.v(ViewRootImpl.TAG, axis + " deccelerate: off=" + off + " normTime=" + normTime + " delta=" + delta + " scale=" + scale2 + " acc=" + acc);
                    }
                    this.acceleration = acc > 1.0f ? acc : 1.0f;
                }
            }
            this.position += off;
            return Math.abs(this.position);
        }

        int generate() {
            int movement = 0;
            this.nonAccelMovement = 0;
            while (true) {
                int dir = this.position >= 0.0f ? 1 : -1;
                switch (this.step) {
                    case 0:
                        if (Math.abs(this.position) < 0.5f) {
                            return movement;
                        }
                        movement += dir;
                        this.nonAccelMovement += dir;
                        this.step = 1;
                        break;
                    case 1:
                        if (Math.abs(this.position) < 2.0f) {
                            return movement;
                        }
                        movement += dir;
                        this.nonAccelMovement += dir;
                        this.position -= dir * 2.0f;
                        this.step = 2;
                        break;
                    default:
                        if (Math.abs(this.position) < 1.0f) {
                            return movement;
                        }
                        movement += dir;
                        this.position -= dir * 1.0f;
                        float acc = this.acceleration * 1.1f;
                        this.acceleration = acc < MAX_ACCELERATION ? acc : this.acceleration;
                        break;
                }
            }
        }
    }

    final class SyntheticJoystickHandler extends Handler {
        private static final int MSG_ENQUEUE_X_AXIS_KEY_REPEAT = 1;
        private static final int MSG_ENQUEUE_Y_AXIS_KEY_REPEAT = 2;
        private final SparseArray<KeyEvent> mDeviceKeyEvents;
        private final JoystickAxesState mJoystickAxesState;

        public SyntheticJoystickHandler() {
            super(true);
            this.mJoystickAxesState = new JoystickAxesState();
            this.mDeviceKeyEvents = new SparseArray<>();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                case 2:
                    if (ViewRootImpl.this.mAttachInfo.mHasWindowFocus) {
                        KeyEvent oldEvent = (KeyEvent) msg.obj;
                        KeyEvent e = KeyEvent.changeTimeRepeat(oldEvent, SystemClock.uptimeMillis(), oldEvent.getRepeatCount() + 1);
                        ViewRootImpl.this.enqueueInputEvent(e);
                        Message m = obtainMessage(msg.what, e);
                        m.setAsynchronous(true);
                        sendMessageDelayed(m, ViewConfiguration.getKeyRepeatDelay());
                        break;
                    }
                    break;
            }
        }

        public void process(MotionEvent event) {
            switch (event.getActionMasked()) {
                case 2:
                    update(event);
                    break;
                case 3:
                    cancel();
                    break;
                default:
                    Log.w(ViewRootImpl.this.mTag, "Unexpected action: " + event.getActionMasked());
                    break;
            }
        }

        public void cancel() {
            removeMessages(1);
            removeMessages(2);
            for (int i = 0; i < this.mDeviceKeyEvents.size(); i++) {
                KeyEvent keyEvent = this.mDeviceKeyEvents.valueAt(i);
                if (keyEvent != null) {
                    ViewRootImpl.this.enqueueInputEvent(KeyEvent.changeTimeRepeat(keyEvent, SystemClock.uptimeMillis(), 0));
                }
            }
            this.mDeviceKeyEvents.clear();
            this.mJoystickAxesState.resetState();
        }

        private void update(MotionEvent event) {
            int historySize = event.getHistorySize();
            for (int h = 0; h < historySize; h++) {
                long time = event.getHistoricalEventTime(h);
                this.mJoystickAxesState.updateStateForAxis(event, time, 0, event.getHistoricalAxisValue(0, 0, h));
                this.mJoystickAxesState.updateStateForAxis(event, time, 1, event.getHistoricalAxisValue(1, 0, h));
                this.mJoystickAxesState.updateStateForAxis(event, time, 15, event.getHistoricalAxisValue(15, 0, h));
                this.mJoystickAxesState.updateStateForAxis(event, time, 16, event.getHistoricalAxisValue(16, 0, h));
            }
            long time2 = event.getEventTime();
            this.mJoystickAxesState.updateStateForAxis(event, time2, 0, event.getAxisValue(0));
            this.mJoystickAxesState.updateStateForAxis(event, time2, 1, event.getAxisValue(1));
            this.mJoystickAxesState.updateStateForAxis(event, time2, 15, event.getAxisValue(15));
            this.mJoystickAxesState.updateStateForAxis(event, time2, 16, event.getAxisValue(16));
        }

        final class JoystickAxesState {
            private static final int STATE_DOWN_OR_RIGHT = 1;
            private static final int STATE_NEUTRAL = 0;
            private static final int STATE_UP_OR_LEFT = -1;
            final int[] mAxisStatesHat = {0, 0};
            final int[] mAxisStatesStick = {0, 0};

            JoystickAxesState() {
            }

            void resetState() {
                this.mAxisStatesHat[0] = 0;
                this.mAxisStatesHat[1] = 0;
                this.mAxisStatesStick[0] = 0;
                this.mAxisStatesStick[1] = 0;
            }

            void updateStateForAxis(MotionEvent event, long time, int axis, float value) {
                int axisStateIndex;
                int repeatMessage;
                int currentState;
                int keyCode;
                if (isXAxis(axis)) {
                    axisStateIndex = 0;
                    repeatMessage = 1;
                } else if (!isYAxis(axis)) {
                    Log.e(ViewRootImpl.this.mTag, "Unexpected axis " + axis + " in updateStateForAxis!");
                    return;
                } else {
                    axisStateIndex = 1;
                    repeatMessage = 2;
                }
                int newState = joystickAxisValueToState(value);
                if (axis == 0 || axis == 1) {
                    currentState = this.mAxisStatesStick[axisStateIndex];
                } else {
                    currentState = this.mAxisStatesHat[axisStateIndex];
                }
                if (currentState == newState) {
                    return;
                }
                int metaState = event.getMetaState();
                int deviceId = event.getDeviceId();
                int source = event.getSource();
                if (currentState == 1 || currentState == -1) {
                    int keyCode2 = joystickAxisAndStateToKeycode(axis, currentState);
                    if (keyCode2 != 0) {
                        ViewRootImpl.this.enqueueInputEvent(new KeyEvent(time, time, 1, keyCode2, 0, metaState, deviceId, 0, 1024, source));
                        deviceId = deviceId;
                        SyntheticJoystickHandler.this.mDeviceKeyEvents.put(deviceId, null);
                    }
                    SyntheticJoystickHandler.this.removeMessages(repeatMessage);
                }
                if ((newState == 1 || newState == -1) && (keyCode = joystickAxisAndStateToKeycode(axis, newState)) != 0) {
                    int deviceId2 = deviceId;
                    KeyEvent keyEvent = new KeyEvent(time, time, 0, keyCode, 0, metaState, deviceId2, 0, 1024, source);
                    ViewRootImpl.this.enqueueInputEvent(keyEvent);
                    Message m = SyntheticJoystickHandler.this.obtainMessage(repeatMessage, keyEvent);
                    m.setAsynchronous(true);
                    SyntheticJoystickHandler.this.sendMessageDelayed(m, ViewConfiguration.getKeyRepeatTimeout());
                    SyntheticJoystickHandler.this.mDeviceKeyEvents.put(deviceId2, new KeyEvent(time, time, 1, keyCode, 0, metaState, deviceId2, 0, 1056, source));
                }
                if (axis == 0 || axis == 1) {
                    this.mAxisStatesStick[axisStateIndex] = newState;
                } else {
                    this.mAxisStatesHat[axisStateIndex] = newState;
                }
            }

            private boolean isXAxis(int axis) {
                return axis == 0 || axis == 15;
            }

            private boolean isYAxis(int axis) {
                return axis == 1 || axis == 16;
            }

            private int joystickAxisAndStateToKeycode(int axis, int state) {
                if (isXAxis(axis) && state == -1) {
                    return 21;
                }
                if (isXAxis(axis) && state == 1) {
                    return 22;
                }
                if (isYAxis(axis) && state == -1) {
                    return 19;
                }
                if (isYAxis(axis) && state == 1) {
                    return 20;
                }
                Log.e(ViewRootImpl.this.mTag, "Unknown axis " + axis + " or direction " + state);
                return 0;
            }

            private int joystickAxisValueToState(float value) {
                if (value >= 0.5f) {
                    return 1;
                }
                if (value <= -0.5f) {
                    return -1;
                }
                return 0;
            }
        }
    }

    final class SyntheticTouchNavigationHandler extends Handler {
        private static final String LOCAL_TAG = "SyntheticTouchNavigationHandler";
        private int mCurrentDeviceId;
        private int mCurrentSource;
        private final GestureDetector mGestureDetector;
        private int mPendingKeyMetaState;

        SyntheticTouchNavigationHandler() {
            super(true);
            this.mCurrentDeviceId = -1;
            int gestureDetectorVelocityStrategy = android.companion.virtual.flags.Flags.impulseVelocityStrategyForTouchNavigation() ? 0 : -1;
            this.mGestureDetector = new GestureDetector(ViewRootImpl.this.mContext, new GestureDetector.OnGestureListener() { // from class: android.view.ViewRootImpl.SyntheticTouchNavigationHandler.1
                final /* synthetic */ ViewRootImpl val$this$0;

                AnonymousClass1(ViewRootImpl viewRootImpl) {
                    viewRootImpl = viewRootImpl;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onDown(MotionEvent e) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public void onShowPress(MotionEvent e) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(MotionEvent e) {
                    SyntheticTouchNavigationHandler.this.dispatchTap(e.getEventTime());
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent e) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                    SyntheticTouchNavigationHandler.this.dispatchFling(velocityX, velocityY, e2.getEventTime());
                    return true;
                }
            }, (Handler) null, gestureDetectorVelocityStrategy);
        }

        /* renamed from: android.view.ViewRootImpl$SyntheticTouchNavigationHandler$1 */
        class AnonymousClass1 implements GestureDetector.OnGestureListener {
            final /* synthetic */ ViewRootImpl val$this$0;

            AnonymousClass1(ViewRootImpl viewRootImpl) {
                viewRootImpl = viewRootImpl;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent e) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent e) {
                SyntheticTouchNavigationHandler.this.dispatchTap(e.getEventTime());
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent e) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                SyntheticTouchNavigationHandler.this.dispatchFling(velocityX, velocityY, e2.getEventTime());
                return true;
            }
        }

        public void process(MotionEvent event) {
            if (event.getDevice() == null) {
                if (ViewRootImpl.DEBUG_TOUCH_NAVIGATION) {
                    Log.d(LOCAL_TAG, "Current device not supported so motion event is not processed");
                    return;
                }
                return;
            }
            this.mPendingKeyMetaState = event.getMetaState();
            int deviceId = event.getDeviceId();
            int source = event.getSource();
            if (this.mCurrentDeviceId != deviceId || this.mCurrentSource != source) {
                this.mCurrentDeviceId = deviceId;
                this.mCurrentSource = source;
            }
            this.mGestureDetector.onTouchEvent(event);
        }

        public void dispatchTap(long time) {
            dispatchEvent(time, 23);
        }

        public void dispatchFling(float x, float y, long time) {
            if (Math.abs(x) > Math.abs(y)) {
                dispatchEvent(time, x > 0.0f ? 22 : 21);
            } else {
                dispatchEvent(time, y > 0.0f ? 20 : 19);
            }
        }

        private void dispatchEvent(long time, int keyCode) {
            if (ViewRootImpl.DEBUG_TOUCH_NAVIGATION) {
                Log.d(LOCAL_TAG, "Dispatching DPAD events DOWN and UP with keycode " + keyCode);
            }
            ViewRootImpl.this.enqueueInputEvent(new KeyEvent(time, time, 0, keyCode, 0, this.mPendingKeyMetaState, this.mCurrentDeviceId, 0, 1024, this.mCurrentSource));
            ViewRootImpl.this.enqueueInputEvent(new KeyEvent(time, time, 1, keyCode, 0, this.mPendingKeyMetaState, this.mCurrentDeviceId, 0, 1024, this.mCurrentSource));
        }
    }

    final class SyntheticKeyboardHandler {
        SyntheticKeyboardHandler() {
        }

        public void process(KeyEvent event) {
            if ((event.getFlags() & 1024) != 0) {
                return;
            }
            KeyCharacterMap kcm = event.getKeyCharacterMap();
            int keyCode = event.getKeyCode();
            int metaState = event.getMetaState();
            KeyCharacterMap.FallbackAction fallbackAction = kcm.getFallbackAction(keyCode, metaState);
            if (fallbackAction != null) {
                int flags = event.getFlags() | 1024;
                KeyEvent fallbackEvent = KeyEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), fallbackAction.keyCode, event.getRepeatCount(), fallbackAction.metaState, event.getDeviceId(), event.getScanCode(), flags, event.getSource(), null);
                fallbackAction.recycle();
                ViewRootImpl.this.enqueueInputEvent(fallbackEvent);
            }
        }
    }

    private static boolean isNavigationKey(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 61:
            case 62:
            case 66:
            case 92:
            case 93:
            case 122:
            case 123:
                return true;
            default:
                return false;
        }
    }

    private static boolean isTypingKey(KeyEvent keyEvent) {
        return keyEvent.getUnicodeChar() > 0;
    }

    public boolean checkForLeavingTouchModeAndConsume(KeyEvent event) {
        if (!this.mAttachInfo.mInTouchMode) {
            return false;
        }
        int action = event.getAction();
        if ((action != 0 && action != 2) || (event.getFlags() & 4) != 0) {
            return false;
        }
        if (event.hasNoModifiers() && isNavigationKey(event)) {
            return ensureTouchMode(false);
        }
        if (!isTypingKey(event)) {
            return false;
        }
        ensureTouchMode(false);
        return false;
    }

    void setLocalDragState(Object obj) {
        this.mLocalDragState = obj;
    }

    public void handleDragEvent(DragEvent event) {
        if (this.mView != null && this.mAdded) {
            int what = event.mAction;
            if (what == 1) {
                this.mCurrentDragView = null;
                this.mDragDescription = event.mClipDescription;
                if (this.mStartedDragViewForA11y != null) {
                    this.mStartedDragViewForA11y.sendWindowContentChangedAccessibilityEvent(128);
                }
            } else {
                if (what == 4) {
                    this.mDragDescription = null;
                }
                event.mClipDescription = this.mDragDescription;
            }
            if (what == 6) {
                if (View.sCascadedDragDrop) {
                    this.mView.dispatchDragEnterExitInPreN(event);
                }
                setDragFocus(null, event);
            } else {
                if (what == 2 || what == 3) {
                    this.mDragPoint.set(event.mX, event.mY);
                    if (this.mTranslator != null) {
                        this.mTranslator.translatePointInScreenToAppWindow(this.mDragPoint);
                    }
                    if (this.mCurScrollY != 0) {
                        this.mDragPoint.offset(0.0f, this.mCurScrollY);
                    }
                    event.mX = this.mDragPoint.x;
                    event.mY = this.mDragPoint.y;
                }
                View prevDragView = this.mCurrentDragView;
                if (what == 3 && event.mClipData != null) {
                    event.mClipData.prepareToEnterProcess(this.mView.getContext().getAttributionSource());
                }
                boolean result = this.mView.dispatchDragEvent(event);
                VivoCastAppManager.getInstance().notifyDragResult(what, result, this.mWindowAttributes.packageName);
                if (N_ENABLE && what == 2) {
                    try {
                        this.mDroppable = result;
                        this.mWindowSession.notifyVirtualDropResult(result, this.mFirstDrag, this.mWindow);
                    } catch (RemoteException e) {
                        Slog.e(this.mTag, "Unable to note VirtualDropResult.");
                    }
                    this.mFirstDrag = false;
                }
                if (what == 2 && !event.mEventHandlerWasCalled) {
                    setDragFocus(null, event);
                }
                if (DEBUG_VIEWDRAG) {
                    Slog.i(this.mTag, "handleDragEvent  result=" + result + " what=" + what + " prevDragView=" + prevDragView + " mCurrentDragView=" + this.mCurrentDragView + " mView=" + this.mView);
                }
                if (prevDragView != this.mCurrentDragView) {
                    if (prevDragView != null) {
                        try {
                            this.mWindowSession.dragRecipientExited(this.mWindow);
                        } catch (RemoteException e2) {
                            Slog.e(this.mTag, "Unable to note drag target change");
                        }
                    }
                    if (this.mCurrentDragView != null) {
                        this.mWindowSession.dragRecipientEntered(this.mWindow);
                    }
                }
                if (what == 3) {
                    try {
                        Log.i(this.mTag, "Reporting drop result: " + result);
                        this.mFirstDrag = true;
                        if (N_ENABLE && !result && (!this.mDroppable || "com.vivo.ai.copilot".equals(this.mContext.getPackageName()))) {
                            Slog.i(this.mTag, "handleDragEvent before trigShareOrShopIfNeed");
                            String activityName = getActivityIfHas(this.mContext);
                            this.mWindowSession.trigShareOrShopIfNeed(this.mContext.getPackageName(), activityName, event, this.mWindow);
                            this.mDroppable = true;
                        }
                        this.mWindowSession.reportDropResult(this.mWindow, result);
                    } catch (RemoteException e3) {
                        Log.e(this.mTag, "Unable to report drop result");
                    }
                }
                if (what == 4) {
                    if (this.mStartedDragViewForA11y != null) {
                        if (!event.getResult()) {
                            this.mStartedDragViewForA11y.sendWindowContentChangedAccessibilityEvent(512);
                        }
                        this.mStartedDragViewForA11y.setAccessibilityDragStarted(false);
                    }
                    this.mStartedDragViewForA11y = null;
                    this.mCurrentDragView = null;
                    setLocalDragState(null);
                    this.mAttachInfo.mDragToken = null;
                    if (this.mAttachInfo.mDragSurface != null) {
                        this.mAttachInfo.mDragSurface.release();
                        this.mAttachInfo.mDragSurface = null;
                    }
                    if (this.mAttachInfo.mDragData != null) {
                        View.cleanUpPendingIntents(this.mAttachInfo.mDragData);
                        this.mAttachInfo.mDragData = null;
                    }
                }
            }
        }
        event.recycle();
    }

    private void checkViewHandledDrop(DragEvent event, IWindow win) {
        if (this.mView == null) {
            Slog.d(TAG, "mView is null.");
            return;
        }
        float x = event.mX;
        float y = event.mY;
        DragEvent event2 = DragEvent.obtain(2, x, y, 0.0f, 0.0f, 0, null, null, null, null, null, true);
        boolean result = this.mView.dispatchDragEvent(event2);
        this.mDroppable = result;
        try {
            this.mWindowSession.notifyVirtualDropResult(result, this.mFirstDrag, win);
        } catch (RemoteException e) {
            Slog.e(this.mTag, "Unable to note VirtualDropResult.");
            this.mFirstDrag = false;
        }
        this.mFirstDrag = false;
    }

    String getActivityIfHas(Context context) {
        return null;
    }

    public void onWindowTitleChanged() {
        this.mAttachInfo.mForceReportNewAttributes = true;
    }

    public void handleDispatchWindowShown() {
        this.mAttachInfo.mTreeObserver.dispatchOnWindowShown();
    }

    public void handleRequestKeyboardShortcuts(IResultReceiver receiver, int deviceId) {
        Bundle data = new Bundle();
        ArrayList<KeyboardShortcutGroup> list = new ArrayList<>();
        if (this.mView != null) {
            this.mView.requestKeyboardShortcuts(list, deviceId);
        }
        int numGroups = list.size();
        for (int i = 0; i < numGroups; i++) {
            KeyboardShortcutGroup group = list.get(i);
            group.setPackageName(this.mBasePackageName);
        }
        data.putParcelableArrayList(WindowManager.PARCEL_KEY_SHORTCUTS_ARRAY, list);
        try {
            receiver.send(0, data);
        } catch (RemoteException e) {
        }
    }

    public void getLastTouchPoint(Point outLocation) {
        outLocation.x = (int) this.mLastTouchPoint.x;
        outLocation.y = (int) this.mLastTouchPoint.y;
    }

    public int getLastTouchSource() {
        return this.mLastTouchSource;
    }

    public int getLastTouchDeviceId() {
        return this.mLastTouchDeviceId;
    }

    public int getLastTouchPointerId() {
        return this.mLastTouchPointerId;
    }

    public int getLastClickToolType() {
        return this.mLastClickToolType;
    }

    public void setDragFocus(View newDragTarget, DragEvent event) {
        if (this.mCurrentDragView != newDragTarget && !View.sCascadedDragDrop) {
            float tx = event.mX;
            float ty = event.mY;
            int action = event.mAction;
            ClipData td = event.mClipData;
            event.mX = 0.0f;
            event.mY = 0.0f;
            event.mClipData = null;
            if (this.mCurrentDragView != null) {
                event.mAction = 6;
                this.mCurrentDragView.callDragEventHandler(event);
            }
            if (newDragTarget != null) {
                event.mAction = 5;
                newDragTarget.callDragEventHandler(event);
            }
            event.mAction = action;
            event.mX = tx;
            event.mY = ty;
            event.mClipData = td;
        }
        this.mCurrentDragView = newDragTarget;
    }

    void setDragStartedViewForAccessibility(View view) {
        if (this.mStartedDragViewForA11y == null) {
            this.mStartedDragViewForA11y = view;
        }
    }

    public AudioManager getAudioManager() {
        if (this.mView == null) {
            throw new IllegalStateException("getAudioManager called when there is no mView");
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) this.mView.getContext().getSystemService("audio");
            this.mFastScrollSoundEffectsEnabled = this.mAudioManager.areNavigationRepeatSoundEffectsEnabled();
        }
        return this.mAudioManager;
    }

    public AutofillManager getAutofillManager() {
        if (this.mView instanceof ViewGroup) {
            ViewGroup decorView = (ViewGroup) this.mView;
            if (decorView.getChildCount() > 0) {
                return (AutofillManager) decorView.getChildAt(0).getContext().getSystemService(AutofillManager.class);
            }
            return null;
        }
        return null;
    }

    public boolean isAutofillUiShowing() {
        AutofillManager afm = getAutofillManager();
        if (afm == null) {
            return false;
        }
        return afm.isAutofillUiShowing();
    }

    public AccessibilityInteractionController getAccessibilityInteractionController() {
        if (this.mView == null) {
            throw new IllegalStateException("getAccessibilityInteractionController called when there is no mView");
        }
        if (this.mAccessibilityInteractionController == null) {
            this.mAccessibilityInteractionController = new AccessibilityInteractionController(this);
        }
        return this.mAccessibilityInteractionController;
    }

    private boolean skipRelayoutAyncForMultiWindow(WindowConfiguration winConfig) {
        int windowMode = winConfig.getWindowingMode();
        if ("CaptionFloatView".equals(this.mWindowAttributes.getTitle()) && windowMode == 6) {
            return true;
        }
        return (windowMode == 6 || WindowConfiguration.isVivoFreeformWindowingMode(windowMode) || windowMode == 90) && !(this.mContext instanceof Activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:315:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0650 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x06c9 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0715  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int relayoutWindow(android.view.WindowManager.LayoutParams r40, int r41, boolean r42) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 1824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.relayoutWindow(android.view.WindowManager$LayoutParams, int, boolean):int");
    }

    private boolean isEmbeddingScene(WindowConfiguration windowConfiguration) {
        if (!"com.alibaba.android.rimet".equals(this.mContext.getPackageName())) {
            return false;
        }
        return windowConfiguration.isEmbedding();
    }

    private void updateOpacity(WindowManager.LayoutParams params, boolean dragResizing, boolean forceUpdate) {
        boolean opaque = false;
        if (!PixelFormat.formatHasAlpha(params.format) && params.surfaceInsets.left == 0 && params.surfaceInsets.top == 0 && params.surfaceInsets.right == 0 && params.surfaceInsets.bottom == 0 && !dragResizing) {
            opaque = true;
        }
        if (!forceUpdate && this.mIsSurfaceOpaque == opaque) {
            return;
        }
        ThreadedRenderer renderer = this.mAttachInfo.mThreadedRenderer;
        if (renderer != null && renderer.rendererOwnsSurfaceControlOpacity()) {
            opaque = renderer.setSurfaceControlOpaque(opaque);
        } else {
            this.mTransaction.setOpaque(this.mSurfaceControl, opaque).apply();
        }
        this.mIsSurfaceOpaque = opaque;
    }

    public void setFrame(Rect frame, boolean withinRelayout) {
        Rect maxBounds;
        this.mWinFrame.set(frame);
        if (withinRelayout) {
            this.mLastLayoutFrame.set(frame);
        }
        WindowConfiguration winConfig = getCompatWindowConfiguration();
        Rect rect = this.mPendingBackDropFrame;
        if (this.mPendingDragResizing && !winConfig.useWindowFrameForBackdrop()) {
            maxBounds = winConfig.getMaxBounds();
        } else {
            maxBounds = frame;
        }
        rect.set(maxBounds);
        this.mPendingBackDropFrame.offsetTo(0, 0);
        Rect tempFrame = frame;
        if (this.mVivoGfxDisplayManager != null && this.mVivoGfxDisplayManager.getScaleAppInfo() > 1.0f) {
            tempFrame = this.mVivoGfxDisplayManager.updateFrame(frame);
        }
        this.mInsetsController.onFrameChanged(this.mOverrideInsetsFrame != null ? this.mOverrideInsetsFrame : tempFrame);
    }

    void setOverrideInsetsFrame(Rect frame) {
        this.mOverrideInsetsFrame = new Rect(frame);
        this.mInsetsController.onFrameChanged(this.mOverrideInsetsFrame);
    }

    void getDisplayFrame(Rect outFrame) {
        outFrame.set(this.mTmpFrames.displayFrame);
        applyViewBoundsSandboxingIfNeeded(outFrame);
    }

    void getWindowVisibleDisplayFrame(Rect outFrame) {
        outFrame.set(this.mTmpFrames.displayFrame);
        Rect insets = this.mAttachInfo.mVisibleInsets;
        outFrame.left += insets.left;
        outFrame.top += insets.top;
        outFrame.right -= insets.right;
        outFrame.bottom -= insets.bottom;
        applyViewBoundsSandboxingIfNeeded(outFrame);
    }

    void applyViewBoundsSandboxingIfNeeded(Rect inOutRect) {
        if (this.mViewBoundsSandboxingEnabled) {
            Rect bounds = getConfiguration().windowConfiguration.getBounds();
            inOutRect.offset(-bounds.left, -bounds.top);
        }
    }

    public void applyViewLocationSandboxingIfNeeded(int[] outLocation) {
        if (this.mViewBoundsSandboxingEnabled) {
            Rect bounds = getConfiguration().windowConfiguration.getBounds();
            outLocation[0] = outLocation[0] - bounds.left;
            outLocation[1] = outLocation[1] - bounds.top;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean getViewBoundsSandboxingEnabled() {
        /*
            r4 = this;
            boolean r0 = android.app.ActivityThread.isSystem()
            r1 = 0
            if (r0 != 0) goto L39
            r2 = 237531167(0xe28701f, double:1.173559894E-315)
            boolean r0 = android.app.compat.CompatChanges.isChangeEnabled(r2)
            if (r0 != 0) goto L11
            goto L39
        L11:
            r0 = 1
            android.content.Context r2 = r4.mContext     // Catch: java.lang.RuntimeException -> L37
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.RuntimeException -> L37
            java.lang.String r3 = "android.window.PROPERTY_COMPAT_ALLOW_SANDBOXING_VIEW_BOUNDS_APIS"
            java.util.List r2 = r2.queryApplicationProperty(r3)     // Catch: java.lang.RuntimeException -> L37
            boolean r3 = r2.isEmpty()     // Catch: java.lang.RuntimeException -> L37
            if (r3 != 0) goto L32
            java.lang.Object r3 = r2.get(r1)     // Catch: java.lang.RuntimeException -> L37
            android.content.pm.PackageManager$Property r3 = (android.content.pm.PackageManager.Property) r3     // Catch: java.lang.RuntimeException -> L37
            boolean r3 = r3.getBoolean()     // Catch: java.lang.RuntimeException -> L37
            if (r3 != 0) goto L32
            r3 = r0
            goto L33
        L32:
            r3 = r1
        L33:
            if (r3 == 0) goto L36
            return r1
        L36:
            goto L38
        L37:
            r1 = move-exception
        L38:
            return r0
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.getViewBoundsSandboxingEnabled():boolean");
    }

    @Override // android.view.View.AttachInfo.Callbacks
    public void playSoundEffect(int effectId) {
        if ((this.mDisplay.getFlags() & 1024) != 0) {
            return;
        }
        checkThread();
        try {
            AudioManager audioManager = getAudioManager();
            if (this.mFastScrollSoundEffectsEnabled && SoundEffectConstants.isNavigationRepeat(effectId)) {
                audioManager.playSoundEffect(SoundEffectConstants.nextNavigationRepeatSoundEffectId());
                return;
            }
            switch (effectId) {
                case 0:
                    audioManager.playSoundEffect(0);
                    return;
                case 1:
                case 5:
                    audioManager.playSoundEffect(3);
                    return;
                case 2:
                case 6:
                    audioManager.playSoundEffect(1);
                    return;
                case 3:
                case 7:
                    audioManager.playSoundEffect(4);
                    return;
                case 4:
                case 8:
                    audioManager.playSoundEffect(2);
                    return;
                default:
                    throw new IllegalArgumentException("unknown effect id " + effectId + " not defined in " + SoundEffectConstants.class.getCanonicalName());
            }
        } catch (IllegalStateException e) {
            Log.e(this.mTag, "FATAL EXCEPTION when attempting to play sound effect: " + e);
            e.printStackTrace();
        }
    }

    @Override // android.view.View.AttachInfo.Callbacks
    public boolean performHapticFeedback(int effectId, boolean always, boolean fromIme) {
        if ((this.mDisplay.getFlags() & 1024) != 0) {
            return false;
        }
        try {
            this.mWindowSession.performHapticFeedbackAsync(effectId, always, fromIme);
            return true;
        } catch (RemoteException e) {
            return false;
        }
    }

    @Override // android.view.ViewParent
    public View focusSearch(View focused, int direction) {
        checkThread();
        if (!(this.mView instanceof ViewGroup)) {
            return null;
        }
        return FocusFinder.getInstance().findNextFocus((ViewGroup) this.mView, focused, direction);
    }

    @Override // android.view.ViewParent
    public View keyboardNavigationClusterSearch(View currentCluster, int direction) {
        checkThread();
        return FocusFinder.getInstance().findNextKeyboardNavigationCluster(this.mView, currentCluster, direction);
    }

    public void debug() {
        this.mView.debug();
    }

    public void dumpDebug(ProtoOutputStream proto, long fieldId) {
        long token = proto.start(fieldId);
        proto.write(1138166333441L, Objects.toString(this.mView));
        proto.write(1120986464258L, this.mDisplay.getDisplayId());
        proto.write(1133871366147L, this.mAppVisible);
        proto.write(1120986464261L, this.mHeight);
        proto.write(1120986464260L, this.mWidth);
        proto.write(1133871366150L, this.mIsAnimating);
        this.mVisRect.dumpDebug(proto, 1146756268039L);
        proto.write(1133871366152L, this.mIsDrawing);
        proto.write(1133871366153L, this.mAdded);
        this.mWinFrame.dumpDebug(proto, 1146756268042L);
        proto.write(1138166333452L, Objects.toString(this.mLastWindowInsets));
        proto.write(1138166333453L, InputMethodDebug.softInputModeToString(this.mSoftInputMode));
        proto.write(1120986464270L, this.mScrollY);
        proto.write(1120986464271L, this.mCurScrollY);
        proto.write(1133871366160L, this.mRemoved);
        this.mWindowAttributes.dumpDebug(proto, 1146756268049L);
        proto.end(token);
        this.mInsetsController.dumpDebug(proto, 1146756268036L);
        this.mImeFocusController.dumpDebug(proto, 1146756268039L);
    }

    public void dump(String prefix, PrintWriter writer) {
        String innerPrefix = prefix + "  ";
        writer.println(prefix + "ViewRoot:");
        writer.println(innerPrefix + "mAdded=" + this.mAdded);
        writer.println(innerPrefix + "mRemoved=" + this.mRemoved);
        writer.println(innerPrefix + "mStopped=" + this.mStopped);
        writer.println(innerPrefix + "mPausedForTransition=" + this.mPausedForTransition);
        writer.println(innerPrefix + "mConsumeBatchedInputScheduled=" + this.mConsumeBatchedInputScheduled);
        writer.println(innerPrefix + "mConsumeBatchedInputImmediatelyScheduled=" + this.mConsumeBatchedInputImmediatelyScheduled);
        writer.println(innerPrefix + "mPendingInputEventCount=" + this.mPendingInputEventCount);
        writer.println(innerPrefix + "mProcessInputEventsScheduled=" + this.mProcessInputEventsScheduled);
        writer.println(innerPrefix + "mTraversalScheduled=" + this.mTraversalScheduled);
        if (this.mTraversalScheduled) {
            writer.println(innerPrefix + " (barrier=" + this.mTraversalBarrier + NavigationBarInflaterView.KEY_CODE_END);
        }
        writer.println(innerPrefix + "mReportNextDraw=" + this.mReportNextDraw);
        if (this.mReportNextDraw) {
            writer.println(innerPrefix + " (reason=" + this.mLastReportNextDrawReason + NavigationBarInflaterView.KEY_CODE_END);
        }
        if (this.mLastPerformTraversalsSkipDrawReason != null) {
            writer.println(innerPrefix + "mLastPerformTraversalsFailedReason=" + this.mLastPerformTraversalsSkipDrawReason);
        }
        if (this.mLastPerformDrawSkippedReason != null) {
            writer.println(innerPrefix + "mLastPerformDrawFailedReason=" + this.mLastPerformDrawSkippedReason);
        }
        if (this.mWmsRequestSyncGroupState != 0) {
            writer.println(innerPrefix + "mWmsRequestSyncGroupState=" + this.mWmsRequestSyncGroupState);
        }
        writer.println(innerPrefix + "mLastReportedMergedConfiguration=" + this.mLastReportedMergedConfiguration);
        writer.println(innerPrefix + "mLastConfigurationFromResources=" + this.mLastConfigurationFromResources);
        if (this.mLastReportedActivityWindowInfo != null) {
            writer.println(innerPrefix + "mLastReportedActivityWindowInfo=" + this.mLastReportedActivityWindowInfo);
        }
        writer.println(innerPrefix + "mIsAmbientMode=" + this.mIsAmbientMode);
        writer.println(innerPrefix + "mUnbufferedInputSource=" + Integer.toHexString(this.mUnbufferedInputSource));
        if (this.mAttachInfo != null) {
            writer.print(innerPrefix + "mAttachInfo= ");
            this.mAttachInfo.dump(innerPrefix, writer);
        } else {
            writer.println(innerPrefix + "mAttachInfo=<null>");
        }
        this.mFirstInputStage.dump(innerPrefix, writer);
        if (this.mInputEventReceiver != null) {
            this.mInputEventReceiver.dump(innerPrefix, writer);
        }
        this.mChoreographer.dump(prefix, writer);
        this.mInsetsController.dump(prefix, writer);
        this.mOnBackInvokedDispatcher.dump(prefix, writer);
        this.mImeBackAnimationController.dump(prefix, writer);
        writer.println(prefix + "View Hierarchy:");
        dumpViewHierarchy(innerPrefix, writer, this.mView);
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.dump(prefix, writer);
        }
    }

    void dumpViewHierarchy(String prefix, PrintWriter writer, View view) {
        ViewGroup grp;
        int N;
        writer.print(prefix);
        if (view == null) {
            writer.println("null");
            return;
        }
        writer.println(view.toString());
        if (!(view instanceof ViewGroup) || (N = (grp = (ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        String prefix2 = prefix + "  ";
        for (int i = 0; i < N; i++) {
            dumpViewHierarchy(prefix2, writer, grp.getChildAt(i));
        }
    }

    static final class GfxInfo {
        public long renderNodeMemoryAllocated;
        public long renderNodeMemoryUsage;
        public int viewCount;

        GfxInfo() {
        }

        void add(GfxInfo other) {
            this.viewCount += other.viewCount;
            this.renderNodeMemoryUsage += other.renderNodeMemoryUsage;
            this.renderNodeMemoryAllocated += other.renderNodeMemoryAllocated;
        }
    }

    GfxInfo getGfxInfo() {
        GfxInfo info = new GfxInfo();
        if (this.mView != null) {
            appendGfxInfo(this.mView, info);
        }
        return info;
    }

    private static void computeRenderNodeUsage(RenderNode node, GfxInfo info) {
        if (node == null) {
            return;
        }
        info.renderNodeMemoryUsage += node.computeApproximateMemoryUsage();
        info.renderNodeMemoryAllocated += node.computeApproximateMemoryAllocated();
    }

    private static void appendGfxInfo(View view, GfxInfo info) {
        info.viewCount++;
        computeRenderNodeUsage(view.mRenderNode, info);
        computeRenderNodeUsage(view.mBackgroundRenderNode, info);
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            int count = group.getChildCount();
            for (int i = 0; i < count; i++) {
                appendGfxInfo(group.getChildAt(i), info);
            }
        }
    }

    boolean die(boolean immediate) {
        if (immediate && !this.mIsInTraversal) {
            doDie();
            return false;
        }
        if (!this.mIsDrawing) {
            destroyHardwareRenderer();
        } else {
            Log.e(this.mTag, "Attempting to destroy the window while drawing!\n  window=" + this + ", title=" + ((Object) this.mWindowAttributes.getTitle()));
        }
        this.mHandler.sendEmptyMessage(3);
        return true;
    }

    void doDie() {
        checkThread();
        if (LOCAL_LOGV) {
            Log.v(this.mTag, "DIE in " + this + " of " + this.mSurface);
        }
        synchronized (this) {
            if (this.mRemoved) {
                return;
            }
            this.mRemoved = true;
            this.mOnBackInvokedDispatcher.detachFromWindow();
            removeVrrMessages();
            if (this.mAdded) {
                dispatchDetachedFromWindow();
            }
            if (this.mAdded && !this.mFirst) {
                destroyHardwareRenderer();
                if (this.mView != null) {
                    int viewVisibility = this.mView.getVisibility();
                    boolean viewVisibilityChanged = this.mViewVisibility != viewVisibility;
                    if (this.mWindowAttributesChanged || viewVisibilityChanged) {
                        try {
                            if ((relayoutWindow(this.mWindowAttributes, viewVisibility, false) & 1) != 0) {
                                this.mWindowSession.finishDrawing(this.mWindow, null, Integer.MAX_VALUE);
                            }
                        } catch (RemoteException e) {
                        }
                    }
                    destroySurface();
                }
            }
            this.mInsetsController.onControlsChanged(null);
            synchronized (this.mWaitMsgControlsList) {
                if (!this.mWaitMsgControlsList.isEmpty()) {
                    for (int i = this.mWaitMsgControlsList.size() - 1; i >= 0; i--) {
                        InsetsSourceControl[] controls = this.mWaitMsgControlsList.get(i).get();
                        if (controls != null) {
                            for (InsetsSourceControl control : controls) {
                                if (control != null) {
                                    control.release(new InsetsController$$ExternalSyntheticLambda11());
                                }
                            }
                        }
                    }
                    this.mWaitMsgControlsList.clear();
                }
                if (this.mFirstWaitMsgControl != null) {
                    for (InsetsSourceControl control2 : this.mFirstWaitMsgControl) {
                        if (control2 != null) {
                            control2.release(new InsetsController$$ExternalSyntheticLambda11());
                        }
                    }
                    this.mFirstWaitMsgControl = null;
                }
            }
            this.mAdded = false;
            AnimationHandler.removeRequestor(this);
            handleSyncRequestWhenNoAsyncDraw(this.mActiveSurfaceSyncGroup, this.mHasPendingTransactions, this.mPendingTransaction, "shutting down VRI");
            WindowManagerGlobal.getInstance().doRemoveView(this);
            if (this.mSoftFPSManager != null) {
                this.mSoftFPSManager.onDestory();
            }
        }
    }

    public void requestUpdateConfiguration(Configuration config) {
        Message msg = this.mHandler.obtainMessage(18, config);
        this.mHandler.sendMessage(msg);
    }

    /* renamed from: android.view.ViewRootImpl$12 */
    class AnonymousClass12 implements Runnable {
        AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewRootImpl.this.mProfileRendering = SystemProperties.getBoolean(ViewRootImpl.PROPERTY_PROFILE_RENDERING, false);
            ViewRootImpl.this.profileRendering(ViewRootImpl.this.mAttachInfo.mHasWindowFocus);
            if (ViewRootImpl.this.mAttachInfo.mThreadedRenderer != null && ViewRootImpl.this.mAttachInfo.mThreadedRenderer.loadSystemProperties()) {
                ViewRootImpl.this.invalidate();
            }
            boolean layout = DisplayProperties.debug_layout().orElse(false).booleanValue();
            if (layout != ViewRootImpl.this.mAttachInfo.mDebugLayout) {
                ViewRootImpl.this.mAttachInfo.mDebugLayout = layout;
                if (!ViewRootImpl.this.mHandler.hasMessages(22)) {
                    ViewRootImpl.this.mHandler.sendEmptyMessageDelayed(22, 200L);
                }
            }
            boolean touchTst = SystemProperties.getBoolean(View.DEBUG_TOUCH_AREA_PROPERTY, false);
            if (touchTst != ViewRootImpl.this.mAttachInfo.mDebugTouchArea) {
                ViewRootImpl.this.mAttachInfo.mDebugTouchArea = touchTst;
                if (!ViewRootImpl.this.mHandler.hasMessages(22)) {
                    ViewRootImpl.this.mHandler.sendEmptyMessageDelayed(22, 200L);
                }
            }
        }
    }

    public void loadSystemProperties() {
        this.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl.12
            AnonymousClass12() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewRootImpl.this.mProfileRendering = SystemProperties.getBoolean(ViewRootImpl.PROPERTY_PROFILE_RENDERING, false);
                ViewRootImpl.this.profileRendering(ViewRootImpl.this.mAttachInfo.mHasWindowFocus);
                if (ViewRootImpl.this.mAttachInfo.mThreadedRenderer != null && ViewRootImpl.this.mAttachInfo.mThreadedRenderer.loadSystemProperties()) {
                    ViewRootImpl.this.invalidate();
                }
                boolean layout = DisplayProperties.debug_layout().orElse(false).booleanValue();
                if (layout != ViewRootImpl.this.mAttachInfo.mDebugLayout) {
                    ViewRootImpl.this.mAttachInfo.mDebugLayout = layout;
                    if (!ViewRootImpl.this.mHandler.hasMessages(22)) {
                        ViewRootImpl.this.mHandler.sendEmptyMessageDelayed(22, 200L);
                    }
                }
                boolean touchTst = SystemProperties.getBoolean(View.DEBUG_TOUCH_AREA_PROPERTY, false);
                if (touchTst != ViewRootImpl.this.mAttachInfo.mDebugTouchArea) {
                    ViewRootImpl.this.mAttachInfo.mDebugTouchArea = touchTst;
                    if (!ViewRootImpl.this.mHandler.hasMessages(22)) {
                        ViewRootImpl.this.mHandler.sendEmptyMessageDelayed(22, 200L);
                    }
                }
            }
        });
    }

    private void destroyHardwareRenderer() {
        ThreadedRenderer hardwareRenderer = this.mAttachInfo.mThreadedRenderer;
        this.mHdrRenderState.stopListening();
        if (hardwareRenderer != null) {
            if (this.mHardwareRendererObserver != null) {
                hardwareRenderer.removeObserver(this.mHardwareRendererObserver);
            }
            if (this.mView != null) {
                hardwareRenderer.destroyHardwareResources(this.mView);
            }
            hardwareRenderer.destroy();
            hardwareRenderer.setRequested(false);
            this.mAttachInfo.mThreadedRenderer = null;
            this.mAttachInfo.mHardwareAccelerated = false;
        }
    }

    public void dispatchResized(ClientWindowFrames clientWindowFrames, boolean z, MergedConfiguration mergedConfiguration, InsetsState insetsState, boolean z2, boolean z3, int i, int i2, boolean z4, ActivityWindowInfo activityWindowInfo) {
        Message messageObtainMessage = this.mHandler.obtainMessage(z ? 5 : 4);
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = clientWindowFrames;
        someArgsObtain.arg2 = mergedConfiguration;
        someArgsObtain.arg3 = insetsState;
        someArgsObtain.arg4 = activityWindowInfo;
        someArgsObtain.argi1 = z2 ? 1 : 0;
        someArgsObtain.argi2 = z3 ? 1 : 0;
        someArgsObtain.argi3 = i;
        someArgsObtain.argi4 = i2;
        someArgsObtain.argi5 = z4 ? 1 : 0;
        messageObtainMessage.obj = someArgsObtain;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void dispatchInsetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array activeControls) {
        SomeArgs args = SomeArgs.obtain();
        args.arg1 = insetsState;
        args.arg2 = activeControls;
        synchronized (this.mWaitMsgControlsList) {
            if (this.mWaitMsgControlsList.size() > 30) {
                this.mHandler.removeMessages(29);
                VLog.d(this.mTag, "mWaitMsgControlsList over 30, may be blocked, do clean.");
                if (this.mFirstWaitMsgControl == null) {
                    this.mFirstWaitMsgControl = this.mWaitMsgControlsList.get(0).get();
                    this.mWaitMsgControlsList.remove(0);
                }
                for (int i = this.mWaitMsgControlsList.size() - 1; i >= 0; i--) {
                    InsetsSourceControl[] controls = this.mWaitMsgControlsList.get(i).get();
                    if (controls != null) {
                        for (InsetsSourceControl control : controls) {
                            if (control != null) {
                                control.release(new InsetsController$$ExternalSyntheticLambda11());
                            }
                        }
                    }
                }
                this.mWaitMsgControlsList.clear();
            }
            this.mWaitMsgControlsList.add(activeControls);
        }
        this.mHandler.obtainMessage(29, args).sendToTarget();
    }

    public void showInsets(int i, boolean z, ImeTracker.Token token) {
        this.mHandler.obtainMessage(31, i, z ? 1 : 0, token).sendToTarget();
    }

    public void hideInsets(int i, boolean z, ImeTracker.Token token) {
        this.mHandler.obtainMessage(32, i, z ? 1 : 0, token).sendToTarget();
    }

    public void dispatchMoved(int newX, int newY) {
        if (DEBUG_LAYOUT) {
            Log.v(this.mTag, "Window moved " + this + ": newX=" + newX + " newY=" + newY);
        }
        if (this.mTranslator != null) {
            PointF point = new PointF(newX, newY);
            this.mTranslator.translatePointInScreenToAppWindow(point);
            newX = (int) (point.x + 0.5d);
            newY = (int) (point.y + 0.5d);
        }
        Message msg = this.mHandler.obtainMessage(23, newX, newY);
        this.mHandler.sendMessage(msg);
    }

    private static final class QueuedInputEvent {
        public static final int FLAG_DEFERRED = 2;
        public static final int FLAG_DELIVER_POST_IME = 1;
        public static final int FLAG_FINISHED = 4;
        public static final int FLAG_FINISHED_HANDLED = 8;
        public static final int FLAG_MODIFIED_FOR_COMPATIBILITY = 64;
        public static final int FLAG_RESYNTHESIZED = 16;
        public static final int FLAG_UNHANDLED = 32;
        public InputEvent mEvent;
        public int mFlags;
        public QueuedInputEvent mNext;
        public InputEventReceiver mReceiver;

        /* synthetic */ QueuedInputEvent(QueuedInputEventIA queuedInputEventIA) {
            this();
        }

        private QueuedInputEvent() {
        }

        public boolean shouldSkipIme() {
            if ((this.mFlags & 1) != 0) {
                return true;
            }
            return (this.mEvent instanceof MotionEvent) && this.mEvent.isFromSource(2);
        }

        public boolean shouldSendToSynthesizer() {
            if ((this.mFlags & 32) != 0) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("QueuedInputEvent{flags=");
            boolean hasPrevious = flagToString("DELIVER_POST_IME", 1, false, sb);
            if (!flagToString("UNHANDLED", 32, flagToString("RESYNTHESIZED", 16, flagToString("FINISHED_HANDLED", 8, flagToString("FINISHED", 4, flagToString("DEFERRED", 2, hasPrevious, sb), sb), sb), sb), sb)) {
                sb.append("0");
            }
            sb.append(", hasNextQueuedEvent=" + (this.mEvent != null ? "true" : "false"));
            sb.append(", hasInputEventReceiver=" + (this.mReceiver == null ? "false" : "true"));
            sb.append(", mEvent=" + this.mEvent + "}");
            return sb.toString();
        }

        private boolean flagToString(String name, int flag, boolean hasPrevious, StringBuilder sb) {
            if ((this.mFlags & flag) != 0) {
                if (hasPrevious) {
                    sb.append(NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER);
                }
                sb.append(name);
                return true;
            }
            return hasPrevious;
        }
    }

    private QueuedInputEvent obtainQueuedInputEvent(InputEvent event, InputEventReceiver receiver, int flags) {
        QueuedInputEvent q = this.mQueuedInputEventPool;
        if (q != null) {
            this.mQueuedInputEventPoolSize--;
            this.mQueuedInputEventPool = q.mNext;
            q.mNext = null;
        } else {
            q = new QueuedInputEvent();
        }
        q.mEvent = event;
        q.mReceiver = receiver;
        q.mFlags = flags;
        return q;
    }

    private void recycleQueuedInputEvent(QueuedInputEvent q) {
        q.mEvent = null;
        q.mReceiver = null;
        if (this.mQueuedInputEventPoolSize < 10) {
            this.mQueuedInputEventPoolSize++;
            q.mNext = this.mQueuedInputEventPool;
            this.mQueuedInputEventPool = q;
        }
    }

    public void enqueueInputEvent(InputEvent event) {
        enqueueInputEvent(event, null, 0, false);
    }

    void enqueueInputEvent(InputEvent event, InputEventReceiver receiver, int flags, boolean processImmediately) {
        QueuedInputEvent q = obtainQueuedInputEvent(event, receiver, flags);
        if (event instanceof MotionEvent) {
            MotionEvent me = (MotionEvent) event;
            if (me.getAction() == 3) {
                EventLog.writeEvent(EventLogTags.VIEW_ENQUEUE_INPUT_EVENT, "Motion - Cancel", getTitle().toString());
            }
            if (me.getAction() == 0 || me.getAction() == 1) {
                this.mIsDebugAfterDownUp = true;
            }
            if (me.getAction() == 0) {
                this.mNeedCheckAndMaybeClearCache = true;
            }
        } else if (event instanceof KeyEvent) {
            KeyEvent ke = (KeyEvent) event;
            if (ke.isCanceled()) {
                EventLog.writeEvent(EventLogTags.VIEW_ENQUEUE_INPUT_EVENT, "Key - Cancel", getTitle().toString());
            }
        }
        QueuedInputEvent last = this.mPendingInputEventTail;
        if (last == null) {
            this.mPendingInputEventHead = q;
            this.mPendingInputEventTail = q;
        } else {
            last.mNext = q;
            this.mPendingInputEventTail = q;
        }
        this.mPendingInputEventCount++;
        Trace.traceCounter(4L, this.mPendingInputEventQueueLengthCounterName, this.mPendingInputEventCount);
        if (processImmediately) {
            doProcessInputEvents();
        } else {
            scheduleProcessInputEvents();
        }
    }

    private void scheduleProcessInputEvents() {
        if (!this.mProcessInputEventsScheduled) {
            this.mProcessInputEventsScheduled = true;
            Message msg = this.mHandler.obtainMessage(19);
            msg.setAsynchronous(true);
            this.mHandler.sendMessage(msg);
        }
    }

    void doProcessInputEvents() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.doProcessInputEvents(this.mBlastBufferQueue, this.mSurface);
        }
        while (this.mPendingInputEventHead != null) {
            QueuedInputEvent q = this.mPendingInputEventHead;
            this.mPendingInputEventHead = q.mNext;
            if (this.mPendingInputEventHead == null) {
                this.mPendingInputEventTail = null;
            }
            q.mNext = null;
            this.mPendingInputEventCount--;
            Trace.traceCounter(4L, this.mPendingInputEventQueueLengthCounterName, this.mPendingInputEventCount);
            logDoProcessInputEvents(q);
            this.mViewFrameInfo.setInputEvent(this.mInputEventAssigner.processEvent(q.mEvent));
            recordInputEventForChinEffect(q);
            deliverInputEvent(q);
        }
        if (this.mProcessInputEventsScheduled) {
            this.mProcessInputEventsScheduled = false;
            this.mHandler.removeMessages(19);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00bb, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void deliverInputEvent(android.view.ViewRootImpl.QueuedInputEvent r6) {
        /*
            r5 = this;
            android.view.InputEvent r0 = r6.mEvent
            int r0 = r0.getId()
            r1 = 8
            java.lang.String r3 = "deliverInputEvent"
            android.os.Trace.asyncTraceBegin(r1, r3, r0)
            boolean r0 = android.os.Trace.isTagEnabled(r1)
            if (r0 == 0) goto L57
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "deliverInputEvent src=0x"
            java.lang.StringBuilder r0 = r0.append(r3)
            android.view.InputEvent r3 = r6.mEvent
            int r3 = r3.getSource()
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = " eventTimeNano="
            java.lang.StringBuilder r0 = r0.append(r3)
            android.view.InputEvent r3 = r6.mEvent
            long r3 = r3.getEventTimeNanos()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = " id=0x"
            java.lang.StringBuilder r0 = r0.append(r3)
            android.view.InputEvent r3 = r6.mEvent
            int r3 = r3.getId()
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.os.Trace.traceBegin(r1, r0)
        L57:
            android.view.InputEventConsistencyVerifier r0 = r5.mInputEventConsistencyVerifier     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L73
            java.lang.String r0 = "verifyEventConsistency"
            android.os.Trace.traceBegin(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            android.view.InputEventConsistencyVerifier r0 = r5.mInputEventConsistencyVerifier     // Catch: java.lang.Throwable -> L6d
            android.view.InputEvent r3 = r6.mEvent     // Catch: java.lang.Throwable -> L6d
            r4 = 0
            r0.onInputEvent(r3, r4)     // Catch: java.lang.Throwable -> L6d
            android.os.Trace.traceEnd(r1)     // Catch: java.lang.Throwable -> Lb7
            goto L73
        L6d:
            r0 = move-exception
            android.os.Trace.traceEnd(r1)     // Catch: java.lang.Throwable -> Lb7
            throw r0     // Catch: java.lang.Throwable -> Lb7
        L73:
            boolean r0 = r6.shouldSendToSynthesizer()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L7c
            android.view.ViewRootImpl$InputStage r0 = r5.mSyntheticInputStage     // Catch: java.lang.Throwable -> Lb7
            goto L87
        L7c:
            boolean r0 = r6.shouldSkipIme()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L85
            android.view.ViewRootImpl$InputStage r0 = r5.mFirstPostImeInputStage     // Catch: java.lang.Throwable -> Lb7
            goto L87
        L85:
            android.view.ViewRootImpl$InputStage r0 = r5.mFirstInputStage     // Catch: java.lang.Throwable -> Lb7
        L87:
            android.view.InputEvent r3 = r6.mEvent     // Catch: java.lang.Throwable -> Lb7
            boolean r3 = r3 instanceof android.view.KeyEvent     // Catch: java.lang.Throwable -> Lb7
            if (r3 == 0) goto La6
            java.lang.String r3 = "preDispatchToUnhandledKeyManager"
            android.os.Trace.traceBegin(r1, r3)     // Catch: java.lang.Throwable -> Lb7
            android.view.ViewRootImpl$UnhandledKeyManager r3 = r5.mUnhandledKeyManager     // Catch: java.lang.Throwable -> La0
            android.view.InputEvent r4 = r6.mEvent     // Catch: java.lang.Throwable -> La0
            android.view.KeyEvent r4 = (android.view.KeyEvent) r4     // Catch: java.lang.Throwable -> La0
            r3.preDispatch(r4)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.traceEnd(r1)     // Catch: java.lang.Throwable -> Lb7
            goto La6
        La0:
            r3 = move-exception
            android.os.Trace.traceEnd(r1)     // Catch: java.lang.Throwable -> Lb7
            throw r3     // Catch: java.lang.Throwable -> Lb7
        La6:
            if (r0 == 0) goto Laf
            r5.handleWindowFocusChanged()     // Catch: java.lang.Throwable -> Lb7
            r0.deliver(r6)     // Catch: java.lang.Throwable -> Lb7
            goto Lb2
        Laf:
            r5.finishInputEvent(r6)     // Catch: java.lang.Throwable -> Lb7
        Lb2:
            android.os.Trace.traceEnd(r1)
            return
        Lb7:
            r0 = move-exception
            android.os.Trace.traceEnd(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.deliverInputEvent(android.view.ViewRootImpl$QueuedInputEvent):void");
    }

    public void finishInputEvent(QueuedInputEvent q) {
        Trace.asyncTraceEnd(8L, "deliverInputEvent", q.mEvent.getId());
        boolean tempHandled = (q.mFlags & 8) != 0;
        logFinishInputEvent(q, tempHandled);
        if (q.mReceiver != null) {
            boolean handled = (q.mFlags & 8) != 0;
            boolean modified = (q.mFlags & 64) != 0;
            if (modified) {
                Trace.traceBegin(8L, "processInputEventBeforeFinish");
                try {
                    InputEvent processedEvent = this.mInputCompatProcessor.processInputEventBeforeFinish(q.mEvent);
                    if (processedEvent != null) {
                        q.mReceiver.finishInputEvent(processedEvent, handled);
                    }
                } finally {
                    Trace.traceEnd(8L);
                }
            } else {
                q.mReceiver.finishInputEvent(q.mEvent, handled);
            }
            if (q.mEvent instanceof KeyEvent) {
                logHandledSystemKey((KeyEvent) q.mEvent, handled);
            }
        } else {
            q.mEvent.recycleIfNeededAfterDispatch();
        }
        recycleQueuedInputEvent(q);
    }

    private void logHandledSystemKey(KeyEvent event, boolean handled) {
        int keyCode = event.getKeyCode();
        if (keyCode == 264 && event.isDown() && event.getRepeatCount() == 0 && handled) {
            Counter.logIncrementWithUid("input.value_app_handled_stem_primary_key_gestures_count", Process.myUid());
        }
    }

    static boolean isTerminalInputEvent(InputEvent event) {
        if (event instanceof KeyEvent) {
            KeyEvent keyEvent = (KeyEvent) event;
            return keyEvent.getAction() == 1;
        }
        MotionEvent motionEvent = (MotionEvent) event;
        int action = motionEvent.getAction();
        return action == 1 || action == 3 || action == 10;
    }

    void scheduleConsumeBatchedInput() {
        if (!this.mConsumeBatchedInputScheduled && !this.mConsumeBatchedInputImmediatelyScheduled) {
            this.mConsumeBatchedInputScheduled = true;
            this.mChoreographer.postCallback(0, this.mConsumedBatchedInputRunnable, null);
            if (this.mAttachInfo.mThreadedRenderer != null) {
                this.mAttachInfo.mThreadedRenderer.notifyCallbackPending();
            }
        }
    }

    void unscheduleConsumeBatchedInput() {
        if (this.mConsumeBatchedInputScheduled) {
            this.mConsumeBatchedInputScheduled = false;
            this.mChoreographer.removeCallbacks(0, this.mConsumedBatchedInputRunnable, null);
        }
    }

    void scheduleConsumeBatchedInputImmediately() {
        if (!this.mConsumeBatchedInputImmediatelyScheduled) {
            unscheduleConsumeBatchedInput();
            this.mConsumeBatchedInputImmediatelyScheduled = true;
            this.mHandler.post(this.mConsumeBatchedInputImmediatelyRunnable);
        }
    }

    boolean doConsumeBatchedInput(long frameTimeNanos) {
        boolean consumedBatches;
        if (this.mInputEventReceiver != null) {
            consumedBatches = this.mInputEventReceiver.consumeBatchedInputEvents(frameTimeNanos);
        } else {
            consumedBatches = false;
        }
        doProcessInputEvents();
        return consumedBatches;
    }

    final class TraversalRunnable implements Runnable {
        TraversalRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ViewRootImpl.this.traceMessage("ViewRootImpl#TraversalRunnable doTraversal");
            ViewRootImpl.this.doTraversal();
        }
    }

    final class WindowInputEventReceiver extends InputEventReceiver {
        public WindowInputEventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
        }

        @Override // android.view.InputEventReceiver
        public void onInputEvent(InputEvent event) {
            Trace.traceBegin(8L, "processInputEventForCompatibility");
            try {
                List<InputEvent> processedEvents = ViewRootImpl.this.mInputCompatProcessor.processInputEventForCompatibility(event);
                Trace.traceEnd(8L);
                ViewRootImpl.this.mFrameFlags = ViewRootImpl.this.mBlastBufferQueue == null ? 0 : ViewRootImpl.this.mBlastBufferQueue.getGlobalFrameFlags();
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.onInputForFramePacing(event, ViewRootImpl.this.mBlastBufferQueue, ViewRootImpl.this.mFrameFlags);
                }
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.onInputEvent(event);
                }
                if ((VivoMwUtils.IS_FOLD_SCREEN_DEVICE || VivoMwUtils.IS_TABLET) && ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.handleInputForFoldRatio(ViewRootImpl.this.mLastReportedMergedConfiguration.getMergedConfiguration(), event);
                }
                if (ViewRootImpl.this.mVivoViewRootImpl != null) {
                    ViewRootImpl.this.mVivoViewRootImpl.processInputEventForMagicMiddle(ViewRootImpl.this.mLastReportedMergedConfiguration.getMergedConfiguration(), event);
                }
                if (processedEvents == null) {
                    ViewRootImpl.this.enqueueInputEvent(event, this, 0, true);
                    return;
                }
                if (processedEvents.isEmpty()) {
                    finishInputEvent(event, true);
                    return;
                }
                for (int i = 0; i < processedEvents.size(); i++) {
                    ViewRootImpl.this.enqueueInputEvent(processedEvents.get(i), this, 64, true);
                }
            } catch (Throwable th) {
                Trace.traceEnd(8L);
                throw th;
            }
        }

        @Override // android.view.InputEventReceiver
        public void onBatchedInputEventPending(int source) {
            boolean unbuffered = ViewRootImpl.this.mUnbufferedInputDispatch || (ViewRootImpl.this.mUnbufferedInputSource & source) != 0;
            if (unbuffered) {
                if (ViewRootImpl.this.mConsumeBatchedInputScheduled) {
                    ViewRootImpl.this.unscheduleConsumeBatchedInput();
                }
                consumeBatchedInputEvents(-1L);
                return;
            }
            ViewRootImpl.this.scheduleConsumeBatchedInput();
        }

        @Override // android.view.InputEventReceiver
        public void onFocusEvent(boolean hasFocus) {
            ViewRootImpl.this.windowFocusChanged(hasFocus);
        }

        @Override // android.view.InputEventReceiver
        public void onTouchModeChanged(boolean inTouchMode) {
            ViewRootImpl.this.touchModeChanged(inTouchMode);
        }

        @Override // android.view.InputEventReceiver
        public void onPointerCaptureEvent(boolean pointerCaptureEnabled) {
            ViewRootImpl.this.dispatchPointerCaptureChanged(pointerCaptureEnabled);
        }

        @Override // android.view.InputEventReceiver
        public void onDragEvent(boolean isExiting, float x, float y) {
            DragEvent event = DragEvent.obtain(isExiting ? 6 : 2, x, y, 0.0f, 0.0f, 0, null, null, null, null, null, false);
            ViewRootImpl.this.dispatchDragEvent(event);
        }

        @Override // android.view.InputEventReceiver
        public void dispose() {
            ViewRootImpl.this.unscheduleConsumeBatchedInput();
            super.dispose();
        }
    }

    final class InputMetricsListener implements HardwareRendererObserver.OnFrameMetricsAvailableListener {
        public long[] data = new long[23];

        InputMetricsListener() {
        }

        @Override // android.graphics.HardwareRendererObserver.OnFrameMetricsAvailableListener
        public void onFrameMetricsAvailable(int dropCountSinceLastInvocation) {
            int inputEventId = (int) this.data[4];
            if (inputEventId == 0) {
                return;
            }
            long presentTime = this.data[21];
            if (presentTime <= 0) {
                return;
            }
            long gpuCompletedTime = this.data[19];
            if (ViewRootImpl.this.mInputEventReceiver == null) {
                return;
            }
            if (gpuCompletedTime >= presentTime) {
                double discrepancyMs = (gpuCompletedTime - presentTime) * 1.0E-6d;
                long vsyncId = this.data[1];
                Log.w(ViewRootImpl.TAG, "Not reporting timeline because gpuCompletedTime is " + discrepancyMs + "ms ahead of presentTime. FRAME_TIMELINE_VSYNC_ID=" + vsyncId + ", INPUT_EVENT_ID=" + inputEventId);
                return;
            }
            ViewRootImpl.this.mInputEventReceiver.reportTimeline(inputEventId, gpuCompletedTime, presentTime);
        }
    }

    final class ConsumeBatchedInputRunnable implements Runnable {
        ConsumeBatchedInputRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Trace.traceBegin(8L, ViewRootImpl.this.mTag);
            try {
                ViewRootImpl.this.mConsumeBatchedInputScheduled = false;
                int flags = ViewRootImpl.this.mBlastBufferQueue != null ? ViewRootImpl.this.mFrameFlags : 0;
                if (ViewRootImpl.this.doConsumeBatchedInput(ViewRootImpl.this.mChoreographer.getFrameTimeNanosWithFrameFlags(flags))) {
                    ViewRootImpl.this.scheduleConsumeBatchedInput();
                }
            } finally {
                Trace.traceEnd(8L);
            }
        }
    }

    final class ConsumeBatchedInputImmediatelyRunnable implements Runnable {
        ConsumeBatchedInputImmediatelyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewRootImpl.this.mConsumeBatchedInputImmediatelyScheduled = false;
            ViewRootImpl.this.doConsumeBatchedInput(-1L);
        }
    }

    final class InvalidateOnAnimationRunnable implements Runnable {
        private boolean mPosted;
        private View.AttachInfo.InvalidateInfo[] mTempViewRects;
        private View[] mTempViews;
        private final ArrayList<View> mViews = new ArrayList<>();
        private final ArrayList<View.AttachInfo.InvalidateInfo> mViewRects = new ArrayList<>();

        InvalidateOnAnimationRunnable() {
        }

        public void addView(View view) {
            synchronized (this) {
                this.mViews.add(view);
                postIfNeededLocked();
            }
            if (ViewRootImpl.this.mAttachInfo.mThreadedRenderer != null) {
                ViewRootImpl.this.mAttachInfo.mThreadedRenderer.notifyCallbackPending();
            }
        }

        public void addViewRect(View.AttachInfo.InvalidateInfo info) {
            synchronized (this) {
                this.mViewRects.add(info);
                postIfNeededLocked();
            }
            if (ViewRootImpl.this.mAttachInfo.mThreadedRenderer != null) {
                ViewRootImpl.this.mAttachInfo.mThreadedRenderer.notifyCallbackPending();
            }
        }

        public void removeView(View view) {
            synchronized (this) {
                this.mViews.remove(view);
                int i = this.mViewRects.size();
                while (true) {
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    View.AttachInfo.InvalidateInfo info = this.mViewRects.get(i2);
                    if (info.target == view) {
                        this.mViewRects.remove(i2);
                        info.recycle();
                    }
                    i = i2;
                }
                if (this.mPosted && this.mViews.isEmpty() && this.mViewRects.isEmpty()) {
                    ViewRootImpl.this.mChoreographer.removeCallbacks(1, this, null);
                    this.mPosted = false;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int viewCount;
            int viewRectCount;
            synchronized (this) {
                this.mPosted = false;
                viewCount = this.mViews.size();
                if (viewCount != 0) {
                    this.mTempViews = (View[]) this.mViews.toArray(this.mTempViews != null ? this.mTempViews : new View[viewCount]);
                    this.mViews.clear();
                }
                viewRectCount = this.mViewRects.size();
                if (viewRectCount != 0) {
                    this.mTempViewRects = (View.AttachInfo.InvalidateInfo[]) this.mViewRects.toArray(this.mTempViewRects != null ? this.mTempViewRects : new View.AttachInfo.InvalidateInfo[viewRectCount]);
                    this.mViewRects.clear();
                }
            }
            for (int i = 0; i < viewCount; i++) {
                this.mTempViews[i].lambda$onDrawScrollBars$5();
                this.mTempViews[i] = null;
            }
            for (int i2 = 0; i2 < viewRectCount; i2++) {
                View.AttachInfo.InvalidateInfo info = this.mTempViewRects[i2];
                info.target.invalidate(info.left, info.top, info.right, info.bottom);
                info.recycle();
            }
        }

        private void postIfNeededLocked() {
            if (!this.mPosted) {
                ViewRootImpl.this.mChoreographer.postCallback(1, this, null);
                this.mPosted = true;
            }
        }
    }

    public void dispatchInvalidateDelayed(View view, long delayMilliseconds) {
        Message msg = this.mHandler.obtainMessage(1, view);
        this.mHandler.sendMessageDelayed(msg, delayMilliseconds);
    }

    public void dispatchInvalidateRectDelayed(View.AttachInfo.InvalidateInfo info, long delayMilliseconds) {
        Message msg = this.mHandler.obtainMessage(2, info);
        this.mHandler.sendMessageDelayed(msg, delayMilliseconds);
    }

    public void dispatchInvalidateOnAnimation(View view) {
        this.mInvalidateOnAnimationRunnable.addView(view);
    }

    public void dispatchInvalidateRectOnAnimation(View.AttachInfo.InvalidateInfo info) {
        this.mInvalidateOnAnimationRunnable.addViewRect(info);
    }

    public void cancelInvalidate(View view) {
        this.mHandler.removeMessages(1, view);
        this.mHandler.removeMessages(2, view);
        this.mInvalidateOnAnimationRunnable.removeView(view);
    }

    public void dispatchInputEvent(InputEvent event) {
        dispatchInputEvent(event, null);
    }

    public void dispatchInputEvent(InputEvent event, InputEventReceiver receiver) {
        SomeArgs args = SomeArgs.obtain();
        args.arg1 = event;
        args.arg2 = receiver;
        Message msg = this.mHandler.obtainMessage(7, args);
        msg.setAsynchronous(true);
        this.mHandler.sendMessage(msg);
    }

    public void synthesizeInputEvent(InputEvent event) {
        Message msg = this.mHandler.obtainMessage(24, event);
        msg.setAsynchronous(true);
        this.mHandler.sendMessage(msg);
    }

    public void dispatchKeyFromIme(KeyEvent event) {
        Message msg = this.mHandler.obtainMessage(11, event);
        msg.setAsynchronous(true);
        this.mHandler.sendMessage(msg);
    }

    public void dispatchKeyFromAutofill(KeyEvent event) {
        Message msg = this.mHandler.obtainMessage(12, event);
        msg.setAsynchronous(true);
        this.mHandler.sendMessage(msg);
    }

    public void dispatchUnhandledInputEvent(InputEvent event) {
        if (event instanceof MotionEvent) {
            event = MotionEvent.obtain((MotionEvent) event);
        }
        synthesizeInputEvent(event);
    }

    public void dispatchAppVisibility(boolean z) {
        Message messageObtainMessage = this.mHandler.obtainMessage(8);
        messageObtainMessage.arg1 = z ? 1 : 0;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void dispatchGetNewSurface() {
        Message msg = this.mHandler.obtainMessage(9);
        this.mHandler.sendMessage(msg);
    }

    public void windowFocusChanged(boolean hasFocus) {
        synchronized (this) {
            this.mWindowFocusChanged = true;
            this.mUpcomingWindowFocus = hasFocus;
        }
        Message msg = Message.obtain();
        msg.what = 6;
        this.mHandler.sendMessage(msg);
    }

    public void touchModeChanged(boolean inTouchMode) {
        synchronized (this) {
            this.mUpcomingInTouchMode = inTouchMode;
        }
        Message msg = Message.obtain();
        msg.what = 34;
        this.mHandler.sendMessage(msg);
    }

    public void dispatchWindowShown() {
        this.mHandler.sendEmptyMessage(25);
    }

    public void dispatchCloseSystemDialogs(String reason) {
        Message msg = Message.obtain();
        msg.what = 14;
        msg.obj = reason;
        this.mHandler.sendMessage(msg);
    }

    public void dispatchDragEvent(DragEvent event) {
        int what;
        if (event.getAction() == 2) {
            what = 16;
            this.mHandler.removeMessages(16);
        } else {
            what = 15;
        }
        Message msg = this.mHandler.obtainMessage(what, event);
        this.mHandler.sendMessage(msg);
    }

    public void dispatchCheckFocus() {
        if (!this.mHandler.hasMessages(13)) {
            this.mHandler.sendEmptyMessage(13);
        }
    }

    public void dispatchRequestKeyboardShortcuts(IResultReceiver receiver, int deviceId) {
        Bundle data = new Bundle();
        data.putLong("request_time", SystemClock.uptimeMillis());
        Message msg = this.mHandler.obtainMessage(26, deviceId, 0, receiver);
        msg.setData(data);
        msg.sendToTarget();
    }

    public void dispatchPointerCaptureChanged(boolean z) {
        this.mHandler.removeMessages(28);
        Message messageObtainMessage = this.mHandler.obtainMessage(28);
        messageObtainMessage.arg1 = z ? 1 : 0;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    private void postSendWindowContentChangedCallback(View source, int changeType) {
        if (this.mSendWindowContentChangedAccessibilityEvent == null) {
            this.mSendWindowContentChangedAccessibilityEvent = new SendWindowContentChangedAccessibilityEvent();
        }
        this.mSendWindowContentChangedAccessibilityEvent.runOrPost(source, changeType);
    }

    private void removeSendWindowContentChangedCallback() {
        if (this.mSendWindowContentChangedAccessibilityEvent != null) {
            this.mHandler.removeCallbacks(this.mSendWindowContentChangedAccessibilityEvent);
        }
    }

    public int getDirectAccessibilityConnectionId() {
        return this.mAccessibilityInteractionConnectionManager.ensureDirectConnection();
    }

    @Override // android.view.ViewParent
    public boolean showContextMenuForChild(View originalView) {
        return false;
    }

    @Override // android.view.ViewParent
    public boolean showContextMenuForChild(View originalView, float x, float y) {
        return false;
    }

    @Override // android.view.ViewParent
    public ActionMode startActionModeForChild(View originalView, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewParent
    public ActionMode startActionModeForChild(View originalView, ActionMode.Callback callback, int type) {
        return null;
    }

    @Override // android.view.ViewParent
    public void createContextMenu(ContextMenu menu) {
    }

    @Override // android.view.ViewParent
    public void childDrawableStateChanged(View child) {
    }

    @Override // android.view.ViewParent
    public boolean requestSendAccessibilityEvent(View child, AccessibilityEvent event) {
        AccessibilityNodeProvider provider;
        if (this.mView == null || this.mStopped || this.mPausedForTransition) {
            return false;
        }
        if (event.getEventType() != 2048 && this.mSendWindowContentChangedAccessibilityEvent != null && this.mSendWindowContentChangedAccessibilityEvent.mSource != null) {
            this.mSendWindowContentChangedAccessibilityEvent.removeCallbacksAndRun();
        }
        int eventType = event.getEventType();
        View source = getSourceForAccessibilityEvent(event);
        switch (eventType) {
            case 2048:
                handleWindowContentChangedEvent(event);
                break;
            case 32768:
                if (source != null && (provider = source.getAccessibilityNodeProvider()) != null) {
                    int virtualNodeId = AccessibilityNodeInfo.getVirtualDescendantId(event.getSourceNodeId());
                    AccessibilityNodeInfo node = provider.createAccessibilityNodeInfo(virtualNodeId);
                    setAccessibilityFocus(source, node);
                    break;
                }
                break;
            case 65536:
                if (source != null && source.getAccessibilityNodeProvider() != null) {
                    setAccessibilityFocus(null, null);
                    break;
                }
                break;
        }
        this.mAccessibilityManager.sendAccessibilityEvent(event);
        return true;
    }

    private View getSourceForAccessibilityEvent(AccessibilityEvent event) {
        long sourceNodeId = event.getSourceNodeId();
        int accessibilityViewId = AccessibilityNodeInfo.getAccessibilityViewId(sourceNodeId);
        return AccessibilityNodeIdManager.getInstance().findView(accessibilityViewId);
    }

    private boolean isAccessibilityFocusDirty() {
        Drawable drawable = this.mAttachInfo.mAccessibilityFocusDrawable;
        if (drawable != null) {
            Rect bounds = this.mAttachInfo.mTmpInvalRect;
            boolean hasFocus = getAccessibilityFocusedRect(bounds);
            if (!hasFocus) {
                bounds.setEmpty();
            }
            if (!bounds.equals(drawable.getBounds())) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void handleWindowContentChangedEvent(AccessibilityEvent event) {
        View focusedHost = this.mAccessibilityFocusedHost;
        if (focusedHost == null || this.mAccessibilityFocusedVirtualView == null) {
            return;
        }
        AccessibilityNodeProvider provider = focusedHost.getAccessibilityNodeProvider();
        if (provider == null) {
            this.mAccessibilityFocusedHost = null;
            this.mAccessibilityFocusedVirtualView = null;
            focusedHost.clearAccessibilityFocusNoCallbacks(0);
            return;
        }
        int changes = event.getContentChangeTypes();
        if ((changes & 1) == 0 && changes != 0) {
            return;
        }
        long eventSourceNodeId = event.getSourceNodeId();
        int changedViewId = AccessibilityNodeInfo.getAccessibilityViewId(eventSourceNodeId);
        boolean hostInSubtree = false;
        View root = this.mAccessibilityFocusedHost;
        while (root != null && !hostInSubtree) {
            if (changedViewId == root.getAccessibilityViewId()) {
                hostInSubtree = true;
            } else {
                Object parent = root.getParent();
                if (parent instanceof View) {
                    root = (View) parent;
                } else {
                    root = null;
                }
            }
        }
        if (!hostInSubtree) {
            return;
        }
        long focusedSourceNodeId = this.mAccessibilityFocusedVirtualView.getSourceNodeId();
        int focusedChildId = AccessibilityNodeInfo.getVirtualDescendantId(focusedSourceNodeId);
        Rect oldBounds = this.mTempRect;
        this.mAccessibilityFocusedVirtualView.getBoundsInScreen(oldBounds);
        this.mAccessibilityFocusedVirtualView = provider.createAccessibilityNodeInfo(focusedChildId);
        if (this.mAccessibilityFocusedVirtualView == null) {
            this.mAccessibilityFocusedHost = null;
            focusedHost.clearAccessibilityFocusNoCallbacks(0);
            provider.performAction(focusedChildId, AccessibilityNodeInfo.AccessibilityAction.ACTION_CLEAR_ACCESSIBILITY_FOCUS.getId(), null);
            invalidateRectOnScreen(oldBounds);
            return;
        }
        Rect newBounds = this.mAccessibilityFocusedVirtualView.getBoundsInScreen();
        if (!oldBounds.equals(newBounds)) {
            oldBounds.union(newBounds);
            invalidateRectOnScreen(oldBounds);
        }
    }

    @Override // android.view.ViewParent
    public void notifySubtreeAccessibilityStateChanged(View child, View source, int changeType) {
        postSendWindowContentChangedCallback((View) Objects.requireNonNull(source), changeType);
    }

    @Override // android.view.ViewParent
    public boolean canResolveLayoutDirection() {
        return true;
    }

    @Override // android.view.ViewParent
    public boolean isLayoutDirectionResolved() {
        return true;
    }

    @Override // android.view.ViewParent
    public int getLayoutDirection() {
        return 0;
    }

    @Override // android.view.ViewParent
    public boolean canResolveTextDirection() {
        return true;
    }

    @Override // android.view.ViewParent
    public boolean isTextDirectionResolved() {
        return true;
    }

    @Override // android.view.ViewParent
    public int getTextDirection() {
        return 1;
    }

    @Override // android.view.ViewParent
    public boolean canResolveTextAlignment() {
        return true;
    }

    @Override // android.view.ViewParent
    public boolean isTextAlignmentResolved() {
        return true;
    }

    @Override // android.view.ViewParent
    public int getTextAlignment() {
        return 1;
    }

    public View getCommonPredecessor(View first, View second) {
        if (this.mTempHashSet == null) {
            this.mTempHashSet = new HashSet<>();
        }
        HashSet<View> seen = this.mTempHashSet;
        seen.clear();
        View firstCurrent = first;
        while (firstCurrent != null) {
            seen.add(firstCurrent);
            Object obj = firstCurrent.mParent;
            if (obj instanceof View) {
                firstCurrent = (View) obj;
            } else {
                firstCurrent = null;
            }
        }
        View secondCurrent = second;
        while (secondCurrent != null) {
            if (seen.contains(secondCurrent)) {
                seen.clear();
                return secondCurrent;
            }
            Object obj2 = secondCurrent.mParent;
            if (obj2 instanceof View) {
                secondCurrent = (View) obj2;
            } else {
                secondCurrent = null;
            }
        }
        seen.clear();
        return null;
    }

    void checkThread() {
        Thread current = Thread.currentThread();
        if (this.mThread != current) {
            VSlog.d(TAG, " mThread = " + this.mThread + " curThread = " + Thread.currentThread() + " title = " + ((Object) getTitle()));
            throw new CalledFromWrongThreadException("Only the original thread that created a view hierarchy can touch its views. Expected: " + this.mThread.getName() + " Calling: " + current.getName());
        }
    }

    @Override // android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }

    @Override // android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View child, Rect rectangle, boolean immediate) {
        if (rectangle == null) {
            return scrollToRectOrFocus(null, immediate);
        }
        rectangle.offset(child.getLeft() - child.getScrollX(), child.getTop() - child.getScrollY());
        boolean scrolled = scrollToRectOrFocus(rectangle, immediate);
        this.mTempRect.set(rectangle);
        this.mTempRect.offset(0, -this.mCurScrollY);
        this.mTempRect.offset(this.mAttachInfo.mWindowLeft, this.mAttachInfo.mWindowTop);
        try {
            this.mWindowSession.onRectangleOnScreenRequested(this.mWindow, this.mTempRect);
        } catch (RemoteException e) {
        }
        return scrolled;
    }

    @Override // android.view.ViewParent
    public void childHasTransientStateChanged(View child, boolean hasTransientState) {
    }

    @Override // android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int nestedScrollAxes) {
        return false;
    }

    @Override // android.view.ViewParent
    public void onStopNestedScroll(View target) {
    }

    @Override // android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int nestedScrollAxes) {
    }

    @Override // android.view.ViewParent
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed) {
    }

    @Override // android.view.ViewParent
    public void onNestedPreScroll(View target, int dx, int dy, int[] consumed) {
    }

    @Override // android.view.ViewParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        return false;
    }

    @Override // android.view.ViewParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        return false;
    }

    @Override // android.view.ViewParent
    public boolean onNestedPrePerformAccessibilityAction(View target, int action, Bundle args) {
        return false;
    }

    public boolean probablyHasInput() {
        if (this.mInputEventReceiver == null) {
            return false;
        }
        return this.mInputEventReceiver.probablyHasInput();
    }

    public void addScrollCaptureCallback(ScrollCaptureCallback callback) {
        if (this.mRootScrollCaptureCallbacks == null) {
            this.mRootScrollCaptureCallbacks = new HashSet<>();
        }
        this.mRootScrollCaptureCallbacks.add(callback);
    }

    public void removeScrollCaptureCallback(ScrollCaptureCallback callback) {
        if (this.mRootScrollCaptureCallbacks != null) {
            this.mRootScrollCaptureCallbacks.remove(callback);
            if (this.mRootScrollCaptureCallbacks.isEmpty()) {
                this.mRootScrollCaptureCallbacks = null;
            }
        }
    }

    public void dispatchScrollCaptureRequest(IScrollCaptureResponseListener listener) {
        this.mHandler.obtainMessage(33, listener).sendToTarget();
    }

    void processingBackKey(boolean processing) {
        this.mProcessingBackKey = processing;
    }

    private void collectRootScrollCaptureTargets(ScrollCaptureSearchResults results) {
        if (this.mRootScrollCaptureCallbacks == null) {
            return;
        }
        Iterator<ScrollCaptureCallback> it = this.mRootScrollCaptureCallbacks.iterator();
        while (it.hasNext()) {
            ScrollCaptureCallback cb = it.next();
            Point offset = new Point(this.mView.getLeft(), this.mView.getTop());
            Rect rect = new Rect(0, 0, this.mView.getWidth(), this.mView.getHeight());
            results.addTarget(new ScrollCaptureTarget(this.mView, rect, offset, cb));
        }
    }

    public void setScrollCaptureRequestTimeout(int timeMillis) {
        this.mScrollCaptureRequestTimeout = timeMillis;
    }

    public long getScrollCaptureRequestTimeout() {
        return this.mScrollCaptureRequestTimeout;
    }

    public void handleScrollCaptureRequest(final IScrollCaptureResponseListener listener) {
        final ScrollCaptureSearchResults results = new ScrollCaptureSearchResults(this.mContext.getMainExecutor());
        collectRootScrollCaptureTargets(results);
        View rootView = getView();
        if (rootView != null) {
            Point point = new Point();
            Rect rect = new Rect(0, 0, rootView.getWidth(), rootView.getHeight());
            getChildVisibleRect(rootView, rect, point);
            Objects.requireNonNull(results);
            rootView.dispatchScrollCaptureSearch(rect, point, new Consumer() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    results.addTarget((ScrollCaptureTarget) obj);
                }
            });
        }
        Runnable onComplete = new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$handleScrollCaptureRequest$10(listener, results);
            }
        };
        results.setOnCompleteListener(onComplete);
        if (!results.isComplete()) {
            ViewRootHandler viewRootHandler = this.mHandler;
            Objects.requireNonNull(results);
            viewRootHandler.postDelayed(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    results.finish();
                }
            }, getScrollCaptureRequestTimeout());
        }
    }

    /* renamed from: dispatchScrollCaptureSearchResponse */
    public void lambda$handleScrollCaptureRequest$10(IScrollCaptureResponseListener listener, ScrollCaptureSearchResults results) {
        ScrollCaptureTarget selectedTarget = results.getTopResult();
        ScrollCaptureResponse.Builder response = new ScrollCaptureResponse.Builder();
        response.setWindowTitle(getTitle().toString());
        response.setPackageName(this.mContext.getPackageName());
        StringWriter writer = new StringWriter();
        IndentingPrintWriter pw = new IndentingPrintWriter(writer);
        results.dump(pw);
        pw.flush();
        response.addMessage(writer.toString());
        if (selectedTarget == null) {
            response.setDescription("No scrollable targets found in window");
            try {
                listener.onScrollCaptureResponse(response.build());
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to send scroll capture search result", e);
                return;
            }
        }
        response.setDescription("Connected");
        Rect boundsInWindow = new Rect();
        View containingView = selectedTarget.getContainingView();
        containingView.getLocationInWindow(this.mAttachInfo.mTmpLocation);
        boundsInWindow.set(selectedTarget.getScrollBounds());
        boundsInWindow.offset(this.mAttachInfo.mTmpLocation[0], this.mAttachInfo.mTmpLocation[1]);
        response.setBoundsInWindow(boundsInWindow);
        Rect boundsOnScreen = new Rect();
        this.mView.getLocationOnScreen(this.mAttachInfo.mTmpLocation);
        boundsOnScreen.set(0, 0, this.mView.getWidth(), this.mView.getHeight());
        boundsOnScreen.offset(this.mAttachInfo.mTmpLocation[0], this.mAttachInfo.mTmpLocation[1]);
        response.setWindowBounds(boundsOnScreen);
        ScrollCaptureConnection connection = new ScrollCaptureConnection(this.mView.getContext().getMainExecutor(), selectedTarget);
        response.setConnection(connection);
        try {
            listener.onScrollCaptureResponse(response.build());
        } catch (RemoteException e2) {
            if (DEBUG_SCROLL_CAPTURE) {
                Log.w(TAG, "Failed to send scroll capture search response.", e2);
            }
            connection.close();
        }
    }

    private void reportNextDraw(String reason) {
        if (DEBUG_BLAST) {
            Log.d(this.mTag, "reportNextDraw " + Debug.getCallers(5));
        }
        this.mReportNextDraw = true;
        this.mLastReportNextDrawReason = reason;
    }

    public void setReportNextDraw(boolean syncBuffer, String reason) {
        this.mSyncBuffer = syncBuffer;
        reportNextDraw(reason);
        invalidate();
    }

    void changeCanvasOpacity(boolean opaque) {
        Log.d(this.mTag, "changeCanvasOpacity: opaque=" + opaque);
        boolean opaque2 = opaque & ((this.mView.mPrivateFlags & 512) == 0);
        if (this.mAttachInfo.mThreadedRenderer != null) {
            this.mAttachInfo.mThreadedRenderer.setOpaque(opaque2);
        }
    }

    public boolean dispatchUnhandledKeyEvent(KeyEvent event) {
        return this.mUnhandledKeyManager.dispatch(this.mView, event);
    }

    class TakenSurfaceHolder extends BaseSurfaceHolder {
        TakenSurfaceHolder() {
        }

        @Override // com.android.internal.view.BaseSurfaceHolder
        public boolean onAllowLockCanvas() {
            return ViewRootImpl.this.mDrawingAllowed;
        }

        @Override // com.android.internal.view.BaseSurfaceHolder
        public void onRelayoutContainer() {
        }

        @Override // com.android.internal.view.BaseSurfaceHolder, android.view.SurfaceHolder
        public void setFormat(int format) {
            ((RootViewSurfaceTaker) ViewRootImpl.this.mView).setSurfaceFormat(format);
        }

        @Override // com.android.internal.view.BaseSurfaceHolder, android.view.SurfaceHolder
        public void setType(int type) {
            ((RootViewSurfaceTaker) ViewRootImpl.this.mView).setSurfaceType(type);
        }

        @Override // com.android.internal.view.BaseSurfaceHolder
        public void onUpdateSurface() {
            throw new IllegalStateException("Shouldn't be here");
        }

        @Override // android.view.SurfaceHolder
        public boolean isCreating() {
            return ViewRootImpl.this.mIsCreating;
        }

        @Override // com.android.internal.view.BaseSurfaceHolder, android.view.SurfaceHolder
        public void setFixedSize(int width, int height) {
            throw new UnsupportedOperationException("Currently only support sizing from layout");
        }

        @Override // android.view.SurfaceHolder
        public void setKeepScreenOn(boolean screenOn) {
            ((RootViewSurfaceTaker) ViewRootImpl.this.mView).setSurfaceKeepScreenOn(screenOn);
        }
    }

    static class W extends IWindow.Stub implements WindowStateTransactionItem.TransactionListener {
        private boolean mIsFromTransactionItem;
        private final WeakReference<ViewRootImpl> mViewAncestor;
        private final IWindowSession mWindowSession;

        W(ViewRootImpl viewAncestor) {
            this.mViewAncestor = new WeakReference<>(viewAncestor);
            this.mWindowSession = viewAncestor.mWindowSession;
        }

        @Override // android.view.IWindow
        public void show() {
            final ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl$W$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewRootImpl.W.lambda$show$0(viewAncestor);
                    }
                });
            }
        }

        static /* synthetic */ void lambda$show$0(ViewRootImpl viewAncestor) {
            if (viewAncestor.getView() != null) {
                viewAncestor.getView().setVisibility(0);
            }
        }

        @Override // android.view.IWindow
        public void hide() {
            final ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getView() != null) {
                viewAncestor.mHandler.post(new Runnable() { // from class: android.view.ViewRootImpl$W$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewRootImpl.W.lambda$hide$1(viewAncestor);
                    }
                });
            }
        }

        static /* synthetic */ void lambda$hide$1(ViewRootImpl viewAncestor) {
            if (viewAncestor.getView() != null) {
                viewAncestor.getView().setVisibility(4);
            }
        }

        @Override // android.app.servertransaction.WindowStateTransactionItem.TransactionListener
        public void onExecutingWindowStateTransactionItem() {
            this.mIsFromTransactionItem = true;
        }

        @Override // android.view.IWindow
        public void resized(ClientWindowFrames frames, boolean reportDraw, MergedConfiguration mergedConfiguration, InsetsState insetsState, boolean forceLayout, boolean alwaysConsumeSystemBars, int displayId, int syncSeqId, boolean dragResizing, ActivityWindowInfo activityWindowInfo) {
            MergedConfiguration mergedConfiguration2;
            ClientWindowFrames frames2;
            InsetsState insetsState2 = insetsState;
            boolean isFromResizeItem = this.mIsFromTransactionItem;
            boolean needsCopy = false;
            this.mIsFromTransactionItem = false;
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor == null) {
                return;
            }
            if (insetsState2.isSourceOrDefaultVisible(InsetsSource.ID_IME, WindowInsets.Type.ime())) {
                ImeTracing.getInstance().triggerClientDump("ViewRootImpl.W#resized", viewAncestor.getInsetsController().getHost().getInputMethodManager(), null);
            }
            if (isFromResizeItem && viewAncestor.mHandler.getLooper() == ActivityThread.currentActivityThread().getLooper()) {
                viewAncestor.handleResized(frames, reportDraw, mergedConfiguration, insetsState, forceLayout, alwaysConsumeSystemBars, displayId, syncSeqId, dragResizing, activityWindowInfo);
                return;
            }
            if (!isFromResizeItem && Binder.getCallingPid() == Process.myPid()) {
                needsCopy = true;
            }
            if (!needsCopy) {
                mergedConfiguration2 = mergedConfiguration;
                frames2 = frames;
            } else {
                InsetsState insetsState3 = new InsetsState(insetsState2, true);
                frames2 = new ClientWindowFrames(frames);
                insetsState2 = insetsState3;
                mergedConfiguration2 = new MergedConfiguration(mergedConfiguration);
            }
            viewAncestor.dispatchResized(frames2, reportDraw, mergedConfiguration2, insetsState2, forceLayout, alwaysConsumeSystemBars, displayId, syncSeqId, dragResizing, activityWindowInfo);
        }

        @Override // android.view.IWindow
        public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array activeControls) {
            boolean isFromInsetsControlChangeItem;
            boolean needsCopy = false;
            if (com.android.window.flags.Flags.insetsControlChangedItem()) {
                isFromInsetsControlChangeItem = this.mIsFromTransactionItem;
                this.mIsFromTransactionItem = false;
            } else {
                isFromInsetsControlChangeItem = false;
            }
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor == null) {
                if (isFromInsetsControlChangeItem) {
                    activeControls.release();
                    return;
                }
                return;
            }
            if (insetsState.isSourceOrDefaultVisible(InsetsSource.ID_IME, WindowInsets.Type.ime())) {
                ImeTracing.getInstance().triggerClientDump("ViewRootImpl#dispatchInsetsControlChanged", viewAncestor.getInsetsController().getHost().getInputMethodManager(), null);
            }
            if (isFromInsetsControlChangeItem && viewAncestor.mHandler.getLooper() == ActivityThread.currentActivityThread().getLooper()) {
                viewAncestor.handleInsetsControlChanged(insetsState, activeControls);
                return;
            }
            if (!isFromInsetsControlChangeItem && Binder.getCallingPid() == Process.myPid()) {
                needsCopy = true;
            }
            if (needsCopy) {
                insetsState = new InsetsState(insetsState, true);
                activeControls = new InsetsSourceControl.Array(activeControls, true);
            }
            viewAncestor.dispatchInsetsControlChanged(insetsState, activeControls);
        }

        @Override // android.view.IWindow
        public void setVsyncRate(int rate) {
        }

        @Override // android.view.IWindow
        public void showInsets(int types, boolean fromIme, ImeTracker.Token statsToken) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (fromIme) {
                ImeTracing.getInstance().triggerClientDump("ViewRootImpl.W#showInsets", viewAncestor.getInsetsController().getHost().getInputMethodManager(), null);
            }
            if (viewAncestor != null) {
                ImeTracker.forLogging().onProgress(statsToken, 28);
                viewAncestor.showInsets(types, fromIme, statsToken);
            } else {
                ImeTracker.forLogging().onFailed(statsToken, 28);
            }
        }

        @Override // android.view.IWindow
        public void hideInsets(int types, boolean fromIme, ImeTracker.Token statsToken) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (fromIme) {
                ImeTracing.getInstance().triggerClientDump("ViewRootImpl.W#hideInsets", viewAncestor.getInsetsController().getHost().getInputMethodManager(), null);
            }
            if (viewAncestor != null) {
                ImeTracker.forLogging().onProgress(statsToken, 29);
                viewAncestor.hideInsets(types, fromIme, statsToken);
            } else {
                ImeTracker.forLogging().onFailed(statsToken, 29);
            }
        }

        @Override // android.view.IWindow
        public void moved(int newX, int newY) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchMoved(newX, newY);
            }
        }

        @Override // android.view.IWindow
        public void dispatchAppVisibility(boolean visible) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchAppVisibility(visible);
            }
        }

        @Override // android.view.IWindow
        public void dispatchGetNewSurface() {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchGetNewSurface();
            }
        }

        private static int checkCallingPermission(String permission) {
            try {
                return ActivityManager.getService().checkPermission(permission, Binder.getCallingPid(), Binder.getCallingUid());
            } catch (RemoteException e) {
                return -1;
            }
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x00ae -> B:107:0x00e8). Please report as a decompilation issue!!! */
        @Override // android.view.IWindow
        public void executeCommand(String command, String parameters, ParcelFileDescriptor out) throws IOException {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                if (viewAncestor.mVivoViewRootImpl == null) {
                    VLog.d(ViewRootImpl.TAG, "No enableLog/disableLog due to null");
                } else if ("enableLog".equals(command) && parameters != null && out == null) {
                    if ("true".equals(parameters)) {
                        VLog.d(ViewRootImpl.TAG, "enableLog for mView : " + viewAncestor.mView);
                        viewAncestor.mVivoViewRootImpl.enableLog(true);
                    } else if ("false".equals(parameters)) {
                        VLog.d(ViewRootImpl.TAG, "disableLog for mView : " + viewAncestor.mView);
                        viewAncestor.mVivoViewRootImpl.enableLog(true);
                    }
                }
                View view = viewAncestor.mView;
                if (view != null) {
                    if (checkCallingPermission(Manifest.permission.DUMP) != 0) {
                        throw new SecurityException("Insufficient permissions to invoke executeCommand() from pid=" + Binder.getCallingPid() + ", uid=" + Binder.getCallingUid());
                    }
                    if (viewAncestor.mVivoViewRootImpl == null || !viewAncestor.mVivoViewRootImpl.dumpViewHierarchy(command, out)) {
                        OutputStream clientStream = null;
                        try {
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            try {
                                clientStream = new ParcelFileDescriptor.AutoCloseOutputStream(out);
                                ViewDebug.dispatchCommand(view, command, parameters, clientStream);
                                clientStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                if (clientStream != null) {
                                    clientStream.close();
                                }
                            }
                        } catch (Throwable th) {
                            if (clientStream != null) {
                                try {
                                    clientStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                }
            }
        }

        @Override // android.view.IWindow
        public void closeSystemDialogs(String reason) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchCloseSystemDialogs(reason);
            }
        }

        @Override // android.view.IWindow
        public void dispatchWallpaperOffsets(float x, float y, float xStep, float yStep, float zoom, boolean sync) {
            if (sync) {
                try {
                    this.mWindowSession.wallpaperOffsetsComplete(asBinder());
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.IWindow
        public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras, boolean sync) {
            if (sync) {
                try {
                    this.mWindowSession.wallpaperCommandComplete(asBinder(), null);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.IWindow
        public void dispatchDragEvent(DragEvent event) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchDragEvent(event);
            }
        }

        @Override // android.view.IWindow
        public void dispatchWindowShown() {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchWindowShown();
            }
        }

        @Override // android.view.IWindow
        public void requestAppKeyboardShortcuts(IResultReceiver receiver, int deviceId) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchRequestKeyboardShortcuts(receiver, deviceId);
            }
        }

        @Override // android.view.IWindow
        public void requestScrollCapture(IScrollCaptureResponseListener listener) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                viewAncestor.dispatchScrollCaptureRequest(listener);
            }
        }

        @Override // android.view.IWindow
        public void dumpWindow(final ParcelFileDescriptor pfd) {
            final ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor == null) {
                return;
            }
            viewAncestor.mHandler.postAtFrontOfQueue(new Runnable() { // from class: android.view.ViewRootImpl$W$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ViewRootImpl.W.lambda$dumpWindow$2(pfd, viewAncestor);
                }
            });
        }

        static /* synthetic */ void lambda$dumpWindow$2(ParcelFileDescriptor pfd, ViewRootImpl viewAncestor) {
            StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskWrites();
            try {
                PrintWriter pw = new FastPrintWriter(new FileOutputStream(pfd.getFileDescriptor()));
                viewAncestor.dump("", pw);
                pw.flush();
            } finally {
                IoUtils.closeQuietly(pfd);
                StrictMode.setThreadPolicy(oldPolicy);
            }
        }

        @Override // android.view.IWindow
        public void dispatchInputEventForCast(InputEvent event) {
            View view;
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null) {
                if ((event instanceof KeyEvent) && ((KeyEvent) event).getKeyCode() == 26) {
                    if (CrossDeviceManager.SUPPORT_MICROSOFT_LTW && (view = viewAncestor.mView) != null) {
                        view.dispatchKeyEvent((KeyEvent) event);
                        return;
                    }
                    return;
                }
                viewAncestor.dispatchInputEvent(event);
            }
        }

        @Override // android.view.IWindow
        public void onSplitHoverStatusChanged(String activity, boolean isActivityHover, boolean inSplitHover) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getVivoInjectInstance() != null) {
                viewAncestor.getVivoInjectInstance().onHoverModeStateChanged(activity, isActivityHover, inSplitHover);
            }
        }

        @Override // android.view.IWindow
        public void onWindowRemoved() {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getVivoInjectInstance() != null) {
                viewAncestor.getVivoInjectInstance().dispatchOnWindowRemovedFromServer();
            }
        }

        @Override // android.view.IWindow
        public void dispatchTransparentWindowException(Bundle bundle) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getVivoInjectInstance() != null) {
                viewAncestor.getVivoInjectInstance().dispatchTransparentWindowException(bundle);
            }
        }

        @Override // android.view.IWindow
        public void notifyScreenRotationAnimState(int state) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getVivoInjectInstance() != null) {
                viewAncestor.getVivoInjectInstance().notifyScreenRotationAnimState(state);
            }
        }

        @Override // android.view.IWindow
        public void notifyIMELayeringTargetChanged(SurfaceControl imeLayerTarget, boolean toHome) {
            ViewRootImpl viewAncestor = this.mViewAncestor.get();
            if (viewAncestor != null && viewAncestor.getVivoInjectInstance() != null) {
                viewAncestor.getVivoInjectInstance().notifyIMELayeringTargetChanged(imeLayerTarget, toHome);
            }
            if (imeLayerTarget != null) {
                imeLayerTarget.release();
            }
        }
    }

    public static final class CalledFromWrongThreadException extends AndroidRuntimeException {
        public CalledFromWrongThreadException(String msg) {
            super(msg);
        }
    }

    static HandlerActionQueue getRunQueue() {
        HandlerActionQueue rq = sRunQueues.get();
        if (rq != null) {
            return rq;
        }
        HandlerActionQueue rq2 = new HandlerActionQueue();
        sRunQueues.set(rq2);
        return rq2;
    }

    private void startDragResizing(Rect initialBounds, boolean fullscreen, Rect systemInsets, Rect stableInsets) {
        if (!this.mDragResizing) {
            this.mDragResizing = true;
            if (this.mUseMTRenderer) {
                for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
                    this.mWindowCallbacks.get(i).onWindowDragResizeStart(initialBounds, fullscreen, systemInsets, stableInsets);
                }
            }
            this.mFullRedrawNeeded = true;
        }
    }

    private void endDragResizing() {
        if (this.mDragResizing) {
            this.mDragResizing = false;
            if (this.mUseMTRenderer) {
                for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
                    this.mWindowCallbacks.get(i).onWindowDragResizeEnd();
                }
            }
            this.mFullRedrawNeeded = true;
        }
    }

    private boolean updateContentDrawBounds() {
        boolean updated = false;
        if (this.mUseMTRenderer) {
            for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
                updated |= this.mWindowCallbacks.get(i).onContentDrawn(this.mWindowAttributes.surfaceInsets.left, this.mWindowAttributes.surfaceInsets.top, this.mWidth, this.mHeight);
            }
        }
        return updated | (this.mDragResizing && this.mReportNextDraw);
    }

    private void requestDrawWindow() {
        if (!this.mUseMTRenderer) {
            return;
        }
        if (this.mReportNextDraw) {
            this.mWindowDrawCountDown = new CountDownLatch(this.mWindowCallbacks.size());
        }
        for (int i = this.mWindowCallbacks.size() - 1; i >= 0; i--) {
            this.mWindowCallbacks.get(i).onRequestDraw(this.mReportNextDraw);
        }
    }

    public SurfaceControl getSurfaceControl() {
        return this.mSurfaceControl;
    }

    public IBinder getInputToken() {
        if (this.mInputEventReceiver == null) {
            return null;
        }
        return this.mInputEventReceiver.getToken();
    }

    @Override // android.view.AttachedSurfaceControl
    public InputTransferToken getInputTransferToken() {
        IBinder inputToken = getInputToken();
        if (inputToken == null) {
            throw new IllegalStateException("Called getInputTransferToken for Window with no input channel");
        }
        return new InputTransferToken(inputToken);
    }

    public IBinder getWindowToken() {
        return this.mAttachInfo.mWindowToken;
    }

    final class AccessibilityInteractionConnectionManager implements AccessibilityManager.AccessibilityStateChangeListener {
        private int mDirectConnectionId = -1;

        AccessibilityInteractionConnectionManager() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean enabled) {
            if (enabled) {
                ensureConnection();
                ViewRootImpl.this.setAccessibilityWindowAttributesIfNeeded();
                if (ViewRootImpl.this.mAttachInfo.mHasWindowFocus && ViewRootImpl.this.mView != null) {
                    ViewRootImpl.this.mView.sendAccessibilityEvent(32);
                    View focusedView = ViewRootImpl.this.mView.findFocus();
                    if (focusedView != null && focusedView != ViewRootImpl.this.mView) {
                        focusedView.sendAccessibilityEvent(8);
                    }
                }
                if (ViewRootImpl.this.mAttachInfo.mLeashedParentToken != null) {
                    ViewRootImpl.this.mAccessibilityManager.associateEmbeddedHierarchy(ViewRootImpl.this.mAttachInfo.mLeashedParentToken, ViewRootImpl.this.mLeashToken);
                    return;
                }
                return;
            }
            ensureNoConnection();
            ViewRootImpl.this.mHandler.obtainMessage(21).sendToTarget();
        }

        public void ensureConnection() {
            boolean registered = ViewRootImpl.this.mAttachInfo.mAccessibilityWindowId != -1;
            if (!registered) {
                ViewRootImpl.this.mAttachInfo.mAccessibilityWindowId = ViewRootImpl.this.mAccessibilityManager.addAccessibilityInteractionConnection(ViewRootImpl.this.mWindow, ViewRootImpl.this.mLeashToken, ViewRootImpl.this.mContext.getPackageName(), new AccessibilityInteractionConnection(ViewRootImpl.this));
            }
        }

        public void ensureNoConnection() {
            boolean registered = ViewRootImpl.this.mAttachInfo.mAccessibilityWindowId != -1;
            if (registered) {
                ViewRootImpl.this.mAttachInfo.mAccessibilityWindowId = -1;
                ViewRootImpl.this.mAccessibilityWindowAttributes = null;
                ViewRootImpl.this.mAccessibilityManager.removeAccessibilityInteractionConnection(ViewRootImpl.this.mWindow);
            }
        }

        public int ensureDirectConnection() {
            if (this.mDirectConnectionId == -1) {
                this.mDirectConnectionId = AccessibilityInteractionClient.addDirectConnection(new AccessibilityInteractionConnection(ViewRootImpl.this), ViewRootImpl.this.mAccessibilityManager);
                ViewRootImpl.this.mAccessibilityManager.notifyAccessibilityStateChanged();
            }
            return this.mDirectConnectionId;
        }

        public void ensureNoDirectConnection() {
            if (this.mDirectConnectionId != -1) {
                AccessibilityInteractionClient.removeConnection(this.mDirectConnectionId);
                this.mDirectConnectionId = -1;
                ViewRootImpl.this.mAccessibilityManager.notifyAccessibilityStateChanged();
            }
        }
    }

    final class HighContrastTextManager implements AccessibilityManager.HighTextContrastChangeListener {
        HighContrastTextManager() {
            ThreadedRenderer.setHighContrastText(ViewRootImpl.this.mAccessibilityManager.isHighTextContrastEnabled());
        }

        @Override // android.view.accessibility.AccessibilityManager.HighTextContrastChangeListener
        public void onHighTextContrastStateChanged(boolean enabled) {
            ThreadedRenderer.setHighContrastText(enabled);
            ViewRootImpl.this.destroyHardwareResources();
            ViewRootImpl.this.invalidate();
        }
    }

    static final class AccessibilityInteractionConnection extends IAccessibilityInteractionConnection.Stub {
        private final WeakReference<ViewRootImpl> mViewRootImpl;

        AccessibilityInteractionConnection(ViewRootImpl viewRootImpl) {
            this.mViewRootImpl = new WeakReference<>(viewRootImpl);
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void findAccessibilityNodeInfoByAccessibilityId(long accessibilityNodeId, Region interactiveRegion, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid, MagnificationSpec spec, float[] matrix, Bundle args) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().findAccessibilityNodeInfoByAccessibilityIdClientThread(accessibilityNodeId, interactiveRegion, interactionId, callback, flags, interrogatingPid, interrogatingTid, spec, matrix, args);
            } else {
                try {
                    callback.setFindAccessibilityNodeInfosResult(null, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void performAccessibilityAction(long accessibilityNodeId, int action, Bundle arguments, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().performAccessibilityActionClientThread(accessibilityNodeId, action, arguments, interactionId, callback, flags, interrogatingPid, interrogatingTid);
            } else {
                try {
                    callback.setPerformAccessibilityActionResult(false, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void findAccessibilityNodeInfosByViewId(long accessibilityNodeId, String viewId, Region interactiveRegion, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid, MagnificationSpec spec, float[] matrix) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().findAccessibilityNodeInfosByViewIdClientThread(accessibilityNodeId, viewId, interactiveRegion, interactionId, callback, flags, interrogatingPid, interrogatingTid, spec, matrix);
            } else {
                try {
                    callback.setFindAccessibilityNodeInfoResult(null, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void findAccessibilityNodeInfosByText(long accessibilityNodeId, String text, Region interactiveRegion, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid, MagnificationSpec spec, float[] matrix) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().findAccessibilityNodeInfosByTextClientThread(accessibilityNodeId, text, interactiveRegion, interactionId, callback, flags, interrogatingPid, interrogatingTid, spec, matrix);
            } else {
                try {
                    callback.setFindAccessibilityNodeInfosResult(null, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void findFocus(long accessibilityNodeId, int focusType, Region interactiveRegion, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid, MagnificationSpec spec, float[] matrix) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().findFocusClientThread(accessibilityNodeId, focusType, interactiveRegion, interactionId, callback, flags, interrogatingPid, interrogatingTid, spec, matrix);
            } else {
                try {
                    callback.setFindAccessibilityNodeInfoResult(null, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void focusSearch(long accessibilityNodeId, int direction, Region interactiveRegion, int interactionId, IAccessibilityInteractionConnectionCallback callback, int flags, int interrogatingPid, long interrogatingTid, MagnificationSpec spec, float[] matrix) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().focusSearchClientThread(accessibilityNodeId, direction, interactiveRegion, interactionId, callback, flags, interrogatingPid, interrogatingTid, spec, matrix);
            } else {
                try {
                    callback.setFindAccessibilityNodeInfoResult(null, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void clearAccessibilityFocus() {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().clearAccessibilityFocusClientThread();
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void notifyOutsideTouch() {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().notifyOutsideTouchClientThread();
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void takeScreenshotOfWindow(int interactionId, ScreenCapture.ScreenCaptureListener listener, IAccessibilityInteractionConnectionCallback callback) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null && viewRootImpl.mView != null) {
                viewRootImpl.getAccessibilityInteractionController().takeScreenshotOfWindowClientThread(interactionId, listener, callback);
            } else {
                try {
                    callback.sendTakeScreenshotOfWindowError(1, interactionId);
                } catch (RemoteException e) {
                }
            }
        }

        @Override // android.view.accessibility.IAccessibilityInteractionConnection
        public void attachAccessibilityOverlayToWindow(SurfaceControl sc, int interactionId, IAccessibilityInteractionConnectionCallback callback) {
            ViewRootImpl viewRootImpl = this.mViewRootImpl.get();
            if (viewRootImpl != null) {
                viewRootImpl.getAccessibilityInteractionController().attachAccessibilityOverlayToWindowClientThread(sc, interactionId, callback);
            }
        }
    }

    public IAccessibilityEmbeddedConnection getAccessibilityEmbeddedConnection() {
        if (this.mAccessibilityEmbeddedConnection == null) {
            this.mAccessibilityEmbeddedConnection = new AccessibilityEmbeddedConnection(this);
        }
        return this.mAccessibilityEmbeddedConnection;
    }

    private class SendWindowContentChangedAccessibilityEvent implements Runnable {
        public OptionalInt mAction;
        private int mChangeTypes;
        public long mLastEventTimeMillis;
        public StackTraceElement[] mOrigin;
        public View mSource;

        /* synthetic */ SendWindowContentChangedAccessibilityEvent(ViewRootImpl viewRootImpl, SendWindowContentChangedAccessibilityEventIA sendWindowContentChangedAccessibilityEventIA) {
            this();
        }

        private SendWindowContentChangedAccessibilityEvent() {
            this.mChangeTypes = 0;
            this.mAction = OptionalInt.empty();
        }

        @Override // java.lang.Runnable
        public void run() {
            View source = this.mSource;
            this.mSource = null;
            if (source == null) {
                Log.e(ViewRootImpl.TAG, "Accessibility content change has no source");
                return;
            }
            if (ViewRootImpl.this.mAccessibilityManager.isEnabled()) {
                this.mLastEventTimeMillis = SystemClock.uptimeMillis();
                AccessibilityEvent event = AccessibilityEvent.obtain();
                event.setEventType(2048);
                event.setContentChangeTypes(this.mChangeTypes);
                if (this.mAction.isPresent()) {
                    event.setAction(this.mAction.getAsInt());
                }
                source.sendAccessibilityEventUnchecked(event);
            } else {
                this.mLastEventTimeMillis = 0L;
            }
            source.resetSubtreeAccessibilityStateChanged();
            this.mChangeTypes = 0;
            this.mAction = OptionalInt.empty();
        }

        public void runOrPost(View source, int changeType) {
            if (ViewRootImpl.this.mHandler.getLooper() != Looper.myLooper()) {
                CalledFromWrongThreadException e = new CalledFromWrongThreadException("Only the original thread that created a view hierarchy can touch its views.");
                Log.e(ViewRootImpl.TAG, "Accessibility content change on non-UI thread. Future Android versions will throw an exception.", e);
                ViewRootImpl.this.mHandler.removeCallbacks(this);
                if (this.mSource != null) {
                    run();
                }
            }
            if (!canContinueThrottle(source, changeType)) {
                removeCallbacksAndRun();
            }
            if (this.mSource != null) {
                if (android.view.accessibility.Flags.fixMergedContentChangeEventV2()) {
                    View newSource = ViewRootImpl.this.getCommonPredecessor(this.mSource, source);
                    if (newSource != null) {
                        newSource = newSource.getSelfOrParentImportantForA11y();
                    }
                    if (newSource == null) {
                        newSource = source;
                    }
                    this.mChangeTypes |= changeType;
                    if (this.mSource != newSource) {
                        this.mChangeTypes |= 1;
                        this.mSource = newSource;
                    }
                } else {
                    View predecessor = ViewRootImpl.this.getCommonPredecessor(this.mSource, source);
                    if (predecessor != null) {
                        predecessor = predecessor.getSelfOrParentImportantForA11y();
                    }
                    this.mSource = predecessor != null ? predecessor : source;
                    this.mChangeTypes |= changeType;
                }
                int performingAction = ViewRootImpl.this.mAccessibilityManager.getPerformingAction();
                if (performingAction != 0) {
                    if (this.mAction.isEmpty()) {
                        this.mAction = OptionalInt.of(performingAction);
                        return;
                    } else {
                        if (this.mAction.getAsInt() != performingAction) {
                            this.mAction = OptionalInt.of(0);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            this.mSource = source;
            this.mChangeTypes = changeType;
            if (ViewRootImpl.this.mAccessibilityManager.getPerformingAction() != 0) {
                this.mAction = OptionalInt.of(ViewRootImpl.this.mAccessibilityManager.getPerformingAction());
            }
            long timeSinceLastMillis = SystemClock.uptimeMillis() - this.mLastEventTimeMillis;
            long minEventIntervalMillis = ViewConfiguration.getSendRecurringAccessibilityEventsInterval();
            if (timeSinceLastMillis >= minEventIntervalMillis) {
                removeCallbacksAndRun();
            } else {
                ViewRootImpl.this.mHandler.postDelayed(this, minEventIntervalMillis - timeSinceLastMillis);
            }
        }

        public void removeCallbacksAndRun() {
            ViewRootImpl.this.mHandler.removeCallbacks(this);
            run();
        }

        private boolean canContinueThrottle(View source, int changeType) {
            if (!android.view.accessibility.Flags.reduceWindowContentChangedEventThrottle() || this.mSource == null || this.mSource == source) {
                return true;
            }
            return changeType == 1 && this.mChangeTypes == 1;
        }
    }

    private static class UnhandledKeyManager {
        private final SparseArray<WeakReference<View>> mCapturedKeys;
        private WeakReference<View> mCurrentReceiver;
        private boolean mDispatched;

        /* synthetic */ UnhandledKeyManager(UnhandledKeyManagerIA unhandledKeyManagerIA) {
            this();
        }

        private UnhandledKeyManager() {
            this.mDispatched = true;
            this.mCapturedKeys = new SparseArray<>();
            this.mCurrentReceiver = null;
        }

        boolean dispatch(View root, KeyEvent event) {
            if (this.mDispatched) {
                return false;
            }
            try {
                Trace.traceBegin(8L, "UnhandledKeyEvent dispatch");
                this.mDispatched = true;
                View consumer = root.dispatchUnhandledKeyEvent(event);
                if (event.getAction() == 0) {
                    int keycode = event.getKeyCode();
                    if (consumer != null && !KeyEvent.isModifierKey(keycode)) {
                        this.mCapturedKeys.put(keycode, new WeakReference<>(consumer));
                    }
                }
                return consumer != null;
            } finally {
                Trace.traceEnd(8L);
            }
        }

        void preDispatch(KeyEvent event) {
            int idx;
            this.mCurrentReceiver = null;
            if (event.getAction() == 1 && (idx = this.mCapturedKeys.indexOfKey(event.getKeyCode())) >= 0) {
                this.mCurrentReceiver = this.mCapturedKeys.valueAt(idx);
                this.mCapturedKeys.removeAt(idx);
            }
        }

        boolean preViewDispatch(KeyEvent event) {
            this.mDispatched = false;
            if (this.mCurrentReceiver == null) {
                this.mCurrentReceiver = this.mCapturedKeys.get(event.getKeyCode());
            }
            if (this.mCurrentReceiver == null) {
                return false;
            }
            View target = this.mCurrentReceiver.get();
            if (event.getAction() == 1) {
                this.mCurrentReceiver = null;
            }
            if (target != null && target.isAttachedToWindow()) {
                target.onUnhandledKeyEvent(event);
            }
            return true;
        }
    }

    public void setDisplayDecoration(boolean displayDecoration) {
        if (displayDecoration == this.mDisplayDecorationCached) {
            return;
        }
        this.mDisplayDecorationCached = displayDecoration;
        if (this.mSurfaceControl.isValid()) {
            updateDisplayDecoration();
        }
    }

    private void updateDisplayDecoration() {
        this.mTransaction.setDisplayDecoration(this.mSurfaceControl, this.mDisplayDecorationCached).apply();
    }

    public void dispatchBlurRegions(float[][] regionCopy, long frameNumber) {
        SurfaceControl surfaceControl = getSurfaceControl();
        if (!surfaceControl.isValid()) {
            return;
        }
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.markTraceBegin("WindowBlur dispatchBlurRegions, frameNumber: " + frameNumber + ", region length: " + regionCopy.length);
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setBlurRegions(surfaceControl, regionCopy);
        if (this.mBlastBufferQueue != null) {
            this.mBlastBufferQueue.mergeWithNextTransaction(transaction, frameNumber);
        }
        setHasWindowBlurViews(regionCopy.length > 0);
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.markTraceEnd();
        }
    }

    public BackgroundBlurDrawable createBackgroundBlurDrawable() {
        return this.mBlurRegionAggregator.createBackgroundBlurDrawable(this.mContext);
    }

    @Override // android.view.ViewParent
    public void onDescendantUnbufferedRequested() {
        this.mUnbufferedInputSource = this.mView.mUnbufferedInputSource;
    }

    int getSurfaceSequenceId() {
        return this.mSurfaceSequenceId;
    }

    public void mergeWithNextTransaction(SurfaceControl.Transaction t, long frameNumber) {
        if (this.mBlastBufferQueue != null) {
            this.mBlastBufferQueue.mergeWithNextTransaction(t, frameNumber);
        } else {
            t.apply();
        }
    }

    @Override // android.view.AttachedSurfaceControl
    public SurfaceControl.Transaction buildReparentTransaction(SurfaceControl child) {
        if (this.mSurfaceControl.isValid()) {
            SurfaceControl.Transaction t = new SurfaceControl.Transaction();
            return t.reparent(child, updateAndGetBoundsLayer(t));
        }
        return null;
    }

    @Override // android.view.AttachedSurfaceControl
    public boolean applyTransactionOnDraw(SurfaceControl.Transaction t) {
        if (this.mRemoved || !isHardwareEnabled()) {
            logAndTrace("applyTransactionOnDraw applyImmediately");
            t.apply();
        } else {
            Trace.instant(8L, "applyTransactionOnDraw-" + this.mTag);
            this.mPendingTransaction.merge(t);
            this.mHasPendingTransactions = true;
        }
        return true;
    }

    @Override // android.view.AttachedSurfaceControl
    public int getBufferTransformHint() {
        if (com.android.window.flags.Flags.enableBufferTransformHintFromDisplay()) {
            return this.mPreviousTransformHint;
        }
        if (this.mSurfaceControl.isValid()) {
            return this.mSurfaceControl.getTransformHint();
        }
        return 0;
    }

    @Override // android.view.AttachedSurfaceControl
    public void addOnBufferTransformHintChangedListener(AttachedSurfaceControl.OnBufferTransformHintChangedListener listener) {
        Objects.requireNonNull(listener);
        if (this.mTransformHintListeners.contains(listener)) {
            throw new IllegalArgumentException("attempt to call addOnBufferTransformHintChangedListener() with a previously registered listener");
        }
        this.mTransformHintListeners.add(listener);
    }

    @Override // android.view.AttachedSurfaceControl
    public void removeOnBufferTransformHintChangedListener(AttachedSurfaceControl.OnBufferTransformHintChangedListener listener) {
        Objects.requireNonNull(listener);
        this.mTransformHintListeners.remove(listener);
    }

    private void dispatchTransformHintChanged(int hint) {
        if (this.mTransformHintListeners.isEmpty()) {
            return;
        }
        ArrayList<AttachedSurfaceControl.OnBufferTransformHintChangedListener> listeners = (ArrayList) this.mTransformHintListeners.clone();
        for (int i = 0; i < listeners.size(); i++) {
            AttachedSurfaceControl.OnBufferTransformHintChangedListener listener = listeners.get(i);
            listener.onBufferTransformHintChanged(hint);
        }
    }

    public void requestCompatCameraControl(boolean showControl, boolean transformationApplied, ICompatCameraControlCallback callback) {
        this.mActivityConfigCallback.requestCompatCameraControl(showControl, transformationApplied, callback);
    }

    boolean wasRelayoutRequested() {
        return this.mRelayoutRequested;
    }

    void forceWmRelayout() {
        this.mForceNextWindowRelayout = true;
        scheduleTraversals();
    }

    public WindowOnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        return this.mOnBackInvokedDispatcher;
    }

    @Override // android.view.ViewParent
    public OnBackInvokedDispatcher findOnBackInvokedDispatcherForChild(View child, View requester) {
        return getOnBackInvokedDispatcher();
    }

    private void registerBackCallbackOnWindow() {
        this.mOnBackInvokedDispatcher.attachToWindow(this.mWindowSession, this.mWindow, this.mImeBackAnimationController);
    }

    private void sendBackKeyEvent(int action) {
        long when = SystemClock.uptimeMillis();
        KeyEvent ev = new KeyEvent(when, when, action, 4, 0, 0, -1, 0, 72, 257);
        enqueueInputEvent(ev, null, 0, true);
    }

    private void registerCompatOnBackInvokedCallback() {
        this.mCompatOnBackInvokedCallback = new CompatOnBackInvokedCallback() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda11
            @Override // android.window.CompatOnBackInvokedCallback, android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                this.f$0.lambda$registerCompatOnBackInvokedCallback$11();
            }
        };
        if (this.mOnBackInvokedDispatcher.hasImeOnBackInvokedDispatcher()) {
            Log.d(TAG, "Skip registering CompatOnBackInvokedCallback on IME dispatcher");
        } else {
            this.mOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.mCompatOnBackInvokedCallback);
        }
    }

    public /* synthetic */ void lambda$registerCompatOnBackInvokedCallback$11() {
        try {
            processingBackKey(true);
            sendBackKeyEvent(0);
            sendBackKeyEvent(1);
        } finally {
            processingBackKey(false);
        }
    }

    @Override // android.view.AttachedSurfaceControl
    public void setTouchableRegion(Region r) {
        if (r != null) {
            this.mTouchableRegion = new Region(r);
        } else {
            this.mTouchableRegion = null;
        }
        this.mLastGivenInsets.reset();
        requestLayout();
    }

    public IWindowSession getWindowSession() {
        return this.mWindowSession;
    }

    private void registerCallbacksForSync(boolean syncBuffer, SurfaceSyncGroup surfaceSyncGroup) {
        SurfaceControl.Transaction t;
        if (!isHardwareEnabled()) {
            return;
        }
        if (DEBUG_BLAST) {
            Log.d(this.mTag, "registerCallbacksForSync syncBuffer=" + syncBuffer);
        }
        if (this.mHasPendingTransactions) {
            t = new SurfaceControl.Transaction();
            t.merge(this.mPendingTransaction);
        } else {
            t = null;
        }
        this.mAttachInfo.mThreadedRenderer.registerRtFrameCallback(new AnonymousClass13(t, surfaceSyncGroup, syncBuffer));
    }

    /* renamed from: android.view.ViewRootImpl$13 */
    class AnonymousClass13 implements HardwareRenderer.FrameDrawingCallback {
        final /* synthetic */ SurfaceSyncGroup val$surfaceSyncGroup;
        final /* synthetic */ boolean val$syncBuffer;
        final /* synthetic */ SurfaceControl.Transaction val$t;

        AnonymousClass13(SurfaceControl.Transaction transaction, SurfaceSyncGroup surfaceSyncGroup, boolean z) {
            this.val$t = transaction;
            this.val$surfaceSyncGroup = surfaceSyncGroup;
            this.val$syncBuffer = z;
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public void onFrameDraw(long frame) {
        }

        @Override // android.graphics.HardwareRenderer.FrameDrawingCallback
        public HardwareRenderer.FrameCommitCallback onFrameDraw(int syncResult, final long frame) {
            if (ViewRootImpl.DEBUG_BLAST) {
                Log.d(ViewRootImpl.this.mTag, "Received frameDrawingCallback syncResult=" + syncResult + " frameNum=" + frame + MediaMetrics.SEPARATOR);
            }
            if (this.val$t != null) {
                ViewRootImpl.this.mergeWithNextTransaction(this.val$t, frame);
            }
            if ((syncResult & 6) != 0) {
                this.val$surfaceSyncGroup.addTransaction(ViewRootImpl.this.mBlastBufferQueue.gatherPendingTransactions(frame));
                this.val$surfaceSyncGroup.markSyncReady();
                return null;
            }
            if (ViewRootImpl.DEBUG_BLAST) {
                Log.d(ViewRootImpl.this.mTag, "Setting up sync and frameCommitCallback");
            }
            if (this.val$syncBuffer) {
                BLASTBufferQueue bLASTBufferQueue = ViewRootImpl.this.mBlastBufferQueue;
                final SurfaceSyncGroup surfaceSyncGroup = this.val$surfaceSyncGroup;
                boolean result = bLASTBufferQueue.syncNextTransaction(new Consumer() { // from class: android.view.ViewRootImpl$13$$ExternalSyntheticLambda2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$onFrameDraw$2(surfaceSyncGroup, (SurfaceControl.Transaction) obj);
                    }
                });
                if (!result) {
                    Log.w(ViewRootImpl.this.mTag, "Unable to syncNextTransaction. Possibly something else is trying to sync?");
                    this.val$surfaceSyncGroup.markSyncReady();
                }
            }
            final SurfaceSyncGroup surfaceSyncGroup2 = this.val$surfaceSyncGroup;
            final boolean z = this.val$syncBuffer;
            return new HardwareRenderer.FrameCommitCallback() { // from class: android.view.ViewRootImpl$13$$ExternalSyntheticLambda3
                @Override // android.graphics.HardwareRenderer.FrameCommitCallback
                public final void onFrameCommit(boolean z2) {
                    this.f$0.lambda$onFrameDraw$3(frame, surfaceSyncGroup2, z, z2);
                }
            };
        }

        public /* synthetic */ void lambda$onFrameDraw$0() {
            Log.e(ViewRootImpl.this.mTag, "Failed to submit the sync transaction after 4s. Likely to ANR soon");
        }

        public /* synthetic */ void lambda$onFrameDraw$2(SurfaceSyncGroup surfaceSyncGroup, SurfaceControl.Transaction transaction) {
            final Runnable timeoutRunnable = new Runnable() { // from class: android.view.ViewRootImpl$13$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onFrameDraw$0();
                }
            };
            ViewRootImpl.this.mHandler.postDelayed(timeoutRunnable, Build.HW_TIMEOUT_MULTIPLIER * 4000);
            transaction.addTransactionCommittedListener(ViewRootImpl.this.mSimpleExecutor, new SurfaceControl.TransactionCommittedListener() { // from class: android.view.ViewRootImpl$13$$ExternalSyntheticLambda1
                @Override // android.view.SurfaceControl.TransactionCommittedListener
                public final void onTransactionCommitted() {
                    this.f$0.lambda$onFrameDraw$1(timeoutRunnable);
                }
            });
            surfaceSyncGroup.addTransaction(transaction);
            surfaceSyncGroup.markSyncReady();
        }

        public /* synthetic */ void lambda$onFrameDraw$1(Runnable timeoutRunnable) {
            ViewRootImpl.this.mHandler.removeCallbacks(timeoutRunnable);
        }

        public /* synthetic */ void lambda$onFrameDraw$3(long frame, SurfaceSyncGroup surfaceSyncGroup, boolean syncBuffer, boolean didProduceBuffer) {
            if (ViewRootImpl.DEBUG_BLAST) {
                Log.d(ViewRootImpl.this.mTag, "Received frameCommittedCallback lastAttemptedDrawFrameNum=" + frame + " didProduceBuffer=" + didProduceBuffer);
            }
            if (ViewRootImpl.this.mboostfwkAdapter != null && !ViewRootImpl.this.mboostfwkAdapter.isFrameScenarioNull()) {
                ViewRootImpl.this.mboostfwkAdapter.setRenderThreadId();
            }
            if (!didProduceBuffer) {
                ViewRootImpl.this.mBlastBufferQueue.clearSyncTransaction();
                surfaceSyncGroup.addTransaction(ViewRootImpl.this.mBlastBufferQueue.gatherPendingTransactions(frame));
                surfaceSyncGroup.markSyncReady();
            } else if (!syncBuffer) {
                surfaceSyncGroup.markSyncReady();
            }
        }
    }

    private void safeguardOverlappingSyncs(final SurfaceSyncGroup activeSurfaceSyncGroup) {
        final SurfaceSyncGroup safeguardSsg = new SurfaceSyncGroup("Safeguard-" + this.mTag);
        safeguardSsg.toggleTimeout(false);
        synchronized (this.mPreviousSyncSafeguardLock) {
            if (this.mPreviousSyncSafeguard != null) {
                activeSurfaceSyncGroup.add(this.mPreviousSyncSafeguard, (Runnable) null);
                activeSurfaceSyncGroup.toggleTimeout(false);
                this.mPreviousSyncSafeguard.addSyncCompleteCallback(this.mSimpleExecutor, new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        activeSurfaceSyncGroup.toggleTimeout(true);
                    }
                });
            }
            this.mPreviousSyncSafeguard = safeguardSsg;
        }
        SurfaceControl.Transaction t = new SurfaceControl.Transaction();
        t.addTransactionCommittedListener(this.mSimpleExecutor, new SurfaceControl.TransactionCommittedListener() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda7
            @Override // android.view.SurfaceControl.TransactionCommittedListener
            public final void onTransactionCommitted() {
                this.f$0.lambda$safeguardOverlappingSyncs$13(safeguardSsg);
            }
        });
        activeSurfaceSyncGroup.addTransaction(t);
    }

    public /* synthetic */ void lambda$safeguardOverlappingSyncs$13(SurfaceSyncGroup safeguardSsg) {
        safeguardSsg.markSyncReady();
        synchronized (this.mPreviousSyncSafeguardLock) {
            if (this.mPreviousSyncSafeguard == safeguardSsg) {
                this.mPreviousSyncSafeguard = null;
            }
        }
    }

    @Override // android.view.AttachedSurfaceControl
    public SurfaceSyncGroup getOrCreateSurfaceSyncGroup() {
        boolean newSyncGroup = false;
        if (this.mActiveSurfaceSyncGroup == null) {
            this.mActiveSurfaceSyncGroup = new SurfaceSyncGroup(this.mTag);
            this.mActiveSurfaceSyncGroup.setAddedToSyncListener(new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$getOrCreateSurfaceSyncGroup$15();
                }
            });
            newSyncGroup = true;
        }
        Trace.instant(8L, "getOrCreateSurfaceSyncGroup isNew=" + newSyncGroup + " " + this.mTag);
        if (DEBUG_BLAST) {
            if (newSyncGroup) {
                Log.d(this.mTag, "Creating new active sync group " + this.mActiveSurfaceSyncGroup.getName());
            } else {
                Log.d(this.mTag, "Return already created active sync group " + this.mActiveSurfaceSyncGroup.getName());
            }
        }
        this.mNumPausedForSync++;
        this.mHandler.removeMessages(37);
        this.mHandler.sendEmptyMessageDelayed(37, Build.HW_TIMEOUT_MULTIPLIER * 1000);
        return this.mActiveSurfaceSyncGroup;
    }

    public /* synthetic */ void lambda$getOrCreateSurfaceSyncGroup$15() {
        Runnable runnable = new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getOrCreateSurfaceSyncGroup$14();
            }
        };
        if (Thread.currentThread() == this.mThread) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    public /* synthetic */ void lambda$getOrCreateSurfaceSyncGroup$14() {
        if (this.mNumPausedForSync > 0) {
            this.mNumPausedForSync--;
        }
        if (this.mNumPausedForSync == 0) {
            this.mHandler.removeMessages(37);
            if (!this.mIsInTraversal) {
                scheduleTraversals();
            }
        }
    }

    private void updateSyncInProgressCount(SurfaceSyncGroup syncGroup) {
        if (this.mAttachInfo.mThreadedRenderer == null) {
            return;
        }
        synchronized (sSyncProgressLock) {
            int i = sNumSyncsInProgress;
            sNumSyncsInProgress = i + 1;
            if (i == 0) {
                HardwareRenderer.setRtAnimationsEnabled(false);
            }
        }
        syncGroup.addSyncCompleteCallback(this.mSimpleExecutor, new Runnable() { // from class: android.view.ViewRootImpl$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                ViewRootImpl.lambda$updateSyncInProgressCount$16();
            }
        });
    }

    static /* synthetic */ void lambda$updateSyncInProgressCount$16() {
        synchronized (sSyncProgressLock) {
            int i = sNumSyncsInProgress - 1;
            sNumSyncsInProgress = i;
            if (i == 0) {
                HardwareRenderer.setRtAnimationsEnabled(true);
            }
        }
    }

    void addToSync(SurfaceSyncGroup syncable) {
        if (this.mActiveSurfaceSyncGroup == null) {
            return;
        }
        this.mActiveSurfaceSyncGroup.add(syncable, (Runnable) null);
    }

    @Override // android.view.AttachedSurfaceControl
    public void setChildBoundingInsets(Rect insets) {
        if (insets.left < 0 || insets.top < 0 || insets.right < 0 || insets.bottom < 0) {
            throw new IllegalArgumentException("Negative insets passed to setChildBoundingInsets.");
        }
        this.mChildBoundingInsets.set(insets);
        this.mChildBoundingInsetsChanged = true;
        scheduleTraversals();
    }

    public void logAndTrace(String msg) {
        if (Trace.isTagEnabled(8L)) {
            Trace.instant(8L, this.mTag + NativeLibraryHelper.CLEAR_ABI_OVERRIDE + msg);
        }
        if (DEBUG_BLAST) {
            Log.d(this.mTag, msg);
        }
        EventLog.writeEvent(60004, this.mTag, msg);
    }

    public void updateFrameRateFromThreadedRendererViews() {
        ArrayList<View> views = this.mThreadedRendererViews;
        for (int i = views.size() - 1; i >= 0; i--) {
            View view = views.get(i);
            View.AttachInfo attachInfo = view.mAttachInfo;
            if (attachInfo == null || attachInfo.mViewRootImpl != this) {
                views.remove(i);
            } else {
                view.votePreferredFrameRate();
            }
        }
    }

    private void setCategoryFromCategoryCounts() {
        switch (this.mPreferredFrameRateCategory) {
            case 2:
                this.mFrameRateCategoryLowCount = 5;
                break;
            case 3:
                this.mFrameRateCategoryNormalCount = 5;
                break;
            case 4:
                this.mFrameRateCategoryHighHintCount = 5;
                break;
            case 5:
                this.mFrameRateCategoryHighCount = 5;
                break;
        }
        if (intermittentUpdateState() == 0) {
            return;
        }
        if (this.mFrameRateCategoryHighCount > 0) {
            this.mPreferredFrameRateCategory = 5;
            return;
        }
        if (this.mFrameRateCategoryHighHintCount > 0) {
            this.mPreferredFrameRateCategory = 4;
        } else if (this.mFrameRateCategoryNormalCount > 0) {
            this.mPreferredFrameRateCategory = 3;
        } else if (this.mFrameRateCategoryLowCount > 0) {
            this.mPreferredFrameRateCategory = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setPreferredFrameRateCategory(int r12) {
        /*
            r11 = this;
            boolean r0 = r11.shouldSetFrameRateCategory()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r11.mIsFrameRateBoosting
            if (r0 != 0) goto L22
            boolean r0 = r11.mInsetsAnimationRunning
            if (r0 == 0) goto L10
            goto L22
        L10:
            boolean r0 = r11.mIsTouchBoosting
            if (r0 == 0) goto L1c
            r0 = 4
            if (r12 >= r0) goto L1c
            r0 = 4
            r1 = 150994944(0x9000000, float:1.540744E-33)
            r2 = 0
            goto L26
        L1c:
            r0 = r12
            int r1 = r11.mFrameRateCategoryChangeReason
            java.lang.String r2 = r11.mFrameRateCategoryView
            goto L26
        L22:
            r0 = 5
            r1 = 134217728(0x8000000, float:3.85186E-34)
            r2 = 0
        L26:
            r3 = 0
            r4 = 8
            if (r0 == 0) goto L98
            int r6 = r11.mLastPreferredFrameRateCategory     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            if (r6 == r0) goto L98
            boolean r6 = android.os.Trace.isTagEnabled(r4)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r3 = r6
            if (r3 == 0) goto L6e
            java.lang.String r6 = reasonToString(r1)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            if (r2 != 0) goto L3f
            java.lang.String r7 = "-"
            goto L40
        L3f:
            r7 = r2
        L40:
            java.lang.String r8 = categoryToString(r0)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r9.<init>()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r10 = "ViewRootImpl#setFrameRateCategory "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.StringBuilder r9 = r9.append(r8)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r10 = ", reason "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.StringBuilder r9 = r9.append(r6)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r10 = ", "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.StringBuilder r9 = r9.append(r7)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            android.os.Trace.traceBegin(r4, r9)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
        L6e:
            boolean r6 = android.view.ViewRootImpl.sToolkitFrameRateFunctionEnablingReadOnlyFlagValue     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            if (r6 == 0) goto L7e
            android.view.SurfaceControl$Transaction r6 = r11.mFrameRateTransaction     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            android.view.SurfaceControl r7 = r11.mSurfaceControl     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r8 = 0
            android.view.SurfaceControl$Transaction r6 = r6.setFrameRateCategory(r7, r0, r8)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r6.applyAsyncUnsafe()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
        L7e:
            r11.mLastPreferredFrameRateCategory = r0     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            goto L98
        L81:
            r6 = move-exception
            goto L92
        L83:
            r6 = move-exception
            java.lang.String r7 = r11.mTag     // Catch: java.lang.Throwable -> L81
            java.lang.String r8 = "Unable to set frame rate category"
            android.util.Log.e(r7, r8, r6)     // Catch: java.lang.Throwable -> L81
            if (r3 == 0) goto L9b
        L8e:
            android.os.Trace.traceEnd(r4)
            goto L9b
        L92:
            if (r3 == 0) goto L97
            android.os.Trace.traceEnd(r4)
        L97:
            throw r6
        L98:
            if (r3 == 0) goto L9b
            goto L8e
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ViewRootImpl.setPreferredFrameRateCategory(int):void");
    }

    private static String categoryToString(int frameRateCategory) {
        switch (frameRateCategory) {
            case 1:
                return "no preference";
            case 2:
                return "low";
            case 3:
                return "normal";
            case 4:
                return "high hint";
            case 5:
                return "high";
            default:
                return "default";
        }
    }

    private static String reasonToString(int reason) {
        switch (reason) {
            case 0:
                return "unknown";
            case 16777216:
                return "small";
            case 33554432:
                return "intermittent";
            case 50331648:
                return Slice.HINT_LARGE;
            case 67108864:
                return "requested";
            case 83886080:
                return "invalid frame rate";
            case 100663296:
                return "velocity";
            case 134217728:
                return "boost";
            case 150994944:
                return "touch";
            case 167772160:
                return "conflicted";
            default:
                String str = String.valueOf(reason);
                return str;
        }
    }

    public void setPreferredFrameRate(float preferredFrameRate) {
        if (!shouldSetFrameRate() || preferredFrameRate < 0.0f) {
            return;
        }
        boolean traceFrameRate = false;
        try {
            try {
                if (this.mLastPreferredFrameRate != preferredFrameRate) {
                    traceFrameRate = Trace.isTagEnabled(8L);
                    if (traceFrameRate) {
                        Trace.traceBegin(8L, "ViewRootImpl#setFrameRate " + preferredFrameRate + " compatibility " + this.mFrameRateCompatibility);
                    }
                    if (sToolkitFrameRateFunctionEnablingReadOnlyFlagValue) {
                        if (preferredFrameRate > 0.0f) {
                            this.mFrameRateTransaction.setFrameRate(this.mSurfaceControl, preferredFrameRate, this.mFrameRateCompatibility);
                        } else {
                            this.mFrameRateTransaction.clearFrameRate(this.mSurfaceControl);
                        }
                        this.mFrameRateTransaction.applyAsyncUnsafe();
                    }
                    this.mLastPreferredFrameRate = preferredFrameRate;
                }
                if (!traceFrameRate) {
                    return;
                }
            } catch (Exception e) {
                Log.e(this.mTag, "Unable to set frame rate", e);
                if (!traceFrameRate) {
                    return;
                }
            }
            Trace.traceEnd(8L);
        } catch (Throwable th) {
            if (traceFrameRate) {
                Trace.traceEnd(8L);
            }
            throw th;
        }
    }

    private boolean shouldSetFrameRateCategory() {
        return shouldEnableDvrr() && this.mSurface.isValid() && shouldEnableDvrr();
    }

    private boolean shouldSetFrameRate() {
        return shouldEnableDvrr() && this.mSurface.isValid() && this.mPreferredFrameRate >= 0.0f && !this.mIsFrameRateConflicted;
    }

    public boolean shouldTouchBoost(int motionEventAction, int windowType) {
        boolean desiredAction = motionEventAction != 4;
        boolean undesiredType = windowType == 2011 && sToolkitFrameRateTypingReadOnlyFlagValue;
        return desiredAction && !undesiredType && shouldEnableDvrr() && getFrameRateBoostOnTouchEnabled();
    }

    public void votePreferredFrameRateCategory(int frameRateCategory, int reason, View view) {
        if (frameRateCategory > this.mPreferredFrameRateCategory) {
            this.mPreferredFrameRateCategory = frameRateCategory;
            this.mFrameRateCategoryChangeReason = reason;
        }
        this.mDrawnThisFrame = true;
    }

    public void addThreadedRendererView(View view) {
        if (shouldEnableDvrr() && !this.mThreadedRendererViews.contains(view)) {
            this.mThreadedRendererViews.add(view);
        }
    }

    public void removeThreadedRendererView(View view) {
        this.mThreadedRendererViews.remove(view);
        if (shouldEnableDvrr() && !this.mInvalidationIdleMessagePosted && sSurfaceFlingerBugfixFlagValue) {
            this.mInvalidationIdleMessagePosted = true;
            this.mHandler.sendEmptyMessageDelayed(40, 750L);
        }
    }

    int intermittentUpdateState() {
        if (this.mMinusOneFrameIntervalMillis + this.mMinusTwoFrameIntervalMillis < 100) {
            return 1;
        }
        if (this.mInfrequentUpdateCount == 2) {
            return 0;
        }
        return -1;
    }

    public boolean shouldCheckFrameRateCategory() {
        return this.mPreferredFrameRateCategory < 5;
    }

    public boolean shouldCheckFrameRate(boolean isDirect) {
        return this.mPreferredFrameRate < 120.0f || !(isDirect || sToolkitFrameRateVelocityMappingReadOnlyFlagValue || this.mPreferredFrameRateCategory >= 5);
    }

    public void votePreferredFrameRate(float frameRate, int frameRateCompatibility) {
        float nextFrameRate;
        int nextFrameRateCompatibility;
        if (frameRate <= 0.0f) {
            return;
        }
        if (frameRateCompatibility == 103) {
            this.mIsTouchBoosting = false;
            this.mIsFrameRateBoosting = false;
            if (!sToolkitFrameRateVelocityMappingReadOnlyFlagValue) {
                this.mPreferredFrameRateCategory = 5;
                this.mFrameRateCategoryHighCount = 5;
                this.mFrameRateCategoryChangeReason = 100663296;
                this.mFrameRateCategoryView = null;
                this.mDrawnThisFrame = true;
                return;
            }
        }
        if (frameRate > this.mPreferredFrameRate) {
            nextFrameRate = frameRate;
            nextFrameRateCompatibility = frameRateCompatibility;
        } else {
            nextFrameRate = this.mPreferredFrameRate;
            nextFrameRateCompatibility = this.mFrameRateCompatibility;
        }
        if (this.mPreferredFrameRate > 0.0f && this.mPreferredFrameRate % frameRate != 0.0f && frameRate % this.mPreferredFrameRate != 0.0f) {
            this.mIsFrameRateConflicted = true;
            if (nextFrameRate > 60.0f && this.mFrameRateCategoryHighCount != 5) {
                this.mFrameRateCategoryHighCount = 5;
                this.mFrameRateCategoryChangeReason = 167772160;
                this.mFrameRateCategoryView = null;
            } else if (this.mFrameRateCategoryHighCount == 0 && this.mFrameRateCategoryHighHintCount == 0 && this.mFrameRateCategoryNormalCount < 5) {
                this.mFrameRateCategoryNormalCount = 5;
                this.mFrameRateCategoryChangeReason = 167772160;
                this.mFrameRateCategoryView = null;
            }
        }
        this.mPreferredFrameRate = nextFrameRate;
        this.mFrameRateCompatibility = nextFrameRateCompatibility;
        this.mDrawnThisFrame = true;
    }

    public int getPreferredFrameRateCategory() {
        return this.mPreferredFrameRateCategory;
    }

    public int getLastPreferredFrameRateCategory() {
        return this.mLastPreferredFrameRateCategory;
    }

    public float getPreferredFrameRate() {
        return this.mPreferredFrameRate >= 0.0f ? this.mPreferredFrameRate : this.mLastPreferredFrameRate;
    }

    public float getLastPreferredFrameRate() {
        return this.mLastPreferredFrameRate;
    }

    public boolean getIsTouchBoosting() {
        return this.mIsTouchBoosting;
    }

    public int getFrameRateCompatibility() {
        return this.mFrameRateCompatibility;
    }

    public boolean getIsFrameRateBoosting() {
        return this.mIsFrameRateBoosting;
    }

    public boolean getFrameRateBoostOnTouchEnabled() {
        return this.mWindowAttributes.getFrameRateBoostOnTouchEnabled();
    }

    private void boostFrameRate(int boostTimeOut) {
        this.mIsFrameRateBoosting = true;
        this.mHandler.removeMessages(39);
        this.mHandler.sendEmptyMessageDelayed(39, boostTimeOut);
    }

    void setBackKeyCallbackForWindowlessWindow(Predicate<KeyEvent> callback) {
        this.mWindowlessBackKeyCallback = callback;
    }

    void recordViewPercentage(float percentage) {
        if (Trace.isEnabled()) {
            this.mLargestChildPercentage = Math.max(percentage, this.mLargestChildPercentage);
        }
    }

    public boolean isFrameRatePowerSavingsBalanced() {
        if (sToolkitSetFrameRateReadOnlyFlagValue) {
            return this.mWindowAttributes.isFrameRatePowerSavingsBalanced();
        }
        return true;
    }

    public boolean isFrameRateConflicted() {
        return this.mIsFrameRateConflicted;
    }

    private boolean shouldEnableDvrr() {
        return sEnableVrr && sToolkitFrameRateViewEnablingReadOnlyFlagValue && sToolkitSetFrameRateReadOnlyFlagValue && isFrameRatePowerSavingsBalanced();
    }

    private void removeVrrMessages() {
        this.mHandler.removeMessages(39);
        this.mHandler.removeMessages(42);
        if (this.mInvalidationIdleMessagePosted && sSurfaceFlingerBugfixFlagValue) {
            this.mInvalidationIdleMessagePosted = false;
            this.mHandler.removeMessages(40);
        }
    }

    private void updateInfrequentCount() {
        long currentTimeMillis = this.mAttachInfo.mDrawingTime;
        int timeIntervalMillis = (int) Math.min(2147483647L, currentTimeMillis - this.mLastUpdateTimeMillis);
        this.mMinusTwoFrameIntervalMillis = this.mMinusOneFrameIntervalMillis;
        this.mMinusOneFrameIntervalMillis = timeIntervalMillis;
        this.mLastUpdateTimeMillis = currentTimeMillis;
        if (this.mThreadedRendererViews.isEmpty() && this.mMinusTwoFrameIntervalMillis + timeIntervalMillis >= 100) {
            int infrequentUpdateCount = this.mInfrequentUpdateCount;
            this.mInfrequentUpdateCount = infrequentUpdateCount == 2 ? infrequentUpdateCount : infrequentUpdateCount + 1;
        } else {
            this.mInfrequentUpdateCount = 0;
        }
    }

    private boolean isSystemUiLockScreen() {
        return "com.android.systemui".equals(this.mBasePackageName) && "NotificationShade".equals(getTitle());
    }

    private void setSkipMeasureForSystemUi(int configDiff) {
        if (isSystemUiLockScreen()) {
            this.isConfigChangesForFold = ((536870912 & configDiff) == 0 || (configDiff & 1024) == 0 || (configDiff & 2048) == 0) ? false : true;
        }
    }

    private void resetSkipMeasureForSystemUi() {
        if (isSystemUiLockScreen() && this.isConfigChangesForFold) {
            this.isConfigChangesForFold = false;
        }
    }

    private boolean isSkipMeasureForSystemUi() {
        return isSystemUiLockScreen() && this.isConfigChangesForFold;
    }

    private boolean checkNotNull(QueuedInputEvent queuedInputEvent) {
        return (queuedInputEvent == null || queuedInputEvent.mEvent == null) ? false : true;
    }

    public void logDispatchFromIME(Object obj, View view) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logDispatchFromIME(obj, view);
        }
    }

    public void logInputStateFinish(QueuedInputEvent q, boolean handled, String classInfo) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logInputStateFinish(checkNotNull(q) ? q.mEvent : null, q.mFlags, handled, classInfo);
        }
    }

    public void logOnDeliverToNext(QueuedInputEvent q, String classInfo) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logOnDeliverToNext(checkNotNull(q) ? q.mEvent : null, classInfo);
        }
    }

    public void logDropInputEvent(QueuedInputEvent q, String reason) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logDropInputEvent(checkNotNull(q) ? q.mEvent : null, reason);
        }
    }

    void logImeInputStageOnProcess(InputEvent inputEvent) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logImeInputStageOnProcess(inputEvent);
        }
    }

    public void logViewPostImeprocessKeyEvent(QueuedInputEvent q) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logViewPostImeprocessKeyEvent(checkNotNull(q) ? q.mEvent : null, this.mView, this.mAdded);
        }
    }

    private void logDoProcessInputEvents(QueuedInputEvent q) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logDoProcessInputEvents(checkNotNull(q) ? q.mEvent : null);
        }
    }

    private void logFinishInputEvent(QueuedInputEvent q, boolean handled) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.logFinishInputEvent(checkNotNull(q) ? q.mEvent : null, handled);
        }
    }

    public void onWindowAdded() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onWindowAdded();
        }
    }

    public void onPostDraw(Rect dirty, boolean fullRedrawNeeded) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onPostDraw(dirty, fullRedrawNeeded);
        }
    }

    public void onConfigurationChanged() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onConfigurationChanged();
        }
    }

    public void onAttributesChanged() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onAttributesChanged();
        }
    }

    public void onSystemUiVisibilityChanged() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onSystemUiVisibilityChanged();
        }
    }

    public void onWindowVisibilityChanged() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onWindowVisibilityChanged();
        }
    }

    public Object getNavigationBarWindow() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.getNavigationBarWindow();
        }
        return null;
    }

    public void setWindowRemovedListener(IVivoWindowRemovedListener listener) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowRemovedListener(listener);
        }
    }

    public int[] getSystemColorIntArray() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.getSystemColorIntArray();
        }
        return null;
    }

    public IVivoViewRootImpl getVivoInjectInstance() {
        return this.mVivoViewRootImpl;
    }

    private void updateAdaptiveUiConfig(Configuration config) {
        if (this.mSurfaceControl != null && this.mSurfaceControl.isValid() && this.mView != null && (this.mView instanceof DecorView)) {
            Context context = this.mView.getContext();
            AdaptiveUiManager.getInstance().updateConfiguration(config, context);
        }
    }

    public void forceRelayout() {
        if (this.mView != null) {
            forceLayout(this.mView);
            requestLayout();
        }
    }

    public MergedConfiguration getLastReportedMergedConfiguration() {
        return this.mLastReportedMergedConfiguration;
    }

    public void notifySurfaceViewChange(boolean visible) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.notifySurfaceViewChange(visible);
        }
    }

    public XdrEffectDrawable createXdrEffectDrawable() {
        return this.mXdrAggregator.createXdrEffectDrawable();
    }

    public void dispatchXdrRegions(HDRRegion[] xdrRegions) {
        SurfaceControl surfaceControl = getSurfaceControl();
        if (!surfaceControl.isValid()) {
            return;
        }
        Trace.traceBegin(8L, "dispatchXRS:" + Arrays.toString(xdrRegions));
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setXdrRegions(surfaceControl, xdrRegions);
        if (this.mBlastBufferQueue != null) {
            long frameNumber = this.mBlastBufferQueue.getLastAcquiredFrameNum() + 1;
            this.mBlastBufferQueue.mergeWithNextTransaction(transaction, frameNumber);
        } else {
            transaction.apply();
        }
        Trace.traceEnd(8L);
    }

    private boolean isInExpand(int width, int height) {
        float ratio = height > width ? height / width : width / height;
        return ratio < FOLD_RATIO;
    }

    public IVivoBlurRender getVivoBlurRender() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.getVivoBlurRender();
        }
        return null;
    }

    public void setMaterialGlobalRecordingFrameRate(int frameRate) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setMaterialGlobalRecordingFrameRate(frameRate);
        }
    }

    public void setLRTargetingSurfaceView(SurfaceView targetingSurfaceView) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setTargetingSurfaceView(targetingSurfaceView);
        }
    }

    public void setMaterialPreserveTexture(boolean preserveTexture) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setMaterialPreserveTexture(preserveTexture);
        }
    }

    public void forceIgnoreWallpaperType(boolean ignoreWallpaperType) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.forceIgnoreWallpaperType(ignoreWallpaperType);
        }
    }

    public void setMaterialForceRecording(boolean forceRecording) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setMaterialForceRecording(forceRecording);
        }
    }

    public void setMaterialSuppressLayerRecorder(boolean suppress) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setMaterialSuppressLayerRecorder(suppress);
        }
    }

    public boolean requestRecordNewFrame() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.requestRecordNewFrame();
        }
        return false;
    }

    public void onSurfaceViewSurfaceControlChange(SurfaceView surfaceView, SurfaceControl surfaceControl) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.onSurfaceViewSurfaceControlChange(surfaceView, surfaceControl);
        }
    }

    public void getCurrentVisibleWallpaper(SurfaceControl outSurfaceControl, Rect outFrame) {
        try {
            if (this.mWindowSession != null) {
                this.mWindowSession.getCurrentVisibleWallpaper(this.mWindow, outSurfaceControl, outFrame);
            }
        } catch (RemoteException e) {
        }
    }

    public void getCurrentIMELayeringTarget(SurfaceControl outSurfaceControl) {
        try {
            if (this.mWindowSession != null) {
                this.mWindowSession.getCurrentIMELayeringTarget(this.mWindow, outSurfaceControl);
            }
        } catch (RemoteException e) {
        }
    }

    public Point getSurfaceSize() {
        return this.mSurfaceSize;
    }

    public int getPreTransformHit() {
        return this.mPreviousTransformHint;
    }

    public void setBlurStyle(int style) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setBlurStyle(style);
        }
    }

    public void setNoDelayBlur(boolean noDelay) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setNoDelayBlur(noDelay);
        }
    }

    public void setBackgroundBlurRadius(int radius) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setBackgroundBlurRadius(radius);
        }
    }

    public void setBlurWindowScale(float windowScale) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setBlurWindowScale(windowScale);
        }
    }

    public void setWindowBlurMaskColor(int thresholdOfGray, int thresholdOfAreaGray, float thresholdOfMax, int lightMask, int darkMask) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowBlurMaskColor(thresholdOfGray, thresholdOfAreaGray, thresholdOfMax, lightMask, darkMask);
        }
    }

    public void setWindowBlurMaskFusion(float saturation, int maskColor1, float maskOpacity1, int maskFusion1, int maskColor2, float maskOpacity2, int maskFusion2, float finalOpacity, int finalFusion) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowBlurMaskFusion(saturation, maskColor1, maskOpacity1, maskFusion1, maskColor2, maskOpacity2, maskFusion2, finalOpacity, finalFusion);
        }
    }

    public void setWindowBlurDarkPercent(float percent) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowBlurDarkPercent(percent);
        }
    }

    public void clearBackgroundBlurParams() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.clearBackgroundBlurParams();
        }
    }

    public void updateBackgroundBlurParams() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.updateBackgroundBlurParams();
        }
    }

    public BLASTBufferQueue getBlastBufferQueue() {
        return this.mBlastBufferQueue;
    }

    public void setHasWindowBlurViews(boolean hasWindowBlurViews) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setHasWindowBlurViews(hasWindowBlurViews);
        }
    }

    public boolean hasVivoWindowBlur() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.hasVivoWindowBlur();
        }
        return false;
    }

    public void resolveWindowBlurMarkerColor(int markerColor) {
        if (!this.mIsCustomBlurMarkerColor && this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowBlurMarkerColor(markerColor);
        }
    }

    public void setWindowBlurMarkerColor(int markerColor) {
        if (this.mVivoViewRootImpl != null) {
            this.mIsCustomBlurMarkerColor = true;
            this.mVivoViewRootImpl.setWindowBlurMarkerColor(markerColor);
        }
    }

    public void clearWindowBlurMarkerColor() {
        if (this.mVivoViewRootImpl != null) {
            this.mIsCustomBlurMarkerColor = false;
            this.mVivoViewRootImpl.setWindowBlurMarkerColor(-1);
        }
    }

    public int getWindowBlurMarkerColor() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.getWindowBlurMarkerColor();
        }
        return -1;
    }

    public void setWindowBlurPerfLevel(int perLevel) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.setWindowBlurPerfLevel(perLevel);
        }
    }

    public void setAggregatorFallbackColor(int color) {
        this.mBlurRegionAggregator.setAggregatorFallbackColor(color);
    }

    public void clearAggregatorFallbackColor() {
        this.mBlurRegionAggregator.setAggregatorFallbackColor(0);
    }

    public boolean isCopyBlurRegionWhenRtFrameCallback() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.isCopyBlurRegionWhenRtFrameCallback();
        }
        return false;
    }

    public void setDebugSubThread(boolean isLoggable, boolean shouldCrash) {
        this.mIsDebugSubThreadLog = isLoggable;
        this.mIsDebugSubThreadCrash = shouldCrash;
        VSlog.w(TAG, "setDebugSubThread, isLoggable: " + isLoggable + ", shouldCrash: " + shouldCrash + " for " + ((Object) getTitle()));
    }

    boolean preConditionsForSkipKeyEvent(KeyEvent event) {
        InputMethodManager imm;
        int inputDevice = event.getSource();
        return (inputDevice & 257) != 0 && "tablet".equals(FtDeviceInfo.getDeviceType()) && (imm = (InputMethodManager) this.mContext.getSystemService(InputMethodManager.class)) != null && (imm == null || imm.isVivoInputMethod());
    }

    boolean needSkip(KeyEvent event) {
        if (!preConditionsForSkipKeyEvent(event)) {
            return false;
        }
        int keyCode = event.getKeyCode();
        if ("com.tencent.mm".equals(this.mBasePackageName) && keyCode == 66 && this.mView.toString().contains("ChattingUI") && this.mLastWindowInsets.isVisible(WindowInsets.Type.ime())) {
            if (event.isCtrlPressed() && (event.getMetaState() & (-1077249)) == 0) {
                event.modifyMetaStateForCtrl();
                return false;
            }
            if ((event.getMetaState() & (-1048577)) == 0) {
                VLog.d(TAG, "Skip Enter key without ctrl or shift pressed for wechat ChattingUI");
                return true;
            }
        }
        return false;
    }

    public boolean getIsRotationChanging() {
        return this.mRotationChanging;
    }

    public void addAttachingSurfaceView(SurfaceView sv) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.addAttachingSurfaceView(sv);
        }
    }

    public void removeAttachingSurfaceView(SurfaceView sv) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.removeAttachingSurfaceView(sv);
        }
    }

    public void showSurfaceViewNavBlurBackground(SurfaceView sv) {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.showSurfaceViewNavBlurBackground(sv);
        }
    }

    public boolean needTranslucentToTransparent() {
        if (this.mVivoViewRootImpl != null) {
            return this.mVivoViewRootImpl.needTranslucentToTransparent();
        }
        return false;
    }

    public void updateShowChinBarIfNeeded() {
        if (updateShowChinBar()) {
            this.mWindowAttributesChanged = true;
            scheduleTraversals();
        }
    }

    public boolean updateShowChinBar() {
        boolean changed = false;
        if (this.mVivoViewRootImpl != null) {
            changed = this.mVivoViewRootImpl.updateShowChinBar();
            if (changed && this.mLastDrawClearNavRect && !this.mWindowAttributes.showChinBar) {
                requestInvalidateRootRenderNode();
            }
            if (changed) {
                setReportNextDraw(true, "updateShowChinBar");
            }
        }
        return changed;
    }

    public void setLastDrawClearNavRect(boolean clear) {
        this.mLastDrawClearNavRect = clear;
    }

    public void recordInputEventForChinEffect(QueuedInputEvent q) {
        if (this.mVivoViewRootImpl != null) {
            if (q.mEvent instanceof MotionEvent) {
                MotionEvent event = (MotionEvent) q.mEvent;
                this.mVivoViewRootImpl.recordInputEventForChinEffect(event);
            } else if (q.mEvent instanceof KeyEvent) {
                KeyEvent keyEvent = (KeyEvent) q.mEvent;
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 4 && keyEvent.getAction() == 1) {
                    this.mVivoViewRootImpl.recordKeyBackForChinEffect();
                }
            }
        }
    }

    public void refreshOnChinEffectWhenFirstDraw() {
        if (this.mVivoViewRootImpl != null) {
            this.mVivoViewRootImpl.refreshOnChinEffectWhenFirstDraw();
        }
    }

    public void traceMessage(String msg) {
        Trace.traceBegin(8L, msg);
        Trace.traceEnd(8L);
    }
}
