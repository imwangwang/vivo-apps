package com.android.internal.os;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes5.dex */
public interface IVivoStats {

    public static class NoteDrawInfo {
        public long mTime = 0;
        public int mDrawCnt = 0;
        public String mTag = "0";
    }

    HashMap<String, Double> getPowerProfileResId(HashMap<String, Double> map, String str, double d);

    boolean getWallpaperEnterAnimatorEnable();

    void initDrawVisible(String str, NoteDrawInfo noteDrawInfo);

    int note(int i, int i2, int i3);

    int note(int i, int i2, long j);

    void noteBatteryState(int i, int i2);

    void noteDrawVisible(NoteDrawInfo noteDrawInfo, boolean z);

    void noteScreenBrightness(int i);

    int noteWhich(int i, int i2, int i3, int i4);

    void noteWhich(int i, int i2, int i3, int i4, int i5, int i6);

    void noteWhich(int i, int i2, int i3, int i4, long j, String str);

    void noteWhich(int i, int i2, int i3, int i4, String str);

    void noteWhich(int i, int i2, int i3, int i4, String str, int i5, int i6, int i7);

    void noteWhich(int i, int i2, int i3, int i4, String str, String str2);

    void noteWhich(int i, int i2, int i3, String str);

    void noteWhich(int i, int i2, int i3, String str, String str2);

    void setWallpaperEnterAnimatorEnable(boolean z);

    void updateSurfaceByChanged(Context context, int i, int i2, long j);

    void updateSurfaceByCreated(Context context, long j, int i);

    void updateSurfaceByDestroyedOrInVisible(Context context, long j, int i);
}
