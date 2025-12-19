package android.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StrictMode;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.StateSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.HapticScrollFeedbackProvider;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View$InspectionCompanion$$ExternalSyntheticLambda0;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.ViewHierarchyEncoder;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureManager;
import android.view.contentcapture.ContentCaptureSession;
import android.view.flags.Flags;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.SurroundingText;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.AdapterView;
import android.widget.DifferentialMotionFlingHelper;
import android.widget.Filter;
import android.widget.RemoteViews;
import android.widget.RemoteViewsAdapter;
import com.android.internal.R;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import vivo.util.VivoThemeUtil;

/* loaded from: classes4.dex */
public abstract class AbsListView extends AdapterView<ListAdapter> implements TextWatcher, ViewTreeObserver.OnGlobalLayoutListener, Filter.FilterListener, ViewTreeObserver.OnTouchModeChangeListener, RemoteViewsAdapter.RemoteAdapterConnectionCallback {
    private static final int CHECK_POSITION_SEARCH_DISTANCE = 20;
    public static final int CHOICE_MODE_MULTIPLE = 2;
    public static final int CHOICE_MODE_MULTIPLE_MODAL = 3;
    public static final int CHOICE_MODE_NONE = 0;
    public static final int CHOICE_MODE_SINGLE = 1;
    private static final float COEFF_FIXFACTOR_DEFAULT = 1.2f;
    private static final float COEFF_FIX_DEFAULT = 1.0f;
    private static final float COEFF_POW_DEFAULT = 1.0f;
    private static final float COEFF_ZOOM_DEFAULT = 2.5f;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static int HOLD_THRESHOLD = 0;
    private static final int INVALID_POINTER = -1;
    static final int LAYOUT_FORCE_BOTTOM = 3;
    static final int LAYOUT_FORCE_TOP = 1;
    static final int LAYOUT_MOVE_SELECTION = 6;
    static final int LAYOUT_NORMAL = 0;
    static final int LAYOUT_SET_SELECTION = 2;
    static final int LAYOUT_SPECIFIC = 4;
    static final int LAYOUT_SYNC = 5;
    private static final String MINSCREEN_ACTION = "android.action.multifloatingtask.showsmallwindow";
    private static final int MIN_PRESS_DURATION = 0;
    static final int OVERSCROLL_LIMIT_DIVISOR = 3;
    private static final boolean PROFILE_FLINGING = false;
    private static final boolean PROFILE_SCROLLING = false;
    private static final String TAG = "AbsListView";
    private static final float TEST_COEFF_FIX = -1.0f;
    private static final float TEST_COEFF_FIXFACTOR = -1.0f;
    private static final float TEST_COEFF_POW = -1.0f;
    private static final float TEST_COEFF_ZOOM = -1.0f;
    static final int TOUCH_MODE_DONE_WAITING = 2;
    static final int TOUCH_MODE_DOWN = 0;
    static final int TOUCH_MODE_FLING = 4;
    private static final int TOUCH_MODE_OFF = 1;
    private static final int TOUCH_MODE_ON = 0;
    static final int TOUCH_MODE_OVERFLING = 6;
    static final int TOUCH_MODE_OVERSCROLL = 5;
    static final int TOUCH_MODE_REST = -1;
    static final int TOUCH_MODE_SCROLL = 3;
    static final int TOUCH_MODE_TAP = 1;
    private static final int TOUCH_MODE_UNKNOWN = -1;
    public static final int TRANSCRIPT_MODE_ALWAYS_SCROLL = 2;
    public static final int TRANSCRIPT_MODE_DISABLED = 0;
    public static final int TRANSCRIPT_MODE_NORMAL = 1;
    private static final boolean sScreenSizeSatisfied;
    private int FLING_OPT_CUR_VELOCITY;
    private int FLING_OPT_INIT_VELOCITY;
    private int FLING_OPT_VERSION;
    private String HOLDED_TEXT;
    private String HOLDING_TEXT;
    private final int SCROLL_DISTANCE_THRESHOLD;
    private int SCROLL_DURATION;
    private boolean isFosAndVos2;
    private boolean isOs2_0;
    private boolean isOverTierOS2;
    private boolean isSetSpringOverScrollMode;
    private boolean isTierOS;
    private boolean isVivoRomStyle;
    private ListItemAccessibilityDelegate mAccessibilityDelegate;
    private int mActivePointerId;
    ListAdapter mAdapter;
    boolean mAdapterHasStableIds;
    private boolean mAnimationStateChanged;
    private int mCacheColorHint;
    boolean mCachingActive;
    boolean mCachingStarted;
    SparseBooleanArray mCheckStates;
    LongSparseArray<Integer> mCheckedIdStates;
    int mCheckedItemCount;
    private View mChildView;
    ActionMode mChoiceActionMode;
    int mChoiceMode;
    private Runnable mClearScrollingCache;
    private float mCoeffFix;
    private float mCoeffFixfactor;
    private float mCoeffPow;
    private float mCoeffZoom;
    private ColorDrawable mColorDrawale;
    private ContextMenu.ContextMenuInfo mContextMenuInfo;
    AdapterDataSetObserver mDataSetObserver;
    private InputConnection mDefInputConnection;
    private boolean mDeferNotifyDataSetChanged;
    private float mDensityScale;
    private DifferentialMotionFlingHelper mDifferentialMotionFlingHelper;
    private int mDirection;
    boolean mDrawSelectorOnTop;
    public EdgeEffect mEdgeGlowBottom;
    public EdgeEffect mEdgeGlowTop;
    private boolean mEnableEdgeEffect;
    private boolean mEnableSpringEffect;
    private boolean mEnableSpringEffectBack;
    private final Runnable mEndFlingRunnable;
    private FastScroller mFastScroll;
    boolean mFastScrollAlwaysVisible;
    boolean mFastScrollEnabled;
    private int mFastScrollStyle;
    private boolean mFiltered;
    private int mFirstPositionDistanceGuess;
    private boolean mFlingProfilingStarted;
    private FlingRunnable mFlingRunnable;
    private StrictMode.Span mFlingStrictSpan;
    private boolean mForceTranscriptScroll;
    private FrameworkAdapterFactory mFrameworkAdapterFactory;
    private boolean mGlobalLayoutListenerAddedFilter;
    private HapticScrollFeedbackProvider mHapticScrollFeedbackProvider;
    private boolean mHasPerformedLongPress;
    private int mHighlightColorEnd;
    private int mHighlightColorStart;
    private long mHighlightDelay;
    private long mHighlightInDuration;
    private long mHighlightOutDuration;
    private Paint mHoldPaint;
    private String mHoldedString;
    private boolean mHoldingMode;
    private boolean mHoldingModeClientSetEnabled;
    private boolean mHoldingModeEnabled;
    private String mHoldingString;
    private boolean mIsChildViewEnabled;
    private boolean mIsDetaching;
    public boolean mIsFixScrollTopBackIssue;
    final boolean[] mIsScrap;
    private boolean mIsSystemApp;
    private final SparseArray<VivoListViewItemRecord> mItemRecords;
    private float mLastDownRawX;
    private float mLastDownRawY;
    private int mLastHandledItemCount;
    private int mLastPositionDistanceGuess;
    private int mLastScrollState;
    private int mLastTouchMode;
    int mLastY;
    int mLayoutMode;
    Rect mListPadding;
    private int mMaximumVelocity;
    BroadcastReceiver mMinScreenReceiver;
    private int mMinimumVelocity;
    int mMotionCorrection;
    int mMotionPosition;
    int mMotionViewNewTop;
    int mMotionViewOriginalTop;
    int mMotionX;
    int mMotionY;
    MultiChoiceModeWrapper mMultiChoiceModeCallback;
    private int mNestedYOffset;
    private OnCeilingScrollListener mOnCeilingScrollListener;
    private OnScrollListener mOnScrollListener;
    private int mOriginalOverscrollDistance;
    int mOverflingDistance;
    int mOverscrollDistance;
    int mOverscrollMax;
    private final Thread mOwnerThread;
    private CheckForKeyLongPress mPendingCheckForKeyLongPress;
    private CheckForLongPress mPendingCheckForLongPress;
    private CheckForTap mPendingCheckForTap;
    private SavedState mPendingSync;
    private PerformClick mPerformClick;
    PopupWindow mPopup;
    private boolean mPopupHidden;
    Runnable mPositionScrollAfterLayout;
    AbsPositionScroller mPositionScroller;
    private Drawable mPreHightlightBackground;
    private InputConnectionWrapper mPublicInputConnection;
    private boolean mReceiverRegistered;
    final RecycleBin mRecycler;
    private RemoteViewsAdapter mRemoteAdapter;
    private boolean mReportChildrenToContentCaptureOnNextUpdate;
    int mResurrectToPosition;
    private final int[] mScrollConsumed;
    View mScrollDown;
    private final int[] mScrollOffset;
    private boolean mScrollProfilingStarted;
    private int mScrollSnap;
    private float mScrollSpeed;
    private StrictMode.Span mScrollStrictSpan;
    private boolean mScrollTopBack;
    View mScrollUp;
    boolean mScrollingCacheEnabled;
    private int mScrollingClickPostion;
    private PerformClick mScrollingPerformClick;
    int mSelectedTop;
    int mSelectionBottomPadding;
    int mSelectionLeftPadding;
    int mSelectionRightPadding;
    int mSelectionTopPadding;
    Drawable mSelector;
    int mSelectorPosition;
    Rect mSelectorRect;
    private int[] mSelectorState;
    private int mSideMargin;
    private boolean mSmoothScrollbarEnabled;
    private final Runnable mSpringBackRunnable;
    private boolean mSpringEffectRely;
    boolean mStackFromBottom;
    EditText mTextFilter;
    private boolean mTextFilterEnabled;
    private final float[] mTmpPoint;
    private Rect mTouchFrame;
    int mTouchMode;
    private Runnable mTouchModeReset;
    private int mTouchSlop;
    private int mTranscriptMode;
    private float mVelocityScale;
    private VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;
    private IVivoAbsListView mVivoAbsListView;
    private boolean mVivoScrollOpt;
    int mWidthMeasureSpec;
    private AbsBoostFwkAdapter mboostfwkAdapter;
    private int pressDuration;
    private static boolean sContentCaptureReportingEnabledByDeviceConfig = false;
    private static DeviceConfig.OnPropertiesChangedListener sDeviceConfigChangeListener = null;
    static final Interpolator sLinearInterpolator = new LinearInterpolator();
    private static int HOLD_TOLERANCE = 10;
    private static int HOLD_MIN_HEIGHT = 800;
    private static int HOLD_MAX_POSITION_Y = 800;
    private static int END_HOLDMODE_TIMEOUT = 1000;
    private static final String sRomVersion = SystemProperties.get("ro.vivo.rom.version");

    public interface MultiChoiceModeListener extends ActionMode.Callback {
        void onItemCheckedStateChanged(ActionMode actionMode, int i, long j, boolean z);
    }

    public interface OnCeilingScrollListener {
        void onCeillingScroll(AbsListView absListView, int i, int i2, int i3);
    }

    public interface OnScrollListener {
        public static final int SCROLL_STATE_FLING = 2;
        public static final int SCROLL_STATE_IDLE = 0;
        public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

        void onScroll(AbsListView absListView, int i, int i2, int i3);

        void onScrollStateChanged(AbsListView absListView, int i);
    }

    public interface RecyclerListener {
        void onMovedToScrapHeap(View view);
    }

    public interface SelectionBoundsAdjuster {
        void adjustListItemSelectionBounds(Rect rect);
    }

    abstract void fillGap(boolean z);

    abstract int findMotionRow(int i);

    abstract void setSelectionInt(int i);

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<AbsListView> {
        private int mCacheColorHintId;
        private int mChoiceModeId;
        private int mDrawSelectorOnTopId;
        private int mFastScrollEnabledId;
        private int mListSelectorId;
        private boolean mPropertiesMapped = false;
        private int mScrollingCacheId;
        private int mSmoothScrollbarId;
        private int mStackFromBottomId;
        private int mTextFilterEnabledId;
        private int mTranscriptModeId;

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper propertyMapper) {
            this.mCacheColorHintId = propertyMapper.mapColor("cacheColorHint", 16843009);
            SparseArray<String> choiceModeEnumMapping = new SparseArray<>();
            choiceModeEnumMapping.put(0, "none");
            choiceModeEnumMapping.put(1, "singleChoice");
            choiceModeEnumMapping.put(2, "multipleChoice");
            choiceModeEnumMapping.put(3, "multipleChoiceModal");
            Objects.requireNonNull(choiceModeEnumMapping);
            this.mChoiceModeId = propertyMapper.mapIntEnum("choiceMode", 16843051, new View$InspectionCompanion$$ExternalSyntheticLambda0(choiceModeEnumMapping));
            this.mDrawSelectorOnTopId = propertyMapper.mapBoolean("drawSelectorOnTop", 16843004);
            this.mFastScrollEnabledId = propertyMapper.mapBoolean("fastScrollEnabled", 16843302);
            this.mListSelectorId = propertyMapper.mapObject("listSelector", 16843003);
            this.mScrollingCacheId = propertyMapper.mapBoolean("scrollingCache", 16843006);
            this.mSmoothScrollbarId = propertyMapper.mapBoolean("smoothScrollbar", 16843313);
            this.mStackFromBottomId = propertyMapper.mapBoolean("stackFromBottom", 16843005);
            this.mTextFilterEnabledId = propertyMapper.mapBoolean("textFilterEnabled", 16843007);
            SparseArray<String> transcriptModeEnumMapping = new SparseArray<>();
            transcriptModeEnumMapping.put(0, "disabled");
            transcriptModeEnumMapping.put(1, "normal");
            transcriptModeEnumMapping.put(2, "alwaysScroll");
            Objects.requireNonNull(transcriptModeEnumMapping);
            this.mTranscriptModeId = propertyMapper.mapIntEnum("transcriptMode", 16843008, new View$InspectionCompanion$$ExternalSyntheticLambda0(transcriptModeEnumMapping));
            this.mPropertiesMapped = true;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void readProperties(AbsListView node, PropertyReader propertyReader) {
            if (!this.mPropertiesMapped) {
                throw new InspectionCompanion.UninitializedPropertyMapException();
            }
            propertyReader.readColor(this.mCacheColorHintId, node.getCacheColorHint());
            propertyReader.readIntEnum(this.mChoiceModeId, node.getChoiceMode());
            propertyReader.readBoolean(this.mDrawSelectorOnTopId, node.isDrawSelectorOnTop());
            propertyReader.readBoolean(this.mFastScrollEnabledId, node.isFastScrollEnabled());
            propertyReader.readObject(this.mListSelectorId, node.getSelector());
            propertyReader.readBoolean(this.mScrollingCacheId, node.isScrollingCacheEnabled());
            propertyReader.readBoolean(this.mSmoothScrollbarId, node.isSmoothScrollbarEnabled());
            propertyReader.readBoolean(this.mStackFromBottomId, node.isStackFromBottom());
            propertyReader.readBoolean(this.mTextFilterEnabledId, node.isTextFilterEnabled());
            propertyReader.readIntEnum(this.mTranscriptModeId, node.getTranscriptMode());
        }
    }

    static {
        sScreenSizeSatisfied = SystemProperties.getInt("persist.vivo.phone.screen_size", 0) >= 50;
    }

    private static class DeviceConfigChangeListener implements DeviceConfig.OnPropertiesChangedListener {
        /* synthetic */ DeviceConfigChangeListener(DeviceConfigChangeListenerIA deviceConfigChangeListenerIA) {
            this();
        }

        private DeviceConfigChangeListener() {
        }

        public void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (!Context.CONTENT_CAPTURE_MANAGER_SERVICE.equals(properties.getNamespace())) {
                return;
            }
            for (String key : properties.getKeyset()) {
                if (ContentCaptureManager.DEVICE_CONFIG_PROPERTY_REPORT_LIST_VIEW_CHILDREN.equals(key)) {
                    AbsListView.sContentCaptureReportingEnabledByDeviceConfig = properties.getBoolean(key, false);
                }
            }
        }
    }

    private static void setupDeviceConfigProperties() {
        if (sDeviceConfigChangeListener == null) {
            sContentCaptureReportingEnabledByDeviceConfig = DeviceConfig.getBoolean(Context.CONTENT_CAPTURE_MANAGER_SERVICE, ContentCaptureManager.DEVICE_CONFIG_PROPERTY_REPORT_LIST_VIEW_CHILDREN, false);
            sDeviceConfigChangeListener = new DeviceConfigChangeListener();
            DeviceConfig.addOnPropertiesChangedListener(Context.CONTENT_CAPTURE_MANAGER_SERVICE, ActivityThread.currentApplication().getMainExecutor(), sDeviceConfigChangeListener);
        }
    }

    public AbsListView(Context context) {
        boolean z;
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory;
        super(context);
        this.mVivoAbsListView = null;
        this.mItemRecords = new SparseArray<>();
        this.mChoiceMode = 0;
        this.mLayoutMode = 0;
        this.mDeferNotifyDataSetChanged = false;
        this.mDrawSelectorOnTop = false;
        this.mSelectorPosition = -1;
        this.mSelectorRect = new Rect();
        this.mRecycler = new RecycleBin();
        this.mSelectionLeftPadding = 0;
        this.mSelectionTopPadding = 0;
        this.mSelectionRightPadding = 0;
        this.mSelectionBottomPadding = 0;
        this.mListPadding = new Rect();
        this.mWidthMeasureSpec = 0;
        this.mTouchMode = -1;
        this.mSelectedTop = 0;
        this.mSmoothScrollbarEnabled = true;
        this.mResurrectToPosition = -1;
        this.mContextMenuInfo = null;
        this.mLastTouchMode = -1;
        this.mScrollProfilingStarted = false;
        this.mFlingProfilingStarted = false;
        this.FLING_OPT_INIT_VELOCITY = SystemProperties.getInt("persist.sys.fling_initvelocity", 3000);
        this.FLING_OPT_CUR_VELOCITY = SystemProperties.getInt("persist.sys.fling_curvelocity", 2000);
        this.FLING_OPT_VERSION = SystemProperties.getInt("persist.sys.fling_optversion", 2340);
        this.mVivoScrollOpt = false;
        this.mScrollStrictSpan = null;
        this.mFlingStrictSpan = null;
        this.mLastScrollState = 0;
        this.mReportChildrenToContentCaptureOnNextUpdate = true;
        this.mVelocityScale = 1.0f;
        this.mIsScrap = new boolean[1];
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mTmpPoint = new float[2];
        this.mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        this.mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        this.mNestedYOffset = 0;
        this.mActivePointerId = -1;
        this.mDirection = 0;
        this.mHoldingString = null;
        this.mHoldedString = null;
        this.mSideMargin = 0;
        this.isTierOS = IVigourTierConfig.VIGOUR_OVER_SEAS_OS;
        this.isVivoRomStyle = true;
        this.isOverTierOS2 = IVigourTierConfig.VIGOUR_OVER_SEAS_VOS2;
        if (this.isTierOS && !this.isOverTierOS2) {
            z = false;
        } else {
            z = true;
        }
        this.isFosAndVos2 = z;
        this.isSetSpringOverScrollMode = false;
        this.SCROLL_DISTANCE_THRESHOLD = 15000;
        this.mEnableSpringEffect = false;
        this.mEnableEdgeEffect = true;
        this.mCoeffZoom = 2.5f;
        this.mCoeffPow = 1.0f;
        this.mCoeffFix = 1.0f;
        this.mCoeffFixfactor = 1.2f;
        this.mHoldingMode = false;
        this.mHoldingModeEnabled = true;
        this.mHoldingModeClientSetEnabled = true;
        this.mReceiverRegistered = false;
        this.mIsSystemApp = false;
        this.mEndFlingRunnable = new Runnable() { // from class: android.widget.AbsListView.5
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AbsListView.this.mFlingRunnable != null) {
                    AbsListView.this.mFlingRunnable.endFling();
                }
                if (AbsListView.this.mScrollY != 0) {
                    AbsListView.this.mHoldingMode = false;
                    AbsListView.this.mScrollY = 0;
                    AbsListView.this.invalidateParentCaches();
                    AbsListView.this.finishGlows();
                    AbsListView.this.lambda$onDrawScrollBars$5();
                    AbsListView.this.mTouchMode = -1;
                    AbsListView.this.reportScrollStateChange(-1);
                }
            }
        };
        this.mSpringBackRunnable = new Runnable() { // from class: android.widget.AbsListView.6
            AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbsListView.this.mHoldingMode = false;
                if (AbsListView.this.mFlingRunnable != null) {
                    AbsListView.this.removeCallbacks(AbsListView.this.mFlingRunnable);
                    AbsListView.this.mFlingRunnable.endFling();
                }
                if (AbsListView.this.mPositionScroller != null) {
                    AbsListView.this.mPositionScroller.stop();
                }
                AbsListView.this.mTouchMode = 5;
                AbsListView.this.reportScrollStateChange(2);
                if (AbsListView.this.mFlingRunnable == null) {
                    AbsListView.this.mFlingRunnable = AbsListView.this.new FlingRunnable();
                }
                AbsListView.this.mFlingRunnable.startSpringback();
            }
        };
        this.mMinScreenReceiver = new BroadcastReceiver() { // from class: android.widget.AbsListView.7
            AnonymousClass7() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (AbsListView.MINSCREEN_ACTION.equals(intent.getAction()) && AbsListView.this.mHoldingMode) {
                    AbsListView.this.post(AbsListView.this.mSpringBackRunnable);
                }
            }
        };
        this.mScrollTopBack = false;
        this.mEnableSpringEffectBack = false;
        this.mScrollSnap = 0;
        this.SCROLL_DURATION = 1000;
        this.mHighlightDelay = 600L;
        this.mHighlightInDuration = 350L;
        this.mHighlightOutDuration = 400L;
        this.mPreHightlightBackground = null;
        this.mHighlightColorStart = 0;
        this.mHighlightColorEnd = 0;
        this.mColorDrawale = null;
        this.mChildView = null;
        this.pressDuration = -1;
        this.isOs2_0 = true;
        this.mSpringEffectRely = false;
        this.mIsFixScrollTopBackIssue = true;
        setupDeviceConfigProperties();
        this.mEdgeGlowBottom = new EdgeEffect(context);
        this.mEdgeGlowTop = new EdgeEffect(context);
        initAbsListView();
        this.mOwnerThread = Thread.currentThread();
        setVerticalScrollBarEnabled(true);
        TypedArray a = context.obtainStyledAttributes(R.styleable.View);
        initializeScrollbarsInternal(a);
        a.recycle();
        if (this.mVivoAbsListView == null && (vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl()) != null) {
            this.mVivoAbsListView = vivoSystemFrameworkFactory.createVivoAbsListView();
            this.mVivoAbsListView.initRecordItem(this.mItemRecords);
        }
    }

    public AbsListView(Context context, AttributeSet attrs) {
        this(context, attrs, 16842858);
    }

    public AbsListView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public AbsListView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        boolean z;
        boolean isOverScroller;
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mVivoAbsListView = null;
        this.mItemRecords = new SparseArray<>();
        this.mChoiceMode = 0;
        this.mLayoutMode = 0;
        this.mDeferNotifyDataSetChanged = false;
        this.mDrawSelectorOnTop = false;
        this.mSelectorPosition = -1;
        this.mSelectorRect = new Rect();
        this.mRecycler = new RecycleBin();
        this.mSelectionLeftPadding = 0;
        this.mSelectionTopPadding = 0;
        this.mSelectionRightPadding = 0;
        this.mSelectionBottomPadding = 0;
        this.mListPadding = new Rect();
        this.mWidthMeasureSpec = 0;
        this.mTouchMode = -1;
        this.mSelectedTop = 0;
        this.mSmoothScrollbarEnabled = true;
        this.mResurrectToPosition = -1;
        this.mContextMenuInfo = null;
        this.mLastTouchMode = -1;
        this.mScrollProfilingStarted = false;
        this.mFlingProfilingStarted = false;
        this.FLING_OPT_INIT_VELOCITY = SystemProperties.getInt("persist.sys.fling_initvelocity", 3000);
        this.FLING_OPT_CUR_VELOCITY = SystemProperties.getInt("persist.sys.fling_curvelocity", 2000);
        this.FLING_OPT_VERSION = SystemProperties.getInt("persist.sys.fling_optversion", 2340);
        this.mVivoScrollOpt = false;
        this.mScrollStrictSpan = null;
        this.mFlingStrictSpan = null;
        this.mLastScrollState = 0;
        this.mReportChildrenToContentCaptureOnNextUpdate = true;
        this.mVelocityScale = 1.0f;
        this.mIsScrap = new boolean[1];
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mTmpPoint = new float[2];
        this.mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        this.mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        this.mNestedYOffset = 0;
        this.mActivePointerId = -1;
        this.mDirection = 0;
        this.mHoldingString = null;
        this.mHoldedString = null;
        this.mSideMargin = 0;
        this.isTierOS = IVigourTierConfig.VIGOUR_OVER_SEAS_OS;
        this.isVivoRomStyle = true;
        this.isOverTierOS2 = IVigourTierConfig.VIGOUR_OVER_SEAS_VOS2;
        if (this.isTierOS && !this.isOverTierOS2) {
            z = false;
        } else {
            z = true;
        }
        this.isFosAndVos2 = z;
        this.isSetSpringOverScrollMode = false;
        this.SCROLL_DISTANCE_THRESHOLD = 15000;
        this.mEnableSpringEffect = false;
        this.mEnableEdgeEffect = true;
        this.mCoeffZoom = 2.5f;
        this.mCoeffPow = 1.0f;
        this.mCoeffFix = 1.0f;
        this.mCoeffFixfactor = 1.2f;
        this.mHoldingMode = false;
        this.mHoldingModeEnabled = true;
        this.mHoldingModeClientSetEnabled = true;
        this.mReceiverRegistered = false;
        this.mIsSystemApp = false;
        this.mEndFlingRunnable = new Runnable() { // from class: android.widget.AbsListView.5
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AbsListView.this.mFlingRunnable != null) {
                    AbsListView.this.mFlingRunnable.endFling();
                }
                if (AbsListView.this.mScrollY != 0) {
                    AbsListView.this.mHoldingMode = false;
                    AbsListView.this.mScrollY = 0;
                    AbsListView.this.invalidateParentCaches();
                    AbsListView.this.finishGlows();
                    AbsListView.this.lambda$onDrawScrollBars$5();
                    AbsListView.this.mTouchMode = -1;
                    AbsListView.this.reportScrollStateChange(-1);
                }
            }
        };
        this.mSpringBackRunnable = new Runnable() { // from class: android.widget.AbsListView.6
            AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbsListView.this.mHoldingMode = false;
                if (AbsListView.this.mFlingRunnable != null) {
                    AbsListView.this.removeCallbacks(AbsListView.this.mFlingRunnable);
                    AbsListView.this.mFlingRunnable.endFling();
                }
                if (AbsListView.this.mPositionScroller != null) {
                    AbsListView.this.mPositionScroller.stop();
                }
                AbsListView.this.mTouchMode = 5;
                AbsListView.this.reportScrollStateChange(2);
                if (AbsListView.this.mFlingRunnable == null) {
                    AbsListView.this.mFlingRunnable = AbsListView.this.new FlingRunnable();
                }
                AbsListView.this.mFlingRunnable.startSpringback();
            }
        };
        this.mMinScreenReceiver = new BroadcastReceiver() { // from class: android.widget.AbsListView.7
            AnonymousClass7() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (AbsListView.MINSCREEN_ACTION.equals(intent.getAction()) && AbsListView.this.mHoldingMode) {
                    AbsListView.this.post(AbsListView.this.mSpringBackRunnable);
                }
            }
        };
        this.mScrollTopBack = false;
        this.mEnableSpringEffectBack = false;
        this.mScrollSnap = 0;
        this.SCROLL_DURATION = 1000;
        this.mHighlightDelay = 600L;
        this.mHighlightInDuration = 350L;
        this.mHighlightOutDuration = 400L;
        this.mPreHightlightBackground = null;
        this.mHighlightColorStart = 0;
        this.mHighlightColorEnd = 0;
        this.mColorDrawale = null;
        this.mChildView = null;
        this.pressDuration = -1;
        this.isOs2_0 = true;
        this.mSpringEffectRely = false;
        this.mIsFixScrollTopBackIssue = true;
        setupDeviceConfigProperties();
        this.mEdgeGlowBottom = new EdgeEffect(context, attrs);
        this.mEdgeGlowTop = new EdgeEffect(context, attrs);
        initAbsListView();
        this.mOwnerThread = Thread.currentThread();
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.AbsListView, defStyleAttr, defStyleRes);
        saveAttributeDataForStyleable(context, R.styleable.AbsListView, attrs, a, defStyleAttr, defStyleRes);
        Drawable selector = a.getDrawable(0);
        if (selector != null) {
            setSelector(selector);
        }
        if ("com.tencent.mm".equals(ActivityThread.currentPackageName())) {
            this.pressDuration = 0;
        }
        this.mDrawSelectorOnTop = a.getBoolean(1, false);
        setStackFromBottom(a.getBoolean(2, false));
        setScrollingCacheEnabled(a.getBoolean(3, true));
        setTextFilterEnabled(a.getBoolean(4, false));
        setTranscriptMode(a.getInt(5, 0));
        setCacheColorHint(a.getColor(6, 0));
        setSmoothScrollbarEnabled(a.getBoolean(9, true));
        setChoiceMode(a.getInt(7, 0));
        setFastScrollEnabled(a.getBoolean(8, false));
        setFastScrollStyle(a.getResourceId(11, 0));
        setFastScrollAlwaysVisible(a.getBoolean(10, false));
        a.recycle();
        HOLD_THRESHOLD = (int) (this.mDensityScale * 170.0f);
        int i = (int) (this.mDensityScale * 267.0f);
        HOLD_MAX_POSITION_Y = i;
        HOLD_MIN_HEIGHT = i;
        if (this.isFosAndVos2 && this.isVivoRomStyle) {
            initializeHoldText();
            this.mIsSystemApp = isSystemApp();
        }
        if (this.isFosAndVos2) {
            TypedArray vivoAttr = context.obtainStyledAttributes(attrs, vivo.R.styleable.AbsListView, defStyleAttr, defStyleRes);
            this.mHoldingModeClientSetEnabled = vivoAttr.getBoolean(0, this.mHoldingModeClientSetEnabled);
            boolean vivoSpringEffect = vivoAttr.getBoolean(1, false);
            vivoAttr.recycle();
            if (getOverScrollMode() == 2) {
                isOverScroller = false;
            } else {
                isOverScroller = true;
            }
            VLog.d("abslistview", "isOverScroller: " + isOverScroller + ", isVivoRomStyle: " + this.isVivoRomStyle + ", isVigourTheme: " + VivoThemeUtil.isVigourTheme(getContext()) + ", mIsSystemApp: " + this.mIsSystemApp + ", vivoSpringEffect: " + vivoSpringEffect + ", isFosAndVos2: " + this.isFosAndVos2);
            if ((this.isOverTierOS2 && this.mIsSystemApp && isOverScroller) || (this.isVivoRomStyle && (VivoThemeUtil.isVigourTheme(getContext()) || vivoSpringEffect))) {
                VLog.d("abslistview", "vivo style springeffect!!!");
                setSpringEffect(true);
                setEdgeEffect(false);
            }
        }
        if (this.mVivoAbsListView == null) {
            VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
            if (this.isFosAndVos2 && vivoSystemFrameworkFactory != null) {
                this.mVivoAbsListView = vivoSystemFrameworkFactory.createVivoAbsListView();
                this.mVivoAbsListView.initRecordItem(this.mItemRecords);
            }
        }
        this.mVivoScrollOpt = getVivoScrollOpt();
        if (context.getResources().getConfiguration().uiMode == 6) {
            setRevealOnFocusHint(false);
        }
    }

    private boolean getVivoScrollOpt() {
        try {
            String packageName = getContext().getPackageName();
            boolean state = packageName.contains("com.tencent.mm");
            if (state) {
                int currentVersionCode = getContext().getPackageManager().getPackageInfo(packageName, 0).versionCode;
                if (currentVersionCode < this.FLING_OPT_VERSION) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private void initializeHoldText() {
        this.mHoldPaint = new Paint(1);
        this.mHoldPaint.setTextSize(getResources().getDimension(51118092));
        this.mSideMargin = getResources().getDimensionPixelOffset(51118091);
        this.mHoldingString = getResources().getString(51250244);
        this.mHoldedString = getResources().getString(51250243);
    }

    private void initAbsListView() {
        setClickable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setAlwaysDrawnWithCacheEnabled(false);
        setScrollingCacheEnabled(true);
        ViewConfiguration configuration = ViewConfiguration.get(this.mContext);
        this.mTouchSlop = configuration.getScaledTouchSlop();
        this.mVerticalScrollFactor = configuration.getScaledVerticalScrollFactor();
        this.mMinimumVelocity = configuration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = configuration.getScaledMaximumFlingVelocity();
        this.mOverscrollDistance = configuration.getScaledOverscrollDistance();
        this.mOverflingDistance = configuration.getScaledOverflingDistance();
        this.mDensityScale = getContext().getResources().getDisplayMetrics().density;
        VLog.d(TAG, "mCoeffZoom = " + this.mCoeffZoom + " , mCoeffPow=" + this.mCoeffPow + " , mCoeffFix=" + this.mCoeffFix + " , mCoeffFixfactor=" + this.mCoeffFixfactor);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        if (adapter != null) {
            this.mAdapterHasStableIds = this.mAdapter.hasStableIds();
            if (this.mChoiceMode != 0 && this.mAdapterHasStableIds && this.mCheckedIdStates == null) {
                this.mCheckedIdStates = new LongSparseArray<>();
            }
        }
        clearChoices();
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode && adapter == null) {
            post(this.mEndFlingRunnable);
        }
    }

    public int getCheckedItemCount() {
        return this.mCheckedItemCount;
    }

    public boolean isItemChecked(int position) {
        if (this.mChoiceMode != 0 && this.mCheckStates != null) {
            return this.mCheckStates.get(position);
        }
        return false;
    }

    public int getCheckedItemPosition() {
        if (this.mChoiceMode == 1 && this.mCheckStates != null && this.mCheckStates.size() == 1) {
            return this.mCheckStates.keyAt(0);
        }
        return -1;
    }

    public SparseBooleanArray getCheckedItemPositions() {
        if (this.mChoiceMode != 0) {
            return this.mCheckStates;
        }
        return null;
    }

    public long[] getCheckedItemIds() {
        if (this.mChoiceMode == 0 || this.mCheckedIdStates == null || this.mAdapter == null) {
            return new long[0];
        }
        LongSparseArray<Integer> idStates = this.mCheckedIdStates;
        int count = idStates.size();
        long[] ids = new long[count];
        for (int i = 0; i < count; i++) {
            ids[i] = idStates.keyAt(i);
        }
        return ids;
    }

    public void clearChoices() {
        if (this.mCheckStates != null) {
            this.mCheckStates.clear();
        }
        if (this.mCheckedIdStates != null) {
            this.mCheckedIdStates.clear();
        }
        this.mCheckedItemCount = 0;
    }

    public void setItemChecked(int position, boolean value) {
        boolean itemCheckChanged;
        if (this.mChoiceMode == 0) {
            return;
        }
        if (value && this.mChoiceMode == 3 && this.mChoiceActionMode == null) {
            if (this.mMultiChoiceModeCallback == null || !this.mMultiChoiceModeCallback.hasWrappedCallback()) {
                throw new IllegalStateException("AbsListView: attempted to start selection mode for CHOICE_MODE_MULTIPLE_MODAL but no choice mode callback was supplied. Call setMultiChoiceModeListener to set a callback.");
            }
            this.mChoiceActionMode = startActionMode(this.mMultiChoiceModeCallback);
        }
        if (this.mChoiceMode == 2 || this.mChoiceMode == 3) {
            boolean oldValue = this.mCheckStates.get(position);
            this.mCheckStates.put(position, value);
            if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                if (value) {
                    this.mCheckedIdStates.put(this.mAdapter.getItemId(position), Integer.valueOf(position));
                } else {
                    this.mCheckedIdStates.delete(this.mAdapter.getItemId(position));
                }
            }
            itemCheckChanged = oldValue != value;
            if (itemCheckChanged) {
                if (value) {
                    this.mCheckedItemCount++;
                } else {
                    this.mCheckedItemCount--;
                }
            }
            if (this.mChoiceActionMode != null) {
                long id = this.mAdapter.getItemId(position);
                this.mMultiChoiceModeCallback.onItemCheckedStateChanged(this.mChoiceActionMode, position, id, value);
            }
        } else {
            boolean updateIds = this.mCheckedIdStates != null && this.mAdapter.hasStableIds();
            itemCheckChanged = isItemChecked(position) != value;
            if (value || isItemChecked(position)) {
                this.mCheckStates.clear();
                if (updateIds) {
                    this.mCheckedIdStates.clear();
                }
            }
            if (value) {
                this.mCheckStates.put(position, true);
                if (updateIds) {
                    this.mCheckedIdStates.put(this.mAdapter.getItemId(position), Integer.valueOf(position));
                }
                this.mCheckedItemCount = 1;
            } else if (this.mCheckStates.size() == 0 || !this.mCheckStates.valueAt(0)) {
                this.mCheckedItemCount = 0;
            }
        }
        if (!this.mInLayout && !this.mBlockLayoutRequests && itemCheckChanged) {
            this.mDataChanged = true;
            rememberSyncState();
            requestLayout();
        }
    }

    @Override // android.widget.AdapterView
    public boolean performItemClick(View view, int position, long id) {
        boolean handled = false;
        boolean dispatchItemClick = true;
        if (this.mChoiceMode != 0) {
            boolean checkedStateChanged = false;
            if (this.mChoiceMode == 2 || (this.mChoiceMode == 3 && this.mChoiceActionMode != null)) {
                boolean checked = !this.mCheckStates.get(position, false);
                this.mCheckStates.put(position, checked);
                if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                    if (checked) {
                        this.mCheckedIdStates.put(this.mAdapter.getItemId(position), Integer.valueOf(position));
                    } else {
                        this.mCheckedIdStates.delete(this.mAdapter.getItemId(position));
                    }
                }
                if (checked) {
                    this.mCheckedItemCount++;
                } else {
                    this.mCheckedItemCount--;
                }
                if (this.mChoiceActionMode != null) {
                    this.mMultiChoiceModeCallback.onItemCheckedStateChanged(this.mChoiceActionMode, position, id, checked);
                    dispatchItemClick = false;
                }
                checkedStateChanged = true;
            } else if (this.mChoiceMode == 1) {
                if (!this.mCheckStates.get(position, false)) {
                    this.mCheckStates.clear();
                    this.mCheckStates.put(position, true);
                    if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                        this.mCheckedIdStates.clear();
                        this.mCheckedIdStates.put(this.mAdapter.getItemId(position), Integer.valueOf(position));
                    }
                    this.mCheckedItemCount = 1;
                } else if (this.mCheckStates.size() == 0 || !this.mCheckStates.valueAt(0)) {
                    this.mCheckedItemCount = 0;
                }
                checkedStateChanged = true;
            }
            if (checkedStateChanged) {
                updateOnScreenCheckedViews();
            }
            handled = true;
        }
        if (dispatchItemClick) {
            return handled | super.performItemClick(view, position, id);
        }
        return handled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateOnScreenCheckedViews() {
        int firstPos = this.mFirstPosition;
        int count = getChildCount();
        boolean useActivated = getContext().getApplicationInfo().targetSdkVersion >= 11;
        for (int i = 0; i < count; i++) {
            View childAt = getChildAt(i);
            int position = firstPos + i;
            if (childAt instanceof Checkable) {
                ((Checkable) childAt).setChecked(this.mCheckStates.get(position));
            } else if (useActivated) {
                childAt.setActivated(this.mCheckStates.get(position));
            }
        }
    }

    public int getChoiceMode() {
        return this.mChoiceMode;
    }

    public void setChoiceMode(int choiceMode) {
        this.mChoiceMode = choiceMode;
        if (this.mChoiceActionMode != null) {
            this.mChoiceActionMode.finish();
            this.mChoiceActionMode = null;
        }
        if (this.mChoiceMode != 0) {
            if (this.mCheckStates == null) {
                this.mCheckStates = new SparseBooleanArray(0);
            }
            if (this.mCheckedIdStates == null && this.mAdapter != null && this.mAdapter.hasStableIds()) {
                this.mCheckedIdStates = new LongSparseArray<>(0);
            }
            if (this.mChoiceMode == 3) {
                clearChoices();
                setLongClickable(true);
            }
        }
    }

    public void setMultiChoiceModeListener(MultiChoiceModeListener listener) {
        if (this.mMultiChoiceModeCallback == null) {
            this.mMultiChoiceModeCallback = new MultiChoiceModeWrapper();
        }
        this.mMultiChoiceModeCallback.setWrapped(listener);
    }

    public boolean contentFits() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return true;
        }
        if (childCount != this.mItemCount) {
            return false;
        }
        return getChildAt(0).getTop() >= this.mListPadding.top && getChildAt(childCount + (-1)).getBottom() <= getHeight() - this.mListPadding.bottom;
    }

    public void setFastScrollEnabled(boolean enabled) {
        if (this.mFastScrollEnabled != enabled) {
            this.mFastScrollEnabled = enabled;
            if (isOwnerThread()) {
                setFastScrollerEnabledUiThread(enabled);
            } else {
                post(new Runnable() { // from class: android.widget.AbsListView.1
                    final /* synthetic */ boolean val$enabled;

                    AnonymousClass1(boolean enabled2) {
                        z = enabled2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AbsListView.this.setFastScrollerEnabledUiThread(z);
                    }
                });
            }
        }
    }

    /* renamed from: android.widget.AbsListView$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean val$enabled;

        AnonymousClass1(boolean enabled2) {
            z = enabled2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.setFastScrollerEnabledUiThread(z);
        }
    }

    public void setFastScrollerEnabledUiThread(boolean enabled) {
        if (this.mFastScroll != null) {
            this.mFastScroll.setEnabled(enabled);
        } else if (enabled) {
            this.mFastScroll = new FastScroller(this, this.mFastScrollStyle);
            this.mFastScroll.setEnabled(true);
        }
        resolvePadding();
        if (this.mFastScroll != null) {
            this.mFastScroll.updateLayout();
        }
    }

    public void setFastScrollStyle(int styleResId) {
        if (this.mFastScroll == null) {
            this.mFastScrollStyle = styleResId;
        } else {
            this.mFastScroll.setStyle(styleResId);
        }
    }

    public void setFastScrollAlwaysVisible(boolean alwaysShow) {
        if (this.mFastScrollAlwaysVisible != alwaysShow) {
            if (alwaysShow && !this.mFastScrollEnabled) {
                setFastScrollEnabled(true);
            }
            this.mFastScrollAlwaysVisible = alwaysShow;
            if (isOwnerThread()) {
                setFastScrollerAlwaysVisibleUiThread(alwaysShow);
            } else {
                post(new Runnable() { // from class: android.widget.AbsListView.2
                    final /* synthetic */ boolean val$alwaysShow;

                    AnonymousClass2(boolean alwaysShow2) {
                        z = alwaysShow2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AbsListView.this.setFastScrollerAlwaysVisibleUiThread(z);
                    }
                });
            }
        }
    }

    /* renamed from: android.widget.AbsListView$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ boolean val$alwaysShow;

        AnonymousClass2(boolean alwaysShow2) {
            z = alwaysShow2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.setFastScrollerAlwaysVisibleUiThread(z);
        }
    }

    public void setFastScrollerAlwaysVisibleUiThread(boolean alwaysShow) {
        if (this.mFastScroll != null) {
            this.mFastScroll.setAlwaysShow(alwaysShow);
        }
    }

    private boolean isOwnerThread() {
        return this.mOwnerThread == Thread.currentThread();
    }

    public boolean isFastScrollAlwaysVisible() {
        return this.mFastScroll == null ? this.mFastScrollEnabled && this.mFastScrollAlwaysVisible : this.mFastScroll.isEnabled() && this.mFastScroll.isAlwaysShowEnabled();
    }

    @Override // android.view.View
    public int getVerticalScrollbarWidth() {
        if (this.mFastScroll != null && this.mFastScroll.isEnabled()) {
            return Math.max(super.getVerticalScrollbarWidth(), this.mFastScroll.getWidth());
        }
        return super.getVerticalScrollbarWidth();
    }

    @ViewDebug.ExportedProperty
    public boolean isFastScrollEnabled() {
        if (this.mFastScroll == null) {
            return this.mFastScrollEnabled;
        }
        return this.mFastScroll.isEnabled();
    }

    @Override // android.view.View
    public void setVerticalScrollbarPosition(int position) {
        super.setVerticalScrollbarPosition(position);
        if (this.mFastScroll != null) {
            this.mFastScroll.setScrollbarPosition(position);
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int style) {
        super.setScrollBarStyle(style);
        if (this.mFastScroll != null) {
            this.mFastScroll.setScrollBarStyle(style);
        }
    }

    @Override // android.view.View
    protected boolean isVerticalScrollBarHidden() {
        return isFastScrollEnabled();
    }

    public void setSmoothScrollbarEnabled(boolean enabled) {
        this.mSmoothScrollbarEnabled = enabled;
    }

    @ViewDebug.ExportedProperty
    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void setOnScrollListener(OnScrollListener l) {
        this.mOnScrollListener = l;
        invokeOnItemScrollListener();
    }

    void invokeOnItemScrollListener() {
        if (this.mFastScroll != null) {
            this.mFastScroll.onScroll(this.mFirstPosition, getChildCount(), this.mItemCount);
        }
        if (this.mOnScrollListener != null) {
            this.mOnScrollListener.onScroll(this, this.mFirstPosition, getChildCount(), this.mItemCount);
        }
        if (this.mVivoAbsListView != null) {
            this.mVivoAbsListView.recordItemInfo(this, this.mFirstPosition);
        }
        if (!this.isTierOS && this.mOnCeilingScrollListener != null) {
            this.mOnCeilingScrollListener.onCeillingScroll(this, this.mFirstPosition, getChildCount(), this.mItemCount);
        }
        onScrollChanged(0, 0, 0, 0);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return AbsListView.class.getName();
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfoInternal(info);
        if (isEnabled()) {
            if (canScrollUp()) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
                info.setScrollable(true);
            }
            if (canScrollDown()) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN);
                info.setScrollable(true);
            }
        }
        info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        info.setClickable(false);
    }

    int getSelectionModeForAccessibility() {
        int choiceMode = getChoiceMode();
        switch (choiceMode) {
        }
        return 0;
    }

    @Override // android.view.View
    public boolean performAccessibilityActionInternal(int action, Bundle arguments) {
        if (super.performAccessibilityActionInternal(action, arguments)) {
            return true;
        }
        switch (action) {
            case 4096:
            case 16908346:
                if (!isEnabled() || !canScrollDown()) {
                    return false;
                }
                int viewportHeight = (getHeight() - this.mListPadding.top) - this.mListPadding.bottom;
                smoothScrollBy(viewportHeight, 200);
                return true;
            case 8192:
            case 16908344:
                if (!isEnabled() || !canScrollUp()) {
                    return false;
                }
                int viewportHeight2 = (getHeight() - this.mListPadding.top) - this.mListPadding.bottom;
                smoothScrollBy(-viewportHeight2, 200);
                return true;
            default:
                return false;
        }
    }

    @ViewDebug.ExportedProperty
    public boolean isScrollingCacheEnabled() {
        return this.mScrollingCacheEnabled;
    }

    public void setScrollingCacheEnabled(boolean enabled) {
        if (this.mScrollingCacheEnabled && !enabled) {
            clearScrollingCache();
        }
        this.mScrollingCacheEnabled = enabled;
    }

    public void setTextFilterEnabled(boolean textFilterEnabled) {
        this.mTextFilterEnabled = textFilterEnabled;
    }

    @ViewDebug.ExportedProperty
    public boolean isTextFilterEnabled() {
        return this.mTextFilterEnabled;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect r) {
        View view = getSelectedView();
        if (view != null && view.getParent() == this) {
            view.getFocusedRect(r);
            offsetDescendantRectToMyCoords(view, r);
        } else {
            super.getFocusedRect(r);
        }
    }

    private void useDefaultSelector() {
        setSelector(getContext().getDrawable(17301602));
    }

    @ViewDebug.ExportedProperty
    public boolean isStackFromBottom() {
        return this.mStackFromBottom;
    }

    public void setStackFromBottom(boolean stackFromBottom) {
        if (this.mStackFromBottom != stackFromBottom) {
            this.mStackFromBottom = stackFromBottom;
            requestLayoutIfNecessary();
        }
    }

    void requestLayoutIfNecessary() {
        if (getChildCount() > 0) {
            resetList();
            requestLayout();
            lambda$onDrawScrollBars$5();
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.widget.AbsListView.SavedState.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        LongSparseArray<Integer> checkIdState;
        SparseBooleanArray checkState;
        int checkedItemCount;
        String filter;
        long firstId;
        int height;
        boolean inActionMode;
        SparseArray<VivoListViewItemRecord> itemRecords;
        int position;
        long selectedId;
        int viewTop;

        /* synthetic */ SavedState(Parcel parcel, SavedStateIA savedStateIA) {
            this(parcel);
        }

        SavedState(Parcelable superState) {
            super(superState);
        }

        private SavedState(Parcel in) {
            super(in);
            this.selectedId = in.readLong();
            this.firstId = in.readLong();
            this.viewTop = in.readInt();
            this.position = in.readInt();
            this.height = in.readInt();
            this.filter = in.readString();
            this.inActionMode = in.readByte() != 0;
            this.checkedItemCount = in.readInt();
            this.checkState = in.readSparseBooleanArray();
            int N = in.readInt();
            if (N > 0) {
                this.checkIdState = new LongSparseArray<>();
                for (int i = 0; i < N; i++) {
                    long key = in.readLong();
                    int value = in.readInt();
                    this.checkIdState.put(key, Integer.valueOf(value));
                }
            }
            this.itemRecords = in.readSparseArray(null);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.selectedId);
            parcel.writeLong(this.firstId);
            parcel.writeInt(this.viewTop);
            parcel.writeInt(this.position);
            parcel.writeInt(this.height);
            parcel.writeString(this.filter);
            parcel.writeByte(this.inActionMode ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.checkedItemCount);
            parcel.writeSparseBooleanArray(this.checkState);
            int size = this.checkIdState != null ? this.checkIdState.size() : 0;
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeLong(this.checkIdState.keyAt(i2));
                parcel.writeInt(this.checkIdState.valueAt(i2).intValue());
            }
            parcel.writeSparseArray(this.itemRecords);
        }

        public String toString() {
            return "AbsListView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " selectedId=" + this.selectedId + " firstId=" + this.firstId + " viewTop=" + this.viewTop + " position=" + this.position + " height=" + this.height + " filter=" + this.filter + " checkState=" + this.checkState + "}";
        }

        /* renamed from: android.widget.AbsListView$SavedState$1 */
        class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        EditText textFilter;
        Editable filterText;
        dismissPopup();
        Parcelable superState = super.onSaveInstanceState();
        SavedState ss = new SavedState(superState);
        if (this.mPendingSync != null) {
            ss.selectedId = this.mPendingSync.selectedId;
            ss.firstId = this.mPendingSync.firstId;
            ss.viewTop = this.mPendingSync.viewTop;
            ss.position = this.mPendingSync.position;
            ss.height = this.mPendingSync.height;
            ss.filter = this.mPendingSync.filter;
            ss.inActionMode = this.mPendingSync.inActionMode;
            ss.checkedItemCount = this.mPendingSync.checkedItemCount;
            ss.checkState = this.mPendingSync.checkState;
            ss.checkIdState = this.mPendingSync.checkIdState;
            ss.itemRecords = this.mPendingSync.itemRecords;
            return ss;
        }
        boolean haveChildren = getChildCount() > 0 && this.mItemCount > 0;
        long selectedId = getSelectedItemId();
        ss.selectedId = selectedId;
        ss.height = getHeight();
        if (selectedId >= 0) {
            ss.viewTop = this.mSelectedTop;
            ss.position = getSelectedItemPosition();
            ss.firstId = -1L;
        } else if (haveChildren && this.mFirstPosition > 0) {
            View v = getChildAt(0);
            ss.viewTop = v.getTop();
            int firstPos = this.mFirstPosition;
            if (firstPos >= this.mItemCount) {
                firstPos = this.mItemCount - 1;
            }
            ss.position = firstPos;
            ss.firstId = this.mAdapter.getItemId(firstPos);
        } else {
            ss.viewTop = 0;
            ss.firstId = -1L;
            ss.position = 0;
        }
        ss.filter = null;
        if (this.mFiltered && (textFilter = this.mTextFilter) != null && (filterText = textFilter.getText()) != null) {
            ss.filter = filterText.toString();
        }
        ss.inActionMode = this.mChoiceMode == 3 && this.mChoiceActionMode != null;
        if (this.mCheckStates != null) {
            ss.checkState = this.mCheckStates.m5068clone();
        }
        if (this.mCheckedIdStates != null) {
            LongSparseArray<Integer> idState = new LongSparseArray<>();
            int count = this.mCheckedIdStates.size();
            for (int i = 0; i < count; i++) {
                idState.put(this.mCheckedIdStates.keyAt(i), this.mCheckedIdStates.valueAt(i));
            }
            ss.checkIdState = idState;
        }
        ss.checkedItemCount = this.mCheckedItemCount;
        ss.itemRecords = this.mItemRecords;
        if (this.mRemoteAdapter != null) {
            this.mRemoteAdapter.saveRemoteViewsCache();
        }
        return ss;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState ss = (SavedState) state;
        super.onRestoreInstanceState(ss.getSuperState());
        this.mDataChanged = true;
        this.mSyncHeight = ss.height;
        if (ss.selectedId >= 0) {
            this.mNeedSync = true;
            this.mPendingSync = ss;
            this.mSyncRowId = ss.selectedId;
            this.mSyncPosition = ss.position;
            this.mSpecificTop = ss.viewTop;
            this.mSyncMode = 0;
        } else if (ss.firstId >= 0) {
            setSelectedPositionInt(-1);
            setNextSelectedPositionInt(-1);
            this.mSelectorPosition = -1;
            this.mNeedSync = true;
            this.mPendingSync = ss;
            this.mSyncRowId = ss.firstId;
            this.mSyncPosition = ss.position;
            this.mSpecificTop = ss.viewTop;
            this.mSyncMode = 1;
        }
        setFilterText(ss.filter);
        if (ss.checkState != null) {
            this.mCheckStates = ss.checkState;
        }
        if (ss.checkIdState != null) {
            this.mCheckedIdStates = ss.checkIdState;
        }
        this.mCheckedItemCount = ss.checkedItemCount;
        if (ss.inActionMode && this.mChoiceMode == 3 && this.mMultiChoiceModeCallback != null) {
            this.mChoiceActionMode = startActionMode(this.mMultiChoiceModeCallback);
        }
        if (this.mVivoAbsListView != null) {
            this.mVivoAbsListView.onRestoreInstanceStateRecordItem(ss.itemRecords);
        }
        requestLayout();
    }

    private boolean acceptFilter() {
        return this.mTextFilterEnabled && (getAdapter() instanceof Filterable) && ((Filterable) getAdapter()).getFilter() != null;
    }

    public void setFilterText(String filterText) {
        if (this.mTextFilterEnabled && !TextUtils.isEmpty(filterText)) {
            createTextFilter(false);
            this.mTextFilter.lambda$setTextAsync$0(filterText);
            this.mTextFilter.setSelection(filterText.length());
            if (this.mAdapter instanceof Filterable) {
                if (this.mPopup == null) {
                    Filter f = ((Filterable) this.mAdapter).getFilter();
                    f.filter(filterText);
                }
                this.mFiltered = true;
                this.mDataSetObserver.clearSavedState();
            }
        }
    }

    public CharSequence getTextFilter() {
        if (this.mTextFilterEnabled && this.mTextFilter != null) {
            return this.mTextFilter.getText();
        }
        return null;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (gainFocus && this.mSelectedPosition < 0 && !isInTouchMode()) {
            if (!isAttachedToWindow() && this.mAdapter != null) {
                this.mDataChanged = true;
                this.mOldItemCount = this.mItemCount;
                this.mItemCount = this.mAdapter.getCount();
            }
            resurrectSelection();
        }
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode) {
            post(this.mEndFlingRunnable);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.mBlockLayoutRequests && !this.mInLayout) {
            super.requestLayout();
        }
    }

    void resetList() {
        removeAllViewsInLayout();
        this.mFirstPosition = 0;
        this.mDataChanged = false;
        this.mPositionScrollAfterLayout = null;
        this.mNeedSync = false;
        this.mPendingSync = null;
        this.mOldSelectedPosition = -1;
        this.mOldSelectedRowId = Long.MIN_VALUE;
        setSelectedPositionInt(-1);
        setNextSelectedPositionInt(-1);
        this.mSelectedTop = 0;
        this.mSelectorPosition = -1;
        this.mSelectorRect.setEmpty();
        lambda$onDrawScrollBars$5();
    }

    @Override // android.view.View
    protected int computeVerticalScrollExtent() {
        int count = getChildCount();
        if (count <= 0) {
            return 0;
        }
        if (this.mSmoothScrollbarEnabled) {
            int extent = count * 100;
            View view = getChildAt(0);
            int top = view.getTop();
            int height = view.getHeight();
            if (height > 0) {
                extent += (top * 100) / height;
            }
            View view2 = getChildAt(count - 1);
            int bottom = view2.getBottom();
            int height2 = view2.getHeight();
            if (height2 > 0) {
                return extent - (((bottom - getHeight()) * 100) / height2);
            }
            return extent;
        }
        return 1;
    }

    @Override // android.view.View
    protected int computeVerticalScrollOffset() {
        int index;
        int firstPosition = this.mFirstPosition;
        int childCount = getChildCount();
        if (firstPosition >= 0 && childCount > 0) {
            if (this.mSmoothScrollbarEnabled) {
                View view = getChildAt(0);
                int top = view.getTop();
                int height = view.getHeight();
                if (height > 0) {
                    return Math.max(((firstPosition * 100) - ((top * 100) / height)) + ((int) ((this.mScrollY / getHeight()) * this.mItemCount * 100.0f)), 0);
                }
            } else {
                int count = this.mItemCount;
                if (firstPosition == 0) {
                    index = 0;
                } else {
                    int index2 = firstPosition + childCount;
                    if (index2 == count) {
                        index = count;
                    } else {
                        int index3 = childCount / 2;
                        index = index3 + firstPosition;
                    }
                }
                return (int) (firstPosition + (childCount * (index / count)));
            }
        }
        return 0;
    }

    @Override // android.view.View
    protected int computeVerticalScrollRange() {
        if (this.mSmoothScrollbarEnabled) {
            int result = Math.max(this.mItemCount * 100, 0);
            if (this.mScrollY != 0) {
                return result + Math.abs((int) ((this.mScrollY / getHeight()) * this.mItemCount * 100.0f));
            }
            return result;
        }
        return this.mItemCount;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        int count = getChildCount();
        float fadeEdge = super.getTopFadingEdgeStrength();
        if (count == 0) {
            return fadeEdge;
        }
        if (this.mFirstPosition > 0) {
            return 1.0f;
        }
        int top = getChildAt(0).getTop();
        float fadeLength = getVerticalFadingEdgeLength();
        return top < this.mPaddingTop ? (-(top - this.mPaddingTop)) / fadeLength : fadeEdge;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        int count = getChildCount();
        float fadeEdge = super.getBottomFadingEdgeStrength();
        if (count == 0) {
            return fadeEdge;
        }
        if ((this.mFirstPosition + count) - 1 < this.mItemCount - 1) {
            return 1.0f;
        }
        int bottom = getChildAt(count - 1).getBottom();
        int height = getHeight();
        float fadeLength = getVerticalFadingEdgeLength();
        return bottom > height - this.mPaddingBottom ? ((bottom - height) + this.mPaddingBottom) / fadeLength : fadeEdge;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.mSelector == null) {
            useDefaultSelector();
        }
        Rect listPadding = this.mListPadding;
        listPadding.left = this.mSelectionLeftPadding + this.mPaddingLeft;
        listPadding.top = this.mSelectionTopPadding + this.mPaddingTop;
        listPadding.right = this.mSelectionRightPadding + this.mPaddingRight;
        listPadding.bottom = this.mSelectionBottomPadding + this.mPaddingBottom;
        if (this.mTranscriptMode == 1) {
            int childCount = getChildCount();
            int listBottom = getHeight() - getPaddingBottom();
            View lastChild = getChildAt(childCount - 1);
            int lastBottom = lastChild != null ? lastChild.getBottom() : listBottom;
            this.mForceTranscriptScroll = this.mFirstPosition + childCount >= this.mLastHandledItemCount && lastBottom <= listBottom;
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        this.mInLayout = true;
        int childCount = getChildCount();
        if (changed) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).forceLayout();
            }
            this.mRecycler.markChildrenDirty();
        }
        layoutChildren();
        this.mOverscrollMax = (b - t) / 3;
        if (this.mFastScroll != null) {
            this.mFastScroll.onItemCountChanged(getChildCount(), this.mItemCount);
        }
        this.mInLayout = false;
        if (this.mSpringEffectRely && !canScrollDown() && !canScrollUp() && this.mEnableSpringEffect) {
            setSpringEffect(false);
        }
        if (this.mEnableSpringEffect && this.isVivoRomStyle) {
            int i2 = b - t;
            this.mOverscrollDistance = i2;
            this.mOriginalOverscrollDistance = i2;
            this.mOverflingDistance = this.mOverscrollDistance;
        }
        if (this.isFosAndVos2 && this.isVivoRomStyle) {
            refreshHoldModeEnableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public boolean setFrame(int left, int top, int right, int bottom) {
        boolean changed = super.setFrame(left, top, right, bottom);
        if (changed) {
            boolean visible = getWindowVisibility() == 0;
            if (this.mFiltered && visible && this.mPopup != null && this.mPopup.isShowing()) {
                positionPopup();
            }
        }
        return changed;
    }

    protected void layoutChildren() {
    }

    View getAccessibilityFocusedChild(View focusedView) {
        ViewParent viewParent = focusedView.getParent();
        while ((viewParent instanceof View) && viewParent != this) {
            focusedView = viewParent;
            viewParent = viewParent.getParent();
        }
        if (!(viewParent instanceof View)) {
            return null;
        }
        return focusedView;
    }

    void updateScrollIndicators() {
        if (this.mScrollUp != null) {
            this.mScrollUp.setVisibility(canScrollUp() ? 0 : 4);
        }
        if (this.mScrollDown != null) {
            this.mScrollDown.setVisibility(canScrollDown() ? 0 : 4);
        }
    }

    private boolean canScrollUp() {
        boolean canScrollUp = this.mFirstPosition > 0;
        if (!canScrollUp && getChildCount() > 0) {
            View child = getChildAt(0);
            return child.getTop() < this.mListPadding.top;
        }
        return canScrollUp;
    }

    private boolean canScrollDown() {
        int count = getChildCount();
        boolean canScrollDown = this.mFirstPosition + count < this.mItemCount;
        if (!canScrollDown && count > 0) {
            View child = getChildAt(count - 1);
            return child.getBottom() > this.mBottom - this.mListPadding.bottom;
        }
        return canScrollDown;
    }

    @Override // android.widget.AdapterView
    @ViewDebug.ExportedProperty
    public View getSelectedView() {
        if (this.mItemCount > 0 && this.mSelectedPosition >= 0) {
            return getChildAt(this.mSelectedPosition - this.mFirstPosition);
        }
        return null;
    }

    public int getListPaddingTop() {
        return this.mListPadding.top;
    }

    public int getListPaddingBottom() {
        return this.mListPadding.bottom;
    }

    public int getListPaddingLeft() {
        return this.mListPadding.left;
    }

    public int getListPaddingRight() {
        return this.mListPadding.right;
    }

    View obtainView(int position, boolean[] outMetadata) {
        View updatedView;
        Trace.traceBegin(8L, "obtainView");
        outMetadata[0] = false;
        View transientView = this.mRecycler.getTransientStateView(position);
        if (transientView != null) {
            LayoutParams params = (LayoutParams) transientView.getLayoutParams();
            if (params.viewType == this.mAdapter.getItemViewType(position) && (updatedView = this.mAdapter.getView(position, transientView, this)) != transientView) {
                setItemViewLayoutParams(updatedView, position);
                this.mRecycler.addScrapView(updatedView, position);
            }
            outMetadata[0] = true;
            transientView.dispatchFinishTemporaryDetach();
            return transientView;
        }
        if (this.mboostfwkAdapter != null) {
            this.mboostfwkAdapter.initFrameScenario();
        }
        if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isFrameScenarioNull()) {
            this.mboostfwkAdapter.frameScenarioCallBySbe(7);
        }
        View scrapView = this.mRecycler.getScrapView(position);
        View child = this.mAdapter.getView(position, scrapView, this);
        if (scrapView != null) {
            if (child != scrapView) {
                this.mRecycler.addScrapView(scrapView, position);
            } else if (child.isTemporarilyDetached()) {
                outMetadata[0] = true;
                child.dispatchFinishTemporaryDetach();
            }
        }
        if (this.mCacheColorHint != 0) {
            child.setDrawingCacheBackgroundColor(this.mCacheColorHint);
        }
        if (child.getImportantForAccessibility() == 0) {
            child.setImportantForAccessibility(1);
        }
        setItemViewLayoutParams(child, position);
        if (AccessibilityManager.getInstance(this.mContext).isEnabled()) {
            if (this.mAccessibilityDelegate == null) {
                this.mAccessibilityDelegate = new ListItemAccessibilityDelegate();
            }
            if (child.getAccessibilityDelegate() == null) {
                child.setAccessibilityDelegate(this.mAccessibilityDelegate);
            }
        }
        Trace.traceEnd(8L);
        return child;
    }

    private void setItemViewLayoutParams(View child, int position) {
        LayoutParams lp;
        ViewGroup.LayoutParams vlp = child.getLayoutParams();
        if (vlp == null) {
            lp = (LayoutParams) generateDefaultLayoutParams();
        } else if (!checkLayoutParams(vlp)) {
            lp = (LayoutParams) generateLayoutParams(vlp);
        } else {
            lp = (LayoutParams) vlp;
        }
        if (this.mAdapterHasStableIds) {
            lp.itemId = this.mAdapter.getItemId(position);
        }
        lp.viewType = this.mAdapter.getItemViewType(position);
        lp.isEnabled = this.mAdapter.isEnabled(position);
        if (lp != vlp) {
            child.setLayoutParams(lp);
        }
    }

    class ListItemAccessibilityDelegate extends View.AccessibilityDelegate {
        ListItemAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            super.onInitializeAccessibilityNodeInfo(host, info);
            int position = AbsListView.this.getPositionForView(host);
            AbsListView.this.onInitializeAccessibilityNodeInfoForItem(host, position, info);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View host, int action, Bundle arguments) {
            boolean isItemEnabled;
            if (super.performAccessibilityAction(host, action, arguments)) {
                return true;
            }
            int position = AbsListView.this.getPositionForView(host);
            if (position == -1 || AbsListView.this.mAdapter == null || position >= AbsListView.this.mAdapter.getCount()) {
                return false;
            }
            ViewGroup.LayoutParams lp = host.getLayoutParams();
            if (lp instanceof LayoutParams) {
                isItemEnabled = ((LayoutParams) lp).isEnabled;
            } else {
                isItemEnabled = false;
            }
            if (!AbsListView.this.isEnabled() || !isItemEnabled) {
                return false;
            }
            switch (action) {
                case 4:
                    if (AbsListView.this.getSelectedItemPosition() == position) {
                        return false;
                    }
                    AbsListView.this.setSelection(position);
                    return true;
                case 8:
                    if (AbsListView.this.getSelectedItemPosition() != position) {
                        return false;
                    }
                    AbsListView.this.setSelection(-1);
                    return true;
                case 16:
                    if (!AbsListView.this.isItemClickable(host)) {
                        return false;
                    }
                    long id = AbsListView.this.getItemIdAtPosition(position);
                    return AbsListView.this.performItemClick(host, position, id);
                case 32:
                    if (!AbsListView.this.isLongClickable()) {
                        return false;
                    }
                    long id2 = AbsListView.this.getItemIdAtPosition(position);
                    return AbsListView.this.performLongPress(host, position, id2);
                default:
                    return false;
            }
        }
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, int position, AccessibilityNodeInfo info) {
        if (position == -1) {
            return;
        }
        boolean isItemActionable = isEnabled();
        ViewGroup.LayoutParams lp = view.getLayoutParams();
        if (lp instanceof LayoutParams) {
            isItemActionable &= ((LayoutParams) lp).isEnabled;
        }
        if (position == getSelectedItemPosition()) {
            info.setSelected(true);
            addAccessibilityActionIfEnabled(info, isItemActionable, AccessibilityNodeInfo.AccessibilityAction.ACTION_CLEAR_SELECTION);
        } else {
            addAccessibilityActionIfEnabled(info, isItemActionable, AccessibilityNodeInfo.AccessibilityAction.ACTION_SELECT);
        }
        if (isItemClickable(view)) {
            addAccessibilityActionIfEnabled(info, isItemActionable, AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            info.setClickable(isItemActionable);
        }
        if (isLongClickable()) {
            addAccessibilityActionIfEnabled(info, isItemActionable, AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            info.setLongClickable(isItemActionable);
        }
    }

    private void addAccessibilityActionIfEnabled(AccessibilityNodeInfo info, boolean enabled, AccessibilityNodeInfo.AccessibilityAction action) {
        if (enabled) {
            info.addAction(action);
        }
    }

    public boolean isItemClickable(View view) {
        return !view.hasExplicitFocusable();
    }

    void positionSelectorLikeTouch(int position, View sel, float x, float y) {
        positionSelector(position, sel, true, x, y);
    }

    void positionSelectorLikeFocus(int position, View sel) {
        if (this.mSelector != null && this.mSelectorPosition != position && position != -1) {
            Rect bounds = this.mSelectorRect;
            float x = bounds.exactCenterX();
            float y = bounds.exactCenterY();
            positionSelector(position, sel, true, x, y);
            return;
        }
        positionSelector(position, sel);
    }

    void positionSelector(int position, View sel) {
        positionSelector(position, sel, false, -1.0f, -1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void positionSelector(int position, View view, boolean manageHotspot, float x, float y) {
        boolean positionChanged = position != this.mSelectorPosition;
        if (position != -1) {
            this.mSelectorPosition = position;
        }
        Rect selectorRect = this.mSelectorRect;
        selectorRect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (view instanceof SelectionBoundsAdjuster) {
            ((SelectionBoundsAdjuster) view).adjustListItemSelectionBounds(selectorRect);
        }
        selectorRect.left -= this.mSelectionLeftPadding;
        selectorRect.top -= this.mSelectionTopPadding;
        selectorRect.right += this.mSelectionRightPadding;
        selectorRect.bottom += this.mSelectionBottomPadding;
        boolean isChildViewEnabled = view.isEnabled();
        if (this.mIsChildViewEnabled != isChildViewEnabled) {
            this.mIsChildViewEnabled = isChildViewEnabled;
        }
        Drawable selector = this.mSelector;
        if (selector != null) {
            if (positionChanged) {
                selector.setVisible(false, false);
                selector.setState(StateSet.NOTHING);
            }
            selector.setBounds(selectorRect);
            if (positionChanged) {
                if (getVisibility() == 0) {
                    selector.setVisible(true, false);
                }
                updateSelectorState();
            }
            if (manageHotspot) {
                selector.setHotspot(x, y);
            }
        }
    }

    public boolean isSelectedChildViewEnabled() {
        return this.mIsChildViewEnabled;
    }

    public void setSelectedChildViewEnabled(boolean selectedChildViewEnabled) {
        this.mIsChildViewEnabled = selectedChildViewEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int saveCount = 0;
        boolean clipToPadding = (this.mGroupFlags & 34) == 34;
        if (clipToPadding) {
            saveCount = canvas.save();
            int scrollX = this.mScrollX;
            int scrollY = this.mScrollY;
            canvas.clipRect(this.mPaddingLeft + scrollX, this.mPaddingTop + scrollY, ((this.mRight + scrollX) - this.mLeft) - this.mPaddingRight, ((this.mBottom + scrollY) - this.mTop) - this.mPaddingBottom);
            this.mGroupFlags &= -35;
        }
        boolean drawSelectorOnTop = this.mDrawSelectorOnTop;
        if (!drawSelectorOnTop) {
            drawSelector(canvas);
        }
        super.dispatchDraw(canvas);
        if (drawSelectorOnTop) {
            drawSelector(canvas);
        }
        if (clipToPadding) {
            canvas.restoreToCount(saveCount);
            this.mGroupFlags = 34 | this.mGroupFlags;
        }
    }

    @Override // android.view.View
    protected boolean isPaddingOffsetRequired() {
        return (this.mGroupFlags & 34) != 34;
    }

    @Override // android.view.View
    protected int getLeftPaddingOffset() {
        if ((this.mGroupFlags & 34) == 34) {
            return 0;
        }
        return -this.mPaddingLeft;
    }

    @Override // android.view.View
    protected int getTopPaddingOffset() {
        if ((this.mGroupFlags & 34) == 34) {
            return 0;
        }
        return -this.mPaddingTop;
    }

    @Override // android.view.View
    protected int getRightPaddingOffset() {
        if ((this.mGroupFlags & 34) == 34) {
            return 0;
        }
        return this.mPaddingRight;
    }

    @Override // android.view.View
    protected int getBottomPaddingOffset() {
        if ((this.mGroupFlags & 34) == 34) {
            return 0;
        }
        return this.mPaddingBottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void internalSetPadding(int left, int top, int right, int bottom) {
        super.internalSetPadding(left, top, right, bottom);
        if (isLayoutRequested()) {
            handleBoundsChange();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        handleBoundsChange();
        if (this.mFastScroll != null) {
            this.mFastScroll.onSizeChanged(w, h, oldw, oldh);
        }
    }

    void handleBoundsChange() {
        int childCount;
        if (!this.mInLayout && (childCount = getChildCount()) > 0) {
            this.mDataChanged = true;
            rememberSyncState();
            for (int i = 0; i < childCount; i++) {
                View child = getChildAt(i);
                ViewGroup.LayoutParams lp = child.getLayoutParams();
                if (lp == null || lp.width < 1 || lp.height < 1) {
                    child.forceLayout();
                }
            }
        }
    }

    boolean touchModeDrawsInPressedState() {
        switch (this.mTouchMode) {
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    boolean shouldShowSelector() {
        return (isFocused() && !isInTouchMode()) || (touchModeDrawsInPressedState() && isPressed());
    }

    private void drawSelector(Canvas canvas) {
        if (shouldDrawSelector()) {
            Drawable selector = this.mSelector;
            selector.setBounds(this.mSelectorRect);
            selector.draw(canvas);
        }
    }

    public final boolean shouldDrawSelector() {
        return !this.mSelectorRect.isEmpty();
    }

    public void setDrawSelectorOnTop(boolean onTop) {
        this.mDrawSelectorOnTop = onTop;
    }

    public boolean isDrawSelectorOnTop() {
        return this.mDrawSelectorOnTop;
    }

    public void setSelector(int resID) {
        setSelector(getContext().getDrawable(resID));
    }

    public void setSelector(Drawable sel) {
        if (this.mSelector != null) {
            this.mSelector.setCallback(null);
            unscheduleDrawable(this.mSelector);
        }
        this.mSelector = sel;
        Rect padding = new Rect();
        sel.getPadding(padding);
        this.mSelectionLeftPadding = padding.left;
        this.mSelectionTopPadding = padding.top;
        this.mSelectionRightPadding = padding.right;
        this.mSelectionBottomPadding = padding.bottom;
        sel.setCallback(this);
        updateSelectorState();
    }

    public Drawable getSelector() {
        return this.mSelector;
    }

    void keyPressed() {
        if (!isEnabled() || !isClickable()) {
            return;
        }
        Drawable selector = this.mSelector;
        Rect selectorRect = this.mSelectorRect;
        if (selector != null) {
            if ((isFocused() || touchModeDrawsInPressedState()) && !selectorRect.isEmpty()) {
                View v = getChildAt(this.mSelectedPosition - this.mFirstPosition);
                if (v != null) {
                    if (v.hasExplicitFocusable()) {
                        return;
                    } else {
                        v.setPressed(true);
                    }
                }
                setPressed(true);
                boolean longClickable = isLongClickable();
                Drawable d = selector.getCurrent();
                if (d != null && (d instanceof TransitionDrawable)) {
                    if (longClickable) {
                        ((TransitionDrawable) d).startTransition(ViewConfiguration.getLongPressTimeout());
                    } else {
                        ((TransitionDrawable) d).resetTransition();
                    }
                }
                if (longClickable && !this.mDataChanged) {
                    if (this.mPendingCheckForKeyLongPress == null) {
                        this.mPendingCheckForKeyLongPress = new CheckForKeyLongPress();
                    }
                    this.mPendingCheckForKeyLongPress.rememberWindowAttachCount();
                    postDelayed(this.mPendingCheckForKeyLongPress, ViewConfiguration.getLongPressTimeout());
                }
            }
        }
    }

    public void setScrollIndicators(View up, View down) {
        this.mScrollUp = up;
        this.mScrollDown = down;
    }

    void updateSelectorState() {
        Drawable selector = this.mSelector;
        if (selector != null && selector.isStateful()) {
            if (shouldShowSelector()) {
                if (selector.setState(getDrawableStateForSelector())) {
                    invalidateDrawable(selector);
                    return;
                }
                return;
            }
            selector.setState(StateSet.NOTHING);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        updateSelectorState();
    }

    private int[] getDrawableStateForSelector() {
        if (this.mIsChildViewEnabled) {
            return super.getDrawableState();
        }
        int enabledState = ENABLED_STATE_SET[0];
        int[] state = onCreateDrawableState(1);
        int enabledPos = -1;
        int i = state.length - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            if (state[i] != enabledState) {
                i--;
            } else {
                enabledPos = i;
                break;
            }
        }
        if (enabledPos >= 0) {
            System.arraycopy(state, enabledPos + 1, state, enabledPos, (state.length - enabledPos) - 1);
        }
        return state;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable dr) {
        return this.mSelector == dr || super.verifyDrawable(dr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        if (this.mSelector != null) {
            this.mSelector.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver treeObserver = getViewTreeObserver();
        treeObserver.addOnTouchModeChangeListener(this);
        if (this.mTextFilterEnabled && this.mPopup != null && !this.mGlobalLayoutListenerAddedFilter) {
            treeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.mAdapter != null && this.mDataSetObserver == null) {
            this.mDataSetObserver = new AdapterDataSetObserver();
            this.mAdapter.registerDataSetObserver(this.mDataSetObserver);
            this.mDataChanged = true;
            this.mOldItemCount = this.mItemCount;
            this.mItemCount = this.mAdapter.getCount();
            if (this.mVivoAbsListView != null) {
                this.mVivoAbsListView.requestLayoutInVivoFreeformMode(this);
            }
        }
        if (this.isFosAndVos2 && this.isVivoRomStyle && !this.mReceiverRegistered) {
            getContext().registerReceiver(this.mMinScreenReceiver, new IntentFilter(MINSCREEN_ACTION), 4);
            this.mReceiverRegistered = true;
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsDetaching = true;
        dismissPopup();
        this.mRecycler.clear();
        ViewTreeObserver treeObserver = getViewTreeObserver();
        treeObserver.removeOnTouchModeChangeListener(this);
        if (this.mTextFilterEnabled && this.mPopup != null) {
            treeObserver.removeOnGlobalLayoutListener(this);
            this.mGlobalLayoutListenerAddedFilter = false;
        }
        if (this.mAdapter != null && this.mDataSetObserver != null) {
            this.mAdapter.unregisterDataSetObserver(this.mDataSetObserver);
            this.mDataSetObserver = null;
        }
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mReceiverRegistered) {
            try {
                try {
                    getContext().unregisterReceiver(this.mMinScreenReceiver);
                } catch (IllegalArgumentException e) {
                    VLog.d(TAG, "mMinScreenReceiver not registered!");
                }
            } finally {
                this.mReceiverRegistered = false;
            }
        }
        if (this.mScrollStrictSpan != null) {
            this.mScrollStrictSpan.finish();
            this.mScrollStrictSpan = null;
        }
        if (this.mFlingStrictSpan != null) {
            this.mFlingStrictSpan.finish();
            this.mFlingStrictSpan = null;
        }
        if (this.mFlingRunnable != null) {
            removeCallbacks(this.mFlingRunnable);
        }
        if (this.mPositionScroller != null) {
            this.mPositionScroller.stop();
        }
        if (this.mClearScrollingCache != null) {
            removeCallbacks(this.mClearScrollingCache);
        }
        if (this.mPerformClick != null) {
            removeCallbacks(this.mPerformClick);
        }
        if (this.mTouchModeReset != null) {
            removeCallbacks(this.mTouchModeReset);
            this.mTouchModeReset.run();
        }
        this.mIsDetaching = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        int i = !isInTouchMode() ? 1 : 0;
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode) {
            postDelayed(this.mSpringBackRunnable, END_HOLDMODE_TIMEOUT);
        }
        if (!z) {
            setChildrenDrawingCacheEnabled(false);
            if (this.mFlingRunnable != null) {
                removeCallbacks(this.mFlingRunnable);
                this.mFlingRunnable.mSuppressIdleStateChangeCall = false;
                this.mFlingRunnable.endFling();
                if (this.mPositionScroller != null) {
                    this.mPositionScroller.stop();
                }
                if ((!(this.isFosAndVos2 && this.isVivoRomStyle) ? this.mScrollY == 0 : this.mScrollY == 0 || this.mHoldingMode) != false) {
                    this.mScrollY = 0;
                    invalidateParentCaches();
                    finishGlows();
                    lambda$onDrawScrollBars$5();
                }
            }
            dismissPopup();
            if (i == 1) {
                this.mResurrectToPosition = this.mSelectedPosition;
            }
        } else {
            if (this.mFiltered && !this.mPopupHidden) {
                showPopup();
            }
            if (i != this.mLastTouchMode && this.mLastTouchMode != -1) {
                if (i == 1) {
                    resurrectSelection();
                } else {
                    hideSelector();
                    this.mLayoutMode = 0;
                    layoutChildren();
                }
            }
        }
        this.mLastTouchMode = i;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        super.onRtlPropertiesChanged(layoutDirection);
        if (this.mFastScroll != null) {
            this.mFastScroll.setScrollbarPosition(getVerticalScrollbarPosition());
        }
    }

    ContextMenu.ContextMenuInfo createContextMenuInfo(View view, int position, long id) {
        return new AdapterView.AdapterContextMenuInfo(view, position, id);
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        if (this.mPerformClick != null) {
            removeCallbacks(this.mPerformClick);
        }
        if (this.mPendingCheckForTap != null) {
            removeCallbacks(this.mPendingCheckForTap);
        }
        if (this.mPendingCheckForLongPress != null) {
            removeCallbacks(this.mPendingCheckForLongPress);
        }
        if (this.mPendingCheckForKeyLongPress != null) {
            removeCallbacks(this.mPendingCheckForKeyLongPress);
        }
    }

    private class WindowRunnnable {
        private int mOriginalAttachCount;

        /* synthetic */ WindowRunnnable(AbsListView absListView, WindowRunnnableIA windowRunnnableIA) {
            this();
        }

        private WindowRunnnable() {
        }

        public void rememberWindowAttachCount() {
            this.mOriginalAttachCount = AbsListView.this.getWindowAttachCount();
        }

        public boolean sameWindow() {
            return AbsListView.this.getWindowAttachCount() == this.mOriginalAttachCount;
        }
    }

    private class PerformClick extends WindowRunnnable implements Runnable {
        int mClickMotionPosition;
        boolean mIsScrollingClick;

        /* synthetic */ PerformClick(AbsListView absListView, PerformClickIA performClickIA) {
            this();
        }

        private PerformClick() {
            super();
            this.mIsScrollingClick = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (AbsListView.this.mDataChanged) {
                return;
            }
            ListAdapter adapter = AbsListView.this.mAdapter;
            int motionPosition = this.mClickMotionPosition;
            if (adapter != null && AbsListView.this.mItemCount > 0 && motionPosition != -1 && motionPosition < adapter.getCount() && sameWindow() && adapter.isEnabled(motionPosition) && (view = AbsListView.this.getChildAt(motionPosition - AbsListView.this.mFirstPosition)) != null) {
                if (!this.mIsScrollingClick) {
                    AbsListView.this.performItemClick(view, motionPosition, adapter.getItemId(motionPosition));
                    return;
                }
                boolean handle = AbsListView.this.performItemClick(view, motionPosition, adapter.getItemId(motionPosition));
                if (!handle) {
                    view.performClick();
                }
            }
        }
    }

    private class CheckForLongPress extends WindowRunnnable implements Runnable {
        private static final int INVALID_COORD = -1;
        private float mX;
        private float mY;

        /* synthetic */ CheckForLongPress(AbsListView absListView, CheckForLongPressIA checkForLongPressIA) {
            this();
        }

        private CheckForLongPress() {
            super();
            this.mX = -1.0f;
            this.mY = -1.0f;
        }

        public void setCoords(float x, float y) {
            this.mX = x;
            this.mY = y;
        }

        @Override // java.lang.Runnable
        public void run() {
            int motionPosition = AbsListView.this.mMotionPosition;
            View child = AbsListView.this.getChildAt(motionPosition - AbsListView.this.mFirstPosition);
            if (child != null) {
                int longPressPosition = AbsListView.this.mMotionPosition;
                long longPressId = AbsListView.this.mAdapter.getItemId(AbsListView.this.mMotionPosition);
                boolean handled = false;
                if (sameWindow() && !AbsListView.this.mDataChanged) {
                    handled = (this.mX == -1.0f || this.mY == -1.0f) ? AbsListView.this.performLongPress(child, longPressPosition, longPressId) : AbsListView.this.performLongPress(child, longPressPosition, longPressId, this.mX, this.mY);
                }
                if (handled) {
                    AbsListView.this.mHasPerformedLongPress = true;
                    AbsListView.this.mTouchMode = -1;
                    AbsListView.this.setPressed(false);
                    child.setPressed(false);
                    return;
                }
                AbsListView.this.mTouchMode = 2;
            }
        }
    }

    private class CheckForKeyLongPress extends WindowRunnnable implements Runnable {
        /* synthetic */ CheckForKeyLongPress(AbsListView absListView, CheckForKeyLongPressIA checkForKeyLongPressIA) {
            this();
        }

        private CheckForKeyLongPress() {
            super();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsListView.this.isPressed() && AbsListView.this.mSelectedPosition >= 0) {
                int index = AbsListView.this.mSelectedPosition - AbsListView.this.mFirstPosition;
                View v = AbsListView.this.getChildAt(index);
                if (!AbsListView.this.mDataChanged) {
                    boolean handled = false;
                    if (sameWindow()) {
                        handled = AbsListView.this.performLongPress(v, AbsListView.this.mSelectedPosition, AbsListView.this.mSelectedRowId);
                    }
                    if (handled) {
                        AbsListView.this.setPressed(false);
                        v.setPressed(false);
                        return;
                    }
                    return;
                }
                AbsListView.this.setPressed(false);
                if (v != null) {
                    v.setPressed(false);
                }
            }
        }
    }

    private boolean performStylusButtonPressAction(MotionEvent ev) {
        View child;
        if (this.mChoiceMode == 3 && this.mChoiceActionMode == null && (child = getChildAt(this.mMotionPosition - this.mFirstPosition)) != null) {
            int longPressPosition = this.mMotionPosition;
            long longPressId = this.mAdapter.getItemId(this.mMotionPosition);
            if (performLongPress(child, longPressPosition, longPressId)) {
                this.mTouchMode = -1;
                setPressed(false);
                child.setPressed(false);
                return true;
            }
        }
        return false;
    }

    boolean performLongPress(View child, int longPressPosition, long longPressId) {
        return performLongPress(child, longPressPosition, longPressId, -1.0f, -1.0f);
    }

    boolean performLongPress(View child, int longPressPosition, long longPressId, float x, float y) {
        if (this.mChoiceMode == 3) {
            if (this.mChoiceActionMode == null) {
                ActionMode actionModeStartActionMode = startActionMode(this.mMultiChoiceModeCallback);
                this.mChoiceActionMode = actionModeStartActionMode;
                if (actionModeStartActionMode != null) {
                    setItemChecked(longPressPosition, true);
                    performHapticFeedback(0);
                }
            }
            return true;
        }
        boolean handled = false;
        if (this.mOnItemLongClickListener != null) {
            handled = this.mOnItemLongClickListener.onItemLongClick(this, child, longPressPosition, longPressId);
        }
        if (!handled) {
            this.mContextMenuInfo = createContextMenuInfo(child, longPressPosition, longPressId);
            if (x != -1.0f && y != -1.0f) {
                handled = super.showContextMenuForChild(this, x, y);
            } else {
                handled = super.showContextMenuForChild(this);
            }
        }
        if (handled) {
            performHapticFeedback(0);
        }
        return handled;
    }

    @Override // android.view.View
    protected ContextMenu.ContextMenuInfo getContextMenuInfo() {
        return this.mContextMenuInfo;
    }

    @Override // android.view.View
    public boolean showContextMenu() {
        return showContextMenuInternal(0.0f, 0.0f, false);
    }

    @Override // android.view.View
    public boolean showContextMenu(float x, float y) {
        return showContextMenuInternal(x, y, true);
    }

    private boolean showContextMenuInternal(float x, float y, boolean useOffsets) {
        int position = pointToPosition((int) x, (int) y);
        if (position != -1) {
            long id = this.mAdapter.getItemId(position);
            View child = getChildAt(position - this.mFirstPosition);
            if (child != null) {
                this.mContextMenuInfo = createContextMenuInfo(child, position, id);
                if (useOffsets) {
                    return super.showContextMenuForChild(this, x, y);
                }
                return super.showContextMenuForChild(this);
            }
        }
        if (useOffsets) {
            return super.showContextMenu(x, y);
        }
        return super.showContextMenu();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean showContextMenuForChild(View originalView) {
        if (isShowingContextMenuWithCoords()) {
            return false;
        }
        return showContextMenuForChildInternal(originalView, 0.0f, 0.0f, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean showContextMenuForChild(View originalView, float x, float y) {
        return showContextMenuForChildInternal(originalView, x, y, true);
    }

    private boolean showContextMenuForChildInternal(View originalView, float x, float y, boolean useOffsets) {
        int longPressPosition = getPositionForView(originalView);
        if (longPressPosition < 0) {
            return false;
        }
        long longPressId = this.mAdapter.getItemId(longPressPosition);
        boolean handled = false;
        if (this.mOnItemLongClickListener != null) {
            handled = this.mOnItemLongClickListener.onItemLongClick(this, originalView, longPressPosition, longPressId);
        }
        if (!handled) {
            View child = getChildAt(longPressPosition - this.mFirstPosition);
            this.mContextMenuInfo = createContextMenuInfo(child, longPressPosition, longPressId);
            if (useOffsets) {
                boolean handled2 = super.showContextMenuForChild(originalView, x, y);
                return handled2;
            }
            boolean handled3 = super.showContextMenuForChild(originalView);
            return handled3;
        }
        return handled;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (KeyEvent.isConfirmKey(keyCode)) {
            if (!isEnabled()) {
                return true;
            }
            if (isClickable() && isPressed() && this.mSelectedPosition >= 0 && this.mAdapter != null && this.mSelectedPosition < this.mAdapter.getCount()) {
                View view = getChildAt(this.mSelectedPosition - this.mFirstPosition);
                if (view != null) {
                    performItemClick(view, this.mSelectedPosition, this.mSelectedRowId);
                    view.setPressed(false);
                }
                setPressed(false);
                return true;
            }
        }
        return super.onKeyUp(keyCode, event);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean pressed) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDrawableHotspotChanged(float x, float y) {
    }

    public int pointToPosition(int x, int y) {
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode) {
            y -= HOLD_THRESHOLD;
        }
        Rect frame = this.mTouchFrame;
        if (frame == null) {
            this.mTouchFrame = new Rect();
            frame = this.mTouchFrame;
        }
        int count = getChildCount();
        for (int i = count - 1; i >= 0; i--) {
            View child = getChildAt(i);
            if (child.getVisibility() == 0) {
                child.getHitRect(frame);
                if (frame.contains(x, y)) {
                    return this.mFirstPosition + i;
                }
            }
        }
        return -1;
    }

    public long pointToRowId(int x, int y) {
        int position = pointToPosition(x, y);
        if (position >= 0) {
            return this.mAdapter.getItemId(position);
        }
        return Long.MIN_VALUE;
    }

    private final class CheckForTap implements Runnable {
        float x;
        float y;

        /* synthetic */ CheckForTap(AbsListView absListView, CheckForTapIA checkForTapIA) {
            this();
        }

        private CheckForTap() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsListView.this.mTouchMode == 0) {
                AbsListView.this.mTouchMode = 1;
                View child = AbsListView.this.getChildAt(AbsListView.this.mMotionPosition - AbsListView.this.mFirstPosition);
                if (child != null && !child.hasExplicitFocusable()) {
                    AbsListView.this.mLayoutMode = 0;
                    if (!AbsListView.this.mDataChanged) {
                        float[] point = AbsListView.this.mTmpPoint;
                        point[0] = this.x;
                        point[1] = this.y;
                        AbsListView.this.transformPointToViewLocal(point, child);
                        child.drawableHotspotChanged(point[0], point[1]);
                        child.setPressed(true);
                        AbsListView.this.setPressed(true);
                        AbsListView.this.layoutChildren();
                        AbsListView.this.positionSelector(AbsListView.this.mMotionPosition, child);
                        AbsListView.this.refreshDrawableState();
                        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
                        boolean longClickable = AbsListView.this.isLongClickable();
                        if (AbsListView.this.mSelector != null) {
                            Drawable d = AbsListView.this.mSelector.getCurrent();
                            if (d != null && (d instanceof TransitionDrawable)) {
                                if (longClickable) {
                                    ((TransitionDrawable) d).startTransition(longPressTimeout);
                                } else {
                                    ((TransitionDrawable) d).resetTransition();
                                }
                            }
                            AbsListView.this.mSelector.setHotspot(this.x, this.y);
                        }
                        if (longClickable) {
                            if (AbsListView.this.mPendingCheckForLongPress == null) {
                                AbsListView.this.mPendingCheckForLongPress = new CheckForLongPress();
                            }
                            AbsListView.this.mPendingCheckForLongPress.setCoords(this.x, this.y);
                            AbsListView.this.mPendingCheckForLongPress.rememberWindowAttachCount();
                            AbsListView.this.postDelayed(AbsListView.this.mPendingCheckForLongPress, longPressTimeout);
                            return;
                        }
                        AbsListView.this.mTouchMode = 2;
                        return;
                    }
                    AbsListView.this.mTouchMode = 2;
                }
            }
        }
    }

    private boolean startScrollIfNeeded(int x, int y, MotionEvent vtev) {
        int deltaY = y - this.mMotionY;
        int distance = Math.abs(deltaY);
        boolean overscroll = this.mScrollY != 0;
        if (this.isFosAndVos2 && this.isVivoRomStyle && distance < HOLD_TOLERANCE && this.mHoldingMode) {
            return false;
        }
        if ((!overscroll && distance <= this.mTouchSlop) || (getNestedScrollAxes() & 2) != 0) {
            return false;
        }
        createScrollingCache();
        if (overscroll) {
            this.mTouchMode = 5;
            this.mMotionCorrection = 0;
        } else {
            this.mTouchMode = 3;
            int i = this.mTouchSlop;
            if (deltaY <= 0) {
                i = -i;
            }
            this.mMotionCorrection = i;
        }
        removeCallbacks(this.mPendingCheckForLongPress);
        setPressed(false);
        View motionView = getChildAt(this.mMotionPosition - this.mFirstPosition);
        if (motionView != null) {
            motionView.setPressed(false);
        }
        reportScrollStateChange(1);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        scrollIfNeeded(x, y, vtev);
        return true;
    }

    private void scrollIfNeeded(int x, int y, MotionEvent vtev) {
        int rawDeltaY;
        int scrollOffsetCorrection;
        int incrementalDeltaY;
        int incrementalDeltaY2;
        int overScrollDistance;
        int incrementalDeltaY3;
        int incrementalDeltaY4;
        int newDirection;
        int motionIndex;
        int motionViewPrevTop;
        boolean atEdge;
        int incrementalDeltaY5;
        int overscroll;
        int iReviseOverScrollByTouch;
        ViewParent parent;
        int rawDeltaY2 = y - this.mMotionY;
        if (this.mLastY == Integer.MIN_VALUE) {
            rawDeltaY2 -= this.mMotionCorrection;
        }
        int incrementalDeltaY6 = this.mLastY != Integer.MIN_VALUE ? y - this.mLastY : rawDeltaY2;
        if (!this.mEnableSpringEffect) {
            incrementalDeltaY6 = releaseGlow(incrementalDeltaY6, x);
        }
        if (!dispatchNestedPreScroll(0, -incrementalDeltaY6, this.mScrollConsumed, this.mScrollOffset)) {
            rawDeltaY = rawDeltaY2;
            scrollOffsetCorrection = 0;
            incrementalDeltaY = incrementalDeltaY6;
        } else {
            int rawDeltaY3 = rawDeltaY2 + this.mScrollConsumed[1];
            int scrollOffsetCorrection2 = -this.mScrollOffset[1];
            int incrementalDeltaY7 = incrementalDeltaY6 + this.mScrollConsumed[1];
            if (vtev != null) {
                vtev.offsetLocation(0.0f, this.mScrollOffset[1]);
                this.mNestedYOffset += this.mScrollOffset[1];
            }
            rawDeltaY = rawDeltaY3;
            scrollOffsetCorrection = scrollOffsetCorrection2;
            incrementalDeltaY = incrementalDeltaY7;
        }
        int deltaY = rawDeltaY;
        int lastYCorrection = 0;
        if (this.mTouchMode == 3) {
            if (this.mScrollStrictSpan == null) {
                this.mScrollStrictSpan = StrictMode.enterCriticalSpan("AbsListView-scroll");
            }
            if (y != this.mLastY) {
                if ((this.mGroupFlags & 524288) == 0 && Math.abs(rawDeltaY) > this.mTouchSlop && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                if (this.mMotionPosition >= 0) {
                    motionIndex = this.mMotionPosition - this.mFirstPosition;
                } else {
                    int motionIndex2 = getChildCount();
                    motionIndex = motionIndex2 / 2;
                }
                View motionView = getChildAt(motionIndex);
                if (motionView == null) {
                    motionViewPrevTop = 0;
                } else {
                    int motionViewPrevTop2 = motionView.getTop();
                    motionViewPrevTop = motionViewPrevTop2;
                }
                if (incrementalDeltaY == 0) {
                    atEdge = false;
                } else {
                    boolean atEdge2 = trackMotionScroll(deltaY, incrementalDeltaY);
                    atEdge = atEdge2;
                }
                View motionView2 = getChildAt(motionIndex);
                if (motionView2 != null) {
                    int motionViewRealTop = motionView2.getTop();
                    if (atEdge) {
                        int overscroll2 = (-incrementalDeltaY) - (motionViewRealTop - motionViewPrevTop);
                        if (dispatchNestedScroll(0, overscroll2 - incrementalDeltaY, 0, overscroll2, this.mScrollOffset)) {
                            lastYCorrection = 0 - this.mScrollOffset[1];
                            if (vtev != null) {
                                vtev.offsetLocation(0.0f, this.mScrollOffset[1]);
                                this.mNestedYOffset += this.mScrollOffset[1];
                            }
                            incrementalDeltaY5 = incrementalDeltaY;
                        } else {
                            if (this.mEnableSpringEffect) {
                                overscroll = overscroll2;
                                iReviseOverScrollByTouch = reviseOverScrollByTouch(overscroll);
                            } else {
                                overscroll = overscroll2;
                                iReviseOverScrollByTouch = overscroll;
                            }
                            int overscroll3 = overscroll;
                            int incrementalDeltaY8 = incrementalDeltaY;
                            boolean atOverscrollEdge = overScrollBy(0, iReviseOverScrollByTouch, 0, this.mScrollY, 0, 0, 0, this.mOverscrollDistance, true);
                            if (atOverscrollEdge && this.mVelocityTracker != null) {
                                this.mVelocityTracker.clear();
                            }
                            int overscrollMode = getOverScrollMode();
                            if (overscrollMode == 0 || (overscrollMode == 1 && !contentFits())) {
                                if (!atOverscrollEdge) {
                                    this.mDirection = 0;
                                    this.mTouchMode = 5;
                                }
                                incrementalDeltaY5 = incrementalDeltaY8;
                                if (incrementalDeltaY5 > 0) {
                                    this.mEdgeGlowTop.onPullDistance((-overscroll3) / getHeight(), x / getWidth());
                                    if (!this.mEdgeGlowBottom.isFinished()) {
                                        this.mEdgeGlowBottom.onRelease();
                                    }
                                    invalidateEdgeEffects();
                                } else if (incrementalDeltaY5 < 0) {
                                    this.mEdgeGlowBottom.onPullDistance(overscroll3 / getHeight(), 1.0f - (x / getWidth()));
                                    if (!this.mEdgeGlowTop.isFinished()) {
                                        this.mEdgeGlowTop.onRelease();
                                    }
                                    invalidateEdgeEffects();
                                }
                            } else {
                                incrementalDeltaY5 = incrementalDeltaY8;
                            }
                        }
                    } else {
                        incrementalDeltaY5 = incrementalDeltaY;
                    }
                    this.mMotionY = y + lastYCorrection + scrollOffsetCorrection;
                } else {
                    incrementalDeltaY5 = incrementalDeltaY;
                }
                this.mLastY = y + lastYCorrection + scrollOffsetCorrection;
                return;
            }
            incrementalDeltaY2 = incrementalDeltaY;
        } else {
            incrementalDeltaY2 = incrementalDeltaY;
            if (this.mTouchMode == 5 && y != this.mLastY) {
                int oldScroll = this.mScrollY;
                int newScroll = oldScroll - incrementalDeltaY2;
                int newDirection2 = y > this.mLastY ? 1 : -1;
                if (this.mDirection == 0) {
                    this.mDirection = newDirection2;
                }
                int overScrollDistance2 = -incrementalDeltaY2;
                if ((newScroll < 0 && oldScroll >= 0) || (newScroll > 0 && oldScroll <= 0)) {
                    int overScrollDistance3 = -oldScroll;
                    overScrollDistance = overScrollDistance3;
                    incrementalDeltaY3 = incrementalDeltaY2 + overScrollDistance3;
                } else {
                    overScrollDistance = overScrollDistance2;
                    incrementalDeltaY3 = 0;
                }
                if (overScrollDistance != 0) {
                    incrementalDeltaY4 = incrementalDeltaY3;
                    int overScrollDistance4 = overScrollDistance;
                    newDirection = newDirection2;
                    overScrollBy(0, this.mEnableSpringEffect ? reviseOverScrollByTouch(overScrollDistance) : overScrollDistance, 0, this.mScrollY, 0, 0, 0, this.mOverscrollDistance, true);
                    int overscrollMode2 = getOverScrollMode();
                    if (overscrollMode2 == 0 || (overscrollMode2 == 1 && !contentFits())) {
                        if (rawDeltaY > 0) {
                            this.mEdgeGlowTop.onPullDistance(overScrollDistance4 / getHeight(), x / getWidth());
                            if (!this.mEdgeGlowBottom.isFinished()) {
                                this.mEdgeGlowBottom.onRelease();
                            }
                            invalidateEdgeEffects();
                        } else if (rawDeltaY < 0) {
                            this.mEdgeGlowBottom.onPullDistance((-overScrollDistance4) / getHeight(), 1.0f - (x / getWidth()));
                            if (!this.mEdgeGlowTop.isFinished()) {
                                this.mEdgeGlowTop.onRelease();
                            }
                            invalidateEdgeEffects();
                        }
                    }
                } else {
                    incrementalDeltaY4 = incrementalDeltaY3;
                    newDirection = newDirection2;
                }
                if (incrementalDeltaY4 != 0) {
                    if (this.mScrollY != 0) {
                        this.mScrollY = 0;
                        invalidateParentIfNeeded();
                    }
                    trackMotionScroll(incrementalDeltaY4, incrementalDeltaY4);
                    this.mTouchMode = 3;
                    int motionPosition = findClosestMotionRow(y);
                    this.mMotionCorrection = 0;
                    View motionView3 = getChildAt(motionPosition - this.mFirstPosition);
                    this.mMotionViewOriginalTop = motionView3 != null ? motionView3.getTop() : 0;
                    this.mMotionY = y + scrollOffsetCorrection;
                    this.mMotionPosition = motionPosition;
                }
                this.mLastY = y + 0 + scrollOffsetCorrection;
                this.mDirection = newDirection;
            }
        }
    }

    private int releaseGlow(int deltaY, int x) {
        float consumed = 0.0f;
        if (this.mEdgeGlowTop.getDistance() != 0.0f) {
            if (canScrollUp()) {
                this.mEdgeGlowTop.onRelease();
            } else {
                consumed = this.mEdgeGlowTop.onPullDistance(deltaY / getHeight(), x / getWidth());
            }
            invalidateEdgeEffects();
        } else if (this.mEdgeGlowBottom.getDistance() != 0.0f) {
            if (canScrollDown()) {
                this.mEdgeGlowBottom.onRelease();
            } else {
                consumed = -this.mEdgeGlowBottom.onPullDistance((-deltaY) / getHeight(), 1.0f - (x / getWidth()));
            }
            invalidateEdgeEffects();
        }
        int pixelsConsumed = Math.round(getHeight() * consumed);
        return deltaY - pixelsConsumed;
    }

    private boolean doesTouchStopStretch() {
        if (this.mEnableSpringEffect) {
            return false;
        }
        return ((this.mEdgeGlowBottom.getDistance() == 0.0f || canScrollDown()) && (this.mEdgeGlowTop.getDistance() == 0.0f || canScrollUp())) ? false : true;
    }

    private void invalidateEdgeEffects() {
        if (getOverScrollMode() == 2) {
            return;
        }
        lambda$onDrawScrollBars$5();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public void onTouchModeChanged(boolean isInTouchMode) {
        if (isInTouchMode) {
            hideSelector();
            if (getHeight() > 0 && getChildCount() > 0) {
                layoutChildren();
            }
            updateSelectorState();
            return;
        }
        int touchMode = this.mTouchMode;
        if (touchMode == 5 || touchMode == 6) {
            if (this.mFlingRunnable != null) {
                this.mFlingRunnable.endFling();
            }
            if (this.mPositionScroller != null) {
                this.mPositionScroller.stop();
            }
            if (this.mScrollY != 0) {
                this.mScrollY = 0;
                invalidateParentCaches();
                finishGlows();
                lambda$onDrawScrollBars$5();
            }
        }
    }

    @Override // android.view.View
    protected boolean handleScrollBarDragging(MotionEvent event) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (this.mScrollTopBack) {
            this.mScrollTopBack = false;
            setSpringEffect(this.mEnableSpringEffectBack);
        }
        if (!isEnabled()) {
            return isClickable() || isLongClickable();
        }
        if (this.mPositionScroller != null) {
            this.mPositionScroller.stop();
        }
        if (this.mIsDetaching || !isAttachedToWindow()) {
            return false;
        }
        startNestedScroll(2);
        if (this.mFastScroll != null && this.mFastScroll.onTouchEvent(ev)) {
            return true;
        }
        initVelocityTrackerIfNotExists();
        MotionEvent vtev = MotionEvent.obtain(ev);
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
        }
        vtev.offsetLocation(0.0f, this.mNestedYOffset);
        switch (actionMasked) {
            case 0:
                if (this.mVivoAbsListView != null) {
                    this.mVivoAbsListView.perfBoost(getContext().getPackageName());
                }
                onTouchDown(ev);
                break;
            case 1:
                onTouchUp(ev);
                break;
            case 2:
                onTouchMove(ev, vtev);
                break;
            case 3:
                onTouchCancel();
                break;
            case 5:
                int index = ev.getActionIndex();
                int id = ev.getPointerId(index);
                int x = (int) ev.getX(index);
                int y = (int) ev.getY(index);
                this.mMotionCorrection = 0;
                this.mActivePointerId = id;
                this.mMotionX = x;
                this.mMotionY = y;
                int motionPosition = pointToPosition(x, y);
                if (motionPosition >= 0) {
                    View child = getChildAt(motionPosition - this.mFirstPosition);
                    this.mMotionViewOriginalTop = child.getTop();
                    this.mMotionPosition = motionPosition;
                }
                this.mLastY = y;
                break;
            case 6:
                onSecondaryPointerUp(ev);
                int x2 = this.mMotionX;
                int y2 = this.mMotionY;
                int motionPosition2 = pointToPosition(x2, y2);
                if (motionPosition2 >= 0) {
                    View child2 = getChildAt(motionPosition2 - this.mFirstPosition);
                    this.mMotionViewOriginalTop = child2.getTop();
                    this.mMotionPosition = motionPosition2;
                }
                this.mLastY = y2;
                break;
        }
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.addMovement(vtev);
        }
        vtev.recycle();
        return true;
    }

    private void onTouchDown(MotionEvent ev) {
        this.mHasPerformedLongPress = false;
        this.mActivePointerId = ev.getPointerId(0);
        hideSelector();
        boolean temporaryValue = true;
        if (this.mTouchMode == 6) {
            if (!this.isTierOS && this.isVivoRomStyle && VivoThemeUtil.isVigourTheme(getContext())) {
                if (this.mEnableSpringEffect && getLastVisiblePosition() != getCount() - 1 && getFirstVisiblePosition() != 0) {
                    setSpringEffect(false);
                    this.mAnimationStateChanged = true;
                } else {
                    setSpringEffect(true);
                }
            }
            if (this.mFlingRunnable != null) {
                this.mFlingRunnable.endFling();
            }
            if (this.mPositionScroller != null) {
                this.mPositionScroller.stop();
            }
            this.mTouchMode = 5;
            this.mMotionX = (int) ev.getX();
            this.mMotionY = (int) ev.getY();
            this.mLastY = this.mMotionY;
            this.mMotionCorrection = 0;
            this.mDirection = 0;
            stopEdgeGlowRecede(ev.getX());
        } else {
            if (!this.isTierOS && this.isVivoRomStyle && VivoThemeUtil.isVigourTheme(getContext()) && this.mAnimationStateChanged) {
                this.mAnimationStateChanged = false;
                setSpringEffect(true);
            }
            int x = (int) ev.getX();
            int y = (int) ev.getY();
            int motionPosition = pointToPosition(x, y);
            InputMethodManager imm = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (this.isFosAndVos2 && this.isVivoRomStyle && imm != null && this.mHoldingModeEnabled) {
                imm.hideSoftInputFromWindow(getWindowToken(), 0);
            }
            if (!this.mDataChanged) {
                if (this.mTouchMode == 4) {
                    createScrollingCache();
                    this.mTouchMode = 3;
                    this.mMotionCorrection = 0;
                    motionPosition = findMotionRow(y);
                    if (this.mFlingRunnable != null) {
                        this.mFlingRunnable.flywheelTouch();
                    }
                    stopEdgeGlowRecede(x);
                } else {
                    if (this.isFosAndVos2 && this.isVivoRomStyle) {
                        if ((motionPosition < 0 || !getAdapter().isEnabled(motionPosition)) && !this.mHoldingModeEnabled) {
                            temporaryValue = false;
                        }
                    } else if (motionPosition < 0 || !getAdapter().isEnabled(motionPosition)) {
                        temporaryValue = false;
                    }
                    if (temporaryValue) {
                        this.mTouchMode = 0;
                        if (this.isFosAndVos2 && this.isVivoRomStyle) {
                            this.mMotionPosition = motionPosition;
                        }
                        if (this.mPendingCheckForTap == null) {
                            this.mPendingCheckForTap = new CheckForTap();
                        }
                        this.mPendingCheckForTap.x = ev.getX();
                        this.mPendingCheckForTap.y = ev.getY();
                        postDelayed(this.mPendingCheckForTap, ViewConfiguration.getTapTimeout());
                    }
                }
            }
            if (motionPosition >= 0) {
                View v = getChildAt(motionPosition - this.mFirstPosition);
                this.mMotionViewOriginalTop = v.getTop();
            }
            this.mMotionX = x;
            this.mMotionY = y;
            this.mMotionPosition = motionPosition;
            this.mLastY = Integer.MIN_VALUE;
        }
        this.mScrollingClickPostion = pointToPosition((int) ev.getX(), (int) ev.getY());
        this.mLastDownRawX = ev.getRawX();
        this.mLastDownRawY = ev.getRawY();
        if (this.mTouchMode == 0 && this.mMotionPosition != -1 && performButtonActionOnTouchDown(ev)) {
            removeCallbacks(this.mPendingCheckForTap);
        }
    }

    private void stopEdgeGlowRecede(float x) {
        if (this.mEnableSpringEffect) {
            return;
        }
        if (this.mEdgeGlowTop.getDistance() != 0.0f) {
            this.mEdgeGlowTop.onPullDistance(0.0f, x / getWidth());
        }
        if (this.mEdgeGlowBottom.getDistance() != 0.0f) {
            this.mEdgeGlowBottom.onPullDistance(0.0f, x / getWidth());
        }
    }

    private void onTouchMove(MotionEvent ev, MotionEvent vtev) {
        if (this.mHasPerformedLongPress) {
        }
        int pointerIndex = ev.findPointerIndex(this.mActivePointerId);
        if (pointerIndex == -1) {
            pointerIndex = 0;
            this.mActivePointerId = ev.getPointerId(0);
        }
        if (this.mDataChanged) {
            layoutChildren();
        }
        int y = (int) ev.getY(pointerIndex);
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode && this.mScrollY >= HOLD_TOLERANCE - HOLD_THRESHOLD) {
            this.mHoldingMode = false;
        }
        switch (this.mTouchMode) {
            case 0:
            case 1:
            case 2:
                if (!startScrollIfNeeded((int) ev.getX(pointerIndex), y, vtev)) {
                    View motionView = getChildAt(this.mMotionPosition - this.mFirstPosition);
                    float x = ev.getX(pointerIndex);
                    if (!pointInView(x, y, this.mTouchSlop)) {
                        setPressed(false);
                        if (motionView != null) {
                            motionView.setPressed(false);
                        }
                        removeCallbacks(this.mTouchMode == 0 ? this.mPendingCheckForTap : this.mPendingCheckForLongPress);
                        this.mTouchMode = 2;
                        updateSelectorState();
                        break;
                    } else if (motionView != null) {
                        float[] point = this.mTmpPoint;
                        point[0] = x;
                        point[1] = y;
                        transformPointToViewLocal(point, motionView);
                        motionView.drawableHotspotChanged(point[0], point[1]);
                        break;
                    }
                }
                break;
            case 3:
            case 5:
                scrollIfNeeded((int) ev.getX(pointerIndex), y, vtev);
                break;
        }
    }

    private void onTouchUp(MotionEvent ev) {
        Runnable runnable;
        switch (this.mTouchMode) {
            case 0:
            case 1:
            case 2:
                int childCount = this.mMotionPosition;
                View child = getChildAt(childCount - this.mFirstPosition);
                if (child != null) {
                    if (this.mTouchMode != 0) {
                        child.setPressed(false);
                    }
                    float x = ev.getX();
                    boolean inList = x > ((float) this.mListPadding.left) && x < ((float) (getWidth() - this.mListPadding.right));
                    if (inList && !child.hasExplicitFocusable()) {
                        if (this.mPerformClick == null) {
                            this.mPerformClick = new PerformClick();
                        }
                        PerformClick performClick = this.mPerformClick;
                        performClick.mClickMotionPosition = childCount;
                        performClick.rememberWindowAttachCount();
                        this.mResurrectToPosition = childCount;
                        if (this.mTouchMode == 0 || this.mTouchMode == 1) {
                            if (this.mTouchMode != 0) {
                                runnable = this.mPendingCheckForLongPress;
                            } else {
                                runnable = this.mPendingCheckForTap;
                            }
                            removeCallbacks(runnable);
                            this.mLayoutMode = 0;
                            if (!this.mDataChanged && this.mAdapter.isEnabled(childCount)) {
                                this.mTouchMode = 1;
                                setSelectedPositionInt(this.mMotionPosition);
                                layoutChildren();
                                child.setPressed(true);
                                positionSelector(this.mMotionPosition, child);
                                setPressed(true);
                                if (this.mSelector != null) {
                                    Drawable d = this.mSelector.getCurrent();
                                    if (d != null && (d instanceof TransitionDrawable)) {
                                        ((TransitionDrawable) d).resetTransition();
                                    }
                                    this.mSelector.setHotspot(x, ev.getY());
                                }
                                if (this.mTouchModeReset != null) {
                                    removeCallbacks(this.mTouchModeReset);
                                }
                                this.mTouchModeReset = new Runnable() { // from class: android.widget.AbsListView.3
                                    final /* synthetic */ View val$child;
                                    final /* synthetic */ PerformClick val$performClick;

                                    AnonymousClass3(View child2, PerformClick performClick2) {
                                        view = child2;
                                        performClick = performClick2;
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AbsListView.this.mTouchModeReset = null;
                                        AbsListView.this.mTouchMode = -1;
                                        view.setPressed(false);
                                        AbsListView.this.setPressed(false);
                                        if (!AbsListView.this.mDataChanged && !AbsListView.this.mIsDetaching && AbsListView.this.isAttachedToWindow()) {
                                            performClick.run();
                                        }
                                    }
                                };
                                if (this.isTierOS) {
                                    post(this.mTouchModeReset);
                                    return;
                                } else {
                                    postDelayed(this.mTouchModeReset, getPressDuration());
                                    return;
                                }
                            }
                            this.mTouchMode = -1;
                            updateSelectorState();
                            return;
                        }
                        if (!this.mDataChanged && this.mAdapter.isEnabled(childCount)) {
                            performClick2.run();
                        }
                    }
                } else if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingMode && childCount == -1 && ev.getY() < HOLD_THRESHOLD) {
                    post(this.mSpringBackRunnable);
                }
                this.mTouchMode = -1;
                updateSelectorState();
                break;
            case 3:
                int childCount2 = getChildCount();
                if (childCount2 > 0) {
                    int firstChildTop = getChildAt(0).getTop();
                    int lastChildBottom = getChildAt(childCount2 - 1).getBottom();
                    int contentTop = this.mListPadding.top;
                    int contentBottom = getHeight() - this.mListPadding.bottom;
                    if (this.mFirstPosition == 0 && firstChildTop >= contentTop && this.mFirstPosition + childCount2 < this.mItemCount && lastChildBottom <= getHeight() - contentBottom) {
                        this.mTouchMode = -1;
                        reportScrollStateChange(0);
                        break;
                    } else {
                        VelocityTracker velocityTracker = this.mVelocityTracker;
                        velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                        int initialVelocity = (int) (velocityTracker.getYVelocity(this.mActivePointerId) * this.mVelocityScale);
                        boolean flingVelocity = Math.abs(initialVelocity) > this.mMinimumVelocity;
                        if (!this.mEnableSpringEffect && flingVelocity && !this.mEdgeGlowTop.isFinished()) {
                            if (shouldAbsorb(this.mEdgeGlowTop, initialVelocity)) {
                                this.mEdgeGlowTop.onAbsorb(initialVelocity);
                            } else {
                                if (this.mFlingRunnable == null) {
                                    this.mFlingRunnable = new FlingRunnable();
                                }
                                this.mFlingRunnable.start(-initialVelocity);
                            }
                        } else if (this.mEnableSpringEffect || !flingVelocity || this.mEdgeGlowBottom.isFinished()) {
                            if (flingVelocity && ((this.mFirstPosition != 0 || firstChildTop != contentTop - this.mOverscrollDistance) && (this.mFirstPosition + childCount2 != this.mItemCount || lastChildBottom != this.mOverscrollDistance + contentBottom))) {
                                if (!dispatchNestedPreFling(0.0f, -initialVelocity)) {
                                    if (this.mFlingRunnable == null) {
                                        this.mFlingRunnable = new FlingRunnable();
                                    }
                                    reportScrollStateChange(2);
                                    this.mFlingRunnable.start(-initialVelocity);
                                    dispatchNestedFling(0.0f, -initialVelocity, true);
                                } else {
                                    this.mTouchMode = -1;
                                    reportScrollStateChange(0);
                                }
                            } else {
                                this.mTouchMode = -1;
                                reportScrollStateChange(0);
                                if (this.mFlingRunnable != null) {
                                    this.mFlingRunnable.endFling();
                                }
                                if (this.mPositionScroller != null) {
                                    this.mPositionScroller.stop();
                                }
                                if (flingVelocity && !dispatchNestedPreFling(0.0f, -initialVelocity)) {
                                    dispatchNestedFling(0.0f, -initialVelocity, false);
                                }
                            }
                        } else if (shouldAbsorb(this.mEdgeGlowBottom, -initialVelocity)) {
                            this.mEdgeGlowBottom.onAbsorb(-initialVelocity);
                        } else {
                            if (this.mFlingRunnable == null) {
                                this.mFlingRunnable = new FlingRunnable();
                            }
                            this.mFlingRunnable.start(-initialVelocity);
                        }
                        performExClickIfNeed(ev);
                        break;
                    }
                } else {
                    this.mTouchMode = -1;
                    reportScrollStateChange(0);
                    break;
                }
                break;
            case 5:
                if (this.mFlingRunnable == null) {
                    this.mFlingRunnable = new FlingRunnable();
                }
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                velocityTracker2.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int initialVelocity2 = (int) velocityTracker2.getYVelocity(this.mActivePointerId);
                reportScrollStateChange(2);
                if (!this.isFosAndVos2 || !this.isVivoRomStyle) {
                    if (Math.abs(initialVelocity2) > this.mMinimumVelocity) {
                        this.mFlingRunnable.startOverfling(-initialVelocity2);
                    } else {
                        this.mFlingRunnable.startSpringback();
                    }
                } else {
                    if (this.mScrollY < HOLD_TOLERANCE - HOLD_THRESHOLD && !this.mHoldingMode && this.mHoldingModeEnabled) {
                        this.mHoldingMode = true;
                        this.mTouchMode = -1;
                        reportScrollStateChange(0);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    if (!this.mHoldingMode) {
                        if (Math.abs(initialVelocity2) > this.mMinimumVelocity && !this.mEnableSpringEffect) {
                            this.mFlingRunnable.startOverfling(-initialVelocity2);
                            if (this.mScrollY >= HOLD_TOLERANCE - HOLD_THRESHOLD && this.mHoldingModeEnabled) {
                                this.mFlingRunnable.startSpringback();
                            }
                        } else {
                            this.mFlingRunnable.startSpringback();
                        }
                    } else if (this.mScrollY >= HOLD_TOLERANCE - HOLD_THRESHOLD && this.mHoldingModeEnabled) {
                        post(this.mSpringBackRunnable);
                    } else if (this.mHoldingModeEnabled) {
                        if (!this.isTierOS && this.isVivoRomStyle && VivoThemeUtil.isVigourTheme(getContext()) && this.mAnimationStateChanged) {
                            this.mAnimationStateChanged = false;
                            setSpringEffect(true);
                        }
                        this.mTouchMode = -1;
                    }
                }
                performExClickIfNeed(ev);
                break;
        }
        if (!this.isTierOS && this.isVivoRomStyle && VivoThemeUtil.isVigourTheme(getContext()) && this.mAnimationStateChanged) {
            this.mAnimationStateChanged = false;
            setSpringEffect(true);
        }
        setPressed(false);
        if (shouldDisplayEdgeEffects()) {
            this.mEdgeGlowTop.onRelease();
            this.mEdgeGlowBottom.onRelease();
        }
        lambda$onDrawScrollBars$5();
        removeCallbacks(this.mPendingCheckForLongPress);
        recycleVelocityTracker();
        this.mActivePointerId = -1;
        if (this.mScrollStrictSpan != null) {
            this.mScrollStrictSpan.finish();
            this.mScrollStrictSpan = null;
        }
    }

    /* renamed from: android.widget.AbsListView$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ View val$child;
        final /* synthetic */ PerformClick val$performClick;

        AnonymousClass3(View child2, PerformClick performClick2) {
            view = child2;
            performClick = performClick2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.mTouchModeReset = null;
            AbsListView.this.mTouchMode = -1;
            view.setPressed(false);
            AbsListView.this.setPressed(false);
            if (!AbsListView.this.mDataChanged && !AbsListView.this.mIsDetaching && AbsListView.this.isAttachedToWindow()) {
                performClick.run();
            }
        }
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int velocity) {
        if (velocity > 0) {
            return true;
        }
        float distance = edgeEffect.getDistance() * getHeight();
        if (this.mFlingRunnable == null) {
            this.mFlingRunnable = new FlingRunnable();
        }
        float flingDistance = this.mFlingRunnable.getSplineFlingDistance(-velocity);
        return flingDistance < distance;
    }

    public int consumeFlingInStretch(int unconsumed) {
        if (unconsumed < 0 && this.mEdgeGlowTop != null && this.mEdgeGlowTop.getDistance() != 0.0f) {
            int size = getHeight();
            float deltaDistance = (unconsumed * FLING_DESTRETCH_FACTOR) / size;
            int consumed = Math.round((size / FLING_DESTRETCH_FACTOR) * this.mEdgeGlowTop.onPullDistance(deltaDistance, 0.5f));
            if (consumed != unconsumed) {
                this.mEdgeGlowTop.finish();
            }
            return unconsumed - consumed;
        }
        if (unconsumed > 0 && this.mEdgeGlowBottom != null && this.mEdgeGlowBottom.getDistance() != 0.0f) {
            int size2 = getHeight();
            float deltaDistance2 = ((-unconsumed) * FLING_DESTRETCH_FACTOR) / size2;
            int consumed2 = Math.round(((-size2) / FLING_DESTRETCH_FACTOR) * this.mEdgeGlowBottom.onPullDistance(deltaDistance2, 0.5f));
            if (consumed2 != unconsumed) {
                this.mEdgeGlowBottom.finish();
            }
            return unconsumed - consumed2;
        }
        return unconsumed;
    }

    private boolean shouldDisplayEdgeEffects() {
        return (getOverScrollMode() == 2 || this.mEnableSpringEffect) ? false : true;
    }

    private void onTouchCancel() {
        switch (this.mTouchMode) {
            case 5:
                if (this.mFlingRunnable == null) {
                    this.mFlingRunnable = new FlingRunnable();
                }
                this.mFlingRunnable.startSpringback();
                break;
            case 6:
                break;
            default:
                this.mTouchMode = -1;
                setPressed(false);
                View motionView = getChildAt(this.mMotionPosition - this.mFirstPosition);
                if (motionView != null) {
                    motionView.setPressed(false);
                }
                clearScrollingCache();
                removeCallbacks(this.mPendingCheckForLongPress);
                recycleVelocityTracker();
                break;
        }
        if (shouldDisplayEdgeEffects()) {
            this.mEdgeGlowTop.onRelease();
            this.mEdgeGlowBottom.onRelease();
        }
        this.mActivePointerId = -1;
    }

    @Override // android.view.View
    protected void onOverScrolled(int scrollX, int scrollY, boolean clampedX, boolean clampedY) {
        if (this.mScrollY != scrollY) {
            onScrollChanged(this.mScrollX, scrollY, this.mScrollX, this.mScrollY);
            this.mScrollY = scrollY;
            invalidateParentIfNeeded();
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent event) {
        int axis;
        int actionButton;
        switch (event.getAction()) {
            case 8:
                if (event.isFromSource(2)) {
                    axis = 9;
                } else if (event.isFromSource(4194304)) {
                    axis = 26;
                } else {
                    axis = -1;
                }
                float axisValue = axis == -1 ? 0.0f : event.getAxisValue(axis);
                int delta = Math.round(this.mVerticalScrollFactor * axisValue);
                if (delta != 0) {
                    int motionIndex = delta > 0 ? 0 : getChildCount() - 1;
                    int motionViewPrevTop = 0;
                    View motionView = getChildAt(motionIndex);
                    if (motionView != null) {
                        motionViewPrevTop = motionView.getTop();
                    }
                    int overscrollMode = getOverScrollMode();
                    if (!trackMotionScroll(delta, delta)) {
                        if (Flags.scrollFeedbackApi()) {
                            initHapticScrollFeedbackProviderIfNotExists();
                            this.mHapticScrollFeedbackProvider.onScrollProgress(event.getDeviceId(), event.getSource(), axis, delta);
                        }
                        initDifferentialFlingHelperIfNotExists();
                        this.mDifferentialMotionFlingHelper.onMotionEvent(event, axis);
                        return true;
                    }
                    if (!event.isFromSource(8194) && motionView != null && (overscrollMode == 0 || (overscrollMode == 1 && !contentFits()))) {
                        int motionViewRealTop = motionView.getTop();
                        float overscroll = (delta - (motionViewRealTop - motionViewPrevTop)) / getHeight();
                        boolean hitTopLimit = delta > 0;
                        if (Flags.scrollFeedbackApi()) {
                            initHapticScrollFeedbackProviderIfNotExists();
                            this.mHapticScrollFeedbackProvider.onScrollLimit(event.getDeviceId(), event.getSource(), axis, hitTopLimit);
                        }
                        if (hitTopLimit) {
                            this.mEdgeGlowTop.onPullDistance(overscroll, 0.5f);
                            this.mEdgeGlowTop.onRelease();
                        } else {
                            this.mEdgeGlowBottom.onPullDistance(-overscroll, 0.5f);
                            this.mEdgeGlowBottom.onRelease();
                        }
                        lambda$onDrawScrollBars$5();
                        return true;
                    }
                }
                break;
            case 11:
                if (event.isFromSource(2) && (((actionButton = event.getActionButton()) == 32 || actionButton == 2) && ((this.mTouchMode == 0 || this.mTouchMode == 1) && performStylusButtonPressAction(event)))) {
                    removeCallbacks(this.mPendingCheckForLongPress);
                    removeCallbacks(this.mPendingCheckForTap);
                    break;
                }
                break;
        }
        return super.onGenericMotionEvent(event);
    }

    public void fling(int velocityY) {
        if (this.mFlingRunnable == null) {
            this.mFlingRunnable = new FlingRunnable();
        }
        reportScrollStateChange(2);
        this.mFlingRunnable.start(velocityY);
    }

    @Override // android.view.View
    public void setOverScrollMode(int mode) {
        if (mode != 2) {
            if (this.mIsSystemApp) {
                VLog.d("abslistview", "setOverScrollMode:" + mode);
                this.isSetSpringOverScrollMode = true;
                setSpringEffect(true);
                setEdgeEffect(false);
            }
        } else if (this.mIsSystemApp) {
            this.isSetSpringOverScrollMode = true;
            setSpringEffect(false);
            setEdgeEffect(true);
        }
        super.setOverScrollMode(mode);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int nestedScrollAxes) {
        return (nestedScrollAxes & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int axes) {
        super.onNestedScrollAccepted(child, target, axes);
        startNestedScroll(2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed) {
        int myUnconsumed;
        int myConsumed;
        int motionIndex = getChildCount() / 2;
        View motionView = getChildAt(motionIndex);
        int oldTop = motionView != null ? motionView.getTop() : 0;
        if (motionView == null || trackMotionScroll(-dyUnconsumed, -dyUnconsumed)) {
            if (motionView == null) {
                myUnconsumed = dyUnconsumed;
                myConsumed = 0;
            } else {
                int myConsumed2 = motionView.getTop() - oldTop;
                int myUnconsumed2 = dyUnconsumed - myConsumed2;
                myUnconsumed = myUnconsumed2;
                myConsumed = myConsumed2;
            }
            dispatchNestedScroll(0, myConsumed, 0, myUnconsumed, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        int childCount = getChildCount();
        if (!consumed && childCount > 0 && canScrollList((int) velocityY) && Math.abs(velocityY) > this.mMinimumVelocity) {
            reportScrollStateChange(2);
            if (this.mFlingRunnable == null) {
                this.mFlingRunnable = new FlingRunnable();
            }
            if (!dispatchNestedPreFling(0.0f, velocityY)) {
                this.mFlingRunnable.start((int) velocityY);
                return true;
            }
            return true;
        }
        return dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int width;
        int height;
        int translateX;
        int translateY;
        super.draw(canvas);
        if (shouldDisplayEdgeEffects()) {
            int scrollY = this.mScrollY;
            boolean clipToPadding = getClipToPadding();
            if (clipToPadding) {
                width = (getWidth() - this.mPaddingLeft) - this.mPaddingRight;
                height = (getHeight() - this.mPaddingTop) - this.mPaddingBottom;
                translateX = this.mPaddingLeft;
                translateY = this.mPaddingTop;
            } else {
                width = getWidth();
                height = getHeight();
                translateX = 0;
                translateY = 0;
            }
            this.mEdgeGlowTop.setSize(width, height);
            this.mEdgeGlowBottom.setSize(width, height);
            if (!this.mEdgeGlowTop.isFinished()) {
                int restoreCount = canvas.save();
                canvas.clipRect(translateX, translateY, translateX + width, this.mEdgeGlowTop.getMaxHeight() + translateY);
                int edgeY = Math.min(0, this.mFirstPositionDistanceGuess + scrollY) + translateY;
                canvas.translate(translateX, edgeY);
                if (this.mEdgeGlowTop.draw(canvas)) {
                    invalidateEdgeEffects();
                }
                canvas.restoreToCount(restoreCount);
            }
            if (!this.mEdgeGlowBottom.isFinished()) {
                int restoreCount2 = canvas.save();
                canvas.clipRect(translateX, (translateY + height) - this.mEdgeGlowBottom.getMaxHeight(), translateX + width, translateY + height);
                int edgeX = (-width) + translateX;
                int edgeY2 = Math.max(getHeight(), this.mLastPositionDistanceGuess + scrollY) - (clipToPadding ? this.mPaddingBottom : 0);
                canvas.translate(edgeX, edgeY2);
                canvas.rotate(180.0f, width, 0.0f);
                if (this.mEdgeGlowBottom.draw(canvas)) {
                    invalidateEdgeEffects();
                }
                canvas.restoreToCount(restoreCount2);
            }
        }
        if (this.isFosAndVos2 && this.isVivoRomStyle && this.mHoldingModeEnabled) {
            drawHoldText(canvas);
        }
    }

    private void initOrResetVelocityTracker() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            this.mVelocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initDifferentialFlingHelperIfNotExists() {
        if (this.mDifferentialMotionFlingHelper == null) {
            this.mDifferentialMotionFlingHelper = new DifferentialMotionFlingHelper(this.mContext, new DifferentialFlingTarget());
        }
    }

    private void initHapticScrollFeedbackProviderIfNotExists() {
        if (this.mHapticScrollFeedbackProvider == null) {
            this.mHapticScrollFeedbackProvider = new HapticScrollFeedbackProvider(this);
        }
    }

    private void recycleVelocityTracker() {
        if (this.mVelocityTracker != null) {
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        if (disallowIntercept) {
            recycleVelocityTracker();
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent event) {
        if (this.mFastScroll != null && this.mFastScroll.onInterceptHoverEvent(event)) {
            return true;
        }
        return super.onInterceptHoverEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent event, int pointerIndex) {
        PointerIcon pointerIcon;
        if (this.mFastScroll != null && event.isFromSource(8194) && (pointerIcon = this.mFastScroll.onResolvePointerIcon(event, pointerIndex)) != null) {
            return pointerIcon;
        }
        return super.onResolvePointerIcon(event, pointerIndex);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0107 A[FALL_THROUGH, RETURN] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.widget.AbsListView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    private void onSecondaryPointerUp(MotionEvent ev) {
        int pointerIndex = (ev.getAction() & 65280) >> 8;
        int pointerId = ev.getPointerId(pointerIndex);
        if (pointerId == this.mActivePointerId) {
            int newPointerIndex = pointerIndex == 0 ? 1 : 0;
            this.mMotionX = (int) ev.getX(newPointerIndex);
            this.mMotionY = (int) ev.getY(newPointerIndex);
            this.mMotionCorrection = 0;
            this.mActivePointerId = ev.getPointerId(newPointerIndex);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> views) {
        int count = getChildCount();
        int firstPosition = this.mFirstPosition;
        ListAdapter adapter = this.mAdapter;
        if (adapter == null) {
            return;
        }
        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            if (adapter.isEnabled(firstPosition + i)) {
                views.add(child);
            }
            child.addTouchables(views);
        }
    }

    void reportScrollStateChange(int newState) {
        if (newState != this.mLastScrollState && this.mOnScrollListener != null) {
            this.mLastScrollState = newState;
            this.mOnScrollListener.onScrollStateChanged(this, newState);
        }
        if (newState == 0 || newState == 2) {
            this.mReportChildrenToContentCaptureOnNextUpdate = true;
        }
    }

    private class FlingRunnable implements Runnable {
        private static final int FLYWHEEL_TIMEOUT = 40;
        private int mLastFlingY;
        private final OverScroller mScroller;
        private boolean mSuppressIdleStateChangeCall;
        private boolean mEadgeReached = false;
        public int mInitialVelocity = 0;
        private final Runnable mCheckFlywheel = new Runnable() { // from class: android.widget.AbsListView.FlingRunnable.1
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int activeId = AbsListView.this.mActivePointerId;
                VelocityTracker vt = AbsListView.this.mVelocityTracker;
                OverScroller scroller = FlingRunnable.this.mScroller;
                if (vt == null || activeId == -1) {
                    return;
                }
                vt.computeCurrentVelocity(1000, AbsListView.this.mMaximumVelocity);
                float yvel = -vt.getYVelocity(activeId);
                if (!AbsListView.this.mEnableSpringEffect && Math.abs(yvel) >= AbsListView.this.mMinimumVelocity && scroller.isScrollingInDirection(0.0f, yvel)) {
                    AbsListView.this.postDelayed(this, 40L);
                    return;
                }
                FlingRunnable.this.endFling();
                AbsListView.this.mTouchMode = 3;
                AbsListView.this.reportScrollStateChange(1);
            }
        };

        /* renamed from: android.widget.AbsListView$FlingRunnable$1 */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int activeId = AbsListView.this.mActivePointerId;
                VelocityTracker vt = AbsListView.this.mVelocityTracker;
                OverScroller scroller = FlingRunnable.this.mScroller;
                if (vt == null || activeId == -1) {
                    return;
                }
                vt.computeCurrentVelocity(1000, AbsListView.this.mMaximumVelocity);
                float yvel = -vt.getYVelocity(activeId);
                if (!AbsListView.this.mEnableSpringEffect && Math.abs(yvel) >= AbsListView.this.mMinimumVelocity && scroller.isScrollingInDirection(0.0f, yvel)) {
                    AbsListView.this.postDelayed(this, 40L);
                    return;
                }
                FlingRunnable.this.endFling();
                AbsListView.this.mTouchMode = 3;
                AbsListView.this.reportScrollStateChange(1);
            }
        }

        FlingRunnable() {
            this.mScroller = new OverScroller(AbsListView.this.getContext());
            VLog.d(AbsListView.TAG, "setSpringEffect:" + AbsListView.this.mEnableSpringEffect);
            this.mScroller.setSpringEffect(AbsListView.this.getContext(), AbsListView.this.mEnableSpringEffect);
        }

        float getSplineFlingDistance(int velocity) {
            return (float) this.mScroller.getSplineFlingDistance(velocity);
        }

        void start(int initialVelocity) {
            this.mInitialVelocity = initialVelocity;
            int initialY = initialVelocity < 0 ? Integer.MAX_VALUE : 0;
            this.mLastFlingY = initialY;
            this.mScroller.setInterpolator(null);
            this.mScroller.fling(0, initialY, 0, initialVelocity, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
            AbsListView.this.mTouchMode = 4;
            this.mSuppressIdleStateChangeCall = false;
            if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle) {
                AbsListView.this.removeCallbacks(this);
            }
            AbsListView.this.postOnAnimation(this);
            if (AbsListView.this.mFlingStrictSpan == null) {
                AbsListView.this.mFlingStrictSpan = StrictMode.enterCriticalSpan("AbsListView-fling");
            }
        }

        void startSpringback() {
            this.mSuppressIdleStateChangeCall = false;
            if (this.mScroller.springBack(0, AbsListView.this.mScrollY, 0, 0, 0, 0)) {
                AbsListView.this.mTouchMode = 6;
                AbsListView.this.lambda$onDrawScrollBars$5();
                if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle) {
                    AbsListView.this.removeCallbacks(this);
                }
                AbsListView.this.postOnAnimation(this);
                return;
            }
            AbsListView.this.mTouchMode = -1;
            AbsListView.this.reportScrollStateChange(0);
        }

        void startOverfling(int initialVelocity) {
            this.mScroller.setInterpolator(null);
            this.mScroller.fling(0, AbsListView.this.mScrollY, 0, initialVelocity, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, AbsListView.this.getHeight());
            AbsListView.this.mTouchMode = 6;
            this.mSuppressIdleStateChangeCall = false;
            AbsListView.this.lambda$onDrawScrollBars$5();
            if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle) {
                AbsListView.this.removeCallbacks(this);
            }
            AbsListView.this.postOnAnimation(this);
        }

        void edgeReached(int delta) {
            this.mScroller.notifyVerticalEdgeReached(AbsListView.this.mScrollY, 0, AbsListView.this.mOverflingDistance);
            int overscrollMode = AbsListView.this.getOverScrollMode();
            if (overscrollMode == 0 || (overscrollMode == 1 && !AbsListView.this.contentFits())) {
                AbsListView.this.mTouchMode = 6;
                this.mEadgeReached = true;
                int vel = (int) this.mScroller.getCurrVelocity();
                if (delta > 0) {
                    AbsListView.this.mEdgeGlowTop.onAbsorb(vel);
                } else {
                    AbsListView.this.mEdgeGlowBottom.onAbsorb(vel);
                }
            } else {
                AbsListView.this.mTouchMode = -1;
                if (AbsListView.this.mPositionScroller != null) {
                    AbsListView.this.mPositionScroller.stop();
                }
            }
            AbsListView.this.lambda$onDrawScrollBars$5();
            if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle) {
                AbsListView.this.removeCallbacks(this);
            }
            AbsListView.this.postOnAnimation(this);
        }

        void startScroll(int distance, int duration, boolean linear, boolean suppressEndFlingStateChangeCall) {
            int initialY = distance < 0 ? Integer.MAX_VALUE : 0;
            this.mLastFlingY = initialY;
            if (AbsListView.this.mScrollTopBack) {
                this.mScroller.setInterpolator(new PathInterpolator(0.2f, 0.9f, 0.1f, 1.0f));
            } else {
                this.mScroller.setInterpolator(linear ? AbsListView.sLinearInterpolator : null);
            }
            this.mScroller.startScroll(0, initialY, 0, distance, duration);
            AbsListView.this.mTouchMode = 4;
            this.mSuppressIdleStateChangeCall = suppressEndFlingStateChangeCall;
            if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle) {
                AbsListView.this.removeCallbacks(this);
            }
            AbsListView.this.postOnAnimation(this);
        }

        void endFling() {
            AbsListView.this.mTouchMode = -1;
            AbsListView.this.removeCallbacks(this);
            AbsListView.this.removeCallbacks(this.mCheckFlywheel);
            if (!this.mSuppressIdleStateChangeCall) {
                AbsListView.this.reportScrollStateChange(0);
            }
            AbsListView.this.clearScrollingCache();
            this.mScroller.abortAnimation();
            if (AbsListView.this.mFlingStrictSpan != null) {
                AbsListView.this.mFlingStrictSpan.finish();
                AbsListView.this.mFlingStrictSpan = null;
            }
            if (AbsListView.this.mScrollTopBack) {
                AbsListView.this.mScrollTopBack = false;
                AbsListView.this.setSpringEffect(AbsListView.this.mEnableSpringEffectBack);
            }
        }

        void flywheelTouch() {
            AbsListView.this.postDelayed(this.mCheckFlywheel, 40L);
        }

        @Override // java.lang.Runnable
        public void run() {
            int delta;
            boolean crossUp;
            AbsListView.this.mScrollSpeed = Math.abs(this.mScroller.getCurrVelocity());
            switch (AbsListView.this.mTouchMode) {
                case 3:
                    if (this.mScroller.isFinished()) {
                        return;
                    }
                    break;
                case 4:
                    break;
                case 5:
                default:
                    endFling();
                    return;
                case 6:
                    OverScroller scroller = this.mScroller;
                    if (scroller.computeScrollOffset()) {
                        int scrollY = AbsListView.this.mScrollY;
                        int currY = scroller.getCurrY();
                        int deltaY = currY - scrollY;
                        if (AbsListView.this.overScrollBy(0, deltaY, 0, scrollY, 0, 0, 0, (!AbsListView.this.mEnableSpringEffect || Math.abs(scrollY) <= AbsListView.this.mOverflingDistance) ? AbsListView.this.mOverflingDistance : AbsListView.this.mOverscrollDistance, false)) {
                            boolean crossDown = scrollY <= 0 && currY > 0;
                            crossUp = scrollY >= 0 && currY < 0;
                            if (crossDown || crossUp) {
                                int velocity = (int) scroller.getCurrVelocity();
                                if (crossUp) {
                                    velocity = -velocity;
                                }
                                if (AbsListView.this.mEnableSpringEffect && (!AbsListView.this.isVivoRomStyle || !this.mEadgeReached)) {
                                    scroller.abortAnimation();
                                    start(velocity);
                                }
                            } else {
                                startSpringback();
                            }
                        } else {
                            AbsListView.this.lambda$onDrawScrollBars$5();
                            AbsListView.this.postOnAnimation(this);
                        }
                        if (Flags.viewVelocityApi()) {
                            AbsListView.this.setFrameContentVelocity(Math.abs(this.mScroller.getCurrVelocity()));
                            return;
                        }
                        return;
                    }
                    this.mEadgeReached = false;
                    if (AbsListView.this.mEnableSpringEffect && AbsListView.this.isVivoRomStyle && AbsListView.this.mScrollY != 0) {
                        startSpringback();
                        return;
                    } else {
                        endFling();
                        return;
                    }
            }
            if (AbsListView.this.mDataChanged) {
                AbsListView.this.layoutChildren();
            }
            if (AbsListView.this.mItemCount == 0 || AbsListView.this.getChildCount() == 0) {
                AbsListView.this.mEdgeGlowBottom.onRelease();
                AbsListView.this.mEdgeGlowTop.onRelease();
                endFling();
                return;
            }
            OverScroller scroller2 = this.mScroller;
            boolean more = scroller2.computeScrollOffset();
            int y = scroller2.getCurrY();
            if (Flags.viewVelocityApi()) {
                AbsListView.this.setFrameContentVelocity(Math.abs(this.mScroller.getCurrVelocity()));
            }
            int delta2 = AbsListView.this.consumeFlingInStretch(this.mLastFlingY - y);
            if (delta2 > 0) {
                AbsListView.this.mMotionPosition = AbsListView.this.mFirstPosition;
                View firstView = AbsListView.this.getChildAt(0);
                AbsListView.this.mMotionViewOriginalTop = firstView.getTop();
                delta = Math.min(((AbsListView.this.getHeight() - AbsListView.this.mPaddingBottom) - AbsListView.this.mPaddingTop) - 1, delta2);
            } else {
                int offsetToLast = AbsListView.this.getChildCount() - 1;
                AbsListView.this.mMotionPosition = AbsListView.this.mFirstPosition + offsetToLast;
                View lastView = AbsListView.this.getChildAt(offsetToLast);
                AbsListView.this.mMotionViewOriginalTop = lastView.getTop();
                delta = Math.max(-(((AbsListView.this.getHeight() - AbsListView.this.mPaddingBottom) - AbsListView.this.mPaddingTop) - 1), delta2);
            }
            if (AbsListView.this.mVivoScrollOpt && Math.abs(scroller2.getCurrVelocity()) < AbsListView.this.FLING_OPT_CUR_VELOCITY && Math.abs(this.mInitialVelocity) > AbsListView.this.FLING_OPT_INIT_VELOCITY) {
                Trace.traceBegin(8L, "state");
                AbsListView.this.reportScrollStateChange(0);
                Trace.traceEnd(8L);
            }
            View motionView = AbsListView.this.getChildAt(AbsListView.this.mMotionPosition - AbsListView.this.mFirstPosition);
            int oldTop = 0;
            if (motionView != null) {
                oldTop = motionView.getTop();
            }
            boolean atEdge = AbsListView.this.trackMotionScroll(delta, delta);
            crossUp = atEdge && delta != 0;
            if (crossUp) {
                if (motionView != null) {
                    int overshoot = -(delta - (motionView.getTop() - oldTop));
                    AbsListView.this.overScrollBy(0, overshoot, 0, AbsListView.this.mScrollY, 0, 0, 0, AbsListView.this.mOverflingDistance, false);
                }
                if (more) {
                    edgeReached(delta);
                    return;
                }
                return;
            }
            if (more && !crossUp) {
                if (atEdge) {
                    AbsListView.this.lambda$onDrawScrollBars$5();
                }
                this.mLastFlingY = y;
                AbsListView.this.postOnAnimation(this);
                return;
            }
            endFling();
        }
    }

    public void setFriction(float friction) {
        if (this.mFlingRunnable == null) {
            this.mFlingRunnable = new FlingRunnable();
        }
        this.mFlingRunnable.mScroller.setFriction(friction);
    }

    public void setVelocityScale(float scale) {
        this.mVelocityScale = scale;
    }

    AbsPositionScroller createPositionScroller() {
        return new PositionScroller();
    }

    public void smoothScrollToPosition(int position) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = createPositionScroller();
        }
        this.mPositionScroller.start(position);
    }

    public void smoothScrollToPositionFromTop(int position, int offset, int duration) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = createPositionScroller();
        }
        this.mPositionScroller.startWithOffset(position, offset, duration);
    }

    public void smoothScrollToPositionFromTop(int position, int offset) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = createPositionScroller();
        }
        this.mPositionScroller.startWithOffset(position, offset);
    }

    public void smoothScrollToPosition(int position, int boundPosition) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = createPositionScroller();
        }
        this.mPositionScroller.start(position, boundPosition);
    }

    public void smoothScrollBy(int distance, int duration) {
        smoothScrollBy(distance, duration, false, false);
    }

    void smoothScrollBy(int distance, int duration, boolean linear, boolean suppressEndFlingStateChangeCall) {
        if (this.mFlingRunnable == null) {
            this.mFlingRunnable = new FlingRunnable();
        }
        int firstPos = this.mFirstPosition;
        int childCount = getChildCount();
        int lastPos = firstPos + childCount;
        int topLimit = getPaddingTop();
        int bottomLimit = getHeight() - getPaddingBottom();
        if (distance == 0 || this.mItemCount == 0 || childCount == 0 || ((firstPos == 0 && getChildAt(0).getTop() == topLimit && distance < 0) || (lastPos == this.mItemCount && getChildAt(childCount - 1).getBottom() == bottomLimit && distance > 0))) {
            this.mFlingRunnable.endFling();
            if (this.mPositionScroller != null) {
                this.mPositionScroller.stop();
                return;
            }
            return;
        }
        reportScrollStateChange(2);
        this.mFlingRunnable.startScroll(distance, duration, linear, suppressEndFlingStateChangeCall);
    }

    void smoothScrollByOffset(int position) {
        View child;
        int index = -1;
        if (position < 0) {
            index = getFirstVisiblePosition();
        } else if (position > 0) {
            index = getLastVisiblePosition();
        }
        if (index > -1 && (child = getChildAt(index - getFirstVisiblePosition())) != null) {
            Rect visibleRect = new Rect();
            if (child.getGlobalVisibleRect(visibleRect)) {
                int childRectArea = child.getWidth() * child.getHeight();
                int visibleRectArea = visibleRect.width() * visibleRect.height();
                float visibleArea = visibleRectArea / childRectArea;
                if (position < 0 && visibleArea < 0.75f) {
                    index++;
                } else if (position > 0 && visibleArea < 0.75f) {
                    index--;
                }
            }
            int childRectArea2 = getCount();
            smoothScrollToPosition(Math.max(0, Math.min(childRectArea2, index + position)));
        }
    }

    private void createScrollingCache() {
        if (this.mScrollingCacheEnabled && !this.mCachingStarted && !isHardwareAccelerated()) {
            setChildrenDrawnWithCacheEnabled(true);
            setChildrenDrawingCacheEnabled(true);
            this.mCachingActive = true;
            this.mCachingStarted = true;
        }
    }

    public void clearScrollingCache() {
        if (!isHardwareAccelerated()) {
            if (this.mClearScrollingCache == null) {
                this.mClearScrollingCache = new Runnable() { // from class: android.widget.AbsListView.4
                    AnonymousClass4() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (AbsListView.this.mCachingStarted) {
                            AbsListView absListView = AbsListView.this;
                            AbsListView.this.mCachingActive = false;
                            absListView.mCachingStarted = false;
                            AbsListView.this.setChildrenDrawnWithCacheEnabled(false);
                            if ((AbsListView.this.mPersistentDrawingCache & 2) == 0) {
                                AbsListView.this.setChildrenDrawingCacheEnabled(false);
                            }
                            if (!AbsListView.this.isAlwaysDrawnWithCacheEnabled()) {
                                AbsListView.this.lambda$onDrawScrollBars$5();
                            }
                        }
                    }
                };
            }
            post(this.mClearScrollingCache);
        }
    }

    /* renamed from: android.widget.AbsListView$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsListView.this.mCachingStarted) {
                AbsListView absListView = AbsListView.this;
                AbsListView.this.mCachingActive = false;
                absListView.mCachingStarted = false;
                AbsListView.this.setChildrenDrawnWithCacheEnabled(false);
                if ((AbsListView.this.mPersistentDrawingCache & 2) == 0) {
                    AbsListView.this.setChildrenDrawingCacheEnabled(false);
                }
                if (!AbsListView.this.isAlwaysDrawnWithCacheEnabled()) {
                    AbsListView.this.lambda$onDrawScrollBars$5();
                }
            }
        }
    }

    public void scrollListBy(int y) {
        trackMotionScroll(-y, -y);
    }

    public boolean canScrollList(int direction) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        int firstPosition = this.mFirstPosition;
        Rect listPadding = this.mListPadding;
        if (direction > 0) {
            int lastBottom = getChildAt(childCount - 1).getBottom();
            int lastPosition = firstPosition + childCount;
            if (lastPosition >= this.mItemCount && lastBottom <= getHeight() - listPadding.bottom) {
                return false;
            }
            return true;
        }
        int firstTop = getChildAt(0).getTop();
        if (firstPosition <= 0 && firstTop >= listPadding.top) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean trackMotionScroll(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.widget.AbsListView.trackMotionScroll(int, int):boolean");
    }

    int getHeaderViewsCount() {
        return 0;
    }

    int getFooterViewsCount() {
        return 0;
    }

    void hideSelector() {
        if (this.mSelectedPosition != -1) {
            if (this.mLayoutMode != 4) {
                this.mResurrectToPosition = this.mSelectedPosition;
            }
            if (this.mNextSelectedPosition >= 0 && this.mNextSelectedPosition != this.mSelectedPosition) {
                this.mResurrectToPosition = this.mNextSelectedPosition;
            }
            setSelectedPositionInt(-1);
            setNextSelectedPositionInt(-1);
            this.mSelectedTop = 0;
        }
    }

    int reconcileSelectedPosition() {
        int position = this.mSelectedPosition;
        if (position < 0) {
            position = this.mResurrectToPosition;
        }
        return Math.min(Math.max(0, position), this.mItemCount - 1);
    }

    int findClosestMotionRow(int y) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return -1;
        }
        int motionRow = findMotionRow(y);
        return motionRow != -1 ? motionRow : (this.mFirstPosition + childCount) - 1;
    }

    public void invalidateViews() {
        this.mDataChanged = true;
        rememberSyncState();
        requestLayout();
        lambda$onDrawScrollBars$5();
    }

    boolean resurrectSelectionIfNeeded() {
        if (this.mSelectedPosition < 0 && resurrectSelection()) {
            updateSelectorState();
            return true;
        }
        return false;
    }

    boolean resurrectSelection() {
        int selectedPos;
        int childCount = getChildCount();
        if (childCount <= 0) {
            return false;
        }
        int selectedTop = 0;
        int childrenTop = this.mListPadding.top;
        int childrenBottom = (this.mBottom - this.mTop) - this.mListPadding.bottom;
        int firstPosition = this.mFirstPosition;
        int toPosition = this.mResurrectToPosition;
        boolean down = true;
        if (toPosition >= firstPosition && toPosition < firstPosition + childCount) {
            selectedPos = toPosition;
            View selected = getChildAt(selectedPos - this.mFirstPosition);
            selectedTop = selected.getTop();
            int selectedBottom = selected.getBottom();
            if (selectedTop < childrenTop) {
                selectedTop = childrenTop + getVerticalFadingEdgeLength();
            } else if (selectedBottom > childrenBottom) {
                selectedTop = (childrenBottom - selected.getMeasuredHeight()) - getVerticalFadingEdgeLength();
            }
        } else if (toPosition < firstPosition) {
            selectedPos = firstPosition;
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                int top = getChildAt(i).getTop();
                if (i == 0) {
                    selectedTop = top;
                    if (firstPosition > 0 || top < childrenTop) {
                        childrenTop += getVerticalFadingEdgeLength();
                    }
                }
                if (top < childrenTop) {
                    i++;
                } else {
                    selectedPos = firstPosition + i;
                    selectedTop = top;
                    break;
                }
            }
        } else {
            int selectedPos2 = this.mItemCount;
            down = false;
            int selectedPos3 = (firstPosition + childCount) - 1;
            int i2 = childCount - 1;
            while (true) {
                if (i2 < 0) {
                    selectedPos = selectedPos3;
                    break;
                }
                View v = getChildAt(i2);
                int top2 = v.getTop();
                int bottom = v.getBottom();
                if (i2 == childCount - 1) {
                    selectedTop = top2;
                    if (firstPosition + childCount < selectedPos2 || bottom > childrenBottom) {
                        childrenBottom -= getVerticalFadingEdgeLength();
                    }
                }
                if (bottom > childrenBottom) {
                    i2--;
                } else {
                    int selectedPos4 = firstPosition + i2;
                    selectedTop = top2;
                    selectedPos = selectedPos4;
                    break;
                }
            }
        }
        this.mResurrectToPosition = -1;
        removeCallbacks(this.mFlingRunnable);
        if (this.mPositionScroller != null) {
            this.mPositionScroller.stop();
        }
        this.mTouchMode = -1;
        clearScrollingCache();
        this.mSpecificTop = selectedTop;
        int selectedPos5 = lookForSelectablePosition(selectedPos, down);
        if (selectedPos5 >= firstPosition && selectedPos5 <= getLastVisiblePosition()) {
            this.mLayoutMode = 4;
            updateSelectorState();
            setSelectionInt(selectedPos5);
            invokeOnItemScrollListener();
        } else {
            selectedPos5 = -1;
        }
        reportScrollStateChange(0);
        return selectedPos5 >= 0;
    }

    void confirmCheckedPositionsById() {
        int i;
        boolean found;
        this.mCheckStates.clear();
        boolean checkedCountChanged = false;
        int checkedIndex = 0;
        while (checkedIndex < this.mCheckedIdStates.size()) {
            long id = this.mCheckedIdStates.keyAt(checkedIndex);
            int lastPos = this.mCheckedIdStates.valueAt(checkedIndex).intValue();
            long lastPosId = this.mAdapter.getItemId(lastPos);
            boolean z = true;
            if (id != lastPosId) {
                int start = Math.max(0, lastPos - 20);
                int end = Math.min(lastPos + 20, this.mItemCount);
                int searchPos = start;
                while (true) {
                    if (searchPos >= end) {
                        found = false;
                        break;
                    }
                    long searchId = this.mAdapter.getItemId(searchPos);
                    if (id != searchId) {
                        searchPos++;
                        z = true;
                    } else {
                        this.mCheckStates.put(searchPos, z);
                        this.mCheckedIdStates.setValueAt(checkedIndex, Integer.valueOf(searchPos));
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    this.mCheckedIdStates.delete(id);
                    checkedIndex--;
                    this.mCheckedItemCount--;
                    checkedCountChanged = true;
                    if (this.mChoiceActionMode != null && this.mMultiChoiceModeCallback != null) {
                        this.mMultiChoiceModeCallback.onItemCheckedStateChanged(this.mChoiceActionMode, lastPos, id, false);
                    }
                }
                i = 1;
            } else {
                i = 1;
                this.mCheckStates.put(lastPos, true);
            }
            checkedIndex += i;
        }
        if (checkedCountChanged && this.mChoiceActionMode != null) {
            this.mChoiceActionMode.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.AdapterView
    protected void handleDataChanged() {
        int count = this.mItemCount;
        int lastHandledItemCount = this.mLastHandledItemCount;
        this.mLastHandledItemCount = this.mItemCount;
        if (this.mChoiceMode != 0 && this.mAdapter != null && this.mAdapter.hasStableIds()) {
            confirmCheckedPositionsById();
        }
        this.mRecycler.clearTransientStateViews();
        if (count > 0) {
            if (this.mNeedSync) {
                this.mNeedSync = false;
                this.mPendingSync = null;
                if (this.mTranscriptMode == 2) {
                    this.mLayoutMode = 3;
                    return;
                }
                if (this.mTranscriptMode == 1) {
                    if (this.mForceTranscriptScroll) {
                        this.mForceTranscriptScroll = false;
                        this.mLayoutMode = 3;
                        return;
                    }
                    int childCount = getChildCount();
                    int listBottom = getHeight() - getPaddingBottom();
                    View lastChild = getChildAt(childCount - 1);
                    int lastBottom = lastChild != null ? lastChild.getBottom() : listBottom;
                    if (this.mFirstPosition + childCount >= lastHandledItemCount && lastBottom <= listBottom) {
                        this.mLayoutMode = 3;
                        return;
                    }
                    awakenScrollBars();
                }
                switch (this.mSyncMode) {
                    case 0:
                        if (isInTouchMode()) {
                            this.mLayoutMode = 5;
                            this.mSyncPosition = Math.min(Math.max(0, this.mSyncPosition), count - 1);
                            break;
                        } else {
                            int newPos = findSyncPosition();
                            if (newPos >= 0 && lookForSelectablePosition(newPos, true) == newPos) {
                                this.mSyncPosition = newPos;
                                if (this.mSyncHeight == getHeight()) {
                                    this.mLayoutMode = 5;
                                } else {
                                    this.mLayoutMode = 2;
                                }
                                setNextSelectedPositionInt(newPos);
                                break;
                            }
                        }
                        break;
                    case 1:
                        this.mLayoutMode = 5;
                        this.mSyncPosition = Math.min(Math.max(0, this.mSyncPosition), count - 1);
                        break;
                }
                return;
            }
            if (!isInTouchMode()) {
                int newPos2 = getSelectedItemPosition();
                if (newPos2 >= count) {
                    newPos2 = count - 1;
                }
                if (newPos2 < 0) {
                    newPos2 = 0;
                }
                int selectablePos = lookForSelectablePosition(newPos2, true);
                if (selectablePos >= 0) {
                    setNextSelectedPositionInt(selectablePos);
                    return;
                }
                int selectablePos2 = lookForSelectablePosition(newPos2, false);
                if (selectablePos2 >= 0) {
                    setNextSelectedPositionInt(selectablePos2);
                    return;
                }
            } else if (this.mResurrectToPosition >= 0) {
                return;
            }
        }
        this.mLayoutMode = this.mStackFromBottom ? 3 : 1;
        this.mSelectedPosition = -1;
        this.mSelectedRowId = Long.MIN_VALUE;
        this.mNextSelectedPosition = -1;
        this.mNextSelectedRowId = Long.MIN_VALUE;
        this.mNeedSync = false;
        this.mPendingSync = null;
        this.mSelectorPosition = -1;
        checkSelectionChanged();
    }

    @Override // android.view.View
    protected void onDisplayHint(int hint) {
        super.onDisplayHint(hint);
        switch (hint) {
            case 0:
                if (this.mFiltered && this.mPopup != null && !this.mPopup.isShowing()) {
                    showPopup();
                    break;
                }
                break;
            case 4:
                if (this.mPopup != null && this.mPopup.isShowing()) {
                    dismissPopup();
                    break;
                }
                break;
        }
        this.mPopupHidden = hint == 4;
    }

    private void dismissPopup() {
        if (this.mPopup != null) {
            this.mPopup.dismiss();
        }
    }

    private void showPopup() {
        if (getWindowVisibility() == 0) {
            createTextFilter(true);
            positionPopup();
            checkFocus();
        }
    }

    private void positionPopup() {
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        int[] xy = new int[2];
        getLocationOnScreen(xy);
        int bottomGap = ((screenHeight - xy[1]) - getHeight()) + ((int) (this.mDensityScale * 20.0f));
        if (!this.mPopup.isShowing()) {
            this.mPopup.showAtLocation(this, 81, xy[0], bottomGap);
        } else {
            this.mPopup.update(xy[0], bottomGap, -1, -1);
        }
    }

    static int getDistance(Rect source, Rect dest, int direction) {
        int sX;
        int sY;
        int dX;
        int dY;
        switch (direction) {
            case 1:
            case 2:
                int sX2 = source.right;
                sX = sX2 + (source.width() / 2);
                sY = source.top + (source.height() / 2);
                dX = dest.left + (dest.width() / 2);
                dY = dest.top + (dest.height() / 2);
                break;
            case 17:
                sX = source.left;
                sY = source.top + (source.height() / 2);
                dX = dest.right;
                dY = dest.top + (dest.height() / 2);
                break;
            case 33:
                int sX3 = source.left;
                sX = sX3 + (source.width() / 2);
                sY = source.top;
                dX = dest.left + (dest.width() / 2);
                dY = dest.bottom;
                break;
            case 66:
                sX = source.right;
                sY = source.top + (source.height() / 2);
                dX = dest.left;
                dY = dest.top + (dest.height() / 2);
                break;
            case 130:
                sX = source.left + (source.width() / 2);
                sY = source.bottom;
                dX = dest.left + (dest.width() / 2);
                dY = dest.top;
                break;
            default:
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT, FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
        int deltaX = dX - sX;
        int deltaY = dY - sY;
        return (deltaY * deltaY) + (deltaX * deltaX);
    }

    @Override // android.widget.AdapterView
    protected boolean isInFilterMode() {
        return this.mFiltered;
    }

    boolean sendToTextFilter(int keyCode, int count, KeyEvent event) {
        if (!acceptFilter()) {
            return false;
        }
        boolean handled = false;
        boolean okToSend = true;
        switch (keyCode) {
            case 4:
            case 111:
                if (this.mFiltered && this.mPopup != null && this.mPopup.isShowing()) {
                    if (event.getAction() != 0 || event.getRepeatCount() != 0) {
                        if (event.getAction() == 1 && event.isTracking() && !event.isCanceled()) {
                            handled = true;
                            this.mTextFilter.lambda$setTextAsync$0("");
                        }
                    } else {
                        KeyEvent.DispatcherState state = getKeyDispatcherState();
                        if (state != null) {
                            state.startTracking(event, this);
                        }
                        handled = true;
                    }
                }
                okToSend = false;
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 66:
            case 160:
                okToSend = false;
                break;
            case 62:
                okToSend = this.mFiltered;
                break;
        }
        if (okToSend) {
            createTextFilter(true);
            KeyEvent forwardEvent = event;
            if (forwardEvent.getRepeatCount() > 0) {
                forwardEvent = KeyEvent.changeTimeRepeat(event, event.getEventTime(), 0);
            }
            int action = event.getAction();
            switch (action) {
                case 0:
                    return this.mTextFilter.onKeyDown(keyCode, forwardEvent);
                case 1:
                    return this.mTextFilter.onKeyUp(keyCode, forwardEvent);
                case 2:
                    return this.mTextFilter.onKeyMultiple(keyCode, count, event);
                default:
                    return handled;
            }
        }
        return handled;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        if (isTextFilterEnabled()) {
            if (this.mPublicInputConnection == null) {
                this.mDefInputConnection = new BaseInputConnection((View) this, false);
                this.mPublicInputConnection = new InputConnectionWrapper(outAttrs);
            }
            outAttrs.inputType = 177;
            outAttrs.imeOptions = 6;
            return this.mPublicInputConnection;
        }
        return null;
    }

    private class InputConnectionWrapper implements InputConnection {
        private final EditorInfo mOutAttrs;
        private InputConnection mTarget;

        public InputConnectionWrapper(EditorInfo outAttrs) {
            this.mOutAttrs = outAttrs;
        }

        private InputConnection getTarget() {
            if (this.mTarget == null) {
                this.mTarget = AbsListView.this.getTextFilterInput().onCreateInputConnection(this.mOutAttrs);
            }
            return this.mTarget;
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean reportFullscreenMode(boolean enabled) {
            return AbsListView.this.mDefInputConnection.reportFullscreenMode(enabled);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean performEditorAction(int editorAction) {
            if (editorAction != 6) {
                return false;
            }
            InputMethodManager imm = (InputMethodManager) AbsListView.this.getContext().getSystemService(InputMethodManager.class);
            if (imm != null) {
                imm.hideSoftInputFromWindow(AbsListView.this.getWindowToken(), 0);
                return true;
            }
            return true;
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent event) {
            return AbsListView.this.mDefInputConnection.sendKeyEvent(event);
        }

        @Override // android.view.inputmethod.InputConnection
        public CharSequence getTextBeforeCursor(int n, int flags) {
            return this.mTarget == null ? "" : this.mTarget.getTextBeforeCursor(n, flags);
        }

        @Override // android.view.inputmethod.InputConnection
        public CharSequence getTextAfterCursor(int n, int flags) {
            return this.mTarget == null ? "" : this.mTarget.getTextAfterCursor(n, flags);
        }

        @Override // android.view.inputmethod.InputConnection
        public CharSequence getSelectedText(int flags) {
            return this.mTarget == null ? "" : this.mTarget.getSelectedText(flags);
        }

        @Override // android.view.inputmethod.InputConnection
        public SurroundingText getSurroundingText(int beforeLength, int afterLength, int flags) {
            if (this.mTarget == null) {
                return null;
            }
            return this.mTarget.getSurroundingText(beforeLength, afterLength, flags);
        }

        @Override // android.view.inputmethod.InputConnection
        public int getCursorCapsMode(int reqModes) {
            if (this.mTarget == null) {
                return 16384;
            }
            return this.mTarget.getCursorCapsMode(reqModes);
        }

        @Override // android.view.inputmethod.InputConnection
        public ExtractedText getExtractedText(ExtractedTextRequest request, int flags) {
            return getTarget().getExtractedText(request, flags);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int beforeLength, int afterLength) {
            return getTarget().deleteSurroundingText(beforeLength, afterLength);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength) {
            return getTarget().deleteSurroundingTextInCodePoints(beforeLength, afterLength);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean setComposingText(CharSequence text, int newCursorPosition) {
            return getTarget().setComposingText(text, newCursorPosition);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean setComposingRegion(int start, int end) {
            return getTarget().setComposingRegion(start, end);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean finishComposingText() {
            return this.mTarget == null || this.mTarget.finishComposingText();
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean commitText(CharSequence text, int newCursorPosition) {
            return getTarget().commitText(text, newCursorPosition);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean commitCompletion(CompletionInfo text) {
            return getTarget().commitCompletion(text);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean commitCorrection(CorrectionInfo correctionInfo) {
            return getTarget().commitCorrection(correctionInfo);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean setSelection(int start, int end) {
            return getTarget().setSelection(start, end);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean performContextMenuAction(int id) {
            return getTarget().performContextMenuAction(id);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean beginBatchEdit() {
            return getTarget().beginBatchEdit();
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean endBatchEdit() {
            return getTarget().endBatchEdit();
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean clearMetaKeyStates(int states) {
            return getTarget().clearMetaKeyStates(states);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String action, Bundle data) {
            return getTarget().performPrivateCommand(action, data);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean requestCursorUpdates(int cursorUpdateMode) {
            return getTarget().requestCursorUpdates(cursorUpdateMode);
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean requestCursorUpdates(int cursorUpdateMode, int cursorUpdateFilter) {
            return getTarget().requestCursorUpdates(cursorUpdateMode, cursorUpdateFilter);
        }

        @Override // android.view.inputmethod.InputConnection
        public Handler getHandler() {
            return getTarget().getHandler();
        }

        @Override // android.view.inputmethod.InputConnection
        public void closeConnection() {
            getTarget().closeConnection();
        }

        @Override // android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts) {
            return getTarget().commitContent(inputContentInfo, flags, opts);
        }
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View view) {
        return view == this.mTextFilter;
    }

    private void createTextFilter(boolean animateEntrance) {
        if (this.mPopup == null) {
            PopupWindow p = new PopupWindow(getContext());
            p.setFocusable(false);
            p.setTouchable(false);
            p.setInputMethodMode(2);
            p.setContentView(getTextFilterInput());
            p.setWidth(-2);
            p.setHeight(-2);
            p.setBackgroundDrawable(null);
            this.mPopup = p;
            getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.mGlobalLayoutListenerAddedFilter = true;
        }
        if (animateEntrance) {
            this.mPopup.setAnimationStyle(R.style.Animation_TypingFilter);
        } else {
            this.mPopup.setAnimationStyle(R.style.Animation_TypingFilterRestore);
        }
    }

    public EditText getTextFilterInput() {
        if (this.mTextFilter == null) {
            LayoutInflater layoutInflater = LayoutInflater.from(getContext());
            this.mTextFilter = (EditText) layoutInflater.inflate(R.layout.typing_filter, (ViewGroup) null);
            this.mTextFilter.setRawInputType(177);
            this.mTextFilter.setImeOptions(268435456);
            this.mTextFilter.addTextChangedListener(this);
        }
        return this.mTextFilter;
    }

    public void clearTextFilter() {
        if (this.mFiltered) {
            getTextFilterInput().lambda$setTextAsync$0("");
            this.mFiltered = false;
            if (this.mPopup != null && this.mPopup.isShowing()) {
                dismissPopup();
            }
        }
    }

    public boolean hasTextFilter() {
        return this.mFiltered;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (isShown()) {
            if (this.mFiltered && this.mPopup != null && !this.mPopup.isShowing() && !this.mPopupHidden) {
                showPopup();
                return;
            }
            return;
        }
        if (this.mPopup != null && this.mPopup.isShowing()) {
            dismissPopup();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        if (isTextFilterEnabled()) {
            createTextFilter(true);
            int length = s.length();
            boolean showing = this.mPopup.isShowing();
            if (!showing && length > 0) {
                showPopup();
                this.mFiltered = true;
            } else if (showing && length == 0) {
                dismissPopup();
                this.mFiltered = false;
            }
            if (this.mAdapter instanceof Filterable) {
                Filter f = ((Filterable) this.mAdapter).getFilter();
                if (f != null) {
                    f.filter(s, this);
                    return;
                }
                throw new IllegalStateException("You cannot call onTextChanged with a non filterable adapter");
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int count) {
        if (this.mSelectedPosition < 0 && count > 0) {
            this.mResurrectToPosition = -1;
            resurrectSelection();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2, 0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new LayoutParams(p);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    public void setTranscriptMode(int mode) {
        this.mTranscriptMode = mode;
    }

    public int getTranscriptMode() {
        return this.mTranscriptMode;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return this.mCacheColorHint;
    }

    public void setCacheColorHint(int color) {
        if (color != this.mCacheColorHint) {
            this.mCacheColorHint = color;
            int count = getChildCount();
            for (int i = 0; i < count; i++) {
                getChildAt(i).setDrawingCacheBackgroundColor(color);
            }
            this.mRecycler.setCacheColorHint(color);
        }
    }

    @ViewDebug.ExportedProperty(category = "drawing")
    public int getCacheColorHint() {
        return this.mCacheColorHint;
    }

    public void reclaimViews(List<View> views) {
        int childCount = getChildCount();
        RecyclerListener listener = this.mRecycler.mRecyclerListener;
        for (int i = 0; i < childCount; i++) {
            View child = getChildAt(i);
            LayoutParams lp = (LayoutParams) child.getLayoutParams();
            if (lp != null && this.mRecycler.shouldRecycleViewType(lp.viewType)) {
                views.add(child);
                child.setAccessibilityDelegate(null);
                child.resetSubtreeAutofillIds();
                if (listener != null) {
                    listener.onMovedToScrapHeap(child);
                }
            }
        }
        this.mRecycler.reclaimScrapViews(views);
        removeAllViewsInLayout();
    }

    public void finishGlows() {
        if (shouldDisplayEdgeEffects()) {
            this.mEdgeGlowTop.finish();
            this.mEdgeGlowBottom.finish();
        }
    }

    public void setRemoteViewsAdapter(Intent intent) {
        setRemoteViewsAdapter(intent, false);
    }

    public Runnable setRemoteViewsAdapterAsync(Intent intent) {
        return new RemoteViewsAdapter.AsyncRemoteAdapterAction(this, intent);
    }

    @Override // android.widget.RemoteViewsAdapter.RemoteAdapterConnectionCallback
    public void setRemoteViewsAdapter(Intent intent, boolean isAsync) {
        if (this.mRemoteAdapter != null) {
            Intent.FilterComparison fcNew = new Intent.FilterComparison(intent);
            Intent.FilterComparison fcOld = new Intent.FilterComparison(this.mRemoteAdapter.getRemoteViewsServiceIntent());
            if (fcNew.equals(fcOld)) {
                return;
            }
        }
        this.mDeferNotifyDataSetChanged = false;
        this.mRemoteAdapter = new RemoteViewsAdapter(getContext(), intent, this, isAsync);
        if (this.mRemoteAdapter.isDataReady()) {
            setAdapter((ListAdapter) this.mRemoteAdapter);
        }
    }

    public void setRemoteViewsInteractionHandler(RemoteViews.InteractionHandler handler) {
        if (this.mRemoteAdapter != null) {
            this.mRemoteAdapter.setRemoteViewsInteractionHandler(handler);
        }
    }

    @Override // android.widget.RemoteViewsAdapter.RemoteAdapterConnectionCallback
    public void deferNotifyDataSetChanged() {
        this.mDeferNotifyDataSetChanged = true;
    }

    @Override // android.widget.RemoteViewsAdapter.RemoteAdapterConnectionCallback
    public boolean onRemoteAdapterConnected() {
        if (this.mRemoteAdapter != this.mAdapter) {
            setAdapter((ListAdapter) this.mRemoteAdapter);
            if (this.mDeferNotifyDataSetChanged) {
                this.mRemoteAdapter.notifyDataSetChanged();
                this.mDeferNotifyDataSetChanged = false;
            }
            return false;
        }
        if (this.mRemoteAdapter == null) {
            return false;
        }
        this.mRemoteAdapter.superNotifyDataSetChanged();
        return true;
    }

    @Override // android.widget.RemoteViewsAdapter.RemoteAdapterConnectionCallback
    public void onRemoteAdapterDisconnected() {
    }

    void setVisibleRangeHint(int start, int end) {
        if (this.mRemoteAdapter != null) {
            this.mRemoteAdapter.setVisibleRangeHint(start, end);
        }
    }

    public void setEdgeEffectColor(int color) {
        setTopEdgeEffectColor(color);
        setBottomEdgeEffectColor(color);
    }

    public void setBottomEdgeEffectColor(int color) {
        this.mEdgeGlowBottom.setColor(color);
        invalidateEdgeEffects();
    }

    public void setTopEdgeEffectColor(int color) {
        this.mEdgeGlowTop.setColor(color);
        invalidateEdgeEffects();
    }

    public int getTopEdgeEffectColor() {
        return this.mEdgeGlowTop.getColor();
    }

    public int getBottomEdgeEffectColor() {
        return this.mEdgeGlowBottom.getColor();
    }

    public void setRecyclerListener(RecyclerListener listener) {
        this.mRecycler.mRecyclerListener = listener;
    }

    @Override // android.view.View
    public void onProvideContentCaptureStructure(ViewStructure structure, int flags) {
        super.onProvideContentCaptureStructure(structure, flags);
        if (!sContentCaptureReportingEnabledByDeviceConfig) {
            return;
        }
        Bundle extras = structure.getExtras();
        if (extras == null) {
            Log.wtf(TAG, "Unexpected null extras Bundle in ViewStructure");
            return;
        }
        int childCount = getChildCount();
        ArrayList<AutofillId> idsList = new ArrayList<>(childCount);
        for (int i = 0; i < childCount; i++) {
            View activeView = getChildAt(i);
            if (activeView != null) {
                idsList.add(activeView.getAutofillId());
            }
        }
        extras.putParcelableArrayList(ViewStructure.EXTRA_ACTIVE_CHILDREN_IDS, idsList);
        extras.putInt(ViewStructure.EXTRA_FIRST_ACTIVE_POSITION, getFirstVisiblePosition());
    }

    public void reportActiveViewsToContentCapture() {
        ContentCaptureSession session;
        if (sContentCaptureReportingEnabledByDeviceConfig && (session = getContentCaptureSession()) != null) {
            ViewStructure structure = session.newViewStructure(this);
            onProvideContentCaptureStructure(structure, 0);
            session.notifyViewAppeared(structure);
        }
    }

    class AdapterDataSetObserver extends AdapterView<ListAdapter>.AdapterDataSetObserver {
        AdapterDataSetObserver() {
            super();
        }

        @Override // android.widget.AdapterView.AdapterDataSetObserver, android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            AbsListView.this.mReportChildrenToContentCaptureOnNextUpdate = true;
            if (AbsListView.this.mFastScroll != null) {
                AbsListView.this.mFastScroll.onSectionsChanged();
            }
        }

        @Override // android.widget.AdapterView.AdapterDataSetObserver, android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            AbsListView.this.mReportChildrenToContentCaptureOnNextUpdate = true;
            if (AbsListView.this.mFastScroll != null) {
                AbsListView.this.mFastScroll.onSectionsChanged();
            }
        }
    }

    class MultiChoiceModeWrapper implements MultiChoiceModeListener {
        private MultiChoiceModeListener mWrapped;

        MultiChoiceModeWrapper() {
        }

        public void setWrapped(MultiChoiceModeListener wrapped) {
            this.mWrapped = wrapped;
        }

        public boolean hasWrappedCallback() {
            return this.mWrapped != null;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            if (!this.mWrapped.onCreateActionMode(mode, menu)) {
                return false;
            }
            AbsListView.this.setLongClickable(false);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return this.mWrapped.onPrepareActionMode(mode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            return this.mWrapped.onActionItemClicked(mode, item);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode mode) {
            this.mWrapped.onDestroyActionMode(mode);
            AbsListView.this.mChoiceActionMode = null;
            AbsListView.this.clearChoices();
            AbsListView.this.mDataChanged = true;
            AbsListView.this.rememberSyncState();
            AbsListView.this.requestLayout();
            AbsListView.this.setLongClickable(true);
        }

        @Override // android.widget.AbsListView.MultiChoiceModeListener
        public void onItemCheckedStateChanged(ActionMode mode, int position, long id, boolean checked) {
            this.mWrapped.onItemCheckedStateChanged(mode, position, id, checked);
            if (AbsListView.this.getCheckedItemCount() == 0) {
                mode.finish();
            }
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        @ViewDebug.ExportedProperty(category = "list")
        boolean forceAdd;
        boolean isEnabled;
        long itemId;

        @ViewDebug.ExportedProperty(category = "list")
        boolean recycledHeaderFooter;
        int scrappedFromPosition;

        @ViewDebug.ExportedProperty(category = "list", mapping = {@ViewDebug.IntToString(from = -1, to = "ITEM_VIEW_TYPE_IGNORE"), @ViewDebug.IntToString(from = -2, to = "ITEM_VIEW_TYPE_HEADER_OR_FOOTER")})
        int viewType;

        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            this.itemId = -1L;
        }

        public LayoutParams(int w, int h) {
            super(w, h);
            this.itemId = -1L;
        }

        public LayoutParams(int w, int h, int viewType) {
            super(w, h);
            this.itemId = -1L;
            this.viewType = viewType;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.itemId = -1L;
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void encodeProperties(ViewHierarchyEncoder encoder) throws IOException {
            super.encodeProperties(encoder);
            encoder.addProperty("list:viewType", this.viewType);
            encoder.addProperty("list:recycledHeaderFooter", this.recycledHeaderFooter);
            encoder.addProperty("list:forceAdd", this.forceAdd);
            encoder.addProperty("list:isEnabled", this.isEnabled);
        }
    }

    class RecycleBin {
        private View[] mActiveViews = new View[0];
        private ArrayList<View> mCurrentScrap;
        private int mFirstActivePosition;
        private RecyclerListener mRecyclerListener;
        private ArrayList<View>[] mScrapViews;
        private ArrayList<View> mSkippedScrap;
        private SparseArray<View> mTransientStateViews;
        private LongSparseArray<View> mTransientStateViewsById;
        private int mViewTypeCount;

        RecycleBin() {
        }

        public void setViewTypeCount(int viewTypeCount) {
            if (viewTypeCount < 1) {
                throw new IllegalArgumentException("Can't have a viewTypeCount < 1");
            }
            ArrayList<View>[] scrapViews = new ArrayList[viewTypeCount];
            for (int i = 0; i < viewTypeCount; i++) {
                scrapViews[i] = new ArrayList<>();
            }
            this.mViewTypeCount = viewTypeCount;
            this.mCurrentScrap = scrapViews[0];
            this.mScrapViews = scrapViews;
        }

        public void markChildrenDirty() {
            if (this.mViewTypeCount == 1) {
                ArrayList<View> scrap = this.mCurrentScrap;
                int scrapCount = scrap.size();
                for (int i = 0; i < scrapCount; i++) {
                    scrap.get(i).forceLayout();
                }
            } else {
                int typeCount = this.mViewTypeCount;
                for (int i2 = 0; i2 < typeCount; i2++) {
                    ArrayList<View> scrap2 = this.mScrapViews[i2];
                    int scrapCount2 = scrap2.size();
                    for (int j = 0; j < scrapCount2; j++) {
                        scrap2.get(j).forceLayout();
                    }
                }
            }
            if (this.mTransientStateViews != null) {
                int count = this.mTransientStateViews.size();
                for (int i3 = 0; i3 < count; i3++) {
                    this.mTransientStateViews.valueAt(i3).forceLayout();
                }
            }
            if (this.mTransientStateViewsById != null) {
                int count2 = this.mTransientStateViewsById.size();
                for (int i4 = 0; i4 < count2; i4++) {
                    this.mTransientStateViewsById.valueAt(i4).forceLayout();
                }
            }
        }

        public boolean shouldRecycleViewType(int viewType) {
            return viewType >= 0;
        }

        void clear() {
            if (this.mViewTypeCount == 1) {
                ArrayList<View> scrap = this.mCurrentScrap;
                clearScrap(scrap);
            } else {
                int typeCount = this.mViewTypeCount;
                for (int i = 0; i < typeCount; i++) {
                    ArrayList<View> scrap2 = this.mScrapViews[i];
                    clearScrap(scrap2);
                }
            }
            clearTransientStateViews();
        }

        void fillActiveViews(int childCount, int firstActivePosition) {
            if (this.mActiveViews.length < childCount) {
                this.mActiveViews = new View[childCount];
            }
            this.mFirstActivePosition = firstActivePosition;
            View[] activeViews = this.mActiveViews;
            for (int i = 0; i < childCount; i++) {
                View child = AbsListView.this.getChildAt(i);
                LayoutParams lp = (LayoutParams) child.getLayoutParams();
                if (lp != null && lp.viewType != -2) {
                    activeViews[i] = child;
                    lp.scrappedFromPosition = firstActivePosition + i;
                }
            }
            if (AbsListView.this.mReportChildrenToContentCaptureOnNextUpdate && childCount > 0) {
                AbsListView.this.reportActiveViewsToContentCapture();
                AbsListView.this.mReportChildrenToContentCaptureOnNextUpdate = false;
            }
        }

        View getActiveView(int position) {
            int index = position - this.mFirstActivePosition;
            View[] activeViews = this.mActiveViews;
            if (index < 0 || index >= activeViews.length) {
                return null;
            }
            View match = activeViews[index];
            activeViews[index] = null;
            return match;
        }

        View getTransientStateView(int position) {
            int index;
            if (AbsListView.this.mAdapter != null && AbsListView.this.mAdapterHasStableIds && this.mTransientStateViewsById != null) {
                long id = AbsListView.this.mAdapter.getItemId(position);
                View result = this.mTransientStateViewsById.get(id);
                this.mTransientStateViewsById.remove(id);
                return result;
            }
            if (this.mTransientStateViews != null && (index = this.mTransientStateViews.indexOfKey(position)) >= 0) {
                View result2 = this.mTransientStateViews.valueAt(index);
                this.mTransientStateViews.removeAt(index);
                return result2;
            }
            return null;
        }

        void clearTransientStateViews() {
            SparseArray<View> viewsByPos = this.mTransientStateViews;
            if (viewsByPos != null) {
                int N = viewsByPos.size();
                for (int i = 0; i < N; i++) {
                    removeDetachedView(viewsByPos.valueAt(i), false);
                }
                viewsByPos.clear();
            }
            LongSparseArray<View> viewsById = this.mTransientStateViewsById;
            if (viewsById != null) {
                int N2 = viewsById.size();
                for (int i2 = 0; i2 < N2; i2++) {
                    removeDetachedView(viewsById.valueAt(i2), false);
                }
                viewsById.clear();
            }
        }

        View getScrapView(int position) {
            int whichScrap = AbsListView.this.mAdapter.getItemViewType(position);
            if (whichScrap < 0) {
                return null;
            }
            if (this.mViewTypeCount == 1) {
                return retrieveFromScrap(this.mCurrentScrap, position);
            }
            if (whichScrap >= this.mScrapViews.length) {
                return null;
            }
            return retrieveFromScrap(this.mScrapViews[whichScrap], position);
        }

        void addScrapView(View scrap, int position) {
            LayoutParams lp = (LayoutParams) scrap.getLayoutParams();
            if (lp == null) {
                return;
            }
            lp.scrappedFromPosition = position;
            int viewType = lp.viewType;
            if (!shouldRecycleViewType(viewType)) {
                if (viewType != -2) {
                    getSkippedScrap().add(scrap);
                    return;
                }
                return;
            }
            scrap.dispatchStartTemporaryDetach();
            AbsListView.this.notifyViewAccessibilityStateChangedIfNeeded(1);
            boolean scrapHasTransientState = scrap.hasTransientState();
            if (scrapHasTransientState) {
                if (AbsListView.this.mAdapter != null && AbsListView.this.mAdapterHasStableIds) {
                    if (this.mTransientStateViewsById == null) {
                        this.mTransientStateViewsById = new LongSparseArray<>();
                    }
                    this.mTransientStateViewsById.put(lp.itemId, scrap);
                    return;
                } else if (!AbsListView.this.mDataChanged) {
                    if (this.mTransientStateViews == null) {
                        this.mTransientStateViews = new SparseArray<>();
                    }
                    this.mTransientStateViews.put(position, scrap);
                    return;
                } else {
                    clearScrapForRebind(scrap);
                    getSkippedScrap().add(scrap);
                    return;
                }
            }
            clearScrapForRebind(scrap);
            if (this.mViewTypeCount == 1) {
                this.mCurrentScrap.add(scrap);
            } else {
                this.mScrapViews[viewType].add(scrap);
            }
            if (this.mRecyclerListener != null) {
                this.mRecyclerListener.onMovedToScrapHeap(scrap);
            }
        }

        private ArrayList<View> getSkippedScrap() {
            if (this.mSkippedScrap == null) {
                this.mSkippedScrap = new ArrayList<>();
            }
            return this.mSkippedScrap;
        }

        void removeSkippedScrap() {
            if (this.mSkippedScrap == null) {
                return;
            }
            int count = this.mSkippedScrap.size();
            for (int i = 0; i < count; i++) {
                removeDetachedView(this.mSkippedScrap.get(i), false);
            }
            this.mSkippedScrap.clear();
        }

        void scrapActiveViews() {
            View[] activeViews = this.mActiveViews;
            boolean hasListener = this.mRecyclerListener != null;
            boolean multipleScraps = this.mViewTypeCount > 1;
            ArrayList<View> scrapViews = this.mCurrentScrap;
            int count = activeViews.length;
            for (int i = count - 1; i >= 0; i--) {
                View victim = activeViews[i];
                if (victim != null) {
                    LayoutParams lp = (LayoutParams) victim.getLayoutParams();
                    int whichScrap = lp.viewType;
                    activeViews[i] = null;
                    if (victim.hasTransientState()) {
                        victim.dispatchStartTemporaryDetach();
                        if (AbsListView.this.mAdapter != null && AbsListView.this.mAdapterHasStableIds) {
                            if (this.mTransientStateViewsById == null) {
                                this.mTransientStateViewsById = new LongSparseArray<>();
                            }
                            long id = AbsListView.this.mAdapter.getItemId(this.mFirstActivePosition + i);
                            this.mTransientStateViewsById.put(id, victim);
                        } else if (!AbsListView.this.mDataChanged) {
                            if (this.mTransientStateViews == null) {
                                this.mTransientStateViews = new SparseArray<>();
                            }
                            this.mTransientStateViews.put(this.mFirstActivePosition + i, victim);
                        } else if (whichScrap != -2) {
                            removeDetachedView(victim, false);
                        }
                    } else if (!shouldRecycleViewType(whichScrap)) {
                        if (whichScrap != -2) {
                            removeDetachedView(victim, false);
                        }
                    } else {
                        if (multipleScraps) {
                            scrapViews = this.mScrapViews[whichScrap];
                        }
                        lp.scrappedFromPosition = this.mFirstActivePosition + i;
                        removeDetachedView(victim, false);
                        scrapViews.add(victim);
                        if (hasListener) {
                            this.mRecyclerListener.onMovedToScrapHeap(victim);
                        }
                    }
                }
            }
            pruneScrapViews();
        }

        void fullyDetachScrapViews() {
            int viewTypeCount = this.mViewTypeCount;
            ArrayList<View>[] scrapViews = this.mScrapViews;
            for (int i = 0; i < viewTypeCount; i++) {
                ArrayList<View> scrapPile = scrapViews[i];
                for (int j = scrapPile.size() - 1; j >= 0; j--) {
                    View view = scrapPile.get(j);
                    if (view.isTemporarilyDetached()) {
                        removeDetachedView(view, false);
                    }
                }
            }
        }

        private void pruneScrapViews() {
            int maxViews = this.mActiveViews.length;
            int viewTypeCount = this.mViewTypeCount;
            ArrayList<View>[] scrapViews = this.mScrapViews;
            for (int i = 0; i < viewTypeCount; i++) {
                ArrayList<View> scrapPile = scrapViews[i];
                int size = scrapPile.size();
                while (size > maxViews) {
                    size--;
                    scrapPile.remove(size);
                }
            }
            SparseArray<View> transViewsByPos = this.mTransientStateViews;
            if (transViewsByPos != null) {
                int i2 = 0;
                while (i2 < transViewsByPos.size()) {
                    View v = transViewsByPos.valueAt(i2);
                    if (!v.hasTransientState()) {
                        removeDetachedView(v, false);
                        transViewsByPos.removeAt(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            LongSparseArray<View> transViewsById = this.mTransientStateViewsById;
            if (transViewsById != null) {
                int i3 = 0;
                while (i3 < transViewsById.size()) {
                    View v2 = transViewsById.valueAt(i3);
                    if (!v2.hasTransientState()) {
                        removeDetachedView(v2, false);
                        transViewsById.removeAt(i3);
                        i3--;
                    }
                    i3++;
                }
            }
        }

        void reclaimScrapViews(List<View> views) {
            if (this.mViewTypeCount == 1) {
                views.addAll(this.mCurrentScrap);
                return;
            }
            int viewTypeCount = this.mViewTypeCount;
            ArrayList<View>[] scrapViews = this.mScrapViews;
            for (int i = 0; i < viewTypeCount; i++) {
                ArrayList<View> scrapPile = scrapViews[i];
                views.addAll(scrapPile);
            }
        }

        void setCacheColorHint(int color) {
            if (this.mViewTypeCount == 1) {
                ArrayList<View> scrap = this.mCurrentScrap;
                int scrapCount = scrap.size();
                for (int i = 0; i < scrapCount; i++) {
                    scrap.get(i).setDrawingCacheBackgroundColor(color);
                }
            } else {
                int typeCount = this.mViewTypeCount;
                for (int i2 = 0; i2 < typeCount; i2++) {
                    ArrayList<View> scrap2 = this.mScrapViews[i2];
                    int scrapCount2 = scrap2.size();
                    for (int j = 0; j < scrapCount2; j++) {
                        scrap2.get(j).setDrawingCacheBackgroundColor(color);
                    }
                }
            }
            View[] activeViews = this.mActiveViews;
            for (View victim : activeViews) {
                if (victim != null) {
                    victim.setDrawingCacheBackgroundColor(color);
                }
            }
        }

        private View retrieveFromScrap(ArrayList<View> scrapViews, int position) {
            int size = scrapViews.size();
            if (size > 0) {
                for (int i = size - 1; i >= 0; i--) {
                    View view = scrapViews.get(i);
                    LayoutParams params = (LayoutParams) view.getLayoutParams();
                    if (AbsListView.this.mAdapterHasStableIds) {
                        long id = AbsListView.this.mAdapter.getItemId(position);
                        if (id == params.itemId) {
                            return scrapViews.remove(i);
                        }
                    } else if (params.scrappedFromPosition == position) {
                        View scrap = scrapViews.remove(i);
                        clearScrapForRebind(scrap);
                        return scrap;
                    }
                }
                int i2 = size - 1;
                View scrap2 = scrapViews.remove(i2);
                clearScrapForRebind(scrap2);
                return scrap2;
            }
            return null;
        }

        private void clearScrap(ArrayList<View> scrap) {
            int scrapCount = scrap.size();
            for (int j = 0; j < scrapCount; j++) {
                removeDetachedView(scrap.remove((scrapCount - 1) - j), false);
            }
        }

        private void clearScrapForRebind(View view) {
            view.clearAccessibilityFocus();
            view.setAccessibilityDelegate(null);
            view.resetSubtreeAutofillIds();
        }

        private void removeDetachedView(View child, boolean animate) {
            child.setAccessibilityDelegate(null);
            child.resetSubtreeAutofillIds();
            AbsListView.this.removeDetachedView(child, animate);
        }
    }

    int getHeightForPosition(int position) {
        int firstVisiblePosition = getFirstVisiblePosition();
        int childCount = getChildCount();
        int index = position - firstVisiblePosition;
        if (index >= 0 && index < childCount) {
            return getChildAt(index).getHeight();
        }
        View view = obtainView(position, this.mIsScrap);
        view.measure(this.mWidthMeasureSpec, 0);
        int height = view.getMeasuredHeight();
        this.mRecycler.addScrapView(view, position);
        return height;
    }

    public void setSelectionFromTop(int position, int y) {
        if (this.mAdapter == null) {
            return;
        }
        if (!isInTouchMode()) {
            position = lookForSelectablePosition(position, true);
            if (position >= 0) {
                setNextSelectedPositionInt(position);
            }
        } else {
            this.mResurrectToPosition = position;
        }
        if (position >= 0) {
            this.mLayoutMode = 4;
            this.mSpecificTop = this.mListPadding.top + y;
            if (this.mNeedSync) {
                this.mSyncPosition = position;
                this.mSyncRowId = this.mAdapter.getItemId(position);
            }
            if (this.mPositionScroller != null) {
                this.mPositionScroller.stop();
            }
            if (this.mScrollY != 0) {
                this.mScrollY = 0;
                if (this.mFlingRunnable != null) {
                    this.mFlingRunnable.mEadgeReached = false;
                    if (!this.mFlingRunnable.mScroller.isFinished()) {
                        this.mFlingRunnable.endFling();
                    }
                }
            }
            requestLayout();
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void encodeProperties(ViewHierarchyEncoder encoder) throws IOException {
        super.encodeProperties(encoder);
        encoder.addProperty("drawing:cacheColorHint", getCacheColorHint());
        encoder.addProperty("list:fastScrollEnabled", isFastScrollEnabled());
        encoder.addProperty("list:scrollingCacheEnabled", isScrollingCacheEnabled());
        encoder.addProperty("list:smoothScrollbarEnabled", isSmoothScrollbarEnabled());
        encoder.addProperty("list:stackFromBottom", isStackFromBottom());
        encoder.addProperty("list:textFilterEnabled", isTextFilterEnabled());
        View selectedView = getSelectedView();
        if (selectedView != null) {
            encoder.addPropertyKey("selectedView");
            selectedView.encode(encoder);
        }
    }

    static abstract class AbsPositionScroller {
        public abstract void start(int i);

        public abstract void start(int i, int i2);

        public abstract void startWithOffset(int i, int i2);

        public abstract void startWithOffset(int i, int i2, int i3);

        public abstract void stop();

        AbsPositionScroller() {
        }
    }

    class PositionScroller extends AbsPositionScroller implements Runnable {
        private static final int MOVE_DOWN_BOUND = 3;
        private static final int MOVE_DOWN_POS = 1;
        private static final int MOVE_OFFSET = 5;
        private static final int MOVE_UP_BOUND = 4;
        private static final int MOVE_UP_POS = 2;
        private static final int SCROLL_DURATION = 200;
        private int mBoundPos;
        private final int mExtraScroll;
        private int mLastSeenPos;
        private int mMode;
        private int mOffsetFromTop;
        private int mScrollDuration;
        private int mTargetPos;

        PositionScroller() {
            this.mExtraScroll = ViewConfiguration.get(AbsListView.this.mContext).getScaledFadingEdgeLength();
        }

        @Override // android.widget.AbsListView.AbsPositionScroller
        public void start(int position) {
            int viewTravelCount;
            stop();
            if (AbsListView.this.mDataChanged) {
                AbsListView.this.mPositionScrollAfterLayout = new Runnable() { // from class: android.widget.AbsListView.PositionScroller.1
                    final /* synthetic */ int val$position;

                    AnonymousClass1(int position2) {
                        i = position2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        PositionScroller.this.start(i);
                    }
                };
                return;
            }
            int childCount = AbsListView.this.getChildCount();
            if (childCount == 0) {
                return;
            }
            int firstPos = AbsListView.this.mFirstPosition;
            int lastPos = (firstPos + childCount) - 1;
            int clampedPosition = Math.max(0, Math.min(AbsListView.this.getCount() - 1, position2));
            if (clampedPosition < firstPos) {
                viewTravelCount = (firstPos - clampedPosition) + 1;
                this.mMode = 2;
            } else if (clampedPosition > lastPos) {
                viewTravelCount = (clampedPosition - lastPos) + 1;
                this.mMode = 1;
            } else {
                scrollToVisible(clampedPosition, -1, 200);
                return;
            }
            if (viewTravelCount > 0) {
                this.mScrollDuration = 200 / viewTravelCount;
            } else {
                this.mScrollDuration = 200;
            }
            this.mTargetPos = clampedPosition;
            this.mBoundPos = -1;
            this.mLastSeenPos = -1;
            AbsListView.this.postOnAnimation(this);
        }

        /* renamed from: android.widget.AbsListView$PositionScroller$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ int val$position;

            AnonymousClass1(int position2) {
                i = position2;
            }

            @Override // java.lang.Runnable
            public void run() {
                PositionScroller.this.start(i);
            }
        }

        @Override // android.widget.AbsListView.AbsPositionScroller
        public void start(int position, int boundPosition) {
            int viewTravelCount;
            stop();
            if (boundPosition == -1) {
                start(position);
                return;
            }
            if (AbsListView.this.mDataChanged) {
                AbsListView.this.mPositionScrollAfterLayout = new Runnable() { // from class: android.widget.AbsListView.PositionScroller.2
                    final /* synthetic */ int val$boundPosition;
                    final /* synthetic */ int val$position;

                    AnonymousClass2(int position2, int boundPosition2) {
                        i = position2;
                        i = boundPosition2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        PositionScroller.this.start(i, i);
                    }
                };
                return;
            }
            int childCount = AbsListView.this.getChildCount();
            if (childCount == 0) {
                return;
            }
            int firstPos = AbsListView.this.mFirstPosition;
            int lastPos = (firstPos + childCount) - 1;
            int clampedPosition = Math.max(0, Math.min(AbsListView.this.getCount() - 1, position2));
            if (clampedPosition < firstPos) {
                int boundPosFromLast = lastPos - boundPosition2;
                if (boundPosFromLast < 1) {
                    return;
                }
                int posTravel = (firstPos - clampedPosition) + 1;
                int boundTravel = boundPosFromLast - 1;
                if (boundTravel < posTravel) {
                    viewTravelCount = boundTravel;
                    this.mMode = 4;
                } else {
                    viewTravelCount = posTravel;
                    this.mMode = 2;
                }
            } else if (clampedPosition > lastPos) {
                int boundPosFromFirst = boundPosition2 - firstPos;
                if (boundPosFromFirst < 1) {
                    return;
                }
                int posTravel2 = (clampedPosition - lastPos) + 1;
                viewTravelCount = boundPosFromFirst - 1;
                if (viewTravelCount < posTravel2) {
                    this.mMode = 3;
                } else {
                    this.mMode = 1;
                    viewTravelCount = posTravel2;
                }
            } else {
                scrollToVisible(clampedPosition, boundPosition2, 200);
                return;
            }
            if (viewTravelCount > 0) {
                this.mScrollDuration = 200 / viewTravelCount;
            } else {
                this.mScrollDuration = 200;
            }
            this.mTargetPos = clampedPosition;
            this.mBoundPos = boundPosition2;
            this.mLastSeenPos = -1;
            AbsListView.this.postOnAnimation(this);
        }

        /* renamed from: android.widget.AbsListView$PositionScroller$2 */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ int val$boundPosition;
            final /* synthetic */ int val$position;

            AnonymousClass2(int position2, int boundPosition2) {
                i = position2;
                i = boundPosition2;
            }

            @Override // java.lang.Runnable
            public void run() {
                PositionScroller.this.start(i, i);
            }
        }

        @Override // android.widget.AbsListView.AbsPositionScroller
        public void startWithOffset(int position, int offset) {
            startWithOffset(position, offset, 200);
        }

        @Override // android.widget.AbsListView.AbsPositionScroller
        public void startWithOffset(int position, int offset, int duration) {
            int viewTravelCount;
            stop();
            if (AbsListView.this.mDataChanged) {
                AbsListView.this.mPositionScrollAfterLayout = new Runnable() { // from class: android.widget.AbsListView.PositionScroller.3
                    final /* synthetic */ int val$duration;
                    final /* synthetic */ int val$position;
                    final /* synthetic */ int val$postOffset;

                    AnonymousClass3(int position2, int offset2, int duration2) {
                        i = position2;
                        i = offset2;
                        i = duration2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        PositionScroller.this.startWithOffset(i, i, i);
                    }
                };
                return;
            }
            int childCount = AbsListView.this.getChildCount();
            if (childCount == 0) {
                return;
            }
            int offset2 = offset2 + AbsListView.this.getPaddingTop();
            this.mTargetPos = Math.max(0, Math.min(AbsListView.this.getCount() - 1, position2));
            this.mOffsetFromTop = offset2;
            this.mBoundPos = -1;
            this.mLastSeenPos = -1;
            this.mMode = 5;
            int firstPos = AbsListView.this.mFirstPosition;
            int lastPos = (firstPos + childCount) - 1;
            if (this.mTargetPos < firstPos) {
                viewTravelCount = firstPos - this.mTargetPos;
            } else if (this.mTargetPos > lastPos) {
                viewTravelCount = this.mTargetPos - lastPos;
            } else {
                int targetTop = AbsListView.this.getChildAt(this.mTargetPos - firstPos).getTop();
                AbsListView.this.smoothScrollBy(targetTop - offset2, duration2, true, false);
                return;
            }
            float screenTravelCount = viewTravelCount / childCount;
            this.mScrollDuration = screenTravelCount < 1.0f ? duration2 : (int) (duration2 / screenTravelCount);
            this.mLastSeenPos = -1;
            AbsListView.this.postOnAnimation(this);
        }

        /* renamed from: android.widget.AbsListView$PositionScroller$3 */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ int val$duration;
            final /* synthetic */ int val$position;
            final /* synthetic */ int val$postOffset;

            AnonymousClass3(int position2, int offset2, int duration2) {
                i = position2;
                i = offset2;
                i = duration2;
            }

            @Override // java.lang.Runnable
            public void run() {
                PositionScroller.this.startWithOffset(i, i, i);
            }
        }

        private void scrollToVisible(int targetPos, int boundPos, int duration) {
            int boundPos2 = boundPos;
            int firstPos = AbsListView.this.mFirstPosition;
            int childCount = AbsListView.this.getChildCount();
            int lastPos = (firstPos + childCount) - 1;
            int paddedTop = AbsListView.this.mListPadding.top;
            int paddedBottom = AbsListView.this.getHeight() - AbsListView.this.mListPadding.bottom;
            if (targetPos < firstPos || targetPos > lastPos) {
                Log.w(AbsListView.TAG, "scrollToVisible called with targetPos " + targetPos + " not visible [" + firstPos + ", " + lastPos + NavigationBarInflaterView.SIZE_MOD_END);
            }
            if (boundPos2 < firstPos || boundPos2 > lastPos) {
                boundPos2 = -1;
            }
            View targetChild = AbsListView.this.getChildAt(targetPos - firstPos);
            int targetTop = targetChild.getTop();
            int targetBottom = targetChild.getBottom();
            int scrollBy = 0;
            if (targetBottom > paddedBottom) {
                scrollBy = targetBottom - paddedBottom;
            }
            if (targetTop < paddedTop) {
                scrollBy = targetTop - paddedTop;
            }
            if (scrollBy == 0) {
                return;
            }
            if (boundPos2 >= 0) {
                View boundChild = AbsListView.this.getChildAt(boundPos2 - firstPos);
                int boundTop = boundChild.getTop();
                int boundBottom = boundChild.getBottom();
                int absScroll = Math.abs(scrollBy);
                if (scrollBy < 0 && boundBottom + absScroll > paddedBottom) {
                    scrollBy = Math.max(0, boundBottom - paddedBottom);
                } else if (scrollBy > 0 && boundTop - absScroll < paddedTop) {
                    scrollBy = Math.min(0, boundTop - paddedTop);
                }
            }
            AbsListView.this.smoothScrollBy(scrollBy, duration);
        }

        @Override // android.widget.AbsListView.AbsPositionScroller
        public void stop() {
            AbsListView.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            int listHeight = AbsListView.this.getHeight();
            int firstPos = AbsListView.this.mFirstPosition;
            switch (this.mMode) {
                case 1:
                    int lastViewIndex = AbsListView.this.getChildCount() - 1;
                    int lastPos = firstPos + lastViewIndex;
                    if (lastViewIndex >= 0) {
                        if (lastPos == this.mLastSeenPos) {
                            AbsListView.this.postOnAnimation(this);
                            break;
                        } else {
                            View lastView = AbsListView.this.getChildAt(lastViewIndex);
                            int lastViewHeight = lastView.getHeight();
                            int lastViewPixelsShowing = listHeight - lastView.getTop();
                            int extraScroll = lastPos < AbsListView.this.mItemCount - 1 ? Math.max(AbsListView.this.mListPadding.bottom, this.mExtraScroll) : AbsListView.this.mListPadding.bottom;
                            int scrollBy = (lastViewHeight - lastViewPixelsShowing) + extraScroll;
                            AbsListView.this.smoothScrollBy(scrollBy, this.mScrollDuration, true, lastPos < this.mTargetPos);
                            this.mLastSeenPos = lastPos;
                            if (lastPos < this.mTargetPos) {
                                AbsListView.this.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    int nextViewIndex = this.mLastSeenPos;
                    if (firstPos == nextViewIndex) {
                        AbsListView.this.postOnAnimation(this);
                        break;
                    } else {
                        View firstView = AbsListView.this.getChildAt(0);
                        if (firstView != null) {
                            int firstViewTop = firstView.getTop();
                            int extraScroll2 = firstPos > 0 ? Math.max(this.mExtraScroll, AbsListView.this.mListPadding.top) : AbsListView.this.mListPadding.top;
                            AbsListView.this.smoothScrollBy(firstViewTop - extraScroll2, this.mScrollDuration, true, firstPos > this.mTargetPos);
                            this.mLastSeenPos = firstPos;
                            if (firstPos > this.mTargetPos) {
                                AbsListView.this.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    break;
                case 3:
                    int childCount = AbsListView.this.getChildCount();
                    if (firstPos == this.mBoundPos || childCount <= 1 || firstPos + childCount >= AbsListView.this.mItemCount) {
                        int i = 0;
                        AbsListView.this.reportScrollStateChange(i);
                        break;
                    } else {
                        int nextPos = firstPos + 1;
                        if (nextPos == this.mLastSeenPos) {
                            AbsListView.this.postOnAnimation(this);
                            break;
                        } else {
                            View nextView = AbsListView.this.getChildAt(1);
                            int nextViewHeight = nextView.getHeight();
                            int nextViewTop = nextView.getTop();
                            int extraScroll3 = Math.max(AbsListView.this.mListPadding.bottom, this.mExtraScroll);
                            if (nextPos < this.mBoundPos) {
                                AbsListView.this.smoothScrollBy(Math.max(0, (nextViewHeight + nextViewTop) - extraScroll3), this.mScrollDuration, true, true);
                                this.mLastSeenPos = nextPos;
                                AbsListView.this.postOnAnimation(this);
                                break;
                            } else if (nextViewTop > extraScroll3) {
                                AbsListView.this.smoothScrollBy(nextViewTop - extraScroll3, this.mScrollDuration, true, false);
                                break;
                            } else {
                                AbsListView.this.reportScrollStateChange(0);
                                break;
                            }
                        }
                    }
                    break;
                case 4:
                    int lastViewIndex2 = AbsListView.this.getChildCount() - 2;
                    if (lastViewIndex2 >= 0) {
                        int lastPos2 = firstPos + lastViewIndex2;
                        if (lastPos2 == this.mLastSeenPos) {
                            AbsListView.this.postOnAnimation(this);
                            break;
                        } else {
                            View lastView2 = AbsListView.this.getChildAt(lastViewIndex2);
                            int lastViewHeight2 = lastView2.getHeight();
                            int lastViewTop = lastView2.getTop();
                            int lastViewPixelsShowing2 = listHeight - lastViewTop;
                            int extraScroll4 = Math.max(AbsListView.this.mListPadding.top, this.mExtraScroll);
                            this.mLastSeenPos = lastPos2;
                            if (lastPos2 > this.mBoundPos) {
                                AbsListView.this.smoothScrollBy(-(lastViewPixelsShowing2 - extraScroll4), this.mScrollDuration, true, true);
                                AbsListView.this.postOnAnimation(this);
                                break;
                            } else {
                                int bottom = listHeight - extraScroll4;
                                int lastViewBottom = lastViewTop + lastViewHeight2;
                                if (bottom > lastViewBottom) {
                                    AbsListView.this.smoothScrollBy(-(bottom - lastViewBottom), this.mScrollDuration, true, false);
                                    break;
                                } else {
                                    AbsListView.this.reportScrollStateChange(0);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 5:
                    if (this.mLastSeenPos == firstPos) {
                        AbsListView.this.postOnAnimation(this);
                        break;
                    } else {
                        this.mLastSeenPos = firstPos;
                        int childCount2 = AbsListView.this.getChildCount();
                        if (childCount2 > 0) {
                            int position = this.mTargetPos;
                            int lastPos3 = (firstPos + childCount2) - 1;
                            View firstChild = AbsListView.this.getChildAt(0);
                            int firstChildHeight = firstChild.getHeight();
                            View lastChild = AbsListView.this.getChildAt(childCount2 - 1);
                            int lastChildHeight = lastChild.getHeight();
                            float firstPositionVisiblePart = ((float) firstChildHeight) == 0.0f ? 1.0f : (firstChild.getTop() + firstChildHeight) / firstChildHeight;
                            float lastPositionVisiblePart = ((float) lastChildHeight) == 0.0f ? 1.0f : ((AbsListView.this.getHeight() + lastChildHeight) - lastChild.getBottom()) / lastChildHeight;
                            float viewTravelCount = 0.0f;
                            if (position < firstPos) {
                                viewTravelCount = (firstPos - position) + (1.0f - firstPositionVisiblePart) + 1.0f;
                            } else if (position > lastPos3) {
                                viewTravelCount = (position - lastPos3) + (1.0f - lastPositionVisiblePart);
                            }
                            float screenTravelCount = viewTravelCount / childCount2;
                            float modifier = Math.min(Math.abs(screenTravelCount), 1.0f);
                            if (position >= firstPos) {
                                if (position > lastPos3) {
                                    int duration = (int) (this.mScrollDuration * modifier);
                                    AbsListView.this.smoothScrollBy((int) (AbsListView.this.getHeight() * modifier), duration, true, true);
                                    AbsListView.this.postOnAnimation(this);
                                    break;
                                } else {
                                    int targetTop = AbsListView.this.getChildAt(position - firstPos).getTop();
                                    int distance = targetTop - this.mOffsetFromTop;
                                    int duration2 = (int) (this.mScrollDuration * (Math.abs(distance) / AbsListView.this.getHeight()));
                                    AbsListView.this.smoothScrollBy(distance, duration2, true, false);
                                    break;
                                }
                            } else {
                                int duration3 = (int) (this.mScrollDuration * modifier);
                                AbsListView.this.smoothScrollBy((int) ((-AbsListView.this.getHeight()) * modifier), duration3, true, true);
                                AbsListView.this.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    private class DifferentialFlingTarget implements DifferentialMotionFlingHelper.DifferentialMotionFlingTarget {
        /* synthetic */ DifferentialFlingTarget(AbsListView absListView, DifferentialFlingTargetIA differentialFlingTargetIA) {
            this();
        }

        private DifferentialFlingTarget() {
        }

        @Override // android.widget.DifferentialMotionFlingHelper.DifferentialMotionFlingTarget
        public boolean startDifferentialMotionFling(float velocity) {
            stopDifferentialMotionFling();
            AbsListView.this.fling((int) velocity);
            return true;
        }

        @Override // android.widget.DifferentialMotionFlingHelper.DifferentialMotionFlingTarget
        public void stopDifferentialMotionFling() {
            if (AbsListView.this.mFlingRunnable != null) {
                AbsListView.this.mFlingRunnable.endFling();
            }
        }

        @Override // android.widget.DifferentialMotionFlingHelper.DifferentialMotionFlingTarget
        public float getScaledScrollFactor() {
            return -AbsListView.this.mVerticalScrollFactor;
        }
    }

    public void setSpringEffect(boolean value) {
        this.mEnableSpringEffect = value;
        if (!this.isSetSpringOverScrollMode) {
            setOverScrollMode(value ? 0 : 2);
        }
        this.isSetSpringOverScrollMode = false;
        if (value) {
            if (OverScroller.test_fling_start_vel_threshold > 0) {
                this.mMinimumVelocity = OverScroller.test_fling_start_vel_threshold;
            } else {
                this.mMinimumVelocity = OverScroller.MIN_PHYSICAL_FLING_VELOCITY;
            }
        } else {
            ViewConfiguration configuration = ViewConfiguration.get(this.mContext);
            this.mMinimumVelocity = configuration.getScaledMinimumFlingVelocity();
        }
        if (this.mFlingRunnable != null && this.mFlingRunnable.mScroller != null) {
            this.mFlingRunnable.mScroller.setSpringEffect(getContext(), value);
        }
    }

    public void setEdgeEffect(boolean value) {
        this.mEnableEdgeEffect = value;
        lambda$onDrawScrollBars$5();
    }

    private int reviseOverScrollByTouch(int srcs) {
        if (this.mScrollY * srcs < 0 || getHeight() == 0) {
            return srcs;
        }
        float radio = this.mOverscrollDistance == 0 ? 0.0f : Math.abs(this.mScrollY) / this.mOverscrollDistance;
        float mCoeffFixFactor = (float) Math.pow(1.0f + radio, this.mCoeffFixfactor);
        float damping = (this.mCoeffZoom * ((float) Math.pow(radio, this.mCoeffPow))) + (this.mCoeffFix * mCoeffFixFactor);
        int res = (int) (srcs / damping);
        if (this.mHoldingModeEnabled) {
            return (res * 7) / 4;
        }
        return res;
    }

    public void setHoldingModeEnabled(boolean value) {
        this.mHoldingModeEnabled = value;
        this.mHoldingModeClientSetEnabled = value;
    }

    public boolean getHoldingModeEnabled() {
        return this.mHoldingModeEnabled && this.mHoldingModeClientSetEnabled;
    }

    public boolean getIsHoldingMode() {
        return this.mHoldingMode;
    }

    public int getOverscrollDistance() {
        return HOLD_THRESHOLD;
    }

    private void drawHoldText(Canvas canvas) {
        String holdString = null;
        if ((!this.mHoldingMode || this.mScrollY < HOLD_TOLERANCE - HOLD_THRESHOLD || this.mDirection != 1) && this.mTouchMode != 6 && this.mScrollY * 2 <= (-HOLD_THRESHOLD)) {
            int alpha = (int) ((((Math.abs(this.mScrollY) * 2.0f) / HOLD_THRESHOLD) - 1.0f) * 255.0f);
            int colorTemp = VivoThemeUtil.getColor(getContext(), 16842808);
            int textColor = Color.argb(alpha, Color.red(colorTemp), Color.green(colorTemp), Color.blue(colorTemp));
            this.mHoldPaint.setColor(textColor);
            if (this.mScrollY >= HOLD_TOLERANCE - HOLD_THRESHOLD) {
                if (this.mDirection >= 0) {
                    holdString = this.mHoldingString;
                }
            } else {
                holdString = this.mHoldedString;
            }
            if (holdString != null) {
                StaticLayout layout = new StaticLayout(holdString, 0, holdString.length(), new TextPaint(this.mHoldPaint), getWidth() - (this.mSideMargin * 2), Layout.Alignment.ALIGN_CENTER, getTextDirectionHeuristic(), 1.0f, 0.0f, false, TextUtils.TruncateAt.END, getWidth() - (this.mSideMargin * 2), 2);
                int saveCount = canvas.save();
                canvas.translate(this.mSideMargin, this.mScrollY + (HOLD_THRESHOLD / 3));
                layout.draw(canvas);
                canvas.restoreToCount(saveCount);
            }
        }
    }

    private TextDirectionHeuristic getTextDirectionHeuristic() {
        switch (getLayoutDirection()) {
            case 1:
                return TextDirectionHeuristics.RTL;
            default:
                return TextDirectionHeuristics.LTR;
        }
    }

    /* renamed from: android.widget.AbsListView$5 */
    class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsListView.this.mFlingRunnable != null) {
                AbsListView.this.mFlingRunnable.endFling();
            }
            if (AbsListView.this.mScrollY != 0) {
                AbsListView.this.mHoldingMode = false;
                AbsListView.this.mScrollY = 0;
                AbsListView.this.invalidateParentCaches();
                AbsListView.this.finishGlows();
                AbsListView.this.lambda$onDrawScrollBars$5();
                AbsListView.this.mTouchMode = -1;
                AbsListView.this.reportScrollStateChange(-1);
            }
        }
    }

    /* renamed from: android.widget.AbsListView$6 */
    class AnonymousClass6 implements Runnable {
        AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.mHoldingMode = false;
            if (AbsListView.this.mFlingRunnable != null) {
                AbsListView.this.removeCallbacks(AbsListView.this.mFlingRunnable);
                AbsListView.this.mFlingRunnable.endFling();
            }
            if (AbsListView.this.mPositionScroller != null) {
                AbsListView.this.mPositionScroller.stop();
            }
            AbsListView.this.mTouchMode = 5;
            AbsListView.this.reportScrollStateChange(2);
            if (AbsListView.this.mFlingRunnable == null) {
                AbsListView.this.mFlingRunnable = AbsListView.this.new FlingRunnable();
            }
            AbsListView.this.mFlingRunnable.startSpringback();
        }
    }

    /* renamed from: android.widget.AbsListView$7 */
    class AnonymousClass7 extends BroadcastReceiver {
        AnonymousClass7() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            if (AbsListView.MINSCREEN_ACTION.equals(intent.getAction()) && AbsListView.this.mHoldingMode) {
                AbsListView.this.post(AbsListView.this.mSpringBackRunnable);
            }
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (this.mHoldingMode) {
            post(this.mEndFlingRunnable);
        }
    }

    private boolean isSystemApp() {
        try {
            String packageName = getContext().getPackageName();
            boolean isSystemPackageName = packageName.contains("com.android.") || packageName.contains("com.bbk.") || packageName.contains("com.vivo.") || packageName.contains("com.iqoo.") || packageName.contains("com.mediatek.") || packageName.contains("com.qualcomm.") || packageName.equals("android") || packageName.contains("com.quicinc.") || packageName.contains("com.baidu.input_bbk.");
            if (isSystemPackageName) {
                return true;
            }
            ApplicationInfo applicationInfo = getContext().getApplicationInfo();
            if ((applicationInfo.flags & 1) == 0) {
                if ((applicationInfo.flags & 128) == 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isMinScreen() throws SecurityException {
        if (Settings.System.getInt(getContext().getContentResolver(), "vivo_mini_screen_gesture_enable", 1) == 1) {
            ActivityManager activityManager = (ActivityManager) getContext().getSystemService("activity");
            List<ActivityManager.RunningServiceInfo> services = activityManager.getRunningServices(Integer.MAX_VALUE);
            if (services == null) {
                return false;
            }
            for (ActivityManager.RunningServiceInfo runningServiceInfo : services) {
                if (runningServiceInfo.service.getClassName().equals("com.vivo.minscreen.service.MinScreenService") && runningServiceInfo.started) {
                    return true;
                }
            }
        }
        return false;
    }

    public void springBack() {
        if (this.mHoldingMode) {
            removeCallbacks(this.mEndFlingRunnable);
            post(this.mEndFlingRunnable);
        }
    }

    private void refreshHoldModeEnableState() {
        int[] pos = new int[2];
        getLocationOnScreen(pos);
        this.mHoldingModeClientSetEnabled = false;
        this.mHoldingModeEnabled = false;
        if (!"rom_2.0".equals(sRomVersion) && sScreenSizeSatisfied) {
            if (this.mHoldingModeClientSetEnabled && this.mIsSystemApp && !isMinScreen()) {
                Configuration config = getContext().getResources().getConfiguration();
                if (config.orientation == 2) {
                    if (this.mHoldingMode) {
                        post(this.mEndFlingRunnable);
                    }
                    this.mHoldingModeEnabled = false;
                } else {
                    this.mHoldingModeEnabled = true;
                }
                if (this.mHoldingModeEnabled) {
                    if (pos[1] > HOLD_MAX_POSITION_Y || getHeight() < HOLD_MIN_HEIGHT || getChildCount() <= 0) {
                        this.mHoldingModeEnabled = false;
                    } else {
                        this.mHoldingModeEnabled = true;
                    }
                }
                if (this.mHoldingModeEnabled) {
                    int count = getChildCount();
                    int i = 0;
                    while (true) {
                        if (i > count - 1) {
                            break;
                        }
                        View child = getChildAt(i);
                        if (child.getVisibility() == 0) {
                            this.mHoldingModeEnabled = true;
                            break;
                        } else {
                            this.mHoldingModeEnabled = false;
                            i++;
                        }
                    }
                }
            } else {
                this.mHoldingModeEnabled = false;
            }
        }
        if (this.mHoldingModeEnabled) {
            this.mOverscrollDistance = HOLD_THRESHOLD;
        } else {
            this.mOverscrollDistance = this.mOriginalOverscrollDistance;
        }
        if (this.mEnableSpringEffect) {
            this.mOverflingDistance = this.mOverscrollDistance;
        }
    }

    public void setOnCeilingScrollChangeListener(OnCeilingScrollListener l) {
        this.mOnCeilingScrollListener = l;
    }

    @Override // android.view.View
    public boolean isInLayout() {
        return this.mInLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean onKeyScrollTopBack() {
        VLog.d(TAG, "AbsListView onKeyScrollTopBack mFirstPosition: " + this.mFirstPosition + " mTouchMode:" + this.mTouchMode + " mScrollTopBack:" + this.mScrollTopBack + " getChildCount:" + getChildCount() + " :" + getClass().getName());
        if (this.mScrollTopBack) {
            return false;
        }
        if (this.mIsSystemApp && this.mTouchMode != 3 && this.mTouchMode != 5) {
            scrollTopBack();
            return true;
        }
        if (!this.mIsSystemApp) {
            int maxPos = getChildCount() * 4;
            if (getFirstVisiblePosition() > maxPos) {
                setSelection(maxPos);
            }
            smoothScrollToPosition(0);
            return true;
        }
        return true;
    }

    public void scrollTopBack() {
        int listScrollHeight;
        VLog.d(TAG, "AbsListView onScrollTopBack mFirstPosition: " + this.mFirstPosition + " mScrollTopBack:" + this.mScrollTopBack);
        if (!this.mScrollTopBack) {
            this.mScrollTopBack = true;
            this.mEnableSpringEffectBack = this.mEnableSpringEffect;
            boolean isLastFinished = true;
            if (this.mFlingRunnable != null) {
                OverScroller scroller = this.mFlingRunnable.mScroller;
                isLastFinished = scroller.isFinished();
            }
            setSpringEffect(false);
            if (this.mFirstPosition >= 0 && this.mVivoAbsListView != null && (listScrollHeight = this.mVivoAbsListView.getListScrollHeight(this, this.mFirstPosition)) > 0) {
                if (this.mTouchMode == 6 && this.mFlingRunnable != null && !isLastFinished && this.mScrollY != 0) {
                    this.mFlingRunnable.endFling();
                    this.mScrollY = 0;
                    this.mFlingRunnable.mEadgeReached = false;
                }
                if (listScrollHeight > 15000) {
                    smoothScrollToPosition(0);
                } else {
                    smoothScrollBy((this.mScrollSnap + listScrollHeight) * (-1), this.SCROLL_DURATION);
                }
            }
        }
    }

    public void scrollTopBack(int scrollDistence) {
        VLog.d(TAG, "AbsListView onScrollTopBack mFirstPosition: " + this.mFirstPosition + " scrollDistence:" + scrollDistence + " mScrollTopBack:" + this.mScrollTopBack);
        if (!this.mScrollTopBack) {
            this.mScrollTopBack = true;
            this.mEnableSpringEffectBack = this.mEnableSpringEffect;
            boolean isLastFinished = true;
            if (this.mFlingRunnable != null) {
                OverScroller scroller = this.mFlingRunnable.mScroller;
                isLastFinished = scroller.isFinished();
            }
            setSpringEffect(false);
            if (this.mFirstPosition >= 0 && this.mVivoAbsListView != null && scrollDistence > 0) {
                if (this.mTouchMode == 6 && this.mFlingRunnable != null && !isLastFinished && this.mScrollY != 0) {
                    this.mFlingRunnable.endFling();
                    this.mScrollY = 0;
                    this.mFlingRunnable.mEadgeReached = false;
                }
                if (scrollDistence > 15000) {
                    smoothScrollToPosition(0);
                } else {
                    smoothScrollBy((this.mScrollSnap + scrollDistence) * (-1), this.SCROLL_DURATION);
                }
            }
        }
    }

    /* renamed from: android.widget.AbsListView$8 */
    class AnonymousClass8 implements Runnable {
        final /* synthetic */ int val$childIndex;

        AnonymousClass8(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.hidlightBackgroundInternal(i);
        }
    }

    public void highlightBackground(int childIndex) {
        VLog.d(TAG, "highlightBackground childIndex: " + childIndex);
        postDelayed(new Runnable() { // from class: android.widget.AbsListView.8
            final /* synthetic */ int val$childIndex;

            AnonymousClass8(int childIndex2) {
                i = childIndex2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbsListView.this.hidlightBackgroundInternal(i);
            }
        }, this.mHighlightDelay);
    }

    /* renamed from: android.widget.AbsListView$9 */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ int val$childIndex;

        AnonymousClass9(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsListView.this.hidlightBackgroundInternal(i);
        }
    }

    public void highlightBackground(int childIndex, long postDelay) {
        VLog.d(TAG, "highlightBackground childIndex: " + childIndex + " postDelay:" + postDelay);
        postDelayed(new Runnable() { // from class: android.widget.AbsListView.9
            final /* synthetic */ int val$childIndex;

            AnonymousClass9(int childIndex2) {
                i = childIndex2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbsListView.this.hidlightBackgroundInternal(i);
            }
        }, postDelay);
    }

    public void hidlightBackgroundInternal(int childIndex) {
        VLog.d(TAG, "hidlightBackgroundInternal childIndex: " + childIndex + " firstVisiblePosition:" + getFirstVisiblePosition());
        int childIndex2 = childIndex - getFirstVisiblePosition();
        if (childIndex2 < 0) {
            VLog.d(TAG, "childIndex is less than zero");
            return;
        }
        this.mChildView = getChildAt(childIndex2);
        if (this.mChildView == null) {
            VLog.d(TAG, "hidlightBackgroundInternal can't get child, pls check childIndex.");
            return;
        }
        int color = this.mContext.getColor(50856007);
        this.mHighlightColorStart = getColorWithAlpha(0.0f, color);
        this.mHighlightColorEnd = getColorWithAlpha(0.2f, color);
        this.mPreHightlightBackground = this.mChildView.getBackground();
        PathInterpolator hidlightInInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 0.1f);
        ValueAnimator hidlightIn = ValueAnimator.ofArgb(this.mHighlightColorStart, this.mHighlightColorEnd);
        hidlightIn.setInterpolator(hidlightInInterpolator);
        hidlightIn.setDuration(this.mHighlightInDuration);
        hidlightIn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsListView.10
            AnonymousClass10() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                VLog.d(AbsListView.TAG, "hidlightInInterpolator onAnimationUpdate " + animation.getAnimatedValue());
                if (AbsListView.this.mColorDrawale == null) {
                    AbsListView.this.mColorDrawale = new ColorDrawable(((Integer) animation.getAnimatedValue()).intValue());
                } else {
                    AbsListView.this.mColorDrawale.setColor(((Integer) animation.getAnimatedValue()).intValue());
                }
                AbsListView.this.mChildView.setBackground(AbsListView.this.mColorDrawale);
            }
        });
        PathInterpolator hidlightOutInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        ValueAnimator hidlightOut = ValueAnimator.ofArgb(this.mHighlightColorEnd, this.mHighlightColorStart);
        hidlightOut.setInterpolator(hidlightOutInterpolator);
        hidlightOut.setDuration(this.mHighlightOutDuration);
        hidlightOut.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.widget.AbsListView.11
            AnonymousClass11() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                VLog.d(AbsListView.TAG, "hidlightOutInterpolator onAnimationUpdate " + animation.getAnimatedValue());
                if (AbsListView.this.mColorDrawale == null) {
                    AbsListView.this.mColorDrawale = new ColorDrawable(((Integer) animation.getAnimatedValue()).intValue());
                } else {
                    AbsListView.this.mColorDrawale.setColor(((Integer) animation.getAnimatedValue()).intValue());
                }
                AbsListView.this.mChildView.setBackground(AbsListView.this.mColorDrawale);
            }
        });
        hidlightOut.addListener(new Animator.AnimatorListener() { // from class: android.widget.AbsListView.12
            AnonymousClass12() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                VLog.d(AbsListView.TAG, "hidlightOutInterpolator onAnimationEnd " + AbsListView.this.mPreHightlightBackground);
                AbsListView.this.mChildView.setBackground(AbsListView.this.mPreHightlightBackground);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        AnimatorSet hidlightInOut = new AnimatorSet();
        hidlightInOut.playSequentially(hidlightIn, hidlightOut);
        hidlightInOut.start();
    }

    /* renamed from: android.widget.AbsListView$10 */
    class AnonymousClass10 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass10() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            VLog.d(AbsListView.TAG, "hidlightInInterpolator onAnimationUpdate " + animation.getAnimatedValue());
            if (AbsListView.this.mColorDrawale == null) {
                AbsListView.this.mColorDrawale = new ColorDrawable(((Integer) animation.getAnimatedValue()).intValue());
            } else {
                AbsListView.this.mColorDrawale.setColor(((Integer) animation.getAnimatedValue()).intValue());
            }
            AbsListView.this.mChildView.setBackground(AbsListView.this.mColorDrawale);
        }
    }

    /* renamed from: android.widget.AbsListView$11 */
    class AnonymousClass11 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass11() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            VLog.d(AbsListView.TAG, "hidlightOutInterpolator onAnimationUpdate " + animation.getAnimatedValue());
            if (AbsListView.this.mColorDrawale == null) {
                AbsListView.this.mColorDrawale = new ColorDrawable(((Integer) animation.getAnimatedValue()).intValue());
            } else {
                AbsListView.this.mColorDrawale.setColor(((Integer) animation.getAnimatedValue()).intValue());
            }
            AbsListView.this.mChildView.setBackground(AbsListView.this.mColorDrawale);
        }
    }

    /* renamed from: android.widget.AbsListView$12 */
    class AnonymousClass12 implements Animator.AnimatorListener {
        AnonymousClass12() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            VLog.d(AbsListView.TAG, "hidlightOutInterpolator onAnimationEnd " + AbsListView.this.mPreHightlightBackground);
            AbsListView.this.mChildView.setBackground(AbsListView.this.mPreHightlightBackground);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }

    private int getColorWithAlpha(float alpha, int baseColor) {
        int a = Math.min(255, Math.max(0, (int) (255.0f * alpha))) << 24;
        int rgb = 16777215 & baseColor;
        return a + rgb;
    }

    public void setPressDuration(int duration) {
        this.pressDuration = duration;
    }

    public int getPressDuration() {
        return this.pressDuration == -1 ? ViewConfiguration.getPressedStateDuration() : this.pressDuration;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.isOs2_0 && this.mFastScroll != null && this.mFastScrollEnabled) {
            if (this.mScrollY < 0) {
                this.mFastScroll.setThumbOffset(this.mScrollY, true);
            } else if (this.mScrollY > 0) {
                this.mFastScroll.setThumbOffset(this.mScrollY, false);
            }
        }
    }

    public void setSpringEffectRely(boolean rely) {
        this.mSpringEffectRely = rely;
    }

    private void performExClickIfNeed(MotionEvent ev) {
        int motionPosition = this.mScrollingClickPostion;
        View child = getChildAt(motionPosition - this.mFirstPosition);
        int touchSlop = ViewConfiguration.getTouchSlop();
        float deltaX = Math.abs(ev.getRawX() - this.mLastDownRawX);
        float deltaY = Math.abs(ev.getRawY() - this.mLastDownRawY);
        VLog.d(TAG, "performExClickIfNeed click deltaX:" + deltaX + " deltaY:" + deltaY + " touchSlop:" + touchSlop + " mScrollSpeed:" + this.mScrollSpeed + " speedThreshold:160 mScrollingClickPostion:" + this.mScrollingClickPostion + " child:" + child + " mIsSystemApp:" + this.mIsSystemApp);
        if (child != null && deltaX <= touchSlop && deltaY <= touchSlop && this.mScrollSpeed <= 160 && this.mIsSystemApp) {
            float x = ev.getX();
            boolean inList = x > ((float) this.mListPadding.left) && x < ((float) (getWidth() - this.mListPadding.right));
            VLog.d(TAG, " x:" + x + " inList:" + inList + " mListPadding:" + this.mListPadding.toString() + " getWidth():" + getWidth() + " child.hasExplicitFocusable():" + child.hasExplicitFocusable());
            if (inList && !child.hasExplicitFocusable()) {
                if (this.mScrollingPerformClick == null) {
                    this.mScrollingPerformClick = new PerformClick();
                }
                PerformClick performClick = this.mScrollingPerformClick;
                performClick.mClickMotionPosition = this.mScrollingClickPostion;
                performClick.mIsScrollingClick = true;
                performClick.rememberWindowAttachCount();
                setSelectedPositionInt(this.mScrollingClickPostion);
                layoutChildren();
                child.setPressed(true);
                positionSelector(this.mScrollingClickPostion, child);
                setPressed(true);
                if (this.mSelector != null) {
                    Drawable d = this.mSelector.getCurrent();
                    if (d != null && (d instanceof TransitionDrawable)) {
                        ((TransitionDrawable) d).resetTransition();
                    }
                    this.mSelector.setHotspot(x, ev.getY());
                }
                this.mResurrectToPosition = this.mScrollingClickPostion;
                performClick.run();
                this.mTouchMode = -1;
                if (this.mFlingRunnable != null) {
                    this.mFlingRunnable.endFling();
                }
                if (this.mPositionScroller != null) {
                    this.mPositionScroller.stop();
                }
            }
        }
    }
}
