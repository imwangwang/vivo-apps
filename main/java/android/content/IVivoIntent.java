package android.content;

/* loaded from: classes.dex */
public interface IVivoIntent {
    String getIntentFrom();

    boolean getIsForceStart();

    boolean getIsVivoWidget();

    int getLaunchScene();

    int getTargetUserId();

    boolean isVivoOrdered();

    void setForceStart(boolean z);

    void setIntentFrom(String str);

    void setIsVivoWidget(boolean z);

    void setLaunchScene(int i);

    void setTargetUserId(int i);

    void setVivoOrdered(boolean z);
}
