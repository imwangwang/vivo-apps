package android.content.res;

import android.os.Parcel;

/* loaded from: classes.dex */
public interface IVivoConfiguration {
    public static final int COMMON_CONTROL_CONFIG_CHANGED = 33554432;
    public static final int THEME_CONFIG_CHANGED = 67108864;

    int compareTo(Object obj);

    int diff(IVivoConfiguration iVivoConfiguration);

    int getThemeId();

    long getThemeParameter();

    boolean isSupportGlobalTheme();

    void readFromParcel(Parcel parcel);

    void readFromParcelThemeParameter(Parcel parcel);

    void setThemeId(int i);

    void setThemeParameter(long j);

    void setTo(IVivoConfiguration iVivoConfiguration);

    void setToDefaults();

    String toString();

    int updateFrom(IVivoConfiguration iVivoConfiguration);

    void writeToParcel(Parcel parcel, int i);

    void writeToParcelThemeParameter(Parcel parcel, int i);
}
