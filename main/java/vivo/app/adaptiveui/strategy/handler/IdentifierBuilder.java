package vivo.app.adaptiveui.strategy.handler;

import android.content.res.Resources;
import android.hardware.gnss.GnssSignalType;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashSet;
import java.util.Iterator;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.strategy.ViewFlag;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class IdentifierBuilder {
    private static final int LOOP_NUMBER = 3;
    private static final HashSet<String> ORIGIN_PACKAGE_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.1
        {
            add("android.widget.");
            add("androidx.appcompat.widget");
        }
    };
    private static final HashSet<String> ORIGIN_VIEW_SET = new HashSet<String>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.2
        {
            add("View");
            add("Layout");
            add("EditText");
            add("Button");
            add("Bar");
            add("CheckBox");
        }
    };
    private static final HashSet<Character> SPECIAL_SYMBOL_SET = new HashSet<Character>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.3
        {
            add('+');
            add('.');
            add('=');
            add('-');
            add('*');
        }
    };
    private static final HashSet<String> SPECIAL_CHECK_LIST = new HashSet<String>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.4
        {
            add("com.ss.android.ugc.aweme");
            add("com.ss.android.article.news");
            add("com.mt.mtxx.mtxx");
        }
    };
    private static final HashSet<String> FULL_PATH_LIST = new HashSet<String>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.5
        {
            add("com.jd.jrapp");
            add("com.umetrip.android.msky.app");
            add("com.midea.ai.appliances");
            add("com.cpic.sxbxxe");
            add("com.cgbchina.xpt");
        }
    };
    private static final HashSet<String> ADAPTIVE_MATCH_LIST = new HashSet<String>() { // from class: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.6
        {
            add("IV");
            add("TV");
            add("ET");
            add("LL");
            add("FL");
            add("RL");
            add("CL");
            add("RV");
        }
    };
    private static final StringBuilder mIdBuilder = new StringBuilder(150);

    public static void buildViewId(View view) {
        buildViewId(view, true);
    }

    public static void buildViewId(View view, boolean beforeUpdate) throws Resources.NotFoundException {
        ViewFlag flag = ViewHelper.getViewFlag(view);
        mIdBuilder.setLength(0);
        String childName = "NaN";
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (beforeUpdate) {
                if (!ViewHelper.isRecyclerView(view) && viewGroup.getChildCount() > 0) {
                    View firstChild = viewGroup.getChildAt(0);
                    childName = ViewHelper.getViewFlag(firstChild).getName();
                }
            } else if (!ViewHelper.isRecyclerView(view)) {
                if (viewGroup.getChildCount() == 0) {
                    return;
                }
                View firstChild2 = viewGroup.getChildAt(0);
                childName = ViewHelper.getViewFlag(firstChild2).getName();
                if (childName == null) {
                    return;
                }
            }
        }
        mIdBuilder.append(childName);
        String selfName = flag.getName();
        if (selfName == null) {
            buildViewName(view);
            selfName = flag.getName();
        }
        mIdBuilder.append("/").append(selfName);
        ViewParent next = view.getParent();
        if (FULL_PATH_LIST.contains(AdaptiveUiManager.getInstance().getPkgName())) {
            while (next instanceof ViewGroup) {
                mIdBuilder.append("/");
                String parentName = ViewHelper.getViewFlag(next).getName();
                if (parentName == null) {
                    return;
                }
                mIdBuilder.append(parentName);
                next = next.getParent();
            }
        } else {
            for (int number = 3; (next instanceof ViewGroup) && number > 0; number--) {
                mIdBuilder.append("/");
                String parentName2 = ViewHelper.getViewFlag(next).getName();
                if (parentName2 == null) {
                    return;
                }
                mIdBuilder.append(parentName2);
                next = next.getParent();
            }
        }
        ViewGroup.LayoutParams params = view.getLayoutParams();
        if (params != null) {
            mIdBuilder.append("#(");
            mIdBuilder.append(getParamsName(params.width));
            mIdBuilder.append(", ");
            mIdBuilder.append(getParamsName(params.height));
            mIdBuilder.append(NavigationBarInflaterView.KEY_CODE_END);
        }
        flag.setId(mIdBuilder.toString());
    }

    public static void buildViewName(View view) throws Resources.NotFoundException {
        String name = getViewName(view);
        ViewHelper.getViewFlag(view).setName(name);
    }

    private static String getViewName(View view) throws Resources.NotFoundException {
        ViewFlag flag = ViewHelper.getViewFlag(view);
        if (flag.getName() != null) {
            return flag.getName();
        }
        String name = null;
        int id = view.getId();
        if (id != -1) {
            Resources resources = view.getResources();
            if (id > 0 && Resources.resourceHasPackage(id) && resources != null) {
                try {
                    name = resources.getResourceEntryName(id);
                } catch (Exception e) {
                }
            }
        }
        if (name == null || TextUtils.isEmpty(name) || checkName(name)) {
            name = mappingViewName(view.getClass().getSimpleName());
        }
        String name2 = getRealName(name, view);
        flag.setName(name2);
        return name2;
    }

    private static String getRealName(String rawName, View view) {
        if (checkName(rawName)) {
            for (Class superclass = view.getClass().getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
                String superClassName = superclass.getName();
                String superName = superclass.getSimpleName();
                Iterator<String> it = ORIGIN_PACKAGE_SET.iterator();
                while (it.hasNext()) {
                    String packageName = it.next();
                    if (superClassName.contains(packageName)) {
                        return mappingViewName(superName);
                    }
                }
                Iterator<String> it2 = ORIGIN_VIEW_SET.iterator();
                while (it2.hasNext()) {
                    String viewName = it2.next();
                    if (superName.contains(viewName)) {
                        return mappingViewName(superName);
                    }
                }
            }
        }
        return rawName;
    }

    private static boolean isAdaptiveMatchName(String name) {
        return ADAPTIVE_MATCH_LIST.contains(name);
    }

    private static boolean checkName(String name) {
        if (isAdaptiveMatchName(name)) {
            return false;
        }
        if (SPECIAL_CHECK_LIST.contains(AdaptiveUiManager.getInstance().getPkgName())) {
            if (name.length() <= 5) {
                for (int i = 0; i < name.length(); i++) {
                    char letter = name.charAt(i);
                    if (SPECIAL_SYMBOL_SET.contains(Character.valueOf(letter)) || Character.isDigit(letter)) {
                        return true;
                    }
                }
                int i2 = name.length();
                if (i2 <= 3) {
                    return true;
                }
            }
        } else if (name.length() <= 3) {
            for (int i3 = 0; i3 < name.length(); i3++) {
                char letter2 = name.charAt(i3);
                if (!Character.isLowerCase(letter2) && !Character.isDigit(letter2) && letter2 != '_') {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String mappingViewName(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case -938935918: goto L4e;
                case -443652810: goto L44;
                case -237065308: goto L3a;
                case 1125864064: goto L30;
                case 1127291599: goto L26;
                case 1310765783: goto L1c;
                case 1666676343: goto L12;
                case 2114496391: goto L8;
                default: goto L7;
            }
        L7:
            goto L58
        L8:
            java.lang.String r0 = "ConstraintLayout"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 6
            goto L59
        L12:
            java.lang.String r0 = "EditText"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 2
            goto L59
        L1c:
            java.lang.String r0 = "FrameLayout"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 4
            goto L59
        L26:
            java.lang.String r0 = "LinearLayout"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 3
            goto L59
        L30:
            java.lang.String r0 = "ImageView"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 0
            goto L59
        L3a:
            java.lang.String r0 = "RecyclerView"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 7
            goto L59
        L44:
            java.lang.String r0 = "RelativeLayout"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 5
            goto L59
        L4e:
            java.lang.String r0 = "TextView"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 1
            goto L59
        L58:
            r0 = -1
        L59:
            switch(r0) {
                case 0: goto L72;
                case 1: goto L6f;
                case 2: goto L6c;
                case 3: goto L69;
                case 4: goto L66;
                case 5: goto L63;
                case 6: goto L60;
                case 7: goto L5d;
                default: goto L5c;
            }
        L5c:
            return r1
        L5d:
            java.lang.String r0 = "RV"
            return r0
        L60:
            java.lang.String r0 = "CL"
            return r0
        L63:
            java.lang.String r0 = "RL"
            return r0
        L66:
            java.lang.String r0 = "FL"
            return r0
        L69:
            java.lang.String r0 = "LL"
            return r0
        L6c:
            java.lang.String r0 = "ET"
            return r0
        L6f:
            java.lang.String r0 = "TV"
            return r0
        L72:
            java.lang.String r0 = "IV"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.adaptiveui.strategy.handler.IdentifierBuilder.mappingViewName(java.lang.String):java.lang.String");
    }

    private static String getParamsName(int params) {
        if (params == -1) {
            return GnssSignalType.CODE_TYPE_M;
        }
        if (params == -2) {
            return GnssSignalType.CODE_TYPE_W;
        }
        if (params == 0 || params <= 0) {
            return GnssSignalType.CODE_TYPE_Z;
        }
        return GnssSignalType.CODE_TYPE_P;
    }
}
