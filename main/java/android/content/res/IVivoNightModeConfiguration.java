package android.content.res;

import android.os.Parcel;

/* loaded from: classes.dex */
public interface IVivoNightModeConfiguration {
    public static final int NIGHTMODE_CONFIG_CHANGED = 134217728;

    int compareTo(Object obj);

    int diff(IVivoNightModeConfiguration iVivoNightModeConfiguration);

    int getNightModeLevel();

    boolean isSupportNightMode();

    void readFromParcel(Parcel parcel);

    void setNightModeLevel(int i);

    void setTo(IVivoNightModeConfiguration iVivoNightModeConfiguration);

    void setToDefaults();

    String toString();

    int updateFrom(IVivoNightModeConfiguration iVivoNightModeConfiguration);

    void writeToParcel(Parcel parcel, int i);
}
