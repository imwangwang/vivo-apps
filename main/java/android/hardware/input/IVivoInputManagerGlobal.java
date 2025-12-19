package android.hardware.input;

import android.hardware.input.InputManager;
import android.os.Handler;

/* loaded from: classes2.dex */
public interface IVivoInputManagerGlobal {
    void registerLidModeChangedListener(InputManager.OnLidModeChangedListener onLidModeChangedListener, Handler handler);

    void registerMachineCoveredListener(InputManager.OnMachineCoverListener onMachineCoverListener, Handler handler);

    void unregisterLidModeChangedListener(InputManager.OnLidModeChangedListener onLidModeChangedListener);

    void unregisterMachineCoveredListener(InputManager.OnMachineCoverListener onMachineCoverListener);

    public interface IVivoInputManagerGlobalExport {
        IVivoInputManagerGlobal getVivoInjectInstance();

        default void registerLidModeChangedListener(InputManager.OnLidModeChangedListener listener, Handler handler) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().registerLidModeChangedListener(listener, handler);
            }
        }

        default void unregisterLidModeChangedListener(InputManager.OnLidModeChangedListener listener) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().unregisterLidModeChangedListener(listener);
            }
        }

        default void registerMachineCoveredListener(InputManager.OnMachineCoverListener listener, Handler handler) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().registerMachineCoveredListener(listener, handler);
            }
        }

        default void unregisterMachineCoveredListener(InputManager.OnMachineCoverListener listener) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().unregisterMachineCoveredListener(listener);
            }
        }
    }
}
