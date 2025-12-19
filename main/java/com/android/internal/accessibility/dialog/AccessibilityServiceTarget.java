package com.android.internal.accessibility.dialog;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import com.android.internal.accessibility.dialog.TargetAdapter;
import com.android.internal.accessibility.util.ShortcutUtils;

/* loaded from: classes3.dex */
class AccessibilityServiceTarget extends AccessibilityTarget {
    private final AccessibilityServiceInfo mAccessibilityServiceInfo;

    AccessibilityServiceTarget(Context context, int shortcutType, int fragmentType, AccessibilityServiceInfo serviceInfo) {
        super(context, shortcutType, fragmentType, ShortcutUtils.isShortcutContained(context, shortcutType, serviceInfo.getComponentName().flattenToString()), serviceInfo.getComponentName().flattenToString(), serviceInfo.getResolveInfo().serviceInfo.applicationInfo.uid, serviceInfo.getResolveInfo().loadLabel(context.getPackageManager()), serviceInfo.getResolveInfo().loadIcon(context.getPackageManager()), ShortcutUtils.convertToKey(shortcutType));
        this.mAccessibilityServiceInfo = serviceInfo;
    }

    @Override // com.android.internal.accessibility.dialog.AccessibilityTarget, com.android.internal.accessibility.dialog.TargetOperations
    public void updateActionItem(TargetAdapter.ViewHolder holder, int shortcutMenuMode) {
        super.updateActionItem(holder, shortcutMenuMode);
        boolean isAllowed = AccessibilityTargetHelper.isAccessibilityTargetAllowed(getContext(), getComponentName().getPackageName(), getUid());
        boolean enabled = false;
        boolean isEditMenuMode = shortcutMenuMode == 1;
        if (isAllowed || (isEditMenuMode && isShortcutEnabled())) {
            enabled = true;
        }
        holder.mCheckBoxView.setEnabled(enabled);
        holder.mIconView.setEnabled(enabled);
        holder.mLabelView.setEnabled(enabled);
        holder.mStatusView.setEnabled(enabled);
    }

    public AccessibilityServiceInfo getAccessibilityServiceInfo() {
        return this.mAccessibilityServiceInfo;
    }
}
