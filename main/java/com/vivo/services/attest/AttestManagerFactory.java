package com.vivo.services.attest;

import android.content.Context;
import android.os.FtBuild;

/* loaded from: classes5.dex */
public class AttestManagerFactory {
    private static final int CUR_MODEL = 100;
    private static final String TAG = "vivoAttest";

    public static AttestManager getAttestManager(Context context, int bioType) {
        if (FtBuild.isOverSeas()) {
            return null;
        }
        com.vivo.common.utils.VLog.d(TAG, "getTrustedAttestation enter");
        return new VivoAttestManager(context, bioType);
    }
}
