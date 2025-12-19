package vivo.app.clipboard;

import android.content.ClipData;

/* loaded from: classes5.dex */
public interface OnRemotePrimaryClipLoadedListener {
    void onClipDataLoadFailed(int i, String str);

    void onClipDataLoadSuccess(ClipData clipData);

    void onUpdataProgress(int i);

    void showProgressDialog(String str, String str2);
}
