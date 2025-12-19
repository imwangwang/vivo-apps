package vivo.app.themeicon;

import vivo.app.themeicon.IIconColorChangeCallback;

/* loaded from: classes5.dex */
public abstract class IconColorListener extends IIconColorChangeCallback.Stub {
    private int userId = -1;

    @Override // vivo.app.themeicon.IIconColorChangeCallback
    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override // vivo.app.themeicon.IIconColorChangeCallback
    public int getUserId() {
        return this.userId;
    }
}
