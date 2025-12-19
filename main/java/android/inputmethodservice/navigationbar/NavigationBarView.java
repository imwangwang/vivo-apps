package android.inputmethodservice.navigationbar;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.InputMethodService;
import android.os.Bundle;
import android.os.Debug;
import android.os.FtBuild;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.FtDeviceInfo;
import android.util.FtFeature;
import android.util.SparseArray;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.internal.R;
import com.android.internal.inputmethod.InputMethodInfoSafeList;
import com.vivo.common.utils.VLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class NavigationBarView extends FrameLayout {
    private static final boolean DEBUG = false;
    public static final String EXTRA_FRAGMENT_ARG_KEY = ":settings:fragment_args_key";
    public static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private static final String TAG = "NavBarView";
    private View.OnLayoutChangeListener layoutChangeListener;
    private KeyButtonDrawable mBackIcon;
    private final SparseArray<ButtonDispatcher> mButtonDispatchers;
    private Configuration mConfiguration;
    private int mCurrentRotation;
    View mCurrentView;
    private final int mDarkIconColor;
    private final DeadZone mDeadZone;
    private boolean mDeadZoneConsuming;
    private int mDefaultListViewItemColor;
    private int mDefaultTextTitleColor;
    int mDisabledFlags;
    private Handler mHandler;
    private View mHorizontal;
    private KeyButtonDrawable mImeSwitcherIcon;
    private InputMethodManager mImm;
    private boolean mInScrollMode;
    private HashMap<Integer, Integer> mInputMethodIndexMap;
    private List<InputMethodInfo> mInputMethodList;
    private boolean mIsSupportQuickSwitchIme;
    private View mLastListViewItem;
    private int mLastLongPressMoveSelect;
    private long mLastScrollTime;
    private int mLastSelectIndex;
    private View mLastSelectView;
    private Context mLightContext;
    private final int mLightIconColor;
    boolean mListViewItemSelectedNightMode;
    private final int[] mListViewLocation;
    int mListViewTouchX;
    int mListViewTouchY;
    private final int mNavBarMode;
    int mNavigationIconHints;
    private NavigationBarInflaterView mNavigationInflaterView;
    private View mPopupView;
    private PopupWindow mPopupWindow;
    private int mScrollDistance;
    private Runnable mScrollRunnable;
    private Runnable mScrollToTopRunnable;
    private final int[] mScrollViewLocation;
    private int mScrollX;
    private int mScrollY;
    private InputMethodService mService;
    private final int[] mTextViewLocation;
    boolean mTitleSelect;
    float mTitleX;
    float mTitleY;
    private Configuration mTmpLastConfiguration;
    private final int[] mTmpLocation;
    private int mTouchDownX;
    private int mTouchDownY;
    private static final Interpolator FAST_OUT_SLOW_IN = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    private static int mHotSpaceScrollArea = 150;
    private static int mLongPressScrollTime = 400;

    public NavigationBarView(final Context context, AttributeSet attrs) {
        boolean z;
        super(context, attrs);
        this.mCurrentView = null;
        this.mCurrentRotation = -1;
        this.mDisabledFlags = 0;
        this.mNavigationIconHints = 1;
        this.mNavBarMode = 2;
        this.mDeadZoneConsuming = false;
        this.mButtonDispatchers = new SparseArray<>();
        this.mTmpLocation = new int[2];
        this.mTextViewLocation = new int[2];
        this.mListViewLocation = new int[2];
        this.mScrollViewLocation = new int[2];
        this.mDefaultTextTitleColor = -1;
        this.mDefaultListViewItemColor = -1;
        this.mLastSelectIndex = -100;
        this.mLastLongPressMoveSelect = -1;
        this.mScrollX = -1;
        this.mScrollY = -1;
        this.mLastScrollTime = -1L;
        this.mInScrollMode = false;
        this.mScrollDistance = 0;
        this.mIsSupportQuickSwitchIme = false;
        this.mScrollRunnable = new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.1
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ImeQuickSwitchScrollView scrollViewIme = (ImeQuickSwitchScrollView) NavigationBarView.this.mPopupView.findViewById(51183962);
                int itemHeight = NavigationBarUtils.dpToPx(48.0f, NavigationBarView.this.getResources());
                VLog.d(NavigationBarView.TAG, "will mScrollRunnable view height is " + scrollViewIme.getHeight());
                scrollViewIme.slowSmoothScrollTo(0, (NavigationBarView.this.mInputMethodList.size() - 5) * itemHeight, (NavigationBarView.this.mInputMethodList.size() - 5) * 150);
            }
        };
        this.mScrollToTopRunnable = new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.2
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int itemHeight = NavigationBarUtils.dpToPx(48.0f, NavigationBarView.this.getResources());
                ImeQuickSwitchScrollView scrollViewIme = (ImeQuickSwitchScrollView) NavigationBarView.this.mPopupView.findViewById(51183962);
                VLog.d(NavigationBarView.TAG, "will mScrollToTopRunnable  height is " + scrollViewIme.getHeight());
                scrollViewIme.slowSmoothScrollTo(0, (-itemHeight) * (NavigationBarView.this.mInputMethodList.size() - 5), (NavigationBarView.this.mInputMethodList.size() - 5) * 150);
            }
        };
        this.mInputMethodIndexMap = new HashMap<>();
        this.mTitleX = -1.0f;
        this.mTitleY = -1.0f;
        this.mListViewTouchX = -1;
        this.mListViewTouchY = -1;
        this.mListViewItemSelectedNightMode = false;
        this.mTitleSelect = false;
        this.layoutChangeListener = new View.OnLayoutChangeListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.4
            AnonymousClass4() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View backgroundView, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
                try {
                    VLog.d(NavigationBarView.TAG, "will set setElevation ");
                    Class<?> clazz = Class.forName("android.view.View");
                    Method setLightSourceGeometryMethod = clazz.getMethod("setLightSourceGeometry", Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE);
                    Method setLightSourceAlphaMethod = clazz.getMethod("setLightSourceAlpha", Float.TYPE, Float.TYPE);
                    backgroundView.setElevation(228.0f);
                    setLightSourceGeometryMethod.setAccessible(true);
                    setLightSourceGeometryMethod.invoke(backgroundView, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(10000.0f), Float.valueOf(2650.0f));
                    setLightSourceAlphaMethod.setAccessible(true);
                    setLightSourceAlphaMethod.invoke(backgroundView, Float.valueOf(0.0f), Float.valueOf(0.13f));
                    backgroundView.lambda$onDrawScrollBars$5();
                } catch (Exception e) {
                    backgroundView.setElevation(228.0f);
                    backgroundView.setOutlineSpotShadowColor(66000000);
                    VLog.d(NavigationBarView.TAG, "setLightSourceGeometry: " + e);
                }
            }
        };
        this.mLightContext = context;
        this.mLightIconColor = -1;
        this.mDarkIconColor = -1728053248;
        this.mConfiguration = new Configuration();
        this.mTmpLastConfiguration = new Configuration();
        this.mConfiguration.updateFrom(context.getResources().getConfiguration());
        this.mButtonDispatchers.put(R.id.input_method_nav_back, new ButtonDispatcher(R.id.input_method_nav_back));
        this.mButtonDispatchers.put(R.id.input_method_nav_ime_switcher, new ButtonDispatcher(R.id.input_method_nav_ime_switcher));
        this.mButtonDispatchers.put(R.id.input_method_nav_home_handle, new ButtonDispatcher(R.id.input_method_nav_home_handle));
        this.mDeadZone = new DeadZone(this);
        try {
            ApplicationInfo info = context.getPackageManager().getApplicationInfo("com.android.settings", 128);
            if (info != null && info.metaData != null) {
                if (!info.metaData.getBoolean("com.vivo.settings.support.quick_switch_method", false) || FtBuild.isOverSeas() || !FtFeature.isFeatureSupport(FtFeature.FEATURE_QUCIK_SWITCH_IME)) {
                    z = false;
                } else {
                    z = true;
                }
                this.mIsSupportQuickSwitchIme = z;
            }
        } catch (Exception e) {
            VLog.d(TAG, "get settings meta-data error");
        }
        if (!supportQuickSwitchIme()) {
            getBackButton().setLongClickable(false);
            ButtonDispatcher imeSwitchButton = getImeSwitchButton();
            imeSwitchButton.setLongClickable(false);
            imeSwitchButton.setOnClickListener(new View.OnClickListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showInputMethodPicker();
                }
            });
            return;
        }
        ButtonDispatcher imeSwitchButton2 = getImeSwitchButton();
        this.mImm = (InputMethodManager) context.getSystemService(InputMethodManager.class);
        imeSwitchButton2.setLongClickable(true);
        imeSwitchButton2.setOnClickListener(new View.OnClickListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$new$0(context, view);
            }
        });
        imeSwitchButton2.setOnLongClickListener(new View.OnLongClickListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.lambda$new$1(context, view);
            }
        });
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ void lambda$new$0(Context context, View view) {
        showVivoQuickSwitchImeView(context, view, false);
    }

    public /* synthetic */ boolean lambda$new$1(Context context, View view) {
        return showVivoQuickSwitchImeViewLong(context, view, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return shouldDeadZoneConsumeTouchEvents(event) || super.onInterceptTouchEvent(event);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        shouldDeadZoneConsumeTouchEvents(event);
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean shouldDeadZoneConsumeTouchEvents(MotionEvent event) {
        int action = event.getActionMasked();
        if (action == 0) {
            this.mDeadZoneConsuming = false;
        }
        if (!this.mDeadZone.onTouchEvent(event) && !this.mDeadZoneConsuming) {
            return false;
        }
        switch (action) {
            case 0:
                this.mDeadZoneConsuming = true;
                return true;
            case 1:
            case 3:
                this.mDeadZoneConsuming = false;
                return true;
            case 2:
            default:
                return true;
        }
    }

    public View getCurrentView() {
        return this.mCurrentView;
    }

    public void forEachView(Consumer<View> consumer) {
        if (this.mHorizontal != null) {
            consumer.accept(this.mHorizontal);
        }
    }

    public ButtonDispatcher getBackButton() {
        return this.mButtonDispatchers.get(R.id.input_method_nav_back);
    }

    public ButtonDispatcher getImeSwitchButton() {
        return this.mButtonDispatchers.get(R.id.input_method_nav_ime_switcher);
    }

    public ButtonDispatcher getHomeHandle() {
        return this.mButtonDispatchers.get(R.id.input_method_nav_home_handle);
    }

    public SparseArray<ButtonDispatcher> getButtonDispatchers() {
        return this.mButtonDispatchers;
    }

    private void reloadNavIcons() {
        updateIcons(Configuration.EMPTY);
    }

    private void updateIcons(Configuration oldConfig) {
        boolean orientationChange = oldConfig.orientation != this.mConfiguration.orientation;
        boolean densityChange = oldConfig.densityDpi != this.mConfiguration.densityDpi;
        boolean dirChange = oldConfig.getLayoutDirection() != this.mConfiguration.getLayoutDirection();
        if (densityChange || dirChange) {
            if (supportQuickSwitchIme()) {
                this.mImeSwitcherIcon = getDrawable(50464071);
            } else {
                this.mImeSwitcherIcon = getDrawable(R.drawable.ic_ime_switcher);
            }
        }
        if ((orientationChange && !supportQuickSwitchIme()) || densityChange || dirChange) {
            this.mBackIcon = getBackDrawable();
        }
    }

    private KeyButtonDrawable getBackDrawable() {
        if (supportQuickSwitchIme()) {
            return getDrawable(50464068);
        }
        KeyButtonDrawable drawable = getDrawable(R.drawable.ic_ime_nav_back);
        orientBackButton(drawable);
        return drawable;
    }

    public static boolean isGesturalMode(int mode) {
        return mode == 2;
    }

    private void orientBackButton(KeyButtonDrawable drawable) {
        float degrees;
        boolean useAltBack = (this.mNavigationIconHints & 1) != 0;
        boolean isRtl = this.mConfiguration.getLayoutDirection() == 1;
        float targetY = 0.0f;
        if (useAltBack) {
            degrees = isRtl ? 90 : -90;
        } else {
            degrees = 0.0f;
        }
        if (drawable.getRotation() == degrees) {
            return;
        }
        if (isGesturalMode(2)) {
            drawable.setRotation(degrees);
            return;
        }
        if (useAltBack) {
            targetY = -NavigationBarUtils.dpToPx(2.0f, getResources());
        }
        ObjectAnimator navBarAnimator = ObjectAnimator.ofPropertyValuesHolder(drawable, PropertyValuesHolder.ofFloat(KeyButtonDrawable.KEY_DRAWABLE_ROTATE, degrees), PropertyValuesHolder.ofFloat(KeyButtonDrawable.KEY_DRAWABLE_TRANSLATE_Y, targetY));
        navBarAnimator.setInterpolator(FAST_OUT_SLOW_IN);
        navBarAnimator.setDuration(200L);
        navBarAnimator.start();
    }

    private KeyButtonDrawable getDrawable(int icon) {
        return KeyButtonDrawable.create(this.mLightContext, this.mLightIconColor, this.mDarkIconColor, icon, true, null);
    }

    @Override // android.view.View
    public void setLayoutDirection(int layoutDirection) {
        reloadNavIcons();
        super.setLayoutDirection(layoutDirection);
    }

    public void setNavigationIconHints(int hints) {
        if (hints == this.mNavigationIconHints) {
            return;
        }
        if ((hints & 1) != 0) {
        }
        if ((this.mNavigationIconHints & 1) != 0) {
        }
        this.mNavigationIconHints = hints;
        updateNavButtonIcons();
    }

    private void updateNavButtonIcons() {
        KeyButtonDrawable backIcon = this.mBackIcon;
        if (!supportQuickSwitchIme()) {
            orientBackButton(backIcon);
        }
        getBackButton().setImageDrawable(backIcon);
        getImeSwitchButton().setImageDrawable(this.mImeSwitcherIcon);
        boolean imeSwitcherVisible = (this.mNavigationIconHints & 4) != 0;
        getImeSwitchButton().setVisibility(imeSwitcherVisible ? 0 : 4);
        getBackButton().setVisibility(0);
        getHomeHandle().setVisibility(4);
    }

    private Display getContextDisplay() {
        return getContext().getDisplay();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mNavigationInflaterView = (NavigationBarInflaterView) findViewById(R.id.input_method_nav_inflater);
        this.mNavigationInflaterView.setButtonDispatchers(this.mButtonDispatchers);
        updateOrientationViews();
        reloadNavIcons();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.mDeadZone.onDraw(canvas);
        super.onDraw(canvas);
    }

    private void updateOrientationViews() {
        this.mHorizontal = findViewById(R.id.input_method_nav_horizontal);
        updateCurrentView();
    }

    private void updateCurrentView() {
        resetViews();
        this.mCurrentView = this.mHorizontal;
        this.mCurrentView.setVisibility(0);
        this.mCurrentRotation = getContextDisplay().getRotation();
        this.mNavigationInflaterView.setAlternativeOrder(this.mCurrentRotation == 1);
        this.mNavigationInflaterView.updateButtonDispatchersCurrentView();
    }

    private void resetViews() {
        this.mHorizontal.setVisibility(8);
    }

    private void reorient() {
        updateCurrentView();
        NavigationBarFrame frame = (NavigationBarFrame) getRootView().findViewByPredicate(new Predicate() { // from class: android.inputmethodservice.navigationbar.NavigationBarView$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NavigationBarView.lambda$reorient$3((View) obj);
            }
        });
        frame.setDeadZone(this.mDeadZone);
        this.mDeadZone.onConfigurationChanged(this.mCurrentRotation);
        if (!isLayoutDirectionResolved()) {
            resolveLayoutDirection();
        }
        updateNavButtonIcons();
    }

    static /* synthetic */ boolean lambda$reorient$3(View view) {
        return view instanceof NavigationBarFrame;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        this.mTmpLastConfiguration.updateFrom(this.mConfiguration);
        int changes = this.mConfiguration.updateFrom(newConfig);
        if (changes != 0 && this.mPopupWindow != null && this.mPopupWindow.isShowing()) {
            this.mPopupWindow.dismiss();
        }
        updateIcons(this.mTmpLastConfiguration);
        if (this.mTmpLastConfiguration.densityDpi != this.mConfiguration.densityDpi || this.mTmpLastConfiguration.getLayoutDirection() != this.mConfiguration.getLayoutDirection()) {
            updateNavButtonIcons();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
        reorient();
        updateNavButtonIcons();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < this.mButtonDispatchers.size(); i++) {
            this.mButtonDispatchers.valueAt(i).onDestroy();
        }
    }

    public void setDarkIntensity(float intensity) {
        for (int i = 0; i < this.mButtonDispatchers.size(); i++) {
            this.mButtonDispatchers.valueAt(i).setDarkIntensity(intensity);
        }
    }

    public void setService(InputMethodService service) {
        this.mService = service;
        if (getImeSwitchButton().getCurrentView() instanceof KeyButtonView) {
            ((KeyButtonView) getImeSwitchButton().getCurrentView()).setNavigationBarView(this);
        }
    }

    public boolean supportQuickSwitchIme() {
        return this.mIsSupportQuickSwitchIme;
    }

    public void resetSystemUiFlag() {
        if (this.mPopupView != null) {
            this.mPopupView.setSystemUiVisibility(0);
        }
    }

    public void sendEventData(MotionEvent event) {
        Drawable nightmodeDefaultBackgroundTitle;
        Drawable defaultBackgroundTitle;
        Drawable nightmodeDefaultBackgroundTitle2;
        Drawable defaultBackgroundTitle2;
        Drawable defaultBackgroundList;
        String str;
        char c;
        String str2;
        String str3;
        int i;
        int i2;
        Drawable defaultBackgroundTitle3;
        View listViewItem;
        Drawable selectBackgroundList;
        Drawable nightmodeSelectBackgroundList;
        int i3;
        int i4;
        if (this.mPopupView != null && supportQuickSwitchIme()) {
            int[] loc = this.mTmpLocation;
            this.mPopupView.getLocationOnScreen(loc);
            int popHeight = this.mPopupView.getHeight();
            int popWidth = this.mPopupView.getWidth();
            int[] textViewLocation = this.mTextViewLocation;
            int[] listViewLocation = this.mListViewLocation;
            int[] iArr = this.mScrollViewLocation;
            TextView textTitle = (TextView) this.mPopupView.findViewById(51183820);
            ImeEnabledListView listView = (ImeEnabledListView) this.mPopupView.findViewById(51183871);
            ImeQuickSwitchScrollView scrollViewIme = (ImeQuickSwitchScrollView) this.mPopupView.findViewById(51183962);
            int titleHeight = textTitle.getHeight();
            scrollViewIme.getHeight();
            listView.getHeight();
            textTitle.getLocationOnScreen(textViewLocation);
            listView.getLocationOnScreen(listViewLocation);
            scrollViewIme.getLocationOnScreen(this.mScrollViewLocation);
            boolean inNightMode = (this.mService.getResources().getConfiguration().uiMode & 48) == 32;
            Drawable defaultBackgroundTitle4 = this.mContext.getDrawable(50464175);
            Drawable selectBackgroundTitle = this.mContext.getDrawable(50464177);
            Drawable nightmodeSelectBackgroundTitle = this.mContext.getDrawable(50464178);
            Drawable nightmodeDefaultBackgroundTitle3 = this.mContext.getDrawable(50464176);
            Drawable defaultBackgroundList2 = this.mContext.getDrawable(50464171);
            Drawable nightmodeDefaultBackgroundList = this.mContext.getDrawable(50464172);
            Drawable selectBackgroundList2 = this.mContext.getDrawable(50464173);
            Drawable nightmodeSelectBackgroundList2 = this.mContext.getDrawable(50464174);
            int currentY = (int) event.getRawY();
            int currentX = (int) event.getRawX();
            if (this.mInputMethodList != null) {
                if (currentY > loc[1] && currentY < loc[1] + popHeight && currentX > loc[0] && currentX < loc[0] + popWidth) {
                    if (this.mInputMethodList.size() < 6) {
                        if (currentY < loc[1] + titleHeight) {
                            if (this.mLastSelectIndex == -100 || listView.getChildAt(this.mLastSelectIndex) == null) {
                                i3 = -1;
                            } else {
                                if (!inNightMode) {
                                    listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#FFFFFF"));
                                } else {
                                    listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#000000"));
                                }
                                i3 = -1;
                                this.mInputMethodIndexMap.put(Integer.valueOf(this.mLastSelectIndex), -1);
                            }
                            if (this.mDefaultTextTitleColor == i3) {
                                Vibrator vibrator = (Vibrator) getContext().getSystemService(Context.VIBRATOR_SERVICE);
                                vibrator.vibrate(30L);
                                if (!inNightMode) {
                                    textTitle.setBackgroundDrawable(selectBackgroundTitle);
                                } else {
                                    textTitle.setBackgroundDrawable(nightmodeSelectBackgroundTitle);
                                }
                                i4 = 1;
                                this.mDefaultTextTitleColor = 1;
                            } else {
                                i4 = 1;
                            }
                            if (event.getAction() == i4) {
                                this.mPopupWindow.dismiss();
                                Intent intent = new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS);
                                Bundle args = new Bundle();
                                args.putString(EXTRA_FRAGMENT_ARG_KEY, "quick_switch_inputmethod");
                                intent.putExtra(EXTRA_SHOW_FRAGMENT_ARGUMENTS, args);
                                intent.setPackage("com.android.settings");
                                intent.setFlags(268435456);
                                this.mContext.startActivity(intent);
                                return;
                            }
                            return;
                        }
                        if (currentY > listViewLocation[1]) {
                            if (this.mDefaultTextTitleColor != 1) {
                                defaultBackgroundTitle3 = defaultBackgroundTitle4;
                            } else {
                                if (!inNightMode) {
                                    defaultBackgroundTitle3 = defaultBackgroundTitle4;
                                    textTitle.setBackgroundDrawable(defaultBackgroundTitle3);
                                } else {
                                    textTitle.setBackgroundDrawable(nightmodeDefaultBackgroundTitle3);
                                    defaultBackgroundTitle3 = defaultBackgroundTitle4;
                                }
                                this.mDefaultTextTitleColor = -1;
                            }
                            int index = getItemViewAtPosition(listView, event, listViewLocation);
                            View listViewItem2 = listView.getChildAt(index);
                            if (listViewItem2 != null) {
                                if (this.mInputMethodIndexMap.get(Integer.valueOf(index)).intValue() != -1) {
                                    listViewItem = listViewItem2;
                                } else {
                                    if (this.mLastSelectIndex != -100 && this.mLastSelectIndex != index && listView.getChildAt(this.mLastSelectIndex) != null) {
                                        if (this.mLastSelectIndex == this.mInputMethodList.size() - 1) {
                                            if (!inNightMode) {
                                                listView.getChildAt(this.mLastSelectIndex).setBackgroundDrawable(defaultBackgroundList2);
                                            } else {
                                                listView.getChildAt(this.mLastSelectIndex).setBackgroundDrawable(nightmodeDefaultBackgroundList);
                                            }
                                        } else if (inNightMode) {
                                            listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#000000"));
                                        } else {
                                            listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#FFFFFF"));
                                        }
                                        this.mInputMethodIndexMap.put(Integer.valueOf(this.mLastSelectIndex), -1);
                                    }
                                    if (index == this.mInputMethodList.size() - 1) {
                                        if (!inNightMode) {
                                            selectBackgroundList = selectBackgroundList2;
                                            listViewItem2.setBackgroundDrawable(selectBackgroundList);
                                            nightmodeSelectBackgroundList = nightmodeSelectBackgroundList2;
                                        } else {
                                            selectBackgroundList = selectBackgroundList2;
                                            nightmodeSelectBackgroundList = nightmodeSelectBackgroundList2;
                                            listViewItem2.setBackgroundDrawable(nightmodeSelectBackgroundList);
                                        }
                                    } else {
                                        selectBackgroundList = selectBackgroundList2;
                                        nightmodeSelectBackgroundList = nightmodeSelectBackgroundList2;
                                        if (!inNightMode) {
                                            listViewItem2.setBackgroundColor(Color.parseColor("#14000000"));
                                        } else {
                                            listViewItem2.setBackgroundColor(Color.parseColor("#26FFFFFF"));
                                        }
                                    }
                                    Vibrator vibrator1 = (Vibrator) getContext().getSystemService(Context.VIBRATOR_SERVICE);
                                    listViewItem = listViewItem2;
                                    vibrator1.vibrate(30L);
                                    this.mInputMethodIndexMap.put(Integer.valueOf(index), 1);
                                    VLog.d(TAG, "change item color " + this.mInputMethodIndexMap);
                                }
                                this.mLastSelectIndex = index;
                            } else {
                                listViewItem = listViewItem2;
                            }
                            if (event.getAction() == 1) {
                                this.mService.setInputMethodForQuickSwitch(this.mInputMethodList.get(index).getId());
                                this.mImm.reprotSelectInputMethodItemInfo(1, this.mService.getPackageName(), this.mInputMethodList.get(index).getPackageName(), 2);
                                this.mPopupWindow.dismiss();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int action = event.getActionMasked();
                    char c2 = 1;
                    if (action == 1) {
                        str = "com.android.settings";
                        c2 = 1;
                        VLog.d(TAG, "current y is " + currentY + ", textViewLocation is " + textViewLocation[1] + ", listViewLocation is " + listViewLocation[1] + ", mDefaultTextTitleColor is " + this.mDefaultTextTitleColor);
                    } else {
                        str = "com.android.settings";
                    }
                    if (currentY <= textViewLocation[c2] || currentY >= listViewLocation[c2]) {
                        if (currentY > listViewLocation[1]) {
                            if (this.mDefaultTextTitleColor == 1) {
                                if (inNightMode) {
                                    textTitle.setBackgroundColor(Color.parseColor("#000000"));
                                } else {
                                    textTitle.setBackgroundColor(Color.parseColor("#FFFFFF"));
                                }
                                this.mDefaultTextTitleColor = -1;
                            }
                            int index2 = getItemViewAtPosition(listView, event, listViewLocation);
                            View listViewItem3 = listView.getChildAt(index2);
                            if (listViewItem3 == null) {
                                str2 = TAG;
                            } else {
                                if (this.mInputMethodIndexMap.get(Integer.valueOf(index2)).intValue() != -1) {
                                    str2 = TAG;
                                } else {
                                    if (this.mLastSelectIndex != -100 && this.mLastSelectIndex != index2 && listView.getChildAt(this.mLastSelectIndex) != null) {
                                        if (inNightMode) {
                                            listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#000000"));
                                        } else {
                                            listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#FFFFFF"));
                                        }
                                        this.mInputMethodIndexMap.put(Integer.valueOf(this.mLastSelectIndex), -1);
                                    }
                                    if (!inNightMode) {
                                        listViewItem3.setBackgroundColor(Color.parseColor("#14000000"));
                                    } else {
                                        listViewItem3.setBackgroundColor(Color.parseColor("#26FFFFFF"));
                                    }
                                    Vibrator vibrator12 = (Vibrator) getContext().getSystemService(Context.VIBRATOR_SERVICE);
                                    vibrator12.vibrate(30L);
                                    this.mInputMethodIndexMap.put(Integer.valueOf(index2), 1);
                                    String str4 = "change item color " + this.mInputMethodIndexMap;
                                    str2 = TAG;
                                    VLog.d(str2, str4);
                                }
                                this.mLastSelectIndex = index2;
                            }
                            if (action == 1) {
                                this.mService.setInputMethodForQuickSwitch(this.mInputMethodList.get(index2).getId());
                                c = 1;
                                this.mImm.reprotSelectInputMethodItemInfo(1, this.mService.getPackageName(), this.mInputMethodList.get(index2).getPackageName(), 2);
                                this.mPopupWindow.dismiss();
                            } else {
                                c = 1;
                            }
                        } else {
                            c = 1;
                            str2 = TAG;
                        }
                    } else {
                        if (this.mLastSelectIndex == -100 || listView.getChildAt(this.mLastSelectIndex) == null) {
                            str3 = TAG;
                            i = -1;
                        } else {
                            if (!inNightMode) {
                                listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#FFFFFF"));
                            } else {
                                listView.getChildAt(this.mLastSelectIndex).setBackgroundColor(Color.parseColor("#000000"));
                            }
                            HashMap<Integer, Integer> map = this.mInputMethodIndexMap;
                            Integer numValueOf = Integer.valueOf(this.mLastSelectIndex);
                            str3 = TAG;
                            i = -1;
                            map.put(numValueOf, -1);
                        }
                        if (this.mDefaultTextTitleColor != i) {
                            i2 = 1;
                        } else {
                            Vibrator vibrator2 = (Vibrator) getContext().getSystemService(Context.VIBRATOR_SERVICE);
                            vibrator2.vibrate(30L);
                            if (!inNightMode) {
                                textTitle.setBackgroundColor(Color.parseColor("#14000000"));
                            } else {
                                textTitle.setBackgroundColor(Color.parseColor("#26FFFFFF"));
                            }
                            i2 = 1;
                            this.mDefaultTextTitleColor = 1;
                        }
                        if (action == i2) {
                            this.mPopupWindow.dismiss();
                            Intent intent2 = new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS);
                            Bundle args2 = new Bundle();
                            args2.putString(EXTRA_FRAGMENT_ARG_KEY, "quick_switch_inputmethod");
                            intent2.putExtra(EXTRA_SHOW_FRAGMENT_ARGUMENTS, args2);
                            intent2.setPackage(str);
                            intent2.setFlags(268435456);
                            this.mContext.startActivity(intent2);
                            str2 = str3;
                            c = 1;
                        } else {
                            str2 = str3;
                            c = 1;
                        }
                    }
                    if (currentY < loc[c] + mHotSpaceScrollArea) {
                        if (this.mScrollX != currentX || this.mScrollY != currentY) {
                            VLog.d(str2, "in TextTitle hot area");
                            this.mScrollX = currentX;
                            this.mScrollY = currentY;
                            this.mHandler.removeCallbacks(this.mScrollToTopRunnable);
                            this.mHandler.postDelayed(this.mScrollToTopRunnable, 400L);
                            return;
                        }
                        return;
                    }
                    if (currentY <= (loc[1] + popHeight) - mHotSpaceScrollArea) {
                        this.mHandler.removeCallbacks(this.mScrollRunnable);
                        this.mHandler.removeCallbacks(this.mScrollToTopRunnable);
                        return;
                    } else {
                        if (this.mScrollX != currentX || this.mScrollY != currentY) {
                            this.mScrollX = currentX;
                            this.mScrollY = currentY;
                            this.mHandler.removeCallbacks(this.mScrollRunnable);
                            this.mHandler.postDelayed(this.mScrollRunnable, 400L);
                            return;
                        }
                        return;
                    }
                }
                Drawable defaultBackgroundList3 = defaultBackgroundList2;
                if (event.getAction() == 1) {
                    this.mHandler.removeCallbacks(this.mScrollRunnable);
                    this.mHandler.removeCallbacks(this.mScrollToTopRunnable);
                    if (this.mDefaultTextTitleColor != 1) {
                        nightmodeDefaultBackgroundTitle = nightmodeDefaultBackgroundTitle3;
                        defaultBackgroundTitle = defaultBackgroundTitle4;
                    } else {
                        if (inNightMode) {
                            nightmodeDefaultBackgroundTitle = nightmodeDefaultBackgroundTitle3;
                            textTitle.setBackgroundDrawable(nightmodeDefaultBackgroundTitle);
                            defaultBackgroundTitle = defaultBackgroundTitle4;
                        } else {
                            nightmodeDefaultBackgroundTitle = nightmodeDefaultBackgroundTitle3;
                            defaultBackgroundTitle = defaultBackgroundTitle4;
                            textTitle.setBackgroundDrawable(defaultBackgroundTitle);
                        }
                        this.mDefaultTextTitleColor = -1;
                    }
                    Iterator<Integer> it = this.mInputMethodIndexMap.keySet().iterator();
                    while (it.hasNext()) {
                        int index3 = it.next().intValue();
                        int valueColor = this.mInputMethodIndexMap.get(Integer.valueOf(index3)).intValue();
                        if (valueColor != 1) {
                            nightmodeDefaultBackgroundTitle2 = nightmodeDefaultBackgroundTitle;
                            defaultBackgroundTitle2 = defaultBackgroundTitle;
                        } else {
                            View v = listView.getChildAt(index3);
                            if (!inNightMode) {
                                if (index3 != this.mInputMethodList.size() - 1) {
                                    v.setBackgroundColor(Color.parseColor("#FFFFFF"));
                                    defaultBackgroundList = defaultBackgroundList3;
                                } else {
                                    defaultBackgroundList = defaultBackgroundList3;
                                    v.setBackgroundDrawable(defaultBackgroundList);
                                }
                            } else if (index3 != this.mInputMethodList.size() - 1) {
                                v.setBackgroundColor(Color.parseColor("#000000"));
                                defaultBackgroundList = defaultBackgroundList3;
                            } else {
                                v.setBackgroundDrawable(nightmodeDefaultBackgroundList);
                                defaultBackgroundList = defaultBackgroundList3;
                            }
                            defaultBackgroundList3 = defaultBackgroundList;
                            nightmodeDefaultBackgroundTitle2 = nightmodeDefaultBackgroundTitle;
                            defaultBackgroundTitle2 = defaultBackgroundTitle;
                            this.mInputMethodIndexMap.put(Integer.valueOf(index3), -1);
                        }
                        nightmodeDefaultBackgroundTitle = nightmodeDefaultBackgroundTitle2;
                        defaultBackgroundTitle = defaultBackgroundTitle2;
                    }
                    VLog.d(TAG, "upevent we get map is " + this.mInputMethodIndexMap + ", mDefaultTextTitleColor is " + this.mDefaultTextTitleColor);
                }
            }
        }
    }

    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImeQuickSwitchScrollView scrollViewIme = (ImeQuickSwitchScrollView) NavigationBarView.this.mPopupView.findViewById(51183962);
            int itemHeight = NavigationBarUtils.dpToPx(48.0f, NavigationBarView.this.getResources());
            VLog.d(NavigationBarView.TAG, "will mScrollRunnable view height is " + scrollViewIme.getHeight());
            scrollViewIme.slowSmoothScrollTo(0, (NavigationBarView.this.mInputMethodList.size() - 5) * itemHeight, (NavigationBarView.this.mInputMethodList.size() - 5) * 150);
        }
    }

    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int itemHeight = NavigationBarUtils.dpToPx(48.0f, NavigationBarView.this.getResources());
            ImeQuickSwitchScrollView scrollViewIme = (ImeQuickSwitchScrollView) NavigationBarView.this.mPopupView.findViewById(51183962);
            VLog.d(NavigationBarView.TAG, "will mScrollToTopRunnable  height is " + scrollViewIme.getHeight());
            scrollViewIme.slowSmoothScrollTo(0, (-itemHeight) * (NavigationBarView.this.mInputMethodList.size() - 5), (NavigationBarView.this.mInputMethodList.size() - 5) * 150);
        }
    }

    public int getItemViewAtPosition(ListView listView, MotionEvent event, int[] listViewLocation) {
        return getItemViewAtPosition(listView, (int) event.getRawX(), (int) event.getRawY(), listViewLocation);
    }

    private int getItemViewAtPosition(ListView listView, int rawX, int rawY, int[] listViewLocation) {
        int x = rawX - listViewLocation[0];
        int y = rawY - listViewLocation[1];
        int position = listView.pointToPosition(x, y);
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        VLog.d(TAG, "find listView item position is " + position + ", x is " + x + ", y is " + y + ", firstVisiblePosition is " + firstVisiblePosition + ", lastVisiblePosition is " + lastVisiblePosition);
        if (position >= firstVisiblePosition && position <= lastVisiblePosition) {
            int index = position - firstVisiblePosition;
            VLog.d(TAG, "getItemViewAtPosition will getIndex is " + index);
            return index;
        }
        return -100;
    }

    private void showVivoQuickSwitchImeView(Context context, View view, boolean longpress) {
        if (this.mService != null) {
            if (this.mPopupWindow != null && this.mPopupWindow.isShowing()) {
                return;
            }
            this.mPopupView = LayoutInflater.from(context).inflate(50528263, (ViewGroup) null);
            ImeEnabledListView listView = (ImeEnabledListView) this.mPopupView.findViewById(51183871);
            this.mContext.getDrawable(50464177);
            this.mContext.getDrawable(50464178);
            ResultReceiver resultReceiver = new AnonymousClass3(this.mService.getMainThreadHandler(), context, listView, longpress, view);
            this.mService.getEnableImeListsForQuickSwitch(resultReceiver);
        }
    }

    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3 */
    class AnonymousClass3 extends ResultReceiver {
        final /* synthetic */ Context val$context;
        final /* synthetic */ ImeEnabledListView val$listView;
        final /* synthetic */ boolean val$longpress;
        final /* synthetic */ View val$view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Handler handler, Context context, ImeEnabledListView imeEnabledListView, boolean z, View view) {
            super(handler);
            this.val$context = context;
            this.val$listView = imeEnabledListView;
            this.val$longpress = z;
            this.val$view = view;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int resultCode, Bundle resultData) {
            boolean z;
            int windowHeight;
            int windowHeight2;
            float systemFontSize;
            if (resultCode == 100) {
                List<InputMethodInfo> imList = InputMethodInfoSafeList.extractFrom((InputMethodInfoSafeList) resultData.getParcelable("QuickSwitchIme"));
                NavigationBarView.this.mInputMethodList = imList;
                for (int i = 0; i < NavigationBarView.this.mInputMethodList.size(); i++) {
                    NavigationBarView.this.mInputMethodIndexMap.put(Integer.valueOf(i), -1);
                }
                ComponentName imeComponent = new ComponentName(NavigationBarView.this.mService.getPackageName(), NavigationBarView.this.mService.getClass().getName());
                String currentImeId = imeComponent.flattenToShortString();
                NavigationBarView.this.mService.getWindow().getWindow().getAttributes();
                boolean inNightMode = (NavigationBarView.this.mService.getResources().getConfiguration().uiMode & 48) == 32;
                int defaultSize = NavigationBarUtils.dpToPx(15.0f, NavigationBarView.this.getResources());
                float systemFontSize2 = Settings.System.getFloat(this.val$context.getContentResolver(), Settings.System.FONT_SCALE, 1.0f);
                int systemDpi = Settings.System.getInt(this.val$context.getContentResolver(), "vivo_settings_density_dpi", DisplayMetrics.DENSITY_DEVICE);
                float needChangeFont = systemDpi / NavigationBarView.this.mConfiguration.densityDpi;
                ImeInputMethodInfoListAdapter adapter = new ImeInputMethodInfoListAdapter(this.val$context, 50528264, imList, NavigationBarView.this.getCheckedIme(imList, currentImeId), inNightMode, systemFontSize2, defaultSize, needChangeFont);
                this.val$listView.setAdapter((ListAdapter) adapter);
                NavigationBarView.this.mPopupWindow = new PopupWindow(NavigationBarView.this.mPopupView);
                NavigationBarView.this.mPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.1
                    AnonymousClass1() {
                    }

                    @Override // android.widget.PopupWindow.OnDismissListener
                    public void onDismiss() {
                        VLog.d(NavigationBarView.TAG, "onDismiss Caller=" + Debug.getCallers(10));
                        NavigationBarView.this.mInputMethodList = null;
                        NavigationBarView.this.mPopupView = null;
                        NavigationBarView.this.mLastListViewItem = null;
                        NavigationBarView.this.mPopupWindow = null;
                        NavigationBarView.this.mScrollDistance = 0;
                        NavigationBarView.this.mLastSelectView = null;
                    }
                });
                NavigationBarView.this.mPopupWindow.setWidth(NavigationBarUtils.dpToPx(200.0f, NavigationBarView.this.getResources()));
                int itemHeight = NavigationBarUtils.dpToPx(48.0f, NavigationBarView.this.getResources());
                if (imList != null) {
                    z = true;
                    windowHeight = itemHeight + 2 + (imList.size() * itemHeight) + ((imList.size() - 1) * 2);
                } else {
                    z = true;
                    windowHeight = itemHeight;
                }
                int maxHeight = (int) ((itemHeight * 6.5d) + 12.0d);
                int listViewHeight = this.val$listView.getHeight();
                int windowHeight3 = windowHeight > maxHeight ? maxHeight : windowHeight;
                NavigationBarView.this.mPopupWindow.setHeight(windowHeight3);
                NavigationBarView.this.mPopupWindow.setElevation(228.0f);
                NavigationBarView.this.checkSpaceShadow(NavigationBarView.this.mPopupView);
                NavigationBarView.this.mPopupWindow.setInputMethodMode(2);
                if (this.val$longpress) {
                    NavigationBarView.this.mPopupWindow.setImeDisableFreeMode(z);
                    NavigationBarView.this.mPopupView.setSystemUiVisibility(StatusBarManager.DISABLE_NAVIGATION);
                    NavigationBarView.this.getImeSwitchButton().performHapticFeedback();
                }
                NavigationBarView.this.mPopupWindow.setOutsideTouchable(z);
                NavigationBarView.this.mPopupWindow.setTouchable(z);
                NavigationBarView.this.mPopupWindow.setFocusable(z);
                NavigationBarView.this.mPopupWindow.setAnimationStyle(51315050);
                TextView textTitle = (TextView) NavigationBarView.this.mPopupView.findViewById(51183820);
                int currentSize = (int) textTitle.getTextSize();
                VLog.d(NavigationBarView.TAG, "popupWindow height is " + windowHeight3 + ", fontSize is " + systemFontSize2 + ", current size is " + textTitle.getTextSize() + ", dpi is " + NavigationBarView.this.mConfiguration.densityDpi + ", default value is " + (defaultSize + 1) + ", current size is " + currentSize + ", systemDpi is " + systemDpi + ", listViewHeight is " + listViewHeight + ", itemHeight is " + itemHeight);
                String deviceType = FtDeviceInfo.getDeviceType();
                if ("foldable".equals(deviceType)) {
                    VLog.d(NavigationBarView.TAG, "ttttdddd   foldable device");
                    if (!"local:secondary".equals(NavigationBarView.this.mService.getDisplay().getUniqueId())) {
                        int iDpToPx = NavigationBarUtils.dpToPx(24.0f, NavigationBarView.this.getResources());
                        int paddingTop = textTitle.getPaddingTop();
                        int paddingRight = textTitle.getPaddingRight();
                        windowHeight2 = windowHeight3;
                        int windowHeight4 = textTitle.getPaddingBottom();
                        textTitle.setPadding(iDpToPx, paddingTop, paddingRight, windowHeight4);
                    } else {
                        windowHeight2 = windowHeight3;
                        textTitle.setPadding(NavigationBarUtils.dpToPx(17.0f, NavigationBarView.this.getResources()), textTitle.getPaddingTop(), textTitle.getPaddingRight(), textTitle.getPaddingBottom());
                    }
                } else {
                    windowHeight2 = windowHeight3;
                }
                if ((systemFontSize2 != 1.0f && (currentSize == defaultSize + 1 || currentSize == defaultSize)) || NavigationBarView.this.mConfiguration.densityDpi != systemDpi) {
                    systemFontSize = (systemDpi / NavigationBarView.this.mConfiguration.densityDpi) * systemFontSize2;
                    textTitle.setTextSize(systemFontSize * 15.0f);
                    VLog.d(NavigationBarView.TAG, "will set text size is " + (systemFontSize * 15.0f) + " final get is " + textTitle.getTextSize());
                } else {
                    systemFontSize = systemFontSize2;
                }
                NavigationBarView.this.mPopupView.setOutlineProvider(new ViewOutlineProvider() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.2
                    AnonymousClass2() {
                    }

                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        VLog.d(NavigationBarView.TAG, "will set roundcornet for popview");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), NavigationBarUtils.dpToPx(15.0f, NavigationBarView.this.getResources()));
                    }
                });
                NavigationBarView.this.mPopupView.setClipToOutline(true);
                View imeTitleDivider = NavigationBarView.this.mPopupView.findViewById(51183821);
                if (inNightMode) {
                    NavigationBarView.this.mPopupView.setNightMode(0);
                    ColorDrawable dividerNightColor = new ColorDrawable(Color.parseColor("#80FFFFFF"));
                    imeTitleDivider.setBackgroundColor(Color.parseColor("#80FFFFFF"));
                    this.val$listView.setDivider(dividerNightColor);
                    this.val$listView.setDividerHeight(2);
                    textTitle.setTextColor(-1);
                    Drawable background = this.val$context.getDrawable(50464180);
                    NavigationBarView.this.mPopupWindow.setBackgroundDrawable(background);
                } else {
                    imeTitleDivider.setBackgroundColor(Color.parseColor("#14000000"));
                    ColorDrawable dividerColor = new ColorDrawable(Color.parseColor("#14000000"));
                    this.val$listView.setDivider(dividerColor);
                    this.val$listView.setDividerHeight(2);
                    Drawable background2 = this.val$context.getDrawable(50464179);
                    NavigationBarView.this.mPopupView.setBackgroundDrawable(background2);
                }
                textTitle.setClickable(true);
                Handler handler = new Handler(Looper.getMainLooper());
                textTitle.setOnClickListener(new View.OnClickListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.3
                    final /* synthetic */ Handler val$handler;

                    ViewOnClickListenerC00023(Handler handler2) {
                        handler = handler2;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        Vibrator vibrator = (Vibrator) NavigationBarView.this.getContext().getSystemService(Context.VIBRATOR_SERVICE);
                        vibrator.vibrate(30L);
                        handler.postDelayed(new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.3.1
                            AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                NavigationBarView.this.mPopupWindow.dismiss();
                            }
                        }, 30L);
                        Intent intent = new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS);
                        Bundle args = new Bundle();
                        args.putString(NavigationBarView.EXTRA_FRAGMENT_ARG_KEY, "quick_switch_inputmethod");
                        intent.putExtra(NavigationBarView.EXTRA_SHOW_FRAGMENT_ARGUMENTS, args);
                        intent.setPackage("com.android.settings");
                        intent.setFlags(268435456);
                        AnonymousClass3.this.val$context.startActivity(intent);
                    }

                    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$3$1 */
                    class AnonymousClass1 implements Runnable {
                        AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            NavigationBarView.this.mPopupWindow.dismiss();
                        }
                    }
                });
                textTitle.setOnTouchListener(new View.OnTouchListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.4
                    Drawable defaultBackgroundTitle;
                    Drawable nightmodeDefaultBackgroundTitle;
                    Drawable nightmodeSelectBackgroundTitle;
                    Drawable selectBackgroundTitle;
                    final /* synthetic */ boolean val$inNightMode;

                    AnonymousClass4(boolean inNightMode2) {
                        z = inNightMode2;
                        this.defaultBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464175);
                        this.selectBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464177);
                        this.nightmodeSelectBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464178);
                        this.nightmodeDefaultBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464176);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View v, MotionEvent event) {
                        switch (event.getAction()) {
                            case 0:
                                NavigationBarView.this.mTitleX = event.getX();
                                NavigationBarView.this.mTitleY = event.getY();
                                NavigationBarView.this.mTitleSelect = true;
                                if (!z) {
                                    v.setBackgroundDrawable(this.selectBackgroundTitle);
                                } else {
                                    v.setBackgroundDrawable(this.nightmodeSelectBackgroundTitle);
                                }
                                return false;
                            case 1:
                            case 3:
                                if (NavigationBarView.this.mTitleSelect) {
                                    NavigationBarView.this.mTitleSelect = false;
                                    if (z) {
                                        v.setBackgroundDrawable(this.nightmodeDefaultBackgroundTitle);
                                    } else {
                                        v.setBackgroundDrawable(this.defaultBackgroundTitle);
                                    }
                                }
                                VLog.d(NavigationBarView.TAG, "textTitle upevent is " + event);
                                return false;
                            case 2:
                                if ((NavigationBarView.this.mTitleX != event.getX() || NavigationBarView.this.mTitleY != event.getY()) && NavigationBarView.this.mTitleSelect) {
                                    NavigationBarView.this.mTitleSelect = false;
                                    if (z) {
                                        v.setBackgroundDrawable(this.nightmodeDefaultBackgroundTitle);
                                    } else {
                                        v.setBackgroundDrawable(this.defaultBackgroundTitle);
                                    }
                                }
                                return false;
                            default:
                                return false;
                        }
                    }
                });
                if (inNightMode2) {
                    this.val$listView.setOnTouchListener(new View.OnTouchListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.5
                        AnonymousClass5() {
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View v, MotionEvent event) {
                            int[] listViewLocation = NavigationBarView.this.mListViewLocation;
                            AnonymousClass3.this.val$listView.getLocationOnScreen(listViewLocation);
                            int index = NavigationBarView.this.getItemViewAtPosition(AnonymousClass3.this.val$listView, event, listViewLocation);
                            View listViewItem = AnonymousClass3.this.val$listView.getChildAt(index);
                            if (listViewItem == null) {
                                return false;
                            }
                            switch (event.getAction()) {
                                case 0:
                                    NavigationBarView.this.mListViewTouchX = (int) event.getX();
                                    NavigationBarView.this.mListViewTouchY = (int) event.getY();
                                    NavigationBarView.this.mListViewItemSelectedNightMode = true;
                                    if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                                        Drawable selectBackgroundList = NavigationBarView.this.mContext.getDrawable(50464174);
                                        listViewItem.setBackgroundDrawable(selectBackgroundList);
                                    } else {
                                        listViewItem.setBackgroundColor(Color.parseColor("#26FFFFFF"));
                                    }
                                    NavigationBarView.this.mLastSelectView = listViewItem;
                                    VLog.d(NavigationBarView.TAG, "ListView set select index is " + index);
                                    return false;
                                case 1:
                                case 3:
                                    if (NavigationBarView.this.mListViewItemSelectedNightMode) {
                                        NavigationBarView.this.mListViewItemSelectedNightMode = false;
                                        if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                                            Drawable nightmodeDefaultBackgroundList = NavigationBarView.this.mContext.getDrawable(50464172);
                                            listViewItem.setBackgroundDrawable(nightmodeDefaultBackgroundList);
                                        } else {
                                            listViewItem.setBackgroundColor(Color.parseColor("#000000"));
                                        }
                                        if (NavigationBarView.this.mLastSelectView != null) {
                                            NavigationBarView.this.mLastSelectView.setBackgroundColor(Color.parseColor("#000000"));
                                        }
                                        VLog.d(NavigationBarView.TAG, "up event ListView set select index is " + index);
                                    }
                                    return false;
                                case 2:
                                    VLog.d(NavigationBarView.TAG, "move event mListViewTouchX  is " + NavigationBarView.this.mListViewTouchX + ", mListViewTouchY is " + NavigationBarView.this.mListViewTouchY + " event is " + event + ", mListViewItemSelectedNightMode is " + NavigationBarView.this.mListViewItemSelectedNightMode);
                                    if ((NavigationBarView.this.mListViewTouchX != ((int) event.getX()) || NavigationBarView.this.mListViewTouchY != ((int) event.getY())) && NavigationBarView.this.mListViewItemSelectedNightMode) {
                                        NavigationBarView.this.mListViewItemSelectedNightMode = false;
                                        if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                                            Drawable nightmodeDefaultBackgroundList2 = NavigationBarView.this.mContext.getDrawable(50464172);
                                            listViewItem.setBackgroundDrawable(nightmodeDefaultBackgroundList2);
                                        } else {
                                            listViewItem.setBackgroundColor(Color.parseColor("#000000"));
                                        }
                                        if (NavigationBarView.this.mLastSelectView != null) {
                                            NavigationBarView.this.mLastSelectView.setBackgroundColor(Color.parseColor("#000000"));
                                        }
                                        VLog.d(NavigationBarView.TAG, "move event ListView set select index is " + index);
                                    }
                                    return false;
                                default:
                                    return false;
                            }
                        }
                    });
                }
                this.val$listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.6
                    final /* synthetic */ ImeInputMethodInfoListAdapter val$adapter;
                    final /* synthetic */ Handler val$handler;
                    final /* synthetic */ List val$imList;

                    AnonymousClass6(ImeInputMethodInfoListAdapter adapter2, List imList2, Handler handler2) {
                        imeInputMethodInfoListAdapter = adapter2;
                        list = imList2;
                        handler = handler2;
                    }

                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        view.getHeight();
                        imeInputMethodInfoListAdapter.mCheckedItem = position;
                        view.setBackgroundColor(Color.parseColor("#14000000"));
                        Vibrator vibrator = (Vibrator) NavigationBarView.this.getContext().getSystemService(Context.VIBRATOR_SERVICE);
                        vibrator.vibrate(30L);
                        NavigationBarView.this.mImm.reprotSelectInputMethodItemInfo(1, NavigationBarView.this.mService.getPackageName(), ((InputMethodInfo) list.get(position)).getPackageName(), 1);
                        NavigationBarView.this.mService.setInputMethodForQuickSwitch(((InputMethodInfo) list.get(position)).getId());
                        handler.postDelayed(new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.6.1
                            AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                NavigationBarView.this.mPopupWindow.dismiss();
                            }
                        }, 30L);
                    }

                    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$6$1 */
                    class AnonymousClass1 implements Runnable {
                        AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            NavigationBarView.this.mPopupWindow.dismiss();
                        }
                    }
                });
                NavigationBarView.this.mImm.reportSelectInputMethodDialogInfo(1, this.val$longpress ? 2 : 1, false);
                int screenType = 0;
                if ("foldable".equals(deviceType)) {
                    if ("local:secondary".equals(NavigationBarView.this.mService.getDisplay().getUniqueId())) {
                        screenType = 2;
                    } else {
                        screenType = 1;
                    }
                }
                NavigationBarView.this.mImm.reportImeNavigationClickInfo(1, this.val$longpress ? 2 : 1, screenType);
                int[] anchorLocation = new int[2];
                this.val$view.getLocationOnScreen(anchorLocation);
                VLog.d(NavigationBarView.TAG, "will show popupwindow longpress is " + this.val$longpress + " caller:" + Debug.getCallers(6) + ", anchorLocation[0] is " + anchorLocation[0] + ", anchorLocation[1] is " + anchorLocation[1] + ", popwindow y location is " + (anchorLocation[1] - windowHeight2));
                NavigationBarView.this.mPopupWindow.showAsDropDown(this.val$view, 30, 5);
            }
            super.onReceiveResult(resultCode, resultData);
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$1 */
        class AnonymousClass1 implements PopupWindow.OnDismissListener {
            AnonymousClass1() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                VLog.d(NavigationBarView.TAG, "onDismiss Caller=" + Debug.getCallers(10));
                NavigationBarView.this.mInputMethodList = null;
                NavigationBarView.this.mPopupView = null;
                NavigationBarView.this.mLastListViewItem = null;
                NavigationBarView.this.mPopupWindow = null;
                NavigationBarView.this.mScrollDistance = 0;
                NavigationBarView.this.mLastSelectView = null;
            }
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$2 */
        class AnonymousClass2 extends ViewOutlineProvider {
            AnonymousClass2() {
            }

            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                VLog.d(NavigationBarView.TAG, "will set roundcornet for popview");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), NavigationBarUtils.dpToPx(15.0f, NavigationBarView.this.getResources()));
            }
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$3 */
        class ViewOnClickListenerC00023 implements View.OnClickListener {
            final /* synthetic */ Handler val$handler;

            ViewOnClickListenerC00023(Handler handler2) {
                handler = handler2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Vibrator vibrator = (Vibrator) NavigationBarView.this.getContext().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(30L);
                handler.postDelayed(new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.3.1
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        NavigationBarView.this.mPopupWindow.dismiss();
                    }
                }, 30L);
                Intent intent = new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS);
                Bundle args = new Bundle();
                args.putString(NavigationBarView.EXTRA_FRAGMENT_ARG_KEY, "quick_switch_inputmethod");
                intent.putExtra(NavigationBarView.EXTRA_SHOW_FRAGMENT_ARGUMENTS, args);
                intent.setPackage("com.android.settings");
                intent.setFlags(268435456);
                AnonymousClass3.this.val$context.startActivity(intent);
            }

            /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$3$1 */
            class AnonymousClass1 implements Runnable {
                AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NavigationBarView.this.mPopupWindow.dismiss();
                }
            }
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$4 */
        class AnonymousClass4 implements View.OnTouchListener {
            Drawable defaultBackgroundTitle;
            Drawable nightmodeDefaultBackgroundTitle;
            Drawable nightmodeSelectBackgroundTitle;
            Drawable selectBackgroundTitle;
            final /* synthetic */ boolean val$inNightMode;

            AnonymousClass4(boolean inNightMode2) {
                z = inNightMode2;
                this.defaultBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464175);
                this.selectBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464177);
                this.nightmodeSelectBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464178);
                this.nightmodeDefaultBackgroundTitle = NavigationBarView.this.mContext.getDrawable(50464176);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                        NavigationBarView.this.mTitleX = event.getX();
                        NavigationBarView.this.mTitleY = event.getY();
                        NavigationBarView.this.mTitleSelect = true;
                        if (!z) {
                            v.setBackgroundDrawable(this.selectBackgroundTitle);
                        } else {
                            v.setBackgroundDrawable(this.nightmodeSelectBackgroundTitle);
                        }
                        return false;
                    case 1:
                    case 3:
                        if (NavigationBarView.this.mTitleSelect) {
                            NavigationBarView.this.mTitleSelect = false;
                            if (z) {
                                v.setBackgroundDrawable(this.nightmodeDefaultBackgroundTitle);
                            } else {
                                v.setBackgroundDrawable(this.defaultBackgroundTitle);
                            }
                        }
                        VLog.d(NavigationBarView.TAG, "textTitle upevent is " + event);
                        return false;
                    case 2:
                        if ((NavigationBarView.this.mTitleX != event.getX() || NavigationBarView.this.mTitleY != event.getY()) && NavigationBarView.this.mTitleSelect) {
                            NavigationBarView.this.mTitleSelect = false;
                            if (z) {
                                v.setBackgroundDrawable(this.nightmodeDefaultBackgroundTitle);
                            } else {
                                v.setBackgroundDrawable(this.defaultBackgroundTitle);
                            }
                        }
                        return false;
                    default:
                        return false;
                }
            }
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$5 */
        class AnonymousClass5 implements View.OnTouchListener {
            AnonymousClass5() {
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int[] listViewLocation = NavigationBarView.this.mListViewLocation;
                AnonymousClass3.this.val$listView.getLocationOnScreen(listViewLocation);
                int index = NavigationBarView.this.getItemViewAtPosition(AnonymousClass3.this.val$listView, event, listViewLocation);
                View listViewItem = AnonymousClass3.this.val$listView.getChildAt(index);
                if (listViewItem == null) {
                    return false;
                }
                switch (event.getAction()) {
                    case 0:
                        NavigationBarView.this.mListViewTouchX = (int) event.getX();
                        NavigationBarView.this.mListViewTouchY = (int) event.getY();
                        NavigationBarView.this.mListViewItemSelectedNightMode = true;
                        if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                            Drawable selectBackgroundList = NavigationBarView.this.mContext.getDrawable(50464174);
                            listViewItem.setBackgroundDrawable(selectBackgroundList);
                        } else {
                            listViewItem.setBackgroundColor(Color.parseColor("#26FFFFFF"));
                        }
                        NavigationBarView.this.mLastSelectView = listViewItem;
                        VLog.d(NavigationBarView.TAG, "ListView set select index is " + index);
                        return false;
                    case 1:
                    case 3:
                        if (NavigationBarView.this.mListViewItemSelectedNightMode) {
                            NavigationBarView.this.mListViewItemSelectedNightMode = false;
                            if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                                Drawable nightmodeDefaultBackgroundList = NavigationBarView.this.mContext.getDrawable(50464172);
                                listViewItem.setBackgroundDrawable(nightmodeDefaultBackgroundList);
                            } else {
                                listViewItem.setBackgroundColor(Color.parseColor("#000000"));
                            }
                            if (NavigationBarView.this.mLastSelectView != null) {
                                NavigationBarView.this.mLastSelectView.setBackgroundColor(Color.parseColor("#000000"));
                            }
                            VLog.d(NavigationBarView.TAG, "up event ListView set select index is " + index);
                        }
                        return false;
                    case 2:
                        VLog.d(NavigationBarView.TAG, "move event mListViewTouchX  is " + NavigationBarView.this.mListViewTouchX + ", mListViewTouchY is " + NavigationBarView.this.mListViewTouchY + " event is " + event + ", mListViewItemSelectedNightMode is " + NavigationBarView.this.mListViewItemSelectedNightMode);
                        if ((NavigationBarView.this.mListViewTouchX != ((int) event.getX()) || NavigationBarView.this.mListViewTouchY != ((int) event.getY())) && NavigationBarView.this.mListViewItemSelectedNightMode) {
                            NavigationBarView.this.mListViewItemSelectedNightMode = false;
                            if (index == NavigationBarView.this.mInputMethodList.size() - 1) {
                                Drawable nightmodeDefaultBackgroundList2 = NavigationBarView.this.mContext.getDrawable(50464172);
                                listViewItem.setBackgroundDrawable(nightmodeDefaultBackgroundList2);
                            } else {
                                listViewItem.setBackgroundColor(Color.parseColor("#000000"));
                            }
                            if (NavigationBarView.this.mLastSelectView != null) {
                                NavigationBarView.this.mLastSelectView.setBackgroundColor(Color.parseColor("#000000"));
                            }
                            VLog.d(NavigationBarView.TAG, "move event ListView set select index is " + index);
                        }
                        return false;
                    default:
                        return false;
                }
            }
        }

        /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$6 */
        class AnonymousClass6 implements AdapterView.OnItemClickListener {
            final /* synthetic */ ImeInputMethodInfoListAdapter val$adapter;
            final /* synthetic */ Handler val$handler;
            final /* synthetic */ List val$imList;

            AnonymousClass6(ImeInputMethodInfoListAdapter adapter2, List imList2, Handler handler2) {
                imeInputMethodInfoListAdapter = adapter2;
                list = imList2;
                handler = handler2;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                view.getHeight();
                imeInputMethodInfoListAdapter.mCheckedItem = position;
                view.setBackgroundColor(Color.parseColor("#14000000"));
                Vibrator vibrator = (Vibrator) NavigationBarView.this.getContext().getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(30L);
                NavigationBarView.this.mImm.reprotSelectInputMethodItemInfo(1, NavigationBarView.this.mService.getPackageName(), ((InputMethodInfo) list.get(position)).getPackageName(), 1);
                NavigationBarView.this.mService.setInputMethodForQuickSwitch(((InputMethodInfo) list.get(position)).getId());
                handler.postDelayed(new Runnable() { // from class: android.inputmethodservice.navigationbar.NavigationBarView.3.6.1
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        NavigationBarView.this.mPopupWindow.dismiss();
                    }
                }, 30L);
            }

            /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$3$6$1 */
            class AnonymousClass1 implements Runnable {
                AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NavigationBarView.this.mPopupWindow.dismiss();
                }
            }
        }
    }

    public int getCheckedIme(List<InputMethodInfo> imList, String currentImeId) {
        for (int i = 0; i < imList.size(); i++) {
            if (currentImeId.equals(imList.get(i).getId())) {
                return i;
            }
        }
        return 0;
    }

    private boolean showVivoQuickSwitchImeViewLong(Context context, View view, boolean longpress) {
        showVivoQuickSwitchImeView(context, view, longpress);
        return true;
    }

    public void checkSpaceShadow(View needShadowView) {
        needShadowView.addOnLayoutChangeListener(this.layoutChangeListener);
    }

    /* renamed from: android.inputmethodservice.navigationbar.NavigationBarView$4 */
    class AnonymousClass4 implements View.OnLayoutChangeListener {
        AnonymousClass4() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View backgroundView, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                VLog.d(NavigationBarView.TAG, "will set setElevation ");
                Class<?> clazz = Class.forName("android.view.View");
                Method setLightSourceGeometryMethod = clazz.getMethod("setLightSourceGeometry", Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE);
                Method setLightSourceAlphaMethod = clazz.getMethod("setLightSourceAlpha", Float.TYPE, Float.TYPE);
                backgroundView.setElevation(228.0f);
                setLightSourceGeometryMethod.setAccessible(true);
                setLightSourceGeometryMethod.invoke(backgroundView, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(10000.0f), Float.valueOf(2650.0f));
                setLightSourceAlphaMethod.setAccessible(true);
                setLightSourceAlphaMethod.invoke(backgroundView, Float.valueOf(0.0f), Float.valueOf(0.13f));
                backgroundView.lambda$onDrawScrollBars$5();
            } catch (Exception e) {
                backgroundView.setElevation(228.0f);
                backgroundView.setOutlineSpotShadowColor(66000000);
                VLog.d(NavigationBarView.TAG, "setLightSourceGeometry: " + e);
            }
        }
    }

    private static class ImeInputMethodInfoListAdapter extends ArrayAdapter<InputMethodInfo> {
        public int mCheckedItem;
        private Context mContext;
        private int mDefaultSize;
        private boolean mInNightMode;
        private final LayoutInflater mInflater;
        private final List<InputMethodInfo> mItemsList;
        private float mNeedChangeFont;
        private float mSystemFontSize;
        private final int mTextViewResourceId;

        /* synthetic */ ImeInputMethodInfoListAdapter(Context context, int i, List list, int i2, boolean z, float f, int i3, float f2, ImeInputMethodInfoListAdapterIA imeInputMethodInfoListAdapterIA) {
            this(context, i, list, i2, z, f, i3, f2);
        }

        private ImeInputMethodInfoListAdapter(Context context, int textViewResourceId, List<InputMethodInfo> itemsList, int checkedItem, boolean inNightMode, float systemFontSize, int defaultSize, float needChangeFont) {
            super(context, textViewResourceId, itemsList);
            this.mContext = context;
            this.mTextViewResourceId = textViewResourceId;
            this.mItemsList = itemsList;
            this.mCheckedItem = checkedItem;
            this.mInflater = LayoutInflater.from(context);
            this.mInNightMode = inNightMode;
            this.mSystemFontSize = systemFontSize;
            this.mNeedChangeFont = needChangeFont;
            this.mDefaultSize = defaultSize;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView != null ? convertView : this.mInflater.inflate(this.mTextViewResourceId, (ViewGroup) null);
            if (position < 0 || position >= this.mItemsList.size()) {
                return view;
            }
            InputMethodInfo item = this.mItemsList.get(position);
            CharSequence imeLabel = item.loadLabel(this.mContext.getPackageManager());
            item.getPackageName();
            TextView firstTextView = (TextView) view.findViewById(51183819);
            VLog.d(NavigationBarView.TAG, "name is " + ((Object) imeLabel) + ", font size is " + firstTextView.getTextSize() + ", mSystemFontSize is " + this.mSystemFontSize);
            if (item.shouldShowInInputMethodPicker()) {
                firstTextView.lambda$setTextAsync$0(imeLabel);
            }
            ImageView imageView = (ImageView) view.findViewById(51183818);
            imageView.setImageResource(50464070);
            imageView.setVisibility(0);
            if (position == this.mCheckedItem) {
                imageView.setVisibility(0);
                firstTextView.setTextColor(-15763457);
            } else {
                imageView.setVisibility(4);
                if (!this.mInNightMode) {
                    firstTextView.setTextColor(-872415232);
                } else {
                    firstTextView.setTextColor(-1);
                }
            }
            int currentSize = (int) firstTextView.getTextSize();
            if ((this.mSystemFontSize != 1.0f && (currentSize == this.mDefaultSize + 1 || currentSize == this.mDefaultSize)) || this.mNeedChangeFont != 1.0d) {
                VLog.d(NavigationBarView.TAG, "mNeedChangeFont is " + this.mNeedChangeFont + ", mSystemFontSize is " + this.mSystemFontSize);
                firstTextView.setTextSize(this.mSystemFontSize * 15.0f * this.mNeedChangeFont);
                VLog.d(NavigationBarView.TAG, "item will set font size is " + (this.mSystemFontSize * 15.0f) + " final get is " + firstTextView.getTextSize());
            }
            return view;
        }
    }
}
