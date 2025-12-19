package com.android.internal.accessibility.dialog;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.BidiFormatter;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.internal.R;
import com.android.internal.accessibility.VivoDialogUtils;
import java.util.Locale;

/* loaded from: classes3.dex */
public class AccessibilityServiceWarning {
    public static AlertDialog createAccessibilityServiceWarningDialog(Context context, AccessibilityServiceInfo info, View.OnClickListener allowListener, View.OnClickListener denyListener, View.OnClickListener uninstallListener) {
        return createAccessibilityServiceWarningDialog(context, info, allowListener, denyListener, uninstallListener, "com.android.settings".equals(context.getPackageName()));
    }

    public static AlertDialog createAccessibilityServiceWarningDialog(Context context, AccessibilityServiceInfo info, final View.OnClickListener allowListener, final View.OnClickListener denyListener, final View.OnClickListener uninstallListener, boolean isVivo) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, 51314692);
        builder.setView(createAccessibilityServiceWarningDialogContentView(context, info, allowListener, denyListener, uninstallListener, isVivo)).setCancelable(true);
        if (isVivo) {
            builder.setNegativeButton(R.string.accessibility_dialog_button_allow, new DialogInterface.OnClickListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityServiceWarning$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    allowListener.onClick(null);
                }
            });
            builder.setPositiveButton(R.string.accessibility_dialog_button_deny, new DialogInterface.OnClickListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityServiceWarning$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    denyListener.onClick(null);
                }
            });
            if (!info.getResolveInfo().serviceInfo.applicationInfo.isSystemApp()) {
                builder.setNeutralButton(R.string.accessibility_dialog_button_uninstall, new DialogInterface.OnClickListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityServiceWarning$$ExternalSyntheticLambda3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        uninstallListener.onClick(null);
                    }
                });
            }
        }
        AlertDialog ad = builder.create();
        if (isVivo) {
            ad.create();
            VivoDialogUtils.setDialogButtonsColor(ad, context);
        }
        Window window = ad.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.privateFlags |= 524288;
        params.type = 2008;
        window.setAttributes(params);
        return ad;
    }

    public static View createAccessibilityServiceWarningDialogContentView(Context context, AccessibilityServiceInfo info, View.OnClickListener allowListener, View.OnClickListener denyListener, View.OnClickListener uninstallListener) {
        return createAccessibilityServiceWarningDialogContentView(context, info, allowListener, denyListener, uninstallListener, false);
    }

    private static View createAccessibilityServiceWarningDialogContentView(Context context, AccessibilityServiceInfo info, View.OnClickListener allowListener, View.OnClickListener denyListener, View.OnClickListener uninstallListener, boolean isVivo) {
        Drawable icon;
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(LayoutInflater.class);
        View content = inflater.inflate(R.layout.accessibility_service_warning, (ViewGroup) null);
        if (info.getResolveInfo().getIconResource() == 0) {
            icon = context.getDrawable(R.drawable.ic_accessibility_generic);
        } else {
            icon = info.getResolveInfo().loadIcon(context.getPackageManager());
        }
        ImageView permissionDialogIcon = (ImageView) content.findViewById(R.id.accessibility_permissionDialog_icon);
        permissionDialogIcon.lambda$setImageURIAsync$0(icon);
        TextView permissionDialogTitle = (TextView) content.findViewById(R.id.accessibility_permissionDialog_title);
        permissionDialogTitle.lambda$setTextAsync$0(context.getString(R.string.accessibility_enable_service_title, getServiceName(context, info)));
        Button permissionAllowButton = (Button) content.findViewById(R.id.accessibility_permission_enable_allow_button);
        Button permissionDenyButton = (Button) content.findViewById(R.id.accessibility_permission_enable_deny_button);
        permissionAllowButton.setOnClickListener(allowListener);
        permissionAllowButton.setOnTouchListener(getTouchConsumingListener());
        permissionDenyButton.setOnClickListener(denyListener);
        Button uninstallButton = (Button) content.findViewById(R.id.accessibility_permission_enable_uninstall_button);
        if (!info.getResolveInfo().serviceInfo.applicationInfo.isSystemApp()) {
            uninstallButton.setVisibility(0);
            uninstallButton.setOnClickListener(uninstallListener);
        }
        if (isVivo) {
            permissionAllowButton.setVisibility(8);
            permissionDenyButton.setVisibility(8);
            uninstallButton.setVisibility(8);
        }
        return content;
    }

    public static View.OnTouchListener getTouchConsumingListener() {
        return new View.OnTouchListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityServiceWarning$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AccessibilityServiceWarning.lambda$getTouchConsumingListener$3(view, motionEvent);
            }
        };
    }

    static /* synthetic */ boolean lambda$getTouchConsumingListener$3(View view, MotionEvent event) {
        if ((event.getFlags() & 1) == 0 && (event.getFlags() & 2) == 0) {
            return false;
        }
        if (event.getAction() == 1) {
            Toast.makeText(view.getContext(), R.string.accessibility_dialog_touch_filtered_warning, 0).show();
        }
        return true;
    }

    private static CharSequence getServiceName(Context context, AccessibilityServiceInfo info) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        CharSequence label = info.getResolveInfo().loadLabel(context.getPackageManager());
        return BidiFormatter.getInstance(locale).unicodeWrap(label);
    }
}
