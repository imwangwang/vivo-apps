package vivo.app.vivolight;

import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsVivoLightManager {
    public abstract String getAnimationInfo(int i);

    public abstract int getBreathingLightOpenMode();

    public abstract List<Long> getContactGroups();

    public abstract int getCurrentMediaLightStyle();

    public abstract String getDefaultLightConfigForAnimation(int i, int i2, int i3);

    public abstract int[] getEffectiveEndTime();

    public abstract int[] getEffectiveStartTime();

    public abstract int getLightCase();

    public abstract int getLightType();

    public abstract List<String> getMediaAppList();

    public abstract int getMediaAppListFlag();

    public abstract List<String> getMediaSupportList();

    public abstract List<String> getNotificationAppList();

    public abstract int getNotificationAppListFlag();

    public abstract int getSceneEffectSubType(int i, int i2);

    public abstract int getSceneEffectType(int i);

    public abstract int getSceneSelectColor(int i, int i2, int i3);

    public abstract List<Integer> getSceneSupportColors(int i, int i2, int i3);

    public abstract String getSpecialAnimationInfo(int i, int i2, int i3, int i4);

    public abstract boolean hasLight();

    public abstract void setBreathingLightOpenMode(int i);

    public abstract void setContactGroups(List<Long> list);

    public abstract void setEffectSubType(int i, int i2, int i3);

    public abstract void setEffectType(int i, int i2);

    public abstract void setEffectiveEndTime(int i, int i2);

    public abstract void setEffectiveStartTime(int i, int i2);

    public abstract void setMediaAppList(int i, List<String> list);

    public abstract void setMediaLightStyle(int i);

    public abstract void setNotificationAppList(int i, List<String> list);

    public abstract void setSceneCollectColor(int i, int i2, int i3, int i4);

    public abstract int startLight(int i, String str);

    public abstract int startLight(String str, String str2);

    public abstract int startLight(VivoLightRecord vivoLightRecord);

    public abstract int startLightByDuration(int i, String str, int i2);

    public abstract int startLightByTimes(int i, String str, int i2);

    public abstract int startLightByTimes(int i, String str, int i2, boolean z);

    public abstract int startLightConstant(String str, int i, int i2);

    public abstract int startLightForIncoming(String str, int i, String str2, int i2, boolean z);

    public abstract void stopLightAll();

    public abstract void stopLightById(int i);

    public abstract void stopLightByLightType(int i, String str);

    public abstract boolean updateBrightnessById(int i, int i2);
}
