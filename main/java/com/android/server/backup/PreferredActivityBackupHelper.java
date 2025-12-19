package com.android.server.backup;

import android.app.backup.BlobBackupHelper;

/* loaded from: classes5.dex */
public class PreferredActivityBackupHelper extends BlobBackupHelper {
    private static final boolean DEBUG = false;
    private static final int STATE_VERSION = 4;
    private static final String TAG = "PreferredBackup";
    private final int mUserId;
    private static final String KEY_PREFERRED = "preferred-activity";
    private static final String KEY_DEFAULT_APPS = "default-apps";

    @Deprecated
    private static final String KEY_INTENT_VERIFICATION = "intent-verification";
    private static final String KEY_DOMAIN_VERIFICATION = "domain-verification";
    private static final String[] KEYS = {KEY_PREFERRED, KEY_DEFAULT_APPS, KEY_INTENT_VERIFICATION, KEY_DOMAIN_VERIFICATION};

    private @interface Key {
    }

    public PreferredActivityBackupHelper(int userId) {
        super(4, KEYS);
        this.mUserId = userId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    @Override // android.app.backup.BlobBackupHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected byte[] getBackupPayload(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "PreferredBackup"
            android.content.pm.IPackageManager r1 = android.app.AppGlobals.getPackageManager()
            r2 = 0
            int r3 = r7.hashCode()     // Catch: java.lang.Exception -> L6a
            switch(r3) {
                case -696985986: goto L2e;
                case -549387132: goto L24;
                case -429170260: goto L1a;
                case 1336142555: goto Lf;
                default: goto Le;
            }     // Catch: java.lang.Exception -> L6a
        Le:
            goto L38
        Lf:
            java.lang.String r3 = "preferred-activity"
            boolean r3 = r7.equals(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 == 0) goto Le
            r3 = 0
            goto L39
        L1a:
            java.lang.String r3 = "intent-verification"
            boolean r3 = r7.equals(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 == 0) goto Le
            r3 = 2
            goto L39
        L24:
            java.lang.String r3 = "domain-verification"
            boolean r3 = r7.equals(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 == 0) goto Le
            r3 = 3
            goto L39
        L2e:
            java.lang.String r3 = "default-apps"
            boolean r3 = r7.equals(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 == 0) goto Le
            r3 = 1
            goto L39
        L38:
            r3 = -1
        L39:
            switch(r3) {
                case 0: goto L4c;
                case 1: goto L45;
                case 2: goto L44;
                case 3: goto L3d;
                default: goto L3c;
            }     // Catch: java.lang.Exception -> L6a
        L3c:
            goto L53
        L3d:
            int r3 = r6.mUserId     // Catch: java.lang.Exception -> L6a
            byte[] r0 = r1.getDomainVerificationBackup(r3)     // Catch: java.lang.Exception -> L6a
            return r0
        L44:
            return r2
        L45:
            int r3 = r6.mUserId     // Catch: java.lang.Exception -> L6a
            byte[] r0 = r1.getDefaultAppsBackup(r3)     // Catch: java.lang.Exception -> L6a
            return r0
        L4c:
            int r3 = r6.mUserId     // Catch: java.lang.Exception -> L6a
            byte[] r0 = r1.getPreferredActivityBackup(r3)     // Catch: java.lang.Exception -> L6a
            return r0
        L53:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r3.<init>()     // Catch: java.lang.Exception -> L6a
            java.lang.String r4 = "Unexpected backup key "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L6a
            java.lang.StringBuilder r3 = r3.append(r7)     // Catch: java.lang.Exception -> L6a
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L6a
            android.util.Slog.w(r0, r3)     // Catch: java.lang.Exception -> L6a
            goto L81
        L6a:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unable to store payload "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            android.util.Slog.e(r0, r4, r3)
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.server.backup.PreferredActivityBackupHelper.getBackupPayload(java.lang.String):byte[]");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000d  */
    @Override // android.app.backup.BlobBackupHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void applyRestoredPayload(java.lang.String r6, byte[] r7) {
        /*
            r5 = this;
            java.lang.String r0 = "PreferredBackup"
            android.content.pm.IPackageManager r1 = android.app.AppGlobals.getPackageManager()
            int r2 = r6.hashCode()     // Catch: java.lang.Exception -> L66
            switch(r2) {
                case -696985986: goto L2d;
                case -549387132: goto L23;
                case -429170260: goto L19;
                case 1336142555: goto Le;
                default: goto Ld;
            }     // Catch: java.lang.Exception -> L66
        Ld:
            goto L37
        Le:
            java.lang.String r2 = "preferred-activity"
            boolean r2 = r6.equals(r2)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto Ld
            r2 = 0
            goto L38
        L19:
            java.lang.String r2 = "intent-verification"
            boolean r2 = r6.equals(r2)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto Ld
            r2 = 2
            goto L38
        L23:
            java.lang.String r2 = "domain-verification"
            boolean r2 = r6.equals(r2)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto Ld
            r2 = 3
            goto L38
        L2d:
            java.lang.String r2 = "default-apps"
            boolean r2 = r6.equals(r2)     // Catch: java.lang.Exception -> L66
            if (r2 == 0) goto Ld
            r2 = 1
            goto L38
        L37:
            r2 = -1
        L38:
            switch(r2) {
                case 0: goto L49;
                case 1: goto L43;
                case 2: goto L42;
                case 3: goto L3c;
                default: goto L3b;
            }     // Catch: java.lang.Exception -> L66
        L3b:
            goto L4f
        L3c:
            int r2 = r5.mUserId     // Catch: java.lang.Exception -> L66
            r1.restoreDomainVerification(r7, r2)     // Catch: java.lang.Exception -> L66
            goto L65
        L42:
            goto L65
        L43:
            int r2 = r5.mUserId     // Catch: java.lang.Exception -> L66
            r1.restoreDefaultApps(r7, r2)     // Catch: java.lang.Exception -> L66
            goto L65
        L49:
            int r2 = r5.mUserId     // Catch: java.lang.Exception -> L66
            r1.restorePreferredActivities(r7, r2)     // Catch: java.lang.Exception -> L66
            goto L65
        L4f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L66
            r2.<init>()     // Catch: java.lang.Exception -> L66
            java.lang.String r3 = "Unexpected restore key "
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L66
            java.lang.StringBuilder r2 = r2.append(r6)     // Catch: java.lang.Exception -> L66
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L66
            android.util.Slog.w(r0, r2)     // Catch: java.lang.Exception -> L66
        L65:
            goto L7d
        L66:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unable to restore key "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.util.Slog.e(r0, r3, r2)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.server.backup.PreferredActivityBackupHelper.applyRestoredPayload(java.lang.String, byte[]):void");
    }
}
