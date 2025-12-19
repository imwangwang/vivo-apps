package com.vivo.camera;

/* loaded from: classes5.dex */
public interface IVivoCameraAction {
    void onBinderDied();

    void onClientDied(String str);

    void onServiceStarted();

    void updateFocusedDisplay(String str, int i, int i2, String str2, int i3);
}
