package android.service.timezone;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import com.vivo.common.utils.VLog;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SystemApi
/* loaded from: classes3.dex */
public final class TimeZoneProviderStatus implements Parcelable {
    public static final Parcelable.Creator<TimeZoneProviderStatus> CREATOR = new Parcelable.Creator<TimeZoneProviderStatus>() { // from class: android.service.timezone.TimeZoneProviderStatus.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public TimeZoneProviderStatus createFromParcel(Parcel in) {
            int locationDetectionStatus = in.readInt();
            int connectivityStatus = in.readInt();
            int timeZoneResolutionStatus = in.readInt();
            return new TimeZoneProviderStatus(locationDetectionStatus, connectivityStatus, timeZoneResolutionStatus);
        }

        @Override // android.os.Parcelable.Creator
        public TimeZoneProviderStatus[] newArray(int size) {
            return new TimeZoneProviderStatus[size];
        }
    };
    public static final int DEPENDENCY_STATUS_BLOCKED_BY_ENVIRONMENT = 4;
    public static final int DEPENDENCY_STATUS_BLOCKED_BY_SETTINGS = 6;
    public static final int DEPENDENCY_STATUS_DEGRADED_BY_SETTINGS = 5;
    public static final int DEPENDENCY_STATUS_NOT_APPLICABLE = 1;
    public static final int DEPENDENCY_STATUS_OK = 2;
    public static final int DEPENDENCY_STATUS_TEMPORARILY_UNAVAILABLE = 3;
    public static final int DEPENDENCY_STATUS_UNKNOWN = 0;
    public static final int OPERATION_STATUS_FAILED = 3;
    public static final int OPERATION_STATUS_NOT_APPLICABLE = 1;
    public static final int OPERATION_STATUS_OK = 2;
    public static final int OPERATION_STATUS_UNKNOWN = 0;
    private final int mConnectivityDependencyStatus;
    private final int mLocationDetectionDependencyStatus;
    private final int mTimeZoneResolutionOperationStatus;

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DependencyStatus {
    }

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OperationStatus {
    }

    /* synthetic */ TimeZoneProviderStatus(int i, int i2, int i3, TimeZoneProviderStatusIA timeZoneProviderStatusIA) {
        this(i, i2, i3);
    }

    private TimeZoneProviderStatus(int locationDetectionStatus, int connectivityStatus, int timeZoneResolutionStatus) {
        this.mLocationDetectionDependencyStatus = locationDetectionStatus;
        this.mConnectivityDependencyStatus = connectivityStatus;
        this.mTimeZoneResolutionOperationStatus = timeZoneResolutionStatus;
    }

    public int getLocationDetectionDependencyStatus() {
        return this.mLocationDetectionDependencyStatus;
    }

    public int getConnectivityDependencyStatus() {
        return this.mConnectivityDependencyStatus;
    }

    public int getTimeZoneResolutionOperationStatus() {
        return this.mTimeZoneResolutionOperationStatus;
    }

    public String toString() {
        return "TimeZoneProviderStatus{mLocationDetectionDependencyStatus=" + dependencyStatusToString(this.mLocationDetectionDependencyStatus) + ", mConnectivityDependencyStatus=" + dependencyStatusToString(this.mConnectivityDependencyStatus) + ", mTimeZoneResolutionOperationStatus=" + operationStatusToString(this.mTimeZoneResolutionOperationStatus) + '}';
    }

    public static TimeZoneProviderStatus parseProviderStatus(String arg) {
        Pattern pattern = Pattern.compile("TimeZoneProviderStatus\\{mLocationDetectionDependencyStatus=([^,]+), mConnectivityDependencyStatus=([^,]+), mTimeZoneResolutionOperationStatus=([^\\}]+)\\}");
        Matcher matcher = pattern.matcher(arg);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Unable to parse provider status: " + arg);
        }
        int locationDependencyStatus = dependencyStatusFromString(matcher.group(1));
        int connectivityDependencyStatus = dependencyStatusFromString(matcher.group(2));
        int timeZoneResolutionOperationStatus = operationStatusFromString(matcher.group(3));
        return new TimeZoneProviderStatus(locationDependencyStatus, connectivityDependencyStatus, timeZoneResolutionOperationStatus);
    }

    /* renamed from: android.service.timezone.TimeZoneProviderStatus$1 */
    class AnonymousClass1 implements Parcelable.Creator<TimeZoneProviderStatus> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public TimeZoneProviderStatus createFromParcel(Parcel in) {
            int locationDetectionStatus = in.readInt();
            int connectivityStatus = in.readInt();
            int timeZoneResolutionStatus = in.readInt();
            return new TimeZoneProviderStatus(locationDetectionStatus, connectivityStatus, timeZoneResolutionStatus);
        }

        @Override // android.os.Parcelable.Creator
        public TimeZoneProviderStatus[] newArray(int size) {
            return new TimeZoneProviderStatus[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeInt(this.mLocationDetectionDependencyStatus);
        parcel.writeInt(this.mConnectivityDependencyStatus);
        parcel.writeInt(this.mTimeZoneResolutionOperationStatus);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TimeZoneProviderStatus that = (TimeZoneProviderStatus) o;
        if (this.mLocationDetectionDependencyStatus == that.mLocationDetectionDependencyStatus && this.mConnectivityDependencyStatus == that.mConnectivityDependencyStatus && this.mTimeZoneResolutionOperationStatus == that.mTimeZoneResolutionOperationStatus) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mLocationDetectionDependencyStatus), Integer.valueOf(this.mConnectivityDependencyStatus), Integer.valueOf(this.mTimeZoneResolutionOperationStatus));
    }

    public boolean couldEnableTelephonyFallback() {
        return this.mLocationDetectionDependencyStatus == 4 || this.mLocationDetectionDependencyStatus == 6 || this.mConnectivityDependencyStatus == 4 || this.mConnectivityDependencyStatus == 6;
    }

    public static final class Builder {
        private int mConnectivityDependencyStatus;
        private int mLocationDetectionDependencyStatus;
        private int mTimeZoneResolutionOperationStatus;

        public Builder() {
            this.mLocationDetectionDependencyStatus = 0;
            this.mConnectivityDependencyStatus = 0;
            this.mTimeZoneResolutionOperationStatus = 0;
        }

        public Builder(TimeZoneProviderStatus toCopy) {
            this.mLocationDetectionDependencyStatus = 0;
            this.mConnectivityDependencyStatus = 0;
            this.mTimeZoneResolutionOperationStatus = 0;
            if (toCopy != null) {
                this.mLocationDetectionDependencyStatus = toCopy.mLocationDetectionDependencyStatus;
                this.mConnectivityDependencyStatus = toCopy.mConnectivityDependencyStatus;
                this.mTimeZoneResolutionOperationStatus = toCopy.mTimeZoneResolutionOperationStatus;
                return;
            }
            VLog.w("TimeZoneProviderService", "Copy TimeZoneProviderStatus is null, Use default state.");
        }

        public Builder setLocationDetectionDependencyStatus(int locationDetectionStatus) {
            this.mLocationDetectionDependencyStatus = locationDetectionStatus;
            return this;
        }

        public Builder setConnectivityDependencyStatus(int connectivityStatus) {
            this.mConnectivityDependencyStatus = connectivityStatus;
            return this;
        }

        public Builder setTimeZoneResolutionOperationStatus(int timeZoneResolutionStatus) {
            this.mTimeZoneResolutionOperationStatus = timeZoneResolutionStatus;
            return this;
        }

        public TimeZoneProviderStatus build() {
            return new TimeZoneProviderStatus(TimeZoneProviderStatus.requireValidDependencyStatus(this.mLocationDetectionDependencyStatus), TimeZoneProviderStatus.requireValidDependencyStatus(this.mConnectivityDependencyStatus), TimeZoneProviderStatus.requireValidOperationStatus(this.mTimeZoneResolutionOperationStatus));
        }
    }

    public static int requireValidOperationStatus(int operationStatus) {
        if (operationStatus < 0 || operationStatus > 3) {
            throw new IllegalArgumentException(Integer.toString(operationStatus));
        }
        return operationStatus;
    }

    public static String operationStatusToString(int operationStatus) {
        switch (operationStatus) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "NOT_APPLICABLE";
            case 2:
                return "OK";
            case 3:
                return "FAILED";
            default:
                throw new IllegalArgumentException("Unknown status: " + operationStatus);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int operationStatusFromString(java.lang.String r5) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L5b
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            switch(r0) {
                case 2524: goto L30;
                case 433141802: goto L26;
                case 978028715: goto L1c;
                case 2066319421: goto L12;
                default: goto L11;
            }
        L11:
            goto L3a
        L12:
            java.lang.String r0 = "FAILED"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r1
            goto L3b
        L1c:
            java.lang.String r0 = "NOT_APPLICABLE"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r3
            goto L3b
        L26:
            java.lang.String r0 = "UNKNOWN"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r4
            goto L3b
        L30:
            java.lang.String r0 = "OK"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r2
            goto L3b
        L3a:
            r0 = -1
        L3b:
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L59;
                case 2: goto L58;
                case 3: goto L57;
                default: goto L3e;
            }
        L3e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L57:
            return r1
        L58:
            return r2
        L59:
            return r3
        L5a:
            return r4
        L5b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Empty status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.service.timezone.TimeZoneProviderStatus.operationStatusFromString(java.lang.String):int");
    }

    public static int requireValidDependencyStatus(int dependencyStatus) {
        if (dependencyStatus < 0 || dependencyStatus > 6) {
            throw new IllegalArgumentException(Integer.toString(dependencyStatus));
        }
        return dependencyStatus;
    }

    public static String dependencyStatusToString(int dependencyStatus) {
        switch (dependencyStatus) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "NOT_APPLICABLE";
            case 2:
                return "OK";
            case 3:
                return "TEMPORARILY_UNAVAILABLE";
            case 4:
                return "BLOCKED_BY_ENVIRONMENT";
            case 5:
                return "DEGRADED_BY_SETTINGS";
            case 6:
                return "BLOCKED_BY_SETTINGS";
            default:
                throw new IllegalArgumentException("Unknown status: " + dependencyStatus);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int dependencyStatusFromString(java.lang.String r8) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L7f
            int r0 = r8.hashCode()
            r1 = 6
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            switch(r0) {
                case -1834303208: goto L51;
                case -1113872161: goto L47;
                case -822505250: goto L3d;
                case 2524: goto L33;
                case 433141802: goto L29;
                case 978028715: goto L1f;
                case 1705468794: goto L15;
                default: goto L14;
            }
        L14:
            goto L5b
        L15:
            java.lang.String r0 = "DEGRADED_BY_SETTINGS"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r2
            goto L5c
        L1f:
            java.lang.String r0 = "NOT_APPLICABLE"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r6
            goto L5c
        L29:
            java.lang.String r0 = "UNKNOWN"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r7
            goto L5c
        L33:
            java.lang.String r0 = "OK"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r5
            goto L5c
        L3d:
            java.lang.String r0 = "BLOCKED_BY_ENVIRONMENT"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r3
            goto L5c
        L47:
            java.lang.String r0 = "TEMPORARILY_UNAVAILABLE"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r4
            goto L5c
        L51:
            java.lang.String r0 = "BLOCKED_BY_SETTINGS"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L14
            r0 = r1
            goto L5c
        L5b:
            r0 = -1
        L5c:
            switch(r0) {
                case 0: goto L7e;
                case 1: goto L7d;
                case 2: goto L7c;
                case 3: goto L7b;
                case 4: goto L7a;
                case 5: goto L79;
                case 6: goto L78;
                default: goto L5f;
            }
        L5f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L78:
            return r1
        L79:
            return r2
        L7a:
            return r3
        L7b:
            return r4
        L7c:
            return r5
        L7d:
            return r6
        L7e:
            return r7
        L7f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Empty status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.service.timezone.TimeZoneProviderStatus.dependencyStatusFromString(java.lang.String):int");
    }
}
