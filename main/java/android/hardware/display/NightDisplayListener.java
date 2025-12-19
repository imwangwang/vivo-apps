package android.hardware.display;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.time.LocalTime;

/* loaded from: classes2.dex */
public class NightDisplayListener {
    public static final String VIVO_VICO_SLEEP_COLOR_TEMPERATURE_EFFECT = "vivo_vico_sleep_color_temperature_effect";
    private Callback mCallback;
    private final ContentObserver mContentObserver;
    private final Context mContext;
    private final Handler mHandler;
    private final ColorDisplayManager mManager;
    private final int mUserId;

    public NightDisplayListener(Context context) {
        this(context, ActivityManager.getCurrentUser(), new Handler(Looper.getMainLooper()));
    }

    public NightDisplayListener(Context context, Handler handler) {
        this(context, ActivityManager.getCurrentUser(), handler);
    }

    public NightDisplayListener(Context context, int userId, Handler handler) {
        this.mContext = context.getApplicationContext();
        this.mManager = (ColorDisplayManager) this.mContext.getSystemService(ColorDisplayManager.class);
        this.mUserId = userId;
        this.mHandler = handler;
        this.mContentObserver = new ContentObserver(this.mHandler) { // from class: android.hardware.display.NightDisplayListener.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
            @Override // android.database.ContentObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onChange(boolean r4, android.net.Uri r5) {
                /*
                    r3 = this;
                    super.onChange(r4, r5)
                    if (r5 != 0) goto L7
                    r0 = 0
                    goto Lb
                L7:
                    java.lang.String r0 = r5.getLastPathSegment()
                Lb:
                    if (r0 == 0) goto Lc2
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    if (r1 == 0) goto Lc2
                    int r1 = r0.hashCode()
                    switch(r1) {
                        case -2038150513: goto L4f;
                        case -1987705523: goto L45;
                        case -1761668069: goto L3b;
                        case -969458956: goto L31;
                        case 800115245: goto L27;
                        case 1578271348: goto L1d;
                        default: goto L1c;
                    }
                L1c:
                    goto L59
                L1d:
                    java.lang.String r1 = "night_display_custom_start_time"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 3
                    goto L5a
                L27:
                    java.lang.String r1 = "night_display_activated"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 1
                    goto L5a
                L31:
                    java.lang.String r1 = "night_display_color_temperature"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 5
                    goto L5a
                L3b:
                    java.lang.String r1 = "night_display_custom_end_time"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 4
                    goto L5a
                L45:
                    java.lang.String r1 = "vivo_vico_sleep_color_temperature_effect"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 0
                    goto L5a
                L4f:
                    java.lang.String r1 = "night_display_auto_mode"
                    boolean r1 = r0.equals(r1)
                    if (r1 == 0) goto L1c
                    r1 = 2
                    goto L5a
                L59:
                    r1 = -1
                L5a:
                    switch(r1) {
                        case 0: goto Lae;
                        case 1: goto Lae;
                        case 2: goto L9a;
                        case 3: goto L86;
                        case 4: goto L72;
                        case 5: goto L5e;
                        default: goto L5d;
                    }
                L5d:
                    goto Lc2
                L5e:
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    android.hardware.display.NightDisplayListener r2 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.ColorDisplayManager r2 = android.hardware.display.NightDisplayListener.m1712$$Nest$fgetmManager(r2)
                    int r2 = r2.getNightDisplayColorTemperature()
                    r1.onColorTemperatureChanged(r2)
                    goto Lc2
                L72:
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    android.hardware.display.NightDisplayListener r2 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.ColorDisplayManager r2 = android.hardware.display.NightDisplayListener.m1712$$Nest$fgetmManager(r2)
                    java.time.LocalTime r2 = r2.getNightDisplayCustomEndTime()
                    r1.onCustomEndTimeChanged(r2)
                    goto Lc2
                L86:
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    android.hardware.display.NightDisplayListener r2 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.ColorDisplayManager r2 = android.hardware.display.NightDisplayListener.m1712$$Nest$fgetmManager(r2)
                    java.time.LocalTime r2 = r2.getNightDisplayCustomStartTime()
                    r1.onCustomStartTimeChanged(r2)
                    goto Lc2
                L9a:
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    android.hardware.display.NightDisplayListener r2 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.ColorDisplayManager r2 = android.hardware.display.NightDisplayListener.m1712$$Nest$fgetmManager(r2)
                    int r2 = r2.getNightDisplayAutoMode()
                    r1.onAutoModeChanged(r2)
                    goto Lc2
                Lae:
                    android.hardware.display.NightDisplayListener r1 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.NightDisplayListener$Callback r1 = android.hardware.display.NightDisplayListener.m1711$$Nest$fgetmCallback(r1)
                    android.hardware.display.NightDisplayListener r2 = android.hardware.display.NightDisplayListener.this
                    android.hardware.display.ColorDisplayManager r2 = android.hardware.display.NightDisplayListener.m1712$$Nest$fgetmManager(r2)
                    boolean r2 = r2.isNightDisplayActivated()
                    r1.onActivated(r2)
                Lc2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: android.hardware.display.NightDisplayListener.AnonymousClass1.onChange(boolean, android.net.Uri):void");
            }
        };
    }

    public void setCallback(final Callback callback) {
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: android.hardware.display.NightDisplayListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setCallback$0(callback);
                }
            });
        }
        lambda$setCallback$0(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setCallbackInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$setCallback$0(Callback newCallback) {
        Callback oldCallback = this.mCallback;
        if (oldCallback != newCallback) {
            this.mCallback = newCallback;
            if (this.mCallback == null) {
                this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
                return;
            }
            if (oldCallback == null) {
                ContentResolver cr = this.mContext.getContentResolver();
                cr.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.NIGHT_DISPLAY_ACTIVATED), false, this.mContentObserver, this.mUserId);
                cr.registerContentObserver(Settings.Secure.getUriFor(VIVO_VICO_SLEEP_COLOR_TEMPERATURE_EFFECT), false, this.mContentObserver, this.mUserId);
                cr.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.NIGHT_DISPLAY_AUTO_MODE), false, this.mContentObserver, this.mUserId);
                cr.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.NIGHT_DISPLAY_CUSTOM_START_TIME), false, this.mContentObserver, this.mUserId);
                cr.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.NIGHT_DISPLAY_CUSTOM_END_TIME), false, this.mContentObserver, this.mUserId);
                cr.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.NIGHT_DISPLAY_COLOR_TEMPERATURE), false, this.mContentObserver, this.mUserId);
            }
        }
    }

    public interface Callback {
        default void onActivated(boolean activated) {
        }

        default void onAutoModeChanged(int autoMode) {
        }

        default void onCustomStartTimeChanged(LocalTime startTime) {
        }

        default void onCustomEndTimeChanged(LocalTime endTime) {
        }

        default void onColorTemperatureChanged(int colorTemperature) {
        }
    }
}
