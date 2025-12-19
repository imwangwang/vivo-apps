package com.android.internal.policy;

import android.view.ViewDebug;
import android.view.WindowManager;

/* loaded from: classes5.dex */
public class KeyInterceptionInfo {
    public final int hashCode;
    public final int layoutParamsPrivateFlags;
    public final int layoutParamsType;
    public final String mLayoutTitle;
    public final String mOwningPackage;
    public final boolean receiveGamepadKey;
    public final int vivoFlags;
    public final int windowOwnerUid;
    public final String windowTitle;

    public KeyInterceptionInfo(int type, int flags, String title, int uid, String owningPackage, String layoutTitle, boolean receiveGamepadKey, int vivoFlags, int hashCode) {
        this.layoutParamsType = type;
        this.layoutParamsPrivateFlags = flags;
        this.windowTitle = title;
        this.windowOwnerUid = uid;
        this.mOwningPackage = owningPackage;
        this.mLayoutTitle = layoutTitle;
        this.receiveGamepadKey = receiveGamepadKey;
        this.vivoFlags = vivoFlags;
        this.hashCode = hashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Window{" + this.windowTitle + "}");
        sb.append(" owningPackage=").append(this.mOwningPackage);
        sb.append(" attrs{");
        sb.append("ty=");
        sb.append(ViewDebug.intToString(WindowManager.LayoutParams.class, "type", this.layoutParamsType));
        if (this.layoutParamsPrivateFlags != 0) {
            sb.append(" pfl=").append(ViewDebug.flagsToString(WindowManager.LayoutParams.class, "privateFlags", this.layoutParamsPrivateFlags));
        }
        sb.append(" receiveGamepadKey=").append(this.receiveGamepadKey);
        sb.append("}");
        return sb.toString();
    }
}
