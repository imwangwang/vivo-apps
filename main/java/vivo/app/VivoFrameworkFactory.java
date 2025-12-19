package vivo.app;

import android.content.Context;
import vivo.app.aivirus.AbsVivoBehaviorEngManager;
import vivo.app.artkeeper.AbsVivoArtKeeperManager;
import vivo.app.autorecover.AbsSystemAutoRecoverManager;
import vivo.app.backup.AbsVivoBackupManager;
import vivo.app.capacitykey.AbsCapacityKeyManager;
import vivo.app.common.AbsVivoCommonManager;
import vivo.app.configuration.AbsConfigurationManager;
import vivo.app.customcenter.AbsYzfswjManager;
import vivo.app.gfxdisp.AbsVivoGfxDisplayManager;
import vivo.app.hovermode.AbsVivoAppHoverModeManager;
import vivo.app.motion.AbsMotionManager;
import vivo.app.nightpearl.AbsNightPearlManager;
import vivo.app.pem.AbsVivoEventManager;
import vivo.app.phonelock.AbsVivoPhoneLockManager;
import vivo.app.physicalfling.AbsPhysicalFlingManager;
import vivo.app.proxcali.AbsVivoProxCaliManager;
import vivo.app.sarpower.AbsVivoSarPowerStateManager;
import vivo.app.security.AbsVivoPermissionManager;
import vivo.app.securitydetect.AbsDynamicLoadDetectManager;
import vivo.app.systemdefence.AbsSystemDefenceManager;
import vivo.app.themeicon.AbsThemeIconManager;
import vivo.app.touchscreen.AbsTouchScreenManager;
import vivo.app.vgc.AbsVivoVgcManager;
import vivo.app.vivofreeform.AbsVivoFreeformManager;
import vivo.app.vivolight.AbsVivoLightManager;
import vivo.app.vperf.AbsVivoPerfManager;
import vivo.common.AbsVivoWifiViewManager;

/* loaded from: classes5.dex */
public abstract class VivoFrameworkFactory {
    private static VivoFrameworkFactory factoryImpl;
    private static final Object mLock = new Object();

    public abstract AbsCapacityKeyManager getCapacityKeyManager();

    public abstract AbsConfigurationManager getConfigurationManager();

    public abstract AbsDynamicLoadDetectManager getDynamicLoadDetectManager();

    public abstract AbsMotionManager getMotionManager();

    public abstract AbsNightPearlManager getNightPearlManager();

    public abstract AbsPhysicalFlingManager getPhysicalFlingManager();

    public abstract AbsSystemAutoRecoverManager getSystemAutoRecoverManager();

    public abstract AbsSystemDefenceManager getSystemDefenceManager();

    public abstract AbsThemeIconManager getThemeIconManager();

    public abstract AbsTouchScreenManager getTouchScreenManager();

    public abstract AbsVivoAppHoverModeManager getVivoAppHoverModeManager();

    public abstract AbsVivoArtKeeperManager getVivoArtKeeperManager();

    public abstract AbsVivoBackupManager getVivoBackupManager();

    public abstract AbsVivoBehaviorEngManager getVivoBehaviorEngManager();

    public abstract AbsVivoCommonManager getVivoCommonManager();

    public abstract AbsVivoEventManager getVivoEventManager(Context context);

    public abstract AbsVivoFreeformManager getVivoFreeformManager();

    public abstract AbsVivoGfxDisplayManager getVivoGfxDisplayManager();

    public abstract AbsVivoLightManager getVivoLightManager();

    public abstract AbsVivoPerfManager getVivoPerfManager(Context context);

    public abstract AbsVivoPermissionManager getVivoPermissionManager();

    public abstract AbsVivoPhoneLockManager getVivoPhoneLockManager();

    public abstract AbsVivoProxCaliManager getVivoProxCaliManager();

    public abstract AbsVivoSarPowerStateManager getVivoSarPowerStateManager();

    public abstract AbsVivoVgcManager getVivoVgcManager();

    public abstract AbsVivoWifiViewManager getVivoWifiViewManager();

    public abstract AbsYzfswjManager getYzfswjManager();

    public static VivoFrameworkFactory getFrameworkFactoryImpl() {
        if (factoryImpl != null) {
            return factoryImpl;
        }
        synchronized (mLock) {
            try {
                try {
                    factoryImpl = (VivoFrameworkFactory) Class.forName("com.vivo.framework.FrameworkFactoryImpl").newInstance();
                    if (factoryImpl == null) {
                        return null;
                    }
                    return factoryImpl;
                } catch (Exception e) {
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
