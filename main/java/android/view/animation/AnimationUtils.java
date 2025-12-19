package android.view.animation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.flags.Flags;
import com.android.internal.R;
import com.vivo.VivoSystemFrameworkFactory;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class AnimationUtils {
    private static final int SEQUENTIALLY = 1;
    private static final int TOGETHER = 0;
    private static ThreadLocal<AnimationState> sAnimationState;
    private static boolean sExpectedPresentationTimeFlagValue = Flags.expectedPresentationTimeReadOnly();
    private static IVivoAnimationUtils sVivoAnimationUtils;

    static {
        IVivoAnimationUtils iVivoAnimationUtilsCreateVivoAnimationUtils;
        if (VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null) {
            iVivoAnimationUtilsCreateVivoAnimationUtils = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoAnimationUtils();
        } else {
            iVivoAnimationUtilsCreateVivoAnimationUtils = null;
        }
        sVivoAnimationUtils = iVivoAnimationUtilsCreateVivoAnimationUtils;
        sAnimationState = new ThreadLocal<AnimationState>() { // from class: android.view.animation.AnimationUtils.1
            AnonymousClass1() {
            }

            @Override // java.lang.ThreadLocal
            public AnimationState initialValue() {
                return new AnimationState();
            }
        };
    }

    private static class AnimationState {
        boolean animationClockLocked;
        long currentVsyncTimeMillis;
        long lastReportedTimeMillis;
        long mExpectedPresentationTimeNanos;

        /* synthetic */ AnimationState(AnimationStateIA animationStateIA) {
            this();
        }

        private AnimationState() {
        }
    }

    /* renamed from: android.view.animation.AnimationUtils$1 */
    class AnonymousClass1 extends ThreadLocal<AnimationState> {
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        public AnimationState initialValue() {
            return new AnimationState();
        }
    }

    public static void lockAnimationClock(long vsyncMillis, long expectedPresentationTimeNanos) {
        AnimationState state = sAnimationState.get();
        state.animationClockLocked = true;
        state.currentVsyncTimeMillis = vsyncMillis;
        if (!sExpectedPresentationTimeFlagValue) {
            state.mExpectedPresentationTimeNanos = expectedPresentationTimeNanos;
        }
    }

    public static void lockAnimationClock(long vsyncMillis) {
        AnimationState state = sAnimationState.get();
        state.animationClockLocked = true;
        state.currentVsyncTimeMillis = vsyncMillis;
    }

    public static void unlockAnimationClock() {
        sAnimationState.get().animationClockLocked = false;
    }

    public static long currentAnimationTimeMillis() {
        AnimationState state = sAnimationState.get();
        if (state.animationClockLocked) {
            return Math.max(state.currentVsyncTimeMillis, state.lastReportedTimeMillis);
        }
        state.lastReportedTimeMillis = SystemClock.uptimeMillis();
        return state.lastReportedTimeMillis;
    }

    public static long getExpectedPresentationTimeNanos() {
        if (!sExpectedPresentationTimeFlagValue) {
            return SystemClock.uptimeMillis() * 1000000;
        }
        AnimationState state = sAnimationState.get();
        return state.mExpectedPresentationTimeNanos;
    }

    public static long getExpectedPresentationTimeMillis() {
        return getExpectedPresentationTimeNanos() / 1000000;
    }

    public static Animation loadAnimation(Context context, int id) throws Resources.NotFoundException {
        XmlResourceParser parser = null;
        try {
            try {
                parser = context.getResources().getAnimation(id);
                return createAnimationFromXml(context, parser);
            } catch (IOException | XmlPullParserException ex) {
                throw new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id), ex);
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    private static Animation createAnimationFromXml(Context c, XmlPullParser parser) throws XmlPullParserException, IOException {
        return createAnimationFromXml(c, parser, null, Xml.asAttributeSet(parser));
    }

    private static Animation createAnimationFromXml(Context c, XmlPullParser parser, AnimationSet parent, AttributeSet attrs) throws XmlPullParserException, InflateException, IOException {
        Animation anim = null;
        int depth = parser.getDepth();
        while (true) {
            int type = parser.next();
            if ((type == 3 && parser.getDepth() <= depth) || type == 1) {
                break;
            }
            if (type == 2) {
                String name = parser.getName();
                if (name.equals("set")) {
                    anim = new AnimationSet(c, attrs);
                    createAnimationFromXml(c, parser, (AnimationSet) anim, attrs);
                } else if (name.equals("alpha")) {
                    anim = new AlphaAnimation(c, attrs);
                } else if (name.equals("scale")) {
                    anim = new ScaleAnimation(c, attrs);
                } else if (name.equals("rotate")) {
                    anim = new RotateAnimation(c, attrs);
                } else if (name.equals("translate")) {
                    anim = new TranslateAnimation(c, attrs);
                } else if (name.equals("cliprect")) {
                    anim = new ClipRectAnimation(c, attrs);
                } else if (name.equals("extend")) {
                    anim = new ExtendAnimation(c, attrs);
                } else if (sVivoAnimationUtils != null) {
                    anim = sVivoAnimationUtils.createAnimationFromXml(c, attrs, name);
                    if (anim == null) {
                        throw new InflateException("Unknown animation name: " + parser.getName());
                    }
                } else {
                    throw new InflateException("Unknown animation name: " + parser.getName());
                }
                if (parent != null) {
                    parent.addAnimation(anim);
                }
            }
        }
        return anim;
    }

    public static LayoutAnimationController loadLayoutAnimation(Context context, int id) throws Resources.NotFoundException {
        XmlResourceParser parser = null;
        try {
            try {
                parser = context.getResources().getAnimation(id);
                return createLayoutAnimationFromXml(context, parser);
            } catch (InflateException | IOException | XmlPullParserException ex) {
                throw new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id), ex);
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    private static LayoutAnimationController createLayoutAnimationFromXml(Context c, XmlPullParser parser) throws XmlPullParserException, InflateException, IOException {
        return createLayoutAnimationFromXml(c, parser, Xml.asAttributeSet(parser));
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0055, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.view.animation.LayoutAnimationController createLayoutAnimationFromXml(android.content.Context r7, org.xmlpull.v1.XmlPullParser r8, android.util.AttributeSet r9) throws org.xmlpull.v1.XmlPullParserException, android.view.InflateException, java.io.IOException {
        /*
            r0 = 0
            int r1 = r8.getDepth()
        L5:
            int r2 = r8.next()
            r3 = r2
            r4 = 3
            if (r2 != r4) goto L13
            int r2 = r8.getDepth()
            if (r2 <= r1) goto L55
        L13:
            r2 = 1
            if (r3 == r2) goto L55
            r2 = 2
            if (r3 == r2) goto L1a
            goto L5
        L1a:
            java.lang.String r2 = r8.getName()
            java.lang.String r4 = "layoutAnimation"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L2d
            android.view.animation.LayoutAnimationController r4 = new android.view.animation.LayoutAnimationController
            r4.<init>(r7, r9)
            r0 = r4
            goto L3b
        L2d:
            java.lang.String r4 = "gridLayoutAnimation"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L3c
            android.view.animation.GridLayoutAnimationController r4 = new android.view.animation.GridLayoutAnimationController
            r4.<init>(r7, r9)
            r0 = r4
        L3b:
            goto L5
        L3c:
            android.view.InflateException r4 = new android.view.InflateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Unknown layout animation name: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.animation.AnimationUtils.createLayoutAnimationFromXml(android.content.Context, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet):android.view.animation.LayoutAnimationController");
    }

    public static Animation makeInAnimation(Context c, boolean fromLeft) throws Resources.NotFoundException {
        Animation a;
        if (fromLeft) {
            a = loadAnimation(c, 17432578);
        } else {
            a = loadAnimation(c, R.anim.slide_in_right);
        }
        a.setInterpolator(new DecelerateInterpolator());
        a.setStartTime(currentAnimationTimeMillis());
        return a;
    }

    public static Animation makeOutAnimation(Context c, boolean toRight) throws Resources.NotFoundException {
        Animation a;
        if (toRight) {
            a = loadAnimation(c, 17432579);
        } else {
            a = loadAnimation(c, R.anim.slide_out_left);
        }
        a.setInterpolator(new AccelerateInterpolator());
        a.setStartTime(currentAnimationTimeMillis());
        return a;
    }

    public static Animation makeInChildBottomAnimation(Context c) throws Resources.NotFoundException {
        Animation a = loadAnimation(c, R.anim.slide_in_child_bottom);
        a.setInterpolator(new AccelerateInterpolator());
        a.setStartTime(currentAnimationTimeMillis());
        return a;
    }

    public static Interpolator loadInterpolator(Context context, int id) throws Resources.NotFoundException {
        XmlResourceParser parser = null;
        try {
            try {
                parser = context.getResources().getAnimation(id);
                return createInterpolatorFromXml(context.getResources(), context.getTheme(), parser);
            } catch (InflateException | IOException | XmlPullParserException ex) {
                throw new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id), ex);
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    public static Interpolator loadInterpolator(Resources res, Resources.Theme theme, int id) throws Resources.NotFoundException {
        XmlResourceParser parser = null;
        try {
            try {
                parser = res.getAnimation(id);
                return createInterpolatorFromXml(res, theme, parser);
            } catch (InflateException | IOException | XmlPullParserException ex) {
                throw new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id), ex);
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    private static Interpolator createInterpolatorFromXml(Resources res, Resources.Theme theme, XmlPullParser parser) throws XmlPullParserException, InflateException, IOException {
        BaseInterpolator interpolator = null;
        int depth = parser.getDepth();
        while (true) {
            int type = parser.next();
            if ((type == 3 && parser.getDepth() <= depth) || type == 1) {
                break;
            }
            if (type == 2) {
                AttributeSet attrs = Xml.asAttributeSet(parser);
                String name = parser.getName();
                if (name.equals("linearInterpolator")) {
                    interpolator = new LinearInterpolator();
                } else if (name.equals("accelerateInterpolator")) {
                    interpolator = new AccelerateInterpolator(res, theme, attrs);
                } else if (name.equals("decelerateInterpolator")) {
                    interpolator = new DecelerateInterpolator(res, theme, attrs);
                } else if (name.equals("accelerateDecelerateInterpolator")) {
                    interpolator = new AccelerateDecelerateInterpolator();
                } else if (name.equals("cycleInterpolator")) {
                    interpolator = new CycleInterpolator(res, theme, attrs);
                } else if (name.equals("anticipateInterpolator")) {
                    interpolator = new AnticipateInterpolator(res, theme, attrs);
                } else if (name.equals("overshootInterpolator")) {
                    interpolator = new OvershootInterpolator(res, theme, attrs);
                } else if (name.equals("anticipateOvershootInterpolator")) {
                    interpolator = new AnticipateOvershootInterpolator(res, theme, attrs);
                } else if (name.equals("bounceInterpolator")) {
                    interpolator = new BounceInterpolator();
                } else if (name.equals("pathInterpolator")) {
                    interpolator = new PathInterpolator(res, theme, attrs);
                } else if (sVivoAnimationUtils != null) {
                    interpolator = sVivoAnimationUtils.createInterpolatorFromXml(name);
                    if (interpolator == null) {
                        throw new InflateException("Unknown interpolator name: " + parser.getName());
                    }
                } else {
                    throw new InflateException("Unknown interpolator name: " + parser.getName());
                }
            }
        }
        return interpolator;
    }
}
