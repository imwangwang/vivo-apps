package android.provider;

import android.content.ContentResolver;

/* loaded from: classes3.dex */
public interface IVivoSettings {
    void fbeRingtoneCopy(ContentResolver contentResolver, String str, String str2);

    int getIntForUser(ContentResolver contentResolver, String str, String str2);

    int getIntForUser(ContentResolver contentResolver, String str, String str2, int i);

    boolean isRedirectSystemUserForSettings(String str);
}
