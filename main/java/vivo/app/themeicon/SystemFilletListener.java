package vivo.app.themeicon;

import vivo.app.themeicon.ISystemFilletChangeCallback;

/* loaded from: classes5.dex */
public abstract class SystemFilletListener extends ISystemFilletChangeCallback.Stub {
    private int userId = -1;

    @Override // vivo.app.themeicon.ISystemFilletChangeCallback
    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override // vivo.app.themeicon.ISystemFilletChangeCallback
    public int getUserId() {
        return this.userId;
    }
}
