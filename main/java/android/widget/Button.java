package android.widget;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.RemotableViewMethod;
import android.view.flags.Flags;
import android.widget.RemoteViews;
import com.vivo.common.utils.VLog;
import vivo.util.VivoThemeUtil;

@RemoteViews.RemoteView
/* loaded from: classes4.dex */
public class Button extends TextView {
    static final String LOG_TAG = "Button";
    private static boolean hasInitCondition = false;
    private static boolean isVigourTheme = false;
    private static boolean isSystemApp = false;

    public Button(Context context) {
        this(context, null);
    }

    public Button(Context context, AttributeSet attrs) {
        this(context, attrs, 16842824);
    }

    public Button(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public Button(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        if (!hasInitCondition) {
            hasInitCondition = true;
            isVigourTheme = VivoThemeUtil.isVigourTheme(context);
            isSystemApp = isSystemApp(context);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent event, int pointerIndex) {
        if (isVigourTheme || isSystemApp) {
            return super.onResolvePointerIcon(event, pointerIndex);
        }
        if (!Flags.enableArrowIconOnHoverWhenClickable() && getPointerIcon() == null && isClickable() && isEnabled() && event.isFromSource(8194)) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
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

    @RemotableViewMethod
    public void buttonRemoteMethod(Bundle bundle) {
        GradientDrawable.Orientation orientation;
        if (bundle == null) {
            return;
        }
        String method = bundle.getString(CalendarContract.RemindersColumns.METHOD);
        VLog.d(LOG_TAG, "buttonRemoteMethod. method=" + method);
        if ("setGradientDrawableColor".equals(method)) {
            int color = bundle.getInt("color");
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) getBackground();
                gradientDrawable.mutate();
                gradientDrawable.setColor(color);
                return;
            }
            return;
        }
        if ("setGradientDrawableStroke".equals(method)) {
            int width = bundle.getInt("width");
            int color2 = bundle.getInt("color");
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable2 = (GradientDrawable) getBackground();
                gradientDrawable2.mutate();
                gradientDrawable2.setStroke(width, color2);
                return;
            }
            return;
        }
        if ("setGradientDrawableColors".equals(method)) {
            if (getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable3 = (GradientDrawable) getBackground();
                gradientDrawable3.mutate();
                if (bundle.containsKey("colors")) {
                    int[] colors = bundle.getIntArray("colors");
                    gradientDrawable3.setColors(colors);
                }
                if (bundle.containsKey("orientation")) {
                    int orientationInt = bundle.getInt("orientation");
                    switch (orientationInt) {
                        case 1:
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                            break;
                        case 2:
                            orientation = GradientDrawable.Orientation.TR_BL;
                            break;
                        case 3:
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                            break;
                        case 4:
                            orientation = GradientDrawable.Orientation.BR_TL;
                            break;
                        case 5:
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                            break;
                        case 6:
                            orientation = GradientDrawable.Orientation.BL_TR;
                            break;
                        case 7:
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                            break;
                        case 8:
                            orientation = GradientDrawable.Orientation.TL_BR;
                            break;
                        default:
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                            break;
                    }
                    gradientDrawable3.setOrientation(orientation);
                    return;
                }
                return;
            }
            return;
        }
        if ("setViewNightMode".equals(method)) {
            int mode = bundle.getInt("mode");
            setNightMode(mode);
        } else {
            VLog.d(LOG_TAG, "buttonRemoteMethod method " + method + " not exist!");
        }
    }
}
