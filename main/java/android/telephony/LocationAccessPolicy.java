package android.telephony;

import android.Manifest;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.location.LocationManager;
import android.os.Binder;
import android.os.UserHandle;
import android.util.Log;
import android.widget.Toast;
import com.android.internal.R;
import com.android.internal.telephony.util.TelephonyUtils;

/* loaded from: classes3.dex */
public final class LocationAccessPolicy {
    private static final String BLACK_LIST_SETTINGS_KEY = "location_black_list";
    private static final boolean DBG = false;
    public static final int MAX_SDK_FOR_ANY_ENFORCEMENT = 10000;
    private static final String TAG = "LocationAccessPolicy";
    private static final String WHITE_LIST_SETTINGS_KEY = "location_white_list";

    public enum LocationPermissionResult {
        ALLOWED,
        DENIED_SOFT,
        DENIED_HARD
    }

    public static class LocationPermissionQuery {
        public final String callingFeatureId;
        public final String callingPackage;
        public final int callingPid;
        public final int callingUid;
        public final boolean logAsInfo;
        public final String method;
        public final int minSdkVersionForCoarse;
        public final int minSdkVersionForFine;

        private LocationPermissionQuery(String callingPackage, String callingFeatureId, int callingUid, int callingPid, int minSdkVersionForCoarse, int minSdkVersionForFine, boolean logAsInfo, String method) {
            this.callingPackage = callingPackage;
            this.callingFeatureId = callingFeatureId;
            this.callingUid = callingUid;
            this.callingPid = callingPid;
            this.minSdkVersionForCoarse = minSdkVersionForCoarse;
            this.minSdkVersionForFine = minSdkVersionForFine;
            this.logAsInfo = logAsInfo;
            this.method = method;
        }

        public static class Builder {
            private String mCallingFeatureId;
            private String mCallingPackage;
            private int mCallingPid;
            private int mCallingUid;
            private String mMethod;
            private int mMinSdkVersionForCoarse = -1;
            private int mMinSdkVersionForFine = -1;
            private int mMinSdkVersionForEnforcement = -1;
            private boolean mLogAsInfo = false;

            public Builder setCallingPackage(String callingPackage) {
                this.mCallingPackage = callingPackage;
                return this;
            }

            public Builder setCallingFeatureId(String callingFeatureId) {
                this.mCallingFeatureId = callingFeatureId;
                return this;
            }

            public Builder setCallingUid(int callingUid) {
                this.mCallingUid = callingUid;
                return this;
            }

            public Builder setCallingPid(int callingPid) {
                this.mCallingPid = callingPid;
                return this;
            }

            public Builder setMinSdkVersionForCoarse(int minSdkVersionForCoarse) {
                this.mMinSdkVersionForCoarse = minSdkVersionForCoarse;
                return this;
            }

            public Builder setMinSdkVersionForFine(int minSdkVersionForFine) {
                this.mMinSdkVersionForFine = minSdkVersionForFine;
                return this;
            }

            public Builder setMinSdkVersionForEnforcement(int minSdkVersionForEnforcement) {
                this.mMinSdkVersionForEnforcement = minSdkVersionForEnforcement;
                return this;
            }

            public Builder setMethod(String method) {
                this.mMethod = method;
                return this;
            }

            public Builder setLogAsInfo(boolean logAsInfo) {
                this.mLogAsInfo = logAsInfo;
                return this;
            }

            public LocationPermissionQuery build() {
                if (this.mMinSdkVersionForCoarse < 0 || this.mMinSdkVersionForFine < 0) {
                    throw new IllegalArgumentException("Must specify min sdk versions for enforcement for both coarse and fine permissions");
                }
                if (this.mMinSdkVersionForFine > 1 && this.mMinSdkVersionForCoarse > 1 && this.mMinSdkVersionForEnforcement != Math.min(this.mMinSdkVersionForCoarse, this.mMinSdkVersionForFine)) {
                    throw new IllegalArgumentException("setMinSdkVersionForEnforcement must be called.");
                }
                if (this.mMinSdkVersionForFine < this.mMinSdkVersionForCoarse) {
                    throw new IllegalArgumentException("Since fine location permission includes access to coarse location, the min sdk level for enforcement of the fine location permission must not be less than the min sdk level for enforcement of the coarse location permission.");
                }
                return new LocationPermissionQuery(this.mCallingPackage, this.mCallingFeatureId, this.mCallingUid, this.mCallingPid, this.mMinSdkVersionForCoarse, this.mMinSdkVersionForFine, this.mLogAsInfo, this.mMethod);
            }
        }
    }

    private static void logError(Context context, LocationPermissionQuery query, String errorMsg) {
        if (query.logAsInfo) {
            Log.i(TAG, errorMsg);
            return;
        }
        Log.e(TAG, errorMsg);
        try {
            if (TelephonyUtils.IS_DEBUGGABLE) {
                Toast.makeText(context, errorMsg, 0).show();
            }
        } catch (Throwable th) {
        }
    }

    private static LocationPermissionResult appOpsModeToPermissionResult(int appOpsMode) {
        switch (appOpsMode) {
            case 0:
                return LocationPermissionResult.ALLOWED;
            case 1:
            default:
                return LocationPermissionResult.DENIED_SOFT;
            case 2:
                return LocationPermissionResult.DENIED_HARD;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getAppOpsString(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case -1888586689: goto L12;
                case -63024214: goto L8;
                default: goto L7;
            }
        L7:
            goto L1c
        L8:
            java.lang.String r0 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 1
            goto L1d
        L12:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 0
            goto L1d
        L1c:
            r0 = -1
        L1d:
            switch(r0) {
                case 0: goto L25;
                case 1: goto L22;
                default: goto L20;
            }
        L20:
            r0 = 0
            return r0
        L22:
            java.lang.String r0 = "android:coarse_location"
            return r0
        L25:
            java.lang.String r0 = "android:fine_location"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.telephony.LocationAccessPolicy.getAppOpsString(java.lang.String):java.lang.String");
    }

    private static LocationPermissionResult checkAppLocationPermissionHelper(Context context, LocationPermissionQuery query, String permissionToCheck) {
        String locationTypeForLog = Manifest.permission.ACCESS_FINE_LOCATION.equals(permissionToCheck) ? "fine" : "coarse";
        boolean hasManifestPermission = checkManifestPermission(context, query.callingPid, query.callingUid, permissionToCheck);
        if (hasManifestPermission) {
            int appOpMode = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteOpNoThrow(getAppOpsString(permissionToCheck), query.callingUid, query.callingPackage, query.callingFeatureId, (String) null);
            if (appOpMode == 0) {
                return LocationPermissionResult.ALLOWED;
            }
            Log.i(TAG, query.callingPackage + " is aware of " + locationTypeForLog + " but the app-ops permission is specifically denied.");
            return appOpsModeToPermissionResult(appOpMode);
        }
        int minSdkVersion = Manifest.permission.ACCESS_FINE_LOCATION.equals(permissionToCheck) ? query.minSdkVersionForFine : query.minSdkVersionForCoarse;
        if (minSdkVersion > 10000) {
            String errorMsg = "Allowing " + query.callingPackage + " " + locationTypeForLog + " because we're not enforcing API " + minSdkVersion + " yet. Please fix this app because it will break in the future. Called from " + query.method;
            logError(context, query, errorMsg);
            return null;
        }
        String errorMsg2 = query.callingPackage;
        if (!isAppAtLeastSdkVersion(context, errorMsg2, minSdkVersion)) {
            String errorMsg3 = "Allowing " + query.callingPackage + " " + locationTypeForLog + " because it doesn't target API " + minSdkVersion + " yet. Please fix this app. Called from " + query.method;
            logError(context, query, errorMsg3);
            return null;
        }
        return LocationPermissionResult.DENIED_HARD;
    }

    public static LocationPermissionResult checkLocationPermission(Context context, LocationPermissionQuery query) {
        LocationPermissionResult resultForCoarse;
        LocationPermissionResult resultForFine;
        if (query.callingUid == 1001 || query.callingUid == 1000 || query.callingUid == 1073 || query.callingUid == 0) {
            return LocationPermissionResult.ALLOWED;
        }
        int checkList = checkWhiteAndBlackList(context, query);
        if (checkList == 0) {
            return LocationPermissionResult.DENIED_HARD;
        }
        if (checkList == 1) {
            return LocationPermissionResult.ALLOWED;
        }
        if (!checkSystemLocationAccess(context, query.callingUid, query.callingPid, query.callingPackage)) {
            return LocationPermissionResult.DENIED_SOFT;
        }
        if (query.minSdkVersionForFine < Integer.MAX_VALUE && (resultForFine = checkAppLocationPermissionHelper(context, query, Manifest.permission.ACCESS_FINE_LOCATION)) != null) {
            return resultForFine;
        }
        if (query.minSdkVersionForCoarse < Integer.MAX_VALUE && (resultForCoarse = checkAppLocationPermissionHelper(context, query, Manifest.permission.ACCESS_COARSE_LOCATION)) != null) {
            return resultForCoarse;
        }
        return LocationPermissionResult.ALLOWED;
    }

    private static boolean checkManifestPermission(Context context, int pid, int uid, String permissionToCheck) {
        return context.checkPermission(permissionToCheck, pid, uid) == 0;
    }

    private static boolean checkSystemLocationAccess(Context context, int uid, int pid, String callingPackage) {
        if (isLocationModeEnabled(context, UserHandle.getUserHandleForUid(uid).getIdentifier()) || isLocationBypassAllowed(context, callingPackage)) {
            return isCurrentProfile(context, uid) || checkInteractAcrossUsersFull(context, pid, uid);
        }
        return false;
    }

    public static boolean isLocationModeEnabled(Context context, int userId) {
        LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
        if (locationManager == null) {
            Log.w(TAG, "Couldn't get location manager, denying location access");
            return false;
        }
        return locationManager.isLocationEnabledForUser(UserHandle.of(userId));
    }

    private static boolean isLocationBypassAllowed(Context context, String callingPackage) {
        for (String bypassPackage : getLocationBypassPackages(context)) {
            if (callingPackage.equals(bypassPackage)) {
                return true;
            }
        }
        return false;
    }

    public static String[] getLocationBypassPackages(Context context) {
        return context.getResources().getStringArray(R.array.config_serviceStateLocationAllowedPackages);
    }

    private static boolean checkInteractAcrossUsersFull(Context context, int pid, int uid) {
        return checkManifestPermission(context, pid, uid, Manifest.permission.INTERACT_ACROSS_USERS_FULL);
    }

    private static boolean isCurrentProfile(Context context, int uid) {
        long token = Binder.clearCallingIdentity();
        try {
            if (UserHandle.getUserHandleForUid(uid).getIdentifier() == ActivityManager.getCurrentUser()) {
                Binder.restoreCallingIdentity(token);
                return true;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            if (activityManager != null) {
                return activityManager.isProfileForeground(UserHandle.getUserHandleForUid(ActivityManager.getCurrentUser()));
            }
            Binder.restoreCallingIdentity(token);
            return false;
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    private static boolean isAppAtLeastSdkVersion(Context context, String pkgName, int sdkVersion) {
        if (context.getPackageManager().getApplicationInfo(pkgName, 0).targetSdkVersion < sdkVersion) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        android.util.Log.d(android.telephony.LocationAccessPolicy.TAG, "isBlackList: " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int checkWhiteAndBlackList(android.content.Context r13, android.telephony.LocationAccessPolicy.LocationPermissionQuery r14) {
        /*
            java.lang.String r0 = "LocationAccessPolicy"
            r1 = 0
            r2 = 0
            java.lang.String r3 = r14.callingPackage
            int r4 = r14.callingUid
            r5 = 0
            android.content.ContentResolver r6 = r13.getContentResolver()     // Catch: java.lang.Exception -> L92
            java.lang.String r7 = "location_white_list"
            java.lang.String r6 = android.provider.Settings.System.getString(r6, r7)     // Catch: java.lang.Exception -> L92
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L92
            java.lang.String r8 = ","
            if (r7 != 0) goto L4e
            boolean r7 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L92
            if (r7 != 0) goto L4e
            java.lang.String[] r7 = r6.split(r8)     // Catch: java.lang.Exception -> L92
            int r9 = r7.length     // Catch: java.lang.Exception -> L92
            r10 = r5
        L28:
            if (r10 >= r9) goto L4e
            r11 = r7[r10]     // Catch: java.lang.Exception -> L92
            boolean r12 = android.text.TextUtils.equals(r11, r3)     // Catch: java.lang.Exception -> L92
            if (r12 == 0) goto L4b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L92
            r9.<init>()     // Catch: java.lang.Exception -> L92
            java.lang.String r10 = "isWhiteList: "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Exception -> L92
            java.lang.StringBuilder r9 = r9.append(r3)     // Catch: java.lang.Exception -> L92
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L92
            android.util.Log.d(r0, r9)     // Catch: java.lang.Exception -> L92
            r1 = 1
            goto L4e
        L4b:
            int r10 = r10 + 1
            goto L28
        L4e:
            android.content.ContentResolver r7 = r13.getContentResolver()     // Catch: java.lang.Exception -> L92
            java.lang.String r9 = "location_black_list"
            java.lang.String r7 = android.provider.Settings.System.getString(r7, r9)     // Catch: java.lang.Exception -> L92
            boolean r9 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L92
            if (r9 != 0) goto L91
            boolean r9 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L92
            if (r9 != 0) goto L91
            java.lang.String[] r8 = r7.split(r8)     // Catch: java.lang.Exception -> L92
            int r9 = r8.length     // Catch: java.lang.Exception -> L92
            r10 = r5
        L6b:
            if (r10 >= r9) goto L91
            r11 = r8[r10]     // Catch: java.lang.Exception -> L92
            boolean r12 = android.text.TextUtils.equals(r11, r3)     // Catch: java.lang.Exception -> L92
            if (r12 == 0) goto L8e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L92
            r9.<init>()     // Catch: java.lang.Exception -> L92
            java.lang.String r10 = "isBlackList: "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Exception -> L92
            java.lang.StringBuilder r9 = r9.append(r3)     // Catch: java.lang.Exception -> L92
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L92
            android.util.Log.d(r0, r9)     // Catch: java.lang.Exception -> L92
            r2 = 1
            goto L91
        L8e:
            int r10 = r10 + 1
            goto L6b
        L91:
            goto La9
        L92:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "canAccessCellLocation e = "
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r6)
            java.lang.String r7 = r7.toString()
            android.util.Log.e(r0, r7)
        La9:
            int r6 = android.os.UserHandle.getUserId(r4)
            boolean r6 = isLocationModeEnabled(r13, r6)
            java.lang.String r7 = ", pkgName = "
            if (r6 != 0) goto Ld6
            if (r2 == 0) goto Ld6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "canAccessCellLocation in balckList. uid = "
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r3)
            java.lang.String r6 = r6.toString()
            android.util.Log.e(r0, r6)
            return r5
        Ld6:
            if (r1 == 0) goto Lf8
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "canAccessCellLocation in whitList. uid = "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            r0 = 1
            return r0
        Lf8:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.telephony.LocationAccessPolicy.checkWhiteAndBlackList(android.content.Context, android.telephony.LocationAccessPolicy$LocationPermissionQuery):int");
    }
}
