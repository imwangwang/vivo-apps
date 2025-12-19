package android.app;

import android.app.NotificationManager;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes.dex */
public interface IVivoNotificationManager {
    boolean addPackagesAllowInFocusMode(List<String> list, int[] iArr, int i);

    boolean deleteFocusMode(int i);

    List<NotificationManager.Policy> getAllFocusMode();

    NotificationManager.Policy getFocusModePolicyById(int i);

    int getLatestFocusModeSwitch();

    int getLatestManualRuleId();

    long getLatestManualTimeStamp();

    List<String> getPackagesAllowedInFocusMode(int i);

    boolean hasOngoingNotification(String str, int i);

    boolean isNotificationOpen(String str, int i);

    boolean removePackageInFocusMode(String str, int i, int i2);

    void requestNotificationPermission(String str);

    boolean requestSecondlyInquiry(String str, int i, long j);

    boolean setFocusModePolicy(NotificationManager.Policy policy, int i);

    boolean setInterruptionFilterForFocusMode(String str, int i, int i2, boolean z);

    void setLatestManualTimeStamp(long j);

    void setSecondlyInquirySettled(String str, int i);

    boolean setWatchFocusMode(Bundle bundle);
}
