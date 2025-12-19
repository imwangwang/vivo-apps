package com.vivo.adapter.internal.os;

import android.content.ContentResolver;

/* loaded from: classes5.dex */
public abstract class AbsZygoteConfigAdapter {
    public abstract boolean checkPolicy(String str);

    public abstract boolean isApp32BoostEnabled();

    public abstract boolean shouldAttemptApp32Boost(int i, int i2);

    public abstract int updateZygotePolicyFlags(ContentResolver contentResolver, int i);
}
