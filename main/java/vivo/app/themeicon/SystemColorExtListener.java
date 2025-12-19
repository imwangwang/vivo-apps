package vivo.app.themeicon;

import vivo.app.themeicon.ISystemColorChangeExtCallback;

/* loaded from: classes5.dex */
public abstract class SystemColorExtListener extends ISystemColorChangeExtCallback.Stub {
    private int userId = -1;

    @Override // vivo.app.themeicon.ISystemColorChangeExtCallback
    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override // vivo.app.themeicon.ISystemColorChangeExtCallback
    public int getUserId() {
        return this.userId;
    }
}
