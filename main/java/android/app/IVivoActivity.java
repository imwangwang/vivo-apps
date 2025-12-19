package android.app;

import android.window.WindowAnimBoostManager;

/* loaded from: classes.dex */
public interface IVivoActivity {
    WindowAnimBoostManager.WindowAnimBoostInfo fillWindowAnimBoostInfo(WindowAnimBoostManager.WindowAnimBoostInfo windowAnimBoostInfo);

    void finish();

    void handleCoverView();

    boolean isVivoFreeformNeedSupportMultiWindow(Activity activity, int i);

    void moveTaskToBack(boolean z);

    void onSplitScreenModeChanged(boolean z);

    void onVivoFreeformModeChanged(boolean z);
}
