package android.app.time;

import android.annotation.SystemApi;
import android.app.time.ITimeZoneDetectorListener;
import android.app.timedetector.ITimeDetectorService;
import android.app.timedetector.ManualTimeSuggestion;
import android.app.timezonedetector.ITimeZoneDetectorService;
import android.app.timezonedetector.ManualTimeZoneSuggestion;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: classes.dex */
public final class TimeManager {
    private static final boolean DEBUG = true;
    private static final String TAG = "time.TimeManager";
    private ArrayMap<TimeZoneDetectorListener, TimeZoneDetectorListener> mTimeZoneDetectorListeners;
    private ITimeZoneDetectorListener mTimeZoneDetectorReceiver;
    private final Object mLock = new Object();
    private final ITimeZoneDetectorService mITimeZoneDetectorService = ITimeZoneDetectorService.Stub.asInterface(ServiceManager.getServiceOrThrow("time_zone_detector"));
    private final ITimeDetectorService mITimeDetectorService = ITimeDetectorService.Stub.asInterface(ServiceManager.getServiceOrThrow("time_detector"));

    @FunctionalInterface
    public interface TimeZoneDetectorListener {
        void onChange();
    }

    public TimeZoneCapabilitiesAndConfig getTimeZoneCapabilitiesAndConfig() {
        Log.d(TAG, "getTimeZoneCapabilitiesAndConfig called");
        try {
            return this.mITimeZoneDetectorService.getCapabilitiesAndConfig();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TimeCapabilitiesAndConfig getTimeCapabilitiesAndConfig() {
        Log.d(TAG, "getTimeCapabilitiesAndConfig called");
        try {
            return this.mITimeDetectorService.getCapabilitiesAndConfig();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean updateTimeConfiguration(TimeConfiguration configuration) {
        Log.d(TAG, "updateTimeConfiguration called: " + configuration);
        try {
            return this.mITimeDetectorService.updateConfiguration(configuration);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean updateTimeZoneConfiguration(TimeZoneConfiguration configuration) {
        Log.d(TAG, "updateTimeZoneConfiguration called: " + configuration);
        try {
            return this.mITimeZoneDetectorService.updateConfiguration(configuration);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addTimeZoneDetectorListener(final Executor executor, final TimeZoneDetectorListener listener) {
        Log.d(TAG, "addTimeZoneDetectorListener called: " + listener);
        synchronized (this.mLock) {
            if (this.mTimeZoneDetectorListeners == null) {
                this.mTimeZoneDetectorListeners = new ArrayMap<>();
            } else if (this.mTimeZoneDetectorListeners.containsKey(listener)) {
                return;
            }
            if (this.mTimeZoneDetectorReceiver == null) {
                ITimeZoneDetectorListener iListener = new ITimeZoneDetectorListener.Stub() { // from class: android.app.time.TimeManager.1
                    @Override // android.app.time.ITimeZoneDetectorListener
                    public void onChange() {
                        TimeManager.this.notifyTimeZoneDetectorListeners();
                    }
                };
                this.mTimeZoneDetectorReceiver = iListener;
                try {
                    this.mITimeZoneDetectorService.addListener(this.mTimeZoneDetectorReceiver);
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            this.mTimeZoneDetectorListeners.put(listener, new TimeZoneDetectorListener() { // from class: android.app.time.TimeManager$$ExternalSyntheticLambda1
                @Override // android.app.time.TimeManager.TimeZoneDetectorListener
                public final void onChange() {
                    TimeManager.lambda$addTimeZoneDetectorListener$0(executor, listener);
                }
            });
        }
    }

    static /* synthetic */ void lambda$addTimeZoneDetectorListener$0(Executor executor, final TimeZoneDetectorListener listener) {
        Objects.requireNonNull(listener);
        executor.execute(new Runnable() { // from class: android.app.time.TimeManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                listener.onChange();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyTimeZoneDetectorListeners() {
        synchronized (this.mLock) {
            if (this.mTimeZoneDetectorListeners != null && !this.mTimeZoneDetectorListeners.isEmpty()) {
                ArrayMap<TimeZoneDetectorListener, TimeZoneDetectorListener> timeZoneDetectorListeners = new ArrayMap<>(this.mTimeZoneDetectorListeners);
                int size = timeZoneDetectorListeners.size();
                for (int i = 0; i < size; i++) {
                    timeZoneDetectorListeners.valueAt(i).onChange();
                }
            }
        }
    }

    public void removeTimeZoneDetectorListener(TimeZoneDetectorListener listener) {
        Log.d(TAG, "removeConfigurationListener called: " + listener);
        synchronized (this.mLock) {
            if (this.mTimeZoneDetectorListeners != null && !this.mTimeZoneDetectorListeners.isEmpty()) {
                this.mTimeZoneDetectorListeners.remove(listener);
                if (this.mTimeZoneDetectorListeners.isEmpty()) {
                    try {
                        try {
                            this.mITimeZoneDetectorService.removeListener(this.mTimeZoneDetectorReceiver);
                        } catch (RemoteException e) {
                            throw e.rethrowFromSystemServer();
                        }
                    } finally {
                        this.mTimeZoneDetectorReceiver = null;
                    }
                }
            }
        }
    }

    public void suggestExternalTime(ExternalTimeSuggestion timeSuggestion) {
        Log.d(TAG, "suggestExternalTime called: " + timeSuggestion);
        try {
            this.mITimeDetectorService.suggestExternalTime(timeSuggestion);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TimeState getTimeState() {
        Log.d(TAG, "getTimeState called");
        try {
            return this.mITimeDetectorService.getTimeState();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean confirmTime(UnixEpochTime unixEpochTime) {
        Log.d(TAG, "confirmTime called: " + unixEpochTime);
        try {
            return this.mITimeDetectorService.confirmTime(unixEpochTime);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setManualTime(UnixEpochTime unixEpochTime) {
        Log.d(TAG, "setTime called: " + unixEpochTime);
        try {
            ManualTimeSuggestion manualTimeSuggestion = new ManualTimeSuggestion(unixEpochTime);
            manualTimeSuggestion.addDebugInfo("TimeManager.setTime()");
            manualTimeSuggestion.addDebugInfo("UID: " + Process.myUid());
            manualTimeSuggestion.addDebugInfo("UserHandle: " + Process.myUserHandle());
            manualTimeSuggestion.addDebugInfo("Process: " + Process.myProcessName());
            return this.mITimeDetectorService.setManualTime(manualTimeSuggestion);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TimeZoneState getTimeZoneState() {
        Log.d(TAG, "getTimeZoneState called");
        try {
            return this.mITimeZoneDetectorService.getTimeZoneState();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean confirmTimeZone(String timeZoneId) {
        Log.d(TAG, "confirmTimeZone called: " + timeZoneId);
        try {
            return this.mITimeZoneDetectorService.confirmTimeZone(timeZoneId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean setManualTimeZone(String timeZoneId) {
        Log.d(TAG, "setManualTimeZone called: " + timeZoneId);
        try {
            ManualTimeZoneSuggestion manualTimeZoneSuggestion = new ManualTimeZoneSuggestion(timeZoneId);
            manualTimeZoneSuggestion.addDebugInfo("TimeManager.setManualTimeZone()");
            manualTimeZoneSuggestion.addDebugInfo("UID: " + Process.myUid());
            manualTimeZoneSuggestion.addDebugInfo("Process: " + Process.myProcessName());
            return this.mITimeZoneDetectorService.setManualTimeZone(manualTimeZoneSuggestion);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
