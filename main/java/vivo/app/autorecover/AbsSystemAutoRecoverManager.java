package vivo.app.autorecover;

import android.view.IWindow;

/* loaded from: classes5.dex */
public abstract class AbsSystemAutoRecoverManager {
    public abstract boolean ignoreExceptionIfNeed(Throwable th);

    public abstract void reportBackKeyException(IWindow iWindow, int i);

    public abstract void reportDeadSystemException();

    public abstract void reportImeBackKeyException(String str, int i, String str2);

    public abstract void reportSystemException(int i, String str, int i2, int i3, Exception exc);

    public abstract void reportTransparentWindowExceptionHandled(IWindow iWindow, int i);

    public abstract void requestCheckForInputException(IWindow iWindow, boolean z);
}
