package com.android.internal.accessibility;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: classes3.dex */
public interface IVivoAccessibilityShortcutController {
    void checkIfNeedToChangeShortcut(Context context);

    void onClickShortcutWarningDialogButton(String str);

    void performAccessibilityShortcut(ComponentName componentName, boolean z);
}
