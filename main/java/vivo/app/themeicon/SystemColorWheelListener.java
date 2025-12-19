package vivo.app.themeicon;

import vivo.app.themeicon.ISystemColorWheelChangeCallback;

/* loaded from: classes5.dex */
public abstract class SystemColorWheelListener extends ISystemColorWheelChangeCallback.Stub {
    private int userId = -1;

    @Override // vivo.app.themeicon.ISystemColorWheelChangeCallback
    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override // vivo.app.themeicon.ISystemColorWheelChangeCallback
    public int getUserId() {
        return this.userId;
    }
}
