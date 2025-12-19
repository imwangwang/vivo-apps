package vivo.app.themeicon;

import vivo.app.themeicon.ISystemColorChangeCallback;

/* loaded from: classes5.dex */
public abstract class SystemColorListener extends ISystemColorChangeCallback.Stub {
    private int userId = -1;

    @Override // vivo.app.themeicon.ISystemColorChangeCallback
    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override // vivo.app.themeicon.ISystemColorChangeCallback
    public int getUserId() {
        return this.userId;
    }
}
