package android.app.unipnp;

import android.annotation.ContainUnisocSystemApi;
import android.app.unipnp.parcel.BaseCallBack;
import android.app.unipnp.parcel.CpuUtilisationListener;
import android.app.unipnp.parcel.UniEventData;
import android.app.unipnp.parcel.UnionAppUsageInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.List;

@ContainUnisocSystemApi
/* loaded from: classes.dex */
public class UnisocUnionManager {
    private static UnisocUnionManager sInstance;

    @ContainUnisocSystemApi
    public static UnisocUnionManager getInstance() {
        if (sInstance == null) {
            sInstance = UnionManagerComponentFactory.getInstance().makeUnionManager();
        }
        return sInstance;
    }

    public void reportEvent(UniEventData uniEventData) {
    }

    public void scheduleBoostRRForApp(boolean boost) {
    }

    public void attachPreforkApplication(int userId, IBinder app, String procName) {
    }

    public void scheduleBoostRRForAppName(boolean boost, String pkgName, int type) {
    }

    public void scheduleBoostRRForThread(int tid, String threadName, boolean boost) {
    }

    public boolean isFeatureExist(int featureid) {
        return false;
    }

    public boolean isFeatureExistByName(String featureName) {
        return false;
    }

    public boolean useUnionAnim() {
        return false;
    }

    public boolean useUnionAnim(String pkgName) {
        return false;
    }

    public Bundle getOverrideEnterAnimation(String appName, boolean enter) {
        return null;
    }

    public List<UnionAppUsageInfo> getFavoriteAppUsageList(int size, int type, int userId) {
        return null;
    }

    public long getLatestUsedTime(String packageName, int type, int userId) {
        return 0L;
    }

    public long getTotalFgDuration(String packageName, int type, int userId) {
        return 0L;
    }

    public void registerCpuUtilisationListener(CpuUtilisationListener listener) {
    }

    public void unregisterCpuUtilisationListener(CpuUtilisationListener listener) {
    }

    public int ifNeedDelayedStart(String appName) {
        return 0;
    }

    public void registerCallBack(String eventName, String key, BaseCallBack callBack) {
    }

    public void unregisterCallBack(String eventName, String key, BaseCallBack callBack) {
    }

    public boolean onCallbackNotify(String eventName, String key, int data1, int data2, String data3) {
        return false;
    }

    public boolean isBackgroundCtlStartUp() {
        return false;
    }

    public void setBackgroundCtlStartUp(boolean enable) {
    }

    public boolean isBackgroundCtlStartUpForPkg(String pkgName) {
        return false;
    }

    public void setBackgroundCtlStartUpForPkg(boolean enable, String pkgName) {
    }

    public boolean addTopPkgToStartScene(String pkgName, int level) {
        return false;
    }

    public boolean removeTopPkgToStartScene(String pkgName, int level) {
        return false;
    }

    @ContainUnisocSystemApi
    public int doActionForScene(String scene, String actionArgs) {
        return 0;
    }

    @ContainUnisocSystemApi
    public void stopAction() {
    }

    @ContainUnisocSystemApi
    public void setCpuAffinity(String value) {
    }

    @ContainUnisocSystemApi
    public void clearCpuAffinity(String value) {
    }

    @ContainUnisocSystemApi
    public void addThermalStatusListenerWithType(PowerManager.OnThermalStatusChangedListener listener, int type) {
    }

    @ContainUnisocSystemApi
    public void removeThermalStatusListener(PowerManager.OnThermalStatusChangedListener listener) {
    }

    @ContainUnisocSystemApi
    public void setDisplayParam(int refreshRate, int fps) {
    }

    @ContainUnisocSystemApi
    public void resetDisplayParam() {
    }
}
