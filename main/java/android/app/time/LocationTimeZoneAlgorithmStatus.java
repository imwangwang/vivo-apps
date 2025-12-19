package android.app.time;

import android.os.Parcel;
import android.os.Parcelable;
import android.service.timezone.TimeZoneProviderStatus;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class LocationTimeZoneAlgorithmStatus implements Parcelable {
    public static final int PROVIDER_STATUS_IS_CERTAIN = 3;
    public static final int PROVIDER_STATUS_IS_UNCERTAIN = 4;
    public static final int PROVIDER_STATUS_NOT_PRESENT = 1;
    public static final int PROVIDER_STATUS_NOT_READY = 2;
    private final TimeZoneProviderStatus mPrimaryProviderReportedStatus;
    private final int mPrimaryProviderStatus;
    private final TimeZoneProviderStatus mSecondaryProviderReportedStatus;
    private final int mSecondaryProviderStatus;
    private final int mStatus;
    public static final LocationTimeZoneAlgorithmStatus NOT_SUPPORTED = new LocationTimeZoneAlgorithmStatus(1, 1, null, 1, null);
    public static final LocationTimeZoneAlgorithmStatus RUNNING_NOT_REPORTED = new LocationTimeZoneAlgorithmStatus(2, 2, null, 2, null);
    public static final LocationTimeZoneAlgorithmStatus NOT_RUNNING = new LocationTimeZoneAlgorithmStatus(2, 2, null, 2, null);
    public static final Parcelable.Creator<LocationTimeZoneAlgorithmStatus> CREATOR = new Parcelable.Creator<LocationTimeZoneAlgorithmStatus>() { // from class: android.app.time.LocationTimeZoneAlgorithmStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocationTimeZoneAlgorithmStatus createFromParcel(Parcel in) {
            int algorithmStatus = in.readInt();
            int primaryProviderStatus = in.readInt();
            TimeZoneProviderStatus primaryProviderReportedStatus = (TimeZoneProviderStatus) in.readParcelable(getClass().getClassLoader(), TimeZoneProviderStatus.class);
            int secondaryProviderStatus = in.readInt();
            TimeZoneProviderStatus secondaryProviderReportedStatus = (TimeZoneProviderStatus) in.readParcelable(getClass().getClassLoader(), TimeZoneProviderStatus.class);
            return new LocationTimeZoneAlgorithmStatus(algorithmStatus, primaryProviderStatus, primaryProviderReportedStatus, secondaryProviderStatus, secondaryProviderReportedStatus);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocationTimeZoneAlgorithmStatus[] newArray(int size) {
            return new LocationTimeZoneAlgorithmStatus[size];
        }
    };

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProviderStatus {
    }

    public LocationTimeZoneAlgorithmStatus(int status, int primaryProviderStatus, TimeZoneProviderStatus primaryProviderReportedStatus, int secondaryProviderStatus, TimeZoneProviderStatus secondaryProviderReportedStatus) {
        this.mStatus = DetectorStatusTypes.requireValidDetectionAlgorithmStatus(status);
        this.mPrimaryProviderStatus = requireValidProviderStatus(primaryProviderStatus);
        this.mPrimaryProviderReportedStatus = primaryProviderReportedStatus;
        this.mSecondaryProviderStatus = requireValidProviderStatus(secondaryProviderStatus);
        this.mSecondaryProviderReportedStatus = secondaryProviderReportedStatus;
        boolean primaryProviderHasReported = hasProviderReported(primaryProviderStatus);
        boolean primaryProviderReportedStatusPresent = primaryProviderReportedStatus != null;
        if (!primaryProviderHasReported && primaryProviderReportedStatusPresent) {
            throw new IllegalArgumentException("primaryProviderReportedStatus=" + primaryProviderReportedStatus + ", primaryProviderStatus=" + providerStatusToString(primaryProviderStatus));
        }
        boolean secondaryProviderHasReported = hasProviderReported(secondaryProviderStatus);
        boolean secondaryProviderReportedStatusPresent = secondaryProviderReportedStatus != null;
        if (!secondaryProviderHasReported && secondaryProviderReportedStatusPresent) {
            throw new IllegalArgumentException("secondaryProviderReportedStatus=" + secondaryProviderReportedStatus + ", secondaryProviderStatus=" + providerStatusToString(secondaryProviderStatus));
        }
        if (status != 3) {
            if (primaryProviderHasReported || secondaryProviderHasReported) {
                throw new IllegalArgumentException("algorithmStatus=" + DetectorStatusTypes.detectionAlgorithmStatusToString(status) + ", primaryProviderReportedStatus=" + primaryProviderReportedStatus + ", secondaryProviderReportedStatus=" + secondaryProviderReportedStatus);
            }
        }
    }

    public int getStatus() {
        return this.mStatus;
    }

    public int getPrimaryProviderStatus() {
        return this.mPrimaryProviderStatus;
    }

    public TimeZoneProviderStatus getPrimaryProviderReportedStatus() {
        return this.mPrimaryProviderReportedStatus;
    }

    public int getSecondaryProviderStatus() {
        return this.mSecondaryProviderStatus;
    }

    public TimeZoneProviderStatus getSecondaryProviderReportedStatus() {
        return this.mSecondaryProviderReportedStatus;
    }

    public String toString() {
        return "LocationTimeZoneAlgorithmStatus{mAlgorithmStatus=" + DetectorStatusTypes.detectionAlgorithmStatusToString(this.mStatus) + ", mPrimaryProviderStatus=" + providerStatusToString(this.mPrimaryProviderStatus) + ", mPrimaryProviderReportedStatus=" + this.mPrimaryProviderReportedStatus + ", mSecondaryProviderStatus=" + providerStatusToString(this.mSecondaryProviderStatus) + ", mSecondaryProviderReportedStatus=" + this.mSecondaryProviderReportedStatus + '}';
    }

    public static LocationTimeZoneAlgorithmStatus parseCommandlineArg(String arg) {
        Pattern pattern = Pattern.compile("LocationTimeZoneAlgorithmStatus\\{mAlgorithmStatus=(.+), mPrimaryProviderStatus=([^,]+), mPrimaryProviderReportedStatus=(null|TimeZoneProviderStatus\\{[^}]+\\}), mSecondaryProviderStatus=([^,]+), mSecondaryProviderReportedStatus=(null|TimeZoneProviderStatus\\{[^}]+\\})\\}");
        Matcher matcher = pattern.matcher(arg);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Unable to parse algorithm status arg: " + arg);
        }
        int algorithmStatus = DetectorStatusTypes.detectionAlgorithmStatusFromString(matcher.group(1));
        int primaryProviderStatus = providerStatusFromString(matcher.group(2));
        TimeZoneProviderStatus primaryProviderReportedStatus = parseTimeZoneProviderStatusOrNull(matcher.group(3));
        int secondaryProviderStatus = providerStatusFromString(matcher.group(4));
        TimeZoneProviderStatus secondaryProviderReportedStatus = parseTimeZoneProviderStatusOrNull(matcher.group(5));
        return new LocationTimeZoneAlgorithmStatus(algorithmStatus, primaryProviderStatus, primaryProviderReportedStatus, secondaryProviderStatus, secondaryProviderReportedStatus);
    }

    private static TimeZoneProviderStatus parseTimeZoneProviderStatusOrNull(String providerReportedStatusString) {
        if ("null".equals(providerReportedStatusString)) {
            return null;
        }
        TimeZoneProviderStatus providerReportedStatus = TimeZoneProviderStatus.parseProviderStatus(providerReportedStatusString);
        return providerReportedStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeInt(this.mStatus);
        parcel.writeInt(this.mPrimaryProviderStatus);
        parcel.writeParcelable(this.mPrimaryProviderReportedStatus, flags);
        parcel.writeInt(this.mSecondaryProviderStatus);
        parcel.writeParcelable(this.mSecondaryProviderReportedStatus, flags);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LocationTimeZoneAlgorithmStatus that = (LocationTimeZoneAlgorithmStatus) o;
        if (this.mStatus == that.mStatus && this.mPrimaryProviderStatus == that.mPrimaryProviderStatus && Objects.equals(this.mPrimaryProviderReportedStatus, that.mPrimaryProviderReportedStatus) && this.mSecondaryProviderStatus == that.mSecondaryProviderStatus && Objects.equals(this.mSecondaryProviderReportedStatus, that.mSecondaryProviderReportedStatus)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStatus), Integer.valueOf(this.mPrimaryProviderStatus), this.mPrimaryProviderReportedStatus, Integer.valueOf(this.mSecondaryProviderStatus), this.mSecondaryProviderReportedStatus);
    }

    public boolean couldEnableTelephonyFallback() {
        if (this.mStatus == 0 || this.mStatus == 2 || this.mStatus == 1) {
            return false;
        }
        boolean primarySuggestsFallback = false;
        if (this.mPrimaryProviderStatus == 1) {
            primarySuggestsFallback = true;
        } else if (this.mPrimaryProviderStatus == 4 && this.mPrimaryProviderReportedStatus != null) {
            primarySuggestsFallback = this.mPrimaryProviderReportedStatus.couldEnableTelephonyFallback();
        }
        boolean secondarySuggestsFallback = false;
        if (this.mSecondaryProviderStatus == 1) {
            secondarySuggestsFallback = true;
        } else if (this.mSecondaryProviderStatus == 4 && this.mSecondaryProviderReportedStatus != null) {
            secondarySuggestsFallback = this.mSecondaryProviderReportedStatus.couldEnableTelephonyFallback();
        }
        return primarySuggestsFallback && secondarySuggestsFallback;
    }

    public static String providerStatusToString(int providerStatus) {
        switch (providerStatus) {
            case 1:
                return "NOT_PRESENT";
            case 2:
                return "NOT_READY";
            case 3:
                return "IS_CERTAIN";
            case 4:
                return "IS_UNCERTAIN";
            default:
                throw new IllegalArgumentException("Unknown status: " + providerStatus);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int providerStatusFromString(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L5b
            int r0 = r4.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1705279891: goto L2f;
                case 187660047: goto L25;
                case 1034051831: goto L1b;
                case 1393440500: goto L11;
                default: goto L10;
            }
        L10:
            goto L39
        L11:
            java.lang.String r0 = "IS_UNCERTAIN"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            r0 = r1
            goto L3a
        L1b:
            java.lang.String r0 = "NOT_READY"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            r0 = r3
            goto L3a
        L25:
            java.lang.String r0 = "NOT_PRESENT"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            r0 = 0
            goto L3a
        L2f:
            java.lang.String r0 = "IS_CERTAIN"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            r0 = r2
            goto L3a
        L39:
            r0 = -1
        L3a:
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L59;
                case 2: goto L58;
                case 3: goto L56;
                default: goto L3d;
            }
        L3d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L56:
            r0 = 4
            return r0
        L58:
            return r1
        L59:
            return r2
        L5a:
            return r3
        L5b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Empty status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.LocationTimeZoneAlgorithmStatus.providerStatusFromString(java.lang.String):int");
    }

    private static boolean hasProviderReported(int providerStatus) {
        return providerStatus == 3 || providerStatus == 4;
    }

    public static int requireValidProviderStatus(int providerStatus) {
        if (providerStatus < 1 || providerStatus > 4) {
            throw new IllegalArgumentException("Invalid provider status: " + providerStatus);
        }
        return providerStatus;
    }
}
