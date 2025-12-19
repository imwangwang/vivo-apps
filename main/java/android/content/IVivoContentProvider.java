package android.content;

import android.net.Uri;

/* loaded from: classes.dex */
public interface IVivoContentProvider {
    boolean checkSupClipboardUri(Context context, int i, String str);

    int checkVivoCanWriteSms(Context context, int i, String str);

    void checkVivoPermission(String str);

    int checkVivoReadPermission(int i, Uri uri, String str);

    int checkVivoWritePermission(String str, int i, Uri uri, String str2, int i2);
}
