package android.inputmethodservice;

import android.app.ActivityManager;
import android.app.Dialog;
import android.app.compat.CompatChanges;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.graphics.Region;
import android.inputmethodservice.AbstractInputMethodService;
import android.inputmethodservice.InkWindow;
import android.media.MediaMetrics;
import android.net.Uri;
import android.os.Bundle;
import android.os.FtBuild;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import android.util.Log;
import android.util.PrintWriterPrinter;
import android.util.Printer;
import android.util.Xml;
import android.util.proto.ProtoOutputStream;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.ImeTracker;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.view.inputmethod.InlineSuggestionsResponse;
import android.view.inputmethod.InputBinding;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethod;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.CompatOnBackInvokedCallback;
import android.window.ImeOnBackInvokedDispatcher;
import android.window.WindowMetricsHelper;
import com.android.input.flags.Flags;
import com.android.internal.R;
import com.android.internal.inputmethod.IConnectionlessHandwritingCallback;
import com.android.internal.inputmethod.IInlineSuggestionsRequestCallback;
import com.android.internal.inputmethod.IInputContentUriToken;
import com.android.internal.inputmethod.IInputMethod;
import com.android.internal.inputmethod.IRemoteInputConnection;
import com.android.internal.inputmethod.ImeTracing;
import com.android.internal.inputmethod.InlineSuggestionsRequestInfo;
import com.android.internal.inputmethod.InputMethodPrivilegedOperations;
import com.android.internal.inputmethod.InputMethodPrivilegedOperationsRegistry;
import com.android.internal.util.RingBuffer;
import com.vivo.common.utils.VLog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public class InputMethodService extends AbstractInputMethodService {
    public static final int BACK_DISPOSITION_ADJUST_NOTHING = 3;
    public static final int BACK_DISPOSITION_DEFAULT = 0;
    private static final int BACK_DISPOSITION_MAX = 3;
    private static final int BACK_DISPOSITION_MIN = 0;

    @Deprecated
    public static final int BACK_DISPOSITION_WILL_DISMISS = 2;

    @Deprecated
    public static final int BACK_DISPOSITION_WILL_NOT_DISMISS = 1;
    static boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    public static final long DISALLOW_INPUT_METHOD_INTERFACE_OVERRIDE = 148086656;
    public static final boolean ENABLE_HIDE_IME_CAPTION_BAR = true;
    public static final long FINISH_INPUT_NO_FALLBACK_CONNECTION = 156215187;
    public static final int IME_ACTIVE = 1;
    public static final int IME_INVISIBLE = 4;
    public static final int IME_VISIBLE = 2;
    public static final int IME_VISIBLE_IMPERCEPTIBLE = 8;
    private static final int MAX_EVENTS_BUFFER = 500;
    static final int MOVEMENT_DOWN = -1;
    static final int MOVEMENT_UP = -2;
    private static final String PROP_CAN_RENDER_GESTURAL_NAV_BUTTONS = "persist.sys.ime.can_render_gestural_nav_buttons";
    private static final long STYLUS_HANDWRITING_IDLE_TIMEOUT_MAX_MS = 30000;
    private static final long STYLUS_HANDWRITING_IDLE_TIMEOUT_MS = 10000;
    private static final long STYLUS_WINDOW_IDLE_TIMEOUT_MILLIS = 300000;
    static final String TAG = "InputMethodService";
    private static final long TIMEOUT_SURFACE_REMOVAL_MILLIS = 500;
    int mBackDisposition;
    FrameLayout mCandidatesFrame;
    boolean mCandidatesViewStarted;
    int mCandidatesVisibility;
    private IConnectionlessHandwritingCallback mConnectionlessHandwritingCallback;
    CompletionInfo[] mCurCompletions;
    private IBinder mCurHideInputToken;
    private IBinder mCurShowInputToken;
    private ImeTracker.Token mCurStatsToken;
    boolean mDecorViewVisible;
    boolean mDecorViewWasVisible;
    private boolean mDestroyed;
    ViewGroup mExtractAccessories;
    View mExtractAction;
    ExtractEditText mExtractEditText;
    FrameLayout mExtractFrame;
    View mExtractView;
    boolean mExtractViewHidden;
    ExtractedText mExtractedText;
    int mExtractedToken;
    private Runnable mFinishHwRunnable;
    boolean mFullscreenApplied;
    ViewGroup mFullscreenArea;
    private Handler mHandler;
    private CharSequence mHandwritingDelegationText;
    private InputEventReceiver mHandwritingEventReceiver;
    private ImeOnBackInvokedDispatcher mImeDispatcher;
    private Runnable mImeSurfaceRemoverRunnable;
    InputMethodManager mImm;
    boolean mInShowWindow;
    LayoutInflater mInflater;
    boolean mInitialized;
    private InkWindow mInkWindow;
    private InlineSuggestionSessionController mInlineSuggestionSessionController;
    InputBinding mInputBinding;
    InputConnection mInputConnection;
    EditorInfo mInputEditorInfo;
    FrameLayout mInputFrame;
    boolean mInputStarted;
    View mInputView;
    boolean mInputViewStarted;
    private boolean mIsConnectionlessHandwritingForDelegation;
    boolean mIsFullscreen;
    boolean mIsInputViewShown;
    public boolean mIsJoviIme;
    private boolean mIsSecureMethod;
    private boolean mIsSwitchingIME;
    boolean mLastShowInputRequested;
    private boolean mLastWasInFullscreenMode;
    private boolean mNotifyUserActionSent;
    private boolean mOnPreparedStylusHwCalled;
    private RingBuffer<MotionEvent> mPendingEvents;
    View mRootView;
    private SettingsObserver mSettingsObserver;
    int mShowInputFlags;
    boolean mShowInputRequested;
    InputConnection mStartedInputConnection;
    int mStatusIcon;
    private long mStylusWindowIdleTimeoutForTest;
    private Runnable mStylusWindowIdleTimeoutRunnable;
    TypedArray mThemeAttrs;
    IBinder mToken;
    boolean mViewsCreated;
    SoftInputWindow mWindow;
    boolean mWindowVisible;
    private boolean mBackCallbackRegistered = false;
    private final CompatOnBackInvokedCallback mCompatBackCallback = new CompatOnBackInvokedCallback() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda2
        @Override // android.window.CompatOnBackInvokedCallback, android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            this.f$0.compatHandleBack();
        }
    };
    private long mStylusHwSessionsTimeout = 10000;
    private boolean mUsingCtrlShiftShortcut = false;
    private InputMethodPrivilegedOperations mPrivOps = new InputMethodPrivilegedOperations();
    private final NavigationBarController mNavigationBarController = new NavigationBarController(this);
    int mTheme = 0;
    private Object mLock = new Object();
    final Insets mTmpInsets = new Insets();
    final int[] mTmpLocation = new int[2];
    private OptionalInt mHandwritingRequestId = OptionalInt.empty();
    private ImsConfigurationTracker mConfigTracker = new ImsConfigurationTracker();
    final ViewTreeObserver.OnComputeInternalInsetsListener mInsetsComputer = new ViewTreeObserver.OnComputeInternalInsetsListener() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda3
        @Override // android.view.ViewTreeObserver.OnComputeInternalInsetsListener
        public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
            this.f$0.lambda$new$0(internalInsetsInfo);
        }
    };
    final View.OnClickListener mActionClickListener = new View.OnClickListener() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f$0.lambda$new$1(view);
        }
    };
    private boolean mIsSupportQuickSwitchIme = false;
    private final ImeTracing.ServiceDumper mDumper = new ImeTracing.ServiceDumper() { // from class: android.inputmethodservice.InputMethodService.2
        AnonymousClass2() {
        }

        @Override // com.android.internal.inputmethod.ImeTracing.ServiceDumper
        public void dumpToProto(ProtoOutputStream proto, byte[] icProto) {
            long token = proto.start(1146756268035L);
            InputMethodService.this.mWindow.dumpDebug(proto, 1146756268033L);
            proto.write(1133871366146L, InputMethodService.this.mViewsCreated);
            proto.write(1133871366147L, InputMethodService.this.mDecorViewVisible);
            proto.write(1133871366148L, InputMethodService.this.mDecorViewWasVisible);
            proto.write(1133871366149L, InputMethodService.this.mWindowVisible);
            proto.write(1133871366150L, InputMethodService.this.mInShowWindow);
            proto.write(1138166333447L, InputMethodService.this.getResources().getConfiguration().toString());
            proto.write(1138166333448L, Objects.toString(InputMethodService.this.mToken));
            proto.write(1138166333449L, Objects.toString(InputMethodService.this.mInputBinding));
            proto.write(1133871366154L, InputMethodService.this.mInputStarted);
            proto.write(1133871366155L, InputMethodService.this.mInputViewStarted);
            proto.write(1133871366156L, InputMethodService.this.mCandidatesViewStarted);
            if (InputMethodService.this.mInputEditorInfo != null) {
                InputMethodService.this.mInputEditorInfo.dumpDebug(proto, 1146756268045L);
            }
            proto.write(1133871366158L, InputMethodService.this.mShowInputRequested);
            proto.write(1133871366159L, InputMethodService.this.mLastShowInputRequested);
            proto.write(1120986464274L, InputMethodService.this.mShowInputFlags);
            proto.write(1120986464275L, InputMethodService.this.mCandidatesVisibility);
            proto.write(1133871366164L, InputMethodService.this.mFullscreenApplied);
            proto.write(1133871366165L, InputMethodService.this.mIsFullscreen);
            proto.write(1133871366166L, InputMethodService.this.mExtractViewHidden);
            proto.write(1120986464279L, InputMethodService.this.mExtractedToken);
            proto.write(1133871366168L, InputMethodService.this.mIsInputViewShown);
            proto.write(1120986464281L, InputMethodService.this.mStatusIcon);
            InputMethodService.this.mTmpInsets.dumpDebug(proto, 1146756268058L);
            proto.write(1138166333467L, Objects.toString(InputMethodService.this.mSettingsObserver));
            if (icProto != null) {
                proto.write(1146756268060L, icProto);
            }
            proto.end(token);
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    public @interface BackDispositionMode {
    }

    public static boolean canImeRenderGesturalNavButtons() {
        return SystemProperties.getBoolean(PROP_CAN_RENDER_GESTURAL_NAV_BUTTONS, true);
    }

    public /* synthetic */ void lambda$new$0(ViewTreeObserver.InternalInsetsInfo info) {
        onComputeInsets(this.mTmpInsets);
        this.mNavigationBarController.updateInsets(this.mTmpInsets);
        if (!this.mViewsCreated) {
            this.mTmpInsets.visibleTopInsets = 0;
        }
        if (isExtractViewShown()) {
            View decor = getWindow().getWindow().getDecorView();
            Rect rect = info.contentInsets;
            Rect rect2 = info.visibleInsets;
            int height = decor.getHeight();
            rect2.top = height;
            rect.top = height;
            info.touchableRegion.setEmpty();
            info.setTouchableInsets(0);
        } else {
            info.contentInsets.top = this.mTmpInsets.contentTopInsets;
            info.visibleInsets.top = this.mTmpInsets.visibleTopInsets;
            info.touchableRegion.set(this.mTmpInsets.touchableRegion);
            info.setTouchableInsets(this.mTmpInsets.touchableInsets);
        }
        this.mNavigationBarController.updateTouchableInsets(this.mTmpInsets, info);
        if (this.mInputFrame != null && !this.mIsJoviIme) {
            setImeExclusionRect(this.mTmpInsets.visibleTopInsets);
        }
    }

    public /* synthetic */ void lambda$new$1(View v) {
        EditorInfo ei = getCurrentInputEditorInfo();
        InputConnection ic = getCurrentInputConnection();
        if (ei != null && ic != null) {
            if (ei.actionId != 0) {
                ic.performEditorAction(ei.actionId);
            } else if ((ei.imeOptions & 255) != 1) {
                ic.performEditorAction(ei.imeOptions & 255);
            }
        }
    }

    public class InputMethodImpl extends AbstractInputMethodService.AbstractInputMethodImpl {
        boolean isStartInputReceiver;
        List<MotionEvent> mPendingChangeEvents;
        private Runnable mPendingEventsRemoverRunnable;
        private boolean mSimultaneousStylusAndTouchEnabled;
        private boolean mSystemCallingHideSoftInput;
        private boolean mSystemCallingShowSoftInput;

        public InputMethodImpl() {
            super();
            this.mPendingChangeEvents = new ArrayList();
        }

        @Override // android.view.inputmethod.InputMethod
        public final void initializeInternal(IInputMethod.InitParams params) {
            Trace.traceBegin(32L, "IMS.initializeInternal");
            InputMethodService.this.mPrivOps.set(params.privilegedOperations);
            InputMethodPrivilegedOperationsRegistry.put(params.token, InputMethodService.this.mPrivOps);
            InputMethodService.this.mNavigationBarController.onNavButtonFlagsChanged(params.navigationBarFlags);
            attachToken(params.token);
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public void onCreateInlineSuggestionsRequest(InlineSuggestionsRequestInfo requestInfo, IInlineSuggestionsRequestCallback cb) {
            if (InputMethodService.DEBUG) {
                Log.d(InputMethod.TAG, "InputMethodService received onCreateInlineSuggestionsRequest()");
            }
            InputMethodService.this.mInlineSuggestionSessionController.onMakeInlineSuggestionsRequest(requestInfo, cb);
        }

        @Override // android.view.inputmethod.InputMethod
        public void attachToken(IBinder token) {
            if (InputMethodService.this.mToken != null) {
                throw new IllegalStateException("attachToken() must be called at most once. token=" + token);
            }
            InputMethodService.this.attachToWindowToken(token);
            InputMethodService.this.mToken = token;
            InputMethodService.this.mWindow.setToken(token);
        }

        @Override // android.view.inputmethod.InputMethod
        public void bindInput(InputBinding binding) {
            Trace.traceBegin(32L, "IMS.bindInput");
            InputMethodService.this.mInputBinding = binding;
            InputMethodService.this.mInputConnection = binding.getConnection();
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "bindInput(): binding=" + binding + " ic=" + InputMethodService.this.mInputConnection);
            }
            InputMethodService.this.reportFullscreenMode();
            InputMethodService.this.initialize();
            InputMethodService.this.onBindInput();
            InputMethodService.this.mConfigTracker.onBindInput(InputMethodService.this.getResources());
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public void unbindInput() {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "unbindInput(): binding=" + InputMethodService.this.mInputBinding + " ic=" + InputMethodService.this.mInputConnection);
            }
            InputMethodService.this.onUnbindInput();
            InputMethodService.this.mInputBinding = null;
            InputMethodService.this.mInputConnection = null;
            if (InputMethodService.this.mInkWindow != null) {
                finishStylusHandwriting();
                InputMethodService.this.scheduleStylusWindowIdleTimeout();
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void startInput(InputConnection ic, EditorInfo editorInfo) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "startInput(): editor=" + editorInfo);
            }
            Trace.traceBegin(32L, "IMS.startInput");
            InputMethodService.this.doStartInput(ic, editorInfo, false);
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public void restartInput(InputConnection ic, EditorInfo editorInfo) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "restartInput(): editor=" + editorInfo);
            }
            Trace.traceBegin(32L, "IMS.restartInput");
            InputMethodService.this.doStartInput(ic, editorInfo, true);
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public final void dispatchStartInput(InputConnection inputConnection, IInputMethod.StartInputParams params) {
            InputMethodService.this.mPrivOps.reportStartInputAsync(params.startInputToken);
            InputMethodService.this.mNavigationBarController.onNavButtonFlagsChanged(params.navigationBarFlags);
            if (params.restarting) {
                restartInput(inputConnection, params.editorInfo);
            } else {
                startInput(inputConnection, params.editorInfo);
            }
            InputMethodService.this.mImeDispatcher = params.imeDispatcher;
            if (InputMethodService.this.mWindow != null) {
                InputMethodService.this.mWindow.getOnBackInvokedDispatcher().setImeOnBackInvokedDispatcher(params.imeDispatcher);
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void onNavButtonFlagsChanged(int navButtonFlags) {
            InputMethodService.this.mNavigationBarController.onNavButtonFlagsChanged(navButtonFlags);
        }

        @Override // android.view.inputmethod.InputMethod
        public void hideSoftInputWithToken(int flags, ResultReceiver resultReceiver, IBinder hideInputToken, ImeTracker.Token statsToken) {
            this.mSystemCallingHideSoftInput = true;
            InputMethodService.this.mCurHideInputToken = hideInputToken;
            InputMethodService.this.mCurStatsToken = statsToken;
            try {
                hideSoftInput(flags, resultReceiver);
            } finally {
                InputMethodService.this.mCurHideInputToken = null;
                this.mSystemCallingHideSoftInput = false;
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void hideSoftInput(int flags, ResultReceiver resultReceiver) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "hideSoftInput()");
            }
            int i = 0;
            ImeTracker.Token statsToken = InputMethodService.this.mCurStatsToken != null ? InputMethodService.this.mCurStatsToken : InputMethodService.this.createStatsToken(false, 41, ImeTracker.isFromUser(InputMethodService.this.mRootView));
            InputMethodService.this.mCurStatsToken = null;
            if (InputMethodService.this.getApplicationInfo().targetSdkVersion >= 30 && !this.mSystemCallingHideSoftInput) {
                Log.e(InputMethod.TAG, "IME shouldn't call hideSoftInput on itself. Use requestHideSelf(int) itself");
                ImeTracker.forLogging().onFailed(statsToken, 14);
                return;
            }
            ImeTracker.forLogging().onProgress(statsToken, 14);
            Trace.traceBegin(32L, "IMS.hideSoftInput");
            ImeTracing.getInstance().triggerServiceDump("InputMethodService.InputMethodImpl#hideSoftInput", InputMethodService.this.mDumper, null);
            boolean wasVisible = InputMethodService.this.isInputViewShown();
            InputMethodService.this.mShowInputFlags = 0;
            InputMethodService.this.mShowInputRequested = false;
            InputMethodService.this.mCurStatsToken = statsToken;
            InputMethodService.this.hideWindow();
            boolean isVisible = InputMethodService.this.isInputViewShown();
            boolean visibilityChanged = isVisible != wasVisible;
            if (resultReceiver != null) {
                if (visibilityChanged) {
                    i = 3;
                } else if (!wasVisible) {
                    i = 1;
                }
                resultReceiver.send(i, null);
            }
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public void showSoftInputWithToken(int flags, ResultReceiver resultReceiver, IBinder showInputToken, ImeTracker.Token statsToken) {
            this.mSystemCallingShowSoftInput = true;
            InputMethodService.this.mCurShowInputToken = showInputToken;
            InputMethodService.this.mCurStatsToken = statsToken;
            try {
                showSoftInput(flags, resultReceiver);
            } finally {
                InputMethodService.this.mCurShowInputToken = null;
                this.mSystemCallingShowSoftInput = false;
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void showSoftInput(int flags, ResultReceiver resultReceiver) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "showSoftInput()");
            }
            int i = 1;
            ImeTracker.Token statsToken = InputMethodService.this.mCurStatsToken != null ? InputMethodService.this.mCurStatsToken : InputMethodService.this.createStatsToken(true, 40, ImeTracker.isFromUser(InputMethodService.this.mRootView));
            InputMethodService.this.mCurStatsToken = null;
            if (InputMethodService.this.getApplicationInfo().targetSdkVersion >= 30 && !this.mSystemCallingShowSoftInput) {
                Log.e(InputMethod.TAG, "IME shouldn't call showSoftInput on itself. Use requestShowSelf(int) itself");
                ImeTracker.forLogging().onFailed(statsToken, 13);
                return;
            }
            ImeTracker.forLogging().onProgress(statsToken, 13);
            Trace.traceBegin(32L, "IMS.showSoftInput");
            ImeTracing.getInstance().triggerServiceDump("InputMethodService.InputMethodImpl#showSoftInput", InputMethodService.this.mDumper, null);
            boolean wasVisible = InputMethodService.this.isInputViewShown();
            if (InputMethodService.this.dispatchOnShowInputRequested(flags, false)) {
                ImeTracker.forLogging().onProgress(statsToken, 15);
                InputMethodService.this.mCurStatsToken = statsToken;
                InputMethodService.this.showWindow(true);
            } else {
                ImeTracker.forLogging().onFailed(statsToken, 15);
            }
            InputMethodService.this.setImeWindowStatus(InputMethodService.this.mapToImeWindowStatus(), InputMethodService.this.mBackDisposition);
            boolean isVisible = InputMethodService.this.isInputViewShown();
            boolean visibilityChanged = isVisible != wasVisible;
            if (resultReceiver != null) {
                if (visibilityChanged) {
                    i = 2;
                } else if (wasVisible) {
                    i = 0;
                }
                resultReceiver.send(i, null);
            }
            Trace.traceEnd(32L);
        }

        @Override // android.view.inputmethod.InputMethod
        public void updateEditorToolType(int toolType) {
            InputMethodService.this.updateEditorToolTypeInternal(toolType);
        }

        @Override // android.view.inputmethod.InputMethod
        public void canStartStylusHandwriting(int requestId, IConnectionlessHandwritingCallback connectionlessCallback, CursorAnchorInfo cursorAnchorInfo, boolean isConnectionlessForDelegation) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "canStartStylusHandwriting()");
            }
            if (InputMethodService.this.mHandwritingRequestId.isPresent()) {
                Log.d(InputMethod.TAG, "There is an ongoing Handwriting session. ignoring.");
                return;
            }
            if (!InputMethodService.this.mInputStarted) {
                Log.d(InputMethod.TAG, "Input should have started before starting Stylus handwriting.");
                return;
            }
            maybeCreateAndInitInkWindow();
            if (!InputMethodService.this.mOnPreparedStylusHwCalled) {
                InputMethodService.this.onPrepareStylusHandwriting();
            }
            InputMethodService.this.mOnPreparedStylusHwCalled = false;
            if (connectionlessCallback != null) {
                if (InputMethodService.this.onStartConnectionlessStylusHandwriting(1, cursorAnchorInfo)) {
                    InputMethodService.this.mConnectionlessHandwritingCallback = connectionlessCallback;
                    InputMethodService.this.mIsConnectionlessHandwritingForDelegation = isConnectionlessForDelegation;
                    InputMethodService.this.cancelStylusWindowIdleTimeout();
                    InputMethodService.this.mPrivOps.onStylusHandwritingReady(requestId, Process.myPid());
                    return;
                }
                Log.i(InputMethod.TAG, "IME is not ready or doesn't currently support connectionless handwriting");
                try {
                    connectionlessCallback.onError(1);
                    return;
                } catch (RemoteException e) {
                    Log.e(InputMethod.TAG, "Couldn't send connectionless handwriting error result", e);
                    return;
                }
            }
            if (InputMethodService.this.onStartStylusHandwriting()) {
                InputMethodService.this.cancelStylusWindowIdleTimeout();
                InputMethodService.this.mPrivOps.onStylusHandwritingReady(requestId, Process.myPid());
            } else {
                Log.i(InputMethod.TAG, "IME is not ready. Can't start Stylus Handwriting");
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void startStylusHandwriting(int requestId, InputChannel channel, List<MotionEvent> stylusEvents) {
            if (InputMethodService.DEBUG) {
                Log.v(InputMethod.TAG, "startStylusHandwriting()");
            }
            Objects.requireNonNull(channel);
            Objects.requireNonNull(stylusEvents);
            if (InputMethodService.this.mHandwritingRequestId.isPresent()) {
                return;
            }
            if (InputMethodService.this.mInkWindow == null) {
                Log.e(InputMethod.TAG, "startStylusHandwriting() before onPrepareStylusHandwriting()");
                return;
            }
            InputMethodService.this.mHandwritingRequestId = OptionalInt.of(requestId);
            InputMethodService.this.mShowInputRequested = false;
            InputMethodService.this.mInkWindow.show();
            this.mSimultaneousStylusAndTouchEnabled = Flags.enableMultiDeviceInput();
            this.isStartInputReceiver = true;
            if (!this.mPendingChangeEvents.isEmpty() && this.mPendingChangeEvents.get(this.mPendingChangeEvents.size() - 1).getAction() == 1) {
                cancelClearPendingTimeout();
                this.mPendingChangeEvents.forEach(new InputMethodService$InputMethodImpl$$ExternalSyntheticLambda0(InputMethodService.this));
                this.isStartInputReceiver = false;
                this.mPendingChangeEvents.clear();
            }
            stylusEvents.forEach(new Consumer() { // from class: android.inputmethodservice.InputMethodService$InputMethodImpl$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.deliverStylusHandwritingMotionEvent((MotionEvent) obj);
                }
            });
            InputMethodService.this.mHandwritingEventReceiver = new InputEventReceiver(channel, Looper.getMainLooper()) { // from class: android.inputmethodservice.InputMethodService.InputMethodImpl.1
                AnonymousClass1(InputChannel channel2, Looper looper) {
                    super(channel2, looper);
                }

                @Override // android.view.InputEventReceiver
                public void onInputEvent(InputEvent event) {
                    boolean handled = false;
                    try {
                        if (event instanceof MotionEvent) {
                            MotionEvent motionEvent = (MotionEvent) event;
                            if (motionEvent.isStylusPointer()) {
                                InputMethodImpl.this.deliverStylusHandwritingMotionEvent(motionEvent);
                                InputMethodService.this.scheduleHandwritingSessionTimeout();
                                handled = true;
                            }
                        }
                    } finally {
                        finishInputEvent(event, handled);
                    }
                }
            };
            InputMethodService.this.scheduleHandwritingSessionTimeout();
        }

        /* renamed from: android.inputmethodservice.InputMethodService$InputMethodImpl$1 */
        class AnonymousClass1 extends InputEventReceiver {
            AnonymousClass1(InputChannel channel2, Looper looper) {
                super(channel2, looper);
            }

            @Override // android.view.InputEventReceiver
            public void onInputEvent(InputEvent event) {
                boolean handled = false;
                try {
                    if (event instanceof MotionEvent) {
                        MotionEvent motionEvent = (MotionEvent) event;
                        if (motionEvent.isStylusPointer()) {
                            InputMethodImpl.this.deliverStylusHandwritingMotionEvent(motionEvent);
                            InputMethodService.this.scheduleHandwritingSessionTimeout();
                            handled = true;
                        }
                    }
                } finally {
                    finishInputEvent(event, handled);
                }
            }
        }

        public void deliverStylusHandwritingMotionEvent(MotionEvent motionEvent) {
            InputMethodService.this.onStylusHandwritingMotionEvent(motionEvent);
            if (!this.mSimultaneousStylusAndTouchEnabled) {
            }
            switch (motionEvent.getAction()) {
                case 0:
                    InputMethodService.this.mPrivOps.setHandwritingSurfaceNotTouchable(false);
                    break;
                case 1:
                case 3:
                    InputMethodService.this.mPrivOps.setHandwritingSurfaceNotTouchable(true);
                    break;
            }
        }

        @Override // android.view.inputmethod.InputMethod
        public void commitHandwritingDelegationTextIfAvailable() {
            InputMethodService.this.commitHandwritingDelegationTextIfAvailable();
        }

        @Override // android.view.inputmethod.InputMethod
        public void discardHandwritingDelegationText() {
            InputMethodService.this.discardHandwritingDelegationText();
        }

        @Override // android.view.inputmethod.InputMethod
        public void initInkWindow() {
            maybeCreateAndInitInkWindow();
            InputMethodService.this.onPrepareStylusHandwriting();
            InputMethodService.this.mOnPreparedStylusHwCalled = true;
        }

        private void maybeCreateAndInitInkWindow() {
            if (InputMethodService.this.mInkWindow == null) {
                InputMethodService.this.mInkWindow = new InkWindow(InputMethodService.this.mWindow.getContext());
                InputMethodService.this.mInkWindow.setToken(InputMethodService.this.mToken);
            }
            InputMethodService.this.mInkWindow.initOnly();
        }

        @Override // android.view.inputmethod.InputMethod
        public void finishStylusHandwriting() {
            InputMethodService.this.finishStylusHandwriting();
        }

        @Override // android.view.inputmethod.InputMethod
        public void removeStylusHandwritingWindow() {
            InputMethodService.this.finishAndRemoveStylusHandwritingWindow();
        }

        @Override // android.view.inputmethod.InputMethod
        public void setStylusWindowIdleTimeoutForTest(long timeout) {
            InputMethodService.this.mStylusWindowIdleTimeoutForTest = timeout;
        }

        @Override // android.view.inputmethod.InputMethod
        public void changeInputMethodSubtype(InputMethodSubtype subtype) {
            InputMethodService.this.dispatchOnCurrentInputMethodSubtypeChanged(subtype);
        }

        @Override // android.view.inputmethod.InputMethod
        public final void switchToSecIme(boolean show) {
            InputMethodService.this.switchToSecIme(show);
        }

        @Override // android.view.inputmethod.InputMethod
        public void transformStylusEvent(MotionEvent event) {
            if (!"com.vivo.penwrite".equals(InputMethodService.this.getPackageName())) {
                return;
            }
            try {
                if (!this.isStartInputReceiver) {
                    this.mPendingChangeEvents.add(event);
                    scheduleClearPendingTimeout();
                    return;
                }
                if (!this.mPendingChangeEvents.isEmpty()) {
                    Log.d(InputMethod.TAG, "transformStylusEvent pending events size:" + this.mPendingChangeEvents.size());
                    this.mPendingChangeEvents.forEach(new InputMethodService$InputMethodImpl$$ExternalSyntheticLambda0(InputMethodService.this));
                    this.mPendingChangeEvents.clear();
                }
                InputMethodService.this.onStylusHandwritingMotionEvent(event);
                if (event.getAction() == 1 || event.getAction() == 3) {
                    Log.d(InputMethod.TAG, "transformStylusEvent stop pending events");
                    this.isStartInputReceiver = false;
                }
            } catch (Exception e) {
                Log.d(InputMethod.TAG, "transform stylus event error");
            }
        }

        private void scheduleClearPendingTimeout() {
            if (InputMethodService.this.mHandler == null) {
                InputMethodService.this.mHandler = new Handler(InputMethodService.this.getMainLooper());
            } else {
                cancelClearPendingTimeout();
                InputMethodService.this.mHandler.postDelayed(getClearPendingTimeoutRunnable(), 400L);
            }
        }

        private Runnable getClearPendingTimeoutRunnable() {
            if (this.mPendingEventsRemoverRunnable == null) {
                this.mPendingEventsRemoverRunnable = new Runnable() { // from class: android.inputmethodservice.InputMethodService$InputMethodImpl$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$getClearPendingTimeoutRunnable$0();
                    }
                };
            }
            return this.mPendingEventsRemoverRunnable;
        }

        public /* synthetic */ void lambda$getClearPendingTimeoutRunnable$0() {
            this.mPendingChangeEvents.clear();
            this.mPendingEventsRemoverRunnable = null;
        }

        private void cancelClearPendingTimeout() {
            if (this.mPendingEventsRemoverRunnable != null && InputMethodService.this.mHandler != null) {
                InputMethodService.this.mHandler.removeCallbacks(this.mPendingEventsRemoverRunnable);
            }
        }
    }

    private void scheduleVivoHandwritingTimeout() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(getMainLooper());
        }
        if (this.mFinishHwRunnable != null) {
            this.mHandler.removeCallbacks(this.mFinishHwRunnable);
        }
        this.mHandler.postDelayed(getFinishHandwritingRunnable(), 600L);
    }

    private boolean initAndShowInkWindowIfNeed() {
        boolean isInkWindowValid = true;
        try {
            if (this.mInkWindow == null) {
                this.mInkWindow = new InkWindow(this.mWindow.getContext());
                this.mInkWindow.setToken(this.mToken);
                this.mInkWindow.initOnly();
            }
        } catch (Exception e) {
            isInkWindowValid = false;
            Log.e(TAG, "initAndShowInkWindowIfNeed: ink window is not valid, e=" + e.getMessage());
        }
        if (!isInkWindowValid) {
            Log.d(TAG, "initAndShowInkWindowIfNeed: remove invalid window");
            finishAndRemoveStylusHandwritingWindow();
            return false;
        }
        if (!this.mOnPreparedStylusHwCalled) {
            onPrepareStylusHandwriting();
            this.mOnPreparedStylusHwCalled = true;
            onStartStylusHandwriting();
        }
        if (!this.mInkWindow.isInkViewVisible()) {
            this.mInkWindow.show();
        }
        return true;
    }

    public InlineSuggestionsRequest onCreateInlineSuggestionsRequest(Bundle uiExtras) {
        return null;
    }

    public boolean onInlineSuggestionsResponse(InlineSuggestionsResponse response) {
        return false;
    }

    public IBinder getHostInputToken() {
        ViewRootImpl viewRoot = null;
        if (this.mRootView != null) {
            viewRoot = this.mRootView.getViewRootImpl();
        }
        if (viewRoot == null) {
            return null;
        }
        return viewRoot.getInputToken();
    }

    public void switchToSecIme(boolean show) {
        this.mIsSwitchingIME = true;
        if (!show && this.mImeSurfaceRemoverRunnable == null) {
            lambda$scheduleImeSurfaceRemoval$2();
        }
    }

    public boolean supportQuickSwitchIme() {
        return this.mIsSupportQuickSwitchIme;
    }

    public final void setInputMethodForQuickSwitch(String id) {
        this.mPrivOps.setInputMethodForQuickSwitch(id);
    }

    public final void getEnableImeListsForQuickSwitch(ResultReceiver resultReceiver) {
        this.mPrivOps.getEnableImeListsForQuickSwitch(resultReceiver);
    }

    public void scheduleImeSurfaceRemoval() {
        if (this.mIsSecureMethod || this.mShowInputRequested || this.mWindowVisible || this.mWindow == null || this.mImeSurfaceRemoverRunnable != null) {
            return;
        }
        if (this.mHandler == null) {
            this.mHandler = new Handler(getMainLooper());
        }
        if (this.mLastWasInFullscreenMode) {
            lambda$scheduleImeSurfaceRemoval$2();
        } else if (this.mIsSwitchingIME) {
            lambda$scheduleImeSurfaceRemoval$2();
        } else {
            this.mImeSurfaceRemoverRunnable = new Runnable() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$scheduleImeSurfaceRemoval$2();
                }
            };
            this.mHandler.postDelayed(this.mImeSurfaceRemoverRunnable, TIMEOUT_SURFACE_REMOVAL_MILLIS);
        }
    }

    /* renamed from: removeImeSurface */
    public void lambda$scheduleImeSurfaceRemoval$2() {
        cancelImeSurfaceRemoval();
        if (this.mWindow != null) {
            this.mWindow.hide();
        }
        this.mIsSwitchingIME = false;
    }

    private void cancelImeSurfaceRemoval() {
        if (this.mHandler != null && this.mImeSurfaceRemoverRunnable != null) {
            this.mHandler.removeCallbacks(this.mImeSurfaceRemoverRunnable);
        }
        this.mImeSurfaceRemoverRunnable = null;
    }

    public void setImeWindowStatus(int visibilityFlags, int backDisposition) {
        this.mPrivOps.setImeWindowStatusAsync(visibilityFlags, backDisposition);
    }

    private void setImeExclusionRect(int visibleTopInsets) {
        View rootView = this.mInputFrame.getRootView();
        android.graphics.Insets systemGesture = rootView.getRootWindowInsets().getInsets(WindowInsets.Type.systemGestures());
        ArrayList<Rect> exclusionRects = new ArrayList<>();
        exclusionRects.add(new Rect(0, visibleTopInsets, systemGesture.left, rootView.getHeight()));
        exclusionRects.add(new Rect(rootView.getWidth() - systemGesture.right, visibleTopInsets, rootView.getWidth(), rootView.getHeight()));
        rootView.setSystemGestureExclusionRects(exclusionRects);
    }

    public void updateEditorToolTypeInternal(int toolType) {
        if (android.view.inputmethod.Flags.useHandwritingListenerForTooltype() && this.mInputEditorInfo != null) {
            this.mInputEditorInfo.setInitialToolType(toolType);
        }
        onUpdateEditorToolType(toolType);
    }

    public class InputMethodSessionImpl extends AbstractInputMethodService.AbstractInputMethodSessionImpl {
        public InputMethodSessionImpl() {
            super();
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void finishInput() {
            if (!isEnabled()) {
                return;
            }
            if (InputMethodService.DEBUG) {
                Log.v(InputMethodService.TAG, "finishInput() in " + this);
            }
            InputMethodService.this.doFinishInput();
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void displayCompletions(CompletionInfo[] completions) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.mCurCompletions = completions;
            InputMethodService.this.onDisplayCompletions(completions);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void updateExtractedText(int token, ExtractedText text) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onUpdateExtractedText(token, text);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void updateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onUpdateSelection(oldSelStart, oldSelEnd, newSelStart, newSelEnd, candidatesStart, candidatesEnd);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void viewClicked(boolean focusChanged) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onViewClicked(focusChanged);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void updateCursor(Rect newCursor) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onUpdateCursor(newCursor);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void appPrivateCommand(String action, Bundle data) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onAppPrivateCommand(action, data);
        }

        @Override // android.view.inputmethod.InputMethodSession
        @Deprecated
        public void toggleSoftInput(int showFlags, int hideFlags) {
            InputMethodService.this.onToggleSoftInput(showFlags, hideFlags);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public void updateCursorAnchorInfo(CursorAnchorInfo info) {
            if (!isEnabled()) {
                return;
            }
            InputMethodService.this.onUpdateCursorAnchorInfo(info);
        }

        @Override // android.view.inputmethod.InputMethodSession
        public final void removeImeSurface() {
            boolean canQuick = (InputMethodService.this.mInputEditorInfo == null || InputMethodService.this.mInputEditorInfo.extras == null) ? false : InputMethodService.this.mInputEditorInfo.extras.getBoolean("isQuickInputMethod");
            if (InputMethodService.this.mInputEditorInfo != null && (canQuick || "com.vivo.globalsearch".equals(InputMethodService.this.mInputEditorInfo.packageName))) {
                if (InputMethodService.this.mShowInputRequested || InputMethodService.this.mWindowVisible || InputMethodService.this.mWindow == null || InputMethodService.this.mImeSurfaceRemoverRunnable != null) {
                    return;
                }
                if (InputMethodService.this.mHandler == null) {
                    InputMethodService.this.mHandler = new Handler(InputMethodService.this.getMainLooper());
                }
                Log.v(InputMethodService.TAG, "removeImeSurface immediatedlly by EditorInfo = " + InputMethodService.this.mInputEditorInfo);
                InputMethodService.this.lambda$scheduleImeSurfaceRemoval$2();
                return;
            }
            InputMethodService.this.scheduleImeSurfaceRemoval();
        }

        @Override // android.view.inputmethod.InputMethodSession
        public final void invalidateInputInternal(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) {
            VLog.d(InputMethodService.TAG, "doInvalidateInput mStartedInputConnection=" + InputMethodService.this.mStartedInputConnection + " inputConnection=" + inputConnection + " sessionId=" + sessionId);
            if (InputMethodService.this.mStartedInputConnection instanceof RemoteInputConnection) {
                RemoteInputConnection ric = (RemoteInputConnection) InputMethodService.this.mStartedInputConnection;
                if (!ric.isSameConnection(inputConnection)) {
                    if (InputMethodService.DEBUG) {
                        Log.d(InputMethodService.TAG, "ignoring invalidateInput() due to context mismatch.");
                    }
                } else {
                    editorInfo.makeCompatible(InputMethodService.this.getApplicationInfo().targetSdkVersion);
                    InputMethodService.this.getInputMethodInternal().restartInput(new RemoteInputConnection(ric, sessionId), editorInfo);
                }
            }
        }
    }

    public static final class Insets {
        public static final int TOUCHABLE_INSETS_CONTENT = 1;
        public static final int TOUCHABLE_INSETS_FRAME = 0;
        public static final int TOUCHABLE_INSETS_REGION = 3;
        public static final int TOUCHABLE_INSETS_VISIBLE = 2;
        public int contentTopInsets;
        public int touchableInsets;
        public final Region touchableRegion = new Region();
        public int visibleTopInsets;

        public void dumpDebug(ProtoOutputStream proto, long fieldId) {
            long token = proto.start(fieldId);
            proto.write(1120986464257L, this.contentTopInsets);
            proto.write(1120986464258L, this.visibleTopInsets);
            proto.write(1120986464259L, this.touchableInsets);
            proto.write(1138166333444L, this.touchableRegion.toString());
            proto.end(token);
        }
    }

    private static final class SettingsObserver extends ContentObserver {
        private final InputMethodService mService;
        private int mShowImeWithHardKeyboard;

        @Retention(RetentionPolicy.SOURCE)
        private @interface ShowImeWithHardKeyboardType {
            public static final int FALSE = 1;
            public static final int TRUE = 2;
            public static final int UNKNOWN = 0;
        }

        private SettingsObserver(InputMethodService service) {
            super(new Handler(service.getMainLooper()));
            this.mShowImeWithHardKeyboard = 0;
            this.mService = service;
        }

        public static SettingsObserver createAndRegister(InputMethodService service) {
            SettingsObserver observer = new SettingsObserver(service);
            service.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.SHOW_IME_WITH_HARD_KEYBOARD), false, observer);
            return observer;
        }

        void unregister() {
            this.mService.getContentResolver().unregisterContentObserver(this);
        }

        public boolean shouldShowImeWithHardKeyboard() {
            if (this.mShowImeWithHardKeyboard == 0) {
                this.mShowImeWithHardKeyboard = Settings.Secure.getInt(this.mService.getContentResolver(), Settings.Secure.SHOW_IME_WITH_HARD_KEYBOARD, 0) != 0 ? 2 : 1;
            }
            switch (this.mShowImeWithHardKeyboard) {
                case 1:
                    return false;
                case 2:
                    return true;
                default:
                    Log.e(InputMethodService.TAG, "Unexpected mShowImeWithHardKeyboard=" + this.mShowImeWithHardKeyboard);
                    return false;
            }
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            Uri showImeWithHardKeyboardUri = Settings.Secure.getUriFor(Settings.Secure.SHOW_IME_WITH_HARD_KEYBOARD);
            if (showImeWithHardKeyboardUri.equals(uri)) {
                this.mShowImeWithHardKeyboard = Settings.Secure.getInt(this.mService.getContentResolver(), Settings.Secure.SHOW_IME_WITH_HARD_KEYBOARD, 0) != 0 ? 2 : 1;
                this.mService.resetStateForNewConfiguration();
            }
        }

        public String toString() {
            return "SettingsObserver{mShowImeWithHardKeyboard=" + this.mShowImeWithHardKeyboard + "}";
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int theme) {
        if (this.mWindow != null) {
            throw new IllegalStateException("Must be called before onCreate()");
        }
        this.mTheme = theme;
    }

    @Deprecated
    public boolean enableHardwareAcceleration() {
        if (this.mWindow != null) {
            throw new IllegalStateException("Must be called before onCreate()");
        }
        return ActivityManager.isHighEndGfx();
    }

    @Override // android.app.Service
    public void onCreate() throws Resources.NotFoundException {
        if (methodIsOverridden("onCreateInputMethodSessionInterface", new Class[0]) && CompatChanges.isChangeEnabled(DISALLOW_INPUT_METHOD_INTERFACE_OVERRIDE)) {
            throw new LinkageError("InputMethodService#onCreateInputMethodSessionInterface() can no longer be overridden!");
        }
        Trace.traceBegin(32L, "IMS.onCreate");
        this.mTheme = Resources.selectSystemTheme(this.mTheme, getApplicationInfo().targetSdkVersion, 16973908, 16973951, 16974142, 16974142);
        super.setTheme(this.mTheme);
        super.onCreate();
        this.mImm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        this.mSettingsObserver = SettingsObserver.createAndRegister(this);
        this.mSettingsObserver.shouldShowImeWithHardKeyboard();
        boolean hideNavBarForKeyboard = getApplicationContext().getResources().getBoolean(R.bool.config_hideNavBarForKeyboard);
        initConfigurationTracker();
        this.mInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        Trace.traceBegin(32L, "IMS.initSoftInputWindow");
        this.mWindow = new SoftInputWindow(this, this.mTheme, this.mDispatcherState);
        if (this.mImeDispatcher != null) {
            this.mWindow.getOnBackInvokedDispatcher().setImeOnBackInvokedDispatcher(this.mImeDispatcher);
        }
        this.mIsSecureMethod = "com.vivo.secime.service".equals(getPackageName());
        this.mIsJoviIme = getPackageName() != null && getPackageName().contains("com.vivo.ai.ime");
        try {
            ApplicationInfo info = getPackageManager().getApplicationInfo("com.android.settings", 128);
            if (info != null && info.metaData != null) {
                this.mIsSupportQuickSwitchIme = info.metaData.getBoolean("com.vivo.settings.support.quick_switch_method", false) && !FtBuild.isOverSeas() && FtFeature.isFeatureSupport(FtFeature.FEATURE_QUCIK_SWITCH_IME);
            }
        } catch (Exception e) {
            VLog.d(TAG, "get settings meta-data error");
        }
        this.mNavigationBarController.onSoftInputWindowCreated(this.mWindow);
        Window window = this.mWindow.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.setTitle(this.mIsSecureMethod ? "SecureInputMethod" : InputMethod.TAG);
        lp.type = 2011;
        lp.width = -1;
        lp.height = -2;
        lp.gravity = 80;
        lp.setFitInsetsTypes(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        lp.setFitInsetsSides(WindowInsets.Side.all() & (-9));
        lp.receiveInsetsIgnoringZOrder = true;
        window.setAttributes(lp);
        window.setFlags(-2147483384, -2147483382);
        if (hideNavBarForKeyboard) {
            window.setDecorFitsSystemWindows(false);
        }
        initViews();
        Trace.traceEnd(32L);
        this.mInlineSuggestionSessionController = new InlineSuggestionSessionController(new Function() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda8
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.onCreateInlineSuggestionsRequest((Bundle) obj);
            }
        }, new Supplier() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda9
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.f$0.getHostInputToken();
            }
        }, new Consumer() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda10
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.onInlineSuggestionsResponse((InlineSuggestionsResponse) obj);
            }
        });
        Trace.traceEnd(32L);
    }

    private void initConfigurationTracker() {
        ComponentName imeComponent = new ComponentName(getPackageName(), getClass().getName());
        String imeId = imeComponent.flattenToShortString();
        try {
            ServiceInfo si = getPackageManager().getServiceInfo(imeComponent, PackageManager.ComponentInfoFlags.of(32896L));
            try {
                XmlResourceParser parser = si.loadXmlMetaData(getPackageManager(), InputMethod.SERVICE_META_DATA);
                try {
                    TypedArray sa = getResources().obtainAttributes(Xml.asAttributeSet(parser), R.styleable.InputMethod);
                    try {
                        if (parser == null) {
                            throw new XmlPullParserException("No android.view.im meta-data");
                        }
                        int handledConfigChanges = sa.getInt(0, 0);
                        this.mConfigTracker.onInitialize(handledConfigChanges);
                        if (sa != null) {
                            sa.close();
                        }
                        if (parser != null) {
                            parser.close();
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                Log.wtf(TAG, "Unable to load input method " + imeId, e);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.wtf(TAG, "Unable to find input method " + imeId, e2);
        }
    }

    public void onInitializeInterface() {
    }

    void initialize() {
        if (!this.mInitialized) {
            this.mInitialized = true;
            onInitializeInterface();
        }
    }

    void initViews() {
        Trace.traceBegin(32L, "IMS.initViews");
        this.mInitialized = false;
        this.mViewsCreated = false;
        this.mShowInputRequested = false;
        this.mShowInputFlags = 0;
        this.mThemeAttrs = obtainStyledAttributes(android.R.styleable.InputMethodService);
        this.mRootView = this.mInflater.inflate(R.layout.input_method, (ViewGroup) null);
        this.mWindow.setContentView(this.mRootView);
        this.mRootView.getViewTreeObserver().addOnComputeInternalInsetsListener(this.mInsetsComputer);
        this.mFullscreenArea = (ViewGroup) this.mRootView.findViewById(R.id.fullscreenArea);
        this.mExtractViewHidden = false;
        this.mExtractFrame = (FrameLayout) this.mRootView.findViewById(16908316);
        this.mExtractView = null;
        this.mExtractEditText = null;
        this.mExtractAccessories = null;
        this.mExtractAction = null;
        this.mFullscreenApplied = false;
        this.mCandidatesFrame = (FrameLayout) this.mRootView.findViewById(16908317);
        this.mInputFrame = (FrameLayout) this.mRootView.findViewById(16908318);
        this.mInputView = null;
        this.mIsInputViewShown = false;
        this.mExtractFrame.setVisibility(8);
        this.mCandidatesVisibility = getCandidatesHiddenVisibility();
        this.mCandidatesFrame.setVisibility(this.mCandidatesVisibility);
        this.mInputFrame.setVisibility(8);
        this.mNavigationBarController.onViewInitialized();
        Trace.traceEnd(32L);
    }

    @Override // android.window.WindowProviderService, android.app.Service
    public void onDestroy() {
        this.mDestroyed = true;
        super.onDestroy();
        this.mRootView.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mInsetsComputer);
        doFinishInput();
        this.mNavigationBarController.onDestroy();
        this.mWindow.dismissForDestroyIfNecessary();
        if (this.mSettingsObserver != null) {
            this.mSettingsObserver.unregister();
            this.mSettingsObserver = null;
        }
        if (this.mToken != null) {
            InputMethodPrivilegedOperationsRegistry.remove(this.mToken);
        }
        this.mImeDispatcher = null;
        if ("com.vivo.penwrite".equals(getPackageName())) {
            this.mWindow = null;
            finishAndRemoveStylusHandwritingWindow();
        }
    }

    @Override // android.window.WindowProviderService, android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        this.mConfigTracker.onConfigurationChanged(newConfig, new Runnable() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.resetStateForNewConfiguration();
            }
        });
    }

    public void resetStateForNewConfiguration() {
        Trace.traceBegin(32L, "IMS.resetStateForNewConfiguration");
        boolean visible = this.mDecorViewVisible;
        int showFlags = this.mShowInputFlags;
        boolean showingInput = this.mShowInputRequested;
        CompletionInfo[] completions = this.mCurCompletions;
        this.mRootView.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mInsetsComputer);
        initViews();
        this.mInputViewStarted = false;
        this.mCandidatesViewStarted = false;
        if (this.mInputStarted) {
            doStartInput(getCurrentInputConnection(), getCurrentInputEditorInfo(), true);
        }
        if (visible) {
            if (showingInput) {
                if (dispatchOnShowInputRequested(showFlags, true)) {
                    showWindowWithToken(true, 44);
                    if (completions != null) {
                        this.mCurCompletions = completions;
                        onDisplayCompletions(completions);
                    }
                } else {
                    hideWindowWithToken(44);
                }
            } else if (this.mCandidatesVisibility == 0) {
                showWindowWithToken(false, 44);
            } else {
                hideWindowWithToken(44);
            }
            boolean showing = onEvaluateInputViewShown();
            setImeWindowStatus((showing ? 2 : 0) | 1, this.mBackDisposition);
        }
        Trace.traceEnd(32L);
    }

    @Override // android.inputmethodservice.AbstractInputMethodService
    @Deprecated
    public AbstractInputMethodService.AbstractInputMethodImpl onCreateInputMethodInterface() {
        return new InputMethodImpl();
    }

    @Override // android.inputmethodservice.AbstractInputMethodService
    @Deprecated
    public AbstractInputMethodService.AbstractInputMethodSessionImpl onCreateInputMethodSessionInterface() {
        return new InputMethodSessionImpl();
    }

    public LayoutInflater getLayoutInflater() {
        return this.mInflater;
    }

    public Dialog getWindow() {
        return this.mWindow;
    }

    public void setBackDisposition(int disposition) {
        if (disposition == this.mBackDisposition) {
            return;
        }
        if (disposition > 3 || disposition < 0) {
            Log.e(TAG, "Invalid back disposition value (" + disposition + ") specified.");
        } else {
            this.mBackDisposition = disposition;
            setImeWindowStatus(mapToImeWindowStatus(), this.mBackDisposition);
        }
    }

    public int getBackDisposition() {
        return this.mBackDisposition;
    }

    public int getMaxWidth() {
        WindowManager windowManager = (WindowManager) getSystemService(WindowManager.class);
        return WindowMetricsHelper.getBoundsExcludingNavigationBarAndCutout(windowManager.getCurrentWindowMetrics()).width();
    }

    public InputBinding getCurrentInputBinding() {
        return this.mInputBinding;
    }

    public InputConnection getCurrentInputConnection() {
        InputConnection ic = this.mStartedInputConnection;
        if (ic != null) {
            return ic;
        }
        return this.mInputConnection;
    }

    public final boolean switchToPreviousInputMethod() {
        return this.mPrivOps.switchToPreviousInputMethod();
    }

    public final boolean switchToNextInputMethod(boolean onlyCurrentIme) {
        return this.mPrivOps.switchToNextInputMethod(onlyCurrentIme);
    }

    public final boolean shouldOfferSwitchingToNextInputMethod() {
        return this.mPrivOps.shouldOfferSwitchingToNextInputMethod();
    }

    public boolean getCurrentInputStarted() {
        return this.mInputStarted;
    }

    public EditorInfo getCurrentInputEditorInfo() {
        return this.mInputEditorInfo;
    }

    public void reportFullscreenMode() {
        this.mPrivOps.reportFullscreenModeAsync(this.mIsFullscreen);
    }

    public void updateFullscreenMode() {
        View v;
        Trace.traceBegin(32L, "IMS.updateFullscreenMode");
        boolean isFullscreen = this.mShowInputRequested && onEvaluateFullscreenMode();
        boolean changed = this.mLastShowInputRequested != this.mShowInputRequested;
        if (this.mIsFullscreen != isFullscreen || !this.mFullscreenApplied) {
            changed = true;
            this.mIsFullscreen = isFullscreen;
            reportFullscreenMode();
            this.mFullscreenApplied = true;
            initialize();
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) this.mFullscreenArea.getLayoutParams();
            if (isFullscreen) {
                this.mFullscreenArea.setBackgroundDrawable(this.mThemeAttrs.getDrawable(0));
                lp.height = 0;
                lp.weight = 1.0f;
            } else {
                this.mFullscreenArea.setBackgroundDrawable(null);
                lp.height = -2;
                lp.weight = 0.0f;
            }
            ((ViewGroup) this.mFullscreenArea.getParent()).updateViewLayout(this.mFullscreenArea, lp);
            if (isFullscreen) {
                if (this.mExtractView == null && (v = onCreateExtractTextView()) != null) {
                    setExtractView(v);
                }
                startExtractingText(false);
            }
            updateExtractFrameVisibility();
        }
        if (changed) {
            onConfigureWindow(this.mWindow.getWindow(), isFullscreen, true ^ this.mShowInputRequested);
            this.mLastShowInputRequested = this.mShowInputRequested;
        }
        Trace.traceEnd(32L);
    }

    public void onConfigureWindow(Window win, boolean isFullscreen, boolean isCandidatesOnly) {
        int currentHeight = this.mWindow.getWindow().getAttributes().height;
        int newHeight = isFullscreen ? -1 : -2;
        if (this.mIsInputViewShown && currentHeight != newHeight && DEBUG) {
            Log.w(TAG, "Window size has been changed. This may cause jankiness of resizing window: " + currentHeight + " -> " + newHeight);
        }
        this.mWindow.getWindow().setLayout(-1, newHeight);
    }

    public boolean isFullscreenMode() {
        return this.mIsFullscreen;
    }

    public boolean onEvaluateFullscreenMode() {
        Configuration config = getResources().getConfiguration();
        if (config.orientation != 2) {
            return false;
        }
        return this.mInputEditorInfo == null || ((this.mInputEditorInfo.imeOptions & 33554432) == 0 && (this.mInputEditorInfo.internalImeOptions & 1) == 0);
    }

    public void setExtractViewShown(boolean shown) {
        if (this.mExtractViewHidden == shown) {
            this.mExtractViewHidden = !shown;
            updateExtractFrameVisibility();
        }
    }

    public boolean isExtractViewShown() {
        return this.mIsFullscreen && !this.mExtractViewHidden;
    }

    void updateExtractFrameVisibility() {
        int vis;
        updateCandidatesVisibility(this.mCandidatesVisibility == 0);
        if (isFullscreenMode()) {
            vis = this.mExtractViewHidden ? 4 : 0;
            this.mExtractFrame.setVisibility(vis);
        } else {
            vis = this.mCandidatesVisibility;
            this.mExtractFrame.setVisibility(8);
        }
        if (this.mDecorViewWasVisible && this.mFullscreenArea.getVisibility() != vis) {
            int animRes = this.mThemeAttrs.getResourceId(vis != 0 ? 2 : 1, 0);
            if (animRes != 0) {
                this.mFullscreenArea.startAnimation(AnimationUtils.loadAnimation(this, animRes));
            }
        }
        this.mFullscreenArea.setVisibility(vis);
    }

    public void onComputeInsets(Insets outInsets) {
        Trace.traceBegin(32L, "IMS.onComputeInsets");
        int[] loc = this.mTmpLocation;
        if (this.mInputFrame.getVisibility() == 0) {
            this.mInputFrame.getLocationInWindow(loc);
        } else {
            View decor = getWindow().getWindow().getDecorView();
            loc[1] = decor.getHeight();
        }
        if (isFullscreenMode()) {
            View decor2 = getWindow().getWindow().getDecorView();
            outInsets.contentTopInsets = decor2.getHeight();
        } else {
            outInsets.contentTopInsets = loc[1];
        }
        if (this.mCandidatesFrame.getVisibility() == 0) {
            this.mCandidatesFrame.getLocationInWindow(loc);
        }
        outInsets.visibleTopInsets = loc[1];
        outInsets.touchableInsets = 2;
        outInsets.touchableRegion.setEmpty();
        Trace.traceEnd(32L);
    }

    public void updateInputViewShown() {
        boolean isShown = this.mShowInputRequested && onEvaluateInputViewShown();
        if (this.mIsInputViewShown != isShown && this.mDecorViewVisible) {
            this.mIsInputViewShown = isShown;
            this.mInputFrame.setVisibility(isShown ? 0 : 8);
            if (this.mInputView == null) {
                initialize();
                View v = onCreateInputView();
                if (v != null) {
                    setInputView(v);
                }
            }
        }
    }

    public boolean isShowInputRequested() {
        return this.mShowInputRequested;
    }

    public boolean isInputViewShown() {
        return this.mDecorViewVisible;
    }

    public boolean onEvaluateInputViewShown() {
        if (this.mSettingsObserver == null) {
            Log.w(TAG, "onEvaluateInputViewShown: mSettingsObserver must not be null here.");
            return false;
        }
        if (this.mSettingsObserver.shouldShowImeWithHardKeyboard()) {
            return true;
        }
        Configuration config = getResources().getConfiguration();
        return config.keyboard == 1 || config.hardKeyboardHidden == 2;
    }

    public void setCandidatesViewShown(boolean shown) {
        updateCandidatesVisibility(shown);
        if (this.mShowInputRequested || this.mDecorViewVisible == shown) {
            return;
        }
        if (shown) {
            showWindowWithToken(false, 45);
        } else {
            hideWindowWithToken(45);
        }
    }

    void updateCandidatesVisibility(boolean shown) {
        int vis = shown ? 0 : getCandidatesHiddenVisibility();
        if (this.mCandidatesVisibility != vis) {
            this.mCandidatesFrame.setVisibility(vis);
            this.mCandidatesVisibility = vis;
        }
    }

    public int getCandidatesHiddenVisibility() {
        return isExtractViewShown() ? 8 : 4;
    }

    public void showStatusIcon(int iconResId) {
        this.mStatusIcon = iconResId;
        this.mPrivOps.updateStatusIconAsync(getPackageName(), iconResId);
    }

    public void hideStatusIcon() {
        this.mStatusIcon = 0;
        this.mPrivOps.updateStatusIconAsync(null, 0);
    }

    public void switchInputMethod(String id) {
        this.mPrivOps.setInputMethod(id);
    }

    public final void switchInputMethod(String id, InputMethodSubtype subtype) {
        this.mPrivOps.setInputMethodAndSubtype(id, subtype);
    }

    public void setExtractView(View view) {
        this.mExtractFrame.removeAllViews();
        this.mExtractFrame.addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.mExtractView = view;
        if (view != null) {
            this.mExtractEditText = (ExtractEditText) view.findViewById(16908325);
            this.mExtractEditText.setIME(this);
            this.mExtractAction = view.findViewById(16908377);
            if (this.mExtractAction != null) {
                this.mExtractAccessories = (ViewGroup) view.findViewById(16908378);
            }
            startExtractingText(false);
            return;
        }
        this.mExtractEditText = null;
        this.mExtractAccessories = null;
        this.mExtractAction = null;
    }

    public void setCandidatesView(View view) {
        this.mCandidatesFrame.removeAllViews();
        this.mCandidatesFrame.addView(view, new FrameLayout.LayoutParams(-1, -2));
    }

    public void setInputView(View view) {
        this.mInputFrame.removeAllViews();
        this.mInputFrame.addView(view, new FrameLayout.LayoutParams(-1, -2));
        this.mInputView = view;
    }

    public View onCreateExtractTextView() {
        if ("flip".equals(FtDeviceInfo.getDeviceType()) && getDisplay() != null && getDisplay().getDisplayId() == 1) {
            return this.mInflater.inflate(50528262, (ViewGroup) null);
        }
        return this.mInflater.inflate(R.layout.input_method_extract_view, (ViewGroup) null);
    }

    public View onCreateCandidatesView() {
        return null;
    }

    public View onCreateInputView() {
        return null;
    }

    public void onStartInputView(EditorInfo editorInfo, boolean restarting) {
    }

    public void onFinishInputView(boolean finishingInput) {
        InputConnection ic;
        if (!finishingInput && (ic = getCurrentInputConnection()) != null) {
            ic.finishComposingText();
        }
    }

    public void onStartCandidatesView(EditorInfo editorInfo, boolean restarting) {
    }

    public void onFinishCandidatesView(boolean finishingInput) {
        InputConnection ic;
        if (!finishingInput && (ic = getCurrentInputConnection()) != null) {
            ic.finishComposingText();
        }
    }

    public void onPrepareStylusHandwriting() {
    }

    public boolean onStartStylusHandwriting() {
        return false;
    }

    public boolean onStartConnectionlessStylusHandwriting(int inputType, CursorAnchorInfo cursorAnchorInfo) {
        return false;
    }

    public void onStylusHandwritingMotionEvent(MotionEvent motionEvent) {
        if (this.mInkWindow != null && this.mInkWindow.isInkViewVisible()) {
            this.mInkWindow.dispatchHandwritingEvent(motionEvent);
        } else {
            if (this.mPendingEvents == null) {
                this.mPendingEvents = new RingBuffer<>(MotionEvent.class, 500);
            }
            this.mPendingEvents.append(motionEvent);
            if (this.mInkWindow != null) {
                this.mInkWindow.setInkViewVisibilityListener(new InkWindow.InkVisibilityListener() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda1
                    @Override // android.inputmethodservice.InkWindow.InkVisibilityListener
                    public final void onInkViewVisible() {
                        this.f$0.lambda$onStylusHandwritingMotionEvent$3();
                    }
                });
            }
        }
        if (motionEvent.getAction() == 0) {
            scheduleStylusWindowIdleTimeout();
        }
    }

    public /* synthetic */ void lambda$onStylusHandwritingMotionEvent$3() {
        if (this.mPendingEvents != null && !this.mPendingEvents.isEmpty()) {
            for (MotionEvent event : this.mPendingEvents.toArray()) {
                if (this.mInkWindow == null) {
                    break;
                }
                this.mInkWindow.dispatchHandwritingEvent(event);
            }
            this.mPendingEvents.clear();
        }
    }

    public void onFinishStylusHandwriting() {
    }

    public final Window getStylusHandwritingWindow() {
        return this.mInkWindow;
    }

    public final void finishStylusHandwriting() {
        if (DEBUG) {
            Log.v(TAG, "finishStylusHandwriting()");
        }
        if (this.mInkWindow == null) {
            return;
        }
        if (!this.mHandwritingRequestId.isPresent()) {
            if (this.mHandwritingEventReceiver != null) {
                this.mHandwritingEventReceiver.dispose();
                this.mHandwritingEventReceiver = null;
            }
            if (this.mInkWindow != null) {
                this.mInkWindow.hide(false);
                return;
            }
            return;
        }
        if (this.mHandler != null && this.mFinishHwRunnable != null) {
            this.mHandler.removeCallbacks(this.mFinishHwRunnable);
        }
        this.mFinishHwRunnable = null;
        int requestId = this.mHandwritingRequestId.getAsInt();
        this.mHandwritingRequestId = OptionalInt.empty();
        this.mHandwritingEventReceiver.dispose();
        this.mHandwritingEventReceiver = null;
        this.mInkWindow.hide(false);
        if (this.mConnectionlessHandwritingCallback != null) {
            Log.i(TAG, "Connectionless handwriting session did not complete successfully");
            try {
                this.mConnectionlessHandwritingCallback.onError(2);
            } catch (RemoteException e) {
                Log.e(TAG, "Couldn't send connectionless handwriting error result", e);
            }
            this.mConnectionlessHandwritingCallback = null;
        }
        this.mIsConnectionlessHandwritingForDelegation = false;
        this.mPrivOps.resetStylusHandwriting(requestId);
        this.mOnPreparedStylusHwCalled = false;
        onFinishStylusHandwriting();
    }

    public final void finishConnectionlessStylusHandwriting(CharSequence text) {
        if (DEBUG) {
            Log.v(TAG, "finishConnectionlessStylusHandwriting()");
        }
        if (this.mConnectionlessHandwritingCallback != null) {
            try {
                if (!TextUtils.isEmpty(text)) {
                    this.mConnectionlessHandwritingCallback.onResult(text);
                    if (this.mIsConnectionlessHandwritingForDelegation) {
                        this.mHandwritingDelegationText = text;
                    }
                } else {
                    this.mConnectionlessHandwritingCallback.onError(0);
                }
            } catch (RemoteException e) {
                Log.e(TAG, "Couldn't send connectionless handwriting result", e);
            }
            this.mConnectionlessHandwritingCallback = null;
        }
        finishStylusHandwriting();
    }

    public void commitHandwritingDelegationTextIfAvailable() {
        InputConnection ic;
        if (!TextUtils.isEmpty(this.mHandwritingDelegationText) && (ic = getCurrentInputConnection()) != null) {
            ic.commitText(this.mHandwritingDelegationText, 1);
        }
        this.mHandwritingDelegationText = null;
    }

    public void discardHandwritingDelegationText() {
        this.mHandwritingDelegationText = null;
    }

    public void finishAndRemoveStylusHandwritingWindow() {
        cancelStylusWindowIdleTimeout();
        this.mOnPreparedStylusHwCalled = false;
        this.mStylusWindowIdleTimeoutRunnable = null;
        if (this.mInkWindow != null) {
            if (this.mHandwritingRequestId.isPresent()) {
                finishStylusHandwriting();
            }
            this.mInkWindow.hide(true);
            this.mInkWindow.destroy();
            this.mInkWindow = null;
        }
    }

    public void cancelStylusWindowIdleTimeout() {
        if (this.mStylusWindowIdleTimeoutRunnable != null && this.mHandler != null) {
            this.mHandler.removeCallbacks(this.mStylusWindowIdleTimeoutRunnable);
        }
    }

    public void scheduleStylusWindowIdleTimeout() {
        if (this.mHandler == null) {
            return;
        }
        cancelStylusWindowIdleTimeout();
        long timeout = this.mStylusWindowIdleTimeoutForTest > 0 ? this.mStylusWindowIdleTimeoutForTest : 300000L;
        this.mHandler.postDelayed(getStylusWindowIdleTimeoutRunnable(), timeout);
    }

    private Runnable getStylusWindowIdleTimeoutRunnable() {
        if (this.mStylusWindowIdleTimeoutRunnable == null) {
            this.mStylusWindowIdleTimeoutRunnable = new Runnable() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$getStylusWindowIdleTimeoutRunnable$4();
                }
            };
        }
        return this.mStylusWindowIdleTimeoutRunnable;
    }

    public /* synthetic */ void lambda$getStylusWindowIdleTimeoutRunnable$4() {
        finishAndRemoveStylusHandwritingWindow();
        this.mStylusWindowIdleTimeoutRunnable = null;
    }

    public final void setStylusHandwritingSessionTimeout(Duration duration) {
        long timeoutMs = duration.toMillis();
        if (timeoutMs <= 0) {
            throw new IllegalStateException("A positive value should be set for Stylus handwriting session timeout.");
        }
        if (timeoutMs > 30000) {
            timeoutMs = 30000;
        }
        this.mStylusHwSessionsTimeout = timeoutMs;
        scheduleHandwritingSessionTimeout();
    }

    public static final Duration getStylusHandwritingIdleTimeoutMax() {
        return Duration.ofMillis(30000L);
    }

    public final Duration getStylusHandwritingSessionTimeout() {
        return Duration.ofMillis(this.mStylusHwSessionsTimeout);
    }

    private Runnable getFinishHandwritingRunnable() {
        if (this.mFinishHwRunnable != null) {
            return this.mFinishHwRunnable;
        }
        Runnable runnable = new Runnable() { // from class: android.inputmethodservice.InputMethodService$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getFinishHandwritingRunnable$5();
            }
        };
        this.mFinishHwRunnable = runnable;
        return runnable;
    }

    public /* synthetic */ void lambda$getFinishHandwritingRunnable$5() {
        if (this.mHandler != null) {
            this.mHandler.removeCallbacks(this.mFinishHwRunnable);
        }
        Log.d(TAG, "Stylus handwriting idle timed-out. calling finishStylusHandwriting()");
        this.mFinishHwRunnable = null;
        finishStylusHandwriting();
    }

    public void scheduleHandwritingSessionTimeout() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(getMainLooper());
        }
        if (this.mFinishHwRunnable != null) {
            this.mHandler.removeCallbacks(this.mFinishHwRunnable);
        }
        this.mHandler.postDelayed(getFinishHandwritingRunnable(), this.mStylusHwSessionsTimeout);
    }

    public boolean onShowInputRequested(int flags, boolean configChange) {
        if (!onEvaluateInputViewShown()) {
            return false;
        }
        if ((flags & 1) == 0) {
            if (!configChange && onEvaluateFullscreenMode() && !isInputViewShown()) {
                return false;
            }
            if (!this.mSettingsObserver.shouldShowImeWithHardKeyboard() && getResources().getConfiguration().keyboard != 1) {
                return false;
            }
        }
        return true;
    }

    public boolean dispatchOnShowInputRequested(int flags, boolean configChange) {
        boolean result = onShowInputRequested(flags, configChange);
        this.mInlineSuggestionSessionController.notifyOnShowInputRequested(result);
        if (result) {
            this.mShowInputFlags = flags;
        } else {
            this.mShowInputFlags = 0;
        }
        return result;
    }

    private void showWindowWithToken(boolean showInput, int reason) {
        this.mCurStatsToken = createStatsToken(true, reason, ImeTracker.isFromUser(this.mRootView));
        showWindow(showInput);
    }

    public void showWindow(boolean z) {
        int i;
        if (DEBUG) {
            Log.v(TAG, "Showing window: showInput=" + z + " mShowInputRequested=" + this.mShowInputRequested + " mViewsCreated=" + this.mViewsCreated + " mDecorViewVisible=" + this.mDecorViewVisible + " mWindowVisible=" + this.mWindowVisible + " mInputStarted=" + this.mInputStarted + " mShowInputFlags=" + this.mShowInputFlags);
        }
        ImeTracker.Token tokenCreateStatsToken = this.mCurStatsToken != null ? this.mCurStatsToken : createStatsToken(true, 42, ImeTracker.isFromUser(this.mRootView));
        this.mCurStatsToken = null;
        if (this.mInShowWindow) {
            Log.w(TAG, "Re-entrance in to showWindow");
            ImeTracker.forLogging().onCancelled(tokenCreateStatsToken, 44);
            return;
        }
        ImeTracker.forLogging().onProgress(tokenCreateStatsToken, 44);
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#showWindow", this.mDumper, null);
        Trace.traceBegin(32L, "IMS.showWindow");
        this.mDecorViewWasVisible = this.mDecorViewVisible;
        this.mInShowWindow = true;
        boolean z2 = this.mDecorViewVisible;
        if (isInputViewShown()) {
            i = !this.mWindowVisible ? 4 : 2;
        } else {
            i = 0;
        }
        int i2 = (z2 ? 1 : 0) | i;
        startViews(prepareWindow(z));
        int iMapToImeWindowStatus = mapToImeWindowStatus();
        if (i2 != iMapToImeWindowStatus) {
            setImeWindowStatus(iMapToImeWindowStatus, this.mBackDisposition);
        }
        this.mNavigationBarController.onWindowShown();
        onWindowShown();
        hideCursorControllerIfNeed();
        this.mWindowVisible = true;
        if (DEBUG) {
            Log.v(TAG, "showWindow: draw decorView!");
        }
        this.mWindow.show();
        this.mDecorViewWasVisible = true;
        applyVisibilityInInsetsConsumerIfNecessary(true, tokenCreateStatsToken);
        cancelImeSurfaceRemoval();
        this.mInShowWindow = false;
        Trace.traceEnd(32L);
        registerDefaultOnBackInvokedCallback();
    }

    private void registerDefaultOnBackInvokedCallback() {
        if (!this.mBackCallbackRegistered && this.mWindow != null) {
            if (getApplicationInfo().isOnBackInvokedCallbackEnabled() && android.view.inputmethod.Flags.predictiveBackIme()) {
                this.mWindow.getOnBackInvokedDispatcher().registerSystemOnBackInvokedCallback(this.mCompatBackCallback);
            } else {
                this.mWindow.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mCompatBackCallback);
            }
            this.mBackCallbackRegistered = true;
        }
    }

    private void unregisterDefaultOnBackInvokedCallback() {
        if (this.mBackCallbackRegistered && this.mWindow != null) {
            this.mWindow.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mCompatBackCallback);
            this.mBackCallbackRegistered = false;
        }
    }

    private KeyEvent createBackKeyEvent(int action, boolean isTracking) {
        long when = SystemClock.uptimeMillis();
        return new KeyEvent(when, when, action, 4, 0, 0, -1, 0, (isTracking ? 512 : 0) | 72, 257);
    }

    private boolean prepareWindow(boolean showInput) {
        boolean doShowInput = false;
        this.mDecorViewVisible = true;
        if (!this.mShowInputRequested && this.mInputStarted && showInput) {
            doShowInput = true;
            this.mShowInputRequested = true;
        }
        if (DEBUG) {
            Log.v(TAG, "showWindow: updating UI");
        }
        initialize();
        updateFullscreenMode();
        updateInputViewShown();
        if (!this.mViewsCreated) {
            this.mViewsCreated = true;
            initialize();
            if (DEBUG) {
                Log.v(TAG, "CALL: onCreateCandidatesView");
            }
            View v = onCreateCandidatesView();
            if (DEBUG) {
                Log.v(TAG, "showWindow: candidates=" + v);
            }
            if (v != null) {
                setCandidatesView(v);
            }
        }
        return doShowInput;
    }

    private void startViews(boolean doShowInput) {
        if (this.mShowInputRequested) {
            if (!this.mInputViewStarted) {
                if (DEBUG) {
                    Log.v(TAG, "CALL: onStartInputView");
                }
                this.mInputViewStarted = true;
                this.mInlineSuggestionSessionController.notifyOnStartInputView();
                onStartInputView(this.mInputEditorInfo, false);
            }
        } else if (!this.mCandidatesViewStarted) {
            if (DEBUG) {
                Log.v(TAG, "CALL: onStartCandidatesView");
            }
            this.mCandidatesViewStarted = true;
            onStartCandidatesView(this.mInputEditorInfo, false);
        }
        if (doShowInput) {
            startExtractingText(false);
        }
    }

    private void applyVisibilityInInsetsConsumerIfNecessary(boolean setVisible, ImeTracker.Token statsToken) {
        if (this.mIsSecureMethod) {
            return;
        }
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#applyVisibilityInInsetsConsumerIfNecessary", this.mDumper, null);
        this.mPrivOps.applyImeVisibilityAsync(setVisible ? this.mCurShowInputToken : this.mCurHideInputToken, setVisible, statsToken);
    }

    private void finishViews(boolean finishingInput) {
        if (this.mInputViewStarted) {
            if (DEBUG) {
                Log.v(TAG, "CALL: onFinishInputView");
            }
            this.mInlineSuggestionSessionController.notifyOnFinishInputView();
            onFinishInputView(finishingInput);
        } else if (this.mCandidatesViewStarted) {
            if (DEBUG) {
                Log.v(TAG, "CALL: onFinishCandidatesView");
            }
            onFinishCandidatesView(finishingInput);
        }
        this.mInputViewStarted = false;
        this.mCandidatesViewStarted = false;
    }

    private void hideWindowWithToken(int reason) {
        boolean isFromUser = ImeTracker.isFromUser(this.mRootView) || reason == 29;
        this.mCurStatsToken = createStatsToken(false, reason, isFromUser);
        hideWindow();
    }

    public void hideWindow() {
        if (DEBUG) {
            Log.v(TAG, "CALL: hideWindow");
        }
        ImeTracker.Token statsToken = this.mCurStatsToken != null ? this.mCurStatsToken : createStatsToken(false, 43, ImeTracker.isFromUser(this.mRootView));
        this.mCurStatsToken = null;
        ImeTracker.forLogging().onProgress(statsToken, 45);
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#hideWindow", this.mDumper, null);
        setImeWindowStatus(0, this.mBackDisposition);
        applyVisibilityInInsetsConsumerIfNecessary(false, statsToken);
        this.mWindowVisible = false;
        finishViews(false);
        if (this.mDecorViewVisible) {
            if (this.mIsSecureMethod) {
                this.mWindow.hide();
            } else if (this.mInputView != null) {
                this.mInputView.dispatchWindowVisibilityChanged(8);
            }
            this.mDecorViewVisible = false;
            onWindowHidden();
            this.mDecorViewWasVisible = false;
        }
        this.mLastWasInFullscreenMode = this.mIsFullscreen;
        updateFullscreenMode();
        unregisterDefaultOnBackInvokedCallback();
    }

    public void onWindowShown() {
    }

    public void onWindowHidden() {
    }

    public void onBindInput() {
    }

    public void onUnbindInput() {
    }

    public void onStartInput(EditorInfo attribute, boolean restarting) {
    }

    void doFinishInput() {
        if (DEBUG) {
            Log.v(TAG, "CALL: doFinishInput");
        }
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#doFinishInput", this.mDumper, null);
        finishViews(true);
        if (this.mInputStarted) {
            this.mInlineSuggestionSessionController.notifyOnFinishInput();
            if (DEBUG) {
                Log.v(TAG, "CALL: onFinishInput");
            }
            onFinishInput();
        }
        this.mInputStarted = false;
        this.mStartedInputConnection = null;
        this.mCurCompletions = null;
        if (!this.mOnPreparedStylusHwCalled) {
            finishStylusHandwriting();
        }
        unregisterDefaultOnBackInvokedCallback();
    }

    void doStartInput(InputConnection ic, EditorInfo editorInfo, boolean restarting) {
        if (!restarting && this.mInputStarted) {
            doFinishInput();
        }
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#doStartInput", this.mDumper, null);
        this.mInputStarted = true;
        this.mStartedInputConnection = ic;
        this.mInputEditorInfo = editorInfo;
        initialize();
        this.mInlineSuggestionSessionController.notifyOnStartInput(editorInfo == null ? null : editorInfo.packageName, editorInfo != null ? editorInfo.autofillId : null);
        if (DEBUG) {
            Log.v(TAG, "CALL: onStartInput");
        }
        onStartInput(editorInfo, restarting);
        if (this.mDecorViewVisible) {
            if (this.mShowInputRequested) {
                if (DEBUG) {
                    Log.v(TAG, "CALL: onStartInputView");
                }
                this.mInputViewStarted = true;
                this.mInlineSuggestionSessionController.notifyOnStartInputView();
                onStartInputView(this.mInputEditorInfo, restarting);
                startExtractingText(true);
                return;
            }
            if (this.mCandidatesVisibility == 0) {
                if (DEBUG) {
                    Log.v(TAG, "CALL: onStartCandidatesView");
                }
                this.mCandidatesViewStarted = true;
                onStartCandidatesView(this.mInputEditorInfo, restarting);
            }
        }
    }

    public void onFinishInput() {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.finishComposingText();
        }
    }

    public void onDisplayCompletions(CompletionInfo[] completions) {
    }

    public void onUpdateExtractedText(int token, ExtractedText text) {
        if (this.mExtractedToken == token && text != null && this.mExtractEditText != null) {
            this.mExtractedText = text;
            this.mExtractEditText.setExtractedText(text);
        }
    }

    public void onUpdateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) {
        ExtractEditText eet = this.mExtractEditText;
        if (eet != null && isFullscreenMode() && this.mExtractedText != null) {
            int off = this.mExtractedText.startOffset;
            eet.startInternalChanges();
            int newSelStart2 = newSelStart - off;
            int newSelEnd2 = newSelEnd - off;
            int len = eet.getText().length();
            if (newSelStart2 < 0) {
                newSelStart2 = 0;
            } else if (newSelStart2 > len) {
                newSelStart2 = len;
            }
            if (newSelEnd2 < 0) {
                newSelEnd2 = 0;
            } else if (newSelEnd2 > len) {
                newSelEnd2 = len;
            }
            eet.setSelection(newSelStart2, newSelEnd2);
            eet.finishInternalChanges();
        }
    }

    @Deprecated
    public void onViewClicked(boolean focusChanged) {
    }

    public void onUpdateEditorToolType(int toolType) {
    }

    @Deprecated
    public void onUpdateCursor(Rect newCursor) {
    }

    public void onUpdateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
    }

    public void requestHideSelf(int flags) {
        requestHideSelf(flags, 5);
    }

    private void requestHideSelf(int flags, int reason) {
        boolean isFromUser = ImeTracker.isFromUser(this.mRootView) || reason == 29;
        ImeTracker.Token statsToken = createStatsToken(false, reason, isFromUser);
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#requestHideSelf", this.mDumper, null);
        this.mPrivOps.hideMySoftInput(statsToken, flags, reason);
    }

    public final void requestShowSelf(int flags) {
        requestShowSelf(flags, 3);
    }

    private void requestShowSelf(int flags, int reason) {
        ImeTracker.Token statsToken = createStatsToken(true, reason, ImeTracker.isFromUser(this.mRootView));
        ImeTracing.getInstance().triggerServiceDump("InputMethodService#requestShowSelf", this.mDumper, null);
        this.mPrivOps.showMySoftInput(statsToken, flags, reason);
    }

    private boolean handleBack(boolean doIt) {
        if (this.mShowInputRequested) {
            if (doIt) {
                requestHideSelf(0, 29);
            }
            return true;
        }
        if (!this.mDecorViewVisible) {
            return false;
        }
        if (this.mCandidatesVisibility == 0) {
            if (doIt) {
                setCandidatesViewShown(false);
            }
        } else if (doIt) {
            hideWindowWithToken(29);
        }
        return true;
    }

    private ExtractEditText getExtractEditTextIfVisible() {
        if (!isExtractViewShown() || !isInputViewShown()) {
            return null;
        }
        return this.mExtractEditText;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (android.view.inputmethod.Flags.useHandwritingListenerForTooltype()) {
            updateEditorToolTypeInternal(0);
        }
        if (keyCode == 4) {
            ExtractEditText eet = getExtractEditTextIfVisible();
            if (eet != null && eet.handleBackInTextActionModeIfNeeded(event)) {
                return true;
            }
            if (!handleBack(false)) {
                return false;
            }
            event.startTracking();
            return true;
        }
        if (keyCode == 62 && KeyEvent.metaStateHasModifiers(event.getMetaState() & (-194), 4096) && this.mDecorViewVisible && this.mWindowVisible) {
            int direction = (event.getMetaState() & 193) == 0 ? 1 : -1;
            this.mPrivOps.switchKeyboardLayoutAsync(direction);
            event.startTracking();
            return true;
        }
        if (android.view.inputmethod.Flags.ctrlShiftShortcut()) {
            if (keyCode == 59 || keyCode == 60) {
                this.mUsingCtrlShiftShortcut = KeyEvent.metaStateHasModifiers(event.getMetaState() & (-194), 4096);
            } else if (keyCode == 113 || keyCode == 114) {
                this.mUsingCtrlShiftShortcut = KeyEvent.metaStateHasModifiers(event.getMetaState() & (-28673), 1);
            } else {
                this.mUsingCtrlShiftShortcut = false;
            }
        }
        return doMovementKey(keyCode, event, -1);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int keyCode, KeyEvent event) {
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int keyCode, int count, KeyEvent event) {
        return doMovementKey(keyCode, event, count);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (android.view.inputmethod.Flags.ctrlShiftShortcut()) {
            if (keyCode == 59 || keyCode == 60 || keyCode == 113 || keyCode == 114) {
                if (this.mUsingCtrlShiftShortcut && event.hasNoModifiers()) {
                    this.mUsingCtrlShiftShortcut = false;
                    if (this.mDecorViewVisible && this.mWindowVisible) {
                        switchToNextInputMethod(false);
                        return true;
                    }
                }
            } else {
                this.mUsingCtrlShiftShortcut = false;
            }
        }
        if (keyCode == 4) {
            ExtractEditText eet = getExtractEditTextIfVisible();
            if (eet != null && eet.handleBackInTextActionModeIfNeeded(event)) {
                return true;
            }
            if (event.isTracking() && !event.isCanceled()) {
                return handleBack(true);
            }
        } else if (keyCode == 62 && event.isTracking() && !event.isCanceled()) {
            return true;
        }
        return doMovementKey(keyCode, event, -2);
    }

    @Override // android.inputmethodservice.AbstractInputMethodService
    public boolean onTrackballEvent(MotionEvent event) {
        if (DEBUG) {
            Log.v(TAG, "onTrackballEvent: " + event);
            return false;
        }
        return false;
    }

    @Override // android.inputmethodservice.AbstractInputMethodService
    public boolean onGenericMotionEvent(MotionEvent event) {
        if (DEBUG) {
            Log.v(TAG, "onGenericMotionEvent(): event " + event);
            return false;
        }
        return false;
    }

    public void onAppPrivateCommand(String action, Bundle data) {
    }

    public void onToggleSoftInput(int showFlags, int hideFlags) {
        if (DEBUG) {
            Log.v(TAG, "toggleSoftInput()");
        }
        if (isInputViewShown()) {
            requestHideSelf(hideFlags, 30);
        } else {
            requestShowSelf(showFlags, 53);
        }
    }

    void reportExtractedMovement(int keyCode, int count) {
        int dx = 0;
        int dy = 0;
        switch (keyCode) {
            case 19:
                dy = -count;
                break;
            case 20:
                dy = count;
                break;
            case 21:
                dx = -count;
                break;
            case 22:
                dx = count;
                break;
        }
        onExtractedCursorMovement(dx, dy);
    }

    boolean doMovementKey(int keyCode, KeyEvent event, int count) {
        ExtractEditText eet = getExtractEditTextIfVisible();
        if (eet != null) {
            MovementMethod movement = eet.getMovementMethod();
            Layout layout = eet.getLayout();
            if (movement != null && layout != null) {
                if (count == -1) {
                    if (movement.onKeyDown(eet, eet.getText(), keyCode, event)) {
                        reportExtractedMovement(keyCode, 1);
                        return true;
                    }
                } else if (count == -2) {
                    if (movement.onKeyUp(eet, eet.getText(), keyCode, event)) {
                        return true;
                    }
                } else if (movement.onKeyOther(eet, eet.getText(), event)) {
                    reportExtractedMovement(keyCode, count);
                } else {
                    KeyEvent down = KeyEvent.changeAction(event, 0);
                    if (movement.onKeyDown(eet, eet.getText(), keyCode, down)) {
                        KeyEvent up = KeyEvent.changeAction(event, 1);
                        movement.onKeyUp(eet, eet.getText(), keyCode, up);
                        while (true) {
                            count--;
                            if (count <= 0) {
                                break;
                            }
                            movement.onKeyDown(eet, eet.getText(), keyCode, down);
                            movement.onKeyUp(eet, eet.getText(), keyCode, up);
                        }
                        reportExtractedMovement(keyCode, count);
                    }
                }
            }
            switch (keyCode) {
            }
            return true;
        }
        return false;
    }

    public void sendDownUpKeyEvents(int keyEventCode) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) {
            return;
        }
        long eventTime = SystemClock.uptimeMillis();
        ic.sendKeyEvent(new KeyEvent(eventTime, eventTime, 0, keyEventCode, 0, 0, -1, 0, 6));
        ic.sendKeyEvent(new KeyEvent(eventTime, SystemClock.uptimeMillis(), 1, keyEventCode, 0, 0, -1, 0, 6));
    }

    public boolean sendDefaultEditorAction(boolean fromEnterKey) {
        EditorInfo ei = getCurrentInputEditorInfo();
        if (ei == null) {
            return false;
        }
        if ((!fromEnterKey || (ei.imeOptions & 1073741824) == 0) && (ei.imeOptions & 255) != 1) {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) {
                ic.performEditorAction(ei.imeOptions & 255);
            }
            return true;
        }
        return false;
    }

    public void sendKeyChar(char charCode) {
        switch (charCode) {
            case '\n':
                if (!sendDefaultEditorAction(true)) {
                    sendDownUpKeyEvents(66);
                    break;
                }
                break;
            default:
                if (charCode >= '0' && charCode <= '9') {
                    sendDownUpKeyEvents((charCode - '0') + 7);
                    break;
                } else {
                    InputConnection ic = getCurrentInputConnection();
                    if (ic != null) {
                        ic.commitText(String.valueOf(charCode), 1);
                        break;
                    }
                }
                break;
        }
    }

    public void onExtractedSelectionChanged(int start, int end) {
        InputConnection conn = getCurrentInputConnection();
        if (conn != null) {
            conn.setSelection(start, end);
        }
    }

    public void onExtractedDeleteText(int start, int end) {
        InputConnection conn = getCurrentInputConnection();
        if (conn != null) {
            conn.finishComposingText();
            conn.setSelection(start, start);
            conn.deleteSurroundingText(0, end - start);
        }
    }

    public void onExtractedReplaceText(int start, int end, CharSequence text) {
        InputConnection conn = getCurrentInputConnection();
        if (conn != null) {
            conn.setComposingRegion(start, end);
            conn.commitText(text, 1);
        }
    }

    public void onExtractedSetSpan(Object span, int start, int end, int flags) {
        InputConnection conn = getCurrentInputConnection();
        if (conn == null || !conn.setSelection(start, end)) {
            return;
        }
        CharSequence text = conn.getSelectedText(1);
        if (text instanceof Spannable) {
            ((Spannable) text).setSpan(span, 0, text.length(), flags);
            conn.setComposingRegion(start, end);
            conn.commitText(text, 1);
        }
    }

    public void onExtractedTextClicked() {
        if (this.mExtractEditText != null && this.mExtractEditText.hasVerticalScrollBar()) {
            setCandidatesViewShown(false);
        }
    }

    public void onExtractedCursorMovement(int dx, int dy) {
        if (this.mExtractEditText != null && dy != 0 && this.mExtractEditText.hasVerticalScrollBar()) {
            setCandidatesViewShown(false);
        }
    }

    public boolean onExtractTextContextMenuItem(int id) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.performContextMenuAction(id);
            return true;
        }
        return true;
    }

    public CharSequence getTextForImeAction(int imeOptions) {
        switch (imeOptions & 255) {
            case 1:
                return null;
            case 2:
                return getText(R.string.ime_action_go);
            case 3:
                return getText(R.string.ime_action_search);
            case 4:
                return getText(R.string.ime_action_send);
            case 5:
                return getText(R.string.ime_action_next);
            case 6:
                return getText(R.string.ime_action_done);
            case 7:
                return getText(R.string.ime_action_previous);
            default:
                return getText(R.string.ime_action_default);
        }
    }

    private int getIconForImeAction(int imeOptions) {
        switch (imeOptions & 255) {
            case 2:
                return R.drawable.ic_input_extract_action_go;
            case 3:
                return R.drawable.ic_input_extract_action_search;
            case 4:
                return R.drawable.ic_input_extract_action_send;
            case 5:
                return R.drawable.ic_input_extract_action_next;
            case 6:
                return R.drawable.ic_input_extract_action_done;
            case 7:
                return R.drawable.ic_input_extract_action_previous;
            default:
                return R.drawable.ic_input_extract_action_return;
        }
    }

    public void onUpdateExtractingVisibility(EditorInfo ei) {
        if (ei.inputType == 0 || (ei.imeOptions & 268435456) != 0) {
            setExtractViewShown(false);
        } else {
            setExtractViewShown(true);
        }
    }

    public void onUpdateExtractingViews(EditorInfo ei) {
        if (!isExtractViewShown() || this.mExtractAccessories == null) {
            return;
        }
        boolean hasAction = (ei.actionLabel == null && ((ei.imeOptions & 255) == 1 || (ei.imeOptions & 536870912) != 0 || ei.inputType == 0)) ? false : true;
        if (hasAction) {
            this.mExtractAccessories.setVisibility(0);
            if (this.mExtractAction != null) {
                if (this.mExtractAction instanceof ImageButton) {
                    ((ImageButton) this.mExtractAction).setImageResource(getIconForImeAction(ei.imeOptions));
                    if (ei.actionLabel != null) {
                        this.mExtractAction.setContentDescription(ei.actionLabel);
                    } else {
                        this.mExtractAction.setContentDescription(getTextForImeAction(ei.imeOptions));
                    }
                } else if (ei.actionLabel != null) {
                    ((TextView) this.mExtractAction).lambda$setTextAsync$0(ei.actionLabel);
                } else {
                    ((TextView) this.mExtractAction).lambda$setTextAsync$0(getTextForImeAction(ei.imeOptions));
                }
                if ("flip".equals(FtDeviceInfo.getDeviceType()) && getDisplay() != null && getDisplay().getDisplayId() == 1) {
                    this.mExtractAccessories.setOnClickListener(this.mActionClickListener);
                }
                this.mExtractAction.setOnClickListener(this.mActionClickListener);
                return;
            }
            return;
        }
        this.mExtractAccessories.setVisibility(8);
        if (this.mExtractAction != null) {
            this.mExtractAction.setOnClickListener(null);
        }
    }

    public void onExtractingInputChanged(EditorInfo ei) {
        if (ei.inputType == 0) {
            requestHideSelf(2, 31);
        }
    }

    void startExtractingText(boolean inputChanged) {
        ExtractEditText eet = this.mExtractEditText;
        if (eet != null && getCurrentInputStarted() && isFullscreenMode()) {
            this.mExtractedToken++;
            ExtractedTextRequest req = new ExtractedTextRequest();
            req.token = this.mExtractedToken;
            req.flags = 1;
            req.hintMaxLines = 10;
            req.hintMaxChars = 10000;
            InputConnection ic = getCurrentInputConnection();
            this.mExtractedText = ic == null ? null : ic.getExtractedText(req, 1);
            if (this.mExtractedText == null || ic == null) {
                Log.e(TAG, "Unexpected null in startExtractingText : mExtractedText = " + this.mExtractedText + ", input connection = " + ic);
            }
            EditorInfo ei = getCurrentInputEditorInfo();
            try {
                eet.startInternalChanges();
                onUpdateExtractingVisibility(ei);
                onUpdateExtractingViews(ei);
                int inputType = ei.inputType;
                if ((inputType & 15) == 1 && (262144 & inputType) != 0) {
                    inputType |= 131072;
                }
                eet.setInputType(inputType);
                eet.setHint(ei.hintText);
                if (this.mExtractedText != null) {
                    eet.setEnabled(true);
                    eet.setExtractedText(this.mExtractedText);
                } else {
                    eet.setEnabled(false);
                    eet.lambda$setTextAsync$0("");
                }
                if (inputChanged) {
                    onExtractingInputChanged(ei);
                }
            } finally {
                eet.finishInternalChanges();
            }
        }
    }

    public void dispatchOnCurrentInputMethodSubtypeChanged(InputMethodSubtype newSubtype) {
        synchronized (this.mLock) {
            this.mNotifyUserActionSent = false;
        }
        onCurrentInputMethodSubtypeChanged(newSubtype);
    }

    protected void onCurrentInputMethodSubtypeChanged(InputMethodSubtype newSubtype) {
    }

    @Deprecated
    public int getInputMethodWindowRecommendedHeight() {
        Log.w(TAG, "getInputMethodWindowRecommendedHeight() is deprecated and now always returns 0. Do not use this method.");
        return 0;
    }

    public final boolean isImeNavigationBarShownForTesting() {
        return this.mNavigationBarController.isShown();
    }

    /* renamed from: android.inputmethodservice.InputMethodService$1 */
    class AnonymousClass1 implements InputMethodServiceInternal {
        AnonymousClass1() {
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public Context getContext() {
            return InputMethodService.this;
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public void exposeContent(InputContentInfo inputContentInfo, InputConnection inputConnection) {
            if (inputConnection == null || InputMethodService.this.getCurrentInputConnection() != inputConnection) {
                return;
            }
            exposeContentInternal(inputContentInfo, InputMethodService.this.getCurrentInputEditorInfo());
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public void notifyUserActionIfNecessary() {
            synchronized (InputMethodService.this.mLock) {
                if (InputMethodService.this.mNotifyUserActionSent) {
                    return;
                }
                InputMethodService.this.mPrivOps.notifyUserActionAsync();
                InputMethodService.this.mNotifyUserActionSent = true;
            }
        }

        private void exposeContentInternal(InputContentInfo inputContentInfo, EditorInfo editorInfo) {
            Uri contentUri = inputContentInfo.getContentUri();
            IInputContentUriToken uriToken = InputMethodService.this.mPrivOps.createInputContentUriToken(contentUri, editorInfo.packageName);
            if (uriToken == null) {
                Log.e(InputMethodService.TAG, "createInputContentAccessToken failed. contentUri=" + contentUri.toString() + " packageName=" + editorInfo.packageName);
            } else {
                inputContentInfo.setUriToken(uriToken);
            }
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public void dump(FileDescriptor fd, PrintWriter fout, String[] args) {
            InputMethodService.this.dump(fd, fout, args);
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public void triggerServiceDump(String where, byte[] icProto) {
            ImeTracing.getInstance().triggerServiceDump(where, InputMethodService.this.mDumper, icProto);
        }

        @Override // android.inputmethodservice.InputMethodServiceInternal
        public boolean isServiceDestroyed() {
            return InputMethodService.this.mDestroyed;
        }
    }

    @Override // android.inputmethodservice.AbstractInputMethodService
    final InputMethodServiceInternal createInputMethodServiceInternal() {
        return new InputMethodServiceInternal() { // from class: android.inputmethodservice.InputMethodService.1
            AnonymousClass1() {
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public Context getContext() {
                return InputMethodService.this;
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public void exposeContent(InputContentInfo inputContentInfo, InputConnection inputConnection) {
                if (inputConnection == null || InputMethodService.this.getCurrentInputConnection() != inputConnection) {
                    return;
                }
                exposeContentInternal(inputContentInfo, InputMethodService.this.getCurrentInputEditorInfo());
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public void notifyUserActionIfNecessary() {
                synchronized (InputMethodService.this.mLock) {
                    if (InputMethodService.this.mNotifyUserActionSent) {
                        return;
                    }
                    InputMethodService.this.mPrivOps.notifyUserActionAsync();
                    InputMethodService.this.mNotifyUserActionSent = true;
                }
            }

            private void exposeContentInternal(InputContentInfo inputContentInfo, EditorInfo editorInfo) {
                Uri contentUri = inputContentInfo.getContentUri();
                IInputContentUriToken uriToken = InputMethodService.this.mPrivOps.createInputContentUriToken(contentUri, editorInfo.packageName);
                if (uriToken == null) {
                    Log.e(InputMethodService.TAG, "createInputContentAccessToken failed. contentUri=" + contentUri.toString() + " packageName=" + editorInfo.packageName);
                } else {
                    inputContentInfo.setUriToken(uriToken);
                }
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public void dump(FileDescriptor fd, PrintWriter fout, String[] args) {
                InputMethodService.this.dump(fd, fout, args);
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public void triggerServiceDump(String where, byte[] icProto) {
                ImeTracing.getInstance().triggerServiceDump(where, InputMethodService.this.mDumper, icProto);
            }

            @Override // android.inputmethodservice.InputMethodServiceInternal
            public boolean isServiceDestroyed() {
                return InputMethodService.this.mDestroyed;
            }
        };
    }

    public int mapToImeWindowStatus() {
        return (isInputViewShown() ? 2 : 0) | 1;
    }

    public ImeTracker.Token createStatsToken(boolean show, int reason, boolean isFromUser) {
        return ImeTracker.forLogging().onStart(show ? 1 : 2, 7, reason, isFromUser);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.inputmethodservice.AbstractInputMethodService, android.app.Service
    public void dump(FileDescriptor fd, PrintWriter fout, String[] args) {
        Printer p = new PrintWriterPrinter(fout);
        p.println("Input method service state for " + this + ":");
        p.println("  mViewsCreated=" + this.mViewsCreated);
        p.println("  mDecorViewVisible=" + this.mDecorViewVisible + " mDecorViewWasVisible=" + this.mDecorViewWasVisible + " mWindowVisible=" + this.mWindowVisible + " mInShowWindow=" + this.mInShowWindow);
        p.println("  Configuration=" + getResources().getConfiguration());
        p.println("  mToken=" + this.mToken);
        p.println("  mInputBinding=" + this.mInputBinding);
        p.println("  mInputConnection=" + this.mInputConnection);
        p.println("  mStartedInputConnection=" + this.mStartedInputConnection);
        p.println("  mInputStarted=" + this.mInputStarted + " mInputViewStarted=" + this.mInputViewStarted + " mCandidatesViewStarted=" + this.mCandidatesViewStarted);
        if (this.mInputEditorInfo != null) {
            p.println("  mInputEditorInfo:");
            this.mInputEditorInfo.dump(p, "    ", false);
        } else {
            p.println("  mInputEditorInfo: null");
        }
        p.println("  mShowInputRequested=" + this.mShowInputRequested + " mLastShowInputRequested=" + this.mLastShowInputRequested + " mShowInputFlags=0x" + Integer.toHexString(this.mShowInputFlags));
        p.println("  mCandidatesVisibility=" + this.mCandidatesVisibility + " mFullscreenApplied=" + this.mFullscreenApplied + " mIsFullscreen=" + this.mIsFullscreen + " mExtractViewHidden=" + this.mExtractViewHidden);
        if (this.mExtractedText != null) {
            p.println("  mExtractedText:");
            p.println("    text=" + this.mExtractedText.text.length() + " chars startOffset=" + this.mExtractedText.startOffset);
            p.println("    selectionStart=" + this.mExtractedText.selectionStart + " selectionEnd=" + this.mExtractedText.selectionEnd + " flags=0x" + Integer.toHexString(this.mExtractedText.flags));
        } else {
            p.println("  mExtractedText: null");
        }
        p.println("  mExtractedToken=" + this.mExtractedToken);
        p.println("  mIsInputViewShown=" + this.mIsInputViewShown + " mStatusIcon=" + this.mStatusIcon);
        p.println("  Last computed insets:");
        p.println("    contentTopInsets=" + this.mTmpInsets.contentTopInsets + " visibleTopInsets=" + this.mTmpInsets.visibleTopInsets + " touchableInsets=" + this.mTmpInsets.touchableInsets + " touchableRegion=" + this.mTmpInsets.touchableRegion);
        p.println("  mSettingsObserver=" + this.mSettingsObserver);
        p.println("  mNavigationBarController=" + this.mNavigationBarController.toDebugString());
    }

    /* renamed from: android.inputmethodservice.InputMethodService$2 */
    class AnonymousClass2 implements ImeTracing.ServiceDumper {
        AnonymousClass2() {
        }

        @Override // com.android.internal.inputmethod.ImeTracing.ServiceDumper
        public void dumpToProto(ProtoOutputStream proto, byte[] icProto) {
            long token = proto.start(1146756268035L);
            InputMethodService.this.mWindow.dumpDebug(proto, 1146756268033L);
            proto.write(1133871366146L, InputMethodService.this.mViewsCreated);
            proto.write(1133871366147L, InputMethodService.this.mDecorViewVisible);
            proto.write(1133871366148L, InputMethodService.this.mDecorViewWasVisible);
            proto.write(1133871366149L, InputMethodService.this.mWindowVisible);
            proto.write(1133871366150L, InputMethodService.this.mInShowWindow);
            proto.write(1138166333447L, InputMethodService.this.getResources().getConfiguration().toString());
            proto.write(1138166333448L, Objects.toString(InputMethodService.this.mToken));
            proto.write(1138166333449L, Objects.toString(InputMethodService.this.mInputBinding));
            proto.write(1133871366154L, InputMethodService.this.mInputStarted);
            proto.write(1133871366155L, InputMethodService.this.mInputViewStarted);
            proto.write(1133871366156L, InputMethodService.this.mCandidatesViewStarted);
            if (InputMethodService.this.mInputEditorInfo != null) {
                InputMethodService.this.mInputEditorInfo.dumpDebug(proto, 1146756268045L);
            }
            proto.write(1133871366158L, InputMethodService.this.mShowInputRequested);
            proto.write(1133871366159L, InputMethodService.this.mLastShowInputRequested);
            proto.write(1120986464274L, InputMethodService.this.mShowInputFlags);
            proto.write(1120986464275L, InputMethodService.this.mCandidatesVisibility);
            proto.write(1133871366164L, InputMethodService.this.mFullscreenApplied);
            proto.write(1133871366165L, InputMethodService.this.mIsFullscreen);
            proto.write(1133871366166L, InputMethodService.this.mExtractViewHidden);
            proto.write(1120986464279L, InputMethodService.this.mExtractedToken);
            proto.write(1133871366168L, InputMethodService.this.mIsInputViewShown);
            proto.write(1120986464281L, InputMethodService.this.mStatusIcon);
            InputMethodService.this.mTmpInsets.dumpDebug(proto, 1146756268058L);
            proto.write(1138166333467L, Objects.toString(InputMethodService.this.mSettingsObserver));
            if (icProto != null) {
                proto.write(1146756268060L, icProto);
            }
            proto.end(token);
        }
    }

    public void compatHandleBack() {
        if (!this.mDecorViewVisible) {
            Log.e(TAG, "Back callback invoked on a hidden IME. Removing the callback...");
            unregisterDefaultOnBackInvokedCallback();
            return;
        }
        KeyEvent downEvent = createBackKeyEvent(0, false);
        onKeyDown(4, downEvent);
        boolean hasStartedTracking = (downEvent.getFlags() & 1073741824) != 0;
        KeyEvent upEvent = createBackKeyEvent(1, hasStartedTracking);
        onKeyUp(4, upEvent);
    }

    private boolean methodIsOverridden(String methodName, Class<?>... parameterTypes) {
        try {
            return getClass().getMethod(methodName, parameterTypes).getDeclaringClass() != InputMethodService.class;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Method must exist.", e);
        }
    }

    private void hideCursorControllerIfNeed() {
        InputConnection ic;
        Configuration config = getResources().getConfiguration();
        if (this.mInputView != null && this.mRootView != null && !this.mWindowVisible && config.orientation == 2 && (ic = getCurrentInputConnection()) != null && (ic instanceof RemoteInputConnection)) {
            Rect inputViewRectOnScreen = new Rect();
            int[] inputViewPositionOnScreen = new int[2];
            this.mInputView.getGlobalVisibleRect(inputViewRectOnScreen);
            this.mRootView.getLocationOnScreen(inputViewPositionOnScreen);
            inputViewRectOnScreen.offset(inputViewPositionOnScreen[0], inputViewPositionOnScreen[1]);
            ((RemoteInputConnection) ic).hideCursorController(inputViewRectOnScreen);
        }
    }
}
