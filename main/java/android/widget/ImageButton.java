package android.widget;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.flags.Flags;
import android.widget.RemoteViews;
import vivo.util.VivoThemeUtil;

@RemoteViews.RemoteView
/* loaded from: classes4.dex */
public class ImageButton extends ImageView {
    private static boolean hasInitCondition = false;
    private static boolean isVigourTheme = false;
    private static boolean isSystemApp = false;

    public ImageButton(Context context) {
        this(context, null);
    }

    public ImageButton(Context context, AttributeSet attrs) {
        this(context, attrs, 16842866);
    }

    public ImageButton(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public ImageButton(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        setFocusable(true);
        if (!hasInitCondition) {
            hasInitCondition = true;
            isVigourTheme = VivoThemeUtil.isVigourTheme(context);
            isSystemApp = isSystemApp(context);
        }
    }

    @Override // android.view.View
    protected boolean onSetAlpha(int alpha) {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ImageButton.class.getName();
    }

    @Override // android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent event, int pointerIndex) {
        int pointerIcon;
        if (isVigourTheme || isSystemApp) {
            return super.onResolvePointerIcon(event, pointerIndex);
        }
        if (getPointerIcon() == null && isClickable() && isEnabled() && event.isFromSource(8194)) {
            if (Flags.enableArrowIconOnHoverWhenClickable()) {
                pointerIcon = 1000;
            } else {
                pointerIcon = 1002;
            }
            return PointerIcon.getSystemIcon(getContext(), pointerIcon);
        }
        return super.onResolvePointerIcon(event, pointerIndex);
    }

    private boolean isSystemApp(Context context) {
        PackageInfo info;
        if (context == null) {
            return false;
        }
        try {
            String packageName = context.getPackageName();
            if (packageName == null || (info = context.getPackageManager().getPackageInfo(packageName, 0)) == null) {
                return false;
            }
            boolean isSystemPackageName = packageName.contains("com.android.") || packageName.contains("com.bbk.") || packageName.contains("com.vivo.") || packageName.contains("com.iqoo.") || packageName.contains("com.mediatek.") || packageName.contains("com.qualcomm.") || packageName.equals("android") || packageName.contains("com.quicinc.") || packageName.contains("com.baidu.input_bbk.");
            if ((info.applicationInfo.flags & 1) == 0) {
                if ((info.applicationInfo.flags & 128) == 0) {
                    return false;
                }
            }
            return isSystemPackageName;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
