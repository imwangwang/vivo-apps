package android.widget;

import android.content.Context;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.util.FtFeature;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.common.utils.VLog;
import com.vivo.perf.bigdata.IVivoPerfBigdata;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import vivo.app.VivoFrameworkFactory;
import vivo.app.physicalfling.AbsPhysicalFlingManager;

/* loaded from: classes4.dex */
public class OverScroller {
    private static final int DEFAULT_DURATION = 250;
    private static final String FEATURE_SPRING_EFFECT = "vivo.software.springeffect";
    private static final int FLING_MODE = 1;
    static final int MIN_PHYSICAL_FLING_VELOCITY;
    private static final int SCROLL_MODE = 0;
    private static final String TAG_PHYSICAL = "startPhysical";
    private static IVivoScrollView mVivoScrollView;
    private static boolean sIsChecked;
    private static boolean sIsSupportPhysicalFling;
    private static ThreadPoolExecutor sThreadPoolExecutor;
    private volatile boolean mAlreadyStart;
    private boolean mEnableFlingEffect;
    private boolean mEnableSpringEffect;
    private FlingOverScroller mFlingOverScroller;
    private final boolean mFlywheel;
    private Interpolator mInterpolator;
    private int mMode;
    private AbsPhysicalFlingManager mPhysicalFlingManager;
    private final SplineOverScroller mScrollerX;
    private final SplineOverScroller mScrollerY;
    private SpringOverScroller mSpringOverScroller;
    private Context mToastContext;
    private IVivoOverScrollerListener mVivoOverScrollerListener;
    static final boolean DEBUG_PHYSICAL = SystemProperties.getBoolean("persist.debug.scroller_log_enable", false);
    static final boolean CLOSE_PHYSICAL = SystemProperties.getBoolean("persist.debug.scroller_close_enable", false);
    static final boolean TOAST_PHYSICAL = SystemProperties.getBoolean("persist.debug.scroller_toast_enable", false);
    static boolean TEST_FLING_PARAMS_ENABLE = SystemProperties.getBoolean("persist.debug.fling_params_test_enable", false);
    static boolean TEST_SPRING_PARAMS_ENABLE = SystemProperties.getBoolean("persist.debug.spring_params_test_enable", false);
    static int test_fling_start_vel_threshold = SystemProperties.getInt("persist.debug.fling_start_vel_threshold", -1);
    private static int test_fling_set_start_velocity_y = SystemProperties.getInt("persist.debug.fling_start_velocityY", -1);
    private static float mRomVersion = FtBuild.getRomVersion();
    private static String mRomName = FtBuild.getOsName();
    private static String mProductName = FtBuild.getProductName();

    static {
        MIN_PHYSICAL_FLING_VELOCITY = (FtBuild.getRomVersion() >= 13.5f || ("vos".equals(mRomName) && mRomVersion >= 5.0f)) ? 200 : 750;
        sIsSupportPhysicalFling = false;
        sIsChecked = false;
        sThreadPoolExecutor = null;
    }

    public OverScroller(Context context) {
        this(context, null);
    }

    public OverScroller(Context context, Interpolator interpolator) {
        this(context, interpolator, true);
    }

    public OverScroller(Context context, Interpolator interpolator, boolean flywheel) {
        this.mEnableSpringEffect = false;
        this.mEnableFlingEffect = false;
        this.mSpringOverScroller = null;
        this.mFlingOverScroller = null;
        this.mAlreadyStart = false;
        if (TOAST_PHYSICAL) {
            this.mToastContext = context;
        }
        if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        this.mFlywheel = flywheel;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            mVivoScrollView = vivoSystemFrameworkFactory.createVivoScrollView(context);
        }
        boolean featureSupport = FtFeature.isFeatureSupport(FEATURE_SPRING_EFFECT);
        boolean is2024 = mProductName.startsWith("PD2024");
        if (DEBUG_PHYSICAL) {
            VLog.d(TAG_PHYSICAL, "is2024:" + is2024 + ", featureSupport:" + featureSupport);
        }
        if (featureSupport || is2024) {
            setFlingEffect(context, false);
            String packageName = context.getPackageName();
            VLog.d(TAG_PHYSICAL, "IsChecked = " + sIsChecked + " , name = " + packageName);
            if (!sIsChecked) {
                getFlingManager(packageName);
            }
            if (DEBUG_PHYSICAL) {
                VLog.i(TAG_PHYSICAL, "packageName=" + packageName + " , isSupportPhysicalFling=" + sIsSupportPhysicalFling + " , close_physical=" + CLOSE_PHYSICAL);
            }
            if (sIsSupportPhysicalFling && !CLOSE_PHYSICAL) {
                setFlingEffect(context, true);
            }
        }
        VLog.d(TAG_PHYSICAL, "mEnableFlingEffect = " + this.mEnableFlingEffect);
    }

    public void registerScrollerListener(Object vivoOverScrollerListener) {
        if (!this.mEnableSpringEffect || this.mSpringOverScroller == null) {
            if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
                this.mFlingOverScroller.registerScrollerListener(vivoOverScrollerListener);
            } else {
                this.mVivoOverScrollerListener = (IVivoOverScrollerListener) vivoOverScrollerListener;
            }
        }
    }

    private void getFlingManager(String packageName) {
        if (!sIsChecked) {
            VivoFrameworkFactory vivoFrameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl();
            if (vivoFrameworkFactory == null) {
                VLog.i(TAG_PHYSICAL, "Null for getFrameworkFactoryImpl!");
            } else {
                this.mPhysicalFlingManager = vivoFrameworkFactory.getPhysicalFlingManager();
            }
            if (this.mPhysicalFlingManager == null) {
                VLog.i(TAG_PHYSICAL, "Disable get PhysicalFlingManager");
                return;
            }
            sIsSupportPhysicalFling = this.mPhysicalFlingManager.isSupportPhysicalFling(packageName);
            sIsChecked = true;
            if (DEBUG_PHYSICAL) {
                VLog.d(TAG_PHYSICAL, "PhysicalFlingManager checked " + packageName + " , isSupport = " + sIsSupportPhysicalFling);
            }
        }
    }

    @Deprecated
    public OverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY) {
        this(context, interpolator, true);
    }

    @Deprecated
    public OverScroller(Context context, Interpolator interpolator, float bounceCoefficientX, float bounceCoefficientY, boolean flywheel) {
        this(context, interpolator, flywheel);
    }

    void setInterpolator(Interpolator interpolator) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setInterpolator(interpolator);
            return;
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setInterpolator(interpolator);
        } else if (interpolator == null) {
            this.mInterpolator = new Scroller.ViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public final void setFriction(float friction) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setFriction(friction);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setFriction(friction);
        } else {
            this.mScrollerX.setFriction(friction);
            this.mScrollerY.setFriction(friction);
        }
    }

    public final boolean isFinished() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.isFinished();
        }
        if (!this.mEnableFlingEffect || this.mFlingOverScroller == null) {
            return this.mScrollerX.mFinished && this.mScrollerY.mFinished;
        }
        return this.mFlingOverScroller.isFinished();
    }

    public final void forceFinished(boolean finished) {
        this.mAlreadyStart = true;
        SplineOverScroller splineOverScroller = this.mScrollerX;
        this.mScrollerY.mFinished = finished;
        splineOverScroller.mFinished = finished;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.forceFinished(finished);
            return;
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.forceFinished(finished);
            return;
        }
        SplineOverScroller splineOverScroller2 = this.mScrollerX;
        this.mScrollerY.mFinished = finished;
        splineOverScroller2.mFinished = finished;
        if (mVivoScrollView != null && finished && this.mMode == 1) {
            mVivoScrollView.setFlingFlagEnd();
        }
    }

    public final int getCurrX() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getCurrX();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getCurrX();
        }
        return this.mScrollerX.mCurrentPosition;
    }

    public final void setCurrX(int x) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setCurrX(x);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setCurrX(x);
        } else {
            this.mScrollerX.mCurrentPosition = x;
        }
    }

    public final int getCurrY() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getCurrY();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getCurrY();
        }
        return this.mScrollerY.mCurrentPosition;
    }

    public final void setCurrY(int y) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setCurrY(y);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setCurrY(y);
        } else {
            this.mScrollerY.mCurrentPosition = y;
        }
    }

    public float getCurrVelocity() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getCurrVelocity();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getCurrVelocity();
        }
        return (float) Math.hypot(this.mScrollerX.mCurrVelocity, this.mScrollerY.mCurrVelocity);
    }

    public final int getStartX() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getStartX();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getStartX();
        }
        return this.mScrollerX.mStart;
    }

    public final int getStartY() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getStartY();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getStartY();
        }
        return this.mScrollerY.mStart;
    }

    public final int getFinalX() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getFinalX();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getFinalX();
        }
        return this.mScrollerX.mFinal;
    }

    public final int getFinalY() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getFinalY();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getFinalY();
        }
        return this.mScrollerY.mFinal;
    }

    public final int getDuration() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.getDuration();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.getDuration();
        }
        return Math.max(this.mScrollerX.mDuration, this.mScrollerY.mDuration);
    }

    public void extendDuration(int extend) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.extendDuration(extend);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.extendDuration(extend);
        } else {
            this.mScrollerX.extendDuration(extend);
            this.mScrollerY.extendDuration(extend);
        }
    }

    public void setFinalX(int newX) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setFinalX(newX);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setFinalX(newX);
        } else {
            this.mScrollerX.setFinalPosition(newX);
        }
    }

    public void setFinalY(int newY) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.setFinalY(newY);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.setFinalY(newY);
        } else {
            this.mScrollerY.setFinalPosition(newY);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean computeScrollOffset() {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.computeScrollOffset();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.computeScrollOffset();
        }
        if (isFinished()) {
            if (mVivoScrollView != null && this.mMode == 1) {
                mVivoScrollView.setFlingFlagEnd();
                return false;
            }
            return false;
        }
        switch (this.mMode) {
            case 0:
                long time = AnimationUtils.currentAnimationTimeMillis();
                long elapsedTime = time - this.mScrollerX.mStartTime;
                int duration = this.mScrollerX.mDuration;
                if (elapsedTime < duration) {
                    float q = this.mInterpolator.getInterpolation(elapsedTime / duration);
                    float q2 = this.mInterpolator.getInterpolation((elapsedTime - 1) / duration);
                    this.mScrollerX.updateScroll(q, q2);
                    this.mScrollerY.updateScroll(q, q2);
                } else {
                    abortAnimation();
                }
                return true;
            case 1:
                if (!this.mScrollerX.mFinished && !this.mScrollerX.update() && !this.mScrollerX.continueWhenFinished()) {
                    this.mScrollerX.finish();
                }
                if (!this.mScrollerY.mFinished && !this.mScrollerY.update() && !this.mScrollerY.continueWhenFinished()) {
                    this.mScrollerY.finish();
                }
                if (mVivoScrollView != null && isFinished()) {
                    mVivoScrollView.setFlingFlagEnd();
                }
                return true;
            default:
                return true;
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.startScroll(startX, startY, dx, dy);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.startScroll(startX, startY, dx, dy);
        } else {
            startScroll(startX, startY, dx, dy, 250);
        }
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.startScroll(startX, startY, dx, dy, duration);
            return;
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.startScroll(startX, startY, dx, dy, duration);
            return;
        }
        this.mMode = 0;
        this.mScrollerX.startScroll(startX, dx, duration);
        this.mScrollerY.startScroll(startY, dy, duration);
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.springBack(startX, startY, minX, maxX, minY, maxY);
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.springBack(startX, startY, minX, maxX, minY, maxY);
        }
        this.mMode = 1;
        boolean spingbackX = this.mScrollerX.springback(startX, minX, maxX);
        boolean spingbackY = this.mScrollerY.springback(startY, minY, maxY);
        return spingbackX || spingbackY;
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        int minVel;
        int velocityY2;
        this.mAlreadyStart = true;
        if (this.mSpringOverScroller != null || this.mFlingOverScroller != null) {
            if (test_fling_start_vel_threshold > 0) {
                minVel = test_fling_start_vel_threshold;
            } else {
                minVel = MIN_PHYSICAL_FLING_VELOCITY;
            }
            if (DEBUG_PHYSICAL) {
                VLog.d(TAG_PHYSICAL, "fling1: Vx=" + velocityX + " , Vy=" + velocityY + " , minVel=" + minVel + " , sX=" + startX + " , sY=" + startY);
            }
            if (Math.abs(velocityX) < minVel && Math.abs(velocityY) < minVel) {
                this.mEnableSpringEffect = false;
                this.mEnableFlingEffect = false;
            } else {
                this.mEnableSpringEffect = true;
                this.mEnableFlingEffect = true;
            }
        }
        if (TOAST_PHYSICAL) {
            showToast();
        }
        if (test_fling_set_start_velocity_y <= 0) {
            velocityY2 = velocityY;
        } else {
            int velocity = test_fling_set_start_velocity_y;
            velocityY2 = ((int) Math.signum(velocityY)) * velocity;
        }
        VLog.d(TAG_PHYSICAL, "Fling1: velocityY = " + velocityY2);
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.fling(startX, startY, velocityX, velocityY2, minX, maxX, minY, maxY);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.fling(startX, startY, velocityX, velocityY2, minX, maxX, minY, maxY);
        } else {
            fling(startX, startY, velocityX, velocityY2, minX, maxX, minY, maxY, 0, 0);
        }
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        int minVel;
        int velocityY2;
        int velocityX2 = velocityX;
        this.mAlreadyStart = true;
        if (this.mSpringOverScroller != null || this.mFlingOverScroller != null) {
            if (test_fling_start_vel_threshold > 0) {
                minVel = test_fling_start_vel_threshold;
            } else {
                minVel = MIN_PHYSICAL_FLING_VELOCITY;
            }
            if (DEBUG_PHYSICAL) {
                VLog.d(TAG_PHYSICAL, "fling2: Vx=" + velocityX2 + " , Vy=" + velocityY + " , minVel=" + minVel + " , sX=" + startX + " , sY=" + startY);
            }
            if (Math.abs(velocityX) < minVel && Math.abs(velocityY) < minVel) {
                this.mEnableSpringEffect = false;
                this.mEnableFlingEffect = false;
            } else {
                this.mEnableSpringEffect = true;
                this.mEnableFlingEffect = true;
            }
        }
        if (TOAST_PHYSICAL) {
            showToast();
        }
        if (test_fling_set_start_velocity_y <= 0) {
            velocityY2 = velocityY;
        } else {
            int velocity = test_fling_set_start_velocity_y;
            velocityY2 = ((int) Math.signum(velocityY)) * velocity;
        }
        VLog.d(TAG_PHYSICAL, "Fling2: velocityY = " + velocityY2);
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.fling(startX, startY, velocityX, velocityY2, minX, maxX, minY, maxY, overX, overY);
            return;
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.fling(startX, startY, velocityX, velocityY2, minX, maxX, minY, maxY, overX, overY);
            return;
        }
        if (this.mFlywheel && !isFinished()) {
            float oldVelocityX = this.mScrollerX.mCurrVelocity;
            float oldVelocityY = this.mScrollerY.mCurrVelocity;
            if (Math.signum(velocityX2) == Math.signum(oldVelocityX) && Math.signum(velocityY2) == Math.signum(oldVelocityY)) {
                velocityX2 = (int) (velocityX2 + oldVelocityX);
                velocityY2 = (int) (velocityY2 + oldVelocityY);
            }
        }
        if (mVivoScrollView != null) {
            mVivoScrollView.setFlingFlagStart();
        }
        this.mMode = 1;
        this.mScrollerX.fling(startX, velocityX2, minX, maxX, overX);
        this.mScrollerY.fling(startY, velocityY2, minY, maxY, overY);
    }

    /* renamed from: android.widget.OverScroller$1 */
    class AnonymousClass1 extends HashSet<String> {
        AnonymousClass1() {
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            Iterator<String> it = iterator();
            StringBuilder sb = new StringBuilder();
            if (!it.hasNext()) {
                return "";
            }
            while (it.hasNext()) {
                String e = it.next();
                sb.append(e).append('\n');
            }
            return sb.toString();
        }
    }

    private void showToast() {
        if (TOAST_PHYSICAL) {
            HashSet<String> set = new HashSet<String>() { // from class: android.widget.OverScroller.1
                AnonymousClass1() {
                }

                @Override // java.util.AbstractCollection
                public String toString() {
                    Iterator<String> it = iterator();
                    StringBuilder sb = new StringBuilder();
                    if (!it.hasNext()) {
                        return "";
                    }
                    while (it.hasNext()) {
                        String e = it.next();
                        sb.append(e).append('\n');
                    }
                    return sb.toString();
                }
            };
            StackTraceElement[] trace = new Throwable().getStackTrace();
            boolean unshow = false;
            for (StackTraceElement st : trace) {
                String name = st.getClassName();
                if (name.contains("android.view.GestureDetector") || name.contains("com.android.server.wm.SystemGesturesPointerEventListener")) {
                    unshow = true;
                    break;
                }
            }
            if (!unshow) {
                for (int i = 1; i <= Math.min(10, trace.length - 1); i++) {
                    String name2 = trace[i].getClassName();
                    if (!"android.view.ViewGroup".equals(name2) && !"android.view.View".equals(name2)) {
                        set.add(trace[i].getClassName());
                    }
                }
                if (DEBUG_PHYSICAL) {
                    VLog.d(TAG_PHYSICAL, "set:" + set.toString());
                }
                Toast.makeText(this.mToastContext, set.toString(), 0).show();
            }
        }
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.notifyHorizontalEdgeReached(startX, finalX, overX);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.notifyHorizontalEdgeReached(startX, finalX, overX);
        } else {
            this.mScrollerX.notifyEdgeReached(startX, finalX, overX);
        }
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.notifyVerticalEdgeReached(startY, finalY, overY);
        } else if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.notifyVerticalEdgeReached(startY, finalY, overY);
        } else {
            this.mScrollerY.notifyEdgeReached(startY, finalY, overY);
        }
    }

    public boolean isOverScrolled() {
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.isOverScrolled();
        }
        if (!this.mEnableFlingEffect || this.mFlingOverScroller == null) {
            return ((this.mScrollerX.mFinished || this.mScrollerX.mState == 0) && (this.mScrollerY.mFinished || this.mScrollerY.mState == 0)) ? false : true;
        }
        return this.mFlingOverScroller.isOverScrolled();
    }

    public void abortAnimation() {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            this.mSpringOverScroller.abortAnimation();
            return;
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            this.mFlingOverScroller.abortAnimation();
            return;
        }
        if (mVivoScrollView != null && this.mMode == 1) {
            mVivoScrollView.setFlingFlagEnd();
        }
        this.mScrollerX.finish();
        this.mScrollerY.finish();
    }

    public int timePassed() {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.timePassed();
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.timePassed();
        }
        long time = AnimationUtils.currentAnimationTimeMillis();
        long startTime = Math.min(this.mScrollerX.mStartTime, this.mScrollerY.mStartTime);
        return (int) (time - startTime);
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        this.mAlreadyStart = true;
        if (this.mEnableSpringEffect && this.mSpringOverScroller != null) {
            return this.mSpringOverScroller.isScrollingInDirection(xvel, yvel);
        }
        if (this.mEnableFlingEffect && this.mFlingOverScroller != null) {
            return this.mFlingOverScroller.isScrollingInDirection(xvel, yvel);
        }
        int dx = this.mScrollerX.mFinal - this.mScrollerX.mStart;
        int dy = this.mScrollerY.mFinal - this.mScrollerY.mStart;
        return !isFinished() && Math.signum(xvel) == Math.signum((float) dx) && Math.signum(yvel) == Math.signum((float) dy);
    }

    public void setSpringEffect(Context context, boolean enableSpringEffect) {
        this.mEnableSpringEffect = enableSpringEffect;
        if (this.mEnableSpringEffect) {
            this.mSpringOverScroller = new SpringOverScroller(context, this.mInterpolator);
            setFlingEffect(context, false);
        } else {
            this.mSpringOverScroller = null;
        }
    }

    public void setFlingEffect(Context context, boolean enableFlingEffect) {
        this.mEnableFlingEffect = enableFlingEffect;
        if (this.mEnableFlingEffect) {
            this.mFlingOverScroller = new FlingOverScroller(context, this.mInterpolator);
        } else {
            this.mFlingOverScroller = null;
        }
    }

    public void setSpringEffectParam(Context context, double fling_friction, double speed, double cubic_friction, double cubic_tension, double bounce_friction, double bounce_tension) {
        this.mSpringOverScroller = new SpringOverScroller(context, fling_friction, speed, cubic_friction, cubic_tension, bounce_friction, bounce_tension);
    }

    double getSplineFlingDistance(int velocity) {
        return this.mScrollerY.getSplineFlingDistance(velocity);
    }

    static class SplineOverScroller {
        private static final int BALLISTIC = 2;
        private static final int CUBIC = 1;
        private static final float END_TENSION = 1.0f;
        private static final float GRAVITY = 2000.0f;
        private static final float INFLEXION = 0.35f;
        private static final int NB_SAMPLES = 100;
        private static final float P1 = 0.175f;
        private static final float P2 = 0.35000002f;
        private static final int SPLINE = 0;
        private static final float START_TENSION = 0.5f;
        private Context mContext;
        private float mCurrVelocity;
        private int mCurrentPosition;
        private float mDeceleration;
        private int mDuration;
        private int mFinal;
        private long mLastCurrTime;
        private int mOver;
        private float mPhysicalCoeff;
        private int mSplineDistance;
        private int mSplineDuration;
        private int mStart;
        private long mStartTime;
        private int mVelocity;
        private IVivoPerfBigdata mVivoPerfBigdata;
        private static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        private static final float[] SPLINE_POSITION = new float[101];
        private static final float[] SPLINE_TIME = new float[101];
        private float mFlingFriction = ViewConfiguration.getScrollFriction();
        private int mState = 0;
        private boolean mIsScrolling = false;
        private FrameworkAdapterFactory mFrameworkAdapterFactory = FrameworkAdapterFactory.getFrameworkAdapterFactory();
        private AbsBoostFwkAdapter mboostfwkAdapter = this.mFrameworkAdapterFactory.getBoostFwkAdapter();
        private boolean mFinished = true;

        static {
            float f;
            float x;
            float f2;
            float coef;
            float y;
            float coef2;
            float x_min = 0.0f;
            float y_min = 0.0f;
            for (int i = 0; i < 100; i++) {
                float alpha = i / 100.0f;
                float x_max = 1.0f;
                while (true) {
                    f = 2.0f;
                    x = ((x_max - x_min) / 2.0f) + x_min;
                    f2 = 3.0f;
                    coef = x * 3.0f * (1.0f - x);
                    float tx = ((((1.0f - x) * P1) + (x * P2)) * coef) + (x * x * x);
                    if (Math.abs(tx - alpha) < 1.0E-5d) {
                        break;
                    } else if (tx > alpha) {
                        x_max = x;
                    } else {
                        x_min = x;
                    }
                }
                SPLINE_POSITION[i] = ((((1.0f - x) * 0.5f) + x) * coef) + (x * x * x);
                float y_max = 1.0f;
                while (true) {
                    y = ((y_max - y_min) / f) + y_min;
                    coef2 = y * f2 * (1.0f - y);
                    float dy = ((((1.0f - y) * 0.5f) + y) * coef2) + (y * y * y);
                    if (Math.abs(dy - alpha) < 1.0E-5d) {
                        break;
                    }
                    if (dy > alpha) {
                        y_max = y;
                        f = 2.0f;
                        f2 = 3.0f;
                    } else {
                        y_min = y;
                        f = 2.0f;
                        f2 = 3.0f;
                    }
                }
                SPLINE_TIME[i] = (coef2 * (((1.0f - y) * P1) + (P2 * y))) + (y * y * y);
            }
            float[] fArr = SPLINE_POSITION;
            SPLINE_TIME[100] = 1.0f;
            fArr[100] = 1.0f;
        }

        void setFriction(float friction) {
            this.mFlingFriction = friction;
        }

        SplineOverScroller(Context context) {
            this.mContext = context;
            float ppi = context.getResources().getDisplayMetrics().density * 160.0f;
            this.mPhysicalCoeff = 386.0878f * ppi * 0.84f;
            VivoSystemFrameworkFactory factory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
            if (factory != null) {
                this.mVivoPerfBigdata = factory.createVivoPerfBigdata();
            }
            if (this.mboostfwkAdapter != null) {
                this.mboostfwkAdapter.initScrollScenario(1, 2, this.mContext, this);
            }
        }

        void updateScroll(float q, float q2) {
            int distance = this.mFinal - this.mStart;
            this.mCurrentPosition = this.mStart + Math.round(distance * q);
            this.mCurrVelocity = (q - q2) * 1000.0f * distance;
        }

        private static float getDeceleration(int velocity) {
            if (velocity > 0) {
                return -2000.0f;
            }
            return GRAVITY;
        }

        private void adjustDuration(int start, int oldFinal, int newFinal) {
            int oldDistance = oldFinal - start;
            int newDistance = newFinal - start;
            float x = Math.abs(newDistance / oldDistance);
            int index = (int) (x * 100.0f);
            if (index < 100) {
                float x_inf = index / 100.0f;
                float x_sup = (index + 1) / 100.0f;
                float t_inf = SPLINE_TIME[index];
                float t_sup = SPLINE_TIME[index + 1];
                float timeCoef = (((x - x_inf) / (x_sup - x_inf)) * (t_sup - t_inf)) + t_inf;
                this.mDuration = (int) (this.mDuration * timeCoef);
            }
        }

        void startScroll(int start, int distance, int duration) {
            this.mFinished = false;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mFinal = start + distance;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = duration;
            this.mDeceleration = 0.0f;
            this.mVelocity = 0;
            this.mLastCurrTime = 0L;
            if (OverScroller.mVivoScrollView != null) {
                OverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTime * 1000000);
            }
        }

        void finish() {
            if (this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = false;
                this.mVivoPerfBigdata.setListViewState(0, 0L);
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(1);
            }
            this.mCurrentPosition = this.mFinal;
            this.mFinished = true;
        }

        void setFinalPosition(int position) {
            this.mFinal = position;
            this.mSplineDistance = this.mFinal - this.mStart;
            this.mFinished = false;
        }

        void extendDuration(int extend) {
            long time = AnimationUtils.currentAnimationTimeMillis();
            int elapsedTime = (int) (time - this.mStartTime);
            int i = elapsedTime + extend;
            this.mSplineDuration = i;
            this.mDuration = i;
            this.mFinished = false;
        }

        boolean springback(int start, int min, int max) {
            this.mFinished = true;
            this.mFinal = start;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mVelocity = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = 0;
            if (start < min) {
                startSpringback(start, min, 0);
            } else if (start > max) {
                startSpringback(start, max, 0);
            }
            this.mLastCurrTime = 0L;
            if (OverScroller.mVivoScrollView != null) {
                OverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTime * 1000000);
            }
            return true ^ this.mFinished;
        }

        private void startSpringback(int start, int end, int velocity) {
            this.mFinished = false;
            this.mState = 1;
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mFinal = end;
            int delta = start - end;
            this.mDeceleration = getDeceleration(delta);
            this.mVelocity = -delta;
            this.mOver = Math.abs(delta);
            this.mDuration = (int) (Math.sqrt((delta * (-2.0d)) / this.mDeceleration) * 1000.0d);
        }

        void fling(int start, int velocity, int min, int max, int over) {
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(1);
            }
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(OverScroller.TAG_PHYSICAL, "origin min=" + min + " , max=" + max + " , velocity=" + velocity);
            }
            this.mOver = over;
            this.mFinished = false;
            this.mVelocity = velocity;
            this.mCurrVelocity = velocity;
            this.mSplineDuration = 0;
            this.mDuration = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mStart = start;
            this.mCurrentPosition = start;
            this.mLastCurrTime = 0L;
            if (OverScroller.mVivoScrollView != null) {
                OverScroller.mVivoScrollView.setScrollerStartTime(this.mStartTime * 1000000);
            }
            if (this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = false;
                this.mVivoPerfBigdata.setListViewState(0, 0L);
            }
            if (start > max || start < min) {
                startAfterEdge(start, min, max, velocity);
                return;
            }
            this.mState = 0;
            double totalDistance = 0.0d;
            if (velocity != 0) {
                int splineFlingDuration = getSplineFlingDuration(velocity);
                this.mSplineDuration = splineFlingDuration;
                this.mDuration = splineFlingDuration;
                totalDistance = getSplineFlingDistance(velocity);
            }
            this.mSplineDistance = (int) (Math.signum(velocity) * totalDistance);
            this.mFinal = this.mSplineDistance + start;
            if (this.mFinal < min) {
                adjustDuration(this.mStart, this.mFinal, min);
                this.mFinal = min;
            }
            if (this.mFinal > max) {
                adjustDuration(this.mStart, this.mFinal, max);
                this.mFinal = max;
            }
        }

        private double getSplineDeceleration(int velocity) {
            return Math.log((Math.abs(velocity) * INFLEXION) / (this.mFlingFriction * this.mPhysicalCoeff));
        }

        public double getSplineFlingDistance(int velocity) {
            double l = getSplineDeceleration(velocity);
            double decelMinusOne = DECELERATION_RATE - 1.0d;
            return this.mFlingFriction * this.mPhysicalCoeff * Math.exp((DECELERATION_RATE / decelMinusOne) * l);
        }

        private int getSplineFlingDuration(int velocity) {
            double l = getSplineDeceleration(velocity);
            double decelMinusOne = DECELERATION_RATE - 1.0d;
            return (int) (Math.exp(l / decelMinusOne) * 1000.0d);
        }

        private void fitOnBounceCurve(int start, int end, int velocity) {
            float durationToApex = (-velocity) / this.mDeceleration;
            float velocitySquared = velocity * velocity;
            float distanceToApex = (velocitySquared / 2.0f) / Math.abs(this.mDeceleration);
            float distanceToEdge = Math.abs(end - start);
            float totalDuration = (float) Math.sqrt(((distanceToApex + distanceToEdge) * 2.0d) / Math.abs(this.mDeceleration));
            this.mStartTime -= (int) ((totalDuration - durationToApex) * 1000.0f);
            this.mStart = end;
            this.mCurrentPosition = end;
            this.mVelocity = (int) ((-this.mDeceleration) * totalDuration);
        }

        private void startBounceAfterEdge(int start, int end, int velocity) {
            this.mDeceleration = getDeceleration(velocity == 0 ? start - end : velocity);
            fitOnBounceCurve(start, end, velocity);
            onEdgeReached();
        }

        private void startAfterEdge(int start, int min, int max, int velocity) {
            if (start > min && start < max) {
                Log.e("OverScroller", "startAfterEdge called from a valid position");
                this.mFinished = true;
                return;
            }
            boolean positive = start > max;
            int edge = positive ? max : min;
            int overDistance = start - edge;
            boolean keepIncreasing = overDistance * velocity >= 0;
            if (keepIncreasing) {
                startBounceAfterEdge(start, edge, velocity);
                return;
            }
            double totalDistance = getSplineFlingDistance(velocity);
            if (totalDistance > Math.abs(overDistance)) {
                fling(start, velocity, positive ? min : start, positive ? start : max, this.mOver);
            } else {
                startSpringback(start, edge, velocity);
            }
        }

        void notifyEdgeReached(int start, int end, int over) {
            if (this.mState == 0) {
                this.mOver = over;
                this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                startAfterEdge(start, end, end, (int) this.mCurrVelocity);
            }
        }

        private void onEdgeReached() {
            float velocitySquared = this.mVelocity * this.mVelocity;
            float distance = velocitySquared / (Math.abs(this.mDeceleration) * 2.0f);
            float sign = Math.signum(this.mVelocity);
            if (distance > this.mOver) {
                this.mDeceleration = ((-sign) * velocitySquared) / (this.mOver * 2.0f);
                distance = this.mOver;
            }
            this.mOver = (int) distance;
            this.mState = 2;
            this.mFinal = this.mStart + ((int) (this.mVelocity > 0 ? distance : -distance));
            this.mDuration = -((int) ((this.mVelocity * 1000.0f) / this.mDeceleration));
        }

        boolean continueWhenFinished() {
            switch (this.mState) {
                case 0:
                    if (this.mDuration >= this.mSplineDuration) {
                        return false;
                    }
                    int i = this.mFinal;
                    this.mStart = i;
                    this.mCurrentPosition = i;
                    this.mVelocity = (int) this.mCurrVelocity;
                    this.mDeceleration = getDeceleration(this.mVelocity);
                    this.mStartTime += this.mDuration;
                    onEdgeReached();
                    break;
                case 1:
                    return false;
                case 2:
                    this.mStartTime += this.mDuration;
                    startSpringback(this.mFinal, this.mStart, 0);
                    break;
            }
            update();
            return true;
        }

        boolean update() {
            long time = AnimationUtils.currentAnimationTimeMillis();
            long currentTime = time - this.mStartTime;
            if (OverScroller.mVivoScrollView != null) {
                currentTime = OverScroller.mVivoScrollView.update(this.mStartTime, time);
            }
            long deltaTimeMillis = currentTime - this.mLastCurrTime;
            this.mLastCurrTime = currentTime;
            if (currentTime == 0) {
                return this.mDuration > 0;
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull() && this.mboostfwkAdapter.isScrollSFPEnable() && currentTime < 0) {
                return this.mDuration > 0;
            }
            if (currentTime > this.mDuration) {
                return false;
            }
            if (!this.mIsScrolling && this.mVivoPerfBigdata != null) {
                this.mIsScrolling = true;
                this.mVivoPerfBigdata.setListViewState(1, this.mDuration);
            }
            if (this.mboostfwkAdapter != null && !this.mboostfwkAdapter.isScrollScenarioNull()) {
                this.mboostfwkAdapter.scrollScenariosetBoostStatus(0);
            }
            double distance = 0.0d;
            switch (this.mState) {
                case 0:
                    float t = currentTime / this.mSplineDuration;
                    int index = (int) (t * 100.0f);
                    float distanceCoef = 1.0f;
                    float velocityCoef = 0.0f;
                    if (index >= 0 && index < 100) {
                        float t_inf = index / 100.0f;
                        float t_sup = (index + 1) / 100.0f;
                        float d_inf = SPLINE_POSITION[index];
                        float d_sup = SPLINE_POSITION[index + 1];
                        velocityCoef = (d_sup - d_inf) / (t_sup - t_inf);
                        distanceCoef = d_inf + ((t - t_inf) * velocityCoef);
                    }
                    distance = this.mSplineDistance * distanceCoef;
                    this.mCurrVelocity = ((this.mSplineDistance * velocityCoef) / this.mSplineDuration) * 1000.0f;
                    if (OverScroller.mVivoScrollView != null) {
                        float realVelocity = deltaTimeMillis != 0 ? ((float) distance) / (deltaTimeMillis / 1000.0f) : 0.0f;
                        OverScroller.mVivoScrollView.onScrollFlingUpdate(this.mCurrVelocity, distance, realVelocity);
                        break;
                    }
                    break;
                case 1:
                    float t2 = currentTime / this.mDuration;
                    float t22 = t2 * t2;
                    float sign = Math.signum(this.mVelocity);
                    distance = this.mOver * sign * ((3.0f * t22) - ((2.0f * t2) * t22));
                    this.mCurrVelocity = this.mOver * sign * 6.0f * ((-t2) + t22);
                    break;
                case 2:
                    float t3 = currentTime / 1000.0f;
                    this.mCurrVelocity = this.mVelocity + (this.mDeceleration * t3);
                    distance = (this.mVelocity * t3) + (((this.mDeceleration * t3) * t3) / 2.0f);
                    break;
            }
            int oldPositon = this.mCurrentPosition;
            this.mCurrentPosition = this.mStart + ((int) Math.round(distance));
            if (OverScroller.DEBUG_PHYSICAL) {
                VLog.d(OverScroller.TAG_PHYSICAL, "mDeltaPosition 1 = " + (this.mCurrentPosition - oldPositon));
                return true;
            }
            return true;
        }
    }
}
