package android.app.unisocpower;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.SystemProperties;
import android.os.WorkSource;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AbsPowerGuru {
    public static final String HEARTBEAT_ENABLE = "persist.sys.heartbeat.enable";

    public AbsPowerGuru(IPowerGuru service, Context ctx) {
    }

    public static boolean isEnabled() {
        return 1 == SystemProperties.getInt(HEARTBEAT_ENABLE, 1);
    }

    public void testHello() {
    }

    public boolean notifyPowerguruAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation) {
        return false;
    }

    public boolean notifyAlarm(int type, long when, long whenElapsed, long windowLength, long maxWhen, long interval, PendingIntent operation, int flags, WorkSource workSource, AlarmManager.AlarmClockInfo alarmClock, int uid, String pkgName) {
        return false;
    }

    public List<PowerGuruAlarmInfo> getBeatList() {
        return null;
    }

    public List<String> getWhiteList() {
        return null;
    }

    public boolean delWhiteAppfromList(String appname) {
        return false;
    }

    public List<String> getWhiteCandicateList() {
        return null;
    }

    public boolean addWhiteAppfromList(String appname) {
        return false;
    }

    public void noteWakeupAlarm(String sourcePkg, int sourceUid) {
    }
}
