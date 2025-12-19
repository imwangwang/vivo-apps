package android.app.admin;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class PolicyUpdateReceiver extends BroadcastReceiver {
    public static final String ACTION_DEVICE_POLICY_CHANGED = "android.app.admin.action.DEVICE_POLICY_CHANGED";
    public static final String ACTION_DEVICE_POLICY_SET_RESULT = "android.app.admin.action.DEVICE_POLICY_SET_RESULT";
    public static final String EXTRA_ACCOUNT_TYPE = "android.app.admin.extra.ACCOUNT_TYPE";
    public static final String EXTRA_INTENT_FILTER = "android.app.admin.extra.INTENT_FILTER";
    public static final String EXTRA_PACKAGE_NAME = "android.app.admin.extra.PACKAGE_NAME";
    public static final String EXTRA_PERMISSION_NAME = "android.app.admin.extra.PERMISSION_NAME";
    public static final String EXTRA_POLICY_BUNDLE_KEY = "android.app.admin.extra.POLICY_BUNDLE_KEY";
    public static final String EXTRA_POLICY_KEY = "android.app.admin.extra.POLICY_KEY";
    public static final String EXTRA_POLICY_TARGET_USER_ID = "android.app.admin.extra.POLICY_TARGET_USER_ID";
    public static final String EXTRA_POLICY_UPDATE_RESULT_KEY = "android.app.admin.extra.POLICY_UPDATE_RESULT_KEY";
    private static String TAG = "PolicyUpdateReceiver";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceive(android.content.Context r9, android.content.Intent r10) {
        /*
            r8 = this;
            java.lang.String r0 = r10.getAction()
            java.util.Objects.requireNonNull(r0)
            java.lang.String r0 = r10.getAction()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1756222069: goto L1d;
                case -1497094813: goto L13;
                default: goto L12;
            }
        L12:
            goto L27
        L13:
            java.lang.String r1 = "android.app.admin.action.DEVICE_POLICY_CHANGED"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L12
            r0 = 1
            goto L28
        L1d:
            java.lang.String r1 = "android.app.admin.action.DEVICE_POLICY_SET_RESULT"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L12
            r0 = 0
            goto L28
        L27:
            r0 = -1
        L28:
            switch(r0) {
                case 0: goto L65;
                case 1: goto L48;
                default: goto L2b;
            }
        L2b:
            java.lang.String r0 = android.app.admin.PolicyUpdateReceiver.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown action received: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r10.getAction()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
            goto L82
        L48:
            java.lang.String r0 = android.app.admin.PolicyUpdateReceiver.TAG
            java.lang.String r1 = "Received ACTION_DEVICE_POLICY_CHANGED"
            android.util.Log.i(r0, r1)
            java.lang.String r4 = getPolicyKey(r10)
            android.os.Bundle r5 = getPolicyExtraBundle(r10)
            android.app.admin.TargetUser r6 = getTargetUser(r10)
            android.app.admin.PolicyUpdateResult r7 = getPolicyChangedReason(r10)
            r2 = r8
            r3 = r9
            r2.onPolicyChanged(r3, r4, r5, r6, r7)
            goto L82
        L65:
            java.lang.String r0 = android.app.admin.PolicyUpdateReceiver.TAG
            java.lang.String r1 = "Received ACTION_DEVICE_POLICY_SET_RESULT"
            android.util.Log.i(r0, r1)
            java.lang.String r4 = getPolicyKey(r10)
            android.os.Bundle r5 = getPolicyExtraBundle(r10)
            android.app.admin.TargetUser r6 = getTargetUser(r10)
            android.app.admin.PolicyUpdateResult r7 = getPolicyChangedReason(r10)
            r2 = r8
            r3 = r9
            r2.onPolicySetResult(r3, r4, r5, r6, r7)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.admin.PolicyUpdateReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }

    static String getPolicyKey(Intent intent) {
        if (!intent.hasExtra(EXTRA_POLICY_KEY)) {
            throw new IllegalArgumentException("PolicyKey has to be provided.");
        }
        return intent.getStringExtra(EXTRA_POLICY_KEY);
    }

    static Bundle getPolicyExtraBundle(Intent intent) {
        Bundle bundle = intent.getBundleExtra(EXTRA_POLICY_BUNDLE_KEY);
        return bundle == null ? new Bundle() : bundle;
    }

    static PolicyUpdateResult getPolicyChangedReason(Intent intent) {
        if (intent.hasExtra(EXTRA_POLICY_UPDATE_RESULT_KEY)) {
            int reasonCode = intent.getIntExtra(EXTRA_POLICY_UPDATE_RESULT_KEY, -1);
            return new PolicyUpdateResult(reasonCode);
        }
        throw new IllegalArgumentException("PolicyUpdateResult has to be provided.");
    }

    static TargetUser getTargetUser(Intent intent) {
        if (intent.hasExtra(EXTRA_POLICY_TARGET_USER_ID)) {
            int targetUserId = intent.getIntExtra(EXTRA_POLICY_TARGET_USER_ID, -1);
            return new TargetUser(targetUserId);
        }
        throw new IllegalArgumentException("TargetUser has to be provided.");
    }

    public void onPolicySetResult(Context context, String policyIdentifier, Bundle additionalPolicyParams, TargetUser targetUser, PolicyUpdateResult policyUpdateResult) {
    }

    public void onPolicyChanged(Context context, String policyIdentifier, Bundle additionalPolicyParams, TargetUser targetUser, PolicyUpdateResult policyUpdateResult) {
    }
}
