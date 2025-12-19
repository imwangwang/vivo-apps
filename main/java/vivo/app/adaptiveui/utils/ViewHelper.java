package vivo.app.adaptiveui.utils;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.strategy.ImageFlag;
import vivo.app.adaptiveui.strategy.ViewFlag;

/* loaded from: classes5.dex */
public class ViewHelper {
    private static final String GET_STATIC_LAYOUT = "getStaticLayout";
    private static final String GET_TEXT_LAYOUT = "getTextLayout";
    private static final String GET_TEXT_SIZE = "getTextSize";
    private static final String SET_TEXT_SIZE = "setTextSize";
    private static final HashSet<String> VIEW_PAGER_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.1
        AnonymousClass1() {
            add("android.support.v4.view.ViewPager");
            add("androidx.viewpager.widget.ViewPager");
        }
    };
    private static final HashSet<String> RECYCLER_VIEW_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.2
        AnonymousClass2() {
            add("androidx.recyclerview.widget.RecyclerView");
            add("android.support.v7.widget.RecyclerView");
        }
    };
    private static final HashSet<String> WX_TEXT_VIEW_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.3
        AnonymousClass3() {
            add("com.taobao.weex.ui.view.WXTextView");
            add("org.apache.weex.ui.view.WXTextView");
        }
    };
    private static final HashSet<String> DX_NATIVE_TEXT_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.4
        AnonymousClass4() {
            add("com.taobao.android.dinamicx.view.DXNativeFastText");
        }
    };
    private static final HashSet<String> REACT_TEXT_VIEW_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.5
        AnonymousClass5() {
            add("com.baidu.talos.core.render.views.text.ReactTextView");
        }
    };
    private static final Map<String, String> SPECIAL_ACTIVITY_LIST = new HashMap<String, String>() { // from class: vivo.app.adaptiveui.utils.ViewHelper.6
        AnonymousClass6() {
            put("com.ss.android.auto.activity.SplashActivity", "com.ss.android.auto.policy.AutoPrivacyActivity");
            put("com.netease.cloudmusic.activity.IconChangeDefaultAlias", "com.netease.cloudmusic.activity.MainActivity");
            put("com.qiyi.video.WelcomeActivity", "org.qiyi.android.video.MainActivity");
        }
    };

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$1 */
    class AnonymousClass1 extends HashSet<String> {
        AnonymousClass1() {
            add("android.support.v4.view.ViewPager");
            add("androidx.viewpager.widget.ViewPager");
        }
    }

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$2 */
    class AnonymousClass2 extends HashSet<String> {
        AnonymousClass2() {
            add("androidx.recyclerview.widget.RecyclerView");
            add("android.support.v7.widget.RecyclerView");
        }
    }

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$3 */
    class AnonymousClass3 extends HashSet<String> {
        AnonymousClass3() {
            add("com.taobao.weex.ui.view.WXTextView");
            add("org.apache.weex.ui.view.WXTextView");
        }
    }

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$4 */
    class AnonymousClass4 extends HashSet<String> {
        AnonymousClass4() {
            add("com.taobao.android.dinamicx.view.DXNativeFastText");
        }
    }

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$5 */
    class AnonymousClass5 extends HashSet<String> {
        AnonymousClass5() {
            add("com.baidu.talos.core.render.views.text.ReactTextView");
        }
    }

    /* renamed from: vivo.app.adaptiveui.utils.ViewHelper$6 */
    class AnonymousClass6 extends HashMap<String, String> {
        AnonymousClass6() {
            put("com.ss.android.auto.activity.SplashActivity", "com.ss.android.auto.policy.AutoPrivacyActivity");
            put("com.netease.cloudmusic.activity.IconChangeDefaultAlias", "com.netease.cloudmusic.activity.MainActivity");
            put("com.qiyi.video.WelcomeActivity", "org.qiyi.android.video.MainActivity");
        }
    }

    public static ViewFlag getViewFlag(Object object) {
        if (object instanceof View) {
            return getViewFlag((View) object);
        }
        return null;
    }

    public static ViewFlag getViewFlag(View view) {
        ViewFlag viewFlag;
        ViewFlag viewFlag2 = view.getViewFlag();
        if (viewFlag2 != null) {
            return viewFlag2;
        }
        if (view instanceof ImageView) {
            viewFlag = new ImageFlag();
        } else {
            viewFlag = new ViewFlag();
        }
        view.setViewFlag(viewFlag);
        return viewFlag;
    }

    public static String getActivityName(View view) {
        ViewFlag flag = getViewFlag(view);
        if (flag.getActivityName() != null) {
            return flag.getActivityName();
        }
        CharSequence title = view.getVivoViewTitle();
        if (title == null) {
            return null;
        }
        String[] names = title.toString().split("/");
        String name = names[names.length - 1];
        if (SPECIAL_ACTIVITY_LIST.containsKey(name)) {
            name = SPECIAL_ACTIVITY_LIST.get(name);
        }
        flag.setActivityName(name);
        return name;
    }

    public static boolean isViewPager(View view) {
        return matchView(view, VIEW_PAGER_SET);
    }

    public static boolean isRecyclerView(View view) {
        return matchView(view, RECYCLER_VIEW_SET);
    }

    public static boolean isTextView(View view) {
        if (view == null) {
            return false;
        }
        return (view instanceof TextView) || WX_TEXT_VIEW_SET.contains(view.getClass().getName()) || REACT_TEXT_VIEW_SET.contains(view.getClass().getName());
    }

    public static boolean matchView(View view, Set<String> classSet) {
        return matchClass(view, classSet, View.class.getName());
    }

    public static boolean matchClass(Object object, Set<String> classSet, String exclude) {
        if (object == null) {
            return false;
        }
        for (Class cls = object.getClass(); cls != null; cls = cls.getSuperclass()) {
            String className = cls.getName();
            if (classSet.contains(className)) {
                return true;
            }
            if (TextUtils.equals(className, exclude)) {
                return false;
            }
        }
        return false;
    }

    public static float getTextSize(View view) {
        if (view instanceof TextView) {
            return ((TextView) view).getTextSize();
        }
        if (WX_TEXT_VIEW_SET.contains(view.getClass().getName())) {
            try {
                Layout layout = (Layout) ReflectUtils.setClass(view).setMethod(GET_TEXT_LAYOUT, new Class[0]).invokeMethod();
                if (layout != null && layout.getPaint() != null) {
                    return layout.getPaint().getTextSize();
                }
            } catch (Exception e) {
                DebugConfig.debugUtils("getTextSize, WXTextView, error, " + e);
            }
        }
        if (DX_NATIVE_TEXT_SET.contains(view.getClass().getName())) {
            try {
                Layout layout2 = (Layout) ReflectUtils.setClass(view).setMethod(GET_STATIC_LAYOUT, new Class[0]).invokeMethod();
                if (layout2 != null && layout2.getPaint() != null) {
                    return layout2.getPaint().getTextSize();
                }
            } catch (Exception e2) {
                DebugConfig.debugUtils("getTextSize, DXNativeFastText, error, " + e2);
            }
        }
        if (REACT_TEXT_VIEW_SET.contains(view.getClass().getName())) {
            try {
                return ((Float) ReflectUtils.setClass(view).setMethod(GET_TEXT_SIZE, new Class[0]).invokeMethod()).floatValue();
            } catch (Exception e3) {
                DebugConfig.debugUtils("getTextSize, ReactTextView, error, " + e3);
                return -1.0f;
            }
        }
        return -1.0f;
    }

    public static void setTextSize(View view, float size) {
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(0, size);
        }
        if (WX_TEXT_VIEW_SET.contains(view.getClass().getName())) {
            try {
                Layout layout = (Layout) ReflectUtils.setClass(view).setMethod(GET_TEXT_LAYOUT, new Class[0]).invokeMethod();
                if (layout != null && layout.getPaint() != null) {
                    layout.getPaint().setTextSize(size);
                }
            } catch (Exception e) {
                DebugConfig.debugConfig("WXTextView error, " + e);
            }
        }
        if (DX_NATIVE_TEXT_SET.contains(view.getClass().getName())) {
            try {
                Layout layout2 = (Layout) ReflectUtils.setClass(view).setMethod(GET_STATIC_LAYOUT, new Class[0]).invokeMethod();
                if (layout2 != null && layout2.getPaint() != null) {
                    layout2.getPaint().setTextSize(size);
                }
            } catch (Exception e2) {
                DebugConfig.debugConfig("DXNativeFastText error, " + e2);
            }
        }
        if (REACT_TEXT_VIEW_SET.contains(view.getClass().getName())) {
            try {
                ReflectUtils.setClass(view).setMethod(SET_TEXT_SIZE, Integer.TYPE, Float.TYPE).setArgs(0, Float.valueOf(size)).invokeMethod();
            } catch (Exception e3) {
                DebugConfig.debugConfig("ReactTextView error, " + e3);
            }
        }
    }
}
