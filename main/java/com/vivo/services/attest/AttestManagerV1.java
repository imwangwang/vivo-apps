package com.vivo.services.attest;

import android.content.Context;

/* loaded from: classes5.dex */
public abstract class AttestManagerV1 extends AttestManager {
    public abstract byte[] attestationRequest(Context context, byte[] bArr);

    public abstract String getBIOExtInfo(int i, String str);

    public abstract int getSupportBIOTypes(Context context);

    public abstract boolean startBIOManager(Context context, int i);
}
